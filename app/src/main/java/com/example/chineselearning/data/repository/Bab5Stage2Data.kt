package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 2: Menjelang Siang & Tengah Hari
 * Kosakata: 上午 (shàngwǔ), 中午 (zhōngwǔ)
 */

val bab5Stage2Part1Exercises = listOf(
    Exercise(
        id = "u5_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "上午我有汉语课",
        targetPinyin = "Shàngwǔ wǒ yǒu Hànyǔkè",
        targetTranslation = "Pagi menjelang siang saya ada kelas Mandarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("汉语课:Hànyǔkè", "有:yǒu", "我:wǒ", "上午:Shàngwǔ"),
        correctAnswer = "上午,我,有,汉语课",
        audioToSpeak = "上午我有汉语课。"
    ),
    Exercise(
        id = "u5_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中午我们吃什么",
        targetPinyin = "Zhōngwǔ wǒmen chī shénme",
        targetTranslation = "Siang ini kita makan apa?",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "中午:Zhōngwǔ", "什么:shénme", "吃:chī"),
        correctAnswer = "中午,我们,吃,什么",
        audioToSpeak = "中午我们吃什么。"
    ),
    Exercise(
        id = "u5_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "上午我有汉语课",
        targetPinyin = "Shàngwǔ wǒ yǒu Hànyǔkè",
        targetTranslation = "Pagi menjelang siang saya ada kelas Mandarin.",
        sentenceWithBlank = "____ 我 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("上午:Shàngwǔ", "汉语课:Hànyǔkè", "有:yǒu", "我:wǒ"),
        correctAnswer = "上午,汉语课",
        audioToSpeak = "上午我有汉语课。"
    ),
    Exercise(
        id = "u5_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中午我们吃什么",
        targetPinyin = "Zhōngwǔ wǒmen chī shénme",
        targetTranslation = "Siang ini kita makan apa?",
        sentenceWithBlank = "____ 我们 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中午:Zhōngwǔ", "什么:shénme", "我们:wǒmen", "吃:chī"),
        correctAnswer = "中午,什么",
        audioToSpeak = "中午我们吃什么。"
    ),
    Exercise(
        id = "u5_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        targetTranslation = "pagi menjelang siang",
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "上午",
        pictureOptions = listOf(
            PictureOption("u5_s2_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u5_s2_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u5_s2_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u5_s2_p1_p1_1", "pagi menjelang siang", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        targetTranslation = "tengah hari / siang",
        correctAnswer = "tengah hari / siang",
        audioToSpeak = "中午",
        pictureOptions = listOf(
            PictureOption("u5_s2_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u5_s2_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u5_s2_p1_p2_1", "tengah hari / siang", "", R.drawable.art_pos_in, true),
            PictureOption("u5_s2_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u5_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s2_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u5_s2_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u5_s2_p1_q3_pc1_opt4", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s2_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u5_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s2_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u5_s2_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u5_s2_p1_q3_pc2_opt4", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s2_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u5_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s2_p1_q3_1", "上午", "shàngwǔ", "pagi menjelang siang"),
            MatchPairItem("u5_s2_p1_q3_2", "中午", "zhōngwǔ", "tengah hari / siang"),
            MatchPairItem("u5_s2_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s2_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi menjelang siang",
        sentenceWithBlank = "上午 (________)",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "上午"
    ),
    Exercise(
        id = "u5_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah hari / siang",
        sentenceWithBlank = "中午 (________)",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        correctAnswer = "zhongwu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "中午"
    ),
    Exercise(
        id = "u5_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上午 我 有 汉语课",
        targetPinyin = "Shàngwǔ wǒ yǒu Hànyǔkè",
        targetTranslation = "Pagi menjelang siang saya ada kelas Mandarin.",
        options = listOf(
            "Pagi menjelang siang saya ada kelas Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi menjelang siang saya ada kelas Mandarin.",
        audioToSpeak = "上午我有汉语课。"
    ),
    Exercise(
        id = "u5_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 我们 吃 什么",
        targetPinyin = "Zhōngwǔ wǒmen chī shénme",
        targetTranslation = "Siang ini kita makan apa?",
        options = listOf(
            "Siang ini kita makan apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang ini kita makan apa?",
        audioToSpeak = "中午我们吃什么。"
    ),
    Exercise(
        id = "u5_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "上午 我 有 汉语课",
        targetPinyin = "Shàngwǔ wǒ yǒu Hànyǔkè",
        targetTranslation = "Pagi menjelang siang saya ada kelas Mandarin.",
        sentenceWithBlank = "________ saya ada kelas Mandarin.",
        options = listOf("pagi", "pagi hari", "tengah hari", "pagi menjelang siang"),
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "上午我有汉语课。"
    ),
    Exercise(
        id = "u5_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi menjelang siang saya ada kelas Mandarin.",
        targetHanzi = "上午 我 有 汉语课",
        targetPinyin = "Shàngwǔ wǒ yǒu Hànyǔkè",
        wordChips = listOf("汉语课:Hànyǔkè", "有:yǒu", "我:wǒ", "上午:Shàngwǔ"),
        correctAnswer = "上午,我,有,汉语课",
        illustrationRes = 0,
        audioToSpeak = "上午我有汉语课。"
    ),
    Exercise(
        id = "u5_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siang ini kita makan apa?",
        targetHanzi = "中午 我们 吃 什么",
        targetPinyin = "Zhōngwǔ wǒmen chī shénme",
        wordChips = listOf("我们:wǒmen", "中午:Zhōngwǔ", "什么:shénme", "吃:chī"),
        correctAnswer = "中午,我们,吃,什么",
        audioToSpeak = "中午我们吃什么。"
    )
)

val bab5Stage2Part2Exercises = listOf(
    Exercise(
        id = "u5_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        targetTranslation = "pagi menjelang siang",
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "上午",
        pictureOptions = listOf(
            PictureOption("u5_s2_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u5_s2_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u5_s2_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u5_s2_p2_p1_1", "pagi menjelang siang", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        targetTranslation = "tengah hari / siang",
        correctAnswer = "tengah hari / siang",
        audioToSpeak = "中午",
        pictureOptions = listOf(
            PictureOption("u5_s2_p2_p2_1", "tengah hari / siang", "", R.drawable.art_pos_in, true),
            PictureOption("u5_s2_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u5_s2_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u5_s2_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u5_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s2_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u5_s2_p2_q3_pc1_opt2", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s2_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u5_s2_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u5_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s2_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u5_s2_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u5_s2_p2_q3_pc2_opt1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s2_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u5_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s2_p2_q3_1", "上午", "shàngwǔ", "pagi menjelang siang"),
            MatchPairItem("u5_s2_p2_q3_2", "中午", "zhōngwǔ", "tengah hari / siang"),
            MatchPairItem("u5_s2_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s2_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pagi menjelang siang",
        sentenceWithBlank = "上午 (________)",
        targetHanzi = "上午",
        targetPinyin = "shàngwǔ",
        correctAnswer = "shangwu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "上午"
    ),
    Exercise(
        id = "u5_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah hari / siang",
        sentenceWithBlank = "中午 (________)",
        targetHanzi = "中午",
        targetPinyin = "zhōngwǔ",
        correctAnswer = "zhongwu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "中午"
    ),
    Exercise(
        id = "u5_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 上午 十 点 我们 开会",
        targetPinyin = "Míngtiān shàngwǔ shí diǎn wǒmen kāihuì",
        targetTranslation = "Besok pagi pukul sepuluh kita rapat.",
        options = listOf(
            "Besok pagi pukul sepuluh kita rapat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi pukul sepuluh kita rapat.",
        audioToSpeak = "明天上午十点我们开会。"
    ),
    Exercise(
        id = "u5_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 太阳 很大在 屋里 休息 吧",
        targetPinyin = "Zhōngwǔ tàiyáng hěndàzài wūlǐ xiūxi ba",
        targetTranslation = "Siang ini matahari terik, istirahat di dalam saja ya.",
        options = listOf(
            "Siang ini matahari terik, istirahat di dalam saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang ini matahari terik, istirahat di dalam saja ya.",
        audioToSpeak = "中午太阳很大在屋里休息吧。"
    ),
    Exercise(
        id = "u5_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 上午 十 点 我们 开会",
        targetPinyin = "Míngtiān shàngwǔ shí diǎn wǒmen kāihuì",
        targetTranslation = "Besok pagi pukul sepuluh kita rapat.",
        sentenceWithBlank = "Arti dari 「上午」 adalah ________.",
        options = listOf("pagi menjelang siang", "tengah hari", "pagi hari", "pagi"),
        correctAnswer = "pagi menjelang siang",
        audioToSpeak = "明天上午十点我们开会。"
    ),
    Exercise(
        id = "u5_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi pukul sepuluh kita rapat.",
        targetHanzi = "明天 上午 十 点 我们 开会",
        targetPinyin = "Míngtiān shàngwǔ shí diǎn wǒmen kāihuì",
        wordChips = listOf("我们:wǒmen", "明天:Míngtiān", "点:diǎn", "开会:kāihuì", "上午:shàngwǔ", "十:shí"),
        correctAnswer = "明天,上午,十,点,我们,开会",
        illustrationRes = 0,
        audioToSpeak = "明天上午十点我们开会。"
    ),
    Exercise(
        id = "u5_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siang ini matahari terik, istirahat di dalam saja ya.",
        targetHanzi = "中午 太阳 很大在 屋里 休息 吧",
        targetPinyin = "Zhōngwǔ tàiyáng hěndàzài wūlǐ xiūxi ba",
        wordChips = listOf("太阳:tàiyáng", "休息:xiūxi", "中午:Zhōngwǔ", "吧:ba", "屋里:wūlǐ", "很大在:hěndàzài"),
        correctAnswer = "中午,太阳,很大在,屋里,休息,吧",
        audioToSpeak = "中午太阳很大在屋里休息吧。"
    )
)
