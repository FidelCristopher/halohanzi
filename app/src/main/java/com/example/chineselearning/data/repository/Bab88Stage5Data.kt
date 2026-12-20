package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage5Part1Exercises = listOf(
    Exercise(
        id = "u88_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小吃",
        targetPinyin = "xiǎochī",
        targetTranslation = "jajanan / camilan",
        correctAnswer = "jajanan / camilan",
        audioToSpeak = "小吃",
        pictureOptions = listOf(
            PictureOption("u88_s5_p1_opt1_1", "jajanan / camilan", "", R.drawable.art_food_bread, true),
            PictureOption("u88_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u88_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u88_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u88_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pasar malam kota ini ada banyak sekali jajanan tradisional khas.",
        targetHanzi = "夜市 上 有 各种各样 的 传统 特色 小吃 。",
        targetPinyin = "Yèshì shàng yǒu gèzhǒnggèyàng de chuántǒng tèsè xiǎochī .",
        wordChips = listOf("夜市:Yèshì", "上:shàng", "有:yǒu", "各种各样:gèzhǒnggèyàng", "的:de", "传统:chuántǒng", "特色:tèsè", "小吃:xiǎochī", "。:."),
        correctAnswer = "夜市,上,有,各种各样,的,传统,特色,小吃,。",
        audioToSpeak = "夜市上有各种各样的传统特色小吃。"
    ),

    Exercise(
        id = "u88_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p1_m3_1", "小吃", "xiǎochī", "jajanan / camilan"),
            MatchPairItem("u88_s5_p1_m3_2", "盐", "yán", "garam"),
            MatchPairItem("u88_s5_p1_m3_3", "夜市", "yèshì", "pasar malam"),
            MatchPairItem("u88_s5_p1_m3_4", "调味", "tiáowèi", "membumbui")
        )
    ),

    Exercise(
        id = "u88_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jajanan / camilan",
        sentenceWithBlank = "小吃 (________)",
        targetHanzi = "小吃",
        targetPinyin = "xiǎochī",
        correctAnswer = "xiaochi",
        keyboardKeys = listOf("x", "i", "a", "o", "c", "h", "e", "u", "n", "g", "b", "d"),
        audioToSpeak = "小吃"
    ),

    Exercise(
        id = "u88_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat memasak sup, tambahkan sedikit garam saja agar tetap sehat.",
        targetHanzi = "做 汤 时 放 一点点 盐 就 够 了 。",
        targetPinyin = "Zuò tāng shí fàng yìdiǎndiǎn yán jiù gòu le .",
        wordChips = listOf("做:Zuò", "汤:tāng", "时:shí", "放:fàng", "一点点:yìdiǎndiǎn", "盐:yán", "就:jiù", "够:gòu", "了:le", "。:."),
        correctAnswer = "做,汤,时,放,一点点,盐,就,够,了,。",
        illustrationRes = 0,
        audioToSpeak = "做汤时放一点点盐就够了。"
    ),

    Exercise(
        id = "u88_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 城市 都 有 自己 独特 的 地方 小吃 文化 。",
        targetPinyin = "Měigè chéngshì dōu yǒu zìjǐ dútè de dìfāng xiǎochī wénhuà .",
        targetTranslation = "Setiap kota memiliki budaya jajanan khas daerahnya yang unik.",
        correctAnswer = "Měigè chéngshì dōu yǒu zìjǐ dútè de dìfāng xiǎochī wénhuà .\n每个 城市 都 有 自己 独特 的 地方 小吃 文化 。",
        options = listOf(
            "Měigè chéngshì dōu yǒu zìjǐ dútè de dìfāng xiǎochī wénhuà .\n每个 城市 都 有 自己 独特 的 地方 小吃 文化 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "每个城市都有自己独特的地方小吃文化。"
    ),

    Exercise(
        id = "u88_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盐",
        targetPinyin = "yán",
        targetTranslation = "garam",
        correctAnswer = "garam",
        audioToSpeak = "盐",
        pictureOptions = listOf(
            PictureOption("u88_s5_p1_opt7_1", "garam", "", R.drawable.art_food_rice, true),
            PictureOption("u88_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u88_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u88_s5_p1_opt7_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u88_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garam",
        sentenceWithBlank = "盐 (________)",
        targetHanzi = "盐",
        targetPinyin = "yán",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "盐"
    ),

    Exercise(
        id = "u88_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Garam di dapur sudah habis, ayo beli sebungkus di supermarket.",
        targetHanzi = "厨房 里 的 盐 用完 了 ， 去 超市 买 一 袋 吧 。",
        targetPinyin = "Chúfáng lǐ de yán yòngwán le , qù chāoshì mǎi yí dài ba .",
        wordChips = listOf("厨房:Chúfáng", "里:lǐ", "的:de", "盐:yán", "用完:yòngwán", "了:le", "，:,", "去:qù", "超市:chāoshì", "买:mǎi", "一:yí", "袋:dài", "吧:ba", "。:."),
        correctAnswer = "厨房,里,的,盐,用完,了,，,去,超市,买,一,袋,吧,。",
        audioToSpeak = "厨房里的盐用完了，去超市买一袋吧。"
    ),

    Exercise(
        id = "u88_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p1_m10_1", "小吃", "xiǎochī", "jajanan khas"),
            MatchPairItem("u88_s5_p1_m10_2", "盐", "yán", "garam dapur"),
            MatchPairItem("u88_s5_p1_m10_3", "袋", "dài", "bungkus / kantong"),
            MatchPairItem("u88_s5_p1_m10_4", "用完", "yòngwán", "habis dipakai")
        )
    )
)

val bab88Stage5Part2Exercises = listOf(
    Exercise(
        id = "u88_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油",
        targetPinyin = "yóu",
        targetTranslation = "minyak goreng",
        correctAnswer = "minyak goreng",
        audioToSpeak = "油",
        pictureOptions = listOf(
            PictureOption("u88_s5_p2_opt1_1", "minyak goreng", "", R.drawable.art_food_water, true),
            PictureOption("u88_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u88_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u88_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u88_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menumis sayur gunakan lebih sedikit minyak dan garam agar lebih sehat.",
        targetHanzi = "炒菜 时 少 放 油 和 盐 对 身体 更 健康 。",
        targetPinyin = "Chǎocài shí shǎo fàng yóu hé yán duì shēntǐ gèng jiànkāng .",
        wordChips = listOf("炒菜:Chǎocài", "时:shí", "少:shǎo", "放:fàng", "油:yóu", "和:hé", "盐:yán", "对:duì", "身体:shēntǐ", "更:gèng", "健康:jiànkāng", "。:."),
        correctAnswer = "炒菜,时,少,放,油,和,盐,对,身体,更,健康,。",
        audioToSpeak = "炒菜时少放油和盐对身体更健康。"
    ),

    Exercise(
        id = "u88_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p2_m3_1", "油", "yóu", "minyak / lemak"),
            MatchPairItem("u88_s5_p2_m3_2", "中餐", "zhōngcān", "masakan Tionghoa"),
            MatchPairItem("u88_s5_p2_m3_3", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u88_s5_p2_m3_4", "忌口", "jìkǒu", "pantangan makan")
        )
    ),

    Exercise(
        id = "u88_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minyak",
        sentenceWithBlank = "油 (________)",
        targetHanzi = "油",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "油"
    ),

    Exercise(
        id = "u88_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan Tionghoa sangat mengutamakan warna, aroma, dan cita rasa hidangan.",
        targetHanzi = "中餐 非常 讲究 菜肴 的 色 香 味 。",
        targetPinyin = "Zhōngcān fēicháng jiǎngjiu càiyáo de sè xiāng wèi .",
        wordChips = listOf("中餐:Zhōngcān", "非常:fēicháng", "讲究:jiǎngjiu", "菜肴:càiyáo", "的:de", "色:sè", "香:xiāng", "味:wèi", "。:."),
        correctAnswer = "中餐,非常,讲究,菜肴,的,色,香,味,。",
        illustrationRes = 0,
        audioToSpeak = "中餐非常讲究菜肴的色香味。"
    ),

    Exercise(
        id = "u88_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 各位 有 什么 忌口 吗 ？ 我们 点 几 道 中餐 。",
        targetPinyin = "Qǐngwèn gèwèi yǒu shénme jìkǒu ma ? Wǒmen diǎn jǐ dào zhōngcān .",
        targetTranslation = "Permisi apakah ada pantangan makan? Mari kita pesan beberapa hidangan Tionghoa.",
        correctAnswer = "Qǐngwèn gèwèi yǒu shénme jìkǒu ma ? Wǒmen diǎn jǐ dào zhōngcān .\n请问 各位 有 什么 忌口 吗 ？ 我们 点 几 道 中餐 。",
        options = listOf(
            "Qǐngwèn gèwèi yǒu shénme jìkǒu ma ? Wǒmen diǎn jǐ dào zhōngcān .\n请问 各位 有 什么 忌口 吗 ？ 我们 点 几 道 中餐 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "请问各位有什么忌口吗？我们点几道中餐。"
    ),

    Exercise(
        id = "u88_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        targetTranslation = "masakan Tionghoa",
        correctAnswer = "masakan Tionghoa",
        audioToSpeak = "中餐",
        pictureOptions = listOf(
            PictureOption("u88_s5_p2_opt7_1", "masakan Tionghoa", "", R.drawable.art_food_noodles, true),
            PictureOption("u88_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u88_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u88_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u88_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masakan Tionghoa",
        sentenceWithBlank = "中餐 (________)",
        targetHanzi = "中餐",
        targetPinyin = "zhōngcān",
        correctAnswer = "zhongcan",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "c", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "中餐"
    ),

    Exercise(
        id = "u88_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawan asing itu sudah sangat mahir memakai sumpit menikmati masakan Tionghoa.",
        targetHanzi = "那位 朋友 已经 熟练 用 一 双 筷子 吃 中餐 。",
        targetPinyin = "Nàwèi péngyou yǐjīng shúliàn yòng yì shuāng kuàizi chī zhōngcān .",
        wordChips = listOf("那位:Nàwèi", "朋友:péngyou", "已经:yǐjīng", "熟练:shúliàn", "用:yòng", "一:yì", "双:shuāng", "筷子:kuàizi", "吃:chī", "中餐:zhōngcān", "。:."),
        correctAnswer = "那位,朋友,已经,熟练,用,一,双,筷子,吃,中餐,。",
        audioToSpeak = "那位朋友已经熟练用一双筷子吃中餐。"
    ),

    Exercise(
        id = "u88_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s5_p2_m10_1", "油", "yóu", "minyak masak"),
            MatchPairItem("u88_s5_p2_m10_2", "中餐", "zhōngcān", "kuliner Tionghoa"),
            MatchPairItem("u88_s5_p2_m10_3", "双", "shuāng", "sepasang (sumpit)"),
            MatchPairItem("u88_s5_p2_m10_4", "讲究", "jiǎngjiu", "mengutamakan")
        )
    )
)
