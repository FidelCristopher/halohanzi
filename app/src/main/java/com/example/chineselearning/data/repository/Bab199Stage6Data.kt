package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage6Part1Exercises = listOf(
    Exercise(
        id = "u199_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长途客车每半小时发一班",
        targetPinyin = "Chángtú kèchē měi bàn xiǎoshí fā yì bān",
        targetTranslation = "Bus antar kota berangkat setiap setengah jam.",
        dialogueSpeakerText = "我们打算坐轮船去对面的海岛",
        dialogueSpeakerPinyin = "Wǒmen dǎsuàn zuò lúnchuán qù duìmiàn de hǎidǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("长途:Chángtú", "一:yì", "每:měi", "小时:xiǎoshí", "发:fā", "半:bàn", "班:bān", "客车:kèchē"),
        correctAnswer = "长途,客车,每,半,小时,发,一,班",
        audioToSpeak = "长途客车每半小时发一班"
    ),
    Exercise(
        id = "u199_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们打算坐轮船去对面的海岛",
        targetPinyin = "Wǒmen dǎsuàn zuò lúnchuán qù duìmiàn de hǎidǎo",
        targetTranslation = "Kami berencana naik kapal laut ke pulau di seberang.",
        dialogueSpeakerText = "长途客车每半小时发一班",
        dialogueSpeakerPinyin = "Chángtú kèchē měi bàn xiǎoshí fā yì bān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("轮船:lúnchuán", "海岛:hǎidǎo", "去:qù", "坐:zuò", "的:de", "我们:Wǒmen", "打算:dǎsuàn", "对面:duìmiàn"),
        correctAnswer = "我们,打算,坐,轮船,去,对面,的,海岛",
        audioToSpeak = "我们打算坐轮船去对面的海岛"
    ),
    Exercise(
        id = "u199_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长途客车每半小时发一班",
        targetPinyin = "Chángtú kèchē měi bàn xiǎoshí fā yì bān",
        targetTranslation = "Bus antar kota berangkat setiap setengah jam.",
        sentenceWithBlank = "____ 客车 每 半 小时 发 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长途:Chángtú", "班:bān", "一:yì", "每:měi"),
        correctAnswer = "长途,班",
        audioToSpeak = "长途客车每半小时发一班"
    ),
    Exercise(
        id = "u199_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们打算坐轮船去对面的海岛",
        targetPinyin = "Wǒmen dǎsuàn zuò lúnchuán qù duìmiàn de hǎidǎo",
        targetTranslation = "Kami berencana naik kapal laut ke pulau di seberang.",
        sentenceWithBlank = "____ 打算 坐 轮船 去 对面 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "海岛:hǎidǎo", "轮船:lúnchuán", "去:qù"),
        correctAnswer = "我们,海岛",
        audioToSpeak = "我们打算坐轮船去对面的海岛"
    ),
    Exercise(
        id = "u199_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客车",
        targetPinyin = "kèchē",
        targetTranslation = "bus penumpang",
        correctAnswer = "bus penumpang",
        audioToSpeak = "客车",
        pictureOptions = listOf(
            PictureOption("u199_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u199_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u199_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s6_p1_opt1_1", "bus penumpang", "", R.drawable.art_trans_train, true)
        )
    ),

    Exercise(
        id = "u199_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮船",
        targetPinyin = "lúnchuán",
        targetTranslation = "kapal laut",
        correctAnswer = "kapal laut",
        audioToSpeak = "轮船",
        pictureOptions = listOf(
            PictureOption("u199_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s6_p1_opt2_1", "kapal laut", "", R.drawable.art_trans_train, true),
            PictureOption("u199_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u199_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待",
        targetPinyin = "dài",
        targetTranslation = "tinggal sebentar",
        correctAnswer = "tinggal sebentar",
        audioToSpeak = "待",
        pictureOptions = listOf(
            PictureOption("u199_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s6_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u199_s6_p1_q3_pc1_opt4", "tinggal sebentar", "", R.drawable.art_tour_hotel, true),
            PictureOption("u199_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u199_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s6_p1_m3_1", "客车", "kèchē", "bus penumpang"),
            MatchPairItem("u199_s6_p1_m3_2", "轮船", "lúnchuán", "kapal laut"),
            MatchPairItem("u199_s6_p1_m3_3", "待", "dài", "tinggal sebentar")
        )
    ),

    Exercise(
        id = "u199_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bus penumpang",
        sentenceWithBlank = "客车 (________)",
        targetHanzi = "客车",
        targetPinyin = "kèchē",
        correctAnswer = "keche",
        keyboardKeys = listOf("k", "e", "c", "h", "a", "i", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "客车"
    ),

    Exercise(
        id = "u199_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal laut",
        sentenceWithBlank = "轮船 (________)",
        targetHanzi = "轮船",
        targetPinyin = "lúnchuán",
        correctAnswer = "lunchuan",
        keyboardKeys = listOf("l", "u", "n", "c", "h", "a", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "轮船"
    ),

    Exercise(
        id = "u199_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长途 客车 每 半 小时 发 一 班",
        targetPinyin = "Chángtú kèchē měi bàn xiǎoshí fā yì bān",
        targetTranslation = "Bus antar kota berangkat setiap setengah jam.",
        correctAnswer = "Bus antar kota berangkat setiap setengah jam.",
        audioToSpeak = "长途客车每半小时发一班",
        options = listOf(
            "Bus antar kota berangkat setiap setengah jam.",
            "Orang kuat sejati terus melampaui dirinya sendiri.",
            "Perusahaan merekrut seorang konsultan hukum profesional.",
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?"
        )
    ),

    Exercise(
        id = "u199_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 打算 坐 轮船 去 对面 的 海岛",
        targetPinyin = "Wǒmen dǎsuàn zuò lúnchuán qù duìmiàn de hǎidǎo",
        targetTranslation = "Kami berencana naik kapal laut ke pulau di seberang.",
        correctAnswer = "Kami berencana naik kapal laut ke pulau di seberang.",
        illustrationRes = 0,
        audioToSpeak = "我们打算坐轮船去对面的海岛",
        options = listOf(
            "Kami berencana naik kapal laut ke pulau di seberang.",
            "Bus antar kota berangkat setiap setengah jam.",
            "Kamu tunggu di sini sebentar, saya segera kembali.",
            "Dia memperlakukan orang dengan tulus dan sangat disukai."
        )
    ),

    Exercise(
        id = "u199_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bus antar kota berangkat setiap setengah jam.",
        targetHanzi = "长途 客车 每 半 小时 发 一 班",
        targetPinyin = "Chángtú kèchē měi bàn xiǎoshí fā yì bān",
        wordChips = listOf("长途:Chángtú", "一:yì", "每:měi", "小时:xiǎoshí", "发:fā", "半:bàn", "班:bān", "客车:kèchē"),
        correctAnswer = "长途,客车,每,半,小时,发,一,班",
        illustrationRes = 0,
        audioToSpeak = "长途客车每半小时发一班"
    ),

    Exercise(
        id = "u199_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berencana naik kapal laut ke pulau di seberang.",
        targetHanzi = "我们 打算 坐 轮船 去 对面 的 海岛",
        targetPinyin = "Wǒmen dǎsuàn zuò lúnchuán qù duìmiàn de hǎidǎo",
        wordChips = listOf("轮船:lúnchuán", "海岛:hǎidǎo", "去:qù", "坐:zuò", "的:de", "我们:Wǒmen", "打算:dǎsuàn", "对面:duìmiàn"),
        correctAnswer = "我们,打算,坐,轮船,去,对面,的,海岛",
        audioToSpeak = "我们打算坐轮船去对面的海岛"
    )
)

val bab199Stage6Part2Exercises = listOf(
    Exercise(
        id = "u199_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轮船",
        targetPinyin = "lúnchuán",
        targetTranslation = "kapal laut",
        correctAnswer = "kapal laut",
        audioToSpeak = "轮船",
        pictureOptions = listOf(
            PictureOption("u199_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u199_s6_p2_opt1_1", "kapal laut", "", R.drawable.art_trans_train, true),
            PictureOption("u199_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u199_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u199_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待",
        targetPinyin = "dài",
        targetTranslation = "tinggal sebentar",
        correctAnswer = "tinggal sebentar",
        audioToSpeak = "待",
        pictureOptions = listOf(
            PictureOption("u199_s6_p2_opt2_1", "tinggal sebentar", "", R.drawable.art_tour_hotel, true),
            PictureOption("u199_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u199_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u199_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u199_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客车",
        targetPinyin = "kèchē",
        targetTranslation = "bus penumpang",
        correctAnswer = "bus penumpang",
        audioToSpeak = "客车",
        pictureOptions = listOf(
            PictureOption("u199_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s6_p2_q3_pc1_opt4", "bus penumpang", "", R.drawable.art_trans_train, true),
            PictureOption("u199_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u199_s6_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u199_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s6_p2_m3_1", "客车", "kèchē", "bus penumpang"),
            MatchPairItem("u199_s6_p2_m3_2", "轮船", "lúnchuán", "kapal laut"),
            MatchPairItem("u199_s6_p2_m3_3", "待", "dài", "tinggal sebentar")
        )
    ),

    Exercise(
        id = "u199_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal laut",
        sentenceWithBlank = "轮船 (________)",
        targetHanzi = "轮船",
        targetPinyin = "lúnchuán",
        correctAnswer = "lunchuan",
        keyboardKeys = listOf("l", "u", "n", "c", "h", "a", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "轮船"
    ),

    Exercise(
        id = "u199_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggal sebentar",
        sentenceWithBlank = "待 (________)",
        targetHanzi = "待",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "待"
    ),

    Exercise(
        id = "u199_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 在 这儿 待 一会儿 我 马上 回来",
        targetPinyin = "Nǐ zài zhèr dài yíhuìr wǒ mǎshàng huílái",
        targetTranslation = "Kamu tunggu di sini sebentar, saya segera kembali.",
        correctAnswer = "Kamu tunggu di sini sebentar, saya segera kembali.",
        audioToSpeak = "你在这儿待一会儿我马上回来",
        options = listOf(
            "Kamu tunggu di sini sebentar, saya segera kembali.",
            "Perusahaan merekrut seorang konsultan hukum profesional.",
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu."
        )
    ),

    Exercise(
        id = "u199_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 待 人 真诚 很 受 大家 欢迎",
        targetPinyin = "Tā dài rén zhēnchéng hěn shòu dàjiā huānyíng",
        targetTranslation = "Dia memperlakukan orang dengan tulus dan sangat disukai.",
        correctAnswer = "Dia memperlakukan orang dengan tulus dan sangat disukai.",
        illustrationRes = 0,
        audioToSpeak = "他待人真诚很受大家欢迎",
        options = listOf(
            "Dia memperlakukan orang dengan tulus dan sangat disukai.",
            "Kami berencana naik kapal laut ke pulau di seberang.",
            "Kamu tunggu di sini sebentar, saya segera kembali.",
            "Esai ini menggambarkan musim gugur kampung halaman dengan halus."
        )
    ),

    Exercise(
        id = "u199_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tunggu di sini sebentar, saya segera kembali.",
        targetHanzi = "你 在 这儿 待 一会儿 我 马上 回来",
        targetPinyin = "Nǐ zài zhèr dài yíhuìr wǒ mǎshàng huílái",
        wordChips = listOf("在:zài", "你:Nǐ", "待:dài", "这儿:zhèr", "一会儿:yíhuìr", "回来:huílái", "马上:mǎshàng", "我:wǒ"),
        correctAnswer = "你,在,这儿,待,一会儿,我,马上,回来",
        illustrationRes = 0,
        audioToSpeak = "你在这儿待一会儿我马上回来"
    ),

    Exercise(
        id = "u199_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memperlakukan orang dengan tulus dan sangat disukai.",
        targetHanzi = "他 待 人 真诚 很 受 大家 欢迎",
        targetPinyin = "Tā dài rén zhēnchéng hěn shòu dàjiā huānyíng",
        wordChips = listOf("受:shòu", "待:dài", "很:hěn", "人:rén", "大家:dàjiā", "欢迎:huānyíng", "他:Tā", "真诚:zhēnchéng"),
        correctAnswer = "他,待,人,真诚,很,受,大家,欢迎",
        audioToSpeak = "他待人真诚很受大家欢迎"
    )
)
