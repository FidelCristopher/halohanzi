package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage3Part1Exercises = listOf(
    Exercise(
        id = "u149_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        targetTranslation = "pandangan / gagasan",
        correctAnswer = "pandangan / gagasan",
        audioToSpeak = "观念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p1_opt1_1", "pandangan / gagasan", "", R.drawable.art_log_question, true),
            PictureOption("u149_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u149_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seiring perkembangan zaman, pandangan konsumsi masyarakat terus diperbarui.",
        targetHanzi = "随着 时代 发展 ， 人们 的 消费 观念 不断 更新 。",
        targetPinyin = "Suízhe shídài fāzhǎn , rénmen de xiāofèi guānniàn búduàn gēngxīn .",
        wordChips = listOf("随着:Suízhe", "时代:shídài", "发展:fāzhǎn", "，:,", "人们:rénmen", "的:de", "消费:xiāofèi", "观念:guānniàn", "不断:búduàn", "更新:gēngxīn", "。:."),
        correctAnswer = "随着,时代,发展,，,人们,的,消费,观念,不断,更新,。",
        audioToSpeak = "随着时代发展，人们的消费观念不断更新。"
    ),

    Exercise(
        id = "u149_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s3_p1_m3_1", "观念", "guānniàn", "pandangan / gagasan"),
            MatchPairItem("u149_s3_p1_m3_2", "过分", "guòfèn", "berlebihan"),
            MatchPairItem("u149_s3_p1_m3_3", "纪念", "jìniàn", "memperingati / kenangan"),
            MatchPairItem("u149_s3_p1_m3_4", "结论", "jiélùn", "kesimpulan")
        )
    ),

    Exercise(
        id = "u149_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pandangan / gagasan",
        sentenceWithBlank = "观念 (________)",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        correctAnswer = "guannian",
        keyboardKeys = listOf("g", "u", "a", "n", "i", "o", "f", "e", "j", "l", "h", "s"),
        audioToSpeak = "观念"
    ),

    Exercise(
        id = "u149_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan terlalu cemas menghadapi hasil ujian, tetaplah tenang dan fokus.",
        targetHanzi = "不要 过分 担心 考试 结果 ， 保持 冷静 。",
        targetPinyin = "Búyào guòfèn dānxīn kǎoshì jiéguǒ , bǎochí lěngjìng .",
        wordChips = listOf("不要:Búyào", "过分:guòfèn", "担心:dānxīn", "考试:kǎoshì", "结果:jiéguǒ", "，:,", "保持:bǎochí", "冷静:lěngjìng", "。:."),
        correctAnswer = "不要,过分,担心,考试,结果,，,保持,冷静,。",
        illustrationRes = 0,
        audioToSpeak = "不要过分担心考试结果，保持冷静。"
    ),

    Exercise(
        id = "u149_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 时间 观念 很 强 ， 赴约 从不 迟到 。",
        targetPinyin = "Tā de shíjiān guānniàn hěn qiáng , fùyuē cóngbù chídào .",
        targetTranslation = "Kesadaran waktunya sangat kuat, dia tidak pernah terlambat memenuhi janji.",
        correctAnswer = "Tā de shíjiān guānniàn hěn qiáng , fùyuē cóngbù chídào .\n他 的 时间 观念 很 强 ， 赴约 从不 迟到 。",
        options = listOf(
            "Tā de shíjiān guānniàn hěn qiáng , fùyuē cóngbù chídào .\n他 的 时间 观念 很 强 ， 赴约 从不 迟到 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "他的时间观念很强，赴约从不迟到。"
    ),

    Exercise(
        id = "u149_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过分",
        targetPinyin = "guòfèn",
        targetTranslation = "berlebihan",
        correctAnswer = "berlebihan",
        audioToSpeak = "过分",
        pictureOptions = listOf(
            PictureOption("u149_s3_p1_opt7_1", "berlebihan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u149_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u149_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan",
        sentenceWithBlank = "过分 (________)",
        targetHanzi = "过分",
        targetPinyin = "guòfèn",
        correctAnswer = "guofen",
        keyboardKeys = listOf("g", "u", "o", "f", "e", "n", "a", "i", "j", "l", "h", "s"),
        audioToSpeak = "过分"
    ),

    Exercise(
        id = "u149_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengkritik seseorang secara berlebihan tidak membantu menyelesaikan masalah.",
        targetHanzi = "过分 批评 别人 并 不 能 解决 问题 。",
        targetPinyin = "Guòfèn pīpíng biérén bìng bù néng jiějué wèntí .",
        wordChips = listOf("过分:Guòfèn", "批评:pīpíng", "别人:biérén", "并:bìng", "不:bù", "能:néng", "解决:jiějué", "问题:wèntí", "。:."),
        correctAnswer = "过分,批评,别人,并,不,能,解决,问题,。",
        audioToSpeak = "过分批评别人并不能解决问题。"
    ),

    Exercise(
        id = "u149_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 应当 保持 开放 观念 ， 不要 过分 固执己见 。",
        targetPinyin = "Wǒmen yīngdāng bǎochí kāifàng guānniàn , búyào guòfèn gùzhíjǐjiàn .",
        targetTranslation = "Kita hendaknya menjaga pandangan terbuka dan tidak bersikeras secara berlebihan.",
        correctAnswer = "Wǒmen yīngdāng bǎochí kāifàng guānniàn , búyào guòfèn gùzhíjǐjiàn .\n我们 应当 保持 开放 观念 ， 不要 过分 固执己见 。",
        options = listOf(
            "Wǒmen yīngdāng bǎochí kāifàng guānniàn , búyào guòfèn gùzhíjǐjiàn .\n我们 应当 保持 开放 观念 ， 不要 过分 固执己见 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "我们应当保持开放观念，不要过分固执己见。"
    )
)

val bab149Stage3Part2Exercises = listOf(
    Exercise(
        id = "u149_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念",
        targetPinyin = "jìniàn",
        targetTranslation = "memperingati / kenangan",
        correctAnswer = "memperingati / kenangan",
        audioToSpeak = "纪念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p2_opt1_1", "memperingati / kenangan", "", R.drawable.art_etq_gift, true),
            PictureOption("u149_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u149_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berfoto bersama di depan gerbang kampus untuk mengenang masa kuliah.",
        targetHanzi = "我们 在 校门 前 合影 留作 纪念 。",
        targetPinyin = "Wǒmen zài xiàomén qián héyǐng liúzuò jìniàn .",
        wordChips = listOf("我们:Wǒmen", "在:zài", "校门:xiàomén", "前:qián", "合影:héyǐng", "留作:liúzuò", "纪念:jìniàn", "。:."),
        correctAnswer = "我们,在,校门,前,合影,留作,纪念,。",
        audioToSpeak = "我们在校门前合影留作纪念。"
    ),

    Exercise(
        id = "u149_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s3_p2_m3_1", "纪念", "jìniàn", "memperingati / kenangan"),
            MatchPairItem("u149_s3_p2_m3_2", "结论", "jiélùn", "kesimpulan"),
            MatchPairItem("u149_s3_p2_m3_3", "观念", "guānniàn", "pandangan"),
            MatchPairItem("u149_s3_p2_m3_4", "过分", "guòfèn", "berlebihan")
        )
    ),

    Exercise(
        id = "u149_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperingati / kenangan",
        sentenceWithBlank = "纪念 (________)",
        targetHanzi = "纪念",
        targetPinyin = "jìniàn",
        correctAnswer = "jinian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "l", "u", "g", "o", "f", "h", "s"),
        audioToSpeak = "纪念"
    ),

    Exercise(
        id = "u149_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan tergesa-gesa menarik kesimpulan sebelum seluruh bukti terkumpul lengkap.",
        targetHanzi = "证据 齐全 前 ， 不要 急着 下 结论 。",
        targetPinyin = "Zhèngjù qíquán qián , búyào jízhe xià jiélùn .",
        wordChips = listOf("证据:Zhèngjù", "齐全:qíquán", "前:qián", "，:,", "不要:búyào", "急着:jízhe", "下:xià", "结论:jiélùn", "。:."),
        correctAnswer = "证据,齐全,前,，,不要,急着,下,结论,。",
        illustrationRes = 0,
        audioToSpeak = "证据齐全前，不要急着下结论。"
    ),

    Exercise(
        id = "u149_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 枚 精致 的 徽章 是 建校 百 年 纪念 品 。",
        targetPinyin = "Zhè méi jīngzhì de huīzhāng shì jiànxiào bǎi nián jìniàn pǐn .",
        targetTranslation = "Lencana indah ini adalah suvenir peringatan seratus tahun berdirinya universitas.",
        correctAnswer = "Zhè méi jīngzhì de huīzhāng shì jiànxiào bǎi nián jìniàn pǐn .\n这 枚 精致 的 徽章 是 建校 百 年 纪念 品 。",
        options = listOf(
            "Zhè méi jīngzhì de huīzhāng shì jiànxiào bǎi nián jìniàn pǐn .\n这 枚 精致 的 徽章 是 建校 百 年 纪念 品 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这枚精致的徽章是建校百年纪念品。"
    ),

    Exercise(
        id = "u149_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        targetTranslation = "kesimpulan",
        correctAnswer = "kesimpulan",
        audioToSpeak = "结论",
        pictureOptions = listOf(
            PictureOption("u149_s3_p2_opt7_1", "kesimpulan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u149_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u149_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesimpulan",
        sentenceWithBlank = "结论 (________)",
        targetHanzi = "结论",
        targetPinyin = "jiélùn",
        correctAnswer = "jielun",
        keyboardKeys = listOf("j", "i", "e", "l", "u", "n", "a", "g", "o", "f", "h", "s"),
        audioToSpeak = "结论"
    ),

    Exercise(
        id = "u149_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diskusi panjang, seluruh tim akhirnya mencapai kesimpulan yang sama.",
        targetHanzi = "讨论 后 ， 大家 得出 了 一致 的 结论 。",
        targetPinyin = "Tǎolùn hòu , dàjiā déchū le yízhì de jiélùn .",
        wordChips = listOf("讨论:Tǎolùn", "后:hòu", "，:,", "大家:dàjiā", "得出:déchū", "了:le", "一致:yízhì", "的:de", "结论:jiélùn", "。:."),
        correctAnswer = "讨论,后,，,大家,得出,了,一致,的,结论,。",
        audioToSpeak = "讨论后，大家得出了一致的结论。"
    ),

    Exercise(
        id = "u149_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 科学 实验 的 结论 已经 经过 多 次 验证 。",
        targetPinyin = "Zhè xiàng kēxué shíyàn de jiélùn yǐjīng jīngguò duō cì yànzhèng .",
        targetTranslation = "Kesimpulan eksperimen ilmiah ini telah melewati verifikasi berkali-kali.",
        correctAnswer = "Zhè xiàng kēxué shíyàn de jiélùn yǐjīng jīngguò duō cì yànzhèng .\n这 项 科学 实验 的 结论 已经 经过 多 次 验证 。",
        options = listOf(
            "Zhè xiàng kēxué shíyàn de jiélùn yǐjīng jīngguò duō cì yànzhèng .\n这 项 科学 实验 的 结论 已经 经过 多 次 验证 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项科学实验的结论已经经过多次验证。"
    )
)
