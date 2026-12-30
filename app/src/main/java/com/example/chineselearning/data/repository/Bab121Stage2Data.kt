package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage2Part1Exercises = listOf(
    Exercise(
        id = "u121_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请本人来拿东西。",
        targetPinyin = "Qǐng běnrén lái ná dōngxi.",
        targetTranslation = "Harap yang bersangkutan sendiri datang mengambil barang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "拿:ná", "请:Qǐng", "东西。:dōngxi.", "本人:běnrén"),
        correctAnswer = "请,本人,来,拿,东西。",
        audioToSpeak = "请本人来拿东西。"
    ),
    Exercise(
        id = "u121_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的个人看法。",
        targetPinyin = "Zhè shì wǒde gèrén kànfǎ.",
        targetTranslation = "Ini adalah pendapat pribadi saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "是:shì", "我的:wǒde", "看法。:kànfǎ.", "个人:gèrén"),
        correctAnswer = "这,是,我的,个人,看法。",
        audioToSpeak = "这是我的个人看法。"
    ),
    Exercise(
        id = "u121_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请本人来拿东西。",
        targetPinyin = "Qǐng běnrén lái ná dōngxi.",
        targetTranslation = "Harap yang bersangkutan sendiri datang mengambil barang.",
        sentenceWithBlank = "____ 本人 来 拿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "东西。:dōngxi.", "来:lái", "拿:ná"),
        correctAnswer = "请,东西。",
        audioToSpeak = "请本人来拿东西。"
    ),
    Exercise(
        id = "u121_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的个人看法。",
        targetPinyin = "Zhè shì wǒde gèrén kànfǎ.",
        targetTranslation = "Ini adalah pendapat pribadi saya.",
        sentenceWithBlank = "____ 是 我的 个人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "看法。:kànfǎ.", "是:shì", "我的:wǒde"),
        correctAnswer = "这,看法。",
        audioToSpeak = "这是我的个人看法。"
    ),
    Exercise(
        id = "u121_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本人",
        targetPinyin = "běnrén",
        targetTranslation = "Saya sendiri",
        correctAnswer = "Saya sendiri",
        audioToSpeak = "本人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p1_opt1_1", "Saya sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u121_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u121_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        targetTranslation = "Pribadi / individu",
        correctAnswer = "Pribadi / individu",
        audioToSpeak = "个人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u121_s2_p1_opt2_1", "Pribadi / individu", "", R.drawable.art_person_single, true),
            PictureOption("u121_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u121_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "他人",
        targetPinyin = "tārén",
        targetTranslation = "Orang lain",
        correctAnswer = "Orang lain",
        audioToSpeak = "他人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u121_s2_p1_q3_pc1_opt1", "Orang lain", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u121_s2_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u121_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u121_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s2_p1_m3_1", "本人", "běnrén", "Saya sendiri"),
            MatchPairItem("u121_s2_p1_m3_2", "个人", "gèrén", "Pribadi / individu"),
            MatchPairItem("u121_s2_p1_m3_3", "他人", "tārén", "Orang lain")
        )
    ),

    Exercise(
        id = "u121_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saya sendiri",
        sentenceWithBlank = "本人 (________)",
        targetHanzi = "本人",
        targetPinyin = "běnrén",
        correctAnswer = "benren",
        keyboardKeys = listOf("b", "e", "n", "r", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "本人"
    ),

    Exercise(
        id = "u121_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pribadi / individu",
        sentenceWithBlank = "个人 (________)",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        correctAnswer = "geren",
        keyboardKeys = listOf("g", "e", "r", "n", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "个人"
    ),

    Exercise(
        id = "u121_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 本人 来 拿 东西。",
        targetPinyin = "Qǐng běnrén lái ná dōngxi.",
        targetTranslation = "Harap yang bersangkutan sendiri datang mengambil barang.",
        correctAnswer = "Harap yang bersangkutan sendiri datang mengambil barang.",
        audioToSpeak = "请本人来拿东西。",
        options = listOf(
            "Harap yang bersangkutan sendiri datang mengambil barang.",
            "Kita seharusnya belajar lebih peduli pada orang lain.",
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Saya bertemu seorang kenalan."
        )
    ),

    Exercise(
        id = "u121_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 我的 个人 看法。",
        targetPinyin = "Zhè shì wǒde gèrén kànfǎ.",
        targetTranslation = "Ini adalah pendapat pribadi saya.",
        correctAnswer = "Ini adalah pendapat pribadi saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我的个人看法。",
        options = listOf(
            "Ini adalah pendapat pribadi saya.",
            "Dia tidak memiliki musuh sama sekali.",
            "Melihat kenalan di jalan sungguh menyenangkan.",
            "Terkadang diri sendiri adalah musuh terbesar."
        )
    ),

    Exercise(
        id = "u121_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap yang bersangkutan sendiri datang mengambil barang.",
        targetHanzi = "请 本人 来 拿 东西。",
        targetPinyin = "Qǐng běnrén lái ná dōngxi.",
        wordChips = listOf("来:lái", "拿:ná", "请:Qǐng", "东西。:dōngxi.", "本人:běnrén"),
        correctAnswer = "请,本人,来,拿,东西。",
        illustrationRes = 0,
        audioToSpeak = "请本人来拿东西。"
    ),

    Exercise(
        id = "u121_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah pendapat pribadi saya.",
        targetHanzi = "这 是 我的 个人 看法。",
        targetPinyin = "Zhè shì wǒde gèrén kànfǎ.",
        wordChips = listOf("这:Zhè", "是:shì", "我的:wǒde", "看法。:kànfǎ.", "个人:gèrén"),
        correctAnswer = "这,是,我的,个人,看法。",
        audioToSpeak = "这是我的个人看法。"
    )
)

val bab121Stage2Part2Exercises = listOf(
    Exercise(
        id = "u121_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        targetTranslation = "Pribadi / individu",
        correctAnswer = "Pribadi / individu",
        audioToSpeak = "个人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p2_opt1_1", "Pribadi / individu", "", R.drawable.art_person_single, true),
            PictureOption("u121_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u121_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u121_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "他人",
        targetPinyin = "tārén",
        targetTranslation = "Orang lain",
        correctAnswer = "Orang lain",
        audioToSpeak = "他人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u121_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u121_s2_p2_opt2_1", "Orang lain", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u121_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u121_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本人",
        targetPinyin = "běnrén",
        targetTranslation = "Saya sendiri",
        correctAnswer = "Saya sendiri",
        audioToSpeak = "本人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s2_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s2_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s2_p2_q3_pc1_opt1", "Saya sendiri", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u121_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s2_p2_m3_1", "本人", "běnrén", "Saya sendiri"),
            MatchPairItem("u121_s2_p2_m3_2", "个人", "gèrén", "Pribadi / individu"),
            MatchPairItem("u121_s2_p2_m3_3", "他人", "tārén", "Orang lain")
        )
    ),

    Exercise(
        id = "u121_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pribadi / individu",
        sentenceWithBlank = "个人 (________)",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        correctAnswer = "geren",
        keyboardKeys = listOf("g", "e", "r", "n", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "个人"
    ),

    Exercise(
        id = "u121_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Orang lain",
        sentenceWithBlank = "他人 (________)",
        targetHanzi = "他人",
        targetPinyin = "tārén",
        correctAnswer = "taren",
        keyboardKeys = listOf("t", "a", "r", "e", "n", "i", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "他人"
    ),

    Exercise(
        id = "u121_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 学会 多 关心 他人。",
        targetPinyin = "Wǒmen yīnggāi xuéhuì duō guānxīn tārén.",
        targetTranslation = "Kita seharusnya belajar lebih peduli pada orang lain.",
        correctAnswer = "Kita seharusnya belajar lebih peduli pada orang lain.",
        audioToSpeak = "我们应该学会多关心他人。",
        options = listOf(
            "Kita seharusnya belajar lebih peduli pada orang lain.",
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Saya bertemu seorang kenalan.",
            "Dia tidak memiliki musuh sama sekali."
        )
    ),

    Exercise(
        id = "u121_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 保护 好 自己的 个人 信息。",
        targetPinyin = "Qǐng bǎohù hǎo zìjǐde gèrén xìnxī.",
        targetTranslation = "Tolong jaga baik-baik informasi pribadi Anda.",
        correctAnswer = "Tolong jaga baik-baik informasi pribadi Anda.",
        illustrationRes = 0,
        audioToSpeak = "请保护好自己的个人信息。",
        options = listOf(
            "Tolong jaga baik-baik informasi pribadi Anda.",
            "Melihat kenalan di jalan sungguh menyenangkan.",
            "Terkadang diri sendiri adalah musuh terbesar.",
            "Populasi kota ini sangat banyak."
        )
    ),

    Exercise(
        id = "u121_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya belajar lebih peduli pada orang lain.",
        targetHanzi = "我们 应该 学会 多 关心 他人。",
        targetPinyin = "Wǒmen yīnggāi xuéhuì duō guānxīn tārén.",
        wordChips = listOf("多:duō", "学会:xuéhuì", "关心:guānxīn", "我们:Wǒmen", "他人。:tārén.", "应该:yīnggāi"),
        correctAnswer = "我们,应该,学会,多,关心,他人。",
        illustrationRes = 0,
        audioToSpeak = "我们应该学会多关心他人。"
    ),

    Exercise(
        id = "u121_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jaga baik-baik informasi pribadi Anda.",
        targetHanzi = "请 保护 好 自己的 个人 信息。",
        targetPinyin = "Qǐng bǎohù hǎo zìjǐde gèrén xìnxī.",
        wordChips = listOf("信息。:xìnxī.", "好:hǎo", "自己的:zìjǐde", "保护:bǎohù", "请:Qǐng", "个人:gèrén"),
        correctAnswer = "请,保护,好,自己的,个人,信息。",
        audioToSpeak = "请保护好自己的个人信息。"
    )
)
