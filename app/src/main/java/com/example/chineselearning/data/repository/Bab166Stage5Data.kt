package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage5Part1Exercises = listOf(
    Exercise(
        id = "u166_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        targetTranslation = "komunitas / permukiman",
        correctAnswer = "komunitas / permukiman",
        audioToSpeak = "社区",
        pictureOptions = listOf(
            PictureOption("u166_s5_p1_opt1_1", "komunitas / permukiman", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u166_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u166_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u166_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u166_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设施",
        targetPinyin = "shèshī",
        targetTranslation = "fasilitas",
        correctAnswer = "fasilitas",
        audioToSpeak = "设施",
        pictureOptions = listOf(
            PictureOption("u166_s5_p1_opt2_1", "fasilitas", "", R.drawable.art_edu_school, true),
            PictureOption("u166_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u166_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u166_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u166_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s5_p1_m3_1", "社区", "shèqū", "komunitas / permukiman"),
            MatchPairItem("u166_s5_p1_m3_2", "设施", "shèshī", "fasilitas"),
            MatchPairItem("u166_s5_p1_m3_3", "乡", "xiāng", "desa / kampung"),
            MatchPairItem("u166_s5_p1_m3_4", "乡村", "xiāngcūn", "pedesaan")
        )
    ),

    Exercise(
        id = "u166_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komunitas / permukiman",
        sentenceWithBlank = "社区 (________)",
        targetHanzi = "社区",
        targetPinyin = "shèqū",
        correctAnswer = "shequ",
        keyboardKeys = listOf("s", "h", "e", "q", "u", "i", "x", "a", "n", "g", "c", "o"),
        audioToSpeak = "社区"
    ),

    Exercise(
        id = "u166_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fasilitas",
        sentenceWithBlank = "设施 (________)",
        targetHanzi = "设施",
        targetPinyin = "shèshī",
        correctAnswer = "sheshi",
        keyboardKeys = listOf("s", "h", "e", "i", "q", "u", "x", "a", "n", "g", "c", "o"),
        audioToSpeak = "设施"
    ),

    Exercise(
        id = "u166_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 社区 邻里 和睦 ， 每 月 都 举办 环保 公益 活动 。",
        targetPinyin = "Wǒmen shèqū línlǐ hémù , měi yuè dōu jǔbàn huánbǎo gōngyì huódòng .",
        targetTranslation = "Komunitas kami bertetangga rukun dan setiap bulan mengadakan kegiatan sosial lingkungan.",
        correctAnswer = "Wǒmen shèqū línlǐ hémù , měi yuè dōu jǔbàn huánbǎo gōngyì huódòng .\n我们 社区 邻里 和睦 ， 每 月 都 举办 环保 公益 活动 。",
        options = listOf(
            "Wǒmen shèqū línlǐ hémù , měi yuè dōu jǔbàn huánbǎo gōngyì huódòng .\n我们 社区 邻里 和睦 ， 每 月 都 举办 环保 公益 活动 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "我们社区邻里和睦，每月都举办环保公益活动。"
    ),

    Exercise(
        id = "u166_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 新 公园 的 健身 与 儿童 游乐 设施 十分 齐全 。",
        targetPinyin = "Zhè zuò xīn gōngyuán de jiànshēn yǔ értóng yóulè shèshī shífēn qíquán .",
        targetTranslation = "Fasilitas kebugaran dan arena bermain anak di taman baru ini sangat lengkap.",
        correctAnswer = "Zhè zuò xīn gōngyuán de jiànshēn yǔ értóng yóulè shèshī shífēn qíquán .\n这 座 新 公园 的 健身 与 儿童 游乐 设施 十分 齐全 。",
        options = listOf(
            "Zhè zuò xīn gōngyuán de jiànshēn yǔ értóng yóulè shèshī shífēn qíquán .\n这 座 新 公园 的 健身 与 儿童 游乐 设施 十分 齐全 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这座新公园的健身与儿童游乐设施十分齐全。"
    ),

    Exercise(
        id = "u166_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita semua wajib bersama-sama menjaga fasilitas umum di taman kota.",
        targetHanzi = "大家 都 要 爱护 公园 的 公共 设施 。",
        targetPinyin = "Dàjiā dōu yào àihù gōngyuán de gōnggòng shèshī .",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "要:yào", "爱护:àihù", "公园:gōngyuán", "的:de", "公共:gōnggòng", "设施:shèshī", "。:."),
        correctAnswer = "大家,都,要,爱护,公园,的,公共,设施,。",
        illustrationRes = 0,
        audioToSpeak = "大家都要爱护公园的公共设施。"
    ),

    Exercise(
        id = "u166_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di komunitas ini baru saja dibuka sebuah pusat layanan kesehatan warga.",
        targetHanzi = "社区 里 新 开 了 一 家 健康 中心 。",
        targetPinyin = "Shèqū lǐ xīn kāi le yì jiā jiànkāng zhōngxīn .",
        wordChips = listOf("社区:Shèqū", "里:lǐ", "新:xīn", "开:kāi", "了:le", "一:yì", "家:jiā", "健康:jiànkāng", "中心:zhōngxīn", "。:."),
        correctAnswer = "社区,里,新,开,了,一,家,健康,中心,。",
        audioToSpeak = "社区里新开了一家健康中心。"
    ),

    Exercise(
        id = "u166_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fasilitas ramah disabilitas di stasiun ini dirancang sangat rapi dan nyaman.",
        targetHanzi = "车站 的 无障碍 设施 设计 得 很 贴心 。",
        targetPinyin = "Chēzhàn de wúzhàng'ài shèshī shèjì de hěn tiēxīn .",
        wordChips = listOf("车站:Chēzhàn", "的:de", "无障碍:wúzhàng'ài", "设施:shèshī", "设计:shèjì", "得:de", "很:hěn", "贴心:tiēxīn", "。:."),
        correctAnswer = "车站,的,无障碍,设施,设计,得,很,贴心,。",
        audioToSpeak = "车站的无障碍设施设计得很贴心。"
    )
)

val bab166Stage5Part2Exercises = listOf(
    Exercise(
        id = "u166_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡",
        targetPinyin = "xiāng",
        targetTranslation = "desa / kampung",
        correctAnswer = "desa / kampung",
        audioToSpeak = "乡",
        pictureOptions = listOf(
            PictureOption("u166_s5_p2_opt1_1", "desa / kampung", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u166_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u166_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u166_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        targetTranslation = "pedesaan",
        correctAnswer = "pedesaan",
        audioToSpeak = "乡村",
        pictureOptions = listOf(
            PictureOption("u166_s5_p2_opt2_1", "pedesaan", "", R.drawable.art_nature_flower, true),
            PictureOption("u166_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u166_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u166_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u166_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s5_p2_m3_1", "乡", "xiāng", "desa / kampung"),
            MatchPairItem("u166_s5_p2_m3_2", "乡村", "xiāngcūn", "pedesaan"),
            MatchPairItem("u166_s5_p2_m3_3", "社区", "shèqū", "komunitas / permukiman"),
            MatchPairItem("u166_s5_p2_m3_4", "设施", "shèshī", "fasilitas")
        )
    ),

    Exercise(
        id = "u166_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desa / kampung",
        sentenceWithBlank = "乡 (________)",
        targetHanzi = "乡",
        targetPinyin = "xiāng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "u", "s", "h", "e", "q", "o"),
        audioToSpeak = "乡"
    ),

    Exercise(
        id = "u166_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedesaan",
        sentenceWithBlank = "乡村 (________)",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        correctAnswer = "xiangcun",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "u", "s", "h", "e", "q", "o"),
        audioToSpeak = "乡村"
    ),

    Exercise(
        id = "u166_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 江南 水 乡 以 石桥 与 流水 闻名 遐迩 。",
        targetPinyin = "Zhè zuò Jiāngnán shuǐ xiāng yǐ shíqiáo yǔ liúshuǐ wénmíng xiá'ěr .",
        targetTranslation = "Kota air tradisional Jiangnan ini tersohor jauh dan dekat karena jembatan batu dan sungainya.",
        correctAnswer = "Zhè zuò Jiāngnán shuǐ xiāng yǐ shíqiáo yǔ liúshuǐ wénmíng xiá'ěr .\n这 座 江南 水 乡 以 石桥 与 流水 闻名 遐迩 。",
        options = listOf(
            "Zhè zuò Jiāngnán shuǐ xiāng yǐ shíqiáo yǔ liúshuǐ wénmíng xiá'ěr .\n这 座 江南 水 乡 以 石桥 与 流水 闻名 遐迩 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "这座江南水乡以石桥与流水闻名遐迩。"
    ),

    Exercise(
        id = "u166_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 去 宁静 的 乡村 呼吸 新鲜 空气 令人 心旷神怡 。",
        targetPinyin = "Zhōumò qù níngjìng de xiāngcūn hūxī xīnxiān kōngqì lìngrén xīnkuàngshényí .",
        targetTranslation = "Pergi ke pedesaan yang tenang saat akhir pekan menghirup udara segar sungguh menyegarkan jiwa.",
        correctAnswer = "Zhōumò qù níngjìng de xiāngcūn hūxī xīnxiān kōngqì lìngrén xīnkuàngshényí .\n周末 去 宁静 的 乡村 呼吸 新鲜 空气 令人 心旷神怡 。",
        options = listOf(
            "Zhōumò qù níngjìng de xiāngcūn hūxī xīnxiān kōngqì lìngrén xīnkuàngshényí .\n周末 去 宁静 的 乡村 呼吸 新鲜 空气 令人 心旷神怡 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "周末去宁静的乡村呼吸新鲜空气令人心旷神怡。"
    ),

    Exercise(
        id = "u166_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan alam pedesaan pada musim semi tampak seperti lukisan.",
        targetHanzi = "春天 的 乡村 风景 美 得 像 油画 一样 。",
        targetPinyin = "Chūntiān de xiāngcūn fēngjǐng měi de xiàng yóuhuà yíyàng .",
        wordChips = listOf("春天:Chūntiān", "的:de", "乡村:xiāngcūn", "风景:fēngjǐng", "美:měi", "得:de", "像:xiàng", "油画:yóuhuà", "一样:yíyàng", "。:."),
        correctAnswer = "春天,的,乡村,风景,美,得,像,油画,一样,。",
        illustrationRes = 0,
        audioToSpeak = "春天的乡村风景美得像油画一样。"
    ),

    Exercise(
        id = "u166_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan aspal baru kini menghubungkan desa pegunungan ini dengan pusat kota.",
        targetHanzi = "新 公路 连接 了 这 个 山 乡 与 市区 。",
        targetPinyin = "Xīn gōnglù liánjiē le zhè ge shān xiāng yǔ shìqū .",
        wordChips = listOf("新:Xīn", "公路:gōnglù", "连接:liánjiē", "了:le", "这:zhè", "个:ge", "山:shān", "乡:xiāng", "与:yǔ", "市区:shìqū", "。:."),
        correctAnswer = "新,公路,连接,了,这,个,山,乡,与,市区,。",
        audioToSpeak = "新公路连接了这个山乡与市区。"
    ),

    Exercise(
        id = "u166_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak anak muda pulang membangun pariwisata ekologi pedesaan.",
        targetHanzi = "越来越 多 青年 返乡 建设 生态 乡村 。",
        targetPinyin = "Yuèláiyuè duō qīngnián fǎnxiāng jiànshè shēngtài xiāngcūn .",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "青年:qīngnián", "返乡:fǎnxiāng", "建设:jiànshè", "生态:shēngtài", "乡村:xiāngcūn", "。:."),
        correctAnswer = "越来越,多,青年,返乡,建设,生态,乡村,。",
        audioToSpeak = "越来越多青年返乡建设生态乡村。"
    )
)
