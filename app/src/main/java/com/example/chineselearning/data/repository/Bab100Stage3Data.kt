package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage3Part1Exercises = listOf(
    Exercise(
        id = "u100_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是优秀学生。",
        targetPinyin = "Tā shì yōuxiù xuésheng.",
        targetTranslation = "Dia adalah siswa yang unggul.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("优秀:yōuxiù", "学生。:xuésheng.", "是:shì", "她:Tā"),
        correctAnswer = "她,是,优秀,学生。",
        audioToSpeak = "她是优秀学生。"
    ),
    Exercise(
        id = "u100_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个包真值！",
        targetPinyin = "Zhège bāo zhēn zhí!",
        targetTranslation = "Tas ini sungguh sepadan harganya!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "值！:zhí!", "包:bāo", "真:zhēn"),
        correctAnswer = "这个,包,真,值！",
        audioToSpeak = "这个包真值！"
    ),
    Exercise(
        id = "u100_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是优秀学生。",
        targetPinyin = "Tā shì yōuxiù xuésheng.",
        targetTranslation = "Dia adalah siswa yang unggul.",
        sentenceWithBlank = "____ 是 优秀 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "学生。:xuésheng.", "优秀:yōuxiù", "是:shì"),
        correctAnswer = "她,学生。",
        audioToSpeak = "她是优秀学生。"
    ),
    Exercise(
        id = "u100_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个包真值！",
        targetPinyin = "Zhège bāo zhēn zhí!",
        targetTranslation = "Tas ini sungguh sepadan harganya!",
        sentenceWithBlank = "____ 包 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "值！:zhí!", "包:bāo", "真:zhēn"),
        correctAnswer = "这个,值！",
        audioToSpeak = "这个包真值！"
    ),
    Exercise(
        id = "u100_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优点",
        targetPinyin = "yōudiǎn",
        targetTranslation = "Kelebihan / keunggulan",
        correctAnswer = "Kelebihan / keunggulan",
        audioToSpeak = "优点",
        pictureOptions = listOf(
            PictureOption("u100_s3_p1_opt1_1", "Kelebihan / keunggulan", "", R.drawable.art_time_clock, true),
            PictureOption("u100_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u100_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u100_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u100_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        targetTranslation = "Unggul / luar biasa",
        correctAnswer = "Unggul / luar biasa",
        audioToSpeak = "优秀",
        pictureOptions = listOf(
            PictureOption("u100_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u100_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s3_p1_opt2_1", "Unggul / luar biasa", "", R.drawable.art_expr_wow, true)
        )
    ),

    Exercise(
        id = "u100_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值",
        targetPinyin = "zhí",
        targetTranslation = "Bernilai / sepadan",
        correctAnswer = "Bernilai / sepadan",
        audioToSpeak = "值",
        pictureOptions = listOf(
            PictureOption("u100_s3_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u100_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s3_p1_q3_pc1_opt4", "Bernilai / sepadan", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u100_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p1_m3_1", "优点", "yōudiǎn", "Kelebihan / keunggulan"),
            MatchPairItem("u100_s3_p1_m3_2", "优秀", "yōuxiù", "Unggul / luar biasa"),
            MatchPairItem("u100_s3_p1_m3_3", "值", "zhí", "Bernilai / sepadan")
        )
    ),

    Exercise(
        id = "u100_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kelebihan / keunggulan",
        sentenceWithBlank = "优点 (________)",
        targetHanzi = "优点",
        targetPinyin = "yōudiǎn",
        correctAnswer = "youdian",
        keyboardKeys = listOf("y", "o", "u", "d", "i", "a", "n", "e", "g", "h", "s", "t"),
        audioToSpeak = "优点"
    ),

    Exercise(
        id = "u100_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Unggul / luar biasa",
        sentenceWithBlank = "优秀 (________)",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        correctAnswer = "youxiu",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "优秀"
    ),

    Exercise(
        id = "u100_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 优秀 学生。",
        targetPinyin = "Tā shì yōuxiù xuésheng.",
        targetTranslation = "Dia adalah siswa yang unggul.",
        correctAnswer = "Dia adalah siswa yang unggul.",
        audioToSpeak = "她是优秀学生。",
        options = listOf(
            "Dia adalah siswa yang unggul.",
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Tas ini sungguh sepadan harganya!",
            "Setiap orang memiliki kelebihannya masing-masing."
        )
    ),

    Exercise(
        id = "u100_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 包 真 值！",
        targetPinyin = "Zhège bāo zhēn zhí!",
        targetTranslation = "Tas ini sungguh sepadan harganya!",
        correctAnswer = "Tas ini sungguh sepadan harganya!",
        illustrationRes = 0,
        audioToSpeak = "这个包真值！",
        options = listOf(
            "Tas ini sungguh sepadan harganya!",
            "Koper ini sangat berat.",
            "Jam tanganmu sangat akurat.",
            "Di sini kekurangan air, semua harus berhemat."
        )
    ),

    Exercise(
        id = "u100_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah siswa yang unggul.",
        targetHanzi = "她 是 优秀 学生。",
        targetPinyin = "Tā shì yōuxiù xuésheng.",
        wordChips = listOf("优秀:yōuxiù", "学生。:xuésheng.", "是:shì", "她:Tā"),
        correctAnswer = "她,是,优秀,学生。",
        illustrationRes = 0,
        audioToSpeak = "她是优秀学生。"
    ),

    Exercise(
        id = "u100_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas ini sungguh sepadan harganya!",
        targetHanzi = "这个 包 真 值！",
        targetPinyin = "Zhège bāo zhēn zhí!",
        wordChips = listOf("这个:Zhège", "值！:zhí!", "包:bāo", "真:zhēn"),
        correctAnswer = "这个,包,真,值！",
        audioToSpeak = "这个包真值！"
    )
)

val bab100Stage3Part2Exercises = listOf(
    Exercise(
        id = "u100_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        targetTranslation = "Unggul / luar biasa",
        correctAnswer = "Unggul / luar biasa",
        audioToSpeak = "优秀",
        pictureOptions = listOf(
            PictureOption("u100_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u100_s3_p2_opt1_1", "Unggul / luar biasa", "", R.drawable.art_expr_wow, true),
            PictureOption("u100_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u100_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值",
        targetPinyin = "zhí",
        targetTranslation = "Bernilai / sepadan",
        correctAnswer = "Bernilai / sepadan",
        audioToSpeak = "值",
        pictureOptions = listOf(
            PictureOption("u100_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u100_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s3_p2_opt2_1", "Bernilai / sepadan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u100_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u100_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优点",
        targetPinyin = "yōudiǎn",
        targetTranslation = "Kelebihan / keunggulan",
        correctAnswer = "Kelebihan / keunggulan",
        audioToSpeak = "优点",
        pictureOptions = listOf(
            PictureOption("u100_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u100_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u100_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s3_p2_q3_pc1_opt4", "Kelebihan / keunggulan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u100_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p2_m3_1", "优点", "yōudiǎn", "Kelebihan / keunggulan"),
            MatchPairItem("u100_s3_p2_m3_2", "优秀", "yōuxiù", "Unggul / luar biasa"),
            MatchPairItem("u100_s3_p2_m3_3", "值", "zhí", "Bernilai / sepadan")
        )
    ),

    Exercise(
        id = "u100_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Unggul / luar biasa",
        sentenceWithBlank = "优秀 (________)",
        targetHanzi = "优秀",
        targetPinyin = "yōuxiù",
        correctAnswer = "youxiu",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "优秀"
    ),

    Exercise(
        id = "u100_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bernilai / sepadan",
        sentenceWithBlank = "值 (________)",
        targetHanzi = "值",
        targetPinyin = "zhí",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "值"
    ),

    Exercise(
        id = "u100_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 都 有 自己的 优点。",
        targetPinyin = "Měigèrén dōu yǒu zìjǐde yōudiǎn.",
        targetTranslation = "Setiap orang memiliki kelebihannya masing-masing.",
        correctAnswer = "Setiap orang memiliki kelebihannya masing-masing.",
        audioToSpeak = "每个人都有自己的优点。",
        options = listOf(
            "Setiap orang memiliki kelebihannya masing-masing.",
            "Dia adalah siswa yang unggul.",
            "Tas ini sungguh sepadan harganya!",
            "Buku ini sangat bagus, sepadan dengan harganya."
        )
    ),

    Exercise(
        id = "u100_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本书 很 好， 值 这个 钱。",
        targetPinyin = "Zhèběnshū hěn hǎo, zhí zhège qián.",
        targetTranslation = "Buku ini sangat bagus, sepadan dengan harganya.",
        correctAnswer = "Buku ini sangat bagus, sepadan dengan harganya.",
        illustrationRes = 0,
        audioToSpeak = "这本书很好，值这个钱。",
        options = listOf(
            "Buku ini sangat bagus, sepadan dengan harganya.",
            "Jam tanganmu sangat akurat.",
            "Di sini kekurangan air, semua harus berhemat.",
            "Tas sekolah terlalu berat, aku bantu ya."
        )
    ),

    Exercise(
        id = "u100_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kelebihannya masing-masing.",
        targetHanzi = "每个人 都 有 自己的 优点。",
        targetPinyin = "Měigèrén dōu yǒu zìjǐde yōudiǎn.",
        wordChips = listOf("优点。:yōudiǎn.", "有:yǒu", "每个人:Měigèrén", "自己的:zìjǐde", "都:dōu"),
        correctAnswer = "每个人,都,有,自己的,优点。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己的优点。"
    ),

    Exercise(
        id = "u100_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini sangat bagus, sepadan dengan harganya.",
        targetHanzi = "这本书 很 好， 值 这个 钱。",
        targetPinyin = "Zhèběnshū hěn hǎo, zhí zhège qián.",
        wordChips = listOf("好，:hǎo,", "这个:zhège", "这本书:Zhèběnshū", "钱。:qián.", "很:hěn", "值:zhí"),
        correctAnswer = "这本书,很,好，,值,这个,钱。",
        audioToSpeak = "这本书很好，值这个钱。"
    )
)
