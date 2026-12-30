package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 3: Musim Dingin, Empat Musim & Musim
 * Kosakata: 冬天 (dōngtiān), 四季 (sìjì), 季节 (jìjié)
 */

val bab49Stage3Part1Exercises = listOf(
    Exercise(
        id = "u49_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市四季分明",
        targetPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        targetTranslation = "Kota ini memiliki empat musim yang jelas.",
        dialogueSpeakerText = "冬天下雪时风景很美",
        dialogueSpeakerPinyin = "Dōngtiān xiàxuě shí fēngjǐng hěnměi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("城市:chéngshì", "分明:fēnmíng", "座:zuò", "这:Zhè", "四季:sìjì"),
        correctAnswer = "这,座,城市,四季,分明",
        audioToSpeak = "这座城市四季分明。"
    ),
    Exercise(
        id = "u49_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天下雪时风景很美",
        targetPinyin = "Dōngtiān xiàxuě shí fēngjǐng hěnměi",
        targetTranslation = "Saat turun salju di musim dingin pemandangannya sangat indah.",
        dialogueSpeakerText = "这座城市四季分明",
        dialogueSpeakerPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时:shí", "冬天:Dōngtiān", "很美:hěnměi", "风景:fēngjǐng", "下雪:xiàxuě"),
        correctAnswer = "冬天,下雪,时,风景,很美",
        audioToSpeak = "冬天下雪时风景很美。"
    ),
    Exercise(
        id = "u49_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市四季分明",
        targetPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        targetTranslation = "Kota ini memiliki empat musim yang jelas.",
        sentenceWithBlank = "____ 座 城市 四季 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "分明:fēnmíng", "城市:chéngshì", "座:zuò"),
        correctAnswer = "这,分明",
        audioToSpeak = "这座城市四季分明。"
    ),
    Exercise(
        id = "u49_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天下雪时风景很美",
        targetPinyin = "Dōngtiān xiàxuě shí fēngjǐng hěnměi",
        targetTranslation = "Saat turun salju di musim dingin pemandangannya sangat indah.",
        sentenceWithBlank = "____ 下雪 时 风景 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "很美:hěnměi", "时:shí", "风景:fēngjǐng"),
        correctAnswer = "冬天,很美",
        audioToSpeak = "冬天下雪时风景很美。"
    ),
    Exercise(
        id = "u49_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        targetTranslation = "musim dingin",
        correctAnswer = "musim dingin",
        audioToSpeak = "冬天",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_p1_1", "musim dingin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s3_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s3_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u49_s3_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u49_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        targetTranslation = "empat musim",
        correctAnswer = "empat musim",
        audioToSpeak = "四季",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_p2_1", "empat musim", "", R.drawable.art_num_digits, true),
            PictureOption("u49_s3_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s3_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u49_s3_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u49_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u49_s3_p1_q3_pc1_opt3", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s3_p1_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s3_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u49_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s3_p1_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s3_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u49_s3_p1_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u49_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p1_q3_1", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u49_s3_p1_q3_2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s3_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s3_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim dingin",
        sentenceWithBlank = "冬天 (________)",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        correctAnswer = "dongtian",
        keyboardKeys = listOf("d", "o", "n", "g", "t", "i", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "冬天"
    ),
    Exercise(
        id = "u49_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat musim",
        sentenceWithBlank = "四季 (________)",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        correctAnswer = "siji",
        keyboardKeys = listOf("s", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "四季"
    ),
    Exercise(
        id = "u49_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 城市 四季 分明",
        targetPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        targetTranslation = "Kota ini memiliki empat musim yang jelas.",
        options = listOf(
            "Kota ini memiliki empat musim yang jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota ini memiliki empat musim yang jelas.",
        audioToSpeak = "这座城市四季分明。"
    ),
    Exercise(
        id = "u49_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 下雪 时 风景 很美",
        targetPinyin = "Dōngtiān xiàxuě shí fēngjǐng hěnměi",
        targetTranslation = "Saat turun salju di musim dingin pemandangannya sangat indah.",
        options = listOf(
            "Saat turun salju di musim dingin pemandangannya sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat turun salju di musim dingin pemandangannya sangat indah.",
        audioToSpeak = "冬天下雪时风景很美。"
    ),
    Exercise(
        id = "u49_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 座 城市 四季 分明",
        targetPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        targetTranslation = "Kota ini memiliki empat musim yang jelas.",
        sentenceWithBlank = "Arti dari 「冬天」 adalah ________.",
        options = listOf("angin", "bertiup kencang", "musim dingin", "sejuk"),
        correctAnswer = "musim dingin",
        audioToSpeak = "这座城市四季分明。"
    ),
    Exercise(
        id = "u49_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini memiliki empat musim yang jelas.",
        targetHanzi = "这 座 城市 四季 分明",
        targetPinyin = "Zhè zuò chéngshì sìjì fēnmíng",
        wordChips = listOf("城市:chéngshì", "分明:fēnmíng", "座:zuò", "这:Zhè", "四季:sìjì"),
        correctAnswer = "这,座,城市,四季,分明",
        illustrationRes = 0,
        audioToSpeak = "这座城市四季分明。"
    ),
    Exercise(
        id = "u49_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat turun salju di musim dingin pemandangannya sangat indah.",
        targetHanzi = "冬天 下雪 时 风景 很美",
        targetPinyin = "Dōngtiān xiàxuě shí fēngjǐng hěnměi",
        wordChips = listOf("时:shí", "冬天:Dōngtiān", "很美:hěnměi", "风景:fēngjǐng", "下雪:xiàxuě"),
        correctAnswer = "冬天,下雪,时,风景,很美",
        audioToSpeak = "冬天下雪时风景很美。"
    )
)

val bab49Stage3Part2Exercises = listOf(
    Exercise(
        id = "u49_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        targetTranslation = "empat musim",
        correctAnswer = "empat musim",
        audioToSpeak = "四季",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s3_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u49_s3_p2_p1_1", "empat musim", "", R.drawable.art_num_digits, true),
            PictureOption("u49_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u49_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        targetTranslation = "musim",
        correctAnswer = "musim",
        audioToSpeak = "季节",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u49_s3_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u49_s3_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s3_p2_p2_1", "musim", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u49_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u49_s3_p2_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s3_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u49_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s3_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u49_s3_p2_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s3_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u49_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p2_q3_1", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s3_p2_q3_2", "季节", "jìjié", "musim"),
            MatchPairItem("u49_s3_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s3_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat musim",
        sentenceWithBlank = "四季 (________)",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        correctAnswer = "siji",
        keyboardKeys = listOf("s", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "四季"
    ),
    Exercise(
        id = "u49_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim",
        sentenceWithBlank = "季节 (________)",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        correctAnswer = "jijie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "季节"
    ),
    Exercise(
        id = "u49_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昆明气候 温和四季 如春每年 吸引无数 游客前来 度假",
        targetPinyin = "Kūnmíngqìhòu wēnhésìjì rúchūnměinián xīyǐnwúshù yóukèqiánlái dùjià",
        targetTranslation = "Iklim Kunming sejuk seperti musim semi sepanjang tahun, menarik banyak wisatawan.",
        options = listOf(
            "Iklim Kunming sejuk seperti musim semi sepanjang tahun, menarik banyak wisatawan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Iklim Kunming sejuk seperti musim semi sepanjang tahun, menarik banyak wisatawan.",
        audioToSpeak = "昆明气候温和四季如春每年吸引无数游客前来度假。"
    ),
    Exercise(
        id = "u49_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同季节有 不同的当季 水果吃 起来既 新鲜又 实惠",
        targetPinyin = "Bùtóngjìjiéyǒu bùtóngdedāngjì shuǐguǒchī qǐláijì xīnxiānyòu shíhuì",
        targetTranslation = "Setiap musim memiliki buah musiman berbeda yang segar sekaligus terjangkau.",
        options = listOf(
            "Setiap musim memiliki buah musiman berbeda yang segar sekaligus terjangkau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap musim memiliki buah musiman berbeda yang segar sekaligus terjangkau.",
        audioToSpeak = "不同季节有不同的当季水果吃起来既新鲜又实惠。"
    ),
    Exercise(
        id = "u49_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昆明气候 温和四季 如春每年 吸引无数 游客前来 度假",
        targetPinyin = "Kūnmíngqìhòu wēnhésìjì rúchūnměinián xīyǐnwúshù yóukèqiánlái dùjià",
        targetTranslation = "Iklim Kunming sejuk seperti musim semi sepanjang tahun, menarik banyak wisatawan.",
        sentenceWithBlank = "Arti dari 「四季」 adalah ________.",
        options = listOf("angin", "empat musim", "sejuk", "bertiup kencang"),
        correctAnswer = "empat musim",
        audioToSpeak = "昆明气候温和四季如春每年吸引无数游客前来度假。"
    ),
    Exercise(
        id = "u49_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim Kunming sejuk seperti musim semi sepanjang tahun, menarik banyak wisatawan.",
        targetHanzi = "昆明气候 温和四季 如春每年 吸引无数 游客前来 度假",
        targetPinyin = "Kūnmíngqìhòu wēnhésìjì rúchūnměinián xīyǐnwúshù yóukèqiánlái dùjià",
        wordChips = listOf("如春每年:rúchūnměinián", "吸引无数:xīyǐnwúshù", "度假:dùjià", "游客前来:yóukèqiánlái", "温和四季:wēnhésìjì", "昆明气候:Kūnmíngqìhòu"),
        correctAnswer = "昆明气候,温和四季,如春每年,吸引无数,游客前来,度假",
        illustrationRes = 0,
        audioToSpeak = "昆明气候温和四季如春每年吸引无数游客前来度假。"
    ),
    Exercise(
        id = "u49_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap musim memiliki buah musiman berbeda yang segar sekaligus terjangkau.",
        targetHanzi = "不同季节有 不同的当季 水果吃 起来既 新鲜又 实惠",
        targetPinyin = "Bùtóngjìjiéyǒu bùtóngdedāngjì shuǐguǒchī qǐláijì xīnxiānyòu shíhuì",
        wordChips = listOf("不同的当季:bùtóngdedāngjì", "水果吃:shuǐguǒchī", "不同季节有:Bùtóngjìjiéyǒu", "起来既:qǐláijì", "新鲜又:xīnxiānyòu", "实惠:shíhuì"),
        correctAnswer = "不同季节有,不同的当季,水果吃,起来既,新鲜又,实惠",
        audioToSpeak = "不同季节有不同的当季水果吃起来既新鲜又实惠。"
    )
)
