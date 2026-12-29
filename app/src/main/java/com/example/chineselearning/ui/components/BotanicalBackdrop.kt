package com.example.chineselearning.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.example.chineselearning.ui.theme.CobaltCanvas
import com.example.chineselearning.ui.theme.CobaltLavenderPath
import com.example.chineselearning.ui.theme.CobaltLavenderSoft
import com.example.chineselearning.ui.theme.OceanMistMid
import com.example.chineselearning.ui.theme.OceanSkyTop

/**
 * Shared HaloHanzi Island Archipelago Azure Sky ambient backdrop
 * harmonized with the HomeScreen bright azure ocean theme.
 */
@Composable
fun BotanicalSkyBackdrop(modifier: Modifier = Modifier) {
    Spacer(
        modifier = modifier.drawWithCache {
            val w = size.width
            val h = size.height
            val skyBrush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to CobaltLavenderPath,
                    0.30f to CobaltLavenderSoft,
                    0.65f to CobaltCanvas,
                    1.0f to CobaltCanvas.copy(alpha = 0f)
                )
            )
            val sunCenter = Offset(w * 0.64f, h * 0.14f)
            val sunRadius = (w * 0.38f).coerceAtLeast(1f)
            val sunBrush = Brush.radialGradient(
                colors = listOf(Color(0x99FFFFFF), Color.Transparent),
                center = sunCenter,
                radius = sunRadius
            )
            val leftMistCenter = Offset(w * 0.04f, h * 0.36f)
            val leftMistRadius = (w * 0.42f).coerceAtLeast(1f)
            val leftMistBrush = Brush.radialGradient(
                colors = listOf(Color(0x457DD3FC), Color.Transparent),
                center = leftMistCenter,
                radius = leftMistRadius
            )
            val rightMistCenter = Offset(w * 0.96f, h * 0.42f)
            val rightMistRadius = (w * 0.44f).coerceAtLeast(1f)
            val rightMistBrush = Brush.radialGradient(
                colors = listOf(Color(0x407DD3FC), Color.Transparent),
                center = rightMistCenter,
                radius = rightMistRadius
            )

            onDrawBehind {
                drawRect(brush = skyBrush)
                drawCircle(brush = sunBrush, radius = sunRadius, center = sunCenter)
                drawCircle(brush = leftMistBrush, radius = leftMistRadius, center = leftMistCenter)
                drawCircle(brush = rightMistBrush, radius = rightMistRadius, center = rightMistCenter)

                drawBotanicalCloud(
                    centerX = w * 0.21f,
                    centerY = h * 0.44f,
                    scale = 1.0f,
                    baseColor = Color(0xFFF0F9FF),
                    shadowColor = Color(0xFFD6EEFC)
                )
                drawBotanicalCloud(
                    centerX = w * 0.72f,
                    centerY = h * 0.56f,
                    scale = 1.25f,
                    baseColor = Color(0xFFF2FAFF),
                    shadowColor = Color(0xFFD9F0FD)
                )
                drawBotanicalCloud(
                    centerX = w * 0.16f,
                    centerY = h * 0.78f,
                    scale = 1.35f,
                    baseColor = Color(0xFFF2F9FE),
                    shadowColor = Color(0xFFDCF0FC)
                )
                drawBotanicalCloud(
                    centerX = w * 0.84f,
                    centerY = h * 0.86f,
                    scale = 1.1f,
                    baseColor = Color(0xFFF0F8FE),
                    shadowColor = Color(0xFFD8EEFB)
                )
            }
        }
    )
}

private fun DrawScope.drawBotanicalCloud(
    centerX: Float,
    centerY: Float,
    scale: Float,
    baseColor: Color,
    shadowColor: Color
) {
    val u = 18.dp.toPx() * scale
    // Soft mint-tinted underside shadow
    drawCircle(color = shadowColor, radius = u * 0.85f, center = Offset(centerX - u * 1.15f, centerY + u * 0.30f))
    drawCircle(color = shadowColor, radius = u * 1.10f, center = Offset(centerX, centerY + u * 0.18f))
    drawCircle(color = shadowColor, radius = u * 0.90f, center = Offset(centerX + u * 1.18f, centerY + u * 0.30f))
    drawRoundRect(
        color = shadowColor,
        topLeft = Offset(centerX - u * 1.65f, centerY + u * 0.20f),
        size = Size(u * 3.30f, u * 0.82f),
        cornerRadius = CornerRadius(u * 0.45f, u * 0.45f)
    )

    // Fluffy upper cloud puffs
    drawCircle(color = baseColor, radius = u * 0.82f, center = Offset(centerX - u * 1.15f, centerY + u * 0.16f))
    drawCircle(color = baseColor, radius = u * 1.15f, center = Offset(centerX - u * 0.12f, centerY - u * 0.12f))
    drawCircle(color = baseColor, radius = u * 0.96f, center = Offset(centerX + u * 0.86f, centerY + u * 0.04f))
    drawCircle(color = baseColor, radius = u * 0.72f, center = Offset(centerX + u * 1.48f, centerY + u * 0.26f))
    drawRoundRect(
        color = baseColor,
        topLeft = Offset(centerX - u * 1.68f, centerY + u * 0.10f),
        size = Size(u * 3.45f, u * 0.76f),
        cornerRadius = CornerRadius(u * 0.40f, u * 0.40f)
    )
}

/**
 * Lush rolling botanical green hills with layered bushes and cartoon shade trees
 * anchored at the bottom of the Learning Path screen.
 * Sized so the floating bottom navigation bar rests cleanly over the green meadow grass,
 * while the full tree trunks, canopies, and bushes rise clearly above the navbar.
 */
@Composable
fun BotanicalHillsFooter(modifier: Modifier = Modifier) {
    Spacer(
        modifier = modifier.drawWithCache {
            val w = size.width
            val h = size.height

            val backHill = Path().apply {
                moveTo(0f, h * 0.56f)
                cubicTo(w * 0.24f, h * 0.51f, w * 0.54f, h * 0.62f, w, h * 0.51f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            val backHillBrush = Brush.verticalGradient(
                colors = listOf(Color(0xFFA8E23D), Color(0xFF7FC71F)),
                startY = h * 0.51f,
                endY = h
            )
            val frontHill = Path().apply {
                moveTo(0f, h * 0.55f)
                cubicTo(w * 0.30f, h * 0.53f, w * 0.62f, h * 0.64f, w, h * 0.56f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            val frontHillBrush = Brush.verticalGradient(
                colors = listOf(Color(0xFF9AD632), Color(0xFF76BD1D)),
                startY = h * 0.54f,
                endY = h
            )

            onDrawBehind {
                val distantBush = Color(0xFF83CE2E)
                val midBush = Color(0xFF63B420)
                val deepBush = Color(0xFF499315)

                drawCircle(color = midBush, radius = 16.dp.toPx(), center = Offset(w * 0.17f, h * 0.56f))
                drawCircle(color = distantBush, radius = 12.dp.toPx(), center = Offset(w * 0.21f, h * 0.55f))
                drawCircle(color = deepBush, radius = 11.dp.toPx(), center = Offset(w * 0.02f, h * 0.55f))

                drawCircle(color = midBush, radius = 15.dp.toPx(), center = Offset(w * 0.62f, h * 0.58f))
                drawCircle(color = distantBush, radius = 18.dp.toPx(), center = Offset(w * 0.68f, h * 0.55f))
                drawCircle(color = midBush, radius = 15.dp.toPx(), center = Offset(w * 0.74f, h * 0.56f))
                drawCircle(color = distantBush, radius = 19.dp.toPx(), center = Offset(w * 0.80f, h * 0.53f))
                drawCircle(color = deepBush, radius = 16.dp.toPx(), center = Offset(w * 0.86f, h * 0.54f))
                drawCircle(color = distantBush, radius = 19.dp.toPx(), center = Offset(w * 0.95f, h * 0.51f))

                drawLushTree(baseX = w * 0.09f, baseY = h * 0.56f, scale = 0.86f)
                drawLushTree(baseX = w * 0.90f, baseY = h * 0.53f, scale = 1.36f)

                val stumpW = 22.dp.toPx()
                val stumpH = 12.dp.toPx()
                drawRoundRect(
                    color = Color(0xFF7B4A26),
                    topLeft = Offset(w * 0.80f, h * 0.515f),
                    size = Size(stumpW, stumpH),
                    cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                )
                drawRoundRect(
                    color = Color(0xFF9C6235),
                    topLeft = Offset(w * 0.795f, h * 0.50f),
                    size = Size(stumpW * 1.08f, 4.8.dp.toPx()),
                    cornerRadius = CornerRadius(2.5.dp.toPx(), 2.5.dp.toPx())
                )

                drawPath(path = backHill, brush = backHillBrush)
                drawPath(path = frontHill, brush = frontHillBrush)
            }
        }
    )
}

private fun DrawScope.drawLushTree(
    baseX: Float,
    baseY: Float,
    scale: Float
) {
    val u = 22.dp.toPx() * scale
    val trunkDark = Color(0xFF5D351A)
    val trunkWarm = Color(0xFF7C4A27)

    // Slightly curved warm brown trunk & upper branches
    val trunkPath = Path().apply {
        moveTo(baseX - u * 0.18f, baseY)
        quadraticTo(baseX - u * 0.10f, baseY - u * 0.75f, baseX - u * 0.38f, baseY - u * 1.45f)
        lineTo(baseX - u * 0.14f, baseY - u * 1.50f)
        quadraticTo(baseX + u * 0.08f, baseY - u * 0.85f, baseX + u * 0.18f, baseY)
        close()
    }
    drawPath(path = trunkPath, color = trunkDark)

    // Branch strokes
    drawLine(
        color = trunkWarm,
        start = Offset(baseX - u * 0.08f, baseY - u * 0.90f),
        end = Offset(baseX - u * 0.65f, baseY - u * 1.45f),
        strokeWidth = u * 0.16f,
        cap = StrokeCap.Round
    )
    drawLine(
        color = trunkWarm,
        start = Offset(baseX - u * 0.02f, baseY - u * 0.95f),
        end = Offset(baseX + u * 0.36f, baseY - u * 1.50f),
        strokeWidth = u * 0.15f,
        cap = StrokeCap.Round
    )

    // Layered leafy canopy puffs (deep shadow -> vibrant mid leaf -> sunlit lime crown)
    val leafDeep = Color(0xFF479416)
    val leafMid = Color(0xFF6BC224)
    val leafSun = Color(0xFF9AE03A)
    val leafGlow = Color(0xFFB7EE56)

    val cx = baseX - u * 0.32f
    val cy = baseY - u * 2.05f

    // Back deep shadow puffs
    drawCircle(color = leafDeep, radius = u * 0.88f, center = Offset(cx - u * 0.68f, cy + u * 0.36f))
    drawCircle(color = leafDeep, radius = u * 0.92f, center = Offset(cx + u * 0.56f, cy + u * 0.32f))
    drawCircle(color = leafDeep, radius = u * 0.98f, center = Offset(cx, cy + u * 0.44f))

    // Vibrant mid-tone foliage
    drawCircle(color = leafMid, radius = u * 0.82f, center = Offset(cx - u * 0.72f, cy + u * 0.10f))
    drawCircle(color = leafMid, radius = u * 0.86f, center = Offset(cx + u * 0.58f, cy + u * 0.06f))
    drawCircle(color = leafMid, radius = u * 0.98f, center = Offset(cx - u * 0.04f, cy - u * 0.02f))

    // Sunlit lime upper crown puffs
    drawCircle(color = leafSun, radius = u * 0.68f, center = Offset(cx - u * 0.48f, cy - u * 0.38f))
    drawCircle(color = leafSun, radius = u * 0.72f, center = Offset(cx + u * 0.34f, cy - u * 0.36f))
    drawCircle(color = leafSun, radius = u * 0.66f, center = Offset(cx - u * 0.04f, cy - u * 0.68f))

    // Delicate sunlit highlight tips
    drawCircle(color = leafGlow, radius = u * 0.34f, center = Offset(cx - u * 0.46f, cy - u * 0.52f))
    drawCircle(color = leafGlow, radius = u * 0.36f, center = Offset(cx + u * 0.02f, cy - u * 0.78f))
    drawCircle(color = leafGlow, radius = u * 0.30f, center = Offset(cx + u * 0.42f, cy - u * 0.44f))
}
