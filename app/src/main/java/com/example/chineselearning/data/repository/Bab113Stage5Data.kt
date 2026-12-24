package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 113 (NEW HSK 5) - STAGE 5: Konflik, Kesalahpahaman & Rekonsiliasi
// =========================================================================

val bab113Stage5Part1Exercises = listOf(
    Exercise(
        id = "u113_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        targetTranslation = "mengembalikan uang",
        correctAnswer = "mengembalikan uang",
        audioToSpeak = "退还",
        pictureOptions = listOf(
            PictureOption("u113_s5_p1_o1_1", "mengembalikan uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u113_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u113_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u113_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u113_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko telah mengembalikan seluruh uang pesanan yang dibatalkan.",
        targetHanzi = "商店 已经 全额 退还 了 取消 的 订单 费用",
        targetPinyin = "Shāngdiàn yǐjīng quán'é tuìhuán le qǔxiāo de dìngdān fèiyòng",
        wordChips = listOf("商店:Shāngdiàn", "已经:yǐjīng", "全额:quán'é", "退还:tuìhuán", "了:le", "取消:qǔxiāo", "的:de", "订单:dìngdān", "费用:fèiyòng"),
        correctAnswer = "商店,已经,全额,退还,了,取消,的,订单,费用",
        audioToSpeak = "商店已经全额退还了取消的订单费用。"
    ),

    Exercise(
        id = "u113_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p1_m1_1", "退还", "tuìhuán", "mengembalikan dana"),
            MatchPairItem("u113_s5_p1_m1_2", "运气", "yùnqi", "keberuntungan"),
            MatchPairItem("u113_s5_p1_m1_3", "押金", "yājīn", "uang jaminan"),
            MatchPairItem("u113_s5_p1_m1_4", "不错", "búcuò", "lumayan bagus")
        )
    ),

    Exercise(
        id = "u113_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan dana",
        sentenceWithBlank = "退还 (________)",
        targetHanzi = "退还",
        targetPinyin = "tuìhuán",
        correctAnswer = "tuihuan",
        keyboardKeys = listOf("t", "u", "i", "h", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "退还"
    ),

    Exercise(
        id = "u113_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keberuntungan kita hari ini bagus sekali, tiket terakhir berhasil didapat!",
        targetHanzi = "今天 我们 运气 真 好 买 到 了 最后 一 张 票",
        targetPinyin = "Jīntiān wǒmen yùnqi zhēn hǎo mǎi dào le zuìhòu yì zhāng piào",
        wordChips = listOf("今天:Jīntiān", "我们:wǒmen", "运气:yùnqi", "真:zhēn", "好:hǎo", "买:mǎi", "到:dào", "了:le", "最后:zuìhòu", "一:yì", "张:zhāng", "票:piào"),
        correctAnswer = "今天,我们,运气,真,好,买,到,了,最后,一,张,票",
        illustrationRes = 0,
        audioToSpeak = "今天我们运气真好，买到了最后一张票！"
    ),

    Exercise(
        id = "u113_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "退房 时 酒店 前台 及时 退还 了 押金",
        targetPinyin = "Tuìfáng shí jiǔdiàn qiántái jíshí tuìhuán le yājīn",
        targetTranslation = "Saat keluar dari hotel, resepsionis segera mengembalikan uang jaminan.",
        correctAnswer = "Tuìfáng shí jiǔdiàn qiántái jíshí tuìhuán le yājīn\n退房 时 酒店 前台 及时 退还 了 押金",
        options = listOf(
            "Tuìfáng shí jiǔdiàn qiántái jíshí tuìhuán le yājīn\n退房 时 酒店 前台 及时 退还 了 押金",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "退房时，酒店前台及时退还了押金。"
    ),

    Exercise(
        id = "u113_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运气",
        targetPinyin = "yùnqi",
        targetTranslation = "keberuntungan",
        correctAnswer = "keberuntungan",
        audioToSpeak = "运气",
        pictureOptions = listOf(
            PictureOption("u113_s5_p1_o7_1", "keberuntungan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u113_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u113_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u113_s5_p1_o7_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u113_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keberuntungan",
        sentenceWithBlank = "运气 (________)",
        targetHanzi = "运气",
        targetPinyin = "yùnqi",
        correctAnswer = "yunqi",
        keyboardKeys = listOf("y", "u", "n", "q", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "运气"
    ),

    Exercise(
        id = "u113_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan tidak hanya bergantung pada keberuntungan, melainkan kerja keras.",
        targetHanzi = "成功 不仅 靠 运气 更 要 靠 努力",
        targetPinyin = "Chénggōng bùjǐn kào yùnqi gèng yào kào nǔlì",
        wordChips = listOf("成功:Chénggōng", "不仅:bùjǐn", "靠:kào", "运气:yùnqi", "更:gèng", "要:yào", "靠:kào", "努力:nǔlì"),
        correctAnswer = "成功,不仅,靠,运气,更,要,靠,努力",
        audioToSpeak = "成功不仅靠运气，更要靠努力。"
    ),

    Exercise(
        id = "u113_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p1_m2_1", "退还", "tuìhuán", "refund / kembalikan"),
            MatchPairItem("u113_s5_p1_m2_2", "运气", "yùnqi", "nasib baik"),
            MatchPairItem("u113_s5_p1_m2_3", "努力", "nǔlì", "kerja keras"),
            MatchPairItem("u113_s5_p1_m2_4", "退房", "tuìfáng", "check-out hotel")
        )
    )
)

val bab113Stage5Part2Exercises = listOf(
    Exercise(
        id = "u113_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        targetTranslation = "berjuang meraih",
        correctAnswer = "berjuang meraih",
        audioToSpeak = "争取",
        pictureOptions = listOf(
            PictureOption("u113_s5_p2_o1_1", "berjuang meraih", "", R.drawable.art_eval_trophy, true),
            PictureOption("u113_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u113_s5_p2_o1_3", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u113_s5_p2_o1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u113_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami akan berusaha maksimal menyelesaikan proyek sebelum akhir bulan.",
        targetHanzi = "我们 争取 在 月底 之前 完成 这 项 任务",
        targetPinyin = "Wǒmen zhēngqǔ zài yuèdǐ zhīqián wánchéng zhè xiàng rènwu",
        wordChips = listOf("我们:Wǒmen", "争取:zhēngqǔ", "在:zài", "月底:yuèdǐ", "之前:zhīqián", "完成:wánchéng", "这:zhè", "项:xiàng", "任务:rènwu"),
        correctAnswer = "我们,争取,在,月底,之前,完成,这,项,任务",
        audioToSpeak = "我们争取在月底之前完成这项任务。"
    ),

    Exercise(
        id = "u113_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p2_m1_1", "争取", "zhēngqǔ", "berusaha meraih"),
            MatchPairItem("u113_s5_p2_m1_2", "遵守", "zūnshǒu", "mematuhi"),
            MatchPairItem("u113_s5_p2_m1_3", "规则", "guīzé", "peraturan"),
            MatchPairItem("u113_s5_p2_m1_4", "秩序", "zhìxù", "ketertiban")
        )
    ),

    Exercise(
        id = "u113_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha meraih",
        sentenceWithBlank = "争取 (________)",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        correctAnswer = "zhengqu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "争取"
    ),

    Exercise(
        id = "u113_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap warga wajib mematuhi peraturan lalu lintas demi keselamatan.",
        targetHanzi = "每个 人 都 应该 自觉 遵守 交通 规则",
        targetPinyin = "Měige rén dōu yīnggāi zìjué zūnshǒu jiāotōng guīzé",
        wordChips = listOf("每个:Měige", "人:rén", "都:dōu", "应该:yīnggāi", "自觉:zìjué", "遵守:zūnshǒu", "交通:jiāotōng", "规则:guīzé"),
        correctAnswer = "每个,人,都,应该,自觉,遵守,交通,规则",
        illustrationRes = 0,
        audioToSpeak = "每个人都应该自觉遵守交通规则。"
    ),

    Exercise(
        id = "u113_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 图书馆 里 大家 必须 遵守 安静 规定",
        targetPinyin = "Zài túshūguǎn lǐ dàjiā bìxū zūnshǒu ānjìng guīdìng",
        targetTranslation = "Di perpustakaan semua pengunjung wajib mematuhi aturan menjaga ketenangan.",
        correctAnswer = "Zài túshūguǎn lǐ dàjiā bìxū zūnshǒu ānjìng guīdìng\n在 图书馆 里 大家 必须 遵守 安静 规定",
        options = listOf(
            "Zài túshūguǎn lǐ dàjiā bìxū zūnshǒu ānjìng guīdìng\n在 图书馆 里 大家 必须 遵守 安静 规定",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "在图书馆里，大家必须遵守安静规定。"
    ),

    Exercise(
        id = "u113_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        targetTranslation = "mematuhi aturan",
        correctAnswer = "mematuhi aturan",
        audioToSpeak = "遵守",
        pictureOptions = listOf(
            PictureOption("u113_s5_p2_o7_1", "mematuhi aturan", "", R.drawable.art_etq_bow, true),
            PictureOption("u113_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u113_s5_p2_o7_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u113_s5_p2_o7_4", "belanja mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u113_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematuhi",
        sentenceWithBlank = "遵守 (________)",
        targetHanzi = "遵守",
        targetPinyin = "zūnshǒu",
        correctAnswer = "zunshou",
        keyboardKeys = listOf("z", "u", "n", "s", "h", "o", "a", "e", "i", "b", "d", "g"),
        audioToSpeak = "遵守"
    ),

    Exercise(
        id = "u113_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia rajin berlatih setiap hari demi meraih hasil ujian terbaik.",
        targetHanzi = "他 每天 刻苦 练习 争取 考 出 好 成绩",
        targetPinyin = "Tā měitiān kèkǔ liànxí zhēngqǔ kǎo chū hǎo chéngjì",
        wordChips = listOf("他:Tā", "每天:měitiān", "刻苦:kèkǔ", "练习:liànxí", "争取:zhēngqǔ", "考:kǎo", "出:chū", "好:hǎo", "成绩:chéngjì"),
        correctAnswer = "他,每天,刻苦,练习,争取,考,出,好,成绩",
        audioToSpeak = "他每天刻苦练习，争取考出好成绩。"
    ),

    Exercise(
        id = "u113_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s5_p2_m2_1", "退还", "tuìhuán", "mengembalikan uang"),
            MatchPairItem("u113_s5_p2_m2_2", "运气", "yùnqi", "keberuntungan"),
            MatchPairItem("u113_s5_p2_m2_3", "争取", "zhēngqǔ", "memperjuangkan"),
            MatchPairItem("u113_s5_p2_m2_4", "遵守", "zūnshǒu", "mematuhi")
        )
    )
)
