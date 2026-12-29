package com.example.chineselearning.ui.screens

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.data.repository.ImmersionScenario
import com.example.chineselearning.data.repository.ImmersionScenariosRepository
import com.example.chineselearning.data.repository.RoleplayChoice
import com.example.chineselearning.ui.components.BotanicalSkyBackdrop
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.*
import java.util.Locale

private const val IMERSI_PREFS_NAME = "halohanzi_imersi_prefs"
private const val KEY_COMPLETED_SCENARIOS = "completed_scenario_ids"
private const val KEY_IMERSI_XP = "imersi_total_xp"

private data class ChatEntry(
    val id: String,
    val isLearner: Boolean,
    val speakerLabel: String,
    val hanzi: String,
    val pinyin: String,
    val translation: String
)

/**
 * ImersiScreen (Halaman Navbar "Imersi"):
 * Pengalaman roleplay percakapan Mandarin dunia nyata lintas HSK 1-4 dengan TTS Mandarin,
 * toggle Pinyin & Terjemahan, pilihan balasan interaktif, serta penyimpanan progres SharedPreferences.
 */
@Composable
fun ImersiScreen() {
    val context = LocalContext.current
    val prefs = remember(context) {
        context.getSharedPreferences(IMERSI_PREFS_NAME, Context.MODE_PRIVATE)
    }

    var completedIds by remember {
        mutableStateOf(
            prefs.getStringSet(KEY_COMPLETED_SCENARIOS, emptySet())?.toSet() ?: emptySet()
        )
    }
    var totalImersiXp by remember {
        mutableIntStateOf(prefs.getInt(KEY_IMERSI_XP, 0))
    }

    var selectedHskFilter by rememberSaveable { mutableStateOf("Semua") }
    var activeScenarioId by rememberSaveable { mutableStateOf<String?>(null) }

    val allScenarios = ImmersionScenariosRepository.scenarios
    val activeScenario = remember(activeScenarioId, allScenarios) {
        allScenarios.find { it.id == activeScenarioId }
    }

    // Lifecycle-safe Mandarin TextToSpeech engine
    val ttsHolder = remember { mutableStateOf<TextToSpeech?>(null) }
    DisposableEffect(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                engine?.language = Locale.SIMPLIFIED_CHINESE
                engine?.setSpeechRate(0.92f)
                ttsHolder.value = engine
            }
        }
        onDispose {
            engine?.stop()
            engine?.shutdown()
            ttsHolder.value = null
        }
    }

    val speakMandarin: (String) -> Unit = remember {
        { text ->
            ttsHolder.value?.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "imersi_${System.currentTimeMillis()}"
            )
        }
    }

    val markScenarioCompleted: (ImmersionScenario) -> Boolean = { scenario ->
        val isFirstCompletion = !completedIds.contains(scenario.id)
        if (isFirstCompletion) {
            val updatedIds = completedIds + scenario.id
            val updatedXp = totalImersiXp + scenario.xpReward
            completedIds = updatedIds
            totalImersiXp = updatedXp
            prefs.edit()
                .putStringSet(KEY_COMPLETED_SCENARIOS, updatedIds)
                .putInt(KEY_IMERSI_XP, updatedXp)
                .apply()
        }
        isFirstCompletion
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BotanicalCanvas)
    ) {
        BotanicalSkyBackdrop(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .align(Alignment.TopCenter)
        )

        AnimatedContent(
            targetState = activeScenario,
            transitionSpec = {
                (fadeIn() + slideInVertically { it / 12 }) togetherWith (fadeOut() + slideOutVertically { -it / 12 })
            },
            label = "imersiScreenMode"
        ) { scenario ->
            if (scenario == null) {
                ImmersionCatalogView(
                    scenarios = allScenarios,
                    selectedHskFilter = selectedHskFilter,
                    onFilterChange = { selectedHskFilter = it },
                    completedIds = completedIds,
                    totalXp = totalImersiXp,
                    onSelectScenario = { picked -> activeScenarioId = picked.id }
                )
            } else {
                ImmersionRoleplayDetailView(
                    scenario = scenario,
                    alreadyCompleted = completedIds.contains(scenario.id),
                    onSpeak = speakMandarin,
                    onCompleteScenario = { markScenarioCompleted(scenario) },
                    onBack = {
                        ttsHolder.value?.stop()
                        activeScenarioId = null
                    }
                )
            }
        }
    }
}

@Composable
private fun ImmersionCatalogView(
    scenarios: List<ImmersionScenario>,
    selectedHskFilter: String,
    onFilterChange: (String) -> Unit,
    completedIds: Set<String>,
    totalXp: Int,
    onSelectScenario: (ImmersionScenario) -> Unit
) {
    val hskFilters = listOf("Semua", "HSK 1", "HSK 2", "HSK 3", "HSK 4")
    val filteredScenarios = remember(scenarios, selectedHskFilter) {
        if (selectedHskFilter == "Semua") scenarios
        else scenarios.filter { it.hskLevel.equals(selectedHskFilter, ignoreCase = true) }
    }
    val completedCount = completedIds.count { id -> scenarios.any { it.id == id } }
    val progressFraction = if (scenarios.isEmpty()) 0f else completedCount.toFloat() / scenarios.size.toFloat()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 128.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Botanical Hero Banner
        item(key = "imersi_hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(elevation = 6.dp, shape = RoundedCornerShape(24.dp), spotColor = OceanDeepNav.copy(alpha = 0.25f))
                    .clip(RoundedCornerShape(24.dp))
                    .background(CobaltPrimaryDark)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(CobaltPrimaryDark, CobaltPrimary, Color(0xFF6376F2))
                            )
                        )
                        .padding(horizontal = 20.dp, vertical = 18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "IMERSI PERCAKAPAN NYATA",
                                fontFamily = NunitoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = BotanicalLimeTop,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Latihan Dialog Harian",
                                fontFamily = NunitoFontFamily,
                                fontSize = 23.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Pilih skenario kehidupan nyata, dengarkan audio Mandarin, dan latih responsmu.",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                color = ForestSageSubtitle,
                                lineHeight = 18.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f))
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "$totalXp",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldChest
                                )
                                Text(
                                    text = "XP Imersi",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Completion progress bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Skenario Selesai: $completedCount / ${scenarios.size}",
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "${(progressFraction * 100).toInt()}%",
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BotanicalLimeTop
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(Color.White.copy(alpha = 0.18f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction.coerceIn(0f, 1f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(999.dp))
                                .background(LeafGreenBright)
                        )
                    }
                }
            }
        }

        // HSK Level Filter Pills
        item(key = "imersi_filters") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                hskFilters.forEach { level ->
                    val isSelected = selectedHskFilter == level
                    val bgColor by animateColorAsState(
                        targetValue = if (isSelected) OceanDeepNav else BotanicalSurface,
                        label = "imersiFilterBg"
                    )
                    val textColor by animateColorAsState(
                        targetValue = if (isSelected) Color.White else DeepNavy,
                        label = "imersiFilterText"
                    )
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = bgColor,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) OceanDeepNav else OceanNavBorder
                        ),
                        shadowElevation = if (isSelected) 3.dp else 1.dp,
                        modifier = Modifier.bouncyClick(onClick = { onFilterChange(level) })
                    ) {
                        Text(
                            text = level,
                            fontFamily = NunitoFontFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Scenario Cards
        items(filteredScenarios, key = { it.id }) { scenario ->
            val isDone = completedIds.contains(scenario.id)
            ImmersionScenarioCard(
                scenario = scenario,
                isCompleted = isDone,
                onClick = { onSelectScenario(scenario) }
            )
        }
    }
}

@Composable
private fun ImmersionScenarioCard(
    scenario: ImmersionScenario,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = BotanicalSurface,
        border = BorderStroke(
            width = if (isCompleted) 1.5.dp else 1.dp,
            color = if (isCompleted) LeafSoftBorder else OceanNavBorder
        ),
        shadowElevation = 3.dp,
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClick(scaleDown = 0.97f, onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 2D Cartoon Illustration Thumbnail
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = OceanSoftBg.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, OceanNavBorder),
                modifier = Modifier.size(76.dp)
            ) {
                Image(
                    painter = painterResource(id = scenario.illustrationRes),
                    contentDescription = scenario.title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = LeafSoftBg
                    ) {
                        Text(
                            text = scenario.hskLevel,
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = OceanDeepNav,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = LightSlate
                    ) {
                        Text(
                            text = scenario.category,
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SlateGray,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }

                    if (isCompleted) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selesai",
                                tint = LeafGreen,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Selesai",
                                fontFamily = NunitoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = LeafGreen
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = scenario.title,
                    fontFamily = NunitoFontFamily,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DeepNavy,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "${scenario.titleHanzi} • ${scenario.titlePinyin}",
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SlateGray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${scenario.turns.size} Giliran Dialog • +${scenario.xpReward} XP",
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = OceanDeepNav
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Mulai Dialog",
                        tint = OceanAccent,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ImmersionRoleplayDetailView(
    scenario: ImmersionScenario,
    alreadyCompleted: Boolean,
    onSpeak: (String) -> Unit,
    onCompleteScenario: () -> Boolean,
    onBack: () -> Unit
) {
    var showPinyin by rememberSaveable(scenario.id) { mutableStateOf(true) }
    var showTranslation by rememberSaveable(scenario.id) { mutableStateOf(true) }

    var currentTurnIndex by remember(scenario.id) { mutableIntStateOf(0) }
    var selectedChoiceId by remember(scenario.id, currentTurnIndex) { mutableStateOf<String?>(null) }
    var isCurrentTurnSolved by remember(scenario.id, currentTurnIndex) { mutableStateOf(false) }
    var feedbackText by remember(scenario.id, currentTurnIndex) { mutableStateOf<String?>(null) }
    var feedbackIsPositive by remember(scenario.id, currentTurnIndex) { mutableStateOf(false) }

    var isScenarioFinished by remember(scenario.id) { mutableStateOf(false) }
    var earnedXpThisRun by remember(scenario.id) { mutableIntStateOf(0) }

    val chatHistory = remember(scenario.id) {
        val firstTurn = scenario.turns.first()
        mutableStateListOf(
            ChatEntry(
                id = "${firstTurn.id}_speaker",
                isLearner = false,
                speakerLabel = firstTurn.speakerName,
                hanzi = firstTurn.speakerHanzi,
                pinyin = firstTurn.speakerPinyin,
                translation = firstTurn.speakerTranslation
            )
        )
    }

    val listState = rememberLazyListState()
    LaunchedEffect(chatHistory.size, isScenarioFinished) {
        if (chatHistory.isNotEmpty()) {
            listState.animateScrollToItem(chatHistory.size - 1)
        }
    }

    val currentTurn = scenario.turns.getOrNull(currentTurnIndex)
    val completedTurnsCount = if (isScenarioFinished) scenario.turns.size else currentTurnIndex + (if (isCurrentTurnSolved) 1 else 0)
    val turnProgress = completedTurnsCount.toFloat() / scenario.turns.size.coerceAtLeast(1).toFloat()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        // Top Header Bar with Back + Pinyin/Arti Toggles
        Surface(
            color = BotanicalSurface.copy(alpha = 0.96f),
            shadowElevation = 3.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(OceanSoftBg)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = OceanDeepNav,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = scenario.title,
                            fontFamily = NunitoFontFamily,
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${scenario.hskLevel} • ${scenario.setting}",
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SlateGray,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    TogglePill(
                        label = "Pinyin",
                        active = showPinyin,
                        onClick = { showPinyin = !showPinyin }
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    TogglePill(
                        label = "Arti",
                        active = showTranslation,
                        onClick = { showTranslation = !showTranslation }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Turn progress bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(OceanSoftBg)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(turnProgress.coerceIn(0f, 1f))
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(999.dp))
                                .background(OceanAccent)
                        )
                    }
                    Text(
                        text = "$completedTurnsCount/${scenario.turns.size}",
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = OceanDeepNav
                    )
                }
            }
        }

        // Chat Transcript Area
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(chatHistory, key = { it.id }) { entry ->
                DialogueChatBubble(
                    entry = entry,
                    showPinyin = showPinyin,
                    showTranslation = showTranslation,
                    onSpeak = { onSpeak(entry.hanzi) }
                )
            }

            if (isScenarioFinished) {
                item(key = "scenario_complete_card") {
                    ScenarioCompletionCard(
                        scenario = scenario,
                        earnedXp = earnedXpThisRun,
                        alreadyCompletedBefore = alreadyCompleted && earnedXpThisRun == 0,
                        onReplay = {
                            currentTurnIndex = 0
                            selectedChoiceId = null
                            isCurrentTurnSolved = false
                            feedbackText = null
                            feedbackIsPositive = false
                            isScenarioFinished = false
                            earnedXpThisRun = 0
                            chatHistory.clear()
                            val first = scenario.turns.first()
                            chatHistory.add(
                                ChatEntry(
                                    id = "${first.id}_speaker_replay_${System.currentTimeMillis()}",
                                    isLearner = false,
                                    speakerLabel = first.speakerName,
                                    hanzi = first.speakerHanzi,
                                    pinyin = first.speakerPinyin,
                                    translation = first.speakerTranslation
                                )
                            )
                        },
                        onBackToList = onBack
                    )
                }
            }
        }

        // Interactive Roleplay Choice Panel (docked cleanly above floating navbar)
        if (!isScenarioFinished && currentTurn != null) {
            Surface(
                color = BotanicalSurface,
                shadowElevation = 10.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                border = BorderStroke(1.dp, OceanNavBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 106.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Giliran Kamu • ${currentTurn.learnerPrompt}",
                        fontFamily = NunitoFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = OceanDeepNav
                    )

                    currentTurn.choices.forEach { choice ->
                        val isPicked = selectedChoiceId == choice.id
                        val borderColor = when {
                            isPicked && choice.isCorrect -> LeafGreen
                            isPicked && !choice.isCorrect -> RubyCoral
                            else -> BotanicalBorder
                        }
                        val cardBg = when {
                            isPicked && choice.isCorrect -> LeafSoftBg
                            isPicked && !choice.isCorrect -> SoftRuby
                            else -> BotanicalCanvas
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = cardBg,
                            border = BorderStroke(if (isPicked) 1.6.dp else 1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isCurrentTurnSolved) {
                                    selectedChoiceId = choice.id
                                    feedbackText = choice.feedback
                                    feedbackIsPositive = choice.isCorrect
                                    onSpeak(choice.hanzi)
                                    if (choice.isCorrect) {
                                        isCurrentTurnSolved = true
                                        chatHistory.add(
                                            ChatEntry(
                                                id = "${currentTurn.id}_learner_${choice.id}",
                                                isLearner = true,
                                                speakerLabel = "Kamu (Pelajar)",
                                                hanzi = choice.hanzi,
                                                pinyin = choice.pinyin,
                                                translation = choice.translation
                                            )
                                        )
                                    }
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = choice.hanzi,
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy
                                    )
                                    if (showPinyin) {
                                        Text(
                                            text = choice.pinyin,
                                            fontFamily = NunitoFontFamily,
                                            fontSize = 12.sp,
                                            color = SlateGray
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                IconButton(
                                    onClick = { onSpeak(choice.hanzi) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color.White)
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_comm_speak),
                                        contentDescription = "Putar Audio",
                                        tint = ForestBanner,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = feedbackText != null) {
                        val msg = feedbackText.orEmpty()
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (feedbackIsPositive) LeafSoftBg else SoftRuby,
                            border = BorderStroke(
                                1.dp,
                                if (feedbackIsPositive) LeafSoftBorder else RubyCoral.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = msg,
                                fontFamily = NunitoFontFamily,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (feedbackIsPositive) ForestBanner else PastelPinkText,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }

                    if (isCurrentTurnSolved) {
                        val isLastTurn = currentTurnIndex >= scenario.turns.lastIndex
                        Button(
                            onClick = {
                                if (isLastTurn) {
                                    val firstTime = onCompleteScenario()
                                    earnedXpThisRun = if (firstTime) scenario.xpReward else 0
                                    isScenarioFinished = true
                                } else {
                                    val nextIdx = currentTurnIndex + 1
                                    val nextTurn = scenario.turns[nextIdx]
                                    currentTurnIndex = nextIdx
                                    selectedChoiceId = null
                                    isCurrentTurnSolved = false
                                    feedbackText = null
                                    feedbackIsPositive = false
                                    chatHistory.add(
                                        ChatEntry(
                                            id = "${nextTurn.id}_speaker",
                                            isLearner = false,
                                            speakerLabel = nextTurn.speakerName,
                                            hanzi = nextTurn.speakerHanzi,
                                            pinyin = nextTurn.speakerPinyin,
                                            translation = nextTurn.speakerTranslation
                                        )
                                    )
                                    onSpeak(nextTurn.speakerHanzi)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LeafGreen,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Text(
                                text = if (isLastTurn) "SELESAIKAN DIALOG" else "LANJUTKAN PERCAKAPAN",
                                fontFamily = NunitoFontFamily,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TogglePill(
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = if (active) ForestBanner else LightSlate,
        border = BorderStroke(1.dp, if (active) ForestBanner else BotanicalBorder),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            fontFamily = NunitoFontFamily,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = if (active) Color.White else SlateGray,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun DialogueChatBubble(
    entry: ChatEntry,
    showPinyin: Boolean,
    showTranslation: Boolean,
    onSpeak: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (entry.isLearner) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (entry.isLearner) 18.dp else 4.dp,
                bottomEnd = if (entry.isLearner) 4.dp else 18.dp
            ),
            color = if (entry.isLearner) LeafSoftBg else BotanicalSurface,
            border = BorderStroke(
                width = 1.dp,
                color = if (entry.isLearner) LeafSoftBorder else BotanicalBorder
            ),
            shadowElevation = 2.dp,
            modifier = Modifier.widthIn(max = 310.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = entry.speakerLabel,
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (entry.isLearner) LeafGreenRim else ForestBanner
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = CircleShape,
                        color = if (entry.isLearner) Color.White else LeafSoftBg,
                        modifier = Modifier
                            .size(28.dp)
                            .clickable(onClick = onSpeak)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_comm_speak),
                                contentDescription = "Putar Suara",
                                tint = ForestBanner,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = entry.hanzi,
                    fontFamily = NunitoFontFamily,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = DeepNavy,
                    lineHeight = 23.sp
                )

                if (showPinyin) {
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = entry.pinyin,
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SlateGray,
                        lineHeight = 17.sp
                    )
                }

                if (showTranslation) {
                    Spacer(modifier = Modifier.height(5.dp))
                    HorizontalDivider(
                        color = BotanicalBorder.copy(alpha = 0.7f),
                        thickness = 0.8.dp
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = entry.translation,
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = ForestRich,
                        lineHeight = 17.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ScenarioCompletionCard(
    scenario: ImmersionScenario,
    earnedXp: Int,
    alreadyCompletedBefore: Boolean,
    onReplay: () -> Unit,
    onBackToList: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = BotanicalSurface,
        border = BorderStroke(1.5.dp, LeafSoftBorder),
        shadowElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 108.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = CircleShape,
                color = LeafSoftBg,
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selesai",
                        tint = LeafGreen,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Skenario Imersi Selesai!",
                fontFamily = NunitoFontFamily,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                color = OceanDeepNav
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (earnedXp > 0) {
                    "Hebat! Kamu mendapatkan +$earnedXp XP Imersi dari skenario ${scenario.title}."
                } else if (alreadyCompletedBefore) {
                    "Latihan ulang selesai! Skenario ${scenario.title} sudah tersimpan selesai."
                } else {
                    "Kamu berhasil menuntaskan seluruh dialog ${scenario.title}."
                },
                fontFamily = NunitoFontFamily,
                fontSize = 13.sp,
                color = SlateGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReplay,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.2.dp, ForestBanner),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Ulangi",
                        tint = ForestBanner,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Ulangi",
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = OceanDeepNav
                    )
                }

                Button(
                    onClick = onBackToList,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LeafGreen,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                ) {
                    Text(
                        text = "Skenario Lain",
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}
