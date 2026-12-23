package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage5Part1Exercises = listOf(
    Exercise(
        id = "u151_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        targetTranslation = "mendaftar akun / registrasi",
        correctAnswer = "mendaftar akun / registrasi",
        audioToSpeak = "注册",
        pictureOptions = listOf(
            PictureOption("u151_s5_p1_opt1_1", "mendaftar akun / registrasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u151_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u151_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mahasiswa baru harus menyelesaikan registrasi daring sebelum semester dimulai.",
        targetHanzi = "新生 开学 前 必须 完成 网上 注册 。",
        targetPinyin = "Xīnshēng kāixué qián bìxū wánchéng wǎngshàng zhùcè .",
        wordChips = listOf("新生:Xīnshēng", "开学:kāixué", "前:qián", "必须:bìxū", "完成:wánchéng", "网上:wǎngshàng", "注册:zhùcè", "。:."),
        correctAnswer = "新生,开学,前,必须,完成,网上,注册,。",
        audioToSpeak = "新生开学前必须完成网上注册。"
    ),

    Exercise(
        id = "u151_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s5_p1_m3_1", "注册", "zhùcè", "mendaftar / registrasi"),
            MatchPairItem("u151_s5_p1_m3_2", "专心", "zhuānxīn", "tekun / penuh perhatian"),
            MatchPairItem("u151_s5_p1_m3_3", "自觉", "zìjué", "sadar diri / berinisiatif"),
            MatchPairItem("u151_s5_p1_m3_4", "嘴巴", "zuǐba", "mulut")
        )
    ),

    Exercise(
        id = "u151_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaftar akun / registrasi",
        sentenceWithBlank = "注册 (________)",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        correctAnswer = "zhuce",
        keyboardKeys = listOf("z", "h", "u", "c", "e", "a", "n", "x", "i", "j", "b", "o"),
        audioToSpeak = "注册"
    ),

    Exercise(
        id = "u151_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketika belajar dengan penuh perhatian, efisiensi memahami materi meningkat drastis.",
        targetHanzi = "专心 听讲 时 ， 理解 效率 会 大幅 提高 。",
        targetPinyin = "Zhuānxīn tīngjiǎng shí , lǐjiě xiàolǜ huì dàfú tígāo .",
        wordChips = listOf("专心:Zhuānxīn", "听讲:tīngjiǎng", "时:shí", "，:,", "理解:lǐjiě", "效率:xiàolǜ", "会:huì", "大幅:dàfú", "提高:tígāo", "。:."),
        correctAnswer = "专心,听讲,时,，,理解,效率,会,大幅,提高,。",
        illustrationRes = 0,
        audioToSpeak = "专心听讲时，理解效率会大幅提高。"
    ),

    Exercise(
        id = "u151_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 电子 邮箱 注册 账号 后 就 可以 免费 下载 资料 。",
        targetPinyin = "Yòng diànzǐ yóuxiāng zhùcè zhànghào hòu jiù kěyǐ miǎnfèi xiàzǎi zīliào .",
        targetTranslation = "Setelah mendaftar akun dengan email, kamu dapat mengunduh materi secara gratis.",
        correctAnswer = "Yòng diànzǐ yóuxiāng zhùcè zhànghào hòu jiù kěyǐ miǎnfèi xiàzǎi zīliào .\n用 电子 邮箱 注册 账号 后 就 可以 免费 下载 资料 。",
        options = listOf(
            "Yòng diànzǐ yóuxiāng zhùcè zhànghào hòu jiù kěyǐ miǎnfèi xiàzǎi zīliào .\n用 电子 邮箱 注册 账号 后 就 可以 免费 下载 资料 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "用电子邮箱注册账号后就可以免费下载资料。"
    ),

    Exercise(
        id = "u151_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        targetTranslation = "tekun / penuh perhatian",
        correctAnswer = "tekun / penuh perhatian",
        audioToSpeak = "专心",
        pictureOptions = listOf(
            PictureOption("u151_s5_p1_opt7_1", "tekun / penuh perhatian", "", R.drawable.art_edu_study, true),
            PictureOption("u151_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u151_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tekun / penuh perhatian",
        sentenceWithBlank = "专心 (________)",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        correctAnswer = "zhuanxin",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "x", "i", "c", "e", "j", "b", "o"),
        audioToSpeak = "专心"
    ),

    Exercise(
        id = "u151_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan bermain ponsel sambil mengerjakan tugas, kerjakan satu hal dengan tekun.",
        targetHanzi = "做 作业 要 专心 ， 不要 一心二用 。",
        targetPinyin = "Zuò zuòyè yào zhuānxīn , búyào yìxīn'èryòng .",
        wordChips = listOf("做:Zuò", "作业:zuòyè", "要:yào", "专心:zhuānxīn", "，:,", "不要:búyào", "一心二用:yìxīn'èryòng", "。:."),
        correctAnswer = "做,作业,要,专心,，,不要,一心二用,。",
        audioToSpeak = "做作业要专心，不要一心二用。"
    ),

    Exercise(
        id = "u151_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 专心 致志 地 研读 论文 ， 连 午饭 都 忘 了 吃 。",
        targetPinyin = "Tā zhuānxīn zhìzhì de yándú lùnwén , lián wǔfàn dōu wàng le chī .",
        targetTranslation = "Dia menelaah makalah dengan penuh konsentrasi hingga lupa makan siang.",
        correctAnswer = "Tā zhuānxīn zhìzhì de yándú lùnwén , lián wǔfàn dōu wàng le chī .\n他 专心 致志 地 研读 论文 ， 连 午饭 都 忘 了 吃 。",
        options = listOf(
            "Tā zhuānxīn zhìzhì de yándú lùnwén , lián wǔfàn dōu wàng le chī .\n他 专心 致志 地 研读 论文 ， 连 午饭 都 忘 了 吃 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "他专心致志地研读论文，连午饭都忘了吃。"
    )
)

val bab151Stage5Part2Exercises = listOf(
    Exercise(
        id = "u151_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自觉",
        targetPinyin = "zìjué",
        targetTranslation = "sadar diri / berinisiatif",
        correctAnswer = "sadar diri / berinisiatif",
        audioToSpeak = "自觉",
        pictureOptions = listOf(
            PictureOption("u151_s5_p2_opt1_1", "sadar diri / berinisiatif", "", R.drawable.art_person_murid, true),
            PictureOption("u151_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u151_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanpa perlu diingatkan guru, dia selalu berinisiatif mengulang pelajaran tiap malam.",
        targetHanzi = "他 每天 晚上 都 自觉 复习 功课 。",
        targetPinyin = "Tā měitiān wǎnshang dōu zìjué fùxí gōngkè .",
        wordChips = listOf("他:Tā", "每天:měitiān", "晚上:wǎnshang", "都:dōu", "自觉:zìjué", "复习:fùxí", "功课:gōngkè", "。:."),
        correctAnswer = "他,每天,晚上,都,自觉,复习,功课,。",
        audioToSpeak = "他每天晚上都自觉复习功课。"
    ),

    Exercise(
        id = "u151_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s5_p2_m3_1", "自觉", "zìjué", "sadar diri / berinisiatif"),
            MatchPairItem("u151_s5_p2_m3_2", "嘴巴", "zuǐba", "mulut"),
            MatchPairItem("u151_s5_p2_m3_3", "注册", "zhùcè", "mendaftar / registrasi"),
            MatchPairItem("u151_s5_p2_m3_4", "专心", "zhuānxīn", "tekun / penuh perhatian")
        )
    ),

    Exercise(
        id = "u151_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sadar diri / berinisiatif",
        sentenceWithBlank = "自觉 (________)",
        targetHanzi = "自觉",
        targetPinyin = "zìjué",
        correctAnswer = "zijue",
        keyboardKeys = listOf("z", "i", "j", "u", "e", "b", "a", "h", "c", "n", "x", "o"),
        audioToSpeak = "自觉"
    ),

    Exercise(
        id = "u151_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berlatih pelafalan Mandarin, bukalah mulut dengan jelas agar suaranya bulat.",
        targetHanzi = "练习 发音 时 嘴巴 要 张 开 才 标准 。",
        targetPinyin = "Liànxí fāyīn shí zuǐba yào zhāng kāi cái biāozhǔn .",
        wordChips = listOf("练习:Liànxí", "发音:fāyīn", "时:shí", "嘴巴:zuǐba", "要:yào", "张:zhāng", "开:kāi", "才:cái", "标准:biāozhǔn", "。:."),
        correctAnswer = "练习,发音,时,嘴巴,要,张,开,才,标准,。",
        illustrationRes = 0,
        audioToSpeak = "练习发音时嘴巴要张开才标准。"
    ),

    Exercise(
        id = "u151_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公共 场所 ， 每个 人 都 应当 自觉 遵守 秩序 。",
        targetPinyin = "Zài gōnggòng chǎngsuǒ , měigè rén dōu yīngdāng zìjué zūnshǒu zhìxù .",
        targetTranslation = "Di tempat umum, setiap orang hendaknya sadar diri mematuhi ketertiban.",
        correctAnswer = "Zài gōnggòng chǎngsuǒ , měigè rén dōu yīngdāng zìjué zūnshǒu zhìxù .\n在 公共 场所 ， 每个 人 都 应当 自觉 遵守 秩序 。",
        options = listOf(
            "Zài gōnggòng chǎngsuǒ , měigè rén dōu yīngdāng zìjué zūnshǒu zhìxù .\n在 公共 场所 ， 每个 人 都 应当 自觉 遵守 秩序 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "在公共场所，每个人都应当自觉遵守秩序。"
    ),

    Exercise(
        id = "u151_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        targetTranslation = "mulut",
        correctAnswer = "mulut",
        audioToSpeak = "嘴巴",
        pictureOptions = listOf(
            PictureOption("u151_s5_p2_opt7_1", "mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u151_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u151_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulut",
        sentenceWithBlank = "嘴巴 (________)",
        targetHanzi = "嘴巴",
        targetPinyin = "zuǐba",
        correctAnswer = "zuiba",
        keyboardKeys = listOf("z", "u", "i", "b", "a", "j", "e", "h", "c", "n", "x", "o"),
        audioToSpeak = "嘴巴"
    ),

    Exercise(
        id = "u151_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik kecil itu pandai sekali berbicara dengan sopan sehingga disukai semua orang.",
        targetHanzi = "小 妹妹 嘴巴 很 甜 ， 说话 很有礼貌 。",
        targetPinyin = "Xiǎo mèimei zuǐba hěn tián , shuōhuà hěnyǒulǐmào .",
        wordChips = listOf("小:Xiǎo", "妹妹:mèimei", "嘴巴:zuǐba", "很:hěn", "甜:tián", "，:,", "说话:shuōhuà", "很有礼貌:hěnyǒulǐmào", "。:."),
        correctAnswer = "小,妹妹,嘴巴,很,甜,，,说话,很有礼貌,。",
        audioToSpeak = "小妹妹嘴巴很甜，说话很有礼貌。"
    ),

    Exercise(
        id = "u151_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "培养 专心 观察 与 自觉 学习 的 习惯 令 人 受益 终身 。",
        targetPinyin = "Péiyǎng zhuānxīn guānchá yǔ zìjué xuéxí de xíguàn lìng rén shòuyì zhōngshēn .",
        targetTranslation = "Menumbuhkan kebiasaan tekun mengamati dan belajar atas kesadaran diri bermanfaat seumur hidup.",
        correctAnswer = "Péiyǎng zhuānxīn guānchá yǔ zìjué xuéxí de xíguàn lìng rén shòuyì zhōngshēn .\n培养 专心 观察 与 自觉 学习 的 习惯 令 人 受益 终身 。",
        options = listOf(
            "Péiyǎng zhuānxīn guānchá yǔ zìjué xuéxí de xíguàn lìng rén shòuyì zhōngshēn .\n培养 专心 观察 与 自觉 学习 的 习惯 令 人 受益 终身 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "培养专心观察与自觉学习的习惯令人受益终身。"
    )
)
