package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage2Part1Exercises = listOf(
    Exercise(
        id = "u166_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很想故乡。",
        targetPinyin = "Wǒ hěn xiǎng gùxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("想:xiǎng", "很:hěn", "故乡。:gùxiāng.", "我:Wǒ"),
        correctAnswer = "我,很,想,故乡。",
        audioToSpeak = "我很想故乡。"
    ),
    Exercise(
        id = "u166_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个社区很安静。",
        targetPinyin = "Zhège shèqū hěn ānjìng.",
        targetTranslation = "Lingkungan komunitas ini sangat tenang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "社区:shèqū", "这个:Zhège", "安静。:ānjìng."),
        correctAnswer = "这个,社区,很,安静。",
        audioToSpeak = "这个社区很安静。"
    ),
    Exercise(
        id = "u166_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很想故乡。",
        targetPinyin = "Wǒ hěn xiǎng gùxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        sentenceWithBlank = "____ 很 想 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "故乡。:gùxiāng.", "想:xiǎng", "很:hěn"),
        correctAnswer = "我,故乡。",
        audioToSpeak = "我很想故乡。"
    ),
    Exercise(
        id = "u166_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个社区很安静。",
        targetPinyin = "Zhège shèqū hěn ānjìng.",
        targetTranslation = "Lingkungan komunitas ini sangat tenang.",
        sentenceWithBlank = "____ 社区 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "安静。:ānjìng.", "很:hěn", "社区:shèqū"),
        correctAnswer = "这个,安静。",
        audioToSpeak = "这个社区很安静。"
    ),
    Exercise(
        id = "u166_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故乡",
        targetPinyin = "gùxiāng",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "故乡",
        pictureOptions = listOf(
            PictureOption("u166_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u166_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s2_p1_opt1_1", "Kampung halaman", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u166_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        targetTranslation = "Komunitas / lingkungan",
        correctAnswer = "Komunitas / lingkungan",
        audioToSpeak = "社区",
        pictureOptions = listOf(
            PictureOption("u166_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u166_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u166_s2_p1_opt2_1", "Komunitas / lingkungan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u166_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区域",
        targetPinyin = "qūyù",
        targetTranslation = "Wilayah / zona",
        correctAnswer = "Wilayah / zona",
        audioToSpeak = "区域",
        pictureOptions = listOf(
            PictureOption("u166_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s2_p1_q3_pc1_opt1", "Wilayah / zona", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u166_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u166_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s2_p1_m3_1", "故乡", "gùxiāng", "Kampung halaman"),
            MatchPairItem("u166_s2_p1_m3_2", "社区", "shèqū", "Komunitas / lingkungan"),
            MatchPairItem("u166_s2_p1_m3_3", "区域", "qūyù", "Wilayah / zona")
        )
    ),

    Exercise(
        id = "u166_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kampung halaman",
        sentenceWithBlank = "故乡 (________)",
        targetHanzi = "故乡",
        targetPinyin = "gùxiāng",
        correctAnswer = "guxiang",
        keyboardKeys = listOf("g", "u", "x", "i", "a", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "故乡"
    ),

    Exercise(
        id = "u166_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komunitas / lingkungan",
        sentenceWithBlank = "社区 (________)",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        correctAnswer = "shequ",
        keyboardKeys = listOf("s", "h", "e", "q", "u", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "社区"
    ),

    Exercise(
        id = "u166_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 想 故乡。",
        targetPinyin = "Wǒ hěn xiǎng gùxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        correctAnswer = "Saya sangat merindukan kampung halaman.",
        audioToSpeak = "我很想故乡。",
        options = listOf(
            "Saya sangat merindukan kampung halaman.",
            "Ini adalah zona kerja kami.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Di sini telah dibangun sekolah."
        )
    ),

    Exercise(
        id = "u166_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 社区 很 安静。",
        targetPinyin = "Zhège shèqū hěn ānjìng.",
        targetTranslation = "Lingkungan komunitas ini sangat tenang.",
        correctAnswer = "Lingkungan komunitas ini sangat tenang.",
        illustrationRes = 0,
        audioToSpeak = "这个社区很安静。",
        options = listOf(
            "Lingkungan komunitas ini sangat tenang.",
            "Mereka telah mendirikan perusahaan.",
            "Semua orang bersama-sama membangun rumah yang indah.",
            "Di sini tahun depan akan dibangun taman baru."
        )
    ),

    Exercise(
        id = "u166_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        targetHanzi = "我 很 想 故乡。",
        targetPinyin = "Wǒ hěn xiǎng gùxiāng.",
        wordChips = listOf("想:xiǎng", "很:hěn", "故乡。:gùxiāng.", "我:Wǒ"),
        correctAnswer = "我,很,想,故乡。",
        illustrationRes = 0,
        audioToSpeak = "我很想故乡。"
    ),

    Exercise(
        id = "u166_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkungan komunitas ini sangat tenang.",
        targetHanzi = "这个 社区 很 安静。",
        targetPinyin = "Zhège shèqū hěn ānjìng.",
        wordChips = listOf("很:hěn", "社区:shèqū", "这个:Zhège", "安静。:ānjìng."),
        correctAnswer = "这个,社区,很,安静。",
        audioToSpeak = "这个社区很安静。"
    )
)

val bab166Stage2Part2Exercises = listOf(
    Exercise(
        id = "u166_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        targetTranslation = "Komunitas / lingkungan",
        correctAnswer = "Komunitas / lingkungan",
        audioToSpeak = "社区",
        pictureOptions = listOf(
            PictureOption("u166_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s2_p2_opt1_1", "Komunitas / lingkungan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u166_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区域",
        targetPinyin = "qūyù",
        targetTranslation = "Wilayah / zona",
        correctAnswer = "Wilayah / zona",
        audioToSpeak = "区域",
        pictureOptions = listOf(
            PictureOption("u166_s2_p2_opt2_1", "Wilayah / zona", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u166_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u166_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故乡",
        targetPinyin = "gùxiāng",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "故乡",
        pictureOptions = listOf(
            PictureOption("u166_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s2_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u166_s2_p2_q3_pc1_opt2", "Kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u166_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s2_p2_m3_1", "故乡", "gùxiāng", "Kampung halaman"),
            MatchPairItem("u166_s2_p2_m3_2", "社区", "shèqū", "Komunitas / lingkungan"),
            MatchPairItem("u166_s2_p2_m3_3", "区域", "qūyù", "Wilayah / zona")
        )
    ),

    Exercise(
        id = "u166_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komunitas / lingkungan",
        sentenceWithBlank = "社区 (________)",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        correctAnswer = "shequ",
        keyboardKeys = listOf("s", "h", "e", "q", "u", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "社区"
    ),

    Exercise(
        id = "u166_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wilayah / zona",
        sentenceWithBlank = "区域 (________)",
        targetHanzi = "区域",
        targetPinyin = "qūyù",
        correctAnswer = "quyu",
        keyboardKeys = listOf("q", "u", "y", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "区域"
    ),

    Exercise(
        id = "u166_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我们 的 工作 区域。",
        targetPinyin = "Zhè shì wǒmen de gōngzuò qūyù.",
        targetTranslation = "Ini adalah zona kerja kami.",
        correctAnswer = "Ini adalah zona kerja kami.",
        audioToSpeak = "这是我们的工作区域。",
        options = listOf(
            "Ini adalah zona kerja kami.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Di sini telah dibangun sekolah.",
            "Mereka telah mendirikan perusahaan."
        )
    ),

    Exercise(
        id = "u166_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每年 春节 我 都 回 故乡。",
        targetPinyin = "Měinián Chūnjié wǒ dōu huí gùxiāng.",
        targetTranslation = "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
        correctAnswer = "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
        illustrationRes = 0,
        audioToSpeak = "每年春节我都回故乡。",
        options = listOf(
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Semua orang bersama-sama membangun rumah yang indah.",
            "Di sini tahun depan akan dibangun taman baru.",
            "Gedung bertingkat ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u166_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah zona kerja kami.",
        targetHanzi = "这 是 我们 的 工作 区域。",
        targetPinyin = "Zhè shì wǒmen de gōngzuò qūyù.",
        wordChips = listOf("是:shì", "这:Zhè", "区域。:qūyù.", "工作:gōngzuò", "我们:wǒmen", "的:de"),
        correctAnswer = "这,是,我们,的,工作,区域。",
        illustrationRes = 0,
        audioToSpeak = "这是我们的工作区域。"
    ),

    Exercise(
        id = "u166_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
        targetHanzi = "每年 春节 我 都 回 故乡。",
        targetPinyin = "Měinián Chūnjié wǒ dōu huí gùxiāng.",
        wordChips = listOf("每年:Měinián", "都:dōu", "回:huí", "春节:Chūnjié", "故乡。:gùxiāng.", "我:wǒ"),
        correctAnswer = "每年,春节,我,都,回,故乡。",
        audioToSpeak = "每年春节我都回故乡。"
    )
)
