package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage5Part1Exercises = listOf(
    Exercise(
        id = "u153_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统计",
        targetPinyin = "tǒngjì",
        targetTranslation = "statistik / menghitung total",
        correctAnswer = "statistik / menghitung total",
        audioToSpeak = "统计",
        pictureOptions = listOf(
            PictureOption("u153_s5_p1_opt1_1", "statistik / menghitung total", "", R.drawable.art_work_clipboard, true),
            PictureOption("u153_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hitung total jumlah peserta yang mendaftar lomba matematika pekan ini.",
        targetHanzi = "请 统计 一下 本周 报名 参赛 的 人数 。",
        targetPinyin = "Qǐng tǒngjì yíxià běnzhōu bàomíng cānsài de rénshù .",
        wordChips = listOf("请:Qǐng", "统计:tǒngjì", "一下:yíxià", "本周:běnzhōu", "报名:bàomíng", "参赛:cānsài", "的:de", "人数:rénshù", "。:."),
        correctAnswer = "请,统计,一下,本周,报名,参赛,的,人数,。",
        audioToSpeak = "请统计一下本周报名参赛的人数。"
    ),

    Exercise(
        id = "u153_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s5_p1_m3_1", "统计", "tǒngjì", "statistik / menghitung total"),
            MatchPairItem("u153_s5_p1_m3_2", "无数", "wúshù", "tak terhitung"),
            MatchPairItem("u153_s5_p1_m3_3", "系统", "xìtǒng", "sistem / sistematis"),
            MatchPairItem("u153_s5_p1_m3_4", "亿", "yì", "ratus juta")
        )
    ),

    Exercise(
        id = "u153_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "statistik / menghitung total",
        sentenceWithBlank = "统计 (________)",
        targetHanzi = "统计",
        targetPinyin = "tǒngjì",
        correctAnswer = "tongji",
        keyboardKeys = listOf("t", "o", "n", "g", "j", "i", "w", "u", "s", "h", "x", "y"),
        audioToSpeak = "统计"
    ),

    Exercise(
        id = "u153_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah melewati tak terhitung percobaan, para ilmuwan akhirnya mencapai keberhasilan.",
        targetHanzi = "经过 无数 次 试验 ， 科学家 终于 成功 了 。",
        targetPinyin = "Jīngguò wúshù cì shìyàn , kēxuéjiā zhōngyú chénggōng le .",
        wordChips = listOf("经过:Jīngguò", "无数:wúshù", "次:cì", "试验:shìyàn", "，:,", "科学家:kēxuéjiā", "终于:zhōngyú", "成功:chénggōng", "了:le", "。:."),
        correctAnswer = "经过,无数,次,试验,，,科学家,终于,成功,了,。",
        illustrationRes = 0,
        audioToSpeak = "经过无数次试验，科学家终于成功了。"
    ),

    Exercise(
        id = "u153_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "据 最新 统计 数据 ， 线上 学习 者 数量 持续 增长 。",
        targetPinyin = "Jù zuìxīn tǒngjì shùjù , xiànshàng xuéxí zhě shùliàng chíxù zēngzhǎng .",
        targetTranslation = "Menurut data statistik terbaru, jumlah pembelajar daring terus meningkat.",
        correctAnswer = "Jù zuìxīn tǒngjì shùjù , xiànshàng xuéxí zhě shùliàng chíxù zēngzhǎng .\n据 最新 统计 数据 ， 线上 学习 者 数量 持续 增长 。",
        options = listOf(
            "Jù zuìxīn tǒngjì shùjù , xiànshàng xuéxí zhě shùliàng chíxù zēngzhǎng .\n据 最新 统计 数据 ， 线上 学习 者 数量 持续 增长 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "据最新统计数据，线上学习者数量持续增长。"
    ),

    Exercise(
        id = "u153_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        targetTranslation = "tak terhitung",
        correctAnswer = "tak terhitung",
        audioToSpeak = "无数",
        pictureOptions = listOf(
            PictureOption("u153_s5_p1_opt7_1", "tak terhitung", "", R.drawable.art_nature_flower, true),
            PictureOption("u153_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u153_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s5_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terhitung",
        sentenceWithBlank = "无数 (________)",
        targetHanzi = "无数",
        targetPinyin = "wúshù",
        correctAnswer = "wushu",
        keyboardKeys = listOf("w", "u", "s", "h", "t", "o", "n", "g", "j", "i", "x", "y"),
        audioToSpeak = "无数"
    ),

    Exercise(
        id = "u153_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman raya ini dipenuhi tak terhitung bunga warna-warni saat musim semi tiba.",
        targetHanzi = "春天 公园 里 开 满 了 无数 鲜花 。",
        targetPinyin = "Chūntiān gōngyuán lǐ kāi mǎn le wúshù xiānhuā .",
        wordChips = listOf("春天:Chūntiān", "公园:gōngyuán", "里:lǐ", "开:kāi", "满:mǎn", "了:le", "无数:wúshù", "鲜花:xiānhuā", "。:."),
        correctAnswer = "春天,公园,里,开,满,了,无数,鲜花,。",
        audioToSpeak = "春天公园里开满了无数鲜花。"
    ),

    Exercise(
        id = "u153_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 经典 科普 书 启发 了 无数 热爱 科学 的 少年 。",
        targetPinyin = "Zhè běn jīngdiǎn kēpǔ shū qǐfā le wúshù rè'ài kēxué de shàonián .",
        targetTranslation = "Buku sains populer klasik ini menginspirasi tak terhitung remaja pencinta sains.",
        correctAnswer = "Zhè běn jīngdiǎn kēpǔ shū qǐfā le wúshù rè'ài kēxué de shàonián .\n这 本 经典 科普 书 启发 了 无数 热爱 科学 的 少年 。",
        options = listOf(
            "Zhè běn jīngdiǎn kēpǔ shū qǐfā le wúshù rè'ài kēxué de shàonián .\n这 本 经典 科普 书 启发 了 无数 热爱 科学 的 少年 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这本经典科普书启发了无数热爱科学的少年。"
    )
)

val bab153Stage5Part2Exercises = listOf(
    Exercise(
        id = "u153_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系统",
        targetPinyin = "xìtǒng",
        targetTranslation = "sistem / sistematis",
        correctAnswer = "sistem / sistematis",
        audioToSpeak = "系统",
        pictureOptions = listOf(
            PictureOption("u153_s5_p2_opt1_1", "sistem / sistematis", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u153_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu mempelajari tata bahasa Mandarin secara sistematis agar fondasi semakin kokoh.",
        targetHanzi = "我们 要 系统 地 学习 汉语 语法 知识 。",
        targetPinyin = "Wǒmen yào xìtǒng de xuéxí Hànyǔ yǔfǎ zhīshi .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "系统:xìtǒng", "地:de", "学习:xuéxí", "汉语:Hànyǔ", "语法:yǔfǎ", "知识:zhīshi", "。:."),
        correctAnswer = "我们,要,系统,地,学习,汉语,语法,知识,。",
        audioToSpeak = "我们要系统地学习汉语语法知识。"
    ),

    Exercise(
        id = "u153_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s5_p2_m3_1", "系统", "xìtǒng", "sistem / sistematis"),
            MatchPairItem("u153_s5_p2_m3_2", "亿", "yì", "ratus juta"),
            MatchPairItem("u153_s5_p2_m3_3", "统计", "tǒngjì", "statistik"),
            MatchPairItem("u153_s5_p2_m3_4", "无数", "wúshù", "tak terhitung")
        )
    ),

    Exercise(
        id = "u153_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sistem / sistematis",
        sentenceWithBlank = "系统 (________)",
        targetHanzi = "系统",
        targetPinyin = "xìtǒng",
        correctAnswer = "xitong",
        keyboardKeys = listOf("x", "i", "t", "o", "n", "g", "y", "w", "u", "s", "h", "j"),
        audioToSpeak = "系统"
    ),

    Exercise(
        id = "u153_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah penduduk Tiongkok saat ini lebih dari empat belas ratus juta (1,4 miliar) jiwa.",
        targetHanzi = "中国 目前 人口 超过 十四 亿 。",
        targetPinyin = "Zhōngguó mùqián rénkǒu chāoguò shísì yì .",
        wordChips = listOf("中国:Zhōngguó", "目前:mùqián", "人口:rénkǒu", "超过:chāoguò", "十四:shísì", "亿:yì", "。:."),
        correctAnswer = "中国,目前,人口,超过,十四,亿,。",
        illustrationRes = 0,
        audioToSpeak = "中国目前人口超过十四亿。"
    ),

    Exercise(
        id = "u153_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 升级 的 智能 导航 系统 响应 速度 非常 快 。",
        targetPinyin = "Xīn shēngjí de zhìnéng dǎoháng xìtǒng xiǎngyìng sùdù fēicháng kuài .",
        targetTranslation = "Sistem navigasi pintar yang baru diperbarui memiliki kecepatan respons sangat tinggi.",
        correctAnswer = "Xīn shēngjí de zhìnéng dǎoháng xìtǒng xiǎngyìng sùdù fēicháng kuài .\n新 升级 的 智能 导航 系统 响应 速度 非常 快 。",
        options = listOf(
            "Xīn shēngjí de zhìnéng dǎoháng xìtǒng xiǎngyìng sùdù fēicháng kuài .\n新 升级 的 智能 导航 系统 响应 速度 非常 快 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "新升级的智能导航系统响应速度非常快。"
    ),

    Exercise(
        id = "u153_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亿",
        targetPinyin = "yì",
        targetTranslation = "ratus juta",
        correctAnswer = "ratus juta",
        audioToSpeak = "亿",
        pictureOptions = listOf(
            PictureOption("u153_s5_p2_opt7_1", "ratus juta", "", R.drawable.art_yuan_currency, true),
            PictureOption("u153_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u153_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ratus juta",
        sentenceWithBlank = "亿 (________)",
        targetHanzi = "亿",
        targetPinyin = "yì",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "x", "t", "o", "n", "g", "w", "u", "s", "h", "j"),
        audioToSpeak = "亿"
    ),

    Exercise(
        id = "u153_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam sistem bilangan Mandarin, satu 'yì' sama dengan seratus juta.",
        targetHanzi = "一 亿 等于 一百 个 一百万 。",
        targetPinyin = "Yí yì děngyú yìbǎi ge yìbǎiwàn .",
        wordChips = listOf("一:Yí", "亿:yì", "等于:děngyú", "一百:yìbǎi", "个:ge", "一百万:yìbǎiwàn", "。:."),
        correctAnswer = "一,亿,等于,一百,个,一百万,。",
        audioToSpeak = "一亿等于一百个一百万。"
    ),

    Exercise(
        id = "u153_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "借助 统计 系统 ， 这 台 计算机 每 秒 可 处理 一 亿 条 记录 。",
        targetPinyin = "Jièzhù tǒngjì xìtǒng , zhè tái jìsuànjī měi miǎo kě chǔlǐ yí yì tiáo jìlù .",
        targetTranslation = "Dengan bantuan sistem statistik, komputer ini dapat memproses seratus juta catatan per detik.",
        correctAnswer = "Jièzhù tǒngjì xìtǒng , zhè tái jìsuànjī měi miǎo kě chǔlǐ yí yì tiáo jìlù .\n借助 统计 系统 ， 这 台 计算机 每 秒 可 处理 一 亿 条 记录 。",
        options = listOf(
            "Jièzhù tǒngjì xìtǒng , zhè tái jìsuànjī měi miǎo kě chǔlǐ yí yì tiáo jìlù .\n借助 统计 系统 ， 这 台 计算机 每 秒 可 处理 一 亿 条 记录 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "借助统计系统，这台计算机每秒可处理一亿条记录。"
    )
)
