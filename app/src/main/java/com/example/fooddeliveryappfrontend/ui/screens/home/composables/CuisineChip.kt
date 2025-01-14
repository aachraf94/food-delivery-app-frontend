package com.example.fooddeliveryappfrontend.ui.screens.home.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.fooddeliveryappfrontend.model.Cuisine




@Composable
fun CuisineChip(
    cuisine: Cuisine, // Accept Cuisine directly
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Surface(
        modifier = Modifier.height(36.dp),
        shape = RoundedCornerShape(18.dp),
        color = if (isSelected) Color(0xFFFF4B4B) else MaterialTheme.colorScheme.surface,
        border = if (!isSelected) BorderStroke(1.dp, Color.LightGray) else null,
        onClick = onSelect
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = cuisine.name.replace('_', ' ').lowercase()
                    .replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }, // Format name
                color = if (isSelected) Color.White else Color.Black,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}