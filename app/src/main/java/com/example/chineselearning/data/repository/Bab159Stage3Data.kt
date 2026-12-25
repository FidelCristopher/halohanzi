package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage3Part1Exercises = listOf(
    Exercise(
        id = "u159_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        targetTranslation = "kualitas / mutu",
        correctAnswer = "kualitas / mutu",
        audioToSpeak = "品质",
        pictureOptions = listOf(
            PictureOption("u159_s3_p1_opt1_1", "kualitas / mutu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u159_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u159_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u159_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "企业",
        targetPinyin = "qǐyè",
        targetTranslation = "perusahaan / korporasi",
        correctAnswer = "perusahaan / korporasi",
        audioToSpeak = "企业",
        pictureOptions = listOf(
            PictureOption("u159_s3_p1_opt2_1", "perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u159_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u159_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u159_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s3_p1_m3_1", "品质", "pǐnzhì", "kualitas / mutu"),
            MatchPairItem("u159_s3_p1_m3_2", "企业", "qǐyè", "perusahaan / korporasi"),
            MatchPairItem("u159_s3_p1_m3_3", "设备", "shèbèi", "peralatan / perangkat"),
            MatchPairItem("u159_s3_p1_m3_4", "生产", "shēngchǎn", "memproduksi")
        )
    ),

    Exercise(
        id = "u159_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualitas / mutu",
        sentenceWithBlank = "品质 (________)",
        targetHanzi = "品质",
        targetPinyin = "pǐnzhì",
        correctAnswer = "pinzhi",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "q", "y", "e", "s", "b", "c", "a"),
        audioToSpeak = "品质"
    ),

    Exercise(
        id = "u159_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perusahaan / korporasi",
        sentenceWithBlank = "企业 (________)",
        targetHanzi = "企业",
        targetPinyin = "qǐyè",
        correctAnswer = "qiye",
        keyboardKeys = listOf("q", "i", "y", "e", "p", "n", "z", "h", "s", "b", "c", "a"),
        audioToSpeak = "企业"
    ),

    Exercise(
        id = "u159_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "卓越 的 产品 品质 是 赢得 顾客 信任 的 根本 。",
        targetPinyin = "Zhuóyuè de chǎnpǐn pǐnzhì shì yíngdé gùkè xìnrèn de gēnběn .",
        targetTranslation = "Kualitas produk yang unggul adalah fondasi untuk meraih kepercayaan pelanggan.",
        correctAnswer = "Zhuóyuè de chǎnpǐn pǐnzhì shì yíngdé gùkè xìnrèn de gēnběn .\n卓越 的 产品 品质 是 赢得 顾客 信任 的 根本 。",
        options = listOf(
            "Zhuóyuè de chǎnpǐn pǐnzhì shì yíngdé gùkè xìnrèn de gēnběn .\n卓越 的 产品 品质 是 赢得 顾客 信任 的 根本 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "卓越的产品品质是赢得顾客信任的根本。"
    ),

    Exercise(
        id = "u159_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 绿色 制造 企业 积极 履行 社会 环保 责任 。",
        targetPinyin = "Zhè jiā lǜsè zhìzào qǐyè jījí lǚxíng shèhuì huánbǎo zérèn .",
        targetTranslation = "Perusahaan manufaktur hijau ini aktif menjalankan tanggung jawab lingkungan sosial.",
        correctAnswer = "Zhè jiā lǜsè zhìzào qǐyè jījí lǚxíng shèhuì huánbǎo zérèn .\n这 家 绿色 制造 企业 积极 履行 社会 环保 责任 。",
        options = listOf(
            "Zhè jiā lǜsè zhìzào qǐyè jījí lǚxíng shèhuì huánbǎo zérèn .\n这 家 绿色 制造 企业 积极 履行 社会 环保 责任 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这家绿色制造企业积极履行社会环保责任。"
    ),

    Exercise(
        id = "u159_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita tidak boleh mengorbankan mutu demi mengejar kecepatan semata.",
        targetHanzi = "不能 为了 速度 而 降低 产品 品质 。",
        targetPinyin = "Bùnéng wèile sùdù ér jiàngdī chǎnpǐn pǐnzhì .",
        wordChips = listOf("不能:Bùnéng", "为了:wèile", "速度:sùdù", "而:ér", "降低:jiàngdī", "产品:chǎnpǐn", "品质:pǐnzhì", "。:."),
        correctAnswer = "不能,为了,速度,而,降低,产品,品质,。",
        illustrationRes = 0,
        audioToSpeak = "不能为了速度而降低产品品质。"
    ),

    Exercise(
        id = "u159_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kejujuran dan ketekunan adalah kualitas terpuji yang paling berharga.",
        targetHanzi = "诚实 守信 是 最 宝贵 的 道德 品质 。",
        targetPinyin = "Chéngshí shǒuxìn shì zuì bǎoguì de dàodé pǐnzhì .",
        wordChips = listOf("诚实:Chéngshí", "守信:shǒuxìn", "是:shì", "最:zuì", "宝贵:bǎoguì", "的:de", "道德:dàodé", "品质:pǐnzhì", "。:."),
        correctAnswer = "诚实,守信,是,最,宝贵,的,道德,品质,。",
        audioToSpeak = "诚实守信是最宝贵的道德品质。"
    ),

    Exercise(
        id = "u159_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Inovasi teknologi memberi perusahaan daya saing jangka panjang.",
        targetHanzi = "技术 创新 为 企业 带来 长远 竞争 力 。",
        targetPinyin = "Jìshù chuàngxīn wèi qǐyè dàilái chángyuǎn jìngzhēng lì .",
        wordChips = listOf("技术:Jìshù", "创新:chuàngxīn", "为:wèi", "企业:qǐyè", "带来:dàilái", "长远:chángyuǎn", "竞争:jìngzhēng", "力:lì", "。:."),
        correctAnswer = "技术,创新,为,企业,带来,长远,竞争,力,。",
        audioToSpeak = "技术创新为企业带来长远竞争力。"
    )
)

val bab159Stage3Part2Exercises = listOf(
    Exercise(
        id = "u159_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        targetTranslation = "peralatan / perangkat",
        correctAnswer = "peralatan / perangkat",
        audioToSpeak = "设备",
        pictureOptions = listOf(
            PictureOption("u159_s3_p2_opt1_1", "peralatan / perangkat", "", R.drawable.art_digi_internet, true),
            PictureOption("u159_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u159_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u159_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u159_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        targetTranslation = "memproduksi",
        correctAnswer = "memproduksi",
        audioToSpeak = "生产",
        pictureOptions = listOf(
            PictureOption("u159_s3_p2_opt2_1", "memproduksi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u159_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u159_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u159_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u159_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s3_p2_m3_1", "设备", "shèbèi", "peralatan / perangkat"),
            MatchPairItem("u159_s3_p2_m3_2", "生产", "shēngchǎn", "memproduksi"),
            MatchPairItem("u159_s3_p2_m3_3", "品质", "pǐnzhì", "kualitas / mutu"),
            MatchPairItem("u159_s3_p2_m3_4", "企业", "qǐyè", "perusahaan / korporasi")
        )
    ),

    Exercise(
        id = "u159_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peralatan / perangkat",
        sentenceWithBlank = "设备 (________)",
        targetHanzi = "设备",
        targetPinyin = "shèbèi",
        correctAnswer = "shebei",
        keyboardKeys = listOf("s", "h", "e", "b", "i", "n", "g", "c", "a", "p", "z", "q"),
        audioToSpeak = "设备"
    ),

    Exercise(
        id = "u159_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memproduksi",
        sentenceWithBlank = "生产 (________)",
        targetHanzi = "生产",
        targetPinyin = "shēngchǎn",
        correctAnswer = "shengchan",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "a", "b", "i", "p", "z", "q"),
        audioToSpeak = "生产"
    ),

    Exercise(
        id = "u159_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "车间 里 的 自动化 设备 每 周 都 进行 定期 维护 。",
        targetPinyin = "Chējiān lǐ de zìdònghuà shèbèi měi zhōu dōu jìnxíng dìngqī wéihù .",
        targetTranslation = "Peralatan otomatis di bengkel produksi dirawat secara berkala setiap pekan.",
        correctAnswer = "Chējiān lǐ de zìdònghuà shèbèi měi zhōu dōu jìnxíng dìngqī wéihù .\n车间 里 的 自动化 设备 每 周 都 进行 定期 维护 。",
        options = listOf(
            "Chējiān lǐ de zìdònghuà shèbèi měi zhōu dōu jìnxíng dìngqī wéihù .\n车间 里 的 自动化 设备 每 周 都 进行 定期 维护 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "车间里的自动化设备每周都进行定期维护。"
    ),

    Exercise(
        id = "u159_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 绿色 生产 线 极大 减少 了 能源 消耗 。",
        targetPinyin = "Zhè tiáo lǜsè shēngchǎn xiàn jídà jiǎnshǎo le néngyuán xiāohào .",
        targetTranslation = "Jalur produksi hijau ini sangat mengurangi konsumsi energi.",
        correctAnswer = "Zhè tiáo lǜsè shēngchǎn xiàn jídà jiǎnshǎo le néngyuán xiāohào .\n这 条 绿色 生产 线 极大 减少 了 能源 消耗 。",
        options = listOf(
            "Zhè tiáo lǜsè shēngchǎn xiàn jídà jiǎnshǎo le néngyuán xiāohào .\n这 条 绿色 生产 线 极大 减少 了 能源 消耗 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这条绿色生产线极大减少了能源消耗。"
    ),

    Exercise(
        id = "u159_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik ini memproduksi perlengkapan olahraga yang ramah lingkungan.",
        targetHanzi = "这 家 工厂 专门 生产 环保 运动 器材 。",
        targetPinyin = "Zhè jiā gōngchǎng zhuānmén shēngchǎn huánbǎo yùndòng qìcái .",
        wordChips = listOf("这:Zhè", "家:jiā", "工厂:gōngchǎng", "专门:zhuānmén", "生产:shēngchǎn", "环保:huánbǎo", "运动:yùndòng", "器材:qìcái", "。:."),
        correctAnswer = "这,家,工厂,专门,生产,环保,运动,器材,。",
        illustrationRes = 0,
        audioToSpeak = "这家工厂专门生产环保运动器材。"
    ),

    Exercise(
        id = "u159_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laboratorium ini dilengkapi dengan perangkat eksperimen paling mutakhir.",
        targetHanzi = "实验室 配备 了 最 先进 的 检测 设备 。",
        targetPinyin = "Shíyànshì pèibèi le zuì xiānjìn de jiǎncè shèbèi .",
        wordChips = listOf("实验室:Shíyànshì", "配备:pèibèi", "了:le", "最:zuì", "先进:xiānjìn", "的:de", "检测:jiǎncè", "设备:shèbèi", "。:."),
        correctAnswer = "实验室,配备,了,最,先进,的,检测,设备,。",
        audioToSpeak = "实验室配备了最先进的检测设备。"
    ),

    Exercise(
        id = "u159_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keselamatan kerja adalah prinsip utama yang wajib dijaga saat memproduksi.",
        targetHanzi = "安全 生产 是 企业 发展 的 首要 原则 。",
        targetPinyin = "Ānquán shēngchǎn shì qǐyè fāzhǎn de shǒuyào yuánzé .",
        wordChips = listOf("安全:Ānquán", "生产:shēngchǎn", "是:shì", "企业:qǐyè", "发展:fāzhǎn", "的:de", "首要:shǒuyào", "原则:yuánzé", "。:."),
        correctAnswer = "安全,生产,是,企业,发展,的,首要,原则,。",
        audioToSpeak = "安全生产是企业发展的首要原则。"
    )
)
