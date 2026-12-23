package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE 1: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage1Part1Exercises = listOf(
    Exercise(
        id = "u112_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称赞",
        targetPinyin = "chēngzàn",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "称赞",
        pictureOptions = listOf(
            PictureOption("u112_s1_p1_o1_1", "memuji", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u112_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u112_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u112_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u112_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua tamu memuji keramahannya dalam menjamu pengunjung.",
        targetHanzi = "客人们 都 称赞 她 热情 周到 的 服务",
        targetPinyin = "Kèrénmen dōu chēngzàn tā rèqíng zhōudào de fúwù",
        wordChips = listOf("客人们:Kèrénmen", "都:dōu", "称赞:chēngzàn", "她:tā", "热情:rèqíng", "周到:zhōudào", "的:de", "服务:fúwù"),
        correctAnswer = "客人们,都,称赞,她,热情,周到,的,服务",
        audioToSpeak = "客人们都称赞她热情周到的服务。"
    ),

    Exercise(
        id = "u112_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p1_m1_1", "称赞", "chēngzàn", "memuji"),
            MatchPairItem("u112_s1_p1_m1_2", "重复", "chóngfù", "mengulang"),
            MatchPairItem("u112_s1_p1_m1_3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u112_s1_p1_m1_4", "练习", "liànxí", "berlatih")
        )
    ),

    Exercise(
        id = "u112_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memuji",
        sentenceWithBlank = "称赞 (________)",
        targetHanzi = "称赞",
        targetPinyin = "chēngzàn",
        correctAnswer = "chengzan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "称赞"
    ),

    Exercise(
        id = "u112_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf saya kurang jelas mendengar, tolong ulangi sekali lagi.",
        targetHanzi = "不好意思 没 听清 请 您 重复 一 遍",
        targetPinyin = "Bùhǎoyìsi méi tīngqīng qǐng nín chóngfù yí biàn",
        wordChips = listOf("不好意思:Bùhǎoyìsi", "没:méi", "听清:tīngqīng", "请:qǐng", "您:nín", "重复:chóngfù", "一:yí", "遍:biàn"),
        correctAnswer = "不好意思,没,听清,请,您,重复,一,遍",
        illustrationRes = 0,
        audioToSpeak = "不好意思没听清，请您重复一遍。"
    ),

    Exercise(
        id = "u112_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 称赞 这 篇 作文 写 得 很 精彩",
        targetPinyin = "Lǎoshī chēngzàn zhè piān zuòwén xiě de hěn jīngcǎi",
        targetTranslation = "Guru memuji karangan siswa itu yang rapi dan penuh gagasan.",
        correctAnswer = "Lǎoshī chēngzàn zhè piān zuòwén xiě de hěn jīngcǎi\n老师 称赞 这 篇 作文 写 得 很 精彩",
        options = listOf(
            "Lǎoshī chēngzàn zhè piān zuòwén xiě de hěn jīngcǎi\n老师 称赞 这 篇 作文 写 得 很 精彩",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "老师称赞这篇作文写得很精彩。"
    ),

    Exercise(
        id = "u112_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重复",
        targetPinyin = "chóngfù",
        targetTranslation = "mengulang kembali",
        correctAnswer = "mengulang kembali",
        audioToSpeak = "重复",
        pictureOptions = listOf(
            PictureOption("u112_s1_p1_o7_1", "mengulang kembali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u112_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u112_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u112_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u112_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulang",
        sentenceWithBlank = "重复 (________)",
        targetHanzi = "重复",
        targetPinyin = "chóngfù",
        correctAnswer = "chongfu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "f", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "重复"
    ),

    Exercise(
        id = "u112_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan mengulang kesalahan yang sama pada ujian berikutnya.",
        targetHanzi = "下次 考试 不要 再 重复 同样 的 错误",
        targetPinyin = "Xiàcì kǎoshì búyào zài chóngfù tóngyàng de cuòwù",
        wordChips = listOf("下次:Xiàcì", "考试:kǎoshì", "不要:búyào", "再:zài", "重复:chóngfù", "同样:tóngyàng", "的:de", "错误:cuòwù"),
        correctAnswer = "下次,考试,不要,再,重复,同样,的,错误",
        audioToSpeak = "下次考试不要再重复同样的错误。"
    ),

    Exercise(
        id = "u112_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p1_m2_1", "称赞", "chēngzàn", "memberi pujian"),
            MatchPairItem("u112_s1_p1_m2_2", "重复", "chóngfù", "mengulangi"),
            MatchPairItem("u112_s1_p1_m2_3", "作文", "zuòwén", "karangan"),
            MatchPairItem("u112_s1_p1_m2_4", "同样", "tóngyàng", "sama / serupa")
        )
    )
)

val bab112Stage1Part2Exercises = listOf(
    Exercise(
        id = "u112_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待遇",
        targetPinyin = "dàiyù",
        targetTranslation = "gaji & fasilitas",
        correctAnswer = "gaji & fasilitas",
        audioToSpeak = "待遇",
        pictureOptions = listOf(
            PictureOption("u112_s1_p2_o1_1", "gaji & fasilitas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u112_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u112_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u112_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u112_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ini menawarkan gaji dan fasilitas yang sangat baik.",
        targetHanzi = "这家 公司 提供 的 工资 待遇 非常 优厚",
        targetPinyin = "Zhèjiā gōngsī tígōng de gōngzī dàiyù fēicháng yōuhòu",
        wordChips = listOf("这家:Zhèjiā", "公司:gōngsī", "提供:tígōng", "的:de", "工资:gōngzī", "待遇:dàiyù", "非常:fēicháng", "优厚:yōuhòu"),
        correctAnswer = "这家,公司,提供,的,工资,待遇,非常,优厚",
        audioToSpeak = "这家公司提供的工资待遇非常优厚。"
    ),

    Exercise(
        id = "u112_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p2_m1_1", "待遇", "dàiyù", "perlakuan / gaji"),
            MatchPairItem("u112_s1_p2_m1_2", "等待", "děngdài", "menunggu"),
            MatchPairItem("u112_s1_p2_m1_3", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u112_s1_p2_m1_4", "机会", "jīhuì", "kesempatan")
        )
    ),

    Exercise(
        id = "u112_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perlakuan / gaji",
        sentenceWithBlank = "待遇 (________)",
        targetHanzi = "待遇",
        targetPinyin = "dàiyù",
        correctAnswer = "daiyu",
        keyboardKeys = listOf("d", "a", "i", "y", "u", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "待遇"
    ),

    Exercise(
        id = "u112_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para penumpang sedang menunggu kereta dengan tertib di peron.",
        targetHanzi = "乘客 们 在 站台 上 耐心 等待 列车",
        targetPinyin = "Chéngkè men zài zhàntái shang nàixīn děngdài lièchē",
        wordChips = listOf("乘客:Chéngkè", "们:men", "在:zài", "站台:zhàntái", "上:shang", "耐心:nàixīn", "等待:děngdài", "列车:lièchē"),
        correctAnswer = "乘客,们,在,站台,上,耐心,等待,列车",
        illustrationRes = 0,
        audioToSpeak = "乘客们在站台上耐心等待列车。"
    ),

    Exercise(
        id = "u112_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 您 在 大厅 稍坐 片刻 耐心 等待",
        targetPinyin = "Qǐng nín zài dàtīng shāozuò piànkè nàixīn děngdài",
        targetTranslation = "Silakan duduk sebentar di ruang tunggu sambil menunggu panggilan.",
        correctAnswer = "Qǐng nín zài dàtīng shāozuò piànkè nàixīn děngdài\n请 您 在 大厅 稍坐 片刻 耐心 等待",
        options = listOf(
            "Qǐng nín zài dàtīng shāozuò piànkè nàixīn děngdài\n请 您 在 大厅 稍坐 片刻 耐心 等待",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "请您在大厅稍坐片刻，耐心等待。"
    ),

    Exercise(
        id = "u112_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等待",
        targetPinyin = "děngdài",
        targetTranslation = "menunggu",
        correctAnswer = "menunggu",
        audioToSpeak = "等待",
        pictureOptions = listOf(
            PictureOption("u112_s1_p2_o7_1", "menunggu", "", R.drawable.art_time_clock, true),
            PictureOption("u112_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u112_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u112_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u112_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunggu",
        sentenceWithBlank = "等待 (________)",
        targetHanzi = "等待",
        targetPinyin = "děngdài",
        correctAnswer = "dengdai",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "等待"
    ),

    Exercise(
        id = "u112_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua karyawan berhak mendapatkan perlakuan yang adil dan setara.",
        targetHanzi = "每位 员工 都 应 享受 公平 的 待遇",
        targetPinyin = "Měiwèi yuángōng dōu yīng xiǎngshòu gōngpíng de dàiyù",
        wordChips = listOf("每位:Měiwèi", "员工:yuángōng", "都:dōu", "应:yīng", "享受:xiǎngshòu", "公平:gōngpíng", "的:de", "待遇:dàiyù"),
        correctAnswer = "每位,员工,都,应,享受,公平,的,待遇",
        audioToSpeak = "每位员工都应享受公平的待遇。"
    ),

    Exercise(
        id = "u112_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s1_p2_m2_1", "称赞", "chēngzàn", "memuji"),
            MatchPairItem("u112_s1_p2_m2_2", "重复", "chóngfù", "mengulang"),
            MatchPairItem("u112_s1_p2_m2_3", "待遇", "dàiyù", "perlakuan / gaji"),
            MatchPairItem("u112_s1_p2_m2_4", "等待", "děngdài", "menunggu")
        )
    )
)
