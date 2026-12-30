package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 13 - Stage 3: Dingin & Hujan
 * Kosakata: 冷 (lěng), 雨 (yǔ)
 */

val bab13Stage3Part1Exercises = listOf(
    Exercise(
        id = "u13_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天早上很冷",
        targetPinyin = "Jīntiān zǎoshang hěn lěng",
        targetTranslation = "Pagi hari ini sangat dingin.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:zǎoshang", "冷:lěng", "今天:Jīntiān", "很:hěn"),
        correctAnswer = "今天,早上,很,冷",
        audioToSpeak = "今天早上很冷。"
    ),
    Exercise(
        id = "u13_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面的雨停了",
        targetPinyin = "Wàimiàn de yǔ tíng le",
        targetTranslation = "Hujan di luar sudah berhenti.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "外面:Wàimiàn", "停:tíng", "雨:yǔ", "了:le"),
        correctAnswer = "外面,的,雨,停,了",
        audioToSpeak = "外面的雨停了。"
    ),
    Exercise(
        id = "u13_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天早上很冷",
        targetPinyin = "Jīntiān zǎoshang hěn lěng",
        targetTranslation = "Pagi hari ini sangat dingin.",
        sentenceWithBlank = "____ 早上 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "冷:lěng", "早上:zǎoshang", "很:hěn"),
        correctAnswer = "今天,冷",
        audioToSpeak = "今天早上很冷。"
    ),
    Exercise(
        id = "u13_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面的雨停了",
        targetPinyin = "Wàimiàn de yǔ tíng le",
        targetTranslation = "Hujan di luar sudah berhenti.",
        sentenceWithBlank = "____ 的 雨 停 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了:le", "的:de", "停:tíng"),
        correctAnswer = "外面,了",
        audioToSpeak = "外面的雨停了。"
    ),
    Exercise(
        id = "u13_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冷",
        targetPinyin = "lěng",
        targetTranslation = "dingin",
        correctAnswer = "dingin",
        audioToSpeak = "冷",
        pictureOptions = listOf(
            PictureOption("u13_s3_p1_p1_1", "dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u13_s3_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s3_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u13_s3_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u13_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨",
        targetPinyin = "yǔ",
        targetTranslation = "hujan",
        correctAnswer = "hujan",
        audioToSpeak = "雨",
        pictureOptions = listOf(
            PictureOption("u13_s3_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u13_s3_p1_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u13_s3_p1_p2_1", "hujan", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s3_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u13_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s3_p1_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u13_s3_p1_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u13_s3_p1_q3_pc1_opt1", "cuaca", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s3_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u13_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s3_p1_q3_pc2_opt4", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s3_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u13_s3_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s3_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u13_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s3_p1_q3_1", "冷", "lěng", "dingin"),
            MatchPairItem("u13_s3_p1_q3_2", "雨", "yǔ", "hujan"),
            MatchPairItem("u13_s3_p1_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s3_p1_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dingin",
        sentenceWithBlank = "冷 (________)",
        targetHanzi = "冷",
        targetPinyin = "lěng",
        correctAnswer = "leng",
        keyboardKeys = listOf("l", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "冷"
    ),
    Exercise(
        id = "u13_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hujan",
        sentenceWithBlank = "雨 (________)",
        targetHanzi = "雨",
        targetPinyin = "yǔ",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雨"
    ),
    Exercise(
        id = "u13_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早上 很 冷",
        targetPinyin = "Jīntiān zǎoshang hěn lěng",
        targetTranslation = "Pagi hari ini sangat dingin.",
        options = listOf(
            "Pagi hari ini sangat dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari ini sangat dingin.",
        audioToSpeak = "今天早上很冷。"
    ),
    Exercise(
        id = "u13_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 的 雨 停 了",
        targetPinyin = "Wàimiàn de yǔ tíng le",
        targetTranslation = "Hujan di luar sudah berhenti.",
        options = listOf(
            "Hujan di luar sudah berhenti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan di luar sudah berhenti.",
        audioToSpeak = "外面的雨停了。"
    ),
    Exercise(
        id = "u13_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 早上 很 冷",
        targetPinyin = "Jīntiān zǎoshang hěn lěng",
        targetTranslation = "Pagi hari ini sangat dingin.",
        sentenceWithBlank = "Pagi hari ini sangat ________.",
        options = listOf("hari", "dingin", "bagaimana", "cuaca"),
        correctAnswer = "dingin",
        audioToSpeak = "今天早上很冷。"
    ),
    Exercise(
        id = "u13_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari ini sangat dingin.",
        targetHanzi = "今天 早上 很 冷",
        targetPinyin = "Jīntiān zǎoshang hěn lěng",
        wordChips = listOf("早上:zǎoshang", "冷:lěng", "今天:Jīntiān", "很:hěn"),
        correctAnswer = "今天,早上,很,冷",
        illustrationRes = 0,
        audioToSpeak = "今天早上很冷。"
    ),
    Exercise(
        id = "u13_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hujan di luar sudah berhenti.",
        targetHanzi = "外面 的 雨 停 了",
        targetPinyin = "Wàimiàn de yǔ tíng le",
        wordChips = listOf("的:de", "外面:Wàimiàn", "停:tíng", "雨:yǔ", "了:le"),
        correctAnswer = "外面,的,雨,停,了",
        audioToSpeak = "外面的雨停了。"
    )
)

val bab13Stage3Part2Exercises = listOf(
    Exercise(
        id = "u13_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冷",
        targetPinyin = "lěng",
        targetTranslation = "dingin",
        correctAnswer = "dingin",
        audioToSpeak = "冷",
        pictureOptions = listOf(
            PictureOption("u13_s3_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u13_s3_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u13_s3_p2_p1_1", "dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u13_s3_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u13_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨",
        targetPinyin = "yǔ",
        targetTranslation = "hujan",
        correctAnswer = "hujan",
        audioToSpeak = "雨",
        pictureOptions = listOf(
            PictureOption("u13_s3_p2_p2_1", "hujan", "", R.drawable.art_weather_rain, true),
            PictureOption("u13_s3_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u13_s3_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u13_s3_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u13_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天气",
        targetPinyin = "tiānqì",
        targetTranslation = "cuaca",
        correctAnswer = "cuaca",
        audioToSpeak = "天气",
        pictureOptions = listOf(
            PictureOption("u13_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u13_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u13_s3_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u13_s3_p2_q3_pc1_opt3", "cuaca", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u13_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天",
        targetPinyin = "tiān",
        targetTranslation = "hari / langit",
        correctAnswer = "hari / langit",
        audioToSpeak = "天",
        pictureOptions = listOf(
            PictureOption("u13_s3_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u13_s3_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u13_s3_p2_q3_pc2_opt4", "hari / langit", "", R.drawable.art_sun_morning, true),
            PictureOption("u13_s3_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u13_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u13_s3_p2_q3_1", "冷", "lěng", "dingin"),
            MatchPairItem("u13_s3_p2_q3_2", "雨", "yǔ", "hujan"),
            MatchPairItem("u13_s3_p2_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u13_s3_p2_q3_4", "天", "tiān", "hari / langit")
        )
    ),
    Exercise(
        id = "u13_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dingin",
        sentenceWithBlank = "冷 (________)",
        targetHanzi = "冷",
        targetPinyin = "lěng",
        correctAnswer = "leng",
        keyboardKeys = listOf("l", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "冷"
    ),
    Exercise(
        id = "u13_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hujan",
        sentenceWithBlank = "雨 (________)",
        targetHanzi = "雨",
        targetPinyin = "yǔ",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雨"
    ),
    Exercise(
        id = "u13_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 有点儿 冷出门 多穿 件 外套",
        targetPinyin = "Wǎnshang yǒudiǎnr lěngchūmén duōchuān jiàn wàitào",
        targetTranslation = "Malam ini agak dingin, pakai jaket saat keluar.",
        options = listOf(
            "Malam ini agak dingin, pakai jaket saat keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam ini agak dingin, pakai jaket saat keluar.",
        audioToSpeak = "晚上有点儿冷出门多穿件外套。"
    ),
    Exercise(
        id = "u13_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场雨 下得真 及时 空气 很 清新",
        targetPinyin = "Zhèchǎngyǔ xiàdezhēn jíshí kōngqì hěn qīngxīn",
        targetTranslation = "Hujan ini turun tepat waktu, udaranya sangat segar.",
        options = listOf(
            "Hujan ini turun tepat waktu, udaranya sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan ini turun tepat waktu, udaranya sangat segar.",
        audioToSpeak = "这场雨下得真及时空气很清新。"
    ),
    Exercise(
        id = "u13_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 有点儿 冷出门 多穿 件 外套",
        targetPinyin = "Wǎnshang yǒudiǎnr lěngchūmén duōchuān jiàn wàitào",
        targetTranslation = "Malam ini agak dingin, pakai jaket saat keluar.",
        sentenceWithBlank = "Malam ini agak ________, pakai jaket saat keluar.",
        options = listOf("bagaimana", "hari", "cuaca", "dingin"),
        correctAnswer = "dingin",
        audioToSpeak = "晚上有点儿冷出门多穿件外套。"
    ),
    Exercise(
        id = "u13_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam ini agak dingin, pakai jaket saat keluar.",
        targetHanzi = "晚上 有点儿 冷出门 多穿 件 外套",
        targetPinyin = "Wǎnshang yǒudiǎnr lěngchūmén duōchuān jiàn wàitào",
        wordChips = listOf("外套:wàitào", "冷出门:lěngchūmén", "件:jiàn", "有点儿:yǒudiǎnr", "多穿:duōchuān", "晚上:Wǎnshang"),
        correctAnswer = "晚上,有点儿,冷出门,多穿,件,外套",
        illustrationRes = 0,
        audioToSpeak = "晚上有点儿冷出门多穿件外套。"
    ),
    Exercise(
        id = "u13_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hujan ini turun tepat waktu, udaranya sangat segar.",
        targetHanzi = "这场雨 下得真 及时 空气 很 清新",
        targetPinyin = "Zhèchǎngyǔ xiàdezhēn jíshí kōngqì hěn qīngxīn",
        wordChips = listOf("清新:qīngxīn", "很:hěn", "空气:kōngqì", "这场雨:Zhèchǎngyǔ", "下得真:xiàdezhēn", "及时:jíshí"),
        correctAnswer = "这场雨,下得真,及时,空气,很,清新",
        audioToSpeak = "这场雨下得真及时空气很清新。"
    )
)
