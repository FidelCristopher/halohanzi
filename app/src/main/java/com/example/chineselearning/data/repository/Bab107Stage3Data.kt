package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 107 (NEW HSK 5) - STAGE 3: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage3Part1Exercises = listOf(
    Exercise(
        id = "u107_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐观",
        targetPinyin = "lèguān",
        targetTranslation = "optimis / ceria",
        correctAnswer = "optimis / ceria",
        audioToSpeak = "乐观",
        pictureOptions = listOf(
            PictureOption("u107_s3_p1_o1_1", "optimis / ceria", "", R.drawable.art_sun_morning, true),
            PictureOption("u107_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u107_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u107_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u107_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menghadapi kesulitan, ia selalu menjaga sikap optimis.",
        targetHanzi = "遇到 困难 时 他 总是 保持 乐观 心态",
        targetPinyin = "Yùdào kùnnan shí tā zǒngshì bǎochí lèguān xīntài",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "时:shí", "他:tā", "总是:zǒngshì", "保持:bǎochí", "乐观:lèguān", "心态:xīntài"),
        correctAnswer = "遇到,困难,时,他,总是,保持,乐观,心态",
        audioToSpeak = "遇到困难时，他总是保持乐观的心态。"
    ),

    Exercise(
        id = "u107_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p1_m1_1", "乐观", "lèguān", "optimis"),
            MatchPairItem("u107_s3_p1_m1_2", "流感", "liúgǎn", "flu / influenza"),
            MatchPairItem("u107_s3_p1_m1_3", "心态", "xīntài", "sikap mental"),
            MatchPairItem("u107_s3_p1_m1_4", "预防", "yùfáng", "mencegah")
        )
    ),

    Exercise(
        id = "u107_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "optimis",
        sentenceWithBlank = "乐观 (________)",
        targetHanzi = "乐观",
        targetPinyin = "lèguān",
        correctAnswer = "leguan",
        keyboardKeys = listOf("l", "e", "g", "u", "a", "n", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "乐观"
    ),

    Exercise(
        id = "u107_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin harus rajin cuci tangan untuk mencegah flu.",
        targetHanzi = "冬天 要 勤 洗手 注意 预防 流感",
        targetPinyin = "Dōngtiān yào qín xǐshǒu zhùyì yùfáng liúgǎn",
        wordChips = listOf("冬天:Dōngtiān", "要:yào", "勤:qín", "洗手:xǐshǒu", "注意:zhùyì", "预防:yùfáng", "流感:liúgǎn"),
        correctAnswer = "冬天,要,勤,洗手,注意,预防,流感",
        illustrationRes = 0,
        audioToSpeak = "冬天要勤洗手，注意预防流感。"
    ),

    Exercise(
        id = "u107_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 流感 多发 大家 要 注意 保暖",
        targetPinyin = "Zuìjìn liúgǎn duōfā dàjiā yào zhùyì bǎonuǎn",
        targetTranslation = "Baru-baru ini banyak orang terserang flu, ingat pakai pakaian hangat.",
        correctAnswer = "Zuìjìn liúgǎn duōfā dàjiā yào zhùyì bǎonuǎn\n最近 流感 多发 大家 要 注意 保暖",
        options = listOf(
            "Zuìjìn liúgǎn duōfā dàjiā yào zhùyì bǎonuǎn\n最近 流感 多发 大家 要 注意 保暖",
            "Zuìjìn tiānqì qínglǎng dàjiā zhǔnbèi qù jiāoyóu\n最近 天气 晴朗 大家 准备 去 郊游",
            "Míngtiān xiàwǔ yīnyuèhuì jiāng zài lǐtáng jǔxíng\n明天 下午 音乐会 将 在 礼堂 举行"
        ),
        audioToSpeak = "最近流感多发，大家要注意保暖。"
    ),

    Exercise(
        id = "u107_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流感",
        targetPinyin = "liúgǎn",
        targetTranslation = "flu / influenza",
        correctAnswer = "flu / influenza",
        audioToSpeak = "流感",
        pictureOptions = listOf(
            PictureOption("u107_s3_p1_o7_1", "flu / influenza", "", R.drawable.art_med_headache, true),
            PictureOption("u107_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u107_s3_p1_o7_3", "lari pagi", "", R.drawable.art_sport_running, false),
            PictureOption("u107_s3_p1_o7_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u107_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "flu / influenza",
        sentenceWithBlank = "流感 (________)",
        targetHanzi = "流感",
        targetPinyin = "liúgǎn",
        correctAnswer = "liugan",
        keyboardKeys = listOf("l", "i", "u", "g", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "流感"
    ),

    Exercise(
        id = "u107_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek adalah sosok yang sangat optimis dan terbuka.",
        targetHanzi = "爷爷 是 一 位 非常 乐观 开朗 的 老人",
        targetPinyin = "Yéye shì yí wèi fēicháng lèguān kāilǎng de lǎorén",
        wordChips = listOf("爷爷:Yéye", "是:shì", "一:yí", "位:wèi", "非常:fēicháng", "乐观:lèguān", "开朗:kāilǎng", "的:de", "老人:lǎorén"),
        correctAnswer = "爷爷,是,一,位,非常,乐观,开朗,的,老人",
        audioToSpeak = "爷爷是一位非常乐观开朗的老人。"
    ),

    Exercise(
        id = "u107_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p1_m2_1", "乐观", "lèguān", "berpikiran positif"),
            MatchPairItem("u107_s3_p1_m2_2", "流感", "liúgǎn", "influenza"),
            MatchPairItem("u107_s3_p1_m2_3", "保暖", "bǎonuǎn", "menjaga hangat"),
            MatchPairItem("u107_s3_p1_m2_4", "开朗", "kāilǎng", "ceria terbuka")
        )
    )
)

val bab107Stage3Part2Exercises = listOf(
    Exercise(
        id = "u107_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敏感",
        targetPinyin = "mǐngǎn",
        targetTranslation = "peka / sensitif",
        correctAnswer = "peka / sensitif",
        audioToSpeak = "敏感",
        pictureOptions = listOf(
            PictureOption("u107_s3_p2_o1_1", "peka / sensitif", "", R.drawable.art_body_ear, true),
            PictureOption("u107_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u107_s3_p2_o1_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u107_s3_p2_o1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u107_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kulitnya cukup sensitif terhadap perubahan suhu dingin.",
        targetHanzi = "她 的 皮肤 对 寒冷 变化 比较 敏感",
        targetPinyin = "Tā de pīfū duì hánlěng biànhuà bǐjiào mǐngǎn",
        wordChips = listOf("她:Tā", "的:de", "皮肤:pīfū", "对:duì", "寒冷:hánlěng", "变化:biànhuà", "比较:bǐjiào", "敏感:mǐngǎn"),
        correctAnswer = "她,的,皮肤,对,寒冷,变化,比较,敏感",
        audioToSpeak = "她的皮肤对寒冷变化比较敏感。"
    ),

    Exercise(
        id = "u107_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p2_m1_1", "敏感", "mǐngǎn", "peka / sensitif"),
            MatchPairItem("u107_s3_p2_m1_2", "骗", "piàn", "menipu"),
            MatchPairItem("u107_s3_p2_m1_3", "诚实", "chéngshí", "jujur"),
            MatchPairItem("u107_s3_p2_m1_4", "皮肤", "pīfū", "kulit")
        )
    ),

    Exercise(
        id = "u107_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peka / sensitif",
        sentenceWithBlank = "敏感 (________)",
        targetHanzi = "敏感",
        targetPinyin = "mǐngǎn",
        correctAnswer = "mingan",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "敏感"
    ),

    Exercise(
        id = "u107_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang jujur tidak akan pernah menipu sahabatnya sendiri.",
        targetHanzi = "诚实 的 人 永远 不会 骗 自己 的 朋友",
        targetPinyin = "Chéngshí de rén yǒngyuǎn búhuì piàn zìjǐ de péngyou",
        wordChips = listOf("诚实:Chéngshí", "的:de", "人:rén", "永远:yǒngyuǎn", "不会:búhuì", "骗:piàn", "自己:zìjǐ", "的:de", "朋友:péngyou"),
        correctAnswer = "诚实,的,人,永远,不会,骗,自己,的,朋友",
        illustrationRes = 0,
        audioToSpeak = "诚实的人永远不会骗自己的朋友。"
    ),

    Exercise(
        id = "u107_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网上 购物 时 要 小心 不要 被 骗",
        targetPinyin = "Wǎngshàng gòuwù shí yào xiǎoxīn búyào bèi piàn",
        targetTranslation = "Saat berbelanja daring, kita harus waspada agar tidak tertipu.",
        correctAnswer = "Wǎngshàng gòuwù shí yào xiǎoxīn búyào bèi piàn\n网上 购物 时 要 小心 不要 被 骗",
        options = listOf(
            "Wǎngshàng gòuwù shí yào xiǎoxīn búyào bèi piàn\n网上 购物 时 要 小心 不要 被 骗",
            "Wǎngshàng xuéxí shí kěyǐ suíshí fùxí shēngcí\n网上 学习 时 可以 随时 复习 生词",
            "Zhōumò dàjiā zài gōngyuán lǐ yìqǐ pāi zhàopiàn\n周末 大家 在 公园 里 一起 拍 照片"
        ),
        audioToSpeak = "网上购物时要小心，不要被骗。"
    ),

    Exercise(
        id = "u107_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        targetTranslation = "menipu / keliru",
        correctAnswer = "menipu / keliru",
        audioToSpeak = "骗",
        pictureOptions = listOf(
            PictureOption("u107_s3_p2_o7_1", "menipu / keliru", "", R.drawable.art_mod_wrong, true),
            PictureOption("u107_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u107_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s3_p2_o7_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u107_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menipu",
        sentenceWithBlank = "骗 (________)",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "骗"
    ),

    Exercise(
        id = "u107_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musisi itu sangat peka terhadap nada dan irama.",
        targetHanzi = "这位 音乐家 对 声音 节奏 十分 敏感",
        targetPinyin = "Zhèwèi yīnyuèjiā duì shēngyīn jiézòu shífēn mǐngǎn",
        wordChips = listOf("这位:Zhèwèi", "音乐家:yīnyuèjiā", "对:duì", "声音:shēngyīn", "节奏:jiézòu", "十分:shífēn", "敏感:mǐngǎn"),
        correctAnswer = "这位,音乐家,对,声音,节奏,十分,敏感",
        audioToSpeak = "这位音乐家对声音节奏十分敏感。"
    ),

    Exercise(
        id = "u107_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s3_p2_m2_1", "乐观", "lèguān", "optimis"),
            MatchPairItem("u107_s3_p2_m2_2", "流感", "liúgǎn", "flu"),
            MatchPairItem("u107_s3_p2_m2_3", "敏感", "mǐngǎn", "peka / sensitif"),
            MatchPairItem("u107_s3_p2_m2_4", "骗", "piàn", "menipu")
        )
    )
)
