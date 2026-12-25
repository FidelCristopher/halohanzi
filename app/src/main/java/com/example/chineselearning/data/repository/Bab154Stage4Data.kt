package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage4Part1Exercises = listOf(
    Exercise(
        id = "u154_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        targetTranslation = "lembar ujian",
        correctAnswer = "lembar ujian",
        audioToSpeak = "试卷",
        pictureOptions = listOf(
            PictureOption("u154_s4_p1_opt1_1", "lembar ujian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u154_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u154_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u154_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u154_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        targetTranslation = "tetikus / mouse",
        correctAnswer = "tetikus / mouse",
        audioToSpeak = "鼠标",
        pictureOptions = listOf(
            PictureOption("u154_s4_p1_opt2_1", "tetikus / mouse", "", R.drawable.art_digi_internet, true),
            PictureOption("u154_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u154_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u154_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u154_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s4_p1_m3_1", "试卷", "shìjuàn", "lembar ujian"),
            MatchPairItem("u154_s4_p1_m3_2", "鼠标", "shǔbiāo", "tetikus / mouse"),
            MatchPairItem("u154_s4_p1_m3_3", "需求", "xūqiú", "kebutuhan / permintaan"),
            MatchPairItem("u154_s4_p1_m3_4", "优良", "yōuliáng", "sangat baik / unggul")
        )
    ),

    Exercise(
        id = "u154_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembar ujian",
        sentenceWithBlank = "试卷 (________)",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        correctAnswer = "shijuan",
        keyboardKeys = listOf("s", "h", "i", "j", "u", "a", "n", "b", "o", "x", "q", "y"),
        audioToSpeak = "试卷"
    ),

    Exercise(
        id = "u154_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetikus / mouse",
        sentenceWithBlank = "鼠标 (________)",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        correctAnswer = "shubiao",
        keyboardKeys = listOf("s", "h", "u", "b", "i", "a", "o", "j", "n", "x", "q", "y"),
        audioToSpeak = "鼠标"
    ),

    Exercise(
        id = "u154_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "交 试卷 之前 请 仔细 检查 每一 道 题目 。",
        targetPinyin = "Jiāo shìjuàn zhīqián qǐng zǐxì jiǎnchá měiyī dào tímù .",
        targetTranslation = "Sebelum menyerahkan lembar ujian, harap periksa setiap soal dengan teliti.",
        correctAnswer = "Jiāo shìjuàn zhīqián qǐng zǐxì jiǎnchá měiyī dào tímù .\n交 试卷 之前 请 仔细 检查 每一 道 题目 。",
        options = listOf(
            "Jiāo shìjuàn zhīqián qǐng zǐxì jiǎnchá měiyī dào tímù .\n交 试卷 之前 请 仔细 检查 每一 道 题目 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "交试卷之前请仔细检查每一道题目。"
    ),

    Exercise(
        id = "u154_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 电脑 上 答题 时 ， 请 用 鼠标 点击 正确 选项 。",
        targetPinyin = "Zài diànnǎo shàng dátí shí , qǐng yòng shǔbiāo diǎnjī zhèngquè xuǎnxiàng .",
        targetTranslation = "Saat menjawab di komputer, silakan gunakan tetikus untuk mengeklik pilihan yang benar.",
        correctAnswer = "Zài diànnǎo shàng dátí shí , qǐng yòng shǔbiāo diǎnjī zhèngquè xuǎnxiàng .\n在 电脑 上 答题 时 ， 请 用 鼠标 点击 正确 选项 。",
        options = listOf(
            "Zài diànnǎo shàng dátí shí , qǐng yòng shǔbiāo diǎnjī zhèngquè xuǎnxiàng .\n在 电脑 上 答题 时 ， 请 用 鼠标 点击 正确 选项 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在电脑上答题时，请用鼠标点击正确选项。"
    ),

    Exercise(
        id = "u154_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetikus nirkabel ini sangat ringan dan nyaman saat digunakan.",
        targetHanzi = "这 个 无线 鼠标 用 起来 非常 顺手 。",
        targetPinyin = "Zhè ge wúxiàn shǔbiāo yòng qǐlái fēicháng shùnshǒu .",
        wordChips = listOf("这:Zhè", "个:ge", "无线:wúxiàn", "鼠标:shǔbiāo", "用:yòng", "起来:qǐlái", "非常:fēicháng", "顺手:shùnshǒu", "。:."),
        correctAnswer = "这,个,无线,鼠标,用,起来,非常,顺手,。",
        illustrationRes = 0,
        audioToSpeak = "这个无线鼠标用起来非常顺手。"
    ),

    Exercise(
        id = "u154_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengawas ujian telah membagikan lembar ujian kepada seluruh peserta.",
        targetHanzi = "监考 老师 已经 把 试卷 发 给 考生 。",
        targetPinyin = "Jiānkǎo lǎoshī yǐjīng bǎ shìjuàn fā gěi kǎoshēng .",
        wordChips = listOf("监考:Jiānkǎo", "老师:lǎoshī", "已经:yǐjīng", "把:bǎ", "试卷:shìjuàn", "发:fā", "给:gěi", "考生:kǎoshēng", "。:."),
        correctAnswer = "监考,老师,已经,把,试卷,发,给,考生,。",
        audioToSpeak = "监考老师已经把试卷发给考生。"
    ),

    Exercise(
        id = "u154_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa apakah baterai tetikus komputer di meja sudah habis.",
        targetHanzi = "请 检查 一下 鼠标 电池 是否 没电 了 。",
        targetPinyin = "Qǐng jiǎnchá yíxià shǔbiāo diànchí shìfǒu méidiàn le .",
        wordChips = listOf("请:Qǐng", "检查:jiǎnchá", "一下:yíxià", "鼠标:shǔbiāo", "电池:diànchí", "是否:shìfǒu", "没电:méidiàn", "了:le", "。:."),
        correctAnswer = "请,检查,一下,鼠标,电池,是否,没电,了,。",
        audioToSpeak = "请检查一下鼠标电池是否没电了。"
    )
)

val bab154Stage4Part2Exercises = listOf(
    Exercise(
        id = "u154_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需求",
        targetPinyin = "xūqiú",
        targetTranslation = "kebutuhan / permintaan",
        correctAnswer = "kebutuhan / permintaan",
        audioToSpeak = "需求",
        pictureOptions = listOf(
            PictureOption("u154_s4_p2_opt1_1", "kebutuhan / permintaan", "", R.drawable.art_log_question, true),
            PictureOption("u154_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u154_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u154_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u154_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        targetTranslation = "sangat baik / unggul",
        correctAnswer = "sangat baik / unggul",
        audioToSpeak = "优良",
        pictureOptions = listOf(
            PictureOption("u154_s4_p2_opt2_1", "sangat baik / unggul", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u154_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u154_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u154_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u154_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s4_p2_m3_1", "需求", "xūqiú", "kebutuhan / permintaan"),
            MatchPairItem("u154_s4_p2_m3_2", "优良", "yōuliáng", "sangat baik / unggul"),
            MatchPairItem("u154_s4_p2_m3_3", "试卷", "shìjuàn", "lembar ujian"),
            MatchPairItem("u154_s4_p2_m3_4", "鼠标", "shǔbiāo", "tetikus / mouse")
        )
    ),

    Exercise(
        id = "u154_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebutuhan / permintaan",
        sentenceWithBlank = "需求 (________)",
        targetHanzi = "需求",
        targetPinyin = "xūqiú",
        correctAnswer = "xuqiu",
        keyboardKeys = listOf("x", "u", "q", "i", "y", "o", "l", "a", "n", "g", "s", "h"),
        audioToSpeak = "需求"
    ),

    Exercise(
        id = "u154_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat baik / unggul",
        sentenceWithBlank = "优良 (________)",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        correctAnswer = "youliang",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "n", "g", "x", "q", "s", "h"),
        audioToSpeak = "优良"
    ),

    Exercise(
        id = "u154_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 课程 设计 完全 符合 学习者 的 实际 需求 。",
        targetPinyin = "Zhè tào kèchéng shèjì wánquán fúhé xuéxízhě de shíjì xūqiú .",
        targetTranslation = "Rancangan kursus ini sepenuhnya memenuhi kebutuhan nyata para pelajar.",
        correctAnswer = "Zhè tào kèchéng shèjì wánquán fúhé xuéxízhě de shíjì xūqiú .\n这 套 课程 设计 完全 符合 学习者 的 实际 需求 。",
        options = listOf(
            "Zhè tào kèchéng shèjì wánquán fúhé xuéxízhě de shíjì xūqiú .\n这 套 课程 设计 完全 符合 学习者 的 实际 需求 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "这套课程设计完全符合学习者的实际需求。"
    ),

    Exercise(
        id = "u154_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 批 产品 质量 优良 ， 赢得 了 客户 的 信赖 。",
        targetPinyin = "Zhè pī chǎnpǐn zhìliàng yōuliáng , yíngdé le kèhù de xìnlài .",
        targetTranslation = "Kumpulan produk ini bermutu sangat baik dan meraih kepercayaan pelanggan.",
        correctAnswer = "Zhè pī chǎnpǐn zhìliàng yōuliáng , yíngdé le kèhù de xìnlài .\n这 批 产品 质量 优良 ， 赢得 了 客户 的 信赖 。",
        options = listOf(
            "Zhè pī chǎnpǐn zhìliàng yōuliáng , yíngdé le kèhù de xìnlài .\n这 批 产品 质量 优良 ， 赢得 了 客户 的 信赖 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这批产品质量优良，赢得了客户的信赖。"
    ),

    Exercise(
        id = "u154_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah ini memiliki tradisi akademik dan suasana belajar yang sangat baik.",
        targetHanzi = "这 所 学校 有着 优良 的 学术 传统 。",
        targetPinyin = "Zhè suǒ xuéxiào yǒuzhe yōuliáng de xuéshù chuántǒng .",
        wordChips = listOf("这:Zhè", "所:suǒ", "学校:xuéxiào", "有着:yǒuzhe", "优良:yōuliáng", "的:de", "学术:xuéshù", "传统:chuántǒng", "。:."),
        correctAnswer = "这,所,学校,有着,优良,的,学术,传统,。",
        illustrationRes = 0,
        audioToSpeak = "这所学校有着优良的学术传统。"
    ),

    Exercise(
        id = "u154_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permintaan pasar terhadap tenaga penerjemah profesional terus meningkat.",
        targetHanzi = "市场 对 专业 翻译 人才 的 需求 不断 增加 。",
        targetPinyin = "Shìchǎng duì zhuānyè fānyì réncái de xūqiú búduàn zēngjiā .",
        wordChips = listOf("市场:Shìchǎng", "对:duì", "专业:zhuānyè", "翻译:fānyì", "人才:réncái", "的:de", "需求:xūqiú", "不断:búduàn", "增加:zēngjiā", "。:."),
        correctAnswer = "市场,对,专业,翻译,人才,的,需求,不断,增加,。",
        audioToSpeak = "市场对专业翻译人才的需求不断增加。"
    ),

    Exercise(
        id = "u154_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua indikator kualitas bahan eksperimen ini mencapai standar sangat baik.",
        targetHanzi = "这 份 评估 报告 的 各项 指标 均 为 优良 。",
        targetPinyin = "Zhè fèn pínggū bàogào de gèxiàng zhǐbiāo jūn wéi yōuliáng .",
        wordChips = listOf("这:Zhè", "份:fèn", "评估:pínggū", "报告:bàogào", "的:de", "各项:gèxiàng", "指标:zhǐbiāo", "均:jūn", "为:wéi", "优良:yōuliáng", "。:."),
        correctAnswer = "这,份,评估,报告,的,各项,指标,均,为,优良,。",
        audioToSpeak = "这份评估报告的各项指标均为优良。"
    )
)
