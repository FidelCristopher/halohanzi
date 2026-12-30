package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage7Part1Exercises = listOf(
    Exercise(
        id = "u113_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "杯子掉地上碎了。",
        targetPinyin = "Bēizi diào dìshàng suì le.",
        targetTranslation = "Gelas jatuh ke lantai dan pecah.",
        dialogueSpeakerText = "今天我的运气真好！",
        dialogueSpeakerPinyin = "Jīntiān wǒde yùnqi zhēn hǎo!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("碎:suì", "杯子:Bēizi", "了。:le.", "掉:diào", "地上:dìshàng"),
        correctAnswer = "杯子,掉,地上,碎,了。",
        audioToSpeak = "杯子掉地上碎了。"
    ),
    Exercise(
        id = "u113_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天我的运气真好！",
        targetPinyin = "Jīntiān wǒde yùnqi zhēn hǎo!",
        targetTranslation = "Hari ini keberuntunganku bagus sekali!",
        dialogueSpeakerText = "杯子掉地上碎了。",
        dialogueSpeakerPinyin = "Bēizi diào dìshàng suì le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我的:wǒde", "运气:yùnqi", "今天:Jīntiān", "真:zhēn", "好！:hǎo!"),
        correctAnswer = "今天,我的,运气,真,好！",
        audioToSpeak = "今天我的运气真好！"
    ),
    Exercise(
        id = "u113_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "杯子掉地上碎了。",
        targetPinyin = "Bēizi diào dìshàng suì le.",
        targetTranslation = "Gelas jatuh ke lantai dan pecah.",
        sentenceWithBlank = "____ 掉 地上 碎 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("杯子:Bēizi", "了。:le.", "碎:suì", "掉:diào"),
        correctAnswer = "杯子,了。",
        audioToSpeak = "杯子掉地上碎了。"
    ),
    Exercise(
        id = "u113_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天我的运气真好！",
        targetPinyin = "Jīntiān wǒde yùnqi zhēn hǎo!",
        targetTranslation = "Hari ini keberuntunganku bagus sekali!",
        sentenceWithBlank = "____ 我的 运气 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好！:hǎo!", "我的:wǒde", "运气:yùnqi"),
        correctAnswer = "今天,好！",
        audioToSpeak = "今天我的运气真好！"
    ),
    Exercise(
        id = "u113_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碎",
        targetPinyin = "suì",
        targetTranslation = "Pecah berkeping",
        correctAnswer = "Pecah berkeping",
        audioToSpeak = "碎",
        pictureOptions = listOf(
            PictureOption("u113_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u113_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u113_s7_p1_opt1_1", "Pecah berkeping", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u113_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        targetTranslation = "Mengembalikan uang / refund",
        correctAnswer = "Mengembalikan uang / refund",
        audioToSpeak = "退还",
        pictureOptions = listOf(
            PictureOption("u113_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s7_p1_opt2_1", "Mengembalikan uang / refund", "", R.drawable.art_trans_go, true),
            PictureOption("u113_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u113_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运气",
        targetPinyin = "yùnqi",
        targetTranslation = "Keberuntungan",
        correctAnswer = "Keberuntungan",
        audioToSpeak = "运气",
        pictureOptions = listOf(
            PictureOption("u113_s7_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s7_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s7_p1_q3_pc1_opt3", "Keberuntungan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u113_s7_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u113_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s7_p1_m3_1", "碎", "suì", "Pecah berkeping"),
            MatchPairItem("u113_s7_p1_m3_2", "退还", "tuìhuán", "Mengembalikan uang / refund"),
            MatchPairItem("u113_s7_p1_m3_3", "运气", "yùnqi", "Keberuntungan")
        )
    ),

    Exercise(
        id = "u113_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pecah berkeping",
        sentenceWithBlank = "碎 (________)",
        targetHanzi = "碎",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "碎"
    ),

    Exercise(
        id = "u113_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengembalikan uang / refund",
        sentenceWithBlank = "退还 (________)",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        correctAnswer = "tuihuan",
        keyboardKeys = listOf("t", "u", "i", "h", "a", "n", "e", "o", "g", "s", "l", "m"),
        audioToSpeak = "退还"
    ),

    Exercise(
        id = "u113_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "杯子 掉 地上 碎 了。",
        targetPinyin = "Bēizi diào dìshàng suì le.",
        targetTranslation = "Gelas jatuh ke lantai dan pecah.",
        correctAnswer = "Gelas jatuh ke lantai dan pecah.",
        audioToSpeak = "杯子掉地上碎了。",
        options = listOf(
            "Gelas jatuh ke lantai dan pecah.",
            "Sekolah akan mengadakan acara malam akhir pekan ini.",
            "Aku belum pernah datang sebelum ini.",
            "Aku biasanya bangun pukul tujuh."
        )
    ),

    Exercise(
        id = "u113_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 我的 运气 真 好！",
        targetPinyin = "Jīntiān wǒde yùnqi zhēn hǎo!",
        targetTranslation = "Hari ini keberuntunganku bagus sekali!",
        correctAnswer = "Hari ini keberuntunganku bagus sekali!",
        illustrationRes = 0,
        audioToSpeak = "今天我的运气真好！",
        options = listOf(
            "Hari ini keberuntunganku bagus sekali!",
            "Keberhasilan milik orang yang belajar dengan giat.",
            "Gelas jatuh ke lantai dan pecah.",
            "Toko sudah mengembalikan uangnya."
        )
    ),

    Exercise(
        id = "u113_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gelas jatuh ke lantai dan pecah.",
        targetHanzi = "杯子 掉 地上 碎 了。",
        targetPinyin = "Bēizi diào dìshàng suì le.",
        wordChips = listOf("碎:suì", "杯子:Bēizi", "了。:le.", "掉:diào", "地上:dìshàng"),
        correctAnswer = "杯子,掉,地上,碎,了。",
        illustrationRes = 0,
        audioToSpeak = "杯子掉地上碎了。"
    ),

    Exercise(
        id = "u113_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini keberuntunganku bagus sekali!",
        targetHanzi = "今天 我的 运气 真 好！",
        targetPinyin = "Jīntiān wǒde yùnqi zhēn hǎo!",
        wordChips = listOf("我的:wǒde", "运气:yùnqi", "今天:Jīntiān", "真:zhēn", "好！:hǎo!"),
        correctAnswer = "今天,我的,运气,真,好！",
        audioToSpeak = "今天我的运气真好！"
    )
)

val bab113Stage7Part2Exercises = listOf(
    Exercise(
        id = "u113_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        targetTranslation = "Mengembalikan uang / refund",
        correctAnswer = "Mengembalikan uang / refund",
        audioToSpeak = "退还",
        pictureOptions = listOf(
            PictureOption("u113_s7_p2_opt1_1", "Mengembalikan uang / refund", "", R.drawable.art_trans_go, true),
            PictureOption("u113_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u113_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u113_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u113_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运气",
        targetPinyin = "yùnqi",
        targetTranslation = "Keberuntungan",
        correctAnswer = "Keberuntungan",
        audioToSpeak = "运气",
        pictureOptions = listOf(
            PictureOption("u113_s7_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s7_p2_opt2_1", "Keberuntungan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u113_s7_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s7_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u113_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碎",
        targetPinyin = "suì",
        targetTranslation = "Pecah berkeping",
        correctAnswer = "Pecah berkeping",
        audioToSpeak = "碎",
        pictureOptions = listOf(
            PictureOption("u113_s7_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u113_s7_p2_q3_pc1_opt3", "Pecah berkeping", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s7_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u113_s7_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u113_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s7_p2_m3_1", "碎", "suì", "Pecah berkeping"),
            MatchPairItem("u113_s7_p2_m3_2", "退还", "tuìhuán", "Mengembalikan uang / refund"),
            MatchPairItem("u113_s7_p2_m3_3", "运气", "yùnqi", "Keberuntungan")
        )
    ),

    Exercise(
        id = "u113_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengembalikan uang / refund",
        sentenceWithBlank = "退还 (________)",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        correctAnswer = "tuihuan",
        keyboardKeys = listOf("t", "u", "i", "h", "a", "n", "e", "o", "g", "s", "l", "m"),
        audioToSpeak = "退还"
    ),

    Exercise(
        id = "u113_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keberuntungan",
        sentenceWithBlank = "运气 (________)",
        targetHanzi = "运气",
        targetPinyin = "yùnqi",
        correctAnswer = "yunqi",
        keyboardKeys = listOf("y", "u", "n", "q", "i", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "运气"
    ),

    Exercise(
        id = "u113_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商店 已经 把 钱 退还 了。",
        targetPinyin = "Shāngdiàn yǐjīng bǎ qián tuìhuán le.",
        targetTranslation = "Toko sudah mengembalikan uangnya.",
        correctAnswer = "Toko sudah mengembalikan uangnya.",
        audioToSpeak = "商店已经把钱退还了。",
        options = listOf(
            "Toko sudah mengembalikan uangnya.",
            "Aku belum pernah datang sebelum ini.",
            "Aku biasanya bangun pukul tujuh.",
            "Sebelum ini kami sudah mendiskusikan hal ini."
        )
    ),

    Exercise(
        id = "u113_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "碗 碎 了， 小心 别 伤手。",
        targetPinyin = "Wǎn suì le, xiǎoxīn bié shāngshǒu.",
        targetTranslation = "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
        correctAnswer = "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
        illustrationRes = 0,
        audioToSpeak = "碗碎了，小心别伤手。",
        options = listOf(
            "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
            "Gelas jatuh ke lantai dan pecah.",
            "Hari ini keberuntunganku bagus sekali!",
            "Toko sudah mengembalikan uangnya."
        )
    ),

    Exercise(
        id = "u113_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko sudah mengembalikan uangnya.",
        targetHanzi = "商店 已经 把 钱 退还 了。",
        targetPinyin = "Shāngdiàn yǐjīng bǎ qián tuìhuán le.",
        wordChips = listOf("退还:tuìhuán", "钱:qián", "已经:yǐjīng", "把:bǎ", "了。:le.", "商店:Shāngdiàn"),
        correctAnswer = "商店,已经,把,钱,退还,了。",
        illustrationRes = 0,
        audioToSpeak = "商店已经把钱退还了。"
    ),

    Exercise(
        id = "u113_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
        targetHanzi = "碗 碎 了， 小心 别 伤手。",
        targetPinyin = "Wǎn suì le, xiǎoxīn bié shāngshǒu.",
        wordChips = listOf("别:bié", "碗:Wǎn", "了，:le,", "碎:suì", "小心:xiǎoxīn", "伤手。:shāngshǒu."),
        correctAnswer = "碗,碎,了，,小心,别,伤手。",
        audioToSpeak = "碗碎了，小心别伤手。"
    )
)
