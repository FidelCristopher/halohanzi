package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage1Part1Exercises = listOf(
    Exercise(
        id = "u60_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们谈一谈。",
        targetPinyin = "Wǒmen tán yì tán.",
        targetTranslation = "Mari kita berbincang sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("谈。:tán.", "谈:tán", "一:yì", "我们:Wǒmen"),
        correctAnswer = "我们,谈,一,谈。",
        audioToSpeak = "我们谈一谈。"
    ),
    Exercise(
        id = "u60_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一起讨论吧。",
        targetPinyin = "Dàjiā yìqǐ tǎolùn ba.",
        targetTranslation = "Mari semuanya berdiskusi bersama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("讨论:tǎolùn", "一起:yìqǐ", "吧。:ba.", "大家:Dàjiā"),
        correctAnswer = "大家,一起,讨论,吧。",
        audioToSpeak = "大家一起讨论吧。"
    ),
    Exercise(
        id = "u60_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们谈一谈。",
        targetPinyin = "Wǒmen tán yì tán.",
        targetTranslation = "Mari kita berbincang sebentar.",
        sentenceWithBlank = "____ 谈 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "谈。:tán.", "谈:tán", "一:yì"),
        correctAnswer = "我们,谈。",
        audioToSpeak = "我们谈一谈。"
    ),
    Exercise(
        id = "u60_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一起讨论吧。",
        targetPinyin = "Dàjiā yìqǐ tǎolùn ba.",
        targetTranslation = "Mari semuanya berdiskusi bersama.",
        sentenceWithBlank = "____ 一起 讨论 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "吧。:ba.", "讨论:tǎolùn", "一起:yìqǐ"),
        correctAnswer = "大家,吧。",
        audioToSpeak = "大家一起讨论吧。"
    ),
    Exercise(
        id = "u60_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈",
        targetPinyin = "tán",
        targetTranslation = "Berbincang",
        correctAnswer = "Berbincang",
        audioToSpeak = "谈",
        pictureOptions = listOf(
            PictureOption("u60_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s1_p1_opt1_1", "Berbincang", "", R.drawable.art_med_healthy, true),
            PictureOption("u60_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u60_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        targetTranslation = "Berdiskusi",
        correctAnswer = "Berdiskusi",
        audioToSpeak = "讨论",
        pictureOptions = listOf(
            PictureOption("u60_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s1_p1_opt2_1", "Berdiskusi", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u60_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意见",
        targetPinyin = "yìjiàn",
        targetTranslation = "Pendapat / masukan",
        correctAnswer = "Pendapat / masukan",
        audioToSpeak = "意见",
        pictureOptions = listOf(
            PictureOption("u60_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u60_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s1_p1_q3_pc1_opt1", "Pendapat / masukan", "", R.drawable.art_pos_in, true),
            PictureOption("u60_s1_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u60_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p1_m3_1", "谈", "tán", "Berbincang"),
            MatchPairItem("u60_s1_p1_m3_2", "讨论", "tǎolùn", "Berdiskusi"),
            MatchPairItem("u60_s1_p1_m3_3", "意见", "yìjiàn", "Pendapat / masukan")
        )
    ),

    Exercise(
        id = "u60_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbincang",
        sentenceWithBlank = "谈 (________)",
        targetHanzi = "谈",
        targetPinyin = "tán",
        correctAnswer = "tan",
        keyboardKeys = listOf("t", "a", "n", "e", "i", "o", "u", "g", "h", "s", "l", "m"),
        audioToSpeak = "谈"
    ),

    Exercise(
        id = "u60_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdiskusi",
        sentenceWithBlank = "讨论 (________)",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        correctAnswer = "taolun",
        keyboardKeys = listOf("t", "a", "o", "l", "u", "n", "e", "i", "g", "h", "s", "m"),
        audioToSpeak = "讨论"
    ),

    Exercise(
        id = "u60_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 谈 一 谈。",
        targetPinyin = "Wǒmen tán yì tán.",
        targetTranslation = "Mari kita berbincang sebentar.",
        correctAnswer = "Mari kita berbincang sebentar.",
        audioToSpeak = "我们谈一谈。",
        options = listOf(
            "Mari kita berbincang sebentar.",
            "Ini adalah poin utamanya.",
            "Saya bantu kamu menjinjing tas.",
            "Guru barusan menyebutkan namamu."
        )
    ),

    Exercise(
        id = "u60_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 讨论 吧。",
        targetPinyin = "Dàjiā yìqǐ tǎolùn ba.",
        targetTranslation = "Mari semuanya berdiskusi bersama.",
        correctAnswer = "Mari semuanya berdiskusi bersama.",
        illustrationRes = 0,
        audioToSpeak = "大家一起讨论吧。",
        options = listOf(
            "Mari semuanya berdiskusi bersama.",
            "Guru barusan menyebutkan namamu.",
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Tolong jelaskan sebentar."
        )
    ),

    Exercise(
        id = "u60_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita berbincang sebentar.",
        targetHanzi = "我们 谈 一 谈。",
        targetPinyin = "Wǒmen tán yì tán.",
        wordChips = listOf("谈。:tán.", "谈:tán", "一:yì", "我们:Wǒmen"),
        correctAnswer = "我们,谈,一,谈。",
        illustrationRes = 0,
        audioToSpeak = "我们谈一谈。"
    ),

    Exercise(
        id = "u60_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari semuanya berdiskusi bersama.",
        targetHanzi = "大家 一起 讨论 吧。",
        targetPinyin = "Dàjiā yìqǐ tǎolùn ba.",
        wordChips = listOf("讨论:tǎolùn", "一起:yìqǐ", "吧。:ba.", "大家:Dàjiā"),
        correctAnswer = "大家,一起,讨论,吧。",
        audioToSpeak = "大家一起讨论吧。"
    )
)

val bab60Stage1Part2Exercises = listOf(
    Exercise(
        id = "u60_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        targetTranslation = "Berdiskusi",
        correctAnswer = "Berdiskusi",
        audioToSpeak = "讨论",
        pictureOptions = listOf(
            PictureOption("u60_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u60_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s1_p2_opt1_1", "Berdiskusi", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u60_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意见",
        targetPinyin = "yìjiàn",
        targetTranslation = "Pendapat / masukan",
        correctAnswer = "Pendapat / masukan",
        audioToSpeak = "意见",
        pictureOptions = listOf(
            PictureOption("u60_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s1_p2_opt2_1", "Pendapat / masukan", "", R.drawable.art_pos_in, true),
            PictureOption("u60_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u60_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u60_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈",
        targetPinyin = "tán",
        targetTranslation = "Berbincang",
        correctAnswer = "Berbincang",
        audioToSpeak = "谈",
        pictureOptions = listOf(
            PictureOption("u60_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s1_p2_q3_pc1_opt1", "Berbincang", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u60_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s1_p2_m3_1", "谈", "tán", "Berbincang"),
            MatchPairItem("u60_s1_p2_m3_2", "讨论", "tǎolùn", "Berdiskusi"),
            MatchPairItem("u60_s1_p2_m3_3", "意见", "yìjiàn", "Pendapat / masukan")
        )
    ),

    Exercise(
        id = "u60_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdiskusi",
        sentenceWithBlank = "讨论 (________)",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        correctAnswer = "taolun",
        keyboardKeys = listOf("t", "a", "o", "l", "u", "n", "e", "i", "g", "h", "s", "m"),
        audioToSpeak = "讨论"
    ),

    Exercise(
        id = "u60_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pendapat / masukan",
        sentenceWithBlank = "意见 (________)",
        targetHanzi = "意见",
        targetPinyin = "yìjiàn",
        correctAnswer = "yijian",
        keyboardKeys = listOf("y", "i", "j", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "意见"
    ),

    Exercise(
        id = "u60_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 对 这事 有 意见 吗？",
        targetPinyin = "Nǐ duì zhèshì yǒu yìjiàn ma?",
        targetTranslation = "Apakah kamu punya pendapat tentang hal ini?",
        correctAnswer = "Apakah kamu punya pendapat tentang hal ini?",
        audioToSpeak = "你对这事有意见吗？",
        options = listOf(
            "Apakah kamu punya pendapat tentang hal ini?",
            "Saya bantu kamu menjinjing tas.",
            "Guru barusan menyebutkan namamu.",
            "Saat mengulang pelajaran harus melihat poin utama."
        )
    ),

    Exercise(
        id = "u60_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "同学们 在 教室 里 讨论 问题。",
        targetPinyin = "Tóngxuémen zài jiàoshì lǐ tǎolùn wèntí.",
        targetTranslation = "Para siswa sedang mendiskusikan masalah di kelas.",
        correctAnswer = "Para siswa sedang mendiskusikan masalah di kelas.",
        illustrationRes = 0,
        audioToSpeak = "同学们在教室里讨论问题。",
        options = listOf(
            "Para siswa sedang mendiskusikan masalah di kelas.",
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Tolong jelaskan sebentar.",
            "Saya menyatakan terima kasih."
        )
    ),

    Exercise(
        id = "u60_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu punya pendapat tentang hal ini?",
        targetHanzi = "你 对 这事 有 意见 吗？",
        targetPinyin = "Nǐ duì zhèshì yǒu yìjiàn ma?",
        wordChips = listOf("有:yǒu", "这事:zhèshì", "你:Nǐ", "吗？:ma?", "对:duì", "意见:yìjiàn"),
        correctAnswer = "你,对,这事,有,意见,吗？",
        illustrationRes = 0,
        audioToSpeak = "你对这事有意见吗？"
    ),

    Exercise(
        id = "u60_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para siswa sedang mendiskusikan masalah di kelas.",
        targetHanzi = "同学们 在 教室 里 讨论 问题。",
        targetPinyin = "Tóngxuémen zài jiàoshì lǐ tǎolùn wèntí.",
        wordChips = listOf("里:lǐ", "在:zài", "讨论:tǎolùn", "同学们:Tóngxuémen", "问题。:wèntí.", "教室:jiàoshì"),
        correctAnswer = "同学们,在,教室,里,讨论,问题。",
        audioToSpeak = "同学们在教室里讨论问题。"
    )
)
