package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 109 (NEW HSK 5) - STAGE 2: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage2Part1Exercises = listOf(
    Exercise(
        id = "u109_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        targetTranslation = "berani menghadapi",
        correctAnswer = "berani menghadapi",
        audioToSpeak = "敢于",
        pictureOptions = listOf(
            PictureOption("u109_s2_p1_o1_1", "berani menghadapi", "", R.drawable.art_sport_fitness, true),
            PictureOption("u109_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u109_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u109_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u109_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak muda seharusnya berani menghadapi berbagai tantangan baru.",
        targetHanzi = "年轻人 应该 敢于 面对 各种 新 挑战",
        targetPinyin = "Niánqīngrén yīnggāi gǎnyú miànduì gèzhǒng xīn tiǎozhàn",
        wordChips = listOf("年轻人:Niánqīngrén", "应该:yīnggāi", "敢于:gǎnyú", "面对:miànduì", "各种:gèzhǒng", "新:xīn", "挑战:tiǎozhàn"),
        correctAnswer = "年轻人,应该,敢于,面对,各种,新,挑战",
        audioToSpeak = "年轻人应该敢于面对各种新挑战。"
    ),

    Exercise(
        id = "u109_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p1_m1_1", "敢于", "gǎnyú", "berani untuk"),
            MatchPairItem("u109_s2_p1_m1_2", "个性", "gèxìng", "kepribadian"),
            MatchPairItem("u109_s2_p1_m1_3", "挑战", "tiǎozhàn", "tantangan"),
            MatchPairItem("u109_s2_p1_m1_4", "独特", "dútè", "unik / khas")
        )
    ),

    Exercise(
        id = "u109_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berani untuk",
        sentenceWithBlank = "敢于 (________)",
        targetHanzi = "敢于",
        targetPinyin = "gǎnyú",
        correctAnswer = "ganyu",
        keyboardKeys = listOf("g", "a", "n", "y", "u", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "敢于"
    ),

    Exercise(
        id = "u109_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kepribadian dan keunggulannya masing-masing.",
        targetHanzi = "每 个人 都 有 自己 独特 的 个性",
        targetPinyin = "Měi gèrén dōu yǒu zìjǐ dútè de gèxìng",
        wordChips = listOf("每:Měi", "个人:gèrén", "都:dōu", "有:yǒu", "自己:zìjǐ", "独特:dútè", "的:de", "个性:gèxìng"),
        correctAnswer = "每,个人,都,有,自己,独特,的,个性",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己独特的个性。"
    ),

    Exercise(
        id = "u109_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "敢于 承认 自己 的 错误 是 成熟 的 表现",
        targetPinyin = "Gǎnyú chéngrèn zìjǐ de cuòwù shì chéngshú de biǎoxiàn",
        targetTranslation = "Berani mengakui kesalahan sendiri adalah tanda kedewasaan.",
        correctAnswer = "Gǎnyú chéngrèn zìjǐ de cuòwù shì chéngshú de biǎoxiàn\n敢于 承认 自己 的 错误 是 成熟 的 表现",
        options = listOf(
            "Gǎnyú chéngrèn zìjǐ de cuòwù shì chéngshú de biǎoxiàn\n敢于 承认 自己 的 错误 是 成熟 的 表现",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "敢于承认自己的错误是成熟的表现。"
    ),

    Exercise(
        id = "u109_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个性",
        targetPinyin = "gèxìng",
        targetTranslation = "kepribadian khas",
        correctAnswer = "kepribadian khas",
        audioToSpeak = "个性",
        pictureOptions = listOf(
            PictureOption("u109_s2_p1_o7_1", "kepribadian khas", "", R.drawable.art_person_single, true),
            PictureOption("u109_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u109_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u109_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u109_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepribadian",
        sentenceWithBlank = "个性 (________)",
        targetHanzi = "个性",
        targetPinyin = "gèxìng",
        correctAnswer = "gexing",
        keyboardKeys = listOf("g", "e", "x", "i", "n", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "个性"
    ),

    Exercise(
        id = "u109_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain karya seni ini sangat memiliki karakter dan kepribadian.",
        targetHanzi = "这 件 艺术品 的 设计 非常 有 个性",
        targetPinyin = "Zhè jiàn yìshùpǐn de shèjì fēicháng yǒu gèxìng",
        wordChips = listOf("这:Zhè", "件:jiàn", "艺术品:yìshùpǐn", "的:de", "设计:shèjì", "非常:fēicháng", "有:yǒu", "个性:gèxìng"),
        correctAnswer = "这,件,艺术品,的,设计,非常,有,个性",
        audioToSpeak = "这件艺术品的设计非常有个性。"
    ),

    Exercise(
        id = "u109_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p1_m2_1", "敢于", "gǎnyú", "berani melakukan"),
            MatchPairItem("u109_s2_p1_m2_2", "个性", "gèxìng", "karakter pribadi"),
            MatchPairItem("u109_s2_p1_m2_3", "承认", "chéngrèn", "mengakui"),
            MatchPairItem("u109_s2_p1_m2_4", "成熟", "chéngshú", "dewasa matang")
        )
    )
)

val bab109Stage2Part2Exercises = listOf(
    Exercise(
        id = "u109_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        targetTranslation = "hati-hati / bijaksana",
        correctAnswer = "hati-hati / bijaksana",
        audioToSpeak = "谨慎",
        pictureOptions = listOf(
            PictureOption("u109_s2_p2_o1_1", "hati-hati / bijaksana", "", R.drawable.art_work_clipboard, true),
            PictureOption("u109_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u109_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u109_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u109_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat membuat keputusan penting, kita harus berpikir dengan hati-hati.",
        targetHanzi = "做 重要 决定 时 我们 必须 谨慎 思考",
        targetPinyin = "Zuò zhòngyào juédìng shí wǒmen bìxū jǐnshèn sīkǎo",
        wordChips = listOf("做:Zuò", "重要:zhòngyào", "决定:juédìng", "时:shí", "我们:wǒmen", "必须:bìxū", "谨慎:jǐnshèn", "思考:sīkǎo"),
        correctAnswer = "做,重要,决定,时,我们,必须,谨慎,思考",
        audioToSpeak = "做重要决定时，我们必须谨慎思考。"
    ),

    Exercise(
        id = "u109_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p2_m1_1", "谨慎", "jǐnshèn", "hati-hati / bijak"),
            MatchPairItem("u109_s2_p2_m1_2", "品", "pǐn", "kualitas / menikmati"),
            MatchPairItem("u109_s2_p2_m1_3", "决定", "juédìng", "keputusan"),
            MatchPairItem("u109_s2_p2_m1_4", "品茶", "pǐnchá", "menikmati teh")
        )
    ),

    Exercise(
        id = "u109_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati / bijaksana",
        sentenceWithBlank = "谨慎 (________)",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        correctAnswer = "jinshen",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "e", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "谨慎"
    ),

    Exercise(
        id = "u109_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kakek senang duduk di halaman sambil menikmati teh.",
        targetHanzi = "周末 爷爷 喜欢 在 院子 里 慢慢 品 茶",
        targetPinyin = "Zhōumò yéye xǐhuan zài yuànzi lǐ mànmàn pǐn chá",
        wordChips = listOf("周末:Zhōumò", "爷爷:yéye", "喜欢:xǐhuan", "在:zài", "院子:yuànzi", "里:lǐ", "慢慢:mànmàn", "品:pǐn", "茶:chá"),
        correctAnswer = "周末,爷爷,喜欢,在,院子,里,慢慢,品,茶",
        illustrationRes = 0,
        audioToSpeak = "周末爷爷喜欢在院子里慢慢品茶。"
    ),

    Exercise(
        id = "u109_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 做事 非常 谨慎 几乎 从不 出错",
        targetPinyin = "Tā zuòshì fēicháng jǐnshèn jīhū cóngbù chūcuò",
        targetTranslation = "Ia sangat berhati-hati dalam bekerja dan hampir tidak pernah keliru.",
        correctAnswer = "Tā zuòshì fēicháng jǐnshèn jīhū cóngbù chūcuò\n他 做事 非常 谨慎 几乎 从不 出错",
        options = listOf(
            "Tā zuòshì fēicháng jǐnshèn jīhū cóngbù chūcuò\n他 做事 非常 谨慎 几乎 从不 出错",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "他做事非常谨慎，几乎从不出错。"
    ),

    Exercise(
        id = "u109_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品",
        targetPinyin = "pǐn",
        targetTranslation = "menikmati teh / mutu",
        correctAnswer = "menikmati teh / mutu",
        audioToSpeak = "品",
        pictureOptions = listOf(
            PictureOption("u109_s2_p2_o7_1", "menikmati teh / mutu", "", R.drawable.art_food_tea, true),
            PictureOption("u109_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u109_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u109_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u109_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualitas / menikmati",
        sentenceWithBlank = "品 (________)",
        targetHanzi = "品",
        targetPinyin = "pǐn",
        correctAnswer = "pin",
        keyboardKeys = listOf("p", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "品"
    ),

    Exercise(
        id = "u109_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerajinan tangan berkualitas tinggi ini sangat disukai wisatawan.",
        targetHanzi = "这 种 工艺 品 质量 优良 很 受 欢迎",
        targetPinyin = "Zhè zhǒng gōngyì pǐn zhìliàng yōuliáng hěn shòu huānyíng",
        wordChips = listOf("这:Zhè", "种:zhǒng", "工艺:gōngyì", "品:pǐn", "质量:zhìliàng", "优良:yōuliáng", "很:hěn", "受:shòu", "欢迎:huānyíng"),
        correctAnswer = "这,种,工艺,品,质量,优良,很,受,欢迎",
        audioToSpeak = "这种工艺品质量优良，很受欢迎。"
    ),

    Exercise(
        id = "u109_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s2_p2_m2_1", "敢于", "gǎnyú", "berani untuk"),
            MatchPairItem("u109_s2_p2_m2_2", "个性", "gèxìng", "kepribadian"),
            MatchPairItem("u109_s2_p2_m2_3", "谨慎", "jǐnshèn", "hati-hati"),
            MatchPairItem("u109_s2_p2_m2_4", "品", "pǐn", "mutu / cicip")
        )
    )
)
