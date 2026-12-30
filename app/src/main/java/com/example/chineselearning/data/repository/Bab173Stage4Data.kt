package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage4Part1Exercises = listOf(
    Exercise(
        id = "u173_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐在学舞蹈。",
        targetPinyin = "Jiějie zài xué wǔdǎo.",
        targetTranslation = "Kakak perempuan sedang belajar tarian.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("姐姐:Jiějie", "学:xué", "舞蹈。:wǔdǎo.", "在:zài"),
        correctAnswer = "姐姐,在,学,舞蹈。",
        audioToSpeak = "姐姐在学舞蹈。"
    ),
    Exercise(
        id = "u173_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥喜欢练武术。",
        targetPinyin = "Gēge xǐhuan liàn wǔshù.",
        targetTranslation = "Kakak laki-laki suka berlatih bela diri.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("武术。:wǔshù.", "哥哥:Gēge", "练:liàn", "喜欢:xǐhuan"),
        correctAnswer = "哥哥,喜欢,练,武术。",
        audioToSpeak = "哥哥喜欢练武术。"
    ),
    Exercise(
        id = "u173_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐在学舞蹈。",
        targetPinyin = "Jiějie zài xué wǔdǎo.",
        targetTranslation = "Kakak perempuan sedang belajar tarian.",
        sentenceWithBlank = "____ 在 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "舞蹈。:wǔdǎo.", "学:xué", "在:zài"),
        correctAnswer = "姐姐,舞蹈。",
        audioToSpeak = "姐姐在学舞蹈。"
    ),
    Exercise(
        id = "u173_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥喜欢练武术。",
        targetPinyin = "Gēge xǐhuan liàn wǔshù.",
        targetTranslation = "Kakak laki-laki suka berlatih bela diri.",
        sentenceWithBlank = "____ 喜欢 练 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "武术。:wǔshù.", "练:liàn", "喜欢:xǐhuan"),
        correctAnswer = "哥哥,武术。",
        audioToSpeak = "哥哥喜欢练武术。"
    ),
    Exercise(
        id = "u173_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞台",
        targetPinyin = "wǔtái",
        targetTranslation = "Panggung",
        correctAnswer = "Panggung",
        audioToSpeak = "舞台",
        pictureOptions = listOf(
            PictureOption("u173_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s4_p1_opt1_1", "Panggung", "", R.drawable.art_etq_gift, true),
            PictureOption("u173_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u173_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        targetTranslation = "Tarian",
        correctAnswer = "Tarian",
        audioToSpeak = "舞蹈",
        pictureOptions = listOf(
            PictureOption("u173_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s4_p1_opt2_1", "Tarian", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u173_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u173_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "武术",
        targetPinyin = "wǔshù",
        targetTranslation = "Seni bela diri",
        correctAnswer = "Seni bela diri",
        audioToSpeak = "武术",
        pictureOptions = listOf(
            PictureOption("u173_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s4_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s4_p1_q3_pc1_opt2", "Seni bela diri", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u173_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s4_p1_m3_1", "舞台", "wǔtái", "Panggung"),
            MatchPairItem("u173_s4_p1_m3_2", "舞蹈", "wǔdǎo", "Tarian"),
            MatchPairItem("u173_s4_p1_m3_3", "武术", "wǔshù", "Seni bela diri")
        )
    ),

    Exercise(
        id = "u173_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panggung",
        sentenceWithBlank = "舞台 (________)",
        targetHanzi = "舞台",
        targetPinyin = "wǔtái",
        correctAnswer = "wutai",
        keyboardKeys = listOf("w", "u", "t", "a", "i", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "舞台"
    ),

    Exercise(
        id = "u173_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tarian",
        sentenceWithBlank = "舞蹈 (________)",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        correctAnswer = "wudao",
        keyboardKeys = listOf("w", "u", "d", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "舞蹈"
    ),

    Exercise(
        id = "u173_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 在 学 舞蹈。",
        targetPinyin = "Jiějie zài xué wǔdǎo.",
        targetTranslation = "Kakak perempuan sedang belajar tarian.",
        correctAnswer = "Kakak perempuan sedang belajar tarian.",
        audioToSpeak = "姐姐在学舞蹈。",
        options = listOf(
            "Kakak perempuan sedang belajar tarian.",
            "Pertunjukan drama ini sangat bagus.",
            "Dia sangat suka menonton drama Tiongkok.",
            "Malam ini gedung teater penuh terisi penonton."
        )
    ),

    Exercise(
        id = "u173_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 喜欢 练 武术。",
        targetPinyin = "Gēge xǐhuan liàn wǔshù.",
        targetTranslation = "Kakak laki-laki suka berlatih bela diri.",
        correctAnswer = "Kakak laki-laki suka berlatih bela diri.",
        illustrationRes = 0,
        audioToSpeak = "哥哥喜欢练武术。",
        options = listOf(
            "Kakak laki-laki suka berlatih bela diri.",
            "Banyak orang asing menyukai seni bela diri Tiongkok.",
            "Film ini sangat menyentuh.",
            "Dia bekerja di stasiun televisi."
        )
    ),

    Exercise(
        id = "u173_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan sedang belajar tarian.",
        targetHanzi = "姐姐 在 学 舞蹈。",
        targetPinyin = "Jiějie zài xué wǔdǎo.",
        wordChips = listOf("姐姐:Jiějie", "学:xué", "舞蹈。:wǔdǎo.", "在:zài"),
        correctAnswer = "姐姐,在,学,舞蹈。",
        illustrationRes = 0,
        audioToSpeak = "姐姐在学舞蹈。"
    ),

    Exercise(
        id = "u173_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki suka berlatih bela diri.",
        targetHanzi = "哥哥 喜欢 练 武术。",
        targetPinyin = "Gēge xǐhuan liàn wǔshù.",
        wordChips = listOf("武术。:wǔshù.", "哥哥:Gēge", "练:liàn", "喜欢:xǐhuan"),
        correctAnswer = "哥哥,喜欢,练,武术。",
        audioToSpeak = "哥哥喜欢练武术。"
    )
)

val bab173Stage4Part2Exercises = listOf(
    Exercise(
        id = "u173_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        targetTranslation = "Tarian",
        correctAnswer = "Tarian",
        audioToSpeak = "舞蹈",
        pictureOptions = listOf(
            PictureOption("u173_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u173_s4_p2_opt1_1", "Tarian", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u173_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u173_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "武术",
        targetPinyin = "wǔshù",
        targetTranslation = "Seni bela diri",
        correctAnswer = "Seni bela diri",
        audioToSpeak = "武术",
        pictureOptions = listOf(
            PictureOption("u173_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s4_p2_opt2_1", "Seni bela diri", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u173_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞台",
        targetPinyin = "wǔtái",
        targetTranslation = "Panggung",
        correctAnswer = "Panggung",
        audioToSpeak = "舞台",
        pictureOptions = listOf(
            PictureOption("u173_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s4_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s4_p2_q3_pc1_opt4", "Panggung", "", R.drawable.art_etq_gift, true),
            PictureOption("u173_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u173_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s4_p2_m3_1", "舞台", "wǔtái", "Panggung"),
            MatchPairItem("u173_s4_p2_m3_2", "舞蹈", "wǔdǎo", "Tarian"),
            MatchPairItem("u173_s4_p2_m3_3", "武术", "wǔshù", "Seni bela diri")
        )
    ),

    Exercise(
        id = "u173_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tarian",
        sentenceWithBlank = "舞蹈 (________)",
        targetHanzi = "舞蹈",
        targetPinyin = "wǔdǎo",
        correctAnswer = "wudao",
        keyboardKeys = listOf("w", "u", "d", "a", "o", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "舞蹈"
    ),

    Exercise(
        id = "u173_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seni bela diri",
        sentenceWithBlank = "武术 (________)",
        targetHanzi = "武术",
        targetPinyin = "wǔshù",
        correctAnswer = "wushu",
        keyboardKeys = listOf("w", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "武术"
    ),

    Exercise(
        id = "u173_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 舞台上 跳 得 真好。",
        targetPinyin = "Tā zài wǔtáishàng tiào de zhēnhǎo.",
        targetTranslation = "Dia menari dengan sangat bagus di atas panggung.",
        correctAnswer = "Dia menari dengan sangat bagus di atas panggung.",
        audioToSpeak = "她在舞台上跳得真好。",
        options = listOf(
            "Dia menari dengan sangat bagus di atas panggung.",
            "Dia sangat suka menonton drama Tiongkok.",
            "Malam ini gedung teater penuh terisi penonton.",
            "Kakak perempuan sedang belajar tarian."
        )
    ),

    Exercise(
        id = "u173_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 外国人 喜欢 中国 武术。",
        targetPinyin = "Hěnduō wàiguórén xǐhuan Zhōngguó wǔshù.",
        targetTranslation = "Banyak orang asing menyukai seni bela diri Tiongkok.",
        correctAnswer = "Banyak orang asing menyukai seni bela diri Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "很多外国人喜欢中国武术。",
        options = listOf(
            "Banyak orang asing menyukai seni bela diri Tiongkok.",
            "Film ini sangat menyentuh.",
            "Dia bekerja di stasiun televisi.",
            "Saya sangat suka menonton karya film dan televisi sejarah."
        )
    ),

    Exercise(
        id = "u173_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menari dengan sangat bagus di atas panggung.",
        targetHanzi = "她 在 舞台上 跳 得 真好。",
        targetPinyin = "Tā zài wǔtáishàng tiào de zhēnhǎo.",
        wordChips = listOf("在:zài", "得:de", "她:Tā", "跳:tiào", "真好。:zhēnhǎo.", "舞台上:wǔtáishàng"),
        correctAnswer = "她,在,舞台上,跳,得,真好。",
        illustrationRes = 0,
        audioToSpeak = "她在舞台上跳得真好。"
    ),

    Exercise(
        id = "u173_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang asing menyukai seni bela diri Tiongkok.",
        targetHanzi = "很多 外国人 喜欢 中国 武术。",
        targetPinyin = "Hěnduō wàiguórén xǐhuan Zhōngguó wǔshù.",
        wordChips = listOf("外国人:wàiguórén", "喜欢:xǐhuan", "中国:Zhōngguó", "很多:Hěnduō", "武术。:wǔshù."),
        correctAnswer = "很多,外国人,喜欢,中国,武术。",
        audioToSpeak = "很多外国人喜欢中国武术。"
    )
)
