package com.example.chineselearning.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.ui.components.BorderSubtle
import com.example.chineselearning.ui.components.HaloOrange
import com.example.chineselearning.ui.components.HaloTeal
import com.example.chineselearning.ui.components.InkDark
import com.example.chineselearning.ui.components.PinyinSyllableSplitter
import com.example.chineselearning.ui.components.RedPandaFaceMascot
import com.example.chineselearning.ui.theme.AppFontFamily
import com.example.chineselearning.ui.theme.MutedSlate

/**
 * Shared HaloHanzi Word Bank for DIALOGUE_COMPLETE & IMAGE_SENTENCE_COMPLETE:
 * - White 16.dp rounded card with 4.dp soft shadow, bold Pinyin (#25B5BD) + bold Hanzi (#2E140B).
 * - Used chips render as transparent dashed-border slots (#CBD5E1, 1.5.dp).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HaloHanziChipWordBank(
    wordChips: List<String>,
    selectedChips: List<String>,
    isSubmitted: Boolean,
    onChipAdded: (String) -> Unit,
    ttsManager: TtsManager?,
    modifier: Modifier = Modifier
) {
    val shuffledChips = remember(wordChips) {
        if (wordChips.size > 1) wordChips.shuffled() else wordChips
    }

    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        shuffledChips.forEach { chip ->
            val isUsed = selectedChips.contains(chip)
            val hanzi = chip.substringBefore(":")
            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""

            if (isUsed) {
                Box(
                    modifier = Modifier
                        .wrapContentWidth()
                        .heightIn(min = 54.dp)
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
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.alpha(0f)
                    ) {
                        if (pinyin.isNotBlank()) {
                            Text(text = pinyin, fontFamily = AppFontFamily, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, BorderSubtle),
                    modifier = Modifier
                        .wrapContentWidth()
                        .heightIn(min = 54.dp)
                        .shadow(
                            elevation = 4.dp,
                            shape = RoundedCornerShape(16.dp),
                            ambientColor = Color(0x14000000),
                            spotColor = Color(0x14000000)
                        )
                        .clickable {
                            if (!isSubmitted) {
                                onChipAdded(chip)
                                ttsManager?.speak(hanzi)
                            }
                        }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        if (pinyin.isNotBlank()) {
                            Text(
                                text = pinyin,
                                fontFamily = AppFontFamily,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF6B7280)
                            )
                        }
                        Text(
                            text = hanzi,
                            fontFamily = AppFontFamily,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkDark
                        )
                    }
                }
            }
        }
    }
}

/**
 * Exercise Type: DIALOGUE_COMPLETE ("Lengkapi percakapan dengan semua kata")
 * - 2-way speech bubbles (top-left Red Panda avatar, bottom-right partner avatar + Teal speaker).
 * - Supports both Question mode (dialogueBlankIsFirst = true) and Answer mode (dialogueBlankIsFirst = false).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DialogueCompleteExercise(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Bubble 1 (Top-Left: Red Panda)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            RedPandaFaceMascot(size = 54.dp, poseIndex = 0)
            if (exercise.dialogueBlankIsFirst) {
                // User fills top-left question bubble
                DialogueUserAnswerBubble(
                    selectedChips = selectedChips,
                    isSubmitted = isSubmitted,
                    onChipRemovedAt = onChipRemovedAt,
                    modifier = Modifier.weight(1f)
                )
            } else {
                // Static question bubble with Teal speaker
                DialogueStaticPromptBubble(
                    hanzi = exercise.dialogueSpeakerText,
                    pinyin = exercise.dialogueSpeakerPinyin,
                    onSpeakClick = { ttsManager?.speak(exercise.dialogueSpeakerText) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Bubble 2 (Bottom-Right: Conversation Partner)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (exercise.dialogueBlankIsFirst) {
                // Static answer bubble with Teal speaker
                DialogueStaticPromptBubble(
                    hanzi = exercise.dialogueSpeakerText,
                    pinyin = exercise.dialogueSpeakerPinyin,
                    onSpeakClick = { ttsManager?.speak(exercise.dialogueSpeakerText) },
                    modifier = Modifier.weight(1f)
                )
            } else {
                // User fills bottom-right answer bubble
                DialogueUserAnswerBubble(
                    selectedChips = selectedChips,
                    isSubmitted = isSubmitted,
                    onChipRemovedAt = onChipRemovedAt,
                    modifier = Modifier.weight(1f)
                )
            }

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF4E6))
                    .border(1.5.dp, Color(0xFFFFE0BD), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Lawan Bicara",
                    tint = HaloOrange,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        HaloHanziChipWordBank(
            wordChips = exercise.wordChips,
            selectedChips = selectedChips,
            isSubmitted = isSubmitted,
            onChipAdded = onChipAdded,
            ttsManager = ttsManager
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DialogueStaticPromptBubble(
    hanzi: String,
    pinyin: String,
    onSpeakClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFFF8FAFC),
        border = BorderStroke(1.2.dp, BorderSubtle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(HaloTeal)
                    .clickable(onClick = onSpeakClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "Dengar",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
            val alignedPairs = remember(hanzi, pinyin) {
                PinyinSyllableSplitter.alignPerCharacter(hanzi, pinyin)
            }
            if (alignedPairs.isNotEmpty()) {
                FlowRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    alignedPairs.forEach { (ch, syl) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = syl.ifBlank { " " },
                                fontFamily = AppFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF6B7280)
                            )
                            Text(
                                text = ch,
                                fontFamily = AppFontFamily,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                        }
                    }
                }
            } else {
                Column(modifier = Modifier.weight(1f)) {
                    if (pinyin.isNotBlank()) {
                        Text(
                            text = pinyin,
                            fontFamily = AppFontFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF6B7280)
                        )
                    }
                    Text(
                        text = hanzi,
                        fontFamily = AppFontFamily,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DialogueUserAnswerBubble(
    selectedChips: List<String>,
    isSubmitted: Boolean,
    onChipRemovedAt: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.heightIn(min = 84.dp),
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = BorderStroke(1.8.dp, HaloOrange)
    ) {
        if (selectedChips.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 84.dp)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "Ketuk kata di bawah...",
                    fontFamily = AppFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MutedSlate
                )
            }
        } else {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 84.dp)
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                selectedChips.forEachIndexed { idx, chip ->
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        shadowElevation = 2.dp,
                        modifier = Modifier.clickable {
                            if (!isSubmitted) onChipRemovedAt(idx)
                        }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            if (pinyin.isNotBlank()) {
                                Text(
                                    text = pinyin,
                                    fontFamily = AppFontFamily,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF6B7280)
                                )
                            }
                            Text(
                                text = hanzi,
                                fontFamily = AppFontFamily,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkDark
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Exercise Type: IMAGE_SENTENCE_COMPLETE ("Lengkapi kalimat")
 * - Top: 16:10 rounded 20.dp scene image card (clean #F1F5F9 placeholder if illustrationRes == 0).
 * - Middle: Mandarin sentence with 1-3 orange-underlined blank slots ("____").
 * - Bottom: HaloHanziChipWordBank (white 16.dp bold chips + dashed-border used slots).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ImageSentenceCompleteExercise(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Scene Image Card (16:10) with clean gray placeholder when illustrationRes == 0
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f),
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFF1F5F9),
            border = BorderStroke(1.2.dp, Color(0xFFE2E8F0))
        ) {
            if (exercise.illustrationRes != 0) {
                Image(
                    painter = painterResource(id = exercise.illustrationRes),
                    contentDescription = exercise.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Image,
                            contentDescription = "Ilustrasi Adegan",
                            tint = Color(0xFF94A3B8),
                            modifier = Modifier.size(44.dp)
                        )
                        if (exercise.targetTranslation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = exercise.targetTranslation,
                                fontFamily = AppFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF64748B),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }
        }

        // Sentence with rock-solid fixed-height 64.dp slots & consistent orange underline (0% vertical shift!)
        val template = exercise.sentenceWithBlank.ifBlank { "____" }
        val parts = remember(template) { template.split("____") }
        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            parts.forEachIndexed { idx, staticPart ->
                if (staticPart.isNotBlank()) {
                    Box(
                        modifier = Modifier.height(64.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Text(
                            text = staticPart.trim(),
                            fontFamily = AppFontFamily,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }
                if (idx < parts.lastIndex) {
                    val filledChip = selectedChips.getOrNull(idx)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .height(64.dp)
                                .widthIn(min = 64.dp),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            if (filledChip != null) {
                                val hanzi = filledChip.substringBefore(":")
                                val pinyin = if (filledChip.contains(":")) filledChip.substringAfter(":") else ""
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White,
                                    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    shadowElevation = 2.dp,
                                    modifier = Modifier
                                        .padding(bottom = 4.dp)
                                        .clickable {
                                            if (!isSubmitted) onChipRemovedAt(idx)
                                        }
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        if (pinyin.isNotBlank()) {
                                            Text(
                                                text = pinyin,
                                                fontFamily = AppFontFamily,
                                                fontSize = 11.5.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color(0xFF6B7280)
                                            )
                                        }
                                        Text(
                                            text = hanzi,
                                            fontFamily = AppFontFamily,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = InkDark
                                        )
                                    }
                                }
                            }
                        }
                        Box(
                            modifier = Modifier
                                .width(64.dp)
                                .height(3.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(HaloOrange)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        HaloHanziChipWordBank(
            wordChips = exercise.wordChips,
            selectedChips = selectedChips,
            isSubmitted = isSubmitted,
            onChipAdded = onChipAdded,
            ttsManager = ttsManager
        )
    }
}
