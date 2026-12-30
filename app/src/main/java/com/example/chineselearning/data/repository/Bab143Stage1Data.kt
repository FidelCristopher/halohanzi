package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage1Part1Exercises = listOf(
    Exercise(
        id = "u143_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢学地理。",
        targetPinyin = "Wǒ xǐhuan xué dìlǐ.",
        targetTranslation = "Saya suka belajar geografi.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "地理。:dìlǐ.", "学:xué"),
        correctAnswer = "我,喜欢,学,地理。",
        audioToSpeak = "我喜欢学地理。"
    ),
    Exercise(
        id = "u143_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个位置很好。",
        targetPinyin = "Zhège wèizhì hěn hǎo.",
        targetTranslation = "Lokasi ini sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "很:hěn", "好。:hǎo.", "位置:wèizhì"),
        correctAnswer = "这个,位置,很,好。",
        audioToSpeak = "这个位置很好。"
    ),
    Exercise(
        id = "u143_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢学地理。",
        targetPinyin = "Wǒ xǐhuan xué dìlǐ.",
        targetTranslation = "Saya suka belajar geografi.",
        sentenceWithBlank = "____ 喜欢 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "地理。:dìlǐ.", "喜欢:xǐhuan", "学:xué"),
        correctAnswer = "我,地理。",
        audioToSpeak = "我喜欢学地理。"
    ),
    Exercise(
        id = "u143_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个位置很好。",
        targetPinyin = "Zhège wèizhì hěn hǎo.",
        targetTranslation = "Lokasi ini sangat bagus.",
        sentenceWithBlank = "____ 位置 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "很:hěn", "位置:wèizhì"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个位置很好。"
    ),
    Exercise(
        id = "u143_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地理",
        targetPinyin = "dìlǐ",
        targetTranslation = "geografi",
        correctAnswer = "geografi",
        audioToSpeak = "地理",
        pictureOptions = listOf(
            PictureOption("u143_s1_p1_opt1_1", "geografi", "", R.drawable.art_edu_study, true),
            PictureOption("u143_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u143_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        targetTranslation = "terletak di",
        correctAnswer = "terletak di",
        audioToSpeak = "位于",
        pictureOptions = listOf(
            PictureOption("u143_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u143_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s1_p1_opt2_1", "terletak di", "", R.drawable.art_med_healthy, true),
            PictureOption("u143_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u143_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位置",
        targetPinyin = "wèizhì",
        targetTranslation = "lokasi, posisi",
        correctAnswer = "lokasi, posisi",
        audioToSpeak = "位置",
        pictureOptions = listOf(
            PictureOption("u143_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s1_p1_q3_pc1_opt2", "lokasi, posisi", "", R.drawable.art_fam_room, true),
            PictureOption("u143_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u143_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s1_p1_m3_1", "地理", "dìlǐ", "geografi"),
            MatchPairItem("u143_s1_p1_m3_2", "位于", "wèiyú", "terletak di"),
            MatchPairItem("u143_s1_p1_m3_3", "位置", "wèizhì", "lokasi, posisi")
        )
    ),

    Exercise(
        id = "u143_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "geografi",
        sentenceWithBlank = "地理 (________)",
        targetHanzi = "地理",
        targetPinyin = "dìlǐ",
        correctAnswer = "dili",
        keyboardKeys = listOf("d", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "地理"
    ),

    Exercise(
        id = "u143_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak di",
        sentenceWithBlank = "位于 (________)",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        correctAnswer = "weiyu",
        keyboardKeys = listOf("w", "e", "i", "y", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "位于"
    ),

    Exercise(
        id = "u143_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 学 地理。",
        targetPinyin = "Wǒ xǐhuan xué dìlǐ.",
        targetTranslation = "Saya suka belajar geografi.",
        correctAnswer = "Saya suka belajar geografi.",
        audioToSpeak = "我喜欢学地理。",
        options = listOf(
            "Saya suka belajar geografi.",
            "Taman ada di pusat kota.",
            "Kami tinggal di tempat tinggi.",
            "Di antara teman sekelas, siapa yang berlari paling cepat?"
        )
    ),

    Exercise(
        id = "u143_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 位置 很 好。",
        targetPinyin = "Zhège wèizhì hěn hǎo.",
        targetTranslation = "Lokasi ini sangat bagus.",
        correctAnswer = "Lokasi ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这个位置很好。",
        options = listOf(
            "Lokasi ini sangat bagus.",
            "Di antara teman sekelas, siapa yang berlari paling cepat?",
            "Di tengah alun-alun ada sebuah jam besar.",
            "Ruang kamar ini sangat besar."
        )
    ),

    Exercise(
        id = "u143_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka belajar geografi.",
        targetHanzi = "我 喜欢 学 地理。",
        targetPinyin = "Wǒ xǐhuan xué dìlǐ.",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "地理。:dìlǐ.", "学:xué"),
        correctAnswer = "我,喜欢,学,地理。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢学地理。"
    ),

    Exercise(
        id = "u143_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lokasi ini sangat bagus.",
        targetHanzi = "这个 位置 很 好。",
        targetPinyin = "Zhège wèizhì hěn hǎo.",
        wordChips = listOf("这个:Zhège", "很:hěn", "好。:hǎo.", "位置:wèizhì"),
        correctAnswer = "这个,位置,很,好。",
        audioToSpeak = "这个位置很好。"
    )
)

val bab143Stage1Part2Exercises = listOf(
    Exercise(
        id = "u143_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        targetTranslation = "terletak di",
        correctAnswer = "terletak di",
        audioToSpeak = "位于",
        pictureOptions = listOf(
            PictureOption("u143_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u143_s1_p2_opt1_1", "terletak di", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u143_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位置",
        targetPinyin = "wèizhì",
        targetTranslation = "lokasi, posisi",
        correctAnswer = "lokasi, posisi",
        audioToSpeak = "位置",
        pictureOptions = listOf(
            PictureOption("u143_s1_p2_opt2_1", "lokasi, posisi", "", R.drawable.art_fam_room, true),
            PictureOption("u143_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u143_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地理",
        targetPinyin = "dìlǐ",
        targetTranslation = "geografi",
        correctAnswer = "geografi",
        audioToSpeak = "地理",
        pictureOptions = listOf(
            PictureOption("u143_s1_p2_q3_pc1_opt4", "geografi", "", R.drawable.art_edu_study, true),
            PictureOption("u143_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u143_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s1_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u143_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s1_p2_m3_1", "地理", "dìlǐ", "geografi"),
            MatchPairItem("u143_s1_p2_m3_2", "位于", "wèiyú", "terletak di"),
            MatchPairItem("u143_s1_p2_m3_3", "位置", "wèizhì", "lokasi, posisi")
        )
    ),

    Exercise(
        id = "u143_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak di",
        sentenceWithBlank = "位于 (________)",
        targetHanzi = "位于",
        targetPinyin = "wèiyú",
        correctAnswer = "weiyu",
        keyboardKeys = listOf("w", "e", "i", "y", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "位于"
    ),

    Exercise(
        id = "u143_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokasi, posisi",
        sentenceWithBlank = "位置 (________)",
        targetHanzi = "位置",
        targetPinyin = "wèizhì",
        correctAnswer = "weizhi",
        keyboardKeys = listOf("w", "e", "i", "z", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "位置"
    ),

    Exercise(
        id = "u143_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 位于 公园 的 东边。",
        targetPinyin = "Xuéxiào wèiyú gōngyuán de dōngbiān.",
        targetTranslation = "Sekolah terletak di sebelah timur taman.",
        correctAnswer = "Sekolah terletak di sebelah timur taman.",
        audioToSpeak = "学校位于公园的东边。",
        options = listOf(
            "Sekolah terletak di sebelah timur taman.",
            "Kami tinggal di tempat tinggi.",
            "Di antara teman sekelas, siapa yang berlari paling cepat?",
            "Di tengah alun-alun ada sebuah jam besar."
        )
    ),

    Exercise(
        id = "u143_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 告诉 我 你的 位置。",
        targetPinyin = "Qǐng gàosu wǒ nǐde wèizhì.",
        targetTranslation = "Tolong beri tahu saya posisimu.",
        correctAnswer = "Tolong beri tahu saya posisimu.",
        illustrationRes = 0,
        audioToSpeak = "请告诉我你的位置。",
        options = listOf(
            "Tolong beri tahu saya posisimu.",
            "Di tengah alun-alun ada sebuah jam besar.",
            "Ruang kamar ini sangat besar.",
            "Pesawat terbang di udara."
        )
    ),

    Exercise(
        id = "u143_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah terletak di sebelah timur taman.",
        targetHanzi = "学校 位于 公园 的 东边。",
        targetPinyin = "Xuéxiào wèiyú gōngyuán de dōngbiān.",
        wordChips = listOf("公园:gōngyuán", "东边。:dōngbiān.", "的:de", "学校:Xuéxiào", "位于:wèiyú"),
        correctAnswer = "学校,位于,公园,的,东边。",
        illustrationRes = 0,
        audioToSpeak = "学校位于公园的东边。"
    ),

    Exercise(
        id = "u143_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri tahu saya posisimu.",
        targetHanzi = "请 告诉 我 你的 位置。",
        targetPinyin = "Qǐng gàosu wǒ nǐde wèizhì.",
        wordChips = listOf("你的:nǐde", "告诉:gàosu", "我:wǒ", "位置。:wèizhì.", "请:Qǐng"),
        correctAnswer = "请,告诉,我,你的,位置。",
        audioToSpeak = "请告诉我你的位置。"
    )
)
