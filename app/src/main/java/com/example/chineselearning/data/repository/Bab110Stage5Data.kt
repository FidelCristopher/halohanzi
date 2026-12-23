package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 110 (NEW HSK 5) - STAGE 5: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage5Part1Exercises = listOf(
    Exercise(
        id = "u110_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删",
        targetPinyin = "shān",
        targetTranslation = "menghapus berkas",
        correctAnswer = "menghapus berkas",
        audioToSpeak = "删",
        pictureOptions = listOf(
            PictureOption("u110_s5_p1_o1_1", "menghapus berkas", "", R.drawable.art_digi_internet, true),
            PictureOption("u110_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u110_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u110_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u110_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tanpa sengaja menghapus foto lama itu dari ponsel.",
        targetHanzi = "我 不 小心 把 那 张 旧 照片 删 了",
        targetPinyin = "Wǒ bù xiǎoxīn bǎ nà zhāng jiù zhàopiàn shān le",
        wordChips = listOf("我:Wǒ", "不:bù", "小心:xiǎoxīn", "把:bǎ", "那:nà", "张:zhāng", "旧:jiù", "照片:zhàopiàn", "删:shān", "了:le"),
        correctAnswer = "我,不,小心,把,那,张,旧,照片,删,了",
        audioToSpeak = "我不小心把那张旧照片删了。"
    ),

    Exercise(
        id = "u110_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p1_m1_1", "删", "shān", "menghapus"),
            MatchPairItem("u110_s5_p1_m1_2", "同一", "tóngyī", "sama / satu kesatuan"),
            MatchPairItem("u110_s5_p1_m1_3", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u110_s5_p1_m1_4", "目标", "mùbiāo", "tujuan / target")
        )
    ),

    Exercise(
        id = "u110_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghapus",
        sentenceWithBlank = "删 (________)",
        targetHanzi = "删",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "删"
    ),

    Exercise(
        id = "u110_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berdua ternyata berasal dari universitas yang sama.",
        targetHanzi = "我们 俩 原来 毕业 于 同一 所 大学",
        targetPinyin = "Wǒmen liǎ yuánlái bìyè yú tóngyī suǒ dàxué",
        wordChips = listOf("我们:Wǒmen", "俩:liǎ", "原来:yuánlái", "毕业:bìyè", "于:yú", "同一:tóngyī", "所:suǒ", "大学:dàxué"),
        correctAnswer = "我们,俩,原来,毕业,于,同一,所,大学",
        illustrationRes = 0,
        audioToSpeak = "我们俩原来毕业于同一所大学。"
    ),

    Exercise(
        id = "u110_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全 队 成员 为了 同一 目标 共同 努力",
        targetPinyin = "Quán duì chéngyuán wèile tóngyī mùbiāo gòngtóng nǔlì",
        targetTranslation = "Seluruh tim bekerja keras demi mewujudkan tujuan yang sama.",
        correctAnswer = "Quán duì chéngyuán wèile tóngyī mùbiāo gòngtóng nǔlì\n全 队 成员 为了 同一 目标 共同 努力",
        options = listOf(
            "Quán duì chéngyuán wèile tóngyī mùbiāo gòngtóng nǔlì\n全 队 成员 为了 同一 目标 共同 努力",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "全队成员为了同一目标共同努力。"
    ),

    Exercise(
        id = "u110_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        targetTranslation = "sama / satu tim",
        correctAnswer = "sama / satu tim",
        audioToSpeak = "同一",
        pictureOptions = listOf(
            PictureOption("u110_s5_p1_o7_1", "sama / satu tim", "", R.drawable.art_edu_classroom, true),
            PictureOption("u110_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u110_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u110_s5_p1_o7_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u110_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama / identik",
        sentenceWithBlank = "同一 (________)",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "同一"
    ),

    Exercise(
        id = "u110_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hapus kalimat yang berulang di dalam naskah ini.",
        targetHanzi = "请 把 文章 里 重复 的 句子 删 掉",
        targetPinyin = "Qǐng bǎ wénzhāng lǐ chóngfù de jùzi shān diào",
        wordChips = listOf("请:Qǐng", "把:bǎ", "文章:wénzhāng", "里:lǐ", "重复:chóngfù", "的:de", "句子:jùzi", "删:shān", "掉:diào"),
        correctAnswer = "请,把,文章,里,重复,的,句子,删,掉",
        audioToSpeak = "请把文章里重复的句子删掉。"
    ),

    Exercise(
        id = "u110_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p1_m2_1", "删掉", "shāndiào", "menghapus habis"),
            MatchPairItem("u110_s5_p1_m2_2", "同一", "tóngyī", "sama / serupa"),
            MatchPairItem("u110_s5_p1_m2_3", "毕业", "bìyè", "lulus kuliah"),
            MatchPairItem("u110_s5_p1_m2_4", "重复", "chóngfù", "berulang")
        )
    )
)

val bab110Stage5Part2Exercises = listOf(
    Exercise(
        id = "u110_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围",
        targetPinyin = "wéi",
        targetTranslation = "duduk melingkar",
        correctAnswer = "duduk melingkar",
        audioToSpeak = "围",
        pictureOptions = listOf(
            PictureOption("u110_s5_p2_o1_1", "duduk melingkar", "", R.drawable.art_fam_table, true),
            PictureOption("u110_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u110_s5_p2_o1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u110_s5_p2_o1_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u110_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh keluarga duduk melingkar di meja menikmati makan malam.",
        targetHanzi = "全家人 围 坐 在 桌 旁 吃 团圆饭",
        targetPinyin = "Quánjiārén wéi zuò zài zhuō páng chī tuányuánfàn",
        wordChips = listOf("全家人:Quánjiārén", "围:wéi", "坐:zuò", "在:zài", "桌:zhuō", "旁:páng", "吃:chī", "团圆饭:tuányuánfàn"),
        correctAnswer = "全家人,围,坐,在,桌,旁,吃,团圆饭",
        audioToSpeak = "全家人围坐在桌旁吃团圆饭。"
    ),

    Exercise(
        id = "u110_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p2_m1_1", "围", "wéi", "mengelilingi / melingkar"),
            MatchPairItem("u110_s5_p2_m1_2", "有助于", "yǒuzhùyú", "bermanfaat bagi"),
            MatchPairItem("u110_s5_p2_m1_3", "阅读", "yuèdú", "membaca"),
            MatchPairItem("u110_s5_p2_m1_4", "团圆饭", "tuányuánfàn", "makan reuni")
        )
    ),

    Exercise(
        id = "u110_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelilingi",
        sentenceWithBlank = "围 (________)",
        targetHanzi = "围",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "围"
    ),

    Exercise(
        id = "u110_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sering membaca buku bermanfaat untuk memperluas wawasan kita.",
        targetHanzi = "多 读书 有助于 开阔 我们 的 视野",
        targetPinyin = "Duō dúshū yǒuzhùyú kāikuò wǒmen de shìyě",
        wordChips = listOf("多:Duō", "读书:dúshū", "有助于:yǒuzhùyú", "开阔:kāikuò", "我们:wǒmen", "的:de", "视野:shìyě"),
        correctAnswer = "多,读书,有助于,开阔,我们,的,视野",
        illustrationRes = 0,
        audioToSpeak = "多读书有助于开阔我们的视野。"
    ),

    Exercise(
        id = "u110_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭后 散步 非常 有助于 身体 健康",
        targetPinyin = "Fànhòu sànbù fēicháng yǒuzhùyú shēntǐ jiànkāng",
        targetTranslation = "Berjalan santai usai makan sangat bermanfaat bagi kesehatan tubuh.",
        correctAnswer = "Fànhòu sànbù fēicháng yǒuzhùyú shēntǐ jiànkāng\n饭后 散步 非常 有助于 身体 健康",
        options = listOf(
            "Fànhòu sànbù fēicháng yǒuzhùyú shēntǐ jiànkāng\n饭后 散步 非常 有助于 身体 健康",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "饭后散步非常有助于身体健康。"
    ),

    Exercise(
        id = "u110_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有助于",
        targetPinyin = "yǒuzhùyú",
        targetTranslation = "bermanfaat bagi",
        correctAnswer = "bermanfaat bagi",
        audioToSpeak = "有助于",
        pictureOptions = listOf(
            PictureOption("u110_s5_p2_o7_1", "bermanfaat bagi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u110_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u110_s5_p2_o7_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u110_s5_p2_o7_4", "menghormat", "", R.drawable.art_etq_bow, false)
        )
    ),

    Exercise(
        id = "u110_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermanfaat bagi",
        sentenceWithBlank = "有助于 (________)",
        targetHanzi = "有助于",
        targetPinyin = "yǒuzhùyú",
        correctAnswer = "youzhuyu",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "有助于"
    ),

    Exercise(
        id = "u110_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi yang jujur membantu menyelesaikan kesalahpahaman.",
        targetHanzi = "坦诚 沟通 有助于 及时 化解 误会",
        targetPinyin = "Tǎnchéng gōutōng yǒuzhùyú jíshí huàjiě wùhuì",
        wordChips = listOf("坦诚:Tǎnchéng", "沟通:gōutōng", "有助于:yǒuzhùyú", "及时:jíshí", "化解:huàjiě", "误会:wùhuì"),
        correctAnswer = "坦诚,沟通,有助于,及时,化解,误会",
        audioToSpeak = "坦诚沟通有助于及时化解误会。"
    ),

    Exercise(
        id = "u110_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p2_m2_1", "删", "shān", "menghapus"),
            MatchPairItem("u110_s5_p2_m2_2", "同一", "tóngyī", "sama"),
            MatchPairItem("u110_s5_p2_m2_3", "围", "wéi", "melingkar"),
            MatchPairItem("u110_s5_p2_m2_4", "有助于", "yǒuzhùyú", "bermanfaat bagi")
        )
    )
)
