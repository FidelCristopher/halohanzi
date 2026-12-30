package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage6Part1Exercises = listOf(
    Exercise(
        id = "u219_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这所大学的秋季招生简章已经公布了",
        targetPinyin = "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le",
        targetTranslation = "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
        dialogueSpeakerText = "为了提高英语口语他报了周末补习班",
        dialogueSpeakerPinyin = "Wèile tígāo Yīngyǔ kǒuyǔ tā bào le zhōumò bǔxí bān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("招生:zhāoshēng", "秋季:qiūjì", "所:suǒ", "这:Zhè", "了:le", "的:de", "已经:yǐjīng", "简章:jiǎnzhāng", "大学:dàxué", "公布:gōngbù"),
        correctAnswer = "这,所,大学,的,秋季,招生,简章,已经,公布,了",
        audioToSpeak = "这所大学的秋季招生简章已经公布了"
    ),
    Exercise(
        id = "u219_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "为了提高英语口语他报了周末补习班",
        targetPinyin = "Wèile tígāo Yīngyǔ kǒuyǔ tā bào le zhōumò bǔxí bān",
        targetTranslation = "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
        dialogueSpeakerText = "这所大学的秋季招生简章已经公布了",
        dialogueSpeakerPinyin = "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "班:bān", "他:tā", "周末:zhōumò", "补习:bǔxí", "口语:kǒuyǔ", "英语:Yīngyǔ", "报:bào", "提高:tígāo", "为了:Wèile"),
        correctAnswer = "为了,提高,英语,口语,他,报,了,周末,补习,班",
        audioToSpeak = "为了提高英语口语他报了周末补习班"
    ),
    Exercise(
        id = "u219_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这所大学的秋季招生简章已经公布了",
        targetPinyin = "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le",
        targetTranslation = "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
        sentenceWithBlank = "____ 所 大学 的 秋季 招生 简章 已经 公布 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了:le", "招生:zhāoshēng", "秋季:qiūjì"),
        correctAnswer = "这,了",
        audioToSpeak = "这所大学的秋季招生简章已经公布了"
    ),
    Exercise(
        id = "u219_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "为了提高英语口语他报了周末补习班",
        targetPinyin = "Wèile tígāo Yīngyǔ kǒuyǔ tā bào le zhōumò bǔxí bān",
        targetTranslation = "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
        sentenceWithBlank = "____ 提高 英语 口语 他 报 了 周末 补习 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("为了:Wèile", "班:bān", "了:le", "他:tā"),
        correctAnswer = "为了,班",
        audioToSpeak = "为了提高英语口语他报了周末补习班"
    ),
    Exercise(
        id = "u219_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招生",
        targetPinyin = "zhāoshēng",
        targetTranslation = "penerimaan siswa",
        correctAnswer = "penerimaan siswa",
        audioToSpeak = "招生",
        pictureOptions = listOf(
            PictureOption("u219_s6_p1_opt1_1", "penerimaan siswa", "", R.drawable.art_edu_school, true),
            PictureOption("u219_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u219_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u219_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补习",
        targetPinyin = "bǔxí",
        targetTranslation = "les / bimbingan belajar",
        correctAnswer = "les / bimbingan belajar",
        audioToSpeak = "补习",
        pictureOptions = listOf(
            PictureOption("u219_s6_p1_opt2_1", "les / bimbingan belajar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u219_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u219_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "套餐",
        targetPinyin = "tàocān",
        targetTranslation = "paket menu / paket layanan",
        correctAnswer = "paket menu / paket layanan",
        audioToSpeak = "套餐",
        pictureOptions = listOf(
            PictureOption("u219_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u219_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u219_s6_p1_q3_pc1_opt4", "paket menu / paket layanan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u219_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u219_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s6_p1_m3_1", "招生", "zhāoshēng", "penerimaan siswa"),
            MatchPairItem("u219_s6_p1_m3_2", "补习", "bǔxí", "les / bimbingan belajar"),
            MatchPairItem("u219_s6_p1_m3_3", "套餐", "tàocān", "paket menu / paket layanan")
        )
    ),

    Exercise(
        id = "u219_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penerimaan siswa",
        sentenceWithBlank = "招生 (________)",
        targetHanzi = "招生",
        targetPinyin = "zhāoshēng",
        correctAnswer = "zhaosheng",
        keyboardKeys = listOf("z", "h", "a", "o", "s", "e", "n", "g", "i", "u", "t", "l"),
        audioToSpeak = "招生"
    ),

    Exercise(
        id = "u219_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "les / bimbingan belajar",
        sentenceWithBlank = "补习 (________)",
        targetHanzi = "补习",
        targetPinyin = "bǔxí",
        correctAnswer = "buxi",
        keyboardKeys = listOf("b", "u", "x", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "补习"
    ),

    Exercise(
        id = "u219_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 大学 的 秋季 招生 简章 已经 公布 了",
        targetPinyin = "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le",
        targetTranslation = "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
        correctAnswer = "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
        audioToSpeak = "这所大学的秋季招生简章已经公布了",
        options = listOf(
            "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap."
        )
    ),

    Exercise(
        id = "u219_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 提高 英语 口语 他 报 了 周末 补习 班",
        targetPinyin = "Wèile tígāo Yīngyǔ kǒuyǔ tā bào le zhōumò bǔxí bān",
        targetTranslation = "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
        correctAnswer = "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
        illustrationRes = 0,
        audioToSpeak = "为了提高英语口语他报了周末补习班",
        options = listOf(
            "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
            "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
            "Paket makan siang berdua restoran ini sangat hemat.",
            "Saya baru ganti paket ponsel dengan kuota lebih besar."
        )
    ),

    Exercise(
        id = "u219_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
        targetHanzi = "这 所 大学 的 秋季 招生 简章 已经 公布 了",
        targetPinyin = "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le",
        wordChips = listOf("招生:zhāoshēng", "秋季:qiūjì", "所:suǒ", "这:Zhè", "了:le", "的:de", "已经:yǐjīng", "简章:jiǎnzhāng", "大学:dàxué", "公布:gōngbù"),
        correctAnswer = "这,所,大学,的,秋季,招生,简章,已经,公布,了",
        illustrationRes = 0,
        audioToSpeak = "这所大学的秋季招生简章已经公布了"
    ),

    Exercise(
        id = "u219_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
        targetHanzi = "为了 提高 英语 口语 他 报 了 周末 补习 班",
        targetPinyin = "Wèile tígāo Yīngyǔ kǒuyǔ tā bào le zhōumò bǔxí bān",
        wordChips = listOf("了:le", "班:bān", "他:tā", "周末:zhōumò", "补习:bǔxí", "口语:kǒuyǔ", "英语:Yīngyǔ", "报:bào", "提高:tígāo", "为了:Wèile"),
        correctAnswer = "为了,提高,英语,口语,他,报,了,周末,补习,班",
        audioToSpeak = "为了提高英语口语他报了周末补习班"
    )
)

val bab219Stage6Part2Exercises = listOf(
    Exercise(
        id = "u219_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补习",
        targetPinyin = "bǔxí",
        targetTranslation = "les / bimbingan belajar",
        correctAnswer = "les / bimbingan belajar",
        audioToSpeak = "补习",
        pictureOptions = listOf(
            PictureOption("u219_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u219_s6_p2_opt1_1", "les / bimbingan belajar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u219_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u219_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "套餐",
        targetPinyin = "tàocān",
        targetTranslation = "paket menu / paket layanan",
        correctAnswer = "paket menu / paket layanan",
        audioToSpeak = "套餐",
        pictureOptions = listOf(
            PictureOption("u219_s6_p2_opt2_1", "paket menu / paket layanan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u219_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u219_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u219_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u219_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招生",
        targetPinyin = "zhāoshēng",
        targetTranslation = "penerimaan siswa",
        correctAnswer = "penerimaan siswa",
        audioToSpeak = "招生",
        pictureOptions = listOf(
            PictureOption("u219_s6_p2_q3_pc1_opt2", "penerimaan siswa", "", R.drawable.art_edu_school, true),
            PictureOption("u219_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u219_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u219_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s6_p2_m3_1", "招生", "zhāoshēng", "penerimaan siswa"),
            MatchPairItem("u219_s6_p2_m3_2", "补习", "bǔxí", "les / bimbingan belajar"),
            MatchPairItem("u219_s6_p2_m3_3", "套餐", "tàocān", "paket menu / paket layanan")
        )
    ),

    Exercise(
        id = "u219_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "les / bimbingan belajar",
        sentenceWithBlank = "补习 (________)",
        targetHanzi = "补习",
        targetPinyin = "bǔxí",
        correctAnswer = "buxi",
        keyboardKeys = listOf("b", "u", "x", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "补习"
    ),

    Exercise(
        id = "u219_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paket menu / paket layanan",
        sentenceWithBlank = "套餐 (________)",
        targetHanzi = "套餐",
        targetPinyin = "tàocān",
        correctAnswer = "taocan",
        keyboardKeys = listOf("t", "a", "o", "c", "n", "e", "i", "u", "g", "h", "s", "l"),
        audioToSpeak = "套餐"
    ),

    Exercise(
        id = "u219_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 餐厅 的 双人 午餐 套餐 性价比 很 高",
        targetPinyin = "Zhèjiā cāntīng de shuāngrén wǔcān tàocān xìngjiàbǐ hěn gāo",
        targetTranslation = "Paket makan siang berdua restoran ini sangat hemat.",
        correctAnswer = "Paket makan siang berdua restoran ini sangat hemat.",
        audioToSpeak = "这家餐厅的双人午餐套餐性价比很高",
        options = listOf(
            "Paket makan siang berdua restoran ini sangat hemat.",
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
            "Kakak rajin belajar, dia panutan baik di mata saya."
        )
    ),

    Exercise(
        id = "u219_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 刚 换 了 一 个 流量 更 多 的 手机 套餐",
        targetPinyin = "Wǒ gāng huàn le yí gè liúliàng gèng duō de shǒujī tàocān",
        targetTranslation = "Saya baru ganti paket ponsel dengan kuota lebih besar.",
        correctAnswer = "Saya baru ganti paket ponsel dengan kuota lebih besar.",
        illustrationRes = 0,
        audioToSpeak = "我刚换了一个流量更多的手机套餐",
        options = listOf(
            "Saya baru ganti paket ponsel dengan kuota lebih besar.",
            "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan.",
            "Paket makan siang berdua restoran ini sangat hemat.",
            "Harap jaga rumput taman, jangan diinjak sembarangan."
        )
    ),

    Exercise(
        id = "u219_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paket makan siang berdua restoran ini sangat hemat.",
        targetHanzi = "这家 餐厅 的 双人 午餐 套餐 性价比 很 高",
        targetPinyin = "Zhèjiā cāntīng de shuāngrén wǔcān tàocān xìngjiàbǐ hěn gāo",
        wordChips = listOf("双人:shuāngrén", "的:de", "这家:Zhèjiā", "高:gāo", "套餐:tàocān", "性价比:xìngjiàbǐ", "很:hěn", "餐厅:cāntīng", "午餐:wǔcān"),
        correctAnswer = "这家,餐厅,的,双人,午餐,套餐,性价比,很,高",
        illustrationRes = 0,
        audioToSpeak = "这家餐厅的双人午餐套餐性价比很高"
    ),

    Exercise(
        id = "u219_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru ganti paket ponsel dengan kuota lebih besar.",
        targetHanzi = "我 刚 换 了 一 个 流量 更 多 的 手机 套餐",
        targetPinyin = "Wǒ gāng huàn le yí gè liúliàng gèng duō de shǒujī tàocān",
        wordChips = listOf("个:gè", "我:Wǒ", "的:de", "刚:gāng", "多:duō", "一:yí", "流量:liúliàng", "套餐:tàocān", "换:huàn", "手机:shǒujī", "更:gèng", "了:le"),
        correctAnswer = "我,刚,换,了,一,个,流量,更,多,的,手机,套餐",
        audioToSpeak = "我刚换了一个流量更多的手机套餐"
    )
)
