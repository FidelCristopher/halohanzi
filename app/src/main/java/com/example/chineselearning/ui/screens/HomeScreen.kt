package com.example.chineselearning.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.chineselearning.R
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.components.*
import com.example.chineselearning.ui.theme.*
import kotlinx.coroutines.launch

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
    val coroutineScope = rememberCoroutineScope()

    val currentUnits = remember(allUnits, selectedHskLevel) {
        when (selectedHskLevel) {
            1 -> allUnits.filter { it.unitNumber in 1..16 }
            2 -> allUnits.filter { it.unitNumber in 17..30 }
            3 -> allUnits.filter { it.unitNumber in 31..55 }
            4 -> allUnits.filter { it.unitNumber in 56..105 }
            5 -> allUnits.filter { it.unitNumber in 106..185 }
            else -> allUnits.filter { it.unitNumber in 186..275 }
        }
    }

    val completedCount = remember(allUnits, LearningRepository.stageProgress.size) {
        allUnits.sumOf { unit ->
            unit.nodes.count { it.iconType != NodeIconType.REST_AREA && it.isCompleted }
        }
    }
    val xpScore = (completedCount * 80) + 120

    val firstUnit = currentUnits.firstOrNull()
    val firstUnitVisibleNodes = remember(firstUnit) {
        firstUnit?.nodes?.filter { it.iconType != NodeIconType.REST_AREA }.orEmpty()
    }
    val firstUnitCompleted = firstUnitVisibleNodes.count {
        val progress = LearningRepository.stageProgress[it.id] ?: if (it.isCompleted) 2 else 0
        val maxParts = if (it.iconType == NodeIconType.DUMBBELL) 3 else 2
        progress >= maxParts || it.isCompleted
    }

    val activeChapterIdx by remember(currentUnits) {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex.coerceIn(0, (currentUnits.size - 1).coerceAtLeast(0))
        }
    }
    val activeStickyUnit = currentUnits.getOrNull(activeChapterIdx)

    val showScrollToTop by remember {
        derivedStateOf { lazyListState.firstVisibleItemIndex > 2 }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LavenderCanvas)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // 1. Constant Sticky Top Bar + Animated Compact Chapter Header (closes & reopens smoothly on chapter change!)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LavenderCanvas)
                    .padding(bottom = 4.dp)
            ) {
                CleanCompactTopBar(
                    selectedHskLevel = selectedHskLevel,
                    xpScore = xpScore,
                    onHskClick = { showHskMenu = true },
                    hskDropdownContent = {
                        DropdownMenu(
                            expanded = showHskMenu,
                            onDismissRequest = { showHskMenu = false },
                            shape = RoundedCornerShape(20.dp),
                            containerColor = Color.White,
                            border = BorderStroke(1.dp, PathRibbonLavender),
                            shadowElevation = 8.dp
                        ) {
                            Text(
                                text = "PILIH TINGKAT KEMAMPUAN",
                                fontFamily = AppFontFamily,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MutedSlate,
                                letterSpacing = 0.8.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                            HorizontalDivider(color = PathRibbonLavender, thickness = 1.dp)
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
                                            color = if (isSelected) Color(0xFFFFF4E6) else Color.Transparent
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column {
                                                    Text(
                                                        text = info.first,
                                                        fontFamily = AppFontFamily,
                                                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                                        fontSize = 14.sp,
                                                        color = if (isSelected) Color(0xFFFF7A1A) else InkDark
                                                    )
                                                    Text(
                                                        text = info.second,
                                                        fontFamily = AppFontFamily,
                                                        fontWeight = FontWeight.SemiBold,
                                                        fontSize = 12.sp,
                                                        color = MutedSlate
                                                    )
                                                }
                                            }
                                        }
                                    },
                                    onClick = {
                                        if (level != selectedHskLevel) {
                                            onHskLevelChange(level)
                                            activePopupNodeId = null
                                            coroutineScope.launch { lazyListState.scrollToItem(0) }
                                        }
                                        showHskMenu = false
                                    }
                                )
                            }
                        }
                    }
                )

                if (activeStickyUnit != null) {
                    val uNodes = remember(activeStickyUnit.unitNumber) {
                        activeStickyUnit.nodes.filter { it.iconType != NodeIconType.REST_AREA }
                    }
                    val uCompleted = uNodes.count { node ->
                        val maxP = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                        val p = LearningRepository.stageProgress[node.id] ?: if (node.isCompleted) maxP else 0
                        p >= maxP
                    }
                    val isStickyUnlocked = (selectedHskLevel == 1 && activeStickyUnit.unitNumber == 1) ||
                        uNodes.any { it.isCompleted || (LearningRepository.stageProgress[it.id] ?: 0) > 0 }
                    CleanStickyChapterHeader(
                        unitNumber = activeStickyUnit.unitNumber,
                        hskLevel = selectedHskLevel,
                        title = activeStickyUnit.bannerTitle,
                        completedCount = uCompleted,
                        totalCount = uNodes.size.coerceAtLeast(1),
                        isUnlocked = isStickyUnlocked
                    )
                }
            }

            // 2. Scrollable Clean Winding Path Sections for every chapter (index 0 = Bab 1, so firstVisibleItemIndex tracks active chapter 100% accurately!)
            LazyColumn(
                state = lazyListState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 136.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            itemsIndexed(
                items = currentUnits,
                key = { _, unit -> "clean_chapter_${unit.unitNumber}" },
                contentType = { _, _ -> "clean_chapter" }
            ) { chapterIdx, chapterUnit ->
                val visibleNodes = remember(chapterUnit.unitNumber) {
                    chapterUnit.nodes.filter { it.iconType != NodeIconType.REST_AREA }
                }
                val islandTheme = remember(chapterUnit.unitNumber) {
                    IslandWorldRegistry.themeForUnit(chapterUnit.unitNumber)
                }
                val activeNodeIndex = remember(chapterUnit.unitNumber, LearningRepository.stageProgress.size) {
                    val firstIncomplete = visibleNodes.indexOfFirst { node ->
                        val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                        val p = LearningRepository.stageProgress[node.id] ?: if (node.isCompleted) maxParts else 0
                        p < maxParts
                    }
                    if (firstIncomplete == -1) 0 else firstIncomplete
                }
                val chapterCompleted = visibleNodes.count { node ->
                    val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                    val p = LearningRepository.stageProgress[node.id] ?: if (node.isCompleted) maxParts else 0
                    p >= maxParts
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(if (chapterIdx == 0) 6.dp else 16.dp))

                    val totalHeight = CLEAN_NODE_ROW_HEIGHT * visibleNodes.size.coerceAtLeast(1)
                    val density = LocalDensity.current

                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(totalHeight)
                    ) {
                        val containerWidth = maxWidth

                        // Wide organic Soft Peach winding path (72.dp) with white dashed centerline (4.dp)
                        CleanWindingPathCanvas(
                            nodeCount = visibleNodes.size,
                            modifier = Modifier
                                .fillMaxSize()
                                .zIndex(0f)
                        )

                        // Large 132.dp RedPandaFaceMascot alternating RIGHT (odd chapters) & LEFT (even chapters) in guaranteed open curve space!
                        val isMascotOnRight = chapterUnit.unitNumber % 2 == 1
                        val mascotPose = chapterUnit.unitNumber % 6
                        val mascotBubbleText = when (mascotPose) {
                            0 -> "Nǐ hǎo!"
                            1 -> "Jiā yóu!"
                            2 -> "Hmm...?"
                            3 -> "Hěn bàng!"
                            4 -> "Tài hǎo le!"
                            else -> "Xué xí ba!"
                        }
                        val mascotX = if (isMascotOnRight) {
                            (containerWidth - 208.dp).coerceAtLeast(10.dp)
                        } else {
                            10.dp
                        }
                        val mascotY = if (isMascotOnRight && visibleNodes.size >= 2) {
                            // Row 1 has node on the left (0.28f), so the right side is 100% open!
                            CLEAN_NODE_ROW_HEIGHT - 2.dp
                        } else if (!isMascotOnRight && activeNodeIndex == 0 && visibleNodes.size >= 3) {
                            // Row 2 has node on the right (0.72f), so the left side is 100% open!
                            CLEAN_NODE_ROW_HEIGHT * 2 - 2.dp
                        } else {
                            // Row 0 has node on the right (0.74f), so the left side is 100% open!
                            2.dp
                        }
                        Row(
                            modifier = Modifier
                                .offset(x = mascotX, y = mascotY)
                                .zIndex(1f),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            if (isMascotOnRight) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White,
                                    shadowElevation = 3.dp,
                                    border = BorderStroke(1.dp, PathRibbonLavender),
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .rotate(-2f)
                                ) {
                                    Text(
                                        text = mascotBubbleText,
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = InkDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                                RedPandaFaceMascot(
                                    size = 132.dp,
                                    poseIndex = mascotPose,
                                    faceLeft = true
                                )
                            } else {
                                RedPandaFaceMascot(
                                    size = 132.dp,
                                    poseIndex = mascotPose,
                                    faceLeft = false
                                )
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White,
                                    shadowElevation = 3.dp,
                                    border = BorderStroke(1.dp, PathRibbonLavender),
                                    modifier = Modifier
                                        .padding(top = 8.dp)
                                        .rotate(-2f)
                                ) {
                                    Text(
                                        text = mascotBubbleText,
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = InkDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        // Circular Stage Nodes 100% centered on the exact winding path centerline!
                        visibleNodes.forEachIndexed { nodeIdx, node ->
                            val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
                            // stageProgress stores 1-indexed next part (1 = 0 completed, 2 = 1 completed, 3 = 2 completed)
                            val progressCount = LearningRepository.stageProgress[node.id]
                                ?: if (node.isCompleted) maxParts else 1
                            val completedParts = if (node.isCompleted) {
                                maxParts
                            } else {
                                (progressCount - 1).coerceIn(0, maxParts)
                            }
                            val isCompleted = node.isCompleted || completedParts >= maxParts
                            val isCurrentActive = nodeIdx == activeNodeIndex && !isCompleted
                            val isLocked = nodeIdx > activeNodeIndex && !isCompleted
                            val isPopupActive = activePopupNodeId == node.id

                            val xFrac = CLEAN_PATH_X_FRACTIONS[nodeIdx % CLEAN_PATH_X_FRACTIONS.size]
                            val centerX = containerWidth * xFrac
                            val centerY = CLEAN_NODE_ROW_HEIGHT * nodeIdx + CLEAN_NODE_ROW_HEIGHT * 0.5f
                            val nodeSize = if (isCurrentActive) CLEAN_ACTIVE_NODE_SIZE else CLEAN_NODE_SIZE

                            // Sibling callout card for active node (offset on parent Box BEFORE clickable + high zIndex!)
                            if (isCurrentActive) {
                                val calloutX = if (xFrac >= 0.5f) {
                                    (centerX - nodeSize / 2 - 134.dp).coerceAtLeast(12.dp)
                                } else {
                                    (centerX + nodeSize / 2 + 10.dp).coerceAtMost(containerWidth - 138.dp)
                                }
                                Box(
                                    modifier = Modifier
                                        .offset(x = calloutX, y = centerY - 26.dp)
                                        .zIndex(6f)
                                ) {
                                    CleanActiveStartCallout(
                                        stageIndex = nodeIdx,
                                        progressCount = completedParts,
                                        maxParts = maxParts,
                                        onClick = {
                                            activePopupNodeId = if (isPopupActive) null else node.id
                                        }
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .offset(
                                        x = centerX - nodeSize / 2,
                                        y = centerY - nodeSize / 2
                                    )
                                    .zIndex(5f)
                            ) {
                                CleanStageNode(
                                    node = node,
                                    stageIndex = nodeIdx,
                                    isCompleted = isCompleted,
                                    isCurrentActive = isCurrentActive,
                                    isLocked = isLocked,
                                    progressFraction = completedParts.toFloat() / maxParts.coerceAtLeast(1),
                                    onClick = {
                                        activePopupNodeId = if (isPopupActive) null else node.id
                                    }
                                )

                                if (isPopupActive) {
                                    val popupOffsetY = remember(density) {
                                        with(density) { 82.dp.roundToPx() }
                                    }
                                    Popup(
                                        alignment = Alignment.TopCenter,
                                        offset = IntOffset(0, popupOffsetY),
                                        onDismissRequest = { activePopupNodeId = null },
                                        properties = PopupProperties(
                                            focusable = true,
                                            dismissOnBackPress = true,
                                            dismissOnClickOutside = true
                                        )
                                    ) {
                                        GoldenStagePopup(
                                            node = node,
                                            xOffset = centerX - (containerWidth / 2),
                                            progressCount = progressCount,
                                            theme = islandTheme,
                                            onStartClick = {
                                                activePopupNodeId = null
                                                when (node.iconType) {
                                                    NodeIconType.CAP,
                                                    NodeIconType.DUMBBELL,
                                                    NodeIconType.SHUFFLE -> {
                                                        val targetLesson = chapterUnit.lessons
                                                            .find { it.id == node.lessonId }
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
                                            },
                                            onTogglePartClick = {
                                                LearningRepository.toggleStageProgress(node.id, maxParts)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        }

        // 3. Floating Scroll-to-Top FAB in Halo Orange
        AnimatedVisibility(
            visible = showScrollToTop,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 112.dp)
        ) {
            FloatingActionButton(
                onClick = { coroutineScope.launch { lazyListState.animateScrollToItem(0) } },
                modifier = Modifier.size(46.dp),
                shape = CircleShape,
                containerColor = CobaltBlue,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp)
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
