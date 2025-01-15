package com.example.fooddeliveryappfrontend.ui.theme


import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun FoodDeliveryAppFrontendTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = lightColorScheme(
            primary = CustomYellow,
            secondary = CustomYellowDark,
            tertiary = CustomYellowLight,
            surface = Color.White,
            onSurface = Color(0xFF1C1B1F),
            background = Color.White,
            onBackground = Color(0xFF1C1B1F)
        )


    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

val customColorScheme = lightColorScheme(
    primary = CustomYellow,
    onPrimary = CustomYellow,
    // Add other color overrides if needed
)