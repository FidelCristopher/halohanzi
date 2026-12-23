package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage1Part1Exercises = listOf(
    Exercise(
        id = "u152_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        targetTranslation = "kue pipih / biskuit",
        correctAnswer = "kue pipih / biskuit",
        audioToSpeak = "饼",
        pictureOptions = listOf(
            PictureOption("u152_s1_p1_opt1_1", "kue pipih / biskuit", "", R.drawable.art_food_cake, true),
            PictureOption("u152_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s1_p1_opt1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u152_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kantin kampus tersedia kue pipih hangat yang baru dipanggang setiap pagi.",
        targetHanzi = "食堂 每天 早上 都 有 刚 烤 好 的 饼 。",
        targetPinyin = "Shítáng měitiān zǎoshang dōu yǒu gāng kǎo hǎo de bǐng .",
        wordChips = listOf("食堂:Shítáng", "每天:měitiān", "早上:zǎoshang", "都:dōu", "有:yǒu", "刚:gāng", "烤:kǎo", "好:hǎo", "的:de", "饼:bǐng", "。:."),
        correctAnswer = "食堂,每天,早上,都,有,刚,烤,好,的,饼,。",
        audioToSpeak = "食堂每天早上都有刚烤好的饼。"
    ),

    Exercise(
        id = "u152_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s1_p1_m3_1", "饼", "bǐng", "kue pipih / biskuit"),
            MatchPairItem("u152_s1_p1_m3_2", "测", "cè", "mengukur"),
            MatchPairItem("u152_s1_p1_m3_3", "含量", "hánliàng", "kadar / kandungan"),
            MatchPairItem("u152_s1_p1_m3_4", "化学", "huàxué", "kimia")
        )
    ),

    Exercise(
        id = "u152_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kue pipih / biskuit",
        sentenceWithBlank = "饼 (________)",
        targetHanzi = "饼",
        targetPinyin = "bǐng",
        correctAnswer = "bing",
        keyboardKeys = listOf("b", "i", "n", "g", "c", "e", "h", "a", "l", "u", "x", "o"),
        audioToSpeak = "饼"
    ),

    Exercise(
        id = "u152_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong gunakan alat presisi ini untuk mengukur suhu air dan mencatat angkanya.",
        targetHanzi = "请 用 仪器 测 一下 水温 并 记录 数据 。",
        targetPinyin = "Qǐng yòng yíqì cè yíxià shuǐwēn bìng jìlù shùjù .",
        wordChips = listOf("请:Qǐng", "用:yòng", "仪器:yíqì", "测:cè", "一下:yíxià", "水温:shuǐwēn", "并:bìng", "记录:jìlù", "数据:shùjù", "。:."),
        correctAnswer = "请,用,仪器,测,一下,水温,并,记录,数据,。",
        illustrationRes = 0,
        audioToSpeak = "请用仪器测一下水温并记录数据。"
    ),

    Exercise(
        id = "u152_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中秋节 晚上 ， 全 家 人 一边 赏月 一边 吃 月饼 。",
        targetPinyin = "Zhōngqiūjié wǎnshang , quán jiā rén yìbiān shǎngyuè yìbiān chī yuèbǐng .",
        targetTranslation = "Pada malam Festival Pertengahan Musim Gugur, sekeluarga menikmati bulan sambil makan kue bulan.",
        correctAnswer = "Zhōngqiūjié wǎnshang , quán jiā rén yìbiān shǎngyuè yìbiān chī yuèbǐng .\n中秋节 晚上 ， 全 家 人 一边 赏月 一边 吃 月饼 。",
        options = listOf(
            "Zhōngqiūjié wǎnshang , quán jiā rén yìbiān shǎngyuè yìbiān chī yuèbǐng .\n中秋节 晚上 ， 全 家 人 一边 赏月 一边 吃 月饼 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "中秋节晚上，全家人一边赏月一边吃月饼。"
    ),

    Exercise(
        id = "u152_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测",
        targetPinyin = "cè",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测",
        pictureOptions = listOf(
            PictureOption("u152_s1_p1_opt7_1", "mengukur", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u152_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u152_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengukur",
        sentenceWithBlank = "测 (________)",
        targetHanzi = "测",
        targetPinyin = "cè",
        correctAnswer = "ce",
        keyboardKeys = listOf("c", "e", "b", "i", "n", "g", "h", "a", "l", "u", "x", "o"),
        audioToSpeak = "测"
    ),

    Exercise(
        id = "u152_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perawat mengukur suhu tubuh pasien dengan termometer sebelum pemeriksaan.",
        targetHanzi = "护士 用 体温计 给 病人 测 体温 。",
        targetPinyin = "Hùshi yòng tǐwēnjì gěi bìngrén cè tǐwēn .",
        wordChips = listOf("护士:Hùshi", "用:yòng", "体温计:tǐwēnjì", "给:gěi", "病人:bìngrén", "测:cè", "体温:tǐwēn", "。:."),
        correctAnswer = "护士,用,体温计,给,病人,测,体温,。",
        audioToSpeak = "护士用体温计给病人测体温。"
    ),

    Exercise(
        id = "u152_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 保证 准确 ， 这 组 实验 数据 需要 反复 测 三 次 。",
        targetPinyin = "Wèile bǎozhèng zhǔnquè , zhè zǔ shíyàn shùjù xūyào fǎnfù cè sān cì .",
        targetTranslation = "Demi menjamin akurasi, kelompok data eksperimen ini perlu diukur berulang tiga kali.",
        correctAnswer = "Wèile bǎozhèng zhǔnquè , zhè zǔ shíyàn shùjù xūyào fǎnfù cè sān cì .\n为了 保证 准确 ， 这 组 实验 数据 需要 反复 测 三 次 。",
        options = listOf(
            "Wèile bǎozhèng zhǔnquè , zhè zǔ shíyàn shùjù xūyào fǎnfù cè sān cì .\n为了 保证 准确 ， 这 组 实验 数据 需要 反复 测 三 次 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "为了保证准确，这组实验数据需要反复测三次。"
    )
)

val bab152Stage1Part2Exercises = listOf(
    Exercise(
        id = "u152_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        targetTranslation = "kadar / kandungan",
        correctAnswer = "kadar / kandungan",
        audioToSpeak = "含量",
        pictureOptions = listOf(
            PictureOption("u152_s1_p2_opt1_1", "kadar / kandungan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u152_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kandungan vitamin C pada buah jeruk segar sangat tinggi dan menyehatkan.",
        targetHanzi = "新鲜 橙子 的 维生素 含量 非常 高 。",
        targetPinyin = "Xīnxiān chéngzi de wéishēngsù hánliàng fēicháng gāo .",
        wordChips = listOf("新鲜:Xīnxiān", "橙子:chéngzi", "的:de", "维生素:wéishēngsù", "含量:hánliàng", "非常:fēicháng", "高:gāo", "。:."),
        correctAnswer = "新鲜,橙子,的,维生素,含量,非常,高,。",
        audioToSpeak = "新鲜橙子的维生素含量非常高。"
    ),

    Exercise(
        id = "u152_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s1_p2_m3_1", "含量", "hánliàng", "kadar / kandungan"),
            MatchPairItem("u152_s1_p2_m3_2", "化学", "huàxué", "kimia"),
            MatchPairItem("u152_s1_p2_m3_3", "饼", "bǐng", "kue pipih / biskuit"),
            MatchPairItem("u152_s1_p2_m3_4", "测", "cè", "mengukur")
        )
    ),

    Exercise(
        id = "u152_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kadar / kandungan",
        sentenceWithBlank = "含量 (________)",
        targetHanzi = "含量",
        targetPinyin = "hánliàng",
        correctAnswer = "hanliang",
        keyboardKeys = listOf("h", "a", "n", "l", "i", "g", "u", "x", "e", "b", "c", "o"),
        audioToSpeak = "含量"
    ),

    Exercise(
        id = "u152_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelas praktikum kimia hari ini mempelajari reaksi perubahan warna larutan.",
        targetHanzi = "今天 的 化学 实验 课 研究 溶液 反应 。",
        targetPinyin = "Jīntiān de huàxué shíyàn kè yánjiū róngyè fǎnyìng .",
        wordChips = listOf("今天:Jīntiān", "的:de", "化学:huàxué", "实验:shíyàn", "课:kè", "研究:yánjiū", "溶液:róngyè", "反应:fǎnyìng", "。:."),
        correctAnswer = "今天,的,化学,实验,课,研究,溶液,反应,。",
        illustrationRes = 0,
        audioToSpeak = "今天的化学实验课研究溶液反应。"
    ),

    Exercise(
        id = "u152_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高 科技 产品 的 技术 含量 决定 了 市场 竞争力 。",
        targetPinyin = "Gāo kējì chǎnpǐn de jìshù hánliàng juédìng le shìchǎng jìngzhēnglì .",
        targetTranslation = "Kadar teknologi produk berteknologi tinggi menentukan daya saing pasarnya.",
        correctAnswer = "Gāo kējì chǎnpǐn de jìshù hánliàng juédìng le shìchǎng jìngzhēnglì .\n高 科技 产品 的 技术 含量 决定 了 市场 竞争力 。",
        options = listOf(
            "Gāo kējì chǎnpǐn de jìshù hánliàng juédìng le shìchǎng jìngzhēnglì .\n高 科技 产品 的 技术 含量 决定 了 市场 竞争力 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "高科技产品的技术含量决定了市场竞争力。"
    ),

    Exercise(
        id = "u152_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        targetTranslation = "kimia",
        correctAnswer = "kimia",
        audioToSpeak = "化学",
        pictureOptions = listOf(
            PictureOption("u152_s1_p2_opt7_1", "kimia", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u152_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kimia",
        sentenceWithBlank = "化学 (________)",
        targetHanzi = "化学",
        targetPinyin = "huàxué",
        correctAnswer = "huaxue",
        keyboardKeys = listOf("h", "u", "a", "x", "e", "n", "l", "i", "g", "b", "c", "o"),
        audioToSpeak = "化学"
    ),

    Exercise(
        id = "u152_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sekolah menengah, pelajaran favoritnya adalah kimia dan biologi.",
        targetHanzi = "中学 时 他 最 喜欢 化学 和 生物 课 。",
        targetPinyin = "Zhōngxué shí tā zuì xǐhuan huàxué hé shēngwù kè .",
        wordChips = listOf("中学:Zhōngxué", "时:shí", "他:tā", "最:zuì", "喜欢:xǐhuan", "化学:huàxué", "和:hé", "生物:shēngwù", "课:kè", "。:."),
        correctAnswer = "中学,时,他,最,喜欢,化学,和,生物,课,。",
        audioToSpeak = "中学时他最喜欢化学和生物课。"
    ),

    Exercise(
        id = "u152_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 化学 检测 可以 精准 测 出 水质 中 的 矿物质 含量 。",
        targetPinyin = "Tōngguò huàxué jiǎncè kěyǐ jīngzhǔn cè chū shuǐzhì zhōng de kuàngwùzhì hánliàng .",
        targetTranslation = "Melalui uji kimia dapat diukur secara presisi kadar mineral dalam kualitas air.",
        correctAnswer = "Tōngguò huàxué jiǎncè kěyǐ jīngzhǔn cè chū shuǐzhì zhōng de kuàngwùzhì hánliàng .\n通过 化学 检测 可以 精准 测 出 水质 中 的 矿物质 含量 。",
        options = listOf(
            "Tōngguò huàxué jiǎncè kěyǐ jīngzhǔn cè chū shuǐzhì zhōng de kuàngwùzhì hánliàng .\n通过 化学 检测 可以 精准 测 出 水质 中 的 矿物质 含量 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "通过化学检测可以精准测出水质中的矿物质含量。"
    )
)
