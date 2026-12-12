package com.example.ui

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ComponentCategory
import com.example.model.PartMeshId
import com.example.model.VehicleComponent
import com.example.model.VehicleType
import com.example.ui.theme.CadCyan
import com.example.ui.theme.MotorsportOrange
import com.example.viewmodel.OtoLensUiState

@Composable
fun ComponentsCatalogScreen(
    uiState: OtoLensUiState,
    onSelectVehicle: (VehicleType) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (ComponentCategory?) -> Unit,
    onToggleCriticalEmergency: () -> Unit,
    onOpenDetail: (VehicleComponent) -> Unit,
    onOpen3D: (PartMeshId) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredComponents = remember(
        uiState.selectedVehicle,
        uiState.searchQuery,
        uiState.selectedCategory,
        uiState.onlyCriticalEmergency
    ) {
        val q = uiState.searchQuery.trim().lowercase()
        uiState.activeComponents.filter { comp ->
            val matchCat = uiState.selectedCategory == null || comp.category == uiState.selectedCategory
            val matchCritical = !uiState.onlyCriticalEmergency || comp.riskSeverity == com.example.model.RiskSeverity.KRITIS
            val matchText = q.isEmpty() ||
                comp.name.lowercase().contains(q) ||
                comp.subtitle.lowercase().contains(q) ||
                comp.whatIsIt.lowercase().contains(q) ||
                comp.warningSigns.any { it.lowercase().contains(q) } ||
                comp.emergencyActions.any { it.lowercase().contains(q) }
            matchCat && matchCritical && matchText
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column {
            Text(
                text = "Ensiklopedia Komponen",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Pelajari fungsi, spesifikasi, dan panduan darurat ${uiState.selectedVehicle.displayName}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        VehicleSelectorBar(
            selectedVehicle = uiState.selectedVehicle,
            onSelectVehicle = onSelectVehicle
        )

        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text(stringResource(R.string.search_components_hint)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = stringResource(R.string.cd_search)
                )
            },
            trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { onSearchQueryChange("") },
                        modifier = Modifier.testTag("clear_search_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = stringResource(R.string.cd_clear_search)
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CadCyan,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("component_search_input")
        )

        // Category + Critical Emergency Filter Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = onToggleCriticalEmergency,
                shape = RoundedCornerShape(10.dp),
                color = if (uiState.onlyCriticalEmergency) {
                    com.example.ui.theme.SignalRedBg
                } else {
                    MaterialTheme.colorScheme.surfaceContainer
                },
                border = BorderStroke(
                    1.dp,
                    if (uiState.onlyCriticalEmergency) {
                        com.example.ui.theme.SignalRed
                    } else {
                        com.example.ui.theme.SignalRed.copy(alpha = 0.45f)
                    }
                ),
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("category_chip_emergency_critical")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = stringResource(R.string.emergency_filter_chip),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (uiState.onlyCriticalEmergency) {
                            androidx.compose.ui.graphics.Color(0xFFFCA5A5)
                        } else {
                            com.example.ui.theme.SignalRed
                        }
                    )
                }
            }
            CategoryChip(
                label = "Semua",
                selected = uiState.selectedCategory == null,
                onClick = { onSelectCategory(null) },
                testTag = "category_chip_all"
            )
            ComponentCategory.entries.forEach { cat ->
                CategoryChip(
                    label = cat.label,
                    selected = uiState.selectedCategory == cat,
                    onClick = { onSelectCategory(cat) },
                    testTag = "category_chip_${cat.name.lowercase()}"
                )
            }
        }

        if (filteredComponents.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.SearchOff,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.empty_search_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.empty_search_tip),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredComponents, key = { it.id }) { comp ->
                    ComponentCatalogCard(
                        component = comp,
                        onOpenDetail = { onOpenDetail(comp) },
                        onOpen3D = { onOpen3D(comp.partMeshId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(
            1.dp,
            if (selected) CadCyan else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .testTag(testTag)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) CadCyan else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ComponentCatalogCard(
    component: VehicleComponent,
    onOpenDetail: () -> Unit,
    onOpen3D: () -> Unit
) {
    val accent = partAccentColor(component.partMeshId)
    Card(
        onClick = onOpenDetail,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("catalog_card_${component.id}")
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
                        color = accent.copy(alpha = 0.16f),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = partIcon(component.partMeshId),
                                contentDescription = component.name,
                                tint = accent,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = component.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = component.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                RiskSeverityBadge(severity = component.riskSeverity)
            }

            Text(
                text = component.whatIsIt,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onOpen3D,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MotorsportOrange.copy(alpha = 0.7f)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("catalog_3d_btn_${component.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.ViewInAr,
                        contentDescription = null,
                        tint = MotorsportOrange,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Model 3D",
                        style = MaterialTheme.typography.labelLarge,
                        color = MotorsportOrange
                    )
                }

                OutlinedButton(
                    onClick = onOpenDetail,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, CadCyan.copy(alpha = 0.7f)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .testTag("catalog_guide_btn_${component.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        tint = CadCyan,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Panduan & Solusi",
                        style = MaterialTheme.typography.labelLarge,
                        color = CadCyan
                    )
                }
            }
        }
    }
}
