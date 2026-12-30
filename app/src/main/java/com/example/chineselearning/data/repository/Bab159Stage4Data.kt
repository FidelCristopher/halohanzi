package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage4Part1Exercises = listOf(
    Exercise(
        id = "u159_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个产品很好。",
        targetPinyin = "Zhège chǎnpǐn hěn hǎo.",
        targetTranslation = "Produk ini sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("产品:chǎnpǐn", "这个:Zhège", "好。:hǎo.", "很:hěn"),
        correctAnswer = "这个,产品,很,好。",
        audioToSpeak = "这个产品很好。"
    ),
    Exercise(
        id = "u159_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们提供优质服务。",
        targetPinyin = "Wǒmen tígōng yōuzhì fúwù.",
        targetTranslation = "Kami menyediakan layanan bermutu tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("优质:yōuzhì", "我们:Wǒmen", "提供:tígōng", "服务。:fúwù."),
        correctAnswer = "我们,提供,优质,服务。",
        audioToSpeak = "我们提供优质服务。"
    ),
    Exercise(
        id = "u159_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个产品很好。",
        targetPinyin = "Zhège chǎnpǐn hěn hǎo.",
        targetTranslation = "Produk ini sangat bagus.",
        sentenceWithBlank = "____ 产品 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "产品:chǎnpǐn", "很:hěn"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个产品很好。"
    ),
    Exercise(
        id = "u159_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们提供优质服务。",
        targetPinyin = "Wǒmen tígōng yōuzhì fúwù.",
        targetTranslation = "Kami menyediakan layanan bermutu tinggi.",
        sentenceWithBlank = "____ 提供 优质 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "服务。:fúwù.", "优质:yōuzhì", "提供:tígōng"),
        correctAnswer = "我们,服务。",
        audioToSpeak = "我们提供优质服务。"
    ),
    Exercise(
        id = "u159_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产品",
        targetPinyin = "chǎnpǐn",
        targetTranslation = "Produk",
        correctAnswer = "Produk",
        audioToSpeak = "产品",
        pictureOptions = listOf(
            PictureOption("u159_s4_p1_opt1_1", "Produk", "", R.drawable.art_calendar_clock, true),
            PictureOption("u159_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u159_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        targetTranslation = "Kualitas / mutu",
        correctAnswer = "Kualitas / mutu",
        audioToSpeak = "品质",
        pictureOptions = listOf(
            PictureOption("u159_s4_p1_opt2_1", "Kualitas / mutu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u159_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u159_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u159_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优质",
        targetPinyin = "yōuzhì",
        targetTranslation = "Bermutu tinggi",
        correctAnswer = "Bermutu tinggi",
        audioToSpeak = "优质",
        pictureOptions = listOf(
            PictureOption("u159_s4_p1_q3_pc1_opt3", "Bermutu tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u159_s4_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u159_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s4_p1_m3_1", "产品", "chǎnpǐn", "Produk"),
            MatchPairItem("u159_s4_p1_m3_2", "品质", "pǐnzhì", "Kualitas / mutu"),
            MatchPairItem("u159_s4_p1_m3_3", "优质", "yōuzhì", "Bermutu tinggi")
        )
    ),

    Exercise(
        id = "u159_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Produk",
        sentenceWithBlank = "产品 (________)",
        targetHanzi = "产品",
        targetPinyin = "chǎnpǐn",
        correctAnswer = "chanpin",
        keyboardKeys = listOf("c", "h", "a", "n", "p", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "产品"
    ),

    Exercise(
        id = "u159_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualitas / mutu",
        sentenceWithBlank = "品质 (________)",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        correctAnswer = "pinzhi",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "品质"
    ),

    Exercise(
        id = "u159_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 产品 很 好。",
        targetPinyin = "Zhège chǎnpǐn hěn hǎo.",
        targetTranslation = "Produk ini sangat bagus.",
        correctAnswer = "Produk ini sangat bagus.",
        audioToSpeak = "这个产品很好。",
        options = listOf(
            "Produk ini sangat bagus.",
            "Saya bisa membuat kue.",
            "Komputer ini buatan Tiongkok.",
            "Kakak perempuan membuat sendiri sebuah kartu."
        )
    ),

    Exercise(
        id = "u159_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 提供 优质 服务。",
        targetPinyin = "Wǒmen tígōng yōuzhì fúwù.",
        targetTranslation = "Kami menyediakan layanan bermutu tinggi.",
        correctAnswer = "Kami menyediakan layanan bermutu tinggi.",
        illustrationRes = 0,
        audioToSpeak = "我们提供优质服务。",
        options = listOf(
            "Kami menyediakan layanan bermutu tinggi.",
            "Semua orang suka membeli produk bermutu tinggi.",
            "Kami sudah menyusun rencana.",
            "Tolong atur waktu dengan baik."
        )
    ),

    Exercise(
        id = "u159_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk ini sangat bagus.",
        targetHanzi = "这个 产品 很 好。",
        targetPinyin = "Zhège chǎnpǐn hěn hǎo.",
        wordChips = listOf("产品:chǎnpǐn", "这个:Zhège", "好。:hǎo.", "很:hěn"),
        correctAnswer = "这个,产品,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这个产品很好。"
    ),

    Exercise(
        id = "u159_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menyediakan layanan bermutu tinggi.",
        targetHanzi = "我们 提供 优质 服务。",
        targetPinyin = "Wǒmen tígōng yōuzhì fúwù.",
        wordChips = listOf("优质:yōuzhì", "我们:Wǒmen", "提供:tígōng", "服务。:fúwù."),
        correctAnswer = "我们,提供,优质,服务。",
        audioToSpeak = "我们提供优质服务。"
    )
)

val bab159Stage4Part2Exercises = listOf(
    Exercise(
        id = "u159_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        targetTranslation = "Kualitas / mutu",
        correctAnswer = "Kualitas / mutu",
        audioToSpeak = "品质",
        pictureOptions = listOf(
            PictureOption("u159_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s4_p2_opt1_1", "Kualitas / mutu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u159_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u159_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u159_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优质",
        targetPinyin = "yōuzhì",
        targetTranslation = "Bermutu tinggi",
        correctAnswer = "Bermutu tinggi",
        audioToSpeak = "优质",
        pictureOptions = listOf(
            PictureOption("u159_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s4_p2_opt2_1", "Bermutu tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u159_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u159_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u159_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产品",
        targetPinyin = "chǎnpǐn",
        targetTranslation = "Produk",
        correctAnswer = "Produk",
        audioToSpeak = "产品",
        pictureOptions = listOf(
            PictureOption("u159_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s4_p2_q3_pc1_opt3", "Produk", "", R.drawable.art_calendar_clock, true),
            PictureOption("u159_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u159_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s4_p2_m3_1", "产品", "chǎnpǐn", "Produk"),
            MatchPairItem("u159_s4_p2_m3_2", "品质", "pǐnzhì", "Kualitas / mutu"),
            MatchPairItem("u159_s4_p2_m3_3", "优质", "yōuzhì", "Bermutu tinggi")
        )
    ),

    Exercise(
        id = "u159_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kualitas / mutu",
        sentenceWithBlank = "品质 (________)",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        correctAnswer = "pinzhi",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "品质"
    ),

    Exercise(
        id = "u159_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermutu tinggi",
        sentenceWithBlank = "优质 (________)",
        targetHanzi = "优质",
        targetPinyin = "yōuzhì",
        correctAnswer = "youzhi",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "i", "a", "e", "n", "g", "s", "t"),
        audioToSpeak = "优质"
    ),

    Exercise(
        id = "u159_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店的 产品 品质 很 好。",
        targetPinyin = "Zhèjiā diànde chǎnpǐn pǐnzhì hěn hǎo.",
        targetTranslation = "Kualitas produk toko ini sangat bagus.",
        correctAnswer = "Kualitas produk toko ini sangat bagus.",
        audioToSpeak = "这家店的产品品质很好。",
        options = listOf(
            "Kualitas produk toko ini sangat bagus.",
            "Komputer ini buatan Tiongkok.",
            "Kakak perempuan membuat sendiri sebuah kartu.",
            "Produk ini sangat bagus."
        )
    ),

    Exercise(
        id = "u159_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 喜欢 买 优质 产品。",
        targetPinyin = "Dàjiā dōu xǐhuan mǎi yōuzhì chǎnpǐn.",
        targetTranslation = "Semua orang suka membeli produk bermutu tinggi.",
        correctAnswer = "Semua orang suka membeli produk bermutu tinggi.",
        illustrationRes = 0,
        audioToSpeak = "大家都喜欢买优质产品。",
        options = listOf(
            "Semua orang suka membeli produk bermutu tinggi.",
            "Kami sudah menyusun rencana.",
            "Tolong atur waktu dengan baik.",
            "Setiap perusahaan punya aturannya sendiri."
        )
    ),

    Exercise(
        id = "u159_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kualitas produk toko ini sangat bagus.",
        targetHanzi = "这家 店的 产品 品质 很 好。",
        targetPinyin = "Zhèjiā diànde chǎnpǐn pǐnzhì hěn hǎo.",
        wordChips = listOf("很:hěn", "产品:chǎnpǐn", "品质:pǐnzhì", "好。:hǎo.", "店的:diànde", "这家:Zhèjiā"),
        correctAnswer = "这家,店的,产品,品质,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这家店的产品品质很好。"
    ),

    Exercise(
        id = "u159_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang suka membeli produk bermutu tinggi.",
        targetHanzi = "大家 都 喜欢 买 优质 产品。",
        targetPinyin = "Dàjiā dōu xǐhuan mǎi yōuzhì chǎnpǐn.",
        wordChips = listOf("优质:yōuzhì", "喜欢:xǐhuan", "大家:Dàjiā", "产品。:chǎnpǐn.", "都:dōu", "买:mǎi"),
        correctAnswer = "大家,都,喜欢,买,优质,产品。",
        audioToSpeak = "大家都喜欢买优质产品。"
    )
)
