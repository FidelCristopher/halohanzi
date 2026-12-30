package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage3Part1Exercises = listOf(
    Exercise(
        id = "u150_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请认真思考一下。",
        targetPinyin = "Qǐng rènzhēn sīkǎo yíxià.",
        targetTranslation = "Tolong pikirkan dengan serius sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("思考:sīkǎo", "一下。:yíxià.", "认真:rènzhēn", "请:Qǐng"),
        correctAnswer = "请,认真,思考,一下。",
        audioToSpeak = "请认真思考一下。"
    ),
    Exercise(
        id = "u150_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的思维很敏捷。",
        targetPinyin = "Tā de sīwéi hěn mǐnjié.",
        targetTranslation = "Pola pikirnya sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "他:Tā", "的:de", "敏捷。:mǐnjié.", "思维:sīwéi"),
        correctAnswer = "他,的,思维,很,敏捷。",
        audioToSpeak = "他的思维很敏捷。"
    ),
    Exercise(
        id = "u150_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请认真思考一下。",
        targetPinyin = "Qǐng rènzhēn sīkǎo yíxià.",
        targetTranslation = "Tolong pikirkan dengan serius sebentar.",
        sentenceWithBlank = "____ 认真 思考 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yíxià.", "思考:sīkǎo", "认真:rènzhēn"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请认真思考一下。"
    ),
    Exercise(
        id = "u150_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的思维很敏捷。",
        targetPinyin = "Tā de sīwéi hěn mǐnjié.",
        targetTranslation = "Pola pikirnya sangat cepat.",
        sentenceWithBlank = "____ 的 思维 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "敏捷。:mǐnjié.", "很:hěn", "的:de"),
        correctAnswer = "他,敏捷。",
        audioToSpeak = "他的思维很敏捷。"
    ),
    Exercise(
        id = "u150_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思考",
        targetPinyin = "sīkǎo",
        targetTranslation = "Berpikir mendalam",
        correctAnswer = "Berpikir mendalam",
        audioToSpeak = "思考",
        pictureOptions = listOf(
            PictureOption("u150_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s3_p1_opt1_1", "Berpikir mendalam", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u150_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u150_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        targetTranslation = "Pola pikir / pemikiran",
        correctAnswer = "Pola pikir / pemikiran",
        audioToSpeak = "思维",
        pictureOptions = listOf(
            PictureOption("u150_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u150_s3_p1_opt2_1", "Pola pikir / pemikiran", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u150_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思想",
        targetPinyin = "sīxiǎng",
        targetTranslation = "Pikiran / gagasan",
        correctAnswer = "Pikiran / gagasan",
        audioToSpeak = "思想",
        pictureOptions = listOf(
            PictureOption("u150_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u150_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u150_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u150_s3_p1_q3_pc1_opt1", "Pikiran / gagasan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u150_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s3_p1_m3_1", "思考", "sīkǎo", "Berpikir mendalam"),
            MatchPairItem("u150_s3_p1_m3_2", "思维", "sīwéi", "Pola pikir / pemikiran"),
            MatchPairItem("u150_s3_p1_m3_3", "思想", "sīxiǎng", "Pikiran / gagasan")
        )
    ),

    Exercise(
        id = "u150_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpikir mendalam",
        sentenceWithBlank = "思考 (________)",
        targetHanzi = "思考",
        targetPinyin = "sīkǎo",
        correctAnswer = "sikao",
        keyboardKeys = listOf("s", "i", "k", "a", "o", "e", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "思考"
    ),

    Exercise(
        id = "u150_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola pikir / pemikiran",
        sentenceWithBlank = "思维 (________)",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        correctAnswer = "siwei",
        keyboardKeys = listOf("s", "i", "w", "e", "a", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "思维"
    ),

    Exercise(
        id = "u150_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 认真 思考 一下。",
        targetPinyin = "Qǐng rènzhēn sīkǎo yíxià.",
        targetTranslation = "Tolong pikirkan dengan serius sebentar.",
        correctAnswer = "Tolong pikirkan dengan serius sebentar.",
        audioToSpeak = "请认真思考一下。",
        options = listOf(
            "Tolong pikirkan dengan serius sebentar.",
            "Dia bertekad lulus pascasarjana tahun depan.",
            "Pola pikirnya sangat cepat.",
            "Kita harus membuka pikiran dan berani berinovasi."
        )
    ),

    Exercise(
        id = "u150_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 思维 很 敏捷。",
        targetPinyin = "Tā de sīwéi hěn mǐnjié.",
        targetTranslation = "Pola pikirnya sangat cepat.",
        correctAnswer = "Pola pikirnya sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "他的思维很敏捷。",
        options = listOf(
            "Pola pikirnya sangat cepat.",
            "Saya sangat merindukan keluarga.",
            "Di sini boleh duduk sesuka hati.",
            "Hasilnya lebih baik dari yang saya bayangkan."
        )
    ),

    Exercise(
        id = "u150_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pikirkan dengan serius sebentar.",
        targetHanzi = "请 认真 思考 一下。",
        targetPinyin = "Qǐng rènzhēn sīkǎo yíxià.",
        wordChips = listOf("思考:sīkǎo", "一下。:yíxià.", "认真:rènzhēn", "请:Qǐng"),
        correctAnswer = "请,认真,思考,一下。",
        illustrationRes = 0,
        audioToSpeak = "请认真思考一下。"
    ),

    Exercise(
        id = "u150_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola pikirnya sangat cepat.",
        targetHanzi = "他 的 思维 很 敏捷。",
        targetPinyin = "Tā de sīwéi hěn mǐnjié.",
        wordChips = listOf("很:hěn", "他:Tā", "的:de", "敏捷。:mǐnjié.", "思维:sīwéi"),
        correctAnswer = "他,的,思维,很,敏捷。",
        audioToSpeak = "他的思维很敏捷。"
    )
)

val bab150Stage3Part2Exercises = listOf(
    Exercise(
        id = "u150_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        targetTranslation = "Pola pikir / pemikiran",
        correctAnswer = "Pola pikir / pemikiran",
        audioToSpeak = "思维",
        pictureOptions = listOf(
            PictureOption("u150_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u150_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u150_s3_p2_opt1_1", "Pola pikir / pemikiran", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u150_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u150_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思想",
        targetPinyin = "sīxiǎng",
        targetTranslation = "Pikiran / gagasan",
        correctAnswer = "Pikiran / gagasan",
        audioToSpeak = "思想",
        pictureOptions = listOf(
            PictureOption("u150_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u150_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u150_s3_p2_opt2_1", "Pikiran / gagasan", "", R.drawable.art_edu_study, true),
            PictureOption("u150_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u150_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思考",
        targetPinyin = "sīkǎo",
        targetTranslation = "Berpikir mendalam",
        correctAnswer = "Berpikir mendalam",
        audioToSpeak = "思考",
        pictureOptions = listOf(
            PictureOption("u150_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s3_p2_q3_pc1_opt3", "Berpikir mendalam", "", R.drawable.art_expr_hmm_think, true)
        )
    ),
    Exercise(
        id = "u150_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s3_p2_m3_1", "思考", "sīkǎo", "Berpikir mendalam"),
            MatchPairItem("u150_s3_p2_m3_2", "思维", "sīwéi", "Pola pikir / pemikiran"),
            MatchPairItem("u150_s3_p2_m3_3", "思想", "sīxiǎng", "Pikiran / gagasan")
        )
    ),

    Exercise(
        id = "u150_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola pikir / pemikiran",
        sentenceWithBlank = "思维 (________)",
        targetHanzi = "思维",
        targetPinyin = "sīwéi",
        correctAnswer = "siwei",
        keyboardKeys = listOf("s", "i", "w", "e", "a", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "思维"
    ),

    Exercise(
        id = "u150_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pikiran / gagasan",
        sentenceWithBlank = "思想 (________)",
        targetHanzi = "思想",
        targetPinyin = "sīxiǎng",
        correctAnswer = "sixiang",
        keyboardKeys = listOf("s", "i", "x", "a", "n", "g", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "思想"
    ),

    Exercise(
        id = "u150_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 解放 思想， 勇于 创新。",
        targetPinyin = "Wǒmen yào jiěfàng sīxiǎng, yǒngyú chuàngxīn.",
        targetTranslation = "Kita harus membuka pikiran dan berani berinovasi.",
        correctAnswer = "Kita harus membuka pikiran dan berani berinovasi.",
        audioToSpeak = "我们要解放思想，勇于创新。",
        options = listOf(
            "Kita harus membuka pikiran dan berani berinovasi.",
            "Tolong pikirkan dengan serius sebentar.",
            "Pola pikirnya sangat cepat.",
            "Saat menghadapi masalah harus tenang berpikir."
        )
    ),

    Exercise(
        id = "u150_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "遇 事 要 多 冷静 思考。",
        targetPinyin = "Yù shì yào duō lěngjìng sīkǎo.",
        targetTranslation = "Saat menghadapi masalah harus tenang berpikir.",
        correctAnswer = "Saat menghadapi masalah harus tenang berpikir.",
        illustrationRes = 0,
        audioToSpeak = "遇事要多冷静思考。",
        options = listOf(
            "Saat menghadapi masalah harus tenang berpikir.",
            "Di sini boleh duduk sesuka hati.",
            "Hasilnya lebih baik dari yang saya bayangkan.",
            "Silakan pesan makanan favoritmu dengan santai."
        )
    ),

    Exercise(
        id = "u150_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus membuka pikiran dan berani berinovasi.",
        targetHanzi = "我们 要 解放 思想， 勇于 创新。",
        targetPinyin = "Wǒmen yào jiěfàng sīxiǎng, yǒngyú chuàngxīn.",
        wordChips = listOf("要:yào", "我们:Wǒmen", "解放:jiěfàng", "勇于:yǒngyú", "创新。:chuàngxīn.", "思想，:sīxiǎng,"),
        correctAnswer = "我们,要,解放,思想，,勇于,创新。",
        illustrationRes = 0,
        audioToSpeak = "我们要解放思想，勇于创新。"
    ),

    Exercise(
        id = "u150_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menghadapi masalah harus tenang berpikir.",
        targetHanzi = "遇 事 要 多 冷静 思考。",
        targetPinyin = "Yù shì yào duō lěngjìng sīkǎo.",
        wordChips = listOf("多:duō", "冷静:lěngjìng", "要:yào", "遇:Yù", "思考。:sīkǎo.", "事:shì"),
        correctAnswer = "遇,事,要,多,冷静,思考。",
        audioToSpeak = "遇事要多冷静思考。"
    )
)
