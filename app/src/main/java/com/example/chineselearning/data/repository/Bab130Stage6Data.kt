package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage6Part1Exercises = listOf(
    Exercise(
        id = "u130_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天地铁真挤。",
        targetPinyin = "Jīntiān dìtiě zhēn jǐ.",
        targetTranslation = "Hari ini kereta bawah tanah sesak sekali.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "挤。:jǐ.", "真:zhēn", "地铁:dìtiě"),
        correctAnswer = "今天,地铁,真,挤。",
        audioToSpeak = "今天地铁真挤。"
    ),
    Exercise(
        id = "u130_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我住在学校宿舍。",
        targetPinyin = "Wǒ zhù zài xuéxiào sùshè.",
        targetTranslation = "Saya tinggal di asrama sekolah.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学校:xuéxiào", "我:Wǒ", "在:zài", "住:zhù", "宿舍。:sùshè."),
        correctAnswer = "我,住,在,学校,宿舍。",
        audioToSpeak = "我住在学校宿舍。"
    ),
    Exercise(
        id = "u130_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天地铁真挤。",
        targetPinyin = "Jīntiān dìtiě zhēn jǐ.",
        targetTranslation = "Hari ini kereta bawah tanah sesak sekali.",
        sentenceWithBlank = "____ 地铁 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "挤。:jǐ.", "真:zhēn", "地铁:dìtiě"),
        correctAnswer = "今天,挤。",
        audioToSpeak = "今天地铁真挤。"
    ),
    Exercise(
        id = "u130_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我住在学校宿舍。",
        targetPinyin = "Wǒ zhù zài xuéxiào sùshè.",
        targetTranslation = "Saya tinggal di asrama sekolah.",
        sentenceWithBlank = "____ 住 在 学校 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "宿舍。:sùshè.", "学校:xuéxiào", "在:zài"),
        correctAnswer = "我,宿舍。",
        audioToSpeak = "我住在学校宿舍。"
    ),
    Exercise(
        id = "u130_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宿舍",
        targetPinyin = "sùshè",
        targetTranslation = "asrama",
        correctAnswer = "asrama",
        audioToSpeak = "宿舍",
        pictureOptions = listOf(
            PictureOption("u130_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u130_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s6_p1_opt1_1", "asrama", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u130_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u130_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        targetTranslation = "identitas",
        correctAnswer = "identitas",
        audioToSpeak = "身份",
        pictureOptions = listOf(
            PictureOption("u130_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s6_p1_opt2_1", "identitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u130_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u130_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挤",
        targetPinyin = "jǐ",
        targetTranslation = "penuh sesak, memeras",
        correctAnswer = "penuh sesak, memeras",
        audioToSpeak = "挤",
        pictureOptions = listOf(
            PictureOption("u130_s6_p1_q3_pc1_opt2", "penuh sesak, memeras", "", R.drawable.art_trans_train_station, true),
            PictureOption("u130_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s6_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u130_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s6_p1_m3_1", "宿舍", "sùshè", "asrama"),
            MatchPairItem("u130_s6_p1_m3_2", "身份", "shēnfèn", "identitas"),
            MatchPairItem("u130_s6_p1_m3_3", "挤", "jǐ", "penuh sesak, memeras")
        )
    ),

    Exercise(
        id = "u130_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asrama",
        sentenceWithBlank = "宿舍 (________)",
        targetHanzi = "宿舍",
        targetPinyin = "sùshè",
        correctAnswer = "sushe",
        keyboardKeys = listOf("s", "u", "h", "e", "a", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "宿舍"
    ),

    Exercise(
        id = "u130_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "identitas",
        sentenceWithBlank = "身份 (________)",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        correctAnswer = "shenfen",
        keyboardKeys = listOf("s", "h", "e", "n", "f", "a", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "身份"
    ),

    Exercise(
        id = "u130_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 地铁 真 挤。",
        targetPinyin = "Jīntiān dìtiě zhēn jǐ.",
        targetTranslation = "Hari ini kereta bawah tanah sesak sekali.",
        correctAnswer = "Hari ini kereta bawah tanah sesak sekali.",
        audioToSpeak = "今天地铁真挤。",
        options = listOf(
            "Hari ini kereta bawah tanah sesak sekali.",
            "Air adalah kebutuhan pokok bertahan hidup.",
            "Saat menghadapi kesulitan kita harus tetap tegar.",
            "Kekuatan tim ini sangat besar."
        )
    ),

    Exercise(
        id = "u130_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 住 在 学校 宿舍。",
        targetPinyin = "Wǒ zhù zài xuéxiào sùshè.",
        targetTranslation = "Saya tinggal di asrama sekolah.",
        correctAnswer = "Saya tinggal di asrama sekolah.",
        illustrationRes = 0,
        audioToSpeak = "我住在学校宿舍。",
        options = listOf(
            "Saya tinggal di asrama sekolah.",
            "Hari ini kereta bawah tanah sesak sekali.",
            "Saat menginap di hotel perlu menunjukkan kartu identitas.",
            "Di asrama hubungan semua orang sangat akrab."
        )
    ),

    Exercise(
        id = "u130_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini kereta bawah tanah sesak sekali.",
        targetHanzi = "今天 地铁 真 挤。",
        targetPinyin = "Jīntiān dìtiě zhēn jǐ.",
        wordChips = listOf("今天:Jīntiān", "挤。:jǐ.", "真:zhēn", "地铁:dìtiě"),
        correctAnswer = "今天,地铁,真,挤。",
        illustrationRes = 0,
        audioToSpeak = "今天地铁真挤。"
    ),

    Exercise(
        id = "u130_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tinggal di asrama sekolah.",
        targetHanzi = "我 住 在 学校 宿舍。",
        targetPinyin = "Wǒ zhù zài xuéxiào sùshè.",
        wordChips = listOf("学校:xuéxiào", "我:Wǒ", "在:zài", "住:zhù", "宿舍。:sùshè."),
        correctAnswer = "我,住,在,学校,宿舍。",
        audioToSpeak = "我住在学校宿舍。"
    )
)

val bab130Stage6Part2Exercises = listOf(
    Exercise(
        id = "u130_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        targetTranslation = "identitas",
        correctAnswer = "identitas",
        audioToSpeak = "身份",
        pictureOptions = listOf(
            PictureOption("u130_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u130_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u130_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u130_s6_p2_opt1_1", "identitas", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u130_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挤",
        targetPinyin = "jǐ",
        targetTranslation = "penuh sesak, memeras",
        correctAnswer = "penuh sesak, memeras",
        audioToSpeak = "挤",
        pictureOptions = listOf(
            PictureOption("u130_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u130_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s6_p2_opt2_1", "penuh sesak, memeras", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u130_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宿舍",
        targetPinyin = "sùshè",
        targetTranslation = "asrama",
        correctAnswer = "asrama",
        audioToSpeak = "宿舍",
        pictureOptions = listOf(
            PictureOption("u130_s6_p2_q3_pc1_opt2", "asrama", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u130_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u130_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s6_p2_m3_1", "宿舍", "sùshè", "asrama"),
            MatchPairItem("u130_s6_p2_m3_2", "身份", "shēnfèn", "identitas"),
            MatchPairItem("u130_s6_p2_m3_3", "挤", "jǐ", "penuh sesak, memeras")
        )
    ),

    Exercise(
        id = "u130_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "identitas",
        sentenceWithBlank = "身份 (________)",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        correctAnswer = "shenfen",
        keyboardKeys = listOf("s", "h", "e", "n", "f", "a", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "身份"
    ),

    Exercise(
        id = "u130_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh sesak, memeras",
        sentenceWithBlank = "挤 (________)",
        targetHanzi = "挤",
        targetPinyin = "jǐ",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "挤"
    ),

    Exercise(
        id = "u130_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住酒店 时 需要 出示 身份 证件。",
        targetPinyin = "Zhùjiǔdiàn shí xūyào chūshì shēnfèn zhèngjiàn.",
        targetTranslation = "Saat menginap di hotel perlu menunjukkan kartu identitas.",
        correctAnswer = "Saat menginap di hotel perlu menunjukkan kartu identitas.",
        audioToSpeak = "住酒店时需要出示身份证件。",
        options = listOf(
            "Saat menginap di hotel perlu menunjukkan kartu identitas.",
            "Saat menghadapi kesulitan kita harus tetap tegar.",
            "Kekuatan tim ini sangat besar.",
            "Dia mengelola sebuah restoran."
        )
    ),

    Exercise(
        id = "u130_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "宿舍 里 大家 关系 都很 融洽。",
        targetPinyin = "Sùshè lǐ dàjiā guānxì dōuhěn róngqià.",
        targetTranslation = "Di asrama hubungan semua orang sangat akrab.",
        correctAnswer = "Di asrama hubungan semua orang sangat akrab.",
        illustrationRes = 0,
        audioToSpeak = "宿舍里大家关系都很融洽。",
        options = listOf(
            "Di asrama hubungan semua orang sangat akrab.",
            "Saya tinggal di asrama sekolah.",
            "Saat menginap di hotel perlu menunjukkan kartu identitas.",
            "Belakangan harga sayur naik."
        )
    ),

    Exercise(
        id = "u130_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menginap di hotel perlu menunjukkan kartu identitas.",
        targetHanzi = "住酒店 时 需要 出示 身份 证件。",
        targetPinyin = "Zhùjiǔdiàn shí xūyào chūshì shēnfèn zhèngjiàn.",
        wordChips = listOf("证件。:zhèngjiàn.", "身份:shēnfèn", "需要:xūyào", "出示:chūshì", "住酒店:Zhùjiǔdiàn", "时:shí"),
        correctAnswer = "住酒店,时,需要,出示,身份,证件。",
        illustrationRes = 0,
        audioToSpeak = "住酒店时需要出示身份证件。"
    ),

    Exercise(
        id = "u130_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di asrama hubungan semua orang sangat akrab.",
        targetHanzi = "宿舍 里 大家 关系 都很 融洽。",
        targetPinyin = "Sùshè lǐ dàjiā guānxì dōuhěn róngqià.",
        wordChips = listOf("融洽。:róngqià.", "里:lǐ", "宿舍:Sùshè", "大家:dàjiā", "都很:dōuhěn", "关系:guānxì"),
        correctAnswer = "宿舍,里,大家,关系,都很,融洽。",
        audioToSpeak = "宿舍里大家关系都很融洽。"
    )
)
