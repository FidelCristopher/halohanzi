package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage5Part1Exercises = listOf(
    Exercise(
        id = "u176_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我临时有事。",
        targetPinyin = "Wǒ línshí yǒu shì.",
        targetTranslation = "Saya mendadak ada urusan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("事。:shì.", "我:Wǒ", "临时:línshí", "有:yǒu"),
        correctAnswer = "我,临时,有,事。",
        audioToSpeak = "我临时有事。"
    ),
    Exercise(
        id = "u176_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你可以随时来。",
        targetPinyin = "Nǐ kěyǐ suíshí lái.",
        targetTranslation = "Kamu boleh datang kapan saja.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("随时:suíshí", "来。:lái.", "可以:kěyǐ", "你:Nǐ"),
        correctAnswer = "你,可以,随时,来。",
        audioToSpeak = "你可以随时来。"
    ),
    Exercise(
        id = "u176_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我临时有事。",
        targetPinyin = "Wǒ línshí yǒu shì.",
        targetTranslation = "Saya mendadak ada urusan.",
        sentenceWithBlank = "____ 临时 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "事。:shì.", "临时:línshí", "有:yǒu"),
        correctAnswer = "我,事。",
        audioToSpeak = "我临时有事。"
    ),
    Exercise(
        id = "u176_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你可以随时来。",
        targetPinyin = "Nǐ kěyǐ suíshí lái.",
        targetTranslation = "Kamu boleh datang kapan saja.",
        sentenceWithBlank = "____ 可以 随时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "来。:lái.", "随时:suíshí", "可以:kěyǐ"),
        correctAnswer = "你,来。",
        audioToSpeak = "你可以随时来。"
    ),
    Exercise(
        id = "u176_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "临时",
        targetPinyin = "línshí",
        targetTranslation = "sementara, mendadak",
        correctAnswer = "sementara, mendadak",
        audioToSpeak = "临时",
        pictureOptions = listOf(
            PictureOption("u176_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u176_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s5_p1_opt1_1", "sementara, mendadak", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u176_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        targetTranslation = "kapan saja, sewaktu-waktu",
        correctAnswer = "kapan saja, sewaktu-waktu",
        audioToSpeak = "随时",
        pictureOptions = listOf(
            PictureOption("u176_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s5_p1_opt2_1", "kapan saja, sewaktu-waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u176_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事先",
        targetPinyin = "shìxiān",
        targetTranslation = "sebelumnya, di muka",
        correctAnswer = "sebelumnya, di muka",
        audioToSpeak = "事先",
        pictureOptions = listOf(
            PictureOption("u176_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u176_s5_p1_q3_pc1_opt1", "sebelumnya, di muka", "", R.drawable.art_pos_front, true),
            PictureOption("u176_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s5_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u176_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s5_p1_m3_1", "临时", "línshí", "sementara, mendadak"),
            MatchPairItem("u176_s5_p1_m3_2", "随时", "suíshí", "kapan saja, sewaktu-waktu"),
            MatchPairItem("u176_s5_p1_m3_3", "事先", "shìxiān", "sebelumnya, di muka")
        )
    ),

    Exercise(
        id = "u176_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sementara, mendadak",
        sentenceWithBlank = "临时 (________)",
        targetHanzi = "临时",
        targetPinyin = "línshí",
        correctAnswer = "linshi",
        keyboardKeys = listOf("l", "i", "n", "s", "h", "a", "e", "o", "u", "g", "t", "m"),
        audioToSpeak = "临时"
    ),

    Exercise(
        id = "u176_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapan saja, sewaktu-waktu",
        sentenceWithBlank = "随时 (________)",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        correctAnswer = "suishi",
        keyboardKeys = listOf("s", "u", "i", "h", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "随时"
    ),

    Exercise(
        id = "u176_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 临时 有 事。",
        targetPinyin = "Wǒ línshí yǒu shì.",
        targetTranslation = "Saya mendadak ada urusan.",
        correctAnswer = "Saya mendadak ada urusan.",
        audioToSpeak = "我临时有事。",
        options = listOf(
            "Saya mendadak ada urusan.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
            "Selama perjalanan saya sangat senang.",
            "Pagi dan malam cuacanya cukup sejuk."
        )
    ),

    Exercise(
        id = "u176_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 随时 来。",
        targetPinyin = "Nǐ kěyǐ suíshí lái.",
        targetTranslation = "Kamu boleh datang kapan saja.",
        correctAnswer = "Kamu boleh datang kapan saja.",
        illustrationRes = 0,
        audioToSpeak = "你可以随时来。",
        options = listOf(
            "Kamu boleh datang kapan saja.",
            "Sebelum datang, tolong beri tahu saya sebelumnya.",
            "Jika ada masalah, telepon saya kapan saja.",
            "Semua orang tiba berturut-turut."
        )
    ),

    Exercise(
        id = "u176_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mendadak ada urusan.",
        targetHanzi = "我 临时 有 事。",
        targetPinyin = "Wǒ línshí yǒu shì.",
        wordChips = listOf("事。:shì.", "我:Wǒ", "临时:línshí", "有:yǒu"),
        correctAnswer = "我,临时,有,事。",
        illustrationRes = 0,
        audioToSpeak = "我临时有事。"
    ),

    Exercise(
        id = "u176_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu boleh datang kapan saja.",
        targetHanzi = "你 可以 随时 来。",
        targetPinyin = "Nǐ kěyǐ suíshí lái.",
        wordChips = listOf("随时:suíshí", "来。:lái.", "可以:kěyǐ", "你:Nǐ"),
        correctAnswer = "你,可以,随时,来。",
        audioToSpeak = "你可以随时来。"
    )
)

val bab176Stage5Part2Exercises = listOf(
    Exercise(
        id = "u176_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        targetTranslation = "kapan saja, sewaktu-waktu",
        correctAnswer = "kapan saja, sewaktu-waktu",
        audioToSpeak = "随时",
        pictureOptions = listOf(
            PictureOption("u176_s5_p2_opt1_1", "kapan saja, sewaktu-waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u176_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事先",
        targetPinyin = "shìxiān",
        targetTranslation = "sebelumnya, di muka",
        correctAnswer = "sebelumnya, di muka",
        audioToSpeak = "事先",
        pictureOptions = listOf(
            PictureOption("u176_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u176_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s5_p2_opt2_1", "sebelumnya, di muka", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u176_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "临时",
        targetPinyin = "línshí",
        targetTranslation = "sementara, mendadak",
        correctAnswer = "sementara, mendadak",
        audioToSpeak = "临时",
        pictureOptions = listOf(
            PictureOption("u176_s5_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s5_p2_q3_pc1_opt4", "sementara, mendadak", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u176_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s5_p2_m3_1", "临时", "línshí", "sementara, mendadak"),
            MatchPairItem("u176_s5_p2_m3_2", "随时", "suíshí", "kapan saja, sewaktu-waktu"),
            MatchPairItem("u176_s5_p2_m3_3", "事先", "shìxiān", "sebelumnya, di muka")
        )
    ),

    Exercise(
        id = "u176_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapan saja, sewaktu-waktu",
        sentenceWithBlank = "随时 (________)",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        correctAnswer = "suishi",
        keyboardKeys = listOf("s", "u", "i", "h", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "随时"
    ),

    Exercise(
        id = "u176_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya, di muka",
        sentenceWithBlank = "事先 (________)",
        targetHanzi = "事先",
        targetPinyin = "shìxiān",
        correctAnswer = "shixian",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "事先"
    ),

    Exercise(
        id = "u176_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "来 以前 请 事先 告诉 我。",
        targetPinyin = "Lái yǐqián qǐng shìxiān gàosu wǒ.",
        targetTranslation = "Sebelum datang, tolong beri tahu saya sebelumnya.",
        correctAnswer = "Sebelum datang, tolong beri tahu saya sebelumnya.",
        audioToSpeak = "来以前请事先告诉我。",
        options = listOf(
            "Sebelum datang, tolong beri tahu saya sebelumnya.",
            "Selama perjalanan saya sangat senang.",
            "Pagi dan malam cuacanya cukup sejuk.",
            "Kedua negara ini memiliki perbedaan waktu."
        )
    ),

    Exercise(
        id = "u176_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 问题 随时 给 我 打电话。",
        targetPinyin = "Yǒu wèntí suíshí gěi wǒ dǎdiànhuà.",
        targetTranslation = "Jika ada masalah, telepon saya kapan saja.",
        correctAnswer = "Jika ada masalah, telepon saya kapan saja.",
        illustrationRes = 0,
        audioToSpeak = "有问题随时给我打电话。",
        options = listOf(
            "Jika ada masalah, telepon saya kapan saja.",
            "Sebelum datang, tolong beri tahu saya sebelumnya.",
            "Semua orang tiba berturut-turut.",
            "Pekerjaan tahun ini sangat lancar."
        )
    ),

    Exercise(
        id = "u176_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum datang, tolong beri tahu saya sebelumnya.",
        targetHanzi = "来 以前 请 事先 告诉 我。",
        targetPinyin = "Lái yǐqián qǐng shìxiān gàosu wǒ.",
        wordChips = listOf("以前:yǐqián", "告诉:gàosu", "我。:wǒ.", "事先:shìxiān", "来:Lái", "请:qǐng"),
        correctAnswer = "来,以前,请,事先,告诉,我。",
        illustrationRes = 0,
        audioToSpeak = "来以前请事先告诉我。"
    ),

    Exercise(
        id = "u176_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada masalah, telepon saya kapan saja.",
        targetHanzi = "有 问题 随时 给 我 打电话。",
        targetPinyin = "Yǒu wèntí suíshí gěi wǒ dǎdiànhuà.",
        wordChips = listOf("给:gěi", "我:wǒ", "打电话。:dǎdiànhuà.", "问题:wèntí", "有:Yǒu", "随时:suíshí"),
        correctAnswer = "有,问题,随时,给,我,打电话。",
        audioToSpeak = "有问题随时给我打电话。"
    )
)
