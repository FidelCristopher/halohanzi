package com.example.chineselearning.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = HaloOrange,
    onPrimary = Color.White,
    primaryContainer = HaloSoftPeach,
    onPrimaryContainer = HaloEspresso,
    secondary = HaloTeal,
    onSecondary = Color.White,
    secondaryContainer = HaloSoftYellow,
    onSecondaryContainer = HaloEspresso,
    tertiary = HaloSunnyYellow,
    background = HaloWarmCream,
    surface = BotanicalSurface,
    onBackground = HaloEspresso,
    onSurface = HaloEspresso,
    outline = HaloWarmBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = HaloOrange,
    onPrimary = Color.White,
    primaryContainer = HaloSoftPeach,
    onPrimaryContainer = HaloEspresso,
    secondary = HaloTeal,
    onSecondary = Color.White,
    secondaryContainer = HaloSoftYellow,
    onSecondaryContainer = HaloEspresso,
    tertiary = HaloSunnyYellow,
    background = HaloWarmCream,
    surface = BotanicalSurface,
    onBackground = HaloEspresso,
    onSurface = HaloEspresso,
    outline = HaloWarmBorder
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
