package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage3Part1Exercises = listOf(
    Exercise(
        id = "u138_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子是木头的。",
        targetPinyin = "Zhuōzi shì mùtou de.",
        targetTranslation = "Meja ini terbuat dari kayu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "的。:de.", "桌子:Zhuōzi", "木头:mùtou"),
        correctAnswer = "桌子,是,木头,的。",
        audioToSpeak = "桌子是木头的。"
    ),
    Exercise(
        id = "u138_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的生肖是什么？",
        targetPinyin = "Nǐ de shēngxiào shì shénme?",
        targetTranslation = "Apa shio kamu?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生肖:shēngxiào", "的:de", "是:shì", "什么？:shénme?", "你:Nǐ"),
        correctAnswer = "你,的,生肖,是,什么？",
        audioToSpeak = "你的生肖是什么？"
    ),
    Exercise(
        id = "u138_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子是木头的。",
        targetPinyin = "Zhuōzi shì mùtou de.",
        targetTranslation = "Meja ini terbuat dari kayu.",
        sentenceWithBlank = "____ 是 木头 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "的。:de.", "是:shì", "木头:mùtou"),
        correctAnswer = "桌子,的。",
        audioToSpeak = "桌子是木头的。"
    ),
    Exercise(
        id = "u138_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的生肖是什么？",
        targetPinyin = "Nǐ de shēngxiào shì shénme?",
        targetTranslation = "Apa shio kamu?",
        sentenceWithBlank = "____ 的 生肖 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "什么？:shénme?", "生肖:shēngxiào", "的:de"),
        correctAnswer = "你,什么？",
        audioToSpeak = "你的生肖是什么？"
    ),
    Exercise(
        id = "u138_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "木头",
        targetPinyin = "mùtou",
        targetTranslation = "kayu",
        correctAnswer = "kayu",
        audioToSpeak = "木头",
        pictureOptions = listOf(
            PictureOption("u138_s3_p1_opt1_1", "kayu", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s3_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u138_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        targetTranslation = "makhluk hidup, organisme",
        correctAnswer = "makhluk hidup, organisme",
        audioToSpeak = "生物",
        pictureOptions = listOf(
            PictureOption("u138_s3_p1_opt2_1", "makhluk hidup, organisme", "", R.drawable.art_person_murid, true),
            PictureOption("u138_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u138_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生肖",
        targetPinyin = "shēngxiào",
        targetTranslation = "shio",
        correctAnswer = "shio",
        audioToSpeak = "生肖",
        pictureOptions = listOf(
            PictureOption("u138_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s3_p1_q3_pc1_opt4", "shio", "", R.drawable.art_person_murid, true),
            PictureOption("u138_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s3_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u138_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s3_p1_m3_1", "木头", "mùtou", "kayu"),
            MatchPairItem("u138_s3_p1_m3_2", "生物", "shēngwù", "makhluk hidup, organisme"),
            MatchPairItem("u138_s3_p1_m3_3", "生肖", "shēngxiào", "shio")
        )
    ),

    Exercise(
        id = "u138_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kayu",
        sentenceWithBlank = "木头 (________)",
        targetHanzi = "木头",
        targetPinyin = "mùtou",
        correctAnswer = "mutou",
        keyboardKeys = listOf("m", "u", "t", "o", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "木头"
    ),

    Exercise(
        id = "u138_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makhluk hidup, organisme",
        sentenceWithBlank = "生物 (________)",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        correctAnswer = "shengwu",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "w", "u", "a", "i", "o", "t", "l"),
        audioToSpeak = "生物"
    ),

    Exercise(
        id = "u138_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 是 木头 的。",
        targetPinyin = "Zhuōzi shì mùtou de.",
        targetTranslation = "Meja ini terbuat dari kayu.",
        correctAnswer = "Meja ini terbuat dari kayu.",
        audioToSpeak = "桌子是木头的。",
        options = listOf(
            "Meja ini terbuat dari kayu.",
            "Saya memasukkan benih ke dalam tanah.",
            "Apa shio kamu?",
            "Kita harus melindungi semua makhluk hidup."
        )
    ),

    Exercise(
        id = "u138_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 生肖 是 什么？",
        targetPinyin = "Nǐ de shēngxiào shì shénme?",
        targetTranslation = "Apa shio kamu?",
        correctAnswer = "Apa shio kamu?",
        illustrationRes = 0,
        audioToSpeak = "你的生肖是什么？",
        options = listOf(
            "Apa shio kamu?",
            "Jenis buah sangat banyak.",
            "Saya sama sekali tidak tahu.",
            "Apel varietas ini sangat manis."
        )
    ),

    Exercise(
        id = "u138_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meja ini terbuat dari kayu.",
        targetHanzi = "桌子 是 木头 的。",
        targetPinyin = "Zhuōzi shì mùtou de.",
        wordChips = listOf("是:shì", "的。:de.", "桌子:Zhuōzi", "木头:mùtou"),
        correctAnswer = "桌子,是,木头,的。",
        illustrationRes = 0,
        audioToSpeak = "桌子是木头的。"
    ),

    Exercise(
        id = "u138_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa shio kamu?",
        targetHanzi = "你 的 生肖 是 什么？",
        targetPinyin = "Nǐ de shēngxiào shì shénme?",
        wordChips = listOf("生肖:shēngxiào", "的:de", "是:shì", "什么？:shénme?", "你:Nǐ"),
        correctAnswer = "你,的,生肖,是,什么？",
        audioToSpeak = "你的生肖是什么？"
    )
)

val bab138Stage3Part2Exercises = listOf(
    Exercise(
        id = "u138_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        targetTranslation = "makhluk hidup, organisme",
        correctAnswer = "makhluk hidup, organisme",
        audioToSpeak = "生物",
        pictureOptions = listOf(
            PictureOption("u138_s3_p2_opt1_1", "makhluk hidup, organisme", "", R.drawable.art_person_murid, true),
            PictureOption("u138_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u138_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u138_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生肖",
        targetPinyin = "shēngxiào",
        targetTranslation = "shio",
        correctAnswer = "shio",
        audioToSpeak = "生肖",
        pictureOptions = listOf(
            PictureOption("u138_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u138_s3_p2_opt2_1", "shio", "", R.drawable.art_person_murid, true),
            PictureOption("u138_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u138_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "木头",
        targetPinyin = "mùtou",
        targetTranslation = "kayu",
        correctAnswer = "kayu",
        audioToSpeak = "木头",
        pictureOptions = listOf(
            PictureOption("u138_s3_p2_q3_pc1_opt4", "kayu", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u138_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s3_p2_m3_1", "木头", "mùtou", "kayu"),
            MatchPairItem("u138_s3_p2_m3_2", "生物", "shēngwù", "makhluk hidup, organisme"),
            MatchPairItem("u138_s3_p2_m3_3", "生肖", "shēngxiào", "shio")
        )
    ),

    Exercise(
        id = "u138_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makhluk hidup, organisme",
        sentenceWithBlank = "生物 (________)",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        correctAnswer = "shengwu",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "w", "u", "a", "i", "o", "t", "l"),
        audioToSpeak = "生物"
    ),

    Exercise(
        id = "u138_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "shio",
        sentenceWithBlank = "生肖 (________)",
        targetHanzi = "生肖",
        targetPinyin = "shēngxiào",
        correctAnswer = "shengxiao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "x", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "生肖"
    ),

    Exercise(
        id = "u138_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 保护 所有 的 生物。",
        targetPinyin = "Wǒmen yào bǎohù suǒyǒu de shēngwù.",
        targetTranslation = "Kita harus melindungi semua makhluk hidup.",
        correctAnswer = "Kita harus melindungi semua makhluk hidup.",
        audioToSpeak = "我们要保护所有的生物。",
        options = listOf(
            "Kita harus melindungi semua makhluk hidup.",
            "Meja ini terbuat dari kayu.",
            "Apa shio kamu?",
            "Dia membuat sebuah kursi dari kayu."
        )
    ),

    Exercise(
        id = "u138_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 用 木头 做 一把 椅子。",
        targetPinyin = "Tā yòng mùtou zuò yībǎ yǐzi.",
        targetTranslation = "Dia membuat sebuah kursi dari kayu.",
        correctAnswer = "Dia membuat sebuah kursi dari kayu.",
        illustrationRes = 0,
        audioToSpeak = "他用木头做一把椅子。",
        options = listOf(
            "Dia membuat sebuah kursi dari kayu.",
            "Saya sama sekali tidak tahu.",
            "Apel varietas ini sangat manis.",
            "Jenis bunga di toko sangat beragam."
        )
    ),

    Exercise(
        id = "u138_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus melindungi semua makhluk hidup.",
        targetHanzi = "我们 要 保护 所有 的 生物。",
        targetPinyin = "Wǒmen yào bǎohù suǒyǒu de shēngwù.",
        wordChips = listOf("所有:suǒyǒu", "要:yào", "的:de", "保护:bǎohù", "我们:Wǒmen", "生物。:shēngwù."),
        correctAnswer = "我们,要,保护,所有,的,生物。",
        illustrationRes = 0,
        audioToSpeak = "我们要保护所有的生物。"
    ),

    Exercise(
        id = "u138_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membuat sebuah kursi dari kayu.",
        targetHanzi = "他 用 木头 做 一把 椅子。",
        targetPinyin = "Tā yòng mùtou zuò yībǎ yǐzi.",
        wordChips = listOf("他:Tā", "一把:yībǎ", "椅子。:yǐzi.", "木头:mùtou", "用:yòng", "做:zuò"),
        correctAnswer = "他,用,木头,做,一把,椅子。",
        audioToSpeak = "他用木头做一把椅子。"
    )
)
