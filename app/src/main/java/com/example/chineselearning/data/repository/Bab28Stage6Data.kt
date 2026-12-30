package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 6: Sebentar & Sudah
 * Kosakata: 一会儿 (yíhuìér), 已经 (yǐjīng)
 */

val bab28Stage6Part1Exercises = listOf(
    Exercise(
        id = "u28_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我休息一会儿就来",
        targetPinyin = "Wǒ xiūxi yíhuìér jiù lái",
        targetTranslation = "Saya istirahat sebentar lalu datang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("休息:xiūxi", "一会儿:yíhuìér", "我:Wǒ", "就:jiù", "来:lái"),
        correctAnswer = "我,休息,一会儿,就,来",
        audioToSpeak = "我休息一会儿就来。"
    ),
    Exercise(
        id = "u28_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经吃过饭了",
        targetPinyin = "Wǒ yǐjīng chīguò fàn le",
        targetTranslation = "Saya sudah makan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃过:chīguò", "饭:fàn", "已经:yǐjīng", "我:Wǒ", "了:le"),
        correctAnswer = "我,已经,吃过,饭,了",
        audioToSpeak = "我已经吃过饭了。"
    ),
    Exercise(
        id = "u28_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我休息一会儿就来",
        targetPinyin = "Wǒ xiūxi yíhuìér jiù lái",
        targetTranslation = "Saya istirahat sebentar lalu datang.",
        sentenceWithBlank = "____ 休息 一会儿 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "来:lái", "休息:xiūxi", "一会儿:yíhuìér"),
        correctAnswer = "我,来",
        audioToSpeak = "我休息一会儿就来。"
    ),
    Exercise(
        id = "u28_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经吃过饭了",
        targetPinyin = "Wǒ yǐjīng chīguò fàn le",
        targetTranslation = "Saya sudah makan.",
        sentenceWithBlank = "____ 已经 吃过 饭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "吃过:chīguò", "饭:fàn"),
        correctAnswer = "我,了",
        audioToSpeak = "我已经吃过饭了。"
    ),
    Exercise(
        id = "u28_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一会儿",
        targetPinyin = "yíhuìér",
        targetTranslation = "sebentar",
        correctAnswer = "sebentar",
        audioToSpeak = "一会儿",
        pictureOptions = listOf(
            PictureOption("u28_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u28_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u28_s6_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u28_s6_p1_p1_1", "sebentar", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u28_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "已经",
        targetPinyin = "yǐjīng",
        targetTranslation = "sudah",
        correctAnswer = "sudah",
        audioToSpeak = "已经",
        pictureOptions = listOf(
            PictureOption("u28_s6_p1_p2_1", "sudah", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u28_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u28_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u28_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s6_p1_q3_pc1_opt1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s6_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u28_s6_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u28_s6_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u28_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s6_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u28_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u28_s6_p1_q3_pc2_opt1", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s6_p1_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u28_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s6_p1_q3_1", "一会儿", "yíhuìér", "sebentar"),
            MatchPairItem("u28_s6_p1_q3_2", "已经", "yǐjīng", "sudah"),
            MatchPairItem("u28_s6_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s6_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar",
        sentenceWithBlank = "一会儿 (________)",
        targetHanzi = "一会儿",
        targetPinyin = "yíhuìér",
        correctAnswer = "yihuier",
        keyboardKeys = listOf("y", "i", "h", "u", "e", "r", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "一会儿"
    ),
    Exercise(
        id = "u28_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah",
        sentenceWithBlank = "已经 (________)",
        targetHanzi = "已经",
        targetPinyin = "yǐjīng",
        correctAnswer = "yijing",
        keyboardKeys = listOf("y", "i", "j", "n", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "已经"
    ),
    Exercise(
        id = "u28_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 休息 一会儿 就 来",
        targetPinyin = "Wǒ xiūxi yíhuìér jiù lái",
        targetTranslation = "Saya istirahat sebentar lalu datang.",
        options = listOf(
            "Saya istirahat sebentar lalu datang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya istirahat sebentar lalu datang.",
        audioToSpeak = "我休息一会儿就来。"
    ),
    Exercise(
        id = "u28_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 吃过 饭 了",
        targetPinyin = "Wǒ yǐjīng chīguò fàn le",
        targetTranslation = "Saya sudah makan.",
        options = listOf(
            "Saya sudah makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah makan.",
        audioToSpeak = "我已经吃过饭了。"
    ),
    Exercise(
        id = "u28_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 休息 一会儿 就 来",
        targetPinyin = "Wǒ xiūxi yíhuìér jiù lái",
        targetTranslation = "Saya istirahat sebentar lalu datang.",
        sentenceWithBlank = "Saya istirahat ________ lalu datang.",
        options = listOf("partikel derajat", "paling", "sebentar", "dibandingkan dengan"),
        correctAnswer = "sebentar",
        audioToSpeak = "我休息一会儿就来。"
    ),
    Exercise(
        id = "u28_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya istirahat sebentar lalu datang.",
        targetHanzi = "我 休息 一会儿 就 来",
        targetPinyin = "Wǒ xiūxi yíhuìér jiù lái",
        wordChips = listOf("休息:xiūxi", "一会儿:yíhuìér", "我:Wǒ", "就:jiù", "来:lái"),
        correctAnswer = "我,休息,一会儿,就,来",
        illustrationRes = 0,
        audioToSpeak = "我休息一会儿就来。"
    ),
    Exercise(
        id = "u28_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah makan.",
        targetHanzi = "我 已经 吃过 饭 了",
        targetPinyin = "Wǒ yǐjīng chīguò fàn le",
        wordChips = listOf("吃过:chīguò", "饭:fàn", "已经:yǐjīng", "我:Wǒ", "了:le"),
        correctAnswer = "我,已经,吃过,饭,了",
        audioToSpeak = "我已经吃过饭了。"
    )
)

val bab28Stage6Part2Exercises = listOf(
    Exercise(
        id = "u28_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一会儿",
        targetPinyin = "yíhuìér",
        targetTranslation = "sebentar",
        correctAnswer = "sebentar",
        audioToSpeak = "一会儿",
        pictureOptions = listOf(
            PictureOption("u28_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u28_s6_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u28_s6_p2_p1_1", "sebentar", "", R.drawable.art_time_clock, true),
            PictureOption("u28_s6_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u28_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "已经",
        targetPinyin = "yǐjīng",
        targetTranslation = "sudah",
        correctAnswer = "sudah",
        audioToSpeak = "已经",
        pictureOptions = listOf(
            PictureOption("u28_s6_p2_p2_1", "sudah", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s6_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s6_p2_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u28_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s6_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u28_s6_p2_q3_pc1_opt1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s6_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u28_s6_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u28_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s6_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u28_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u28_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u28_s6_p2_q3_pc2_opt4", "paling", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u28_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s6_p2_q3_1", "一会儿", "yíhuìér", "sebentar"),
            MatchPairItem("u28_s6_p2_q3_2", "已经", "yǐjīng", "sudah"),
            MatchPairItem("u28_s6_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s6_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar",
        sentenceWithBlank = "一会儿 (________)",
        targetHanzi = "一会儿",
        targetPinyin = "yíhuìér",
        correctAnswer = "yihuier",
        keyboardKeys = listOf("y", "i", "h", "u", "e", "r", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "一会儿"
    ),
    Exercise(
        id = "u28_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah",
        sentenceWithBlank = "已经 (________)",
        targetHanzi = "已经",
        targetPinyin = "yǐjīng",
        correctAnswer = "yijing",
        keyboardKeys = listOf("y", "i", "j", "n", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "已经"
    ),
    Exercise(
        id = "u28_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请坐 一会儿 菜马上 就端 上来 了",
        targetPinyin = "Qǐngzuò yíhuìér càimǎshàng jiùduān shànglái le",
        targetTranslation = "Silakan duduk sebentar, makanannya segera dihidangkan.",
        options = listOf(
            "Silakan duduk sebentar, makanannya segera dihidangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan duduk sebentar, makanannya segera dihidangkan.",
        audioToSpeak = "请坐一会儿菜马上就端上来了。"
    ),
    Exercise(
        id = "u28_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他已经 学了 一年 中文 交流很 流利",
        targetPinyin = "Tāyǐjīng xuéle yìnián Zhōngwén jiāoliúhěn liúlì",
        targetTranslation = "Ia sudah belajar Mandarin setahun dan komunikasinya lancar.",
        options = listOf(
            "Ia sudah belajar Mandarin setahun dan komunikasinya lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia sudah belajar Mandarin setahun dan komunikasinya lancar.",
        audioToSpeak = "他已经学了一年中文交流很流利。"
    ),
    Exercise(
        id = "u28_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请坐 一会儿 菜马上 就端 上来 了",
        targetPinyin = "Qǐngzuò yíhuìér càimǎshàng jiùduān shànglái le",
        targetTranslation = "Silakan duduk sebentar, makanannya segera dihidangkan.",
        sentenceWithBlank = "Silakan duduk ________, makanannya segera dihidangkan.",
        options = listOf("dibandingkan dengan", "paling", "partikel derajat", "sebentar"),
        correctAnswer = "sebentar",
        audioToSpeak = "请坐一会儿菜马上就端上来了。"
    ),
    Exercise(
        id = "u28_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk sebentar, makanannya segera dihidangkan.",
        targetHanzi = "请坐 一会儿 菜马上 就端 上来 了",
        targetPinyin = "Qǐngzuò yíhuìér càimǎshàng jiùduān shànglái le",
        wordChips = listOf("了:le", "一会儿:yíhuìér", "请坐:Qǐngzuò", "就端:jiùduān", "菜马上:càimǎshàng", "上来:shànglái"),
        correctAnswer = "请坐,一会儿,菜马上,就端,上来,了",
        illustrationRes = 0,
        audioToSpeak = "请坐一会儿菜马上就端上来了。"
    ),
    Exercise(
        id = "u28_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia sudah belajar Mandarin setahun dan komunikasinya lancar.",
        targetHanzi = "他已经 学了 一年 中文 交流很 流利",
        targetPinyin = "Tāyǐjīng xuéle yìnián Zhōngwén jiāoliúhěn liúlì",
        wordChips = listOf("流利:liúlì", "交流很:jiāoliúhěn", "他已经:Tāyǐjīng", "中文:Zhōngwén", "一年:yìnián", "学了:xuéle"),
        correctAnswer = "他已经,学了,一年,中文,交流很,流利",
        audioToSpeak = "他已经学了一年中文交流很流利。"
    )
)
