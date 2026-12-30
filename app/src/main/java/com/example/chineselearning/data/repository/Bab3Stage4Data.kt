package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 4: Dua (Kuantitas) & Nol
 * Kosakata: 两 (liǎng), 零 (líng)
 */

val bab3Stage4Part1Exercises = listOf(
    Exercise(
        id = "u3_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有两个哥哥",
        targetPinyin = "Wǒ yǒu liǎng gè gēge",
        targetTranslation = "Saya punya dua kakak laki-laki.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("哥哥:gēge", "我:Wǒ", "个:gè", "有:yǒu", "两:liǎng"),
        correctAnswer = "我,有,两,个,哥哥",
        audioToSpeak = "我有两个哥哥。"
    ),
    Exercise(
        id = "u3_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天气温零度",
        targetPinyin = "Jīntiān qìwēn líng dù",
        targetTranslation = "Suhu hari ini nol derajat.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "零:líng", "度:dù", "气温:qìwēn"),
        correctAnswer = "今天,气温,零,度",
        audioToSpeak = "今天气温零度。"
    ),
    Exercise(
        id = "u3_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有两个哥哥",
        targetPinyin = "Wǒ yǒu liǎng gè gēge",
        targetTranslation = "Saya punya dua kakak laki-laki.",
        sentenceWithBlank = "____ 有 两 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "哥哥:gēge", "个:gè", "有:yǒu"),
        correctAnswer = "我,哥哥",
        audioToSpeak = "我有两个哥哥。"
    ),
    Exercise(
        id = "u3_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天气温零度",
        targetPinyin = "Jīntiān qìwēn líng dù",
        targetTranslation = "Suhu hari ini nol derajat.",
        sentenceWithBlank = "____ 气温 零 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "度:dù", "零:líng", "气温:qìwēn"),
        correctAnswer = "今天,度",
        audioToSpeak = "今天气温零度。"
    ),
    Exercise(
        id = "u3_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        targetTranslation = "dua (kuantitas)",
        correctAnswer = "dua (kuantitas)",
        audioToSpeak = "两",
        pictureOptions = listOf(
            PictureOption("u3_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u3_s4_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u3_s4_p1_p1_1", "dua (kuantitas)", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零",
        targetPinyin = "líng",
        targetTranslation = "nol",
        correctAnswer = "nol",
        audioToSpeak = "零",
        pictureOptions = listOf(
            PictureOption("u3_s4_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u3_s4_p1_p2_1", "nol", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u3_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u3_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s4_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u3_s4_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u3_s4_p1_q3_pc1_opt1", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s4_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u3_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s4_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u3_s4_p1_q3_pc2_opt1", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s4_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u3_s4_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u3_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s4_p1_q3_1", "两", "liǎng", "dua (kuantitas)"),
            MatchPairItem("u3_s4_p1_q3_2", "零", "líng", "nol"),
            MatchPairItem("u3_s4_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s4_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua (kuantitas)",
        sentenceWithBlank = "两 (________)",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "两"
    ),
    Exercise(
        id = "u3_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nol",
        sentenceWithBlank = "零 (________)",
        targetHanzi = "零",
        targetPinyin = "líng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "零"
    ),
    Exercise(
        id = "u3_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 两 个 哥哥",
        targetPinyin = "Wǒ yǒu liǎng gè gēge",
        targetTranslation = "Saya punya dua kakak laki-laki.",
        options = listOf(
            "Saya punya dua kakak laki-laki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya punya dua kakak laki-laki.",
        audioToSpeak = "我有两个哥哥。"
    ),
    Exercise(
        id = "u3_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 气温 零 度",
        targetPinyin = "Jīntiān qìwēn líng dù",
        targetTranslation = "Suhu hari ini nol derajat.",
        options = listOf(
            "Suhu hari ini nol derajat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suhu hari ini nol derajat.",
        audioToSpeak = "今天气温零度。"
    ),
    Exercise(
        id = "u3_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 有 两 个 哥哥",
        targetPinyin = "Wǒ yǒu liǎng gè gēge",
        targetTranslation = "Saya punya dua kakak laki-laki.",
        sentenceWithBlank = "Saya punya ________ kakak laki-laki.",
        options = listOf("dua (kuantitas)", "dua", "tiga", "satu"),
        correctAnswer = "dua (kuantitas)",
        audioToSpeak = "我有两个哥哥。"
    ),
    Exercise(
        id = "u3_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya dua kakak laki-laki.",
        targetHanzi = "我 有 两 个 哥哥",
        targetPinyin = "Wǒ yǒu liǎng gè gēge",
        wordChips = listOf("哥哥:gēge", "我:Wǒ", "个:gè", "有:yǒu", "两:liǎng"),
        correctAnswer = "我,有,两,个,哥哥",
        illustrationRes = 0,
        audioToSpeak = "我有两个哥哥。"
    ),
    Exercise(
        id = "u3_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suhu hari ini nol derajat.",
        targetHanzi = "今天 气温 零 度",
        targetPinyin = "Jīntiān qìwēn líng dù",
        wordChips = listOf("今天:Jīntiān", "零:líng", "度:dù", "气温:qìwēn"),
        correctAnswer = "今天,气温,零,度",
        audioToSpeak = "今天气温零度。"
    )
)

val bab3Stage4Part2Exercises = listOf(
    Exercise(
        id = "u3_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        targetTranslation = "dua (kuantitas)",
        correctAnswer = "dua (kuantitas)",
        audioToSpeak = "两",
        pictureOptions = listOf(
            PictureOption("u3_s4_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u3_s4_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u3_s4_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u3_s4_p2_p1_1", "dua (kuantitas)", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零",
        targetPinyin = "líng",
        targetTranslation = "nol",
        correctAnswer = "nol",
        audioToSpeak = "零",
        pictureOptions = listOf(
            PictureOption("u3_s4_p2_p2_1", "nol", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s4_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u3_s4_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u3_s4_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u3_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s4_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u3_s4_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u3_s4_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u3_s4_p2_q3_pc1_opt1", "satu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s4_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u3_s4_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u3_s4_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u3_s4_p2_q3_pc2_opt1", "dua", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s4_p2_q3_1", "两", "liǎng", "dua (kuantitas)"),
            MatchPairItem("u3_s4_p2_q3_2", "零", "líng", "nol"),
            MatchPairItem("u3_s4_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s4_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua (kuantitas)",
        sentenceWithBlank = "两 (________)",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "两"
    ),
    Exercise(
        id = "u3_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nol",
        sentenceWithBlank = "零 (________)",
        targetHanzi = "零",
        targetPinyin = "líng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "零"
    ),
    Exercise(
        id = "u3_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请给 我们 来 两 碗 米饭",
        targetPinyin = "Qǐnggěi wǒmen lái liǎng wǎn mǐfàn",
        targetTranslation = "Tolong beri kami dua mangkuk nasi.",
        options = listOf(
            "Tolong beri kami dua mangkuk nasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong beri kami dua mangkuk nasi.",
        audioToSpeak = "请给我们来两碗米饭。"
    ),
    Exercise(
        id = "u3_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 手机 尾号 是零 八 五",
        targetPinyin = "Wǒ shǒujī wěihào shìlíng bā wǔ",
        targetTranslation = "Tiga digit terakhir nomor ponsel saya nol delapan lima.",
        options = listOf(
            "Tiga digit terakhir nomor ponsel saya nol delapan lima.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tiga digit terakhir nomor ponsel saya nol delapan lima.",
        audioToSpeak = "我手机尾号是零八五。"
    ),
    Exercise(
        id = "u3_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请给 我们 来 两 碗 米饭",
        targetPinyin = "Qǐnggěi wǒmen lái liǎng wǎn mǐfàn",
        targetTranslation = "Tolong beri kami dua mangkuk nasi.",
        sentenceWithBlank = "Tolong beri kami ________ mangkuk nasi.",
        options = listOf("tiga", "satu", "dua", "dua (kuantitas)"),
        correctAnswer = "dua (kuantitas)",
        audioToSpeak = "请给我们来两碗米饭。"
    ),
    Exercise(
        id = "u3_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beri kami dua mangkuk nasi.",
        targetHanzi = "请给 我们 来 两 碗 米饭",
        targetPinyin = "Qǐnggěi wǒmen lái liǎng wǎn mǐfàn",
        wordChips = listOf("请给:Qǐnggěi", "碗:wǎn", "来:lái", "米饭:mǐfàn", "我们:wǒmen", "两:liǎng"),
        correctAnswer = "请给,我们,来,两,碗,米饭",
        illustrationRes = 0,
        audioToSpeak = "请给我们来两碗米饭。"
    ),
    Exercise(
        id = "u3_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tiga digit terakhir nomor ponsel saya nol delapan lima.",
        targetHanzi = "我 手机 尾号 是零 八 五",
        targetPinyin = "Wǒ shǒujī wěihào shìlíng bā wǔ",
        wordChips = listOf("我:Wǒ", "是零:shìlíng", "手机:shǒujī", "尾号:wěihào", "八:bā", "五:wǔ"),
        correctAnswer = "我,手机,尾号,是零,八,五",
        audioToSpeak = "我手机尾号是零八五。"
    )
)
