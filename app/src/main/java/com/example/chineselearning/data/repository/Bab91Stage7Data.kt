package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage7Part1Exercises = listOf(
    Exercise(
        id = "u91_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请按照时间来。",
        targetPinyin = "Qǐng ànzhào shíjiān lái.",
        targetTranslation = "Silakan datang sesuai waktu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "时间:shíjiān", "来。:lái.", "按照:ànzhào"),
        correctAnswer = "请,按照,时间,来。",
        audioToSpeak = "请按照时间来。"
    ),
    Exercise(
        id = "u91_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "作为学生要学习。",
        targetPinyin = "Zuòwéi xuésheng yào xuéxí.",
        targetTranslation = "Sebagai pelajar harus belajar.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学生:xuésheng", "要:yào", "作为:Zuòwéi", "学习。:xuéxí."),
        correctAnswer = "作为,学生,要,学习。",
        audioToSpeak = "作为学生要学习。"
    ),
    Exercise(
        id = "u91_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请按照时间来。",
        targetPinyin = "Qǐng ànzhào shíjiān lái.",
        targetTranslation = "Silakan datang sesuai waktu.",
        sentenceWithBlank = "____ 按照 时间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "来。:lái.", "时间:shíjiān", "按照:ànzhào"),
        correctAnswer = "请,来。",
        audioToSpeak = "请按照时间来。"
    ),
    Exercise(
        id = "u91_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "作为学生要学习。",
        targetPinyin = "Zuòwéi xuésheng yào xuéxí.",
        targetTranslation = "Sebagai pelajar harus belajar.",
        sentenceWithBlank = "____ 学生 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("作为:Zuòwéi", "学习。:xuéxí.", "学生:xuésheng", "要:yào"),
        correctAnswer = "作为,学习。",
        audioToSpeak = "作为学生要学习。"
    ),
    Exercise(
        id = "u91_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按照",
        targetPinyin = "ànzhào",
        targetTranslation = "Berdasarkan / sesuai",
        correctAnswer = "Berdasarkan / sesuai",
        audioToSpeak = "按照",
        pictureOptions = listOf(
            PictureOption("u91_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u91_s7_p1_opt1_1", "Berdasarkan / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u91_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u91_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        targetTranslation = "Sebagai",
        correctAnswer = "Sebagai",
        audioToSpeak = "作为",
        pictureOptions = listOf(
            PictureOption("u91_s7_p1_opt2_1", "Sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u91_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u91_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u91_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "Menjadi / sebagai",
        correctAnswer = "Menjadi / sebagai",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u91_s7_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u91_s7_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s7_p1_q3_pc1_opt2", "Menjadi / sebagai", "", R.drawable.art_food_noodles, true),
            PictureOption("u91_s7_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u91_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s7_p1_m3_1", "按照", "ànzhào", "Berdasarkan / sesuai"),
            MatchPairItem("u91_s7_p1_m3_2", "作为", "zuòwéi", "Sebagai"),
            MatchPairItem("u91_s7_p1_m3_3", "为", "wéi", "Menjadi / sebagai")
        )
    ),

    Exercise(
        id = "u91_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdasarkan / sesuai",
        sentenceWithBlank = "按照 (________)",
        targetHanzi = "按照",
        targetPinyin = "ànzhào",
        correctAnswer = "anzhao",
        keyboardKeys = listOf("a", "n", "z", "h", "o", "e", "i", "u", "g", "s", "t", "l"),
        audioToSpeak = "按照"
    ),

    Exercise(
        id = "u91_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebagai",
        sentenceWithBlank = "作为 (________)",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        correctAnswer = "zuowei",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "作为"
    ),

    Exercise(
        id = "u91_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按照 时间 来。",
        targetPinyin = "Qǐng ànzhào shíjiān lái.",
        targetTranslation = "Silakan datang sesuai waktu.",
        correctAnswer = "Silakan datang sesuai waktu.",
        audioToSpeak = "请按照时间来。",
        options = listOf(
            "Silakan datang sesuai waktu.",
            "Penjual tiket bekerja di pintu masuk gedung teater.",
            "Kami pergi berekreasi ke taman.",
            "Di malam hari ada banyak bintang."
        )
    ),

    Exercise(
        id = "u91_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "作为 学生 要 学习。",
        targetPinyin = "Zuòwéi xuésheng yào xuéxí.",
        targetTranslation = "Sebagai pelajar harus belajar.",
        correctAnswer = "Sebagai pelajar harus belajar.",
        illustrationRes = 0,
        audioToSpeak = "作为学生要学习。",
        options = listOf(
            "Sebagai pelajar harus belajar.",
            "Dia terus berusaha dan penampilannya sangat hebat.",
            "Silakan datang sesuai waktu.",
            "Kami memilih Beijing sebagai titik awal."
        )
    ),

    Exercise(
        id = "u91_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan datang sesuai waktu.",
        targetHanzi = "请 按照 时间 来。",
        targetPinyin = "Qǐng ànzhào shíjiān lái.",
        wordChips = listOf("请:Qǐng", "时间:shíjiān", "来。:lái.", "按照:ànzhào"),
        correctAnswer = "请,按照,时间,来。",
        illustrationRes = 0,
        audioToSpeak = "请按照时间来。"
    ),

    Exercise(
        id = "u91_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagai pelajar harus belajar.",
        targetHanzi = "作为 学生 要 学习。",
        targetPinyin = "Zuòwéi xuésheng yào xuéxí.",
        wordChips = listOf("学生:xuésheng", "要:yào", "作为:Zuòwéi", "学习。:xuéxí."),
        correctAnswer = "作为,学生,要,学习。",
        audioToSpeak = "作为学生要学习。"
    )
)

val bab91Stage7Part2Exercises = listOf(
    Exercise(
        id = "u91_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        targetTranslation = "Sebagai",
        correctAnswer = "Sebagai",
        audioToSpeak = "作为",
        pictureOptions = listOf(
            PictureOption("u91_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u91_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s7_p2_opt1_1", "Sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u91_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "Menjadi / sebagai",
        correctAnswer = "Menjadi / sebagai",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u91_s7_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s7_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s7_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u91_s7_p2_opt2_1", "Menjadi / sebagai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u91_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按照",
        targetPinyin = "ànzhào",
        targetTranslation = "Berdasarkan / sesuai",
        correctAnswer = "Berdasarkan / sesuai",
        audioToSpeak = "按照",
        pictureOptions = listOf(
            PictureOption("u91_s7_p2_q3_pc1_opt4", "Berdasarkan / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u91_s7_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s7_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u91_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s7_p2_m3_1", "按照", "ànzhào", "Berdasarkan / sesuai"),
            MatchPairItem("u91_s7_p2_m3_2", "作为", "zuòwéi", "Sebagai"),
            MatchPairItem("u91_s7_p2_m3_3", "为", "wéi", "Menjadi / sebagai")
        )
    ),

    Exercise(
        id = "u91_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebagai",
        sentenceWithBlank = "作为 (________)",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        correctAnswer = "zuowei",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "作为"
    ),

    Exercise(
        id = "u91_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjadi / sebagai",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "为"
    ),

    Exercise(
        id = "u91_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 把 北京 选 为 起点。",
        targetPinyin = "Wǒmen bǎ Běijīng xuǎn wéi qǐdiǎn.",
        targetTranslation = "Kami memilih Beijing sebagai titik awal.",
        correctAnswer = "Kami memilih Beijing sebagai titik awal.",
        audioToSpeak = "我们把北京选为起点。",
        options = listOf(
            "Kami memilih Beijing sebagai titik awal.",
            "Kami pergi berekreasi ke taman.",
            "Di malam hari ada banyak bintang.",
            "Akhir pekan ayah mengajak kami pergi jalan-jalan."
        )
    ),

    Exercise(
        id = "u91_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 按照 老师 的 话 做。",
        targetPinyin = "Qǐng ànzhào lǎoshī de huà zuò.",
        targetTranslation = "Silakan lakukan sesuai perkataan guru.",
        correctAnswer = "Silakan lakukan sesuai perkataan guru.",
        illustrationRes = 0,
        audioToSpeak = "请按照老师的话做。",
        options = listOf(
            "Silakan lakukan sesuai perkataan guru.",
            "Silakan datang sesuai waktu.",
            "Sebagai pelajar harus belajar.",
            "Kami memilih Beijing sebagai titik awal."
        )
    ),

    Exercise(
        id = "u91_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami memilih Beijing sebagai titik awal.",
        targetHanzi = "我们 把 北京 选 为 起点。",
        targetPinyin = "Wǒmen bǎ Běijīng xuǎn wéi qǐdiǎn.",
        wordChips = listOf("北京:Běijīng", "为:wéi", "选:xuǎn", "起点。:qǐdiǎn.", "把:bǎ", "我们:Wǒmen"),
        correctAnswer = "我们,把,北京,选,为,起点。",
        illustrationRes = 0,
        audioToSpeak = "我们把北京选为起点。"
    ),

    Exercise(
        id = "u91_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lakukan sesuai perkataan guru.",
        targetHanzi = "请 按照 老师 的 话 做。",
        targetPinyin = "Qǐng ànzhào lǎoshī de huà zuò.",
        wordChips = listOf("按照:ànzhào", "老师:lǎoshī", "话:huà", "做。:zuò.", "请:Qǐng", "的:de"),
        correctAnswer = "请,按照,老师,的,话,做。",
        audioToSpeak = "请按照老师的话做。"
    )
)
