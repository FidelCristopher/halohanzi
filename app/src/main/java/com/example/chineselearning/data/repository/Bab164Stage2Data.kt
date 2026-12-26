package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage2Part1Exercises = listOf(
    Exercise(
        id = "u164_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        targetTranslation = "efisien / efisiensi tinggi",
        correctAnswer = "efisien / efisiensi tinggi",
        audioToSpeak = "高效",
        pictureOptions = listOf(
            PictureOption("u164_s2_p1_opt1_1", "efisien / efisiensi tinggi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u164_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u164_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u164_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        targetTranslation = "proyek / teknik",
        correctAnswer = "proyek / teknik",
        audioToSpeak = "工程",
        pictureOptions = listOf(
            PictureOption("u164_s2_p1_opt2_1", "proyek / teknik", "", R.drawable.art_work_office, true),
            PictureOption("u164_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u164_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u164_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s2_p1_m3_1", "高效", "gāoxiào", "efisien / efisiensi tinggi"),
            MatchPairItem("u164_s2_p1_m3_2", "工程", "gōngchéng", "proyek / teknik"),
            MatchPairItem("u164_s2_p1_m3_3", "结", "jié", "mengikat / berbuah hasil"),
            MatchPairItem("u164_s2_p1_m3_4", "进步", "jìnbù", "kemajuan / maju")
        )
    ),

    Exercise(
        id = "u164_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "efisien / efisiensi tinggi",
        sentenceWithBlank = "高效 (________)",
        targetHanzi = "高效",
        targetPinyin = "gāoxiào",
        correctAnswer = "gaoxiao",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "c", "h", "e", "j", "b", "u"),
        audioToSpeak = "高效"
    ),

    Exercise(
        id = "u164_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proyek / teknik",
        sentenceWithBlank = "工程 (________)",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        correctAnswer = "gongcheng",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "e", "a", "x", "i", "j", "b", "u"),
        audioToSpeak = "工程"
    ),

    Exercise(
        id = "u164_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合理 安排 时间 能 让 每 一 天 的 工作 更 高效 。",
        targetPinyin = "Hélǐ ānpái shíjiān néng ràng měi yì tiān de gōngzuò gèng gāoxiào .",
        targetTranslation = "Mengatur waktu secara tepat membuat pekerjaan setiap hari menjadi lebih efisien.",
        correctAnswer = "Hélǐ ānpái shíjiān néng ràng měi yì tiān de gōngzuò gèng gāoxiào .\n合理 安排 时间 能 让 每 一 天 的 工作 更 高效 。",
        options = listOf(
            "Hélǐ ānpái shíjiān néng ràng měi yì tiān de gōngzuò gèng gāoxiào .\n合理 安排 时间 能 让 每 一 天 的 工作 更 高效 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "合理安排时间能让每一天的工作更高效。"
    ),

    Exercise(
        id = "u164_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 跨海 大桥 工程 历时 五 年 终于 顺利 完工 。",
        targetPinyin = "Zhè xiàng kuàhǎi dàqiáo gōngchéng lìshí wǔ nián zhōngyú shùnlì wángōng .",
        targetTranslation = "Proyek jembatan lintas laut ini memakan waktu lima tahun dan akhirnya selesai dengan lancar.",
        correctAnswer = "Zhè xiàng kuàhǎi dàqiáo gōngchéng lìshí wǔ nián zhōngyú shùnlì wángōng .\n这 项 跨海 大桥 工程 历时 五 年 终于 顺利 完工 。",
        options = listOf(
            "Zhè xiàng kuàhǎi dàqiáo gōngchéng lìshí wǔ nián zhōngyú shùnlì wángōng .\n这 项 跨海 大桥 工程 历时 五 年 终于 顺利 完工 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这项跨海大桥工程历时五年终于顺利完工。"
    ),

    Exercise(
        id = "u164_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi yang jelas adalah kunci kerja sama tim yang efisien.",
        targetHanzi = "清晰 的 沟通 是 高效 协作 的 关键 。",
        targetPinyin = "Qīngxī de gōutōng shì gāoxiào xiézuò de guānjiàn .",
        wordChips = listOf("清晰:Qīngxī", "的:de", "沟通:gōutōng", "是:shì", "高效:gāoxiào", "协作:xiézuò", "的:de", "关键:guānjiàn", "。:."),
        correctAnswer = "清晰,的,沟通,是,高效,协作,的,关键,。",
        illustrationRes = 0,
        audioToSpeak = "清晰的沟通是高效协作的关键。"
    ),

    Exercise(
        id = "u164_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alat kolaborasi daring ini membantu kami bekerja jauh lebih efisien.",
        targetHanzi = "在线 工具 帮助 团队 更 高效 地 完成 任务 。",
        targetPinyin = "Zàixiàn gōngjù bāngzhù tuánduì gèng gāoxiào de wánchéng rènwu .",
        wordChips = listOf("在线:Zàixiàn", "工具:gōngjù", "帮助:bāngzhù", "团队:tuánduì", "更:gèng", "高效:gāoxiào", "地:de", "完成:wánchéng", "任务:rènwu", "。:."),
        correctAnswer = "在线,工具,帮助,团队,更,高效,地,完成,任务,。",
        audioToSpeak = "在线工具帮助团队更高效地完成任务。"
    ),

    Exercise(
        id = "u164_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Proyek jalur kereta bawah tanah baru ini sangat memudahkan warga kota.",
        targetHanzi = "新 地铁 工程 极大 方便 了 市民 出行 。",
        targetPinyin = "Xīn dìtiě gōngchéng jídà fāngbiàn le shìmín chūxíng .",
        wordChips = listOf("新:Xīn", "地铁:dìtiě", "工程:gōngchéng", "极大:jídà", "方便:fāngbiàn", "了:le", "市民:shìmín", "出行:chūxíng", "。:."),
        correctAnswer = "新,地铁,工程,极大,方便,了,市民,出行,。",
        audioToSpeak = "新地铁工程极大方便了市民出行。"
    )
)

val bab164Stage2Part2Exercises = listOf(
    Exercise(
        id = "u164_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结",
        targetPinyin = "jié",
        targetTranslation = "mengikat / berbuah hasil",
        correctAnswer = "mengikat / berbuah hasil",
        audioToSpeak = "结",
        pictureOptions = listOf(
            PictureOption("u164_s2_p2_opt1_1", "mengikat / berbuah hasil", "", R.drawable.art_etq_gift, true),
            PictureOption("u164_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u164_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u164_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进步",
        targetPinyin = "jìnbù",
        targetTranslation = "kemajuan / maju",
        correctAnswer = "kemajuan / maju",
        audioToSpeak = "进步",
        pictureOptions = listOf(
            PictureOption("u164_s2_p2_opt2_1", "kemajuan / maju", "", R.drawable.art_pos_up, true),
            PictureOption("u164_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u164_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u164_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s2_p2_m3_1", "结", "jié", "mengikat / berbuah hasil"),
            MatchPairItem("u164_s2_p2_m3_2", "进步", "jìnbù", "kemajuan / maju"),
            MatchPairItem("u164_s2_p2_m3_3", "高效", "gāoxiào", "efisien / efisiensi tinggi"),
            MatchPairItem("u164_s2_p2_m3_4", "工程", "gōngchéng", "proyek / teknik")
        )
    ),

    Exercise(
        id = "u164_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikat / berbuah hasil",
        sentenceWithBlank = "结 (________)",
        targetHanzi = "结",
        targetPinyin = "jié",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "n", "b", "u", "g", "a", "o", "x", "c", "h"),
        audioToSpeak = "结"
    ),

    Exercise(
        id = "u164_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemajuan / maju",
        sentenceWithBlank = "进步 (________)",
        targetHanzi = "进步",
        targetPinyin = "jìnbù",
        correctAnswer = "jinbu",
        keyboardKeys = listOf("j", "i", "n", "b", "u", "e", "g", "a", "o", "x", "c", "h"),
        audioToSpeak = "进步"
    ),

    Exercise(
        id = "u164_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 全年 辛勤 耕耘 ， 这 项 合作 终于 结 出 硕果 。",
        targetPinyin = "Jīngguò quánnián xīnqín gēngyún , zhè xiàng hézuò zhōngyú jié chū shuòguǒ .",
        targetTranslation = "Setelah setahun bekerja keras, kerja sama ini akhirnya membuahkan hasil melimpah.",
        correctAnswer = "Jīngguò quánnián xīnqín gēngyún , zhè xiàng hézuò zhōngyú jié chū shuòguǒ .\n经过 全年 辛勤 耕耘 ， 这 项 合作 终于 结 出 硕果 。",
        options = listOf(
            "Jīngguò quánnián xīnqín gēngyún , zhè xiàng hézuò zhōngyú jié chū shuòguǒ .\n经过 全年 辛勤 耕耘 ， 这 项 合作 终于 结 出 硕果 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "经过全年辛勤耕耘，这项合作终于结出硕果。"
    ),

    Exercise(
        id = "u164_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 坚持 练习 听力 ， 你 的 汉语 一定 会 快速 进步 。",
        targetPinyin = "Měitiān jiānchí liànxí tīnglì , nǐ de Hànyǔ yídìng huì kuàisù jìnbù .",
        targetTranslation = "Berlatih menyimak secara tekun setiap hari, bahasa Mandarinmu pasti cepat maju.",
        correctAnswer = "Měitiān jiānchí liànxí tīnglì , nǐ de Hànyǔ yídìng huì kuàisù jìnbù .\n每天 坚持 练习 听力 ， 你 的 汉语 一定 会 快速 进步 。",
        options = listOf(
            "Měitiān jiānchí liànxí tīnglì , nǐ de Hànyǔ yídìng huì kuàisù jìnbù .\n每天 坚持 练习 听力 ， 你 的 汉语 一定 会 快速 进步 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "每天坚持练习听力，你的汉语一定会快速进步。"
    ),

    Exercise(
        id = "u164_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuan teknologi membawa banyak perubahan positif bagi masyarakat.",
        targetHanzi = "科技 进步 为 社会 带来 许多 积极 变化 。",
        targetPinyin = "Kējì jìnbù wèi shèhuì dàilái xǔduō jījí biànhuà .",
        wordChips = listOf("科技:Kējì", "进步:jìnbù", "为:wèi", "社会:shèhuì", "带来:dàilái", "许多:xǔduō", "积极:jījí", "变化:biànhuà", "。:."),
        correctAnswer = "科技,进步,为,社会,带来,许多,积极,变化,。",
        illustrationRes = 0,
        audioToSpeak = "科技进步为社会带来许多积极变化。"
    ),

    Exercise(
        id = "u164_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pita merah ini diikat menjadi sebuah simpul tradisional yang sangat indah.",
        targetHanzi = "这 根 红 丝带 系 成 了 漂亮 的 中国 结 。",
        targetPinyin = "Zhè gēn hóng sīdài jì chéng le piàoliang de Zhōngguó jié .",
        wordChips = listOf("这:Zhè", "根:gēn", "红:hóng", "丝带:sīdài", "系:jì", "成:chéng", "了:le", "漂亮:piàoliang", "的:de", "中国:Zhōngguó", "结:jié", "。:."),
        correctAnswer = "这,根,红,丝带,系,成,了,漂亮,的,中国,结,。",
        audioToSpeak = "这根红丝带系成了漂亮的中国结。"
    ),

    Exercise(
        id = "u164_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota tim saling belajar agar bisa meraih kemajuan bersama.",
        targetHanzi = "团队 成员 互相 学习 ， 争取 共同 进步 。",
        targetPinyin = "Tuánduì chéngyuán hùxiāng xuéxí , zhēngqǔ gòngtóng jìnbù .",
        wordChips = listOf("团队:Tuánduì", "成员:chéngyuán", "互相:hùxiāng", "学习:xuéxí", "，:,", "争取:zhēngqǔ", "共同:gòngtóng", "进步:jìnbù", "。:."),
        correctAnswer = "团队,成员,互相,学习,，,争取,共同,进步,。",
        audioToSpeak = "团队成员互相学习，争取共同进步。"
    )
)
