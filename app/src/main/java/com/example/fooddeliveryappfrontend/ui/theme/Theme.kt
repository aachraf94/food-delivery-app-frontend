package com.example.fooddeliveryappfrontend.ui.theme


import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FoodDeliveryAppFrontendTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = MaterialTheme.colors.copy(
            primary = Purple500,
            primaryVariant = Purple700,
            secondary = Teal200
        ),
        typography = Typography,
        shapes = MaterialTheme.shapes,
        content = content
    )
}
