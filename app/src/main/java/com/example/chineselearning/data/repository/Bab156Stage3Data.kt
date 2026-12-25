package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage3Part1Exercises = listOf(
    Exercise(
        id = "u156_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        targetTranslation = "menghadapi",
        correctAnswer = "menghadapi",
        audioToSpeak = "面临",
        pictureOptions = listOf(
            PictureOption("u156_s3_p1_opt1_1", "menghadapi", "", R.drawable.art_log_question, true),
            PictureOption("u156_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u156_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u156_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面向",
        targetPinyin = "miànxiàng",
        targetTranslation = "berorientasi pada",
        correctAnswer = "berorientasi pada",
        audioToSpeak = "面向",
        pictureOptions = listOf(
            PictureOption("u156_s3_p1_opt2_1", "berorientasi pada", "", R.drawable.art_gram_future, true),
            PictureOption("u156_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u156_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u156_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s3_p1_m3_1", "面临", "miànlín", "menghadapi"),
            MatchPairItem("u156_s3_p1_m3_2", "面向", "miànxiàng", "berorientasi pada"),
            MatchPairItem("u156_s3_p1_m3_3", "聘请", "pìnqǐng", "merekrut / mempekerjakan"),
            MatchPairItem("u156_s3_p1_m3_4", "请求", "qǐngqiú", "meminta / permohonan")
        )
    ),

    Exercise(
        id = "u156_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi",
        sentenceWithBlank = "面临 (________)",
        targetHanzi = "面临",
        targetPinyin = "miànlín",
        correctAnswer = "mianlin",
        keyboardKeys = listOf("m", "i", "a", "n", "l", "x", "g", "p", "q", "u", "e", "o"),
        audioToSpeak = "面临"
    ),

    Exercise(
        id = "u156_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berorientasi pada",
        sentenceWithBlank = "面向 (________)",
        targetHanzi = "面向",
        targetPinyin = "miànxiàng",
        correctAnswer = "mianxiang",
        keyboardKeys = listOf("m", "i", "a", "n", "x", "g", "l", "p", "q", "u", "e", "o"),
        audioToSpeak = "面向"
    ),

    Exercise(
        id = "u156_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "初创 企业 在 成长 阶段 往往 面临 激烈 竞争 。",
        targetPinyin = "Chūchuàng qǐyè zài chéngzhǎng jiēduàn wǎngwǎng miànlín jīliè jìngzhēng .",
        targetTranslation = "Perusahaan rintisan pada tahap pertumbuhan kerap menghadapi persaingan sengit.",
        correctAnswer = "Chūchuàng qǐyè zài chéngzhǎng jiēduàn wǎngwǎng miànlín jīliè jìngzhēng .\n初创 企业 在 成长 阶段 往往 面临 激烈 竞争 。",
        options = listOf(
            "Chūchuàng qǐyè zài chéngzhǎng jiēduàn wǎngwǎng miànlín jīliè jìngzhēng .\n初创 企业 在 成长 阶段 往往 面临 激烈 竞争 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "初创企业在成长阶段往往面临激烈竞争。"
    ),

    Exercise(
        id = "u156_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 奖学金 计划 面向 全球 优秀 青年 开放 。",
        targetPinyin = "Zhè xiàng jiǎngxuéjīn jìhuà miànxiàng quánqiú yōuxiù qīngnián kāifàng .",
        targetTranslation = "Program beasiswa ini terbuka dan berorientasi bagi pemuda berprestasi di seluruh dunia.",
        correctAnswer = "Zhè xiàng jiǎngxuéjīn jìhuà miànxiàng quánqiú yōuxiù qīngnián kāifàng .\n这 项 奖学金 计划 面向 全球 优秀 青年 开放 。",
        options = listOf(
            "Zhè xiàng jiǎngxuéjīn jìhuà miànxiàng quánqiú yōuxiù qīngnián kāifàng .\n这 项 奖学金 计划 面向 全球 优秀 青年 开放 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项奖学金计划面向全球优秀青年开放。"
    ),

    Exercise(
        id = "u156_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat lulus, mahasiswa sering menghadapi pilihan penting mengenai masa depan.",
        targetHanzi = "毕业 时 学生 们 面临 重要 的 人生 选择 。",
        targetPinyin = "Bìyè shí xuésheng men miànlín zhòngyào de rénshēng xuǎnzé .",
        wordChips = listOf("毕业:Bìyè", "时:shí", "学生:xuésheng", "们:men", "面临:miànlín", "重要:zhòngyào", "的:de", "人生:rénshēng", "选择:xuǎnzé", "。:."),
        correctAnswer = "毕业,时,学生,们,面临,重要,的,人生,选择,。",
        illustrationRes = 0,
        audioToSpeak = "毕业时学生们面临重要的人生选择。"
    ),

    Exercise(
        id = "u156_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghadapi tantangan baru di tempat kerja dengan tenang.",
        targetHanzi = "我们 要 冷静 应对 面临 的 新 挑战 。",
        targetPinyin = "Wǒmen yào lěngjìng yìngduì miànlín de xīn tiǎozhàn .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "冷静:lěngjìng", "应对:yìngduì", "面临:miànlín", "的:de", "新:xīn", "挑战:tiǎozhàn", "。:."),
        correctAnswer = "我们,要,冷静,应对,面临,的,新,挑战,。",
        audioToSpeak = "我们要冷静应对面临的新挑战。"
    ),

    Exercise(
        id = "u156_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi pembelajaran ini ditujukan khusus bagi pelajar bahasa Mandarin pemula hingga mahir.",
        targetHanzi = "这 款 产品 主要 面向 职场 年轻 人群 。",
        targetPinyin = "Zhè kuǎn chǎnpǐn zhǔyào miànxiàng zhíchǎng niánqīng rénqún .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "产品:chǎnpǐn", "主要:zhǔyào", "面向:miànxiàng", "职场:zhíchǎng", "年轻:niánqīng", "人群:rénqún", "。:."),
        correctAnswer = "这,款,产品,主要,面向,职场,年轻,人群,。",
        audioToSpeak = "这款产品主要面向职场年轻人群。"
    )
)

val bab156Stage3Part2Exercises = listOf(
    Exercise(
        id = "u156_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        targetTranslation = "merekrut / mempekerjakan",
        correctAnswer = "merekrut / mempekerjakan",
        audioToSpeak = "聘请",
        pictureOptions = listOf(
            PictureOption("u156_s3_p2_opt1_1", "merekrut / mempekerjakan", "", R.drawable.art_work_office, true),
            PictureOption("u156_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u156_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u156_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u156_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请求",
        targetPinyin = "qǐngqiú",
        targetTranslation = "meminta / permohonan",
        correctAnswer = "meminta / permohonan",
        audioToSpeak = "请求",
        pictureOptions = listOf(
            PictureOption("u156_s3_p2_opt2_1", "meminta / permohonan", "", R.drawable.art_etq_bow, true),
            PictureOption("u156_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u156_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u156_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u156_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s3_p2_m3_1", "聘请", "pìnqǐng", "merekrut / mempekerjakan"),
            MatchPairItem("u156_s3_p2_m3_2", "请求", "qǐngqiú", "meminta / permohonan"),
            MatchPairItem("u156_s3_p2_m3_3", "面临", "miànlín", "menghadapi"),
            MatchPairItem("u156_s3_p2_m3_4", "面向", "miànxiàng", "berorientasi pada")
        )
    ),

    Exercise(
        id = "u156_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekrut / mempekerjakan",
        sentenceWithBlank = "聘请 (________)",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        correctAnswer = "pinqing",
        keyboardKeys = listOf("p", "i", "n", "q", "g", "u", "m", "a", "l", "x", "e", "o"),
        audioToSpeak = "聘请"
    ),

    Exercise(
        id = "u156_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta / permohonan",
        sentenceWithBlank = "请求 (________)",
        targetHanzi = "请求",
        targetPinyin = "qǐngqiú",
        correctAnswer = "qingqiu",
        keyboardKeys = listOf("q", "i", "n", "g", "u", "p", "m", "a", "l", "x", "e", "o"),
        audioToSpeak = "请求"
    ),

    Exercise(
        id = "u156_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 高薪 聘请 了 一 位 经验 丰富 的 法律 顾问 。",
        targetPinyin = "Gōngsī gāoxīn pìnqǐng le yí wèi jīngyàn fēngfù de fǎlǜ gùwèn .",
        targetTranslation = "Perusahaan merekrut seorang penasihat hukum berpengalaman dengan gaji tinggi.",
        correctAnswer = "Gōngsī gāoxīn pìnqǐng le yí wèi jīngyàn fēngfù de fǎlǜ gùwèn .\n公司 高薪 聘请 了 一 位 经验 丰富 的 法律 顾问 。",
        options = listOf(
            "Gōngsī gāoxīn pìnqǐng le yí wèi jīngyàn fēngfù de fǎlǜ gùwèn .\n公司 高薪 聘请 了 一 位 经验 丰富 的 法律 顾问 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "公司高薪聘请了一位经验丰富的法律顾问。"
    ),

    Exercise(
        id = "u156_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经理 认真 考虑 后 同意 了 她 的 调岗 请求 。",
        targetPinyin = "Jīnglǐ rènzhēn kǎolǜ hòu tóngyì le tā de diàogǎng qǐngqiú .",
        targetTranslation = "Setelah mempertimbangkan dengan saksama, manajer menyetujui permohonan mutasi divisinya.",
        correctAnswer = "Jīnglǐ rènzhēn kǎolǜ hòu tóngyì le tā de diàogǎng qǐngqiú .\n经理 认真 考虑 后 同意 了 她 的 调岗 请求 。",
        options = listOf(
            "Jīnglǐ rènzhēn kǎolǜ hòu tóngyì le tā de diàogǎng qǐngqiú .\n经理 认真 考虑 后 同意 了 她 的 调岗 请求 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经理认真考虑后同意了她的调岗请求。"
    ),

    Exercise(
        id = "u156_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami mengundang dan merekrut dua pengajar penutur asli baru semester ini.",
        targetHanzi = "学校 本 学期 聘请 了 两 位 外籍 教师 。",
        targetPinyin = "Xuéxiào běn xuéqī pìnqǐng le liǎng wèi wàijí jiàoshī .",
        wordChips = listOf("学校:Xuéxiào", "本:běn", "学期:xuéqī", "聘请:pìnqǐng", "了:le", "两:liǎng", "位:wèi", "外籍:wàijí", "教师:jiàoshī", "。:."),
        correctAnswer = "学校,本,学期,聘请,了,两,位,外籍,教师,。",
        illustrationRes = 0,
        audioToSpeak = "学校本学期聘请了两位外籍教师。"
    ),

    Exercise(
        id = "u156_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka merekrut arsitek ternama untuk merancang gedung kantor baru.",
        targetHanzi = "他们 聘请 著名 设计师 规划 新 办公楼 。",
        targetPinyin = "Tāmen pìnqǐng zhùmíng shèjìshī guīhuà xīn bàngōnglóu .",
        wordChips = listOf("他们:Tāmen", "聘请:pìnqǐng", "著名:zhùmíng", "设计师:shèjìshī", "规划:guīhuà", "新:xīn", "办公楼:bàngōnglóu", "。:."),
        correctAnswer = "他们,聘请,著名,设计师,规划,新,办公楼,。",
        audioToSpeak = "他们聘请著名设计师规划新办公楼。"
    ),

    Exercise(
        id = "u156_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika tim membutuhkan bantuan teknis, jangan ragu meminta dukungan rekan kerja.",
        targetHanzi = "遇到 困难 时 可以 礼貌 请求 同事 协助 。",
        targetPinyin = "Yùdào kùnnan shí kěyǐ lǐmào qǐngqiú tóngshì xiézhù .",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "时:shí", "可以:kěyǐ", "礼貌:lǐmào", "请求:qǐngqiú", "同事:tóngshì", "协助:xiézhù", "。:."),
        correctAnswer = "遇到,困难,时,可以,礼貌,请求,同事,协助,。",
        audioToSpeak = "遇到困难时可以礼貌请求同事协助。"
    )
)
