package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 8: Tahu & Merasa
 * Kosakata: 知道 (zhīdào), 觉得 (juéde)
 */

val bab15Stage8Part1Exercises = listOf(
    Exercise(
        id = "u15_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知道",
        targetPinyin = "zhīdào",
        targetTranslation = "tahu / mengetahui",
        correctAnswer = "tahu / mengetahui",
        audioToSpeak = "知道",
        pictureOptions = listOf(
            PictureOption("u15_s8_p1_p1_1", "tahu / mengetahui", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u15_s8_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u15_s8_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u15_s8_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u15_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "觉得",
        targetPinyin = "juéde",
        targetTranslation = "merasa / berpendapat",
        correctAnswer = "merasa / berpendapat",
        audioToSpeak = "觉得",
        pictureOptions = listOf(
            PictureOption("u15_s8_p1_p2_1", "merasa / berpendapat", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u15_s8_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s8_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s8_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u15_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s8_p1_q3_1", "知道", "zhīdào", "tahu / mengetahui"),
            MatchPairItem("u15_s8_p1_q3_2", "觉得", "juéde", "merasa / berpendapat"),
            MatchPairItem("u15_s8_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s8_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahu / mengetahui",
        sentenceWithBlank = "知道 (________)",
        targetHanzi = "知道",
        targetPinyin = "zhīdào",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "知道"
    ),
    Exercise(
        id = "u15_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa / berpendapat",
        sentenceWithBlank = "觉得 (________)",
        targetHanzi = "觉得",
        targetPinyin = "juéde",
        correctAnswer = "juede",
        keyboardKeys = listOf("j", "u", "e", "d", "a", "i", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "觉得"
    ),
    Exercise(
        id = "u15_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 知道 那个 地方",
        targetPinyin = "Wǒ zhīdào nàge dìfang",
        targetTranslation = "Saya tahu tempat itu.",
        options = listOf(
            "Saya tahu tempat itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya tahu tempat itu.",
        audioToSpeak = "我知道那个地方。"
    ),
    Exercise(
        id = "u15_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 觉得 很 好听",
        targetPinyin = "Wǒ juéde hěn hǎotīng",
        targetTranslation = "Saya rasa sangat enak didengar.",
        options = listOf(
            "Saya rasa sangat enak didengar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya rasa sangat enak didengar.",
        audioToSpeak = "我觉得很好听。"
    ),
    Exercise(
        id = "u15_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 知道 那个 地方",
        targetPinyin = "Wǒ zhīdào nàge dìfang",
        targetTranslation = "Saya tahu tempat itu.",
        sentenceWithBlank = "Saya tahu tempat itu. (arti 知道 = ________)",
        options = listOf("tahu", "telepon", "ponsel", "halo (saat menelepon)"),
        correctAnswer = "tahu",
        audioToSpeak = "我知道那个地方。"
    ),
    Exercise(
        id = "u15_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tahu tempat itu.",
        targetHanzi = "我 知道 那个 地方",
        targetPinyin = "Wǒ zhīdào nàge dìfang",
        wordChips = listOf("我:Wǒ", "知道:zhīdào", "那个:nàge", "地方:dìfang"),
        correctAnswer = "我,知道,那个,地方",
        illustrationRes = 0,
        audioToSpeak = "我知道那个地方。"
    ),
    Exercise(
        id = "u15_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya rasa sangat enak didengar.",
        targetHanzi = "我 觉得 很 好听",
        targetPinyin = "Wǒ juéde hěn hǎotīng",
        wordChips = listOf("我:Wǒ", "觉得:juéde", "很:hěn", "好听:hǎotīng"),
        correctAnswer = "我,觉得,很,好听",
        audioToSpeak = "我觉得很好听。"
    )
)

val bab15Stage8Part2Exercises = listOf(
    Exercise(
        id = "u15_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知道",
        targetPinyin = "zhīdào",
        targetTranslation = "tahu / mengetahui",
        correctAnswer = "tahu / mengetahui",
        audioToSpeak = "知道",
        pictureOptions = listOf(
            PictureOption("u15_s8_p2_p1_1", "tahu / mengetahui", "", R.drawable.art_edu_study, true),
            PictureOption("u15_s8_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u15_s8_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u15_s8_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u15_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "觉得",
        targetPinyin = "juéde",
        targetTranslation = "merasa / berpendapat",
        correctAnswer = "merasa / berpendapat",
        audioToSpeak = "觉得",
        pictureOptions = listOf(
            PictureOption("u15_s8_p2_p2_1", "merasa / berpendapat", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u15_s8_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u15_s8_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s8_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u15_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s8_p2_q3_1", "知道", "zhīdào", "tahu / mengetahui"),
            MatchPairItem("u15_s8_p2_q3_2", "觉得", "juéde", "merasa / berpendapat"),
            MatchPairItem("u15_s8_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s8_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahu / mengetahui",
        sentenceWithBlank = "知道 (________)",
        targetHanzi = "知道",
        targetPinyin = "zhīdào",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "知道"
    ),
    Exercise(
        id = "u15_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa / berpendapat",
        sentenceWithBlank = "觉得 (________)",
        targetHanzi = "觉得",
        targetPinyin = "juéde",
        correctAnswer = "juede",
        keyboardKeys = listOf("j", "u", "e", "d", "a", "i", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "觉得"
    ),
    Exercise(
        id = "u15_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你知道 附近 哪儿 有 书店 吗",
        targetPinyin = "Nǐzhīdào fùjìn nǎr yǒu shūdiàn ma",
        targetTranslation = "Apakah kamu tahu di dekat sini mana ada toko buku?",
        options = listOf(
            "Apakah kamu tahu di dekat sini mana ada toko buku?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu tahu di dekat sini mana ada toko buku?",
        audioToSpeak = "你知道附近哪儿有书店吗。"
    ),
    Exercise(
        id = "u15_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我觉得 每天 练 对话 非常 有用",
        targetPinyin = "Wǒjuéde měitiān liàn duìhuà fēicháng yǒuyòng",
        targetTranslation = "Menurut saya berlatih percakapan setiap hari sangat berguna.",
        options = listOf(
            "Menurut saya berlatih percakapan setiap hari sangat berguna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menurut saya berlatih percakapan setiap hari sangat berguna.",
        audioToSpeak = "我觉得每天练对话非常有用。"
    ),
    Exercise(
        id = "u15_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你知道 附近 哪儿 有 书店 吗",
        targetPinyin = "Nǐzhīdào fùjìn nǎr yǒu shūdiàn ma",
        targetTranslation = "Apakah kamu tahu di dekat sini mana ada toko buku?",
        sentenceWithBlank = "Apakah kamu tahu di dekat sini mana ada toko buku? (arti 知道 = ________)",
        options = listOf("tahu", "telepon", "ponsel", "halo (saat menelepon)"),
        correctAnswer = "tahu",
        audioToSpeak = "你知道附近哪儿有书店吗。"
    ),
    Exercise(
        id = "u15_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu tahu di dekat sini mana ada toko buku?",
        targetHanzi = "你知道 附近 哪儿 有 书店 吗",
        targetPinyin = "Nǐzhīdào fùjìn nǎr yǒu shūdiàn ma",
        wordChips = listOf("你知道:Nǐzhīdào", "附近:fùjìn", "哪儿:nǎr", "有:yǒu", "书店:shūdiàn", "吗:ma"),
        correctAnswer = "你知道,附近,哪儿,有,书店,吗",
        illustrationRes = 0,
        audioToSpeak = "你知道附近哪儿有书店吗。"
    ),
    Exercise(
        id = "u15_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menurut saya berlatih percakapan setiap hari sangat berguna.",
        targetHanzi = "我觉得 每天 练 对话 非常 有用",
        targetPinyin = "Wǒjuéde měitiān liàn duìhuà fēicháng yǒuyòng",
        wordChips = listOf("我觉得:Wǒjuéde", "每天:měitiān", "练:liàn", "对话:duìhuà", "非常:fēicháng", "有用:yǒuyòng"),
        correctAnswer = "我觉得,每天,练,对话,非常,有用",
        audioToSpeak = "我觉得每天练对话非常有用。"
    )
)
