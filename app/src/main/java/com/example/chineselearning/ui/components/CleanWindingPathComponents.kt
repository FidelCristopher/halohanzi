package com.example.chineselearning.ui.components

import androidx.compose.runtime.getValue

import com.example.chineselearning.ui.theme.MutedSlate


import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.ui.theme.AppFontFamily
import com.example.chineselearning.ui.theme.NunitoFontFamily
import kotlin.math.cos
import kotlin.math.sin

// HaloHanzi Brand Palette (Orange #FF7A1A -> Coral Red #F25444, Warm Cream #FFFDF6, Soft Peach #FFEBD6, Sunny Yellow #FFC933, Teal #25B5BD, Espresso #2E140B)
val HaloOrange = Color(0xFFFF7A1A)
val HaloCoral = Color(0xFFF25444)
val HaloTeal = Color(0xFF25B5BD)
val HaloSoftYellow = Color(0xFFFFEFB5)
val CobaltBlue = HaloOrange
val CobaltDark = Color(0xFFE06008)
val CobaltBlueLight = Color(0xFFFF9447)
val LavenderCanvas = Color(0xFFFFFFFF)
val PathRibbonLavender = Color(0xFFFFEBD6)
val PromptCardLavender = Color(0xFFFFF4E6)
val MascotYellow = Color(0xFFFFC933)
val MascotYellowDark = Color(0xFFE5A910)
val PastelPink = HaloCoral
val InkDark = Color(0xFF2E140B)
val BorderSubtle = Color(0xFFF0ECE6)
val DashedSlotBorder = Color(0xFFD9C6B2)

val CLEAN_PATH_X_FRACTIONS = listOf(0.74f, 0.28f, 0.72f, 0.26f, 0.70f, 0.30f, 0.68f, 0.32f)
val CLEAN_NODE_ROW_HEIGHT = 122.dp
val CLEAN_NODE_SIZE = 74.dp
val CLEAN_ACTIVE_NODE_SIZE = 92.dp

/**
 * Compact clean top bar over Warm Cream canvas (no big hero box!):
 * Left: SoftYellow avatar + white HSK selector pill | Right: white Streak & XP pills.
 */
@Composable
fun CleanCompactTopBar(
    selectedHskLevel: Int,
    xpScore: Int,
    onHskClick: () -> Unit,
    hskDropdownContent: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            Surface(
                onClick = onHskClick,
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = BorderStroke(1.2.dp, BorderSubtle),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "HSK $selectedHskLevel",
                        fontFamily = NunitoFontFamily,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = HaloOrange
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Pilih HSK",
                        tint = HaloOrange,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
            hskDropdownContent()
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = BorderStroke(1.dp, BorderSubtle),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Streak",
                        tint = HaloOrange,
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
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = BorderStroke(1.dp, BorderSubtle),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "XP",
                        tint = MascotYellow,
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
}

private data class StickyChapterState(
    val unitNumber: Int,
    val hskLevel: Int,
    val title: String,
    val completedCount: Int,
    val totalCount: Int
)

/**
 * Sticky Chapter Header:
 * - Container stays CONSTANT (padding 20.dp x 16.dp, 26.dp radius).
 * - ONLY inner text animates with 2-way directional slide + fade (scroll down = slide up, scroll up = slide down).
 * - Crisp reference.webp typographic contrast: thin uppercase "HSK X · BAB N" (no pill box!) + big bold 22.sp title.
 * - Background smoothly transitions between HaloHanzi Orange->Coral (unlocked) and Soft Gray (locked).
 */
@Composable
fun CleanStickyChapterHeader(
    unitNumber: Int,
    hskLevel: Int,
    title: String,
    completedCount: Int,
    totalCount: Int,
    isUnlocked: Boolean = true,
    modifier: Modifier = Modifier
) {
    val bgStart by animateColorAsState(
        targetValue = if (isUnlocked) HaloOrange else Color(0xFFE5E7EB),
        animationSpec = tween(260),
        label = "stickyBgStart"
    )
    val bgEnd by animateColorAsState(
        targetValue = if (isUnlocked) HaloCoral else Color(0xFFD1D5DB),
        animationSpec = tween(260),
        label = "stickyBgEnd"
    )
    val subtitleColor by animateColorAsState(
        targetValue = if (isUnlocked) Color.White.copy(alpha = 0.85f) else Color(0xFF6B7280),
        animationSpec = tween(260),
        label = "stickySubtitleColor"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isUnlocked) Color.White else Color(0xFF4B5563),
        animationSpec = tween(260),
        label = "stickyContentColor"
    )
    val badgeBg by animateColorAsState(
        targetValue = if (isUnlocked) Color.White.copy(alpha = 0.22f) else Color(0xFF9CA3AF).copy(alpha = 0.24f),
        animationSpec = tween(260),
        label = "stickyBadgeBg"
    )

    val chapterState = StickyChapterState(unitNumber, hskLevel, title, completedCount, totalCount)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(28.dp),
        color = Color.Transparent,
        shadowElevation = if (isUnlocked) 6.dp else 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(bgStart, bgEnd)))
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AnimatedContent(
                targetState = chapterState,
                transitionSpec = {
                    val goingDown = targetState.unitNumber >= initialState.unitNumber
                    if (goingDown) {
                        (slideInVertically(animationSpec = tween(220)) { it } + fadeIn(tween(220))) togetherWith
                            (slideOutVertically(animationSpec = tween(160)) { -it } + fadeOut(tween(160)))
                    } else {
                        (slideInVertically(animationSpec = tween(220)) { -it } + fadeIn(tween(220))) togetherWith
                            (slideOutVertically(animationSpec = tween(160)) { it } + fadeOut(tween(160)))
                    }
                },
                modifier = Modifier.weight(1f),
                label = "stickyChapterText2Way"
            ) { state ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "HSK ${state.hskLevel} · BAB ${state.unitNumber}",
                        fontFamily = AppFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 1.4.sp,
                        color = subtitleColor,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = state.title,
                        fontFamily = NunitoFontFamily,
                        fontSize = 26.sp,
                        lineHeight = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = contentColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = badgeBg
            ) {
                AnimatedContent(
                    targetState = chapterState,
                    transitionSpec = {
                        val goingDown = targetState.unitNumber >= initialState.unitNumber
                        if (goingDown) {
                            (slideInVertically(animationSpec = tween(220)) { it } + fadeIn(tween(220))) togetherWith
                                (slideOutVertically(animationSpec = tween(160)) { -it } + fadeOut(tween(160)))
                        } else {
                            (slideInVertically(animationSpec = tween(220)) { -it } + fadeIn(tween(220))) togetherWith
                                (slideOutVertically(animationSpec = tween(160)) { it } + fadeOut(tween(160)))
                        }
                    },
                    label = "stickyChapterProgress2Way"
                ) { state ->
                    Text(
                        text = "${state.completedCount}/${state.totalCount}",
                        fontFamily = NunitoFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = contentColor,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

/**
 * Slim, clean chapter divider pill (no giant box!) placed above each chapter's winding path.
 */
@Composable
fun CleanChapterPillHeader(
    unitNumber: Int,
    title: String,
    completedCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = HaloTeal
        ) {
            Text(
                text = "BAB $unitNumber",
                fontFamily = NunitoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
        Text(
            text = title,
            fontFamily = NunitoFontFamily,
            fontSize = 15.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = InkDark,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = PathRibbonLavender
        ) {
            Text(
                text = "$completedCount/$totalCount",
                fontFamily = NunitoFontFamily,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = HaloOrange,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
            )
        }
    }
}

/**
 * Large expressive Canvas-drawn HaloHanzi Red Panda Face Mascot (132.dp, NO circle frame!)
 * with 6 distinct expressions & lively organic animations (poseIndex = unitNumber % 6):
 * 0: Happy Wink & Wave   | 1: Starry-Eyed Excited | 2: Curious Thinking
 * 3: Cool Sunglasses     | 4: Heart Eyes          | 5: Laughing Cozy
 */
@Composable
fun RedPandaFaceMascot(
    modifier: Modifier = Modifier,
    size: Dp = 132.dp,
    poseIndex: Int = 0,
    faceLeft: Boolean = false
) {
    val pose = ((poseIndex % 6) + 6) % 6
    val infinite = rememberInfiniteTransition(label = "redPandaFace_$pose")

    val animY = when (pose) {
        0, 5 -> infinite.animateFloat(
            initialValue = -3f,
            targetValue = 3f,
            animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "faceY"
        ).value
        1, 4 -> infinite.animateFloat(
            initialValue = -7f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(780, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "bounceY"
        ).value
        else -> 0f
    }

    val animRot = when (pose) {
        0 -> infinite.animateFloat(
            initialValue = -3.5f,
            targetValue = 3.5f,
            animationSpec = infiniteRepeatable(tween(1700, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "rot0"
        ).value
        2 -> infinite.animateFloat(
            initialValue = -7f,
            targetValue = 2f,
            animationSpec = infiniteRepeatable(tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "rot2"
        ).value
        3, 5 -> infinite.animateFloat(
            initialValue = -3f,
            targetValue = 3f,
            animationSpec = infiniteRepeatable(tween(2000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "rot3"
        ).value
        else -> 0f
    }

    val waveAngle = infinite.animateFloat(
        initialValue = -10f,
        targetValue = 14f,
        animationSpec = infiniteRepeatable(tween(620, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pawWave"
    ).value

    Canvas(
        modifier = modifier
            .size(size)
            .graphicsLayer {
                translationY = animY
                rotationZ = animRot
                scaleX = if (faceLeft) -1f else 1f
            }
    ) {
        val w = this.size.width
        val h = this.size.height
        val outlineStroke = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
        val cream = Color(0xFFFFFDF6)

        // Soft ground shadow
        drawOval(
            color = Color(0x182E140B),
            topLeft = Offset(w * 0.18f, h * 0.87f),
            size = Size(w * 0.64f, h * 0.10f)
        )

        // Left & Right rounded ears
        val leftEarCenter = Offset(w * 0.24f, h * 0.24f)
        val rightEarCenter = Offset(w * 0.76f, h * 0.24f)
        listOf(leftEarCenter, rightEarCenter).forEach { ec ->
            drawCircle(color = InkDark, radius = w * 0.155f, center = ec)
            drawCircle(color = HaloOrange, radius = w * 0.132f, center = ec)
            drawCircle(color = cream, radius = w * 0.088f, center = ec)
        }

        // Main chubby round-oval head
        val headTopLeft = Offset(w * 0.13f, h * 0.22f)
        val headSize = Size(w * 0.74f, h * 0.64f)
        drawOval(color = HaloOrange, topLeft = headTopLeft, size = headSize)
        drawOval(color = InkDark, topLeft = headTopLeft, size = headSize, style = outlineStroke)

        // Cream cheek patches (classic red panda markings)
        drawOval(
            color = cream,
            topLeft = Offset(w * 0.16f, h * 0.48f),
            size = Size(w * 0.26f, h * 0.24f)
        )
        drawOval(
            color = cream,
            topLeft = Offset(w * 0.58f, h * 0.48f),
            size = Size(w * 0.26f, h * 0.24f)
        )
        // Cream muzzle
        drawOval(
            color = cream,
            topLeft = Offset(w * 0.35f, h * 0.56f),
            size = Size(w * 0.30f, h * 0.22f)
        )

        // Cute cream oval eyebrows
        drawOval(
            color = cream,
            topLeft = Offset(w * 0.29f, h * 0.35f),
            size = Size(w * 0.12f, h * 0.065f)
        )
        drawOval(
            color = cream,
            topLeft = Offset(w * 0.59f, h * 0.35f),
            size = Size(w * 0.12f, h * 0.065f)
        )

        // Coral cheek tear-stripes
        drawLine(
            color = HaloCoral,
            start = Offset(w * 0.27f, h * 0.57f),
            end = Offset(w * 0.23f, h * 0.68f),
            strokeWidth = w * 0.036f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = HaloCoral,
            start = Offset(w * 0.73f, h * 0.57f),
            end = Offset(w * 0.77f, h * 0.68f),
            strokeWidth = w * 0.036f,
            cap = StrokeCap.Round
        )

        // Teal scarf under chin
        drawRoundRect(
            color = HaloTeal,
            topLeft = Offset(w * 0.28f, h * 0.79f),
            size = Size(w * 0.44f, h * 0.11f),
            cornerRadius = CornerRadius(w * 0.055f, w * 0.055f)
        )
        drawRoundRect(
            color = InkDark,
            topLeft = Offset(w * 0.28f, h * 0.79f),
            size = Size(w * 0.44f, h * 0.11f),
            cornerRadius = CornerRadius(w * 0.055f, w * 0.055f),
            style = Stroke(width = w * 0.024f)
        )

        // Small cute nose
        drawOval(
            color = InkDark,
            topLeft = Offset(w * 0.46f, h * 0.58f),
            size = Size(w * 0.08f, h * 0.055f)
        )

        val leftEye = Offset(w * 0.36f, h * 0.50f)
        val rightEye = Offset(w * 0.64f, h * 0.50f)

        // 6 DISTINCT EXPRESSIONS!
        when (pose) {
            0 -> { // Happy Wink & Wave
                drawCircle(color = InkDark, radius = w * 0.056f, center = leftEye)
                drawCircle(color = Color.White, radius = w * 0.021f, center = Offset(leftEye.x - w * 0.016f, leftEye.y - h * 0.018f))
                // Right eye cute wink (^)
                drawArc(
                    color = InkDark,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(rightEye.x - w * 0.06f, rightEye.y - h * 0.035f),
                    size = Size(w * 0.12f, h * 0.08f),
                    style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
                )
                // Wide happy smile
                drawArc(
                    color = InkDark,
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(w * 0.41f, h * 0.62f),
                    size = Size(w * 0.18f, h * 0.11f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
                // Waving paw on right
                val pawY = h * 0.72f + waveAngle * 0.35f
                drawOval(color = InkDark, topLeft = Offset(w * 0.79f, pawY), size = Size(w * 0.15f, h * 0.13f))
                drawOval(color = HaloOrange, topLeft = Offset(w * 0.805f, pawY + h * 0.015f), size = Size(w * 0.12f, h * 0.10f))
            }

            1 -> { // Starry-Eyed Excited
                listOf(leftEye, rightEye).forEach { c ->
                    val star = Path()
                    val pts = 5
                    for (i in 0 until pts * 2) {
                        val r = if (i % 2 == 0) w * 0.072f else w * 0.032f
                        val a = (i * Math.PI / pts) - Math.PI / 2
                        val px = c.x + (cos(a) * r).toFloat()
                        val py = c.y + (sin(a) * r).toFloat()
                        if (i == 0) star.moveTo(px, py) else star.lineTo(px, py)
                    }
                    star.close()
                    drawPath(star, color = MascotYellow)
                    drawPath(star, color = InkDark, style = Stroke(width = w * 0.016f))
                }
                // Open excited :D mouth
                drawArc(
                    color = HaloCoral,
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(w * 0.41f, h * 0.63f),
                    size = Size(w * 0.18f, h * 0.12f)
                )
                drawArc(
                    color = InkDark,
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(w * 0.41f, h * 0.63f),
                    size = Size(w * 0.18f, h * 0.12f),
                    style = Stroke(width = w * 0.022f)
                )
            }

            2 -> { // Curious Thinking
                listOf(leftEye, rightEye).forEach { c ->
                    drawCircle(color = InkDark, radius = w * 0.052f, center = Offset(c.x + w * 0.018f, c.y - h * 0.018f))
                    drawCircle(color = Color.White, radius = w * 0.018f, center = Offset(c.x + w * 0.03f, c.y - h * 0.03f))
                }
                // Small thoughtful mouth
                drawLine(
                    color = InkDark,
                    start = Offset(w * 0.45f, h * 0.69f),
                    end = Offset(w * 0.55f, h * 0.675f),
                    strokeWidth = w * 0.028f,
                    cap = StrokeCap.Round
                )
                // Small paw resting on chin
                drawOval(color = InkDark, topLeft = Offset(w * 0.54f, h * 0.71f), size = Size(w * 0.14f, h * 0.11f))
                drawOval(color = HaloOrange, topLeft = Offset(w * 0.555f, h * 0.725f), size = Size(w * 0.11f, h * 0.08f))
            }

            3 -> { // Cool Sunglasses
                // Bridge
                drawLine(
                    color = InkDark,
                    start = Offset(w * 0.45f, h * 0.49f),
                    end = Offset(w * 0.55f, h * 0.49f),
                    strokeWidth = w * 0.035f
                )
                // Left & Right cool dark-teal lenses
                listOf(Offset(w * 0.24f, h * 0.43f), Offset(w * 0.54f, h * 0.43f)).forEach { tl ->
                    drawRoundRect(
                        color = Color(0xFF134E4A),
                        topLeft = tl,
                        size = Size(w * 0.22f, h * 0.13f),
                        cornerRadius = CornerRadius(w * 0.045f, w * 0.045f)
                    )
                    drawRoundRect(
                        color = InkDark,
                        topLeft = tl,
                        size = Size(w * 0.22f, h * 0.13f),
                        cornerRadius = CornerRadius(w * 0.045f, w * 0.045f),
                        style = Stroke(width = w * 0.026f)
                    )
                    // Lens shine
                    drawLine(
                        color = Color.White.copy(alpha = 0.7f),
                        start = Offset(tl.x + w * 0.05f, tl.y + h * 0.025f),
                        end = Offset(tl.x + w * 0.11f, tl.y + h * 0.095f),
                        strokeWidth = w * 0.02f,
                        cap = StrokeCap.Round
                    )
                }
                // Confident smirk
                drawArc(
                    color = InkDark,
                    startAngle = 20f,
                    sweepAngle = 120f,
                    useCenter = false,
                    topLeft = Offset(w * 0.42f, h * 0.62f),
                    size = Size(w * 0.18f, h * 0.10f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
            }

            4 -> { // Heart Eyes
                listOf(leftEye, rightEye).forEach { c ->
                    val r = w * 0.055f
                    drawCircle(color = HaloCoral, radius = r * 0.62f, center = Offset(c.x - r * 0.42f, c.y - r * 0.2f))
                    drawCircle(color = HaloCoral, radius = r * 0.62f, center = Offset(c.x + r * 0.42f, c.y - r * 0.2f))
                    val tri = Path().apply {
                        moveTo(c.x - r * 0.98f, c.y)
                        lineTo(c.x + r * 0.98f, c.y)
                        lineTo(c.x, c.y + r * 1.15f)
                        close()
                    }
                    drawPath(tri, color = HaloCoral)
                }
                drawArc(
                    color = InkDark,
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(w * 0.42f, h * 0.63f),
                    size = Size(w * 0.16f, h * 0.09f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
            }

            else -> { // 5: Laughing Cozy (^ ^)
                listOf(leftEye, rightEye).forEach { c ->
                    drawArc(
                        color = InkDark,
                        startAngle = 200f,
                        sweepAngle = 140f,
                        useCenter = false,
                        topLeft = Offset(c.x - w * 0.06f, c.y - h * 0.035f),
                        size = Size(w * 0.12f, h * 0.08f),
                        style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
                    )
                }
                // Rosy round cheeks
                drawCircle(color = Color(0xFFFF8A80).copy(alpha = 0.55f), radius = w * 0.055f, center = Offset(w * 0.27f, h * 0.58f))
                drawCircle(color = Color(0xFFFF8A80).copy(alpha = 0.55f), radius = w * 0.055f, center = Offset(w * 0.73f, h * 0.58f))
                // Big happy laugh
                drawArc(
                    color = InkDark,
                    startAngle = 10f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(w * 0.40f, h * 0.62f),
                    size = Size(w * 0.20f, h * 0.11f),
                    style = Stroke(width = w * 0.03f, cap = StrokeCap.Round)
                )
            }
        }
    }
}

/**
 * HaloHanzi Transparent Red Panda Mascot (NO white circle frame!) with 4 lively organic animated poses:
 * - Pose 0 (Cheerful Wave): gentle breathing translationY + cheerful sway -4..4 deg
 * - Pose 1 (Curious Tilt): head tilt -8..2 deg + subtle scale pulse 0.97..1.03
 * - Pose 2 (Happy Bounce): bouncy hop -8..0f + optional horizontal flip facing the path
 * - Pose 3 (Cozy Chill): mascot_red_panda_branch + relaxed sway -3..3 deg
 */
@Composable
fun RedPandaMascot(
    modifier: Modifier = Modifier,
    size: Dp = 112.dp,
    poseIndex: Int = 0,
    faceLeft: Boolean = false
) {
    val pose = ((poseIndex % 4) + 4) % 4
    val infinite = rememberInfiniteTransition(label = "redPandaPose_$pose")

    val animTranslateY = when (pose) {
        0 -> infinite.animateFloat(
            initialValue = -4f,
            targetValue = 4f,
            animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "waveY"
        ).value
        2 -> infinite.animateFloat(
            initialValue = -10f,
            targetValue = 0f,
            animationSpec = infiniteRepeatable(tween(680, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "bounceY"
        ).value
        else -> 0f
    }

    val animRotation = when (pose) {
        0 -> infinite.animateFloat(
            initialValue = -4f,
            targetValue = 4f,
            animationSpec = infiniteRepeatable(tween(1700, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "waveRot"
        ).value
        1 -> infinite.animateFloat(
            initialValue = -8f,
            targetValue = 2f,
            animationSpec = infiniteRepeatable(tween(1900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "tiltRot"
        ).value
        3 -> infinite.animateFloat(
            initialValue = -3f,
            targetValue = 3f,
            animationSpec = infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "chillRot"
        ).value
        else -> 0f
    }

    val animScale = if (pose == 1) {
        infinite.animateFloat(
            initialValue = 0.97f,
            targetValue = 1.03f,
            animationSpec = infiniteRepeatable(tween(1400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
            label = "tiltScale"
        ).value
    } else 1f

    val drawableRes = if (pose == 3) R.drawable.mascot_red_panda_branch else R.drawable.mascot_red_panda

    Image(
        painter = painterResource(id = drawableRes),
        contentDescription = "Maskot HaloHanzi",
        contentScale = ContentScale.Fit,
        modifier = modifier
            .size(size)
            .graphicsLayer {
                translationY = animTranslateY
                rotationZ = animRotation
                scaleX = (if (faceLeft) -1f else 1f) * animScale
                scaleY = animScale
            }
    )
}

/**
 * Alias kept for backward compatibility — delegates directly to [RedPandaMascot].
 */
@Composable
fun PipMascot(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp
) {
    RedPandaMascot(modifier = modifier, size = size)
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
        color = Color.Transparent,
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(listOf(HaloOrange, HaloCoral))
                )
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
                            .background(HaloSoftYellow),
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
                        color = HaloTeal,
                        modifier = Modifier.rotate(-6f)
                    ) {
                        Text(
                            text = "UNIT $unitNumber",
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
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
        color = Color.Transparent,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(HaloOrange, HaloCoral)))
                .padding(horizontal = 18.dp, vertical = 14.dp),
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
 * Wide, organic Soft Peach winding ribbon path (72.dp) with crisp white dashed centerline (4.dp).
 * Shares exact (x, y) node centers with HomeScreen so every checkpoint sits 100% centered on the path!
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
                val dy = p1.y - p0.y
                // Slight organic asymmetry on cubic bezier control points
                val c1y = p0.y + dy * if (i % 2 == 0) 0.58f else 0.46f
                val c2y = p0.y + dy * if (i % 2 == 0) 0.42f else 0.54f
                cubicTo(p0.x, c1y, p1.x, c2y, p1.x, p1.y)
            }
        }

        // Outer Soft Peach ribbon (72.dp)
        drawPath(
            path = path,
            color = PathRibbonLavender,
            style = Stroke(width = 72.dp.toPx(), cap = StrokeCap.Round)
        )
        // Inner crisp white dashed centerline (4.dp)
        drawPath(
            path = path,
            color = Color.White,
            style = Stroke(
                width = 4.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 16f), 0f)
            )
        )

        // Small 4-point sparkles (#FFC933 & #25B5BD) flanking the winding path
        val sparkles = listOf(
            Triple(Offset(w * 0.16f, rowH * 0.85f), 7.dp.toPx(), MascotYellow),
            Triple(Offset(w * 0.88f, rowH * 1.55f), 6.5.dp.toPx(), HaloTeal),
            Triple(Offset(w * 0.14f, rowH * 2.55f), 6.5.dp.toPx(), HaloTeal),
            Triple(Offset(w * 0.86f, rowH * 3.35f), 7.dp.toPx(), MascotYellow)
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
 * Pure Circular Stage Checkpoint (centered 100% on the winding path):
 * - Completed: 74.dp Halo Orange (#FF7A1A) with 3D bottom lip + bold white check
 * - Active: 92.dp White + Dashed Gold outer ring + 74.dp Sunny Yellow inner circle + Halo Orange star
 * - Locked: 74.dp White circle + subtle border + muted lock
 */
@Composable
fun CleanStageNode(
    node: PathNode,
    stageIndex: Int,
    isCompleted: Boolean,
    isCurrentActive: Boolean,
    isLocked: Boolean,
    progressFraction: Float = 0f,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        isCurrentActive -> {
            Box(
                modifier = modifier
                    .size(CLEAN_ACTIVE_NODE_SIZE)
                    .clip(CircleShape)
                    .clickable(onClick = onClick),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val ringRadius = size.minDimension * 0.46f
                    drawCircle(color = Color.White, radius = ringRadius)
                    // Base dashed gold ring for remaining parts
                    drawCircle(
                        color = MascotYellow,
                        radius = ringRadius,
                        style = Stroke(
                            width = 3.5.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(13f, 8f), 0f)
                        )
                    )
                    // Solid Halo Orange progress arc for completed parts (e.g. 180° for 1/2!)
                    val clamped = progressFraction.coerceIn(0f, 1f)
                    if (clamped > 0f) {
                        val arcInset = size.minDimension * 0.04f
                        val arcSize = size.minDimension - arcInset * 2f
                        drawArc(
                            color = HaloOrange,
                            startAngle = -90f,
                            sweepAngle = 360f * clamped,
                            useCenter = false,
                            topLeft = Offset(arcInset, arcInset),
                            size = Size(arcSize, arcSize),
                            style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .size(74.dp)
                        .shadow(6.dp, CircleShape, ambientColor = MascotYellow, spotColor = MascotYellow)
                        .clip(CircleShape)
                        .background(MascotYellowDark),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(70.dp)
                            .clip(CircleShape)
                            .background(MascotYellow),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Mulai",
                            tint = HaloOrange,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            }
        }

        isCompleted -> {
            Box(
                modifier = modifier
                    .size(CLEAN_NODE_SIZE)
                    .shadow(6.dp, CircleShape, ambientColor = HaloOrange, spotColor = HaloOrange)
                    .clip(CircleShape)
                    .background(CobaltDark)
                    .clickable(onClick = onClick),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .clip(CircleShape)
                        .background(HaloOrange),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selesai",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        else -> {
            // Locked stage: NO lock icon — show normal stage icon grayed out (#E5E7EB face, #D1D5DB bevel, #9CA3AF icon)
            val stageIcon = when (node.iconType) {
                NodeIconType.CAP -> Icons.Default.School
                NodeIconType.DUMBBELL -> Icons.Default.FitnessCenter
                NodeIconType.SHUFFLE -> Icons.Default.Shuffle
                NodeIconType.BOOK -> Icons.Default.MenuBook
                NodeIconType.CHEST -> Icons.Default.EmojiEvents
                else -> Icons.Default.Star
            }
            Box(
                modifier = modifier
                    .size(CLEAN_NODE_SIZE)
                    .shadow(3.dp, CircleShape)
                    .clip(CircleShape)
                    .background(Color(0xFFD1D5DB))
                    .clickable(onClick = onClick),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE5E7EB)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = stageIcon,
                        contentDescription = node.title,
                        tint = Color(0xFF9CA3AF),
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }
    }
}

/**
 * Callout card ("MULAI / Tahap N · 5 mnt" or "LANJUT / Tahap N · Bagian 2/2") positioned beside the active gold node!
 */
@Composable
fun CleanActiveStartCallout(
    stageIndex: Int,
    progressCount: Int = 0,
    maxParts: Int = 2,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isInProgress = progressCount > 0 && progressCount < maxParts
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 4.dp,
        border = BorderStroke(1.2.dp, PathRibbonLavender),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp)) {
            Text(
                text = if (isInProgress) "LANJUT" else "MULAI",
                fontFamily = NunitoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = HaloOrange
            )
            Text(
                text = if (isInProgress) {
                    "Tahap ${stageIndex + 1} · Bagian ${progressCount + 1}/$maxParts"
                } else {
                    "Tahap ${stageIndex + 1} · 5 mnt"
                },
                fontFamily = AppFontFamily,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Medium,
                color = MutedSlate
            )
        }
    }
}

/**
 * Clean White Prompt Card for LessonExerciseScreen (no mascot or awning strips — pure crisp text & audio):
 * Rounded 20.dp white card with soft shadow, Teal speaker button, "Ketuk untuk mendengar", bold Hanzi & Pinyin.
 */
@Composable
fun CleanAwningPromptCard(
    hanzi: String,
    pinyin: String,
    onSpeakClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = Color(0x14000000),
                spotColor = Color(0x14000000)
            ),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.clickable(onClick = onSpeakClick)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(HaloTeal),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Dengar audio",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = "Ketuk untuk mendengar",
                    fontFamily = AppFontFamily,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MutedSlate
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            // Per-character aligned Hanzi (28.sp Bold) directly above its Pinyin syllable (14.sp Bold Teal)
            // Uses PinyinSyllableSplitter so joined Pinyin like "Yìndùníxīyà" or "xuéshēng" splits accurately!
            val hanziChars = hanzi.filter { !it.isWhitespace() }.toList()
            val pinyinSyllables = PinyinSyllableSplitter.splitSyllables(pinyin, expectedCount = hanziChars.size)
            if (hanziChars.isNotEmpty() && hanziChars.size == pinyinSyllables.size) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    hanziChars.forEachIndexed { idx, ch ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = ch.toString(),
                                fontFamily = AppFontFamily,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = pinyinSyllables[idx],
                                fontFamily = AppFontFamily,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = HaloTeal
                            )
                        }
                    }
                }
            } else {
                Text(
                    text = hanzi,
                    fontFamily = AppFontFamily,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark
                )
                if (pinyin.isNotBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = pinyin,
                        fontFamily = AppFontFamily,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = HaloTeal
                    )
                }
            }
        }
    }
}

