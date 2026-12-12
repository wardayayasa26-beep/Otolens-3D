package com.example.model

enum class VehicleType(
    val displayName: String,
    val tagline: String,
    val wheelConfig: String,
    val powerSummary: String
) {
    MOTOR(
        displayName = "Motor",
        tagline = "Sepeda Motor 2 Roda",
        wheelConfig = "2 Roda • 1-2 Silinder",
        powerSummary = "110–250 cc Bensin"
    ),
    MOBIL(
        displayName = "Mobil",
        tagline = "Mobil Penumpang",
        wheelConfig = "4 Roda • 4 Silinder",
        powerSummary = "1.2–2.0L DOHC / Hybrid"
    ),
    BUS(
        displayName = "Bus",
        tagline = "Bus Penumpang Besar",
        wheelConfig = "6 Ban • Rear Engine",
        powerSummary = "7.0–12.0L Diesel Turbo"
    ),
    TRUK(
        displayName = "Truk",
        tagline = "Truk Kargo & Logistik",
        wheelConfig = "6+ Ban • Heavy Duty",
        powerSummary = "4.0–10.0L Diesel Torsi Tinggi"
    )
}

enum class ComponentCategory(val label: String) {
    RODA_BAN("Roda & Ban"),
    MESIN("Mesin & Pendingin"),
    REM_SUSPENSI("Rem & Kaki-kaki"),
    KELISTRIKAN("Aki & Penggerak")
}

enum class PartMeshId {
    TIRE,
    RIM,
    ENGINE,
    BRAKE,
    SUSPENSION,
    BATTERY,
    RADIATOR,
    TRANSMISSION
}

enum class RiskSeverity(val label: String) {
    KRITIS("KRITIS"),
    TINGGI("TINGGI"),
    SEDANG("SEDANG")
}

data class Vec3(
    val x: Float,
    val y: Float,
    val z: Float
) {
    operator fun plus(other: Vec3) = Vec3(x + other.x, y + other.y, z + other.z)
    operator fun minus(other: Vec3) = Vec3(x - other.x, y - other.y, z - other.z)
    operator fun times(scalar: Float) = Vec3(x * scalar, y * scalar, z * scalar)

    fun dot(other: Vec3): Float = x * other.x + y * other.y + z * other.z

    fun cross(other: Vec3): Vec3 = Vec3(
        y * other.z - z * other.y,
        z * other.x - x * other.z,
        x * other.y - y * other.x
    )

    fun normalized(): Vec3 {
        val len = kotlin.math.sqrt((x * x + y * y + z * z).toDouble()).toFloat()
        return if (len > 1e-6f) Vec3(x / len, y / len, z / len) else Vec3(0f, 1f, 0f)
    }
}

data class SpecItem(
    val label: String,
    val value: String
)

data class VehicleComponent(
    val id: String,
    val vehicleType: VehicleType,
    val partMeshId: PartMeshId,
    val name: String,
    val subtitle: String,
    val category: ComponentCategory,
    val riskSeverity: RiskSeverity,
    val whatIsIt: String,
    val howItWorks: String,
    val warningSigns: List<String>,
    val emergencyActions: List<String>,
    val preventiveCare: List<String>,
    val specs: List<SpecItem>,
    val hotspot3D: Vec3,
    val quickQuestions: List<String>
)
