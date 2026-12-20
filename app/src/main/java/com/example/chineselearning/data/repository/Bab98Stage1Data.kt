package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage1Part1Exercises = listOf(
    Exercise(
        id = "u98_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此次",
        targetPinyin = "cǐcì",
        targetTranslation = "kali ini",
        correctAnswer = "kali ini",
        audioToSpeak = "此次",
        pictureOptions = listOf(
            PictureOption("u98_s1_p1_opt1_1", "kali ini", "", R.drawable.art_cal_today, true),
            PictureOption("u98_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u98_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terhadap krisis kali ini, kita harus segera mengambil langkah penanggulangan yang efektif.",
        targetHanzi = "针对 此次 危机 ， 我们 应当 采取 有效 措施 。",
        targetPinyin = "Zhēnduì cǐcì wēijī , wǒmen yīngdāng cǎiqǔ yǒuxiào cuòshī .",
        wordChips = listOf("针对:Zhēnduì", "此次:cǐcì", "危机:wēijī", "，:,", "我们:wǒmen", "应当:yīngdāng", "采取:cǎiqǔ", "有效:yǒuxiào", "措施:cuòshī", "。:."),
        correctAnswer = "针对,此次,危机,，,我们,应当,采取,有效,措施,。",
        audioToSpeak = "针对此次危机，我们应当采取有效措施。"
    ),

    Exercise(
        id = "u98_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p1_m3_1", "此次", "cǐcì", "kali ini"),
            MatchPairItem("u98_s1_p1_m3_2", "错误", "cuòwù", "kesalahan / salah"),
            MatchPairItem("u98_s1_p1_m3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u98_s1_p1_m3_4", "弥补", "míbǔ", "memperbaiki / menebus")
        )
    ),

    Exercise(
        id = "u98_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali ini",
        sentenceWithBlank = "此次 (________)",
        targetHanzi = "此次",
        targetPinyin = "cǐcì",
        correctAnswer = "cici",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "此次"
    ),

    Exercise(
        id = "u98_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyadari kesalahan tepat waktu dan segera memperbaikinya adalah kunci mencegah kerugian besar.",
        targetHanzi = "及时 发现 错误 并 改正 ， 才能 避免 更大 损失 。",
        targetPinyin = "Jíshí fāxiàn cuòwù bìng gǎizhèng , cáinéng bìmiǎn gèngdà sǔnshī .",
        wordChips = listOf("及时:Jíshí", "发现:fāxiàn", "错误:cuòwù", "并:bìng", "改正:gǎizhèng", "，:,", "才能:cáinéng", "避免:bìmiǎn", "更大:gèngdà", "损失:sǔnshī", "。:."),
        correctAnswer = "及时,发现,错误,并,改正,，,才能,避免,更大,损失,。",
        illustrationRes = 0,
        audioToSpeak = "及时发现错误并改正，才能避免更大损失。"
    ),

    Exercise(
        id = "u98_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 总结 了 此次 风险 评估 报告 的 经验 。",
        targetPinyin = "Tuánduì zǒngjié le cǐcì fēngxiǎn pínggū bàogào de jīngyàn .",
        targetTranslation = "Tim merangkum pengalaman dari laporan evaluasi risiko kali ini.",
        correctAnswer = "Tuánduì zǒngjié le cǐcì fēngxiǎn pínggū bàogào de jīngyàn .\n团队 总结 了 此次 风险 评估 报告 的 经验 。",
        options = listOf(
            "Tuánduì zǒngjié le cǐcì fēngxiǎn pínggū bàogào de jīngyàn .\n团队 总结 了 此次 风险 评估 报告 的 经验 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "团队总结了此次风险评估报告的经验。"
    ),

    Exercise(
        id = "u98_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错误",
        targetPinyin = "cuòwù",
        targetTranslation = "kesalahan / salah",
        correctAnswer = "kesalahan / salah",
        audioToSpeak = "错误",
        pictureOptions = listOf(
            PictureOption("u98_s1_p1_opt7_1", "kesalahan / salah", "", R.drawable.art_log_question, true),
            PictureOption("u98_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u98_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u98_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesalahan / salah",
        sentenceWithBlank = "错误 (________)",
        targetHanzi = "错误",
        targetPinyin = "cuòwù",
        correctAnswer = "cuowu",
        keyboardKeys = listOf("c", "u", "o", "w", "a", "e", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "错误"
    ),

    Exercise(
        id = "u98_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berani mengakui kesalahan, jika tidak masalah akan semakin sulit diselesaikan.",
        targetHanzi = "必须 勇敢 承认 错误 ， 否则 问题 会 越来越 大 。",
        targetPinyin = "Bìxū yǒnggǎn chéngrèn cuòwù , fǒuzé wèntí huì yuèláiyuè dà .",
        wordChips = listOf("必须:Bìxū", "勇敢:yǒnggǎn", "承认:chéngrèn", "错误:cuòwù", "，:,", "否则:fǒuzé", "问题:wèntí", "会:huì", "越来越:yuèláiyuè", "大:dà", "。:."),
        correctAnswer = "必须,勇敢,承认,错误,，,否则,问题,会,越来越,大,。",
        audioToSpeak = "必须勇敢承认错误，否则问题会越来越大。"
    ),

    Exercise(
        id = "u98_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p1_m10_1", "此次", "cǐcì", "kesempatan kali ini"),
            MatchPairItem("u98_s1_p1_m10_2", "错误", "cuòwù", "kekeliruan"),
            MatchPairItem("u98_s1_p1_m10_3", "避免", "bìmiǎn", "menghindari"),
            MatchPairItem("u98_s1_p1_m10_4", "否则", "fǒuzé", "jika tidak")
        )
    )
)

val bab98Stage1Part2Exercises = listOf(
    Exercise(
        id = "u98_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        targetTranslation = "rumit / kompleks",
        correctAnswer = "rumit / kompleks",
        audioToSpeak = "复杂",
        pictureOptions = listOf(
            PictureOption("u98_s1_p2_opt1_1", "rumit / kompleks", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u98_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u98_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u98_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun menghadapi situasi yang rumit, kita jangan panik dan tetap analisis secara tenang.",
        targetHanzi = "即使 遇到 复杂 局面 ， 也 不要 慌张 ， 要 冷静 分析 。",
        targetPinyin = "Jíshǐ yùdào fùzá júmiàn , yě búyào huāngzhāng , yào lěngjìng fēnxī .",
        wordChips = listOf("即使:Jíshǐ", "遇到:yùdào", "复杂:fùzá", "局面:júmiàn", "，:,", "也:yě", "不要:búyào", "慌张:huāngzhāng", "，:,", "要:yào", "冷静:lěngjìng", "分析:fēnxī", "。:."),
        correctAnswer = "即使,遇到,复杂,局面,，,也,不要,慌张,，,要,冷静,分析,。",
        audioToSpeak = "即使遇到复杂局面，也不要慌张，要冷静分析。"
    ),

    Exercise(
        id = "u98_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p2_m3_1", "复杂", "fùzá", "rumit / kompleks"),
            MatchPairItem("u98_s1_p2_m3_2", "互相", "hùxiāng", "saling / satu sama lain"),
            MatchPairItem("u98_s1_p2_m3_3", "冷静", "lěngjìng", "tenang"),
            MatchPairItem("u98_s1_p2_m3_4", "化解", "huàjiě", "meredakan konflik")
        )
    ),

    Exercise(
        id = "u98_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumit / kompleks",
        sentenceWithBlank = "复杂 (________)",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        correctAnswer = "fuza",
        keyboardKeys = listOf("f", "u", "z", "a", "e", "i", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "复杂"
    ),

    Exercise(
        id = "u98_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua belah pihak saling memahami dan berkompromi sehingga konflik akhirnya mereda.",
        targetHanzi = "双方 通过 互相 理解 与 妥协 ， 终于 化解 了 矛盾 。",
        targetPinyin = "Shuāngfāng tōngguò hùxiāng lǐjiě yǔ tuǒxié , zhōngyú huàjiě le máodùn .",
        wordChips = listOf("双方:Shuāngfāng", "通过:tōngguò", "互相:hùxiāng", "理解:lǐjiě", "与:yǔ", "妥协:tuǒxié", "，:,", "终于:zhōngyú", "化解:huàjiě", "了:le", "矛盾:máodùn", "。:."),
        correctAnswer = "双方,通过,互相,理解,与,妥协,，,终于,化解,了,矛盾,。",
        illustrationRes = 0,
        audioToSpeak = "双方通过互相理解与妥协，终于化解了矛盾。"
    ),

    Exercise(
        id = "u98_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 复杂 问题 拆分成 小 步骤 会 更容易 解决 。",
        targetPinyin = "Bǎ fùzá wèntí chāifēnchéng xiǎo bùzhòu huì gèngróngyì jiějué .",
        targetTranslation = "Memecah masalah rumit menjadi langkah-langkah kecil akan lebih mudah diselesaikan.",
        correctAnswer = "Bǎ fùzá wèntí chāifēnchéng xiǎo bùzhòu huì gèngróngyì jiějué .\n把 复杂 问题 拆分成 小 步骤 会 更容易 解决 。",
        options = listOf(
            "Bǎ fùzá wèntí chāifēnchéng xiǎo bùzhòu huì gèngróngyì jiějué .\n把 复杂 问题 拆分成 小 步骤 会 更容易 解决 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "把复杂问题拆分成小步骤会更容易解决。"
    ),

    Exercise(
        id = "u98_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互相",
        targetPinyin = "hùxiāng",
        targetTranslation = "saling / satu sama lain",
        correctAnswer = "saling / satu sama lain",
        audioToSpeak = "互相",
        pictureOptions = listOf(
            PictureOption("u98_s1_p2_opt7_1", "saling / satu sama lain", "", R.drawable.art_two_friends, true),
            PictureOption("u98_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u98_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u98_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saling / satu sama lain",
        sentenceWithBlank = "互相 (________)",
        targetHanzi = "互相",
        targetPinyin = "hùxiāng",
        correctAnswer = "huxiang",
        keyboardKeys = listOf("h", "u", "x", "i", "a", "n", "g", "e", "o", "b", "d", "s"),
        audioToSpeak = "互相"
    ),

    Exercise(
        id = "u98_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat proyek mengalami kendala, anggota tim harus saling mendukung dan bukan saling menyalahkan.",
        targetHanzi = "遇到 挑战 时 应该 互相 支持 ， 不要 互相 指责 。",
        targetPinyin = "Yùdào tiǎozhàn shí yīnggāi hùxiāng zhīchí , búyào hùxiāng zhǐzé .",
        wordChips = listOf("遇到:Yùdào", "挑战:tiǎozhàn", "时:shí", "应该:yīnggāi", "互相:hùxiāng", "支持:zhīchí", "，:,", "不要:búyào", "互相:hùxiāng", "指责:zhǐzé", "。:."),
        correctAnswer = "遇到,挑战,时,应该,互相,支持,，,不要,互相,指责,。",
        audioToSpeak = "遇到挑战时应该互相支持，不要互相指责。"
    ),

    Exercise(
        id = "u98_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p2_m10_1", "复杂", "fùzá", "berbelit / rumit"),
            MatchPairItem("u98_s1_p2_m10_2", "互相", "hùxiāng", "timbal balik"),
            MatchPairItem("u98_s1_p2_m10_3", "矛盾", "máodùn", "konflik / pertentangan"),
            MatchPairItem("u98_s1_p2_m10_4", "妥协", "tuǒxié", "kompromi")
        )
    )
)
