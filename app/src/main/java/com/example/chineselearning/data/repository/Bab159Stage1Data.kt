package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage1Part1Exercises = listOf(
    Exercise(
        id = "u159_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产",
        targetPinyin = "chǎn",
        targetTranslation = "menghasilkan",
        correctAnswer = "menghasilkan",
        audioToSpeak = "产",
        pictureOptions = listOf(
            PictureOption("u159_s1_p1_opt1_1", "menghasilkan", "", R.drawable.art_nature_flower, true),
            PictureOption("u159_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u159_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u159_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u159_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产量",
        targetPinyin = "chǎnliàng",
        targetTranslation = "hasil produksi / output",
        correctAnswer = "hasil produksi / output",
        audioToSpeak = "产量",
        pictureOptions = listOf(
            PictureOption("u159_s1_p1_opt2_1", "hasil produksi / output", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u159_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u159_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s1_p1_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u159_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s1_p1_m3_1", "产", "chǎn", "menghasilkan"),
            MatchPairItem("u159_s1_p1_m3_2", "产量", "chǎnliàng", "hasil produksi / output"),
            MatchPairItem("u159_s1_p1_m3_3", "产品", "chǎnpǐn", "produk"),
            MatchPairItem("u159_s1_p1_m3_4", "产业", "chǎnyè", "industri / sektor usaha")
        )
    ),

    Exercise(
        id = "u159_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghasilkan",
        sentenceWithBlank = "产 (________)",
        targetHanzi = "产",
        targetPinyin = "chǎn",
        correctAnswer = "chan",
        keyboardKeys = listOf("c", "h", "a", "n", "l", "i", "g", "p", "y", "e", "o", "u"),
        audioToSpeak = "产"
    ),

    Exercise(
        id = "u159_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasil produksi / output",
        sentenceWithBlank = "产量 (________)",
        targetHanzi = "产量",
        targetPinyin = "chǎnliàng",
        correctAnswer = "chanliang",
        keyboardKeys = listOf("c", "h", "a", "n", "l", "i", "g", "p", "y", "e", "o", "u"),
        audioToSpeak = "产量"
    ),

    Exercise(
        id = "u159_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 山区 气候 湿润 ， 盛 产 优质 绿茶 。",
        targetPinyin = "Zhè ge shānqū qìhòu shīrùn , shèng chǎn yōuzhì lǜchá .",
        targetTranslation = "Wilayah pegunungan ini beriklim lembap dan melimpah menghasilkan teh hijau bermutu tinggi.",
        correctAnswer = "Zhè ge shānqū qìhòu shīrùn , shèng chǎn yōuzhì lǜchá .\n这 个 山区 气候 湿润 ， 盛 产 优质 绿茶 。",
        options = listOf(
            "Zhè ge shānqū qìhòu shīrùn , shèng chǎn yōuzhì lǜchá .\n这 个 山区 气候 湿润 ， 盛 产 优质 绿茶 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这个山区气候湿润，盛产优质绿茶。"
    ),

    Exercise(
        id = "u159_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "引进 新 设备 后 ， 工厂 的 日 产量 翻 了 一 倍 。",
        targetPinyin = "Yǐnjìn xīn shèbèi hòu , gōngchǎng de rì chǎnliàng fān le yí bèi .",
        targetTranslation = "Setelah mendatangkan mesin baru, output harian pabrik meningkat dua kali lipat.",
        correctAnswer = "Yǐnjìn xīn shèbèi hòu , gōngchǎng de rì chǎnliàng fān le yí bèi .\n引进 新 设备 后 ， 工厂 的 日 产量 翻 了 一 倍 。",
        options = listOf(
            "Yǐnjìn xīn shèbèi hòu , gōngchǎng de rì chǎnliàng fān le yí bèi .\n引进 新 设备 后 ， 工厂 的 日 产量 翻 了 一 倍 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "引进新设备后，工厂的日产量翻了一倍。"
    ),

    Exercise(
        id = "u159_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini hasil panen buah di kebun tersebut mencapai rekor tertinggi.",
        targetHanzi = "今年 果园 的 水果 产量 创 下 新高 。",
        targetPinyin = "Jīnnián guǒyuán de shuǐguǒ chǎnliàng chuàng xià xīngāo .",
        wordChips = listOf("今年:Jīnnián", "果园:guǒyuán", "的:de", "水果:shuǐguǒ", "产量:chǎnliàng", "创:chuàng", "下:xià", "新高:xīngāo", "。:."),
        correctAnswer = "今年,果园,的,水果,产量,创,下,新高,。",
        illustrationRes = 0,
        audioToSpeak = "今年果园的水果产量创下新高。"
    ),

    Exercise(
        id = "u159_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kopi arabika yang dihasilkan daerah ini terkenal harum di mancanegara.",
        targetHanzi = "当地 产 的 咖啡豆 香气 非常 浓郁 。",
        targetPinyin = "Dāngdì chǎn de kāfēidòu xiāngqì fēicháng nóngyù .",
        wordChips = listOf("当地:Dāngdì", "产:chǎn", "的:de", "咖啡豆:kāfēidòu", "香气:xiāngqì", "非常:fēicháng", "浓郁:nóngyù", "。:."),
        correctAnswer = "当地,产,的,咖啡豆,香气,非常,浓郁,。",
        audioToSpeak = "当地产的咖啡豆香气非常浓郁。"
    ),

    Exercise(
        id = "u159_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi menjaga mutu, pabrik mengendalikan output produksi bulanan secara ketat.",
        targetHanzi = "工厂 稳步 提高 产量 并 严格 把控 品质 。",
        targetPinyin = "Gōngchǎng wěnbù tígāo chǎnliàng bìng yángé bǎkòng pǐnzhì .",
        wordChips = listOf("工厂:Gōngchǎng", "稳步:wěnbù", "提高:tígāo", "产量:chǎnliàng", "并:bìng", "严格:yángé", "把控:bǎkòng", "品质:pǐnzhì", "。:."),
        correctAnswer = "工厂,稳步,提高,产量,并,严格,把控,品质,。",
        audioToSpeak = "工厂稳步提高产量并严格把控品质。"
    )
)

val bab159Stage1Part2Exercises = listOf(
    Exercise(
        id = "u159_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产品",
        targetPinyin = "chǎnpǐn",
        targetTranslation = "produk",
        correctAnswer = "produk",
        audioToSpeak = "产品",
        pictureOptions = listOf(
            PictureOption("u159_s1_p2_opt1_1", "produk", "", R.drawable.art_shop_mall, true),
            PictureOption("u159_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u159_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u159_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u159_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        targetTranslation = "industri / sektor usaha",
        correctAnswer = "industri / sektor usaha",
        audioToSpeak = "产业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p2_opt2_1", "industri / sektor usaha", "", R.drawable.art_work_office, true),
            PictureOption("u159_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u159_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u159_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s1_p2_m3_1", "产品", "chǎnpǐn", "produk"),
            MatchPairItem("u159_s1_p2_m3_2", "产业", "chǎnyè", "industri / sektor usaha"),
            MatchPairItem("u159_s1_p2_m3_3", "产", "chǎn", "menghasilkan"),
            MatchPairItem("u159_s1_p2_m3_4", "产量", "chǎnliàng", "hasil produksi / output")
        )
    ),

    Exercise(
        id = "u159_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "produk",
        sentenceWithBlank = "产品 (________)",
        targetHanzi = "产品",
        targetPinyin = "chǎnpǐn",
        correctAnswer = "chanpin",
        keyboardKeys = listOf("c", "h", "a", "n", "p", "i", "y", "e", "l", "g", "o", "u"),
        audioToSpeak = "产品"
    ),

    Exercise(
        id = "u159_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "industri / sektor usaha",
        sentenceWithBlank = "产业 (________)",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        correctAnswer = "chanye",
        keyboardKeys = listOf("c", "h", "a", "n", "y", "e", "p", "i", "l", "g", "o", "u"),
        audioToSpeak = "产业"
    ),

    Exercise(
        id = "u159_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 智能 家居 产品 一 上市 就 深受 好评 。",
        targetPinyin = "Zhè kuǎn zhìnéng jiājū chǎnpǐn yì shàngshì jiù shēnshòu hǎopíng .",
        targetTranslation = "Produk rumah pintar ini begitu diluncurkan langsung mendapat banyak pujian.",
        correctAnswer = "Zhè kuǎn zhìnéng jiājū chǎnpǐn yì shàngshì jiù shēnshòu hǎopíng .\n这 款 智能 家居 产品 一 上市 就 深受 好评 。",
        options = listOf(
            "Zhè kuǎn zhìnéng jiājū chǎnpǐn yì shàngshì jiù shēnshòu hǎopíng .\n这 款 智能 家居 产品 一 上市 就 深受 好评 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这款智能家居产品一上市就深受好评。"
    ),

    Exercise(
        id = "u159_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "文化 创意 产业 正 成为 推动 城市 发展 的 新 引擎 。",
        targetPinyin = "Wénhuà chuàngyì chǎnyè zhèng chéngwéi tuīdòng chéngshì fāzhǎn de xīn yǐnqíng .",
        targetTranslation = "Industri kreatif budaya kini menjadi motor baru pendorong kemajuan kota.",
        correctAnswer = "Wénhuà chuàngyì chǎnyè zhèng chéngwéi tuīdòng chéngshì fāzhǎn de xīn yǐnqíng .\n文化 创意 产业 正 成为 推动 城市 发展 的 新 引擎 。",
        options = listOf(
            "Wénhuà chuàngyì chǎnyè zhèng chéngwéi tuīdòng chéngshì fāzhǎn de xīn yǐnqíng .\n文化 创意 产业 正 成为 推动 城市 发展 的 新 引擎 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "文化创意产业正成为推动城市发展的新引擎。"
    ),

    Exercise(
        id = "u159_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap produk harus melewati pemeriksaan mutu yang ketat sebelum dikirim.",
        targetHanzi = "每 件 产品 出厂 前 都 经过 严格 检验 。",
        targetPinyin = "Měi jiàn chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn .",
        wordChips = listOf("每:Měi", "件:jiàn", "产品:chǎnpǐn", "出厂:chūchǎng", "前:qián", "都:dōu", "经过:jīngguò", "严格:yángé", "检验:jiǎnyàn", "。:."),
        correctAnswer = "每,件,产品,出厂,前,都,经过,严格,检验,。",
        illustrationRes = 0,
        audioToSpeak = "每件产品出厂前都经过严格检验。"
    ),

    Exercise(
        id = "u159_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan berencana meluncurkan tiga produk ramah lingkungan baru tahun depan.",
        targetHanzi = "公司 明年 计划 推出 三 款 环保 新 产品 。",
        targetPinyin = "Gōngsī míngnián jìhuà tuīchū sān kuǎn huánbǎo xīn chǎnpǐn .",
        wordChips = listOf("公司:Gōngsī", "明年:míngnián", "计划:jìhuà", "推出:tuīchū", "三:sān", "款:kuǎn", "环保:huánbǎo", "新:xīn", "产品:chǎnpǐn", "。:."),
        correctAnswer = "公司,明年,计划,推出,三,款,环保,新,产品,。",
        audioToSpeak = "公司明年计划推出三款环保新产品。"
    ),

    Exercise(
        id = "u159_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pariwisata hijau menjadi industri unggulan utama di kota pegunungan ini.",
        targetHanzi = "绿色 旅游 已 成为 当地 的 支柱 产业 。",
        targetPinyin = "Lǜsè lǚyóu yǐ chéngwéi dāngdì de zhīzhù chǎnyè .",
        wordChips = listOf("绿色:Lǜsè", "旅游:lǚyóu", "已:yǐ", "成为:chéngwéi", "当地:dāngdì", "的:de", "支柱:zhīzhù", "产业:chǎnyè", "。:."),
        correctAnswer = "绿色,旅游,已,成为,当地,的,支柱,产业,。",
        audioToSpeak = "绿色旅游已成为当地的支柱产业。"
    )
)
