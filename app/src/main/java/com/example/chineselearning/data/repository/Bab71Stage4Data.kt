package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage4Part1Exercises = listOf(
    Exercise(
        id = "u71_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "服务员，请结账。",
        targetPinyin = "Fúwùyuán, qǐng jiézhàng.",
        targetTranslation = "Pelayan, tolong bayar tagihannya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("服务员，:Fúwùyuán,", "结账。:jiézhàng.", "请:qǐng"),
        correctAnswer = "服务员，,请,结账。",
        audioToSpeak = "服务员，请结账。"
    ),
    Exercise(
        id = "u71_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我付现金。",
        targetPinyin = "Wǒ fù xiànjīn.",
        targetTranslation = "Saya bayar tunai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("现金。:xiànjīn.", "付:fù", "我:Wǒ"),
        correctAnswer = "我,付,现金。",
        audioToSpeak = "我付现金。"
    ),
    Exercise(
        id = "u71_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "服务员，请结账。",
        targetPinyin = "Fúwùyuán, qǐng jiézhàng.",
        targetTranslation = "Pelayan, tolong bayar tagihannya.",
        sentenceWithBlank = "____ 请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("服务员，:Fúwùyuán,", "结账。:jiézhàng.", "请:qǐng", "现金。:xiànjīn."),
        correctAnswer = "服务员，,结账。",
        audioToSpeak = "服务员，请结账。"
    ),
    Exercise(
        id = "u71_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我付现金。",
        targetPinyin = "Wǒ fù xiànjīn.",
        targetTranslation = "Saya bayar tunai.",
        sentenceWithBlank = "____ 付 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "现金。:xiànjīn.", "付:fù", "服务员，:Fúwùyuán,"),
        correctAnswer = "我,现金。",
        audioToSpeak = "我付现金。"
    ),
    Exercise(
        id = "u71_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付",
        targetPinyin = "fù",
        targetTranslation = "Membayar",
        correctAnswer = "Membayar",
        audioToSpeak = "付",
        pictureOptions = listOf(
            PictureOption("u71_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s4_p1_opt1_1", "Membayar", "", R.drawable.art_pay_cashier, true),
            PictureOption("u71_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u71_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        targetTranslation = "Membayar tagihan / kasir",
        correctAnswer = "Membayar tagihan / kasir",
        audioToSpeak = "结账",
        pictureOptions = listOf(
            PictureOption("u71_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s4_p1_opt2_1", "Membayar tagihan / kasir", "", R.drawable.art_pay_cashier, true),
            PictureOption("u71_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u71_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u71_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现金",
        targetPinyin = "xiànjīn",
        targetTranslation = "Uang tunai",
        correctAnswer = "Uang tunai",
        audioToSpeak = "现金",
        pictureOptions = listOf(
            PictureOption("u71_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s4_p1_q3_pc1_opt1", "Uang tunai", "", R.drawable.art_eval_trophy, true),
            PictureOption("u71_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u71_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p1_m3_1", "付", "fù", "Membayar"),
            MatchPairItem("u71_s4_p1_m3_2", "结账", "jiézhàng", "Membayar tagihan / kasir"),
            MatchPairItem("u71_s4_p1_m3_3", "现金", "xiànjīn", "Uang tunai")
        )
    ),

    Exercise(
        id = "u71_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayar",
        sentenceWithBlank = "付 (________)",
        targetHanzi = "付",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "付"
    ),

    Exercise(
        id = "u71_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayar tagihan / kasir",
        sentenceWithBlank = "结账 (________)",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        correctAnswer = "jiezhang",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "n", "g", "o", "u", "s", "t"),
        audioToSpeak = "结账"
    ),

    Exercise(
        id = "u71_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务员， 请 结账。",
        targetPinyin = "Fúwùyuán, qǐng jiézhàng.",
        targetTranslation = "Pelayan, tolong bayar tagihannya.",
        correctAnswer = "Pelayan, tolong bayar tagihannya.",
        audioToSpeak = "服务员，请结账。",
        options = listOf(
            "Pelayan, tolong bayar tagihannya.",
            "Layanan ini berbayar.",
            "Biaya perjalanan kali ini tidak tinggi.",
            "Museum dibuka gratis untuk pelajar saat akhir pekan."
        )
    ),

    Exercise(
        id = "u71_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 付 现金。",
        targetPinyin = "Wǒ fù xiànjīn.",
        targetTranslation = "Saya bayar tunai.",
        correctAnswer = "Saya bayar tunai.",
        illustrationRes = 0,
        audioToSpeak = "我付现金。",
        options = listOf(
            "Saya bayar tunai.",
            "Setelah selesai makan saya pergi membayar di kasir.",
            "Apakah kamu punya uang receh?",
            "Paket ekspres saya sudah sampai."
        )
    ),

    Exercise(
        id = "u71_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan, tolong bayar tagihannya.",
        targetHanzi = "服务员， 请 结账。",
        targetPinyin = "Fúwùyuán, qǐng jiézhàng.",
        wordChips = listOf("服务员，:Fúwùyuán,", "结账。:jiézhàng.", "请:qǐng"),
        correctAnswer = "服务员，,请,结账。",
        illustrationRes = 0,
        audioToSpeak = "服务员，请结账。"
    ),

    Exercise(
        id = "u71_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya bayar tunai.",
        targetHanzi = "我 付 现金。",
        targetPinyin = "Wǒ fù xiànjīn.",
        wordChips = listOf("现金。:xiànjīn.", "付:fù", "我:Wǒ"),
        correctAnswer = "我,付,现金。",
        audioToSpeak = "我付现金。"
    )
)

val bab71Stage4Part2Exercises = listOf(
    Exercise(
        id = "u71_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        targetTranslation = "Membayar tagihan / kasir",
        correctAnswer = "Membayar tagihan / kasir",
        audioToSpeak = "结账",
        pictureOptions = listOf(
            PictureOption("u71_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s4_p2_opt1_1", "Membayar tagihan / kasir", "", R.drawable.art_pay_cashier, true),
            PictureOption("u71_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u71_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u71_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现金",
        targetPinyin = "xiànjīn",
        targetTranslation = "Uang tunai",
        correctAnswer = "Uang tunai",
        audioToSpeak = "现金",
        pictureOptions = listOf(
            PictureOption("u71_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s4_p2_opt2_1", "Uang tunai", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u71_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付",
        targetPinyin = "fù",
        targetTranslation = "Membayar",
        correctAnswer = "Membayar",
        audioToSpeak = "付",
        pictureOptions = listOf(
            PictureOption("u71_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u71_s4_p2_q3_pc1_opt4", "Membayar", "", R.drawable.art_pay_cashier, true),
            PictureOption("u71_s4_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u71_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s4_p2_m3_1", "付", "fù", "Membayar"),
            MatchPairItem("u71_s4_p2_m3_2", "结账", "jiézhàng", "Membayar tagihan / kasir"),
            MatchPairItem("u71_s4_p2_m3_3", "现金", "xiànjīn", "Uang tunai")
        )
    ),

    Exercise(
        id = "u71_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membayar tagihan / kasir",
        sentenceWithBlank = "结账 (________)",
        targetHanzi = "结账",
        targetPinyin = "jiézhàng",
        correctAnswer = "jiezhang",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "n", "g", "o", "u", "s", "t"),
        audioToSpeak = "结账"
    ),

    Exercise(
        id = "u71_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang tunai",
        sentenceWithBlank = "现金 (________)",
        targetHanzi = "现金",
        targetPinyin = "xiànjīn",
        correctAnswer = "xianjin",
        keyboardKeys = listOf("x", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "现金"
    ),

    Exercise(
        id = "u71_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 很少 人 出门 带 现金。",
        targetPinyin = "Xiànzài hěnshǎo rén chūmén dài xiànjīn.",
        targetTranslation = "Sekarang sedikit orang membawa uang tunai saat keluar.",
        correctAnswer = "Sekarang sedikit orang membawa uang tunai saat keluar.",
        audioToSpeak = "现在很少人出门带现金。",
        options = listOf(
            "Sekarang sedikit orang membawa uang tunai saat keluar.",
            "Biaya perjalanan kali ini tidak tinggi.",
            "Museum dibuka gratis untuk pelajar saat akhir pekan.",
            "Pelayan, tolong bayar tagihannya."
        )
    ),

    Exercise(
        id = "u71_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃完饭 后 我 去 前台 结账。",
        targetPinyin = "Chīwánfàn hòu wǒ qù qiántái jiézhàng.",
        targetTranslation = "Setelah selesai makan saya pergi membayar di kasir.",
        correctAnswer = "Setelah selesai makan saya pergi membayar di kasir.",
        illustrationRes = 0,
        audioToSpeak = "吃完饭后我去前台结账。",
        options = listOf(
            "Setelah selesai makan saya pergi membayar di kasir.",
            "Apakah kamu punya uang receh?",
            "Paket ekspres saya sudah sampai.",
            "Kualitas barang di toko ini sangat bagus."
        )
    ),

    Exercise(
        id = "u71_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang sedikit orang membawa uang tunai saat keluar.",
        targetHanzi = "现在 很少 人 出门 带 现金。",
        targetPinyin = "Xiànzài hěnshǎo rén chūmén dài xiànjīn.",
        wordChips = listOf("人:rén", "现金。:xiànjīn.", "带:dài", "很少:hěnshǎo", "出门:chūmén", "现在:Xiànzài"),
        correctAnswer = "现在,很少,人,出门,带,现金。",
        illustrationRes = 0,
        audioToSpeak = "现在很少人出门带现金。"
    ),

    Exercise(
        id = "u71_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai makan saya pergi membayar di kasir.",
        targetHanzi = "吃完饭 后 我 去 前台 结账。",
        targetPinyin = "Chīwánfàn hòu wǒ qù qiántái jiézhàng.",
        wordChips = listOf("去:qù", "结账。:jiézhàng.", "前台:qiántái", "吃完饭:Chīwánfàn", "后:hòu", "我:wǒ"),
        correctAnswer = "吃完饭,后,我,去,前台,结账。",
        audioToSpeak = "吃完饭后我去前台结账。"
    )
)
