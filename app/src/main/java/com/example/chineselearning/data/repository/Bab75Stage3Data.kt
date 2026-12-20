package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE 3
// =========================================================================

val bab75Stage3Part1Exercises = listOf(
    Exercise(
        id = "u75_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降",
        targetPinyin = "jiàng",
        targetTranslation = "turun / menurunkan",
        correctAnswer = "turun / menurunkan",
        audioToSpeak = "降",
        pictureOptions = listOf(
            PictureOption("u75_s3_p1_opt1_1", "turun / menurunkan", "", R.drawable.art_weather_cold, true),
            PictureOption("u75_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u75_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u75_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u75_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak teknologi matang, harga ponsel pintar turun cukup signifikan.",
        targetHanzi = "随着 技术 成熟 手机 价格 降 了 不少",
        targetPinyin = "Suízhe jìshù chéngshú shǒujī jiàgé jiàng le bùshǎo",
        wordChips = listOf("随着:Suízhe", "技术:jìshù", "成熟:chéngshú", "手机:shǒujī", "价格:jiàgé", "降:jiàng", "了:le", "不少:bùshǎo"),
        correctAnswer = "随着,技术,成熟,手机,价格,降,了,不少",
        audioToSpeak = "随着技术成熟，手机价格降了不少。"
    ),

    Exercise(
        id = "u75_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p1_m3_1", "降", "jiàng", "turun / menurunkan"),
            MatchPairItem("u75_s3_p1_m3_2", "降低", "jiàngdī", "menurunkan biaya / tingkat"),
            MatchPairItem("u75_s3_p1_m3_3", "成本", "chéngběn", "biaya produksi"),
            MatchPairItem("u75_s3_p1_m3_4", "技术", "jìshù", "teknologi")
        )
    ),

    Exercise(
        id = "u75_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun / menurunkan",
        sentenceWithBlank = "降 (________)",
        targetHanzi = "降",
        targetPinyin = "jiàng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "降"
    ),

    Exercise(
        id = "u75_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penerapan peralatan pintar berhasil menurunkan biaya produksi pabrik.",
        targetHanzi = "采用 智能 设备 成功 降低 了 工厂 生产 成本",
        targetPinyin = "Cǎiyòng zhìnéng shèbèi chénggōng jiàngdī le gōngchǎng shēngchǎn chéngběn",
        wordChips = listOf("采用:Cǎiyòng", "智能:zhìnéng", "设备:shèbèi", "成功:chénggōng", "降低:jiàngdī", "了:le", "工厂:gōngchǎng", "生产:shēngchǎn", "成本:chéngběn"),
        correctAnswer = "采用,智能,设备,成功,降低,了,工厂,生产,成本",
        illustrationRes = 0,
        audioToSpeak = "采用智能设备成功降低了工厂生产成本。"
    ),

    Exercise(
        id = "u75_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 物流 大大 降低 了 跨区域 运输 成本 。",
        targetPinyin = "Xiàndài wùliú dàdà jiàngdī le kuàqūyù yùnshū chéngběn .",
        targetTranslation = "Inovasi logistik membantu menurunkan biaya pengiriman lintas wilayah.",
        correctAnswer = "Xiàndài wùliú dàdà jiàngdī le kuàqūyù yùnshū chéngběn .\n现代 物流 大大 降低 了 跨区域 运输 成本 。",
        options = listOf(
            "Xiàndài wùliú dàdà jiàngdī le kuàqūyù yùnshū chéngběn .\n现代 物流 大大 降低 了 跨区域 运输 成本 。",
            "Shèqū guǎngchǎng měitiān dōuyǒu xǔduō jūmín duànliàn shēntǐ .\n社区 广场 每天 都有 许多 居民 锻炼 身体 。",
            "Xuéxiào shūdiàn ménkǒu tiēzhe zuìxīn túshū tuījiàn hǎibào .\n学校 书店 门口 贴着 最新 图书 推荐 海报 。"
        ),
        audioToSpeak = "现代物流大大降低了跨区域运输成本。"
    ),

    Exercise(
        id = "u75_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        targetTranslation = "menurunkan biaya",
        correctAnswer = "menurunkan biaya",
        audioToSpeak = "降低",
        pictureOptions = listOf(
            PictureOption("u75_s3_p1_opt7_1", "menurunkan biaya", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u75_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u75_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurunkan biaya / tingkat",
        sentenceWithBlank = "降低 (________)",
        targetHanzi = "降低",
        targetPinyin = "jiàngdī",
        correctAnswer = "jiangdi",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "d", "e", "o", "u", "b", "h", "l"),
        audioToSpeak = "降低"
    ),

    Exercise(
        id = "u75_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini suhu turun drastis, ingat memakai jaket hangat.",
        targetHanzi = "今晚 气温 降 得 很快 出门 记得 多 穿 衣服",
        targetPinyin = "Jīnwǎn qìwēn jiàng de hěnkuài chūmén jìde duō chuān yīfu",
        wordChips = listOf("今晚:Jīnwǎn", "气温:qìwēn", "降:jiàng", "得:de", "很快:hěnkuài", "出门:chūmén", "记得:jìde", "多:duō", "穿:chuān", "衣服:yīfu"),
        correctAnswer = "今晚,气温,降,得,很快,出门,记得,多,穿,衣服",
        audioToSpeak = "今晚气温降得很快，出门记得多穿衣服。"
    ),

    Exercise(
        id = "u75_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p1_m10_1", "降", "jiàng", "turun"),
            MatchPairItem("u75_s3_p1_m10_2", "降低", "jiàngdī", "menurunkan"),
            MatchPairItem("u75_s3_p1_m10_3", "物流", "wùliú", "logistik"),
            MatchPairItem("u75_s3_p1_m10_4", "设备", "shèbèi", "peralatan")
        )
    )
)

val bab75Stage3Part2Exercises = listOf(
    Exercise(
        id = "u75_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经济",
        targetPinyin = "jīngjì",
        targetTranslation = "ekonomi",
        correctAnswer = "ekonomi",
        audioToSpeak = "经济",
        pictureOptions = listOf(
            PictureOption("u75_s3_p2_opt1_1", "ekonomi", "", R.drawable.art_work_office, true),
            PictureOption("u75_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u75_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u75_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekonomi digital mendorong pertumbuhan pesat berbagai sektor industri baru.",
        targetHanzi = "数字 经济 推动 了 许多 新兴 产业 快速 发展",
        targetPinyin = "Shùzì jīngjì tuīdòng le xǔduō xīnxīng chǎnyè kuàisù fāzhǎn",
        wordChips = listOf("数字:Shùzì", "经济:jīngjì", "推动:tuīdòng", "了:le", "许多:xǔduō", "新兴:xīnxīng", "产业:chǎnyè", "快速:kuàisù", "发展:fāzhǎn"),
        correctAnswer = "数字,经济,推动,了,许多,新兴,产业,快速,发展",
        audioToSpeak = "数字经济推动了许多新兴产业快速发展。"
    ),

    Exercise(
        id = "u75_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p2_m3_1", "经济", "jīngjì", "ekonomi / ekonomis"),
            MatchPairItem("u75_s3_p2_m3_2", "零下", "língxià", "di bawah nol"),
            MatchPairItem("u75_s3_p2_m3_3", "产业", "chǎnyè", "industri"),
            MatchPairItem("u75_s3_p2_m3_4", "实惠", "shíhuì", "ekonomis / terjangkau")
        )
    ),

    Exercise(
        id = "u75_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekonomi / ekonomis",
        sentenceWithBlank = "经济 (________)",
        targetHanzi = "经济",
        targetPinyin = "jīngjì",
        correctAnswer = "jingji",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "经济"
    ),

    Exercise(
        id = "u75_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin di wilayah utara suhu sering turun hingga minus sepuluh.",
        targetHanzi = "北方 冬天 气温 常常 低 到 零下 十度",
        targetPinyin = "Běifāng dōngtiān qìwēn chángcháng dī dào língxià shídù",
        wordChips = listOf("北方:Běifāng", "冬天:dōngtiān", "气温:qìwēn", "常常:chángcháng", "低:dī", "到:dào", "零下:língxià", "十度:shídù"),
        correctAnswer = "北方,冬天,气温,常常,低,到,零下,十度",
        illustrationRes = 0,
        audioToSpeak = "北方冬天气温常常低到零下十度。"
    ),

    Exercise(
        id = "u75_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 火车 去 邻市 既 经济 又 舒适 方便 。",
        targetPinyin = "Zuò huǒchē qù línshì jì jīngjì yòu shūshì fāngbiàn .",
        targetTranslation = "Naik kereta api menuju kota tetangga sangat ekonomis dan nyaman.",
        correctAnswer = "Zuò huǒchē qù línshì jì jīngjì yòu shūshì fāngbiàn .\n坐 火车 去 邻市 既 经济 又 舒适 方便 。",
        options = listOf(
            "Zuò huǒchē qù línshì jì jīngjì yòu shūshì fāngbiàn .\n坐 火车 去 邻市 既 经济 又 舒适 方便 。",
            "Qù hǎibiān shài tàiyáng jì fàngsōng yòu wēnnuǎn qièyì .\n去 海边 晒 太阳 既 放松 又 温暖 惬意 。",
            "Zài shūfáng xiě shūfǎ jì ānjìng yòu duànliàn nàixīn .\n在 书房 写 书法 既 安静 又 锻炼 耐心 。"
        ),
        audioToSpeak = "坐火车去邻市既经济又舒适方便。"
    ),

    Exercise(
        id = "u75_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零下",
        targetPinyin = "língxià",
        targetTranslation = "di bawah nol",
        correctAnswer = "di bawah nol",
        audioToSpeak = "零下",
        pictureOptions = listOf(
            PictureOption("u75_s3_p2_opt7_1", "di bawah nol", "", R.drawable.art_weather_snow, true),
            PictureOption("u75_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u75_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u75_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u75_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah nol",
        sentenceWithBlank = "零下 (________)",
        targetHanzi = "零下",
        targetPinyin = "língxià",
        correctAnswer = "lingxia",
        keyboardKeys = listOf("l", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "零下"
    ),

    Exercise(
        id = "u75_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan beku ini perlu disimpan pada suhu minus delapan belas derajat.",
        targetHanzi = "这种 冷冻 食品 需要 在 零下 十八度 保存",
        targetPinyin = "Zhèzhǒng lěngdòng shípǐn xūyào zài língxià shíbādù bǎocún",
        wordChips = listOf("这种:Zhèzhǒng", "冷冻:lěngdòng", "食品:shípǐn", "需要:xūyào", "在:zài", "零下:língxià", "十八度:shíbādù", "保存:bǎocún"),
        correctAnswer = "这种,冷冻,食品,需要,在,零下,十八度,保存",
        audioToSpeak = "这种冷冻食品需要在零下十八度保存。"
    ),

    Exercise(
        id = "u75_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s3_p2_m10_1", "降", "jiàng", "turun"),
            MatchPairItem("u75_s3_p2_m10_2", "降低", "jiàngdī", "menurunkan"),
            MatchPairItem("u75_s3_p2_m10_3", "经济", "jīngjì", "ekonomi"),
            MatchPairItem("u75_s3_p2_m10_4", "零下", "língxià", "di bawah nol")
        )
    )
)
