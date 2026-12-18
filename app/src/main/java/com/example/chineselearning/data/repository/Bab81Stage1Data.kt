package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage1Part1Exercises = listOf(
    Exercise(
        id = "u81_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安检",
        targetPinyin = "ānjiǎn",
        targetTranslation = "pemeriksaan keamanan",
        correctAnswer = "pemeriksaan keamanan",
        audioToSpeak = "安检",
        pictureOptions = listOf(
            PictureOption("u81_s1_p1_opt1_1", "pemeriksaan keamanan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u81_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u81_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u81_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u81_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan siapkan paspor untuk melewati pemeriksaan keamanan.",
        targetHanzi = "请 准备 好 护照 通过 安检 。",
        targetPinyin = "Qǐng zhǔnbèi hǎo hùzhào tōngguò ānjiǎn .",
        wordChips = listOf("请:Qǐng", "准备:zhǔnbèi", "好:hǎo", "护照:hùzhào", "通过:tōngguò", "安检:ānjiǎn", "。:."),
        correctAnswer = "请,准备,好,护照,通过,安检,。",
        audioToSpeak = "请准备好护照通过安检。"
    ),

    Exercise(
        id = "u81_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p1_m3_1", "安检", "ānjiǎn", "pemeriksaan keamanan"),
            MatchPairItem("u81_s1_p1_m3_2", "乘", "chéng", "naik / mengendarai"),
            MatchPairItem("u81_s1_p1_m3_3", "护照", "hùzhào", "paspor"),
            MatchPairItem("u81_s1_p1_m3_4", "行李", "xíngli", "bagasi")
        )
    ),

    Exercise(
        id = "u81_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemeriksaan keamanan",
        sentenceWithBlank = "安检 (________)",
        targetHanzi = "安检",
        targetPinyin = "ānjiǎn",
        correctAnswer = "anjian",
        keyboardKeys = listOf("a", "n", "j", "i", "e", "o", "u", "c", "h", "g", "d", "k"),
        audioToSpeak = "安检"
    ),

    Exercise(
        id = "u81_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berencana naik pesawat pagi ke Beijing.",
        targetHanzi = "我们 打算 乘 早班 飞机 去 北京 。",
        targetPinyin = "Wǒmen dǎsuàn chéng zǎobān fēijī qù Běijīng .",
        wordChips = listOf("我们:Wǒmen", "打算:dǎsuàn", "乘:chéng", "早班:zǎobān", "飞机:fēijī", "去:qù", "北京:Běijīng", "。:."),
        correctAnswer = "我们,打算,乘,早班,飞机,去,北京,。",
        illustrationRes = 0,
        audioToSpeak = "我们打算乘早班飞机去北京。"
    ),

    Exercise(
        id = "u81_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前 要 提前 两 小时 办理 安检 。",
        targetPinyin = "Chūfā qián yào tíqián liǎng xiǎoshí bànlǐ ānjiǎn .",
        targetTranslation = "Sebelum berangkat harus menjalani pemeriksaan keamanan dua jam lebih awal.",
        correctAnswer = "Chūfā qián yào tíqián liǎng xiǎoshí bànlǐ ānjiǎn .\n出发 前 要 提前 两 小时 办理 安检 。",
        options = listOf(
            "Chūfā qián yào tíqián liǎng xiǎoshí bànlǐ ānjiǎn .\n出发 前 要 提前 两 小时 办理 安检 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ chī wǎnfàn .\n今天 晚上 我们 在 家 一起 吃 晚饭 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán pǎobù duànliàn .\n他 每天 早上 都 去 公园 跑步 锻炼 。"
        ),
        audioToSpeak = "出发前要提前两小时办理安检。"
    ),

    Exercise(
        id = "u81_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        targetTranslation = "naik kendaraan",
        correctAnswer = "naik kendaraan",
        audioToSpeak = "乘",
        pictureOptions = listOf(
            PictureOption("u81_s1_p1_opt7_1", "naik kendaraan", "", R.drawable.art_trans_train, true),
            PictureOption("u81_s1_p1_opt7_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u81_s1_p1_opt7_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u81_s1_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u81_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik / mengendarai",
        sentenceWithBlank = "乘 (________)",
        targetHanzi = "乘",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "j", "k", "m"),
        audioToSpeak = "乘"
    ),

    Exercise(
        id = "u81_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sering naik kereta cepat ke Shanghai untuk bekerja.",
        targetHanzi = "他 经常 乘 高铁 去 上海 工作 。",
        targetPinyin = "Tā jīngcháng chéng gāotiě qù Shànghǎi gōngzuò .",
        wordChips = listOf("他:Tā", "经常:jīngcháng", "乘:chéng", "高铁:gāotiě", "去:qù", "上海:Shànghǎi", "工作:gōngzuò", "。:."),
        correctAnswer = "他,经常,乘,高铁,去,上海,工作,。",
        audioToSpeak = "他经常乘高铁去上海工作。"
    ),

    Exercise(
        id = "u81_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p1_m10_1", "安检", "ānjiǎn", "cek keamanan"),
            MatchPairItem("u81_s1_p1_m10_2", "乘", "chéng", "menaiki"),
            MatchPairItem("u81_s1_p1_m10_3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u81_s1_p1_m10_4", "提前", "tíqián", "lebih awal")
        )
    )
)

val bab81Stage1Part2Exercises = listOf(
    Exercise(
        id = "u81_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        targetTranslation = "penumpang",
        correctAnswer = "penumpang",
        audioToSpeak = "乘客",
        pictureOptions = listOf(
            PictureOption("u81_s1_p2_opt1_1", "penumpang", "", R.drawable.art_work_gentleman, true),
            PictureOption("u81_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u81_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u81_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u81_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh penumpang harap mengencangkan sabuk pengaman.",
        targetHanzi = "各位 乘客 请 系 好 安全带 。",
        targetPinyin = "Gèwèi chéngkè qǐng jì hǎo ānquándài .",
        wordChips = listOf("各位:Gèwèi", "乘客:chéngkè", "请:qǐng", "系:jì", "好:hǎo", "安全带:ānquándài", "。:."),
        correctAnswer = "各位,乘客,请,系,好,安全带,。",
        audioToSpeak = "各位乘客请系好安全带。"
    ),

    Exercise(
        id = "u81_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p2_m3_1", "乘客", "chéngkè", "penumpang"),
            MatchPairItem("u81_s1_p2_m3_2", "出差", "chūchāi", "perjalanan bisnis"),
            MatchPairItem("u81_s1_p2_m3_3", "安全带", "ānquándài", "sabuk pengaman"),
            MatchPairItem("u81_s1_p2_m3_4", "机场", "jīchǎng", "bandara")
        )
    ),

    Exercise(
        id = "u81_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penumpang",
        sentenceWithBlank = "乘客 (________)",
        targetHanzi = "乘客",
        targetPinyin = "chéngkè",
        correctAnswer = "chengke",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "k", "a", "i", "o", "u", "d", "t"),
        audioToSpeak = "乘客"
    ),

    Exercise(
        id = "u81_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minggu depan manajer akan pergi perjalanan bisnis ke Guangzhou.",
        targetHanzi = "下周 经理 要 去 广州 出差 。",
        targetPinyin = "Xiàzhōu jīnglǐ yào qù Guǎngzhōu chūchāi .",
        wordChips = listOf("下周:Xiàzhōu", "经理:jīnglǐ", "要:yào", "去:qù", "广州:Guǎngzhōu", "出差:chūchāi", "。:."),
        correctAnswer = "下周,经理,要,去,广州,出差,。",
        illustrationRes = 0,
        audioToSpeak = "下周经理要去广州出差。"
    ),

    Exercise(
        id = "u81_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 经常 去 外地 出差 ， 顺便 给 我们 买 礼物 。",
        targetPinyin = "Bàba jīngcháng qù wàidì chūchāi , shùnbiàn gěi wǒmen mǎi lǐwù .",
        targetTranslation = "Ayah sering dinas ke luar kota, sekalian membelikan kami oleh-oleh.",
        correctAnswer = "Bàba jīngcháng qù wàidì chūchāi , shùnbiàn gěi wǒmen mǎi lǐwù .\n爸爸 经常 去 外地 出差 ， 顺便 给 我们 买 礼物 。",
        options = listOf(
            "Bàba jīngcháng qù wàidì chūchāi , shùnbiàn gěi wǒmen mǎi lǐwù .\n爸爸 经常 去 外地 出差 ， 顺便 给 我们 买 礼物 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng huà .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 画 。",
            "Wǒmen bān de tóngxué zhōumò dǎsuàn qù hǎibiān yóuyǒng .\n我们 班 的 同学 周末 打算 去 海边 游泳 。"
        ),
        audioToSpeak = "爸爸经常去外地出差，顺便给我们买礼物。"
    ),

    Exercise(
        id = "u81_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出差",
        targetPinyin = "chūchāi",
        targetTranslation = "perjalanan bisnis",
        correctAnswer = "perjalanan bisnis",
        audioToSpeak = "出差",
        pictureOptions = listOf(
            PictureOption("u81_s1_p2_opt7_1", "perjalanan bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u81_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u81_s1_p2_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u81_s1_p2_opt7_4", "anak perempuan", "", R.drawable.art_child_girl, false)
        )
    ),

    Exercise(
        id = "u81_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perjalanan bisnis",
        sentenceWithBlank = "出差 (________)",
        targetHanzi = "出差",
        targetPinyin = "chūchāi",
        correctAnswer = "chuchai",
        keyboardKeys = listOf("c", "h", "u", "a", "i", "e", "o", "n", "g", "b", "d", "j"),
        audioToSpeak = "出差"
    ),

    Exercise(
        id = "u81_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak penumpang sedang mengantre untuk pemeriksaan keamanan.",
        targetHanzi = "很多 乘客 正在 排队 等待 安检 。",
        targetPinyin = "Hěnduō chéngkè zhèngzài páiduì děngdài ānjiǎn .",
        wordChips = listOf("很多:Hěnduō", "乘客:chéngkè", "正在:zhèngzài", "排队:páiduì", "等待:děngdài", "安检:ānjiǎn", "。:."),
        correctAnswer = "很多,乘客,正在,排队,等待,安检,。",
        audioToSpeak = "很多乘客正在排队等待安检。"
    ),

    Exercise(
        id = "u81_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s1_p2_m10_1", "乘客", "chéngkè", "penumpang"),
            MatchPairItem("u81_s1_p2_m10_2", "出差", "chūchāi", "dinas luar kota"),
            MatchPairItem("u81_s1_p2_m10_3", "排队", "páiduì", "mengantre"),
            MatchPairItem("u81_s1_p2_m10_4", "顺便", "shùnbiàn", "sekalian")
        )
    )
)
