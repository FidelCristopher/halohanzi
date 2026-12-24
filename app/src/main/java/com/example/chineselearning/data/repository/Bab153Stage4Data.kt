package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage4Part1Exercises = listOf(
    Exercise(
        id = "u153_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删除",
        targetPinyin = "shānchú",
        targetTranslation = "menghapus",
        correctAnswer = "menghapus",
        audioToSpeak = "删除",
        pictureOptions = listOf(
            PictureOption("u153_s4_p1_opt1_1", "menghapus", "", R.drawable.art_mod_wrong, true),
            PictureOption("u153_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menghitung statistik, tolong hapus data duplikat dari tabel ini.",
        targetHanzi = "统计 前 请 删除 表格 中 的 重复 数据 。",
        targetPinyin = "Tǒngjì qián qǐng shānchú biǎogé zhōng de chóngfù shùjù .",
        wordChips = listOf("统计:Tǒngjì", "前:qián", "请:qǐng", "删除:shānchú", "表格:biǎogé", "中:zhōng", "的:de", "重复:chóngfù", "数据:shùjù", "。:."),
        correctAnswer = "统计,前,请,删除,表格,中,的,重复,数据,。",
        audioToSpeak = "统计前请删除表格中的重复数据。"
    ),

    Exercise(
        id = "u153_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s4_p1_m3_1", "删除", "shānchú", "menghapus"),
            MatchPairItem("u153_s4_p1_m3_2", "伸", "shēn", "mengulurkan / meregangkan"),
            MatchPairItem("u153_s4_p1_m3_3", "深度", "shēndù", "kedalaman"),
            MatchPairItem("u153_s4_p1_m3_4", "数", "shǔ", "membilang / menghitung")
        )
    ),

    Exercise(
        id = "u153_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghapus",
        sentenceWithBlank = "删除 (________)",
        targetHanzi = "删除",
        targetPinyin = "shānchú",
        correctAnswer = "shanchu",
        keyboardKeys = listOf("s", "h", "a", "n", "c", "u", "e", "d", "i", "o", "g", "t"),
        audioToSpeak = "删除"
    ),

    Exercise(
        id = "u153_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah duduk lama menghitung data, berdirilah dan regangkan lenganmu sejenak.",
        targetHanzi = "久坐 后 站起来 伸 一下 手臂 放松 筋骨 。",
        targetPinyin = "Jiǔzuò hòu zhànqǐlái shēn yíxià shǒubì fàngsōng jīngǔ .",
        wordChips = listOf("久坐:Jiǔzuò", "后:hòu", "站起来:zhànqǐlái", "伸:shēn", "一下:yíxià", "手臂:shǒubì", "放松:fàngsōng", "筋骨:jīngǔ", "。:."),
        correctAnswer = "久坐,后,站起来,伸,一下,手臂,放松,筋骨,。",
        illustrationRes = 0,
        audioToSpeak = "久坐后站起来伸一下手臂放松筋骨。"
    ),

    Exercise(
        id = "u153_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 定期 删除 无用 文件 以 释放 计算机 内存 。",
        targetPinyin = "Qǐng dìngqī shānchú wúyòng wénjiàn yǐ shìfàng jìsuànjī nèicún .",
        targetTranslation = "Harap hapus berkas tak terpakai secara berkala untuk melegakan memori komputer.",
        correctAnswer = "Qǐng dìngqī shānchú wúyòng wénjiàn yǐ shìfàng jìsuànjī nèicún .\n请 定期 删除 无用 文件 以 释放 计算机 内存 。",
        options = listOf(
            "Qǐng dìngqī shānchú wúyòng wénjiàn yǐ shìfàng jìsuànjī nèicún .\n请 定期 删除 无用 文件 以 释放 计算机 内存 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "请定期删除无用文件以释放计算机内存。"
    ),

    Exercise(
        id = "u153_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        targetTranslation = "mengulurkan / meregangkan",
        correctAnswer = "mengulurkan / meregangkan",
        audioToSpeak = "伸",
        pictureOptions = listOf(
            PictureOption("u153_s4_p1_opt7_1", "mengulurkan / meregangkan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u153_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u153_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u153_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulurkan / meregangkan",
        sentenceWithBlank = "伸 (________)",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "c", "u", "d", "i", "o", "g", "t"),
        audioToSpeak = "伸"
    ),

    Exercise(
        id = "u153_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika teman mengalami kesulitan, dia selalu mengulurkan tangan membantu dengan tulus.",
        targetHanzi = "朋友 遇困 时 他 总是 伸 出 援手 。",
        targetPinyin = "Péngyou yùkùn shí tā zǒngshì shēn chū yuánshǒu .",
        wordChips = listOf("朋友:Péngyou", "遇困:yùkùn", "时:shí", "他:tā", "总是:zǒngshì", "伸:shēn", "出:chū", "援手:yuánshǒu", "。:."),
        correctAnswer = "朋友,遇困,时,他,总是,伸,出,援手,。",
        audioToSpeak = "朋友遇困时他总是伸出援手。"
    ),

    Exercise(
        id = "u153_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "乘车 时 千万 不要 把 手 伸 出 窗外 。",
        targetPinyin = "Chéngchē shí qiānwàn búyào bǎ shǒu shēn chū chuāngwài .",
        targetTranslation = "Saat naik kendaraan, jangan sekali-kali mengulurkan tangan ke luar jendela.",
        correctAnswer = "Chéngchē shí qiānwàn búyào bǎ shǒu shēn chū chuāngwài .\n乘车 时 千万 不要 把 手 伸 出 窗外 。",
        options = listOf(
            "Chéngchē shí qiānwàn búyào bǎ shǒu shēn chū chuāngwài .\n乘车 时 千万 不要 把 手 伸 出 窗外 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "乘车时千万不要把手伸出窗外。"
    )
)

val bab153Stage4Part2Exercises = listOf(
    Exercise(
        id = "u153_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深度",
        targetPinyin = "shēndù",
        targetTranslation = "kedalaman",
        correctAnswer = "kedalaman",
        audioToSpeak = "深度",
        pictureOptions = listOf(
            PictureOption("u153_s4_p2_opt1_1", "kedalaman", "", R.drawable.art_pos_down, true),
            PictureOption("u153_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u153_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kapal penelitian ilmiah berhasil mengukur kedalaman maksimum danau alami ini.",
        targetHanzi = "科考 船 测 出 了 湖泊 的 最大 深度 。",
        targetPinyin = "Kēkǎo chuán cè chū le húpō de zuìdà shēndù .",
        wordChips = listOf("科考:Kēkǎo", "船:chuán", "测:cè", "出:chū", "了:le", "湖泊:húpō", "的:de", "最大:zuìdà", "深度:shēndù", "。:."),
        correctAnswer = "科考,船,测,出,了,湖泊,的,最大,深度,。",
        audioToSpeak = "科考船测出了湖泊的最大深度。"
    ),

    Exercise(
        id = "u153_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s4_p2_m3_1", "深度", "shēndù", "kedalaman"),
            MatchPairItem("u153_s4_p2_m3_2", "数", "shǔ", "membilang / menghitung"),
            MatchPairItem("u153_s4_p2_m3_3", "删除", "shānchú", "menghapus"),
            MatchPairItem("u153_s4_p2_m3_4", "伸", "shēn", "mengulurkan")
        )
    ),

    Exercise(
        id = "u153_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedalaman",
        sentenceWithBlank = "深度 (________)",
        targetHanzi = "深度",
        targetPinyin = "shēndù",
        correctAnswer = "shendu",
        keyboardKeys = listOf("s", "h", "e", "n", "d", "u", "a", "c", "i", "o", "g", "t"),
        audioToSpeak = "深度"
    ),

    Exercise(
        id = "u153_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik kecil belajar membilang angka dari satu sampai seratus dengan lantang.",
        targetHanzi = "弟弟 正在 认真 地 从 一 数 到 一百 。",
        targetPinyin = "Dìdi zhèngzài rènzhēn de cóng yī shǔ dào yìbǎi .",
        wordChips = listOf("弟弟:Dìdi", "正在:zhèngzài", "认真:rènzhēn", "地:de", "从:cóng", "一:yī", "数:shǔ", "到:dào", "一百:yìbǎi", "。:."),
        correctAnswer = "弟弟,正在,认真,地,从,一,数,到,一百,。",
        illustrationRes = 0,
        audioToSpeak = "弟弟正在认真地从一数到一百。"
    ),

    Exercise(
        id = "u153_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 篇 深度 报道 全面 分析 了 城市 交通 转型 。",
        targetPinyin = "Zhè piān shēndù bàodào quánmiàn fēnxī le chéngshì jiāotōng zhuǎnxíng .",
        targetTranslation = "Liputan mendalam ini menganalisis secara menyeluruh transformasi transportasi kota.",
        correctAnswer = "Zhè piān shēndù bàodào quánmiàn fēnxī le chéngshì jiāotōng zhuǎnxíng .\n这 篇 深度 报道 全面 分析 了 城市 交通 转型 。",
        options = listOf(
            "Zhè piān shēndù bàodào quánmiàn fēnxī le chéngshì jiāotōng zhuǎnxíng .\n这 篇 深度 报道 全面 分析 了 城市 交通 转型 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这篇深度报道全面分析了城市交通转型。"
    ),

    Exercise(
        id = "u153_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shǔ",
        targetTranslation = "membilang / menghitung",
        correctAnswer = "membilang / menghitung",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u153_s4_p2_opt7_1", "membilang / menghitung", "", R.drawable.art_edu_notebook, true),
            PictureOption("u153_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u153_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membilang / menghitung",
        sentenceWithBlank = "数 (________)",
        targetHanzi = "数",
        targetPinyin = "shǔ",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "e", "n", "d", "a", "c", "i", "o", "g", "t"),
        audioToSpeak = "数"
    ),

    Exercise(
        id = "u153_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hitung berapa banyak buku referensi yang baru tiba di perpustakaan hari ini.",
        targetHanzi = "请 数 一下 今天 新 到 了 多少 本 书 。",
        targetPinyin = "Qǐng shǔ yíxià jīntiān xīn dào le duōshao běn shū .",
        wordChips = listOf("请:Qǐng", "数:shǔ", "一下:yíxià", "今天:jīntiān", "新:xīn", "到:dào", "了:le", "多少:duōshao", "本:běn", "书:shū", "。:."),
        correctAnswer = "请,数,一下,今天,新,到,了,多少,本,书,。",
        audioToSpeak = "请数一下今天新到了多少本书。"
    ),

    Exercise(
        id = "u153_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜空 中 的 星星 闪闪 发光 ， 怎么 数 也 数 不 清 。",
        targetPinyin = "Yèkōng zhōng de xīngxing shǎnshǎn fāguāng , zěnme shǔ yě shǔ bù qīng .",
        targetTranslation = "Bintang di langit malam berkelap-kelip, seberapa pun dihitung tetap tak terhitung.",
        correctAnswer = "Yèkōng zhōng de xīngxing shǎnshǎn fāguāng , zěnme shǔ yě shǔ bù qīng .\n夜空 中 的 星星 闪闪 发光 ， 怎么 数 也 数 不 清 。",
        options = listOf(
            "Yèkōng zhōng de xīngxing shǎnshǎn fāguāng , zěnme shǔ yě shǔ bù qīng .\n夜空 中 的 星星 闪闪 发光 ， 怎么 数 也 数 不 清 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "夜空中的星星闪闪发光，怎么数也数不清。"
    )
)
