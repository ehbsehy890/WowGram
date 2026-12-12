// WowGram/app/src/main/java/com/example/mytgclone/ui/theme/Theme.kt
package com.example.mytgclone.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF2B5278),
    background = Color(0xFF17212B),
    surface = Color(0xFF17212B),
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun WowGramTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}
