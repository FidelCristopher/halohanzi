package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 1: Angin, Bertiup & Sejuk
 * Kosakata: 风 (fēng), 刮 (guā), 凉快 (liángkuai)
 */

val bab49Stage1Part1Exercises = listOf(
    Exercise(
        id = "u49_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚起风了很凉快",
        targetPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        targetTranslation = "Sore hari angin bertiup terasa sangat sejuk.",
        dialogueSpeakerText = "外面刮大风了关窗吧",
        dialogueSpeakerPinyin = "Wàimiàn guādà fēngle guānchuāng ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "很:hěn", "凉快:liángkuai", "傍晚:Bàngwǎn", "起风:qǐfēng"),
        correctAnswer = "傍晚,起风,了,很,凉快",
        audioToSpeak = "傍晚起风了很凉快。"
    ),
    Exercise(
        id = "u49_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面刮大风了关窗吧",
        targetPinyin = "Wàimiàn guādà fēngle guānchuāng ba",
        targetTranslation = "Di luar angin bertiup kencang, tutup jendela yuk.",
        dialogueSpeakerText = "傍晚起风了很凉快",
        dialogueSpeakerPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        dialogueBlankIsFirst = false,
        wordChips = listOf("关窗:guānchuāng", "外面:Wàimiàn", "刮大:guādà", "风了:fēngle", "吧:ba"),
        correctAnswer = "外面,刮大,风了,关窗,吧",
        audioToSpeak = "外面刮大风了关窗吧。"
    ),
    Exercise(
        id = "u49_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚起风了很凉快",
        targetPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        targetTranslation = "Sore hari angin bertiup terasa sangat sejuk.",
        sentenceWithBlank = "____ 起风 了 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "凉快:liángkuai", "了:le", "很:hěn"),
        correctAnswer = "傍晚,凉快",
        audioToSpeak = "傍晚起风了很凉快。"
    ),
    Exercise(
        id = "u49_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面刮大风了关窗吧",
        targetPinyin = "Wàimiàn guādà fēngle guānchuāng ba",
        targetTranslation = "Di luar angin bertiup kencang, tutup jendela yuk.",
        sentenceWithBlank = "____ 刮大 风了 关窗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "吧:ba", "关窗:guānchuāng", "刮大:guādà"),
        correctAnswer = "外面,吧",
        audioToSpeak = "外面刮大风了关窗吧。"
    ),
    Exercise(
        id = "u49_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_p1_1", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s1_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u49_s1_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u49_s1_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u49_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u49_s1_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u49_s1_p1_p2_1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s1_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u49_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        targetTranslation = "sejuk / adem",
        correctAnswer = "sejuk / adem",
        audioToSpeak = "凉快",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u49_s1_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u49_s1_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u49_s1_p1_q3_pc1_opt3", "sejuk / adem", "", R.drawable.art_weather_cold, true)
        )
    ),
    Exercise(
        id = "u49_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        targetTranslation = "musim semi",
        correctAnswer = "musim semi",
        audioToSpeak = "春天",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u49_s1_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s1_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u49_s1_p1_q3_pc2_opt4", "musim semi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u49_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p1_q3_1", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p1_q3_2", "刮", "guā", "bertiup kencang"),
            MatchPairItem("u49_s1_p1_q3_3", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u49_s1_p1_q3_4", "春天", "chūntiān", "musim semi")
        )
    ),
    Exercise(
        id = "u49_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin",
        sentenceWithBlank = "风 (________)",
        targetHanzi = "风",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "风"
    ),
    Exercise(
        id = "u49_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertiup kencang",
        sentenceWithBlank = "刮 (________)",
        targetHanzi = "刮",
        targetPinyin = "guā",
        correctAnswer = "gua",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "刮"
    ),
    Exercise(
        id = "u49_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 起风 了 很 凉快",
        targetPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        targetTranslation = "Sore hari angin bertiup terasa sangat sejuk.",
        options = listOf(
            "Sore hari angin bertiup terasa sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari angin bertiup terasa sangat sejuk.",
        audioToSpeak = "傍晚起风了很凉快。"
    ),
    Exercise(
        id = "u49_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 刮大 风了 关窗 吧",
        targetPinyin = "Wàimiàn guādà fēngle guānchuāng ba",
        targetTranslation = "Di luar angin bertiup kencang, tutup jendela yuk.",
        options = listOf(
            "Di luar angin bertiup kencang, tutup jendela yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar angin bertiup kencang, tutup jendela yuk.",
        audioToSpeak = "外面刮大风了关窗吧。"
    ),
    Exercise(
        id = "u49_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "傍晚 起风 了 很 凉快",
        targetPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        targetTranslation = "Sore hari angin bertiup terasa sangat sejuk.",
        sentenceWithBlank = "Sore hari ________ bertiup terasa sangat sejuk.",
        options = listOf("musim semi", "sejuk", "angin", "bertiup kencang"),
        correctAnswer = "angin",
        audioToSpeak = "傍晚起风了很凉快。"
    ),
    Exercise(
        id = "u49_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore hari angin bertiup terasa sangat sejuk.",
        targetHanzi = "傍晚 起风 了 很 凉快",
        targetPinyin = "Bàngwǎn qǐfēng le hěn liángkuai",
        wordChips = listOf("了:le", "很:hěn", "凉快:liángkuai", "傍晚:Bàngwǎn", "起风:qǐfēng"),
        correctAnswer = "傍晚,起风,了,很,凉快",
        illustrationRes = 0,
        audioToSpeak = "傍晚起风了很凉快。"
    ),
    Exercise(
        id = "u49_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar angin bertiup kencang, tutup jendela yuk.",
        targetHanzi = "外面 刮大 风了 关窗 吧",
        targetPinyin = "Wàimiàn guādà fēngle guānchuāng ba",
        wordChips = listOf("关窗:guānchuāng", "外面:Wàimiàn", "刮大:guādà", "风了:fēngle", "吧:ba"),
        correctAnswer = "外面,刮大,风了,关窗,吧",
        audioToSpeak = "外面刮大风了关窗吧。"
    )
)

val bab49Stage1Part2Exercises = listOf(
    Exercise(
        id = "u49_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_p1_1", "bertiup kencang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u49_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u49_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u49_s1_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u49_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        targetTranslation = "sejuk / adem",
        correctAnswer = "sejuk / adem",
        audioToSpeak = "凉快",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u49_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u49_s1_p2_p2_1", "sejuk / adem", "", R.drawable.art_weather_cold, true),
            PictureOption("u49_s1_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u49_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_q3_pc1_opt2", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u49_s1_p2_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u49_s1_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u49_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        targetTranslation = "musim semi",
        correctAnswer = "musim semi",
        audioToSpeak = "春天",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u49_s1_p2_q3_pc2_opt2", "musim semi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s1_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u49_s1_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u49_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p2_q3_1", "刮", "guā", "bertiup kencang"),
            MatchPairItem("u49_s1_p2_q3_2", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u49_s1_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p2_q3_4", "春天", "chūntiān", "musim semi")
        )
    ),
    Exercise(
        id = "u49_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertiup kencang",
        sentenceWithBlank = "刮 (________)",
        targetHanzi = "刮",
        targetPinyin = "guā",
        correctAnswer = "gua",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "刮"
    ),
    Exercise(
        id = "u49_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejuk / adem",
        sentenceWithBlank = "凉快 (________)",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        correctAnswer = "liangkuai",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "k", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "凉快"
    ),
    Exercise(
        id = "u49_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一场阵雨 过后 闷热的 空气顿时 变得非常 凉快",
        targetPinyin = "Yìchǎngzhènyǔ guòhòu mēnrède kōngqìdùnshí biàndefēicháng liángkuai",
        targetTranslation = "Setelah hujan deras sebentar, udara yang gerah langsung terasa sangat sejuk.",
        options = listOf(
            "Setelah hujan deras sebentar, udara yang gerah langsung terasa sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan deras sebentar, udara yang gerah langsung terasa sangat sejuk.",
        audioToSpeak = "一场阵雨过后闷热的空气顿时变得非常凉快。"
    ),
    Exercise(
        id = "u49_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气预报说 今晚会刮 大风出门 记得 多穿件 外套",
        targetPinyin = "Tiānqìyùbàoshuō jīnwǎnhuìguā dàfēngchūmén jìde duōchuānjiàn wàitào",
        targetTranslation = "Prakiraan cuaca bilang malam ini angin kencang, keluar ingat pakai jaket.",
        options = listOf(
            "Prakiraan cuaca bilang malam ini angin kencang, keluar ingat pakai jaket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Prakiraan cuaca bilang malam ini angin kencang, keluar ingat pakai jaket.",
        audioToSpeak = "天气预报说今晚会刮大风出门记得多穿件外套。"
    ),
    Exercise(
        id = "u49_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "一场阵雨 过后 闷热的 空气顿时 变得非常 凉快",
        targetPinyin = "Yìchǎngzhènyǔ guòhòu mēnrède kōngqìdùnshí biàndefēicháng liángkuai",
        targetTranslation = "Setelah hujan deras sebentar, udara yang gerah langsung terasa sangat sejuk.",
        sentenceWithBlank = "Arti dari 「刮」 adalah ________.",
        options = listOf("sejuk", "angin", "bertiup kencang", "musim semi"),
        correctAnswer = "bertiup kencang",
        audioToSpeak = "一场阵雨过后闷热的空气顿时变得非常凉快。"
    ),
    Exercise(
        id = "u49_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan deras sebentar, udara yang gerah langsung terasa sangat sejuk.",
        targetHanzi = "一场阵雨 过后 闷热的 空气顿时 变得非常 凉快",
        targetPinyin = "Yìchǎngzhènyǔ guòhòu mēnrède kōngqìdùnshí biàndefēicháng liángkuai",
        wordChips = listOf("一场阵雨:Yìchǎngzhènyǔ", "闷热的:mēnrède", "凉快:liángkuai", "变得非常:biàndefēicháng", "过后:guòhòu", "空气顿时:kōngqìdùnshí"),
        correctAnswer = "一场阵雨,过后,闷热的,空气顿时,变得非常,凉快",
        illustrationRes = 0,
        audioToSpeak = "一场阵雨过后闷热的空气顿时变得非常凉快。"
    ),
    Exercise(
        id = "u49_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Prakiraan cuaca bilang malam ini angin kencang, keluar ingat pakai jaket.",
        targetHanzi = "天气预报说 今晚会刮 大风出门 记得 多穿件 外套",
        targetPinyin = "Tiānqìyùbàoshuō jīnwǎnhuìguā dàfēngchūmén jìde duōchuānjiàn wàitào",
        wordChips = listOf("记得:jìde", "今晚会刮:jīnwǎnhuìguā", "多穿件:duōchuānjiàn", "外套:wàitào", "天气预报说:Tiānqìyùbàoshuō", "大风出门:dàfēngchūmén"),
        correctAnswer = "天气预报说,今晚会刮,大风出门,记得,多穿件,外套",
        audioToSpeak = "天气预报说今晚会刮大风出门记得多穿件外套。"
    )
)
