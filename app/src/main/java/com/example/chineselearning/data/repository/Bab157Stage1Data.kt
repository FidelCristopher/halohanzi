package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage1Part1Exercises = listOf(
    Exercise(
        id = "u157_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报到",
        targetPinyin = "bàodào",
        targetTranslation = "melapor tugas / check-in",
        correctAnswer = "melapor tugas / check-in",
        audioToSpeak = "报到",
        pictureOptions = listOf(
            PictureOption("u157_s1_p1_opt1_1", "melapor tugas / check-in", "", R.drawable.art_work_office, true),
            PictureOption("u157_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u157_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        targetTranslation = "melaporkan berita",
        correctAnswer = "melaporkan berita",
        audioToSpeak = "报道",
        pictureOptions = listOf(
            PictureOption("u157_s1_p1_opt2_1", "melaporkan berita", "", R.drawable.art_digi_internet, true),
            PictureOption("u157_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u157_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u157_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s1_p1_m3_1", "报到", "bàodào", "melapor tugas / check-in"),
            MatchPairItem("u157_s1_p1_m3_2", "报道", "bàodào", "melaporkan berita"),
            MatchPairItem("u157_s1_p1_m3_3", "报告", "bàogào", "laporan / melaporkan"),
            MatchPairItem("u157_s1_p1_m3_4", "操作", "cāozuò", "mengoperasikan")
        )
    ),

    Exercise(
        id = "u157_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melapor tugas / check-in",
        sentenceWithBlank = "报到 (________)",
        targetHanzi = "报到",
        targetPinyin = "bàodào",
        correctAnswer = "baodao",
        keyboardKeys = listOf("b", "a", "o", "d", "g", "c", "z", "u", "n", "i", "e", "s"),
        audioToSpeak = "报到"
    ),

    Exercise(
        id = "u157_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaporkan berita",
        sentenceWithBlank = "报道 (________)",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        correctAnswer = "baodao",
        keyboardKeys = listOf("b", "a", "o", "d", "g", "c", "z", "u", "n", "i", "e", "s"),
        audioToSpeak = "报道"
    ),

    Exercise(
        id = "u157_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 员工 请 于 周一 上午 九 点 到 人事部 报到 。",
        targetPinyin = "Xīn yuángōng qǐng yú zhōuyī shàngwǔ jiǔ diǎn dào rénshìbù bàodào .",
        targetTranslation = "Karyawan baru harap melapor tugas ke departemen personalia pada Senin pukul sembilan pagi.",
        correctAnswer = "Xīn yuángōng qǐng yú zhōuyī shàngwǔ jiǔ diǎn dào rénshìbù bàodào .\n新 员工 请 于 周一 上午 九 点 到 人事部 报到 。",
        options = listOf(
            "Xīn yuángōng qǐng yú zhōuyī shàngwǔ jiǔ diǎn dào rénshìbù bàodào .\n新 员工 请 于 周一 上午 九 点 到 人事部 报到 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "新员工请于周一上午九点到人事部报到。"
    ),

    Exercise(
        id = "u157_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 家 权威 媒体 报道 了 这 项 科技 突破 。",
        targetPinyin = "Duō jiā quánwēi méitǐ bàodào le zhè xiàng kējì tūpò .",
        targetTranslation = "Banyak media terkemuka memberitakan terobosan teknologi ini.",
        correctAnswer = "Duō jiā quánwēi méitǐ bàodào le zhè xiàng kējì tūpò .\n多 家 权威 媒体 报道 了 这 项 科技 突破 。",
        options = listOf(
            "Duō jiā quánwēi méitǐ bàodào le zhè xiàng kējì tūpò .\n多 家 权威 媒体 报道 了 这 项 科技 突破 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "多家权威媒体报道了这项科技突破。"
    ),

    Exercise(
        id = "u157_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para peserta konferensi tiba satu per satu di meja registrasi hotel untuk check-in.",
        targetHanzi = "参会 代表 陆续 到 酒店 前台 报到 。",
        targetPinyin = "Cānhuì dàibiǎo lùxù dào jiǔdiàn qiántái bàodào .",
        wordChips = listOf("参会:Cānhuì", "代表:dàibiǎo", "陆续:lùxù", "到:dào", "酒店:jiǔdiàn", "前台:qiántái", "报到:bàodào", "。:."),
        correctAnswer = "参会,代表,陆续,到,酒店,前台,报到,。",
        illustrationRes = 0,
        audioToSpeak = "参会代表陆续到酒店前台报到。"
    ),

    Exercise(
        id = "u157_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini adalah hari pertama ia melapor masuk kerja di kantor pusat.",
        targetHanzi = "今天 是 她 来 总部 报到 的 第一 天 。",
        targetPinyin = "Jīntiān shì tā lái zǒngbù bàodào de dìyī tiān .",
        wordChips = listOf("今天:Jīntiān", "是:shì", "她:tā", "来:lái", "总部:zǒngbù", "报到:bàodào", "的:de", "第一:dìyī", "天:tiān", "。:."),
        correctAnswer = "今天,是,她,来,总部,报到,的,第一,天,。",
        audioToSpeak = "今天是她来总部报到的第一天。"
    ),

    Exercise(
        id = "u157_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Liputan berita ini memperkenalkan proses pengembangan produk secara objektif.",
        targetHanzi = "这 篇 新闻 报道 客观 介绍 了 研发 过程 。",
        targetPinyin = "Zhè piān xīnwén bàodào kèguān jièshào le yánfā guòchéng .",
        wordChips = listOf("这:Zhè", "篇:piān", "新闻:xīnwén", "报道:bàodào", "客观:kèguān", "介绍:jièshào", "了:le", "研发:yánfā", "过程:guòchéng", "。:."),
        correctAnswer = "这,篇,新闻,报道,客观,介绍,了,研发,过程,。",
        audioToSpeak = "这篇新闻报道客观介绍了研发过程。"
    )
)

val bab157Stage1Part2Exercises = listOf(
    Exercise(
        id = "u157_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报告",
        targetPinyin = "bàogào",
        targetTranslation = "laporan / melaporkan",
        correctAnswer = "laporan / melaporkan",
        audioToSpeak = "报告",
        pictureOptions = listOf(
            PictureOption("u157_s1_p2_opt1_1", "laporan / melaporkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u157_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u157_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u157_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "操作",
        targetPinyin = "cāozuò",
        targetTranslation = "mengoperasikan",
        correctAnswer = "mengoperasikan",
        audioToSpeak = "操作",
        pictureOptions = listOf(
            PictureOption("u157_s1_p2_opt2_1", "mengoperasikan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u157_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u157_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u157_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s1_p2_m3_1", "报告", "bàogào", "laporan / melaporkan"),
            MatchPairItem("u157_s1_p2_m3_2", "操作", "cāozuò", "mengoperasikan"),
            MatchPairItem("u157_s1_p2_m3_3", "报到", "bàodào", "melapor tugas / check-in"),
            MatchPairItem("u157_s1_p2_m3_4", "报道", "bàodào", "melaporkan berita")
        )
    ),

    Exercise(
        id = "u157_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laporan / melaporkan",
        sentenceWithBlank = "报告 (________)",
        targetHanzi = "报告",
        targetPinyin = "bàogào",
        correctAnswer = "baogao",
        keyboardKeys = listOf("b", "a", "o", "g", "c", "z", "u", "d", "n", "i", "e", "s"),
        audioToSpeak = "报告"
    ),

    Exercise(
        id = "u157_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoperasikan",
        sentenceWithBlank = "操作 (________)",
        targetHanzi = "操作",
        targetPinyin = "cāozuò",
        correctAnswer = "caozuo",
        keyboardKeys = listOf("c", "a", "o", "z", "u", "b", "g", "d", "n", "i", "e", "s"),
        audioToSpeak = "操作"
    ),

    Exercise(
        id = "u157_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 周五 下班 前 提交 本 季度 的 工作 报告 。",
        targetPinyin = "Qǐng zài zhōuwǔ xiàbān qián tíjiāo běn jìdù de gōngzuò bàogào .",
        targetTranslation = "Harap serahkan laporan kerja triwulan ini sebelum jam pulang kerja hari Jumat.",
        correctAnswer = "Qǐng zài zhōuwǔ xiàbān qián tíjiāo běn jìdù de gōngzuò bàogào .\n请 在 周五 下班 前 提交 本 季度 的 工作 报告 。",
        options = listOf(
            "Qǐng zài zhōuwǔ xiàbān qián tíjiāo běn jìdù de gōngzuò bàogào .\n请 在 周五 下班 前 提交 本 季度 的 工作 报告 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "请在周五下班前提交本季度的工作报告。"
    ),

    Exercise(
        id = "u157_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 套 办公 软件 界面 简洁 ， 操作 非常 方便 。",
        targetPinyin = "Zhè tào bàngōng ruǎnjiàn jièmiàn jiǎnjié , cāozuò fēicháng fāngbiàn .",
        targetTranslation = "Perangkat lunak perkantoran ini antarmukanya ringkas dan sangat mudah dioperasikan.",
        correctAnswer = "Zhè tào bàngōng ruǎnjiàn jièmiàn jiǎnjié , cāozuò fēicháng fāngbiàn .\n这 套 办公 软件 界面 简洁 ， 操作 非常 方便 。",
        options = listOf(
            "Zhè tào bàngōng ruǎnjiàn jièmiàn jiǎnjié , cāozuò fēicháng fāngbiàn .\n这 套 办公 软件 界面 简洁 ， 操作 非常 方便 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这套办公软件界面简洁，操作非常方便。"
    ),

    Exercise(
        id = "u157_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap operasikan perangkat baru ini secara ketat sesuai buku panduan.",
        targetHanzi = "请 严格 按照 说明书 操作 这 台 设备 。",
        targetPinyin = "Qǐng yángé ànzhào shuōmíngshū cāozuò zhè tái shèbèi .",
        wordChips = listOf("请:Qǐng", "严格:yángé", "按照:ànzhào", "说明书:shuōmíngshū", "操作:cāozuò", "这:zhè", "台:tái", "设备:shèbèi", "。:."),
        correctAnswer = "请,严格,按照,说明书,操作,这,台,设备,。",
        illustrationRes = 0,
        audioToSpeak = "请严格按照说明书操作这台设备。"
    ),

    Exercise(
        id = "u157_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer sedang mendengarkan laporan perkembangan proyek dari setiap divisi.",
        targetHanzi = "经理 正在 听取 各 部门 的 项目 报告 。",
        targetPinyin = "Jīnglǐ zhèngzài tīngqǔ gè bùmén de xiàngmù bàogào .",
        wordChips = listOf("经理:Jīnglǐ", "正在:zhèngzài", "听取:tīngqǔ", "各:gè", "部门:bùmén", "的:de", "项目:xiàngmù", "报告:bàogào", "。:."),
        correctAnswer = "经理,正在,听取,各,部门,的,项目,报告,。",
        audioToSpeak = "经理正在听取各部门的项目报告。"
    ),

    Exercise(
        id = "u157_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah latihan singkat, karyawan baru segera mahir mengoperasikan sistem ini.",
        targetHanzi = "经过 培训 ， 新 员工 很 快 熟练 操作 系统 。",
        targetPinyin = "Jīngguò péixùn , xīn yuángōng hěn kuài shúliàn cāozuò xìtǒng .",
        wordChips = listOf("经过:Jīngguò", "培训:péixùn", "，:,", "新:xīn", "员工:yuángōng", "很:hěn", "快:kuài", "熟练:shúliàn", "操作:cāozuò", "系统:xìtǒng", "。:."),
        correctAnswer = "经过,培训,，,新,员工,很,快,熟练,操作,系统,。",
        audioToSpeak = "经过培训，新员工很快熟练操作系统。"
    )
)
