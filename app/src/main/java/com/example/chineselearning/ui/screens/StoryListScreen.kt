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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
        // Pure White Canvas with ultra-clean soft top mist fading seamlessly to #FFFFFF
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color(0xFFFFF8F0),
                            0.45f to Color(0xFFFFFDFA),
                            1.0f to Color.White
                        )
                    )
                )
        )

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
                        .padding(horizontal = 22.dp)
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

            // 2. Expanded Hero Header ("Cerita" + Large Red Panda on Tree Branch + Bold Right Tree Trunk down to Search Bar)
            item(key = "story_hero_mascot") {
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(178.dp)
                ) {
                    // Vibrant storybook tree trunk on right edge + branch + lush green foliage
                    Canvas(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        val w = size.width
                        val h = size.height

                        // Lush vibrant green foliage canopy clusters behind/above the branch
                        drawCircle(
                            color = Color(0xFF81C784).copy(alpha = 0.85f),
                            radius = 56.dp.toPx(),
                            center = Offset(w - 58.dp.toPx(), h * 0.36f)
                        )
                        drawCircle(
                            color = Color(0xFF66BB6A).copy(alpha = 0.90f),
                            radius = 44.dp.toPx(),
                            center = Offset(w - 114.dp.toPx(), h * 0.42f)
                        )
                        drawCircle(
                            color = Color(0xFF4CAF50).copy(alpha = 0.85f),
                            radius = 36.dp.toPx(),
                            center = Offset(w - 24.dp.toPx(), h * 0.24f)
                        )
                        drawCircle(
                            color = Color(0xFF66BB6A).copy(alpha = 0.78f),
                            radius = 28.dp.toPx(),
                            center = Offset(w - 154.dp.toPx(), h * 0.34f)
                        )
                        drawCircle(
                            color = Color(0xFF4CAF50).copy(alpha = 0.75f),
                            radius = 24.dp.toPx(),
                            center = Offset(w - 18.dp.toPx(), h * 0.50f)
                        )

                        // Bold vertical brown tree trunk on the far right edge extending all the way down to Search Bar
                        val trunkLeft = w - 24.dp.toPx()
                        drawRoundRect(
                            color = Color(0xFF8B5A2B),
                            topLeft = Offset(trunkLeft, h * 0.22f),
                            size = Size(28.dp.toPx(), h * 0.78f),
                            cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
                        )
                        // Warm sunlit bark highlight stripe along the trunk
                        drawRoundRect(
                            color = Color(0xFFA67244),
                            topLeft = Offset(trunkLeft + 4.dp.toPx(), h * 0.26f),
                            size = Size(7.dp.toPx(), h * 0.72f),
                            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                        )

                        // Bold brown branch extending left from the trunk right underneath the Red Panda
                        val branchPath = Path().apply {
                            moveTo(w - 14.dp.toPx(), h * 0.68f)
                            quadraticTo(
                                w - 64.dp.toPx(), h * 0.56f,
                                w - 166.dp.toPx(), h * 0.63f
                            )
                        }
                        drawPath(
                            path = branchPath,
                            color = Color(0xFF8B5A2B),
                            style = Stroke(width = 14.dp.toPx(), cap = StrokeCap.Round)
                        )
                        // Subtle highlight along top edge of branch
                        val branchHighlight = Path().apply {
                            moveTo(w - 16.dp.toPx(), h * 0.66f)
                            quadraticTo(
                                w - 64.dp.toPx(), h * 0.54f,
                                w - 162.dp.toPx(), h * 0.61f
                            )
                        }
                        drawPath(
                            path = branchHighlight,
                            color = Color(0xFFA67244),
                            style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    // Large Red Panda Lounging on Tree Branch (220dp x 145dp, sitting cleanly on the branch)
                    Image(
                        painter = painterResource(id = R.drawable.mascot_red_panda_branch),
                        contentDescription = "Maskot Red Panda di Dahan Pohon",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-4).dp, y = 4.dp)
                            .width(220.dp)
                            .height(145.dp)
                    )

                    // Left Title & Subtitle positioned cleanly at BottomStart
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth(0.55f)
                            .padding(start = 22.dp, bottom = 14.dp)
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
            }

            // 3. White Pill Search Bar (flush right below the tree trunk bottom)
            item(key = "story_search_bar") {
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    border = BorderStroke(1.dp, HaloBorder),
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 22.dp)
                        .height(50.dp)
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

            // 4. Horizontal Filter Pills (Search Bar -> Filter Pills: 18.dp)
            item(key = "story_hsk_filters") {
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 22.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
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
                                modifier = Modifier.padding(start = 6.dp, end = 14.dp, top = 6.dp, bottom = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(7.dp)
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

            // 5. Section Header (Filter Pills -> Cerita Populer: 24.dp)
            item(key = "story_section_header") {
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 22.dp),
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
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp)
                            .padding(top = 18.dp, bottom = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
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

        Spacer(modifier = Modifier.height(8.dp))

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
