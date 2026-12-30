package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 4: Berfoto, Foto & Kamera
 * Kosakata: 照相 (zhàoxiàng), 照片 (zhàopiàn), 相机 (xiàngjī)
 */

val bab39Stage4Part1Exercises = listOf(
    Exercise(
        id = "u39_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在门口照相吧",
        targetPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        targetTranslation = "Yuk kita berfoto di depan pintu.",
        dialogueSpeakerText = "这张风景照片拍得真好",
        dialogueSpeakerPinyin = "Zhèzhāng fēngjǐng zhàopiàn pāide zhēnhǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "我们:Wǒmen", "照相:zhàoxiàng", "吧:ba", "门口:ménkǒu"),
        correctAnswer = "我们,在,门口,照相,吧",
        audioToSpeak = "我们在门口照相吧。"
    ),
    Exercise(
        id = "u39_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张风景照片拍得真好",
        targetPinyin = "Zhèzhāng fēngjǐng zhàopiàn pāide zhēnhǎo",
        targetTranslation = "Foto pemandangan ini hasilnya bagus sekali.",
        dialogueSpeakerText = "我们在门口照相吧",
        dialogueSpeakerPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这张:Zhèzhāng", "拍得:pāide", "真好:zhēnhǎo", "风景:fēngjǐng", "照片:zhàopiàn"),
        correctAnswer = "这张,风景,照片,拍得,真好",
        audioToSpeak = "这张风景照片拍得真好。"
    ),
    Exercise(
        id = "u39_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在门口照相吧",
        targetPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        targetTranslation = "Yuk kita berfoto di depan pintu.",
        sentenceWithBlank = "____ 在 门口 照相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧:ba", "在:zài", "照相:zhàoxiàng"),
        correctAnswer = "我们,吧",
        audioToSpeak = "我们在门口照相吧。"
    ),
    Exercise(
        id = "u39_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张风景照片拍得真好",
        targetPinyin = "Zhèzhāng fēngjǐng zhàopiàn pāide zhēnhǎo",
        targetTranslation = "Foto pemandangan ini hasilnya bagus sekali.",
        sentenceWithBlank = "____ 风景 照片 拍得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这张:Zhèzhāng", "真好:zhēnhǎo", "拍得:pāide", "风景:fēngjǐng"),
        correctAnswer = "这张,真好",
        audioToSpeak = "这张风景照片拍得真好。"
    ),
    Exercise(
        id = "u39_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        targetTranslation = "berfoto",
        correctAnswer = "berfoto",
        audioToSpeak = "照相",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u39_s4_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u39_s4_p1_p1_1", "berfoto", "", R.drawable.art_digi_camera, true),
            PictureOption("u39_s4_p1_p1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u39_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        targetTranslation = "foto",
        correctAnswer = "foto",
        audioToSpeak = "照片",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u39_s4_p1_p2_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u39_s4_p1_p2_3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u39_s4_p1_p2_1", "foto", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u39_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_q3_pc1_opt1", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u39_s4_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u39_s4_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u39_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u39_s4_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u39_s4_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s4_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u39_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p1_q3_1", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s4_p1_q3_2", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u39_s4_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s4_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berfoto",
        sentenceWithBlank = "照相 (________)",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        correctAnswer = "zhaoxiang",
        keyboardKeys = listOf("z", "h", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "照相"
    ),
    Exercise(
        id = "u39_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "foto",
        sentenceWithBlank = "照片 (________)",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        correctAnswer = "zhaopian",
        keyboardKeys = listOf("z", "h", "a", "o", "p", "i", "n", "e", "u", "b", "d", "g"),
        audioToSpeak = "照片"
    ),
    Exercise(
        id = "u39_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 门口 照相 吧",
        targetPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        targetTranslation = "Yuk kita berfoto di depan pintu.",
        options = listOf(
            "Yuk kita berfoto di depan pintu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Yuk kita berfoto di depan pintu.",
        audioToSpeak = "我们在门口照相吧。"
    ),
    Exercise(
        id = "u39_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 风景 照片 拍得 真好",
        targetPinyin = "Zhèzhāng fēngjǐng zhàopiàn pāide zhēnhǎo",
        targetTranslation = "Foto pemandangan ini hasilnya bagus sekali.",
        options = listOf(
            "Foto pemandangan ini hasilnya bagus sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Foto pemandangan ini hasilnya bagus sekali.",
        audioToSpeak = "这张风景照片拍得真好。"
    ),
    Exercise(
        id = "u39_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 在 门口 照相 吧",
        targetPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        targetTranslation = "Yuk kita berfoto di depan pintu.",
        sentenceWithBlank = "Yuk kita ________ di depan pintu.",
        options = listOf("hotel", "wisatawan", "paspor", "berfoto"),
        correctAnswer = "berfoto",
        audioToSpeak = "我们在门口照相吧。"
    ),
    Exercise(
        id = "u39_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yuk kita berfoto di depan pintu.",
        targetHanzi = "我们 在 门口 照相 吧",
        targetPinyin = "Wǒmen zài ménkǒu zhàoxiàng ba",
        wordChips = listOf("在:zài", "我们:Wǒmen", "照相:zhàoxiàng", "吧:ba", "门口:ménkǒu"),
        correctAnswer = "我们,在,门口,照相,吧",
        illustrationRes = 0,
        audioToSpeak = "我们在门口照相吧。"
    ),
    Exercise(
        id = "u39_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Foto pemandangan ini hasilnya bagus sekali.",
        targetHanzi = "这张 风景 照片 拍得 真好",
        targetPinyin = "Zhèzhāng fēngjǐng zhàopiàn pāide zhēnhǎo",
        wordChips = listOf("这张:Zhèzhāng", "拍得:pāide", "真好:zhēnhǎo", "风景:fēngjǐng", "照片:zhàopiàn"),
        correctAnswer = "这张,风景,照片,拍得,真好",
        audioToSpeak = "这张风景照片拍得真好。"
    )
)

val bab39Stage4Part2Exercises = listOf(
    Exercise(
        id = "u39_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        targetTranslation = "foto",
        correctAnswer = "foto",
        audioToSpeak = "照片",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u39_s4_p2_p1_1", "foto", "", R.drawable.art_digi_camera, true),
            PictureOption("u39_s4_p2_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u39_s4_p2_p1_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u39_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        targetTranslation = "kamera",
        correctAnswer = "kamera",
        audioToSpeak = "相机",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_p2_1", "kamera", "", R.drawable.art_digi_camera, true),
            PictureOption("u39_s4_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u39_s4_p2_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u39_s4_p2_p2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u39_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u39_s4_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u39_s4_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u39_s4_p2_q3_pc1_opt2", "hotel / wisma", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s4_p2_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u39_s4_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s4_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u39_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p2_q3_1", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u39_s4_p2_q3_2", "相机", "xiàngjī", "kamera"),
            MatchPairItem("u39_s4_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s4_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "foto",
        sentenceWithBlank = "照片 (________)",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        correctAnswer = "zhaopian",
        keyboardKeys = listOf("z", "h", "a", "o", "p", "i", "n", "e", "u", "b", "d", "g"),
        audioToSpeak = "照片"
    ),
    Exercise(
        id = "u39_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamera",
        sentenceWithBlank = "相机 (________)",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        correctAnswer = "xiangji",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "j", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "相机"
    ),
    Exercise(
        id = "u39_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 旅游我 习惯带上 轻便的 相机记录 美景",
        targetPinyin = "Chūmén lǚyóuwǒ xíguàndàishàng qīngbiànde xiàngjījìlù měijǐng",
        targetTranslation = "Bepergian wisata saya terbiasa membawa kamera ringan untuk mengabadikan pemandangan.",
        options = listOf(
            "Bepergian wisata saya terbiasa membawa kamera ringan untuk mengabadikan pemandangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bepergian wisata saya terbiasa membawa kamera ringan untuk mengabadikan pemandangan.",
        audioToSpeak = "出门旅游我习惯带上轻便的相机记录美景。"
    ),
    Exercise(
        id = "u39_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "翻看 以前的 旅游照片 总能想起 许多快乐 回忆",
        targetPinyin = "Fānkàn yǐqiánde lǚyóuzhàopiàn zǒngnéngxiǎngqǐ xǔduōkuàilè huíyì",
        targetTranslation = "Melihat kembali foto wisata lama selalu mengingatkan banyak kenangan indah.",
        options = listOf(
            "Melihat kembali foto wisata lama selalu mengingatkan banyak kenangan indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat kembali foto wisata lama selalu mengingatkan banyak kenangan indah.",
        audioToSpeak = "翻看以前的旅游照片总能想起许多快乐回忆。"
    ),
    Exercise(
        id = "u39_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 旅游我 习惯带上 轻便的 相机记录 美景",
        targetPinyin = "Chūmén lǚyóuwǒ xíguàndàishàng qīngbiànde xiàngjījìlù měijǐng",
        targetTranslation = "Bepergian wisata saya terbiasa membawa kamera ringan untuk mengabadikan pemandangan.",
        sentenceWithBlank = "Arti dari 「照片」 adalah ________.",
        options = listOf("wisatawan", "foto", "paspor", "hotel"),
        correctAnswer = "foto",
        audioToSpeak = "出门旅游我习惯带上轻便的相机记录美景。"
    ),
    Exercise(
        id = "u39_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bepergian wisata saya terbiasa membawa kamera ringan untuk mengabadikan pemandangan.",
        targetHanzi = "出门 旅游我 习惯带上 轻便的 相机记录 美景",
        targetPinyin = "Chūmén lǚyóuwǒ xíguàndàishàng qīngbiànde xiàngjījìlù měijǐng",
        wordChips = listOf("习惯带上:xíguàndàishàng", "美景:měijǐng", "出门:Chūmén", "相机记录:xiàngjījìlù", "旅游我:lǚyóuwǒ", "轻便的:qīngbiànde"),
        correctAnswer = "出门,旅游我,习惯带上,轻便的,相机记录,美景",
        illustrationRes = 0,
        audioToSpeak = "出门旅游我习惯带上轻便的相机记录美景。"
    ),
    Exercise(
        id = "u39_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melihat kembali foto wisata lama selalu mengingatkan banyak kenangan indah.",
        targetHanzi = "翻看 以前的 旅游照片 总能想起 许多快乐 回忆",
        targetPinyin = "Fānkàn yǐqiánde lǚyóuzhàopiàn zǒngnéngxiǎngqǐ xǔduōkuàilè huíyì",
        wordChips = listOf("以前的:yǐqiánde", "总能想起:zǒngnéngxiǎngqǐ", "回忆:huíyì", "旅游照片:lǚyóuzhàopiàn", "许多快乐:xǔduōkuàilè", "翻看:Fānkàn"),
        correctAnswer = "翻看,以前的,旅游照片,总能想起,许多快乐,回忆",
        audioToSpeak = "翻看以前的旅游照片总能想起许多快乐回忆。"
    )
)
