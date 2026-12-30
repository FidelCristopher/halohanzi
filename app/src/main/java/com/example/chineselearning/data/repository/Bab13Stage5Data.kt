package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 5: Turun Salju, Sangat & Sungguh
 * Kosakata: 下雪 (xià xuě), 非常 (fēicháng), 真 (zhēn)
 */

val bab13Stage5Part1Exercises = listOf(
    Exercise(
        id = "u13_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北京冬天会下雪",
        targetPinyin = "Běijīng dōngtiān huì xiàxuě",
        targetTranslation = "Di Beijing musim dingin turun salju.",
        dialogueSpeakerText = "今天风真凉快",
        dialogueSpeakerPinyin = "Jīntiān fēng zhēn liángkuai",
        dialogueBlankIsFirst = true,
        wordChips = listOf("北京:Běijīng", "冬天:dōngtiān", "下雪:xiàxuě", "会:huì"),
        correctAnswer = "北京,冬天,会,下雪",
        audioToSpeak = "北京冬天会下雪。"
    ),
    Exercise(
        id = "u13_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天风真凉快",
        targetPinyin = "Jīntiān fēng zhēn liángkuai",
        targetTranslation = "Angin hari ini benar-benar sejuk.",
        dialogueSpeakerText = "北京冬天会下雪",
        dialogueSpeakerPinyin = "Běijīng dōngtiān huì xiàxuě",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "今天:Jīntiān", "凉快:liángkuai", "风:fēng"),
        correctAnswer = "今天,风,真,凉快",
        audioToSpeak = "今天风真凉快。"
    ),
    Exercise(
        id = "u13_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北京冬天会下雪",
        targetPinyin = "Běijīng dōngtiān huì xiàxuě",
        targetTranslation = "Di Beijing musim dingin turun salju.",
        sentenceWithBlank = "____ 冬天 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北京:Běijīng", "下雪:xiàxuě", "冬天:dōngtiān", "会:huì"),
        correctAnswer = "北京,下雪",
        audioToSpeak = "北京冬天会下雪。"
    ),
    Exercise(
        id = "u13_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天风真凉快",
        targetPinyin = "Jīntiān fēng zhēn liángkuai",
        targetTranslation = "Angin hari ini benar-benar sejuk.",
        sentenceWithBlank = "____ 风 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "凉快:liángkuai", "真:zhēn", "风:fēng"),
        correctAnswer = "今天,凉快",
        audioToSpeak = "今天风真凉快。"
    ),
    Exercise(
        id = "u13_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下雪",
        targetPinyin = "xià xuě",
        targetTranslation = "turun salju",
        correctAnswer = "turun salju",
        audioToSpeak = "下雪",
        pictureOptions = listOf(
            PictureOption("u13_s5_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s5_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u13_s5_p1_p1_1", "turun salju", "", R.drawable.art_pos_down, true),
            PictureOption("u13_s5_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u13_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "非常",
        targetPinyin = "fēicháng",
        targetTranslation = "sangat",
        correctAnswer = "sangat",
        audioToSpeak = "非常",
        pictureOptions = listOf(
            PictureOption("u13_s5_p1_p2_1", "sangat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u13_s5_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u13_s5_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u13_s5_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u13_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s5_p1_q3_pc1_opt3", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u13_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u13_s5_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u13_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s5_p1_q3_pc2_opt2", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s5_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u13_s5_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u13_s5_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u13_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s5_p1_q3_1", "下雪", "xià xuě", "turun salju"),
            MatchPairItem("u13_s5_p1_q3_2", "非常", "fēicháng", "sangat"),
            MatchPairItem("u13_s5_p1_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s5_p1_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun salju",
        sentenceWithBlank = "下雪 (________)",
        targetHanzi = "下雪",
        targetPinyin = "xià xuě",
        correctAnswer = "xiaxue",
        keyboardKeys = listOf("x", "i", "a", "u", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "下雪"
    ),
    Exercise(
        id = "u13_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat",
        sentenceWithBlank = "非常 (________)",
        targetHanzi = "非常",
        targetPinyin = "fēicháng",
        correctAnswer = "feichang",
        keyboardKeys = listOf("f", "e", "i", "c", "h", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "非常"
    ),
    Exercise(
        id = "u13_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北京 冬天 会 下雪",
        targetPinyin = "Běijīng dōngtiān huì xiàxuě",
        targetTranslation = "Di Beijing musim dingin turun salju.",
        options = listOf(
            "Di Beijing musim dingin turun salju.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di Beijing musim dingin turun salju.",
        audioToSpeak = "北京冬天会下雪。"
    ),
    Exercise(
        id = "u13_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 风 真 凉快",
        targetPinyin = "Jīntiān fēng zhēn liángkuai",
        targetTranslation = "Angin hari ini benar-benar sejuk.",
        options = listOf(
            "Angin hari ini benar-benar sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Angin hari ini benar-benar sejuk.",
        audioToSpeak = "今天风真凉快。"
    ),
    Exercise(
        id = "u13_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "北京 冬天 会 下雪",
        targetPinyin = "Běijīng dōngtiān huì xiàxuě",
        targetTranslation = "Di Beijing musim dingin turun salju.",
        sentenceWithBlank = "Di Beijing musim dingin ________.",
        options = listOf("cuaca", "hari", "turun salju", "bagaimana"),
        correctAnswer = "turun salju",
        audioToSpeak = "北京冬天会下雪。"
    ),
    Exercise(
        id = "u13_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di Beijing musim dingin turun salju.",
        targetHanzi = "北京 冬天 会 下雪",
        targetPinyin = "Běijīng dōngtiān huì xiàxuě",
        wordChips = listOf("北京:Běijīng", "冬天:dōngtiān", "下雪:xiàxuě", "会:huì"),
        correctAnswer = "北京,冬天,会,下雪",
        illustrationRes = 0,
        audioToSpeak = "北京冬天会下雪。"
    ),
    Exercise(
        id = "u13_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Angin hari ini benar-benar sejuk.",
        targetHanzi = "今天 风 真 凉快",
        targetPinyin = "Jīntiān fēng zhēn liángkuai",
        wordChips = listOf("真:zhēn", "今天:Jīntiān", "凉快:liángkuai", "风:fēng"),
        correctAnswer = "今天,风,真,凉快",
        audioToSpeak = "今天风真凉快。"
    )
)

val bab13Stage5Part2Exercises = listOf(
    Exercise(
        id = "u13_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "非常",
        targetPinyin = "fēicháng",
        targetTranslation = "sangat",
        correctAnswer = "sangat",
        audioToSpeak = "非常",
        pictureOptions = listOf(
            PictureOption("u13_s5_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u13_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u13_s5_p2_p1_1", "sangat", "", R.drawable.art_edu_study, true),
            PictureOption("u13_s5_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u13_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真",
        targetPinyin = "zhēn",
        targetTranslation = "sungguh / benar-benar",
        correctAnswer = "sungguh / benar-benar",
        audioToSpeak = "真",
        pictureOptions = listOf(
            PictureOption("u13_s5_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u13_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u13_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u13_s5_p2_p2_1", "sungguh / benar-benar", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u13_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s5_p2_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u13_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u13_s5_p2_q3_pc1_opt1", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s5_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u13_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s5_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u13_s5_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u13_s5_p2_q3_pc2_opt1", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s5_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u13_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s5_p2_q3_1", "非常", "fēicháng", "sangat"),
            MatchPairItem("u13_s5_p2_q3_2", "真", "zhēn", "sungguh / benar-benar"),
            MatchPairItem("u13_s5_p2_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s5_p2_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat",
        sentenceWithBlank = "非常 (________)",
        targetHanzi = "非常",
        targetPinyin = "fēicháng",
        correctAnswer = "feichang",
        keyboardKeys = listOf("f", "e", "i", "c", "h", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "非常"
    ),
    Exercise(
        id = "u13_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh / benar-benar",
        sentenceWithBlank = "真 (________)",
        targetHanzi = "真",
        targetPinyin = "zhēn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "真"
    ),
    Exercise(
        id = "u13_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨天 晚上 下雪了 公园里 非常 美",
        targetPinyin = "Zuótiān wǎnshang xiàxuěle gōngyuánlǐ fēicháng měi",
        targetTranslation = "Semalam turun salju, di dalam taman sangat indah.",
        options = listOf(
            "Semalam turun salju, di dalam taman sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam turun salju, di dalam taman sangat indah.",
        audioToSpeak = "昨天晚上下雪了公园里非常美。"
    ),
    Exercise(
        id = "u13_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后的 空气 非常 新鲜 真 舒服",
        targetPinyin = "Yǔhòude kōngqì fēicháng xīnxiān zhēn shūfu",
        targetTranslation = "Udara setelah hujan sangat segar, sungguh nyaman.",
        options = listOf(
            "Udara setelah hujan sangat segar, sungguh nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Udara setelah hujan sangat segar, sungguh nyaman.",
        audioToSpeak = "雨后的空气非常新鲜真舒服。"
    ),
    Exercise(
        id = "u13_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨天 晚上 下雪了 公园里 非常 美",
        targetPinyin = "Zuótiān wǎnshang xiàxuěle gōngyuánlǐ fēicháng měi",
        targetTranslation = "Semalam turun salju, di dalam taman sangat indah.",
        sentenceWithBlank = "Semalam turun salju, di dalam taman ________ indah.",
        options = listOf("cuaca", "sangat", "bagaimana", "hari"),
        correctAnswer = "sangat",
        audioToSpeak = "昨天晚上下雪了公园里非常美。"
    ),
    Exercise(
        id = "u13_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam turun salju, di dalam taman sangat indah.",
        targetHanzi = "昨天 晚上 下雪了 公园里 非常 美",
        targetPinyin = "Zuótiān wǎnshang xiàxuěle gōngyuánlǐ fēicháng měi",
        wordChips = listOf("晚上:wǎnshang", "公园里:gōngyuánlǐ", "昨天:Zuótiān", "下雪了:xiàxuěle", "非常:fēicháng", "美:měi"),
        correctAnswer = "昨天,晚上,下雪了,公园里,非常,美",
        illustrationRes = 0,
        audioToSpeak = "昨天晚上下雪了公园里非常美。"
    ),
    Exercise(
        id = "u13_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Udara setelah hujan sangat segar, sungguh nyaman.",
        targetHanzi = "雨后的 空气 非常 新鲜 真 舒服",
        targetPinyin = "Yǔhòude kōngqì fēicháng xīnxiān zhēn shūfu",
        wordChips = listOf("雨后的:Yǔhòude", "真:zhēn", "非常:fēicháng", "空气:kōngqì", "舒服:shūfu", "新鲜:xīnxiān"),
        correctAnswer = "雨后的,空气,非常,新鲜,真,舒服",
        audioToSpeak = "雨后的空气非常新鲜真舒服。"
    )
)
