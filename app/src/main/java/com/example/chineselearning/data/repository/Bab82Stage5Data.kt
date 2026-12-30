package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage5Part1Exercises = listOf(
    Exercise(
        id = "u82_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里可以停车吗？",
        targetPinyin = "Zhèlǐ kěyǐ tíngchē ma?",
        targetTranslation = "Apakah di sini boleh parkir?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吗？:ma?", "可以:kěyǐ", "这里:Zhèlǐ", "停车:tíngchē"),
        correctAnswer = "这里,可以,停车,吗？",
        audioToSpeak = "这里可以停车吗？"
    ),
    Exercise(
        id = "u82_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有一个停车场。",
        targetPinyin = "Qiánmiàn yǒu yígè tíngchēchǎng.",
        targetTranslation = "Di depan ada sebuah area parkir.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("前面:Qiánmiàn", "一个:yígè", "停车场。:tíngchēchǎng.", "有:yǒu"),
        correctAnswer = "前面,有,一个,停车场。",
        audioToSpeak = "前面有一个停车场。"
    ),
    Exercise(
        id = "u82_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里可以停车吗？",
        targetPinyin = "Zhèlǐ kěyǐ tíngchē ma?",
        targetTranslation = "Apakah di sini boleh parkir?",
        sentenceWithBlank = "____ 可以 停车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "吗？:ma?", "可以:kěyǐ", "停车:tíngchē"),
        correctAnswer = "这里,吗？",
        audioToSpeak = "这里可以停车吗？"
    ),
    Exercise(
        id = "u82_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有一个停车场。",
        targetPinyin = "Qiánmiàn yǒu yígè tíngchēchǎng.",
        targetTranslation = "Di depan ada sebuah area parkir.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "停车场。:tíngchēchǎng.", "一个:yígè", "有:yǒu"),
        correctAnswer = "前面,停车场。",
        audioToSpeak = "前面有一个停车场。"
    ),
    Exercise(
        id = "u82_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车",
        targetPinyin = "tíngchē",
        targetTranslation = "Memarkir kendaraan",
        correctAnswer = "Memarkir kendaraan",
        audioToSpeak = "停车",
        pictureOptions = listOf(
            PictureOption("u82_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u82_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s5_p1_opt1_1", "Memarkir kendaraan", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u82_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        targetTranslation = "Tempat parkir",
        correctAnswer = "Tempat parkir",
        audioToSpeak = "车位",
        pictureOptions = listOf(
            PictureOption("u82_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u82_s5_p1_opt2_1", "Tempat parkir", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u82_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u82_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车场",
        targetPinyin = "tíngchēchǎng",
        targetTranslation = "Area parkir",
        correctAnswer = "Area parkir",
        audioToSpeak = "停车场",
        pictureOptions = listOf(
            PictureOption("u82_s5_p1_q3_pc1_opt4", "Area parkir", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s5_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u82_s5_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u82_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p1_m3_1", "停车", "tíngchē", "Memarkir kendaraan"),
            MatchPairItem("u82_s5_p1_m3_2", "车位", "chēwèi", "Tempat parkir"),
            MatchPairItem("u82_s5_p1_m3_3", "停车场", "tíngchēchǎng", "Area parkir")
        )
    ),

    Exercise(
        id = "u82_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memarkir kendaraan",
        sentenceWithBlank = "停车 (________)",
        targetHanzi = "停车",
        targetPinyin = "tíngchē",
        correctAnswer = "tingche",
        keyboardKeys = listOf("t", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "l"),
        audioToSpeak = "停车"
    ),

    Exercise(
        id = "u82_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tempat parkir",
        sentenceWithBlank = "车位 (________)",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        correctAnswer = "chewei",
        keyboardKeys = listOf("c", "h", "e", "w", "i", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "车位"
    ),

    Exercise(
        id = "u82_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 可以 停车 吗？",
        targetPinyin = "Zhèlǐ kěyǐ tíngchē ma?",
        targetTranslation = "Apakah di sini boleh parkir?",
        correctAnswer = "Apakah di sini boleh parkir?",
        audioToSpeak = "这里可以停车吗？",
        options = listOf(
            "Apakah di sini boleh parkir?",
            "Sekarang makin banyak orang membeli kendaraan listrik.",
            "Kecepatan kereta sangat tinggi.",
            "Tolong pelan-pelan, kurangi kecepatan kendaraan."
        )
    ),

    Exercise(
        id = "u82_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 有 一个 停车场。",
        targetPinyin = "Qiánmiàn yǒu yígè tíngchēchǎng.",
        targetTranslation = "Di depan ada sebuah area parkir.",
        correctAnswer = "Di depan ada sebuah area parkir.",
        illustrationRes = 0,
        audioToSpeak = "前面有一个停车场。",
        options = listOf(
            "Di depan ada sebuah area parkir.",
            "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
            "Silakan kendarai mobil ke area parkir bawah tanah.",
            "Hujannya akhirnya berhenti."
        )
    ),

    Exercise(
        id = "u82_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah di sini boleh parkir?",
        targetHanzi = "这里 可以 停车 吗？",
        targetPinyin = "Zhèlǐ kěyǐ tíngchē ma?",
        wordChips = listOf("吗？:ma?", "可以:kěyǐ", "这里:Zhèlǐ", "停车:tíngchē"),
        correctAnswer = "这里,可以,停车,吗？",
        illustrationRes = 0,
        audioToSpeak = "这里可以停车吗？"
    ),

    Exercise(
        id = "u82_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan ada sebuah area parkir.",
        targetHanzi = "前面 有 一个 停车场。",
        targetPinyin = "Qiánmiàn yǒu yígè tíngchēchǎng.",
        wordChips = listOf("前面:Qiánmiàn", "一个:yígè", "停车场。:tíngchēchǎng.", "有:yǒu"),
        correctAnswer = "前面,有,一个,停车场。",
        audioToSpeak = "前面有一个停车场。"
    )
)

val bab82Stage5Part2Exercises = listOf(
    Exercise(
        id = "u82_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        targetTranslation = "Tempat parkir",
        correctAnswer = "Tempat parkir",
        audioToSpeak = "车位",
        pictureOptions = listOf(
            PictureOption("u82_s5_p2_opt1_1", "Tempat parkir", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u82_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u82_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车场",
        targetPinyin = "tíngchēchǎng",
        targetTranslation = "Area parkir",
        correctAnswer = "Area parkir",
        audioToSpeak = "停车场",
        pictureOptions = listOf(
            PictureOption("u82_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u82_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u82_s5_p2_opt2_1", "Area parkir", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u82_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车",
        targetPinyin = "tíngchē",
        targetTranslation = "Memarkir kendaraan",
        correctAnswer = "Memarkir kendaraan",
        audioToSpeak = "停车",
        pictureOptions = listOf(
            PictureOption("u82_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u82_s5_p2_q3_pc1_opt4", "Memarkir kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u82_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s5_p2_m3_1", "停车", "tíngchē", "Memarkir kendaraan"),
            MatchPairItem("u82_s5_p2_m3_2", "车位", "chēwèi", "Tempat parkir"),
            MatchPairItem("u82_s5_p2_m3_3", "停车场", "tíngchēchǎng", "Area parkir")
        )
    ),

    Exercise(
        id = "u82_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tempat parkir",
        sentenceWithBlank = "车位 (________)",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        correctAnswer = "chewei",
        keyboardKeys = listOf("c", "h", "e", "w", "i", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "车位"
    ),

    Exercise(
        id = "u82_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Area parkir",
        sentenceWithBlank = "停车场 (________)",
        targetHanzi = "停车场",
        targetPinyin = "tíngchēchǎng",
        correctAnswer = "tingchechang",
        keyboardKeys = listOf("t", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "l"),
        audioToSpeak = "停车场"
    ),

    Exercise(
        id = "u82_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 商场 的 车位 很 难找。",
        targetPinyin = "Zhōumò shāngchǎng de chēwèi hěn nánzhǎo.",
        targetTranslation = "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
        correctAnswer = "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
        audioToSpeak = "周末商场的车位很难找。",
        options = listOf(
            "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
            "Kecepatan kereta sangat tinggi.",
            "Tolong pelan-pelan, kurangi kecepatan kendaraan.",
            "Di jalan tol tidak boleh berhenti parkir."
        )
    ),

    Exercise(
        id = "u82_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 车 开到 地下 停车场。",
        targetPinyin = "Qǐng bǎ chē kāidào dìxià tíngchēchǎng.",
        targetTranslation = "Silakan kendarai mobil ke area parkir bawah tanah.",
        correctAnswer = "Silakan kendarai mobil ke area parkir bawah tanah.",
        illustrationRes = 0,
        audioToSpeak = "请把车开到地下停车场。",
        options = listOf(
            "Silakan kendarai mobil ke area parkir bawah tanah.",
            "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
            "Hujannya akhirnya berhenti.",
            "Tolong berhenti berbicara."
        )
    ),

    Exercise(
        id = "u82_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.",
        targetHanzi = "周末 商场 的 车位 很 难找。",
        targetPinyin = "Zhōumò shāngchǎng de chēwèi hěn nánzhǎo.",
        wordChips = listOf("商场:shāngchǎng", "的:de", "很:hěn", "周末:Zhōumò", "难找。:nánzhǎo.", "车位:chēwèi"),
        correctAnswer = "周末,商场,的,车位,很,难找。",
        illustrationRes = 0,
        audioToSpeak = "周末商场的车位很难找。"
    ),

    Exercise(
        id = "u82_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan kendarai mobil ke area parkir bawah tanah.",
        targetHanzi = "请 把 车 开到 地下 停车场。",
        targetPinyin = "Qǐng bǎ chē kāidào dìxià tíngchēchǎng.",
        wordChips = listOf("请:Qǐng", "开到:kāidào", "地下:dìxià", "车:chē", "停车场。:tíngchēchǎng.", "把:bǎ"),
        correctAnswer = "请,把,车,开到,地下,停车场。",
        audioToSpeak = "请把车开到地下停车场。"
    )
)
