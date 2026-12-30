package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 1: Situs Web, E-Book & Earphone
 * Kosakata: 网站 (wǎngzhàn), 电子书 (diànzǐshū), 耳机 (ěrjī)
 */

val bab43Stage1Part1Exercises = listOf(
    Exercise(
        id = "u43_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个网站资料很全",
        targetPinyin = "Zhège wǎngzhàn zīliào hěn quán",
        targetTranslation = "Materi di situs web ini sangat lengkap.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "资料:zīliào", "全:quán", "网站:wǎngzhàn", "这个:Zhège"),
        correctAnswer = "这个,网站,资料,很,全",
        audioToSpeak = "这个网站资料很全。"
    ),
    Exercise(
        id = "u43_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐地铁时戴耳机听歌",
        targetPinyin = "Zuò dìtiě shídài ěrjī tīnggē",
        targetTranslation = "Saat naik MRT pakai earphone mendengarkan lagu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("地铁:dìtiě", "时戴:shídài", "听歌:tīnggē", "耳机:ěrjī", "坐:Zuò"),
        correctAnswer = "坐,地铁,时戴,耳机,听歌",
        audioToSpeak = "坐地铁时戴耳机听歌。"
    ),
    Exercise(
        id = "u43_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个网站资料很全",
        targetPinyin = "Zhège wǎngzhàn zīliào hěn quán",
        targetTranslation = "Materi di situs web ini sangat lengkap.",
        sentenceWithBlank = "____ 网站 资料 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "全:quán", "很:hěn", "资料:zīliào"),
        correctAnswer = "这个,全",
        audioToSpeak = "这个网站资料很全。"
    ),
    Exercise(
        id = "u43_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐地铁时戴耳机听歌",
        targetPinyin = "Zuò dìtiě shídài ěrjī tīnggē",
        targetTranslation = "Saat naik MRT pakai earphone mendengarkan lagu.",
        sentenceWithBlank = "____ 地铁 时戴 耳机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐:Zuò", "听歌:tīnggē", "地铁:dìtiě", "时戴:shídài"),
        correctAnswer = "坐,听歌",
        audioToSpeak = "坐地铁时戴耳机听歌。"
    ),
    Exercise(
        id = "u43_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u43_s1_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u43_s1_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u43_s1_p1_p1_1", "situs web", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u43_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u43_s1_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u43_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u43_s1_p1_p2_1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u43_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        targetTranslation = "headphone / earphone",
        correctAnswer = "headphone / earphone",
        audioToSpeak = "耳机",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u43_s1_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u43_s1_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u43_s1_p1_q3_pc1_opt2", "headphone / earphone", "", R.drawable.art_body_ear, true)
        )
    ),
    Exercise(
        id = "u43_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        targetTranslation = "koran cetak",
        correctAnswer = "koran cetak",
        audioToSpeak = "报纸",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u43_s1_p1_q3_pc2_opt4", "koran cetak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s1_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u43_s1_p1_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u43_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p1_q3_1", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s1_p1_q3_2", "电子书", "diànzǐshū", "buku elektronik"),
            MatchPairItem("u43_s1_p1_q3_3", "耳机", "ěrjī", "headphone / earphone"),
            MatchPairItem("u43_s1_p1_q3_4", "报纸", "bàozhǐ", "koran cetak")
        )
    ),
    Exercise(
        id = "u43_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs web",
        sentenceWithBlank = "网站 (________)",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        correctAnswer = "wangzhan",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "h", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "网站"
    ),
    Exercise(
        id = "u43_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku elektronik",
        sentenceWithBlank = "电子书 (________)",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        correctAnswer = "dianzishu",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "s", "h", "u", "e", "o", "b", "g"),
        audioToSpeak = "电子书"
    ),
    Exercise(
        id = "u43_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 网站 资料 很 全",
        targetPinyin = "Zhège wǎngzhàn zīliào hěn quán",
        targetTranslation = "Materi di situs web ini sangat lengkap.",
        options = listOf(
            "Materi di situs web ini sangat lengkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Materi di situs web ini sangat lengkap.",
        audioToSpeak = "这个网站资料很全。"
    ),
    Exercise(
        id = "u43_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 地铁 时戴 耳机 听歌",
        targetPinyin = "Zuò dìtiě shídài ěrjī tīnggē",
        targetTranslation = "Saat naik MRT pakai earphone mendengarkan lagu.",
        options = listOf(
            "Saat naik MRT pakai earphone mendengarkan lagu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat naik MRT pakai earphone mendengarkan lagu.",
        audioToSpeak = "坐地铁时戴耳机听歌。"
    ),
    Exercise(
        id = "u43_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 网站 资料 很 全",
        targetPinyin = "Zhège wǎngzhàn zīliào hěn quán",
        targetTranslation = "Materi di situs web ini sangat lengkap.",
        sentenceWithBlank = "Materi di ________ ini sangat lengkap.",
        options = listOf("koran cetak", "buku elektronik", "situs web", "headphone"),
        correctAnswer = "situs web",
        audioToSpeak = "这个网站资料很全。"
    ),
    Exercise(
        id = "u43_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Materi di situs web ini sangat lengkap.",
        targetHanzi = "这个 网站 资料 很 全",
        targetPinyin = "Zhège wǎngzhàn zīliào hěn quán",
        wordChips = listOf("很:hěn", "资料:zīliào", "全:quán", "网站:wǎngzhàn", "这个:Zhège"),
        correctAnswer = "这个,网站,资料,很,全",
        illustrationRes = 0,
        audioToSpeak = "这个网站资料很全。"
    ),
    Exercise(
        id = "u43_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat naik MRT pakai earphone mendengarkan lagu.",
        targetHanzi = "坐 地铁 时戴 耳机 听歌",
        targetPinyin = "Zuò dìtiě shídài ěrjī tīnggē",
        wordChips = listOf("地铁:dìtiě", "时戴:shídài", "听歌:tīnggē", "耳机:ěrjī", "坐:Zuò"),
        correctAnswer = "坐,地铁,时戴,耳机,听歌",
        audioToSpeak = "坐地铁时戴耳机听歌。"
    )
)

val bab43Stage1Part2Exercises = listOf(
    Exercise(
        id = "u43_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u43_s1_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u43_s1_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u43_s1_p2_p1_1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u43_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        targetTranslation = "headphone / earphone",
        correctAnswer = "headphone / earphone",
        audioToSpeak = "耳机",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u43_s1_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u43_s1_p2_p2_1", "headphone / earphone", "", R.drawable.art_body_ear, true),
            PictureOption("u43_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u43_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u43_s1_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u43_s1_p2_q3_pc1_opt4", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s1_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u43_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        targetTranslation = "koran cetak",
        correctAnswer = "koran cetak",
        audioToSpeak = "报纸",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u43_s1_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u43_s1_p2_q3_pc2_opt4", "koran cetak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s1_p2_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u43_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p2_q3_1", "电子书", "diànzǐshū", "buku elektronik"),
            MatchPairItem("u43_s1_p2_q3_2", "耳机", "ěrjī", "headphone / earphone"),
            MatchPairItem("u43_s1_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s1_p2_q3_4", "报纸", "bàozhǐ", "koran cetak")
        )
    ),
    Exercise(
        id = "u43_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku elektronik",
        sentenceWithBlank = "电子书 (________)",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        correctAnswer = "dianzishu",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "s", "h", "u", "e", "o", "b", "g"),
        audioToSpeak = "电子书"
    ),
    Exercise(
        id = "u43_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "headphone / earphone",
        sentenceWithBlank = "耳机 (________)",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        correctAnswer = "erji",
        keyboardKeys = listOf("e", "r", "j", "i", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "耳机"
    ),
    Exercise(
        id = "u43_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出差时在 平板上看 电子书 既轻便 又省 空间",
        targetPinyin = "Chūchāishízài píngbǎnshàngkàn diànzǐshū jìqīngbiàn yòushěng kōngjiān",
        targetTranslation = "Saat dinas baca e-book di tablet selain ringan juga hemat ruang.",
        options = listOf(
            "Saat dinas baca e-book di tablet selain ringan juga hemat ruang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat dinas baca e-book di tablet selain ringan juga hemat ruang.",
        audioToSpeak = "出差时在平板上看电子书既轻便又省空间。"
    ),
    Exercise(
        id = "u43_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个免费 学习网站 每天都 更新 实用的 口语音频",
        targetPinyin = "Zhègèmiǎnfèi xuéxíwǎngzhàn měitiāndōu gēngxīn shíyòngde kǒuyǔyīnpín",
        targetTranslation = "Situs belajar gratis ini setiap hari memperbarui audio percakapan praktis.",
        options = listOf(
            "Situs belajar gratis ini setiap hari memperbarui audio percakapan praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Situs belajar gratis ini setiap hari memperbarui audio percakapan praktis.",
        audioToSpeak = "这个免费学习网站每天都更新实用的口语音频。"
    ),
    Exercise(
        id = "u43_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出差时在 平板上看 电子书 既轻便 又省 空间",
        targetPinyin = "Chūchāishízài píngbǎnshàngkàn diànzǐshū jìqīngbiàn yòushěng kōngjiān",
        targetTranslation = "Saat dinas baca e-book di tablet selain ringan juga hemat ruang.",
        sentenceWithBlank = "Arti dari 「电子书」 adalah ________.",
        options = listOf("koran cetak", "buku elektronik", "headphone", "situs web"),
        correctAnswer = "buku elektronik",
        audioToSpeak = "出差时在平板上看电子书既轻便又省空间。"
    ),
    Exercise(
        id = "u43_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat dinas baca e-book di tablet selain ringan juga hemat ruang.",
        targetHanzi = "出差时在 平板上看 电子书 既轻便 又省 空间",
        targetPinyin = "Chūchāishízài píngbǎnshàngkàn diànzǐshū jìqīngbiàn yòushěng kōngjiān",
        wordChips = listOf("平板上看:píngbǎnshàngkàn", "电子书:diànzǐshū", "又省:yòushěng", "出差时在:Chūchāishízài", "空间:kōngjiān", "既轻便:jìqīngbiàn"),
        correctAnswer = "出差时在,平板上看,电子书,既轻便,又省,空间",
        illustrationRes = 0,
        audioToSpeak = "出差时在平板上看电子书既轻便又省空间。"
    ),
    Exercise(
        id = "u43_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Situs belajar gratis ini setiap hari memperbarui audio percakapan praktis.",
        targetHanzi = "这个免费 学习网站 每天都 更新 实用的 口语音频",
        targetPinyin = "Zhègèmiǎnfèi xuéxíwǎngzhàn měitiāndōu gēngxīn shíyòngde kǒuyǔyīnpín",
        wordChips = listOf("这个免费:Zhègèmiǎnfèi", "更新:gēngxīn", "口语音频:kǒuyǔyīnpín", "学习网站:xuéxíwǎngzhàn", "每天都:měitiāndōu", "实用的:shíyòngde"),
        correctAnswer = "这个免费,学习网站,每天都,更新,实用的,口语音频",
        audioToSpeak = "这个免费学习网站每天都更新实用的口语音频。"
    )
)
