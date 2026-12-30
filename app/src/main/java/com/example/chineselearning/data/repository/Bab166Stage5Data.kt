package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage5Part1Exercises = listOf(
    Exercise(
        id = "u166_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的设施很好。",
        targetPinyin = "Zhèlǐ de shèshī hěnhǎo.",
        targetTranslation = "Fasilitas di sini sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "很好。:hěnhǎo.", "设施:shèshī", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,设施,很好。",
        audioToSpeak = "这里的设施很好。"
    ),
    Exercise(
        id = "u166_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这东西很臭。",
        targetPinyin = "Zhè dōngxi hěn chòu.",
        targetTranslation = "Benda ini sangat bau.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "臭。:chòu.", "东西:dōngxi", "这:Zhè"),
        correctAnswer = "这,东西,很,臭。",
        audioToSpeak = "这东西很臭。"
    ),
    Exercise(
        id = "u166_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的设施很好。",
        targetPinyin = "Zhèlǐ de shèshī hěnhǎo.",
        targetTranslation = "Fasilitas di sini sangat bagus.",
        sentenceWithBlank = "____ 的 设施 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "很好。:hěnhǎo.", "的:de", "设施:shèshī"),
        correctAnswer = "这里,很好。",
        audioToSpeak = "这里的设施很好。"
    ),
    Exercise(
        id = "u166_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这东西很臭。",
        targetPinyin = "Zhè dōngxi hěn chòu.",
        targetTranslation = "Benda ini sangat bau.",
        sentenceWithBlank = "____ 东西 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "臭。:chòu.", "很:hěn", "东西:dōngxi"),
        correctAnswer = "这,臭。",
        audioToSpeak = "这东西很臭。"
    ),
    Exercise(
        id = "u166_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设施",
        targetPinyin = "shèshī",
        targetTranslation = "Fasilitas",
        correctAnswer = "Fasilitas",
        audioToSpeak = "设施",
        pictureOptions = listOf(
            PictureOption("u166_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s5_p1_opt1_1", "Fasilitas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u166_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u166_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        targetTranslation = "Langkah / tindakan",
        correctAnswer = "Langkah / tindakan",
        audioToSpeak = "措施",
        pictureOptions = listOf(
            PictureOption("u166_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u166_s5_p1_opt2_1", "Langkah / tindakan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u166_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u166_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "臭",
        targetPinyin = "chòu",
        targetTranslation = "Bau / berbau tidak sedap",
        correctAnswer = "Bau / berbau tidak sedap",
        audioToSpeak = "臭",
        pictureOptions = listOf(
            PictureOption("u166_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u166_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s5_p1_q3_pc1_opt2", "Bau / berbau tidak sedap", "", R.drawable.art_body_nose, true),
            PictureOption("u166_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u166_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s5_p1_m3_1", "设施", "shèshī", "Fasilitas"),
            MatchPairItem("u166_s5_p1_m3_2", "措施", "cuòshī", "Langkah / tindakan"),
            MatchPairItem("u166_s5_p1_m3_3", "臭", "chòu", "Bau / berbau tidak sedap")
        )
    ),

    Exercise(
        id = "u166_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Fasilitas",
        sentenceWithBlank = "设施 (________)",
        targetHanzi = "设施",
        targetPinyin = "shèshī",
        correctAnswer = "sheshi",
        keyboardKeys = listOf("s", "h", "e", "i", "a", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "设施"
    ),

    Exercise(
        id = "u166_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langkah / tindakan",
        sentenceWithBlank = "措施 (________)",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        correctAnswer = "cuoshi",
        keyboardKeys = listOf("c", "u", "o", "s", "h", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "措施"
    ),

    Exercise(
        id = "u166_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 设施 很好。",
        targetPinyin = "Zhèlǐ de shèshī hěnhǎo.",
        targetTranslation = "Fasilitas di sini sangat bagus.",
        correctAnswer = "Fasilitas di sini sangat bagus.",
        audioToSpeak = "这里的设施很好。",
        options = listOf(
            "Fasilitas di sini sangat bagus.",
            "Di sini tahun depan akan dibangun taman baru.",
            "Gedung bertingkat ini sangat tinggi.",
            "Kita pergi jalan-jalan ke alun-alun."
        )
    ),

    Exercise(
        id = "u166_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 东西 很 臭。",
        targetPinyin = "Zhè dōngxi hěn chòu.",
        targetTranslation = "Benda ini sangat bau.",
        correctAnswer = "Benda ini sangat bau.",
        illustrationRes = 0,
        audioToSpeak = "这东西很臭。",
        options = listOf(
            "Benda ini sangat bau.",
            "Kita harus memikirkan sebuah langkah yang baik.",
            "Fasilitas di dalam taman semuanya sangat baru.",
            "Cakupan ini sangat besar."
        )
    ),

    Exercise(
        id = "u166_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fasilitas di sini sangat bagus.",
        targetHanzi = "这里 的 设施 很好。",
        targetPinyin = "Zhèlǐ de shèshī hěnhǎo.",
        wordChips = listOf("的:de", "很好。:hěnhǎo.", "设施:shèshī", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,设施,很好。",
        illustrationRes = 0,
        audioToSpeak = "这里的设施很好。"
    ),

    Exercise(
        id = "u166_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Benda ini sangat bau.",
        targetHanzi = "这 东西 很 臭。",
        targetPinyin = "Zhè dōngxi hěn chòu.",
        wordChips = listOf("很:hěn", "臭。:chòu.", "东西:dōngxi", "这:Zhè"),
        correctAnswer = "这,东西,很,臭。",
        audioToSpeak = "这东西很臭。"
    )
)

val bab166Stage5Part2Exercises = listOf(
    Exercise(
        id = "u166_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        targetTranslation = "Langkah / tindakan",
        correctAnswer = "Langkah / tindakan",
        audioToSpeak = "措施",
        pictureOptions = listOf(
            PictureOption("u166_s5_p2_opt1_1", "Langkah / tindakan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u166_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u166_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "臭",
        targetPinyin = "chòu",
        targetTranslation = "Bau / berbau tidak sedap",
        correctAnswer = "Bau / berbau tidak sedap",
        audioToSpeak = "臭",
        pictureOptions = listOf(
            PictureOption("u166_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s5_p2_opt2_1", "Bau / berbau tidak sedap", "", R.drawable.art_body_nose, true),
            PictureOption("u166_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u166_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u166_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设施",
        targetPinyin = "shèshī",
        targetTranslation = "Fasilitas",
        correctAnswer = "Fasilitas",
        audioToSpeak = "设施",
        pictureOptions = listOf(
            PictureOption("u166_s5_p2_q3_pc1_opt2", "Fasilitas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u166_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u166_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s5_p2_m3_1", "设施", "shèshī", "Fasilitas"),
            MatchPairItem("u166_s5_p2_m3_2", "措施", "cuòshī", "Langkah / tindakan"),
            MatchPairItem("u166_s5_p2_m3_3", "臭", "chòu", "Bau / berbau tidak sedap")
        )
    ),

    Exercise(
        id = "u166_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langkah / tindakan",
        sentenceWithBlank = "措施 (________)",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        correctAnswer = "cuoshi",
        keyboardKeys = listOf("c", "u", "o", "s", "h", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "措施"
    ),

    Exercise(
        id = "u166_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bau / berbau tidak sedap",
        sentenceWithBlank = "臭 (________)",
        targetHanzi = "臭",
        targetPinyin = "chòu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "臭"
    ),

    Exercise(
        id = "u166_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 想 一个 好 措施。",
        targetPinyin = "Wǒmen yào xiǎng yígè hǎo cuòshī.",
        targetTranslation = "Kita harus memikirkan sebuah langkah yang baik.",
        correctAnswer = "Kita harus memikirkan sebuah langkah yang baik.",
        audioToSpeak = "我们要想一个好措施。",
        options = listOf(
            "Kita harus memikirkan sebuah langkah yang baik.",
            "Gedung bertingkat ini sangat tinggi.",
            "Kita pergi jalan-jalan ke alun-alun.",
            "Saya sangat menyukai bangunan di sini."
        )
    ),

    Exercise(
        id = "u166_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 里 的 设施 都 很新。",
        targetPinyin = "Gōngyuán lǐ de shèshī dōu hěnxīn.",
        targetTranslation = "Fasilitas di dalam taman semuanya sangat baru.",
        correctAnswer = "Fasilitas di dalam taman semuanya sangat baru.",
        illustrationRes = 0,
        audioToSpeak = "公园里的设施都很新。",
        options = listOf(
            "Fasilitas di dalam taman semuanya sangat baru.",
            "Kita harus memikirkan sebuah langkah yang baik.",
            "Cakupan ini sangat besar.",
            "Minatnya sangat luas."
        )
    ),

    Exercise(
        id = "u166_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memikirkan sebuah langkah yang baik.",
        targetHanzi = "我们 要 想 一个 好 措施。",
        targetPinyin = "Wǒmen yào xiǎng yígè hǎo cuòshī.",
        wordChips = listOf("一个:yígè", "要:yào", "我们:Wǒmen", "措施。:cuòshī.", "好:hǎo", "想:xiǎng"),
        correctAnswer = "我们,要,想,一个,好,措施。",
        illustrationRes = 0,
        audioToSpeak = "我们要想一个好措施。"
    ),

    Exercise(
        id = "u166_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fasilitas di dalam taman semuanya sangat baru.",
        targetHanzi = "公园 里 的 设施 都 很新。",
        targetPinyin = "Gōngyuán lǐ de shèshī dōu hěnxīn.",
        wordChips = listOf("很新。:hěnxīn.", "都:dōu", "的:de", "设施:shèshī", "里:lǐ", "公园:Gōngyuán"),
        correctAnswer = "公园,里,的,设施,都,很新。",
        audioToSpeak = "公园里的设施都很新。"
    )
)
