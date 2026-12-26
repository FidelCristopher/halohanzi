package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage5Part1Exercises = listOf(
    Exercise(
        id = "u164_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造成",
        targetPinyin = "zàochéng",
        targetTranslation = "menyebabkan",
        correctAnswer = "menyebabkan",
        audioToSpeak = "造成",
        pictureOptions = listOf(
            PictureOption("u164_s5_p1_opt1_1", "menyebabkan", "", R.drawable.art_log_question, true),
            PictureOption("u164_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u164_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u164_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u164_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        targetTranslation = "menargetkan / terhadap",
        correctAnswer = "menargetkan / terhadap",
        audioToSpeak = "针对",
        pictureOptions = listOf(
            PictureOption("u164_s5_p1_opt2_1", "menargetkan / terhadap", "", R.drawable.art_pos_front, true),
            PictureOption("u164_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u164_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u164_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u164_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s5_p1_m3_1", "造成", "zàochéng", "menyebabkan"),
            MatchPairItem("u164_s5_p1_m3_2", "针对", "zhēnduì", "menargetkan / terhadap"),
            MatchPairItem("u164_s5_p1_m3_3", "执行", "zhíxíng", "mengeksekusi / menjalankan"),
            MatchPairItem("u164_s5_p1_m3_4", "组成", "zǔchéng", "menyusun / terdiri dari")
        )
    ),

    Exercise(
        id = "u164_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebabkan",
        sentenceWithBlank = "造成 (________)",
        targetHanzi = "造成",
        targetPinyin = "zàochéng",
        correctAnswer = "zaocheng",
        keyboardKeys = listOf("z", "a", "o", "c", "h", "e", "n", "g", "d", "u", "i", "x"),
        audioToSpeak = "造成"
    ),

    Exercise(
        id = "u164_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menargetkan / terhadap",
        sentenceWithBlank = "针对 (________)",
        targetHanzi = "针对",
        targetPinyin = "zhēnduì",
        correctAnswer = "zhendui",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "i", "a", "o", "c", "g", "x"),
        audioToSpeak = "针对"
    ),

    Exercise(
        id = "u164_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "粗心 大意 往往 会 给 项目 进度 造成 严重 延误 。",
        targetPinyin = "Cūxīn dàyì wǎngwǎng huì gěi xiàngmù jìndù zàochéng yánzhòng yánwù .",
        targetTranslation = "Kecerobohan kerap menyebabkan keterlambatan serius pada jadwal proyek.",
        correctAnswer = "Cūxīn dàyì wǎngwǎng huì gěi xiàngmù jìndù zàochéng yánzhòng yánwù .\n粗心 大意 往往 会 给 项目 进度 造成 严重 延误 。",
        options = listOf(
            "Cūxīn dàyì wǎngwǎng huì gěi xiàngmù jìndù zàochéng yánzhòng yánwù .\n粗心 大意 往往 会 给 项目 进度 造成 严重 延误 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "粗心大意往往会给项目进度造成严重延误。"
    ),

    Exercise(
        id = "u164_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "团队 针对 客户 反馈 迅速 推出 了 系统 优化 方案 。",
        targetPinyin = "Tuánduì zhēnduì kèhù fǎnkuì xùnsù tuīchū le xìtǒng yōuhuà fāng'àn .",
        targetTranslation = "Tim dengan sigap meluncurkan rancangan optimalisasi sistem terhadap masukan klien.",
        correctAnswer = "Tuánduì zhēnduì kèhù fǎnkuì xùnsù tuīchū le xìtǒng yōuhuà fāng'àn .\n团队 针对 客户 反馈 迅速 推出 了 系统 优化 方案 。",
        options = listOf(
            "Tuánduì zhēnduì kèhù fǎnkuì xùnsù tuīchū le xìtǒng yōuhuà fāng'àn .\n团队 针对 客户 反馈 迅速 推出 了 系统 优化 方案 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "团队针对客户反馈迅速推出了系统优化方案。"
    ),

    Exercise(
        id = "u164_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelatihan ini dirancang khusus menargetkan kebutuhan karyawan baru.",
        targetHanzi = "这 门 课程 主要 针对 新 员工 需求 设计 。",
        targetPinyin = "Zhè mén kèchéng zhǔyào zhēnduì xīn yuángōng xūqiú shèjì .",
        wordChips = listOf("这:Zhè", "门:mén", "课程:kèchéng", "主要:zhǔyào", "针对:zhēnduì", "新:xīn", "员工:yuángōng", "需求:xūqiú", "设计:shèjì", "。:."),
        correctAnswer = "这,门,课程,主要,针对,新,员工,需求,设计,。",
        illustrationRes = 0,
        audioToSpeak = "这门课程主要针对新员工需求设计。"
    ),

    Exercise(
        id = "u164_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan lebat semalam menyebabkan kemacetan di beberapa ruas jalan utama.",
        targetHanzi = "昨晚 的 大雨 造成 部分 路段 拥堵 。",
        targetPinyin = "Zuówǎn de dàyǔ zàochéng bùfen lùduàn yōngdǔ .",
        wordChips = listOf("昨晚:Zuówǎn", "的:de", "大雨:dàyǔ", "造成:zàochéng", "部分:bùfen", "路段:lùduàn", "拥堵:yōngdǔ", "。:."),
        correctAnswer = "昨晚,的,大雨,造成,部分,路段,拥堵,。",
        audioToSpeak = "昨晚的大雨造成部分路段拥堵。"
    ),

    Exercise(
        id = "u164_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terhadap kesulitan teknis ini, para ahli segera mengajukan solusi konkret.",
        targetHanzi = "针对 这 个 难题 专家 提出 了 解决 办法 。",
        targetPinyin = "Zhēnduì zhè ge nántí zhuānjiā tíchū le jiějué bànfǎ .",
        wordChips = listOf("针对:Zhēnduì", "这:zhè", "个:ge", "难题:nántí", "专家:zhuānjiā", "提出:tíchū", "了:le", "解决:jiějué", "办法:bànfǎ", "。:."),
        correctAnswer = "针对,这,个,难题,专家,提出,了,解决,办法,。",
        audioToSpeak = "针对这个难题专家提出了解决办法。"
    )
)

val bab164Stage5Part2Exercises = listOf(
    Exercise(
        id = "u164_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "执行",
        targetPinyin = "zhíxíng",
        targetTranslation = "mengeksekusi / menjalankan",
        correctAnswer = "mengeksekusi / menjalankan",
        audioToSpeak = "执行",
        pictureOptions = listOf(
            PictureOption("u164_s5_p2_opt1_1", "mengeksekusi / menjalankan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u164_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u164_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u164_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u164_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        targetTranslation = "menyusun / terdiri dari",
        correctAnswer = "menyusun / terdiri dari",
        audioToSpeak = "组成",
        pictureOptions = listOf(
            PictureOption("u164_s5_p2_opt2_1", "menyusun / terdiri dari", "", R.drawable.art_two_friends, true),
            PictureOption("u164_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u164_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u164_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u164_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s5_p2_m3_1", "执行", "zhíxíng", "mengeksekusi / menjalankan"),
            MatchPairItem("u164_s5_p2_m3_2", "组成", "zǔchéng", "menyusun / terdiri dari"),
            MatchPairItem("u164_s5_p2_m3_3", "造成", "zàochéng", "menyebabkan"),
            MatchPairItem("u164_s5_p2_m3_4", "针对", "zhēnduì", "menargetkan / terhadap")
        )
    ),

    Exercise(
        id = "u164_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengeksekusi / menjalankan",
        sentenceWithBlank = "执行 (________)",
        targetHanzi = "执行",
        targetPinyin = "zhíxíng",
        correctAnswer = "zhixing",
        keyboardKeys = listOf("z", "h", "i", "x", "n", "g", "u", "c", "e", "a", "o", "d"),
        audioToSpeak = "执行"
    ),

    Exercise(
        id = "u164_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun / terdiri dari",
        sentenceWithBlank = "组成 (________)",
        targetHanzi = "组成",
        targetPinyin = "zǔchéng",
        correctAnswer = "zucheng",
        keyboardKeys = listOf("z", "u", "c", "h", "e", "n", "g", "i", "x", "a", "o", "d"),
        audioToSpeak = "组成"
    ),

    Exercise(
        id = "u164_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "方案 确定 之后 ， 强 有力 的 执行 才 是 成功 关键 。",
        targetPinyin = "Fāng'àn quèdìng zhīhòu , qiáng yǒulì de zhíxíng cái shì chénggōng guānjiàn .",
        targetTranslation = "Setelah rencana ditetapkan, eksekusi yang kuat barulah menjadi kunci keberhasilan.",
        correctAnswer = "Fāng'àn quèdìng zhīhòu , qiáng yǒulì de zhíxíng cái shì chénggōng guānjiàn .\n方案 确定 之后 ， 强 有力 的 执行 才 是 成功 关键 。",
        options = listOf(
            "Fāng'àn quèdìng zhīhòu , qiáng yǒulì de zhíxíng cái shì chénggōng guānjiàn .\n方案 确定 之后 ， 强 有力 的 执行 才 是 成功 关键 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "方案确定之后，强有力的执行才是成功关键。"
    ),

    Exercise(
        id = "u164_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 支 跨学科 研究 团队 由 八 位 资深 学者 组成 。",
        targetPinyin = "Zhè zhī kuàxuékē yánjiū tuánduì yóu bā wèi zīshēn xuézhě zǔchéng .",
        targetTranslation = "Tim riset lintas disiplin ini terdiri dari delapan akademisi senior.",
        correctAnswer = "Zhè zhī kuàxuékē yánjiū tuánduì yóu bā wèi zīshēn xuézhě zǔchéng .\n这 支 跨学科 研究 团队 由 八 位 资深 学者 组成 。",
        options = listOf(
            "Zhè zhī kuàxuékē yánjiū tuánduì yóu bā wèi zīshēn xuézhě zǔchéng .\n这 支 跨学科 研究 团队 由 八 位 资深 学者 组成 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这支跨学科研究团队由八位资深学者组成。"
    ),

    Exercise(
        id = "u164_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap jalankan seluruh standar keselamatan proyek ini secara ketat.",
        targetHanzi = "请 严格 执行 项目 的 各 项 安全 标准 。",
        targetPinyin = "Qǐng yángé zhíxíng xiàngmù de gè xiàng ānquán biāozhǔn .",
        wordChips = listOf("请:Qǐng", "严格:yángé", "执行:zhíxíng", "项目:xiàngmù", "的:de", "各:gè", "项:xiàng", "安全:ānquán", "标准:biāozhǔn", "。:."),
        correctAnswer = "请,严格,执行,项目,的,各,项,安全,标准,。",
        illustrationRes = 0,
        audioToSpeak = "请严格执行项目的各项安全标准。"
    ),

    Exercise(
        id = "u164_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim pelaksana segera menjalankan seluruh tahapan sesuai jadwal yang disepakati.",
        targetHanzi = "执行 团队 迅速 按 计划 推进 各 项 工作 。",
        targetPinyin = "Zhíxíng tuánduì xùnsù àn jìhuà tuījìn gè xiàng gōngzuò .",
        wordChips = listOf("执行:Zhíxíng", "团队:tuánduì", "迅速:xùnsù", "按:àn", "计划:jìhuà", "推进:tuījìn", "各:gè", "项:xiàng", "工作:gōngzuò", "。:."),
        correctAnswer = "执行,团队,迅速,按,计划,推进,各,项,工作,。",
        audioToSpeak = "执行团队迅速按计划推进各项工作。"
    ),

    Exercise(
        id = "u164_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ujian kemahiran bahasa ini terdiri dari bagian menyimak, membaca, dan menulis.",
        targetHanzi = "这 项 考试 由 听力 阅读 和 写作 组成 。",
        targetPinyin = "Zhè xiàng kǎoshì yóu tīnglì yuèdú hé xiězuò zǔchéng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "考试:kǎoshì", "由:yóu", "听力:tīnglì", "阅读:yuèdú", "和:hé", "写作:xiězuò", "组成:zǔchéng", "。:."),
        correctAnswer = "这,项,考试,由,听力,阅读,和,写作,组成,。",
        audioToSpeak = "这项考试由听力阅读和写作组成。"
    )
)
