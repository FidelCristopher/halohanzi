package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage7Part1Exercises = listOf(
    Exercise(
        id = "u133_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条围巾很暖和。",
        targetPinyin = "Zhètiáo wéijīn hěn nuǎnhuo.",
        targetTranslation = "Syal ini sangat hangat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这条:Zhètiáo", "围巾:wéijīn", "暖和。:nuǎnhuo."),
        correctAnswer = "这条,围巾,很,暖和。",
        audioToSpeak = "这条围巾很暖和。"
    ),
    Exercise(
        id = "u133_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "甲队领先两分。",
        targetPinyin = "Jiǎ duì lǐngxiān liǎngfēn.",
        targetTranslation = "Tim A unggul dua poin.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("领先:lǐngxiān", "两分。:liǎngfēn.", "甲:Jiǎ", "队:duì"),
        correctAnswer = "甲,队,领先,两分。",
        audioToSpeak = "甲队领先两分。"
    ),
    Exercise(
        id = "u133_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条围巾很暖和。",
        targetPinyin = "Zhètiáo wéijīn hěn nuǎnhuo.",
        targetTranslation = "Syal ini sangat hangat.",
        sentenceWithBlank = "____ 围巾 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "暖和。:nuǎnhuo.", "很:hěn", "围巾:wéijīn"),
        correctAnswer = "这条,暖和。",
        audioToSpeak = "这条围巾很暖和。"
    ),
    Exercise(
        id = "u133_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "甲队领先两分。",
        targetPinyin = "Jiǎ duì lǐngxiān liǎngfēn.",
        targetTranslation = "Tim A unggul dua poin.",
        sentenceWithBlank = "____ 队 领先 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("甲:Jiǎ", "两分。:liǎngfēn.", "领先:lǐngxiān", "队:duì"),
        correctAnswer = "甲,两分。",
        audioToSpeak = "甲队领先两分。"
    ),
    Exercise(
        id = "u133_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围巾",
        targetPinyin = "wéijīn",
        targetTranslation = "syal",
        correctAnswer = "syal",
        audioToSpeak = "围巾",
        pictureOptions = listOf(
            PictureOption("u133_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s7_p1_opt1_1", "syal", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u133_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u133_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        targetTranslation = "pertama (pihak A); kuku/baja",
        correctAnswer = "pertama (pihak A); kuku/baja",
        audioToSpeak = "甲",
        pictureOptions = listOf(
            PictureOption("u133_s7_p1_opt2_1", "pertama (pihak A); kuku/baja", "", R.drawable.art_hobby_painting, true),
            PictureOption("u133_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u133_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s7_p1_m3_1", "围巾", "wéijīn", "syal"),
            MatchPairItem("u133_s7_p1_m3_2", "甲", "jiǎ", "pertama (pihak A); kuku/baja")
        )
    ),

    Exercise(
        id = "u133_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syal",
        sentenceWithBlank = "围巾 (________)",
        targetHanzi = "围巾",
        targetPinyin = "wéijīn",
        correctAnswer = "weijin",
        keyboardKeys = listOf("w", "e", "i", "j", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "围巾"
    ),

    Exercise(
        id = "u133_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama (pihak A); kuku/baja",
        sentenceWithBlank = "甲 (________)",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "甲"
    ),

    Exercise(
        id = "u133_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 围巾 很 暖和。",
        targetPinyin = "Zhètiáo wéijīn hěn nuǎnhuo.",
        targetTranslation = "Syal ini sangat hangat.",
        correctAnswer = "Syal ini sangat hangat.",
        audioToSpeak = "这条围巾很暖和。",
        options = listOf(
            "Syal ini sangat hangat.",
            "Kalimat itu tanpa sengaja melukai harga dirinya.",
            "Merokok berbahaya bagi tubuh.",
            "Keluar rumah harus melindungi diri dari matahari."
        )
    ),

    Exercise(
        id = "u133_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "甲 队 领先 两分。",
        targetPinyin = "Jiǎ duì lǐngxiān liǎngfēn.",
        targetTranslation = "Tim A unggul dua poin.",
        correctAnswer = "Tim A unggul dua poin.",
        illustrationRes = 0,
        audioToSpeak = "甲队领先两分。",
        options = listOf(
            "Tim A unggul dua poin.",
            "Banyak minum air hangat membantu mencegah flu musim dingin.",
            "Syal ini sangat hangat.",
            "Musim dingin keluar rumah jangan lupa memakai syal."
        )
    ),

    Exercise(
        id = "u133_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Syal ini sangat hangat.",
        targetHanzi = "这条 围巾 很 暖和。",
        targetPinyin = "Zhètiáo wéijīn hěn nuǎnhuo.",
        wordChips = listOf("很:hěn", "这条:Zhètiáo", "围巾:wéijīn", "暖和。:nuǎnhuo."),
        correctAnswer = "这条,围巾,很,暖和。",
        illustrationRes = 0,
        audioToSpeak = "这条围巾很暖和。"
    ),

    Exercise(
        id = "u133_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim A unggul dua poin.",
        targetHanzi = "甲 队 领先 两分。",
        targetPinyin = "Jiǎ duì lǐngxiān liǎngfēn.",
        wordChips = listOf("领先:lǐngxiān", "两分。:liǎngfēn.", "甲:Jiǎ", "队:duì"),
        correctAnswer = "甲,队,领先,两分。",
        audioToSpeak = "甲队领先两分。"
    )
)

val bab133Stage7Part2Exercises = listOf(
    Exercise(
        id = "u133_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        targetTranslation = "pertama (pihak A); kuku/baja",
        correctAnswer = "pertama (pihak A); kuku/baja",
        audioToSpeak = "甲",
        pictureOptions = listOf(
            PictureOption("u133_s7_p2_opt1_1", "pertama (pihak A); kuku/baja", "", R.drawable.art_cal_today, true),
            PictureOption("u133_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u133_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围巾",
        targetPinyin = "wéijīn",
        targetTranslation = "syal",
        correctAnswer = "syal",
        audioToSpeak = "围巾",
        pictureOptions = listOf(
            PictureOption("u133_s7_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s7_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s7_p2_q2_pc1_opt4", "syal", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u133_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u133_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s7_p2_m2_1", "围巾", "wéijīn", "syal"),
            MatchPairItem("u133_s7_p2_m2_2", "甲", "jiǎ", "pertama (pihak A); kuku/baja")
        )
    ),

    Exercise(
        id = "u133_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama (pihak A); kuku/baja",
        sentenceWithBlank = "甲 (________)",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "甲"
    ),

    Exercise(
        id = "u133_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 出门 别 忘了 戴上 围巾。",
        targetPinyin = "Dōngtiān chūmén bié wàngle dàishàng wéijīn.",
        targetTranslation = "Musim dingin keluar rumah jangan lupa memakai syal.",
        correctAnswer = "Musim dingin keluar rumah jangan lupa memakai syal.",
        audioToSpeak = "冬天出门别忘了戴上围巾。",
        options = listOf(
            "Musim dingin keluar rumah jangan lupa memakai syal.",
            "Merokok berbahaya bagi tubuh.",
            "Keluar rumah harus melindungi diri dari matahari.",
            "Kita harus mengambil langkah mencegah terjadinya kebakaran."
        )
    ),

    Exercise(
        id = "u133_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "合同 上 写明了 甲乙 双方的 责任。",
        targetPinyin = "Hétong shàng xiěmíngle jiǎyǐ shuāngfāngde zérèn.",
        targetTranslation = "Di kontrak tertulis jelas tanggung jawab pihak A dan B.",
        correctAnswer = "Di kontrak tertulis jelas tanggung jawab pihak A dan B.",
        illustrationRes = 0,
        audioToSpeak = "合同上写明了甲乙双方的责任。",
        options = listOf(
            "Di kontrak tertulis jelas tanggung jawab pihak A dan B.",
            "Syal ini sangat hangat.",
            "Tim A unggul dua poin.",
            "Musim dingin keluar rumah jangan lupa memakai syal."
        )
    ),

    Exercise(
        id = "u133_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin keluar rumah jangan lupa memakai syal.",
        targetHanzi = "冬天 出门 别 忘了 戴上 围巾。",
        targetPinyin = "Dōngtiān chūmén bié wàngle dàishàng wéijīn.",
        wordChips = listOf("围巾。:wéijīn.", "别:bié", "忘了:wàngle", "出门:chūmén", "冬天:Dōngtiān", "戴上:dàishàng"),
        correctAnswer = "冬天,出门,别,忘了,戴上,围巾。",
        illustrationRes = 0,
        audioToSpeak = "冬天出门别忘了戴上围巾。"
    ),

    Exercise(
        id = "u133_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kontrak tertulis jelas tanggung jawab pihak A dan B.",
        targetHanzi = "合同 上 写明了 甲乙 双方的 责任。",
        targetPinyin = "Hétong shàng xiěmíngle jiǎyǐ shuāngfāngde zérèn.",
        wordChips = listOf("写明了:xiěmíngle", "合同:Hétong", "甲乙:jiǎyǐ", "上:shàng", "责任。:zérèn.", "双方的:shuāngfāngde"),
        correctAnswer = "合同,上,写明了,甲乙,双方的,责任。",
        audioToSpeak = "合同上写明了甲乙双方的责任。"
    )
)
