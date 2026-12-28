package com.example.chineselearning.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.data.model.Sentence
import com.example.chineselearning.data.model.WordToken
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KaraokeSentenceCard(
    sentence: Sentence,
    index: Int,
    isActive: Boolean,
    showPinyin: Boolean,
    showTranslation: Boolean,
    onPlayAudio: () -> Unit,
    onTokenClick: (WordToken) -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) HanziMint else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isActive) 2.dp else 0.5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            // Header: sentence status & speaker icon
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isActive) HanziGreen else LightSlate),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${index + 1}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isActive) Color.White else SlateGray
                        )
                    }

                    if (isActive) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Playing...",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = HanziGreenDark
                        )
                    }
                }

                FilledTonalIconButton(
                    onClick = onPlayAudio,
                    modifier = Modifier.size(30.dp),
                    colors = IconButtonDefaults.filledTonalIconButtonColors(
                        containerColor = if (isActive) HanziGreen else LightSlate,
                        contentColor = if (isActive) Color.White else SlateGray
                    )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Read Sentence",
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            val (speaker, parsedItems) = remember(sentence.hanzi, sentence.pinyin, sentence.tokens) {
                parseSentenceItems(sentence.hanzi, sentence.pinyin, sentence.tokens)
            }

            // Ruby Pinyin Text Flow (Character & Token Aligned)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (speaker != null) {
                    SpeakerBadge(speaker = speaker, showPinyin = showPinyin, isActive = isActive)
                }

                parsedItems.forEach { item ->
                    when (item) {
                        is SentenceItem.Token -> {
                            TokenChip(
                                token = item.token,
                                trailingPunct = item.trailingPunct,
                                showPinyin = showPinyin,
                                isActive = isActive,
                                onClick = { onTokenClick(item.token) }
                            )
                        }
                        is SentenceItem.Punct -> {
                            PunctuationMark(
                                punct = item.text,
                                showPinyin = showPinyin,
                                isActive = isActive
                            )
                        }
                    }
                }
            }

            // Translation line
            if (showTranslation) {
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(color = if (isActive) Color(0xFFC7EEDB) else LightSlate, thickness = 0.8.dp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = sentence.translation,
                    fontSize = 13.sp,
                    color = if (isActive) DeepNavy else SlateGray,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

internal sealed interface SentenceItem {
    data class Token(val token: WordToken, val trailingPunct: String = "") : SentenceItem
    data class Punct(val text: String) : SentenceItem
}

internal fun isCjkHanzi(c: Char): Boolean = c in '\u4e00'..'\u9fff'

/**
 * Extracts pure Mandarin pinyin syllables from a full sentence pinyin string,
 * ignoring punctuation and literal digits/non-pinyin tokens.
 */
internal fun extractSentencePinyinSyllables(pinyin: String): List<String> {
    if (pinyin.isBlank()) return emptyList()
    // Replace punctuation with spaces, keep letters, tone-marked vowels, apostrophes, and digits
    val cleaned = pinyin
        .replace(Regex("[^\\p{L}\\d\\s'’]+"), " ")
        .trim()
    if (cleaned.isEmpty()) return emptyList()

    val rawTokens = cleaned.split(Regex("\\s+")).filter { it.isNotBlank() }
    val syllables = mutableListOf<String>()
    for (tok in rawTokens) {
        // Skip pure numbers (e.g. "2025", "38", "1513" if written as digits in pinyin)
        if (tok.all { it.isDigit() }) continue
        // Split mixed digit+letter or concatenated syllables
        val letterParts = Regex("[\\p{L}'’]+").findAll(tok).map { it.value }.toList()
        for (part in letterParts) {
            val split = PinyinSyllableSplitter.splitSyllables(part)
            if (split.isNotEmpty()) {
                syllables.addAll(split)
            } else {
                syllables.add(part)
            }
        }
    }
    return syllables
}

/**
 * Aligns [sentencePinyin] syllables to each character index in [body].
 * Handles both:
 *  - digits spelled out as pinyin syllables (e.g. "1513号房" <-> "yī wǔ yī sān hào fáng")
 *  - digits kept as literal numbers in pinyin (e.g. "2025年" <-> "2025 nián")
 */
internal fun alignPinyinToBody(body: String, sentencePinyin: String): Array<String> {
    val result = Array(body.length) { "" }
    if (body.isEmpty() || sentencePinyin.isBlank()) return result

    val syllables = extractSentencePinyinSyllables(sentencePinyin)
    if (syllables.isEmpty()) return result

    val hanziIndices = mutableListOf<Int>()
    val hanziAndDigitIndices = mutableListOf<Int>()
    for (i in body.indices) {
        val c = body[i]
        if (isCjkHanzi(c)) {
            hanziIndices.add(i)
            hanziAndDigitIndices.add(i)
        } else if (c.isDigit()) {
            hanziAndDigitIndices.add(i)
        }
    }

    // Case 1: Exact match with Hanzi + digits (e.g. "1513号房..." -> "yī wǔ yī sān hào fáng...")
    if (syllables.size == hanziAndDigitIndices.size) {
        for (k in hanziAndDigitIndices.indices) {
            result[hanziAndDigitIndices[k]] = syllables[k]
        }
        return result
    }

    // Case 2: Exact match with Hanzi only (e.g. "2025年" -> "2025 nián")
    if (syllables.size == hanziIndices.size) {
        for (k in hanziIndices.indices) {
            result[hanziIndices[k]] = syllables[k]
        }
        return result
    }

    // Case 3: Approximate alignment (handles Latin words like "Punch"/"AA" or minor count drift)
    val includeDigits = syllables.size > hanziIndices.size
    val targetIndices = if (includeDigits) hanziAndDigitIndices else hanziIndices
    val count = minOf(syllables.size, targetIndices.size)
    for (k in 0 until count) {
        result[targetIndices[k]] = syllables[k]
    }
    return result
}

internal fun parseSentenceItems(
    hanzi: String,
    pinyin: String = "",
    tokens: List<WordToken>
): Pair<String?, List<SentenceItem>> {
    val trimmed = hanzi.trim()
    var speaker: String? = null
    var startIdx = 0

    val speakerRegex = Regex("^[A-Za-z0-9]+[:：]\\s*")
    val match = speakerRegex.find(trimmed)
    if (match != null) {
        speaker = match.value.trim().replace('：', ':')
        startIdx = match.range.last + 1
    }

    val body = trimmed.substring(startIdx)
    val cleanPinyin = if (speaker != null) {
        pinyin.trim().replaceFirst(Regex("^[A-Za-z0-9]+[:：]\\s*"), "")
    } else {
        pinyin.trim()
    }
    val charPinyins = alignPinyinToBody(body, cleanPinyin)

    // Build non-overlapping token match map strictly within `body` (never insert orphan tokens)
    val validTokens = tokens.filter { it.hanzi.isNotBlank() && body.contains(it.hanzi) }
    val matchedTokenAt = HashMap<Int, WordToken>()
    var scan = 0
    while (scan < body.length) {
        val best = validTokens
            .filter { body.startsWith(it.hanzi, scan) }
            .maxByOrNull { it.hanzi.length }
        if (best != null) {
            matchedTokenAt[scan] = best
            scan += best.hanzi.length
        } else {
            scan++
        }
    }

    val items = mutableListOf<SentenceItem>()
    val trailingPunctChars = "，。？！：；”’、…"
    var i = 0
    while (i < body.length) {
        val ch = body[i]
        if (ch.isWhitespace()) {
            i++
            continue
        }

        val matched = matchedTokenAt[i]
        if (matched != null) {
            val endIdx = i + matched.hanzi.length
            val alignedSlice = (i until endIdx)
                .map { charPinyins[it] }
                .filter { it.isNotBlank() }
                .joinToString(" ")
            val effectiveToken = if (matched.pinyin.isNotBlank()) {
                matched
            } else {
                matched.copy(pinyin = alignedSlice)
            }
            i = endIdx
            val punctBuf = StringBuilder()
            while (i < body.length && trailingPunctChars.contains(body[i])) {
                punctBuf.append(body[i])
                i++
            }
            items.add(SentenceItem.Token(effectiveToken, trailingPunct = punctBuf.toString()))
        } else if (isCjkHanzi(ch)) {
            val charStr = ch.toString()
            val alignedPy = charPinyins[i]
            val lookup = LearningRepository.findToken(charStr)
            val effectiveToken = if (alignedPy.isNotBlank()) {
                lookup.copy(pinyin = alignedPy)
            } else {
                lookup
            }
            i++
            val punctBuf = StringBuilder()
            while (i < body.length && trailingPunctChars.contains(body[i])) {
                punctBuf.append(body[i])
                i++
            }
            items.add(SentenceItem.Token(effectiveToken, trailingPunct = punctBuf.toString()))
        } else {
            // Non-Hanzi run (digits, Latin words, punctuation)
            val buf = StringBuilder()
            while (i < body.length && !isCjkHanzi(body[i]) && !body[i].isWhitespace() && !matchedTokenAt.containsKey(i)) {
                buf.append(body[i])
                i++
            }
            val text = buf.toString().trim()
            if (text.isNotEmpty()) {
                items.add(SentenceItem.Punct(text))
            }
        }
    }

    return Pair(speaker, items)
}

private fun splitPinyinIntoSyllables(pinyin: String, targetCount: Int): List<String> {
    if (targetCount <= 0) return emptyList()
    val clean = pinyin.trim()
    if (clean.isBlank()) return List(targetCount) { "" }

    val parts = clean.split(Regex("\\s+")).filter { it.isNotBlank() }
    if (parts.size == targetCount) {
        return parts
    }

    if (targetCount == 1) {
        return listOf(clean)
    }

    val vowelClusterRegex = Regex("[aāáǎàeēéěèiīíǐìoōóǒòuūúǔùüǖǘǚǜAĀÁǍÀEĒÉĚÈIĪÍǏÌOŌÓǑÒUŪÚǓÙÜǕǗǙǛ]+", RegexOption.IGNORE_CASE)
    val matches = vowelClusterRegex.findAll(clean).toList()

    if (matches.size == targetCount) {
        val cuts = mutableListOf(0)
        for (i in 1 until matches.size) {
            val prevEnd = matches[i - 1].range.last + 1
            val currStart = matches[i].range.first
            val between = clean.substring(prevEnd, currStart)
            val lowerBetween = between.lowercase()

            val cut = when {
                lowerBetween.endsWith("zh") || lowerBetween.endsWith("ch") || lowerBetween.endsWith("sh") -> {
                    currStart - 2
                }
                lowerBetween.isNotEmpty() && "bpmfdtnlgkhjqxrzcsyw".contains(lowerBetween.last()) -> {
                    if (lowerBetween.contains("ng")) {
                        prevEnd + lowerBetween.indexOf("ng") + 2
                    } else if (lowerBetween.length >= 2 && (lowerBetween.first() == 'n' || lowerBetween.first() == 'r') && "bpmfdtnlgkhjqxrzcsyw".contains(lowerBetween[1])) {
                        prevEnd + 1
                    } else {
                        currStart - 1
                    }
                }
                else -> {
                    if (lowerBetween.contains("ng")) {
                        prevEnd + lowerBetween.indexOf("ng") + 2
                    } else if (lowerBetween.contains("n") && !lowerBetween.startsWith("zh") && !lowerBetween.startsWith("ch") && !lowerBetween.startsWith("sh")) {
                        prevEnd + lowerBetween.indexOf("n") + 1
                    } else {
                        prevEnd
                    }
                }
            }
            cuts.add(cut)
        }
        cuts.add(clean.length)
        val result = mutableListOf<String>()
        for (i in 0 until cuts.size - 1) {
            result.add(clean.substring(cuts[i], cuts[i + 1]).trim())
        }
        return result
    }

    if (parts.isNotEmpty()) {
        val res = ArrayList<String>()
        for (i in 0 until targetCount) {
            if (i < parts.size) res.add(parts[i]) else res.add("")
        }
        return res
    }

    return List(targetCount) { if (it == 0) clean else "" }
}

@Composable
fun TokenChip(
    token: WordToken,
    trailingPunct: String = "",
    showPinyin: Boolean,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isNumberOnly = remember(token.hanzi) {
        token.hanzi.all { it.isDigit() || it == '.' }
    }
    val syllables = remember(token.pinyin, token.hanzi, isNumberOnly) {
        if (isNumberOnly) emptyList() else splitPinyinIntoSyllables(token.pinyin, token.hanzi.length)
    }

    Row(
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.Center
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color.Transparent,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick
                )
                .padding(horizontal = 1.dp, vertical = 1.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center
            ) {
                if (isNumberOnly) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 2.dp)
                    ) {
                        if (showPinyin) {
                            Spacer(modifier = Modifier.height(15.dp))
                        }
                        Text(
                            text = token.hanzi,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isActive) ActiveSentenceGreen else HanziColor
                        )
                    }
                } else {
                    token.hanzi.forEachIndexed { index, char ->
                        val pinyinSyllable = syllables.getOrElse(index) { "" }
                        RubyUnit(
                            character = char.toString(),
                            pinyin = pinyinSyllable,
                            showPinyin = showPinyin,
                            isActive = isActive
                        )
                    }
                }
            }
        }

        if (trailingPunct.isNotEmpty()) {
            PunctuationMark(
                punct = trailingPunct,
                showPinyin = showPinyin,
                isActive = isActive
            )
        }
    }
}

@Composable
private fun RubyUnit(
    character: String,
    pinyin: String,
    showPinyin: Boolean,
    isActive: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = 2.dp)
    ) {
        if (showPinyin) {
            Text(
                text = pinyin,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                // Warm golden-brown pinyin like Mandarin Bean, turning active green when audio plays
                color = if (isActive) HanziGreenDark else Color(0xFFB58900),
                maxLines = 1
            )
        }
        Text(
            text = character,
            fontFamily = KaiTiFontFamily,
            fontSize = 25.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isActive) ActiveSentenceGreen else HanziColor
        )
    }
}

@Composable
private fun SpeakerBadge(
    speaker: String,
    showPinyin: Boolean,
    isActive: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(end = 4.dp)
    ) {
        if (showPinyin) {
            Spacer(modifier = Modifier.height(16.dp))
        }
        Text(
            text = speaker,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = if (isActive) HanziGreenDark else DeepNavy
        )
    }
}

@Composable
private fun PunctuationMark(
    punct: String,
    showPinyin: Boolean,
    isActive: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = 1.dp)
    ) {
        if (showPinyin) {
            Spacer(modifier = Modifier.height(16.dp))
        }
        Text(
            text = punct,
            fontFamily = FontFamily.Default,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isActive) ActiveSentenceGreen else HanziColor
        )
    }
}
