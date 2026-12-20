package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 69: Kinerja, Promosi & Profesionalisme - STAGE 2
// =========================================================================

val bab69Stage2Part1Exercises = listOf(
    Exercise(
        id = "u69_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        targetTranslation = "melewatkan / ketinggalan",
        correctAnswer = "melewatkan / ketinggalan",
        audioToSpeak = "错过",
        pictureOptions = listOf(
            PictureOption("u69_s2_p1_opt1_1", "melewatkan / ketinggalan", "", R.drawable.art_time_clock, true),
            PictureOption("u69_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u69_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u69_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u69_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesempatan pelatihan langka ini jangan sampai kita lewatkan.",
        targetHanzi = "这次 难得 的 培训 机会 我们 千万 别 错过",
        targetPinyin = "Zhècì nándé de péixùn jīhuì wǒmen qiānwàn bié cuòguò",
        wordChips = listOf("这次:Zhècì", "难得:nándé", "的:de", "培训:péixùn", "机会:jīhuì", "我们:wǒmen", "千万:qiānwàn", "别:bié", "错过:cuòguò"),
        correctAnswer = "这次,难得,的,培训,机会,我们,千万,别,错过",
        audioToSpeak = "这次难得的培训机会我们千万别错过。"
    ),

    Exercise(
        id = "u69_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p1_m3_1", "错过", "cuòguò", "melewatkan / ketinggalan"),
            MatchPairItem("u69_s2_p1_m3_2", "赶紧", "gǎnjǐn", "segera / cepat-cepat"),
            MatchPairItem("u69_s2_p1_m3_3", "机会", "jīhuì", "kesempatan"),
            MatchPairItem("u69_s2_p1_m3_4", "出发", "chūfā", "berangkat")
        )
    ),

    Exercise(
        id = "u69_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewatkan / ketinggalan",
        sentenceWithBlank = "错过 (________)",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        correctAnswer = "cuoguo",
        keyboardKeys = listOf("c", "u", "o", "g", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "错过"
    ),

    Exercise(
        id = "u69_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat segera dimulai, mari kita cepat-cepat masuk ruang konferensi.",
        targetHanzi = "会议 马上 开始 我们 赶紧 进 会议室 吧",
        targetPinyin = "Huìyì mǎshàng kāishǐ wǒmen gǎnjǐn jìn huìyìshì ba",
        wordChips = listOf("会议:Huìyì", "马上:mǎshàng", "开始:kāishǐ", "我们:wǒmen", "赶紧:gǎnjǐn", "进:jìn", "会议室:huìyìshì", "吧:ba"),
        correctAnswer = "会议,马上,开始,我们,赶紧,进,会议室,吧",
        illustrationRes = 0,
        audioToSpeak = "会议马上开始，我们赶紧进会议室吧。"
    ),

    Exercise(
        id = "u69_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 出发 太晚 ， 他 错过 了 早班 高铁 。",
        targetPinyin = "Yīnwèi chūfā tàiwǎn , tā cuòguò le zǎobān gāotiě .",
        targetTranslation = "Karena berangkat terlambat dia ketinggalan kereta cepat pagi ini.",
        correctAnswer = "Yīnwèi chūfā tàiwǎn , tā cuòguò le zǎobān gāotiě .\n因为 出发 太晚 ， 他 错过 了 早班 高铁 。",
        options = listOf(
            "Yīnwèi chūfā tàiwǎn , tā cuòguò le zǎobān gāotiě .\n因为 出发 太晚 ， 他 错过 了 早班 高铁 。",
            "Yīnwèi zhǔnbèi chōngfèn , tā tōngguò le sìjí kǎoshì .\n因为 准备 充分 ， 他 通过 了 四级 考试 。",
            "Yīnwèi tiānqì qínglǎng , tā juédìng qù gōngyuán pǎobù .\n因为 天气 晴朗 ， 他 决定 去 公园 跑步 。"
        ),
        audioToSpeak = "因为出发太晚，他错过了早班高铁。"
    ),

    Exercise(
        id = "u69_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶紧",
        targetPinyin = "gǎnjǐn",
        targetTranslation = "segera / cepat-cepat",
        correctAnswer = "segera / cepat-cepat",
        audioToSpeak = "赶紧",
        pictureOptions = listOf(
            PictureOption("u69_s2_p1_opt7_1", "segera / cepat-cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u69_s2_p1_opt7_2", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u69_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s2_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u69_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / cepat-cepat",
        sentenceWithBlank = "赶紧 (________)",
        targetHanzi = "赶紧",
        targetPinyin = "gǎnjǐn",
        correctAnswer = "ganjin",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "赶紧"
    ),

    Exercise(
        id = "u69_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ada kesalahan kecil pada data, tolong segera perbaiki sekarang.",
        targetHanzi = "数据 里 有 小 错误 请 赶紧 修改 一下",
        targetPinyin = "Shùjù li yǒu xiǎo cuòwù qǐng gǎnjǐn xiūgǎi yíxià",
        wordChips = listOf("数据:Shùjù", "里:li", "有:yǒu", "小:xiǎo", "错误:cuòwù", "请:qǐng", "赶紧:gǎnjǐn", "修改:xiūgǎi", "一下:yíxià"),
        correctAnswer = "数据,里,有,小,错误,请,赶紧,修改,一下",
        audioToSpeak = "数据里有小错误，请赶紧修改一下。"
    ),

    Exercise(
        id = "u69_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p1_m10_1", "错过", "cuòguò", "melewatkan"),
            MatchPairItem("u69_s2_p1_m10_2", "赶紧", "gǎnjǐn", "segera / cepat-cepat"),
            MatchPairItem("u69_s2_p1_m10_3", "数据", "shùjù", "data"),
            MatchPairItem("u69_s2_p1_m10_4", "修改", "xiūgǎi", "memperbaiki")
        )
    )
)

val bab69Stage2Part2Exercises = listOf(
    Exercise(
        id = "u69_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果汁",
        targetPinyin = "guǒzhī",
        targetTranslation = "jus buah",
        correctAnswer = "jus buah",
        audioToSpeak = "果汁",
        pictureOptions = listOf(
            PictureOption("u69_s2_p2_opt1_1", "jus buah", "", R.drawable.art_food_cup, true),
            PictureOption("u69_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u69_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u69_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u69_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat jeda rapat kantor menyediakan teh hangat dan jus buah segar.",
        targetHanzi = "茶歇 时 公司 准备 了 热茶 和 新鲜 果汁",
        targetPinyin = "Cháxiē shí gōngsī zhǔnbèi le rèchá hé xīnxiān guǒzhī",
        wordChips = listOf("茶歇:Cháxiē", "时:shí", "公司:gōngsī", "准备:zhǔnbèi", "了:le", "热茶:rèchá", "和:hé", "新鲜:xīnxiān", "果汁:guǒzhī"),
        correctAnswer = "茶歇,时,公司,准备,了,热茶,和,新鲜,果汁",
        audioToSpeak = "茶歇时公司准备了热茶和新鲜果汁。"
    ),

    Exercise(
        id = "u69_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p2_m3_1", "果汁", "guǒzhī", "jus buah"),
            MatchPairItem("u69_s2_p2_m3_2", "过程", "guòchéng", "proses"),
            MatchPairItem("u69_s2_p2_m3_3", "新鲜", "xīnxiān", "segar"),
            MatchPairItem("u69_s2_p2_m3_4", "收获", "shōuhuò", "perolehan / hasil")
        )
    ),

    Exercise(
        id = "u69_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jus buah",
        sentenceWithBlank = "果汁 (________)",
        targetHanzi = "果汁",
        targetPinyin = "guǒzhī",
        correctAnswer = "guozhi",
        keyboardKeys = listOf("g", "u", "o", "z", "h", "i", "a", "e", "b", "d", "j", "l"),
        audioToSpeak = "果汁"
    ),

    Exercise(
        id = "u69_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam proses menyelesaikan proyek kita belajar banyak hal berharga.",
        targetHanzi = "在 完成 项目 的 过程 中 我们 收获 很多",
        targetPinyin = "Zài wánchéng xiàngmù de guòchéng zhōng wǒmen shōuhuò hěnduō",
        wordChips = listOf("在:Zài", "完成:wánchéng", "项目:xiàngmù", "的:de", "过程:guòchéng", "中:zhōng", "我们:wǒmen", "收获:shōuhuò", "很多:hěnduō"),
        correctAnswer = "在,完成,项目,的,过程,中,我们,收获,很多",
        illustrationRes = 0,
        audioToSpeak = "在完成项目的过程中我们收获很多。"
    ),

    Exercise(
        id = "u69_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比起 最终 结果 ， 努力 奋斗 的 过程 更 宝贵 。",
        targetPinyin = "Bǐqǐ zuìzhōng jiéguǒ , nǔlì fèndòu de guòchéng gèng bǎoguì .",
        targetTranslation = "Dibandingkan hasil akhir, proses perjuangan sering kali lebih berharga.",
        correctAnswer = "Bǐqǐ zuìzhōng jiéguǒ , nǔlì fèndòu de guòchéng gèng bǎoguì .\n比起 最终 结果 ， 努力 奋斗 的 过程 更 宝贵 。",
        options = listOf(
            "Bǐqǐ zuìzhōng jiéguǒ , nǔlì fèndòu de guòchéng gèng bǎoguì .\n比起 最终 结果 ， 努力 奋斗 的 过程 更 宝贵 。",
            "Bǐqǐ chéngzuò qìchē , chéngzuò gāotiě de sùdù gèng kuàijié .\n比起 乘坐 汽车 ， 乘坐 高铁 的 速度 更 快捷 。",
            "Bǐqǐ shìwài yùndòng , shìnèi yóuyǒng de huánjìng gèng shūshì .\n比起 室外 运动 ， 室内 游泳 的 环境 更 舒适 。"
        ),
        audioToSpeak = "比起最终结果，努力奋斗的过程更宝贵。"
    ),

    Exercise(
        id = "u69_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过程",
        targetPinyin = "guòchéng",
        targetTranslation = "proses",
        correctAnswer = "proses",
        audioToSpeak = "过程",
        pictureOptions = listOf(
            PictureOption("u69_s2_p2_opt7_1", "proses", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u69_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u69_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u69_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proses",
        sentenceWithBlank = "过程 (________)",
        targetHanzi = "过程",
        targetPinyin = "guòchéng",
        correctAnswer = "guocheng",
        keyboardKeys = listOf("g", "u", "o", "c", "h", "e", "n", "a", "i", "b", "d", "j"),
        audioToSpeak = "过程"
    ),

    Exercise(
        id = "u69_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin memesan segelas jus buah jeruk tanpa gula.",
        targetHanzi = "请 给 我 来 一杯 不加糖 的 鲜榨 果汁",
        targetPinyin = "Qǐng gěi wǒ lái yìbēi bùjiātáng de xiānzhà guǒzhī",
        wordChips = listOf("请:Qǐng", "给:gěi", "我:wǒ", "来:lái", "一杯:yìbēi", "不加糖:bùjiātáng", "的:de", "鲜榨:xiānzhà", "果汁:guǒzhī"),
        correctAnswer = "请,给,我,来,一杯,不加糖,的,鲜榨,果汁",
        audioToSpeak = "请给我来一杯不加糖的鲜榨果汁。"
    ),

    Exercise(
        id = "u69_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p2_m10_1", "错过", "cuòguò", "melewatkan"),
            MatchPairItem("u69_s2_p2_m10_2", "赶紧", "gǎnjǐn", "segera"),
            MatchPairItem("u69_s2_p2_m10_3", "果汁", "guǒzhī", "jus buah"),
            MatchPairItem("u69_s2_p2_m10_4", "过程", "guòchéng", "proses")
        )
    )
)
