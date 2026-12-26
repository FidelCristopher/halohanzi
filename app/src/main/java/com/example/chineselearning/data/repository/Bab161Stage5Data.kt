package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage5Part1Exercises = listOf(
    Exercise(
        id = "u161_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        targetTranslation = "nomor rekening / akun",
        correctAnswer = "nomor rekening / akun",
        audioToSpeak = "账号",
        pictureOptions = listOf(
            PictureOption("u161_s5_p1_opt1_1", "nomor rekening / akun", "", R.drawable.art_digi_internet, true),
            PictureOption("u161_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u161_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u161_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u161_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账户",
        targetPinyin = "zhànghù",
        targetTranslation = "rekening / akun",
        correctAnswer = "rekening / akun",
        audioToSpeak = "账户",
        pictureOptions = listOf(
            PictureOption("u161_s5_p1_opt2_1", "rekening / akun", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u161_s5_p1_opt2_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u161_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u161_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s5_p1_m3_1", "账号", "zhànghào", "nomor rekening / akun"),
            MatchPairItem("u161_s5_p1_m3_2", "账户", "zhànghù", "rekening / akun"),
            MatchPairItem("u161_s5_p1_m3_3", "资格", "zīgé", "kualifikasi / syarat"),
            MatchPairItem("u161_s5_p1_m3_4", "资金", "zījīn", "dana / modal")
        )
    ),

    Exercise(
        id = "u161_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nomor rekening / akun",
        sentenceWithBlank = "账号 (________)",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        correctAnswer = "zhanghao",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "o", "u", "i", "e", "j", "s", "t"),
        audioToSpeak = "账号"
    ),

    Exercise(
        id = "u161_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekening / akun",
        sentenceWithBlank = "账户 (________)",
        targetHanzi = "账户",
        targetPinyin = "zhànghù",
        correctAnswer = "zhanghu",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "u", "o", "i", "e", "j", "s", "t"),
        audioToSpeak = "账户"
    ),

    Exercise(
        id = "u161_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "转账 之前 请 仔细 核对 收款 银行 账号 。",
        targetPinyin = "Zhuǎnzhàng zhīqián qǐng zǐxì héduì shōukuǎn yínháng zhànghào .",
        targetTranslation = "Sebelum mentransfer uang, harap periksa nomor rekening bank penerima dengan teliti.",
        correctAnswer = "Zhuǎnzhàng zhīqián qǐng zǐxì héduì shōukuǎn yínháng zhànghào .\n转账 之前 请 仔细 核对 收款 银行 账号 。",
        options = listOf(
            "Zhuǎnzhàng zhīqián qǐng zǐxì héduì shōukuǎn yínháng zhànghào .\n转账 之前 请 仔细 核对 收款 银行 账号 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "转账之前请仔细核对收款银行账号。"
    ),

    Exercise(
        id = "u161_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 保障 资金 安全 ， 请 定期 更换 账户 密码 。",
        targetPinyin = "Wèile bǎozhàng zījīn ānquán , qǐng dìngqī gēnghuàn zhànghù mìmǎ .",
        targetTranslation = "Demi menjaga keamanan dana, harap ganti kata sandi rekening secara berkala.",
        correctAnswer = "Wèile bǎozhàng zījīn ānquán , qǐng dìngqī gēnghuàn zhànghù mìmǎ .\n为了 保障 资金 安全 ， 请 定期 更换 账户 密码 。",
        options = listOf(
            "Wèile bǎozhàng zījīn ānquán , qǐng dìngqī gēnghuàn zhànghù mìmǎ .\n为了 保障 资金 安全 ， 请 定期 更换 账户 密码 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "为了保障资金安全，请定期更换账户密码。"
    ),

    Exercise(
        id = "u161_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan pernah membagikan kata sandi akun pribadi Anda kepada orang asing.",
        targetHanzi = "千万 不要 把 个人 账号 密码 告诉 陌生人 。",
        targetPinyin = "Qiānwàn búyào bǎ gèrén zhànghào mìmǎ gàosu mòshēngrén .",
        wordChips = listOf("千万:Qiānwàn", "不要:búyào", "把:bǎ", "个人:gèrén", "账号:zhànghào", "密码:mìmǎ", "告诉:gàosu", "陌生人:mòshēngrén", "。:."),
        correctAnswer = "千万,不要,把,个人,账号,密码,告诉,陌生人,。",
        illustrationRes = 0,
        audioToSpeak = "千万不要把个人账号密码告诉陌生人。"
    ),

    Exercise(
        id = "u161_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan kirimkan nomor rekening bank perusahaan melalui surel resmi.",
        targetHanzi = "请 通过 邮件 发送 公司 银行 账号 。",
        targetPinyin = "Qǐng tōngguò yóujiàn fāsòng gōngsī yínháng zhànghào .",
        wordChips = listOf("请:Qǐng", "通过:tōngguò", "邮件:yóujiàn", "发送:fāsòng", "公司:gōngsī", "银行:yínháng", "账号:zhànghào", "。:."),
        correctAnswer = "请,通过,邮件,发送,公司,银行,账号,。",
        audioToSpeak = "请通过邮件发送公司银行账号。"
    ),

    Exercise(
        id = "u161_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia baru saja membuka rekening tabungan baru di cabang bank terdekat.",
        targetHanzi = "他 刚 在 银行 开立 了 新 的 储蓄 账户 。",
        targetPinyin = "Tā gāng zài yínháng kāilì le xīn de chǔxù zhànghù .",
        wordChips = listOf("他:Tā", "刚:gāng", "在:zài", "银行:yínháng", "开立:kāilì", "了:le", "新:xīn", "的:de", "储蓄:chǔxù", "账户:zhànghù", "。:."),
        correctAnswer = "他,刚,在,银行,开立,了,新,的,储蓄,账户,。",
        audioToSpeak = "他刚在银行开立了新的储蓄账户。"
    )
)

val bab161Stage5Part2Exercises = listOf(
    Exercise(
        id = "u161_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        targetTranslation = "kualifikasi / syarat",
        correctAnswer = "kualifikasi / syarat",
        audioToSpeak = "资格",
        pictureOptions = listOf(
            PictureOption("u161_s5_p2_opt1_1", "kualifikasi / syarat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u161_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u161_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u161_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u161_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资金",
        targetPinyin = "zījīn",
        targetTranslation = "dana / modal",
        correctAnswer = "dana / modal",
        audioToSpeak = "资金",
        pictureOptions = listOf(
            PictureOption("u161_s5_p2_opt2_1", "dana / modal", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u161_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u161_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u161_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s5_p2_m3_1", "资格", "zīgé", "kualifikasi / syarat"),
            MatchPairItem("u161_s5_p2_m3_2", "资金", "zījīn", "dana / modal"),
            MatchPairItem("u161_s5_p2_m3_3", "账号", "zhànghào", "nomor rekening / akun"),
            MatchPairItem("u161_s5_p2_m3_4", "账户", "zhànghù", "rekening / akun")
        )
    ),

    Exercise(
        id = "u161_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualifikasi / syarat",
        sentenceWithBlank = "资格 (________)",
        targetHanzi = "资格",
        targetPinyin = "zīgé",
        correctAnswer = "zige",
        keyboardKeys = listOf("z", "i", "g", "e", "j", "n", "h", "a", "o", "u", "s", "t"),
        audioToSpeak = "资格"
    ),

    Exercise(
        id = "u161_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dana / modal",
        sentenceWithBlank = "资金 (________)",
        targetHanzi = "资金",
        targetPinyin = "zījīn",
        correctAnswer = "zijin",
        keyboardKeys = listOf("z", "i", "j", "n", "g", "e", "h", "a", "o", "u", "s", "t"),
        audioToSpeak = "资金"
    ),

    Exercise(
        id = "u161_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 严格 考核 后 ， 她 获得 了 金融 分析师 资格 。",
        targetPinyin = "Tōngguò yángé kǎohé hòu , tā huòdé le jīnróng fēnxīshī zīgé .",
        targetTranslation = "Setelah lolos evaluasi ketat, ia memperoleh kualifikasi analis keuangan.",
        correctAnswer = "Tōngguò yángé kǎohé hòu , tā huòdé le jīnróng fēnxīshī zīgé .\n通过 严格 考核 后 ， 她 获得 了 金融 分析师 资格 。",
        options = listOf(
            "Tōngguò yángé kǎohé hòu , tā huòdé le jīnróng fēnxīshī zīgé .\n通过 严格 考核 后 ， 她 获得 了 金融 分析师 资格 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "通过严格考核后，她获得了金融分析师资格。"
    ),

    Exercise(
        id = "u161_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 环保 创业 项目 成功 筹集 到 了 启动 资金 。",
        targetPinyin = "Zhè ge huánbǎo chuàngyè xiàngmù chénggōng chóují dào le qǐdòng zījīn .",
        targetTranslation = "Proyek rintisan ramah lingkungan ini berhasil menghimpun dana awal.",
        correctAnswer = "Zhè ge huánbǎo chuàngyè xiàngmù chénggōng chóují dào le qǐdòng zījīn .\n这 个 环保 创业 项目 成功 筹集 到 了 启动 资金 。",
        options = listOf(
            "Zhè ge huánbǎo chuàngyè xiàngmù chénggōng chóují dào le qǐdòng zījīn .\n这 个 环保 创业 项目 成功 筹集 到 了 启动 资金 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这个环保创业项目成功筹集到了启动资金。"
    ),

    Exercise(
        id = "u161_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengelolaan arus kas yang sehat menjaga kelancaran operasional perusahaan.",
        targetHanzi = "合理 规划 资金 流转 让 企业 运营 更 稳健 。",
        targetPinyin = "Hélǐ guīhuà zījīn liúzhuǎn ràng qǐyè yùnyíng gèng wěnjiàn .",
        wordChips = listOf("合理:Hélǐ", "规划:guīhuà", "资金:zījīn", "流转:liúzhuǎn", "让:ràng", "企业:qǐyè", "运营:yùnyíng", "更:gèng", "稳健:wěnjiàn", "。:."),
        correctAnswer = "合理,规划,资金,流转,让,企业,运营,更,稳健,。",
        illustrationRes = 0,
        audioToSpeak = "合理规划资金流转让企业运营更稳健。"
    ),

    Exercise(
        id = "u161_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim universitas kami berhasil meraih kualifikasi menuju babak final nasional.",
        targetHanzi = "我们 团队 顺利 获得 了 决赛 参赛 资格 。",
        targetPinyin = "Wǒmen tuánduì shùnlì huòdé le juésài cānsài zīgé .",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "顺利:shùnlì", "获得:huòdé", "了:le", "决赛:juésài", "参赛:cānsài", "资格:zīgé", "。:."),
        correctAnswer = "我们,团队,顺利,获得,了,决赛,参赛,资格,。",
        audioToSpeak = "我们团队顺利获得了决赛参赛资格。"
    ),

    Exercise(
        id = "u161_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh dana penelitian ini dialokasikan khusus untuk pengembangan energi surya.",
        targetHanzi = "这 笔 科研 资金 专门 用于 太阳能 开发 。",
        targetPinyin = "Zhè bǐ kēyán zījīn zhuānmén yòngyú tàiyángnéng kāifā .",
        wordChips = listOf("这:Zhè", "笔:bǐ", "科研:kēyán", "资金:zījīn", "专门:zhuānmén", "用于:yòngyú", "太阳能:tàiyángnéng", "开发:kāifā", "。:."),
        correctAnswer = "这,笔,科研,资金,专门,用于,太阳能,开发,。",
        audioToSpeak = "这笔科研资金专门用于太阳能开发。"
    )
)
