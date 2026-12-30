package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage4Part1Exercises = listOf(
    Exercise(
        id = "u97_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班人数很多。",
        targetPinyin = "Wǒmen bān rénshù hěnduō.",
        targetTranslation = "Jumlah orang di kelas kami banyak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "很多。:hěnduō.", "人数:rénshù", "班:bān"),
        correctAnswer = "我们,班,人数,很多。",
        audioToSpeak = "我们班人数很多。"
    ),
    Exercise(
        id = "u97_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们是好兄弟。",
        targetPinyin = "Tāmen shì hǎo xiōngdì.",
        targetTranslation = "Mereka adalah saudara yang akrab.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "兄弟。:xiōngdì.", "他们:Tāmen", "是:shì"),
        correctAnswer = "他们,是,好,兄弟。",
        audioToSpeak = "他们是好兄弟。"
    ),
    Exercise(
        id = "u97_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班人数很多。",
        targetPinyin = "Wǒmen bān rénshù hěnduō.",
        targetTranslation = "Jumlah orang di kelas kami banyak.",
        sentenceWithBlank = "____ 班 人数 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "很多。:hěnduō.", "人数:rénshù", "班:bān"),
        correctAnswer = "我们,很多。",
        audioToSpeak = "我们班人数很多。"
    ),
    Exercise(
        id = "u97_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们是好兄弟。",
        targetPinyin = "Tāmen shì hǎo xiōngdì.",
        targetTranslation = "Mereka adalah saudara yang akrab.",
        sentenceWithBlank = "____ 是 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "兄弟。:xiōngdì.", "好:hǎo", "是:shì"),
        correctAnswer = "他们,兄弟。",
        audioToSpeak = "他们是好兄弟。"
    ),
    Exercise(
        id = "u97_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人数",
        targetPinyin = "rénshù",
        targetTranslation = "Jumlah orang",
        correctAnswer = "Jumlah orang",
        audioToSpeak = "人数",
        pictureOptions = listOf(
            PictureOption("u97_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u97_s4_p1_opt1_1", "Jumlah orang", "", R.drawable.art_digi_internet, true),
            PictureOption("u97_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u97_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共",
        targetPinyin = "gòng",
        targetTranslation = "Total / bersama",
        correctAnswer = "Total / bersama",
        audioToSpeak = "共",
        pictureOptions = listOf(
            PictureOption("u97_s4_p1_opt2_1", "Total / bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u97_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u97_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u97_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u97_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兄弟",
        targetPinyin = "xiōngdì",
        targetTranslation = "Saudara laki-laki",
        correctAnswer = "Saudara laki-laki",
        audioToSpeak = "兄弟",
        pictureOptions = listOf(
            PictureOption("u97_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u97_s4_p1_q3_pc1_opt2", "Saudara laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u97_s4_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u97_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p1_m3_1", "人数", "rénshù", "Jumlah orang"),
            MatchPairItem("u97_s4_p1_m3_2", "共", "gòng", "Total / bersama"),
            MatchPairItem("u97_s4_p1_m3_3", "兄弟", "xiōngdì", "Saudara laki-laki")
        )
    ),

    Exercise(
        id = "u97_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jumlah orang",
        sentenceWithBlank = "人数 (________)",
        targetHanzi = "人数",
        targetPinyin = "rénshù",
        correctAnswer = "renshu",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "人数"
    ),

    Exercise(
        id = "u97_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Total / bersama",
        sentenceWithBlank = "共 (________)",
        targetHanzi = "共",
        targetPinyin = "gòng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "共"
    ),

    Exercise(
        id = "u97_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 人数 很多。",
        targetPinyin = "Wǒmen bān rénshù hěnduō.",
        targetTranslation = "Jumlah orang di kelas kami banyak.",
        correctAnswer = "Jumlah orang di kelas kami banyak.",
        audioToSpeak = "我们班人数很多。",
        options = listOf(
            "Jumlah orang di kelas kami banyak.",
            "Di sini ada banyak wanita.",
            "Di sini jumlah pria dan wanita sama banyak.",
            "Pekerjaan ini tidak memandang jenis kelamin."
        )
    ),

    Exercise(
        id = "u97_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 是 好 兄弟。",
        targetPinyin = "Tāmen shì hǎo xiōngdì.",
        targetTranslation = "Mereka adalah saudara yang akrab.",
        correctAnswer = "Mereka adalah saudara yang akrab.",
        illustrationRes = 0,
        audioToSpeak = "他们是好兄弟。",
        options = listOf(
            "Mereka adalah saudara yang akrab.",
            "Kami dua bersaudara tinggal bersama.",
            "Aku biasanya sangat sibuk.",
            "Dia selalu datang terlambat."
        )
    ),

    Exercise(
        id = "u97_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah orang di kelas kami banyak.",
        targetHanzi = "我们 班 人数 很多。",
        targetPinyin = "Wǒmen bān rénshù hěnduō.",
        wordChips = listOf("我们:Wǒmen", "很多。:hěnduō.", "人数:rénshù", "班:bān"),
        correctAnswer = "我们,班,人数,很多。",
        illustrationRes = 0,
        audioToSpeak = "我们班人数很多。"
    ),

    Exercise(
        id = "u97_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka adalah saudara yang akrab.",
        targetHanzi = "他们 是 好 兄弟。",
        targetPinyin = "Tāmen shì hǎo xiōngdì.",
        wordChips = listOf("好:hǎo", "兄弟。:xiōngdì.", "他们:Tāmen", "是:shì"),
        correctAnswer = "他们,是,好,兄弟。",
        audioToSpeak = "他们是好兄弟。"
    )
)

val bab97Stage4Part2Exercises = listOf(
    Exercise(
        id = "u97_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共",
        targetPinyin = "gòng",
        targetTranslation = "Total / bersama",
        correctAnswer = "Total / bersama",
        audioToSpeak = "共",
        pictureOptions = listOf(
            PictureOption("u97_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u97_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u97_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u97_s4_p2_opt1_1", "Total / bersama", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u97_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兄弟",
        targetPinyin = "xiōngdì",
        targetTranslation = "Saudara laki-laki",
        correctAnswer = "Saudara laki-laki",
        audioToSpeak = "兄弟",
        pictureOptions = listOf(
            PictureOption("u97_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u97_s4_p2_opt2_1", "Saudara laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u97_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u97_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人数",
        targetPinyin = "rénshù",
        targetTranslation = "Jumlah orang",
        correctAnswer = "Jumlah orang",
        audioToSpeak = "人数",
        pictureOptions = listOf(
            PictureOption("u97_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u97_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s4_p2_q3_pc1_opt3", "Jumlah orang", "", R.drawable.art_digi_internet, true),
            PictureOption("u97_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u97_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p2_m3_1", "人数", "rénshù", "Jumlah orang"),
            MatchPairItem("u97_s4_p2_m3_2", "共", "gòng", "Total / bersama"),
            MatchPairItem("u97_s4_p2_m3_3", "兄弟", "xiōngdì", "Saudara laki-laki")
        )
    ),

    Exercise(
        id = "u97_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Total / bersama",
        sentenceWithBlank = "共 (________)",
        targetHanzi = "共",
        targetPinyin = "gòng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "共"
    ),

    Exercise(
        id = "u97_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saudara laki-laki",
        sentenceWithBlank = "兄弟 (________)",
        targetHanzi = "兄弟",
        targetPinyin = "xiōngdì",
        correctAnswer = "xiongdi",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "d", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "兄弟"
    ),

    Exercise(
        id = "u97_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 共 来 了 二十 个人。",
        targetPinyin = "Jīntiān gòng lái le èrshí gèrén.",
        targetTranslation = "Hari ini total ada dua puluh orang yang datang.",
        correctAnswer = "Hari ini total ada dua puluh orang yang datang.",
        audioToSpeak = "今天共来了二十个人。",
        options = listOf(
            "Hari ini total ada dua puluh orang yang datang.",
            "Di sini jumlah pria dan wanita sama banyak.",
            "Pekerjaan ini tidak memandang jenis kelamin.",
            "Jumlah orang di kelas kami banyak."
        )
    ),

    Exercise(
        id = "u97_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 兄弟 俩 住 在 一起。",
        targetPinyin = "Wǒmen xiōngdì liǎ zhù zài yìqǐ.",
        targetTranslation = "Kami dua bersaudara tinggal bersama.",
        correctAnswer = "Kami dua bersaudara tinggal bersama.",
        illustrationRes = 0,
        audioToSpeak = "我们兄弟俩住在一起。",
        options = listOf(
            "Kami dua bersaudara tinggal bersama.",
            "Aku biasanya sangat sibuk.",
            "Dia selalu datang terlambat.",
            "Akhir tahun perusahaan kami akan sangat sibuk."
        )
    ),

    Exercise(
        id = "u97_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini total ada dua puluh orang yang datang.",
        targetHanzi = "今天 共 来 了 二十 个人。",
        targetPinyin = "Jīntiān gòng lái le èrshí gèrén.",
        wordChips = listOf("来:lái", "个人。:gèrén.", "今天:Jīntiān", "共:gòng", "了:le", "二十:èrshí"),
        correctAnswer = "今天,共,来,了,二十,个人。",
        illustrationRes = 0,
        audioToSpeak = "今天共来了二十个人。"
    ),

    Exercise(
        id = "u97_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami dua bersaudara tinggal bersama.",
        targetHanzi = "我们 兄弟 俩 住 在 一起。",
        targetPinyin = "Wǒmen xiōngdì liǎ zhù zài yìqǐ.",
        wordChips = listOf("住:zhù", "我们:Wǒmen", "俩:liǎ", "一起。:yìqǐ.", "兄弟:xiōngdì", "在:zài"),
        correctAnswer = "我们,兄弟,俩,住,在,一起。",
        audioToSpeak = "我们兄弟俩住在一起。"
    )
)
