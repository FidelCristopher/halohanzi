package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage2Part1Exercises = listOf(
    Exercise(
        id = "u113_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别怪我！",
        targetPinyin = "Bié guài wǒ!",
        targetTranslation = "Jangan salahkan aku!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("怪:guài", "我！:wǒ!", "别:Bié"),
        correctAnswer = "别,怪,我！",
        audioToSpeak = "别怪我！"
    ),
    Exercise(
        id = "u113_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们有点矛盾。",
        targetPinyin = "Tāmen yǒu diǎn máodùn.",
        targetTranslation = "Mereka ada sedikit konflik.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他们:Tāmen", "点:diǎn", "矛盾。:máodùn.", "有:yǒu"),
        correctAnswer = "他们,有,点,矛盾。",
        audioToSpeak = "他们有点矛盾。"
    ),
    Exercise(
        id = "u113_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别怪我！",
        targetPinyin = "Bié guài wǒ!",
        targetTranslation = "Jangan salahkan aku!",
        sentenceWithBlank = "____ 怪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "我！:wǒ!", "怪:guài", "他们:Tāmen"),
        correctAnswer = "别,我！",
        audioToSpeak = "别怪我！"
    ),
    Exercise(
        id = "u113_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们有点矛盾。",
        targetPinyin = "Tāmen yǒu diǎn máodùn.",
        targetTranslation = "Mereka ada sedikit konflik.",
        sentenceWithBlank = "____ 有 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "矛盾。:máodùn.", "点:diǎn", "有:yǒu"),
        correctAnswer = "他们,矛盾。",
        audioToSpeak = "他们有点矛盾。"
    ),
    Exercise(
        id = "u113_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矛盾",
        targetPinyin = "máodùn",
        targetTranslation = "Konflik / kontradiksi",
        correctAnswer = "Konflik / kontradiksi",
        audioToSpeak = "矛盾",
        pictureOptions = listOf(
            PictureOption("u113_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s2_p1_opt1_1", "Konflik / kontradiksi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u113_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u113_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怪",
        targetPinyin = "guài",
        targetTranslation = "Menyalahkan / aneh",
        correctAnswer = "Menyalahkan / aneh",
        audioToSpeak = "怪",
        pictureOptions = listOf(
            PictureOption("u113_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u113_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u113_s2_p1_opt2_1", "Menyalahkan / aneh", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u113_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓解",
        targetPinyin = "huǎnjiě",
        targetTranslation = "Meredakan / meringankan",
        correctAnswer = "Meredakan / meringankan",
        audioToSpeak = "缓解",
        pictureOptions = listOf(
            PictureOption("u113_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u113_s2_p1_q3_pc1_opt3", "Meredakan / meringankan", "", R.drawable.art_action_eat, true),
            PictureOption("u113_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u113_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p1_m3_1", "矛盾", "máodùn", "Konflik / kontradiksi"),
            MatchPairItem("u113_s2_p1_m3_2", "怪", "guài", "Menyalahkan / aneh"),
            MatchPairItem("u113_s2_p1_m3_3", "缓解", "huǎnjiě", "Meredakan / meringankan")
        )
    ),

    Exercise(
        id = "u113_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Konflik / kontradiksi",
        sentenceWithBlank = "矛盾 (________)",
        targetHanzi = "矛盾",
        targetPinyin = "máodùn",
        correctAnswer = "maodun",
        keyboardKeys = listOf("m", "a", "o", "d", "u", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "矛盾"
    ),

    Exercise(
        id = "u113_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyalahkan / aneh",
        sentenceWithBlank = "怪 (________)",
        targetHanzi = "怪",
        targetPinyin = "guài",
        correctAnswer = "guai",
        keyboardKeys = listOf("g", "u", "a", "i", "e", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "怪"
    ),

    Exercise(
        id = "u113_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 怪 我！",
        targetPinyin = "Bié guài wǒ!",
        targetTranslation = "Jangan salahkan aku!",
        correctAnswer = "Jangan salahkan aku!",
        audioToSpeak = "别怪我！",
        options = listOf(
            "Jangan salahkan aku!",
            "Mendengarkan musik dapat meredakan tekanan kerja.",
            "Saat ada konflik mari kita bicara baik-baik.",
            "Kami saling mempercayai satu sama lain."
        )
    ),

    Exercise(
        id = "u113_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 有 点 矛盾。",
        targetPinyin = "Tāmen yǒu diǎn máodùn.",
        targetTranslation = "Mereka ada sedikit konflik.",
        correctAnswer = "Mereka ada sedikit konflik.",
        illustrationRes = 0,
        audioToSpeak = "他们有点矛盾。",
        options = listOf(
            "Mereka ada sedikit konflik.",
            "Semua orang harus mematuhi aturan.",
            "Teman baik seharusnya saling memahami satu sama lain.",
            "Setiap orang harus mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u113_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan salahkan aku!",
        targetHanzi = "别 怪 我！",
        targetPinyin = "Bié guài wǒ!",
        wordChips = listOf("怪:guài", "我！:wǒ!", "别:Bié"),
        correctAnswer = "别,怪,我！",
        illustrationRes = 0,
        audioToSpeak = "别怪我！"
    ),

    Exercise(
        id = "u113_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka ada sedikit konflik.",
        targetHanzi = "他们 有 点 矛盾。",
        targetPinyin = "Tāmen yǒu diǎn máodùn.",
        wordChips = listOf("他们:Tāmen", "点:diǎn", "矛盾。:máodùn.", "有:yǒu"),
        correctAnswer = "他们,有,点,矛盾。",
        audioToSpeak = "他们有点矛盾。"
    )
)

val bab113Stage2Part2Exercises = listOf(
    Exercise(
        id = "u113_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怪",
        targetPinyin = "guài",
        targetTranslation = "Menyalahkan / aneh",
        correctAnswer = "Menyalahkan / aneh",
        audioToSpeak = "怪",
        pictureOptions = listOf(
            PictureOption("u113_s2_p2_opt1_1", "Menyalahkan / aneh", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u113_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓解",
        targetPinyin = "huǎnjiě",
        targetTranslation = "Meredakan / meringankan",
        correctAnswer = "Meredakan / meringankan",
        audioToSpeak = "缓解",
        pictureOptions = listOf(
            PictureOption("u113_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u113_s2_p2_opt2_1", "Meredakan / meringankan", "", R.drawable.art_action_eat, true),
            PictureOption("u113_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u113_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u113_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矛盾",
        targetPinyin = "máodùn",
        targetTranslation = "Konflik / kontradiksi",
        correctAnswer = "Konflik / kontradiksi",
        audioToSpeak = "矛盾",
        pictureOptions = listOf(
            PictureOption("u113_s2_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u113_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s2_p2_q3_pc1_opt1", "Konflik / kontradiksi", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u113_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s2_p2_m3_1", "矛盾", "máodùn", "Konflik / kontradiksi"),
            MatchPairItem("u113_s2_p2_m3_2", "怪", "guài", "Menyalahkan / aneh"),
            MatchPairItem("u113_s2_p2_m3_3", "缓解", "huǎnjiě", "Meredakan / meringankan")
        )
    ),

    Exercise(
        id = "u113_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyalahkan / aneh",
        sentenceWithBlank = "怪 (________)",
        targetHanzi = "怪",
        targetPinyin = "guài",
        correctAnswer = "guai",
        keyboardKeys = listOf("g", "u", "a", "i", "e", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "怪"
    ),

    Exercise(
        id = "u113_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meredakan / meringankan",
        sentenceWithBlank = "缓解 (________)",
        targetHanzi = "缓解",
        targetPinyin = "huǎnjiě",
        correctAnswer = "huanjie",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "缓解"
    ),

    Exercise(
        id = "u113_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听 音乐 可以 缓解 工作 压力。",
        targetPinyin = "Tīng yīnyuè kěyǐ huǎnjiě gōngzuò yālì.",
        targetTranslation = "Mendengarkan musik dapat meredakan tekanan kerja.",
        correctAnswer = "Mendengarkan musik dapat meredakan tekanan kerja.",
        audioToSpeak = "听音乐可以缓解工作压力。",
        options = listOf(
            "Mendengarkan musik dapat meredakan tekanan kerja.",
            "Saat ada konflik mari kita bicara baik-baik.",
            "Kami saling mempercayai satu sama lain.",
            "Semua orang harus mematuhi aturan."
        )
    ),

    Exercise(
        id = "u113_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 矛盾 时 我们 好好 谈。",
        targetPinyin = "Yǒu máodùn shí wǒmen hǎohǎo tán.",
        targetTranslation = "Saat ada konflik mari kita bicara baik-baik.",
        correctAnswer = "Saat ada konflik mari kita bicara baik-baik.",
        illustrationRes = 0,
        audioToSpeak = "有矛盾时我们好好谈。",
        options = listOf(
            "Saat ada konflik mari kita bicara baik-baik.",
            "Teman baik seharusnya saling memahami satu sama lain.",
            "Setiap orang harus mematuhi aturan lalu lintas.",
            "Ini adalah urusan besar."
        )
    ),

    Exercise(
        id = "u113_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik dapat meredakan tekanan kerja.",
        targetHanzi = "听 音乐 可以 缓解 工作 压力。",
        targetPinyin = "Tīng yīnyuè kěyǐ huǎnjiě gōngzuò yālì.",
        wordChips = listOf("压力。:yālì.", "缓解:huǎnjiě", "可以:kěyǐ", "音乐:yīnyuè", "工作:gōngzuò", "听:Tīng"),
        correctAnswer = "听,音乐,可以,缓解,工作,压力。",
        illustrationRes = 0,
        audioToSpeak = "听音乐可以缓解工作压力。"
    ),

    Exercise(
        id = "u113_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ada konflik mari kita bicara baik-baik.",
        targetHanzi = "有 矛盾 时 我们 好好 谈。",
        targetPinyin = "Yǒu máodùn shí wǒmen hǎohǎo tán.",
        wordChips = listOf("有:Yǒu", "好好:hǎohǎo", "矛盾:máodùn", "我们:wǒmen", "时:shí", "谈。:tán."),
        correctAnswer = "有,矛盾,时,我们,好好,谈。",
        audioToSpeak = "有矛盾时我们好好谈。"
    )
)
