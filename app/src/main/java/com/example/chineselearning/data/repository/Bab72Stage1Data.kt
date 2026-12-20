package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE 1
// =========================================================================

val bab72Stage1Part1Exercises = listOf(
    Exercise(
        id = "u72_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各地",
        targetPinyin = "gèdì",
        targetTranslation = "berbagai tempat",
        correctAnswer = "berbagai tempat",
        audioToSpeak = "各地",
        pictureOptions = listOf(
            PictureOption("u72_s1_p1_opt1_1", "berbagai tempat", "", R.drawable.art_tour_travel, true),
            PictureOption("u72_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u72_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u72_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bank ini memiliki cabang layanan di berbagai tempat seluruh negeri.",
        targetHanzi = "这家 银行 在 全国 各地 都 设有 分行",
        targetPinyin = "Zhèjiā yínháng zài quánguó gèdì dōu shèyǒu fēnháng",
        wordChips = listOf("这家:Zhèjiā", "银行:yínháng", "在:zài", "全国:quánguó", "各地:gèdì", "都:dōu", "设有:shèyǒu", "分行:fēnháng"),
        correctAnswer = "这家,银行,在,全国,各地,都,设有,分行",
        audioToSpeak = "这家银行在全国各地都设有分行。"
    ),

    Exercise(
        id = "u72_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p1_m3_1", "各地", "gèdì", "berbagai tempat"),
            MatchPairItem("u72_s1_p1_m3_2", "故意", "gùyì", "sengaja"),
            MatchPairItem("u72_s1_p1_m3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u72_s1_p1_m3_4", "原谅", "yuánliàng", "memaafkan")
        )
    ),

    Exercise(
        id = "u72_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagai tempat",
        sentenceWithBlank = "各地 (________)",
        targetHanzi = "各地",
        targetPinyin = "gèdì",
        correctAnswer = "gedi",
        keyboardKeys = listOf("g", "e", "d", "i", "a", "o", "u", "b", "h", "j", "l", "m"),
        audioToSpeak = "各地"
    ),

    Exercise(
        id = "u72_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf, saya tidak sengaja terlambat datang ke pertemuan ini.",
        targetHanzi = "真 对不起 我 绝对 不是 故意 迟到 的",
        targetPinyin = "Zhēn duìbuqǐ wǒ juéduì búshì gùyì chídào de",
        wordChips = listOf("真:Zhēn", "对不起:duìbuqǐ", "我:wǒ", "绝对:juéduì", "不是:búshì", "故意:gùyì", "迟到:chídào", "的:de"),
        correctAnswer = "真,对不起,我,绝对,不是,故意,迟到,的",
        illustrationRes = 0,
        audioToSpeak = "真对不起，我绝对不是故意迟到的。"
    ),

    Exercise(
        id = "u72_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 金融 展会 吸引 了 各地 宾客 。",
        targetPinyin = "Jīnnián de jīnróng zhǎnhuì xīyǐn le gèdì bīnkè .",
        targetTranslation = "Pameran keuangan tahun ini menarik tamu dari berbagai daerah.",
        correctAnswer = "Jīnnián de jīnróng zhǎnhuì xīyǐn le gèdì bīnkè .\n今年 的 金融 展会 吸引 了 各地 宾客 。",
        options = listOf(
            "Jīnnián de jīnróng zhǎnhuì xīyǐn le gèdì bīnkè .\n今年 的 金融 展会 吸引 了 各地 宾客 。",
            "Zuótiān de zúqiú bǐsài jiéshù de fēicháng shùnlì .\n昨天 的 足球 比赛 结束 得 非常 顺利 。",
            "Zhōumò de shèqū túshūguǎn kāifàng dào wǎnshang jiǔdiǎn .\n周末 的 社区 图书馆 开放 到 晚上 九点 。"
        ),
        audioToSpeak = "今年的金融展会吸引了各地宾客。"
    ),

    Exercise(
        id = "u72_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故意",
        targetPinyin = "gùyì",
        targetTranslation = "sengaja",
        correctAnswer = "sengaja",
        audioToSpeak = "故意",
        pictureOptions = listOf(
            PictureOption("u72_s1_p1_opt7_1", "sengaja", "", R.drawable.art_body_face, true),
            PictureOption("u72_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u72_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u72_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sengaja",
        sentenceWithBlank = "故意 (________)",
        targetHanzi = "故意",
        targetPinyin = "gùyì",
        correctAnswer = "guyi",
        keyboardKeys = listOf("g", "u", "y", "i", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "故意"
    ),

    Exercise(
        id = "u72_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik tidak sengaja memecahkan gelas, jangan terlalu marah padanya.",
        targetHanzi = "弟弟 不是 故意 打碎 杯子 的 别 生气",
        targetPinyin = "Dìdi búshì gùyì dǎsuì bēizi de bié shēngqì",
        wordChips = listOf("弟弟:Dìdi", "不是:búshì", "故意:gùyì", "打碎:dǎsuì", "杯子:bēizi", "的:de", "别:bié", "生气:shēngqì"),
        correctAnswer = "弟弟,不是,故意,打碎,杯子,的,别,生气",
        audioToSpeak = "弟弟不是故意打碎杯子的，别生气。"
    ),

    Exercise(
        id = "u72_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p1_m10_1", "各地", "gèdì", "berbagai tempat"),
            MatchPairItem("u72_s1_p1_m10_2", "故意", "gùyì", "sengaja"),
            MatchPairItem("u72_s1_p1_m10_3", "迟到", "chídào", "terlambat"),
            MatchPairItem("u72_s1_p1_m10_4", "全国", "quánguó", "seluruh negeri")
        )
    )
)

val bab72Stage1Part2Exercises = listOf(
    Exercise(
        id = "u72_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        targetTranslation = "transit / pindah kendaraan",
        correctAnswer = "transit / pindah kendaraan",
        audioToSpeak = "换乘",
        pictureOptions = listOf(
            PictureOption("u72_s1_p2_opt1_1", "transit / pindah kendaraan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u72_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u72_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u72_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untuk ke kantor cabang bank silakan transit jalur dua di stasiun depan.",
        targetHanzi = "去 银行 分行 请 在 前面 车站 换乘 二号线",
        targetPinyin = "Qù yínháng fēnháng qǐng zài qiánmiàn chēzhàn huànchéng èrhàoxiàn",
        wordChips = listOf("去:Qù", "银行:yínháng", "分行:fēnháng", "请:qǐng", "在:zài", "前面:qiánmiàn", "车站:chēzhàn", "换乘:huànchéng", "二号线:èrhàoxiàn"),
        correctAnswer = "去,银行,分行,请,在,前面,车站,换乘,二号线",
        audioToSpeak = "去银行分行请在前面车站换乘二号线。"
    ),

    Exercise(
        id = "u72_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p2_m3_1", "换乘", "huànchéng", "transit / pindah kendaraan"),
            MatchPairItem("u72_s1_p2_m3_2", "获取", "huòqǔ", "memperoleh / mendapatkan"),
            MatchPairItem("u72_s1_p2_m3_3", "信息", "xìnxī", "informasi"),
            MatchPairItem("u72_s1_p2_m3_4", "地铁", "dìtiě", "kereta bawah tanah")
        )
    ),

    Exercise(
        id = "u72_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transit / pindah kendaraan",
        sentenceWithBlank = "换乘 (________)",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        correctAnswer = "huancheng",
        keyboardKeys = listOf("h", "u", "a", "n", "c", "e", "g", "i", "o", "b", "d", "j"),
        audioToSpeak = "换乘"
    ),

    Exercise(
        id = "u72_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita dapat memperoleh informasi kurs terbaru melalui situs resmi bank.",
        targetHanzi = "我们 可以 通过 银行 官网 获取 最新 信息",
        targetPinyin = "Wǒmen kěyǐ tōngguò yínháng guānwǎng huòqǔ zuìxīn xìnxī",
        wordChips = listOf("我们:Wǒmen", "可以:kěyǐ", "通过:tōngguò", "银行:yínháng", "官网:guānwǎng", "获取:huòqǔ", "最新:zuìxīn", "信息:xìnxī"),
        correctAnswer = "我们,可以,通过,银行,官网,获取,最新,信息",
        illustrationRes = 0,
        audioToSpeak = "我们可以通过银行官网获取最新信息。"
    ),

    Exercise(
        id = "u72_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 这座 车站 地铁 换乘 机场 大巴 很 方便 。",
        targetPinyin = "Zài zhèzuò chēzhàn dìtiě huànchéng jīchǎng dàbā hěn fāngbiàn .",
        targetTranslation = "Transit dari kereta bawah tanah ke bus bandara di stasiun ini praktis.",
        correctAnswer = "Zài zhèzuò chēzhàn dìtiě huànchéng jīchǎng dàbā hěn fāngbiàn .\n在 这座 车站 地铁 换乘 机场 大巴 很 方便 。",
        options = listOf(
            "Zài zhèzuò chēzhàn dìtiě huànchéng jīchǎng dàbā hěn fāngbiàn .\n在 这座 车站 地铁 换乘 机场 大巴 很 方便 。",
            "Zài zhèjiā fànguǎn wǔcān pǐncháng dāngdì xiǎochī hěn shíhuì .\n在 这家 饭馆 午餐 品尝 当地 小吃 很 实惠 。",
            "Zài zhèsuǒ xuéxiào kèhòu cānjiā shètuán huódòng hěn yǒuqù .\n在 这所 学校 课后 参加 社团 活动 很 有趣 。"
        ),
        audioToSpeak = "在这座车站地铁换乘机场大巴很方便。"
    ),

    Exercise(
        id = "u72_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获取",
        targetPinyin = "huòqǔ",
        targetTranslation = "memperoleh / mendapatkan",
        correctAnswer = "memperoleh / mendapatkan",
        audioToSpeak = "获取",
        pictureOptions = listOf(
            PictureOption("u72_s1_p2_opt7_1", "memperoleh / mendapatkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u72_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u72_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u72_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u72_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh / mendapatkan",
        sentenceWithBlank = "获取 (________)",
        targetHanzi = "获取",
        targetPinyin = "huòqǔ",
        correctAnswer = "huoqu",
        keyboardKeys = listOf("h", "u", "o", "q", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "获取"
    ),

    Exercise(
        id = "u72_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan belajar giat mahasiswa dapat memperoleh lebih banyak pengetahuan.",
        targetHanzi = "通过 努力 学习 学生 能够 获取 更 多 知识",
        targetPinyin = "Tōngguò nǔlì xuéxí xuésheng nénggòu huòqǔ gèng duō zhīshi",
        wordChips = listOf("通过:Tōngguò", "努力:nǔlì", "学习:xuéxí", "学生:xuésheng", "能够:nénggòu", "获取:huòqǔ", "更:gèng", "多:duō", "知识:zhīshi"),
        correctAnswer = "通过,努力,学习,学生,能够,获取,更,多,知识",
        audioToSpeak = "通过努力学习，学生能够获取更多知识。"
    ),

    Exercise(
        id = "u72_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p2_m10_1", "各地", "gèdì", "berbagai tempat"),
            MatchPairItem("u72_s1_p2_m10_2", "故意", "gùyì", "sengaja"),
            MatchPairItem("u72_s1_p2_m10_3", "换乘", "huànchéng", "transit"),
            MatchPairItem("u72_s1_p2_m10_4", "获取", "huòqǔ", "memperoleh")
        )
    )
)
