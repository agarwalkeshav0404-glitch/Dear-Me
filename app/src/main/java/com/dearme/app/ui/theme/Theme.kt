package com.dearme.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Light = lightColorScheme(
    background = Paper, onBackground = Ink,
    surface = Color.White, onSurface = Ink, onSurfaceVariant = Slate,
    primary = Ink, onPrimary = Paper,
    secondaryContainer = Mist, onSecondaryContainer = Ink,
    outlineVariant = Silver
)

private val Dark = darkColorScheme(
    background = Night, onBackground = Paper,
    surface = Graphite, onSurface = Paper, onSurfaceVariant = Silver,
    primary = Mist, onPrimary = Ink,
    secondaryContainer = Slate, onSecondaryContainer = Paper,
    outlineVariant = Slate
)

@Composable
fun DearMeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) Dark else Light,
        typography = Typography,
        content = content
    )
}
