package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage7Part1Exercises = listOf(
    Exercise(
        id = "u83_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张图片很好看。",
        targetPinyin = "Zhèzhāng túpiàn hěn hǎokàn.",
        targetTranslation = "Gambar ini sangat bagus.",
        dialogueSpeakerText = "爷爷喜欢喝白酒。",
        dialogueSpeakerPinyin = "Yéye xǐhuan hē báijiǔ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("图片:túpiàn", "好看。:hǎokàn.", "这张:Zhèzhāng", "很:hěn"),
        correctAnswer = "这张,图片,很,好看。",
        audioToSpeak = "这张图片很好看。"
    ),
    Exercise(
        id = "u83_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷喜欢喝白酒。",
        targetPinyin = "Yéye xǐhuan hē báijiǔ.",
        targetTranslation = "Kakek suka minum arak putih tradisional.",
        dialogueSpeakerText = "这张图片很好看。",
        dialogueSpeakerPinyin = "Zhèzhāng túpiàn hěn hǎokàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝:hē", "爷爷:Yéye", "白酒。:báijiǔ.", "喜欢:xǐhuan"),
        correctAnswer = "爷爷,喜欢,喝,白酒。",
        audioToSpeak = "爷爷喜欢喝白酒。"
    ),
    Exercise(
        id = "u83_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张图片很好看。",
        targetPinyin = "Zhèzhāng túpiàn hěn hǎokàn.",
        targetTranslation = "Gambar ini sangat bagus.",
        sentenceWithBlank = "____ 图片 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这张:Zhèzhāng", "好看。:hǎokàn.", "图片:túpiàn", "很:hěn"),
        correctAnswer = "这张,好看。",
        audioToSpeak = "这张图片很好看。"
    ),
    Exercise(
        id = "u83_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷喜欢喝白酒。",
        targetPinyin = "Yéye xǐhuan hē báijiǔ.",
        targetTranslation = "Kakek suka minum arak putih tradisional.",
        sentenceWithBlank = "____ 喜欢 喝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "白酒。:báijiǔ.", "喝:hē", "喜欢:xǐhuan"),
        correctAnswer = "爷爷,白酒。",
        audioToSpeak = "爷爷喜欢喝白酒。"
    ),
    Exercise(
        id = "u83_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图片",
        targetPinyin = "túpiàn",
        targetTranslation = "Gambar / foto",
        correctAnswer = "Gambar / foto",
        audioToSpeak = "图片",
        pictureOptions = listOf(
            PictureOption("u83_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s7_p1_opt1_1", "Gambar / foto", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u83_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        targetTranslation = "Arak putih tradisional",
        correctAnswer = "Arak putih tradisional",
        audioToSpeak = "白酒",
        pictureOptions = listOf(
            PictureOption("u83_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s7_p1_opt2_1", "Arak putih tradisional", "", R.drawable.art_hobby_painting, true),
            PictureOption("u83_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u83_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s7_p1_m3_1", "图片", "túpiàn", "Gambar / foto"),
            MatchPairItem("u83_s7_p1_m3_2", "白酒", "báijiǔ", "Arak putih tradisional")
        )
    ),

    Exercise(
        id = "u83_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gambar / foto",
        sentenceWithBlank = "图片 (________)",
        targetHanzi = "图片",
        targetPinyin = "túpiàn",
        correctAnswer = "tupian",
        keyboardKeys = listOf("t", "u", "p", "i", "a", "n", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "图片"
    ),

    Exercise(
        id = "u83_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Arak putih tradisional",
        sentenceWithBlank = "白酒 (________)",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        correctAnswer = "baijiu",
        keyboardKeys = listOf("b", "a", "i", "j", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "白酒"
    ),

    Exercise(
        id = "u83_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 图片 很 好看。",
        targetPinyin = "Zhèzhāng túpiàn hěn hǎokàn.",
        targetTranslation = "Gambar ini sangat bagus.",
        correctAnswer = "Gambar ini sangat bagus.",
        audioToSpeak = "这张图片很好看。",
        options = listOf(
            "Gambar ini sangat bagus.",
            "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
            "Kami pergi mengunjungi museum.",
            "Tolong bantu saya memotret."
        )
    ),

    Exercise(
        id = "u83_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 喜欢 喝 白酒。",
        targetPinyin = "Yéye xǐhuan hē báijiǔ.",
        targetTranslation = "Kakek suka minum arak putih tradisional.",
        correctAnswer = "Kakek suka minum arak putih tradisional.",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢喝白酒。",
        options = listOf(
            "Kakek suka minum arak putih tradisional.",
            "Ruang tamu rumah saya luas dan terang.",
            "Gambar ini sangat bagus.",
            "Tolong kirimkan gambar-gambar itu kepada saya."
        )
    ),

    Exercise(
        id = "u83_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gambar ini sangat bagus.",
        targetHanzi = "这张 图片 很 好看。",
        targetPinyin = "Zhèzhāng túpiàn hěn hǎokàn.",
        wordChips = listOf("图片:túpiàn", "好看。:hǎokàn.", "这张:Zhèzhāng", "很:hěn"),
        correctAnswer = "这张,图片,很,好看。",
        illustrationRes = 0,
        audioToSpeak = "这张图片很好看。"
    ),

    Exercise(
        id = "u83_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek suka minum arak putih tradisional.",
        targetHanzi = "爷爷 喜欢 喝 白酒。",
        targetPinyin = "Yéye xǐhuan hē báijiǔ.",
        wordChips = listOf("喝:hē", "爷爷:Yéye", "白酒。:báijiǔ.", "喜欢:xǐhuan"),
        correctAnswer = "爷爷,喜欢,喝,白酒。",
        audioToSpeak = "爷爷喜欢喝白酒。"
    )
)

val bab83Stage7Part2Exercises = listOf(
    Exercise(
        id = "u83_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        targetTranslation = "Arak putih tradisional",
        correctAnswer = "Arak putih tradisional",
        audioToSpeak = "白酒",
        pictureOptions = listOf(
            PictureOption("u83_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u83_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u83_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s7_p2_opt1_1", "Arak putih tradisional", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u83_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图片",
        targetPinyin = "túpiàn",
        targetTranslation = "Gambar / foto",
        correctAnswer = "Gambar / foto",
        audioToSpeak = "图片",
        pictureOptions = listOf(
            PictureOption("u83_s7_p2_q2_pc1_opt4", "Gambar / foto", "", R.drawable.art_digi_camera, true),
            PictureOption("u83_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u83_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s7_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u83_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s7_p2_m2_1", "图片", "túpiàn", "Gambar / foto"),
            MatchPairItem("u83_s7_p2_m2_2", "白酒", "báijiǔ", "Arak putih tradisional")
        )
    ),

    Exercise(
        id = "u83_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Arak putih tradisional",
        sentenceWithBlank = "白酒 (________)",
        targetHanzi = "白酒",
        targetPinyin = "báijiǔ",
        correctAnswer = "baijiu",
        keyboardKeys = listOf("b", "a", "i", "j", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "白酒"
    ),

    Exercise(
        id = "u83_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 那些 图片 发给 我。",
        targetPinyin = "Qǐng bǎ nàxiē túpiàn fāgěi wǒ.",
        targetTranslation = "Tolong kirimkan gambar-gambar itu kepada saya.",
        correctAnswer = "Tolong kirimkan gambar-gambar itu kepada saya.",
        audioToSpeak = "请把那些图片发给我。",
        options = listOf(
            "Tolong kirimkan gambar-gambar itu kepada saya.",
            "Kami pergi mengunjungi museum.",
            "Tolong bantu saya memotret.",
            "Semua orang bersama-sama menyaksikan pertandingan ini."
        )
    ),

    Exercise(
        id = "u83_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 的 白酒 味道 很 特别。",
        targetPinyin = "Zhōngguó de báijiǔ wèidào hěn tèbié.",
        targetTranslation = "Rasa arak putih tradisional Tiongkok sangat khas.",
        correctAnswer = "Rasa arak putih tradisional Tiongkok sangat khas.",
        illustrationRes = 0,
        audioToSpeak = "中国的白酒味道很特别。",
        options = listOf(
            "Rasa arak putih tradisional Tiongkok sangat khas.",
            "Gambar ini sangat bagus.",
            "Kakek suka minum arak putih tradisional.",
            "Tolong kirimkan gambar-gambar itu kepada saya."
        )
    ),

    Exercise(
        id = "u83_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kirimkan gambar-gambar itu kepada saya.",
        targetHanzi = "请 把 那些 图片 发给 我。",
        targetPinyin = "Qǐng bǎ nàxiē túpiàn fāgěi wǒ.",
        wordChips = listOf("发给:fāgěi", "我。:wǒ.", "请:Qǐng", "图片:túpiàn", "把:bǎ", "那些:nàxiē"),
        correctAnswer = "请,把,那些,图片,发给,我。",
        illustrationRes = 0,
        audioToSpeak = "请把那些图片发给我。"
    ),

    Exercise(
        id = "u83_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rasa arak putih tradisional Tiongkok sangat khas.",
        targetHanzi = "中国 的 白酒 味道 很 特别。",
        targetPinyin = "Zhōngguó de báijiǔ wèidào hěn tèbié.",
        wordChips = listOf("味道:wèidào", "的:de", "特别。:tèbié.", "很:hěn", "白酒:báijiǔ", "中国:Zhōngguó"),
        correctAnswer = "中国,的,白酒,味道,很,特别。",
        audioToSpeak = "中国的白酒味道很特别。"
    )
)
