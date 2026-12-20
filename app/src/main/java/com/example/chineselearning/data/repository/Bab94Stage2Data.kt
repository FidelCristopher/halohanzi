package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage2Part1Exercises = listOf(
    Exercise(
        id = "u94_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gān",
        targetTranslation = "kering",
        correctAnswer = "kering",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u94_s2_p1_opt1_1", "kering", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u94_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u94_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u94_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena lama tidak turun hujan, tanah di ladang menjadi sangat kering.",
        targetHanzi = "因为 很久 没有 下雨 ， 田里 的 泥土 非常 干 。",
        targetPinyin = "Yīnwèi hěnjiǔ méiyǒu xiàyǔ , tiánlǐ de nítǔ fēicháng gān .",
        wordChips = listOf("因为:Yīnwèi", "很久:hěnjiǔ", "没有:méiyǒu", "下雨:xiàyǔ", "，:,", "田里:tiánlǐ", "的:de", "泥土:nítǔ", "非常:fēicháng", "干:gān", "。:."),
        correctAnswer = "因为,很久,没有,下雨,，,田里,的,泥土,非常,干,。",
        audioToSpeak = "因为很久没有下雨，田里的泥土非常干。"
    ),

    Exercise(
        id = "u94_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p1_m3_1", "干", "gān", "kering"),
            MatchPairItem("u94_s2_p1_m3_2", "高温", "gāowēn", "suhu tinggi"),
            MatchPairItem("u94_s2_p1_m3_3", "干燥", "gānzào", "kering / gersang"),
            MatchPairItem("u94_s2_p1_m3_4", "蒸发", "zhēngfā", "menguap")
        )
    ),

    Exercise(
        id = "u94_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kering",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gān",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "s", "t"),
        audioToSpeak = "干"
    ),

    Exercise(
        id = "u94_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim panas bersuhu tinggi, kita harus banyak minum air agar tidak dehidrasi.",
        targetHanzi = "夏季 高温 天气 要 多 喝 水 防止 中暑 。",
        targetPinyin = "Xiàjì gāowēn tiānqì yào duō hē shuǐ fángzhǐ zhòngshǔ .",
        wordChips = listOf("夏季:Xiàjì", "高温:gāowēn", "天气:tiānqì", "要:yào", "多:duō", "喝:hē", "水:shuǐ", "防止:fángzhǐ", "中暑:zhòngshǔ", "。:."),
        correctAnswer = "夏季,高温,天气,要,多,喝,水,防止,中暑,。",
        illustrationRes = 0,
        audioToSpeak = "夏季高温天气要多喝水防止中暑。"
    ),

    Exercise(
        id = "u94_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 出来 后 ， 路面 上 的 雨水 很快 晒 干 了 。",
        targetPinyin = "Tàiyáng chūlái hòu , lùmiàn shàng de yǔshuǐ hěnkuài shài gān le .",
        targetTranslation = "Setelah matahari terbit, air hujan di jalanan segera mengering.",
        correctAnswer = "Tàiyáng chūlái hòu , lùmiàn shàng de yǔshuǐ hěnkuài shài gān le .\n太阳 出来 后 ， 路面 上 的 雨水 很快 晒 干 了 。",
        options = listOf(
            "Tàiyáng chūlái hòu , lùmiàn shàng de yǔshuǐ hěnkuài shài gān le .\n太阳 出来 后 ， 路面 上 的 雨水 很快 晒 干 了 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "太阳出来后，路面上的雨水很快晒干了。"
    ),

    Exercise(
        id = "u94_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高温",
        targetPinyin = "gāowēn",
        targetTranslation = "suhu tinggi",
        correctAnswer = "suhu tinggi",
        audioToSpeak = "高温",
        pictureOptions = listOf(
            PictureOption("u94_s2_p1_opt7_1", "suhu tinggi", "", R.drawable.art_weather_hot, true),
            PictureOption("u94_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u94_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u94_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u94_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu tinggi",
        sentenceWithBlank = "高温 (________)",
        targetHanzi = "高温",
        targetPinyin = "gāowēn",
        correctAnswer = "gaowen",
        keyboardKeys = listOf("g", "a", "o", "w", "e", "n", "i", "u", "b", "d", "h", "s"),
        audioToSpeak = "高温"
    ),

    Exercise(
        id = "u94_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gelombang suhu tinggi yang terus-menerus membuat permukaan air sungai menyusut drastis.",
        targetHanzi = "连续 高温 导致 河水 加速 蒸发 并 明显 下降 。",
        targetPinyin = "Liánxù gāowēn dǎozhì héshuǐ jiāsù zhēngfā bìng míngxiǎn xiàjiàng .",
        wordChips = listOf("连续:Liánxù", "高温:gāowēn", "导致:dǎozhì", "河水:héshuǐ", "加速:jiāsù", "蒸发:zhēngfā", "并:bìng", "明显:míngxiǎn", "下降:xiàjiàng", "。:."),
        correctAnswer = "连续,高温,导致,河水,加速,蒸发,并,明显,下降,。",
        audioToSpeak = "连续高温导致河水加速蒸发并明显下降。"
    ),

    Exercise(
        id = "u94_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p1_m10_1", "干", "gān", "tidak basah / kering"),
            MatchPairItem("u94_s2_p1_m10_2", "高温", "gāowēn", "panas ekstrem"),
            MatchPairItem("u94_s2_p1_m10_3", "中暑", "zhòngshǔ", "sengatan panas"),
            MatchPairItem("u94_s2_p1_m10_4", "夏季", "xiàjì", "musim panas")
        )
    )
)

val bab94Stage2Part2Exercises = listOf(
    Exercise(
        id = "u94_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        targetTranslation = "sangat dingin",
        correctAnswer = "sangat dingin",
        audioToSpeak = "寒冷",
        pictureOptions = listOf(
            PictureOption("u94_s2_p2_opt1_1", "sangat dingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u94_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u94_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat musim dingin yang sangat dingin tiba, burung migran terbang ke selatan.",
        targetHanzi = "寒冷 的 冬天 来临 时 ， 候鸟 飞 往 南方 。",
        targetPinyin = "Hánlěng de dōngtiān láilín shí , hòuniǎo fēi wǎng nánfāng .",
        wordChips = listOf("寒冷:Hánlěng", "的:de", "冬天:dōngtiān", "来临:láilín", "时:shí", "，:,", "候鸟:hòuniǎo", "飞:fēi", "往:wǎng", "南方:nánfāng", "。:."),
        correctAnswer = "寒冷,的,冬天,来临,时,，,候鸟,飞,往,南方,。",
        audioToSpeak = "寒冷的冬天来临时，候鸟飞往南方。"
    ),

    Exercise(
        id = "u94_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p2_m3_1", "寒冷", "hánlěng", "sangat dingin"),
            MatchPairItem("u94_s2_p2_m3_2", "忽然", "hūrán", "tiba-tiba"),
            MatchPairItem("u94_s2_p2_m3_3", "候鸟", "hòuniǎo", "burung migran"),
            MatchPairItem("u94_s2_p2_m3_4", "暴雨", "bàoyǔ", "hujan badai")
        )
    ),

    Exercise(
        id = "u94_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat dingin",
        sentenceWithBlank = "寒冷 (________)",
        targetHanzi = "寒冷",
        targetPinyin = "hánlěng",
        correctAnswer = "hanleng",
        keyboardKeys = listOf("h", "a", "n", "l", "e", "g", "i", "o", "u", "b", "d", "s"),
        audioToSpeak = "寒冷"
    ),

    Exercise(
        id = "u94_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit yang semula cerah tiba-tiba bertiup angin kencang dan turun hujan deras.",
        targetHanzi = "原本 晴朗 的 天空 忽然 刮起 大风 下起 暴雨 。",
        targetPinyin = "Yuánběn qínglǎng de tiānkōng hūrán guāqǐ dàfēng xiàqǐ bàoyǔ .",
        wordChips = listOf("原本:Yuánběn", "晴朗:qínglǎng", "的:de", "天空:tiānkōng", "忽然:hūrán", "刮起:guāqǐ", "大风:dàfēng", "下起:xiàqǐ", "暴雨:bàoyǔ", "。:."),
        correctAnswer = "原本,晴朗,的,天空,忽然,刮起,大风,下起,暴雨,。",
        illustrationRes = 0,
        audioToSpeak = "原本晴朗的天空忽然刮起大风下起暴雨。"
    ),

    Exercise(
        id = "u94_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 极地 寒冷 的 环境 中 ， 企鹅 依然 生机勃勃 。",
        targetPinyin = "Zài jídì hánlěng de huánjìng zhōng , qǐé yīrán shēngjībóbó .",
        targetTranslation = "Di lingkungan kutub yang sangat dingin, penguin tetap hidup penuh semangat.",
        correctAnswer = "Zài jídì hánlěng de huánjìng zhōng , qǐé yīrán shēngjībóbó .\n在 极地 寒冷 的 环境 中 ， 企鹅 依然 生机勃勃 。",
        options = listOf(
            "Zài jídì hánlěng de huánjìng zhōng , qǐé yīrán shēngjībóbó .\n在 极地 寒冷 的 环境 中 ， 企鹅 依然 生机勃勃 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "在极地寒冷的环境中，企鹅依然生机勃勃。"
    ),

    Exercise(
        id = "u94_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽然",
        targetPinyin = "hūrán",
        targetTranslation = "tiba-tiba",
        correctAnswer = "tiba-tiba",
        audioToSpeak = "忽然",
        pictureOptions = listOf(
            PictureOption("u94_s2_p2_opt7_1", "tiba-tiba", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u94_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u94_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u94_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba-tiba",
        sentenceWithBlank = "忽然 (________)",
        targetHanzi = "忽然",
        targetPinyin = "hūrán",
        correctAnswer = "huran",
        keyboardKeys = listOf("h", "u", "r", "a", "n", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "忽然"
    ),

    Exercise(
        id = "u94_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan reda, tiba-tiba muncul pelangi tujuh warna di langit timur.",
        targetHanzi = "雨 停 后 ， 东方 天空 忽然 出现 一 道 彩虹 。",
        targetPinyin = "Yǔ tíng hòu , dōngfāng tiānkōng hūrán chūxiàn yí dào cǎihóng .",
        wordChips = listOf("雨:Yǔ", "停:tíng", "后:hòu", "，:,", "东方:dōngfāng", "天空:tiānkōng", "忽然:hūrán", "出现:chūxiàn", "一:yí", "道:dào", "彩虹:cǎihóng", "。:."),
        correctAnswer = "雨,停,后,，,东方,天空,忽然,出现,一,道,彩虹,。",
        audioToSpeak = "雨停后，东方天空忽然出现一道彩虹。"
    ),

    Exercise(
        id = "u94_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s2_p2_m10_1", "寒冷", "hánlěng", "dingin membeku"),
            MatchPairItem("u94_s2_p2_m10_2", "忽然", "hūrán", "mendadak"),
            MatchPairItem("u94_s2_p2_m10_3", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u94_s2_p2_m10_4", "大风", "dàfēng", "angin kencang")
        )
    )
)
