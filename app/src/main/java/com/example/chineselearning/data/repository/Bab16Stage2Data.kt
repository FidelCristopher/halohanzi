package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 2: Rumah Sakit & Penyakit
 * Kosakata: 医院 (yīyuàn), 病 (bìng)
 */

val bab16Stage2Part1Exercises = listOf(
    Exercise(
        id = "u16_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        targetTranslation = "rumah sakit",
        correctAnswer = "rumah sakit",
        audioToSpeak = "医院",
        pictureOptions = listOf(
            PictureOption("u16_s2_p1_p1_1", "rumah sakit", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u16_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u16_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u16_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病",
        targetPinyin = "bìng",
        targetTranslation = "penyakit / sakit",
        correctAnswer = "penyakit / sakit",
        audioToSpeak = "病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p1_p2_1", "penyakit / sakit", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u16_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u16_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u16_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s2_p1_q3_1", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u16_s2_p1_q3_2", "病", "bìng", "penyakit / sakit"),
            MatchPairItem("u16_s2_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s2_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah sakit",
        sentenceWithBlank = "医院 (________)",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        correctAnswer = "yiyuan",
        keyboardKeys = listOf("y", "i", "u", "a", "n", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "医院"
    ),
    Exercise(
        id = "u16_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit / sakit",
        sentenceWithBlank = "病 (________)",
        targetHanzi = "病",
        targetPinyin = "bìng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "病"
    ),
    Exercise(
        id = "u16_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 医院 很 大",
        targetPinyin = "Zhè jiā yīyuàn hěn dà",
        targetTranslation = "Rumah sakit ini sangat besar.",
        options = listOf(
            "Rumah sakit ini sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah sakit ini sangat besar.",
        audioToSpeak = "这家医院很大。"
    ),
    Exercise(
        id = "u16_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 病 已经 好 了",
        targetPinyin = "Tāde bìng yǐjīng hǎo le",
        targetTranslation = "Penyakitnya sudah sembuh.",
        options = listOf(
            "Penyakitnya sudah sembuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penyakitnya sudah sembuh.",
        audioToSpeak = "他的病已经好了。"
    ),
    Exercise(
        id = "u16_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 医院 很 大",
        targetPinyin = "Zhè jiā yīyuàn hěn dà",
        targetTranslation = "Rumah sakit ini sangat besar.",
        sentenceWithBlank = "Rumah sakit ini sangat besar. (arti 医院 = ________)",
        options = listOf("rumah sakit", "sakit", "berobat", "penyakit"),
        correctAnswer = "rumah sakit",
        audioToSpeak = "这家医院很大。"
    ),
    Exercise(
        id = "u16_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah sakit ini sangat besar.",
        targetHanzi = "这 家 医院 很 大",
        targetPinyin = "Zhè jiā yīyuàn hěn dà",
        wordChips = listOf("这:Zhè", "家:jiā", "医院:yīyuàn", "很:hěn", "大:dà"),
        correctAnswer = "这,家,医院,很,大",
        illustrationRes = 0,
        audioToSpeak = "这家医院很大。"
    ),
    Exercise(
        id = "u16_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penyakitnya sudah sembuh.",
        targetHanzi = "他的 病 已经 好 了",
        targetPinyin = "Tāde bìng yǐjīng hǎo le",
        wordChips = listOf("他的:Tāde", "病:bìng", "已经:yǐjīng", "好:hǎo", "了:le"),
        correctAnswer = "他的,病,已经,好,了",
        audioToSpeak = "他的病已经好了。"
    )
)

val bab16Stage2Part2Exercises = listOf(
    Exercise(
        id = "u16_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        targetTranslation = "rumah sakit",
        correctAnswer = "rumah sakit",
        audioToSpeak = "医院",
        pictureOptions = listOf(
            PictureOption("u16_s2_p2_p1_1", "rumah sakit", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u16_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u16_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u16_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病",
        targetPinyin = "bìng",
        targetTranslation = "penyakit / sakit",
        correctAnswer = "penyakit / sakit",
        audioToSpeak = "病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p2_p2_1", "penyakit / sakit", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u16_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u16_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u16_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s2_p2_q3_1", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u16_s2_p2_q3_2", "病", "bìng", "penyakit / sakit"),
            MatchPairItem("u16_s2_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s2_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah sakit",
        sentenceWithBlank = "医院 (________)",
        targetHanzi = "医院",
        targetPinyin = "yīyuàn",
        correctAnswer = "yiyuan",
        keyboardKeys = listOf("y", "i", "u", "a", "n", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "医院"
    ),
    Exercise(
        id = "u16_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit / sakit",
        sentenceWithBlank = "病 (________)",
        targetHanzi = "病",
        targetPinyin = "bìng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "病"
    ),
    Exercise(
        id = "u16_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问离 这里 最近的 医院 在 哪儿",
        targetPinyin = "Qǐngwènlí zhèlǐ zuìjìnde yīyuàn zài nǎr",
        targetTranslation = "Permisi, rumah sakit terdekat dari sini ada di mana?",
        options = listOf(
            "Permisi, rumah sakit terdekat dari sini ada di mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, rumah sakit terdekat dari sini ada di mana?",
        audioToSpeak = "请问离这里最近的医院在哪儿。"
    ),
    Exercise(
        id = "u16_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好好 休息 几天 病 很快 就好",
        targetPinyin = "Hǎohāo xiūxi jǐtiān bìng hěnkuài jiùhǎo",
        targetTranslation = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.",
        options = listOf(
            "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.",
        audioToSpeak = "好好休息几天病很快就好。"
    ),
    Exercise(
        id = "u16_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问离 这里 最近的 医院 在 哪儿",
        targetPinyin = "Qǐngwènlí zhèlǐ zuìjìnde yīyuàn zài nǎr",
        targetTranslation = "Permisi, rumah sakit terdekat dari sini ada di mana?",
        sentenceWithBlank = "Permisi, rumah sakit terdekat dari sini ada di mana? (arti 医院 = ________)",
        options = listOf("rumah sakit", "sakit", "berobat", "penyakit"),
        correctAnswer = "rumah sakit",
        audioToSpeak = "请问离这里最近的医院在哪儿。"
    ),
    Exercise(
        id = "u16_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, rumah sakit terdekat dari sini ada di mana?",
        targetHanzi = "请问离 这里 最近的 医院 在 哪儿",
        targetPinyin = "Qǐngwènlí zhèlǐ zuìjìnde yīyuàn zài nǎr",
        wordChips = listOf("请问离:Qǐngwènlí", "这里:zhèlǐ", "最近的:zuìjìnde", "医院:yīyuàn", "在:zài", "哪儿:nǎr"),
        correctAnswer = "请问离,这里,最近的,医院,在,哪儿",
        illustrationRes = 0,
        audioToSpeak = "请问离这里最近的医院在哪儿。"
    ),
    Exercise(
        id = "u16_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Istirahat yang cukup beberapa hari, sakitnya cepat sembuh.",
        targetHanzi = "好好 休息 几天 病 很快 就好",
        targetPinyin = "Hǎohāo xiūxi jǐtiān bìng hěnkuài jiùhǎo",
        wordChips = listOf("好好:Hǎohāo", "休息:xiūxi", "几天:jǐtiān", "病:bìng", "很快:hěnkuài", "就好:jiùhǎo"),
        correctAnswer = "好好,休息,几天,病,很快,就好",
        audioToSpeak = "好好休息几天病很快就好。"
    )
)
