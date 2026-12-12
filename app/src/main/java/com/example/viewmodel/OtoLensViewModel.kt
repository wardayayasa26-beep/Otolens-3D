package com.example.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiDiagnosisReport
import com.example.ai.OtoLensAiRepository
import com.example.data.VehicleCatalog
import com.example.model.ComponentCategory
import com.example.model.PartMeshId
import com.example.model.VehicleComponent
import com.example.model.VehicleType
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "OtoLensViewModel"

enum class AppDestination {
    STUDIO_3D,
    COMPONENTS,
    DIAGNOSE_AI,
    MECHANIC_CHAT
}

sealed interface DiagnosisUiState {
    data object Idle : DiagnosisUiState
    data object Loading : DiagnosisUiState
    data class Success(val report: AiDiagnosisReport) : DiagnosisUiState
    data class Error(val message: String) : DiagnosisUiState
}

data class ChatMessageItem(
    val id: Long,
    val isUser: Boolean,
    val text: String
)

data class OtoLensUiState(
    val currentTab: AppDestination = AppDestination.STUDIO_3D,
    val selectedVehicle: VehicleType = VehicleType.MOBIL,
    val selectedPartId: PartMeshId? = PartMeshId.ENGINE,
    val inspectingPartId: PartMeshId? = null,
    val detailComponent: VehicleComponent? = null,
    // 3D Viewport Controls
    val yawDeg: Float = 34f,
    val pitchDeg: Float = 18f,
    val zoomLevel: Float = 1.0f,
    val explodeFactor: Float = 0.0f,
    val wireframeMode: Boolean = false,
    val autoRotate: Boolean = true,
    val animateMotion: Boolean = true,
    // Catalog Filters
    val searchQuery: String = "",
    val selectedCategory: ComponentCategory? = null,
    val onlyCriticalEmergency: Boolean = false,
    val showEmergencySheet: Boolean = false,
    // AI Multimodal Diagnosis
    val diagnosisSymptom: String = "",
    val diagnosisPhoto: Bitmap? = null,
    val diagnosisComponentFilter: PartMeshId? = null,
    val diagnosisState: DiagnosisUiState = DiagnosisUiState.Idle,
    // AI Mechanic Chat
    val chatMessages: List<ChatMessageItem> = emptyList(),
    val chatInput: String = "",
    val isChatLoading: Boolean = false,
    val streamingChatText: String = "",
    val chatError: String? = null
) {
    val activeComponents: List<VehicleComponent>
        get() = VehicleCatalog.getComponents(selectedVehicle)

    val selectedComponent: VehicleComponent?
        get() = selectedPartId?.let { VehicleCatalog.findComponent(selectedVehicle, it) }

    val inspectingComponent: VehicleComponent?
        get() = inspectingPartId?.let { VehicleCatalog.findComponent(selectedVehicle, it) }
}

class OtoLensViewModel(
    private val aiRepository: OtoLensAiRepository = OtoLensAiRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(OtoLensUiState())
    val uiState: StateFlow<OtoLensUiState> = _uiState.asStateFlow()

    private val chatHistory = mutableListOf<Content>()
    private var nextMessageId = 1L

    fun selectTab(tab: AppDestination) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectVehicle(vehicleType: VehicleType) {
        _uiState.update { state ->
            state.copy(
                selectedVehicle = vehicleType,
                inspectingPartId = null,
                detailComponent = null,
                selectedPartId = state.selectedPartId ?: PartMeshId.ENGINE,
                explodeFactor = 0f,
                yawDeg = 34f,
                pitchDeg = 18f,
                zoomLevel = 1.0f
            )
        }
    }

    fun selectPartOn3D(partId: PartMeshId?) {
        _uiState.update { it.copy(selectedPartId = partId) }
    }

    fun openPart3DInspector(partId: PartMeshId) {
        _uiState.update {
            it.copy(
                currentTab = AppDestination.STUDIO_3D,
                selectedPartId = partId,
                inspectingPartId = partId,
                detailComponent = null,
                showEmergencySheet = false,
                explodeFactor = 0.15f,
                yawDeg = 28f,
                pitchDeg = 16f,
                zoomLevel = 1.15f,
                autoRotate = true,
                animateMotion = true
            )
        }
    }

    fun exitPart3DInspector() {
        _uiState.update {
            it.copy(
                inspectingPartId = null,
                explodeFactor = 0f,
                yawDeg = 34f,
                pitchDeg = 18f,
                zoomLevel = 1.0f
            )
        }
    }

    fun openComponentDetail(component: VehicleComponent) {
        _uiState.update {
            it.copy(
                selectedVehicle = component.vehicleType,
                selectedPartId = component.partMeshId,
                detailComponent = component,
                showEmergencySheet = false
            )
        }
    }

    fun closeComponentDetail() {
        _uiState.update { it.copy(detailComponent = null) }
    }

    fun setShowEmergencySheet(show: Boolean) {
        _uiState.update { it.copy(showEmergencySheet = show) }
    }

    fun rotateCamera(deltaYaw: Float, deltaPitch: Float) {
        _uiState.update { state ->
            val newYaw = (state.yawDeg + deltaYaw) % 360f
            val newPitch = (state.pitchDeg + deltaPitch).coerceIn(-55f, 65f)
            state.copy(yawDeg = newYaw, pitchDeg = newPitch)
        }
    }

    fun setCameraPreset(yaw: Float, pitch: Float) {
        _uiState.update {
            it.copy(
                yawDeg = yaw,
                pitchDeg = pitch,
                autoRotate = false
            )
        }
    }

    fun pauseAutoRotateOnDrag() {
        if (_uiState.value.autoRotate) {
            _uiState.update { it.copy(autoRotate = false) }
        }
    }

    fun toggleAutoRotate() {
        _uiState.update { it.copy(autoRotate = !it.autoRotate) }
    }

    fun toggleWireframe() {
        _uiState.update { it.copy(wireframeMode = !it.wireframeMode) }
    }

    fun toggleAnimateMotion() {
        _uiState.update { it.copy(animateMotion = !it.animateMotion) }
    }

    fun updateExplodeFactor(value: Float) {
        _uiState.update { it.copy(explodeFactor = value.coerceIn(0f, 1f)) }
    }

    fun adjustZoom(delta: Float) {
        _uiState.update { it.copy(zoomLevel = (it.zoomLevel + delta).coerceIn(0.65f, 1.85f)) }
    }

    fun scaleZoom(multiplier: Float) {
        _uiState.update { it.copy(zoomLevel = (it.zoomLevel * multiplier).coerceIn(0.65f, 1.85f)) }
    }

    fun resetCamera() {
        _uiState.update {
            it.copy(
                yawDeg = 34f,
                pitchDeg = 18f,
                zoomLevel = if (it.inspectingPartId != null) 1.15f else 1.0f,
                explodeFactor = 0f,
                autoRotate = true
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategoryFilter(category: ComponentCategory?) {
        _uiState.update { state ->
            val next = if (state.selectedCategory == category) null else category
            state.copy(selectedCategory = next)
        }
    }

    fun toggleCriticalEmergencyFilter() {
        _uiState.update { it.copy(onlyCriticalEmergency = !it.onlyCriticalEmergency) }
    }

    // --- AI Multimodal Diagnosis ---

    fun updateDiagnosisSymptom(text: String) {
        _uiState.update { it.copy(diagnosisSymptom = text) }
    }

    fun setDiagnosisPhoto(bitmap: Bitmap?) {
        _uiState.update { it.copy(diagnosisPhoto = bitmap) }
    }

    fun selectDiagnosisComponentFilter(partId: PartMeshId?) {
        _uiState.update { state ->
            val next = if (state.diagnosisComponentFilter == partId) null else partId
            state.copy(diagnosisComponentFilter = next)
        }
    }

    fun launchDiagnosisForComponent(component: VehicleComponent) {
        _uiState.update {
            it.copy(
                currentTab = AppDestination.DIAGNOSE_AI,
                selectedVehicle = component.vehicleType,
                diagnosisComponentFilter = component.partMeshId,
                detailComponent = null
            )
        }
    }

    fun runAiDiagnosis() {
        val snapshot = _uiState.value
        if (snapshot.diagnosisSymptom.isBlank() && snapshot.diagnosisPhoto == null) {
            _uiState.update {
                it.copy(
                    diagnosisState = DiagnosisUiState.Error(
                        "Silakan pilih foto komponen atau tuliskan gejala kerusakan kendaraan terlebih dahulu."
                    )
                )
            }
            return
        }

        val focusedComp = snapshot.diagnosisComponentFilter?.let {
            VehicleCatalog.findComponent(snapshot.selectedVehicle, it)
        }

        viewModelScope.launch {
            _uiState.update { it.copy(diagnosisState = DiagnosisUiState.Loading) }
            try {
                val report = aiRepository.diagnoseVehicleIssue(
                    vehicleType = snapshot.selectedVehicle,
                    focusedComponent = focusedComp,
                    symptomText = snapshot.diagnosisSymptom.trim(),
                    photo = snapshot.diagnosisPhoto
                )
                _uiState.update { it.copy(diagnosisState = DiagnosisUiState.Success(report)) }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI diagnosis timed out", e)
                _uiState.update {
                    it.copy(
                        diagnosisState = DiagnosisUiState.Error(
                            "Waktu analisis habis. Periksa koneksi internet lalu coba lagi."
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI diagnosis failed", e)
                _uiState.update {
                    it.copy(
                        diagnosisState = DiagnosisUiState.Error(
                            e.localizedMessage ?: "Gagal menjalankan diagnosa Gemini AI."
                        )
                    )
                }
            }
        }
    }

    // --- AI Mechanic Chat ---

    fun updateChatInput(text: String) {
        _uiState.update { it.copy(chatInput = text) }
    }

    fun askAiAboutComponent(component: VehicleComponent, presetPrompt: String? = null) {
        _uiState.update {
            it.copy(
                currentTab = AppDestination.MECHANIC_CHAT,
                selectedVehicle = component.vehicleType,
                selectedPartId = component.partMeshId,
                detailComponent = null,
                showEmergencySheet = false
            )
        }
        if (!presetPrompt.isNullOrBlank()) {
            sendChatMessage(presetPrompt)
        }
    }

    fun continueDiagnosisInChat(report: AiDiagnosisReport) {
        val vehicleName = _uiState.value.selectedVehicle.displayName
        val followUpPrompt = buildString {
            append("Saya baru saja melakukan diagnosa AI pada $vehicleName dengan hasil:\n")
            append("- Komponen terindikasi: ${report.detectedComponent} (Tingkat: ${report.severity})\n")
            append("- Ringkasan: ${report.summary}\n")
            append("Tolong jelaskan langkah perbaikan detail di bengkel, komponen apa yang paling penting dicek dulu, dan hal yang harus saya hindari saat berkendara.")
        }
        _uiState.update {
            it.copy(
                currentTab = AppDestination.MECHANIC_CHAT,
                detailComponent = null
            )
        }
        sendChatMessage(followUpPrompt)
    }

    fun sendChatMessage(overrideMessage: String? = null) {
        val state = _uiState.value
        val messageText = (overrideMessage ?: state.chatInput).trim()
        if (messageText.isBlank() || state.isChatLoading) return

        val userItem = ChatMessageItem(id = nextMessageId++, isUser = true, text = messageText)
        _uiState.update {
            it.copy(
                chatMessages = it.chatMessages + userItem,
                chatInput = if (overrideMessage == null) "" else it.chatInput,
                isChatLoading = true,
                streamingChatText = "",
                chatError = null
            )
        }

        val focusedComponent = state.selectedPartId?.let {
            VehicleCatalog.findComponent(state.selectedVehicle, it)
        }

        viewModelScope.launch {
            try {
                val reply = aiRepository.sendMechanicMessageStream(
                    history = chatHistory.toList(),
                    vehicleType = state.selectedVehicle,
                    focusedComponent = focusedComponent,
                    userMessage = messageText,
                    onStreamingText = { partial ->
                        _uiState.update { it.copy(streamingChatText = partial) }
                    }
                )
                chatHistory.add(content("user") { text(messageText) })
                chatHistory.add(content("model") { text(reply) })
                val aiItem = ChatMessageItem(id = nextMessageId++, isUser = false, text = reply)
                _uiState.update {
                    it.copy(
                        chatMessages = it.chatMessages + aiItem,
                        isChatLoading = false,
                        streamingChatText = ""
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Mechanic chat timed out", e)
                _uiState.update {
                    it.copy(
                        isChatLoading = false,
                        streamingChatText = "",
                        chatError = "Respons AI timeout. Coba kirim ulang pertanyaanmu."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Mechanic chat failed", e)
                _uiState.update {
                    it.copy(
                        isChatLoading = false,
                        streamingChatText = "",
                        chatError = e.localizedMessage ?: "Gagal terhubung ke Asisten Mekanik AI."
                    )
                }
            }
        }
    }

    fun clearChatHistory() {
        chatHistory.clear()
        _uiState.update {
            it.copy(
                chatMessages = emptyList(),
                streamingChatText = "",
                chatError = null
            )
        }
    }
}
