package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE 2
// =========================================================================

val bab75Stage2Part1Exercises = listOf(
    Exercise(
        id = "u75_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加入",
        targetPinyin = "jiārù",
        targetTranslation = "bergabung / menambahkan",
        correctAnswer = "bergabung / menambahkan",
        audioToSpeak = "加入",
        pictureOptions = listOf(
            PictureOption("u75_s2_p1_opt1_1", "bergabung / menambahkan", "", R.drawable.art_two_friends, true),
            PictureOption("u75_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u75_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u75_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u75_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak negara bergabung dalam proyek kerja sama ekonomi hijau.",
        targetHanzi = "越来越 多 国家 加入 了 绿色 经济 合作 项目",
        targetPinyin = "Yuèláiyuè duō guójiā jiārù le lǜsè jīngjì hézuò xiàngmù",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "国家:guójiā", "加入:jiārù", "了:le", "绿色:lǜsè", "经济:jīngjì", "合作:hézuò", "项目:xiàngmù"),
        correctAnswer = "越来越,多,国家,加入,了,绿色,经济,合作,项目",
        audioToSpeak = "越来越多国家加入了绿色经济合作项目。"
    ),

    Exercise(
        id = "u75_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p1_m3_1", "加入", "jiārù", "bergabung / menambahkan"),
            MatchPairItem("u75_s2_p1_m3_2", "减", "jiǎn", "mengurangi / kurang"),
            MatchPairItem("u75_s2_p1_m3_3", "绿色", "lǜsè", "hijau / ramah lingkungan"),
            MatchPairItem("u75_s2_p1_m3_4", "折扣", "zhékòu", "potongan harga")
        )
    ),

    Exercise(
        id = "u75_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergabung / menambahkan",
        sentenceWithBlank = "加入 (________)",
        targetHanzi = "加入",
        targetPinyin = "jiārù",
        correctAnswer = "jiaru",
        keyboardKeys = listOf("j", "i", "a", "r", "u", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "加入"
    ),

    Exercise(
        id = "u75_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Promo hari ini belanja dua ratus yuan langsung dikurangi tiga puluh.",
        targetHanzi = "今天 促销 消费 满 两百元 直接 减 三十元",
        targetPinyin = "Jīntiān cùxiāo xiāofèi mǎn liǎngbǎiyuán zhíjiē jiǎn sānshíyuán",
        wordChips = listOf("今天:Jīntiān", "促销:cùxiāo", "消费:xiāofèi", "满:mǎn", "两百元:liǎngbǎiyuán", "直接:zhíjiē", "减:jiǎn", "三十元:sānshíyuán"),
        correctAnswer = "今天,促销,消费,满,两百元,直接,减,三十元",
        illustrationRes = 0,
        audioToSpeak = "今天促销消费满两百元直接减三十元。"
    ),

    Exercise(
        id = "u75_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热烈 欢迎 您 加入 我们 的 创新 团队 ！",
        targetPinyin = "Rèliè huānyíng nín jiārù wǒmen de chuàngxīn tuánduì !",
        targetTranslation = "Selamat datang bergabung bersama tim inovasi perusahaan kami!",
        correctAnswer = "Rèliè huānyíng nín jiārù wǒmen de chuàngxīn tuánduì !\n热烈 欢迎 您 加入 我们 的 创新 团队 ！",
        options = listOf(
            "Rèliè huānyíng nín jiārù wǒmen de chuàngxīn tuánduì !\n热烈 欢迎 您 加入 我们 的 创新 团队 ！",
            "Zhōngxīn zhùyuàn nín lǚtú yúkuài yílù píng'ān shùnfēng !\n衷心 祝愿 您 旅途 愉快 一路 平安 顺风 ！",
            "Qǐng dàjiā zài túshūguǎn nèi bǎochí juéduì ānjìng !\n请 大家 在 图书馆 内 保持 绝对 安静 ！"
        ),
        audioToSpeak = "热烈欢迎您加入我们的创新团队！"
    ),

    Exercise(
        id = "u75_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减",
        targetPinyin = "jiǎn",
        targetTranslation = "mengurangi / kurang",
        correctAnswer = "mengurangi / kurang",
        audioToSpeak = "减",
        pictureOptions = listOf(
            PictureOption("u75_s2_p1_opt7_1", "mengurangi / kurang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u75_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u75_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u75_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u75_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurangi / kurang",
        sentenceWithBlank = "减 (________)",
        targetHanzi = "减",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "减"
    ),

    Exercise(
        id = "u75_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seratus dikurangi tiga puluh lima sama dengan enam puluh lima.",
        targetHanzi = "一百 减 三十五 等于 六十五",
        targetPinyin = "Yìbǎi jiǎn sānshíwǔ děngyú liùshíwǔ",
        wordChips = listOf("一百:Yìbǎi", "减:jiǎn", "三十五:sānshíwǔ", "等于:děngyú", "六十五:liùshíwǔ"),
        correctAnswer = "一百,减,三十五,等于,六十五",
        audioToSpeak = "一百减三十五等于六十五。"
    ),

    Exercise(
        id = "u75_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p1_m10_1", "加入", "jiārù", "bergabung"),
            MatchPairItem("u75_s2_p1_m10_2", "减", "jiǎn", "mengurangi / kurang"),
            MatchPairItem("u75_s2_p1_m10_3", "等于", "děngyú", "sama dengan"),
            MatchPairItem("u75_s2_p1_m10_4", "消费", "xiāofèi", "konsumsi / belanja")
        )
    )
)

val bab75Stage2Part2Exercises = listOf(
    Exercise(
        id = "u75_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减轻",
        targetPinyin = "jiǎnqīng",
        targetTranslation = "meringankan beban",
        correctAnswer = "meringankan beban",
        audioToSpeak = "减轻",
        pictureOptions = listOf(
            PictureOption("u75_s2_p2_opt1_1", "meringankan beban", "", R.drawable.art_med_healthy, true),
            PictureOption("u75_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u75_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u75_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebijakan pajak baru ini secara nyata meringankan beban usaha kecil.",
        targetHanzi = "这项 新 政策 有效 减轻 了 企业 的 负担",
        targetPinyin = "Zhèxiàng xīn zhèngcè yǒuxiào jiǎnqīng le qǐyè de fùdān",
        wordChips = listOf("这项:Zhèxiàng", "新:xīn", "政策:zhèngcè", "有效:yǒuxiào", "减轻:jiǎnqīng", "了:le", "企业:qǐyè", "的:de", "负担:fùdān"),
        correctAnswer = "这项,新,政策,有效,减轻,了,企业,的,负担",
        audioToSpeak = "这项新政策有效减轻了企业的负担。"
    ),

    Exercise(
        id = "u75_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p2_m3_1", "减轻", "jiǎnqīng", "meringankan beban"),
            MatchPairItem("u75_s2_p2_m3_2", "减少", "jiǎnshǎo", "mengurangi / berkurang"),
            MatchPairItem("u75_s2_p2_m3_3", "负担", "fùdān", "beban"),
            MatchPairItem("u75_s2_p2_m3_4", "浪费", "làngfèi", "pemborosan")
        )
    ),

    Exercise(
        id = "u75_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meringankan beban / tekanan",
        sentenceWithBlank = "减轻 (________)",
        targetHanzi = "减轻",
        targetPinyin = "jiǎnqīng",
        correctAnswer = "jianqing",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "减轻"
    ),

    Exercise(
        id = "u75_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Optimalisasi proses produksi membantu mengurangi pemborosan bahan baku.",
        targetHanzi = "优化 生产 流程 有助于 减少 材料 浪费",
        targetPinyin = "Yōuhuà shēngchǎn liúchéng yǒuzhùyú jiǎnshǎo cáiliào làngfèi",
        wordChips = listOf("优化:Yōuhuà", "生产:shēngchǎn", "流程:liúchéng", "有助于:yǒuzhùyú", "减少:jiǎnshǎo", "材料:cáiliào", "浪费:làngfèi"),
        correctAnswer = "优化,生产,流程,有助于,减少,材料,浪费",
        illustrationRes = 0,
        audioToSpeak = "优化生产流程有助于减少材料浪费。"
    ),

    Exercise(
        id = "u75_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 乘 公共 交通 能 有效 减少 空气 污染 。",
        targetPinyin = "Duō chéng gōnggòng jiāotōng néng yǒuxiào jiǎnshǎo kōngqì wūrǎn .",
        targetTranslation = "Penggunaan transportasi umum membantu mengurangi polusi udara kota.",
        correctAnswer = "Duō chéng gōnggòng jiāotōng néng yǒuxiào jiǎnshǎo kōngqì wūrǎn .\n多 乘 公共 交通 能 有效 减少 空气 污染 。",
        options = listOf(
            "Duō chéng gōnggòng jiāotōng néng yǒuxiào jiǎnshǎo kōngqì wūrǎn .\n多 乘 公共 交通 能 有效 减少 空气 污染 。",
            "Měitiān zǎoqǐ pǎobù duànliàn néng zhúbù tígāo shēntǐ sùzhì .\n每天 早起 跑步 锻炼 能 逐步 提高 身体 素质 。",
            "Rènzhēn zuòhǎo kètáng bǐjì néng bāngzhù gǒnggù zhòngdiǎn zhīshi .\n认真 做好 课堂 笔记 能 帮助 巩固 重点 知识 。"
        ),
        audioToSpeak = "多乘公共交通能有效减少空气污染。"
    ),

    Exercise(
        id = "u75_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        targetTranslation = "mengurangi / berkurang",
        correctAnswer = "mengurangi / berkurang",
        audioToSpeak = "减少",
        pictureOptions = listOf(
            PictureOption("u75_s2_p2_opt7_1", "mengurangi / berkurang", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u75_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u75_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurangi / berkurang",
        sentenceWithBlank = "减少 (________)",
        targetHanzi = "减少",
        targetPinyin = "jiǎnshǎo",
        correctAnswer = "jianshao",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "o", "e", "u", "b", "d", "g"),
        audioToSpeak = "减少"
    ),

    Exercise(
        id = "u75_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbagi tugas tim dengan adil dapat meringankan tekanan kerja.",
        targetHanzi = "合理 分工 可以 减轻 每位 成员 的 工作 压力",
        targetPinyin = "Hélǐ fēngōng kěyǐ jiǎnqīng měiwèi chéngyuán de gōngzuò yālì",
        wordChips = listOf("合理:Hélǐ", "分工:fēngōng", "可以:kěyǐ", "减轻:jiǎnqīng", "每位:měiwèi", "成员:chéngyuán", "的:de", "工作:gōngzuò", "压力:yālì"),
        correctAnswer = "合理,分工,可以,减轻,每位,成员,的,工作,压力",
        audioToSpeak = "合理分工可以减轻每位成员的工作压力。"
    ),

    Exercise(
        id = "u75_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p2_m10_1", "加入", "jiārù", "bergabung"),
            MatchPairItem("u75_s2_p2_m10_2", "减", "jiǎn", "mengurangi"),
            MatchPairItem("u75_s2_p2_m10_3", "减轻", "jiǎnqīng", "meringankan"),
            MatchPairItem("u75_s2_p2_m10_4", "减少", "jiǎnshǎo", "berkurang")
        )
    )
)
