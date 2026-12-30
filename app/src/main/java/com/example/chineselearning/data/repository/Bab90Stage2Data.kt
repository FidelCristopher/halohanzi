package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage2Part1Exercises = listOf(
    Exercise(
        id = "u90_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他每天都戴眼镜。",
        targetPinyin = "Tā měitiān dōu dài yǎnjìng.",
        targetTranslation = "Dia setiap hari memakai kacamata.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("眼镜。:yǎnjìng.", "他:Tā", "每天:měitiān", "都:dōu", "戴:dài"),
        correctAnswer = "他,每天,都,戴,眼镜。",
        audioToSpeak = "他每天都戴眼镜。"
    ),
    Exercise(
        id = "u90_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的帽子真好看。",
        targetPinyin = "Nǐ de màozi zhēn hǎokàn.",
        targetTranslation = "Topimu sungguh bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("帽子:màozi", "你:Nǐ", "好看。:hǎokàn.", "的:de", "真:zhēn"),
        correctAnswer = "你,的,帽子,真,好看。",
        audioToSpeak = "你的帽子真好看。"
    ),
    Exercise(
        id = "u90_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他每天都戴眼镜。",
        targetPinyin = "Tā měitiān dōu dài yǎnjìng.",
        targetTranslation = "Dia setiap hari memakai kacamata.",
        sentenceWithBlank = "____ 每天 都 戴 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "眼镜。:yǎnjìng.", "每天:měitiān", "都:dōu"),
        correctAnswer = "他,眼镜。",
        audioToSpeak = "他每天都戴眼镜。"
    ),
    Exercise(
        id = "u90_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的帽子真好看。",
        targetPinyin = "Nǐ de màozi zhēn hǎokàn.",
        targetTranslation = "Topimu sungguh bagus.",
        sentenceWithBlank = "____ 的 帽子 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "好看。:hǎokàn.", "帽子:màozi", "的:de"),
        correctAnswer = "你,好看。",
        audioToSpeak = "你的帽子真好看。"
    ),
    Exercise(
        id = "u90_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戴",
        targetPinyin = "dài",
        targetTranslation = "Memakai aksesori",
        correctAnswer = "Memakai aksesori",
        audioToSpeak = "戴",
        pictureOptions = listOf(
            PictureOption("u90_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u90_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s2_p1_opt1_1", "Memakai aksesori", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u90_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        targetTranslation = "Topi",
        correctAnswer = "Topi",
        audioToSpeak = "帽子",
        pictureOptions = listOf(
            PictureOption("u90_s2_p1_opt2_1", "Topi", "", R.drawable.art_child_boy, true),
            PictureOption("u90_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u90_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u90_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼镜",
        targetPinyin = "yǎnjìng",
        targetTranslation = "Kacamata",
        correctAnswer = "Kacamata",
        audioToSpeak = "眼镜",
        pictureOptions = listOf(
            PictureOption("u90_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u90_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u90_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s2_p1_q3_pc1_opt3", "Kacamata", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u90_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p1_m3_1", "戴", "dài", "Memakai aksesori"),
            MatchPairItem("u90_s2_p1_m3_2", "帽子", "màozi", "Topi"),
            MatchPairItem("u90_s2_p1_m3_3", "眼镜", "yǎnjìng", "Kacamata")
        )
    ),

    Exercise(
        id = "u90_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memakai aksesori",
        sentenceWithBlank = "戴 (________)",
        targetHanzi = "戴",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "戴"
    ),

    Exercise(
        id = "u90_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Topi",
        sentenceWithBlank = "帽子 (________)",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        correctAnswer = "maozi",
        keyboardKeys = listOf("m", "a", "o", "z", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "帽子"
    ),

    Exercise(
        id = "u90_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 都 戴 眼镜。",
        targetPinyin = "Tā měitiān dōu dài yǎnjìng.",
        targetTranslation = "Dia setiap hari memakai kacamata.",
        correctAnswer = "Dia setiap hari memakai kacamata.",
        audioToSpeak = "他每天都戴眼镜。",
        options = listOf(
            "Dia setiap hari memakai kacamata.",
            "Matahari sangat terik, pakailah topi.",
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Pemandangan di sini sungguh indah!"
        )
    ),

    Exercise(
        id = "u90_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 帽子 真 好看。",
        targetPinyin = "Nǐ de màozi zhēn hǎokàn.",
        targetTranslation = "Topimu sungguh bagus.",
        correctAnswer = "Topimu sungguh bagus.",
        illustrationRes = 0,
        audioToSpeak = "你的帽子真好看。",
        options = listOf(
            "Topimu sungguh bagus.",
            "Dia adalah gadis yang cantik.",
            "Semoga harimu indah.",
            "Langit senja hari ini sangat cantik."
        )
    ),

    Exercise(
        id = "u90_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia setiap hari memakai kacamata.",
        targetHanzi = "他 每天 都 戴 眼镜。",
        targetPinyin = "Tā měitiān dōu dài yǎnjìng.",
        wordChips = listOf("眼镜。:yǎnjìng.", "他:Tā", "每天:měitiān", "都:dōu", "戴:dài"),
        correctAnswer = "他,每天,都,戴,眼镜。",
        illustrationRes = 0,
        audioToSpeak = "他每天都戴眼镜。"
    ),

    Exercise(
        id = "u90_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Topimu sungguh bagus.",
        targetHanzi = "你 的 帽子 真 好看。",
        targetPinyin = "Nǐ de màozi zhēn hǎokàn.",
        wordChips = listOf("帽子:màozi", "你:Nǐ", "好看。:hǎokàn.", "的:de", "真:zhēn"),
        correctAnswer = "你,的,帽子,真,好看。",
        audioToSpeak = "你的帽子真好看。"
    )
)

val bab90Stage2Part2Exercises = listOf(
    Exercise(
        id = "u90_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        targetTranslation = "Topi",
        correctAnswer = "Topi",
        audioToSpeak = "帽子",
        pictureOptions = listOf(
            PictureOption("u90_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u90_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s2_p2_opt1_1", "Topi", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u90_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼镜",
        targetPinyin = "yǎnjìng",
        targetTranslation = "Kacamata",
        correctAnswer = "Kacamata",
        audioToSpeak = "眼镜",
        pictureOptions = listOf(
            PictureOption("u90_s2_p2_opt2_1", "Kacamata", "", R.drawable.art_edu_school, true),
            PictureOption("u90_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u90_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u90_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戴",
        targetPinyin = "dài",
        targetTranslation = "Memakai aksesori",
        correctAnswer = "Memakai aksesori",
        audioToSpeak = "戴",
        pictureOptions = listOf(
            PictureOption("u90_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s2_p2_q3_pc1_opt3", "Memakai aksesori", "", R.drawable.art_weather_snow, true),
            PictureOption("u90_s2_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u90_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s2_p2_m3_1", "戴", "dài", "Memakai aksesori"),
            MatchPairItem("u90_s2_p2_m3_2", "帽子", "màozi", "Topi"),
            MatchPairItem("u90_s2_p2_m3_3", "眼镜", "yǎnjìng", "Kacamata")
        )
    ),

    Exercise(
        id = "u90_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Topi",
        sentenceWithBlank = "帽子 (________)",
        targetHanzi = "帽子",
        targetPinyin = "màozi",
        correctAnswer = "maozi",
        keyboardKeys = listOf("m", "a", "o", "z", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "帽子"
    ),

    Exercise(
        id = "u90_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kacamata",
        sentenceWithBlank = "眼镜 (________)",
        targetHanzi = "眼镜",
        targetPinyin = "yǎnjìng",
        correctAnswer = "yanjing",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "眼镜"
    ),

    Exercise(
        id = "u90_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 很大， 戴 上 帽子 吧。",
        targetPinyin = "Tàiyáng hěndà, dài shàng màozi ba.",
        targetTranslation = "Matahari sangat terik, pakailah topi.",
        correctAnswer = "Matahari sangat terik, pakailah topi.",
        audioToSpeak = "太阳很大，戴上帽子吧。",
        options = listOf(
            "Matahari sangat terik, pakailah topi.",
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Pemandangan di sini sungguh indah!",
            "Dia adalah gadis yang cantik."
        )
    ),

    Exercise(
        id = "u90_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 忘记 戴 眼镜 出门 了。",
        targetPinyin = "Wǒ wàngjì dài yǎnjìng chūmén le.",
        targetTranslation = "Saya lupa memakai kacamata saat keluar rumah.",
        correctAnswer = "Saya lupa memakai kacamata saat keluar rumah.",
        illustrationRes = 0,
        audioToSpeak = "我忘记戴眼镜出门了。",
        options = listOf(
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Semoga harimu indah.",
            "Langit senja hari ini sangat cantik.",
            "Kamu hari ini sungguh tampan!"
        )
    ),

    Exercise(
        id = "u90_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matahari sangat terik, pakailah topi.",
        targetHanzi = "太阳 很大， 戴 上 帽子 吧。",
        targetPinyin = "Tàiyáng hěndà, dài shàng màozi ba.",
        wordChips = listOf("上:shàng", "吧。:ba.", "帽子:màozi", "太阳:Tàiyáng", "很大，:hěndà,", "戴:dài"),
        correctAnswer = "太阳,很大，,戴,上,帽子,吧。",
        illustrationRes = 0,
        audioToSpeak = "太阳很大，戴上帽子吧。"
    ),

    Exercise(
        id = "u90_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lupa memakai kacamata saat keluar rumah.",
        targetHanzi = "我 忘记 戴 眼镜 出门 了。",
        targetPinyin = "Wǒ wàngjì dài yǎnjìng chūmén le.",
        wordChips = listOf("了。:le.", "眼镜:yǎnjìng", "出门:chūmén", "忘记:wàngjì", "我:Wǒ", "戴:dài"),
        correctAnswer = "我,忘记,戴,眼镜,出门,了。",
        audioToSpeak = "我忘记戴眼镜出门了。"
    )
)
