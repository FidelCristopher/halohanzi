package com.example.chineselearning.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.ui.components.HaloHanziMotionSpecs
import com.example.chineselearning.ui.components.HaloHanziNavBar
import com.example.chineselearning.ui.theme.AppBg

@Composable
fun MainAppContainer(
    ttsManager: TtsManager?
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var activeStory by remember { mutableStateOf<Story?>(null) }
    var activeLesson by remember { mutableStateOf<Lesson?>(null) }
    var activeNodeId by remember { mutableStateOf<String?>(null) }
    var activePartNumber by rememberSaveable { mutableIntStateOf(1) }

    // Hoisted and saveable level state for HomeScreen to preserve HSK level across lesson navigation
    var belajarHskLevel by rememberSaveable { mutableIntStateOf(1) }

    // Hoisted and saveable filter states for StoryListScreen to preserve state across navigation
    var storyHskFilter by rememberSaveable { mutableStateOf("Semua") }
    var storyCategoryFilter by rememberSaveable { mutableStateOf("Semua Topik") }
    var storySearchQuery by rememberSaveable { mutableStateOf("") }

    // Hoisted and saveable LazyListState to preserve exact scroll position across navigation
    val homeListState = rememberSaveable(saver = LazyListState.Saver) {
        LazyListState()
    }
    val storyListState = rememberSaveable(saver = LazyListState.Saver) {
        LazyListState()
    }

    val saveableStateHolder = rememberSaveableStateHolder()

    val screenMode = when {
        activeStory != null -> "story"
        activeLesson != null -> "lesson"
        else -> "main"
    }

    AnimatedContent(
        targetState = screenMode,
        transitionSpec = {
            HaloHanziMotionSpecs.screenEntryTransition(isOpeningLesson = targetState != "main")
        },
        label = "haloHanziScreenTransition"
    ) { mode ->
        when (mode) {
            "story" -> {
                val story = activeStory
                if (story != null) {
                    StoryReaderScreen(
                        story = story,
                        ttsManager = ttsManager,
                        onBackClick = {
                            activeStory = null
                        }
                    )
                }
            }
            "lesson" -> {
                val lesson = activeLesson
                if (lesson != null) {
                    LessonExerciseScreen(
                        lesson = lesson,
                        partNumber = activePartNumber,
                        ttsManager = ttsManager,
                        onFinish = {
                            activeNodeId?.let { id ->
                                val maxParts = if (activeLesson?.id == "u1_l2" || activeLesson?.id == "u1_l4" || activeNodeId == "u1_n3" || activeNodeId == "u1_n5" || activeLesson?.exercisesPart3?.isNotEmpty() == true) 3 else 2
                                com.example.chineselearning.data.repository.LearningRepository.toggleStageProgress(id, maxParts)
                            }
                            activeLesson = null
                            activeNodeId = null
                        },
                        onBackClick = {
                            activeLesson = null
                            activeNodeId = null
                        }
                    )
                }
            }
            else -> {
                // Edge-to-edge Fullscreen container with seamless floating bottom navigation bar
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppBg)
                ) {
                    // Main Screen Content (flows edge-to-edge behind the floating navbar)
                    Box(modifier = Modifier.fillMaxSize()) {
                        saveableStateHolder.SaveableStateProvider(selectedTab) {
                            when (selectedTab) {
                                0 -> HomeScreen(
                                    lazyListState = homeListState,
                                    selectedHskLevel = belajarHskLevel,
                                    onHskLevelChange = { belajarHskLevel = it },
                                    onSelectLesson = { lesson, nodeId ->
                                        activeNodeId = nodeId
                                        activePartNumber = com.example.chineselearning.data.repository.LearningRepository.getStageProgress(nodeId)
                                        activeLesson = lesson
                                    },
                                    onSelectChapterReview = { unit, nodeId ->
                                        activeNodeId = nodeId
                                        activePartNumber = com.example.chineselearning.data.repository.LearningRepository.getStageProgress(nodeId)
                                        activeLesson = com.example.chineselearning.data.repository.LearningRepository.buildChapterReviewLesson(unit)
                                    },
                                    onSelectStory = { story -> activeStory = story }
                                )
                                1 -> SavedVocabScreen(ttsManager = ttsManager)
                                2 -> StoryListScreen(
                                    lazyListState = storyListState,
                                    selectedHskFilter = storyHskFilter,
                                    onHskFilterChange = { storyHskFilter = it },
                                    selectedCategoryFilter = storyCategoryFilter,
                                    onCategoryFilterChange = { storyCategoryFilter = it },
                                    searchQuery = storySearchQuery,
                                    onSearchQueryChange = { storySearchQuery = it },
                                    onSelectStory = { story -> activeStory = story }
                                )
                                3 -> ImersiScreen()
                                4 -> ProfileScreen()
                            }
                        }
                    }

                    // Floating rounded bottom navigation bar overlay
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                    ) {
                        HaloHanziNavBar(
                            selectedTab = selectedTab,
                            onTabSelected = { selectedTab = it }
                        )
                    }
                }
            }
        }
    }
}
