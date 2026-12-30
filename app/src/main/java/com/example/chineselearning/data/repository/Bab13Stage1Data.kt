package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 1: Cuaca & Hari
 * Kosakata: 天气 (tiānqì), 天 (tiān)
 */

val bab13Stage1Part1Exercises = listOf(
    Exercise(
        id = "u13_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气很舒服",
        targetPinyin = "Jīntiān tiānqì hěn shūfu",
        targetTranslation = "Cuaca hari ini sangat nyaman.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "很:hěn", "舒服:shūfu"),
        correctAnswer = "今天,天气,很,舒服",
        audioToSpeak = "今天天气很舒服。"
    ),
    Exercise(
        id = "u13_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天很蓝",
        targetPinyin = "Jīntiān tiān hěn lán",
        targetTranslation = "Langit hari ini sangat biru.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "今天:Jīntiān", "蓝:lán", "天:tiān"),
        correctAnswer = "今天,天,很,蓝",
        audioToSpeak = "今天天很蓝。"
    ),
    Exercise(
        id = "u13_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气很舒服",
        targetPinyin = "Jīntiān tiānqì hěn shūfu",
        targetTranslation = "Cuaca hari ini sangat nyaman.",
        sentenceWithBlank = "____ 天气 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "舒服:shūfu", "天气:tiānqì", "很:hěn"),
        correctAnswer = "今天,舒服",
        audioToSpeak = "今天天气很舒服。"
    ),
    Exercise(
        id = "u13_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天很蓝",
        targetPinyin = "Jīntiān tiān hěn lán",
        targetTranslation = "Langit hari ini sangat biru.",
        sentenceWithBlank = "____ 天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "蓝:lán", "很:hěn", "天:tiān"),
        correctAnswer = "今天,蓝",
        audioToSpeak = "今天天很蓝。"
    ),
    Exercise(
        id = "u13_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s1_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u13_s1_p1_p1_1", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s1_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u13_s1_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u13_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s1_p1_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u13_s1_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u13_s1_p1_p2_1", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s1_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u13_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么样",
        pictureOptions = listOf(
            PictureOption("u13_s1_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u13_s1_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u13_s1_p1_q3_pc1_opt3", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u13_s1_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u13_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热",
        targetPinyin = "rè",
        targetTranslation = "panas",
        correctAnswer = "panas",
        audioToSpeak = "热",
        pictureOptions = listOf(
            PictureOption("u13_s1_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u13_s1_p1_q3_pc2_opt4", "panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u13_s1_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u13_s1_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u13_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s1_p1_q3_1", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s1_p1_q3_2", "天", "tiān", "hari / langit"),
            MatchPairItem("u13_s1_p1_q3_3", "怎么样", "zěnmeyàng", "bagaimana"),
            MatchPairItem("u13_s1_p1_q3_4", "热", "rè", "panas")
        )
    ),
    Exercise(
        id = "u13_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuaca",
        sentenceWithBlank = "天气 (________)",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        correctAnswer = "tianqi",
        keyboardKeys = listOf("t", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "天气"
    ),
    Exercise(
        id = "u13_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari / langit",
        sentenceWithBlank = "天 (________)",
        targetHanzi = "天",
        targetPinyin = "tiān",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "天"
    ),
    Exercise(
        id = "u13_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 很 舒服",
        targetPinyin = "Jīntiān tiānqì hěn shūfu",
        targetTranslation = "Cuaca hari ini sangat nyaman.",
        options = listOf(
            "Cuaca hari ini sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini sangat nyaman.",
        audioToSpeak = "今天天气很舒服。"
    ),
    Exercise(
        id = "u13_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天 很 蓝",
        targetPinyin = "Jīntiān tiān hěn lán",
        targetTranslation = "Langit hari ini sangat biru.",
        options = listOf(
            "Langit hari ini sangat biru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Langit hari ini sangat biru.",
        audioToSpeak = "今天天很蓝。"
    ),
    Exercise(
        id = "u13_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 很 舒服",
        targetPinyin = "Jīntiān tiānqì hěn shūfu",
        targetTranslation = "Cuaca hari ini sangat nyaman.",
        sentenceWithBlank = "________ hari ini sangat nyaman.",
        options = listOf("bagaimana", "hari", "cuaca", "panas"),
        correctAnswer = "cuaca",
        audioToSpeak = "今天天气很舒服。"
    ),
    Exercise(
        id = "u13_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini sangat nyaman.",
        targetHanzi = "今天 天气 很 舒服",
        targetPinyin = "Jīntiān tiānqì hěn shūfu",
        wordChips = listOf("天气:tiānqì", "今天:Jīntiān", "很:hěn", "舒服:shūfu"),
        correctAnswer = "今天,天气,很,舒服",
        illustrationRes = 0,
        audioToSpeak = "今天天气很舒服。"
    ),
    Exercise(
        id = "u13_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Langit hari ini sangat biru.",
        targetHanzi = "今天 天 很 蓝",
        targetPinyin = "Jīntiān tiān hěn lán",
        wordChips = listOf("很:hěn", "今天:Jīntiān", "蓝:lán", "天:tiān"),
        correctAnswer = "今天,天,很,蓝",
        audioToSpeak = "今天天很蓝。"
    )
)

val bab13Stage1Part2Exercises = listOf(
    Exercise(
        id = "u13_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s1_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u13_s1_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u13_s1_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u13_s1_p2_p1_1", "cuaca", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u13_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s1_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s1_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u13_s1_p2_p2_1", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u13_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怎么样",
        targetPinyin = "zěnmeyàng",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "怎么样",
        pictureOptions = listOf(
            PictureOption("u13_s1_p2_q3_pc1_opt2", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u13_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u13_s1_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u13_s1_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u13_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热",
        targetPinyin = "rè",
        targetTranslation = "panas",
        correctAnswer = "panas",
        audioToSpeak = "热",
        pictureOptions = listOf(
            PictureOption("u13_s1_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u13_s1_p2_q3_pc2_opt1", "panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u13_s1_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u13_s1_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u13_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s1_p2_q3_1", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s1_p2_q3_2", "天", "tiān", "hari / langit"),
            MatchPairItem("u13_s1_p2_q3_3", "怎么样", "zěnmeyàng", "bagaimana"),
            MatchPairItem("u13_s1_p2_q3_4", "热", "rè", "panas")
        )
    ),
    Exercise(
        id = "u13_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cuaca",
        sentenceWithBlank = "天气 (________)",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        correctAnswer = "tianqi",
        keyboardKeys = listOf("t", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "天气"
    ),
    Exercise(
        id = "u13_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari / langit",
        sentenceWithBlank = "天 (________)",
        targetHanzi = "天",
        targetPinyin = "tiān",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "天"
    ),
    Exercise(
        id = "u13_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 的 天气 不冷 也不 热",
        targetPinyin = "Qiūtiān de tiānqì bùlěng yěbú rè",
        targetTranslation = "Cuaca musim gugur tidak dingin dan tidak panas.",
        options = listOf(
            "Cuaca musim gugur tidak dingin dan tidak panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca musim gugur tidak dingin dan tidak panas.",
        audioToSpeak = "秋天的天气不冷也不热。"
    ),
    Exercise(
        id = "u13_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这几天 一直 是 晴天 适合 出游",
        targetPinyin = "Zhèjǐtiān yìzhí shì qíngtiān shìhé chūyóu",
        targetTranslation = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.",
        options = listOf(
            "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.",
        audioToSpeak = "这几天一直是晴天适合出游。"
    ),
    Exercise(
        id = "u13_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 的 天气 不冷 也不 热",
        targetPinyin = "Qiūtiān de tiānqì bùlěng yěbú rè",
        targetTranslation = "Cuaca musim gugur tidak dingin dan tidak panas.",
        sentenceWithBlank = "________ musim gugur tidak dingin dan tidak panas.",
        options = listOf("bagaimana", "panas", "cuaca", "hari"),
        correctAnswer = "cuaca",
        audioToSpeak = "秋天的天气不冷也不热。"
    ),
    Exercise(
        id = "u13_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca musim gugur tidak dingin dan tidak panas.",
        targetHanzi = "秋天 的 天气 不冷 也不 热",
        targetPinyin = "Qiūtiān de tiānqì bùlěng yěbú rè",
        wordChips = listOf("也不:yěbú", "秋天:Qiūtiān", "的:de", "天气:tiānqì", "热:rè", "不冷:bùlěng"),
        correctAnswer = "秋天,的,天气,不冷,也不,热",
        illustrationRes = 0,
        audioToSpeak = "秋天的天气不冷也不热。"
    ),
    Exercise(
        id = "u13_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beberapa hari ini selalu cerah, cocok untuk jalan-jalan.",
        targetHanzi = "这几天 一直 是 晴天 适合 出游",
        targetPinyin = "Zhèjǐtiān yìzhí shì qíngtiān shìhé chūyóu",
        wordChips = listOf("出游:chūyóu", "这几天:Zhèjǐtiān", "一直:yìzhí", "适合:shìhé", "是:shì", "晴天:qíngtiān"),
        correctAnswer = "这几天,一直,是,晴天,适合,出游",
        audioToSpeak = "这几天一直是晴天适合出游。"
    )
)
