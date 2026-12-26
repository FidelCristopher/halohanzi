package com.example.chineselearning

import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.exercisePedagogicalTier
import com.example.chineselearning.data.model.orderedPedagogically
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.screens.derangeMatchPairs
import org.junit.Assert.*
import org.junit.Test

class ComprehensiveExerciseAuditTest {

    @Test
    fun auditAllChaptersAndStages() {
        val allUnits = LearningRepository.units
        assertNotNull("Units must not be null", allUnits)
        assertTrue("Total chapters must be at least 30 (16 HSK 1 + 14 HSK 2 + HSK 3)", allUnits.size >= 30)

        val errors = mutableListOf<String>()

        allUnits.forEach { unit ->
            unit.lessons.forEach { lesson ->
                val allExercises = lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3
                allExercises.forEach { ex ->
                    // 1. Audit SENTENCE_BUILDER
                    if (ex.type == ExerciseType.SENTENCE_BUILDER) {
                        val expectedWords = ex.correctAnswer.split(",").map { it.trim() }
                        val chipWords = ex.wordChips.map { it.substringBefore(":").trim() }
                        expectedWords.forEach { word ->
                            if (!chipWords.contains(word)) {
                                errors.add("[${lesson.id} - ${ex.id}] Correct word '$word' not found in wordChips: $chipWords")
                            }
                        }
                    }

                    // 2. Audit PINYIN_KEYBOARD
                    if (ex.type == ExerciseType.PINYIN_KEYBOARD) {
                        if (ex.targetTranslation.isBlank()) {
                            errors.add("[${lesson.id} - ${ex.id}] PINYIN_KEYBOARD missing targetTranslation")
                        }
                        if (ex.sentenceWithBlank.isBlank()) {
                            errors.add("[${lesson.id} - ${ex.id}] PINYIN_KEYBOARD missing sentenceWithBlank")
                        }
                        val correctChars = ex.correctAnswer.trim().lowercase().toCharArray()
                        correctChars.forEach { ch ->
                            if (ch.isLetter() && !ex.keyboardKeys.contains(ch.toString())) {
                                errors.add("[${lesson.id} - ${ex.id}] Key '$ch' missing in keyboardKeys: ${ex.keyboardKeys}")
                            }
                        }
                    }

                    // 3. Audit MATCH_PAIRS
                    if (ex.type == ExerciseType.MATCH_PAIRS) {
                        ex.matchPairs.forEach { pair ->
                            if (pair.translation.length > 30) {
                                errors.add("[${lesson.id} - ${ex.id}] Match pair translation too long (${pair.translation.length} chars): '${pair.translation}'")
                            }
                        }
                    }

                    // 4. Audit SENTENCE_CHOICE options
                    if (ex.type == ExerciseType.SENTENCE_CHOICE) {
                        ex.options.forEach { opt ->
                            if (opt.contains("\n")) {
                                val lines = opt.split("\n")
                                if (lines.size == 2) {
                                    val pTokens = lines[0].split("\\s+").filter { it.isNotBlank() }
                                    val hTokens = lines[1].split("\\s+").filter { it.isNotBlank() }
                                    if (pTokens.size != hTokens.size) {
                                        errors.add("[${lesson.id} - ${ex.id}] Option token asymmetry (${pTokens.size} vs ${hTokens.size}): '$opt'")
                                    }
                                }
                            }
                        }
                    }

                    // 5. Audit Listening Exercises ("Apa yang Anda dengar?") - Rule 10 Zero Background Mandate
                    if (ex.title == "Apa yang Anda dengar?") {
                        if (ex.illustrationRes != 0) {
                            errors.add("[${lesson.id} - ${ex.id}] Listening exercise must have illustrationRes == 0 (got ${ex.illustrationRes})")
                        }
                    }

                    // 6. Audit PICTURE_CHOICE Semantic Accuracy - Rule 13 Zero Fallback Placeholder Mandate
                    if (ex.type == ExerciseType.PICTURE_CHOICE) {
                        ex.pictureOptions.forEach { opt ->
                            val isMoneyRelated = opt.label.contains("uang", ignoreCase = true) ||
                                    opt.label.contains("koin", ignoreCase = true) ||
                                    opt.label.contains("harga", ignoreCase = true) ||
                                    opt.label.contains("yuan", ignoreCase = true) ||
                                    opt.label.contains("mahal", ignoreCase = true) ||
                                    opt.label.contains("murah", ignoreCase = true)
                            if (opt.iconRes == R.drawable.ic_coin && !isMoneyRelated) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) is using ic_coin placeholder! Must use dedicated semantic VectorDrawable.")
                            }

                            // Disallow generic placeholder dumping
                            if (opt.iconRes == R.drawable.ic_target && !opt.label.contains("target", ignoreCase = true) && !opt.label.contains("sasaran", ignoreCase = true)) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) is using ic_target placeholder! Must use dedicated semantic VectorDrawable.")
                            }
                            if (opt.iconRes == R.drawable.ic_crown && !opt.label.contains("mahal", ignoreCase = true) && !opt.label.contains("emas", ignoreCase = true) && !opt.label.contains("raja", ignoreCase = true)) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) is using ic_crown placeholder! Must use dedicated semantic VectorDrawable.")
                            }
                            if (opt.iconRes == R.drawable.ic_book && !opt.label.contains("buku", ignoreCase = true) && !opt.label.contains("belajar", ignoreCase = true) && !opt.label.contains("baca", ignoreCase = true)) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) is using ic_book placeholder! Must use dedicated semantic VectorDrawable.")
                            }
                            if (unit.unitNumber >= 17 && opt.emoji.isNotEmpty()) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) must have empty emoji (Rule 13/14), found '${opt.emoji}'")
                            }
                            if (opt.iconRes == R.drawable.ic_cap && !opt.label.contains("topi", ignoreCase = true) && !opt.label.contains("wisuda", ignoreCase = true) && !opt.label.contains("mahasiswa", ignoreCase = true)) {
                                errors.add("[${lesson.id} - ${ex.id}] PictureOption '${opt.label}' (${opt.id}) is using ic_cap placeholder! Must use dedicated semantic VectorDrawable.")
                            }
                        }
                    }
                }
            }
        }

        if (errors.isNotEmpty()) {
            fail("Comprehensive Exercise Audit Failed with ${errors.size} errors:\n" + errors.joinToString("\n"))
        }
    }

    @Test
    fun auditListeningExercisesZeroIllustrationMandate() {
        val allUnits = LearningRepository.units
        val violations = mutableListOf<String>()

        allUnits.forEach { unit ->
            unit.lessons.forEach { lesson ->
                val allExercises = lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3
                allExercises.forEach { ex ->
                    if (ex.title == "Apa yang Anda dengar?") {
                        if (ex.illustrationRes != 0) {
                            violations.add("${unit.id}/${lesson.id}/${ex.id}: illustrationRes is ${ex.illustrationRes}, expected 0")
                        }
                    }
                }
            }
        }

        assertTrue(
            "Found ${violations.size} listening exercises violating Rule 10 (non-zero illustrationRes):\n" + violations.joinToString("\n"),
            violations.isEmpty()
        )
    }

    @Test
    fun auditHanziPinyinConsistencyAcrossAllChapters() {
        val allUnits = LearningRepository.units
        assertTrue("Expected at least 55 chapters (Bab 1-55), found ${allUnits.size}", allUnits.size >= 55)

        val punctuationOnlyRegex = Regex("^[，。？！,?.!：；、\\s]+$")
        val violations = mutableListOf<String>()

        allUnits.forEach { unit ->
            unit.lessons.forEach { lesson ->
                val allExercises = lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3
                allExercises.forEach { ex ->
                    // 1. Audit wordChips Hanzi:Pinyin pairing completeness (Rule 16)
                    ex.wordChips.forEachIndexed { idx, chip ->
                        if (chip.isBlank()) {
                            violations.add("[${lesson.id}/${ex.id}] wordChips[$idx] is blank")
                        } else if (chip.contains(":")) {
                            val parts = chip.split(":")
                            val hanziPart = parts[0].trim()
                            val pinyinPart = parts.getOrNull(1)?.trim().orEmpty()
                            if (parts.size != 2) {
                                violations.add("[${lesson.id}/${ex.id}] wordChips[$idx] has malformed colon format: '$chip'")
                            }
                            if (hanziPart.isBlank()) {
                                violations.add("[${lesson.id}/${ex.id}] wordChips[$idx] missing Hanzi before ':': '$chip'")
                            }
                            if (pinyinPart.isBlank() && !punctuationOnlyRegex.matches(hanziPart)) {
                                violations.add("[${lesson.id}/${ex.id}] wordChips[$idx] missing Pinyin after ':': '$chip'")
                            }
                        } else if (!punctuationOnlyRegex.matches(chip.trim())) {
                            // Non-punctuation wordChip in SENTENCE_BUILDER should carry Hanzi:Pinyin pair
                            if (ex.type == ExerciseType.SENTENCE_BUILDER && ex.wordChips.any { it.contains(":") }) {
                                violations.add("[${lesson.id}/${ex.id}] wordChips[$idx] missing ':pinyin' pair: '$chip'")
                            }
                        }
                    }

                    // 2. Audit targetHanzi / targetPinyin completeness on PICTURE_CHOICE & vocabulary prompts (Rule 16)
                    if (ex.type == ExerciseType.PICTURE_CHOICE) {
                        if (ex.targetHanzi.isBlank()) {
                            violations.add("[${lesson.id}/${ex.id}] PICTURE_CHOICE missing targetHanzi")
                        }
                        if (ex.targetPinyin.isBlank()) {
                            violations.add("[${lesson.id}/${ex.id}] PICTURE_CHOICE missing targetPinyin for '${ex.targetHanzi}'")
                        }
                    }

                    // 3. Audit targetHanzi & targetPinyin non-blank pairing when both are provided
                    if (ex.targetHanzi.isNotBlank() && ex.targetPinyin.isNotBlank()) {
                        val hzTokens = ex.targetHanzi.trim().split(Regex("\\s+")).filter { it.isNotBlank() && !punctuationOnlyRegex.matches(it) }
                        val pyTokens = ex.targetPinyin.trim().split(Regex("\\s+")).filter { it.isNotBlank() && !punctuationOnlyRegex.matches(it) }
                        if (hzTokens.isEmpty()) {
                            violations.add("[${lesson.id}/${ex.id}] targetHanzi has no non-punctuation tokens: '${ex.targetHanzi}'")
                        }
                        if (pyTokens.isEmpty()) {
                            violations.add("[${lesson.id}/${ex.id}] targetPinyin has no non-punctuation tokens: '${ex.targetPinyin}'")
                        }
                        // Disallow broken multi-token Hanzi paired with only 1 Pinyin token on PICTURE_CHOICE
                        if (ex.type == ExerciseType.PICTURE_CHOICE && hzTokens.size > 1 && pyTokens.size == 1) {
                            violations.add("[${lesson.id}/${ex.id}] PICTURE_CHOICE multi-token Hanzi paired with single Pinyin token: '${ex.targetHanzi}' / '${ex.targetPinyin}'")
                        }
                    }
                }
            }
        }

        // Regression check for Bab 31 Stage 2 Part 1 (Rule 16)
        val u31 = allUnits.find { it.unitNumber == 31 }
        assertNotNull("Bab 31 must exist", u31)
        val u31Exercises = u31!!.lessons.flatMap { it.exercisesPart1 + it.exercisesPart2 + it.exercisesPart3 }
        val q1 = u31Exercises.find { it.id == "u31_s2_p1_q1" }
        assertNotNull("u31_s2_p1_q1 must exist", q1)
        assertEquals("阿姨", q1!!.targetHanzi)
        assertEquals("āyí", q1.targetPinyin)

        val q2 = u31Exercises.find { it.id == "u31_s2_p1_q2" }
        assertNotNull("u31_s2_p1_q2 must exist", q2)
        assertTrue("u31_s2_p1_q2 must contain intact 好吃。:hǎochī. chip", q2!!.wordChips.contains("好吃。:hǎochī."))

        assertTrue(
            "Found ${violations.size} Hanzi-Pinyin consistency violations (Rule 16):\n" + violations.joinToString("\n"),
            violations.isEmpty()
        )
    }

    @Test
    fun auditChapterReviewSpansAllStagesAcrossHsk1To4() {
        val allUnits = LearningRepository.units
        assertTrue("Expected at least 105 units (HSK 1-4), got ${allUnits.size}", allUnits.size >= 105)

        val violations = mutableListOf<String>()

        for (unit in allUnits) {
            val review = LearningRepository.buildChapterReviewLesson(unit)
            val reviewPart1 = review.getExercisesForPart(1)
            val reviewPart2 = review.getExercisesForPart(2)

            if (reviewPart1.isEmpty()) {
                violations.add("[${unit.id}] reviewPart1 is empty")
                continue
            }

            // Ensure unique exercise IDs within each review part
            if (reviewPart1.map { it.id }.distinct().size != reviewPart1.size) {
                violations.add("[${unit.id}] reviewPart1 contains duplicate exercise IDs")
            }
            if (reviewPart2.map { it.id }.distinct().size != reviewPart2.size) {
                violations.add("[${unit.id}] reviewPart2 contains duplicate exercise IDs")
            }

            // Collect exercise IDs per stage in this chapter
            val stageExerciseIdSets = unit.lessons.map { stage ->
                ((stage.exercisesPart1 + stage.exercisesPart2 + stage.exercisesPart3)
                    .ifEmpty { stage.exercises })
                    .map { it.id }
                    .toSet()
            }.filter { it.isNotEmpty() }

            if (stageExerciseIdSets.size >= 2) {
                val part1Ids = reviewPart1.map { it.id }.toSet()
                val coveredStagesInPart1 = stageExerciseIdSets.count { stageIds ->
                    part1Ids.any { it in stageIds }
                }
                if (coveredStagesInPart1 != stageExerciseIdSets.size) {
                    violations.add(
                        "[${unit.id}] reviewPart1 only covers $coveredStagesInPart1/${stageExerciseIdSets.size} stages"
                    )
                }

                // Must NOT be a Stage-1-only duplicate
                val stage1OnlyIds = stageExerciseIdSets.first()
                if (part1Ids.all { it in stage1OnlyIds }) {
                    violations.add("[${unit.id}] reviewPart1 only repeats Stage 1 exercises!")
                }
            }
        }

        assertTrue(
            "Found ${violations.size} Chapter Review violations (Rule 19):\n" + violations.joinToString("\n"),
            violations.isEmpty()
        )
    }

    @Test
    fun auditPedagogicalOrderingAcrossAllChapters() {
        val violations = mutableListOf<String>()

        for (unit in LearningRepository.units) {
            for (lesson in unit.lessons) {
                for (part in listOf(1, 2, 3)) {
                    val ordered = lesson.getExercisesForPart(part).orderedPedagogically()
                    for (i in 0 until ordered.lastIndex) {
                        val tCurr = exercisePedagogicalTier(ordered[i])
                        val tNext = exercisePedagogicalTier(ordered[i + 1])
                        if (tCurr > tNext) {
                            violations.add(
                                "[${unit.id}/${lesson.id}/p$part] ${ordered[i].id}(tier=$tCurr) before ${ordered[i + 1].id}(tier=$tNext)"
                            )
                        }
                    }
                }
            }
        }

        assertTrue(
            "Found ${violations.size} pedagogical ordering violations (Rule 20):\n" + violations.take(10).joinToString("\n"),
            violations.isEmpty()
        )
    }

    @Test
    fun auditMatchPairsDerangement() {
        val violations = mutableListOf<String>()
        var totalMatchPairsExercises = 0

        for (unit in LearningRepository.units) {
            for (lesson in unit.lessons) {
                val allExercises = lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3
                for (ex in allExercises) {
                    if (ex.type == ExerciseType.MATCH_PAIRS && ex.matchPairs.size > 1) {
                        totalMatchPairsExercises++
                        val left = ex.matchPairs
                        val right = derangeMatchPairs(left, ex.id.hashCode())
                        if (right.size != left.size) {
                            violations.add("[${unit.id}/${ex.id}] deranged size mismatch: ${right.size} vs ${left.size}")
                            continue
                        }
                        if (right.map { it.id }.toSet() != left.map { it.id }.toSet()) {
                            violations.add("[${unit.id}/${ex.id}] deranged elements do not match left set")
                            continue
                        }
                        for (i in left.indices) {
                            if (right[i].id == left[i].id) {
                                violations.add("[${unit.id}/${ex.id}] fixed point at index $i: ${left[i].id}")
                            }
                        }
                    }
                }
            }
        }

        assertTrue("Expected MATCH_PAIRS exercises to audit", totalMatchPairsExercises > 0)
        assertTrue(
            "Found ${violations.size} MATCH_PAIRS derangement violations (Rule 21):\n" + violations.take(10).joinToString("\n"),
            violations.isEmpty()
        )
    }

    @Test
    fun auditSentenceChoiceCrossLanguageContract() {
        val violations = mutableListOf<String>()
        var totalTranslationChoice = 0

        for (unit in LearningRepository.units) {
            for (lesson in unit.lessons) {
                val allExercises = lesson.exercisesPart1 + lesson.exercisesPart2 + lesson.exercisesPart3
                for (ex in allExercises) {
                    if (ex.type != ExerciseType.SENTENCE_CHOICE) continue
                    val isTranslationPrompt = ex.title.contains("terjemahan", ignoreCase = true)
                    if (!isTranslationPrompt) continue
                    totalTranslationChoice++

                    val optionsContainMandarin = ex.options.any { opt ->
                        opt.any { ch -> ch in '\u4E00'..'\u9FFF' }
                    }
                    val isListening = ex.title.startsWith("Dengarkan", ignoreCase = true)
                    if (optionsContainMandarin) {
                        if (!isListening && ex.illustrationRes == 0 && ex.targetTranslation.isBlank()) {
                            violations.add("[${unit.id}/${ex.id}] Mandarin options but missing Indonesian targetTranslation")
                        }
                    } else {
                        if (ex.targetHanzi.isBlank() && ex.audioToSpeak.isBlank() && ex.illustrationRes == 0) {
                            violations.add("[${unit.id}/${ex.id}] Indonesian options but missing Mandarin prompt/audio/illustration")
                        }
                    }
                }
            }
        }

        assertTrue("Expected SENTENCE_CHOICE translation exercises to audit", totalTranslationChoice > 0)
        assertTrue(
            "Found ${violations.size} SENTENCE_CHOICE cross-language violations (Rule 22):\n" + violations.take(10).joinToString("\n"),
            violations.isEmpty()
        )
    }
}
