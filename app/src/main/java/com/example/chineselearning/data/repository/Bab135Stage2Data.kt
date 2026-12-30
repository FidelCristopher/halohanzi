package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage2Part1Exercises = listOf(
    Exercise(
        id = "u135_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他精力非常充沛。",
        targetPinyin = "Tā jīnglì fēicháng chōngpèi.",
        targetTranslation = "Energinya sangat melimpah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "非常:fēicháng", "精力:jīnglì", "充沛。:chōngpèi."),
        correctAnswer = "他,精力,非常,充沛。",
        audioToSpeak = "他精力非常充沛。"
    ),
    Exercise(
        id = "u135_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爬山很消耗体力。",
        targetPinyin = "Páshān hěn xiāohào tǐlì.",
        targetTranslation = "Mendaki gunung sangat menguras tenaga fisik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爬山:Páshān", "消耗:xiāohào", "体力。:tǐlì.", "很:hěn"),
        correctAnswer = "爬山,很,消耗,体力。",
        audioToSpeak = "爬山很消耗体力。"
    ),
    Exercise(
        id = "u135_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他精力非常充沛。",
        targetPinyin = "Tā jīnglì fēicháng chōngpèi.",
        targetTranslation = "Energinya sangat melimpah.",
        sentenceWithBlank = "____ 精力 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "充沛。:chōngpèi.", "非常:fēicháng", "精力:jīnglì"),
        correctAnswer = "他,充沛。",
        audioToSpeak = "他精力非常充沛。"
    ),
    Exercise(
        id = "u135_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爬山很消耗体力。",
        targetPinyin = "Páshān hěn xiāohào tǐlì.",
        targetTranslation = "Mendaki gunung sangat menguras tenaga fisik.",
        sentenceWithBlank = "____ 很 消耗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爬山:Páshān", "体力。:tǐlì.", "消耗:xiāohào", "很:hěn"),
        correctAnswer = "爬山,体力。",
        audioToSpeak = "爬山很消耗体力。"
    ),
    Exercise(
        id = "u135_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精力",
        targetPinyin = "jīnglì",
        targetTranslation = "energi, semangat",
        correctAnswer = "energi, semangat",
        audioToSpeak = "精力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s2_p1_opt1_1", "energi, semangat", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u135_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        targetTranslation = "tenaga fisik, stamina",
        correctAnswer = "tenaga fisik, stamina",
        audioToSpeak = "体力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u135_s2_p1_opt2_1", "tenaga fisik, stamina", "", R.drawable.art_sport_running, true)
        )
    ),

    Exercise(
        id = "u135_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力",
        targetPinyin = "lì",
        targetTranslation = "tenaga, kekuatan",
        correctAnswer = "tenaga, kekuatan",
        audioToSpeak = "力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s2_p1_q3_pc1_opt2", "tenaga, kekuatan", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u135_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s2_p1_m3_1", "精力", "jīnglì", "energi, semangat"),
            MatchPairItem("u135_s2_p1_m3_2", "体力", "tǐlì", "tenaga fisik, stamina"),
            MatchPairItem("u135_s2_p1_m3_3", "力", "lì", "tenaga, kekuatan")
        )
    ),

    Exercise(
        id = "u135_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi, semangat",
        sentenceWithBlank = "精力 (________)",
        targetHanzi = "精力",
        targetPinyin = "jīnglì",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "精力"
    ),

    Exercise(
        id = "u135_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga fisik, stamina",
        sentenceWithBlank = "体力 (________)",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        correctAnswer = "tili",
        keyboardKeys = listOf("t", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "m"),
        audioToSpeak = "体力"
    ),

    Exercise(
        id = "u135_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 精力 非常 充沛。",
        targetPinyin = "Tā jīnglì fēicháng chōngpèi.",
        targetTranslation = "Energinya sangat melimpah.",
        correctAnswer = "Energinya sangat melimpah.",
        audioToSpeak = "他精力非常充沛。",
        options = listOf(
            "Energinya sangat melimpah.",
            "Banyak makan sayur buah membantu menambah stamina kita.",
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Kami menyelesaikan tugas sekuat tenaga."
        )
    ),

    Exercise(
        id = "u135_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爬山 很 消耗 体力。",
        targetPinyin = "Páshān hěn xiāohào tǐlì.",
        targetTranslation = "Mendaki gunung sangat menguras tenaga fisik.",
        correctAnswer = "Mendaki gunung sangat menguras tenaga fisik.",
        illustrationRes = 0,
        audioToSpeak = "爬山很消耗体力。",
        options = listOf(
            "Mendaki gunung sangat menguras tenaga fisik.",
            "Suaranya tegas dan bertenaga.",
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan."
        )
    ),

    Exercise(
        id = "u135_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Energinya sangat melimpah.",
        targetHanzi = "他 精力 非常 充沛。",
        targetPinyin = "Tā jīnglì fēicháng chōngpèi.",
        wordChips = listOf("他:Tā", "非常:fēicháng", "精力:jīnglì", "充沛。:chōngpèi."),
        correctAnswer = "他,精力,非常,充沛。",
        illustrationRes = 0,
        audioToSpeak = "他精力非常充沛。"
    ),

    Exercise(
        id = "u135_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendaki gunung sangat menguras tenaga fisik.",
        targetHanzi = "爬山 很 消耗 体力。",
        targetPinyin = "Páshān hěn xiāohào tǐlì.",
        wordChips = listOf("爬山:Páshān", "消耗:xiāohào", "体力。:tǐlì.", "很:hěn"),
        correctAnswer = "爬山,很,消耗,体力。",
        audioToSpeak = "爬山很消耗体力。"
    )
)

val bab135Stage2Part2Exercises = listOf(
    Exercise(
        id = "u135_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        targetTranslation = "tenaga fisik, stamina",
        correctAnswer = "tenaga fisik, stamina",
        audioToSpeak = "体力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p2_opt1_1", "tenaga fisik, stamina", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u135_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u135_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力",
        targetPinyin = "lì",
        targetTranslation = "tenaga, kekuatan",
        correctAnswer = "tenaga, kekuatan",
        audioToSpeak = "力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s2_p2_opt2_1", "tenaga, kekuatan", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u135_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精力",
        targetPinyin = "jīnglì",
        targetTranslation = "energi, semangat",
        correctAnswer = "energi, semangat",
        audioToSpeak = "精力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s2_p2_q3_pc1_opt2", "energi, semangat", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u135_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s2_p2_m3_1", "精力", "jīnglì", "energi, semangat"),
            MatchPairItem("u135_s2_p2_m3_2", "体力", "tǐlì", "tenaga fisik, stamina"),
            MatchPairItem("u135_s2_p2_m3_3", "力", "lì", "tenaga, kekuatan")
        )
    ),

    Exercise(
        id = "u135_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga fisik, stamina",
        sentenceWithBlank = "体力 (________)",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        correctAnswer = "tili",
        keyboardKeys = listOf("t", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "m"),
        audioToSpeak = "体力"
    ),

    Exercise(
        id = "u135_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga, kekuatan",
        sentenceWithBlank = "力 (________)",
        targetHanzi = "力",
        targetPinyin = "lì",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "力"
    ),

    Exercise(
        id = "u135_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多吃 蔬果 能帮 我们 补充 体力。",
        targetPinyin = "Duōchī shūguǒ néngbāng wǒmen bǔchōng tǐlì.",
        targetTranslation = "Banyak makan sayur buah membantu menambah stamina kita.",
        correctAnswer = "Banyak makan sayur buah membantu menambah stamina kita.",
        audioToSpeak = "多吃蔬果能帮我们补充体力。",
        options = listOf(
            "Banyak makan sayur buah membantu menambah stamina kita.",
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Kami menyelesaikan tugas sekuat tenaga.",
            "Suaranya tegas dan bertenaga."
        )
    ),

    Exercise(
        id = "u135_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "睡饱了 才有 精力 应对 明天 工作。",
        targetPinyin = "Shuìbǎole cáiyǒu jīnglì yìngduì míngtiān gōngzuò.",
        targetTranslation = "Tidur cukup baru punya energi menghadapi kerja besok.",
        correctAnswer = "Tidur cukup baru punya energi menghadapi kerja besok.",
        illustrationRes = 0,
        audioToSpeak = "睡饱了才有精力应对明天工作。",
        options = listOf(
            "Tidur cukup baru punya energi menghadapi kerja besok.",
            "Proyek ini perlu mengerahkan banyak tenaga kerja dan materi.",
            "Asalkan berusaha sekuat tenaga, tidak akan ada penyesalan.",
            "Dia sedang mencari kunci."
        )
    ),

    Exercise(
        id = "u135_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak makan sayur buah membantu menambah stamina kita.",
        targetHanzi = "多吃 蔬果 能帮 我们 补充 体力。",
        targetPinyin = "Duōchī shūguǒ néngbāng wǒmen bǔchōng tǐlì.",
        wordChips = listOf("体力。:tǐlì.", "能帮:néngbāng", "我们:wǒmen", "补充:bǔchōng", "蔬果:shūguǒ", "多吃:Duōchī"),
        correctAnswer = "多吃,蔬果,能帮,我们,补充,体力。",
        illustrationRes = 0,
        audioToSpeak = "多吃蔬果能帮我们补充体力。"
    ),

    Exercise(
        id = "u135_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur cukup baru punya energi menghadapi kerja besok.",
        targetHanzi = "睡饱了 才有 精力 应对 明天 工作。",
        targetPinyin = "Shuìbǎole cáiyǒu jīnglì yìngduì míngtiān gōngzuò.",
        wordChips = listOf("应对:yìngduì", "才有:cáiyǒu", "明天:míngtiān", "工作。:gōngzuò.", "睡饱了:Shuìbǎole", "精力:jīnglì"),
        correctAnswer = "睡饱了,才有,精力,应对,明天,工作。",
        audioToSpeak = "睡饱了才有精力应对明天工作。"
    )
)
