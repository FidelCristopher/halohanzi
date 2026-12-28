package com.example.chineselearning

import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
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

        val hsk6 = WordTranslationLookup.lookupByHanzi("感激")
        assertNotNull("Expected HSK 6 word '感激' in lookup", hsk6)
        assertEquals("感激", hsk6!!.hanzi)
        assertTrue(hsk6.translation.isNotBlank())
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

    @Test
    fun lookupByIndonesianMatchesExerciseContextAndSuppressesGhostHints() {
        // Case 1: "sepasang" in "他们 是 一 对 年轻 的 夫妻。" must resolve to 对 / 一对 (NEVER 双!)
        val coupleExercise = Exercise(
            id = "u31_s1_p1_q5",
            type = ExerciseType.SENTENCE_BUILDER,
            title = "Apa yang Anda dengar?",
            targetTranslation = "Mereka adalah sepasang suami istri muda.",
            targetHanzi = "他们 是 一 对 年轻 的 夫妻。",
            targetPinyin = "Tāmen shì yí duì niánqīng de fūqī.",
            wordChips = listOf("他们:tāmen", "是:shì", "一:yí", "对:duì", "年轻:niánqīng", "的:de", "夫妻。:fūqī.", "爱人:àiren"),
            correctAnswer = "他们,是,一,对,年轻,的,夫妻。"
        )
        val sepasang = WordTranslationLookup.lookupByIndonesian("sepasang", exerciseContext = coupleExercise)
        assertNotNull("Expected 'sepasang' to resolve from exercise context", sepasang)
        assertTrue(
            "Expected 'sepasang' to resolve to 对 or 一对, but got ${sepasang!!.hanzi}",
            sepasang.hanzi == "对" || sepasang.hanzi == "一对"
        )

        // Case 2: "sangat" in exercise using 非常 must resolve to 非常 (NEVER 很!)
        val veryExercise = Exercise(
            id = "test_very_feichang",
            type = ExerciseType.SENTENCE_BUILDER,
            title = "Terjemahkan kalimat ini",
            targetTranslation = "Pasangan itu sangat bahagia.",
            targetHanzi = "那 对 夫妻 非常 幸福。",
            targetPinyin = "Nà duì fūqī fēicháng xìngfú.",
            wordChips = listOf("那:nà", "对:duì", "夫妻:fūqī", "非常:fēicháng", "幸福。:xìngfú."),
            correctAnswer = "那,对,夫妻,非常,幸福。"
        )
        val sangat = WordTranslationLookup.lookupByIndonesian("sangat", exerciseContext = veryExercise)
        assertNotNull(sangat)
        assertEquals("非常", sangat!!.hanzi)

        // Case 3: Ghost hint guard in SENTENCE_BUILDER — word absent from chips/target returns null
        val ghost = WordTranslationLookup.lookupByIndonesian("sepeda", exerciseContext = coupleExercise)
        assertNull("Expected absent word in SENTENCE_BUILDER to return null (no ghost hint)", ghost)
    }
}
