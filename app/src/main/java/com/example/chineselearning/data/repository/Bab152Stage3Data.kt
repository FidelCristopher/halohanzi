package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage3Part1Exercises = listOf(
    Exercise(
        id = "u152_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医生给我测体温。",
        targetPinyin = "Yīshēng gěi wǒ cè tǐwēn.",
        targetTranslation = "Dokter mengukur suhu tubuh saya.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("体温。:tǐwēn.", "给:gěi", "我:wǒ", "医生:Yīshēng", "测:cè"),
        correctAnswer = "医生,给,我,测,体温。",
        audioToSpeak = "医生给我测体温。"
    ),
    Exercise(
        id = "u152_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我录了一段视频。",
        targetPinyin = "Wǒ lù le yíduàn shìpín.",
        targetTranslation = "Saya merekam sebuah video.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "录:lù", "我:Wǒ", "一段:yíduàn", "视频。:shìpín."),
        correctAnswer = "我,录,了,一段,视频。",
        audioToSpeak = "我录了一段视频。"
    ),
    Exercise(
        id = "u152_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医生给我测体温。",
        targetPinyin = "Yīshēng gěi wǒ cè tǐwēn.",
        targetTranslation = "Dokter mengukur suhu tubuh saya.",
        sentenceWithBlank = "____ 给 我 测 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医生:Yīshēng", "体温。:tǐwēn.", "给:gěi", "我:wǒ"),
        correctAnswer = "医生,体温。",
        audioToSpeak = "医生给我测体温。"
    ),
    Exercise(
        id = "u152_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我录了一段视频。",
        targetPinyin = "Wǒ lù le yíduàn shìpín.",
        targetTranslation = "Saya merekam sebuah video.",
        sentenceWithBlank = "____ 录 了 一段 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "视频。:shìpín.", "了:le", "录:lù"),
        correctAnswer = "我,视频。",
        audioToSpeak = "我录了一段视频。"
    ),
    Exercise(
        id = "u152_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测",
        targetPinyin = "cè",
        targetTranslation = "Mengukur",
        correctAnswer = "Mengukur",
        audioToSpeak = "测",
        pictureOptions = listOf(
            PictureOption("u152_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u152_s3_p1_opt1_1", "Mengukur", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u152_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        targetTranslation = "Kadar / kandungan",
        correctAnswer = "Kadar / kandungan",
        audioToSpeak = "含量",
        pictureOptions = listOf(
            PictureOption("u152_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u152_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s3_p1_opt2_1", "Kadar / kandungan", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u152_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录",
        targetPinyin = "lù",
        targetTranslation = "Merekam / mencatat",
        correctAnswer = "Merekam / mencatat",
        audioToSpeak = "录",
        pictureOptions = listOf(
            PictureOption("u152_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u152_s3_p1_q3_pc1_opt1", "Merekam / mencatat", "", R.drawable.art_digi_camera, true),
            PictureOption("u152_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u152_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s3_p1_m3_1", "测", "cè", "Mengukur"),
            MatchPairItem("u152_s3_p1_m3_2", "含量", "hánliàng", "Kadar / kandungan"),
            MatchPairItem("u152_s3_p1_m3_3", "录", "lù", "Merekam / mencatat")
        )
    ),

    Exercise(
        id = "u152_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengukur",
        sentenceWithBlank = "测 (________)",
        targetHanzi = "测",
        targetPinyin = "cè",
        correctAnswer = "ce",
        keyboardKeys = listOf("c", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "测"
    ),

    Exercise(
        id = "u152_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kadar / kandungan",
        sentenceWithBlank = "含量 (________)",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        correctAnswer = "hanliang",
        keyboardKeys = listOf("h", "a", "n", "l", "i", "g", "e", "o", "u", "s", "t", "m"),
        audioToSpeak = "含量"
    ),

    Exercise(
        id = "u152_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 给 我 测 体温。",
        targetPinyin = "Yīshēng gěi wǒ cè tǐwēn.",
        targetTranslation = "Dokter mengukur suhu tubuh saya.",
        correctAnswer = "Dokter mengukur suhu tubuh saya.",
        audioToSpeak = "医生给我测体温。",
        options = listOf(
            "Dokter mengukur suhu tubuh saya.",
            "Saat SMA nilai fisikanya paling bagus.",
            "Saya merekam sebuah video.",
            "Kadar vitamin buah ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u152_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 录 了 一段 视频。",
        targetPinyin = "Wǒ lù le yíduàn shìpín.",
        targetTranslation = "Saya merekam sebuah video.",
        correctAnswer = "Saya merekam sebuah video.",
        illustrationRes = 0,
        audioToSpeak = "我录了一段视频。",
        options = listOf(
            "Saya merekam sebuah video.",
            "Ini adalah fakta.",
            "Wartawan segera tiba di lokasi kejadian.",
            "Kita harus mengubah kondisi saat ini."
        )
    ),

    Exercise(
        id = "u152_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter mengukur suhu tubuh saya.",
        targetHanzi = "医生 给 我 测 体温。",
        targetPinyin = "Yīshēng gěi wǒ cè tǐwēn.",
        wordChips = listOf("体温。:tǐwēn.", "给:gěi", "我:wǒ", "医生:Yīshēng", "测:cè"),
        correctAnswer = "医生,给,我,测,体温。",
        illustrationRes = 0,
        audioToSpeak = "医生给我测体温。"
    ),

    Exercise(
        id = "u152_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya merekam sebuah video.",
        targetHanzi = "我 录 了 一段 视频。",
        targetPinyin = "Wǒ lù le yíduàn shìpín.",
        wordChips = listOf("了:le", "录:lù", "我:Wǒ", "一段:yíduàn", "视频。:shìpín."),
        correctAnswer = "我,录,了,一段,视频。",
        audioToSpeak = "我录了一段视频。"
    )
)

val bab152Stage3Part2Exercises = listOf(
    Exercise(
        id = "u152_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        targetTranslation = "Kadar / kandungan",
        correctAnswer = "Kadar / kandungan",
        audioToSpeak = "含量",
        pictureOptions = listOf(
            PictureOption("u152_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u152_s3_p2_opt1_1", "Kadar / kandungan", "", R.drawable.art_body_height, true),
            PictureOption("u152_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u152_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u152_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录",
        targetPinyin = "lù",
        targetTranslation = "Merekam / mencatat",
        correctAnswer = "Merekam / mencatat",
        audioToSpeak = "录",
        pictureOptions = listOf(
            PictureOption("u152_s3_p2_opt2_1", "Merekam / mencatat", "", R.drawable.art_digi_camera, true),
            PictureOption("u152_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测",
        targetPinyin = "cè",
        targetTranslation = "Mengukur",
        correctAnswer = "Mengukur",
        audioToSpeak = "测",
        pictureOptions = listOf(
            PictureOption("u152_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u152_s3_p2_q3_pc1_opt2", "Mengukur", "", R.drawable.art_body_height, true),
            PictureOption("u152_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u152_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s3_p2_m3_1", "测", "cè", "Mengukur"),
            MatchPairItem("u152_s3_p2_m3_2", "含量", "hánliàng", "Kadar / kandungan"),
            MatchPairItem("u152_s3_p2_m3_3", "录", "lù", "Merekam / mencatat")
        )
    ),

    Exercise(
        id = "u152_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kadar / kandungan",
        sentenceWithBlank = "含量 (________)",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        correctAnswer = "hanliang",
        keyboardKeys = listOf("h", "a", "n", "l", "i", "g", "e", "o", "u", "s", "t", "m"),
        audioToSpeak = "含量"
    ),

    Exercise(
        id = "u152_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekam / mencatat",
        sentenceWithBlank = "录 (________)",
        targetHanzi = "录",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "录"
    ),

    Exercise(
        id = "u152_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 水果 维生素 含量 很 高。",
        targetPinyin = "Zhèzhǒng shuǐguǒ wéishēngsù hánliàng hěn gāo.",
        targetTranslation = "Kadar vitamin buah ini sangat tinggi.",
        correctAnswer = "Kadar vitamin buah ini sangat tinggi.",
        audioToSpeak = "这种水果维生素含量很高。",
        options = listOf(
            "Kadar vitamin buah ini sangat tinggi.",
            "Dokter mengukur suhu tubuh saya.",
            "Saya merekam sebuah video.",
            "Tolong bantu ukur tinggi badan saya sebentar."
        )
    ),

    Exercise(
        id = "u152_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 帮 我 测 一下 身高。",
        targetPinyin = "Qǐng bāng wǒ cè yíxià shēngāo.",
        targetTranslation = "Tolong bantu ukur tinggi badan saya sebentar.",
        correctAnswer = "Tolong bantu ukur tinggi badan saya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请帮我测一下身高。",
        options = listOf(
            "Tolong bantu ukur tinggi badan saya sebentar.",
            "Wartawan segera tiba di lokasi kejadian.",
            "Kita harus mengubah kondisi saat ini.",
            "Suasana langsung di konser luar biasa."
        )
    ),

    Exercise(
        id = "u152_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kadar vitamin buah ini sangat tinggi.",
        targetHanzi = "这种 水果 维生素 含量 很 高。",
        targetPinyin = "Zhèzhǒng shuǐguǒ wéishēngsù hánliàng hěn gāo.",
        wordChips = listOf("含量:hánliàng", "维生素:wéishēngsù", "水果:shuǐguǒ", "高。:gāo.", "很:hěn", "这种:Zhèzhǒng"),
        correctAnswer = "这种,水果,维生素,含量,很,高。",
        illustrationRes = 0,
        audioToSpeak = "这种水果维生素含量很高。"
    ),

    Exercise(
        id = "u152_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu ukur tinggi badan saya sebentar.",
        targetHanzi = "请 帮 我 测 一下 身高。",
        targetPinyin = "Qǐng bāng wǒ cè yíxià shēngāo.",
        wordChips = listOf("身高。:shēngāo.", "请:Qǐng", "帮:bāng", "我:wǒ", "一下:yíxià", "测:cè"),
        correctAnswer = "请,帮,我,测,一下,身高。",
        audioToSpeak = "请帮我测一下身高。"
    )
)
