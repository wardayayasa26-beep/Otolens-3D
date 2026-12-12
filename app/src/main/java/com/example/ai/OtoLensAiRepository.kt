package com.example.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.model.VehicleComponent
import com.example.model.VehicleType
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "OtoLensAiRepo"
private const val PRIMARY_MODEL_NAME = "gemini-4-hydrogen"
private const val FALLBACK_MODEL_NAME = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

data class DiagnosisCause(
    val title: String,
    val likelihoodPercent: Int,
    val explanation: String
)

data class AiDiagnosisReport(
    val detectedComponent: String,
    val severity: String, // SAFE, CAUTION, CRITICAL
    val summary: String,
    val safeToDrive: Boolean,
    val possibleCauses: List<DiagnosisCause>,
    val immediateActions: List<String>,
    val diyChecks: List<String>,
    val estimatedCostIdr: String,
    val whenToCallMechanic: String
)

class OtoLensAiRepository {

    private val diagnosisSystemInstruction = content {
        text(
            "Kamu adalah Kepala Mekanik Senior bersertifikasi di Indonesia yang ahli menangani " +
                "Sepeda Motor, Mobil Penumpang, Bus Pariwisata/Kota, dan Truk Kargo/Logistik. " +
                "Berikan analisis keselamatan dan diagnosa teknis yang praktis, akurat, dan mudah " +
                "dipahami pengendara awam dalam Bahasa Indonesia. Selalu prioritaskan keselamatan " +
                "jiwa di jalan (misalnya: larangan membuka tutup radiator panas, prosedur rem blong, " +
                "aturan rem angin bus/truk, bahaya ban benjol/velg retak). Jika ada foto, jelaskan " +
                "secara spesifik kondisi visual yang terlihat pada foto tersebut."
        )
    }

    private val chatSystemInstruction = content {
        text(
            "Kamu adalah Asisten Mekanik AI OtoLens 3D yang ramah, lugas, dan sangat ahli dalam " +
                "otomotif Indonesia (Motor, Mobil, Bus, dan Truk). Jawab dalam Bahasa Indonesia " +
                "yang rapi, langsung ke inti, menggunakan poin-poin langkah aman yang jelas. " +
                "Selalu sebutkan peringatan bahaya terlebih dahulu jika masalah yang ditanyakan " +
                "berisiko fatal di jalan raya."
        )
    }

    private val diagnosisSchema = Schema.obj(
        properties = mapOf(
            "detectedComponent" to Schema.string(
                description = "Nama komponen kendaraan yang terindikasi bermasalah dalam Bahasa Indonesia"
            ),
            "severity" to Schema.enumeration(
                values = listOf("SAFE", "CAUTION", "CRITICAL"),
                description = "Tingkat bahaya: SAFE (aman dipantau), CAUTION (waspada segera servis), CRITICAL (darurat berhenti sekarang)"
            ),
            "summary" to Schema.string(
                description = "Ringkasan diagnosa utama 2-3 kalimat dalam Bahasa Indonesia"
            ),
            "safeToDrive" to Schema.boolean(
                description = "Apakah kendaraan masih aman dikemudikan pelan menuju bengkel terdekat"
            ),
            "possibleCauses" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string(description = "Nama singkat penyebab"),
                        "likelihoodPercent" to Schema.integer(description = "Persentase kemungkinan 10 sampai 95"),
                        "explanation" to Schema.string(description = "Penjelasan singkat 1-2 kalimat")
                    )
                ),
                description = "2 sampai 4 kemungkinan penyebab paling masuk akal"
            ),
            "immediateActions" to Schema.array(
                items = Schema.string(),
                description = "3 sampai 5 langkah darurat berurutan yang harus segera dilakukan pengendara"
            ),
            "diyChecks" to Schema.array(
                items = Schema.string(),
                description = "2 sampai 4 pemeriksaan mandiri aman tanpa alat berat"
            ),
            "estimatedCostIdr" to Schema.string(
                description = "Rentang estimasi biaya perbaikan di bengkel Indonesia dalam Rupiah, misal Rp 150.000 - Rp 450.000"
            ),
            "whenToCallMechanic" to Schema.string(
                description = "Kapan wajib memanggil derek/mekanik panggilan atau ke bengkel spesialis"
            )
        )
    )

    private fun createDiagnosisConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = diagnosisSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryDiagnosisModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL_NAME,
            generationConfig = createDiagnosisConfig(ThinkingLevel.LOW),
            systemInstruction = diagnosisSystemInstruction
        )
    }

    private val fallbackDiagnosisModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL_NAME,
            generationConfig = createDiagnosisConfig(ThinkingLevel.MINIMAL),
            systemInstruction = diagnosisSystemInstruction
        )
    }

    private fun createChatModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = chatSystemInstruction
        )

    private val primaryChatModel by lazy {
        createChatModel(PRIMARY_MODEL_NAME, ThinkingLevel.LOW)
    }

    private val fallbackChatModel by lazy {
        createChatModel(FALLBACK_MODEL_NAME, ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun diagnoseVehicleIssue(
        vehicleType: VehicleType,
        focusedComponent: VehicleComponent?,
        symptomText: String,
        photo: Bitmap?
    ): AiDiagnosisReport {
        val scaledPhoto = photo?.let { scaleBitmapSafely(it, maxDimension = 1024) }
        val contextLine = buildString {
            append("Jenis Kendaraan: ${vehicleType.displayName} (${vehicleType.tagline}, ${vehicleType.powerSummary}).\n")
            if (focusedComponent != null) {
                append("Komponen yang dicurigai pengguna: ${focusedComponent.name} (${focusedComponent.subtitle}).\n")
            }
            if (symptomText.isNotBlank()) {
                append("Keluhan/Gejala pengguna: $symptomText\n")
            } else {
                append("Pengguna melampirkan foto komponen tanpa deskripsi tambahan. Identifikasi komponen pada foto, cek tanda kerusakan visual, dan berikan diagnosa lengkap.\n")
            }
        }

        val prompt = content {
            if (scaledPhoto != null) {
                image(scaledPhoto)
            }
            text(contextLine)
        }

        val rawJson = runWithFallback(
            primary = primaryDiagnosisModel,
            fallback = fallbackDiagnosisModel
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException("Model mengembalikan respon kosong.")
        }

        return parseDiagnosisJson(rawJson)
    }

    suspend fun sendMechanicMessageStream(
        history: List<Content>,
        vehicleType: VehicleType,
        focusedComponent: VehicleComponent?,
        userMessage: String,
        onStreamingText: (String) -> Unit
    ): String {
        val contextualMessage = buildString {
            append("[Konteks Kendaraan: ${vehicleType.displayName}")
            if (focusedComponent != null) {
                append(" • Komponen fokus: ${focusedComponent.name}")
            }
            append("]\n")
            append(userMessage)
        }

        val fullReply = runWithFallback(
            primary = primaryChatModel,
            fallback = fallbackChatModel
        ) { model ->
            val chat = model.startChat(history = history)
            val buffer = StringBuilder()
            chat.sendMessageStream(contextualMessage).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onStreamingText(buffer.toString())
                }
            }
            buffer.toString()
        }

        if (fullReply.isBlank()) {
            throw IllegalStateException("Asisten AI tidak mengembalikan teks jawaban.")
        }
        return fullReply
    }

    private fun parseDiagnosisJson(jsonString: String): AiDiagnosisReport {
        val root = JSONObject(jsonString)
        val causesArr = root.optJSONArray("possibleCauses")
        val causes = buildList {
            if (causesArr != null) {
                for (i in 0 until causesArr.length()) {
                    val obj = causesArr.getJSONObject(i)
                    add(
                        DiagnosisCause(
                            title = obj.optString("title", "Kemungkinan penyebab"),
                            likelihoodPercent = obj.optInt("likelihoodPercent", 50).coerceIn(5, 99),
                            explanation = obj.optString("explanation", "")
                        )
                    )
                }
            }
        }

        val immediateArr = root.optJSONArray("immediateActions")
        val immediate = buildList {
            if (immediateArr != null) {
                for (i in 0 until immediateArr.length()) {
                    add(immediateArr.getString(i))
                }
            }
        }

        val diyArr = root.optJSONArray("diyChecks")
        val diy = buildList {
            if (diyArr != null) {
                for (i in 0 until diyArr.length()) {
                    add(diyArr.getString(i))
                }
            }
        }

        return AiDiagnosisReport(
            detectedComponent = root.optString("detectedComponent", "Komponen Kendaraan"),
            severity = root.optString("severity", "CAUTION").uppercase(),
            summary = root.optString("summary", ""),
            safeToDrive = root.optBoolean("safeToDrive", false),
            possibleCauses = causes,
            immediateActions = immediate,
            diyChecks = diy,
            estimatedCostIdr = root.optString("estimatedCostIdr", "Perlu pemeriksaan bengkel"),
            whenToCallMechanic = root.optString("whenToCallMechanic", "Segera periksa di bengkel terpercaya.")
        )
    }

    private fun scaleBitmapSafely(bitmap: Bitmap, maxDimension: Int): Bitmap {
        val width = bitmap.width
        val height = bitmap.height
        if (width <= maxDimension && height <= maxDimension) return bitmap
        val ratio = minOf(maxDimension.toFloat() / width, maxDimension.toFloat() / height)
        val newW = (width * ratio).toInt().coerceAtLeast(1)
        val newH = (height * ratio).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(bitmap, newW, newH, true)
    }
}
