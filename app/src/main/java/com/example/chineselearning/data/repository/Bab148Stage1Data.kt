package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage1Part1Exercises = listOf(
    Exercise(
        id = "u148_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词汇",
        targetPinyin = "cíhuì",
        targetTranslation = "kosakata",
        correctAnswer = "kosakata",
        audioToSpeak = "词汇",
        pictureOptions = listOf(
            PictureOption("u148_s1_p1_opt1_1", "kosakata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u148_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai kosakata yang kaya membuat ekspresi bahasa Mandarin semakin luwes.",
        targetHanzi = "掌握 丰富 词汇 让 汉语 表达 更 流畅 。",
        targetPinyin = "Zhǎngwò fēngfù cíhuì ràng Hànyǔ biǎodá gèng liúchàng .",
        wordChips = listOf("掌握:Zhǎngwò", "丰富:fēngfù", "词汇:cíhuì", "让:ràng", "汉语:Hànyǔ", "表达:biǎodá", "更:gèng", "流畅:liúchàng", "。:."),
        correctAnswer = "掌握,丰富,词汇,让,汉语,表达,更,流畅,。",
        audioToSpeak = "掌握丰富词汇让汉语表达更流畅。"
    ),

    Exercise(
        id = "u148_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s1_p1_m3_1", "词汇", "cíhuì", "kosakata"),
            MatchPairItem("u148_s1_p1_m3_2", "读音", "dúyīn", "pelafalan bacaan"),
            MatchPairItem("u148_s1_p1_m3_3", "吨", "dūn", "ton"),
            MatchPairItem("u148_s1_p1_m3_4", "发音", "fāyīn", "pengucapan")
        )
    ),

    Exercise(
        id = "u148_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kosakata",
        sentenceWithBlank = "词汇 (________)",
        targetHanzi = "词汇",
        targetPinyin = "cíhuì",
        correctAnswer = "cihui",
        keyboardKeys = listOf("c", "i", "h", "u", "d", "y", "n", "f", "a", "o", "e", "g"),
        audioToSpeak = "词汇"
    ),

    Exercise(
        id = "u148_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa aksara Mandarin memiliki pelafalan bacaan berbeda tergantung konteks kalimat.",
        targetHanzi = "有些 汉字 在 不同 语境 中 读音 不同 。",
        targetPinyin = "Yǒuxiē Hànzì zài bùtóng yǔjìng zhōng dúyīn bùtóng .",
        wordChips = listOf("有些:Yǒuxiē", "汉字:Hànzì", "在:zài", "不同:bùtóng", "语境:yǔjìng", "中:zhōng", "读音:dúyīn", "不同:bùtóng", "。:."),
        correctAnswer = "有些,汉字,在,不同,语境,中,读音,不同,。",
        illustrationRes = 0,
        audioToSpeak = "有些汉字在不同语境中读音不同。"
    ),

    Exercise(
        id = "u148_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 阅读 报刊 ， 我 积累 了 大量 实用 词汇 。",
        targetPinyin = "Tōngguò yuèdú bàokān , wǒ jīlěi le dàliàng shíyòng cíhuì .",
        targetTranslation = "Melalui membaca surat kabar, saya mengumpulkan banyak kosakata praktis.",
        correctAnswer = "Tōngguò yuèdú bàokān , wǒ jīlěi le dàliàng shíyòng cíhuì .\n通过 阅读 报刊 ， 我 积累 了 大量 实用 词汇 。",
        options = listOf(
            "Tōngguò yuèdú bàokān , wǒ jīlěi le dàliàng shíyòng cíhuì .\n通过 阅读 报刊 ， 我 积累 了 大量 实用 词汇 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "通过阅读报刊，我积累了大量实用词汇。"
    ),

    Exercise(
        id = "u148_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        targetTranslation = "pelafalan bacaan",
        correctAnswer = "pelafalan bacaan",
        audioToSpeak = "读音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p1_opt7_1", "pelafalan bacaan", "", R.drawable.art_body_mouth, true),
            PictureOption("u148_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u148_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u148_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelafalan bacaan",
        sentenceWithBlank = "读音 (________)",
        targetHanzi = "读音",
        targetPinyin = "dúyīn",
        correctAnswer = "duyin",
        keyboardKeys = listOf("d", "u", "y", "i", "n", "c", "h", "f", "a", "o", "e", "g"),
        audioToSpeak = "读音"
    ),

    Exercise(
        id = "u148_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menemui huruf asing, segera periksa kamus untuk memastikan pelafalannya.",
        targetHanzi = "遇到 生字 要 查 词典 确认 读音 。",
        targetPinyin = "Yùdào shēngzì yào chá cídiǎn quèrèn dúyīn .",
        wordChips = listOf("遇到:Yùdào", "生字:shēngzì", "要:yào", "查:chá", "词典:cídiǎn", "确认:quèrèn", "读音:dúyīn", "。:."),
        correctAnswer = "遇到,生字,要,查,词典,确认,读音,。",
        audioToSpeak = "遇到生字要查词典确认读音。"
    ),

    Exercise(
        id = "u148_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "记 准 声调 与 读音 是 学好 汉语 的 第一步 。",
        targetPinyin = "Jì zhǔn shēngdiào yǔ dúyīn shì xuéhǎo Hànyǔ de dìyībù .",
        targetTranslation = "Menghafal nada dan pelafalan bacaan secara akurat adalah langkah pertama menguasai Mandarin.",
        correctAnswer = "Jì zhǔn shēngdiào yǔ dúyīn shì xuéhǎo Hànyǔ de dìyībù .\n记 准 声调 与 读音 是 学好 汉语 的 第一步 。",
        options = listOf(
            "Jì zhǔn shēngdiào yǔ dúyīn shì xuéhǎo Hànyǔ de dìyībù .\n记 准 声调 与 读音 是 学好 汉语 的 第一步 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "记准声调与读音是学好汉语的第一步。"
    )
)

val bab148Stage1Part2Exercises = listOf(
    Exercise(
        id = "u148_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吨",
        targetPinyin = "dūn",
        targetTranslation = "ton",
        correctAnswer = "ton",
        audioToSpeak = "吨",
        pictureOptions = listOf(
            PictureOption("u148_s1_p2_opt1_1", "ton", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u148_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u148_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik kertas daur ulang ini menghemat ratusan ton air bersih setiap bulan.",
        targetHanzi = "这 家 工厂 每 月 节约 数百 吨 清水 。",
        targetPinyin = "Zhè jiā gōngchǎng měi yuè jiéyuē shùbǎi dūn qīngshuǐ .",
        wordChips = listOf("这:Zhè", "家:jiā", "工厂:gōngchǎng", "每:měi", "月:yuè", "节约:jiéyuē", "数百:shùbǎi", "吨:dūn", "清水:qīngshuǐ", "。:."),
        correctAnswer = "这,家,工厂,每,月,节约,数百,吨,清水,。",
        audioToSpeak = "这家工厂每月节约数百吨清水。"
    ),

    Exercise(
        id = "u148_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s1_p2_m3_1", "吨", "dūn", "ton"),
            MatchPairItem("u148_s1_p2_m3_2", "发音", "fāyīn", "pengucapan"),
            MatchPairItem("u148_s1_p2_m3_3", "词汇", "cíhuì", "kosakata"),
            MatchPairItem("u148_s1_p2_m3_4", "读音", "dúyīn", "pelafalan bacaan")
        )
    ),

    Exercise(
        id = "u148_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ton",
        sentenceWithBlank = "吨 (________)",
        targetHanzi = "吨",
        targetPinyin = "dūn",
        correctAnswer = "dun",
        keyboardKeys = listOf("d", "u", "n", "f", "a", "y", "i", "c", "h", "o", "e", "g"),
        audioToSpeak = "吨"
    ),

    Exercise(
        id = "u148_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengucapan bahasa Mandarinnya sangat standar sehingga terdengar seperti penutur asli.",
        targetHanzi = "她 的 汉语 发音 非常 标准 动听 。",
        targetPinyin = "Tā de Hànyǔ fāyīn fēicháng biāozhǔn dòngtīng .",
        wordChips = listOf("她:Tā", "的:de", "汉语:Hànyǔ", "发音:fāyīn", "非常:fēicháng", "标准:biāozhǔn", "动听:dòngtīng", "。:."),
        correctAnswer = "她,的,汉语,发音,非常,标准,动听,。",
        illustrationRes = 0,
        audioToSpeak = "她的汉语发音非常标准动听。"
    ),

    Exercise(
        id = "u148_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 艘 货轮 一 次 可以 运载 五 千 吨 货物 。",
        targetPinyin = "Zhè sōu huòlún yí cì kěyǐ yùnzài wǔ qiān dūn huòwù .",
        targetTranslation = "Kapal kargo ini dalam sekali jalan dapat mengangkut lima ribu ton barang.",
        correctAnswer = "Zhè sōu huòlún yí cì kěyǐ yùnzài wǔ qiān dūn huòwù .\n这 艘 货轮 一 次 可以 运载 五 千 吨 货物 。",
        options = listOf(
            "Zhè sōu huòlún yí cì kěyǐ yùnzài wǔ qiān dūn huòwù .\n这 艘 货轮 一 次 可以 运载 五 千 吨 货物 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这艘货轮一次可以运载五千吨货物。"
    ),

    Exercise(
        id = "u148_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发音",
        targetPinyin = "fāyīn",
        targetTranslation = "pengucapan / melafalkan",
        correctAnswer = "pengucapan / melafalkan",
        audioToSpeak = "发音",
        pictureOptions = listOf(
            PictureOption("u148_s1_p2_opt7_1", "pengucapan / melafalkan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u148_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u148_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u148_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengucapan / melafalkan",
        sentenceWithBlank = "发音 (________)",
        targetHanzi = "发音",
        targetPinyin = "fāyīn",
        correctAnswer = "fayin",
        keyboardKeys = listOf("f", "a", "y", "i", "n", "d", "u", "c", "h", "o", "e", "g"),
        audioToSpeak = "发音"
    ),

    Exercise(
        id = "u148_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru mengoreksi pengucapan kami satu per satu di dalam kelas.",
        targetHanzi = "老师 在 课堂 上 逐个 纠正 发音 。",
        targetPinyin = "Lǎoshī zài kètáng shàng zhúgè jiūzhèng fāyīn .",
        wordChips = listOf("老师:Lǎoshī", "在:zài", "课堂:kètáng", "上:shàng", "逐个:zhúgè", "纠正:jiūzhèng", "发音:fāyīn", "。:."),
        correctAnswer = "老师,在,课堂,上,逐个,纠正,发音,。",
        audioToSpeak = "老师在课堂上逐个纠正发音。"
    ),

    Exercise(
        id = "u148_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 坚持 跟读 练习 ， 你 的 发音 会 越来越 自然 。",
        targetPinyin = "Měitiān jiānchí gēndú liànxí , nǐ de fāyīn huì yuèláiyuè zìrán .",
        targetTranslation = "Dengan tekun berlatih menirukan bacaan setiap hari, pengucapanmu akan semakin alami.",
        correctAnswer = "Měitiān jiānchí gēndú liànxí , nǐ de fāyīn huì yuèláiyuè zìrán .\n每天 坚持 跟读 练习 ， 你 的 发音 会 越来越 自然 。",
        options = listOf(
            "Měitiān jiānchí gēndú liànxí , nǐ de fāyīn huì yuèláiyuè zìrán .\n每天 坚持 跟读 练习 ， 你 的 发音 会 越来越 自然 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "每天坚持跟读练习，你的发音会越来越自然。"
    )
)
