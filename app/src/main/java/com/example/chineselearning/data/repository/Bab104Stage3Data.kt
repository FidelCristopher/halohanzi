package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage3Part1Exercises = listOf(
    Exercise(
        id = "u104_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "仅剩五分钟了。",
        targetPinyin = "Jǐn shèng wǔ fēnzhōng le.",
        targetTranslation = "Hanya tersisa lima menit lagi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("五:wǔ", "分钟:fēnzhōng", "剩:shèng", "了。:le.", "仅:Jǐn"),
        correctAnswer = "仅,剩,五,分钟,了。",
        audioToSpeak = "仅剩五分钟了。"
    ),
    Exercise(
        id = "u104_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别光说，要做。",
        targetPinyin = "Bié guāng shuō, yào zuò.",
        targetTranslation = "Jangan hanya bicara, harus dikerjakan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("说，:shuō,", "做。:zuò.", "光:guāng", "别:Bié", "要:yào"),
        correctAnswer = "别,光,说，,要,做。",
        audioToSpeak = "别光说，要做。"
    ),
    Exercise(
        id = "u104_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "仅剩五分钟了。",
        targetPinyin = "Jǐn shèng wǔ fēnzhōng le.",
        targetTranslation = "Hanya tersisa lima menit lagi.",
        sentenceWithBlank = "____ 剩 五 分钟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("仅:Jǐn", "了。:le.", "五:wǔ", "分钟:fēnzhōng"),
        correctAnswer = "仅,了。",
        audioToSpeak = "仅剩五分钟了。"
    ),
    Exercise(
        id = "u104_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别光说，要做。",
        targetPinyin = "Bié guāng shuō, yào zuò.",
        targetTranslation = "Jangan hanya bicara, harus dikerjakan.",
        sentenceWithBlank = "____ 光 说， 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "做。:zuò.", "说，:shuō,", "光:guāng"),
        correctAnswer = "别,做。",
        audioToSpeak = "别光说，要做。"
    ),
    Exercise(
        id = "u104_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅",
        targetPinyin = "jǐn",
        targetTranslation = "Hanya / semata-mata",
        correctAnswer = "Hanya / semata-mata",
        audioToSpeak = "仅",
        pictureOptions = listOf(
            PictureOption("u104_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u104_s3_p1_opt1_1", "Hanya / semata-mata", "", R.drawable.art_med_healthy, true),
            PictureOption("u104_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u104_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        targetTranslation = "Semata-mata / hanya",
        correctAnswer = "Semata-mata / hanya",
        audioToSpeak = "仅仅",
        pictureOptions = listOf(
            PictureOption("u104_s3_p1_opt2_1", "Semata-mata / hanya", "", R.drawable.art_fam_home, true),
            PictureOption("u104_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u104_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光",
        targetPinyin = "guāng",
        targetTranslation = "Hanya / cahaya",
        correctAnswer = "Hanya / cahaya",
        audioToSpeak = "光",
        pictureOptions = listOf(
            PictureOption("u104_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s3_p1_q3_pc1_opt2", "Hanya / cahaya", "", R.drawable.art_sun_morning, true),
            PictureOption("u104_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u104_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p1_m3_1", "仅", "jǐn", "Hanya / semata-mata"),
            MatchPairItem("u104_s3_p1_m3_2", "仅仅", "jǐnjǐn", "Semata-mata / hanya"),
            MatchPairItem("u104_s3_p1_m3_3", "光", "guāng", "Hanya / cahaya")
        )
    ),

    Exercise(
        id = "u104_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hanya / semata-mata",
        sentenceWithBlank = "仅 (________)",
        targetHanzi = "仅",
        targetPinyin = "jǐn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "仅"
    ),

    Exercise(
        id = "u104_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semata-mata / hanya",
        sentenceWithBlank = "仅仅 (________)",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        correctAnswer = "jinjin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "仅仅"
    ),

    Exercise(
        id = "u104_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "仅 剩 五 分钟 了。",
        targetPinyin = "Jǐn shèng wǔ fēnzhōng le.",
        targetTranslation = "Hanya tersisa lima menit lagi.",
        correctAnswer = "Hanya tersisa lima menit lagi.",
        audioToSpeak = "仅剩五分钟了。",
        options = listOf(
            "Hanya tersisa lima menit lagi.",
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Jangan hanya bicara, harus dikerjakan.",
            "Aku baru belajar selama dua bulan saja."
        )
    ),

    Exercise(
        id = "u104_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 光 说， 要 做。",
        targetPinyin = "Bié guāng shuō, yào zuò.",
        targetTranslation = "Jangan hanya bicara, harus dikerjakan.",
        correctAnswer = "Jangan hanya bicara, harus dikerjakan.",
        illustrationRes = 0,
        audioToSpeak = "别光说，要做。",
        options = listOf(
            "Jangan hanya bicara, harus dikerjakan.",
            "Aku sangat berterima kasih padamu.",
            "Aku sepenuhnya setuju dengan pendapatmu.",
            "Seluruh teman sekelas menyukainya."
        )
    ),

    Exercise(
        id = "u104_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya tersisa lima menit lagi.",
        targetHanzi = "仅 剩 五 分钟 了。",
        targetPinyin = "Jǐn shèng wǔ fēnzhōng le.",
        wordChips = listOf("五:wǔ", "分钟:fēnzhōng", "剩:shèng", "了。:le.", "仅:Jǐn"),
        correctAnswer = "仅,剩,五,分钟,了。",
        illustrationRes = 0,
        audioToSpeak = "仅剩五分钟了。"
    ),

    Exercise(
        id = "u104_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan hanya bicara, harus dikerjakan.",
        targetHanzi = "别 光 说， 要 做。",
        targetPinyin = "Bié guāng shuō, yào zuò.",
        wordChips = listOf("说，:shuō,", "做。:zuò.", "光:guāng", "别:Bié", "要:yào"),
        correctAnswer = "别,光,说，,要,做。",
        audioToSpeak = "别光说，要做。"
    )
)

val bab104Stage3Part2Exercises = listOf(
    Exercise(
        id = "u104_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        targetTranslation = "Semata-mata / hanya",
        correctAnswer = "Semata-mata / hanya",
        audioToSpeak = "仅仅",
        pictureOptions = listOf(
            PictureOption("u104_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s3_p2_opt1_1", "Semata-mata / hanya", "", R.drawable.art_edu_notebook, true),
            PictureOption("u104_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u104_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光",
        targetPinyin = "guāng",
        targetTranslation = "Hanya / cahaya",
        correctAnswer = "Hanya / cahaya",
        audioToSpeak = "光",
        pictureOptions = listOf(
            PictureOption("u104_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s3_p2_opt2_1", "Hanya / cahaya", "", R.drawable.art_sun_morning, true),
            PictureOption("u104_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u104_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅",
        targetPinyin = "jǐn",
        targetTranslation = "Hanya / semata-mata",
        correctAnswer = "Hanya / semata-mata",
        audioToSpeak = "仅",
        pictureOptions = listOf(
            PictureOption("u104_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s3_p2_q3_pc1_opt4", "Hanya / semata-mata", "", R.drawable.art_med_healthy, true),
            PictureOption("u104_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u104_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s3_p2_m3_1", "仅", "jǐn", "Hanya / semata-mata"),
            MatchPairItem("u104_s3_p2_m3_2", "仅仅", "jǐnjǐn", "Semata-mata / hanya"),
            MatchPairItem("u104_s3_p2_m3_3", "光", "guāng", "Hanya / cahaya")
        )
    ),

    Exercise(
        id = "u104_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semata-mata / hanya",
        sentenceWithBlank = "仅仅 (________)",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        correctAnswer = "jinjin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "仅仅"
    ),

    Exercise(
        id = "u104_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hanya / cahaya",
        sentenceWithBlank = "光 (________)",
        targetHanzi = "光",
        targetPinyin = "guāng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "光"
    ),

    Exercise(
        id = "u104_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 仅仅 学 了 两 个月。",
        targetPinyin = "Wǒ jǐnjǐn xué le liǎng gèyuè.",
        targetTranslation = "Aku baru belajar selama dua bulan saja.",
        correctAnswer = "Aku baru belajar selama dua bulan saja.",
        audioToSpeak = "我仅仅学了两个月。",
        options = listOf(
            "Aku baru belajar selama dua bulan saja.",
            "Hanya tersisa lima menit lagi.",
            "Jangan hanya bicara, harus dikerjakan.",
            "Jangan hanya bermain, harus belajar juga."
        )
    ),

    Exercise(
        id = "u104_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 光 玩， 还 要 学习。",
        targetPinyin = "Bié guāng wán, hái yào xuéxí.",
        targetTranslation = "Jangan hanya bermain, harus belajar juga.",
        correctAnswer = "Jangan hanya bermain, harus belajar juga.",
        illustrationRes = 0,
        audioToSpeak = "别光玩，还要学习。",
        options = listOf(
            "Jangan hanya bermain, harus belajar juga.",
            "Aku sepenuhnya setuju dengan pendapatmu.",
            "Seluruh teman sekelas menyukainya.",
            "Masakan hari ini sudah kuhabiskan seluruhnya."
        )
    ),

    Exercise(
        id = "u104_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku baru belajar selama dua bulan saja.",
        targetHanzi = "我 仅仅 学 了 两 个月。",
        targetPinyin = "Wǒ jǐnjǐn xué le liǎng gèyuè.",
        wordChips = listOf("了:le", "我:Wǒ", "学:xué", "仅仅:jǐnjǐn", "个月。:gèyuè.", "两:liǎng"),
        correctAnswer = "我,仅仅,学,了,两,个月。",
        illustrationRes = 0,
        audioToSpeak = "我仅仅学了两个月。"
    ),

    Exercise(
        id = "u104_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan hanya bermain, harus belajar juga.",
        targetHanzi = "别 光 玩， 还 要 学习。",
        targetPinyin = "Bié guāng wán, hái yào xuéxí.",
        wordChips = listOf("别:Bié", "还:hái", "要:yào", "玩，:wán,", "光:guāng", "学习。:xuéxí."),
        correctAnswer = "别,光,玩，,还,要,学习。",
        audioToSpeak = "别光玩，还要学习。"
    )
)
