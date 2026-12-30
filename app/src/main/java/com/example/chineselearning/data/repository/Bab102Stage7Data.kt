package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage7Part1Exercises = listOf(
    Exercise(
        id = "u102_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些钱够吗？",
        targetPinyin = "Zhèxiē qián gòu ma?",
        targetTranslation = "Apakah uang ini cukup?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吗？:ma?", "钱:qián", "这些:Zhèxiē", "够:gòu"),
        correctAnswer = "这些,钱,够,吗？",
        audioToSpeak = "这些钱够吗？"
    ),
    Exercise(
        id = "u102_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "十是五的两倍。",
        targetPinyin = "Shí shì wǔde liǎng bèi.",
        targetTranslation = "Sepuluh adalah dua kali lipat dari lima.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("五的:wǔde", "十:Shí", "两:liǎng", "是:shì", "倍。:bèi."),
        correctAnswer = "十,是,五的,两,倍。",
        audioToSpeak = "十是五的两倍。"
    ),
    Exercise(
        id = "u102_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些钱够吗？",
        targetPinyin = "Zhèxiē qián gòu ma?",
        targetTranslation = "Apakah uang ini cukup?",
        sentenceWithBlank = "____ 钱 够 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "吗？:ma?", "钱:qián", "够:gòu"),
        correctAnswer = "这些,吗？",
        audioToSpeak = "这些钱够吗？"
    ),
    Exercise(
        id = "u102_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "十是五的两倍。",
        targetPinyin = "Shí shì wǔde liǎng bèi.",
        targetTranslation = "Sepuluh adalah dua kali lipat dari lima.",
        sentenceWithBlank = "____ 是 五的 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("十:Shí", "倍。:bèi.", "五的:wǔde", "两:liǎng"),
        correctAnswer = "十,倍。",
        audioToSpeak = "十是五的两倍。"
    ),
    Exercise(
        id = "u102_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倍",
        targetPinyin = "bèi",
        targetTranslation = "Kali lipat",
        correctAnswer = "Kali lipat",
        audioToSpeak = "倍",
        pictureOptions = listOf(
            PictureOption("u102_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s7_p1_opt1_1", "Kali lipat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u102_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u102_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "够",
        targetPinyin = "gòu",
        targetTranslation = "Cukup",
        correctAnswer = "Cukup",
        audioToSpeak = "够",
        pictureOptions = listOf(
            PictureOption("u102_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u102_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s7_p1_opt2_1", "Cukup", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u102_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s7_p1_m3_1", "倍", "bèi", "Kali lipat"),
            MatchPairItem("u102_s7_p1_m3_2", "够", "gòu", "Cukup")
        )
    ),

    Exercise(
        id = "u102_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kali lipat",
        sentenceWithBlank = "倍 (________)",
        targetHanzi = "倍",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "倍"
    ),

    Exercise(
        id = "u102_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cukup",
        sentenceWithBlank = "够 (________)",
        targetHanzi = "够",
        targetPinyin = "gòu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "够"
    ),

    Exercise(
        id = "u102_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 钱 够 吗？",
        targetPinyin = "Zhèxiē qián gòu ma?",
        targetTranslation = "Apakah uang ini cukup?",
        correctAnswer = "Apakah uang ini cukup?",
        audioToSpeak = "这些钱够吗？",
        options = listOf(
            "Apakah uang ini cukup?",
            "Ayah setiap hari membaca selembar koran.",
            "Aku duduk di baris ketiga.",
            "Serangkaian kereta api baru saja lewat."
        )
    ),

    Exercise(
        id = "u102_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "十 是 五的 两 倍。",
        targetPinyin = "Shí shì wǔde liǎng bèi.",
        targetTranslation = "Sepuluh adalah dua kali lipat dari lima.",
        correctAnswer = "Sepuluh adalah dua kali lipat dari lima.",
        illustrationRes = 0,
        audioToSpeak = "十是五的两倍。",
        options = listOf(
            "Sepuluh adalah dua kali lipat dari lima.",
            "Tolong tulis angkanya di atas kertas.",
            "Apakah uang ini cukup?",
            "Lauk hari ini banyak sekali, pasti cukup dimakan."
        )
    ),

    Exercise(
        id = "u102_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah uang ini cukup?",
        targetHanzi = "这些 钱 够 吗？",
        targetPinyin = "Zhèxiē qián gòu ma?",
        wordChips = listOf("吗？:ma?", "钱:qián", "这些:Zhèxiē", "够:gòu"),
        correctAnswer = "这些,钱,够,吗？",
        illustrationRes = 0,
        audioToSpeak = "这些钱够吗？"
    ),

    Exercise(
        id = "u102_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepuluh adalah dua kali lipat dari lima.",
        targetHanzi = "十 是 五的 两 倍。",
        targetPinyin = "Shí shì wǔde liǎng bèi.",
        wordChips = listOf("五的:wǔde", "十:Shí", "两:liǎng", "是:shì", "倍。:bèi."),
        correctAnswer = "十,是,五的,两,倍。",
        audioToSpeak = "十是五的两倍。"
    )
)

val bab102Stage7Part2Exercises = listOf(
    Exercise(
        id = "u102_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "够",
        targetPinyin = "gòu",
        targetTranslation = "Cukup",
        correctAnswer = "Cukup",
        audioToSpeak = "够",
        pictureOptions = listOf(
            PictureOption("u102_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u102_s7_p2_opt1_1", "Cukup", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u102_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倍",
        targetPinyin = "bèi",
        targetTranslation = "Kali lipat",
        correctAnswer = "Kali lipat",
        audioToSpeak = "倍",
        pictureOptions = listOf(
            PictureOption("u102_s7_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u102_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s7_p2_q2_pc1_opt2", "Kali lipat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u102_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u102_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s7_p2_m2_1", "倍", "bèi", "Kali lipat"),
            MatchPairItem("u102_s7_p2_m2_2", "够", "gòu", "Cukup")
        )
    ),

    Exercise(
        id = "u102_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cukup",
        sentenceWithBlank = "够 (________)",
        targetHanzi = "够",
        targetPinyin = "gòu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "够"
    ),

    Exercise(
        id = "u102_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天的 菜 很多， 肯定 够 吃。",
        targetPinyin = "Jīntiānde cài hěnduō, kěndìng gòu chī.",
        targetTranslation = "Lauk hari ini banyak sekali, pasti cukup dimakan.",
        correctAnswer = "Lauk hari ini banyak sekali, pasti cukup dimakan.",
        audioToSpeak = "今天的菜很多，肯定够吃。",
        options = listOf(
            "Lauk hari ini banyak sekali, pasti cukup dimakan.",
            "Aku duduk di baris ketiga.",
            "Serangkaian kereta api baru saja lewat.",
            "Seluruh ruangan sangat bersih."
        )
    ),

    Exercise(
        id = "u102_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 比 那里 大 一 倍。",
        targetPinyin = "Zhèlǐ bǐ nàlǐ dà yí bèi.",
        targetTranslation = "Di sini dua kali lebih besar daripada di sana.",
        correctAnswer = "Di sini dua kali lebih besar daripada di sana.",
        illustrationRes = 0,
        audioToSpeak = "这里比那里大一倍。",
        options = listOf(
            "Di sini dua kali lebih besar daripada di sana.",
            "Apakah uang ini cukup?",
            "Sepuluh adalah dua kali lipat dari lima.",
            "Lauk hari ini banyak sekali, pasti cukup dimakan."
        )
    ),

    Exercise(
        id = "u102_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lauk hari ini banyak sekali, pasti cukup dimakan.",
        targetHanzi = "今天的 菜 很多， 肯定 够 吃。",
        targetPinyin = "Jīntiānde cài hěnduō, kěndìng gòu chī.",
        wordChips = listOf("今天的:Jīntiānde", "吃。:chī.", "够:gòu", "很多，:hěnduō,", "肯定:kěndìng", "菜:cài"),
        correctAnswer = "今天的,菜,很多，,肯定,够,吃。",
        illustrationRes = 0,
        audioToSpeak = "今天的菜很多，肯定够吃。"
    ),

    Exercise(
        id = "u102_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini dua kali lebih besar daripada di sana.",
        targetHanzi = "这里 比 那里 大 一 倍。",
        targetPinyin = "Zhèlǐ bǐ nàlǐ dà yí bèi.",
        wordChips = listOf("一:yí", "大:dà", "倍。:bèi.", "比:bǐ", "那里:nàlǐ", "这里:Zhèlǐ"),
        correctAnswer = "这里,比,那里,大,一,倍。",
        audioToSpeak = "这里比那里大一倍。"
    )
)
