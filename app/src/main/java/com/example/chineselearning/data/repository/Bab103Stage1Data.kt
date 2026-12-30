package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage1Part1Exercises = listOf(
    Exercise(
        id = "u103_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事由我来做。",
        targetPinyin = "Zhèjiànshì yóu wǒ lái zuò.",
        targetTranslation = "Urusan ini biar aku yang kerjakan.",
        dialogueSpeakerText = "下雨了，于是我们回家。",
        dialogueSpeakerPinyin = "Xiàyǔle, yúshì wǒmen huíjiā.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("做。:zuò.", "来:lái", "由:yóu", "这件事:Zhèjiànshì", "我:wǒ"),
        correctAnswer = "这件事,由,我,来,做。",
        audioToSpeak = "这件事由我来做。"
    ),
    Exercise(
        id = "u103_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨了，于是我们回家。",
        targetPinyin = "Xiàyǔle, yúshì wǒmen huíjiā.",
        targetTranslation = "Hujan turun, maka kami pulang.",
        dialogueSpeakerText = "这件事由我来做。",
        dialogueSpeakerPinyin = "Zhèjiànshì yóu wǒ lái zuò.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下雨了，:Xiàyǔle,", "于是:yúshì", "我们:wǒmen", "回家。:huíjiā."),
        correctAnswer = "下雨了，,于是,我们,回家。",
        audioToSpeak = "下雨了，于是我们回家。"
    ),
    Exercise(
        id = "u103_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事由我来做。",
        targetPinyin = "Zhèjiànshì yóu wǒ lái zuò.",
        targetTranslation = "Urusan ini biar aku yang kerjakan.",
        sentenceWithBlank = "____ 由 我 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件事:Zhèjiànshì", "做。:zuò.", "来:lái", "由:yóu"),
        correctAnswer = "这件事,做。",
        audioToSpeak = "这件事由我来做。"
    ),
    Exercise(
        id = "u103_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨了，于是我们回家。",
        targetPinyin = "Xiàyǔle, yúshì wǒmen huíjiā.",
        targetTranslation = "Hujan turun, maka kami pulang.",
        sentenceWithBlank = "____ 于是 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨了，:Xiàyǔle,", "回家。:huíjiā.", "于是:yúshì", "我们:wǒmen"),
        correctAnswer = "下雨了，,回家。",
        audioToSpeak = "下雨了，于是我们回家。"
    ),
    Exercise(
        id = "u103_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由于",
        targetPinyin = "yóuyú",
        targetTranslation = "Karena / disebabkan oleh",
        correctAnswer = "Karena / disebabkan oleh",
        audioToSpeak = "由于",
        pictureOptions = listOf(
            PictureOption("u103_s1_p1_opt1_1", "Karena / disebabkan oleh", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u103_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u103_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        targetTranslation = "Maka / lalu",
        correctAnswer = "Maka / lalu",
        audioToSpeak = "于是",
        pictureOptions = listOf(
            PictureOption("u103_s1_p1_opt2_1", "Maka / lalu", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u103_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u103_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u103_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由",
        targetPinyin = "yóu",
        targetTranslation = "Oleh / dari",
        correctAnswer = "Oleh / dari",
        audioToSpeak = "由",
        pictureOptions = listOf(
            PictureOption("u103_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s1_p1_q3_pc1_opt1", "Oleh / dari", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u103_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u103_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u103_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p1_m3_1", "由于", "yóuyú", "Karena / disebabkan oleh"),
            MatchPairItem("u103_s1_p1_m3_2", "于是", "yúshì", "Maka / lalu"),
            MatchPairItem("u103_s1_p1_m3_3", "由", "yóu", "Oleh / dari")
        )
    ),

    Exercise(
        id = "u103_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karena / disebabkan oleh",
        sentenceWithBlank = "由于 (________)",
        targetHanzi = "由于",
        targetPinyin = "yóuyú",
        correctAnswer = "youyu",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "由于"
    ),

    Exercise(
        id = "u103_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Maka / lalu",
        sentenceWithBlank = "于是 (________)",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        correctAnswer = "yushi",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "于是"
    ),

    Exercise(
        id = "u103_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事 由 我 来 做。",
        targetPinyin = "Zhèjiànshì yóu wǒ lái zuò.",
        targetTranslation = "Urusan ini biar aku yang kerjakan.",
        correctAnswer = "Urusan ini biar aku yang kerjakan.",
        audioToSpeak = "这件事由我来做。",
        options = listOf(
            "Urusan ini biar aku yang kerjakan.",
            "Barangnya bagus, namun agak mahal.",
            "Dia sangat sibuk, namun sangat gembira.",
            "Aku ingin pergi, akan tetapi tidak punya waktu."
        )
    ),

    Exercise(
        id = "u103_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨了， 于是 我们 回家。",
        targetPinyin = "Xiàyǔle, yúshì wǒmen huíjiā.",
        targetTranslation = "Hujan turun, maka kami pulang.",
        correctAnswer = "Hujan turun, maka kami pulang.",
        illustrationRes = 0,
        audioToSpeak = "下雨了，于是我们回家。",
        options = listOf(
            "Hujan turun, maka kami pulang.",
            "Aku ingin pergi, akan tetapi tidak punya waktu.",
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Aku membeli satu helai yang lain."
        )
    ),

    Exercise(
        id = "u103_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Urusan ini biar aku yang kerjakan.",
        targetHanzi = "这件事 由 我 来 做。",
        targetPinyin = "Zhèjiànshì yóu wǒ lái zuò.",
        wordChips = listOf("做。:zuò.", "来:lái", "由:yóu", "这件事:Zhèjiànshì", "我:wǒ"),
        correctAnswer = "这件事,由,我,来,做。",
        illustrationRes = 0,
        audioToSpeak = "这件事由我来做。"
    ),

    Exercise(
        id = "u103_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan turun, maka kami pulang.",
        targetHanzi = "下雨了， 于是 我们 回家。",
        targetPinyin = "Xiàyǔle, yúshì wǒmen huíjiā.",
        wordChips = listOf("下雨了，:Xiàyǔle,", "于是:yúshì", "我们:wǒmen", "回家。:huíjiā."),
        correctAnswer = "下雨了，,于是,我们,回家。",
        audioToSpeak = "下雨了，于是我们回家。"
    )
)

val bab103Stage1Part2Exercises = listOf(
    Exercise(
        id = "u103_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        targetTranslation = "Maka / lalu",
        correctAnswer = "Maka / lalu",
        audioToSpeak = "于是",
        pictureOptions = listOf(
            PictureOption("u103_s1_p2_opt1_1", "Maka / lalu", "", R.drawable.art_digi_camera, true),
            PictureOption("u103_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u103_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由",
        targetPinyin = "yóu",
        targetTranslation = "Oleh / dari",
        correctAnswer = "Oleh / dari",
        audioToSpeak = "由",
        pictureOptions = listOf(
            PictureOption("u103_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u103_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u103_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s1_p2_opt2_1", "Oleh / dari", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u103_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由于",
        targetPinyin = "yóuyú",
        targetTranslation = "Karena / disebabkan oleh",
        correctAnswer = "Karena / disebabkan oleh",
        audioToSpeak = "由于",
        pictureOptions = listOf(
            PictureOption("u103_s1_p2_q3_pc1_opt3", "Karena / disebabkan oleh", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u103_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u103_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s1_p2_m3_1", "由于", "yóuyú", "Karena / disebabkan oleh"),
            MatchPairItem("u103_s1_p2_m3_2", "于是", "yúshì", "Maka / lalu"),
            MatchPairItem("u103_s1_p2_m3_3", "由", "yóu", "Oleh / dari")
        )
    ),

    Exercise(
        id = "u103_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Maka / lalu",
        sentenceWithBlank = "于是 (________)",
        targetHanzi = "于是",
        targetPinyin = "yúshì",
        correctAnswer = "yushi",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "于是"
    ),

    Exercise(
        id = "u103_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Oleh / dari",
        sentenceWithBlank = "由 (________)",
        targetHanzi = "由",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "由"
    ),

    Exercise(
        id = "u103_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 天气 冷， 他 没 跑步。",
        targetPinyin = "Yóuyú tiānqì lěng, tā méi pǎobù.",
        targetTranslation = "Karena cuaca dingin, dia tidak berlari.",
        correctAnswer = "Karena cuaca dingin, dia tidak berlari.",
        audioToSpeak = "由于天气冷，他没跑步。",
        options = listOf(
            "Karena cuaca dingin, dia tidak berlari.",
            "Dia sangat sibuk, namun sangat gembira.",
            "Aku ingin pergi, akan tetapi tidak punya waktu.",
            "Dia sudah belajar lama, padahal masih belum bisa."
        )
    ),

    Exercise(
        id = "u103_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 很 累， 于是 早早 睡觉。",
        targetPinyin = "Wǒ hěn lèi, yúshì zǎozǎo shuìjiào.",
        targetTranslation = "Aku sangat lelah, maka aku tidur lebih awal.",
        correctAnswer = "Aku sangat lelah, maka aku tidur lebih awal.",
        illustrationRes = 0,
        audioToSpeak = "我很累，于是早早睡觉。",
        options = listOf(
            "Aku sangat lelah, maka aku tidur lebih awal.",
            "Dia sudah belajar lama, padahal masih belum bisa.",
            "Aku membeli satu helai yang lain.",
            "Dia pintar dan juga sangat giat."
        )
    ),

    Exercise(
        id = "u103_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena cuaca dingin, dia tidak berlari.",
        targetHanzi = "由于 天气 冷， 他 没 跑步。",
        targetPinyin = "Yóuyú tiānqì lěng, tā méi pǎobù.",
        wordChips = listOf("由于:Yóuyú", "没:méi", "天气:tiānqì", "跑步。:pǎobù.", "冷，:lěng,", "他:tā"),
        correctAnswer = "由于,天气,冷，,他,没,跑步。",
        illustrationRes = 0,
        audioToSpeak = "由于天气冷，他没跑步。"
    ),

    Exercise(
        id = "u103_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sangat lelah, maka aku tidur lebih awal.",
        targetHanzi = "我 很 累， 于是 早早 睡觉。",
        targetPinyin = "Wǒ hěn lèi, yúshì zǎozǎo shuìjiào.",
        wordChips = listOf("于是:yúshì", "累，:lèi,", "我:Wǒ", "早早:zǎozǎo", "很:hěn", "睡觉。:shuìjiào."),
        correctAnswer = "我,很,累，,于是,早早,睡觉。",
        audioToSpeak = "我很累，于是早早睡觉。"
    )
)
