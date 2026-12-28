package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 3: Silakan & Permisi Tanya
 * Kosakata: 请 (qǐng), 请问 (qǐngwèn)
 */

val bab15Stage3Part1Exercises = listOf(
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
            PictureOption("u15_s3_p1_p1_1", "silakan / tolong", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u15_s3_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u15_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u15_s3_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u15_s3_p1_p2_1", "permisi tanya", "", R.drawable.art_food_noodles, true),
            PictureOption("u15_s3_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u15_s3_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u15_s3_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Silakan masuk, silakan duduk minum teh. (arti 请 = ________)",
        options = listOf("silakan", "telepon", "ponsel", "halo (saat menelepon)"),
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
        wordChips = listOf("请:Qǐng", "进:jìn", "请:qǐng", "坐:zuò", "喝茶:hēchá"),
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
        wordChips = listOf("请问:Qǐngwèn", "地铁站:dìtiězhàn", "怎么:zěnme", "走:zǒu"),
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
            PictureOption("u15_s3_p2_p1_1", "silakan / tolong", "", R.drawable.art_edu_study, true),
            PictureOption("u15_s3_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u15_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u15_s3_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u15_s3_p2_p2_1", "permisi tanya", "", R.drawable.art_food_noodles, true),
            PictureOption("u15_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u15_s3_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u15_s3_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Hari ini saya traktir kamu makan siang, jangan sungkan. (arti 请 = ________)",
        options = listOf("silakan", "telepon", "ponsel", "halo (saat menelepon)"),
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
        wordChips = listOf("今天:Jīntiān", "我请:wǒqǐng", "你吃:nǐchī", "午饭:wǔfàn", "别:bié", "客气:kèqi"),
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
        wordChips = listOf("请问:Qǐngwèn", "这趟:zhètàng", "公交车:gōngjiāochē", "到:dào", "火车站:huǒchēzhàn", "吗:ma"),
        correctAnswer = "请问,这趟,公交车,到,火车站,吗",
        audioToSpeak = "请问这趟公交车到火车站吗。"
    )
)
