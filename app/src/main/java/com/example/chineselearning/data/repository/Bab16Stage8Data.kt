package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 8: Juga, Bagaimana & Sampai Jumpa
 * Kosakata: 也 (yě), 怎么 (zěnme), 再见 (zàijiàn)
 */

val bab16Stage8Part1Exercises = listOf(
    Exercise(
        id = "u16_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我也想去看",
        targetPinyin = "Wǒ yě xiǎng qù kàn",
        targetTranslation = "Saya juga ingin pergi melihat.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("也:yě", "想:xiǎng", "去:qù", "看:kàn", "我:Wǒ"),
        correctAnswer = "我,也,想,去,看",
        audioToSpeak = "我也想去看。"
    ),
    Exercise(
        id = "u16_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个汉字怎么写",
        targetPinyin = "Zhège Hànzì zěnme xiě",
        targetTranslation = "Aksara Hanzi ini bagaimana cara menulisnya?",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "怎么:zěnme", "汉字:Hànzì", "写:xiě"),
        correctAnswer = "这个,汉字,怎么,写",
        audioToSpeak = "这个汉字怎么写。"
    ),
    Exercise(
        id = "u16_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我也想去看",
        targetPinyin = "Wǒ yě xiǎng qù kàn",
        targetTranslation = "Saya juga ingin pergi melihat.",
        sentenceWithBlank = "____ 也 想 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "看:kàn", "也:yě", "想:xiǎng"),
        correctAnswer = "我,看",
        audioToSpeak = "我也想去看。"
    ),
    Exercise(
        id = "u16_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个汉字怎么写",
        targetPinyin = "Zhège Hànzì zěnme xiě",
        targetTranslation = "Aksara Hanzi ini bagaimana cara menulisnya?",
        sentenceWithBlank = "____ 汉字 怎么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "写:xiě", "怎么:zěnme", "汉字:Hànzì"),
        correctAnswer = "这个,写",
        audioToSpeak = "这个汉字怎么写。"
    ),
    Exercise(
        id = "u16_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "也",
        targetPinyin = "yě",
        targetTranslation = "juga",
        correctAnswer = "juga",
        audioToSpeak = "也",
        pictureOptions = listOf(
            PictureOption("u16_s8_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u16_s8_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u16_s8_p1_p1_1", "juga", "", R.drawable.art_edu_study, true),
            PictureOption("u16_s8_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u16_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么",
        targetPinyin = "zěnme",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么",
        pictureOptions = listOf(
            PictureOption("u16_s8_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s8_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u16_s8_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s8_p1_p2_1", "bagaimana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u16_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s8_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u16_s8_p1_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s8_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u16_s8_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u16_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s8_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u16_s8_p1_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s8_p1_q3_pc2_opt4", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s8_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u16_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s8_p1_q3_1", "也", "yě", "juga"),
            MatchPairItem("u16_s8_p1_q3_2", "怎么", "zěnme", "bagaimana"),
            MatchPairItem("u16_s8_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s8_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juga",
        sentenceWithBlank = "也 (________)",
        targetHanzi = "也",
        targetPinyin = "yě",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "也"
    ),
    Exercise(
        id = "u16_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎么 (________)",
        targetHanzi = "怎么",
        targetPinyin = "zěnme",
        correctAnswer = "zenme",
        keyboardKeys = listOf("z", "e", "n", "m", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "怎么"
    ),
    Exercise(
        id = "u16_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 也 想 去 看",
        targetPinyin = "Wǒ yě xiǎng qù kàn",
        targetTranslation = "Saya juga ingin pergi melihat.",
        options = listOf(
            "Saya juga ingin pergi melihat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya juga ingin pergi melihat.",
        audioToSpeak = "我也想去看。"
    ),
    Exercise(
        id = "u16_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 汉字 怎么 写",
        targetPinyin = "Zhège Hànzì zěnme xiě",
        targetTranslation = "Aksara Hanzi ini bagaimana cara menulisnya?",
        options = listOf(
            "Aksara Hanzi ini bagaimana cara menulisnya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aksara Hanzi ini bagaimana cara menulisnya?",
        audioToSpeak = "这个汉字怎么写。"
    ),
    Exercise(
        id = "u16_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 也 想 去 看",
        targetPinyin = "Wǒ yě xiǎng qù kàn",
        targetTranslation = "Saya juga ingin pergi melihat.",
        sentenceWithBlank = "Saya ________ ingin pergi melihat.",
        options = listOf("juga", "berobat", "sakit", "rumah sakit"),
        correctAnswer = "juga",
        audioToSpeak = "我也想去看。"
    ),
    Exercise(
        id = "u16_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya juga ingin pergi melihat.",
        targetHanzi = "我 也 想 去 看",
        targetPinyin = "Wǒ yě xiǎng qù kàn",
        wordChips = listOf("也:yě", "想:xiǎng", "去:qù", "看:kàn", "我:Wǒ"),
        correctAnswer = "我,也,想,去,看",
        illustrationRes = 0,
        audioToSpeak = "我也想去看。"
    ),
    Exercise(
        id = "u16_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aksara Hanzi ini bagaimana cara menulisnya?",
        targetHanzi = "这个 汉字 怎么 写",
        targetPinyin = "Zhège Hànzì zěnme xiě",
        wordChips = listOf("这个:Zhège", "怎么:zěnme", "汉字:Hànzì", "写:xiě"),
        correctAnswer = "这个,汉字,怎么,写",
        audioToSpeak = "这个汉字怎么写。"
    )
)

val bab16Stage8Part2Exercises = listOf(
    Exercise(
        id = "u16_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么",
        targetPinyin = "zěnme",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么",
        pictureOptions = listOf(
            PictureOption("u16_s8_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u16_s8_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u16_s8_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s8_p2_p1_1", "bagaimana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u16_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        targetTranslation = "sampai jumpa",
        correctAnswer = "sampai jumpa",
        audioToSpeak = "再见",
        pictureOptions = listOf(
            PictureOption("u16_s8_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u16_s8_p2_p2_1", "sampai jumpa", "", R.drawable.art_etq_bow, true),
            PictureOption("u16_s8_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u16_s8_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u16_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s8_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s8_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u16_s8_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u16_s8_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u16_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s8_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u16_s8_p2_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u16_s8_p2_q3_pc2_opt4", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s8_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u16_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s8_p2_q3_1", "怎么", "zěnme", "bagaimana"),
            MatchPairItem("u16_s8_p2_q3_2", "再见", "zàijiàn", "sampai jumpa"),
            MatchPairItem("u16_s8_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s8_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "怎么 (________)",
        targetHanzi = "怎么",
        targetPinyin = "zěnme",
        correctAnswer = "zenme",
        keyboardKeys = listOf("z", "e", "n", "m", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "怎么"
    ),
    Exercise(
        id = "u16_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampai jumpa",
        sentenceWithBlank = "再见 (________)",
        targetHanzi = "再见",
        targetPinyin = "zàijiàn",
        correctAnswer = "zaijian",
        keyboardKeys = listOf("z", "a", "i", "j", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "再见"
    ),
    Exercise(
        id = "u16_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你怎么 了 脸色 看起来 有点儿 累",
        targetPinyin = "Nǐzěnme le liǎnsè kànqǐlái yǒudiǎnr lèi",
        targetTranslation = "Kamu kenapa, wajahmu kelihatan agak lelah?",
        options = listOf(
            "Kamu kenapa, wajahmu kelihatan agak lelah?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu kenapa, wajahmu kelihatan agak lelah?",
        audioToSpeak = "你怎么了脸色看起来有点儿累。"
    ),
    Exercise(
        id = "u16_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "恭喜 完成 第一级 我们 下级 再见",
        targetPinyin = "Gōngxǐ wánchéng dìyījí wǒmen xiàjí zàijiàn",
        targetTranslation = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!",
        options = listOf(
            "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!",
        audioToSpeak = "恭喜完成第一级我们下级再见。"
    ),
    Exercise(
        id = "u16_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你怎么 了 脸色 看起来 有点儿 累",
        targetPinyin = "Nǐzěnme le liǎnsè kànqǐlái yǒudiǎnr lèi",
        targetTranslation = "Kamu kenapa, wajahmu kelihatan agak lelah?",
        sentenceWithBlank = "Arti dari 「怎么」 adalah ________.",
        options = listOf("sakit", "bagaimana", "rumah sakit", "berobat"),
        correctAnswer = "bagaimana",
        audioToSpeak = "你怎么了脸色看起来有点儿累。"
    ),
    Exercise(
        id = "u16_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu kenapa, wajahmu kelihatan agak lelah?",
        targetHanzi = "你怎么 了 脸色 看起来 有点儿 累",
        targetPinyin = "Nǐzěnme le liǎnsè kànqǐlái yǒudiǎnr lèi",
        wordChips = listOf("有点儿:yǒudiǎnr", "脸色:liǎnsè", "你怎么:Nǐzěnme", "看起来:kànqǐlái", "累:lèi", "了:le"),
        correctAnswer = "你怎么,了,脸色,看起来,有点儿,累",
        illustrationRes = 0,
        audioToSpeak = "你怎么了脸色看起来有点儿累。"
    ),
    Exercise(
        id = "u16_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selamat menuntaskan HSK 1, sampai jumpa di level berikutnya!",
        targetHanzi = "恭喜 完成 第一级 我们 下级 再见",
        targetPinyin = "Gōngxǐ wánchéng dìyījí wǒmen xiàjí zàijiàn",
        wordChips = listOf("再见:zàijiàn", "我们:wǒmen", "完成:wánchéng", "下级:xiàjí", "恭喜:Gōngxǐ", "第一级:dìyījí"),
        correctAnswer = "恭喜,完成,第一级,我们,下级,再见",
        audioToSpeak = "恭喜完成第一级我们下级再见。"
    )
)
