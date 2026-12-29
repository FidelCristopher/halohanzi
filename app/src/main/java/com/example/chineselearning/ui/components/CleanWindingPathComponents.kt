package com.example.chineselearning.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.ui.theme.AppFontFamily
import com.example.chineselearning.ui.theme.NunitoFontFamily
import kotlin.math.cos
import kotlin.math.sin

val CobaltBlue = Color(0xFF4E62EA)
val CobaltDark = Color(0xFF3A4CD4)
val CobaltBlueLight = Color(0xFF6B7DF0)
val LavenderCanvas = Color(0xFFF7F8FC)
val PathRibbonLavender = Color(0xFFE4E7FB)
val PromptCardLavender = Color(0xFFDDE2FC)
val MascotYellow = Color(0xFFFFD84D)
val MascotYellowDark = Color(0xFFF2BE22)
val PastelPink = Color(0xFFF3B7F5)
val InkDark = Color(0xFF181A2A)
val MutedSlate = Color(0xFF7B819A)
val BorderSubtle = Color(0xFFE5E7F0)
val DashedSlotBorder = Color(0xFFC7CCE0)

val CLEAN_PATH_X_FRACTIONS = listOf(0.68f, 0.56f, 0.34f, 0.42f, 0.64f, 0.48f, 0.36f, 0.54f)
val CLEAN_NODE_ROW_HEIGHT = 104.dp

/**
 * Cute yellow rounded mascot with pink beret (1-to-1 reference.webp).
 */
@Composable
fun PipMascot(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Soft ground shadow
        drawOval(
            color = Color(0x1814182B),
            topLeft = Offset(w * 0.18f, h * 0.88f),
            size = Size(w * 0.64f, h * 0.12f)
        )

        // Yellow rounded body
        drawRoundRect(
            color = MascotYellow,
            topLeft = Offset(w * 0.12f, h * 0.18f),
            size = Size(w * 0.76f, h * 0.74f),
            cornerRadius = CornerRadius(w * 0.28f, w * 0.28f)
        )

        // Subtle warm bottom shading
        drawRoundRect(
            color = MascotYellowDark.copy(alpha = 0.28f),
            topLeft = Offset(w * 0.14f, h * 0.74f),
            size = Size(w * 0.72f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.2f, w * 0.2f)
        )

        // Pink beret on top
        drawOval(
            color = PastelPink,
            topLeft = Offset(w * 0.26f, h * 0.06f),
            size = Size(w * 0.50f, h * 0.22f)
        )
        drawCircle(
            color = Color(0xFFE98BC3),
            radius = w * 0.045f,
            center = Offset(w * 0.52f, h * 0.06f)
        )

        // Rosy cheeks
        drawCircle(
            color = Color(0xFFFF9E80).copy(alpha = 0.55f),
            radius = w * 0.065f,
            center = Offset(w * 0.26f, h * 0.58f)
        )
        drawCircle(
            color = Color(0xFFFF9E80).copy(alpha = 0.55f),
            radius = w * 0.065f,
            center = Offset(w * 0.74f, h * 0.58f)
        )

        // Expressive eyes
        val leftEye = Offset(w * 0.37f, h * 0.48f)
        val rightEye = Offset(w * 0.63f, h * 0.48f)
        drawOval(
            color = InkDark,
            topLeft = Offset(leftEye.x - w * 0.045f, leftEye.y - h * 0.065f),
            size = Size(w * 0.09f, h * 0.13f)
        )
        drawOval(
            color = InkDark,
            topLeft = Offset(rightEye.x - w * 0.045f, rightEye.y - h * 0.065f),
            size = Size(w * 0.09f, h * 0.13f)
        )
        // Eye highlights
        drawCircle(Color.White, radius = w * 0.02f, center = Offset(leftEye.x - w * 0.015f, leftEye.y - h * 0.025f))
        drawCircle(Color.White, radius = w * 0.02f, center = Offset(rightEye.x - w * 0.015f, rightEye.y - h * 0.025f))

        // Happy smile
        drawArc(
            color = InkDark,
            startAngle = 10f,
            sweepAngle = 160f,
            useCenter = true,
            topLeft = Offset(w * 0.41f, h * 0.56f),
            size = Size(w * 0.18f, h * 0.14f)
        )
    }
}

/**
 * Small starburst + steaming teacup illustration for the Cobalt Blue Hero Header.
 */
@Composable
fun HeroCupIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(86.dp)) {
        val w = size.width
        val h = size.height
        val cx = w * 0.54f
        val cy = h * 0.38f

        // Yellow starburst behind cup
        val starPath = Path()
        val points = 12
        for (i in 0 until points * 2) {
            val r = if (i % 2 == 0) w * 0.38f else w * 0.25f
            val angle = (i * Math.PI / points) - Math.PI / 2
            val x = cx + (cos(angle) * r).toFloat()
            val y = cy + (sin(angle) * r).toFloat()
            if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
        }
        starPath.close()
        drawPath(starPath, color = MascotYellow)

        // Saucer
        drawOval(
            color = Color(0xFF3A4CC9),
            topLeft = Offset(w * 0.18f, h * 0.72f),
            size = Size(w * 0.68f, h * 0.16f)
        )

        // White teacup body
        drawArc(
            color = Color.White,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(w * 0.26f, h * 0.34f),
            size = Size(w * 0.50f, h * 0.46f)
        )
        // Coffee/tea rim
        drawOval(
            color = Color(0xFF6D4C41),
            topLeft = Offset(w * 0.26f, h * 0.50f),
            size = Size(w * 0.50f, h * 0.12f)
        )
        // Cup handle
        drawCircle(
            color = Color.White,
            radius = w * 0.09f,
            center = Offset(w * 0.78f, h * 0.60f),
            style = Stroke(width = 4.dp.toPx())
        )
    }
}

/**
 * Cobalt Blue Hero Header for the top of HomeScreen (1-to-1 reference.webp).
 */
@Composable
fun CleanHeroHeader(
    selectedHskLevel: Int,
    unitNumber: Int,
    title: String,
    completedCount: Int,
    totalCount: Int,
    xpScore: Int,
    onHskClick: () -> Unit,
    hskDropdownContent: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
        color = CobaltBlue,
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            // Top bar row: Pink avatar + HSK selector | Streak & XP pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(PastelPink),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "H",
                            fontFamily = NunitoFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = InkDark
                        )
                    }

                    Box {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = CobaltBlueLight,
                            modifier = Modifier.bouncyClick { onHskClick() }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "HSK $selectedHskLevel",
                                    fontFamily = AppFontFamily,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Pilih HSK",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        hskDropdownContent()
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Streak",
                                tint = Color(0xFFFF6D00),
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "1",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = InkDark
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "XP",
                                tint = CobaltBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "$xpScore",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = InkDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main Hero Title + Pink tilted UNIT badge + Cup illustration
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "HSK $selectedHskLevel · BAB $unitNumber",
                        fontFamily = AppFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                        color = Color.White.copy(alpha = 0.78f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = title,
                        fontFamily = NunitoFontFamily,
                        fontSize = 24.sp,
                        lineHeight = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = PastelPink,
                        modifier = Modifier.rotate(-6f)
                    ) {
                        Text(
                            text = "UNIT $unitNumber",
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = InkDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))
                HeroCupIllustration()
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Segmented yellow progress bar + "X of Y tahap"
            val segments = totalCount.coerceIn(4, 8)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    for (i in 0 until segments) {
                        val filled = i < completedCount
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (filled) MascotYellow else Color.White.copy(alpha = 0.28f)
                                )
                        )
                    }
                }
                Text(
                    text = "$completedCount dari $totalCount tahap",
                    fontFamily = AppFontFamily,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

/**
 * Compact Cobalt Blue divider card for subsequent chapters (Bab 2, Bab 3, ...).
 */
@Composable
fun CleanChapterBannerCard(
    unitNumber: Int,
    hskLevel: Int,
    title: String,
    completedCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        color = CobaltBlue,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "HSK $hskLevel · BAB $unitNumber",
                    fontFamily = AppFontFamily,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.7.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = title,
                    fontFamily = NunitoFontFamily,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = PastelPink,
                modifier = Modifier.rotate(-3f)
            ) {
                Text(
                    text = "$completedCount/$totalCount",
                    fontFamily = NunitoFontFamily,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = InkDark,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

/**
 * Smooth lavender winding ribbon path with white dashed centerline (1-to-1 reference.webp).
 */
@Composable
fun CleanWindingPathCanvas(
    nodeCount: Int,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val rowH = CLEAN_NODE_ROW_HEIGHT.toPx()
        val pts = (0 until nodeCount).map { i ->
            Offset(
                x = w * CLEAN_PATH_X_FRACTIONS[i % CLEAN_PATH_X_FRACTIONS.size],
                y = i * rowH + rowH * 0.5f
            )
        }
        if (pts.size < 2) return@Canvas

        val path = Path().apply {
            moveTo(pts.first().x, pts.first().y)
            for (i in 0 until pts.lastIndex) {
                val p0 = pts[i]
                val p1 = pts[i + 1]
                val midY = (p0.y + p1.y) / 2f
                cubicTo(p0.x, midY, p1.x, midY, p1.x, p1.y)
            }
        }

        // Outer lavender ribbon
        drawPath(
            path = path,
            color = PathRibbonLavender,
            style = Stroke(width = 56.dp.toPx(), cap = StrokeCap.Round)
        )
        // Inner white dashed centerline
        drawPath(
            path = path,
            color = Color.White,
            style = Stroke(
                width = 3.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 14f), 0f)
            )
        )

        // Small 4-point sparkles (#F3B7F5 & #A5B4FC) flanking the winding path
        val sparkles = listOf(
            Triple(Offset(w * 0.22f, rowH * 0.95f), 7.dp.toPx(), PastelPink),
            Triple(Offset(w * 0.84f, rowH * 1.65f), 6.dp.toPx(), Color(0xFFA5B4FC)),
            Triple(Offset(w * 0.18f, rowH * 2.55f), 6.5.dp.toPx(), Color(0xFFA5B4FC)),
            Triple(Offset(w * 0.82f, rowH * 3.35f), 7.dp.toPx(), PastelPink)
        )
        sparkles.forEach { (center, r, color) ->
            if (center.y < size.height) {
                val sp = Path().apply {
                    moveTo(center.x, center.y - r)
                    quadraticTo(center.x, center.y, center.x + r, center.y)
                    quadraticTo(center.x, center.y, center.x, center.y + r)
                    quadraticTo(center.x, center.y, center.x - r, center.y)
                    quadraticTo(center.x, center.y, center.x, center.y - r)
                    close()
                }
                drawPath(sp, color = color)
            }
        }
    }
}

/**
 * Clean Circular Stage Node (Completed = Cobalt Blue + Check, Active = Gold Ring + Blue Star + Side Card, Locked = White + Lock).
 */
@Composable
fun CleanStageNode(
    node: PathNode,
    stageIndex: Int,
    isCompleted: Boolean,
    isCurrentActive: Boolean,
    isLocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when {
            isCurrentActive -> {
                // Active Golden Circle (68.dp) with 84.dp White + Dashed Gold Outer Ring + Cobalt Star
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .bouncyClick(scaleDown = 0.92f, onClick = onClick),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(color = Color.White, radius = size.minDimension * 0.48f)
                        drawCircle(
                            color = MascotYellow,
                            radius = size.minDimension * 0.48f,
                            style = Stroke(
                                width = 3.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                            )
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(66.dp)
                            .shadow(6.dp, CircleShape, ambientColor = MascotYellow, spotColor = MascotYellow)
                            .clip(CircleShape)
                            .background(MascotYellow),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Mulai",
                            tint = CobaltBlue,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                // Side Start Card ("MULAI / Tahap N · 5 mnt")
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, PathRibbonLavender),
                    modifier = Modifier.bouncyClick(scaleDown = 0.95f, onClick = onClick)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
                        Text(
                            text = "MULAI",
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = CobaltBlue
                        )
                        Text(
                            text = "Tahap ${stageIndex + 1} · 5 mnt",
                            fontFamily = AppFontFamily,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = MutedSlate
                        )
                    }
                }
            }

            isCompleted -> {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .shadow(6.dp, CircleShape, ambientColor = CobaltBlue, spotColor = CobaltBlue)
                        .clip(CircleShape)
                        .background(CobaltBlue)
                        .bouncyClick(scaleDown = 0.92f, onClick = onClick),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selesai",
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            else -> {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .shadow(2.dp, CircleShape)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(1.5.dp, PathRibbonLavender, CircleShape)
                        .bouncyClick(scaleDown = 0.92f, onClick = onClick),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Terkunci",
                        tint = MutedSlate,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

/**
 * Awning Prompt Card for LessonExerciseScreen (1-to-1 reference.webp right screen):
 * Lavender card (#DDE2FC) with scalloped pink-white awning, PipMascot on left, white speech bubble + blue audio button on right.
 */
@Composable
fun CleanAwningPromptCard(
    hanzi: String,
    pinyin: String,
    onSpeakClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = PromptCardLavender,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Scalloped pink-and-white awning strip at the top
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(22.dp)
            ) {
                val scallops = 8
                val segW = size.width / scallops
                for (i in 0 until scallops) {
                    val color = if (i % 2 == 0) PastelPink else Color.White
                    drawRect(
                        color = color,
                        topLeft = Offset(i * segW, 0f),
                        size = Size(segW, size.height * 0.5f)
                    )
                    drawArc(
                        color = color,
                        startAngle = 0f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(i * segW, 0f),
                        size = Size(segW, size.height)
                    )
                }
            }

            // Mascot + Speech Bubble row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PipMascot(size = 72.dp)

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.bouncyClick { onSpeakClick() }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(CobaltBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Dengar audio",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Text(
                                text = "Ketuk untuk mendengar",
                                fontFamily = AppFontFamily,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = MutedSlate
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = hanzi,
                            fontFamily = NunitoFontFamily,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = InkDark
                        )
                        if (pinyin.isNotBlank()) {
                            Text(
                                text = pinyin,
                                fontFamily = AppFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = CobaltBlue
                            )
                        }
                    }
                }
            }

            // Bottom Cobalt Blue accent bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .background(CobaltBlue)
            )
        }
    }
}
