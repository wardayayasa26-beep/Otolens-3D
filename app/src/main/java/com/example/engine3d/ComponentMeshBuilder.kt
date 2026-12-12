package com.example.engine3d

import androidx.compose.ui.graphics.Color
import com.example.model.PartMeshId
import com.example.model.Vec3
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Generates high-detail standalone 3D mechanical models for individual components
 * with real-time mechanical animation (animPhase 0f..1f) and exploded inspection.
 */
object ComponentMeshBuilder {

    fun buildComponent3D(partId: PartMeshId, animPhase: Float): List<Face3D> = when (partId) {
        PartMeshId.TIRE -> buildTire3D(animPhase)
        PartMeshId.RIM -> buildRim3D(animPhase)
        PartMeshId.ENGINE -> buildEngine3D(animPhase)
        PartMeshId.BRAKE -> buildBrake3D(animPhase)
        PartMeshId.SUSPENSION -> buildSuspension3D(animPhase)
        PartMeshId.BATTERY -> buildBattery3D()
        PartMeshId.RADIATOR -> buildRadiator3D(animPhase)
        PartMeshId.TRANSMISSION -> buildTransmission3D(animPhase)
    }

    private fun buildTire3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val spin = (phase * 2.0 * PI).toFloat()
        val rubberDark = Color(0xFF1F242D)
        val treadAccent = Color(0xFF334155)
        val steelBelt = Color(0xFF38BDF8)
        val rimCore = Color(0xFF94A3B8)

        // Main outer tire body
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0f),
            radius = 1.25f,
            length = 0.85f,
            segments = 18,
            axis = 2,
            color = rubberDark,
            partId = PartMeshId.TIRE,
            explodeDir = Vec3(0f, 0f, 0.1f),
            metallic = 0.12f,
            rotationOffsetRad = spin
        )

        // 12 Prominent 3D Tread Blocks around circumference
        for (i in 0 until 12) {
            val angle = spin + (2.0 * PI * i / 12.0).toFloat()
            val tx = cos(angle) * 1.27f
            val ty = sin(angle) * 1.27f
            faces += Math3D.buildBox(
                center = Vec3(tx, ty, 0.18f),
                size = Vec3(0.22f, 0.22f, 0.30f),
                color = treadAccent,
                partId = PartMeshId.TIRE,
                explodeDir = Vec3(cos(angle) * 0.45f, sin(angle) * 0.45f, 0.25f),
                metallic = 0.15f
            )
            faces += Math3D.buildBox(
                center = Vec3(tx, ty, -0.18f),
                size = Vec3(0.22f, 0.22f, 0.30f),
                color = treadAccent,
                partId = PartMeshId.TIRE,
                explodeDir = Vec3(cos(angle) * 0.45f, sin(angle) * 0.45f, -0.25f),
                metallic = 0.15f
            )
        }

        // Inner Steel Radial Belt (visible on Explode!)
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0f),
            radius = 1.02f,
            length = 0.72f,
            segments = 16,
            axis = 2,
            color = steelBelt,
            partId = PartMeshId.TIRE,
            explodeDir = Vec3(0f, 0f, -0.95f),
            metallic = 0.85f,
            rotationOffsetRad = spin
        )

        // Inner Bead / Rim Seat
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0f),
            radius = 0.72f,
            length = 0.90f,
            segments = 14,
            axis = 2,
            color = rimCore,
            partId = PartMeshId.RIM,
            explodeDir = Vec3(0f, 0f, 0.95f),
            metallic = 0.8f,
            rotationOffsetRad = spin
        )
        return faces
    }

    private fun buildRim3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val spin = (phase * 2.0 * PI).toFloat()
        val alloyLight = Color(0xFFE2E8F0)
        val alloyDark = Color(0xFF475569)
        val orangeHub = Color(0xFFFF7A18)

        // Outer Barrel Ring
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0f),
            radius = 1.22f,
            length = 0.76f,
            segments = 18,
            axis = 2,
            color = alloyDark,
            partId = PartMeshId.RIM,
            explodeDir = Vec3(0f, 0f, -0.35f),
            metallic = 0.85f,
            rotationOffsetRad = spin,
            includeCaps = false
        )

        // Front Lip Ring
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0.36f),
            radius = 1.25f,
            length = 0.10f,
            segments = 18,
            axis = 2,
            color = alloyLight,
            partId = PartMeshId.RIM,
            explodeDir = Vec3(0f, 0f, 0.55f),
            metallic = 0.95f,
            rotationOffsetRad = spin,
            includeCaps = false
        )

        // 5 Racing Spokes
        for (i in 0 until 5) {
            val angle = spin + (2.0 * PI * i / 5.0).toFloat()
            for (step in 1..4) {
                val r = step * 0.24f
                faces += Math3D.buildBox(
                    center = Vec3(cos(angle) * r, sin(angle) * r, 0.22f),
                    size = Vec3(0.22f, 0.22f, 0.16f),
                    color = alloyLight,
                    partId = PartMeshId.RIM,
                    explodeDir = Vec3(cos(angle) * 0.35f, sin(angle) * 0.35f, 0.45f),
                    metallic = 0.9f
                )
            }
            // Lug Nut Bolt
            val lugAngle = angle + 0.31f
            faces += Math3D.buildCylinder(
                center = Vec3(cos(lugAngle) * 0.28f, sin(lugAngle) * 0.28f, 0.32f),
                radius = 0.065f,
                length = 0.16f,
                segments = 6,
                axis = 2,
                color = orangeHub,
                partId = PartMeshId.RIM,
                explodeDir = Vec3(cos(lugAngle) * 0.2f, sin(lugAngle) * 0.2f, 0.95f),
                metallic = 0.8f
            )
        }

        // Center Hub Cap
        faces += Math3D.buildCylinder(
            center = Vec3(0f, 0f, 0.24f),
            radius = 0.38f,
            length = 0.28f,
            segments = 12,
            axis = 2,
            color = orangeHub,
            partId = PartMeshId.RIM,
            explodeDir = Vec3(0f, 0f, 0.85f),
            metallic = 0.75f
        )

        return faces
    }

    private fun buildEngine3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val blockAluminum = Color(0xFF94A3B8)
        val valveCoverRed = Color(0xFFEF4444)
        val pistonGold = Color(0xFFF59E0B)
        val crankSteel = Color(0xFFCBD5E1)
        val oilPanDark = Color(0xFF1E293B)

        // Oil Pan (Bottom)
        faces += Math3D.buildBox(Vec3(0f, -0.92f, 0f), Vec3(2.1f, 0.36f, 0.95f), oilPanDark, PartMeshId.ENGINE, Vec3(0f, -0.85f, 0f), metallic = 0.4f)

        // Engine Block (Semi-transparent cutaway shell when exploded)
        faces += Math3D.buildBox(Vec3(0f, -0.22f, 0f), Vec3(2.2f, 0.96f, 1.02f), blockAluminum, PartMeshId.ENGINE, Vec3(0f, 0f, -0.65f), metallic = 0.75f, alpha = 0.72f)

        // 4 Animated Pistons (Firing order 1-3-4-2!)
        val xCoords = listOf(-0.75f, -0.25f, 0.25f, 0.75f)
        val phaseOffsets = listOf(0f, 0.5f, 0.5f, 0f)
        xCoords.forEachIndexed { idx, xPos ->
            val stroke = sin((phase + phaseOffsets[idx]) * 2.0 * PI).toFloat() * 0.26f
            // Piston Head
            faces += Math3D.buildCylinder(
                center = Vec3(xPos, 0.05f + stroke, 0.15f),
                radius = 0.19f,
                length = 0.26f,
                segments = 10,
                axis = 1,
                color = pistonGold,
                partId = PartMeshId.ENGINE,
                explodeDir = Vec3(xPos * 0.25f, 0.35f, 0.45f),
                metallic = 0.9f
            )
            // Connecting Rod
            faces += Math3D.buildBox(
                center = Vec3(xPos, -0.32f + stroke * 0.5f, 0.15f),
                size = Vec3(0.08f, 0.48f, 0.08f),
                color = crankSteel,
                partId = PartMeshId.ENGINE,
                explodeDir = Vec3(xPos * 0.25f, 0.10f, 0.45f),
                metallic = 0.85f
            )
        }

        // Crankshaft
        faces += Math3D.buildCylinder(
            center = Vec3(0f, -0.58f, 0.15f),
            radius = 0.13f,
            length = 2.35f,
            segments = 10,
            axis = 0,
            color = crankSteel,
            partId = PartMeshId.ENGINE,
            explodeDir = Vec3(0f, -0.45f, 0.4f),
            metallic = 0.9f,
            rotationOffsetRad = (phase * 2.0 * PI).toFloat()
        )

        // Cylinder Head + Red DOHC Valve Cover (Explodes Upward!)
        faces += Math3D.buildBox(Vec3(0f, 0.46f, 0f), Vec3(2.18f, 0.34f, 0.98f), Color(0xFFCBD5E1), PartMeshId.ENGINE, Vec3(0f, 0.72f, 0f), metallic = 0.85f)
        faces += Math3D.buildBox(Vec3(0f, 0.78f, 0f), Vec3(2.05f, 0.26f, 0.86f), valveCoverRed, PartMeshId.ENGINE, Vec3(0f, 1.15f, 0f), metallic = 0.55f)

        return faces
    }

    private fun buildBrake3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val spin = (phase * 2.0 * PI).toFloat()
        val clamp = (sin(phase * 2.0 * PI).toFloat() * 0.05f)
        val rotorSteel = Color(0xFFCBD5E1)
        val hubDark = Color(0xFF334155)
        val caliperRed = Color(0xFFEF4444)
        val padCopper = Color(0xFFF59E0B)

        // Ventilated Brake Rotor Disc
        faces += Math3D.buildCylinder(Vec3(0f, 0f, 0f), 1.28f, 0.18f, 18, 2, rotorSteel, PartMeshId.BRAKE, Vec3(0f, 0f, 0f), metallic = 0.92f, rotationOffsetRad = spin)
        // Center Rotor Hat
        faces += Math3D.buildCylinder(Vec3(0f, 0f, 0.14f), 0.54f, 0.26f, 12, 2, hubDark, PartMeshId.BRAKE, Vec3(0f, 0f, 0.45f), metallic = 0.6f, rotationOffsetRad = spin)

        // Inner & Outer Brake Pads (Kampas Rem)
        faces += Math3D.buildBox(Vec3(0.88f, 0.36f, 0.20f + clamp), Vec3(0.46f, 0.72f, 0.12f), padCopper, PartMeshId.BRAKE, Vec3(0.45f, 0.15f, 0.55f), metallic = 0.5f)
        faces += Math3D.buildBox(Vec3(0.88f, 0.36f, -0.20f - clamp), Vec3(0.46f, 0.72f, 0.12f), padCopper, PartMeshId.BRAKE, Vec3(0.45f, 0.15f, -0.55f), metallic = 0.5f)

        // Performance Brake Caliper Housing
        faces += Math3D.buildBox(Vec3(1.06f, 0.36f, 0f), Vec3(0.56f, 0.98f, 0.72f), caliperRed, PartMeshId.BRAKE, Vec3(0.85f, 0.25f, 0f), metallic = 0.55f)

        return faces
    }

    private fun buildSuspension3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val compress = sin(phase * 2.0 * PI).toFloat() * 0.18f
        val springOrange = Color(0xFFFF7A18)
        val pistonChrome = Color(0xFFE2E8F0)
        val damperDark = Color(0xFF334155)
        val mountCyan = Color(0xFF00D4FF)

        // Top Mount Plate
        faces += Math3D.buildCylinder(Vec3(0f, 1.18f - compress * 0.5f, 0f), 0.58f, 0.18f, 12, 1, mountCyan, PartMeshId.SUSPENSION, Vec3(0f, 0.75f, 0f), metallic = 0.7f)
        // Lower Damper Tube
        faces += Math3D.buildCylinder(Vec3(0f, -0.62f, 0f), 0.24f, 1.18f, 12, 1, damperDark, PartMeshId.SUSPENSION, Vec3(0f, -0.55f, 0f), metallic = 0.65f)
        // Inner Chrome Hydraulic Piston Rod
        faces += Math3D.buildCylinder(Vec3(0f, 0.36f - compress * 0.3f, 0f), 0.11f, 1.48f, 10, 1, pistonChrome, PartMeshId.SUSPENSION, Vec3(0f, 0.15f, 0f), metallic = 0.95f)

        // Helical Coil Spring (7 Rings compressing & expanding!)
        val coils = 7
        for (i in 0 until coils) {
            val t = i.toFloat() / (coils - 1)
            val y = -0.35f + t * (1.35f - compress)
            faces += Math3D.buildCylinder(
                center = Vec3(0f, y, 0f),
                radius = 0.52f,
                length = 0.10f,
                segments = 14,
                axis = 1,
                color = springOrange,
                partId = PartMeshId.SUSPENSION,
                explodeDir = Vec3(0f, (t - 0.5f) * 0.6f, 0.65f),
                metallic = 0.65f,
                includeCaps = false
            )
        }

        // Bottom Mounting Eye
        faces += Math3D.buildCylinder(Vec3(0f, -1.28f, 0f), 0.22f, 0.36f, 10, 2, mountCyan, PartMeshId.SUSPENSION, Vec3(0f, -0.85f, 0f), metallic = 0.7f)

        return faces
    }

    private fun buildBattery3D(): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val caseDark = Color(0xFF1E293B)
        val lidBlue = Color(0xFF0284C7)
        val positiveRed = Color(0xFFEF4444)
        val negativeSlate = Color(0xFF94A3B8)
        val leadPlate = Color(0xFF38BDF8)

        // Outer Battery Casing
        faces += Math3D.buildBox(Vec3(0f, -0.10f, 0f), Vec3(1.85f, 1.25f, 1.15f), caseDark, PartMeshId.BATTERY, Vec3(0f, -0.45f, 0f), metallic = 0.2f, alpha = 0.80f)

        // 6 Internal Lead-Acid Cell Plates (Visible on Explode!)
        for (i in 0 until 6) {
            val x = -0.70f + i * 0.28f
            faces += Math3D.buildBox(Vec3(x, -0.05f, 0f), Vec3(0.14f, 0.96f, 0.88f), leadPlate, PartMeshId.BATTERY, Vec3((i - 2.5f) * 0.12f, 0.25f, 0.45f), metallic = 0.85f)
        }

        // Top Lid
        faces += Math3D.buildBox(Vec3(0f, 0.62f, 0f), Vec3(1.90f, 0.20f, 1.20f), lidBlue, PartMeshId.BATTERY, Vec3(0f, 0.78f, 0f), metallic = 0.4f)

        // Positive (+) Terminal Red & Negative (-) Terminal Lead
        faces += Math3D.buildCylinder(Vec3(0.62f, 0.88f, 0.30f), 0.12f, 0.32f, 10, 1, positiveRed, PartMeshId.BATTERY, Vec3(0.25f, 1.05f, 0.2f), metallic = 0.8f)
        faces += Math3D.buildCylinder(Vec3(-0.62f, 0.88f, 0.30f), 0.12f, 0.32f, 10, 1, negativeSlate, PartMeshId.BATTERY, Vec3(-0.25f, 1.05f, 0.2f), metallic = 0.8f)

        return faces
    }

    private fun buildRadiator3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val spin = (phase * 4.0 * PI).toFloat()
        val tankDark = Color(0xFF1E293B)
        val finCyan = Color(0xFF06B6D4)
        val capAmber = Color(0xFFFF7A18)
        val fanBlade = Color(0xFFE2E8F0)

        // Top & Bottom Coolant Tanks
        faces += Math3D.buildBox(Vec3(0f, 0.92f, 0f), Vec3(2.15f, 0.28f, 0.46f), tankDark, PartMeshId.RADIATOR, Vec3(0f, 0.65f, 0f), metallic = 0.35f)
        faces += Math3D.buildBox(Vec3(0f, -0.92f, 0f), Vec3(2.15f, 0.28f, 0.46f), tankDark, PartMeshId.RADIATOR, Vec3(0f, -0.65f, 0f), metallic = 0.35f)

        // Pressure Cap on Top
        faces += Math3D.buildCylinder(Vec3(0.75f, 1.14f, 0f), 0.16f, 0.18f, 10, 1, capAmber, PartMeshId.RADIATOR, Vec3(0.2f, 0.95f, 0f), metallic = 0.8f)

        // Aluminum Cooling Core Bars
        for (i in -3..3) {
            faces += Math3D.buildBox(Vec3(i * 0.28f, 0f, 0f), Vec3(0.14f, 1.56f, 0.32f), finCyan, PartMeshId.RADIATOR, Vec3(i * 0.05f, 0f, 0f), metallic = 0.85f)
        }

        // Spinning Cooling Fan on Back Side
        faces += Math3D.buildCylinder(Vec3(0f, 0f, -0.45f), 0.24f, 0.22f, 10, 2, tankDark, PartMeshId.RADIATOR, Vec3(0f, 0f, -0.85f), metallic = 0.5f)
        for (i in 0 until 5) {
            val angle = spin + (2.0 * PI * i / 5.0).toFloat()
            faces += Math3D.buildBox(
                center = Vec3(cos(angle) * 0.52f, sin(angle) * 0.52f, -0.45f),
                size = Vec3(0.32f, 0.32f, 0.08f),
                color = fanBlade,
                partId = PartMeshId.RADIATOR,
                explodeDir = Vec3(cos(angle) * 0.2f, sin(angle) * 0.2f, -0.85f),
                metallic = 0.7f
            )
        }

        return faces
    }

    private fun buildTransmission3D(phase: Float): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val spinA = (phase * 2.0 * PI).toFloat()
        val spinB = -(phase * 2.0 * PI * 1.4f).toFloat()
        val gearGold = Color(0xFFF59E0B)
        val gearSilver = Color(0xFFCBD5E1)
        val shaftCyan = Color(0xFF38BDF8)

        // Input & Output Shafts
        faces += Math3D.buildCylinder(Vec3(-0.55f, 0.25f, 0f), 0.14f, 2.2f, 10, 2, shaftCyan, PartMeshId.TRANSMISSION, Vec3(-0.35f, 0.2f, 0f), metallic = 0.9f)
        faces += Math3D.buildCylinder(Vec3(0.55f, -0.25f, 0f), 0.14f, 2.2f, 10, 2, shaftCyan, PartMeshId.TRANSMISSION, Vec3(0.35f, -0.2f, 0f), metallic = 0.9f)

        // Drive Gear 1 (Large Gold) + Teeth
        faces += Math3D.buildCylinder(Vec3(-0.55f, 0.25f, 0.35f), 0.64f, 0.28f, 14, 2, gearGold, PartMeshId.TRANSMISSION, Vec3(-0.4f, 0.2f, 0.55f), metallic = 0.85f, rotationOffsetRad = spinA)
        for (i in 0 until 8) {
            val a = spinA + (2.0 * PI * i / 8.0).toFloat()
            faces += Math3D.buildBox(Vec3(-0.55f + cos(a) * 0.70f, 0.25f + sin(a) * 0.70f, 0.35f), Vec3(0.18f, 0.18f, 0.24f), gearGold, PartMeshId.TRANSMISSION, Vec3(-0.4f, 0.2f, 0.55f), metallic = 0.85f)
        }

        // Driven Gear 2 (Meshed Silver) + Teeth
        faces += Math3D.buildCylinder(Vec3(0.55f, -0.25f, 0.35f), 0.48f, 0.28f, 12, 2, gearSilver, PartMeshId.TRANSMISSION, Vec3(0.4f, -0.2f, 0.55f), metallic = 0.9f, rotationOffsetRad = spinB)
        for (i in 0 until 6) {
            val a = spinB + (2.0 * PI * i / 6.0).toFloat()
            faces += Math3D.buildBox(Vec3(0.55f + cos(a) * 0.54f, -0.25f + sin(a) * 0.54f, 0.35f), Vec3(0.18f, 0.18f, 0.24f), gearSilver, PartMeshId.TRANSMISSION, Vec3(0.4f, -0.2f, 0.55f), metallic = 0.9f)
        }

        // Secondary Gear Pair (Back)
        faces += Math3D.buildCylinder(Vec3(-0.55f, 0.25f, -0.35f), 0.45f, 0.26f, 12, 2, gearSilver, PartMeshId.TRANSMISSION, Vec3(-0.4f, 0.2f, -0.55f), metallic = 0.9f, rotationOffsetRad = spinA)
        faces += Math3D.buildCylinder(Vec3(0.55f, -0.25f, -0.35f), 0.66f, 0.26f, 14, 2, gearGold, PartMeshId.TRANSMISSION, Vec3(0.4f, -0.2f, -0.55f), metallic = 0.85f, rotationOffsetRad = spinB)

        return faces
    }
}
