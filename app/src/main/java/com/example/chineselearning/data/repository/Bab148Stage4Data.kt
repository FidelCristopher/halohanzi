package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage4Part1Exercises = listOf(
    Exercise(
        id = "u148_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷喜欢练书法。",
        targetPinyin = "Yéye xǐhuan liàn shūfǎ.",
        targetTranslation = "Kakek suka berlatih kaligrafi.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("书法。:shūfǎ.", "爷爷:Yéye", "喜欢:xǐhuan", "练:liàn"),
        correctAnswer = "爷爷,喜欢,练,书法。",
        audioToSpeak = "爷爷喜欢练书法。"
    ),
    Exercise(
        id = "u148_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请翻到第十页。",
        targetPinyin = "Qǐng fān dào dìshí yè.",
        targetTranslation = "Tolong balik ke halaman sepuluh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("页。:yè.", "到:dào", "第十:dìshí", "翻:fān", "请:Qǐng"),
        correctAnswer = "请,翻,到,第十,页。",
        audioToSpeak = "请翻到第十页。"
    ),
    Exercise(
        id = "u148_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷喜欢练书法。",
        targetPinyin = "Yéye xǐhuan liàn shūfǎ.",
        targetTranslation = "Kakek suka berlatih kaligrafi.",
        sentenceWithBlank = "____ 喜欢 练 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "书法。:shūfǎ.", "喜欢:xǐhuan", "练:liàn"),
        correctAnswer = "爷爷,书法。",
        audioToSpeak = "爷爷喜欢练书法。"
    ),
    Exercise(
        id = "u148_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请翻到第十页。",
        targetPinyin = "Qǐng fān dào dìshí yè.",
        targetTranslation = "Tolong balik ke halaman sepuluh.",
        sentenceWithBlank = "____ 翻 到 第十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "页。:yè.", "到:dào", "第十:dìshí"),
        correctAnswer = "请,页。",
        audioToSpeak = "请翻到第十页。"
    ),
    Exercise(
        id = "u148_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书法",
        targetPinyin = "shūfǎ",
        targetTranslation = "Kaligrafi",
        correctAnswer = "Kaligrafi",
        audioToSpeak = "书法",
        pictureOptions = listOf(
            PictureOption("u148_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u148_s4_p1_opt1_1", "Kaligrafi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u148_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻",
        targetPinyin = "fān",
        targetTranslation = "Membalik / menerjemahkan",
        correctAnswer = "Membalik / menerjemahkan",
        audioToSpeak = "翻",
        pictureOptions = listOf(
            PictureOption("u148_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u148_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s4_p1_opt2_1", "Membalik / menerjemahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u148_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u148_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特有",
        targetPinyin = "tèyǒu",
        targetTranslation = "Khas / unik milik",
        correctAnswer = "Khas / unik milik",
        audioToSpeak = "特有",
        pictureOptions = listOf(
            PictureOption("u148_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s4_p1_q3_pc1_opt1", "Khas / unik milik", "", R.drawable.art_food_noodles, true),
            PictureOption("u148_s4_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u148_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u148_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s4_p1_m3_1", "书法", "shūfǎ", "Kaligrafi"),
            MatchPairItem("u148_s4_p1_m3_2", "翻", "fān", "Membalik / menerjemahkan"),
            MatchPairItem("u148_s4_p1_m3_3", "特有", "tèyǒu", "Khas / unik milik")
        )
    ),

    Exercise(
        id = "u148_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaligrafi",
        sentenceWithBlank = "书法 (________)",
        targetHanzi = "书法",
        targetPinyin = "shūfǎ",
        correctAnswer = "shufa",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "书法"
    ),

    Exercise(
        id = "u148_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membalik / menerjemahkan",
        sentenceWithBlank = "翻 (________)",
        targetHanzi = "翻",
        targetPinyin = "fān",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "翻"
    ),

    Exercise(
        id = "u148_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 喜欢 练 书法。",
        targetPinyin = "Yéye xǐhuan liàn shūfǎ.",
        targetTranslation = "Kakek suka berlatih kaligrafi.",
        correctAnswer = "Kakek suka berlatih kaligrafi.",
        audioToSpeak = "爷爷喜欢练书法。",
        options = listOf(
            "Kakek suka berlatih kaligrafi.",
            "Saya paling suka pelajaran bahasa dan sastra.",
            "Tolong jelaskan cara pemakaian kata ini.",
            "Nilai bahasa dan sastranya selalu sangat bagus."
        )
    ),

    Exercise(
        id = "u148_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 翻 到 第十 页。",
        targetPinyin = "Qǐng fān dào dìshí yè.",
        targetTranslation = "Tolong balik ke halaman sepuluh.",
        correctAnswer = "Tolong balik ke halaman sepuluh.",
        illustrationRes = 0,
        audioToSpeak = "请翻到第十页。",
        options = listOf(
            "Tolong balik ke halaman sepuluh.",
            "Dia sedang berlatih kaligrafi kuas.",
            "Saya membeli seikat bunga.",
            "Di padang rumput ada seekor kuda."
        )
    ),

    Exercise(
        id = "u148_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka berlatih kaligrafi.",
        targetHanzi = "爷爷 喜欢 练 书法。",
        targetPinyin = "Yéye xǐhuan liàn shūfǎ.",
        wordChips = listOf("书法。:shūfǎ.", "爷爷:Yéye", "喜欢:xǐhuan", "练:liàn"),
        correctAnswer = "爷爷,喜欢,练,书法。",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢练书法。"
    ),

    Exercise(
        id = "u148_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong balik ke halaman sepuluh.",
        targetHanzi = "请 翻 到 第十 页。",
        targetPinyin = "Qǐng fān dào dìshí yè.",
        wordChips = listOf("页。:yè.", "到:dào", "第十:dìshí", "翻:fān", "请:Qǐng"),
        correctAnswer = "请,翻,到,第十,页。",
        audioToSpeak = "请翻到第十页。"
    )
)

val bab148Stage4Part2Exercises = listOf(
    Exercise(
        id = "u148_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻",
        targetPinyin = "fān",
        targetTranslation = "Membalik / menerjemahkan",
        correctAnswer = "Membalik / menerjemahkan",
        audioToSpeak = "翻",
        pictureOptions = listOf(
            PictureOption("u148_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s4_p2_opt1_1", "Membalik / menerjemahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u148_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u148_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特有",
        targetPinyin = "tèyǒu",
        targetTranslation = "Khas / unik milik",
        correctAnswer = "Khas / unik milik",
        audioToSpeak = "特有",
        pictureOptions = listOf(
            PictureOption("u148_s4_p2_opt2_1", "Khas / unik milik", "", R.drawable.art_food_noodles, true),
            PictureOption("u148_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u148_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u148_s4_p2_opt2_4", "mie", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u148_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书法",
        targetPinyin = "shūfǎ",
        targetTranslation = "Kaligrafi",
        correctAnswer = "Kaligrafi",
        audioToSpeak = "书法",
        pictureOptions = listOf(
            PictureOption("u148_s4_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u148_s4_p2_q3_pc1_opt2", "Kaligrafi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u148_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s4_p2_m3_1", "书法", "shūfǎ", "Kaligrafi"),
            MatchPairItem("u148_s4_p2_m3_2", "翻", "fān", "Membalik / menerjemahkan"),
            MatchPairItem("u148_s4_p2_m3_3", "特有", "tèyǒu", "Khas / unik milik")
        )
    ),

    Exercise(
        id = "u148_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membalik / menerjemahkan",
        sentenceWithBlank = "翻 (________)",
        targetHanzi = "翻",
        targetPinyin = "fān",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "翻"
    ),

    Exercise(
        id = "u148_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Khas / unik milik",
        sentenceWithBlank = "特有 (________)",
        targetHanzi = "特有",
        targetPinyin = "tèyǒu",
        correctAnswer = "teyou",
        keyboardKeys = listOf("t", "e", "y", "o", "u", "a", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "特有"
    ),

    Exercise(
        id = "u148_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 当地 特有 的 文化。",
        targetPinyin = "Zhè shì dāngdì tèyǒu de wénhuà.",
        targetTranslation = "Ini adalah budaya khas daerah setempat.",
        correctAnswer = "Ini adalah budaya khas daerah setempat.",
        audioToSpeak = "这是当地特有的文化。",
        options = listOf(
            "Ini adalah budaya khas daerah setempat.",
            "Tolong jelaskan cara pemakaian kata ini.",
            "Nilai bahasa dan sastranya selalu sangat bagus.",
            "Kakek suka berlatih kaligrafi."
        )
    ),

    Exercise(
        id = "u148_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 正在 练习 毛笔 书法。",
        targetPinyin = "Tā zhèngzài liànxí máobǐ shūfǎ.",
        targetTranslation = "Dia sedang berlatih kaligrafi kuas.",
        correctAnswer = "Dia sedang berlatih kaligrafi kuas.",
        illustrationRes = 0,
        audioToSpeak = "她正在练习毛笔书法。",
        options = listOf(
            "Dia sedang berlatih kaligrafi kuas.",
            "Saya membeli seikat bunga.",
            "Di padang rumput ada seekor kuda.",
            "Ini adalah pekan olahraga edisi kesepuluh."
        )
    ),

    Exercise(
        id = "u148_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah budaya khas daerah setempat.",
        targetHanzi = "这 是 当地 特有 的 文化。",
        targetPinyin = "Zhè shì dāngdì tèyǒu de wénhuà.",
        wordChips = listOf("是:shì", "文化。:wénhuà.", "特有:tèyǒu", "这:Zhè", "的:de", "当地:dāngdì"),
        correctAnswer = "这,是,当地,特有,的,文化。",
        illustrationRes = 0,
        audioToSpeak = "这是当地特有的文化。"
    ),

    Exercise(
        id = "u148_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang berlatih kaligrafi kuas.",
        targetHanzi = "她 正在 练习 毛笔 书法。",
        targetPinyin = "Tā zhèngzài liànxí máobǐ shūfǎ.",
        wordChips = listOf("她:Tā", "正在:zhèngzài", "书法。:shūfǎ.", "毛笔:máobǐ", "练习:liànxí"),
        correctAnswer = "她,正在,练习,毛笔,书法。",
        audioToSpeak = "她正在练习毛笔书法。"
    )
)
