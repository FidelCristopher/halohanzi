package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage4Part1Exercises = listOf(
    Exercise(
        id = "u157_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把书合上。",
        targetPinyin = "Qǐng bǎ shū hé shàng.",
        targetTranslation = "Tolong tutup bukunya.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "书:shū", "把:bǎ", "合:hé", "上。:shàng."),
        correctAnswer = "请,把,书,合,上。",
        audioToSpeak = "请把书合上。"
    ),
    Exercise(
        id = "u157_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个组合很好看。",
        targetPinyin = "Zhège zǔhé hěn hǎokàn.",
        targetTranslation = "Kombinasi ini sangat bagus dilihat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好看。:hǎokàn.", "这个:Zhège", "很:hěn", "组合:zǔhé"),
        correctAnswer = "这个,组合,很,好看。",
        audioToSpeak = "这个组合很好看。"
    ),
    Exercise(
        id = "u157_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把书合上。",
        targetPinyin = "Qǐng bǎ shū hé shàng.",
        targetTranslation = "Tolong tutup bukunya.",
        sentenceWithBlank = "____ 把 书 合 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "上。:shàng.", "书:shū", "把:bǎ"),
        correctAnswer = "请,上。",
        audioToSpeak = "请把书合上。"
    ),
    Exercise(
        id = "u157_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个组合很好看。",
        targetPinyin = "Zhège zǔhé hěn hǎokàn.",
        targetTranslation = "Kombinasi ini sangat bagus dilihat.",
        sentenceWithBlank = "____ 组合 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好看。:hǎokàn.", "很:hěn", "组合:zǔhé"),
        correctAnswer = "这个,好看。",
        audioToSpeak = "这个组合很好看。"
    ),
    Exercise(
        id = "u157_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合",
        targetPinyin = "hé",
        targetTranslation = "Menutup / menyatu",
        correctAnswer = "Menutup / menyatu",
        audioToSpeak = "合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u157_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s4_p1_opt1_1", "Menutup / menyatu", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u157_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        targetTranslation = "Menggabungkan",
        correctAnswer = "Menggabungkan",
        audioToSpeak = "结合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p1_opt2_1", "Menggabungkan", "", R.drawable.art_etq_bow, true),
            PictureOption("u157_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u157_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u157_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u157_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组合",
        targetPinyin = "zǔhé",
        targetTranslation = "Kombinasi / menggabungkan",
        correctAnswer = "Kombinasi / menggabungkan",
        audioToSpeak = "组合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s4_p1_q3_pc1_opt1", "Kombinasi / menggabungkan", "", R.drawable.art_food_rice, true),
            PictureOption("u157_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u157_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s4_p1_m3_1", "合", "hé", "Menutup / menyatu"),
            MatchPairItem("u157_s4_p1_m3_2", "结合", "jiéhé", "Menggabungkan"),
            MatchPairItem("u157_s4_p1_m3_3", "组合", "zǔhé", "Kombinasi / menggabungkan")
        )
    ),

    Exercise(
        id = "u157_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menutup / menyatu",
        sentenceWithBlank = "合 (________)",
        targetHanzi = "合",
        targetPinyin = "hé",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "a", "i", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "合"
    ),

    Exercise(
        id = "u157_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggabungkan",
        sentenceWithBlank = "结合 (________)",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        correctAnswer = "jiehe",
        keyboardKeys = listOf("j", "i", "e", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "结合"
    ),

    Exercise(
        id = "u157_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 书 合 上。",
        targetPinyin = "Qǐng bǎ shū hé shàng.",
        targetTranslation = "Tolong tutup bukunya.",
        correctAnswer = "Tolong tutup bukunya.",
        audioToSpeak = "请把书合上。",
        options = listOf(
            "Tolong tutup bukunya.",
            "Mari kita bekerja sama.",
            "Terima kasih atas dukungan dan koordinasi semuanya.",
            "Tim ini bekerja sama dengan sangat baik."
        )
    ),

    Exercise(
        id = "u157_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 组合 很 好看。",
        targetPinyin = "Zhège zǔhé hěn hǎokàn.",
        targetTranslation = "Kombinasi ini sangat bagus dilihat.",
        correctAnswer = "Kombinasi ini sangat bagus dilihat.",
        illustrationRes = 0,
        audioToSpeak = "这个组合很好看。",
        options = listOf(
            "Kombinasi ini sangat bagus dilihat.",
            "Kombinasi dua warna ini sangat indah.",
            "Saya magang di rumah sakit.",
            "Ponsel ini sangat mudah dioperasikan."
        )
    ),

    Exercise(
        id = "u157_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tutup bukunya.",
        targetHanzi = "请 把 书 合 上。",
        targetPinyin = "Qǐng bǎ shū hé shàng.",
        wordChips = listOf("请:Qǐng", "书:shū", "把:bǎ", "合:hé", "上。:shàng."),
        correctAnswer = "请,把,书,合,上。",
        illustrationRes = 0,
        audioToSpeak = "请把书合上。"
    ),

    Exercise(
        id = "u157_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kombinasi ini sangat bagus dilihat.",
        targetHanzi = "这个 组合 很 好看。",
        targetPinyin = "Zhège zǔhé hěn hǎokàn.",
        wordChips = listOf("好看。:hǎokàn.", "这个:Zhège", "很:hěn", "组合:zǔhé"),
        correctAnswer = "这个,组合,很,好看。",
        audioToSpeak = "这个组合很好看。"
    )
)

val bab157Stage4Part2Exercises = listOf(
    Exercise(
        id = "u157_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        targetTranslation = "Menggabungkan",
        correctAnswer = "Menggabungkan",
        audioToSpeak = "结合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u157_s4_p2_opt1_1", "Menggabungkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u157_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u157_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组合",
        targetPinyin = "zǔhé",
        targetTranslation = "Kombinasi / menggabungkan",
        correctAnswer = "Kombinasi / menggabungkan",
        audioToSpeak = "组合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u157_s4_p2_opt2_1", "Kombinasi / menggabungkan", "", R.drawable.art_food_rice, true)
        )
    ),

    Exercise(
        id = "u157_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合",
        targetPinyin = "hé",
        targetTranslation = "Menutup / menyatu",
        correctAnswer = "Menutup / menyatu",
        audioToSpeak = "合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p2_q3_pc1_opt2", "Menutup / menyatu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u157_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u157_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s4_p2_m3_1", "合", "hé", "Menutup / menyatu"),
            MatchPairItem("u157_s4_p2_m3_2", "结合", "jiéhé", "Menggabungkan"),
            MatchPairItem("u157_s4_p2_m3_3", "组合", "zǔhé", "Kombinasi / menggabungkan")
        )
    ),

    Exercise(
        id = "u157_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggabungkan",
        sentenceWithBlank = "结合 (________)",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        correctAnswer = "jiehe",
        keyboardKeys = listOf("j", "i", "e", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "结合"
    ),

    Exercise(
        id = "u157_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kombinasi / menggabungkan",
        sentenceWithBlank = "组合 (________)",
        targetHanzi = "组合",
        targetPinyin = "zǔhé",
        correctAnswer = "zuhe",
        keyboardKeys = listOf("z", "u", "h", "e", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "组合"
    ),

    Exercise(
        id = "u157_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要把 学习 和 工作 结合。",
        targetPinyin = "Wǒmen yàobǎ xuéxí hé gōngzuò jiéhé.",
        targetTranslation = "Kita harus menggabungkan belajar dan bekerja.",
        correctAnswer = "Kita harus menggabungkan belajar dan bekerja.",
        audioToSpeak = "我们要把学习和工作结合。",
        options = listOf(
            "Kita harus menggabungkan belajar dan bekerja.",
            "Terima kasih atas dukungan dan koordinasi semuanya.",
            "Tim ini bekerja sama dengan sangat baik.",
            "Tolong tutup bukunya."
        )
    ),

    Exercise(
        id = "u157_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 两个 颜色 组合 很 美。",
        targetPinyin = "Zhè liǎnggè yánsè zǔhé hěn měi.",
        targetTranslation = "Kombinasi dua warna ini sangat indah.",
        correctAnswer = "Kombinasi dua warna ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这两个颜色组合很美。",
        options = listOf(
            "Kombinasi dua warna ini sangat indah.",
            "Saya magang di rumah sakit.",
            "Ponsel ini sangat mudah dioperasikan.",
            "Belajar perlu banyak mengikuti praktik sosial."
        )
    ),

    Exercise(
        id = "u157_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menggabungkan belajar dan bekerja.",
        targetHanzi = "我们 要把 学习 和 工作 结合。",
        targetPinyin = "Wǒmen yàobǎ xuéxí hé gōngzuò jiéhé.",
        wordChips = listOf("结合。:jiéhé.", "要把:yàobǎ", "学习:xuéxí", "和:hé", "我们:Wǒmen", "工作:gōngzuò"),
        correctAnswer = "我们,要把,学习,和,工作,结合。",
        illustrationRes = 0,
        audioToSpeak = "我们要把学习和工作结合。"
    ),

    Exercise(
        id = "u157_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kombinasi dua warna ini sangat indah.",
        targetHanzi = "这 两个 颜色 组合 很 美。",
        targetPinyin = "Zhè liǎnggè yánsè zǔhé hěn měi.",
        wordChips = listOf("美。:měi.", "颜色:yánsè", "很:hěn", "组合:zǔhé", "两个:liǎnggè", "这:Zhè"),
        correctAnswer = "这,两个,颜色,组合,很,美。",
        audioToSpeak = "这两个颜色组合很美。"
    )
)
