package com.example.chineselearning.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.Word
import com.example.chineselearning.data.repository.WordTranslationEntry
import com.example.chineselearning.data.repository.WordTranslationLookup
import com.example.chineselearning.ui.theme.*

/**
 * Draws a subtle dotted underline below translatable words to signal
 * that learners can long-press the word to inspect its translation mini-card.
 */
fun Modifier.dottedTranslationUnderline(
    color: Color = LeafGreen.copy(alpha = 0.65f),
    strokeWidthDp: Float = 1.4f
): Modifier = this.drawBehind {
    val strokePx = strokeWidthDp.dp.toPx()
    val y = size.height - strokePx / 2f
    drawLine(
        color = color,
        start = Offset(0f, y),
        end = Offset(size.width, y),
        strokeWidth = strokePx,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
    )
}

/**
 * Floating mini-card rendered directly above a tapped word, showing
 * Hanzi, Pinyin (hidden when [hidePinyin] is true for Rule 21 PINYIN_KEYBOARD),
 * Indonesian meaning, and a compact audio pronunciation button.
 */
@Composable
fun WordTranslationMiniCardPopup(
    entry: WordTranslationEntry,
    ttsManager: TtsManager?,
    onDismiss: () -> Unit,
    hidePinyin: Boolean = false,
    hideIndonesianMeaning: Boolean = false
) {
    val density = LocalDensity.current
    val yOffsetPx = with(density) { (-78).dp.roundToPx() }

    Popup(
        alignment = Alignment.TopCenter,
        offset = IntOffset(0, yOffsetPx),
        onDismissRequest = onDismiss,
        properties = PopupProperties(
            focusable = true,
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            shadowElevation = 8.dp,
            border = BorderStroke(1.2.dp, LeafGreen.copy(alpha = 0.45f)),
            modifier = Modifier.widthIn(min = 112.dp, max = 248.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f, fill = false),
                    verticalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    if (!hidePinyin && entry.pinyin.isNotBlank()) {
                        Text(
                            text = entry.pinyin,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LeafGreenRim,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = entry.hanzi,
                        fontFamily = KaiTiFontFamily,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!hideIndonesianMeaning && entry.translation.isNotBlank()) {
                        Text(
                            text = entry.translation,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Normal,
                            color = SlateGray,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            lineHeight = 16.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(LeafSoftBg)
                        .clickable { ttsManager?.speak(entry.hanzi) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Dengarkan kata",
                        tint = LeafGreenRim,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

/**
 * Wraps any word/token composable with tap-to-translate support + dotted underline hint
 * whenever [entry] is non-null.
 */
@Composable
fun LongPressTranslatableWrapper(
    entry: WordTranslationEntry?,
    ttsManager: TtsManager?,
    modifier: Modifier = Modifier,
    showDottedUnderline: Boolean = true,
    hidePinyin: Boolean = false,
    hideIndonesianMeaning: Boolean = false,
    content: @Composable () -> Unit
) {
    var showPopup by remember(entry) { mutableStateOf(false) }

    val interactiveModifier = if (entry != null) {
        modifier
            .then(
                if (showDottedUnderline) Modifier.dottedTranslationUnderline() else Modifier
            )
            .pointerInput(entry) {
                detectTapGestures(
                    onTap = {
                        showPopup = !showPopup
                    }
                )
            }
    } else {
        modifier
    }

    Box(modifier = interactiveModifier) {
        content()
        if (showPopup && entry != null) {
            WordTranslationMiniCardPopup(
                entry = entry,
                ttsManager = ttsManager,
                onDismiss = { showPopup = false },
                hidePinyin = hidePinyin,
                hideIndonesianMeaning = hideIndonesianMeaning
            )
        }
    }
}

/**
 * Renders a single Indonesian word token with optional dotted underline and tap
 * floating translation mini-card. Preserves outer container height for Rule 17 alignment.
 */
@Composable
fun TranslatableIndonesianWord(
    rawWord: String,
    preferredWords: List<Word>,
    ttsManager: TtsManager?,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 20.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    color: Color = DeepNavy,
    nextRawWord: String? = null,
    hidePinyin: Boolean = false,
    exerciseContext: Exercise? = null
) {
    val leadingPunct = rawWord.takeWhile { !it.isLetterOrDigit() }
    val afterLeading = rawWord.drop(leadingPunct.length)
    val trailingPunct = afterLeading.takeLastWhile { !it.isLetterOrDigit() }
    val coreWord = afterLeading.dropLast(trailingPunct.length)

    val entry = remember(coreWord, preferredWords, nextRawWord, exerciseContext?.id) {
        if (coreWord.isBlank()) null
        else WordTranslationLookup.lookupByIndonesian(
            rawWord = coreWord,
            preferredWords = preferredWords,
            nextRawWord = nextRawWord,
            exerciseContext = exerciseContext
        )
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.Bottom
    ) {
        if (leadingPunct.isNotEmpty()) {
            Text(
                text = leadingPunct,
                fontSize = fontSize,
                fontWeight = fontWeight,
                color = color
            )
        }
        if (coreWord.isNotEmpty()) {
            LongPressTranslatableWrapper(
                entry = entry,
                ttsManager = ttsManager,
                showDottedUnderline = entry != null,
                hidePinyin = hidePinyin,
                hideIndonesianMeaning = true
            ) {
                Text(
                    text = coreWord,
                    fontSize = fontSize,
                    fontWeight = fontWeight,
                    color = color,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
            }
        }
        if (trailingPunct.isNotEmpty()) {
            Text(
                text = trailingPunct,
                fontSize = fontSize,
                fontWeight = fontWeight,
                color = color
            )
        }
    }
}

/**
 * Renders an Indonesian prompt sentence where every translatable word shows a subtle dotted
 * underline and reveals a floating translation mini-card on tap.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TranslatableIndonesianSentence(
    text: String,
    preferredWords: List<Word>,
    ttsManager: TtsManager?,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 20.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    color: Color = DeepNavy,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    hidePinyin: Boolean = false,
    exerciseContext: Exercise? = null
) {
    val tokens = remember(text) {
        text.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }
    }
    if (tokens.isEmpty()) return

    FlowRow(
        modifier = modifier,
        horizontalArrangement = when (horizontalAlignment) {
            Alignment.CenterHorizontally -> Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)
            Alignment.End -> Arrangement.spacedBy(5.dp, Alignment.End)
            else -> Arrangement.spacedBy(5.dp, Alignment.Start)
        },
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        tokens.forEachIndexed { idx, token ->
            TranslatableIndonesianWord(
                rawWord = token,
                preferredWords = preferredWords,
                ttsManager = ttsManager,
                fontSize = fontSize,
                fontWeight = fontWeight,
                color = color,
                nextRawWord = tokens.getOrNull(idx + 1),
                hidePinyin = hidePinyin,
                exerciseContext = exerciseContext
            )
        }
    }
}
