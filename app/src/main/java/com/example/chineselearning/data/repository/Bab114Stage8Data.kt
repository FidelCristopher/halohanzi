package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage8Part1Exercises = listOf(
    Exercise(
        id = "u114_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个梨很甜。",
        targetPinyin = "Zhè ge lí hěn tián.",
        targetTranslation = "Buah pir ini sangat manis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("个:ge", "这:Zhè", "梨:lí", "很:hěn", "甜。:tián."),
        correctAnswer = "这,个,梨,很,甜。",
        audioToSpeak = "这个梨很甜。"
    ),
    Exercise(
        id = "u114_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "把照片贴墙上。",
        targetPinyin = "Bǎ zhàopiàn tiē qiáng shàng.",
        targetTranslation = "Tempelkan foto di dinding.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("把:Bǎ", "墙:qiáng", "贴:tiē", "照片:zhàopiàn", "上。:shàng."),
        correctAnswer = "把,照片,贴,墙,上。",
        audioToSpeak = "把照片贴墙上。"
    ),
    Exercise(
        id = "u114_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个梨很甜。",
        targetPinyin = "Zhè ge lí hěn tián.",
        targetTranslation = "Buah pir ini sangat manis.",
        sentenceWithBlank = "____ 个 梨 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "甜。:tián.", "个:ge", "梨:lí"),
        correctAnswer = "这,甜。",
        audioToSpeak = "这个梨很甜。"
    ),
    Exercise(
        id = "u114_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "把照片贴墙上。",
        targetPinyin = "Bǎ zhàopiàn tiē qiáng shàng.",
        targetTranslation = "Tempelkan foto di dinding.",
        sentenceWithBlank = "____ 照片 贴 墙 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("把:Bǎ", "上。:shàng.", "墙:qiáng", "贴:tiē"),
        correctAnswer = "把,上。",
        audioToSpeak = "把照片贴墙上。"
    ),
    Exercise(
        id = "u114_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梨",
        targetPinyin = "lí",
        targetTranslation = "Buah pir",
        correctAnswer = "Buah pir",
        audioToSpeak = "梨",
        pictureOptions = listOf(
            PictureOption("u114_s8_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s8_p1_opt1_1", "Buah pir", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u114_s8_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s8_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u114_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        targetTranslation = "Menempelkan",
        correctAnswer = "Menempelkan",
        audioToSpeak = "贴",
        pictureOptions = listOf(
            PictureOption("u114_s8_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u114_s8_p1_opt2_1", "Menempelkan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u114_s8_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u114_s8_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u114_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s8_p1_m3_1", "梨", "lí", "Buah pir"),
            MatchPairItem("u114_s8_p1_m3_2", "贴", "tiē", "Menempelkan")
        )
    ),

    Exercise(
        id = "u114_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buah pir",
        sentenceWithBlank = "梨 (________)",
        targetHanzi = "梨",
        targetPinyin = "lí",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "梨"
    ),

    Exercise(
        id = "u114_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menempelkan",
        sentenceWithBlank = "贴 (________)",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        correctAnswer = "tie",
        keyboardKeys = listOf("t", "i", "e", "a", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "贴"
    ),

    Exercise(
        id = "u114_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 梨 很 甜。",
        targetPinyin = "Zhè ge lí hěn tián.",
        targetTranslation = "Buah pir ini sangat manis.",
        correctAnswer = "Buah pir ini sangat manis.",
        audioToSpeak = "这个梨很甜。",
        options = listOf(
            "Buah pir ini sangat manis.",
            "Kedua hal ini saling berkaitan.",
            "Tolong siapkan semua dokumen yang berkaitan.",
            "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana."
        )
    ),

    Exercise(
        id = "u114_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "把 照片 贴 墙 上。",
        targetPinyin = "Bǎ zhàopiàn tiē qiáng shàng.",
        targetTranslation = "Tempelkan foto di dinding.",
        correctAnswer = "Tempelkan foto di dinding.",
        illustrationRes = 0,
        audioToSpeak = "把照片贴墙上。",
        options = listOf(
            "Tempelkan foto di dinding.",
            "Sebelum meninggalkan ruangan harap matikan komputer.",
            "Maaf, aku ganti kamu dengan gelas baru.",
            "Buah pir ini sangat manis."
        )
    ),

    Exercise(
        id = "u114_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah pir ini sangat manis.",
        targetHanzi = "这 个 梨 很 甜。",
        targetPinyin = "Zhè ge lí hěn tián.",
        wordChips = listOf("个:ge", "这:Zhè", "梨:lí", "很:hěn", "甜。:tián."),
        correctAnswer = "这,个,梨,很,甜。",
        illustrationRes = 0,
        audioToSpeak = "这个梨很甜。"
    ),

    Exercise(
        id = "u114_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tempelkan foto di dinding.",
        targetHanzi = "把 照片 贴 墙 上。",
        targetPinyin = "Bǎ zhàopiàn tiē qiáng shàng.",
        wordChips = listOf("把:Bǎ", "墙:qiáng", "贴:tiē", "照片:zhàopiàn", "上。:shàng."),
        correctAnswer = "把,照片,贴,墙,上。",
        audioToSpeak = "把照片贴墙上。"
    )
)

val bab114Stage8Part2Exercises = listOf(
    Exercise(
        id = "u114_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        targetTranslation = "Menempelkan",
        correctAnswer = "Menempelkan",
        audioToSpeak = "贴",
        pictureOptions = listOf(
            PictureOption("u114_s8_p2_opt1_1", "Menempelkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u114_s8_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s8_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s8_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u114_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梨",
        targetPinyin = "lí",
        targetTranslation = "Buah pir",
        correctAnswer = "Buah pir",
        audioToSpeak = "梨",
        pictureOptions = listOf(
            PictureOption("u114_s8_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s8_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s8_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s8_p2_q2_pc1_opt2", "Buah pir", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u114_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s8_p2_m2_1", "梨", "lí", "Buah pir"),
            MatchPairItem("u114_s8_p2_m2_2", "贴", "tiē", "Menempelkan")
        )
    ),

    Exercise(
        id = "u114_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menempelkan",
        sentenceWithBlank = "贴 (________)",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        correctAnswer = "tie",
        keyboardKeys = listOf("t", "i", "e", "a", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "贴"
    ),

    Exercise(
        id = "u114_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 买 了 很多 新鲜 梨。",
        targetPinyin = "Māma mǎi le hěnduō xīnxiān lí.",
        targetTranslation = "Ibu membeli banyak buah pir segar.",
        correctAnswer = "Ibu membeli banyak buah pir segar.",
        audioToSpeak = "妈妈买了很多新鲜梨。",
        options = listOf(
            "Ibu membeli banyak buah pir segar.",
            "Tolong siapkan semua dokumen yang berkaitan.",
            "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
            "Guru memberiku penghargaan."
        )
    ),

    Exercise(
        id = "u114_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过年 大家 在 门上 贴 福字。",
        targetPinyin = "Guònián dàjiā zài ménshàng tiē fúzì.",
        targetTranslation = "Saat Tahun Baru semua orang menempel huruf Fu di pintu.",
        correctAnswer = "Saat Tahun Baru semua orang menempel huruf Fu di pintu.",
        illustrationRes = 0,
        audioToSpeak = "过年大家在门上贴福字。",
        options = listOf(
            "Saat Tahun Baru semua orang menempel huruf Fu di pintu.",
            "Maaf, aku ganti kamu dengan gelas baru.",
            "Buah pir ini sangat manis.",
            "Tempelkan foto di dinding."
        )
    ),

    Exercise(
        id = "u114_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membeli banyak buah pir segar.",
        targetHanzi = "妈妈 买 了 很多 新鲜 梨。",
        targetPinyin = "Māma mǎi le hěnduō xīnxiān lí.",
        wordChips = listOf("买:mǎi", "了:le", "梨。:lí.", "很多:hěnduō", "妈妈:Māma", "新鲜:xīnxiān"),
        correctAnswer = "妈妈,买,了,很多,新鲜,梨。",
        illustrationRes = 0,
        audioToSpeak = "妈妈买了很多新鲜梨。"
    ),

    Exercise(
        id = "u114_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Tahun Baru semua orang menempel huruf Fu di pintu.",
        targetHanzi = "过年 大家 在 门上 贴 福字。",
        targetPinyin = "Guònián dàjiā zài ménshàng tiē fúzì.",
        wordChips = listOf("福字。:fúzì.", "过年:Guònián", "在:zài", "贴:tiē", "大家:dàjiā", "门上:ménshàng"),
        correctAnswer = "过年,大家,在,门上,贴,福字。",
        audioToSpeak = "过年大家在门上贴福字。"
    )
)
