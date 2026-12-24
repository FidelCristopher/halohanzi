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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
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
import com.example.chineselearning.ui.components.IslandChapterCanvas
import com.example.chineselearning.ui.components.IslandEraSkyOceanBackdrop
import com.example.chineselearning.ui.components.IslandWorldRegistry
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.components.rememberIslandBackdropRes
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
    onSelectChapterReview: (UnitCourse, String) -> Unit = { unit, nodeId ->
        onSelectLesson(LearningRepository.buildChapterReviewLesson(unit), nodeId)
    },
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

    // Gentle organic serpentine offsets for floating 3D stage coins
    val pathXOffsets = listOf(
        0.dp,        // Stage 1 (Center)
        (-42).dp,    // Stage 2 (Soft Left)
        (-34).dp,    // Stage 3 (Mid Left)
        12.dp,       // Stage 4 (Soft Right)
        42.dp,       // Stage 5 (Right)
        12.dp,       // Stage 6 (Soft Right)
        (-36).dp,    // Stage 7 (Soft Left)
        0.dp,        // Stage 8: Golden Checkpoint Chest (Center)
        0.dp         // Transition: Rest area (Center)
    )

    val completedCount = remember(allUnits, LearningRepository.stageProgress.size) {
        allUnits.sumOf { unit ->
            unit.nodes.count { it.iconType != NodeIconType.REST_AREA && it.isCompleted }
        }
    }
    val xpScore = (completedCount * 80) + 120

    val selectedEra = remember(selectedHskLevel) {
        IslandWorldRegistry.eraForHsk(selectedHskLevel)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Dynamic Era Sky-to-Ocean Backdrop behind the Hybrid Island Map
        IslandEraSkyOceanBackdrop(
            era = selectedEra,
            modifier = Modifier.fillMaxSize()
        )

        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            contentPadding = PaddingValues(bottom = 140.dp),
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
                            shadowElevation = 3.dp,
                            modifier = Modifier.bouncyClick { showHskMenu = true }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(ForestBanner),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_story_level_badge),
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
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
                                5 to Pair("HSK 5: Lanjutan", "80 Bab - 1600 Kosakata"),
                                6 to Pair("HSK 6: Mahir", "90 Bab - 1800 Kosakata")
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
                        shadowElevation = 3.dp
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

            // Filter units for the selected HSK level (HSK 1-6)
            val currentUnits = when (selectedHskLevel) {
                1 -> allUnits.filter { it.unitNumber in 1..16 }
                2 -> allUnits.filter { it.unitNumber in 17..30 }
                3 -> allUnits.filter { it.unitNumber in 31..55 }
                4 -> allUnits.filter { it.unitNumber in 56..105 }
                5 -> allUnits.filter { it.unitNumber in 106..185 }
                else -> allUnits.filter { it.unitNumber in 186..275 }
            }

            // Friendly placeholder if the chosen HSK level has no chapters bundled yet
            if (currentUnits.isEmpty()) {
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
                                text = "Kepulauan HSK $selectedHskLevel sedang disiapkan! Sambil menunggu, jelajahi pulau-pulau di HSK 1 hingga HSK 5 terlebih dahulu.",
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
                // HYBRID ISLAND MAP: Each Chapter = 1 Unique Island World + Native 3D Compose Stage Coins
                currentUnits.forEachIndexed { unitIdx, chapterUnit ->
                    // Rule 19: Filter out duplicate REST_AREA node; keep single CHEST ("Review & Checkpoint Bab")
                    val visibleNodes = chapterUnit.nodes.filter { it.iconType != NodeIconType.REST_AREA }
                    val activeNodeIndex = visibleNodes.indexOfFirst {
                        !it.isCompleted && it.iconType != NodeIconType.CHEST
                    }.let { idx -> if (idx >= 0) idx else 0 }

                    item(key = "island_chapter_${chapterUnit.id}") {
                        val backdropRes = rememberIslandBackdropRes(chapterUnit.unitNumber)
                        val islandTheme = remember(chapterUnit.unitNumber, chapterUnit.bannerTitle, backdropRes) {
                            IslandWorldRegistry.themeForUnit(
                                unitNumber = chapterUnit.unitNumber,
                                fallbackTitle = chapterUnit.bannerTitle,
                                backdropRes = backdropRes
                            )
                        }

                        IslandChapterCanvas(
                            theme = islandTheme,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Subtle Island Divider for Subsequent Chapters
                                if (unitIdx > 0) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 24.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        HorizontalDivider(
                                            modifier = Modifier.weight(1f),
                                            thickness = 1.dp,
                                            color = Color.White.copy(alpha = 0.55f)
                                        )
                                        Text(
                                            text = "Bab ${chapterUnit.unitNumber} · ${islandTheme.islandName}",
                                            fontFamily = NunitoFontFamily,
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = islandTheme.bannerMid.copy(alpha = 0.85f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 12.dp)
                                        )
                                        HorizontalDivider(
                                            modifier = Modifier.weight(1f),
                                            thickness = 1.dp,
                                            color = Color.White.copy(alpha = 0.55f)
                                        )
                                    }
                                }

                                // ERA-THEMED CHAPTER BANNER (Unique Palette per Island Era)
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 6.dp)
                                        .shadow(
                                            elevation = 6.dp,
                                            shape = RoundedCornerShape(20.dp),
                                            spotColor = islandTheme.bannerStart.copy(alpha = 0.35f)
                                        )
                                        .clip(RoundedCornerShape(20.dp))
                                        .border(
                                            width = 1.2.dp,
                                            color = islandTheme.bannerAccent.copy(alpha = 0.45f),
                                            shape = RoundedCornerShape(20.dp)
                                        )
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(
                                                    islandTheme.bannerStart,
                                                    islandTheme.bannerMid,
                                                    islandTheme.bannerEnd
                                                )
                                            )
                                        )
                                        .bouncyClick {
                                            activePopupNodeId = visibleNodes.getOrNull(activeNodeIndex)?.id
                                                ?: visibleNodes.firstOrNull()?.id
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(IntrinsicSize.Min),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .padding(start = 18.dp, end = 12.dp, top = 12.dp, bottom = 12.dp)
                                        ) {
                                            Text(
                                                text = islandTheme.era.eraLabel,
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                letterSpacing = 0.8.sp,
                                                color = islandTheme.bannerAccent,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = "Bab ${chapterUnit.unitNumber} · ${islandTheme.islandName}",
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = "${chapterUnit.bannerTitle} · ${chapterUnit.subtitle}",
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 11.5.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = islandTheme.bannerSubtitleColor,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }

                                        Canvas(
                                            modifier = Modifier
                                                .width(2.dp)
                                                .fillMaxHeight()
                                        ) {
                                            drawLine(
                                                color = Color.White.copy(alpha = 0.72f),
                                                start = Offset(size.width / 2f, 0f),
                                                end = Offset(size.width / 2f, size.height),
                                                strokeWidth = 1.8.dp.toPx(),
                                                pathEffect = PathEffect.dashPathEffect(
                                                    floatArrayOf(6.dp.toPx(), 5.dp.toPx()),
                                                    0f
                                                ),
                                                cap = StrokeCap.Round
                                            )
                                        }

                                        Box(
                                            modifier = Modifier
                                                .width(66.dp)
                                                .fillMaxHeight(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_book),
                                                contentDescription = "Panduan Bab",
                                                tint = Color.White,
                                                modifier = Modifier.size(25.dp)
                                            )
                                        }
                                    }
                                }

                                // NATIVE COMPOSE 3D STAGE COIN NODES OVER THE ISLAND PATH
                                visibleNodes.forEachIndexed { nodeIdx, node ->
                                    val displayNode = if (node.iconType == NodeIconType.CHEST) {
                                        node.copy(title = "Review & Checkpoint Bab ${chapterUnit.unitNumber}")
                                    } else {
                                        node
                                    }
                                    val currXOffset = pathXOffsets.getOrElse(nodeIdx) { 0.dp }
                                    val progressCount = LearningRepository.getStageProgress(node.id)
                                    val isCurrentActiveNode = (unitIdx == 0 && nodeIdx == activeNodeIndex) ||
                                        (unitIdx > 0 && nodeIdx == 0 && !node.isCompleted)
                                    val isUpcomingLockedStyle = !node.isCompleted &&
                                        !isCurrentActiveNode &&
                                        nodeIdx > activeNodeIndex &&
                                        node.iconType != NodeIconType.CHEST

                                    StageNodeRow(
                                        node = displayNode,
                                        currXOffset = currXOffset,
                                        isPopupActive = (activePopupNodeId == node.id),
                                        isCurrentActive = isCurrentActiveNode,
                                        isLockedVisual = isUpcomingLockedStyle,
                                        progressCount = progressCount,
                                        nodePrimaryColor = islandTheme.nodePrimary,
                                        nodeRimColor = islandTheme.nodeRim,
                                        calloutBorderColor = islandTheme.activeCalloutBorder,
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
                                                    val targetLesson = chapterUnit.lessons.find { it.id == node.lessonId }
                                                        ?: chapterUnit.lessons.first()
                                                    onSelectLesson(targetLesson, node.id)
                                                }
                                                NodeIconType.CHEST -> {
                                                    onSelectChapterReview(chapterUnit, node.id)
                                                }
                                                NodeIconType.BOOK -> {
                                                    onSelectStory(chapterUnit.story)
                                                }
                                                NodeIconType.REST_AREA -> Unit
                                            }
                                        }
                                    )
                                }
                            }
                        }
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
                .padding(end = 20.dp, bottom = 128.dp)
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
 * StageNodeRow:
 * Renders clean floating solid 3D coin stage nodes (no connector road line):
 * - Solid green 3D coin (#4B9F1B face + #2C6B0D 6dp base thickness) without plastic gloss or outer white border
 * - Active node highlighted with a soft white halo ring + thin green-tinted outer border + "Mulai" callout pill
 * - Locked upcoming node as a clean solid soft-gray 3D coin (#BDBDBD face + #9E9E9E 5dp base)
 * - Golden 3D treasure chest checkpoint coin
 */
@Composable
fun StageNodeRow(
    node: PathNode,
    currXOffset: Dp,
    isPopupActive: Boolean = false,
    isCurrentActive: Boolean = false,
    isLockedVisual: Boolean = false,
    progressCount: Int = 1,
    rowHeight: Dp = 96.dp,
    nodePrimaryColor: Color = Color(0xFF4B9F1B),
    nodeRimColor: Color = Color(0xFF2C6B0D),
    calloutBorderColor: Color = Color(0xFF6BBF3B),
    onClick: () -> Unit,
    onDismissPopup: () -> Unit = {},
    onTogglePartClick: () -> Unit = {},
    onStartLesson: () -> Unit = {}
) {
    val effectiveHeight = if (isCurrentActive) 120.dp else rowHeight

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(effectiveHeight),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .offset(x = currXOffset)
                .graphicsLayer(),
            contentAlignment = Alignment.Center
        ) {
            val coinFaceColor = if (isLockedVisual) Color(0xFFBDBDBD) else nodePrimaryColor
            val coinRimColor = if (isLockedVisual) Color(0xFF9E9E9E) else nodeRimColor
            val coinRimDepth = if (isLockedVisual) 7.dp else 8.dp

            when (node.iconType) {
                NodeIconType.CAP, NodeIconType.DUMBBELL, NodeIconType.SHUFFLE, NodeIconType.BOOK -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Floating white callout pill ("Mulai") above current active node
                        if (isCurrentActive && !isPopupActive) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(bottom = 4.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.White,
                                    border = BorderStroke(1.2.dp, calloutBorderColor),
                                    shadowElevation = 2.dp
                                ) {
                                    Text(
                                        text = "Mulai",
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = nodePrimaryColor,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                                    )
                                }
                                // Crisp white-filled pointer notch
                                Canvas(modifier = Modifier.size(width = 12.dp, height = 6.dp)) {
                                    val tri = Path().apply {
                                        moveTo(0f, 0f)
                                        lineTo(size.width, 0f)
                                        lineTo(size.width / 2f, size.height)
                                        close()
                                    }
                                    drawPath(path = tri, color = Color.White)
                                    drawLine(
                                        color = calloutBorderColor,
                                        start = Offset(0f, 0f),
                                        end = Offset(size.width / 2f, size.height),
                                        strokeWidth = 1.2.dp.toPx()
                                    )
                                    drawLine(
                                        color = calloutBorderColor,
                                        start = Offset(size.width / 2f, size.height),
                                        end = Offset(size.width, 0f),
                                        strokeWidth = 1.2.dp.toPx()
                                    )
                                }
                            }
                        }

                        // 2.5D Ground-Perspective Tilted Coin + Halo Ring (nempel datar di atas jalan pulau!)
                        // Callout "Mulai" above stays 100% upright (rotationX = 0f) for crisp readability.
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            // Soft elliptical ground contact shadow resting directly on the island road
                            Box(
                                modifier = Modifier
                                    .offset(y = if (isCurrentActive) 12.dp else 10.dp)
                                    .size(
                                        width = if (isCurrentActive) 76.dp else 64.dp,
                                        height = if (isCurrentActive) 24.dp else 20.dp
                                    )
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(
                                                Color(0x420B2418),
                                                Color(0x1A0B2418),
                                                Color.Transparent
                                            )
                                        )
                                    )
                            )

                            Box(
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationX = 26f
                                        cameraDistance = 12f * density
                                    }
                                    .then(
                                        if (isCurrentActive) {
                                            Modifier
                                                .size(84.dp)
                                                .shadow(
                                                    elevation = 4.dp,
                                                    shape = CircleShape,
                                                    spotColor = nodeRimColor.copy(alpha = 0.24f)
                                                )
                                                .clip(CircleShape)
                                                .background(Color.White.copy(alpha = 0.94f))
                                                .border(1.4.dp, calloutBorderColor.copy(alpha = 0.50f), CircleShape)
                                        } else {
                                            Modifier
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                            // Solid Thick 3D Coin Node:
                            // - Completed: Bright Glossy Gold (#FFF08A -> #FFD84D -> #FFB81C + top specular sheen + #C98200 rim)
                            // - Active: Island Theme Color (nodePrimaryColor / nodeRimColor)
                            // - Locked: Soft Gray (#BDBDBD / #9E9E9E)
                            val isCompletedGold = node.isCompleted && !isLockedVisual
                            Box(
                                modifier = Modifier
                                    .size(width = 64.dp, height = 64.dp + coinRimDepth)
                                    .bouncyClick(scaleDown = 0.92f, onClick = onClick),
                                contentAlignment = Alignment.TopCenter
                            ) {
                                // Solid 3D bottom thickness
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .offset(y = coinRimDepth)
                                        .clip(CircleShape)
                                        .background(
                                            if (isCompletedGold) {
                                                Brush.horizontalGradient(
                                                    listOf(Color(0xFFB87200), Color(0xFFD99200), Color(0xFFB87200))
                                                )
                                            } else {
                                                Brush.verticalGradient(listOf(coinRimColor, coinRimColor))
                                            }
                                        )
                                )

                                // Top circular coin face
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isCompletedGold) {
                                                Brush.linearGradient(
                                                    listOf(Color(0xFFFFF08A), Color(0xFFFFD84D), Color(0xFFFFB81C))
                                                )
                                            } else {
                                                Brush.verticalGradient(listOf(coinFaceColor, coinFaceColor))
                                            }
                                        )
                                        .then(
                                            if (isCompletedGold) {
                                                Modifier.border(
                                                    width = 1.5.dp,
                                                    color = Color.White.copy(alpha = 0.55f),
                                                    shape = CircleShape
                                                )
                                            } else {
                                                Modifier
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    // Crisp white specular gloss arc on Completed Bright Glossy Gold coins
                                    if (isCompletedGold) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopCenter)
                                                .padding(top = 4.dp)
                                                .size(width = 44.dp, height = 18.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    Brush.verticalGradient(
                                                        listOf(
                                                            Color.White.copy(alpha = 0.65f),
                                                            Color.White.copy(alpha = 0.05f)
                                                        )
                                                    )
                                                )
                                        )
                                    }

                                    val iconTint = if (isLockedVisual) Color(0xFF8C8C8C) else Color.White
                                    when {
                                        isLockedVisual -> {
                                            Icon(
                                                imageVector = Icons.Default.Lock,
                                                contentDescription = "Tahap Berikutnya",
                                                tint = iconTint,
                                                modifier = Modifier.size(26.dp)
                                            )
                                        }
                                        node.isCompleted -> {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selesai",
                                                tint = Color.White,
                                                modifier = Modifier.size(30.dp)
                                            )
                                        }
                                        node.iconType == NodeIconType.CAP -> {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_cap),
                                                contentDescription = "Belajar",
                                                tint = iconTint,
                                                modifier = Modifier.size(30.dp)
                                            )
                                        }
                                        node.iconType == NodeIconType.DUMBBELL -> {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_dumbbell),
                                                contentDescription = "Latihan",
                                                tint = iconTint,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                        node.iconType == NodeIconType.SHUFFLE -> {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_shuffle),
                                                contentDescription = "Review",
                                                tint = iconTint,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                        node.iconType == NodeIconType.BOOK -> {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_book),
                                                contentDescription = "Kuis",
                                                tint = iconTint,
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            }
                        }
                    }
                }

                NodeIconType.CHEST -> {
                    // 2.5D Ground-Perspective Tilted Golden Checkpoint Coin
                    Box(contentAlignment = Alignment.Center) {
                        // Soft elliptical ground contact shadow
                        Box(
                            modifier = Modifier
                                .offset(y = 11.dp)
                                .size(width = 68.dp, height = 22.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(
                                            Color(0x453B2400),
                                            Color(0x1C3B2400),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )

                        Box(
                            modifier = Modifier
                                .graphicsLayer {
                                    rotationX = 26f
                                    cameraDistance = 12f * density
                                }
                                .size(width = 66.dp, height = 74.dp)
                                .bouncyClick(scaleDown = 0.92f, onClick = onClick),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(66.dp)
                                    .offset(y = 8.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(Color(0xFFB87200), Color(0xFFD99200), Color(0xFFB87200))
                                        )
                                    )
                            )
                            Box(
                                modifier = Modifier
                                    .size(66.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(
                                            listOf(Color(0xFFFFF08A), Color(0xFFFFD84D), Color(0xFFFFB81C))
                                        )
                                    )
                                    .border(1.5.dp, Color.White.copy(alpha = 0.55f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .padding(top = 4.dp)
                                        .size(width = 46.dp, height = 18.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(
                                                    Color.White.copy(alpha = 0.65f),
                                                    Color.White.copy(alpha = 0.05f)
                                                )
                                            )
                                        )
                                )
                                Icon(
                                    painter = painterResource(R.drawable.ic_handshake),
                                    contentDescription = "Checkpoint",
                                    tint = Color.White,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }
                    }
                }

                NodeIconType.REST_AREA -> {
                    // Clean Botanical Rest Coin
                    Box(
                        modifier = Modifier
                            .size(width = 62.dp, height = 67.dp)
                            .bouncyClick(scaleDown = 0.90f, onClick = onClick),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .offset(y = 5.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFCDE2BF))
                        )
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(LeafSoftBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_gas_station),
                                contentDescription = "Rest Area",
                                tint = ForestBanner,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }
        }

        // FLOATING STAGE POPUP OVERLAY
        if (isPopupActive) {
            val density = LocalDensity.current
            val offsetY = remember(density) { with(density) { 68.dp.roundToPx() } }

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
