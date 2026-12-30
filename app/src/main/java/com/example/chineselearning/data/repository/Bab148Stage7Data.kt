package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage7Part1Exercises = listOf(
    Exercise(
        id = "u148_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里要修建新桥。",
        targetPinyin = "Zhèlǐ yào xiūjiàn xīn qiáo.",
        targetTranslation = "Di sini akan dibangun jembatan baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("桥。:qiáo.", "要:yào", "这里:Zhèlǐ", "新:xīn", "修建:xiūjiàn"),
        correctAnswer = "这里,要,修建,新,桥。",
        audioToSpeak = "这里要修建新桥。"
    ),
    Exercise(
        id = "u148_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "情况真糟。",
        targetPinyin = "Qíngkuàng zhēn zāo.",
        targetTranslation = "Situasinya sungguh buruk.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "糟。:zāo.", "情况:Qíngkuàng"),
        correctAnswer = "情况,真,糟。",
        audioToSpeak = "情况真糟。"
    ),
    Exercise(
        id = "u148_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里要修建新桥。",
        targetPinyin = "Zhèlǐ yào xiūjiàn xīn qiáo.",
        targetTranslation = "Di sini akan dibangun jembatan baru.",
        sentenceWithBlank = "____ 要 修建 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "桥。:qiáo.", "要:yào", "新:xīn"),
        correctAnswer = "这里,桥。",
        audioToSpeak = "这里要修建新桥。"
    ),
    Exercise(
        id = "u148_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "情况真糟。",
        targetPinyin = "Qíngkuàng zhēn zāo.",
        targetTranslation = "Situasinya sungguh buruk.",
        sentenceWithBlank = "____ 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("情况:Qíngkuàng", "糟。:zāo.", "真:zhēn", "桥。:qiáo."),
        correctAnswer = "情况,糟。",
        audioToSpeak = "情况真糟。"
    ),
    Exercise(
        id = "u148_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修建",
        targetPinyin = "xiūjiàn",
        targetTranslation = "Membangun",
        correctAnswer = "Membangun",
        audioToSpeak = "修建",
        pictureOptions = listOf(
            PictureOption("u148_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u148_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s7_p1_opt1_1", "Membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u148_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u148_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        targetTranslation = "Buruk / kacau",
        correctAnswer = "Buruk / kacau",
        audioToSpeak = "糟",
        pictureOptions = listOf(
            PictureOption("u148_s7_p1_opt2_1", "Buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u148_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u148_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u148_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u148_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s7_p1_m3_1", "修建", "xiūjiàn", "Membangun"),
            MatchPairItem("u148_s7_p1_m3_2", "糟", "zāo", "Buruk / kacau")
        )
    ),

    Exercise(
        id = "u148_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membangun",
        sentenceWithBlank = "修建 (________)",
        targetHanzi = "修建",
        targetPinyin = "xiūjiàn",
        correctAnswer = "xiujian",
        keyboardKeys = listOf("x", "i", "u", "j", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "修建"
    ),

    Exercise(
        id = "u148_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buruk / kacau",
        sentenceWithBlank = "糟 (________)",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "糟"
    ),

    Exercise(
        id = "u148_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 要 修建 新 桥。",
        targetPinyin = "Zhèlǐ yào xiūjiàn xīn qiáo.",
        targetTranslation = "Di sini akan dibangun jembatan baru.",
        correctAnswer = "Di sini akan dibangun jembatan baru.",
        audioToSpeak = "这里要修建新桥。",
        options = listOf(
            "Di sini akan dibangun jembatan baru.",
            "Dia sedang berlatih kaligrafi kuas.",
            "Saya membeli seikat bunga.",
            "Di padang rumput ada seekor kuda."
        )
    ),

    Exercise(
        id = "u148_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "情况 真 糟。",
        targetPinyin = "Qíngkuàng zhēn zāo.",
        targetTranslation = "Situasinya sungguh buruk.",
        correctAnswer = "Situasinya sungguh buruk.",
        illustrationRes = 0,
        audioToSpeak = "情况真糟。",
        options = listOf(
            "Situasinya sungguh buruk.",
            "Tadi turun hujan deras sebentar.",
            "Di sini akan dibangun jembatan baru.",
            "Desa membangun jalan raya baru tahun lalu."
        )
    ),

    Exercise(
        id = "u148_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini akan dibangun jembatan baru.",
        targetHanzi = "这里 要 修建 新 桥。",
        targetPinyin = "Zhèlǐ yào xiūjiàn xīn qiáo.",
        wordChips = listOf("桥。:qiáo.", "要:yào", "这里:Zhèlǐ", "新:xīn", "修建:xiūjiàn"),
        correctAnswer = "这里,要,修建,新,桥。",
        illustrationRes = 0,
        audioToSpeak = "这里要修建新桥。"
    ),

    Exercise(
        id = "u148_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situasinya sungguh buruk.",
        targetHanzi = "情况 真 糟。",
        targetPinyin = "Qíngkuàng zhēn zāo.",
        wordChips = listOf("真:zhēn", "糟。:zāo.", "情况:Qíngkuàng"),
        correctAnswer = "情况,真,糟。",
        audioToSpeak = "情况真糟。"
    )
)

val bab148Stage7Part2Exercises = listOf(
    Exercise(
        id = "u148_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        targetTranslation = "Buruk / kacau",
        correctAnswer = "Buruk / kacau",
        audioToSpeak = "糟",
        pictureOptions = listOf(
            PictureOption("u148_s7_p2_opt1_1", "Buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u148_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u148_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u148_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u148_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修建",
        targetPinyin = "xiūjiàn",
        targetTranslation = "Membangun",
        correctAnswer = "Membangun",
        audioToSpeak = "修建",
        pictureOptions = listOf(
            PictureOption("u148_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u148_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s7_p2_q2_pc1_opt2", "Membangun", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u148_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s7_p2_m2_1", "修建", "xiūjiàn", "Membangun"),
            MatchPairItem("u148_s7_p2_m2_2", "糟", "zāo", "Buruk / kacau")
        )
    ),

    Exercise(
        id = "u148_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buruk / kacau",
        sentenceWithBlank = "糟 (________)",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "糟"
    ),

    Exercise(
        id = "u148_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "村里 去年 修建 了 新 公路。",
        targetPinyin = "Cūnlǐ qùnián xiūjiàn le xīn gōnglù.",
        targetTranslation = "Desa membangun jalan raya baru tahun lalu.",
        correctAnswer = "Desa membangun jalan raya baru tahun lalu.",
        audioToSpeak = "村里去年修建了新公路。",
        options = listOf(
            "Desa membangun jalan raya baru tahun lalu.",
            "Saya membeli seikat bunga.",
            "Di padang rumput ada seekor kuda.",
            "Ini adalah pekan olahraga edisi kesepuluh."
        )
    ),

    Exercise(
        id = "u148_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 手机 丢 了， 真 糟。",
        targetPinyin = "Wǒ shǒujī diū le, zhēn zāo.",
        targetTranslation = "Ponsel saya hilang, sungguh kacau.",
        correctAnswer = "Ponsel saya hilang, sungguh kacau.",
        illustrationRes = 0,
        audioToSpeak = "我手机丢了，真糟。",
        options = listOf(
            "Ponsel saya hilang, sungguh kacau.",
            "Di sini akan dibangun jembatan baru.",
            "Situasinya sungguh buruk.",
            "Desa membangun jalan raya baru tahun lalu."
        )
    ),

    Exercise(
        id = "u148_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desa membangun jalan raya baru tahun lalu.",
        targetHanzi = "村里 去年 修建 了 新 公路。",
        targetPinyin = "Cūnlǐ qùnián xiūjiàn le xīn gōnglù.",
        wordChips = listOf("新:xīn", "修建:xiūjiàn", "去年:qùnián", "村里:Cūnlǐ", "公路。:gōnglù.", "了:le"),
        correctAnswer = "村里,去年,修建,了,新,公路。",
        illustrationRes = 0,
        audioToSpeak = "村里去年修建了新公路。"
    ),

    Exercise(
        id = "u148_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel saya hilang, sungguh kacau.",
        targetHanzi = "我 手机 丢 了， 真 糟。",
        targetPinyin = "Wǒ shǒujī diū le, zhēn zāo.",
        wordChips = listOf("真:zhēn", "丢:diū", "了，:le,", "糟。:zāo.", "手机:shǒujī", "我:Wǒ"),
        correctAnswer = "我,手机,丢,了，,真,糟。",
        audioToSpeak = "我手机丢了，真糟。"
    )
)
