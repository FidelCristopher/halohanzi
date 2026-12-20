package com.example.chineselearning.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.example.chineselearning.ui.theme.BotanicalLimeTop
import com.example.chineselearning.ui.theme.BotanicalMintMid

/**
 * Shared HaloHanzi Fresh Botanical Lime-Mint ambient sky backdrop
 * featuring soft lime-mint top glow, gentle sunlit edge aura, and dreamy
 * layered pastel mint-white cloud silhouettes.
 */
@Composable
fun BotanicalSkyBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        // Primary soft lime-mint sky gradient fading smoothly into crisp white
        drawRect(
            brush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to BotanicalLimeTop,
                    0.26f to BotanicalMintMid,
                    0.58f to Color(0xFFF6FCEB),
                    0.86f to Color.White,
                    1.0f to Color.White.copy(alpha = 0f)
                )
            )
        )

        // Subtle sunlit white highlight near upper-right
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x99FFFFFF),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.64f, size.height * 0.14f),
                radius = size.width * 0.38f
            ),
            radius = size.width * 0.38f,
            center = Offset(size.width * 0.64f, size.height * 0.14f)
        )

        // Soft lime edge mist on upper-left and mid-right
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x45C5EC84),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.04f, size.height * 0.36f),
                radius = size.width * 0.42f
            ),
            radius = size.width * 0.42f,
            center = Offset(size.width * 0.04f, size.height * 0.36f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x40C5EC84),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.96f, size.height * 0.42f),
                radius = size.width * 0.44f
            ),
            radius = size.width * 0.44f,
            center = Offset(size.width * 0.96f, size.height * 0.42f)
        )

        // Dreamy layered pastel mint-white clouds
        drawBotanicalCloud(
            centerX = size.width * 0.21f,
            centerY = size.height * 0.44f,
            scale = 1.0f,
            baseColor = Color(0xFFF3FBE8),
            shadowColor = Color(0xFFDDF0C7)
        )
        drawBotanicalCloud(
            centerX = size.width * 0.72f,
            centerY = size.height * 0.56f,
            scale = 1.25f,
            baseColor = Color(0xFFF4FCEB),
            shadowColor = Color(0xFFE0F2CC)
        )
        drawBotanicalCloud(
            centerX = size.width * 0.16f,
            centerY = size.height * 0.78f,
            scale = 1.35f,
            baseColor = Color(0xFFF4FAEE),
            shadowColor = Color(0xFFE3F2D4)
        )
        drawBotanicalCloud(
            centerX = size.width * 0.84f,
            centerY = size.height * 0.86f,
            scale = 1.1f,
            baseColor = Color(0xFFF3FAEC),
            shadowColor = Color(0xFFE1F1D0)
        )
    }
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
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // 1. Layered horizon bushes peeking clearly above the navbar ridge
        val distantBush = Color(0xFF83CE2E)
        val midBush = Color(0xFF63B420)
        val deepBush = Color(0xFF499315)

        // Left flank bushes
        drawCircle(color = midBush, radius = 16.dp.toPx(), center = Offset(w * 0.17f, h * 0.56f))
        drawCircle(color = distantBush, radius = 12.dp.toPx(), center = Offset(w * 0.21f, h * 0.55f))
        drawCircle(color = deepBush, radius = 11.dp.toPx(), center = Offset(w * 0.02f, h * 0.55f))

        // Right flank rolling hedge bushes (kept clear of center stage path)
        drawCircle(color = midBush, radius = 15.dp.toPx(), center = Offset(w * 0.62f, h * 0.58f))
        drawCircle(color = distantBush, radius = 18.dp.toPx(), center = Offset(w * 0.68f, h * 0.55f))
        drawCircle(color = midBush, radius = 15.dp.toPx(), center = Offset(w * 0.74f, h * 0.56f))
        drawCircle(color = distantBush, radius = 19.dp.toPx(), center = Offset(w * 0.80f, h * 0.53f))
        drawCircle(color = deepBush, radius = 16.dp.toPx(), center = Offset(w * 0.86f, h * 0.54f))
        drawCircle(color = distantBush, radius = 19.dp.toPx(), center = Offset(w * 0.95f, h * 0.51f))

        // 2. Left cute lush cartoon shade tree (full trunk & canopy above navbar)
        drawLushTree(
            baseX = w * 0.09f,
            baseY = h * 0.56f,
            scale = 0.86f
        )

        // 3. Right large lush cartoon shade tree (full trunk, branches & canopy above navbar)
        drawLushTree(
            baseX = w * 0.90f,
            baseY = h * 0.53f,
            scale = 1.36f
        )

        // Tiny cozy wooden stump accent beside the right tree trunk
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

        // 4. Back sunlit rolling meadow hill (dips gently in center for open stage space)
        val backHill = Path().apply {
            moveTo(0f, h * 0.56f)
            cubicTo(
                w * 0.24f, h * 0.51f,
                w * 0.54f, h * 0.62f,
                w, h * 0.51f
            )
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(
            path = backHill,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFA8E23D), Color(0xFF7FC71F)),
                startY = h * 0.51f,
                endY = h
            )
        )

        // 5. Front rich meadow grass hill (clean lush green canvas behind the floating navbar)
        val frontHill = Path().apply {
            moveTo(0f, h * 0.55f)
            cubicTo(
                w * 0.30f, h * 0.53f,
                w * 0.62f, h * 0.64f,
                w, h * 0.56f
            )
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(
            path = frontHill,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF9AD632), Color(0xFF76BD1D)),
                startY = h * 0.54f,
                endY = h
            )
        )
    }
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
