package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE 4
// =========================================================================

val bab74Stage4Part1Exercises = listOf(
    Exercise(
        id = "u74_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        targetTranslation = "sepatu kulit",
        correctAnswer = "sepatu kulit",
        audioToSpeak = "皮鞋",
        pictureOptions = listOf(
            PictureOption("u74_s4_p1_opt1_1", "sepatu kulit", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u74_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u74_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u74_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u74_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepatu kulit hitam ini dijahit rapi dan nyaman dipakai bekerja.",
        targetHanzi = "这双 黑色 皮鞋 做工 精致 穿着 很 舒服",
        targetPinyin = "Zhèshuāng hēisè píxié zuògōng jīngzhì chuānzhe hěn shūfu",
        wordChips = listOf("这双:Zhèshuāng", "黑色:hēisè", "皮鞋:píxié", "做工:zuògōng", "精致:jīngzhì", "穿着:chuānzhe", "很:hěn", "舒服:shūfu"),
        correctAnswer = "这双,黑色,皮鞋,做工,精致,穿着,很,舒服",
        audioToSpeak = "这双黑色皮鞋做工精致，穿着很舒服。"
    ),

    Exercise(
        id = "u74_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p1_m3_1", "皮鞋", "píxié", "sepatu kulit"),
            MatchPairItem("u74_s4_p1_m3_2", "汽水", "qìshuǐ", "minuman soda"),
            MatchPairItem("u74_s4_p1_m3_3", "做工", "zuògōng", "pengerjaan / jahitan"),
            MatchPairItem("u74_s4_p1_m3_4", "冰镇", "bīngzhèn", "dingin / didinginkan")
        )
    ),

    Exercise(
        id = "u74_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatu kulit",
        sentenceWithBlank = "皮鞋 (________)",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        correctAnswer = "pixie",
        keyboardKeys = listOf("p", "i", "x", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "皮鞋"
    ),

    Exercise(
        id = "u74_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim panas minum segelas soda lemon dingin terasa menyegarkan.",
        targetHanzi = "夏天 喝 一杯 冰镇 柠檬 汽水 十分 清爽",
        targetPinyin = "Xiàtiān hē yìbēi bīngzhèn níngméng qìshuǐ shífēn qīngshuǎng",
        wordChips = listOf("夏天:Xiàtiān", "喝:hē", "一杯:yìbēi", "冰镇:bīngzhèn", "柠檬:níngméng", "汽水:qìshuǐ", "十分:shífēn", "清爽:qīngshuǎng"),
        correctAnswer = "夏天,喝,一杯,冰镇,柠檬,汽水,十分,清爽",
        illustrationRes = 0,
        audioToSpeak = "夏天喝一杯冰镇柠檬汽水十分清爽。"
    ),

    Exercise(
        id = "u74_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 穿着 西装 和 皮鞋 参加 正式 典礼 。",
        targetPinyin = "Bàba chuānzhe xīzhuāng hé píxié cānjiā zhèngshì diǎnlǐ .",
        targetTranslation = "Ayah mengenakan setelan jas dan sepatu kulit menghadiri upacara resmi.",
        correctAnswer = "Bàba chuānzhe xīzhuāng hé píxié cānjiā zhèngshì diǎnlǐ .\n爸爸 穿着 西装 和 皮鞋 参加 正式 典礼 。",
        options = listOf(
            "Bàba chuānzhe xīzhuāng hé píxié cānjiā zhèngshì diǎnlǐ .\n爸爸 穿着 西装 和 皮鞋 参加 正式 典礼 。",
            "Mèimei dàizhe shūbāo hé cídiǎn qiánwǎng xuéxiào jiàoshì .\n妹妹 带着 书包 和 词典 前往 学校 教室 。",
            "Yéye názhe bàozhǐ hé chábēi zuòzài yángtái xiūxi .\n爷爷 拿着 报纸 和 茶杯 坐在 阳台 休息 。"
        ),
        audioToSpeak = "爸爸穿着西装和皮鞋参加正式典礼。"
    ),

    Exercise(
        id = "u74_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        targetTranslation = "minuman soda",
        correctAnswer = "minuman soda",
        audioToSpeak = "汽水",
        pictureOptions = listOf(
            PictureOption("u74_s4_p1_opt7_1", "minuman soda", "", R.drawable.art_food_cup, true),
            PictureOption("u74_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u74_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u74_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u74_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman soda",
        sentenceWithBlank = "汽水 (________)",
        targetHanzi = "汽水",
        targetPinyin = "qìshuǐ",
        correctAnswer = "qishui",
        keyboardKeys = listOf("q", "i", "s", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "汽水"
    ),

    Exercise(
        id = "u74_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minuman soda dingin memang enak namun jangan diminum terlalu banyak.",
        targetHanzi = "汽水 虽然 好喝 但是 平时 不要 喝 太多",
        targetPinyin = "Qìshuǐ suīrán hǎohē dànshì píngshí búyào hē tàiduō",
        wordChips = listOf("汽水:Qìshuǐ", "虽然:suīrán", "好喝:hǎohē", "但是:dànshì", "平时:píngshí", "不要:búyào", "喝:hē", "太多:tàiduō"),
        correctAnswer = "汽水,虽然,好喝,但是,平时,不要,喝,太多",
        audioToSpeak = "汽水虽然好喝，但是平时不要喝太多。"
    ),

    Exercise(
        id = "u74_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p1_m10_1", "皮鞋", "píxié", "sepatu kulit"),
            MatchPairItem("u74_s4_p1_m10_2", "汽水", "qìshuǐ", "minuman soda"),
            MatchPairItem("u74_s4_p1_m10_3", "正式", "zhèngshì", "resmi / formal"),
            MatchPairItem("u74_s4_p1_m10_4", "清爽", "qīngshuǎng", "segar")
        )
    )
)

val bab74Stage4Part2Exercises = listOf(
    Exercise(
        id = "u74_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻",
        targetPinyin = "qīng",
        targetTranslation = "ringan",
        correctAnswer = "ringan",
        audioToSpeak = "轻",
        pictureOptions = listOf(
            PictureOption("u74_s4_p2_opt1_1", "ringan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u74_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u74_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u74_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u74_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komputer jinjing generasi baru ini sangat ringan dan mudah dibawa.",
        targetHanzi = "这款 新款 笔记本 电脑 非常 轻 方便 携带",
        targetPinyin = "Zhèkuǎn xīnkuǎn bǐjìběn diànnǎo fēicháng qīng fāngbiàn xiédài",
        wordChips = listOf("这款:Zhèkuǎn", "新款:xīnkuǎn", "笔记本:bǐjìběn", "电脑:diànnǎo", "非常:fēicháng", "轻:qīng", "方便:fāngbiàn", "携带:xiédài"),
        correctAnswer = "这款,新款,笔记本,电脑,非常,轻,方便,携带",
        audioToSpeak = "这款新款笔记本电脑非常轻，方便携带。"
    ),

    Exercise(
        id = "u74_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p2_m3_1", "轻", "qīng", "ringan"),
            MatchPairItem("u74_s4_p2_m3_2", "轻松", "qīngsōng", "santai / ringan / mudah"),
            MatchPairItem("u74_s4_p2_m3_3", "携带", "xiédài", "membawa serta"),
            MatchPairItem("u74_s4_p2_m3_4", "氛围", "fēnwéi", "suasana")
        )
    ),

    Exercise(
        id = "u74_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ringan / lembut",
        sentenceWithBlank = "轻 (________)",
        targetHanzi = "轻",
        targetPinyin = "qīng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "轻"
    ),

    Exercise(
        id = "u74_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menyelesaikan seluruh ujian akhir hatinya terasa sangat lega santai.",
        targetHanzi = "考完 所有 期末 考试 后 她 感到 非常 轻松",
        targetPinyin = "Kǎowán suǒyǒu qīmò kǎoshì hòu tā gǎndào fēicháng qīngsōng",
        wordChips = listOf("考完:Kǎowán", "所有:suǒyǒu", "期末:qīmò", "考试:kǎoshì", "后:hòu", "她:tā", "感到:gǎndào", "非常:fēicháng", "轻松:qīngsōng"),
        correctAnswer = "考完,所有,期末,考试,后,她,感到,非常,轻松",
        illustrationRes = 0,
        audioToSpeak = "考完所有期末考试后，她感到非常轻松。"
    ),

    Exercise(
        id = "u74_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有了 智能 工具 后 办公 变得 轻松 多 了 。",
        targetPinyin = "Yǒule zhìnéng gōngjù hòu bàngōng biànde qīngsōng duō le .",
        targetTranslation = "Dengan bantuan alat otomatis, pekerjaan kantor menjadi jauh lebih ringan.",
        correctAnswer = "Yǒule zhìnéng gōngjù hòu bàngōng biànde qīngsōng duō le .\n有了 智能 工具 后 办公 变得 轻松 多 了 。",
        options = listOf(
            "Yǒule zhìnéng gōngjù hòu bàngōng biànde qīngsōng duō le .\n有了 智能 工具 后 办公 变得 轻松 多 了 。",
            "Dàole dōngtiān jìjié hòu shìwài biànde hánlěng duō le .\n到了 冬天 季节 后 室外 变得 寒冷 多 了 。",
            "Huànle quánxīn dēngpào hòu kètīng biànde míngliàng duō le .\n换了 全新 灯泡 后 客厅 变得 明亮 多 了 。"
        ),
        audioToSpeak = "有了智能工具后办公变得轻松多了。"
    ),

    Exercise(
        id = "u74_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        targetTranslation = "santai / ringan",
        correctAnswer = "santai / ringan",
        audioToSpeak = "轻松",
        pictureOptions = listOf(
            PictureOption("u74_s4_p2_opt7_1", "santai / ringan", "", R.drawable.art_med_healthy, true),
            PictureOption("u74_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u74_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u74_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u74_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "santai / ringan / mudah",
        sentenceWithBlank = "轻松 (________)",
        targetHanzi = "轻松",
        targetPinyin = "qīngsōng",
        correctAnswer = "qingsong",
        keyboardKeys = listOf("q", "i", "n", "g", "s", "o", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "轻松"
    ),

    Exercise(
        id = "u74_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koper dari bahan baru ini jauh lebih ringan daripada koper lama.",
        targetHanzi = "这个 新 材料 行李箱 比 旧 箱子 轻 得多",
        targetPinyin = "Zhège xīn cáiliào xínglixiāng bǐ jiù xiāngzi qīng deduo",
        wordChips = listOf("这个:Zhège", "新:xīn", "材料:cáiliào", "行李箱:xínglixiāng", "比:bǐ", "旧:jiù", "箱子:xiāngzi", "轻:qīng", "得多:deduo"),
        correctAnswer = "这个,新,材料,行李箱,比,旧,箱子,轻,得多",
        audioToSpeak = "这个新材料行李箱比旧箱子轻得多。"
    ),

    Exercise(
        id = "u74_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p2_m10_1", "皮鞋", "píxié", "sepatu kulit"),
            MatchPairItem("u74_s4_p2_m10_2", "汽水", "qìshuǐ", "minuman soda"),
            MatchPairItem("u74_s4_p2_m10_3", "轻", "qīng", "ringan"),
            MatchPairItem("u74_s4_p2_m10_4", "轻松", "qīngsōng", "santai / ringan")
        )
    )
)
