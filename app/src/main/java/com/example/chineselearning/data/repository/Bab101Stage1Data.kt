package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage1Part1Exercises = listOf(
    Exercise(
        id = "u101_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按时",
        targetPinyin = "ànshí",
        targetTranslation = "tepat waktu / sesuai jadwal",
        correctAnswer = "tepat waktu / sesuai jadwal",
        audioToSpeak = "按时",
        pictureOptions = listOf(
            PictureOption("u101_s1_p1_opt1_1", "tepat waktu / sesuai jadwal", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u101_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh tim bekerja disiplin sehingga proyek selesai sesuai jadwal yang ditetapkan.",
        targetHanzi = "团队 严格 把握 节奏 ， 按时 完成 了 全部 任务 。",
        targetPinyin = "Tuánduì yángé bǎwò jiézòu , ànshí wánchéng le quánbù rènwu .",
        wordChips = listOf("团队:Tuánduì", "严格:yángé", "把握:bǎwò", "节奏:jiézòu", "，:,", "按时:ànshí", "完成:wánchéng", "了:le", "全部:quánbù", "任务:rènwu", "。:."),
        correctAnswer = "团队,严格,把握,节奏,，,按时,完成,了,全部,任务,。",
        audioToSpeak = "团队严格把握节奏，按时完成了全部任务。"
    ),

    Exercise(
        id = "u101_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p1_m3_1", "按时", "ànshí", "tepat sesuai jadwal"),
            MatchPairItem("u101_s1_p1_m3_2", "迟", "chí", "terlambat"),
            MatchPairItem("u101_s1_p1_m3_3", "节奏", "jiézòu", "ritme / tempo"),
            MatchPairItem("u101_s1_p1_m3_4", "趁早", "chènzǎo", "selagi masih dini")
        )
    ),

    Exercise(
        id = "u101_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat waktu / sesuai jadwal",
        sentenceWithBlank = "按时 (________)",
        targetHanzi = "按时",
        targetPinyin = "ànshí",
        correctAnswer = "anshi",
        keyboardKeys = listOf("a", "n", "s", "h", "i", "e", "o", "u", "g", "b", "d", "t"),
        audioToSpeak = "按时"
    ),

    Exercise(
        id = "u101_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persiapan sebaiknya dilakukan selagi dini, jangan menunggu sampai terlambat baru terburu-buru.",
        targetHanzi = "准备 工作 应该 趁早 进行 ， 千万 别 太 迟 。",
        targetPinyin = "Zhǔnbèi gōngzuò yīnggāi chènzǎo jìnxíng , qiānwàn bié tài chí .",
        wordChips = listOf("准备:Zhǔnbèi", "工作:gōngzuò", "应该:yīnggāi", "趁早:chènzǎo", "进行:jìnxíng", "，:,", "千万:qiānwàn", "别:bié", "太:tài", "迟:chí", "。:."),
        correctAnswer = "准备,工作,应该,趁早,进行,，,千万,别,太,迟,。",
        illustrationRes = 0,
        audioToSpeak = "准备工作应该趁早进行，千万别太迟。"
    ),

    Exercise(
        id = "u101_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 各位 选手 按时 提交 比赛 作品 切勿 拖延 。",
        targetPinyin = "Qǐng gèwèi xuǎnshǒu ànshí tíjiāo bǐsài zuòpǐn qièwù tuōyán .",
        targetTranslation = "Para peserta harap menyerahkan karya lomba tepat waktu dan jangan menunda.",
        correctAnswer = "Qǐng gèwèi xuǎnshǒu ànshí tíjiāo bǐsài zuòpǐn qièwù tuōyán .\n请 各位 选手 按时 提交 比赛 作品 切勿 拖延 。",
        options = listOf(
            "Qǐng gèwèi xuǎnshǒu ànshí tíjiāo bǐsài zuòpǐn qièwù tuōyán .\n请 各位 选手 按时 提交 比赛 作品 切勿 拖延 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "请各位选手按时提交比赛作品切勿拖延。"
    ),

    Exercise(
        id = "u101_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟",
        targetPinyin = "chí",
        targetTranslation = "terlambat",
        correctAnswer = "terlambat",
        audioToSpeak = "迟",
        pictureOptions = listOf(
            PictureOption("u101_s1_p1_opt7_1", "terlambat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u101_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u101_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u101_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u101_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlambat",
        sentenceWithBlank = "迟 (________)",
        targetHanzi = "迟",
        targetPinyin = "chí",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "a", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "迟"
    ),

    Exercise(
        id = "u101_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena cuaca buruk, keberangkatan kereta malam itu tertunda selama setengah jam.",
        targetHanzi = "因为 天气 原因 ， 那 班 列车 迟 了 半 小时 发车 。",
        targetPinyin = "Yīnwèi tiānqì yuányīn , nà bān lièchē chí le bàn xiǎoshí fāchē .",
        wordChips = listOf("因为:Yīnwèi", "天气:tiānqì", "原因:yuányīn", "，:,", "那:nà", "班:bān", "列车:lièchē", "迟:chí", "了:le", "半:bàn", "小时:xiǎoshí", "发车:fāchē", "。:."),
        correctAnswer = "因为,天气,原因,，,那,班,列车,迟,了,半,小时,发车,。",
        audioToSpeak = "因为天气原因，那班列车迟了半小时发车。"
    ),

    Exercise(
        id = "u101_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p1_m10_1", "按时", "ànshí", "sesuai tenggat"),
            MatchPairItem("u101_s1_p1_m10_2", "迟", "chí", "telat / tertunda"),
            MatchPairItem("u101_s1_p1_m10_3", "拖延", "tuōyán", "menunda-nunda"),
            MatchPairItem("u101_s1_p1_m10_4", "提交", "tíjiāo", "menyerahkan")
        )
    )
)

val bab101Stage1Part2Exercises = listOf(
    Exercise(
        id = "u101_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "chóng",
        targetTranslation = "mengulangi / sekali lagi",
        correctAnswer = "mengulangi / sekali lagi",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u101_s1_p2_opt1_1", "mengulangi / sekali lagi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u101_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u101_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u101_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena urutan data keliru, kita perlu menyusun ulang jadwal dari awal.",
        targetHanzi = "因为 顺序 有误 ， 我们 需要 重 排 时间表 。",
        targetPinyin = "Yīnwèi shùnxù yǒuwù , wǒmen xūyào chóng pái shíjiānbiǎo .",
        wordChips = listOf("因为:Yīnwèi", "顺序:shùnxù", "有误:yǒuwù", "，:,", "我们:wǒmen", "需要:xūyào", "重:chóng", "排:pái", "时间表:shíjiānbiǎo", "。:."),
        correctAnswer = "因为,顺序,有误,，,我们,需要,重,排,时间表,。",
        audioToSpeak = "因为顺序有误，我们需要重排时间表。"
    ),

    Exercise(
        id = "u101_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p2_m3_1", "重", "chóng", "mengulangi / lagi"),
            MatchPairItem("u101_s1_p2_m3_2", "既然", "jìrán", "karena sudah / mengingat"),
            MatchPairItem("u101_s1_p2_m3_3", "时间表", "shíjiānbiǎo", "jadwal waktu"),
            MatchPairItem("u101_s1_p2_m3_4", "立刻", "lìkè", "segera")
        )
    ),

    Exercise(
        id = "u101_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulangi / sekali lagi",
        sentenceWithBlank = "重 (________)",
        targetHanzi = "重",
        targetPinyin = "chóng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "s"),
        audioToSpeak = "重"
    ),

    Exercise(
        id = "u101_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengingat sudah menetapkan jadwal rapat, mari kita segera memulai diskusi sekarang.",
        targetHanzi = "既然 已经 定好 时间 ， 我们 就 立刻 开始 讨论 。",
        targetPinyin = "Jìrán yǐjīng dìnghǎo shíjiān , wǒmen jiù lìkè kāishǐ tǎolùn .",
        wordChips = listOf("既然:Jìrán", "已经:yǐjīng", "定好:dìnghǎo", "时间:shíjiān", "，:,", "我们:wǒmen", "就:jiù", "立刻:lìkè", "开始:kāishǐ", "讨论:tǎolùn", "。:."),
        correctAnswer = "既然,已经,定好,时间,，,我们,就,立刻,开始,讨论,。",
        illustrationRes = 0,
        audioToSpeak = "既然已经定好时间，我们就立刻开始讨论。"
    ),

    Exercise(
        id = "u101_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 计划 写 得 不够 清晰 ， 必须 重 写 一 遍 。",
        targetPinyin = "Zhè fèn jìhuà xiě de búgòu qīngxī , bìxū chóng xiě yí biàn .",
        targetTranslation = "Rencana ini ditulis kurang jelas sehingga harus ditulis ulang satu kali lagi.",
        correctAnswer = "Zhè fèn jìhuà xiě de búgòu qīngxī , bìxū chóng xiě yí biàn .\n这 份 计划 写 得 不够 清晰 ， 必须 重 写 一 遍 。",
        options = listOf(
            "Zhè fèn jìhuà xiě de búgòu qīngxī , bìxū chóng xiě yí biàn .\n这 份 计划 写 得 不够 清晰 ， 必须 重 写 一 遍 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "这份计划写得不够清晰，必须重写一遍。"
    ),

    Exercise(
        id = "u101_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既然",
        targetPinyin = "jìrán",
        targetTranslation = "karena sudah / mengingat",
        correctAnswer = "karena sudah / mengingat",
        audioToSpeak = "既然",
        pictureOptions = listOf(
            PictureOption("u101_s1_p2_opt7_1", "karena sudah / mengingat", "", R.drawable.art_log_question, true),
            PictureOption("u101_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u101_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u101_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena sudah / mengingat",
        sentenceWithBlank = "既然 (________)",
        targetHanzi = "既然",
        targetPinyin = "jìrán",
        correctAnswer = "jiran",
        keyboardKeys = listOf("j", "i", "r", "a", "n", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "既然"
    ),

    Exercise(
        id = "u101_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena sudah berjanji datang pukul delapan, kita harus berangkat lebih awal agar tepat waktu.",
        targetHanzi = "既然 约定 八点 见面 ， 就 应该 提早 出发 。",
        targetPinyin = "Jìrán yuēdìng bādiǎn jiànmiàn , jiù yīnggāi tízǎo chūfā .",
        wordChips = listOf("既然:Jìrán", "约定:yuēdìng", "八点:bādiǎn", "见面:jiànmiàn", "，:,", "就:jiù", "应该:yīnggāi", "提早:tízǎo", "出发:chūfā", "。:."),
        correctAnswer = "既然,约定,八点,见面,，,就,应该,提早,出发,。",
        audioToSpeak = "既然约定八点见面，就应该提早出发。"
    ),

    Exercise(
        id = "u101_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p2_m10_1", "重写", "chóngxiě", "menulis ulang"),
            MatchPairItem("u101_s1_p2_m10_2", "既然", "jìrán", "berhubung sudah"),
            MatchPairItem("u101_s1_p2_m10_3", "约定", "yuēdìng", "berjanji / sepakat"),
            MatchPairItem("u101_s1_p2_m10_4", "提早", "tízǎo", "lebih pagi / awal")
        )
    )
)
