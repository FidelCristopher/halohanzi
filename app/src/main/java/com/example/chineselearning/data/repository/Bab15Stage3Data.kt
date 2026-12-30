package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 3: Silakan & Permisi Tanya
 * Kosakata: 请 (qǐng), 请问 (qǐngwèn)
 */

val bab15Stage3Part1Exercises = listOf(
    Exercise(
        id = "u15_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请进请坐喝茶",
        targetPinyin = "Qǐng jìn qǐng zuò hēchá",
        targetTranslation = "Silakan masuk, silakan duduk minum teh.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坐:zuò", "喝茶:hēchá", "请:Qǐng", "请:qǐng", "进:jìn"),
        correctAnswer = "请,进,请,坐,喝茶",
        audioToSpeak = "请进请坐喝茶。"
    ),
    Exercise(
        id = "u15_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问地铁站怎么走",
        targetPinyin = "Qǐngwèn dìtiězhàn zěnme zǒu",
        targetTranslation = "Permisi, bagaimana jalan ke stasiun MRT?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("地铁站:dìtiězhàn", "请问:Qǐngwèn", "走:zǒu", "怎么:zěnme"),
        correctAnswer = "请问,地铁站,怎么,走",
        audioToSpeak = "请问地铁站怎么走。"
    ),
    Exercise(
        id = "u15_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请进请坐喝茶",
        targetPinyin = "Qǐng jìn qǐng zuò hēchá",
        targetTranslation = "Silakan masuk, silakan duduk minum teh.",
        sentenceWithBlank = "____ 进 请 坐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "喝茶:hēchá", "坐:zuò", "进:jìn"),
        correctAnswer = "请,喝茶",
        audioToSpeak = "请进请坐喝茶。"
    ),
    Exercise(
        id = "u15_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问地铁站怎么走",
        targetPinyin = "Qǐngwèn dìtiězhàn zěnme zǒu",
        targetTranslation = "Permisi, bagaimana jalan ke stasiun MRT?",
        sentenceWithBlank = "____ 地铁站 怎么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "走:zǒu", "地铁站:dìtiězhàn", "怎么:zěnme"),
        correctAnswer = "请问,走",
        audioToSpeak = "请问地铁站怎么走。"
    ),
    Exercise(
        id = "u15_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请",
        targetPinyin = "qǐng",
        targetTranslation = "silakan / tolong",
        correctAnswer = "silakan / tolong",
        audioToSpeak = "请",
        pictureOptions = listOf(
            PictureOption("u15_s3_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u15_s3_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u15_s3_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s3_p1_p1_1", "silakan / tolong", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u15_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请问",
        targetPinyin = "qǐngwèn",
        targetTranslation = "permisi tanya",
        correctAnswer = "permisi tanya",
        audioToSpeak = "请问",
        pictureOptions = listOf(
            PictureOption("u15_s3_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u15_s3_p1_p2_1", "permisi tanya", "", R.drawable.art_etq_bow, true),
            PictureOption("u15_s3_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u15_s3_p1_p2_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u15_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s3_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u15_s3_p1_q3_pc1_opt4", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s3_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u15_s3_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u15_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s3_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u15_s3_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u15_s3_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u15_s3_p1_q3_pc2_opt4", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s3_p1_q3_1", "请", "qǐng", "silakan / tolong"),
            MatchPairItem("u15_s3_p1_q3_2", "请问", "qǐngwèn", "permisi tanya"),
            MatchPairItem("u15_s3_p1_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s3_p1_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "silakan / tolong",
        sentenceWithBlank = "请 (________)",
        targetHanzi = "请",
        targetPinyin = "qǐng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "请"
    ),
    Exercise(
        id = "u15_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permisi tanya",
        sentenceWithBlank = "请问 (________)",
        targetHanzi = "请问",
        targetPinyin = "qǐngwèn",
        correctAnswer = "qingwen",
        keyboardKeys = listOf("q", "i", "n", "g", "w", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "请问"
    ),
    Exercise(
        id = "u15_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 进 请 坐 喝茶",
        targetPinyin = "Qǐng jìn qǐng zuò hēchá",
        targetTranslation = "Silakan masuk, silakan duduk minum teh.",
        options = listOf(
            "Silakan masuk, silakan duduk minum teh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan masuk, silakan duduk minum teh.",
        audioToSpeak = "请进请坐喝茶。"
    ),
    Exercise(
        id = "u15_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 地铁站 怎么 走",
        targetPinyin = "Qǐngwèn dìtiězhàn zěnme zǒu",
        targetTranslation = "Permisi, bagaimana jalan ke stasiun MRT?",
        options = listOf(
            "Permisi, bagaimana jalan ke stasiun MRT?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, bagaimana jalan ke stasiun MRT?",
        audioToSpeak = "请问地铁站怎么走。"
    ),
    Exercise(
        id = "u15_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 进 请 坐 喝茶",
        targetPinyin = "Qǐng jìn qǐng zuò hēchá",
        targetTranslation = "Silakan masuk, silakan duduk minum teh.",
        sentenceWithBlank = "________ masuk, silakan duduk minum teh.",
        options = listOf("telepon", "silakan", "ponsel", "halo (saat menelepon)"),
        correctAnswer = "silakan",
        audioToSpeak = "请进请坐喝茶。"
    ),
    Exercise(
        id = "u15_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan masuk, silakan duduk minum teh.",
        targetHanzi = "请 进 请 坐 喝茶",
        targetPinyin = "Qǐng jìn qǐng zuò hēchá",
        wordChips = listOf("坐:zuò", "喝茶:hēchá", "请:Qǐng", "请:qǐng", "进:jìn"),
        correctAnswer = "请,进,请,坐,喝茶",
        illustrationRes = 0,
        audioToSpeak = "请进请坐喝茶。"
    ),
    Exercise(
        id = "u15_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, bagaimana jalan ke stasiun MRT?",
        targetHanzi = "请问 地铁站 怎么 走",
        targetPinyin = "Qǐngwèn dìtiězhàn zěnme zǒu",
        wordChips = listOf("地铁站:dìtiězhàn", "请问:Qǐngwèn", "走:zǒu", "怎么:zěnme"),
        correctAnswer = "请问,地铁站,怎么,走",
        audioToSpeak = "请问地铁站怎么走。"
    )
)

val bab15Stage3Part2Exercises = listOf(
    Exercise(
        id = "u15_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请",
        targetPinyin = "qǐng",
        targetTranslation = "silakan / tolong",
        correctAnswer = "silakan / tolong",
        audioToSpeak = "请",
        pictureOptions = listOf(
            PictureOption("u15_s3_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u15_s3_p2_p1_1", "silakan / tolong", "", R.drawable.art_rel_care, true),
            PictureOption("u15_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u15_s3_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u15_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请问",
        targetPinyin = "qǐngwèn",
        targetTranslation = "permisi tanya",
        correctAnswer = "permisi tanya",
        audioToSpeak = "请问",
        pictureOptions = listOf(
            PictureOption("u15_s3_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u15_s3_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u15_s3_p2_p2_1", "permisi tanya", "", R.drawable.art_etq_bow, true),
            PictureOption("u15_s3_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u15_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电话",
        targetPinyin = "diànhuà",
        targetTranslation = "telepon",
        correctAnswer = "telepon",
        audioToSpeak = "电话",
        pictureOptions = listOf(
            PictureOption("u15_s3_p2_q3_pc1_opt1", "telepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u15_s3_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u15_s3_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u15_s3_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u15_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手机",
        targetPinyin = "shǒujī",
        targetTranslation = "ponsel / HP",
        correctAnswer = "ponsel / HP",
        audioToSpeak = "手机",
        pictureOptions = listOf(
            PictureOption("u15_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u15_s3_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u15_s3_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u15_s3_p2_q3_pc2_opt1", "ponsel / HP", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u15_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u15_s3_p2_q3_1", "请", "qǐng", "silakan / tolong"),
            MatchPairItem("u15_s3_p2_q3_2", "请问", "qǐngwèn", "permisi tanya"),
            MatchPairItem("u15_s3_p2_q3_3", "电话", "diànhuà", "telepon"),
            MatchPairItem("u15_s3_p2_q3_4", "手机", "shǒujī", "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "silakan / tolong",
        sentenceWithBlank = "请 (________)",
        targetHanzi = "请",
        targetPinyin = "qǐng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "请"
    ),
    Exercise(
        id = "u15_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permisi tanya",
        sentenceWithBlank = "请问 (________)",
        targetHanzi = "请问",
        targetPinyin = "qǐngwèn",
        correctAnswer = "qingwen",
        keyboardKeys = listOf("q", "i", "n", "g", "w", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "请问"
    ),
    Exercise(
        id = "u15_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 我请 你吃 午饭 别 客气",
        targetPinyin = "Jīntiān wǒqǐng nǐchī wǔfàn bié kèqi",
        targetTranslation = "Hari ini saya traktir kamu makan siang, jangan sungkan.",
        options = listOf(
            "Hari ini saya traktir kamu makan siang, jangan sungkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini saya traktir kamu makan siang, jangan sungkan.",
        audioToSpeak = "今天我请你吃午饭别客气。"
    ),
    Exercise(
        id = "u15_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这趟 公交车 到 火车站 吗",
        targetPinyin = "Qǐngwèn zhètàng gōngjiāochē dào huǒchēzhàn ma",
        targetTranslation = "Permisi, apakah bus ini sampai ke stasiun kereta?",
        options = listOf(
            "Permisi, apakah bus ini sampai ke stasiun kereta?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, apakah bus ini sampai ke stasiun kereta?",
        audioToSpeak = "请问这趟公交车到火车站吗。"
    ),
    Exercise(
        id = "u15_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 我请 你吃 午饭 别 客气",
        targetPinyin = "Jīntiān wǒqǐng nǐchī wǔfàn bié kèqi",
        targetTranslation = "Hari ini saya traktir kamu makan siang, jangan sungkan.",
        sentenceWithBlank = "Arti dari 「请」 adalah ________.",
        options = listOf("silakan", "ponsel", "telepon", "halo (saat menelepon)"),
        correctAnswer = "silakan",
        audioToSpeak = "今天我请你吃午饭别客气。"
    ),
    Exercise(
        id = "u15_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini saya traktir kamu makan siang, jangan sungkan.",
        targetHanzi = "今天 我请 你吃 午饭 别 客气",
        targetPinyin = "Jīntiān wǒqǐng nǐchī wǔfàn bié kèqi",
        wordChips = listOf("我请:wǒqǐng", "午饭:wǔfàn", "你吃:nǐchī", "客气:kèqi", "别:bié", "今天:Jīntiān"),
        correctAnswer = "今天,我请,你吃,午饭,别,客气",
        illustrationRes = 0,
        audioToSpeak = "今天我请你吃午饭别客气。"
    ),
    Exercise(
        id = "u15_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, apakah bus ini sampai ke stasiun kereta?",
        targetHanzi = "请问 这趟 公交车 到 火车站 吗",
        targetPinyin = "Qǐngwèn zhètàng gōngjiāochē dào huǒchēzhàn ma",
        wordChips = listOf("公交车:gōngjiāochē", "请问:Qǐngwèn", "吗:ma", "这趟:zhètàng", "火车站:huǒchēzhàn", "到:dào"),
        correctAnswer = "请问,这趟,公交车,到,火车站,吗",
        audioToSpeak = "请问这趟公交车到火车站吗。"
    )
)
