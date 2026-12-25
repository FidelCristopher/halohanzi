package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage2Part1Exercises = listOf(
    Exercise(
        id = "u156_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划",
        targetPinyin = "huá",
        targetTranslation = "mendayung",
        correctAnswer = "mendayung",
        audioToSpeak = "划",
        pictureOptions = listOf(
            PictureOption("u156_s2_p1_opt1_1", "mendayung", "", R.drawable.art_sport_swim, true),
            PictureOption("u156_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u156_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u156_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简历",
        targetPinyin = "jiǎnlì",
        targetTranslation = "daftar riwayat hidup / CV",
        correctAnswer = "daftar riwayat hidup / CV",
        audioToSpeak = "简历",
        pictureOptions = listOf(
            PictureOption("u156_s2_p1_opt2_1", "daftar riwayat hidup / CV", "", R.drawable.art_work_clipboard, true),
            PictureOption("u156_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u156_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u156_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u156_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s2_p1_m3_1", "划", "huá", "mendayung"),
            MatchPairItem("u156_s2_p1_m3_2", "简历", "jiǎnlì", "daftar riwayat hidup / CV"),
            MatchPairItem("u156_s2_p1_m3_3", "就业", "jiùyè", "mendapat pekerjaan"),
            MatchPairItem("u156_s2_p1_m3_4", "离职", "lízhí", "meninggalkan pekerjaan")
        )
    ),

    Exercise(
        id = "u156_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendayung",
        sentenceWithBlank = "划 (________)",
        targetHanzi = "划",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "j", "i", "n", "l", "y", "e", "z", "c", "s"),
        audioToSpeak = "划"
    ),

    Exercise(
        id = "u156_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar riwayat hidup / CV",
        sentenceWithBlank = "简历 (________)",
        targetHanzi = "简历",
        targetPinyin = "jiǎnlì",
        correctAnswer = "jianli",
        keyboardKeys = listOf("j", "i", "a", "n", "l", "h", "u", "y", "e", "z", "c", "s"),
        audioToSpeak = "简历"
    ),

    Exercise(
        id = "u156_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 大家 在 公园 的 湖面 上 一起 划 船 放松 。",
        targetPinyin = "Zhōumò dàjiā zài gōngyuán de húmiàn shàng yìqǐ huá chuán fàngsōng .",
        targetTranslation = "Akhir pekan semua orang bersama-sama mendayung perahu di danau taman untuk bersantai.",
        correctAnswer = "Zhōumò dàjiā zài gōngyuán de húmiàn shàng yìqǐ huá chuán fàngsōng .\n周末 大家 在 公园 的 湖面 上 一起 划 船 放松 。",
        options = listOf(
            "Zhōumò dàjiā zài gōngyuán de húmiàn shàng yìqǐ huá chuán fàngsōng .\n周末 大家 在 公园 的 湖面 上 一起 划 船 放松 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "周末大家在公园的湖面上一起划船放松。"
    ),

    Exercise(
        id = "u156_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "求职 之前 请 认真 修改 个人 简历 并 突出 优势 。",
        targetPinyin = "Qiúzhí zhīqián qǐng rènzhēn xiūgǎi gèrén jiǎnlì bìng tūchū yōushì .",
        targetTranslation = "Sebelum melamar kerja, harap perbaiki CV pribadi dengan saksama dan tonjolkan keunggulan.",
        correctAnswer = "Qiúzhí zhīqián qǐng rènzhēn xiūgǎi gèrén jiǎnlì bìng tūchū yōushì .\n求职 之前 请 认真 修改 个人 简历 并 突出 优势 。",
        options = listOf(
            "Qiúzhí zhīqián qǐng rènzhēn xiūgǎi gèrén jiǎnlì bìng tūchū yōushì .\n求职 之前 请 认真 修改 个人 简历 并 突出 优势 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "求职之前请认真修改个人简历并突出优势。"
    ),

    Exercise(
        id = "u156_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sudah mengirimkan daftar riwayat hidupnya ke lima perusahaan teknologi.",
        targetHanzi = "她 已经 向 五 家 科技 公司 投递 了 简历 。",
        targetPinyin = "Tā yǐjīng xiàng wǔ jiā kējì gōngsī tóudì le jiǎnlì .",
        wordChips = listOf("她:Tā", "已经:yǐjīng", "向:xiàng", "五:wǔ", "家:jiā", "科技:kējì", "公司:gōngsī", "投递:tóudì", "了:le", "简历:jiǎnlì", "。:."),
        correctAnswer = "她,已经,向,五,家,科技,公司,投递,了,简历,。",
        illustrationRes = 0,
        audioToSpeak = "她已经向五家科技公司投递了简历。"
    ),

    Exercise(
        id = "u156_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota tim mendayung seirama agar perahu melaju lebih cepat.",
        targetHanzi = "队员 们 齐心 划 桨 让 小船 前进 得 更 快 。",
        targetPinyin = "Duìyuán men qíxīn huá jiǎng ràng xiǎochuán qiánjìn de gèng kuài .",
        wordChips = listOf("队员:Duìyuán", "们:men", "齐心:qíxīn", "划:huá", "桨:jiǎng", "让:ràng", "小船:xiǎochuán", "前进:qiánjìn", "得:de", "更:gèng", "快:kuài", "。:."),
        correctAnswer = "队员,们,齐心,划,桨,让,小船,前进,得,更,快,。",
        audioToSpeak = "队员们齐心划桨让小船前进得更快。"
    ),

    Exercise(
        id = "u156_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daftar riwayat hidup yang ringkas dan jelas lebih mudah menarik perhatian perekrut.",
        targetHanzi = "简洁 清晰 的 简历 更 容易 获得 面试 机会 。",
        targetPinyin = "Jiǎnjié qīngxī de jiǎnlì gèng róngyì huòdé miànshì jīhuì .",
        wordChips = listOf("简洁:Jiǎnjié", "清晰:qīngxī", "的:de", "简历:jiǎnlì", "更:gèng", "容易:róngyì", "获得:huòdé", "面试:miànshì", "机会:jīhuì", "。:."),
        correctAnswer = "简洁,清晰,的,简历,更,容易,获得,面试,机会,。",
        audioToSpeak = "简洁清晰的简历更容易获得面试机会。"
    )
)

val bab156Stage2Part2Exercises = listOf(
    Exercise(
        id = "u156_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就业",
        targetPinyin = "jiùyè",
        targetTranslation = "mendapat pekerjaan",
        correctAnswer = "mendapat pekerjaan",
        audioToSpeak = "就业",
        pictureOptions = listOf(
            PictureOption("u156_s2_p2_opt1_1", "mendapat pekerjaan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u156_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u156_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u156_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        targetTranslation = "meninggalkan pekerjaan",
        correctAnswer = "meninggalkan pekerjaan",
        audioToSpeak = "离职",
        pictureOptions = listOf(
            PictureOption("u156_s2_p2_opt2_1", "meninggalkan pekerjaan", "", R.drawable.art_trans_go, true),
            PictureOption("u156_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u156_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u156_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s2_p2_m3_1", "就业", "jiùyè", "mendapat pekerjaan"),
            MatchPairItem("u156_s2_p2_m3_2", "离职", "lízhí", "meninggalkan pekerjaan"),
            MatchPairItem("u156_s2_p2_m3_3", "划", "huá", "mendayung"),
            MatchPairItem("u156_s2_p2_m3_4", "简历", "jiǎnlì", "daftar riwayat hidup / CV")
        )
    ),

    Exercise(
        id = "u156_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendapat pekerjaan",
        sentenceWithBlank = "就业 (________)",
        targetHanzi = "就业",
        targetPinyin = "jiùyè",
        correctAnswer = "jiuye",
        keyboardKeys = listOf("j", "i", "u", "y", "e", "l", "z", "h", "a", "n", "c", "s"),
        audioToSpeak = "就业"
    ),

    Exercise(
        id = "u156_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan pekerjaan",
        sentenceWithBlank = "离职 (________)",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        correctAnswer = "lizhi",
        keyboardKeys = listOf("l", "i", "z", "h", "j", "u", "y", "e", "a", "n", "c", "s"),
        audioToSpeak = "离职"
    ),

    Exercise(
        id = "u156_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 就业 指导 中心 每年 都 举办 春季 招聘会 。",
        targetPinyin = "Dàxué jiùyè zhǐdǎo zhōngxīn měinián dōu jǔbàn chūnjì zhāopìnhuì .",
        targetTranslation = "Pusat bimbingan karier universitas setiap tahun menyelenggarakan bursa kerja musim semi.",
        correctAnswer = "Dàxué jiùyè zhǐdǎo zhōngxīn měinián dōu jǔbàn chūnjì zhāopìnhuì .\n大学 就业 指导 中心 每年 都 举办 春季 招聘会 。",
        options = listOf(
            "Dàxué jiùyè zhǐdǎo zhōngxīn měinián dōu jǔbàn chūnjì zhāopìnhuì .\n大学 就业 指导 中心 每年 都 举办 春季 招聘会 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "大学就业指导中心每年都举办春季招聘会。"
    ),

    Exercise(
        id = "u156_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "办理 离职 手续 之前 ， 请 先 完成 工作 交接 。",
        targetPinyin = "Bànlǐ lízhí shǒuxù zhīqián , qǐng xiān wánchéng gōngzuò jiāojiē .",
        targetTranslation = "Sebelum mengurus prosedur pengunduran diri, harap selesaikan serah terima pekerjaan terlebih dahulu.",
        correctAnswer = "Bànlǐ lízhí shǒuxù zhīqián , qǐng xiān wánchéng gōngzuò jiāojiē .\n办理 离职 手续 之前 ， 请 先 完成 工作 交接 。",
        options = listOf(
            "Bànlǐ lízhí shǒuxù zhīqián , qǐng xiān wánchéng gōngzuò jiāojiē .\n办理 离职 手续 之前 ， 请 先 完成 工作 交接 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "办理离职手续之前，请先完成工作交接。"
    ),

    Exercise(
        id = "u156_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tingkat serapan kerja lulusan tahun ini meningkat stabil dibanding tahun lalu.",
        targetHanzi = "今年 毕业生 的 就业 率 稳步 提高 。",
        targetPinyin = "Jīnnián bìyèshēng de jiùyè lǜ wěnbù tígāo .",
        wordChips = listOf("今年:Jīnnián", "毕业生:bìyèshēng", "的:de", "就业:jiùyè", "率:lǜ", "稳步:wěnbù", "提高:tígāo", "。:."),
        correctAnswer = "今年,毕业生,的,就业,率,稳步,提高,。",
        illustrationRes = 0,
        audioToSpeak = "今年毕业生的就业率稳步提高。"
    ),

    Exercise(
        id = "u156_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai keahlian praktis membantu lulusan baru lebih cepat mendapat pekerjaan.",
        targetHanzi = "掌握 实用 技能 有助于 顺利 就业 。",
        targetPinyin = "Zhǎngwò shíyòng jìnéng yǒuzhùyú shùnlì jiùyè .",
        wordChips = listOf("掌握:Zhǎngwò", "实用:shíyòng", "技能:jìnéng", "有助于:yǒuzhùyú", "顺利:shùnlì", "就业:jiùyè", "。:."),
        correctAnswer = "掌握,实用,技能,有助于,顺利,就业,。",
        audioToSpeak = "掌握实用技能有助于顺利就业。"
    ),

    Exercise(
        id = "u156_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rekan kerja senior itu akan meninggalkan pekerjaannya akhir bulan ini.",
        targetHanzi = "那 位 资深 同事 本 月 底 正式 离职 。",
        targetPinyin = "Nà wèi zīshēn tóngshì běn yuè dǐ zhèngshì lízhí .",
        wordChips = listOf("那:Nà", "位:wèi", "资深:zīshēn", "同事:tóngshì", "本:běn", "月:yuè", "底:dǐ", "正式:zhèngshì", "离职:lízhí", "。:."),
        correctAnswer = "那,位,资深,同事,本,月,底,正式,离职,。",
        audioToSpeak = "那位资深同事本月底正式离职。"
    )
)
