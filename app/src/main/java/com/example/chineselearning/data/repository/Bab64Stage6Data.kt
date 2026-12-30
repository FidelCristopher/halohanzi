package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage6Part1Exercises = listOf(
    Exercise(
        id = "u64_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正在读硕士。",
        targetPinyin = "Tā zhèngzài dú shuòshì.",
        targetTranslation = "Dia sedang kuliah magister.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("硕士。:shuòshì.", "他:Tā", "正在:zhèngzài", "读:dú"),
        correctAnswer = "他,正在,读,硕士。",
        audioToSpeak = "他正在读硕士。"
    ),
    Exercise(
        id = "u64_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的听力进步了。",
        targetPinyin = "Wǒ de tīnglì jìnbù le.",
        targetTranslation = "Kemampuan menyimak saya meningkat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "我:Wǒ", "听力:tīnglì", "进步:jìnbù", "了。:le."),
        correctAnswer = "我,的,听力,进步,了。",
        audioToSpeak = "我的听力进步了。"
    ),
    Exercise(
        id = "u64_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正在读硕士。",
        targetPinyin = "Tā zhèngzài dú shuòshì.",
        targetTranslation = "Dia sedang kuliah magister.",
        sentenceWithBlank = "____ 正在 读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "硕士。:shuòshì.", "正在:zhèngzài", "读:dú"),
        correctAnswer = "他,硕士。",
        audioToSpeak = "他正在读硕士。"
    ),
    Exercise(
        id = "u64_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的听力进步了。",
        targetPinyin = "Wǒ de tīnglì jìnbù le.",
        targetTranslation = "Kemampuan menyimak saya meningkat.",
        sentenceWithBlank = "____ 的 听力 进步 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "的:de", "听力:tīnglì"),
        correctAnswer = "我,了。",
        audioToSpeak = "我的听力进步了。"
    ),
    Exercise(
        id = "u64_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硕士",
        targetPinyin = "shuòshì",
        targetTranslation = "Gelar magister (S2)",
        correctAnswer = "Gelar magister (S2)",
        audioToSpeak = "硕士",
        pictureOptions = listOf(
            PictureOption("u64_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u64_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s6_p1_opt1_1", "Gelar magister (S2)", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u64_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        targetTranslation = "Kemampuan menyimak",
        correctAnswer = "Kemampuan menyimak",
        audioToSpeak = "听力",
        pictureOptions = listOf(
            PictureOption("u64_s6_p1_opt2_1", "Kemampuan menyimak", "", R.drawable.art_body_ear, true),
            PictureOption("u64_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u64_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u64_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发送",
        targetPinyin = "fāsòng",
        targetTranslation = "Mengirim",
        correctAnswer = "Mengirim",
        audioToSpeak = "发送",
        pictureOptions = listOf(
            PictureOption("u64_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u64_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s6_p1_q3_pc1_opt3", "Mengirim", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u64_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s6_p1_m3_1", "硕士", "shuòshì", "Gelar magister (S2)"),
            MatchPairItem("u64_s6_p1_m3_2", "听力", "tīnglì", "Kemampuan menyimak"),
            MatchPairItem("u64_s6_p1_m3_3", "发送", "fāsòng", "Mengirim")
        )
    ),

    Exercise(
        id = "u64_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gelar magister (S2)",
        sentenceWithBlank = "硕士 (________)",
        targetHanzi = "硕士",
        targetPinyin = "shuòshì",
        correctAnswer = "shuoshi",
        keyboardKeys = listOf("s", "h", "u", "o", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "硕士"
    ),

    Exercise(
        id = "u64_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemampuan menyimak",
        sentenceWithBlank = "听力 (________)",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        correctAnswer = "tingli",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "m"),
        audioToSpeak = "听力"
    ),

    Exercise(
        id = "u64_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 正在 读 硕士。",
        targetPinyin = "Tā zhèngzài dú shuòshì.",
        targetTranslation = "Dia sedang kuliah magister.",
        correctAnswer = "Dia sedang kuliah magister.",
        audioToSpeak = "他正在读硕士。",
        options = listOf(
            "Dia sedang kuliah magister.",
            "Jangan takut gagal.",
            "Kita harus membentuk kebiasaan bangun pagi.",
            "Setelah gagal jangan menyerah, teruslah berusaha."
        )
    ),

    Exercise(
        id = "u64_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 的 听力 进步 了。",
        targetPinyin = "Wǒ de tīnglì jìnbù le.",
        targetTranslation = "Kemampuan menyimak saya meningkat.",
        correctAnswer = "Kemampuan menyimak saya meningkat.",
        illustrationRes = 0,
        audioToSpeak = "我的听力进步了。",
        options = listOf(
            "Kemampuan menyimak saya meningkat.",
            "Dia sedang kuliah magister.",
            "Saya sudah mengirim surel itu.",
            "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak."
        )
    ),

    Exercise(
        id = "u64_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang kuliah magister.",
        targetHanzi = "他 正在 读 硕士。",
        targetPinyin = "Tā zhèngzài dú shuòshì.",
        wordChips = listOf("硕士。:shuòshì.", "他:Tā", "正在:zhèngzài", "读:dú"),
        correctAnswer = "他,正在,读,硕士。",
        illustrationRes = 0,
        audioToSpeak = "他正在读硕士。"
    ),

    Exercise(
        id = "u64_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemampuan menyimak saya meningkat.",
        targetHanzi = "我 的 听力 进步 了。",
        targetPinyin = "Wǒ de tīnglì jìnbù le.",
        wordChips = listOf("的:de", "我:Wǒ", "听力:tīnglì", "进步:jìnbù", "了。:le."),
        correctAnswer = "我,的,听力,进步,了。",
        audioToSpeak = "我的听力进步了。"
    )
)

val bab64Stage6Part2Exercises = listOf(
    Exercise(
        id = "u64_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        targetTranslation = "Kemampuan menyimak",
        correctAnswer = "Kemampuan menyimak",
        audioToSpeak = "听力",
        pictureOptions = listOf(
            PictureOption("u64_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u64_s6_p2_opt1_1", "Kemampuan menyimak", "", R.drawable.art_body_ear, true),
            PictureOption("u64_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u64_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u64_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发送",
        targetPinyin = "fāsòng",
        targetTranslation = "Mengirim",
        correctAnswer = "Mengirim",
        audioToSpeak = "发送",
        pictureOptions = listOf(
            PictureOption("u64_s6_p2_opt2_1", "Mengirim", "", R.drawable.art_body_hair, true),
            PictureOption("u64_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u64_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硕士",
        targetPinyin = "shuòshì",
        targetTranslation = "Gelar magister (S2)",
        correctAnswer = "Gelar magister (S2)",
        audioToSpeak = "硕士",
        pictureOptions = listOf(
            PictureOption("u64_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s6_p2_q3_pc1_opt1", "Gelar magister (S2)", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u64_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u64_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s6_p2_m3_1", "硕士", "shuòshì", "Gelar magister (S2)"),
            MatchPairItem("u64_s6_p2_m3_2", "听力", "tīnglì", "Kemampuan menyimak"),
            MatchPairItem("u64_s6_p2_m3_3", "发送", "fāsòng", "Mengirim")
        )
    ),

    Exercise(
        id = "u64_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemampuan menyimak",
        sentenceWithBlank = "听力 (________)",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        correctAnswer = "tingli",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "m"),
        audioToSpeak = "听力"
    ),

    Exercise(
        id = "u64_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengirim",
        sentenceWithBlank = "发送 (________)",
        targetHanzi = "发送",
        targetPinyin = "fāsòng",
        correctAnswer = "fasong",
        keyboardKeys = listOf("f", "a", "s", "o", "n", "g", "e", "i", "u", "h", "t", "l"),
        audioToSpeak = "发送"
    ),

    Exercise(
        id = "u64_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 发送 了 那封 邮件。",
        targetPinyin = "Wǒ yǐjīng fāsòng le nàfēng yóujiàn.",
        targetTranslation = "Saya sudah mengirim surel itu.",
        correctAnswer = "Saya sudah mengirim surel itu.",
        audioToSpeak = "我已经发送了那封邮件。",
        options = listOf(
            "Saya sudah mengirim surel itu.",
            "Kita harus membentuk kebiasaan bangun pagi.",
            "Setelah gagal jangan menyerah, teruslah berusaha.",
            "Dia bisa kungfu Tiongkok."
        )
    ),

    Exercise(
        id = "u64_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 听 录音 可以 提高 听力。",
        targetPinyin = "Duō tīng lùyīn kěyǐ tígāo tīnglì.",
        targetTranslation = "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak.",
        correctAnswer = "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak.",
        illustrationRes = 0,
        audioToSpeak = "多听录音可以提高听力。",
        options = listOf(
            "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak.",
            "Kemampuan menyimak saya meningkat.",
            "Saya sudah mengirim surel itu.",
            "Saya sangat merindukan kampung halaman."
        )
    ),

    Exercise(
        id = "u64_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengirim surel itu.",
        targetHanzi = "我 已经 发送 了 那封 邮件。",
        targetPinyin = "Wǒ yǐjīng fāsòng le nàfēng yóujiàn.",
        wordChips = listOf("那封:nàfēng", "已经:yǐjīng", "发送:fāsòng", "邮件。:yóujiàn.", "了:le", "我:Wǒ"),
        correctAnswer = "我,已经,发送,了,那封,邮件。",
        illustrationRes = 0,
        audioToSpeak = "我已经发送了那封邮件。"
    ),

    Exercise(
        id = "u64_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak.",
        targetHanzi = "多 听 录音 可以 提高 听力。",
        targetPinyin = "Duō tīng lùyīn kěyǐ tígāo tīnglì.",
        wordChips = listOf("听力。:tīnglì.", "可以:kěyǐ", "提高:tígāo", "多:Duō", "听:tīng", "录音:lùyīn"),
        correctAnswer = "多,听,录音,可以,提高,听力。",
        audioToSpeak = "多听录音可以提高听力。"
    )
)
