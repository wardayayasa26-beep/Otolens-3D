package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.theme.CadCyan
import com.example.ui.theme.MotorsportOrange
import com.example.viewmodel.AppDestination
import com.example.viewmodel.OtoLensViewModel

private data class NavTabMeta(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val NAV_TABS = listOf(
    NavTabMeta(
        destination = AppDestination.STUDIO_3D,
        labelRes = R.string.nav_studio_3d,
        selectedIcon = Icons.Filled.ViewInAr,
        unselectedIcon = Icons.Outlined.ViewInAr,
        testTag = "nav_tab_studio_3d"
    ),
    NavTabMeta(
        destination = AppDestination.COMPONENTS,
        labelRes = R.string.nav_components,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_tab_components"
    ),
    NavTabMeta(
        destination = AppDestination.DIAGNOSE_AI,
        labelRes = R.string.nav_diagnose_ai,
        selectedIcon = Icons.Filled.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome,
        testTag = "nav_tab_diagnose_ai"
    ),
    NavTabMeta(
        destination = AppDestination.MECHANIC_CHAT,
        labelRes = R.string.nav_mechanic_chat,
        selectedIcon = Icons.Filled.Forum,
        unselectedIcon = Icons.Outlined.Forum,
        testTag = "nav_tab_mechanic_chat"
    )
)

@Composable
fun OtoLensApp(
    viewModel: OtoLensViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(enabled = uiState.detailComponent == null && uiState.currentTab != AppDestination.STUDIO_3D) {
        viewModel.selectTab(AppDestination.STUDIO_3D)
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 720.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (!useNavRail && uiState.detailComponent == null) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            windowInsets = WindowInsets.navigationBars,
                            tonalElevation = 0.dp
                        ) {
                            NAV_TABS.forEach { tab ->
                                val selected = uiState.currentTab == tab.destination
                                val label = stringResource(tab.labelRes)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab.destination) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MotorsportOrange,
                                        selectedTextColor = MotorsportOrange,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavRail && uiState.detailComponent == null) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            NAV_TABS.forEach { tab ->
                                val selected = uiState.currentTab == tab.destination
                                val label = stringResource(tab.labelRes)
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab.destination) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = label
                                        )
                                    },
                                    label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = MotorsportOrange,
                                        selectedTextColor = MotorsportOrange,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        val contentModifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)

                        val detailComp = uiState.detailComponent
                        if (detailComp != null) {
                            ComponentDetailScreen(
                                component = detailComp,
                                onBack = viewModel::closeComponentDetail,
                                onInspect3D = { viewModel.openPart3DInspector(detailComp.partMeshId) },
                                onDiagnoseAi = { viewModel.launchDiagnosisForComponent(detailComp) },
                                onAskQuestion = { question ->
                                    viewModel.askAiAboutComponent(detailComp, question)
                                },
                                modifier = contentModifier
                            )
                        } else {
                            when (uiState.currentTab) {
                                AppDestination.STUDIO_3D -> Studio3DScreen(
                                    uiState = uiState,
                                    onSelectVehicle = viewModel::selectVehicle,
                                    onSelectPart = viewModel::selectPartOn3D,
                                    onOpenPart3D = viewModel::openPart3DInspector,
                                    onExitPart3D = viewModel::exitPart3DInspector,
                                    onOpenDetail = viewModel::openComponentDetail,
                                    onLaunchDiagnosis = viewModel::launchDiagnosisForComponent,
                                    onRotateDelta = viewModel::rotateCamera,
                                    onSetCameraPreset = viewModel::setCameraPreset,
                                    onZoomScale = viewModel::scaleZoom,
                                    onUserDragStart = viewModel::pauseAutoRotateOnDrag,
                                    onToggleWireframe = viewModel::toggleWireframe,
                                    onToggleAutoRotate = viewModel::toggleAutoRotate,
                                    onToggleMotion = viewModel::toggleAnimateMotion,
                                    onExplodeChange = viewModel::updateExplodeFactor,
                                    onZoomDelta = viewModel::adjustZoom,
                                    onResetCamera = viewModel::resetCamera,
                                    onShowEmergencySheet = viewModel::setShowEmergencySheet,
                                    modifier = contentModifier
                                )
                                AppDestination.COMPONENTS -> ComponentsCatalogScreen(
                                    uiState = uiState,
                                    onSelectVehicle = viewModel::selectVehicle,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onSelectCategory = viewModel::selectCategoryFilter,
                                    onToggleCriticalEmergency = viewModel::toggleCriticalEmergencyFilter,
                                    onOpenDetail = viewModel::openComponentDetail,
                                    onOpen3D = viewModel::openPart3DInspector,
                                    modifier = contentModifier
                                )
                                AppDestination.DIAGNOSE_AI -> AiDiagnosisScreen(
                                    uiState = uiState,
                                    onSelectVehicle = viewModel::selectVehicle,
                                    onSelectComponentFilter = viewModel::selectDiagnosisComponentFilter,
                                    onSymptomChange = viewModel::updateDiagnosisSymptom,
                                    onPhotoSelected = viewModel::setDiagnosisPhoto,
                                    onRunDiagnosis = viewModel::runAiDiagnosis,
                                    onContinueInChat = viewModel::continueDiagnosisInChat,
                                    modifier = contentModifier
                                )
                                AppDestination.MECHANIC_CHAT -> MechanicChatScreen(
                                    uiState = uiState,
                                    onSelectVehicle = viewModel::selectVehicle,
                                    onInputChange = viewModel::updateChatInput,
                                    onSendMessage = viewModel::sendChatMessage,
                                    onClearChat = viewModel::clearChatHistory,
                                    modifier = contentModifier
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
