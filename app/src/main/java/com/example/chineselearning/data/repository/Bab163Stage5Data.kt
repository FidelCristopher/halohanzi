package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage5Part1Exercises = listOf(
    Exercise(
        id = "u163_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优惠",
        targetPinyin = "yōuhuì",
        targetTranslation = "potongan / preferensial",
        correctAnswer = "potongan / preferensial",
        audioToSpeak = "优惠",
        pictureOptions = listOf(
            PictureOption("u163_s5_p1_opt1_1", "potongan / preferensial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u163_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u163_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u163_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u163_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        targetTranslation = "keunggulan",
        correctAnswer = "keunggulan",
        audioToSpeak = "优势",
        pictureOptions = listOf(
            PictureOption("u163_s5_p1_opt2_1", "keunggulan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u163_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u163_s5_p1_opt2_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u163_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u163_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s5_p1_m3_1", "优惠", "yōuhuì", "potongan / preferensial"),
            MatchPairItem("u163_s5_p1_m3_2", "优势", "yōushì", "keunggulan"),
            MatchPairItem("u163_s5_p1_m3_3", "在场", "zàichǎng", "hadir di tempat"),
            MatchPairItem("u163_s5_p1_m3_4", "争", "zhēng", "bersaing / berjuang")
        )
    ),

    Exercise(
        id = "u163_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "potongan / preferensial",
        sentenceWithBlank = "优惠 (________)",
        targetHanzi = "优惠",
        targetPinyin = "yōuhuì",
        correctAnswer = "youhui",
        keyboardKeys = listOf("y", "o", "u", "h", "i", "s", "z", "a", "c", "n", "g", "e"),
        audioToSpeak = "优惠"
    ),

    Exercise(
        id = "u163_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keunggulan",
        sentenceWithBlank = "优势 (________)",
        targetHanzi = "优势",
        targetPinyin = "yōushì",
        correctAnswer = "youshi",
        keyboardKeys = listOf("y", "o", "u", "s", "h", "i", "z", "a", "c", "n", "g", "e"),
        audioToSpeak = "优势"
    ),

    Exercise(
        id = "u163_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学生 凭 学生证 在 书店 购书 可 享受 八折 优惠 。",
        targetPinyin = "Xuésheng píng xuéshengzhèng zài shūdiàn gòushū kě xiǎngshòu bāzhé yōuhuì .",
        targetTranslation = "Siswa dengan kartu pelajar dapat menikmati potongan harga dua puluh persen di toko buku.",
        correctAnswer = "Xuésheng píng xuéshengzhèng zài shūdiàn gòushū kě xiǎngshòu bāzhé yōuhuì .\n学生 凭 学生证 在 书店 购书 可 享受 八折 优惠 。",
        options = listOf(
            "Xuésheng píng xuéshengzhèng zài shūdiàn gòushū kě xiǎngshòu bāzhé yōuhuì .\n学生 凭 学生证 在 书店 购书 可 享受 八折 优惠 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "学生凭学生证在书店购书可享受八折优惠。"
    ),

    Exercise(
        id = "u163_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高效 的 物流 体系 是 这 家 电商 平台 的 核心 优势 。",
        targetPinyin = "Gāoxiào de wùliú tǐxì shì zhè jiā diànshāng píngtái de héxīn yōushì .",
        targetTranslation = "Sistem logistik yang efisien adalah keunggulan inti platform e-dagang ini.",
        correctAnswer = "Gāoxiào de wùliú tǐxì shì zhè jiā diànshāng píngtái de héxīn yōushì .\n高效 的 物流 体系 是 这 家 电商 平台 的 核心 优势 。",
        options = listOf(
            "Gāoxiào de wùliú tǐxì shì zhè jiā diànshāng píngtái de héxīn yōushì .\n高效 的 物流 体系 是 这 家 电商 平台 的 核心 优势 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "高效的物流体系是这家电商平台的核心优势。"
    ),

    Exercise(
        id = "u163_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bekerja sama memungkinkan kedua perusahaan saling melengkapi keunggulan masing-masing.",
        targetHanzi = "合作 能 让 两 家 企业 优势 互补 。",
        targetPinyin = "Hézuò néng ràng liǎng jiā qǐyè yōushì hùbǔ .",
        wordChips = listOf("合作:Hézuò", "能:néng", "让:ràng", "两:liǎng", "家:jiā", "企业:qǐyè", "优势:yōushì", "互补:hùbǔ", "。:."),
        correctAnswer = "合作,能,让,两,家,企业,优势,互补,。",
        illustrationRes = 0,
        audioToSpeak = "合作能让两家企业优势互补。"
    ),

    Exercise(
        id = "u163_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memesan tiket pesawat lebih awal biasanya mendapatkan harga yang lebih hemat.",
        targetHanzi = "提前 预订 机票 通常 价格 更 优惠 。",
        targetPinyin = "Tíqián yùdìng jīpiào tōngcháng jiàgé gèng yōuhuì .",
        wordChips = listOf("提前:Tíqián", "预订:yùdìng", "机票:jīpiào", "通常:tōngcháng", "价格:jiàgé", "更:gèng", "优惠:yōuhuì", "。:."),
        correctAnswer = "提前,预订,机票,通常,价格,更,优惠,。",
        audioToSpeak = "提前预订机票通常价格更优惠。"
    ),

    Exercise(
        id = "u163_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemampuan menguasai dua bahasa menjadi keunggulan besarnya saat melamar kerja.",
        targetHanzi = "精通 双语 是 她 求职 的 最 大 优势 。",
        targetPinyin = "Jīngtōng shuāngyǔ shì tā qiúzhí de zuì dà yōushì .",
        wordChips = listOf("精通:Jīngtōng", "双语:shuāngyǔ", "是:shì", "她:tā", "求职:qiúzhí", "的:de", "最:zuì", "大:dà", "优势:yōushì", "。:."),
        correctAnswer = "精通,双语,是,她,求职,的,最,大,优势,。",
        audioToSpeak = "精通双语是她求职的最大优势。"
    )
)

val bab163Stage5Part2Exercises = listOf(
    Exercise(
        id = "u163_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在场",
        targetPinyin = "zàichǎng",
        targetTranslation = "hadir di tempat",
        correctAnswer = "hadir di tempat",
        audioToSpeak = "在场",
        pictureOptions = listOf(
            PictureOption("u163_s5_p2_opt1_1", "hadir di tempat", "", R.drawable.art_edu_classroom, true),
            PictureOption("u163_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u163_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u163_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u163_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争",
        targetPinyin = "zhēng",
        targetTranslation = "bersaing / berjuang",
        correctAnswer = "bersaing / berjuang",
        audioToSpeak = "争",
        pictureOptions = listOf(
            PictureOption("u163_s5_p2_opt2_1", "bersaing / berjuang", "", R.drawable.art_sport_running, true),
            PictureOption("u163_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u163_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u163_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u163_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s5_p2_m3_1", "在场", "zàichǎng", "hadir di tempat"),
            MatchPairItem("u163_s5_p2_m3_2", "争", "zhēng", "bersaing / berjuang"),
            MatchPairItem("u163_s5_p2_m3_3", "优惠", "yōuhuì", "potongan / preferensial"),
            MatchPairItem("u163_s5_p2_m3_4", "优势", "yōushì", "keunggulan")
        )
    ),

    Exercise(
        id = "u163_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hadir di tempat",
        sentenceWithBlank = "在场 (________)",
        targetHanzi = "在场",
        targetPinyin = "zàichǎng",
        correctAnswer = "zaichang",
        keyboardKeys = listOf("z", "a", "i", "c", "h", "n", "g", "e", "y", "o", "u", "s"),
        audioToSpeak = "在场"
    ),

    Exercise(
        id = "u163_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersaing / berjuang",
        sentenceWithBlank = "争 (________)",
        targetHanzi = "争",
        targetPinyin = "zhēng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "c", "y", "o", "u", "s"),
        audioToSpeak = "争"
    ),

    Exercise(
        id = "u163_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "颁奖 时 ， 在场 的 每 一 位 观众 都 起立 鼓掌 祝贺 。",
        targetPinyin = "Bānjiǎng shí , zàichǎng de měi yí wèi guānzhòng dōu qǐlì gǔzhǎng zhùhè .",
        targetTranslation = "Saat penyerahan penghargaan, setiap penonton yang hadir berdiri bertepuk tangan memberi selamat.",
        correctAnswer = "Bānjiǎng shí , zàichǎng de měi yí wèi guānzhòng dōu qǐlì gǔzhǎng zhùhè .\n颁奖 时 ， 在场 的 每 一 位 观众 都 起立 鼓掌 祝贺 。",
        options = listOf(
            "Bānjiǎng shí , zàichǎng de měi yí wèi guānzhòng dōu qǐlì gǔzhǎng zhùhè .\n颁奖 时 ， 在场 的 每 一 位 观众 都 起立 鼓掌 祝贺 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "颁奖时，在场的每一位观众都起立鼓掌祝贺。"
    ),

    Exercise(
        id = "u163_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 团结 一心 ， 争 取 早日 完成 这 项 研发 突破 。",
        targetPinyin = "Dàjiā tuánjié yìxīn , zhēng qǔ zǎorì wánchéng zhè xiàng yánfā tūpò .",
        targetTranslation = "Semua bersatu padu berjuang agar segera menuntaskan terobosan riset ini.",
        correctAnswer = "Dàjiā tuánjié yìxīn , zhēng qǔ zǎorì wánchéng zhè xiàng yánfā tūpò .\n大家 团结 一心 ， 争 取 早日 完成 这 项 研发 突破 。",
        options = listOf(
            "Dàjiā tuánjié yìxīn , zhēng qǔ zǎorì wánchéng zhè xiàng yánfā tūpò .\n大家 团结 一心 ， 争 取 早日 完成 这 项 研发 突破 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "大家团结一心，争取早日完成这项研发突破。"
    ),

    Exercise(
        id = "u163_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketika kontrak diteken, seluruh mitra utama hadir di lokasi menyaksikan.",
        targetHanzi = "签约 时 所有 主要 伙伴 都 在场 见证 。",
        targetPinyin = "Qiānyuē shí suǒyǒu zhǔyào huǒbàn dōu zàichǎng jiànzhèng .",
        wordChips = listOf("签约:Qiānyuē", "时:shí", "所有:suǒyǒu", "主要:zhǔyào", "伙伴:huǒbàn", "都:dōu", "在场:zàichǎng", "见证:jiànzhèng", "。:."),
        correctAnswer = "签约,时,所有,主要,伙伴,都,在场,见证,。",
        illustrationRes = 0,
        audioToSpeak = "签约时所有主要伙伴都在场见证。"
    ),

    Exercise(
        id = "u163_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita gembira itu membuat semua rekan yang hadir tersenyum lega.",
        targetHanzi = "这 个 好 消息 让 在场 同事 欣喜 万分 。",
        targetPinyin = "Zhè ge hǎo xiāoxi ràng zàichǎng tóngshì xīnxǐ wànfēn .",
        wordChips = listOf("这:Zhè", "个:ge", "好:hǎo", "消息:xiāoxi", "让:ràng", "在场:zàichǎng", "同事:tóngshì", "欣喜:xīnxǐ", "万分:wànfēn", "。:."),
        correctAnswer = "这,个,好,消息,让,在场,同事,欣喜,万分,。",
        audioToSpeak = "这个好消息让在场同事欣喜万分。"
    ),

    Exercise(
        id = "u163_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam setiap proyek kita selalu berjuang memberikan karya yang paling unggul.",
        targetHanzi = "每 个 项目 我们 都 争 当 行业 标杆 。",
        targetPinyin = "Měi ge xiàngmù wǒmen dōu zhēng dāng hángyè biāogān .",
        wordChips = listOf("每:Měi", "个:ge", "项目:xiàngmù", "我们:wǒmen", "都:dōu", "争:zhēng", "当:dāng", "行业:hángyè", "标杆:biāogān", "。:."),
        correctAnswer = "每,个,项目,我们,都,争,当,行业,标杆,。",
        audioToSpeak = "每个项目我们都争当行业标杆。"
    )
)
