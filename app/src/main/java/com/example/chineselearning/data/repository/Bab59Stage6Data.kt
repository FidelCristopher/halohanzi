package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage6Part1Exercises = listOf(
    Exercise(
        id = "u59_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "菜已经熟了。",
        targetPinyin = "Cài yǐjīng shú le.",
        targetTranslation = "Masakannya sudah matang.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("熟:shú", "了。:le.", "菜:Cài", "已经:yǐjīng"),
        correctAnswer = "菜,已经,熟,了。",
        audioToSpeak = "菜已经熟了。"
    ),
    Exercise(
        id = "u59_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他一点儿也不笨。",
        targetPinyin = "Tā yìdiǎnr yě bú bèn.",
        targetTranslation = "Dia sama sekali tidak lamban.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("笨。:bèn.", "不:bú", "也:yě", "他:Tā", "一点儿:yìdiǎnr"),
        correctAnswer = "他,一点儿,也,不,笨。",
        audioToSpeak = "他一点儿也不笨。"
    ),
    Exercise(
        id = "u59_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "菜已经熟了。",
        targetPinyin = "Cài yǐjīng shú le.",
        targetTranslation = "Masakannya sudah matang.",
        sentenceWithBlank = "____ 已经 熟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("菜:Cài", "了。:le.", "熟:shú", "已经:yǐjīng"),
        correctAnswer = "菜,了。",
        audioToSpeak = "菜已经熟了。"
    ),
    Exercise(
        id = "u59_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他一点儿也不笨。",
        targetPinyin = "Tā yìdiǎnr yě bú bèn.",
        targetTranslation = "Dia sama sekali tidak lamban.",
        sentenceWithBlank = "____ 一点儿 也 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "笨。:bèn.", "不:bú", "也:yě"),
        correctAnswer = "他,笨。",
        audioToSpeak = "他一点儿也不笨。"
    ),
    Exercise(
        id = "u59_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笨",
        targetPinyin = "bèn",
        targetTranslation = "Kurang cerdas / lamban",
        correctAnswer = "Kurang cerdas / lamban",
        audioToSpeak = "笨",
        pictureOptions = listOf(
            PictureOption("u59_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u59_s6_p1_opt1_1", "Kurang cerdas / lamban", "", R.drawable.art_edu_study, true),
            PictureOption("u59_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u59_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        targetTranslation = "Ketat / disiplin",
        correctAnswer = "Ketat / disiplin",
        audioToSpeak = "严格",
        pictureOptions = listOf(
            PictureOption("u59_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s6_p1_opt2_1", "Ketat / disiplin", "", R.drawable.art_work_clipboard, true),
            PictureOption("u59_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u59_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u59_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟",
        targetPinyin = "shú/shóu",
        targetTranslation = "Matang / akrab",
        correctAnswer = "Matang / akrab",
        audioToSpeak = "熟",
        pictureOptions = listOf(
            PictureOption("u59_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s6_p1_q3_pc1_opt4", "Matang / akrab", "", R.drawable.art_rel_couple, true),
            PictureOption("u59_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u59_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s6_p1_m3_1", "笨", "bèn", "Kurang cerdas / lamban"),
            MatchPairItem("u59_s6_p1_m3_2", "严格", "yángé", "Ketat / disiplin"),
            MatchPairItem("u59_s6_p1_m3_3", "熟", "shú/shóu", "Matang / akrab")
        )
    ),

    Exercise(
        id = "u59_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kurang cerdas / lamban",
        sentenceWithBlank = "笨 (________)",
        targetHanzi = "笨",
        targetPinyin = "bèn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "笨"
    ),

    Exercise(
        id = "u59_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ketat / disiplin",
        sentenceWithBlank = "严格 (________)",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        correctAnswer = "yange",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "严格"
    ),

    Exercise(
        id = "u59_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "菜 已经 熟 了。",
        targetPinyin = "Cài yǐjīng shú le.",
        targetTranslation = "Masakannya sudah matang.",
        correctAnswer = "Masakannya sudah matang.",
        audioToSpeak = "菜已经熟了。",
        options = listOf(
            "Masakannya sudah matang.",
            "Guru sangat sabar.",
            "Dia selalu sangat teliti dalam bekerja.",
            "Ayah dengan sabar mengajari saya menulis Hanzi."
        )
    ),

    Exercise(
        id = "u59_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 一点儿 也 不 笨。",
        targetPinyin = "Tā yìdiǎnr yě bú bèn.",
        targetTranslation = "Dia sama sekali tidak lamban.",
        correctAnswer = "Dia sama sekali tidak lamban.",
        illustrationRes = 0,
        audioToSpeak = "他一点儿也不笨。",
        options = listOf(
            "Dia sama sekali tidak lamban.",
            "Masakannya sudah matang.",
            "Guru sangat disiplin terhadap muridnya.",
            "Buahnya sudah matang, sangat manis."
        )
    ),

    Exercise(
        id = "u59_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakannya sudah matang.",
        targetHanzi = "菜 已经 熟 了。",
        targetPinyin = "Cài yǐjīng shú le.",
        wordChips = listOf("熟:shú", "了。:le.", "菜:Cài", "已经:yǐjīng"),
        correctAnswer = "菜,已经,熟,了。",
        illustrationRes = 0,
        audioToSpeak = "菜已经熟了。"
    ),

    Exercise(
        id = "u59_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sama sekali tidak lamban.",
        targetHanzi = "他 一点儿 也 不 笨。",
        targetPinyin = "Tā yìdiǎnr yě bú bèn.",
        wordChips = listOf("笨。:bèn.", "不:bú", "也:yě", "他:Tā", "一点儿:yìdiǎnr"),
        correctAnswer = "他,一点儿,也,不,笨。",
        audioToSpeak = "他一点儿也不笨。"
    )
)

val bab59Stage6Part2Exercises = listOf(
    Exercise(
        id = "u59_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        targetTranslation = "Ketat / disiplin",
        correctAnswer = "Ketat / disiplin",
        audioToSpeak = "严格",
        pictureOptions = listOf(
            PictureOption("u59_s6_p2_opt1_1", "Ketat / disiplin", "", R.drawable.art_work_clipboard, true),
            PictureOption("u59_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u59_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u59_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u59_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟",
        targetPinyin = "shú/shóu",
        targetTranslation = "Matang / akrab",
        correctAnswer = "Matang / akrab",
        audioToSpeak = "熟",
        pictureOptions = listOf(
            PictureOption("u59_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u59_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u59_s6_p2_opt2_1", "Matang / akrab", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u59_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笨",
        targetPinyin = "bèn",
        targetTranslation = "Kurang cerdas / lamban",
        correctAnswer = "Kurang cerdas / lamban",
        audioToSpeak = "笨",
        pictureOptions = listOf(
            PictureOption("u59_s6_p2_q3_pc1_opt4", "Kurang cerdas / lamban", "", R.drawable.art_edu_study, true),
            PictureOption("u59_s6_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u59_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u59_s6_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u59_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s6_p2_m3_1", "笨", "bèn", "Kurang cerdas / lamban"),
            MatchPairItem("u59_s6_p2_m3_2", "严格", "yángé", "Ketat / disiplin"),
            MatchPairItem("u59_s6_p2_m3_3", "熟", "shú/shóu", "Matang / akrab")
        )
    ),

    Exercise(
        id = "u59_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ketat / disiplin",
        sentenceWithBlank = "严格 (________)",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        correctAnswer = "yange",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "严格"
    ),

    Exercise(
        id = "u59_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Matang / akrab",
        sentenceWithBlank = "熟 (________)",
        targetHanzi = "熟",
        targetPinyin = "shú/shóu",
        correctAnswer = "shushou",
        keyboardKeys = listOf("s", "h", "u", "o", "a", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "熟"
    ),

    Exercise(
        id = "u59_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 对 学生 非常 严格。",
        targetPinyin = "Lǎoshī duì xuésheng fēicháng yángé.",
        targetTranslation = "Guru sangat disiplin terhadap muridnya.",
        correctAnswer = "Guru sangat disiplin terhadap muridnya.",
        audioToSpeak = "老师对学生非常严格。",
        options = listOf(
            "Guru sangat disiplin terhadap muridnya.",
            "Dia selalu sangat teliti dalam bekerja.",
            "Ayah dengan sabar mengajari saya menulis Hanzi.",
            "Saya terlalu ceroboh."
        )
    ),

    Exercise(
        id = "u59_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水果 熟 了， 非常 甜。",
        targetPinyin = "Shuǐguǒ shú le, fēicháng tián.",
        targetTranslation = "Buahnya sudah matang, sangat manis.",
        correctAnswer = "Buahnya sudah matang, sangat manis.",
        illustrationRes = 0,
        audioToSpeak = "水果熟了，非常甜。",
        options = listOf(
            "Buahnya sudah matang, sangat manis.",
            "Dia sama sekali tidak lamban.",
            "Guru sangat disiplin terhadap muridnya.",
            "Kereta akan segera berangkat."
        )
    ),

    Exercise(
        id = "u59_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru sangat disiplin terhadap muridnya.",
        targetHanzi = "老师 对 学生 非常 严格。",
        targetPinyin = "Lǎoshī duì xuésheng fēicháng yángé.",
        wordChips = listOf("对:duì", "学生:xuésheng", "非常:fēicháng", "老师:Lǎoshī", "严格。:yángé."),
        correctAnswer = "老师,对,学生,非常,严格。",
        illustrationRes = 0,
        audioToSpeak = "老师对学生非常严格。"
    ),

    Exercise(
        id = "u59_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buahnya sudah matang, sangat manis.",
        targetHanzi = "水果 熟 了， 非常 甜。",
        targetPinyin = "Shuǐguǒ shú le, fēicháng tián.",
        wordChips = listOf("水果:Shuǐguǒ", "非常:fēicháng", "甜。:tián.", "熟:shú", "了，:le,"),
        correctAnswer = "水果,熟,了，,非常,甜。",
        audioToSpeak = "水果熟了，非常甜。"
    )
)
