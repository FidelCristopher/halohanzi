package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage7Part1Exercises = listOf(
    Exercise(
        id = "u158_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们昨天分手了。",
        targetPinyin = "Tāmen zuótiān fēnshǒu le.",
        targetTranslation = "Mereka putus kemarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("分手:fēnshǒu", "昨天:zuótiān", "了。:le.", "他们:Tāmen"),
        correctAnswer = "他们,昨天,分手,了。",
        audioToSpeak = "他们昨天分手了。"
    ),
    Exercise(
        id = "u158_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们就要别了。",
        targetPinyin = "Wǒmen jiùyào bié le.",
        targetTranslation = "Kita akan segera berpisah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "别:bié", "就要:jiùyào", "我们:Wǒmen"),
        correctAnswer = "我们,就要,别,了。",
        audioToSpeak = "我们就要别了。"
    ),
    Exercise(
        id = "u158_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们昨天分手了。",
        targetPinyin = "Tāmen zuótiān fēnshǒu le.",
        targetTranslation = "Mereka putus kemarin.",
        sentenceWithBlank = "____ 昨天 分手 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "了。:le.", "分手:fēnshǒu", "昨天:zuótiān"),
        correctAnswer = "他们,了。",
        audioToSpeak = "他们昨天分手了。"
    ),
    Exercise(
        id = "u158_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们就要别了。",
        targetPinyin = "Wǒmen jiùyào bié le.",
        targetTranslation = "Kita akan segera berpisah.",
        sentenceWithBlank = "____ 就要 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了。:le.", "别:bié", "就要:jiùyào"),
        correctAnswer = "我们,了。",
        audioToSpeak = "我们就要别了。"
    ),
    Exercise(
        id = "u158_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别",
        targetPinyin = "bié",
        targetTranslation = "Berpisah",
        correctAnswer = "Berpisah",
        audioToSpeak = "别",
        pictureOptions = listOf(
            PictureOption("u158_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s7_p1_opt1_1", "Berpisah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u158_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u158_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        targetTranslation = "Berpisah / putus",
        correctAnswer = "Berpisah / putus",
        audioToSpeak = "分手",
        pictureOptions = listOf(
            PictureOption("u158_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u158_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s7_p1_opt2_1", "Berpisah / putus", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u158_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s7_p1_m3_1", "别", "bié", "Berpisah"),
            MatchPairItem("u158_s7_p1_m3_2", "分手", "fēnshǒu", "Berpisah / putus")
        )
    ),

    Exercise(
        id = "u158_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpisah",
        sentenceWithBlank = "别 (________)",
        targetHanzi = "别",
        targetPinyin = "bié",
        correctAnswer = "bie",
        keyboardKeys = listOf("b", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "别"
    ),

    Exercise(
        id = "u158_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpisah / putus",
        sentenceWithBlank = "分手 (________)",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        correctAnswer = "fenshou",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "o", "u", "a", "i", "g", "t", "l"),
        audioToSpeak = "分手"
    ),

    Exercise(
        id = "u158_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 昨天 分手 了。",
        targetPinyin = "Tāmen zuótiān fēnshǒu le.",
        targetTranslation = "Mereka putus kemarin.",
        correctAnswer = "Mereka putus kemarin.",
        audioToSpeak = "他们昨天分手了。",
        options = listOf(
            "Mereka putus kemarin.",
            "Kamu punya waktu yang cukup untuk istirahat.",
            "Saya suka berbagi kebahagiaan.",
            "Ini adalah rahasia saya."
        )
    ),

    Exercise(
        id = "u158_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 就要 别 了。",
        targetPinyin = "Wǒmen jiùyào bié le.",
        targetTranslation = "Kita akan segera berpisah.",
        correctAnswer = "Kita akan segera berpisah.",
        illustrationRes = 0,
        audioToSpeak = "我们就要别了。",
        options = listOf(
            "Kita akan segera berpisah.",
            "Saya sudah memasang aplikasi di ponsel.",
            "Mereka putus kemarin.",
            "Setelah putus mereka masih berteman baik."
        )
    ),

    Exercise(
        id = "u158_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka putus kemarin.",
        targetHanzi = "他们 昨天 分手 了。",
        targetPinyin = "Tāmen zuótiān fēnshǒu le.",
        wordChips = listOf("分手:fēnshǒu", "昨天:zuótiān", "了。:le.", "他们:Tāmen"),
        correctAnswer = "他们,昨天,分手,了。",
        illustrationRes = 0,
        audioToSpeak = "他们昨天分手了。"
    ),

    Exercise(
        id = "u158_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita akan segera berpisah.",
        targetHanzi = "我们 就要 别 了。",
        targetPinyin = "Wǒmen jiùyào bié le.",
        wordChips = listOf("了。:le.", "别:bié", "就要:jiùyào", "我们:Wǒmen"),
        correctAnswer = "我们,就要,别,了。",
        audioToSpeak = "我们就要别了。"
    )
)

val bab158Stage7Part2Exercises = listOf(
    Exercise(
        id = "u158_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        targetTranslation = "Berpisah / putus",
        correctAnswer = "Berpisah / putus",
        audioToSpeak = "分手",
        pictureOptions = listOf(
            PictureOption("u158_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s7_p2_opt1_1", "Berpisah / putus", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u158_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别",
        targetPinyin = "bié",
        targetTranslation = "Berpisah",
        correctAnswer = "Berpisah",
        audioToSpeak = "别",
        pictureOptions = listOf(
            PictureOption("u158_s7_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s7_p2_q2_pc1_opt1", "Berpisah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u158_s7_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u158_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s7_p2_m2_1", "别", "bié", "Berpisah"),
            MatchPairItem("u158_s7_p2_m2_2", "分手", "fēnshǒu", "Berpisah / putus")
        )
    ),

    Exercise(
        id = "u158_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpisah / putus",
        sentenceWithBlank = "分手 (________)",
        targetHanzi = "分手",
        targetPinyin = "fēnshǒu",
        correctAnswer = "fenshou",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "o", "u", "a", "i", "g", "t", "l"),
        audioToSpeak = "分手"
    ),

    Exercise(
        id = "u158_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 分手 后 还是 好 朋友。",
        targetPinyin = "Tāmen fēnshǒu hòu háishì hǎo péngyou.",
        targetTranslation = "Setelah putus mereka masih berteman baik.",
        correctAnswer = "Setelah putus mereka masih berteman baik.",
        audioToSpeak = "他们分手后还是好朋友。",
        options = listOf(
            "Setelah putus mereka masih berteman baik.",
            "Saya suka berbagi kebahagiaan.",
            "Ini adalah rahasia saya.",
            "Ayah hari ini memakai dasi baru."
        )
    ),

    Exercise(
        id = "u158_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老 朋友 一 别 就是 三年。",
        targetPinyin = "Lǎo péngyou yì bié jiùshì sānnián.",
        targetTranslation = "Teman lama sekali berpisah langsung tiga tahun.",
        correctAnswer = "Teman lama sekali berpisah langsung tiga tahun.",
        illustrationRes = 0,
        audioToSpeak = "老朋友一别就是三年。",
        options = listOf(
            "Teman lama sekali berpisah langsung tiga tahun.",
            "Mereka putus kemarin.",
            "Kita akan segera berpisah.",
            "Setelah putus mereka masih berteman baik."
        )
    ),

    Exercise(
        id = "u158_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah putus mereka masih berteman baik.",
        targetHanzi = "他们 分手 后 还是 好 朋友。",
        targetPinyin = "Tāmen fēnshǒu hòu háishì hǎo péngyou.",
        wordChips = listOf("朋友。:péngyou.", "还是:háishì", "他们:Tāmen", "后:hòu", "分手:fēnshǒu", "好:hǎo"),
        correctAnswer = "他们,分手,后,还是,好,朋友。",
        illustrationRes = 0,
        audioToSpeak = "他们分手后还是好朋友。"
    ),

    Exercise(
        id = "u158_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman lama sekali berpisah langsung tiga tahun.",
        targetHanzi = "老 朋友 一 别 就是 三年。",
        targetPinyin = "Lǎo péngyou yì bié jiùshì sānnián.",
        wordChips = listOf("别:bié", "朋友:péngyou", "老:Lǎo", "就是:jiùshì", "一:yì", "三年。:sānnián."),
        correctAnswer = "老,朋友,一,别,就是,三年。",
        audioToSpeak = "老朋友一别就是三年。"
    )
)
