package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage2Part1Exercises = listOf(
    Exercise(
        id = "u111_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "婚礼非常热闹。",
        targetPinyin = "Hūnlǐ fēicháng rènao.",
        targetTranslation = "Upacara pernikahannya sangat meriah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("热闹。:rènao.", "非常:fēicháng", "婚礼:Hūnlǐ"),
        correctAnswer = "婚礼,非常,热闹。",
        audioToSpeak = "婚礼非常热闹。"
    ),
    Exercise(
        id = "u111_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们是一对夫妇。",
        targetPinyin = "Tāmen shì yī duì fūfù.",
        targetTranslation = "Mereka adalah sepasang suami istri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他们:Tāmen", "夫妇。:fūfù.", "是:shì", "对:duì", "一:yī"),
        correctAnswer = "他们,是,一,对,夫妇。",
        audioToSpeak = "他们是一对夫妇。"
    ),
    Exercise(
        id = "u111_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "婚礼非常热闹。",
        targetPinyin = "Hūnlǐ fēicháng rènao.",
        targetTranslation = "Upacara pernikahannya sangat meriah.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("婚礼:Hūnlǐ", "热闹。:rènao.", "非常:fēicháng", "他们:Tāmen"),
        correctAnswer = "婚礼,热闹。",
        audioToSpeak = "婚礼非常热闹。"
    ),
    Exercise(
        id = "u111_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们是一对夫妇。",
        targetPinyin = "Tāmen shì yī duì fūfù.",
        targetTranslation = "Mereka adalah sepasang suami istri.",
        sentenceWithBlank = "____ 是 一 对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "夫妇。:fūfù.", "是:shì", "对:duì"),
        correctAnswer = "他们,夫妇。",
        audioToSpeak = "他们是一对夫妇。"
    ),
    Exercise(
        id = "u111_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婚礼",
        targetPinyin = "hūnlǐ",
        targetTranslation = "Upacara pernikahan",
        correctAnswer = "Upacara pernikahan",
        audioToSpeak = "婚礼",
        pictureOptions = listOf(
            PictureOption("u111_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u111_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s2_p1_opt1_1", "Upacara pernikahan", "", R.drawable.art_rel_wedding, true)
        )
    ),

    Exercise(
        id = "u111_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        targetTranslation = "Pasangan suami istri",
        correctAnswer = "Pasangan suami istri",
        audioToSpeak = "夫妇",
        pictureOptions = listOf(
            PictureOption("u111_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u111_s2_p1_opt2_1", "Pasangan suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u111_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离婚",
        targetPinyin = "líhūn",
        targetTranslation = "Bercerai",
        correctAnswer = "Bercerai",
        audioToSpeak = "离婚",
        pictureOptions = listOf(
            PictureOption("u111_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u111_s2_p1_q3_pc1_opt3", "Bercerai", "", R.drawable.art_rel_wedding, true),
            PictureOption("u111_s2_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u111_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p1_m3_1", "婚礼", "hūnlǐ", "Upacara pernikahan"),
            MatchPairItem("u111_s2_p1_m3_2", "夫妇", "fūfù", "Pasangan suami istri"),
            MatchPairItem("u111_s2_p1_m3_3", "离婚", "líhūn", "Bercerai")
        )
    ),

    Exercise(
        id = "u111_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Upacara pernikahan",
        sentenceWithBlank = "婚礼 (________)",
        targetHanzi = "婚礼",
        targetPinyin = "hūnlǐ",
        correctAnswer = "hunli",
        keyboardKeys = listOf("h", "u", "n", "l", "i", "a", "e", "o", "g", "s", "t", "m"),
        audioToSpeak = "婚礼"
    ),

    Exercise(
        id = "u111_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasangan suami istri",
        sentenceWithBlank = "夫妇 (________)",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        correctAnswer = "fufu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "夫妇"
    ),

    Exercise(
        id = "u111_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "婚礼 非常 热闹。",
        targetPinyin = "Hūnlǐ fēicháng rènao.",
        targetTranslation = "Upacara pernikahannya sangat meriah.",
        correctAnswer = "Upacara pernikahannya sangat meriah.",
        audioToSpeak = "婚礼非常热闹。",
        options = listOf(
            "Upacara pernikahannya sangat meriah.",
            "Besok kami pergi menghadiri pernikahan kakak.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Dia sangat mencintai istrinya."
        )
    ),

    Exercise(
        id = "u111_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 是 一 对 夫妇。",
        targetPinyin = "Tāmen shì yī duì fūfù.",
        targetTranslation = "Mereka adalah sepasang suami istri.",
        correctAnswer = "Mereka adalah sepasang suami istri.",
        illustrationRes = 0,
        audioToSpeak = "他们是一对夫妇。",
        options = listOf(
            "Mereka adalah sepasang suami istri.",
            "Ibu tersayang, terima kasih!",
            "Kasih sayang keluarga adalah yang paling hangat di dunia.",
            "Sepulang kerja dia membelikan istrinya bunga."
        )
    ),

    Exercise(
        id = "u111_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Upacara pernikahannya sangat meriah.",
        targetHanzi = "婚礼 非常 热闹。",
        targetPinyin = "Hūnlǐ fēicháng rènao.",
        wordChips = listOf("热闹。:rènao.", "非常:fēicháng", "婚礼:Hūnlǐ"),
        correctAnswer = "婚礼,非常,热闹。",
        illustrationRes = 0,
        audioToSpeak = "婚礼非常热闹。"
    ),

    Exercise(
        id = "u111_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka adalah sepasang suami istri.",
        targetHanzi = "他们 是 一 对 夫妇。",
        targetPinyin = "Tāmen shì yī duì fūfù.",
        wordChips = listOf("他们:Tāmen", "夫妇。:fūfù.", "是:shì", "对:duì", "一:yī"),
        correctAnswer = "他们,是,一,对,夫妇。",
        audioToSpeak = "他们是一对夫妇。"
    )
)

val bab111Stage2Part2Exercises = listOf(
    Exercise(
        id = "u111_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        targetTranslation = "Pasangan suami istri",
        correctAnswer = "Pasangan suami istri",
        audioToSpeak = "夫妇",
        pictureOptions = listOf(
            PictureOption("u111_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u111_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s2_p2_opt1_1", "Pasangan suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u111_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u111_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离婚",
        targetPinyin = "líhūn",
        targetTranslation = "Bercerai",
        correctAnswer = "Bercerai",
        audioToSpeak = "离婚",
        pictureOptions = listOf(
            PictureOption("u111_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u111_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u111_s2_p2_opt2_1", "Bercerai", "", R.drawable.art_rel_wedding, true)
        )
    ),

    Exercise(
        id = "u111_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婚礼",
        targetPinyin = "hūnlǐ",
        targetTranslation = "Upacara pernikahan",
        correctAnswer = "Upacara pernikahan",
        audioToSpeak = "婚礼",
        pictureOptions = listOf(
            PictureOption("u111_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u111_s2_p2_q3_pc1_opt2", "Upacara pernikahan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u111_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u111_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s2_p2_m3_1", "婚礼", "hūnlǐ", "Upacara pernikahan"),
            MatchPairItem("u111_s2_p2_m3_2", "夫妇", "fūfù", "Pasangan suami istri"),
            MatchPairItem("u111_s2_p2_m3_3", "离婚", "líhūn", "Bercerai")
        )
    ),

    Exercise(
        id = "u111_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasangan suami istri",
        sentenceWithBlank = "夫妇 (________)",
        targetHanzi = "夫妇",
        targetPinyin = "fūfù",
        correctAnswer = "fufu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "夫妇"
    ),

    Exercise(
        id = "u111_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bercerai",
        sentenceWithBlank = "离婚 (________)",
        targetHanzi = "离婚",
        targetPinyin = "líhūn",
        correctAnswer = "lihun",
        keyboardKeys = listOf("l", "i", "h", "u", "n", "a", "e", "o", "g", "s", "t", "m"),
        audioToSpeak = "离婚"
    ),

    Exercise(
        id = "u111_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我们 去 参加 哥哥 婚礼。",
        targetPinyin = "Míngtiān wǒmen qù cānjiā gēge hūnlǐ.",
        targetTranslation = "Besok kami pergi menghadiri pernikahan kakak.",
        correctAnswer = "Besok kami pergi menghadiri pernikahan kakak.",
        audioToSpeak = "明天我们去参加哥哥婚礼。",
        options = listOf(
            "Besok kami pergi menghadiri pernikahan kakak.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Dia sangat mencintai istrinya.",
            "Ibu tersayang, terima kasih!"
        )
    ),

    Exercise(
        id = "u111_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那对 夫妇 去年 决定 离婚 了。",
        targetPinyin = "Nàduì fūfù qùnián juédìng líhūn le.",
        targetTranslation = "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
        correctAnswer = "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
        illustrationRes = 0,
        audioToSpeak = "那对夫妇去年决定离婚了。",
        options = listOf(
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Kasih sayang keluarga adalah yang paling hangat di dunia.",
            "Sepulang kerja dia membelikan istrinya bunga.",
            "Orang tua sangat menyayangi putra-putrinya."
        )
    ),

    Exercise(
        id = "u111_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok kami pergi menghadiri pernikahan kakak.",
        targetHanzi = "明天 我们 去 参加 哥哥 婚礼。",
        targetPinyin = "Míngtiān wǒmen qù cānjiā gēge hūnlǐ.",
        wordChips = listOf("哥哥:gēge", "明天:Míngtiān", "我们:wǒmen", "去:qù", "婚礼。:hūnlǐ.", "参加:cānjiā"),
        correctAnswer = "明天,我们,去,参加,哥哥,婚礼。",
        illustrationRes = 0,
        audioToSpeak = "明天我们去参加哥哥婚礼。"
    ),

    Exercise(
        id = "u111_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
        targetHanzi = "那对 夫妇 去年 决定 离婚 了。",
        targetPinyin = "Nàduì fūfù qùnián juédìng líhūn le.",
        wordChips = listOf("夫妇:fūfù", "那对:Nàduì", "离婚:líhūn", "决定:juédìng", "了。:le.", "去年:qùnián"),
        correctAnswer = "那对,夫妇,去年,决定,离婚,了。",
        audioToSpeak = "那对夫妇去年决定离婚了。"
    )
)
