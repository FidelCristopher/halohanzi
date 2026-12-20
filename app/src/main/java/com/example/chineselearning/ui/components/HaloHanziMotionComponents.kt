package com.example.chineselearning.ui.components

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.chineselearning.R
import com.example.chineselearning.ui.theme.GoldChest
import com.example.chineselearning.ui.theme.LeafGreen
import com.example.chineselearning.ui.theme.LeafGreenBright
import com.example.chineselearning.ui.theme.RubyCoral
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Centralized motion specifications for HaloHanzi learning flows.
 * Provides consistent spring physics and eased transitions across stages,
 * answer feedback sheets, and screen navigation.
 */
object HaloHanziMotionSpecs {

    /**
     * Smooth horizontal slide-and-fade transition between exercise items and stages.
     */
    fun stageSlideTransition(): ContentTransform {
        val enter = slideInHorizontally(
            animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
            initialOffsetX = { fullWidth -> (fullWidth * 0.38f).toInt() }
        ) + fadeIn(animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing))

        val exit = slideOutHorizontally(
            animationSpec = tween(durationMillis = 240, easing = FastOutSlowInEasing),
            targetOffsetX = { fullWidth -> -(fullWidth * 0.32f).toInt() }
        ) + fadeOut(animationSpec = tween(durationMillis = 190))

        return enter togetherWith exit
    }

    /**
     * Tactile upward slide transition for the bottom answer feedback sheet.
     */
    fun feedbackSheetTransition(isEnteringFeedback: Boolean): ContentTransform {
        return if (isEnteringFeedback) {
            (slideInVertically(
                animationSpec = spring(
                    dampingRatio = 0.78f,
                    stiffness = Spring.StiffnessMediumLow
                ),
                initialOffsetY = { fullHeight -> (fullHeight * 0.55f).toInt() }
            ) + fadeIn(animationSpec = tween(durationMillis = 200))) togetherWith
                fadeOut(animationSpec = tween(durationMillis = 120))
        } else {
            fadeIn(animationSpec = tween(durationMillis = 180)) togetherWith
                (slideOutVertically(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
                    targetOffsetY = { fullHeight -> (fullHeight * 0.45f).toInt() }
                ) + fadeOut(animationSpec = tween(durationMillis = 140)))
        }
    }

    /**
     * Immersive screen transition when entering or leaving a chapter stage lesson.
     */
    fun screenEntryTransition(isOpeningLesson: Boolean): ContentTransform {
        return if (isOpeningLesson) {
            (slideInHorizontally(
                animationSpec = tween(durationMillis = 320, easing = FastOutSlowInEasing),
                initialOffsetX = { fullWidth -> (fullWidth * 0.25f).toInt() }
            ) + fadeIn(animationSpec = tween(durationMillis = 260))) togetherWith
                fadeOut(animationSpec = tween(durationMillis = 200))
        } else {
            fadeIn(animationSpec = tween(durationMillis = 240)) togetherWith
                (slideOutHorizontally(
                    animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing),
                    targetOffsetX = { fullWidth -> (fullWidth * 0.25f).toInt() }
                ) + fadeOut(animationSpec = tween(durationMillis = 200)))
        }
    }

    /**
     * Bouncy pop transition for combo streak badges and encouragement headers.
     */
    fun comboHeaderTransition(): ContentTransform {
        val enter = scaleIn(
            initialScale = 0.82f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            )
        ) + fadeIn(animationSpec = tween(durationMillis = 180))
        val exit = fadeOut(animationSpec = tween(durationMillis = 120))
        return enter togetherWith exit
    }
}

/**
 * HaloHanzi animated exercise progress bar featuring:
 * - Smooth eased fill with a glossy specular top highlight
 * - Streak flame gradient crossfade at combo >= 3
 * - Golden-mint expanding ring & radial sparkle burst at the leading tip on progress increments
 */
@Composable
fun HaloHanziExerciseProgressBar(
    progress: Float,
    streakFireTransition: Float,
    burstTrigger: Int,
    modifier: Modifier = Modifier
) {
    val clampedProgress = progress.coerceIn(0f, 1f)
    val burstProgress = remember { Animatable(1f) }
    val targetPulse = remember { Animatable(1f) }

    LaunchedEffect(burstTrigger) {
        if (burstTrigger > 0) {
            burstProgress.snapTo(0f)
            burstProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing)
            )
        }
    }

    LaunchedEffect(burstTrigger) {
        if (burstTrigger > 0) {
            targetPulse.snapTo(1f)
            targetPulse.animateTo(
                targetValue = 1.24f,
                animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing)
            )
            targetPulse.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        }
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(22.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            // Track container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(11.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFFE5EFE0))
            ) {
                // Base Botanical Leaf Green Fill
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(fraction = clampedProgress)
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    LeafGreen,
                                    LeafGreenBright
                                )
                            )
                        )
                )

                // Streak Flame Gradient Crossfade
                if (streakFireTransition > 0f) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(fraction = clampedProgress)
                            .clip(RoundedCornerShape(6.dp))
                            .graphicsLayer { alpha = streakFireTransition }
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFF9800),
                                        Color(0xFFFF5722),
                                        Color(0xFFFFD54F)
                                    )
                                )
                            )
                    )
                }

                // Specular top highlight strip for tactile depth
                if (clampedProgress > 0.03f) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = clampedProgress)
                            .padding(horizontal = 4.dp, vertical = 2.dp)
                            .height(3.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color.White.copy(alpha = 0.38f))
                    )
                }
            }

            // Leading-tip golden-mint sparkle ring & rays on increment
            val t = burstProgress.value
            if (t < 0.99f && clampedProgress > 0f) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val tipX = (size.width * clampedProgress).coerceIn(10f, size.width - 10f)
                    val tipY = size.height / 2f
                    val alpha = (1f - t).coerceIn(0f, 1f)

                    // Expanding glow ring
                    val ringRadius = 6.dp.toPx() + (13.dp.toPx() * t)
                    drawCircle(
                        color = Color(0xFFFFC107).copy(alpha = alpha * 0.75f),
                        radius = ringRadius,
                        center = Offset(tipX, tipY),
                        style = Stroke(width = 2.2.dp.toPx() * (1f - t * 0.5f))
                    )

                    // 6 radial celebration rays
                    val innerR = 7.dp.toPx() + (5.dp.toPx() * t)
                    val outerR = 11.dp.toPx() + (11.dp.toPx() * t)
                    for (i in 0 until 6) {
                        val angleRad = (i * 60.0 - 15.0) * PI / 180.0
                        val start = Offset(
                            x = tipX + (cos(angleRad) * innerR).toFloat(),
                            y = tipY + (sin(angleRad) * innerR).toFloat()
                        )
                        val end = Offset(
                            x = tipX + (cos(angleRad) * outerR).toFloat(),
                            y = tipY + (sin(angleRad) * outerR).toFloat()
                        )
                        drawLine(
                            color = if (i % 2 == 0) {
                                GoldChest.copy(alpha = alpha)
                            } else {
                                LeafGreenBright.copy(alpha = alpha)
                            },
                            start = start,
                            end = end,
                            strokeWidth = 2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Icon(
            painter = painterResource(R.drawable.ic_target),
            contentDescription = "Target",
            tint = Color.Unspecified,
            modifier = Modifier
                .size(21.dp)
                .graphicsLayer {
                    scaleX = targetPulse.value
                    scaleY = targetPulse.value
                }
        )
    }
}

/**
 * Animated circular result badge for the HaloHanzi answer feedback banner.
 * Pops with spring physics and emits an 8-ray celebration burst when the answer is correct.
 */
@Composable
fun HaloHanziAnswerBadge(
    isCorrect: Boolean,
    triggerKey: Any,
    modifier: Modifier = Modifier
) {
    val badgeScale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "answerBadgeScale"
    )
    val popScale = remember { Animatable(0.55f) }
    val burstAnim = remember { Animatable(0f) }

    LaunchedEffect(triggerKey, isCorrect) {
        popScale.snapTo(0.55f)
        popScale.animateTo(
            targetValue = 1.0f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        )
    }

    LaunchedEffect(triggerKey, isCorrect) {
        if (isCorrect) {
            burstAnim.snapTo(0f)
            burstAnim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 460, easing = FastOutSlowInEasing)
            )
        } else {
            burstAnim.snapTo(1f)
        }
    }

    Box(
        modifier = modifier.size(44.dp),
        contentAlignment = Alignment.Center
    ) {
        // Radial 8-ray celebratory burst on correct answer
        val t = burstAnim.value
        if (isCorrect && t < 0.99f) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val alpha = (1f - t).coerceIn(0f, 1f)
                val innerR = 16.dp.toPx() + (3.dp.toPx() * t)
                val outerR = 19.dp.toPx() + (7.dp.toPx() * t)

                for (i in 0 until 8) {
                    val rad = (i * 45.0) * PI / 180.0
                    drawLine(
                        color = LeafGreen.copy(alpha = alpha),
                        start = Offset(
                            x = cx + (cos(rad) * innerR).toFloat(),
                            y = cy + (sin(rad) * innerR).toFloat()
                        ),
                        end = Offset(
                            x = cx + (cos(rad) * outerR).toFloat(),
                            y = cy + (sin(rad) * outerR).toFloat()
                        ),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .size(32.dp)
                .graphicsLayer {
                    val s = popScale.value * badgeScale
                    scaleX = s
                    scaleY = s
                }
                .clip(CircleShape)
                .background(if (isCorrect) LeafGreen else RubyCoral),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isCorrect) Icons.Default.Check else Icons.Default.Close,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Twinkling 4-point star sparkle overlay for correctly selected option cards.
 */
@Composable
fun HaloHanziOptionSparkle(
    visible: Boolean,
    modifier: Modifier = Modifier,
    sparkleColor: Color = LeafGreen
) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(visible) {
        if (visible) {
            progress.snapTo(0f)
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing)
            )
        } else {
            progress.snapTo(0f)
        }
    }

    if (visible && progress.value > 0f && progress.value < 0.99f) {
        val t = progress.value
        val scale = if (t < 0.45f) t / 0.45f else 1f - ((t - 0.45f) / 0.55f)
        val alpha = scale.coerceIn(0f, 1f)

        Canvas(modifier = modifier.size(28.dp)) {
            val r = (size.minDimension / 2f) * scale
            val cx = size.width / 2f
            val cy = size.height / 2f
            val inner = r * 0.28f

            val path = Path().apply {
                moveTo(cx, cy - r)
                lineTo(cx + inner, cy - inner)
                lineTo(cx + r, cy)
                lineTo(cx + inner, cy + inner)
                lineTo(cx, cy + r)
                lineTo(cx - inner, cy + inner)
                lineTo(cx - r, cy)
                lineTo(cx - inner, cy - inner)
                close()
            }
            drawPath(path = path, color = sparkleColor.copy(alpha = alpha))
        }
    }
}
