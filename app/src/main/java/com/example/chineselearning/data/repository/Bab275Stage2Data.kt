package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 2: Puncak, Puncak Gunung & Garis Finis
 * Kosakata: 高峰 (gāofēng), 山峰 (shānfēng), 终点 (zhōngdiǎn)
 */

val bab275Stage2Part1Exercises = listOf(
    Exercise(
        id = "u275_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上八点是上班交通高峰容易堵车",
        targetPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        targetTranslation = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        dialogueSpeakerText = "站在山峰顶上俯瞰云海景色非常壮观",
        dialogueSpeakerPinyin = "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("容易:róngyì", "八点:bādiǎn", "堵车:dǔchē", "高峰:gāofēng", "早上:Zǎoshang", "交通:jiāotōng", "是:shì", "上班:shàngbān"),
        correctAnswer = "早上,八点,是,上班,交通,高峰,容易,堵车",
        audioToSpeak = "早上八点是上班交通高峰容易堵车。"
    ),
    Exercise(
        id = "u275_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "站在山峰顶上俯瞰云海景色非常壮观",
        targetPinyin = "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān",
        targetTranslation = "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
        dialogueSpeakerText = "早上八点是上班交通高峰容易堵车",
        dialogueSpeakerPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("云海:yúnhǎi", "顶上:dǐngshàng", "俯瞰:fǔkàn", "景色:jǐngsè", "壮观:zhuàngguān", "站在:Zhànzài", "山峰:shānfēng", "非常:fēicháng"),
        correctAnswer = "站在,山峰,顶上,俯瞰,云海,景色,非常,壮观",
        audioToSpeak = "站在山峰顶上俯瞰云海景色非常壮观。"
    ),
    Exercise(
        id = "u275_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上八点是上班交通高峰容易堵车",
        targetPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        targetTranslation = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        sentenceWithBlank = "____ 八点 是 上班 交通 高峰 容易 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "堵车:dǔchē", "容易:róngyì", "八点:bādiǎn"),
        correctAnswer = "早上,堵车",
        audioToSpeak = "早上八点是上班交通高峰容易堵车。"
    ),
    Exercise(
        id = "u275_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "站在山峰顶上俯瞰云海景色非常壮观",
        targetPinyin = "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān",
        targetTranslation = "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
        sentenceWithBlank = "____ 山峰 顶上 俯瞰 云海 景色 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("站在:Zhànzài", "壮观:zhuàngguān", "云海:yúnhǎi", "顶上:dǐngshàng"),
        correctAnswer = "站在,壮观",
        audioToSpeak = "站在山峰顶上俯瞰云海景色非常壮观。"
    ),
    Exercise(
        id = "u275_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高峰",
        targetPinyin = "gāofēng",
        targetTranslation = "puncak / jam sibuk",
        correctAnswer = "puncak / jam sibuk",
        audioToSpeak = "高峰",
        pictureOptions = listOf(
            PictureOption("u275_s2_p1_p1_1", "puncak / jam sibuk", "", R.drawable.art_city_village, true),
            PictureOption("u275_s2_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u275_s2_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u275_s2_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u275_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山峰",
        targetPinyin = "shānfēng",
        targetTranslation = "puncak gunung",
        correctAnswer = "puncak gunung",
        audioToSpeak = "山峰",
        pictureOptions = listOf(
            PictureOption("u275_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u275_s2_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u275_s2_p1_p2_1", "puncak gunung", "", R.drawable.art_city_village, true),
            PictureOption("u275_s2_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u275_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s2_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u275_s2_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u275_s2_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u275_s2_p1_q3_pc1_opt4", "menguasai dengan mahir", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u275_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s2_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u275_s2_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u275_s2_p1_q3_pc2_opt4", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s2_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u275_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s2_p1_q3_1", "高峰", "gāofēng", "puncak / jam sibuk"),
            MatchPairItem("u275_s2_p1_q3_2", "山峰", "shānfēng", "puncak gunung"),
            MatchPairItem("u275_s2_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s2_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puncak / jam sibuk",
        sentenceWithBlank = "高峰 (________)",
        targetHanzi = "高峰",
        targetPinyin = "gāofēng",
        correctAnswer = "gaofeng",
        keyboardKeys = listOf("g", "a", "o", "f", "e", "n", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "高峰"
    ),
    Exercise(
        id = "u275_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puncak gunung",
        sentenceWithBlank = "山峰 (________)",
        targetHanzi = "山峰",
        targetPinyin = "shānfēng",
        correctAnswer = "shanfeng",
        keyboardKeys = listOf("s", "h", "a", "n", "f", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "山峰"
    ),
    Exercise(
        id = "u275_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 八点 是 上班 交通 高峰 容易 堵车",
        targetPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        targetTranslation = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        options = listOf(
            "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        audioToSpeak = "早上八点是上班交通高峰容易堵车。"
    ),
    Exercise(
        id = "u275_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站在 山峰 顶上 俯瞰 云海 景色 非常 壮观",
        targetPinyin = "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān",
        targetTranslation = "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
        options = listOf(
            "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
        audioToSpeak = "站在山峰顶上俯瞰云海景色非常壮观。"
    ),
    Exercise(
        id = "u275_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早上 八点 是 上班 交通 高峰 容易 堵车",
        targetPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        targetTranslation = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        sentenceWithBlank = "Arti dari 「高峰」 adalah ________.",
        options = listOf("puncak", "konsisten", "menguasai dengan mahir", "tingkatan"),
        correctAnswer = "puncak",
        audioToSpeak = "早上八点是上班交通高峰容易堵车。"
    ),
    Exercise(
        id = "u275_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.",
        targetHanzi = "早上 八点 是 上班 交通 高峰 容易 堵车",
        targetPinyin = "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē",
        wordChips = listOf("容易:róngyì", "八点:bādiǎn", "堵车:dǔchē", "高峰:gāofēng", "早上:Zǎoshang", "交通:jiāotōng", "是:shì", "上班:shàngbān"),
        correctAnswer = "早上,八点,是,上班,交通,高峰,容易,堵车",
        illustrationRes = 0,
        audioToSpeak = "早上八点是上班交通高峰容易堵车。"
    ),
    Exercise(
        id = "u275_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berdiri di puncak gunung memandang lautan awan, pemandangannya megah.",
        targetHanzi = "站在 山峰 顶上 俯瞰 云海 景色 非常 壮观",
        targetPinyin = "Zhànzài shānfēng dǐngshàng fǔkàn yúnhǎi jǐngsè fēicháng zhuàngguān",
        wordChips = listOf("云海:yúnhǎi", "顶上:dǐngshàng", "俯瞰:fǔkàn", "景色:jǐngsè", "壮观:zhuàngguān", "站在:Zhànzài", "山峰:shānfēng", "非常:fēicháng"),
        correctAnswer = "站在,山峰,顶上,俯瞰,云海,景色,非常,壮观",
        audioToSpeak = "站在山峰顶上俯瞰云海景色非常壮观。"
    )
)

val bab275Stage2Part2Exercises = listOf(
    Exercise(
        id = "u275_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山峰",
        targetPinyin = "shānfēng",
        targetTranslation = "puncak gunung",
        correctAnswer = "puncak gunung",
        audioToSpeak = "山峰",
        pictureOptions = listOf(
            PictureOption("u275_s2_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u275_s2_p2_p1_1", "puncak gunung", "", R.drawable.art_city_village, true),
            PictureOption("u275_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u275_s2_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u275_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终点",
        targetPinyin = "zhōngdiǎn",
        targetTranslation = "titik akhir / garis finis",
        correctAnswer = "titik akhir / garis finis",
        audioToSpeak = "终点",
        pictureOptions = listOf(
            PictureOption("u275_s2_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u275_s2_p2_p2_1", "titik akhir / garis finis", "", R.drawable.art_target_goal, true),
            PictureOption("u275_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u275_s2_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u275_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s2_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u275_s2_p2_q3_pc1_opt3", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s2_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u275_s2_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u275_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s2_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u275_s2_p2_q3_pc2_opt4", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s2_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u275_s2_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u275_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s2_p2_q3_1", "山峰", "shānfēng", "puncak gunung"),
            MatchPairItem("u275_s2_p2_q3_2", "终点", "zhōngdiǎn", "titik akhir / garis finis"),
            MatchPairItem("u275_s2_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s2_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puncak gunung",
        sentenceWithBlank = "山峰 (________)",
        targetHanzi = "山峰",
        targetPinyin = "shānfēng",
        correctAnswer = "shanfeng",
        keyboardKeys = listOf("s", "h", "a", "n", "f", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "山峰"
    ),
    Exercise(
        id = "u275_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "titik akhir / garis finis",
        sentenceWithBlank = "终点 (________)",
        targetHanzi = "终点",
        targetPinyin = "zhōngdiǎn",
        correctAnswer = "zhongdian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "i", "a", "e", "u", "b", "j"),
        audioToSpeak = "终点"
    ),
    Exercise(
        id = "u275_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 跑完 最后 一公里 我 终于 冲过 终点",
        targetPinyin = "Jiānchí pǎowán zuìhòu yìgōnglǐ wǒ zhōngyú chōngguò zhōngdiǎn",
        targetTranslation = "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis.",
        options = listOf(
            "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis.",
        audioToSpeak = "坚持跑完最后一公里我终于冲过终点。"
    ),
    Exercise(
        id = "u275_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学完 本书 不是 终点 而是 精通 中文 新起点",
        targetPinyin = "Xuéwán běnshū búshì zhōngdiǎn érshì jīngtōng Zhōngwén xīnqǐdiǎn",
        targetTranslation = "Menyelesaikan buku ini bukan akhir, melainkan awal baru mahir Mandarin.",
        options = listOf(
            "Menyelesaikan buku ini bukan akhir, melainkan awal baru mahir Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyelesaikan buku ini bukan akhir, melainkan awal baru mahir Mandarin.",
        audioToSpeak = "学完本书不是终点而是精通中文新起点。"
    ),
    Exercise(
        id = "u275_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 跑完 最后 一公里 我 终于 冲过 终点",
        targetPinyin = "Jiānchí pǎowán zuìhòu yìgōnglǐ wǒ zhōngyú chōngguò zhōngdiǎn",
        targetTranslation = "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis.",
        sentenceWithBlank = "Arti dari 「山峰」 adalah ________.",
        options = listOf("puncak gunung", "konsisten", "menguasai dengan mahir", "tingkatan"),
        correctAnswer = "puncak gunung",
        audioToSpeak = "坚持跑完最后一公里我终于冲过终点。"
    ),
    Exercise(
        id = "u275_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bertahan berlari satu kilometer terakhir, saya akhirnya melewati garis finis.",
        targetHanzi = "坚持 跑完 最后 一公里 我 终于 冲过 终点",
        targetPinyin = "Jiānchí pǎowán zuìhòu yìgōnglǐ wǒ zhōngyú chōngguò zhōngdiǎn",
        wordChips = listOf("一公里:yìgōnglǐ", "坚持:Jiānchí", "终点:zhōngdiǎn", "最后:zuìhòu", "冲过:chōngguò", "跑完:pǎowán", "终于:zhōngyú", "我:wǒ"),
        correctAnswer = "坚持,跑完,最后,一公里,我,终于,冲过,终点",
        illustrationRes = 0,
        audioToSpeak = "坚持跑完最后一公里我终于冲过终点。"
    ),
    Exercise(
        id = "u275_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menyelesaikan buku ini bukan akhir, melainkan awal baru mahir Mandarin.",
        targetHanzi = "学完 本书 不是 终点 而是 精通 中文 新起点",
        targetPinyin = "Xuéwán běnshū búshì zhōngdiǎn érshì jīngtōng Zhōngwén xīnqǐdiǎn",
        wordChips = listOf("本书:běnshū", "学完:Xuéwán", "而是:érshì", "不是:búshì", "终点:zhōngdiǎn", "中文:Zhōngwén", "新起点:xīnqǐdiǎn", "精通:jīngtōng"),
        correctAnswer = "学完,本书,不是,终点,而是,精通,中文,新起点",
        audioToSpeak = "学完本书不是终点而是精通中文新起点。"
    )
)
