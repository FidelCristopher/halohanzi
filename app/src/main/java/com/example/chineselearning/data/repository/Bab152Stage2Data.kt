package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage2Part1Exercises = listOf(
    Exercise(
        id = "u152_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢学物理。",
        targetPinyin = "Wǒ xǐhuan xué wùlǐ.",
        targetTranslation = "Saya suka belajar fisika.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("物理。:wùlǐ.", "我:Wǒ", "喜欢:xǐhuan", "学:xué"),
        correctAnswer = "我,喜欢,学,物理。",
        audioToSpeak = "我喜欢学物理。"
    ),
    Exercise(
        id = "u152_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "化学课很有趣。",
        targetPinyin = "Huàxué kè hěn yǒuqù.",
        targetTranslation = "Pelajaran kimia sangat menarik.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "课:kè", "有趣。:yǒuqù.", "化学:Huàxué"),
        correctAnswer = "化学,课,很,有趣。",
        audioToSpeak = "化学课很有趣。"
    ),
    Exercise(
        id = "u152_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢学物理。",
        targetPinyin = "Wǒ xǐhuan xué wùlǐ.",
        targetTranslation = "Saya suka belajar fisika.",
        sentenceWithBlank = "____ 喜欢 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "物理。:wùlǐ.", "喜欢:xǐhuan", "学:xué"),
        correctAnswer = "我,物理。",
        audioToSpeak = "我喜欢学物理。"
    ),
    Exercise(
        id = "u152_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "化学课很有趣。",
        targetPinyin = "Huàxué kè hěn yǒuqù.",
        targetTranslation = "Pelajaran kimia sangat menarik.",
        sentenceWithBlank = "____ 课 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("化学:Huàxué", "有趣。:yǒuqù.", "很:hěn", "课:kè"),
        correctAnswer = "化学,有趣。",
        audioToSpeak = "化学课很有趣。"
    ),
    Exercise(
        id = "u152_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物理",
        targetPinyin = "wùlǐ",
        targetTranslation = "Fisika",
        correctAnswer = "Fisika",
        audioToSpeak = "物理",
        pictureOptions = listOf(
            PictureOption("u152_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u152_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s2_p1_opt1_1", "Fisika", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u152_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        targetTranslation = "Kimia",
        correctAnswer = "Kimia",
        audioToSpeak = "化学",
        pictureOptions = listOf(
            PictureOption("u152_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s2_p1_opt2_1", "Kimia", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u152_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u152_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学科",
        targetPinyin = "xuékē",
        targetTranslation = "Disiplin ilmu",
        correctAnswer = "Disiplin ilmu",
        audioToSpeak = "学科",
        pictureOptions = listOf(
            PictureOption("u152_s2_p1_q3_pc1_opt2", "Disiplin ilmu", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u152_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u152_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s2_p1_m3_1", "物理", "wùlǐ", "Fisika"),
            MatchPairItem("u152_s2_p1_m3_2", "化学", "huàxué", "Kimia"),
            MatchPairItem("u152_s2_p1_m3_3", "学科", "xuékē", "Disiplin ilmu")
        )
    ),

    Exercise(
        id = "u152_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fisika",
        sentenceWithBlank = "物理 (________)",
        targetHanzi = "物理",
        targetPinyin = "wùlǐ",
        correctAnswer = "wuli",
        keyboardKeys = listOf("w", "u", "l", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "物理"
    ),

    Exercise(
        id = "u152_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kimia",
        sentenceWithBlank = "化学 (________)",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        correctAnswer = "huaxue",
        keyboardKeys = listOf("h", "u", "a", "x", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "化学"
    ),

    Exercise(
        id = "u152_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 学 物理。",
        targetPinyin = "Wǒ xǐhuan xué wùlǐ.",
        targetTranslation = "Saya suka belajar fisika.",
        correctAnswer = "Saya suka belajar fisika.",
        audioToSpeak = "我喜欢学物理。",
        options = listOf(
            "Saya suka belajar fisika.",
            "Di universitas ada banyak disiplin ilmu berbeda.",
            "Saat SMA nilai fisikanya paling bagus.",
            "Dokter mengukur suhu tubuh saya."
        )
    ),

    Exercise(
        id = "u152_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "化学 课 很 有趣。",
        targetPinyin = "Huàxué kè hěn yǒuqù.",
        targetTranslation = "Pelajaran kimia sangat menarik.",
        correctAnswer = "Pelajaran kimia sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "化学课很有趣。",
        options = listOf(
            "Pelajaran kimia sangat menarik.",
            "Saya merekam sebuah video.",
            "Kadar vitamin buah ini sangat tinggi.",
            "Tolong bantu ukur tinggi badan saya sebentar."
        )
    ),

    Exercise(
        id = "u152_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka belajar fisika.",
        targetHanzi = "我 喜欢 学 物理。",
        targetPinyin = "Wǒ xǐhuan xué wùlǐ.",
        wordChips = listOf("物理。:wùlǐ.", "我:Wǒ", "喜欢:xǐhuan", "学:xué"),
        correctAnswer = "我,喜欢,学,物理。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢学物理。"
    ),

    Exercise(
        id = "u152_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelajaran kimia sangat menarik.",
        targetHanzi = "化学 课 很 有趣。",
        targetPinyin = "Huàxué kè hěn yǒuqù.",
        wordChips = listOf("很:hěn", "课:kè", "有趣。:yǒuqù.", "化学:Huàxué"),
        correctAnswer = "化学,课,很,有趣。",
        audioToSpeak = "化学课很有趣。"
    )
)

val bab152Stage2Part2Exercises = listOf(
    Exercise(
        id = "u152_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        targetTranslation = "Kimia",
        correctAnswer = "Kimia",
        audioToSpeak = "化学",
        pictureOptions = listOf(
            PictureOption("u152_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u152_s2_p2_opt1_1", "Kimia", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u152_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u152_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学科",
        targetPinyin = "xuékē",
        targetTranslation = "Disiplin ilmu",
        correctAnswer = "Disiplin ilmu",
        audioToSpeak = "学科",
        pictureOptions = listOf(
            PictureOption("u152_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s2_p2_opt2_1", "Disiplin ilmu", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u152_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u152_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物理",
        targetPinyin = "wùlǐ",
        targetTranslation = "Fisika",
        correctAnswer = "Fisika",
        audioToSpeak = "物理",
        pictureOptions = listOf(
            PictureOption("u152_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u152_s2_p2_q3_pc1_opt1", "Fisika", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u152_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s2_p2_m3_1", "物理", "wùlǐ", "Fisika"),
            MatchPairItem("u152_s2_p2_m3_2", "化学", "huàxué", "Kimia"),
            MatchPairItem("u152_s2_p2_m3_3", "学科", "xuékē", "Disiplin ilmu")
        )
    ),

    Exercise(
        id = "u152_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kimia",
        sentenceWithBlank = "化学 (________)",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        correctAnswer = "huaxue",
        keyboardKeys = listOf("h", "u", "a", "x", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "化学"
    ),

    Exercise(
        id = "u152_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disiplin ilmu",
        sentenceWithBlank = "学科 (________)",
        targetHanzi = "学科",
        targetPinyin = "xuékē",
        correctAnswer = "xueke",
        keyboardKeys = listOf("x", "u", "e", "k", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "学科"
    ),

    Exercise(
        id = "u152_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 里 有 很多 不同 学科。",
        targetPinyin = "Dàxué lǐ yǒu hěnduō bùtóng xuékē.",
        targetTranslation = "Di universitas ada banyak disiplin ilmu berbeda.",
        correctAnswer = "Di universitas ada banyak disiplin ilmu berbeda.",
        audioToSpeak = "大学里有很多不同学科。",
        options = listOf(
            "Di universitas ada banyak disiplin ilmu berbeda.",
            "Saat SMA nilai fisikanya paling bagus.",
            "Dokter mengukur suhu tubuh saya.",
            "Saya merekam sebuah video."
        )
    ),

    Exercise(
        id = "u152_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 高中 时 物理 成绩 最好。",
        targetPinyin = "Tā gāozhōng shí wùlǐ chéngjì zuìhǎo.",
        targetTranslation = "Saat SMA nilai fisikanya paling bagus.",
        correctAnswer = "Saat SMA nilai fisikanya paling bagus.",
        illustrationRes = 0,
        audioToSpeak = "他高中时物理成绩最好。",
        options = listOf(
            "Saat SMA nilai fisikanya paling bagus.",
            "Kadar vitamin buah ini sangat tinggi.",
            "Tolong bantu ukur tinggi badan saya sebentar.",
            "Ini adalah fakta."
        )
    ),

    Exercise(
        id = "u152_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di universitas ada banyak disiplin ilmu berbeda.",
        targetHanzi = "大学 里 有 很多 不同 学科。",
        targetPinyin = "Dàxué lǐ yǒu hěnduō bùtóng xuékē.",
        wordChips = listOf("学科。:xuékē.", "很多:hěnduō", "有:yǒu", "大学:Dàxué", "不同:bùtóng", "里:lǐ"),
        correctAnswer = "大学,里,有,很多,不同,学科。",
        illustrationRes = 0,
        audioToSpeak = "大学里有很多不同学科。"
    ),

    Exercise(
        id = "u152_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat SMA nilai fisikanya paling bagus.",
        targetHanzi = "他 高中 时 物理 成绩 最好。",
        targetPinyin = "Tā gāozhōng shí wùlǐ chéngjì zuìhǎo.",
        wordChips = listOf("物理:wùlǐ", "他:Tā", "最好。:zuìhǎo.", "高中:gāozhōng", "成绩:chéngjì", "时:shí"),
        correctAnswer = "他,高中,时,物理,成绩,最好。",
        audioToSpeak = "他高中时物理成绩最好。"
    )
)
