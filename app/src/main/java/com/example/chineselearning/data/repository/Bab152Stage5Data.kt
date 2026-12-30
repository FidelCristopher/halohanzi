package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage5Part1Exercises = listOf(
    Exercise(
        id = "u152_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在网上搜索资料。",
        targetPinyin = "Wǒ zài wǎngshàng sōusuǒ zīliào.",
        targetTranslation = "Saya mencari bahan di internet.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("网上:wǎngshàng", "我:Wǒ", "资料。:zīliào.", "搜索:sōusuǒ", "在:zài"),
        correctAnswer = "我,在,网上,搜索,资料。",
        audioToSpeak = "我在网上搜索资料。"
    ),
    Exercise(
        id = "u152_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "主持人宣布了结果。",
        targetPinyin = "Zhǔchírén xuānbù le jiéguǒ.",
        targetTranslation = "Pembawa acara mengumumkan hasilnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("主持人:Zhǔchírén", "了:le", "结果。:jiéguǒ.", "宣布:xuānbù"),
        correctAnswer = "主持人,宣布,了,结果。",
        audioToSpeak = "主持人宣布了结果。"
    ),
    Exercise(
        id = "u152_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在网上搜索资料。",
        targetPinyin = "Wǒ zài wǎngshàng sōusuǒ zīliào.",
        targetTranslation = "Saya mencari bahan di internet.",
        sentenceWithBlank = "____ 在 网上 搜索 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "资料。:zīliào.", "网上:wǎngshàng", "搜索:sōusuǒ"),
        correctAnswer = "我,资料。",
        audioToSpeak = "我在网上搜索资料。"
    ),
    Exercise(
        id = "u152_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "主持人宣布了结果。",
        targetPinyin = "Zhǔchírén xuānbù le jiéguǒ.",
        targetTranslation = "Pembawa acara mengumumkan hasilnya.",
        sentenceWithBlank = "____ 宣布 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("主持人:Zhǔchírén", "结果。:jiéguǒ.", "了:le", "宣布:xuānbù"),
        correctAnswer = "主持人,结果。",
        audioToSpeak = "主持人宣布了结果。"
    ),
    Exercise(
        id = "u152_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜索",
        targetPinyin = "sōusuǒ",
        targetTranslation = "Mencari / menelusuri",
        correctAnswer = "Mencari / menelusuri",
        audioToSpeak = "搜索",
        pictureOptions = listOf(
            PictureOption("u152_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u152_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u152_s5_p1_opt1_1", "Mencari / menelusuri", "", R.drawable.art_log_question, true),
            PictureOption("u152_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u152_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        targetTranslation = "Mengumumkan",
        correctAnswer = "Mengumumkan",
        audioToSpeak = "宣布",
        pictureOptions = listOf(
            PictureOption("u152_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u152_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u152_s5_p1_opt2_1", "Mengumumkan", "", R.drawable.art_cloth_shirt, true)
        )
    ),

    Exercise(
        id = "u152_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展现",
        targetPinyin = "zhǎnxiàn",
        targetTranslation = "Menampilkan / menampakkan",
        correctAnswer = "Menampilkan / menampakkan",
        audioToSpeak = "展现",
        pictureOptions = listOf(
            PictureOption("u152_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u152_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s5_p1_q3_pc1_opt1", "Menampilkan / menampakkan", "", R.drawable.art_pos_out, true),
            PictureOption("u152_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u152_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s5_p1_m3_1", "搜索", "sōusuǒ", "Mencari / menelusuri"),
            MatchPairItem("u152_s5_p1_m3_2", "宣布", "xuānbù", "Mengumumkan"),
            MatchPairItem("u152_s5_p1_m3_3", "展现", "zhǎnxiàn", "Menampilkan / menampakkan")
        )
    ),

    Exercise(
        id = "u152_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencari / menelusuri",
        sentenceWithBlank = "搜索 (________)",
        targetHanzi = "搜索",
        targetPinyin = "sōusuǒ",
        correctAnswer = "sousuo",
        keyboardKeys = listOf("s", "o", "u", "a", "e", "i", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "搜索"
    ),

    Exercise(
        id = "u152_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengumumkan",
        sentenceWithBlank = "宣布 (________)",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        correctAnswer = "xuanbu",
        keyboardKeys = listOf("x", "u", "a", "n", "b", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "宣布"
    ),

    Exercise(
        id = "u152_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 网上 搜索 资料。",
        targetPinyin = "Wǒ zài wǎngshàng sōusuǒ zīliào.",
        targetTranslation = "Saya mencari bahan di internet.",
        correctAnswer = "Saya mencari bahan di internet.",
        audioToSpeak = "我在网上搜索资料。",
        options = listOf(
            "Saya mencari bahan di internet.",
            "Tolong bantu ukur tinggi badan saya sebentar.",
            "Ini adalah fakta.",
            "Wartawan segera tiba di lokasi kejadian."
        )
    ),

    Exercise(
        id = "u152_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "主持人 宣布 了 结果。",
        targetPinyin = "Zhǔchírén xuānbù le jiéguǒ.",
        targetTranslation = "Pembawa acara mengumumkan hasilnya.",
        correctAnswer = "Pembawa acara mengumumkan hasilnya.",
        illustrationRes = 0,
        audioToSpeak = "主持人宣布了结果。",
        options = listOf(
            "Pembawa acara mengumumkan hasilnya.",
            "Pertunjukan ini menampilkan seni tradisional.",
            "Bisa mencari restoran terdekat pakai ponsel.",
            "Saya usahakan datang lebih awal."
        )
    ),

    Exercise(
        id = "u152_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mencari bahan di internet.",
        targetHanzi = "我 在 网上 搜索 资料。",
        targetPinyin = "Wǒ zài wǎngshàng sōusuǒ zīliào.",
        wordChips = listOf("网上:wǎngshàng", "我:Wǒ", "资料。:zīliào.", "搜索:sōusuǒ", "在:zài"),
        correctAnswer = "我,在,网上,搜索,资料。",
        illustrationRes = 0,
        audioToSpeak = "我在网上搜索资料。"
    ),

    Exercise(
        id = "u152_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembawa acara mengumumkan hasilnya.",
        targetHanzi = "主持人 宣布 了 结果。",
        targetPinyin = "Zhǔchírén xuānbù le jiéguǒ.",
        wordChips = listOf("主持人:Zhǔchírén", "了:le", "结果。:jiéguǒ.", "宣布:xuānbù"),
        correctAnswer = "主持人,宣布,了,结果。",
        audioToSpeak = "主持人宣布了结果。"
    )
)

val bab152Stage5Part2Exercises = listOf(
    Exercise(
        id = "u152_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        targetTranslation = "Mengumumkan",
        correctAnswer = "Mengumumkan",
        audioToSpeak = "宣布",
        pictureOptions = listOf(
            PictureOption("u152_s5_p2_opt1_1", "Mengumumkan", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u152_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u152_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u152_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展现",
        targetPinyin = "zhǎnxiàn",
        targetTranslation = "Menampilkan / menampakkan",
        correctAnswer = "Menampilkan / menampakkan",
        audioToSpeak = "展现",
        pictureOptions = listOf(
            PictureOption("u152_s5_p2_opt2_1", "Menampilkan / menampakkan", "", R.drawable.art_pos_out, true),
            PictureOption("u152_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u152_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜索",
        targetPinyin = "sōusuǒ",
        targetTranslation = "Mencari / menelusuri",
        correctAnswer = "Mencari / menelusuri",
        audioToSpeak = "搜索",
        pictureOptions = listOf(
            PictureOption("u152_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u152_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u152_s5_p2_q3_pc1_opt3", "Mencari / menelusuri", "", R.drawable.art_log_question, true),
            PictureOption("u152_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u152_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s5_p2_m3_1", "搜索", "sōusuǒ", "Mencari / menelusuri"),
            MatchPairItem("u152_s5_p2_m3_2", "宣布", "xuānbù", "Mengumumkan"),
            MatchPairItem("u152_s5_p2_m3_3", "展现", "zhǎnxiàn", "Menampilkan / menampakkan")
        )
    ),

    Exercise(
        id = "u152_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengumumkan",
        sentenceWithBlank = "宣布 (________)",
        targetHanzi = "宣布",
        targetPinyin = "xuānbù",
        correctAnswer = "xuanbu",
        keyboardKeys = listOf("x", "u", "a", "n", "b", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "宣布"
    ),

    Exercise(
        id = "u152_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menampilkan / menampakkan",
        sentenceWithBlank = "展现 (________)",
        targetHanzi = "展现",
        targetPinyin = "zhǎnxiàn",
        correctAnswer = "zhanxian",
        keyboardKeys = listOf("z", "h", "a", "n", "x", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "展现"
    ),

    Exercise(
        id = "u152_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场 表演 展现 了 传统 艺术。",
        targetPinyin = "Zhèchǎng biǎoyǎn zhǎnxiàn le chuántǒng yìshù.",
        targetTranslation = "Pertunjukan ini menampilkan seni tradisional.",
        correctAnswer = "Pertunjukan ini menampilkan seni tradisional.",
        audioToSpeak = "这场表演展现了传统艺术。",
        options = listOf(
            "Pertunjukan ini menampilkan seni tradisional.",
            "Ini adalah fakta.",
            "Wartawan segera tiba di lokasi kejadian.",
            "Kita harus mengubah kondisi saat ini."
        )
    ),

    Exercise(
        id = "u152_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "可以 用 手机 搜索 附近 餐厅。",
        targetPinyin = "Kěyǐ yòng shǒujī sōusuǒ fùjìn cāntīng.",
        targetTranslation = "Bisa mencari restoran terdekat pakai ponsel.",
        correctAnswer = "Bisa mencari restoran terdekat pakai ponsel.",
        illustrationRes = 0,
        audioToSpeak = "可以用手机搜索附近餐厅。",
        options = listOf(
            "Bisa mencari restoran terdekat pakai ponsel.",
            "Pertunjukan ini menampilkan seni tradisional.",
            "Saya usahakan datang lebih awal.",
            "Pada awalnya saya juga tidak mengerti."
        )
    ),

    Exercise(
        id = "u152_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan ini menampilkan seni tradisional.",
        targetHanzi = "这场 表演 展现 了 传统 艺术。",
        targetPinyin = "Zhèchǎng biǎoyǎn zhǎnxiàn le chuántǒng yìshù.",
        wordChips = listOf("了:le", "展现:zhǎnxiàn", "表演:biǎoyǎn", "艺术。:yìshù.", "这场:Zhèchǎng", "传统:chuántǒng"),
        correctAnswer = "这场,表演,展现,了,传统,艺术。",
        illustrationRes = 0,
        audioToSpeak = "这场表演展现了传统艺术。"
    ),

    Exercise(
        id = "u152_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bisa mencari restoran terdekat pakai ponsel.",
        targetHanzi = "可以 用 手机 搜索 附近 餐厅。",
        targetPinyin = "Kěyǐ yòng shǒujī sōusuǒ fùjìn cāntīng.",
        wordChips = listOf("可以:Kěyǐ", "用:yòng", "搜索:sōusuǒ", "餐厅。:cāntīng.", "手机:shǒujī", "附近:fùjìn"),
        correctAnswer = "可以,用,手机,搜索,附近,餐厅。",
        audioToSpeak = "可以用手机搜索附近餐厅。"
    )
)
