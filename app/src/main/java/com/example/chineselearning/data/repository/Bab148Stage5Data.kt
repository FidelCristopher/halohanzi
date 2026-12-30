package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage5Part1Exercises = listOf(
    Exercise(
        id = "u148_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一束花。",
        targetPinyin = "Wǒ mǎile yí shù huā.",
        targetTranslation = "Saya membeli seikat bunga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("买了:mǎile", "花。:huā.", "一:yí", "我:Wǒ", "束:shù"),
        correctAnswer = "我,买了,一,束,花。",
        audioToSpeak = "我买了一束花。"
    ),
    Exercise(
        id = "u148_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "草原上有一匹马。",
        targetPinyin = "Cǎoyuánshàng yǒu yì pǐ mǎ.",
        targetTranslation = "Di padang rumput ada seekor kuda.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("匹:pǐ", "马。:mǎ.", "一:yì", "草原上:Cǎoyuánshàng", "有:yǒu"),
        correctAnswer = "草原上,有,一,匹,马。",
        audioToSpeak = "草原上有一匹马。"
    ),
    Exercise(
        id = "u148_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一束花。",
        targetPinyin = "Wǒ mǎile yí shù huā.",
        targetTranslation = "Saya membeli seikat bunga.",
        sentenceWithBlank = "____ 买了 一 束 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "花。:huā.", "买了:mǎile", "一:yí"),
        correctAnswer = "我,花。",
        audioToSpeak = "我买了一束花。"
    ),
    Exercise(
        id = "u148_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "草原上有一匹马。",
        targetPinyin = "Cǎoyuánshàng yǒu yì pǐ mǎ.",
        targetTranslation = "Di padang rumput ada seekor kuda.",
        sentenceWithBlank = "____ 有 一 匹 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("草原上:Cǎoyuánshàng", "马。:mǎ.", "匹:pǐ", "一:yì"),
        correctAnswer = "草原上,马。",
        audioToSpeak = "草原上有一匹马。"
    ),
    Exercise(
        id = "u148_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "届",
        targetPinyin = "jiè",
        targetTranslation = "Satuan angkatan / edisi",
        correctAnswer = "Satuan angkatan / edisi",
        audioToSpeak = "届",
        pictureOptions = listOf(
            PictureOption("u148_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u148_s5_p1_opt1_1", "Satuan angkatan / edisi", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u148_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "束",
        targetPinyin = "shù",
        targetTranslation = "Satuan ikat / berkas",
        correctAnswer = "Satuan ikat / berkas",
        audioToSpeak = "束",
        pictureOptions = listOf(
            PictureOption("u148_s5_p1_opt2_1", "Satuan ikat / berkas", "", R.drawable.art_fam_home, true),
            PictureOption("u148_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u148_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u148_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匹",
        targetPinyin = "pǐ",
        targetTranslation = "Satuan kuda / kain",
        correctAnswer = "Satuan kuda / kain",
        audioToSpeak = "匹",
        pictureOptions = listOf(
            PictureOption("u148_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u148_s5_p1_q3_pc1_opt4", "Satuan kuda / kain", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u148_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u148_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u148_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s5_p1_m3_1", "届", "jiè", "Satuan angkatan / edisi"),
            MatchPairItem("u148_s5_p1_m3_2", "束", "shù", "Satuan ikat / berkas"),
            MatchPairItem("u148_s5_p1_m3_3", "匹", "pǐ", "Satuan kuda / kain")
        )
    ),

    Exercise(
        id = "u148_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan angkatan / edisi",
        sentenceWithBlank = "届 (________)",
        targetHanzi = "届",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "届"
    ),

    Exercise(
        id = "u148_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan ikat / berkas",
        sentenceWithBlank = "束 (________)",
        targetHanzi = "束",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "束"
    ),

    Exercise(
        id = "u148_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 一 束 花。",
        targetPinyin = "Wǒ mǎile yí shù huā.",
        targetTranslation = "Saya membeli seikat bunga.",
        correctAnswer = "Saya membeli seikat bunga.",
        audioToSpeak = "我买了一束花。",
        options = listOf(
            "Saya membeli seikat bunga.",
            "Nilai bahasa dan sastranya selalu sangat bagus.",
            "Kakek suka berlatih kaligrafi.",
            "Tolong balik ke halaman sepuluh."
        )
    ),

    Exercise(
        id = "u148_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "草原上 有 一 匹 马。",
        targetPinyin = "Cǎoyuánshàng yǒu yì pǐ mǎ.",
        targetTranslation = "Di padang rumput ada seekor kuda.",
        correctAnswer = "Di padang rumput ada seekor kuda.",
        illustrationRes = 0,
        audioToSpeak = "草原上有一匹马。",
        options = listOf(
            "Di padang rumput ada seekor kuda.",
            "Ini adalah pekan olahraga edisi kesepuluh.",
            "Dia memberi ibu seikat bunga segar.",
            "Truk ini memuat dua ton."
        )
    ),

    Exercise(
        id = "u148_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli seikat bunga.",
        targetHanzi = "我 买了 一 束 花。",
        targetPinyin = "Wǒ mǎile yí shù huā.",
        wordChips = listOf("买了:mǎile", "花。:huā.", "一:yí", "我:Wǒ", "束:shù"),
        correctAnswer = "我,买了,一,束,花。",
        illustrationRes = 0,
        audioToSpeak = "我买了一束花。"
    ),

    Exercise(
        id = "u148_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di padang rumput ada seekor kuda.",
        targetHanzi = "草原上 有 一 匹 马。",
        targetPinyin = "Cǎoyuánshàng yǒu yì pǐ mǎ.",
        wordChips = listOf("匹:pǐ", "马。:mǎ.", "一:yì", "草原上:Cǎoyuánshàng", "有:yǒu"),
        correctAnswer = "草原上,有,一,匹,马。",
        audioToSpeak = "草原上有一匹马。"
    )
)

val bab148Stage5Part2Exercises = listOf(
    Exercise(
        id = "u148_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "束",
        targetPinyin = "shù",
        targetTranslation = "Satuan ikat / berkas",
        correctAnswer = "Satuan ikat / berkas",
        audioToSpeak = "束",
        pictureOptions = listOf(
            PictureOption("u148_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u148_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u148_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u148_s5_p2_opt1_1", "Satuan ikat / berkas", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u148_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匹",
        targetPinyin = "pǐ",
        targetTranslation = "Satuan kuda / kain",
        correctAnswer = "Satuan kuda / kain",
        audioToSpeak = "匹",
        pictureOptions = listOf(
            PictureOption("u148_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u148_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u148_s5_p2_opt2_1", "Satuan kuda / kain", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u148_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u148_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "届",
        targetPinyin = "jiè",
        targetTranslation = "Satuan angkatan / edisi",
        correctAnswer = "Satuan angkatan / edisi",
        audioToSpeak = "届",
        pictureOptions = listOf(
            PictureOption("u148_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u148_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s5_p2_q3_pc1_opt1", "Satuan angkatan / edisi", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u148_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s5_p2_m3_1", "届", "jiè", "Satuan angkatan / edisi"),
            MatchPairItem("u148_s5_p2_m3_2", "束", "shù", "Satuan ikat / berkas"),
            MatchPairItem("u148_s5_p2_m3_3", "匹", "pǐ", "Satuan kuda / kain")
        )
    ),

    Exercise(
        id = "u148_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan ikat / berkas",
        sentenceWithBlank = "束 (________)",
        targetHanzi = "束",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "束"
    ),

    Exercise(
        id = "u148_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan kuda / kain",
        sentenceWithBlank = "匹 (________)",
        targetHanzi = "匹",
        targetPinyin = "pǐ",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "匹"
    ),

    Exercise(
        id = "u148_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 第十 届 运动会。",
        targetPinyin = "Zhè shì dìshí jiè yùndònghuì.",
        targetTranslation = "Ini adalah pekan olahraga edisi kesepuluh.",
        correctAnswer = "Ini adalah pekan olahraga edisi kesepuluh.",
        audioToSpeak = "这是第十届运动会。",
        options = listOf(
            "Ini adalah pekan olahraga edisi kesepuluh.",
            "Kakek suka berlatih kaligrafi.",
            "Tolong balik ke halaman sepuluh.",
            "Ini adalah budaya khas daerah setempat."
        )
    ),

    Exercise(
        id = "u148_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 送给 妈妈 一 束 鲜花。",
        targetPinyin = "Tā sònggěi māma yí shù xiānhuā.",
        targetTranslation = "Dia memberi ibu seikat bunga segar.",
        correctAnswer = "Dia memberi ibu seikat bunga segar.",
        illustrationRes = 0,
        audioToSpeak = "他送给妈妈一束鲜花。",
        options = listOf(
            "Dia memberi ibu seikat bunga segar.",
            "Ini adalah pekan olahraga edisi kesepuluh.",
            "Truk ini memuat dua ton.",
            "Berembus sejenak angin sejuk."
        )
    ),

    Exercise(
        id = "u148_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah pekan olahraga edisi kesepuluh.",
        targetHanzi = "这 是 第十 届 运动会。",
        targetPinyin = "Zhè shì dìshí jiè yùndònghuì.",
        wordChips = listOf("届:jiè", "这:Zhè", "第十:dìshí", "运动会。:yùndònghuì.", "是:shì"),
        correctAnswer = "这,是,第十,届,运动会。",
        illustrationRes = 0,
        audioToSpeak = "这是第十届运动会。"
    ),

    Exercise(
        id = "u148_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memberi ibu seikat bunga segar.",
        targetHanzi = "他 送给 妈妈 一 束 鲜花。",
        targetPinyin = "Tā sònggěi māma yí shù xiānhuā.",
        wordChips = listOf("妈妈:māma", "送给:sònggěi", "束:shù", "一:yí", "他:Tā", "鲜花。:xiānhuā."),
        correctAnswer = "他,送给,妈妈,一,束,鲜花。",
        audioToSpeak = "他送给妈妈一束鲜花。"
    )
)
