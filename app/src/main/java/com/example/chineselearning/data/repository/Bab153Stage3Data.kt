package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage3Part1Exercises = listOf(
    Exercise(
        id = "u153_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难得",
        targetPinyin = "nándé",
        targetTranslation = "langka / sulit didapat",
        correctAnswer = "langka / sulit didapat",
        audioToSpeak = "难得",
        pictureOptions = listOf(
            PictureOption("u153_s3_p1_opt1_1", "langka / sulit didapat", "", R.drawable.art_etq_gift, true),
            PictureOption("u153_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesempatan belajar bersama para ahli internasional ini sungguh langka dan berharga.",
        targetHanzi = "这 次 向 专家 学习 的 机会 非常 难得 。",
        targetPinyin = "Zhè cì xiàng zhuānjiā xuéxí de jīhuì fēicháng nándé .",
        wordChips = listOf("这:Zhè", "次:cì", "向:xiàng", "专家:zhuānjiā", "学习:xuéxí", "的:de", "机会:jīhuì", "非常:fēicháng", "难得:nándé", "。:."),
        correctAnswer = "这,次,向,专家,学习,的,机会,非常,难得,。",
        audioToSpeak = "这次向专家学习的机会非常难得。"
    ),

    Exercise(
        id = "u153_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s3_p1_m3_1", "难得", "nándé", "langka / sulit didapat"),
            MatchPairItem("u153_s3_p1_m3_2", "平", "píng", "datar / rata"),
            MatchPairItem("u153_s3_p1_m3_3", "平衡", "pínghéng", "seimbang"),
            MatchPairItem("u153_s3_p1_m3_4", "平均", "píngjūn", "rata-rata")
        )
    ),

    Exercise(
        id = "u153_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langka / sulit didapat",
        sentenceWithBlank = "难得 (________)",
        targetHanzi = "难得",
        targetPinyin = "nándé",
        correctAnswer = "nande",
        keyboardKeys = listOf("n", "a", "d", "e", "p", "i", "g", "h", "j", "u", "s", "o"),
        audioToSpeak = "难得"
    ),

    Exercise(
        id = "u153_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permukaan meja percobaan ini sangat datar sehingga alat ukur berdiri stabil.",
        targetHanzi = "实验 桌 表面 很 平 ， 仪器 放 得 很 稳 。",
        targetPinyin = "Shíyàn zhuō biǎomiàn hěn píng , yíqì fàng de hěn wěn .",
        wordChips = listOf("实验:Shíyàn", "桌:zhuō", "表面:biǎomiàn", "很:hěn", "平:píng", "，:,", "仪器:yíqì", "放:fàng", "得:de", "很:hěn", "稳:wěn", "。:."),
        correctAnswer = "实验,桌,表面,很,平,，,仪器,放,得,很,稳,。",
        illustrationRes = 0,
        audioToSpeak = "实验桌表面很平，仪器放得很稳。"
    ),

    Exercise(
        id = "u153_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 朋友 难得 相聚 ， 我们 畅谈 了 一 整个 下午 。",
        targetPinyin = "Lǎo péngyou nándé xiāngjù , wǒmen chàngtán le yì zhěnggè xiàwǔ .",
        targetTranslation = "Teman lama jarang-jarang bertemu, kami berbincang hangat sepanjang sore.",
        correctAnswer = "Lǎo péngyou nándé xiāngjù , wǒmen chàngtán le yì zhěnggè xiàwǔ .\n老 朋友 难得 相聚 ， 我们 畅谈 了 一 整个 下午 。",
        options = listOf(
            "Lǎo péngyou nándé xiāngjù , wǒmen chàngtán le yì zhěnggè xiàwǔ .\n老 朋友 难得 相聚 ， 我们 畅谈 了 一 整个 下午 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "老朋友难得相聚，我们畅谈了一整个下午。"
    ),

    Exercise(
        id = "u153_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平",
        targetPinyin = "píng",
        targetTranslation = "datar / rata",
        correctAnswer = "datar / rata",
        audioToSpeak = "平",
        pictureOptions = listOf(
            PictureOption("u153_s3_p1_opt7_1", "datar / rata", "", R.drawable.art_fam_table, true),
            PictureOption("u153_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u153_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u153_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "datar / rata",
        sentenceWithBlank = "平 (________)",
        targetHanzi = "平",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "d", "e", "h", "j", "u", "s", "o"),
        audioToSpeak = "平"
    ),

    Exercise(
        id = "u153_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertandingan sepak bola hari ini berakhir seri dengan skor dua sama.",
        targetHanzi = "今天 的 比赛 两 队 踢 成 了 平 局 。",
        targetPinyin = "Jīntiān de bǐsài liǎng duì tī chéng le píng jú .",
        wordChips = listOf("今天:Jīntiān", "的:de", "比赛:bǐsài", "两:liǎng", "队:duì", "踢:tī", "成:chéng", "了:le", "平:píng", "局:jú", "。:."),
        correctAnswer = "今天,的,比赛,两,队,踢,成,了,平,局,。",
        audioToSpeak = "今天的比赛两队踢成了平局。"
    ),

    Exercise(
        id = "u153_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 修 的 柏油 路 又 宽 又 平 ， 骑车 非常 舒适 。",
        targetPinyin = "Xīn xiū de bǎiyóu lù yòu kuān yòu píng , qíchē fēicháng shūshì .",
        targetTranslation = "Jalan aspal yang baru dibangun itu lebar dan rata, sangat nyaman untuk bersepeda.",
        correctAnswer = "Xīn xiū de bǎiyóu lù yòu kuān yòu píng , qíchē fēicháng shūshì .\n新 修 的 柏油 路 又 宽 又 平 ， 骑车 非常 舒适 。",
        options = listOf(
            "Xīn xiū de bǎiyóu lù yòu kuān yòu píng , qíchē fēicháng shūshì .\n新 修 的 柏油 路 又 宽 又 平 ， 骑车 非常 舒适 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "新修的柏油路又宽又平，骑车非常舒适。"
    )
)

val bab153Stage3Part2Exercises = listOf(
    Exercise(
        id = "u153_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平衡",
        targetPinyin = "pínghéng",
        targetTranslation = "seimbang / menyeimbangkan",
        correctAnswer = "seimbang / menyeimbangkan",
        audioToSpeak = "平衡",
        pictureOptions = listOf(
            PictureOption("u153_s3_p2_opt1_1", "seimbang / menyeimbangkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u153_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga keseimbangan antara belajar dan istirahat membuat kita tetap bersemangat.",
        targetHanzi = "保持 学习 与 休息 的 平衡 非常 重要 。",
        targetPinyin = "Bǎochí xuéxí yǔ xiūxi de pínghéng fēicháng zhòngyào .",
        wordChips = listOf("保持:Bǎochí", "学习:xuéxí", "与:yǔ", "休息:xiūxi", "的:de", "平衡:pínghéng", "非常:fēicháng", "重要:zhòngyào", "。:."),
        correctAnswer = "保持,学习,与,休息,的,平衡,非常,重要,。",
        audioToSpeak = "保持学习与休息的平衡非常重要。"
    ),

    Exercise(
        id = "u153_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s3_p2_m3_1", "平衡", "pínghéng", "seimbang"),
            MatchPairItem("u153_s3_p2_m3_2", "平均", "píngjūn", "rata-rata"),
            MatchPairItem("u153_s3_p2_m3_3", "难得", "nándé", "langka"),
            MatchPairItem("u153_s3_p2_m3_4", "平", "píng", "datar / rata")
        )
    ),

    Exercise(
        id = "u153_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seimbang / menyeimbangkan",
        sentenceWithBlank = "平衡 (________)",
        targetHanzi = "平衡",
        targetPinyin = "pínghéng",
        correctAnswer = "pingheng",
        keyboardKeys = listOf("p", "i", "n", "g", "h", "e", "j", "u", "a", "d", "s", "o"),
        audioToSpeak = "平衡"
    ),

    Exercise(
        id = "u153_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nilai rata-rata kelas kami pada ujian matematika kali ini mencapai sembilan puluh.",
        targetHanzi = "这次 数学 考试 全班 平均 分 达到 九十 。",
        targetPinyin = "Zhècì shùxué kǎoshì quánbān píngjūn fēn dádào jiǔshí .",
        wordChips = listOf("这次:Zhècì", "数学:shùxué", "考试:kǎoshì", "全班:quánbān", "平均:píngjūn", "分:fēn", "达到:dádào", "九十:jiǔshí", "。:."),
        correctAnswer = "这次,数学,考试,全班,平均,分,达到,九十,。",
        illustrationRes = 0,
        audioToSpeak = "这次数学考试全班平均分达到九十。"
    ),

    Exercise(
        id = "u153_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 森林 湿地 有助于 维护 大自然 的 生态 平衡 。",
        targetPinyin = "Bǎohù sēnlín shīdì yǒuzhùyú wéihù dàzìrán de shēngtài pínghéng .",
        targetTranslation = "Melindungi hutan dan lahan basah membantu menjaga keseimbangan ekologi alam.",
        correctAnswer = "Bǎohù sēnlín shīdì yǒuzhùyú wéihù dàzìrán de shēngtài pínghéng .\n保护 森林 湿地 有助于 维护 大自然 的 生态 平衡 。",
        options = listOf(
            "Bǎohù sēnlín shīdì yǒuzhùyú wéihù dàzìrán de shēngtài pínghéng .\n保护 森林 湿地 有助于 维护 大自然 的 生态 平衡 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "保护森林湿地有助于维护大自然的生态平衡。"
    ),

    Exercise(
        id = "u153_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        targetTranslation = "rata-rata",
        correctAnswer = "rata-rata",
        audioToSpeak = "平均",
        pictureOptions = listOf(
            PictureOption("u153_s3_p2_opt7_1", "rata-rata", "", R.drawable.art_work_clipboard, true),
            PictureOption("u153_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u153_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rata-rata",
        sentenceWithBlank = "平均 (________)",
        targetHanzi = "平均",
        targetPinyin = "píngjūn",
        correctAnswer = "pingjun",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "u", "h", "e", "a", "d", "s", "o"),
        audioToSpeak = "平均"
    ),

    Exercise(
        id = "u153_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia rata-rata membaca buku berbahasa Mandarin selama satu jam setiap hari.",
        targetHanzi = "她 每天 平均 阅读 一 小时 中文 书 。",
        targetPinyin = "Tā měitiān píngjūn yuèdú yì xiǎoshí Zhōngwén shū .",
        wordChips = listOf("她:Tā", "每天:měitiān", "平均:píngjūn", "阅读:yuèdú", "一:yì", "小时:xiǎoshí", "中文:Zhōngwén", "书:shū", "。:."),
        correctAnswer = "她,每天,平均,阅读,一,小时,中文,书,。",
        audioToSpeak = "她每天平均阅读一小时中文书。"
    ),

    Exercise(
        id = "u153_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 把 任务 平均 分配 给 四 个 小组 共同 完成 。",
        targetPinyin = "Wǒmen bǎ rènwu píngjūn fēnpèi gěi sì ge xiǎozǔ gòngtóng wánchéng .",
        targetTranslation = "Kami membagi tugas secara merata kepada empat kelompok untuk diselesaikan bersama.",
        correctAnswer = "Wǒmen bǎ rènwu píngjūn fēnpèi gěi sì ge xiǎozǔ gòngtóng wánchéng .\n我们 把 任务 平均 分配 给 四 个 小组 共同 完成 。",
        options = listOf(
            "Wǒmen bǎ rènwu píngjūn fēnpèi gěi sì ge xiǎozǔ gòngtóng wánchéng .\n我们 把 任务 平均 分配 给 四 个 小组 共同 完成 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "我们把任务平均分配给四个小组共同完成。"
    )
)
