package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage2Part1Exercises = listOf(
    Exercise(
        id = "u154_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出色",
        targetPinyin = "chūsè",
        targetTranslation = "luar biasa / unggul",
        correctAnswer = "luar biasa / unggul",
        audioToSpeak = "出色",
        pictureOptions = listOf(
            PictureOption("u154_s2_p1_opt1_1", "luar biasa / unggul", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u154_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u154_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u154_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等于",
        targetPinyin = "děngyú",
        targetTranslation = "sama dengan",
        correctAnswer = "sama dengan",
        audioToSpeak = "等于",
        pictureOptions = listOf(
            PictureOption("u154_s2_p1_opt2_1", "sama dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u154_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u154_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u154_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s2_p1_m3_1", "出色", "chūsè", "luar biasa / unggul"),
            MatchPairItem("u154_s2_p1_m3_2", "等于", "děngyú", "sama dengan"),
            MatchPairItem("u154_s2_p1_m3_3", "队伍", "duìwu", "tim / barisan"),
            MatchPairItem("u154_s2_p1_m3_4", "高级", "gāojí", "tingkat lanjut")
        )
    ),

    Exercise(
        id = "u154_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar biasa / unggul",
        sentenceWithBlank = "出色 (________)",
        targetHanzi = "出色",
        targetPinyin = "chūsè",
        correctAnswer = "chuse",
        keyboardKeys = listOf("c", "h", "u", "s", "e", "d", "n", "g", "y", "i", "w", "a"),
        audioToSpeak = "出色"
    ),

    Exercise(
        id = "u154_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama dengan",
        sentenceWithBlank = "等于 (________)",
        targetHanzi = "等于",
        targetPinyin = "děngyú",
        correctAnswer = "dengyu",
        keyboardKeys = listOf("d", "e", "n", "g", "y", "u", "c", "h", "s", "i", "w", "a"),
        audioToSpeak = "等于"
    ),

    Exercise(
        id = "u154_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 国际 演讲 比赛 中 表现 得 非常 出色 。",
        targetPinyin = "Tā zài guójì yǎnjiǎng bǐsài zhōng biǎoxiàn de fēicháng chūsè .",
        targetTranslation = "Ia tampil sangat luar biasa dalam lomba pidato internasional.",
        correctAnswer = "Tā zài guójì yǎnjiǎng bǐsài zhōng biǎoxiàn de fēicháng chūsè .\n她 在 国际 演讲 比赛 中 表现 得 非常 出色 。",
        options = listOf(
            "Tā zài guójì yǎnjiǎng bǐsài zhōng biǎoxiàn de fēicháng chūsè .\n她 在 国际 演讲 比赛 中 表现 得 非常 出色 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "她在国际演讲比赛中表现得非常出色。"
    ),

    Exercise(
        id = "u154_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "放弃 努力 就 等于 放弃 了 成功 的 机会 。",
        targetPinyin = "Fàngqì nǔlì jiù děngyú fàngqì le chénggōng de jīhuì .",
        targetTranslation = "Menyerah berusaha sama dengan melepaskan peluang keberhasilan.",
        correctAnswer = "Fàngqì nǔlì jiù děngyú fàngqì le chénggōng de jīhuì .\n放弃 努力 就 等于 放弃 了 成功 的 机会 。",
        options = listOf(
            "Fàngqì nǔlì jiù děngyú fàngqì le chénggōng de jīhuì .\n放弃 努力 就 等于 放弃 了 成功 的 机会 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "放弃努力就等于放弃了成功的机会。"
    ),

    Exercise(
        id = "u154_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Satu kilometer tepat sama dengan seribu meter.",
        targetHanzi = "一 公里 正好 等于 一千 米 。",
        targetPinyin = "Yì gōnglǐ zhènghǎo děngyú yìqiān mǐ .",
        wordChips = listOf("一:Yì", "公里:gōnglǐ", "正好:zhènghǎo", "等于:děngyú", "一千:yìqiān", "米:mǐ", "。:."),
        correctAnswer = "一,公里,正好,等于,一千,米,。",
        illustrationRes = 0,
        audioToSpeak = "一公里正好等于一千米。"
    ),

    Exercise(
        id = "u154_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menyelesaikan tugas penelitian kali ini dengan sangat unggul.",
        targetHanzi = "他 出色 地 完成 了 这 次 研究 任务 。",
        targetPinyin = "Tā chūsè de wánchéng le zhè cì yánjiū rènwu .",
        wordChips = listOf("他:Tā", "出色:chūsè", "地:de", "完成:wánchéng", "了:le", "这:zhè", "次:cì", "研究:yánjiū", "任务:rènwu", "。:."),
        correctAnswer = "他,出色,地,完成,了,这,次,研究,任务,。",
        audioToSpeak = "他出色地完成了这次研究任务。"
    ),

    Exercise(
        id = "u154_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiga dikali lima sama dengan lima belas.",
        targetHanzi = "三 乘以 五 等于 十五 。",
        targetPinyin = "Sān chéngyǐ wǔ děngyú shíwǔ .",
        wordChips = listOf("三:Sān", "乘以:chéngyǐ", "五:wǔ", "等于:děngyú", "十五:shíwǔ", "。:."),
        correctAnswer = "三,乘以,五,等于,十五,。",
        audioToSpeak = "三乘以五等于十五。"
    )
)

val bab154Stage2Part2Exercises = listOf(
    Exercise(
        id = "u154_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队伍",
        targetPinyin = "duìwu",
        targetTranslation = "tim / barisan",
        correctAnswer = "tim / barisan",
        audioToSpeak = "队伍",
        pictureOptions = listOf(
            PictureOption("u154_s2_p2_opt1_1", "tim / barisan", "", R.drawable.art_two_friends, true),
            PictureOption("u154_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u154_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u154_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高级",
        targetPinyin = "gāojí",
        targetTranslation = "tingkat lanjut",
        correctAnswer = "tingkat lanjut",
        audioToSpeak = "高级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p2_opt2_1", "tingkat lanjut", "", R.drawable.art_work_office, true),
            PictureOption("u154_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u154_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u154_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s2_p2_m3_1", "队伍", "duìwu", "tim / barisan"),
            MatchPairItem("u154_s2_p2_m3_2", "高级", "gāojí", "tingkat lanjut"),
            MatchPairItem("u154_s2_p2_m3_3", "出色", "chūsè", "luar biasa / unggul"),
            MatchPairItem("u154_s2_p2_m3_4", "等于", "děngyú", "sama dengan")
        )
    ),

    Exercise(
        id = "u154_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tim / barisan",
        sentenceWithBlank = "队伍 (________)",
        targetHanzi = "队伍",
        targetPinyin = "duìwu",
        correctAnswer = "duiwu",
        keyboardKeys = listOf("d", "u", "i", "w", "g", "a", "o", "j", "c", "h", "s", "e"),
        audioToSpeak = "队伍"
    ),

    Exercise(
        id = "u154_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat lanjut",
        sentenceWithBlank = "高级 (________)",
        targetHanzi = "高级",
        targetPinyin = "gāojí",
        correctAnswer = "gaoji",
        keyboardKeys = listOf("g", "a", "o", "j", "i", "d", "u", "w", "c", "h", "s", "e"),
        audioToSpeak = "高级"
    ),

    Exercise(
        id = "u154_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 支 年轻 的 科研 队伍 充满 活力 和 创造力 。",
        targetPinyin = "Zhè zhī niánqīng de kēyán duìwu chōngmǎn huólì hé chuàngzàolì .",
        targetTranslation = "Tim riset muda ini penuh dengan semangat dan kreativitas.",
        correctAnswer = "Zhè zhī niánqīng de kēyán duìwu chōngmǎn huólì hé chuàngzàolì .\n这 支 年轻 的 科研 队伍 充满 活力 和 创造力 。",
        options = listOf(
            "Zhè zhī niánqīng de kēyán duìwu chōngmǎn huólì hé chuàngzàolì .\n这 支 年轻 的 科研 队伍 充满 活力 和 创造力 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "这支年轻的科研队伍充满活力和创造力。"
    ),

    Exercise(
        id = "u154_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 两 年 系统 学习 ， 她 顺利 进入 了 高级 班 。",
        targetPinyin = "Jīngguò liǎng nián xìtǒng xuéxí , tā shùnlì jìnrù le gāojí bān .",
        targetTranslation = "Setelah dua tahun belajar sistematis, ia lancar masuk ke kelas tingkat lanjut.",
        correctAnswer = "Jīngguò liǎng nián xìtǒng xuéxí , tā shùnlì jìnrù le gāojí bān .\n经过 两 年 系统 学习 ， 她 顺利 进入 了 高级 班 。",
        options = listOf(
            "Jīngguò liǎng nián xìtǒng xuéxí , tā shùnlì jìnrù le gāojí bān .\n经过 两 年 系统 学习 ， 她 顺利 进入 了 高级 班 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过两年系统学习，她顺利进入了高级班。"
    ),

    Exercise(
        id = "u154_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia adalah seorang insinyur senior yang memiliki pengalaman proyek melimpah.",
        targetHanzi = "他 是 一 位 经验 丰富 的 高级 工程师 。",
        targetPinyin = "Tā shì yí wèi jīngyàn fēngfù de gāojí gōngchéngshī .",
        wordChips = listOf("他:Tā", "是:shì", "一:yí", "位:wèi", "经验:jīngyàn", "丰富:fēngfù", "的:de", "高级:gāojí", "工程师:gōngchéngshī", "。:."),
        correctAnswer = "他,是,一,位,经验,丰富,的,高级,工程师,。",
        illustrationRes = 0,
        audioToSpeak = "他是一位经验丰富的高级工程师。"
    ),

    Exercise(
        id = "u154_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barisan peserta ujian di depan ruang seleksi tertib dan sangat rapi.",
        targetHanzi = "考场 外 等候 入场 的 队伍 非常 整齐 。",
        targetPinyin = "Kǎochǎng wài děnghòu rùchǎng de duìwu fēicháng zhěngqí .",
        wordChips = listOf("考场:Kǎochǎng", "外:wài", "等候:děnghòu", "入场:rùchǎng", "的:de", "队伍:duìwu", "非常:fēicháng", "整齐:zhěngqí", "。:."),
        correctAnswer = "考场,外,等候,入场,的,队伍,非常,整齐,。",
        audioToSpeak = "考场外等候入场的队伍非常整齐。"
    ),

    Exercise(
        id = "u154_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatihan tingkat lanjut ini berfokus pada diskusi akademik dan penulisan tesis.",
        targetHanzi = "这 门 高级 课程 侧重 学术 讨论 与 写作 。",
        targetPinyin = "Zhè mén gāojí kèchéng cèzhòng xuéshù tǎolùn yǔ xiězuò .",
        wordChips = listOf("这:Zhè", "门:mén", "高级:gāojí", "课程:kèchéng", "侧重:cèzhòng", "学术:xuéshù", "讨论:tǎolùn", "与:yǔ", "写作:xiězuò", "。:."),
        correctAnswer = "这,门,高级,课程,侧重,学术,讨论,与,写作,。",
        audioToSpeak = "这门高级课程侧重学术讨论与写作。"
    )
)
