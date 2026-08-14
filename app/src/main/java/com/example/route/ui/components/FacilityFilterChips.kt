package com.example.route.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.LocalPolice
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Train
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.route.model.FacilityType
import com.example.route.ui.theme.BrandPrimary

@Composable
fun FacilityFilterChips(
    selectedFilter: FacilityType?,
    onFilterSelected: (FacilityType?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FacilityType.values().forEach { type ->
            val isSelected = selectedFilter == type
            val icon = when (type) {
                FacilityType.POLICE -> Icons.Default.LocalPolice
                FacilityType.HOSPITAL -> Icons.Default.LocalHospital
                FacilityType.WOMEN_HELP_DESK -> Icons.Default.Shield
                FacilityType.METRO_STATION -> Icons.Default.Train
                FacilityType.PHARMACY -> Icons.Default.LocalPharmacy
            }

            FilterChip(
                selected = isSelected,
                onClick = { onFilterSelected(if (isSelected) null else type) },
                label = { Text(text = type.label, fontSize = 12.sp) },
                leadingIcon = {
                    Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = BrandPrimary.copy(alpha = 0.2f),
                    selectedLabelColor = BrandPrimary,
                    selectedLeadingIconColor = BrandPrimary
                )
            )
        }
    }
}
