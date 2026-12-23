package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage1Part1Exercises = listOf(
    Exercise(
        id = "u151_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登记",
        targetPinyin = "dēngjì",
        targetTranslation = "mendaftar / mencatat",
        correctAnswer = "mendaftar / mencatat",
        audioToSpeak = "登记",
        pictureOptions = listOf(
            PictureOption("u151_s1_p1_opt1_1", "mendaftar / mencatat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u151_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u151_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum memasuki laboratorium, semua pengunjung harap mendaftar nama di meja depan.",
        targetHanzi = "进入 实验室 前 请 先 在 前台 登记 。",
        targetPinyin = "Jìnrù shíyànshì qián qǐng xiān zài qiántái dēngjì .",
        wordChips = listOf("进入:Jìnrù", "实验室:shíyànshì", "前:qián", "请:qǐng", "先:xiān", "在:zài", "前台:qiántái", "登记:dēngjì", "。:."),
        correctAnswer = "进入,实验室,前,请,先,在,前台,登记,。",
        audioToSpeak = "进入实验室前请先在前台登记。"
    ),

    Exercise(
        id = "u151_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s1_p1_m3_1", "登记", "dēngjì", "mendaftar / mencatat"),
            MatchPairItem("u151_s1_p1_m3_2", "观察", "guānchá", "mengamati"),
            MatchPairItem("u151_s1_p1_m3_3", "汗水", "hànshuǐ", "keringat"),
            MatchPairItem("u151_s1_p1_m3_4", "集中", "jízhōng", "berkonsentrasi")
        )
    ),

    Exercise(
        id = "u151_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaftar / mencatat",
        sentenceWithBlank = "登记 (________)",
        targetHanzi = "登记",
        targetPinyin = "dēngjì",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "u", "a", "c", "h", "s", "o"),
        audioToSpeak = "登记"
    ),

    Exercise(
        id = "u151_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para siswa mengamati pertumbuhan tanaman dengan teliti di kebun percobaan.",
        targetHanzi = "学生 们 仔细 观察 植物 的 生长 变化 。",
        targetPinyin = "Xuésheng men zǐxì guānchá zhíwù de shēngzhǎng biànhuà .",
        wordChips = listOf("学生:Xuésheng", "们:men", "仔细:zǐxì", "观察:guānchá", "植物:zhíwù", "的:de", "生长:shēngzhǎng", "变化:biànhuà", "。:."),
        correctAnswer = "学生,们,仔细,观察,植物,的,生长,变化,。",
        illustrationRes = 0,
        audioToSpeak = "学生们仔细观察植物的生长变化。"
    ),

    Exercise(
        id = "u151_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 携带 身份证 在 服务台 办理 信息 登记 。",
        targetPinyin = "Qǐng xiédài shēnfènzhèng zài fúwùtái bànlǐ xìnxī dēngjì .",
        targetTranslation = "Mohon bawa kartu identitas untuk mengurus pendaftaran informasi di meja layanan.",
        correctAnswer = "Qǐng xiédài shēnfènzhèng zài fúwùtái bànlǐ xìnxī dēngjì .\n请 携带 身份证 在 服务台 办理 信息 登记 。",
        options = listOf(
            "Qǐng xiédài shēnfènzhèng zài fúwùtái bànlǐ xìnxī dēngjì .\n请 携带 身份证 在 服务台 办理 信息 登记 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "请携带身份证在服务台办理信息登记。"
    ),

    Exercise(
        id = "u151_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观察",
        targetPinyin = "guānchá",
        targetTranslation = "mengamati",
        correctAnswer = "mengamati",
        audioToSpeak = "观察",
        pictureOptions = listOf(
            PictureOption("u151_s1_p1_opt7_1", "mengamati", "", R.drawable.art_edu_study, true),
            PictureOption("u151_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u151_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengamati",
        sentenceWithBlank = "观察 (________)",
        targetHanzi = "观察",
        targetPinyin = "guānchá",
        correctAnswer = "guancha",
        keyboardKeys = listOf("g", "u", "a", "n", "c", "h", "d", "e", "j", "i", "s", "o"),
        audioToSpeak = "观察"
    ),

    Exercise(
        id = "u151_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daya pengamatan yang tajam adalah kemampuan penting bagi setiap peneliti.",
        targetHanzi = "敏锐 的 观察 力 是 研究 者 必备 能力 。",
        targetPinyin = "Mǐnruì de guānchá lì shì yánjiū zhě bìbèi nénglì .",
        wordChips = listOf("敏锐:Mǐnruì", "的:de", "观察:guānchá", "力:lì", "是:shì", "研究:yánjiū", "者:zhě", "必备:bìbèi", "能力:nénglì", "。:."),
        correctAnswer = "敏锐,的,观察,力,是,研究,者,必备,能力,。",
        audioToSpeak = "敏锐的观察力是研究者必备能力。"
    ),

    Exercise(
        id = "u151_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 长期 细致 观察 ， 她 发现 了 鸟类 迁徙 的 规律 。",
        targetPinyin = "Tōngguò chángqī xìzhì guānchá , tā fāxiàn le niǎolèi qiānxǐ de guīlǜ .",
        targetTranslation = "Melalui pengamatan teliti jangka panjang, dia menemukan pola migrasi burung.",
        correctAnswer = "Tōngguò chángqī xìzhì guānchá , tā fāxiàn le niǎolèi qiānxǐ de guīlǜ .\n通过 长期 细致 观察 ， 她 发现 了 鸟类 迁徙 的 规律 。",
        options = listOf(
            "Tōngguò chángqī xìzhì guānchá , tā fāxiàn le niǎolèi qiānxǐ de guīlǜ .\n通过 长期 细致 观察 ， 她 发现 了 鸟类 迁徙 的 规律 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "通过长期细致观察，她发现了鸟类迁徙的规律。"
    )
)

val bab151Stage1Part2Exercises = listOf(
    Exercise(
        id = "u151_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗水",
        targetPinyin = "hànshuǐ",
        targetTranslation = "keringat",
        correctAnswer = "keringat",
        audioToSpeak = "汗水",
        pictureOptions = listOf(
            PictureOption("u151_s1_p2_opt1_1", "keringat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u151_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u151_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di balik setiap pencapaian gemilang tersimpan keringat kerja keras yang panjang.",
        targetHanzi = "每 一 份 成绩 背后 都 凝结 着 汗水 。",
        targetPinyin = "Měi yí fèn chéngjì bèihòu dōu níngjié zhe hànshuǐ .",
        wordChips = listOf("每:Měi", "一:yí", "份:fèn", "成绩:chéngjì", "背后:bèihòu", "都:dōu", "凝结:níngjié", "着:zhe", "汗水:hànshuǐ", "。:."),
        correctAnswer = "每,一,份,成绩,背后,都,凝结,着,汗水,。",
        audioToSpeak = "每一份成绩背后都凝结着汗水。"
    ),

    Exercise(
        id = "u151_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s1_p2_m3_1", "汗水", "hànshuǐ", "keringat"),
            MatchPairItem("u151_s1_p2_m3_2", "集中", "jízhōng", "berkonsentrasi"),
            MatchPairItem("u151_s1_p2_m3_3", "登记", "dēngjì", "mendaftar"),
            MatchPairItem("u151_s1_p2_m3_4", "观察", "guānchá", "mengamati")
        )
    ),

    Exercise(
        id = "u151_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keringat",
        sentenceWithBlank = "汗水 (________)",
        targetHanzi = "汗水",
        targetPinyin = "hànshuǐ",
        correctAnswer = "hanshui",
        keyboardKeys = listOf("h", "a", "n", "s", "u", "i", "j", "z", "o", "g", "d", "e"),
        audioToSpeak = "汗水"
    ),

    Exercise(
        id = "u151_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membaca buku, matikan notifikasi ponsel agar pikiran dapat berkonsentrasi penuh.",
        targetHanzi = "读书 时 关掉 手机 通知 才 能 集中 注意力 。",
        targetPinyin = "Dúshū shí guāndiào shǒujī tōngzhī cái néng jízhōng zhùyìlì .",
        wordChips = listOf("读书:Dúshū", "时:shí", "关掉:guāndiào", "手机:shǒujī", "通知:tōngzhī", "才:cái", "能:néng", "集中:jízhōng", "注意力:zhùyìlì", "。:."),
        correctAnswer = "读书,时,关掉,手机,通知,才,能,集中,注意力,。",
        illustrationRes = 0,
        audioToSpeak = "读书时关掉手机通知才能集中注意力。"
    ),

    Exercise(
        id = "u151_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员 挥洒 汗水 ， 终于 在 赛场 上 赢得 金牌 。",
        targetPinyin = "Yùndòngyuán huīsǎ hànshuǐ , zhōngyú zài sàichǎng shàng yíngdé jīnpái .",
        targetTranslation = "Atlet mencurahkan keringat dan akhirnya memenangkan medali emas di arena lomba.",
        correctAnswer = "Yùndòngyuán huīsǎ hànshuǐ , zhōngyú zài sàichǎng shàng yíngdé jīnpái .\n运动员 挥洒 汗水 ， 终于 在 赛场 上 赢得 金牌 。",
        options = listOf(
            "Yùndòngyuán huīsǎ hànshuǐ , zhōngyú zài sàichǎng shàng yíngdé jīnpái .\n运动员 挥洒 汗水 ， 终于 在 赛场 上 赢得 金牌 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "运动员挥洒汗水，终于在赛场上赢得金牌。"
    ),

    Exercise(
        id = "u151_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集中",
        targetPinyin = "jízhōng",
        targetTranslation = "berkonsentrasi / terpusat",
        correctAnswer = "berkonsentrasi / terpusat",
        audioToSpeak = "集中",
        pictureOptions = listOf(
            PictureOption("u151_s1_p2_opt7_1", "berkonsentrasi / terpusat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u151_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u151_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkonsentrasi / terpusat",
        sentenceWithBlank = "集中 (________)",
        targetHanzi = "集中",
        targetPinyin = "jízhōng",
        correctAnswer = "jizhong",
        keyboardKeys = listOf("j", "i", "z", "h", "o", "n", "g", "a", "s", "u", "d", "e"),
        audioToSpeak = "集中"
    ),

    Exercise(
        id = "u151_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita sebaiknya memusatkan tenaga untuk menuntaskan tugas paling penting lebih dulu.",
        targetHanzi = "我们 应当 集中 精力 完成 核心 任务 。",
        targetPinyin = "Wǒmen yīngdāng jízhōng jīnglì wánchéng héxīn rènwu .",
        wordChips = listOf("我们:Wǒmen", "应当:yīngdāng", "集中:jízhōng", "精力:jīnglì", "完成:wánchéng", "核心:héxīn", "任务:rènwu", "。:."),
        correctAnswer = "我们,应当,集中,精力,完成,核心,任务,。",
        audioToSpeak = "我们应当集中精力完成核心任务。"
    ),

    Exercise(
        id = "u151_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 先 集中 讨论 半 小时 ， 再 分工 执行 计划 。",
        targetPinyin = "Dàjiā xiān jízhōng tǎolùn bàn xiǎoshí , zài fēngōng zhíxíng jìhuà .",
        targetTranslation = "Semua berkumpul berdiskusi selama setengah jam dulu, lalu berbagi tugas menjalankan rencana.",
        correctAnswer = "Dàjiā xiān jízhōng tǎolùn bàn xiǎoshí , zài fēngōng zhíxíng jìhuà .\n大家 先 集中 讨论 半 小时 ， 再 分工 执行 计划 。",
        options = listOf(
            "Dàjiā xiān jízhōng tǎolùn bàn xiǎoshí , zài fēngōng zhíxíng jìhuà .\n大家 先 集中 讨论 半 小时 ， 再 分工 执行 计划 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "大家先集中讨论半小时，再分工执行计划。"
    )
)
