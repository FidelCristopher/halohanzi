package com.example.chineselearning.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.ui.theme.DeepNavy
import com.example.chineselearning.ui.theme.NunitoFontFamily
import com.example.chineselearning.ui.theme.SlateGray

/**
 * 2.5D Flat-Vector Stage Action Popup harmonized with the active chapter's [IslandWorldTheme].
 * Replaces the old bright-yellow standalone box with a tactile white-surface + Era-accented
 * 3D card featuring a hexagonal badge, crisp typography, 3D MULAI/ULANGI button, and progress pill.
 */
@Composable
fun GoldenStagePopup(
    node: PathNode,
    xOffset: Dp,
    progressCount: Int = 1,
    theme: IslandWorldTheme? = null,
    onStartClick: () -> Unit,
    onTogglePartClick: () -> Unit = {}
) {
    val isGoldenState = node.isCompleted || node.iconType == NodeIconType.CHEST
    val accentPrimary = when {
        isGoldenState -> Color(0xFFE59800)
        theme != null -> theme.bannerMid
        else -> Color(0xFF285C1B)
    }
    val accentDarkRim = when {
        isGoldenState -> Color(0xFFB37000)
        theme != null -> theme.bannerStart
        else -> Color(0xFF1A3F11)
    }
    val softTintBg = when {
        isGoldenState -> Color(0xFFFFF7DB)
        theme != null -> theme.activeHexTint
        else -> Color(0xFFEBF7E6)
    }
    val iconTint = when {
        isGoldenState -> Color(0xFFD98200)
        theme != null -> theme.activeHexIconTint
        else -> Color(0xFF285C1B)
    }

    val (iconRes, categoryTitle) = when (node.iconType) {
        NodeIconType.CAP -> Pair(R.drawable.ic_cap, "Belajar")
        NodeIconType.DUMBBELL -> Pair(R.drawable.ic_dumbbell, "Latihan")
        NodeIconType.SHUFFLE -> Pair(R.drawable.ic_shuffle, "Latihan Komprehensif")
        NodeIconType.BOOK -> Pair(R.drawable.ic_book, "Kuis Cerita")
        NodeIconType.CHEST -> Pair(R.drawable.ic_handshake, "Review & Checkpoint Bab")
        NodeIconType.REST_AREA -> Pair(R.drawable.ic_gas_station, "Rest Area")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Crisp upward pointer notch aligned to the tapped hexagon node (cached via drawWithCache)
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .drawWithCache {
                    val centerX = ((size.width / 2f) + xOffset.toPx()).coerceIn(28.dp.toPx(), size.width - 28.dp.toPx())
                    val tipX = centerX
                    val tipY = 0f
                    val baseLeft = centerX - 11.dp.toPx()
                    val baseRight = centerX + 11.dp.toPx()
                    val baseY = size.height

                    val trianglePath = Path().apply {
                        moveTo(tipX, tipY)
                        lineTo(baseLeft, baseY)
                        lineTo(baseRight, baseY)
                        close()
                    }
                    val borderColor = accentPrimary.copy(alpha = 0.45f)
                    val strokePx = 1.6.dp.toPx()

                    onDrawBehind {
                        drawPath(path = trianglePath, color = Color.White)
                        drawLine(borderColor, Offset(baseLeft, baseY), Offset(tipX, tipY), strokeWidth = strokePx)
                        drawLine(borderColor, Offset(tipX, tipY), Offset(baseRight, baseY), strokeWidth = strokePx)
                    }
                }
        )

        // 2.5D Tactile Card Shell: Era-colored 3D bottom rim + crisp white elevated surface
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(22.dp),
                    spotColor = accentDarkRim.copy(alpha = 0.30f)
                )
                .clip(RoundedCornerShape(22.dp))
                .background(accentDarkRim)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 5.dp) // Exposes crisp 5dp 2.5D Era rim
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp, bottomStart = 18.dp, bottomEnd = 18.dp))
                    .background(Color.White)
                    .border(
                        width = 1.5.dp,
                        color = accentPrimary.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp, bottomStart = 18.dp, bottomEnd = 18.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                // Header Row: Hexagonal Stage Badge + Category Pill + Stage Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Mini 2.5D Hexagon Badge matching HexagonStageNode on the island map
                    Box(
                        modifier = Modifier
                            .size(width = 44.dp, height = 48.dp)
                            .clip(RoundedHexagonShape)
                            .background(
                                if (isGoldenState) {
                                    Brush.linearGradient(listOf(Color(0xFFFFE57F), Color(0xFFFFC107), Color(0xFFE89B00)))
                                } else {
                                    Brush.verticalGradient(listOf(accentPrimary, accentDarkRim))
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 37.dp, height = 41.dp)
                                .clip(RoundedHexagonShape)
                                .background(softTintBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(iconRes),
                                contentDescription = categoryTitle,
                                tint = iconTint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = softTintBg
                        ) {
                            Text(
                                text = categoryTitle.uppercase(),
                                fontFamily = NunitoFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.6.sp,
                                color = accentDarkRim,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = node.title,
                            fontFamily = NunitoFontFamily,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Action Row: 3D Era-Themed MULAI/ULANGI Button + Tactile Progress Pill
                val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                val progressText = "$progressCount/$maxParts"
                val buttonText = if (progressCount >= maxParts || node.isCompleted) "ULANGI" else "MULAI"

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Primary 3D Action Button (harmonized with island Era or Bright Glossy Gold)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .shadow(elevation = 4.dp, shape = RoundedCornerShape(18.dp))
                            .clip(RoundedCornerShape(18.dp))
                            .background(accentDarkRim)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    if (isGoldenState) {
                                        Brush.linearGradient(listOf(Color(0xFFFFD84D), Color(0xFFFFB81C)))
                                    } else {
                                        Brush.horizontalGradient(listOf(accentPrimary, theme?.bannerEnd ?: accentPrimary))
                                    }
                                )
                                .bouncyClick(onClick = onStartClick),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = buttonText,
                                fontFamily = NunitoFontFamily,
                                fontSize = 15.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                letterSpacing = 0.7.sp
                            )
                        }
                    }

                    // Interactive Progress Pill (1/2 <-> 2/2)
                    Box(
                        modifier = Modifier
                            .width(74.dp)
                            .height(50.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(accentPrimary.copy(alpha = 0.25f))
                    ) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = softTintBg,
                            border = BorderStroke(1.2.dp, accentPrimary.copy(alpha = 0.35f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .bouncyClick(onClick = onTogglePartClick)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = progressText,
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 15.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = accentDarkRim,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DumbbellShapeIcon(
    tint: Color = Color.White,
    modifier: Modifier = Modifier.size(24.dp)
) {
    Spacer(
        modifier = modifier.drawWithCache {
            val w = size.width
            val h = size.height
            val barThickness = w * 0.24f
            val radius = CornerRadius(barThickness / 2f, barThickness / 2f)
            val connectorH = h * 0.24f
            val connectorRadius = CornerRadius(connectorH / 2f, connectorH / 2f)
            val leftSize = Size(barThickness, h)
            val rightTopLeft = Offset(w - barThickness, 0f)
            val connTopLeft = Offset(barThickness * 0.7f, (h - connectorH) / 2f)
            val connSize = Size(w - barThickness * 1.4f, connectorH)

            onDrawBehind {
                drawRoundRect(color = tint, topLeft = Offset.Zero, size = leftSize, cornerRadius = radius)
                drawRoundRect(color = tint, topLeft = rightTopLeft, size = leftSize, cornerRadius = radius)
                drawRoundRect(color = tint, topLeft = connTopLeft, size = connSize, cornerRadius = connectorRadius)
            }
        }
    )
}
