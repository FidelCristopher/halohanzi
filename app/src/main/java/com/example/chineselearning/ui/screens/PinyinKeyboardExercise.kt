package com.example.chineselearning.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.audio.TtsManager
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.Word
import com.example.chineselearning.ui.components.TranslatableIndonesianSentence
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.*
import java.text.Normalizer
import kotlin.random.Random

private fun stripPinyinTonesForMatch(raw: String): String {
    val decomposed = Normalizer.normalize(raw.trim().lowercase(), Normalizer.Form.NFD)
    val noMarks = decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
    return noMarks.replace("ü", "u").replace("v", "u").replace(" ", "")
}

@Composable
fun PinyinKeyboardExercise(
    exercise: Exercise,
    typedPinyin: String,
    onKeyTyped: (String) -> Unit,
    onBackspace: () -> Unit,
    isSubmitted: Boolean,
    ttsManager: TtsManager?,
    preferredWords: List<Word> = emptyList()
) {
    // Blinking cursor animation
    val infiniteTransition = rememberInfiniteTransition(label = "cursor")
    val cursorAlpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cursorAlpha"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Exercise Specific Prompts
        if (exercise.id == "u1_l5_p1_q3") {
            // Soal 3: Audio controls at top
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 28.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.Start),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Large emerald speaker button
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFF00C48C))
                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Audio",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }

                // Mint snail button
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFFD4F5EC))
                        .bouncyClick { ttsManager?.speak(exercise.audioToSpeak, speedRate = 0.55f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_snail),
                        contentDescription = "Slow audio",
                        tint = Color(0xFF00B386),
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Two-line sentence with pinyin slot
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Line 1: [Slot: 你好 / nǐhǎo] ， wǒ/我 jiào/叫 Bùdí/布迪 ， wǒ/我 shì/是
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Start
                ) {
                    // Blank typing slot
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = typedPinyin,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DeepNavy
                            )
                            if (!isSubmitted) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(18.dp)
                                        .background(DeepNavy.copy(alpha = cursorAlpha))
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(60.dp)
                                .height(2.5.dp)
                                .background(Color(0xFF00C48C), shape = RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "你好",
                            fontFamily = KaiTiFontFamily,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Normal,
                            color = HanziColor
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "，", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor, modifier = Modifier.padding(bottom = 4.dp))
                    Spacer(modifier = Modifier.width(6.dp))

                    // wǒ / 我
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "wǒ", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "我", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // jiào / 叫
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "jiào", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "叫", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Bùdí / 布迪
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Bùdí", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "布迪", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "，", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor, modifier = Modifier.padding(bottom = 4.dp))
                    Spacer(modifier = Modifier.width(6.dp))

                    // wǒ / 我
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "wǒ", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "我", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // shì / 是
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "shì", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "是", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }
                }

                // Line 2: yīshēng / 医生 。
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(text = "yīshēng", fontSize = 14.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "医生 。", fontFamily = KaiTiFontFamily, fontSize = 24.sp, color = HanziColor)
                    }
                }
            }
        } else if (exercise.id == "u1_l5_p1_q7" || exercise.id == "u1_l5_p2_q7") {
            // Soal 7: Lengkapi terjemahan
            if (exercise.targetTranslation.isNotBlank()) {
                Text(
                    text = exercise.targetTranslation,
                    fontSize = 19.sp,
                    color = DeepNavy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 28.dp),
                    textAlign = TextAlign.Start
                )
            }

            if (exercise.id == "u1_l5_p2_q7") {
                // tā / 她 [Slot: shì / 是] Zhōngguó / 中国 rén / 人 。
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Start
                ) {
                    // tā / 她
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "tā", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "她", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // Blank typing slot for shì above 是
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = typedPinyin,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DeepNavy
                            )
                            if (!isSubmitted) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(18.dp)
                                        .background(DeepNavy.copy(alpha = cursorAlpha))
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(55.dp)
                                .height(2.5.dp)
                                .background(Color(0xFF00C48C), shape = RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "是",
                            fontFamily = KaiTiFontFamily,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Normal,
                            color = HanziColor
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // Zhōngguó / 中国
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Zhōngguó", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "中国", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // rén / 人
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "rén", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "人", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = " 。",
                        fontFamily = KaiTiFontFamily,
                        fontSize = 25.sp,
                        color = HanziColor,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
            } else {
                // tā / 他 [Slot: bú / 不] jiào / 叫 Bùdí / 布迪 。
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Start
                ) {
                    // tā / 他
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "tā", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "他", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // Blank typing slot for bú above 不
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = typedPinyin,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DeepNavy
                            )
                            if (!isSubmitted) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(18.dp)
                                        .background(DeepNavy.copy(alpha = cursorAlpha))
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(55.dp)
                                .height(2.5.dp)
                                .background(Color(0xFF00C48C), shape = RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "不",
                            fontFamily = KaiTiFontFamily,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Normal,
                            color = HanziColor
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // jiào / 叫
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "jiào", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "叫", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    // Bùdí / 布迪
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Bùdí", fontSize = 15.sp, color = SlateGray)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "布迪", fontFamily = KaiTiFontFamily, fontSize = 25.sp, color = HanziColor)
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = " 。",
                        fontFamily = KaiTiFontFamily,
                        fontSize = 25.sp,
                        color = HanziColor,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
            }
        } else {
            // GENERIC MODULAR PINYIN KEYBOARD LAYOUT FOR ALL EXERCISES
            if (exercise.targetTranslation.isNotBlank()) {
                TranslatableIndonesianSentence(
                    text = exercise.targetTranslation,
                    preferredWords = preferredWords,
                    ttsManager = ttsManager,
                    hidePinyin = false,
                    exerciseContext = exercise,
                    fontSize = 19.sp,
                    color = DeepNavy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 20.dp)
                )
            }

            if (exercise.audioToSpeak.isNotBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF00C48C))
                            .bouncyClick { ttsManager?.speak(exercise.audioToSpeak) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Audio",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            // Interactive Sentence with Pinyin Slot (Aligned per word token, Rule 21: never leak target pinyin)
            val punctuationChars = "，。？！,?.!："
            val hzTokens = exercise.targetHanzi.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }
            val pyTokens = exercise.targetPinyin.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }
            val answerStripped = stripPinyinTonesForMatch(exercise.correctAnswer)

            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                hzTokens.forEachIndexed { idx, hzToken ->
                    val pyToken = pyTokens.getOrNull(idx) ?: ""
                    val cleanPy = pyToken.trim().trim(*punctuationChars.toCharArray()).trim()
                    val isSlot = hzTokens.size == 1 ||
                        pyToken.contains("____") ||
                        (answerStripped.isNotBlank() && stripPinyinTonesForMatch(cleanPy) == answerStripped)

                    val leadingPunct = hzToken.takeWhile { it in punctuationChars }
                    val withoutLeading = hzToken.drop(leadingPunct.length)
                    val trailingPunct = withoutLeading.takeLastWhile { it in punctuationChars }
                    val coreHanzi = withoutLeading.dropLast(trailingPunct.length)

                    Row(verticalAlignment = Alignment.Bottom) {
                        if (leadingPunct.isNotBlank()) {
                            Text(
                                text = leadingPunct,
                                fontFamily = KaiTiFontFamily,
                                fontSize = 25.sp,
                                color = HanziColor,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }

                        if (isSlot) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.height(28.dp)
                                ) {
                                    Text(
                                        text = typedPinyin,
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = DeepNavy
                                    )
                                    if (!isSubmitted) {
                                        Box(
                                            modifier = Modifier
                                                .width(2.dp)
                                                .height(20.dp)
                                                .background(DeepNavy.copy(alpha = cursorAlpha))
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    modifier = Modifier
                                        .width(maxOf(58.dp, (typedPinyin.length * 14).dp))
                                        .height(2.5.dp)
                                        .background(Color(0xFF00C48C), shape = RoundedCornerShape(2.dp))
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = coreHanzi,
                                    fontFamily = KaiTiFontFamily,
                                    fontSize = 25.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = HanziColor
                                )
                            }
                        } else if (coreHanzi.isNotBlank()) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                if (cleanPy.isNotBlank()) {
                                    Text(
                                        text = pyToken.trim().trim(*punctuationChars.toCharArray()),
                                        fontSize = 15.sp,
                                        color = SlateGray
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                }
                                Text(
                                    text = coreHanzi,
                                    fontFamily = KaiTiFontFamily,
                                    fontSize = 25.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = HanziColor
                                )
                            }
                        }

                        if (trailingPunct.isNotBlank()) {
                            Text(
                                text = trailingPunct,
                                fontFamily = KaiTiFontFamily,
                                fontSize = 25.sp,
                                color = HanziColor,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f, fill = false))
        Spacer(modifier = Modifier.height(60.dp))

        // On-screen Pinyin Keyboard (Rule 21: deterministically shuffled so keys never leak answer order)
        val keys = remember(exercise.id, exercise.keyboardKeys) {
            exercise.keyboardKeys.shuffled(Random(exercise.id.hashCode()))
        }
        val row1Keys = keys.take(6)
        val row2Keys = keys.drop(6)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row 1: up to 6 Keys
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                row1Keys.forEach { key ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .bouncyClick {
                                if (!isSubmitted) onKeyTyped(key)
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = key,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Medium,
                                color = DeepNavy
                            )
                        }
                    }
                }
            }

            // Row 2: remaining Keys (3 centered for 9-key layouts, or up to 6 full-width for 12-key layouts)
            if (row2Keys.isNotEmpty()) {
                val useFullRowWeights = row2Keys.size >= 5
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        if (useFullRowWeights) 8.dp else 10.dp,
                        Alignment.CenterHorizontally
                    )
                ) {
                    row2Keys.forEach { key ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            shadowElevation = 2.dp,
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            modifier = (if (useFullRowWeights) Modifier.weight(1f) else Modifier.width(54.dp))
                                .height(52.dp)
                                .bouncyClick {
                                    if (!isSubmitted) onKeyTyped(key)
                                }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = key,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = DeepNavy
                                )
                            }
                        }
                    }
                }
            }

            // Row 3: Toggle '文 / A' on left, Backspace on right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Toggle mode
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFE2E8F0),
                    modifier = Modifier
                        .width(66.dp)
                        .height(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "文 / A",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SlateGray
                        )
                    }
                }

                // Backspace
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFD6DBE1),
                    modifier = Modifier
                        .width(66.dp)
                        .height(48.dp)
                        .bouncyClick {
                            if (!isSubmitted) onBackspace()
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Backspace,
                            contentDescription = "Hapus",
                            tint = DeepNavy,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}
