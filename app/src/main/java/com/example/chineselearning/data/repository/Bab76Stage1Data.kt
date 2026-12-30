package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage1Part1Exercises = listOf(
    Exercise(
        id = "u76_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "互联网很方便。",
        targetPinyin = "Hùliánwǎng hěn fāngbiàn.",
        targetTranslation = "Internet sangat praktis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "方便。:fāngbiàn.", "互联网:Hùliánwǎng"),
        correctAnswer = "互联网,很,方便。",
        audioToSpeak = "互联网很方便。"
    ),
    Exercise(
        id = "u76_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是什么网址？",
        targetPinyin = "Zhè shì shénme wǎngzhǐ?",
        targetTranslation = "Ini alamat situs web apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("网址？:wǎngzhǐ?", "是:shì", "这:Zhè", "什么:shénme"),
        correctAnswer = "这,是,什么,网址？",
        audioToSpeak = "这是什么网址？"
    ),
    Exercise(
        id = "u76_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "互联网很方便。",
        targetPinyin = "Hùliánwǎng hěn fāngbiàn.",
        targetTranslation = "Internet sangat praktis.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("互联网:Hùliánwǎng", "方便。:fāngbiàn.", "很:hěn", "网址？:wǎngzhǐ?"),
        correctAnswer = "互联网,方便。",
        audioToSpeak = "互联网很方便。"
    ),
    Exercise(
        id = "u76_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是什么网址？",
        targetPinyin = "Zhè shì shénme wǎngzhǐ?",
        targetTranslation = "Ini alamat situs web apa?",
        sentenceWithBlank = "____ 是 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "网址？:wǎngzhǐ?", "是:shì", "什么:shénme"),
        correctAnswer = "这,网址？",
        audioToSpeak = "这是什么网址？"
    ),
    Exercise(
        id = "u76_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互联网",
        targetPinyin = "hùliánwǎng",
        targetTranslation = "Internet",
        correctAnswer = "Internet",
        audioToSpeak = "互联网",
        pictureOptions = listOf(
            PictureOption("u76_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s1_p1_opt1_1", "Internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u76_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u76_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        targetTranslation = "Alamat situs web / URL",
        correctAnswer = "Alamat situs web / URL",
        audioToSpeak = "网址",
        pictureOptions = listOf(
            PictureOption("u76_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s1_p1_opt2_1", "Alamat situs web / URL", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u76_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        targetTranslation = "Warganet / teman daring",
        correctAnswer = "Warganet / teman daring",
        audioToSpeak = "网友",
        pictureOptions = listOf(
            PictureOption("u76_s1_p1_q3_pc1_opt2", "Warganet / teman daring", "", R.drawable.art_two_friends, true),
            PictureOption("u76_s1_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u76_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s1_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u76_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p1_m3_1", "互联网", "hùliánwǎng", "Internet"),
            MatchPairItem("u76_s1_p1_m3_2", "网址", "wǎngzhǐ", "Alamat situs web / URL"),
            MatchPairItem("u76_s1_p1_m3_3", "网友", "wǎngyǒu", "Warganet / teman daring")
        )
    ),

    Exercise(
        id = "u76_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Internet",
        sentenceWithBlank = "互联网 (________)",
        targetHanzi = "互联网",
        targetPinyin = "hùliánwǎng",
        correctAnswer = "hulianwang",
        keyboardKeys = listOf("h", "u", "l", "i", "a", "n", "w", "g", "e", "o", "s", "t"),
        audioToSpeak = "互联网"
    ),

    Exercise(
        id = "u76_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alamat situs web / URL",
        sentenceWithBlank = "网址 (________)",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        correctAnswer = "wangzhi",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "h", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "网址"
    ),

    Exercise(
        id = "u76_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互联网 很 方便。",
        targetPinyin = "Hùliánwǎng hěn fāngbiàn.",
        targetTranslation = "Internet sangat praktis.",
        correctAnswer = "Internet sangat praktis.",
        audioToSpeak = "互联网很方便。",
        options = listOf(
            "Internet sangat praktis.",
            "Ibu suka belanja daring.",
            "Hari ini kita belajar secara daring.",
            "Toko ini memiliki kegiatan luring."
        )
    ),

    Exercise(
        id = "u76_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 什么 网址？",
        targetPinyin = "Zhè shì shénme wǎngzhǐ?",
        targetTranslation = "Ini alamat situs web apa?",
        correctAnswer = "Ini alamat situs web apa?",
        illustrationRes = 0,
        audioToSpeak = "这是什么网址？",
        options = listOf(
            "Ini alamat situs web apa?",
            "Toko ini memiliki kegiatan luring.",
            "Banyak anak muda suka belanja secara daring.",
            "Saya menerima sebuah pesan singkat."
        )
    ),

    Exercise(
        id = "u76_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Internet sangat praktis.",
        targetHanzi = "互联网 很 方便。",
        targetPinyin = "Hùliánwǎng hěn fāngbiàn.",
        wordChips = listOf("很:hěn", "方便。:fāngbiàn.", "互联网:Hùliánwǎng"),
        correctAnswer = "互联网,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "互联网很方便。"
    ),

    Exercise(
        id = "u76_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini alamat situs web apa?",
        targetHanzi = "这 是 什么 网址？",
        targetPinyin = "Zhè shì shénme wǎngzhǐ?",
        wordChips = listOf("网址？:wǎngzhǐ?", "是:shì", "这:Zhè", "什么:shénme"),
        correctAnswer = "这,是,什么,网址？",
        audioToSpeak = "这是什么网址？"
    )
)

val bab76Stage1Part2Exercises = listOf(
    Exercise(
        id = "u76_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        targetTranslation = "Alamat situs web / URL",
        correctAnswer = "Alamat situs web / URL",
        audioToSpeak = "网址",
        pictureOptions = listOf(
            PictureOption("u76_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u76_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s1_p2_opt1_1", "Alamat situs web / URL", "", R.drawable.art_digi_internet, true),
            PictureOption("u76_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u76_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        targetTranslation = "Warganet / teman daring",
        correctAnswer = "Warganet / teman daring",
        audioToSpeak = "网友",
        pictureOptions = listOf(
            PictureOption("u76_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s1_p2_opt2_1", "Warganet / teman daring", "", R.drawable.art_two_friends, true),
            PictureOption("u76_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u76_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u76_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互联网",
        targetPinyin = "hùliánwǎng",
        targetTranslation = "Internet",
        correctAnswer = "Internet",
        audioToSpeak = "互联网",
        pictureOptions = listOf(
            PictureOption("u76_s1_p2_q3_pc1_opt1", "Internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u76_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u76_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p2_m3_1", "互联网", "hùliánwǎng", "Internet"),
            MatchPairItem("u76_s1_p2_m3_2", "网址", "wǎngzhǐ", "Alamat situs web / URL"),
            MatchPairItem("u76_s1_p2_m3_3", "网友", "wǎngyǒu", "Warganet / teman daring")
        )
    ),

    Exercise(
        id = "u76_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alamat situs web / URL",
        sentenceWithBlank = "网址 (________)",
        targetHanzi = "网址",
        targetPinyin = "wǎngzhǐ",
        correctAnswer = "wangzhi",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "h", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "网址"
    ),

    Exercise(
        id = "u76_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Warganet / teman daring",
        sentenceWithBlank = "网友 (________)",
        targetHanzi = "网友",
        targetPinyin = "wǎngyǒu",
        correctAnswer = "wangyou",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "o", "u", "e", "i", "h", "s", "t"),
        audioToSpeak = "网友"
    ),

    Exercise(
        id = "u76_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 很多 中国 网友。",
        targetPinyin = "Wǒ yǒu hěnduō Zhōngguó wǎngyǒu.",
        targetTranslation = "Saya punya banyak teman daring dari Tiongkok.",
        correctAnswer = "Saya punya banyak teman daring dari Tiongkok.",
        audioToSpeak = "我有很多中国网友。",
        options = listOf(
            "Saya punya banyak teman daring dari Tiongkok.",
            "Hari ini kita belajar secara daring.",
            "Toko ini memiliki kegiatan luring.",
            "Banyak anak muda suka belanja secara daring."
        )
    ),

    Exercise(
        id = "u76_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 网址 发 给 我。",
        targetPinyin = "Qǐng bǎ wǎngzhǐ fā gěi wǒ.",
        targetTranslation = "Tolong kirimkan alamat situs webnya kepada saya.",
        correctAnswer = "Tolong kirimkan alamat situs webnya kepada saya.",
        illustrationRes = 0,
        audioToSpeak = "请把网址发给我。",
        options = listOf(
            "Tolong kirimkan alamat situs webnya kepada saya.",
            "Banyak anak muda suka belanja secara daring.",
            "Saya menerima sebuah pesan singkat.",
            "Ini berita bagus!"
        )
    ),

    Exercise(
        id = "u76_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya banyak teman daring dari Tiongkok.",
        targetHanzi = "我 有 很多 中国 网友。",
        targetPinyin = "Wǒ yǒu hěnduō Zhōngguó wǎngyǒu.",
        wordChips = listOf("网友。:wǎngyǒu.", "我:Wǒ", "有:yǒu", "很多:hěnduō", "中国:Zhōngguó"),
        correctAnswer = "我,有,很多,中国,网友。",
        illustrationRes = 0,
        audioToSpeak = "我有很多中国网友。"
    ),

    Exercise(
        id = "u76_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kirimkan alamat situs webnya kepada saya.",
        targetHanzi = "请 把 网址 发 给 我。",
        targetPinyin = "Qǐng bǎ wǎngzhǐ fā gěi wǒ.",
        wordChips = listOf("网址:wǎngzhǐ", "把:bǎ", "我。:wǒ.", "请:Qǐng", "发:fā", "给:gěi"),
        correctAnswer = "请,把,网址,发,给,我。",
        audioToSpeak = "请把网址发给我。"
    )
)
