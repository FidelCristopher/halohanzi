package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage3Part1Exercises = listOf(
    Exercise(
        id = "u97_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写你的性别。",
        targetPinyin = "Qǐng xiě nǐde xìngbié.",
        targetTranslation = "Silakan tulis jenis kelaminmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你的:nǐde", "写:xiě", "性别。:xìngbié.", "请:Qǐng"),
        correctAnswer = "请,写,你的,性别。",
        audioToSpeak = "请写你的性别。"
    ),
    Exercise(
        id = "u97_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里女性很多。",
        targetPinyin = "Zhèlǐ nǚxìng hěnduō.",
        targetTranslation = "Di sini ada banyak wanita.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很多。:hěnduō.", "女性:nǚxìng", "这里:Zhèlǐ"),
        correctAnswer = "这里,女性,很多。",
        audioToSpeak = "这里女性很多。"
    ),
    Exercise(
        id = "u97_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写你的性别。",
        targetPinyin = "Qǐng xiě nǐde xìngbié.",
        targetTranslation = "Silakan tulis jenis kelaminmu.",
        sentenceWithBlank = "____ 写 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "性别。:xìngbié.", "你的:nǐde", "写:xiě"),
        correctAnswer = "请,性别。",
        audioToSpeak = "请写你的性别。"
    ),
    Exercise(
        id = "u97_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里女性很多。",
        targetPinyin = "Zhèlǐ nǚxìng hěnduō.",
        targetTranslation = "Di sini ada banyak wanita.",
        sentenceWithBlank = "____ 女性 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "很多。:hěnduō.", "女性:nǚxìng", "你的:nǐde"),
        correctAnswer = "这里,很多。",
        audioToSpeak = "这里女性很多。"
    ),
    Exercise(
        id = "u97_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性别",
        targetPinyin = "xìngbié",
        targetTranslation = "Jenis kelamin",
        correctAnswer = "Jenis kelamin",
        audioToSpeak = "性别",
        pictureOptions = listOf(
            PictureOption("u97_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s3_p1_opt1_1", "Jenis kelamin", "", R.drawable.art_food_noodles, true),
            PictureOption("u97_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u97_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u97_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        targetTranslation = "Pria / laki-laki",
        correctAnswer = "Pria / laki-laki",
        audioToSpeak = "男性",
        pictureOptions = listOf(
            PictureOption("u97_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u97_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u97_s3_p1_opt2_1", "Pria / laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u97_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女性",
        targetPinyin = "nǚxìng",
        targetTranslation = "Wanita / perempuan",
        correctAnswer = "Wanita / perempuan",
        audioToSpeak = "女性",
        pictureOptions = listOf(
            PictureOption("u97_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u97_s3_p1_q3_pc1_opt1", "Wanita / perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u97_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u97_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u97_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p1_m3_1", "性别", "xìngbié", "Jenis kelamin"),
            MatchPairItem("u97_s3_p1_m3_2", "男性", "nánxìng", "Pria / laki-laki"),
            MatchPairItem("u97_s3_p1_m3_3", "女性", "nǚxìng", "Wanita / perempuan")
        )
    ),

    Exercise(
        id = "u97_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jenis kelamin",
        sentenceWithBlank = "性别 (________)",
        targetHanzi = "性别",
        targetPinyin = "xìngbié",
        correctAnswer = "xingbie",
        keyboardKeys = listOf("x", "i", "n", "g", "b", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "性别"
    ),

    Exercise(
        id = "u97_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pria / laki-laki",
        sentenceWithBlank = "男性 (________)",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        correctAnswer = "nanxing",
        keyboardKeys = listOf("n", "a", "x", "i", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "男性"
    ),

    Exercise(
        id = "u97_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 写 你的 性别。",
        targetPinyin = "Qǐng xiě nǐde xìngbié.",
        targetTranslation = "Silakan tulis jenis kelaminmu.",
        correctAnswer = "Silakan tulis jenis kelaminmu.",
        audioToSpeak = "请写你的性别。",
        options = listOf(
            "Silakan tulis jenis kelaminmu.",
            "Kaum muda seharusnya banyak membantu lansia.",
            "Di sini ada banyak wanita.",
            "Di sini jumlah pria dan wanita sama banyak."
        )
    ),

    Exercise(
        id = "u97_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 女性 很多。",
        targetPinyin = "Zhèlǐ nǚxìng hěnduō.",
        targetTranslation = "Di sini ada banyak wanita.",
        correctAnswer = "Di sini ada banyak wanita.",
        illustrationRes = 0,
        audioToSpeak = "这里女性很多。",
        options = listOf(
            "Di sini ada banyak wanita.",
            "Jumlah orang di kelas kami banyak.",
            "Mereka adalah saudara yang akrab.",
            "Hari ini total ada dua puluh orang yang datang."
        )
    ),

    Exercise(
        id = "u97_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan tulis jenis kelaminmu.",
        targetHanzi = "请 写 你的 性别。",
        targetPinyin = "Qǐng xiě nǐde xìngbié.",
        wordChips = listOf("你的:nǐde", "写:xiě", "性别。:xìngbié.", "请:Qǐng"),
        correctAnswer = "请,写,你的,性别。",
        illustrationRes = 0,
        audioToSpeak = "请写你的性别。"
    ),

    Exercise(
        id = "u97_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada banyak wanita.",
        targetHanzi = "这里 女性 很多。",
        targetPinyin = "Zhèlǐ nǚxìng hěnduō.",
        wordChips = listOf("很多。:hěnduō.", "女性:nǚxìng", "这里:Zhèlǐ"),
        correctAnswer = "这里,女性,很多。",
        audioToSpeak = "这里女性很多。"
    )
)

val bab97Stage3Part2Exercises = listOf(
    Exercise(
        id = "u97_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        targetTranslation = "Pria / laki-laki",
        correctAnswer = "Pria / laki-laki",
        audioToSpeak = "男性",
        pictureOptions = listOf(
            PictureOption("u97_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u97_s3_p2_opt1_1", "Pria / laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u97_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u97_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女性",
        targetPinyin = "nǚxìng",
        targetTranslation = "Wanita / perempuan",
        correctAnswer = "Wanita / perempuan",
        audioToSpeak = "女性",
        pictureOptions = listOf(
            PictureOption("u97_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u97_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u97_s3_p2_opt2_1", "Wanita / perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u97_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u97_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性别",
        targetPinyin = "xìngbié",
        targetTranslation = "Jenis kelamin",
        correctAnswer = "Jenis kelamin",
        audioToSpeak = "性别",
        pictureOptions = listOf(
            PictureOption("u97_s3_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u97_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u97_s3_p2_q3_pc1_opt2", "Jenis kelamin", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u97_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s3_p2_m3_1", "性别", "xìngbié", "Jenis kelamin"),
            MatchPairItem("u97_s3_p2_m3_2", "男性", "nánxìng", "Pria / laki-laki"),
            MatchPairItem("u97_s3_p2_m3_3", "女性", "nǚxìng", "Wanita / perempuan")
        )
    ),

    Exercise(
        id = "u97_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pria / laki-laki",
        sentenceWithBlank = "男性 (________)",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        correctAnswer = "nanxing",
        keyboardKeys = listOf("n", "a", "x", "i", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "男性"
    ),

    Exercise(
        id = "u97_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wanita / perempuan",
        sentenceWithBlank = "女性 (________)",
        targetHanzi = "女性",
        targetPinyin = "nǚxìng",
        correctAnswer = "nuxing",
        keyboardKeys = listOf("n", "u", "x", "i", "g", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "女性"
    ),

    Exercise(
        id = "u97_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 男性 和 女性 一样 多。",
        targetPinyin = "Zhèlǐ nánxìng hé nǚxìng yíyàng duō.",
        targetTranslation = "Di sini jumlah pria dan wanita sama banyak.",
        correctAnswer = "Di sini jumlah pria dan wanita sama banyak.",
        audioToSpeak = "这里男性和女性一样多。",
        options = listOf(
            "Di sini jumlah pria dan wanita sama banyak.",
            "Silakan tulis jenis kelaminmu.",
            "Di sini ada banyak wanita.",
            "Pekerjaan ini tidak memandang jenis kelamin."
        )
    ),

    Exercise(
        id = "u97_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 工作 不 看 性别。",
        targetPinyin = "Zhège gōngzuò bú kàn xìngbié.",
        targetTranslation = "Pekerjaan ini tidak memandang jenis kelamin.",
        correctAnswer = "Pekerjaan ini tidak memandang jenis kelamin.",
        illustrationRes = 0,
        audioToSpeak = "这个工作不看性别。",
        options = listOf(
            "Pekerjaan ini tidak memandang jenis kelamin.",
            "Mereka adalah saudara yang akrab.",
            "Hari ini total ada dua puluh orang yang datang.",
            "Kami dua bersaudara tinggal bersama."
        )
    ),

    Exercise(
        id = "u97_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini jumlah pria dan wanita sama banyak.",
        targetHanzi = "这里 男性 和 女性 一样 多。",
        targetPinyin = "Zhèlǐ nánxìng hé nǚxìng yíyàng duō.",
        wordChips = listOf("男性:nánxìng", "和:hé", "这里:Zhèlǐ", "多。:duō.", "女性:nǚxìng", "一样:yíyàng"),
        correctAnswer = "这里,男性,和,女性,一样,多。",
        illustrationRes = 0,
        audioToSpeak = "这里男性和女性一样多。"
    ),

    Exercise(
        id = "u97_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan ini tidak memandang jenis kelamin.",
        targetHanzi = "这个 工作 不 看 性别。",
        targetPinyin = "Zhège gōngzuò bú kàn xìngbié.",
        wordChips = listOf("性别。:xìngbié.", "工作:gōngzuò", "不:bú", "看:kàn", "这个:Zhège"),
        correctAnswer = "这个,工作,不,看,性别。",
        audioToSpeak = "这个工作不看性别。"
    )
)
