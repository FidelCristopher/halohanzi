package com.example.chineselearning

import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.repository.LearningRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Automated regression suite guarding the Exercise Contract (Rules 1-22) across all
 * loaded curriculum chapters (HSK 1 through HSK 6).
 */
class CurriculumContractRegressionTest {

    private fun allExercisesOfUnit(unitIndex: Int): List<Pair<String, Exercise>> {
        val unit = LearningRepository.units[unitIndex]
        val result = mutableListOf<Pair<String, Exercise>>()
        unit.lessons.forEach { lesson ->
            val parts = listOf(
                1 to lesson.exercisesPart1,
                2 to lesson.exercisesPart2,
                3 to lesson.exercisesPart3
            ).filter { it.second.isNotEmpty() }
            if (parts.isEmpty()) {
                lesson.exercises.forEach { ex -> result.add("${unit.id}/${lesson.id}/base" to ex) }
            } else {
                parts.forEach { (p, list) ->
                    list.forEach { ex -> result.add("${unit.id}/${lesson.id}/p$p" to ex) }
                }
            }
        }
        return result
    }

    @Test
    fun allUnitsHaveValidMetadataAndUniqueIds() {
        val units = LearningRepository.units
        assertTrue("Expected at least 200 units (HSK 1-6), got ${units.size}", units.size >= 200)

        val seenIds = mutableSetOf<String>()
        units.forEach { unit ->
            assertTrue("Unit id must not be blank", unit.id.isNotBlank())
            assertTrue("Duplicate unit id: ${unit.id}", seenIds.add(unit.id))
            assertTrue("Unit ${unit.id} title must not be blank", unit.title.isNotBlank())
            assertTrue("Unit ${unit.id} must have nodes", unit.nodes.isNotEmpty())
            assertTrue("Unit ${unit.id} must have lessons", unit.lessons.isNotEmpty())
        }
    }

    @Test
    fun allLessonsHaveNonEmptyExercisesAndWords() {
        val units = LearningRepository.units
        units.forEach { unit ->
            unit.lessons.forEach { lesson ->
                assertTrue("Lesson ${unit.id}/${lesson.id} must have exercises", lesson.getExercisesForPart(1).isNotEmpty())
                assertTrue("Lesson ${unit.id}/${lesson.id} must have newWords", lesson.newWords.isNotEmpty())
            }
        }
    }

    @Test
    fun allPictureChoiceExercisesObeyRule8AndRule13() {
        val units = LearningRepository.units
        val violations = mutableListOf<String>()
        var checked = 0

        for (i in units.indices) {
            val unit = units[i]
            // Enforce strict 4-unique-iconRes rule on HSK 4-6 (unitNumber >= 56) where art_* pool is required
            val strictIcons = unit.unitNumber >= 56
            allExercisesOfUnit(i).forEach { (loc, ex) ->
                if (ex.type == ExerciseType.PICTURE_CHOICE) {
                    checked++
                    if (ex.pictureOptions.size != 4) {
                        violations.add("$loc/${ex.id}: expected 4 pictureOptions, got ${ex.pictureOptions.size}")
                    }
                    val correctCount = ex.pictureOptions.count { it.isCorrect }
                    if (correctCount != 1) {
                        violations.add("$loc/${ex.id}: expected exactly 1 correct option, got $correctCount")
                    }
                    if (strictIcons) {
                        val iconResList = ex.pictureOptions.map { it.iconRes }
                        if (iconResList.any { it == 0 }) {
                            violations.add("$loc/${ex.id}: pictureOption has iconRes == 0")
                        }
                        if (iconResList.toSet().size != iconResList.size) {
                            violations.add("$loc/${ex.id}: duplicate iconRes in 4 pictureOptions ($iconResList)")
                        }
                    }
                }
            }
        }

        assertTrue("Expected to check > 1000 PICTURE_CHOICE exercises, got $checked", checked > 1000)
        assertTrue(
            "Found ${violations.size} PICTURE_CHOICE contract violations (first 10): ${violations.take(10)}",
            violations.isEmpty()
        )
    }

    @Test
    fun allMatchPairsExercisesHaveValidNonEmptyPairs() {
        val units = LearningRepository.units
        val violations = mutableListOf<String>()
        var checked = 0

        for (i in units.indices) {
            allExercisesOfUnit(i).forEach { (loc, ex) ->
                if (ex.type == ExerciseType.MATCH_PAIRS) {
                    checked++
                    if (ex.matchPairs.size < 2) {
                        violations.add("$loc/${ex.id}: matchPairs size < 2 (${ex.matchPairs.size})")
                    }
                    ex.matchPairs.forEach { pair ->
                        if (pair.hanzi.isBlank() || pair.translation.isBlank()) {
                            violations.add("$loc/${ex.id}: blank hanzi or translation in pair ${pair.id}")
                        }
                    }
                }
            }
        }

        assertTrue("Expected to check > 500 MATCH_PAIRS exercises, got $checked", checked > 500)
        assertTrue(
            "Found ${violations.size} MATCH_PAIRS violations (first 10): ${violations.take(10)}",
            violations.isEmpty()
        )
    }

    @Test
    fun allSentenceBuilderWordChipsAreNotInExactAnswerOrder() {
        val units = LearningRepository.units
        val violations = mutableListOf<String>()
        var checked = 0

        for (i in units.indices) {
            allExercisesOfUnit(i).forEach { (loc, ex) ->
                if (ex.type == ExerciseType.SENTENCE_BUILDER && ex.wordChips.size > 1) {
                    checked++
                    val chipHanzi = ex.wordChips.map { it.substringBefore(":").trim() }
                    if (chipHanzi.toSet().size > 1) {
                        val ansTokens = ex.correctAnswer.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                        if (chipHanzi == ansTokens || chipHanzi.joinToString("") == ansTokens.joinToString("")) {
                            violations.add("$loc/${ex.id}: wordChips in exact answer order (${ex.wordChips})")
                        }
                    }
                }
            }
        }

        assertTrue("Expected to check > 500 SENTENCE_BUILDER exercises, got $checked", checked > 500)
        assertTrue(
            "Found ${violations.size} unshuffled SENTENCE_BUILDER exercises (first 10): ${violations.take(10)}",
            violations.isEmpty()
        )
    }

    @Test
    fun allMatchPairsItemsArePrecededByPictureChoiceInEveryPart() {
        val units = LearningRepository.units
        val violations = mutableListOf<String>()
        var checkedParts = 0

        units.forEach { unit ->
            unit.lessons.forEach { lesson ->
                val parts = listOf(
                    1 to lesson.exercisesPart1,
                    2 to lesson.exercisesPart2,
                    3 to lesson.exercisesPart3
                ).filter { it.second.isNotEmpty() }
                val partLists = if (parts.isEmpty()) listOf("base" to lesson.exercises) else parts.map { "p${it.first}" to it.second }

                partLists.forEach { (partLabel, exercises) ->
                    val pcSeen = mutableSetOf<String>()
                    var hasMp = false
                    exercises.forEach { ex ->
                        when (ex.type) {
                            ExerciseType.PICTURE_CHOICE -> {
                                if (ex.targetHanzi.isNotBlank()) pcSeen.add(ex.targetHanzi)
                            }
                            ExerciseType.MATCH_PAIRS -> {
                                hasMp = true
                                ex.matchPairs.forEach { pair ->
                                    if (pair.hanzi !in pcSeen) {
                                        violations.add("${unit.id}/${lesson.id}/$partLabel/${ex.id}: '${pair.hanzi}' not preceded by PICTURE_CHOICE")
                                    }
                                }
                            }
                            else -> {}
                        }
                    }
                    if (hasMp) checkedParts++
                }
            }
        }

        assertTrue("Expected to check > 1000 parts with MATCH_PAIRS, got $checkedParts", checkedParts > 1000)
        assertTrue(
            "Found ${violations.size} MATCH_PAIRS items missing prior PICTURE_CHOICE (first 10): ${violations.take(10)}",
            violations.isEmpty()
        )
    }

    @Test
    fun pictureChoiceCorrectOptionDistributionIsBalanced() {
        val units = LearningRepository.units
        val posCounts = IntArray(4)
        var totalFourOption = 0
        val badCorrectCount = mutableListOf<String>()

        units.forEach { unit ->
            unit.lessons.forEach { lesson ->
                val allExercises = (lesson.exercises + lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3)
                    .distinctBy { it.id }
                allExercises.filter { it.type == ExerciseType.PICTURE_CHOICE }.forEach { ex ->
                    val correctIndices = ex.pictureOptions.mapIndexedNotNull { idx, opt ->
                        if (opt.isCorrect) idx else null
                    }
                    if (correctIndices.size != 1) {
                        badCorrectCount.add("${unit.id}/${lesson.id}/${ex.id}: correctCount=${correctIndices.size}")
                    } else if (ex.pictureOptions.size == 4) {
                        totalFourOption++
                        posCounts[correctIndices.first()]++
                    }
                }
            }
        }

        assertTrue(
            "Expected > 5000 4-option PICTURE_CHOICE exercises, got $totalFourOption",
            totalFourOption > 5000
        )
        assertTrue(
            "Found ${badCorrectCount.size} PICTURE_CHOICE exercises without exactly 1 correct option: ${badCorrectCount.take(10)}",
            badCorrectCount.isEmpty()
        )
        for (idx in 0..3) {
            val ratio = posCounts[idx].toDouble() / totalFourOption.toDouble()
            assertTrue(
                "PICTURE_CHOICE correct index $idx ratio=${"%.3f".format(ratio)} (${posCounts[idx]}/$totalFourOption) out of balanced range [0.20, 0.30]",
                ratio in 0.20..0.30
            )
        }
    }

    @Test
    fun buildChapterReviewLessonWorksForAllUnits() {
        val units = LearningRepository.units
        units.forEach { unit ->
            val review = LearningRepository.buildChapterReviewLesson(unit)
            assertTrue(
                "Review lesson for ${unit.id} must have exercises",
                review.exercises.isNotEmpty()
            )
            assertEquals("Review lesson id format", "${unit.id}_review", review.id)
        }
    }
}
