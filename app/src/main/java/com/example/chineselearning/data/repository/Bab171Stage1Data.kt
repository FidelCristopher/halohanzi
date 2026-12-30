package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage1Part1Exercises = listOf(
    Exercise(
        id = "u171_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个软件很好用。",
        targetPinyin = "Zhège ruǎnjiàn hěn hǎoyòng.",
        targetTranslation = "Perangkat lunak ini sangat enak dipakai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "好用。:hǎoyòng.", "这个:Zhège", "软件:ruǎnjiàn"),
        correctAnswer = "这个,软件,很,好用。",
        audioToSpeak = "这个软件很好用。"
    ),
    Exercise(
        id = "u171_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他会写程序。",
        targetPinyin = "Tā huì xiě chéngxù.",
        targetTranslation = "Dia bisa menulis program.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("程序。:chéngxù.", "会:huì", "写:xiě", "他:Tā"),
        correctAnswer = "他,会,写,程序。",
        audioToSpeak = "他会写程序。"
    ),
    Exercise(
        id = "u171_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个软件很好用。",
        targetPinyin = "Zhège ruǎnjiàn hěn hǎoyòng.",
        targetTranslation = "Perangkat lunak ini sangat enak dipakai.",
        sentenceWithBlank = "____ 软件 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好用。:hǎoyòng.", "很:hěn", "软件:ruǎnjiàn"),
        correctAnswer = "这个,好用。",
        audioToSpeak = "这个软件很好用。"
    ),
    Exercise(
        id = "u171_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他会写程序。",
        targetPinyin = "Tā huì xiě chéngxù.",
        targetTranslation = "Dia bisa menulis program.",
        sentenceWithBlank = "____ 会 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "程序。:chéngxù.", "会:huì", "写:xiě"),
        correctAnswer = "他,程序。",
        audioToSpeak = "他会写程序。"
    ),
    Exercise(
        id = "u171_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬件",
        targetPinyin = "yìngjiàn",
        targetTranslation = "Perangkat keras",
        correctAnswer = "Perangkat keras",
        audioToSpeak = "硬件",
        pictureOptions = listOf(
            PictureOption("u171_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u171_s1_p1_opt1_1", "Perangkat keras", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u171_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u171_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        targetTranslation = "Perangkat lunak",
        correctAnswer = "Perangkat lunak",
        audioToSpeak = "软件",
        pictureOptions = listOf(
            PictureOption("u171_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u171_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s1_p1_opt2_1", "Perangkat lunak", "", R.drawable.art_tech_ai_robot, true)
        )
    ),

    Exercise(
        id = "u171_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程序",
        targetPinyin = "chéngxù",
        targetTranslation = "Program / prosedur",
        correctAnswer = "Program / prosedur",
        audioToSpeak = "程序",
        pictureOptions = listOf(
            PictureOption("u171_s1_p1_q3_pc1_opt2", "Program / prosedur", "", R.drawable.art_calendar_clock, true),
            PictureOption("u171_s1_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u171_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s1_p1_m3_1", "硬件", "yìngjiàn", "Perangkat keras"),
            MatchPairItem("u171_s1_p1_m3_2", "软件", "ruǎnjiàn", "Perangkat lunak"),
            MatchPairItem("u171_s1_p1_m3_3", "程序", "chéngxù", "Program / prosedur")
        )
    ),

    Exercise(
        id = "u171_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perangkat keras",
        sentenceWithBlank = "硬件 (________)",
        targetHanzi = "硬件",
        targetPinyin = "yìngjiàn",
        correctAnswer = "yingjian",
        keyboardKeys = listOf("y", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "硬件"
    ),

    Exercise(
        id = "u171_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perangkat lunak",
        sentenceWithBlank = "软件 (________)",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        correctAnswer = "ruanjian",
        keyboardKeys = listOf("r", "u", "a", "n", "j", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "软件"
    ),

    Exercise(
        id = "u171_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 软件 很 好用。",
        targetPinyin = "Zhège ruǎnjiàn hěn hǎoyòng.",
        targetTranslation = "Perangkat lunak ini sangat enak dipakai.",
        correctAnswer = "Perangkat lunak ini sangat enak dipakai.",
        audioToSpeak = "这个软件很好用。",
        options = listOf(
            "Perangkat lunak ini sangat enak dipakai.",
            "Layar ini sangat besar.",
            "Saya membeli keyboard baru.",
            "Silakan tekan tombol ini di papan ketik."
        )
    ),

    Exercise(
        id = "u171_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 会 写 程序。",
        targetPinyin = "Tā huì xiě chéngxù.",
        targetTranslation = "Dia bisa menulis program.",
        correctAnswer = "Dia bisa menulis program.",
        illustrationRes = 0,
        audioToSpeak = "他会写程序。",
        options = listOf(
            "Dia bisa menulis program.",
            "Silakan tekan tombol ini di papan ketik.",
            "Jangan terus-terusan melihat layar ponsel.",
            "Jaringan internet di sini sangat cepat."
        )
    ),

    Exercise(
        id = "u171_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perangkat lunak ini sangat enak dipakai.",
        targetHanzi = "这个 软件 很 好用。",
        targetPinyin = "Zhège ruǎnjiàn hěn hǎoyòng.",
        wordChips = listOf("很:hěn", "好用。:hǎoyòng.", "这个:Zhège", "软件:ruǎnjiàn"),
        correctAnswer = "这个,软件,很,好用。",
        illustrationRes = 0,
        audioToSpeak = "这个软件很好用。"
    ),

    Exercise(
        id = "u171_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bisa menulis program.",
        targetHanzi = "他 会 写 程序。",
        targetPinyin = "Tā huì xiě chéngxù.",
        wordChips = listOf("程序。:chéngxù.", "会:huì", "写:xiě", "他:Tā"),
        correctAnswer = "他,会,写,程序。",
        audioToSpeak = "他会写程序。"
    )
)

val bab171Stage1Part2Exercises = listOf(
    Exercise(
        id = "u171_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        targetTranslation = "Perangkat lunak",
        correctAnswer = "Perangkat lunak",
        audioToSpeak = "软件",
        pictureOptions = listOf(
            PictureOption("u171_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s1_p2_opt1_1", "Perangkat lunak", "", R.drawable.art_tech_ai_robot, true)
        )
    ),

    Exercise(
        id = "u171_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程序",
        targetPinyin = "chéngxù",
        targetTranslation = "Program / prosedur",
        correctAnswer = "Program / prosedur",
        audioToSpeak = "程序",
        pictureOptions = listOf(
            PictureOption("u171_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s1_p2_opt2_1", "Program / prosedur", "", R.drawable.art_calendar_clock, true),
            PictureOption("u171_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u171_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬件",
        targetPinyin = "yìngjiàn",
        targetTranslation = "Perangkat keras",
        correctAnswer = "Perangkat keras",
        audioToSpeak = "硬件",
        pictureOptions = listOf(
            PictureOption("u171_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s1_p2_q3_pc1_opt4", "Perangkat keras", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u171_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u171_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s1_p2_m3_1", "硬件", "yìngjiàn", "Perangkat keras"),
            MatchPairItem("u171_s1_p2_m3_2", "软件", "ruǎnjiàn", "Perangkat lunak"),
            MatchPairItem("u171_s1_p2_m3_3", "程序", "chéngxù", "Program / prosedur")
        )
    ),

    Exercise(
        id = "u171_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perangkat lunak",
        sentenceWithBlank = "软件 (________)",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        correctAnswer = "ruanjian",
        keyboardKeys = listOf("r", "u", "a", "n", "j", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "软件"
    ),

    Exercise(
        id = "u171_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Program / prosedur",
        sentenceWithBlank = "程序 (________)",
        targetHanzi = "程序",
        targetPinyin = "chéngxù",
        correctAnswer = "chengxu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "程序"
    ),

    Exercise(
        id = "u171_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这台 电脑 的 硬件 非常 好。",
        targetPinyin = "Zhètái diànnǎo de yìngjiàn fēicháng hǎo.",
        targetTranslation = "Perangkat keras komputer ini sangat bagus.",
        correctAnswer = "Perangkat keras komputer ini sangat bagus.",
        audioToSpeak = "这台电脑的硬件非常好。",
        options = listOf(
            "Perangkat keras komputer ini sangat bagus.",
            "Saya membeli keyboard baru.",
            "Silakan tekan tombol ini di papan ketik.",
            "Jangan terus-terusan melihat layar ponsel."
        )
    ),

    Exercise(
        id = "u171_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 手机里 有 很多 学习 软件。",
        targetPinyin = "Wǒ shǒujīlǐ yǒu hěnduō xuéxí ruǎnjiàn.",
        targetTranslation = "Di ponsel saya ada banyak perangkat lunak belajar.",
        correctAnswer = "Di ponsel saya ada banyak perangkat lunak belajar.",
        illustrationRes = 0,
        audioToSpeak = "我手机里有很多学习软件。",
        options = listOf(
            "Di ponsel saya ada banyak perangkat lunak belajar.",
            "Jangan terus-terusan melihat layar ponsel.",
            "Jaringan internet di sini sangat cepat.",
            "Saya sudah mengunduh musik."
        )
    ),

    Exercise(
        id = "u171_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perangkat keras komputer ini sangat bagus.",
        targetHanzi = "这台 电脑 的 硬件 非常 好。",
        targetPinyin = "Zhètái diànnǎo de yìngjiàn fēicháng hǎo.",
        wordChips = listOf("的:de", "电脑:diànnǎo", "这台:Zhètái", "硬件:yìngjiàn", "非常:fēicháng", "好。:hǎo."),
        correctAnswer = "这台,电脑,的,硬件,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "这台电脑的硬件非常好。"
    ),

    Exercise(
        id = "u171_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ponsel saya ada banyak perangkat lunak belajar.",
        targetHanzi = "我 手机里 有 很多 学习 软件。",
        targetPinyin = "Wǒ shǒujīlǐ yǒu hěnduō xuéxí ruǎnjiàn.",
        wordChips = listOf("有:yǒu", "软件。:ruǎnjiàn.", "手机里:shǒujīlǐ", "我:Wǒ", "学习:xuéxí", "很多:hěnduō"),
        correctAnswer = "我,手机里,有,很多,学习,软件。",
        audioToSpeak = "我手机里有很多学习软件。"
    )
)
