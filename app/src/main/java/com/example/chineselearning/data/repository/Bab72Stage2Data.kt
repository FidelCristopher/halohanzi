package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE 2
// =========================================================================

val bab72Stage2Part1Exercises = listOf(
    Exercise(
        id = "u72_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加快",
        targetPinyin = "jiākuài",
        targetTranslation = "mempercepat",
        correctAnswer = "mempercepat",
        audioToSpeak = "加快",
        pictureOptions = listOf(
            PictureOption("u72_s2_p1_opt1_1", "mempercepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u72_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u72_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u72_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u72_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bank mempercepat proses persetujuan pinjaman bagi usaha kecil.",
        targetHanzi = "银行 加快 了 小微 企业 贷款 的 审批 速度",
        targetPinyin = "Yínháng jiākuài le xiǎowēi qǐyè dàikuǎn de shěnpī sùdù",
        wordChips = listOf("银行:Yínháng", "加快:jiākuài", "了:le", "小微:xiǎowēi", "企业:qǐyè", "贷款:dàikuǎn", "的:de", "审批:shěnpī", "速度:sùdù"),
        correctAnswer = "银行,加快,了,小微,企业,贷款,的,审批,速度",
        audioToSpeak = "银行加快了小微企业贷款的审批速度。"
    ),

    Exercise(
        id = "u72_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p1_m3_1", "加快", "jiākuài", "mempercepat"),
            MatchPairItem("u72_s2_p1_m3_2", "价钱", "jiàqián", "harga"),
            MatchPairItem("u72_s2_p1_m3_3", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u72_s2_p1_m3_4", "公道", "gōngdao", "wajar / adil")
        )
    ),

    Exercise(
        id = "u72_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercepat",
        sentenceWithBlank = "加快 (________)",
        targetHanzi = "加快",
        targetPinyin = "jiākuài",
        correctAnswer = "jiakuai",
        keyboardKeys = listOf("j", "i", "a", "k", "u", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "加快"
    ),

    Exercise(
        id = "u72_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga pakaian di toko ini wajar dan potongannya juga rapi.",
        targetHanzi = "这家 店 衣服 的 价钱 很 公道 款式 也 好",
        targetPinyin = "Zhèjiā diàn yīfu de jiàqián hěn gōngdao kuǎnshì yě hǎo",
        wordChips = listOf("这家:Zhèjiā", "店:diàn", "衣服:yīfu", "的:de", "价钱:jiàqián", "很:hěn", "公道:gōngdao", "款式:kuǎnshì", "也:yě", "好:hǎo"),
        correctAnswer = "这家,店,衣服,的,价钱,很,公道,款式,也,好",
        illustrationRes = 0,
        audioToSpeak = "这家店衣服的价钱很公道，款式也好。"
    ),

    Exercise(
        id = "u72_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "项目 截止 日期 临近 ， 我们 必须 加快 进度 。",
        targetPinyin = "Xiàngmù jiézhǐ rìqī línjìn , wǒmen bìxū jiākuài jìndù .",
        targetTranslation = "Tenggat proyek makin dekat, kita harus mempercepat kemajuan kerja.",
        correctAnswer = "Xiàngmù jiézhǐ rìqī línjìn , wǒmen bìxū jiākuài jìndù .\n项目 截止 日期 临近 ， 我们 必须 加快 进度 。",
        options = listOf(
            "Xiàngmù jiézhǐ rìqī línjìn , wǒmen bìxū jiākuài jìndù .\n项目 截止 日期 临近 ， 我们 必须 加快 进度 。",
            "Gōngyuán qiūtiān jǐngsè yírén , wǒmen zhōumò yìqǐ sànbù .\n公园 秋天 景色 宜人 ， 我们 周末 一起 散步 。",
            "Shítáng wǔcān wèidào xiāngnóng , dàjiā chīde fēicháng mǎnzú .\n食堂 午餐 味道 香浓 ， 大家 吃得 非常 满足 。"
        ),
        audioToSpeak = "项目截止日期临近，我们必须加快进度。"
    ),

    Exercise(
        id = "u72_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价钱",
        targetPinyin = "jiàqián",
        targetTranslation = "harga",
        correctAnswer = "harga",
        audioToSpeak = "价钱",
        pictureOptions = listOf(
            PictureOption("u72_s2_p1_opt7_1", "harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u72_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u72_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u72_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga",
        sentenceWithBlank = "价钱 (________)",
        targetHanzi = "价钱",
        targetPinyin = "jiàqián",
        correctAnswer = "jiaqian",
        keyboardKeys = listOf("j", "i", "a", "q", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "价钱"
    ),

    Exercise(
        id = "u72_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi, berapa harga sekilo buah apel segar ini?",
        targetHanzi = "请问 这种 新鲜 苹果 一斤 是 什么 价钱",
        targetPinyin = "Qǐngwèn zhèzhǒng xīnxiān píngguǒ yìjīn shì shénme jiàqián",
        wordChips = listOf("请问:Qǐngwèn", "这种:zhèzhǒng", "新鲜:xīnxiān", "苹果:píngguǒ", "一斤:yìjīn", "是:shì", "什么:shénme", "价钱:jiàqián"),
        correctAnswer = "请问,这种,新鲜,苹果,一斤,是,什么,价钱",
        audioToSpeak = "请问这种新鲜苹果一斤是什么价钱？"
    ),

    Exercise(
        id = "u72_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p1_m10_1", "加快", "jiākuài", "mempercepat"),
            MatchPairItem("u72_s2_p1_m10_2", "价钱", "jiàqián", "harga"),
            MatchPairItem("u72_s2_p1_m10_3", "进度", "jìndù", "progres / kemajuan"),
            MatchPairItem("u72_s2_p1_m10_4", "苹果", "píngguǒ", "apel")
        )
    )
)

val bab72Stage2Part2Exercises = listOf(
    Exercise(
        id = "u72_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进入",
        targetPinyin = "jìnrù",
        targetTranslation = "memasuki / masuk",
        correctAnswer = "memasuki / masuk",
        audioToSpeak = "进入",
        pictureOptions = listOf(
            PictureOption("u72_s2_p2_opt1_1", "memasuki / masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u72_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u72_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u72_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah memasuki bank silakan ambil nomor antrean di mesin.",
        targetHanzi = "进入 银行 大厅 后 请 先 在 机器 上 取号",
        targetPinyin = "Jìnrù yínháng dàtīng hòu qǐng xiān zài jīqì shang qǔhào",
        wordChips = listOf("进入:Jìnrù", "银行:yínháng", "大厅:dàtīng", "后:hòu", "请:qǐng", "先:xiān", "在:zài", "机器:jīqì", "上:shang", "取号:qǔhào"),
        correctAnswer = "进入,银行,大厅,后,请,先,在,机器,上,取号",
        audioToSpeak = "进入银行大厅后请先在机器上取号。"
    ),

    Exercise(
        id = "u72_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p2_m3_1", "进入", "jìnrù", "memasuki / masuk"),
            MatchPairItem("u72_s2_p2_m3_2", "进行", "jìnxíng", "melaksanakan / berlangsung"),
            MatchPairItem("u72_s2_p2_m3_3", "大厅", "dàtīng", "aula / lobi"),
            MatchPairItem("u72_s2_p2_m3_4", "顺利", "shùnlì", "lancar")
        )
    ),

    Exercise(
        id = "u72_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasuki / masuk",
        sentenceWithBlank = "进入 (________)",
        targetHanzi = "进入",
        targetPinyin = "jìnrù",
        correctAnswer = "jinru",
        keyboardKeys = listOf("j", "i", "n", "r", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "进入"
    ),

    Exercise(
        id = "u72_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Diskusi penyusunan anggaran tahunan sedang berlangsung dengan lancar.",
        targetHanzi = "年度 预算 讨论 会议 正在 顺利 进行 中",
        targetPinyin = "Niándù yùsuàn tǎolùn huìyì zhèngzài shùnlì jìnxíng zhōng",
        wordChips = listOf("年度:Niándù", "预算:yùsuàn", "讨论:tǎolùn", "会议:huìyì", "正在:zhèngzài", "顺利:shùnlì", "进行:jìnxíng", "中:zhōng"),
        correctAnswer = "年度,预算,讨论,会议,正在,顺利,进行,中",
        illustrationRes = 0,
        audioToSpeak = "年度预算讨论会议正在顺利进行中。"
    ),

    Exercise(
        id = "u72_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 理财 决定 前 应该 进行 充分 调查 。",
        targetPinyin = "Zuò lǐcái juédìng qián yīnggāi jìnxíng chōngfèn diàochá .",
        targetTranslation = "Sebelum mengambil keputusan investasi kita perlu melakukan survei mendalam.",
        correctAnswer = "Zuò lǐcái juédìng qián yīnggāi jìnxíng chōngfèn diàochá .\n做 理财 决定 前 应该 进行 充分 调查 。",
        options = listOf(
            "Zuò lǐcái juédìng qián yīnggāi jìnxíng chōngfèn diàochá .\n做 理财 决定 前 应该 进行 充分 调查 。",
            "Qù hǎibiān yóuyǒng qián yīnggāi zuòhǎo rèshēn zhǔnbèi .\n去 海边 游泳 前 应该 做好 热身 准备 。",
            "Jìn diànyǐngyuàn guānkàn qián yīnggāi tiáochéng jìngyīn móshì .\n进 电影院 观看 前 应该 调成 静音 模式 。"
        ),
        audioToSpeak = "做理财决定前应该进行充分调查。"
    ),

    Exercise(
        id = "u72_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        targetTranslation = "melaksanakan / berlangsung",
        correctAnswer = "melaksanakan / berlangsung",
        audioToSpeak = "进行",
        pictureOptions = listOf(
            PictureOption("u72_s2_p2_opt7_1", "melaksanakan / berlangsung", "", R.drawable.art_work_office, true),
            PictureOption("u72_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u72_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u72_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u72_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaksanakan / berlangsung",
        sentenceWithBlank = "进行 (________)",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        correctAnswer = "jinxing",
        keyboardKeys = listOf("j", "i", "n", "x", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "进行"
    ),

    Exercise(
        id = "u72_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Proyek ini sekarang sudah memasuki tahap pengujian terakhir.",
        targetHanzi = "这个 项目 现在 已经 进入 最后 测试 阶段",
        targetPinyin = "Zhège xiàngmù xiànzài yǐjīng jìnrù zuìhòu cèshì jiēduàn",
        wordChips = listOf("这个:Zhège", "项目:xiàngmù", "现在:xiànzài", "已经:yǐjīng", "进入:jìnrù", "最后:zuìhòu", "测试:cèshì", "阶段:jiēduàn"),
        correctAnswer = "这个,项目,现在,已经,进入,最后,测试,阶段",
        audioToSpeak = "这个项目现在已经进入最后测试阶段。"
    ),

    Exercise(
        id = "u72_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p2_m10_1", "加快", "jiākuài", "mempercepat"),
            MatchPairItem("u72_s2_p2_m10_2", "价钱", "jiàqián", "harga"),
            MatchPairItem("u72_s2_p2_m10_3", "进入", "jìnrù", "memasuki"),
            MatchPairItem("u72_s2_p2_m10_4", "进行", "jìnxíng", "melaksanakan")
        )
    )
)
