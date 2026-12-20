package com.example.chineselearning.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import com.example.chineselearning.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.chineselearning.data.model.*
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.components.GoldenStagePopup
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.*

// Helper function to calculate a rich 3D bottom bevel rim color
fun getNodeRimColor(color: Color): Color {
    return Color(
        red = (color.red * 0.72f).coerceIn(0f, 1f),
        green = (color.green * 0.72f).coerceIn(0f, 1f),
        blue = (color.blue * 0.72f).coerceIn(0f, 1f),
        alpha = color.alpha
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    lazyListState: LazyListState = rememberLazyListState(),
    selectedHskLevel: Int = 1,
    onHskLevelChange: (Int) -> Unit = {},
    onSelectLesson: (Lesson, String) -> Unit,
    onSelectStory: (Story) -> Unit
) {
    val allUnits = LearningRepository.units
    var showHskMenu by remember { mutableStateOf(false) }
    var activePopupNodeId by remember { mutableStateOf<String?>(null) }

    val showScrollToTop by remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex > 2
        }
    }
    val coroutineScope = rememberCoroutineScope()

    // Winding path horizontal offsets (serpentine botanical trail)
    val pathXOffsets = listOf(
        0.dp,        // Stage 1 (Center)
        72.dp,       // Stage 2 (Right)
        0.dp,        // Stage 3 (Center)
        (-72).dp,    // Stage 4 (Left)
        0.dp,        // Stage 5 (Center)
        72.dp,       // Stage 6 (Right)
        0.dp,        // Stage 7 (Center)
        0.dp,        // Stage 8: Golden Checkpoint Chest (Center)
        0.dp         // Transition: Rest area (Center)
    )

    // Dynamic streak & score summary derived from repository progress
    val completedCount = remember(allUnits, LearningRepository.stageProgress.size) {
        allUnits.sumOf { unit -> unit.nodes.count { it.isCompleted } }
    }
    val xpScore = (completedCount * 80) + 120

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BotanicalCanvas)
    ) {
        // Fresh Botanical Lime-Mint Top Ambient Sky & Subtle Cloud Silhouettes
        BotanicalSkyBackdrop(
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
                .align(Alignment.TopCenter)
        )

        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            contentPadding = PaddingValues(bottom = 114.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // FLOATING WHITE PILL TOP BAR (HSK Selector + Streak & Score Pills)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left: Floating White Pill HSK Level Selector
                    Box {
                        val arrowRotation by animateFloatAsState(
                            targetValue = if (showHskMenu) 180f else 0f,
                            label = "hskArrow"
                        )

                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = BotanicalSurface,
                            border = BorderStroke(1.dp, BotanicalBorder),
                            shadowElevation = 4.dp,
                            modifier = Modifier.bouncyClick { showHskMenu = true }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(ForestBanner),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_story_level_badge),
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(13.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "HSK $selectedHskLevel",
                                    fontFamily = AppFontFamily,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ForestBanner
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Pilih Level HSK",
                                    modifier = Modifier
                                        .size(18.dp)
                                        .rotate(arrowRotation),
                                    tint = ForestBanner
                                )
                            }
                        }

                        // Elevated Botanical Dropdown Menu
                        DropdownMenu(
                            expanded = showHskMenu,
                            onDismissRequest = { showHskMenu = false },
                            shape = RoundedCornerShape(20.dp),
                            containerColor = BotanicalSurface,
                            border = BorderStroke(1.dp, BotanicalBorder),
                            shadowElevation = 8.dp
                        ) {
                            Text(
                                text = "PILIH TINGKAT KEMAMPUAN",
                                fontFamily = AppFontFamily,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = SlateGray,
                                letterSpacing = 0.8.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )

                            HorizontalDivider(color = BotanicalBorder, thickness = 1.dp)

                            listOf(
                                1 to Pair("HSK 1: Pemula", "16 Bab - 300 Kosakata"),
                                2 to Pair("HSK 2: Dasar", "14 Bab - 200 Kosakata"),
                                3 to Pair("HSK 3: Menengah", "25 Bab - 500 Kosakata"),
                                4 to Pair("HSK 4: Menengah Atas", "50 Bab - 1000 Kosakata"),
                                5 to Pair("HSK 5: Lanjutan", "2500 Kosakata"),
                                6 to Pair("HSK 6: Mahir", "5000+ Kosakata")
                            ).forEach { (level, info) ->
                                val isSelected = level == selectedHskLevel
                                DropdownMenuItem(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 6.dp, vertical = 2.dp),
                                    text = {
                                        Surface(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(14.dp),
                                            color = if (isSelected) LeafSoftBg else Color.Transparent
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                if (isSelected) {
                                                    Icon(
                                                        painter = painterResource(R.drawable.ic_story_quiz_check),
                                                        contentDescription = null,
                                                        tint = LeafGreen,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                } else {
                                                    Spacer(modifier = Modifier.width(24.dp))
                                                }
                                                Column {
                                                    Text(
                                                        text = info.first,
                                                        fontFamily = AppFontFamily,
                                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                                        fontSize = 13.sp,
                                                        color = if (isSelected) ForestBanner else DeepNavy
                                                    )
                                                    Text(
                                                        text = info.second,
                                                        fontFamily = AppFontFamily,
                                                        fontSize = 11.sp,
                                                        color = SlateGray
                                                    )
                                                }
                                            }
                                        }
                                    },
                                    onClick = {
                                        if (level != selectedHskLevel) {
                                            onHskLevelChange(level)
                                            activePopupNodeId = null
                                            coroutineScope.launch {
                                                lazyListState.scrollToItem(0)
                                            }
                                        }
                                        showHskMenu = false
                                    }
                                )
                            }
                        }
                    }

                    // Right: Floating White Pill for Streak & XP Score
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = BotanicalSurface,
                        border = BorderStroke(1.dp, BotanicalBorder),
                        shadowElevation = 4.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.LocalFireDepartment,
                                    contentDescription = "Streak",
                                    tint = Color(0xFFFF6D00),
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "7",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepNavy
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(14.dp)
                                    .background(BotanicalBorder)
                            )

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Skor",
                                    tint = GoldChest,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "$xpScore",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepNavy
                                )
                            }
                        }
                    }
                }
            }

            // IF USER CHOOSES HSK 5 - 6: Friendly placeholder banner
            if (selectedHskLevel > 4) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 24.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = BotanicalSurface,
                        border = BorderStroke(1.dp, BotanicalBorder),
                        shadowElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_rocket),
                                contentDescription = "Segera Hadir",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = "Materi HSK $selectedHskLevel Segera Hadir!",
                                fontFamily = NunitoFontFamily,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = ForestBanner
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Saat ini kita berfokus menuntaskan seluruh 2000 kosakata dan 105 bab lengkap di HSK 1, HSK 2, HSK 3, dan HSK 4 terlebih dahulu.",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                color = SlateGray,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Box(
                                modifier = Modifier
                                    .shadow(elevation = 4.dp, shape = RoundedCornerShape(22.dp))
                                    .clip(RoundedCornerShape(22.dp))
                                    .background(LeafGreenRim)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(22.dp),
                                    color = LeafGreen,
                                    modifier = Modifier
                                        .padding(bottom = 4.dp)
                                        .bouncyClick {
                                            onHskLevelChange(1)
                                            activePopupNodeId = null
                                            coroutineScope.launch {
                                                lazyListState.scrollToItem(0)
                                            }
                                        }
                                ) {
                                    Text(
                                        text = "Kembali ke HSK 1",
                                        fontFamily = NunitoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // RENDER CHAPTERS IN ONE CONTINUOUS BOTANICAL PATH
                val currentUnits = when (selectedHskLevel) {
                    1 -> allUnits.filter { it.unitNumber in 1..16 }
                    2 -> allUnits.filter { it.unitNumber in 17..30 }
                    3 -> allUnits.filter { it.unitNumber in 31..55 }
                    else -> allUnits.filter { it.unitNumber in 56..105 }
                }

                currentUnits.forEachIndexed { unitIdx, chapterUnit ->
                    // Determine the first uncompleted learning node in this chapter for the "Mulai" callout
                    val activeNodeIndex = chapterUnit.nodes.indexOfFirst {
                        !it.isCompleted && it.iconType != NodeIconType.CHEST && it.iconType != NodeIconType.REST_AREA
                    }.let { idx -> if (idx >= 0) idx else 0 }

                    // CHAPTER HEADER: Deep Forest Green Banner with Dashed Vertical Divider & Guidebook Icon
                    item(key = "chapter_header_${chapterUnit.id}") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            // Greeting Mascot on first chapter of selected HSK level
                            if (unitIdx == 0) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 8.dp, start = 4.dp),
                                    verticalAlignment = Alignment.Bottom
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_avatar_teacher),
                                        contentDescription = "Pengajar",
                                        tint = Color.Unspecified,
                                        modifier = Modifier.size(52.dp)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .padding(bottom = 8.dp, start = 8.dp)
                                            .shadow(elevation = 4.dp, shape = RoundedCornerShape(16.dp))
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(LeafGreenRim)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .padding(bottom = 3.dp)
                                                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 13.dp, bottomEnd = 13.dp))
                                                .background(
                                                    Brush.verticalGradient(
                                                        listOf(LeafGreenBright, LeafGreen)
                                                    )
                                                )
                                                .padding(horizontal = 14.dp, vertical = 6.dp)
                                        ) {
                                            Text(
                                                text = if (selectedHskLevel == 1) "你好！" else "加油！",
                                                fontFamily = KaiTiFontFamily,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp
                                            )
                                        }
                                    }
                                }
                            }

                            // Deep Forest Green Chapter Banner (#1A3B12 -> #244F19)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(
                                        elevation = 8.dp,
                                        shape = RoundedCornerShape(22.dp),
                                        spotColor = Color(0x281A3B12)
                                    )
                                    .clip(RoundedCornerShape(22.dp))
                                    .background(ForestRim)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 4.dp)
                                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp, bottomStart = 18.dp, bottomEnd = 18.dp))
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(ForestDeep, ForestBanner, ForestRich)
                                            )
                                        )
                                        .bouncyClick {
                                            activePopupNodeId = chapterUnit.nodes.getOrNull(activeNodeIndex)?.id
                                                ?: chapterUnit.nodes.firstOrNull()?.id
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(IntrinsicSize.Min)
                                            .padding(horizontal = 18.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Left: Chapter Title & Sage Subtitle
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .padding(end = 12.dp)
                                        ) {
                                            Text(
                                                text = "Bab ${chapterUnit.unitNumber} · ${chapterUnit.bannerTitle}",
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 16.5.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = Color.White,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(3.dp))
                                            Text(
                                                text = chapterUnit.subtitle,
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = ForestSageSubtitle,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }

                                        // Dashed Vertical Divider
                                        Canvas(
                                            modifier = Modifier
                                                .width(2.dp)
                                                .fillMaxHeight()
                                                .padding(vertical = 2.dp)
                                        ) {
                                            drawLine(
                                                color = ForestDividerDash,
                                                start = Offset(size.width / 2f, 0f),
                                                end = Offset(size.width / 2f, size.height),
                                                strokeWidth = 2.dp.toPx(),
                                                pathEffect = PathEffect.dashPathEffect(
                                                    floatArrayOf(8.dp.toPx(), 6.dp.toPx()),
                                                    0f
                                                ),
                                                cap = StrokeCap.Round
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(14.dp))

                                        // Right: Clean White Guidebook Icon Badge
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = Color.White.copy(alpha = 0.14f),
                                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                                            modifier = Modifier.size(44.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    painter = painterResource(R.drawable.ic_book),
                                                    contentDescription = "Panduan Bab",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // CHAPTER NODES (Botanical Winding Path - 7-9 Stages per Chapter)
                    itemsIndexed(
                        items = chapterUnit.nodes,
                        key = { _, node -> "${chapterUnit.id}_${node.id}" }
                    ) { nodeIdx, node ->
                        val currXOffset = pathXOffsets.getOrElse(nodeIdx) { 0.dp }
                        val nextXOffset = if (nodeIdx < chapterUnit.nodes.lastIndex) {
                            pathXOffsets.getOrElse(nodeIdx + 1) { 0.dp }
                        } else {
                            0.dp
                        }
                        val progressCount = LearningRepository.getStageProgress(node.id)
                        val isCurrentActiveNode = (unitIdx == 0 && nodeIdx == activeNodeIndex) ||
                            (unitIdx > 0 && nodeIdx == 0 && !node.isCompleted)
                        val isUpcomingLockedStyle = !node.isCompleted &&
                            !isCurrentActiveNode &&
                            nodeIdx > activeNodeIndex &&
                            node.iconType != NodeIconType.CHEST &&
                            node.iconType != NodeIconType.REST_AREA

                        StageNodeRow(
                            node = node,
                            currXOffset = currXOffset,
                            nextXOffset = nextXOffset,
                            lineColor = if (isUpcomingLockedStyle) Color(0xFFDDE5DA) else LeafConnectorPath,
                            hasNextNode = (nodeIdx < chapterUnit.nodes.lastIndex || unitIdx < currentUnits.lastIndex),
                            isPopupActive = (activePopupNodeId == node.id),
                            isCurrentActive = isCurrentActiveNode,
                            isLockedVisual = isUpcomingLockedStyle,
                            progressCount = progressCount,
                            onClick = {
                                activePopupNodeId = if (activePopupNodeId == node.id) null else node.id
                            },
                            onDismissPopup = {
                                activePopupNodeId = null
                            },
                            onTogglePartClick = {
                                val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                                LearningRepository.toggleStageProgress(node.id, maxParts)
                            },
                            onStartLesson = {
                                activePopupNodeId = null
                                when (node.iconType) {
                                    NodeIconType.CAP, NodeIconType.DUMBBELL, NodeIconType.SHUFFLE -> {
                                        val targetLesson = chapterUnit.lessons.find { it.id == node.lessonId } ?: chapterUnit.lessons.first()
                                        onSelectLesson(targetLesson, node.id)
                                    }
                                    NodeIconType.BOOK, NodeIconType.CHEST, NodeIconType.REST_AREA -> {
                                        onSelectStory(chapterUnit.story)
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }

        // Floating scroll-to-top FAB in Deep Forest Green
        AnimatedVisibility(
            visible = showScrollToTop,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = 132.dp)
        ) {
            FloatingActionButton(
                onClick = {
                    coroutineScope.launch {
                        lazyListState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier.size(46.dp),
                shape = CircleShape,
                containerColor = ForestBanner,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp,
                    pressedElevation = 8.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Scroll ke Atas",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

/**
 * BotanicalSkyBackdrop:
 * Renders the fresh lime-mint top ambient glow fading cleanly into BotanicalCanvas,
 * layered with delicate translucent white cloud silhouettes.
 */
@Composable
private fun BotanicalSkyBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        // Soft vertical lime-mint sky gradient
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
        // Left mid cloud
        drawCircle(color = cloudColor, radius = 26.dp.toPx(), center = Offset(size.width * 0.14f, size.height * 0.48f))
        drawCircle(color = cloudColor, radius = 34.dp.toPx(), center = Offset(size.width * 0.22f, size.height * 0.46f))
        drawCircle(color = cloudColor, radius = 22.dp.toPx(), center = Offset(size.width * 0.30f, size.height * 0.49f))

        // Right lower cloud
        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 28.dp.toPx(), center = Offset(size.width * 0.72f, size.height * 0.64f))
        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 38.dp.toPx(), center = Offset(size.width * 0.82f, size.height * 0.62f))
        drawCircle(color = cloudColor.copy(alpha = 0.48f), radius = 24.dp.toPx(), center = Offset(size.width * 0.91f, size.height * 0.65f))
    }
}

/**
 * StageNodeRow:
 * Draws a smooth winding botanical trail with depth shadow and 3D pushable stage nodes
 * (Leaf Green active/completed nodes, white-and-green "Mulai" callout pill, Golden Chest,
 * and soft stone-gray upcoming nodes).
 */
@Composable
fun StageNodeRow(
    node: PathNode,
    currXOffset: Dp,
    nextXOffset: Dp,
    lineColor: Color,
    hasNextNode: Boolean,
    isPopupActive: Boolean = false,
    isCurrentActive: Boolean = false,
    isLockedVisual: Boolean = false,
    progressCount: Int = 1,
    rowHeight: Dp = 110.dp,
    onClick: () -> Unit,
    onDismissPopup: () -> Unit = {},
    onTogglePartClick: () -> Unit = {},
    onStartLesson: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(rowHeight),
        contentAlignment = Alignment.Center
    ) {
        // 1. DUAL-LAYER BEZIER ROAD (Soft shadow + smooth botanical trail)
        if (hasNextNode) {
            val roadPath = remember(currXOffset, nextXOffset, rowHeight) { Path() }

            Spacer(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer()
                    .drawBehind {
                        val centerX = size.width / 2f
                        val yCenter = size.height / 2f
                        val xCurr = centerX + currXOffset.toPx()
                        val xNext = centerX + nextXOffset.toPx()
                        val yNext = yCenter + size.height

                        roadPath.reset()
                        roadPath.moveTo(xCurr, yCenter)
                        roadPath.cubicTo(
                            xCurr, yCenter + (yNext - yCenter) * 0.5f,
                            xNext, yCenter + (yNext - yCenter) * 0.5f,
                            xNext, yNext
                        )

                        drawPath(
                            path = roadPath,
                            color = Color(0x141B3E13),
                            style = Stroke(
                                width = 14.dp.toPx(),
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )

                        drawPath(
                            path = roadPath,
                            color = lineColor,
                            style = Stroke(
                                width = 10.dp.toPx(),
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
            )
        }

        // 2. THE 3D PUSHABLE BUTTON NODE CIRCLE
        Box(
            modifier = Modifier
                .offset(x = currXOffset)
                .graphicsLayer(),
            contentAlignment = Alignment.Center
        ) {
            val faceTopColor = if (isLockedVisual) Color(0xFFC5CDC5) else LeafGreenBright
            val faceBottomColor = if (isLockedVisual) LockedNodeGray else LeafGreenNode
            val rimColor = if (isLockedVisual) LockedNodeRim else LeafGreenNodeRim

            when (node.iconType) {
                NodeIconType.CAP, NodeIconType.DUMBBELL, NodeIconType.SHUFFLE, NodeIconType.BOOK -> {
                    Box(contentAlignment = Alignment.TopCenter) {
                        // Modern 3D Pushable Circular Node
                        Box(
                            modifier = Modifier
                                .size(width = 78.dp, height = 82.dp)
                                .clip(RoundedCornerShape(40.dp))
                                .bouncyClick(scaleDown = 0.90f, onClick = onClick),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            // 3D Bottom Base Rim
                            Box(
                                modifier = Modifier
                                    .size(74.dp)
                                    .offset(y = 5.dp)
                                    .clip(CircleShape)
                                    .background(rimColor)
                            )

                            // Top Elevated Circular Face with crisp white border and glossy highlight
                            Box(
                                modifier = Modifier
                                    .size(74.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(faceTopColor, faceBottomColor)
                                        )
                                    )
                                    .border(3.5.dp, Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                // Gloss specular highlight at top rim
                                Box(
                                    modifier = Modifier
                                        .size(width = 42.dp, height = 18.dp)
                                        .align(Alignment.TopCenter)
                                        .offset(y = 5.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = if (isLockedVisual) 0.25f else 0.34f))
                                )

                                // Vector Icon inside Node
                                val iconTint = if (isLockedVisual) Color(0xFF7D867D) else Color.White
                                when {
                                    isLockedVisual -> {
                                        Icon(
                                            imageVector = Icons.Default.Lock,
                                            contentDescription = "Tahap Berikutnya",
                                            tint = iconTint,
                                            modifier = Modifier.size(30.dp)
                                        )
                                    }
                                    node.isCompleted -> {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selesai",
                                            tint = Color.White,
                                            modifier = Modifier.size(34.dp)
                                        )
                                    }
                                    node.iconType == NodeIconType.CAP -> {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_cap),
                                            contentDescription = "Belajar",
                                            tint = iconTint,
                                            modifier = Modifier.size(34.dp)
                                        )
                                    }
                                    node.iconType == NodeIconType.DUMBBELL -> {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_dumbbell),
                                            contentDescription = "Latihan",
                                            tint = iconTint,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                    node.iconType == NodeIconType.SHUFFLE -> {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_shuffle),
                                            contentDescription = "Review",
                                            tint = iconTint,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                    node.iconType == NodeIconType.BOOK -> {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_book),
                                            contentDescription = "Kuis",
                                            tint = iconTint,
                                            modifier = Modifier.size(34.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Floating white callout pill with green border ("Mulai") above current active node
                        if (isCurrentActive && !isPopupActive) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.offset(y = (-34).dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = BotanicalSurface,
                                    border = BorderStroke(1.5.dp, LeafGreen),
                                    shadowElevation = 4.dp
                                ) {
                                    Text(
                                        text = "Mulai",
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = LeafGreen,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                                Canvas(modifier = Modifier.size(width = 10.dp, height = 6.dp)) {
                                    val tri = Path().apply {
                                        moveTo(0f, 0f)
                                        lineTo(size.width, 0f)
                                        lineTo(size.width / 2f, size.height)
                                        close()
                                    }
                                    drawPath(path = tri, color = LeafGreen)
                                }
                            }
                        }
                    }
                }

                NodeIconType.CHEST -> {
                    Box(
                        modifier = Modifier
                            .size(width = 78.dp, height = 82.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .bouncyClick(scaleDown = 0.90f, onClick = onClick),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        // 3D Bottom Base Rim
                        Box(
                            modifier = Modifier
                                .size(74.dp)
                                .offset(y = 5.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(GoldChestRim)
                        )

                        // Top Elevated Golden Chest Face
                        Box(
                            modifier = Modifier
                                .size(74.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFFFFCA28), GoldChest)
                                    )
                                )
                                .border(3.5.dp, Color.White, RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(width = 40.dp, height = 14.dp)
                                    .align(Alignment.TopCenter)
                                    .offset(y = 5.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White.copy(alpha = 0.35f))
                            )
                            Icon(
                                painter = painterResource(R.drawable.ic_handshake),
                                contentDescription = "Checkpoint",
                                tint = Color.White,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }
                }

                NodeIconType.REST_AREA -> {
                    Surface(
                        shape = CircleShape,
                        color = LeafSoftBg,
                        border = BorderStroke(3.dp, LeafGreen),
                        shadowElevation = 5.dp,
                        modifier = Modifier
                            .size(72.dp)
                            .bouncyClick(scaleDown = 0.88f, onClick = onClick)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(R.drawable.ic_gas_station),
                                contentDescription = "Rest Area",
                                tint = ForestBanner,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                    }
                }
            }
        }

        // 3. FLOATING STAGE POPUP OVERLAY
        if (isPopupActive) {
            val density = LocalDensity.current
            val offsetY = remember(density) { with(density) { 74.dp.roundToPx() } }

            Popup(
                alignment = Alignment.TopCenter,
                offset = IntOffset(0, offsetY),
                onDismissRequest = onDismissPopup,
                properties = PopupProperties(
                    focusable = true,
                    dismissOnBackPress = true,
                    dismissOnClickOutside = true
                )
            ) {
                GoldenStagePopup(
                    node = node,
                    xOffset = currXOffset,
                    progressCount = progressCount,
                    onStartClick = onStartLesson,
                    onTogglePartClick = onTogglePartClick
                )
            }
        }
    }
}
