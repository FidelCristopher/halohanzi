package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage1Part1Exercises = listOf(
    Exercise(
        id = "u92_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本来",
        targetPinyin = "běnlái",
        targetTranslation = "semula / sebenarnya",
        correctAnswer = "semula / sebenarnya",
        audioToSpeak = "本来",
        pictureOptions = listOf(
            PictureOption("u92_s1_p1_opt1_1", "semula / sebenarnya", "", R.drawable.art_cal_today, true),
            PictureOption("u92_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s1_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u92_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u92_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya semula berencana mengunjungi pameran lukisan hari ini, tetapi mendadak hujan.",
        targetHanzi = "我 本来 打算 今天 去 看 画展 。",
        targetPinyin = "Wǒ běnlái dǎsuàn jīntiān qù kàn huàzhǎn .",
        wordChips = listOf("我:Wǒ", "本来:běnlái", "打算:dǎsuàn", "今天:jīntiān", "去:qù", "看:kàn", "画展:huàzhǎn", "。:."),
        correctAnswer = "我,本来,打算,今天,去,看,画展,。",
        audioToSpeak = "我本来打算今天去看画展。"
    ),

    Exercise(
        id = "u92_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p1_m3_1", "本来", "běnlái", "semula / sebenarnya"),
            MatchPairItem("u92_s1_p1_m3_2", "打工", "dǎgōng", "kerja paruh waktu"),
            MatchPairItem("u92_s1_p1_m3_3", "画展", "huàzhǎn", "pameran lukisan"),
            MatchPairItem("u92_s1_p1_m3_4", "画廊", "huàláng", "galeri seni")
        )
    ),

    Exercise(
        id = "u92_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semula / sebenarnya",
        sentenceWithBlank = "本来 (________)",
        targetHanzi = "本来",
        targetPinyin = "běnlái",
        correctAnswer = "benlai",
        keyboardKeys = listOf("b", "e", "n", "l", "a", "i", "o", "u", "g", "d", "h", "s"),
        audioToSpeak = "本来"
    ),

    Exercise(
        id = "u92_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat liburan musim panas, dia bekerja paruh waktu di sebuah galeri seni.",
        targetHanzi = "暑假 期间 他 在 一 家 画廊 打工 。",
        targetPinyin = "Shǔjià qījiān tā zài yì jiā huàláng dǎgōng .",
        wordChips = listOf("暑假:Shǔjià", "期间:qījiān", "他:tā", "在:zài", "一:yì", "家:jiā", "画廊:huàláng", "打工:dǎgōng", "。:."),
        correctAnswer = "暑假,期间,他,在,一,家,画廊,打工,。",
        illustrationRes = 0,
        audioToSpeak = "暑假期间他在一家画廊打工。"
    ),

    Exercise(
        id = "u92_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 诗集 本来 就是 我 最 喜欢 的 书 。",
        targetPinyin = "Zhè běn shījí běnlái jiùshì wǒ zuì xǐhuan de shū .",
        targetTranslation = "Antologi puisi ini memang sejak semula adalah buku favorit saya.",
        correctAnswer = "Zhè běn shījí běnlái jiùshì wǒ zuì xǐhuan de shū .\n这 本 诗集 本来 就是 我 最 喜欢 的 书 。",
        options = listOf(
            "Zhè běn shījí běnlái jiùshì wǒ zuì xǐhuan de shū .\n这 本 诗集 本来 就是 我 最 喜欢 的 书 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这本诗集本来就是我最喜欢的书。"
    ),

    Exercise(
        id = "u92_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打工",
        targetPinyin = "dǎgōng",
        targetTranslation = "kerja paruh waktu",
        correctAnswer = "kerja paruh waktu",
        audioToSpeak = "打工",
        pictureOptions = listOf(
            PictureOption("u92_s1_p1_opt7_1", "kerja paruh waktu", "", R.drawable.art_work_office, true),
            PictureOption("u92_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u92_s1_p1_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u92_s1_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u92_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerja paruh waktu",
        sentenceWithBlank = "打工 (________)",
        targetHanzi = "打工",
        targetPinyin = "dǎgōng",
        correctAnswer = "dagong",
        keyboardKeys = listOf("d", "a", "g", "o", "n", "e", "i", "u", "b", "c", "h", "s"),
        audioToSpeak = "打工"
    ),

    Exercise(
        id = "u92_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mahasiswa seni bekerja paruh waktu di akhir pekan untuk menambah pengalaman.",
        targetHanzi = "很多 艺术系 学生 周末 出来 打工 积累 经验 。",
        targetPinyin = "Hěnduō yìshùxì xuésheng zhōumò chūlái dǎgōng jīlěi jīngyàn .",
        wordChips = listOf("很多:Hěnduō", "艺术系:yìshùxì", "学生:xuésheng", "周末:zhōumò", "出来:chūlái", "打工:dǎgōng", "积累:jīlěi", "经验:jīngyàn", "。:."),
        correctAnswer = "很多,艺术系,学生,周末,出来,打工,积累,经验,。",
        audioToSpeak = "很多艺术系学生周末出来打工积累经验。"
    ),

    Exercise(
        id = "u92_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p1_m10_1", "本来", "běnlái", "sebenarnya / semula"),
            MatchPairItem("u92_s1_p1_m10_2", "打工", "dǎgōng", "bekerja paruh waktu"),
            MatchPairItem("u92_s1_p1_m10_3", "诗集", "shījí", "antologi puisi"),
            MatchPairItem("u92_s1_p1_m10_4", "经验", "jīngyàn", "pengalaman")
        )
    )
)

val bab92Stage1Part2Exercises = listOf(
    Exercise(
        id = "u92_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幅",
        targetPinyin = "fú",
        targetTranslation = "satuan lukisan",
        correctAnswer = "satuan lukisan",
        audioToSpeak = "幅",
        pictureOptions = listOf(
            PictureOption("u92_s1_p2_opt1_1", "satuan lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u92_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u92_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u92_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u92_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lukisan pemandangan tinta ini komposisinya sangat halus dan layak dinikmati pelan-pelan.",
        targetHanzi = "这 幅 山水画 构图 精巧 ， 值得 细细 品味 。",
        targetPinyin = "Zhè fú shānshuǐhuà gòutú jīngqiǎo , zhídé xìxì pǐnwèi .",
        wordChips = listOf("这:Zhè", "幅:fú", "山水画:shānshuǐhuà", "构图:gòutú", "精巧:jīngqiǎo", "，:,", "值得:zhídé", "细细:xìxì", "品味:pǐnwèi", "。:."),
        correctAnswer = "这,幅,山水画,构图,精巧,，,值得,细细,品味,。",
        audioToSpeak = "这幅山水画构图精巧，值得细细品味。"
    ),

    Exercise(
        id = "u92_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p2_m3_1", "幅", "fú", "satuan lukisan"),
            MatchPairItem("u92_s1_p2_m3_2", "干活儿", "gànhuór", "bekerja / berkarya"),
            MatchPairItem("u92_s1_p2_m3_3", "山水画", "shānshuǐhuà", "lukisan pemandangan"),
            MatchPairItem("u92_s1_p2_m3_4", "构图", "gòutú", "komposisi lukisan")
        )
    ),

    Exercise(
        id = "u92_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan lukisan",
        sentenceWithBlank = "幅 (________)",
        targetHanzi = "幅",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "幅"
    ),

    Exercise(
        id = "u92_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengrajin patung kayu itu setiap hari bekerja dengan tekun di studionya.",
        targetHanzi = "木雕 师傅 每天 在 工作室 认真 干活儿 。",
        targetPinyin = "Mùdiāo shīfu měitiān zài gōngzuòshì rènzhēn gànhuór .",
        wordChips = listOf("木雕:Mùdiāo", "师傅:shīfu", "每天:měitiān", "在:zài", "工作室:gōngzuòshì", "认真:rènzhēn", "干活儿:gànhuór", "。:."),
        correctAnswer = "木雕,师傅,每天,在,工作室,认真,干活儿,。",
        illustrationRes = 0,
        audioToSpeak = "木雕师傅每天在工作室认真干活儿。"
    ),

    Exercise(
        id = "u92_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大厅 墙 上 挂 着 三 幅 著名 的 书法 作品 。",
        targetPinyin = "Dàtīng qiáng shàng guà zhe sān fú zhùmíng de shūfǎ zuòpǐn .",
        targetTranslation = "Di dinding aula tergantung tiga karya kaligrafi yang terkenal.",
        correctAnswer = "Dàtīng qiáng shàng guà zhe sān fú zhùmíng de shūfǎ zuòpǐn .\n大厅 墙 上 挂 着 三 幅 著名 的 书法 作品 。",
        options = listOf(
            "Dàtīng qiáng shàng guà zhe sān fú zhùmíng de shūfǎ zuòpǐn .\n大厅 墙 上 挂 着 三 幅 著名 的 书法 作品 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "大厅墙上挂着三幅著名的书法作品。"
    ),

    Exercise(
        id = "u92_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干活儿",
        targetPinyin = "gànhuór",
        targetTranslation = "bekerja / mengerjakan tugas",
        correctAnswer = "bekerja / mengerjakan tugas",
        audioToSpeak = "干活儿",
        pictureOptions = listOf(
            PictureOption("u92_s1_p2_opt7_1", "bekerja / mengerjakan tugas", "", R.drawable.art_edu_study, true),
            PictureOption("u92_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u92_s1_p2_opt7_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u92_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja / mengerjakan tugas",
        sentenceWithBlank = "干活儿 (________)",
        targetHanzi = "干活儿",
        targetPinyin = "gànhuór",
        correctAnswer = "ganhuor",
        keyboardKeys = listOf("g", "a", "n", "h", "u", "o", "r", "e", "i", "b", "d", "s"),
        audioToSpeak = "干活儿"
    ),

    Exercise(
        id = "u92_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota panitia bekerja sama dengan kompak menata ruang pameran.",
        targetHanzi = "大家 一起 干活儿 ， 很快 就 布置 好 了 展厅 。",
        targetPinyin = "Dàjiā yìqǐ gànhuór , hěnkuài jiù bùzhì hǎo le zhǎntīng .",
        wordChips = listOf("大家:Dàjiā", "一起:yìqǐ", "干活儿:gànhuór", "，:,", "很快:hěnkuài", "就:jiù", "布置:bùzhì", "好:hǎo", "了:le", "展厅:zhǎntīng", "。:."),
        correctAnswer = "大家,一起,干活儿,，,很快,就,布置,好,了,展厅,。",
        audioToSpeak = "大家一起干活儿，很快就布置好了展厅。"
    ),

    Exercise(
        id = "u92_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p2_m10_1", "幅", "fú", "satuan lukisan / foto"),
            MatchPairItem("u92_s1_p2_m10_2", "干活儿", "gànhuór", "bekerja keras"),
            MatchPairItem("u92_s1_p2_m10_3", "书法", "shūfǎ", "kaligrafi"),
            MatchPairItem("u92_s1_p2_m10_4", "展厅", "zhǎntīng", "ruang pameran")
        )
    )
)
