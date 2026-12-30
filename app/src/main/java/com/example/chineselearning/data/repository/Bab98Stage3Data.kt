package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage3Part1Exercises = listOf(
    Exercise(
        id = "u98_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那里太危险了！",
        targetPinyin = "Nàlǐ tài wēixiǎn le!",
        targetTranslation = "Di sana terlalu berbahaya!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太:tài", "危险:wēixiǎn", "了！:le!", "那里:Nàlǐ"),
        correctAnswer = "那里,太,危险,了！",
        audioToSpeak = "那里太危险了！"
    ),
    Exercise(
        id = "u98_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你不去真可惜。",
        targetPinyin = "Nǐ bú qù zhēn kěxī.",
        targetTranslation = "Sungguh disayangkan kamu tidak pergi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "真:zhēn", "你:Nǐ", "不:bú", "可惜。:kěxī."),
        correctAnswer = "你,不,去,真,可惜。",
        audioToSpeak = "你不去真可惜。"
    ),
    Exercise(
        id = "u98_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那里太危险了！",
        targetPinyin = "Nàlǐ tài wēixiǎn le!",
        targetTranslation = "Di sana terlalu berbahaya!",
        sentenceWithBlank = "____ 太 危险 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那里:Nàlǐ", "了！:le!", "太:tài", "危险:wēixiǎn"),
        correctAnswer = "那里,了！",
        audioToSpeak = "那里太危险了！"
    ),
    Exercise(
        id = "u98_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你不去真可惜。",
        targetPinyin = "Nǐ bú qù zhēn kěxī.",
        targetTranslation = "Sungguh disayangkan kamu tidak pergi.",
        sentenceWithBlank = "____ 不 去 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "可惜。:kěxī.", "去:qù", "真:zhēn"),
        correctAnswer = "你,可惜。",
        audioToSpeak = "你不去真可惜。"
    ),
    Exercise(
        id = "u98_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危险",
        targetPinyin = "wēixiǎn",
        targetTranslation = "Bahaya / berbahaya",
        correctAnswer = "Bahaya / berbahaya",
        audioToSpeak = "危险",
        pictureOptions = listOf(
            PictureOption("u98_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u98_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s3_p1_opt1_1", "Bahaya / berbahaya", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u98_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        targetTranslation = "Serius / parah",
        correctAnswer = "Serius / parah",
        audioToSpeak = "严重",
        pictureOptions = listOf(
            PictureOption("u98_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s3_p1_opt2_1", "Serius / parah", "", R.drawable.art_body_height, true),
            PictureOption("u98_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u98_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可惜",
        targetPinyin = "kěxī",
        targetTranslation = "Disayangkan",
        correctAnswer = "Disayangkan",
        audioToSpeak = "可惜",
        pictureOptions = listOf(
            PictureOption("u98_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s3_p1_q3_pc1_opt4", "Disayangkan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u98_s3_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u98_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p1_m3_1", "危险", "wēixiǎn", "Bahaya / berbahaya"),
            MatchPairItem("u98_s3_p1_m3_2", "严重", "yánzhòng", "Serius / parah"),
            MatchPairItem("u98_s3_p1_m3_3", "可惜", "kěxī", "Disayangkan")
        )
    ),

    Exercise(
        id = "u98_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahaya / berbahaya",
        sentenceWithBlank = "危险 (________)",
        targetHanzi = "危险",
        targetPinyin = "wēixiǎn",
        correctAnswer = "weixian",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "危险"
    ),

    Exercise(
        id = "u98_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Serius / parah",
        sentenceWithBlank = "严重 (________)",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        correctAnswer = "yanzhong",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "o", "g", "e", "i", "u", "s", "t"),
        audioToSpeak = "严重"
    ),

    Exercise(
        id = "u98_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那里 太 危险 了！",
        targetPinyin = "Nàlǐ tài wēixiǎn le!",
        targetTranslation = "Di sana terlalu berbahaya!",
        correctAnswer = "Di sana terlalu berbahaya!",
        audioToSpeak = "那里太危险了！",
        options = listOf(
            "Di sana terlalu berbahaya!",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Sungguh disayangkan kamu tidak pergi.",
            "Sakitnya cukup parah, perlu istirahat."
        )
    ),

    Exercise(
        id = "u98_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 不 去 真 可惜。",
        targetPinyin = "Nǐ bú qù zhēn kěxī.",
        targetTranslation = "Sungguh disayangkan kamu tidak pergi.",
        correctAnswer = "Sungguh disayangkan kamu tidak pergi.",
        illustrationRes = 0,
        audioToSpeak = "你不去真可惜。",
        options = listOf(
            "Sungguh disayangkan kamu tidak pergi.",
            "Aku sudah membereskannya.",
            "Acara kali ini sangat sukses.",
            "Kita harus berani menghadapi kesulitan."
        )
    ),

    Exercise(
        id = "u98_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sana terlalu berbahaya!",
        targetHanzi = "那里 太 危险 了！",
        targetPinyin = "Nàlǐ tài wēixiǎn le!",
        wordChips = listOf("太:tài", "危险:wēixiǎn", "了！:le!", "那里:Nàlǐ"),
        correctAnswer = "那里,太,危险,了！",
        illustrationRes = 0,
        audioToSpeak = "那里太危险了！"
    ),

    Exercise(
        id = "u98_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sungguh disayangkan kamu tidak pergi.",
        targetHanzi = "你 不 去 真 可惜。",
        targetPinyin = "Nǐ bú qù zhēn kěxī.",
        wordChips = listOf("去:qù", "真:zhēn", "你:Nǐ", "不:bú", "可惜。:kěxī."),
        correctAnswer = "你,不,去,真,可惜。",
        audioToSpeak = "你不去真可惜。"
    )
)

val bab98Stage3Part2Exercises = listOf(
    Exercise(
        id = "u98_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        targetTranslation = "Serius / parah",
        correctAnswer = "Serius / parah",
        audioToSpeak = "严重",
        pictureOptions = listOf(
            PictureOption("u98_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u98_s3_p2_opt1_1", "Serius / parah", "", R.drawable.art_body_height, true),
            PictureOption("u98_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u98_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u98_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可惜",
        targetPinyin = "kěxī",
        targetTranslation = "Disayangkan",
        correctAnswer = "Disayangkan",
        audioToSpeak = "可惜",
        pictureOptions = listOf(
            PictureOption("u98_s3_p2_opt2_1", "Disayangkan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u98_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u98_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危险",
        targetPinyin = "wēixiǎn",
        targetTranslation = "Bahaya / berbahaya",
        correctAnswer = "Bahaya / berbahaya",
        audioToSpeak = "危险",
        pictureOptions = listOf(
            PictureOption("u98_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u98_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s3_p2_q3_pc1_opt1", "Bahaya / berbahaya", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u98_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p2_m3_1", "危险", "wēixiǎn", "Bahaya / berbahaya"),
            MatchPairItem("u98_s3_p2_m3_2", "严重", "yánzhòng", "Serius / parah"),
            MatchPairItem("u98_s3_p2_m3_3", "可惜", "kěxī", "Disayangkan")
        )
    ),

    Exercise(
        id = "u98_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Serius / parah",
        sentenceWithBlank = "严重 (________)",
        targetHanzi = "严重",
        targetPinyin = "yánzhòng",
        correctAnswer = "yanzhong",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "o", "g", "e", "i", "u", "s", "t"),
        audioToSpeak = "严重"
    ),

    Exercise(
        id = "u98_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disayangkan",
        sentenceWithBlank = "可惜 (________)",
        targetHanzi = "可惜",
        targetPinyin = "kěxī",
        correctAnswer = "kexi",
        keyboardKeys = listOf("k", "e", "x", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "可惜"
    ),

    Exercise(
        id = "u98_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 病 很 严重， 需要 休息。",
        targetPinyin = "Tāde bìng hěn yánzhòng, xūyào xiūxi.",
        targetTranslation = "Sakitnya cukup parah, perlu istirahat.",
        correctAnswer = "Sakitnya cukup parah, perlu istirahat.",
        audioToSpeak = "他的病很严重，需要休息。",
        options = listOf(
            "Sakitnya cukup parah, perlu istirahat.",
            "Di sana terlalu berbahaya!",
            "Sungguh disayangkan kamu tidak pergi.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan."
        )
    ),

    Exercise(
        id = "u98_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨 开车 很 危险， 要 慢点儿。",
        targetPinyin = "Xiàyǔ kāichē hěn wēixiǎn, yào màndiǎnr.",
        targetTranslation = "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
        correctAnswer = "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
        illustrationRes = 0,
        audioToSpeak = "下雨开车很危险，要慢点儿。",
        options = listOf(
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
            "Acara kali ini sangat sukses.",
            "Kita harus berani menghadapi kesulitan.",
            "Tolong jangan membuat bajunya kotor."
        )
    ),

    Exercise(
        id = "u98_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sakitnya cukup parah, perlu istirahat.",
        targetHanzi = "他的 病 很 严重， 需要 休息。",
        targetPinyin = "Tāde bìng hěn yánzhòng, xūyào xiūxi.",
        wordChips = listOf("他的:Tāde", "很:hěn", "休息。:xiūxi.", "需要:xūyào", "病:bìng", "严重，:yánzhòng,"),
        correctAnswer = "他的,病,很,严重，,需要,休息。",
        illustrationRes = 0,
        audioToSpeak = "他的病很严重，需要休息。"
    ),

    Exercise(
        id = "u98_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
        targetHanzi = "下雨 开车 很 危险， 要 慢点儿。",
        targetPinyin = "Xiàyǔ kāichē hěn wēixiǎn, yào màndiǎnr.",
        wordChips = listOf("很:hěn", "慢点儿。:màndiǎnr.", "开车:kāichē", "危险，:wēixiǎn,", "要:yào", "下雨:Xiàyǔ"),
        correctAnswer = "下雨,开车,很,危险，,要,慢点儿。",
        audioToSpeak = "下雨开车很危险，要慢点儿。"
    )
)
