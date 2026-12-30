package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage2Part1Exercises = listOf(
    Exercise(
        id = "u105_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "作业我全部做完了。",
        targetPinyin = "Zuòyè wǒ quánbù zuò wánle.",
        targetTranslation = "PR sudah kukerjakan semuanya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "做:zuò", "全部:quánbù", "完了。:wánle.", "作业:Zuòyè"),
        correctAnswer = "作业,我,全部,做,完了。",
        audioToSpeak = "作业我全部做完了。"
    ),
    Exercise(
        id = "u105_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们全都来了。",
        targetPinyin = "Tāmen quándōu lái le.",
        targetTranslation = "Mereka semuanya sudah datang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他们:Tāmen", "全都:quándōu", "来:lái", "了。:le."),
        correctAnswer = "他们,全都,来,了。",
        audioToSpeak = "他们全都来了。"
    ),
    Exercise(
        id = "u105_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "作业我全部做完了。",
        targetPinyin = "Zuòyè wǒ quánbù zuò wánle.",
        targetTranslation = "PR sudah kukerjakan semuanya.",
        sentenceWithBlank = "____ 我 全部 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("作业:Zuòyè", "完了。:wánle.", "我:wǒ", "做:zuò"),
        correctAnswer = "作业,完了。",
        audioToSpeak = "作业我全部做完了。"
    ),
    Exercise(
        id = "u105_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们全都来了。",
        targetPinyin = "Tāmen quándōu lái le.",
        targetTranslation = "Mereka semuanya sudah datang.",
        sentenceWithBlank = "____ 全都 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "了。:le.", "全都:quándōu", "来:lái"),
        correctAnswer = "他们,了。",
        audioToSpeak = "他们全都来了。"
    ),
    Exercise(
        id = "u105_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全部",
        targetPinyin = "quánbù",
        targetTranslation = "Seluruh / semua",
        correctAnswer = "Seluruh / semua",
        audioToSpeak = "全部",
        pictureOptions = listOf(
            PictureOption("u105_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u105_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s2_p1_opt1_1", "Seluruh / semua", "", R.drawable.art_tour_travel, true),
            PictureOption("u105_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u105_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        targetTranslation = "Semuanya",
        correctAnswer = "Semuanya",
        audioToSpeak = "全都",
        pictureOptions = listOf(
            PictureOption("u105_s2_p1_opt2_1", "Semuanya", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u105_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u105_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u105_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u105_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整",
        targetPinyin = "zhěng",
        targetTranslation = "Utuh / genap / seluruh",
        correctAnswer = "Utuh / genap / seluruh",
        audioToSpeak = "整",
        pictureOptions = listOf(
            PictureOption("u105_s2_p1_q3_pc1_opt3", "Utuh / genap / seluruh", "", R.drawable.art_med_healthy, true),
            PictureOption("u105_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u105_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p1_m3_1", "全部", "quánbù", "Seluruh / semua"),
            MatchPairItem("u105_s2_p1_m3_2", "全都", "quándōu", "Semuanya"),
            MatchPairItem("u105_s2_p1_m3_3", "整", "zhěng", "Utuh / genap / seluruh")
        )
    ),

    Exercise(
        id = "u105_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seluruh / semua",
        sentenceWithBlank = "全部 (________)",
        targetHanzi = "全部",
        targetPinyin = "quánbù",
        correctAnswer = "quanbu",
        keyboardKeys = listOf("q", "u", "a", "n", "b", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "全部"
    ),

    Exercise(
        id = "u105_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semuanya",
        sentenceWithBlank = "全都 (________)",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        correctAnswer = "quandou",
        keyboardKeys = listOf("q", "u", "a", "n", "d", "o", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "全都"
    ),

    Exercise(
        id = "u105_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作业 我 全部 做 完了。",
        targetPinyin = "Zuòyè wǒ quánbù zuò wánle.",
        targetTranslation = "PR sudah kukerjakan semuanya.",
        correctAnswer = "PR sudah kukerjakan semuanya.",
        audioToSpeak = "作业我全部做完了。",
        options = listOf(
            "PR sudah kukerjakan semuanya.",
            "Aku menunggu satu jam penuh.",
            "Buku-buku di atas meja semuanya milikku.",
            "Kamu tidak perlu sesungkan ini."
        )
    ),

    Exercise(
        id = "u105_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 全都 来 了。",
        targetPinyin = "Tāmen quándōu lái le.",
        targetTranslation = "Mereka semuanya sudah datang.",
        correctAnswer = "Mereka semuanya sudah datang.",
        illustrationRes = 0,
        audioToSpeak = "他们全都来了。",
        options = listOf(
            "Mereka semuanya sudah datang.",
            "Aku terpaksa harus pergi duluan.",
            "Aku tidak tahu apakah dia akan datang atau tidak.",
            "Sudah terlalu larut, kami terpaksa pulang."
        )
    ),

    Exercise(
        id = "u105_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "PR sudah kukerjakan semuanya.",
        targetHanzi = "作业 我 全部 做 完了。",
        targetPinyin = "Zuòyè wǒ quánbù zuò wánle.",
        wordChips = listOf("我:wǒ", "做:zuò", "全部:quánbù", "完了。:wánle.", "作业:Zuòyè"),
        correctAnswer = "作业,我,全部,做,完了。",
        illustrationRes = 0,
        audioToSpeak = "作业我全部做完了。"
    ),

    Exercise(
        id = "u105_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka semuanya sudah datang.",
        targetHanzi = "他们 全都 来 了。",
        targetPinyin = "Tāmen quándōu lái le.",
        wordChips = listOf("他们:Tāmen", "全都:quándōu", "来:lái", "了。:le."),
        correctAnswer = "他们,全都,来,了。",
        audioToSpeak = "他们全都来了。"
    )
)

val bab105Stage2Part2Exercises = listOf(
    Exercise(
        id = "u105_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        targetTranslation = "Semuanya",
        correctAnswer = "Semuanya",
        audioToSpeak = "全都",
        pictureOptions = listOf(
            PictureOption("u105_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u105_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u105_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u105_s2_p2_opt1_1", "Semuanya", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u105_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整",
        targetPinyin = "zhěng",
        targetTranslation = "Utuh / genap / seluruh",
        correctAnswer = "Utuh / genap / seluruh",
        audioToSpeak = "整",
        pictureOptions = listOf(
            PictureOption("u105_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u105_s2_p2_opt2_1", "Utuh / genap / seluruh", "", R.drawable.art_med_healthy, true),
            PictureOption("u105_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u105_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全部",
        targetPinyin = "quánbù",
        targetTranslation = "Seluruh / semua",
        correctAnswer = "Seluruh / semua",
        audioToSpeak = "全部",
        pictureOptions = listOf(
            PictureOption("u105_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u105_s2_p2_q3_pc1_opt3", "Seluruh / semua", "", R.drawable.art_tour_travel, true),
            PictureOption("u105_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u105_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p2_m3_1", "全部", "quánbù", "Seluruh / semua"),
            MatchPairItem("u105_s2_p2_m3_2", "全都", "quándōu", "Semuanya"),
            MatchPairItem("u105_s2_p2_m3_3", "整", "zhěng", "Utuh / genap / seluruh")
        )
    ),

    Exercise(
        id = "u105_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semuanya",
        sentenceWithBlank = "全都 (________)",
        targetHanzi = "全都",
        targetPinyin = "quándōu",
        correctAnswer = "quandou",
        keyboardKeys = listOf("q", "u", "a", "n", "d", "o", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "全都"
    ),

    Exercise(
        id = "u105_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Utuh / genap / seluruh",
        sentenceWithBlank = "整 (________)",
        targetHanzi = "整",
        targetPinyin = "zhěng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "整"
    ),

    Exercise(
        id = "u105_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 等 了 整 一 小时。",
        targetPinyin = "Wǒ děng le zhěng yì xiǎoshí.",
        targetTranslation = "Aku menunggu satu jam penuh.",
        correctAnswer = "Aku menunggu satu jam penuh.",
        audioToSpeak = "我等了整一小时。",
        options = listOf(
            "Aku menunggu satu jam penuh.",
            "Buku-buku di atas meja semuanya milikku.",
            "Kamu tidak perlu sesungkan ini.",
            "Aku terpaksa harus pergi duluan."
        )
    ),

    Exercise(
        id = "u105_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子 上的 书 全都 是 我的。",
        targetPinyin = "Zhuōzi shàngde shū quándōu shì wǒde.",
        targetTranslation = "Buku-buku di atas meja semuanya milikku.",
        correctAnswer = "Buku-buku di atas meja semuanya milikku.",
        illustrationRes = 0,
        audioToSpeak = "桌子上的书全都是我的。",
        options = listOf(
            "Buku-buku di atas meja semuanya milikku.",
            "Aku tidak tahu apakah dia akan datang atau tidak.",
            "Sudah terlalu larut, kami terpaksa pulang.",
            "Dia bahkan lupa makan."
        )
    ),

    Exercise(
        id = "u105_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku menunggu satu jam penuh.",
        targetHanzi = "我 等 了 整 一 小时。",
        targetPinyin = "Wǒ děng le zhěng yì xiǎoshí.",
        wordChips = listOf("整:zhěng", "我:Wǒ", "等:děng", "了:le", "一:yì", "小时。:xiǎoshí."),
        correctAnswer = "我,等,了,整,一,小时。",
        illustrationRes = 0,
        audioToSpeak = "我等了整一小时。"
    ),

    Exercise(
        id = "u105_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku-buku di atas meja semuanya milikku.",
        targetHanzi = "桌子 上的 书 全都 是 我的。",
        targetPinyin = "Zhuōzi shàngde shū quándōu shì wǒde.",
        wordChips = listOf("桌子:Zhuōzi", "是:shì", "上的:shàngde", "书:shū", "我的。:wǒde.", "全都:quándōu"),
        correctAnswer = "桌子,上的,书,全都,是,我的。",
        audioToSpeak = "桌子上的书全都是我的。"
    )
)
