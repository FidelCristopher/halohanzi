package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 3: Menyambut, Hadiah & Memotret
 * Kosakata: 欢迎 (huānyíng), 礼物 (lǐwù), 照 (zhào)
 */

val bab39Stage3Part1Exercises = listOf(
    Exercise(
        id = "u39_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "热烈欢迎大家到来",
        targetPinyin = "Rèliè huānyíng dàjiā dàolái",
        targetTranslation = "Selamat datang hangat atas kehadiran semua.",
        dialogueSpeakerText = "这份生日礼物真贴心",
        dialogueSpeakerPinyin = "Zhèfèn shēngrì lǐwù zhēn tiēxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("到来:dàolái", "欢迎:huānyíng", "大家:dàjiā", "热烈:Rèliè"),
        correctAnswer = "热烈,欢迎,大家,到来",
        audioToSpeak = "热烈欢迎大家到来。"
    ),
    Exercise(
        id = "u39_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份生日礼物真贴心",
        targetPinyin = "Zhèfèn shēngrì lǐwù zhēn tiēxīn",
        targetTranslation = "Hadiah ulang tahun ini sungguh penuh perhatian.",
        dialogueSpeakerText = "热烈欢迎大家到来",
        dialogueSpeakerPinyin = "Rèliè huānyíng dàjiā dàolái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这份:Zhèfèn", "真:zhēn", "贴心:tiēxīn", "生日:shēngrì", "礼物:lǐwù"),
        correctAnswer = "这份,生日,礼物,真,贴心",
        audioToSpeak = "这份生日礼物真贴心。"
    ),
    Exercise(
        id = "u39_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "热烈欢迎大家到来",
        targetPinyin = "Rèliè huānyíng dàjiā dàolái",
        targetTranslation = "Selamat datang hangat atas kehadiran semua.",
        sentenceWithBlank = "____ 欢迎 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("热烈:Rèliè", "到来:dàolái", "欢迎:huānyíng", "大家:dàjiā"),
        correctAnswer = "热烈,到来",
        audioToSpeak = "热烈欢迎大家到来。"
    ),
    Exercise(
        id = "u39_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份生日礼物真贴心",
        targetPinyin = "Zhèfèn shēngrì lǐwù zhēn tiēxīn",
        targetTranslation = "Hadiah ulang tahun ini sungguh penuh perhatian.",
        sentenceWithBlank = "____ 生日 礼物 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这份:Zhèfèn", "贴心:tiēxīn", "真:zhēn", "生日:shēngrì"),
        correctAnswer = "这份,贴心",
        audioToSpeak = "这份生日礼物真贴心。"
    ),
    Exercise(
        id = "u39_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        targetTranslation = "menyambut / selamat datang",
        correctAnswer = "menyambut / selamat datang",
        audioToSpeak = "欢迎",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_p1_1", "menyambut / selamat datang", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u39_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s3_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u39_s3_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u39_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        targetTranslation = "hadiah / kado",
        correctAnswer = "hadiah / kado",
        audioToSpeak = "礼物",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_p2_1", "hadiah / kado", "", R.drawable.art_etq_gift, true),
            PictureOption("u39_s3_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u39_s3_p1_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u39_s3_p1_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u39_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u39_s3_p1_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s3_p1_q3_pc1_opt2", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s3_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u39_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s3_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u39_s3_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u39_s3_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u39_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p1_q3_1", "欢迎", "huānyíng", "menyambut / selamat datang"),
            MatchPairItem("u39_s3_p1_q3_2", "礼物", "lǐwù", "hadiah / kado"),
            MatchPairItem("u39_s3_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s3_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyambut / selamat datang",
        sentenceWithBlank = "欢迎 (________)",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        correctAnswer = "huanying",
        keyboardKeys = listOf("h", "u", "a", "n", "y", "i", "g", "e", "o", "b", "d", "j"),
        audioToSpeak = "欢迎"
    ),
    Exercise(
        id = "u39_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hadiah / kado",
        sentenceWithBlank = "礼物 (________)",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        correctAnswer = "liwu",
        keyboardKeys = listOf("l", "i", "w", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "礼物"
    ),
    Exercise(
        id = "u39_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热烈 欢迎 大家 到来",
        targetPinyin = "Rèliè huānyíng dàjiā dàolái",
        targetTranslation = "Selamat datang hangat atas kehadiran semua.",
        options = listOf(
            "Selamat datang hangat atas kehadiran semua.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat datang hangat atas kehadiran semua.",
        audioToSpeak = "热烈欢迎大家到来。"
    ),
    Exercise(
        id = "u39_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 生日 礼物 真 贴心",
        targetPinyin = "Zhèfèn shēngrì lǐwù zhēn tiēxīn",
        targetTranslation = "Hadiah ulang tahun ini sungguh penuh perhatian.",
        options = listOf(
            "Hadiah ulang tahun ini sungguh penuh perhatian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hadiah ulang tahun ini sungguh penuh perhatian.",
        audioToSpeak = "这份生日礼物真贴心。"
    ),
    Exercise(
        id = "u39_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "热烈 欢迎 大家 到来",
        targetPinyin = "Rèliè huānyíng dàjiā dàolái",
        targetTranslation = "Selamat datang hangat atas kehadiran semua.",
        sentenceWithBlank = "Arti dari 「欢迎」 adalah ________.",
        options = listOf("wisatawan", "hotel", "menyambut", "paspor"),
        correctAnswer = "menyambut",
        audioToSpeak = "热烈欢迎大家到来。"
    ),
    Exercise(
        id = "u39_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang hangat atas kehadiran semua.",
        targetHanzi = "热烈 欢迎 大家 到来",
        targetPinyin = "Rèliè huānyíng dàjiā dàolái",
        wordChips = listOf("到来:dàolái", "欢迎:huānyíng", "大家:dàjiā", "热烈:Rèliè"),
        correctAnswer = "热烈,欢迎,大家,到来",
        illustrationRes = 0,
        audioToSpeak = "热烈欢迎大家到来。"
    ),
    Exercise(
        id = "u39_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hadiah ulang tahun ini sungguh penuh perhatian.",
        targetHanzi = "这份 生日 礼物 真 贴心",
        targetPinyin = "Zhèfèn shēngrì lǐwù zhēn tiēxīn",
        wordChips = listOf("这份:Zhèfèn", "真:zhēn", "贴心:tiēxīn", "生日:shēngrì", "礼物:lǐwù"),
        correctAnswer = "这份,生日,礼物,真,贴心",
        audioToSpeak = "这份生日礼物真贴心。"
    )
)

val bab39Stage3Part2Exercises = listOf(
    Exercise(
        id = "u39_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        targetTranslation = "hadiah / kado",
        correctAnswer = "hadiah / kado",
        audioToSpeak = "礼物",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u39_s3_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u39_s3_p2_p1_1", "hadiah / kado", "", R.drawable.art_etq_gift, true),
            PictureOption("u39_s3_p2_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u39_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照",
        targetPinyin = "zhào",
        targetTranslation = "memotret / menyinari",
        correctAnswer = "memotret / menyinari",
        audioToSpeak = "照",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u39_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u39_s3_p2_p2_1", "memotret / menyinari", "", R.drawable.art_digi_camera, true),
            PictureOption("u39_s3_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u39_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u39_s3_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u39_s3_p2_q3_pc1_opt3", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s3_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u39_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u39_s3_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u39_s3_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u39_s3_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u39_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p2_q3_1", "礼物", "lǐwù", "hadiah / kado"),
            MatchPairItem("u39_s3_p2_q3_2", "照", "zhào", "memotret / menyinari"),
            MatchPairItem("u39_s3_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s3_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hadiah / kado",
        sentenceWithBlank = "礼物 (________)",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        correctAnswer = "liwu",
        keyboardKeys = listOf("l", "i", "w", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "礼物"
    ),
    Exercise(
        id = "u39_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret / menyinari",
        sentenceWithBlank = "照 (________)",
        targetHanzi = "照",
        targetPinyin = "zhào",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "照"
    ),
    Exercise(
        id = "u39_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我从旅游 景点给 朋友 们挑了 当地特色 礼物",
        targetPinyin = "Wǒcónglǚyóu jǐngdiǎngěi péngyou mentiāole dāngdìtèsè lǐwù",
        targetTranslation = "Saya memilihkan oleh-oleh khas daerah dari tempat wisata untuk teman-teman.",
        options = listOf(
            "Saya memilihkan oleh-oleh khas daerah dari tempat wisata untuk teman-teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya memilihkan oleh-oleh khas daerah dari tempat wisata untuk teman-teman.",
        audioToSpeak = "我从旅游景点给朋友们挑了当地特色礼物。"
    ),
    Exercise(
        id = "u39_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳光照在 湖面上 波光粼粼 景色 非常 迷人",
        targetPinyin = "Yángguāngzhàozài húmiànshàng bōguānglínlín jǐngsè fēicháng mírén",
        targetTranslation = "Sinar matahari menyinari permukaan danau berkilauan, pemandangannya sangat memikat.",
        options = listOf(
            "Sinar matahari menyinari permukaan danau berkilauan, pemandangannya sangat memikat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sinar matahari menyinari permukaan danau berkilauan, pemandangannya sangat memikat.",
        audioToSpeak = "阳光照在湖面上波光粼粼景色非常迷人。"
    ),
    Exercise(
        id = "u39_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我从旅游 景点给 朋友 们挑了 当地特色 礼物",
        targetPinyin = "Wǒcónglǚyóu jǐngdiǎngěi péngyou mentiāole dāngdìtèsè lǐwù",
        targetTranslation = "Saya memilihkan oleh-oleh khas daerah dari tempat wisata untuk teman-teman.",
        sentenceWithBlank = "Arti dari 「礼物」 adalah ________.",
        options = listOf("paspor", "hadiah", "hotel", "wisatawan"),
        correctAnswer = "hadiah",
        audioToSpeak = "我从旅游景点给朋友们挑了当地特色礼物。"
    ),
    Exercise(
        id = "u39_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memilihkan oleh-oleh khas daerah dari tempat wisata untuk teman-teman.",
        targetHanzi = "我从旅游 景点给 朋友 们挑了 当地特色 礼物",
        targetPinyin = "Wǒcónglǚyóu jǐngdiǎngěi péngyou mentiāole dāngdìtèsè lǐwù",
        wordChips = listOf("我从旅游:Wǒcónglǚyóu", "们挑了:mentiāole", "景点给:jǐngdiǎngěi", "礼物:lǐwù", "当地特色:dāngdìtèsè", "朋友:péngyou"),
        correctAnswer = "我从旅游,景点给,朋友,们挑了,当地特色,礼物",
        illustrationRes = 0,
        audioToSpeak = "我从旅游景点给朋友们挑了当地特色礼物。"
    ),
    Exercise(
        id = "u39_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sinar matahari menyinari permukaan danau berkilauan, pemandangannya sangat memikat.",
        targetHanzi = "阳光照在 湖面上 波光粼粼 景色 非常 迷人",
        targetPinyin = "Yángguāngzhàozài húmiànshàng bōguānglínlín jǐngsè fēicháng mírén",
        wordChips = listOf("湖面上:húmiànshàng", "景色:jǐngsè", "波光粼粼:bōguānglínlín", "迷人:mírén", "阳光照在:Yángguāngzhàozài", "非常:fēicháng"),
        correctAnswer = "阳光照在,湖面上,波光粼粼,景色,非常,迷人",
        audioToSpeak = "阳光照在湖面上波光粼粼景色非常迷人。"
    )
)
