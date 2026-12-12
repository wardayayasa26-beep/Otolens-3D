package com.example.engine3d

import androidx.compose.ui.graphics.Color
import com.example.model.PartMeshId
import com.example.model.Vec3
import com.example.model.VehicleType

object VehicleMeshBuilder {

    fun buildVehicle(type: VehicleType): List<Face3D> = when (type) {
        VehicleType.MOTOR -> buildMotorcycle()
        VehicleType.MOBIL -> buildCar()
        VehicleType.BUS -> buildBus()
        VehicleType.TRUK -> buildTruck()
    }

    private fun buildMotorcycle(): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val bodyRed = Color(0xFFE84A27)
        val darkFrame = Color(0xFF334155)
        val seatDark = Color(0xFF1E293B)
        val chrome = Color(0xFFCBD5E1)
        val engineSilver = Color(0xFF94A3B8)
        val springOrange = Color(0xFFFF7A18)
        val batteryBlue = Color(0xFF38BDF8)
        val radTeal = Color(0xFF0EA5E9)
        val transGold = Color(0xFFF59E0B)
        val headlightGlow = Color(0xFFFEF08A)

        // Front & Rear Wheels (Ban, Velg, Rem)
        faces += Math3D.buildWheelAssembly(
            center = Vec3(1.18f, -0.58f, 0f),
            tireRadius = 0.52f,
            tireWidth = 0.22f,
            explodeDir = Vec3(0.45f, -0.15f, 0f)
        )
        faces += Math3D.buildWheelAssembly(
            center = Vec3(-1.18f, -0.58f, 0f),
            tireRadius = 0.54f,
            tireWidth = 0.28f,
            explodeDir = Vec3(-0.45f, -0.15f, 0f)
        )

        // Chassis / Main Frame + Swingarm
        faces += Math3D.buildBox(Vec3(0.0f, 0.08f, 0f), Vec3(1.45f, 0.20f, 0.24f), darkFrame, explodeDir = Vec3(0f, 0.35f, 0f), metallic = 0.5f)
        faces += Math3D.buildBox(Vec3(-0.72f, -0.45f, 0.17f), Vec3(0.95f, 0.12f, 0.07f), chrome, PartMeshId.TRANSMISSION, Vec3(-0.3f, -0.2f, 0.4f), metallic = 0.7f)
        faces += Math3D.buildBox(Vec3(-0.72f, -0.45f, -0.17f), Vec3(0.95f, 0.12f, 0.07f), darkFrame, PartMeshId.TRANSMISSION, Vec3(-0.3f, -0.2f, -0.4f), metallic = 0.5f)

        // Chain & Sprocket / CVT Housing (Transmission)
        faces += Math3D.buildCylinder(Vec3(-0.32f, -0.48f, -0.22f), 0.17f, 0.10f, 10, 2, transGold, PartMeshId.TRANSMISSION, Vec3(-0.2f, -0.35f, -0.6f), metallic = 0.8f)
        faces += Math3D.buildBox(Vec3(-0.75f, -0.52f, -0.22f), Vec3(0.85f, 0.11f, 0.06f), transGold, PartMeshId.TRANSMISSION, Vec3(-0.25f, -0.35f, -0.6f), metallic = 0.7f)

        // Engine Block (Mesin + Cylinder Head + Exhaust)
        faces += Math3D.buildBox(Vec3(0.05f, -0.44f, 0f), Vec3(0.62f, 0.44f, 0.38f), engineSilver, PartMeshId.ENGINE, Vec3(0f, -0.55f, 0f), metallic = 0.75f)
        faces += Math3D.buildBox(Vec3(0.24f, -0.14f, 0f), Vec3(0.36f, 0.34f, 0.32f), Color(0xFF64748B), PartMeshId.ENGINE, Vec3(0.1f, -0.45f, 0f), metallic = 0.8f)
        // Exhaust Muffler
        faces += Math3D.buildCylinder(Vec3(-0.72f, -0.58f, 0.27f), 0.09f, 0.92f, 10, 0, chrome, PartMeshId.ENGINE, Vec3(-0.2f, -0.5f, 0.55f), metallic = 0.9f)

        // Radiator (Front of Engine)
        faces += Math3D.buildBox(Vec3(0.58f, -0.18f, 0f), Vec3(0.11f, 0.44f, 0.36f), radTeal, PartMeshId.RADIATOR, Vec3(0.55f, -0.1f, 0f), metallic = 0.6f)

        // Front Telescopic Fork Suspension & Rear Monoshock
        faces += Math3D.buildCylinder(Vec3(0.95f, 0.05f, 0.16f), 0.055f, 1.05f, 8, 1, springOrange, PartMeshId.SUSPENSION, Vec3(0.45f, 0.2f, 0.25f), metallic = 0.8f)
        faces += Math3D.buildCylinder(Vec3(0.95f, 0.05f, -0.16f), 0.055f, 1.05f, 8, 1, springOrange, PartMeshId.SUSPENSION, Vec3(0.45f, 0.2f, -0.25f), metallic = 0.8f)
        faces += Math3D.buildCylinder(Vec3(-0.48f, -0.22f, 0f), 0.085f, 0.48f, 8, 1, springOrange, PartMeshId.SUSPENSION, Vec3(-0.35f, 0.1f, 0.35f), metallic = 0.6f)

        // Battery (Under Seat)
        faces += Math3D.buildBox(Vec3(-0.35f, 0.02f, 0f), Vec3(0.28f, 0.22f, 0.22f), batteryBlue, PartMeshId.BATTERY, Vec3(-0.35f, 0.35f, 0.55f), metallic = 0.35f)

        // Fuel Tank, Body Fairing & Seat (Explodes Upward so internal parts shine!)
        faces += Math3D.buildBox(Vec3(0.28f, 0.42f, 0f), Vec3(0.76f, 0.36f, 0.44f), bodyRed, explodeDir = Vec3(0.1f, 0.85f, 0f), metallic = 0.55f)
        faces += Math3D.buildBox(Vec3(-0.56f, 0.34f, 0f), Vec3(0.95f, 0.18f, 0.38f), seatDark, explodeDir = Vec3(-0.15f, 0.90f, 0f), metallic = 0.15f)
        faces += Math3D.buildBox(Vec3(-1.08f, 0.42f, 0f), Vec3(0.42f, 0.18f, 0.32f), bodyRed, explodeDir = Vec3(-0.35f, 0.85f, 0f), metallic = 0.55f)

        // Handlebars & Headlight
        faces += Math3D.buildCylinder(Vec3(0.84f, 0.62f, 0f), 0.035f, 0.86f, 8, 2, chrome, explodeDir = Vec3(0.3f, 0.85f, 0f), metallic = 0.8f)
        faces += Math3D.buildBox(Vec3(1.10f, 0.38f, 0f), Vec3(0.22f, 0.24f, 0.28f), headlightGlow, explodeDir = Vec3(0.6f, 0.65f, 0f), metallic = 0.4f)

        return faces
    }

    private fun buildCar(): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val bodyBlue = Color(0xFF2563EB)
        val glassTint = Color(0xFF7DD3FC)
        val chassisDark = Color(0xFF1E293B)
        val engineMetal = Color(0xFF94A3B8)
        val springOrange = Color(0xFFFF7A18)
        val radCyan = Color(0xFF06B6D4)
        val batterySky = Color(0xFF38BDF8)
        val transGold = Color(0xFFF59E0B)

        // 4 Wheels (Front Left/Right, Rear Left/Right)
        val wheelPositions = listOf(
            Vec3(1.12f, -0.45f, 0.86f),
            Vec3(1.12f, -0.45f, -0.86f),
            Vec3(-1.12f, -0.45f, 0.86f),
            Vec3(-1.12f, -0.45f, -0.86f)
        )
        wheelPositions.forEach { pos ->
            faces += Math3D.buildWheelAssembly(
                center = pos,
                tireRadius = 0.42f,
                tireWidth = 0.26f,
                explodeDir = Vec3(pos.x * 0.22f, -0.15f, if (pos.z > 0) 0.25f else -0.25f)
            )
        }

        // Chassis Floor Pan
        faces += Math3D.buildBox(Vec3(0f, -0.42f, 0f), Vec3(3.1f, 0.14f, 1.38f), chassisDark, explodeDir = Vec3(0f, -0.45f, 0f), metallic = 0.3f)

        // Suspension Struts (4 corners)
        wheelPositions.forEach { pos ->
            faces += Math3D.buildCylinder(
                center = Vec3(pos.x, -0.08f, pos.z * 0.72f),
                radius = 0.075f,
                length = 0.56f,
                segments = 8,
                axis = 1,
                color = springOrange,
                partId = PartMeshId.SUSPENSION,
                explodeDir = Vec3(pos.x * 0.18f, 0.15f, pos.z * 0.35f),
                metallic = 0.65f
            )
        }

        // Front Engine Block (Mesin DOHC)
        faces += Math3D.buildBox(Vec3(1.10f, -0.05f, 0.0f), Vec3(0.76f, 0.52f, 0.72f), engineMetal, PartMeshId.ENGINE, Vec3(0.55f, 0.18f, 0f), metallic = 0.8f)
        faces += Math3D.buildBox(Vec3(1.10f, 0.24f, 0.0f), Vec3(0.62f, 0.12f, 0.56f), Color(0xFFEF4444), PartMeshId.ENGINE, Vec3(0.55f, 0.35f, 0f), metallic = 0.5f)

        // Radiator (Very front of car)
        faces += Math3D.buildBox(Vec3(1.62f, -0.08f, 0.0f), Vec3(0.12f, 0.48f, 0.92f), radCyan, PartMeshId.RADIATOR, Vec3(0.95f, 0.05f, 0f), metallic = 0.6f)

        // Battery (12V Aki in Engine Bay side)
        faces += Math3D.buildBox(Vec3(1.22f, -0.02f, 0.54f), Vec3(0.32f, 0.28f, 0.24f), batterySky, PartMeshId.BATTERY, Vec3(0.55f, 0.25f, 0.65f), metallic = 0.3f)

        // Transmission & Driveshaft (Center tunnel)
        faces += Math3D.buildBox(Vec3(0.38f, -0.24f, 0.0f), Vec3(0.65f, 0.34f, 0.42f), transGold, PartMeshId.TRANSMISSION, Vec3(0.0f, -0.45f, 0f), metallic = 0.75f)
        faces += Math3D.buildCylinder(Vec3(-0.42f, -0.34f, 0.0f), 0.07f, 1.25f, 8, 0, Color(0xFFCBD5E1), PartMeshId.TRANSMISSION, Vec3(-0.2f, -0.55f, 0f), metallic = 0.8f)

        // Lower Body Shell (Explodes Upward to reveal engine, radiator, aki, suspension!)
        faces += Math3D.buildBox(Vec3(0f, 0.04f, 0f), Vec3(3.48f, 0.56f, 1.56f), bodyBlue, explodeDir = Vec3(0f, 0.95f, 0f), metallic = 0.6f, alpha = 0.88f)
        // Upper Cabin & Roof
        faces += Math3D.buildBox(Vec3(-0.22f, 0.62f, 0f), Vec3(1.78f, 0.58f, 1.38f), bodyBlue, explodeDir = Vec3(0f, 1.25f, 0f), metallic = 0.6f, alpha = 0.86f)
        // Front & Rear Windshields
        faces += Math3D.buildBox(Vec3(0.68f, 0.58f, 0f), Vec3(0.12f, 0.48f, 1.26f), glassTint, explodeDir = Vec3(0.2f, 1.25f, 0f), metallic = 0.9f, alpha = 0.72f, isGlass = true)
        faces += Math3D.buildBox(Vec3(-1.12f, 0.58f, 0f), Vec3(0.12f, 0.46f, 1.24f), glassTint, explodeDir = Vec3(-0.2f, 1.25f, 0f), metallic = 0.9f, alpha = 0.72f, isGlass = true)
        // Headlights & Taillights
        faces += Math3D.buildBox(Vec3(1.75f, 0.06f, 0.52f), Vec3(0.08f, 0.18f, 0.34f), Color(0xFFFEF08A), explodeDir = Vec3(0.3f, 0.95f, 0f))
        faces += Math3D.buildBox(Vec3(1.75f, 0.06f, -0.52f), Vec3(0.08f, 0.18f, 0.34f), Color(0xFFFEF08A), explodeDir = Vec3(0.3f, 0.95f, 0f))
        faces += Math3D.buildBox(Vec3(-1.75f, 0.08f, 0.54f), Vec3(0.08f, 0.18f, 0.34f), Color(0xFFEF4444), explodeDir = Vec3(-0.3f, 0.95f, 0f))
        faces += Math3D.buildBox(Vec3(-1.75f, 0.08f, -0.54f), Vec3(0.08f, 0.18f, 0.34f), Color(0xFFEF4444), explodeDir = Vec3(-0.3f, 0.95f, 0f))

        return faces
    }

    private fun buildBus(): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val busTeal = Color(0xFF0D9488)
        val busAccent = Color(0xFFF59E0B)
        val glassTint = Color(0xFF7DD3FC)
        val chassisDark = Color(0xFF1E293B)
        val engineSilver = Color(0xFF94A3B8)
        val springOrange = Color(0xFFFF7A18)
        val radCyan = Color(0xFF06B6D4)
        val batterySky = Color(0xFF38BDF8)
        val transGold = Color(0xFFEAB308)

        // Front Wheels (Single)
        faces += Math3D.buildWheelAssembly(Vec3(1.45f, -0.56f, 0.88f), 0.44f, 0.24f, Vec3(0.25f, -0.15f, 0.25f))
        faces += Math3D.buildWheelAssembly(Vec3(1.45f, -0.56f, -0.88f), 0.44f, 0.24f, Vec3(0.25f, -0.15f, -0.25f))
        // Rear Wheels (Dual Heavy Duty Tires)
        faces += Math3D.buildWheelAssembly(Vec3(-1.25f, -0.56f, 0.88f), 0.45f, 0.22f, Vec3(-0.25f, -0.15f, 0.25f), isDual = true)
        faces += Math3D.buildWheelAssembly(Vec3(-1.25f, -0.56f, -0.88f), 0.45f, 0.22f, Vec3(-0.25f, -0.15f, -0.25f), isDual = true)

        // Heavy Bus Ladder Chassis
        faces += Math3D.buildBox(Vec3(0f, -0.45f, 0f), Vec3(4.2f, 0.18f, 1.32f), chassisDark, explodeDir = Vec3(0f, -0.45f, 0f))

        // Air Suspension Bellows (4 corners)
        listOf(
            Vec3(1.45f, -0.18f, 0.62f),
            Vec3(1.45f, -0.18f, -0.62f),
            Vec3(-1.25f, -0.18f, 0.62f),
            Vec3(-1.25f, -0.18f, -0.62f)
        ).forEach { pos ->
            faces += Math3D.buildCylinder(pos, 0.14f, 0.38f, 10, 1, springOrange, PartMeshId.SUSPENSION, Vec3(0f, -0.1f, pos.z * 0.45f), metallic = 0.4f)
        }

        // Rear Diesel Turbo Engine (Bus Rear-Engine Layout!)
        faces += Math3D.buildBox(Vec3(-1.72f, -0.10f, 0f), Vec3(0.78f, 0.62f, 0.86f), engineSilver, PartMeshId.ENGINE, Vec3(-0.85f, 0.05f, 0f), metallic = 0.8f)

        // Side/Rear Heavy Radiator
        faces += Math3D.buildBox(Vec3(-1.82f, -0.05f, 0.62f), Vec3(0.55f, 0.56f, 0.14f), radCyan, PartMeshId.RADIATOR, Vec3(-0.6f, 0.05f, 0.85f), metallic = 0.65f)

        // Transmission & Rear Axle Differential
        faces += Math3D.buildBox(Vec3(-1.05f, -0.24f, 0f), Vec3(0.58f, 0.36f, 0.48f), transGold, PartMeshId.TRANSMISSION, Vec3(-0.35f, -0.50f, 0f), metallic = 0.75f)

        // 24V Dual Battery Box (Side Luggage Compartment)
        faces += Math3D.buildBox(Vec3(0.35f, -0.20f, 0.64f), Vec3(0.54f, 0.34f, 0.32f), batterySky, PartMeshId.BATTERY, Vec3(0.1f, -0.15f, 0.85f), metallic = 0.35f)

        // Air Brake Tanks (Under middle chassis)
        faces += Math3D.buildCylinder(Vec3(-0.25f, -0.35f, -0.58f), 0.12f, 0.72f, 10, 0, Color(0xFFEF4444), PartMeshId.BRAKE, Vec3(0f, -0.5f, -0.65f), metallic = 0.6f)

        // Bus High-Deck Body (Explodes Upward!)
        faces += Math3D.buildBox(Vec3(0f, 0.36f, 0f), Vec3(4.36f, 1.28f, 1.58f), busTeal, explodeDir = Vec3(0f, 1.05f, 0f), metallic = 0.45f, alpha = 0.84f)
        // Racing Stripe Accent
        faces += Math3D.buildBox(Vec3(0f, 0.08f, 0f), Vec3(4.40f, 0.16f, 1.61f), busAccent, explodeDir = Vec3(0f, 1.05f, 0f), metallic = 0.5f)
        // Panoramic Front Windshield & Side Windows
        faces += Math3D.buildBox(Vec3(2.19f, 0.44f, 0f), Vec3(0.08f, 0.82f, 1.44f), glassTint, explodeDir = Vec3(0.35f, 1.05f, 0f), metallic = 0.9f, alpha = 0.75f, isGlass = true)
        faces += Math3D.buildBox(Vec3(0.08f, 0.56f, 0.80f), Vec3(3.65f, 0.48f, 0.05f), glassTint, explodeDir = Vec3(0f, 1.05f, 0.25f), metallic = 0.9f, alpha = 0.70f, isGlass = true)
        faces += Math3D.buildBox(Vec3(0.08f, 0.56f, -0.80f), Vec3(3.65f, 0.48f, 0.05f), glassTint, explodeDir = Vec3(0f, 1.05f, -0.25f), metallic = 0.9f, alpha = 0.70f, isGlass = true)
        // Rooftop AC Pod
        faces += Math3D.buildBox(Vec3(0.15f, 1.12f, 0f), Vec3(1.90f, 0.24f, 1.08f), Color(0xFFE2E8F0), explodeDir = Vec3(0f, 1.45f, 0f), metallic = 0.3f)

        return faces
    }

    private fun buildTruck(): List<Face3D> {
        val faces = mutableListOf<Face3D>()
        val cabAmber = Color(0xFFD97706)
        val cargoSlate = Color(0xFFCBD5E1)
        val chassisDark = Color(0xFF1E293B)
        val glassTint = Color(0xFF7DD3FC)
        val engineSilver = Color(0xFF94A3B8)
        val springOrange = Color(0xFFFF7A18)
        val radCyan = Color(0xFF06B6D4)
        val batterySky = Color(0xFF38BDF8)
        val transGold = Color(0xFFEAB308)

        // Front Wheels (Single Heavy)
        faces += Math3D.buildWheelAssembly(Vec3(1.42f, -0.58f, 0.86f), 0.46f, 0.25f, Vec3(0.28f, -0.15f, 0.25f))
        faces += Math3D.buildWheelAssembly(Vec3(1.42f, -0.58f, -0.86f), 0.46f, 0.25f, Vec3(0.28f, -0.15f, -0.25f))
        // Rear Wheels (Dual Heavy Cargo Tires)
        faces += Math3D.buildWheelAssembly(Vec3(-1.18f, -0.58f, 0.88f), 0.48f, 0.24f, Vec3(-0.28f, -0.15f, 0.25f), isDual = true)
        faces += Math3D.buildWheelAssembly(Vec3(-1.18f, -0.58f, -0.88f), 0.48f, 0.24f, Vec3(-0.28f, -0.15f, -0.25f), isDual = true)

        // Heavy Steel Ladder Frame
        faces += Math3D.buildBox(Vec3(0.05f, -0.44f, 0.48f), Vec3(4.15f, 0.18f, 0.16f), chassisDark, explodeDir = Vec3(0f, -0.35f, 0.15f))
        faces += Math3D.buildBox(Vec3(0.05f, -0.44f, -0.48f), Vec3(4.15f, 0.18f, 0.16f), chassisDark, explodeDir = Vec3(0f, -0.35f, -0.15f))

        // Heavy Leaf-Spring Suspension (Per Daun)
        faces += Math3D.buildBox(Vec3(-1.18f, -0.36f, 0.62f), Vec3(1.05f, 0.14f, 0.12f), springOrange, PartMeshId.SUSPENSION, Vec3(-0.15f, -0.35f, 0.55f), metallic = 0.7f)
        faces += Math3D.buildBox(Vec3(-1.18f, -0.36f, -0.62f), Vec3(1.05f, 0.14f, 0.12f), springOrange, PartMeshId.SUSPENSION, Vec3(-0.15f, -0.35f, -0.55f), metallic = 0.7f)
        faces += Math3D.buildBox(Vec3(1.42f, -0.36f, 0.60f), Vec3(0.82f, 0.12f, 0.12f), springOrange, PartMeshId.SUSPENSION, Vec3(0.20f, -0.35f, 0.55f), metallic = 0.7f)

        // Diesel Engine under Cab-Over Cabin
        faces += Math3D.buildBox(Vec3(1.38f, -0.12f, 0f), Vec3(0.78f, 0.58f, 0.74f), engineSilver, PartMeshId.ENGINE, Vec3(0.45f, 0.15f, 0f), metallic = 0.8f)

        // Front Heavy Radiator
        faces += Math3D.buildBox(Vec3(1.94f, -0.05f, 0f), Vec3(0.14f, 0.64f, 0.88f), radCyan, PartMeshId.RADIATOR, Vec3(0.95f, 0.05f, 0f), metallic = 0.65f)

        // Transmission + Propeller Shaft + Rear Gardan (Differential)
        faces += Math3D.buildBox(Vec3(0.68f, -0.26f, 0f), Vec3(0.62f, 0.36f, 0.44f), transGold, PartMeshId.TRANSMISSION, Vec3(0.1f, -0.50f, 0f), metallic = 0.75f)
        faces += Math3D.buildCylinder(Vec3(-0.25f, -0.46f, 0f), 0.075f, 1.45f, 8, 0, Color(0xFF94A3B8), PartMeshId.TRANSMISSION, Vec3(0f, -0.55f, 0f), metallic = 0.8f)
        faces += Math3D.buildCylinder(Vec3(-1.18f, -0.54f, 0f), 0.24f, 0.34f, 10, 2, transGold, PartMeshId.TRANSMISSION, Vec3(-0.25f, -0.60f, 0f), metallic = 0.8f)

        // 24V Dual Battery Rack (Side of Chassis)
        faces += Math3D.buildBox(Vec3(0.32f, -0.34f, 0.74f), Vec3(0.52f, 0.34f, 0.32f), batterySky, PartMeshId.BATTERY, Vec3(0.1f, -0.25f, 0.85f), metallic = 0.35f)

        // Air Brake Reservoir Tank (Opposite side)
        faces += Math3D.buildCylinder(Vec3(0.25f, -0.38f, -0.72f), 0.14f, 0.78f, 10, 0, Color(0xFFEF4444), PartMeshId.BRAKE, Vec3(0.1f, -0.35f, -0.80f), metallic = 0.6f)

        // Truck Cabin (Tilts/Explodes Forward-Upward like real Cab-Over!)
        faces += Math3D.buildBox(Vec3(1.48f, 0.42f, 0f), Vec3(1.18f, 1.24f, 1.54f), cabAmber, explodeDir = Vec3(0.55f, 0.95f, 0f), metallic = 0.55f, alpha = 0.88f)
        faces += Math3D.buildBox(Vec3(2.08f, 0.58f, 0f), Vec3(0.08f, 0.58f, 1.38f), glassTint, explodeDir = Vec3(0.65f, 0.95f, 0f), metallic = 0.9f, alpha = 0.76f, isGlass = true)
        faces += Math3D.buildBox(Vec3(2.09f, -0.18f, 0f), Vec3(0.14f, 0.24f, 1.58f), Color(0xFF334155), explodeDir = Vec3(0.65f, 0.65f, 0f))

        // Large Rear Cargo Box (Explodes Upward & Back)
        faces += Math3D.buildBox(Vec3(-0.76f, 0.48f, 0f), Vec3(2.85f, 1.48f, 1.66f), cargoSlate, explodeDir = Vec3(-0.35f, 1.15f, 0f), metallic = 0.35f, alpha = 0.82f)

        return faces
    }
}
