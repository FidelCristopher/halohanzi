package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 1: Negosiasi, Berdiskusi & Wawancara
 * Kosakata: 谈判 (tánpàn), 谈论 (tánlùn), 访谈 (fǎngtán)
 */

val bab242Stage1Part1Exercises = listOf(
    Exercise(
        id = "u242_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过三天谈判双方终于达成协议",
        targetPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        targetTranslation = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        dialogueSpeakerText = "午休时同事们正在谈论新上映的电影",
        dialogueSpeakerPinyin = "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("双方:shuāngfāng", "终于:zhōngyú", "谈判:tánpàn", "协议:xiéyì", "达成:dáchéng", "三天:sāntiān", "经过:Jīngguò"),
        correctAnswer = "经过,三天,谈判,双方,终于,达成,协议",
        audioToSpeak = "经过三天谈判双方终于达成协议。"
    ),
    Exercise(
        id = "u242_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "午休时同事们正在谈论新上映的电影",
        targetPinyin = "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng",
        targetTranslation = "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
        dialogueSpeakerText = "经过三天谈判双方终于达成协议",
        dialogueSpeakerPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时:shí", "电影:diànyǐng", "谈论:tánlùn", "上映的:shàngyìngde", "同事们:tóngshìmen", "正在:zhèngzài", "新:xīn", "午休:Wǔxiū"),
        correctAnswer = "午休,时,同事们,正在,谈论,新,上映的,电影",
        audioToSpeak = "午休时同事们正在谈论新上映的电影。"
    ),
    Exercise(
        id = "u242_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过三天谈判双方终于达成协议",
        targetPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        targetTranslation = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        sentenceWithBlank = "____ 三天 谈判 双方 终于 达成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "协议:xiéyì", "双方:shuāngfāng", "终于:zhōngyú"),
        correctAnswer = "经过,协议",
        audioToSpeak = "经过三天谈判双方终于达成协议。"
    ),
    Exercise(
        id = "u242_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "午休时同事们正在谈论新上映的电影",
        targetPinyin = "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng",
        targetTranslation = "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
        sentenceWithBlank = "____ 时 同事们 正在 谈论 新 上映的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("午休:Wǔxiū", "电影:diànyǐng", "时:shí", "谈论:tánlùn"),
        correctAnswer = "午休,电影",
        audioToSpeak = "午休时同事们正在谈论新上映的电影。"
    ),
    Exercise(
        id = "u242_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s1_p1_p1_1", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s1_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u242_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u242_s1_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u242_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s1_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u242_s1_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u242_s1_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u242_s1_p1_p2_1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "访谈",
        targetPinyin = "fǎngtán",
        targetTranslation = "wawancara / bincang",
        correctAnswer = "wawancara / bincang",
        audioToSpeak = "访谈",
        pictureOptions = listOf(
            PictureOption("u242_s1_p1_q3_pc1_opt1", "wawancara / bincang", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s1_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u242_s1_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u242_s1_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u242_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保障",
        targetPinyin = "bǎozhàng",
        targetTranslation = "menjamin / perlindungan",
        correctAnswer = "menjamin / perlindungan",
        audioToSpeak = "保障",
        pictureOptions = listOf(
            PictureOption("u242_s1_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s1_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u242_s1_p1_q3_pc2_opt4", "menjamin / perlindungan", "", R.drawable.art_law_police_station, true),
            PictureOption("u242_s1_p1_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u242_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s1_p1_q3_1", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s1_p1_q3_2", "谈论", "tánlùn", "membicarakan / berdiskusi"),
            MatchPairItem("u242_s1_p1_q3_3", "访谈", "fǎngtán", "wawancara / bincang"),
            MatchPairItem("u242_s1_p1_q3_4", "保障", "bǎozhàng", "menjamin / perlindungan")
        )
    ),
    Exercise(
        id = "u242_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernegosiasi",
        sentenceWithBlank = "谈判 (________)",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        correctAnswer = "tanpan",
        keyboardKeys = listOf("t", "a", "n", "p", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "谈判"
    ),
    Exercise(
        id = "u242_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membicarakan / berdiskusi",
        sentenceWithBlank = "谈论 (________)",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        correctAnswer = "tanlun",
        keyboardKeys = listOf("t", "a", "n", "l", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "谈论"
    ),
    Exercise(
        id = "u242_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 三天 谈判 双方 终于 达成 协议",
        targetPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        targetTranslation = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        options = listOf(
            "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        audioToSpeak = "经过三天谈判双方终于达成协议。"
    ),
    Exercise(
        id = "u242_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "午休 时 同事们 正在 谈论 新 上映的 电影",
        targetPinyin = "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng",
        targetTranslation = "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
        options = listOf(
            "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
        audioToSpeak = "午休时同事们正在谈论新上映的电影。"
    ),
    Exercise(
        id = "u242_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 三天 谈判 双方 终于 达成 协议",
        targetPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        targetTranslation = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        sentenceWithBlank = "Setelah tiga hari ________, kedua pihak akhirnya mencapai kesepakatan.",
        options = listOf("membicarakan", "bernegosiasi", "wawancara", "menjamin"),
        correctAnswer = "bernegosiasi",
        audioToSpeak = "经过三天谈判双方终于达成协议。"
    ),
    Exercise(
        id = "u242_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.",
        targetHanzi = "经过 三天 谈判 双方 终于 达成 协议",
        targetPinyin = "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì",
        wordChips = listOf("双方:shuāngfāng", "终于:zhōngyú", "谈判:tánpàn", "协议:xiéyì", "达成:dáchéng", "三天:sāntiān", "经过:Jīngguò"),
        correctAnswer = "经过,三天,谈判,双方,终于,达成,协议",
        illustrationRes = 0,
        audioToSpeak = "经过三天谈判双方终于达成协议。"
    ),
    Exercise(
        id = "u242_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat istirahat siang, rekan kerja sedang membicarakan film yang baru tayang.",
        targetHanzi = "午休 时 同事们 正在 谈论 新 上映的 电影",
        targetPinyin = "Wǔxiū shí tóngshìmen zhèngzài tánlùn xīn shàngyìngde diànyǐng",
        wordChips = listOf("时:shí", "电影:diànyǐng", "谈论:tánlùn", "上映的:shàngyìngde", "同事们:tóngshìmen", "正在:zhèngzài", "新:xīn", "午休:Wǔxiū"),
        correctAnswer = "午休,时,同事们,正在,谈论,新,上映的,电影",
        audioToSpeak = "午休时同事们正在谈论新上映的电影。"
    )
)

val bab242Stage1Part2Exercises = listOf(
    Exercise(
        id = "u242_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s1_p2_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u242_s1_p2_p1_1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s1_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u242_s1_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u242_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "访谈",
        targetPinyin = "fǎngtán",
        targetTranslation = "wawancara / bincang",
        correctAnswer = "wawancara / bincang",
        audioToSpeak = "访谈",
        pictureOptions = listOf(
            PictureOption("u242_s1_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u242_s1_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u242_s1_p2_p2_1", "wawancara / bincang", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u242_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s1_p2_q3_pc1_opt3", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s1_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u242_s1_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u242_s1_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u242_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保障",
        targetPinyin = "bǎozhàng",
        targetTranslation = "menjamin / perlindungan",
        correctAnswer = "menjamin / perlindungan",
        audioToSpeak = "保障",
        pictureOptions = listOf(
            PictureOption("u242_s1_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u242_s1_p2_q3_pc2_opt4", "menjamin / perlindungan", "", R.drawable.art_law_police_station, true),
            PictureOption("u242_s1_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u242_s1_p2_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u242_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s1_p2_q3_1", "谈论", "tánlùn", "membicarakan / berdiskusi"),
            MatchPairItem("u242_s1_p2_q3_2", "访谈", "fǎngtán", "wawancara / bincang"),
            MatchPairItem("u242_s1_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s1_p2_q3_4", "保障", "bǎozhàng", "menjamin / perlindungan")
        )
    ),
    Exercise(
        id = "u242_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membicarakan / berdiskusi",
        sentenceWithBlank = "谈论 (________)",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        correctAnswer = "tanlun",
        keyboardKeys = listOf("t", "a", "n", "l", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "谈论"
    ),
    Exercise(
        id = "u242_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wawancara / bincang",
        sentenceWithBlank = "访谈 (________)",
        targetHanzi = "访谈",
        targetPinyin = "fǎngtán",
        correctAnswer = "fangtan",
        keyboardKeys = listOf("f", "a", "n", "g", "t", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "访谈"
    ),
    Exercise(
        id = "u242_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 的 人物 访谈 节目 非常 感人",
        targetPinyin = "Zuówǎn de rénwù fǎngtán jiémù fēicháng gǎnrén",
        targetTranslation = "Acara bincang tokoh semalam sangat menyentuh.",
        options = listOf(
            "Acara bincang tokoh semalam sangat menyentuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Acara bincang tokoh semalam sangat menyentuh.",
        audioToSpeak = "昨晚的人物访谈节目非常感人。"
    ),
    Exercise(
        id = "u242_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 坐下来 一起 谈论 未来 的 规划",
        targetPinyin = "Tāmen zuòxiàlái yìqǐ tánlùn wèilái de guīhuà",
        targetTranslation = "Mereka duduk bersama membicarakan rencana masa depan.",
        options = listOf(
            "Mereka duduk bersama membicarakan rencana masa depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mereka duduk bersama membicarakan rencana masa depan.",
        audioToSpeak = "他们坐下来一起谈论未来的规划。"
    ),
    Exercise(
        id = "u242_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚 的 人物 访谈 节目 非常 感人",
        targetPinyin = "Zuówǎn de rénwù fǎngtán jiémù fēicháng gǎnrén",
        targetTranslation = "Acara bincang tokoh semalam sangat menyentuh.",
        sentenceWithBlank = "Arti dari 「谈论」 adalah ________.",
        options = listOf("bernegosiasi", "membicarakan", "wawancara", "menjamin"),
        correctAnswer = "membicarakan",
        audioToSpeak = "昨晚的人物访谈节目非常感人。"
    ),
    Exercise(
        id = "u242_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Acara bincang tokoh semalam sangat menyentuh.",
        targetHanzi = "昨晚 的 人物 访谈 节目 非常 感人",
        targetPinyin = "Zuówǎn de rénwù fǎngtán jiémù fēicháng gǎnrén",
        wordChips = listOf("人物:rénwù", "的:de", "节目:jiémù", "非常:fēicháng", "访谈:fǎngtán", "昨晚:Zuówǎn", "感人:gǎnrén"),
        correctAnswer = "昨晚,的,人物,访谈,节目,非常,感人",
        illustrationRes = 0,
        audioToSpeak = "昨晚的人物访谈节目非常感人。"
    ),
    Exercise(
        id = "u242_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mereka duduk bersama membicarakan rencana masa depan.",
        targetHanzi = "他们 坐下来 一起 谈论 未来 的 规划",
        targetPinyin = "Tāmen zuòxiàlái yìqǐ tánlùn wèilái de guīhuà",
        wordChips = listOf("坐下来:zuòxiàlái", "一起:yìqǐ", "他们:Tāmen", "谈论:tánlùn", "的:de", "未来:wèilái", "规划:guīhuà"),
        correctAnswer = "他们,坐下来,一起,谈论,未来,的,规划",
        audioToSpeak = "他们坐下来一起谈论未来的规划。"
    )
)
