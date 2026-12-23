package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage2Part1Exercises = listOf(
    Exercise(
        id = "u146_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲究",
        targetPinyin = "jiǎngjiu",
        targetTranslation = "teliti / mengutamakan detail",
        correctAnswer = "teliti / mengutamakan detail",
        audioToSpeak = "讲究",
        pictureOptions = listOf(
            PictureOption("u146_s2_p1_opt1_1", "teliti / mengutamakan detail", "", R.drawable.art_edu_notebook, true),
            PictureOption("u146_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u146_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar di universitas mengutamakan metode yang tepat dan pemikiran mandiri.",
        targetHanzi = "大学 学习 很 讲究 方法 和 独立 思考 。",
        targetPinyin = "Dàxué xuéxí hěn jiǎngjiu fāngfǎ hé dúlì sīkǎo .",
        wordChips = listOf("大学:Dàxué", "学习:xuéxí", "很:hěn", "讲究:jiǎngjiu", "方法:fāngfǎ", "和:hé", "独立:dúlì", "思考:sīkǎo", "。:."),
        correctAnswer = "大学,学习,很,讲究,方法,和,独立,思考,。",
        audioToSpeak = "大学学习很讲究方法和独立思考。"
    ),

    Exercise(
        id = "u146_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s2_p1_m3_1", "讲究", "jiǎngjiu", "mengutamakan detail"),
            MatchPairItem("u146_s2_p1_m3_2", "讲座", "jiǎngzuò", "kuliah umum / seminar"),
            MatchPairItem("u146_s2_p1_m3_3", "科研", "kēyán", "riset ilmiah"),
            MatchPairItem("u146_s2_p1_m3_4", "浏览", "liúlǎn", "menelusuri")
        )
    ),

    Exercise(
        id = "u146_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teliti / mengutamakan detail",
        sentenceWithBlank = "讲究 (________)",
        targetHanzi = "讲究",
        targetPinyin = "jiǎngjiu",
        correctAnswer = "jiangjiu",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "u", "z", "o", "k", "e", "l", "y"),
        audioToSpeak = "讲究"
    ),

    Exercise(
        id = "u146_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore ini ada seminar akademik di aula kampus yang sangat menarik.",
        targetHanzi = "今天 下午 礼堂 有 一 场 精彩 的 学术 讲座 。",
        targetPinyin = "Jīntiān xiàwǔ lǐtáng yǒu yì chǎng jīngcǎi de xuéshù jiǎngzuò .",
        wordChips = listOf("今天:Jīntiān", "下午:xiàwǔ", "礼堂:lǐtáng", "有:yǒu", "一:yì", "场:chǎng", "精彩:jīngcǎi", "的:de", "学术:xuéshù", "讲座:jiǎngzuò", "。:."),
        correctAnswer = "今天,下午,礼堂,有,一,场,精彩,的,学术,讲座,。",
        illustrationRes = 0,
        audioToSpeak = "今天下午礼堂有一场精彩的学术讲座。"
    ),

    Exercise(
        id = "u146_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 学术 文章 非常 讲究 逻辑 严谨 与 措辞 准确 。",
        targetPinyin = "Xiě xuéshù wénzhāng fēicháng jiǎngjiu luójí yánjǐn yǔ cuòcí zhǔnquè .",
        targetTranslation = "Menulis artikel akademik sangat mengutamakan logika ketat dan pilihan kata akurat.",
        correctAnswer = "Xiě xuéshù wénzhāng fēicháng jiǎngjiu luójí yánjǐn yǔ cuòcí zhǔnquè .\n写 学术 文章 非常 讲究 逻辑 严谨 与 措辞 准确 。",
        options = listOf(
            "Xiě xuéshù wénzhāng fēicháng jiǎngjiu luójí yánjǐn yǔ cuòcí zhǔnquè .\n写 学术 文章 非常 讲究 逻辑 严谨 与 措辞 准确 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "写学术文章非常讲究逻辑严谨与措辞准确。"
    ),

    Exercise(
        id = "u146_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲座",
        targetPinyin = "jiǎngzuò",
        targetTranslation = "kuliah umum / seminar",
        correctAnswer = "kuliah umum / seminar",
        audioToSpeak = "讲座",
        pictureOptions = listOf(
            PictureOption("u146_s2_p1_opt7_1", "kuliah umum / seminar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u146_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u146_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuliah umum / seminar",
        sentenceWithBlank = "讲座 (________)",
        targetHanzi = "讲座",
        targetPinyin = "jiǎngzuò",
        correctAnswer = "jiangzuo",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "z", "u", "o", "k", "e", "l", "y"),
        audioToSpeak = "讲座"
    ),

    Exercise(
        id = "u146_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sering menghadiri kuliah umum untuk memperluas wawasan ilmu pengetahuan.",
        targetHanzi = "我 经常 参加 讲座 拓宽 知识 视野 。",
        targetPinyin = "Wǒ jīngcháng cānjiā jiǎngzuò tuòkuān zhīshi shìyě .",
        wordChips = listOf("我:Wǒ", "经常:jīngcháng", "参加:cānjiā", "讲座:jiǎngzuò", "拓宽:tuòkuān", "知识:zhīshi", "视野:shìyě", "。:."),
        correctAnswer = "我,经常,参加,讲座,拓宽,知识,视野,。",
        audioToSpeak = "我经常参加讲座拓宽知识视野。"
    ),

    Exercise(
        id = "u146_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听 完 这 场 讲座 后 ， 大家 都 深受 启发 。",
        targetPinyin = "Tīng wán zhè chǎng jiǎngzuò hòu , dàjiā dōu shēnshòu qǐfā .",
        targetTranslation = "Setelah menyimak kuliah umum ini, semua orang merasa sangat terinspirasi.",
        correctAnswer = "Tīng wán zhè chǎng jiǎngzuò hòu , dàjiā dōu shēnshòu qǐfā .\n听 完 这 场 讲座 后 ， 大家 都 深受 启发 。",
        options = listOf(
            "Tīng wán zhè chǎng jiǎngzuò hòu , dàjiā dōu shēnshòu qǐfā .\n听 完 这 场 讲座 后 ， 大家 都 深受 启发 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "听完这场讲座后，大家都深受启发。"
    )
)

val bab146Stage2Part2Exercises = listOf(
    Exercise(
        id = "u146_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科研",
        targetPinyin = "kēyán",
        targetTranslation = "riset ilmiah",
        correctAnswer = "riset ilmiah",
        audioToSpeak = "科研",
        pictureOptions = listOf(
            PictureOption("u146_s2_p2_opt1_1", "riset ilmiah", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u146_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Universitas kami setiap tahun berinvestasi besar untuk mendukung proyek riset ilmiah.",
        targetHanzi = "学校 每年 投入 大量 经费 支持 科研 项目 。",
        targetPinyin = "Xuéxiào měinián tóurù dàliàng jīngfèi zhīchí kēyán xiàngmù .",
        wordChips = listOf("学校:Xuéxiào", "每年:měinián", "投入:tóurù", "大量:dàliàng", "经费:jīngfèi", "支持:zhīchí", "科研:kēyán", "项目:xiàngmù", "。:."),
        correctAnswer = "学校,每年,投入,大量,经费,支持,科研,项目,。",
        audioToSpeak = "学校每年投入大量经费支持科研项目。"
    ),

    Exercise(
        id = "u146_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s2_p2_m3_1", "科研", "kēyán", "riset ilmiah"),
            MatchPairItem("u146_s2_p2_m3_2", "浏览", "liúlǎn", "menelusuri"),
            MatchPairItem("u146_s2_p2_m3_3", "讲座", "jiǎngzuò", "seminar"),
            MatchPairItem("u146_s2_p2_m3_4", "讲究", "jiǎngjiu", "mengutamakan detail")
        )
    ),

    Exercise(
        id = "u146_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "riset ilmiah",
        sentenceWithBlank = "科研 (________)",
        targetHanzi = "科研",
        targetPinyin = "kēyán",
        correctAnswer = "keyan",
        keyboardKeys = listOf("k", "e", "y", "a", "n", "l", "i", "u", "j", "g", "z", "o"),
        audioToSpeak = "科研"
    ),

    Exercise(
        id = "u146_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum rapat dimulai, saya menelusuri ringkasan makalah terbaru terlebih dahulu.",
        targetHanzi = "开会 前 ， 我 先 浏览 了 最新 论文 摘要 。",
        targetPinyin = "Kāihuì qián , wǒ xiān liúlǎn le zuìxīn lùnwén zhāiyào .",
        wordChips = listOf("开会:Kāihuì", "前:qián", "，:,", "我:wǒ", "先:xiān", "浏览:liúlǎn", "了:le", "最新:zuìxīn", "论文:lùnwén", "摘要:zhāiyào", "。:."),
        correctAnswer = "开会,前,，,我,先,浏览,了,最新,论文,摘要,。",
        illustrationRes = 0,
        audioToSpeak = "开会前，我先浏览了最新论文摘要。"
    ),

    Exercise(
        id = "u146_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从事 科研 工作 需要 耐心 、 专注 与 团队 协作 。",
        targetPinyin = "Cóngshì kēyán gōngzuò xūyào nàixīn , zhuānzhù yǔ tuánduì xiézuò .",
        targetTranslation = "Menekuni pekerjaan riset ilmiah membutuhkan kesabaran, fokus, dan kerja sama tim.",
        correctAnswer = "Cóngshì kēyán gōngzuò xūyào nàixīn , zhuānzhù yǔ tuánduì xiézuò .\n从事 科研 工作 需要 耐心 、 专注 与 团队 协作 。",
        options = listOf(
            "Cóngshì kēyán gōngzuò xūyào nàixīn , zhuānzhù yǔ tuánduì xiézuò .\n从事 科研 工作 需要 耐心 、 专注 与 团队 协作 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "从事科研工作需要耐心、专注与团队协作。"
    ),

    Exercise(
        id = "u146_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浏览",
        targetPinyin = "liúlǎn",
        targetTranslation = "menelusuri / membaca cepat",
        correctAnswer = "menelusuri / membaca cepat",
        audioToSpeak = "浏览",
        pictureOptions = listOf(
            PictureOption("u146_s2_p2_opt7_1", "menelusuri / membaca cepat", "", R.drawable.art_digi_internet, true),
            PictureOption("u146_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u146_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menelusuri / membaca cepat",
        sentenceWithBlank = "浏览 (________)",
        targetHanzi = "浏览",
        targetPinyin = "liúlǎn",
        correctAnswer = "liulan",
        keyboardKeys = listOf("l", "i", "u", "a", "n", "k", "e", "y", "j", "g", "z", "o"),
        audioToSpeak = "浏览"
    ),

    Exercise(
        id = "u146_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pagi saya menelusuri situs berita akademik untuk mengikuti tren terbaru.",
        targetHanzi = "我 每天 早上 浏览 学术 网站 了解 动态 。",
        targetPinyin = "Wǒ měitiān zǎoshang liúlǎn xuéshù wǎngzhàn liǎojiě dòngtài .",
        wordChips = listOf("我:Wǒ", "每天:měitiān", "早上:zǎoshang", "浏览:liúlǎn", "学术:xuéshù", "网站:wǎngzhàn", "了解:liǎojiě", "动态:dòngtài", "。:."),
        correctAnswer = "我,每天,早上,浏览,学术,网站,了解,动态,。",
        audioToSpeak = "我每天早上浏览学术网站了解动态。"
    ),

    Exercise(
        id = "u146_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "先 快速 浏览 全文 ， 再 仔细 研读 重点 段落 。",
        targetPinyin = "Xiān kuàisù liúlǎn quánwén , zài zǐxì yándú zhòngdiǎn duànluò .",
        targetTranslation = "Telusuri cepat seluruh teks terlebih dahulu, lalu pelajari paragraf inti dengan saksama.",
        correctAnswer = "Xiān kuàisù liúlǎn quánwén , zài zǐxì yándú zhòngdiǎn duànluò .\n先 快速 浏览 全文 ， 再 仔细 研读 重点 段落 。",
        options = listOf(
            "Xiān kuàisù liúlǎn quánwén , zài zǐxì yándú zhòngdiǎn duànluò .\n先 快速 浏览 全文 ， 再 仔细 研读 重点 段落 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "先快速浏览全文，再仔细研读重点段落。"
    )
)
