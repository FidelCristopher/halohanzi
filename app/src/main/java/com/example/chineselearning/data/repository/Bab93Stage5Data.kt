package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage5Part1Exercises = listOf(
    Exercise(
        id = "u93_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        targetTranslation = "keyakinan / percaya diri",
        correctAnswer = "keyakinan / percaya diri",
        audioToSpeak = "信心",
        pictureOptions = listOf(
            PictureOption("u93_s5_p1_opt1_1", "keyakinan / percaya diri", "", R.drawable.art_eval_trophy, true),
            PictureOption("u93_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u93_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u93_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u93_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita penuh keyakinan dapat melestarikan budaya tradisional dengan baik.",
        targetHanzi = "我们 对 传承 优秀 传统 文化 充满 信心 。",
        targetPinyin = "Wǒmen duì chuánchéng yōuxiù chuántǒng wénhuà chōngmǎn xìnxīn .",
        wordChips = listOf("我们:Wǒmen", "对:duì", "传承:chuánchéng", "优秀:yōuxiù", "传统:chuántǒng", "文化:wénhuà", "充满:chōngmǎn", "信心:xìnxīn", "。:."),
        correctAnswer = "我们,对,传承,优秀,传统,文化,充满,信心,。",
        audioToSpeak = "我们对传承优秀传统文化充满信心。"
    ),

    Exercise(
        id = "u93_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p1_m3_1", "信心", "xìnxīn", "keyakinan"),
            MatchPairItem("u93_s5_p1_m3_2", "引起", "yǐnqǐ", "menimbulkan / menarik"),
            MatchPairItem("u93_s5_p1_m3_3", "传承", "chuánchéng", "melestarikan warisan"),
            MatchPairItem("u93_s5_p1_m3_4", "关注", "guānzhù", "perhatian")
        )
    ),

    Exercise(
        id = "u93_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keyakinan / percaya diri",
        sentenceWithBlank = "信心 (________)",
        targetHanzi = "信心",
        targetPinyin = "xìnxīn",
        correctAnswer = "xinxin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "信心"
    ),

    Exercise(
        id = "u93_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Situs kuno yang baru ditemukan ini segera menarik perhatian luas para sejarawan.",
        targetHanzi = "这 处 古迹 的 发现 引起 了 广泛 关注 。",
        targetPinyin = "Zhè chù gǔjì de fāxiàn yǐnqǐ le guǎngfàn guānzhù .",
        wordChips = listOf("这:Zhè", "处:chù", "古迹:gǔjì", "的:de", "发现:fāxiàn", "引起:yǐnqǐ", "了:le", "广泛:guǎngfàn", "关注:guānzhù", "。:."),
        correctAnswer = "这,处,古迹,的,发现,引起,了,广泛,关注,。",
        illustrationRes = 0,
        audioToSpeak = "这处古迹的发现引起了广泛关注。"
    ),

    Exercise(
        id = "u93_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 积极 参与 保护 古建 让 专家 充满 信心 。",
        targetPinyin = "Niánqīngrén jījí cānyù bǎohù gǔjiàn ràng zhuānjiā chōngmǎn xìnxīn .",
        targetTranslation = "Partisipasi aktif anak muda menjaga bangunan kuno membuat para ahli penuh keyakinan.",
        correctAnswer = "Niánqīngrén jījí cānyù bǎohù gǔjiàn ràng zhuānjiā chōngmǎn xìnxīn .\n年轻人 积极 参与 保护 古建 让 专家 充满 信心 。",
        options = listOf(
            "Niánqīngrén jījí cānyù bǎohù gǔjiàn ràng zhuānjiā chōngmǎn xìnxīn .\n年轻人 积极 参与 保护 古建 让 专家 充满 信心 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "年轻人积极参与保护古建让专家充满信心。"
    ),

    Exercise(
        id = "u93_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        targetTranslation = "menimbulkan / menarik",
        correctAnswer = "menimbulkan / menarik",
        audioToSpeak = "引起",
        pictureOptions = listOf(
            PictureOption("u93_s5_p1_opt7_1", "menimbulkan / menarik", "", R.drawable.art_log_question, true),
            PictureOption("u93_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u93_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u93_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u93_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menimbulkan / menarik",
        sentenceWithBlank = "引起 (________)",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        correctAnswer = "yinqi",
        keyboardKeys = listOf("y", "i", "n", "q", "a", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "引起"
    ),

    Exercise(
        id = "u93_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film dokumenter tentang warisan budaya itu membangkitkan minat besar para pelajar.",
        targetHanzi = "这 部 文化 纪录片 引起 了 学生 浓厚 的 兴趣 。",
        targetPinyin = "Zhè bù wénhuà jìlùpiàn yǐnqǐ le xuésheng nónghòu de xìngqù .",
        wordChips = listOf("这:Zhè", "部:bù", "文化:wénhuà", "纪录片:jìlùpiàn", "引起:yǐnqǐ", "了:le", "学生:xuésheng", "浓厚:nónghòu", "的:de", "兴趣:xìngqù", "。:."),
        correctAnswer = "这,部,文化,纪录片,引起,了,学生,浓厚,的,兴趣,。",
        audioToSpeak = "这部文化纪录片引起了学生浓厚的兴趣。"
    ),

    Exercise(
        id = "u93_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p1_m10_1", "信心", "xìnxīn", "rasa percaya diri"),
            MatchPairItem("u93_s5_p1_m10_2", "引起", "yǐnqǐ", "membangkitkan"),
            MatchPairItem("u93_s5_p1_m10_3", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u93_s5_p1_m10_4", "纪录片", "jìlùpiàn", "film dokumenter")
        )
    )
)

val bab93Stage5Part2Exercises = listOf(
    Exercise(
        id = "u93_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远离",
        targetPinyin = "yuǎnlí",
        targetTranslation = "menjauhi / jauh dari",
        correctAnswer = "menjauhi / jauh dari",
        audioToSpeak = "远离",
        pictureOptions = listOf(
            PictureOption("u93_s5_p2_opt1_1", "menjauhi / jauh dari", "", R.drawable.art_pos_out, true),
            PictureOption("u93_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u93_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u93_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u93_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa tradisional yang jauh dari kebisingan kota ini menjaga adat istiadat yang murni.",
        targetHanzi = "这 座 远离 喧嚣 的 古村 保留 着 纯朴 民风 。",
        targetPinyin = "Zhè zuò yuǎnlí xuānxiāo de gǔcūn bǎoliú zhe chúnpǔ mínfēng .",
        wordChips = listOf("这:Zhè", "座:zuò", "远离:yuǎnlí", "喧嚣:xuānxiāo", "的:de", "古村:gǔcūn", "保留:bǎoliú", "着:zhe", "纯朴:chúnpǔ", "民风:mínfēng", "。:."),
        correctAnswer = "这,座,远离,喧嚣,的,古村,保留,着,纯朴,民风,。",
        audioToSpeak = "这座远离喧嚣的古村保留着纯朴民风。"
    ),

    Exercise(
        id = "u93_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p2_m3_1", "远离", "yuǎnlí", "menjauhi / jauh dari"),
            MatchPairItem("u93_s5_p2_m3_2", "祝", "zhù", "mendoakan / selamat"),
            MatchPairItem("u93_s5_p2_m3_3", "吉祥", "jíxiáng", "keberuntungan"),
            MatchPairItem("u93_s5_p2_m3_4", "安康", "ānkāng", "sehat sejahtera")
        )
    ),

    Exercise(
        id = "u93_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjauhi / jauh dari",
        sentenceWithBlank = "远离 (________)",
        targetHanzi = "远离",
        targetPinyin = "yuǎnlí",
        correctAnswer = "yuanli",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "b", "d", "s"),
        audioToSpeak = "远离"
    ),

    Exercise(
        id = "u93_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di hari raya ini, saya mendoakan seluruh keluarga Anda sehat, bahagia, dan sejahtera.",
        targetHanzi = "佳节 来临 ， 祝 您 全家 幸福 安康 ， 吉祥 如意 。",
        targetPinyin = "Jiājié láilín , zhù nín quánjiā xìngfú ānkāng , jíxiáng rúyì .",
        wordChips = listOf("佳节:Jiājié", "来临:láilín", "，:,", "祝:zhù", "您:nín", "全家:quánjiā", "幸福:xìngfú", "安康:ānkāng", "，:,", "吉祥:jíxiáng", "如意:rúyì", "。:."),
        correctAnswer = "佳节,来临,，,祝,您,全家,幸福,安康,，,吉祥,如意,。",
        illustrationRes = 0,
        audioToSpeak = "佳节来临，祝您全家幸福安康，吉祥如意。"
    ),

    Exercise(
        id = "u93_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 远离 家乡 ， 但 传统 节日 习俗 从未 忘记 。",
        targetPinyin = "Suīrán yuǎnlí jiāxiāng , dàn chuántǒng jiérì xísú cóngwèi wàngjì .",
        targetTranslation = "Meskipun jauh dari kampung halaman, adat perayaan tradisional tidak pernah dilupakan.",
        correctAnswer = "Suīrán yuǎnlí jiāxiāng , dàn chuántǒng jiérì xísú cóngwèi wàngjì .\n虽然 远离 家乡 ， 但 传统 节日 习俗 从未 忘记 。",
        options = listOf(
            "Suīrán yuǎnlí jiāxiāng , dàn chuántǒng jiérì xísú cóngwèi wàngjì .\n虽然 远离 家乡 ， 但 传统 节日 习俗 从未 忘记 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "虽然远离家乡，但传统节日习俗从未忘记。"
    ),

    Exercise(
        id = "u93_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝",
        targetPinyin = "zhù",
        targetTranslation = "mendoakan / selamat",
        correctAnswer = "mendoakan / selamat",
        audioToSpeak = "祝",
        pictureOptions = listOf(
            PictureOption("u93_s5_p2_opt7_1", "mendoakan / selamat", "", R.drawable.art_rel_care, true),
            PictureOption("u93_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u93_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u93_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u93_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendoakan / selamat",
        sentenceWithBlank = "祝 (________)",
        targetHanzi = "祝",
        targetPinyin = "zhù",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "祝"
    ),

    Exercise(
        id = "u93_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada Festival Pertengahan Musim Gugur, mari kita saling mendoakan reuni yang hangat.",
        targetHanzi = "中秋 佳节 ， 祝 各位 朋友 阖家 团圆 幸福 。",
        targetPinyin = "Zhōngqiū jiājié , zhù gèwèi péngyou héjiā tuányuán xìngfú .",
        wordChips = listOf("中秋:Zhōngqiū", "佳节:jiājié", "，:,", "祝:zhù", "各位:gèwèi", "朋友:péngyou", "阖家:héjiā", "团圆:tuányuán", "幸福:xìngfú", "。:."),
        correctAnswer = "中秋,佳节,，,祝,各位,朋友,阖家,团圆,幸福,。",
        audioToSpeak = "中秋佳节，祝各位朋友阖家团圆幸福。"
    ),

    Exercise(
        id = "u93_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s5_p2_m10_1", "远离", "yuǎnlí", "jauh dari"),
            MatchPairItem("u93_s5_p2_m10_2", "祝", "zhù", "mengucapkan selamat"),
            MatchPairItem("u93_s5_p2_m10_3", "中秋", "Zhōngqiū", "Pertengahan Musim Gugur"),
            MatchPairItem("u93_s5_p2_m10_4", "团圆", "tuányuán", "berkumpul kembali")
        )
    )
)
