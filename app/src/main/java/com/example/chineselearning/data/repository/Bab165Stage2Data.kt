package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage2Part1Exercises = listOf(
    Exercise(
        id = "u165_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        targetTranslation = "dengan giat / kuat",
        correctAnswer = "dengan giat / kuat",
        audioToSpeak = "大力",
        pictureOptions = listOf(
            PictureOption("u165_s2_p1_opt1_1", "dengan giat / kuat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u165_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u165_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u165_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担任",
        targetPinyin = "dānrèn",
        targetTranslation = "menjabat / bertugas",
        correctAnswer = "menjabat / bertugas",
        audioToSpeak = "担任",
        pictureOptions = listOf(
            PictureOption("u165_s2_p1_opt2_1", "menjabat / bertugas", "", R.drawable.art_work_office, true),
            PictureOption("u165_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u165_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u165_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s2_p1_m3_1", "大力", "dàlì", "dengan giat / kuat"),
            MatchPairItem("u165_s2_p1_m3_2", "担任", "dānrèn", "menjabat / bertugas"),
            MatchPairItem("u165_s2_p1_m3_3", "当前", "dāngqián", "saat ini / terkini"),
            MatchPairItem("u165_s2_p1_m3_4", "当", "dàng", "menganggap sebagai")
        )
    ),

    Exercise(
        id = "u165_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan giat / kuat",
        sentenceWithBlank = "大力 (________)",
        targetHanzi = "大力",
        targetPinyin = "dàlì",
        correctAnswer = "dali",
        keyboardKeys = listOf("d", "a", "l", "i", "n", "r", "e", "g", "q", "u", "o", "s"),
        audioToSpeak = "大力"
    ),

    Exercise(
        id = "u165_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjabat / bertugas",
        sentenceWithBlank = "担任 (________)",
        targetHanzi = "担任",
        targetPinyin = "dānrèn",
        correctAnswer = "danren",
        keyboardKeys = listOf("d", "a", "n", "r", "e", "l", "i", "g", "q", "u", "o", "s"),
        audioToSpeak = "担任"
    ),

    Exercise(
        id = "u165_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "政府 正在 大力 支持 绿色 交通 与 清洁 能源 发展 。",
        targetPinyin = "Zhèngfǔ zhèngzài dàlì zhīchí lǜsè jiāotōng yǔ qīngjié néngyuán fāzhǎn .",
        targetTranslation = "Pemerintah sedang mendukung dengan giat pengembangan transportasi hijau dan energi bersih.",
        correctAnswer = "Zhèngfǔ zhèngzài dàlì zhīchí lǜsè jiāotōng yǔ qīngjié néngyuán fāzhǎn .\n政府 正在 大力 支持 绿色 交通 与 清洁 能源 发展 。",
        options = listOf(
            "Zhèngfǔ zhèngzài dàlì zhīchí lǜsè jiāotōng yǔ qīngjié néngyuán fāzhǎn .\n政府 正在 大力 支持 绿色 交通 与 清洁 能源 发展 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "政府正在大力支持绿色交通与清洁能源发展。"
    ),

    Exercise(
        id = "u165_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 凭借 专业 能力 担任 了 本 次 国际 论坛 的 主持人 。",
        targetPinyin = "Tā píngjiè zhuānyè nénglì dānrèn le běn cì guójì lùntán de zhǔchírén .",
        targetTranslation = "Berkat kemampuan profesionalnya, ia bertugas sebagai pembawa acara forum internasional kali ini.",
        correctAnswer = "Tā píngjiè zhuānyè nénglì dānrèn le běn cì guójì lùntán de zhǔchírén .\n她 凭借 专业 能力 担任 了 本 次 国际 论坛 的 主持人 。",
        options = listOf(
            "Tā píngjiè zhuānyè nénglì dānrèn le běn cì guójì lùntán de zhǔchírén .\n她 凭借 专业 能力 担任 了 本 次 国际 论坛 的 主持人 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "她凭借专业能力担任了本次国际论坛的主持人。"
    ),

    Exercise(
        id = "u165_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berterima kasih atas dukungan penuh dari seluruh mitra kerja sama.",
        targetHanzi = "感谢 各位 伙伴 给予 的 大力 支持 。",
        targetPinyin = "Gǎnxiè gèwèi huǒbàn jǐyǔ de dàlì zhīchí .",
        wordChips = listOf("感谢:Gǎnxiè", "各位:gèwèi", "伙伴:huǒbàn", "给予:jǐyǔ", "的:de", "大力:dàlì", "支持:zhīchí", "。:."),
        correctAnswer = "感谢,各位,伙伴,给予,的,大力,支持,。",
        illustrationRes = 0,
        audioToSpeak = "感谢各位伙伴给予的大力支持。"
    ),

    Exercise(
        id = "u165_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan giat mempromosikan budaya membaca di kalangan karyawan.",
        targetHanzi = "公司 大力 倡导 员工 坚持 阅读 习惯 。",
        targetPinyin = "Gōngsī dàlì chàngdǎo yuángōng jiānchí yuèdú xíguàn .",
        wordChips = listOf("公司:Gōngsī", "大力:dàlì", "倡导:chàngdǎo", "员工:yuángōng", "坚持:jiānchí", "阅读:yuèdú", "习惯:xíguàn", "。:."),
        correctAnswer = "公司,大力,倡导,员工,坚持,阅读,习惯,。",
        audioToSpeak = "公司大力倡导员工坚持阅读习惯。"
    ),

    Exercise(
        id = "u165_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mulai menjabat sebagai kepala bagian teknik sejak tahun lalu.",
        targetHanzi = "他 从 去年 开始 担任 技术 部 主任 。",
        targetPinyin = "Tā cóng qùnián kāishǐ dānrèn jìshù bù zhǔrèn .",
        wordChips = listOf("他:Tā", "从:cóng", "去年:qùnián", "开始:kāishǐ", "担任:dānrèn", "技术:jìshù", "部:bù", "主任:zhǔrèn", "。:."),
        correctAnswer = "他,从,去年,开始,担任,技术,部,主任,。",
        audioToSpeak = "他从去年开始担任技术部主任。"
    )
)

val bab165Stage2Part2Exercises = listOf(
    Exercise(
        id = "u165_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当前",
        targetPinyin = "dāngqián",
        targetTranslation = "saat ini / terkini",
        correctAnswer = "saat ini / terkini",
        audioToSpeak = "当前",
        pictureOptions = listOf(
            PictureOption("u165_s2_p2_opt1_1", "saat ini / terkini", "", R.drawable.art_cal_today, true),
            PictureOption("u165_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u165_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u165_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u165_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dàng",
        targetTranslation = "menganggap sebagai",
        correctAnswer = "menganggap sebagai",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u165_s2_p2_opt2_1", "menganggap sebagai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u165_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u165_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u165_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s2_p2_m3_1", "当前", "dāngqián", "saat ini / terkini"),
            MatchPairItem("u165_s2_p2_m3_2", "当", "dàng", "menganggap sebagai"),
            MatchPairItem("u165_s2_p2_m3_3", "大力", "dàlì", "dengan giat / kuat"),
            MatchPairItem("u165_s2_p2_m3_4", "担任", "dānrèn", "menjabat / bertugas")
        )
    ),

    Exercise(
        id = "u165_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini / terkini",
        sentenceWithBlank = "当前 (________)",
        targetHanzi = "当前",
        targetPinyin = "dāngqián",
        correctAnswer = "dangqian",
        keyboardKeys = listOf("d", "a", "n", "g", "q", "i", "l", "r", "e", "u", "o", "s"),
        audioToSpeak = "当前"
    ),

    Exercise(
        id = "u165_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganggap sebagai",
        sentenceWithBlank = "当 (________)",
        targetHanzi = "当",
        targetPinyin = "dàng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "q", "i", "l", "r", "e", "u", "o", "s"),
        audioToSpeak = "当"
    ),

    Exercise(
        id = "u165_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当前 最 紧迫 的 任务 是 按时 完成 质量 检测 。",
        targetPinyin = "Dāngqián zuì jǐnpò de rènwu shì ànshí wánchéng zhìliàng jiǎncè .",
        targetTranslation = "Tugas paling mendesak saat ini adalah menuntaskan pemeriksaan mutu tepat waktu.",
        correctAnswer = "Dāngqián zuì jǐnpò de rènwu shì ànshí wánchéng zhìliàng jiǎncè .\n当前 最 紧迫 的 任务 是 按时 完成 质量 检测 。",
        options = listOf(
            "Dāngqián zuì jǐnpò de rènwu shì ànshí wánchéng zhìliàng jiǎncè .\n当前 最 紧迫 的 任务 是 按时 完成 质量 检测 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "当前最紧迫的任务是按时完成质量检测。"
    ),

    Exercise(
        id = "u165_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 大家 不要 拘束 ， 把 这里 当 自己 家 一样 。",
        targetPinyin = "Qǐng dàjiā búyào jūshù , bǎ zhèlǐ dàng zìjǐ jiā yíyàng .",
        targetTranslation = "Jangan sungkan, anggap saja tempat ini seperti rumah sendiri.",
        correctAnswer = "Qǐng dàjiā búyào jūshù , bǎ zhèlǐ dàng zìjǐ jiā yíyàng .\n请 大家 不要 拘束 ， 把 这里 当 自己 家 一样 。",
        options = listOf(
            "Qǐng dàjiā búyào jūshù , bǎ zhèlǐ dàng zìjǐ jiā yíyàng .\n请 大家 不要 拘束 ， 把 这里 当 自己 家 一样 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请大家不要拘束，把这里当自己家一样。"
    ),

    Exercise(
        id = "u165_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menganalisis tren perkembangan industri saat ini secara tenang.",
        targetHanzi = "我们 要 冷静 分析 当前 的 行业 趋势 。",
        targetPinyin = "Wǒmen yào lěngjìng fēnxī dāngqián de hángyè qūshì .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "冷静:lěngjìng", "分析:fēnxī", "当前:dāngqián", "的:de", "行业:hángyè", "趋势:qūshì", "。:."),
        correctAnswer = "我们,要,冷静,分析,当前,的,行业,趋势,。",
        illustrationRes = 0,
        audioToSpeak = "我们要冷静分析当前的行业趋势。"
    ),

    Exercise(
        id = "u165_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat hari ini berfokus memecahkan kendala utama yang dihadapi saat ini.",
        targetHanzi = "会议 重点 解决 当前 面临 的 难题 。",
        targetPinyin = "Huìyì zhòngdiǎn jiějué dāngqián miànlín de nántí .",
        wordChips = listOf("会议:Huìyì", "重点:zhòngdiǎn", "解决:jiějué", "当前:dāngqián", "面临:miànlín", "的:de", "难题:nántí", "。:."),
        correctAnswer = "会议,重点,解决,当前,面临,的,难题,。",
        audioToSpeak = "会议重点解决当前面临的难题。"
    ),

    Exercise(
        id = "u165_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan anggap bercanda, keselamatan kerja adalah perkara yang sangat serius.",
        targetHanzi = "别 把 安全 规则 当 儿戏 对待 。",
        targetPinyin = "Bié bǎ ānquán guīzé dàng érxì duìdài .",
        wordChips = listOf("别:Bié", "把:bǎ", "安全:ānquán", "规则:guīzé", "当:dàng", "儿戏:érxì", "对待:duìdài", "。:."),
        correctAnswer = "别,把,安全,规则,当,儿戏,对待,。",
        audioToSpeak = "别把安全规则当儿戏对待。"
    )
)
