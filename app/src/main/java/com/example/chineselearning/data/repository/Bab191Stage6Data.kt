package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage6Part1Exercises = listOf(
    Exercise(
        id = "u191_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "迷路时要及时向警方求救",
        targetPinyin = "Mílù shí yào jíshí xiàng jǐngfāng qiújiù",
        targetTranslation = "Saat tersesat harus segera meminta tolong kepada polisi.",
        dialogueSpeakerText = "夏天在太阳下待太久容易中暑",
        dialogueSpeakerPinyin = "Xiàtiān zài tàiyáng xià dāi tài jiǔ róngyì zhòngshǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "迷路:Mílù", "警方:jǐngfāng", "求救:qiújiù", "及时:jíshí", "要:yào", "向:xiàng"),
        correctAnswer = "迷路,时,要,及时,向,警方,求救",
        audioToSpeak = "迷路时要及时向警方求救"
    ),
    Exercise(
        id = "u191_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天在太阳下待太久容易中暑",
        targetPinyin = "Xiàtiān zài tàiyáng xià dāi tài jiǔ róngyì zhòngshǔ",
        targetTranslation = "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
        dialogueSpeakerText = "迷路时要及时向警方求救",
        dialogueSpeakerPinyin = "Mílù shí yào jíshí xiàng jǐngfāng qiújiù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("待:dāi", "太阳:tàiyáng", "下:xià", "夏天:Xiàtiān", "在:zài", "中暑:zhòngshǔ", "容易:róngyì", "太:tài", "久:jiǔ"),
        correctAnswer = "夏天,在,太阳,下,待,太,久,容易,中暑",
        audioToSpeak = "夏天在太阳下待太久容易中暑"
    ),
    Exercise(
        id = "u191_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "迷路时要及时向警方求救",
        targetPinyin = "Mílù shí yào jíshí xiàng jǐngfāng qiújiù",
        targetTranslation = "Saat tersesat harus segera meminta tolong kepada polisi.",
        sentenceWithBlank = "____ 时 要 及时 向 警方 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("迷路:Mílù", "求救:qiújiù", "时:shí", "警方:jǐngfāng"),
        correctAnswer = "迷路,求救",
        audioToSpeak = "迷路时要及时向警方求救"
    ),
    Exercise(
        id = "u191_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天在太阳下待太久容易中暑",
        targetPinyin = "Xiàtiān zài tàiyáng xià dāi tài jiǔ róngyì zhòngshǔ",
        targetTranslation = "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
        sentenceWithBlank = "____ 在 太阳 下 待 太 久 容易 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "中暑:zhòngshǔ", "待:dāi", "太阳:tàiyáng"),
        correctAnswer = "夏天,中暑",
        audioToSpeak = "夏天在太阳下待太久容易中暑"
    ),
    Exercise(
        id = "u191_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求救",
        targetPinyin = "qiújiù",
        targetTranslation = "meminta pertolongan",
        correctAnswer = "meminta pertolongan",
        audioToSpeak = "求救",
        pictureOptions = listOf(
            PictureOption("u191_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u191_s6_p1_opt1_1", "meminta pertolongan", "", R.drawable.art_person_dokter, true),
            PictureOption("u191_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u191_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中暑",
        targetPinyin = "zhòngshǔ",
        targetTranslation = "sengatan panas (heatstroke)",
        correctAnswer = "sengatan panas (heatstroke)",
        audioToSpeak = "中暑",
        pictureOptions = listOf(
            PictureOption("u191_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s6_p1_opt2_1", "sengatan panas (heatstroke)", "", R.drawable.art_weather_hot, true),
            PictureOption("u191_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u191_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追究",
        targetPinyin = "zhuījiū",
        targetTranslation = "mengusut",
        correctAnswer = "mengusut",
        audioToSpeak = "追究",
        pictureOptions = listOf(
            PictureOption("u191_s6_p1_q3_pc1_opt1", "mengusut", "", R.drawable.art_hobby_painting, true),
            PictureOption("u191_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u191_s6_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u191_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s6_p1_m3_1", "求救", "qiújiù", "meminta pertolongan"),
            MatchPairItem("u191_s6_p1_m3_2", "中暑", "zhòngshǔ", "sengatan panas (heatstroke)"),
            MatchPairItem("u191_s6_p1_m3_3", "追究", "zhuījiū", "mengusut")
        )
    ),

    Exercise(
        id = "u191_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta pertolongan",
        sentenceWithBlank = "求救 (________)",
        targetHanzi = "求救",
        targetPinyin = "qiújiù",
        correctAnswer = "qiujiu",
        keyboardKeys = listOf("q", "i", "u", "j", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "求救"
    ),

    Exercise(
        id = "u191_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sengatan panas (heatstroke)",
        sentenceWithBlank = "中暑 (________)",
        targetHanzi = "中暑",
        targetPinyin = "zhòngshǔ",
        correctAnswer = "zhongshu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "中暑"
    ),

    Exercise(
        id = "u191_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "迷路 时 要 及时 向 警方 求救",
        targetPinyin = "Mílù shí yào jíshí xiàng jǐngfāng qiújiù",
        targetTranslation = "Saat tersesat harus segera meminta tolong kepada polisi.",
        correctAnswer = "Saat tersesat harus segera meminta tolong kepada polisi.",
        audioToSpeak = "迷路时要及时向警方求救",
        options = listOf(
            "Saat tersesat harus segera meminta tolong kepada polisi.",
            "Jangan selalu menyerap emosi negatif.",
            "Model baju ini sebenarnya cukup bagus.",
            "Begadang berlebihan membawa banyak dampak negatif."
        )
    ),

    Exercise(
        id = "u191_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 在 太阳 下 待 太 久 容易 中暑",
        targetPinyin = "Xiàtiān zài tàiyáng xià dāi tài jiǔ róngyì zhòngshǔ",
        targetTranslation = "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
        correctAnswer = "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
        illustrationRes = 0,
        audioToSpeak = "夏天在太阳下待太久容易中暑",
        options = listOf(
            "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
            "Saat tersesat harus segera meminta tolong kepada polisi.",
            "Tanggung jawab kecelakaan ini harus diusut tuntas.",
            "Banyak minum air bisa mencegah sengatan panas."
        )
    ),

    Exercise(
        id = "u191_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat tersesat harus segera meminta tolong kepada polisi.",
        targetHanzi = "迷路 时 要 及时 向 警方 求救",
        targetPinyin = "Mílù shí yào jíshí xiàng jǐngfāng qiújiù",
        wordChips = listOf("时:shí", "迷路:Mílù", "警方:jǐngfāng", "求救:qiújiù", "及时:jíshí", "要:yào", "向:xiàng"),
        correctAnswer = "迷路,时,要,及时,向,警方,求救",
        illustrationRes = 0,
        audioToSpeak = "迷路时要及时向警方求救"
    ),

    Exercise(
        id = "u191_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
        targetHanzi = "夏天 在 太阳 下 待 太 久 容易 中暑",
        targetPinyin = "Xiàtiān zài tàiyáng xià dāi tài jiǔ róngyì zhòngshǔ",
        wordChips = listOf("待:dāi", "太阳:tàiyáng", "下:xià", "夏天:Xiàtiān", "在:zài", "中暑:zhòngshǔ", "容易:róngyì", "太:tài", "久:jiǔ"),
        correctAnswer = "夏天,在,太阳,下,待,太,久,容易,中暑",
        audioToSpeak = "夏天在太阳下待太久容易中暑"
    )
)

val bab191Stage6Part2Exercises = listOf(
    Exercise(
        id = "u191_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中暑",
        targetPinyin = "zhòngshǔ",
        targetTranslation = "sengatan panas (heatstroke)",
        correctAnswer = "sengatan panas (heatstroke)",
        audioToSpeak = "中暑",
        pictureOptions = listOf(
            PictureOption("u191_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u191_s6_p2_opt1_1", "sengatan panas (heatstroke)", "", R.drawable.art_weather_hot, true),
            PictureOption("u191_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u191_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u191_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "追究",
        targetPinyin = "zhuījiū",
        targetTranslation = "mengusut",
        correctAnswer = "mengusut",
        audioToSpeak = "追究",
        pictureOptions = listOf(
            PictureOption("u191_s6_p2_opt2_1", "mengusut", "", R.drawable.art_hobby_painting, true),
            PictureOption("u191_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u191_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u191_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u191_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求救",
        targetPinyin = "qiújiù",
        targetTranslation = "meminta pertolongan",
        correctAnswer = "meminta pertolongan",
        audioToSpeak = "求救",
        pictureOptions = listOf(
            PictureOption("u191_s6_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s6_p2_q3_pc1_opt2", "meminta pertolongan", "", R.drawable.art_person_dokter, true),
            PictureOption("u191_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u191_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u191_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s6_p2_m3_1", "求救", "qiújiù", "meminta pertolongan"),
            MatchPairItem("u191_s6_p2_m3_2", "中暑", "zhòngshǔ", "sengatan panas (heatstroke)"),
            MatchPairItem("u191_s6_p2_m3_3", "追究", "zhuījiū", "mengusut")
        )
    ),

    Exercise(
        id = "u191_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sengatan panas (heatstroke)",
        sentenceWithBlank = "中暑 (________)",
        targetHanzi = "中暑",
        targetPinyin = "zhòngshǔ",
        correctAnswer = "zhongshu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "中暑"
    ),

    Exercise(
        id = "u191_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengusut",
        sentenceWithBlank = "追究 (________)",
        targetHanzi = "追究",
        targetPinyin = "zhuījiū",
        correctAnswer = "zhuijiu",
        keyboardKeys = listOf("z", "h", "u", "i", "j", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "追究"
    ),

    Exercise(
        id = "u191_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 事故 的 责任 必须 追究 到底",
        targetPinyin = "Zhè cì shìgù de zérèn bìxū zhuījiū dàodǐ",
        targetTranslation = "Tanggung jawab kecelakaan ini harus diusut tuntas.",
        correctAnswer = "Tanggung jawab kecelakaan ini harus diusut tuntas.",
        audioToSpeak = "这次事故的责任必须追究到底",
        options = listOf(
            "Tanggung jawab kecelakaan ini harus diusut tuntas.",
            "Model baju ini sebenarnya cukup bagus.",
            "Begadang berlebihan membawa banyak dampak negatif.",
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat."
        )
    ),

    Exercise(
        id = "u191_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 喝 水 可以 预防 中暑",
        targetPinyin = "Duō hē shuǐ kěyǐ yùfáng zhòngshǔ",
        targetTranslation = "Banyak minum air bisa mencegah sengatan panas.",
        correctAnswer = "Banyak minum air bisa mencegah sengatan panas.",
        illustrationRes = 0,
        audioToSpeak = "多喝水可以预防中暑",
        options = listOf(
            "Banyak minum air bisa mencegah sengatan panas.",
            "Musim panas terlalu lama di bawah matahari mudah terkena sengatan panas.",
            "Tanggung jawab kecelakaan ini harus diusut tuntas.",
            "Banyak tokoh industri menghadiri forum kali ini."
        )
    ),

    Exercise(
        id = "u191_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanggung jawab kecelakaan ini harus diusut tuntas.",
        targetHanzi = "这 次 事故 的 责任 必须 追究 到底",
        targetPinyin = "Zhè cì shìgù de zérèn bìxū zhuījiū dàodǐ",
        wordChips = listOf("次:cì", "追究:zhuījiū", "必须:bìxū", "到底:dàodǐ", "事故:shìgù", "这:Zhè", "的:de", "责任:zérèn"),
        correctAnswer = "这,次,事故,的,责任,必须,追究,到底",
        illustrationRes = 0,
        audioToSpeak = "这次事故的责任必须追究到底"
    ),

    Exercise(
        id = "u191_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak minum air bisa mencegah sengatan panas.",
        targetHanzi = "多 喝 水 可以 预防 中暑",
        targetPinyin = "Duō hē shuǐ kěyǐ yùfáng zhòngshǔ",
        wordChips = listOf("预防:yùfáng", "多:Duō", "可以:kěyǐ", "水:shuǐ", "中暑:zhòngshǔ", "喝:hē"),
        correctAnswer = "多,喝,水,可以,预防,中暑",
        audioToSpeak = "多喝水可以预防中暑"
    )
)
