package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 3: Telinga, Mulut & Gigi
 * Kosakata: 耳朵 (ěrduo), 嘴 (zuǐ), 牙 (yá)
 */

val bab32Stage3Part1Exercises = listOf(
    Exercise(
        id = "u32_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小兔的耳朵长长的",
        targetPinyin = "Xiǎotù de ěrduo chángchángde",
        targetTranslation = "Telinga kelinci kecil panjang-panjang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "小兔:Xiǎotù", "长长的:chángchángde", "耳朵:ěrduo"),
        correctAnswer = "小兔,的,耳朵,长长的",
        audioToSpeak = "小兔的耳朵长长的。"
    ),
    Exercise(
        id = "u32_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早晚记得按时刷牙",
        targetPinyin = "Zǎowǎn jìde ànshí shuā yá",
        targetTranslation = "Pagi dan malam ingat gosok gigi teratur.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("按时:ànshí", "刷:shuā", "记得:jìde", "牙:yá", "早晚:Zǎowǎn"),
        correctAnswer = "早晚,记得,按时,刷,牙",
        audioToSpeak = "早晚记得按时刷牙。"
    ),
    Exercise(
        id = "u32_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小兔的耳朵长长的",
        targetPinyin = "Xiǎotù de ěrduo chángchángde",
        targetTranslation = "Telinga kelinci kecil panjang-panjang.",
        sentenceWithBlank = "____ 的 耳朵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小兔:Xiǎotù", "长长的:chángchángde", "的:de", "耳朵:ěrduo"),
        correctAnswer = "小兔,长长的",
        audioToSpeak = "小兔的耳朵长长的。"
    ),
    Exercise(
        id = "u32_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早晚记得按时刷牙",
        targetPinyin = "Zǎowǎn jìde ànshí shuā yá",
        targetTranslation = "Pagi dan malam ingat gosok gigi teratur.",
        sentenceWithBlank = "____ 记得 按时 刷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早晚:Zǎowǎn", "牙:yá", "按时:ànshí", "刷:shuā"),
        correctAnswer = "早晚,牙",
        audioToSpeak = "早晚记得按时刷牙。"
    ),
    Exercise(
        id = "u32_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        targetTranslation = "telinga",
        correctAnswer = "telinga",
        audioToSpeak = "耳朵",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u32_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u32_s3_p1_p1_1", "telinga", "", R.drawable.art_body_ear, true),
            PictureOption("u32_s3_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u32_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        targetTranslation = "mulut",
        correctAnswer = "mulut",
        audioToSpeak = "嘴",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u32_s3_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u32_s3_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s3_p1_p2_1", "mulut", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u32_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s3_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u32_s3_p1_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s3_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u32_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s3_p1_q3_pc2_opt2", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s3_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u32_s3_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u32_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p1_q3_1", "耳朵", "ěrduo", "telinga"),
            MatchPairItem("u32_s3_p1_q3_2", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s3_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s3_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telinga",
        sentenceWithBlank = "耳朵 (________)",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        correctAnswer = "erduo",
        keyboardKeys = listOf("e", "r", "d", "u", "o", "a", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "耳朵"
    ),
    Exercise(
        id = "u32_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulut",
        sentenceWithBlank = "嘴 (________)",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "嘴"
    ),
    Exercise(
        id = "u32_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小兔 的 耳朵 长长的",
        targetPinyin = "Xiǎotù de ěrduo chángchángde",
        targetTranslation = "Telinga kelinci kecil panjang-panjang.",
        options = listOf(
            "Telinga kelinci kecil panjang-panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Telinga kelinci kecil panjang-panjang.",
        audioToSpeak = "小兔的耳朵长长的。"
    ),
    Exercise(
        id = "u32_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早晚 记得 按时 刷 牙",
        targetPinyin = "Zǎowǎn jìde ànshí shuā yá",
        targetTranslation = "Pagi dan malam ingat gosok gigi teratur.",
        options = listOf(
            "Pagi dan malam ingat gosok gigi teratur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi dan malam ingat gosok gigi teratur.",
        audioToSpeak = "早晚记得按时刷牙。"
    ),
    Exercise(
        id = "u32_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小兔 的 耳朵 长长的",
        targetPinyin = "Xiǎotù de ěrduo chángchángde",
        targetTranslation = "Telinga kelinci kecil panjang-panjang.",
        sentenceWithBlank = "________ kelinci kecil panjang-panjang.",
        options = listOf("kurus", "pendek (tinggi)", "gemuk", "telinga"),
        correctAnswer = "telinga",
        audioToSpeak = "小兔的耳朵长长的。"
    ),
    Exercise(
        id = "u32_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Telinga kelinci kecil panjang-panjang.",
        targetHanzi = "小兔 的 耳朵 长长的",
        targetPinyin = "Xiǎotù de ěrduo chángchángde",
        wordChips = listOf("的:de", "小兔:Xiǎotù", "长长的:chángchángde", "耳朵:ěrduo"),
        correctAnswer = "小兔,的,耳朵,长长的",
        illustrationRes = 0,
        audioToSpeak = "小兔的耳朵长长的。"
    ),
    Exercise(
        id = "u32_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi dan malam ingat gosok gigi teratur.",
        targetHanzi = "早晚 记得 按时 刷 牙",
        targetPinyin = "Zǎowǎn jìde ànshí shuā yá",
        wordChips = listOf("按时:ànshí", "刷:shuā", "记得:jìde", "牙:yá", "早晚:Zǎowǎn"),
        correctAnswer = "早晚,记得,按时,刷,牙",
        audioToSpeak = "早晚记得按时刷牙。"
    )
)

val bab32Stage3Part2Exercises = listOf(
    Exercise(
        id = "u32_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        targetTranslation = "mulut",
        correctAnswer = "mulut",
        audioToSpeak = "嘴",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_p1_1", "mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u32_s3_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u32_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u32_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u32_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙",
        targetPinyin = "yá",
        targetTranslation = "gigi",
        correctAnswer = "gigi",
        audioToSpeak = "牙",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_p2_1", "gigi", "", R.drawable.art_body_mouth, true),
            PictureOption("u32_s3_p2_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u32_s3_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u32_s3_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u32_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s3_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u32_s3_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u32_s3_p2_q3_pc1_opt3", "pendek (tinggi)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u32_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u32_s3_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s3_p2_q3_pc2_opt1", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s3_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u32_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p2_q3_1", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s3_p2_q3_2", "牙", "yá", "gigi"),
            MatchPairItem("u32_s3_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s3_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulut",
        sentenceWithBlank = "嘴 (________)",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "嘴"
    ),
    Exercise(
        id = "u32_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gigi",
        sentenceWithBlank = "牙 (________)",
        targetHanzi = "牙",
        targetPinyin = "yá",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牙"
    ),
    Exercise(
        id = "u32_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少吃 甜食 多刷牙 才能 保护好 牙齿",
        targetPinyin = "Shǎochī tiánshí duōshuāyá cáinéng bǎohùhǎo yáchǐ",
        targetTranslation = "Kurangi makanan manis dan rajin sikat gigi agar gigi sehat.",
        options = listOf(
            "Kurangi makanan manis dan rajin sikat gigi agar gigi sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kurangi makanan manis dan rajin sikat gigi agar gigi sehat.",
        audioToSpeak = "少吃甜食多刷牙才能保护好牙齿。"
    ),
    Exercise(
        id = "u32_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他嘴 上没说 心里其实 非常 感谢 大家",
        targetPinyin = "Tāzuǐ shàngméishuō xīnlǐqíshí fēicháng gǎnxiè dàjiā",
        targetTranslation = "Di mulut ia tak mengucapkannya, tapi di hati sangat berterima kasih.",
        options = listOf(
            "Di mulut ia tak mengucapkannya, tapi di hati sangat berterima kasih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di mulut ia tak mengucapkannya, tapi di hati sangat berterima kasih.",
        audioToSpeak = "他嘴上没说心里其实非常感谢大家。"
    ),
    Exercise(
        id = "u32_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "少吃 甜食 多刷牙 才能 保护好 牙齿",
        targetPinyin = "Shǎochī tiánshí duōshuāyá cáinéng bǎohùhǎo yáchǐ",
        targetTranslation = "Kurangi makanan manis dan rajin sikat gigi agar gigi sehat.",
        sentenceWithBlank = "Arti dari 「嘴」 adalah ________.",
        options = listOf("pendek (tinggi)", "mulut", "gemuk", "kurus"),
        correctAnswer = "mulut",
        audioToSpeak = "少吃甜食多刷牙才能保护好牙齿。"
    ),
    Exercise(
        id = "u32_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurangi makanan manis dan rajin sikat gigi agar gigi sehat.",
        targetHanzi = "少吃 甜食 多刷牙 才能 保护好 牙齿",
        targetPinyin = "Shǎochī tiánshí duōshuāyá cáinéng bǎohùhǎo yáchǐ",
        wordChips = listOf("少吃:Shǎochī", "多刷牙:duōshuāyá", "保护好:bǎohùhǎo", "甜食:tiánshí", "牙齿:yáchǐ", "才能:cáinéng"),
        correctAnswer = "少吃,甜食,多刷牙,才能,保护好,牙齿",
        illustrationRes = 0,
        audioToSpeak = "少吃甜食多刷牙才能保护好牙齿。"
    ),
    Exercise(
        id = "u32_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di mulut ia tak mengucapkannya, tapi di hati sangat berterima kasih.",
        targetHanzi = "他嘴 上没说 心里其实 非常 感谢 大家",
        targetPinyin = "Tāzuǐ shàngméishuō xīnlǐqíshí fēicháng gǎnxiè dàjiā",
        wordChips = listOf("非常:fēicháng", "大家:dàjiā", "他嘴:Tāzuǐ", "心里其实:xīnlǐqíshí", "上没说:shàngméishuō", "感谢:gǎnxiè"),
        correctAnswer = "他嘴,上没说,心里其实,非常,感谢,大家",
        audioToSpeak = "他嘴上没说心里其实非常感谢大家。"
    )
)
