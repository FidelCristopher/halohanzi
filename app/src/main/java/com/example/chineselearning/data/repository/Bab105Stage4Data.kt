package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage4Part1Exercises = listOf(
    Exercise(
        id = "u105_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "是否",
        targetPinyin = "shìfǒu",
        targetTranslation = "apakah atau tidak",
        correctAnswer = "apakah atau tidak",
        audioToSpeak = "是否",
        pictureOptions = listOf(
            PictureOption("u105_s4_p1_opt1_1", "apakah atau tidak", "", R.drawable.art_log_question, true),
            PictureOption("u105_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u105_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong konfirmasi apakah sudah menerima email pemberitahuan ujian akhir.",
        targetHanzi = "请 确认 是否 收到 终极 测评 通知 邮件 。",
        targetPinyin = "Qǐng quèrèn shìfǒu shōudào zhōngjí cèpíng tōngzhī yóujiàn .",
        wordChips = listOf("请:Qǐng", "确认:quèrèn", "是否:shìfǒu", "收到:shōudào", "终极:zhōngjí", "测评:cèpíng", "通知:tōngzhī", "邮件:yóujiàn", "。:."),
        correctAnswer = "请,确认,是否,收到,终极,测评,通知,邮件,。",
        audioToSpeak = "请确认是否收到终极测评通知邮件。"
    ),

    Exercise(
        id = "u105_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s4_p1_m3_1", "是否", "shìfǒu", "apakah atau tidak"),
            MatchPairItem("u105_s4_p1_m3_2", "细", "xì", "halus / teliti / tipis"),
            MatchPairItem("u105_s4_p1_m3_3", "确认", "quèrèn", "konfirmasi"),
            MatchPairItem("u105_s4_p1_m3_4", "细节", "xìjié", "detail")
        )
    ),

    Exercise(
        id = "u105_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apakah atau tidak",
        sentenceWithBlank = "是否 (________)",
        targetHanzi = "是否",
        targetPinyin = "shìfǒu",
        correctAnswer = "shifou",
        keyboardKeys = listOf("s", "h", "i", "f", "o", "u", "a", "e", "n", "g", "x", "y"),
        audioToSpeak = "是否"
    ),

    Exercise(
        id = "u105_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengerjakan penelitian akademik harus teliti dan tidak boleh mengabaikan detail.",
        targetHanzi = "做 学术 研究 一定 要 心细 ， 不能 忽略 细节 。",
        targetPinyin = "Zuò xuéshù yánjiū yídìng yào xīnxì , bùnéng hūlüè xìjié .",
        wordChips = listOf("做:Zuò", "学术:xuéshù", "研究:yánjiū", "一定:yídìng", "要:yào", "心细:xīnxì", "，:,", "不能:bùnéng", "忽略:hūlüè", "细节:xìjié", "。:."),
        correctAnswer = "做,学术,研究,一定,要,心细,，,不能,忽略,细节,。",
        illustrationRes = 0,
        audioToSpeak = "做学术研究一定要心细，不能忽略细节。"
    ),

    Exercise(
        id = "u105_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 不 确定 他 是否 会 参加 明天 的 学术 研讨会 。",
        targetPinyin = "Wǒ bù quèdìng tā shìfǒu huì cānjiā míngtiān de xuéshù yántǎohuì .",
        targetTranslation = "Saya tidak yakin apakah dia akan menghadiri seminar akademik besok.",
        correctAnswer = "Wǒ bù quèdìng tā shìfǒu huì cānjiā míngtiān de xuéshù yántǎohuì .\n我 不 确定 他 是否 会 参加 明天 的 学术 研讨会 。",
        options = listOf(
            "Wǒ bù quèdìng tā shìfǒu huì cānjiā míngtiān de xuéshù yántǎohuì .\n我 不 确定 他 是否 会 参加 明天 的 学术 研讨会 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "我不确定他是否会参加明天的学术研讨会。"
    ),

    Exercise(
        id = "u105_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细",
        targetPinyin = "xì",
        targetTranslation = "halus / teliti / tipis",
        correctAnswer = "halus / teliti / tipis",
        audioToSpeak = "细",
        pictureOptions = listOf(
            PictureOption("u105_s4_p1_opt7_1", "halus / teliti / tipis", "", R.drawable.art_edu_notebook, true),
            PictureOption("u105_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u105_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u105_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halus / teliti / tipis",
        sentenceWithBlank = "细 (________)",
        targetHanzi = "细",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "s", "h", "y", "c"),
        audioToSpeak = "细"
    ),

    Exercise(
        id = "u105_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Benang ini terlalu tipis sehingga sangat mudah putus.",
        targetHanzi = "这 根 线 太 细 了 ， 很 容易 断 。",
        targetPinyin = "Zhè gēn xiàn tài xì le , hěn róngyì duàn .",
        wordChips = listOf("这:Zhè", "根:gēn", "线:xiàn", "太:tài", "细:xì", "了:le", "，:,", "很:hěn", "容易:róngyì", "断:duàn", "。:."),
        correctAnswer = "这,根,线,太,细,了,，,很,容易,断,。",
        audioToSpeak = "这根线太细了，很容易断。"
    ),

    Exercise(
        id = "u105_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 需要 仔细 检查 每 一 项 数据 是否 准确 。",
        targetPinyin = "Wǒmen xūyào zǐxì jiǎnchá měi yí xiàng shùjù shìfǒu zhǔnquè .",
        targetTranslation = "Kita perlu memeriksa dengan teliti apakah setiap data sudah akurat.",
        correctAnswer = "Wǒmen xūyào zǐxì jiǎnchá měi yí xiàng shùjù shìfǒu zhǔnquè .\n我们 需要 仔细 检查 每 一 项 数据 是否 准确 。",
        options = listOf(
            "Wǒmen xūyào zǐxì jiǎnchá měi yí xiàng shùjù shìfǒu zhǔnquè .\n我们 需要 仔细 检查 每 一 项 数据 是否 准确 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "我们需要仔细检查每一项数据是否准确。"
    )
)

val bab105Stage4Part2Exercises = listOf(
    Exercise(
        id = "u105_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夜晚",
        targetPinyin = "yèwǎn",
        targetTranslation = "malam hari",
        correctAnswer = "malam hari",
        audioToSpeak = "夜晚",
        pictureOptions = listOf(
            PictureOption("u105_s4_p2_opt1_1", "malam hari", "", R.drawable.art_action_sleep, true),
            PictureOption("u105_s4_p2_opt1_2", "pagi hari", "", R.drawable.art_sun_morning, false),
            PictureOption("u105_s4_p2_opt1_3", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u105_s4_p2_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u105_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari yang tenang paling cocok untuk membaca dan berpikir dengan saksama.",
        targetHanzi = "安静 的 夜晚 最 适合 静心 读书 和 思考 。",
        targetPinyin = "Ānjìng de yèwǎn zuì shìhé jìngxīn dúshū hé sīkǎo .",
        wordChips = listOf("安静:Ānjìng", "的:de", "夜晚:yèwǎn", "最:zuì", "适合:shìhé", "静心:jìngxīn", "读书:dúshū", "和:hé", "思考:sīkǎo", "。:."),
        correctAnswer = "安静,的,夜晚,最,适合,静心,读书,和,思考,。",
        audioToSpeak = "安静的夜晚最适合静心读书和思考。"
    ),

    Exercise(
        id = "u105_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s4_p2_m3_1", "夜晚", "yèwǎn", "malam hari"),
            MatchPairItem("u105_s4_p2_m3_2", "因此", "yīncǐ", "oleh karena itu"),
            MatchPairItem("u105_s4_p2_m3_3", "是否", "shìfǒu", "apakah atau tidak"),
            MatchPairItem("u105_s4_p2_m3_4", "细", "xì", "halus / teliti")
        )
    ),

    Exercise(
        id = "u105_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam hari",
        sentenceWithBlank = "夜晚 (________)",
        targetHanzi = "夜晚",
        targetPinyin = "yèwǎn",
        correctAnswer = "yewan",
        keyboardKeys = listOf("y", "e", "w", "a", "n", "i", "o", "u", "c", "s", "h", "g"),
        audioToSpeak = "夜晚"
    ),

    Exercise(
        id = "u105_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bersiap dengan sangat matang, oleh karena itu lulus ujian HSK 4 dengan lancar.",
        targetHanzi = "他 准备 得 很 充分 ， 因此 顺利 通过 了 考试 。",
        targetPinyin = "Tā zhǔnbèi de hěn chōngfèn , yīncǐ shùnlì tōngguò le kǎoshì .",
        wordChips = listOf("他:Tā", "准备:zhǔnbèi", "得:de", "很:hěn", "充分:chōngfèn", "，:,", "因此:yīncǐ", "顺利:shùnlì", "通过:tōngguò", "了:le", "考试:kǎoshì", "。:."),
        correctAnswer = "他,准备,得,很,充分,，,因此,顺利,通过,了,考试,。",
        illustrationRes = 0,
        audioToSpeak = "他准备得很充分，因此顺利通过了考试。"
    ),

    Exercise(
        id = "u105_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 夜晚 非常 美丽 ， 灯光 照亮 了 整 条 街道 。",
        targetPinyin = "Zhèlǐ de yèwǎn fēicháng měilì , dēngguāng zhàoliàng le zhěng tiáo jiēdào .",
        targetTranslation = "Malam hari di sini sangat indah, cahaya lampu menerangi seluruh jalan.",
        correctAnswer = "Zhèlǐ de yèwǎn fēicháng měilì , dēngguāng zhàoliàng le zhěng tiáo jiēdào .\n这里 的 夜晚 非常 美丽 ， 灯光 照亮 了 整 条 街道 。",
        options = listOf(
            "Zhèlǐ de yèwǎn fēicháng měilì , dēngguāng zhàoliàng le zhěng tiáo jiēdào .\n这里 的 夜晚 非常 美丽 ， 灯光 照亮 了 整 条 街道 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这里的夜晚非常美丽，灯光照亮了整条街道。"
    ),

    Exercise(
        id = "u105_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因此",
        targetPinyin = "yīncǐ",
        targetTranslation = "oleh karena itu",
        correctAnswer = "oleh karena itu",
        audioToSpeak = "因此",
        pictureOptions = listOf(
            PictureOption("u105_s4_p2_opt7_1", "oleh karena itu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u105_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u105_s4_p2_opt7_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s4_p2_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u105_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh karena itu",
        sentenceWithBlank = "因此 (________)",
        targetHanzi = "因此",
        targetPinyin = "yīncǐ",
        correctAnswer = "yinci",
        keyboardKeys = listOf("y", "i", "n", "c", "a", "e", "o", "u", "s", "h", "w", "x"),
        audioToSpeak = "因此"
    ),

    Exercise(
        id = "u105_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan sangat deras, oleh karena itu pertandingan luar ruangan ditunda.",
        targetHanzi = "雨 很 大 ， 因此 户外 比赛 推迟 了 。",
        targetPinyin = "Yǔ hěn dà , yīncǐ hùwài bǐsài tuīchí le .",
        wordChips = listOf("雨:Yǔ", "很:hěn", "大:dà", "，:,", "因此:yīncǐ", "户外:hùwài", "比赛:bǐsài", "推迟:tuīchí", "了:le", "。:."),
        correctAnswer = "雨,很,大,，,因此,户外,比赛,推迟,了,。",
        audioToSpeak = "雨很大，因此户外比赛推迟了。"
    ),

    Exercise(
        id = "u105_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 每天 坚持 复习 ， 因此 汉语 进步 得 非常 快 。",
        targetPinyin = "Tā měitiān jiānchí fùxí , yīncǐ Hànyǔ jìnbù de fēicháng kuài .",
        targetTranslation = "Dia tekun mengulang pelajaran setiap hari, oleh karena itu bahasa Mandarinnya maju sangat cepat.",
        correctAnswer = "Tā měitiān jiānchí fùxí , yīncǐ Hànyǔ jìnbù de fēicháng kuài .\n他 每天 坚持 复习 ， 因此 汉语 进步 得 非常 快 。",
        options = listOf(
            "Tā měitiān jiānchí fùxí , yīncǐ Hànyǔ jìnbù de fēicháng kuài .\n他 每天 坚持 复习 ， 因此 汉语 进步 得 非常 快 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "他每天坚持复习，因此汉语进步得非常快。"
    )
)
