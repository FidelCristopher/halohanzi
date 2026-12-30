package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 4: Periode Musim, Dibandingkan & Kurang
 * Kosakata: 季 (jì), 比较 (bǐjiào), 差 (chà)
 */

val bab49Stage4Part1Exercises = listOf(
    Exercise(
        id = "u49_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气比较舒服",
        targetPinyin = "Jīntiān tiānqì bǐjiào shūfu",
        targetTranslation = "Cuaca hari ini lumayan nyaman.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("比较:bǐjiào", "天气:tiānqì", "舒服:shūfu", "今天:Jīntiān"),
        correctAnswer = "今天,天气,比较,舒服",
        audioToSpeak = "今天天气比较舒服。"
    ),
    Exercise(
        id = "u49_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨季出门常备雨伞",
        targetPinyin = "Yǔ jì chūmén chángbèi yǔsǎn",
        targetTranslation = "Saat musim hujan selalu siapkan payung jika keluar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("季:jì", "出门:chūmén", "常备:chángbèi", "雨:Yǔ", "雨伞:yǔsǎn"),
        correctAnswer = "雨,季,出门,常备,雨伞",
        audioToSpeak = "雨季出门常备雨伞。"
    ),
    Exercise(
        id = "u49_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气比较舒服",
        targetPinyin = "Jīntiān tiānqì bǐjiào shūfu",
        targetTranslation = "Cuaca hari ini lumayan nyaman.",
        sentenceWithBlank = "____ 天气 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "舒服:shūfu", "比较:bǐjiào", "天气:tiānqì"),
        correctAnswer = "今天,舒服",
        audioToSpeak = "今天天气比较舒服。"
    ),
    Exercise(
        id = "u49_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨季出门常备雨伞",
        targetPinyin = "Yǔ jì chūmén chángbèi yǔsǎn",
        targetTranslation = "Saat musim hujan selalu siapkan payung jika keluar.",
        sentenceWithBlank = "____ 季 出门 常备 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨:Yǔ", "雨伞:yǔsǎn", "季:jì", "出门:chūmén"),
        correctAnswer = "雨,雨伞",
        audioToSpeak = "雨季出门常备雨伞。"
    ),
    Exercise(
        id = "u49_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季",
        targetPinyin = "jì",
        targetTranslation = "periode musim",
        correctAnswer = "periode musim",
        audioToSpeak = "季",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s4_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u49_s4_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s4_p1_p1_1", "periode musim", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u49_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        targetTranslation = "dibandingkan / lumayan",
        correctAnswer = "dibandingkan / lumayan",
        audioToSpeak = "比较",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u49_s4_p1_p2_1", "dibandingkan / lumayan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u49_s4_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u49_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u49_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u49_s4_p1_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s4_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s4_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u49_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s4_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s4_p1_q3_pc2_opt4", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s4_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u49_s4_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u49_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p1_q3_1", "季", "jì", "periode musim"),
            MatchPairItem("u49_s4_p1_q3_2", "比较", "bǐjiào", "dibandingkan / lumayan"),
            MatchPairItem("u49_s4_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s4_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode musim",
        sentenceWithBlank = "季 (________)",
        targetHanzi = "季",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "季"
    ),
    Exercise(
        id = "u49_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan / lumayan",
        sentenceWithBlank = "比较 (________)",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        correctAnswer = "bijiao",
        keyboardKeys = listOf("b", "i", "j", "a", "o", "e", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "比较"
    ),
    Exercise(
        id = "u49_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 比较 舒服",
        targetPinyin = "Jīntiān tiānqì bǐjiào shūfu",
        targetTranslation = "Cuaca hari ini lumayan nyaman.",
        options = listOf(
            "Cuaca hari ini lumayan nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini lumayan nyaman.",
        audioToSpeak = "今天天气比较舒服。"
    ),
    Exercise(
        id = "u49_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨 季 出门 常备 雨伞",
        targetPinyin = "Yǔ jì chūmén chángbèi yǔsǎn",
        targetTranslation = "Saat musim hujan selalu siapkan payung jika keluar.",
        options = listOf(
            "Saat musim hujan selalu siapkan payung jika keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat musim hujan selalu siapkan payung jika keluar.",
        audioToSpeak = "雨季出门常备雨伞。"
    ),
    Exercise(
        id = "u49_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 比较 舒服",
        targetPinyin = "Jīntiān tiānqì bǐjiào shūfu",
        targetTranslation = "Cuaca hari ini lumayan nyaman.",
        sentenceWithBlank = "Arti dari 「季」 adalah ________.",
        options = listOf("periode musim", "sejuk", "angin", "bertiup kencang"),
        correctAnswer = "periode musim",
        audioToSpeak = "今天天气比较舒服。"
    ),
    Exercise(
        id = "u49_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini lumayan nyaman.",
        targetHanzi = "今天 天气 比较 舒服",
        targetPinyin = "Jīntiān tiānqì bǐjiào shūfu",
        wordChips = listOf("比较:bǐjiào", "天气:tiānqì", "舒服:shūfu", "今天:Jīntiān"),
        correctAnswer = "今天,天气,比较,舒服",
        illustrationRes = 0,
        audioToSpeak = "今天天气比较舒服。"
    ),
    Exercise(
        id = "u49_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat musim hujan selalu siapkan payung jika keluar.",
        targetHanzi = "雨 季 出门 常备 雨伞",
        targetPinyin = "Yǔ jì chūmén chángbèi yǔsǎn",
        wordChips = listOf("季:jì", "出门:chūmén", "常备:chángbèi", "雨:Yǔ", "雨伞:yǔsǎn"),
        correctAnswer = "雨,季,出门,常备,雨伞",
        audioToSpeak = "雨季出门常备雨伞。"
    )
)

val bab49Stage4Part2Exercises = listOf(
    Exercise(
        id = "u49_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        targetTranslation = "dibandingkan / lumayan",
        correctAnswer = "dibandingkan / lumayan",
        audioToSpeak = "比较",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u49_s4_p2_p1_1", "dibandingkan / lumayan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u49_s4_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u49_s4_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u49_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差",
        targetPinyin = "chà",
        targetTranslation = "kurang / buruk",
        correctAnswer = "kurang / buruk",
        audioToSpeak = "差",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u49_s4_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u49_s4_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s4_p2_p2_1", "kurang / buruk", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u49_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s4_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u49_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u49_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u49_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s4_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u49_s4_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u49_s4_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u49_s4_p2_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u49_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s4_p2_q3_1", "比较", "bǐjiào", "dibandingkan / lumayan"),
            MatchPairItem("u49_s4_p2_q3_2", "差", "chà", "kurang / buruk"),
            MatchPairItem("u49_s4_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s4_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan / lumayan",
        sentenceWithBlank = "比较 (________)",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        correctAnswer = "bijiao",
        keyboardKeys = listOf("b", "i", "j", "a", "o", "e", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "比较"
    ),
    Exercise(
        id = "u49_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang / buruk",
        sentenceWithBlank = "差 (________)",
        targetHanzi = "差",
        targetPinyin = "chà",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "差"
    ),
    Exercise(
        id = "u49_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近几天 空气质量 比较差 建议减少 户外剧烈 运动",
        targetPinyin = "Zuìjìnjǐtiān kōngqìzhìliàng bǐjiàochà jiànyìjiǎnshǎo hùwàijùliè yùndòng",
        targetTranslation = "Beberapa hari ini kualitas udara kurang baik, disarankan kurangi olahraga luar.",
        options = listOf(
            "Beberapa hari ini kualitas udara kurang baik, disarankan kurangi olahraga luar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa hari ini kualitas udara kurang baik, disarankan kurangi olahraga luar.",
        audioToSpeak = "最近几天空气质量比较差建议减少户外剧烈运动。"
    ),
    Exercise(
        id = "u49_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跟去年 相比今年 的雨 季来得 稍微晚了 一两周",
        targetPinyin = "Gēnqùnián xiāngbǐjīnnián deyǔ jìláide shāowēiwǎnle yìliǎngzhōu",
        targetTranslation = "Dibanding tahun lalu musim hujan tahun ini datang agak lambat satu dua minggu.",
        options = listOf(
            "Dibanding tahun lalu musim hujan tahun ini datang agak lambat satu dua minggu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dibanding tahun lalu musim hujan tahun ini datang agak lambat satu dua minggu.",
        audioToSpeak = "跟去年相比今年的雨季来得稍微晚了一两周。"
    ),
    Exercise(
        id = "u49_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最近几天 空气质量 比较差 建议减少 户外剧烈 运动",
        targetPinyin = "Zuìjìnjǐtiān kōngqìzhìliàng bǐjiàochà jiànyìjiǎnshǎo hùwàijùliè yùndòng",
        targetTranslation = "Beberapa hari ini kualitas udara kurang baik, disarankan kurangi olahraga luar.",
        sentenceWithBlank = "Arti dari 「比较」 adalah ________.",
        options = listOf("sejuk", "dibandingkan", "angin", "bertiup kencang"),
        correctAnswer = "dibandingkan",
        audioToSpeak = "最近几天空气质量比较差建议减少户外剧烈运动。"
    ),
    Exercise(
        id = "u49_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa hari ini kualitas udara kurang baik, disarankan kurangi olahraga luar.",
        targetHanzi = "最近几天 空气质量 比较差 建议减少 户外剧烈 运动",
        targetPinyin = "Zuìjìnjǐtiān kōngqìzhìliàng bǐjiàochà jiànyìjiǎnshǎo hùwàijùliè yùndòng",
        wordChips = listOf("运动:yùndòng", "建议减少:jiànyìjiǎnshǎo", "空气质量:kōngqìzhìliàng", "比较差:bǐjiàochà", "最近几天:Zuìjìnjǐtiān", "户外剧烈:hùwàijùliè"),
        correctAnswer = "最近几天,空气质量,比较差,建议减少,户外剧烈,运动",
        illustrationRes = 0,
        audioToSpeak = "最近几天空气质量比较差建议减少户外剧烈运动。"
    ),
    Exercise(
        id = "u49_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dibanding tahun lalu musim hujan tahun ini datang agak lambat satu dua minggu.",
        targetHanzi = "跟去年 相比今年 的雨 季来得 稍微晚了 一两周",
        targetPinyin = "Gēnqùnián xiāngbǐjīnnián deyǔ jìláide shāowēiwǎnle yìliǎngzhōu",
        wordChips = listOf("一两周:yìliǎngzhōu", "的雨:deyǔ", "相比今年:xiāngbǐjīnnián", "稍微晚了:shāowēiwǎnle", "跟去年:Gēnqùnián", "季来得:jìláide"),
        correctAnswer = "跟去年,相比今年,的雨,季来得,稍微晚了,一两周",
        audioToSpeak = "跟去年相比今年的雨季来得稍微晚了一两周。"
    )
)
