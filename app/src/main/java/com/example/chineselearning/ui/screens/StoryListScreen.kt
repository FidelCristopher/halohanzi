package com.example.chineselearning.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.chineselearning.R
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.theme.*
import kotlinx.coroutines.launch

private data class HskFilterMeta(
    val label: String,
    val dotColor: Color,
    val badgeEmoji: String
)

private val HSK_FILTER_ITEMS = listOf(
    HskFilterMeta("Semua", HaloOrange, "📚"),
    HskFilterMeta("HSK 1", HaloTeal, "🌱"),
    HskFilterMeta("HSK 2", HaloSunnyYellow, "☀️"),
    HskFilterMeta("HSK 3", HaloCoralRed, "🔥"),
    HskFilterMeta("HSK 4", Color(0xFF7E22CE), "🚀"),
    HskFilterMeta("HSK 5", Color(0xFF0284C7), "⭐"),
    HskFilterMeta("HSK 6", Color(0xFF15803D), "👑")
)

@Composable
fun StoryListScreen(
    lazyListState: LazyListState = rememberLazyListState(),
    selectedHskFilter: String = "Semua",
    onHskFilterChange: (String) -> Unit = {},
    selectedCategoryFilter: String = "Semua Topik",
    onCategoryFilterChange: (String) -> Unit = {},
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    onSelectStory: (Story) -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val allStories = LearningRepository.stories
    val totalXp = remember(LearningRepository.stageProgress.size) {
        (LearningRepository.stageProgress.values.sum() * 50).coerceAtLeast(120)
    }

    val filteredStories = remember(selectedHskFilter, selectedCategoryFilter, searchQuery, allStories) {
        allStories.filter { story ->
            val matchesHsk = when (selectedHskFilter) {
                "Semua" -> true
                else -> story.level.equals(selectedHskFilter, ignoreCase = true)
            }
            val matchesCategory = when (selectedCategoryFilter) {
                "Semua Topik" -> true
                else -> story.category.contains(selectedCategoryFilter, ignoreCase = true)
            }
            val matchesSearch = if (searchQuery.isBlank()) {
                true
            } else {
                story.titleHanzi.contains(searchQuery, ignoreCase = true) ||
                    story.titlePinyin.contains(searchQuery, ignoreCase = true) ||
                    story.titleTranslation.contains(searchQuery, ignoreCase = true) ||
                    story.description.contains(searchQuery, ignoreCase = true) ||
                    story.category.contains(searchQuery, ignoreCase = true)
            }
            matchesHsk && matchesCategory && matchesSearch
        }
    }

    val storyRows = remember(filteredStories) { filteredStories.chunked(2) }
    val showScrollToTop by remember {
        derivedStateOf { lazyListState.firstVisibleItemIndex > 2 }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Morning Sky-Blue Vertical Gradient + 3 Soft White Clouds fading seamlessly to Pure White #FFFFFF
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color(0xFFC8E9FF),
                            0.48f to Color(0xFFE6F5FF),
                            0.88f to Color(0xFFFFFFFF),
                            1.0f to Color(0xFFFFFFFF)
                        )
                    )
                )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val cloudColor = Color.White.copy(alpha = 0.68f)

                fun drawSoftCloud(cx: Float, cy: Float, scale: Float) {
                    val u = 16.dp.toPx() * scale
                    drawCircle(cloudColor, radius = u * 0.95f, center = Offset(cx - u * 1.15f, cy + u * 0.20f))
                    drawCircle(cloudColor, radius = u * 1.25f, center = Offset(cx - u * 0.15f, cy - u * 0.12f))
                    drawCircle(cloudColor, radius = u * 1.05f, center = Offset(cx + u * 0.95f, cy + u * 0.08f))
                    drawCircle(cloudColor, radius = u * 0.80f, center = Offset(cx + u * 1.75f, cy + u * 0.26f))
                }

                // Cloud 1: Top-left behind status bar
                drawSoftCloud(cx = w * 0.18f, cy = h * 0.22f, scale = 1.05f)
                // Cloud 2: Mid-right behind XP/ID pills
                drawSoftCloud(cx = w * 0.72f, cy = h * 0.34f, scale = 1.20f)
                // Cloud 3: Lower-left behind "Cerita" title
                drawSoftCloud(cx = w * 0.30f, cy = h * 0.56f, scale = 0.92f)
            }
        }

        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(bottom = 128.dp)
        ) {
            // 1. Top Status Pill Row (Level + Progress | XP + ID/中文)
            item(key = "story_top_status") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left: HSK Level pill + mini orange progress bar
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.White,
                        border = BorderStroke(1.dp, HaloBorder),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(HaloSunnyYellow),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "1",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HaloEspresso
                                )
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = if (selectedHskFilter == "Semua") "HSK 1–3" else selectedHskFilter,
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HaloEspresso
                                )
                                Box(
                                    modifier = Modifier
                                        .width(56.dp)
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(HaloPeachPath)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.45f)
                                            .fillMaxHeight()
                                            .clip(RoundedCornerShape(50))
                                            .background(HaloOrange)
                                    )
                                }
                            }
                        }
                    }

                    // Right: XP Pill + Language Pill
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.White,
                            border = BorderStroke(1.dp, HaloBorder),
                            shadowElevation = 2.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = "XP",
                                    tint = HaloSunnyYellow,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$totalXp",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HaloEspresso
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.White,
                            border = BorderStroke(1.dp, HaloBorder),
                            shadowElevation = 2.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "中文",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = HaloOrange
                                )
                                Text(
                                    text = "ID",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HaloEspresso
                                )
                            }
                        }
                    }
                }
            }

            // 2 & 3. Unified Hero Header + Search Bar (Tree trunk bleeds right edge & tucks cleanly behind solid white Search Bar)
            item(key = "story_hero_mascot") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(195.dp)
                            .padding(start = 24.dp, end = 0.dp)
                            .zIndex(0f)
                    ) {
                        // Curved brown branch with small forks + 2 lush green foliage clusters behind Red Panda (exact a62feea8 composition)
                        Canvas(
                            modifier = Modifier
                                .fillMaxSize()
                                .zIndex(0f)
                        ) {
                            val w = size.width
                            val h = size.height

                            // Cluster 1: Lush layered green foliage at the left tip of the branch (behind panda's head)
                            val c1x = w - 182.dp.toPx()
                            val c1y = h * 0.48f
                            drawCircle(Color(0xFF1F6F4A), radius = 28.dp.toPx(), center = Offset(c1x - 16.dp.toPx(), c1y + 8.dp.toPx()))
                            drawCircle(Color(0xFF1F6F4A), radius = 32.dp.toPx(), center = Offset(c1x + 12.dp.toPx(), c1y - 4.dp.toPx()))
                            drawCircle(Color(0xFF2E8B57), radius = 26.dp.toPx(), center = Offset(c1x - 4.dp.toPx(), c1y - 10.dp.toPx()))
                            drawCircle(Color(0xFF2E8B57), radius = 22.dp.toPx(), center = Offset(c1x + 28.dp.toPx(), c1y + 6.dp.toPx()))
                            drawCircle(Color(0xFF4CAF50), radius = 16.dp.toPx(), center = Offset(c1x + 4.dp.toPx(), c1y - 14.dp.toPx()))
                            drawCircle(Color(0xFF4CAF50), radius = 14.dp.toPx(), center = Offset(c1x - 24.dp.toPx(), c1y + 2.dp.toPx()))

                            // Cluster 2: Lush layered green foliage peeking in from the top-right screen edge
                            val c2x = w - 10.dp.toPx()
                            val c2y = h * 0.34f
                            drawCircle(Color(0xFF1F6F4A), radius = 32.dp.toPx(), center = Offset(c2x + 4.dp.toPx(), c2y + 4.dp.toPx()))
                            drawCircle(Color(0xFF2E8B57), radius = 26.dp.toPx(), center = Offset(c2x - 16.dp.toPx(), c2y + 10.dp.toPx()))
                            drawCircle(Color(0xFF2E8B57), radius = 24.dp.toPx(), center = Offset(c2x - 6.dp.toPx(), c2y - 14.dp.toPx()))
                            drawCircle(Color(0xFF4CAF50), radius = 16.dp.toPx(), center = Offset(c2x - 20.dp.toPx(), c2y - 4.dp.toPx()))

                            // Main curved brown branch entering from bottom-right up-left
                            val mainBranch = Path().apply {
                                moveTo(w + 12.dp.toPx(), h + 8.dp.toPx())
                                quadraticTo(
                                    w - 42.dp.toPx(), h * 0.78f,
                                    w - 110.dp.toPx(), h * 0.72f
                                )
                                quadraticTo(
                                    w - 150.dp.toPx(), h * 0.68f,
                                    w - 186.dp.toPx(), h * 0.56f
                                )
                            }
                            drawPath(
                                path = mainBranch,
                                color = Color(0xFF7B4B2A),
                                style = Stroke(
                                    width = 11.dp.toPx(),
                                    cap = StrokeCap.Round,
                                    join = StrokeJoin.Round
                                )
                            )

                            // Small twig fork 1: branching left-downward
                            val lowerTwig = Path().apply {
                                moveTo(w - 134.dp.toPx(), h * 0.69f)
                                quadraticTo(
                                    w - 156.dp.toPx(), h * 0.74f,
                                    w - 172.dp.toPx(), h * 0.80f
                                )
                            }
                            drawPath(
                                path = lowerTwig,
                                color = Color(0xFF7B4B2A),
                                style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                            )

                            // Small twig fork 2: branching left-upward into Cluster 1
                            val upperTwig = Path().apply {
                                moveTo(w - 152.dp.toPx(), h * 0.66f)
                                quadraticTo(
                                    w - 166.dp.toPx(), h * 0.60f,
                                    w - 176.dp.toPx(), h * 0.52f
                                )
                            }
                            drawPath(
                                path = upperTwig,
                                color = Color(0xFF7B4B2A),
                                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }

                        // Transparent Red Panda on branch sitting neatly on top of the drawn branch
                        Image(
                            painter = painterResource(id = R.drawable.mascot_red_panda_branch),
                            contentDescription = "Maskot Red Panda di Dahan Pohon",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset(x = 22.dp, y = 12.dp)
                                .zIndex(1f)
                                .width(250.dp)
                                .height(180.dp)
                        )

                        // Left Title & Subtitle positioned cleanly at BottomStart
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth(0.54f)
                                .padding(bottom = 14.dp)
                                .zIndex(1f)
                        ) {
                            Text(
                                text = "Cerita",
                                fontFamily = NunitoFontFamily,
                                fontSize = 31.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HaloEspresso
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "Temukan cerita Mandarin favoritmu",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = HaloMutedInk,
                                lineHeight = 18.sp
                            )
                        }
                    }

                    // Solid White Pill Search Bar on zIndex(2f) overlapping the bottom of the tree trunk
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.White,
                        border = BorderStroke(1.dp, HaloBorder),
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .height(50.dp)
                            .zIndex(2f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Cari",
                                tint = HaloEspresso,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Box(
                                modifier = Modifier.weight(1f),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        text = "Cari judul cerita & topik...",
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 14.sp,
                                        color = HaloMutedInk
                                    )
                                }
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = onSearchQueryChange,
                                    singleLine = true,
                                    textStyle = TextStyle(
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = HaloEspresso
                                    ),
                                    cursorBrush = SolidColor(HaloOrange),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { onSearchQueryChange("") },
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Hapus pencarian",
                                        tint = HaloMutedInk,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Horizontal Filter Pills (Search Bar -> Filter Pills: 24.dp)
            item(key = "story_hsk_filters") {
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HSK_FILTER_ITEMS.forEach { item ->
                        val isSelected = selectedHskFilter.equals(item.label, ignoreCase = true)
                        val pillBg by animateColorAsState(
                            targetValue = if (isSelected) HaloSoftYellow else Color.White,
                            label = "storyFilterPillBg"
                        )
                        val pillBorder by animateColorAsState(
                            targetValue = if (isSelected) HaloOrange else HaloBorder,
                            label = "storyFilterPillBorder"
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = pillBg,
                            border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, pillBorder),
                            shadowElevation = if (isSelected) 3.dp else 1.dp,
                            modifier = Modifier.clickable { onHskFilterChange(item.label) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(item.dotColor.copy(alpha = 0.18f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = item.badgeEmoji,
                                        fontSize = 13.sp
                                    )
                                }
                                Text(
                                    text = item.label,
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                    color = HaloEspresso
                                )
                            }
                        }
                    }
                }
            }

            // 5. Section Header (Filter Pills -> Cerita Populer: 28.dp)
            item(key = "story_section_header") {
                Spacer(modifier = Modifier.height(28.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (selectedHskFilter == "Semua") {
                            "Cerita Populer (${filteredStories.size})"
                        } else {
                            "Cerita $selectedHskFilter (${filteredStories.size})"
                        },
                        fontFamily = NunitoFontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = HaloEspresso
                    )
                    Text(
                        text = "Lihat semua",
                        fontFamily = NunitoFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = HaloOrangeDark,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable {
                            onHskFilterChange("Semua")
                            onCategoryFilterChange("Semua Topik")
                            onSearchQueryChange("")
                        }
                    )
                }
            }

            // 6. Empty State or 2-Column Book Cover Grid
            if (storyRows.isEmpty()) {
                item(key = "story_empty") {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, HaloBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = "📚", fontSize = 40.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Belum ada cerita di filter ini",
                                fontFamily = NunitoFontFamily,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = HaloEspresso
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Coba pilih level HSK lain atau hapus kata pencarian.",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                color = HaloMutedInk
                            )
                        }
                    }
                }
            } else {
                items(
                    items = storyRows,
                    key = { row -> row.joinToString("_") { it.id } }
                ) { rowStories ->
                    val isFirstRow = rowStories == storyRows.firstOrNull()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .padding(top = if (isFirstRow) 18.dp else 26.dp),
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        rowStories.forEach { story ->
                            BookCoverStoryCard(
                                story = story,
                                onClick = { onSelectStory(story) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowStories.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Floating Scroll-to-Top Button
        AnimatedVisibility(
            visible = showScrollToTop,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 96.dp)
        ) {
            SmallFloatingActionButton(
                onClick = {
                    coroutineScope.launch {
                        lazyListState.animateScrollToItem(0)
                    }
                },
                shape = CircleShape,
                containerColor = HaloOrange,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowUp,
                    contentDescription = "Ke atas"
                )
            }
        }
    }
}

@Composable
private fun BookCoverStoryCard(
    story: Story,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val coverGradient = remember(story.level, story.id) {
        when (story.level.uppercase()) {
            "HSK 1" -> listOf(Color(0xFF25B5BD), Color(0xFF0E7C86))
            "HSK 2" -> listOf(Color(0xFFFF7A1A), Color(0xFFE05310))
            "HSK 3" -> listOf(Color(0xFFF25444), Color(0xFFB91C1C))
            else -> listOf(Color(0xFF7E22CE), Color(0xFF4C1D95))
        }
    }

    val bookShape = RoundedCornerShape(
        topStart = 6.dp,
        topEnd = 16.dp,
        bottomEnd = 16.dp,
        bottomStart = 6.dp
    )

    Column(
        modifier = modifier.clickable(onClick = onClick)
    ) {
        // Vertical Book Cover with Spine Shadow + Top-Right Ribbon Tag
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.76f)
                .shadow(
                    elevation = 6.dp,
                    shape = bookShape,
                    spotColor = Color(0x282E140B)
                )
                .clip(bookShape)
                .background(Brush.verticalGradient(coverGradient))
        ) {
            // Cover Illustration if available
            if (story.coverImageRes != 0) {
                Image(
                    painter = painterResource(id = story.coverImageRes),
                    contentDescription = story.titleTranslation,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Bottom scrim so Hanzi title is always crisp
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.48f)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color(0xCC1E1008)
                                )
                            )
                        )
                )
            } else {
                // Rich fallback cover emoji
                Text(
                    text = story.coverEmoji,
                    fontSize = 46.sp,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .offset(y = (-14).dp)
                )
            }

            // Left Book Spine 3D Shadow Strip
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(12.dp)
                    .align(Alignment.CenterStart)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0x38000000),
                                Color(0x24FFFFFF),
                                Color(0x18000000),
                                Color.Transparent
                            )
                        )
                    )
            )

            // Top-Right Peach Ribbon Tag (HSK Level)
            Surface(
                shape = RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp),
                color = Color(0xFFFDE6C4),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 12.dp)
            ) {
                Text(
                    text = story.level,
                    fontFamily = NunitoFontFamily,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = HaloEspresso,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                )
            }

            // Large Hanzi Title on Book Cover Bottom
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(start = 14.dp, end = 10.dp, bottom = 10.dp)
            ) {
                Text(
                    text = story.titleHanzi,
                    fontFamily = NunitoFontFamily,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Indonesian Title Below Cover (Bold, Max 2 Lines)
        Text(
            text = story.titleTranslation,
            fontFamily = NunitoFontFamily,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = HaloEspresso,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 17.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Small Icon + Duration / Sentences Subtitle
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(HaloSoftYellow),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoStories,
                    contentDescription = null,
                    tint = HaloOrange,
                    modifier = Modifier.size(11.dp)
                )
            }
            Text(
                text = "${story.estimatedReadMinutes} mnt · ${story.sentences.size} kalimat",
                fontFamily = NunitoFontFamily,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = HaloMutedInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
