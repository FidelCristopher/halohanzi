package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage5Part1Exercises = listOf(
    Exercise(
        id = "u58_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天有点儿头痛。",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóutòng.",
        targetTranslation = "Hari ini saya sedikit sakit kepala.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "有点儿:yǒudiǎnr", "头痛。:tóutòng.", "我:Wǒ"),
        correctAnswer = "我,今天,有点儿,头痛。",
        audioToSpeak = "我今天有点儿头痛。"
    ),
    Exercise(
        id = "u58_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的压力很大。",
        targetPinyin = "Tā de yālì hěn dà.",
        targetTranslation = "Tekanannya sangat besar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大。:dà.", "他:Tā", "很:hěn", "的:de", "压力:yālì"),
        correctAnswer = "他,的,压力,很,大。",
        audioToSpeak = "他的压力很大。"
    ),
    Exercise(
        id = "u58_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天有点儿头痛。",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóutòng.",
        targetTranslation = "Hari ini saya sedikit sakit kepala.",
        sentenceWithBlank = "____ 今天 有点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "头痛。:tóutòng.", "今天:jīntiān", "有点儿:yǒudiǎnr"),
        correctAnswer = "我,头痛。",
        audioToSpeak = "我今天有点儿头痛。"
    ),
    Exercise(
        id = "u58_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的压力很大。",
        targetPinyin = "Tā de yālì hěn dà.",
        targetTranslation = "Tekanannya sangat besar.",
        sentenceWithBlank = "____ 的 压力 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "大。:dà.", "很:hěn", "的:de"),
        correctAnswer = "他,大。",
        audioToSpeak = "他的压力很大。"
    ),
    Exercise(
        id = "u58_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压",
        targetPinyin = "yā",
        targetTranslation = "Menekan / menindih",
        correctAnswer = "Menekan / menindih",
        audioToSpeak = "压",
        pictureOptions = listOf(
            PictureOption("u58_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u58_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u58_s5_p1_opt1_1", "Menekan / menindih", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u58_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        targetTranslation = "Tekanan / stres",
        correctAnswer = "Tekanan / stres",
        audioToSpeak = "压力",
        pictureOptions = listOf(
            PictureOption("u58_s5_p1_opt2_1", "Tekanan / stres", "", R.drawable.art_med_headache, true),
            PictureOption("u58_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u58_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u58_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头痛",
        targetPinyin = "tóutòng",
        targetTranslation = "Sakit kepala",
        correctAnswer = "Sakit kepala",
        audioToSpeak = "头痛",
        pictureOptions = listOf(
            PictureOption("u58_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u58_s5_p1_q3_pc1_opt3", "Sakit kepala", "", R.drawable.art_med_headache, true),
            PictureOption("u58_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u58_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p1_m3_1", "压", "yā", "Menekan / menindih"),
            MatchPairItem("u58_s5_p1_m3_2", "压力", "yālì", "Tekanan / stres"),
            MatchPairItem("u58_s5_p1_m3_3", "头痛", "tóutòng", "Sakit kepala")
        )
    ),

    Exercise(
        id = "u58_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menekan / menindih",
        sentenceWithBlank = "压 (________)",
        targetHanzi = "压",
        targetPinyin = "yā",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "压"
    ),

    Exercise(
        id = "u58_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tekanan / stres",
        sentenceWithBlank = "压力 (________)",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        correctAnswer = "yali",
        keyboardKeys = listOf("y", "a", "l", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "压力"
    ),

    Exercise(
        id = "u58_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 有点儿 头痛。",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóutòng.",
        targetTranslation = "Hari ini saya sedikit sakit kepala.",
        correctAnswer = "Hari ini saya sedikit sakit kepala.",
        audioToSpeak = "我今天有点儿头痛。",
        options = listOf(
            "Hari ini saya sedikit sakit kepala.",
            "Ayah dan ibu merasa bangga padaku.",
            "Tolong tenanglah sebentar.",
            "Jangan gugup, rileks saja."
        )
    ),

    Exercise(
        id = "u58_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 压力 很 大。",
        targetPinyin = "Tā de yālì hěn dà.",
        targetTranslation = "Tekanannya sangat besar.",
        correctAnswer = "Tekanannya sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "他的压力很大。",
        options = listOf(
            "Tekanannya sangat besar.",
            "Jangan menindih ponsel dengan buku.",
            "Tekanan kerja besar, dia sering sakit kepala.",
            "Saya sedang sangat kesal sekarang."
        )
    ),

    Exercise(
        id = "u58_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini saya sedikit sakit kepala.",
        targetHanzi = "我 今天 有点儿 头痛。",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóutòng.",
        wordChips = listOf("今天:jīntiān", "有点儿:yǒudiǎnr", "头痛。:tóutòng.", "我:Wǒ"),
        correctAnswer = "我,今天,有点儿,头痛。",
        illustrationRes = 0,
        audioToSpeak = "我今天有点儿头痛。"
    ),

    Exercise(
        id = "u58_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tekanannya sangat besar.",
        targetHanzi = "他 的 压力 很 大。",
        targetPinyin = "Tā de yālì hěn dà.",
        wordChips = listOf("大。:dà.", "他:Tā", "很:hěn", "的:de", "压力:yālì"),
        correctAnswer = "他,的,压力,很,大。",
        audioToSpeak = "他的压力很大。"
    )
)

val bab58Stage5Part2Exercises = listOf(
    Exercise(
        id = "u58_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        targetTranslation = "Tekanan / stres",
        correctAnswer = "Tekanan / stres",
        audioToSpeak = "压力",
        pictureOptions = listOf(
            PictureOption("u58_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u58_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u58_s5_p2_opt1_1", "Tekanan / stres", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u58_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头痛",
        targetPinyin = "tóutòng",
        targetTranslation = "Sakit kepala",
        correctAnswer = "Sakit kepala",
        audioToSpeak = "头痛",
        pictureOptions = listOf(
            PictureOption("u58_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u58_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u58_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s5_p2_opt2_1", "Sakit kepala", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u58_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压",
        targetPinyin = "yā",
        targetTranslation = "Menekan / menindih",
        correctAnswer = "Menekan / menindih",
        audioToSpeak = "压",
        pictureOptions = listOf(
            PictureOption("u58_s5_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u58_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u58_s5_p2_q3_pc1_opt2", "Menekan / menindih", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u58_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s5_p2_m3_1", "压", "yā", "Menekan / menindih"),
            MatchPairItem("u58_s5_p2_m3_2", "压力", "yālì", "Tekanan / stres"),
            MatchPairItem("u58_s5_p2_m3_3", "头痛", "tóutòng", "Sakit kepala")
        )
    ),

    Exercise(
        id = "u58_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tekanan / stres",
        sentenceWithBlank = "压力 (________)",
        targetHanzi = "压力",
        targetPinyin = "yālì",
        correctAnswer = "yali",
        keyboardKeys = listOf("y", "a", "l", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "压力"
    ),

    Exercise(
        id = "u58_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sakit kepala",
        sentenceWithBlank = "头痛 (________)",
        targetHanzi = "头痛",
        targetPinyin = "tóutòng",
        correctAnswer = "toutong",
        keyboardKeys = listOf("t", "o", "u", "n", "g", "a", "e", "i", "h", "s", "l", "m"),
        audioToSpeak = "头痛"
    ),

    Exercise(
        id = "u58_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 把 书 压 在 手机上。",
        targetPinyin = "Bié bǎ shū yā zài shǒujīshàng.",
        targetTranslation = "Jangan menindih ponsel dengan buku.",
        correctAnswer = "Jangan menindih ponsel dengan buku.",
        audioToSpeak = "别把书压在手机上。",
        options = listOf(
            "Jangan menindih ponsel dengan buku.",
            "Tolong tenanglah sebentar.",
            "Jangan gugup, rileks saja.",
            "Besok ada ujian, saya sedikit gugup."
        )
    ),

    Exercise(
        id = "u58_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工作 压力 大， 他 常常 头痛。",
        targetPinyin = "Gōngzuò yālì dà, tā chángcháng tóutòng.",
        targetTranslation = "Tekanan kerja besar, dia sering sakit kepala.",
        correctAnswer = "Tekanan kerja besar, dia sering sakit kepala.",
        illustrationRes = 0,
        audioToSpeak = "工作压力大，他常常头痛。",
        options = listOf(
            "Tekanan kerja besar, dia sering sakit kepala.",
            "Jangan menindih ponsel dengan buku.",
            "Saya sedang sangat kesal sekarang.",
            "Dia sangat menyesal."
        )
    ),

    Exercise(
        id = "u58_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menindih ponsel dengan buku.",
        targetHanzi = "别 把 书 压 在 手机上。",
        targetPinyin = "Bié bǎ shū yā zài shǒujīshàng.",
        wordChips = listOf("别:Bié", "书:shū", "在:zài", "把:bǎ", "手机上。:shǒujīshàng.", "压:yā"),
        correctAnswer = "别,把,书,压,在,手机上。",
        illustrationRes = 0,
        audioToSpeak = "别把书压在手机上。"
    ),

    Exercise(
        id = "u58_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tekanan kerja besar, dia sering sakit kepala.",
        targetHanzi = "工作 压力 大， 他 常常 头痛。",
        targetPinyin = "Gōngzuò yālì dà, tā chángcháng tóutòng.",
        wordChips = listOf("他:tā", "头痛。:tóutòng.", "常常:chángcháng", "工作:Gōngzuò", "压力:yālì", "大，:dà,"),
        correctAnswer = "工作,压力,大，,他,常常,头痛。",
        audioToSpeak = "工作压力大，他常常头痛。"
    )
)
