package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 1: Timur & Barat
 * Kosakata: 东 (dōng), 东方 (dōngfāng), 西 (xī)
 */

val bab37Stage1Part1Exercises = listOf(
    Exercise(
        id = "u37_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太阳从东边升起",
        targetPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        targetTranslation = "Matahari terbit dari arah timur.",
        dialogueSpeakerText = "超市在学校西边",
        dialogueSpeakerPinyin = "Chāoshì zài xuéxiào xī biān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("边:biān", "从:cóng", "升起:shēngqǐ", "东:dōng", "太阳:Tàiyáng"),
        correctAnswer = "太阳,从,东,边,升起",
        audioToSpeak = "太阳从东边升起。"
    ),
    Exercise(
        id = "u37_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "超市在学校西边",
        targetPinyin = "Chāoshì zài xuéxiào xī biān",
        targetTranslation = "Supermarket ada di sebelah barat sekolah.",
        dialogueSpeakerText = "太阳从东边升起",
        dialogueSpeakerPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学校:xuéxiào", "超市:Chāoshì", "西:xī", "边:biān", "在:zài"),
        correctAnswer = "超市,在,学校,西,边",
        audioToSpeak = "超市在学校西边。"
    ),
    Exercise(
        id = "u37_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太阳从东边升起",
        targetPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        targetTranslation = "Matahari terbit dari arah timur.",
        sentenceWithBlank = "____ 从 东 边 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太阳:Tàiyáng", "升起:shēngqǐ", "边:biān", "从:cóng"),
        correctAnswer = "太阳,升起",
        audioToSpeak = "太阳从东边升起。"
    ),
    Exercise(
        id = "u37_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "超市在学校西边",
        targetPinyin = "Chāoshì zài xuéxiào xī biān",
        targetTranslation = "Supermarket ada di sebelah barat sekolah.",
        sentenceWithBlank = "____ 在 学校 西 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("超市:Chāoshì", "边:biān", "学校:xuéxiào", "西:xī"),
        correctAnswer = "超市,边",
        audioToSpeak = "超市在学校西边。"
    ),
    Exercise(
        id = "u37_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u37_s1_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s1_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s1_p1_p1_1", "timur", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u37_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_p2_1", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u37_s1_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u37_s1_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u37_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西",
        targetPinyin = "xī",
        targetTranslation = "barat",
        correctAnswer = "barat",
        audioToSpeak = "西",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u37_s1_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u37_s1_p1_q3_pc1_opt1", "barat", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u37_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        targetTranslation = "arah barat / dunia barat",
        correctAnswer = "arah barat / dunia barat",
        audioToSpeak = "西方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_q3_pc2_opt3", "arah barat / dunia barat", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s1_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s1_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u37_s1_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u37_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p1_q3_1", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p1_q3_2", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p1_q3_3", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p1_q3_4", "西方", "xīfāng", "arah barat / dunia barat")
        )
    ),
    Exercise(
        id = "u37_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur",
        sentenceWithBlank = "东 (________)",
        targetHanzi = "东",
        targetPinyin = "dōng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "东"
    ),
    Exercise(
        id = "u37_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah timur",
        sentenceWithBlank = "东方 (________)",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        correctAnswer = "dongfang",
        keyboardKeys = listOf("d", "o", "n", "g", "f", "a", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "东方"
    ),
    Exercise(
        id = "u37_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 从 东 边 升起",
        targetPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        targetTranslation = "Matahari terbit dari arah timur.",
        options = listOf(
            "Matahari terbit dari arah timur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matahari terbit dari arah timur.",
        audioToSpeak = "太阳从东边升起。"
    ),
    Exercise(
        id = "u37_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 在 学校 西 边",
        targetPinyin = "Chāoshì zài xuéxiào xī biān",
        targetTranslation = "Supermarket ada di sebelah barat sekolah.",
        options = listOf(
            "Supermarket ada di sebelah barat sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supermarket ada di sebelah barat sekolah.",
        audioToSpeak = "超市在学校西边。"
    ),
    Exercise(
        id = "u37_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太阳 从 东 边 升起",
        targetPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        targetTranslation = "Matahari terbit dari arah timur.",
        sentenceWithBlank = "Matahari terbit dari arah ________.",
        options = listOf("arah timur", "barat", "arah barat", "timur"),
        correctAnswer = "timur",
        audioToSpeak = "太阳从东边升起。"
    ),
    Exercise(
        id = "u37_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matahari terbit dari arah timur.",
        targetHanzi = "太阳 从 东 边 升起",
        targetPinyin = "Tàiyáng cóng dōng biān shēngqǐ",
        wordChips = listOf("边:biān", "从:cóng", "升起:shēngqǐ", "东:dōng", "太阳:Tàiyáng"),
        correctAnswer = "太阳,从,东,边,升起",
        illustrationRes = 0,
        audioToSpeak = "太阳从东边升起。"
    ),
    Exercise(
        id = "u37_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Supermarket ada di sebelah barat sekolah.",
        targetHanzi = "超市 在 学校 西 边",
        targetPinyin = "Chāoshì zài xuéxiào xī biān",
        wordChips = listOf("学校:xuéxiào", "超市:Chāoshì", "西:xī", "边:biān", "在:zài"),
        correctAnswer = "超市,在,学校,西,边",
        audioToSpeak = "超市在学校西边。"
    )
)

val bab37Stage1Part2Exercises = listOf(
    Exercise(
        id = "u37_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u37_s1_p2_p1_1", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u37_s1_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u37_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西",
        targetPinyin = "xī",
        targetTranslation = "barat",
        correctAnswer = "barat",
        audioToSpeak = "西",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u37_s1_p2_p2_1", "barat", "", R.drawable.art_pos_left, true),
            PictureOption("u37_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u37_s1_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u37_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s1_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u37_s1_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u37_s1_p2_q3_pc1_opt1", "timur", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u37_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        targetTranslation = "arah barat / dunia barat",
        correctAnswer = "arah barat / dunia barat",
        audioToSpeak = "西方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_q3_pc2_opt3", "arah barat / dunia barat", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s1_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u37_s1_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u37_s1_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u37_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p2_q3_1", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p2_q3_2", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p2_q3_4", "西方", "xīfāng", "arah barat / dunia barat")
        )
    ),
    Exercise(
        id = "u37_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah timur",
        sentenceWithBlank = "东方 (________)",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        correctAnswer = "dongfang",
        keyboardKeys = listOf("d", "o", "n", "g", "f", "a", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "东方"
    ),
    Exercise(
        id = "u37_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat",
        sentenceWithBlank = "西 (________)",
        targetHanzi = "西",
        targetPinyin = "xī",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "西"
    ),
    Exercise(
        id = "u37_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨东方 天空 慢慢 出现了 美丽的 朝霞",
        targetPinyin = "Qīngchéndōngfāng tiānkōng mànmàn chūxiànle měilìde zhāoxiá",
        targetTranslation = "Pagi hari langit arah timur perlahan memunculkan cahaya fajar yang indah.",
        options = listOf(
            "Pagi hari langit arah timur perlahan memunculkan cahaya fajar yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari langit arah timur perlahan memunculkan cahaya fajar yang indah.",
        audioToSpeak = "清晨东方天空慢慢出现了美丽的朝霞。"
    ),
    Exercise(
        id = "u37_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沿这条路 往西 走五 分钟 就到 地铁站",
        targetPinyin = "Yánzhètiáolù wǎngxī zǒuwǔ fēnzhōng jiùdào dìtiězhàn",
        targetTranslation = "Jalan ke barat menyusuri jalan ini lima menit langsung sampai stasiun MRT.",
        options = listOf(
            "Jalan ke barat menyusuri jalan ini lima menit langsung sampai stasiun MRT.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan ke barat menyusuri jalan ini lima menit langsung sampai stasiun MRT.",
        audioToSpeak = "沿这条路往西走五分钟就到地铁站。"
    ),
    Exercise(
        id = "u37_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清晨东方 天空 慢慢 出现了 美丽的 朝霞",
        targetPinyin = "Qīngchéndōngfāng tiānkōng mànmàn chūxiànle měilìde zhāoxiá",
        targetTranslation = "Pagi hari langit arah timur perlahan memunculkan cahaya fajar yang indah.",
        sentenceWithBlank = "Pagi hari langit ________ perlahan memunculkan cahaya fajar yang indah.",
        options = listOf("barat", "timur", "arah timur", "arah barat"),
        correctAnswer = "arah timur",
        audioToSpeak = "清晨东方天空慢慢出现了美丽的朝霞。"
    ),
    Exercise(
        id = "u37_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari langit arah timur perlahan memunculkan cahaya fajar yang indah.",
        targetHanzi = "清晨东方 天空 慢慢 出现了 美丽的 朝霞",
        targetPinyin = "Qīngchéndōngfāng tiānkōng mànmàn chūxiànle měilìde zhāoxiá",
        wordChips = listOf("清晨东方:Qīngchéndōngfāng", "美丽的:měilìde", "出现了:chūxiànle", "朝霞:zhāoxiá", "慢慢:mànmàn", "天空:tiānkōng"),
        correctAnswer = "清晨东方,天空,慢慢,出现了,美丽的,朝霞",
        illustrationRes = 0,
        audioToSpeak = "清晨东方天空慢慢出现了美丽的朝霞。"
    ),
    Exercise(
        id = "u37_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan ke barat menyusuri jalan ini lima menit langsung sampai stasiun MRT.",
        targetHanzi = "沿这条路 往西 走五 分钟 就到 地铁站",
        targetPinyin = "Yánzhètiáolù wǎngxī zǒuwǔ fēnzhōng jiùdào dìtiězhàn",
        wordChips = listOf("往西:wǎngxī", "分钟:fēnzhōng", "地铁站:dìtiězhàn", "沿这条路:Yánzhètiáolù", "就到:jiùdào", "走五:zǒuwǔ"),
        correctAnswer = "沿这条路,往西,走五,分钟,就到,地铁站",
        audioToSpeak = "沿这条路往西走五分钟就到地铁站。"
    )
)
