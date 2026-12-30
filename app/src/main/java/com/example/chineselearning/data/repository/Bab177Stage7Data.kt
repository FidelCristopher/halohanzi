package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage7Part1Exercises = listOf(
    Exercise(
        id = "u177_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想更换新手机。",
        targetPinyin = "Wǒ xiǎng gēnghuàn xīn shǒujī.",
        targetTranslation = "Saya ingin mengganti dengan ponsel baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "更换:gēnghuàn", "想:xiǎng", "我:Wǒ", "手机。:shǒujī."),
        correctAnswer = "我,想,更换,新,手机。",
        audioToSpeak = "我想更换新手机。"
    ),
    Exercise(
        id = "u177_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天有降水。",
        targetPinyin = "Jīntiān yǒu jiàngshuǐ.",
        targetTranslation = "Hari ini ada curah hujan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "降水。:jiàngshuǐ.", "今天:Jīntiān"),
        correctAnswer = "今天,有,降水。",
        audioToSpeak = "今天有降水。"
    ),
    Exercise(
        id = "u177_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想更换新手机。",
        targetPinyin = "Wǒ xiǎng gēnghuàn xīn shǒujī.",
        targetTranslation = "Saya ingin mengganti dengan ponsel baru.",
        sentenceWithBlank = "____ 想 更换 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "手机。:shǒujī.", "新:xīn", "更换:gēnghuàn"),
        correctAnswer = "我,手机。",
        audioToSpeak = "我想更换新手机。"
    ),
    Exercise(
        id = "u177_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天有降水。",
        targetPinyin = "Jīntiān yǒu jiàngshuǐ.",
        targetTranslation = "Hari ini ada curah hujan.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "降水。:jiàngshuǐ.", "有:yǒu", "新:xīn"),
        correctAnswer = "今天,降水。",
        audioToSpeak = "今天有降水。"
    ),
    Exercise(
        id = "u177_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更换",
        targetPinyin = "gēnghuàn",
        targetTranslation = "mengganti, menukar",
        correctAnswer = "mengganti, menukar",
        audioToSpeak = "更换",
        pictureOptions = listOf(
            PictureOption("u177_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u177_s7_p1_opt1_1", "mengganti, menukar", "", R.drawable.art_edu_notebook, true),
            PictureOption("u177_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u177_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        targetTranslation = "curah hujan, presipitasi",
        correctAnswer = "curah hujan, presipitasi",
        audioToSpeak = "降水",
        pictureOptions = listOf(
            PictureOption("u177_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u177_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s7_p1_opt2_1", "curah hujan, presipitasi", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u177_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s7_p1_m3_1", "更换", "gēnghuàn", "mengganti, menukar"),
            MatchPairItem("u177_s7_p1_m3_2", "降水", "jiàngshuǐ", "curah hujan, presipitasi")
        )
    ),

    Exercise(
        id = "u177_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganti, menukar",
        sentenceWithBlank = "更换 (________)",
        targetHanzi = "更换",
        targetPinyin = "gēnghuàn",
        correctAnswer = "genghuan",
        keyboardKeys = listOf("g", "e", "n", "h", "u", "a", "i", "o", "s", "t", "l", "m"),
        audioToSpeak = "更换"
    ),

    Exercise(
        id = "u177_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "curah hujan, presipitasi",
        sentenceWithBlank = "降水 (________)",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        correctAnswer = "jiangshui",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "降水"
    ),

    Exercise(
        id = "u177_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 更换 新 手机。",
        targetPinyin = "Wǒ xiǎng gēnghuàn xīn shǒujī.",
        targetTranslation = "Saya ingin mengganti dengan ponsel baru.",
        correctAnswer = "Saya ingin mengganti dengan ponsel baru.",
        audioToSpeak = "我想更换新手机。",
        options = listOf(
            "Saya ingin mengganti dengan ponsel baru.",
            "Mereka sedang mengembangkan sebuah ponsel baru.",
            "Transportasi di sini sangat maju.",
            "Besok saya pergi melihat pameran."
        )
    ),

    Exercise(
        id = "u177_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 有 降水。",
        targetPinyin = "Jīntiān yǒu jiàngshuǐ.",
        targetTranslation = "Hari ini ada curah hujan.",
        correctAnswer = "Hari ini ada curah hujan.",
        illustrationRes = 0,
        audioToSpeak = "今天有降水。",
        options = listOf(
            "Hari ini ada curah hujan.",
            "Makanan yang kedaluwarsa tidak boleh dimakan lagi.",
            "Saya ingin mengganti dengan ponsel baru.",
            "Kata sandi ini perlu sering diganti."
        )
    ),

    Exercise(
        id = "u177_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin mengganti dengan ponsel baru.",
        targetHanzi = "我 想 更换 新 手机。",
        targetPinyin = "Wǒ xiǎng gēnghuàn xīn shǒujī.",
        wordChips = listOf("新:xīn", "更换:gēnghuàn", "想:xiǎng", "我:Wǒ", "手机。:shǒujī."),
        correctAnswer = "我,想,更换,新,手机。",
        illustrationRes = 0,
        audioToSpeak = "我想更换新手机。"
    ),

    Exercise(
        id = "u177_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini ada curah hujan.",
        targetHanzi = "今天 有 降水。",
        targetPinyin = "Jīntiān yǒu jiàngshuǐ.",
        wordChips = listOf("有:yǒu", "降水。:jiàngshuǐ.", "今天:Jīntiān"),
        correctAnswer = "今天,有,降水。",
        audioToSpeak = "今天有降水。"
    )
)

val bab177Stage7Part2Exercises = listOf(
    Exercise(
        id = "u177_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        targetTranslation = "curah hujan, presipitasi",
        correctAnswer = "curah hujan, presipitasi",
        audioToSpeak = "降水",
        pictureOptions = listOf(
            PictureOption("u177_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s7_p2_opt1_1", "curah hujan, presipitasi", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u177_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更换",
        targetPinyin = "gēnghuàn",
        targetTranslation = "mengganti, menukar",
        correctAnswer = "mengganti, menukar",
        audioToSpeak = "更换",
        pictureOptions = listOf(
            PictureOption("u177_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u177_s7_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s7_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s7_p2_q2_pc1_opt4", "mengganti, menukar", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u177_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s7_p2_m2_1", "更换", "gēnghuàn", "mengganti, menukar"),
            MatchPairItem("u177_s7_p2_m2_2", "降水", "jiàngshuǐ", "curah hujan, presipitasi")
        )
    ),

    Exercise(
        id = "u177_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "curah hujan, presipitasi",
        sentenceWithBlank = "降水 (________)",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        correctAnswer = "jiangshui",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "降水"
    ),

    Exercise(
        id = "u177_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 密码 需要 经常 更换。",
        targetPinyin = "Zhè gè mìmǎ xūyào jīngcháng gēnghuàn.",
        targetTranslation = "Kata sandi ini perlu sering diganti.",
        correctAnswer = "Kata sandi ini perlu sering diganti.",
        audioToSpeak = "这个密码需要经常更换。",
        options = listOf(
            "Kata sandi ini perlu sering diganti.",
            "Transportasi di sini sangat maju.",
            "Besok saya pergi melihat pameran.",
            "Setiap orang memiliki kelebihannya sendiri."
        )
    ),

    Exercise(
        id = "u177_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 夏天 的 降水 特别 多。",
        targetPinyin = "Jīnnián xiàtiān de jiàngshuǐ tèbié duō.",
        targetTranslation = "Curah hujan musim panas tahun ini sangat banyak.",
        correctAnswer = "Curah hujan musim panas tahun ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "今年夏天的降水特别多。",
        options = listOf(
            "Curah hujan musim panas tahun ini sangat banyak.",
            "Saya ingin mengganti dengan ponsel baru.",
            "Hari ini ada curah hujan.",
            "Kata sandi ini perlu sering diganti."
        )
    ),

    Exercise(
        id = "u177_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata sandi ini perlu sering diganti.",
        targetHanzi = "这 个 密码 需要 经常 更换。",
        targetPinyin = "Zhè gè mìmǎ xūyào jīngcháng gēnghuàn.",
        wordChips = listOf("更换。:gēnghuàn.", "密码:mìmǎ", "经常:jīngcháng", "这:Zhè", "需要:xūyào", "个:gè"),
        correctAnswer = "这,个,密码,需要,经常,更换。",
        illustrationRes = 0,
        audioToSpeak = "这个密码需要经常更换。"
    ),

    Exercise(
        id = "u177_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Curah hujan musim panas tahun ini sangat banyak.",
        targetHanzi = "今年 夏天 的 降水 特别 多。",
        targetPinyin = "Jīnnián xiàtiān de jiàngshuǐ tèbié duō.",
        wordChips = listOf("夏天:xiàtiān", "多。:duō.", "的:de", "特别:tèbié", "今年:Jīnnián", "降水:jiàngshuǐ"),
        correctAnswer = "今年,夏天,的,降水,特别,多。",
        audioToSpeak = "今年夏天的降水特别多。"
    )
)
