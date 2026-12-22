package com.nexora.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val NexoraColorScheme = darkColorScheme(
    primary = NexoraColors.Gold,
    onPrimary = NexoraColors.Ink,
    secondary = NexoraColors.Champagne,
    onSecondary = NexoraColors.Ink,
    tertiary = NexoraColors.DeepGold,
    background = NexoraColors.Ink,
    onBackground = NexoraColors.Ivory,
    surface = NexoraColors.Surface,
    onSurface = NexoraColors.Ivory,
    surfaceVariant = NexoraColors.ElevatedSurface,
    onSurfaceVariant = NexoraColors.Muted,
    outline = NexoraColors.Hairline,
    surfaceTint = NexoraColors.Gold,
)

@Composable
fun NexoraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NexoraColorScheme,
        typography = NexoraTypography,
        shapes = NexoraShapes,
        content = content,
    )
}
