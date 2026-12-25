package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage2Part1Exercises = listOf(
    Exercise(
        id = "u163_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        targetTranslation = "risiko",
        correctAnswer = "risiko",
        audioToSpeak = "风险",
        pictureOptions = listOf(
            PictureOption("u163_s2_p1_opt1_1", "risiko", "", R.drawable.art_log_question, true),
            PictureOption("u163_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u163_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u163_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u163_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        targetTranslation = "memperbarui",
        correctAnswer = "memperbarui",
        audioToSpeak = "更新",
        pictureOptions = listOf(
            PictureOption("u163_s2_p1_opt2_1", "memperbarui", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u163_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u163_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u163_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u163_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s2_p1_m3_1", "风险", "fēngxiǎn", "risiko"),
            MatchPairItem("u163_s2_p1_m3_2", "更新", "gēngxīn", "memperbarui"),
            MatchPairItem("u163_s2_p1_m3_3", "机器", "jīqì", "mesin"),
            MatchPairItem("u163_s2_p1_m3_4", "开业", "kāiyè", "membuka usaha")
        )
    ),

    Exercise(
        id = "u163_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "risiko",
        sentenceWithBlank = "风险 (________)",
        targetHanzi = "风险",
        targetPinyin = "fēngxiǎn",
        correctAnswer = "fengxian",
        keyboardKeys = listOf("f", "e", "n", "g", "x", "i", "a", "j", "q", "k", "y", "o"),
        audioToSpeak = "风险"
    ),

    Exercise(
        id = "u163_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbarui",
        sentenceWithBlank = "更新 (________)",
        targetHanzi = "更新",
        targetPinyin = "gēngxīn",
        correctAnswer = "gengxin",
        keyboardKeys = listOf("g", "e", "n", "x", "i", "f", "a", "j", "q", "k", "y", "o"),
        audioToSpeak = "更新"
    ),

    Exercise(
        id = "u163_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 投资 都 伴随 风险 ， 切忌 盲目 跟风 决策 。",
        targetPinyin = "Rènhé tóuzī dōu bànsuí fēngxiǎn , qièjì mángmù gēnfēng juécè .",
        targetTranslation = "Setiap investasi selalu disertai risiko, hindari mengambil keputusan ikut-ikutan tanpa analisis.",
        correctAnswer = "Rènhé tóuzī dōu bànsuí fēngxiǎn , qièjì mángmù gēnfēng juécè .\n任何 投资 都 伴随 风险 ， 切忌 盲目 跟风 决策 。",
        options = listOf(
            "Rènhé tóuzī dōu bànsuí fēngxiǎn , qièjì mángmù gēnfēng juécè .\n任何 投资 都 伴随 风险 ， 切忌 盲目 跟风 决策 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "任何投资都伴随风险，切忌盲目跟风决策。"
    ),

    Exercise(
        id = "u163_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为 提升 用户 体验 ， 应用 程序 每 月 都 会 更新 版本 。",
        targetPinyin = "Wèi tíshēng yònghù tǐyàn , yìngyòng chéngxù měi yuè dōu huì gēngxīn bǎnběn .",
        targetTranslation = "Untuk meningkatkan pengalaman pengguna, aplikasi selalu memperbarui versi setiap bulan.",
        correctAnswer = "Wèi tíshēng yònghù tǐyàn , yìngyòng chéngxù měi yuè dōu huì gēngxīn bǎnběn .\n为 提升 用户 体验 ， 应用 程序 每 月 都 会 更新 版本 。",
        options = listOf(
            "Wèi tíshēng yònghù tǐyàn , yìngyòng chéngxù měi yuè dōu huì gēngxīn bǎnběn .\n为 提升 用户 体验 ， 应用 程序 每 月 都 会 更新 版本 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "为提升用户体验，应用程序每月都会更新版本。"
    ),

    Exercise(
        id = "u163_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memperbarui pengetahuan kita terus-menerus mengikuti perkembangan zaman.",
        targetHanzi = "我们 要 不断 更新 自己 的 知识 结构 。",
        targetPinyin = "Wǒmen yào búduàn gēngxīn zìjǐ de zhīshi jiégòu .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "不断:búduàn", "更新:gēngxīn", "自己:zìjǐ", "的:de", "知识:zhīshi", "结构:jiégòu", "。:."),
        correctAnswer = "我们,要,不断,更新,自己,的,知识,结构,。",
        illustrationRes = 0,
        audioToSpeak = "我们要不断更新自己的知识结构。"
    ),

    Exercise(
        id = "u163_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim manajemen proyek telah menyiapkan rencana untuk mengurangi risiko operasional.",
        targetHanzi = "团队 制定 了 有效 降低 风险 的 方案 。",
        targetPinyin = "Tuánduì zhìdìng le yǒuxiào jiàngdī fēngxiǎn de fāng'àn .",
        wordChips = listOf("团队:Tuánduì", "制定:zhìdìng", "了:le", "有效:yǒuxiào", "降低:jiàngdī", "风险:fēngxiǎn", "的:de", "方案:fāng'àn", "。:."),
        correctAnswer = "团队,制定,了,有效,降低,风险,的,方案,。",
        audioToSpeak = "团队制定了有效降低风险的方案。"
    ),

    Exercise(
        id = "u163_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situs web perusahaan memperbarui daftar produk dan harga terbaru setiap pagi.",
        targetHanzi = "公司 官网 每天 早上 更新 最新 资讯 。",
        targetPinyin = "Gōngsī guānwǎng měitiān zǎoshang gēngxīn zuìxīn zīxùn .",
        wordChips = listOf("公司:Gōngsī", "官网:guānwǎng", "每天:měitiān", "早上:zǎoshang", "更新:gēngxīn", "最新:zuìxīn", "资讯:zīxùn", "。:."),
        correctAnswer = "公司,官网,每天,早上,更新,最新,资讯,。",
        audioToSpeak = "公司官网每天早上更新最新资讯。"
    )
)

val bab163Stage2Part2Exercises = listOf(
    Exercise(
        id = "u163_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        targetTranslation = "mesin",
        correctAnswer = "mesin",
        audioToSpeak = "机器",
        pictureOptions = listOf(
            PictureOption("u163_s2_p2_opt1_1", "mesin", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u163_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u163_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u163_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u163_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        targetTranslation = "membuka usaha",
        correctAnswer = "membuka usaha",
        audioToSpeak = "开业",
        pictureOptions = listOf(
            PictureOption("u163_s2_p2_opt2_1", "membuka usaha", "", R.drawable.art_shop_mall, true),
            PictureOption("u163_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u163_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u163_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u163_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s2_p2_m3_1", "机器", "jīqì", "mesin"),
            MatchPairItem("u163_s2_p2_m3_2", "开业", "kāiyè", "membuka usaha"),
            MatchPairItem("u163_s2_p2_m3_3", "风险", "fēngxiǎn", "risiko"),
            MatchPairItem("u163_s2_p2_m3_4", "更新", "gēngxīn", "memperbarui")
        )
    ),

    Exercise(
        id = "u163_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin",
        sentenceWithBlank = "机器 (________)",
        targetHanzi = "机器",
        targetPinyin = "jīqì",
        correctAnswer = "jiqi",
        keyboardKeys = listOf("j", "i", "q", "k", "a", "y", "e", "f", "n", "g", "x", "o"),
        audioToSpeak = "机器"
    ),

    Exercise(
        id = "u163_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka usaha",
        sentenceWithBlank = "开业 (________)",
        targetHanzi = "开业",
        targetPinyin = "kāiyè",
        correctAnswer = "kaiye",
        keyboardKeys = listOf("k", "a", "i", "y", "e", "j", "q", "f", "n", "g", "x", "o"),
        audioToSpeak = "开业"
    ),

    Exercise(
        id = "u163_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 智能 机器 能够 精准 完成 复杂 的 组装 任务 。",
        targetPinyin = "Zhè tái zhìnéng jīqì nénggòu jīngzhǔn wánchéng fùzá de zǔzhuāng rènwu .",
        targetTranslation = "Mesin cerdas ini mampu menyelesaikan tugas perakitan yang rumit secara presisi.",
        correctAnswer = "Zhè tái zhìnéng jīqì nénggòu jīngzhǔn wánchéng fùzá de zǔzhuāng rènwu .\n这 台 智能 机器 能够 精准 完成 复杂 的 组装 任务 。",
        options = listOf(
            "Zhè tái zhìnéng jīqì nénggòu jīngzhǔn wánchéng fùzá de zǔzhuāng rènwu .\n这 台 智能 机器 能够 精准 完成 复杂 的 组装 任务 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "这台智能机器能够精准完成复杂的组装任务。"
    ),

    Exercise(
        id = "u163_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "祝贺 你 的 新 书店 正式 开业 ， 祝 生意 兴隆 ！",
        targetPinyin = "Zhùhè nǐ de xīn shūdiàn zhèngshì kāiyè , zhù shēngyi xīnglóng !",
        targetTranslation = "Selamat atas pembukaan resmi toko buku barumu, semoga usahanya maju pesat!",
        correctAnswer = "Zhùhè nǐ de xīn shūdiàn zhèngshì kāiyè , zhù shēngyi xīnglóng !\n祝贺 你 的 新 书店 正式 开业 ， 祝 生意 兴隆 ！",
        options = listOf(
            "Zhùhè nǐ de xīn shūdiàn zhèngshì kāiyè , zhù shēngyi xīnglóng !\n祝贺 你 的 新 书店 正式 开业 ， 祝 生意 兴隆 ！",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "祝贺你的新书店正式开业，祝生意兴隆！"
    ),

    Exercise(
        id = "u163_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kafe organik milik temanku baru saja resmi dibuka hari ini.",
        targetHanzi = "朋友 的 有机 咖啡馆 今天 正式 开业 了 。",
        targetPinyin = "Péngyou de yǒujī kāfēiguǎn jīntiān zhèngshì kāiyè le .",
        wordChips = listOf("朋友:Péngyou", "的:de", "有机:yǒujī", "咖啡馆:kāfēiguǎn", "今天:jīntiān", "正式:zhèngshì", "开业:kāiyè", "了:le", "。:."),
        correctAnswer = "朋友,的,有机,咖啡馆,今天,正式,开业,了,。",
        illustrationRes = 0,
        audioToSpeak = "朋友的有机咖啡馆今天正式开业了。"
    ),

    Exercise(
        id = "u163_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menyalakan mesin, harap periksa kembali seluruh sakelar pengaman.",
        targetHanzi = "启动 机器 前 请 先 检查 安全 开关 。",
        targetPinyin = "Qǐdòng jīqì qián qǐng xiān jiǎnchá ānquán kāiguān .",
        wordChips = listOf("启动:Qǐdòng", "机器:jīqì", "前:qián", "请:qǐng", "先:xiān", "检查:jiǎnchá", "安全:ānquán", "开关:kāiguān", "。:."),
        correctAnswer = "启动,机器,前,请,先,检查,安全,开关,。",
        audioToSpeak = "启动机器前请先检查安全开关。"
    ),

    Exercise(
        id = "u163_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama pekan pembukaan usaha, semua minuman mendapat potongan harga.",
        targetHanzi = "新 店 开业 期间 所有 饮品 均 享 优惠 。",
        targetPinyin = "Xīn diàn kāiyè qījiān suǒyǒu yǐnpǐn jūn xiǎng yōuhuì .",
        wordChips = listOf("新:Xīn", "店:diàn", "开业:kāiyè", "期间:qījiān", "所有:suǒyǒu", "饮品:yǐnpǐn", "均:jūn", "享:xiǎng", "优惠:yōuhuì", "。:."),
        correctAnswer = "新,店,开业,期间,所有,饮品,均,享,优惠,。",
        audioToSpeak = "新店开业期间所有饮品均享优惠。"
    )
)
