package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage5Part1Exercises = listOf(
    Exercise(
        id = "u71_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你有零钱吗？",
        targetPinyin = "Nǐ yǒu língqián ma?",
        targetTranslation = "Apakah kamu punya uang receh?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "零钱:língqián", "吗？:ma?", "你:Nǐ"),
        correctAnswer = "你,有,零钱,吗？",
        audioToSpeak = "你有零钱吗？"
    ),
    Exercise(
        id = "u71_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的快递到了。",
        targetPinyin = "Wǒde kuàidì dào le.",
        targetTranslation = "Paket ekspres saya sudah sampai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("快递:kuàidì", "了。:le.", "我的:Wǒde", "到:dào"),
        correctAnswer = "我的,快递,到,了。",
        audioToSpeak = "我的快递到了。"
    ),
    Exercise(
        id = "u71_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你有零钱吗？",
        targetPinyin = "Nǐ yǒu língqián ma?",
        targetTranslation = "Apakah kamu punya uang receh?",
        sentenceWithBlank = "____ 有 零钱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗？:ma?", "有:yǒu", "零钱:língqián"),
        correctAnswer = "你,吗？",
        audioToSpeak = "你有零钱吗？"
    ),
    Exercise(
        id = "u71_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的快递到了。",
        targetPinyin = "Wǒde kuàidì dào le.",
        targetTranslation = "Paket ekspres saya sudah sampai.",
        sentenceWithBlank = "____ 快递 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "了。:le.", "快递:kuàidì", "到:dào"),
        correctAnswer = "我的,了。",
        audioToSpeak = "我的快递到了。"
    ),
    Exercise(
        id = "u71_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零钱",
        targetPinyin = "língqián",
        targetTranslation = "Uang receh / kembalian",
        correctAnswer = "Uang receh / kembalian",
        audioToSpeak = "零钱",
        pictureOptions = listOf(
            PictureOption("u71_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u71_s5_p1_opt1_1", "Uang receh / kembalian", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u71_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货",
        targetPinyin = "huò",
        targetTranslation = "Barang / komoditas",
        correctAnswer = "Barang / komoditas",
        audioToSpeak = "货",
        pictureOptions = listOf(
            PictureOption("u71_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u71_s5_p1_opt2_1", "Barang / komoditas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u71_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快递",
        targetPinyin = "kuàidì",
        targetTranslation = "Pengiriman ekspres",
        correctAnswer = "Pengiriman ekspres",
        audioToSpeak = "快递",
        pictureOptions = listOf(
            PictureOption("u71_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u71_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s5_p1_q3_pc1_opt3", "Pengiriman ekspres", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u71_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u71_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p1_m3_1", "零钱", "língqián", "Uang receh / kembalian"),
            MatchPairItem("u71_s5_p1_m3_2", "货", "huò", "Barang / komoditas"),
            MatchPairItem("u71_s5_p1_m3_3", "快递", "kuàidì", "Pengiriman ekspres")
        )
    ),

    Exercise(
        id = "u71_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang receh / kembalian",
        sentenceWithBlank = "零钱 (________)",
        targetHanzi = "零钱",
        targetPinyin = "língqián",
        correctAnswer = "lingqian",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "零钱"
    ),

    Exercise(
        id = "u71_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barang / komoditas",
        sentenceWithBlank = "货 (________)",
        targetHanzi = "货",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "货"
    ),

    Exercise(
        id = "u71_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 有 零钱 吗？",
        targetPinyin = "Nǐ yǒu língqián ma?",
        targetTranslation = "Apakah kamu punya uang receh?",
        correctAnswer = "Apakah kamu punya uang receh?",
        audioToSpeak = "你有零钱吗？",
        options = listOf(
            "Apakah kamu punya uang receh?",
            "Museum dibuka gratis untuk pelajar saat akhir pekan.",
            "Pelayan, tolong bayar tagihannya.",
            "Saya bayar tunai."
        )
    ),

    Exercise(
        id = "u71_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我的 快递 到 了。",
        targetPinyin = "Wǒde kuàidì dào le.",
        targetTranslation = "Paket ekspres saya sudah sampai.",
        correctAnswer = "Paket ekspres saya sudah sampai.",
        illustrationRes = 0,
        audioToSpeak = "我的快递到了。",
        options = listOf(
            "Paket ekspres saya sudah sampai.",
            "Kualitas barang di toko ini sangat bagus.",
            "Paket ekspres saya besok sudah bisa sampai.",
            "Ini terlalu menghabiskan waktu."
        )
    ),

    Exercise(
        id = "u71_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu punya uang receh?",
        targetHanzi = "你 有 零钱 吗？",
        targetPinyin = "Nǐ yǒu língqián ma?",
        wordChips = listOf("有:yǒu", "零钱:língqián", "吗？:ma?", "你:Nǐ"),
        correctAnswer = "你,有,零钱,吗？",
        illustrationRes = 0,
        audioToSpeak = "你有零钱吗？"
    ),

    Exercise(
        id = "u71_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paket ekspres saya sudah sampai.",
        targetHanzi = "我的 快递 到 了。",
        targetPinyin = "Wǒde kuàidì dào le.",
        wordChips = listOf("快递:kuàidì", "了。:le.", "我的:Wǒde", "到:dào"),
        correctAnswer = "我的,快递,到,了。",
        audioToSpeak = "我的快递到了。"
    )
)

val bab71Stage5Part2Exercises = listOf(
    Exercise(
        id = "u71_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "货",
        targetPinyin = "huò",
        targetTranslation = "Barang / komoditas",
        correctAnswer = "Barang / komoditas",
        audioToSpeak = "货",
        pictureOptions = listOf(
            PictureOption("u71_s5_p2_opt1_1", "Barang / komoditas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u71_s5_p2_opt1_2", "tas", "", R.drawable.art_food_cake, false),
            PictureOption("u71_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u71_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快递",
        targetPinyin = "kuàidì",
        targetTranslation = "Pengiriman ekspres",
        correctAnswer = "Pengiriman ekspres",
        audioToSpeak = "快递",
        pictureOptions = listOf(
            PictureOption("u71_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u71_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u71_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s5_p2_opt2_1", "Pengiriman ekspres", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u71_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零钱",
        targetPinyin = "língqián",
        targetTranslation = "Uang receh / kembalian",
        correctAnswer = "Uang receh / kembalian",
        audioToSpeak = "零钱",
        pictureOptions = listOf(
            PictureOption("u71_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u71_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u71_s5_p2_q3_pc1_opt3", "Uang receh / kembalian", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u71_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p2_m3_1", "零钱", "língqián", "Uang receh / kembalian"),
            MatchPairItem("u71_s5_p2_m3_2", "货", "huò", "Barang / komoditas"),
            MatchPairItem("u71_s5_p2_m3_3", "快递", "kuàidì", "Pengiriman ekspres")
        )
    ),

    Exercise(
        id = "u71_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Barang / komoditas",
        sentenceWithBlank = "货 (________)",
        targetHanzi = "货",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "货"
    ),

    Exercise(
        id = "u71_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengiriman ekspres",
        sentenceWithBlank = "快递 (________)",
        targetHanzi = "快递",
        targetPinyin = "kuàidì",
        correctAnswer = "kuaidi",
        keyboardKeys = listOf("k", "u", "a", "i", "d", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "快递"
    ),

    Exercise(
        id = "u71_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 的 货 质量 很好。",
        targetPinyin = "Zhèjiā diàn de huò zhìliàng hěnhǎo.",
        targetTranslation = "Kualitas barang di toko ini sangat bagus.",
        correctAnswer = "Kualitas barang di toko ini sangat bagus.",
        audioToSpeak = "这家店的货质量很好。",
        options = listOf(
            "Kualitas barang di toko ini sangat bagus.",
            "Pelayan, tolong bayar tagihannya.",
            "Saya bayar tunai.",
            "Sekarang sedikit orang membawa uang tunai saat keluar."
        )
    ),

    Exercise(
        id = "u71_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我的 快递 明天 就 能 到。",
        targetPinyin = "Wǒde kuàidì míngtiān jiù néng dào.",
        targetTranslation = "Paket ekspres saya besok sudah bisa sampai.",
        correctAnswer = "Paket ekspres saya besok sudah bisa sampai.",
        illustrationRes = 0,
        audioToSpeak = "我的快递明天就能到。",
        options = listOf(
            "Paket ekspres saya besok sudah bisa sampai.",
            "Kualitas barang di toko ini sangat bagus.",
            "Ini terlalu menghabiskan waktu.",
            "Masukkan sedikit garam saja."
        )
    ),

    Exercise(
        id = "u71_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kualitas barang di toko ini sangat bagus.",
        targetHanzi = "这家 店 的 货 质量 很好。",
        targetPinyin = "Zhèjiā diàn de huò zhìliàng hěnhǎo.",
        wordChips = listOf("货:huò", "很好。:hěnhǎo.", "质量:zhìliàng", "的:de", "店:diàn", "这家:Zhèjiā"),
        correctAnswer = "这家,店,的,货,质量,很好。",
        illustrationRes = 0,
        audioToSpeak = "这家店的货质量很好。"
    ),

    Exercise(
        id = "u71_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paket ekspres saya besok sudah bisa sampai.",
        targetHanzi = "我的 快递 明天 就 能 到。",
        targetPinyin = "Wǒde kuàidì míngtiān jiù néng dào.",
        wordChips = listOf("到。:dào.", "能:néng", "快递:kuàidì", "我的:Wǒde", "明天:míngtiān", "就:jiù"),
        correctAnswer = "我的,快递,明天,就,能,到。",
        audioToSpeak = "我的快递明天就能到。"
    )
)
