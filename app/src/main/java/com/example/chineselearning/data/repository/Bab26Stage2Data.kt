package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 2: Nyaman & Obat
 * Kosakata: 舒服 (shūfu), 药 (yào)
 */

val bab26Stage2Part1Exercises = listOf(
    Exercise(
        id = "u26_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝杯热茶很舒服",
        targetPinyin = "Hē bēi rèchá hěn shūfu",
        targetTranslation = "Minum secangkir teh hangat sangat nyaman.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("舒服:shūfu", "喝:Hē", "杯:bēi", "热茶:rèchá", "很:hěn"),
        correctAnswer = "喝,杯,热茶,很,舒服",
        audioToSpeak = "喝杯热茶很舒服。"
    ),
    Exercise(
        id = "u26_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "记得按时吃药",
        targetPinyin = "Jìde ànshí chī yào",
        targetTranslation = "Ingat minum obat tepat waktu.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "按时:ànshí", "记得:Jìde", "药:yào"),
        correctAnswer = "记得,按时,吃,药",
        audioToSpeak = "记得按时吃药。"
    ),
    Exercise(
        id = "u26_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝杯热茶很舒服",
        targetPinyin = "Hē bēi rèchá hěn shūfu",
        targetTranslation = "Minum secangkir teh hangat sangat nyaman.",
        sentenceWithBlank = "____ 杯 热茶 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝:Hē", "舒服:shūfu", "杯:bēi", "热茶:rèchá"),
        correctAnswer = "喝,舒服",
        audioToSpeak = "喝杯热茶很舒服。"
    ),
    Exercise(
        id = "u26_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "记得按时吃药",
        targetPinyin = "Jìde ànshí chī yào",
        targetTranslation = "Ingat minum obat tepat waktu.",
        sentenceWithBlank = "____ 按时 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("记得:Jìde", "药:yào", "吃:chī", "按时:ànshí"),
        correctAnswer = "记得,药",
        audioToSpeak = "记得按时吃药。"
    ),
    Exercise(
        id = "u26_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        targetTranslation = "nyaman / enak badan",
        correctAnswer = "nyaman / enak badan",
        audioToSpeak = "舒服",
        pictureOptions = listOf(
            PictureOption("u26_s2_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u26_s2_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u26_s2_p1_p1_1", "nyaman / enak badan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u26_s2_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u26_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药",
        targetPinyin = "yào",
        targetTranslation = "obat",
        correctAnswer = "obat",
        audioToSpeak = "药",
        pictureOptions = listOf(
            PictureOption("u26_s2_p1_p2_1", "obat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s2_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u26_s2_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u26_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u26_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s2_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u26_s2_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u26_s2_p1_q3_pc1_opt1", "kepala", "", R.drawable.art_body_mouth, true),
            PictureOption("u26_s2_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u26_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s2_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u26_s2_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u26_s2_p1_q3_pc2_opt2", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s2_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u26_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s2_p1_q3_1", "舒服", "shūfu", "nyaman / enak badan"),
            MatchPairItem("u26_s2_p1_q3_2", "药", "yào", "obat"),
            MatchPairItem("u26_s2_p1_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s2_p1_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyaman / enak badan",
        sentenceWithBlank = "舒服 (________)",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        correctAnswer = "shufu",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "舒服"
    ),
    Exercise(
        id = "u26_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat",
        sentenceWithBlank = "药 (________)",
        targetHanzi = "药",
        targetPinyin = "yào",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "药"
    ),
    Exercise(
        id = "u26_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝 杯 热茶 很 舒服",
        targetPinyin = "Hē bēi rèchá hěn shūfu",
        targetTranslation = "Minum secangkir teh hangat sangat nyaman.",
        options = listOf(
            "Minum secangkir teh hangat sangat nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum secangkir teh hangat sangat nyaman.",
        audioToSpeak = "喝杯热茶很舒服。"
    ),
    Exercise(
        id = "u26_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "记得 按时 吃 药",
        targetPinyin = "Jìde ànshí chī yào",
        targetTranslation = "Ingat minum obat tepat waktu.",
        options = listOf(
            "Ingat minum obat tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ingat minum obat tepat waktu.",
        audioToSpeak = "记得按时吃药。"
    ),
    Exercise(
        id = "u26_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喝 杯 热茶 很 舒服",
        targetPinyin = "Hē bēi rèchá hěn shūfu",
        targetTranslation = "Minum secangkir teh hangat sangat nyaman.",
        sentenceWithBlank = "Minum secangkir teh hangat sangat ________.",
        options = listOf("obat", "sakit", "kepala", "nyaman"),
        correctAnswer = "nyaman",
        audioToSpeak = "喝杯热茶很舒服。"
    ),
    Exercise(
        id = "u26_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum secangkir teh hangat sangat nyaman.",
        targetHanzi = "喝 杯 热茶 很 舒服",
        targetPinyin = "Hē bēi rèchá hěn shūfu",
        wordChips = listOf("舒服:shūfu", "喝:Hē", "杯:bēi", "热茶:rèchá", "很:hěn"),
        correctAnswer = "喝,杯,热茶,很,舒服",
        illustrationRes = 0,
        audioToSpeak = "喝杯热茶很舒服。"
    ),
    Exercise(
        id = "u26_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ingat minum obat tepat waktu.",
        targetHanzi = "记得 按时 吃 药",
        targetPinyin = "Jìde ànshí chī yào",
        wordChips = listOf("吃:chī", "按时:ànshí", "记得:Jìde", "药:yào"),
        correctAnswer = "记得,按时,吃,药",
        audioToSpeak = "记得按时吃药。"
    )
)

val bab26Stage2Part2Exercises = listOf(
    Exercise(
        id = "u26_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        targetTranslation = "nyaman / enak badan",
        correctAnswer = "nyaman / enak badan",
        audioToSpeak = "舒服",
        pictureOptions = listOf(
            PictureOption("u26_s2_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u26_s2_p2_p1_1", "nyaman / enak badan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u26_s2_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u26_s2_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u26_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药",
        targetPinyin = "yào",
        targetTranslation = "obat",
        correctAnswer = "obat",
        audioToSpeak = "药",
        pictureOptions = listOf(
            PictureOption("u26_s2_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u26_s2_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u26_s2_p2_p2_1", "obat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s2_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u26_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s2_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u26_s2_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u26_s2_p2_q3_pc1_opt4", "kepala", "", R.drawable.art_body_mouth, true),
            PictureOption("u26_s2_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u26_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s2_p2_q3_pc2_opt2", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s2_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u26_s2_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u26_s2_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u26_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s2_p2_q3_1", "舒服", "shūfu", "nyaman / enak badan"),
            MatchPairItem("u26_s2_p2_q3_2", "药", "yào", "obat"),
            MatchPairItem("u26_s2_p2_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s2_p2_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyaman / enak badan",
        sentenceWithBlank = "舒服 (________)",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        correctAnswer = "shufu",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "舒服"
    ),
    Exercise(
        id = "u26_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat",
        sentenceWithBlank = "药 (________)",
        targetHanzi = "药",
        targetPinyin = "yào",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "药"
    ),
    Exercise(
        id = "u26_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃了药睡 一觉 现在 感觉 舒服 多了",
        targetPinyin = "Chīleyàoshuì yíjiào xiànzài gǎnjué shūfu duōle",
        targetTranslation = "Setelah minum obat dan tidur, sekarang terasa jauh lebih nyaman.",
        options = listOf(
            "Setelah minum obat dan tidur, sekarang terasa jauh lebih nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah minum obat dan tidur, sekarang terasa jauh lebih nyaman.",
        audioToSpeak = "吃了药睡一觉现在感觉舒服多了。"
    ),
    Exercise(
        id = "u26_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 感冒药 饭后 用 温水 服用",
        targetPinyin = "Zhèzhǒng gǎnmàoyào fànhòu yòng wēnshuǐ fúyòng",
        targetTranslation = "Obat flu ini diminum dengan air hangat setelah makan.",
        options = listOf(
            "Obat flu ini diminum dengan air hangat setelah makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Obat flu ini diminum dengan air hangat setelah makan.",
        audioToSpeak = "这种感冒药饭后用温水服用。"
    ),
    Exercise(
        id = "u26_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "吃了药睡 一觉 现在 感觉 舒服 多了",
        targetPinyin = "Chīleyàoshuì yíjiào xiànzài gǎnjué shūfu duōle",
        targetTranslation = "Setelah minum obat dan tidur, sekarang terasa jauh lebih nyaman.",
        sentenceWithBlank = "Setelah minum obat dan tidur, sekarang terasa jauh lebih ________.",
        options = listOf("sakit", "nyaman", "obat", "kepala"),
        correctAnswer = "nyaman",
        audioToSpeak = "吃了药睡一觉现在感觉舒服多了。"
    ),
    Exercise(
        id = "u26_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah minum obat dan tidur, sekarang terasa jauh lebih nyaman.",
        targetHanzi = "吃了药睡 一觉 现在 感觉 舒服 多了",
        targetPinyin = "Chīleyàoshuì yíjiào xiànzài gǎnjué shūfu duōle",
        wordChips = listOf("舒服:shūfu", "多了:duōle", "一觉:yíjiào", "吃了药睡:Chīleyàoshuì", "现在:xiànzài", "感觉:gǎnjué"),
        correctAnswer = "吃了药睡,一觉,现在,感觉,舒服,多了",
        illustrationRes = 0,
        audioToSpeak = "吃了药睡一觉现在感觉舒服多了。"
    ),
    Exercise(
        id = "u26_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Obat flu ini diminum dengan air hangat setelah makan.",
        targetHanzi = "这种 感冒药 饭后 用 温水 服用",
        targetPinyin = "Zhèzhǒng gǎnmàoyào fànhòu yòng wēnshuǐ fúyòng",
        wordChips = listOf("这种:Zhèzhǒng", "饭后:fànhòu", "用:yòng", "服用:fúyòng", "感冒药:gǎnmàoyào", "温水:wēnshuǐ"),
        correctAnswer = "这种,感冒药,饭后,用,温水,服用",
        audioToSpeak = "这种感冒药饭后用温水服用。"
    )
)
