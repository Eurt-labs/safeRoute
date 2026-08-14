package com.example.route.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.route.ui.AppViewModel
import com.example.route.ui.components.EmergencySOSDialog
import com.example.route.ui.components.FacilityFilterChips
import com.example.route.ui.components.FakeCallDialog
import com.example.route.ui.components.GuardianModeBanner
import com.example.route.ui.components.PulsingSOSButton
import com.example.route.ui.components.QuickAuditBottomSheet
import com.example.route.ui.components.RouteComparisonDrawer
import com.example.route.ui.components.RoutePlannerOverlay
import com.example.route.ui.theme.BrandPrimary
import com.example.route.ui.theme.BrandSecondary
import com.example.route.ui.theme.SafetySafe

@Composable
fun MapScreen(appViewModel: AppViewModel) {
    val uiState by appViewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Base Map View (Google Maps or OpenStreetMap)
        if (uiState.useGoogleMaps) {
            GoogleMapScreen()
        } else {
            OSMMapScreen()
        }

        // 2. Top Section: Route Planner + Facility Filter Chips
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
        ) {
            RoutePlannerOverlay(
                origin = uiState.origin,
                destination = uiState.destination,
                isLoading = uiState.isRouteSearching,
                onOriginChanged = { appViewModel.setOrigin(it) },
                onDestinationChanged = { appViewModel.setDestination(it) },
                onSearchRoutes = { origin, dest -> appViewModel.searchRoutes(origin, dest) },
                onAuditClick = { appViewModel.openAuditSheet() },
                onFakeCallClick = { appViewModel.triggerFakeCall() }
            )

            FacilityFilterChips(
                selectedFilter = uiState.selectedFacilityFilter,
                onFilterSelected = { appViewModel.toggleFacilityFilter(it) }
            )

            // Live Guardian Banner
            AnimatedVisibility(
                visible = uiState.guardianState.isActive,
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                GuardianModeBanner(
                    guardianState = uiState.guardianState,
                    onStopTracking = { appViewModel.toggleGuardianMode() }
                )
            }
        }

        // 3. Floating Quick Action Controls (Left Side: Guardian Mode & Center Location)
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Guardian "Stay With Me" Toggle Button
            Card(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { appViewModel.toggleGuardianMode() }
                    .shadow(8.dp, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(
                    containerColor = if (uiState.guardianState.isActive) SafetySafe else MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "Guardian Mode",
                        tint = if (uiState.guardianState.isActive) Color.White else BrandPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (uiState.guardianState.isActive) "Guardian ON" else "Stay With Me",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (uiState.guardianState.isActive) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // 4. Floating Pulsing SOS Button (Bottom-Right)
        PulsingSOSButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 20.dp),
            onClick = { appViewModel.triggerSos() }
        )

        // 5. Route Comparison Bottom Drawer
        AnimatedVisibility(
            visible = uiState.routes.isNotEmpty() && uiState.isRouteDrawerExpanded,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            RouteComparisonDrawer(
                routes = uiState.routes,
                selectedRoute = uiState.selectedRoute,
                onSelectRoute = { appViewModel.selectRoute(it) },
                onStartNavigation = {
                    // Start navigation mode
                }
            )
        }

        // 6. Full-Screen Emergency SOS Dialog (Triggered on click)
        if (uiState.isSosActive) {
            EmergencySOSDialog(
                countdown = uiState.sosCountdown,
                isTriggered = uiState.isSosTriggered,
                onCancel = { appViewModel.cancelSos() }
            )
        }

        // 7. Discreet Fake Call Dialog
        if (uiState.isFakeCallActive) {
            FakeCallDialog(
                callerName = "Mom",
                onDismiss = { appViewModel.dismissFakeCall() }
            )
        }

        // 8. Quick Safety Audit Bottom Sheet
        if (uiState.isAuditSheetOpen) {
            QuickAuditBottomSheet(
                onDismiss = { appViewModel.closeAuditSheet() },
                onSubmit = { audit -> appViewModel.submitAudit(audit) }
            )
        }
    }
}
