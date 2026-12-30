package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 2: Ke Luar Negeri & Bandara
 * Kosakata: 出国 (chūguó), 机场 (jīchǎng)
 */

val bab23Stage2Part1Exercises = listOf(
    Exercise(
        id = "u23_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐明年出国留学",
        targetPinyin = "Jiějie míngtiān chūguó liúxué",
        targetTranslation = "Kakak tahun depan kuliah ke luar negeri.",
        dialogueSpeakerText = "我们去机场接爸爸",
        dialogueSpeakerPinyin = "Wǒmen qù jīchǎng jiē bàba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明年:míngtiān", "姐姐:Jiějie", "留学:liúxué", "出国:chūguó"),
        correctAnswer = "姐姐,明年,出国,留学",
        audioToSpeak = "姐姐明年出国留学。"
    ),
    Exercise(
        id = "u23_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去机场接爸爸",
        targetPinyin = "Wǒmen qù jīchǎng jiē bàba",
        targetTranslation = "Kami pergi ke bandara menjemput ayah.",
        dialogueSpeakerText = "姐姐明年出国留学",
        dialogueSpeakerPinyin = "Jiějie míngtiān chūguó liúxué",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "机场:jīchǎng", "去:qù", "接:jiē", "爸爸:bàba"),
        correctAnswer = "我们,去,机场,接,爸爸",
        audioToSpeak = "我们去机场接爸爸。"
    ),
    Exercise(
        id = "u23_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐明年出国留学",
        targetPinyin = "Jiějie míngtiān chūguó liúxué",
        targetTranslation = "Kakak tahun depan kuliah ke luar negeri.",
        sentenceWithBlank = "____ 明年 出国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "留学:liúxué", "明年:míngtiān", "出国:chūguó"),
        correctAnswer = "姐姐,留学",
        audioToSpeak = "姐姐明年出国留学。"
    ),
    Exercise(
        id = "u23_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去机场接爸爸",
        targetPinyin = "Wǒmen qù jīchǎng jiē bàba",
        targetTranslation = "Kami pergi ke bandara menjemput ayah.",
        sentenceWithBlank = "____ 去 机场 接 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "爸爸:bàba", "机场:jīchǎng", "去:qù"),
        correctAnswer = "我们,爸爸",
        audioToSpeak = "我们去机场接爸爸。"
    ),
    Exercise(
        id = "u23_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        targetTranslation = "pergi ke luar negeri",
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "出国",
        pictureOptions = listOf(
            PictureOption("u23_s2_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u23_s2_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u23_s2_p1_p1_1", "pergi ke luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s2_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u23_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        targetTranslation = "bandara",
        correctAnswer = "bandara",
        audioToSpeak = "机场",
        pictureOptions = listOf(
            PictureOption("u23_s2_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u23_s2_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u23_s2_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u23_s2_p1_p2_1", "bandara", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u23_s2_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u23_s2_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u23_s2_p1_q3_pc1_opt1", "berwisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u23_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s2_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u23_s2_p1_q3_pc2_opt1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s2_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u23_s2_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u23_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s2_p1_q3_1", "出国", "chūguó", "pergi ke luar negeri"),
            MatchPairItem("u23_s2_p1_q3_2", "机场", "jīchǎng", "bandara"),
            MatchPairItem("u23_s2_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s2_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi ke luar negeri",
        sentenceWithBlank = "出国 (________)",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        correctAnswer = "chuguo",
        keyboardKeys = listOf("c", "h", "u", "g", "o", "a", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "出国"
    ),
    Exercise(
        id = "u23_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bandara",
        sentenceWithBlank = "机场 (________)",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        correctAnswer = "jichang",
        keyboardKeys = listOf("j", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "机场"
    ),
    Exercise(
        id = "u23_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 明年 出国 留学",
        targetPinyin = "Jiějie míngtiān chūguó liúxué",
        targetTranslation = "Kakak tahun depan kuliah ke luar negeri.",
        options = listOf(
            "Kakak tahun depan kuliah ke luar negeri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak tahun depan kuliah ke luar negeri.",
        audioToSpeak = "姐姐明年出国留学。"
    ),
    Exercise(
        id = "u23_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 机场 接 爸爸",
        targetPinyin = "Wǒmen qù jīchǎng jiē bàba",
        targetTranslation = "Kami pergi ke bandara menjemput ayah.",
        options = listOf(
            "Kami pergi ke bandara menjemput ayah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami pergi ke bandara menjemput ayah.",
        audioToSpeak = "我们去机场接爸爸。"
    ),
    Exercise(
        id = "u23_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 明年 出国 留学",
        targetPinyin = "Jiějie míngtiān chūguó liúxué",
        targetTranslation = "Kakak tahun depan kuliah ke luar negeri.",
        sentenceWithBlank = "Arti dari 「出国」 adalah ________.",
        options = listOf("berwisata", "luar negeri", "bandara", "pergi ke luar negeri"),
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "姐姐明年出国留学。"
    ),
    Exercise(
        id = "u23_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak tahun depan kuliah ke luar negeri.",
        targetHanzi = "姐姐 明年 出国 留学",
        targetPinyin = "Jiějie míngtiān chūguó liúxué",
        wordChips = listOf("明年:míngtiān", "姐姐:Jiějie", "留学:liúxué", "出国:chūguó"),
        correctAnswer = "姐姐,明年,出国,留学",
        illustrationRes = 0,
        audioToSpeak = "姐姐明年出国留学。"
    ),
    Exercise(
        id = "u23_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami pergi ke bandara menjemput ayah.",
        targetHanzi = "我们 去 机场 接 爸爸",
        targetPinyin = "Wǒmen qù jīchǎng jiē bàba",
        wordChips = listOf("我们:Wǒmen", "机场:jīchǎng", "去:qù", "接:jiē", "爸爸:bàba"),
        correctAnswer = "我们,去,机场,接,爸爸",
        audioToSpeak = "我们去机场接爸爸。"
    )
)

val bab23Stage2Part2Exercises = listOf(
    Exercise(
        id = "u23_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        targetTranslation = "pergi ke luar negeri",
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "出国",
        pictureOptions = listOf(
            PictureOption("u23_s2_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u23_s2_p2_p1_1", "pergi ke luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s2_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u23_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u23_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        targetTranslation = "bandara",
        correctAnswer = "bandara",
        audioToSpeak = "机场",
        pictureOptions = listOf(
            PictureOption("u23_s2_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u23_s2_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s2_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u23_s2_p2_p2_1", "bandara", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s2_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u23_s2_p2_q3_pc1_opt2", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s2_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u23_s2_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u23_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s2_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u23_s2_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u23_s2_p2_q3_pc2_opt2", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s2_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u23_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s2_p2_q3_1", "出国", "chūguó", "pergi ke luar negeri"),
            MatchPairItem("u23_s2_p2_q3_2", "机场", "jīchǎng", "bandara"),
            MatchPairItem("u23_s2_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s2_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi ke luar negeri",
        sentenceWithBlank = "出国 (________)",
        targetHanzi = "出国",
        targetPinyin = "chūguó",
        correctAnswer = "chuguo",
        keyboardKeys = listOf("c", "h", "u", "g", "o", "a", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "出国"
    ),
    Exercise(
        id = "u23_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bandara",
        sentenceWithBlank = "机场 (________)",
        targetHanzi = "机场",
        targetPinyin = "jīchǎng",
        correctAnswer = "jichang",
        keyboardKeys = listOf("j", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "机场"
    ),
    Exercise(
        id = "u23_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国前 记得 检查 护照 和 签证",
        targetPinyin = "Chūguóqián jìde jiǎnchá hùzhào hé qiānzhèng",
        targetTranslation = "Sebelum ke luar negeri ingat periksa paspor dan visa.",
        options = listOf(
            "Sebelum ke luar negeri ingat periksa paspor dan visa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum ke luar negeri ingat periksa paspor dan visa.",
        audioToSpeak = "出国前记得检查护照和签证。"
    ),
    Exercise(
        id = "u23_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐机场 快线 四十 分钟 就到 了",
        targetPinyin = "Zuòjīchǎng kuàixiàn sìshí fēnzhōng jiùdào le",
        targetTranslation = "Naik kereta ekspres bandara empat puluh menit langsung sampai.",
        options = listOf(
            "Naik kereta ekspres bandara empat puluh menit langsung sampai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta ekspres bandara empat puluh menit langsung sampai.",
        audioToSpeak = "坐机场快线四十分钟就到了。"
    ),
    Exercise(
        id = "u23_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出国前 记得 检查 护照 和 签证",
        targetPinyin = "Chūguóqián jìde jiǎnchá hùzhào hé qiānzhèng",
        targetTranslation = "Sebelum ke luar negeri ingat periksa paspor dan visa.",
        sentenceWithBlank = "Arti dari 「出国」 adalah ________.",
        options = listOf("bandara", "pergi ke luar negeri", "luar negeri", "berwisata"),
        correctAnswer = "pergi ke luar negeri",
        audioToSpeak = "出国前记得检查护照和签证。"
    ),
    Exercise(
        id = "u23_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ke luar negeri ingat periksa paspor dan visa.",
        targetHanzi = "出国前 记得 检查 护照 和 签证",
        targetPinyin = "Chūguóqián jìde jiǎnchá hùzhào hé qiānzhèng",
        wordChips = listOf("签证:qiānzhèng", "检查:jiǎnchá", "记得:jìde", "护照:hùzhào", "出国前:Chūguóqián", "和:hé"),
        correctAnswer = "出国前,记得,检查,护照,和,签证",
        illustrationRes = 0,
        audioToSpeak = "出国前记得检查护照和签证。"
    ),
    Exercise(
        id = "u23_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik kereta ekspres bandara empat puluh menit langsung sampai.",
        targetHanzi = "坐机场 快线 四十 分钟 就到 了",
        targetPinyin = "Zuòjīchǎng kuàixiàn sìshí fēnzhōng jiùdào le",
        wordChips = listOf("四十:sìshí", "分钟:fēnzhōng", "了:le", "快线:kuàixiàn", "坐机场:Zuòjīchǎng", "就到:jiùdào"),
        correctAnswer = "坐机场,快线,四十,分钟,就到,了",
        audioToSpeak = "坐机场快线四十分钟就到了。"
    )
)
