package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.DonutLarge
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.TireRepair
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.PartMeshId
import com.example.model.RiskSeverity
import com.example.model.VehicleType
import com.example.ui.theme.CadCyan
import com.example.ui.theme.MotorsportOrange
import com.example.ui.theme.SignalRed
import com.example.ui.theme.SignalRedBg
import com.example.ui.theme.StatusAmber
import com.example.ui.theme.StatusAmberBg
import com.example.ui.theme.StatusEmerald
import com.example.ui.theme.StatusEmeraldBg

fun vehicleIcon(type: VehicleType): ImageVector = when (type) {
    VehicleType.MOTOR -> Icons.Filled.TwoWheeler
    VehicleType.MOBIL -> Icons.Filled.DirectionsCar
    VehicleType.BUS -> Icons.Filled.DirectionsBus
    VehicleType.TRUK -> Icons.Filled.LocalShipping
}

fun partIcon(partId: PartMeshId): ImageVector = when (partId) {
    PartMeshId.TIRE -> Icons.Filled.TireRepair
    PartMeshId.RIM -> Icons.Filled.DonutLarge
    PartMeshId.ENGINE -> Icons.Filled.Engineering
    PartMeshId.BRAKE -> Icons.Filled.Warning
    PartMeshId.SUSPENSION -> Icons.Filled.Build
    PartMeshId.BATTERY -> Icons.Filled.BatteryChargingFull
    PartMeshId.RADIATOR -> Icons.Filled.Thermostat
    PartMeshId.TRANSMISSION -> Icons.Filled.Settings
}

@Composable
fun VehicleSelectorBar(
    selectedVehicle: VehicleType,
    onSelectVehicle: (VehicleType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        VehicleType.entries.forEach { type ->
            val selected = type == selectedVehicle
            Surface(
                onClick = { onSelectVehicle(type) },
                shape = RoundedCornerShape(14.dp),
                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("vehicle_chip_${type.name.lowercase()}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = vehicleIcon(type),
                        contentDescription = type.displayName,
                        tint = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = type.displayName,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun RiskSeverityBadge(
    severity: RiskSeverity,
    modifier: Modifier = Modifier
) {
    val (bg, fg) = when (severity) {
        RiskSeverity.KRITIS -> SignalRedBg to SignalRed
        RiskSeverity.TINGGI -> StatusAmberBg to StatusAmber
        RiskSeverity.SEDANG -> StatusEmeraldBg to StatusEmerald
    }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.45f)),
        modifier = modifier
    ) {
        Text(
            text = "RISIKO ${severity.label}",
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun TelemetryPill(
    text: String,
    accent: Color = CadCyan,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.background.copy(alpha = 0.78f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f)),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = accent,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

fun partAccentColor(partId: PartMeshId): Color = when (partId) {
    PartMeshId.TIRE, PartMeshId.RIM -> MotorsportOrange
    PartMeshId.ENGINE, PartMeshId.RADIATOR -> SignalRed
    PartMeshId.BRAKE, PartMeshId.SUSPENSION -> StatusAmber
    PartMeshId.BATTERY, PartMeshId.TRANSMISSION -> CadCyan
}
