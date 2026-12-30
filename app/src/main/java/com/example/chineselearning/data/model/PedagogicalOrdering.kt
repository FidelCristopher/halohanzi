package com.example.chineselearning.data.model

/**
 * Rule 20: Progressive Pedagogical Scaffolding Order (Input -> Recognition -> Guided -> Production).
 * Ensures every stage part introduces vocabulary first (Picture Choice, Match Pairs, Pinyin)
 * before asking learners to read sentences, fill blanks, or construct full Mandarin translations.
 */
fun List<Exercise>.orderedPedagogically(): List<Exercise> {
    if (size <= 1) return this
    return this.withIndex()
        .sortedWith(
            compareBy<IndexedValue<Exercise>>(
                { exercisePedagogicalTier(it.value) },
                { it.index }
            )
        )
        .map { it.value }
}

fun exercisePedagogicalTier(exercise: Exercise): Int {
    return when (exercise.type) {
        ExerciseType.PICTURE_CHOICE -> 1
        ExerciseType.MATCH_PAIRS -> 2
        ExerciseType.PINYIN_KEYBOARD -> 3
        ExerciseType.SENTENCE_CHOICE -> 4
        ExerciseType.FILL_BLANK -> 5
        ExerciseType.IMAGE_SENTENCE_COMPLETE -> 5
        ExerciseType.DIALOGUE_COMPLETE -> 6
        ExerciseType.SENTENCE_BUILDER -> {
            val isListening = exercise.title.contains("dengar", ignoreCase = true) ||
                exercise.title.startsWith("Dengarkan", ignoreCase = true)
            if (isListening) 6 else 7
        }
    }
}
