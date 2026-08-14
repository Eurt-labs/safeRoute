package com.example.route.model

data class RouteOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val type: RouteType,
    val durationMinutes: Int,
    val distanceKm: Double,
    val safetyScore: Int, // 0 - 100
    val lightingScore: Int, // 0 - 100
    val crowdScore: Int, // 0 - 100
    val riskFactors: List<String>,
    val highlights: List<String>,
    val polylineCoordinates: List<Pair<Double, Double>>
)

enum class RouteType {
    SAFETY_PRIORITY,
    BALANCED,
    TIME_PRIORITY
}

data class SafetyAudit(
    val id: String,
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val lightingRating: Int, // 1 - 5
    val opennessRating: Int, // 1 - 5
    val visibilityRating: Int, // 1 - 5
    val crowdRating: Int, // 1 - 5
    val securityPresence: Boolean,
    val publicTransportNearby: Boolean,
    val feelingRating: Int, // 1 - 5
    val comment: String = "",
    val timestamp: String
)

data class IncidentReport(
    val id: String,
    val category: IncidentCategory,
    val title: String,
    val description: String,
    val locationName: String,
    val latitude: Double,
    val longitude: Double,
    val timestamp: String,
    val upvotes: Int = 0,
    val isVerified: Boolean = false,
    val distanceMeters: Int = 250
)

enum class IncidentCategory(val displayName: String, val iconName: String) {
    POOR_LIGHTING("Poor Lighting", "Lightbulb"),
    HARASSMENT("Harassment Incident", "Warning"),
    DESERTED_AREA("Deserted Street", "ExploreOff"),
    BLOCKED_PATH("Blocked Sidewalk", "Block"),
    SUSPICIOUS_ACTIVITY("Suspicious Activity", "VisibilityOff"),
    SAFE_HAVEN("Verified Safe Zone", "Shield")
}

data class FacilityPOI(
    val id: String,
    val name: String,
    val type: FacilityType,
    val address: String,
    val phone: String,
    val distanceMeters: Int,
    val latitude: Double,
    val longitude: Double,
    val isOpen24x7: Boolean = true
)

enum class FacilityType(val label: String) {
    POLICE("Police Station"),
    HOSPITAL("24/7 Hospital"),
    WOMEN_HELP_DESK("Women Help Desk"),
    METRO_STATION("Metro Station"),
    PHARMACY("24/7 Pharmacy")
}

data class EmergencyContact(
    val id: String,
    val name: String,
    val phone: String,
    val relationship: String,
    val isPrimary: Boolean = false
)

data class GuardianState(
    val isActive: Boolean = false,
    val destinationName: String = "",
    val estimatedArrivalMinutes: Int = 0,
    val batteryPercent: Int = 85,
    val activeWatchersCount: Int = 2,
    val lastCheckInMinutesAgo: Int = 1
)
