package com.example.fooddeliveryappfrontend.ui.theme


import androidx.compose.material.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


val customColorScheme = lightColorScheme(
    primary = CustomYellow,
    onPrimary = CustomYellow,
    // Add other color overrides if needed
)

@Composable
fun FoodDeliveryAppFrontendTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = MaterialTheme.colors.copy(
            primary = CustomYellow,
            primaryVariant = CustomYellow,
            secondary = Teal200
        ),
        typography = Typography,
        shapes = MaterialTheme.shapes,
        content = content
    )

}
