package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage3Part1Exercises = listOf(
    Exercise(
        id = "u155_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培训",
        targetPinyin = "péixùn",
        targetTranslation = "pelatihan / melatih",
        correctAnswer = "pelatihan / melatih",
        audioToSpeak = "培训",
        pictureOptions = listOf(
            PictureOption("u155_s3_p1_opt1_1", "pelatihan / melatih", "", R.drawable.art_edu_classroom, true),
            PictureOption("u155_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u155_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u155_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u155_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "始终",
        targetPinyin = "shǐzhōng",
        targetTranslation = "dari awal hingga akhir / selalu",
        correctAnswer = "dari awal hingga akhir / selalu",
        audioToSpeak = "始终",
        pictureOptions = listOf(
            PictureOption("u155_s3_p1_opt2_1", "dari awal hingga akhir / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u155_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u155_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u155_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s3_p1_m3_1", "培训", "péixùn", "pelatihan / melatih"),
            MatchPairItem("u155_s3_p1_m3_2", "始终", "shǐzhōng", "dari awal hingga akhir"),
            MatchPairItem("u155_s3_p1_m3_3", "体验", "tǐyàn", "mengalami / pengalaman"),
            MatchPairItem("u155_s3_p1_m3_4", "握", "wò", "menggenggam / memegang")
        )
    ),

    Exercise(
        id = "u155_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelatihan / melatih",
        sentenceWithBlank = "培训 (________)",
        targetHanzi = "培训",
        targetPinyin = "péixùn",
        correctAnswer = "peixun",
        keyboardKeys = listOf("p", "e", "i", "x", "u", "n", "s", "h", "z", "o", "g", "t"),
        audioToSpeak = "培训"
    ),

    Exercise(
        id = "u155_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari awal hingga akhir / selalu",
        sentenceWithBlank = "始终 (________)",
        targetHanzi = "始终",
        targetPinyin = "shǐzhōng",
        correctAnswer = "shizhong",
        keyboardKeys = listOf("s", "h", "i", "z", "o", "n", "g", "p", "e", "x", "u", "t"),
        audioToSpeak = "始终"
    ),

    Exercise(
        id = "u155_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 每 季度 都 为 新 员工 安排 专业 技能 培训 。",
        targetPinyin = "Gōngsī měi jìdù dōu wèi xīn yuángōng ānpái zhuānyè jìnéng péixùn .",
        targetTranslation = "Perusahaan setiap triwulan menjadwalkan pelatihan keahlian profesional bagi karyawan baru.",
        correctAnswer = "Gōngsī měi jìdù dōu wèi xīn yuángōng ānpái zhuānyè jìnéng péixùn .\n公司 每 季度 都 为 新 员工 安排 专业 技能 培训 。",
        options = listOf(
            "Gōngsī měi jìdù dōu wèi xīn yuángōng ānpái zhuānyè jìnéng péixùn .\n公司 每 季度 都 为 新 员工 安排 专业 技能 培训 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "公司每季度都为新员工安排专业技能培训。"
    ),

    Exercise(
        id = "u155_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论 遇到 多 大 困难 ， 她 始终 保持 乐观 心态 。",
        targetPinyin = "Wúlùn yùdào duō dà kùnnan , tā shǐzhōng bǎochí lèguān xīntài .",
        targetTranslation = "Betapapun besar kesulitan yang dihadapi, ia selalu menjaga sikap optimis.",
        correctAnswer = "Wúlùn yùdào duō dà kùnnan , tā shǐzhōng bǎochí lèguān xīntài .\n无论 遇到 多 大 困难 ， 她 始终 保持 乐观 心态 。",
        options = listOf(
            "Wúlùn yùdào duō dà kùnnan , tā shǐzhōng bǎochí lèguān xīntài .\n无论 遇到 多 大 困难 ， 她 始终 保持 乐观 心态 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "无论遇到多大困难，她始终保持乐观心态。"
    ),

    Exercise(
        id = "u155_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari awal hingga akhir ia tidak pernah berhenti belajar ilmu baru.",
        targetHanzi = "他 始终 坚持 每天 学习 新 知识 。",
        targetPinyin = "Tā shǐzhōng jiānchí měitiān xuéxí xīn zhīshi .",
        wordChips = listOf("他:Tā", "始终:shǐzhōng", "坚持:jiānchí", "每天:měitiān", "学习:xuéxí", "新:xīn", "知识:zhīshi", "。:."),
        correctAnswer = "他,始终,坚持,每天,学习,新,知识,。",
        illustrationRes = 0,
        audioToSpeak = "他始终坚持每天学习新知识。"
    ),

    Exercise(
        id = "u155_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatihan bahasa Mandarin intensif ini berlangsung selama dua minggu.",
        targetHanzi = "这 次 汉语 培训 课程 为期 两 周 。",
        targetPinyin = "Zhè cì Hànyǔ péixùn kèchéng wéiqī liǎng zhōu .",
        wordChips = listOf("这:Zhè", "次:cì", "汉语:Hànyǔ", "培训:péixùn", "课程:kèchéng", "为期:wéiqī", "两:liǎng", "周:zhōu", "。:."),
        correctAnswer = "这,次,汉语,培训,课程,为期,两,周,。",
        audioToSpeak = "这次汉语培训课程为期两周。"
    ),

    Exercise(
        id = "u155_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepanjang perjalanan riset, kedua sahabat itu selalu saling mendukung.",
        targetHanzi = "研究 过程 中 他们 始终 互相 支持 。",
        targetPinyin = "Yánjiū guòchéng zhōng tāmen shǐzhōng hùxiāng zhīchí .",
        wordChips = listOf("研究:Yánjiū", "过程:guòchéng", "中:zhōng", "他们:tāmen", "始终:shǐzhōng", "互相:hùxiāng", "支持:zhīchí", "。:."),
        correctAnswer = "研究,过程,中,他们,始终,互相,支持,。",
        audioToSpeak = "研究过程中他们始终互相支持。"
    )
)

val bab155Stage3Part2Exercises = listOf(
    Exercise(
        id = "u155_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体验",
        targetPinyin = "tǐyàn",
        targetTranslation = "mengalami / pengalaman",
        correctAnswer = "mengalami / pengalaman",
        audioToSpeak = "体验",
        pictureOptions = listOf(
            PictureOption("u155_s3_p2_opt1_1", "mengalami / pengalaman", "", R.drawable.art_tour_travel, true),
            PictureOption("u155_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u155_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u155_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u155_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握",
        targetPinyin = "wò",
        targetTranslation = "menggenggam / memegang",
        correctAnswer = "menggenggam / memegang",
        audioToSpeak = "握",
        pictureOptions = listOf(
            PictureOption("u155_s3_p2_opt2_1", "menggenggam / memegang", "", R.drawable.art_two_friends, true),
            PictureOption("u155_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u155_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u155_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u155_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s3_p2_m3_1", "体验", "tǐyàn", "mengalami / pengalaman"),
            MatchPairItem("u155_s3_p2_m3_2", "握", "wò", "menggenggam / memegang"),
            MatchPairItem("u155_s3_p2_m3_3", "培训", "péixùn", "pelatihan / melatih"),
            MatchPairItem("u155_s3_p2_m3_4", "始终", "shǐzhōng", "dari awal hingga akhir")
        )
    ),

    Exercise(
        id = "u155_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami / pengalaman",
        sentenceWithBlank = "体验 (________)",
        targetHanzi = "体验",
        targetPinyin = "tǐyàn",
        correctAnswer = "tiyan",
        keyboardKeys = listOf("t", "i", "y", "a", "n", "w", "o", "p", "e", "x", "u", "s"),
        audioToSpeak = "体验"
    ),

    Exercise(
        id = "u155_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggenggam / memegang",
        sentenceWithBlank = "握 (________)",
        targetHanzi = "握",
        targetPinyin = "wò",
        correctAnswer = "wo",
        keyboardKeys = listOf("w", "o", "t", "i", "y", "a", "n", "p", "e", "x", "u", "s"),
        audioToSpeak = "握"
    ),

    Exercise(
        id = "u155_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "亲自 体验 当地 文化 让 这 次 旅行 格外 难忘 。",
        targetPinyin = "Qīnzì tǐyàn dāngdì wénhuà ràng zhè cì lǚxíng géwài nánwàng .",
        targetTranslation = "Mengalami langsung budaya setempat membuat perjalanan ini sangat tak terlupakan.",
        correctAnswer = "Qīnzì tǐyàn dāngdì wénhuà ràng zhè cì lǚxíng géwài nánwàng .\n亲自 体验 当地 文化 让 这 次 旅行 格外 难忘 。",
        options = listOf(
            "Qīnzì tǐyàn dāngdì wénhuà ràng zhè cì lǚxíng géwài nánwàng .\n亲自 体验 当地 文化 让 这 次 旅行 格外 难忘 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "亲自体验当地文化让这次旅行格外难忘。"
    ),

    Exercise(
        id = "u155_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老 朋友 重逢 时 ， 两人 紧紧 握 住 了 对方 的 手 。",
        targetPinyin = "Lǎo péngyou chóngféng shí , liǎngrén jǐnjǐn wò zhù le duìfāng de shǒu .",
        targetTranslation = "Saat sahabat lama bertemu kembali, keduanya menggenggam erat tangan satu sama lain.",
        correctAnswer = "Lǎo péngyou chóngféng shí , liǎngrén jǐnjǐn wò zhù le duìfāng de shǒu .\n老 朋友 重逢 时 ， 两人 紧紧 握 住 了 对方 的 手 。",
        options = listOf(
            "Lǎo péngyou chóngféng shí , liǎngrén jǐnjǐn wò zhù le duìfāng de shǒu .\n老 朋友 重逢 时 ， 两人 紧紧 握 住 了 对方 的 手 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "老朋友重逢时，两人紧紧握住了对方的手。"
    ),

    Exercise(
        id = "u155_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para siswa berkunjung ke bengkel keramik untuk merasakan seni tradisional.",
        targetHanzi = "学生 们 来到 工作室 体验 传统 陶艺 。",
        targetPinyin = "Xuésheng men láidào gōngzuòshì tǐyàn chuántǒng táoyì .",
        wordChips = listOf("学生:Xuésheng", "们:men", "来到:láidào", "工作室:gōngzuòshì", "体验:tǐyàn", "传统:chuántǒng", "陶艺:táoyì", "。:."),
        correctAnswer = "学生,们,来到,工作室,体验,传统,陶艺,。",
        illustrationRes = 0,
        audioToSpeak = "学生们来到工作室体验传统陶艺。"
    ),

    Exercise(
        id = "u155_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman belajar di luar negeri ini memperluas sudut pandangnya.",
        targetHanzi = "这 段 留学 体验 开阔 了 她 的 视野 。",
        targetPinyin = "Zhè duàn liúxué tǐyàn kāikuò le tā de shìyě .",
        wordChips = listOf("这:Zhè", "段:duàn", "留学:liúxué", "体验:tǐyàn", "开阔:kāikuò", "了:le", "她:tā", "的:de", "视野:shìyě", "。:."),
        correctAnswer = "这,段,留学,体验,开阔,了,她,的,视野,。",
        audioToSpeak = "这段留学体验开阔了她的视野。"
    ),

    Exercise(
        id = "u155_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menggenggam kuas kaligrafi dengan mantap dan mulai menulis aksara.",
        targetHanzi = "他 稳稳 握 住 毛笔 开始 写 书法 。",
        targetPinyin = "Tā wěnwěn wò zhù máobǐ kāishǐ xiě shūfǎ .",
        wordChips = listOf("他:Tā", "稳稳:wěnwěn", "握:wò", "住:zhù", "毛笔:máobǐ", "开始:kāishǐ", "写:xiě", "书法:shūfǎ", "。:."),
        correctAnswer = "他,稳稳,握,住,毛笔,开始,写,书法,。",
        audioToSpeak = "他稳稳握住毛笔开始写书法。"
    )
)
