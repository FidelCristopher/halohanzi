package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage1Part1Exercises = listOf(
    Exercise(
        id = "u99_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不够",
        targetPinyin = "búgòu",
        targetTranslation = "tidak cukup",
        correctAnswer = "tidak cukup",
        audioToSpeak = "不够",
        pictureOptions = listOf(
            PictureOption("u99_s1_p1_opt1_1", "tidak cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u99_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u99_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u99_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di era yang berubah cepat, hanya mengandalkan pengalaman lama jelas tidak cukup.",
        targetHanzi = "在 快速 变化 的 时代 ， 只 靠 旧 经验 远远 不够 。",
        targetPinyin = "Zài kuàisù biànhuà de shídài , zhǐ kào jiù jīngyàn yuǎnyuǎn búgòu .",
        wordChips = listOf("在:Zài", "快速:kuàisù", "变化:biànhuà", "的:de", "时代:shídài", "，:,", "只:zhǐ", "靠:kào", "旧:jiù", "经验:jīngyàn", "远远:yuǎnyuǎn", "不够:búgòu", "。:."),
        correctAnswer = "在,快速,变化,的,时代,，,只,靠,旧,经验,远远,不够,。",
        audioToSpeak = "在快速变化的时代，只靠旧经验远远不够。"
    ),

    Exercise(
        id = "u99_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p1_m3_1", "不够", "búgòu", "tidak cukup"),
            MatchPairItem("u99_s1_p1_m3_2", "出现", "chūxiàn", "muncul"),
            MatchPairItem("u99_s1_p1_m3_3", "时代", "shídài", "zaman / era"),
            MatchPairItem("u99_s1_p1_m3_4", "趋势", "qūshì", "tren perkembangan")
        )
    ),

    Exercise(
        id = "u99_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak cukup",
        sentenceWithBlank = "不够 (________)",
        targetHanzi = "不够",
        targetPinyin = "búgòu",
        correctAnswer = "bugou",
        keyboardKeys = listOf("b", "u", "g", "o", "a", "e", "i", "n", "d", "h", "s", "t"),
        audioToSpeak = "不够"
    ),

    Exercise(
        id = "u99_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring perkembangan zaman, banyak profesi baru dan model kerja fleksibel bermunculan.",
        targetHanzi = "随着 时代 的 变迁 ， 许多 新 职业 不断 出现 。",
        targetPinyin = "Suízhe shídài de biànqiān , xǔduō xīn zhíyè búduàn chūxiàn .",
        wordChips = listOf("随着:Suízhe", "时代:shídài", "的:de", "变迁:biànqiān", "，:,", "许多:xǔduō", "新:xīn", "职业:zhíyè", "不断:búduàn", "出现:chūxiàn", "。:."),
        correctAnswer = "随着,时代,的,变迁,，,许多,新,职业,不断,出现,。",
        illustrationRes = 0,
        audioToSpeak = "随着时代的变迁，许多新职业不断出现。"
    ),

    Exercise(
        id = "u99_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过去 的 传统 流程 效率 不够 高 ， 急需 改革 。",
        targetPinyin = "Guòqù de chuántǒng liúchéng xiàolǜ búgòu gāo , jíxū gǎigé .",
        targetTranslation = "Alur kerja tradisional di masa lalu kurang efisien sehingga sangat perlu direformasi.",
        correctAnswer = "Guòqù de chuántǒng liúchéng xiàolǜ búgòu gāo , jíxū gǎigé .\n过去 的 传统 流程 效率 不够 高 ， 急需 改革 。",
        options = listOf(
            "Guòqù de chuántǒng liúchéng xiàolǜ búgòu gāo , jíxū gǎigé .\n过去 的 传统 流程 效率 不够 高 ， 急需 改革 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "过去的传统流程效率不够高，急需改革。"
    ),

    Exercise(
        id = "u99_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出现",
        targetPinyin = "chūxiàn",
        targetTranslation = "muncul",
        correctAnswer = "muncul",
        audioToSpeak = "出现",
        pictureOptions = listOf(
            PictureOption("u99_s1_p1_opt7_1", "muncul", "", R.drawable.art_sun_morning, true),
            PictureOption("u99_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u99_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u99_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u99_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muncul",
        sentenceWithBlank = "出现 (________)",
        targetHanzi = "出现",
        targetPinyin = "chūxiàn",
        correctAnswer = "chuxian",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "n", "e", "o", "g", "b", "d"),
        audioToSpeak = "出现"
    ),

    Exercise(
        id = "u99_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pasar muncul tren konsumsi hijau yang semakin diminati generasi muda.",
        targetHanzi = "市场 上 出现 了 绿色 消费 的 全新 发展 趋势 。",
        targetPinyin = "Shìchǎng shàng chūxiàn le lǜsè xiāofèi de quánxīn fāzhǎn qūshì .",
        wordChips = listOf("市场:Shìchǎng", "上:shàng", "出现:chūxiàn", "了:le", "绿色:lǜsè", "消费:xiāofèi", "的:de", "全新:quánxīn", "发展:fāzhǎn", "趋势:qūshì", "。:."),
        correctAnswer = "市场,上,出现,了,绿色,消费,的,全新,发展,趋势,。",
        audioToSpeak = "市场上出现了绿色消费的全新发展趋势。"
    ),

    Exercise(
        id = "u99_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p1_m10_1", "不够", "búgòu", "kurang memadai"),
            MatchPairItem("u99_s1_p1_m10_2", "出现", "chūxiàn", "timbul / bermunculan"),
            MatchPairItem("u99_s1_p1_m10_3", "变迁", "biànqiān", "perubahan zaman"),
            MatchPairItem("u99_s1_p1_m10_4", "改革", "gǎigé", "reformasi")
        )
    )
)

val bab99Stage1Part2Exercises = listOf(
    Exercise(
        id = "u99_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此",
        targetPinyin = "cǐ",
        targetTranslation = "ini",
        correctAnswer = "ini",
        audioToSpeak = "此",
        pictureOptions = listOf(
            PictureOption("u99_s1_p2_opt1_1", "ini", "", R.drawable.art_pos_front, true),
            PictureOption("u99_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u99_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u99_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u99_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Oleh karena itu, kita harus terus belajar agar mampu beradaptasi dengan perubahan zaman.",
        targetHanzi = "因 此 ， 我们 必须 持续 学习 适应 时代 变化 。",
        targetPinyin = "Yīn cǐ , wǒmen bìxū chíxù xuéxí shìyìng shídài biànhuà .",
        wordChips = listOf("因:Yīn", "此:cǐ", "，:,", "我们:wǒmen", "必须:bìxū", "持续:chíxù", "学习:xuéxí", "适应:shìyìng", "时代:shídài", "变化:biànhuà", "。:."),
        correctAnswer = "因,此,，,我们,必须,持续,学习,适应,时代,变化,。",
        audioToSpeak = "因此，我们必须持续学习适应时代变化。"
    ),

    Exercise(
        id = "u99_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p2_m3_1", "此", "cǐ", "ini"),
            MatchPairItem("u99_s1_p2_m3_2", "从来", "cónglái", "sejak dulu / selalu"),
            MatchPairItem("u99_s1_p2_m3_3", "创新", "chuàngxīn", "inovasi"),
            MatchPairItem("u99_s1_p2_m3_4", "代替", "dàitì", "menggantikan")
        )
    ),

    Exercise(
        id = "u99_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ini",
        sentenceWithBlank = "此 (________)",
        targetHanzi = "此",
        targetPinyin = "cǐ",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "此"
    ),

    Exercise(
        id = "u99_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuan teknologi sejak dulu tidak pernah berhenti membawa kemudahan baru bagi manusia.",
        targetHanzi = "科技 创新 的 脚步 从来 没有 停止 过 。",
        targetPinyin = "Kējì chuàngxīn de jiǎobù cónglái méiyǒu tíngzhǐ guò .",
        wordChips = listOf("科技:Kējì", "创新:chuàngxīn", "的:de", "脚步:jiǎobù", "从来:cónglái", "没有:méiyǒu", "停止:tíngzhǐ", "过:guò", "。:."),
        correctAnswer = "科技,创新,的,脚步,从来,没有,停止,过,。",
        illustrationRes = 0,
        audioToSpeak = "科技创新的脚步从来没有停止过。"
    ),

    Exercise(
        id = "u99_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自 此 以后 ， 移动 支付 逐步 代替 了 传统 现金 。",
        targetPinyin = "Zì cǐ yǐhòu , yídòng zhīfù zhúbù dàitì le chuántǒng xiànjīn .",
        targetTranslation = "Sejak saat ini dan seterusnya, pembayaran seluler bertahap menggantikan uang tunai tradisional.",
        correctAnswer = "Zì cǐ yǐhòu , yídòng zhīfù zhúbù dàitì le chuántǒng xiànjīn .\n自 此 以后 ， 移动 支付 逐步 代替 了 传统 现金 。",
        options = listOf(
            "Zì cǐ yǐhòu , yídòng zhīfù zhúbù dàitì le chuántǒng xiànjīn .\n自 此 以后 ， 移动 支付 逐步 代替 了 传统 现金 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "自此以后，移动支付逐步代替了传统现金。"
    ),

    Exercise(
        id = "u99_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从来",
        targetPinyin = "cónglái",
        targetTranslation = "sejak dulu / selalu",
        correctAnswer = "sejak dulu / selalu",
        audioToSpeak = "从来",
        pictureOptions = listOf(
            PictureOption("u99_s1_p2_opt7_1", "sejak dulu / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u99_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u99_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u99_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak dulu / selalu",
        sentenceWithBlank = "从来 (________)",
        targetHanzi = "从来",
        targetPinyin = "cónglái",
        correctAnswer = "conglai",
        keyboardKeys = listOf("c", "o", "n", "g", "l", "a", "i", "e", "u", "b", "d", "s"),
        audioToSpeak = "从来"
    ),

    Exercise(
        id = "u99_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek berkata ia tidak pernah membayangkan kota ini akan berubah semodern sekarang.",
        targetHanzi = "爷爷 说 他 从来 没 想 过 家乡 会 如此 现代 。",
        targetPinyin = "Yéye shuō tā cónglái méi xiǎng guò jiāxiāng huì rúcǐ xiàndài .",
        wordChips = listOf("爷爷:Yéye", "说:shuō", "他:tā", "从来:cónglái", "没:méi", "想:xiǎng", "过:guò", "家乡:jiāxiāng", "会:huì", "如此:rúcǐ", "现代:xiàndài", "。:."),
        correctAnswer = "爷爷,说,他,从来,没,想,过,家乡,会,如此,现代,。",
        audioToSpeak = "爷爷说他从来没想过家乡会如此现代。"
    ),

    Exercise(
        id = "u99_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p2_m10_1", "因此", "yīncǐ", "oleh sebab itu"),
            MatchPairItem("u99_s1_p2_m10_2", "从来", "cónglái", "dari dulu"),
            MatchPairItem("u99_s1_p2_m10_3", "逐步", "zhúbù", "secara bertahap"),
            MatchPairItem("u99_s1_p2_m10_4", "支付", "zhīfù", "pembayaran")
        )
    )
)
