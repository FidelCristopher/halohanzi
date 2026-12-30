package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage4Part1Exercises = listOf(
    Exercise(
        id = "u80_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山上的空气很好。",
        targetPinyin = "Shānshàng de kōngqì hěn hǎo.",
        targetTranslation = "Udara di atas gunung sangat segar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "的:de", "山上:Shānshàng", "好。:hǎo.", "空气:kōngqì"),
        correctAnswer = "山上,的,空气,很,好。",
        audioToSpeak = "山上的空气很好。"
    ),
    Exercise(
        id = "u80_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的污染很严重。",
        targetPinyin = "Zhèlǐ de wūrǎn hěn yánzhòng.",
        targetTranslation = "Polusi di sini sangat parah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "很:hěn", "这里:Zhèlǐ", "严重。:yánzhòng.", "污染:wūrǎn"),
        correctAnswer = "这里,的,污染,很,严重。",
        audioToSpeak = "这里的污染很严重。"
    ),
    Exercise(
        id = "u80_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山上的空气很好。",
        targetPinyin = "Shānshàng de kōngqì hěn hǎo.",
        targetTranslation = "Udara di atas gunung sangat segar.",
        sentenceWithBlank = "____ 的 空气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山上:Shānshàng", "好。:hǎo.", "很:hěn", "的:de"),
        correctAnswer = "山上,好。",
        audioToSpeak = "山上的空气很好。"
    ),
    Exercise(
        id = "u80_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的污染很严重。",
        targetPinyin = "Zhèlǐ de wūrǎn hěn yánzhòng.",
        targetTranslation = "Polusi di sini sangat parah.",
        sentenceWithBlank = "____ 的 污染 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "严重。:yánzhòng.", "的:de", "很:hěn"),
        correctAnswer = "这里,严重。",
        audioToSpeak = "这里的污染很严重。"
    ),
    Exercise(
        id = "u80_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空气",
        targetPinyin = "kōngqì",
        targetTranslation = "Udara / atmosfer",
        correctAnswer = "Udara / atmosfer",
        audioToSpeak = "空气",
        pictureOptions = listOf(
            PictureOption("u80_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u80_s4_p1_opt1_1", "Udara / atmosfer", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u80_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气",
        targetPinyin = "qì",
        targetTranslation = "Udara / gas / marah",
        correctAnswer = "Udara / gas / marah",
        audioToSpeak = "气",
        pictureOptions = listOf(
            PictureOption("u80_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s4_p1_opt2_1", "Udara / gas / marah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u80_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u80_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "污染",
        targetPinyin = "wūrǎn",
        targetTranslation = "Polusi / mencemari",
        correctAnswer = "Polusi / mencemari",
        audioToSpeak = "污染",
        pictureOptions = listOf(
            PictureOption("u80_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u80_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s4_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s4_p1_q3_pc1_opt1", "Polusi / mencemari", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u80_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p1_m3_1", "空气", "kōngqì", "Udara / atmosfer"),
            MatchPairItem("u80_s4_p1_m3_2", "气", "qì", "Udara / gas / marah"),
            MatchPairItem("u80_s4_p1_m3_3", "污染", "wūrǎn", "Polusi / mencemari")
        )
    ),

    Exercise(
        id = "u80_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Udara / atmosfer",
        sentenceWithBlank = "空气 (________)",
        targetHanzi = "空气",
        targetPinyin = "kōngqì",
        correctAnswer = "kongqi",
        keyboardKeys = listOf("k", "o", "n", "g", "q", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "空气"
    ),

    Exercise(
        id = "u80_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Udara / gas / marah",
        sentenceWithBlank = "气 (________)",
        targetHanzi = "气",
        targetPinyin = "qì",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "气"
    ),

    Exercise(
        id = "u80_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山上 的 空气 很 好。",
        targetPinyin = "Shānshàng de kōngqì hěn hǎo.",
        targetTranslation = "Udara di atas gunung sangat segar.",
        correctAnswer = "Udara di atas gunung sangat segar.",
        audioToSpeak = "山上的空气很好。",
        options = listOf(
            "Udara di atas gunung sangat segar.",
            "Dia bisa memperbaiki komputer.",
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
            "Di depan sedang dibangun sebuah jalan baru."
        )
    ),

    Exercise(
        id = "u80_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 的 污染 很 严重。",
        targetPinyin = "Zhèlǐ de wūrǎn hěn yánzhòng.",
        targetTranslation = "Polusi di sini sangat parah.",
        correctAnswer = "Polusi di sini sangat parah.",
        illustrationRes = 0,
        audioToSpeak = "这里的污染很严重。",
        options = listOf(
            "Polusi di sini sangat parah.",
            "Kita harus mengurangi polusi udara.",
            "Kucing ada di bawah meja.",
            "Antara teman harus saling membantu."
        )
    ),

    Exercise(
        id = "u80_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara di atas gunung sangat segar.",
        targetHanzi = "山上 的 空气 很 好。",
        targetPinyin = "Shānshàng de kōngqì hěn hǎo.",
        wordChips = listOf("很:hěn", "的:de", "山上:Shānshàng", "好。:hǎo.", "空气:kōngqì"),
        correctAnswer = "山上,的,空气,很,好。",
        illustrationRes = 0,
        audioToSpeak = "山上的空气很好。"
    ),

    Exercise(
        id = "u80_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polusi di sini sangat parah.",
        targetHanzi = "这里 的 污染 很 严重。",
        targetPinyin = "Zhèlǐ de wūrǎn hěn yánzhòng.",
        wordChips = listOf("的:de", "很:hěn", "这里:Zhèlǐ", "严重。:yánzhòng.", "污染:wūrǎn"),
        correctAnswer = "这里,的,污染,很,严重。",
        audioToSpeak = "这里的污染很严重。"
    )
)

val bab80Stage4Part2Exercises = listOf(
    Exercise(
        id = "u80_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气",
        targetPinyin = "qì",
        targetTranslation = "Udara / gas / marah",
        correctAnswer = "Udara / gas / marah",
        audioToSpeak = "气",
        pictureOptions = listOf(
            PictureOption("u80_s4_p2_opt1_1", "Udara / gas / marah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u80_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "污染",
        targetPinyin = "wūrǎn",
        targetTranslation = "Polusi / mencemari",
        correctAnswer = "Polusi / mencemari",
        audioToSpeak = "污染",
        pictureOptions = listOf(
            PictureOption("u80_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u80_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s4_p2_opt2_1", "Polusi / mencemari", "", R.drawable.art_body_hair, true)
        )
    ),

    Exercise(
        id = "u80_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空气",
        targetPinyin = "kōngqì",
        targetTranslation = "Udara / atmosfer",
        correctAnswer = "Udara / atmosfer",
        audioToSpeak = "空气",
        pictureOptions = listOf(
            PictureOption("u80_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s4_p2_q3_pc1_opt3", "Udara / atmosfer", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u80_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s4_p2_m3_1", "空气", "kōngqì", "Udara / atmosfer"),
            MatchPairItem("u80_s4_p2_m3_2", "气", "qì", "Udara / gas / marah"),
            MatchPairItem("u80_s4_p2_m3_3", "污染", "wūrǎn", "Polusi / mencemari")
        )
    ),

    Exercise(
        id = "u80_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Udara / gas / marah",
        sentenceWithBlank = "气 (________)",
        targetHanzi = "气",
        targetPinyin = "qì",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "气"
    ),

    Exercise(
        id = "u80_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Polusi / mencemari",
        sentenceWithBlank = "污染 (________)",
        targetHanzi = "污染",
        targetPinyin = "wūrǎn",
        correctAnswer = "wuran",
        keyboardKeys = listOf("w", "u", "r", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "污染"
    ),

    Exercise(
        id = "u80_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 别 生 他 的 气。",
        targetPinyin = "Qǐng bié shēng tā de qì.",
        targetTranslation = "Tolong jangan marah padanya.",
        correctAnswer = "Tolong jangan marah padanya.",
        audioToSpeak = "请别生他的气。",
        options = listOf(
            "Tolong jangan marah padanya.",
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
            "Di depan sedang dibangun sebuah jalan baru.",
            "Udara di atas gunung sangat segar."
        )
    ),

    Exercise(
        id = "u80_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 减少 空气 污染。",
        targetPinyin = "Wǒmen yào jiǎnshǎo kōngqì wūrǎn.",
        targetTranslation = "Kita harus mengurangi polusi udara.",
        correctAnswer = "Kita harus mengurangi polusi udara.",
        illustrationRes = 0,
        audioToSpeak = "我们要减少空气污染。",
        options = listOf(
            "Kita harus mengurangi polusi udara.",
            "Kucing ada di bawah meja.",
            "Antara teman harus saling membantu.",
            "Suhu tahun ini lebih tinggi daripada tahun lalu."
        )
    ),

    Exercise(
        id = "u80_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jangan marah padanya.",
        targetHanzi = "请 别 生 他 的 气。",
        targetPinyin = "Qǐng bié shēng tā de qì.",
        wordChips = listOf("别:bié", "请:Qǐng", "的:de", "他:tā", "气。:qì.", "生:shēng"),
        correctAnswer = "请,别,生,他,的,气。",
        illustrationRes = 0,
        audioToSpeak = "请别生他的气。"
    ),

    Exercise(
        id = "u80_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus mengurangi polusi udara.",
        targetHanzi = "我们 要 减少 空气 污染。",
        targetPinyin = "Wǒmen yào jiǎnshǎo kōngqì wūrǎn.",
        wordChips = listOf("我们:Wǒmen", "污染。:wūrǎn.", "减少:jiǎnshǎo", "要:yào", "空气:kōngqì"),
        correctAnswer = "我们,要,减少,空气,污染。",
        audioToSpeak = "我们要减少空气污染。"
    )
)
