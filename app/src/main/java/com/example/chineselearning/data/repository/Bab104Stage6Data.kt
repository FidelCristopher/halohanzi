package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage6Part1Exercises = listOf(
    Exercise(
        id = "u104_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这就是我要的。",
        targetPinyin = "Zhè jiùshì wǒ yào de.",
        targetTranslation = "Inilah persis yang aku inginkan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的。:de.", "要:yào", "我:wǒ", "这:Zhè", "就是:jiùshì"),
        correctAnswer = "这,就是,我,要,的。",
        audioToSpeak = "这就是我要的。"
    ),
    Exercise(
        id = "u104_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的风景很自然。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn zìrán.",
        targetTranslation = "Pemandangan di sini sangat alami.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("风景:fēngjǐng", "很:hěn", "自然。:zìrán.", "这里的:Zhèlǐde"),
        correctAnswer = "这里的,风景,很,自然。",
        audioToSpeak = "这里的风景很自然。"
    ),
    Exercise(
        id = "u104_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这就是我要的。",
        targetPinyin = "Zhè jiùshì wǒ yào de.",
        targetTranslation = "Inilah persis yang aku inginkan.",
        sentenceWithBlank = "____ 就是 我 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的。:de.", "要:yào", "我:wǒ"),
        correctAnswer = "这,的。",
        audioToSpeak = "这就是我要的。"
    ),
    Exercise(
        id = "u104_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的风景很自然。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn zìrán.",
        targetTranslation = "Pemandangan di sini sangat alami.",
        sentenceWithBlank = "____ 风景 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里的:Zhèlǐde", "自然。:zìrán.", "风景:fēngjǐng", "很:hěn"),
        correctAnswer = "这里的,自然。",
        audioToSpeak = "这里的风景很自然。"
    ),
    Exercise(
        id = "u104_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尤其",
        targetPinyin = "yóuqí",
        targetTranslation = "Khususnya / terutama",
        correctAnswer = "Khususnya / terutama",
        audioToSpeak = "尤其",
        pictureOptions = listOf(
            PictureOption("u104_s6_p1_opt1_1", "Khususnya / terutama", "", R.drawable.art_pos_front, true),
            PictureOption("u104_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u104_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        targetTranslation = "Justru / persis",
        correctAnswer = "Justru / persis",
        audioToSpeak = "就是",
        pictureOptions = listOf(
            PictureOption("u104_s6_p1_opt2_1", "Justru / persis", "", R.drawable.art_calendar_clock, true),
            PictureOption("u104_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u104_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自然",
        targetPinyin = "zìrán",
        targetTranslation = "Alami / tentu saja",
        correctAnswer = "Alami / tentu saja",
        audioToSpeak = "自然",
        pictureOptions = listOf(
            PictureOption("u104_s6_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u104_s6_p1_q3_pc1_opt1", "Alami / tentu saja", "", R.drawable.art_nature_flower, true),
            PictureOption("u104_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s6_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u104_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s6_p1_m3_1", "尤其", "yóuqí", "Khususnya / terutama"),
            MatchPairItem("u104_s6_p1_m3_2", "就是", "jiùshì", "Justru / persis"),
            MatchPairItem("u104_s6_p1_m3_3", "自然", "zìrán", "Alami / tentu saja")
        )
    ),

    Exercise(
        id = "u104_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Khususnya / terutama",
        sentenceWithBlank = "尤其 (________)",
        targetHanzi = "尤其",
        targetPinyin = "yóuqí",
        correctAnswer = "youqi",
        keyboardKeys = listOf("y", "o", "u", "q", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "尤其"
    ),

    Exercise(
        id = "u104_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Justru / persis",
        sentenceWithBlank = "就是 (________)",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        correctAnswer = "jiushi",
        keyboardKeys = listOf("j", "i", "u", "s", "h", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "就是"
    ),

    Exercise(
        id = "u104_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 就是 我 要 的。",
        targetPinyin = "Zhè jiùshì wǒ yào de.",
        targetTranslation = "Inilah persis yang aku inginkan.",
        correctAnswer = "Inilah persis yang aku inginkan.",
        audioToSpeak = "这就是我要的。",
        options = listOf(
            "Inilah persis yang aku inginkan.",
            "Aku sepenuhnya setuju dengan pendapatmu.",
            "Seluruh teman sekelas menyukainya.",
            "Masakan hari ini sudah kuhabiskan seluruhnya."
        )
    ),

    Exercise(
        id = "u104_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里的 风景 很 自然。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn zìrán.",
        targetTranslation = "Pemandangan di sini sangat alami.",
        correctAnswer = "Pemandangan di sini sangat alami.",
        illustrationRes = 0,
        audioToSpeak = "这里的风景很自然。",
        options = listOf(
            "Pemandangan di sini sangat alami.",
            "Inilah persis yang aku inginkan.",
            "Aku suka buah-buahan, terutama semangka.",
            "Banyak berlatih, bahasa Mandarin tentu akan meningkat."
        )
    ),

    Exercise(
        id = "u104_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Inilah persis yang aku inginkan.",
        targetHanzi = "这 就是 我 要 的。",
        targetPinyin = "Zhè jiùshì wǒ yào de.",
        wordChips = listOf("的。:de.", "要:yào", "我:wǒ", "这:Zhè", "就是:jiùshì"),
        correctAnswer = "这,就是,我,要,的。",
        illustrationRes = 0,
        audioToSpeak = "这就是我要的。"
    ),

    Exercise(
        id = "u104_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan di sini sangat alami.",
        targetHanzi = "这里的 风景 很 自然。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn zìrán.",
        wordChips = listOf("风景:fēngjǐng", "很:hěn", "自然。:zìrán.", "这里的:Zhèlǐde"),
        correctAnswer = "这里的,风景,很,自然。",
        audioToSpeak = "这里的风景很自然。"
    )
)

val bab104Stage6Part2Exercises = listOf(
    Exercise(
        id = "u104_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        targetTranslation = "Justru / persis",
        correctAnswer = "Justru / persis",
        audioToSpeak = "就是",
        pictureOptions = listOf(
            PictureOption("u104_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u104_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s6_p2_opt1_1", "Justru / persis", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u104_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自然",
        targetPinyin = "zìrán",
        targetTranslation = "Alami / tentu saja",
        correctAnswer = "Alami / tentu saja",
        audioToSpeak = "自然",
        pictureOptions = listOf(
            PictureOption("u104_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s6_p2_opt2_1", "Alami / tentu saja", "", R.drawable.art_nature_flower, true),
            PictureOption("u104_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u104_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尤其",
        targetPinyin = "yóuqí",
        targetTranslation = "Khususnya / terutama",
        correctAnswer = "Khususnya / terutama",
        audioToSpeak = "尤其",
        pictureOptions = listOf(
            PictureOption("u104_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u104_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s6_p2_q3_pc1_opt4", "Khususnya / terutama", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u104_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s6_p2_m3_1", "尤其", "yóuqí", "Khususnya / terutama"),
            MatchPairItem("u104_s6_p2_m3_2", "就是", "jiùshì", "Justru / persis"),
            MatchPairItem("u104_s6_p2_m3_3", "自然", "zìrán", "Alami / tentu saja")
        )
    ),

    Exercise(
        id = "u104_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Justru / persis",
        sentenceWithBlank = "就是 (________)",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        correctAnswer = "jiushi",
        keyboardKeys = listOf("j", "i", "u", "s", "h", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "就是"
    ),

    Exercise(
        id = "u104_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alami / tentu saja",
        sentenceWithBlank = "自然 (________)",
        targetHanzi = "自然",
        targetPinyin = "zìrán",
        correctAnswer = "ziran",
        keyboardKeys = listOf("z", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "自然"
    ),

    Exercise(
        id = "u104_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 水果， 尤其 喜欢 西瓜。",
        targetPinyin = "Wǒ xǐhuan shuǐguǒ, yóuqí xǐhuan xīguā.",
        targetTranslation = "Aku suka buah-buahan, terutama semangka.",
        correctAnswer = "Aku suka buah-buahan, terutama semangka.",
        audioToSpeak = "我喜欢水果，尤其喜欢西瓜。",
        options = listOf(
            "Aku suka buah-buahan, terutama semangka.",
            "Seluruh teman sekelas menyukainya.",
            "Masakan hari ini sudah kuhabiskan seluruhnya.",
            "Dia sebenarnya pergi ke mana?"
        )
    ),

    Exercise(
        id = "u104_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 练习， 中文 自然 会 提高。",
        targetPinyin = "Duō liànxí, Zhōngwén zìrán huì tígāo.",
        targetTranslation = "Banyak berlatih, bahasa Mandarin tentu akan meningkat.",
        correctAnswer = "Banyak berlatih, bahasa Mandarin tentu akan meningkat.",
        illustrationRes = 0,
        audioToSpeak = "多练习，中文自然会提高。",
        options = listOf(
            "Banyak berlatih, bahasa Mandarin tentu akan meningkat.",
            "Pemandangan di sini sangat alami.",
            "Aku suka buah-buahan, terutama semangka.",
            "Mohon tunggu sebentar."
        )
    ),

    Exercise(
        id = "u104_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku suka buah-buahan, terutama semangka.",
        targetHanzi = "我 喜欢 水果， 尤其 喜欢 西瓜。",
        targetPinyin = "Wǒ xǐhuan shuǐguǒ, yóuqí xǐhuan xīguā.",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "水果，:shuǐguǒ,", "尤其:yóuqí", "西瓜。:xīguā.", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,水果，,尤其,喜欢,西瓜。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢水果，尤其喜欢西瓜。"
    ),

    Exercise(
        id = "u104_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berlatih, bahasa Mandarin tentu akan meningkat.",
        targetHanzi = "多 练习， 中文 自然 会 提高。",
        targetPinyin = "Duō liànxí, Zhōngwén zìrán huì tígāo.",
        wordChips = listOf("中文:Zhōngwén", "多:Duō", "会:huì", "练习，:liànxí,", "提高。:tígāo.", "自然:zìrán"),
        correctAnswer = "多,练习，,中文,自然,会,提高。",
        audioToSpeak = "多练习，中文自然会提高。"
    )
)
