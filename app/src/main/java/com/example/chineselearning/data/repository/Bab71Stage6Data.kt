package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage6Part1Exercises = listOf(
    Exercise(
        id = "u71_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这太费时间。",
        targetPinyin = "Zhè tài fèi shíjiān.",
        targetTranslation = "Ini terlalu menghabiskan waktu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时间。:shíjiān.", "费:fèi", "这:Zhè", "太:tài"),
        correctAnswer = "这,太,费,时间。",
        audioToSpeak = "这太费时间。"
    ),
    Exercise(
        id = "u71_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只放少量盐。",
        targetPinyin = "Zhǐ fàng shǎoliàng yán.",
        targetTranslation = "Masukkan sedikit garam saja.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("少量:shǎoliàng", "盐。:yán.", "只:Zhǐ", "放:fàng"),
        correctAnswer = "只,放,少量,盐。",
        audioToSpeak = "只放少量盐。"
    ),
    Exercise(
        id = "u71_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这太费时间。",
        targetPinyin = "Zhè tài fèi shíjiān.",
        targetTranslation = "Ini terlalu menghabiskan waktu.",
        sentenceWithBlank = "____ 太 费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "时间。:shíjiān.", "费:fèi", "太:tài"),
        correctAnswer = "这,时间。",
        audioToSpeak = "这太费时间。"
    ),
    Exercise(
        id = "u71_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只放少量盐。",
        targetPinyin = "Zhǐ fàng shǎoliàng yán.",
        targetTranslation = "Masukkan sedikit garam saja.",
        sentenceWithBlank = "____ 放 少量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只:Zhǐ", "盐。:yán.", "少量:shǎoliàng", "放:fàng"),
        correctAnswer = "只,盐。",
        audioToSpeak = "只放少量盐。"
    ),
    Exercise(
        id = "u71_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高价",
        targetPinyin = "gāojià",
        targetTranslation = "Harga tinggi",
        correctAnswer = "Harga tinggi",
        audioToSpeak = "高价",
        pictureOptions = listOf(
            PictureOption("u71_s6_p1_opt1_1", "Harga tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u71_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u71_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u71_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "费",
        targetPinyin = "fèi",
        targetTranslation = "Biaya / menghabiskan",
        correctAnswer = "Biaya / menghabiskan",
        audioToSpeak = "费",
        pictureOptions = listOf(
            PictureOption("u71_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u71_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u71_s6_p1_opt2_1", "Biaya / menghabiskan", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u71_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少量",
        targetPinyin = "shǎoliàng",
        targetTranslation = "Jumlah sedikit",
        correctAnswer = "Jumlah sedikit",
        audioToSpeak = "少量",
        pictureOptions = listOf(
            PictureOption("u71_s6_p1_q3_pc1_opt2", "Jumlah sedikit", "", R.drawable.art_body_height, true),
            PictureOption("u71_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u71_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s6_p1_m3_1", "高价", "gāojià", "Harga tinggi"),
            MatchPairItem("u71_s6_p1_m3_2", "费", "fèi", "Biaya / menghabiskan"),
            MatchPairItem("u71_s6_p1_m3_3", "少量", "shǎoliàng", "Jumlah sedikit")
        )
    ),

    Exercise(
        id = "u71_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga tinggi",
        sentenceWithBlank = "高价 (________)",
        targetHanzi = "高价",
        targetPinyin = "gāojià",
        correctAnswer = "gaojia",
        keyboardKeys = listOf("g", "a", "o", "j", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高价"
    ),

    Exercise(
        id = "u71_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biaya / menghabiskan",
        sentenceWithBlank = "费 (________)",
        targetHanzi = "费",
        targetPinyin = "fèi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "费"
    ),

    Exercise(
        id = "u71_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 太 费 时间。",
        targetPinyin = "Zhè tài fèi shíjiān.",
        targetTranslation = "Ini terlalu menghabiskan waktu.",
        correctAnswer = "Ini terlalu menghabiskan waktu.",
        audioToSpeak = "这太费时间。",
        options = listOf(
            "Ini terlalu menghabiskan waktu.",
            "Saya bayar tunai.",
            "Sekarang sedikit orang membawa uang tunai saat keluar.",
            "Setelah selesai makan saya pergi membayar di kasir."
        )
    ),

    Exercise(
        id = "u71_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只 放 少量 盐。",
        targetPinyin = "Zhǐ fàng shǎoliàng yán.",
        targetTranslation = "Masukkan sedikit garam saja.",
        correctAnswer = "Masukkan sedikit garam saja.",
        illustrationRes = 0,
        audioToSpeak = "只放少量盐。",
        options = listOf(
            "Masukkan sedikit garam saja.",
            "Ini terlalu menghabiskan waktu.",
            "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
            "Ponsel model ini hanya tersisa sedikit stok."
        )
    ),

    Exercise(
        id = "u71_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini terlalu menghabiskan waktu.",
        targetHanzi = "这 太 费 时间。",
        targetPinyin = "Zhè tài fèi shíjiān.",
        wordChips = listOf("时间。:shíjiān.", "费:fèi", "这:Zhè", "太:tài"),
        correctAnswer = "这,太,费,时间。",
        illustrationRes = 0,
        audioToSpeak = "这太费时间。"
    ),

    Exercise(
        id = "u71_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masukkan sedikit garam saja.",
        targetHanzi = "只 放 少量 盐。",
        targetPinyin = "Zhǐ fàng shǎoliàng yán.",
        wordChips = listOf("少量:shǎoliàng", "盐。:yán.", "只:Zhǐ", "放:fàng"),
        correctAnswer = "只,放,少量,盐。",
        audioToSpeak = "只放少量盐。"
    )
)

val bab71Stage6Part2Exercises = listOf(
    Exercise(
        id = "u71_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "费",
        targetPinyin = "fèi",
        targetTranslation = "Biaya / menghabiskan",
        correctAnswer = "Biaya / menghabiskan",
        audioToSpeak = "费",
        pictureOptions = listOf(
            PictureOption("u71_s6_p2_opt1_1", "Biaya / menghabiskan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u71_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u71_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少量",
        targetPinyin = "shǎoliàng",
        targetTranslation = "Jumlah sedikit",
        correctAnswer = "Jumlah sedikit",
        audioToSpeak = "少量",
        pictureOptions = listOf(
            PictureOption("u71_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u71_s6_p2_opt2_1", "Jumlah sedikit", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u71_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高价",
        targetPinyin = "gāojià",
        targetTranslation = "Harga tinggi",
        correctAnswer = "Harga tinggi",
        audioToSpeak = "高价",
        pictureOptions = listOf(
            PictureOption("u71_s6_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s6_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u71_s6_p2_q3_pc1_opt2", "Harga tinggi", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u71_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s6_p2_m3_1", "高价", "gāojià", "Harga tinggi"),
            MatchPairItem("u71_s6_p2_m3_2", "费", "fèi", "Biaya / menghabiskan"),
            MatchPairItem("u71_s6_p2_m3_3", "少量", "shǎoliàng", "Jumlah sedikit")
        )
    ),

    Exercise(
        id = "u71_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biaya / menghabiskan",
        sentenceWithBlank = "费 (________)",
        targetHanzi = "费",
        targetPinyin = "fèi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "费"
    ),

    Exercise(
        id = "u71_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jumlah sedikit",
        sentenceWithBlank = "少量 (________)",
        targetHanzi = "少量",
        targetPinyin = "shǎoliàng",
        correctAnswer = "shaoliang",
        keyboardKeys = listOf("s", "h", "a", "o", "l", "i", "n", "g", "e", "u", "t", "m"),
        audioToSpeak = "少量"
    ),

    Exercise(
        id = "u71_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 花 高价 买了 一幅 名画。",
        targetPinyin = "Tā huā gāojià mǎile yīfú mínghuà.",
        targetTranslation = "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
        correctAnswer = "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
        audioToSpeak = "他花高价买了一幅名画。",
        options = listOf(
            "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
            "Sekarang sedikit orang membawa uang tunai saat keluar.",
            "Setelah selesai makan saya pergi membayar di kasir.",
            "Apakah kamu punya uang receh?"
        )
    ),

    Exercise(
        id = "u71_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这款 手机 只 剩 少量 现货。",
        targetPinyin = "Zhèkuǎn shǒujī zhǐ shèng shǎoliàng xiànhuò.",
        targetTranslation = "Ponsel model ini hanya tersisa sedikit stok.",
        correctAnswer = "Ponsel model ini hanya tersisa sedikit stok.",
        illustrationRes = 0,
        audioToSpeak = "这款手机只剩少量现货。",
        options = listOf(
            "Ponsel model ini hanya tersisa sedikit stok.",
            "Masukkan sedikit garam saja.",
            "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
            "Ayo cepat berangkat!"
        )
    ),

    Exercise(
        id = "u71_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membeli sebuah lukisan terkenal dengan harga tinggi.",
        targetHanzi = "他 花 高价 买了 一幅 名画。",
        targetPinyin = "Tā huā gāojià mǎile yīfú mínghuà.",
        wordChips = listOf("花:huā", "买了:mǎile", "高价:gāojià", "名画。:mínghuà.", "一幅:yīfú", "他:Tā"),
        correctAnswer = "他,花,高价,买了,一幅,名画。",
        illustrationRes = 0,
        audioToSpeak = "他花高价买了一幅名画。"
    ),

    Exercise(
        id = "u71_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel model ini hanya tersisa sedikit stok.",
        targetHanzi = "这款 手机 只 剩 少量 现货。",
        targetPinyin = "Zhèkuǎn shǒujī zhǐ shèng shǎoliàng xiànhuò.",
        wordChips = listOf("现货。:xiànhuò.", "少量:shǎoliàng", "剩:shèng", "手机:shǒujī", "只:zhǐ", "这款:Zhèkuǎn"),
        correctAnswer = "这款,手机,只,剩,少量,现货。",
        audioToSpeak = "这款手机只剩少量现货。"
    )
)
