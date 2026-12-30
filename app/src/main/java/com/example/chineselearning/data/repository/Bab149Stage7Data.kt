package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage7Part1Exercises = listOf(
    Exercise(
        id = "u149_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你这样说太过分。",
        targetPinyin = "Nǐ zhèyàng shuō tài guòfèn.",
        targetTranslation = "Kamu bicara begitu terlalu berlebihan.",
        dialogueSpeakerText = "今天天气真糟糕。",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zhēn zāogāo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "太:tài", "这样:zhèyàng", "说:shuō", "过分。:guòfèn."),
        correctAnswer = "你,这样,说,太,过分。",
        audioToSpeak = "你这样说太过分。"
    ),
    Exercise(
        id = "u149_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气真糟糕。",
        targetPinyin = "Jīntiān tiānqì zhēn zāogāo.",
        targetTranslation = "Cuaca hari ini sungguh buruk.",
        dialogueSpeakerText = "你这样说太过分。",
        dialogueSpeakerPinyin = "Nǐ zhèyàng shuō tài guòfèn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("糟糕。:zāogāo.", "今天:Jīntiān", "天气:tiānqì", "真:zhēn"),
        correctAnswer = "今天,天气,真,糟糕。",
        audioToSpeak = "今天天气真糟糕。"
    ),
    Exercise(
        id = "u149_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你这样说太过分。",
        targetPinyin = "Nǐ zhèyàng shuō tài guòfèn.",
        targetTranslation = "Kamu bicara begitu terlalu berlebihan.",
        sentenceWithBlank = "____ 这样 说 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "过分。:guòfèn.", "太:tài", "这样:zhèyàng"),
        correctAnswer = "你,过分。",
        audioToSpeak = "你这样说太过分。"
    ),
    Exercise(
        id = "u149_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气真糟糕。",
        targetPinyin = "Jīntiān tiānqì zhēn zāogāo.",
        targetTranslation = "Cuaca hari ini sungguh buruk.",
        sentenceWithBlank = "____ 天气 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "糟糕。:zāogāo.", "天气:tiānqì", "真:zhēn"),
        correctAnswer = "今天,糟糕。",
        audioToSpeak = "今天天气真糟糕。"
    ),
    Exercise(
        id = "u149_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过分",
        targetPinyin = "guòfèn",
        targetTranslation = "Berlebihan",
        correctAnswer = "Berlebihan",
        audioToSpeak = "过分",
        pictureOptions = listOf(
            PictureOption("u149_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u149_s7_p1_opt1_1", "Berlebihan", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u149_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u149_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        targetTranslation = "Buruk / kacau",
        correctAnswer = "Buruk / kacau",
        audioToSpeak = "糟糕",
        pictureOptions = listOf(
            PictureOption("u149_s7_p1_opt2_1", "Buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u149_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u149_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u149_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s7_p1_m3_1", "过分", "guòfèn", "Berlebihan"),
            MatchPairItem("u149_s7_p1_m3_2", "糟糕", "zāogāo", "Buruk / kacau")
        )
    ),

    Exercise(
        id = "u149_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berlebihan",
        sentenceWithBlank = "过分 (________)",
        targetHanzi = "过分",
        targetPinyin = "guòfèn",
        correctAnswer = "guofen",
        keyboardKeys = listOf("g", "u", "o", "f", "e", "n", "a", "i", "h", "s", "t", "l"),
        audioToSpeak = "过分"
    ),

    Exercise(
        id = "u149_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buruk / kacau",
        sentenceWithBlank = "糟糕 (________)",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        correctAnswer = "zaogao",
        keyboardKeys = listOf("z", "a", "o", "g", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "糟糕"
    ),

    Exercise(
        id = "u149_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 这样 说 太 过分。",
        targetPinyin = "Nǐ zhèyàng shuō tài guòfèn.",
        targetTranslation = "Kamu bicara begitu terlalu berlebihan.",
        correctAnswer = "Kamu bicara begitu terlalu berlebihan.",
        audioToSpeak = "你这样说太过分。",
        options = listOf(
            "Kamu bicara begitu terlalu berlebihan.",
            "Kemajuannya sangat mencolok.",
            "Distribusi penduduk tidak merata.",
            "Saya kembali ke kantor semula."
        )
    ),

    Exercise(
        id = "u149_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 天气 真 糟糕。",
        targetPinyin = "Jīntiān tiānqì zhēn zāogāo.",
        targetTranslation = "Cuaca hari ini sungguh buruk.",
        correctAnswer = "Cuaca hari ini sungguh buruk.",
        illustrationRes = 0,
        audioToSpeak = "今天天气真糟糕。",
        options = listOf(
            "Cuaca hari ini sungguh buruk.",
            "Kami berfoto untuk dijadikan kenangan.",
            "Kamu bicara begitu terlalu berlebihan.",
            "Gawat, saya lupa membawa kunci!"
        )
    ),

    Exercise(
        id = "u149_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu bicara begitu terlalu berlebihan.",
        targetHanzi = "你 这样 说 太 过分。",
        targetPinyin = "Nǐ zhèyàng shuō tài guòfèn.",
        wordChips = listOf("你:Nǐ", "太:tài", "这样:zhèyàng", "说:shuō", "过分。:guòfèn."),
        correctAnswer = "你,这样,说,太,过分。",
        illustrationRes = 0,
        audioToSpeak = "你这样说太过分。"
    ),

    Exercise(
        id = "u149_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca hari ini sungguh buruk.",
        targetHanzi = "今天 天气 真 糟糕。",
        targetPinyin = "Jīntiān tiānqì zhēn zāogāo.",
        wordChips = listOf("糟糕。:zāogāo.", "今天:Jīntiān", "天气:tiānqì", "真:zhēn"),
        correctAnswer = "今天,天气,真,糟糕。",
        audioToSpeak = "今天天气真糟糕。"
    )
)

val bab149Stage7Part2Exercises = listOf(
    Exercise(
        id = "u149_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        targetTranslation = "Buruk / kacau",
        correctAnswer = "Buruk / kacau",
        audioToSpeak = "糟糕",
        pictureOptions = listOf(
            PictureOption("u149_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u149_s7_p2_opt1_1", "Buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u149_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u149_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过分",
        targetPinyin = "guòfèn",
        targetTranslation = "Berlebihan",
        correctAnswer = "Berlebihan",
        audioToSpeak = "过分",
        pictureOptions = listOf(
            PictureOption("u149_s7_p2_q2_pc1_opt3", "Berlebihan", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u149_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s7_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u149_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s7_p2_m2_1", "过分", "guòfèn", "Berlebihan"),
            MatchPairItem("u149_s7_p2_m2_2", "糟糕", "zāogāo", "Buruk / kacau")
        )
    ),

    Exercise(
        id = "u149_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buruk / kacau",
        sentenceWithBlank = "糟糕 (________)",
        targetHanzi = "糟糕",
        targetPinyin = "zāogāo",
        correctAnswer = "zaogao",
        keyboardKeys = listOf("z", "a", "o", "g", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "糟糕"
    ),

    Exercise(
        id = "u149_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "糟糕， 我 忘记 带 钥匙 了！",
        targetPinyin = "Zāogāo, wǒ wàngjì dài yàoshi le!",
        targetTranslation = "Gawat, saya lupa membawa kunci!",
        correctAnswer = "Gawat, saya lupa membawa kunci!",
        audioToSpeak = "糟糕，我忘记带钥匙了！",
        options = listOf(
            "Gawat, saya lupa membawa kunci!",
            "Distribusi penduduk tidak merata.",
            "Saya kembali ke kantor semula.",
            "Mereka sudah terpisah bertahun-tahun."
        )
    ),

    Exercise(
        id = "u149_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他对 孩子 的 要求 太 过分。",
        targetPinyin = "Tāduì háizi de yāoqiú tài guòfèn.",
        targetTranslation = "Tuntutannya pada anak terlalu berlebihan.",
        correctAnswer = "Tuntutannya pada anak terlalu berlebihan.",
        illustrationRes = 0,
        audioToSpeak = "他对孩子的要求太过分。",
        options = listOf(
            "Tuntutannya pada anak terlalu berlebihan.",
            "Kamu bicara begitu terlalu berlebihan.",
            "Cuaca hari ini sungguh buruk.",
            "Gawat, saya lupa membawa kunci!"
        )
    ),

    Exercise(
        id = "u149_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gawat, saya lupa membawa kunci!",
        targetHanzi = "糟糕， 我 忘记 带 钥匙 了！",
        targetPinyin = "Zāogāo, wǒ wàngjì dài yàoshi le!",
        wordChips = listOf("糟糕，:Zāogāo,", "钥匙:yàoshi", "我:wǒ", "了！:le!", "带:dài", "忘记:wàngjì"),
        correctAnswer = "糟糕，,我,忘记,带,钥匙,了！",
        illustrationRes = 0,
        audioToSpeak = "糟糕，我忘记带钥匙了！"
    ),

    Exercise(
        id = "u149_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tuntutannya pada anak terlalu berlebihan.",
        targetHanzi = "他对 孩子 的 要求 太 过分。",
        targetPinyin = "Tāduì háizi de yāoqiú tài guòfèn.",
        wordChips = listOf("的:de", "要求:yāoqiú", "他对:Tāduì", "孩子:háizi", "太:tài", "过分。:guòfèn."),
        correctAnswer = "他对,孩子,的,要求,太,过分。",
        audioToSpeak = "他对孩子的要求太过分。"
    )
)
