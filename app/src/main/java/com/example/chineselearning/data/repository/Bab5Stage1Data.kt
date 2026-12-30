package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 1: Pagi Hari & Pagi Sekali
 * Kosakata: 早上 (zǎoshang), 早 (zǎo)
 */

val bab5Stage1Part1Exercises = listOf(
    Exercise(
        id = "u5_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上好精神真好",
        targetPinyin = "Zǎoshang hǎo jīngshen zhēn hǎo",
        targetTranslation = "Selamat pagi, kelihatan segar sekali.",
        dialogueSpeakerText = "早上好！今天过得怎么样？",
        dialogueSpeakerPinyin = "Zǎoshang hǎo! Jīntiān guò de zěnmeyàng?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("真:zhēn", "早上:Zǎoshang", "精神:jīngshen", "好:hǎo", "好:hǎo"),
        correctAnswer = "早上,好,精神,真,好",
        audioToSpeak = "早上好精神真好。"
    ),
    Exercise(
        id = "u5_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天你来得真早",
        targetPinyin = "Jīntiān nǐ láide zhēn zǎo",
        targetTranslation = "Hari ini kamu datang pagi sekali.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "真:zhēn", "来得:láide", "今天:Jīntiān", "早:zǎo"),
        correctAnswer = "今天,你,来得,真,早",
        audioToSpeak = "今天你来得真早。"
    ),
    Exercise(
        id = "u5_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上好精神真好",
        targetPinyin = "Zǎoshang hǎo jīngshen zhēn hǎo",
        targetTranslation = "Selamat pagi, kelihatan segar sekali.",
        sentenceWithBlank = "____ 好 精神 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "好:hǎo", "真:zhēn", "精神:jīngshen"),
        correctAnswer = "早上,好",
        audioToSpeak = "早上好精神真好。"
    ),
    Exercise(
        id = "u5_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天你来得真早",
        targetPinyin = "Jīntiān nǐ láide zhēn zǎo",
        targetTranslation = "Hari ini kamu datang pagi sekali.",
        sentenceWithBlank = "____ 你 来得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "早:zǎo", "你:nǐ", "真:zhēn"),
        correctAnswer = "今天,早",
        audioToSpeak = "今天你来得真早。"
    ),
    Exercise(
        id = "u5_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s1_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u5_s1_p1_p1_1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u5_s1_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u5_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s1_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u5_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u5_s1_p1_p2_1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u5_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        targetTranslation = "pagi menjelang siang",
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "上午",
        pictureOptions = listOf(
            PictureOption("u5_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u5_s1_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u5_s1_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u5_s1_p1_q3_pc1_opt2", "pagi menjelang siang", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        targetTranslation = "tengah hari / siang",
        correctAnswer = "tengah hari / siang",
        audioToSpeak = "中午",
        pictureOptions = listOf(
            PictureOption("u5_s1_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u5_s1_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u5_s1_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u5_s1_p1_q3_pc2_opt1", "tengah hari / siang", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u5_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s1_p1_q3_1", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s1_p1_q3_2", "早", "zǎo", "pagi / awal"),
            MatchPairItem("u5_s1_p1_q3_3", "上午", "shàngwǔ", "pagi menjelang siang"),
            MatchPairItem("u5_s1_p1_q3_4", "中午", "zhōngwǔ", "tengah hari / siang")
        )
    ),
    Exercise(
        id = "u5_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi hari",
        sentenceWithBlank = "早上 (________)",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        correctAnswer = "zaoshang",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "n", "g", "e", "i", "u", "b", "d"),
        audioToSpeak = "早上"
    ),
    Exercise(
        id = "u5_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi / awal",
        sentenceWithBlank = "早 (________)",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "早"
    ),
    Exercise(
        id = "u5_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 好 精神 真 好",
        targetPinyin = "Zǎoshang hǎo jīngshen zhēn hǎo",
        targetTranslation = "Selamat pagi, kelihatan segar sekali.",
        options = listOf(
            "Selamat pagi, kelihatan segar sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat pagi, kelihatan segar sekali.",
        audioToSpeak = "早上好精神真好。"
    ),
    Exercise(
        id = "u5_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 你 来得 真 早",
        targetPinyin = "Jīntiān nǐ láide zhēn zǎo",
        targetTranslation = "Hari ini kamu datang pagi sekali.",
        options = listOf(
            "Hari ini kamu datang pagi sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini kamu datang pagi sekali.",
        audioToSpeak = "今天你来得真早。"
    ),
    Exercise(
        id = "u5_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早上 好 精神 真 好",
        targetPinyin = "Zǎoshang hǎo jīngshen zhēn hǎo",
        targetTranslation = "Selamat pagi, kelihatan segar sekali.",
        sentenceWithBlank = "Arti dari 「早上」 adalah ________.",
        options = listOf("tengah hari", "pagi menjelang siang", "pagi", "pagi hari"),
        correctAnswer = "pagi hari",
        audioToSpeak = "早上好精神真好。"
    ),
    Exercise(
        id = "u5_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat pagi, kelihatan segar sekali.",
        targetHanzi = "早上 好 精神 真 好",
        targetPinyin = "Zǎoshang hǎo jīngshen zhēn hǎo",
        wordChips = listOf("真:zhēn", "早上:Zǎoshang", "精神:jīngshen", "好:hǎo", "好:hǎo"),
        correctAnswer = "早上,好,精神,真,好",
        illustrationRes = 0,
        audioToSpeak = "早上好精神真好。"
    ),
    Exercise(
        id = "u5_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini kamu datang pagi sekali.",
        targetHanzi = "今天 你 来得 真 早",
        targetPinyin = "Jīntiān nǐ láide zhēn zǎo",
        wordChips = listOf("你:nǐ", "真:zhēn", "来得:láide", "今天:Jīntiān", "早:zǎo"),
        correctAnswer = "今天,你,来得,真,早",
        audioToSpeak = "今天你来得真早。"
    )
)

val bab5Stage1Part2Exercises = listOf(
    Exercise(
        id = "u5_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s1_p2_p1_1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u5_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u5_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u5_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s1_p2_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u5_s1_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u5_s1_p2_p2_1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u5_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        targetTranslation = "pagi menjelang siang",
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "上午",
        pictureOptions = listOf(
            PictureOption("u5_s1_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u5_s1_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u5_s1_p2_q3_pc1_opt3", "pagi menjelang siang", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u5_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        targetTranslation = "tengah hari / siang",
        correctAnswer = "tengah hari / siang",
        audioToSpeak = "中午",
        pictureOptions = listOf(
            PictureOption("u5_s1_p2_q3_pc2_opt3", "tengah hari / siang", "", R.drawable.art_pos_in, true),
            PictureOption("u5_s1_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u5_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u5_s1_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u5_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s1_p2_q3_1", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s1_p2_q3_2", "早", "zǎo", "pagi / awal"),
            MatchPairItem("u5_s1_p2_q3_3", "上午", "shàngwǔ", "pagi menjelang siang"),
            MatchPairItem("u5_s1_p2_q3_4", "中午", "zhōngwǔ", "tengah hari / siang")
        )
    ),
    Exercise(
        id = "u5_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi hari",
        sentenceWithBlank = "早上 (________)",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        correctAnswer = "zaoshang",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "n", "g", "e", "i", "u", "b", "d"),
        audioToSpeak = "早上"
    ),
    Exercise(
        id = "u5_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi / awal",
        sentenceWithBlank = "早 (________)",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "早"
    ),
    Exercise(
        id = "u5_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 早上 都喝 一杯 水",
        targetPinyin = "Wǒ měitiān zǎoshang dōuhē yìbēi shuǐ",
        targetTranslation = "Saya setiap pagi selalu minum segelas air.",
        options = listOf(
            "Saya setiap pagi selalu minum segelas air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap pagi selalu minum segelas air.",
        audioToSpeak = "我每天早上都喝一杯水。"
    ),
    Exercise(
        id = "u5_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早睡 早起 对 身体 很 好",
        targetPinyin = "Zǎoshuì zǎoqǐ duì shēntǐ hěn hǎo",
        targetTranslation = "Tidur awal dan bangun pagi sangat baik bagi tubuh.",
        options = listOf(
            "Tidur awal dan bangun pagi sangat baik bagi tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidur awal dan bangun pagi sangat baik bagi tubuh.",
        audioToSpeak = "早睡早起对身体很好。"
    ),
    Exercise(
        id = "u5_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 每天 早上 都喝 一杯 水",
        targetPinyin = "Wǒ měitiān zǎoshang dōuhē yìbēi shuǐ",
        targetTranslation = "Saya setiap pagi selalu minum segelas air.",
        sentenceWithBlank = "Arti dari 「早上」 adalah ________.",
        options = listOf("pagi", "pagi hari", "pagi menjelang siang", "tengah hari"),
        correctAnswer = "pagi hari",
        audioToSpeak = "我每天早上都喝一杯水。"
    ),
    Exercise(
        id = "u5_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap pagi selalu minum segelas air.",
        targetHanzi = "我 每天 早上 都喝 一杯 水",
        targetPinyin = "Wǒ měitiān zǎoshang dōuhē yìbēi shuǐ",
        wordChips = listOf("一杯:yìbēi", "早上:zǎoshang", "都喝:dōuhē", "我:Wǒ", "每天:měitiān", "水:shuǐ"),
        correctAnswer = "我,每天,早上,都喝,一杯,水",
        illustrationRes = 0,
        audioToSpeak = "我每天早上都喝一杯水。"
    ),
    Exercise(
        id = "u5_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidur awal dan bangun pagi sangat baik bagi tubuh.",
        targetHanzi = "早睡 早起 对 身体 很 好",
        targetPinyin = "Zǎoshuì zǎoqǐ duì shēntǐ hěn hǎo",
        wordChips = listOf("身体:shēntǐ", "对:duì", "好:hǎo", "早起:zǎoqǐ", "早睡:Zǎoshuì", "很:hěn"),
        correctAnswer = "早睡,早起,对,身体,很,好",
        audioToSpeak = "早睡早起对身体很好。"
    )
)
