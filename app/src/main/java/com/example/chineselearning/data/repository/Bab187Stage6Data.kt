package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage6Part1Exercises = listOf(
    Exercise(
        id = "u187_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我从来不曾忘记过那次约定",
        targetPinyin = "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng",
        targetTranslation = "Saya tidak pernah melupakan janji waktu itu.",
        dialogueSpeakerText = "听到好消息大家激动不已",
        dialogueSpeakerPinyin = "Tīngdào hǎo xiāoxi dàjiā jīdòng bùyǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("那:nà", "过:guo", "我:Wǒ", "不曾:bùcéng", "忘记:wàngjì", "次:cì", "从来:cónglái", "约定:yuēdìng"),
        correctAnswer = "我,从来,不曾,忘记,过,那,次,约定",
        audioToSpeak = "我从来不曾忘记过那次约定"
    ),
    Exercise(
        id = "u187_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听到好消息大家激动不已",
        targetPinyin = "Tīngdào hǎo xiāoxi dàjiā jīdòng bùyǐ",
        targetTranslation = "Mendengar kabar baik semua orang amat bersemangat.",
        dialogueSpeakerText = "我从来不曾忘记过那次约定",
        dialogueSpeakerPinyin = "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不已:bùyǐ", "激动:jīdòng", "听到:Tīngdào", "消息:xiāoxi", "大家:dàjiā", "好:hǎo"),
        correctAnswer = "听到,好,消息,大家,激动,不已",
        audioToSpeak = "听到好消息大家激动不已"
    ),
    Exercise(
        id = "u187_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我从来不曾忘记过那次约定",
        targetPinyin = "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng",
        targetTranslation = "Saya tidak pernah melupakan janji waktu itu.",
        sentenceWithBlank = "____ 从来 不曾 忘记 过 那 次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "约定:yuēdìng", "那:nà", "过:guo"),
        correctAnswer = "我,约定",
        audioToSpeak = "我从来不曾忘记过那次约定"
    ),
    Exercise(
        id = "u187_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听到好消息大家激动不已",
        targetPinyin = "Tīngdào hǎo xiāoxi dàjiā jīdòng bùyǐ",
        targetTranslation = "Mendengar kabar baik semua orang amat bersemangat.",
        sentenceWithBlank = "____ 好 消息 大家 激动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听到:Tīngdào", "不已:bùyǐ", "激动:jīdòng", "消息:xiāoxi"),
        correctAnswer = "听到,不已",
        audioToSpeak = "听到好消息大家激动不已"
    ),
    Exercise(
        id = "u187_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不曾",
        targetPinyin = "bùcéng",
        targetTranslation = "belum pernah",
        correctAnswer = "belum pernah",
        audioToSpeak = "不曾",
        pictureOptions = listOf(
            PictureOption("u187_s6_p1_opt1_1", "belum pernah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u187_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u187_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u187_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不已",
        targetPinyin = "bùyǐ",
        targetTranslation = "tiada henti / amat sangat",
        correctAnswer = "tiada henti / amat sangat",
        audioToSpeak = "不已",
        pictureOptions = listOf(
            PictureOption("u187_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s6_p1_opt2_1", "tiada henti / amat sangat", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u187_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不成",
        targetPinyin = "bùchéng",
        targetTranslation = "tidak berhasil / masa sih",
        correctAnswer = "tidak berhasil / masa sih",
        audioToSpeak = "不成",
        pictureOptions = listOf(
            PictureOption("u187_s6_p1_q3_pc1_opt3", "tidak berhasil / masa sih", "", R.drawable.art_eval_trophy, true),
            PictureOption("u187_s6_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s6_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u187_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s6_p1_m3_1", "不曾", "bùcéng", "belum pernah"),
            MatchPairItem("u187_s6_p1_m3_2", "不已", "bùyǐ", "tiada henti / amat sangat"),
            MatchPairItem("u187_s6_p1_m3_3", "不成", "bùchéng", "tidak berhasil / masa sih")
        )
    ),

    Exercise(
        id = "u187_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belum pernah",
        sentenceWithBlank = "不曾 (________)",
        targetHanzi = "不曾",
        targetPinyin = "bùcéng",
        correctAnswer = "buceng",
        keyboardKeys = listOf("b", "u", "c", "e", "n", "g", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "不曾"
    ),

    Exercise(
        id = "u187_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiada henti / amat sangat",
        sentenceWithBlank = "不已 (________)",
        targetHanzi = "不已",
        targetPinyin = "bùyǐ",
        correctAnswer = "buyi",
        keyboardKeys = listOf("b", "u", "y", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不已"
    ),

    Exercise(
        id = "u187_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从来 不曾 忘记 过 那 次 约定",
        targetPinyin = "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng",
        targetTranslation = "Saya tidak pernah melupakan janji waktu itu.",
        correctAnswer = "Saya tidak pernah melupakan janji waktu itu.",
        audioToSpeak = "我从来不曾忘记过那次约定",
        options = listOf(
            "Saya tidak pernah melupakan janji waktu itu.",
            "Kesulitan tidak bisa menghambat kita maju.",
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
            "Saya sama sekali tidak memedulikan hal-hal kecil ini."
        )
    ),

    Exercise(
        id = "u187_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听到 好 消息 大家 激动 不已",
        targetPinyin = "Tīngdào hǎo xiāoxi dàjiā jīdòng bùyǐ",
        targetTranslation = "Mendengar kabar baik semua orang amat bersemangat.",
        correctAnswer = "Mendengar kabar baik semua orang amat bersemangat.",
        illustrationRes = 0,
        audioToSpeak = "听到好消息大家激动不已",
        options = listOf(
            "Mendengar kabar baik semua orang amat bersemangat.",
            "Saya tidak pernah melupakan janji waktu itu.",
            "Urusan ini tampaknya tidak akan berhasil dilakukan.",
            "Dia memuji lukisan ini tiada henti."
        )
    ),

    Exercise(
        id = "u187_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak pernah melupakan janji waktu itu.",
        targetHanzi = "我 从来 不曾 忘记 过 那 次 约定",
        targetPinyin = "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng",
        wordChips = listOf("那:nà", "过:guo", "我:Wǒ", "不曾:bùcéng", "忘记:wàngjì", "次:cì", "从来:cónglái", "约定:yuēdìng"),
        correctAnswer = "我,从来,不曾,忘记,过,那,次,约定",
        illustrationRes = 0,
        audioToSpeak = "我从来不曾忘记过那次约定"
    ),

    Exercise(
        id = "u187_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar kabar baik semua orang amat bersemangat.",
        targetHanzi = "听到 好 消息 大家 激动 不已",
        targetPinyin = "Tīngdào hǎo xiāoxi dàjiā jīdòng bùyǐ",
        wordChips = listOf("不已:bùyǐ", "激动:jīdòng", "听到:Tīngdào", "消息:xiāoxi", "大家:dàjiā", "好:hǎo"),
        correctAnswer = "听到,好,消息,大家,激动,不已",
        audioToSpeak = "听到好消息大家激动不已"
    )
)

val bab187Stage6Part2Exercises = listOf(
    Exercise(
        id = "u187_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不已",
        targetPinyin = "bùyǐ",
        targetTranslation = "tiada henti / amat sangat",
        correctAnswer = "tiada henti / amat sangat",
        audioToSpeak = "不已",
        pictureOptions = listOf(
            PictureOption("u187_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u187_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u187_s6_p2_opt1_1", "tiada henti / amat sangat", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u187_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不成",
        targetPinyin = "bùchéng",
        targetTranslation = "tidak berhasil / masa sih",
        correctAnswer = "tidak berhasil / masa sih",
        audioToSpeak = "不成",
        pictureOptions = listOf(
            PictureOption("u187_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u187_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s6_p2_opt2_1", "tidak berhasil / masa sih", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u187_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不曾",
        targetPinyin = "bùcéng",
        targetTranslation = "belum pernah",
        correctAnswer = "belum pernah",
        audioToSpeak = "不曾",
        pictureOptions = listOf(
            PictureOption("u187_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u187_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u187_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s6_p2_q3_pc1_opt4", "belum pernah", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u187_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s6_p2_m3_1", "不曾", "bùcéng", "belum pernah"),
            MatchPairItem("u187_s6_p2_m3_2", "不已", "bùyǐ", "tiada henti / amat sangat"),
            MatchPairItem("u187_s6_p2_m3_3", "不成", "bùchéng", "tidak berhasil / masa sih")
        )
    ),

    Exercise(
        id = "u187_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiada henti / amat sangat",
        sentenceWithBlank = "不已 (________)",
        targetHanzi = "不已",
        targetPinyin = "bùyǐ",
        correctAnswer = "buyi",
        keyboardKeys = listOf("b", "u", "y", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不已"
    ),

    Exercise(
        id = "u187_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak berhasil / masa sih",
        sentenceWithBlank = "不成 (________)",
        targetHanzi = "不成",
        targetPinyin = "bùchéng",
        correctAnswer = "bucheng",
        keyboardKeys = listOf("b", "u", "c", "h", "e", "n", "g", "a", "i", "o", "s", "t"),
        audioToSpeak = "不成"
    ),

    Exercise(
        id = "u187_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 事 看来 是 办 不成 了",
        targetPinyin = "Zhè jiàn shì kànlái shì bàn bùchéng le",
        targetTranslation = "Urusan ini tampaknya tidak akan berhasil dilakukan.",
        correctAnswer = "Urusan ini tampaknya tidak akan berhasil dilakukan.",
        audioToSpeak = "这件事看来是办不成了",
        options = listOf(
            "Urusan ini tampaknya tidak akan berhasil dilakukan.",
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
            "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
            "Di dalam perpustakaan dilarang berbicara keras."
        )
    ),

    Exercise(
        id = "u187_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 对 这 幅 画 赞叹 不已",
        targetPinyin = "Tā duì zhè fú huà zàntàn bùyǐ",
        targetTranslation = "Dia memuji lukisan ini tiada henti.",
        correctAnswer = "Dia memuji lukisan ini tiada henti.",
        illustrationRes = 0,
        audioToSpeak = "他对这幅画赞叹不已",
        options = listOf(
            "Dia memuji lukisan ini tiada henti.",
            "Mendengar kabar baik semua orang amat bersemangat.",
            "Urusan ini tampaknya tidak akan berhasil dilakukan.",
            "Dia menyetujui permintaan itu tanpa ragu sedikit pun."
        )
    ),

    Exercise(
        id = "u187_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Urusan ini tampaknya tidak akan berhasil dilakukan.",
        targetHanzi = "这 件 事 看来 是 办 不成 了",
        targetPinyin = "Zhè jiàn shì kànlái shì bàn bùchéng le",
        wordChips = listOf("是:shì", "看来:kànlái", "了:le", "办:bàn", "件:jiàn", "这:Zhè", "事:shì", "不成:bùchéng"),
        correctAnswer = "这,件,事,看来,是,办,不成,了",
        illustrationRes = 0,
        audioToSpeak = "这件事看来是办不成了"
    ),

    Exercise(
        id = "u187_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memuji lukisan ini tiada henti.",
        targetHanzi = "他 对 这 幅 画 赞叹 不已",
        targetPinyin = "Tā duì zhè fú huà zàntàn bùyǐ",
        wordChips = listOf("幅:fú", "画:huà", "不已:bùyǐ", "他:Tā", "这:zhè", "对:duì", "赞叹:zàntàn"),
        correctAnswer = "他,对,这,幅,画,赞叹,不已",
        audioToSpeak = "他对这幅画赞叹不已"
    )
)
