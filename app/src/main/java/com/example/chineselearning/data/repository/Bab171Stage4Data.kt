package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage4Part1Exercises = listOf(
    Exercise(
        id = "u171_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我用智能手机。",
        targetPinyin = "Wǒ yòng zhìnéng shǒujī.",
        targetTranslation = "Saya memakai ponsel pintar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("用:yòng", "智能:zhìnéng", "我:Wǒ", "手机。:shǒujī."),
        correctAnswer = "我,用,智能,手机。",
        audioToSpeak = "我用智能手机。"
    ),
    Exercise(
        id = "u171_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是高科技产品。",
        targetPinyin = "Zhè shì gāokējì chǎnpǐn.",
        targetTranslation = "Ini adalah produk teknologi tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("产品。:chǎnpǐn.", "这:Zhè", "高科技:gāokējì", "是:shì"),
        correctAnswer = "这,是,高科技,产品。",
        audioToSpeak = "这是高科技产品。"
    ),
    Exercise(
        id = "u171_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我用智能手机。",
        targetPinyin = "Wǒ yòng zhìnéng shǒujī.",
        targetTranslation = "Saya memakai ponsel pintar.",
        sentenceWithBlank = "____ 用 智能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "手机。:shǒujī.", "用:yòng", "智能:zhìnéng"),
        correctAnswer = "我,手机。",
        audioToSpeak = "我用智能手机。"
    ),
    Exercise(
        id = "u171_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是高科技产品。",
        targetPinyin = "Zhè shì gāokējì chǎnpǐn.",
        targetTranslation = "Ini adalah produk teknologi tinggi.",
        sentenceWithBlank = "____ 是 高科技 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "产品。:chǎnpǐn.", "高科技:gāokējì", "是:shì"),
        correctAnswer = "这,产品。",
        audioToSpeak = "这是高科技产品。"
    ),
    Exercise(
        id = "u171_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高科技",
        targetPinyin = "gāokējì",
        targetTranslation = "Teknologi tinggi",
        correctAnswer = "Teknologi tinggi",
        audioToSpeak = "高科技",
        pictureOptions = listOf(
            PictureOption("u171_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s4_p1_opt1_1", "Teknologi tinggi", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u171_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        targetTranslation = "Cerdas / pintar",
        correctAnswer = "Cerdas / pintar",
        audioToSpeak = "智能",
        pictureOptions = listOf(
            PictureOption("u171_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s4_p1_opt2_1", "Cerdas / pintar", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u171_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s4_p1_m3_1", "高科技", "gāokējì", "Teknologi tinggi"),
            MatchPairItem("u171_s4_p1_m3_2", "智能", "zhìnéng", "Cerdas / pintar")
        )
    ),

    Exercise(
        id = "u171_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teknologi tinggi",
        sentenceWithBlank = "高科技 (________)",
        targetHanzi = "高科技",
        targetPinyin = "gāokējì",
        correctAnswer = "gaokeji",
        keyboardKeys = listOf("g", "a", "o", "k", "e", "j", "i", "u", "n", "h", "s", "t"),
        audioToSpeak = "高科技"
    ),

    Exercise(
        id = "u171_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cerdas / pintar",
        sentenceWithBlank = "智能 (________)",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        correctAnswer = "zhineng",
        keyboardKeys = listOf("z", "h", "i", "n", "e", "g", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "智能"
    ),

    Exercise(
        id = "u171_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 用 智能 手机。",
        targetPinyin = "Wǒ yòng zhìnéng shǒujī.",
        targetTranslation = "Saya memakai ponsel pintar.",
        correctAnswer = "Saya memakai ponsel pintar.",
        audioToSpeak = "我用智能手机。",
        options = listOf(
            "Saya memakai ponsel pintar.",
            "Saya sudah mengunduh musik.",
            "Data-data ini sangat penting bagi kita.",
            "Kamu bisa mengunduh berkas dari internet."
        )
    ),

    Exercise(
        id = "u171_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 高科技 产品。",
        targetPinyin = "Zhè shì gāokējì chǎnpǐn.",
        targetTranslation = "Ini adalah produk teknologi tinggi.",
        correctAnswer = "Ini adalah produk teknologi tinggi.",
        illustrationRes = 0,
        audioToSpeak = "这是高科技产品。",
        options = listOf(
            "Ini adalah produk teknologi tinggi.",
            "Teknologi tinggi membuat hidup kita lebih praktis.",
            "Ini adalah buatan tangan.",
            "Saya ingin belajar keahlian baru."
        )
    ),

    Exercise(
        id = "u171_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memakai ponsel pintar.",
        targetHanzi = "我 用 智能 手机。",
        targetPinyin = "Wǒ yòng zhìnéng shǒujī.",
        wordChips = listOf("用:yòng", "智能:zhìnéng", "我:Wǒ", "手机。:shǒujī."),
        correctAnswer = "我,用,智能,手机。",
        illustrationRes = 0,
        audioToSpeak = "我用智能手机。"
    ),

    Exercise(
        id = "u171_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah produk teknologi tinggi.",
        targetHanzi = "这 是 高科技 产品。",
        targetPinyin = "Zhè shì gāokējì chǎnpǐn.",
        wordChips = listOf("产品。:chǎnpǐn.", "这:Zhè", "高科技:gāokējì", "是:shì"),
        correctAnswer = "这,是,高科技,产品。",
        audioToSpeak = "这是高科技产品。"
    )
)

val bab171Stage4Part2Exercises = listOf(
    Exercise(
        id = "u171_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        targetTranslation = "Cerdas / pintar",
        correctAnswer = "Cerdas / pintar",
        audioToSpeak = "智能",
        pictureOptions = listOf(
            PictureOption("u171_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s4_p2_opt1_1", "Cerdas / pintar", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u171_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高科技",
        targetPinyin = "gāokējì",
        targetTranslation = "Teknologi tinggi",
        correctAnswer = "Teknologi tinggi",
        audioToSpeak = "高科技",
        pictureOptions = listOf(
            PictureOption("u171_s4_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s4_p2_q2_pc1_opt1", "Teknologi tinggi", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s4_p2_q2_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s4_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u171_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s4_p2_m2_1", "高科技", "gāokējì", "Teknologi tinggi"),
            MatchPairItem("u171_s4_p2_m2_2", "智能", "zhìnéng", "Cerdas / pintar")
        )
    ),

    Exercise(
        id = "u171_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cerdas / pintar",
        sentenceWithBlank = "智能 (________)",
        targetHanzi = "智能",
        targetPinyin = "zhìnéng",
        correctAnswer = "zhineng",
        keyboardKeys = listOf("z", "h", "i", "n", "e", "g", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "智能"
    ),

    Exercise(
        id = "u171_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 很多 东西 都 非常 智能。",
        targetPinyin = "Xiànzài hěnduō dōngxi dōu fēicháng zhìnéng.",
        targetTranslation = "Sekarang banyak benda yang sangat cerdas.",
        correctAnswer = "Sekarang banyak benda yang sangat cerdas.",
        audioToSpeak = "现在很多东西都非常智能。",
        options = listOf(
            "Sekarang banyak benda yang sangat cerdas.",
            "Data-data ini sangat penting bagi kita.",
            "Kamu bisa mengunduh berkas dari internet.",
            "Saya memakai ponsel pintar."
        )
    ),

    Exercise(
        id = "u171_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高科技 让 我们 的 生活 更方便。",
        targetPinyin = "Gāokējì ràng wǒmen de shēnghuó gèngfāngbiàn.",
        targetTranslation = "Teknologi tinggi membuat hidup kita lebih praktis.",
        correctAnswer = "Teknologi tinggi membuat hidup kita lebih praktis.",
        illustrationRes = 0,
        audioToSpeak = "高科技让我们的生活更方便。",
        options = listOf(
            "Teknologi tinggi membuat hidup kita lebih praktis.",
            "Ini adalah buatan tangan.",
            "Saya ingin belajar keahlian baru.",
            "Pengerjaan gelas ini sangat bagus."
        )
    ),

    Exercise(
        id = "u171_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang banyak benda yang sangat cerdas.",
        targetHanzi = "现在 很多 东西 都 非常 智能。",
        targetPinyin = "Xiànzài hěnduō dōngxi dōu fēicháng zhìnéng.",
        wordChips = listOf("东西:dōngxi", "现在:Xiànzài", "很多:hěnduō", "都:dōu", "非常:fēicháng", "智能。:zhìnéng."),
        correctAnswer = "现在,很多,东西,都,非常,智能。",
        illustrationRes = 0,
        audioToSpeak = "现在很多东西都非常智能。"
    ),

    Exercise(
        id = "u171_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi tinggi membuat hidup kita lebih praktis.",
        targetHanzi = "高科技 让 我们 的 生活 更方便。",
        targetPinyin = "Gāokējì ràng wǒmen de shēnghuó gèngfāngbiàn.",
        wordChips = listOf("高科技:Gāokējì", "让:ràng", "的:de", "我们:wǒmen", "更方便。:gèngfāngbiàn.", "生活:shēnghuó"),
        correctAnswer = "高科技,让,我们,的,生活,更方便。",
        audioToSpeak = "高科技让我们的生活更方便。"
    )
)
