package com.example.route.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.route.model.EmergencyContact
import com.example.route.model.FacilityPOI
import com.example.route.model.FacilityType
import com.example.route.model.GuardianState
import com.example.route.model.IncidentCategory
import com.example.route.model.IncidentReport
import com.example.route.model.RouteOption
import com.example.route.model.RouteType
import com.example.route.model.SafetyAudit
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AppUiState(
    val useGoogleMaps: Boolean = true,
    val origin: String = "Connaught Place, New Delhi",
    val destination: String = "South Extension, New Delhi",
    val isRouteSearching: Boolean = false,
    val routes: List<RouteOption> = emptyList(),
    val selectedRoute: RouteOption? = null,
    val isRouteDrawerExpanded: Boolean = false,
    val selectedFacilityFilter: FacilityType? = null,
    val facilities: List<FacilityPOI> = emptyList(),
    val incidentReports: List<IncidentReport> = emptyList(),
    val isSosActive: Boolean = false,
    val sosCountdown: Int = 3,
    val isSosTriggered: Boolean = false,
    val isFakeCallActive: Boolean = false,
    val guardianState: GuardianState = GuardianState(),
    val isAuditSheetOpen: Boolean = false,
    val emergencyContacts: List<EmergencyContact> = emptyList(),
    val currentAreaSafetyScore: Int = 87
)

class AppViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    // Backward compatibility property for direct map toggle
    val useGoogleMaps: StateFlow<Boolean> = MutableStateFlow(true)

    init {
        loadMockData()
    }

    private fun loadMockData() {
        val mockFacilities = listOf(
            FacilityPOI("f1", "Connaught Place Police Station", FacilityType.POLICE, "Block B, CP", "011-23340000", 180, 28.6315, 77.2167),
            FacilityPOI("f2", "Dr. Ram Manohar Lohia Hospital", FacilityType.HOSPITAL, "Baba Kharak Singh Marg", "011-23365525", 850, 28.6250, 77.2025),
            FacilityPOI("f3", "Women Special Help Desk - CP", FacilityType.WOMEN_HELP_DESK, "Near Metro Gate 4", "1091", 220, 28.6320, 77.2180),
            FacilityPOI("f4", "Rajiv Chowk Metro Station", FacilityType.METRO_STATION, "Radial Road 1", "011-23417910", 120, 28.6328, 77.2195),
            FacilityPOI("f5", "Apollo 24/7 Pharmacy", FacilityType.PHARMACY, "Inner Circle, Block F", "011-45678900", 310, 28.6300, 77.2200)
        )

        val mockIncidents = listOf(
            IncidentReport("r1", IncidentCategory.POOR_LIGHTING, "Streetlights non-functional for 3 days", "The walkway behind the bus stop is completely pitch black after 8 PM.", "Janpath Lane", 28.6270, 77.2190, "25 mins ago", upvotes = 14, isVerified = true),
            IncidentReport("r2", IncidentCategory.SAFE_HAVEN, "24/7 Well-Lit PCR Van & Guarded Kiosk", "Active police patrolling and well-illuminated commercial strip.", "Barakhamba Road", 28.6305, 77.2240, "1 hour ago", upvotes = 28, isVerified = true),
            IncidentReport("r3", IncidentCategory.DESERTED_AREA, "Construction blockage & low footfall", "Pedestrian sidewalk diverted through poorly lit construction passage.", "Tolstoy Marg", 28.6240, 77.2220, "3 hours ago", upvotes = 9, isVerified = false),
            IncidentReport("r4", IncidentCategory.HARASSMENT, "Catcalling reported near underpass", "Group of loiterers near the subway entry after 9:30 PM.", "Mandi House Subway", 28.6255, 77.2340, "Yesterday", upvotes = 32, isVerified = true)
        )

        val mockContacts = listOf(
            EmergencyContact("c1", "Mom", "+91 98765 43210", "Mother", isPrimary = true),
            EmergencyContact("c2", "Pooja Sharma", "+91 98123 45678", "Sister"),
            EmergencyContact("c3", "Rohan (Friend)", "+91 99887 76655", "Friend")
        )

        _uiState.update {
            it.copy(
                facilities = mockFacilities,
                incidentReports = mockIncidents,
                emergencyContacts = mockContacts
            )
        }
    }

    fun toggleMapProvider(useGoogle: Boolean) {
        _uiState.update { it.copy(useGoogleMaps = useGoogle) }
    }

    fun setOrigin(value: String) {
        _uiState.update { it.copy(origin = value) }
    }

    fun setDestination(value: String) {
        _uiState.update { it.copy(destination = value) }
    }

    fun searchRoutes(origin: String, destination: String) {
        _uiState.update { it.copy(isRouteSearching = true, origin = origin, destination = destination) }

        viewModelScope.launch {
            delay(900) // Realistic calculation animation delay

            val routes = listOf(
                RouteOption(
                    id = "route_safety",
                    title = "Safety Priority",
                    subtitle = "Maximum lighting & commercial avenues",
                    type = RouteType.SAFETY_PRIORITY,
                    durationMinutes = 22,
                    distanceKm = 4.8,
                    safetyScore = 94,
                    lightingScore = 96,
                    crowdScore = 88,
                    riskFactors = listOf("Adds ~3 mins vs shortest route"),
                    highlights = listOf("100% Well-lit streets", "Passes 2 Police Booths", "Wide footpaths"),
                    polylineCoordinates = listOf(
                        Pair(28.6139, 77.2090),
                        Pair(28.6180, 77.2150),
                        Pair(28.6250, 77.2200),
                        Pair(28.6315, 77.2167)
                    )
                ),
                RouteOption(
                    id = "route_balanced",
                    title = "Balanced Route",
                    subtitle = "Optimal trade-off between time & safety",
                    type = RouteType.BALANCED,
                    durationMinutes = 19,
                    distanceKm = 4.2,
                    safetyScore = 84,
                    lightingScore = 82,
                    crowdScore = 79,
                    riskFactors = listOf("1 moderately lit section (200m)"),
                    highlights = listOf("Main arterial roads", "Transit hub access"),
                    polylineCoordinates = listOf(
                        Pair(28.6139, 77.2090),
                        Pair(28.6200, 77.2120),
                        Pair(28.6280, 77.2150),
                        Pair(28.6315, 77.2167)
                    )
                ),
                RouteOption(
                    id = "route_fastest",
                    title = "Fastest Route",
                    subtitle = "Shortest path, tolerates lower lighting",
                    type = RouteType.TIME_PRIORITY,
                    durationMinutes = 16,
                    distanceKm = 3.6,
                    safetyScore = 62,
                    lightingScore = 54,
                    crowdScore = 48,
                    riskFactors = listOf("Low lighting on 2 alleyways", "Low footfall after 8 PM"),
                    highlights = listOf("Fastest ETA"),
                    polylineCoordinates = listOf(
                        Pair(28.6139, 77.2090),
                        Pair(28.6220, 77.2070),
                        Pair(28.6300, 77.2100),
                        Pair(28.6315, 77.2167)
                    )
                )
            )

            _uiState.update {
                it.copy(
                    isRouteSearching = false,
                    routes = routes,
                    selectedRoute = routes.first(),
                    isRouteDrawerExpanded = true
                )
            }
        }
    }

    fun selectRoute(route: RouteOption) {
        _uiState.update { it.copy(selectedRoute = route) }
    }

    fun setRouteDrawerExpanded(expanded: Boolean) {
        _uiState.update { it.copy(isRouteDrawerExpanded = expanded) }
    }

    fun toggleFacilityFilter(type: FacilityType?) {
        _uiState.update {
            it.copy(selectedFacilityFilter = if (it.selectedFacilityFilter == type) null else type)
        }
    }

    fun triggerSos() {
        _uiState.update { it.copy(isSosActive = true, sosCountdown = 3, isSosTriggered = false) }

        viewModelScope.launch {
            for (i in 3 downTo 1) {
                _uiState.update { it.copy(sosCountdown = i) }
                delay(1000)
            }
            if (_uiState.value.isSosActive) {
                _uiState.update { it.copy(isSosTriggered = true) }
            }
        }
    }

    fun cancelSos() {
        _uiState.update { it.copy(isSosActive = false, isSosTriggered = false) }
    }

    fun toggleGuardianMode() {
        _uiState.update {
            val nextActive = !it.guardianState.isActive
            it.copy(
                guardianState = it.guardianState.copy(
                    isActive = nextActive,
                    destinationName = if (nextActive) it.destination.ifBlank { "Home" } else "",
                    estimatedArrivalMinutes = if (nextActive) 25 else 0
                )
            )
        }
    }

    fun triggerFakeCall() {
        _uiState.update { it.copy(isFakeCallActive = true) }
    }

    fun dismissFakeCall() {
        _uiState.update { it.copy(isFakeCallActive = false) }
    }

    fun openAuditSheet() {
        _uiState.update { it.copy(isAuditSheetOpen = true) }
    }

    fun closeAuditSheet() {
        _uiState.update { it.copy(isAuditSheetOpen = false) }
    }

    fun submitAudit(audit: SafetyAudit) {
        _uiState.update { it.copy(isAuditSheetOpen = false) }
    }

    fun upvoteIncident(reportId: String) {
        _uiState.update { state ->
            val updated = state.incidentReports.map {
                if (it.id == reportId) it.copy(upvotes = it.upvotes + 1) else it
            }
            state.copy(incidentReports = updated)
        }
    }

    fun addIncidentReport(report: IncidentReport) {
        _uiState.update { state ->
            state.copy(incidentReports = listOf(report) + state.incidentReports)
        }
    }
}
