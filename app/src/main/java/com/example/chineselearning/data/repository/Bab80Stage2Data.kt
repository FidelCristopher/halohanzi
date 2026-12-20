package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE 2
// =========================================================================

val bab80Stage2Part1Exercises = listOf(
    Exercise(
        id = "u80_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功课",
        targetPinyin = "gōngkè",
        targetTranslation = "tugas pelajaran",
        correctAnswer = "tugas pelajaran",
        audioToSpeak = "功课",
        pictureOptions = listOf(
            PictureOption("u80_s2_p1_opt1_1", "tugas pelajaran", "", R.drawable.art_edu_study, true),
            PictureOption("u80_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u80_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u80_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u80_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum proyek dimulai tim teknisi mempelajari pekerjaan rumah teknis secara mendalam.",
        targetHanzi = "动工 前 工程师 们 做足 了 技术 功课",
        targetPinyin = "Dònggōng qián gōngchéngshī men zuòzú le jìshù gōngkè",
        wordChips = listOf("动工:Dònggōng", "前:qián", "工程师:gōngchéngshī", "们:men", "做足:zuòzú", "了:le", "技术:jìshù", "功课:gōngkè"),
        correctAnswer = "动工,前,工程师,们,做足,了,技术,功课",
        audioToSpeak = "动工前工程师们做足了技术功课。"
    ),

    Exercise(
        id = "u80_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p1_m3_1", "功课", "gōngkè", "tugas pelajaran"),
            MatchPairItem("u80_s2_p1_m3_2", "积累", "jīlěi", "mengakumulasi"),
            MatchPairItem("u80_s2_p1_m3_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u80_s2_p1_m3_4", "温习", "wēnxí", "mengulang materi")
        )
    ),

    Exercise(
        id = "u80_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas pelajaran",
        sentenceWithBlank = "功课 (________)",
        targetHanzi = "功课",
        targetPinyin = "gōngkè",
        correctAnswer = "gongke",
        keyboardKeys = listOf("g", "o", "n", "k", "e", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "功课"
    ),

    Exercise(
        id = "u80_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengalaman rekayasa yang terakumulasi bertahun-tahun sangat berharga bagi tim.",
        targetHanzi = "多年 积累 的 工程 经验 对 团队 十分 宝贵",
        targetPinyin = "Duōnián jīlěi de gōngchéng jīngyàn duì tuánduì shífēn bǎoguì",
        wordChips = listOf("多年:Duōnián", "积累:jīlěi", "的:de", "工程:gōngchéng", "经验:jīngyàn", "对:duì", "团队:tuánduì", "十分:shífēn", "宝贵:bǎoguì"),
        correctAnswer = "多年,积累,的,工程,经验,对,团队,十分,宝贵",
        illustrationRes = 0,
        audioToSpeak = "多年积累的工程经验对团队十分宝贵。"
    ),

    Exercise(
        id = "u80_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 语言 需要 每天 坚持 积累 新 词语 。",
        targetPinyin = "Xuéxí yǔyán xūyào měitiān jiānchí jīlěi xīn cíyǔ .",
        targetTranslation = "Belajar bahasa membutuhkan akumulasi kosakata secara rutin setiap hari.",
        correctAnswer = "Xuéxí yǔyán xūyào měitiān jiānchí jīlěi xīn cíyǔ .\n学习 语言 需要 每天 坚持 积累 新 词语 。",
        options = listOf(
            "Xuéxí yǔyán xūyào měitiān jiānchí jīlěi xīn cíyǔ .\n学习 语言 需要 每天 坚持 积累 新 词语 。",
            "Qiūtiān lǚyóu shìhé dàjiā jiébàn xīnshǎng mǎnshān hóngyè .\n秋天 旅游 适合 大家 结伴 欣赏 满山 红叶 。",
            "Jīntiān shítáng tuīchū xǔduō qīngdàn yíngyǎng de sùcài .\n今天 食堂 推出 许多 清淡 营养 的 素菜 。"
        ),
        audioToSpeak = "学习语言需要每天坚持积累新词语。"
    ),

    Exercise(
        id = "u80_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        targetTranslation = "mengakumulasi",
        correctAnswer = "mengakumulasi",
        audioToSpeak = "积累",
        pictureOptions = listOf(
            PictureOption("u80_s2_p1_opt7_1", "mengakumulasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u80_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u80_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u80_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengakumulasi / kumpulkan",
        sentenceWithBlank = "积累 (________)",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        correctAnswer = "jilei",
        keyboardKeys = listOf("j", "i", "l", "e", "a", "o", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "积累"
    ),

    Exercise(
        id = "u80_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam adik selalu menuntaskan semua tugas pelajaran tepat waktu.",
        targetHanzi = "每天 晚上 弟弟 都 按时 完成 所有 功课",
        targetPinyin = "Měitiān wǎnshang dìdi dōu ànshí wánchéng suǒyǒu gōngkè",
        wordChips = listOf("每天:Měitiān", "晚上:wǎnshang", "弟弟:dìdi", "都:dōu", "按时:ànshí", "完成:wánchéng", "所有:suǒyǒu", "功课:gōngkè"),
        correctAnswer = "每天,晚上,弟弟,都,按时,完成,所有,功课",
        audioToSpeak = "每天晚上弟弟都按时完成所有功课。"
    ),

    Exercise(
        id = "u80_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p1_m10_1", "功课", "gōngkè", "tugas pelajaran"),
            MatchPairItem("u80_s2_p1_m10_2", "积累", "jīlěi", "mengakumulasi"),
            MatchPairItem("u80_s2_p1_m10_3", "工程", "gōngchéng", "proyek rekayasa"),
            MatchPairItem("u80_s2_p1_m10_4", "宝贵", "bǎoguì", "berharga")
        )
    )
)

val bab80Stage2Part2Exercises = listOf(
    Exercise(
        id = "u80_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油",
        targetPinyin = "jiāyóu",
        targetTranslation = "mengisi BBM / semangat",
        correctAnswer = "mengisi BBM / semangat",
        audioToSpeak = "加油",
        pictureOptions = listOf(
            PictureOption("u80_s2_p2_opt1_1", "mengisi BBM / semangat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u80_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u80_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u80_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u80_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua teman bersorak memberi semangat agar tim menyelesaikan proyek tepat waktu.",
        targetHanzi = "大家 一起 为 团队 加油 鼓励 按时 完工",
        targetPinyin = "Dàjiā yìqǐ wèi tuánduì jiāyóu gǔlì ànshí wángōng",
        wordChips = listOf("大家:Dàjiā", "一起:yìqǐ", "为:wèi", "团队:tuánduì", "加油:jiāyóu", "鼓励:gǔlì", "按时:ànshí", "完工:wángōng"),
        correctAnswer = "大家,一起,为,团队,加油,鼓励,按时,完工",
        audioToSpeak = "大家一起为团队加油，鼓励按时完工。"
    ),

    Exercise(
        id = "u80_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p2_m3_1", "加油", "jiāyóu", "isi BBM / semangat"),
            MatchPairItem("u80_s2_p2_m3_2", "加油站", "jiāyóuzhàn", "pom bensin / SPBU"),
            MatchPairItem("u80_s2_p2_m3_3", "充电", "chōngdiàn", "mengisi daya listrik"),
            MatchPairItem("u80_s2_p2_m3_4", "附近", "fùjìn", "di sekitar / dekat")
        )
    ),

    Exercise(
        id = "u80_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi BBM / semangat",
        sentenceWithBlank = "加油 (________)",
        targetHanzi = "加油",
        targetPinyin = "jiāyóu",
        correctAnswer = "jiayou",
        keyboardKeys = listOf("j", "i", "a", "y", "o", "u", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "加油"
    ),

    Exercise(
        id = "u80_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dekat jalan tol ini terdapat pom bensin sekaligus stasiun pengisian listrik.",
        targetHanzi = "高速 路口 附近 有 加油站 和 充电 设施",
        targetPinyin = "Gāosù lùkǒu fùjìn yǒu jiāyóuzhàn hé chōngdiàn shèshī",
        wordChips = listOf("高速:Gāosù", "路口:lùkǒu", "附近:fùjìn", "有:yǒu", "加油站:jiāyóuzhàn", "和:hé", "充电:chōngdiàn", "设施:shèshī"),
        correctAnswer = "高速,路口,附近,有,加油站,和,充电,设施",
        illustrationRes = 0,
        audioToSpeak = "高速路口附近有加油站和充电设施。"
    ),

    Exercise(
        id = "u80_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "加油站 内 严禁 烟火 ， 请 大家 注意 安全 。",
        targetPinyin = "Jiāyóuzhàn nèi yánjìn yānhuǒ , qǐng dàjiā zhùyì ānquán .",
        targetTranslation = "Di pom bensin dilarang keras menyalakan api demi keselamatan bersama.",
        correctAnswer = "Jiāyóuzhàn nèi yánjìn yānhuǒ , qǐng dàjiā zhùyì ānquán .\n加油站 内 严禁 烟火 ， 请 大家 注意 安全 。",
        options = listOf(
            "Jiāyóuzhàn nèi yánjìn yānhuǒ , qǐng dàjiā zhùyì ānquán .\n加油站 内 严禁 烟火 ， 请 大家 注意 安全 。",
            "Túshūguǎn nèi bǎochí ānjìng , qǐng dàjiā qīngshēng jiāoliú .\n图书馆 内 保持 安静 ， 请 大家 轻声 交流 。",
            "Zhíwùyuán nèi jǐngsè xiùlì , huānyíng yóukè pāizhào liúniàn .\n植物园 内 景色 秀丽 ， 欢迎 游客 拍照 留念 。"
        ),
        audioToSpeak = "加油站内严禁烟火，请大家注意安全。"
    ),

    Exercise(
        id = "u80_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        targetTranslation = "pom bensin / SPBU",
        correctAnswer = "pom bensin / SPBU",
        audioToSpeak = "加油站",
        pictureOptions = listOf(
            PictureOption("u80_s2_p2_opt7_1", "pom bensin / SPBU", "", R.drawable.art_trans_car, true),
            PictureOption("u80_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u80_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u80_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u80_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pom bensin / SPBU",
        sentenceWithBlank = "加油站 (________)",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        correctAnswer = "jiayouzhan",
        keyboardKeys = listOf("j", "i", "a", "y", "o", "u", "z", "h", "n", "e", "b", "d"),
        audioToSpeak = "加油站"
    ),

    Exercise(
        id = "u80_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahan bakar mobil hampir habis, mari mampir mengisi BBM di depan.",
        targetHanzi = "汽车 油 快 没 了 我们 去 前面 加油 吧",
        targetPinyin = "Qìchē yóu kuài méi le wǒmen qù qiánmiàn jiāyóu ba",
        wordChips = listOf("汽车:Qìchē", "油:yóu", "快:kuài", "没:méi", "了:le", "我们:wǒmen", "去:qù", "前面:qiánmiàn", "加油:jiāyóu", "吧:ba"),
        correctAnswer = "汽车,油,快,没,了,我们,去,前面,加油,吧",
        audioToSpeak = "汽车油快没了，我们去前面加油吧。"
    ),

    Exercise(
        id = "u80_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p2_m10_1", "功课", "gōngkè", "tugas pelajaran"),
            MatchPairItem("u80_s2_p2_m10_2", "积累", "jīlěi", "mengakumulasi"),
            MatchPairItem("u80_s2_p2_m10_3", "加油", "jiāyóu", "isi BBM / semangat"),
            MatchPairItem("u80_s2_p2_m10_4", "加油站", "jiāyóuzhàn", "pom bensin")
        )
    )
)
