package com.example.chineselearning.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = LeafGreen,
    onPrimary = Color.White,
    primaryContainer = LeafSoftBg,
    onPrimaryContainer = ForestBanner,
    secondary = ForestBanner,
    onSecondary = Color.White,
    secondaryContainer = BotanicalMintMid,
    onSecondaryContainer = ForestDeep,
    tertiary = GoldChest,
    background = BotanicalCanvas,
    surface = BotanicalSurface,
    onBackground = DeepNavy,
    onSurface = DeepNavy,
    outline = BotanicalBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = LeafGreenBright,
    onPrimary = Color.White,
    primaryContainer = LeafSoftBg,
    onPrimaryContainer = ForestBanner,
    secondary = ForestRich,
    onSecondary = Color.White,
    secondaryContainer = BotanicalMintMid,
    onSecondaryContainer = ForestDeep,
    tertiary = GoldChest,
    background = BotanicalCanvas,
    surface = BotanicalSurface,
    onBackground = DeepNavy,
    onSurface = DeepNavy,
    outline = BotanicalBorder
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
