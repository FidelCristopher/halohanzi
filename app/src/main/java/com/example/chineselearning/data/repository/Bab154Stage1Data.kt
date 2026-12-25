package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage1Part1Exercises = listOf(
    Exercise(
        id = "u154_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        targetTranslation = "merujuk / referensi",
        correctAnswer = "merujuk / referensi",
        audioToSpeak = "参考",
        pictureOptions = listOf(
            PictureOption("u154_s1_p1_opt1_1", "merujuk / referensi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u154_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u154_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u154_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测试",
        targetPinyin = "cèshì",
        targetTranslation = "menguji / tes",
        correctAnswer = "menguji / tes",
        audioToSpeak = "测试",
        pictureOptions = listOf(
            PictureOption("u154_s1_p1_opt2_1", "menguji / tes", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u154_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u154_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s1_p1_m3_1", "参考", "cānkǎo", "merujuk / referensi"),
            MatchPairItem("u154_s1_p1_m3_2", "测试", "cèshì", "menguji / tes"),
            MatchPairItem("u154_s1_p1_m3_3", "超级", "chāojí", "super / sangat"),
            MatchPairItem("u154_s1_p1_m3_4", "初级", "chūjí", "tingkat dasar")
        )
    ),

    Exercise(
        id = "u154_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merujuk / referensi",
        sentenceWithBlank = "参考 (________)",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        correctAnswer = "cankao",
        keyboardKeys = listOf("c", "a", "n", "k", "o", "e", "s", "h", "i", "j", "u", "l"),
        audioToSpeak = "参考"
    ),

    Exercise(
        id = "u154_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguji / tes",
        sentenceWithBlank = "测试 (________)",
        targetHanzi = "测试",
        targetPinyin = "cèshì",
        correctAnswer = "ceshi",
        keyboardKeys = listOf("c", "e", "s", "h", "i", "a", "n", "k", "o", "j", "u", "l"),
        audioToSpeak = "测试"
    ),

    Exercise(
        id = "u154_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 论文 之前 ， 我 参考 了 很 多 学术 资料 。",
        targetPinyin = "Xiě lùnwén zhīqián , wǒ cānkǎo le hěn duō xuéshù zīliào .",
        targetTranslation = "Sebelum menulis makalah, saya merujuk banyak referensi akademik.",
        correctAnswer = "Xiě lùnwén zhīqián , wǒ cānkǎo le hěn duō xuéshù zīliào .\n写 论文 之前 ， 我 参考 了 很 多 学术 资料 。",
        options = listOf(
            "Xiě lùnwén zhīqián , wǒ cānkǎo le hěn duō xuéshù zīliào .\n写 论文 之前 ， 我 参考 了 很 多 学术 资料 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "写论文之前，我参考了很多学术资料。"
    ),

    Exercise(
        id = "u154_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 软件 上线 之前 必须 经过 严格 测试 。",
        targetPinyin = "Xīn ruǎnjiàn shàngxiàn zhīqián bìxū jīngguò yángé cèshì .",
        targetTranslation = "Sebelum diluncurkan, perangkat lunak baru wajib melewati pengujian ketat.",
        correctAnswer = "Xīn ruǎnjiàn shàngxiàn zhīqián bìxū jīngguò yángé cèshì .\n新 软件 上线 之前 必须 经过 严格 测试 。",
        options = listOf(
            "Xīn ruǎnjiàn shàngxiàn zhīqián bìxū jīngguò yángé cèshì .\n新 软件 上线 之前 必须 经过 严格 测试 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "新软件上线之前必须经过严格测试。"
    ),

    Exercise(
        id = "u154_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi seluruh siswa akan mengikuti tes kemampuan bahasa Mandarin.",
        targetHanzi = "明天 早上 全体 学生 将 参加 汉语 测试 。",
        targetPinyin = "Míngtiān zǎoshang quántǐ xuésheng jiāng cānjiā Hànyǔ cèshì .",
        wordChips = listOf("明天:Míngtiān", "早上:zǎoshang", "全体:quántǐ", "学生:xuésheng", "将:jiāng", "参加:cānjiā", "汉语:Hànyǔ", "测试:cèshì", "。:."),
        correctAnswer = "明天,早上,全体,学生,将,参加,汉语,测试,。",
        illustrationRes = 0,
        audioToSpeak = "明天早上全体学生将参加汉语测试。"
    ),

    Exercise(
        id = "u154_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saran dari guru ini sangat layak untuk kita jadikan bahan referensi.",
        targetHanzi = "老师 的 这 份 建议 很 值得 参考 。",
        targetPinyin = "Lǎoshī de zhè fèn jiànyì hěn zhídé cānkǎo .",
        wordChips = listOf("老师:Lǎoshī", "的:de", "这:zhè", "份:fèn", "建议:jiànyì", "很:hěn", "值得:zhídé", "参考:cānkǎo", "。:."),
        correctAnswer = "老师,的,这,份,建议,很,值得,参考,。",
        audioToSpeak = "老师的这份建议很值得参考。"
    ),

    Exercise(
        id = "u154_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Insinyur sedang menguji stabilitas jaringan komputer di laboratorium.",
        targetHanzi = "工程师 正在 实验室 测试 网络 稳定性 。",
        targetPinyin = "Gōngchéngshī zhèngzài shíyànshì cèshì wǎngluò wěndìngxìng .",
        wordChips = listOf("工程师:Gōngchéngshī", "正在:zhèngzài", "实验室:shíyànshì", "测试:cèshì", "网络:wǎngluò", "稳定性:wěndìngxìng", "。:."),
        correctAnswer = "工程师,正在,实验室,测试,网络,稳定性,。",
        audioToSpeak = "工程师正在实验室测试网络稳定性。"
    )
)

val bab154Stage1Part2Exercises = listOf(
    Exercise(
        id = "u154_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超级",
        targetPinyin = "chāojí",
        targetTranslation = "super / sangat",
        correctAnswer = "super / sangat",
        audioToSpeak = "超级",
        pictureOptions = listOf(
            PictureOption("u154_s1_p2_opt1_1", "super / sangat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u154_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u154_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初级",
        targetPinyin = "chūjí",
        targetTranslation = "tingkat dasar",
        correctAnswer = "tingkat dasar",
        audioToSpeak = "初级",
        pictureOptions = listOf(
            PictureOption("u154_s1_p2_opt2_1", "tingkat dasar", "", R.drawable.art_edu_study, true),
            PictureOption("u154_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u154_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u154_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s1_p2_m3_1", "超级", "chāojí", "super / sangat"),
            MatchPairItem("u154_s1_p2_m3_2", "初级", "chūjí", "tingkat dasar"),
            MatchPairItem("u154_s1_p2_m3_3", "参考", "cānkǎo", "merujuk / referensi"),
            MatchPairItem("u154_s1_p2_m3_4", "测试", "cèshì", "menguji / tes")
        )
    ),

    Exercise(
        id = "u154_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "super / sangat",
        sentenceWithBlank = "超级 (________)",
        targetHanzi = "超级",
        targetPinyin = "chāojí",
        correctAnswer = "chaoji",
        keyboardKeys = listOf("c", "h", "a", "o", "j", "i", "u", "n", "k", "e", "s", "l"),
        audioToSpeak = "超级"
    ),

    Exercise(
        id = "u154_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat dasar",
        sentenceWithBlank = "初级 (________)",
        targetHanzi = "初级",
        targetPinyin = "chūjí",
        correctAnswer = "chuji",
        keyboardKeys = listOf("c", "h", "u", "j", "i", "a", "o", "n", "k", "e", "s", "l"),
        audioToSpeak = "初级"
    ),

    Exercise(
        id = "u154_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 超级 计算机 的 运算 速度 令人 惊叹 。",
        targetPinyin = "Zhè tái chāojí jìsuànjī de yùnsuàn sùdù lìngrén jīngtàn .",
        targetTranslation = "Kecepatan komputasi superkomputer ini sungguh menakjubkan.",
        correctAnswer = "Zhè tái chāojí jìsuànjī de yùnsuàn sùdù lìngrén jīngtàn .\n这 台 超级 计算机 的 运算 速度 令人 惊叹 。",
        options = listOf(
            "Zhè tái chāojí jìsuànjī de yùnsuàn sùdù lìngrén jīngtàn .\n这 台 超级 计算机 的 运算 速度 令人 惊叹 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这台超级计算机的运算速度令人惊叹。"
    ),

    Exercise(
        id = "u154_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "零 基础 的 学员 建议 从 初级 课程 开始 学起 。",
        targetPinyin = "Líng jīchǔ de xuéyuán jiànyì cóng chūjí kèchéng kāishǐ xuéqǐ .",
        targetTranslation = "Peserta tanpa dasar disarankan mulai belajar dari kursus tingkat dasar.",
        correctAnswer = "Líng jīchǔ de xuéyuán jiànyì cóng chūjí kèchéng kāishǐ xuéqǐ .\n零 基础 的 学员 建议 从 初级 课程 开始 学起 。",
        options = listOf(
            "Líng jīchǔ de xuéyuán jiànyì cóng chūjí kèchéng kāishǐ xuéqǐ .\n零 基础 的 学员 建议 从 初级 课程 开始 学起 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "零基础的学员建议从初级课程开始学起。"
    ),

    Exercise(
        id = "u154_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus tahap dasar, kamu bisa lanjut mendaftar kelas menengah.",
        targetHanzi = "完成 初级 阶段 后 可以 报名 中级 班 。",
        targetPinyin = "Wánchéng chūjí jiēduàn hòu kěyǐ bàomíng zhōngjí bān .",
        wordChips = listOf("完成:Wánchéng", "初级:chūjí", "阶段:jiēduàn", "后:hòu", "可以:kěyǐ", "报名:bàomíng", "中级:zhōngjí", "班:bān", "。:."),
        correctAnswer = "完成,初级,阶段,后,可以,报名,中级,班,。",
        illustrationRes = 0,
        audioToSpeak = "完成初级阶段后可以报名中级班。"
    ),

    Exercise(
        id = "u154_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lomba debat antaruniversitas akhir pekan ini berlangsung sangat seru.",
        targetHanzi = "这 场 大学 辩论赛 超级 精彩 。",
        targetPinyin = "Zhè chǎng dàxué biànlùnsài chāojí jīngcǎi .",
        wordChips = listOf("这:Zhè", "场:chǎng", "大学:dàxué", "辩论赛:biànlùnsài", "超级:chāojí", "精彩:jīngcǎi", "。:."),
        correctAnswer = "这,场,大学,辩论赛,超级,精彩,。",
        audioToSpeak = "这场大学辩论赛超级精彩。"
    ),

    Exercise(
        id = "u154_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ajar tingkat dasar ini menjelaskan tata bahasa dengan sangat jelas.",
        targetHanzi = "这 本 初级 教材 把 语法 讲 得 很 清楚 。",
        targetPinyin = "Zhè běn chūjí jiàocái bǎ yǔfǎ jiǎng de hěn qīngchu .",
        wordChips = listOf("这:Zhè", "本:běn", "初级:chūjí", "教材:jiàocái", "把:bǎ", "语法:yǔfǎ", "讲:jiǎng", "得:de", "很:hěn", "清楚:qīngchu", "。:."),
        correctAnswer = "这,本,初级,教材,把,语法,讲,得,很,清楚,。",
        audioToSpeak = "这本初级教材把语法讲得很清楚。"
    )
)
