package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage4Part1Exercises = listOf(
    Exercise(
        id = "u127_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路滑，别摔倒。",
        targetPinyin = "Lù huá, bié shuāi dǎo.",
        targetTranslation = "Jalan licin, jangan sampai jatuh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("倒。:dǎo.", "摔:shuāi", "滑，:huá,", "别:bié", "路:Lù"),
        correctAnswer = "路,滑，,别,摔,倒。",
        audioToSpeak = "路滑，别摔倒。"
    ),
    Exercise(
        id = "u127_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他擅长跳高比赛。",
        targetPinyin = "Tā shàncháng tiàogāo bǐsài.",
        targetTranslation = "Dia mahir dalam lomba lompat tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("擅长:shàncháng", "他:Tā", "比赛。:bǐsài.", "跳高:tiàogāo"),
        correctAnswer = "他,擅长,跳高,比赛。",
        audioToSpeak = "他擅长跳高比赛。"
    ),
    Exercise(
        id = "u127_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路滑，别摔倒。",
        targetPinyin = "Lù huá, bié shuāi dǎo.",
        targetTranslation = "Jalan licin, jangan sampai jatuh.",
        sentenceWithBlank = "____ 滑， 别 摔 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路:Lù", "倒。:dǎo.", "摔:shuāi", "滑，:huá,"),
        correctAnswer = "路,倒。",
        audioToSpeak = "路滑，别摔倒。"
    ),
    Exercise(
        id = "u127_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他擅长跳高比赛。",
        targetPinyin = "Tā shàncháng tiàogāo bǐsài.",
        targetTranslation = "Dia mahir dalam lomba lompat tinggi.",
        sentenceWithBlank = "____ 擅长 跳高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "比赛。:bǐsài.", "擅长:shàncháng", "跳高:tiàogāo"),
        correctAnswer = "他,比赛。",
        audioToSpeak = "他擅长跳高比赛。"
    ),
    Exercise(
        id = "u127_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摔",
        targetPinyin = "shuāi",
        targetTranslation = "jatuh, terjatuh",
        correctAnswer = "jatuh, terjatuh",
        audioToSpeak = "摔",
        pictureOptions = listOf(
            PictureOption("u127_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u127_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s4_p1_opt1_1", "jatuh, terjatuh", "", R.drawable.art_pos_down, true),
            PictureOption("u127_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u127_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        targetTranslation = "lompat tinggi",
        correctAnswer = "lompat tinggi",
        audioToSpeak = "跳高",
        pictureOptions = listOf(
            PictureOption("u127_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u127_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u127_s4_p1_opt2_1", "lompat tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u127_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u127_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳远",
        targetPinyin = "tiàoyuǎn",
        targetTranslation = "lompat jauh",
        correctAnswer = "lompat jauh",
        audioToSpeak = "跳远",
        pictureOptions = listOf(
            PictureOption("u127_s4_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s4_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u127_s4_p1_q3_pc1_opt4", "lompat jauh", "", R.drawable.art_tour_travel, true),
            PictureOption("u127_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u127_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s4_p1_m3_1", "摔", "shuāi", "jatuh, terjatuh"),
            MatchPairItem("u127_s4_p1_m3_2", "跳高", "tiàogāo", "lompat tinggi"),
            MatchPairItem("u127_s4_p1_m3_3", "跳远", "tiàoyuǎn", "lompat jauh")
        )
    ),

    Exercise(
        id = "u127_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh, terjatuh",
        sentenceWithBlank = "摔 (________)",
        targetHanzi = "摔",
        targetPinyin = "shuāi",
        correctAnswer = "shuai",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "摔"
    ),

    Exercise(
        id = "u127_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lompat tinggi",
        sentenceWithBlank = "跳高 (________)",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        correctAnswer = "tiaogao",
        keyboardKeys = listOf("t", "i", "a", "o", "g", "e", "u", "n", "h", "s", "l", "m"),
        audioToSpeak = "跳高"
    ),

    Exercise(
        id = "u127_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路 滑， 别 摔 倒。",
        targetPinyin = "Lù huá, bié shuāi dǎo.",
        targetTranslation = "Jalan licin, jangan sampai jatuh.",
        correctAnswer = "Jalan licin, jangan sampai jatuh.",
        audioToSpeak = "路滑，别摔倒。",
        options = listOf(
            "Jalan licin, jangan sampai jatuh.",
            "Di sini tidak boleh merokok.",
            "Dua anak sedang berebut satu mainan.",
            "Saya menyempatkan waktu untuk menjenguk kakek."
        )
    ),

    Exercise(
        id = "u127_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 擅长 跳高 比赛。",
        targetPinyin = "Tā shàncháng tiàogāo bǐsài.",
        targetTranslation = "Dia mahir dalam lomba lompat tinggi.",
        correctAnswer = "Dia mahir dalam lomba lompat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "他擅长跳高比赛。",
        options = listOf(
            "Dia mahir dalam lomba lompat tinggi.",
            "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
            "Tolong geser kursinya sebentar.",
            "Mereka sedang syuting film."
        )
    ),

    Exercise(
        id = "u127_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan licin, jangan sampai jatuh.",
        targetHanzi = "路 滑， 别 摔 倒。",
        targetPinyin = "Lù huá, bié shuāi dǎo.",
        wordChips = listOf("倒。:dǎo.", "摔:shuāi", "滑，:huá,", "别:bié", "路:Lù"),
        correctAnswer = "路,滑，,别,摔,倒。",
        illustrationRes = 0,
        audioToSpeak = "路滑，别摔倒。"
    ),

    Exercise(
        id = "u127_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mahir dalam lomba lompat tinggi.",
        targetHanzi = "他 擅长 跳高 比赛。",
        targetPinyin = "Tā shàncháng tiàogāo bǐsài.",
        wordChips = listOf("擅长:shàncháng", "他:Tā", "比赛。:bǐsài.", "跳高:tiàogāo"),
        correctAnswer = "他,擅长,跳高,比赛。",
        audioToSpeak = "他擅长跳高比赛。"
    )
)

val bab127Stage4Part2Exercises = listOf(
    Exercise(
        id = "u127_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        targetTranslation = "lompat tinggi",
        correctAnswer = "lompat tinggi",
        audioToSpeak = "跳高",
        pictureOptions = listOf(
            PictureOption("u127_s4_p2_opt1_1", "lompat tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u127_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u127_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u127_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳远",
        targetPinyin = "tiàoyuǎn",
        targetTranslation = "lompat jauh",
        correctAnswer = "lompat jauh",
        audioToSpeak = "跳远",
        pictureOptions = listOf(
            PictureOption("u127_s4_p2_opt2_1", "lompat jauh", "", R.drawable.art_tour_travel, true),
            PictureOption("u127_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u127_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u127_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u127_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摔",
        targetPinyin = "shuāi",
        targetTranslation = "jatuh, terjatuh",
        correctAnswer = "jatuh, terjatuh",
        audioToSpeak = "摔",
        pictureOptions = listOf(
            PictureOption("u127_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u127_s4_p2_q3_pc1_opt2", "jatuh, terjatuh", "", R.drawable.art_pos_down, true),
            PictureOption("u127_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u127_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s4_p2_m3_1", "摔", "shuāi", "jatuh, terjatuh"),
            MatchPairItem("u127_s4_p2_m3_2", "跳高", "tiàogāo", "lompat tinggi"),
            MatchPairItem("u127_s4_p2_m3_3", "跳远", "tiàoyuǎn", "lompat jauh")
        )
    ),

    Exercise(
        id = "u127_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lompat tinggi",
        sentenceWithBlank = "跳高 (________)",
        targetHanzi = "跳高",
        targetPinyin = "tiàogāo",
        correctAnswer = "tiaogao",
        keyboardKeys = listOf("t", "i", "a", "o", "g", "e", "u", "n", "h", "s", "l", "m"),
        audioToSpeak = "跳高"
    ),

    Exercise(
        id = "u127_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lompat jauh",
        sentenceWithBlank = "跳远 (________)",
        targetHanzi = "跳远",
        targetPinyin = "tiàoyuǎn",
        correctAnswer = "tiaoyuan",
        keyboardKeys = listOf("t", "i", "a", "o", "y", "u", "n", "e", "g", "h", "s", "l"),
        audioToSpeak = "跳远"
    ),

    Exercise(
        id = "u127_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 昨天 不小心 摔 坏了 手机。",
        targetPinyin = "Wǒ zuótiān bùxiǎoxīn shuāi huàile shǒujī.",
        targetTranslation = "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
        correctAnswer = "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
        audioToSpeak = "我昨天不小心摔坏了手机。",
        options = listOf(
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
            "Dua anak sedang berebut satu mainan.",
            "Saya menyempatkan waktu untuk menjenguk kakek.",
            "Jalan licin, jangan sampai jatuh."
        )
    ),

    Exercise(
        id = "u127_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟在 跳远 比赛 中 拿了 第一。",
        targetPinyin = "Dìdizài tiàoyuǎn bǐsài zhōng nále dìyī.",
        targetTranslation = "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
        correctAnswer = "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
        illustrationRes = 0,
        audioToSpeak = "弟弟在跳远比赛中拿了第一。",
        options = listOf(
            "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
            "Tolong geser kursinya sebentar.",
            "Mereka sedang syuting film.",
            "Lemari ini terlalu berat, tidak bisa dipindahkan."
        )
    ),

    Exercise(
        id = "u127_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
        targetHanzi = "我 昨天 不小心 摔 坏了 手机。",
        targetPinyin = "Wǒ zuótiān bùxiǎoxīn shuāi huàile shǒujī.",
        wordChips = listOf("摔:shuāi", "手机。:shǒujī.", "坏了:huàile", "不小心:bùxiǎoxīn", "昨天:zuótiān", "我:Wǒ"),
        correctAnswer = "我,昨天,不小心,摔,坏了,手机。",
        illustrationRes = 0,
        audioToSpeak = "我昨天不小心摔坏了手机。"
    ),

    Exercise(
        id = "u127_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
        targetHanzi = "弟弟在 跳远 比赛 中 拿了 第一。",
        targetPinyin = "Dìdizài tiàoyuǎn bǐsài zhōng nále dìyī.",
        wordChips = listOf("中:zhōng", "拿了:nále", "跳远:tiàoyuǎn", "弟弟在:Dìdizài", "比赛:bǐsài", "第一。:dìyī."),
        correctAnswer = "弟弟在,跳远,比赛,中,拿了,第一。",
        audioToSpeak = "弟弟在跳远比赛中拿了第一。"
    )
)
