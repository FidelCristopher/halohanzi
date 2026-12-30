package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 49 - Stage 7: Tampaknya & Rupanya
 * Kosakata: 好像 (hǎoxiàng), 看来 (kànlái)
 */

val bab49Stage7Part1Exercises = listOf(
    Exercise(
        id = "u49_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天阴了好像要下雨",
        targetPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        targetTranslation = "Langit mendung, tampaknya mau turun hujan.",
        dialogueSpeakerText = "看来今天很适合郊游",
        dialogueSpeakerPinyin = "Kànlái jīntiān hěn shìhé jiāoyóu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("天:Tiān", "下雨:xiàyǔ", "好像:hǎoxiàng", "阴了:yīnle", "要:yào"),
        correctAnswer = "天,阴了,好像,要,下雨",
        audioToSpeak = "天阴了好像要下雨。"
    ),
    Exercise(
        id = "u49_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看来今天很适合郊游",
        targetPinyin = "Kànlái jīntiān hěn shìhé jiāoyóu",
        targetTranslation = "Rupanya hari ini sangat cocok untuk piknik.",
        dialogueSpeakerText = "天阴了好像要下雨",
        dialogueSpeakerPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:jīntiān", "适合:shìhé", "很:hěn", "看来:Kànlái", "郊游:jiāoyóu"),
        correctAnswer = "看来,今天,很,适合,郊游",
        audioToSpeak = "看来今天很适合郊游。"
    ),
    Exercise(
        id = "u49_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天阴了好像要下雨",
        targetPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        targetTranslation = "Langit mendung, tampaknya mau turun hujan.",
        sentenceWithBlank = "____ 阴了 好像 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天:Tiān", "下雨:xiàyǔ", "好像:hǎoxiàng", "阴了:yīnle"),
        correctAnswer = "天,下雨",
        audioToSpeak = "天阴了好像要下雨。"
    ),
    Exercise(
        id = "u49_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看来今天很适合郊游",
        targetPinyin = "Kànlái jīntiān hěn shìhé jiāoyóu",
        targetTranslation = "Rupanya hari ini sangat cocok untuk piknik.",
        sentenceWithBlank = "____ 今天 很 适合 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看来:Kànlái", "郊游:jiāoyóu", "今天:jīntiān", "适合:shìhé"),
        correctAnswer = "看来,郊游",
        audioToSpeak = "看来今天很适合郊游。"
    ),
    Exercise(
        id = "u49_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        targetTranslation = "tampaknya / seolah",
        correctAnswer = "tampaknya / seolah",
        audioToSpeak = "好像",
        pictureOptions = listOf(
            PictureOption("u49_s7_p1_p1_1", "tampaknya / seolah", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u49_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s7_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u49_s7_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u49_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        targetTranslation = "rupanya / terlihatnya",
        correctAnswer = "rupanya / terlihatnya",
        audioToSpeak = "看来",
        pictureOptions = listOf(
            PictureOption("u49_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u49_s7_p1_p2_1", "rupanya / terlihatnya", "", R.drawable.art_trans_go, true),
            PictureOption("u49_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u49_s7_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u49_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s7_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u49_s7_p1_q3_pc1_opt3", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s7_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u49_s7_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u49_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s7_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u49_s7_p1_q3_pc2_opt1", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u49_s7_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u49_s7_p1_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u49_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s7_p1_q3_1", "好像", "hǎoxiàng", "tampaknya / seolah"),
            MatchPairItem("u49_s7_p1_q3_2", "看来", "kànlái", "rupanya / terlihatnya"),
            MatchPairItem("u49_s7_p1_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s7_p1_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampaknya / seolah",
        sentenceWithBlank = "好像 (________)",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        correctAnswer = "haoxiang",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "好像"
    ),
    Exercise(
        id = "u49_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rupanya / terlihatnya",
        sentenceWithBlank = "看来 (________)",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        correctAnswer = "kanlai",
        keyboardKeys = listOf("k", "a", "n", "l", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "看来"
    ),
    Exercise(
        id = "u49_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天 阴了 好像 要 下雨",
        targetPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        targetTranslation = "Langit mendung, tampaknya mau turun hujan.",
        options = listOf(
            "Langit mendung, tampaknya mau turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Langit mendung, tampaknya mau turun hujan.",
        audioToSpeak = "天阴了好像要下雨。"
    ),
    Exercise(
        id = "u49_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看来 今天 很 适合 郊游",
        targetPinyin = "Kànlái jīntiān hěn shìhé jiāoyóu",
        targetTranslation = "Rupanya hari ini sangat cocok untuk piknik.",
        options = listOf(
            "Rupanya hari ini sangat cocok untuk piknik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rupanya hari ini sangat cocok untuk piknik.",
        audioToSpeak = "看来今天很适合郊游。"
    ),
    Exercise(
        id = "u49_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天 阴了 好像 要 下雨",
        targetPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        targetTranslation = "Langit mendung, tampaknya mau turun hujan.",
        sentenceWithBlank = "Langit mendung, ________ mau turun hujan.",
        options = listOf("tampaknya", "bertiup kencang", "sejuk", "angin"),
        correctAnswer = "tampaknya",
        audioToSpeak = "天阴了好像要下雨。"
    ),
    Exercise(
        id = "u49_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit mendung, tampaknya mau turun hujan.",
        targetHanzi = "天 阴了 好像 要 下雨",
        targetPinyin = "Tiān yīnle hǎoxiàng yào xiàyǔ",
        wordChips = listOf("天:Tiān", "下雨:xiàyǔ", "好像:hǎoxiàng", "阴了:yīnle", "要:yào"),
        correctAnswer = "天,阴了,好像,要,下雨",
        illustrationRes = 0,
        audioToSpeak = "天阴了好像要下雨。"
    ),
    Exercise(
        id = "u49_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rupanya hari ini sangat cocok untuk piknik.",
        targetHanzi = "看来 今天 很 适合 郊游",
        targetPinyin = "Kànlái jīntiān hěn shìhé jiāoyóu",
        wordChips = listOf("今天:jīntiān", "适合:shìhé", "很:hěn", "看来:Kànlái", "郊游:jiāoyóu"),
        correctAnswer = "看来,今天,很,适合,郊游",
        audioToSpeak = "看来今天很适合郊游。"
    )
)

val bab49Stage7Part2Exercises = listOf(
    Exercise(
        id = "u49_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        targetTranslation = "tampaknya / seolah",
        correctAnswer = "tampaknya / seolah",
        audioToSpeak = "好像",
        pictureOptions = listOf(
            PictureOption("u49_s7_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u49_s7_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u49_s7_p2_p1_1", "tampaknya / seolah", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u49_s7_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u49_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        targetTranslation = "rupanya / terlihatnya",
        correctAnswer = "rupanya / terlihatnya",
        audioToSpeak = "看来",
        pictureOptions = listOf(
            PictureOption("u49_s7_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u49_s7_p2_p2_1", "rupanya / terlihatnya", "", R.drawable.art_trans_go, true),
            PictureOption("u49_s7_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u49_s7_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u49_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s7_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u49_s7_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u49_s7_p2_q3_pc1_opt4", "angin", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s7_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u49_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup kencang",
        correctAnswer = "bertiup kencang",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s7_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u49_s7_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u49_s7_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u49_s7_p2_q3_pc2_opt2", "bertiup kencang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u49_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s7_p2_q3_1", "好像", "hǎoxiàng", "tampaknya / seolah"),
            MatchPairItem("u49_s7_p2_q3_2", "看来", "kànlái", "rupanya / terlihatnya"),
            MatchPairItem("u49_s7_p2_q3_3", "风", "fēng", "angin"),
            MatchPairItem("u49_s7_p2_q3_4", "刮", "guā", "bertiup kencang")
        )
    ),
    Exercise(
        id = "u49_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampaknya / seolah",
        sentenceWithBlank = "好像 (________)",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        correctAnswer = "haoxiang",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "好像"
    ),
    Exercise(
        id = "u49_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rupanya / terlihatnya",
        sentenceWithBlank = "看来 (________)",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        correctAnswer = "kanlai",
        keyboardKeys = listOf("k", "a", "n", "l", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "看来"
    ),
    Exercise(
        id = "u49_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "窗外乌云 越聚越多 看来这场 大雨马上 就要下 下来了",
        targetPinyin = "Chuāngwàiwūyún yuèjùyuèduō kànláizhèchǎng dàyǔmǎshàng jiùyàoxià xiàláile",
        targetTranslation = "Awan gelap di luar makin berkumpul, rupanya hujan deras segera turun.",
        options = listOf(
            "Awan gelap di luar makin berkumpul, rupanya hujan deras segera turun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Awan gelap di luar makin berkumpul, rupanya hujan deras segera turun.",
        audioToSpeak = "窗外乌云越聚越多看来这场大雨马上就要下下来了。"
    ),
    Exercise(
        id = "u49_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "远处的 白云好像 一群 绵羊在 蓝天上 慢慢飘动",
        targetPinyin = "Yuǎnchùde báiyúnhǎoxiàng yìqún miányángzài lántiānshàng mànmànpiāodòng",
        targetTranslation = "Awan putih di kejauhan seolah kawanan domba melayang pelan di langit biru.",
        options = listOf(
            "Awan putih di kejauhan seolah kawanan domba melayang pelan di langit biru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Awan putih di kejauhan seolah kawanan domba melayang pelan di langit biru.",
        audioToSpeak = "远处的白云好像一群绵羊在蓝天上慢慢飘动。"
    ),
    Exercise(
        id = "u49_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "窗外乌云 越聚越多 看来这场 大雨马上 就要下 下来了",
        targetPinyin = "Chuāngwàiwūyún yuèjùyuèduō kànláizhèchǎng dàyǔmǎshàng jiùyàoxià xiàláile",
        targetTranslation = "Awan gelap di luar makin berkumpul, rupanya hujan deras segera turun.",
        sentenceWithBlank = "Arti dari 「好像」 adalah ________.",
        options = listOf("bertiup kencang", "angin", "sejuk", "tampaknya"),
        correctAnswer = "tampaknya",
        audioToSpeak = "窗外乌云越聚越多看来这场大雨马上就要下下来了。"
    ),
    Exercise(
        id = "u49_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awan gelap di luar makin berkumpul, rupanya hujan deras segera turun.",
        targetHanzi = "窗外乌云 越聚越多 看来这场 大雨马上 就要下 下来了",
        targetPinyin = "Chuāngwàiwūyún yuèjùyuèduō kànláizhèchǎng dàyǔmǎshàng jiùyàoxià xiàláile",
        wordChips = listOf("就要下:jiùyàoxià", "下来了:xiàláile", "越聚越多:yuèjùyuèduō", "看来这场:kànláizhèchǎng", "窗外乌云:Chuāngwàiwūyún", "大雨马上:dàyǔmǎshàng"),
        correctAnswer = "窗外乌云,越聚越多,看来这场,大雨马上,就要下,下来了",
        illustrationRes = 0,
        audioToSpeak = "窗外乌云越聚越多看来这场大雨马上就要下下来了。"
    ),
    Exercise(
        id = "u49_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Awan putih di kejauhan seolah kawanan domba melayang pelan di langit biru.",
        targetHanzi = "远处的 白云好像 一群 绵羊在 蓝天上 慢慢飘动",
        targetPinyin = "Yuǎnchùde báiyúnhǎoxiàng yìqún miányángzài lántiānshàng mànmànpiāodòng",
        wordChips = listOf("绵羊在:miányángzài", "蓝天上:lántiānshàng", "慢慢飘动:mànmànpiāodòng", "一群:yìqún", "白云好像:báiyúnhǎoxiàng", "远处的:Yuǎnchùde"),
        correctAnswer = "远处的,白云好像,一群,绵羊在,蓝天上,慢慢飘动",
        audioToSpeak = "远处的白云好像一群绵羊在蓝天上慢慢飘动。"
    )
)
