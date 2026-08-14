package com.example.route.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.route.model.SafetyAudit
import com.example.route.ui.theme.BrandPrimary
import com.example.route.ui.theme.BrandSecondary
import com.example.route.ui.theme.SafetyModerate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickAuditBottomSheet(
    onDismiss: () -> Unit,
    onSubmit: (SafetyAudit) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var lighting by remember { mutableIntStateOf(4) }
    var openness by remember { mutableIntStateOf(3) }
    var crowd by remember { mutableIntStateOf(4) }
    var feeling by remember { mutableIntStateOf(4) }
    var securityPresent by remember { mutableStateOf(true) }
    var transportNearby by remember { mutableStateOf(true) }
    var isAnonymous by remember { mutableStateOf(true) }
    var notes by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Safety Audit Pin",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Rate your current area to protect other women",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Audit Parameter 1: Lighting
            AuditRatingRow(
                title = "Lighting Quality",
                subtitle = "Streetlights, commercial illumination",
                rating = lighting,
                onRatingChanged = { lighting = it }
            )

            // Audit Parameter 2: Visibility & Openness
            AuditRatingRow(
                title = "Visibility & Openness",
                subtitle = "Clear sightlines, absence of blind spots",
                rating = openness,
                onRatingChanged = { openness = it }
            )

            // Audit Parameter 3: Crowd Presence
            AuditRatingRow(
                title = "People & Footfall",
                subtitle = "Women & family presence on street",
                rating = crowd,
                onRatingChanged = { crowd = it }
            )

            // Audit Parameter 4: Overall Feeling
            AuditRatingRow(
                title = "Feeling of Safety",
                subtitle = "General comfort & confidence walking here",
                rating = feeling,
                onRatingChanged = { feeling = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Checkbox toggles for Security & Transport
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = securityPresent,
                    onClick = { securityPresent = !securityPresent },
                    label = { Text("Guards / Police Nearby") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Shield, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )

                FilterChip(
                    selected = transportNearby,
                    onClick = { transportNearby = !transportNearby },
                    label = { Text("Public Transport") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Notes input
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Observations / Hazards (Optional)") },
                placeholder = { Text("e.g. Broken lamp post, safe 24/7 tea stall") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                maxLines = 3
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Privacy Assurance banner
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = BrandPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "100% Anonymous & Privacy Protected (No PII stored)",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Submit Audit Button
            Button(
                onClick = {
                    onSubmit(
                        SafetyAudit(
                            id = "audit_${System.currentTimeMillis()}",
                            locationName = "Current Location",
                            latitude = 28.6139,
                            longitude = 77.2090,
                            lightingRating = lighting,
                            opennessRating = openness,
                            visibilityRating = openness,
                            crowdRating = crowd,
                            securityPresence = securityPresent,
                            publicTransportNearby = transportNearby,
                            feelingRating = feeling,
                            comment = notes,
                            timestamp = "Just now"
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandPrimary)
            ) {
                Text(text = "Submit Safety Audit Pin", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun AuditRatingRow(
    title: String,
    subtitle: String,
    rating: Int,
    onRatingChanged: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(text = subtitle, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            (1..5).forEach { star ->
                Icon(
                    imageVector = if (star <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = "Star $star",
                    tint = if (star <= rating) SafetyModerate else MaterialTheme.colorScheme.outline,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onRatingChanged(star) }
                )
            }
        }
    }
}
