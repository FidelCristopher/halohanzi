package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage5Part1Exercises = listOf(
    Exercise(
        id = "u145_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是彩色照片。",
        targetPinyin = "Zhè shì cǎisè zhàopiàn.",
        targetTranslation = "Ini adalah foto berwarna.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "这:Zhè", "照片。:zhàopiàn.", "彩色:cǎisè"),
        correctAnswer = "这,是,彩色,照片。",
        audioToSpeak = "这是彩色照片。"
    ),
    Exercise(
        id = "u145_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他非常迷足球。",
        targetPinyin = "Tā fēicháng mí zúqiú.",
        targetTranslation = "Dia sangat menggemari sepak bola.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "迷:mí", "非常:fēicháng", "足球。:zúqiú."),
        correctAnswer = "他,非常,迷,足球。",
        audioToSpeak = "他非常迷足球。"
    ),
    Exercise(
        id = "u145_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是彩色照片。",
        targetPinyin = "Zhè shì cǎisè zhàopiàn.",
        targetTranslation = "Ini adalah foto berwarna.",
        sentenceWithBlank = "____ 是 彩色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "照片。:zhàopiàn.", "是:shì", "彩色:cǎisè"),
        correctAnswer = "这,照片。",
        audioToSpeak = "这是彩色照片。"
    ),
    Exercise(
        id = "u145_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他非常迷足球。",
        targetPinyin = "Tā fēicháng mí zúqiú.",
        targetTranslation = "Dia sangat menggemari sepak bola.",
        sentenceWithBlank = "____ 非常 迷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "足球。:zúqiú.", "迷:mí", "非常:fēicháng"),
        correctAnswer = "他,足球。",
        audioToSpeak = "他非常迷足球。"
    ),
    Exercise(
        id = "u145_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩色",
        targetPinyin = "cǎisè",
        targetTranslation = "berwarna-warni",
        correctAnswer = "berwarna-warni",
        audioToSpeak = "彩色",
        pictureOptions = listOf(
            PictureOption("u145_s5_p1_opt1_1", "berwarna-warni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u145_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u145_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        targetTranslation = "warna, nuansa warna",
        correctAnswer = "warna, nuansa warna",
        audioToSpeak = "色彩",
        pictureOptions = listOf(
            PictureOption("u145_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u145_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s5_p1_opt2_1", "warna, nuansa warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u145_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷",
        targetPinyin = "mí",
        targetTranslation = "terpesona, gemar sekali",
        correctAnswer = "terpesona, gemar sekali",
        audioToSpeak = "迷",
        pictureOptions = listOf(
            PictureOption("u145_s5_p1_q3_pc1_opt4", "terpesona, gemar sekali", "", R.drawable.art_weather_snow, true),
            PictureOption("u145_s5_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u145_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s5_p1_m3_1", "彩色", "cǎisè", "berwarna-warni"),
            MatchPairItem("u145_s5_p1_m3_2", "色彩", "sècǎi", "warna, nuansa warna"),
            MatchPairItem("u145_s5_p1_m3_3", "迷", "mí", "terpesona, gemar sekali")
        )
    ),

    Exercise(
        id = "u145_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwarna-warni",
        sentenceWithBlank = "彩色 (________)",
        targetHanzi = "彩色",
        targetPinyin = "cǎisè",
        correctAnswer = "caise",
        keyboardKeys = listOf("c", "a", "i", "s", "e", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "彩色"
    ),

    Exercise(
        id = "u145_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna, nuansa warna",
        sentenceWithBlank = "色彩 (________)",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        correctAnswer = "secai",
        keyboardKeys = listOf("s", "e", "c", "a", "i", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "色彩"
    ),

    Exercise(
        id = "u145_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 彩色 照片。",
        targetPinyin = "Zhè shì cǎisè zhàopiàn.",
        targetTranslation = "Ini adalah foto berwarna.",
        correctAnswer = "Ini adalah foto berwarna.",
        audioToSpeak = "这是彩色照片。",
        options = listOf(
            "Ini adalah foto berwarna.",
            "Makan timun dingin di musim panas sangat segar.",
            "Di atas meja ada debu.",
            "Rona wajahmu hari ini kurang baik."
        )
    ),

    Exercise(
        id = "u145_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 迷 足球。",
        targetPinyin = "Tā fēicháng mí zúqiú.",
        targetTranslation = "Dia sangat menggemari sepak bola.",
        correctAnswer = "Dia sangat menggemari sepak bola.",
        illustrationRes = 0,
        audioToSpeak = "他非常迷足球。",
        options = listOf(
            "Dia sangat menggemari sepak bola.",
            "Nuansa warna lukisan ini sangat kaya.",
            "Adik perempuan menggambar dengan pensil warna.",
            "Di luar ada suara bunyi."
        )
    ),

    Exercise(
        id = "u145_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah foto berwarna.",
        targetHanzi = "这 是 彩色 照片。",
        targetPinyin = "Zhè shì cǎisè zhàopiàn.",
        wordChips = listOf("是:shì", "这:Zhè", "照片。:zhàopiàn.", "彩色:cǎisè"),
        correctAnswer = "这,是,彩色,照片。",
        illustrationRes = 0,
        audioToSpeak = "这是彩色照片。"
    ),

    Exercise(
        id = "u145_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat menggemari sepak bola.",
        targetHanzi = "他 非常 迷 足球。",
        targetPinyin = "Tā fēicháng mí zúqiú.",
        wordChips = listOf("他:Tā", "迷:mí", "非常:fēicháng", "足球。:zúqiú."),
        correctAnswer = "他,非常,迷,足球。",
        audioToSpeak = "他非常迷足球。"
    )
)

val bab145Stage5Part2Exercises = listOf(
    Exercise(
        id = "u145_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        targetTranslation = "warna, nuansa warna",
        correctAnswer = "warna, nuansa warna",
        audioToSpeak = "色彩",
        pictureOptions = listOf(
            PictureOption("u145_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u145_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s5_p2_opt1_1", "warna, nuansa warna", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u145_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷",
        targetPinyin = "mí",
        targetTranslation = "terpesona, gemar sekali",
        correctAnswer = "terpesona, gemar sekali",
        audioToSpeak = "迷",
        pictureOptions = listOf(
            PictureOption("u145_s5_p2_opt2_1", "terpesona, gemar sekali", "", R.drawable.art_weather_snow, true),
            PictureOption("u145_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u145_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩色",
        targetPinyin = "cǎisè",
        targetTranslation = "berwarna-warni",
        correctAnswer = "berwarna-warni",
        audioToSpeak = "彩色",
        pictureOptions = listOf(
            PictureOption("u145_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s5_p2_q3_pc1_opt3", "berwarna-warni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u145_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s5_p2_m3_1", "彩色", "cǎisè", "berwarna-warni"),
            MatchPairItem("u145_s5_p2_m3_2", "色彩", "sècǎi", "warna, nuansa warna"),
            MatchPairItem("u145_s5_p2_m3_3", "迷", "mí", "terpesona, gemar sekali")
        )
    ),

    Exercise(
        id = "u145_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna, nuansa warna",
        sentenceWithBlank = "色彩 (________)",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        correctAnswer = "secai",
        keyboardKeys = listOf("s", "e", "c", "a", "i", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "色彩"
    ),

    Exercise(
        id = "u145_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpesona, gemar sekali",
        sentenceWithBlank = "迷 (________)",
        targetHanzi = "迷",
        targetPinyin = "mí",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "迷"
    ),

    Exercise(
        id = "u145_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这幅 画 的 色彩 很 丰富。",
        targetPinyin = "Zhèfú huà de sècǎi hěn fēngfù.",
        targetTranslation = "Nuansa warna lukisan ini sangat kaya.",
        correctAnswer = "Nuansa warna lukisan ini sangat kaya.",
        audioToSpeak = "这幅画的色彩很丰富。",
        options = listOf(
            "Nuansa warna lukisan ini sangat kaya.",
            "Di atas meja ada debu.",
            "Rona wajahmu hari ini kurang baik.",
            "Dia suka memakai jaket berwarna abu-abu."
        )
    ),

    Exercise(
        id = "u145_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 用 彩色 铅笔 画 画。",
        targetPinyin = "Mèimei yòng cǎisè qiānbǐ huà huà.",
        targetTranslation = "Adik perempuan menggambar dengan pensil warna.",
        correctAnswer = "Adik perempuan menggambar dengan pensil warna.",
        illustrationRes = 0,
        audioToSpeak = "妹妹用彩色铅笔画画。",
        options = listOf(
            "Adik perempuan menggambar dengan pensil warna.",
            "Nuansa warna lukisan ini sangat kaya.",
            "Di luar ada suara bunyi.",
            "Di sini terlalu berisik."
        )
    ),

    Exercise(
        id = "u145_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nuansa warna lukisan ini sangat kaya.",
        targetHanzi = "这幅 画 的 色彩 很 丰富。",
        targetPinyin = "Zhèfú huà de sècǎi hěn fēngfù.",
        wordChips = listOf("色彩:sècǎi", "丰富。:fēngfù.", "的:de", "这幅:Zhèfú", "很:hěn", "画:huà"),
        correctAnswer = "这幅,画,的,色彩,很,丰富。",
        illustrationRes = 0,
        audioToSpeak = "这幅画的色彩很丰富。"
    ),

    Exercise(
        id = "u145_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan menggambar dengan pensil warna.",
        targetHanzi = "妹妹 用 彩色 铅笔 画 画。",
        targetPinyin = "Mèimei yòng cǎisè qiānbǐ huà huà.",
        wordChips = listOf("画:huà", "铅笔:qiānbǐ", "用:yòng", "彩色:cǎisè", "画。:huà.", "妹妹:Mèimei"),
        correctAnswer = "妹妹,用,彩色,铅笔,画,画。",
        audioToSpeak = "妹妹用彩色铅笔画画。"
    )
)
