package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE 1
// =========================================================================

val bab80Stage1Part1Exercises = listOf(
    Exercise(
        id = "u80_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂",
        targetPinyin = "chǎng",
        targetTranslation = "pabrik / instalasi",
        correctAnswer = "pabrik / instalasi",
        audioToSpeak = "厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p1_opt1_1", "pabrik / instalasi", "", R.drawable.art_work_office, true),
            PictureOption("u80_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u80_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u80_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u80_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembangkit listrik tenaga angin di pinggir kota memasok listrik bersih.",
        targetHanzi = "郊区 这座 发电 厂 为 城市 提供 清洁 电力",
        targetPinyin = "Jiāoqū zhèzuò fādiàn chǎng wèi chéngshì tígōng qīngjié diànlì",
        wordChips = listOf("郊区:Jiāoqū", "这座:zhèzuò", "发电:fādiàn", "厂:chǎng", "为:wèi", "城市:chéngshì", "提供:tígōng", "清洁:qīngjié", "电力:diànlì"),
        correctAnswer = "郊区,这座,发电,厂,为,城市,提供,清洁,电力",
        audioToSpeak = "郊区这座发电厂为城市提供清洁电力。"
    ),

    Exercise(
        id = "u80_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p1_m3_1", "厂", "chǎng", "pabrik / instalasi"),
            MatchPairItem("u80_s1_p1_m3_2", "底下", "dǐxia", "di bawah"),
            MatchPairItem("u80_s1_p1_m3_3", "电力", "diànlì", "tenaga listrik"),
            MatchPairItem("u80_s1_p1_m3_4", "安全", "ānquán", "keselamatan")
        )
    ),

    Exercise(
        id = "u80_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pabrik / instalasi",
        sentenceWithBlank = "厂 (________)",
        targetHanzi = "厂",
        targetPinyin = "chǎng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "厂"
    ),

    Exercise(
        id = "u80_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di bawah jembatan besar ini terdapat jalur pejalan kaki dan sungai.",
        targetHanzi = "这座 大桥 底下 是 河道 和 步行 绿道",
        targetPinyin = "Zhèzuò dàqiáo dǐxia shì hédào hé bùxíng lǜdào",
        wordChips = listOf("这座:Zhèzuò", "大桥:dàqiáo", "底下:dǐxia", "是:shì", "河道:hédào", "和:hé", "步行:bùxíng", "绿道:lǜdào"),
        correctAnswer = "这座,大桥,底下,是,河道,和,步行,绿道",
        illustrationRes = 0,
        audioToSpeak = "这座大桥底下是河道和步行绿道。"
    ),

    Exercise(
        id = "u80_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "掉落 的 工具 原来 就 在 工作台 底下 。",
        targetPinyin = "Diàoluò de gōngjù yuánlái jiù zài gōngzuòtái dǐxia .",
        targetTranslation = "Kunci pas yang jatuh ternyata berada di bawah meja kerja.",
        correctAnswer = "Diàoluò de gōngjù yuánlái jiù zài gōngzuòtái dǐxia .\n掉落 的 工具 原来 就 在 工作台 底下 。",
        options = listOf(
            "Diàoluò de gōngjù yuánlái jiù zài gōngzuòtái dǐxia .\n掉落 的 工具 原来 就 在 工作台 底下 。",
            "Xīnxiān de shuǐguǒ yǐjīng fàngjìn chúfáng bīngxiāng lǐmiàn .\n新鲜 的 水果 已经 放进 厨房 冰箱 里面 。",
            "Jīntiān de bàozhǐ zhěngqí bǎizài kètīng chájī shàngmian .\n今天 的 报纸 整齐 摆在 客厅 茶几 上面 。"
        ),
        audioToSpeak = "掉落的工具原来就在工作台底下。"
    ),

    Exercise(
        id = "u80_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "底下",
        targetPinyin = "dǐxia",
        targetTranslation = "di bawah",
        correctAnswer = "di bawah",
        audioToSpeak = "底下",
        pictureOptions = listOf(
            PictureOption("u80_s1_p1_opt7_1", "di bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u80_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u80_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u80_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u80_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah",
        sentenceWithBlank = "底下 (________)",
        targetHanzi = "底下",
        targetPinyin = "dǐxia",
        correctAnswer = "dixia",
        keyboardKeys = listOf("d", "i", "x", "a", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "底下"
    ),

    Exercise(
        id = "u80_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pekerja beristirahat sejenak di bawah naungan pohon rindang.",
        targetHanzi = "工人们 在 大树 底下 乘凉 休息 一会儿",
        targetPinyin = "Gōngrénmen zài dàshù dǐxia chéngliáng xiūxi yíhuìr",
        wordChips = listOf("工人们:Gōngrénmen", "在:zài", "大树:dàshù", "底下:dǐxia", "乘凉:chéngliáng", "休息:xiūxi", "一会儿:yíhuìr"),
        correctAnswer = "工人们,在,大树,底下,乘凉,休息,一会儿",
        audioToSpeak = "工人们在大树底下乘凉休息一会儿。"
    ),

    Exercise(
        id = "u80_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p1_m10_1", "厂", "chǎng", "pabrik / instalasi"),
            MatchPairItem("u80_s1_p1_m10_2", "底下", "dǐxia", "di bawah"),
            MatchPairItem("u80_s1_p1_m10_3", "工具", "gōngjù", "perkakas / alat"),
            MatchPairItem("u80_s1_p1_m10_4", "绿道", "lǜdào", "jalur hijau")
        )
    )
)

val bab80Stage1Part2Exercises = listOf(
    Exercise(
        id = "u80_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高于",
        targetPinyin = "gāoyú",
        targetTranslation = "lebih tinggi dari",
        correctAnswer = "lebih tinggi dari",
        audioToSpeak = "高于",
        pictureOptions = listOf(
            PictureOption("u80_s1_p2_opt1_1", "lebih tinggi dari", "", R.drawable.art_pos_up, true),
            PictureOption("u80_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u80_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u80_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Efisiensi mesin baru ini jauh lebih tinggi dari standar industri.",
        targetHanzi = "这台 新 机器 的 效率 远 高于 行业 标准",
        targetPinyin = "Zhètái xīn jīqì de xiàolǜ yuǎn gāoyú hángyè biāozhǔn",
        wordChips = listOf("这台:Zhètái", "新:xīn", "机器:jīqì", "的:de", "效率:xiàolǜ", "远:yuǎn", "高于:gāoyú", "行业:hángyè", "标准:biāozhǔn"),
        correctAnswer = "这台,新,机器,的,效率,远,高于,行业,标准",
        audioToSpeak = "这台新机器的效率远高于行业标准。"
    ),

    Exercise(
        id = "u80_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p2_m3_1", "高于", "gāoyú", "lebih tinggi dari"),
            MatchPairItem("u80_s1_p2_m3_2", "工厂", "gōngchǎng", "pabrik"),
            MatchPairItem("u80_s1_p2_m3_3", "机器", "jīqì", "mesin"),
            MatchPairItem("u80_s1_p2_m3_4", "智能", "zhìnéng", "pintar / cerdas")
        )
    ),

    Exercise(
        id = "u80_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih tinggi dari",
        sentenceWithBlank = "高于 (________)",
        targetHanzi = "高于",
        targetPinyin = "gāoyú",
        correctAnswer = "gaoyu",
        keyboardKeys = listOf("g", "a", "o", "y", "u", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "高于"
    ),

    Exercise(
        id = "u80_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik pintar modern ini menggunakan tenaga surya untuk seluruh operasionalnya.",
        targetHanzi = "这座 现代 工厂 全面 使用 太阳能 电力 运行",
        targetPinyin = "Zhèzuò xiàndài gōngchǎng quánmiàn shǐyòng tàiyángnéng diànlì yùnxíng",
        wordChips = listOf("这座:Zhèzuò", "现代:xiàndài", "工厂:gōngchǎng", "全面:quánmiàn", "使用:shǐyòng", "太阳能:tàiyángnéng", "电力:diànlì", "运行:yùnxíng"),
        correctAnswer = "这座,现代,工厂,全面,使用,太阳能,电力,运行",
        illustrationRes = 0,
        audioToSpeak = "这座现代工厂全面使用太阳能电力运行。"
    ),

    Exercise(
        id = "u80_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 工厂 车间 必须 严格 遵守 安全 规定 。",
        targetPinyin = "Jìnrù gōngchǎng chējiān bìxū yángé zūnshǒu ānquán guīdìng .",
        targetTranslation = "Di dalam pabrik setiap karyawan wajib mematuhi aturan keselamatan kerja.",
        correctAnswer = "Jìnrù gōngchǎng chējiān bìxū yángé zūnshǒu ānquán guīdìng .\n进入 工厂 车间 必须 严格 遵守 安全 规定 。",
        options = listOf(
            "Jìnrù gōngchǎng chējiān bìxū yángé zūnshǒu ānquán guīdìng .\n进入 工厂 车间 必须 严格 遵守 安全 规定 。",
            "Láidào hǎibiān shātān kěyǐ xīnshǎng měilì rìluò jǐngsè .\n来到 海边 沙滩 可以 欣赏 美丽 日落 景色 。",
            "Zǒujìn shèqū shūdiàn nénggòu jièyuè xǔduō jīngdiǎn túshū .\n走进 社区 书店 能够 借阅 许多 经典 图书 。"
        ),
        audioToSpeak = "进入工厂车间必须严格遵守安全规定。"
    ),

    Exercise(
        id = "u80_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        targetTranslation = "pabrik",
        correctAnswer = "pabrik",
        audioToSpeak = "工厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p2_opt7_1", "pabrik", "", R.drawable.art_edu_school, true),
            PictureOption("u80_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u80_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u80_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pabrik",
        sentenceWithBlank = "工厂 (________)",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        correctAnswer = "gongchang",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "工厂"
    ),

    Exercise(
        id = "u80_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pangsa energi terbarukan tahun ini lebih tinggi dari tahun sebelumnya.",
        targetHanzi = "今年 清洁 能源 比例 高于 去年 水平",
        targetPinyin = "Jīnnián qīngjié néngyuán bǐlì gāoyú qùnián shuǐpíng",
        wordChips = listOf("今年:Jīnnián", "清洁:qīngjié", "能源:néngyuán", "比例:bǐlì", "高于:gāoyú", "去年:qùnián", "水平:shuǐpíng"),
        correctAnswer = "今年,清洁,能源,比例,高于,去年,水平",
        audioToSpeak = "今年清洁能源比例高于去年水平。"
    ),

    Exercise(
        id = "u80_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p2_m10_1", "厂", "chǎng", "pabrik / instalasi"),
            MatchPairItem("u80_s1_p2_m10_2", "底下", "dǐxia", "di bawah"),
            MatchPairItem("u80_s1_p2_m10_3", "高于", "gāoyú", "lebih tinggi dari"),
            MatchPairItem("u80_s1_p2_m10_4", "工厂", "gōngchǎng", "pabrik")
        )
    )
)
