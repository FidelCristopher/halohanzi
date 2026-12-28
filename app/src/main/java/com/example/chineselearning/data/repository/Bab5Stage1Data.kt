package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 1: Pagi Hari & Pagi Sekali
 * Kosakata: 早上 (zǎoshang), 早 (zǎo)
 */

val bab5Stage1Part1Exercises = listOf(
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
            PictureOption("u5_s1_p1_p1_1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u5_s1_p1_p2_1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Selamat pagi, kelihatan segar sekali. (arti 早上 = ________)",
        options = listOf("pagi hari", "pagi", "pagi menjelang siang", "tengah hari"),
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
        wordChips = listOf("早上:Zǎoshang", "好:hǎo", "精神:jīngshen", "真:zhēn", "好:hǎo"),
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
        wordChips = listOf("今天:Jīntiān", "你:nǐ", "来得:láide", "真:zhēn", "早:zǎo"),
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
            PictureOption("u5_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u5_s1_p2_p2_1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u5_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u5_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Saya setiap pagi selalu minum segelas air. (arti 早上 = ________)",
        options = listOf("pagi hari", "pagi", "pagi menjelang siang", "tengah hari"),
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
        wordChips = listOf("我:Wǒ", "每天:měitiān", "早上:zǎoshang", "都喝:dōuhē", "一杯:yìbēi", "水:shuǐ"),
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
        wordChips = listOf("早睡:Zǎoshuì", "早起:zǎoqǐ", "对:duì", "身体:shēntǐ", "很:hěn", "好:hǎo"),
        correctAnswer = "早睡,早起,对,身体,很,好",
        audioToSpeak = "早睡早起对身体很好。"
    )
)
