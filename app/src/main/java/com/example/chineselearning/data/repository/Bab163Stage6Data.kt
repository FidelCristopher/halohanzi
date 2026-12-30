package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage6Part1Exercises = listOf(
    Exercise(
        id = "u163_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你自己挑一件。",
        targetPinyin = "Nǐ zìjǐ tiāo yí jiàn.",
        targetTranslation = "Kamu pilih sendiri satu potong.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("件。:jiàn.", "一:yí", "自己:zìjǐ", "你:Nǐ", "挑:tiāo"),
        correctAnswer = "你,自己,挑,一,件。",
        audioToSpeak = "你自己挑一件。"
    ),
    Exercise(
        id = "u163_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请随手关门。",
        targetPinyin = "Qǐng suíshǒu guān mén.",
        targetTranslation = "Tolong langsung tutup pintunya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("关:guān", "请:Qǐng", "随手:suíshǒu", "门。:mén."),
        correctAnswer = "请,随手,关,门。",
        audioToSpeak = "请随手关门。"
    ),
    Exercise(
        id = "u163_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你自己挑一件。",
        targetPinyin = "Nǐ zìjǐ tiāo yí jiàn.",
        targetTranslation = "Kamu pilih sendiri satu potong.",
        sentenceWithBlank = "____ 自己 挑 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "件。:jiàn.", "一:yí", "自己:zìjǐ"),
        correctAnswer = "你,件。",
        audioToSpeak = "你自己挑一件。"
    ),
    Exercise(
        id = "u163_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请随手关门。",
        targetPinyin = "Qǐng suíshǒu guān mén.",
        targetTranslation = "Tolong langsung tutup pintunya.",
        sentenceWithBlank = "____ 随手 关 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "门。:mén.", "关:guān", "随手:suíshǒu"),
        correctAnswer = "请,门。",
        audioToSpeak = "请随手关门。"
    ),
    Exercise(
        id = "u163_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑",
        targetPinyin = "tiāo",
        targetTranslation = "Memilih",
        correctAnswer = "Memilih",
        audioToSpeak = "挑",
        pictureOptions = listOf(
            PictureOption("u163_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u163_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u163_s6_p1_opt1_1", "Memilih", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u163_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        targetTranslation = "Sambil lalu / langsung",
        correctAnswer = "Sambil lalu / langsung",
        audioToSpeak = "随手",
        pictureOptions = listOf(
            PictureOption("u163_s6_p1_opt2_1", "Sambil lalu / langsung", "", R.drawable.art_edu_school, true),
            PictureOption("u163_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u163_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u163_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u163_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在场",
        targetPinyin = "zàichǎng",
        targetTranslation = "Hadir di tempat",
        correctAnswer = "Hadir di tempat",
        audioToSpeak = "在场",
        pictureOptions = listOf(
            PictureOption("u163_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u163_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s6_p1_q3_pc1_opt3", "Hadir di tempat", "", R.drawable.art_sport_soccer, true),
            PictureOption("u163_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u163_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s6_p1_m3_1", "挑", "tiāo", "Memilih"),
            MatchPairItem("u163_s6_p1_m3_2", "随手", "suíshǒu", "Sambil lalu / langsung"),
            MatchPairItem("u163_s6_p1_m3_3", "在场", "zàichǎng", "Hadir di tempat")
        )
    ),

    Exercise(
        id = "u163_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memilih",
        sentenceWithBlank = "挑 (________)",
        targetHanzi = "挑",
        targetPinyin = "tiāo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "挑"
    ),

    Exercise(
        id = "u163_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sambil lalu / langsung",
        sentenceWithBlank = "随手 (________)",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        correctAnswer = "suishou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "随手"
    ),

    Exercise(
        id = "u163_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 自己 挑 一 件。",
        targetPinyin = "Nǐ zìjǐ tiāo yí jiàn.",
        targetTranslation = "Kamu pilih sendiri satu potong.",
        correctAnswer = "Kamu pilih sendiri satu potong.",
        audioToSpeak = "你自己挑一件。",
        options = listOf(
            "Kamu pilih sendiri satu potong.",
            "Rencana ini memiliki risiko.",
            "Saya pernah pergi ke kota itu.",
            "Pekerjaan baru membawa banyak tantangan bagi saya."
        )
    ),

    Exercise(
        id = "u163_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 随手 关 门。",
        targetPinyin = "Qǐng suíshǒu guān mén.",
        targetTranslation = "Tolong langsung tutup pintunya.",
        correctAnswer = "Tolong langsung tutup pintunya.",
        illustrationRes = 0,
        audioToSpeak = "请随手关门。",
        options = listOf(
            "Tolong langsung tutup pintunya.",
            "Kamu pilih sendiri satu potong.",
            "Hari ini semua guru hadir di tempat.",
            "Ibu membantu saya memilih sepasang sepatu."
        )
    ),

    Exercise(
        id = "u163_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu pilih sendiri satu potong.",
        targetHanzi = "你 自己 挑 一 件。",
        targetPinyin = "Nǐ zìjǐ tiāo yí jiàn.",
        wordChips = listOf("件。:jiàn.", "一:yí", "自己:zìjǐ", "你:Nǐ", "挑:tiāo"),
        correctAnswer = "你,自己,挑,一,件。",
        illustrationRes = 0,
        audioToSpeak = "你自己挑一件。"
    ),

    Exercise(
        id = "u163_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong langsung tutup pintunya.",
        targetHanzi = "请 随手 关 门。",
        targetPinyin = "Qǐng suíshǒu guān mén.",
        wordChips = listOf("关:guān", "请:Qǐng", "随手:suíshǒu", "门。:mén."),
        correctAnswer = "请,随手,关,门。",
        audioToSpeak = "请随手关门。"
    )
)

val bab163Stage6Part2Exercises = listOf(
    Exercise(
        id = "u163_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        targetTranslation = "Sambil lalu / langsung",
        correctAnswer = "Sambil lalu / langsung",
        audioToSpeak = "随手",
        pictureOptions = listOf(
            PictureOption("u163_s6_p2_opt1_1", "Sambil lalu / langsung", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u163_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u163_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u163_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u163_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在场",
        targetPinyin = "zàichǎng",
        targetTranslation = "Hadir di tempat",
        correctAnswer = "Hadir di tempat",
        audioToSpeak = "在场",
        pictureOptions = listOf(
            PictureOption("u163_s6_p2_opt2_1", "Hadir di tempat", "", R.drawable.art_sport_soccer, true),
            PictureOption("u163_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u163_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u163_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑",
        targetPinyin = "tiāo",
        targetTranslation = "Memilih",
        correctAnswer = "Memilih",
        audioToSpeak = "挑",
        pictureOptions = listOf(
            PictureOption("u163_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u163_s6_p2_q3_pc1_opt4", "Memilih", "", R.drawable.art_food_noodles, true),
            PictureOption("u163_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u163_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s6_p2_m3_1", "挑", "tiāo", "Memilih"),
            MatchPairItem("u163_s6_p2_m3_2", "随手", "suíshǒu", "Sambil lalu / langsung"),
            MatchPairItem("u163_s6_p2_m3_3", "在场", "zàichǎng", "Hadir di tempat")
        )
    ),

    Exercise(
        id = "u163_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sambil lalu / langsung",
        sentenceWithBlank = "随手 (________)",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        correctAnswer = "suishou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "随手"
    ),

    Exercise(
        id = "u163_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hadir di tempat",
        sentenceWithBlank = "在场 (________)",
        targetHanzi = "在场",
        targetPinyin = "zàichǎng",
        correctAnswer = "zaichang",
        keyboardKeys = listOf("z", "a", "i", "c", "h", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "在场"
    ),

    Exercise(
        id = "u163_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 所有 老师 都 在场。",
        targetPinyin = "Jīntiān suǒyǒu lǎoshī dōu zàichǎng.",
        targetTranslation = "Hari ini semua guru hadir di tempat.",
        correctAnswer = "Hari ini semua guru hadir di tempat.",
        audioToSpeak = "今天所有老师都在场。",
        options = listOf(
            "Hari ini semua guru hadir di tempat.",
            "Saya pernah pergi ke kota itu.",
            "Pekerjaan baru membawa banyak tantangan bagi saya.",
            "Ayahnya adalah seorang pengusaha."
        )
    ),

    Exercise(
        id = "u163_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 帮 我挑了 一 双 鞋。",
        targetPinyin = "Māma bāng wǒtiāole yì shuāng xié.",
        targetTranslation = "Ibu membantu saya memilih sepasang sepatu.",
        correctAnswer = "Ibu membantu saya memilih sepasang sepatu.",
        illustrationRes = 0,
        audioToSpeak = "妈妈帮我挑了一双鞋。",
        options = listOf(
            "Ibu membantu saya memilih sepasang sepatu.",
            "Tolong langsung tutup pintunya.",
            "Hari ini semua guru hadir di tempat.",
            "Pengantin pria hari ini sangat tampan."
        )
    ),

    Exercise(
        id = "u163_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini semua guru hadir di tempat.",
        targetHanzi = "今天 所有 老师 都 在场。",
        targetPinyin = "Jīntiān suǒyǒu lǎoshī dōu zàichǎng.",
        wordChips = listOf("老师:lǎoshī", "都:dōu", "所有:suǒyǒu", "今天:Jīntiān", "在场。:zàichǎng."),
        correctAnswer = "今天,所有,老师,都,在场。",
        illustrationRes = 0,
        audioToSpeak = "今天所有老师都在场。"
    ),

    Exercise(
        id = "u163_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membantu saya memilih sepasang sepatu.",
        targetHanzi = "妈妈 帮 我挑了 一 双 鞋。",
        targetPinyin = "Māma bāng wǒtiāole yì shuāng xié.",
        wordChips = listOf("鞋。:xié.", "一:yì", "妈妈:Māma", "双:shuāng", "帮:bāng", "我挑了:wǒtiāole"),
        correctAnswer = "妈妈,帮,我挑了,一,双,鞋。",
        audioToSpeak = "妈妈帮我挑了一双鞋。"
    )
)
