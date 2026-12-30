package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage1Part1Exercises = listOf(
    Exercise(
        id = "u172_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要多沟通。",
        targetPinyin = "Wǒmen yào duō gōutōng.",
        targetTranslation = "Kita harus banyak berkomunikasi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "多:duō", "沟通。:gōutōng.", "我们:Wǒmen"),
        correctAnswer = "我们,要,多,沟通。",
        audioToSpeak = "我们要多沟通。"
    ),
    Exercise(
        id = "u172_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "双方都同意了。",
        targetPinyin = "Shuāngfāng dōu tóngyì le.",
        targetTranslation = "Kedua belah pihak sudah setuju.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("同意:tóngyì", "了。:le.", "双方:Shuāngfāng", "都:dōu"),
        correctAnswer = "双方,都,同意,了。",
        audioToSpeak = "双方都同意了。"
    ),
    Exercise(
        id = "u172_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要多沟通。",
        targetPinyin = "Wǒmen yào duō gōutōng.",
        targetTranslation = "Kita harus banyak berkomunikasi.",
        sentenceWithBlank = "____ 要 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "沟通。:gōutōng.", "要:yào", "多:duō"),
        correctAnswer = "我们,沟通。",
        audioToSpeak = "我们要多沟通。"
    ),
    Exercise(
        id = "u172_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "双方都同意了。",
        targetPinyin = "Shuāngfāng dōu tóngyì le.",
        targetTranslation = "Kedua belah pihak sudah setuju.",
        sentenceWithBlank = "____ 都 同意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("双方:Shuāngfāng", "了。:le.", "同意:tóngyì", "都:dōu"),
        correctAnswer = "双方,了。",
        audioToSpeak = "双方都同意了。"
    ),
    Exercise(
        id = "u172_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沟通",
        targetPinyin = "gōutōng",
        targetTranslation = "Berkomunikasi",
        correctAnswer = "Berkomunikasi",
        audioToSpeak = "沟通",
        pictureOptions = listOf(
            PictureOption("u172_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u172_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s1_p1_opt1_1", "Berkomunikasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u172_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u172_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        targetTranslation = "Menghubungi / berinteraksi",
        correctAnswer = "Menghubungi / berinteraksi",
        audioToSpeak = "接触",
        pictureOptions = listOf(
            PictureOption("u172_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u172_s1_p1_opt2_1", "Menghubungi / berinteraksi", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u172_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双方",
        targetPinyin = "shuāngfāng",
        targetTranslation = "Kedua belah pihak",
        correctAnswer = "Kedua belah pihak",
        audioToSpeak = "双方",
        pictureOptions = listOf(
            PictureOption("u172_s1_p1_q3_pc1_opt1", "Kedua belah pihak", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u172_s1_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u172_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u172_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s1_p1_m3_1", "沟通", "gōutōng", "Berkomunikasi"),
            MatchPairItem("u172_s1_p1_m3_2", "接触", "jiēchù", "Menghubungi / berinteraksi"),
            MatchPairItem("u172_s1_p1_m3_3", "双方", "shuāngfāng", "Kedua belah pihak")
        )
    ),

    Exercise(
        id = "u172_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkomunikasi",
        sentenceWithBlank = "沟通 (________)",
        targetHanzi = "沟通",
        targetPinyin = "gōutōng",
        correctAnswer = "goutong",
        keyboardKeys = listOf("g", "o", "u", "t", "n", "a", "e", "i", "h", "s", "l", "m"),
        audioToSpeak = "沟通"
    ),

    Exercise(
        id = "u172_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghubungi / berinteraksi",
        sentenceWithBlank = "接触 (________)",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        correctAnswer = "jiechu",
        keyboardKeys = listOf("j", "i", "e", "c", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "接触"
    ),

    Exercise(
        id = "u172_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 多 沟通。",
        targetPinyin = "Wǒmen yào duō gōutōng.",
        targetTranslation = "Kita harus banyak berkomunikasi.",
        correctAnswer = "Kita harus banyak berkomunikasi.",
        audioToSpeak = "我们要多沟通。",
        options = listOf(
            "Kita harus banyak berkomunikasi.",
            "Teleponnya terus-menerus sibuk.",
            "Silakan tinggalkan pesan untuk saya.",
            "Tolong bantu saya sampaikan hal ini kepadanya."
        )
    ),

    Exercise(
        id = "u172_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "双方 都 同意 了。",
        targetPinyin = "Shuāngfāng dōu tóngyì le.",
        targetTranslation = "Kedua belah pihak sudah setuju.",
        correctAnswer = "Kedua belah pihak sudah setuju.",
        illustrationRes = 0,
        audioToSpeak = "双方都同意了。",
        options = listOf(
            "Kedua belah pihak sudah setuju.",
            "Tolong bantu saya sampaikan hal ini kepadanya.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Tolong serahkan kepada saya."
        )
    ),

    Exercise(
        id = "u172_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus banyak berkomunikasi.",
        targetHanzi = "我们 要 多 沟通。",
        targetPinyin = "Wǒmen yào duō gōutōng.",
        wordChips = listOf("要:yào", "多:duō", "沟通。:gōutōng.", "我们:Wǒmen"),
        correctAnswer = "我们,要,多,沟通。",
        illustrationRes = 0,
        audioToSpeak = "我们要多沟通。"
    ),

    Exercise(
        id = "u172_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua belah pihak sudah setuju.",
        targetHanzi = "双方 都 同意 了。",
        targetPinyin = "Shuāngfāng dōu tóngyì le.",
        wordChips = listOf("同意:tóngyì", "了。:le.", "双方:Shuāngfāng", "都:dōu"),
        correctAnswer = "双方,都,同意,了。",
        audioToSpeak = "双方都同意了。"
    )
)

val bab172Stage1Part2Exercises = listOf(
    Exercise(
        id = "u172_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        targetTranslation = "Menghubungi / berinteraksi",
        correctAnswer = "Menghubungi / berinteraksi",
        audioToSpeak = "接触",
        pictureOptions = listOf(
            PictureOption("u172_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s1_p2_opt1_1", "Menghubungi / berinteraksi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u172_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u172_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双方",
        targetPinyin = "shuāngfāng",
        targetTranslation = "Kedua belah pihak",
        correctAnswer = "Kedua belah pihak",
        audioToSpeak = "双方",
        pictureOptions = listOf(
            PictureOption("u172_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u172_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s1_p2_opt2_1", "Kedua belah pihak", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u172_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沟通",
        targetPinyin = "gōutōng",
        targetTranslation = "Berkomunikasi",
        correctAnswer = "Berkomunikasi",
        audioToSpeak = "沟通",
        pictureOptions = listOf(
            PictureOption("u172_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s1_p2_q3_pc1_opt1", "Berkomunikasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u172_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u172_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s1_p2_m3_1", "沟通", "gōutōng", "Berkomunikasi"),
            MatchPairItem("u172_s1_p2_m3_2", "接触", "jiēchù", "Menghubungi / berinteraksi"),
            MatchPairItem("u172_s1_p2_m3_3", "双方", "shuāngfāng", "Kedua belah pihak")
        )
    ),

    Exercise(
        id = "u172_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghubungi / berinteraksi",
        sentenceWithBlank = "接触 (________)",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        correctAnswer = "jiechu",
        keyboardKeys = listOf("j", "i", "e", "c", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "接触"
    ),

    Exercise(
        id = "u172_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kedua belah pihak",
        sentenceWithBlank = "双方 (________)",
        targetHanzi = "双方",
        targetPinyin = "shuāngfāng",
        correctAnswer = "shuangfang",
        keyboardKeys = listOf("s", "h", "u", "a", "n", "g", "f", "e", "i", "o", "t", "l"),
        audioToSpeak = "双方"
    ),

    Exercise(
        id = "u172_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 以前 没 接触 过 这个。",
        targetPinyin = "Wǒ yǐqián méi jiēchù guo zhège.",
        targetTranslation = "Saya sebelumnya belum pernah bersentuhan dengan ini.",
        correctAnswer = "Saya sebelumnya belum pernah bersentuhan dengan ini.",
        audioToSpeak = "我以前没接触过这个。",
        options = listOf(
            "Saya sebelumnya belum pernah bersentuhan dengan ini.",
            "Silakan tinggalkan pesan untuk saya.",
            "Tolong bantu saya sampaikan hal ini kepadanya.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan."
        )
    ),

    Exercise(
        id = "u172_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "双方 见面 以后 沟通 得 很好。",
        targetPinyin = "Shuāngfāng jiànmiàn yǐhòu gōutōng de hěnhǎo.",
        targetTranslation = "Setelah bertemu kedua belah pihak berkomunikasi dengan baik.",
        correctAnswer = "Setelah bertemu kedua belah pihak berkomunikasi dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "双方见面以后沟通得很好。",
        options = listOf(
            "Setelah bertemu kedua belah pihak berkomunikasi dengan baik.",
            "Dia tidak mengangkat telepon, jadi saya tinggalkan pesan.",
            "Tolong serahkan kepada saya.",
            "Saya menggantikan dia pergi."
        )
    ),

    Exercise(
        id = "u172_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sebelumnya belum pernah bersentuhan dengan ini.",
        targetHanzi = "我 以前 没 接触 过 这个。",
        targetPinyin = "Wǒ yǐqián méi jiēchù guo zhège.",
        wordChips = listOf("这个。:zhège.", "过:guo", "接触:jiēchù", "没:méi", "我:Wǒ", "以前:yǐqián"),
        correctAnswer = "我,以前,没,接触,过,这个。",
        illustrationRes = 0,
        audioToSpeak = "我以前没接触过这个。"
    ),

    Exercise(
        id = "u172_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah bertemu kedua belah pihak berkomunikasi dengan baik.",
        targetHanzi = "双方 见面 以后 沟通 得 很好。",
        targetPinyin = "Shuāngfāng jiànmiàn yǐhòu gōutōng de hěnhǎo.",
        wordChips = listOf("很好。:hěnhǎo.", "得:de", "双方:Shuāngfāng", "以后:yǐhòu", "见面:jiànmiàn", "沟通:gōutōng"),
        correctAnswer = "双方,见面,以后,沟通,得,很好。",
        audioToSpeak = "双方见面以后沟通得很好。"
    )
)
