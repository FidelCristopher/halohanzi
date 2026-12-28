package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 5: Tiba, Topan & Memburuk
 * Kosakata: 抵达 (dǐdá), 台风 (táifēng), 加剧 (jiājù)
 */

val bab259Stage5Part1Exercises = listOf(
    Exercise(
        id = "u259_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抵达",
        targetPinyin = "dǐdá",
        targetTranslation = "tiba / sampai tujuan",
        correctAnswer = "tiba / sampai tujuan",
        audioToSpeak = "抵达",
        pictureOptions = listOf(
            PictureOption("u259_s5_p1_p1_1", "tiba / sampai tujuan", "", R.drawable.art_target_goal, true),
            PictureOption("u259_s5_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u259_s5_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u259_s5_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u259_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台风",
        targetPinyin = "táifēng",
        targetTranslation = "angin topan",
        correctAnswer = "angin topan",
        audioToSpeak = "台风",
        pictureOptions = listOf(
            PictureOption("u259_s5_p1_p2_1", "angin topan", "", R.drawable.art_weather_rain, true),
            PictureOption("u259_s5_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u259_s5_p1_p2_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u259_s5_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u259_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s5_p1_q3_1", "抵达", "dǐdá", "tiba / sampai tujuan"),
            MatchPairItem("u259_s5_p1_q3_2", "台风", "táifēng", "angin topan"),
            MatchPairItem("u259_s5_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s5_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / sampai tujuan",
        sentenceWithBlank = "抵达 (________)",
        targetHanzi = "抵达",
        targetPinyin = "dǐdá",
        correctAnswer = "dida",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "抵达"
    ),
    Exercise(
        id = "u259_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin topan",
        sentenceWithBlank = "台风 (________)",
        targetHanzi = "台风",
        targetPinyin = "táifēng",
        correctAnswer = "taifeng",
        keyboardKeys = listOf("t", "a", "i", "f", "e", "n", "g", "o", "u", "b", "d", "h"),
        audioToSpeak = "台风"
    ),
    Exercise(
        id = "u259_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "航班 准点 起飞 预计 下午 三点 抵达 北京",
        targetPinyin = "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng",
        targetTranslation = "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.",
        options = listOf(
            "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.",
        audioToSpeak = "航班准点起飞预计下午三点抵达北京。"
    ),
    Exercise(
        id = "u259_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "台风快 来了 请 大家 关好 门窗 减少 外出",
        targetPinyin = "Táifēngkuài láile qǐng dàjiā guānhǎo ménchuāng jiǎnshǎo wàichū",
        targetTranslation = "Topan segera datang, tutup pintu jendela dan kurangi keluar rumah.",
        options = listOf(
            "Topan segera datang, tutup pintu jendela dan kurangi keluar rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Topan segera datang, tutup pintu jendela dan kurangi keluar rumah.",
        audioToSpeak = "台风快来了请大家关好门窗减少外出。"
    ),
    Exercise(
        id = "u259_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "航班 准点 起飞 预计 下午 三点 抵达 北京",
        targetPinyin = "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng",
        targetTranslation = "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.",
        sentenceWithBlank = "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore. (arti 抵达 = ________)",
        options = listOf("tiba", "memerankan tokoh", "pemeran utama", "naik ke atas panggung"),
        correctAnswer = "tiba",
        audioToSpeak = "航班准点起飞预计下午三点抵达北京。"
    ),
    Exercise(
        id = "u259_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.",
        targetHanzi = "航班 准点 起飞 预计 下午 三点 抵达 北京",
        targetPinyin = "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng",
        wordChips = listOf("航班:Hángbān", "准点:zhǔndiǎn", "起飞:qǐfēi", "预计:yùjì", "下午:xiàwǔ", "三点:sāndiǎn", "抵达:dǐdá", "北京:Běijīng"),
        correctAnswer = "航班,准点,起飞,预计,下午,三点,抵达,北京",
        illustrationRes = 0,
        audioToSpeak = "航班准点起飞预计下午三点抵达北京。"
    ),
    Exercise(
        id = "u259_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Topan segera datang, tutup pintu jendela dan kurangi keluar rumah.",
        targetHanzi = "台风快 来了 请 大家 关好 门窗 减少 外出",
        targetPinyin = "Táifēngkuài láile qǐng dàjiā guānhǎo ménchuāng jiǎnshǎo wàichū",
        wordChips = listOf("台风快:Táifēngkuài", "来了:láile", "请:qǐng", "大家:dàjiā", "关好:guānhǎo", "门窗:ménchuāng", "减少:jiǎnshǎo", "外出:wàichū"),
        correctAnswer = "台风快,来了,请,大家,关好,门窗,减少,外出",
        audioToSpeak = "台风快来了请大家关好门窗减少外出。"
    )
)

val bab259Stage5Part2Exercises = listOf(
    Exercise(
        id = "u259_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台风",
        targetPinyin = "táifēng",
        targetTranslation = "angin topan",
        correctAnswer = "angin topan",
        audioToSpeak = "台风",
        pictureOptions = listOf(
            PictureOption("u259_s5_p2_p1_1", "angin topan", "", R.drawable.art_weather_rain, true),
            PictureOption("u259_s5_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u259_s5_p2_p1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u259_s5_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u259_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加剧",
        targetPinyin = "jiājù",
        targetTranslation = "semakin parah / meningkat",
        correctAnswer = "semakin parah / meningkat",
        audioToSpeak = "加剧",
        pictureOptions = listOf(
            PictureOption("u259_s5_p2_p2_1", "semakin parah / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u259_s5_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u259_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u259_s5_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u259_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s5_p2_q3_1", "台风", "táifēng", "angin topan"),
            MatchPairItem("u259_s5_p2_q3_2", "加剧", "jiājù", "semakin parah / meningkat"),
            MatchPairItem("u259_s5_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s5_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin topan",
        sentenceWithBlank = "台风 (________)",
        targetHanzi = "台风",
        targetPinyin = "táifēng",
        correctAnswer = "taifeng",
        keyboardKeys = listOf("t", "a", "i", "f", "e", "n", "g", "o", "u", "b", "d", "h"),
        audioToSpeak = "台风"
    ),
    Exercise(
        id = "u259_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semakin parah / meningkat",
        sentenceWithBlank = "加剧 (________)",
        targetHanzi = "加剧",
        targetPinyin = "jiājù",
        correctAnswer = "jiaju",
        keyboardKeys = listOf("j", "i", "a", "u", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "加剧"
    ),
    Exercise(
        id = "u259_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早高峰 加上 下雨 让 市区 拥堵 进一步 加剧",
        targetPinyin = "Zǎogāofēng jiāshàng xiàyǔ ràng shìqū yōngdǔ jìnyíbù jiājù",
        targetTranslation = "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah.",
        options = listOf(
            "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah.",
        audioToSpeak = "早高峰加上下雨让市区拥堵进一步加剧。"
    ),
    Exercise(
        id = "u259_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 顺利 抵达 酒店 放下 行李 就去 吃饭",
        targetPinyin = "Wǒmen shùnlì dǐdá jiǔdiàn fàngxià xíngli jiùqù chīfàn",
        targetTranslation = "Kami tiba di hotel dengan lancar, taruh koper lalu pergi makan.",
        options = listOf(
            "Kami tiba di hotel dengan lancar, taruh koper lalu pergi makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami tiba di hotel dengan lancar, taruh koper lalu pergi makan.",
        audioToSpeak = "我们顺利抵达酒店放下行李就去吃饭。"
    ),
    Exercise(
        id = "u259_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早高峰 加上 下雨 让 市区 拥堵 进一步 加剧",
        targetPinyin = "Zǎogāofēng jiāshàng xiàyǔ ràng shìqū yōngdǔ jìnyíbù jiājù",
        targetTranslation = "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah.",
        sentenceWithBlank = "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah. (arti 台风 = ________)",
        options = listOf("angin topan", "memerankan tokoh", "pemeran utama", "naik ke atas panggung"),
        correctAnswer = "angin topan",
        audioToSpeak = "早高峰加上下雨让市区拥堵进一步加剧。"
    ),
    Exercise(
        id = "u259_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam sibuk pagi ditambah hujan membuat kemacetan kota makin parah.",
        targetHanzi = "早高峰 加上 下雨 让 市区 拥堵 进一步 加剧",
        targetPinyin = "Zǎogāofēng jiāshàng xiàyǔ ràng shìqū yōngdǔ jìnyíbù jiājù",
        wordChips = listOf("早高峰:Zǎogāofēng", "加上:jiāshàng", "下雨:xiàyǔ", "让:ràng", "市区:shìqū", "拥堵:yōngdǔ", "进一步:jìnyíbù", "加剧:jiājù"),
        correctAnswer = "早高峰,加上,下雨,让,市区,拥堵,进一步,加剧",
        illustrationRes = 0,
        audioToSpeak = "早高峰加上下雨让市区拥堵进一步加剧。"
    ),
    Exercise(
        id = "u259_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami tiba di hotel dengan lancar, taruh koper lalu pergi makan.",
        targetHanzi = "我们 顺利 抵达 酒店 放下 行李 就去 吃饭",
        targetPinyin = "Wǒmen shùnlì dǐdá jiǔdiàn fàngxià xíngli jiùqù chīfàn",
        wordChips = listOf("我们:Wǒmen", "顺利:shùnlì", "抵达:dǐdá", "酒店:jiǔdiàn", "放下:fàngxià", "行李:xíngli", "就去:jiùqù", "吃饭:chīfàn"),
        correctAnswer = "我们,顺利,抵达,酒店,放下,行李,就去,吃饭",
        audioToSpeak = "我们顺利抵达酒店放下行李就去吃饭。"
    )
)
