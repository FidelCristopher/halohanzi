package com.example.chineselearning.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.Word
import com.example.chineselearning.ui.components.InkDark
import com.example.chineselearning.ui.components.TranslatableIndonesianSentence
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SentenceBuilderContent(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?,
    preferredWords: List<Word> = emptyList()
) {
    if (exercise.isImmersiveSpeaker) {
        ImmersiveSentenceBuilder(
            exercise = exercise,
            selectedChips = selectedChips,
            onChipAdded = onChipAdded,
            onChipRemovedAt = onChipRemovedAt,
            isSubmitted = isSubmitted,
            ttsManager = ttsManager
        )
    } else if (exercise.illustrationRes != 0) {
        IllustrationSentenceBuilder(
            exercise = exercise,
            selectedChips = selectedChips,
            onChipAdded = onChipAdded,
            onChipRemovedAt = onChipRemovedAt,
            isSubmitted = isSubmitted,
            ttsManager = ttsManager
        )
    } else if (exercise.title == "Terjemahkan kalimat ini") {
        FullTranslationSentenceBuilder(
            exercise = exercise,
            selectedChips = selectedChips,
            onChipAdded = onChipAdded,
            onChipRemovedAt = onChipRemovedAt,
            isSubmitted = isSubmitted,
            ttsManager = ttsManager,
            preferredWords = preferredWords
        )
    } else {
        StandardSentenceBuilder(
            exercise = exercise,
            selectedChips = selectedChips,
            onChipAdded = onChipAdded,
            onChipRemovedAt = onChipRemovedAt,
            isSubmitted = isSubmitted,
            ttsManager = ttsManager,
            preferredWords = preferredWords
        )
    }
}

@Composable
fun IllustrationSentenceBuilder(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?
) {
    val expectedSlots = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 1
    val isBuildFromImage = exercise.title.startsWith("Buat kalimat menggunakan")
    val isListenAudio = exercise.title == "Apa yang Anda dengar?"
    val usesUnderlineDropZone = isBuildFromImage || isListenAudio

    // Top Card with Illustration
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(exercise.illustrationRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Floating audio buttons for "Apa yang Anda dengar?"
        if (exercise.title == "Apa yang Anda dengar?") {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Speaker button (emerald)
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFF25B5BD))
                        .bouncyClick {
                            ttsManager?.speak(exercise.audioToSpeak)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Audio",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Snail button (mint)
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFD4F5EC))
                        .bouncyClick {
                            ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_snail),
                        contentDescription = "Slow audio",
                        tint = Color(0xFF00B386),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(if (usesUnderlineDropZone) 40.dp else 24.dp))

    if (usesUnderlineDropZone) {
        // Single teal underline drop line
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.5.dp)
                    .align(Alignment.BottomCenter)
                    .background(Color(0xFF80CBC4))
            )

            // Placed chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterStart)
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                selectedChips.forEachIndexed { idx, chip ->
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick {
                            if (!isSubmitted) onChipRemovedAt(idx)
                        }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            if (pinyin.isNotBlank()) {
                                Text(text = pinyin, fontSize = 13.sp, color = InkDark)
                            }
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                }
            }
        }
    } else if (exercise.id == "u1_l4_p3_q1") {
        // [Slot 0: 她] 是 [Slot 1: 中国] 人 [Slot 2: 吗] ？
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            // Slot 0 (她)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.isNotEmpty()) {
                    val chip = selectedChips[0]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(52.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(52.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Fixed: 是 (shì)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "shì", fontSize = 15.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "是", fontFamily = AppFontFamily, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = HanziColor)
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Slot 1 (中国)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 1) {
                    val chip = selectedChips[1]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(62.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(62.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Fixed: 人 (rén)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "rén", fontSize = 15.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "人", fontFamily = AppFontFamily, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = HanziColor)
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Slot 2 (吗)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 2) {
                    val chip = selectedChips[2]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(2) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(52.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(52.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Fixed: ？
            Text(
                text = " ？",
                fontFamily = AppFontFamily,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
    } else if (exercise.id == "u1_l4_p3_q3") {
        // [Slot 0: 他] [Slot 1: 不] 是 [Slot 2: 医生] 。
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            // Slot 0 (他)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.isNotEmpty()) {
                    val chip = selectedChips[0]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(50.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(50.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Slot 1 (不)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 1) {
                    val chip = selectedChips[1]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(50.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(50.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Fixed: 是 (shì)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "shì", fontSize = 15.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "是", fontFamily = AppFontFamily, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = HanziColor)
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Slot 2 (医生)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 2) {
                    val chip = selectedChips[2]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(2) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(62.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(62.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Fixed: 。
            Text(
                text = " 。",
                fontFamily = AppFontFamily,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
    } else if (exercise.id == "u2_s2_p3_q3") {
        // Tā [Slot 0: 是] nǐ [Slot 1: 的] [Slot 2: 女朋友] ma
        // 她 [Slot 0: 是] 你 [Slot 1: 的] [Slot 2: 女朋友] 吗？
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            // Fixed: 她 (Tā)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "Tā", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "她", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
            Spacer(modifier = Modifier.width(8.dp))

            // Slot 0 (是)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.isNotEmpty()) {
                    val chip = selectedChips[0]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(46.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(46.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(8.dp))

            // Fixed: 你 (nǐ)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "nǐ", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "你", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
            Spacer(modifier = Modifier.width(8.dp))

            // Slot 1 (的)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 1) {
                    val chip = selectedChips[1]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(46.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(46.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(8.dp))

            // Slot 2 (女朋友)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 2) {
                    val chip = selectedChips[2]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(2) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(66.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(66.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Fixed: 吗？ (ma)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "ma", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "吗？", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
        }
    } else if (exercise.id == "u2_s2_p3_q6") {
        // Tā [Slot 0: 们] [Slot 1: 是] tā [Slot 2: 的] [Slot 3: 男朋友] ma
        // 他 [Slot 0: 们] [Slot 1: 是] 她 [Slot 2: 的] [Slot 3: 男朋友] 吗？
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            // Fixed: 他 (Tā)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "Tā", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "他", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Slot 0 (们)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.isNotEmpty()) {
                    val chip = selectedChips[0]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(42.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(42.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Slot 1 (是)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 1) {
                    val chip = selectedChips[1]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(42.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(42.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Fixed: 她 (tā)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "tā", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "她", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Slot 2 (的)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 2) {
                    val chip = selectedChips[2]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(2) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(42.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(42.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Slot 3 (男朋友)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (selectedChips.size > 3) {
                    val chip = selectedChips[3]
                    val hanzi = chip.substringBefore(":")
                    val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(3) }
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                            if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                            Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, color = InkDark)
                        }
                    }
                } else {
                    Box(modifier = Modifier.width(66.dp).height(48.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(modifier = Modifier.width(66.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
            }
            Spacer(modifier = Modifier.width(6.dp))

            // Fixed: 吗？ (ma)
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 6.dp)) {
                Text(text = "ma", fontSize = 14.sp, color = SlateGray)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "吗？", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor)
            }
        }
    } else {
        val slotWidth = when {
            expectedSlots == 1 -> 68.dp
            expectedSlots >= 6 -> 42.dp
            expectedSlots >= 5 -> 44.dp
            expectedSlots >= 4 -> 48.dp
            else -> 52.dp
        }

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.Start),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (exercise.staticLeadingText.isNotBlank()) {
                BuilderFixedText(exercise.staticLeadingText, exercise.staticLeadingPinyin)
                Spacer(modifier = Modifier.width(4.dp))
            }

            for (slotIdx in 0 until expectedSlots) {
                val hasComma = (slotIdx == 0 && exercise.hasCommaAfterSlot1)
                BuilderSlot(
                    index = slotIdx,
                    selectedChips = selectedChips,
                    width = slotWidth,
                    hasCommaAfter = hasComma,
                    isSubmitted = isSubmitted,
                    onChipRemovedAt = onChipRemovedAt
                )
            }

            if (exercise.staticTrailingText.isNotBlank()) {
                Spacer(modifier = Modifier.width(4.dp))
                BuilderFixedText(exercise.staticTrailingText, exercise.staticTrailingPinyin)
            }
        }
    }

    Spacer(modifier = Modifier.height(if (usesUnderlineDropZone) 45.dp else 40.dp))

    val expectedCount = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 1
    AdaptiveWordChipBank(
        wordChips = exercise.wordChips,
        selectedChips = selectedChips,
        maxSelections = expectedCount,
        isSubmitted = isSubmitted,
        onChipAdded = onChipAdded,
        ttsManager = ttsManager
    )
}

@Composable
fun ImmersiveSentenceBuilder(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(520.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .border(1.5.dp, Color(0xFFF1F5F9), RoundedCornerShape(24.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            if (exercise.id == "u1_l3_p1_q8") {
                // Custom layout for u1_l3_p1_q8: [Slot 0: 你] 是 [Slot 1: 中国] 人 [Slot 2: 吗] ？
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Slot 0 (你)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.isNotEmpty()) {
                            val chip = selectedChips[0]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(0)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed: 是 (shì)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "shì", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "是", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 1 (中国)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 1) {
                            val chip = selectedChips[1]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(1)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(62.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(62.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed: 人 (rén)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "rén", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "人", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 2 (吗)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 2) {
                            val chip = selectedChips[2]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(2)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed punctuation: ？
                    Text(
                        text = " ？",
                        fontFamily = AppFontFamily,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
            } else if (exercise.id == "u1_l3_p2_q5") {
                // Custom layout for u1_l3_p2_q5: 我 [Slot 0: 不] 是 [Slot 1: 医生] 。
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Fixed: 我 (wǒ)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "wǒ", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "我", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 0 (不)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.isNotEmpty()) {
                            val chip = selectedChips[0]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(0)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed: 是 (shì)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "shì", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "是", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 1 (医生)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 1) {
                            val chip = selectedChips[1]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(1)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(62.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(62.dp)
                                .height(2.5.dp)
                                .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Fixed punctuation: 。
                    Text(
                        text = " 。",
                        fontFamily = AppFontFamily,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
            } else if (exercise.id == "u1_l4_p1_q3") {
                // Custom layout for u1_l4_p1_q3: [Slot 0: 他] [Slot 1: 是] 学生 [Slot 2: 吗] ？
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Slot 0 (他)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.isNotEmpty()) {
                            val chip = selectedChips[0]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(48.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 1 (是)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 1) {
                            val chip = selectedChips[1]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(48.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Fixed: 学生 (xuéshēng)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "xuéshēng", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "学生", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Slot 2 (吗)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 2) {
                            val chip = selectedChips[2]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(2) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(48.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Fixed punctuation: ？
                    Text(
                        text = " ？",
                        fontFamily = AppFontFamily,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
            } else if (exercise.id == "u1_l4_p2_q3") {
                // Custom layout for u1_l4_p2_q3: [Slot 0: 她] [Slot 1: 不] [Slot 2: 是] [Slot 3: 中国] [Slot 4: 人] 。
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val slotDefs = listOf(
                        Triple(0, 44.dp, "tā"),
                        Triple(1, 44.dp, "bú"),
                        Triple(2, 44.dp, "shì"),
                        Triple(3, 58.dp, "Zhōngguó"),
                        Triple(4, 44.dp, "rén")
                    )

                    slotDefs.forEachIndexed { index, (slotIdx, width, _) ->
                        if (index > 0) Spacer(modifier = Modifier.width(5.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            if (selectedChips.size > slotIdx) {
                                val chip = selectedChips[slotIdx]
                                val hanzi = chip.substringBefore(":")
                                val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.White,
                                    shadowElevation = 2.dp,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                    modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(slotIdx) }
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 6.dp, vertical = 5.dp)) {
                                        if (pinyin.isNotBlank()) Text(text = pinyin, fontSize = 12.sp, color = InkDark)
                                        Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                    }
                                }
                            } else {
                                Box(modifier = Modifier.width(width).height(46.dp))
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(modifier = Modifier.width(width).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                        }
                    }

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(text = " 。", fontFamily = AppFontFamily, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = InkDark, modifier = Modifier.padding(bottom = 6.dp))
                }
            } else if (exercise.id == "u2_p1_q6") {
                // 我 [Slot 0: 们] 是 [Slot 1: 朋友] 。
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Fixed: 我 (wǒ)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "wǒ", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "我", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 0 (们)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.isNotEmpty()) {
                            val chip = selectedChips[0]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(48.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed: 是 (shì)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "shì", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "是", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 1 (朋友)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 1) {
                            val chip = selectedChips[1]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(62.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(62.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(text = " 。", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark, modifier = Modifier.padding(bottom = 6.dp))
                }
            } else if (exercise.id == "u2_p1_q9") {
                // 你 [Slot 0: 们] 是 [Slot 1: 同学] 吗？
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Fixed: 你 (nǐ)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "nǐ", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "你", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 0 (们)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.isNotEmpty()) {
                            val chip = selectedChips[0]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(0) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(48.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(48.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Fixed: 是 (shì)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "shì", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "是", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Slot 1 (同学)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedChips.size > 1) {
                            val chip = selectedChips[1]
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick { if (!isSubmitted) onChipRemovedAt(1) }
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                    if (pinyin.isNotBlank()) Text(text = pinyin, fontFamily = AppFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF6B7280))
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        } else {
                            Box(modifier = Modifier.width(62.dp).height(48.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(modifier = Modifier.width(62.dp).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Fixed: 吗？
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(text = "ma", fontSize = 14.sp, color = InkDark)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "吗？", fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                }
            } else {
                val expectedImmersiveSlots = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 1
                val slotWidth = when {
                    expectedImmersiveSlots == 1 -> 84.dp
                    expectedImmersiveSlots >= 6 -> 42.dp
                    expectedImmersiveSlots >= 5 -> 44.dp
                    expectedImmersiveSlots >= 4 -> 48.dp
                    else -> 52.dp
                }

                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp, start = 4.dp, end = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (exercise.staticLeadingText.isNotBlank()) {
                        BuilderFixedText(exercise.staticLeadingText, exercise.staticLeadingPinyin)
                        Spacer(modifier = Modifier.width(4.dp))
                    }

                    for (slotIdx in 0 until expectedImmersiveSlots) {
                        val hasComma = (slotIdx == 0 && exercise.hasCommaAfterSlot1)
                        BuilderSlot(
                            index = slotIdx,
                            selectedChips = selectedChips,
                            width = slotWidth,
                            hasCommaAfter = hasComma,
                            isSubmitted = isSubmitted,
                            onChipRemovedAt = onChipRemovedAt
                        )
                    }

                    if (exercise.staticTrailingText.isNotBlank()) {
                        Spacer(modifier = Modifier.width(4.dp))
                        BuilderFixedText(exercise.staticTrailingText, exercise.staticTrailingPinyin)
                    }
                }
            }

            // Middle: Chips (1 or 2 rows)
            val expectedCount = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 1
            AdaptiveWordChipBank(
                wordChips = exercise.wordChips,
                selectedChips = selectedChips,
                maxSelections = expectedCount,
                isSubmitted = isSubmitted,
                onChipAdded = onChipAdded,
                ttsManager = ttsManager,
                usedContainerColor = Color(0x2E000000),
                modifier = Modifier.padding(horizontal = 2.dp)
            )

            // Bottom: Snail, Play, Chevron Audio Player Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Snail
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD4F5EC))
                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painter = painterResource(R.drawable.ic_snail), contentDescription = "Slow audio", tint = Color.Unspecified, modifier = Modifier.size(24.dp))
                }

                // Play
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD4F5EC))
                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.85f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Filled.PlayArrow, contentDescription = "Putar", tint = Color(0xFF00B386), modifier = Modifier.size(28.dp))
                }

                // Chevron Down
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD4F5EC))
                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.85f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Filled.KeyboardArrowDown, contentDescription = "Menu", tint = Color(0xFF00B386), modifier = Modifier.size(28.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FullTranslationSentenceBuilder(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?,
    preferredWords: List<Word> = emptyList()
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 24.dp),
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
            Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Dengarkan", tint = Color.White, modifier = Modifier.size(28.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        TranslatableIndonesianSentence(
            text = exercise.targetTranslation,
            preferredWords = preferredWords,
            ttsManager = ttsManager,
            exerciseContext = exercise,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark,
            modifier = Modifier.weight(1f)
        )
    }

    Spacer(modifier = Modifier.height(10.dp))

    val expectedSlots = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 4

    // Dynamic FlowRow drop zone where each chip and empty slot share an identical
    // fixed outer height (Rule 17) so all green underlines sit on one exact baseline.
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 110.dp)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        selectedChips.forEachIndexed { idx, chip ->
            val hanzi = chip.substringBefore(":")
            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
            Column(
                modifier = Modifier.height(BUILDER_SLOT_ROW_HEIGHT),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier
                        .heightIn(min = BUILDER_CHIP_BOX_HEIGHT)
                        .bouncyClick {
                            if (!isSubmitted) onChipRemovedAt(idx)
                        }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        if (pinyin.isNotBlank()) {
                            val slotPinyinSize = when {
                                pinyin.length >= 12 -> 11.sp
                                pinyin.length >= 9 -> 12.5.sp
                                pinyin.length >= 7 -> 13.5.sp
                                else -> 14.5.sp
                            }
                            Text(
                                text = pinyin,
                                fontSize = slotPinyinSize,
                                color = InkDark,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        val slotHanziSize = when {
                            hanzi.length >= 5 -> 17.sp
                            hanzi.length >= 4 -> 19.sp
                            hanzi.length >= 3 -> 21.sp
                            hanzi.length == 2 -> 23.sp
                            else -> 24.sp
                        }
                        Text(
                            text = hanzi,
                            fontFamily = AppFontFamily,
                            fontSize = slotHanziSize,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .width(52.dp)
                        .height(2.5.dp)
                        .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                )
            }
        }

        // Remaining empty slots
        val remainingSlots = maxOf(0, expectedSlots - selectedChips.size)
        repeat(remainingSlots) {
            Column(
                modifier = Modifier.height(BUILDER_SLOT_ROW_HEIGHT),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.width(52.dp).height(BUILDER_CHIP_BOX_HEIGHT))
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .width(52.dp)
                        .height(2.5.dp)
                        .background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp))
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(50.dp))

    AdaptiveWordChipBank(
        wordChips = exercise.wordChips,
        selectedChips = selectedChips,
        maxSelections = expectedSlots,
        isSubmitted = isSubmitted,
        onChipAdded = onChipAdded,
        ttsManager = ttsManager
    )

    Spacer(modifier = Modifier.height(24.dp))

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
        Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFFE0F2F1), modifier = Modifier.size(36.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(imageVector = Icons.Default.Keyboard, contentDescription = "Keyboard", tint = Color(0xFF00897B), modifier = Modifier.size(20.dp))
            }
        }
    }
}

// Rule 17: Uniform outer row height for all FlowRow items (filled slots, empty slots,
// static Hanzi+Pinyin text, and punctuation) so every green underline sits on 1 exact baseline.
private val BUILDER_SLOT_ROW_HEIGHT = 76.dp
private val BUILDER_CHIP_BOX_HEIGHT = 66.dp

@Composable
private fun BuilderSlot(
    index: Int,
    selectedChips: List<String>,
    width: androidx.compose.ui.unit.Dp = 50.dp,
    hasCommaAfter: Boolean = false,
    isSubmitted: Boolean,
    onChipRemovedAt: (Int) -> Unit
) {
    Column(
        modifier = Modifier.height(BUILDER_SLOT_ROW_HEIGHT),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.Bottom) {
            if (selectedChips.size > index) {
                val chip = selectedChips[index]
                val hanzi = chip.substringBefore(":")
                val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier
                        .wrapContentWidth()
                        .widthIn(min = width)
                        .heightIn(min = BUILDER_CHIP_BOX_HEIGHT)
                        .bouncyClick { if (!isSubmitted) onChipRemovedAt(index) }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        if (pinyin.isNotBlank()) {
                            val slotPinyinSize = when {
                                pinyin.length >= 12 -> 11.sp
                                pinyin.length >= 10 -> 12.sp
                                pinyin.length >= 8 -> 13.5.sp
                                else -> 15.sp
                            }
                            Text(
                                text = pinyin,
                                fontSize = slotPinyinSize,
                                color = InkDark,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        val slotHanziSize = when {
                            hanzi.length >= 5 -> 17.sp
                            hanzi.length >= 4 -> 19.sp
                            hanzi.length >= 3 -> 21.sp
                            hanzi.length == 2 -> 23.sp
                            else -> 25.sp
                        }
                        Text(
                            text = hanzi,
                            fontFamily = AppFontFamily,
                            fontSize = slotHanziSize,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            } else {
                Box(modifier = Modifier.width(width).height(BUILDER_CHIP_BOX_HEIGHT))
            }
            if (hasCommaAfter) {
                Text(text = " ，", fontFamily = AppFontFamily, fontSize = 22.sp, color = InkDark, modifier = Modifier.padding(bottom = 6.dp))
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(modifier = Modifier.width(width).height(2.5.dp).background(Color(0xFFFF7A1A), shape = RoundedCornerShape(2.dp)))
    }
}

@Composable
private fun BuilderFixedText(
    hanzi: String,
    pinyin: String = "",
    fontSize: Int = 25,
    alignment: Alignment.Horizontal = Alignment.CenterHorizontally
) {
    val punctuationChars = "，。？！,?.!"

    // Extract leading punctuation (e.g. "， ")
    val leadingPunct = hanzi.takeWhile { it in punctuationChars || it.isWhitespace() }
    val withoutLeading = hanzi.drop(leadingPunct.length)

    // Extract trailing punctuation (e.g. " ，", " 。", "？")
    val trailingPunct = withoutLeading.takeLastWhile { it in punctuationChars || it.isWhitespace() }
    val coreHanzi = withoutLeading.dropLast(trailingPunct.length)

    // Strip trailing/leading punctuation from pinyin as well
    val cleanPinyin = pinyin.trim().trim(*punctuationChars.toCharArray()).trim()

    Row(
        modifier = Modifier
            .height(BUILDER_SLOT_ROW_HEIGHT)
            .padding(bottom = 10.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.Start
    ) {
        if (leadingPunct.isNotBlank()) {
            Text(
                text = leadingPunct,
                fontFamily = AppFontFamily,
                fontSize = fontSize.sp,
                fontWeight = FontWeight.Bold,
                color = HanziColor,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }
        if (coreHanzi.isNotBlank()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (cleanPinyin.isNotBlank()) {
                    Text(text = cleanPinyin, fontSize = 15.sp, color = SlateGray)
                    Spacer(modifier = Modifier.height(2.dp))
                }
                Text(
                    text = coreHanzi,
                    fontFamily = AppFontFamily,
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Bold,
                    color = HanziColor
                )
            }
        }
        if (trailingPunct.isNotBlank()) {
            Text(
                text = trailingPunct,
                fontFamily = AppFontFamily,
                fontSize = fontSize.sp,
                fontWeight = FontWeight.Bold,
                color = HanziColor,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }
    }
}

@Composable
private fun Layout_u1_l2_p2_q4(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 66.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = " ，", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
        Spacer(modifier = Modifier.width(6.dp))
        BuilderFixedText("你好", "nǐhǎo", 24)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = " ，", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
        Spacer(modifier = Modifier.width(6.dp))
        BuilderFixedText("我", "wǒ", 24)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(1, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
    }
    Spacer(modifier = Modifier.height(18.dp))
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(2, selectedChips, 66.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(3, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = " 。", fontFamily = AppFontFamily, fontSize = 24.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l3_p1_q10(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(12.dp))
        BuilderFixedText("是 学生", "shì xuéshēng")
        Spacer(modifier = Modifier.width(12.dp))
        BuilderSlot(1, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = " ？", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l3_p2_q9(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(0, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(1, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(10.dp))
            BuilderFixedText("是 印度尼西亚", "shì  yìndùníxīyà")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            BuilderFixedText("人 。", "rén", alignment = Alignment.Start)
        }
    }
}

@Composable
private fun Layout_u1_l4_p1_q1(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(1, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(10.dp))
        BuilderFixedText("老师", "lǎoshī")
        Spacer(modifier = Modifier.width(10.dp))
        BuilderSlot(2, selectedChips, 50.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = " ？", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l4_p2_q2(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderFixedText("王飞 ，", "WángFēi", alignment = Alignment.Start)
        Spacer(modifier = Modifier.width(12.dp))
        BuilderSlot(0, selectedChips, 62.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = " 。", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l5_p1_q1(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderFixedText("布迪", "Bùdí")
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(1, selectedChips, 58.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(2, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = " ？", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l5_p2_q1(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderFixedText("王飞", "WángFēi")
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(2, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = " ？", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u1_l5_p2_q4(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderFixedText("王飞", "WángFēi")
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(2, selectedChips, 58.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(3, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = " 。", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
        }
    }
}

@Composable
private fun Layout_u2_p1_q10(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderFixedText("他们", "Tāmen")
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(2, selectedChips, 58.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderFixedText(" 。", "")
        }
    }
}

@Composable
private fun Layout_u1_l4_p2_q4(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderSlot(2, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(8.dp))
        BuilderFixedText("学生", "xuéshēng")
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = " 。", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u2_s3_p1_q10(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderSlot(0, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(10.dp))
        BuilderFixedText("是 我 们 的", "shì wǒ men de")
        Spacer(modifier = Modifier.width(10.dp))
        BuilderSlot(1, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(10.dp))
        BuilderFixedText("吗？", "ma")
    }
}

@Composable
private fun Layout_u2_s3_p2_q10(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
        BuilderFixedText("你的", "Nǐ de")
        Spacer(modifier = Modifier.width(10.dp))
        BuilderSlot(0, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(10.dp))
        BuilderFixedText("是", "shì")
        Spacer(modifier = Modifier.width(10.dp))
        BuilderSlot(1, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = "？", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
    }
}

@Composable
private fun Layout_u2_s4_p1_q3(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(2, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(10.dp))
            BuilderFixedText("的 女朋友", "de nǚpéngyou")
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            BuilderFixedText("吗？", "ma", alignment = Alignment.Start)
        }
    }
}

@Composable
private fun Layout_u2_s4_p1_q7(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(0, selectedChips, 46.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderFixedText("不", "bú")
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(1, selectedChips, 46.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderFixedText("我", "wǒ")
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(2, selectedChips, 46.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderFixedText("的", "de")
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(3, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = " 。", fontFamily = AppFontFamily, fontSize = 25.sp, color = HanziColor, modifier = Modifier.padding(bottom = 6.dp))
        }
    }
}

@Composable
private fun Layout_u2_s4_p3_q7(selectedChips: List<String>, isSubmitted: Boolean, onChipRemovedAt: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom) {
            BuilderSlot(0, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(10.dp))
            BuilderFixedText("是 王飞", "shì WángFēi")
            Spacer(modifier = Modifier.width(10.dp))
            BuilderSlot(1, selectedChips, 48.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
            Spacer(modifier = Modifier.width(8.dp))
            BuilderSlot(2, selectedChips, 54.dp, isSubmitted = isSubmitted, onChipRemovedAt = onChipRemovedAt)
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            BuilderFixedText("吗？", "ma", alignment = Alignment.Start)
        }
    }
}

@Composable
private fun Layout_DefaultSlots(
    exercise: Exercise,
    selectedChips: List<String>,
    expectedSlots: Int,
    isSubmitted: Boolean,
    onChipRemovedAt: (Int) -> Unit
) {
    val slotWidth = when {
        expectedSlots == 1 -> 68.dp
        expectedSlots >= 6 -> 42.dp
        expectedSlots >= 5 -> 44.dp
        expectedSlots >= 4 -> 48.dp
        else -> 52.dp
    }

    if (exercise.hasSlotsOnLine2) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            BuilderFixedText(exercise.staticLeadingText, exercise.staticLeadingPinyin, alignment = Alignment.Start)
        }
        Spacer(modifier = Modifier.height(20.dp))
    }

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.Start),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (exercise.staticLeadingText.isNotBlank() && !exercise.hasSlotsOnLine2) {
            BuilderFixedText(exercise.staticLeadingText, exercise.staticLeadingPinyin)
            Spacer(modifier = Modifier.width(6.dp))
        } else if (exercise.id == "u1_p1_q9") {
            BuilderFixedText("你好 ，", "Nǐhǎo")
            Spacer(modifier = Modifier.width(8.dp))
            BuilderFixedText("王飞 ，", "WángFēi")
            Spacer(modifier = Modifier.width(8.dp))
        }

        for (slotIdx in 0 until expectedSlots) {
            val hasComma = (slotIdx == 0 && exercise.hasCommaAfterSlot1)
            BuilderSlot(
                index = slotIdx,
                selectedChips = selectedChips,
                width = slotWidth,
                hasCommaAfter = hasComma,
                isSubmitted = isSubmitted,
                onChipRemovedAt = onChipRemovedAt
            )
        }

        if (exercise.staticTrailingText.isNotBlank() && exercise.id != "u1_p1_q9") {
            Spacer(modifier = Modifier.width(6.dp))
            BuilderFixedText(exercise.staticTrailingText, exercise.staticTrailingPinyin, alignment = Alignment.Start)
        }
    }

    if (exercise.hasTrailingLine2 || exercise.id == "u1_p1_q9") {
        val line2Text = if (exercise.trailingLine2Text.isNotBlank()) exercise.trailingLine2Text else "布迪 。"
        val line2Pinyin = if (exercise.trailingLine2Pinyin.isNotBlank()) exercise.trailingLine2Pinyin else "Bùdí"
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            BuilderFixedText(line2Text, line2Pinyin, alignment = Alignment.Start)
        }
    }
}

@Composable
fun StandardSentenceBuilder(
    exercise: Exercise,
    selectedChips: List<String>,
    onChipAdded: (String) -> Unit,
    onChipRemovedAt: (Int) -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?,
    preferredWords: List<Word> = emptyList()
) {
    val expectedSlots = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 1
    TranslatableIndonesianSentence(
        text = exercise.targetTranslation,
        preferredWords = preferredWords,
        ttsManager = ttsManager,
        exerciseContext = exercise,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = InkDark,
        modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 32.dp)
    )

    when (exercise.id) {
        "u1_l2_p2_q4" -> Layout_u1_l2_p2_q4(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l3_p1_q10" -> Layout_u1_l3_p1_q10(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l3_p2_q9" -> Layout_u1_l3_p2_q9(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l4_p1_q1" -> Layout_u1_l4_p1_q1(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l4_p2_q2" -> Layout_u1_l4_p2_q2(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l5_p1_q1" -> Layout_u1_l5_p1_q1(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l5_p2_q1" -> Layout_u1_l5_p2_q1(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l5_p2_q4" -> Layout_u1_l5_p2_q4(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_p1_q10" -> Layout_u2_p1_q10(selectedChips, isSubmitted, onChipRemovedAt)
        "u1_l4_p2_q4" -> Layout_u1_l4_p2_q4(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_s3_p1_q10" -> Layout_u2_s3_p1_q10(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_s3_p2_q10" -> Layout_u2_s3_p2_q10(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_s4_p1_q3" -> Layout_u2_s4_p1_q3(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_s4_p1_q7" -> Layout_u2_s4_p1_q7(selectedChips, isSubmitted, onChipRemovedAt)
        "u2_s4_p3_q7" -> Layout_u2_s4_p3_q7(selectedChips, isSubmitted, onChipRemovedAt)
        else -> Layout_DefaultSlots(exercise, selectedChips, expectedSlots, isSubmitted, onChipRemovedAt)
    }


    Spacer(modifier = Modifier.height(if (exercise.wordChips.size > 5) 60.dp else 110.dp))

    AdaptiveWordChipBank(
        wordChips = exercise.wordChips,
        selectedChips = selectedChips,
        maxSelections = expectedSlots,
        isSubmitted = isSubmitted,
        onChipAdded = onChipAdded,
        ttsManager = ttsManager
    )
}

@Composable
fun DialogueBuilderExercise(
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
        // Speaker A (User Response Drop Slot on Left)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.Start
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFFD54F),
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = Icons.Default.Face, contentDescription = null, tint = DeepNavy, modifier = Modifier.size(26.dp))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFE2E8F0),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, tint = SlateGray, modifier = Modifier.size(18.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Speech bubble with drop zone
            Surface(
                shape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.5.dp)
                            .align(Alignment.BottomCenter)
                            .background(Color(0xFF80CBC4))
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.CenterStart)
                            .padding(bottom = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        selectedChips.forEachIndexed { idx, chip ->
                            val hanzi = chip.substringBefore(":")
                            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White,
                                shadowElevation = 2.dp,
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                                modifier = Modifier.bouncyClick {
                                    if (!isSubmitted) onChipRemovedAt(idx)
                                }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    if (pinyin.isNotBlank()) {
                                        Text(text = pinyin, fontSize = 14.5.sp, color = InkDark)
                                    }
                                    Text(text = hanzi, fontFamily = AppFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = InkDark)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Speaker B (Response on Right)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Surface(
                shape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomEnd = 18.dp, bottomStart = 18.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Wǒ bú shì yīshēng", fontSize = 14.sp, color = SlateGray)
                        Text(text = "我不是 医生 。", fontFamily = AppFontFamily, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = HanziColor)
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFFCC80),
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(painter = painterResource(R.drawable.ic_person_murid), contentDescription = null, tint = Color.Unspecified, modifier = Modifier.size(30.dp))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = CircleShape,
                    color = Color(0xFF25B5BD),
                    modifier = Modifier
                        .size(32.dp)
                        .bouncyClick { ttsManager?.speak("我不是医生。") }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(50.dp))

    val expectedCount = if (exercise.correctAnswer.contains(",")) exercise.correctAnswer.split(",").size else 4
    AdaptiveWordChipBank(
        wordChips = exercise.wordChips,
        selectedChips = selectedChips,
        maxSelections = expectedCount,
        isSubmitted = isSubmitted,
        onChipAdded = onChipAdded,
        ttsManager = ttsManager
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdaptiveWordChipBank(
    wordChips: List<String>,
    selectedChips: List<String>,
    maxSelections: Int,
    isSubmitted: Boolean,
    onChipAdded: (String) -> Unit,
    ttsManager: TtsManager?,
    usedContainerColor: Color = Color(0xFFE2E8F0),
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        wordChips.forEach { chip ->
            val isUsed = selectedChips.contains(chip)
            val hanzi = chip.substringBefore(":")
            val pinyin = if (chip.contains(":")) chip.substringAfter(":") else ""

            val chipPinyinSize = when {
                pinyin.length >= 12 -> 11.sp
                pinyin.length >= 9 -> 12.5.sp
                pinyin.length >= 7 -> 13.5.sp
                else -> 14.5.sp
            }
            val chipHanziSize = when {
                hanzi.length >= 5 -> 17.sp
                hanzi.length >= 4 -> 19.sp
                hanzi.length >= 3 -> 21.sp
                hanzi.length == 2 -> 23.sp
                else -> 25.sp
            }

            if (isUsed) {
                // Transparent slot with crisp dashed border (no solid gray box!)
                Box(
                    modifier = Modifier
                        .wrapContentWidth()
                        .widthIn(min = 64.dp)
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
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .alpha(0f)
                            .padding(horizontal = 18.dp, vertical = 12.dp)
                    ) {
                        if (pinyin.isNotBlank()) {
                            Text(
                                text = pinyin,
                                fontFamily = AppFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = chipPinyinSize,
                                color = InkDark,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        Text(
                            text = hanzi,
                            fontFamily = if (pinyin.isBlank()) AppFontFamily else KaiTiFontFamily,
                            fontSize = if (pinyin.isBlank()) 15.sp else chipHanziSize,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF0ECE6)),
                    modifier = Modifier
                        .wrapContentWidth()
                        .widthIn(min = 64.dp)
                        .heightIn(min = 54.dp)
                        .shadow(
                            elevation = 4.dp,
                            shape = RoundedCornerShape(16.dp),
                            ambientColor = Color(0x14000000),
                            spotColor = Color(0x14000000)
                        )
                        .bouncyClick {
                            if (!isSubmitted && selectedChips.size < maxSelections) {
                                onChipAdded(chip)
                                ttsManager?.speak(hanzi)
                            }
                        }
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                    ) {
                        if (pinyin.isNotBlank()) {
                            Text(
                                text = pinyin,
                                fontFamily = AppFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = chipPinyinSize,
                                color = InkDark,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        Text(
                            text = hanzi,
                            fontFamily = if (pinyin.isBlank()) AppFontFamily else KaiTiFontFamily,
                            fontSize = if (pinyin.isBlank()) 15.sp else chipHanziSize,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}
