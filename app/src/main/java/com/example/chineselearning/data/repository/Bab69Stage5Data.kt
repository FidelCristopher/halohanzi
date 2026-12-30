package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage5Part1Exercises = listOf(
    Exercise(
        id = "u69_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是第一步。",
        targetPinyin = "Zhèshì dì-yī bù.",
        targetTranslation = "Ini adalah langkah pertama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这是:Zhèshì", "第一:dì-yī", "步。:bù."),
        correctAnswer = "这是,第一,步。",
        audioToSpeak = "这是第一步。"
    ),
    Exercise(
        id = "u69_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她提出了建议。",
        targetPinyin = "Tā tíchū le jiànyì.",
        targetTranslation = "Dia mengajukan saran.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提出:tíchū", "建议。:jiànyì.", "她:Tā", "了:le"),
        correctAnswer = "她,提出,了,建议。",
        audioToSpeak = "她提出了建议。"
    ),
    Exercise(
        id = "u69_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是第一步。",
        targetPinyin = "Zhèshì dì-yī bù.",
        targetTranslation = "Ini adalah langkah pertama.",
        sentenceWithBlank = "____ 第一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "步。:bù.", "第一:dì-yī", "提出:tíchū"),
        correctAnswer = "这是,步。",
        audioToSpeak = "这是第一步。"
    ),
    Exercise(
        id = "u69_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她提出了建议。",
        targetPinyin = "Tā tíchū le jiànyì.",
        targetTranslation = "Dia mengajukan saran.",
        sentenceWithBlank = "____ 提出 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "建议。:jiànyì.", "提出:tíchū", "了:le"),
        correctAnswer = "她,建议。",
        audioToSpeak = "她提出了建议。"
    ),
    Exercise(
        id = "u69_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标准",
        targetPinyin = "biāozhǔn",
        targetTranslation = "Standar / baku",
        correctAnswer = "Standar / baku",
        audioToSpeak = "标准",
        pictureOptions = listOf(
            PictureOption("u69_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u69_s5_p1_opt1_1", "Standar / baku", "", R.drawable.art_work_clipboard, true),
            PictureOption("u69_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u69_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u69_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步",
        targetPinyin = "bù",
        targetTranslation = "Langkah / tahap",
        correctAnswer = "Langkah / tahap",
        audioToSpeak = "步",
        pictureOptions = listOf(
            PictureOption("u69_s5_p1_opt2_1", "Langkah / tahap", "", R.drawable.art_calendar_clock, true),
            PictureOption("u69_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u69_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提出",
        targetPinyin = "tíchū",
        targetTranslation = "Mengajukan / mengusulkan",
        correctAnswer = "Mengajukan / mengusulkan",
        audioToSpeak = "提出",
        pictureOptions = listOf(
            PictureOption("u69_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u69_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u69_s5_p1_q3_pc1_opt4", "Mengajukan / mengusulkan", "", R.drawable.art_pos_out, true),
            PictureOption("u69_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u69_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p1_m3_1", "标准", "biāozhǔn", "Standar / baku"),
            MatchPairItem("u69_s5_p1_m3_2", "步", "bù", "Langkah / tahap"),
            MatchPairItem("u69_s5_p1_m3_3", "提出", "tíchū", "Mengajukan / mengusulkan")
        )
    ),

    Exercise(
        id = "u69_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Standar / baku",
        sentenceWithBlank = "标准 (________)",
        targetHanzi = "标准",
        targetPinyin = "biāozhǔn",
        correctAnswer = "biaozhun",
        keyboardKeys = listOf("b", "i", "a", "o", "z", "h", "u", "n", "e", "g", "s", "t"),
        audioToSpeak = "标准"
    ),

    Exercise(
        id = "u69_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langkah / tahap",
        sentenceWithBlank = "步 (________)",
        targetHanzi = "步",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "步"
    ),

    Exercise(
        id = "u69_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 第一 步。",
        targetPinyin = "Zhèshì dì-yī bù.",
        targetTranslation = "Ini adalah langkah pertama.",
        correctAnswer = "Ini adalah langkah pertama.",
        audioToSpeak = "这是第一步。",
        options = listOf(
            "Ini adalah langkah pertama.",
            "Semua orang sedang menunggu hasil pertandingan.",
            "Bahasa Mandarin-nya sangat standar.",
            "Semoga pekerjaanmu lancar!"
        )
    ),

    Exercise(
        id = "u69_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 提出 了 建议。",
        targetPinyin = "Tā tíchū le jiànyì.",
        targetTranslation = "Dia mengajukan saran.",
        correctAnswer = "Dia mengajukan saran.",
        illustrationRes = 0,
        audioToSpeak = "她提出了建议。",
        options = listOf(
            "Dia mengajukan saran.",
            "Kita harus bekerja sesuai standar.",
            "Jika ada masalah, silakan segera ajukan.",
            "Ayo segera berangkat!"
        )
    ),

    Exercise(
        id = "u69_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah langkah pertama.",
        targetHanzi = "这是 第一 步。",
        targetPinyin = "Zhèshì dì-yī bù.",
        wordChips = listOf("这是:Zhèshì", "第一:dì-yī", "步。:bù."),
        correctAnswer = "这是,第一,步。",
        illustrationRes = 0,
        audioToSpeak = "这是第一步。"
    ),

    Exercise(
        id = "u69_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengajukan saran.",
        targetHanzi = "她 提出 了 建议。",
        targetPinyin = "Tā tíchū le jiànyì.",
        wordChips = listOf("提出:tíchū", "建议。:jiànyì.", "她:Tā", "了:le"),
        correctAnswer = "她,提出,了,建议。",
        audioToSpeak = "她提出了建议。"
    )
)

val bab69Stage5Part2Exercises = listOf(
    Exercise(
        id = "u69_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步",
        targetPinyin = "bù",
        targetTranslation = "Langkah / tahap",
        correctAnswer = "Langkah / tahap",
        audioToSpeak = "步",
        pictureOptions = listOf(
            PictureOption("u69_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s5_p2_opt1_1", "Langkah / tahap", "", R.drawable.art_calendar_clock, true),
            PictureOption("u69_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u69_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u69_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提出",
        targetPinyin = "tíchū",
        targetTranslation = "Mengajukan / mengusulkan",
        correctAnswer = "Mengajukan / mengusulkan",
        audioToSpeak = "提出",
        pictureOptions = listOf(
            PictureOption("u69_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u69_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u69_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u69_s5_p2_opt2_1", "Mengajukan / mengusulkan", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u69_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标准",
        targetPinyin = "biāozhǔn",
        targetTranslation = "Standar / baku",
        correctAnswer = "Standar / baku",
        audioToSpeak = "标准",
        pictureOptions = listOf(
            PictureOption("u69_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u69_s5_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u69_s5_p2_q3_pc1_opt4", "Standar / baku", "", R.drawable.art_work_clipboard, true),
            PictureOption("u69_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u69_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s5_p2_m3_1", "标准", "biāozhǔn", "Standar / baku"),
            MatchPairItem("u69_s5_p2_m3_2", "步", "bù", "Langkah / tahap"),
            MatchPairItem("u69_s5_p2_m3_3", "提出", "tíchū", "Mengajukan / mengusulkan")
        )
    ),

    Exercise(
        id = "u69_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langkah / tahap",
        sentenceWithBlank = "步 (________)",
        targetHanzi = "步",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "步"
    ),

    Exercise(
        id = "u69_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengajukan / mengusulkan",
        sentenceWithBlank = "提出 (________)",
        targetHanzi = "提出",
        targetPinyin = "tíchū",
        correctAnswer = "tichu",
        keyboardKeys = listOf("t", "i", "c", "h", "u", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "提出"
    ),

    Exercise(
        id = "u69_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 必须 按照 标准 来 工作。",
        targetPinyin = "Wǒmen bìxū ànzhào biāozhǔn lái gōngzuò.",
        targetTranslation = "Kita harus bekerja sesuai standar.",
        correctAnswer = "Kita harus bekerja sesuai standar.",
        audioToSpeak = "我们必须按照标准来工作。",
        options = listOf(
            "Kita harus bekerja sesuai standar.",
            "Bahasa Mandarin-nya sangat standar.",
            "Semoga pekerjaanmu lancar!",
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih."
        )
    ),

    Exercise(
        id = "u69_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 什么 问题 请 马上 提出。",
        targetPinyin = "Yǒu shénme wèntí qǐng mǎshàng tíchū.",
        targetTranslation = "Jika ada masalah, silakan segera ajukan.",
        correctAnswer = "Jika ada masalah, silakan segera ajukan.",
        illustrationRes = 0,
        audioToSpeak = "有什么问题请马上提出。",
        options = listOf(
            "Jika ada masalah, silakan segera ajukan.",
            "Kita harus bekerja sesuai standar.",
            "Ayo segera berangkat!",
            "Jangan lewatkan kesempatan baik."
        )
    ),

    Exercise(
        id = "u69_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus bekerja sesuai standar.",
        targetHanzi = "我们 必须 按照 标准 来 工作。",
        targetPinyin = "Wǒmen bìxū ànzhào biāozhǔn lái gōngzuò.",
        wordChips = listOf("按照:ànzhào", "工作。:gōngzuò.", "标准:biāozhǔn", "必须:bìxū", "来:lái", "我们:Wǒmen"),
        correctAnswer = "我们,必须,按照,标准,来,工作。",
        illustrationRes = 0,
        audioToSpeak = "我们必须按照标准来工作。"
    ),

    Exercise(
        id = "u69_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada masalah, silakan segera ajukan.",
        targetHanzi = "有 什么 问题 请 马上 提出。",
        targetPinyin = "Yǒu shénme wèntí qǐng mǎshàng tíchū.",
        wordChips = listOf("什么:shénme", "马上:mǎshàng", "有:Yǒu", "请:qǐng", "提出。:tíchū.", "问题:wèntí"),
        correctAnswer = "有,什么,问题,请,马上,提出。",
        audioToSpeak = "有什么问题请马上提出。"
    )
)
