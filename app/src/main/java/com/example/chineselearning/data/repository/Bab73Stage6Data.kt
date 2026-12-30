package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage6Part1Exercises = listOf(
    Exercise(
        id = "u73_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢喝酸奶。",
        targetPinyin = "Wǒ xǐhuan hē suānnǎi.",
        targetTranslation = "Saya suka minum yogurt.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "酸奶。:suānnǎi.", "我:Wǒ", "喝:hē"),
        correctAnswer = "我,喜欢,喝,酸奶。",
        audioToSpeak = "我喜欢喝酸奶。"
    ),
    Exercise(
        id = "u73_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家在操场跑步。",
        targetPinyin = "Dàjiā zài cāochǎng pǎobù.",
        targetTranslation = "Semua orang berlari di lapangan olahraga.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("操场:cāochǎng", "在:zài", "跑步。:pǎobù.", "大家:Dàjiā"),
        correctAnswer = "大家,在,操场,跑步。",
        audioToSpeak = "大家在操场跑步。"
    ),
    Exercise(
        id = "u73_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢喝酸奶。",
        targetPinyin = "Wǒ xǐhuan hē suānnǎi.",
        targetTranslation = "Saya suka minum yogurt.",
        sentenceWithBlank = "____ 喜欢 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "酸奶。:suānnǎi.", "喜欢:xǐhuan", "喝:hē"),
        correctAnswer = "我,酸奶。",
        audioToSpeak = "我喜欢喝酸奶。"
    ),
    Exercise(
        id = "u73_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家在操场跑步。",
        targetPinyin = "Dàjiā zài cāochǎng pǎobù.",
        targetTranslation = "Semua orang berlari di lapangan olahraga.",
        sentenceWithBlank = "____ 在 操场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "跑步。:pǎobù.", "操场:cāochǎng", "在:zài"),
        correctAnswer = "大家,跑步。",
        audioToSpeak = "大家在操场跑步。"
    ),
    Exercise(
        id = "u73_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼干",
        targetPinyin = "bǐnggān",
        targetTranslation = "Biskuit",
        correctAnswer = "Biskuit",
        audioToSpeak = "饼干",
        pictureOptions = listOf(
            PictureOption("u73_s6_p1_opt1_1", "Biskuit", "", R.drawable.art_weather_hot, true),
            PictureOption("u73_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u73_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u73_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u73_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        targetTranslation = "Yogurt",
        correctAnswer = "Yogurt",
        audioToSpeak = "酸奶",
        pictureOptions = listOf(
            PictureOption("u73_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u73_s6_p1_opt2_1", "Yogurt", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u73_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u73_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操场",
        targetPinyin = "cāochǎng",
        targetTranslation = "Lapangan olahraga",
        correctAnswer = "Lapangan olahraga",
        audioToSpeak = "操场",
        pictureOptions = listOf(
            PictureOption("u73_s6_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u73_s6_p1_q3_pc1_opt4", "Lapangan olahraga", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u73_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s6_p1_m3_1", "饼干", "bǐnggān", "Biskuit"),
            MatchPairItem("u73_s6_p1_m3_2", "酸奶", "suānnǎi", "Yogurt"),
            MatchPairItem("u73_s6_p1_m3_3", "操场", "cāochǎng", "Lapangan olahraga")
        )
    ),

    Exercise(
        id = "u73_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biskuit",
        sentenceWithBlank = "饼干 (________)",
        targetHanzi = "饼干",
        targetPinyin = "bǐnggān",
        correctAnswer = "binggan",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "饼干"
    ),

    Exercise(
        id = "u73_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Yogurt",
        sentenceWithBlank = "酸奶 (________)",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        correctAnswer = "suannai",
        keyboardKeys = listOf("s", "u", "a", "n", "i", "e", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "酸奶"
    ),

    Exercise(
        id = "u73_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 喝 酸奶。",
        targetPinyin = "Wǒ xǐhuan hē suānnǎi.",
        targetTranslation = "Saya suka minum yogurt.",
        correctAnswer = "Saya suka minum yogurt.",
        audioToSpeak = "我喜欢喝酸奶。",
        options = listOf(
            "Saya suka minum yogurt.",
            "Akhirnya kita berhasil.",
            "Suhu udara hari ini lebih rendah dari nol derajat.",
            "Jika tidak menyerah, akhirnya pasti berhasil."
        )
    ),

    Exercise(
        id = "u73_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 在 操场 跑步。",
        targetPinyin = "Dàjiā zài cāochǎng pǎobù.",
        targetTranslation = "Semua orang berlari di lapangan olahraga.",
        correctAnswer = "Semua orang berlari di lapangan olahraga.",
        illustrationRes = 0,
        audioToSpeak = "大家在操场跑步。",
        options = listOf(
            "Semua orang berlari di lapangan olahraga.",
            "Saya suka minum yogurt.",
            "Kalau lapar bisa makan sedikit biskuit dulu.",
            "Setelah kelas usai kami bermain bola di lapangan."
        )
    ),

    Exercise(
        id = "u73_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka minum yogurt.",
        targetHanzi = "我 喜欢 喝 酸奶。",
        targetPinyin = "Wǒ xǐhuan hē suānnǎi.",
        wordChips = listOf("喜欢:xǐhuan", "酸奶。:suānnǎi.", "我:Wǒ", "喝:hē"),
        correctAnswer = "我,喜欢,喝,酸奶。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢喝酸奶。"
    ),

    Exercise(
        id = "u73_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang berlari di lapangan olahraga.",
        targetHanzi = "大家 在 操场 跑步。",
        targetPinyin = "Dàjiā zài cāochǎng pǎobù.",
        wordChips = listOf("操场:cāochǎng", "在:zài", "跑步。:pǎobù.", "大家:Dàjiā"),
        correctAnswer = "大家,在,操场,跑步。",
        audioToSpeak = "大家在操场跑步。"
    )
)

val bab73Stage6Part2Exercises = listOf(
    Exercise(
        id = "u73_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        targetTranslation = "Yogurt",
        correctAnswer = "Yogurt",
        audioToSpeak = "酸奶",
        pictureOptions = listOf(
            PictureOption("u73_s6_p2_opt1_1", "Yogurt", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u73_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u73_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u73_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操场",
        targetPinyin = "cāochǎng",
        targetTranslation = "Lapangan olahraga",
        correctAnswer = "Lapangan olahraga",
        audioToSpeak = "操场",
        pictureOptions = listOf(
            PictureOption("u73_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s6_p2_opt2_1", "Lapangan olahraga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u73_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u73_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼干",
        targetPinyin = "bǐnggān",
        targetTranslation = "Biskuit",
        correctAnswer = "Biskuit",
        audioToSpeak = "饼干",
        pictureOptions = listOf(
            PictureOption("u73_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s6_p2_q3_pc1_opt2", "Biskuit", "", R.drawable.art_weather_hot, true),
            PictureOption("u73_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u73_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u73_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s6_p2_m3_1", "饼干", "bǐnggān", "Biskuit"),
            MatchPairItem("u73_s6_p2_m3_2", "酸奶", "suānnǎi", "Yogurt"),
            MatchPairItem("u73_s6_p2_m3_3", "操场", "cāochǎng", "Lapangan olahraga")
        )
    ),

    Exercise(
        id = "u73_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Yogurt",
        sentenceWithBlank = "酸奶 (________)",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        correctAnswer = "suannai",
        keyboardKeys = listOf("s", "u", "a", "n", "i", "e", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "酸奶"
    ),

    Exercise(
        id = "u73_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lapangan olahraga",
        sentenceWithBlank = "操场 (________)",
        targetHanzi = "操场",
        targetPinyin = "cāochǎng",
        correctAnswer = "caochang",
        keyboardKeys = listOf("c", "a", "o", "h", "n", "g", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "操场"
    ),

    Exercise(
        id = "u73_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饿了 可以 先 吃 点 饼干。",
        targetPinyin = "Èle kěyǐ xiān chī diǎn bǐnggān.",
        targetTranslation = "Kalau lapar bisa makan sedikit biskuit dulu.",
        correctAnswer = "Kalau lapar bisa makan sedikit biskuit dulu.",
        audioToSpeak = "饿了可以先吃点饼干。",
        options = listOf(
            "Kalau lapar bisa makan sedikit biskuit dulu.",
            "Suhu udara hari ini lebih rendah dari nol derajat.",
            "Jika tidak menyerah, akhirnya pasti berhasil.",
            "Tiongkok berada di Asia."
        )
    ),

    Exercise(
        id = "u73_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下课 后 我们 去 操场 打球。",
        targetPinyin = "Xiàkè hòu wǒmen qù cāochǎng dǎqiú.",
        targetTranslation = "Setelah kelas usai kami bermain bola di lapangan.",
        correctAnswer = "Setelah kelas usai kami bermain bola di lapangan.",
        illustrationRes = 0,
        audioToSpeak = "下课后我们去操场打球。",
        options = listOf(
            "Setelah kelas usai kami bermain bola di lapangan.",
            "Semua orang berlari di lapangan olahraga.",
            "Kalau lapar bisa makan sedikit biskuit dulu.",
            "Dia mengangguk sambil tersenyum."
        )
    ),

    Exercise(
        id = "u73_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau lapar bisa makan sedikit biskuit dulu.",
        targetHanzi = "饿了 可以 先 吃 点 饼干。",
        targetPinyin = "Èle kěyǐ xiān chī diǎn bǐnggān.",
        wordChips = listOf("吃:chī", "饼干。:bǐnggān.", "可以:kěyǐ", "先:xiān", "饿了:Èle", "点:diǎn"),
        correctAnswer = "饿了,可以,先,吃,点,饼干。",
        illustrationRes = 0,
        audioToSpeak = "饿了可以先吃点饼干。"
    ),

    Exercise(
        id = "u73_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah kelas usai kami bermain bola di lapangan.",
        targetHanzi = "下课 后 我们 去 操场 打球。",
        targetPinyin = "Xiàkè hòu wǒmen qù cāochǎng dǎqiú.",
        wordChips = listOf("后:hòu", "操场:cāochǎng", "我们:wǒmen", "去:qù", "下课:Xiàkè", "打球。:dǎqiú."),
        correctAnswer = "下课,后,我们,去,操场,打球。",
        audioToSpeak = "下课后我们去操场打球。"
    )
)
