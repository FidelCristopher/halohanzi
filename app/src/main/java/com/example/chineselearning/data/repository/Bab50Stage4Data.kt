package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 4: Setengah Hari, Kemarin Lusa & Dua Tahun Lalu
 * Kosakata: 半天 (bàntiān), 前天 (qiántiān), 前年 (qiánnián)
 */

val bab50Stage4Part1Exercises = listOf(
    Exercise(
        id = "u50_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在门口等了半天",
        targetPinyin = "Wǒzài ménkǒu děng le bàntiān",
        targetTranslation = "Saya sudah menunggu lama di depan pintu.",
        dialogueSpeakerText = "前天刚下过一场大雨",
        dialogueSpeakerPinyin = "Qiántiān gāngxià guòyì chǎng dàyǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("等:děng", "了:le", "门口:ménkǒu", "半天:bàntiān", "我在:Wǒzài"),
        correctAnswer = "我在,门口,等,了,半天",
        audioToSpeak = "我在门口等了半天。"
    ),
    Exercise(
        id = "u50_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前天刚下过一场大雨",
        targetPinyin = "Qiántiān gāngxià guòyì chǎng dàyǔ",
        targetTranslation = "Kemarin lusa baru saja turun hujan deras.",
        dialogueSpeakerText = "我在门口等了半天",
        dialogueSpeakerPinyin = "Wǒzài ménkǒu děng le bàntiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("前天:Qiántiān", "大雨:dàyǔ", "过一:guòyì", "刚下:gāngxià", "场:chǎng"),
        correctAnswer = "前天,刚下,过一,场,大雨",
        audioToSpeak = "前天刚下过一场大雨。"
    ),
    Exercise(
        id = "u50_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在门口等了半天",
        targetPinyin = "Wǒzài ménkǒu děng le bàntiān",
        targetTranslation = "Saya sudah menunggu lama di depan pintu.",
        sentenceWithBlank = "____ 门口 等 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我在:Wǒzài", "半天:bàntiān", "等:děng", "了:le"),
        correctAnswer = "我在,半天",
        audioToSpeak = "我在门口等了半天。"
    ),
    Exercise(
        id = "u50_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前天刚下过一场大雨",
        targetPinyin = "Qiántiān gāngxià guòyì chǎng dàyǔ",
        targetTranslation = "Kemarin lusa baru saja turun hujan deras.",
        sentenceWithBlank = "____ 刚下 过一 场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前天:Qiántiān", "大雨:dàyǔ", "过一:guòyì", "刚下:gāngxià"),
        correctAnswer = "前天,大雨",
        audioToSpeak = "前天刚下过一场大雨。"
    ),
    Exercise(
        id = "u50_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        targetTranslation = "setengah hari / lama",
        correctAnswer = "setengah hari / lama",
        audioToSpeak = "半天",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u50_s4_p1_p1_1", "setengah hari / lama", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u50_s4_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u50_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        targetTranslation = "kemarin lusa",
        correctAnswer = "kemarin lusa",
        audioToSpeak = "前天",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_p2_1", "kemarin lusa", "", R.drawable.art_cal_today, true),
            PictureOption("u50_s4_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u50_s4_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u50_s4_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u50_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_q3_pc1_opt3", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s4_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u50_s4_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u50_s4_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u50_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u50_s4_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s4_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u50_s4_p1_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u50_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p1_q3_1", "半天", "bàntiān", "setengah hari / lama"),
            MatchPairItem("u50_s4_p1_q3_2", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s4_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s4_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah hari / lama",
        sentenceWithBlank = "半天 (________)",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        correctAnswer = "bantian",
        keyboardKeys = listOf("b", "a", "n", "t", "i", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "半天"
    ),
    Exercise(
        id = "u50_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemarin lusa",
        sentenceWithBlank = "前天 (________)",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        correctAnswer = "qiantian",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前天"
    ),
    Exercise(
        id = "u50_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 门口 等 了 半天",
        targetPinyin = "Wǒzài ménkǒu děng le bàntiān",
        targetTranslation = "Saya sudah menunggu lama di depan pintu.",
        options = listOf(
            "Saya sudah menunggu lama di depan pintu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah menunggu lama di depan pintu.",
        audioToSpeak = "我在门口等了半天。"
    ),
    Exercise(
        id = "u50_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前天 刚下 过一 场 大雨",
        targetPinyin = "Qiántiān gāngxià guòyì chǎng dàyǔ",
        targetTranslation = "Kemarin lusa baru saja turun hujan deras.",
        options = listOf(
            "Kemarin lusa baru saja turun hujan deras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemarin lusa baru saja turun hujan deras.",
        audioToSpeak = "前天刚下过一场大雨。"
    ),
    Exercise(
        id = "u50_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我在 门口 等 了 半天",
        targetPinyin = "Wǒzài ménkǒu děng le bàntiān",
        targetTranslation = "Saya sudah menunggu lama di depan pintu.",
        sentenceWithBlank = "Arti dari 「半天」 adalah ________.",
        options = listOf("kemudian", "setengah hari", "dahulu", "setelah"),
        correctAnswer = "setengah hari",
        audioToSpeak = "我在门口等了半天。"
    ),
    Exercise(
        id = "u50_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah menunggu lama di depan pintu.",
        targetHanzi = "我在 门口 等 了 半天",
        targetPinyin = "Wǒzài ménkǒu děng le bàntiān",
        wordChips = listOf("等:děng", "了:le", "门口:ménkǒu", "半天:bàntiān", "我在:Wǒzài"),
        correctAnswer = "我在,门口,等,了,半天",
        illustrationRes = 0,
        audioToSpeak = "我在门口等了半天。"
    ),
    Exercise(
        id = "u50_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kemarin lusa baru saja turun hujan deras.",
        targetHanzi = "前天 刚下 过一 场 大雨",
        targetPinyin = "Qiántiān gāngxià guòyì chǎng dàyǔ",
        wordChips = listOf("前天:Qiántiān", "大雨:dàyǔ", "过一:guòyì", "刚下:gāngxià", "场:chǎng"),
        correctAnswer = "前天,刚下,过一,场,大雨",
        audioToSpeak = "前天刚下过一场大雨。"
    )
)

val bab50Stage4Part2Exercises = listOf(
    Exercise(
        id = "u50_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        targetTranslation = "kemarin lusa",
        correctAnswer = "kemarin lusa",
        audioToSpeak = "前天",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u50_s4_p2_p1_1", "kemarin lusa", "", R.drawable.art_cal_today, true),
            PictureOption("u50_s4_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u50_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u50_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        targetTranslation = "dua tahun lalu",
        correctAnswer = "dua tahun lalu",
        audioToSpeak = "前年",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u50_s4_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u50_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s4_p2_p2_1", "dua tahun lalu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u50_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u50_s4_p2_q3_pc1_opt4", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s4_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s4_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u50_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s4_p2_q3_pc2_opt1", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s4_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s4_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u50_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p2_q3_1", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s4_p2_q3_2", "前年", "qiánnián", "dua tahun lalu"),
            MatchPairItem("u50_s4_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s4_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemarin lusa",
        sentenceWithBlank = "前天 (________)",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        correctAnswer = "qiantian",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前天"
    ),
    Exercise(
        id = "u50_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lalu",
        sentenceWithBlank = "前年 (________)",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        correctAnswer = "qiannian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "前年"
    ),
    Exercise(
        id = "u50_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 合照是 前年夏天 我们去 云南旅游 时拍的",
        targetPinyin = "Zhèzhāng hézhàoshì qiánniánxiàtiān wǒmenqù Yúnnánlǚyóu shípāide",
        targetTranslation = "Foto bersama ini diambil dua tahun lalu saat kami berwisata ke Yunnan.",
        options = listOf(
            "Foto bersama ini diambil dua tahun lalu saat kami berwisata ke Yunnan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Foto bersama ini diambil dua tahun lalu saat kami berwisata ke Yunnan.",
        audioToSpeak = "这张合照是前年夏天我们去云南旅游时拍的。"
    ),
    Exercise(
        id = "u50_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我找了 半天 钥匙才 发现原来 它就放在 桌面上",
        targetPinyin = "Wǒzhǎole bàntiān yàoshicái fāxiànyuánlái tājiùfàngzài zhuōmiànshàng",
        targetTranslation = "Saya mencari kunci cukup lama baru sadar ternyata tergeletak di atas meja.",
        options = listOf(
            "Saya mencari kunci cukup lama baru sadar ternyata tergeletak di atas meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mencari kunci cukup lama baru sadar ternyata tergeletak di atas meja.",
        audioToSpeak = "我找了半天钥匙才发现原来它就放在桌面上。"
    ),
    Exercise(
        id = "u50_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这张 合照是 前年夏天 我们去 云南旅游 时拍的",
        targetPinyin = "Zhèzhāng hézhàoshì qiánniánxiàtiān wǒmenqù Yúnnánlǚyóu shípāide",
        targetTranslation = "Foto bersama ini diambil dua tahun lalu saat kami berwisata ke Yunnan.",
        sentenceWithBlank = "Arti dari 「前天」 adalah ________.",
        options = listOf("setelah", "dahulu", "kemarin lusa", "kemudian"),
        correctAnswer = "kemarin lusa",
        audioToSpeak = "这张合照是前年夏天我们去云南旅游时拍的。"
    ),
    Exercise(
        id = "u50_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto bersama ini diambil dua tahun lalu saat kami berwisata ke Yunnan.",
        targetHanzi = "这张 合照是 前年夏天 我们去 云南旅游 时拍的",
        targetPinyin = "Zhèzhāng hézhàoshì qiánniánxiàtiān wǒmenqù Yúnnánlǚyóu shípāide",
        wordChips = listOf("我们去:wǒmenqù", "合照是:hézhàoshì", "云南旅游:Yúnnánlǚyóu", "这张:Zhèzhāng", "时拍的:shípāide", "前年夏天:qiánniánxiàtiān"),
        correctAnswer = "这张,合照是,前年夏天,我们去,云南旅游,时拍的",
        illustrationRes = 0,
        audioToSpeak = "这张合照是前年夏天我们去云南旅游时拍的。"
    ),
    Exercise(
        id = "u50_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya mencari kunci cukup lama baru sadar ternyata tergeletak di atas meja.",
        targetHanzi = "我找了 半天 钥匙才 发现原来 它就放在 桌面上",
        targetPinyin = "Wǒzhǎole bàntiān yàoshicái fāxiànyuánlái tājiùfàngzài zhuōmiànshàng",
        wordChips = listOf("它就放在:tājiùfàngzài", "桌面上:zhuōmiànshàng", "我找了:Wǒzhǎole", "钥匙才:yàoshicái", "半天:bàntiān", "发现原来:fāxiànyuánlái"),
        correctAnswer = "我找了,半天,钥匙才,发现原来,它就放在,桌面上",
        audioToSpeak = "我找了半天钥匙才发现原来它就放在桌面上。"
    )
)
