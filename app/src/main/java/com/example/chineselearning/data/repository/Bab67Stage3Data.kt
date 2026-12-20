package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE 3
// =========================================================================

val bab67Stage3Part1Exercises = listOf(
    Exercise(
        id = "u67_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        targetTranslation = "bekerja lembur",
        correctAnswer = "bekerja lembur",
        audioToSpeak = "加班",
        pictureOptions = listOf(
            PictureOption("u67_s3_p1_opt1_1", "bekerja lembur", "", R.drawable.art_time_clock, true),
            PictureOption("u67_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u67_s3_p1_opt1_3", "gelas", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u67_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir bulan tugas menumpuk, malam ini saya harus bekerja lembur.",
        targetHanzi = "月底 任务 很 多 今晚 我 得 在 公司 加班",
        targetPinyin = "Yuèdǐ rènwu hěn duō jīnwǎn wǒ děi zài gōngsī jiābān",
        wordChips = listOf("月底:Yuèdǐ", "任务:rènwu", "很:hěn", "多:duō", "今晚:jīnwǎn", "我:wǒ", "得:děi", "在:zài", "公司:gōngsī", "加班:jiābān"),
        correctAnswer = "月底,任务,很,多,今晚,我,得,在,公司,加班",
        audioToSpeak = "月底任务很多，今晚我得在公司加班。"
    ),

    Exercise(
        id = "u67_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p1_m3_1", "加班", "jiābān", "bekerja lembur"),
            MatchPairItem("u67_s3_p1_m3_2", "加强", "jiāqiáng", "memperkuat"),
            MatchPairItem("u67_s3_p1_m3_3", "合作", "hézuò", "kerja sama"),
            MatchPairItem("u67_s3_p1_m3_4", "沟通", "gōutōng", "komunikasi")
        )
    ),

    Exercise(
        id = "u67_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja lembur",
        sentenceWithBlank = "加班 (________)",
        targetHanzi = "加班",
        targetPinyin = "jiābān",
        correctAnswer = "jiaban",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "加班"
    ),

    Exercise(
        id = "u67_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Antardivisi perlu memperkuat komunikasi agar kerja sama makin lancar.",
        targetHanzi = "各 部门 需要 加强 沟通 让 合作 更 顺利",
        targetPinyin = "Gè bùmén xūyào jiāqiáng gōutōng ràng hézuò gèng shùnlì",
        wordChips = listOf("各:Gè", "部门:bùmén", "需要:xūyào", "加强:jiāqiáng", "沟通:gōutōng", "让:ràng", "合作:hézuò", "更:gèng", "顺利:shùnlì"),
        correctAnswer = "各,部门,需要,加强,沟通,让,合作,更,顺利",
        illustrationRes = 0,
        audioToSpeak = "各部门需要加强沟通，让合作更顺利。"
    ),

    Exercise(
        id = "u67_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 增强 体质 ， 我们 应该 加强 体育 锻炼 。",
        targetPinyin = "Wèile zēngqiáng tǐzhì , wǒmen yīnggāi jiāqiáng tǐyù duànliàn .",
        targetTranslation = "Untuk meningkatkan kebugaran kita harus memperkuat latihan olahraga.",
        correctAnswer = "Wèile zēngqiáng tǐzhì , wǒmen yīnggāi jiāqiáng tǐyù duànliàn .\n为了 增强 体质 ， 我们 应该 加强 体育 锻炼 。",
        options = listOf(
            "Wèile zēngqiáng tǐzhì , wǒmen yīnggāi jiāqiáng tǐyù duànliàn .\n为了 增强 体质 ， 我们 应该 加强 体育 锻炼 。",
            "Wèile jiéshěng kāizhī , wǒmen dǎsuàn zìjǐ zàijiā zuòfàn .\n为了 节省 开支 ， 我们 打算 自己 在家 做饭 。",
            "Wèile zhǔnshí dàodá , wǒmen juédìng tíqián bànxiǎoshí chūfā .\n为了 准时 到达 ， 我们 决定 提前 半小时 出发 。"
        ),
        audioToSpeak = "为了增强体质，我们应该加强体育锻炼。"
    ),

    Exercise(
        id = "u67_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        targetTranslation = "memperkuat",
        correctAnswer = "memperkuat",
        audioToSpeak = "加强",
        pictureOptions = listOf(
            PictureOption("u67_s3_p1_opt7_1", "memperkuat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u67_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u67_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u67_s3_p1_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u67_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat",
        sentenceWithBlank = "加强 (________)",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        correctAnswer = "jiaqiang",
        keyboardKeys = listOf("j", "i", "a", "q", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "加强"
    ),

    Exercise(
        id = "u67_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun sibuk lembur tetap harus menjaga kesehatan tubuh.",
        targetHanzi = "即使 经常 加班 也 要 注意 保护 身体 健康",
        targetPinyin = "Jíshǐ jīngcháng jiābān yě yào zhùyì bǎohù shēntǐ jiànkāng",
        wordChips = listOf("即使:Jíshǐ", "经常:jīngcháng", "加班:jiābān", "也:yě", "要:yào", "注意:zhùyì", "保护:bǎohù", "身体:shēntǐ", "健康:jiànkāng"),
        correctAnswer = "即使,经常,加班,也,要,注意,保护,身体,健康",
        audioToSpeak = "即使经常加班也要注意保护身体健康。"
    ),

    Exercise(
        id = "u67_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p1_m10_1", "加班", "jiābān", "bekerja lembur"),
            MatchPairItem("u67_s3_p1_m10_2", "加强", "jiāqiáng", "memperkuat"),
            MatchPairItem("u67_s3_p1_m10_3", "部门", "bùmén", "divisi / departemen"),
            MatchPairItem("u67_s3_p1_m10_4", "健康", "jiànkāng", "kesehatan")
        )
    )
)

val bab67Stage3Part2Exercises = listOf(
    Exercise(
        id = "u67_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交",
        targetPinyin = "jiāo",
        targetTranslation = "menyerahkan / berteman",
        correctAnswer = "menyerahkan / berteman",
        audioToSpeak = "交",
        pictureOptions = listOf(
            PictureOption("u67_s3_p2_opt1_1", "menyerahkan / berteman", "", R.drawable.art_rel_care, true),
            PictureOption("u67_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u67_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u67_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap serahkan laporan kerja pekan ini kepada manajer.",
        targetHanzi = "请 把 这周 的 工作 报告 交 给 经理",
        targetPinyin = "Qǐng bǎ zhèzhōu de gōngzuò bàogào jiāo gěi jīnglǐ",
        wordChips = listOf("请:Qǐng", "把:bǎ", "这周:zhèzhōu", "的:de", "工作:gōngzuò", "报告:bàogào", "交:jiāo", "给:gěi", "经理:jīnglǐ"),
        correctAnswer = "请,把,这周,的,工作,报告,交,给,经理",
        audioToSpeak = "请把这周的工作报告交给经理。"
    ),

    Exercise(
        id = "u67_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p2_m3_1", "交", "jiāo", "menyerahkan / berteman"),
            MatchPairItem("u67_s3_p2_m3_2", "排队", "páiduì", "mengantre / berbaris"),
            MatchPairItem("u67_s3_p2_m3_3", "报告", "bàogào", "laporan"),
            MatchPairItem("u67_s3_p2_m3_4", "食堂", "shítáng", "kantin")
        )
    ),

    Exercise(
        id = "u67_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerahkan / berteman",
        sentenceWithBlank = "交 (________)",
        targetHanzi = "交",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "交"
    ),

    Exercise(
        id = "u67_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat makan siang semua orang tertib mengantre di kantin kantor.",
        targetHanzi = "中午 大家 在 公司 食堂 整齐 地 排队 打饭",
        targetPinyin = "Zhōngwǔ dàjiā zài gōngsī shítáng zhěngqí de páiduì dǎfàn",
        wordChips = listOf("中午:Zhōngwǔ", "大家:dàjiā", "在:zài", "公司:gōngsī", "食堂:shítáng", "整齐:zhěngqí", "地:de", "排队:páiduì", "打饭:dǎfàn"),
        correctAnswer = "中午,大家,在,公司,食堂,整齐,地,排队,打饭",
        illustrationRes = 0,
        audioToSpeak = "中午大家在公司食堂整齐地排队打饭。"
    ),

    Exercise(
        id = "u67_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 新 公司 里 她 交 到 了 许多 好 朋友 。",
        targetPinyin = "Zài xīn gōngsī li tā jiāo dào le xǔduō hǎo péngyou .",
        targetTranslation = "Di kantor baru ini dia berteman dengan banyak rekan ramah.",
        correctAnswer = "Zài xīn gōngsī li tā jiāo dào le xǔduō hǎo péngyou .\n在 新 公司 里 她 交 到 了 许多 好 朋友 。",
        options = listOf(
            "Zài xīn gōngsī li tā jiāo dào le xǔduō hǎo péngyou .\n在 新 公司 里 她 交 到 了 许多 好 朋友 。",
            "Zài dà chāoshì li tā mǎi dào le xǔduō xīn shūcài .\n在 大 超市 里 她 买 到 了 许多 新 蔬菜 。",
            "Zài jiù shūdiàn li tā zhǎo dào le xǔduō gǔ shūjí .\n在 旧 书店 里 她 找 到 了 许多 古 书籍 。"
        ),
        audioToSpeak = "在新公司里她交到了许多好朋友。"
    ),

    Exercise(
        id = "u67_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排队",
        targetPinyin = "páiduì",
        targetTranslation = "mengantre / berbaris",
        correctAnswer = "mengantre / berbaris",
        audioToSpeak = "排队",
        pictureOptions = listOf(
            PictureOption("u67_s3_p2_opt7_1", "mengantre / berbaris", "", R.drawable.art_trans_train_station, true),
            PictureOption("u67_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u67_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u67_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u67_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengantre / berbaris",
        sentenceWithBlank = "排队 (________)",
        targetHanzi = "排队",
        targetPinyin = "páiduì",
        correctAnswer = "paidui",
        keyboardKeys = listOf("p", "a", "i", "d", "u", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "排队"
    ),

    Exercise(
        id = "u67_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik bus dan membeli tiket hendaknya sadar diri mengantre tertib.",
        targetHanzi = "坐车 和 买票 时 都 应该 自觉 排队",
        targetPinyin = "Zuòchē hé mǎipiào shí dōu yīnggāi zìjué páiduì",
        wordChips = listOf("坐车:Zuòchē", "和:hé", "买票:mǎipiào", "时:shí", "都:dōu", "应该:yīnggāi", "自觉:zìjué", "排队:páiduì"),
        correctAnswer = "坐车,和,买票,时,都,应该,自觉,排队",
        audioToSpeak = "坐车和买票时都应该自觉排队。"
    ),

    Exercise(
        id = "u67_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p2_m10_1", "加班", "jiābān", "bekerja lembur"),
            MatchPairItem("u67_s3_p2_m10_2", "加强", "jiāqiáng", "memperkuat"),
            MatchPairItem("u67_s3_p2_m10_3", "交", "jiāo", "menyerahkan"),
            MatchPairItem("u67_s3_p2_m10_4", "排队", "páiduì", "mengantre")
        )
    )
)
