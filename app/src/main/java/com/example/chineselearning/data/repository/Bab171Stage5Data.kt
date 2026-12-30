package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage5Part1Exercises = listOf(
    Exercise(
        id = "u171_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是手工做的。",
        targetPinyin = "Zhè shì shǒugōng zuòde.",
        targetTranslation = "Ini adalah buatan tangan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("做的。:zuòde.", "手工:shǒugōng", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,手工,做的。",
        audioToSpeak = "这是手工做的。"
    ),
    Exercise(
        id = "u171_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想学新技能。",
        targetPinyin = "Wǒ xiǎng xué xīnjìnéng.",
        targetTranslation = "Saya ingin belajar keahlian baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学:xué", "新技能。:xīnjìnéng.", "想:xiǎng", "我:Wǒ"),
        correctAnswer = "我,想,学,新技能。",
        audioToSpeak = "我想学新技能。"
    ),
    Exercise(
        id = "u171_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是手工做的。",
        targetPinyin = "Zhè shì shǒugōng zuòde.",
        targetTranslation = "Ini adalah buatan tangan.",
        sentenceWithBlank = "____ 是 手工 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "做的。:zuòde.", "手工:shǒugōng", "是:shì"),
        correctAnswer = "这,做的。",
        audioToSpeak = "这是手工做的。"
    ),
    Exercise(
        id = "u171_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想学新技能。",
        targetPinyin = "Wǒ xiǎng xué xīnjìnéng.",
        targetTranslation = "Saya ingin belajar keahlian baru.",
        sentenceWithBlank = "____ 想 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "新技能。:xīnjìnéng.", "学:xué", "想:xiǎng"),
        correctAnswer = "我,新技能。",
        audioToSpeak = "我想学新技能。"
    ),
    Exercise(
        id = "u171_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技能",
        targetPinyin = "jìnéng",
        targetTranslation = "Keahlian / keterampilan",
        correctAnswer = "Keahlian / keterampilan",
        audioToSpeak = "技能",
        pictureOptions = listOf(
            PictureOption("u171_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s5_p1_opt1_1", "Keahlian / keterampilan", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u171_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        targetTranslation = "Kerajinan",
        correctAnswer = "Kerajinan",
        audioToSpeak = "工艺",
        pictureOptions = listOf(
            PictureOption("u171_s5_p1_opt2_1", "Kerajinan", "", R.drawable.art_person_single, true),
            PictureOption("u171_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手工",
        targetPinyin = "shǒugōng",
        targetTranslation = "Buatan tangan / manual",
        correctAnswer = "Buatan tangan / manual",
        audioToSpeak = "手工",
        pictureOptions = listOf(
            PictureOption("u171_s5_p1_q3_pc1_opt1", "Buatan tangan / manual", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u171_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u171_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s5_p1_m3_1", "技能", "jìnéng", "Keahlian / keterampilan"),
            MatchPairItem("u171_s5_p1_m3_2", "工艺", "gōngyì", "Kerajinan"),
            MatchPairItem("u171_s5_p1_m3_3", "手工", "shǒugōng", "Buatan tangan / manual")
        )
    ),

    Exercise(
        id = "u171_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keahlian / keterampilan",
        sentenceWithBlank = "技能 (________)",
        targetHanzi = "技能",
        targetPinyin = "jìnéng",
        correctAnswer = "jineng",
        keyboardKeys = listOf("j", "i", "n", "e", "g", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "技能"
    ),

    Exercise(
        id = "u171_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerajinan",
        sentenceWithBlank = "工艺 (________)",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        correctAnswer = "gongyi",
        keyboardKeys = listOf("g", "o", "n", "y", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "工艺"
    ),

    Exercise(
        id = "u171_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 手工 做的。",
        targetPinyin = "Zhè shì shǒugōng zuòde.",
        targetTranslation = "Ini adalah buatan tangan.",
        correctAnswer = "Ini adalah buatan tangan.",
        audioToSpeak = "这是手工做的。",
        options = listOf(
            "Ini adalah buatan tangan.",
            "Kamu bisa mengunduh berkas dari internet.",
            "Saya memakai ponsel pintar.",
            "Ini adalah produk teknologi tinggi."
        )
    ),

    Exercise(
        id = "u171_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 想 学 新技能。",
        targetPinyin = "Wǒ xiǎng xué xīnjìnéng.",
        targetTranslation = "Saya ingin belajar keahlian baru.",
        correctAnswer = "Saya ingin belajar keahlian baru.",
        illustrationRes = 0,
        audioToSpeak = "我想学新技能。",
        options = listOf(
            "Saya ingin belajar keahlian baru.",
            "Pengerjaan gelas ini sangat bagus.",
            "Adik perempuan sangat suka membuat hadiah buatan tangan.",
            "Roti ini sangat lembut."
        )
    ),

    Exercise(
        id = "u171_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah buatan tangan.",
        targetHanzi = "这 是 手工 做的。",
        targetPinyin = "Zhè shì shǒugōng zuòde.",
        wordChips = listOf("做的。:zuòde.", "手工:shǒugōng", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,手工,做的。",
        illustrationRes = 0,
        audioToSpeak = "这是手工做的。"
    ),

    Exercise(
        id = "u171_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin belajar keahlian baru.",
        targetHanzi = "我 想 学 新技能。",
        targetPinyin = "Wǒ xiǎng xué xīnjìnéng.",
        wordChips = listOf("学:xué", "新技能。:xīnjìnéng.", "想:xiǎng", "我:Wǒ"),
        correctAnswer = "我,想,学,新技能。",
        audioToSpeak = "我想学新技能。"
    )
)

val bab171Stage5Part2Exercises = listOf(
    Exercise(
        id = "u171_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        targetTranslation = "Kerajinan",
        correctAnswer = "Kerajinan",
        audioToSpeak = "工艺",
        pictureOptions = listOf(
            PictureOption("u171_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u171_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s5_p2_opt1_1", "Kerajinan", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u171_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手工",
        targetPinyin = "shǒugōng",
        targetTranslation = "Buatan tangan / manual",
        correctAnswer = "Buatan tangan / manual",
        audioToSpeak = "手工",
        pictureOptions = listOf(
            PictureOption("u171_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s5_p2_opt2_1", "Buatan tangan / manual", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u171_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u171_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技能",
        targetPinyin = "jìnéng",
        targetTranslation = "Keahlian / keterampilan",
        correctAnswer = "Keahlian / keterampilan",
        audioToSpeak = "技能",
        pictureOptions = listOf(
            PictureOption("u171_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s5_p2_q3_pc1_opt3", "Keahlian / keterampilan", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u171_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s5_p2_m3_1", "技能", "jìnéng", "Keahlian / keterampilan"),
            MatchPairItem("u171_s5_p2_m3_2", "工艺", "gōngyì", "Kerajinan"),
            MatchPairItem("u171_s5_p2_m3_3", "手工", "shǒugōng", "Buatan tangan / manual")
        )
    ),

    Exercise(
        id = "u171_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerajinan",
        sentenceWithBlank = "工艺 (________)",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        correctAnswer = "gongyi",
        keyboardKeys = listOf("g", "o", "n", "y", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "工艺"
    ),

    Exercise(
        id = "u171_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buatan tangan / manual",
        sentenceWithBlank = "手工 (________)",
        targetHanzi = "手工",
        targetPinyin = "shǒugōng",
        correctAnswer = "shougong",
        keyboardKeys = listOf("s", "h", "o", "u", "g", "n", "a", "e", "i", "t", "l", "m"),
        audioToSpeak = "手工"
    ),

    Exercise(
        id = "u171_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 杯子 的 工艺 非常 好。",
        targetPinyin = "Zhège bēizi de gōngyì fēicháng hǎo.",
        targetTranslation = "Pengerjaan gelas ini sangat bagus.",
        correctAnswer = "Pengerjaan gelas ini sangat bagus.",
        audioToSpeak = "这个杯子的工艺非常好。",
        options = listOf(
            "Pengerjaan gelas ini sangat bagus.",
            "Saya memakai ponsel pintar.",
            "Ini adalah produk teknologi tinggi.",
            "Sekarang banyak benda yang sangat cerdas."
        )
    ),

    Exercise(
        id = "u171_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 很 喜欢 做 手工 礼物。",
        targetPinyin = "Mèimei hěn xǐhuan zuò shǒugōng lǐwù.",
        targetTranslation = "Adik perempuan sangat suka membuat hadiah buatan tangan.",
        correctAnswer = "Adik perempuan sangat suka membuat hadiah buatan tangan.",
        illustrationRes = 0,
        audioToSpeak = "妹妹很喜欢做手工礼物。",
        options = listOf(
            "Adik perempuan sangat suka membuat hadiah buatan tangan.",
            "Pengerjaan gelas ini sangat bagus.",
            "Roti ini sangat lembut.",
            "Saya sudah membeli amplop."
        )
    ),

    Exercise(
        id = "u171_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengerjaan gelas ini sangat bagus.",
        targetHanzi = "这个 杯子 的 工艺 非常 好。",
        targetPinyin = "Zhège bēizi de gōngyì fēicháng hǎo.",
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "杯子:bēizi", "的:de", "非常:fēicháng", "工艺:gōngyì"),
        correctAnswer = "这个,杯子,的,工艺,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "这个杯子的工艺非常好。"
    ),

    Exercise(
        id = "u171_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan sangat suka membuat hadiah buatan tangan.",
        targetHanzi = "妹妹 很 喜欢 做 手工 礼物。",
        targetPinyin = "Mèimei hěn xǐhuan zuò shǒugōng lǐwù.",
        wordChips = listOf("手工:shǒugōng", "妹妹:Mèimei", "礼物。:lǐwù.", "很:hěn", "做:zuò", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,很,喜欢,做,手工,礼物。",
        audioToSpeak = "妹妹很喜欢做手工礼物。"
    )
)
