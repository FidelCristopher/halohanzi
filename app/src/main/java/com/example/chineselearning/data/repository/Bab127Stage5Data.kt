package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 127 (New HSK 5) — Stage 5: 移动, 主动, 抓, 姿势
val bab127Stage5Part1Exercises = listOf(
    Exercise(
        id = "u127_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        targetTranslation = "bergerak / berpindah",
        correctAnswer = "bergerak / berpindah",
        audioToSpeak = "移动",
        pictureOptions = listOf(
            PictureOption("u127_s5_p1_q1_o_1", "bergerak / berpindah", "", R.drawable.art_trans_go, true),
            PictureOption("u127_s5_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u127_s5_p1_q1_o_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u127_s5_p1_q1_o_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u127_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主动",
        targetPinyin = "zhǔdòng",
        targetTranslation = "proaktif / berinisiatif",
        correctAnswer = "proaktif / berinisiatif",
        audioToSpeak = "主动",
        pictureOptions = listOf(
            PictureOption("u127_s5_p1_q2_o_1", "proaktif / berinisiatif", "", R.drawable.art_person_murid, true),
            PictureOption("u127_s5_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u127_s5_p1_q2_o_3", "sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u127_s5_p1_q2_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u127_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s5_p1_q3_1", "移动", "yídòng", "bergerak / berpindah"),
            MatchPairItem("u127_s5_p1_q3_2", "主动", "zhǔdòng", "proaktif / berinisiatif"),
            MatchPairItem("u127_s5_p1_q3_3", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u127_s5_p1_q3_4", "帮助", "bāngzhù", "membantu")
        )
    ),

    Exercise(
        id = "u127_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergerak / berpindah",
        sentenceWithBlank = "移动 (________)",
        targetHanzi = "移动",
        targetPinyin = "yídòng",
        correctAnswer = "yidong",
        keyboardKeys = listOf("y", "i", "d", "o", "n", "g", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "移动"
    ),

    Exercise(
        id = "u127_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proaktif / berinisiatif",
        sentenceWithBlank = "主动 (________)",
        targetHanzi = "主动",
        targetPinyin = "zhǔdòng",
        correctAnswer = "zhudong",
        keyboardKeys = listOf("z", "h", "u", "d", "o", "n", "g", "a", "e", "i", "b", "j"),
        audioToSpeak = "主动"
    ),

    Exercise(
        id = "u127_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蓝天 上 的 白云 正 随着 微风 缓慢 地 向 东 移动",
        targetPinyin = "Lántiān shang de báiyún zhèng suízhe wēifēng huǎnmàn de xiàng dōng yídòng",
        targetTranslation = "Awan putih di langit biru sedang bergerak perlahan ke timur mengikuti angin sepoi.",
        options = listOf(
            "Awan putih di langit biru sedang bergerak perlahan ke timur mengikuti angin sepoi.",
            "Perahu nelayan di teluk kecil sedang bersandar tenang di dermaga kayu.",
            "Burung bangau di tepi danau sedang mencari makan di antara alang-alang.",
            "Pelangi tujuh warna di langit barat muncul cerah seusai hujan sore."
        ),
        correctAnswer = "Awan putih di langit biru sedang bergerak perlahan ke timur mengikuti angin sepoi.",
        audioToSpeak = "蓝天上的白云正随着微风缓慢地向东移动。"
    ),

    Exercise(
        id = "u127_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 同事 非常 热情 总是 主动 承担 团队 里 的 任务",
        targetPinyin = "Xīn tóngshì fēicháng rèqíng zǒngshì zhǔdòng chéngdān tuánduì lǐ de rènwu",
        targetTranslation = "Rekan kerja baru sangat antusias, selalu berinisiatif mengambil tugas dalam tim.",
        options = listOf(
            "Rekan kerja baru sangat antusias, selalu berinisiatif mengambil tugas dalam tim.",
            "Kepala sekolah sangat ramah, selalu menyapa para siswa di gerbang pagi.",
            "Pelatih renang sangat sabar, selalu memperbaiki teknik pernapasan pemula.",
            "Tetangga sebelah sangat peduli, selalu membantu menyiram tanaman saat kami pergi."
        ),
        correctAnswer = "Rekan kerja baru sangat antusias, selalu berinisiatif mengambil tugas dalam tim.",
        audioToSpeak = "新同事非常热情总是主动承担团队里的任务。"
    ),

    Exercise(
        id = "u127_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 不明白 的 知识点 应该 主动 向 老师 请教",
        targetPinyin = "Yùdào bùmíngbai de zhīshidiǎn yīnggāi zhǔdòng xiàng lǎoshī qǐngjiào",
        targetTranslation = "Saat menemui materi yang belum dipahami, hendaknya proaktif bertanya kepada guru.",
        sentenceWithBlank = "Saat menemui materi yang belum dipahami, hendaknya ________ bertanya kepada guru.",
        options = listOf("proaktif", "terjatuh", "miring", "dangkal"),
        correctAnswer = "proaktif",
        audioToSpeak = "遇到不明白的知识点应该主动向老师请教。"
    ),

    Exercise(
        id = "u127_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembayaran seluler membuat transaksi belanja sehari-hari makin cepat.",
        targetHanzi = "移动 支付 让 购物 更 便捷",
        targetPinyin = "Yídòng zhīfù ràng gòuwù gèng biànjié",
        wordChips = listOf("移动:Yídòng", "支付:zhīfù", "让:ràng", "购物:gòuwù", "更:gèng", "便捷:biànjié"),
        correctAnswer = "移动,支付,让,购物,更,便捷",
        illustrationRes = 0,
        audioToSpeak = "移动支付让购物更便捷。"
    ),

    Exercise(
        id = "u127_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia selalu berinisiatif membantu teman yang sedang kesulitan.",
        targetHanzi = "她 总是 主动 帮助 身边 的 人",
        targetPinyin = "Tā zǒngshì zhǔdòng bāngzhù shēnbiān de rén",
        wordChips = listOf("她:Tā", "总是:zǒngshì", "主动:zhǔdòng", "帮助:bāngzhù", "身边:shēnbiān", "的:de", "人:rén"),
        correctAnswer = "她,总是,主动,帮助,身边,的,人",
        audioToSpeak = "她总是主动帮助身边的人。"
    )
)

val bab127Stage5Part2Exercises = listOf(
    Exercise(
        id = "u127_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓",
        targetPinyin = "zhuā",
        targetTranslation = "menangkap / memegang erat",
        correctAnswer = "menangkap / memegang erat",
        audioToSpeak = "抓",
        pictureOptions = listOf(
            PictureOption("u127_s5_p2_q1_o_1", "menangkap / memegang erat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u127_s5_p2_q1_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u127_s5_p2_q1_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u127_s5_p2_q1_o_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u127_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姿势",
        targetPinyin = "zīshì",
        targetTranslation = "postur / sikap tubuh",
        correctAnswer = "postur / sikap tubuh",
        audioToSpeak = "姿势",
        pictureOptions = listOf(
            PictureOption("u127_s5_p2_q2_o_1", "postur / sikap tubuh", "", R.drawable.art_body_height, true),
            PictureOption("u127_s5_p2_q2_o_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u127_s5_p2_q2_o_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u127_s5_p2_q2_o_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u127_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s5_p2_q3_1", "抓", "zhuā", "menangkap / meraih"),
            MatchPairItem("u127_s5_p2_q3_2", "姿势", "zīshì", "postur / sikap tubuh"),
            MatchPairItem("u127_s5_p2_q3_3", "机遇", "jīyù", "peluang"),
            MatchPairItem("u127_s5_p2_q3_4", "标准", "biāozhǔn", "standar / benar")
        )
    ),

    Exercise(
        id = "u127_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangkap / memegang erat",
        sentenceWithBlank = "抓 (________)",
        targetHanzi = "抓",
        targetPinyin = "zhuā",
        correctAnswer = "zhua",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "抓"
    ),

    Exercise(
        id = "u127_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "postur / sikap tubuh",
        sentenceWithBlank = "姿势 (________)",
        targetHanzi = "姿势",
        targetPinyin = "zīshì",
        correctAnswer = "zishi",
        keyboardKeys = listOf("z", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "姿势"
    ),

    Exercise(
        id = "u127_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 公交车 站立 时 请 一定 抓 紧 头顶 的 扶手",
        targetPinyin = "Zuò gōngjiāochē zhànlì shí qǐng yídìng zhuā jǐn tóudǐng de fúshǒu",
        targetTranslation = "Saat berdiri di dalam bus umum, harap pegang erat pegangan di atas kepala.",
        options = listOf(
            "Saat berdiri di dalam bus umum, harap pegang erat pegangan di atas kepala.",
            "Saat duduk di ruang tunggu bandara, harap perhatikan pengumuman gerbang naik.",
            "Saat berjalan di trotoar malam hari, harap tetap waspada terhadap sekitar.",
            "Saat bersepeda di jalan raya, harap selalu memakai helm pelindung kepala."
        ),
        correctAnswer = "Saat berdiri di dalam bus umum, harap pegang erat pegangan di atas kepala.",
        audioToSpeak = "坐公交车站立时请一定抓紧头顶的扶手。"
    ),

    Exercise(
        id = "u127_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正确 的 跑步 姿势 既 能 提升 速度 又 能 保护 膝盖",
        targetPinyin = "Zhèngquè de pǎobù zīshì jì néng tíshēng sùdù yòu néng bǎohù xīgài",
        targetTranslation = "Postur berlari yang benar dapat meningkatkan kecepatan sekaligus melindungi lutut.",
        options = listOf(
            "Postur berlari yang benar dapat meningkatkan kecepatan sekaligus melindungi lutut.",
            "Pola tidur malam yang teratur dapat meningkatkan daya ingat sekaligus fokus.",
            "Pencahayaan meja yang lembut dapat mengurangi kelelahan mata saat membaca.",
            "Pemanasan sendi selama sepuluh menit dapat menyiapkan otot sebelum berenang."
        ),
        correctAnswer = "Postur berlari yang benar dapat meningkatkan kecepatan sekaligus melindungi lutut.",
        audioToSpeak = "正确的跑步姿势既能提升速度又能保护膝盖。"
    ),

    Exercise(
        id = "u127_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "写字 时 保持 正确 的 握笔 姿势 和 坐姿 很 重要",
        targetPinyin = "Xiězì shí bǎochí zhèngquè de wòbǐ zīshì hé zuòzī hěn zhòngyào",
        targetTranslation = "Saat menulis, menjaga postur memegang pena dan posisi duduk yang benar sangat penting.",
        sentenceWithBlank = "Saat menulis, menjaga ________ memegang pena dan posisi duduk yang benar sangat penting.",
        options = listOf("postur", "tikungan", "kelompok", "lompat jauh"),
        correctAnswer = "postur",
        audioToSpeak = "写字时保持正确的握笔姿势和坐姿很重要。"
    ),

    Exercise(
        id = "u127_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus sigap meraih setiap peluang berharga untuk berkembang.",
        targetHanzi = "我们 要 抓 住 宝贵 的 机遇",
        targetPinyin = "Wǒmen yào zhuā zhù bǎoguì de jīyù",
        wordChips = listOf("我们:Wǒmen", "要:yào", "抓:zhuā", "住:zhù", "宝贵:bǎoguì", "的:de", "机遇:jīyù"),
        correctAnswer = "我们,要,抓,住,宝贵,的,机遇",
        illustrationRes = 0,
        audioToSpeak = "我们要抓住宝贵的机遇。"
    ),

    Exercise(
        id = "u127_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih memperbaiki postur renang saya agar gerakan lebih ringan.",
        targetHanzi = "教练 纠正 了 我 的 游泳 姿势",
        targetPinyin = "Jiàoliàn jiūzhèng le wǒ de yóuyǒng zīshì",
        wordChips = listOf("教练:Jiàoliàn", "纠正:jiūzhèng", "了:le", "我:wǒ", "的:de", "游泳:yóuyǒng", "姿势:zīshì"),
        correctAnswer = "教练,纠正,了,我,的,游泳,姿势",
        audioToSpeak = "教练纠正了我的游泳姿势。"
    )
)
