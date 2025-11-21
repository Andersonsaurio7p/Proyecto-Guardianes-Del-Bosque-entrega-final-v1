package com.example.guardianesbosquev1.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Esquema de color CLARO
private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = TextColorLight,
    secondary = PrimaryDarkGreen,
    background = BackgroundLight,
    surface = Color.White,
    onSurface = TextColorDark
)

// Esquema de color OSCURO (Basado en tus capturas)
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryGreen,
    onPrimary = TextColorLight,
    secondary = PrimaryDarkGreen,
    background = BackgroundDark,
    surface = Color(0xFF2C2C2C),
    onSurface = Color.White
)

@Composable
fun GuardianesBosquev1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Asume que Type.kt está bien
        content = content
    )
}