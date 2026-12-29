package com.example.chineselearning.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = CobaltPrimary,
    onPrimary = Color.White,
    primaryContainer = CobaltLavenderSoft,
    onPrimaryContainer = CobaltPrimary,
    secondary = CobaltAccentPink,
    onSecondary = CobaltDarkInk,
    secondaryContainer = CobaltLavenderPath,
    onSecondaryContainer = CobaltDarkInk,
    tertiary = CobaltAccentGold,
    background = CobaltCanvas,
    surface = BotanicalSurface,
    onBackground = CobaltDarkInk,
    onSurface = CobaltDarkInk,
    outline = CobaltBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = CobaltPrimary,
    onPrimary = Color.White,
    primaryContainer = CobaltLavenderSoft,
    onPrimaryContainer = CobaltPrimary,
    secondary = CobaltAccentPink,
    onSecondary = CobaltDarkInk,
    secondaryContainer = CobaltLavenderPath,
    onSecondaryContainer = CobaltDarkInk,
    tertiary = CobaltAccentGold,
    background = CobaltCanvas,
    surface = BotanicalSurface,
    onBackground = CobaltDarkInk,
    onSurface = CobaltDarkInk,
    outline = CobaltBorder
)

@Composable
fun ChineseLearningTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
