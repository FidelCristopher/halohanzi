package com.example.chineselearning.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import com.example.chineselearning.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.components.CleanAwningPromptCard
import com.example.chineselearning.ui.components.CobaltBlue
import com.example.chineselearning.ui.components.HaloOrange
import com.example.chineselearning.ui.components.HaloTeal
import com.example.chineselearning.ui.components.HaloHanziAnswerBadge
import com.example.chineselearning.ui.components.HaloHanziExerciseProgressBar
import com.example.chineselearning.ui.components.HaloHanziMotionSpecs
import com.example.chineselearning.ui.components.HaloHanziOptionSparkle
import com.example.chineselearning.ui.components.InkDark
import com.example.chineselearning.ui.components.LavenderCanvas
import com.example.chineselearning.ui.components.MascotYellow
import com.example.chineselearning.ui.components.PastelPink
import com.example.chineselearning.ui.components.PathRibbonLavender
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.components.shake
import com.example.chineselearning.ui.theme.*
import android.content.Context
import android.os.Build
import android.os.SystemClock
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import com.example.chineselearning.audio.SoundFxManager
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.Word
import com.example.chineselearning.data.model.orderedPedagogically
import com.example.chineselearning.data.repository.WordTranslationLookup
import com.example.chineselearning.ui.components.LongPressTranslatableWrapper
import com.example.chineselearning.ui.components.PinyinSyllableSplitter
import com.example.chineselearning.ui.components.TranslatableIndonesianSentence
import com.example.chineselearning.ui.components.TranslatableIndonesianWord
import java.util.Locale
import kotlin.math.roundToInt
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Rule 21: Deterministic derangement shuffle for MATCH_PAIRS so no right-column item
// ever sits directly beside its own left-column partner (right[i].id != left[i].id).
fun derangeMatchPairs(pairs: List<MatchPairItem>, seed: Int): List<MatchPairItem> {
    if (pairs.size <= 1) return pairs
    val rng = kotlin.random.Random(seed)
    val result = pairs.toMutableList()
    // Sattolo's algorithm produces a deterministic cyclic derangement in O(n)
    for (i in result.lastIndex downTo 1) {
        val j = rng.nextInt(i) // strictly < i
        val tmp = result[i]
        result[i] = result[j]
        result[j] = tmp
    }
    if (result.indices.any { i -> result[i].id == pairs[i].id }) {
        return pairs.drop(1) + pairs.first()
    }
    return result
}

// Rule 18: Sticky snapshot for the bottom feedback banner so dismissing a correct
// answer never recomposes as red/wrong during AnimatedContent exit transition.
private data class AnswerFeedbackSnapshot(
    val isCorrect: Boolean = true,
    val headerTitle: String = "",
    val exerciseId: String = "",
    val targetHanzi: String = "",
    val targetPinyin: String = "",
    val targetTranslation: String = "",
    val audioToSpeak: String = "",
    val pulseCount: Int = 0
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonExerciseScreen(
    lesson: Lesson,
    partNumber: Int = 1,
    ttsManager: TtsManager?,
    onFinish: () -> Unit,
    onBackClick: () -> Unit
) {
    val startTimeMs = remember { SystemClock.elapsedRealtime() }
    var durationSecondsOnComplete by remember { mutableStateOf(0) }

    val mainExercises = remember(lesson, partNumber) {
        lesson.getExercisesForPart(partNumber).orderedPedagogically()
    }
    val activeChapterWords = remember(lesson.id) {
        val unitWords = LearningRepository.units
            .firstOrNull { unit -> unit.lessons.any { it.id == lesson.id } }
            ?.lessons
            ?.flatMap { it.newWords }
            .orEmpty()
        (lesson.newWords + unitWords).distinctBy { it.hanzi.trim() }
    }
    val wrongExercises = remember { mutableStateListOf<Exercise>() }
    var isReviewMode by remember { mutableStateOf(false) }
    var currentExerciseIdx by remember { mutableStateOf(0) }
    var currentReviewIdx by remember { mutableStateOf(0) }

    // Evaluasi akurasi percobaan pertama
    var firstAttemptCorrectCount by remember { mutableStateOf(0) }
    val answeredExerciseIds = remember { mutableStateListOf<String>() }

    val exercise = if (!isReviewMode) {
        mainExercises.getOrNull(currentExerciseIdx)
    } else {
        wrongExercises.getOrNull(currentReviewIdx)
    }
    val totalExercises = if (!isReviewMode) mainExercises.size else wrongExercises.size
    val isLastExercise = if (!isReviewMode) {
        currentExerciseIdx >= mainExercises.size - 1
    } else {
        currentReviewIdx >= wrongExercises.size - 1
    }

    // State per exercise
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var selectedPictureId by remember { mutableStateOf<String?>(null) }
    var selectedChips by remember { mutableStateOf<List<String>>(emptyList()) }

    // State for Match Pairs
    var selectedLeftPairId by remember { mutableStateOf<String?>(null) }
    var selectedRightPairId by remember { mutableStateOf<String?>(null) }
    var matchedPairIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var lastMatchedPairId by remember(exercise?.id) { mutableStateOf<String?>(null) }
    var wrongLeftPairId by remember(exercise?.id) { mutableStateOf<String?>(null) }
    var wrongRightPairId by remember(exercise?.id) { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()
    val hapticFeedback = LocalHapticFeedback.current
    var shuffledRightPairs by remember(exercise?.id) {
        val currEx = exercise
        val pairs = currEx?.matchPairs ?: emptyList()
        val deranged = derangeMatchPairs(pairs, currEx?.id?.hashCode() ?: 0)
        mutableStateOf(deranged)
    }

    // Submission and Feedback state
    var isSubmitted by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var displayedFeedback by remember { mutableStateOf(AnswerFeedbackSnapshot()) }
    var comboCount by remember { mutableStateOf(0) }
    var correctPulseCount by remember { mutableIntStateOf(0) }
    var isLessonCompleted by remember { mutableStateOf(false) }
    var typedPinyin by remember(exercise?.id) { mutableStateOf("") }
    var lastSubmitTimeMs by remember { mutableLongStateOf(0L) }
    var lastAdvanceTimeMs by remember { mutableLongStateOf(0L) }

    LaunchedEffect(exercise?.id) {
        val ex = exercise
        if (ex != null && (ex.title == "Apa yang Anda dengar?" || ex.title.startsWith("Dengarkan")) && ex.audioToSpeak.isNotBlank()) {
            delay(300)
            ttsManager?.speak(ex.audioToSpeak)
        }
    }

    // Check if user has selected an answer to enable "PERIKSA"
    val canCheck = when (exercise?.type) {
        ExerciseType.PICTURE_CHOICE -> selectedPictureId != null
        ExerciseType.FILL_BLANK -> selectedOption != null
        ExerciseType.SENTENCE_CHOICE -> selectedOption != null
        ExerciseType.SENTENCE_BUILDER -> {
            if (exercise.correctAnswer.contains(",")) {
                val expectedCount = exercise.correctAnswer.split(",").size
                selectedChips.size >= expectedCount
            } else {
                selectedChips.isNotEmpty()
            }
        }
        ExerciseType.MATCH_PAIRS -> matchedPairIds.size == (exercise.matchPairs.size)
        ExerciseType.PINYIN_KEYBOARD -> typedPinyin.isNotBlank()
        ExerciseType.DIALOGUE_COMPLETE,
        ExerciseType.IMAGE_SENTENCE_COMPLETE -> {
            if (exercise.correctAnswer.contains(",")) {
                val expectedCount = exercise.correctAnswer.split(",").size
                selectedChips.size >= expectedCount
            } else {
                selectedChips.isNotEmpty()
            }
        }
        null -> false
    }

    fun submitAnswer() {
        if (!canCheck || isSubmitted || exercise == null) return
        val answerIsCorrect = when (exercise.type) {
            ExerciseType.PICTURE_CHOICE -> {
                val opt = exercise.pictureOptions.find { it.id == selectedPictureId }
                opt?.isCorrect == true
            }
            ExerciseType.FILL_BLANK -> selectedOption == exercise.correctAnswer
            ExerciseType.SENTENCE_CHOICE -> selectedOption == exercise.correctAnswer
            ExerciseType.SENTENCE_BUILDER,
            ExerciseType.DIALOGUE_COMPLETE,
            ExerciseType.IMAGE_SENTENCE_COMPLETE -> {
                val selectedClean = selectedChips.map { it.substringBefore(":") }.joinToString(",")
                selectedClean == exercise.correctAnswer
            }
            ExerciseType.MATCH_PAIRS -> matchedPairIds.size == exercise.matchPairs.size
            ExerciseType.PINYIN_KEYBOARD -> typedPinyin.trim().lowercase() == exercise.correctAnswer.trim().lowercase()
        }

        if (answerIsCorrect) {
            comboCount++
            correctPulseCount++
            SoundFxManager.playCorrect()
            if (exercise.audioToSpeak.isNotBlank()) {
                ttsManager?.speak(exercise.audioToSpeak)
            }
        } else {
            comboCount = 0
            SoundFxManager.playIncorrect()
            hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
            // Simpan ke daftar review salah jika belum ada
            if (!isReviewMode) {
                if (wrongExercises.none { it.id == exercise.id }) {
                    wrongExercises.add(exercise)
                }
            } else {
                // Dalam mode review jika masih salah, pastikan tetap berada di antrean
                if (!wrongExercises.drop(currentReviewIdx + 1).any { it.id == exercise.id }) {
                    wrongExercises.add(exercise)
                }
            }
        }

        // Snapshot feedback state BEFORE flipping isSubmitted = true (Rule 18).
        // Never cleared in resetExerciseState() so exit animation stays visually stable.
        val feedbackTitle = if (answerIsCorrect) {
            if (exercise.id == "u1_l5_p1_q2") "Bagus!" else if (comboCount > 2) "Mantap!" else "Luar biasa!"
        } else {
            "Belum tepat!"
        }
        displayedFeedback = AnswerFeedbackSnapshot(
            isCorrect = answerIsCorrect,
            headerTitle = feedbackTitle,
            exerciseId = exercise.id,
            targetHanzi = exercise.targetHanzi,
            targetPinyin = exercise.targetPinyin,
            targetTranslation = exercise.targetTranslation,
            audioToSpeak = exercise.audioToSpeak,
            pulseCount = correctPulseCount
        )
        isCorrect = answerIsCorrect
        lastSubmitTimeMs = SystemClock.elapsedRealtime()
        isSubmitted = true

        // Catat akurasi percobaan pertama (hanya di ronde utama)
        if (!isReviewMode && !answeredExerciseIds.contains(exercise.id)) {
            answeredExerciseIds.add(exercise.id)
            if (answerIsCorrect) {
                firstAttemptCorrectCount++
            }
        }
    }

    fun resetExerciseState() {
        selectedOption = null
        selectedPictureId = null
        selectedChips = emptyList()
        selectedLeftPairId = null
        selectedRightPairId = null
        matchedPairIds = emptySet()
        lastMatchedPairId = null
        wrongLeftPairId = null
        wrongRightPairId = null
        isSubmitted = false
        isCorrect = false
        typedPinyin = ""
    }

    fun nextExercise(requireSubmitted: Boolean = true) {
        val now = SystemClock.elapsedRealtime()
        // Guard 1: Prevent double-advance when tapping LANJUTKAN during exit animation
        if (requireSubmitted && !isSubmitted) return
        // Guard 2: Prevent rapid spam-clicks on PERIKSA from immediately firing LANJUTKAN
        if (requireSubmitted && (now - lastSubmitTimeMs) < 350L) return
        // Guard 3: Global debounce across all exercise types (including MATCH_PAIRS)
        if ((now - lastAdvanceTimeMs) < 350L) return
        lastAdvanceTimeMs = now

        if (!isReviewMode) {
            if (currentExerciseIdx >= mainExercises.size - 1) {
                // Bab utama selesai: periksa apakah ada soal yang perlu di-review
                if (wrongExercises.isNotEmpty()) {
                    isReviewMode = true
                    currentReviewIdx = 0
                    resetExerciseState()
                } else {
                    val elapsedMs = SystemClock.elapsedRealtime() - startTimeMs
                    durationSecondsOnComplete = ((elapsedMs / 1000L).coerceAtLeast(1L)).toInt()
                    isLessonCompleted = true
                }
            } else {
                currentExerciseIdx++
                resetExerciseState()
            }
        } else {
            // Mode Review pengulangan
            if (currentReviewIdx >= wrongExercises.size - 1) {
                // Seluruh soal salah telah diperbaiki
                val elapsedMs = SystemClock.elapsedRealtime() - startTimeMs
                durationSecondsOnComplete = ((elapsedMs / 1000L).coerceAtLeast(1L)).toInt()
                isLessonCompleted = true
            } else {
                currentReviewIdx++
                resetExerciseState()
            }
        }
    }

    // Hitung akurasi riil dari percobaan pertama
    val realAccuracyPercent = remember(firstAttemptCorrectCount, mainExercises.size) {
        if (mainExercises.isNotEmpty()) {
            ((firstAttemptCorrectCount.toFloat() / mainExercises.size.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        } else 100
    }

    // CELEBRATION SCREEN
    if (isLessonCompleted) {
        val finalSeconds = if (durationSecondsOnComplete > 0) {
            durationSecondsOnComplete
        } else {
            ((SystemClock.elapsedRealtime() - startTimeMs) / 1000L).coerceAtLeast(1L).toInt()
        }
        LessonCelebrationScreen(
            comboCount = comboCount,
            accuracyPercent = realAccuracyPercent,
            durationSeconds = finalSeconds,
            onContinue = onFinish
        )
        return
    }

    if (exercise == null) {
        onFinish()
        return
    }

    // Animated smooth progress bar dengan tween halus
    val targetProgress = if (!isReviewMode) {
        ((currentExerciseIdx + 1).toFloat() / mainExercises.size.toFloat()).coerceIn(0f, 1f)
    } else {
        val totalCombined = mainExercises.size + wrongExercises.size
        val currentCombined = mainExercises.size + currentReviewIdx + 1
        (currentCombined.toFloat() / totalCombined.toFloat()).coerceIn(0f, 1f)
    }

    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "progressBar"
    )

    // Transisi halus: Hijau saat awal (LeafGreen), beralih ke Oren/Api saat streak >= 3
    val streakFireTransition by animateFloatAsState(
        targetValue = if (comboCount >= 3) 1f else 0f,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "streakFireTransition"
    )

    // Pop scale animation for checkmark on correct answer
    val checkmarkScale by animateFloatAsState(
        targetValue = if (isSubmitted && isCorrect) 1.15f else 0.8f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "checkmarkPop"
    )

    Scaffold(
        containerColor = LavenderCanvas,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LavenderCanvas)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                // Clean 1-to-1 reference.webp top bar: Circular White X | Cobalt Progress + Tilted Yellow Combo | Pink Heart
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = BorderStroke(1.dp, PathRibbonLavender),
                        modifier = Modifier
                            .size(38.dp)
                            .bouncyClick { onBackClick() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Tutup",
                                tint = InkDark,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White)
                                    .border(1.dp, PathRibbonLavender, RoundedCornerShape(8.dp))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(animatedProgress.coerceIn(0.05f, 1f))
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(CobaltBlue)
                                )
                            }
                            if (comboCount >= 2 || isReviewMode) {
                                val comboShakeX = remember { Animatable(0f) }
                                val comboShakeRot = remember { Animatable(-2f) }
                                val comboPopScale = remember { Animatable(1f) }
                                val haptic = LocalHapticFeedback.current
                                val ctx = LocalContext.current

                                LaunchedEffect(comboCount) {
                                    if (comboCount >= 2 && !isReviewMode) {
                                        // 1. Subtle crisp single-pulse haptic (35ms, amplitude 140)
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        runCatching {
                                            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                                                (ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
                                            } else {
                                                @Suppress("DEPRECATION")
                                                ctx.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                                            }
                                            if (vibrator != null && vibrator.hasVibrator()) {
                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                                    vibrator.vibrate(VibrationEffect.createOneShot(35L, 140))
                                                } else {
                                                    @Suppress("DEPRECATION")
                                                    vibrator.vibrate(35L)
                                                }
                                            }
                                        }

                                        // 2. Crisp modern pop-scale + subtle 4-step shake
                                        launch {
                                            comboPopScale.snapTo(0.90f)
                                            comboPopScale.animateTo(1.12f, tween(95))
                                            comboPopScale.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = 420f))
                                        }
                                        launch {
                                            val shakeSteps = listOf(
                                                6f to -5f,
                                                -5f to 2f,
                                                3f to -3f,
                                                0f to -2f
                                            )
                                            shakeSteps.forEach { (tx, rot) ->
                                                launch { comboShakeX.animateTo(tx, tween(45)) }
                                                comboShakeRot.animateTo(rot, tween(45))
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MascotYellow,
                                    shadowElevation = 3.dp,
                                    modifier = Modifier.graphicsLayer {
                                        translationX = comboShakeX.value
                                        rotationZ = comboShakeRot.value
                                        scaleX = comboPopScale.value
                                        scaleY = comboPopScale.value
                                    }
                                ) {
                                    Text(
                                        text = if (isReviewMode) "Perbaikan" else "$comboCount berturut-turut!",
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = InkDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        bottomBar = {
            // Smooth, non-bouncy bottom bar / feedback sheet transition.
            // Uses sticky `displayedFeedback` snapshot (Rule 18) so exit animation never flashes red.
            AnimatedContent(
                targetState = isSubmitted,
                transitionSpec = {
                    (fadeIn(animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)) togetherWith
                        fadeOut(animationSpec = tween(durationMillis = 140, easing = FastOutSlowInEasing)))
                        .using(SizeTransform(clip = false))
                },
                label = "answerFeedbackSheetTransition"
            ) { submitted ->
                val feedbackIsCorrect = displayedFeedback.isCorrect
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shake(submitted && !feedbackIsCorrect)
                        .background(
                            when {
                                submitted && feedbackIsCorrect -> LeafSoftBg
                                submitted && !feedbackIsCorrect -> Color(0xFFFFEEEE)
                                else -> MaterialTheme.colorScheme.surface
                            }
                        )
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    if (submitted) {
                        // Result Header (Luar biasa! / Mantap!)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                HaloHanziAnswerBadge(
                                    isCorrect = feedbackIsCorrect,
                                    triggerKey = "${displayedFeedback.exerciseId}_${submitted}_${displayedFeedback.pulseCount}"
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = displayedFeedback.headerTitle,
                                    fontFamily = AppFontFamily,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (feedbackIsCorrect) ForestBanner else RubyCoral
                                )
                            }

                        Row {
                            IconButton(onClick = {}) {
                                Icon(imageVector = Icons.Default.Flag, contentDescription = "Lapor", tint = SlateGray)
                            }
                            if (displayedFeedback.audioToSpeak.isNotBlank()) {
                                IconButton(onClick = { ttsManager?.speak(displayedFeedback.audioToSpeak) }) {
                                    Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Dengar", tint = Color(0xFF25B5BD))
                                }
                            }
                        }
                    }

                    // Content Breakdown
                    if (displayedFeedback.exerciseId == "u1_l5_p1_q2") {
                        Spacer(modifier = Modifier.height(6.dp))
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Speaker A
                            Row(verticalAlignment = Alignment.Top) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = LeafSoftBg,
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "A", fontWeight = FontWeight.Bold, color = ForestBanner, fontSize = 13.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(text = "Nǐhǎo,  Bùdí,  nǐ  shì  Yìnní  rén  ma?", fontSize = 13.sp, color = SlateGray)
                                    Text(text = "你好 ， 布迪 ， 你 是 印尼 人 吗？", fontFamily = KaiTiFontFamily, fontSize = 18.sp, color = HanziColor)
                                    Text(text = "Halo, Budi, apakah kamu orang Indonesia?", fontSize = 13.sp, color = SlateGray)
                                }
                            }
                            // Speaker B
                            Row(verticalAlignment = Alignment.Top) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = LeafSoftBg,
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "B", fontWeight = FontWeight.Bold, color = ForestBanner, fontSize = 13.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(text = "Wǒ  shì  Yìnní  rén", fontSize = 13.sp, color = SlateGray)
                                    Text(text = "我是 印尼 人 。", fontFamily = KaiTiFontFamily, fontSize = 18.sp, color = HanziColor)
                                    Text(text = "Saya orang Indonesia.", fontSize = 13.sp, color = SlateGray)
                                }
                            }
                        }
                    } else if (displayedFeedback.targetHanzi.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        AlignedHanziPinyinText(
                            targetHanzi = displayedFeedback.targetHanzi,
                            targetPinyin = displayedFeedback.targetPinyin,
                            hanziFontSize = 28.sp,
                            pinyinFontSize = 16.sp,
                            hanziFontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth(),
                            preferredWords = activeChapterWords,
                            ttsManager = ttsManager,
                            horizontalAlignment = Alignment.CenterHorizontally
                        )
                        if (displayedFeedback.targetTranslation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = displayedFeedback.targetTranslation,
                                fontFamily = AppFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = InkDark,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Bouncy 3D beveled continue button
                    val continueRim = if (feedbackIsCorrect) LeafGreenRim else Color(0xFFC81E45)
                    val continueFace = if (feedbackIsCorrect) LeafGreen else RubyCoral
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .clip(RoundedCornerShape(26.dp))
                            .background(continueRim)
                            .bouncyClick { nextExercise() }
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .background(continueFace),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "LANJUTKAN",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                color = Color.White,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                } else {
                    // Clean 1-to-1 reference.webp dual pill buttons: Lewati (white) & Periksa (Cobalt Blue #4E62EA)
                    val isMatchPairsAllDone = exercise.type == ExerciseType.MATCH_PAIRS && matchedPairIds.size == exercise.matchPairs.size
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(28.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, PathRibbonLavender),
                            shadowElevation = 2.dp,
                            modifier = Modifier
                                .weight(0.42f)
                                .height(52.dp)
                                .bouncyClick { nextExercise(requireSubmitted = false) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "Lewati",
                                    fontFamily = NunitoFontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = InkDark
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(28.dp),
                            color = if (canCheck) CobaltBlue else Color(0xFFDCE0F2),
                            shadowElevation = if (canCheck) 4.dp else 0.dp,
                            modifier = Modifier
                                .weight(0.58f)
                                .height(52.dp)
                                .then(
                                    if (canCheck) {
                                        Modifier.bouncyClick {
                                            if (isMatchPairsAllDone) {
                                                correctPulseCount++
                                                if (!isReviewMode && !answeredExerciseIds.contains(exercise.id)) {
                                                    answeredExerciseIds.add(exercise.id)
                                                    if (wrongExercises.none { it.id == exercise.id }) {
                                                        firstAttemptCorrectCount++
                                                    }
                                                }
                                                nextExercise(requireSubmitted = false)
                                            } else {
                                                submitAnswer()
                                            }
                                        }
                                    } else Modifier
                                )
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = if (exercise.type == ExerciseType.MATCH_PAIRS) "Lanjutkan" else "Periksa",
                                    fontFamily = NunitoFontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.5.sp,
                                    color = if (canCheck) Color.White else MutedSlate
                                )
                            }
                        }
                    }
                }
            }
            }
        }
    ) { innerPadding ->
        val exerciseTransitionKey = "${exercise.id}_${isReviewMode}_$currentReviewIdx"
        AnimatedContent(
            targetState = exerciseTransitionKey,
            transitionSpec = {
                fadeIn(animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing)) togetherWith
                    fadeOut(animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing))
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding(), bottom = 104.dp),
            label = "haloHanziStageExerciseTransition"
        ) { _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Review Banner: 'Mari perbaiki soal yang tadi belum tepat!'
            if (isReviewMode) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFFFFF8E1),
                    border = androidx.compose.foundation.BorderStroke(1.2.dp, Color(0xFFFFD54F)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFFFE082),
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = Color(0xFFE65100),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Mari perbaiki soal yang tadi belum tepat!",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                            Text(
                                text = "Soal ${currentReviewIdx + 1} dari ${wrongExercises.size} yang perlu diulang.",
                                fontSize = 11.sp,
                                color = Color(0xFF8D6E63)
                            )
                        }
                    }
                }
            }

            // Clean Uppercase Subtitle + Big Bold Exercise Instruction Title (1-to-1 reference style, HaloHanzi tone)
            Text(
                text = "BAGIAN $partNumber · ${lesson.title.uppercase()}",
                fontFamily = NunitoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = HaloOrange,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(4.dp))

            // Exercise Title
            if (exercise.title.startsWith("Lengkapi percakapan dengan")) {
                val annotatedTitle = buildAnnotatedString {
                    withStyle(SpanStyle(color = InkDark, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)) {
                        append("Lengkapi percakapan dengan\n")
                    }
                    withStyle(SpanStyle(color = HaloOrange, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)) {
                        append("semua kata")
                    }
                }
                Text(
                    text = annotatedTitle,
                    fontFamily = NunitoFontFamily,
                    lineHeight = 30.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            } else if (exercise.title.startsWith("Buat kalimat menggunakan")) {
                val annotatedTitle = buildAnnotatedString {
                    withStyle(SpanStyle(color = InkDark, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)) {
                        append("Buat kalimat menggunakan\n")
                    }
                    withStyle(SpanStyle(color = HaloOrange, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)) {
                        append("semua kata ")
                    }
                    withStyle(SpanStyle(color = InkDark, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)) {
                        append("berdasarkan\ngambar")
                    }
                }
                Text(
                    text = annotatedTitle,
                    fontFamily = NunitoFontFamily,
                    lineHeight = 30.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            } else if (exercise.title.startsWith("Kamu sudah bekerja")) {
                Text(
                    text = exercise.title,
                    fontFamily = NunitoFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark,
                    lineHeight = 27.sp,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                )
            } else {
                Text(
                    text = exercise.title,
                    fontFamily = NunitoFontFamily,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = InkDark,
                    lineHeight = 30.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // EXERCISE TYPE 1: PILIH GAMBAR YANG BENAR
            if (exercise.type == ExerciseType.PICTURE_CHOICE) {
                // Storybook Awning Prompt Card with RedPandaMascot + Teal Audio Button + Hanzi/Pinyin
                CleanAwningPromptCard(
                    hanzi = exercise.targetHanzi.ifBlank { exercise.audioToSpeak },
                    pinyin = exercise.targetPinyin,
                    onSpeakClick = { ttsManager?.speak(exercise.audioToSpeak) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                // Legacy compact prompt row hidden — replaced cleanly by CleanAwningPromptCard above
                if (false) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HaloTeal)
                            .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Dengarkan",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    AlignedHanziPinyinText(
                        targetHanzi = exercise.targetHanzi,
                        targetPinyin = exercise.targetPinyin,
                        hanziFontSize = 28.sp,
                        pinyinFontSize = 15.sp,
                        hanziFontWeight = FontWeight.Bold,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        preferredWords = activeChapterWords,
                        ttsManager = ttsManager
                    )
                }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // 2x2 Picture Grid with Bouncy feedback
                Column(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val displayedPictureOptions = remember(exercise.id, exercise.pictureOptions) {
                        shufflePictureOptions(exercise.id, exercise.pictureOptions)
                    }
                    val rows = displayedPictureOptions.chunked(2)
                    rows.forEach { rowOptions ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            rowOptions.forEach { opt ->
                                val isSelected = selectedPictureId == opt.id
                                val isTwoOptions = exercise.pictureOptions.size == 2
                                val boxHeight = if (isTwoOptions) 150.dp else 118.dp
                                val isCorrectSelected = isSubmitted && isSelected && opt.isCorrect
                                val isWrongSelected = isSubmitted && isSelected && !opt.isCorrect

                                val cardBorderColor by animateColorAsState(
                                    targetValue = when {
                                        isCorrectSelected -> LeafGreen
                                        isWrongSelected -> RubyCoral
                                        isSelected -> ForestBanner
                                        else -> BotanicalBorder
                                    },
                                    animationSpec = tween(durationMillis = 200),
                                    label = "picCardBorder"
                                )
                                val cardContainerColor by animateColorAsState(
                                    targetValue = when {
                                        isCorrectSelected -> LeafSoftBg
                                        isWrongSelected -> Color(0xFFFFEEEE)
                                        isSelected -> Color(0xFFF4FAEE)
                                        else -> Color.White
                                    },
                                    animationSpec = tween(durationMillis = 200),
                                    label = "picCardBg"
                                )

                                Card(
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(containerColor = cardContainerColor),
                                    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 3.dp else 1.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .shake(isWrongSelected)
                                        .border(
                                            width = if (isSelected) 2.5.dp else 1.2.dp,
                                            color = cardBorderColor,
                                            shape = RoundedCornerShape(18.dp)
                                        )
                                        .bouncyClick {
                                            if (!isSubmitted) {
                                                selectedPictureId = opt.id
                                            }
                                        }
                                ) {
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(boxHeight)
                                                .padding(horizontal = 16.dp, vertical = 12.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (opt.iconRes != 0) {
                                                androidx.compose.foundation.Image(
                                                    painter = painterResource(opt.iconRes),
                                                    contentDescription = opt.label,
                                                    modifier = Modifier.fillMaxSize(),
                                                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                                                )
                                            } else {
                                                Text(text = opt.emoji, fontSize = if (isTwoOptions) 64.sp else 52.sp)
                                            }
                                        }

                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 12.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = opt.label,
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = when {
                                                    isWrongSelected -> RubyCoral
                                                    isCorrectSelected -> ForestBanner
                                                    isSelected -> ForestBanner
                                                    else -> DeepNavy
                                                },
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                    HaloHanziOptionSparkle(
                                        visible = isCorrectSelected,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(6.dp)
                                    )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // EXERCISE TYPE 2: LENGKAPI TERJEMAHAN
            if (exercise.type == ExerciseType.FILL_BLANK) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF25B5BD))
                            .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Dengarkan", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    AlignedHanziPinyinText(
                        targetHanzi = exercise.targetHanzi,
                        targetPinyin = exercise.targetPinyin,
                        hanziFontSize = 26.sp,
                        pinyinFontSize = 15.sp,
                        hanziFontWeight = FontWeight.SemiBold,
                        preferredWords = activeChapterWords,
                        ttsManager = ttsManager
                    )
                }

                Spacer(modifier = Modifier.height(36.dp))

                // Sentence with slot and underline indicator (Rule 17: uniform outer height for exact baseline)
                val parts = exercise.sentenceWithBlank.split("________")
                val prefix = parts.getOrNull(0)?.trim() ?: ""
                val suffix = parts.getOrNull(1)?.trim() ?: ""
                val fillBlankRowHeight = 56.dp
                val prefixWords = remember(prefix) { prefix.split(" ").filter { it.isNotBlank() } }
                val suffixWords = remember(suffix) { suffix.split(" ").filter { it.isNotBlank() } }

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (prefixWords.isNotEmpty()) {
                        prefixWords.forEachIndexed { idx, word ->
                            Box(
                                modifier = Modifier
                                    .height(fillBlankRowHeight)
                                    .padding(bottom = 10.dp),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                TranslatableIndonesianWord(
                                    rawWord = word,
                                    preferredWords = activeChapterWords,
                                    ttsManager = ttsManager,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy,
                                    nextRawWord = prefixWords.getOrNull(idx + 1)
                                )
                            }
                        }
                    }

                    // Blank slot with underline (fixed outer height, bottom-aligned)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier
                            .width(IntrinsicSize.Min)
                            .height(fillBlankRowHeight)
                    ) {
                        if (selectedOption != null) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 1.5.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, BorderGray),
                                modifier = Modifier
                                    .padding(bottom = 6.dp)
                                    .heightIn(min = 44.dp)
                                    .bouncyClick {
                                        if (!isSubmitted) {
                                            selectedOption = null
                                        }
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = selectedOption!!,
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .width(96.dp)
                                    .height(44.dp)
                                    .padding(bottom = 6.dp)
                            )
                        }

                        // Underline indicator
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minWidth = 96.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(1.5.dp))
                        )
                    }

                    if (suffixWords.isNotEmpty()) {
                        suffixWords.forEachIndexed { idx, word ->
                            Box(
                                modifier = Modifier
                                    .height(fillBlankRowHeight)
                                    .padding(bottom = 10.dp),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                TranslatableIndonesianWord(
                                    rawWord = word,
                                    preferredWords = activeChapterWords,
                                    ttsManager = ttsManager,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy,
                                    nextRawWord = suffixWords.getOrNull(idx + 1)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(100.dp))

                // Options Chips with fresh shuffle, FlowRow (0% text truncation!) & dashed-border placeholder when selected
                val displayFillOptions = remember(exercise.id, exercise.options) {
                    if (exercise.options.size > 1) exercise.options.shuffled() else exercise.options
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    displayFillOptions.forEach { opt ->
                        val isSelected = selectedOption == opt
                        if (isSelected) {
                            // Transparent dashed-border slot when selected (no solid gray box!)
                            Box(
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .heightIn(min = 48.dp)
                                    .drawBehind {
                                        drawRoundRect(
                                            color = Color(0xFFCBD5E1),
                                            style = Stroke(
                                                width = 1.5.dp.toPx(),
                                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                                            ),
                                            cornerRadius = CornerRadius(16.dp.toPx())
                                        )
                                    }
                                    .padding(horizontal = 18.dp, vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = opt,
                                    fontFamily = AppFontFamily,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Transparent,
                                    maxLines = 1
                                )
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color.White,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF0ECE6)),
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .heightIn(min = 48.dp)
                                    .shadow(
                                        elevation = 4.dp,
                                        shape = RoundedCornerShape(16.dp),
                                        ambientColor = Color(0x14000000),
                                        spotColor = Color(0x14000000)
                                    )
                                    .bouncyClick {
                                        if (!isSubmitted) {
                                            selectedOption = opt
                                        }
                                    }
                            ) {
                                Box(
                                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = opt,
                                        fontFamily = AppFontFamily,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = InkDark,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // EXERCISE TYPE 3: PILIH TERJEMAHAN YANG BENAR
            if (exercise.type == ExerciseType.SENTENCE_CHOICE) {
                val optionsContainMandarin = remember(exercise.id, exercise.options) {
                    exercise.options.any { opt -> opt.any { ch -> ch in '\u4E00'..'\u9FFF' } }
                }
                val isIndonesianToMandarinChoice = optionsContainMandarin &&
                    exercise.targetTranslation.isNotBlank() &&
                    !exercise.title.startsWith("Dengarkan") &&
                    exercise.title != "Selesaikan percakapan" &&
                    exercise.title != "Pilih kalimat yang benar untuk melengkapi dialog" &&
                    exercise.dialogueSpeakerText.isBlank()
                val displaySentenceOptions = remember(exercise.id, exercise.options) {
                    if (exercise.options.size > 1) {
                        val sh = exercise.options.shuffled()
                        if (sh == exercise.options) sh.drop(1) + sh.first() else sh
                    } else {
                        exercise.options
                    }
                }

                if (exercise.illustrationRes != 0) {
                    val isListeningVideo = exercise.title.startsWith("Dengarkan")
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, OceanNavBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(if (isListeningVideo) 260.dp else 200.dp)
                            .padding(bottom = 16.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = painterResource(exercise.illustrationRes),
                                contentDescription = "Prompt illustration",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(
                                        start = 16.dp,
                                        end = 16.dp,
                                        top = 12.dp,
                                        bottom = if (isListeningVideo) 76.dp else 12.dp
                                    )
                            )
                            if (isListeningVideo && exercise.audioToSpeak.isNotBlank()) {
                                Row(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(bottom = 16.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(CircleShape)
                                            .background(LeafGreen)
                                            .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White, modifier = Modifier.size(28.dp))
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(CircleShape)
                                            .background(LeafSoftBg)
                                            .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(painter = painterResource(R.drawable.ic_snail), contentDescription = "Slow", tint = LeafGreenRim, modifier = Modifier.size(24.dp))
                                    }
                                }
                            }
                        }
                    }
                } else if (exercise.targetHanzi.isNotBlank() && !isIndonesianToMandarinChoice) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (exercise.audioToSpeak.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF25B5BD))
                                    .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Dengarkan", tint = Color.White)
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                        AlignedHanziPinyinText(
                            targetHanzi = exercise.targetHanzi,
                            targetPinyin = exercise.targetPinyin,
                            hanziFontSize = 26.sp,
                            pinyinFontSize = 15.sp,
                            hanziFontWeight = FontWeight.SemiBold,
                            preferredWords = activeChapterWords,
                            ttsManager = ttsManager
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))
                } else if (exercise.title.startsWith("Dengarkan rekaman")) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp, bottom = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFF25B5BD))
                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Audio", tint = Color.White, modifier = Modifier.size(28.dp))
                        }
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(LeafSoftBg)
                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(painter = painterResource(R.drawable.ic_snail), contentDescription = "Slow audio", tint = LeafGreenRim, modifier = Modifier.size(28.dp))
                        }
                    }

                    if (exercise.targetTranslation.isNotBlank()) {
                        TranslatableIndonesianSentence(
                            text = exercise.targetTranslation,
                            preferredWords = activeChapterWords,
                            ttsManager = ttsManager,
                            exerciseContext = exercise,
                            fontSize = 19.sp,
                            color = DeepNavy,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
                        )
                    }
                } else if (exercise.title == "Selesaikan percakapan" || exercise.title == "Pilih kalimat yang benar untuk melengkapi dialog") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (exercise.id == "u1_l5_p1_q2") {
                            // Speaker A: Avatar + Audio Waveform
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFFFD54F),
                                    modifier = Modifier.size(46.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "😊", fontSize = 26.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 1.dp
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(LeafGreen)
                                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White, modifier = Modifier.size(24.dp))
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 4.dp)
                                        ) {
                                            listOf(6, 12, 18, 24, 16, 20, 26, 14, 22, 18, 10, 16, 8).forEach { barHeight ->
                                                Box(
                                                    modifier = Modifier
                                                        .width(3.dp)
                                                        .height(barHeight.dp)
                                                        .background(LeafGreen, shape = RoundedCornerShape(1.5.dp))
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(LeafSoftBg)
                                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(painter = painterResource(R.drawable.ic_snail), contentDescription = "Slow audio", tint = LeafGreenRim, modifier = Modifier.size(22.dp))
                                        }
                                    }
                                }
                            }

                            // Speaker B: Bubble on right
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 1.dp,
                                    modifier = Modifier.defaultMinSize(minWidth = 140.dp, minHeight = 48.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (selectedOption != null) {
                                            val pinyin = selectedOption!!.substringBefore("\n")
                                            val hanzi = selectedOption!!.substringAfter("\n")
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                if (pinyin.isNotBlank()) Text(text = pinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                                Text(text = hanzi, fontFamily = KaiTiFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = DeepNavy, textAlign = TextAlign.Center)
                                            }
                                        } else {
                                            Box(
                                                modifier = Modifier
                                                    .width(120.dp)
                                                    .height(2.dp)
                                                    .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(1.dp))
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = CircleShape,
                                    color = LeafSoftBg,
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, tint = Color(0xFF25B5BD), modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        } else if (exercise.dialogueBlankIsFirst) {
                            // Top: User response slot (Speaker A, left)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFFFD54F),
                                    modifier = Modifier.size(46.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(painter = painterResource(R.drawable.ic_person_saya), contentDescription = null, tint = Color.Unspecified, modifier = Modifier.size(30.dp))
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    shape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 1.dp,
                                    modifier = Modifier.weight(1f, fill = false)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .defaultMinSize(minWidth = 140.dp, minHeight = 48.dp)
                                            .padding(horizontal = 16.dp, vertical = 10.dp),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        if (selectedOption != null) {
                                            val pinyin = selectedOption!!.substringBefore("\n")
                                            val hanzi = selectedOption!!.substringAfter("\n")
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                if (pinyin.isNotBlank()) Text(text = pinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                                Text(text = hanzi, fontFamily = KaiTiFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = DeepNavy, textAlign = TextAlign.Center)
                                            }
                                        } else {
                                            Box(
                                                modifier = Modifier
                                                    .width(120.dp)
                                                    .height(2.5.dp)
                                                    .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                                            )
                                        }
                                    }
                                }
                            }

                            // Bottom: Response from Speaker B (right)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 1.dp
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            if (exercise.dialogueSpeakerPinyin.isNotBlank()) {
                                                Text(text = exercise.dialogueSpeakerPinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                            }
                                            Text(text = exercise.dialogueSpeakerText, fontFamily = KaiTiFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = DeepNavy, textAlign = TextAlign.Center)
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(CircleShape)
                                                .background(Color(0xFF25B5BD))
                                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Audio", tint = Color.White, modifier = Modifier.size(20.dp))
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFFFCC80),
                                    modifier = Modifier.size(46.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(painter = painterResource(R.drawable.ic_person_murid), contentDescription = null, tint = Color.Unspecified, modifier = Modifier.size(30.dp))
                                    }
                                }
                            }
                        } else {
                            // Top: Speaker A with video thumbnail
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                if (exercise.dialogueThumbnailRes != 0) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.Black,
                                        modifier = Modifier
                                            .width(76.dp)
                                            .height(115.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                    ) {
                                        Image(
                                            painter = painterResource(exercise.dialogueThumbnailRes),
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                }
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = Color.White,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 1.dp,
                                    modifier = Modifier.weight(1f, fill = false)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(CircleShape)
                                                .background(Color(0xFF25B5BD))
                                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Audio", tint = Color.White, modifier = Modifier.size(20.dp))
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            if (exercise.dialogueSpeakerPinyin.isNotBlank()) {
                                                Text(text = exercise.dialogueSpeakerPinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                            }
                                            Text(text = exercise.dialogueSpeakerText, fontFamily = KaiTiFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = DeepNavy, textAlign = TextAlign.Center)
                                        }
                                    }
                                }
                            }

                            // Bottom: Blank slot for user response (right)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
                                    color = LeafSoftBg,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, LeafSoftBorder),
                                    modifier = Modifier.defaultMinSize(minWidth = 140.dp, minHeight = 48.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (selectedOption != null) {
                                            val pinyin = selectedOption!!.substringBefore("\n")
                                            val hanzi = selectedOption!!.substringAfter("\n")
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                if (pinyin.isNotBlank()) Text(text = pinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                                Text(text = hanzi, fontFamily = KaiTiFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = DeepNavy, textAlign = TextAlign.Center)
                                            }
                                        } else {
                                            Box(
                                                modifier = Modifier
                                                    .width(120.dp)
                                                    .height(2.5.dp)
                                                    .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (exercise.dialogueSpeakerText.isNotBlank()) {
                    // Conversation / Dialogue speaker card (Soal 5)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, bottom = 24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFF1F5F9),
                            modifier = Modifier.size(72.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_person_guru),
                                    contentDescription = "Speaker",
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(46.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            shadowElevation = 1.dp,
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF25B5BD))
                                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Dengarkan",
                                        tint = Color.White,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    if (exercise.dialogueSpeakerPinyin.isNotBlank()) {
                                        Text(text = exercise.dialogueSpeakerPinyin, fontSize = 13.sp, color = SlateGray, textAlign = TextAlign.Center)
                                    }
                                    Text(
                                        text = exercise.dialogueSpeakerText,
                                        fontFamily = KaiTiFontFamily,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = DeepNavy,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                } else if (exercise.audioToSpeak.isNotBlank() && exercise.targetHanzi.isBlank() && exercise.targetTranslation.isBlank()) {
                    // Audio listening prompt (Soal 3)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp, bottom = 28.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF25B5BD))
                                .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Dengarkan",
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                } else if (exercise.targetTranslation.isNotBlank()) {
                    TranslatableIndonesianSentence(
                        text = exercise.targetTranslation,
                        preferredWords = activeChapterWords,
                        ttsManager = ttsManager,
                        exerciseContext = exercise,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp, bottom = 32.dp)
                    )
                }

                val hasIllustration = exercise.illustrationRes != 0
                val isGrid2x2 = displaySentenceOptions.size == 4 && (hasIllustration || displaySentenceOptions.all { it.length <= 16 })

                if (isGrid2x2) {
                    val rows = displaySentenceOptions.chunked(2)
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        rows.forEach { rowOptions ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowOptions.forEach { opt ->
                                    val isSelected = selectedOption == opt
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = Color.White,
                                        shadowElevation = if (isSelected) 2.dp else 1.dp,
                                        border = androidx.compose.foundation.BorderStroke(
                                            width = if (isSelected) 2.5.dp else 1.dp,
                                            color = if (isSelected) Color(0xFFFF7A1A) else Color(0xFFE2E8F0)
                                        ),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(if (hasIllustration) 76.dp else 170.dp)
                                            .bouncyClick {
                                                if (!isSubmitted) {
                                                    selectedOption = opt
                                                    if (opt.contains("\n")) {
                                                        ttsManager?.speak(opt.substringAfter("\n"))
                                                    }
                                                }
                                            }
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(if (hasIllustration) 8.dp else 12.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (opt.contains("\n")) {
                                                val pinyin = opt.substringBefore("\n")
                                                val hanzi = opt.substringAfter("\n")
                                                AlignedHanziPinyinText(
                                                    targetHanzi = hanzi,
                                                    targetPinyin = pinyin,
                                                    hanziFontSize = 25.sp,
                                                    pinyinFontSize = 14.5.sp,
                                                    hanziColor = if (isSelected) Color(0xFFFF7A1A) else HanziColor,
                                                    pinyinColor = if (isSelected) Color(0xFFFF7A1A) else SlateGray,
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    enableLongPressTranslation = false
                                                )
                                            } else {
                                                Text(
                                                    text = opt,
                                                    fontSize = 19.sp,
                                                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Bold,
                                                    color = if (isSelected) Color(0xFFFF7A1A) else DeepNavy,
                                                    textAlign = TextAlign.Center
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    displaySentenceOptions.forEach { opt ->
                        val isSelected = selectedOption == opt
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White,
                            shadowElevation = if (isSelected) 2.dp else 1.dp,
                            border = androidx.compose.foundation.BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) Color(0xFFFF7A1A) else Color(0xFFE2E8F0)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 7.dp)
                                .bouncyClick {
                                    if (!isSubmitted) {
                                        selectedOption = opt
                                    }
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 18.dp)
                            ) {
                                if (opt.contains("\n")) {
                                    val pinyinPart = opt.substringBefore("\n")
                                    val hanziPart = opt.substringAfter("\n")
                                    AlignedHanziPinyinText(
                                        targetHanzi = hanziPart,
                                        targetPinyin = pinyinPart,
                                        hanziFontSize = 27.sp,
                                        pinyinFontSize = 16.sp,
                                        hanziColor = if (isSelected) Color(0xFFFF7A1A) else DeepNavy,
                                        pinyinColor = if (isSelected) Color(0xFFFF7A1A) else SlateGray,
                                        enableLongPressTranslation = false
                                    )
                                } else {
                                    Text(
                                        text = opt,
                                        fontSize = 19.sp,
                                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Bold,
                                        color = if (isSelected) Color(0xFFFF7A1A) else DeepNavy,
                                        lineHeight = 26.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // EXERCISE TYPE 4: APA YANG ANDA DENGAR / SENTENCE BUILDER
            if (exercise.type == ExerciseType.SENTENCE_BUILDER) {
                val shuffledBuilderExercise = remember(exercise.id, exercise.wordChips, exercise.correctAnswer) {
                    exercise.copy(
                        wordChips = shuffleWordChipsNonIdentity(
                            chips = exercise.wordChips,
                            correctAnswer = exercise.correctAnswer,
                            seed = exercise.id.hashCode()
                        )
                    )
                }
                SentenceBuilderContent(
                    exercise = shuffledBuilderExercise,
                    selectedChips = selectedChips,
                    onChipAdded = { chip -> selectedChips = selectedChips + chip },
                    onChipRemovedAt = { idx -> selectedChips = selectedChips.toMutableList().also { it.removeAt(idx) } },
                    isSubmitted = isSubmitted,
                    ttsManager = ttsManager,
                    preferredWords = activeChapterWords
                )
            }

            // EXERCISE TYPE 7: LENGKAPI PERCAKAPAN 2 ARAH (DIALOGUE_COMPLETE)
            if (exercise.type == ExerciseType.DIALOGUE_COMPLETE) {
                DialogueCompleteExercise(
                    exercise = exercise,
                    selectedChips = selectedChips,
                    onChipAdded = { chip -> selectedChips = selectedChips + chip },
                    onChipRemovedAt = { idx -> selectedChips = selectedChips.toMutableList().also { it.removeAt(idx) } },
                    isSubmitted = isSubmitted,
                    ttsManager = ttsManager
                )
            }

            // EXERCISE TYPE 8: LENGKAPI KALIMAT BERDASARKAN GAMBAR (IMAGE_SENTENCE_COMPLETE)
            if (exercise.type == ExerciseType.IMAGE_SENTENCE_COMPLETE) {
                ImageSentenceCompleteExercise(
                    exercise = exercise,
                    selectedChips = selectedChips,
                    onChipAdded = { chip -> selectedChips = selectedChips + chip },
                    onChipRemovedAt = { idx -> selectedChips = selectedChips.toMutableList().also { it.removeAt(idx) } },
                    isSubmitted = isSubmitted,
                    ttsManager = ttsManager
                )
            }

            // EXERCISE TYPE 6: PINYIN KEYBOARD
            if (exercise.type == ExerciseType.PINYIN_KEYBOARD) {
                PinyinKeyboardExercise(
                    exercise = exercise,
                    typedPinyin = typedPinyin,
                    onKeyTyped = { key ->
                        typedPinyin += key
                    },
                    onBackspace = {
                        if (typedPinyin.isNotEmpty()) {
                            typedPinyin = typedPinyin.dropLast(1)
                        }
                    },
                    isSubmitted = isSubmitted,
                    ttsManager = ttsManager,
                    preferredWords = activeChapterWords
                )
            }

            // EXERCISE TYPE 5: KETUK PASANGAN YANG SESUAI
            if (exercise.type == ExerciseType.MATCH_PAIRS) {
                MatchPairsContent(
                    exercise = exercise,
                    matchedPairIds = matchedPairIds,
                    selectedLeftPairId = selectedLeftPairId,
                    selectedRightPairId = selectedRightPairId,
                    lastMatchedPairId = lastMatchedPairId,
                    wrongLeftPairId = wrongLeftPairId,
                    wrongRightPairId = wrongRightPairId,
                    shuffledRightPairs = shuffledRightPairs,
                    onMatchSuccess = { id ->
                        matchedPairIds = matchedPairIds + id
                        lastMatchedPairId = id
                        selectedLeftPairId = null
                        selectedRightPairId = null
                        SoundFxManager.playCorrect()
                    },
                    onMatchWrong = { leftId, rightId ->
                        wrongLeftPairId = leftId
                        wrongRightPairId = rightId
                        selectedLeftPairId = null
                        selectedRightPairId = null
                        hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                        SoundFxManager.playIncorrect()
                        if (!isReviewMode) {
                            if (wrongExercises.none { it.id == exercise.id }) {
                                wrongExercises.add(exercise)
                            }
                        } else {
                            if (!wrongExercises.drop(currentReviewIdx + 1).any { it.id == exercise.id }) {
                                wrongExercises.add(exercise)
                            }
                        }
                        coroutineScope.launch {
                            delay(600)
                            wrongLeftPairId = null
                            wrongRightPairId = null
                        }
                    },
                    onSelectLeft = { id -> selectedLeftPairId = id },
                    onSelectRight = { id -> selectedRightPairId = id },
                    ttsManager = ttsManager
                )
            }
        }
        }
    }
}

// CELEBRATION SCREEN
@Composable
fun LessonCelebrationScreen(
    comboCount: Int,
    accuracyPercent: Int = 100,
    durationSeconds: Int = 60,
    onContinue: () -> Unit
) {
    // Entrance pulse animation
    val lionScale by animateFloatAsState(
        targetValue = 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "lionScale"
    )

    // Counter ticker animation untuk Total XP, Akurasi Riil, dan Durasi Waktu
    val animatedAccuracy = remember { Animatable(0f) }
    val animatedXp = remember { Animatable(0f) }
    val animatedSeconds = remember { Animatable(0f) }

    LaunchedEffect(accuracyPercent, durationSeconds) {
        delay(250)
        SoundFxManager.playCorrect()
        launch {
            animatedXp.animateTo(
                targetValue = 10f,
                animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing)
            )
        }
        launch {
            animatedAccuracy.animateTo(
                targetValue = accuracyPercent.toFloat(),
                animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing)
            )
        }
        launch {
            animatedSeconds.animateTo(
                targetValue = durationSeconds.toFloat(),
                animationSpec = tween(durationMillis = 1100, easing = FastOutSlowInEasing)
            )
        }
    }

    val celebrationTitle = if (accuracyPercent == 100) "Bab sempurna!" else "Latihan Selesai!"
    val celebrationSubtitle = if (accuracyPercent == 100) {
        "Sempurna! Kamu menjawab semua soal dengan benar!"
    } else if (accuracyPercent >= 80) {
        "Luar biasa! Pemahamanmu sangat baik dalam bab ini!"
    } else {
        "Bagus! Semua soal berhasil kamu perbaiki dan selesaikan!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFDF9))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Barongsai / Lion Dance celebration emoji with bounce
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .graphicsLayer {
                        scaleX = lionScale
                        scaleY = lionScale
                    }
                    .clip(CircleShape)
                    .background(Color(0xFFFFF3E0)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_trophy_celebration),
                    contentDescription = "Celebration",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = celebrationTitle,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF9800)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = celebrationSubtitle,
                fontSize = 14.sp,
                color = DeepNavy,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Total XP Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.5.dp, LeafGreen),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Bolt, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(22.dp))
                            Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, tint = Color(0xFFFFA000), modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Total XP", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Text(text = "${animatedXp.value.toInt()}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = LeafGreen)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Two Side-by-Side Metric Cards (Speed & Accuracy)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Blue Card: Kecepatan cahaya!
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF03A9F4)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            color = Color(0xFF03A9F4),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "*Kecepatan cahaya!*",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }

                        val currentSecs = animatedSeconds.value.toInt()
                        val formattedTime = String.format(
                            Locale.getDefault(),
                            "%02d:%02d",
                            currentSecs / 60,
                            currentSecs % 60
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Timer, contentDescription = null, tint = Color(0xFF1E88E5), modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = formattedTime, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DeepNavy)
                        }
                    }
                }

                // Orange Card: Tepat sasaran!
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFFF5722)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            color = Color(0xFFFF5722),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Tepat sasaran!",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Icon(painter = painterResource(R.drawable.ic_target), contentDescription = null, tint = Color.Unspecified, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "${animatedAccuracy.value.toInt()}%", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DeepNavy)
                        }
                    }
                }
            }
        }

        // Golden gradient continue button with Bouncy Touch
        Surface(
            shape = RoundedCornerShape(27.dp),
            color = Color(0xFFFF9800),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .bouncyClick(onClick = onContinue)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "LANJUTKAN",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlignedHanziPinyinText(
    targetHanzi: String,
    targetPinyin: String,
    modifier: Modifier = Modifier,
    hanziFontSize: androidx.compose.ui.unit.TextUnit = 26.sp,
    pinyinFontSize: androidx.compose.ui.unit.TextUnit = 15.sp,
    hanziFontWeight: FontWeight = FontWeight.SemiBold,
    hanziColor: Color = HanziColor,
    pinyinColor: Color = SlateGray,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    preferredWords: List<Word> = emptyList(),
    ttsManager: TtsManager? = null,
    enableLongPressTranslation: Boolean = true
) {
    val punctuationChars = "，。？！,?.!："

    val rawHzTokens = targetHanzi.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }
    val rawPyTokens = targetPinyin.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }

    if (rawHzTokens.isEmpty()) return

    val pairs: List<Pair<String, String>> = when {
        rawHzTokens.size == rawPyTokens.size -> rawHzTokens.zip(rawPyTokens)
        rawHzTokens.size == 1 -> listOf(Pair(rawHzTokens[0], targetPinyin.trim()))
        rawPyTokens.size == 1 -> listOf(Pair(rawHzTokens.joinToString(""), rawPyTokens[0]))
        else -> listOf(Pair(targetHanzi.trim(), targetPinyin.trim()))
    }

    FlowRow(
        modifier = modifier,
        horizontalArrangement = when (horizontalAlignment) {
            Alignment.CenterHorizontally -> Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
            Alignment.End -> Arrangement.spacedBy(6.dp, Alignment.End)
            else -> Arrangement.spacedBy(6.dp, Alignment.Start)
        },
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        pairs.forEach { (hzToken, pyToken) ->
            val leadingPunct = hzToken.takeWhile { it in punctuationChars }
            val withoutLeading = hzToken.drop(leadingPunct.length)

            val trailingPunct = withoutLeading.takeLastWhile { it in punctuationChars }
            val coreHanzi = withoutLeading.dropLast(trailingPunct.length)

            val cleanPinyin = pyToken.trim().trim(*punctuationChars.toCharArray()).trim()
            val isMultiWordFallback = coreHanzi.contains(" ")

            val lookupEntry = remember(coreHanzi, preferredWords, enableLongPressTranslation) {
                if (enableLongPressTranslation && coreHanzi.isNotBlank() && !isMultiWordFallback) {
                    WordTranslationLookup.lookupByHanzi(coreHanzi, preferredWords)
                } else {
                    null
                }
            }

            Row(verticalAlignment = Alignment.Bottom) {
                if (leadingPunct.isNotBlank()) {
                    Text(
                        text = leadingPunct,
                        fontFamily = KaiTiFontFamily,
                        fontSize = hanziFontSize,
                        color = hanziColor,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
                if (coreHanzi.isNotBlank()) {
                    LongPressTranslatableWrapper(
                        entry = lookupEntry,
                        ttsManager = ttsManager,
                        showDottedUnderline = lookupEntry != null
                    ) {
                        val syllablePairs = remember(coreHanzi, cleanPinyin, isMultiWordFallback) {
                            if (!isMultiWordFallback) {
                                PinyinSyllableSplitter.alignPerCharacter(coreHanzi, cleanPinyin)
                            } else {
                                listOf(coreHanzi to cleanPinyin)
                            }
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally),
                            verticalAlignment = Alignment.Bottom,
                            modifier = Modifier.padding(bottom = 2.dp)
                        ) {
                            syllablePairs.forEach { (hzUnit, pyUnit) ->
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    if (pyUnit.isNotBlank()) {
                                        Text(
                                            text = pyUnit,
                                            fontSize = pinyinFontSize,
                                            color = pinyinColor,
                                            textAlign = TextAlign.Center,
                                            maxLines = if (isMultiWordFallback) Int.MAX_VALUE else 1,
                                            softWrap = isMultiWordFallback
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                    }
                                    Text(
                                        text = hzUnit,
                                        fontFamily = KaiTiFontFamily,
                                        fontSize = hanziFontSize,
                                        fontWeight = hanziFontWeight,
                                        color = hanziColor,
                                        textAlign = TextAlign.Center,
                                        maxLines = if (isMultiWordFallback) Int.MAX_VALUE else 1,
                                        softWrap = isMultiWordFallback
                                    )
                                }
                            }
                        }
                    }
                }
                if (trailingPunct.isNotBlank()) {
                    Text(
                        text = trailingPunct,
                        fontFamily = KaiTiFontFamily,
                        fontSize = hanziFontSize,
                        color = hanziColor,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
            }
        }
    }
}

/**
 * Deterministically shuffles FILL_BLANK options while ensuring the displayed order
 * differs from the raw source order when size > 1 and elements are distinct.
 */
private fun shuffleFillBlankOptions(options: List<String>, seed: Int): List<String> {
    if (options.size <= 1 || options.distinct().size <= 1) return options
    for (attempt in 0 until 8) {
        val candidate = options.shuffled(kotlin.random.Random(seed + attempt * 31))
        if (candidate != options) return candidate
    }
    return options.drop(1) + options.first()
}

/**
 * Deterministically shuffles SENTENCE_BUILDER wordChips with an anti-identity guarantee:
 * the displayed chip order must NEVER match the exact correctAnswer sequence when size > 1.
 */
private fun shuffleWordChipsNonIdentity(
    chips: List<String>,
    correctAnswer: String,
    seed: Int
): List<String> {
    if (chips.size <= 1 || chips.distinct().size <= 1) return chips
    val normAnswer = correctAnswer.replace(Regex("[\\s，。？！、,.?!]"), "").lowercase()
    fun matchesAnswer(list: List<String>): Boolean {
        val joined = list.joinToString("").replace(Regex("[\\s，。？！、,.?!]"), "").lowercase()
        return joined == normAnswer
    }
    for (attempt in 0 until 12) {
        val candidate = chips.shuffled(kotlin.random.Random(seed + attempt * 31))
        if (!matchesAnswer(candidate)) return candidate
    }
    val reversed = chips.reversed()
    return if (!matchesAnswer(reversed)) reversed else chips.drop(1) + chips.first()
}

/**
 * Deterministically shuffles PICTURE_CHOICE options using exercise.id so that the
 * correct answer is distributed evenly across positions 0..size-1 rather than biased to index 0.
 */
private fun shufflePictureOptions(
    exerciseId: String,
    options: List<PictureOption>
): List<PictureOption> {
    if (options.size <= 1) return options
    return options.shuffled(kotlin.random.Random(exerciseId.hashCode()))
}
