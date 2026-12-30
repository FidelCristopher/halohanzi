package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage4Part1Exercises = listOf(
    Exercise(
        id = "u160_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢这个品牌。",
        targetPinyin = "Wǒ xǐhuan zhège pǐnpái.",
        targetTranslation = "Saya suka merek ini.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "喜欢:xǐhuan", "我:Wǒ", "品牌。:pǐnpái."),
        correctAnswer = "我,喜欢,这个,品牌。",
        audioToSpeak = "我喜欢这个品牌。"
    ),
    Exercise(
        id = "u160_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电商发展很快。",
        targetPinyin = "Diànshāng fāzhǎn hěn kuài.",
        targetTranslation = "E-dagang berkembang sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("发展:fāzhǎn", "很:hěn", "电商:Diànshāng", "快。:kuài."),
        correctAnswer = "电商,发展,很,快。",
        audioToSpeak = "电商发展很快。"
    ),
    Exercise(
        id = "u160_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢这个品牌。",
        targetPinyin = "Wǒ xǐhuan zhège pǐnpái.",
        targetTranslation = "Saya suka merek ini.",
        sentenceWithBlank = "____ 喜欢 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "品牌。:pǐnpái.", "这个:zhège", "喜欢:xǐhuan"),
        correctAnswer = "我,品牌。",
        audioToSpeak = "我喜欢这个品牌。"
    ),
    Exercise(
        id = "u160_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电商发展很快。",
        targetPinyin = "Diànshāng fāzhǎn hěn kuài.",
        targetTranslation = "E-dagang berkembang sangat cepat.",
        sentenceWithBlank = "____ 发展 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电商:Diànshāng", "快。:kuài.", "发展:fāzhǎn", "很:hěn"),
        correctAnswer = "电商,快。",
        audioToSpeak = "电商发展很快。"
    ),
    Exercise(
        id = "u160_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品牌",
        targetPinyin = "pǐnpái",
        targetTranslation = "Merek",
        correctAnswer = "Merek",
        audioToSpeak = "品牌",
        pictureOptions = listOf(
            PictureOption("u160_s4_p1_opt1_1", "Merek", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u160_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u160_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        targetTranslation = "Merek terkenal",
        correctAnswer = "Merek terkenal",
        audioToSpeak = "名牌",
        pictureOptions = listOf(
            PictureOption("u160_s4_p1_opt2_1", "Merek terkenal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u160_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u160_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电商",
        targetPinyin = "diànshāng",
        targetTranslation = "E-dagang / niaga daring",
        correctAnswer = "E-dagang / niaga daring",
        audioToSpeak = "电商",
        pictureOptions = listOf(
            PictureOption("u160_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s4_p1_q3_pc1_opt3", "E-dagang / niaga daring", "", R.drawable.art_weather_sunny, true),
            PictureOption("u160_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u160_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s4_p1_m3_1", "品牌", "pǐnpái", "Merek"),
            MatchPairItem("u160_s4_p1_m3_2", "名牌", "míngpái", "Merek terkenal"),
            MatchPairItem("u160_s4_p1_m3_3", "电商", "diànshāng", "E-dagang / niaga daring")
        )
    ),

    Exercise(
        id = "u160_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merek",
        sentenceWithBlank = "品牌 (________)",
        targetHanzi = "品牌",
        targetPinyin = "pǐnpái",
        correctAnswer = "pinpai",
        keyboardKeys = listOf("p", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "品牌"
    ),

    Exercise(
        id = "u160_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merek terkenal",
        sentenceWithBlank = "名牌 (________)",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        correctAnswer = "mingpai",
        keyboardKeys = listOf("m", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名牌"
    ),

    Exercise(
        id = "u160_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 这个 品牌。",
        targetPinyin = "Wǒ xǐhuan zhège pǐnpái.",
        targetTranslation = "Saya suka merek ini.",
        correctAnswer = "Saya suka merek ini.",
        audioToSpeak = "我喜欢这个品牌。",
        options = listOf(
            "Saya suka merek ini.",
            "Saya merekomendasikan buku ini.",
            "Tolong rekomendasikan tempat yang bagus untuk saya.",
            "Perusahaan sedang gencar mempromosikan produk baru."
        )
    ),

    Exercise(
        id = "u160_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电商 发展 很 快。",
        targetPinyin = "Diànshāng fāzhǎn hěn kuài.",
        targetTranslation = "E-dagang berkembang sangat cepat.",
        correctAnswer = "E-dagang berkembang sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "电商发展很快。",
        options = listOf(
            "E-dagang berkembang sangat cepat.",
            "Sekarang banyak orang belanja di e-dagang.",
            "Dia adalah klien penting.",
            "Malam hari pergi jalan-jalan ke pasar malam."
        )
    ),

    Exercise(
        id = "u160_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka merek ini.",
        targetHanzi = "我 喜欢 这个 品牌。",
        targetPinyin = "Wǒ xǐhuan zhège pǐnpái.",
        wordChips = listOf("这个:zhège", "喜欢:xǐhuan", "我:Wǒ", "品牌。:pǐnpái."),
        correctAnswer = "我,喜欢,这个,品牌。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢这个品牌。"
    ),

    Exercise(
        id = "u160_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "E-dagang berkembang sangat cepat.",
        targetHanzi = "电商 发展 很 快。",
        targetPinyin = "Diànshāng fāzhǎn hěn kuài.",
        wordChips = listOf("发展:fāzhǎn", "很:hěn", "电商:Diànshāng", "快。:kuài."),
        correctAnswer = "电商,发展,很,快。",
        audioToSpeak = "电商发展很快。"
    )
)

val bab160Stage4Part2Exercises = listOf(
    Exercise(
        id = "u160_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        targetTranslation = "Merek terkenal",
        correctAnswer = "Merek terkenal",
        audioToSpeak = "名牌",
        pictureOptions = listOf(
            PictureOption("u160_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u160_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s4_p2_opt1_1", "Merek terkenal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u160_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电商",
        targetPinyin = "diànshāng",
        targetTranslation = "E-dagang / niaga daring",
        correctAnswer = "E-dagang / niaga daring",
        audioToSpeak = "电商",
        pictureOptions = listOf(
            PictureOption("u160_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u160_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s4_p2_opt2_1", "E-dagang / niaga daring", "", R.drawable.art_weather_sunny, true),
            PictureOption("u160_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u160_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品牌",
        targetPinyin = "pǐnpái",
        targetTranslation = "Merek",
        correctAnswer = "Merek",
        audioToSpeak = "品牌",
        pictureOptions = listOf(
            PictureOption("u160_s4_p2_q3_pc1_opt3", "Merek", "", R.drawable.art_eval_trophy, true),
            PictureOption("u160_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u160_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u160_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s4_p2_m3_1", "品牌", "pǐnpái", "Merek"),
            MatchPairItem("u160_s4_p2_m3_2", "名牌", "míngpái", "Merek terkenal"),
            MatchPairItem("u160_s4_p2_m3_3", "电商", "diànshāng", "E-dagang / niaga daring")
        )
    ),

    Exercise(
        id = "u160_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merek terkenal",
        sentenceWithBlank = "名牌 (________)",
        targetHanzi = "名牌",
        targetPinyin = "míngpái",
        correctAnswer = "mingpai",
        keyboardKeys = listOf("m", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名牌"
    ),

    Exercise(
        id = "u160_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "E-dagang / niaga daring",
        sentenceWithBlank = "电商 (________)",
        targetHanzi = "电商",
        targetPinyin = "diànshāng",
        correctAnswer = "dianshang",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "电商"
    ),

    Exercise(
        id = "u160_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 买 了 一件 名牌 衣服。",
        targetPinyin = "Tā mǎi le yíjiàn míngpái yīfu.",
        targetTranslation = "Dia membeli sehelai baju merek terkenal.",
        correctAnswer = "Dia membeli sehelai baju merek terkenal.",
        audioToSpeak = "他买了一件名牌衣服。",
        options = listOf(
            "Dia membeli sehelai baju merek terkenal.",
            "Tolong rekomendasikan tempat yang bagus untuk saya.",
            "Perusahaan sedang gencar mempromosikan produk baru.",
            "Saya suka merek ini."
        )
    ),

    Exercise(
        id = "u160_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 很多 人在 电商 买 东西。",
        targetPinyin = "Xiànzài hěnduō rénzài diànshāng mǎi dōngxi.",
        targetTranslation = "Sekarang banyak orang belanja di e-dagang.",
        correctAnswer = "Sekarang banyak orang belanja di e-dagang.",
        illustrationRes = 0,
        audioToSpeak = "现在很多人在电商买东西。",
        options = listOf(
            "Sekarang banyak orang belanja di e-dagang.",
            "Dia adalah klien penting.",
            "Malam hari pergi jalan-jalan ke pasar malam.",
            "Jika ada masalah bisa menghubungi layanan pelanggan daring."
        )
    ),

    Exercise(
        id = "u160_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membeli sehelai baju merek terkenal.",
        targetHanzi = "他 买 了 一件 名牌 衣服。",
        targetPinyin = "Tā mǎi le yíjiàn míngpái yīfu.",
        wordChips = listOf("名牌:míngpái", "了:le", "一件:yíjiàn", "他:Tā", "买:mǎi", "衣服。:yīfu."),
        correctAnswer = "他,买,了,一件,名牌,衣服。",
        illustrationRes = 0,
        audioToSpeak = "他买了一件名牌衣服。"
    ),

    Exercise(
        id = "u160_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang banyak orang belanja di e-dagang.",
        targetHanzi = "现在 很多 人在 电商 买 东西。",
        targetPinyin = "Xiànzài hěnduō rénzài diànshāng mǎi dōngxi.",
        wordChips = listOf("很多:hěnduō", "电商:diànshāng", "东西。:dōngxi.", "现在:Xiànzài", "买:mǎi", "人在:rénzài"),
        correctAnswer = "现在,很多,人在,电商,买,东西。",
        audioToSpeak = "现在很多人在电商买东西。"
    )
)
