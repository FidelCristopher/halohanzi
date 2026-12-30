package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 5: Sesi/Pelajaran, Tokoh Ternama & Lembar
 * Kosakata: 节 (jié), 名人 (míngrén), 张 (zhāng)
 */

val bab47Stage5Part1Exercises = listOf(
    Exercise(
        id = "u47_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下午还有两节音乐课",
        targetPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        targetTranslation = "Sore hari masih ada dua sesi pelajaran musik.",
        dialogueSpeakerText = "我买了两张音乐会门票",
        dialogueSpeakerPinyin = "Wǒmǎi leliǎng zhāng yīnyuèhuì ménpiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("课:kè", "音乐:yīnyuè", "还有:háiyǒu", "下午:Xiàwǔ", "两节:liǎngjié"),
        correctAnswer = "下午,还有,两节,音乐,课",
        audioToSpeak = "下午还有两节音乐课。"
    ),
    Exercise(
        id = "u47_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了两张音乐会门票",
        targetPinyin = "Wǒmǎi leliǎng zhāng yīnyuèhuì ménpiào",
        targetTranslation = "Saya membeli dua lembar tiket konser musik.",
        dialogueSpeakerText = "下午还有两节音乐课",
        dialogueSpeakerPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我买:Wǒmǎi", "张:zhāng", "门票:ménpiào", "了两:leliǎng", "音乐会:yīnyuèhuì"),
        correctAnswer = "我买,了两,张,音乐会,门票",
        audioToSpeak = "我买了两张音乐会门票。"
    ),
    Exercise(
        id = "u47_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下午还有两节音乐课",
        targetPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        targetTranslation = "Sore hari masih ada dua sesi pelajaran musik.",
        sentenceWithBlank = "____ 还有 两节 音乐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下午:Xiàwǔ", "课:kè", "音乐:yīnyuè", "还有:háiyǒu"),
        correctAnswer = "下午,课",
        audioToSpeak = "下午还有两节音乐课。"
    ),
    Exercise(
        id = "u47_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了两张音乐会门票",
        targetPinyin = "Wǒmǎi leliǎng zhāng yīnyuèhuì ménpiào",
        targetTranslation = "Saya membeli dua lembar tiket konser musik.",
        sentenceWithBlank = "____ 了两 张 音乐会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我买:Wǒmǎi", "门票:ménpiào", "张:zhāng", "了两:leliǎng"),
        correctAnswer = "我买,门票",
        audioToSpeak = "我买了两张音乐会门票。"
    ),
    Exercise(
        id = "u47_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节",
        targetPinyin = "jié",
        targetTranslation = "jam pelajaran / sesi",
        correctAnswer = "jam pelajaran / sesi",
        audioToSpeak = "节",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u47_s5_p1_p1_1", "jam pelajaran / sesi", "", R.drawable.art_edu_classroom, true),
            PictureOption("u47_s5_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u47_s5_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u47_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        targetTranslation = "tokoh ternama",
        correctAnswer = "tokoh ternama",
        audioToSpeak = "名人",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u47_s5_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u47_s5_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p1_p2_1", "tokoh ternama", "", R.drawable.art_shop_store, true)
        )
    ),
    Exercise(
        id = "u47_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_q3_pc1_opt1", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s5_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u47_s5_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u47_s5_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u47_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s5_p1_q3_pc2_opt2", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s5_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u47_s5_p1_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u47_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p1_q3_1", "节", "jié", "jam pelajaran / sesi"),
            MatchPairItem("u47_s5_p1_q3_2", "名人", "míngrén", "tokoh ternama"),
            MatchPairItem("u47_s5_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s5_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam pelajaran / sesi",
        sentenceWithBlank = "节 (________)",
        targetHanzi = "节",
        targetPinyin = "jié",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "节"
    ),
    Exercise(
        id = "u47_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tokoh ternama",
        sentenceWithBlank = "名人 (________)",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        correctAnswer = "mingren",
        keyboardKeys = listOf("m", "i", "n", "g", "r", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "名人"
    ),
    Exercise(
        id = "u47_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 还有 两节 音乐 课",
        targetPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        targetTranslation = "Sore hari masih ada dua sesi pelajaran musik.",
        options = listOf(
            "Sore hari masih ada dua sesi pelajaran musik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari masih ada dua sesi pelajaran musik.",
        audioToSpeak = "下午还有两节音乐课。"
    ),
    Exercise(
        id = "u47_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我买 了两 张 音乐会 门票",
        targetPinyin = "Wǒmǎi leliǎng zhāng yīnyuèhuì ménpiào",
        targetTranslation = "Saya membeli dua lembar tiket konser musik.",
        options = listOf(
            "Saya membeli dua lembar tiket konser musik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli dua lembar tiket konser musik.",
        audioToSpeak = "我买了两张音乐会门票。"
    ),
    Exercise(
        id = "u47_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 还有 两节 音乐 课",
        targetPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        targetTranslation = "Sore hari masih ada dua sesi pelajaran musik.",
        sentenceWithBlank = "Arti dari 「节」 adalah ________.",
        options = listOf("jam pelajaran", "acara pertunjukan", "pesta gala malam", "musik"),
        correctAnswer = "jam pelajaran",
        audioToSpeak = "下午还有两节音乐课。"
    ),
    Exercise(
        id = "u47_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore hari masih ada dua sesi pelajaran musik.",
        targetHanzi = "下午 还有 两节 音乐 课",
        targetPinyin = "Xiàwǔ háiyǒu liǎngjié yīnyuè kè",
        wordChips = listOf("课:kè", "音乐:yīnyuè", "还有:háiyǒu", "下午:Xiàwǔ", "两节:liǎngjié"),
        correctAnswer = "下午,还有,两节,音乐,课",
        illustrationRes = 0,
        audioToSpeak = "下午还有两节音乐课。"
    ),
    Exercise(
        id = "u47_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membeli dua lembar tiket konser musik.",
        targetHanzi = "我买 了两 张 音乐会 门票",
        targetPinyin = "Wǒmǎi leliǎng zhāng yīnyuèhuì ménpiào",
        wordChips = listOf("我买:Wǒmǎi", "张:zhāng", "门票:ménpiào", "了两:leliǎng", "音乐会:yīnyuèhuì"),
        correctAnswer = "我买,了两,张,音乐会,门票",
        audioToSpeak = "我买了两张音乐会门票。"
    )
)

val bab47Stage5Part2Exercises = listOf(
    Exercise(
        id = "u47_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        targetTranslation = "tokoh ternama",
        correctAnswer = "tokoh ternama",
        audioToSpeak = "名人",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u47_s5_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u47_s5_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p2_p1_1", "tokoh ternama", "", R.drawable.art_shop_store, true)
        )
    ),
    Exercise(
        id = "u47_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        targetTranslation = "lembar / keping",
        correctAnswer = "lembar / keping",
        audioToSpeak = "张",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u47_s5_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u47_s5_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s5_p2_p2_1", "lembar / keping", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u47_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s5_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u47_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u47_s5_p2_q3_pc1_opt2", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s5_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s5_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u47_s5_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u47_s5_p2_q3_pc2_opt2", "pesta gala malam", "", R.drawable.art_social_party, true)
        )
    ),
    Exercise(
        id = "u47_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s5_p2_q3_1", "名人", "míngrén", "tokoh ternama"),
            MatchPairItem("u47_s5_p2_q3_2", "张", "zhāng", "lembar / keping"),
            MatchPairItem("u47_s5_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s5_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tokoh ternama",
        sentenceWithBlank = "名人 (________)",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        correctAnswer = "mingren",
        keyboardKeys = listOf("m", "i", "n", "g", "r", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "名人"
    ),
    Exercise(
        id = "u47_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembar / keping",
        sentenceWithBlank = "张 (________)",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "张"
    ),
    Exercise(
        id = "u47_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "读一读历史 名人的 传记 总能给 我们带来 不少启发",
        targetPinyin = "Dúyìdúlìshǐ míngrénde zhuànjì zǒngnénggěi wǒmendàilái bùshǎoqǐfā",
        targetTranslation = "Membaca biografi tokoh sejarah ternama selalu memberi banyak inspirasi.",
        options = listOf(
            "Membaca biografi tokoh sejarah ternama selalu memberi banyak inspirasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca biografi tokoh sejarah ternama selalu memberi banyak inspirasi.",
        audioToSpeak = "读一读历史名人的传记总能给我们带来不少启发。"
    ),
    Exercise(
        id = "u47_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天这节 美术课上 大家每人 画了一张 校园 风景画",
        targetPinyin = "Jīntiānzhèjié měishùkèshàng dàjiāměirén huàleyìzhāng xiàoyuán fēngjǐnghuà",
        targetTranslation = "Di sesi pelajaran seni hari ini semua melukis selembar pemandangan sekolah.",
        options = listOf(
            "Di sesi pelajaran seni hari ini semua melukis selembar pemandangan sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sesi pelajaran seni hari ini semua melukis selembar pemandangan sekolah.",
        audioToSpeak = "今天这节美术课上大家每人画了一张校园风景画。"
    ),
    Exercise(
        id = "u47_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "读一读历史 名人的 传记 总能给 我们带来 不少启发",
        targetPinyin = "Dúyìdúlìshǐ míngrénde zhuànjì zǒngnénggěi wǒmendàilái bùshǎoqǐfā",
        targetTranslation = "Membaca biografi tokoh sejarah ternama selalu memberi banyak inspirasi.",
        sentenceWithBlank = "Arti dari 「名人」 adalah ________.",
        options = listOf("acara pertunjukan", "tokoh ternama", "musik", "pesta gala malam"),
        correctAnswer = "tokoh ternama",
        audioToSpeak = "读一读历史名人的传记总能给我们带来不少启发。"
    ),
    Exercise(
        id = "u47_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca biografi tokoh sejarah ternama selalu memberi banyak inspirasi.",
        targetHanzi = "读一读历史 名人的 传记 总能给 我们带来 不少启发",
        targetPinyin = "Dúyìdúlìshǐ míngrénde zhuànjì zǒngnénggěi wǒmendàilái bùshǎoqǐfā",
        wordChips = listOf("名人的:míngrénde", "不少启发:bùshǎoqǐfā", "读一读历史:Dúyìdúlìshǐ", "总能给:zǒngnénggěi", "传记:zhuànjì", "我们带来:wǒmendàilái"),
        correctAnswer = "读一读历史,名人的,传记,总能给,我们带来,不少启发",
        illustrationRes = 0,
        audioToSpeak = "读一读历史名人的传记总能给我们带来不少启发。"
    ),
    Exercise(
        id = "u47_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di sesi pelajaran seni hari ini semua melukis selembar pemandangan sekolah.",
        targetHanzi = "今天这节 美术课上 大家每人 画了一张 校园 风景画",
        targetPinyin = "Jīntiānzhèjié měishùkèshàng dàjiāměirén huàleyìzhāng xiàoyuán fēngjǐnghuà",
        wordChips = listOf("画了一张:huàleyìzhāng", "今天这节:Jīntiānzhèjié", "校园:xiàoyuán", "大家每人:dàjiāměirén", "美术课上:měishùkèshàng", "风景画:fēngjǐnghuà"),
        correctAnswer = "今天这节,美术课上,大家每人,画了一张,校园,风景画",
        audioToSpeak = "今天这节美术课上大家每人画了一张校园风景画。"
    )
)
