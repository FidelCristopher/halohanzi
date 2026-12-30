package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage2Part1Exercises = listOf(
    Exercise(
        id = "u115_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要保持好心态。",
        targetPinyin = "Yào bǎochí hǎo xīntài.",
        targetTranslation = "Harus menjaga pola pikir yang baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:Yào", "好:hǎo", "心态。:xīntài.", "保持:bǎochí"),
        correctAnswer = "要,保持,好,心态。",
        audioToSpeak = "要保持好心态。"
    ),
    Exercise(
        id = "u115_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很注意形象。",
        targetPinyin = "Tā hěn zhùyì xíngxiàng.",
        targetTranslation = "Dia sangat memperhatikan citra diri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "他:Tā", "注意:zhùyì", "形象。:xíngxiàng."),
        correctAnswer = "他,很,注意,形象。",
        audioToSpeak = "他很注意形象。"
    ),
    Exercise(
        id = "u115_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要保持好心态。",
        targetPinyin = "Yào bǎochí hǎo xīntài.",
        targetTranslation = "Harus menjaga pola pikir yang baik.",
        sentenceWithBlank = "____ 保持 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要:Yào", "心态。:xīntài.", "好:hǎo", "保持:bǎochí"),
        correctAnswer = "要,心态。",
        audioToSpeak = "要保持好心态。"
    ),
    Exercise(
        id = "u115_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很注意形象。",
        targetPinyin = "Tā hěn zhùyì xíngxiàng.",
        targetTranslation = "Dia sangat memperhatikan citra diri.",
        sentenceWithBlank = "____ 很 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "形象。:xíngxiàng.", "很:hěn", "注意:zhùyì"),
        correctAnswer = "他,形象。",
        audioToSpeak = "他很注意形象。"
    ),
    Exercise(
        id = "u115_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心态",
        targetPinyin = "xīntài",
        targetTranslation = "Pola pikir / sikap mental",
        correctAnswer = "Pola pikir / sikap mental",
        audioToSpeak = "心态",
        pictureOptions = listOf(
            PictureOption("u115_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u115_s2_p1_opt1_1", "Pola pikir / sikap mental", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u115_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        targetTranslation = "Citra / sosok",
        correctAnswer = "Citra / sosok",
        audioToSpeak = "形象",
        pictureOptions = listOf(
            PictureOption("u115_s2_p1_opt2_1", "Citra / sosok", "", R.drawable.art_digi_camera, true),
            PictureOption("u115_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u115_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u115_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男子",
        targetPinyin = "nánzǐ",
        targetTranslation = "Pria / laki-laki",
        correctAnswer = "Pria / laki-laki",
        audioToSpeak = "男子",
        pictureOptions = listOf(
            PictureOption("u115_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s2_p1_q3_pc1_opt1", "Pria / laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u115_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s2_p1_m3_1", "心态", "xīntài", "Pola pikir / sikap mental"),
            MatchPairItem("u115_s2_p1_m3_2", "形象", "xíngxiàng", "Citra / sosok"),
            MatchPairItem("u115_s2_p1_m3_3", "男子", "nánzǐ", "Pria / laki-laki")
        )
    ),

    Exercise(
        id = "u115_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola pikir / sikap mental",
        sentenceWithBlank = "心态 (________)",
        targetHanzi = "心态",
        targetPinyin = "xīntài",
        correctAnswer = "xintai",
        keyboardKeys = listOf("x", "i", "n", "t", "a", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "心态"
    ),

    Exercise(
        id = "u115_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Citra / sosok",
        sentenceWithBlank = "形象 (________)",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        correctAnswer = "xingxiang",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "形象"
    ),

    Exercise(
        id = "u115_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要 保持 好 心态。",
        targetPinyin = "Yào bǎochí hǎo xīntài.",
        targetTranslation = "Harus menjaga pola pikir yang baik.",
        correctAnswer = "Harus menjaga pola pikir yang baik.",
        audioToSpeak = "要保持好心态。",
        options = listOf(
            "Harus menjaga pola pikir yang baik.",
            "Pria itu adalah tetangga baru kami.",
            "Saat ujian jagalah sikap mental yang santai.",
            "Panjang meja ini dua meter."
        )
    ),

    Exercise(
        id = "u115_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 很 注意 形象。",
        targetPinyin = "Tā hěn zhùyì xíngxiàng.",
        targetTranslation = "Dia sangat memperhatikan citra diri.",
        correctAnswer = "Dia sangat memperhatikan citra diri.",
        illustrationRes = 0,
        audioToSpeak = "他很注意形象。",
        options = listOf(
            "Dia sangat memperhatikan citra diri.",
            "Tolong ukur lebarnya sebentar.",
            "Lebar jalan ini cukup untuk dua mobil.",
            "Saat membeli celana harus melihat panjangnya."
        )
    ),

    Exercise(
        id = "u115_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harus menjaga pola pikir yang baik.",
        targetHanzi = "要 保持 好 心态。",
        targetPinyin = "Yào bǎochí hǎo xīntài.",
        wordChips = listOf("要:Yào", "好:hǎo", "心态。:xīntài.", "保持:bǎochí"),
        correctAnswer = "要,保持,好,心态。",
        illustrationRes = 0,
        audioToSpeak = "要保持好心态。"
    ),

    Exercise(
        id = "u115_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat memperhatikan citra diri.",
        targetHanzi = "他 很 注意 形象。",
        targetPinyin = "Tā hěn zhùyì xíngxiàng.",
        wordChips = listOf("很:hěn", "他:Tā", "注意:zhùyì", "形象。:xíngxiàng."),
        correctAnswer = "他,很,注意,形象。",
        audioToSpeak = "他很注意形象。"
    )
)

val bab115Stage2Part2Exercises = listOf(
    Exercise(
        id = "u115_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        targetTranslation = "Citra / sosok",
        correctAnswer = "Citra / sosok",
        audioToSpeak = "形象",
        pictureOptions = listOf(
            PictureOption("u115_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s2_p2_opt1_1", "Citra / sosok", "", R.drawable.art_digi_camera, true),
            PictureOption("u115_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u115_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男子",
        targetPinyin = "nánzǐ",
        targetTranslation = "Pria / laki-laki",
        correctAnswer = "Pria / laki-laki",
        audioToSpeak = "男子",
        pictureOptions = listOf(
            PictureOption("u115_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s2_p2_opt2_1", "Pria / laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u115_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心态",
        targetPinyin = "xīntài",
        targetTranslation = "Pola pikir / sikap mental",
        correctAnswer = "Pola pikir / sikap mental",
        audioToSpeak = "心态",
        pictureOptions = listOf(
            PictureOption("u115_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s2_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u115_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s2_p2_q3_pc1_opt3", "Pola pikir / sikap mental", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u115_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s2_p2_m3_1", "心态", "xīntài", "Pola pikir / sikap mental"),
            MatchPairItem("u115_s2_p2_m3_2", "形象", "xíngxiàng", "Citra / sosok"),
            MatchPairItem("u115_s2_p2_m3_3", "男子", "nánzǐ", "Pria / laki-laki")
        )
    ),

    Exercise(
        id = "u115_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Citra / sosok",
        sentenceWithBlank = "形象 (________)",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        correctAnswer = "xingxiang",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "形象"
    ),

    Exercise(
        id = "u115_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pria / laki-laki",
        sentenceWithBlank = "男子 (________)",
        targetHanzi = "男子",
        targetPinyin = "nánzǐ",
        correctAnswer = "nanzi",
        keyboardKeys = listOf("n", "a", "z", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "男子"
    ),

    Exercise(
        id = "u115_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 男子 是 我们 新 邻居。",
        targetPinyin = "Nàwèi nánzǐ shì wǒmen xīn línjū.",
        targetTranslation = "Pria itu adalah tetangga baru kami.",
        correctAnswer = "Pria itu adalah tetangga baru kami.",
        audioToSpeak = "那位男子是我们新邻居。",
        options = listOf(
            "Pria itu adalah tetangga baru kami.",
            "Saat ujian jagalah sikap mental yang santai.",
            "Panjang meja ini dua meter.",
            "Tolong ukur lebarnya sebentar."
        )
    ),

    Exercise(
        id = "u115_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考试 时 保持 轻松 的 心态。",
        targetPinyin = "Kǎoshì shí bǎochí qīngsōng de xīntài.",
        targetTranslation = "Saat ujian jagalah sikap mental yang santai.",
        correctAnswer = "Saat ujian jagalah sikap mental yang santai.",
        illustrationRes = 0,
        audioToSpeak = "考试时保持轻松的心态。",
        options = listOf(
            "Saat ujian jagalah sikap mental yang santai.",
            "Lebar jalan ini cukup untuk dua mobil.",
            "Saat membeli celana harus melihat panjangnya.",
            "Cepat hentikan dia!"
        )
    ),

    Exercise(
        id = "u115_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pria itu adalah tetangga baru kami.",
        targetHanzi = "那位 男子 是 我们 新 邻居。",
        targetPinyin = "Nàwèi nánzǐ shì wǒmen xīn línjū.",
        wordChips = listOf("是:shì", "邻居。:línjū.", "那位:Nàwèi", "新:xīn", "男子:nánzǐ", "我们:wǒmen"),
        correctAnswer = "那位,男子,是,我们,新,邻居。",
        illustrationRes = 0,
        audioToSpeak = "那位男子是我们新邻居。"
    ),

    Exercise(
        id = "u115_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ujian jagalah sikap mental yang santai.",
        targetHanzi = "考试 时 保持 轻松 的 心态。",
        targetPinyin = "Kǎoshì shí bǎochí qīngsōng de xīntài.",
        wordChips = listOf("心态。:xīntài.", "保持:bǎochí", "的:de", "轻松:qīngsōng", "考试:Kǎoshì", "时:shí"),
        correctAnswer = "考试,时,保持,轻松,的,心态。",
        audioToSpeak = "考试时保持轻松的心态。"
    )
)
