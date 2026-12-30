package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage1Part1Exercises = listOf(
    Exercise(
        id = "u128_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的病情好转了。",
        targetPinyin = "Tāde bìngqíng hǎozhuǎn le.",
        targetTranslation = "Kondisi penyakitnya sudah membaik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("病情:bìngqíng", "他的:Tāde", "了。:le.", "好转:hǎozhuǎn"),
        correctAnswer = "他的,病情,好转,了。",
        audioToSpeak = "他的病情好转了。"
    ),
    Exercise(
        id = "u128_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我觉得膝盖疼痛。",
        targetPinyin = "Wǒ juéde xīgài téngtòng.",
        targetTranslation = "Saya merasa lutut saya nyeri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("膝盖:xīgài", "我:Wǒ", "疼痛。:téngtòng.", "觉得:juéde"),
        correctAnswer = "我,觉得,膝盖,疼痛。",
        audioToSpeak = "我觉得膝盖疼痛。"
    ),
    Exercise(
        id = "u128_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的病情好转了。",
        targetPinyin = "Tāde bìngqíng hǎozhuǎn le.",
        targetTranslation = "Kondisi penyakitnya sudah membaik.",
        sentenceWithBlank = "____ 病情 好转 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "了。:le.", "病情:bìngqíng", "好转:hǎozhuǎn"),
        correctAnswer = "他的,了。",
        audioToSpeak = "他的病情好转了。"
    ),
    Exercise(
        id = "u128_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我觉得膝盖疼痛。",
        targetPinyin = "Wǒ juéde xīgài téngtòng.",
        targetTranslation = "Saya merasa lutut saya nyeri.",
        sentenceWithBlank = "____ 觉得 膝盖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "疼痛。:téngtòng.", "膝盖:xīgài", "觉得:juéde"),
        correctAnswer = "我,疼痛。",
        audioToSpeak = "我觉得膝盖疼痛。"
    ),
    Exercise(
        id = "u128_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疾病",
        targetPinyin = "jíbìng",
        targetTranslation = "penyakit",
        correctAnswer = "penyakit",
        audioToSpeak = "疾病",
        pictureOptions = listOf(
            PictureOption("u128_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s1_p1_opt1_1", "penyakit", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u128_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        targetTranslation = "kondisi penyakit",
        correctAnswer = "kondisi penyakit",
        audioToSpeak = "病情",
        pictureOptions = listOf(
            PictureOption("u128_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s1_p1_opt2_1", "kondisi penyakit", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u128_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼痛",
        targetPinyin = "téngtòng",
        targetTranslation = "nyeri, rasa sakit",
        correctAnswer = "nyeri, rasa sakit",
        audioToSpeak = "疼痛",
        pictureOptions = listOf(
            PictureOption("u128_s1_p1_q3_pc1_opt3", "nyeri, rasa sakit", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u128_s1_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u128_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s1_p1_m3_1", "疾病", "jíbìng", "penyakit"),
            MatchPairItem("u128_s1_p1_m3_2", "病情", "bìngqíng", "kondisi penyakit"),
            MatchPairItem("u128_s1_p1_m3_3", "疼痛", "téngtòng", "nyeri, rasa sakit")
        )
    ),

    Exercise(
        id = "u128_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit",
        sentenceWithBlank = "疾病 (________)",
        targetHanzi = "疾病",
        targetPinyin = "jíbìng",
        correctAnswer = "jibing",
        keyboardKeys = listOf("j", "i", "b", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "疾病"
    ),

    Exercise(
        id = "u128_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi penyakit",
        sentenceWithBlank = "病情 (________)",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        correctAnswer = "bingqing",
        keyboardKeys = listOf("b", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "病情"
    ),

    Exercise(
        id = "u128_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 病情 好转 了。",
        targetPinyin = "Tāde bìngqíng hǎozhuǎn le.",
        targetTranslation = "Kondisi penyakitnya sudah membaik.",
        correctAnswer = "Kondisi penyakitnya sudah membaik.",
        audioToSpeak = "他的病情好转了。",
        options = listOf(
            "Kondisi penyakitnya sudah membaik.",
            "Tubuhnya sangat lemah.",
            "Reaksimu cepat sekali.",
            "Komputer ini belakangan ada sedikit masalah."
        )
    ),

    Exercise(
        id = "u128_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 觉得 膝盖 疼痛。",
        targetPinyin = "Wǒ juéde xīgài téngtòng.",
        targetTranslation = "Saya merasa lutut saya nyeri.",
        correctAnswer = "Saya merasa lutut saya nyeri.",
        illustrationRes = 0,
        audioToSpeak = "我觉得膝盖疼痛。",
        options = listOf(
            "Saya merasa lutut saya nyeri.",
            "Komputer ini belakangan ada sedikit masalah.",
            "Setelah minum obat tidak ada reaksi buruk.",
            "Saya belakangan kurang tidur."
        )
    ),

    Exercise(
        id = "u128_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kondisi penyakitnya sudah membaik.",
        targetHanzi = "他的 病情 好转 了。",
        targetPinyin = "Tāde bìngqíng hǎozhuǎn le.",
        wordChips = listOf("病情:bìngqíng", "他的:Tāde", "了。:le.", "好转:hǎozhuǎn"),
        correctAnswer = "他的,病情,好转,了。",
        illustrationRes = 0,
        audioToSpeak = "他的病情好转了。"
    ),

    Exercise(
        id = "u128_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya merasa lutut saya nyeri.",
        targetHanzi = "我 觉得 膝盖 疼痛。",
        targetPinyin = "Wǒ juéde xīgài téngtòng.",
        wordChips = listOf("膝盖:xīgài", "我:Wǒ", "疼痛。:téngtòng.", "觉得:juéde"),
        correctAnswer = "我,觉得,膝盖,疼痛。",
        audioToSpeak = "我觉得膝盖疼痛。"
    )
)

val bab128Stage1Part2Exercises = listOf(
    Exercise(
        id = "u128_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        targetTranslation = "kondisi penyakit",
        correctAnswer = "kondisi penyakit",
        audioToSpeak = "病情",
        pictureOptions = listOf(
            PictureOption("u128_s1_p2_opt1_1", "kondisi penyakit", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u128_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u128_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼痛",
        targetPinyin = "téngtòng",
        targetTranslation = "nyeri, rasa sakit",
        correctAnswer = "nyeri, rasa sakit",
        audioToSpeak = "疼痛",
        pictureOptions = listOf(
            PictureOption("u128_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u128_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u128_s1_p2_opt2_1", "nyeri, rasa sakit", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u128_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疾病",
        targetPinyin = "jíbìng",
        targetTranslation = "penyakit",
        correctAnswer = "penyakit",
        audioToSpeak = "疾病",
        pictureOptions = listOf(
            PictureOption("u128_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s1_p2_q3_pc1_opt1", "penyakit", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u128_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s1_p2_m3_1", "疾病", "jíbìng", "penyakit"),
            MatchPairItem("u128_s1_p2_m3_2", "病情", "bìngqíng", "kondisi penyakit"),
            MatchPairItem("u128_s1_p2_m3_3", "疼痛", "téngtòng", "nyeri, rasa sakit")
        )
    ),

    Exercise(
        id = "u128_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi penyakit",
        sentenceWithBlank = "病情 (________)",
        targetHanzi = "病情",
        targetPinyin = "bìngqíng",
        correctAnswer = "bingqing",
        keyboardKeys = listOf("b", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "病情"
    ),

    Exercise(
        id = "u128_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyeri, rasa sakit",
        sentenceWithBlank = "疼痛 (________)",
        targetHanzi = "疼痛",
        targetPinyin = "téngtòng",
        correctAnswer = "tengtong",
        keyboardKeys = listOf("t", "e", "n", "g", "o", "a", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "疼痛"
    ),

    Exercise(
        id = "u128_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 锻炼 可以 预防 很多 疾病。",
        targetPinyin = "Duō duànliàn kěyǐ yùfáng hěnduō jíbìng.",
        targetTranslation = "Banyak berolahraga dapat mencegah banyak penyakit.",
        correctAnswer = "Banyak berolahraga dapat mencegah banyak penyakit.",
        audioToSpeak = "多锻炼可以预防很多疾病。",
        options = listOf(
            "Banyak berolahraga dapat mencegah banyak penyakit.",
            "Reaksimu cepat sekali.",
            "Komputer ini belakangan ada sedikit masalah.",
            "Setelah minum obat tidak ada reaksi buruk."
        )
    ),

    Exercise(
        id = "u128_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 仔细 检查 了 他的 病情。",
        targetPinyin = "Yīshēng zǐxì jiǎnchá le tāde bìngqíng.",
        targetTranslation = "Dokter memeriksa kondisi penyakitnya dengan teliti.",
        correctAnswer = "Dokter memeriksa kondisi penyakitnya dengan teliti.",
        illustrationRes = 0,
        audioToSpeak = "医生仔细检查了他的病情。",
        options = listOf(
            "Dokter memeriksa kondisi penyakitnya dengan teliti.",
            "Setelah minum obat tidak ada reaksi buruk.",
            "Saya belakangan kurang tidur.",
            "Ini adalah kebiasaan buruk."
        )
    ),

    Exercise(
        id = "u128_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak berolahraga dapat mencegah banyak penyakit.",
        targetHanzi = "多 锻炼 可以 预防 很多 疾病。",
        targetPinyin = "Duō duànliàn kěyǐ yùfáng hěnduō jíbìng.",
        wordChips = listOf("多:Duō", "疾病。:jíbìng.", "可以:kěyǐ", "锻炼:duànliàn", "很多:hěnduō", "预防:yùfáng"),
        correctAnswer = "多,锻炼,可以,预防,很多,疾病。",
        illustrationRes = 0,
        audioToSpeak = "多锻炼可以预防很多疾病。"
    ),

    Exercise(
        id = "u128_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa kondisi penyakitnya dengan teliti.",
        targetHanzi = "医生 仔细 检查 了 他的 病情。",
        targetPinyin = "Yīshēng zǐxì jiǎnchá le tāde bìngqíng.",
        wordChips = listOf("仔细:zǐxì", "病情。:bìngqíng.", "他的:tāde", "了:le", "检查:jiǎnchá", "医生:Yīshēng"),
        correctAnswer = "医生,仔细,检查,了,他的,病情。",
        audioToSpeak = "医生仔细检查了他的病情。"
    )
)
