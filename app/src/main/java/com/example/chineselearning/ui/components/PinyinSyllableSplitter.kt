package com.example.chineselearning.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.ui.theme.HanziColor
import com.example.chineselearning.ui.theme.KaiTiFontFamily
import com.example.chineselearning.ui.theme.SlateGray

/**
 * Splits concatenated Mandarin Pinyin (e.g. "gèwèi", "zhōngguó", "xī'ān", "péngyou")
 * into individual per-character syllables aligned 1-to-1 with each Hanzi character.
 */
object PinyinSyllableSplitter {

    private val TONE_MAP = mapOf(
        'ā' to 'a', 'á' to 'a', 'ǎ' to 'a', 'à' to 'a',
        'ē' to 'e', 'é' to 'e', 'ě' to 'e', 'è' to 'e',
        'ī' to 'i', 'í' to 'i', 'ǐ' to 'i', 'ì' to 'i',
        'ō' to 'o', 'ó' to 'o', 'ǒ' to 'o', 'ò' to 'o',
        'ū' to 'u', 'ú' to 'u', 'ǔ' to 'u', 'ù' to 'u',
        'ǖ' to 'v', 'ǘ' to 'v', 'ǚ' to 'v', 'ǜ' to 'v', 'ü' to 'v',
        'Ā' to 'a', 'Á' to 'a', 'Ǎ' to 'a', 'À' to 'a',
        'Ē' to 'e', 'É' to 'e', 'Ě' to 'e', 'È' to 'e',
        'Ī' to 'i', 'Í' to 'i', 'Ǐ' to 'i', 'Ì' to 'i',
        'Ō' to 'o', 'Ó' to 'o', 'Ǒ' to 'o', 'Ò' to 'o',
        'Ū' to 'u', 'Ú' to 'u', 'Ǔ' to 'u', 'Ù' to 'u',
        'Ǖ' to 'v', 'Ǘ' to 'v', 'Ǚ' to 'v', 'Ǜ' to 'v', 'Ü' to 'v'
    )

    // Complete set of valid standard Mandarin Pinyin base syllables (ü normalized to v)
    private val VALID_SYLLABLES: Set<String> = setOf(
        "a", "ai", "an", "ang", "ao",
        "ba", "bai", "ban", "bang", "bao", "bei", "ben", "beng", "bi", "bian", "biao", "bie", "bin", "bing", "bo", "bu",
        "ca", "cai", "can", "cang", "cao", "ce", "cei", "cen", "ceng", "cha", "chai", "chan", "chang", "chao", "che", "chen", "cheng", "chi", "chong", "chou", "chu", "chua", "chuai", "chuan", "chuang", "chui", "chun", "chuo", "ci", "cong", "cou", "cu", "cuan", "cui", "cun", "cuo",
        "da", "dai", "dan", "dang", "dao", "de", "dei", "den", "deng", "di", "dia", "dian", "diao", "die", "ding", "diu", "dong", "dou", "du", "duan", "dui", "dun", "duo",
        "e", "ei", "en", "eng", "er",
        "fa", "fan", "fang", "fei", "fen", "feng", "fiao", "fo", "fou", "fu",
        "ga", "gai", "gan", "gang", "gao", "ge", "gei", "gen", "geng", "gong", "gou", "gu", "gua", "guai", "guan", "guang", "gui", "gun", "guo",
        "ha", "hai", "han", "hang", "hao", "he", "hei", "hen", "heng", "hm", "hng", "hong", "hou", "hu", "hua", "huai", "huan", "huang", "hui", "hun", "huo",
        "ji", "jia", "jian", "jiang", "jiao", "jie", "jin", "jing", "jiong", "jiu", "ju", "juan", "jue", "jun",
        "ka", "kai", "kan", "kang", "kao", "ke", "kei", "ken", "keng", "kong", "kou", "ku", "kua", "kuai", "kuan", "kuang", "kui", "kun", "kuo",
        "la", "lai", "lan", "lang", "lao", "le", "lei", "leng", "li", "lia", "lian", "liang", "liao", "lie", "lin", "ling", "liu", "lo", "long", "lou", "lu", "luan", "lun", "luo", "lv", "lve", "lvan", "lvn",
        "m", "ma", "mai", "man", "mang", "mao", "me", "mei", "men", "meng", "mi", "mian", "miao", "mie", "min", "ming", "miu", "mo", "mou", "mu",
        "n", "na", "nai", "nan", "nang", "nao", "ne", "nei", "nen", "neng", "ng", "ni", "nian", "niang", "niao", "nie", "nin", "ning", "niu", "nong", "nou", "nu", "nuan", "nun", "nuo", "nv", "nve",
        "o", "ou",
        "pa", "pai", "pan", "pang", "pao", "pei", "pen", "peng", "pi", "pian", "piao", "pie", "pin", "ping", "po", "pou", "pu",
        "qi", "qia", "qian", "qiang", "qiao", "qie", "qin", "qing", "qiong", "qiu", "qu", "quan", "que", "qun",
        "r", "ran", "rang", "rao", "re", "ren", "reng", "ri", "rong", "rou", "ru", "rua", "ruan", "rui", "run", "ruo",
        "sa", "sai", "san", "sang", "sao", "se", "sen", "seng", "sha", "shai", "shan", "shang", "shao", "she", "shei", "shen", "sheng", "shi", "shou", "shu", "shua", "shuai", "shuan", "shuang", "shui", "shun", "shuo", "si", "song", "sou", "su", "suan", "sui", "sun", "suo",
        "ta", "tai", "tan", "tang", "tao", "te", "tei", "teng", "ti", "tian", "tiao", "tie", "ting", "tong", "tou", "tu", "tuan", "tui", "tun", "tuo",
        "wa", "wai", "wan", "wang", "wei", "wen", "weng", "wo", "wu",
        "xi", "xia", "xian", "xiang", "xiao", "xie", "xin", "xing", "xiong", "xiu", "xu", "xuan", "xue", "xun",
        "ya", "yan", "yang", "yao", "ye", "yi", "yin", "ying", "yo", "yong", "you", "yu", "yuan", "yue", "yun",
        "za", "zai", "zan", "zang", "zao", "ze", "zei", "zen", "zeng", "zha", "zhai", "zhan", "zhang", "zhao", "zhe", "zhei", "zhen", "zheng", "zhi", "zhong", "zhou", "zhu", "zhua", "zhuai", "zhuan", "zhuang", "zhui", "zhun", "zhuo", "zi", "zong", "zou", "zu", "zuan", "zui", "zun", "zuo"
    )

    private fun normalizeChar(c: Char): Char = TONE_MAP[c] ?: c.lowercaseChar()

    private fun normalize(s: String): String = buildString(s.length) {
        for (c in s) append(normalizeChar(c))
    }

    /**
     * Splits a single concatenated Pinyin word (which may contain spaces or apostrophes)
     * into individual syllables. When [expectedCount] > 0, prefers a segmentation with
     * exact length == [expectedCount].
     */
    fun splitSyllables(pinyin: String, expectedCount: Int = -1): List<String> {
        val trimmed = pinyin.trim()
        if (trimmed.isEmpty()) return emptyList()

        // First split on whitespace or syllable apostrophes (', ’)
        val preChunks = trimmed.split(Regex("[\\s'’]+")).filter { it.isNotBlank() }
        if (expectedCount > 0 && preChunks.size == expectedCount) {
            return preChunks
        }

        // Segment each pre-chunk into valid Mandarin syllables
        val result = mutableListOf<String>()
        for (chunk in preChunks) {
            val targetForChunk = if (preChunks.size == 1 && expectedCount > 0) expectedCount else -1
            val segs = segmentChunk(chunk, targetForChunk)
            result.addAll(segs)
        }
        return result
    }

    private fun segmentChunk(chunk: String, expectedCount: Int): List<String> {
        val norm = normalize(chunk)
        val n = norm.length
        if (n == 0) return emptyList()

        // Backtracking with memoization: prefer longest valid syllable first,
        // and if expectedCount > 0, strictly match expectedCount when possible.
        val memo = HashMap<Pair<Int, Int>, List<String>?>()

        fun dfs(pos: Int, remaining: Int): List<String>? {
            if (pos == n) {
                return if (remaining <= 0) emptyList() else null
            }
            if (expectedCount > 0 && remaining == 0) return null

            val key = Pair(pos, remaining)
            if (memo.containsKey(key)) return memo[key]

            val maxLen = minOf(6, n - pos)
            for (len in maxLen downTo 1) {
                val subNorm = norm.substring(pos, pos + len)
                if (subNorm in VALID_SYLLABLES) {
                    val rest = dfs(pos + len, if (expectedCount > 0) remaining - 1 else -1)
                    if (rest != null) {
                        val ans = listOf(chunk.substring(pos, pos + len)) + rest
                        memo[key] = ans
                        return ans
                    }
                }
            }
            memo[key] = null
            return null
        }

        if (expectedCount > 0) {
            dfs(0, expectedCount)?.let { return it }
        }
        dfs(0, -1)?.let { return it }
        return listOf(chunk)
    }

    /**
     * Pairs each Hanzi character in [hanzi] with its corresponding Pinyin syllable.
     * Falls back to a single pair (hanzi to pinyin) if syllable count does not match Hanzi count.
     */
    fun alignPerCharacter(hanzi: String, pinyin: String): List<Pair<String, String>> {
        val cleanHz = hanzi.trim()
        val cleanPy = pinyin.trim()
        if (cleanHz.isEmpty()) return emptyList()
        if (cleanHz.length == 1 || cleanPy.isEmpty()) {
            return listOf(cleanHz to cleanPy)
        }

        // Only split per-character when every char is a CJK/Hanzi character (no spaces/punctuation)
        val allCjk = cleanHz.all { ch ->
            val code = ch.code
            (code in 0x4E00..0x9FFF) || (code in 0x3400..0x4DBF)
        }
        if (!allCjk) return listOf(cleanHz to cleanPy)

        val syllables = splitSyllables(cleanPy, expectedCount = cleanHz.length)
        return if (syllables.size == cleanHz.length) {
            cleanHz.mapIndexed { idx, ch -> ch.toString() to syllables[idx] }
        } else {
            listOf(cleanHz to cleanPy)
        }
    }
}

/**
 * Renders a Hanzi word with its Pinyin aligned 1-to-1 per character/syllable
 * with clear horizontal spacing between each character-syllable column.
 */
@Composable
fun PerSyllableHanziPinyinRow(
    hanzi: String,
    pinyin: String,
    modifier: Modifier = Modifier,
    hanziFontSize: TextUnit = 24.sp,
    pinyinFontSize: TextUnit = 13.sp,
    hanziFontWeight: FontWeight = FontWeight.Bold,
    hanziFontFamily: FontFamily = KaiTiFontFamily,
    hanziColor: Color = HanziColor,
    pinyinColor: Color = SlateGray,
    syllableSpacing: Dp = 5.dp,
    verticalGap: Dp = 2.dp
) {
    val pairs = remember(hanzi, pinyin) {
        PinyinSyllableSplitter.alignPerCharacter(hanzi, pinyin)
    }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(syllableSpacing, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.Bottom
    ) {
        pairs.forEach { (hzChar, pySyllable) ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (pySyllable.isNotBlank()) {
                    Text(
                        text = pySyllable,
                        fontSize = pinyinFontSize,
                        color = pinyinColor,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Visible
                    )
                    Spacer(modifier = Modifier.height(verticalGap))
                }
                Text(
                    text = hzChar,
                    fontFamily = hanziFontFamily,
                    fontSize = hanziFontSize,
                    fontWeight = hanziFontWeight,
                    color = hanziColor,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
        }
    }
}
