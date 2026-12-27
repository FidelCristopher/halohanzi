package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage1Part1Exercises = listOf(
    Exercise(
        id = "u166_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城区",
        targetPinyin = "chéngqū",
        targetTranslation = "wilayah perkotaan",
        correctAnswer = "wilayah perkotaan",
        audioToSpeak = "城区",
        pictureOptions = listOf(
            PictureOption("u166_s1_p1_opt1_1", "wilayah perkotaan", "", R.drawable.art_shop_mall, true),
            PictureOption("u166_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u166_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "臭",
        targetPinyin = "chòu",
        targetTranslation = "berbau tak sedap",
        correctAnswer = "berbau tak sedap",
        audioToSpeak = "臭",
        pictureOptions = listOf(
            PictureOption("u166_s1_p1_opt2_1", "berbau tak sedap", "", R.drawable.art_body_nose, true),
            PictureOption("u166_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u166_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u166_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s1_p1_m3_1", "城区", "chéngqū", "wilayah perkotaan"),
            MatchPairItem("u166_s1_p1_m3_2", "臭", "chòu", "berbau tak sedap"),
            MatchPairItem("u166_s1_p1_m3_3", "措施", "cuòshī", "langkah / tindakan"),
            MatchPairItem("u166_s1_p1_m3_4", "大厦", "dàshà", "gedung bertingkat")
        )
    ),

    Exercise(
        id = "u166_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah perkotaan",
        sentenceWithBlank = "城区 (________)",
        targetHanzi = "城区",
        targetPinyin = "chéngqū",
        correctAnswer = "chengqu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "q", "u", "o", "s", "i", "d", "a"),
        audioToSpeak = "城区"
    ),

    Exercise(
        id = "u166_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbau tak sedap",
        sentenceWithBlank = "臭 (________)",
        targetHanzi = "臭",
        targetPinyin = "chòu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "e", "n", "g", "q", "s", "i", "d", "a"),
        audioToSpeak = "臭"
    ),

    Exercise(
        id = "u166_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 城区 经过 改造 后 ， 街道 变得 更加 整洁 宽敞 。",
        targetPinyin = "Lǎo chéngqū jīngguò gǎizào hòu , jiēdào biànde gèngjiā zhěngjié kuānchang .",
        targetTranslation = "Setelah ditata ulang, jalan-jalan di kawasan kota lama menjadi jauh lebih bersih dan lebar.",
        correctAnswer = "Lǎo chéngqū jīngguò gǎizào hòu , jiēdào biànde gèngjiā zhěngjié kuānchang .\n老 城区 经过 改造 后 ， 街道 变得 更加 整洁 宽敞 。",
        options = listOf(
            "Lǎo chéngqū jīngguò gǎizào hòu , jiēdào biànde gèngjié kuānchang .\n老 城区 经过 改造 后 ， 街道 变得 更加 整洁 宽敞 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "老城区经过改造后，街道变得更加整洁宽敞。"
    ),

    Exercise(
        id = "u166_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "臭 豆腐 闻 起来 有点儿 特别 ， 吃 起来 却 非常 香 。",
        targetPinyin = "Chòu dòufu wén qǐlái yǒudiǎnr tèbié , chī qǐlái què fēicháng xiāng .",
        targetTranslation = "Tahu fermentasi aromanya agak khas saat dicium, tetapi rasanya sangat gurih saat dimakan.",
        correctAnswer = "Chòu dòufu wén qǐlái yǒudiǎnr tèbié , chī qǐlái què fēicháng xiāng .\n臭 豆腐 闻 起来 有点儿 特别 ， 吃 起来 却 非常 香 。",
        options = listOf(
            "Chòu dòufu wén qǐlái yǒudiǎnr tèbié , chī qǐlái què fēicháng xiāng .\n臭 豆腐 闻 起来 有点儿 特别 ， 吃 起来 却 非常 香 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "臭豆腐闻起来有点儿特别，吃起来却非常香。"
    ),

    Exercise(
        id = "u166_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman hijau baru di wilayah perkotaan menjadi tempat favorit warga bersantai.",
        targetHanzi = "城区 新建 的 公园 深受 市民 喜爱 。",
        targetPinyin = "Chéngqū xīnjiàn de gōngyuán shēnshòu shìmín xǐ'ài .",
        wordChips = listOf("城区:Chéngqū", "新建:xīnjiàn", "的:de", "公园:gōngyuán", "深受:shēnshòu", "市民:shìmín", "喜爱:xǐ'ài", "。:."),
        correctAnswer = "城区,新建,的,公园,深受,市民,喜爱,。",
        illustrationRes = 0,
        audioToSpeak = "城区新建的公园深受市民喜爱。"
    ),

    Exercise(
        id = "u166_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Transportasi umum di pusat perkotaan kini semakin nyaman dan ramah lingkungan.",
        targetHanzi = "中心 城区 的 公共 交通 十分 便利 。",
        targetPinyin = "Zhōngxīn chéngqū de gōnggòng jiāotōng shífēn biànlì .",
        wordChips = listOf("中心:Zhōngxīn", "城区:chéngqū", "的:de", "公共:gōnggòng", "交通:jiāotōng", "十分:shífēn", "便利:biànlì", "。:."),
        correctAnswer = "中心,城区,的,公共,交通,十分,便利,。",
        audioToSpeak = "中心城区的公共交通十分便利。"
    ),

    Exercise(
        id = "u166_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah sungai dibersihkan, airnya tidak lagi berbau tak sedap dan kembali jernih.",
        targetHanzi = "治理 后 小河 不再 发 臭 且 清澈 见底 。",
        targetPinyin = "Zhìlǐ hòu xiǎohé búzài fā chòu qiě qīngchè jiàndǐ .",
        wordChips = listOf("治理:Zhìlǐ", "后:hòu", "小河:xiǎohé", "不再:búzài", "发:fā", "臭:chòu", "且:qiě", "清澈:qīngchè", "见底:jiàndǐ", "。:."),
        correctAnswer = "治理,后,小河,不再,发,臭,且,清澈,见底,。",
        audioToSpeak = "治理后小河不再发臭且清澈见底。"
    )
)

val bab166Stage1Part2Exercises = listOf(
    Exercise(
        id = "u166_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        targetTranslation = "langkah / tindakan",
        correctAnswer = "langkah / tindakan",
        audioToSpeak = "措施",
        pictureOptions = listOf(
            PictureOption("u166_s1_p2_opt1_1", "langkah / tindakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u166_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u166_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        targetTranslation = "gedung bertingkat",
        correctAnswer = "gedung bertingkat",
        audioToSpeak = "大厦",
        pictureOptions = listOf(
            PictureOption("u166_s1_p2_opt2_1", "gedung bertingkat", "", R.drawable.art_work_office, true),
            PictureOption("u166_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u166_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u166_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u166_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s1_p2_m3_1", "措施", "cuòshī", "langkah / tindakan"),
            MatchPairItem("u166_s1_p2_m3_2", "大厦", "dàshà", "gedung bertingkat"),
            MatchPairItem("u166_s1_p2_m3_3", "城区", "chéngqū", "wilayah perkotaan"),
            MatchPairItem("u166_s1_p2_m3_4", "臭", "chòu", "berbau tak sedap")
        )
    ),

    Exercise(
        id = "u166_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langkah / tindakan",
        sentenceWithBlank = "措施 (________)",
        targetHanzi = "措施",
        targetPinyin = "cuòshī",
        correctAnswer = "cuoshi",
        keyboardKeys = listOf("c", "u", "o", "s", "h", "i", "d", "a", "e", "n", "g", "q"),
        audioToSpeak = "措施"
    ),

    Exercise(
        id = "u166_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung bertingkat",
        sentenceWithBlank = "大厦 (________)",
        targetHanzi = "大厦",
        targetPinyin = "dàshà",
        correctAnswer = "dasha",
        keyboardKeys = listOf("d", "a", "s", "h", "c", "u", "o", "i", "e", "n", "g", "q"),
        audioToSpeak = "大厦"
    ),

    Exercise(
        id = "u166_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "城市 采取 了 多 项 有效 措施 改善 空气 质量 。",
        targetPinyin = "Chéngshì cǎiqǔ le duō xiàng yǒuxiào cuòshī gǎishàn kōngqì zhìliàng .",
        targetTranslation = "Pemerintah kota mengambil berbagai langkah efektif untuk memperbaiki kualitas udara.",
        correctAnswer = "Chéngshì cǎiqǔ le duō xiàng yǒuxiào cuòshī gǎishàn kōngqì zhìliàng .\n城市 采取 了 多 项 有效 措施 改善 空气 质量 。",
        options = listOf(
            "Chéngshì cǎiqǔ le duō xiàng yǒuxiào cuòshī gǎishàn kōngqì zhìliàng .\n城市 采取 了 多 项 有效 措施 改善 空气 质量 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "城市采取了多项有效措施改善空气质量。"
    ),

    Exercise(
        id = "u166_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 新 落成 的 科技 大厦 采用 了 太阳能 供电 。",
        targetPinyin = "Zhè zuò xīn luòchéng de kējì dàshà cǎiyòng le tàiyángnéng gōngdiàn .",
        targetTranslation = "Gedung teknologi yang baru rampung ini menggunakan pasokan listrik tenaga surya.",
        correctAnswer = "Zhè zuò xīn luòchéng de kējì dàshà cǎiyòng le tàiyángnéng gōngdiàn .\n这 座 新 落成 的 科技 大厦 采用 了 太阳能 供电 。",
        options = listOf(
            "Zhè zuò xīn luòchéng de kējì dàshà cǎiyòng le tàiyángnéng gōngdiàn .\n这 座 新 落成 的 科技 大厦 采用 了 太阳能 供电 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这座新落成的科技大厦采用了太阳能供电。"
    ),

    Exercise(
        id = "u166_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi mencegah kemacetan, kota menerapkan sejumlah langkah pengaturan lalu lintas.",
        targetHanzi = "政府 实施 了 多 项 交通 疏导 措施 。",
        targetPinyin = "Zhèngfǔ shíshī le duō xiàng jiāotōng shūdǎo cuòshī .",
        wordChips = listOf("政府:Zhèngfǔ", "实施:shíshī", "了:le", "多:duō", "项:xiàng", "交通:jiāotōng", "疏导:shūdǎo", "措施:cuòshī", "。:."),
        correctAnswer = "政府,实施,了,多,项,交通,疏导,措施,。",
        illustrationRes = 0,
        audioToSpeak = "政府实施了多项交通疏导措施。"
    ),

    Exercise(
        id = "u166_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami harus segera mengambil langkah pengamanan sebelum badai datang.",
        targetHanzi = "暴雨 来临 前 必须 采取 安全 措施 。",
        targetPinyin = "Bàoyǔ láilín qián bìxū cǎiqǔ ānquán cuòshī .",
        wordChips = listOf("暴雨:Bàoyǔ", "来临:láilín", "前:qián", "必须:bìxū", "采取:cǎiqǔ", "安全:ānquán", "措施:cuòshī", "。:."),
        correctAnswer = "暴雨,来临,前,必须,采取,安全,措施,。",
        audioToSpeak = "暴雨来临前必须采取安全措施。"
    ),

    Exercise(
        id = "u166_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kantor pusat perusahaan terletak di lantai delapan belas gedung keuangan itu.",
        targetHanzi = "公司 总部 位于 金融 大厦 十八 楼 。",
        targetPinyin = "Gōngsī zǒngbù wèiyú jīnróng dàshà shíbā lóu .",
        wordChips = listOf("公司:Gōngsī", "总部:zǒngbù", "位于:wèiyú", "金融:jīnróng", "大厦:dàshà", "十八:shíbā", "楼:lóu", "。:."),
        correctAnswer = "公司,总部,位于,金融,大厦,十八,楼,。",
        audioToSpeak = "公司总部位于金融大厦十八楼。"
    )
)
