package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage3Part1Exercises = listOf(
    Exercise(
        id = "u158_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        targetTranslation = "bos / pemilik usaha",
        correctAnswer = "bos / pemilik usaha",
        audioToSpeak = "老板",
        pictureOptions = listOf(
            PictureOption("u158_s3_p1_opt1_1", "bos / pemilik usaha", "", R.drawable.art_work_gentleman, true),
            PictureOption("u158_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u158_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u158_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领带",
        targetPinyin = "lǐngdài",
        targetTranslation = "dasi",
        correctAnswer = "dasi",
        audioToSpeak = "领带",
        pictureOptions = listOf(
            PictureOption("u158_s3_p1_opt2_1", "dasi", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u158_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u158_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u158_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s3_p1_m3_1", "老板", "lǎobǎn", "bos / pemilik usaha"),
            MatchPairItem("u158_s3_p1_m3_2", "领带", "lǐngdài", "dasi"),
            MatchPairItem("u158_s3_p1_m3_3", "领导", "lǐngdǎo", "memimpin / pemimpin"),
            MatchPairItem("u158_s3_p1_m3_4", "令", "lìng", "memerintah / perintah")
        )
    ),

    Exercise(
        id = "u158_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bos / pemilik usaha",
        sentenceWithBlank = "老板 (________)",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "n", "i", "g", "d", "e", "u", "s", "h"),
        audioToSpeak = "老板"
    ),

    Exercise(
        id = "u158_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dasi",
        sentenceWithBlank = "领带 (________)",
        targetHanzi = "领带",
        targetPinyin = "lǐngdài",
        correctAnswer = "lingdai",
        keyboardKeys = listOf("l", "i", "n", "g", "d", "a", "o", "b", "e", "u", "s", "h"),
        audioToSpeak = "领带"
    ),

    Exercise(
        id = "u158_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 书店 的 老板 热情 好客 ， 深受 读者 喜爱 。",
        targetPinyin = "Zhè jiā shūdiàn de lǎobǎn rèqíng hàokè , shēnshòu dúzhě xǐ'ài .",
        targetTranslation = "Pemilik toko buku ini sangat ramah dan disukai para pembaca.",
        correctAnswer = "Zhè jiā shūdiàn de lǎobǎn rèqíng hàokè , shēnshòu dúzhě xǐ'ài .\n这 家 书店 的 老板 热情 好客 ， 深受 读者 喜爱 。",
        options = listOf(
            "Zhè jiā shūdiàn de lǎobǎn rèqíng hàokè , shēnshòu dúzhě xǐ'ài .\n这 家 书店 的 老板 热情 好客 ， 深受 读者 喜爱 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "这家书店的老板热情好客，深受读者喜爱。"
    ),

    Exercise(
        id = "u158_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "参加 正式 商务 谈判 时 ， 他 挑选 了 一 条 深蓝 领带 。",
        targetPinyin = "Cānjiā zhèngshì shāngwù tánpàn shí , tā tiāoxuǎn le yì tiáo shēnlán lǐngdài .",
        targetTranslation = "Saat menghadiri negosiasi bisnis resmi, ia memilih sehelai dasi biru tua.",
        correctAnswer = "Cānjiā zhèngshì shāngwù tánpàn shí , tā tiāoxuǎn le yì tiáo shēnlán lǐngdài .\n参加 正式 商务 谈判 时 ， 他 挑选 了 一 条 深蓝 领带 。",
        options = listOf(
            "Cānjiā zhèngshì shāngwù tánpàn shí , tā tiāoxuǎn le yì tiáo shēnlán lǐngdài .\n参加 正式 商务 谈判 时 ， 他 挑选 了 一 条 深蓝 领带 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "参加正式商务谈判时，他挑选了一条深蓝领带。"
    ),

    Exercise(
        id = "u158_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dasi sutra ini sangat serasi dipadukan dengan kemeja putihnya.",
        targetHanzi = "这 条 领带 配 白 衬衫 非常 得体 。",
        targetPinyin = "Zhè tiáo lǐngdài pèi bái chènshān fēicháng détǐ .",
        wordChips = listOf("这:Zhè", "条:tiáo", "领带:lǐngdài", "配:pèi", "白:bái", "衬衫:chènshān", "非常:fēicháng", "得体:détǐ", "。:."),
        correctAnswer = "这,条,领带,配,白,衬衫,非常,得体,。",
        illustrationRes = 0,
        audioToSpeak = "这条领带配白衬衫非常得体。"
    ),

    Exercise(
        id = "u158_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bos kami selalu menghargai saran inovatif dari setiap karyawan.",
        targetHanzi = "我们 老板 非常 尊重 员工 的 创意 建议 。",
        targetPinyin = "Wǒmen lǎobǎn fēicháng zūnzhòng yuángōng de chuàngyì jiànyì .",
        wordChips = listOf("我们:Wǒmen", "老板:lǎobǎn", "非常:fēicháng", "尊重:zūnzhòng", "员工:yuángōng", "的:de", "创意:chuàngyì", "建议:jiànyì", "。:."),
        correctAnswer = "我们,老板,非常,尊重,员工,的,创意,建议,。",
        audioToSpeak = "我们老板非常尊重员工的创意建议。"
    ),

    Exercise(
        id = "u158_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia merapikan dasinya sebelum melangkah masuk ke ruang wawancara.",
        targetHanzi = "进入 面试 间 前 他 整理 了 一下 领带 。",
        targetPinyin = "Jìnrù miànshì jiān qián tā zhěnglǐ le yíxià lǐngdài .",
        wordChips = listOf("进入:Jìnrù", "面试:miànshì", "间:jiān", "前:qián", "他:tā", "整理:zhěnglǐ", "了:le", "一下:yíxià", "领带:lǐngdài", "。:."),
        correctAnswer = "进入,面试,间,前,他,整理,了,一下,领带,。",
        audioToSpeak = "进入面试间前他整理了一下领带。"
    )
)

val bab158Stage3Part2Exercises = listOf(
    Exercise(
        id = "u158_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领导",
        targetPinyin = "lǐngdǎo",
        targetTranslation = "memimpin / pemimpin",
        correctAnswer = "memimpin / pemimpin",
        audioToSpeak = "领导",
        pictureOptions = listOf(
            PictureOption("u158_s3_p2_opt1_1", "memimpin / pemimpin", "", R.drawable.art_work_office, true),
            PictureOption("u158_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u158_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u158_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u158_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "令",
        targetPinyin = "lìng",
        targetTranslation = "memerintah / perintah",
        correctAnswer = "memerintah / perintah",
        audioToSpeak = "令",
        pictureOptions = listOf(
            PictureOption("u158_s3_p2_opt2_1", "memerintah / perintah", "", R.drawable.art_person_guru, true),
            PictureOption("u158_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u158_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u158_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u158_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s3_p2_m3_1", "领导", "lǐngdǎo", "memimpin / pemimpin"),
            MatchPairItem("u158_s3_p2_m3_2", "令", "lìng", "memerintah / perintah"),
            MatchPairItem("u158_s3_p2_m3_3", "老板", "lǎobǎn", "bos / pemilik usaha"),
            MatchPairItem("u158_s3_p2_m3_4", "领带", "lǐngdài", "dasi")
        )
    ),

    Exercise(
        id = "u158_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin / pemimpin",
        sentenceWithBlank = "领导 (________)",
        targetHanzi = "领导",
        targetPinyin = "lǐngdǎo",
        correctAnswer = "lingdao",
        keyboardKeys = listOf("l", "i", "n", "g", "d", "a", "o", "b", "e", "u", "s", "h"),
        audioToSpeak = "领导"
    ),

    Exercise(
        id = "u158_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memerintah / perintah",
        sentenceWithBlank = "令 (________)",
        targetHanzi = "令",
        targetPinyin = "lìng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "d", "a", "o", "b", "e", "u", "s", "h"),
        audioToSpeak = "令"
    ),

    Exercise(
        id = "u158_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 她 的 卓越 领导 下 ， 这 支 团队 屡创 佳绩 。",
        targetPinyin = "Zài tā de zhuóyuè lǐngdǎo xià , zhè zhī tuánduì lǚchuàng jiājì .",
        targetTranslation = "Di bawah kepemimpinannya yang cemerlang, tim ini berulang kali mencetak prestasi gemilang.",
        correctAnswer = "Zài tā de zhuóyuè lǐngdǎo xià , zhè zhī tuánduì lǚchuàng jiājì .\n在 她 的 卓越 领导 下 ， 这 支 团队 屡创 佳绩 。",
        options = listOf(
            "Zài tā de zhuóyuè lǐngdǎo xià , zhè zhī tuánduì lǚchuàng jiājì .\n在 她 的 卓越 领导 下 ， 这 支 团队 屡创 佳绩 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "在她的卓越领导下，这支团队屡创佳绩。"
    ),

    Exercise(
        id = "u158_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 创新 成果 令 所有 与会 专家 感到 振奋 。",
        targetPinyin = "Zhè xiàng chuàngxīn chéngguǒ lìng suǒyǒu yǔhuì zhuānjiā gǎndào zhènfèn .",
        targetTranslation = "Hasil inovasi ini membuat semua ahli peserta rapat merasa bersemangat.",
        correctAnswer = "Zhè xiàng chuàngxīn chéngguǒ lìng suǒyǒu yǔhuì zhuānjiā gǎndào zhènfèn .\n这 项 创新 成果 令 所有 与会 专家 感到 振奋 。",
        options = listOf(
            "Zhè xiàng chuàngxīn chéngguǒ lìng suǒyǒu yǔhuì zhuānjiā gǎndào zhènfèn .\n这 项 创新 成果 令 所有 与会 专家 感到 振奋 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项创新成果令所有与会专家感到振奋。"
    ),

    Exercise(
        id = "u158_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemimpin yang baik selalu memberi teladan dan menginspirasi seluruh tim.",
        targetHanzi = "优秀 的 领导 懂得 激励 团队 成员 。",
        targetPinyin = "Yōuxiù de lǐngdǎo dǒngdé jīlì tuánduì chéngyuán .",
        wordChips = listOf("优秀:Yōuxiù", "的:de", "领导:lǐngdǎo", "懂得:dǒngdé", "激励:jīlì", "团队:tuánduì", "成员:chéngyuán", "。:."),
        correctAnswer = "优秀,的,领导,懂得,激励,团队,成员,。",
        illustrationRes = 0,
        audioToSpeak = "优秀的领导懂得激励团队成员。"
    ),

    Exercise(
        id = "u158_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil survei kepuasan pelanggan kali ini sangat memuaskan semua pihak.",
        targetHanzi = "这 次 客户 满意 度 结果 令 人 欣慰 。",
        targetPinyin = "Zhè cì kèhù mǎnyì dù jiéguǒ lìng rén xīnwèi .",
        wordChips = listOf("这:Zhè", "次:cì", "客户:kèhù", "满意:mǎnyì", "度:dù", "结果:jiéguǒ", "令:lìng", "人:rén", "欣慰:xīnwèi", "。:."),
        correctAnswer = "这,次,客户,满意,度,结果,令,人,欣慰,。",
        audioToSpeak = "这次客户满意度结果令人欣慰。"
    ),

    Exercise(
        id = "u158_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pimpinan perusahaan menyetujui usulan anggaran untuk proyek riset ini.",
        targetHanzi = "公司 领导 批准 了 这 项 研发 预算 。",
        targetPinyin = "Gōngsī lǐngdǎo pīzhǔn le zhè xiàng yánfā yùsuàn .",
        wordChips = listOf("公司:Gōngsī", "领导:lǐngdǎo", "批准:pīzhǔn", "了:le", "这:zhè", "项:xiàng", "研发:yánfā", "预算:yùsuàn", "。:."),
        correctAnswer = "公司,领导,批准,了,这,项,研发,预算,。",
        audioToSpeak = "公司领导批准了这项研发预算。"
    )
)
