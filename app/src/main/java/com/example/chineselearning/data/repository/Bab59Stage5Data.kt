package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage5Part1Exercises = listOf(
    Exercise(
        id = "u59_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        targetTranslation = "ketat disiplin",
        correctAnswer = "ketat disiplin",
        audioToSpeak = "严格",
        pictureOptions = listOf(
            PictureOption("u59_s5_p1_opt1_1", "ketat disiplin", "", R.drawable.art_person_guru, true),
            PictureOption("u59_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u59_s5_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u59_s5_p1_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u59_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih menerapkan standar latihan yang sangat ketat kepada para atlet.",
        targetHanzi = "教练 对 运动员 的 要求 非常 严格",
        targetPinyin = "Jiàoliàn duì yùndòngyuán de yāoqiú fēicháng yángé",
        wordChips = listOf("教练:Jiàoliàn", "对:duì", "运动员:yùndòngyuán", "的:de", "要求:yāoqiú", "非常:fēicháng", "严格:yángé"),
        correctAnswer = "教练,对,运动员,的,要求,非常,严格",
        audioToSpeak = "教练对运动员的要求非常严格。"
    ),

    Exercise(
        id = "u59_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p1_m3_1", "严格", "yángé", "ketat / disiplin"),
            MatchPairItem("u59_s5_p1_m3_2", "勇敢", "yǒnggǎn", "berani / gagah"),
            MatchPairItem("u59_s5_p1_m3_3", "挑战", "tiǎozhàn", "tantangan"),
            MatchPairItem("u59_s5_p1_m3_4", "遵守", "zūnshǒu", "mematuhi")
        )
    ),

    Exercise(
        id = "u59_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketat / disiplin",
        sentenceWithBlank = "严格 (________)",
        targetHanzi = "严格",
        targetPinyin = "yángé",
        correctAnswer = "yange",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "严格"
    ),

    Exercise(
        id = "u59_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi tantangan baru kita harus berani melangkah maju.",
        targetHanzi = "面对 新的 挑战 我们 要 勇敢 前进",
        targetPinyin = "Miànduì xīnde tiǎozhàn wǒmen yào yǒnggǎn qiánjìn",
        wordChips = listOf("面对:Miànduì", "新的:xīnde", "挑战:tiǎozhàn", "我们:wǒmen", "要:yào", "勇敢:yǒnggǎn", "前进:qiánjìn"),
        correctAnswer = "面对,新的,挑战,我们,要,勇敢,前进",
        illustrationRes = 0,
        audioToSpeak = "面对新的挑战，我们要勇敢前进。"
    ),

    Exercise(
        id = "u59_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个人 都 必须 严格 遵守 安全 规定",
        targetPinyin = "Měigèrén dōu bìxū yángé zūnshǒu ānquán guīdìng",
        targetTranslation = "Setiap orang wajib mematuhi peraturan keselamatan secara ketat.",
        correctAnswer = "Měigèrén dōu bìxū yángé zūnshǒu ānquán guīdìng\n每个人 都 必须 严格 遵守 安全 规定",
        options = listOf(
            "Měigèrén dōu bìxū yángé zūnshǒu ānquán guīdìng\n每个人 都 必须 严格 遵守 安全 规定",
            "Měigèrén dōu xǐhuan zhōumò cānguān yìshù zhǎnlǎn\n每个人 都 喜欢 周末 参观 艺术 展览",
            "Měigèrén dōu dǎsuàn míngnián xuéxí chuántǒng shūfǎ\n每个人 都 打算 明年 学习 传统 书法"
        ),
        audioToSpeak = "每个人都必须严格遵守安全规定。"
    ),

    Exercise(
        id = "u59_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        targetTranslation = "berani gagah",
        correctAnswer = "berani gagah",
        audioToSpeak = "勇敢",
        pictureOptions = listOf(
            PictureOption("u59_s5_p1_opt7_1", "berani gagah", "", R.drawable.art_sport_running, true),
            PictureOption("u59_s5_p1_opt7_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u59_s5_p1_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u59_s5_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u59_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berani / gagah",
        sentenceWithBlank = "勇敢 (________)",
        targetHanzi = "勇敢",
        targetPinyin = "yǒnggǎn",
        correctAnswer = "yonggan",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "勇敢"
    ),

    Exercise(
        id = "u59_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dengan berani mengakui kesalahan yang diperbuatnya.",
        targetHanzi = "他 勇敢 地 承认 了 自己 的 错误",
        targetPinyin = "Tā yǒnggǎn de chéngrèn le zìjǐ de cuòwù",
        wordChips = listOf("他:Tā", "勇敢:yǒnggǎn", "地:de", "承认:chéngrèn", "了:le", "自己:zìjǐ", "的:de", "错误:cuòwù"),
        correctAnswer = "他,勇敢,地,承认,了,自己,的,错误",
        audioToSpeak = "他勇敢地承认了自己的错误。"
    ),

    Exercise(
        id = "u59_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p1_m10_1", "严格", "yángé", "ketat disiplin"),
            MatchPairItem("u59_s5_p1_m10_2", "勇敢", "yǒnggǎn", "berani"),
            MatchPairItem("u59_s5_p1_m10_3", "承认", "chéngrèn", "mengakui"),
            MatchPairItem("u59_s5_p1_m10_4", "规定", "guīdìng", "peraturan")
        )
    )
)

val bab59Stage5Part2Exercises = listOf(
    Exercise(
        id = "u59_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仔细",
        targetPinyin = "zǐxì",
        targetTranslation = "saksama teliti",
        correctAnswer = "saksama teliti",
        audioToSpeak = "仔细",
        pictureOptions = listOf(
            PictureOption("u59_s5_p2_opt1_1", "saksama teliti", "", R.drawable.art_edu_study, true),
            PictureOption("u59_s5_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u59_s5_p2_opt1_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u59_s5_p2_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u59_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menandatangani kontrak harap baca setiap pasal dengan saksama.",
        targetHanzi = "签 合同 前 请 仔细 阅读 每条 内容",
        targetPinyin = "Qiān hétong qián qǐng zǐxì yuèdú měitiáo nèiróng",
        wordChips = listOf("签:Qiān", "合同:hétong", "前:qián", "请:qǐng", "仔细:zǐxì", "阅读:yuèdú", "每条:měitiáo", "内容:nèiróng"),
        correctAnswer = "签,合同,前,请,仔细,阅读,每条,内容",
        audioToSpeak = "签合同前请仔细阅读每条内容。"
    ),

    Exercise(
        id = "u59_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p2_m3_1", "仔细", "zǐxì", "saksama / teliti"),
            MatchPairItem("u59_s5_p2_m3_2", "自信", "zìxìn", "percaya diri"),
            MatchPairItem("u59_s5_p2_m3_3", "阅读", "yuèdú", "membaca"),
            MatchPairItem("u59_s5_p2_m3_4", "演讲", "yǎnjiǎng", "berpidato")
        )
    ),

    Exercise(
        id = "u59_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati / teliti",
        sentenceWithBlank = "仔细 (________)",
        targetHanzi = "仔细",
        targetPinyin = "zǐxì",
        correctAnswer = "zixi",
        keyboardKeys = listOf("z", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "仔细"
    ),

    Exercise(
        id = "u59_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berdiri di atas panggung berpidato dengan sangat percaya diri.",
        targetHanzi = "她 自信 地 站 在 舞台 上 演讲",
        targetPinyin = "Tā zìxìn de zhàn zài wǔtái shang yǎnjiǎng",
        wordChips = listOf("她:Tā", "自信:zìxìn", "地:de", "站:zhàn", "在:zài", "舞台:wǔtái", "上:shang", "演讲:yǎnjiǎng"),
        correctAnswer = "她,自信,地,站,在,舞台,上,演讲",
        illustrationRes = 0,
        audioToSpeak = "她自信地站在舞台上演讲。"
    ),

    Exercise(
        id = "u59_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真正 的 自信 来自 平时 充分 的 准备",
        targetPinyin = "Zhēnzhèng de zìxìn láizì píngshí chōngfèn de zhǔnbèi",
        targetTranslation = "Kepercayaan diri berasal dari persiapan yang matang setiap hari.",
        correctAnswer = "Zhēnzhèng de zìxìn láizì píngshí chōngfèn de zhǔnbèi\n真正 的 自信 来自 平时 充分 的 准备",
        options = listOf(
            "Zhēnzhèng de zìxìn láizì píngshí chōngfèn de zhǔnbèi\n真正 的 自信 来自 平时 充分 的 准备",
            "Jiànkāng de shēntǐ láizì měitiān guīlǜ de duànliàn\n健康 的 身体 来自 每天 规律 的 锻炼",
            "Shēnhòu de yǒuyì láizì chángqī zhēnchéng de xìnrèn\n深厚 的 友谊 来自 长期 真诚 的 信任"
        ),
        audioToSpeak = "真正的自信来自平时充分的准备。"
    ),

    Exercise(
        id = "u59_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自信",
        targetPinyin = "zìxìn",
        targetTranslation = "percaya diri",
        correctAnswer = "percaya diri",
        audioToSpeak = "自信",
        pictureOptions = listOf(
            PictureOption("u59_s5_p2_opt7_1", "percaya diri", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u59_s5_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u59_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s5_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u59_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "percaya diri",
        sentenceWithBlank = "自信 (________)",
        targetHanzi = "自信",
        targetPinyin = "zìxìn",
        correctAnswer = "zixin",
        keyboardKeys = listOf("z", "i", "x", "n", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "自信"
    ),

    Exercise(
        id = "u59_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Periksa kembali jawabanmu dengan teliti sebelum dikumpulkan.",
        targetHanzi = "交卷 前 请 再 仔细 检查 一遍",
        targetPinyin = "Jiāojuàn qián qǐng zài zǐxì jiǎnchá yíbiàn",
        wordChips = listOf("交卷:Jiāojuàn", "前:qián", "请:qǐng", "再:zài", "仔细:zǐxì", "检查:jiǎnchá", "一遍:yíbiàn"),
        correctAnswer = "交卷,前,请,再,仔细,检查,一遍",
        audioToSpeak = "交卷前请再仔细检查一遍。"
    ),

    Exercise(
        id = "u59_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s5_p2_m10_1", "诚实", "chéngshí", "jujur"),
            MatchPairItem("u59_s5_p2_m10_2", "严格", "yángé", "ketat"),
            MatchPairItem("u59_s5_p2_m10_3", "仔细", "zǐxì", "teliti"),
            MatchPairItem("u59_s5_p2_m10_4", "自信", "zìxìn", "percaya diri")
        )
    )
)
