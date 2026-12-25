package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage1Part1Exercises = listOf(
    Exercise(
        id = "u158_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        targetTranslation = "memasang / instalasi",
        correctAnswer = "memasang / instalasi",
        audioToSpeak = "安装",
        pictureOptions = listOf(
            PictureOption("u158_s1_p1_opt1_1", "memasang / instalasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u158_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u158_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别",
        targetPinyin = "bié",
        targetTranslation = "berpisah",
        correctAnswer = "berpisah",
        audioToSpeak = "别",
        pictureOptions = listOf(
            PictureOption("u158_s1_p1_opt2_1", "berpisah", "", R.drawable.art_trans_go, true),
            PictureOption("u158_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u158_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u158_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s1_p1_m3_1", "安装", "ānzhuāng", "memasang / instalasi"),
            MatchPairItem("u158_s1_p1_m3_2", "别", "bié", "berpisah"),
            MatchPairItem("u158_s1_p1_m3_3", "才", "cái", "bakat / talenta"),
            MatchPairItem("u158_s1_p1_m3_4", "充分", "chōngfèn", "memadai / penuh")
        )
    ),

    Exercise(
        id = "u158_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasang / instalasi",
        sentenceWithBlank = "安装 (________)",
        targetHanzi = "安装",
        targetPinyin = "ānzhuāng",
        correctAnswer = "anzhuang",
        keyboardKeys = listOf("a", "n", "z", "h", "u", "g", "b", "i", "e", "c", "o", "f"),
        audioToSpeak = "安装"
    ),

    Exercise(
        id = "u158_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpisah",
        sentenceWithBlank = "别 (________)",
        targetHanzi = "别",
        targetPinyin = "bié",
        correctAnswer = "bie",
        keyboardKeys = listOf("b", "i", "e", "a", "n", "z", "h", "u", "g", "c", "o", "f"),
        audioToSpeak = "别"
    ),

    Exercise(
        id = "u158_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "技术 人员 已经 为 会议室 安装 了 新 的 投影仪 。",
        targetPinyin = "Jìshù rényuán yǐjīng wèi huìyìshì ānzhuāng le xīn de tóuyǐngyí .",
        targetTranslation = "Tim teknis sudah memasang proyektor baru untuk ruang rapat.",
        correctAnswer = "Jìshù rényuán yǐjīng wèi huìyìshì ānzhuāng le xīn de tóuyǐngyí .\n技术 人员 已经 为 会议室 安装 了 新 的 投影仪 。",
        options = listOf(
            "Jìshù rényuán yǐjīng wèi huìyìshì ānzhuāng le xīn de tóuyǐngyí .\n技术 人员 已经 为 会议室 安装 了 新 的 投影仪 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "技术人员已经为会议室安装了新的投影仪。"
    ),

    Exercise(
        id = "u158_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "临 别 之 际 ， 大家 互 道 珍重 并 约定 再聚 。",
        targetPinyin = "Lín bié zhī jì , dàjiā hù dào zhēnzhòng bìng yuēdìng zàijù .",
        targetTranslation = "Menjelang saat berpisah, semua saling mendoakan kesehatan dan berjanji bertemu lagi.",
        correctAnswer = "Lín bié zhī jì , dàjiā hù dào zhēnzhòng bìng yuēdìng zàijù .\n临 别 之 际 ， 大家 互 道 珍重 并 约定 再聚 。",
        options = listOf(
            "Lín bié zhī jì , dàjiā hù dào zhēnzhòng bìng yuēdìng zàijù .\n临 别 之 际 ， 大家 互 道 珍重 并 约定 再聚 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "临别之际，大家互道珍重并约定再聚。"
    ),

    Exercise(
        id = "u158_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap instal pembaruan perangkat lunak terbaru sebelum rapat dimulai.",
        targetHanzi = "开会 前 请 先 安装 最新 软件 。",
        targetPinyin = "Kāihuì qián qǐng xiān ānzhuāng zuìxīn ruǎnjiàn .",
        wordChips = listOf("开会:Kāihuì", "前:qián", "请:qǐng", "先:xiān", "安装:ānzhuāng", "最新:zuìxīn", "软件:ruǎnjiàn", "。:."),
        correctAnswer = "开会,前,请,先,安装,最新,软件,。",
        illustrationRes = 0,
        audioToSpeak = "开会前请先安装最新软件。"
    ),

    Exercise(
        id = "u158_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknisi akan datang besok pagi untuk memasang pendingin ruangan baru.",
        targetHanzi = "师傅 明天 上午 来 安装 新 空调 。",
        targetPinyin = "Shīfu míngtiān shàngwǔ lái ānzhuāng xīn kōngtiáo .",
        wordChips = listOf("师傅:Shīfu", "明天:míngtiān", "上午:shàngwǔ", "来:lái", "安装:ānzhuāng", "新:xīn", "空调:kōngtiáo", "。:."),
        correctAnswer = "师傅,明天,上午,来,安装,新,空调,。",
        audioToSpeak = "师傅明天上午来安装新空调。"
    ),

    Exercise(
        id = "u158_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lima tahun berpisah, dua sahabat lama akhirnya bertemu kembali.",
        targetHanzi = "久 别 重逢 ， 两 位 老友 格外 激动 。",
        targetPinyin = "Jiǔ bié chóngféng , liǎng wèi lǎoyǒu géwài jīdòng .",
        wordChips = listOf("久:Jiǔ", "别:bié", "重逢:chóngféng", "，:,", "两:liǎng", "位:wèi", "老友:lǎoyǒu", "格外:géwài", "激动:jīdòng", "。:."),
        correctAnswer = "久,别,重逢,，,两,位,老友,格外,激动,。",
        audioToSpeak = "久别重逢，两位老友格外激动。"
    )
)

val bab158Stage1Part2Exercises = listOf(
    Exercise(
        id = "u158_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才",
        targetPinyin = "cái",
        targetTranslation = "bakat / talenta",
        correctAnswer = "bakat / talenta",
        audioToSpeak = "才",
        pictureOptions = listOf(
            PictureOption("u158_s1_p2_opt1_1", "bakat / talenta", "", R.drawable.art_eval_trophy, true),
            PictureOption("u158_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u158_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u158_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充分",
        targetPinyin = "chōngfèn",
        targetTranslation = "memadai / penuh",
        correctAnswer = "memadai / penuh",
        audioToSpeak = "充分",
        pictureOptions = listOf(
            PictureOption("u158_s1_p2_opt2_1", "memadai / penuh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u158_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u158_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u158_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s1_p2_m3_1", "才", "cái", "bakat / talenta"),
            MatchPairItem("u158_s1_p2_m3_2", "充分", "chōngfèn", "memadai / penuh"),
            MatchPairItem("u158_s1_p2_m3_3", "安装", "ānzhuāng", "memasang / instalasi"),
            MatchPairItem("u158_s1_p2_m3_4", "别", "bié", "berpisah")
        )
    ),

    Exercise(
        id = "u158_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakat / talenta",
        sentenceWithBlank = "才 (________)",
        targetHanzi = "才",
        targetPinyin = "cái",
        correctAnswer = "cai",
        keyboardKeys = listOf("c", "a", "i", "h", "o", "n", "g", "f", "e", "b", "u", "z"),
        audioToSpeak = "才"
    ),

    Exercise(
        id = "u158_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memadai / penuh",
        sentenceWithBlank = "充分 (________)",
        targetHanzi = "充分",
        targetPinyin = "chōngfèn",
        correctAnswer = "chongfen",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "f", "e", "a", "i", "b", "u", "z"),
        audioToSpeak = "充分"
    ),

    Exercise(
        id = "u158_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "企业 发展 最 关键 的 资源 是 优秀 的 人 才 。",
        targetPinyin = "Qǐyè fāzhǎn zuì guānjiàn de zīyuán shì yōuxiù de rén cái .",
        targetTranslation = "Sumber daya paling kunci bagi perkembangan perusahaan adalah talenta unggul.",
        correctAnswer = "Qǐyè fāzhǎn zuì guānjiàn de zīyuán shì yōuxiù de rén cái .\n企业 发展 最 关键 的 资源 是 优秀 的 人 才 。",
        options = listOf(
            "Qǐyè fāzhǎn zuì guānjiàn de zīyuán shì yōuxiù de rén cái .\n企业 发展 最 关键 的 资源 是 优秀 的 人 才 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "企业发展最关键的资源是优秀的人才。"
    ),

    Exercise(
        id = "u158_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 作出 决策 之前 ， 请 充分 听取 团队 意见 。",
        targetPinyin = "Zài zuòchū juécè zhīqián , qǐng chōngfèn tīngqǔ tuánduì yìjiàn .",
        targetTranslation = "Sebelum mengambil keputusan, harap dengarkan pendapat tim secara penuh.",
        correctAnswer = "Zài zuòchū juécè zhīqián , qǐng chōngfèn tīngqǔ tuánduì yìjiàn .\n在 作出 决策 之前 ， 请 充分 听取 团队 意见 。",
        options = listOf(
            "Zài zuòchū juécè zhīqián , qǐng chōngfèn tīngqǔ tuánduì yìjiàn .\n在 作出 决策 之前 ， 请 充分 听取 团队 意见 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在作出决策之前，请充分听取团队意见。"
    ),

    Exercise(
        id = "u158_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memanfaatkan secara penuh semua sumber daya yang tersedia.",
        targetHanzi = "我们 要 充分 利用 现有 的 各 项 资源 。",
        targetPinyin = "Wǒmen yào chōngfèn lìyòng xiànyǒu de gè xiàng zīyuán .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "充分:chōngfèn", "利用:lìyòng", "现有:xiànyǒu", "的:de", "各:gè", "项:xiàng", "资源:zīyuán", "。:."),
        correctAnswer = "我们,要,充分,利用,现有,的,各,项,资源,。",
        illustrationRes = 0,
        audioToSpeak = "我们要充分利用现有的各项资源。"
    ),

    Exercise(
        id = "u158_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah seorang pemimpin muda yang berbakat dan rendah hati.",
        targetHanzi = "他 是 一 位 极具 才 华 的 年轻 领导 。",
        targetPinyin = "Tā shì yí wèi jújù cái huá de niánqīng lǐngdǎo .",
        wordChips = listOf("他:Tā", "是:shì", "一:yí", "位:wèi", "极具:jújù", "才:cái", "华:huá", "的:de", "年轻:niánqīng", "领导:lǐngdǎo", "。:."),
        correctAnswer = "他,是,一,位,极具,才,华,的,年轻,领导,。",
        audioToSpeak = "他是一位极具才华的年轻领导。"
    ),

    Exercise(
        id = "u158_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persiapan yang memadai adalah jaminan utama keberhasilan presentasi ini.",
        targetHanzi = "充分 的 准备 是 演讲 成功 的 保障 。",
        targetPinyin = "Chōngfèn de zhǔnbèi shì yǎnjiǎng chénggōng de bǎozhàng .",
        wordChips = listOf("充分:Chōngfèn", "的:de", "准备:zhǔnbèi", "是:shì", "演讲:yǎnjiǎng", "成功:chénggōng", "的:de", "保障:bǎozhàng", "。:."),
        correctAnswer = "充分,的,准备,是,演讲,成功,的,保障,。",
        audioToSpeak = "充分的准备是演讲成功的保障。"
    )
)
