package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage2Part1Exercises = listOf(
    Exercise(
        id = "u148_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻",
        targetPinyin = "fān",
        targetTranslation = "membalik / menerjemahkan",
        correctAnswer = "membalik / menerjemahkan",
        audioToSpeak = "翻",
        pictureOptions = listOf(
            PictureOption("u148_s2_p1_opt1_1", "membalik / menerjemahkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u148_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong balik buku pelajaran ke halaman tiga puluh dua sekarang.",
        targetHanzi = "请 大家 把 课本 翻 到 第三十二 页 。",
        targetPinyin = "Qǐng dàjiā bǎ kèběn fān dào dìsānshí'èr yè .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "把:bǎ", "课本:kèběn", "翻:fān", "到:dào", "第三十二:dìsānshí'èr", "页:yè", "。:."),
        correctAnswer = "请,大家,把,课本,翻,到,第三十二,页,。",
        audioToSpeak = "请大家把课本翻到第三十二页。"
    ),

    Exercise(
        id = "u148_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s2_p1_m3_1", "翻", "fān", "membalik / menerjemahkan"),
            MatchPairItem("u148_s2_p1_m3_2", "歌词", "gēcí", "lirik lagu"),
            MatchPairItem("u148_s2_p1_m3_3", "届", "jiè", "satuan angkatan / edisi"),
            MatchPairItem("u148_s2_p1_m3_4", "录音", "lùyīn", "merekam / rekaman")
        )
    ),

    Exercise(
        id = "u148_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membalik / menerjemahkan",
        sentenceWithBlank = "翻 (________)",
        targetHanzi = "翻",
        targetPinyin = "fān",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "c", "i", "j", "l", "u", "y", "o"),
        audioToSpeak = "翻"
    ),

    Exercise(
        id = "u148_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lirik lagu berbahasa Mandarin ini sangat puitis dan mudah dihafalkan.",
        targetHanzi = "这 首 中文 歌 的 歌词 非常 优美 。",
        targetPinyin = "Zhè shǒu Zhōngwén gē de gēcí fēicháng yōuměi .",
        wordChips = listOf("这:Zhè", "首:shǒu", "中文:Zhōngwén", "歌:gē", "的:de", "歌词:gēcí", "非常:fēicháng", "优美:yōuměi", "。:."),
        correctAnswer = "这,首,中文,歌,的,歌词,非常,优美,。",
        illustrationRes = 0,
        audioToSpeak = "这首中文歌的歌词非常优美。"
    ),

    Exercise(
        id = "u148_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 把 这 首 诗歌 翻 成 了 流畅 的 印尼语 。",
        targetPinyin = "Tā bǎ zhè shǒu shīgē fān chéng le liúchàng de Yìnníyǔ .",
        targetTranslation = "Dia menerjemahkan puisi ini menjadi bahasa Indonesia yang mengalir indah.",
        correctAnswer = "Tā bǎ zhè shǒu shīgē fān chéng le liúchàng de Yìnníyǔ .\n她 把 这 首 诗歌 翻 成 了 流畅 的 印尼语 。",
        options = listOf(
            "Tā bǎ zhè shǒu shīgē fān chéng le liúchàng de Yìnníyǔ .\n她 把 这 首 诗歌 翻 成 了 流畅 的 印尼语 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "她把这首诗歌翻成了流畅的印尼语。"
    ),

    Exercise(
        id = "u148_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌词",
        targetPinyin = "gēcí",
        targetTranslation = "lirik lagu",
        correctAnswer = "lirik lagu",
        audioToSpeak = "歌词",
        pictureOptions = listOf(
            PictureOption("u148_s2_p1_opt7_1", "lirik lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u148_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u148_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u148_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lirik lagu",
        sentenceWithBlank = "歌词 (________)",
        targetHanzi = "歌词",
        targetPinyin = "gēcí",
        correctAnswer = "geci",
        keyboardKeys = listOf("g", "e", "c", "i", "f", "a", "n", "j", "l", "u", "y", "o"),
        audioToSpeak = "歌词"
    ),

    Exercise(
        id = "u148_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar menyanyi sambil membaca lirik lagu sangat menyenangkan dan efektif.",
        targetHanzi = "边 听 歌 边 看 歌词 很有趣 。",
        targetPinyin = "Biān tīng gē biān kàn gēcí hěnyǒuqù .",
        wordChips = listOf("边:Biān", "听:tīng", "歌:gē", "边:biān", "看:kàn", "歌词:gēcí", "很有趣:hěnyǒuqù", "。:."),
        correctAnswer = "边,听,歌,边,看,歌词,很有趣,。",
        audioToSpeak = "边听歌边看歌词很有趣。"
    ),

    Exercise(
        id = "u148_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 把 这 首 经典 老歌 的 歌词 全部 背 下来 了 。",
        targetPinyin = "Wǒ yǐjīng bǎ zhè shǒu jīngdiǎn lǎogē de gēcí quánbù bèi xiàlái le .",
        targetTranslation = "Saya sudah menghafal seluruh lirik lagu klasik ini di luar kepala.",
        correctAnswer = "Wǒ yǐjīng bǎ zhè shǒu jīngdiǎn lǎogē de gēcí quánbù bèi xiàlái le .\n我 已经 把 这 首 经典 老歌 的 歌词 全部 背 下来 了 。",
        options = listOf(
            "Wǒ yǐjīng bǎ zhè shǒu jīngdiǎn lǎogē de gēcí quánbù bèi xiàlái le .\n我 已经 把 这 首 经典 老歌 的 歌词 全部 背 下来 了 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "我已经把这首经典老歌的歌词全部背下来了。"
    )
)

val bab148Stage2Part2Exercises = listOf(
    Exercise(
        id = "u148_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "届",
        targetPinyin = "jiè",
        targetTranslation = "satuan angkatan / edisi",
        correctAnswer = "satuan angkatan / edisi",
        audioToSpeak = "届",
        pictureOptions = listOf(
            PictureOption("u148_s2_p2_opt1_1", "satuan angkatan / edisi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u148_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u148_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lomba pidato bahasa Mandarin edisi kesepuluh menarik banyak peserta internasional.",
        targetHanzi = "第十 届 汉语 演讲 比赛 吸引 了 许多 选手 。",
        targetPinyin = "Dìshí jiè Hànyǔ yǎnjiǎng bǐsài xīyǐn le xǔduō xuǎnshǒu .",
        wordChips = listOf("第十:Dìshí", "届:jiè", "汉语:Hànyǔ", "演讲:yǎnjiǎng", "比赛:bǐsài", "吸引:xīyǐn", "了:le", "许多:xǔduō", "选手:xuǎnshǒu", "。:."),
        correctAnswer = "第十,届,汉语,演讲,比赛,吸引,了,许多,选手,。",
        audioToSpeak = "第十届汉语演讲比赛吸引了许多选手。"
    ),

    Exercise(
        id = "u148_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s2_p2_m3_1", "届", "jiè", "satuan edisi / angkatan"),
            MatchPairItem("u148_s2_p2_m3_2", "录音", "lùyīn", "merekam / rekaman"),
            MatchPairItem("u148_s2_p2_m3_3", "翻", "fān", "membalik / terjemah"),
            MatchPairItem("u148_s2_p2_m3_4", "歌词", "gēcí", "lirik lagu")
        )
    ),

    Exercise(
        id = "u148_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan angkatan / edisi",
        sentenceWithBlank = "届 (________)",
        targetHanzi = "届",
        targetPinyin = "jiè",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "l", "u", "y", "n", "f", "a", "g", "c", "o"),
        audioToSpeak = "届"
    ),

    Exercise(
        id = "u148_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya merekam bacaan saya sendiri lalu mendengarkannya ulang untuk memeriksa nada.",
        targetHanzi = "我 用 手机 录音 来 检查 自己 的 声调 。",
        targetPinyin = "Wǒ yòng shǒujī lùyīn lái jiǎnchá zìjǐ de shēngdiào .",
        wordChips = listOf("我:Wǒ", "用:yòng", "手机:shǒujī", "录音:lùyīn", "来:lái", "检查:jiǎnchá", "自己:zìjǐ", "的:de", "声调:shēngdiào", "。:."),
        correctAnswer = "我,用,手机,录音,来,检查,自己,的,声调,。",
        illustrationRes = 0,
        audioToSpeak = "我用手机录音来检查自己的声调。"
    ),

    Exercise(
        id = "u148_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 届 毕业生 表现 非常 出色 ， 深受 用人 单位 欢迎 。",
        targetPinyin = "Zhè jiè bìyèshēng biǎoxiàn fēicháng chūsè , shēnshòu yòngrén dānwèi huānyíng .",
        targetTranslation = "Lulusan angkatan ini tampil sangat cemerlang dan disambut baik oleh perusahaan.",
        correctAnswer = "Zhè jiè bìyèshēng biǎoxiàn fēicháng chūsè , shēnshòu yòngrén dānwèi huānyíng .\n这 届 毕业生 表现 非常 出色 ， 深受 用人 单位 欢迎 。",
        options = listOf(
            "Zhè jiè bìyèshēng biǎoxiàn fēicháng chūsè , shēnshòu yòngrén dānwèi huānyíng .\n这 届 毕业生 表现 非常 出色 ， 深受 用人 单位 欢迎 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这届毕业生表现非常出色，深受用人单位欢迎。"
    ),

    Exercise(
        id = "u148_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        targetTranslation = "merekam / rekaman audio",
        correctAnswer = "merekam / rekaman audio",
        audioToSpeak = "录音",
        pictureOptions = listOf(
            PictureOption("u148_s2_p2_opt7_1", "merekam / rekaman audio", "", R.drawable.art_body_ear, true),
            PictureOption("u148_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u148_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u148_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekam / rekaman audio",
        sentenceWithBlank = "录音 (________)",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        correctAnswer = "luyin",
        keyboardKeys = listOf("l", "u", "y", "i", "n", "j", "e", "f", "a", "g", "c", "o"),
        audioToSpeak = "录音"
    ),

    Exercise(
        id = "u148_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rekaman audio teks pelajaran ini terdengar sangat jernih dan cocok untuk latihan menyimak.",
        targetHanzi = "这 段 课文 录音 非常 清晰 清楚 。",
        targetPinyin = "Zhè duàn kèwén lùyīn fēicháng qīngxī qīngchu .",
        wordChips = listOf("这:Zhè", "段:duàn", "课文:kèwén", "录音:lùyīn", "非常:fēicháng", "清晰:qīngxī", "清楚:qīngchu", "。:."),
        correctAnswer = "这,段,课文,录音,非常,清晰,清楚,。",
        audioToSpeak = "这段课文录音非常清晰清楚。"
    ),

    Exercise(
        id = "u148_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "反复 听 录音 并 模仿 语调 ， 听力 会 进步 很 快 。",
        targetPinyin = "Fǎnfù tīng lùyīn bìng mófǎng yǔdiào , tīnglì huì jìnbù hěn kuài .",
        targetTranslation = "Mendengarkan rekaman berulang kali dan menirukan intonasi membuat kemampuan menyimak cepat maju.",
        correctAnswer = "Fǎnfù tīng lùyīn bìng mófǎng yǔdiào , tīnglì huì jìnbù hěn kuài .\n反复 听 录音 并 模仿 语调 ， 听力 会 进步 很 快 。",
        options = listOf(
            "Fǎnfù tīng lùyīn bìng mófǎng yǔdiào , tīnglì huì jìnbù hěn kuài .\n反复 听 录音 并 模仿 语调 ， 听力 会 进步 很 快 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "反复听录音并模仿语调，听力会进步很快。"
    )
)
