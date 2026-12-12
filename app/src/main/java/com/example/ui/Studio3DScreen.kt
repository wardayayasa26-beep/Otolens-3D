package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.engine3d.Interactive3DViewport
import com.example.model.PartMeshId
import com.example.model.VehicleComponent
import com.example.model.VehicleType
import com.example.ui.theme.CadCyan
import com.example.ui.theme.MotorsportOrange
import com.example.viewmodel.OtoLensUiState
import kotlin.math.roundToInt

@Composable
fun Studio3DScreen(
    uiState: OtoLensUiState,
    onSelectVehicle: (VehicleType) -> Unit,
    onSelectPart: (PartMeshId) -> Unit,
    onOpenPart3D: (PartMeshId) -> Unit,
    onExitPart3D: () -> Unit,
    onOpenDetail: (VehicleComponent) -> Unit,
    onLaunchDiagnosis: (VehicleComponent) -> Unit,
    onRotateDelta: (Float, Float) -> Unit,
    onUserDragStart: () -> Unit,
    onToggleWireframe: () -> Unit,
    onToggleAutoRotate: () -> Unit,
    onToggleMotion: () -> Unit,
    onExplodeChange: (Float) -> Unit,
    onZoomDelta: (Float) -> Unit,
    onResetCamera: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inspectingComponent = uiState.inspectingComponent
    val selectedComponent = inspectingComponent ?: uiState.selectedComponent ?: uiState.activeComponents.first()

    if (inspectingComponent != null) {
        BackHandler(onBack = onExitPart3D)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Row
        if (inspectingComponent != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onExitPart3D,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("back_to_vehicle_3d_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.viewer_back_to_vehicle),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "INSPEKSI 3D • ${uiState.selectedVehicle.displayName.uppercase()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = CadCyan
                    )
                    Text(
                        text = inspectingComponent.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${uiState.selectedVehicle.tagline} • ${uiState.selectedVehicle.wheelConfig}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TelemetryPill(
                    text = stringResource(R.string.viewer_hotspots_count, uiState.activeComponents.size),
                    accent = CadCyan
                )
            }

            VehicleSelectorBar(
                selectedVehicle = uiState.selectedVehicle,
                onSelectVehicle = onSelectVehicle
            )
        }

        // Interactive 3D Viewport Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(
                width = 1.2.dp,
                color = if (uiState.wireframeMode) CadCyan.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Interactive3DViewport(
                    vehicleType = uiState.selectedVehicle,
                    components = uiState.activeComponents,
                    selectedPartId = uiState.selectedPartId,
                    inspectingPartId = uiState.inspectingPartId,
                    explodeFactor = uiState.explodeFactor,
                    wireframeMode = uiState.wireframeMode,
                    autoRotate = uiState.autoRotate,
                    animateMotion = uiState.animateMotion,
                    zoomLevel = uiState.zoomLevel,
                    yawDeg = uiState.yawDeg,
                    pitchDeg = uiState.pitchDeg,
                    onRotateDelta = onRotateDelta,
                    onUserDragStart = onUserDragStart,
                    onHotspotClick = onSelectPart,
                    modifier = Modifier.fillMaxSize()
                )

                // Top-left Telemetry Overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    TelemetryPill(
                        text = "YAW ${uiState.yawDeg.roundToInt()}°  PITCH ${uiState.pitchDeg.roundToInt()}°",
                        accent = CadCyan
                    )
                    if (uiState.explodeFactor > 0.02f) {
                        TelemetryPill(
                            text = "BONGKAR ${(uiState.explodeFactor * 100).roundToInt()}%",
                            accent = MotorsportOrange
                        )
                    }
                }

                // Top-right HUD Control Column
                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    HudCircleButton(
                        icon = Icons.Filled.GridOn,
                        contentDescription = stringResource(R.string.viewer_wireframe_toggle),
                        active = uiState.wireframeMode,
                        onClick = onToggleWireframe,
                        testTag = "toggle_wireframe_button"
                    )
                    HudCircleButton(
                        icon = Icons.Filled.Sync,
                        contentDescription = stringResource(R.string.viewer_autorotate),
                        active = uiState.autoRotate,
                        onClick = onToggleAutoRotate,
                        testTag = "toggle_autorotate_button"
                    )
                    if (inspectingComponent != null) {
                        HudCircleButton(
                            icon = if (uiState.animateMotion) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = stringResource(R.string.viewer_cutaway_motion),
                            active = uiState.animateMotion,
                            onClick = onToggleMotion,
                            testTag = "toggle_motion_button"
                        )
                    }
                    HudCircleButton(
                        icon = Icons.Filled.Refresh,
                        contentDescription = stringResource(R.string.viewer_reset_camera),
                        active = false,
                        onClick = onResetCamera,
                        testTag = "reset_camera_button"
                    )
                }

                // Bottom-left Zoom Controls
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    HudCircleButton(
                        icon = Icons.Filled.Remove,
                        contentDescription = "Perkecil 3D",
                        active = false,
                        onClick = { onZoomDelta(-0.15f) },
                        testTag = "zoom_out_button"
                    )
                    HudCircleButton(
                        icon = Icons.Filled.Add,
                        contentDescription = "Perbesar 3D",
                        active = false,
                        onClick = { onZoomDelta(0.15f) },
                        testTag = "zoom_in_button"
                    )
                }

                // Bottom-right Hint Pill
                TelemetryPill(
                    text = if (inspectingComponent != null) "Geser putar 360°" else "Geser 360° • Tap Pin",
                    accent = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                )
            }
        }

        // Exploded View (Mode Bongkar 3D) Control Strip
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.viewer_explode_label),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${(uiState.explodeFactor * 100).roundToInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = MotorsportOrange
                    )
                }
                Slider(
                    value = uiState.explodeFactor,
                    onValueChange = onExplodeChange,
                    valueRange = 0f..1f,
                    colors = SliderDefaults.colors(
                        thumbColor = MotorsportOrange,
                        activeTrackColor = MotorsportOrange,
                        inactiveTrackColor = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("explode_view_slider")
                )
            }
        }

        // Quick 3D Component Selector Dock (when viewing full vehicle)
        AnimatedVisibility(visible = inspectingComponent == null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                uiState.activeComponents.forEach { comp ->
                    val isSelected = comp.partMeshId == uiState.selectedPartId
                    Surface(
                        onClick = { onSelectPart(comp.partMeshId) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) CadCyan else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("part_dock_${comp.partMeshId.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = partIcon(comp.partMeshId),
                                contentDescription = comp.name,
                                tint = if (isSelected) CadCyan else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = comp.name.substringBefore(" "),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Active Component Overview & Action Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = partAccentColor(selectedComponent.partMeshId).copy(alpha = 0.16f),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = partIcon(selectedComponent.partMeshId),
                                    contentDescription = selectedComponent.name,
                                    tint = partAccentColor(selectedComponent.partMeshId),
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = selectedComponent.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = selectedComponent.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    RiskSeverityBadge(severity = selectedComponent.riskSeverity)
                }

                Text(
                    text = selectedComponent.whatIsIt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                // Quick Spec Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    selectedComponent.specs.forEach { spec ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.background,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                Text(
                                    text = spec.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = spec.value,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = CadCyan
                                )
                            }
                        }
                    }
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (inspectingComponent == null) {
                        Button(
                            onClick = { onOpenPart3D(selectedComponent.partMeshId) },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("inspect_component_3d_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ViewInAr,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "3D Komponen",
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = { onOpenDetail(selectedComponent) },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, CadCyan),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("open_component_guide_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = null,
                            tint = CadCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Fungsi & Solusi",
                            style = MaterialTheme.typography.labelLarge,
                            color = CadCyan,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                OutlinedButton(
                    onClick = { onLaunchDiagnosis(selectedComponent) },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MotorsportOrange.copy(alpha = 0.7f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MotorsportOrange),
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("studio_diagnose_ai_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.action_diagnose_this_part, selectedComponent.name),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun HudCircleButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    active: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = CircleShape,
        color = if (active) CadCyan.copy(alpha = 0.24f) else MaterialTheme.colorScheme.background.copy(alpha = 0.78f),
        border = BorderStroke(
            width = 1.dp,
            color = if (active) CadCyan else MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier.size(44.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(48.dp)
                .testTag(testTag)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (active) CadCyan else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
