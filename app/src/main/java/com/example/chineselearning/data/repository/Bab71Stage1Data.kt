package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE 1
// =========================================================================

val bab71Stage1Part1Exercises = listOf(
    Exercise(
        id = "u71_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        targetTranslation = "memberi diskon",
        correctAnswer = "memberi diskon",
        audioToSpeak = "打折",
        pictureOptions = listOf(
            PictureOption("u71_s1_p1_opt1_1", "memberi diskon", "", R.drawable.art_shop_mall, true),
            PictureOption("u71_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u71_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u71_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u71_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini banyak pakaian di mal sedang diskon besar.",
        targetHanzi = "这个 周末 商场 里 很多 衣服 都 在 打折",
        targetPinyin = "Zhège zhōumò shāngchǎng li hěnduō yīfu dōu zài dǎzhé",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "商场:shāngchǎng", "里:li", "很多:hěnduō", "衣服:yīfu", "都:dōu", "在:zài", "打折:dǎzhé"),
        correctAnswer = "这个,周末,商场,里,很多,衣服,都,在,打折",
        audioToSpeak = "这个周末商场里很多衣服都在打折。"
    ),

    Exercise(
        id = "u71_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p1_m3_1", "打折", "dǎzhé", "memberi diskon"),
            MatchPairItem("u71_s1_p1_m3_2", "低价", "dījià", "harga murah / rendah"),
            MatchPairItem("u71_s1_p1_m3_3", "商场", "shāngchǎng", "pusat perbelanjaan"),
            MatchPairItem("u71_s1_p1_m3_4", "划算", "huásuàn", "hemat / untung")
        )
    ),

    Exercise(
        id = "u71_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi diskon",
        sentenceWithBlank = "打折 (________)",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        correctAnswer = "dazhe",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "i", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "打折"
    ),

    Exercise(
        id = "u71_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Supermarket mengadakan promosi menjual buah segar dengan harga rendah.",
        targetHanzi = "超市 搞 活动 以 低价 出售 新鲜 水果",
        targetPinyin = "Chāoshì gǎo huódòng yǐ dījià chūshòu xīnxiān shuǐguǒ",
        wordChips = listOf("超市:Chāoshì", "搞:gǎo", "活动:huódòng", "以:yǐ", "低价:dījià", "出售:chūshòu", "新鲜:xīnxiān", "水果:shuǐguǒ"),
        correctAnswer = "超市,搞,活动,以,低价,出售,新鲜,水果",
        illustrationRes = 0,
        audioToSpeak = "超市搞活动以低价出售新鲜水果。"
    ),

    Exercise(
        id = "u71_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 冬天 大衣 打折 以后 便宜 了 许多 。",
        targetPinyin = "Zhèjiàn dōngtiān dàyī dǎzhé yǐhòu piányi le xǔduō .",
        targetTranslation = "Mantel musim dingin ini setelah diskon jadi jauh lebih murah.",
        correctAnswer = "Zhèjiàn dōngtiān dàyī dǎzhé yǐhòu piányi le xǔduō .\n这件 冬天 大衣 打折 以后 便宜 了 许多 。",
        options = listOf(
            "Zhèjiàn dōngtiān dàyī dǎzhé yǐhòu piányi le xǔduō .\n这件 冬天 大衣 打折 以后 便宜 了 许多 。",
            "Zhètàng zǎoshang lièchē tísù yǐhòu kuàijié le xǔduō .\n这趟 早上 列车 提速 以后 快捷 了 许多 。",
            "Zhèzuò shèqū gōngyuán gǎizào yǐhòu měilì le xǔduō .\n这座 社区 公园 改造 以后 美丽 了 许多 。"
        ),
        audioToSpeak = "这件冬天大衣打折以后便宜了许多。"
    ),

    Exercise(
        id = "u71_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低价",
        targetPinyin = "dījià",
        targetTranslation = "harga rendah",
        correctAnswer = "harga rendah",
        audioToSpeak = "低价",
        pictureOptions = listOf(
            PictureOption("u71_s1_p1_opt7_1", "harga rendah", "", R.drawable.art_pos_down, true),
            PictureOption("u71_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u71_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u71_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga murah / rendah",
        sentenceWithBlank = "低价 (________)",
        targetHanzi = "低价",
        targetPinyin = "dījià",
        correctAnswer = "dijia",
        keyboardKeys = listOf("d", "i", "j", "a", "e", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "低价"
    ),

    Exercise(
        id = "u71_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan hanya mengejar harga rendah tanpa memperhatikan mutu barang.",
        targetHanzi = "购物 不能 只 图 低价 还 要 看重 质量",
        targetPinyin = "Gòuwù bùnéng zhǐ tú dījià hái yào kànzhòng zhìliàng",
        wordChips = listOf("购物:Gòuwù", "不能:bùnéng", "只:zhǐ", "图:tú", "低价:dījià", "还:hái", "要:yào", "看重:kànzhòng", "质量:zhìliàng"),
        correctAnswer = "购物,不能,只,图,低价,还,要,看重,质量",
        audioToSpeak = "购物不能只图低价，还要看重质量。"
    ),

    Exercise(
        id = "u71_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p1_m10_1", "打折", "dǎzhé", "memberi diskon"),
            MatchPairItem("u71_s1_p1_m10_2", "低价", "dījià", "harga rendah"),
            MatchPairItem("u71_s1_p1_m10_3", "质量", "zhìliàng", "kualitas"),
            MatchPairItem("u71_s1_p1_m10_4", "出售", "chūshòu", "menjual")
        )
    )
)

val bab71Stage1Part2Exercises = listOf(
    Exercise(
        id = "u71_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "费",
        targetPinyin = "fèi",
        targetTranslation = "biaya / menghabiskan",
        correctAnswer = "biaya / menghabiskan",
        audioToSpeak = "费",
        pictureOptions = listOf(
            PictureOption("u71_s1_p2_opt1_1", "biaya / menghabiskan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u71_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u71_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u71_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memperbaiki komputer lama ini sangat menghabiskan waktu dan tenaga.",
        targetHanzi = "修理 这台 旧 电脑 非常 费 时间 和 精力",
        targetPinyin = "Xiūlǐ zhètái jiù diànnǎo fēicháng fèi shíjiān hé jīnglì",
        wordChips = listOf("修理:Xiūlǐ", "这台:zhètái", "旧:jiù", "电脑:diànnǎo", "非常:fēicháng", "费:fèi", "时间:shíjiān", "和:hé", "精力:jīnglì"),
        correctAnswer = "修理,这台,旧,电脑,非常,费,时间,和,精力",
        audioToSpeak = "修理这台旧电脑非常费时间和精力。"
    ),

    Exercise(
        id = "u71_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p2_m3_1", "费", "fèi", "biaya / menghabiskan"),
            MatchPairItem("u71_s1_p2_m3_2", "费用", "fèiyong", "biaya / pengeluaran"),
            MatchPairItem("u71_s1_p2_m3_3", "精力", "jīnglì", "tenaga / energi"),
            MatchPairItem("u71_s1_p2_m3_4", "住宿", "zhùsù", "penginapan")
        )
    ),

    Exercise(
        id = "u71_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biaya / menghabiskan",
        sentenceWithBlank = "费 (________)",
        targetHanzi = "费",
        targetPinyin = "fèi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "费"
    ),

    Exercise(
        id = "u71_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biaya transportasi dan penginapan dinas kali ini ditanggung perusahaan.",
        targetHanzi = "这次 出差 的 交通 和 住宿 费用 公司 报销",
        targetPinyin = "Zhècì chūchāi de jiāotōng hé zhùsù fèiyong gōngsī bàoxiāo",
        wordChips = listOf("这次:Zhècì", "出差:chūchāi", "的:de", "交通:jiāotōng", "和:hé", "住宿:zhùsù", "费用:fèiyong", "公司:gōngsī", "报销:bàoxiāo"),
        correctAnswer = "这次,出差,的,交通,和,住宿,费用,公司,报销",
        illustrationRes = 0,
        audioToSpeak = "这次出差的交通和住宿费用公司报销。"
    ),

    Exercise(
        id = "u71_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这所 大学 的 学费 和 生活 费用 比较 合理 。",
        targetPinyin = "Zhèsuǒ dàxué de xuéfèi hé shēnghuó fèiyong bǐjiào hélǐ .",
        targetTranslation = "Biaya kuliah di universitas ini tergolong wajar bagi pelajar.",
        correctAnswer = "Zhèsuǒ dàxué de xuéfèi hé shēnghuó fèiyong bǐjiào hélǐ .\n这所 大学 的 学费 和 生活 费用 比较 合理 。",
        options = listOf(
            "Zhèsuǒ dàxué de xuéfèi hé shēnghuó fèiyong bǐjiào hélǐ .\n这所 大学 的 学费 和 生活 费用 比较 合理 。",
            "Zhèzuò chéngshì de dìtiě hé gōngjiāo xiànlù fēicháng fāngbiàn .\n这座 城市 的 地铁 和 公交 线路 非常 方便 。",
            "Zhèjiā jiǔdiàn de wòshì hé kètīng kōngjiān shífēn kuānchǎng .\n这家 酒店 的 卧室 和 客厅 空间 十分 宽敞 。"
        ),
        audioToSpeak = "这所大学的学费和生活费用比较合理。"
    ),

    Exercise(
        id = "u71_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "费用",
        targetPinyin = "fèiyong",
        targetTranslation = "biaya / pengeluaran",
        correctAnswer = "biaya / pengeluaran",
        audioToSpeak = "费用",
        pictureOptions = listOf(
            PictureOption("u71_s1_p2_opt7_1", "biaya / pengeluaran", "", R.drawable.art_edu_notebook, true),
            PictureOption("u71_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u71_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u71_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u71_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biaya / pengeluaran",
        sentenceWithBlank = "费用 (________)",
        targetHanzi = "费用",
        targetPinyin = "fèiyong",
        correctAnswer = "feiyong",
        keyboardKeys = listOf("f", "e", "i", "y", "o", "n", "g", "a", "u", "b", "d", "h"),
        audioToSpeak = "费用"
    ),

    Exercise(
        id = "u71_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bayar biaya listrik dan air bulan ini tepat waktu.",
        targetHanzi = "请 按时 交纳 这个 月 的 水电 费",
        targetPinyin = "Qǐng ànshí jiāonà zhège yuè de shuǐdiàn fèi",
        wordChips = listOf("请:Qǐng", "按时:ànshí", "交纳:jiāonà", "这个:zhège", "月:yuè", "的:de", "水电:shuǐdiàn", "费:fèi"),
        correctAnswer = "请,按时,交纳,这个,月,的,水电,费",
        audioToSpeak = "请按时交纳这个月的水电费。"
    ),

    Exercise(
        id = "u71_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s1_p2_m10_1", "打折", "dǎzhé", "diskon"),
            MatchPairItem("u71_s1_p2_m10_2", "低价", "dījià", "harga rendah"),
            MatchPairItem("u71_s1_p2_m10_3", "费", "fèi", "biaya / menghabiskan"),
            MatchPairItem("u71_s1_p2_m10_4", "费用", "fèiyong", "pengeluaran")
        )
    )
)
