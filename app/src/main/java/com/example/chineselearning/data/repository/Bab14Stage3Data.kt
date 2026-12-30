package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 3: Mendengar & Lagu
 * Kosakata: 听 (tīng), 歌 (gē)
 */

val bab14Stage3Part1Exercises = listOf(
    Exercise(
        id = "u14_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢听中文歌",
        targetPinyin = "Wǒ xǐhuan tīng Zhōngwén gē",
        targetTranslation = "Saya suka mendengarkan lagu Mandarin.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "听:tīng", "歌:gē", "中文:Zhōngwén", "我:Wǒ"),
        correctAnswer = "我,喜欢,听,中文,歌",
        audioToSpeak = "我喜欢听中文歌。"
    ),
    Exercise(
        id = "u14_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌很经典",
        targetPinyin = "Zhè shǒu gē hěn jīngdiǎn",
        targetTranslation = "Lagu ini sangat klasik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("经典:jīngdiǎn", "这:Zhè", "歌:gē", "很:hěn", "首:shǒu"),
        correctAnswer = "这,首,歌,很,经典",
        audioToSpeak = "这首歌很经典。"
    ),
    Exercise(
        id = "u14_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢听中文歌",
        targetPinyin = "Wǒ xǐhuan tīng Zhōngwén gē",
        targetTranslation = "Saya suka mendengarkan lagu Mandarin.",
        sentenceWithBlank = "____ 喜欢 听 中文 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "歌:gē", "喜欢:xǐhuan", "听:tīng"),
        correctAnswer = "我,歌",
        audioToSpeak = "我喜欢听中文歌。"
    ),
    Exercise(
        id = "u14_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌很经典",
        targetPinyin = "Zhè shǒu gē hěn jīngdiǎn",
        targetTranslation = "Lagu ini sangat klasik.",
        sentenceWithBlank = "____ 首 歌 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "经典:jīngdiǎn", "歌:gē", "很:hěn"),
        correctAnswer = "这,经典",
        audioToSpeak = "这首歌很经典。"
    ),
    Exercise(
        id = "u14_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听",
        targetPinyin = "tīng",
        targetTranslation = "mendengarkan",
        correctAnswer = "mendengarkan",
        audioToSpeak = "听",
        pictureOptions = listOf(
            PictureOption("u14_s3_p1_p1_1", "mendengarkan", "", R.drawable.art_action_listen, true),
            PictureOption("u14_s3_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u14_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u14_s3_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u14_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌",
        targetPinyin = "gē",
        targetTranslation = "lagu",
        correctAnswer = "lagu",
        audioToSpeak = "歌",
        pictureOptions = listOf(
            PictureOption("u14_s3_p1_p2_1", "lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s3_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u14_s3_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u14_s3_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u14_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s3_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u14_s3_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u14_s3_p1_q3_pc1_opt4", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s3_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u14_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s3_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u14_s3_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u14_s3_p1_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s3_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u14_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s3_p1_q3_1", "听", "tīng", "mendengarkan"),
            MatchPairItem("u14_s3_p1_q3_2", "歌", "gē", "lagu"),
            MatchPairItem("u14_s3_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s3_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengarkan",
        sentenceWithBlank = "听 (________)",
        targetHanzi = "听",
        targetPinyin = "tīng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "听"
    ),
    Exercise(
        id = "u14_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu",
        sentenceWithBlank = "歌 (________)",
        targetHanzi = "歌",
        targetPinyin = "gē",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "歌"
    ),
    Exercise(
        id = "u14_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 听 中文 歌",
        targetPinyin = "Wǒ xǐhuan tīng Zhōngwén gē",
        targetTranslation = "Saya suka mendengarkan lagu Mandarin.",
        options = listOf(
            "Saya suka mendengarkan lagu Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka mendengarkan lagu Mandarin.",
        audioToSpeak = "我喜欢听中文歌。"
    ),
    Exercise(
        id = "u14_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 歌 很 经典",
        targetPinyin = "Zhè shǒu gē hěn jīngdiǎn",
        targetTranslation = "Lagu ini sangat klasik.",
        options = listOf(
            "Lagu ini sangat klasik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu ini sangat klasik.",
        audioToSpeak = "这首歌很经典。"
    ),
    Exercise(
        id = "u14_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 喜欢 听 中文 歌",
        targetPinyin = "Wǒ xǐhuan tīng Zhōngwén gē",
        targetTranslation = "Saya suka mendengarkan lagu Mandarin.",
        sentenceWithBlank = "Saya suka ________ lagu Mandarin.",
        options = listOf("bermain", "cinta", "suka", "mendengarkan"),
        correctAnswer = "mendengarkan",
        audioToSpeak = "我喜欢听中文歌。"
    ),
    Exercise(
        id = "u14_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka mendengarkan lagu Mandarin.",
        targetHanzi = "我 喜欢 听 中文 歌",
        targetPinyin = "Wǒ xǐhuan tīng Zhōngwén gē",
        wordChips = listOf("喜欢:xǐhuan", "听:tīng", "歌:gē", "中文:Zhōngwén", "我:Wǒ"),
        correctAnswer = "我,喜欢,听,中文,歌",
        illustrationRes = 0,
        audioToSpeak = "我喜欢听中文歌。"
    ),
    Exercise(
        id = "u14_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lagu ini sangat klasik.",
        targetHanzi = "这 首 歌 很 经典",
        targetPinyin = "Zhè shǒu gē hěn jīngdiǎn",
        wordChips = listOf("经典:jīngdiǎn", "这:Zhè", "歌:gē", "很:hěn", "首:shǒu"),
        correctAnswer = "这,首,歌,很,经典",
        audioToSpeak = "这首歌很经典。"
    )
)

val bab14Stage3Part2Exercises = listOf(
    Exercise(
        id = "u14_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听",
        targetPinyin = "tīng",
        targetTranslation = "mendengarkan",
        correctAnswer = "mendengarkan",
        audioToSpeak = "听",
        pictureOptions = listOf(
            PictureOption("u14_s3_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u14_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u14_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u14_s3_p2_p1_1", "mendengarkan", "", R.drawable.art_action_listen, true)
        )
    ),
    Exercise(
        id = "u14_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌",
        targetPinyin = "gē",
        targetTranslation = "lagu",
        correctAnswer = "lagu",
        audioToSpeak = "歌",
        pictureOptions = listOf(
            PictureOption("u14_s3_p2_p2_1", "lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u14_s3_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u14_s3_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u14_s3_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u14_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s3_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u14_s3_p2_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s3_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u14_s3_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u14_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s3_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u14_s3_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u14_s3_p2_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s3_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u14_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s3_p2_q3_1", "听", "tīng", "mendengarkan"),
            MatchPairItem("u14_s3_p2_q3_2", "歌", "gē", "lagu"),
            MatchPairItem("u14_s3_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s3_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengarkan",
        sentenceWithBlank = "听 (________)",
        targetHanzi = "听",
        targetPinyin = "tīng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "听"
    ),
    Exercise(
        id = "u14_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu",
        sentenceWithBlank = "歌 (________)",
        targetHanzi = "歌",
        targetPinyin = "gē",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "歌"
    ),
    Exercise(
        id = "u14_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐地铁 时我 习惯 戴 耳机 听歌",
        targetPinyin = "Zuòdìtiě shíwǒ xíguàn dài ěrjī tīnggē",
        targetTranslation = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
        options = listOf(
            "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
        audioToSpeak = "坐地铁时我习惯戴耳机听歌。"
    ),
    Exercise(
        id = "u14_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 印尼 民歌 旋律 非常 优美",
        targetPinyin = "Zhèshǒu Yìnní míngē xuánlǜ fēicháng yōuměi",
        targetTranslation = "Lagu daerah Indonesia ini melodinya sangat merdu.",
        options = listOf(
            "Lagu daerah Indonesia ini melodinya sangat merdu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu daerah Indonesia ini melodinya sangat merdu.",
        audioToSpeak = "这首印尼民歌旋律非常优美。"
    ),
    Exercise(
        id = "u14_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐地铁 时我 习惯 戴 耳机 听歌",
        targetPinyin = "Zuòdìtiě shíwǒ xíguàn dài ěrjī tīnggē",
        targetTranslation = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
        sentenceWithBlank = "Arti dari 「听」 adalah ________.",
        options = listOf("mendengarkan", "cinta", "suka", "bermain"),
        correctAnswer = "mendengarkan",
        audioToSpeak = "坐地铁时我习惯戴耳机听歌。"
    ),
    Exercise(
        id = "u14_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat naik MRT saya terbiasa memakai earphone mendengar lagu.",
        targetHanzi = "坐地铁 时我 习惯 戴 耳机 听歌",
        targetPinyin = "Zuòdìtiě shíwǒ xíguàn dài ěrjī tīnggē",
        wordChips = listOf("习惯:xíguàn", "耳机:ěrjī", "坐地铁:Zuòdìtiě", "听歌:tīnggē", "戴:dài", "时我:shíwǒ"),
        correctAnswer = "坐地铁,时我,习惯,戴,耳机,听歌",
        illustrationRes = 0,
        audioToSpeak = "坐地铁时我习惯戴耳机听歌。"
    ),
    Exercise(
        id = "u14_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lagu daerah Indonesia ini melodinya sangat merdu.",
        targetHanzi = "这首 印尼 民歌 旋律 非常 优美",
        targetPinyin = "Zhèshǒu Yìnní míngē xuánlǜ fēicháng yōuměi",
        wordChips = listOf("印尼:Yìnní", "这首:Zhèshǒu", "非常:fēicháng", "旋律:xuánlǜ", "民歌:míngē", "优美:yōuměi"),
        correctAnswer = "这首,印尼,民歌,旋律,非常,优美",
        audioToSpeak = "这首印尼民歌旋律非常优美。"
    )
)
