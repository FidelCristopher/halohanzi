package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 6: Tinggi & Panjang
 * Kosakata: 高 (gāo), 长 (cháng)
 */

val bab18Stage6Part1Exercises = listOf(
    Exercise(
        id = "u18_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座山非常高",
        targetPinyin = "Zhè zuò shān fēicháng gāo",
        targetTranslation = "Gunung ini sangat tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "山:shān", "这:Zhè", "座:zuò", "高:gāo"),
        correctAnswer = "这,座,山,非常,高",
        audioToSpeak = "这座山非常高。"
    ),
    Exercise(
        id = "u18_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐的头发很长",
        targetPinyin = "Jiějie de tóufa hěn cháng",
        targetTranslation = "Rambut kakak perempuan sangat panjang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("姐姐:Jiějie", "很:hěn", "长:cháng", "的:de", "头发:tóufa"),
        correctAnswer = "姐姐,的,头发,很,长",
        audioToSpeak = "姐姐的头发很长。"
    ),
    Exercise(
        id = "u18_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座山非常高",
        targetPinyin = "Zhè zuò shān fēicháng gāo",
        targetTranslation = "Gunung ini sangat tinggi.",
        sentenceWithBlank = "____ 座 山 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "高:gāo", "非常:fēicháng", "山:shān"),
        correctAnswer = "这,高",
        audioToSpeak = "这座山非常高。"
    ),
    Exercise(
        id = "u18_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐的头发很长",
        targetPinyin = "Jiějie de tóufa hěn cháng",
        targetTranslation = "Rambut kakak perempuan sangat panjang.",
        sentenceWithBlank = "____ 的 头发 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "长:cháng", "很:hěn", "的:de"),
        correctAnswer = "姐姐,长",
        audioToSpeak = "姐姐的头发很长。"
    ),
    Exercise(
        id = "u18_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高",
        targetPinyin = "gāo",
        targetTranslation = "tinggi",
        correctAnswer = "tinggi",
        audioToSpeak = "高",
        pictureOptions = listOf(
            PictureOption("u18_s6_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s6_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u18_s6_p1_p1_1", "tinggi", "", R.drawable.art_pos_up, true),
            PictureOption("u18_s6_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u18_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "cháng",
        targetTranslation = "panjang",
        correctAnswer = "panjang",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u18_s6_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s6_p1_p2_1", "panjang", "", R.drawable.art_tour_travel, true),
            PictureOption("u18_s6_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s6_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u18_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u18_s6_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s6_p1_q3_pc1_opt4", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s6_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u18_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s6_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u18_s6_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s6_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s6_p1_q3_pc2_opt1", "warna merah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s6_p1_q3_1", "高", "gāo", "tinggi"),
            MatchPairItem("u18_s6_p1_q3_2", "长", "cháng", "panjang"),
            MatchPairItem("u18_s6_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s6_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi",
        sentenceWithBlank = "高 (________)",
        targetHanzi = "高",
        targetPinyin = "gāo",
        correctAnswer = "gao",
        keyboardKeys = listOf("g", "a", "o", "e", "i", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "高"
    ),
    Exercise(
        id = "u18_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panjang",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "长"
    ),
    Exercise(
        id = "u18_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 山 非常 高",
        targetPinyin = "Zhè zuò shān fēicháng gāo",
        targetTranslation = "Gunung ini sangat tinggi.",
        options = listOf(
            "Gunung ini sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gunung ini sangat tinggi.",
        audioToSpeak = "这座山非常高。"
    ),
    Exercise(
        id = "u18_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 的 头发 很 长",
        targetPinyin = "Jiějie de tóufa hěn cháng",
        targetTranslation = "Rambut kakak perempuan sangat panjang.",
        options = listOf(
            "Rambut kakak perempuan sangat panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rambut kakak perempuan sangat panjang.",
        audioToSpeak = "姐姐的头发很长。"
    ),
    Exercise(
        id = "u18_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 座 山 非常 高",
        targetPinyin = "Zhè zuò shān fēicháng gāo",
        targetTranslation = "Gunung ini sangat tinggi.",
        sentenceWithBlank = "Gunung ini sangat ________.",
        options = listOf("warna putih", "tinggi", "warna merah", "warna"),
        correctAnswer = "tinggi",
        audioToSpeak = "这座山非常高。"
    ),
    Exercise(
        id = "u18_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gunung ini sangat tinggi.",
        targetHanzi = "这 座 山 非常 高",
        targetPinyin = "Zhè zuò shān fēicháng gāo",
        wordChips = listOf("非常:fēicháng", "山:shān", "这:Zhè", "座:zuò", "高:gāo"),
        correctAnswer = "这,座,山,非常,高",
        illustrationRes = 0,
        audioToSpeak = "这座山非常高。"
    ),
    Exercise(
        id = "u18_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rambut kakak perempuan sangat panjang.",
        targetHanzi = "姐姐 的 头发 很 长",
        targetPinyin = "Jiějie de tóufa hěn cháng",
        wordChips = listOf("姐姐:Jiějie", "很:hěn", "长:cháng", "的:de", "头发:tóufa"),
        correctAnswer = "姐姐,的,头发,很,长",
        audioToSpeak = "姐姐的头发很长。"
    )
)

val bab18Stage6Part2Exercises = listOf(
    Exercise(
        id = "u18_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高",
        targetPinyin = "gāo",
        targetTranslation = "tinggi",
        correctAnswer = "tinggi",
        audioToSpeak = "高",
        pictureOptions = listOf(
            PictureOption("u18_s6_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s6_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s6_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u18_s6_p2_p1_1", "tinggi", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u18_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "cháng",
        targetTranslation = "panjang",
        correctAnswer = "panjang",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u18_s6_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s6_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u18_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u18_s6_p2_p2_1", "panjang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u18_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u18_s6_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s6_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s6_p2_q3_pc1_opt1", "warna", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s6_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u18_s6_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s6_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u18_s6_p2_q3_pc2_opt3", "warna merah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s6_p2_q3_1", "高", "gāo", "tinggi"),
            MatchPairItem("u18_s6_p2_q3_2", "长", "cháng", "panjang"),
            MatchPairItem("u18_s6_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s6_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi",
        sentenceWithBlank = "高 (________)",
        targetHanzi = "高",
        targetPinyin = "gāo",
        correctAnswer = "gao",
        keyboardKeys = listOf("g", "a", "o", "e", "i", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "高"
    ),
    Exercise(
        id = "u18_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panjang",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "长"
    ),
    Exercise(
        id = "u18_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市中心 新建了 几座 很高 的 大楼",
        targetPinyin = "Shìzhōngxīn xīnjiànle jǐzuò hěngāo de dàlóu",
        targetTranslation = "Di pusat kota baru dibangun beberapa gedung sangat tinggi.",
        options = listOf(
            "Di pusat kota baru dibangun beberapa gedung sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pusat kota baru dibangun beberapa gedung sangat tinggi.",
        audioToSpeak = "市中心新建了几座很高的大楼。"
    ),
    Exercise(
        id = "u18_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 河很长 流过 好 几个 城市",
        targetPinyin = "Zhètiáo héhěncháng liúguò hǎo jǐgè chéngshì",
        targetTranslation = "Sungai ini sangat panjang, melintasi beberapa kota.",
        options = listOf(
            "Sungai ini sangat panjang, melintasi beberapa kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sungai ini sangat panjang, melintasi beberapa kota.",
        audioToSpeak = "这条河很长流过好几个城市。"
    ),
    Exercise(
        id = "u18_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "市中心 新建了 几座 很高 的 大楼",
        targetPinyin = "Shìzhōngxīn xīnjiànle jǐzuò hěngāo de dàlóu",
        targetTranslation = "Di pusat kota baru dibangun beberapa gedung sangat tinggi.",
        sentenceWithBlank = "Di pusat kota baru dibangun beberapa gedung sangat ________.",
        options = listOf("warna merah", "tinggi", "warna putih", "warna"),
        correctAnswer = "tinggi",
        audioToSpeak = "市中心新建了几座很高的大楼。"
    ),
    Exercise(
        id = "u18_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pusat kota baru dibangun beberapa gedung sangat tinggi.",
        targetHanzi = "市中心 新建了 几座 很高 的 大楼",
        targetPinyin = "Shìzhōngxīn xīnjiànle jǐzuò hěngāo de dàlóu",
        wordChips = listOf("几座:jǐzuò", "很高:hěngāo", "市中心:Shìzhōngxīn", "的:de", "新建了:xīnjiànle", "大楼:dàlóu"),
        correctAnswer = "市中心,新建了,几座,很高,的,大楼",
        illustrationRes = 0,
        audioToSpeak = "市中心新建了几座很高的大楼。"
    ),
    Exercise(
        id = "u18_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sungai ini sangat panjang, melintasi beberapa kota.",
        targetHanzi = "这条 河很长 流过 好 几个 城市",
        targetPinyin = "Zhètiáo héhěncháng liúguò hǎo jǐgè chéngshì",
        wordChips = listOf("城市:chéngshì", "流过:liúguò", "好:hǎo", "这条:Zhètiáo", "几个:jǐgè", "河很长:héhěncháng"),
        correctAnswer = "这条,河很长,流过,好,几个,城市",
        audioToSpeak = "这条河很长流过好几个城市。"
    )
)
