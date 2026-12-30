package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage5Part1Exercises = listOf(
    Exercise(
        id = "u179_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那里风景极其美。",
        targetPinyin = "Nà lǐ fēngjǐng jíqí měi.",
        targetTranslation = "Pemandangan di sana amat sangat indah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("极其:jíqí", "风景:fēngjǐng", "美。:měi.", "那:Nà", "里:lǐ"),
        correctAnswer = "那,里,风景,极其,美。",
        audioToSpeak = "那里风景极其美。"
    ),
    Exercise(
        id = "u179_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道菜相当好吃。",
        targetPinyin = "Zhè dào cài xiāngdāng hǎochī.",
        targetTranslation = "Masakan ini lumayan enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("菜:cài", "道:dào", "好吃。:hǎochī.", "相当:xiāngdāng", "这:Zhè"),
        correctAnswer = "这,道,菜,相当,好吃。",
        audioToSpeak = "这道菜相当好吃。"
    ),
    Exercise(
        id = "u179_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那里风景极其美。",
        targetPinyin = "Nà lǐ fēngjǐng jíqí měi.",
        targetTranslation = "Pemandangan di sana amat sangat indah.",
        sentenceWithBlank = "____ 里 风景 极其 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "美。:měi.", "极其:jíqí", "风景:fēngjǐng"),
        correctAnswer = "那,美。",
        audioToSpeak = "那里风景极其美。"
    ),
    Exercise(
        id = "u179_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道菜相当好吃。",
        targetPinyin = "Zhè dào cài xiāngdāng hǎochī.",
        targetTranslation = "Masakan ini lumayan enak.",
        sentenceWithBlank = "____ 道 菜 相当 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好吃。:hǎochī.", "菜:cài", "道:dào"),
        correctAnswer = "这,好吃。",
        audioToSpeak = "这道菜相当好吃。"
    ),
    Exercise(
        id = "u179_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极其",
        targetPinyin = "jíqí",
        targetTranslation = "sangat, amat sangat",
        correctAnswer = "sangat, amat sangat",
        audioToSpeak = "极其",
        pictureOptions = listOf(
            PictureOption("u179_s5_p1_opt1_1", "sangat, amat sangat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u179_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u179_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        targetTranslation = "berlebihan, melampaui batas",
        correctAnswer = "berlebihan, melampaui batas",
        audioToSpeak = "过度",
        pictureOptions = listOf(
            PictureOption("u179_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s5_p1_opt2_1", "berlebihan, melampaui batas", "", R.drawable.art_gram_future, true),
            PictureOption("u179_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相当",
        targetPinyin = "xiāngdāng",
        targetTranslation = "cukup, lumayan; sepadan",
        correctAnswer = "cukup, lumayan; sepadan",
        audioToSpeak = "相当",
        pictureOptions = listOf(
            PictureOption("u179_s5_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s5_p1_q3_pc1_opt1", "cukup, lumayan; sepadan", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u179_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s5_p1_m3_1", "极其", "jíqí", "sangat, amat sangat"),
            MatchPairItem("u179_s5_p1_m3_2", "过度", "guòdù", "berlebihan, melampaui batas"),
            MatchPairItem("u179_s5_p1_m3_3", "相当", "xiāngdāng", "cukup, lumayan; sepadan")
        )
    ),

    Exercise(
        id = "u179_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat, amat sangat",
        sentenceWithBlank = "极其 (________)",
        targetHanzi = "极其",
        targetPinyin = "jíqí",
        correctAnswer = "jiqi",
        keyboardKeys = listOf("j", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "极其"
    ),

    Exercise(
        id = "u179_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan, melampaui batas",
        sentenceWithBlank = "过度 (________)",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        correctAnswer = "guodu",
        keyboardKeys = listOf("g", "u", "o", "d", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "过度"
    ),

    Exercise(
        id = "u179_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 里 风景 极其 美。",
        targetPinyin = "Nà lǐ fēngjǐng jíqí měi.",
        targetTranslation = "Pemandangan di sana amat sangat indah.",
        correctAnswer = "Pemandangan di sana amat sangat indah.",
        audioToSpeak = "那里风景极其美。",
        options = listOf(
            "Pemandangan di sana amat sangat indah.",
            "Tingkat kesulitan membaca buku ini tidak tinggi.",
            "Sinar matahari di luar sangat terik.",
            "Olahraga dapat memperkuat daya tahan tubuh."
        )
    ),

    Exercise(
        id = "u179_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 道 菜 相当 好吃。",
        targetPinyin = "Zhè dào cài xiāngdāng hǎochī.",
        targetTranslation = "Masakan ini lumayan enak.",
        correctAnswer = "Masakan ini lumayan enak.",
        illustrationRes = 0,
        audioToSpeak = "这道菜相当好吃。",
        options = listOf(
            "Masakan ini lumayan enak.",
            "Bekerja berlebihan tidak baik untuk tubuh.",
            "Bahasa Mandarinnya diucapkan cukup lancar.",
            "Cuaca hari ini cukup panas."
        )
    ),

    Exercise(
        id = "u179_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di sana amat sangat indah.",
        targetHanzi = "那 里 风景 极其 美。",
        targetPinyin = "Nà lǐ fēngjǐng jíqí měi.",
        wordChips = listOf("极其:jíqí", "风景:fēngjǐng", "美。:měi.", "那:Nà", "里:lǐ"),
        correctAnswer = "那,里,风景,极其,美。",
        illustrationRes = 0,
        audioToSpeak = "那里风景极其美。"
    ),

    Exercise(
        id = "u179_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan ini lumayan enak.",
        targetHanzi = "这 道 菜 相当 好吃。",
        targetPinyin = "Zhè dào cài xiāngdāng hǎochī.",
        wordChips = listOf("菜:cài", "道:dào", "好吃。:hǎochī.", "相当:xiāngdāng", "这:Zhè"),
        correctAnswer = "这,道,菜,相当,好吃。",
        audioToSpeak = "这道菜相当好吃。"
    )
)

val bab179Stage5Part2Exercises = listOf(
    Exercise(
        id = "u179_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        targetTranslation = "berlebihan, melampaui batas",
        correctAnswer = "berlebihan, melampaui batas",
        audioToSpeak = "过度",
        pictureOptions = listOf(
            PictureOption("u179_s5_p2_opt1_1", "berlebihan, melampaui batas", "", R.drawable.art_gram_future, true),
            PictureOption("u179_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u179_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相当",
        targetPinyin = "xiāngdāng",
        targetTranslation = "cukup, lumayan; sepadan",
        correctAnswer = "cukup, lumayan; sepadan",
        audioToSpeak = "相当",
        pictureOptions = listOf(
            PictureOption("u179_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s5_p2_opt2_1", "cukup, lumayan; sepadan", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u179_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极其",
        targetPinyin = "jíqí",
        targetTranslation = "sangat, amat sangat",
        correctAnswer = "sangat, amat sangat",
        audioToSpeak = "极其",
        pictureOptions = listOf(
            PictureOption("u179_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u179_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s5_p2_q3_pc1_opt3", "sangat, amat sangat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u179_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u179_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s5_p2_m3_1", "极其", "jíqí", "sangat, amat sangat"),
            MatchPairItem("u179_s5_p2_m3_2", "过度", "guòdù", "berlebihan, melampaui batas"),
            MatchPairItem("u179_s5_p2_m3_3", "相当", "xiāngdāng", "cukup, lumayan; sepadan")
        )
    ),

    Exercise(
        id = "u179_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan, melampaui batas",
        sentenceWithBlank = "过度 (________)",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        correctAnswer = "guodu",
        keyboardKeys = listOf("g", "u", "o", "d", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "过度"
    ),

    Exercise(
        id = "u179_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup, lumayan; sepadan",
        sentenceWithBlank = "相当 (________)",
        targetHanzi = "相当",
        targetPinyin = "xiāngdāng",
        correctAnswer = "xiangdang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相当"
    ),

    Exercise(
        id = "u179_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过度 工作 对 身体 不 好。",
        targetPinyin = "Guòdù gōngzuò duì shēntǐ bù hǎo.",
        targetTranslation = "Bekerja berlebihan tidak baik untuk tubuh.",
        correctAnswer = "Bekerja berlebihan tidak baik untuk tubuh.",
        audioToSpeak = "过度工作对身体不好。",
        options = listOf(
            "Bekerja berlebihan tidak baik untuk tubuh.",
            "Sinar matahari di luar sangat terik.",
            "Olahraga dapat memperkuat daya tahan tubuh.",
            "Intensitas olahraga hari ini sangat besar."
        )
    ),

    Exercise(
        id = "u179_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 中文 说得 相当 流利。",
        targetPinyin = "Tā de Zhōngwén shuōde xiāngdāng liúlì.",
        targetTranslation = "Bahasa Mandarinnya diucapkan cukup lancar.",
        correctAnswer = "Bahasa Mandarinnya diucapkan cukup lancar.",
        illustrationRes = 0,
        audioToSpeak = "他的中文说得相当流利。",
        options = listOf(
            "Bahasa Mandarinnya diucapkan cukup lancar.",
            "Bekerja berlebihan tidak baik untuk tubuh.",
            "Cuaca hari ini cukup panas.",
            "Orang-orang lainnya semuanya sudah datang."
        )
    ),

    Exercise(
        id = "u179_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bekerja berlebihan tidak baik untuk tubuh.",
        targetHanzi = "过度 工作 对 身体 不 好。",
        targetPinyin = "Guòdù gōngzuò duì shēntǐ bù hǎo.",
        wordChips = listOf("对:duì", "工作:gōngzuò", "过度:Guòdù", "好。:hǎo.", "身体:shēntǐ", "不:bù"),
        correctAnswer = "过度,工作,对,身体,不,好。",
        illustrationRes = 0,
        audioToSpeak = "过度工作对身体不好。"
    ),

    Exercise(
        id = "u179_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarinnya diucapkan cukup lancar.",
        targetHanzi = "他 的 中文 说得 相当 流利。",
        targetPinyin = "Tā de Zhōngwén shuōde xiāngdāng liúlì.",
        wordChips = listOf("中文:Zhōngwén", "相当:xiāngdāng", "的:de", "他:Tā", "说得:shuōde", "流利。:liúlì."),
        correctAnswer = "他,的,中文,说得,相当,流利。",
        audioToSpeak = "他的中文说得相当流利。"
    )
)
