package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage2Part1Exercises = listOf(
    Exercise(
        id = "u97_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        targetTranslation = "selalu / terus-menerus",
        correctAnswer = "selalu / terus-menerus",
        audioToSpeak = "老是",
        pictureOptions = listOf(
            PictureOption("u97_s2_p1_opt1_1", "selalu / terus-menerus", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u97_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u97_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u97_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetangga yang baik hati itu selalu mengulurkan tangan membantu warga yang kesulitan.",
        targetHanzi = "那位 热心 邻居 老是 主动 向 困难 家庭 伸出 援手 。",
        targetPinyin = "Nàwèi rèxīn línjū lǎoshì zhǔdòng xiàng kùnnan jiātíng shēnchū yuánshǒu .",
        wordChips = listOf("那位:Nàwèi", "热心:rèxīn", "邻居:línjū", "老是:lǎoshì", "主动:zhǔdòng", "向:xiàng", "困难:kùnnan", "家庭:jiātíng", "伸出:shēnchū", "援手:yuánshǒu", "。:."),
        correctAnswer = "那位,热心,邻居,老是,主动,向,困难,家庭,伸出,援手,。",
        audioToSpeak = "那位热心邻居老是主动向困难家庭伸出援手。"
    ),

    Exercise(
        id = "u97_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p1_m3_1", "老是", "lǎoshì", "selalu / terus-menerus"),
            MatchPairItem("u97_s2_p1_m3_2", "男性", "nánxìng", "pria / laki-laki"),
            MatchPairItem("u97_s2_p1_m3_3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u97_s2_p1_m3_4", "援手", "yuánshǒu", "uluran bantuan")
        )
    ),

    Exercise(
        id = "u97_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu / terus-menerus",
        sentenceWithBlank = "老是 (________)",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "n", "g", "b", "d"),
        audioToSpeak = "老是"
    ),

    Exercise(
        id = "u97_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data demografi menunjukkan proporsi pria dan wanita di kota ini cukup seimbang.",
        targetHanzi = "人口 统计 显示 这 座 城市 男性 和 女性 比例 均衡 。",
        targetPinyin = "Rénkǒu tǒngjì xiǎnshì zhè zuò chéngshì nánxìng hé nǚxìng bǐlì jūnhéng .",
        wordChips = listOf("人口:Rénkǒu", "统计:tǒngjì", "显示:xiǎnshì", "这:zhè", "座:zuò", "城市:chéngshì", "男性:nánxìng", "和:hé", "女性:nǚxìng", "比例:bǐlì", "均衡:jūnhéng", "。:."),
        correctAnswer = "人口,统计,显示,这,座,城市,男性,和,女性,比例,均衡,。",
        illustrationRes = 0,
        audioToSpeak = "人口统计显示这座城市男性和女性比例均衡。"
    ),

    Exercise(
        id = "u97_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 栋 楼 的 电梯 老是 出现 故障 ， 物业 正在 维修 。",
        targetPinyin = "Zhè dòng lóu de diàntī lǎoshì chūxiàn gùzhàng , wùyè zhèngzài wéixiū .",
        targetTranslation = "Lift gedung ini terus-menerus mengalami gangguan, pihak pengelola sedang memperbaikinya.",
        correctAnswer = "Zhè dòng lóu de diàntī lǎoshì chūxiàn gùzhàng , wùyè zhèngzài wéixiū .\n这 栋 楼 的 电梯 老是 出现 故障 ， 物业 正在 维修 。",
        options = listOf(
            "Zhè dòng lóu de diàntī lǎoshì chūxiàn gùzhàng , wùyè zhèngzài wéixiū .\n这 栋 楼 的 电梯 老是 出现 故障 ， 物业 正在 维修 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "这栋楼的电梯老是出现故障，物业正在维修。"
    ),

    Exercise(
        id = "u97_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        targetTranslation = "pria / laki-laki",
        correctAnswer = "pria / laki-laki",
        audioToSpeak = "男性",
        pictureOptions = listOf(
            PictureOption("u97_s2_p1_opt7_1", "pria / laki-laki", "", R.drawable.art_work_gentleman, true),
            PictureOption("u97_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u97_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u97_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u97_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria / laki-laki",
        sentenceWithBlank = "男性 (________)",
        targetHanzi = "男性",
        targetPinyin = "nánxìng",
        correctAnswer = "nanxing",
        keyboardKeys = listOf("n", "a", "x", "i", "g", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "男性"
    ),

    Exercise(
        id = "u97_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak sukarelawan pria membantu mengangkut paket bantuan pangan ke balai warga.",
        targetHanzi = "许多 男性 志愿者 主动 帮忙 搬运 救灾 物资 。",
        targetPinyin = "Xǔduō nánxìng zhìyuànzhě zhǔdòng bāngmáng bānyùn jiùzāi wùzī .",
        wordChips = listOf("许多:Xǔduō", "男性:nánxìng", "志愿者:zhìyuànzhě", "主动:zhǔdòng", "帮忙:bāngmáng", "搬运:bānyùn", "救灾:jiùzāi", "物资:wùzī", "。:."),
        correctAnswer = "许多,男性,志愿者,主动,帮忙,搬运,救灾,物资,。",
        audioToSpeak = "许多男性志愿者主动帮忙搬运救灾物资。"
    ),

    Exercise(
        id = "u97_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p1_m10_1", "老是", "lǎoshì", "sering kali / selalu"),
            MatchPairItem("u97_s2_p1_m10_2", "男性", "nánxìng", "kaum pria"),
            MatchPairItem("u97_s2_p1_m10_3", "统计", "tǒngjì", "statistik"),
            MatchPairItem("u97_s2_p1_m10_4", "物资", "wùzī", "logistik bantuan")
        )
    )
)

val bab97Stage2Part2Exercises = listOf(
    Exercise(
        id = "u97_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年底",
        targetPinyin = "niándǐ",
        targetTranslation = "akhir tahun",
        correctAnswer = "akhir tahun",
        audioToSpeak = "年底",
        pictureOptions = listOf(
            PictureOption("u97_s2_p2_opt1_1", "akhir tahun", "", R.drawable.art_calendar_clock, true),
            PictureOption("u97_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u97_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u97_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u97_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjelang akhir tahun, yayasan sosial membagikan paket sembako hangat kepada warga prasejahtera.",
        targetHanzi = "年底 前 ， 公益 组织 为 困难 群众 送去 温暖 。",
        targetPinyin = "Niándǐ qián , gōngyì zǔzhī wèi kùnnan qúnzhòng sòngqù wēnnuǎn .",
        wordChips = listOf("年底:Niándǐ", "前:qián", "，:,", "公益:gōngyì", "组织:zǔzhī", "为:wèi", "困难:kùnnan", "群众:qúnzhòng", "送去:sòngqù", "温暖:wēnnuǎn", "。:."),
        correctAnswer = "年底,前,，,公益,组织,为,困难,群众,送去,温暖,。",
        audioToSpeak = "年底前，公益组织为困难群众送去温暖。"
    ),

    Exercise(
        id = "u97_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p2_m3_1", "年底", "niándǐ", "akhir tahun"),
            MatchPairItem("u97_s2_p2_m3_2", "女性", "nǚxìng", "wanita / perempuan"),
            MatchPairItem("u97_s2_p2_m3_3", "组织", "zǔzhī", "organisasi"),
            MatchPairItem("u97_s2_p2_m3_4", "职场", "zhíchǎng", "dunia kerja")
        )
    ),

    Exercise(
        id = "u97_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir tahun",
        sentenceWithBlank = "年底 (________)",
        targetHanzi = "年底",
        targetPinyin = "niándǐ",
        correctAnswer = "niandi",
        keyboardKeys = listOf("n", "i", "a", "d", "e", "o", "u", "g", "b", "h", "s", "t"),
        audioToSpeak = "年底"
    ),

    Exercise(
        id = "u97_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kini semakin banyak perempuan berperan penting dalam pembangunan masyarakat modern.",
        targetHanzi = "如今 越来越多 的 女性 在 社会 各界 发挥 重要 作用 。",
        targetPinyin = "Rújīn yuèláiyuèduō de nǚxìng zài shèhuì gèjiè fāhuī zhòngyào zuòyòng .",
        wordChips = listOf("如今:Rújīn", "越来越多:yuèláiyuèduō", "的:de", "女性:nǚxìng", "在:zài", "社会:shèhuì", "各界:gèjiè", "发挥:fāhuī", "重要:zhòngyào", "作用:zuòyòng", "。:."),
        correctAnswer = "如今,越来越多,的,女性,在,社会,各界,发挥,重要,作用,。",
        illustrationRes = 0,
        audioToSpeak = "如今越来越多的女性在社会各界发挥重要作用。"
    ),

    Exercise(
        id = "u97_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 计划 在 年底 召开 邻里 联欢会 表彰 志愿者 。",
        targetPinyin = "Shèqū jìhuà zài niándǐ zhàokāi línlǐ liánhuānhuì biǎozhāng zhìyuànzhě .",
        targetTranslation = "Komunitas berencana menggelar acara kebersamaan akhir tahun untuk mengapresiasi sukarelawan.",
        correctAnswer = "Shèqū jìhuà zài niándǐ zhàokāi línlǐ liánhuānhuì biǎozhāng zhìyuànzhě .\n社区 计划 在 年底 召开 邻里 联欢会 表彰 志愿者 。",
        options = listOf(
            "Shèqū jìhuà zài niándǐ zhàokāi línlǐ liánhuānhuì biǎozhāng zhìyuànzhě .\n社区 计划 在 年底 召开 邻里 联欢会 表彰 志愿者 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "社区计划在年底召开邻里联欢会表彰志愿者。"
    ),

    Exercise(
        id = "u97_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女性",
        targetPinyin = "nǚxìng",
        targetTranslation = "wanita / perempuan",
        correctAnswer = "wanita / perempuan",
        audioToSpeak = "女性",
        pictureOptions = listOf(
            PictureOption("u97_s2_p2_opt7_1", "wanita / perempuan", "", R.drawable.art_rel_aunt, true),
            PictureOption("u97_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u97_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u97_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u97_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wanita / perempuan",
        sentenceWithBlank = "女性 (________)",
        targetHanzi = "女性",
        targetPinyin = "nǚxìng",
        correctAnswer = "nvxing",
        keyboardKeys = listOf("n", "v", "x", "i", "g", "u", "a", "e", "o", "b", "d", "s"),
        audioToSpeak = "女性"
    ),

    Exercise(
        id = "u97_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Program pelatihan keterampilan membantu perempuan desa meningkatkan kemandirian ekonomi.",
        targetHanzi = "技能 培训 项目 帮助 许多 乡村 女性 实现 创业 。",
        targetPinyin = "Jìnéng péixùn xiàngmù bāngzhù xǔduō xiāngcūn nǚxìng shíxiàn chuàngyè .",
        wordChips = listOf("技能:Jìnéng", "培训:péixùn", "项目:xiàngmù", "帮助:bāngzhù", "许多:xǔduō", "乡村:xiāngcūn", "女性:nǚxìng", "实现:shíxiàn", "创业:chuàngyè", "。:."),
        correctAnswer = "技能,培训,项目,帮助,许多,乡村,女性,实现,创业,。",
        audioToSpeak = "技能培训项目帮助许多乡村女性实现创业。"
    ),

    Exercise(
        id = "u97_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s2_p2_m10_1", "年底", "niándǐ", "penghujung tahun"),
            MatchPairItem("u97_s2_p2_m10_2", "女性", "nǚxìng", "kaum wanita"),
            MatchPairItem("u97_s2_p2_m10_3", "表彰", "biǎozhāng", "memberi penghargaan"),
            MatchPairItem("u97_s2_p2_m10_4", "创业", "chuàngyè", "berwirausaha")
        )
    )
)
