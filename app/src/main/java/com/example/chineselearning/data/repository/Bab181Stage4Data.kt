package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage4Part1Exercises = listOf(
    Exercise(
        id = "u181_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气很难预测。",
        targetPinyin = "Tiānqì hěn nán yùcè.",
        targetTranslation = "Cuaca sangat sulit diprediksi.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("难:nán", "很:hěn", "预测。:yùcè.", "天气:Tiānqì"),
        correctAnswer = "天气,很,难,预测。",
        audioToSpeak = "天气很难预测。"
    ),
    Exercise(
        id = "u181_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们预计五点到。",
        targetPinyin = "Wǒmen yùjì wǔdiǎn dào.",
        targetTranslation = "Kami diperkirakan tiba pukul lima.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("五点:wǔdiǎn", "预计:yùjì", "到。:dào.", "我们:Wǒmen"),
        correctAnswer = "我们,预计,五点,到。",
        audioToSpeak = "我们预计五点到。"
    ),
    Exercise(
        id = "u181_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气很难预测。",
        targetPinyin = "Tiānqì hěn nán yùcè.",
        targetTranslation = "Cuaca sangat sulit diprediksi.",
        sentenceWithBlank = "____ 很 难 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "预测。:yùcè.", "难:nán", "很:hěn"),
        correctAnswer = "天气,预测。",
        audioToSpeak = "天气很难预测。"
    ),
    Exercise(
        id = "u181_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们预计五点到。",
        targetPinyin = "Wǒmen yùjì wǔdiǎn dào.",
        targetTranslation = "Kami diperkirakan tiba pukul lima.",
        sentenceWithBlank = "____ 预计 五点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "到。:dào.", "五点:wǔdiǎn", "预计:yùjì"),
        correctAnswer = "我们,到。",
        audioToSpeak = "我们预计五点到。"
    ),
    Exercise(
        id = "u181_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预测",
        targetPinyin = "yùcè",
        targetTranslation = "memprediksi, meramalkan",
        correctAnswer = "memprediksi, meramalkan",
        audioToSpeak = "预测",
        pictureOptions = listOf(
            PictureOption("u181_s4_p1_opt1_1", "memprediksi, meramalkan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u181_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u181_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u181_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        targetTranslation = "memperkirakan, mengestimasi",
        correctAnswer = "memperkirakan, mengestimasi",
        audioToSpeak = "预计",
        pictureOptions = listOf(
            PictureOption("u181_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u181_s4_p1_opt2_1", "memperkirakan, mengestimasi", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u181_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u181_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可见",
        targetPinyin = "kějiàn",
        targetTranslation = "terlihat jelas, tampak bahwa",
        correctAnswer = "terlihat jelas, tampak bahwa",
        audioToSpeak = "可见",
        pictureOptions = listOf(
            PictureOption("u181_s4_p1_q3_pc1_opt3", "terlihat jelas, tampak bahwa", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u181_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u181_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s4_p1_m3_1", "预测", "yùcè", "memprediksi, meramalkan"),
            MatchPairItem("u181_s4_p1_m3_2", "预计", "yùjì", "memperkirakan, mengestimasi"),
            MatchPairItem("u181_s4_p1_m3_3", "可见", "kějiàn", "terlihat jelas, tampak bahwa")
        )
    ),

    Exercise(
        id = "u181_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memprediksi, meramalkan",
        sentenceWithBlank = "预测 (________)",
        targetHanzi = "预测",
        targetPinyin = "yùcè",
        correctAnswer = "yuce",
        keyboardKeys = listOf("y", "u", "c", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预测"
    ),

    Exercise(
        id = "u181_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan, mengestimasi",
        sentenceWithBlank = "预计 (________)",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        correctAnswer = "yuji",
        keyboardKeys = listOf("y", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预计"
    ),

    Exercise(
        id = "u181_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 很 难 预测。",
        targetPinyin = "Tiānqì hěn nán yùcè.",
        targetTranslation = "Cuaca sangat sulit diprediksi.",
        correctAnswer = "Cuaca sangat sulit diprediksi.",
        audioToSpeak = "天气很难预测。",
        options = listOf(
            "Cuaca sangat sulit diprediksi.",
            "Kamu punya pertanyaan apa?",
            "Siapa tahu ia sudah pulang ke rumah.",
            "Saya masih memiliki keraguan tentang hal ini."
        )
    ),

    Exercise(
        id = "u181_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 预计 五点 到。",
        targetPinyin = "Wǒmen yùjì wǔdiǎn dào.",
        targetTranslation = "Kami diperkirakan tiba pukul lima.",
        correctAnswer = "Kami diperkirakan tiba pukul lima.",
        illustrationRes = 0,
        audioToSpeak = "我们预计五点到。",
        options = listOf(
            "Kami diperkirakan tiba pukul lima.",
            "Rapat ini diperkirakan berlangsung dua jam.",
            "Ia adalah orang yang dapat diandalkan.",
            "Tujuannya sangat jelas."
        )
    ),

    Exercise(
        id = "u181_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca sangat sulit diprediksi.",
        targetHanzi = "天气 很 难 预测。",
        targetPinyin = "Tiānqì hěn nán yùcè.",
        wordChips = listOf("难:nán", "很:hěn", "预测。:yùcè.", "天气:Tiānqì"),
        correctAnswer = "天气,很,难,预测。",
        illustrationRes = 0,
        audioToSpeak = "天气很难预测。"
    ),

    Exercise(
        id = "u181_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami diperkirakan tiba pukul lima.",
        targetHanzi = "我们 预计 五点 到。",
        targetPinyin = "Wǒmen yùjì wǔdiǎn dào.",
        wordChips = listOf("五点:wǔdiǎn", "预计:yùjì", "到。:dào.", "我们:Wǒmen"),
        correctAnswer = "我们,预计,五点,到。",
        audioToSpeak = "我们预计五点到。"
    )
)

val bab181Stage4Part2Exercises = listOf(
    Exercise(
        id = "u181_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        targetTranslation = "memperkirakan, mengestimasi",
        correctAnswer = "memperkirakan, mengestimasi",
        audioToSpeak = "预计",
        pictureOptions = listOf(
            PictureOption("u181_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s4_p2_opt1_1", "memperkirakan, mengestimasi", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u181_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u181_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可见",
        targetPinyin = "kějiàn",
        targetTranslation = "terlihat jelas, tampak bahwa",
        correctAnswer = "terlihat jelas, tampak bahwa",
        audioToSpeak = "可见",
        pictureOptions = listOf(
            PictureOption("u181_s4_p2_opt2_1", "terlihat jelas, tampak bahwa", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u181_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u181_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预测",
        targetPinyin = "yùcè",
        targetTranslation = "memprediksi, meramalkan",
        correctAnswer = "memprediksi, meramalkan",
        audioToSpeak = "预测",
        pictureOptions = listOf(
            PictureOption("u181_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u181_s4_p2_q3_pc1_opt2", "memprediksi, meramalkan", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u181_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u181_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s4_p2_m3_1", "预测", "yùcè", "memprediksi, meramalkan"),
            MatchPairItem("u181_s4_p2_m3_2", "预计", "yùjì", "memperkirakan, mengestimasi"),
            MatchPairItem("u181_s4_p2_m3_3", "可见", "kějiàn", "terlihat jelas, tampak bahwa")
        )
    ),

    Exercise(
        id = "u181_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan, mengestimasi",
        sentenceWithBlank = "预计 (________)",
        targetHanzi = "预计",
        targetPinyin = "yùjì",
        correctAnswer = "yuji",
        keyboardKeys = listOf("y", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预计"
    ),

    Exercise(
        id = "u181_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlihat jelas, tampak bahwa",
        sentenceWithBlank = "可见 (________)",
        targetHanzi = "可见",
        targetPinyin = "kějiàn",
        correctAnswer = "kejian",
        keyboardKeys = listOf("k", "e", "j", "i", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "可见"
    ),

    Exercise(
        id = "u181_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由此 可见 他 非常 努力。",
        targetPinyin = "Yóucǐ kějiàn tā fēicháng nǔlì.",
        targetTranslation = "Dari sini terlihat jelas bahwa ia sangat giat.",
        correctAnswer = "Dari sini terlihat jelas bahwa ia sangat giat.",
        audioToSpeak = "由此可见他非常努力。",
        options = listOf(
            "Dari sini terlihat jelas bahwa ia sangat giat.",
            "Siapa tahu ia sudah pulang ke rumah.",
            "Saya masih memiliki keraguan tentang hal ini.",
            "Cuaca sangat sulit diprediksi."
        )
    ),

    Exercise(
        id = "u181_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 会议 预计 两 小时。",
        targetPinyin = "Zhè chǎng huìyì yùjì liǎng xiǎoshí.",
        targetTranslation = "Rapat ini diperkirakan berlangsung dua jam.",
        correctAnswer = "Rapat ini diperkirakan berlangsung dua jam.",
        illustrationRes = 0,
        audioToSpeak = "这场会议预计两小时。",
        options = listOf(
            "Rapat ini diperkirakan berlangsung dua jam.",
            "Ia adalah orang yang dapat diandalkan.",
            "Tujuannya sangat jelas.",
            "Semua orang menolak gagasan ini."
        )
    ),

    Exercise(
        id = "u181_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari sini terlihat jelas bahwa ia sangat giat.",
        targetHanzi = "由此 可见 他 非常 努力。",
        targetPinyin = "Yóucǐ kějiàn tā fēicháng nǔlì.",
        wordChips = listOf("可见:kějiàn", "他:tā", "非常:fēicháng", "努力。:nǔlì.", "由此:Yóucǐ"),
        correctAnswer = "由此,可见,他,非常,努力。",
        illustrationRes = 0,
        audioToSpeak = "由此可见他非常努力。"
    ),

    Exercise(
        id = "u181_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat ini diperkirakan berlangsung dua jam.",
        targetHanzi = "这 场 会议 预计 两 小时。",
        targetPinyin = "Zhè chǎng huìyì yùjì liǎng xiǎoshí.",
        wordChips = listOf("预计:yùjì", "场:chǎng", "两:liǎng", "这:Zhè", "会议:huìyì", "小时。:xiǎoshí."),
        correctAnswer = "这,场,会议,预计,两,小时。",
        audioToSpeak = "这场会议预计两小时。"
    )
)
