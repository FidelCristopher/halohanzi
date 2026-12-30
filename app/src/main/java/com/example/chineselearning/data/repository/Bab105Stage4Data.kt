package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage4Part1Exercises = listOf(
    Exercise(
        id = "u105_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他甚至忘了吃饭。",
        targetPinyin = "Tā shènzhì wàng le chīfàn.",
        targetTranslation = "Dia bahkan lupa makan.",
        dialogueSpeakerText = "下雨了，因此我们没去。",
        dialogueSpeakerPinyin = "Xiàyǔle, yīncǐ wǒmen méi qù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吃饭。:chīfàn.", "忘:wàng", "了:le", "甚至:shènzhì", "他:Tā"),
        correctAnswer = "他,甚至,忘,了,吃饭。",
        audioToSpeak = "他甚至忘了吃饭。"
    ),
    Exercise(
        id = "u105_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下雨了，因此我们没去。",
        targetPinyin = "Xiàyǔle, yīncǐ wǒmen méi qù.",
        targetTranslation = "Hujan turun, oleh karena itu kami tidak pergi.",
        dialogueSpeakerText = "他甚至忘了吃饭。",
        dialogueSpeakerPinyin = "Tā shènzhì wàng le chīfàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("因此:yīncǐ", "没:méi", "我们:wǒmen", "下雨了，:Xiàyǔle,", "去。:qù."),
        correctAnswer = "下雨了，,因此,我们,没,去。",
        audioToSpeak = "下雨了，因此我们没去。"
    ),
    Exercise(
        id = "u105_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他甚至忘了吃饭。",
        targetPinyin = "Tā shènzhì wàng le chīfàn.",
        targetTranslation = "Dia bahkan lupa makan.",
        sentenceWithBlank = "____ 甚至 忘 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "吃饭。:chīfàn.", "忘:wàng", "了:le"),
        correctAnswer = "他,吃饭。",
        audioToSpeak = "他甚至忘了吃饭。"
    ),
    Exercise(
        id = "u105_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下雨了，因此我们没去。",
        targetPinyin = "Xiàyǔle, yīncǐ wǒmen méi qù.",
        targetTranslation = "Hujan turun, oleh karena itu kami tidak pergi.",
        sentenceWithBlank = "____ 因此 我们 没 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下雨了，:Xiàyǔle,", "去。:qù.", "因此:yīncǐ", "没:méi"),
        correctAnswer = "下雨了，,去。",
        audioToSpeak = "下雨了，因此我们没去。"
    ),
    Exercise(
        id = "u105_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不仅",
        targetPinyin = "bùjǐn",
        targetTranslation = "Tidak hanya",
        correctAnswer = "Tidak hanya",
        audioToSpeak = "不仅",
        pictureOptions = listOf(
            PictureOption("u105_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u105_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u105_s4_p1_opt1_1", "Tidak hanya", "", R.drawable.art_eval_trophy, true),
            PictureOption("u105_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u105_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        targetTranslation = "Bahkan",
        correctAnswer = "Bahkan",
        audioToSpeak = "甚至",
        pictureOptions = listOf(
            PictureOption("u105_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u105_s4_p1_opt2_1", "Bahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u105_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因此",
        targetPinyin = "yīncǐ",
        targetTranslation = "Oleh karena itu",
        correctAnswer = "Oleh karena itu",
        audioToSpeak = "因此",
        pictureOptions = listOf(
            PictureOption("u105_s4_p1_q3_pc1_opt3", "Oleh karena itu", "", R.drawable.art_gram_future, true),
            PictureOption("u105_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u105_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u105_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s4_p1_m3_1", "不仅", "bùjǐn", "Tidak hanya"),
            MatchPairItem("u105_s4_p1_m3_2", "甚至", "shènzhì", "Bahkan"),
            MatchPairItem("u105_s4_p1_m3_3", "因此", "yīncǐ", "Oleh karena itu")
        )
    ),

    Exercise(
        id = "u105_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak hanya",
        sentenceWithBlank = "不仅 (________)",
        targetHanzi = "不仅",
        targetPinyin = "bùjǐn",
        correctAnswer = "bujin",
        keyboardKeys = listOf("b", "u", "j", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "不仅"
    ),

    Exercise(
        id = "u105_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahkan",
        sentenceWithBlank = "甚至 (________)",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        correctAnswer = "shenzhi",
        keyboardKeys = listOf("s", "h", "e", "n", "z", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "甚至"
    ),

    Exercise(
        id = "u105_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 甚至 忘 了 吃饭。",
        targetPinyin = "Tā shènzhì wàng le chīfàn.",
        targetTranslation = "Dia bahkan lupa makan.",
        correctAnswer = "Dia bahkan lupa makan.",
        audioToSpeak = "他甚至忘了吃饭。",
        options = listOf(
            "Dia bahkan lupa makan.",
            "Aku terpaksa harus pergi duluan.",
            "Aku tidak tahu apakah dia akan datang atau tidak.",
            "Sudah terlalu larut, kami terpaksa pulang."
        )
    ),

    Exercise(
        id = "u105_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨了， 因此 我们 没 去。",
        targetPinyin = "Xiàyǔle, yīncǐ wǒmen méi qù.",
        targetTranslation = "Hujan turun, oleh karena itu kami tidak pergi.",
        correctAnswer = "Hujan turun, oleh karena itu kami tidak pergi.",
        illustrationRes = 0,
        audioToSpeak = "下雨了，因此我们没去。",
        options = listOf(
            "Hujan turun, oleh karena itu kami tidak pergi.",
            "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
            "Aku sudah menulis ringkasan kerja.",
            "Masalahnya pada dasarnya sudah selesai."
        )
    ),

    Exercise(
        id = "u105_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bahkan lupa makan.",
        targetHanzi = "他 甚至 忘 了 吃饭。",
        targetPinyin = "Tā shènzhì wàng le chīfàn.",
        wordChips = listOf("吃饭。:chīfàn.", "忘:wàng", "了:le", "甚至:shènzhì", "他:Tā"),
        correctAnswer = "他,甚至,忘,了,吃饭。",
        illustrationRes = 0,
        audioToSpeak = "他甚至忘了吃饭。"
    ),

    Exercise(
        id = "u105_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan turun, oleh karena itu kami tidak pergi.",
        targetHanzi = "下雨了， 因此 我们 没 去。",
        targetPinyin = "Xiàyǔle, yīncǐ wǒmen méi qù.",
        wordChips = listOf("因此:yīncǐ", "没:méi", "我们:wǒmen", "下雨了，:Xiàyǔle,", "去。:qù."),
        correctAnswer = "下雨了，,因此,我们,没,去。",
        audioToSpeak = "下雨了，因此我们没去。"
    )
)

val bab105Stage4Part2Exercises = listOf(
    Exercise(
        id = "u105_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        targetTranslation = "Bahkan",
        correctAnswer = "Bahkan",
        audioToSpeak = "甚至",
        pictureOptions = listOf(
            PictureOption("u105_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s4_p2_opt1_1", "Bahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u105_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因此",
        targetPinyin = "yīncǐ",
        targetTranslation = "Oleh karena itu",
        correctAnswer = "Oleh karena itu",
        audioToSpeak = "因此",
        pictureOptions = listOf(
            PictureOption("u105_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u105_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s4_p2_opt2_1", "Oleh karena itu", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u105_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不仅",
        targetPinyin = "bùjǐn",
        targetTranslation = "Tidak hanya",
        correctAnswer = "Tidak hanya",
        audioToSpeak = "不仅",
        pictureOptions = listOf(
            PictureOption("u105_s4_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u105_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u105_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u105_s4_p2_q3_pc1_opt1", "Tidak hanya", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u105_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s4_p2_m3_1", "不仅", "bùjǐn", "Tidak hanya"),
            MatchPairItem("u105_s4_p2_m3_2", "甚至", "shènzhì", "Bahkan"),
            MatchPairItem("u105_s4_p2_m3_3", "因此", "yīncǐ", "Oleh karena itu")
        )
    ),

    Exercise(
        id = "u105_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahkan",
        sentenceWithBlank = "甚至 (________)",
        targetHanzi = "甚至",
        targetPinyin = "shènzhì",
        correctAnswer = "shenzhi",
        keyboardKeys = listOf("s", "h", "e", "n", "z", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "甚至"
    ),

    Exercise(
        id = "u105_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Oleh karena itu",
        sentenceWithBlank = "因此 (________)",
        targetHanzi = "因此",
        targetPinyin = "yīncǐ",
        correctAnswer = "yinci",
        keyboardKeys = listOf("y", "i", "n", "c", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "因此"
    ),

    Exercise(
        id = "u105_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 不仅 聪明， 而且 很 努力。",
        targetPinyin = "Tā bùjǐn cōngming, érqiě hěn nǔlì.",
        targetTranslation = "Dia tidak hanya pintar, tetapi juga sangat giat.",
        correctAnswer = "Dia tidak hanya pintar, tetapi juga sangat giat.",
        audioToSpeak = "她不仅聪明，而且很努力。",
        options = listOf(
            "Dia tidak hanya pintar, tetapi juga sangat giat.",
            "Aku tidak tahu apakah dia akan datang atau tidak.",
            "Sudah terlalu larut, kami terpaksa pulang.",
            "Dia bahkan lupa makan."
        )
    ),

    Exercise(
        id = "u105_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 每天 锻炼， 因此 身体 很好。",
        targetPinyin = "Tā měitiān duànliàn, yīncǐ shēntǐ hěnhǎo.",
        targetTranslation = "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
        correctAnswer = "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
        illustrationRes = 0,
        audioToSpeak = "他每天锻炼，因此身体很好。",
        options = listOf(
            "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
            "Aku sudah menulis ringkasan kerja.",
            "Masalahnya pada dasarnya sudah selesai.",
            "Kabar ini membuat semua orang sangat gembira."
        )
    ),

    Exercise(
        id = "u105_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tidak hanya pintar, tetapi juga sangat giat.",
        targetHanzi = "她 不仅 聪明， 而且 很 努力。",
        targetPinyin = "Tā bùjǐn cōngming, érqiě hěn nǔlì.",
        wordChips = listOf("不仅:bùjǐn", "努力。:nǔlì.", "聪明，:cōngming,", "而且:érqiě", "很:hěn", "她:Tā"),
        correctAnswer = "她,不仅,聪明，,而且,很,努力。",
        illustrationRes = 0,
        audioToSpeak = "她不仅聪明，而且很努力。"
    ),

    Exercise(
        id = "u105_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia berolahraga setiap hari, maka tubuhnya sangat sehat.",
        targetHanzi = "他 每天 锻炼， 因此 身体 很好。",
        targetPinyin = "Tā měitiān duànliàn, yīncǐ shēntǐ hěnhǎo.",
        wordChips = listOf("因此:yīncǐ", "他:Tā", "每天:měitiān", "身体:shēntǐ", "锻炼，:duànliàn,", "很好。:hěnhǎo."),
        correctAnswer = "他,每天,锻炼，,因此,身体,很好。",
        audioToSpeak = "他每天锻炼，因此身体很好。"
    )
)
