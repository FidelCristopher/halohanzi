package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE 4
// =========================================================================

val bab67Stage4Part1Exercises = listOf(
    Exercise(
        id = "u67_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任务",
        targetPinyin = "rènwu",
        targetTranslation = "tugas / misi",
        correctAnswer = "tugas / misi",
        audioToSpeak = "任务",
        pictureOptions = listOf(
            PictureOption("u67_s4_p1_opt1_1", "tugas / misi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u67_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u67_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u67_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u67_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua berhasil menyelesaikan tugas kerja tepat pada waktunya.",
        targetHanzi = "我们 按时 完成 了 领导 交给 的 工作 任务",
        targetPinyin = "Wǒmen ànshí wánchéng le lǐngdǎo jiāogěi de gōngzuò rènwu",
        wordChips = listOf("我们:Wǒmen", "按时:ànshí", "完成:wánchéng", "了:le", "领导:lǐngdǎo", "交给:jiāogěi", "的:de", "工作:gōngzuò", "任务:rènwu"),
        correctAnswer = "我们,按时,完成,了,领导,交给,的,工作,任务",
        audioToSpeak = "我们按时完成了领导交给的工作任务。"
    ),

    Exercise(
        id = "u67_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p1_m3_1", "任务", "rènwu", "tugas / misi"),
            MatchPairItem("u67_s4_p1_m3_2", "时间表", "shíjiānbiǎo", "jadwal"),
            MatchPairItem("u67_s4_p1_m3_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u67_s4_p1_m3_4", "严格", "yángé", "ketat / disiplin")
        )
    ),

    Exercise(
        id = "u67_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas / misi",
        sentenceWithBlank = "任务 (________)",
        targetHanzi = "任务",
        targetPinyin = "rènwu",
        correctAnswer = "renwu",
        keyboardKeys = listOf("r", "e", "n", "w", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "任务"
    ),

    Exercise(
        id = "u67_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi dia meninjau jadwal harian untuk mengatur pekerjaan.",
        targetHanzi = "每天 早上 她 先 看 时间表 来 安排 工作",
        targetPinyin = "Měitiān zǎoshang tā xiān kàn shíjiānbiǎo lái ānpái gōngzuò",
        wordChips = listOf("每天:Měitiān", "早上:zǎoshang", "她:tā", "先:xiān", "看:kàn", "时间表:shíjiānbiǎo", "来:lái", "安排:ānpái", "工作:gōngzuò"),
        correctAnswer = "每天,早上,她,先,看,时间表,来,安排,工作",
        illustrationRes = 0,
        audioToSpeak = "每天早上她先看时间表来安排工作。"
    ),

    Exercise(
        id = "u67_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 严格 按照 时间表 推进 这项 重要 项目 。",
        targetPinyin = "Qǐng yángé ànzhào shíjiānbiǎo tuījìn zhèxiàng zhòngyào xiàngmù .",
        targetTranslation = "Harap jalankan proyek secara disiplin sesuai jadwal yang ditetapkan.",
        correctAnswer = "Qǐng yángé ànzhào shíjiānbiǎo tuījìn zhèxiàng zhòngyào xiàngmù .\n请 严格 按照 时间表 推进 这项 重要 项目 。",
        options = listOf(
            "Qǐng yángé ànzhào shíjiānbiǎo tuījìn zhèxiàng zhòngyào xiàngmù .\n请 严格 按照 时间表 推进 这项 重要 项目 。",
            "Qǐng zǐxì guānchá dìtúcè xúnzhǎo nàzuò gǔlǎo sìmiào .\n请 仔细 观察 地图册 寻找 那座 古老 寺庙 。",
            "Qǐng tíqián dǎkāi diànnǎopíng jiǎnchá zhèduàn jiàoxué shìpín .\n请 提前 打开 电脑屏 检查 这段 教学 视频 。"
        ),
        audioToSpeak = "请严格按照时间表推进这项重要项目。"
    ),

    Exercise(
        id = "u67_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时间表",
        targetPinyin = "shíjiānbiǎo",
        targetTranslation = "jadwal",
        correctAnswer = "jadwal",
        audioToSpeak = "时间表",
        pictureOptions = listOf(
            PictureOption("u67_s4_p1_opt7_1", "jadwal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u67_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u67_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u67_s4_p1_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u67_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jadwal",
        sentenceWithBlank = "时间表 (________)",
        targetHanzi = "时间表",
        targetPinyin = "shíjiānbiǎo",
        correctAnswer = "shijianbiao",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "b", "o", "e", "u", "d", "g"),
        audioToSpeak = "时间表"
    ),

    Exercise(
        id = "u67_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tugas penelitian kali ini berat namun sangat bermakna.",
        targetHanzi = "这次 研究 任务 虽然 繁重 但是 很有 意义",
        targetPinyin = "Zhècì yánjiū rènwu suīrán fánzhòng dànshì hěnyǒu yìyì",
        wordChips = listOf("这次:Zhècì", "研究:yánjiū", "任务:rènwu", "虽然:suīrán", "繁重:fánzhòng", "但是:dànshì", "很有:hěnyǒu", "意义:yìyì"),
        correctAnswer = "这次,研究,任务,虽然,繁重,但是,很有,意义",
        audioToSpeak = "这次研究任务虽然繁重，但是很有意义。"
    ),

    Exercise(
        id = "u67_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p1_m10_1", "任务", "rènwu", "tugas / misi"),
            MatchPairItem("u67_s4_p1_m10_2", "时间表", "shíjiānbiǎo", "jadwal"),
            MatchPairItem("u67_s4_p1_m10_3", "意义", "yìyì", "makna / arti"),
            MatchPairItem("u67_s4_p1_m10_4", "领导", "lǐngdǎo", "pimpinan")
        )
    )
)

val bab67Stage4Part2Exercises = listOf(
    Exercise(
        id = "u67_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通知",
        targetPinyin = "tōngzhī",
        targetTranslation = "memberitahu / pengumuman",
        correctAnswer = "memberitahu / pengumuman",
        audioToSpeak = "通知",
        pictureOptions = listOf(
            PictureOption("u67_s4_p2_opt1_1", "memberitahu / pengumuman", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u67_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u67_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u67_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u67_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekretaris sudah memberitahu semua rekan tentang waktu rapat besok.",
        targetHanzi = "秘书 已经 通知 所有 同事 明天 的 开会 时间",
        targetPinyin = "Mìshū yǐjīng tōngzhī suǒyǒu tóngshì míngtiān de kāihuì shíjiān",
        wordChips = listOf("秘书:Mìshū", "已经:yǐjīng", "通知:tōngzhī", "所有:suǒyǒu", "同事:tóngshì", "明天:míngtiān", "的:de", "开会:kāihuì", "时间:shíjiān"),
        correctAnswer = "秘书,已经,通知,所有,同事,明天,的,开会,时间",
        audioToSpeak = "秘书已经通知所有同事明天的开会时间。"
    ),

    Exercise(
        id = "u67_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p2_m3_1", "通知", "tōngzhī", "memberitahu / pengumuman"),
            MatchPairItem("u67_s4_p2_m3_2", "外出", "wàichū", "pergi keluar / dinas luar"),
            MatchPairItem("u67_s4_p2_m3_3", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u67_s4_p2_m3_4", "出差", "chūchāi", "dinas luar kota")
        )
    ),

    Exercise(
        id = "u67_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberitahu / pengumuman",
        sentenceWithBlank = "通知 (________)",
        targetHanzi = "通知",
        targetPinyin = "tōngzhī",
        correctAnswer = "tongzhi",
        keyboardKeys = listOf("t", "o", "n", "g", "z", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "通知"
    ),

    Exercise(
        id = "u67_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat pergi dinas ke luar kantor harap matikan lampu ruangan.",
        targetHanzi = "外出 办公 时 请 记得 随手 关好 灯光",
        targetPinyin = "Wàichū bàngōng shí qǐng jìde suíshǒu guānhǎo dēngguāng",
        wordChips = listOf("外出:Wàichū", "办公:bàngōng", "时:shí", "请:qǐng", "记得:jìde", "随手:suíshǒu", "关好:guānhǎo", "灯光:dēngguāng"),
        correctAnswer = "外出,办公,时,请,记得,随手,关好,灯光",
        illustrationRes = 0,
        audioToSpeak = "外出办公时请记得随手关好灯光。"
    ),

    Exercise(
        id = "u67_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 外出 拜访 客户 了 ， 下午 才 回 公司 。",
        targetPinyin = "Jīnglǐ wàichū bàifǎng kèhù le , xiàwǔ cái huí gōngsī .",
        targetTranslation = "Manajer sedang pergi keluar menemui klien, baru kembali sore.",
        correctAnswer = "Jīnglǐ wàichū bàifǎng kèhù le , xiàwǔ cái huí gōngsī .\n经理 外出 拜访 客户 了 ， 下午 才 回 公司 。",
        options = listOf(
            "Jīnglǐ wàichū bàifǎng kèhù le , xiàwǔ cái huí gōngsī .\n经理 外出 拜访 客户 了 ， 下午 才 回 公司 。",
            "Lǎoshī zhèngzài jiàoshì jiǎngkè ne , kèhòu cái huí bàngōngshì .\n老师 正在 教室 讲课 呢 ， 课后 才 回 办公室 。",
            "Dìdi gāngqù cāochǎng tīqiú le , bàngwǎn cái huí zìjǐjiā .\n弟弟 刚去 操场 踢球 了 ， 傍晚 才 回 自己家 。"
        ),
        audioToSpeak = "经理外出拜访客户了，下午才回公司。"
    ),

    Exercise(
        id = "u67_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外出",
        targetPinyin = "wàichū",
        targetTranslation = "pergi keluar",
        correctAnswer = "pergi keluar",
        audioToSpeak = "外出",
        pictureOptions = listOf(
            PictureOption("u67_s4_p2_opt7_1", "pergi keluar", "", R.drawable.art_tour_travel, true),
            PictureOption("u67_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u67_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u67_s4_p2_opt7_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u67_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pergi keluar",
        sentenceWithBlank = "外出 (________)",
        targetHanzi = "外出",
        targetPinyin = "wàichū",
        correctAnswer = "waichu",
        keyboardKeys = listOf("w", "a", "i", "c", "h", "u", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "外出"
    ),

    Exercise(
        id = "u67_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada perubahan jadwal tolong segera beritahu saya ya.",
        targetHanzi = "如果 会议 时间 有 变化 请 及时 通知 我",
        targetPinyin = "Rúguǒ huìyì shíjiān yǒu biànhuà qǐng jíshí tōngzhī wǒ",
        wordChips = listOf("如果:Rúguǒ", "会议:huìyì", "时间:shíjiān", "有:yǒu", "变化:biànhuà", "请:qǐng", "及时:jíshí", "通知:tōngzhī", "我:wǒ"),
        correctAnswer = "如果,会议,时间,有,变化,请,及时,通知,我",
        audioToSpeak = "如果会议时间有变化，请及时通知我。"
    ),

    Exercise(
        id = "u67_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s4_p2_m10_1", "任务", "rènwu", "tugas / misi"),
            MatchPairItem("u67_s4_p2_m10_2", "时间表", "shíjiānbiǎo", "jadwal"),
            MatchPairItem("u67_s4_p2_m10_3", "通知", "tōngzhī", "pengumuman"),
            MatchPairItem("u67_s4_p2_m10_4", "外出", "wàichū", "pergi keluar")
        )
    )
)
