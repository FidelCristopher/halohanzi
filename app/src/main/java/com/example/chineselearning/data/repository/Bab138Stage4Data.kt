package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage4Part1Exercises = listOf(
    Exercise(
        id = "u138_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水果种类很多。",
        targetPinyin = "Shuǐguǒ zhǒnglèi hěn duō.",
        targetTranslation = "Jenis buah sangat banyak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("种类:zhǒnglèi", "很:hěn", "水果:Shuǐguǒ", "多。:duō."),
        correctAnswer = "水果,种类,很,多。",
        audioToSpeak = "水果种类很多。"
    ),
    Exercise(
        id = "u138_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我根本不知道。",
        targetPinyin = "Wǒ gēnběn bù zhīdào.",
        targetTranslation = "Saya sama sekali tidak tahu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "知道。:zhīdào.", "根本:gēnběn", "不:bù"),
        correctAnswer = "我,根本,不,知道。",
        audioToSpeak = "我根本不知道。"
    ),
    Exercise(
        id = "u138_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水果种类很多。",
        targetPinyin = "Shuǐguǒ zhǒnglèi hěn duō.",
        targetTranslation = "Jenis buah sangat banyak.",
        sentenceWithBlank = "____ 种类 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水果:Shuǐguǒ", "多。:duō.", "种类:zhǒnglèi", "很:hěn"),
        correctAnswer = "水果,多。",
        audioToSpeak = "水果种类很多。"
    ),
    Exercise(
        id = "u138_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我根本不知道。",
        targetPinyin = "Wǒ gēnběn bù zhīdào.",
        targetTranslation = "Saya sama sekali tidak tahu.",
        sentenceWithBlank = "____ 根本 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "知道。:zhīdào.", "根本:gēnběn", "不:bù"),
        correctAnswer = "我,知道。",
        audioToSpeak = "我根本不知道。"
    ),
    Exercise(
        id = "u138_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种类",
        targetPinyin = "zhǒnglèi",
        targetTranslation = "jenis, macam",
        correctAnswer = "jenis, macam",
        audioToSpeak = "种类",
        pictureOptions = listOf(
            PictureOption("u138_s4_p1_opt1_1", "jenis, macam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u138_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        targetTranslation = "varietas, jenis",
        correctAnswer = "varietas, jenis",
        audioToSpeak = "品种",
        pictureOptions = listOf(
            PictureOption("u138_s4_p1_opt2_1", "varietas, jenis", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u138_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根本",
        targetPinyin = "gēnběn",
        targetTranslation = "mendasar; sama sekali",
        correctAnswer = "mendasar; sama sekali",
        audioToSpeak = "根本",
        pictureOptions = listOf(
            PictureOption("u138_s4_p1_q3_pc1_opt3", "mendasar; sama sekali", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u138_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u138_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s4_p1_m3_1", "种类", "zhǒnglèi", "jenis, macam"),
            MatchPairItem("u138_s4_p1_m3_2", "品种", "pǐnzhǒng", "varietas, jenis"),
            MatchPairItem("u138_s4_p1_m3_3", "根本", "gēnběn", "mendasar; sama sekali")
        )
    ),

    Exercise(
        id = "u138_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis, macam",
        sentenceWithBlank = "种类 (________)",
        targetHanzi = "种类",
        targetPinyin = "zhǒnglèi",
        correctAnswer = "zhonglei",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "l", "e", "i", "a", "u", "s", "t"),
        audioToSpeak = "种类"
    ),

    Exercise(
        id = "u138_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "varietas, jenis",
        sentenceWithBlank = "品种 (________)",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        correctAnswer = "pinzhong",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "o", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "品种"
    ),

    Exercise(
        id = "u138_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水果 种类 很 多。",
        targetPinyin = "Shuǐguǒ zhǒnglèi hěn duō.",
        targetTranslation = "Jenis buah sangat banyak.",
        correctAnswer = "Jenis buah sangat banyak.",
        audioToSpeak = "水果种类很多。",
        options = listOf(
            "Jenis buah sangat banyak.",
            "Apa shio kamu?",
            "Kita harus melindungi semua makhluk hidup.",
            "Dia membuat sebuah kursi dari kayu."
        )
    ),

    Exercise(
        id = "u138_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 根本 不 知道。",
        targetPinyin = "Wǒ gēnběn bù zhīdào.",
        targetTranslation = "Saya sama sekali tidak tahu.",
        correctAnswer = "Saya sama sekali tidak tahu.",
        illustrationRes = 0,
        audioToSpeak = "我根本不知道。",
        options = listOf(
            "Saya sama sekali tidak tahu.",
            "Jenis bunga di toko sangat beragam.",
            "Di sini begitu indah.",
            "Saya segera datang setelah ini."
        )
    ),

    Exercise(
        id = "u138_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jenis buah sangat banyak.",
        targetHanzi = "水果 种类 很 多。",
        targetPinyin = "Shuǐguǒ zhǒnglèi hěn duō.",
        wordChips = listOf("种类:zhǒnglèi", "很:hěn", "水果:Shuǐguǒ", "多。:duō."),
        correctAnswer = "水果,种类,很,多。",
        illustrationRes = 0,
        audioToSpeak = "水果种类很多。"
    ),

    Exercise(
        id = "u138_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sama sekali tidak tahu.",
        targetHanzi = "我 根本 不 知道。",
        targetPinyin = "Wǒ gēnběn bù zhīdào.",
        wordChips = listOf("我:Wǒ", "知道。:zhīdào.", "根本:gēnběn", "不:bù"),
        correctAnswer = "我,根本,不,知道。",
        audioToSpeak = "我根本不知道。"
    )
)

val bab138Stage4Part2Exercises = listOf(
    Exercise(
        id = "u138_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        targetTranslation = "varietas, jenis",
        correctAnswer = "varietas, jenis",
        audioToSpeak = "品种",
        pictureOptions = listOf(
            PictureOption("u138_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u138_s4_p2_opt1_1", "varietas, jenis", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u138_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根本",
        targetPinyin = "gēnběn",
        targetTranslation = "mendasar; sama sekali",
        correctAnswer = "mendasar; sama sekali",
        audioToSpeak = "根本",
        pictureOptions = listOf(
            PictureOption("u138_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u138_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s4_p2_opt2_1", "mendasar; sama sekali", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u138_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种类",
        targetPinyin = "zhǒnglèi",
        targetTranslation = "jenis, macam",
        correctAnswer = "jenis, macam",
        audioToSpeak = "种类",
        pictureOptions = listOf(
            PictureOption("u138_s4_p2_q3_pc1_opt3", "jenis, macam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s4_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u138_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s4_p2_m3_1", "种类", "zhǒnglèi", "jenis, macam"),
            MatchPairItem("u138_s4_p2_m3_2", "品种", "pǐnzhǒng", "varietas, jenis"),
            MatchPairItem("u138_s4_p2_m3_3", "根本", "gēnběn", "mendasar; sama sekali")
        )
    ),

    Exercise(
        id = "u138_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "varietas, jenis",
        sentenceWithBlank = "品种 (________)",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        correctAnswer = "pinzhong",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "o", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "品种"
    ),

    Exercise(
        id = "u138_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendasar; sama sekali",
        sentenceWithBlank = "根本 (________)",
        targetHanzi = "根本",
        targetPinyin = "gēnběn",
        correctAnswer = "genben",
        keyboardKeys = listOf("g", "e", "n", "b", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "根本"
    ),

    Exercise(
        id = "u138_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 品种 的 苹果 很 甜。",
        targetPinyin = "Zhège pǐnzhǒng de píngguǒ hěn tián.",
        targetTranslation = "Apel varietas ini sangat manis.",
        correctAnswer = "Apel varietas ini sangat manis.",
        audioToSpeak = "这个品种的苹果很甜。",
        options = listOf(
            "Apel varietas ini sangat manis.",
            "Kita harus melindungi semua makhluk hidup.",
            "Dia membuat sebuah kursi dari kayu.",
            "Jenis buah sangat banyak."
        )
    ),

    Exercise(
        id = "u138_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "店 里 花 种类 很 丰富。",
        targetPinyin = "Diàn lǐ huā zhǒnglèi hěn fēngfù.",
        targetTranslation = "Jenis bunga di toko sangat beragam.",
        correctAnswer = "Jenis bunga di toko sangat beragam.",
        illustrationRes = 0,
        audioToSpeak = "店里花种类很丰富。",
        options = listOf(
            "Jenis bunga di toko sangat beragam.",
            "Di sini begitu indah.",
            "Saya segera datang setelah ini.",
            "Kota ini sangat asing bagi saya."
        )
    ),

    Exercise(
        id = "u138_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apel varietas ini sangat manis.",
        targetHanzi = "这个 品种 的 苹果 很 甜。",
        targetPinyin = "Zhège pǐnzhǒng de píngguǒ hěn tián.",
        wordChips = listOf("这个:Zhège", "苹果:píngguǒ", "甜。:tián.", "品种:pǐnzhǒng", "的:de", "很:hěn"),
        correctAnswer = "这个,品种,的,苹果,很,甜。",
        illustrationRes = 0,
        audioToSpeak = "这个品种的苹果很甜。"
    ),

    Exercise(
        id = "u138_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jenis bunga di toko sangat beragam.",
        targetHanzi = "店 里 花 种类 很 丰富。",
        targetPinyin = "Diàn lǐ huā zhǒnglèi hěn fēngfù.",
        wordChips = listOf("里:lǐ", "店:Diàn", "花:huā", "种类:zhǒnglèi", "很:hěn", "丰富。:fēngfù."),
        correctAnswer = "店,里,花,种类,很,丰富。",
        audioToSpeak = "店里花种类很丰富。"
    )
)
