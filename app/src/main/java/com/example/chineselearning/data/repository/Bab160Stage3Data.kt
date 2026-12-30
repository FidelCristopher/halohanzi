package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage3Part1Exercises = listOf(
    Exercise(
        id = "u160_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "超市今天在促销。",
        targetPinyin = "Chāoshì jīntiān zài cùxiāo.",
        targetTranslation = "Supermarket hari ini sedang promo.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "超市:Chāoshì", "在:zài", "促销。:cùxiāo."),
        correctAnswer = "超市,今天,在,促销。",
        audioToSpeak = "超市今天在促销。"
    ),
    Exercise(
        id = "u160_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我推荐这本书。",
        targetPinyin = "Wǒ tuījiàn zhè běn shū.",
        targetTranslation = "Saya merekomendasikan buku ini.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("本:běn", "书。:shū.", "这:zhè", "推荐:tuījiàn", "我:Wǒ"),
        correctAnswer = "我,推荐,这,本,书。",
        audioToSpeak = "我推荐这本书。"
    ),
    Exercise(
        id = "u160_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "超市今天在促销。",
        targetPinyin = "Chāoshì jīntiān zài cùxiāo.",
        targetTranslation = "Supermarket hari ini sedang promo.",
        sentenceWithBlank = "____ 今天 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("超市:Chāoshì", "促销。:cùxiāo.", "今天:jīntiān", "在:zài"),
        correctAnswer = "超市,促销。",
        audioToSpeak = "超市今天在促销。"
    ),
    Exercise(
        id = "u160_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我推荐这本书。",
        targetPinyin = "Wǒ tuījiàn zhè běn shū.",
        targetTranslation = "Saya merekomendasikan buku ini.",
        sentenceWithBlank = "____ 推荐 这 本 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "书。:shū.", "本:běn", "这:zhè"),
        correctAnswer = "我,书。",
        audioToSpeak = "我推荐这本书。"
    ),
    Exercise(
        id = "u160_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促销",
        targetPinyin = "cùxiāo",
        targetTranslation = "Promosi penjualan",
        correctAnswer = "Promosi penjualan",
        audioToSpeak = "促销",
        pictureOptions = listOf(
            PictureOption("u160_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s3_p1_opt1_1", "Promosi penjualan", "", R.drawable.art_cal_today, true),
            PictureOption("u160_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u160_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        targetTranslation = "Memopulerkan / promosi",
        correctAnswer = "Memopulerkan / promosi",
        audioToSpeak = "推广",
        pictureOptions = listOf(
            PictureOption("u160_s3_p1_opt2_1", "Memopulerkan / promosi", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u160_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u160_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推荐",
        targetPinyin = "tuījiàn",
        targetTranslation = "Merekomendasikan",
        correctAnswer = "Merekomendasikan",
        audioToSpeak = "推荐",
        pictureOptions = listOf(
            PictureOption("u160_s3_p1_q3_pc1_opt2", "Merekomendasikan", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u160_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u160_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s3_p1_m3_1", "促销", "cùxiāo", "Promosi penjualan"),
            MatchPairItem("u160_s3_p1_m3_2", "推广", "tuīguǎng", "Memopulerkan / promosi"),
            MatchPairItem("u160_s3_p1_m3_3", "推荐", "tuījiàn", "Merekomendasikan")
        )
    ),

    Exercise(
        id = "u160_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Promosi penjualan",
        sentenceWithBlank = "促销 (________)",
        targetHanzi = "促销",
        targetPinyin = "cùxiāo",
        correctAnswer = "cuxiao",
        keyboardKeys = listOf("c", "u", "x", "i", "a", "o", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "促销"
    ),

    Exercise(
        id = "u160_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memopulerkan / promosi",
        sentenceWithBlank = "推广 (________)",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        correctAnswer = "tuiguang",
        keyboardKeys = listOf("t", "u", "i", "g", "a", "n", "e", "o", "h", "s", "l", "m"),
        audioToSpeak = "推广"
    ),

    Exercise(
        id = "u160_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 今天 在 促销。",
        targetPinyin = "Chāoshì jīntiān zài cùxiāo.",
        targetTranslation = "Supermarket hari ini sedang promo.",
        correctAnswer = "Supermarket hari ini sedang promo.",
        audioToSpeak = "超市今天在促销。",
        options = listOf(
            "Supermarket hari ini sedang promo.",
            "Volume penjualan buku ini sangat bagus.",
            "Saya merekomendasikan buku ini.",
            "Tolong rekomendasikan tempat yang bagus untuk saya."
        )
    ),

    Exercise(
        id = "u160_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 推荐 这 本 书。",
        targetPinyin = "Wǒ tuījiàn zhè běn shū.",
        targetTranslation = "Saya merekomendasikan buku ini.",
        correctAnswer = "Saya merekomendasikan buku ini.",
        illustrationRes = 0,
        audioToSpeak = "我推荐这本书。",
        options = listOf(
            "Saya merekomendasikan buku ini.",
            "Saya suka merek ini.",
            "E-dagang berkembang sangat cepat.",
            "Dia membeli sehelai baju merek terkenal."
        )
    ),

    Exercise(
        id = "u160_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Supermarket hari ini sedang promo.",
        targetHanzi = "超市 今天 在 促销。",
        targetPinyin = "Chāoshì jīntiān zài cùxiāo.",
        wordChips = listOf("今天:jīntiān", "超市:Chāoshì", "在:zài", "促销。:cùxiāo."),
        correctAnswer = "超市,今天,在,促销。",
        illustrationRes = 0,
        audioToSpeak = "超市今天在促销。"
    ),

    Exercise(
        id = "u160_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya merekomendasikan buku ini.",
        targetHanzi = "我 推荐 这 本 书。",
        targetPinyin = "Wǒ tuījiàn zhè běn shū.",
        wordChips = listOf("本:běn", "书。:shū.", "这:zhè", "推荐:tuījiàn", "我:Wǒ"),
        correctAnswer = "我,推荐,这,本,书。",
        audioToSpeak = "我推荐这本书。"
    )
)

val bab160Stage3Part2Exercises = listOf(
    Exercise(
        id = "u160_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        targetTranslation = "Memopulerkan / promosi",
        correctAnswer = "Memopulerkan / promosi",
        audioToSpeak = "推广",
        pictureOptions = listOf(
            PictureOption("u160_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s3_p2_opt1_1", "Memopulerkan / promosi", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u160_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u160_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推荐",
        targetPinyin = "tuījiàn",
        targetTranslation = "Merekomendasikan",
        correctAnswer = "Merekomendasikan",
        audioToSpeak = "推荐",
        pictureOptions = listOf(
            PictureOption("u160_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s3_p2_opt2_1", "Merekomendasikan", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s3_p2_opt2_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u160_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促销",
        targetPinyin = "cùxiāo",
        targetTranslation = "Promosi penjualan",
        correctAnswer = "Promosi penjualan",
        audioToSpeak = "促销",
        pictureOptions = listOf(
            PictureOption("u160_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s3_p2_q3_pc1_opt2", "Promosi penjualan", "", R.drawable.art_cal_today, true),
            PictureOption("u160_s3_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u160_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s3_p2_m3_1", "促销", "cùxiāo", "Promosi penjualan"),
            MatchPairItem("u160_s3_p2_m3_2", "推广", "tuīguǎng", "Memopulerkan / promosi"),
            MatchPairItem("u160_s3_p2_m3_3", "推荐", "tuījiàn", "Merekomendasikan")
        )
    ),

    Exercise(
        id = "u160_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memopulerkan / promosi",
        sentenceWithBlank = "推广 (________)",
        targetHanzi = "推广",
        targetPinyin = "tuīguǎng",
        correctAnswer = "tuiguang",
        keyboardKeys = listOf("t", "u", "i", "g", "a", "n", "e", "o", "h", "s", "l", "m"),
        audioToSpeak = "推广"
    ),

    Exercise(
        id = "u160_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekomendasikan",
        sentenceWithBlank = "推荐 (________)",
        targetHanzi = "推荐",
        targetPinyin = "tuījiàn",
        correctAnswer = "tuijian",
        keyboardKeys = listOf("t", "u", "i", "j", "a", "n", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "推荐"
    ),

    Exercise(
        id = "u160_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我推荐 一个 好 地方。",
        targetPinyin = "Qǐng bāng wǒtuījiàn yígè hǎo dìfang.",
        targetTranslation = "Tolong rekomendasikan tempat yang bagus untuk saya.",
        correctAnswer = "Tolong rekomendasikan tempat yang bagus untuk saya.",
        audioToSpeak = "请帮我推荐一个好地方。",
        options = listOf(
            "Tolong rekomendasikan tempat yang bagus untuk saya.",
            "Supermarket hari ini sedang promo.",
            "Saya merekomendasikan buku ini.",
            "Perusahaan sedang gencar mempromosikan produk baru."
        )
    ),

    Exercise(
        id = "u160_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 正在 大力 推广 新 产品。",
        targetPinyin = "Gōngsī zhèngzài dàlì tuīguǎng xīn chǎnpǐn.",
        targetTranslation = "Perusahaan sedang gencar mempromosikan produk baru.",
        correctAnswer = "Perusahaan sedang gencar mempromosikan produk baru.",
        illustrationRes = 0,
        audioToSpeak = "公司正在大力推广新产品。",
        options = listOf(
            "Perusahaan sedang gencar mempromosikan produk baru.",
            "E-dagang berkembang sangat cepat.",
            "Dia membeli sehelai baju merek terkenal.",
            "Sekarang banyak orang belanja di e-dagang."
        )
    ),

    Exercise(
        id = "u160_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong rekomendasikan tempat yang bagus untuk saya.",
        targetHanzi = "请 帮 我推荐 一个 好 地方。",
        targetPinyin = "Qǐng bāng wǒtuījiàn yígè hǎo dìfang.",
        wordChips = listOf("地方。:dìfang.", "一个:yígè", "好:hǎo", "请:Qǐng", "我推荐:wǒtuījiàn", "帮:bāng"),
        correctAnswer = "请,帮,我推荐,一个,好,地方。",
        illustrationRes = 0,
        audioToSpeak = "请帮我推荐一个好地方。"
    ),

    Exercise(
        id = "u160_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan sedang gencar mempromosikan produk baru.",
        targetHanzi = "公司 正在 大力 推广 新 产品。",
        targetPinyin = "Gōngsī zhèngzài dàlì tuīguǎng xīn chǎnpǐn.",
        wordChips = listOf("正在:zhèngzài", "推广:tuīguǎng", "公司:Gōngsī", "产品。:chǎnpǐn.", "大力:dàlì", "新:xīn"),
        correctAnswer = "公司,正在,大力,推广,新,产品。",
        audioToSpeak = "公司正在大力推广新产品。"
    )
)
