package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage2Part1Exercises = listOf(
    Exercise(
        id = "u152_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        targetTranslation = "semaksimal mungkin",
        correctAnswer = "semaksimal mungkin",
        audioToSpeak = "尽量",
        pictureOptions = listOf(
            PictureOption("u152_s2_p1_opt1_1", "semaksimal mungkin", "", R.drawable.art_sport_running, true),
            PictureOption("u152_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u152_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama eksperimen, usahakan semaksimal mungkin mengurangi kesalahan pengukuran.",
        targetHanzi = "实验 过程 中 要 尽量 减少 测量 误差 。",
        targetPinyin = "Shíyàn guòchéng zhōng yào jǐnliàng jiǎnshǎo cèliáng wùchā .",
        wordChips = listOf("实验:Shíyàn", "过程:guòchéng", "中:zhōng", "要:yào", "尽量:jǐnliàng", "减少:jiǎnshǎo", "测量:cèliáng", "误差:wùchā", "。:."),
        correctAnswer = "实验,过程,中,要,尽量,减少,测量,误差,。",
        audioToSpeak = "实验过程中要尽量减少测量误差。"
    ),

    Exercise(
        id = "u152_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s2_p1_m3_1", "尽量", "jǐnliàng", "semaksimal mungkin"),
            MatchPairItem("u152_s2_p1_m3_2", "据", "jù", "menurut / berdasarkan"),
            MatchPairItem("u152_s2_p1_m3_3", "录", "lù", "merekam / mencatat"),
            MatchPairItem("u152_s2_p1_m3_4", "实验", "shíyàn", "eksperimen / percobaan")
        )
    ),

    Exercise(
        id = "u152_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semaksimal mungkin",
        sentenceWithBlank = "尽量 (________)",
        targetHanzi = "尽量",
        targetPinyin = "jǐnliàng",
        correctAnswer = "jinliang",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "g", "u", "s", "h", "y", "e", "o"),
        audioToSpeak = "尽量"
    ),

    Exercise(
        id = "u152_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menurut laporan observasi terbaru, kualitas udara kota tahun ini membaik pesat.",
        targetHanzi = "据 最新 监测 报告 ， 今年 空气 质量 明显 改善 。",
        targetPinyin = "Jù zuìxīn jiāncè bàogào , jīnnián kōngqì zhìliàng míngxiǎn gǎishàn .",
        wordChips = listOf("据:Jù", "最新:zuìxīn", "监测:jiāncè", "报告:bàogào", "，:,", "今年:jīnnián", "空气:kōngqì", "质量:zhìliàng", "明显:míngxiǎn", "改善:gǎishàn", "。:."),
        correctAnswer = "据,最新,监测,报告,，,今年,空气,质量,明显,改善,。",
        illustrationRes = 0,
        audioToSpeak = "据最新监测报告，今年空气质量明显改善。"
    ),

    Exercise(
        id = "u152_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 工作 多 忙 ， 我们 也 要 尽量 保证 充足 睡眠 。",
        targetPinyin = "Wúlùn gōngzuò duō máng , wǒmen yě yào jǐnliàng bǎozhèng chōngzú shuìmián .",
        targetTranslation = "Betapapun sibuknya pekerjaan, kita tetap harus semaksimal mungkin menjaga tidur cukup.",
        correctAnswer = "Wúlùn gōngzuò duō máng , wǒmen yě yào jǐnliàng bǎozhèng chōngzú shuìmián .\n无论 工作 多 忙 ， 我们 也 要 尽量 保证 充足 睡眠 。",
        options = listOf(
            "Wúlùn gōngzuò duō máng , wǒmen yě yào jǐnliàng bǎozhèng chōngzú shuìmián .\n无论 工作 多 忙 ， 我们 也 要 尽量 保证 充足 睡眠 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "无论工作多忙，我们也要尽量保证充足睡眠。"
    ),

    Exercise(
        id = "u152_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据",
        targetPinyin = "jù",
        targetTranslation = "menurut / berdasarkan",
        correctAnswer = "menurut / berdasarkan",
        audioToSpeak = "据",
        pictureOptions = listOf(
            PictureOption("u152_s2_p1_opt7_1", "menurut / berdasarkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u152_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u152_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurut / berdasarkan",
        sentenceWithBlank = "据 (________)",
        targetHanzi = "据",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "i", "n", "l", "a", "g", "s", "h", "y", "e", "o"),
        audioToSpeak = "据"
    ),

    Exercise(
        id = "u152_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menurut statistik astronomi, malam ini akan terlihat hujan meteor yang indah.",
        targetHanzi = "据 天文 预报 ， 今晚 会 有 流星雨 。",
        targetPinyin = "Jù tiānwén yùbào , jīnwǎn huì yǒu liúxīngyǔ .",
        wordChips = listOf("据:Jù", "天文:tiānwén", "预报:yùbào", "，:,", "今晚:jīnwǎn", "会:huì", "有:yǒu", "流星雨:liúxīngyǔ", "。:."),
        correctAnswer = "据,天文,预报,，,今晚,会,有,流星雨,。",
        audioToSpeak = "据天文预报，今晚会有流星雨。"
    ),

    Exercise(
        id = "u152_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "据 专家 介绍 ， 这 项 新 发现 将 推动 医学 进步 。",
        targetPinyin = "Jù zhuānjiā jièshào , zhè xiàng xīn fāxiàn jiāng tuīdòng yīxué jìnbù .",
        targetTranslation = "Menurut penjelasan para ahli, penemuan baru ini akan mendorong kemajuan ilmu kedokteran.",
        correctAnswer = "Jù zhuānjiā jièshào , zhè xiàng xīn fāxiàn jiāng tuīdòng yīxué jìnbù .\n据 专家 介绍 ， 这 项 新 发现 将 推动 医学 进步 。",
        options = listOf(
            "Jù zhuānjiā jièshào , zhè xiàng xīn fāxiàn jiāng tuīdòng yīxué jìnbù .\n据 专家 介绍 ， 这 项 新 发现 将 推动 医学 进步 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "据专家介绍，这项新发现将推动医学进步。"
    )
)

val bab152Stage2Part2Exercises = listOf(
    Exercise(
        id = "u152_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录",
        targetPinyin = "lù",
        targetTranslation = "merekam / mencatat",
        correctAnswer = "merekam / mencatat",
        audioToSpeak = "录",
        pictureOptions = listOf(
            PictureOption("u152_s2_p2_opt1_1", "merekam / mencatat", "", R.drawable.art_digi_camera, true),
            PictureOption("u152_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami merekam seluruh proses percobaan dengan kamera untuk dipelajari ulang.",
        targetHanzi = "我们 用 相机 录 下 了 实验 过程 。",
        targetPinyin = "Wǒmen yòng xiàngjī lù xià le shíyàn guòchéng .",
        wordChips = listOf("我们:Wǒmen", "用:yòng", "相机:xiàngjī", "录:lù", "下:xià", "了:le", "实验:shíyàn", "过程:guòchéng", "。:."),
        correctAnswer = "我们,用,相机,录,下,了,实验,过程,。",
        audioToSpeak = "我们用相机录下了实验过程。"
    ),

    Exercise(
        id = "u152_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s2_p2_m3_1", "录", "lù", "merekam / mencatat"),
            MatchPairItem("u152_s2_p2_m3_2", "实验", "shíyàn", "eksperimen / percobaan"),
            MatchPairItem("u152_s2_p2_m3_3", "尽量", "jǐnliàng", "semaksimal mungkin"),
            MatchPairItem("u152_s2_p2_m3_4", "据", "jù", "menurut / berdasarkan")
        )
    ),

    Exercise(
        id = "u152_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekam / mencatat",
        sentenceWithBlank = "录 (________)",
        targetHanzi = "录",
        targetPinyin = "lù",
        correctAnswer = "lu",
        keyboardKeys = listOf("l", "u", "s", "h", "i", "y", "a", "n", "j", "g", "e", "o"),
        audioToSpeak = "录"
    ),

    Exercise(
        id = "u152_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah puluhan kali eksperimen, tim akhirnya membuktikan hipotesis tersebut.",
        targetHanzi = "经过 几十 次 实验 ， 团队 终于 验证 了 假设 。",
        targetPinyin = "Jīngguò jǐshí cì shíyàn , tuánduì zhōngyú yànzhèng le jiǎshè .",
        wordChips = listOf("经过:Jīngguò", "几十:jǐshí", "次:cì", "实验:shíyàn", "，:,", "团队:tuánduì", "终于:zhōngyú", "验证:yànzhèng", "了:le", "假设:jiǎshè", "。:."),
        correctAnswer = "经过,几十,次,实验,，,团队,终于,验证,了,假设,。",
        illustrationRes = 0,
        audioToSpeak = "经过几十次实验，团队终于验证了假设。"
    ),

    Exercise(
        id = "u152_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 段 精彩 的 讲座 完整 录 下来 留作 复习 。",
        targetPinyin = "Qǐng bǎ zhè duàn jīngcǎi de jiǎngzuò wánzhěng lù xiàlái liúzuò fùxí .",
        targetTranslation = "Tolong rekam kuliah umum yang menarik ini secara utuh sebagai bahan ulasan.",
        correctAnswer = "Qǐng bǎ zhè duàn jīngcǎi de jiǎngzuò wánzhěng lù xiàlái liúzuò fùxí .\n请 把 这 段 精彩 的 讲座 完整 录 下来 留作 复习 。",
        options = listOf(
            "Qǐng bǎ zhè duàn jīngcǎi de jiǎngzuò wánzhěng lù xiàlái liúzuò fùxí .\n请 把 这 段 精彩 的 讲座 完整 录 下来 留作 复习 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "请把这段精彩的讲座完整录下来留作复习。"
    ),

    Exercise(
        id = "u152_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验",
        targetPinyin = "shíyàn",
        targetTranslation = "eksperimen / percobaan",
        correctAnswer = "eksperimen / percobaan",
        audioToSpeak = "实验",
        pictureOptions = listOf(
            PictureOption("u152_s2_p2_opt7_1", "eksperimen / percobaan", "", R.drawable.art_edu_study, true),
            PictureOption("u152_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u152_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "eksperimen / percobaan",
        sentenceWithBlank = "实验 (________)",
        targetHanzi = "实验",
        targetPinyin = "shíyàn",
        correctAnswer = "shiyan",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "l", "u", "j", "g", "e", "o"),
        audioToSpeak = "实验"
    ),

    Exercise(
        id = "u152_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Eksperimen sains menuntut ketelitian tinggi dan kepatuhan pada aturan keselamatan.",
        targetHanzi = "科学 实验 必须 严格 遵守 安全 规范 。",
        targetPinyin = "Kēxué shíyàn bìxū yángé zūnshǒu ānquán guīfàn .",
        wordChips = listOf("科学:Kēxué", "实验:shíyàn", "必须:bìxū", "严格:yángé", "遵守:zūnshǒu", "安全:ānquán", "规范:guīfàn", "。:."),
        correctAnswer = "科学,实验,必须,严格,遵守,安全,规范,。",
        audioToSpeak = "科学实验必须严格遵守安全规范。"
    ),

    Exercise(
        id = "u152_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每 次 实验 结束 后 都 要 及时 整理 并 录 入 数据 。",
        targetPinyin = "Měi cì shíyàn jiéshù hòu dōu yào jíshí zhěnglǐ bìng lù rù shùjù .",
        targetTranslation = "Setiap selesai eksperimen harus segera merapikan dan memasukkan data ke catatan.",
        correctAnswer = "Měi cì shíyàn jiéshù hòu dōu yào jíshí zhěnglǐ bìng lù rù shùjù .\n每 次 实验 结束 后 都 要 及时 整理 并 录 入 数据 。",
        options = listOf(
            "Měi cì shíyàn jiéshù hòu dōu yào jíshí zhěnglǐ bìng lù rù shùjù .\n每 次 实验 结束 后 都 要 及时 整理 并 录 入 数据 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "每次实验结束后都要及时整理并录入数据。"
    )
)
