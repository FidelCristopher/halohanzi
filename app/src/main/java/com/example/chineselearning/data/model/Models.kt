package com.example.chineselearning.data.model

data class WordToken(
    val hanzi: String,
    val pinyin: String,
    val meaning: String,
    val detail: String = ""
)

data class Sentence(
    val id: String,
    val hanzi: String,
    val pinyin: String,
    val translation: String,
    val tokens: List<WordToken>
)

data class StoryQuestion(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class Story(
    val id: String,
    val titleHanzi: String,
    val titlePinyin: String,
    val titleTranslation: String,
    val level: String,
    val category: String,
    val description: String,
    val coverEmoji: String = "📖",
    val estimatedReadMinutes: Int,
    val sentences: List<Sentence>,
    val questions: List<StoryQuestion>,
    val coverImageRes: Int = 0
)

data class Word(
    val id: String,
    val hanzi: String,
    val pinyin: String,
    val translation: String,
    val partOfSpeech: String,
    val exampleHanzi: String,
    val examplePinyin: String,
    val exampleTranslation: String,
    val hskLevel: Int = 1,
    var isSaved: Boolean = false
)

enum class ExerciseType {
    PICTURE_CHOICE,     // Pilih gambar yang benar (2x2 grid)
    MATCH_PAIRS,        // Ketuk pasangan yang sesuai (Left Hanzi, Right Translation)
    FILL_BLANK,         // Lengkapi terjemahan (Blank underline + options chips)
    SENTENCE_CHOICE,    // Pilih terjemahan yang benar (4 cards)
    SENTENCE_BUILDER,   // Apa yang Anda dengar / Susun kata
    PINYIN_KEYBOARD,    // Masukkan kata yang hilang / Lengkapi terjemahan dengan ketik pinyin
    DIALOGUE_COMPLETE,  // Lengkapi percakapan 2 arah (mode pertanyaan & mode jawaban)
    IMAGE_SENTENCE_COMPLETE // Lengkapi kalimat berdasarkan gambar adegan
}

data class PictureOption(
    val id: String,
    val label: String,
    val emoji: String = "",
    val iconRes: Int = 0,
    val isCorrect: Boolean = false
)

data class MatchPairItem(
    val id: String,
    val hanzi: String,
    val pinyin: String,
    val translation: String,
    val isAudioOnly: Boolean = false,
    val audioToSpeak: String = ""
)

data class Exercise(
    val id: String,
    val type: ExerciseType,
    val title: String, // e.g. "Pilih gambar yang benar", "Ketuk pasangan yang sesuai"
    val targetHanzi: String = "",
    val targetPinyin: String = "",
    val targetTranslation: String = "",
    val sentenceWithBlank: String = "", // e.g. "Saya _______ orang Indonesia."
    val options: List<String> = emptyList(),
    val pictureOptions: List<PictureOption> = emptyList(),
    val matchPairs: List<MatchPairItem> = emptyList(),
    val wordChips: List<String> = emptyList(),
    val correctAnswer: String = "",
    val audioToSpeak: String = "",
    val staticLeadingText: String = "",
    val staticLeadingPinyin: String = "",
    val staticTrailingText: String = "",
    val staticTrailingPinyin: String = "",
    val hasCommaAfterSlot1: Boolean = false,
    val isImmersiveSpeaker: Boolean = false,
    val dialogueSpeakerText: String = "",
    val dialogueSpeakerPinyin: String = "",
    val dialogueSpeakerTranslation: String = "",
    val hasTrailingLine2: Boolean = false,
    val trailingLine2Text: String = "",
    val trailingLine2Pinyin: String = "",
    val hasSlotsOnLine2: Boolean = false,
    val illustrationRes: Int = 0,
    val dialogueBlankIsFirst: Boolean = false,
    val dialogueThumbnailRes: Int = 0,
    val keyboardKeys: List<String> = emptyList()
)

data class Lesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val grammarNote: String,
    val newWords: List<Word>,
    val exercises: List<Exercise> = emptyList(),
    val exercisesPart1: List<Exercise> = emptyList(),
    val exercisesPart2: List<Exercise> = emptyList(),
    val exercisesPart3: List<Exercise> = emptyList()
) {
    fun getExercisesForPart(part: Int): List<Exercise> {
        return when (part) {
            1 -> if (exercisesPart1.isNotEmpty()) exercisesPart1 else exercises
            2 -> if (exercisesPart2.isNotEmpty()) exercisesPart2 else exercises
            3 -> if (exercisesPart3.isNotEmpty()) exercisesPart3 else exercises
            else -> exercises
        }
    }
}

enum class NodeIconType {
    CAP,        // Graduation cap
    DUMBBELL,   // 'H' dumbbell
    SHUFFLE,    // Cross / shuffle arrows
    BOOK,       // Reading / Quiz icon
    CHEST,      // Checkpoint chest with handshake
    REST_AREA   // Unit transition gas pump
}

data class PathNode(
    val id: String,
    val title: String,
    val color: androidx.compose.ui.graphics.Color,
    val iconType: NodeIconType,
    val isCompleted: Boolean = false,
    val lessonId: String = ""
)

data class UnitCourse(
    val id: String,
    val unitNumber: Int,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val level: String,
    val bannerTitle: String,
    val lessons: List<Lesson>,
    val story: Story,
    val nodes: List<PathNode> = emptyList()
)
