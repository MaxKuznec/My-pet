package com.q1w.hydropet.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SlateBackground = Color(0xFF0E1318)
private val SlateSurface = Color(0xFF161E26)
private val SteelPrimary = Color(0xFF4FA3C7)
private val SteelOnPrimary = Color(0xFF07131A)
private val MistText = Color(0xFFE2E8F0)
private val MutedBorder = Color(0xFF2B3846)

private val HydroPetDarkColorScheme = darkColorScheme(
    primary = SteelPrimary,
    onPrimary = SteelOnPrimary,
    secondary = Color(0xFF6B8299),
    onSecondary = Color(0xFF0C1217),
    background = SlateBackground,
    onBackground = MistText,
    surface = SlateSurface,
    onSurface = MistText,
    outline = MutedBorder
)

@Composable
fun HydroPetTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HydroPetDarkColorScheme,
        content = content
    )
}
