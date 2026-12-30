package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage4Part1Exercises = listOf(
    Exercise(
        id = "u123_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里居民很热情。",
        targetPinyin = "Zhèlǐ jūmín hěn rèqíng.",
        targetTranslation = "Penduduk di sini sangat ramah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("居民:jūmín", "热情。:rèqíng.", "这里:Zhèlǐ", "很:hěn"),
        correctAnswer = "这里,居民,很,热情。",
        audioToSpeak = "这里居民很热情。"
    ),
    Exercise(
        id = "u123_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是医学专家。",
        targetPinyin = "Tā shì yīxué zhuānjiā.",
        targetTranslation = "Dia adalah pakar kedokteran.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("医学:yīxué", "他:Tā", "是:shì", "专家。:zhuānjiā."),
        correctAnswer = "他,是,医学,专家。",
        audioToSpeak = "他是医学专家。"
    ),
    Exercise(
        id = "u123_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里居民很热情。",
        targetPinyin = "Zhèlǐ jūmín hěn rèqíng.",
        targetTranslation = "Penduduk di sini sangat ramah.",
        sentenceWithBlank = "____ 居民 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "热情。:rèqíng.", "居民:jūmín", "很:hěn"),
        correctAnswer = "这里,热情。",
        audioToSpeak = "这里居民很热情。"
    ),
    Exercise(
        id = "u123_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是医学专家。",
        targetPinyin = "Tā shì yīxué zhuānjiā.",
        targetTranslation = "Dia adalah pakar kedokteran.",
        sentenceWithBlank = "____ 是 医学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "专家。:zhuānjiā.", "医学:yīxué", "是:shì"),
        correctAnswer = "他,专家。",
        audioToSpeak = "他是医学专家。"
    ),
    Exercise(
        id = "u123_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居民",
        targetPinyin = "jūmín",
        targetTranslation = "Penduduk / warga",
        correctAnswer = "Penduduk / warga",
        audioToSpeak = "居民",
        pictureOptions = listOf(
            PictureOption("u123_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u123_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u123_s4_p1_opt1_1", "Penduduk / warga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u123_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u123_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        targetTranslation = "Pakar / ahli",
        correctAnswer = "Pakar / ahli",
        audioToSpeak = "专家",
        pictureOptions = listOf(
            PictureOption("u123_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s4_p1_opt2_1", "Pakar / ahli", "", R.drawable.art_person_guru, true),
            PictureOption("u123_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u123_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u123_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s4_p1_m3_1", "居民", "jūmín", "Penduduk / warga"),
            MatchPairItem("u123_s4_p1_m3_2", "专家", "zhuānjiā", "Pakar / ahli")
        )
    ),

    Exercise(
        id = "u123_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penduduk / warga",
        sentenceWithBlank = "居民 (________)",
        targetHanzi = "居民",
        targetPinyin = "jūmín",
        correctAnswer = "jumin",
        keyboardKeys = listOf("j", "u", "m", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "居民"
    ),

    Exercise(
        id = "u123_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pakar / ahli",
        sentenceWithBlank = "专家 (________)",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        correctAnswer = "zhuanjia",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "专家"
    ),

    Exercise(
        id = "u123_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 居民 很 热情。",
        targetPinyin = "Zhèlǐ jūmín hěn rèqíng.",
        targetTranslation = "Penduduk di sini sangat ramah.",
        correctAnswer = "Penduduk di sini sangat ramah.",
        audioToSpeak = "这里居民很热情。",
        options = listOf(
            "Penduduk di sini sangat ramah.",
            "Hari ini cuaca bagus bisa menjemur selimut.",
            "Musim semi kita pergi ke taman menikmati bunga bersama.",
            "Semua duduk di balkon menikmati bulan yang indah."
        )
    ),

    Exercise(
        id = "u123_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 医学 专家。",
        targetPinyin = "Tā shì yīxué zhuānjiā.",
        targetTranslation = "Dia adalah pakar kedokteran.",
        correctAnswer = "Dia adalah pakar kedokteran.",
        illustrationRes = 0,
        audioToSpeak = "他是医学专家。",
        options = listOf(
            "Dia adalah pakar kedokteran.",
            "Kami mengundang seorang pakar untuk memberi kuliah.",
            "Tolong percepat langkah kakimu.",
            "Dia selalu positif dan bersemangat maju."
        )
    ),

    Exercise(
        id = "u123_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penduduk di sini sangat ramah.",
        targetHanzi = "这里 居民 很 热情。",
        targetPinyin = "Zhèlǐ jūmín hěn rèqíng.",
        wordChips = listOf("居民:jūmín", "热情。:rèqíng.", "这里:Zhèlǐ", "很:hěn"),
        correctAnswer = "这里,居民,很,热情。",
        illustrationRes = 0,
        audioToSpeak = "这里居民很热情。"
    ),

    Exercise(
        id = "u123_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah pakar kedokteran.",
        targetHanzi = "他 是 医学 专家。",
        targetPinyin = "Tā shì yīxué zhuānjiā.",
        wordChips = listOf("医学:yīxué", "他:Tā", "是:shì", "专家。:zhuānjiā."),
        correctAnswer = "他,是,医学,专家。",
        audioToSpeak = "他是医学专家。"
    )
)

val bab123Stage4Part2Exercises = listOf(
    Exercise(
        id = "u123_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        targetTranslation = "Pakar / ahli",
        correctAnswer = "Pakar / ahli",
        audioToSpeak = "专家",
        pictureOptions = listOf(
            PictureOption("u123_s4_p2_opt1_1", "Pakar / ahli", "", R.drawable.art_person_guru, true),
            PictureOption("u123_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u123_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u123_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居民",
        targetPinyin = "jūmín",
        targetTranslation = "Penduduk / warga",
        correctAnswer = "Penduduk / warga",
        audioToSpeak = "居民",
        pictureOptions = listOf(
            PictureOption("u123_s4_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u123_s4_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u123_s4_p2_q2_pc1_opt3", "Penduduk / warga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u123_s4_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u123_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s4_p2_m2_1", "居民", "jūmín", "Penduduk / warga"),
            MatchPairItem("u123_s4_p2_m2_2", "专家", "zhuānjiā", "Pakar / ahli")
        )
    ),

    Exercise(
        id = "u123_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pakar / ahli",
        sentenceWithBlank = "专家 (________)",
        targetHanzi = "专家",
        targetPinyin = "zhuānjiā",
        correctAnswer = "zhuanjia",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "专家"
    ),

    Exercise(
        id = "u123_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "附近的 居民 常 来 这里 锻炼。",
        targetPinyin = "Fùjìnde jūmín cháng lái zhèlǐ duànliàn.",
        targetTranslation = "Warga sekitar sering datang berolahraga di sini.",
        correctAnswer = "Warga sekitar sering datang berolahraga di sini.",
        audioToSpeak = "附近的居民常来这里锻炼。",
        options = listOf(
            "Warga sekitar sering datang berolahraga di sini.",
            "Musim semi kita pergi ke taman menikmati bunga bersama.",
            "Semua duduk di balkon menikmati bulan yang indah.",
            "Penduduk di sini sangat ramah."
        )
    ),

    Exercise(
        id = "u123_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 请了 一位 专家 来 讲课。",
        targetPinyin = "Wǒmen qǐngle yíwèi zhuānjiā lái jiǎngkè.",
        targetTranslation = "Kami mengundang seorang pakar untuk memberi kuliah.",
        correctAnswer = "Kami mengundang seorang pakar untuk memberi kuliah.",
        illustrationRes = 0,
        audioToSpeak = "我们请了一位专家来讲课。",
        options = listOf(
            "Kami mengundang seorang pakar untuk memberi kuliah.",
            "Tolong percepat langkah kakimu.",
            "Dia selalu positif dan bersemangat maju.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap."
        )
    ),

    Exercise(
        id = "u123_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warga sekitar sering datang berolahraga di sini.",
        targetHanzi = "附近的 居民 常 来 这里 锻炼。",
        targetPinyin = "Fùjìnde jūmín cháng lái zhèlǐ duànliàn.",
        wordChips = listOf("居民:jūmín", "附近的:Fùjìnde", "这里:zhèlǐ", "常:cháng", "来:lái", "锻炼。:duànliàn."),
        correctAnswer = "附近的,居民,常,来,这里,锻炼。",
        illustrationRes = 0,
        audioToSpeak = "附近的居民常来这里锻炼。"
    ),

    Exercise(
        id = "u123_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mengundang seorang pakar untuk memberi kuliah.",
        targetHanzi = "我们 请了 一位 专家 来 讲课。",
        targetPinyin = "Wǒmen qǐngle yíwèi zhuānjiā lái jiǎngkè.",
        wordChips = listOf("一位:yíwèi", "请了:qǐngle", "专家:zhuānjiā", "讲课。:jiǎngkè.", "来:lái", "我们:Wǒmen"),
        correctAnswer = "我们,请了,一位,专家,来,讲课。",
        audioToSpeak = "我们请了一位专家来讲课。"
    )
)
