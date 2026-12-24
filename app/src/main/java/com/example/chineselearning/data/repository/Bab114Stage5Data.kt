package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE 5: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage5Part1Exercises = listOf(
    Exercise(
        id = "u114_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依据",
        targetPinyin = "yījù",
        targetTranslation = "dasar / landasan",
        correctAnswer = "dasar / landasan",
        audioToSpeak = "依据",
        pictureOptions = listOf(
            PictureOption("u114_s5_p1_o1_1", "dasar / landasan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u114_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u114_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u114_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u114_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keputusan ini dibuat berdasarkan hasil survei yang akurat.",
        targetHanzi = "这项 决定 是 依据 准确 调查 结果 做出 的",
        targetPinyin = "Zhèxiàng juédìng shì yījù zhǔnquè diàochá jiéguǒ zuòchū de",
        wordChips = listOf("这项:Zhèxiàng", "决定:juédìng", "是:shì", "依据:yījù", "准确:zhǔnquè", "调查:diàochá", "结果:jiéguǒ", "做出:zuòchū", "的:de"),
        correctAnswer = "这项,决定,是,依据,准确,调查,结果,做出,的",
        audioToSpeak = "这项决定是依据准确调查结果做出的。"
    ),

    Exercise(
        id = "u114_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p1_m1_1", "依据", "yījù", "dasar / berdasarkan"),
            MatchPairItem("u114_s5_p1_m1_2", "依靠", "yīkào", "bergantung / andalkan"),
            MatchPairItem("u114_s5_p1_m1_3", "调查", "diàochá", "survei / riset"),
            MatchPairItem("u114_s5_p1_m1_4", "独立", "dúlì", "mandiri")
        )
    ),

    Exercise(
        id = "u114_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dasar / berdasarkan",
        sentenceWithBlank = "依据 (________)",
        targetHanzi = "依据",
        targetPinyin = "yījù",
        correctAnswer = "yiju",
        keyboardKeys = listOf("y", "i", "j", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "依据"
    ),

    Exercise(
        id = "u114_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemuda harus belajar mandiri dan mengandalkan usaha sendiri.",
        targetHanzi = "年轻人 要 学会 独立 依靠 自己 努力",
        targetPinyin = "Niánqīngrén yào xuéhuì dúlì yīkào zìjǐ nǔlì",
        wordChips = listOf("年轻人:Niánqīngrén", "要:yào", "学会:xuéhuì", "独立:dúlì", "依靠:yīkào", "自己:zìjǐ", "努力:nǔlì"),
        correctAnswer = "年轻人,要,学会,独立,依靠,自己,努力",
        illustrationRes = 0,
        audioToSpeak = "年轻人要学会独立，依靠自己努力。"
    ),

    Exercise(
        id = "u114_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 科学 观点 都 需要 有 充分 的 依据",
        targetPinyin = "Rènhé kēxué guāndiǎn dōu xūyào yǒu chōngfèn de yījù",
        targetTranslation = "Setiap pendapat ilmiah harus memiliki dasar bukti yang kuat.",
        correctAnswer = "Rènhé kēxué guāndiǎn dōu xūyào yǒu chōngfèn de yījù\n任何 科学 观点 都 需要 有 充分 的 依据",
        options = listOf(
            "Rènhé kēxué guāndiǎn dōu xūyào yǒu chōngfèn de yījù\n任何 科学 观点 都 需要 有 充分 的 依据",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "任何科学观点都需要有充分的依据。"
    ),

    Exercise(
        id = "u114_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依靠",
        targetPinyin = "yīkào",
        targetTranslation = "sandaran / keluarga",
        correctAnswer = "sandaran / keluarga",
        audioToSpeak = "依靠",
        pictureOptions = listOf(
            PictureOption("u114_s5_p1_o7_1", "sandaran / keluarga", "", R.drawable.art_fam_father, true),
            PictureOption("u114_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u114_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u114_s5_p1_o7_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u114_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergantung / andalkan",
        sentenceWithBlank = "依靠 (________)",
        targetHanzi = "依靠",
        targetPinyin = "yīkào",
        correctAnswer = "yikao",
        keyboardKeys = listOf("y", "i", "k", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "依靠"
    ),

    Exercise(
        id = "u114_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga yang hangat adalah tempat bersandar paling kuat saat lelah.",
        targetHanzi = "温暖 的 家庭 是 疲惫 时 最 坚强 的 依靠",
        targetPinyin = "Wēnnuǎn de jiātíng shì píbèi shí zuì jiānqiáng de yīkào",
        wordChips = listOf("温暖:Wēnnuǎn", "的:de", "家庭:jiātíng", "是:shì", "疲惫:píbèi", "时:shí", "最:zuì", "坚强:jiānqiáng", "的:de", "依靠:yīkào"),
        correctAnswer = "温暖,的,家庭,是,疲惫,时,最,坚强,的,依靠",
        audioToSpeak = "温暖的家庭是疲惫时最坚强的依靠。"
    ),

    Exercise(
        id = "u114_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p1_m2_1", "依据", "yījù", "landasan / bukti"),
            MatchPairItem("u114_s5_p1_m2_2", "依靠", "yīkào", "sandaran"),
            MatchPairItem("u114_s5_p1_m2_3", "充分", "chōngfèn", "memadai / cukup"),
            MatchPairItem("u114_s5_p1_m2_4", "坚强", "jiānqiáng", "kuat / tangguh")
        )
    )
)

val bab114Stage5Part2Exercises = listOf(
    Exercise(
        id = "u114_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        targetTranslation = "menghargai waktu",
        correctAnswer = "menghargai waktu",
        audioToSpeak = "珍惜",
        pictureOptions = listOf(
            PictureOption("u114_s5_p2_o1_1", "menghargai waktu", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u114_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u114_s5_p2_o1_3", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u114_s5_p2_o1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u114_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghargai setiap menit waktu belajar dan persahabatan.",
        targetHanzi = "我们 应该 珍惜 宝贵 的 时间 与 友谊",
        targetPinyin = "Wǒmen yīnggāi zhēnxī bǎoguì de shíjiān yǔ yǒuyì",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "珍惜:zhēnxī", "宝贵:bǎoguì", "的:de", "时间:shíjiān", "与:yǔ", "友谊:yǒuyì"),
        correctAnswer = "我们,应该,珍惜,宝贵,的,时间,与,友谊",
        audioToSpeak = "我们应该珍惜宝贵的时间与友谊。"
    ),

    Exercise(
        id = "u114_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p2_m1_1", "珍惜", "zhēnxī", "menghargai / menjaga"),
            MatchPairItem("u114_s5_p2_m1_2", "主持", "zhǔchí", "memandu / memimpin"),
            MatchPairItem("u114_s5_p2_m1_3", "晚会", "wǎnhuì", "acara malam"),
            MatchPairItem("u114_s5_p2_m1_4", "机会", "jīhuì", "kesempatan")
        )
    ),

    Exercise(
        id = "u114_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghargai",
        sentenceWithBlank = "珍惜 (________)",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        correctAnswer = "zhenxi",
        keyboardKeys = listOf("z", "h", "e", "n", "x", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "珍惜"
    ),

    Exercise(
        id = "u114_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam ini ia dipercaya memandu acara perayaan tahunan kampus.",
        targetHanzi = "今晚 由 她 负责 主持 学校 的 周年 晚会",
        targetPinyin = "Jīnwǎn yóu tā fùzé zhǔchí xuéxiào de zhōunián wǎnhuì",
        wordChips = listOf("今晚:Jīnwǎn", "由:yóu", "她:tā", "负责:fùzé", "主持:zhǔchí", "学校:xuéxiào", "的:de", "周年:zhōunián", "晚会:wǎnhuì"),
        correctAnswer = "今晚,由,她,负责,主持,学校,的,周年,晚会",
        illustrationRes = 0,
        audioToSpeak = "今晚由她负责主持学校的周年晚会。"
    ),

    Exercise(
        id = "u114_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 的 重要 会议 由 校长 亲自主持",
        targetPinyin = "Jīntiān xiàwǔ de zhòngyào huìyì yóu xiàozhǎng qīnzìzhǔchí",
        targetTranslation = "Rapat penting sore ini akan dipimpin langsung oleh kepala sekolah.",
        correctAnswer = "Jīntiān xiàwǔ de zhòngyào huìyì yóu xiàozhǎng qīnzìzhǔchí\n今天 下午 的 重要 会议 由 校长 亲自主持",
        options = listOf(
            "Jīntiān xiàwǔ de zhòngyào huìyì yóu xiàozhǎng qīnzìzhǔchí\n今天 下午 的 重要 会议 由 校长 亲自主持",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "今天下午的重要会议由校长亲自主持。"
    ),

    Exercise(
        id = "u114_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        targetTranslation = "memandu acara",
        correctAnswer = "memandu acara",
        audioToSpeak = "主持",
        pictureOptions = listOf(
            PictureOption("u114_s5_p2_o7_1", "memandu acara", "", R.drawable.art_work_gentleman, true),
            PictureOption("u114_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u114_s5_p2_o7_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u114_s5_p2_o7_4", "belanja mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u114_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memandu / memimpin",
        sentenceWithBlank = "主持 (________)",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        correctAnswer = "zhuchi",
        keyboardKeys = listOf("z", "h", "u", "c", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "主持"
    ),

    Exercise(
        id = "u114_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hargailah kesempatan belajar berharga yang sedang kamu miliki sekarang.",
        targetHanzi = "请 好好 珍惜 眼前 难得 的 学习 机会",
        targetPinyin = "Qǐng hǎohǎo zhēnxī yǎnqián nándé de xuéxí jīhuì",
        wordChips = listOf("请:Qǐng", "好好:hǎohǎo", "珍惜:zhēnxī", "眼前:yǎnqián", "难得:nándé", "的:de", "学习:xuéxí", "机会:jīhuì"),
        correctAnswer = "请,好好,珍惜,眼前,难得,的,学习,机会",
        audioToSpeak = "请好好珍惜眼前难得的学习机会。"
    ),

    Exercise(
        id = "u114_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p2_m2_1", "依据", "yījù", "berdasarkan"),
            MatchPairItem("u114_s5_p2_m2_2", "依靠", "yīkào", "sandaran"),
            MatchPairItem("u114_s5_p2_m2_3", "珍惜", "zhēnxī", "menghargai"),
            MatchPairItem("u114_s5_p2_m2_4", "主持", "zhǔchí", "memandu acara")
        )
    )
)
