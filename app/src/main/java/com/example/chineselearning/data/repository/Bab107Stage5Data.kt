package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage5Part1Exercises = listOf(
    Exercise(
        id = "u107_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请加热牛奶。",
        targetPinyin = "Qǐng jiārè niúnǎi.",
        targetTranslation = "Tolong panaskan susu.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "加热:jiārè", "牛奶。:niúnǎi."),
        correctAnswer = "请,加热,牛奶。",
        audioToSpeak = "请加热牛奶。"
    ),
    Exercise(
        id = "u107_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "蛋糕热量很高。",
        targetPinyin = "Dàngāo rèliàng hěn gāo.",
        targetTranslation = "Kalori kue sangat tinggi.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蛋糕:Dàngāo", "热量:rèliàng", "很:hěn", "高。:gāo."),
        correctAnswer = "蛋糕,热量,很,高。",
        audioToSpeak = "蛋糕热量很高。"
    ),
    Exercise(
        id = "u107_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请加热牛奶。",
        targetPinyin = "Qǐng jiārè niúnǎi.",
        targetTranslation = "Tolong panaskan susu.",
        sentenceWithBlank = "____ 加热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "牛奶。:niúnǎi.", "加热:jiārè", "蛋糕:Dàngāo"),
        correctAnswer = "请,牛奶。",
        audioToSpeak = "请加热牛奶。"
    ),
    Exercise(
        id = "u107_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "蛋糕热量很高。",
        targetPinyin = "Dàngāo rèliàng hěn gāo.",
        targetTranslation = "Kalori kue sangat tinggi.",
        sentenceWithBlank = "____ 热量 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("蛋糕:Dàngāo", "高。:gāo.", "热量:rèliàng", "很:hěn"),
        correctAnswer = "蛋糕,高。",
        audioToSpeak = "蛋糕热量很高。"
    ),
    Exercise(
        id = "u107_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加热",
        targetPinyin = "jiārè",
        targetTranslation = "Memanaskan",
        correctAnswer = "Memanaskan",
        audioToSpeak = "加热",
        pictureOptions = listOf(
            PictureOption("u107_s5_p1_opt1_1", "Memanaskan", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u107_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u107_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        targetTranslation = "Panas / kalori",
        correctAnswer = "Panas / kalori",
        audioToSpeak = "热量",
        pictureOptions = listOf(
            PictureOption("u107_s5_p1_opt2_1", "Panas / kalori", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u107_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u107_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p1_m3_1", "加热", "jiārè", "Memanaskan"),
            MatchPairItem("u107_s5_p1_m3_2", "热量", "rèliàng", "Panas / kalori")
        )
    ),

    Exercise(
        id = "u107_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memanaskan",
        sentenceWithBlank = "加热 (________)",
        targetHanzi = "加热",
        targetPinyin = "jiārè",
        correctAnswer = "jiare",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "加热"
    ),

    Exercise(
        id = "u107_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panas / kalori",
        sentenceWithBlank = "热量 (________)",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        correctAnswer = "reliang",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "n", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "热量"
    ),

    Exercise(
        id = "u107_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 加热 牛奶。",
        targetPinyin = "Qǐng jiārè niúnǎi.",
        targetTranslation = "Tolong panaskan susu.",
        correctAnswer = "Tolong panaskan susu.",
        audioToSpeak = "请加热牛奶。",
        options = listOf(
            "Tolong panaskan susu.",
            "Kita harus menghadapi hidup dengan optimis.",
            "Dia sangat peka.",
            "Jangan menipuku!"
        )
    ),

    Exercise(
        id = "u107_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "蛋糕 热量 很 高。",
        targetPinyin = "Dàngāo rèliàng hěn gāo.",
        targetTranslation = "Kalori kue sangat tinggi.",
        correctAnswer = "Kalori kue sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "蛋糕热量很高。",
        options = listOf(
            "Kalori kue sangat tinggi.",
            "Nasinya sudah dingin, tolong panaskan sebentar.",
            "Kalori buah-buahan biasanya tidak tinggi.",
            "Aku suka menonton film dokumenter."
        )
    ),

    Exercise(
        id = "u107_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong panaskan susu.",
        targetHanzi = "请 加热 牛奶。",
        targetPinyin = "Qǐng jiārè niúnǎi.",
        wordChips = listOf("请:Qǐng", "加热:jiārè", "牛奶。:niúnǎi."),
        correctAnswer = "请,加热,牛奶。",
        illustrationRes = 0,
        audioToSpeak = "请加热牛奶。"
    ),

    Exercise(
        id = "u107_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalori kue sangat tinggi.",
        targetHanzi = "蛋糕 热量 很 高。",
        targetPinyin = "Dàngāo rèliàng hěn gāo.",
        wordChips = listOf("蛋糕:Dàngāo", "热量:rèliàng", "很:hěn", "高。:gāo."),
        correctAnswer = "蛋糕,热量,很,高。",
        audioToSpeak = "蛋糕热量很高。"
    )
)

val bab107Stage5Part2Exercises = listOf(
    Exercise(
        id = "u107_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        targetTranslation = "Panas / kalori",
        correctAnswer = "Panas / kalori",
        audioToSpeak = "热量",
        pictureOptions = listOf(
            PictureOption("u107_s5_p2_opt1_1", "Panas / kalori", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u107_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u107_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加热",
        targetPinyin = "jiārè",
        targetTranslation = "Memanaskan",
        correctAnswer = "Memanaskan",
        audioToSpeak = "加热",
        pictureOptions = listOf(
            PictureOption("u107_s5_p2_q2_pc1_opt4", "Memanaskan", "", R.drawable.art_weather_hot, true),
            PictureOption("u107_s5_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s5_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s5_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u107_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p2_m2_1", "加热", "jiārè", "Memanaskan"),
            MatchPairItem("u107_s5_p2_m2_2", "热量", "rèliàng", "Panas / kalori")
        )
    ),

    Exercise(
        id = "u107_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panas / kalori",
        sentenceWithBlank = "热量 (________)",
        targetHanzi = "热量",
        targetPinyin = "rèliàng",
        correctAnswer = "reliang",
        keyboardKeys = listOf("r", "e", "l", "i", "a", "n", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "热量"
    ),

    Exercise(
        id = "u107_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭 凉 了， 去 加热 一下。",
        targetPinyin = "Fàn liáng le, qù jiārè yīxià.",
        targetTranslation = "Nasinya sudah dingin, tolong panaskan sebentar.",
        correctAnswer = "Nasinya sudah dingin, tolong panaskan sebentar.",
        audioToSpeak = "饭凉了，去加热一下。",
        options = listOf(
            "Nasinya sudah dingin, tolong panaskan sebentar.",
            "Dia sangat peka.",
            "Jangan menipuku!",
            "Sesama teman baik tidak seharusnya saling menipu."
        )
    ),

    Exercise(
        id = "u107_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水果 的 热量 一般 不 高。",
        targetPinyin = "Shuǐguǒ de rèliàng yībān bù gāo.",
        targetTranslation = "Kalori buah-buahan biasanya tidak tinggi.",
        correctAnswer = "Kalori buah-buahan biasanya tidak tinggi.",
        illustrationRes = 0,
        audioToSpeak = "水果的热量一般不高。",
        options = listOf(
            "Kalori buah-buahan biasanya tidak tinggi.",
            "Nasinya sudah dingin, tolong panaskan sebentar.",
            "Aku suka menonton film dokumenter.",
            "Kota ini sangat makmur."
        )
    ),

    Exercise(
        id = "u107_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nasinya sudah dingin, tolong panaskan sebentar.",
        targetHanzi = "饭 凉 了， 去 加热 一下。",
        targetPinyin = "Fàn liáng le, qù jiārè yīxià.",
        wordChips = listOf("饭:Fàn", "一下。:yīxià.", "加热:jiārè", "凉:liáng", "去:qù", "了，:le,"),
        correctAnswer = "饭,凉,了，,去,加热,一下。",
        illustrationRes = 0,
        audioToSpeak = "饭凉了，去加热一下。"
    ),

    Exercise(
        id = "u107_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalori buah-buahan biasanya tidak tinggi.",
        targetHanzi = "水果 的 热量 一般 不 高。",
        targetPinyin = "Shuǐguǒ de rèliàng yībān bù gāo.",
        wordChips = listOf("的:de", "一般:yībān", "不:bù", "高。:gāo.", "水果:Shuǐguǒ", "热量:rèliàng"),
        correctAnswer = "水果,的,热量,一般,不,高。",
        audioToSpeak = "水果的热量一般不高。"
    )
)
