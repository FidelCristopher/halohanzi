package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 4: Jalan Kaki & Jalan Raya
 * Kosakata: 走路 (zǒulù), 路 (lù)
 */

val bab22Stage4Part1Exercises = listOf(
    Exercise(
        id = "u22_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢走路去上班",
        targetPinyin = "Wǒ xǐhuan zǒulù qù shàngbān",
        targetTranslation = "Saya suka jalan kaki pergi kerja.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "我:Wǒ", "走路:zǒulù", "上班:shàngbān", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,走路,去,上班",
        audioToSpeak = "我喜欢走路去上班。"
    ),
    Exercise(
        id = "u22_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路很宽敞",
        targetPinyin = "Zhè tiáo lù hěn kuānchǎng",
        targetTranslation = "Jalan ini sangat lebar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("条:tiáo", "这:Zhè", "很:hěn", "路:lù", "宽敞:kuānchǎng"),
        correctAnswer = "这,条,路,很,宽敞",
        audioToSpeak = "这条路很宽敞。"
    ),
    Exercise(
        id = "u22_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢走路去上班",
        targetPinyin = "Wǒ xǐhuan zǒulù qù shàngbān",
        targetTranslation = "Saya suka jalan kaki pergi kerja.",
        sentenceWithBlank = "____ 喜欢 走路 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上班:shàngbān", "去:qù", "走路:zǒulù"),
        correctAnswer = "我,上班",
        audioToSpeak = "我喜欢走路去上班。"
    ),
    Exercise(
        id = "u22_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路很宽敞",
        targetPinyin = "Zhè tiáo lù hěn kuānchǎng",
        targetTranslation = "Jalan ini sangat lebar.",
        sentenceWithBlank = "____ 条 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "宽敞:kuānchǎng", "条:tiáo", "很:hěn"),
        correctAnswer = "这,宽敞",
        audioToSpeak = "这条路很宽敞。"
    ),
    Exercise(
        id = "u22_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走路",
        targetPinyin = "zǒulù",
        targetTranslation = "berjalan kaki",
        correctAnswer = "berjalan kaki",
        audioToSpeak = "走路",
        pictureOptions = listOf(
            PictureOption("u22_s4_p1_p1_1", "berjalan kaki", "", R.drawable.art_sport_running, true),
            PictureOption("u22_s4_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u22_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u22_s4_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u22_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路",
        targetPinyin = "lù",
        targetTranslation = "jalan",
        correctAnswer = "jalan",
        audioToSpeak = "路",
        pictureOptions = listOf(
            PictureOption("u22_s4_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u22_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u22_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u22_s4_p1_p2_1", "jalan", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u22_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s4_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u22_s4_p1_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s4_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u22_s4_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u22_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s4_p1_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u22_s4_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u22_s4_p1_q3_pc2_opt2", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s4_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u22_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s4_p1_q3_1", "走路", "zǒulù", "berjalan kaki"),
            MatchPairItem("u22_s4_p1_q3_2", "路", "lù", "jalan"),
            MatchPairItem("u22_s4_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s4_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan kaki",
        sentenceWithBlank = "走路 (________)",
        targetHanzi = "走路",
        targetPinyin = "zǒulù",
        correctAnswer = "zoulu",
        keyboardKeys = listOf("z", "o", "u", "l", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "走路"
    ),
    Exercise(
        id = "u22_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan",
        sentenceWithBlank = "路 (________)",
        targetHanzi = "路",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "路"
    ),
    Exercise(
        id = "u22_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 走路 去 上班",
        targetPinyin = "Wǒ xǐhuan zǒulù qù shàngbān",
        targetTranslation = "Saya suka jalan kaki pergi kerja.",
        options = listOf(
            "Saya suka jalan kaki pergi kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya suka jalan kaki pergi kerja.",
        audioToSpeak = "我喜欢走路去上班。"
    ),
    Exercise(
        id = "u22_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 路 很 宽敞",
        targetPinyin = "Zhè tiáo lù hěn kuānchǎng",
        targetTranslation = "Jalan ini sangat lebar.",
        options = listOf(
            "Jalan ini sangat lebar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan ini sangat lebar.",
        audioToSpeak = "这条路很宽敞。"
    ),
    Exercise(
        id = "u22_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 喜欢 走路 去 上班",
        targetPinyin = "Wǒ xǐhuan zǒulù qù shàngbān",
        targetTranslation = "Saya suka jalan kaki pergi kerja.",
        sentenceWithBlank = "Arti dari 「走路」 adalah ________.",
        options = listOf("berjalan kaki", "kereta bawah tanah", "bus kota", "halte"),
        correctAnswer = "berjalan kaki",
        audioToSpeak = "我喜欢走路去上班。"
    ),
    Exercise(
        id = "u22_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka jalan kaki pergi kerja.",
        targetHanzi = "我 喜欢 走路 去 上班",
        targetPinyin = "Wǒ xǐhuan zǒulù qù shàngbān",
        wordChips = listOf("去:qù", "我:Wǒ", "走路:zǒulù", "上班:shàngbān", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,走路,去,上班",
        illustrationRes = 0,
        audioToSpeak = "我喜欢走路去上班。"
    ),
    Exercise(
        id = "u22_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan ini sangat lebar.",
        targetHanzi = "这 条 路 很 宽敞",
        targetPinyin = "Zhè tiáo lù hěn kuānchǎng",
        wordChips = listOf("条:tiáo", "这:Zhè", "很:hěn", "路:lù", "宽敞:kuānchǎng"),
        correctAnswer = "这,条,路,很,宽敞",
        audioToSpeak = "这条路很宽敞。"
    )
)

val bab22Stage4Part2Exercises = listOf(
    Exercise(
        id = "u22_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走路",
        targetPinyin = "zǒulù",
        targetTranslation = "berjalan kaki",
        correctAnswer = "berjalan kaki",
        audioToSpeak = "走路",
        pictureOptions = listOf(
            PictureOption("u22_s4_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u22_s4_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u22_s4_p2_p1_1", "berjalan kaki", "", R.drawable.art_sport_running, true),
            PictureOption("u22_s4_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u22_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路",
        targetPinyin = "lù",
        targetTranslation = "jalan",
        correctAnswer = "jalan",
        audioToSpeak = "路",
        pictureOptions = listOf(
            PictureOption("u22_s4_p2_p2_1", "jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s4_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s4_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u22_s4_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u22_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s4_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u22_s4_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u22_s4_p2_q3_pc1_opt4", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s4_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u22_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s4_p2_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u22_s4_p2_q3_pc2_opt3", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s4_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s4_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u22_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s4_p2_q3_1", "走路", "zǒulù", "berjalan kaki"),
            MatchPairItem("u22_s4_p2_q3_2", "路", "lù", "jalan"),
            MatchPairItem("u22_s4_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s4_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjalan kaki",
        sentenceWithBlank = "走路 (________)",
        targetHanzi = "走路",
        targetPinyin = "zǒulù",
        correctAnswer = "zoulu",
        keyboardKeys = listOf("z", "o", "u", "l", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "走路"
    ),
    Exercise(
        id = "u22_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan",
        sentenceWithBlank = "路 (________)",
        targetHanzi = "路",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "路"
    ),
    Exercise(
        id = "u22_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离这里 不远 咱们 走路 过去 就行",
        targetPinyin = "Lízhèlǐ bùyuǎn zánmen zǒulù guòqù jiùxíng",
        targetTranslation = "Tidak jauh dari sini, kita jalan kaki saja ke sana.",
        options = listOf(
            "Tidak jauh dari sini, kita jalan kaki saja ke sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak jauh dari sini, kita jalan kaki saja ke sana.",
        audioToSpeak = "离这里不远咱们走路过去就行。"
    ),
    Exercise(
        id = "u22_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 去 图书馆 应该 走哪 条路",
        targetPinyin = "Qǐngwèn qù túshūguǎn yīnggāi zǒunǎ tiáolù",
        targetTranslation = "Permisi, ke perpustakaan harus lewat jalan yang mana?",
        options = listOf(
            "Permisi, ke perpustakaan harus lewat jalan yang mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, ke perpustakaan harus lewat jalan yang mana?",
        audioToSpeak = "请问去图书馆应该走哪条路。"
    ),
    Exercise(
        id = "u22_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "离这里 不远 咱们 走路 过去 就行",
        targetPinyin = "Lízhèlǐ bùyuǎn zánmen zǒulù guòqù jiùxíng",
        targetTranslation = "Tidak jauh dari sini, kita jalan kaki saja ke sana.",
        sentenceWithBlank = "Arti dari 「走路」 adalah ________.",
        options = listOf("kereta bawah tanah", "bus kota", "berjalan kaki", "halte"),
        correctAnswer = "berjalan kaki",
        audioToSpeak = "离这里不远咱们走路过去就行。"
    ),
    Exercise(
        id = "u22_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak jauh dari sini, kita jalan kaki saja ke sana.",
        targetHanzi = "离这里 不远 咱们 走路 过去 就行",
        targetPinyin = "Lízhèlǐ bùyuǎn zánmen zǒulù guòqù jiùxíng",
        wordChips = listOf("咱们:zánmen", "就行:jiùxíng", "离这里:Lízhèlǐ", "过去:guòqù", "走路:zǒulù", "不远:bùyuǎn"),
        correctAnswer = "离这里,不远,咱们,走路,过去,就行",
        illustrationRes = 0,
        audioToSpeak = "离这里不远咱们走路过去就行。"
    ),
    Exercise(
        id = "u22_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, ke perpustakaan harus lewat jalan yang mana?",
        targetHanzi = "请问 去 图书馆 应该 走哪 条路",
        targetPinyin = "Qǐngwèn qù túshūguǎn yīnggāi zǒunǎ tiáolù",
        wordChips = listOf("应该:yīnggāi", "图书馆:túshūguǎn", "走哪:zǒunǎ", "条路:tiáolù", "去:qù", "请问:Qǐngwèn"),
        correctAnswer = "请问,去,图书馆,应该,走哪,条路",
        audioToSpeak = "请问去图书馆应该走哪条路。"
    )
)
