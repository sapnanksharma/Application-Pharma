package uk.ac.tees.mad.simpleapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object PharmaColors {
    val Primary = Color(0xFF7A1FA2)
    val PrimaryDark = Color(0xFF5A0F7A)
    val AccentBlue = Color(0xFF1E88E5)
    val AccentGreen = Color(0xFF2E8B57)
    val AccentRed = Color(0xFFB00020)
    val Surface = Color(0xFFF7F7F7)
    val ScreenBackground = Color(0xFFF5F5F5)
    val SoftGray = Color(0xFF6B6B6B)
    val CardBorder = Color(0xFFE6E6E6)
    val TextDark = Color(0xFF1F1F1F)
    val TextMuted = Color(0xFF4B5563)
}

@Composable
fun SimpleAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme,
        content = content
    )
}
