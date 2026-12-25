package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage5Part1Exercises = listOf(
    Exercise(
        id = "u159_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        targetTranslation = "merumuskan / menyusun",
        correctAnswer = "merumuskan / menyusun",
        audioToSpeak = "制订",
        pictureOptions = listOf(
            PictureOption("u159_s5_p1_opt1_1", "merumuskan / menyusun", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u159_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u159_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u159_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u159_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制度",
        targetPinyin = "zhìdù",
        targetTranslation = "sistem / aturan",
        correctAnswer = "sistem / aturan",
        audioToSpeak = "制度",
        pictureOptions = listOf(
            PictureOption("u159_s5_p1_opt2_1", "sistem / aturan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u159_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u159_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u159_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u159_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s5_p1_m3_1", "制订", "zhìdìng", "merumuskan / menyusun"),
            MatchPairItem("u159_s5_p1_m3_2", "制度", "zhìdù", "sistem / aturan"),
            MatchPairItem("u159_s5_p1_m3_3", "制造", "zhìzào", "memproduksi / manufaktur"),
            MatchPairItem("u159_s5_p1_m3_4", "制作", "zhìzuò", "membuat / memproduksi")
        )
    ),

    Exercise(
        id = "u159_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merumuskan / menyusun",
        sentenceWithBlank = "制订 (________)",
        targetHanzi = "制订",
        targetPinyin = "zhìdìng",
        correctAnswer = "zhiding",
        keyboardKeys = listOf("z", "h", "i", "d", "n", "g", "u", "a", "o", "e", "s", "t"),
        audioToSpeak = "制订"
    ),

    Exercise(
        id = "u159_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sistem / aturan",
        sentenceWithBlank = "制度 (________)",
        targetHanzi = "制度",
        targetPinyin = "zhìdù",
        correctAnswer = "zhidu",
        keyboardKeys = listOf("z", "h", "i", "d", "u", "n", "g", "a", "o", "e", "s", "t"),
        audioToSpeak = "制度"
    ),

    Exercise(
        id = "u159_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 针对 新 项目 制订 了 详细 的 质量 检验 计划 。",
        targetPinyin = "Tuánduì zhēnduì xīn xiàngmù zhìdìng le xiángxì de zhìliàng jiǎnyàn jìhuà .",
        targetTranslation = "Tim merumuskan rencana pemeriksaan mutu terperinci untuk proyek baru.",
        correctAnswer = "Tuánduì zhēnduì xīn xiàngmù zhìdìng le xiángxì de zhìliàng jiǎnyàn jìhuà .\n团队 针对 新 项目 制订 了 详细 的 质量 检验 计划 。",
        options = listOf(
            "Tuánduì zhēnduì xīn xiàngmù zhìdìng le xiángxì de zhìliàng jiǎnyàn jìhuà .\n团队 针对 新 项目 制订 了 详细 的 质量 检验 计划 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "团队针对新项目制订了详细的质量检验计划。"
    ),

    Exercise(
        id = "u159_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "完善 的 管理 制度 能 保障 企业 高效 稳健 运行 。",
        targetPinyin = "Wánshàn de guǎnlǐ zhìdù néng bǎozhàng qǐyè gāoxiào wěnjiàn yùnxíng .",
        targetTranslation = "Sistem manajemen yang matang mampu menjamin operasional perusahaan efisien dan stabil.",
        correctAnswer = "Wánshàn de guǎnlǐ zhìdù néng bǎozhàng qǐyè gāoxiào wěnjiàn yùnxíng .\n完善 的 管理 制度 能 保障 企业 高效 稳健 运行 。",
        options = listOf(
            "Wánshàn de guǎnlǐ zhìdù néng bǎozhàng qǐyè gāoxiào wěnjiàn yùnxíng .\n完善 的 管理 制度 能 保障 企业 高效 稳健 运行 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "完善的管理制度能保障企业高效稳健运行。"
    ),

    Exercise(
        id = "u159_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh karyawan wajib mematuhi peraturan keselamatan kerja perusahaan.",
        targetHanzi = "全体 员工 必须 遵守 公司 安全 制度 。",
        targetPinyin = "Quántǐ yuángōng bìxū zūnshǒu gōngsī ānquán zhìdù .",
        wordChips = listOf("全体:Quántǐ", "员工:yuángōng", "必须:bìxū", "遵守:zūnshǒu", "公司:gōngsī", "安全:ānquán", "制度:zhìdù", "。:."),
        correctAnswer = "全体,员工,必须,遵守,公司,安全,制度,。",
        illustrationRes = 0,
        audioToSpeak = "全体员工必须遵守公司安全制度。"
    ),

    Exercise(
        id = "u159_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sedang merumuskan standar kontrol kualitas terbaru untuk pabrik.",
        targetHanzi = "我们 正在 制订 新 的 品质 标准 。",
        targetPinyin = "Wǒmen zhèngzài zhìdìng xīn de pǐnzhì biāozhǔn .",
        wordChips = listOf("我们:Wǒmen", "正在:zhèngzài", "制订:zhìdìng", "新:xīn", "的:de", "品质:pǐnzhì", "标准:biāozhǔn", "。:."),
        correctAnswer = "我们,正在,制订,新,的,品质,标准,。",
        audioToSpeak = "我们正在制订新的品质标准。"
    ),

    Exercise(
        id = "u159_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aturan kerja yang adil dan transparan meningkatkan semangat seluruh tim.",
        targetHanzi = "公平 透明 的 奖励 制度 激发 了 团队 动力 。",
        targetPinyin = "Gōngpíng tòumíng de jiǎnglì zhìdù jīfā le tuánduì dònglì .",
        wordChips = listOf("公平:Gōngpíng", "透明:tòumíng", "的:de", "奖励:jiǎnglì", "制度:zhìdù", "激发:jīfā", "了:le", "团队:tuánduì", "动力:dònglì", "。:."),
        correctAnswer = "公平,透明,的,奖励,制度,激发,了,团队,动力,。",
        audioToSpeak = "公平透明的奖励制度激发了团队动力。"
    )
)

val bab159Stage5Part2Exercises = listOf(
    Exercise(
        id = "u159_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        targetTranslation = "memproduksi / manufaktur",
        correctAnswer = "memproduksi / manufaktur",
        audioToSpeak = "制造",
        pictureOptions = listOf(
            PictureOption("u159_s5_p2_opt1_1", "memproduksi / manufaktur", "", R.drawable.art_trans_car, true),
            PictureOption("u159_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u159_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u159_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u159_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制作",
        targetPinyin = "zhìzuò",
        targetTranslation = "membuat / memproduksi",
        correctAnswer = "membuat / memproduksi",
        audioToSpeak = "制作",
        pictureOptions = listOf(
            PictureOption("u159_s5_p2_opt2_1", "membuat / memproduksi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u159_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u159_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u159_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u159_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s5_p2_m3_1", "制造", "zhìzào", "memproduksi / manufaktur"),
            MatchPairItem("u159_s5_p2_m3_2", "制作", "zhìzuò", "membuat / memproduksi"),
            MatchPairItem("u159_s5_p2_m3_3", "制订", "zhìdìng", "merumuskan / menyusun"),
            MatchPairItem("u159_s5_p2_m3_4", "制度", "zhìdù", "sistem / aturan")
        )
    ),

    Exercise(
        id = "u159_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memproduksi / manufaktur",
        sentenceWithBlank = "制造 (________)",
        targetHanzi = "制造",
        targetPinyin = "zhìzào",
        correctAnswer = "zhizao",
        keyboardKeys = listOf("z", "h", "i", "a", "o", "u", "d", "n", "g", "e", "s", "t"),
        audioToSpeak = "制造"
    ),

    Exercise(
        id = "u159_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / memproduksi",
        sentenceWithBlank = "制作 (________)",
        targetHanzi = "制作",
        targetPinyin = "zhìzuò",
        correctAnswer = "zhizuo",
        keyboardKeys = listOf("z", "h", "i", "u", "o", "a", "d", "n", "g", "e", "s", "t"),
        audioToSpeak = "制作"
    ),

    Exercise(
        id = "u159_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 高端 制造 企业 自主 研发 了 精密 芯片 。",
        targetPinyin = "Zhè jiā gāoduān zhìzào qǐyè zìzhǔ yánfā le jīngmì xīnpiàn .",
        targetTranslation = "Perusahaan manufaktur berteknologi tinggi ini mengembangkan cip presisi secara mandiri.",
        correctAnswer = "Zhè jiā gāoduān zhìzào qǐyè zìzhǔ yánfā le jīngmì xīnpiàn .\n这 家 高端 制造 企业 自主 研发 了 精密 芯片 。",
        options = listOf(
            "Zhè jiā gāoduān zhìzào qǐyè zìzhǔ yánfā le jīngmì xīnpiàn .\n这 家 高端 制造 企业 自主 研发 了 精密 芯片 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "这家高端制造企业自主研发了精密芯片。"
    ),

    Exercise(
        id = "u159_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 精巧 的 手工 陶器 需要 耗时 三 天 制作 。",
        targetPinyin = "Zhè jiàn jīngqiǎo de shǒugōng táoqì xūyào hàoshí sān tiān zhìzuò .",
        targetTranslation = "Keramik buatan tangan yang halus ini membutuhkan waktu tiga hari untuk dibuat.",
        correctAnswer = "Zhè jiàn jīngqiǎo de shǒugōng táoqì xūyào hàoshí sān tiān zhìzuò .\n这 件 精巧 的 手工 陶器 需要 耗时 三 天 制作 。",
        options = listOf(
            "Zhè jiàn jīngqiǎo de shǒugōng táoqì xūyào hàoshí sān tiān zhìzuò .\n这 件 精巧 的 手工 陶器 需要 耗时 三 天 制作 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这件精巧的手工陶器需要耗时三天制作。"
    ),

    Exercise(
        id = "u159_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desainer sedang membuat video pengenalan produk baru untuk pameran.",
        targetHanzi = "设计师 正在 制作 新品 介绍 视频 。",
        targetPinyin = "Shèjìshī zhèngzài zhìzuò xīnpǐn jièshào shìpín .",
        wordChips = listOf("设计师:Shèjìshī", "正在:zhèngzài", "制作:zhìzuò", "新品:xīnpǐn", "介绍:jièshào", "视频:shìpín", "。:."),
        correctAnswer = "设计师,正在,制作,新品,介绍,视频,。",
        illustrationRes = 0,
        audioToSpeak = "设计师正在制作新品介绍视频。"
    ),

    Exercise(
        id = "u159_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Industri manufaktur cerdas mendorong peningkatan mutu produk secara menyeluruh.",
        targetHanzi = "智能 制造 推动 产品 品质 全面 升级 。",
        targetPinyin = "Zhìnéng zhìzào tuīdòng chǎnpǐn pǐnzhì quánmiàn shēngjí .",
        wordChips = listOf("智能:Zhìnéng", "制造:zhìzào", "推动:tuīdòng", "产品:chǎnpǐn", "品质:pǐnzhì", "全面:quánmiàn", "升级:shēngjí", "。:."),
        correctAnswer = "智能,制造,推动,产品,品质,全面,升级,。",
        audioToSpeak = "智能制造推动产品品质全面升级。"
    ),

    Exercise(
        id = "u159_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami telah membuat sebuah model presentasi yang sangat detail.",
        targetHanzi = "团队 精心 制作 了 一 个 展示 模型 。",
        targetPinyin = "Tuánduì jīngxīn zhìzuò le yí ge zhǎnshì móxíng .",
        wordChips = listOf("团队:Tuánduì", "精心:jīngxīn", "制作:zhìzuò", "了:le", "一:yí", "个:ge", "展示:zhǎnshì", "模型:móxíng", "。:."),
        correctAnswer = "团队,精心,制作,了,一,个,展示,模型,。",
        audioToSpeak = "团队精心制作了一个展示模型。"
    )
)
