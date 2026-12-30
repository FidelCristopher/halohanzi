package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 2: Rumah Sakit & Penyakit
 * Kosakata: 医院 (yīyuàn), 病 (bìng)
 */

val bab16Stage2Part1Exercises = listOf(
    Exercise(
        id = "u16_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家医院很大",
        targetPinyin = "Zhè jiā yīyuàn hěn dà",
        targetTranslation = "Rumah sakit ini sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("医院:yīyuàn", "家:jiā", "大:dà", "这:Zhè", "很:hěn"),
        correctAnswer = "这,家,医院,很,大",
        audioToSpeak = "这家医院很大。"
    ),
    Exercise(
        id = "u16_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的病已经好了",
        targetPinyin = "Tāde bìng yǐjīng hǎo le",
        targetTranslation = "Penyakitnya sudah sembuh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("病:bìng", "好:hǎo", "了:le", "已经:yǐjīng", "他的:Tāde"),
        correctAnswer = "他的,病,已经,好,了",
        audioToSpeak = "他的病已经好了。"
    ),
    Exercise(
        id = "u16_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家医院很大",
        targetPinyin = "Zhè jiā yīyuàn hěn dà",
        targetTranslation = "Rumah sakit ini sangat besar.",
        sentenceWithBlank = "____ 家 医院 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大:dà", "医院:yīyuàn", "家:jiā"),
        correctAnswer = "这,大",
        audioToSpeak = "这家医院很大。"
    ),
    Exercise(
        id = "u16_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的病已经好了",
        targetPinyin = "Tāde bìng yǐjīng hǎo le",
        targetTranslation = "Penyakitnya sudah sembuh.",
        sentenceWithBlank = "____ 病 已经 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "了:le", "病:bìng", "好:hǎo"),
        correctAnswer = "他的,了",
        audioToSpeak = "他的病已经好了。"
    ),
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
            PictureOption("u16_s2_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s2_p1_p1_1", "rumah sakit", "", R.drawable.art_fam_home, true),
            PictureOption("u16_s2_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u16_s2_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false)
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
            PictureOption("u16_s2_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u16_s2_p1_p2_1", "penyakit / sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s2_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u16_s2_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u16_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u16_s2_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u16_s2_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u16_s2_p1_q3_pc1_opt4", "sakit", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u16_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p1_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u16_s2_p1_q3_pc2_opt2", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u16_s2_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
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
        sentenceWithBlank = "________ ini sangat besar.",
        options = listOf("berobat", "rumah sakit", "penyakit", "sakit"),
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
        wordChips = listOf("医院:yīyuàn", "家:jiā", "大:dà", "这:Zhè", "很:hěn"),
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
        wordChips = listOf("病:bìng", "好:hǎo", "了:le", "已经:yǐjīng", "他的:Tāde"),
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
            PictureOption("u16_s2_p2_p1_1", "rumah sakit", "", R.drawable.art_fam_home, true),
            PictureOption("u16_s2_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u16_s2_p2_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u16_s2_p2_p1_3", "teh", "", R.drawable.art_food_tea, false)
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
            PictureOption("u16_s2_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s2_p2_p2_1", "penyakit / sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s2_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u16_s2_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u16_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u16_s2_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u16_s2_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u16_s2_p2_q3_pc1_opt2", "sakit", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u16_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s2_p2_q3_pc2_opt4", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s2_p2_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u16_s2_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s2_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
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
        sentenceWithBlank = "Permisi, ________ terdekat dari sini ada di mana?",
        options = listOf("penyakit", "rumah sakit", "sakit", "berobat"),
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
        wordChips = listOf("哪儿:nǎr", "医院:yīyuàn", "在:zài", "这里:zhèlǐ", "最近的:zuìjìnde", "请问离:Qǐngwènlí"),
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
        wordChips = listOf("病:bìng", "好好:Hǎohāo", "几天:jǐtiān", "就好:jiùhǎo", "很快:hěnkuài", "休息:xiūxi"),
        correctAnswer = "好好,休息,几天,病,很快,就好",
        audioToSpeak = "好好休息几天病很快就好。"
    )
)
