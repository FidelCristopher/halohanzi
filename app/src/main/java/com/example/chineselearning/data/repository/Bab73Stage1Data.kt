package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE 1
// =========================================================================

val bab73Stage1Part1Exercises = listOf(
    Exercise(
        id = "u73_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼干",
        targetPinyin = "bǐnggān",
        targetTranslation = "biskuit",
        correctAnswer = "biskuit",
        audioToSpeak = "饼干",
        pictureOptions = listOf(
            PictureOption("u73_s1_p1_opt1_1", "biskuit", "", R.drawable.art_food_bread, true),
            PictureOption("u73_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u73_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u73_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u73_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biskuit rendah gula buatan perusahaan ini sangat diminati di pasar.",
        targetHanzi = "这家 公司 生产 的 低糖 饼干 很 受 市场 欢迎",
        targetPinyin = "Zhèjiā gōngsī shēngchǎn de dītáng bǐnggān hěn shòu shìchǎng huānyíng",
        wordChips = listOf("这家:Zhèjiā", "公司:gōngsī", "生产:shēngchǎn", "的:de", "低糖:dītáng", "饼干:bǐnggān", "很:hěn", "受:shòu", "市场:shìchǎng", "欢迎:huānyíng"),
        correctAnswer = "这家,公司,生产,的,低糖,饼干,很,受,市场,欢迎",
        audioToSpeak = "这家公司生产的低糖饼干很受市场欢迎。"
    ),

    Exercise(
        id = "u73_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p1_m3_1", "饼干", "bǐnggān", "biskuit"),
            MatchPairItem("u73_s1_p1_m3_2", "操场", "cāochǎng", "lapangan olahraga"),
            MatchPairItem("u73_s1_p1_m3_3", "生产", "shēngchǎn", "memproduksi"),
            MatchPairItem("u73_s1_p1_m3_4", "跑步", "pǎobù", "berlari")
        )
    ),

    Exercise(
        id = "u73_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biskuit / kue kering",
        sentenceWithBlank = "饼干 (________)",
        targetHanzi = "饼干",
        targetPinyin = "bǐnggān",
        correctAnswer = "binggan",
        keyboardKeys = listOf("b", "i", "n", "g", "a", "e", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "饼干"
    ),

    Exercise(
        id = "u73_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi banyak siswa berlari berolahraga di lapangan sekolah.",
        targetHanzi = "每天 早晨 许多 学生 在 学校 操场 上 跑步",
        targetPinyin = "Měitiān zǎochen xǔduō xuésheng zài xuéxiào cāochǎng shang pǎobù",
        wordChips = listOf("每天:Měitiān", "早晨:zǎochen", "许多:xǔduō", "学生:xuésheng", "在:zài", "学校:xuéxiào", "操场:cāochǎng", "上:shang", "跑步:pǎobù"),
        correctAnswer = "每天,早晨,许多,学生,在,学校,操场,上,跑步",
        illustrationRes = 0,
        audioToSpeak = "每天早晨许多学生在学校操场上跑步。"
    ),

    Exercise(
        id = "u73_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 新 品牌 饼干 的 包装 设计 很 精美 。",
        targetPinyin = "Zhèkuǎn xīn pǐnpái bǐnggān de bāozhuāng shèjì hěn jīngměi .",
        targetTranslation = "Kemasan biskuit merek baru ini dirancang sangat menarik dan rapi.",
        correctAnswer = "Zhèkuǎn xīn pǐnpái bǐnggān de bāozhuāng shèjì hěn jīngměi .\n这款 新 品牌 饼干 的 包装 设计 很 精美 。",
        options = listOf(
            "Zhèkuǎn xīn pǐnpái bǐnggān de bāozhuāng shèjì hěn jīngměi .\n这款 新 品牌 饼干 的 包装 设计 很 精美 。",
            "Zhèzuò lǎo gōngyuán húbiān de liǔshù fēngjǐng hěn mírén .\n这座 老 公园 湖边 的 柳树 风景 很 迷人 。",
            "Zhètàng zǎo bāncì dìtiě de chéngkè shùliàng hěn pángdà .\n这趟 早 班次 地铁 的 乘客 数量 很 庞大 。"
        ),
        audioToSpeak = "这款新品牌饼干的包装设计很精美。"
    ),

    Exercise(
        id = "u73_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操场",
        targetPinyin = "cāochǎng",
        targetTranslation = "lapangan olahraga",
        correctAnswer = "lapangan olahraga",
        audioToSpeak = "操场",
        pictureOptions = listOf(
            PictureOption("u73_s1_p1_opt7_1", "lapangan olahraga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u73_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u73_s1_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u73_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapangan olahraga",
        sentenceWithBlank = "操场 (________)",
        targetHanzi = "操场",
        targetPinyin = "cāochǎng",
        correctAnswer = "caochang",
        keyboardKeys = listOf("c", "a", "o", "h", "n", "g", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "操场"
    ),

    Exercise(
        id = "u73_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore ini pekan olahraga kampus dibuka di lapangan utama.",
        targetHanzi = "今天 下午 校园 运动会 在 大 操场 举行",
        targetPinyin = "Jīntiān xiàwǔ xiàoyuán yùndònghuì zài dà cāochǎng jǔxíng",
        wordChips = listOf("今天:Jīntiān", "下午:xiàwǔ", "校园:xiàoyuán", "运动会:yùndònghuì", "在:zài", "大:dà", "操场:cāochǎng", "举行:jǔxíng"),
        correctAnswer = "今天,下午,校园,运动会,在,大,操场,举行",
        audioToSpeak = "今天下午校园运动会在大操场举行。"
    ),

    Exercise(
        id = "u73_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p1_m10_1", "饼干", "bǐnggān", "biskuit"),
            MatchPairItem("u73_s1_p1_m10_2", "操场", "cāochǎng", "lapangan olahraga"),
            MatchPairItem("u73_s1_p1_m10_3", "品牌", "pǐnpái", "merek"),
            MatchPairItem("u73_s1_p1_m10_4", "包装", "bāozhuāng", "kemasan")
        )
    )
)

val bab73Stage1Part2Exercises = listOf(
    Exercise(
        id = "u73_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低于",
        targetPinyin = "dīyú",
        targetTranslation = "lebih rendah dari",
        correctAnswer = "lebih rendah dari",
        audioToSpeak = "低于",
        pictureOptions = listOf(
            PictureOption("u73_s1_p2_opt1_1", "lebih rendah dari", "", R.drawable.art_pos_down, true),
            PictureOption("u73_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u73_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u73_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u73_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga jual produk ini jauh lebih rendah dari rata-rata pasar.",
        targetHanzi = "这款 商品 的 售价 明显 低于 市场 平均 价",
        targetPinyin = "Zhèkuǎn shāngpǐn de shòujià míngxiǎn dīyú shìchǎng píngjūn jià",
        wordChips = listOf("这款:Zhèkuǎn", "商品:shāngpǐn", "的:de", "售价:shòujià", "明显:míngxiǎn", "低于:dīyú", "市场:shìchǎng", "平均:píngjūn", "价:jià"),
        correctAnswer = "这款,商品,的,售价,明显,低于,市场,平均,价",
        audioToSpeak = "这款商品的售价明显低于市场平均价。"
    ),

    Exercise(
        id = "u73_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p2_m3_1", "低于", "dīyú", "lebih rendah dari"),
            MatchPairItem("u73_s1_p2_m3_2", "点头", "diǎntóu", "mengangguk"),
            MatchPairItem("u73_s1_p2_m3_3", "同意", "tóngyì", "setuju"),
            MatchPairItem("u73_s1_p2_m3_4", "平均", "píngjūn", "rata-rata")
        )
    ),

    Exercise(
        id = "u73_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih rendah dari",
        sentenceWithBlank = "低于 (________)",
        targetHanzi = "低于",
        targetPinyin = "dīyú",
        correctAnswer = "diyu",
        keyboardKeys = listOf("d", "i", "y", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "低于"
    ),

    Exercise(
        id = "u73_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar usulan pemasaran tersebut, manajer tersenyum sambil mengangguk setuju.",
        targetHanzi = "听完 营销 方案 后 经理 微笑 着 点头 表示 同意",
        targetPinyin = "Tīngwán yíngxiāo fāng'àn hòu jīnglǐ wēixiào zhe diǎntóu biǎoshì tóngyì",
        wordChips = listOf("听完:Tīngwán", "营销:yíngxiāo", "方案:fāng'àn", "后:hòu", "经理:jīnglǐ", "微笑:wēixiào", "着:zhe", "点头:diǎntóu", "表示:biǎoshì", "同意:tóngyì"),
        correctAnswer = "听完,营销,方案,后,经理,微笑,着,点头,表示,同意",
        illustrationRes = 0,
        audioToSpeak = "听完营销方案后，经理微笑着点头表示同意。"
    ),

    Exercise(
        id = "u73_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 夜间 的 气温 预计 低于 零度 。",
        targetPinyin = "Jīntiān yèjiān de qìwēn yùjì dīyú língdù .",
        targetTranslation = "Suhu dingin malam ini diperkirakan turun di bawah nol derajat.",
        correctAnswer = "Jīntiān yèjiān de qìwēn yùjì dīyú língdù .\n今天 夜间 的 气温 预计 低于 零度 。",
        options = listOf(
            "Jīntiān yèjiān de qìwēn yùjì dīyú língdù .\n今天 夜间 的 气温 预计 低于 零度 。",
            "Míngtiān shàngwǔ de hángbān zhǔnshí jiàngluò shǒudū .\n明天 上午 的 航班 准时 降落 首都 。",
            "Zhōumò gōngyuán de huāduǒ shèngkāi fēicháng xiānyàn .\n周末 公园 的 花朵 盛开 非常 鲜艳 。"
        ),
        audioToSpeak = "今天夜间的气温预计低于零度。"
    ),

    Exercise(
        id = "u73_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点头",
        targetPinyin = "diǎntóu",
        targetTranslation = "mengangguk",
        correctAnswer = "mengangguk",
        audioToSpeak = "点头",
        pictureOptions = listOf(
            PictureOption("u73_s1_p2_opt7_1", "mengangguk", "", R.drawable.art_body_face, true),
            PictureOption("u73_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u73_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u73_s1_p2_opt7_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u73_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangguk",
        sentenceWithBlank = "点头 (________)",
        targetHanzi = "点头",
        targetPinyin = "diǎntóu",
        correctAnswer = "diantou",
        keyboardKeys = listOf("d", "i", "a", "n", "t", "o", "u", "e", "b", "g", "h", "j"),
        audioToSpeak = "点头"
    ),

    Exercise(
        id = "u73_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bertemu rekan di lorong dia selalu mengangguk menyapa ramah.",
        targetHanzi = "在 走廊 遇见 同事 时 她 总是 礼貌 点头 问好",
        targetPinyin = "Zài zǒuláng yùjiàn tóngshì shí tā zǒngshì lǐmào diǎntóu wènhǎo",
        wordChips = listOf("在:Zài", "走廊:zǒuláng", "遇见:yùjiàn", "同事:tóngshì", "时:shí", "她:tā", "总是:zǒngshì", "礼貌:lǐmào", "点头:diǎntóu", "问好:wènhǎo"),
        correctAnswer = "在,走廊,遇见,同事,时,她,总是,礼貌,点头,问好",
        audioToSpeak = "在走廊遇见同事时她总是礼貌点头问好。"
    ),

    Exercise(
        id = "u73_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s1_p2_m10_1", "饼干", "bǐnggān", "biskuit"),
            MatchPairItem("u73_s1_p2_m10_2", "操场", "cāochǎng", "lapangan"),
            MatchPairItem("u73_s1_p2_m10_3", "低于", "dīyú", "lebih rendah dari"),
            MatchPairItem("u73_s1_p2_m10_4", "点头", "diǎntóu", "mengangguk")
        )
    )
)
