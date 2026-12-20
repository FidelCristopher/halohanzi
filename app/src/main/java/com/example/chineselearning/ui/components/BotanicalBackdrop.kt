package com.example.chineselearning.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.chineselearning.ui.theme.BotanicalCanvas
import com.example.chineselearning.ui.theme.BotanicalCloudTint
import com.example.chineselearning.ui.theme.BotanicalLimeTop
import com.example.chineselearning.ui.theme.BotanicalMintMid

/**
 * Shared HaloHanzi Fresh Botanical Lime-Mint top ambient sky backdrop
 * fading smoothly into BotanicalCanvas, layered with delicate translucent cloud silhouettes.
 */
@Composable
fun BotanicalSkyBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        drawRect(
            brush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to BotanicalLimeTop,
                    0.42f to BotanicalMintMid,
                    0.82f to BotanicalCanvas,
                    1.0f to BotanicalCanvas.copy(alpha = 0f)
                )
            )
        )

        // Subtle sunlit radial glow at top-right
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x66FFFFFF),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.86f, size.height * 0.14f),
                radius = size.width * 0.45f
            ),
            radius = size.width * 0.45f,
            center = Offset(size.width * 0.86f, size.height * 0.14f)
        )

        // Delicate translucent cloud silhouettes
        val cloudColor = BotanicalCloudTint.copy(alpha = 0.55f)
        drawCircle(color = cloudColor, radius = 26.dp.toPx(), center = Offset(size.width * 0.14f, size.height * 0.48f))
        drawCircle(color = cloudColor, radius = 34.dp.toPx(), center = Offset(size.width * 0.22f, size.height * 0.46f))
        drawCircle(color = cloudColor, radius = 22.dp.toPx(), center = Offset(size.width * 0.30f, size.height * 0.49f))

        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 28.dp.toPx(), center = Offset(size.width * 0.72f, size.height * 0.64f))
        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 38.dp.toPx(), center = Offset(size.width * 0.82f, size.height * 0.62f))
        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 24.dp.toPx(), center = Offset(size.width * 0.91f, size.height * 0.65f))
    }
}
