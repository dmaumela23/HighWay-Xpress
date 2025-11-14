package com.example.highwayxpress.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GreenPrimary = Color(0xFF2E7D32)
private val GreenLight   = Color(0xFFB9F6CA)
private val GreenDark    = Color(0xFF1B5E20)

private val LightColors = lightColorScheme(
    primary = GreenPrimary,
    secondary = GreenLight,
    background = Color.White,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = GreenDark,
    onBackground = GreenPrimary,
    onSurface = GreenPrimary
)

@Composable
fun HighwayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}