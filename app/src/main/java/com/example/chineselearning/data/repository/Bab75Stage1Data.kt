package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage1Part1Exercises = listOf(
    Exercise(
        id = "u75_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经济发展很快。",
        targetPinyin = "Jīngjì fāzhǎn hěn kuài.",
        targetTranslation = "Ekonomi berkembang sangat cepat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快。:kuài.", "很:hěn", "经济:Jīngjì", "发展:fāzhǎn"),
        correctAnswer = "经济,发展,很,快。",
        audioToSpeak = "经济发展很快。"
    ),
    Exercise(
        id = "u75_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的收入增长了。",
        targetPinyin = "Tāde shōurù zēngzhǎng le.",
        targetTranslation = "Pendapatannya meningkat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("增长:zēngzhǎng", "他的:Tāde", "了。:le.", "收入:shōurù"),
        correctAnswer = "他的,收入,增长,了。",
        audioToSpeak = "他的收入增长了。"
    ),
    Exercise(
        id = "u75_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经济发展很快。",
        targetPinyin = "Jīngjì fāzhǎn hěn kuài.",
        targetTranslation = "Ekonomi berkembang sangat cepat.",
        sentenceWithBlank = "____ 发展 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经济:Jīngjì", "快。:kuài.", "很:hěn", "发展:fāzhǎn"),
        correctAnswer = "经济,快。",
        audioToSpeak = "经济发展很快。"
    ),
    Exercise(
        id = "u75_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的收入增长了。",
        targetPinyin = "Tāde shōurù zēngzhǎng le.",
        targetTranslation = "Pendapatannya meningkat.",
        sentenceWithBlank = "____ 收入 增长 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "了。:le.", "增长:zēngzhǎng", "收入:shōurù"),
        correctAnswer = "他的,了。",
        audioToSpeak = "他的收入增长了。"
    ),
    Exercise(
        id = "u75_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经济",
        targetPinyin = "jīngjì",
        targetTranslation = "Ekonomi / ekonomis",
        correctAnswer = "Ekonomi / ekonomis",
        audioToSpeak = "经济",
        pictureOptions = listOf(
            PictureOption("u75_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u75_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s1_p1_opt1_1", "Ekonomi / ekonomis", "", R.drawable.art_work_gentleman, true),
            PictureOption("u75_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u75_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        targetTranslation = "Pendapatan / pemasukan",
        correctAnswer = "Pendapatan / pemasukan",
        audioToSpeak = "收入",
        pictureOptions = listOf(
            PictureOption("u75_s1_p1_opt2_1", "Pendapatan / pemasukan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u75_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u75_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u75_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增长",
        targetPinyin = "zēngzhǎng",
        targetTranslation = "Bertumbuh / meningkat",
        correctAnswer = "Bertumbuh / meningkat",
        audioToSpeak = "增长",
        pictureOptions = listOf(
            PictureOption("u75_s1_p1_q3_pc1_opt3", "Bertumbuh / meningkat", "", R.drawable.art_body_height, true),
            PictureOption("u75_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u75_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u75_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u75_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p1_m3_1", "经济", "jīngjì", "Ekonomi / ekonomis"),
            MatchPairItem("u75_s1_p1_m3_2", "收入", "shōurù", "Pendapatan / pemasukan"),
            MatchPairItem("u75_s1_p1_m3_3", "增长", "zēngzhǎng", "Bertumbuh / meningkat")
        )
    ),

    Exercise(
        id = "u75_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ekonomi / ekonomis",
        sentenceWithBlank = "经济 (________)",
        targetHanzi = "经济",
        targetPinyin = "jīngjì",
        correctAnswer = "jingji",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "经济"
    ),

    Exercise(
        id = "u75_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pendapatan / pemasukan",
        sentenceWithBlank = "收入 (________)",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        correctAnswer = "shouru",
        keyboardKeys = listOf("s", "h", "o", "u", "r", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "收入"
    ),

    Exercise(
        id = "u75_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经济 发展 很 快。",
        targetPinyin = "Jīngjì fāzhǎn hěn kuài.",
        targetTranslation = "Ekonomi berkembang sangat cepat.",
        correctAnswer = "Ekonomi berkembang sangat cepat.",
        audioToSpeak = "经济发展很快。",
        options = listOf(
            "Ekonomi berkembang sangat cepat.",
            "Selamat bergabung dengan kami!",
            "Ini adalah penerbangan internasional.",
            "Produk perusahaan ini dijual ke seluruh dunia."
        )
    ),

    Exercise(
        id = "u75_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他的 收入 增长 了。",
        targetPinyin = "Tāde shōurù zēngzhǎng le.",
        targetTranslation = "Pendapatannya meningkat.",
        correctAnswer = "Pendapatannya meningkat.",
        illustrationRes = 0,
        audioToSpeak = "他的收入增长了。",
        options = listOf(
            "Pendapatannya meningkat.",
            "Produk perusahaan ini dijual ke seluruh dunia.",
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Jumlah orangnya bertambah."
        )
    ),

    Exercise(
        id = "u75_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ekonomi berkembang sangat cepat.",
        targetHanzi = "经济 发展 很 快。",
        targetPinyin = "Jīngjì fāzhǎn hěn kuài.",
        wordChips = listOf("快。:kuài.", "很:hěn", "经济:Jīngjì", "发展:fāzhǎn"),
        correctAnswer = "经济,发展,很,快。",
        illustrationRes = 0,
        audioToSpeak = "经济发展很快。"
    ),

    Exercise(
        id = "u75_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pendapatannya meningkat.",
        targetHanzi = "他的 收入 增长 了。",
        targetPinyin = "Tāde shōurù zēngzhǎng le.",
        wordChips = listOf("增长:zēngzhǎng", "他的:Tāde", "了。:le.", "收入:shōurù"),
        correctAnswer = "他的,收入,增长,了。",
        audioToSpeak = "他的收入增长了。"
    )
)

val bab75Stage1Part2Exercises = listOf(
    Exercise(
        id = "u75_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        targetTranslation = "Pendapatan / pemasukan",
        correctAnswer = "Pendapatan / pemasukan",
        audioToSpeak = "收入",
        pictureOptions = listOf(
            PictureOption("u75_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s1_p2_opt1_1", "Pendapatan / pemasukan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u75_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u75_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增长",
        targetPinyin = "zēngzhǎng",
        targetTranslation = "Bertumbuh / meningkat",
        correctAnswer = "Bertumbuh / meningkat",
        audioToSpeak = "增长",
        pictureOptions = listOf(
            PictureOption("u75_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s1_p2_opt2_1", "Bertumbuh / meningkat", "", R.drawable.art_body_height, true),
            PictureOption("u75_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u75_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u75_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经济",
        targetPinyin = "jīngjì",
        targetTranslation = "Ekonomi / ekonomis",
        correctAnswer = "Ekonomi / ekonomis",
        audioToSpeak = "经济",
        pictureOptions = listOf(
            PictureOption("u75_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u75_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s1_p2_q3_pc1_opt4", "Ekonomi / ekonomis", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u75_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p2_m3_1", "经济", "jīngjì", "Ekonomi / ekonomis"),
            MatchPairItem("u75_s1_p2_m3_2", "收入", "shōurù", "Pendapatan / pemasukan"),
            MatchPairItem("u75_s1_p2_m3_3", "增长", "zēngzhǎng", "Bertumbuh / meningkat")
        )
    ),

    Exercise(
        id = "u75_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pendapatan / pemasukan",
        sentenceWithBlank = "收入 (________)",
        targetHanzi = "收入",
        targetPinyin = "shōurù",
        correctAnswer = "shouru",
        keyboardKeys = listOf("s", "h", "o", "u", "r", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "收入"
    ),

    Exercise(
        id = "u75_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertumbuh / meningkat",
        sentenceWithBlank = "增长 (________)",
        targetHanzi = "增长",
        targetPinyin = "zēngzhǎng",
        correctAnswer = "zengzhang",
        keyboardKeys = listOf("z", "e", "n", "g", "h", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "增长"
    ),

    Exercise(
        id = "u75_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 公司 收入 比 去年 增长。",
        targetPinyin = "Jīnnián gōngsī shōurù bǐ qùnián zēngzhǎng.",
        targetTranslation = "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu.",
        correctAnswer = "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu.",
        audioToSpeak = "今年公司收入比去年增长。",
        options = listOf(
            "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu.",
            "Ini adalah penerbangan internasional.",
            "Produk perusahaan ini dijual ke seluruh dunia.",
            "Dia bergabung dengan perusahaan internasional tahun lalu."
        )
    ),

    Exercise(
        id = "u75_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 餐厅 的 菜 很 经济。",
        targetPinyin = "Zhèjiā cāntīng de cài hěn jīngjì.",
        targetTranslation = "Makanan di restoran ini sangat ekonomis.",
        correctAnswer = "Makanan di restoran ini sangat ekonomis.",
        illustrationRes = 0,
        audioToSpeak = "这家餐厅的菜很经济。",
        options = listOf(
            "Makanan di restoran ini sangat ekonomis.",
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Jumlah orangnya bertambah.",
            "Tekanannya jauh berkurang."
        )
    ),

    Exercise(
        id = "u75_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu.",
        targetHanzi = "今年 公司 收入 比 去年 增长。",
        targetPinyin = "Jīnnián gōngsī shōurù bǐ qùnián zēngzhǎng.",
        wordChips = listOf("公司:gōngsī", "比:bǐ", "今年:Jīnnián", "增长。:zēngzhǎng.", "去年:qùnián", "收入:shōurù"),
        correctAnswer = "今年,公司,收入,比,去年,增长。",
        illustrationRes = 0,
        audioToSpeak = "今年公司收入比去年增长。"
    ),

    Exercise(
        id = "u75_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan di restoran ini sangat ekonomis.",
        targetHanzi = "这家 餐厅 的 菜 很 经济。",
        targetPinyin = "Zhèjiā cāntīng de cài hěn jīngjì.",
        wordChips = listOf("菜:cài", "的:de", "这家:Zhèjiā", "餐厅:cāntīng", "很:hěn", "经济。:jīngjì."),
        correctAnswer = "这家,餐厅,的,菜,很,经济。",
        audioToSpeak = "这家餐厅的菜很经济。"
    )
)
