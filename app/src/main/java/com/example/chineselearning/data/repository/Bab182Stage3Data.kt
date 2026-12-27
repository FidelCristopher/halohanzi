package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage3Part1Exercises = listOf(
    Exercise(
        id = "u182_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及",
        targetPinyin = "jí",
        targetTranslation = "serta / dan / mencapai",
        correctAnswer = "serta / dan / mencapai",
        audioToSpeak = "及",
        pictureOptions = listOf(
            PictureOption("u182_s3_p1_opt1_1", "serta / dan / mencapai", "", R.drawable.art_etq_bow, true),
            PictureOption("u182_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        targetTranslation = "mendekati / hampir",
        correctAnswer = "mendekati / hampir",
        audioToSpeak = "接近",
        pictureOptions = listOf(
            PictureOption("u182_s3_p1_opt2_1", "mendekati / hampir", "", R.drawable.art_pos_front, true),
            PictureOption("u182_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u182_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s3_p1_m3_1", "及", "jí", "serta / dan / mencapai"),
            MatchPairItem("u182_s3_p1_m3_2", "接近", "jiējìn", "mendekati / hampir"),
            MatchPairItem("u182_s3_p1_m3_3", "类", "lèi", "jenis / kategori"),
            MatchPairItem("u182_s3_p1_m3_4", "连接", "liánjiē", "menghubungkan")
        )
    ),

    Exercise(
        id = "u182_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serta / dan / mencapai",
        sentenceWithBlank = "及 (________)",
        targetHanzi = "及",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "及"
    ),

    Exercise(
        id = "u182_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendekati / hampir",
        sentenceWithBlank = "接近 (________)",
        targetHanzi = "接近",
        targetPinyin = "jiējìn",
        correctAnswer = "jiejin",
        keyboardKeys = listOf("j", "i", "e", "n", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "接近"
    ),

    Exercise(
        id = "u182_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 携带 身份证 及 相关 证明 材料 来 办理 。",
        targetPinyin = "Qǐng xiédài shēnfènzhèng jí xiāngguān zhèngmíng cáiliào lái bànlǐ .",
        targetTranslation = "Harap bawa KTP serta dokumen pendukung terkait untuk mengurusnya.",
        correctAnswer = "Harap bawa KTP serta dokumen pendukung terkait untuk mengurusnya.",
        audioToSpeak = "请携带身份证及相关证明材料来办理。",
        options = listOf(
            "Harap bawa KTP serta dokumen pendukung terkait untuk mengurusnya.",
            "Sekarang sudah mendekati tengah malam, ayo cepat tidur.",
            "Saya suka membaca buku kategori sejarah dan biografi.",
            "Jembatan megah ini menghubungkan dua pulau besar."
        )
    ),

    Exercise(
        id = "u182_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 已经 接近 中午 了 ， 我们 先 去 吃 午饭 吧 。",
        targetPinyin = "Xiànzài yǐjīng jiējìn zhōngwǔ le , wǒmen xiān qù chī wǔfàn ba .",
        targetTranslation = "Sekarang sudah mendekati tengah hari, ayo kita makan siang dulu.",
        correctAnswer = "Sekarang sudah mendekati tengah hari, ayo kita makan siang dulu.",
        illustrationRes = 0,
        audioToSpeak = "现在已经接近中午了，我们先去吃午饭吧。",
        options = listOf(
            "Sekarang sudah mendekati tengah hari, ayo kita makan siang dulu.",
            "Peserta beserta keluarganya diundang hadir di acara malam.",
            "Sampah rumah tangga sebaiknya dipilah sesuai kategorinya.",
            "Ponsel saya tidak bisa terhubung ke jaringan Wi-Fi."
        )
    ),

    Exercise(
        id = "u182_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Layanan ini dibuka gratis bagi pelajar serta lansia pensiunan.",
        targetHanzi = "这 项 服务 面向 学生 及 退休 老人 免费 开放 。",
        targetPinyin = "Zhè xiàng fúwù miànxiàng xuésheng jí tuìxiū lǎorén miǎnfèi kāifàng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "服务:fúwù", "面向:miànxiàng", "学生:xuésheng", "及:jí", "退休:tuìxiū", "老人:lǎorén", "免费:miǎnfèi", "开放:kāifàng", "。:."),
        correctAnswer = "这,项,服务,面向,学生,及,退休,老人,免费,开放,。",
        illustrationRes = 0,
        audioToSpeak = "这项服务面向学生及退休老人免费开放。"
    ),

    Exercise(
        id = "u182_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemikiran mereka berdua sebenarnya sangat berdekatan.",
        targetHanzi = "他们 两 个 的 想法 其实 非常 接近 。",
        targetPinyin = "Tāmen liǎng ge de xiǎngfǎ qíshí fēicháng jiējìn .",
        wordChips = listOf("他们:Tāmen", "两:liǎng", "个:ge", "的:de", "想法:xiǎngfǎ", "其实:qíshí", "非常:fēicháng", "接近:jiējìn", "。:."),
        correctAnswer = "他们,两,个,的,想法,其实,非常,接近,。",
        audioToSpeak = "他们两个的想法其实非常接近。"
    ),

    Exercise(
        id = "u182_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Progres proyek sudah mendekati tahap akhir.",
        targetHanzi = "项目 进度 已经 接近 尾声 了 。",
        targetPinyin = "Xiàngmù jìndù yǐjīng jiējìn wěishēng le .",
        wordChips = listOf("项目:Xiàngmù", "进度:jìndù", "已经:yǐjīng", "接近:jiējìn", "尾声:wěishēng", "了:le", "。:."),
        correctAnswer = "项目,进度,已经,接近,尾声,了,。",
        audioToSpeak = "项目进度已经接近尾声了。"
    )
)

val bab182Stage3Part2Exercises = listOf(
    Exercise(
        id = "u182_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类",
        targetPinyin = "lèi",
        targetTranslation = "jenis / kategori",
        correctAnswer = "jenis / kategori",
        audioToSpeak = "类",
        pictureOptions = listOf(
            PictureOption("u182_s3_p2_opt1_1", "jenis / kategori", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u182_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u182_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连接",
        targetPinyin = "liánjiē",
        targetTranslation = "menghubungkan",
        correctAnswer = "menghubungkan",
        audioToSpeak = "连接",
        pictureOptions = listOf(
            PictureOption("u182_s3_p2_opt2_1", "menghubungkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u182_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u182_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s3_p2_m3_1", "及", "jí", "serta / dan / mencapai"),
            MatchPairItem("u182_s3_p2_m3_2", "接近", "jiējìn", "mendekati / hampir"),
            MatchPairItem("u182_s3_p2_m3_3", "类", "lèi", "jenis / kategori"),
            MatchPairItem("u182_s3_p2_m3_4", "连接", "liánjiē", "menghubungkan")
        )
    ),

    Exercise(
        id = "u182_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis / kategori",
        sentenceWithBlank = "类 (________)",
        targetHanzi = "类",
        targetPinyin = "lèi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "类"
    ),

    Exercise(
        id = "u182_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghubungkan",
        sentenceWithBlank = "连接 (________)",
        targetHanzi = "连接",
        targetPinyin = "liánjiē",
        correctAnswer = "lianjie",
        keyboardKeys = listOf("l", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "连接"
    ),

    Exercise(
        id = "u182_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书店 把 图书 分成 了 文学 、 科技 等 几 大 类 。",
        targetPinyin = "Shūdiàn bǎ túshū fēnchéng le wénxué , kējì děng jǐ dà lèi .",
        targetTranslation = "Toko buku membagi buku menjadi beberapa kategori besar seperti sastra dan teknologi.",
        correctAnswer = "Toko buku membagi buku menjadi beberapa kategori besar seperti sastra dan teknologi.",
        audioToSpeak = "书店把图书分成了文学、科技等几大类。",
        options = listOf(
            "Toko buku membagi buku menjadi beberapa kategori besar seperti sastra dan teknologi.",
            "Kereta cepat menghubungkan kota pesisir dan pedalaman.",
            "Harap baca syarat serta ketentuan sebelum mendaftar.",
            "Suhu siang ini hampir mencapai tiga puluh lima derajat."
        )
    ),

    Exercise(
        id = "u182_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 大桥 把 河 的 两岸 紧密 地 连接 起来 。",
        targetPinyin = "Zhè zuò dàqiáo bǎ hé de liǎng'àn jǐnmì de liánjiē qǐlái .",
        targetTranslation = "Jembatan besar ini menghubungkan kedua tepi sungai dengan erat.",
        correctAnswer = "Jembatan besar ini menghubungkan kedua tepi sungai dengan erat.",
        illustrationRes = 0,
        audioToSpeak = "这座大桥把河的两岸紧密地连接起来。",
        options = listOf(
            "Jembatan besar ini menghubungkan kedua tepi sungai dengan erat.",
            "Olahraga jenis ini sangat cocok untuk segala usia.",
            "Dokumen serta lampirannya sudah saya kirim lewat email.",
            "Waktu keberangkatan sudah semakin dekat."
        )
    ),

    Exercise(
        id = "u182_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya biasanya paling suka menonton film dokumenter kategori sejarah.",
        targetHanzi = "我 平时 最 喜欢 看 历史 类 的 纪录片 。",
        targetPinyin = "Wǒ píngshí zuì xǐhuan kàn lìshǐ lèi de jìlùpiàn .",
        wordChips = listOf("我:Wǒ", "平时:píngshí", "最:zuì", "喜欢:xǐhuan", "看:kàn", "历史:lìshǐ", "类:lèi", "的:de", "纪录片:jìlùpiàn", "。:."),
        correctAnswer = "我,平时,最,喜欢,看,历史,类,的,纪录片,。",
        illustrationRes = 0,
        audioToSpeak = "我平时最喜欢看历史类的纪录片。"
    ),

    Exercise(
        id = "u182_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong cek apakah komputer sudah terhubung ke internet dengan baik.",
        targetHanzi = "请 检查 一下 电脑 是否 已经 连接 好 网络 。",
        targetPinyin = "Qǐng jiǎnchá yíxià diànnǎo shìfǒu yǐjīng liánjiē hǎo wǎngluò .",
        wordChips = listOf("请:Qǐng", "检查:jiǎnchá", "一下:yíxià", "电脑:diànnǎo", "是否:shìfǒu", "已经:yǐjīng", "连接:liánjiē", "好:hǎo", "网络:wǎngluò", "。:."),
        correctAnswer = "请,检查,一下,电脑,是否,已经,连接,好,网络,。",
        audioToSpeak = "请检查一下电脑是否已经连接好网络。"
    ),

    Exercise(
        id = "u182_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Earphone Bluetooth langsung terhubung dengan ponsel.",
        targetHanzi = "蓝牙 耳机 很 快 就 连接 上 了 手机 。",
        targetPinyin = "Lányá ěrjī hěn kuài jiù liánjiē shàng le shǒujī .",
        wordChips = listOf("蓝牙:Lányá", "耳机:ěrjī", "很:hěn", "快:kuài", "就:jiù", "连接:liánjiē", "上:shàng", "了:le", "手机:shǒujī", "。:."),
        correctAnswer = "蓝牙,耳机,很,快,就,连接,上,了,手机,。",
        audioToSpeak = "蓝牙耳机很快就连接上了手机。"
    )
)
