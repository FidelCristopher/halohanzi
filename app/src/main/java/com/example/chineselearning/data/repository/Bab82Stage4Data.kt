package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage4Part1Exercises = listOf(
    Exercise(
        id = "u82_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十字路口",
        targetPinyin = "shízìlùkǒu",
        targetTranslation = "persimpangan jalan",
        correctAnswer = "persimpangan jalan",
        audioToSpeak = "十字路口",
        pictureOptions = listOf(
            PictureOption("u82_s4_p1_opt1_1", "persimpangan jalan", "", R.drawable.art_pos_front, true),
            PictureOption("u82_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u82_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u82_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u82_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belok kiri di persimpangan jalan depan untuk sampai di rumah sakit.",
        targetHanzi = "在 前面 的 十字路口 左转 就 到 医院 。",
        targetPinyin = "Zài qiánmiàn de shízìlùkǒu zuǒzhuǎn jiù dào yīyuàn .",
        wordChips = listOf("在:Zài", "前面:qiánmiàn", "的:de", "十字路口:shízìlùkǒu", "左转:zuǒzhuǎn", "就:jiù", "到:dào", "医院:yīyuàn", "。:."),
        correctAnswer = "在,前面,的,十字路口,左转,就,到,医院,。",
        audioToSpeak = "在前面的十字路口左转就到医院。"
    ),

    Exercise(
        id = "u82_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p1_m3_1", "十字路口", "shízìlùkǒu", "persimpangan jalan"),
            MatchPairItem("u82_s4_p1_m3_2", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u82_s4_p1_m3_3", "红绿灯", "hónglǜdēng", "lampu lalu lintas"),
            MatchPairItem("u82_s4_p1_m3_4", "拐弯", "guǎiwān", "berbelok")
        )
    ),

    Exercise(
        id = "u82_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persimpangan jalan",
        sentenceWithBlank = "十字路口 (________)",
        targetHanzi = "十字路口",
        targetPinyin = "shízìlùkǒu",
        correctAnswer = "shizilukou",
        keyboardKeys = listOf("s", "h", "i", "z", "l", "u", "k", "o", "a", "e", "n", "g"),
        audioToSpeak = "十字路口"
    ),

    Exercise(
        id = "u82_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecepatan kereta cepat sangat tinggi dan stabil.",
        targetHanzi = "动车 的 运行 速度 非常 快 而且 平稳 。",
        targetPinyin = "Dòngchē de yùnxíng sùdù fēicháng kuài érqiě píngwěn .",
        wordChips = listOf("动车:Dòngchē", "的:de", "运行:yùnxíng", "速度:sùdù", "非常:fēicháng", "快:kuài", "而且:érqiě", "平稳:píngwěn", "。:."),
        correctAnswer = "动车,的,运行,速度,非常,快,而且,平稳,。",
        illustrationRes = 0,
        audioToSpeak = "动车的运行速度非常快而且平稳。"
    ),

    Exercise(
        id = "u82_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 十字路口 时 ， 一定 要 注意 红绿灯 。",
        targetPinyin = "Jīngguò shízìlùkǒu shí , yídìng yào zhùyì hónglǜdēng .",
        targetTranslation = "Saat melintasi persimpangan jalan, pastikan memperhatikan lampu lalu lintas.",
        correctAnswer = "Jīngguò shízìlùkǒu shí , yídìng yào zhùyì hónglǜdēng .\n经过 十字路口 时 ， 一定 要 注意 红绿灯 。",
        options = listOf(
            "Jīngguò shízìlùkǒu shí , yídìng yào zhùyì hónglǜdēng .\n经过 十字路口 时 ， 一定 要 注意 红绿灯 。",
            "Tā měitiān zǎoshang qīdiǎn qǐchuáng hē yì bēi niúnǎi .\n他 每天 早上 七点 起床 喝 一 杯 牛奶 。",
            "Wǒmen xuéxiào de yùndònghuì xià gè xīngqī kāishǐ .\n我们 学校 的 运动会 下 个 星期 开始 。"
        ),
        audioToSpeak = "经过十字路口时，一定要注意红绿灯。"
    ),

    Exercise(
        id = "u82_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "速度",
        targetPinyin = "sùdù",
        targetTranslation = "kecepatan",
        correctAnswer = "kecepatan",
        audioToSpeak = "速度",
        pictureOptions = listOf(
            PictureOption("u82_s4_p1_opt7_1", "kecepatan", "", R.drawable.art_sport_running, true),
            PictureOption("u82_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u82_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u82_s4_p1_opt7_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u82_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecepatan",
        sentenceWithBlank = "速度 (________)",
        targetHanzi = "速度",
        targetPinyin = "sùdù",
        correctAnswer = "sudu",
        keyboardKeys = listOf("s", "u", "d", "a", "e", "i", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "速度"
    ),

    Exercise(
        id = "u82_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi mobil di depan melaju terlalu cepat sehingga nyaris menabrak.",
        targetHanzi = "刚才 前面 那 辆 车 速度 太 快 了 。",
        targetPinyin = "Gāngcái qiánmiàn nà liàng chē sùdù tài kuài le .",
        wordChips = listOf("刚才:Gāngcái", "前面:qiánmiàn", "那:nà", "辆:liàng", "车:chē", "速度:sùdù", "太:tài", "快:kuài", "了:le", "。:."),
        correctAnswer = "刚才,前面,那,辆,车,速度,太,快,了,。",
        audioToSpeak = "刚才前面那辆车速度太快了。"
    ),

    Exercise(
        id = "u82_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p1_m10_1", "十字路口", "shízìlùkǒu", "perempatan jalan"),
            MatchPairItem("u82_s4_p1_m10_2", "速度", "sùdù", "laju / kecepatan"),
            MatchPairItem("u82_s4_p1_m10_3", "平稳", "píngwěn", "stabil / mulus"),
            MatchPairItem("u82_s4_p1_m10_4", "左转", "zuǒzhuǎn", "belok kiri")
        )
    )
)

val bab82Stage4Part2Exercises = listOf(
    Exercise(
        id = "u82_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停",
        targetPinyin = "tíng",
        targetTranslation = "berhenti",
        correctAnswer = "berhenti",
        audioToSpeak = "停",
        pictureOptions = listOf(
            PictureOption("u82_s4_p2_opt1_1", "berhenti", "", R.drawable.art_time_clock, true),
            PictureOption("u82_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u82_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u82_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u82_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat lampu merah menyala, semua kendaraan wajib berhenti.",
        targetHanzi = "红灯 亮 时 ， 所有 车辆 都 必须 停 下来 。",
        targetPinyin = "Hóngdēng liàng shí , suǒyǒu chēliàng dōu bìxū tíng xiàlái .",
        wordChips = listOf("红灯:Hóngdēng", "亮:liàng", "时:shí", "，:,", "所有:suǒyǒu", "车辆:chēliàng", "都:dōu", "必须:bìxū", "停:tíng", "下来:xiàlái", "。:."),
        correctAnswer = "红灯,亮,时,，,所有,车辆,都,必须,停,下来,。",
        audioToSpeak = "红灯亮时，所有车辆都必须停下来。"
    ),

    Exercise(
        id = "u82_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p2_m3_1", "停", "tíng", "berhenti"),
            MatchPairItem("u82_s4_p2_m3_2", "停车", "tíngchē", "memarkir mobil"),
            MatchPairItem("u82_s4_p2_m3_3", "红灯", "hóngdēng", "lampu merah"),
            MatchPairItem("u82_s4_p2_m3_4", "路边", "lùbiān", "pinggir jalan")
        )
    ),

    Exercise(
        id = "u82_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berhenti",
        sentenceWithBlank = "停 (________)",
        targetHanzi = "停",
        targetPinyin = "tíng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "停"
    ),

    Exercise(
        id = "u82_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggir jalan sini dilarang parkir, harap maju ke depan.",
        targetHanzi = "这里 路边 禁止 停车 ， 请 往前 开 。",
        targetPinyin = "Zhèlǐ lùbiān jìnzhǐ tíngchē , qǐng wǎngqián kāi .",
        wordChips = listOf("这里:Zhèlǐ", "路边:lùbiān", "禁止:jìnzhǐ", "停车:tíngchē", "，:,", "请:qǐng", "往前:wǎngqián", "开:kāi", "。:."),
        correctAnswer = "这里,路边,禁止,停车,，,请,往前,开,。",
        illustrationRes = 0,
        audioToSpeak = "这里路边禁止停车，请往前开。"
    ),

    Exercise(
        id = "u82_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 的 大雨 终于 停 了 ， 我们 可以 出发 了 。",
        targetPinyin = "Wàimiàn de dàyǔ zhōngyú tíng le , wǒmen kěyǐ chūfā le .",
        targetTranslation = "Hujan deras di luar akhirnya berhenti, kita sudah bisa berangkat.",
        correctAnswer = "Wàimiàn de dàyǔ zhōngyú tíng le , wǒmen kěyǐ chūfā le .\n外面 的 大雨 终于 停 了 ， 我们 可以 出发 了 。",
        options = listOf(
            "Wàimiàn de dàyǔ zhōngyú tíng le , wǒmen kěyǐ chūfā le .\n外面 的 大雨 终于 停 了 ， 我们 可以 出发 了 。",
            "Jīntiān zǎoshang lǎoshī gěi dàjiā fā le xīn kèběn .\n今天 早上 老师 给 大家 发 了 新 课本 。",
            "Zhè gè shāngchǎng de dōngtiān dàyī zhèngzài dǎzhé .\n这 个 商场 的 冬天 大衣 正在 打折 。"
        ),
        audioToSpeak = "外面的大雨终于停了，我们可以出发了。"
    ),

    Exercise(
        id = "u82_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停车",
        targetPinyin = "tíngchē",
        targetTranslation = "memarkir mobil",
        correctAnswer = "memarkir mobil",
        audioToSpeak = "停车",
        pictureOptions = listOf(
            PictureOption("u82_s4_p2_opt7_1", "memarkir mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u82_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u82_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u82_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memarkir kendaraan",
        sentenceWithBlank = "停车 (________)",
        targetHanzi = "停车",
        targetPinyin = "tíngchē",
        correctAnswer = "tingche",
        keyboardKeys = listOf("t", "i", "n", "g", "c", "h", "e", "a", "o", "u", "b", "d"),
        audioToSpeak = "停车"
    ),

    Exercise(
        id = "u82_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong hentikan mobil di depan pintu masuk hotel.",
        targetHanzi = "麻烦 师傅 在 酒店 门口 停车 。",
        targetPinyin = "Máfan shīfu zài jiǔdiàn ménkǒu tíngchē .",
        wordChips = listOf("麻烦:Máfan", "师傅:shīfu", "在:zài", "酒店:jiǔdiàn", "门口:ménkǒu", "停车:tíngchē", "。:."),
        correctAnswer = "麻烦,师傅,在,酒店,门口,停车,。",
        audioToSpeak = "麻烦师傅在酒店门口停车。"
    ),

    Exercise(
        id = "u82_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s4_p2_m10_1", "停", "tíng", "berhenti"),
            MatchPairItem("u82_s4_p2_m10_2", "停车", "tíngchē", "parkir mobil"),
            MatchPairItem("u82_s4_p2_m10_3", "师傅", "shīfu", "pak sopir"),
            MatchPairItem("u82_s4_p2_m10_4", "终于", "zhōngyú", "akhirnya")
        )
    )
)
