package com.example.engine3d

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.PartMeshId
import com.example.model.Vec3
import com.example.model.VehicleComponent
import com.example.model.VehicleType
import com.example.ui.theme.CadCyan
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MotorsportOrange
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.hypot

@Composable
fun Interactive3DViewport(
    vehicleType: VehicleType,
    components: List<VehicleComponent>,
    selectedPartId: PartMeshId?,
    inspectingPartId: PartMeshId?,
    explodeFactor: Float,
    wireframeMode: Boolean,
    autoRotate: Boolean,
    animateMotion: Boolean,
    zoomLevel: Float,
    yawDeg: Float,
    pitchDeg: Float,
    onRotateDelta: (deltaYaw: Float, deltaPitch: Float) -> Unit,
    onZoomScale: (zoomMultiplier: Float) -> Unit,
    onUserDragStart: () -> Unit,
    onHotspotClick: (PartMeshId) -> Unit,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val cdCanvas = stringResource(R.string.cd_3d_canvas)

    // Smooth spring animation for exploded view presets and zoom adjustments
    val animatedExplode by animateFloatAsState(
        targetValue = explodeFactor,
        animationSpec = spring(
            dampingRatio = 0.80f,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "animated_explode"
    )
    val animatedZoom by animateFloatAsState(
        targetValue = zoomLevel,
        animationSpec = spring(
            dampingRatio = 0.85f,
            stiffness = Spring.StiffnessMedium
        ),
        label = "animated_zoom"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "3d_pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 10f,
        targetValue = 23f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hotspot_pulse"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.72f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hotspot_alpha"
    )

    var motionPhase by remember { mutableFloatStateOf(0f) }

    // Drive smooth mechanical animation + auto-rotation
    LaunchedEffect(autoRotate, animateMotion, inspectingPartId) {
        while (autoRotate || (inspectingPartId != null && animateMotion)) {
            delay(24L)
            if (autoRotate) {
                onRotateDelta(0.75f, 0f)
            }
            if (inspectingPartId != null && animateMotion) {
                motionPhase = (motionPhase + 0.015f) % 1f
            }
        }
    }

    val vehicleMesh = remember(vehicleType) {
        VehicleMeshBuilder.buildVehicle(vehicleType)
    }

    val activeMesh = if (inspectingPartId != null) {
        ComponentMeshBuilder.buildComponent3D(inspectingPartId, motionPhase)
    } else {
        vehicleMesh
    }

    // Non-snapshot mutable list avoids triggering Compose state writes during Canvas onDraw
    val latestHotspots = remember { mutableListOf<ProjectedHotspot>() }
    val reusablePath = remember { Path() }

    val bgTop = MaterialTheme.colorScheme.background
    val bgBottom = MaterialTheme.colorScheme.surface
    val gridColor = CadCyan.copy(alpha = 0.13f)
    val gridCenterAxisColor = CadCyan.copy(alpha = 0.28f)
    val wireframeEdgeColor = CadCyan.copy(alpha = 0.85f)
    val labelStyle = TextStyle(
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 10.sp,
        color = Color.White
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("viewport_3d_canvas")
            .semantics { contentDescription = cdCanvas }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    if (pan != Offset.Zero) {
                        onUserDragStart()
                        onRotateDelta(pan.x * 0.48f, -pan.y * 0.35f)
                    }
                    if (abs(zoom - 1f) > 0.005f) {
                        onZoomScale(zoom)
                    }
                }
            }
            .pointerInput(inspectingPartId) {
                detectTapGestures { tapOffset ->
                    if (inspectingPartId == null) {
                        val hit = latestHotspots
                            .sortedByDescending { it.depth }
                            .firstOrNull { spot ->
                                hypot(
                                    (tapOffset.x - spot.screenPos.x).toDouble(),
                                    (tapOffset.y - spot.screenPos.y).toDouble()
                                ) <= 60.0
                            }
                        if (hit != null) {
                            onHotspotClick(hit.partId)
                        }
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h * 0.51f
            val baseScale = (minOf(w, h) * 0.24f) * animatedZoom
            val yawRad = Math.toRadians(yawDeg.toDouble()).toFloat()
            val pitchRad = Math.toRadians(pitchDeg.toDouble()).toFloat()

            // Atmospheric radial studio glow backdrop
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        if (wireframeMode) Color(0xFF0A2438) else Color(0xFF162840),
                        bgBottom,
                        bgTop
                    ),
                    center = Offset(cx, cy),
                    radius = maxOf(w, h) * 0.74f
                )
            )

            // 3D Perspective Studio Floor Grid
            val floorY = if (inspectingPartId != null) -1.45f else -1.06f
            val gridRange = 3
            for (i in -gridRange..gridRange) {
                val lineColor = if (i == 0) gridCenterAxisColor else gridColor
                val strokeW = if (i == 0) 1.7f else 1.1f
                val pStartX = Math3D.projectPoint(Vec3(-3.0f, floorY, i * 0.85f), yawRad, pitchRad, cx, cy, baseScale)
                val pEndX = Math3D.projectPoint(Vec3(3.0f, floorY, i * 0.85f), yawRad, pitchRad, cx, cy, baseScale)
                drawLine(lineColor, pStartX.first, pEndX.first, strokeWidth = strokeW)

                val pStartZ = Math3D.projectPoint(Vec3(i * 1.0f, floorY, -2.55f), yawRad, pitchRad, cx, cy, baseScale)
                val pEndZ = Math3D.projectPoint(Vec3(i * 1.0f, floorY, 2.55f), yawRad, pitchRad, cx, cy, baseScale)
                drawLine(lineColor, pStartZ.first, pEndZ.first, strokeWidth = strokeW)
            }

            // Grounded Ambient Contact Shadow Glow beneath Vehicle/Component
            val shadowCenter = Math3D.projectPoint(Vec3(0f, floorY + 0.02f, 0f), yawRad, pitchRad, cx, cy, baseScale).first
            val shadowRadius = (baseScale * (if (inspectingPartId != null) 1.65f else 2.25f)).coerceAtLeast(40f)
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.Black.copy(alpha = 0.52f),
                        Color.Black.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = shadowCenter,
                    radius = shadowRadius
                ),
                topLeft = Offset(shadowCenter.x - shadowRadius, shadowCenter.y - shadowRadius * 0.34f),
                size = Size(shadowRadius * 2f, shadowRadius * 0.68f)
            )

            // Transform, shade, and depth-sort all 3D faces (Painter's Algorithm)
            val projectedFaces = ArrayList<ProjectedFace>(activeMesh.size)
            for (face in activeMesh) {
                val explodeOffset = face.explodeDir * animatedExplode
                val transformedVerts = face.vertices.map { v ->
                    Math3D.rotatePoint(v + explodeOffset, yawRad, pitchRad)
                }

                // Compute face normal in view space
                val e1 = transformedVerts[1] - transformedVerts[0]
                val e2 = transformedVerts[2] - transformedVerts[0]
                val normal = e1.cross(e2)

                var avgZ = 0f
                val screenPoints = ArrayList<Offset>(transformedVerts.size)
                val camDist = 7.4f
                for (tv in transformedVerts) {
                    avgZ += tv.z
                    val persp = camDist / (camDist - tv.z).coerceAtLeast(1.2f)
                    screenPoints.add(
                        Offset(
                            cx + tv.x * baseScale * persp,
                            cy - tv.y * baseScale * persp
                        )
                    )
                }
                avgZ /= transformedVerts.size

                val isHighlighted = inspectingPartId == null && selectedPartId != null && face.partId == selectedPartId
                val isDimmed = inspectingPartId == null && selectedPartId != null && face.partId != selectedPartId

                val fillColor = if (wireframeMode) {
                    if (isHighlighted) MotorsportOrange.copy(alpha = 0.32f)
                    else CadCyan.copy(alpha = 0.08f)
                } else {
                    Math3D.shadeColor(
                        base = face.baseColor,
                        normal = normal,
                        metallic = face.metallic,
                        isHighlighted = isHighlighted,
                        highlightColor = MotorsportOrange,
                        isDimmed = isDimmed
                    )
                }

                val strokeColor = when {
                    wireframeMode && isHighlighted -> MotorsportOrange
                    wireframeMode -> wireframeEdgeColor
                    isHighlighted -> MotorsportOrange.copy(alpha = 0.96f)
                    face.isGlass -> CadCyan.copy(alpha = 0.50f)
                    else -> Color(0xFF0A0F18).copy(alpha = 0.48f)
                }

                projectedFaces.add(
                    ProjectedFace(
                        points = screenPoints,
                        depth = avgZ,
                        fillColor = fillColor,
                        strokeColor = strokeColor,
                        partId = face.partId,
                        isHighlighted = isHighlighted
                    )
                )
            }

            // Sort back-to-front by average Z
            projectedFaces.sortBy { it.depth }

            for (pf in projectedFaces) {
                reusablePath.reset()
                pf.points.forEachIndexed { idx, pt ->
                    if (idx == 0) reusablePath.moveTo(pt.x, pt.y) else reusablePath.lineTo(pt.x, pt.y)
                }
                reusablePath.close()

                drawPath(path = reusablePath, color = pf.fillColor, style = Fill)
                drawPath(
                    path = reusablePath,
                    color = pf.strokeColor,
                    style = Stroke(
                        width = if (wireframeMode || pf.isHighlighted) 2.2f else 1.1f,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }

            // Draw interactive 3D Hotspots in Full-Vehicle Mode
            if (inspectingPartId == null) {
                latestHotspots.clear()
                for (comp in components) {
                    val explodeBoost = comp.hotspot3D * (animatedExplode * 0.28f)
                    val (pos, depth) = Math3D.projectPoint(
                        p = comp.hotspot3D + explodeBoost,
                        yawRad = yawRad,
                        pitchRad = pitchRad,
                        centerX = cx,
                        centerY = cy,
                        scale = baseScale
                    )
                    latestHotspots.add(
                        ProjectedHotspot(
                            partId = comp.partMeshId,
                            label = comp.name.substringBefore(" "),
                            screenPos = pos,
                            depth = depth
                        )
                    )
                }

                // Render hotspots back-to-front
                latestHotspots.sortedBy { it.depth }.forEach { spot ->
                    val isSel = spot.partId == selectedPartId
                    val pinColor = if (isSel) MotorsportOrange else CadCyan

                    // Pulsing outer ring
                    drawCircle(
                        color = pinColor.copy(alpha = if (isSel) pulseAlpha else pulseAlpha * 0.45f),
                        radius = if (isSel) pulseRadius * 1.25f else pulseRadius * 0.9f,
                        center = spot.screenPos,
                        style = Stroke(width = 2.2f)
                    )

                    // Solid pin halo + core
                    drawCircle(
                        color = Color(0xFF090E16).copy(alpha = 0.88f),
                        radius = if (isSel) 11.5f else 8.5f,
                        center = spot.screenPos
                    )
                    drawCircle(
                        color = pinColor,
                        radius = if (isSel) 7.5f else 5.5f,
                        center = spot.screenPos
                    )

                    // Floating pill label for selected pin or front-facing pins
                    if (isSel || spot.depth > -0.25f) {
                        val measured = textMeasurer.measure(spot.label, labelStyle)
                        val padX = 10f
                        val padY = 4f
                        val pillW = measured.size.width + padX * 2
                        val pillH = measured.size.height + padY * 2
                        val pillLeft = (spot.screenPos.x - pillW / 2f).coerceIn(8f, w - pillW - 8f)
                        val pillTop = (spot.screenPos.y - pillH - 14f).coerceIn(8f, h - pillH - 8f)

                        drawRoundRect(
                            color = if (isSel) MotorsportOrange else Color(0xD60D1522),
                            topLeft = Offset(pillLeft, pillTop),
                            size = Size(pillW, pillH),
                            cornerRadius = CornerRadius(10f, 10f)
                        )
                        drawRoundRect(
                            color = if (isSel) Color.White.copy(alpha = 0.65f) else pinColor.copy(alpha = 0.6f),
                            topLeft = Offset(pillLeft, pillTop),
                            size = Size(pillW, pillH),
                            cornerRadius = CornerRadius(10f, 10f),
                            style = Stroke(width = 1.2f)
                        )
                        drawText(
                            textLayoutResult = measured,
                            topLeft = Offset(pillLeft + padX, pillTop + padY)
                        )
                    }
                }
            }
        }
    }
}
