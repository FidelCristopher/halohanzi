package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage2Part1Exercises = listOf(
    Exercise(
        id = "u151_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我记忆很深刻。",
        targetPinyin = "Wǒ jìyì hěn shēnkè.",
        targetTranslation = "Ingatan saya sangat mendalam.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "深刻。:shēnkè.", "记忆:jìyì", "我:Wǒ"),
        correctAnswer = "我,记忆,很,深刻。",
        audioToSpeak = "我记忆很深刻。"
    ),
    Exercise(
        id = "u151_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我体会你的心情。",
        targetPinyin = "Wǒ tǐhuì nǐ de xīnqíng.",
        targetTranslation = "Saya memahami perasaanmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "你:nǐ", "我:Wǒ", "心情。:xīnqíng.", "体会:tǐhuì"),
        correctAnswer = "我,体会,你,的,心情。",
        audioToSpeak = "我体会你的心情。"
    ),
    Exercise(
        id = "u151_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我记忆很深刻。",
        targetPinyin = "Wǒ jìyì hěn shēnkè.",
        targetTranslation = "Ingatan saya sangat mendalam.",
        sentenceWithBlank = "____ 记忆 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "深刻。:shēnkè.", "很:hěn", "记忆:jìyì"),
        correctAnswer = "我,深刻。",
        audioToSpeak = "我记忆很深刻。"
    ),
    Exercise(
        id = "u151_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我体会你的心情。",
        targetPinyin = "Wǒ tǐhuì nǐ de xīnqíng.",
        targetTranslation = "Saya memahami perasaanmu.",
        sentenceWithBlank = "____ 体会 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "心情。:xīnqíng.", "的:de", "你:nǐ"),
        correctAnswer = "我,心情。",
        audioToSpeak = "我体会你的心情。"
    ),
    Exercise(
        id = "u151_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记忆",
        targetPinyin = "jìyì",
        targetTranslation = "Ingatan / mengingat",
        correctAnswer = "Ingatan / mengingat",
        audioToSpeak = "记忆",
        pictureOptions = listOf(
            PictureOption("u151_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u151_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s2_p1_opt1_1", "Ingatan / mengingat", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u151_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        targetTranslation = "Kesadaran / menyadari",
        correctAnswer = "Kesadaran / menyadari",
        audioToSpeak = "意识",
        pictureOptions = listOf(
            PictureOption("u151_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u151_s2_p1_opt2_1", "Kesadaran / menyadari", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u151_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体会",
        targetPinyin = "tǐhuì",
        targetTranslation = "Menghayati / memahami",
        correctAnswer = "Menghayati / memahami",
        audioToSpeak = "体会",
        pictureOptions = listOf(
            PictureOption("u151_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u151_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u151_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u151_s2_p1_q3_pc1_opt1", "Menghayati / memahami", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u151_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s2_p1_m3_1", "记忆", "jìyì", "Ingatan / mengingat"),
            MatchPairItem("u151_s2_p1_m3_2", "意识", "yìshí", "Kesadaran / menyadari"),
            MatchPairItem("u151_s2_p1_m3_3", "体会", "tǐhuì", "Menghayati / memahami")
        )
    ),

    Exercise(
        id = "u151_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ingatan / mengingat",
        sentenceWithBlank = "记忆 (________)",
        targetHanzi = "记忆",
        targetPinyin = "jìyì",
        correctAnswer = "jiyi",
        keyboardKeys = listOf("j", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "记忆"
    ),

    Exercise(
        id = "u151_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesadaran / menyadari",
        sentenceWithBlank = "意识 (________)",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "意识"
    ),

    Exercise(
        id = "u151_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 记忆 很 深刻。",
        targetPinyin = "Wǒ jìyì hěn shēnkè.",
        targetTranslation = "Ingatan saya sangat mendalam.",
        correctAnswer = "Ingatan saya sangat mendalam.",
        audioToSpeak = "我记忆很深刻。",
        options = listOf(
            "Ingatan saya sangat mendalam.",
            "Dia akhirnya menyadari dirinya salah.",
            "Kenangan masa kecil membuat hati hangat.",
            "Semua orang sangat sadar diri."
        )
    ),

    Exercise(
        id = "u151_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 体会 你 的 心情。",
        targetPinyin = "Wǒ tǐhuì nǐ de xīnqíng.",
        targetTranslation = "Saya memahami perasaanmu.",
        correctAnswer = "Saya memahami perasaanmu.",
        illustrationRes = 0,
        audioToSpeak = "我体会你的心情。",
        options = listOf(
            "Saya memahami perasaanmu.",
            "Tolong konfirmasi waktunya sebentar.",
            "Saya hampir tidak mengenalinya.",
            "Kita harus sadar diri mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u151_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ingatan saya sangat mendalam.",
        targetHanzi = "我 记忆 很 深刻。",
        targetPinyin = "Wǒ jìyì hěn shēnkè.",
        wordChips = listOf("很:hěn", "深刻。:shēnkè.", "记忆:jìyì", "我:Wǒ"),
        correctAnswer = "我,记忆,很,深刻。",
        illustrationRes = 0,
        audioToSpeak = "我记忆很深刻。"
    ),

    Exercise(
        id = "u151_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memahami perasaanmu.",
        targetHanzi = "我 体会 你 的 心情。",
        targetPinyin = "Wǒ tǐhuì nǐ de xīnqíng.",
        wordChips = listOf("的:de", "你:nǐ", "我:Wǒ", "心情。:xīnqíng.", "体会:tǐhuì"),
        correctAnswer = "我,体会,你,的,心情。",
        audioToSpeak = "我体会你的心情。"
    )
)

val bab151Stage2Part2Exercises = listOf(
    Exercise(
        id = "u151_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        targetTranslation = "Kesadaran / menyadari",
        correctAnswer = "Kesadaran / menyadari",
        audioToSpeak = "意识",
        pictureOptions = listOf(
            PictureOption("u151_s2_p2_opt1_1", "Kesadaran / menyadari", "", R.drawable.art_weather_snow, true),
            PictureOption("u151_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u151_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u151_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u151_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体会",
        targetPinyin = "tǐhuì",
        targetTranslation = "Menghayati / memahami",
        correctAnswer = "Menghayati / memahami",
        audioToSpeak = "体会",
        pictureOptions = listOf(
            PictureOption("u151_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u151_s2_p2_opt2_1", "Menghayati / memahami", "", R.drawable.art_med_healthy, true),
            PictureOption("u151_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u151_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u151_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记忆",
        targetPinyin = "jìyì",
        targetTranslation = "Ingatan / mengingat",
        correctAnswer = "Ingatan / mengingat",
        audioToSpeak = "记忆",
        pictureOptions = listOf(
            PictureOption("u151_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u151_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s2_p2_q3_pc1_opt3", "Ingatan / mengingat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u151_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s2_p2_m3_1", "记忆", "jìyì", "Ingatan / mengingat"),
            MatchPairItem("u151_s2_p2_m3_2", "意识", "yìshí", "Kesadaran / menyadari"),
            MatchPairItem("u151_s2_p2_m3_3", "体会", "tǐhuì", "Menghayati / memahami")
        )
    ),

    Exercise(
        id = "u151_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesadaran / menyadari",
        sentenceWithBlank = "意识 (________)",
        targetHanzi = "意识",
        targetPinyin = "yìshí",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "意识"
    ),

    Exercise(
        id = "u151_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghayati / memahami",
        sentenceWithBlank = "体会 (________)",
        targetHanzi = "体会",
        targetPinyin = "tǐhuì",
        correctAnswer = "tihui",
        keyboardKeys = listOf("t", "i", "h", "u", "a", "e", "o", "n", "g", "s", "l", "m"),
        audioToSpeak = "体会"
    ),

    Exercise(
        id = "u151_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 终于 意识 到 自己 错了。",
        targetPinyin = "Tā zhōngyú yìshí dào zìjǐ cuòle.",
        targetTranslation = "Dia akhirnya menyadari dirinya salah.",
        correctAnswer = "Dia akhirnya menyadari dirinya salah.",
        audioToSpeak = "他终于意识到自己错了。",
        options = listOf(
            "Dia akhirnya menyadari dirinya salah.",
            "Kenangan masa kecil membuat hati hangat.",
            "Semua orang sangat sadar diri.",
            "Tolong konfirmasi waktunya sebentar."
        )
    ),

    Exercise(
        id = "u151_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "童年 的 记忆 让 人 温暖。",
        targetPinyin = "Tóngnián de jìyì ràng rén wēnnuǎn.",
        targetTranslation = "Kenangan masa kecil membuat hati hangat.",
        correctAnswer = "Kenangan masa kecil membuat hati hangat.",
        illustrationRes = 0,
        audioToSpeak = "童年的记忆让人温暖。",
        options = listOf(
            "Kenangan masa kecil membuat hati hangat.",
            "Saya hampir tidak mengenalinya.",
            "Kita harus sadar diri mematuhi aturan lalu lintas.",
            "Tolong daftarkan informasi dulu."
        )
    ),

    Exercise(
        id = "u151_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia akhirnya menyadari dirinya salah.",
        targetHanzi = "他 终于 意识 到 自己 错了。",
        targetPinyin = "Tā zhōngyú yìshí dào zìjǐ cuòle.",
        wordChips = listOf("他:Tā", "到:dào", "终于:zhōngyú", "自己:zìjǐ", "错了。:cuòle.", "意识:yìshí"),
        correctAnswer = "他,终于,意识,到,自己,错了。",
        illustrationRes = 0,
        audioToSpeak = "他终于意识到自己错了。"
    ),

    Exercise(
        id = "u151_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kenangan masa kecil membuat hati hangat.",
        targetHanzi = "童年 的 记忆 让 人 温暖。",
        targetPinyin = "Tóngnián de jìyì ràng rén wēnnuǎn.",
        wordChips = listOf("童年:Tóngnián", "温暖。:wēnnuǎn.", "让:ràng", "人:rén", "记忆:jìyì", "的:de"),
        correctAnswer = "童年,的,记忆,让,人,温暖。",
        audioToSpeak = "童年的记忆让人温暖。"
    )
)
