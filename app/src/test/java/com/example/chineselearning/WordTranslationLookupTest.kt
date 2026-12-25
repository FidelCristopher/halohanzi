package com.example.chineselearning

import com.example.chineselearning.data.model.Word
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.data.repository.WordTranslationLookup
import org.junit.Assert.*
import org.junit.Test

class WordTranslationLookupTest {

    @Test
    fun lookupByHanziFindsHsk1ThroughHsk5Vocabulary() {
        val basic = WordTranslationLookup.lookupByHanzi("你好")
        assertNotNull("Expected '你好' in lookup", basic)
        assertTrue(basic!!.pinyin.isNotBlank())
        assertTrue(basic.translation.isNotBlank())

        val hsk5 = WordTranslationLookup.lookupByHanzi("安慰")
        assertNotNull("Expected HSK 5 word '安慰' in lookup", hsk5)
        assertEquals("安慰", hsk5!!.hanzi)
        assertTrue(hsk5.translation.isNotBlank())
    }

    @Test
    fun lookupByIndonesianFindsCommonAndChapterWords() {
        val saya = WordTranslationLookup.lookupByIndonesian("Saya")
        assertNotNull("Expected 'Saya' to resolve", saya)
        assertEquals("我", saya!!.hanzi)

        val punctuated = WordTranslationLookup.lookupByIndonesian("buku.")
        assertNotNull("Expected 'buku.' with punctuation to resolve", punctuated)
        assertEquals("书", punctuated!!.hanzi)

        val suffixed = WordTranslationLookup.lookupByIndonesian("bukunya")
        assertNotNull("Expected morphological stem 'bukunya' -> 'buku' to resolve", suffixed)
        assertEquals("书", suffixed!!.hanzi)
    }

    @Test
    fun lookupPrioritizesActiveChapterWords() {
        val customWord = Word(
            id = "custom_1",
            hanzi = "珍惜",
            pinyin = "zhēnxī",
            translation = "menghargai sepenuh hati",
            partOfSpeech = "Kata Kerja",
            exampleHanzi = "",
            examplePinyin = "",
            exampleTranslation = "",
            hskLevel = 5
        )
        val result = WordTranslationLookup.lookupByHanzi("珍惜", preferredWords = listOf(customWord))
        assertNotNull(result)
        assertEquals("menghargai sepenuh hati", result!!.translation)

        val idResult = WordTranslationLookup.lookupByIndonesian("menghargai", preferredWords = listOf(customWord))
        assertNotNull(idResult)
        assertEquals("珍惜", idResult!!.hanzi)
    }

    @Test
    fun lookupCoversAllUnitsLoadedInRepository() {
        val units = LearningRepository.units
        assertTrue("Expected at least 120 units", units.size >= 120)
        val sampleWords = units.mapNotNull { it.lessons.firstOrNull()?.newWords?.firstOrNull() }
        assertTrue(sampleWords.isNotEmpty())
        sampleWords.forEach { word ->
            val found = WordTranslationLookup.lookupByHanzi(word.hanzi)
            assertNotNull("Missing lookup entry for ${word.hanzi}", found)
        }
    }
}
