package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 3: Sore & Malam Hari
 * Kosakata: 下午 (xiàwǔ), 晚上 (wǎnshang)
 */

val bab5Stage3Part1Exercises = listOf(
    Exercise(
        id = "u5_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下午我去图书馆",
        targetPinyin = "Xiàwǔ wǒ qù túshūguǎn",
        targetTranslation = "Sore ini saya pergi ke perpustakaan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "下午:Xiàwǔ", "图书馆:túshūguǎn", "我:wǒ"),
        correctAnswer = "下午,我,去,图书馆",
        audioToSpeak = "下午我去图书馆。"
    ),
    Exercise(
        id = "u5_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上好吃饭了吗",
        targetPinyin = "Wǎnshang hǎochī fàn le ma",
        targetTranslation = "Selamat malam, sudah makan?",
        dialogueSpeakerText = "你好！很高兴见到你！",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ!",
        dialogueBlankIsFirst = false,
        wordChips = listOf("晚上:Wǎnshang", "饭:fàn", "好吃:hǎochī", "吗:ma", "了:le"),
        correctAnswer = "晚上,好吃,饭,了,吗",
        audioToSpeak = "晚上好吃饭了吗。"
    ),
    Exercise(
        id = "u5_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下午我去图书馆",
        targetPinyin = "Xiàwǔ wǒ qù túshūguǎn",
        targetTranslation = "Sore ini saya pergi ke perpustakaan.",
        sentenceWithBlank = "____ 我 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下午:Xiàwǔ", "图书馆:túshūguǎn", "去:qù", "我:wǒ"),
        correctAnswer = "下午,图书馆",
        audioToSpeak = "下午我去图书馆。"
    ),
    Exercise(
        id = "u5_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上好吃饭了吗",
        targetPinyin = "Wǎnshang hǎochī fàn le ma",
        targetTranslation = "Selamat malam, sudah makan?",
        sentenceWithBlank = "____ 好吃 饭 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "吗:ma", "饭:fàn", "好吃:hǎochī"),
        correctAnswer = "晚上,吗",
        audioToSpeak = "晚上好吃饭了吗。"
    ),
    Exercise(
        id = "u5_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下午",
        targetPinyin = "xiàwǔ",
        targetTranslation = "sore hari",
        correctAnswer = "sore hari",
        audioToSpeak = "下午",
        pictureOptions = listOf(
            PictureOption("u5_s3_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u5_s3_p1_p1_1", "sore hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u5_s3_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u5_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚上",
        targetPinyin = "wǎnshang",
        targetTranslation = "malam hari",
        correctAnswer = "malam hari",
        audioToSpeak = "晚上",
        pictureOptions = listOf(
            PictureOption("u5_s3_p1_p2_1", "malam hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u5_s3_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u5_s3_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u5_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s3_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u5_s3_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u5_s3_p1_q3_pc1_opt1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u5_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s3_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u5_s3_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u5_s3_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u5_s3_p1_q3_pc2_opt2", "pagi / awal", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s3_p1_q3_1", "下午", "xiàwǔ", "sore hari"),
            MatchPairItem("u5_s3_p1_q3_2", "晚上", "wǎnshang", "malam hari"),
            MatchPairItem("u5_s3_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s3_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sore hari",
        sentenceWithBlank = "下午 (________)",
        targetHanzi = "下午",
        targetPinyin = "xiàwǔ",
        correctAnswer = "xiawu",
        keyboardKeys = listOf("x", "i", "a", "w", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下午"
    ),
    Exercise(
        id = "u5_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam hari",
        sentenceWithBlank = "晚上 (________)",
        targetHanzi = "晚上",
        targetPinyin = "wǎnshang",
        correctAnswer = "wanshang",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "晚上"
    ),
    Exercise(
        id = "u5_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 我 去 图书馆",
        targetPinyin = "Xiàwǔ wǒ qù túshūguǎn",
        targetTranslation = "Sore ini saya pergi ke perpustakaan.",
        options = listOf(
            "Sore ini saya pergi ke perpustakaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore ini saya pergi ke perpustakaan.",
        audioToSpeak = "下午我去图书馆。"
    ),
    Exercise(
        id = "u5_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 好吃 饭 了 吗",
        targetPinyin = "Wǎnshang hǎochī fàn le ma",
        targetTranslation = "Selamat malam, sudah makan?",
        options = listOf(
            "Selamat malam, sudah makan?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat malam, sudah makan?",
        audioToSpeak = "晚上好吃饭了吗。"
    ),
    Exercise(
        id = "u5_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 我 去 图书馆",
        targetPinyin = "Xiàwǔ wǒ qù túshūguǎn",
        targetTranslation = "Sore ini saya pergi ke perpustakaan.",
        sentenceWithBlank = "Arti dari 「下午」 adalah ________.",
        options = listOf("sore hari", "pagi menjelang siang", "pagi hari", "pagi"),
        correctAnswer = "sore hari",
        audioToSpeak = "下午我去图书馆。"
    ),
    Exercise(
        id = "u5_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore ini saya pergi ke perpustakaan.",
        targetHanzi = "下午 我 去 图书馆",
        targetPinyin = "Xiàwǔ wǒ qù túshūguǎn",
        wordChips = listOf("去:qù", "下午:Xiàwǔ", "图书馆:túshūguǎn", "我:wǒ"),
        correctAnswer = "下午,我,去,图书馆",
        illustrationRes = 0,
        audioToSpeak = "下午我去图书馆。"
    ),
    Exercise(
        id = "u5_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selamat malam, sudah makan?",
        targetHanzi = "晚上 好吃 饭 了 吗",
        targetPinyin = "Wǎnshang hǎochī fàn le ma",
        wordChips = listOf("晚上:Wǎnshang", "饭:fàn", "好吃:hǎochī", "吗:ma", "了:le"),
        correctAnswer = "晚上,好吃,饭,了,吗",
        audioToSpeak = "晚上好吃饭了吗。"
    )
)

val bab5Stage3Part2Exercises = listOf(
    Exercise(
        id = "u5_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下午",
        targetPinyin = "xiàwǔ",
        targetTranslation = "sore hari",
        correctAnswer = "sore hari",
        audioToSpeak = "下午",
        pictureOptions = listOf(
            PictureOption("u5_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u5_s3_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u5_s3_p2_p1_1", "sore hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u5_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚上",
        targetPinyin = "wǎnshang",
        targetTranslation = "malam hari",
        correctAnswer = "malam hari",
        audioToSpeak = "晚上",
        pictureOptions = listOf(
            PictureOption("u5_s3_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u5_s3_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u5_s3_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u5_s3_p2_p2_1", "malam hari", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s3_p2_q3_pc1_opt4", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u5_s3_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u5_s3_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u5_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s3_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u5_s3_p2_q3_pc2_opt2", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s3_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u5_s3_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u5_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s3_p2_q3_1", "下午", "xiàwǔ", "sore hari"),
            MatchPairItem("u5_s3_p2_q3_2", "晚上", "wǎnshang", "malam hari"),
            MatchPairItem("u5_s3_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s3_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sore hari",
        sentenceWithBlank = "下午 (________)",
        targetHanzi = "下午",
        targetPinyin = "xiàwǔ",
        correctAnswer = "xiawu",
        keyboardKeys = listOf("x", "i", "a", "w", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下午"
    ),
    Exercise(
        id = "u5_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam hari",
        sentenceWithBlank = "晚上 (________)",
        targetHanzi = "晚上",
        targetPinyin = "wǎnshang",
        correctAnswer = "wanshang",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "晚上"
    ),
    Exercise(
        id = "u5_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 四点 我们 去 打 篮球",
        targetPinyin = "Xiàwǔ sìdiǎn wǒmen qù dǎ lánqiú",
        targetTranslation = "Pukul empat sore kita pergi main basket.",
        options = listOf(
            "Pukul empat sore kita pergi main basket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pukul empat sore kita pergi main basket.",
        audioToSpeak = "下午四点我们去打篮球。"
    ),
    Exercise(
        id = "u5_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 公园 里很 凉快 适合 散步",
        targetPinyin = "Wǎnshang gōngyuán lǐhěn liángkuai shìhé sànbù",
        targetTranslation = "Malam hari di taman sangat sejuk, cocok untuk jalan santai.",
        options = listOf(
            "Malam hari di taman sangat sejuk, cocok untuk jalan santai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam hari di taman sangat sejuk, cocok untuk jalan santai.",
        audioToSpeak = "晚上公园里很凉快适合散步。"
    ),
    Exercise(
        id = "u5_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 四点 我们 去 打 篮球",
        targetPinyin = "Xiàwǔ sìdiǎn wǒmen qù dǎ lánqiú",
        targetTranslation = "Pukul empat sore kita pergi main basket.",
        sentenceWithBlank = "Arti dari 「下午」 adalah ________.",
        options = listOf("sore hari", "pagi menjelang siang", "pagi", "pagi hari"),
        correctAnswer = "sore hari",
        audioToSpeak = "下午四点我们去打篮球。"
    ),
    Exercise(
        id = "u5_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pukul empat sore kita pergi main basket.",
        targetHanzi = "下午 四点 我们 去 打 篮球",
        targetPinyin = "Xiàwǔ sìdiǎn wǒmen qù dǎ lánqiú",
        wordChips = listOf("篮球:lánqiú", "四点:sìdiǎn", "下午:Xiàwǔ", "打:dǎ", "去:qù", "我们:wǒmen"),
        correctAnswer = "下午,四点,我们,去,打,篮球",
        illustrationRes = 0,
        audioToSpeak = "下午四点我们去打篮球。"
    ),
    Exercise(
        id = "u5_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam hari di taman sangat sejuk, cocok untuk jalan santai.",
        targetHanzi = "晚上 公园 里很 凉快 适合 散步",
        targetPinyin = "Wǎnshang gōngyuán lǐhěn liángkuai shìhé sànbù",
        wordChips = listOf("晚上:Wǎnshang", "适合:shìhé", "散步:sànbù", "凉快:liángkuai", "公园:gōngyuán", "里很:lǐhěn"),
        correctAnswer = "晚上,公园,里很,凉快,适合,散步",
        audioToSpeak = "晚上公园里很凉快适合散步。"
    )
)
