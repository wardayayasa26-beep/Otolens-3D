package com.example.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import com.example.R
import com.example.ai.AiDiagnosisReport
import com.example.model.PartMeshId
import com.example.model.VehicleType
import com.example.ui.theme.CadCyan
import com.example.ui.theme.MotorsportOrange
import com.example.ui.theme.SignalRed
import com.example.ui.theme.SignalRedBg
import com.example.ui.theme.StatusAmber
import com.example.ui.theme.StatusAmberBg
import com.example.ui.theme.StatusEmerald
import com.example.ui.theme.StatusEmeraldBg
import com.example.viewmodel.DiagnosisUiState
import com.example.viewmodel.OtoLensUiState

@Composable
fun AiDiagnosisScreen(
    uiState: OtoLensUiState,
    onSelectVehicle: (VehicleType) -> Unit,
    onSelectComponentFilter: (PartMeshId?) -> Unit,
    onSymptomChange: (String) -> Unit,
    onPhotoSelected: (Bitmap?) -> Unit,
    onRunDiagnosis: () -> Unit,
    onContinueInChat: (AiDiagnosisReport) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            decodeBitmapSafely(context, uri)?.let(onPhotoSelected)
        }
    }

    val quickSymptoms = remember(uiState.selectedVehicle) {
        when (uiState.selectedVehicle) {
            VehicleType.MOTOR -> listOf(
                "Ban belakang benjol dan setang goyang saat jalan",
                "Mesin motor keluar asap putih dan oli cepat habis",
                "Rem cakram depan bunyi decit keras saat ditekan",
                "Motor matic gredeg parah saat tarikan awal"
            )
            VehicleType.MOBIL -> listOf(
                "Jarum suhu mesin naik merah dan AC mendadak panas",
                "Setir bergetar saat kecepatan 80 km/jam setelah kena lubang",
                "Lampu indikator aki merah menyala saat mobil jalan",
                "Pedal rem terasa empuk dan terdengar bunyi besi"
            )
            VehicleType.BUS -> listOf(
                "Buzzer tekanan angin rem berbunyi di bawah 6 Bar",
                "Salah satu ban belakang ganda kempes di tol",
                "Bodi bus miring sebelah karena air suspension bocor",
                "Mesin diesel belakang keluar asap hitam dan tenaga drop"
            )
            VehicleType.TRUK -> listOf(
                "Rem terasa panas dan bau gosong di jalan turunan",
                "Bunyi gluk keras dari kolong kopel saat mulai jalan",
                "Bak truk miring sebelah dan ada bunyi patah di per daun",
                "Mesin truk overheat saat menanjak bawa muatan penuh"
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = MotorsportOrange,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.diagnose_header_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.diagnose_header_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        VehicleSelectorBar(
            selectedVehicle = uiState.selectedVehicle,
            onSelectVehicle = onSelectVehicle
        )

        // Optional Focused Component Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            uiState.activeComponents.forEach { comp ->
                val selected = uiState.diagnosisComponentFilter == comp.partMeshId
                Surface(
                    onClick = { onSelectComponentFilter(comp.partMeshId) },
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, if (selected) CadCyan else MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("diag_part_${comp.partMeshId.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = partIcon(comp.partMeshId),
                            contentDescription = null,
                            tint = if (selected) CadCyan else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = comp.name.substringBefore(" "),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) CadCyan else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Multimodal Photo Picker Card (Zero-Permission Photo Picker)
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (uiState.diagnosisPhoto != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            bitmap = uiState.diagnosisPhoto.asImageBitmap(),
                            contentDescription = stringResource(R.string.cd_selected_photo),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.background.copy(alpha = 0.85f),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .size(48.dp)
                        ) {
                            IconButton(
                                onClick = { onPhotoSelected(null) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("remove_diagnosis_photo_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = stringResource(R.string.diagnose_remove_photo),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(128.dp)
                            .clip(RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_workshop_hero_1797061493948),
                            contentDescription = stringResource(R.string.cd_workshop_hero),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color(0x33090E16),
                                            Color(0xDD090E16)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "GEMINI MULTIMODAL VISION",
                                style = MaterialTheme.typography.labelSmall,
                                color = CadCyan
                            )
                            Text(
                                text = "Unggah foto ban, velg, mesin, rem, aki, atau kebocoran untuk deteksi kerusakan visual.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                OutlinedButton(
                    onClick = {
                        photoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, CadCyan.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("pick_diagnosis_photo_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AddPhotoAlternate,
                        contentDescription = null,
                        tint = CadCyan,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (uiState.diagnosisPhoto == null) {
                            stringResource(R.string.diagnose_pick_photo)
                        } else {
                            stringResource(R.string.diagnose_change_photo)
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = CadCyan
                    )
                }
            }
        }

        // Symptom Input Box
        OutlinedTextField(
            value = uiState.diagnosisSymptom,
            onValueChange = onSymptomChange,
            label = { Text(stringResource(R.string.diagnose_symptom_label)) },
            placeholder = { Text(stringResource(R.string.diagnose_symptom_placeholder)) },
            minLines = 3,
            maxLines = 5,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MotorsportOrange,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("diagnosis_symptom_input")
        )

        // Quick Symptom Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            quickSymptoms.forEachIndexed { idx, symptom ->
                Surface(
                    onClick = { onSymptomChange(symptom) },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("quick_symptom_chip_$idx")
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = symptom,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Run Analysis CTA
        val isLoading = uiState.diagnosisState is DiagnosisUiState.Loading
        Button(
            onClick = onRunDiagnosis,
            enabled = !isLoading,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 52.dp)
                .testTag("run_ai_diagnosis_button")
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    strokeWidth = 2.5.dp,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.diagnose_analyzing),
                    style = MaterialTheme.typography.labelLarge
                )
            } else {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.diagnose_run_button),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        // Output Area
        when (val result = uiState.diagnosisState) {
            is DiagnosisUiState.Idle -> Unit
            is DiagnosisUiState.Loading -> {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, CadCyan.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(color = CadCyan)
                        Text(
                            text = "Gemini AI sedang memeriksa gejala & keamanan komponen…",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            is DiagnosisUiState.Error -> {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SignalRedBg),
                    border = BorderStroke(1.dp, SignalRed),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("diagnosis_error_card")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.ErrorOutline,
                                contentDescription = null,
                                tint = SignalRed
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Analisis Gagal",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFFFCA5A5)
                            )
                        }
                        Text(
                            text = result.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        OutlinedButton(
                            onClick = onRunDiagnosis,
                            border = BorderStroke(1.dp, SignalRed),
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("diagnosis_retry_button")
                        ) {
                            Text(stringResource(R.string.diagnose_retry), color = Color(0xFFFCA5A5))
                        }
                    }
                }
            }
            is DiagnosisUiState.Success -> {
                StructuredDiagnosisReportView(
                    report = result.report,
                    onContinueInChat = { onContinueInChat(result.report) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun StructuredDiagnosisReportView(
    report: AiDiagnosisReport,
    onContinueInChat: () -> Unit
) {
    val (bannerBg, bannerBorder, bannerFg, bannerLabel) = when (report.severity) {
        "CRITICAL" -> QuadColor(SignalRedBg, SignalRed, Color(0xFFFCA5A5), stringResource(R.string.diagnose_severity_critical))
        "SAFE" -> QuadColor(StatusEmeraldBg, StatusEmerald, Color(0xFF86EFAC), stringResource(R.string.diagnose_severity_safe))
        else -> QuadColor(StatusAmberBg, StatusAmber, Color(0xFFFCD34D), stringResource(R.string.diagnose_severity_caution))
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.testTag("diagnosis_report_container")
    ) {
        // Severity & Summary Banner
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = bannerBg),
            border = BorderStroke(1.5.dp, bannerBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (report.severity == "SAFE") Icons.Filled.CheckCircle else Icons.Filled.ReportProblem,
                            contentDescription = null,
                            tint = bannerBorder,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = bannerLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = bannerFg,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Text(
                    text = "Komponen Terindikasi: ${report.detectedComponent}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = report.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.background.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, bannerBorder.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = if (report.safeToDrive) {
                            "Status Berkendara: Masih aman melaju pelan menuju bengkel terdekat."
                        } else {
                            "Status Berkendara: TIDAK AMAN DILANJUTKAN — segera menepi atau panggil mekanik/derek."
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = bannerFg,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Immediate Emergency Actions
        if (report.immediateActions.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, MotorsportOrange.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = MotorsportOrange)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.diagnose_immediate_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = MotorsportOrange
                        )
                    }
                    report.immediateActions.forEachIndexed { idx, step ->
                        Row(verticalAlignment = Alignment.Top) {
                            Surface(
                                shape = CircleShape,
                                color = MotorsportOrange,
                                modifier = Modifier.size(22.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF1A0900),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Possible Causes with Likelihood Bars
        if (report.possibleCauses.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.diagnose_causes_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = CadCyan
                    )
                    report.possibleCauses.forEach { cause ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = cause.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${cause.likelihoodPercent}%",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CadCyan
                                )
                            }
                            LinearProgressIndicator(
                                progress = { cause.likelihoodPercent / 100f },
                                color = CadCyan,
                                trackColor = MaterialTheme.colorScheme.outlineVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                            Text(
                                text = cause.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // DIY Checks
        if (report.diyChecks.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Build, contentDescription = null, tint = StatusEmerald)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.diagnose_diy_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = StatusEmerald
                        )
                    }
                    report.diyChecks.forEach { check ->
                        Text(
                            text = "• $check",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Cost & Mechanic Advice
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Payments, contentDescription = null, tint = CadCyan)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.diagnose_cost_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = CadCyan
                    )
                }
                Text(
                    text = "Estimasi Biaya: ${report.estimatedCostIdr}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MotorsportOrange,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = report.whenToCallMechanic,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Handoff CTA to Mechanic AI Chat
        OutlinedButton(
            onClick = onContinueInChat,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.2.dp, CadCyan),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 52.dp)
                .testTag("diagnosis_continue_chat_button")
        ) {
            Icon(
                imageVector = Icons.Filled.Forum,
                contentDescription = null,
                tint = CadCyan,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.diagnose_continue_chat),
                style = MaterialTheme.typography.labelLarge,
                color = CadCyan
            )
        }
    }
}

private data class QuadColor(
    val bg: Color,
    val border: Color,
    val fg: Color,
    val label: String
)

private fun decodeBitmapSafely(context: Context, uri: Uri): Bitmap? {
    return try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(source) { decoder, info, _ ->
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                val maxDim = 1024
                val w = info.size.width
                val h = info.size.height
                if (w > maxDim || h > maxDim) {
                    val ratio = minOf(maxDim.toFloat() / w, maxDim.toFloat() / h)
                    decoder.setTargetSize((w * ratio).toInt().coerceAtLeast(1), (h * ratio).toInt().coerceAtLeast(1))
                }
            }
        } else {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream)
            }
        }
    } catch (_: Exception) {
        null
    }
}
