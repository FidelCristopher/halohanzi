package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 6: Biru, Koper & Bagasi
 * Kosakata: 蓝 (lán), 箱子 (xiāngzi), 行李 (xíngli)
 */

val bab33Stage6Part1Exercises = listOf(
    Exercise(
        id = "u33_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天空非常蓝",
        targetPinyin = "Jīntiān tiānkōng fēicháng lán",
        targetTranslation = "Langit hari ini sangat biru.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "蓝:lán", "天空:tiānkōng", "今天:Jīntiān"),
        correctAnswer = "今天,天空,非常,蓝",
        audioToSpeak = "今天天空非常蓝。"
    ),
    Exercise(
        id = "u33_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经收拾好行李了",
        targetPinyin = "Wǒyǐjīng shōushi hǎo xíngli le",
        targetTranslation = "Saya sudah selesai mengemas barang bawaan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "行李:xíngli", "我已经:Wǒyǐjīng", "收拾:shōushi", "了:le"),
        correctAnswer = "我已经,收拾,好,行李,了",
        audioToSpeak = "我已经收拾好行李了。"
    ),
    Exercise(
        id = "u33_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天空非常蓝",
        targetPinyin = "Jīntiān tiānkōng fēicháng lán",
        targetTranslation = "Langit hari ini sangat biru.",
        sentenceWithBlank = "____ 天空 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "蓝:lán", "非常:fēicháng", "天空:tiānkōng"),
        correctAnswer = "今天,蓝",
        audioToSpeak = "今天天空非常蓝。"
    ),
    Exercise(
        id = "u33_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经收拾好行李了",
        targetPinyin = "Wǒyǐjīng shōushi hǎo xíngli le",
        targetTranslation = "Saya sudah selesai mengemas barang bawaan.",
        sentenceWithBlank = "____ 收拾 好 行李 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我已经:Wǒyǐjīng", "了:le", "好:hǎo", "行李:xíngli"),
        correctAnswer = "我已经,了",
        audioToSpeak = "我已经收拾好行李了。"
    ),
    Exercise(
        id = "u33_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        targetTranslation = "biru",
        correctAnswer = "biru",
        audioToSpeak = "蓝",
        pictureOptions = listOf(
            PictureOption("u33_s6_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s6_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s6_p1_p1_1", "biru", "", R.drawable.art_hobby_painting, true),
            PictureOption("u33_s6_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        targetTranslation = "koper / kotak",
        correctAnswer = "koper / kotak",
        audioToSpeak = "箱子",
        pictureOptions = listOf(
            PictureOption("u33_s6_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u33_s6_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u33_s6_p1_p2_1", "koper / kotak", "", R.drawable.art_cloth_bag, true),
            PictureOption("u33_s6_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u33_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s6_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u33_s6_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u33_s6_p1_q3_pc1_opt2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u33_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s6_p1_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u33_s6_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u33_s6_p1_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s6_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u33_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s6_p1_q3_1", "蓝", "lán", "biru"),
            MatchPairItem("u33_s6_p1_q3_2", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s6_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s6_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biru",
        sentenceWithBlank = "蓝 (________)",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "蓝"
    ),
    Exercise(
        id = "u33_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koper / kotak",
        sentenceWithBlank = "箱子 (________)",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        correctAnswer = "xiangzi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "箱子"
    ),
    Exercise(
        id = "u33_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天空 非常 蓝",
        targetPinyin = "Jīntiān tiānkōng fēicháng lán",
        targetTranslation = "Langit hari ini sangat biru.",
        options = listOf(
            "Langit hari ini sangat biru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Langit hari ini sangat biru.",
        audioToSpeak = "今天天空非常蓝。"
    ),
    Exercise(
        id = "u33_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我已经 收拾 好 行李 了",
        targetPinyin = "Wǒyǐjīng shōushi hǎo xíngli le",
        targetTranslation = "Saya sudah selesai mengemas barang bawaan.",
        options = listOf(
            "Saya sudah selesai mengemas barang bawaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah selesai mengemas barang bawaan.",
        audioToSpeak = "我已经收拾好行李了。"
    ),
    Exercise(
        id = "u33_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天空 非常 蓝",
        targetPinyin = "Jīntiān tiānkōng fēicháng lán",
        targetTranslation = "Langit hari ini sangat biru.",
        sentenceWithBlank = "Langit hari ini sangat ________.",
        options = listOf("kemeja", "baju atasan", "biru", "mantel panjang"),
        correctAnswer = "biru",
        audioToSpeak = "今天天空非常蓝。"
    ),
    Exercise(
        id = "u33_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit hari ini sangat biru.",
        targetHanzi = "今天 天空 非常 蓝",
        targetPinyin = "Jīntiān tiānkōng fēicháng lán",
        wordChips = listOf("非常:fēicháng", "蓝:lán", "天空:tiānkōng", "今天:Jīntiān"),
        correctAnswer = "今天,天空,非常,蓝",
        illustrationRes = 0,
        audioToSpeak = "今天天空非常蓝。"
    ),
    Exercise(
        id = "u33_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah selesai mengemas barang bawaan.",
        targetHanzi = "我已经 收拾 好 行李 了",
        targetPinyin = "Wǒyǐjīng shōushi hǎo xíngli le",
        wordChips = listOf("好:hǎo", "行李:xíngli", "我已经:Wǒyǐjīng", "收拾:shōushi", "了:le"),
        correctAnswer = "我已经,收拾,好,行李,了",
        audioToSpeak = "我已经收拾好行李了。"
    )
)

val bab33Stage6Part2Exercises = listOf(
    Exercise(
        id = "u33_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        targetTranslation = "koper / kotak",
        correctAnswer = "koper / kotak",
        audioToSpeak = "箱子",
        pictureOptions = listOf(
            PictureOption("u33_s6_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u33_s6_p2_p1_1", "koper / kotak", "", R.drawable.art_cloth_bag, true),
            PictureOption("u33_s6_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u33_s6_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u33_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        targetTranslation = "barang bawaan / bagasi",
        correctAnswer = "barang bawaan / bagasi",
        audioToSpeak = "行李",
        pictureOptions = listOf(
            PictureOption("u33_s6_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u33_s6_p2_p2_1", "barang bawaan / bagasi", "", R.drawable.art_shop_mall, true),
            PictureOption("u33_s6_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u33_s6_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u33_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s6_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u33_s6_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u33_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u33_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s6_p2_q3_pc2_opt4", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s6_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s6_p2_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u33_s6_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u33_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s6_p2_q3_1", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s6_p2_q3_2", "行李", "xíngli", "barang bawaan / bagasi"),
            MatchPairItem("u33_s6_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s6_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koper / kotak",
        sentenceWithBlank = "箱子 (________)",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        correctAnswer = "xiangzi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "箱子"
    ),
    Exercise(
        id = "u33_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang bawaan / bagasi",
        sentenceWithBlank = "行李 (________)",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        correctAnswer = "xingli",
        keyboardKeys = listOf("x", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "行李"
    ),
    Exercise(
        id = "u33_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 蓝色的 拉杆 箱子 质量很 结实",
        targetPinyin = "Zhège lánsède lāgǎn xiāngzi zhìliànghěn jiēshi",
        targetTranslation = "Koper dorong warna biru ini kualitasnya sangat kokoh.",
        options = listOf(
            "Koper dorong warna biru ini kualitasnya sangat kokoh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koper dorong warna biru ini kualitasnya sangat kokoh.",
        audioToSpeak = "这个蓝色的拉杆箱子质量很结实。"
    ),
    Exercise(
        id = "u33_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请各位 旅客 看管好 自己的 随身 行李",
        targetPinyin = "Qǐnggèwèi lǚkè kānguǎnhǎo zìjǐde suíshēn xíngli",
        targetTranslation = "Harap seluruh penumpang menjaga baik-baik barang bawaannya.",
        options = listOf(
            "Harap seluruh penumpang menjaga baik-baik barang bawaannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap seluruh penumpang menjaga baik-baik barang bawaannya.",
        audioToSpeak = "请各位旅客看管好自己的随身行李。"
    ),
    Exercise(
        id = "u33_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 蓝色的 拉杆 箱子 质量很 结实",
        targetPinyin = "Zhège lánsède lāgǎn xiāngzi zhìliànghěn jiēshi",
        targetTranslation = "Koper dorong warna biru ini kualitasnya sangat kokoh.",
        sentenceWithBlank = "________ dorong warna biru ini kualitasnya sangat kokoh.",
        options = listOf("kemeja", "baju atasan", "mantel panjang", "koper"),
        correctAnswer = "koper",
        audioToSpeak = "这个蓝色的拉杆箱子质量很结实。"
    ),
    Exercise(
        id = "u33_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koper dorong warna biru ini kualitasnya sangat kokoh.",
        targetHanzi = "这个 蓝色的 拉杆 箱子 质量很 结实",
        targetPinyin = "Zhège lánsède lāgǎn xiāngzi zhìliànghěn jiēshi",
        wordChips = listOf("这个:Zhège", "拉杆:lāgǎn", "蓝色的:lánsède", "结实:jiēshi", "质量很:zhìliànghěn", "箱子:xiāngzi"),
        correctAnswer = "这个,蓝色的,拉杆,箱子,质量很,结实",
        illustrationRes = 0,
        audioToSpeak = "这个蓝色的拉杆箱子质量很结实。"
    ),
    Exercise(
        id = "u33_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap seluruh penumpang menjaga baik-baik barang bawaannya.",
        targetHanzi = "请各位 旅客 看管好 自己的 随身 行李",
        targetPinyin = "Qǐnggèwèi lǚkè kānguǎnhǎo zìjǐde suíshēn xíngli",
        wordChips = listOf("请各位:Qǐnggèwèi", "自己的:zìjǐde", "看管好:kānguǎnhǎo", "旅客:lǚkè", "随身:suíshēn", "行李:xíngli"),
        correctAnswer = "请各位,旅客,看管好,自己的,随身,行李",
        audioToSpeak = "请各位旅客看管好自己的随身行李。"
    )
)
