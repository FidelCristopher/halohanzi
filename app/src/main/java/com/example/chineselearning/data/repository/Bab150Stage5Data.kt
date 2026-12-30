package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage5Part1Exercises = listOf(
    Exercise(
        id = "u150_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他发表了演讲。",
        targetPinyin = "Tā fābiǎo le yǎnjiǎng.",
        targetTranslation = "Dia menyampaikan pidato.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "了:le", "发表:fābiǎo", "演讲。:yǎnjiǎng."),
        correctAnswer = "他,发表,了,演讲。",
        audioToSpeak = "他发表了演讲。"
    ),
    Exercise(
        id = "u150_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "官方发布了通知。",
        targetPinyin = "Guānfāng fābù le tōngzhī.",
        targetTranslation = "Pihak resmi merilis pengumuman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("发布:fābù", "通知。:tōngzhī.", "了:le", "官方:Guānfāng"),
        correctAnswer = "官方,发布,了,通知。",
        audioToSpeak = "官方发布了通知。"
    ),
    Exercise(
        id = "u150_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他发表了演讲。",
        targetPinyin = "Tā fābiǎo le yǎnjiǎng.",
        targetTranslation = "Dia menyampaikan pidato.",
        sentenceWithBlank = "____ 发表 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "演讲。:yǎnjiǎng.", "了:le", "发表:fābiǎo"),
        correctAnswer = "他,演讲。",
        audioToSpeak = "他发表了演讲。"
    ),
    Exercise(
        id = "u150_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "官方发布了通知。",
        targetPinyin = "Guānfāng fābù le tōngzhī.",
        targetTranslation = "Pihak resmi merilis pengumuman.",
        sentenceWithBlank = "____ 发布 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("官方:Guānfāng", "通知。:tōngzhī.", "发布:fābù", "了:le"),
        correctAnswer = "官方,通知。",
        audioToSpeak = "官方发布了通知。"
    ),
    Exercise(
        id = "u150_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发表",
        targetPinyin = "fābiǎo",
        targetTranslation = "Menerbitkan / mengemukakan",
        correctAnswer = "Menerbitkan / mengemukakan",
        audioToSpeak = "发表",
        pictureOptions = listOf(
            PictureOption("u150_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u150_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s5_p1_opt1_1", "Menerbitkan / mengemukakan", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u150_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        targetTranslation = "Merilis / mengumumkan",
        correctAnswer = "Merilis / mengumumkan",
        audioToSpeak = "发布",
        pictureOptions = listOf(
            PictureOption("u150_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u150_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u150_s5_p1_opt2_1", "Merilis / mengumumkan", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u150_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u150_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "访问",
        targetPinyin = "fǎngwèn",
        targetTranslation = "Mengunjungi / wawancara",
        correctAnswer = "Mengunjungi / wawancara",
        audioToSpeak = "访问",
        pictureOptions = listOf(
            PictureOption("u150_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s5_p1_q3_pc1_opt4", "Mengunjungi / wawancara", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u150_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s5_p1_m3_1", "发表", "fābiǎo", "Menerbitkan / mengemukakan"),
            MatchPairItem("u150_s5_p1_m3_2", "发布", "fābù", "Merilis / mengumumkan"),
            MatchPairItem("u150_s5_p1_m3_3", "访问", "fǎngwèn", "Mengunjungi / wawancara")
        )
    ),

    Exercise(
        id = "u150_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerbitkan / mengemukakan",
        sentenceWithBlank = "发表 (________)",
        targetHanzi = "发表",
        targetPinyin = "fābiǎo",
        correctAnswer = "fabiao",
        keyboardKeys = listOf("f", "a", "b", "i", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "发表"
    ),

    Exercise(
        id = "u150_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merilis / mengumumkan",
        sentenceWithBlank = "发布 (________)",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        correctAnswer = "fabu",
        keyboardKeys = listOf("f", "a", "b", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "发布"
    ),

    Exercise(
        id = "u150_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 发表 了 演讲。",
        targetPinyin = "Tā fābiǎo le yǎnjiǎng.",
        targetTranslation = "Dia menyampaikan pidato.",
        correctAnswer = "Dia menyampaikan pidato.",
        audioToSpeak = "他发表了演讲。",
        options = listOf(
            "Dia menyampaikan pidato.",
            "Saat menghadapi masalah harus tenang berpikir.",
            "Saya sangat merindukan keluarga.",
            "Di sini boleh duduk sesuka hati."
        )
    ),

    Exercise(
        id = "u150_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "官方 发布 了 通知。",
        targetPinyin = "Guānfāng fābù le tōngzhī.",
        targetTranslation = "Pihak resmi merilis pengumuman.",
        correctAnswer = "Pihak resmi merilis pengumuman.",
        illustrationRes = 0,
        audioToSpeak = "官方发布了通知。",
        options = listOf(
            "Pihak resmi merilis pengumuman.",
            "Selamat datang mengunjungi situs web kami.",
            "Dia menerbitkan artikel di majalah.",
            "Kalau ada pertanyaan boleh diajukan."
        )
    ),

    Exercise(
        id = "u150_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyampaikan pidato.",
        targetHanzi = "他 发表 了 演讲。",
        targetPinyin = "Tā fābiǎo le yǎnjiǎng.",
        wordChips = listOf("他:Tā", "了:le", "发表:fābiǎo", "演讲。:yǎnjiǎng."),
        correctAnswer = "他,发表,了,演讲。",
        illustrationRes = 0,
        audioToSpeak = "他发表了演讲。"
    ),

    Exercise(
        id = "u150_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pihak resmi merilis pengumuman.",
        targetHanzi = "官方 发布 了 通知。",
        targetPinyin = "Guānfāng fābù le tōngzhī.",
        wordChips = listOf("发布:fābù", "通知。:tōngzhī.", "了:le", "官方:Guānfāng"),
        correctAnswer = "官方,发布,了,通知。",
        audioToSpeak = "官方发布了通知。"
    )
)

val bab150Stage5Part2Exercises = listOf(
    Exercise(
        id = "u150_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        targetTranslation = "Merilis / mengumumkan",
        correctAnswer = "Merilis / mengumumkan",
        audioToSpeak = "发布",
        pictureOptions = listOf(
            PictureOption("u150_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u150_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u150_s5_p2_opt1_1", "Merilis / mengumumkan", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u150_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u150_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "访问",
        targetPinyin = "fǎngwèn",
        targetTranslation = "Mengunjungi / wawancara",
        correctAnswer = "Mengunjungi / wawancara",
        audioToSpeak = "访问",
        pictureOptions = listOf(
            PictureOption("u150_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u150_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s5_p2_opt2_1", "Mengunjungi / wawancara", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u150_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发表",
        targetPinyin = "fābiǎo",
        targetTranslation = "Menerbitkan / mengemukakan",
        correctAnswer = "Menerbitkan / mengemukakan",
        audioToSpeak = "发表",
        pictureOptions = listOf(
            PictureOption("u150_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u150_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s5_p2_q3_pc1_opt2", "Menerbitkan / mengemukakan", "", R.drawable.art_time_clock, true),
            PictureOption("u150_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u150_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s5_p2_m3_1", "发表", "fābiǎo", "Menerbitkan / mengemukakan"),
            MatchPairItem("u150_s5_p2_m3_2", "发布", "fābù", "Merilis / mengumumkan"),
            MatchPairItem("u150_s5_p2_m3_3", "访问", "fǎngwèn", "Mengunjungi / wawancara")
        )
    ),

    Exercise(
        id = "u150_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merilis / mengumumkan",
        sentenceWithBlank = "发布 (________)",
        targetHanzi = "发布",
        targetPinyin = "fābù",
        correctAnswer = "fabu",
        keyboardKeys = listOf("f", "a", "b", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "发布"
    ),

    Exercise(
        id = "u150_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengunjungi / wawancara",
        sentenceWithBlank = "访问 (________)",
        targetHanzi = "访问",
        targetPinyin = "fǎngwèn",
        correctAnswer = "fangwen",
        keyboardKeys = listOf("f", "a", "n", "g", "w", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "访问"
    ),

    Exercise(
        id = "u150_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 大家 访问 我们 的 网站。",
        targetPinyin = "Huānyíng dàjiā fǎngwèn wǒmen de wǎngzhàn.",
        targetTranslation = "Selamat datang mengunjungi situs web kami.",
        correctAnswer = "Selamat datang mengunjungi situs web kami.",
        audioToSpeak = "欢迎大家访问我们的网站。",
        options = listOf(
            "Selamat datang mengunjungi situs web kami.",
            "Saya sangat merindukan keluarga.",
            "Di sini boleh duduk sesuka hati.",
            "Hasilnya lebih baik dari yang saya bayangkan."
        )
    ),

    Exercise(
        id = "u150_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她在 杂志 上 发表 了 文章。",
        targetPinyin = "Tāzài zázhì shàng fābiǎo le wénzhāng.",
        targetTranslation = "Dia menerbitkan artikel di majalah.",
        correctAnswer = "Dia menerbitkan artikel di majalah.",
        illustrationRes = 0,
        audioToSpeak = "她在杂志上发表了文章。",
        options = listOf(
            "Dia menerbitkan artikel di majalah.",
            "Selamat datang mengunjungi situs web kami.",
            "Kalau ada pertanyaan boleh diajukan.",
            "Tolong isi kuesioner ini."
        )
    ),

    Exercise(
        id = "u150_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang mengunjungi situs web kami.",
        targetHanzi = "欢迎 大家 访问 我们 的 网站。",
        targetPinyin = "Huānyíng dàjiā fǎngwèn wǒmen de wǎngzhàn.",
        wordChips = listOf("欢迎:Huānyíng", "访问:fǎngwèn", "大家:dàjiā", "我们:wǒmen", "网站。:wǎngzhàn.", "的:de"),
        correctAnswer = "欢迎,大家,访问,我们,的,网站。",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家访问我们的网站。"
    ),

    Exercise(
        id = "u150_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menerbitkan artikel di majalah.",
        targetHanzi = "她在 杂志 上 发表 了 文章。",
        targetPinyin = "Tāzài zázhì shàng fābiǎo le wénzhāng.",
        wordChips = listOf("上:shàng", "她在:Tāzài", "发表:fābiǎo", "杂志:zázhì", "文章。:wénzhāng.", "了:le"),
        correctAnswer = "她在,杂志,上,发表,了,文章。",
        audioToSpeak = "她在杂志上发表了文章。"
    )
)
