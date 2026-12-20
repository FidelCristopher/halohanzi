package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage5Part1Exercises = listOf(
    Exercise(
        id = "u100_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之前",
        targetPinyin = "zhīqián",
        targetTranslation = "sebelumnya",
        correctAnswer = "sebelumnya",
        audioToSpeak = "之前",
        pictureOptions = listOf(
            PictureOption("u100_s5_p1_opt1_1", "sebelumnya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u100_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u100_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u100_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u100_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum mengeluarkan produk ke pasar, pabrik wajib menyelesaikan seluruh uji mutu.",
        targetHanzi = "产品 上市 之前 ， 必须 通过 全部 质量 检测 。",
        targetPinyin = "Chǎnpǐn shàngshì zhīqián , bìxū tōngguò quánbù zhìliàng jiǎncè .",
        wordChips = listOf("产品:Chǎnpǐn", "上市:shàngshì", "之前:zhīqián", "，:,", "必须:bìxū", "通过:tōngguò", "全部:quánbù", "质量:zhìliàng", "检测:jiǎncè", "。:."),
        correctAnswer = "产品,上市,之前,，,必须,通过,全部,质量,检测,。",
        audioToSpeak = "产品上市之前，必须通过全部质量检测。"
    ),

    Exercise(
        id = "u100_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p1_m3_1", "之前", "zhīqián", "sebelumnya"),
            MatchPairItem("u100_s5_p1_m3_2", "值", "zhí", "bernilai / sepadan"),
            MatchPairItem("u100_s5_p1_m3_3", "检测", "jiǎncè", "uji kualitas"),
            MatchPairItem("u100_s5_p1_m3_4", "价值", "jiàzhí", "nilai guna")
        )
    ),

    Exercise(
        id = "u100_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya",
        sentenceWithBlank = "之前 (________)",
        targetHanzi = "之前",
        targetPinyin = "zhīqián",
        correctAnswer = "zhiqian",
        keyboardKeys = listOf("z", "h", "i", "q", "a", "n", "e", "o", "u", "g", "b", "d"),
        audioToSpeak = "之前"
    ),

    Exercise(
        id = "u100_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamera berkualitas tinggi ini sangat sepadan dengan harganya karena hasil fotonya tajam.",
        targetHanzi = "这款 相机 画质 出色 ， 花 这个 价钱 非常 值 。",
        targetPinyin = "Zhèkuǎn xiàngjī huàzhì chūsè , huā zhège jiàqian fēicháng zhí .",
        wordChips = listOf("这款:Zhèkuǎn", "相机:xiàngjī", "画质:huàzhì", "出色:chūsè", "，:,", "花:huā", "这个:zhège", "价钱:jiàqian", "非常:fēicháng", "值:zhí", "。:."),
        correctAnswer = "这款,相机,画质,出色,，,花,这个,价钱,非常,值,。",
        illustrationRes = 0,
        audioToSpeak = "这款相机画质出色，花这个价钱非常值。"
    ),

    Exercise(
        id = "u100_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做出 最终 选择 之前 ， 请 仔细 核对 各项 指标 。",
        targetPinyin = "Zuòchū zuìzhōng xuǎnzé zhīqián , qǐng zǐxì héduì gèxiàng zhǐbiāo .",
        targetTranslation = "Sebelum membuat pilihan akhir, harap periksa dengan cermat seluruh indikator.",
        correctAnswer = "Zuòchū zuìzhōng xuǎnzé zhīqián , qǐng zǐxì héduì gèxiàng zhǐbiāo .\n做出 最终 选择 之前 ， 请 仔细 核对 各项 指标 。",
        options = listOf(
            "Zuòchū zuìzhōng xuǎnzé zhīqián , qǐng zǐxì héduì gèxiàng zhǐbiāo .\n做出 最终 选择 之前 ， 请 仔细 核对 各项 指标 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "做出最终选择之前，请仔细核对各项指标。"
    ),

    Exercise(
        id = "u100_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值",
        targetPinyin = "zhí",
        targetTranslation = "bernilai / sepadan",
        correctAnswer = "bernilai / sepadan",
        audioToSpeak = "值",
        pictureOptions = listOf(
            PictureOption("u100_s5_p1_opt7_1", "bernilai / sepadan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u100_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u100_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u100_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u100_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernilai / sepadan",
        sentenceWithBlank = "值 (________)",
        targetHanzi = "值",
        targetPinyin = "zhí",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "值"
    ),

    Exercise(
        id = "u100_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu dan tenaga yang dicurahkan untuk meningkatkan mutu produk benar-benar sepadan.",
        targetHanzi = "为了 提升 品质 所 付出 的 一切 努力 都 很 值 。",
        targetPinyin = "Wèile tíshēng pǐnzhì suǒ fùchū de yíqiè nǔlì dōu hěn zhí .",
        wordChips = listOf("为了:Wèile", "提升:tíshēng", "品质:pǐnzhì", "所:suǒ", "付出:fùchū", "的:de", "一切:yíqiè", "努力:nǔlì", "都:dōu", "很:hěn", "值:zhí", "。:."),
        correctAnswer = "为了,提升,品质,所,付出,的,一切,努力,都,很,值,。",
        audioToSpeak = "为了提升品质所付出的一切努力都很值。"
    ),

    Exercise(
        id = "u100_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p1_m10_1", "之前", "zhīqián", "sebelum saat itu"),
            MatchPairItem("u100_s5_p1_m10_2", "值", "zhí", "layak / setimpal"),
            MatchPairItem("u100_s5_p1_m10_3", "指标", "zhǐbiāo", "indikator penilaian"),
            MatchPairItem("u100_s5_p1_m10_4", "画质", "huàzhì", "kualitas gambar")
        )
    )
)

val bab100Stage5Part2Exercises = listOf(
    Exercise(
        id = "u100_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        targetTranslation = "berat / bobot",
        correctAnswer = "berat / bobot",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u100_s5_p2_opt1_1", "berat / bobot", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u100_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u100_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u100_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laptop model baru ini beratnya jauh lebih ringan dibanding generasi sebelumnya.",
        targetHanzi = "新款 电脑 比 上一代 轻 很多 ， 携带 一点 不 重 。",
        targetPinyin = "Xīnkuǎn diànnǎo bǐ shàngyídài qīng hěnduō , xiédài yìdiǎn bú zhòng .",
        wordChips = listOf("新款:Xīnkuǎn", "电脑:diànnǎo", "比:bǐ", "上一代:shàngyídài", "轻:qīng", "很多:hěnduō", "，:,", "携带:xiédài", "一点:yìdiǎn", "不:bú", "重:zhòng", "。:."),
        correctAnswer = "新款,电脑,比,上一代,轻,很多,，,携带,一点,不,重,。",
        audioToSpeak = "新款电脑比上一代轻很多，携带一点不重。"
    ),

    Exercise(
        id = "u100_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p2_m3_1", "重", "zhòng", "berat / penting"),
            MatchPairItem("u100_s5_p2_m3_2", "准", "zhǔn", "akurat / tepat"),
            MatchPairItem("u100_s5_p2_m3_3", "精准", "jīngzhǔn", "sangat presisi"),
            MatchPairItem("u100_s5_p2_m3_4", "比重", "bǐzhòng", "proporsi bobot")
        )
    ),

    Exercise(
        id = "u100_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat / bobot",
        sentenceWithBlank = "重 (________)",
        targetHanzi = "重",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "s"),
        audioToSpeak = "重"
    ),

    Exercise(
        id = "u100_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Alat ukur digital ini memberikan hasil pengukuran yang sangat akurat dan dapat diandalkan.",
        targetHanzi = "这 台 精密 仪器 测量 出来 的 数据 非常 准 。",
        targetPinyin = "Zhè tái jīngmì yíqì cèliáng chūlái de shùjù fēicháng zhǔn .",
        wordChips = listOf("这:Zhè", "台:tái", "精密:jīngmì", "仪器:yíqì", "测量:cèliáng", "出来:chūlái", "的:de", "数据:shùjù", "非常:fēicháng", "准:zhǔn", "。:."),
        correctAnswer = "这,台,精密,仪器,测量,出来,的,数据,非常,准,。",
        illustrationRes = 0,
        audioToSpeak = "这台精密仪器测量出来的数据非常准。"
    ),

    Exercise(
        id = "u100_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 综合 评分 表 中 ， 创新 能力 所 占 比重 最 重 。",
        targetPinyin = "Zài zōnghé píngfēn biǎo zhōng , chuàngxīn nénglì suǒ zhàn bǐzhòng zuì zhòng .",
        targetTranslation = "Dalam tabel penilaian menyeluruh, kemampuan inovasi memiliki bobot paling berat.",
        correctAnswer = "Zài zōnghé píngfēn biǎo zhōng , chuàngxīn nénglì suǒ zhàn bǐzhòng zuì zhòng .\n在 综合 评分 表 中 ， 创新 能力 所 占 比重 最 重 。",
        options = listOf(
            "Zài zōnghé píngfēn biǎo zhōng , chuàngxīn nénglì suǒ zhàn bǐzhòng zuì zhòng .\n在 综合 评分 表 中 ， 创新 能力 所 占 比重 最 重 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "在综合评分表中，创新能力所占比重最重。"
    ),

    Exercise(
        id = "u100_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准",
        targetPinyin = "zhǔn",
        targetTranslation = "akurat / tepat",
        correctAnswer = "akurat / tepat",
        audioToSpeak = "准",
        pictureOptions = listOf(
            PictureOption("u100_s5_p2_opt7_1", "akurat / tepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u100_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u100_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u100_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u100_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akurat / tepat",
        sentenceWithBlank = "准 (________)",
        targetHanzi = "准",
        targetPinyin = "zhǔn",
        correctAnswer = "zhun",
        keyboardKeys = listOf("z", "h", "u", "n", "a", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "准"
    ),

    Exercise(
        id = "u100_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penilaian pakar itu sangat tepat sehingga langsung menemukan titik kelemahan utama.",
        targetHanzi = "专家 的 判断 非常 准 ， 一眼 看出 了 核心 问题 。",
        targetPinyin = "Zhuānjiā de pànduàn fēicháng zhǔn , yìyǎn kànchū le héxīn wèntí .",
        wordChips = listOf("专家:Zhuānjiā", "的:de", "判断:pànduàn", "非常:fēicháng", "准:zhǔn", "，:,", "一眼:yìyǎn", "看出:kànchū", "了:le", "核心:héxīn", "问题:wèntí", "。:."),
        correctAnswer = "专家,的,判断,非常,准,，,一眼,看出,了,核心,问题,。",
        audioToSpeak = "专家的判断非常准，一眼看出了核心问题。"
    ),

    Exercise(
        id = "u100_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s5_p2_m10_1", "重", "zhòng", "berbobot / berat"),
            MatchPairItem("u100_s5_p2_m10_2", "准", "zhǔn", "jitu / akurat"),
            MatchPairItem("u100_s5_p2_m10_3", "判断", "pànduàn", "penilaian / vonis"),
            MatchPairItem("u100_s5_p2_m10_4", "测量", "cèliáng", "mengukur")
        )
    )
)
