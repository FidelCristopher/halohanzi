package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage7Part1Exercises = listOf(
    Exercise(
        id = "u164_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我赞成你的意见。",
        targetPinyin = "Wǒ zànchéng nǐ de yìjiàn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        dialogueSpeakerText = "这个课针对初学者。",
        dialogueSpeakerPinyin = "Zhège kè zhēnduì chūxuézhě.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "我:Wǒ", "意见。:yìjiàn.", "赞成:zànchéng", "的:de"),
        correctAnswer = "我,赞成,你,的,意见。",
        audioToSpeak = "我赞成你的意见。"
    ),
    Exercise(
        id = "u164_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个课针对初学者。",
        targetPinyin = "Zhège kè zhēnduì chūxuézhě.",
        targetTranslation = "Kelas ini ditujukan untuk pemula.",
        dialogueSpeakerText = "我赞成你的意见。",
        dialogueSpeakerPinyin = "Wǒ zànchéng nǐ de yìjiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("课:kè", "初学者。:chūxuézhě.", "针对:zhēnduì", "这个:Zhège"),
        correctAnswer = "这个,课,针对,初学者。",
        audioToSpeak = "这个课针对初学者。"
    ),
    Exercise(
        id = "u164_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我赞成你的意见。",
        targetPinyin = "Wǒ zànchéng nǐ de yìjiàn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        sentenceWithBlank = "____ 赞成 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "意见。:yìjiàn.", "你:nǐ", "赞成:zànchéng"),
        correctAnswer = "我,意见。",
        audioToSpeak = "我赞成你的意见。"
    ),
    Exercise(
        id = "u164_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个课针对初学者。",
        targetPinyin = "Zhège kè zhēnduì chūxuézhě.",
        targetTranslation = "Kelas ini ditujukan untuk pemula.",
        sentenceWithBlank = "____ 课 针对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "初学者。:chūxuézhě.", "课:kè", "针对:zhēnduì"),
        correctAnswer = "这个,初学者。",
        audioToSpeak = "这个课针对初学者。"
    ),
    Exercise(
        id = "u164_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞成",
        targetPinyin = "zànchéng",
        targetTranslation = "Menyetujui / mendukung",
        correctAnswer = "Menyetujui / mendukung",
        audioToSpeak = "赞成",
        pictureOptions = listOf(
            PictureOption("u164_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s7_p1_opt1_1", "Menyetujui / mendukung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u164_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        targetTranslation = "Menargetkan / terhadap",
        correctAnswer = "Menargetkan / terhadap",
        audioToSpeak = "针对",
        pictureOptions = listOf(
            PictureOption("u164_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s7_p1_opt2_1", "Menargetkan / terhadap", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u164_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u164_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s7_p1_m3_1", "赞成", "zànchéng", "Menyetujui / mendukung"),
            MatchPairItem("u164_s7_p1_m3_2", "针对", "zhēnduì", "Menargetkan / terhadap")
        )
    ),

    Exercise(
        id = "u164_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyetujui / mendukung",
        sentenceWithBlank = "赞成 (________)",
        targetHanzi = "赞成",
        targetPinyin = "zànchéng",
        correctAnswer = "zancheng",
        keyboardKeys = listOf("z", "a", "n", "c", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "赞成"
    ),

    Exercise(
        id = "u164_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menargetkan / terhadap",
        sentenceWithBlank = "针对 (________)",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        correctAnswer = "zhendui",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "i", "a", "o", "g", "s", "t"),
        audioToSpeak = "针对"
    ),

    Exercise(
        id = "u164_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 赞成 你 的 意见。",
        targetPinyin = "Wǒ zànchéng nǐ de yìjiàn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        correctAnswer = "Saya setuju dengan pendapatmu.",
        audioToSpeak = "我赞成你的意见。",
        options = listOf(
            "Saya setuju dengan pendapatmu.",
            "Kita harus meningkatkan efisiensi belajar setiap hari.",
            "Ini adalah hasil kerja semua orang.",
            "Di pohon berbuah apel."
        )
    ),

    Exercise(
        id = "u164_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 课 针对 初学者。",
        targetPinyin = "Zhège kè zhēnduì chūxuézhě.",
        targetTranslation = "Kelas ini ditujukan untuk pemula.",
        correctAnswer = "Kelas ini ditujukan untuk pemula.",
        illustrationRes = 0,
        audioToSpeak = "这个课针对初学者。",
        options = listOf(
            "Kelas ini ditujukan untuk pemula.",
            "Ceroboh mudah menyebabkan banyak kesalahan.",
            "Saya setuju dengan pendapatmu.",
            "Semua orang menyetujui ide bagus ini."
        )
    ),

    Exercise(
        id = "u164_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        targetHanzi = "我 赞成 你 的 意见。",
        targetPinyin = "Wǒ zànchéng nǐ de yìjiàn.",
        wordChips = listOf("你:nǐ", "我:Wǒ", "意见。:yìjiàn.", "赞成:zànchéng", "的:de"),
        correctAnswer = "我,赞成,你,的,意见。",
        illustrationRes = 0,
        audioToSpeak = "我赞成你的意见。"
    ),

    Exercise(
        id = "u164_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelas ini ditujukan untuk pemula.",
        targetHanzi = "这个 课 针对 初学者。",
        targetPinyin = "Zhège kè zhēnduì chūxuézhě.",
        wordChips = listOf("课:kè", "初学者。:chūxuézhě.", "针对:zhēnduì", "这个:Zhège"),
        correctAnswer = "这个,课,针对,初学者。",
        audioToSpeak = "这个课针对初学者。"
    )
)

val bab164Stage7Part2Exercises = listOf(
    Exercise(
        id = "u164_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        targetTranslation = "Menargetkan / terhadap",
        correctAnswer = "Menargetkan / terhadap",
        audioToSpeak = "针对",
        pictureOptions = listOf(
            PictureOption("u164_s7_p2_opt1_1", "Menargetkan / terhadap", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u164_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u164_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞成",
        targetPinyin = "zànchéng",
        targetTranslation = "Menyetujui / mendukung",
        correctAnswer = "Menyetujui / mendukung",
        audioToSpeak = "赞成",
        pictureOptions = listOf(
            PictureOption("u164_s7_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s7_p2_q2_pc1_opt4", "Menyetujui / mendukung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u164_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s7_p2_m2_1", "赞成", "zànchéng", "Menyetujui / mendukung"),
            MatchPairItem("u164_s7_p2_m2_2", "针对", "zhēnduì", "Menargetkan / terhadap")
        )
    ),

    Exercise(
        id = "u164_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menargetkan / terhadap",
        sentenceWithBlank = "针对 (________)",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        correctAnswer = "zhendui",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "i", "a", "o", "g", "s", "t"),
        audioToSpeak = "针对"
    ),

    Exercise(
        id = "u164_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 赞成 这个 好 主意。",
        targetPinyin = "Dàjiā dōu zànchéng zhège hǎo zhǔyi.",
        targetTranslation = "Semua orang menyetujui ide bagus ini.",
        correctAnswer = "Semua orang menyetujui ide bagus ini.",
        audioToSpeak = "大家都赞成这个好主意。",
        options = listOf(
            "Semua orang menyetujui ide bagus ini.",
            "Ini adalah hasil kerja semua orang.",
            "Di pohon berbuah apel.",
            "Dia memiliki prestasi besar di bidang sains."
        )
    ),

    Exercise(
        id = "u164_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 针对 这个问题 讨论 了 很久。",
        targetPinyin = "Wǒmen zhēnduì zhègèwèntí tǎolùn le hěnjiǔ.",
        targetTranslation = "Kami berdiskusi lama mengenai masalah ini.",
        correctAnswer = "Kami berdiskusi lama mengenai masalah ini.",
        illustrationRes = 0,
        audioToSpeak = "我们针对这个问题讨论了很久。",
        options = listOf(
            "Kami berdiskusi lama mengenai masalah ini.",
            "Saya setuju dengan pendapatmu.",
            "Kelas ini ditujukan untuk pemula.",
            "Semua orang menyetujui ide bagus ini."
        )
    ),

    Exercise(
        id = "u164_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menyetujui ide bagus ini.",
        targetHanzi = "大家 都 赞成 这个 好 主意。",
        targetPinyin = "Dàjiā dōu zànchéng zhège hǎo zhǔyi.",
        wordChips = listOf("这个:zhège", "大家:Dàjiā", "都:dōu", "好:hǎo", "赞成:zànchéng", "主意。:zhǔyi."),
        correctAnswer = "大家,都,赞成,这个,好,主意。",
        illustrationRes = 0,
        audioToSpeak = "大家都赞成这个好主意。"
    ),

    Exercise(
        id = "u164_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berdiskusi lama mengenai masalah ini.",
        targetHanzi = "我们 针对 这个问题 讨论 了 很久。",
        targetPinyin = "Wǒmen zhēnduì zhègèwèntí tǎolùn le hěnjiǔ.",
        wordChips = listOf("我们:Wǒmen", "讨论:tǎolùn", "了:le", "很久。:hěnjiǔ.", "这个问题:zhègèwèntí", "针对:zhēnduì"),
        correctAnswer = "我们,针对,这个问题,讨论,了,很久。",
        audioToSpeak = "我们针对这个问题讨论了很久。"
    )
)
