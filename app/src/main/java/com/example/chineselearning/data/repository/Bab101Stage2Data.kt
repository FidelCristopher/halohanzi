package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage2Part1Exercises = listOf(
    Exercise(
        id = "u101_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        targetTranslation = "ternyata / tak terduga",
        correctAnswer = "ternyata / tak terduga",
        audioToSpeak = "竟然",
        pictureOptions = listOf(
            PictureOption("u101_s2_p1_opt1_1", "ternyata / tak terduga", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u101_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u101_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u101_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u101_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Proyek rumit itu ternyata berhasil diselesaikan tim hanya dalam waktu tiga hari.",
        targetHanzi = "那 项 复杂 任务 他们 竟然 三天 就 顺利 完成 了 。",
        targetPinyin = "Nà xiàng fùzá rènwu tāmen jìngrán sāntiān jiù shùnlì wánchéng le .",
        wordChips = listOf("那:Nà", "项:xiàng", "复杂:fùzá", "任务:rènwu", "他们:tāmen", "竟然:jìngrán", "三天:sāntiān", "就:jiù", "顺利:shùnlì", "完成:wánchéng", "了:le", "。:."),
        correctAnswer = "那,项,复杂,任务,他们,竟然,三天,就,顺利,完成,了,。",
        audioToSpeak = "那项复杂任务他们竟然三天就顺利完成了。"
    ),

    Exercise(
        id = "u101_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p1_m3_1", "竟然", "jìngrán", "ternyata / luar dugaan"),
            MatchPairItem("u101_s2_p1_m3_2", "空", "kòng", "waktu luang / kosong"),
            MatchPairItem("u101_s2_p1_m3_3", "抽空", "chōukòng", "meluangkan waktu"),
            MatchPairItem("u101_s2_p1_m3_4", "顺利", "shùnlì", "lancar")
        )
    ),

    Exercise(
        id = "u101_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ternyata / tak terduga",
        sentenceWithBlank = "竟然 (________)",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        correctAnswer = "jingran",
        keyboardKeys = listOf("j", "i", "n", "g", "r", "a", "e", "o", "u", "b", "d", "s"),
        audioToSpeak = "竟然"
    ),

    Exercise(
        id = "u101_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika akhir pekan ini kamu punya waktu luang, mari kita bahas jadwal langkah berikutnya.",
        targetHanzi = "周末 如果 你 有 空 ， 我们 一起 核对 下一步 计划 。",
        targetPinyin = "Zhōumò rúguǒ nǐ yǒu kòng , wǒmen yìqǐ héduì xiàyíbù jìhuà .",
        wordChips = listOf("周末:Zhōumò", "如果:rúguǒ", "你:nǐ", "有:yǒu", "空:kòng", "，:,", "我们:wǒmen", "一起:yìqǐ", "核对:héduì", "下一步:xiàyíbù", "计划:jìhuà", "。:."),
        correctAnswer = "周末,如果,你,有,空,，,我们,一起,核对,下一步,计划,。",
        illustrationRes = 0,
        audioToSpeak = "周末如果你有空，我们一起核对下一步计划。"
    ),

    Exercise(
        id = "u101_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没想到 十年 过去 了 ， 他 竟然 还 记得 这 件 事 。",
        targetPinyin = "Méixiǎngdào shínián guòqù le , tā jìngrán hái jìde zhè jiàn shì .",
        targetTranslation = "Tak disangka sepuluh tahun berlalu, dia ternyata masih mengingat hal ini.",
        correctAnswer = "Méixiǎngdào shínián guòqù le , tā jìngrán hái jìde zhè jiàn shì .\n没想到 十年 过去 了 ， 他 竟然 还 记得 这 件 事 。",
        options = listOf(
            "Méixiǎngdào shínián guòqù le , tā jìngrán hái jìde zhè jiàn shì .\n没想到 十年 过去 了 ， 他 竟然 还 记得 这 件 事 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "没想到十年过去了，他竟然还记得这件事。"
    ),

    Exercise(
        id = "u101_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kòng",
        targetTranslation = "waktu luang / kosong",
        correctAnswer = "waktu luang / kosong",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u101_s2_p1_opt7_1", "waktu luang / kosong", "", R.drawable.art_cal_today, true),
            PictureOption("u101_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u101_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u101_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u101_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu luang / kosong",
        sentenceWithBlank = "空 (________)",
        targetHanzi = "空",
        targetPinyin = "kòng",
        correctAnswer = "kong",
        keyboardKeys = listOf("k", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "s"),
        audioToSpeak = "空"
    ),

    Exercise(
        id = "u101_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun sibuk, ia selalu menyisihkan waktu luang setiap hari untuk membaca.",
        targetHanzi = "工作 再 忙 ， 他 每天 也 会 抽 空 读书 半 小时 。",
        targetPinyin = "Gōngzuò zài máng , tā měitiān yě huì chōu kòng dúshū bàn xiǎoshí .",
        wordChips = listOf("工作:Gōngzuò", "再:zài", "忙:máng", "，:,", "他:tā", "每天:měitiān", "也:yě", "会:huì", "抽:chōu", "空:kòng", "读书:dúshū", "半:bàn", "小时:xiǎoshí", "。:."),
        correctAnswer = "工作,再,忙,，,他,每天,也,会,抽,空,读书,半,小时,。",
        audioToSpeak = "工作再忙，他每天也会抽空读书半小时。"
    ),

    Exercise(
        id = "u101_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p1_m10_1", "竟然", "jìngrán", "tak disangka"),
            MatchPairItem("u101_s2_p1_m10_2", "有空", "yǒukòng", "ada waktu luang"),
            MatchPairItem("u101_s2_p1_m10_3", "下一步", "xiàyíbù", "langkah berikut"),
            MatchPairItem("u101_s2_p1_m10_4", "记住", "jìzhù", "mengingat")
        )
    )
)

val bab101Stage2Part2Exercises = listOf(
    Exercise(
        id = "u101_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        targetTranslation = "masih sempat",
        correctAnswer = "masih sempat",
        audioToSpeak = "来得及",
        pictureOptions = listOf(
            PictureOption("u101_s2_p2_opt1_1", "masih sempat", "", R.drawable.art_sport_running, true),
            PictureOption("u101_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u101_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u101_s2_p2_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u101_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan khawatir, masih ada setengah jam sebelum kereta berangkat, kita pasti sempat.",
        targetHanzi = "别 着急 ， 离 发车 还 有 半 小时 ， 肯定 来得及 。",
        targetPinyin = "Bié zháojí , lí fāchē hái yǒu bàn xiǎoshí , kěndìng láidejí .",
        wordChips = listOf("别:Bié", "着急:zháojí", "，:,", "离:lí", "发车:fāchē", "还:hái", "有:yǒu", "半:bàn", "小时:xiǎoshí", "，:,", "肯定:kěndìng", "来得及:láidejí", "。:."),
        correctAnswer = "别,着急,，,离,发车,还,有,半,小时,，,肯定,来得及,。",
        audioToSpeak = "别着急，离发车还有半小时，肯定来得及。"
    ),

    Exercise(
        id = "u101_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p2_m3_1", "来得及", "láidejí", "masih sempat"),
            MatchPairItem("u101_s2_p2_m3_2", "秒", "miǎo", "detik"),
            MatchPairItem("u101_s2_p2_m3_3", "计时", "jìshí", "menghitung waktu"),
            MatchPairItem("u101_s2_p2_m3_4", "纪录", "jìlù", "rekor")
        )
    ),

    Exercise(
        id = "u101_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih sempat",
        sentenceWithBlank = "来得及 (________)",
        targetHanzi = "来得及",
        targetPinyin = "láidejí",
        correctAnswer = "laideji",
        keyboardKeys = listOf("l", "a", "i", "d", "e", "j", "o", "u", "n", "g", "b", "s"),
        audioToSpeak = "来得及"
    ),

    Exercise(
        id = "u101_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelari cepat itu menuntaskan lomba lari seratus meter hanya dalam sepuluh detik.",
        targetHanzi = "这 名 短跑 选手 只 用 了 十 秒 就 冲过 终点 。",
        targetPinyin = "Zhè míng duǎnpǎo xuǎnshǒu zhǐ yòng le shí miǎo jiù chōngguò zhōngdiǎn .",
        wordChips = listOf("这:Zhè", "名:míng", "短跑:duǎnpǎo", "选手:xuǎnshǒu", "只:zhǐ", "用:yòng", "了:le", "十:shí", "秒:miǎo", "就:jiù", "冲过:chōngguò", "终点:zhōngdiǎn", "。:."),
        correctAnswer = "这,名,短跑,选手,只,用,了,十,秒,就,冲过,终点,。",
        illustrationRes = 0,
        audioToSpeak = "这名短跑选手只用了十秒就冲过终点。"
    ),

    Exercise(
        id = "u101_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 抓紧 行动 还 来得及 赶上 最后 一 趟 地铁 。",
        targetPinyin = "Xiànzài zhuājǐn xíngdòng hái láidejí gǎnshàng zuìhòu yí tàng dìtiě .",
        targetTranslation = "Sekarang bergerak cepat masih sempat mengejar kereta bawah tanah terakhir.",
        correctAnswer = "Xiànzài zhuājǐn xíngdòng hái láidejí gǎnshàng zuìhòu yí tàng dìtiě .\n现在 抓紧 行动 还 来得及 赶上 最后 一 趟 地铁 。",
        options = listOf(
            "Xiànzài zhuājǐn xíngdòng hái láidejí gǎnshàng zuìhòu yí tàng dìtiě .\n现在 抓紧 行动 还 来得及 赶上 最后 一 趟 地铁 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "现在抓紧行动还来得及赶上最后一趟地铁。"
    ),

    Exercise(
        id = "u101_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秒",
        targetPinyin = "miǎo",
        targetTranslation = "detik",
        correctAnswer = "detik",
        audioToSpeak = "秒",
        pictureOptions = listOf(
            PictureOption("u101_s2_p2_opt7_1", "detik", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u101_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u101_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u101_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u101_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "detik",
        sentenceWithBlank = "秒 (________)",
        targetHanzi = "秒",
        targetPinyin = "miǎo",
        correctAnswer = "miao",
        keyboardKeys = listOf("m", "i", "a", "o", "e", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "秒"
    ),

    Exercise(
        id = "u101_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam penyelamatan darurat, setiap satu detik pun amat berharga bagi nyawa manusia.",
        targetHanzi = "在 紧急 救援 中 ， 每 一 分 每 一 秒 都 极其 宝贵 。",
        targetPinyin = "Zài jǐnjí jiùyuán zhōng , měi yì fēn měi yì miǎo dōu jíqí bǎoguì .",
        wordChips = listOf("在:Zài", "紧急:jǐnjí", "救援:jiùyuán", "中:zhōng", "，:,", "每:měi", "一:yì", "分:fēn", "每:měi", "一:yì", "秒:miǎo", "都:dōu", "极其:jíqí", "宝贵:bǎoguì", "。:."),
        correctAnswer = "在,紧急,救援,中,，,每,一,分,每,一,秒,都,极其,宝贵,。",
        audioToSpeak = "在紧急救援中，每一分每一秒都极其宝贵。"
    ),

    Exercise(
        id = "u101_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s2_p2_m10_1", "来得及", "láidejí", "keburu / cukup waktu"),
            MatchPairItem("u101_s2_p2_m10_2", "秒", "miǎo", "satuan detik"),
            MatchPairItem("u101_s2_p2_m10_3", "抓紧", "zhuājǐn", "memanfaatkan segera"),
            MatchPairItem("u101_s2_p2_m10_4", "终点", "zhōngdiǎn", "garis finis")
        )
    )
)
