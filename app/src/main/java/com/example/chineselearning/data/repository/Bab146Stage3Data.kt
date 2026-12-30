package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage3Part1Exercises = listOf(
    Exercise(
        id = "u146_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们做科研。",
        targetPinyin = "Tāmen zuò kēyán.",
        targetTranslation = "Mereka melakukan riset ilmiah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("科研。:kēyán.", "他们:Tāmen", "做:zuò"),
        correctAnswer = "他们,做,科研。",
        audioToSpeak = "他们做科研。"
    ),
    Exercise(
        id = "u146_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团队正在调研。",
        targetPinyin = "Tuánduì zhèngzài diàoyán.",
        targetTranslation = "Tim sedang melakukan riset lapangan.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "团队:Tuánduì", "调研。:diàoyán."),
        correctAnswer = "团队,正在,调研。",
        audioToSpeak = "团队正在调研。"
    ),
    Exercise(
        id = "u146_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们做科研。",
        targetPinyin = "Tāmen zuò kēyán.",
        targetTranslation = "Mereka melakukan riset ilmiah.",
        sentenceWithBlank = "____ 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "科研。:kēyán.", "做:zuò", "正在:zhèngzài"),
        correctAnswer = "他们,科研。",
        audioToSpeak = "他们做科研。"
    ),
    Exercise(
        id = "u146_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团队正在调研。",
        targetPinyin = "Tuánduì zhèngzài diàoyán.",
        targetTranslation = "Tim sedang melakukan riset lapangan.",
        sentenceWithBlank = "____ 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团队:Tuánduì", "调研。:diàoyán.", "正在:zhèngzài", "科研。:kēyán."),
        correctAnswer = "团队,调研。",
        audioToSpeak = "团队正在调研。"
    ),
    Exercise(
        id = "u146_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科研",
        targetPinyin = "kēyán",
        targetTranslation = "Riset ilmiah",
        correctAnswer = "Riset ilmiah",
        audioToSpeak = "科研",
        pictureOptions = listOf(
            PictureOption("u146_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u146_s3_p1_opt1_1", "Riset ilmiah", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u146_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        targetTranslation = "Menyelidiki / riset lapangan",
        correctAnswer = "Menyelidiki / riset lapangan",
        audioToSpeak = "调研",
        pictureOptions = listOf(
            PictureOption("u146_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u146_s3_p1_opt2_1", "Menyelidiki / riset lapangan", "", R.drawable.art_search_magnifier, true),
            PictureOption("u146_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u146_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u146_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研制",
        targetPinyin = "yánzhì",
        targetTranslation = "Meneliti & mengembangkan",
        correctAnswer = "Meneliti & mengembangkan",
        audioToSpeak = "研制",
        pictureOptions = listOf(
            PictureOption("u146_s3_p1_q3_pc1_opt1", "Meneliti & mengembangkan", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s3_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u146_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s3_p1_m3_1", "科研", "kēyán", "Riset ilmiah"),
            MatchPairItem("u146_s3_p1_m3_2", "调研", "diàoyán", "Menyelidiki / riset lapangan"),
            MatchPairItem("u146_s3_p1_m3_3", "研制", "yánzhì", "Meneliti & mengembangkan")
        )
    ),

    Exercise(
        id = "u146_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Riset ilmiah",
        sentenceWithBlank = "科研 (________)",
        targetHanzi = "科研",
        targetPinyin = "kēyán",
        correctAnswer = "keyan",
        keyboardKeys = listOf("k", "e", "y", "a", "n", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "科研"
    ),

    Exercise(
        id = "u146_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyelidiki / riset lapangan",
        sentenceWithBlank = "调研 (________)",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        correctAnswer = "diaoyan",
        keyboardKeys = listOf("d", "i", "a", "o", "y", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "调研"
    ),

    Exercise(
        id = "u146_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 做 科研。",
        targetPinyin = "Tāmen zuò kēyán.",
        targetTranslation = "Mereka melakukan riset ilmiah.",
        correctAnswer = "Mereka melakukan riset ilmiah.",
        audioToSpeak = "他们做科研。",
        options = listOf(
            "Mereka melakukan riset ilmiah.",
            "Saya pergi mendengarkan sebuah seminar.",
            "Tim sedang melakukan riset lapangan.",
            "Perusahaan berhasil mengembangkan produk baru."
        )
    ),

    Exercise(
        id = "u146_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "团队 正在 调研。",
        targetPinyin = "Tuánduì zhèngzài diàoyán.",
        targetTranslation = "Tim sedang melakukan riset lapangan.",
        correctAnswer = "Tim sedang melakukan riset lapangan.",
        illustrationRes = 0,
        audioToSpeak = "团队正在调研。",
        options = listOf(
            "Tim sedang melakukan riset lapangan.",
            "Dia adalah cendekiawan terkenal.",
            "Saya suka belajar filsafat.",
            "Konferensi akademik kali ini sangat sukses."
        )
    ),

    Exercise(
        id = "u146_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka melakukan riset ilmiah.",
        targetHanzi = "他们 做 科研。",
        targetPinyin = "Tāmen zuò kēyán.",
        wordChips = listOf("科研。:kēyán.", "他们:Tāmen", "做:zuò"),
        correctAnswer = "他们,做,科研。",
        illustrationRes = 0,
        audioToSpeak = "他们做科研。"
    ),

    Exercise(
        id = "u146_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim sedang melakukan riset lapangan.",
        targetHanzi = "团队 正在 调研。",
        targetPinyin = "Tuánduì zhèngzài diàoyán.",
        wordChips = listOf("正在:zhèngzài", "团队:Tuánduì", "调研。:diàoyán."),
        correctAnswer = "团队,正在,调研。",
        audioToSpeak = "团队正在调研。"
    )
)

val bab146Stage3Part2Exercises = listOf(
    Exercise(
        id = "u146_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        targetTranslation = "Menyelidiki / riset lapangan",
        correctAnswer = "Menyelidiki / riset lapangan",
        audioToSpeak = "调研",
        pictureOptions = listOf(
            PictureOption("u146_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u146_s3_p2_opt1_1", "Menyelidiki / riset lapangan", "", R.drawable.art_search_magnifier, true),
            PictureOption("u146_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u146_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研制",
        targetPinyin = "yánzhì",
        targetTranslation = "Meneliti & mengembangkan",
        correctAnswer = "Meneliti & mengembangkan",
        audioToSpeak = "研制",
        pictureOptions = listOf(
            PictureOption("u146_s3_p2_opt2_1", "Meneliti & mengembangkan", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科研",
        targetPinyin = "kēyán",
        targetTranslation = "Riset ilmiah",
        correctAnswer = "Riset ilmiah",
        audioToSpeak = "科研",
        pictureOptions = listOf(
            PictureOption("u146_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u146_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s3_p2_q3_pc1_opt2", "Riset ilmiah", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u146_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s3_p2_m3_1", "科研", "kēyán", "Riset ilmiah"),
            MatchPairItem("u146_s3_p2_m3_2", "调研", "diàoyán", "Menyelidiki / riset lapangan"),
            MatchPairItem("u146_s3_p2_m3_3", "研制", "yánzhì", "Meneliti & mengembangkan")
        )
    ),

    Exercise(
        id = "u146_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyelidiki / riset lapangan",
        sentenceWithBlank = "调研 (________)",
        targetHanzi = "调研",
        targetPinyin = "diàoyán",
        correctAnswer = "diaoyan",
        keyboardKeys = listOf("d", "i", "a", "o", "y", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "调研"
    ),

    Exercise(
        id = "u146_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneliti & mengembangkan",
        sentenceWithBlank = "研制 (________)",
        targetHanzi = "研制",
        targetPinyin = "yánzhì",
        correctAnswer = "yanzhi",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "研制"
    ),

    Exercise(
        id = "u146_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 研制 出 了 新 产品。",
        targetPinyin = "Gōngsī yánzhì chū le xīn chǎnpǐn.",
        targetTranslation = "Perusahaan berhasil mengembangkan produk baru.",
        correctAnswer = "Perusahaan berhasil mengembangkan produk baru.",
        audioToSpeak = "公司研制出了新产品。",
        options = listOf(
            "Perusahaan berhasil mengembangkan produk baru.",
            "Mereka melakukan riset ilmiah.",
            "Tim sedang melakukan riset lapangan.",
            "Kami pergi ke desa untuk riset lapangan."
        )
    ),

    Exercise(
        id = "u146_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 农村 做 了 调研。",
        targetPinyin = "Wǒmen qù nóngcūn zuò le diàoyán.",
        targetTranslation = "Kami pergi ke desa untuk riset lapangan.",
        correctAnswer = "Kami pergi ke desa untuk riset lapangan.",
        illustrationRes = 0,
        audioToSpeak = "我们去农村做了调研。",
        options = listOf(
            "Kami pergi ke desa untuk riset lapangan.",
            "Saya suka belajar filsafat.",
            "Konferensi akademik kali ini sangat sukses.",
            "Banyak sarjana ikut dalam diskusi."
        )
    ),

    Exercise(
        id = "u146_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan berhasil mengembangkan produk baru.",
        targetHanzi = "公司 研制 出 了 新 产品。",
        targetPinyin = "Gōngsī yánzhì chū le xīn chǎnpǐn.",
        wordChips = listOf("了:le", "新:xīn", "产品。:chǎnpǐn.", "出:chū", "研制:yánzhì", "公司:Gōngsī"),
        correctAnswer = "公司,研制,出,了,新,产品。",
        illustrationRes = 0,
        audioToSpeak = "公司研制出了新产品。"
    ),

    Exercise(
        id = "u146_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami pergi ke desa untuk riset lapangan.",
        targetHanzi = "我们 去 农村 做 了 调研。",
        targetPinyin = "Wǒmen qù nóngcūn zuò le diàoyán.",
        wordChips = listOf("调研。:diàoyán.", "做:zuò", "了:le", "农村:nóngcūn", "去:qù", "我们:Wǒmen"),
        correctAnswer = "我们,去,农村,做,了,调研。",
        audioToSpeak = "我们去农村做了调研。"
    )
)
