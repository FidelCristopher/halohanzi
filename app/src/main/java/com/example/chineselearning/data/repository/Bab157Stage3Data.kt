package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage3Part1Exercises = listOf(
    Exercise(
        id = "u157_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        targetTranslation = "bekerja sama",
        correctAnswer = "bekerja sama",
        audioToSpeak = "合作",
        pictureOptions = listOf(
            PictureOption("u157_s3_p1_opt1_1", "bekerja sama", "", R.drawable.art_two_friends, true),
            PictureOption("u157_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u157_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u157_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        targetTranslation = "berkumpul",
        correctAnswer = "berkumpul",
        audioToSpeak = "集合",
        pictureOptions = listOf(
            PictureOption("u157_s3_p1_opt2_1", "berkumpul", "", R.drawable.art_edu_school, true),
            PictureOption("u157_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u157_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u157_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s3_p1_m3_1", "合作", "hézuò", "bekerja sama"),
            MatchPairItem("u157_s3_p1_m3_2", "集合", "jíhé", "berkumpul"),
            MatchPairItem("u157_s3_p1_m3_3", "结合", "jiéhé", "menggabungkan"),
            MatchPairItem("u157_s3_p1_m3_4", "看作", "kànzuò", "memandang sebagai")
        )
    ),

    Exercise(
        id = "u157_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja sama",
        sentenceWithBlank = "合作 (________)",
        targetHanzi = "合作",
        targetPinyin = "hézuò",
        correctAnswer = "hezuo",
        keyboardKeys = listOf("h", "e", "z", "u", "o", "j", "i", "k", "a", "n", "s", "g"),
        audioToSpeak = "合作"
    ),

    Exercise(
        id = "u157_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkumpul",
        sentenceWithBlank = "集合 (________)",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        correctAnswer = "jihe",
        keyboardKeys = listOf("j", "i", "h", "e", "z", "u", "o", "k", "a", "n", "s", "g"),
        audioToSpeak = "集合"
    ),

    Exercise(
        id = "u157_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 家 企业 决定 长期 合作 ， 共同 开发 新 市场 。",
        targetPinyin = "Liǎng jiā qǐyè juédìng chángqī hézuò , gòngtóng kāifā xīn shìchǎng .",
        targetTranslation = "Kedua perusahaan memutuskan bekerja sama jangka panjang untuk bersama membuka pasar baru.",
        correctAnswer = "Liǎng jiā qǐyè juédìng chángqī hézuò , gòngtóng kāifā xīn shìchǎng .\n两 家 企业 决定 长期 合作 ， 共同 开发 新 市场 。",
        options = listOf(
            "Liǎng jiā qǐyè juédìng chángqī hézuò , gòngtóng kāifā xīn shìchǎng .\n两 家 企业 决定 长期 合作 ， 共同 开发 新 市场 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "两家企业决定长期合作，共同开发新市场。"
    ),

    Exercise(
        id = "u157_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 早上 八 点 请 全体 队员 在 公司 大门 集合 。",
        targetPinyin = "Míngtiān zǎoshang bā diǎn qǐng quántǐ duìyuán zài gōngsī dàmén jíhé .",
        targetTranslation = "Besok pagi pukul delapan harap seluruh anggota tim berkumpul di gerbang perusahaan.",
        correctAnswer = "Míngtiān zǎoshang bā diǎn qǐng quántǐ duìyuán zài gōngsī dàmén jíhé .\n明天 早上 八 点 请 全体 队员 在 公司 大门 集合 。",
        options = listOf(
            "Míngtiān zǎoshang bā diǎn qǐng quántǐ duìyuán zài gōngsī dàmén jíhé .\n明天 早上 八 点 请 全体 队员 在 公司 大门 集合 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "明天早上八点请全体队员在公司大门集合。"
    ),

    Exercise(
        id = "u157_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih atas kerja sama yang sangat menyenangkan pada proyek kali ini.",
        targetHanzi = "感谢 大家 在 这 次 项目 中 的 愉快 合作 。",
        targetPinyin = "Gǎnxiè dàjiā zài zhè cì xiàngmù zhōng de yúkuài hézuò .",
        wordChips = listOf("感谢:Gǎnxiè", "大家:dàjiā", "在:zài", "这:zhè", "次:cì", "项目:xiàngmù", "中:zhōng", "的:de", "愉快:yúkuài", "合作:hézuò", "。:."),
        correctAnswer = "感谢,大家,在,这,次,项目,中,的,愉快,合作,。",
        illustrationRes = 0,
        audioToSpeak = "感谢大家在这次项目中的愉快合作。"
    ),

    Exercise(
        id = "u157_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya melalui kerja sama lintas divisi tugas besar ini bisa selesai tepat waktu.",
        targetHanzi = "只有 跨 部门 合作 才 能 按时 完成 任务 。",
        targetPinyin = "Zhǐyǒu kuà bùmén hézuò cái néng ànshí wánchéng rènwu .",
        wordChips = listOf("只有:Zhǐyǒu", "跨:kuà", "部门:bùmén", "合作:hézuò", "才:cái", "能:néng", "按时:ànshí", "完成:wánchéng", "任务:rènwu", "。:."),
        correctAnswer = "只有,跨,部门,合作,才,能,按时,完成,任务,。",
        audioToSpeak = "只有跨部门合作才能按时完成任务。"
    ),

    Exercise(
        id = "u157_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berangkat kunjungan lapangan, semua rekan berkumpul di lobi lantai satu.",
        targetHanzi = "出发 前 同事 们 在 一 楼 大厅 集合 。",
        targetPinyin = "Chūfā qián tóngshì men zài yī lóu dàtīng jíhé .",
        wordChips = listOf("出发:Chūfā", "前:qián", "同事:tóngshì", "们:men", "在:zài", "一:yī", "楼:lóu", "大厅:dàtīng", "集合:jíhé", "。:."),
        correctAnswer = "出发,前,同事,们,在,一,楼,大厅,集合,。",
        audioToSpeak = "出发前同事们在一楼大厅集合。"
    )
)

val bab157Stage3Part2Exercises = listOf(
    Exercise(
        id = "u157_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        targetTranslation = "menggabungkan",
        correctAnswer = "menggabungkan",
        audioToSpeak = "结合",
        pictureOptions = listOf(
            PictureOption("u157_s3_p2_opt1_1", "menggabungkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u157_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u157_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u157_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u157_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        targetTranslation = "memandang sebagai",
        correctAnswer = "memandang sebagai",
        audioToSpeak = "看作",
        pictureOptions = listOf(
            PictureOption("u157_s3_p2_opt2_1", "memandang sebagai", "", R.drawable.art_log_question, true),
            PictureOption("u157_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u157_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u157_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u157_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s3_p2_m3_1", "结合", "jiéhé", "menggabungkan"),
            MatchPairItem("u157_s3_p2_m3_2", "看作", "kànzuò", "memandang sebagai"),
            MatchPairItem("u157_s3_p2_m3_3", "合作", "hézuò", "bekerja sama"),
            MatchPairItem("u157_s3_p2_m3_4", "集合", "jíhé", "berkumpul")
        )
    ),

    Exercise(
        id = "u157_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggabungkan",
        sentenceWithBlank = "结合 (________)",
        targetHanzi = "结合",
        targetPinyin = "jiéhé",
        correctAnswer = "jiehe",
        keyboardKeys = listOf("j", "i", "e", "h", "k", "a", "n", "z", "u", "o", "s", "g"),
        audioToSpeak = "结合"
    ),

    Exercise(
        id = "u157_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memandang sebagai",
        sentenceWithBlank = "看作 (________)",
        targetHanzi = "看作",
        targetPinyin = "kànzuò",
        correctAnswer = "kanzuo",
        keyboardKeys = listOf("k", "a", "n", "z", "u", "o", "j", "i", "e", "h", "s", "g"),
        audioToSpeak = "看作"
    ),

    Exercise(
        id = "u157_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 方案 巧妙 结合 了 传统 工艺 与 现代 设计 。",
        targetPinyin = "Zhè fèn fāng'àn qiǎomiào jiéhé le chuántǒng gōngyì yǔ xiàndài shèjì .",
        targetTranslation = "Rancangan ini secara cerdik menggabungkan kerajinan tradisional dan desain modern.",
        correctAnswer = "Zhè fèn fāng'àn qiǎomiào jiéhé le chuántǒng gōngyì yǔ xiàndài shèjì .\n这 份 方案 巧妙 结合 了 传统 工艺 与 现代 设计 。",
        options = listOf(
            "Zhè fèn fāng'àn qiǎomiào jiéhé le chuántǒng gōngyì yǔ xiàndài shèjì .\n这 份 方案 巧妙 结合 了 传统 工艺 与 现代 设计 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "这份方案巧妙结合了传统工艺与现代设计。"
    ),

    Exercise(
        id = "u157_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 把 客户 的 宝贵 反馈 看作 改进 产品 的 动力 。",
        targetPinyin = "Wǒmen bǎ kèhù de bǎoguì fǎnkuì kànzuò gǎijìn chǎnpǐn de dònglì .",
        targetTranslation = "Kami memandang masukan berharga pelanggan sebagai dorongan untuk menyempurnakan produk.",
        correctAnswer = "Wǒmen bǎ kèhù de bǎoguì fǎnkuì kànzuò gǎijìn chǎnpǐn de dònglì .\n我们 把 客户 的 宝贵 反馈 看作 改进 产品 的 动力 。",
        options = listOf(
            "Wǒmen bǎ kèhù de bǎoguì fǎnkuì kànzuò gǎijìn chǎnpǐn de dònglì .\n我们 把 客户 的 宝贵 反馈 看作 改进 产品 的 动力 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "我们把客户的宝贵反馈看作改进产品的动力。"
    ),

    Exercise(
        id = "u157_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menggabungkan teori dengan praktik nyata akan menghasilkan efek terbaik.",
        targetHanzi = "理论 与 实际 结合 效果 最 好 。",
        targetPinyin = "Lǐlùn yǔ shíjì jiéhé xiàoguǒ zuì hǎo .",
        wordChips = listOf("理论:Lǐlùn", "与:yǔ", "实际:shíjì", "结合:jiéhé", "效果:xiàoguǒ", "最:zuì", "好:hǎo", "。:."),
        correctAnswer = "理论,与,实际,结合,效果,最,好,。",
        illustrationRes = 0,
        audioToSpeak = "理论与实际结合效果最好。"
    ),

    Exercise(
        id = "u157_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap susun rencana kerja dengan menggabungkan data pasar terbaru.",
        targetHanzi = "请 结合 最新 市场 数据 制定 计划 。",
        targetPinyin = "Qǐng jiéhé zuìxīn shìchǎng shùjù zhìdìng jìhuà .",
        wordChips = listOf("请:Qǐng", "结合:jiéhé", "最新:zuìxīn", "市场:shìchǎng", "数据:shùjù", "制定:zhìdìng", "计划:jìhuà", "。:."),
        correctAnswer = "请,结合,最新,市场,数据,制定,计划,。",
        audioToSpeak = "请结合最新市场数据制定计划。"
    ),

    Exercise(
        id = "u157_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia selalu memandang rekan kerjanya sebagai mitra yang dapat dipercaya.",
        targetHanzi = "她 始终 把 同事 看作 值得 信赖 的 伙伴 。",
        targetPinyin = "Tā shǐzhōng bǎ tóngshì kànzuò zhídé xìnlài de huǒbàn .",
        wordChips = listOf("她:Tā", "始终:shǐzhōng", "把:bǎ", "同事:tóngshì", "看作:kànzuò", "值得:zhídé", "信赖:xìnlài", "的:de", "伙伴:huǒbàn", "。:."),
        correctAnswer = "她,始终,把,同事,看作,值得,信赖,的,伙伴,。",
        audioToSpeak = "她始终把同事看作值得信赖的伙伴。"
    )
)
