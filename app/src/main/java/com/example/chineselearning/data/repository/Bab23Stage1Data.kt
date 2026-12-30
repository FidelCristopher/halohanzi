package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 1: Berwisata & Luar Negeri
 * Kosakata: 旅游 (lǚyóu), 外国 (wàiguó)
 */

val bab23Stage1Part1Exercises = listOf(
    Exercise(
        id = "u23_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我非常喜欢旅游",
        targetPinyin = "Wǒ fēicháng xǐhuan lǚyóu",
        targetTranslation = "Saya sangat suka berwisata.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "非常:fēicháng", "旅游:lǚyóu"),
        correctAnswer = "我,非常,喜欢,旅游",
        audioToSpeak = "我非常喜欢旅游。"
    ),
    Exercise(
        id = "u23_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他有很多外国朋友",
        targetPinyin = "Tā yǒu hěnduō wàiguó péngyou",
        targetTranslation = "Dia punya banyak teman luar negeri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("外国:wàiguó", "有:yǒu", "朋友:péngyou", "很多:hěnduō", "他:Tā"),
        correctAnswer = "他,有,很多,外国,朋友",
        audioToSpeak = "他有很多外国朋友。"
    ),
    Exercise(
        id = "u23_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我非常喜欢旅游",
        targetPinyin = "Wǒ fēicháng xǐhuan lǚyóu",
        targetTranslation = "Saya sangat suka berwisata.",
        sentenceWithBlank = "____ 非常 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "旅游:lǚyóu", "喜欢:xǐhuan", "非常:fēicháng"),
        correctAnswer = "我,旅游",
        audioToSpeak = "我非常喜欢旅游。"
    ),
    Exercise(
        id = "u23_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他有很多外国朋友",
        targetPinyin = "Tā yǒu hěnduō wàiguó péngyou",
        targetTranslation = "Dia punya banyak teman luar negeri.",
        sentenceWithBlank = "____ 有 很多 外国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "朋友:péngyou", "外国:wàiguó", "有:yǒu"),
        correctAnswer = "他,朋友",
        audioToSpeak = "他有很多外国朋友。"
    ),
    Exercise(
        id = "u23_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s1_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u23_s1_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u23_s1_p1_p1_1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s1_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u23_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s1_p1_p2_1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s1_p1_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u23_s1_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u23_s1_p1_p2_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u23_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        targetTranslation = "pergi ke luar negeri",
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "出国",
        pictureOptions = listOf(
            PictureOption("u23_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u23_s1_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u23_s1_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u23_s1_p1_q3_pc1_opt2", "pergi ke luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        targetTranslation = "bandara",
        correctAnswer = "bandara",
        audioToSpeak = "机场",
        pictureOptions = listOf(
            PictureOption("u23_s1_p1_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u23_s1_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u23_s1_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u23_s1_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s1_p1_q3_1", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s1_p1_q3_2", "外国", "wàiguó", "luar negeri"),
            MatchPairItem("u23_s1_p1_q3_3", "出国", "chūguó", "pergi ke luar negeri"),
            MatchPairItem("u23_s1_p1_q3_4", "机场", "jīchǎng", "bandara")
        )
    ),
    Exercise(
        id = "u23_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwisata",
        sentenceWithBlank = "旅游 (________)",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        correctAnswer = "lvyou",
        keyboardKeys = listOf("l", "v", "y", "o", "u", "a", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "旅游"
    ),
    Exercise(
        id = "u23_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar negeri",
        sentenceWithBlank = "外国 (________)",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        correctAnswer = "waiguo",
        keyboardKeys = listOf("w", "a", "i", "g", "u", "o", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "外国"
    ),
    Exercise(
        id = "u23_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 喜欢 旅游",
        targetPinyin = "Wǒ fēicháng xǐhuan lǚyóu",
        targetTranslation = "Saya sangat suka berwisata.",
        options = listOf(
            "Saya sangat suka berwisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka berwisata.",
        audioToSpeak = "我非常喜欢旅游。"
    ),
    Exercise(
        id = "u23_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 有 很多 外国 朋友",
        targetPinyin = "Tā yǒu hěnduō wàiguó péngyou",
        targetTranslation = "Dia punya banyak teman luar negeri.",
        options = listOf(
            "Dia punya banyak teman luar negeri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia punya banyak teman luar negeri.",
        audioToSpeak = "他有很多外国朋友。"
    ),
    Exercise(
        id = "u23_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 非常 喜欢 旅游",
        targetPinyin = "Wǒ fēicháng xǐhuan lǚyóu",
        targetTranslation = "Saya sangat suka berwisata.",
        sentenceWithBlank = "Saya sangat suka ________.",
        options = listOf("luar negeri", "pergi ke luar negeri", "berwisata", "bandara"),
        correctAnswer = "berwisata",
        audioToSpeak = "我非常喜欢旅游。"
    ),
    Exercise(
        id = "u23_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka berwisata.",
        targetHanzi = "我 非常 喜欢 旅游",
        targetPinyin = "Wǒ fēicháng xǐhuan lǚyóu",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "非常:fēicháng", "旅游:lǚyóu"),
        correctAnswer = "我,非常,喜欢,旅游",
        illustrationRes = 0,
        audioToSpeak = "我非常喜欢旅游。"
    ),
    Exercise(
        id = "u23_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia punya banyak teman luar negeri.",
        targetHanzi = "他 有 很多 外国 朋友",
        targetPinyin = "Tā yǒu hěnduō wàiguó péngyou",
        wordChips = listOf("外国:wàiguó", "有:yǒu", "朋友:péngyou", "很多:hěnduō", "他:Tā"),
        correctAnswer = "他,有,很多,外国,朋友",
        audioToSpeak = "他有很多外国朋友。"
    )
)

val bab23Stage1Part2Exercises = listOf(
    Exercise(
        id = "u23_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s1_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u23_s1_p2_p1_1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s1_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u23_s1_p2_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u23_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s1_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u23_s1_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u23_s1_p2_p2_1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u23_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        targetTranslation = "pergi ke luar negeri",
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "出国",
        pictureOptions = listOf(
            PictureOption("u23_s1_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u23_s1_p2_q3_pc1_opt3", "pergi ke luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s1_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u23_s1_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u23_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        targetTranslation = "bandara",
        correctAnswer = "bandara",
        audioToSpeak = "机场",
        pictureOptions = listOf(
            PictureOption("u23_s1_p2_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u23_s1_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u23_s1_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u23_s1_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s1_p2_q3_1", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s1_p2_q3_2", "外国", "wàiguó", "luar negeri"),
            MatchPairItem("u23_s1_p2_q3_3", "出国", "chūguó", "pergi ke luar negeri"),
            MatchPairItem("u23_s1_p2_q3_4", "机场", "jīchǎng", "bandara")
        )
    ),
    Exercise(
        id = "u23_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwisata",
        sentenceWithBlank = "旅游 (________)",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        correctAnswer = "lvyou",
        keyboardKeys = listOf("l", "v", "y", "o", "u", "a", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "旅游"
    ),
    Exercise(
        id = "u23_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar negeri",
        sentenceWithBlank = "外国 (________)",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        correctAnswer = "waiguo",
        keyboardKeys = listOf("w", "a", "i", "g", "u", "o", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "外国"
    ),
    Exercise(
        id = "u23_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 暑假我 打算 去 巴厘岛 旅游",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuàn qù Bālídǎo lǚyóu",
        targetTranslation = "Liburan musim panas tahun ini saya berencana wisata ke Bali.",
        options = listOf(
            "Liburan musim panas tahun ini saya berencana wisata ke Bali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan musim panas tahun ini saya berencana wisata ke Bali.",
        audioToSpeak = "今年暑假我打算去巴厘岛旅游。"
    ),
    Exercise(
        id = "u23_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多外国 游客 喜欢 品尝 印尼 美食",
        targetPinyin = "Hěnduōwàiguó yóukè xǐhuan pǐncháng Yìnní měishí",
        targetTranslation = "Banyak turis asing suka mencicipi kuliner Indonesia.",
        options = listOf(
            "Banyak turis asing suka mencicipi kuliner Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak turis asing suka mencicipi kuliner Indonesia.",
        audioToSpeak = "很多外国游客喜欢品尝印尼美食。"
    ),
    Exercise(
        id = "u23_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 暑假我 打算 去 巴厘岛 旅游",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuàn qù Bālídǎo lǚyóu",
        targetTranslation = "Liburan musim panas tahun ini saya berencana wisata ke Bali.",
        sentenceWithBlank = "Arti dari 「旅游」 adalah ________.",
        options = listOf("luar negeri", "berwisata", "bandara", "pergi ke luar negeri"),
        correctAnswer = "berwisata",
        audioToSpeak = "今年暑假我打算去巴厘岛旅游。"
    ),
    Exercise(
        id = "u23_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim panas tahun ini saya berencana wisata ke Bali.",
        targetHanzi = "今年 暑假我 打算 去 巴厘岛 旅游",
        targetPinyin = "Jīnnián shǔjiàwǒ dǎsuàn qù Bālídǎo lǚyóu",
        wordChips = listOf("打算:dǎsuàn", "暑假我:shǔjiàwǒ", "今年:Jīnnián", "旅游:lǚyóu", "巴厘岛:Bālídǎo", "去:qù"),
        correctAnswer = "今年,暑假我,打算,去,巴厘岛,旅游",
        illustrationRes = 0,
        audioToSpeak = "今年暑假我打算去巴厘岛旅游。"
    ),
    Exercise(
        id = "u23_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak turis asing suka mencicipi kuliner Indonesia.",
        targetHanzi = "很多外国 游客 喜欢 品尝 印尼 美食",
        targetPinyin = "Hěnduōwàiguó yóukè xǐhuan pǐncháng Yìnní měishí",
        wordChips = listOf("品尝:pǐncháng", "美食:měishí", "喜欢:xǐhuan", "游客:yóukè", "印尼:Yìnní", "很多外国:Hěnduōwàiguó"),
        correctAnswer = "很多外国,游客,喜欢,品尝,印尼,美食",
        audioToSpeak = "很多外国游客喜欢品尝印尼美食。"
    )
)
