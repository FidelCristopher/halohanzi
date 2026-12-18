package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage4Part1Exercises = listOf(
    Exercise(
        id = "u62_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通过",
        targetPinyin = "tōngguò",
        targetTranslation = "lulus / melalui",
        correctAnswer = "lulus / melalui",
        audioToSpeak = "通过",
        pictureOptions = listOf(
            PictureOption("u62_s4_p1_opt1_1", "lulus / melalui", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u62_s4_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u62_s4_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u62_s4_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u62_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui usaha gigih setengah tahun, dia berhasil lulus ujian.",
        targetHanzi = "通过 半年 努力 他 顺利 通过 了 考试",
        targetPinyin = "Tōngguò bànnián nǔlì tā shùnlì tōngguò le kǎoshì",
        wordChips = listOf("通过:Tōngguò", "半年:bànnián", "努力:nǔlì", "他:tā", "顺利:shùnlì", "通过:tōngguò", "了:le", "考试:kǎoshì"),
        correctAnswer = "通过,半年,努力,他,顺利,通过,了,考试",
        audioToSpeak = "通过半年努力，他顺利通过了考试。"
    ),

    Exercise(
        id = "u62_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s4_p1_m3_1", "通过", "tōngguò", "melalui / lulus"),
            MatchPairItem("u62_s4_p1_m3_2", "无论", "wúlùn", "tidak peduli / bagaimanapun"),
            MatchPairItem("u62_s4_p1_m3_3", "坚持", "jiānchí", "gigih konsisten"),
            MatchPairItem("u62_s4_p1_m3_4", "困难", "kùnnan", "kesulitan")
        )
    ),

    Exercise(
        id = "u62_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melalui / lulus",
        sentenceWithBlank = "通过 (________)",
        targetHanzi = "通过",
        targetPinyin = "tōngguò",
        correctAnswer = "tongguo",
        keyboardKeys = listOf("t", "o", "n", "g", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "通过"
    ),

    Exercise(
        id = "u62_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak peduli sebesar apa pun kesulitannya, kita tidak akan menyerah.",
        targetHanzi = "无论 困难 有 多大 我们 都 不 放弃",
        targetPinyin = "Wúlùn kùnnan yǒu duōdà wǒmen dōu bù fàngqì",
        wordChips = listOf("无论:Wúlùn", "困难:kùnnan", "有:yǒu", "多大:duōdà", "我们:wǒmen", "都:dōu", "不:bù", "放弃:fàngqì"),
        correctAnswer = "无论,困难,有,多大,我们,都,不,放弃",
        illustrationRes = 0,
        audioToSpeak = "无论困难有多大，我们都不放弃。"
    ),

    Exercise(
        id = "u62_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 今天 的 讨论 我们 找到 了 好 办法",
        targetPinyin = "Tōngguò jīntiān de tǎolùn wǒmen zhǎodào le hǎo bànfǎ",
        targetTranslation = "Melalui diskusi hari ini kami menemukan solusi yang sangat baik.",
        correctAnswer = "Tōngguò jīntiān de tǎolùn wǒmen zhǎodào le hǎo bànfǎ\n通过 今天 的 讨论 我们 找到 了 好 办法",
        options = listOf(
            "Tōngguò jīntiān de tǎolùn wǒmen zhǎodào le hǎo bànfǎ\n通过 今天 的 讨论 我们 找到 了 好 办法",
            "Yánzhe zhètiáo jiēdào yìzhí wǎngqián zǒu jiù shì gōngyuán\n沿着 这条 街道 一直 往前 走 就 是 公园",
            "Wèile míngtiān de yǎnchū yǎnyuán men rènzhēn páiliàn jiémù\n为了 明天 的 演出 演员 们 认真 排练 节目"
        ),
        audioToSpeak = "通过今天的讨论，我们找到了好办法。"
    ),

    Exercise(
        id = "u62_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无论",
        targetPinyin = "wúlùn",
        targetTranslation = "tak peduli",
        correctAnswer = "tak peduli",
        audioToSpeak = "无论",
        pictureOptions = listOf(
            PictureOption("u62_s4_p1_opt7_1", "tak peduli", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u62_s4_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u62_s4_p1_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u62_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u62_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak peduli / bagaimanapun",
        sentenceWithBlank = "无论 (________)",
        targetHanzi = "无论",
        targetPinyin = "wúlùn",
        correctAnswer = "wulun",
        keyboardKeys = listOf("w", "u", "l", "n", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "无论"
    ),

    Exercise(
        id = "u62_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak peduli belajar atau bekerja, ketelitian sangat dibutuhkan.",
        targetHanzi = "无论 学习 还是 工作 都 需要 细心",
        targetPinyin = "Wúlùn xuéxí háishi gōngzuò dōu xūyào xìxīn",
        wordChips = listOf("无论:Wúlùn", "学习:xuéxí", "还是:háishi", "工作:gōngzuò", "都:dōu", "需要:xūyào", "细心:xìxīn"),
        correctAnswer = "无论,学习,还是,工作,都,需要,细心",
        audioToSpeak = "无论学习还是工作，都需要细心。"
    ),

    Exercise(
        id = "u62_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s4_p1_m10_1", "通过", "tōngguò", "lulus / melalui"),
            MatchPairItem("u62_s4_p1_m10_2", "无论", "wúlùn", "bagaimanapun"),
            MatchPairItem("u62_s4_p1_m10_3", "办法", "bànfǎ", "cara solusi"),
            MatchPairItem("u62_s4_p1_m10_4", "放弃", "fàngqì", "menyerah")
        )
    )
)

val bab62Stage4Part2Exercises = listOf(
    Exercise(
        id = "u62_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究",
        targetPinyin = "yánjiū",
        targetTranslation = "meneliti",
        correctAnswer = "meneliti",
        audioToSpeak = "研究",
        pictureOptions = listOf(
            PictureOption("u62_s4_p2_opt1_1", "meneliti", "", R.drawable.art_edu_study, true),
            PictureOption("u62_s4_p2_opt1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u62_s4_p2_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s4_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u62_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor itu telah meneliti sejarah kuno Tiongkok selama puluhan tahun.",
        targetHanzi = "这位 教授 研究 中国 古代 历史 几十年 了",
        targetPinyin = "Zhèwèi jiàoshòu yánjiū Zhōngguó gǔdài lìshǐ jǐshínián le",
        wordChips = listOf("这位:Zhèwèi", "教授:jiàoshòu", "研究:yánjiū", "中国:Zhōngguó", "古代:gǔdài", "历史:lìshǐ", "几十年:jǐshínián", "了:le"),
        correctAnswer = "这位,教授,研究,中国,古代,历史,几十年,了",
        audioToSpeak = "这位教授研究中国古代历史几十年了。"
    ),

    Exercise(
        id = "u62_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s4_p2_m3_1", "研究", "yánjiū", "meneliti / riset"),
            MatchPairItem("u62_s4_p2_m3_2", "预习", "yùxí", "mempelajari dulu / pratinjau"),
            MatchPairItem("u62_s4_p2_m3_3", "生词", "shēngcí", "kosakata baru"),
            MatchPairItem("u62_s4_p2_m3_4", "课题", "kètí", "topik penelitian")
        )
    ),

    Exercise(
        id = "u62_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneliti / mempelajari",
        sentenceWithBlank = "研究 (________)",
        targetHanzi = "研究",
        targetPinyin = "yánjiū",
        correctAnswer = "yanjiu",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "研究"
    ),

    Exercise(
        id = "u62_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum masuk kelas sebaiknya mempelajari dulu kosakata baru hari ini.",
        targetHanzi = "上课 前 最好 先 预习 一下 新 生词",
        targetPinyin = "Shàngkè qián zuìhǎo xiān yùxí yíxià xīn shēngcí",
        wordChips = listOf("上课:Shàngkè", "前:qián", "最好:zuìhǎo", "先:xiān", "预习:yùxí", "一下:yíxià", "新:xīn", "生词:shēngcí"),
        correctAnswer = "上课,前,最好,先,预习,一下,新,生词",
        illustrationRes = 0,
        audioToSpeak = "上课前最好先预习一下新生词。"
    ),

    Exercise(
        id = "u62_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养成 课前 预习 的 习惯 理解 得 更 快",
        targetPinyin = "Yǎngchéng kèqián yùxí de xíguàn lǐjiě de gèng kuài",
        targetTranslation = "Membiasakan pratinjau pelajaran sebelum kelas membuat pemahaman lebih cepat.",
        correctAnswer = "Yǎngchéng kèqián yùxí de xíguàn lǐjiě de gèng kuài\n养成 课前 预习 的 习惯 理解 得 更 快",
        options = listOf(
            "Yǎngchéng kèqián yùxí de xíguàn lǐjiě de gèng kuài\n养成 课前 预习 的 习惯 理解 得 更 快",
            "Bǎochí měitiān pǎobù de xíguàn shēntǐ huì gèng bàng\n保持 每天 跑步 的 习惯 身体 会 更 棒",
            "Zhōumò dàjiā yìqǐ qù jiāowài hūxī xīnxiān kōngqì\n周末 大家 一起 去 郊外 呼吸 新鲜 空气"
        ),
        audioToSpeak = "养成课前预习的习惯，理解得更快。"
    ),

    Exercise(
        id = "u62_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预习",
        targetPinyin = "yùxí",
        targetTranslation = "pratinjau belajar",
        correctAnswer = "pratinjau belajar",
        audioToSpeak = "预习",
        pictureOptions = listOf(
            PictureOption("u62_s4_p2_opt7_1", "pratinjau belajar", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u62_s4_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u62_s4_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u62_s4_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u62_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pratinjau / persiapan pelajaran",
        sentenceWithBlank = "预习 (________)",
        targetHanzi = "预习",
        targetPinyin = "yùxí",
        correctAnswer = "yuxi",
        keyboardKeys = listOf("y", "u", "x", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "预习"
    ),

    Exercise(
        id = "u62_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami sedang meneliti cara baru menghemat energi listrik.",
        targetHanzi = "团队 正在 研究 节约 能源 的 新 方法",
        targetPinyin = "Tuánduì zhèngzài yánjiū jiéyuē néngyuán de xīn fāngfǎ",
        wordChips = listOf("团队:Tuánduì", "正在:zhèngzài", "研究:yánjiū", "节约:jiéyuē", "能源:néngyuán", "的:de", "新:xīn", "方法:fāngfǎ"),
        correctAnswer = "团队,正在,研究,节约,能源,的,新,方法",
        audioToSpeak = "团队正在研究节约能源的新方法。"
    ),

    Exercise(
        id = "u62_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s4_p2_m10_1", "通过", "tōngguò", "melalui / lulus"),
            MatchPairItem("u62_s4_p2_m10_2", "无论", "wúlùn", "tidak peduli"),
            MatchPairItem("u62_s4_p2_m10_3", "研究", "yánjiū", "meneliti"),
            MatchPairItem("u62_s4_p2_m10_4", "预习", "yùxí", "pratinjau belajar")
        )
    )
)
