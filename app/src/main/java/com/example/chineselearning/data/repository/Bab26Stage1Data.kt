package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 1: Kepala & Sakit / Nyeri
 * Kosakata: 头 (tóu), 疼 (téng)
 */

val bab26Stage1Part1Exercises = listOf(
    Exercise(
        id = "u26_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我今天有点儿头疼",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóu téng",
        targetTranslation = "Hari ini kepala saya agak pusing.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("头:tóu", "疼:téng", "有点儿:yǒudiǎnr", "我:Wǒ", "今天:jīntiān"),
        correctAnswer = "我,今天,有点儿,头,疼",
        audioToSpeak = "我今天有点儿头疼。"
    ),
    Exercise(
        id = "u26_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你哪里觉得疼",
        targetPinyin = "Nǐ nǎlǐ juéde téng",
        targetTranslation = "Bagian mana yang terasa nyeri?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("觉得:juéde", "你:Nǐ", "哪里:nǎlǐ", "疼:téng"),
        correctAnswer = "你,哪里,觉得,疼",
        audioToSpeak = "你哪里觉得疼。"
    ),
    Exercise(
        id = "u26_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我今天有点儿头疼",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóu téng",
        targetTranslation = "Hari ini kepala saya agak pusing.",
        sentenceWithBlank = "____ 今天 有点儿 头 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "疼:téng", "头:tóu", "有点儿:yǒudiǎnr"),
        correctAnswer = "我,疼",
        audioToSpeak = "我今天有点儿头疼。"
    ),
    Exercise(
        id = "u26_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你哪里觉得疼",
        targetPinyin = "Nǐ nǎlǐ juéde téng",
        targetTranslation = "Bagian mana yang terasa nyeri?",
        sentenceWithBlank = "____ 哪里 觉得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "疼:téng", "觉得:juéde", "哪里:nǎlǐ"),
        correctAnswer = "你,疼",
        audioToSpeak = "你哪里觉得疼。"
    ),
    Exercise(
        id = "u26_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s1_p1_p1_1", "kepala", "", R.drawable.art_tour_travel, true),
            PictureOption("u26_s1_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u26_s1_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u26_s1_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u26_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s1_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u26_s1_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u26_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u26_s1_p1_p2_1", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u26_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        targetTranslation = "nyaman / enak badan",
        correctAnswer = "nyaman / enak badan",
        audioToSpeak = "舒服",
        pictureOptions = listOf(
            PictureOption("u26_s1_p1_q3_pc1_opt2", "nyaman / enak badan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u26_s1_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u26_s1_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u26_s1_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u26_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药",
        targetPinyin = "yào",
        targetTranslation = "obat",
        correctAnswer = "obat",
        audioToSpeak = "药",
        pictureOptions = listOf(
            PictureOption("u26_s1_p1_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u26_s1_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u26_s1_p1_q3_pc2_opt2", "obat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s1_p1_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u26_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s1_p1_q3_1", "头", "tóu", "kepala"),
            MatchPairItem("u26_s1_p1_q3_2", "疼", "téng", "sakit / nyeri"),
            MatchPairItem("u26_s1_p1_q3_3", "舒服", "shūfu", "nyaman / enak badan"),
            MatchPairItem("u26_s1_p1_q3_4", "药", "yào", "obat")
        )
    ),
    Exercise(
        id = "u26_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala",
        sentenceWithBlank = "头 (________)",
        targetHanzi = "头",
        targetPinyin = "tóu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "头"
    ),
    Exercise(
        id = "u26_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit / nyeri",
        sentenceWithBlank = "疼 (________)",
        targetHanzi = "疼",
        targetPinyin = "téng",
        correctAnswer = "teng",
        keyboardKeys = listOf("t", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "疼"
    ),
    Exercise(
        id = "u26_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今天 有点儿 头 疼",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóu téng",
        targetTranslation = "Hari ini kepala saya agak pusing.",
        options = listOf(
            "Hari ini kepala saya agak pusing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini kepala saya agak pusing.",
        audioToSpeak = "我今天有点儿头疼。"
    ),
    Exercise(
        id = "u26_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 哪里 觉得 疼",
        targetPinyin = "Nǐ nǎlǐ juéde téng",
        targetTranslation = "Bagian mana yang terasa nyeri?",
        options = listOf(
            "Bagian mana yang terasa nyeri?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bagian mana yang terasa nyeri?",
        audioToSpeak = "你哪里觉得疼。"
    ),
    Exercise(
        id = "u26_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 今天 有点儿 头 疼",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóu téng",
        targetTranslation = "Hari ini kepala saya agak pusing.",
        sentenceWithBlank = "Hari ini ________ saya agak pusing.",
        options = listOf("nyaman", "kepala", "obat", "sakit"),
        correctAnswer = "kepala",
        audioToSpeak = "我今天有点儿头疼。"
    ),
    Exercise(
        id = "u26_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini kepala saya agak pusing.",
        targetHanzi = "我 今天 有点儿 头 疼",
        targetPinyin = "Wǒ jīntiān yǒudiǎnr tóu téng",
        wordChips = listOf("头:tóu", "疼:téng", "有点儿:yǒudiǎnr", "我:Wǒ", "今天:jīntiān"),
        correctAnswer = "我,今天,有点儿,头,疼",
        illustrationRes = 0,
        audioToSpeak = "我今天有点儿头疼。"
    ),
    Exercise(
        id = "u26_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bagian mana yang terasa nyeri?",
        targetHanzi = "你 哪里 觉得 疼",
        targetPinyin = "Nǐ nǎlǐ juéde téng",
        wordChips = listOf("觉得:juéde", "你:Nǐ", "哪里:nǎlǐ", "疼:téng"),
        correctAnswer = "你,哪里,觉得,疼",
        audioToSpeak = "你哪里觉得疼。"
    )
)

val bab26Stage1Part2Exercises = listOf(
    Exercise(
        id = "u26_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s1_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u26_s1_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u26_s1_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u26_s1_p2_p1_1", "kepala", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u26_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u26_s1_p2_p2_1", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u26_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u26_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒服",
        targetPinyin = "shūfu",
        targetTranslation = "nyaman / enak badan",
        correctAnswer = "nyaman / enak badan",
        audioToSpeak = "舒服",
        pictureOptions = listOf(
            PictureOption("u26_s1_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u26_s1_p2_q3_pc1_opt1", "nyaman / enak badan", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u26_s1_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u26_s1_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u26_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药",
        targetPinyin = "yào",
        targetTranslation = "obat",
        correctAnswer = "obat",
        audioToSpeak = "药",
        pictureOptions = listOf(
            PictureOption("u26_s1_p2_q3_pc2_opt3", "obat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u26_s1_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u26_s1_p2_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u26_s1_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u26_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s1_p2_q3_1", "头", "tóu", "kepala"),
            MatchPairItem("u26_s1_p2_q3_2", "疼", "téng", "sakit / nyeri"),
            MatchPairItem("u26_s1_p2_q3_3", "舒服", "shūfu", "nyaman / enak badan"),
            MatchPairItem("u26_s1_p2_q3_4", "药", "yào", "obat")
        )
    ),
    Exercise(
        id = "u26_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala",
        sentenceWithBlank = "头 (________)",
        targetHanzi = "头",
        targetPinyin = "tóu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "头"
    ),
    Exercise(
        id = "u26_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sakit / nyeri",
        sentenceWithBlank = "疼 (________)",
        targetHanzi = "疼",
        targetPinyin = "téng",
        correctAnswer = "teng",
        keyboardKeys = listOf("t", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "疼"
    ),
    Exercise(
        id = "u26_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚没 睡好 早上 起来头 有点儿 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo zǎoshang qǐláitóu yǒudiǎnr yūn",
        targetTranslation = "Semalam kurang tidur, bangun pagi kepala agak pusing.",
        options = listOf(
            "Semalam kurang tidur, bangun pagi kepala agak pusing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semalam kurang tidur, bangun pagi kepala agak pusing.",
        audioToSpeak = "昨晚没睡好早上起来头有点儿晕。"
    ),
    Exercise(
        id = "u26_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 嗓子 疼就 多喝 温水 少吃辣",
        targetPinyin = "Rúguǒ sǎngzi téngjiù duōhē wēnshuǐ shǎochīlà",
        targetTranslation = "Kalau tenggorokan sakit, perbanyak air hangat dan kurangi pedas.",
        options = listOf(
            "Kalau tenggorokan sakit, perbanyak air hangat dan kurangi pedas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau tenggorokan sakit, perbanyak air hangat dan kurangi pedas.",
        audioToSpeak = "如果嗓子疼就多喝温水少吃辣。"
    ),
    Exercise(
        id = "u26_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚没 睡好 早上 起来头 有点儿 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo zǎoshang qǐláitóu yǒudiǎnr yūn",
        targetTranslation = "Semalam kurang tidur, bangun pagi kepala agak pusing.",
        sentenceWithBlank = "Semalam kurang tidur, bangun pagi ________ agak pusing.",
        options = listOf("sakit", "obat", "nyaman", "kepala"),
        correctAnswer = "kepala",
        audioToSpeak = "昨晚没睡好早上起来头有点儿晕。"
    ),
    Exercise(
        id = "u26_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semalam kurang tidur, bangun pagi kepala agak pusing.",
        targetHanzi = "昨晚没 睡好 早上 起来头 有点儿 晕",
        targetPinyin = "Zuówǎnméi shuìhǎo zǎoshang qǐláitóu yǒudiǎnr yūn",
        wordChips = listOf("睡好:shuìhǎo", "有点儿:yǒudiǎnr", "早上:zǎoshang", "晕:yūn", "昨晚没:Zuówǎnméi", "起来头:qǐláitóu"),
        correctAnswer = "昨晚没,睡好,早上,起来头,有点儿,晕",
        illustrationRes = 0,
        audioToSpeak = "昨晚没睡好早上起来头有点儿晕。"
    ),
    Exercise(
        id = "u26_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau tenggorokan sakit, perbanyak air hangat dan kurangi pedas.",
        targetHanzi = "如果 嗓子 疼就 多喝 温水 少吃辣",
        targetPinyin = "Rúguǒ sǎngzi téngjiù duōhē wēnshuǐ shǎochīlà",
        wordChips = listOf("嗓子:sǎngzi", "多喝:duōhē", "少吃辣:shǎochīlà", "疼就:téngjiù", "如果:Rúguǒ", "温水:wēnshuǐ"),
        correctAnswer = "如果,嗓子,疼就,多喝,温水,少吃辣",
        audioToSpeak = "如果嗓子疼就多喝温水少吃辣。"
    )
)
