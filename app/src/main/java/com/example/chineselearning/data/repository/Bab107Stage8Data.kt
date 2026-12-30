package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage8Part1Exercises = listOf(
    Exercise(
        id = "u107_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天容易得流感。",
        targetPinyin = "Dōngtiān róngyì dé liúgǎn.",
        targetTranslation = "Musim dingin mudah terkena flu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:dé", "容易:róngyì", "流感。:liúgǎn.", "冬天:Dōngtiān"),
        correctAnswer = "冬天,容易,得,流感。",
        audioToSpeak = "冬天容易得流感。"
    ),
    Exercise(
        id = "u107_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "主要内容如下。",
        targetPinyin = "Zhǔyào nèiróng rúxià.",
        targetTranslation = "Isi utamanya adalah sebagai berikut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("内容:nèiróng", "如下。:rúxià.", "主要:Zhǔyào"),
        correctAnswer = "主要,内容,如下。",
        audioToSpeak = "主要内容如下。"
    ),
    Exercise(
        id = "u107_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天容易得流感。",
        targetPinyin = "Dōngtiān róngyì dé liúgǎn.",
        targetTranslation = "Musim dingin mudah terkena flu.",
        sentenceWithBlank = "____ 容易 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "流感。:liúgǎn.", "得:dé", "容易:róngyì"),
        correctAnswer = "冬天,流感。",
        audioToSpeak = "冬天容易得流感。"
    ),
    Exercise(
        id = "u107_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "主要内容如下。",
        targetPinyin = "Zhǔyào nèiróng rúxià.",
        targetTranslation = "Isi utamanya adalah sebagai berikut.",
        sentenceWithBlank = "____ 内容 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("主要:Zhǔyào", "如下。:rúxià.", "内容:nèiróng", "得:dé"),
        correctAnswer = "主要,如下。",
        audioToSpeak = "主要内容如下。"
    ),
    Exercise(
        id = "u107_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流感",
        targetPinyin = "liúgǎn",
        targetTranslation = "Flu / influenza",
        correctAnswer = "Flu / influenza",
        audioToSpeak = "流感",
        pictureOptions = listOf(
            PictureOption("u107_s8_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s8_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u107_s8_p1_opt1_1", "Flu / influenza", "", R.drawable.art_rel_care, true),
            PictureOption("u107_s8_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u107_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        targetTranslation = "Sebagai berikut",
        correctAnswer = "Sebagai berikut",
        audioToSpeak = "如下",
        pictureOptions = listOf(
            PictureOption("u107_s8_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u107_s8_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u107_s8_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u107_s8_p1_opt2_1", "Sebagai berikut", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u107_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s8_p1_m3_1", "流感", "liúgǎn", "Flu / influenza"),
            MatchPairItem("u107_s8_p1_m3_2", "如下", "rúxià", "Sebagai berikut")
        )
    ),

    Exercise(
        id = "u107_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Flu / influenza",
        sentenceWithBlank = "流感 (________)",
        targetHanzi = "流感",
        targetPinyin = "liúgǎn",
        correctAnswer = "liugan",
        keyboardKeys = listOf("l", "i", "u", "g", "a", "n", "e", "o", "h", "s", "t", "m"),
        audioToSpeak = "流感"
    ),

    Exercise(
        id = "u107_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebagai berikut",
        sentenceWithBlank = "如下 (________)",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        correctAnswer = "ruxia",
        keyboardKeys = listOf("r", "u", "x", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "如下"
    ),

    Exercise(
        id = "u107_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 容易 得 流感。",
        targetPinyin = "Dōngtiān róngyì dé liúgǎn.",
        targetTranslation = "Musim dingin mudah terkena flu.",
        correctAnswer = "Musim dingin mudah terkena flu.",
        audioToSpeak = "冬天容易得流感。",
        options = listOf(
            "Musim dingin mudah terkena flu.",
            "Kalori kue sangat tinggi.",
            "Nasinya sudah dingin, tolong panaskan sebentar.",
            "Kalori buah-buahan biasanya tidak tinggi."
        )
    ),

    Exercise(
        id = "u107_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "主要 内容 如下。",
        targetPinyin = "Zhǔyào nèiróng rúxià.",
        targetTranslation = "Isi utamanya adalah sebagai berikut.",
        correctAnswer = "Isi utamanya adalah sebagai berikut.",
        illustrationRes = 0,
        audioToSpeak = "主要内容如下。",
        options = listOf(
            "Isi utamanya adalah sebagai berikut.",
            "Ibu menaruh bunga di dalam vas.",
            "Silakan login ke situs web dengan nomor ponsel.",
            "Musim dingin mudah terkena flu."
        )
    ),

    Exercise(
        id = "u107_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin mudah terkena flu.",
        targetHanzi = "冬天 容易 得 流感。",
        targetPinyin = "Dōngtiān róngyì dé liúgǎn.",
        wordChips = listOf("得:dé", "容易:róngyì", "流感。:liúgǎn.", "冬天:Dōngtiān"),
        correctAnswer = "冬天,容易,得,流感。",
        illustrationRes = 0,
        audioToSpeak = "冬天容易得流感。"
    ),

    Exercise(
        id = "u107_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi utamanya adalah sebagai berikut.",
        targetHanzi = "主要 内容 如下。",
        targetPinyin = "Zhǔyào nèiróng rúxià.",
        wordChips = listOf("内容:nèiróng", "如下。:rúxià.", "主要:Zhǔyào"),
        correctAnswer = "主要,内容,如下。",
        audioToSpeak = "主要内容如下。"
    )
)

val bab107Stage8Part2Exercises = listOf(
    Exercise(
        id = "u107_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        targetTranslation = "Sebagai berikut",
        correctAnswer = "Sebagai berikut",
        audioToSpeak = "如下",
        pictureOptions = listOf(
            PictureOption("u107_s8_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u107_s8_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s8_p2_opt1_1", "Sebagai berikut", "", R.drawable.art_pos_down, true),
            PictureOption("u107_s8_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u107_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流感",
        targetPinyin = "liúgǎn",
        targetTranslation = "Flu / influenza",
        correctAnswer = "Flu / influenza",
        audioToSpeak = "流感",
        pictureOptions = listOf(
            PictureOption("u107_s8_p2_q2_pc1_opt3", "Flu / influenza", "", R.drawable.art_rel_care, true),
            PictureOption("u107_s8_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s8_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u107_s8_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u107_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s8_p2_m2_1", "流感", "liúgǎn", "Flu / influenza"),
            MatchPairItem("u107_s8_p2_m2_2", "如下", "rúxià", "Sebagai berikut")
        )
    ),

    Exercise(
        id = "u107_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebagai berikut",
        sentenceWithBlank = "如下 (________)",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        correctAnswer = "ruxia",
        keyboardKeys = listOf("r", "u", "x", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "如下"
    ),

    Exercise(
        id = "u107_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 流感 很多， 要 多 喝水。",
        targetPinyin = "Zuìjìn liúgǎn hěnduō, yào duō hēshuǐ.",
        targetTranslation = "Akhir-akhir ini banyak flu, harus banyak minum air.",
        correctAnswer = "Akhir-akhir ini banyak flu, harus banyak minum air.",
        audioToSpeak = "最近流感很多，要多喝水。",
        options = listOf(
            "Akhir-akhir ini banyak flu, harus banyak minum air.",
            "Nasinya sudah dingin, tolong panaskan sebentar.",
            "Kalori buah-buahan biasanya tidak tinggi.",
            "Aku suka menonton film dokumenter."
        )
    ),

    Exercise(
        id = "u107_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 的 活动 时间 安排 如下。",
        targetPinyin = "Míngtiān de huódòng shíjiān ānpái rúxià.",
        targetTranslation = "Jadwal kegiatan besok adalah sebagai berikut.",
        correctAnswer = "Jadwal kegiatan besok adalah sebagai berikut.",
        illustrationRes = 0,
        audioToSpeak = "明天的活动时间安排如下。",
        options = listOf(
            "Jadwal kegiatan besok adalah sebagai berikut.",
            "Silakan login ke situs web dengan nomor ponsel.",
            "Musim dingin mudah terkena flu.",
            "Isi utamanya adalah sebagai berikut."
        )
    ),

    Exercise(
        id = "u107_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir-akhir ini banyak flu, harus banyak minum air.",
        targetHanzi = "最近 流感 很多， 要 多 喝水。",
        targetPinyin = "Zuìjìn liúgǎn hěnduō, yào duō hēshuǐ.",
        wordChips = listOf("喝水。:hēshuǐ.", "要:yào", "流感:liúgǎn", "很多，:hěnduō,", "最近:Zuìjìn", "多:duō"),
        correctAnswer = "最近,流感,很多，,要,多,喝水。",
        illustrationRes = 0,
        audioToSpeak = "最近流感很多，要多喝水。"
    ),

    Exercise(
        id = "u107_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jadwal kegiatan besok adalah sebagai berikut.",
        targetHanzi = "明天 的 活动 时间 安排 如下。",
        targetPinyin = "Míngtiān de huódòng shíjiān ānpái rúxià.",
        wordChips = listOf("时间:shíjiān", "安排:ānpái", "明天:Míngtiān", "的:de", "活动:huódòng", "如下。:rúxià."),
        correctAnswer = "明天,的,活动,时间,安排,如下。",
        audioToSpeak = "明天的活动时间安排如下。"
    )
)
