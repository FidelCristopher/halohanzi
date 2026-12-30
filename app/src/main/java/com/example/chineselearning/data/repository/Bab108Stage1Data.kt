package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage1Part1Exercises = listOf(
    Exercise(
        id = "u108_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她流泪了。",
        targetPinyin = "Tā liú lèi le.",
        targetTranslation = "Dia meneteskan air mata.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "流:liú", "泪:lèi", "她:Tā"),
        correctAnswer = "她,流,泪,了。",
        audioToSpeak = "她流泪了。"
    ),
    Exercise(
        id = "u108_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快擦干眼泪吧。",
        targetPinyin = "Kuài cāgān yǎnlèi ba.",
        targetTranslation = "Cepat usap air matamu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧。:ba.", "快:Kuài", "眼泪:yǎnlèi", "擦干:cāgān"),
        correctAnswer = "快,擦干,眼泪,吧。",
        audioToSpeak = "快擦干眼泪吧。"
    ),
    Exercise(
        id = "u108_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她流泪了。",
        targetPinyin = "Tā liú lèi le.",
        targetTranslation = "Dia meneteskan air mata.",
        sentenceWithBlank = "____ 流 泪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "了。:le.", "流:liú", "泪:lèi"),
        correctAnswer = "她,了。",
        audioToSpeak = "她流泪了。"
    ),
    Exercise(
        id = "u108_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快擦干眼泪吧。",
        targetPinyin = "Kuài cāgān yǎnlèi ba.",
        targetTranslation = "Cepat usap air matamu.",
        sentenceWithBlank = "____ 擦干 眼泪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "吧。:ba.", "眼泪:yǎnlèi", "擦干:cāgān"),
        correctAnswer = "快,吧。",
        audioToSpeak = "快擦干眼泪吧。"
    ),
    Exercise(
        id = "u108_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪",
        targetPinyin = "lèi",
        targetTranslation = "Air mata",
        correctAnswer = "Air mata",
        audioToSpeak = "泪",
        pictureOptions = listOf(
            PictureOption("u108_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u108_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s1_p1_opt1_1", "Air mata", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u108_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        targetTranslation = "Linangan air mata",
        correctAnswer = "Linangan air mata",
        audioToSpeak = "泪水",
        pictureOptions = listOf(
            PictureOption("u108_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s1_p1_opt2_1", "Linangan air mata", "", R.drawable.art_food_water, true),
            PictureOption("u108_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u108_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼泪",
        targetPinyin = "yǎnlèi",
        targetTranslation = "Air mata",
        correctAnswer = "Air mata",
        audioToSpeak = "眼泪",
        pictureOptions = listOf(
            PictureOption("u108_s1_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s1_p1_q3_pc1_opt3", "Air mata", "", R.drawable.art_weather_rain, true),
            PictureOption("u108_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u108_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p1_m3_1", "泪", "lèi", "Air mata"),
            MatchPairItem("u108_s1_p1_m3_2", "泪水", "lèishuǐ", "Linangan air mata"),
            MatchPairItem("u108_s1_p1_m3_3", "眼泪", "yǎnlèi", "Air mata")
        )
    ),

    Exercise(
        id = "u108_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Air mata",
        sentenceWithBlank = "泪 (________)",
        targetHanzi = "泪",
        targetPinyin = "lèi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "泪"
    ),

    Exercise(
        id = "u108_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Linangan air mata",
        sentenceWithBlank = "泪水 (________)",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        correctAnswer = "leishui",
        keyboardKeys = listOf("l", "e", "i", "s", "h", "u", "a", "o", "n", "g", "t", "m"),
        audioToSpeak = "泪水"
    ),

    Exercise(
        id = "u108_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 流 泪 了。",
        targetPinyin = "Tā liú lèi le.",
        targetTranslation = "Dia meneteskan air mata.",
        correctAnswer = "Dia meneteskan air mata.",
        audioToSpeak = "她流泪了。",
        options = listOf(
            "Dia meneteskan air mata.",
            "Mimpi itu sangat menakutkan.",
            "Sungguh disayangkan, aku tidak pergi.",
            "Saat sakit, tubuh terasa sangat menderita."
        )
    ),

    Exercise(
        id = "u108_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "快 擦干 眼泪 吧。",
        targetPinyin = "Kuài cāgān yǎnlèi ba.",
        targetTranslation = "Cepat usap air matamu.",
        correctAnswer = "Cepat usap air matamu.",
        illustrationRes = 0,
        audioToSpeak = "快擦干眼泪吧。",
        options = listOf(
            "Cepat usap air matamu.",
            "Saat sakit, tubuh terasa sangat menderita.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Ponselku hilang."
        )
    ),

    Exercise(
        id = "u108_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meneteskan air mata.",
        targetHanzi = "她 流 泪 了。",
        targetPinyin = "Tā liú lèi le.",
        wordChips = listOf("了。:le.", "流:liú", "泪:lèi", "她:Tā"),
        correctAnswer = "她,流,泪,了。",
        illustrationRes = 0,
        audioToSpeak = "她流泪了。"
    ),

    Exercise(
        id = "u108_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cepat usap air matamu.",
        targetHanzi = "快 擦干 眼泪 吧。",
        targetPinyin = "Kuài cāgān yǎnlèi ba.",
        wordChips = listOf("吧。:ba.", "快:Kuài", "眼泪:yǎnlèi", "擦干:cāgān"),
        correctAnswer = "快,擦干,眼泪,吧。",
        audioToSpeak = "快擦干眼泪吧。"
    )
)

val bab108Stage1Part2Exercises = listOf(
    Exercise(
        id = "u108_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        targetTranslation = "Linangan air mata",
        correctAnswer = "Linangan air mata",
        audioToSpeak = "泪水",
        pictureOptions = listOf(
            PictureOption("u108_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u108_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s1_p2_opt1_1", "Linangan air mata", "", R.drawable.art_food_water, true)
        )
    ),

    Exercise(
        id = "u108_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼泪",
        targetPinyin = "yǎnlèi",
        targetTranslation = "Air mata",
        correctAnswer = "Air mata",
        audioToSpeak = "眼泪",
        pictureOptions = listOf(
            PictureOption("u108_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s1_p2_opt2_1", "Air mata", "", R.drawable.art_weather_rain, true),
            PictureOption("u108_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u108_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪",
        targetPinyin = "lèi",
        targetTranslation = "Air mata",
        correctAnswer = "Air mata",
        audioToSpeak = "泪",
        pictureOptions = listOf(
            PictureOption("u108_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u108_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s1_p2_q3_pc1_opt2", "Air mata", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u108_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p2_m3_1", "泪", "lèi", "Air mata"),
            MatchPairItem("u108_s1_p2_m3_2", "泪水", "lèishuǐ", "Linangan air mata"),
            MatchPairItem("u108_s1_p2_m3_3", "眼泪", "yǎnlèi", "Air mata")
        )
    ),

    Exercise(
        id = "u108_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Linangan air mata",
        sentenceWithBlank = "泪水 (________)",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        correctAnswer = "leishui",
        keyboardKeys = listOf("l", "e", "i", "s", "h", "u", "a", "o", "n", "g", "t", "m"),
        audioToSpeak = "泪水"
    ),

    Exercise(
        id = "u108_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Air mata",
        sentenceWithBlank = "眼泪 (________)",
        targetHanzi = "眼泪",
        targetPinyin = "yǎnlèi",
        correctAnswer = "yanlei",
        keyboardKeys = listOf("y", "a", "n", "l", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "眼泪"
    ),

    Exercise(
        id = "u108_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 感动 得 流出 了 泪水。",
        targetPinyin = "Mèimei gǎndòng de liúchū le lèishuǐ.",
        targetTranslation = "Adik perempuan terharu hingga meneteskan air mata.",
        correctAnswer = "Adik perempuan terharu hingga meneteskan air mata.",
        audioToSpeak = "妹妹感动得流出了泪水。",
        options = listOf(
            "Adik perempuan terharu hingga meneteskan air mata.",
            "Sungguh disayangkan, aku tidak pergi.",
            "Saat sakit, tubuh terasa sangat menderita.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan."
        )
    ),

    Exercise(
        id = "u108_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听到 好 消息， 他 流下 眼泪。",
        targetPinyin = "Tīngdào hǎo xiāoxi, tā liúxià yǎnlèi.",
        targetTranslation = "Mendengar kabar baik, dia meneteskan air mata.",
        correctAnswer = "Mendengar kabar baik, dia meneteskan air mata.",
        illustrationRes = 0,
        audioToSpeak = "听到好消息，他流下眼泪。",
        options = listOf(
            "Mendengar kabar baik, dia meneteskan air mata.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Ponselku hilang.",
            "Awan perlahan menghilang."
        )
    ),

    Exercise(
        id = "u108_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan terharu hingga meneteskan air mata.",
        targetHanzi = "妹妹 感动 得 流出 了 泪水。",
        targetPinyin = "Mèimei gǎndòng de liúchū le lèishuǐ.",
        wordChips = listOf("泪水。:lèishuǐ.", "流出:liúchū", "得:de", "感动:gǎndòng", "了:le", "妹妹:Mèimei"),
        correctAnswer = "妹妹,感动,得,流出,了,泪水。",
        illustrationRes = 0,
        audioToSpeak = "妹妹感动得流出了泪水。"
    ),

    Exercise(
        id = "u108_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar kabar baik, dia meneteskan air mata.",
        targetHanzi = "听到 好 消息， 他 流下 眼泪。",
        targetPinyin = "Tīngdào hǎo xiāoxi, tā liúxià yǎnlèi.",
        wordChips = listOf("他:tā", "流下:liúxià", "眼泪。:yǎnlèi.", "消息，:xiāoxi,", "好:hǎo", "听到:Tīngdào"),
        correctAnswer = "听到,好,消息，,他,流下,眼泪。",
        audioToSpeak = "听到好消息，他流下眼泪。"
    )
)
