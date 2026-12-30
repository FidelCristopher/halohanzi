package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 1: Peradaban, Artefak & Situs Bersejarah
 * Kosakata: 文明 (wénmíng), 文物 (wénwù), 古迹 (gǔjì)
 */

val bab260Stage1Part1Exercises = listOf(
    Exercise(
        id = "u260_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外出旅游时我们要做到文明游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        dialogueSpeakerText = "博物馆里珍藏着许多精美的古代文物",
        dialogueSpeakerPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("游览:yóulǎn", "时:shí", "文明:wénmíng", "旅游:lǚyóu", "做到:zuòdào", "要:yào", "我们:wǒmen", "外出:Wàichū"),
        correctAnswer = "外出,旅游,时,我们,要,做到,文明,游览",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "博物馆里珍藏着许多精美的古代文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        dialogueSpeakerText = "外出旅游时我们要做到文明游览",
        dialogueSpeakerPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("珍藏:zhēncáng", "里:lǐ", "古代:gǔdài", "着:zhe", "许多:xǔduō", "博物馆:Bówùguǎn", "文物:wénwù", "精美的:jīngměide"),
        correctAnswer = "博物馆,里,珍藏,着,许多,精美的,古代,文物",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    ),
    Exercise(
        id = "u260_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外出旅游时我们要做到文明游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        sentenceWithBlank = "____ 旅游 时 我们 要 做到 文明 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外出:Wàichū", "游览:yóulǎn", "时:shí", "文明:wénmíng"),
        correctAnswer = "外出,游览",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "博物馆里珍藏着许多精美的古代文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        sentenceWithBlank = "____ 里 珍藏 着 许多 精美的 古代 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("博物馆:Bówùguǎn", "文物:wénwù", "珍藏:zhēncáng", "里:lǐ"),
        correctAnswer = "博物馆,文物",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    ),
    Exercise(
        id = "u260_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u260_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s1_p1_p1_1", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s1_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u260_s1_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u260_s1_p1_p2_1", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s1_p1_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古迹",
        targetPinyin = "gǔjì",
        targetTranslation = "situs bersejarah",
        correctAnswer = "situs bersejarah",
        audioToSpeak = "古迹",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s1_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u260_s1_p1_q3_pc1_opt2", "situs bersejarah", "", R.drawable.art_digi_internet, true),
            PictureOption("u260_s1_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝代",
        targetPinyin = "cháodài",
        targetTranslation = "dinasti",
        correctAnswer = "dinasti",
        audioToSpeak = "朝代",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u260_s1_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u260_s1_p1_q3_pc2_opt2", "dinasti", "", R.drawable.art_person_king, true),
            PictureOption("u260_s1_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s1_p1_q3_1", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s1_p1_q3_2", "文物", "wénwù", "benda cagar budaya / artefak"),
            MatchPairItem("u260_s1_p1_q3_3", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u260_s1_p1_q3_4", "朝代", "cháodài", "dinasti")
        )
    ),
    Exercise(
        id = "u260_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peradaban / beradab",
        sentenceWithBlank = "文明 (________)",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        correctAnswer = "wenming",
        keyboardKeys = listOf("w", "e", "n", "m", "i", "g", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "文明"
    ),
    Exercise(
        id = "u260_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda cagar budaya / artefak",
        sentenceWithBlank = "文物 (________)",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        correctAnswer = "wenwu",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "文物"
    ),
    Exercise(
        id = "u260_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        options = listOf(
            "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 里 珍藏 着 许多 精美的 古代 文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        options = listOf(
            "Di museum tersimpan banyak artefak kuno yang sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    ),
    Exercise(
        id = "u260_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        sentenceWithBlank = "Arti dari 「文明」 adalah ________.",
        options = listOf("situs bersejarah", "benda cagar budaya", "peradaban", "dinasti"),
        correctAnswer = "peradaban",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        wordChips = listOf("游览:yóulǎn", "时:shí", "文明:wénmíng", "旅游:lǚyóu", "做到:zuòdào", "要:yào", "我们:wǒmen", "外出:Wàichū"),
        correctAnswer = "外出,旅游,时,我们,要,做到,文明,游览",
        illustrationRes = 0,
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        targetHanzi = "博物馆 里 珍藏 着 许多 精美的 古代 文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        wordChips = listOf("珍藏:zhēncáng", "里:lǐ", "古代:gǔdài", "着:zhe", "许多:xǔduō", "博物馆:Bówùguǎn", "文物:wénwù", "精美的:jīngměide"),
        correctAnswer = "博物馆,里,珍藏,着,许多,精美的,古代,文物",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    )
)

val bab260Stage1Part2Exercises = listOf(
    Exercise(
        id = "u260_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u260_s1_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u260_s1_p2_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u260_s1_p2_p1_1", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古迹",
        targetPinyin = "gǔjì",
        targetTranslation = "situs bersejarah",
        correctAnswer = "situs bersejarah",
        audioToSpeak = "古迹",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u260_s1_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u260_s1_p2_p2_1", "situs bersejarah", "", R.drawable.art_digi_internet, true),
            PictureOption("u260_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_q3_pc1_opt3", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s1_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u260_s1_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u260_s1_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝代",
        targetPinyin = "cháodài",
        targetTranslation = "dinasti",
        correctAnswer = "dinasti",
        audioToSpeak = "朝代",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u260_s1_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u260_s1_p2_q3_pc2_opt2", "dinasti", "", R.drawable.art_person_king, true),
            PictureOption("u260_s1_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s1_p2_q3_1", "文物", "wénwù", "benda cagar budaya / artefak"),
            MatchPairItem("u260_s1_p2_q3_2", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u260_s1_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s1_p2_q3_4", "朝代", "cháodài", "dinasti")
        )
    ),
    Exercise(
        id = "u260_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda cagar budaya / artefak",
        sentenceWithBlank = "文物 (________)",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        correctAnswer = "wenwu",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "文物"
    ),
    Exercise(
        id = "u260_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs bersejarah",
        sentenceWithBlank = "古迹 (________)",
        targetHanzi = "古迹",
        targetPinyin = "gǔjì",
        correctAnswer = "guji",
        keyboardKeys = listOf("g", "u", "j", "i", "a", "e", "o", "b", "d", "h", "l", "m"),
        audioToSpeak = "古迹"
    ),
    Exercise(
        id = "u260_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        options = listOf(
            "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参观 展览 时 请 勿 触摸 珍贵 文物",
        targetPinyin = "Cānguān zhǎnlǎn shí qǐng wù chùmō zhēnguì wénwù",
        targetTranslation = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        options = listOf(
            "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        audioToSpeak = "参观展览时请勿触摸珍贵文物。"
    ),
    Exercise(
        id = "u260_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        sentenceWithBlank = "Arti dari 「文物」 adalah ________.",
        options = listOf("benda cagar budaya", "situs bersejarah", "dinasti", "peradaban"),
        correctAnswer = "benda cagar budaya",
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        wordChips = listOf("兵马俑:Bīngmǎyǒng", "西安:Xī'ān", "众多:zhòngduō", "拥有:yōngyǒu", "名胜:míngshèng", "古迹:gǔjì", "等:děng", "著名的:zhùmíngde"),
        correctAnswer = "西安,拥有,兵马俑,等,众多,著名的,名胜,古迹",
        illustrationRes = 0,
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        targetHanzi = "参观 展览 时 请 勿 触摸 珍贵 文物",
        targetPinyin = "Cānguān zhǎnlǎn shí qǐng wù chùmō zhēnguì wénwù",
        wordChips = listOf("勿:wù", "请:qǐng", "展览:zhǎnlǎn", "参观:Cānguān", "文物:wénwù", "触摸:chùmō", "时:shí", "珍贵:zhēnguì"),
        correctAnswer = "参观,展览,时,请,勿,触摸,珍贵,文物",
        audioToSpeak = "参观展览时请勿触摸珍贵文物。"
    )
)
