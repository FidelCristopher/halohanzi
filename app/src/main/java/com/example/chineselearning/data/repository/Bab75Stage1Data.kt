package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE 1
// =========================================================================

val bab75Stage1Part1Exercises = listOf(
    Exercise(
        id = "u75_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掉",
        targetPinyin = "diào",
        targetTranslation = "jatuh / turun",
        correctAnswer = "jatuh / turun",
        audioToSpeak = "掉",
        pictureOptions = listOf(
            PictureOption("u75_s1_p1_opt1_1", "jatuh / turun", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u75_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u75_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u75_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koin yang jatuh ke lantai segera dipungut kembali oleh adik.",
        targetHanzi = "掉 在 地上 的 硬币 被 弟弟 捡 起来 了",
        targetPinyin = "Diào zài dìshang de yìngbì bèi dìdi jiǎn qǐlái le",
        wordChips = listOf("掉:Diào", "在:zài", "地上:dìshang", "的:de", "硬币:yìngbì", "被:bèi", "弟弟:dìdi", "捡:jiǎn", "起来:qǐlái", "了:le"),
        correctAnswer = "掉,在,地上,的,硬币,被,弟弟,捡,起来,了",
        audioToSpeak = "掉在地上的硬币被弟弟捡起来了。"
    ),

    Exercise(
        id = "u75_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p1_m3_1", "掉", "diào", "jatuh / turun"),
            MatchPairItem("u75_s1_p1_m3_2", "丰富", "fēngfù", "kaya / berlimpah"),
            MatchPairItem("u75_s1_p1_m3_3", "资源", "zīyuán", "sumber daya"),
            MatchPairItem("u75_s1_p1_m3_4", "硬币", "yìngbì", "koin / uang logam")
        )
    ),

    Exercise(
        id = "u75_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh / turun",
        sentenceWithBlank = "掉 (________)",
        targetHanzi = "掉",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "掉"
    ),

    Exercise(
        id = "u75_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kawasan ini memiliki sumber daya alam yang sangat kaya dan melimpah.",
        targetHanzi = "这个 地区 拥有 非常 丰富 的 自然 资源",
        targetPinyin = "Zhège dìqū yōngyǒu fēicháng fēngfù de zìrán zīyuán",
        wordChips = listOf("这个:Zhège", "地区:dìqū", "拥有:yōngyǒu", "非常:fēicháng", "丰富:fēngfù", "的:de", "自然:zìrán", "资源:zīyuán"),
        correctAnswer = "这个,地区,拥有,非常,丰富,的,自然,资源",
        illustrationRes = 0,
        audioToSpeak = "这个地区拥有非常丰富的自然资源。"
    ),

    Exercise(
        id = "u75_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 丰富 的 投资 经验 帮 团队 避开 了 风险 。",
        targetPinyin = "Tā fēngfù de tóuzī jīngyàn bāng tuánduì bìkāi le fēngxiǎn .",
        targetTranslation = "Pengalaman investasinya yang kaya membantu tim menghindari banyak risiko.",
        correctAnswer = "Tā fēngfù de tóuzī jīngyàn bāng tuánduì bìkāi le fēngxiǎn .\n他 丰富 的 投资 经验 帮 团队 避开 了 风险 。",
        options = listOf(
            "Tā fēngfù de tóuzī jīngyàn bāng tuánduì bìkāi le fēngxiǎn .\n他 丰富 的 投资 经验 帮 团队 避开 了 风险 。",
            "Tā piàoliang de hóngsè liányīqún chuān qǐlái fēicháng héshì .\n她 漂亮 的 红色 连衣裙 穿 起来 非常 合适 。",
            "Zhèliàng lánsè de diàndòng qìchē kāi qǐlái fēicháng ānjìng .\n这辆 蓝色 的 电动 汽车 开 起来 非常 安静 。"
        ),
        audioToSpeak = "他丰富的投资经验帮团队避开了风险。"
    ),

    Exercise(
        id = "u75_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富",
        targetPinyin = "fēngfù",
        targetTranslation = "kaya / berlimpah",
        correctAnswer = "kaya / berlimpah",
        audioToSpeak = "丰富",
        pictureOptions = listOf(
            PictureOption("u75_s1_p1_opt7_1", "kaya / berlimpah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u75_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u75_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u75_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaya / berlimpah",
        sentenceWithBlank = "丰富 (________)",
        targetHanzi = "丰富",
        targetPinyin = "fēngfù",
        correctAnswer = "fengfu",
        keyboardKeys = listOf("f", "e", "n", "g", "u", "a", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "丰富"
    ),

    Exercise(
        id = "u75_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati jangan sampai kartu bank jatuh dari saku jaketmu.",
        targetHanzi = "请 收好 银行卡 别 从 口袋 里 掉 出来",
        targetPinyin = "Qǐng shōuhǎo yínhángkǎ bié cóng kǒudài li diào chūlái",
        wordChips = listOf("请:Qǐng", "收好:shōuhǎo", "银行卡:yínhángkǎ", "别:bié", "从:cóng", "口袋:kǒudài", "里:li", "掉:diào", "出来:chūlái"),
        correctAnswer = "请,收好,银行卡,别,从,口袋,里,掉,出来",
        audioToSpeak = "请收好银行卡，别从口袋里掉出来。"
    ),

    Exercise(
        id = "u75_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p1_m10_1", "掉", "diào", "jatuh / turun"),
            MatchPairItem("u75_s1_p1_m10_2", "丰富", "fēngfù", "kaya / berlimpah"),
            MatchPairItem("u75_s1_p1_m10_3", "投资", "tóuzī", "investasi"),
            MatchPairItem("u75_s1_p1_m10_4", "风险", "fēngxiǎn", "risiko")
        )
    )
)

val bab75Stage1Part2Exercises = listOf(
    Exercise(
        id = "u75_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶上",
        targetPinyin = "gǎnshàng",
        targetTranslation = "mengejar / bertepatan",
        correctAnswer = "mengejar / bertepatan",
        audioToSpeak = "赶上",
        pictureOptions = listOf(
            PictureOption("u75_s1_p2_opt1_1", "mengejar / bertepatan", "", R.drawable.art_sport_running, true),
            PictureOption("u75_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u75_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u75_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u75_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus terus belajar agar mampu mengikuti perkembangan era modern.",
        targetHanzi = "我们 要 不断 学习 才能 赶上 时代 发展",
        targetPinyin = "Wǒmen yào búduàn xuéxí cáinéng gǎnshàng shídài fāzhǎn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "不断:búduàn", "学习:xuéxí", "才能:cáinéng", "赶上:gǎnshàng", "时代:shídài", "发展:fāzhǎn"),
        correctAnswer = "我们,要,不断,学习,才能,赶上,时代,发展",
        audioToSpeak = "我们要不断学习，才能赶上时代发展。"
    ),

    Exercise(
        id = "u75_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p2_m3_1", "赶上", "gǎnshàng", "mengejar / bertepatan"),
            MatchPairItem("u75_s1_p2_m3_2", "国际", "guójì", "internasional"),
            MatchPairItem("u75_s1_p2_m3_3", "时代", "shídài", "zaman / era"),
            MatchPairItem("u75_s1_p2_m3_4", "贸易", "màoyì", "perdagangan")
        )
    ),

    Exercise(
        id = "u75_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengejar / bertepatan",
        sentenceWithBlank = "赶上 (________)",
        targetHanzi = "赶上",
        targetPinyin = "gǎnshàng",
        correctAnswer = "ganshang",
        keyboardKeys = listOf("g", "a", "n", "s", "h", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "赶上"
    ),

    Exercise(
        id = "u75_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan kami aktif memperluas kerja sama perdagangan ekonomi internasional.",
        targetHanzi = "我们 公司 积极 拓展 国际 经济 贸易 合作",
        targetPinyin = "Wǒmen gōngsī jījí tuòzhǎn guójì jīngjì màoyì hézuò",
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "积极:jījí", "拓展:tuòzhǎn", "国际:guójì", "经济:jīngjì", "贸易:màoyì", "合作:hézuò"),
        correctAnswer = "我们,公司,积极,拓展,国际,经济,贸易,合作",
        illustrationRes = 0,
        audioToSpeak = "我们公司积极拓展国际经济贸易合作。"
    ),

    Exercise(
        id = "u75_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞往 上海 的 国际 航班 将 准时 起飞 。",
        targetPinyin = "Fēiwǎng Shànghǎi de guójì hángbān jiāng zhǔnshí qǐfēi .",
        targetTranslation = "Penerbangan internasional menuju Shanghai akan lepas landas tepat waktu.",
        correctAnswer = "Fēiwǎng Shànghǎi de guójì hángbān jiāng zhǔnshí qǐfēi .\n飞往 上海 的 国际 航班 将 准时 起飞 。",
        options = listOf(
            "Fēiwǎng Shànghǎi de guójì hángbān jiāng zhǔnshí qǐfēi .\n飞往 上海 的 国际 航班 将 准时 起飞 。",
            "Fùjìn gōngyuán de yīnghuā shùlín yǐjīng quánbù shèngkāi .\n附近 公园 的 樱花 树林 已经 全部 盛开 。",
            "Jīntiān shítáng de tèsè tāngmiàn wèidào shífēn xiānměi .\n今天 食堂 的 特色 汤面 味道 十分 鲜美 。"
        ),
        audioToSpeak = "飞往上海的国际航班将准时起飞。"
    ),

    Exercise(
        id = "u75_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        targetTranslation = "internasional",
        correctAnswer = "internasional",
        audioToSpeak = "国际",
        pictureOptions = listOf(
            PictureOption("u75_s1_p2_opt7_1", "internasional", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u75_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u75_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u75_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "internasional",
        sentenceWithBlank = "国际 (________)",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "b", "d", "h", "l", "m"),
        audioToSpeak = "国际"
    ),

    Exercise(
        id = "u75_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untung kita berangkat lebih awal sehingga sempat mengejar kereta terakhir.",
        targetHanzi = "幸好 出发 早 我们 顺利 赶上 了 末班车",
        targetPinyin = "Xìnghǎo chūfā zǎo wǒmen shùnlì gǎnshàng le mòbānchē",
        wordChips = listOf("幸好:Xìnghǎo", "出发:chūfā", "早:zǎo", "我们:wǒmen", "顺利:shùnlì", "赶上:gǎnshàng", "了:le", "末班车:mòbānchē"),
        correctAnswer = "幸好,出发,早,我们,顺利,赶上,了,末班车",
        audioToSpeak = "幸好出发早，我们顺利赶上了末班车。"
    ),

    Exercise(
        id = "u75_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s1_p2_m10_1", "掉", "diào", "jatuh / turun"),
            MatchPairItem("u75_s1_p2_m10_2", "丰富", "fēngfù", "kaya / berlimpah"),
            MatchPairItem("u75_s1_p2_m10_3", "赶上", "gǎnshàng", "mengejar"),
            MatchPairItem("u75_s1_p2_m10_4", "国际", "guójì", "internasional")
        )
    )
)
