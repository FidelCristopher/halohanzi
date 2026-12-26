package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 131 (New HSK 5) — Stage 2: 紧密, 精神, 静, 开放
val bab131Stage2Part1Exercises = listOf(
    Exercise(
        id = "u131_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧密",
        targetPinyin = "jǐnmì",
        targetTranslation = "erat / rapat",
        correctAnswer = "erat / rapat",
        audioToSpeak = "紧密",
        pictureOptions = listOf(
            PictureOption("u131_s2_p1_q1_o_1", "erat / rapat", "", R.drawable.art_two_friends, true),
            PictureOption("u131_s2_p1_q1_o_2", "satu orang", "", R.drawable.art_person_single, false),
            PictureOption("u131_s2_p1_q1_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u131_s2_p1_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u131_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精神",
        targetPinyin = "jīngshen",
        targetTranslation = "semangat / mental",
        correctAnswer = "semangat / mental",
        audioToSpeak = "精神",
        pictureOptions = listOf(
            PictureOption("u131_s2_p1_q2_o_1", "semangat / mental", "", R.drawable.art_sun_morning, true),
            PictureOption("u131_s2_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u131_s2_p1_q2_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u131_s2_p1_q2_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u131_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s2_p1_q3_1", "紧密", "jǐnmì", "erat / rapat"),
            MatchPairItem("u131_s2_p1_q3_2", "精神", "jīngshen", "semangat / mental"),
            MatchPairItem("u131_s2_p1_q3_3", "联系", "liánxì", "hubungan / kaitan"),
            MatchPairItem("u131_s2_p1_q3_4", "饱满", "bǎomǎn", "penuh bertenaga")
        )
    ),

    Exercise(
        id = "u131_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "erat / rapat",
        sentenceWithBlank = "紧密 (________)",
        targetHanzi = "紧密",
        targetPinyin = "jǐnmì",
        correctAnswer = "jinmi",
        keyboardKeys = listOf("j", "i", "n", "m", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "紧密"
    ),

    Exercise(
        id = "u131_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semangat / mental",
        sentenceWithBlank = "精神 (________)",
        targetHanzi = "精神",
        targetPinyin = "jīngshen",
        correctAnswer = "jingshen",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "h", "e", "a", "o", "u", "b", "d"),
        audioToSpeak = "精神"
    ),

    Exercise(
        id = "u131_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 健康 与 心理 状态 之间 有着 十分 紧密 的 联系",
        targetPinyin = "Shēntǐ jiànkāng yǔ xīnlǐ zhuàngtài zhījiān yǒuzhe shífēn jǐnmì de liánxì",
        targetTranslation = "Kesehatan fisik dan kondisi psikologis memiliki keterkaitan yang sangat erat.",
        options = listOf(
            "Kesehatan fisik dan kondisi psikologis memiliki keterkaitan yang sangat erat.",
            "Kualitas tidur malam dan pencahayaan kamar memiliki pengaruh besar bagi anak.",
            "Perencanaan anggaran dan kebiasaan menabung membantu kestabilan keuangan rumah.",
            "Latihan mendengarkan dan membaca nyaring mempercepat kelancaran berbahasa."
        ),
        correctAnswer = "Kesehatan fisik dan kondisi psikologis memiliki keterkaitan yang sangat erat.",
        audioToSpeak = "身体健康与心理状态之间有着十分紧密的联系。"
    ),

    Exercise(
        id = "u131_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡 了 一 觉 之后 今天 早上 我 觉得 精神 饱满",
        targetPinyin = "Shuì le yí jiào zhīhòu jīntiān zǎoshang wǒ juéde jīngshen bǎomǎn",
        targetTranslation = "Setelah tidur nyenyak, pagi ini saya merasa penuh semangat dan segar.",
        options = listOf(
            "Setelah tidur nyenyak, pagi ini saya merasa penuh semangat dan segar.",
            "Setelah selesai membersihkan dapur, seluruh meja tampak bersih dan mengilap.",
            "Setelah menempuh ujian akhir, seluruh siswa berencana berlibur bersama.",
            "Setelah hujan turun deras, udara di halaman terasa dingin dan segar."
        ),
        correctAnswer = "Setelah tidur nyenyak, pagi ini saya merasa penuh semangat dan segar.",
        audioToSpeak = "睡了一觉之后今天早上我觉得精神饱满。"
    ),

    Exercise(
        id = "u131_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只有 团队 各 部门 紧密 配合 才能 高效 完成 任务",
        targetPinyin = "Zhǐyǒu tuánduì gè bùmén jǐnmì pèihé cáinéng gāoxiào wánchéng rènwu",
        targetTranslation = "Hanya jika seluruh divisi tim bekerja sama erat barulah tugas selesai efisien.",
        sentenceWithBlank = "Hanya jika seluruh divisi tim bekerja sama ________ barulah tugas selesai efisien.",
        options = listOf("erat", "hening", "mendesak", "sengit"),
        correctAnswer = "erat",
        audioToSpeak = "只有团队各部门紧密配合才能高效完成任务。"
    ),

    Exercise(
        id = "u131_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangat pantang menyerah tim ini patut kita teladani bersama.",
        targetHanzi = "他们 团结 拼搏 的 精神 令人 敬佩",
        targetPinyin = "Tāmen tuánjié pīnbó de jīngshen lìngrén jìngpèi",
        wordChips = listOf("他们:Tāmen", "团结:tuánjié", "拼搏:pīnbó", "的:de", "精神:jīngshen", "令人:lìngrén", "敬佩:jìngpèi"),
        correctAnswer = "他们,团结,拼搏,的,精神,令人,敬佩",
        illustrationRes = 0,
        audioToSpeak = "他们团结拼搏的精神令人敬佩。"
    ),

    Exercise(
        id = "u131_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi ini setelah olahraga lari, semangat saya terasa luar biasa segar.",
        targetHanzi = "晨跑 后 我 觉得 特别 有 精神",
        targetPinyin = "Chénpǎo hòu wǒ juéde tèbié yǒu jīngshen",
        wordChips = listOf("晨跑:Chénpǎo", "后:hòu", "我:wǒ", "觉得:juéde", "特别:tèbié", "有:yǒu", "精神:jīngshen"),
        correctAnswer = "晨跑,后,我,觉得,特别,有,精神",
        audioToSpeak = "晨跑后我觉得特别有精神。"
    )
)

val bab131Stage2Part2Exercises = listOf(
    Exercise(
        id = "u131_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "静",
        targetPinyin = "jìng",
        targetTranslation = "tenang / hening",
        correctAnswer = "tenang / hening",
        audioToSpeak = "静",
        pictureOptions = listOf(
            PictureOption("u131_s2_p2_q1_o_1", "tenang / hening", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u131_s2_p2_q1_o_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u131_s2_p2_q1_o_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u131_s2_p2_q1_o_4", "perayaan", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u131_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开放",
        targetPinyin = "kāifàng",
        targetTranslation = "terbuka / membuka",
        correctAnswer = "terbuka / membuka",
        audioToSpeak = "开放",
        pictureOptions = listOf(
            PictureOption("u131_s2_p2_q2_o_1", "terbuka / membuka", "", R.drawable.art_nature_flower, true),
            PictureOption("u131_s2_p2_q2_o_2", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u131_s2_p2_q2_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u131_s2_p2_q2_o_4", "sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u131_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s2_p2_q3_1", "静", "jìng", "tenang / hening"),
            MatchPairItem("u131_s2_p2_q3_2", "开放", "kāifàng", "terbuka / membuka"),
            MatchPairItem("u131_s2_p2_q3_3", "静心", "jìngxīn", "menenangkan hati"),
            MatchPairItem("u131_s2_p2_q3_4", "免费", "miǎnfèi", "gratis")
        )
    ),

    Exercise(
        id = "u131_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / hening",
        sentenceWithBlank = "静 (________)",
        targetHanzi = "静",
        targetPinyin = "jìng",
        correctAnswer = "jing",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "静"
    ),

    Exercise(
        id = "u131_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbuka / membuka",
        sentenceWithBlank = "开放 (________)",
        targetHanzi = "开放",
        targetPinyin = "kāifàng",
        correctAnswer = "kaifang",
        keyboardKeys = listOf("k", "a", "i", "f", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "开放"
    ),

    Exercise(
        id = "u131_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "心 烦 的 时候 不妨 找 个 安静 角落 静 一 静",
        targetPinyin = "Xīn fán de shíhou bùfáng zhǎo gè ānjìng jiǎoluò jìng yí jìng",
        targetTranslation = "Saat hati gelisah, cobalah mencari sudut tenang untuk menenangkan diri sejenak.",
        options = listOf(
            "Saat hati gelisah, cobalah mencari sudut tenang untuk menenangkan diri sejenak.",
            "Saat cuaca cerah, cobalah mengajak teman bersepeda santai di taman kota.",
            "Saat belajar kosakata baru, cobalah melafalkannya dengan suara lantang.",
            "Saat memasak makan malam, cobalah menambahkan sayuran hijau segar."
        ),
        correctAnswer = "Saat hati gelisah, cobalah mencari sudut tenang untuk menenangkan diri sejenak.",
        audioToSpeak = "心烦的时候不妨找个安静角落静一静。"
    ),

    Exercise(
        id = "u131_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 开放 包容 的 心态 能 帮 我们 结交 更 多 朋友",
        targetPinyin = "Bǎochí kāifàng bāoróng de xīntài néng bāng wǒmen jiéjiāo gèng duō péngyou",
        targetTranslation = "Menjaga pola pikir terbuka dan lapang membantu kita menjalin lebih banyak persahabatan.",
        options = listOf(
            "Menjaga pola pikir terbuka dan lapang membantu kita menjalin lebih banyak persahabatan.",
            "Menjaga kebersihan meja kerja membantu kita menemukan dokumen lebih cepat.",
            "Menjaga jadwal tidur konsisten membantu kita bangun pagi dengan bugar.",
            "Menjaga pola makan rendah gula membantu tubuh tetap berenergi stabil."
        ),
        correctAnswer = "Menjaga pola pikir terbuka dan lapang membantu kita menjalin lebih banyak persahabatan.",
        audioToSpeak = "保持开放包容的心态能帮我们结交更多朋友。"
    ),

    Exercise(
        id = "u131_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 座 植物园 每天 上午 八点 准时 向 市民 开放",
        targetPinyin = "Zhè zuò zhíwùyuán měitiān shàngwǔ bādiǎn zhǔnshí xiàng shìmín kāifàng",
        targetTranslation = "Kebun raya ini setiap hari buka tepat pukul delapan pagi untuk seluruh warga.",
        sentenceWithBlank = "Kebun raya ini setiap hari ________ tepat pukul delapan pagi untuk seluruh warga.",
        options = listOf("buka", "menyimpan", "memegang", "peduli"),
        correctAnswer = "buka",
        audioToSpeak = "这座植物园每天上午八点准时向市民开放。"
    ),

    Exercise(
        id = "u131_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam di desa pegunungan sangat hening hingga suara jangkrik terdengar.",
        targetHanzi = "山村 的 夜晚 非常 静",
        targetPinyin = "Shāncūn de yèwǎn fēicháng jìng",
        wordChips = listOf("山村:Shāncūn", "的:de", "夜晚:yèwǎn", "非常:fēicháng", "静:jìng"),
        correctAnswer = "山村,的,夜晚,非常,静",
        illustrationRes = 0,
        audioToSpeak = "山村的夜晚非常静。"
    ),

    Exercise(
        id = "u131_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di musim semi, bunga di taman mulai mekar terbuka satu per satu.",
        targetHanzi = "春天 公园 里 的 鲜花 陆续 开放",
        targetPinyin = "Chūntiān gōngyuán lǐ de xiānhuā lùxù kāifàng",
        wordChips = listOf("春天:Chūntiān", "公园:gōngyuán", "里:lǐ", "的:de", "鲜花:xiānhuā", "陆续:lùxù", "开放:kāifàng"),
        correctAnswer = "春天,公园,里,的,鲜花,陆续,开放",
        audioToSpeak = "春天公园里的鲜花陆续开放。"
    )
)
