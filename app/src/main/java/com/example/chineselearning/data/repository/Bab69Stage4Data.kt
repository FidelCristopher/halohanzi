package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage4Part1Exercises = listOf(
    Exercise(
        id = "u69_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他普通话很标准。",
        targetPinyin = "Tā pǔtōnghuà hěn biāozhǔn.",
        targetTranslation = "Bahasa Mandarin-nya sangat standar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "普通话:pǔtōnghuà", "他:Tā", "标准。:biāozhǔn."),
        correctAnswer = "他,普通话,很,标准。",
        audioToSpeak = "他普通话很标准。"
    ),
    Exercise(
        id = "u69_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你工作顺利！",
        targetPinyin = "Zhù nǐ gōngzuò shùnlì!",
        targetTranslation = "Semoga pekerjaanmu lancar!",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("祝:Zhù", "顺利！:shùnlì!", "你:nǐ", "工作:gōngzuò"),
        correctAnswer = "祝,你,工作,顺利！",
        audioToSpeak = "祝你工作顺利！"
    ),
    Exercise(
        id = "u69_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他普通话很标准。",
        targetPinyin = "Tā pǔtōnghuà hěn biāozhǔn.",
        targetTranslation = "Bahasa Mandarin-nya sangat standar.",
        sentenceWithBlank = "____ 普通话 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "标准。:biāozhǔn.", "很:hěn", "普通话:pǔtōnghuà"),
        correctAnswer = "他,标准。",
        audioToSpeak = "他普通话很标准。"
    ),
    Exercise(
        id = "u69_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你工作顺利！",
        targetPinyin = "Zhù nǐ gōngzuò shùnlì!",
        targetTranslation = "Semoga pekerjaanmu lancar!",
        sentenceWithBlank = "____ 你 工作 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "顺利！:shùnlì!", "你:nǐ", "工作:gōngzuò"),
        correctAnswer = "祝,顺利！",
        audioToSpeak = "祝你工作顺利！"
    ),
    Exercise(
        id = "u69_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通话",
        targetPinyin = "pǔtōnghuà",
        targetTranslation = "Bahasa Mandarin standar",
        correctAnswer = "Bahasa Mandarin standar",
        audioToSpeak = "普通话",
        pictureOptions = listOf(
            PictureOption("u69_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u69_s4_p1_opt1_1", "Bahasa Mandarin standar", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u69_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        targetTranslation = "Fasih / lancar",
        correctAnswer = "Fasih / lancar",
        audioToSpeak = "流利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u69_s4_p1_opt2_1", "Fasih / lancar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u69_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u69_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺利",
        targetPinyin = "shùnlì",
        targetTranslation = "Lancar / sukses",
        correctAnswer = "Lancar / sukses",
        audioToSpeak = "顺利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s4_p1_q3_pc1_opt3", "Lancar / sukses", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u69_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u69_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p1_m3_1", "普通话", "pǔtōnghuà", "Bahasa Mandarin standar"),
            MatchPairItem("u69_s4_p1_m3_2", "流利", "liúlì", "Fasih / lancar"),
            MatchPairItem("u69_s4_p1_m3_3", "顺利", "shùnlì", "Lancar / sukses")
        )
    ),

    Exercise(
        id = "u69_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahasa Mandarin standar",
        sentenceWithBlank = "普通话 (________)",
        targetHanzi = "普通话",
        targetPinyin = "pǔtōnghuà",
        correctAnswer = "putonghua",
        keyboardKeys = listOf("p", "u", "t", "o", "n", "g", "h", "a", "e", "i", "s", "l"),
        audioToSpeak = "普通话"
    ),

    Exercise(
        id = "u69_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fasih / lancar",
        sentenceWithBlank = "流利 (________)",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        correctAnswer = "liuli",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "流利"
    ),

    Exercise(
        id = "u69_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 普通话 很 标准。",
        targetPinyin = "Tā pǔtōnghuà hěn biāozhǔn.",
        targetTranslation = "Bahasa Mandarin-nya sangat standar.",
        correctAnswer = "Bahasa Mandarin-nya sangat standar.",
        audioToSpeak = "他普通话很标准。",
        options = listOf(
            "Bahasa Mandarin-nya sangat standar.",
            "Metode ini sangat efektif.",
            "Efek obat ini sangat bagus.",
            "Semua orang sedang menunggu hasil pertandingan."
        )
    ),

    Exercise(
        id = "u69_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "祝 你 工作 顺利！",
        targetPinyin = "Zhù nǐ gōngzuò shùnlì!",
        targetTranslation = "Semoga pekerjaanmu lancar!",
        correctAnswer = "Semoga pekerjaanmu lancar!",
        illustrationRes = 0,
        audioToSpeak = "祝你工作顺利！",
        options = listOf(
            "Semoga pekerjaanmu lancar!",
            "Rapat hari ini berjalan dengan sangat lancar.",
            "Ini adalah langkah pertama.",
            "Dia mengajukan saran."
        )
    ),

    Exercise(
        id = "u69_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa Mandarin-nya sangat standar.",
        targetHanzi = "他 普通话 很 标准。",
        targetPinyin = "Tā pǔtōnghuà hěn biāozhǔn.",
        wordChips = listOf("很:hěn", "普通话:pǔtōnghuà", "他:Tā", "标准。:biāozhǔn."),
        correctAnswer = "他,普通话,很,标准。",
        illustrationRes = 0,
        audioToSpeak = "他普通话很标准。"
    ),

    Exercise(
        id = "u69_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga pekerjaanmu lancar!",
        targetHanzi = "祝 你 工作 顺利！",
        targetPinyin = "Zhù nǐ gōngzuò shùnlì!",
        wordChips = listOf("祝:Zhù", "顺利！:shùnlì!", "你:nǐ", "工作:gōngzuò"),
        correctAnswer = "祝,你,工作,顺利！",
        audioToSpeak = "祝你工作顺利！"
    )
)

val bab69Stage4Part2Exercises = listOf(
    Exercise(
        id = "u69_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        targetTranslation = "Fasih / lancar",
        correctAnswer = "Fasih / lancar",
        audioToSpeak = "流利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s4_p2_opt1_1", "Fasih / lancar", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u69_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺利",
        targetPinyin = "shùnlì",
        targetTranslation = "Lancar / sukses",
        correctAnswer = "Lancar / sukses",
        audioToSpeak = "顺利",
        pictureOptions = listOf(
            PictureOption("u69_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u69_s4_p2_opt2_1", "Lancar / sukses", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u69_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通话",
        targetPinyin = "pǔtōnghuà",
        targetTranslation = "Bahasa Mandarin standar",
        correctAnswer = "Bahasa Mandarin standar",
        audioToSpeak = "普通话",
        pictureOptions = listOf(
            PictureOption("u69_s4_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s4_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u69_s4_p2_q3_pc1_opt1", "Bahasa Mandarin standar", "", R.drawable.art_body_mouth, true),
            PictureOption("u69_s4_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u69_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s4_p2_m3_1", "普通话", "pǔtōnghuà", "Bahasa Mandarin standar"),
            MatchPairItem("u69_s4_p2_m3_2", "流利", "liúlì", "Fasih / lancar"),
            MatchPairItem("u69_s4_p2_m3_3", "顺利", "shùnlì", "Lancar / sukses")
        )
    ),

    Exercise(
        id = "u69_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fasih / lancar",
        sentenceWithBlank = "流利 (________)",
        targetHanzi = "流利",
        targetPinyin = "liúlì",
        correctAnswer = "liuli",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "流利"
    ),

    Exercise(
        id = "u69_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lancar / sukses",
        sentenceWithBlank = "顺利 (________)",
        targetHanzi = "顺利",
        targetPinyin = "shùnlì",
        correctAnswer = "shunli",
        keyboardKeys = listOf("s", "h", "u", "n", "l", "i", "a", "e", "o", "g", "t", "m"),
        audioToSpeak = "顺利"
    ),

    Exercise(
        id = "u69_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的 中文 说得 非常 流利。",
        targetPinyin = "Tāde Zhōngwén shuōde fēicháng liúlì.",
        targetTranslation = "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
        correctAnswer = "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
        audioToSpeak = "她的中文说得非常流利。",
        options = listOf(
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
            "Efek obat ini sangat bagus.",
            "Semua orang sedang menunggu hasil pertandingan.",
            "Bahasa Mandarin-nya sangat standar."
        )
    ),

    Exercise(
        id = "u69_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天的 会议 进行得 很 顺利。",
        targetPinyin = "Jīntiānde huìyì jìnxíngde hěn shùnlì.",
        targetTranslation = "Rapat hari ini berjalan dengan sangat lancar.",
        correctAnswer = "Rapat hari ini berjalan dengan sangat lancar.",
        illustrationRes = 0,
        audioToSpeak = "今天的会议进行得很顺利。",
        options = listOf(
            "Rapat hari ini berjalan dengan sangat lancar.",
            "Ini adalah langkah pertama.",
            "Dia mengajukan saran.",
            "Kita harus bekerja sesuai standar."
        )
    ),

    Exercise(
        id = "u69_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
        targetHanzi = "她的 中文 说得 非常 流利。",
        targetPinyin = "Tāde Zhōngwén shuōde fēicháng liúlì.",
        wordChips = listOf("她的:Tāde", "流利。:liúlì.", "说得:shuōde", "中文:Zhōngwén", "非常:fēicháng"),
        correctAnswer = "她的,中文,说得,非常,流利。",
        illustrationRes = 0,
        audioToSpeak = "她的中文说得非常流利。"
    ),

    Exercise(
        id = "u69_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat hari ini berjalan dengan sangat lancar.",
        targetHanzi = "今天的 会议 进行得 很 顺利。",
        targetPinyin = "Jīntiānde huìyì jìnxíngde hěn shùnlì.",
        wordChips = listOf("会议:huìyì", "很:hěn", "顺利。:shùnlì.", "进行得:jìnxíngde", "今天的:Jīntiānde"),
        correctAnswer = "今天的,会议,进行得,很,顺利。",
        audioToSpeak = "今天的会议进行得很顺利。"
    )
)
