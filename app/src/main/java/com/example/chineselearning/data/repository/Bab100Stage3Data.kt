package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage3Part1Exercises = listOf(
    Exercise(
        id = "u100_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区别",
        targetPinyin = "qūbié",
        targetTranslation = "perbedaan / membedakan",
        correctAnswer = "perbedaan / membedakan",
        audioToSpeak = "区别",
        pictureOptions = listOf(
            PictureOption("u100_s3_p1_opt1_1", "perbedaan / membedakan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u100_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u100_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u100_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua model ponsel ini tampilannya mirip, tetapi perbedaan daya baterainya sangat nyata.",
        targetHanzi = "这 两款 手机 外观 相似 ， 但 续航 区别 很 明显 。",
        targetPinyin = "Zhè liǎngkuǎn shǒujī wàiguān xiāngsì , dàn xùháng qūbié hěn míngxiǎn .",
        wordChips = listOf("这:Zhè", "两款:liǎngkuǎn", "手机:shǒujī", "外观:wàiguān", "相似:xiāngsì", "，:,", "但:dàn", "续航:xùháng", "区别:qūbié", "很:hěn", "明显:míngxiǎn", "。:."),
        correctAnswer = "这,两款,手机,外观,相似,，,但,续航,区别,很,明显,。",
        audioToSpeak = "这两款手机外观相似，但续航区别很明显。"
    ),

    Exercise(
        id = "u100_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p1_m3_1", "区别", "qūbié", "perbedaan"),
            MatchPairItem("u100_s3_p1_m3_2", "缺", "quē", "kekurangan"),
            MatchPairItem("u100_s3_p1_m3_3", "相似", "xiāngsì", "mirip / serupa"),
            MatchPairItem("u100_s3_p1_m3_4", "缺点", "quēdiǎn", "kelemahan")
        )
    ),

    Exercise(
        id = "u100_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan / membedakan",
        sentenceWithBlank = "区别 (________)",
        targetHanzi = "区别",
        targetPinyin = "qūbié",
        correctAnswer = "qubie",
        keyboardKeys = listOf("q", "u", "b", "i", "e", "a", "o", "n", "g", "d", "h", "s"),
        audioToSpeak = "区别"
    ),

    Exercise(
        id = "u100_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana ini idenya kreatif, hanya saja masih kekurangan data pendukung yang akurat.",
        targetHanzi = "这个 方案 创意 突出 ， 就是 缺 关键 数据 支撑 。",
        targetPinyin = "Zhège fāngàn chuàngyì tūchū , jiùshì quē guānjiàn shùjù zhīchēng .",
        wordChips = listOf("这个:Zhège", "方案:fāngàn", "创意:chuàngyì", "突出:tūchū", "，:,", "就是:jiùshì", "缺:quē", "关键:guānjiàn", "数据:shùjù", "支撑:zhīchēng", "。:."),
        correctAnswer = "这个,方案,创意,突出,，,就是,缺,关键,数据,支撑,。",
        illustrationRes = 0,
        audioToSpeak = "这个方案创意突出，就是缺关键数据支撑。"
    ),

    Exercise(
        id = "u100_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 对比 实验 ， 我们 弄清 了 两 种 工艺 的 区别 。",
        targetPinyin = "Tōngguò duìbǐ shíyàn , wǒmen nòngqīng le liǎng zhǒng gōngyì de qūbié .",
        targetTranslation = "Melalui eksperimen perbandingan, kami memahami jelas perbedaan kedua teknik produksi.",
        correctAnswer = "Tōngguò duìbǐ shíyàn , wǒmen nòngqīng le liǎng zhǒng gōngyì de qūbié .\n通过 对比 实验 ， 我们 弄清 了 两 种 工艺 的 区别 。",
        options = listOf(
            "Tōngguò duìbǐ shíyàn , wǒmen nòngqīng le liǎng zhǒng gōngyì de qūbié .\n通过 对比 实验 ， 我们 弄清 了 两 种 工艺 的 区别 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "通过对比实验，我们弄清了两种工艺的区别。"
    ),

    Exercise(
        id = "u100_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺",
        targetPinyin = "quē",
        targetTranslation = "kekurangan",
        correctAnswer = "kekurangan",
        audioToSpeak = "缺",
        pictureOptions = listOf(
            PictureOption("u100_s3_p1_opt7_1", "kekurangan", "", R.drawable.art_log_question, true),
            PictureOption("u100_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u100_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u100_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u100_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan",
        sentenceWithBlank = "缺 (________)",
        targetHanzi = "缺",
        targetPinyin = "quē",
        correctAnswer = "que",
        keyboardKeys = listOf("q", "u", "e", "a", "i", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "缺"
    ),

    Exercise(
        id = "u100_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Produk bagus tidak boleh kekurangan inovasi desain maupun keandalan mutu.",
        targetHanzi = "好 产品 既 不能 缺 创新 设计 ， 也 不能 缺 品质 。",
        targetPinyin = "Hǎo chǎnpǐn jì bùnéng quē chuàngxīn shèjì , yě bùnéng quē pǐnzhì .",
        wordChips = listOf("好:Hǎo", "产品:chǎnpǐn", "既:jì", "不能:bùnéng", "缺:quē", "创新:chuàngxīn", "设计:shèjì", "，:,", "也:yě", "不能:bùnéng", "缺:quē", "品质:pǐnzhì", "。:."),
        correctAnswer = "好,产品,既,不能,缺,创新,设计,，,也,不能,缺,品质,。",
        audioToSpeak = "好产品既不能缺创新设计，也不能缺品质。"
    ),

    Exercise(
        id = "u100_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p1_m10_1", "区别", "qūbié", "membedakan"),
            MatchPairItem("u100_s3_p1_m10_2", "缺", "quē", "kurang / belum ada"),
            MatchPairItem("u100_s3_p1_m10_3", "品质", "pǐnzhì", "kualitas mutu"),
            MatchPairItem("u100_s3_p1_m10_4", "工艺", "gōngyì", "teknik pengerjaan")
        )
    )
)

val bab100Stage3Part2Exercises = listOf(
    Exercise(
        id = "u100_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        targetTranslation = "ciri khas / karakteristik",
        correctAnswer = "ciri khas / karakteristik",
        audioToSpeak = "特点",
        pictureOptions = listOf(
            PictureOption("u100_s3_p2_opt1_1", "ciri khas / karakteristik", "", R.drawable.art_eval_trophy, true),
            PictureOption("u100_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u100_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u100_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u100_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ciri khas paling menonjol dari alat ini adalah pengoperasian sederhana dan hemat daya.",
        targetHanzi = "这款 机器 最 突出 的 特点 是 节能 又 易用 。",
        targetPinyin = "Zhèkuǎn jīqì zuì tūchū de tèdiǎn shì jiénéng yòu yìyòng .",
        wordChips = listOf("这款:Zhèkuǎn", "机器:jīqì", "最:zuì", "突出:tūchū", "的:de", "特点:tèdiǎn", "是:shì", "节能:jiénéng", "又:yòu", "易用:yìyòng", "。:."),
        correctAnswer = "这款,机器,最,突出,的,特点,是,节能,又,易用,。",
        audioToSpeak = "这款机器最突出的特点是节能又易用。"
    ),

    Exercise(
        id = "u100_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p2_m3_1", "特点", "tèdiǎn", "ciri khas / fitur"),
            MatchPairItem("u100_s3_p2_m3_2", "同样", "tóngyàng", "sama / serupa"),
            MatchPairItem("u100_s3_p2_m3_3", "节能", "jiénéng", "hemat energi"),
            MatchPairItem("u100_s3_p2_m3_4", "服务", "fúwù", "pelayanan")
        )
    ),

    Exercise(
        id = "u100_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ciri khas / karakteristik",
        sentenceWithBlank = "特点 (________)",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        correctAnswer = "tedian",
        keyboardKeys = listOf("t", "e", "d", "i", "a", "n", "o", "u", "g", "b", "h", "s"),
        audioToSpeak = "特点"
    ),

    Exercise(
        id = "u100_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam menilai restoran, cita rasa penting, tetapi kebersihan lingkungan sama pentingnya.",
        targetHanzi = "评价 餐厅 时 ， 味道 重要 ， 环境 卫生 同样 重要 。",
        targetPinyin = "Píngjià cāntīng shí , wèidào zhòngyào , huánjìng wèishēng tóngyàng zhòngyào .",
        wordChips = listOf("评价:Píngjià", "餐厅:cāntīng", "时:shí", "，:,", "味道:wèidào", "重要:zhòngyào", "，:,", "环境:huánjìng", "卫生:wèishēng", "同样:tóngyàng", "重要:zhòngyào", "。:."),
        correctAnswer = "评价,餐厅,时,，,味道,重要,，,环境,卫生,同样,重要,。",
        illustrationRes = 0,
        audioToSpeak = "评价餐厅时，味道重要，环境卫生同样重要。"
    ),

    Exercise(
        id = "u100_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 种 学习 方法 各 有 特点 ， 适合 自己 才 最好 。",
        targetPinyin = "Měi zhǒng xuéxí fāngfǎ gè yǒu tèdiǎn , shìhé zìjǐ cái zuìhǎo .",
        targetTranslation = "Setiap metode belajar punya ciri khas masing-masing, yang cocok bagi diri sendiri adalah yang terbaik.",
        correctAnswer = "Měi zhǒng xuéxí fāngfǎ gè yǒu tèdiǎn , shìhé zìjǐ cái zuìhǎo .\n每 种 学习 方法 各 有 特点 ， 适合 自己 才 最好 。",
        options = listOf(
            "Měi zhǒng xuéxí fāngfǎ gè yǒu tèdiǎn , shìhé zìjǐ cái zuìhǎo .\n每 种 学习 方法 各 有 特点 ， 适合 自己 才 最好 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "每种学习方法各有特点，适合自己才最好。"
    ),

    Exercise(
        id = "u100_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同样",
        targetPinyin = "tóngyàng",
        targetTranslation = "sama / serupa",
        correctAnswer = "sama / serupa",
        audioToSpeak = "同样",
        pictureOptions = listOf(
            PictureOption("u100_s3_p2_opt7_1", "sama / serupa", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u100_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u100_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama / serupa",
        sentenceWithBlank = "同样 (________)",
        targetHanzi = "同样",
        targetPinyin = "tóngyàng",
        correctAnswer = "tongyang",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d", "s"),
        audioToSpeak = "同样"
    ),

    Exercise(
        id = "u100_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan harga yang sama, merek ini menawarkan garansi lebih panjang dan mutu stabil.",
        targetHanzi = "在 同样 价位 下 ， 这个 品牌 的 质量 更 稳定 。",
        targetPinyin = "Zài tóngyàng jiàwèi xià , zhège pǐnpái de zhìliàng gèng wěndìng .",
        wordChips = listOf("在:Zài", "同样:tóngyàng", "价位:jiàwèi", "下:xià", "，:,", "这个:zhège", "品牌:pǐnpái", "的:de", "质量:zhìliàng", "更:gèng", "稳定:wěndìng", "。:."),
        correctAnswer = "在,同样,价位,下,，,这个,品牌,的,质量,更,稳定,。",
        audioToSpeak = "在同样价位下，这个品牌的质量更稳定。"
    ),

    Exercise(
        id = "u100_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s3_p2_m10_1", "特点", "tèdiǎn", "keistimewaan"),
            MatchPairItem("u100_s3_p2_m10_2", "同样", "tóngyàng", "sama halnya"),
            MatchPairItem("u100_s3_p2_m10_3", "品牌", "pǐnpái", "merek"),
            MatchPairItem("u100_s3_p2_m10_4", "价位", "jiàwèi", "kisaran harga")
        )
    )
)
