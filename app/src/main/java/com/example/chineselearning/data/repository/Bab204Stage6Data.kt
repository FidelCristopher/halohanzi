package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage6Part1Exercises = listOf(
    Exercise(
        id = "u204_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "创业初期的过程充满了艰辛",
        targetPinyin = "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn",
        targetTranslation = "Proses awal merintis usaha penuh dengan jerih payah.",
        dialogueSpeakerText = "登山队在半山腰遭遇了突如其来的大雨",
        dialogueSpeakerPinyin = "Dēngshānduì zài bànshānyāo zāoyù le tūrúqílái de dàyǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("艰辛:jiānxīn", "初期:chūqī", "的:de", "了:le", "创业:Chuangyè", "充满:chōngmǎn", "过程:guòchéng"),
        correctAnswer = "创业,初期,的,过程,充满,了,艰辛",
        audioToSpeak = "创业初期的过程充满了艰辛"
    ),
    Exercise(
        id = "u204_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "登山队在半山腰遭遇了突如其来的大雨",
        targetPinyin = "Dēngshānduì zài bànshānyāo zāoyù le tūrúqílái de dàyǔ",
        targetTranslation = "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
        dialogueSpeakerText = "创业初期的过程充满了艰辛",
        dialogueSpeakerPinyin = "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("登山队:Dēngshānduì", "大雨:dàyǔ", "的:de", "半山腰:bànshānyāo", "在:zài", "了:le", "遭遇:zāoyù", "突如其来:tūrúqílái"),
        correctAnswer = "登山队,在,半山腰,遭遇,了,突如其来,的,大雨",
        audioToSpeak = "登山队在半山腰遭遇了突如其来的大雨"
    ),
    Exercise(
        id = "u204_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "创业初期的过程充满了艰辛",
        targetPinyin = "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn",
        targetTranslation = "Proses awal merintis usaha penuh dengan jerih payah.",
        sentenceWithBlank = "____ 初期 的 过程 充满 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("创业:Chuangyè", "艰辛:jiānxīn", "初期:chūqī", "的:de"),
        correctAnswer = "创业,艰辛",
        audioToSpeak = "创业初期的过程充满了艰辛"
    ),
    Exercise(
        id = "u204_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "登山队在半山腰遭遇了突如其来的大雨",
        targetPinyin = "Dēngshānduì zài bànshānyāo zāoyù le tūrúqílái de dàyǔ",
        targetTranslation = "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
        sentenceWithBlank = "____ 在 半山腰 遭遇 了 突如其来 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("登山队:Dēngshānduì", "大雨:dàyǔ", "的:de", "半山腰:bànshānyāo"),
        correctAnswer = "登山队,大雨",
        audioToSpeak = "登山队在半山腰遭遇了突如其来的大雨"
    ),
    Exercise(
        id = "u204_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰辛",
        targetPinyin = "jiānxīn",
        targetTranslation = "jerih payah",
        correctAnswer = "jerih payah",
        audioToSpeak = "艰辛",
        pictureOptions = listOf(
            PictureOption("u204_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u204_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u204_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u204_s6_p1_opt1_1", "jerih payah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u204_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭遇",
        targetPinyin = "zāoyù",
        targetTranslation = "mengalami (hal buruk)",
        correctAnswer = "mengalami (hal buruk)",
        audioToSpeak = "遭遇",
        pictureOptions = listOf(
            PictureOption("u204_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s6_p1_opt2_1", "mengalami (hal buruk)", "", R.drawable.art_nature_flower, true),
            PictureOption("u204_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u204_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眉毛",
        targetPinyin = "méimao",
        targetTranslation = "alis mata",
        correctAnswer = "alis mata",
        audioToSpeak = "眉毛",
        pictureOptions = listOf(
            PictureOption("u204_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s6_p1_q3_pc1_opt2", "alis mata", "", R.drawable.art_body_face, true),
            PictureOption("u204_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u204_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s6_p1_m3_1", "艰辛", "jiānxīn", "jerih payah"),
            MatchPairItem("u204_s6_p1_m3_2", "遭遇", "zāoyù", "mengalami (hal buruk)"),
            MatchPairItem("u204_s6_p1_m3_3", "眉毛", "méimao", "alis mata")
        )
    ),

    Exercise(
        id = "u204_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jerih payah",
        sentenceWithBlank = "艰辛 (________)",
        targetHanzi = "艰辛",
        targetPinyin = "jiānxīn",
        correctAnswer = "jianxin",
        keyboardKeys = listOf("j", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "艰辛"
    ),

    Exercise(
        id = "u204_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami (hal buruk)",
        sentenceWithBlank = "遭遇 (________)",
        targetHanzi = "遭遇",
        targetPinyin = "zāoyù",
        correctAnswer = "zaoyu",
        keyboardKeys = listOf("z", "a", "o", "y", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "遭遇"
    ),

    Exercise(
        id = "u204_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "创业 初期 的 过程 充满 了 艰辛",
        targetPinyin = "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn",
        targetTranslation = "Proses awal merintis usaha penuh dengan jerih payah.",
        correctAnswer = "Proses awal merintis usaha penuh dengan jerih payah.",
        audioToSpeak = "创业初期的过程充满了艰辛",
        options = listOf(
            "Proses awal merintis usaha penuh dengan jerih payah.",
            "Alur cerita film misteri ini sangat menegangkan.",
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri."
        )
    ),

    Exercise(
        id = "u204_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "登山队 在 半山腰 遭遇 了 突如其来 的 大雨",
        targetPinyin = "Dēngshānduì zài bànshānyāo zāoyù le tūrúqílái de dàyǔ",
        targetTranslation = "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
        correctAnswer = "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
        illustrationRes = 0,
        audioToSpeak = "登山队在半山腰遭遇了突如其来的大雨",
        options = listOf(
            "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
            "Proses awal merintis usaha penuh dengan jerih payah.",
            "Alis bayi itu melengkung sangat menggemaskan.",
            "Setelah melewati jerih payah mereka akhirnya meraih sukses."
        )
    ),

    Exercise(
        id = "u204_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proses awal merintis usaha penuh dengan jerih payah.",
        targetHanzi = "创业 初期 的 过程 充满 了 艰辛",
        targetPinyin = "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn",
        wordChips = listOf("艰辛:jiānxīn", "初期:chūqī", "的:de", "了:le", "创业:Chuangyè", "充满:chōngmǎn", "过程:guòchéng"),
        correctAnswer = "创业,初期,的,过程,充满,了,艰辛",
        illustrationRes = 0,
        audioToSpeak = "创业初期的过程充满了艰辛"
    ),

    Exercise(
        id = "u204_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
        targetHanzi = "登山队 在 半山腰 遭遇 了 突如其来 的 大雨",
        targetPinyin = "Dēngshānduì zài bànshānyāo zāoyù le tūrúqílái de dàyǔ",
        wordChips = listOf("登山队:Dēngshānduì", "大雨:dàyǔ", "的:de", "半山腰:bànshānyāo", "在:zài", "了:le", "遭遇:zāoyù", "突如其来:tūrúqílái"),
        correctAnswer = "登山队,在,半山腰,遭遇,了,突如其来,的,大雨",
        audioToSpeak = "登山队在半山腰遭遇了突如其来的大雨"
    )
)

val bab204Stage6Part2Exercises = listOf(
    Exercise(
        id = "u204_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭遇",
        targetPinyin = "zāoyù",
        targetTranslation = "mengalami (hal buruk)",
        correctAnswer = "mengalami (hal buruk)",
        audioToSpeak = "遭遇",
        pictureOptions = listOf(
            PictureOption("u204_s6_p2_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u204_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u204_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u204_s6_p2_opt1_1", "mengalami (hal buruk)", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u204_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眉毛",
        targetPinyin = "méimao",
        targetTranslation = "alis mata",
        correctAnswer = "alis mata",
        audioToSpeak = "眉毛",
        pictureOptions = listOf(
            PictureOption("u204_s6_p2_opt2_1", "alis mata", "", R.drawable.art_body_face, true),
            PictureOption("u204_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u204_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u204_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰辛",
        targetPinyin = "jiānxīn",
        targetTranslation = "jerih payah",
        correctAnswer = "jerih payah",
        audioToSpeak = "艰辛",
        pictureOptions = listOf(
            PictureOption("u204_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u204_s6_p2_q3_pc1_opt4", "jerih payah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u204_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u204_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u204_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s6_p2_m3_1", "艰辛", "jiānxīn", "jerih payah"),
            MatchPairItem("u204_s6_p2_m3_2", "遭遇", "zāoyù", "mengalami (hal buruk)"),
            MatchPairItem("u204_s6_p2_m3_3", "眉毛", "méimao", "alis mata")
        )
    ),

    Exercise(
        id = "u204_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami (hal buruk)",
        sentenceWithBlank = "遭遇 (________)",
        targetHanzi = "遭遇",
        targetPinyin = "zāoyù",
        correctAnswer = "zaoyu",
        keyboardKeys = listOf("z", "a", "o", "y", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "遭遇"
    ),

    Exercise(
        id = "u204_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alis mata",
        sentenceWithBlank = "眉毛 (________)",
        targetHanzi = "眉毛",
        targetPinyin = "méimao",
        correctAnswer = "meimao",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "眉毛"
    ),

    Exercise(
        id = "u204_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宝宝 的 眉毛 弯弯 的 非常 可爱",
        targetPinyin = "Bǎobao de méimao wānwān de fēicháng kě’ài",
        targetTranslation = "Alis bayi itu melengkung sangat menggemaskan.",
        correctAnswer = "Alis bayi itu melengkung sangat menggemaskan.",
        audioToSpeak = "宝宝的眉毛弯弯的非常可爱",
        options = listOf(
            "Alis bayi itu melengkung sangat menggemaskan.",
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
            "Model sepatu olahraga ini sangat baru dan segar."
        )
    ),

    Exercise(
        id = "u204_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "历经 艰辛 后 他们 终于 取得 了 成功",
        targetPinyin = "Lìjīng jiānxīn hòu tāmen zhōngyú qǔdé le chénggōng",
        targetTranslation = "Setelah melewati jerih payah mereka akhirnya meraih sukses.",
        correctAnswer = "Setelah melewati jerih payah mereka akhirnya meraih sukses.",
        illustrationRes = 0,
        audioToSpeak = "历经艰辛后他们终于取得了成功",
        options = listOf(
            "Setelah melewati jerih payah mereka akhirnya meraih sukses.",
            "Tim pendaki mengalami hujan deras mendadak di lereng gunung.",
            "Alis bayi itu melengkung sangat menggemaskan.",
            "Saat makan ikan hati-hati jangan sampai tersedak duri ikan."
        )
    ),

    Exercise(
        id = "u204_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Alis bayi itu melengkung sangat menggemaskan.",
        targetHanzi = "宝宝 的 眉毛 弯弯 的 非常 可爱",
        targetPinyin = "Bǎobao de méimao wānwān de fēicháng kě’ài",
        wordChips = listOf("弯弯:wānwān", "非常:fēicháng", "可爱:kě’ài", "的:de", "宝宝:Bǎobao", "眉毛:méimao", "的:de"),
        correctAnswer = "宝宝,的,眉毛,弯弯,的,非常,可爱",
        illustrationRes = 0,
        audioToSpeak = "宝宝的眉毛弯弯的非常可爱"
    ),

    Exercise(
        id = "u204_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah melewati jerih payah mereka akhirnya meraih sukses.",
        targetHanzi = "历经 艰辛 后 他们 终于 取得 了 成功",
        targetPinyin = "Lìjīng jiānxīn hòu tāmen zhōngyú qǔdé le chénggōng",
        wordChips = listOf("他们:tāmen", "终于:zhōngyú", "了:le", "后:hòu", "艰辛:jiānxīn", "取得:qǔdé", "历经:Lìjīng", "成功:chénggōng"),
        correctAnswer = "历经,艰辛,后,他们,终于,取得,了,成功",
        audioToSpeak = "历经艰辛后他们终于取得了成功"
    )
)
