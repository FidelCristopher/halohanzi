package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage5Part1Exercises = listOf(
    Exercise(
        id = "u92_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        targetTranslation = "ternyata / semula",
        correctAnswer = "ternyata / semula",
        audioToSpeak = "原来",
        pictureOptions = listOf(
            PictureOption("u92_s5_p1_opt1_1", "ternyata / semula", "", R.drawable.art_log_question, true),
            PictureOption("u92_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u92_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u92_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u92_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ternyata penulis puisi yang sangat saya kagumi itu adalah alumni sekolah kami.",
        targetHanzi = "原来 这 首 诗 的 作者 是 我们 的 校友 。",
        targetPinyin = "Yuánlái zhè shǒu shī de zuòzhě shì wǒmen de xiàoyǒu .",
        wordChips = listOf("原来:Yuánlái", "这:zhè", "首:shǒu", "诗:shī", "的:de", "作者:zuòzhě", "是:shì", "我们:wǒmen", "的:de", "校友:xiàoyǒu", "。:."),
        correctAnswer = "原来,这,首,诗,的,作者,是,我们,的,校友,。",
        audioToSpeak = "原来这首诗的作者是我们的校友。"
    ),

    Exercise(
        id = "u92_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p1_m3_1", "原来", "yuánlái", "ternyata / semula"),
            MatchPairItem("u92_s5_p1_m3_2", "之中", "zhīzhōng", "di tengah / di antara"),
            MatchPairItem("u92_s5_p1_m3_3", "作者", "zuòzhě", "penulis / pencipta"),
            MatchPairItem("u92_s5_p1_m3_4", "古典", "gǔdiǎn", "klasik")
        )
    ),

    Exercise(
        id = "u92_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ternyata / semula",
        sentenceWithBlank = "原来 (________)",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        correctAnswer = "yuanlai",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "b", "d", "s"),
        audioToSpeak = "原来"
    ),

    Exercise(
        id = "u92_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di antara berbagai karya lukis pameran ini, lukisan tinta ini paling menyentuh hati.",
        targetHanzi = "在 众多 参展 画作 之中 ， 这 幅 最 动人 。",
        targetPinyin = "Zài zhòngduō cānzhǎn huàzuò zhīzhōng , zhè fú zuì dòngrén .",
        wordChips = listOf("在:Zài", "众多:zhòngduō", "参展:cānzhǎn", "画作:huàzuò", "之中:zhīzhōng", "，:,", "这:zhè", "幅:fú", "最:zuì", "动人:dòngrén", "。:."),
        correctAnswer = "在,众多,参展,画作,之中,，,这,幅,最,动人,。",
        illustrationRes = 0,
        audioToSpeak = "在众多参展画作之中，这幅最动人。"
    ),

    Exercise(
        id = "u92_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 艺术馆 原来 是 一 座 老 厂房 改造 的 。",
        targetPinyin = "Zhè zuò yìshùguǎn yuánlái shì yí zuò lǎo chǎngfáng gǎizào de .",
        targetTranslation = "Galeri seni ini dulunya adalah bangunan pabrik tua yang direnovasi.",
        correctAnswer = "Zhè zuò yìshùguǎn yuánlái shì yí zuò lǎo chǎngfáng gǎizào de .\n这 座 艺术馆 原来 是 一 座 老 厂房 改造 的 。",
        options = listOf(
            "Zhè zuò yìshùguǎn yuánlái shì yí zuò lǎo chǎngfáng gǎizào de .\n这 座 艺术馆 原来 是 一 座 老 厂房 改造 的 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "这座艺术馆原来是一座老厂房改造的。"
    ),

    Exercise(
        id = "u92_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        targetTranslation = "di tengah / di antara",
        correctAnswer = "di tengah / di antara",
        audioToSpeak = "之中",
        pictureOptions = listOf(
            PictureOption("u92_s5_p1_opt7_1", "di tengah / di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u92_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u92_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u92_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah / di antara",
        sentenceWithBlank = "之中 (________)",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        correctAnswer = "zhizhong",
        keyboardKeys = listOf("z", "h", "i", "o", "n", "g", "a", "e", "u", "b", "d", "s"),
        audioToSpeak = "之中"
    ),

    Exercise(
        id = "u92_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tengah kesibukan hidup, membaca sastra mampu menenangkan batin kita.",
        targetHanzi = "在 忙碌 生活 之中 ， 阅读 文学 能 让 心灵 平静 。",
        targetPinyin = "Zài mánglù shēnghuó zhīzhōng , yuèdú wénxué néng ràng xīnlíng píngjìng .",
        wordChips = listOf("在:Zài", "忙碌:mánglù", "生活:shēnghuó", "之中:zhīzhōng", "，:,", "阅读:yuèdú", "文学:wénxué", "能:néng", "让:ràng", "心灵:xīnlíng", "平静:píngjìng", "。:."),
        correctAnswer = "在,忙碌,生活,之中,，,阅读,文学,能,让,心灵,平静,。",
        audioToSpeak = "在忙碌生活之中，阅读文学能让心灵平静。"
    ),

    Exercise(
        id = "u92_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p1_m10_1", "原来", "yuánlái", "dulunya / ternyata"),
            MatchPairItem("u92_s5_p1_m10_2", "之中", "zhīzhōng", "di dalam / di tengah"),
            MatchPairItem("u92_s5_p1_m10_3", "画作", "huàzuò", "karya lukis"),
            MatchPairItem("u92_s5_p1_m10_4", "心灵", "xīnlíng", "jiwa / batin")
        )
    )
)

val bab92Stage5Part2Exercises = listOf(
    Exercise(
        id = "u92_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自学",
        targetPinyin = "zìxué",
        targetTranslation = "belajar otodidak",
        correctAnswer = "belajar otodidak",
        audioToSpeak = "自学",
        pictureOptions = listOf(
            PictureOption("u92_s5_p2_opt1_1", "belajar otodidak", "", R.drawable.art_edu_study, true),
            PictureOption("u92_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u92_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u92_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u92_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan ketekunan, ia belajar otodidak seni kaligrafi dan melukis cat air di rumah.",
        targetHanzi = "他 靠 坚持 在家 自学 了 书法 和 水彩画 。",
        targetPinyin = "Tā kào jiānchí zàijiā zìxué le shūfǎ hé shuǐcǎihuà .",
        wordChips = listOf("他:Tā", "靠:kào", "坚持:jiānchí", "在家:zàijiā", "自学:zìxué", "了:le", "书法:shūfǎ", "和:hé", "水彩画:shuǐcǎihuà", "。:."),
        correctAnswer = "他,靠,坚持,在家,自学,了,书法,和,水彩画,。",
        audioToSpeak = "他靠坚持在家自学了书法和水彩画。"
    ),

    Exercise(
        id = "u92_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p2_m3_1", "自学", "zìxué", "belajar otodidak"),
            MatchPairItem("u92_s5_p2_m3_2", "作品", "zuòpǐn", "karya seni / sastra"),
            MatchPairItem("u92_s5_p2_m3_3", "水彩画", "shuǐcǎihuà", "lukisan cat air"),
            MatchPairItem("u92_s5_p2_m3_4", "品味", "pǐnwèi", "menghayati / cita rasa")
        )
    ),

    Exercise(
        id = "u92_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar otodidak",
        sentenceWithBlank = "自学 (________)",
        targetHanzi = "自学",
        targetPinyin = "zìxué",
        correctAnswer = "zixue",
        keyboardKeys = listOf("z", "i", "x", "u", "e", "a", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "自学"
    ),

    Exercise(
        id = "u92_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karya sastra yang luar biasa selalu layak dibaca berulang kali dan dihayati maknanya.",
        targetHanzi = "优秀 的 文学 作品 总是 值得 反复 细细 品味 。",
        targetPinyin = "Yōuxiù de wénxué zuòpǐn zǒngshì zhídé fǎnfù xìxì pǐnwèi .",
        wordChips = listOf("优秀:Yōuxiù", "的:de", "文学:wénxué", "作品:zuòpǐn", "总是:zǒngshì", "值得:zhídé", "反复:fǎnfù", "细细:xìxì", "品味:pǐnwèi", "。:."),
        correctAnswer = "优秀,的,文学,作品,总是,值得,反复,细细,品味,。",
        illustrationRes = 0,
        audioToSpeak = "优秀的文学作品总是值得反复细细品味。"
    ),

    Exercise(
        id = "u92_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 通过 网课 自学 摄影 ， 拍出 了 很多 佳作 。",
        targetPinyin = "Tā tōngguò wǎngkè zìxué shèyǐng , pāichū le hěnduō jiāzuò .",
        targetTranslation = "Dia belajar fotografi secara otodidak lewat kelas daring dan menghasilkan banyak karya indah.",
        correctAnswer = "Tā tōngguò wǎngkè zìxué shèyǐng , pāichū le hěnduō jiāzuò .\n她 通过 网课 自学 摄影 ， 拍出 了 很多 佳作 。",
        options = listOf(
            "Tā tōngguò wǎngkè zìxué shèyǐng , pāichū le hěnduō jiāzuò .\n她 通过 网课 自学 摄影 ， 拍出 了 很多 佳作 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "她通过网课自学摄影，拍出了很多佳作。"
    ),

    Exercise(
        id = "u92_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        targetTranslation = "karya seni / sastra",
        correctAnswer = "karya seni / sastra",
        audioToSpeak = "作品",
        pictureOptions = listOf(
            PictureOption("u92_s5_p2_opt7_1", "karya seni / sastra", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u92_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u92_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u92_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u92_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karya seni / sastra",
        sentenceWithBlank = "作品 (________)",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        correctAnswer = "zuopin",
        keyboardKeys = listOf("z", "u", "o", "p", "i", "n", "a", "e", "g", "b", "d", "s"),
        audioToSpeak = "作品"
    ),

    Exercise(
        id = "u92_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya terbaru seniman ini memadukan keindahan tradisi dan kreativitas modern dengan memukau.",
        targetHanzi = "这位 艺术家 的 新 作品 令 观众 赞叹 不已 。",
        targetPinyin = "Zhèwèi yìshùjiā de xīn zuòpǐn lìng guānzhòng zàntàn bùyǐ .",
        wordChips = listOf("这位:Zhèwèi", "艺术家:yìshùjiā", "的:de", "新:xīn", "作品:zuòpǐn", "令:lìng", "观众:guānzhòng", "赞叹:zàntàn", "不已:bùyǐ", "。:."),
        correctAnswer = "这位,艺术家,的,新,作品,令,观众,赞叹,不已,。",
        audioToSpeak = "这位艺术家的新作品令观众赞叹不已。"
    ),

    Exercise(
        id = "u92_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s5_p2_m10_1", "自学", "zìxué", "belajar mandiri"),
            MatchPairItem("u92_s5_p2_m10_2", "作品", "zuòpǐn", "karya cipta"),
            MatchPairItem("u92_s5_p2_m10_3", "艺术家", "yìshùjiā", "seniman"),
            MatchPairItem("u92_s5_p2_m10_4", "摄影", "shèyǐng", "fotografi")
        )
    )
)
