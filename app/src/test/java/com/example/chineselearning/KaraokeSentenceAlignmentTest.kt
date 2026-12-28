package com.example.chineselearning

import com.example.chineselearning.data.model.WordToken
import com.example.chineselearning.ui.components.SentenceItem
import com.example.chineselearning.ui.components.alignPinyinToBody
import com.example.chineselearning.ui.components.isCjkHanzi
import com.example.chineselearning.ui.components.parseSentenceItems
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KaraokeSentenceAlignmentTest {

    @Test
    fun roomServiceSentenceAlignsAllHanziAndSkipsOrphanTokens() {
        val hanzi = "1513号房的大龙致电酒店前台反映电视故障，前台回电致歉说明维修师傅已下班，将于明日清晨第一时间派员检修。"
        val pinyin = "yī wǔ yī sān hào fáng de Dà lóng zhì diàn jiǔ diàn qián tái fǎn yìng diàn shì gù zhàng qián tái huí diàn zhì qiàn shuō míng wéi xiū shī fu yǐ xià bān jiāng yú míng rì qīng chén dì yī shí jiān pài yuán jiǎn xiū"
        val tokens = listOf(
            WordToken("前台", "qián tái", "front desk / reception", "HSK 3"),
            WordToken("检查", "jiǎn chá", "to inspect / check", "Orphan token not in hanzi"),
            WordToken("抱歉", "bào qiàn", "sorry / apologize", "Orphan token not in hanzi"),
            WordToken("师傅", "shī fu", "master worker / technician", "HSK 3"),
            WordToken("修理", "xiū lǐ", "to repair / fix", "Orphan token not in hanzi")
        )

        val (_, items) = parseSentenceItems(hanzi, pinyin, tokens)

        // 1. Reconstructed text must be 100% faithful to original hanzi (no orphan tokens inserted!)
        val reconstructed = items.joinToString("") { item ->
            when (item) {
                is SentenceItem.Token -> item.token.hanzi + item.trailingPunct
                is SentenceItem.Punct -> item.text
            }
        }
        assertEquals(hanzi, reconstructed)

        // 2. Orphan tokens must NOT appear
        val tokenHanziList = items.filterIsInstance<SentenceItem.Token>().map { it.token.hanzi }
        assertFalse("Orphan token 检查 must not be inserted", "检查" in tokenHanziList)
        assertFalse("Orphan token 抱歉 must not be inserted", "抱歉" in tokenHanziList)
        assertFalse("Orphan token 修理 must not be inserted", "修理" in tokenHanziList)

        // 3. Valid tokens must still be preserved as clickable multi-char tokens
        assertTrue("Valid token 前台 should be present", "前台" in tokenHanziList)
        assertTrue("Valid token 师傅 should be present", "师傅" in tokenHanziList)

        // 4. Every single Hanzi item must have non-blank pinyin
        val hanziItems = items.filterIsInstance<SentenceItem.Token>()
            .filter { it.token.hanzi.any { c -> isCjkHanzi(c) } }
        assertTrue(hanziItems.isNotEmpty())
        val missingPinyin = hanziItems.filter { it.token.pinyin.isBlank() }
        assertTrue(
            "All Hanzi tokens must have pinyin, missing: ${missingPinyin.map { it.token.hanzi }}",
            missingPinyin.isEmpty()
        )

        // 5. Spot-check exact alignment after "1513"
        val aligned = alignPinyinToBody(hanzi, pinyin)
        val idxHao = hanzi.indexOf('号')
        val idxJian = hanzi.indexOf('检')
        val idxXiu = hanzi.lastIndexOf('修')
        assertEquals("hào", aligned[idxHao])
        assertEquals("jiǎn", aligned[idxJian])
        assertEquals("xiū", aligned[idxXiu])
    }

    @Test
    fun normalSentenceWithLiteralNumbersAlignsAccurately() {
        val hanzi = "今天最高温度是38度。"
        val pinyin = "jīn tiān zuì gāo wēn dù shì 38 dù."
        val tokens = listOf(
            WordToken("温度", "wēn dù", "suhu", "HSK 3")
        )

        val (_, items) = parseSentenceItems(hanzi, pinyin, tokens)
        val reconstructed = items.joinToString("") { item ->
            when (item) {
                is SentenceItem.Token -> item.token.hanzi + item.trailingPunct
                is SentenceItem.Punct -> item.text
            }
        }
        assertEquals(hanzi, reconstructed)

        val aligned = alignPinyinToBody(hanzi, pinyin)
        assertEquals("jīn", aligned[hanzi.indexOf('今')])
        assertEquals("dù", aligned[hanzi.lastIndexOf('度')])
    }
}
