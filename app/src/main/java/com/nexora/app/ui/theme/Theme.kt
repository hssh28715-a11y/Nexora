package com.nexora.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NexoraColorScheme = darkColorScheme(
    primary = Color(0xFFD4AF37),
    onPrimary = Color(0xFF101010),
    secondary = Color(0xFFC5A54A),
    background = Color(0xFF080808),
    surface = Color(0xFF151515),
    onBackground = Color(0xFFF5F2E9),
    onSurface = Color(0xFFF5F2E9),
    onSurfaceVariant = Color(0xFFB7B2A5),
)

@Composable
fun NexoraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NexoraColorScheme,
        content = content,
    )
}
