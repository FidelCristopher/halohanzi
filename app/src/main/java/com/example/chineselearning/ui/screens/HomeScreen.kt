package com.example.chineselearning.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.chineselearning.R
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.components.ARCHIPELAGO_CHAPTER_TOP_MARGIN
import com.example.chineselearning.ui.components.ARCHIPELAGO_NODE_ROW_HEIGHT
import com.example.chineselearning.ui.components.ARCHIPELAGO_X_FRACTIONS
import com.example.chineselearning.ui.components.ArchipelagoChapterCanvas
import com.example.chineselearning.ui.components.BottomActiveChapterCard
import com.example.chineselearning.ui.components.GoldenStagePopup
import com.example.chineselearning.ui.components.HexagonStageNode
import com.example.chineselearning.ui.components.IslandEraSkyOceanBackdrop
import com.example.chineselearning.ui.components.IslandWorldRegistry
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.AppFontFamily
import com.example.chineselearning.ui.theme.BotanicalBorder
import com.example.chineselearning.ui.theme.BotanicalSurface
import com.example.chineselearning.ui.theme.DeepNavy
import com.example.chineselearning.ui.theme.ForestBanner
import com.example.chineselearning.ui.theme.LeafGreen
import com.example.chineselearning.ui.theme.LeafGreenRim
import com.example.chineselearning.ui.theme.LeafSoftBg
import com.example.chineselearning.ui.theme.NunitoFontFamily
import com.example.chineselearning.ui.theme.SlateGray
import kotlinx.coroutines.launch

/**
 * Concise, clean label for the white pill beneath each hexagonal stage node.
 */
private fun shortStagePillLabel(node: PathNode, nodeIdx: Int): String {
    return when (node.iconType) {
        NodeIconType.BOOK -> "Cerita"
        NodeIconType.CHEST -> "Review"
        else -> {
            val cleaned = node.title
                .replace(Regex("^(Tahap|Stage|Bab)\\s*\\d+\\s*[:\\-·]?\\s*", RegexOption.IGNORE_CASE), "")
                .trim()
            if (cleaned.isNotEmpty() && cleaned.length <= 13) {
                cleaned
            } else {
                "Tahap ${nodeIdx + 1}"
            }
        }
    }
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
    val xpScore = (completedCount * 80) + 450

    val selectedEra = remember(selectedHskLevel) {
        IslandWorldRegistry.eraForHsk(selectedHskLevel)
    }

    // Track whichever chapter is currently visible in the viewport for the floating bottom card
    val visibleChapterUnit by remember(currentUnits) {
        derivedStateOf {
            currentUnits.getOrNull(lazyListState.firstVisibleItemIndex) ?: currentUnits.firstOrNull()
        }
    }

    val showScrollToTop by remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex > 1
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Continuous Seamless Flat-Vector Bright Azure Ocean Backdrop
        IslandEraSkyOceanBackdrop(
            era = selectedEra,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Seamless Vertical Archipelago Map Scrolling Underneath Floating Top Pill & Above Bottom Card
        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            contentPadding = PaddingValues(top = 84.dp, bottom = 236.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (currentUnits.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 32.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = BotanicalSurface,
                        border = BorderStroke(1.dp, BotanicalBorder),
                        shadowElevation = 6.dp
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
                                textAlign = TextAlign.Center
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
                currentUnits.forEachIndexed { unitIdx, chapterUnit ->
                    // Rule 19: Filter out duplicate REST_AREA node; keep single CHEST ("Review & Checkpoint Bab")
                    val visibleNodes = chapterUnit.nodes.filter { it.iconType != NodeIconType.REST_AREA }
                    val activeNodeIndex = visibleNodes.indexOfFirst {
                        !it.isCompleted && it.iconType != NodeIconType.CHEST
                    }.let { idx -> if (idx >= 0) idx else 0 }

                    item(key = "archipelago_chapter_${chapterUnit.id}") {
                        val islandTheme = remember(chapterUnit.unitNumber, chapterUnit.bannerTitle) {
                            IslandWorldRegistry.themeForUnit(
                                unitNumber = chapterUnit.unitNumber,
                                fallbackTitle = chapterUnit.bannerTitle
                            )
                        }

                        ArchipelagoChapterCanvas(
                            theme = islandTheme,
                            nodeCount = visibleNodes.size,
                            hasPreviousChapter = unitIdx > 0,
                            hasNextChapter = unitIdx < currentUnits.lastIndex,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                                val containerWidth = maxWidth
                                val density = LocalDensity.current

                                visibleNodes.forEachIndexed { nodeIdx, node ->
                                    val displayNode = if (node.iconType == NodeIconType.CHEST) {
                                        node.copy(title = "Review & Checkpoint Bab ${chapterUnit.unitNumber}")
                                    } else {
                                        node
                                    }
                                    val xFrac = ARCHIPELAGO_X_FRACTIONS.getOrElse(nodeIdx) { 0.50f }
                                    val centerX = containerWidth * xFrac
                                    val centerY = ARCHIPELAGO_CHAPTER_TOP_MARGIN +
                                        (ARCHIPELAGO_NODE_ROW_HEIGHT * nodeIdx) +
                                        (ARCHIPELAGO_NODE_ROW_HEIGHT / 2)

                                    val progressCount = LearningRepository.getStageProgress(node.id)
                                    val isCurrentActiveNode = (unitIdx == 0 && nodeIdx == activeNodeIndex) ||
                                        (unitIdx > 0 && nodeIdx == 0 && !node.isCompleted)
                                    val isUpcomingLockedStyle = !node.isCompleted &&
                                        !isCurrentActiveNode &&
                                        nodeIdx > activeNodeIndex &&
                                        node.iconType != NodeIconType.CHEST

                                    val isPopupActive = activePopupNodeId == node.id
                                    val nodeBoxWidth = 112.dp
                                    val nodeBoxHeight = 128.dp

                                    Box(
                                        modifier = Modifier
                                            .offset(
                                                x = centerX - (nodeBoxWidth / 2),
                                                y = centerY - (nodeBoxHeight / 2)
                                            )
                                            .size(width = nodeBoxWidth, height = nodeBoxHeight),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        HexagonStageNode(
                                            node = displayNode,
                                            shortLabel = shortStagePillLabel(displayNode, nodeIdx),
                                            theme = islandTheme,
                                            isCurrentActive = isCurrentActiveNode,
                                            isLockedVisual = isUpcomingLockedStyle,
                                            isPopupActive = isPopupActive,
                                            onClick = {
                                                activePopupNodeId = if (isPopupActive) null else node.id
                                            }
                                        )

                                        if (isPopupActive) {
                                            val popupOffsetY = remember(density) {
                                                with(density) { 86.dp.roundToPx() }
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
                                                    node = displayNode,
                                                    xOffset = centerX - (containerWidth / 2),
                                                    progressCount = progressCount,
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
                                                        val maxParts = if (node.iconType == NodeIconType.DUMBBELL) 3 else 2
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
        }

        // 3. TOP FLOATING WHITE PILL BAR (Single clean white pill pinned above the scrolling archipelago)
        Surface(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(30.dp),
                    spotColor = Color(0x260A3654)
                ),
            shape = RoundedCornerShape(30.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFEAF2F8))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Gold Coin XP Counter
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MonetizationOn,
                            contentDescription = "Skor XP",
                            tint = Color(0xFFF5A623),
                            modifier = Modifier.size(21.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$xpScore",
                            fontFamily = NunitoFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy
                        )
                    }

                    // Daily Streak Counter
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = Color(0xFFE94E77),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "7",
                            fontFamily = NunitoFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy
                        )
                    }

                    // Clickable HSK Level Dropdown Selector Chip
                    Box {
                        val arrowRotation by animateFloatAsState(
                            targetValue = if (showHskMenu) 180f else 0f,
                            label = "hskArrow"
                        )
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFF1F7FB),
                            border = BorderStroke(1.dp, Color(0xFFDDEBF5)),
                            modifier = Modifier.bouncyClick { showHskMenu = true }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "HSK $selectedHskLevel",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepNavy
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Pilih Level HSK",
                                    tint = DeepNavy,
                                    modifier = Modifier
                                        .size(16.dp)
                                        .rotate(arrowRotation)
                                )
                            }
                        }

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
                }

                // Right: Cute Round Avatar Badge with Purple Energy Bolt Indicator
                Box(modifier = Modifier.size(34.dp)) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFE5C8))
                            .border(1.5.dp, Color(0xFFFFC98B), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.art_person_single),
                            contentDescription = "Avatar Pelajar",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF9366F5))
                            .border(1.5.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(9.dp)
                        )
                    }
                }
            }
        }

        // 4. FLOATING BOTTOM ACTIVE CHAPTER CARD (Anchored cleanly above the untouched HaloHanziNavBar!)
        visibleChapterUnit?.let { currentChapter ->
            val currentTheme = remember(currentChapter.unitNumber, currentChapter.bannerTitle) {
                IslandWorldRegistry.themeForUnit(
                    unitNumber = currentChapter.unitNumber,
                    fallbackTitle = currentChapter.bannerTitle
                )
            }
            BottomActiveChapterCard(
                unit = currentChapter,
                theme = currentTheme,
                selectedHskLevel = selectedHskLevel,
                onOpenClick = {
                    val visibleNodes = currentChapter.nodes.filter { it.iconType != NodeIconType.REST_AREA }
                    val targetNode = visibleNodes.firstOrNull {
                        !it.isCompleted && it.iconType != NodeIconType.CHEST
                    } ?: visibleNodes.firstOrNull()
                    if (targetNode != null) {
                        activePopupNodeId = targetNode.id
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(start = 16.dp, end = 16.dp, bottom = 92.dp)
            )
        }

        // 5. Compact Floating Scroll-to-Top FAB above the Bottom Active Chapter Card
        AnimatedVisibility(
            visible = showScrollToTop,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 216.dp)
        ) {
            FloatingActionButton(
                onClick = {
                    coroutineScope.launch {
                        lazyListState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier.size(42.dp),
                shape = CircleShape,
                containerColor = Color.White,
                contentColor = DeepNavy,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp,
                    pressedElevation = 8.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Scroll ke Atas",
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}
