package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage5Part1Exercises = listOf(
    Exercise(
        id = "u76_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我忘了密码。",
        targetPinyin = "Wǒ wàngle mìmǎ.",
        targetTranslation = "Saya lupa kata sandi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("密码。:mìmǎ.", "我:Wǒ", "忘了:wàngle"),
        correctAnswer = "我,忘了,密码。",
        audioToSpeak = "我忘了密码。"
    ),
    Exercise(
        id = "u76_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个数字很大。",
        targetPinyin = "Zhège shùzì hěn dà.",
        targetTranslation = "Angka ini sangat besar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大。:dà.", "很:hěn", "这个:Zhège", "数字:shùzì"),
        correctAnswer = "这个,数字,很,大。",
        audioToSpeak = "这个数字很大。"
    ),
    Exercise(
        id = "u76_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我忘了密码。",
        targetPinyin = "Wǒ wàngle mìmǎ.",
        targetTranslation = "Saya lupa kata sandi.",
        sentenceWithBlank = "____ 忘了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "密码。:mìmǎ.", "忘了:wàngle", "大。:dà."),
        correctAnswer = "我,密码。",
        audioToSpeak = "我忘了密码。"
    ),
    Exercise(
        id = "u76_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个数字很大。",
        targetPinyin = "Zhège shùzì hěn dà.",
        targetTranslation = "Angka ini sangat besar.",
        sentenceWithBlank = "____ 数字 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "很:hěn", "数字:shùzì"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个数字很大。"
    ),
    Exercise(
        id = "u76_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数字",
        targetPinyin = "shùzì",
        targetTranslation = "Angka / digit",
        correctAnswer = "Angka / digit",
        audioToSpeak = "数字",
        pictureOptions = listOf(
            PictureOption("u76_s5_p1_opt1_1", "Angka / digit", "", R.drawable.art_digi_internet, true),
            PictureOption("u76_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u76_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u76_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        targetTranslation = "Kata sandi / password",
        correctAnswer = "Kata sandi / password",
        audioToSpeak = "密码",
        pictureOptions = listOf(
            PictureOption("u76_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u76_s5_p1_opt2_1", "Kata sandi / password", "", R.drawable.art_trans_train, true)
        )
    ),

    Exercise(
        id = "u76_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无",
        targetPinyin = "wú",
        targetTranslation = "Tanpa / tidak ada",
        correctAnswer = "Tanpa / tidak ada",
        audioToSpeak = "无",
        pictureOptions = listOf(
            PictureOption("u76_s5_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u76_s5_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u76_s5_p1_q3_pc1_opt3", "Tanpa / tidak ada", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u76_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u76_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p1_m3_1", "数字", "shùzì", "Angka / digit"),
            MatchPairItem("u76_s5_p1_m3_2", "密码", "mìmǎ", "Kata sandi / password"),
            MatchPairItem("u76_s5_p1_m3_3", "无", "wú", "Tanpa / tidak ada")
        )
    ),

    Exercise(
        id = "u76_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Angka / digit",
        sentenceWithBlank = "数字 (________)",
        targetHanzi = "数字",
        targetPinyin = "shùzì",
        correctAnswer = "shuzi",
        keyboardKeys = listOf("s", "h", "u", "z", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "数字"
    ),

    Exercise(
        id = "u76_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kata sandi / password",
        sentenceWithBlank = "密码 (________)",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        correctAnswer = "mima",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "密码"
    ),

    Exercise(
        id = "u76_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 忘了 密码。",
        targetPinyin = "Wǒ wàngle mìmǎ.",
        targetTranslation = "Saya lupa kata sandi.",
        correctAnswer = "Saya lupa kata sandi.",
        audioToSpeak = "我忘了密码。",
        options = listOf(
            "Saya lupa kata sandi.",
            "Dia mengirim pesan singkat kepada saya.",
            "Di sini tidak ada sinyal.",
            "Saya sedang menonton video."
        )
    ),

    Exercise(
        id = "u76_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 数字 很 大。",
        targetPinyin = "Zhège shùzì hěn dà.",
        targetTranslation = "Angka ini sangat besar.",
        correctAnswer = "Angka ini sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这个数字很大。",
        options = listOf(
            "Angka ini sangat besar.",
            "Kata sandi memerlukan enam angka.",
            "Masalah ini saat ini tidak ada caranya.",
            "Silakan kamu lanjutkan berbicara."
        )
    ),

    Exercise(
        id = "u76_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lupa kata sandi.",
        targetHanzi = "我 忘了 密码。",
        targetPinyin = "Wǒ wàngle mìmǎ.",
        wordChips = listOf("密码。:mìmǎ.", "我:Wǒ", "忘了:wàngle"),
        correctAnswer = "我,忘了,密码。",
        illustrationRes = 0,
        audioToSpeak = "我忘了密码。"
    ),

    Exercise(
        id = "u76_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angka ini sangat besar.",
        targetHanzi = "这个 数字 很 大。",
        targetPinyin = "Zhège shùzì hěn dà.",
        wordChips = listOf("大。:dà.", "很:hěn", "这个:Zhège", "数字:shùzì"),
        correctAnswer = "这个,数字,很,大。",
        audioToSpeak = "这个数字很大。"
    )
)

val bab76Stage5Part2Exercises = listOf(
    Exercise(
        id = "u76_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        targetTranslation = "Kata sandi / password",
        correctAnswer = "Kata sandi / password",
        audioToSpeak = "密码",
        pictureOptions = listOf(
            PictureOption("u76_s5_p2_opt1_1", "Kata sandi / password", "", R.drawable.art_trans_train, true),
            PictureOption("u76_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u76_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无",
        targetPinyin = "wú",
        targetTranslation = "Tanpa / tidak ada",
        correctAnswer = "Tanpa / tidak ada",
        audioToSpeak = "无",
        pictureOptions = listOf(
            PictureOption("u76_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u76_s5_p2_opt2_1", "Tanpa / tidak ada", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u76_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u76_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u76_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数字",
        targetPinyin = "shùzì",
        targetTranslation = "Angka / digit",
        correctAnswer = "Angka / digit",
        audioToSpeak = "数字",
        pictureOptions = listOf(
            PictureOption("u76_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u76_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u76_s5_p2_q3_pc1_opt3", "Angka / digit", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u76_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p2_m3_1", "数字", "shùzì", "Angka / digit"),
            MatchPairItem("u76_s5_p2_m3_2", "密码", "mìmǎ", "Kata sandi / password"),
            MatchPairItem("u76_s5_p2_m3_3", "无", "wú", "Tanpa / tidak ada")
        )
    ),

    Exercise(
        id = "u76_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kata sandi / password",
        sentenceWithBlank = "密码 (________)",
        targetHanzi = "密码",
        targetPinyin = "mìmǎ",
        correctAnswer = "mima",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "密码"
    ),

    Exercise(
        id = "u76_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanpa / tidak ada",
        sentenceWithBlank = "无 (________)",
        targetHanzi = "无",
        targetPinyin = "wú",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "无"
    ),

    Exercise(
        id = "u76_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "密码 需要 六 个 数字。",
        targetPinyin = "Mìmǎ xūyào liù gè shùzì.",
        targetTranslation = "Kata sandi memerlukan enam angka.",
        correctAnswer = "Kata sandi memerlukan enam angka.",
        audioToSpeak = "密码需要六个数字。",
        options = listOf(
            "Kata sandi memerlukan enam angka.",
            "Di sini tidak ada sinyal.",
            "Saya sedang menonton video.",
            "Guru memberi kami banyak bahan belajar."
        )
    ),

    Exercise(
        id = "u76_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 问题 目前 无 办法。",
        targetPinyin = "Zhège wèntí mùqián wú bànfǎ.",
        targetTranslation = "Masalah ini saat ini tidak ada caranya.",
        correctAnswer = "Masalah ini saat ini tidak ada caranya.",
        illustrationRes = 0,
        audioToSpeak = "这个问题目前无办法。",
        options = listOf(
            "Masalah ini saat ini tidak ada caranya.",
            "Kata sandi memerlukan enam angka.",
            "Silakan kamu lanjutkan berbicara.",
            "Dia bahkan air pun tidak minum."
        )
    ),

    Exercise(
        id = "u76_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata sandi memerlukan enam angka.",
        targetHanzi = "密码 需要 六 个 数字。",
        targetPinyin = "Mìmǎ xūyào liù gè shùzì.",
        wordChips = listOf("六:liù", "个:gè", "密码:Mìmǎ", "需要:xūyào", "数字。:shùzì."),
        correctAnswer = "密码,需要,六,个,数字。",
        illustrationRes = 0,
        audioToSpeak = "密码需要六个数字。"
    ),

    Exercise(
        id = "u76_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah ini saat ini tidak ada caranya.",
        targetHanzi = "这个 问题 目前 无 办法。",
        targetPinyin = "Zhège wèntí mùqián wú bànfǎ.",
        wordChips = listOf("无:wú", "这个:Zhège", "办法。:bànfǎ.", "问题:wèntí", "目前:mùqián"),
        correctAnswer = "这个,问题,目前,无,办法。",
        audioToSpeak = "这个问题目前无办法。"
    )
)
