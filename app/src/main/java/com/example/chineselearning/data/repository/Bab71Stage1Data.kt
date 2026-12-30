package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage1Part1Exercises = listOf(
    Exercise(
        id = "u71_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢网上购物。",
        targetPinyin = "Wǒ xǐhuan wǎngshàng gòuwù.",
        targetTranslation = "Saya suka berbelanja online.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "网上:wǎngshàng", "喜欢:xǐhuan", "购物。:gòuwù."),
        correctAnswer = "我,喜欢,网上,购物。",
        audioToSpeak = "我喜欢网上购物。"
    ),
    Exercise(
        id = "u71_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里商品很多。",
        targetPinyin = "Zhèlǐ shāngpǐn hěn duō.",
        targetTranslation = "Produk di sini sangat banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("多。:duō.", "很:hěn", "这里:Zhèlǐ", "商品:shāngpǐn"),
        correctAnswer = "这里,商品,很,多。",
        audioToSpeak = "这里商品很多。"
    ),
    Exercise(
        id = "u71_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢网上购物。",
        targetPinyin = "Wǒ xǐhuan wǎngshàng gòuwù.",
        targetTranslation = "Saya suka berbelanja online.",
        sentenceWithBlank = "____ 喜欢 网上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "购物。:gòuwù.", "网上:wǎngshàng", "喜欢:xǐhuan"),
        correctAnswer = "我,购物。",
        audioToSpeak = "我喜欢网上购物。"
    ),
    Exercise(
        id = "u71_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里商品很多。",
        targetPinyin = "Zhèlǐ shāngpǐn hěn duō.",
        targetTranslation = "Produk di sini sangat banyak.",
        sentenceWithBlank = "____ 商品 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "多。:duō.", "很:hěn", "商品:shāngpǐn"),
        correctAnswer = "这里,多。",
        audioToSpeak = "这里商品很多。"
    ),
    Exercise(
        id = "u71_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购物",
        targetPinyin = "gòuwù",
        targetTranslation = "Berbelanja",
        correctAnswer = "Berbelanja",
        audioToSpeak = "购物",
        pictureOptions = listOf(
            PictureOption("u71_s1_p1_opt1_1", "Berbelanja", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u71_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u71_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u71_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        targetTranslation = "Membeli",
        correctAnswer = "Membeli",
        audioToSpeak = "购买",
        pictureOptions = listOf(
            PictureOption("u71_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s1_p1_opt2_1", "Membeli", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u71_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商品",
        targetPinyin = "shāngpǐn",
        targetTranslation = "Produk / komoditas",
        correctAnswer = "Produk / komoditas",
        audioToSpeak = "商品",
        pictureOptions = listOf(
            PictureOption("u71_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s1_p1_q3_pc1_opt1", "Produk / komoditas", "", R.drawable.art_work_office, true),
            PictureOption("u71_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u71_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u71_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p1_m3_1", "购物", "gòuwù", "Berbelanja"),
            MatchPairItem("u71_s1_p1_m3_2", "购买", "gòumǎi", "Membeli"),
            MatchPairItem("u71_s1_p1_m3_3", "商品", "shāngpǐn", "Produk / komoditas")
        )
    ),

    Exercise(
        id = "u71_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbelanja",
        sentenceWithBlank = "购物 (________)",
        targetHanzi = "购物",
        targetPinyin = "gòuwù",
        correctAnswer = "gouwu",
        keyboardKeys = listOf("g", "o", "u", "w", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "购物"
    ),

    Exercise(
        id = "u71_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membeli",
        sentenceWithBlank = "购买 (________)",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        correctAnswer = "goumai",
        keyboardKeys = listOf("g", "o", "u", "m", "a", "i", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "购买"
    ),

    Exercise(
        id = "u71_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 网上 购物。",
        targetPinyin = "Wǒ xǐhuan wǎngshàng gòuwù.",
        targetTranslation = "Saya suka berbelanja online.",
        correctAnswer = "Saya suka berbelanja online.",
        audioToSpeak = "我喜欢网上购物。",
        options = listOf(
            "Saya suka berbelanja online.",
            "Hari ini mal sedang diskon.",
            "Harga ini sangat masuk akal.",
            "Dia membeli mobil bekas dengan harga murah."
        )
    ),

    Exercise(
        id = "u71_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 商品 很 多。",
        targetPinyin = "Zhèlǐ shāngpǐn hěn duō.",
        targetTranslation = "Produk di sini sangat banyak.",
        correctAnswer = "Produk di sini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "这里商品很多。",
        options = listOf(
            "Produk di sini sangat banyak.",
            "Dia membeli mobil bekas dengan harga murah.",
            "Pakaian di toko ini sedang diskon.",
            "Parkir di sini gratis."
        )
    ),

    Exercise(
        id = "u71_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka berbelanja online.",
        targetHanzi = "我 喜欢 网上 购物。",
        targetPinyin = "Wǒ xǐhuan wǎngshàng gòuwù.",
        wordChips = listOf("我:Wǒ", "网上:wǎngshàng", "喜欢:xǐhuan", "购物。:gòuwù."),
        correctAnswer = "我,喜欢,网上,购物。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢网上购物。"
    ),

    Exercise(
        id = "u71_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Produk di sini sangat banyak.",
        targetHanzi = "这里 商品 很 多。",
        targetPinyin = "Zhèlǐ shāngpǐn hěn duō.",
        wordChips = listOf("多。:duō.", "很:hěn", "这里:Zhèlǐ", "商品:shāngpǐn"),
        correctAnswer = "这里,商品,很,多。",
        audioToSpeak = "这里商品很多。"
    )
)

val bab71Stage1Part2Exercises = listOf(
    Exercise(
        id = "u71_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        targetTranslation = "Membeli",
        correctAnswer = "Membeli",
        audioToSpeak = "购买",
        pictureOptions = listOf(
            PictureOption("u71_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s1_p2_opt1_1", "Membeli", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u71_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u71_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商品",
        targetPinyin = "shāngpǐn",
        targetTranslation = "Produk / komoditas",
        correctAnswer = "Produk / komoditas",
        audioToSpeak = "商品",
        pictureOptions = listOf(
            PictureOption("u71_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u71_s1_p2_opt2_1", "Produk / komoditas", "", R.drawable.art_work_office, true),
            PictureOption("u71_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u71_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "购物",
        targetPinyin = "gòuwù",
        targetTranslation = "Berbelanja",
        correctAnswer = "Berbelanja",
        audioToSpeak = "购物",
        pictureOptions = listOf(
            PictureOption("u71_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s1_p2_q3_pc1_opt1", "Berbelanja", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u71_s1_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u71_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p2_m3_1", "购物", "gòuwù", "Berbelanja"),
            MatchPairItem("u71_s1_p2_m3_2", "购买", "gòumǎi", "Membeli"),
            MatchPairItem("u71_s1_p2_m3_3", "商品", "shāngpǐn", "Produk / komoditas")
        )
    ),

    Exercise(
        id = "u71_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membeli",
        sentenceWithBlank = "购买 (________)",
        targetHanzi = "购买",
        targetPinyin = "gòumǎi",
        correctAnswer = "goumai",
        keyboardKeys = listOf("g", "o", "u", "m", "a", "i", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "购买"
    ),

    Exercise(
        id = "u71_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Produk / komoditas",
        sentenceWithBlank = "商品 (________)",
        targetHanzi = "商品",
        targetPinyin = "shāngpǐn",
        correctAnswer = "shangpin",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "p", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "商品"
    ),

    Exercise(
        id = "u71_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 购买 一台 新 电脑。",
        targetPinyin = "Wǒ xiǎng gòumǎi yītái xīn diànnǎo.",
        targetTranslation = "Saya ingin membeli sebuah komputer baru.",
        correctAnswer = "Saya ingin membeli sebuah komputer baru.",
        audioToSpeak = "我想购买一台新电脑。",
        options = listOf(
            "Saya ingin membeli sebuah komputer baru.",
            "Harga ini sangat masuk akal.",
            "Dia membeli mobil bekas dengan harga murah.",
            "Pakaian di toko ini sedang diskon."
        )
    ),

    Exercise(
        id = "u71_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 商场 购物 的 人 很多。",
        targetPinyin = "Zhōumò shāngchǎng gòuwù de rén hěnduō.",
        targetTranslation = "Saat akhir pekan banyak orang berbelanja di mal.",
        correctAnswer = "Saat akhir pekan banyak orang berbelanja di mal.",
        illustrationRes = 0,
        audioToSpeak = "周末商场购物的人很多。",
        options = listOf(
            "Saat akhir pekan banyak orang berbelanja di mal.",
            "Pakaian di toko ini sedang diskon.",
            "Parkir di sini gratis.",
            "Layanan ini berbayar."
        )
    ),

    Exercise(
        id = "u71_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin membeli sebuah komputer baru.",
        targetHanzi = "我 想 购买 一台 新 电脑。",
        targetPinyin = "Wǒ xiǎng gòumǎi yītái xīn diànnǎo.",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "一台:yītái", "电脑。:diànnǎo.", "新:xīn", "购买:gòumǎi"),
        correctAnswer = "我,想,购买,一台,新,电脑。",
        illustrationRes = 0,
        audioToSpeak = "我想购买一台新电脑。"
    ),

    Exercise(
        id = "u71_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat akhir pekan banyak orang berbelanja di mal.",
        targetHanzi = "周末 商场 购物 的 人 很多。",
        targetPinyin = "Zhōumò shāngchǎng gòuwù de rén hěnduō.",
        wordChips = listOf("很多。:hěnduō.", "的:de", "购物:gòuwù", "人:rén", "商场:shāngchǎng", "周末:Zhōumò"),
        correctAnswer = "周末,商场,购物,的,人,很多。",
        audioToSpeak = "周末商场购物的人很多。"
    )
)
