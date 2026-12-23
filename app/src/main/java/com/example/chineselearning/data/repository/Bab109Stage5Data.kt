package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 109 (NEW HSK 5) - STAGE 5: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage5Part1Exercises = listOf(
    Exercise(
        id = "u109_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        targetTranslation = "sekali pakai",
        correctAnswer = "sekali pakai",
        audioToSpeak = "一次性",
        pictureOptions = listOf(
            PictureOption("u109_s5_p1_o1_1", "sekali pakai", "", R.drawable.art_food_cup, true),
            PictureOption("u109_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u109_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u109_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u109_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi lingkungan, kurangi penggunaan gelas plastik sekali pakai.",
        targetHanzi = "为了 环保 请 少 用 一次性 塑料杯",
        targetPinyin = "Wèile huánbǎo qǐng shǎo yòng yícìxìng sùliàobēi",
        wordChips = listOf("为了:Wèile", "环保:huánbǎo", "请:qǐng", "少:shǎo", "用:yòng", "一次性:yícìxìng", "塑料杯:sùliàobēi"),
        correctAnswer = "为了,环保,请,少,用,一次性,塑料杯",
        audioToSpeak = "为了环保，请少用一次性塑料杯。"
    ),

    Exercise(
        id = "u109_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p1_m1_1", "一次性", "yícìxìng", "sekali pakai"),
            MatchPairItem("u109_s5_p1_m1_2", "勇气", "yǒngqì", "keberanian"),
            MatchPairItem("u109_s5_p1_m1_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u109_s5_p1_m1_4", "克服", "kèfú", "mengatasi")
        )
    ),

    Exercise(
        id = "u109_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekali pakai",
        sentenceWithBlank = "一次性 (________)",
        targetHanzi = "一次性",
        targetPinyin = "yícìxìng",
        correctAnswer = "yicixing",
        keyboardKeys = listOf("y", "i", "c", "x", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "一次性"
    ),

    Exercise(
        id = "u109_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia mengumpulkan keberanian untuk tampil berpidato di depan panggung.",
        targetHanzi = "他 鼓起 勇气 走 上 舞台 演讲",
        targetPinyin = "Tā gǔqǐ yǒngqì zǒu shàng wǔtái yǎnjiǎng",
        wordChips = listOf("他:Tā", "鼓起:gǔqǐ", "勇气:yǒngqì", "走:zǒu", "上:shàng", "舞台:wǔtái", "演讲:yǎnjiǎng"),
        correctAnswer = "他,鼓起,勇气,走,上,舞台,演讲",
        illustrationRes = 0,
        audioToSpeak = "他鼓起勇气走上舞台演讲。"
    ),

    Exercise(
        id = "u109_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 的 鼓励 给 了 我 前进 的 勇气",
        targetPinyin = "Péngyou de gǔlì gěi le wǒ qiánjìn de yǒngqì",
        targetTranslation = "Dukungan teman memberi saya keberanian untuk terus maju.",
        correctAnswer = "Péngyou de gǔlì gěi le wǒ qiánjìn de yǒngqì\n朋友 的 鼓励 给 了 我 前进 的 勇气",
        options = listOf(
            "Péngyou de gǔlì gěi le wǒ qiánjìn de yǒngqì\n朋友 的 鼓励 给 了 我 前进 的 勇气",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "朋友的鼓励给了我前进的勇气。"
    ),

    Exercise(
        id = "u109_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇气",
        targetPinyin = "yǒngqì",
        targetTranslation = "keberanian",
        correctAnswer = "keberanian",
        audioToSpeak = "勇气",
        pictureOptions = listOf(
            PictureOption("u109_s5_p1_o7_1", "keberanian", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u109_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u109_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u109_s5_p1_o7_4", "ruang kelas", "", R.drawable.art_edu_classroom, false)
        )
    ),

    Exercise(
        id = "u109_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keberanian",
        sentenceWithBlank = "勇气 (________)",
        targetHanzi = "勇气",
        targetPinyin = "yǒngqì",
        correctAnswer = "yongqi",
        keyboardKeys = listOf("y", "o", "n", "g", "q", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "勇气"
    ),

    Exercise(
        id = "u109_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami membayar seluruh biaya perjalanan sekaligus dalam satu kali.",
        targetHanzi = "我们 一次性 付清 了 全部 旅游 费用",
        targetPinyin = "Wǒmen yícìxìng fùqīng le quánbù lǚyóu fèiyòng",
        wordChips = listOf("我们:Wǒmen", "一次性:yícìxìng", "付清:fùqīng", "了:le", "全部:quánbù", "旅游:lǚyóu", "费用:fèiyòng"),
        correctAnswer = "我们,一次性,付清,了,全部,旅游,费用",
        audioToSpeak = "我们一次性付清了全部旅游费用。"
    ),

    Exercise(
        id = "u109_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p1_m2_1", "一次性", "yícìxìng", "sekali pakai / sekaligus"),
            MatchPairItem("u109_s5_p1_m2_2", "勇气", "yǒngqì", "keberanian"),
            MatchPairItem("u109_s5_p1_m2_3", "鼓励", "gǔlì", "dorongan semangat"),
            MatchPairItem("u109_s5_p1_m2_4", "演讲", "yǎnjiǎng", "pidato")
        )
    )
)

val bab109Stage5Part2Exercises = listOf(
    Exercise(
        id = "u109_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        targetTranslation = "tulus / ikhlas",
        correctAnswer = "tulus / ikhlas",
        audioToSpeak = "真诚",
        pictureOptions = listOf(
            PictureOption("u109_s5_p2_o1_1", "tulus / ikhlas", "", R.drawable.art_rel_couple, true),
            PictureOption("u109_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u109_s5_p2_o1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u109_s5_p2_o1_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u109_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikap tulus dalam bergaul akan memenangkan kepercayaan banyak orang.",
        targetHanzi = "真诚 待人 能够 赢得 大家 的 信任",
        targetPinyin = "Zhēnchéng dàirén nénggòu yíngdé dàjiā de xìnrèn",
        wordChips = listOf("真诚:Zhēnchéng", "待人:dàirén", "能够:nénggòu", "赢得:yíngdé", "大家:dàjiā", "的:de", "信任:xìnrèn"),
        correctAnswer = "真诚,待人,能够,赢得,大家,的,信任",
        audioToSpeak = "真诚待人能够赢得大家的信任。"
    ),

    Exercise(
        id = "u109_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p2_m1_1", "真诚", "zhēnchéng", "tulus / ikhlas"),
            MatchPairItem("u109_s5_p2_m1_2", "真实", "zhēnshí", "nyata / sejati"),
            MatchPairItem("u109_s5_p2_m1_3", "信任", "xìnrèn", "kepercayaan"),
            MatchPairItem("u109_s5_p2_m1_4", "故事", "gùshi", "kisah / cerita")
        )
    ),

    Exercise(
        id = "u109_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tulus / ikhlas",
        sentenceWithBlank = "真诚 (________)",
        targetHanzi = "真诚",
        targetPinyin = "zhēnchéng",
        correctAnswer = "zhencheng",
        keyboardKeys = listOf("z", "h", "e", "n", "c", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "真诚"
    ),

    Exercise(
        id = "u109_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film inspiratif ini diadaptasi dari sebuah kisah nyata.",
        targetHanzi = "这部 励志 电影 改编 自 一个 真实 故事",
        targetPinyin = "Zhèbù lìzhì diànyǐng gǎibiān zì yíge zhēnshí gùshi",
        wordChips = listOf("这部:Zhèbù", "励志:lìzhì", "电影:diànyǐng", "改编:gǎibiān", "自:zì", "一个:yíge", "真实:zhēnshí", "故事:gùshi"),
        correctAnswer = "这部,励志,电影,改编,自,一个,真实,故事",
        illustrationRes = 0,
        audioToSpeak = "这部励志电影改编自一个真实故事。"
    ),

    Exercise(
        id = "u109_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 向 我们 说出 你 内心 真实 的 想法",
        targetPinyin = "Qǐng xiàng wǒmen shuōchū nǐ nèixīn zhēnshí de xiǎngfǎ",
        targetTranslation = "Tolong ceritakan perasaanmu yang sesungguhnya kepada kami.",
        correctAnswer = "Qǐng xiàng wǒmen shuōchū nǐ nèixīn zhēnshí de xiǎngfǎ\n请 向 我们 说出 你 内心 真实 的 想法",
        options = listOf(
            "Qǐng xiàng wǒmen shuōchū nǐ nèixīn zhēnshí de xiǎngfǎ\n请 向 我们 说出 你 内心 真实 的 想法",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "请向我们说出你内心真实的想法。"
    ),

    Exercise(
        id = "u109_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真实",
        targetPinyin = "zhēnshí",
        targetTranslation = "nyata / sejati",
        correctAnswer = "nyata / sejati",
        audioToSpeak = "真实",
        pictureOptions = listOf(
            PictureOption("u109_s5_p2_o7_1", "nyata / sejati", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u109_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u109_s5_p2_o7_3", "piala lomba", "", R.drawable.art_eval_trophy, false),
            PictureOption("u109_s5_p2_o7_4", "istirahat", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u109_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyata / sejati",
        sentenceWithBlank = "真实 (________)",
        targetHanzi = "真实",
        targetPinyin = "zhēnshí",
        correctAnswer = "zhenshi",
        keyboardKeys = listOf("z", "h", "e", "n", "s", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "真实"
    ),

    Exercise(
        id = "u109_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mengucapkan terima kasih yang tulus atas bimbingan guru.",
        targetHanzi = "我们 真诚 地 感谢 老师 的 悉心 指导",
        targetPinyin = "Wǒmen zhēnchéng de gǎnxiè lǎoshī de xīxīn zhǐdǎo",
        wordChips = listOf("我们:Wǒmen", "真诚:zhēnchéng", "地:de", "感谢:gǎnxiè", "老师:lǎoshī", "的:de", "悉心:xīxīn", "指导:zhǐdǎo"),
        correctAnswer = "我们,真诚,地,感谢,老师,的,悉心,指导",
        audioToSpeak = "我们真诚地感谢老师的悉心指导。"
    ),

    Exercise(
        id = "u109_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s5_p2_m2_1", "一次性", "yícìxìng", "sekali pakai"),
            MatchPairItem("u109_s5_p2_m2_2", "勇气", "yǒngqì", "keberanian"),
            MatchPairItem("u109_s5_p2_m2_3", "真诚", "zhēnchéng", "tulus ikhlas"),
            MatchPairItem("u109_s5_p2_m2_4", "真实", "zhēnshí", "nyata sejati")
        )
    )
)
