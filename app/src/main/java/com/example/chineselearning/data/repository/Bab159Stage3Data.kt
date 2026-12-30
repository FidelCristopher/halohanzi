package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage3Part1Exercises = listOf(
    Exercise(
        id = "u159_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们在造桥。",
        targetPinyin = "Tāmen zài zào qiáo.",
        targetTranslation = "Mereka sedang membangun jembatan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "造:zào", "他们:Tāmen", "桥。:qiáo."),
        correctAnswer = "他们,在,造,桥。",
        audioToSpeak = "他们在造桥。"
    ),
    Exercise(
        id = "u159_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我会制作蛋糕。",
        targetPinyin = "Wǒ huì zhìzuò dàngāo.",
        targetTranslation = "Saya bisa membuat kue.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蛋糕。:dàngāo.", "制作:zhìzuò", "会:huì", "我:Wǒ"),
        correctAnswer = "我,会,制作,蛋糕。",
        audioToSpeak = "我会制作蛋糕。"
    ),
    Exercise(
        id = "u159_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们在造桥。",
        targetPinyin = "Tāmen zài zào qiáo.",
        targetTranslation = "Mereka sedang membangun jembatan.",
        sentenceWithBlank = "____ 在 造 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "桥。:qiáo.", "在:zài", "造:zào"),
        correctAnswer = "他们,桥。",
        audioToSpeak = "他们在造桥。"
    ),
    Exercise(
        id = "u159_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我会制作蛋糕。",
        targetPinyin = "Wǒ huì zhìzuò dàngāo.",
        targetTranslation = "Saya bisa membuat kue.",
        sentenceWithBlank = "____ 会 制作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "蛋糕。:dàngāo.", "制作:zhìzuò", "会:huì"),
        correctAnswer = "我,蛋糕。",
        audioToSpeak = "我会制作蛋糕。"
    ),
    Exercise(
        id = "u159_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造",
        targetPinyin = "zào",
        targetTranslation = "Membuat / membangun",
        correctAnswer = "Membuat / membangun",
        audioToSpeak = "造",
        pictureOptions = listOf(
            PictureOption("u159_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s3_p1_opt1_1", "Membuat / membangun", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u159_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u159_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u159_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        targetTranslation = "Memproduksi / manufaktur",
        correctAnswer = "Memproduksi / manufaktur",
        audioToSpeak = "制造",
        pictureOptions = listOf(
            PictureOption("u159_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u159_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s3_p1_opt2_1", "Memproduksi / manufaktur", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u159_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制作",
        targetPinyin = "zhìzuò",
        targetTranslation = "Membuat / memproduksi",
        correctAnswer = "Membuat / memproduksi",
        audioToSpeak = "制作",
        pictureOptions = listOf(
            PictureOption("u159_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u159_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s3_p1_q3_pc1_opt1", "Membuat / memproduksi", "", R.drawable.art_log_question, true),
            PictureOption("u159_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u159_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s3_p1_m3_1", "造", "zào", "Membuat / membangun"),
            MatchPairItem("u159_s3_p1_m3_2", "制造", "zhìzào", "Memproduksi / manufaktur"),
            MatchPairItem("u159_s3_p1_m3_3", "制作", "zhìzuò", "Membuat / memproduksi")
        )
    ),

    Exercise(
        id = "u159_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat / membangun",
        sentenceWithBlank = "造 (________)",
        targetHanzi = "造",
        targetPinyin = "zào",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "造"
    ),

    Exercise(
        id = "u159_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memproduksi / manufaktur",
        sentenceWithBlank = "制造 (________)",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        correctAnswer = "zhizao",
        keyboardKeys = listOf("z", "h", "i", "a", "o", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "制造"
    ),

    Exercise(
        id = "u159_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 在 造 桥。",
        targetPinyin = "Tāmen zài zào qiáo.",
        targetTranslation = "Mereka sedang membangun jembatan.",
        correctAnswer = "Mereka sedang membangun jembatan.",
        audioToSpeak = "他们在造桥。",
        options = listOf(
            "Mereka sedang membangun jembatan.",
            "Pabrik ini memproduksi ponsel.",
            "Saya bisa membuat kue.",
            "Komputer ini buatan Tiongkok."
        )
    ),

    Exercise(
        id = "u159_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 会 制作 蛋糕。",
        targetPinyin = "Wǒ huì zhìzuò dàngāo.",
        targetTranslation = "Saya bisa membuat kue.",
        correctAnswer = "Saya bisa membuat kue.",
        illustrationRes = 0,
        audioToSpeak = "我会制作蛋糕。",
        options = listOf(
            "Saya bisa membuat kue.",
            "Produk ini sangat bagus.",
            "Kami menyediakan layanan bermutu tinggi.",
            "Kualitas produk toko ini sangat bagus."
        )
    ),

    Exercise(
        id = "u159_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka sedang membangun jembatan.",
        targetHanzi = "他们 在 造 桥。",
        targetPinyin = "Tāmen zài zào qiáo.",
        wordChips = listOf("在:zài", "造:zào", "他们:Tāmen", "桥。:qiáo."),
        correctAnswer = "他们,在,造,桥。",
        illustrationRes = 0,
        audioToSpeak = "他们在造桥。"
    ),

    Exercise(
        id = "u159_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya bisa membuat kue.",
        targetHanzi = "我 会 制作 蛋糕。",
        targetPinyin = "Wǒ huì zhìzuò dàngāo.",
        wordChips = listOf("蛋糕。:dàngāo.", "制作:zhìzuò", "会:huì", "我:Wǒ"),
        correctAnswer = "我,会,制作,蛋糕。",
        audioToSpeak = "我会制作蛋糕。"
    )
)

val bab159Stage3Part2Exercises = listOf(
    Exercise(
        id = "u159_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        targetTranslation = "Memproduksi / manufaktur",
        correctAnswer = "Memproduksi / manufaktur",
        audioToSpeak = "制造",
        pictureOptions = listOf(
            PictureOption("u159_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u159_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u159_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s3_p2_opt1_1", "Memproduksi / manufaktur", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u159_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制作",
        targetPinyin = "zhìzuò",
        targetTranslation = "Membuat / memproduksi",
        correctAnswer = "Membuat / memproduksi",
        audioToSpeak = "制作",
        pictureOptions = listOf(
            PictureOption("u159_s3_p2_opt2_1", "Membuat / memproduksi", "", R.drawable.art_log_question, true),
            PictureOption("u159_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u159_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造",
        targetPinyin = "zào",
        targetTranslation = "Membuat / membangun",
        correctAnswer = "Membuat / membangun",
        audioToSpeak = "造",
        pictureOptions = listOf(
            PictureOption("u159_s3_p2_q3_pc1_opt1", "Membuat / membangun", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u159_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u159_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u159_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s3_p2_m3_1", "造", "zào", "Membuat / membangun"),
            MatchPairItem("u159_s3_p2_m3_2", "制造", "zhìzào", "Memproduksi / manufaktur"),
            MatchPairItem("u159_s3_p2_m3_3", "制作", "zhìzuò", "Membuat / memproduksi")
        )
    ),

    Exercise(
        id = "u159_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memproduksi / manufaktur",
        sentenceWithBlank = "制造 (________)",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        correctAnswer = "zhizao",
        keyboardKeys = listOf("z", "h", "i", "a", "o", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "制造"
    ),

    Exercise(
        id = "u159_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat / memproduksi",
        sentenceWithBlank = "制作 (________)",
        targetHanzi = "制作",
        targetPinyin = "zhìzuò",
        correctAnswer = "zhizuo",
        keyboardKeys = listOf("z", "h", "i", "u", "o", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "制作"
    ),

    Exercise(
        id = "u159_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 电脑 是 中国 制造。",
        targetPinyin = "Zhè tái diànnǎo shì Zhōngguó zhìzào.",
        targetTranslation = "Komputer ini buatan Tiongkok.",
        correctAnswer = "Komputer ini buatan Tiongkok.",
        audioToSpeak = "这台电脑是中国制造。",
        options = listOf(
            "Komputer ini buatan Tiongkok.",
            "Mereka sedang membangun jembatan.",
            "Saya bisa membuat kue.",
            "Kakak perempuan membuat sendiri sebuah kartu."
        )
    ),

    Exercise(
        id = "u159_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 自己 制作 了 一张 卡片。",
        targetPinyin = "Jiějie zìjǐ zhìzuò le yìzhāng kǎpiàn.",
        targetTranslation = "Kakak perempuan membuat sendiri sebuah kartu.",
        correctAnswer = "Kakak perempuan membuat sendiri sebuah kartu.",
        illustrationRes = 0,
        audioToSpeak = "姐姐自己制作了一张卡片。",
        options = listOf(
            "Kakak perempuan membuat sendiri sebuah kartu.",
            "Kami menyediakan layanan bermutu tinggi.",
            "Kualitas produk toko ini sangat bagus.",
            "Semua orang suka membeli produk bermutu tinggi."
        )
    ),

    Exercise(
        id = "u159_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer ini buatan Tiongkok.",
        targetHanzi = "这 台 电脑 是 中国 制造。",
        targetPinyin = "Zhè tái diànnǎo shì Zhōngguó zhìzào.",
        wordChips = listOf("是:shì", "台:tái", "这:Zhè", "制造。:zhìzào.", "中国:Zhōngguó", "电脑:diànnǎo"),
        correctAnswer = "这,台,电脑,是,中国,制造。",
        illustrationRes = 0,
        audioToSpeak = "这台电脑是中国制造。"
    ),

    Exercise(
        id = "u159_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan membuat sendiri sebuah kartu.",
        targetHanzi = "姐姐 自己 制作 了 一张 卡片。",
        targetPinyin = "Jiějie zìjǐ zhìzuò le yìzhāng kǎpiàn.",
        wordChips = listOf("一张:yìzhāng", "了:le", "制作:zhìzuò", "姐姐:Jiějie", "自己:zìjǐ", "卡片。:kǎpiàn."),
        correctAnswer = "姐姐,自己,制作,了,一张,卡片。",
        audioToSpeak = "姐姐自己制作了一张卡片。"
    )
)
