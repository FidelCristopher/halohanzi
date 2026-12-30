package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 2: Pejabat, Pemerintahan & PBB
 * Kosakata: 官 (guān), 官员 (guānyuán), 联合国 (Liánhéguó)
 */

val bab248Stage2Part1Exercises = listOf(
    Exercise(
        id = "u248_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "各地官员来到这里交流城市建设经验",
        targetPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        targetTranslation = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        dialogueSpeakerText = "联合国总部位于美国纽约市",
        dialogueSpeakerPinyin = "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("城市:chéngshì", "经验:jīngyàn", "交流:jiāoliú", "建设:jiànshè", "这里:zhèlǐ", "各地:Gèdì", "来到:láidào", "官员:guānyuán"),
        correctAnswer = "各地,官员,来到,这里,交流,城市,建设,经验",
        audioToSpeak = "各地官员来到这里交流城市建设经验。"
    ),
    Exercise(
        id = "u248_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "联合国总部位于美国纽约市",
        targetPinyin = "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì",
        targetTranslation = "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
        dialogueSpeakerText = "各地官员来到这里交流城市建设经验",
        dialogueSpeakerPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("联合国:Liánhéguó", "纽约市:Niǔyuēshì", "位于:wèiyú", "总部:zǒngbù", "美国:Měiguó"),
        correctAnswer = "联合国,总部,位于,美国,纽约市",
        audioToSpeak = "联合国总部位于美国纽约市。"
    ),
    Exercise(
        id = "u248_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "各地官员来到这里交流城市建设经验",
        targetPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        targetTranslation = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        sentenceWithBlank = "____ 官员 来到 这里 交流 城市 建设 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("各地:Gèdì", "经验:jīngyàn", "城市:chéngshì", "交流:jiāoliú"),
        correctAnswer = "各地,经验",
        audioToSpeak = "各地官员来到这里交流城市建设经验。"
    ),
    Exercise(
        id = "u248_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "联合国总部位于美国纽约市",
        targetPinyin = "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì",
        targetTranslation = "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
        sentenceWithBlank = "____ 总部 位于 美国 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("联合国:Liánhéguó", "纽约市:Niǔyuēshì", "位于:wèiyú", "总部:zǒngbù"),
        correctAnswer = "联合国,纽约市",
        audioToSpeak = "联合国总部位于美国纽约市。"
    ),
    Exercise(
        id = "u248_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官",
        targetPinyin = "guān",
        targetTranslation = "pejabat",
        correctAnswer = "pejabat",
        audioToSpeak = "官",
        pictureOptions = listOf(
            PictureOption("u248_s2_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u248_s2_p1_p1_1", "pejabat", "", R.drawable.art_work_gentleman, true),
            PictureOption("u248_s2_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u248_s2_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u248_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官员",
        targetPinyin = "guānyuán",
        targetTranslation = "pejabat pemerintah",
        correctAnswer = "pejabat pemerintah",
        audioToSpeak = "官员",
        pictureOptions = listOf(
            PictureOption("u248_s2_p1_p2_1", "pejabat pemerintah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u248_s2_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s2_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s2_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s2_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u248_s2_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u248_s2_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u248_s2_p1_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s2_p1_q3_pc2_opt3", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s2_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u248_s2_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u248_s2_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u248_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s2_p1_q3_1", "官", "guān", "pejabat"),
            MatchPairItem("u248_s2_p1_q3_2", "官员", "guānyuán", "pejabat pemerintah"),
            MatchPairItem("u248_s2_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s2_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pejabat",
        sentenceWithBlank = "官 (________)",
        targetHanzi = "官",
        targetPinyin = "guān",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "官"
    ),
    Exercise(
        id = "u248_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pejabat pemerintah",
        sentenceWithBlank = "官员 (________)",
        targetHanzi = "官员",
        targetPinyin = "guānyuán",
        correctAnswer = "guanyuan",
        keyboardKeys = listOf("g", "u", "a", "n", "y", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "官员"
    ),
    Exercise(
        id = "u248_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "各地 官员 来到 这里 交流 城市 建设 经验",
        targetPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        targetTranslation = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        options = listOf(
            "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        audioToSpeak = "各地官员来到这里交流城市建设经验。"
    ),
    Exercise(
        id = "u248_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "联合国 总部 位于 美国 纽约市",
        targetPinyin = "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì",
        targetTranslation = "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
        options = listOf(
            "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
        audioToSpeak = "联合国总部位于美国纽约市。"
    ),
    Exercise(
        id = "u248_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "各地 官员 来到 这里 交流 城市 建设 经验",
        targetPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        targetTranslation = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        sentenceWithBlank = "________ dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        options = listOf("pejabat", "kebijakan", "mekanisme", "resmi (pemerintah"),
        correctAnswer = "pejabat",
        audioToSpeak = "各地官员来到这里交流城市建设经验。"
    ),
    Exercise(
        id = "u248_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.",
        targetHanzi = "各地 官员 来到 这里 交流 城市 建设 经验",
        targetPinyin = "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn",
        wordChips = listOf("城市:chéngshì", "经验:jīngyàn", "交流:jiāoliú", "建设:jiànshè", "这里:zhèlǐ", "各地:Gèdì", "来到:láidào", "官员:guānyuán"),
        correctAnswer = "各地,官员,来到,这里,交流,城市,建设,经验",
        illustrationRes = 0,
        audioToSpeak = "各地官员来到这里交流城市建设经验。"
    ),
    Exercise(
        id = "u248_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Markas besar Perserikatan Bangsa-Bangsa terletak di kota New York.",
        targetHanzi = "联合国 总部 位于 美国 纽约市",
        targetPinyin = "Liánhéguó zǒngbù wèiyú Měiguó Niǔyuēshì",
        wordChips = listOf("联合国:Liánhéguó", "纽约市:Niǔyuēshì", "位于:wèiyú", "总部:zǒngbù", "美国:Měiguó"),
        correctAnswer = "联合国,总部,位于,美国,纽约市",
        audioToSpeak = "联合国总部位于美国纽约市。"
    )
)

val bab248Stage2Part2Exercises = listOf(
    Exercise(
        id = "u248_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官员",
        targetPinyin = "guānyuán",
        targetTranslation = "pejabat pemerintah",
        correctAnswer = "pejabat pemerintah",
        audioToSpeak = "官员",
        pictureOptions = listOf(
            PictureOption("u248_s2_p2_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s2_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s2_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u248_s2_p2_p1_1", "pejabat pemerintah", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u248_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联合国",
        targetPinyin = "Liánhéguó",
        targetTranslation = "Perserikatan Bangsa-Bangsa",
        correctAnswer = "Perserikatan Bangsa-Bangsa",
        audioToSpeak = "联合国",
        pictureOptions = listOf(
            PictureOption("u248_s2_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u248_s2_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u248_s2_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u248_s2_p2_p2_1", "Perserikatan Bangsa-Bangsa", "", R.drawable.art_biz_merger, true)
        )
    ),
    Exercise(
        id = "u248_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s2_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u248_s2_p2_q3_pc1_opt1", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s2_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u248_s2_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u248_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s2_p2_q3_pc2_opt2", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s2_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u248_s2_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u248_s2_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u248_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s2_p2_q3_1", "官员", "guānyuán", "pejabat pemerintah"),
            MatchPairItem("u248_s2_p2_q3_2", "联合国", "Liánhéguó", "Perserikatan Bangsa-Bangsa"),
            MatchPairItem("u248_s2_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s2_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pejabat pemerintah",
        sentenceWithBlank = "官员 (________)",
        targetHanzi = "官员",
        targetPinyin = "guānyuán",
        correctAnswer = "guanyuan",
        keyboardKeys = listOf("g", "u", "a", "n", "y", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "官员"
    ),
    Exercise(
        id = "u248_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perserikatan Bangsa-Bangsa",
        sentenceWithBlank = "联合国 (________)",
        targetHanzi = "联合国",
        targetPinyin = "Liánhéguó",
        correctAnswer = "lianheguo",
        keyboardKeys = listOf("l", "i", "a", "n", "h", "e", "g", "u", "o", "b", "d", "j"),
        audioToSpeak = "联合国"
    ),
    Exercise(
        id = "u248_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他担任 了这次 公益 活动 的 形象 推广 官",
        targetPinyin = "Tādānrèn lezhècì gōngyì huódòng de xíngxiàng tuīguǎng guān",
        targetTranslation = "Dia menjabat sebagai duta promosi acara sosial kali ini.",
        options = listOf(
            "Dia menjabat sebagai duta promosi acara sosial kali ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia menjabat sebagai duta promosi acara sosial kali ini.",
        audioToSpeak = "他担任了这次公益活动的形象推广官。"
    ),
    Exercise(
        id = "u248_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中文 是 联合国 的 六种 官方 语言 之一",
        targetPinyin = "Zhōngwén shì Liánhéguó de liùzhǒng guānfāng yǔyán zhīyī",
        targetTranslation = "Bahasa Mandarin adalah salah satu dari enam bahasa resmi PBB.",
        options = listOf(
            "Bahasa Mandarin adalah salah satu dari enam bahasa resmi PBB.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa Mandarin adalah salah satu dari enam bahasa resmi PBB.",
        audioToSpeak = "中文是联合国的六种官方语言之一。"
    ),
    Exercise(
        id = "u248_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他担任 了这次 公益 活动 的 形象 推广 官",
        targetPinyin = "Tādānrèn lezhècì gōngyì huódòng de xíngxiàng tuīguǎng guān",
        targetTranslation = "Dia menjabat sebagai duta promosi acara sosial kali ini.",
        sentenceWithBlank = "Arti dari 「官员」 adalah ________.",
        options = listOf("pejabat pemerintah", "resmi (pemerintah", "kebijakan", "mekanisme"),
        correctAnswer = "pejabat pemerintah",
        audioToSpeak = "他担任了这次公益活动的形象推广官。"
    ),
    Exercise(
        id = "u248_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menjabat sebagai duta promosi acara sosial kali ini.",
        targetHanzi = "他担任 了这次 公益 活动 的 形象 推广 官",
        targetPinyin = "Tādānrèn lezhècì gōngyì huódòng de xíngxiàng tuīguǎng guān",
        wordChips = listOf("了这次:lezhècì", "的:de", "形象:xíngxiàng", "公益:gōngyì", "活动:huódòng", "他担任:Tādānrèn", "官:guān", "推广:tuīguǎng"),
        correctAnswer = "他担任,了这次,公益,活动,的,形象,推广,官",
        illustrationRes = 0,
        audioToSpeak = "他担任了这次公益活动的形象推广官。"
    ),
    Exercise(
        id = "u248_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bahasa Mandarin adalah salah satu dari enam bahasa resmi PBB.",
        targetHanzi = "中文 是 联合国 的 六种 官方 语言 之一",
        targetPinyin = "Zhōngwén shì Liánhéguó de liùzhǒng guānfāng yǔyán zhīyī",
        wordChips = listOf("联合国:Liánhéguó", "是:shì", "的:de", "六种:liùzhǒng", "语言:yǔyán", "之一:zhīyī", "中文:Zhōngwén", "官方:guānfāng"),
        correctAnswer = "中文,是,联合国,的,六种,官方,语言,之一",
        audioToSpeak = "中文是联合国的六种官方语言之一。"
    )
)
