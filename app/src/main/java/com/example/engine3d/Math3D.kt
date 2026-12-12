package com.example.engine3d

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.example.model.PartMeshId
import com.example.model.Vec3
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class Face3D(
    val vertices: List<Vec3>,
    val baseColor: Color,
    val partId: PartMeshId? = null,
    val explodeDir: Vec3 = Vec3(0f, 0f, 0f),
    val metallic: Float = 0.25f,
    val alpha: Float = 1f,
    val isGlass: Boolean = false
)

data class ProjectedFace(
    val points: List<Offset>,
    val depth: Float,
    val fillColor: Color,
    val strokeColor: Color,
    val partId: PartMeshId?,
    val isHighlighted: Boolean
)

data class ProjectedHotspot(
    val partId: PartMeshId,
    val label: String,
    val screenPos: Offset,
    val depth: Float
)

object Math3D {
    private val keyLightDir = Vec3(0.45f, 0.85f, 0.65f).normalized()
    private val rimLightDir = Vec3(-0.6f, 0.35f, -0.7f).normalized()

    fun rotatePoint(p: Vec3, yawRad: Float, pitchRad: Float): Vec3 {
        val cosY = cos(yawRad)
        val sinY = sin(yawRad)
        val x1 = p.x * cosY + p.z * sinY
        val z1 = -p.x * sinY + p.z * cosY

        val cosP = cos(pitchRad)
        val sinP = sin(pitchRad)
        val y2 = p.y * cosP - z1 * sinP
        val z2 = p.y * sinP + z1 * cosP

        return Vec3(x1, y2, z2)
    }

    fun projectPoint(
        p: Vec3,
        yawRad: Float,
        pitchRad: Float,
        centerX: Float,
        centerY: Float,
        scale: Float,
        cameraDist: Float = 7.2f
    ): Pair<Offset, Float> {
        val r = rotatePoint(p, yawRad, pitchRad)
        val perspective = cameraDist / (cameraDist - r.z).coerceAtLeast(1.2f)
        val sx = centerX + r.x * scale * perspective
        val sy = centerY - r.y * scale * perspective
        return Offset(sx, sy) to r.z
    }

    fun shadeColor(
        base: Color,
        normal: Vec3,
        metallic: Float,
        isHighlighted: Boolean,
        highlightColor: Color,
        isDimmed: Boolean
    ): Color {
        val n = normal.normalized()
        val keyDiff = kotlin.math.abs(n.dot(keyLightDir)).coerceIn(0f, 1f)
        val rimDiff = n.dot(rimLightDir).coerceIn(0f, 1f)
        val ambient = 0.30f
        val brightness = (ambient + keyDiff * 0.68f + rimDiff * (0.20f + metallic * 0.25f)).coerceIn(0.24f, 1.25f)

        val r = (base.red * brightness).coerceIn(0f, 1f)
        val g = (base.green * brightness).coerceIn(0f, 1f)
        val b = (base.blue * brightness).coerceIn(0f, 1f)

        val lit = Color(r, g, b, base.alpha)
        return when {
            isHighlighted -> Color(
                red = (lit.red * 0.55f + highlightColor.red * 0.45f).coerceIn(0f, 1f),
                green = (lit.green * 0.55f + highlightColor.green * 0.45f).coerceIn(0f, 1f),
                blue = (lit.blue * 0.55f + highlightColor.blue * 0.45f).coerceIn(0f, 1f),
                alpha = 1f
            )
            isDimmed -> Color(
                red = lit.red * 0.52f,
                green = lit.green * 0.52f,
                blue = lit.blue * 0.58f,
                alpha = (lit.alpha * 0.52f).coerceAtLeast(0.22f)
            )
            else -> lit
        }
    }

    fun buildBox(
        center: Vec3,
        size: Vec3,
        color: Color,
        partId: PartMeshId? = null,
        explodeDir: Vec3 = Vec3(0f, 0f, 0f),
        metallic: Float = 0.25f,
        alpha: Float = 1f,
        isGlass: Boolean = false
    ): List<Face3D> {
        val hx = size.x / 2f
        val hy = size.y / 2f
        val hz = size.z / 2f
        val cx = center.x
        val cy = center.y
        val cz = center.z

        val v000 = Vec3(cx - hx, cy - hy, cz - hz)
        val v100 = Vec3(cx + hx, cy - hy, cz - hz)
        val v110 = Vec3(cx + hx, cy + hy, cz - hz)
        val v010 = Vec3(cx - hx, cy + hy, cz - hz)

        val v001 = Vec3(cx - hx, cy - hy, cz + hz)
        val v101 = Vec3(cx + hx, cy - hy, cz + hz)
        val v111 = Vec3(cx + hx, cy + hy, cz + hz)
        val v011 = Vec3(cx - hx, cy + hy, cz + hz)

        val c = color.copy(alpha = alpha)
        return listOf(
            Face3D(listOf(v001, v101, v111, v011), c, partId, explodeDir, metallic, alpha, isGlass), // front +Z
            Face3D(listOf(v100, v000, v010, v110), c, partId, explodeDir, metallic, alpha, isGlass), // back -Z
            Face3D(listOf(v010, v011, v111, v110), c, partId, explodeDir, metallic, alpha, isGlass), // top +Y
            Face3D(listOf(v000, v100, v101, v001), c, partId, explodeDir, metallic, alpha, isGlass), // bottom -Y
            Face3D(listOf(v101, v100, v110, v111), c, partId, explodeDir, metallic, alpha, isGlass), // right +X
            Face3D(listOf(v000, v001, v011, v010), c, partId, explodeDir, metallic, alpha, isGlass)  // left -X
        )
    }

    /**
     * Builds a 3D cylinder oriented along the X, Y, or Z axis.
     * axis: 0 = X (axle / horizontal), 1 = Y (vertical), 2 = Z (wheel axle along Z depth)
     */
    fun buildCylinder(
        center: Vec3,
        radius: Float,
        length: Float,
        segments: Int = 14,
        axis: Int = 2,
        color: Color,
        partId: PartMeshId? = null,
        explodeDir: Vec3 = Vec3(0f, 0f, 0f),
        metallic: Float = 0.3f,
        rotationOffsetRad: Float = 0f,
        includeCaps: Boolean = true
    ): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val half = length / 2f
        val ringA = ArrayList<Vec3>(segments)
        val ringB = ArrayList<Vec3>(segments)

        for (i in 0 until segments) {
            val angle = rotationOffsetRad + (2.0 * PI * i / segments).toFloat()
            val c = cos(angle) * radius
            val s = sin(angle) * radius
            val pA = when (axis) {
                0 -> Vec3(center.x - half, center.y + c, center.z + s)
                1 -> Vec3(center.x + c, center.y - half, center.z + s)
                else -> Vec3(center.x + c, center.y + s, center.z - half)
            }
            val pB = when (axis) {
                0 -> Vec3(center.x + half, center.y + c, center.z + s)
                1 -> Vec3(center.x + c, center.y + half, center.z + s)
                else -> Vec3(center.x + c, center.y + s, center.z + half)
            }
            ringA.add(pA)
            ringB.add(pB)
        }

        for (i in 0 until segments) {
            val next = (i + 1) % segments
            faces.add(
                Face3D(
                    vertices = listOf(ringA[i], ringA[next], ringB[next], ringB[i]),
                    baseColor = color,
                    partId = partId,
                    explodeDir = explodeDir,
                    metallic = metallic
                )
            )
        }

        if (includeCaps) {
            faces.add(Face3D(ringA.reversed(), color, partId, explodeDir, metallic))
            faces.add(Face3D(ringB, color, partId, explodeDir, metallic))
        }

        return faces
    }

    /**
     * Builds a realistic wheel assembly: rubber Tire + inner metallic Velg Rim + Brake Disc behind it.
     */
    fun buildWheelAssembly(
        center: Vec3,
        tireRadius: Float,
        tireWidth: Float,
        explodeDir: Vec3,
        rimExplodeBoost: Float = 0.35f,
        brakeExplodeBoost: Float = -0.25f,
        isDual: Boolean = false
    ): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val tireColor = Color(0xFF232830)
        val rimColor = Color(0xFFC5D0DE)
        val rimHubColor = Color(0xFFFF7A18)
        val brakeDiscColor = Color(0xFF94A3B8)
        val caliperColor = Color(0xFFEF4444)

        val zSign = if (center.z >= 0f) 1f else -1f
        val tireExplode = Vec3(explodeDir.x, explodeDir.y, explodeDir.z + zSign * 0.55f)
        val rimExplode = Vec3(explodeDir.x, explodeDir.y, explodeDir.z + zSign * (0.55f + rimExplodeBoost))
        val brakeExplode = Vec3(explodeDir.x, explodeDir.y, explodeDir.z + zSign * (0.20f + brakeExplodeBoost))

        // Outer Tire
        faces += buildCylinder(
            center = center,
            radius = tireRadius,
            length = tireWidth,
            segments = 14,
            axis = 2,
            color = tireColor,
            partId = PartMeshId.TIRE,
            explodeDir = tireExplode,
            metallic = 0.1f
        )

        if (isDual) {
            val innerZ = center.z - zSign * (tireWidth + 0.04f)
            faces += buildCylinder(
                center = Vec3(center.x, center.y, innerZ),
                radius = tireRadius,
                length = tireWidth,
                segments = 12,
                axis = 2,
                color = tireColor,
                partId = PartMeshId.TIRE,
                explodeDir = Vec3(explodeDir.x, explodeDir.y, explodeDir.z + zSign * 0.25f),
                metallic = 0.1f
            )
        }

        // Inner Velg (Rim)
        val rimRadius = tireRadius * 0.64f
        faces += buildCylinder(
            center = Vec3(center.x, center.y, center.z + zSign * 0.015f),
            radius = rimRadius,
            length = tireWidth * 0.94f,
            segments = 12,
            axis = 2,
            color = rimColor,
            partId = PartMeshId.RIM,
            explodeDir = rimExplode,
            metallic = 0.75f
        )

        // Center Hub Cap on Velg
        faces += buildCylinder(
            center = Vec3(center.x, center.y, center.z + zSign * (tireWidth * 0.45f)),
            radius = rimRadius * 0.34f,
            length = 0.06f,
            segments = 8,
            axis = 2,
            color = rimHubColor,
            partId = PartMeshId.RIM,
            explodeDir = rimExplode,
            metallic = 0.65f
        )

        // Brake Rotor + Caliper inside wheel
        val brakeZ = center.z - zSign * (tireWidth * 0.42f)
        faces += buildCylinder(
            center = Vec3(center.x, center.y, brakeZ),
            radius = rimRadius * 0.82f,
            length = 0.06f,
            segments = 10,
            axis = 2,
            color = brakeDiscColor,
            partId = PartMeshId.BRAKE,
            explodeDir = brakeExplode,
            metallic = 0.8f
        )
        faces += buildBox(
            center = Vec3(center.x + rimRadius * 0.45f, center.y + rimRadius * 0.28f, brakeZ),
            size = Vec3(rimRadius * 0.42f, rimRadius * 0.55f, 0.11f),
            color = caliperColor,
            partId = PartMeshId.BRAKE,
            explodeDir = brakeExplode,
            metallic = 0.45f
        )

        return faces
    }
}
