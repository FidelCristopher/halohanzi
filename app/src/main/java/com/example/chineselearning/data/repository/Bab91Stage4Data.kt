package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage4Part1Exercises = listOf(
    Exercise(
        id = "u91_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台",
        targetPinyin = "tái",
        targetTranslation = "panggung / unit",
        correctAnswer = "panggung / unit",
        audioToSpeak = "台",
        pictureOptions = listOf(
            PictureOption("u91_s4_p1_opt1_1", "panggung / unit", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u91_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u91_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u91_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u91_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu penyanyi itu naik ke atas panggung, penonton langsung bertepuk tangan meriah.",
        targetHanzi = "歌手 一 上 台 ， 台下 观众 立刻 热烈 鼓掌 。",
        targetPinyin = "Gēshǒu yí shàng tái , táixià guānzhòng lìkè rèliè gǔzhǎng .",
        wordChips = listOf("歌手:Gēshǒu", "一:yí", "上:shàng", "台:tái", "，:,", "台下:táixià", "观众:guānzhòng", "立刻:lìkè", "热烈:rèliè", "鼓掌:gǔzhǎng", "。:."),
        correctAnswer = "歌手,一,上,台,，,台下,观众,立刻,热烈,鼓掌,。",
        audioToSpeak = "歌手一上台，台下观众立刻热烈鼓掌。"
    ),

    Exercise(
        id = "u91_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p1_m3_1", "台", "tái", "panggung / satuan"),
            MatchPairItem("u91_s4_p1_m3_2", "为", "wéi", "menjadi / sebagai"),
            MatchPairItem("u91_s4_p1_m3_3", "鼓掌", "gǔzhǎng", "bertepuk tangan"),
            MatchPairItem("u91_s4_p1_m3_4", "主题", "zhǔtí", "tema utama")
        )
    ),

    Exercise(
        id = "u91_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panggung / unit",
        sentenceWithBlank = "台 (________)",
        targetHanzi = "台",
        targetPinyin = "tái",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "台"
    ),

    Exercise(
        id = "u91_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini mengangkat tema persahabatan dan ketulusan yang sangat menyentuh.",
        targetHanzi = "这部 电影 以 友谊 和 真诚 为 主题 。",
        targetPinyin = "Zhèbù diànyǐng yǐ yǒuyì hé zhēnchéng wéi zhǔtí .",
        wordChips = listOf("这部:Zhèbù", "电影:diànyǐng", "以:yǐ", "友谊:yǒuyì", "和:hé", "真诚:zhēnchéng", "为:wéi", "主题:zhǔtí", "。:."),
        correctAnswer = "这部,电影,以,友谊,和,真诚,为,主题,。",
        illustrationRes = 0,
        audioToSpeak = "这部电影以友谊和真诚为主题。"
    ),

    Exercise(
        id = "u91_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 新 电视机 的 画面 清晰 ， 音效 也 很 棒 。",
        targetPinyin = "Zhè tái xīn diànshìjī de huàmiàn qīngxī , yīnxiào yě hěn bàng .",
        targetTranslation = "Televisi baru ini gambarnya jernih dan efek suaranya juga sangat bagus.",
        correctAnswer = "Zhè tái xīn diànshìjī de huàmiàn qīngxī , yīnxiào yě hěn bàng .\n这 台 新 电视机 的 画面 清晰 ， 音效 也 很 棒 。",
        options = listOf(
            "Zhè tái xīn diànshìjī de huàmiàn qīngxī , yīnxiào yě hěn bàng .\n这 台 新 电视机 的 画面 清晰 ， 音效 也 很 棒 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "这台新电视机的画面清晰，音效也很棒。"
    ),

    Exercise(
        id = "u91_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "menjadi / bertindak sebagai",
        correctAnswer = "menjadi / bertindak sebagai",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u91_s4_p1_opt7_1", "menjadi / bertindak sebagai", "", R.drawable.art_eval_trophy, true),
            PictureOption("u91_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u91_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u91_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u91_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjadi / sebagai",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "为"
    ),

    Exercise(
        id = "u91_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konser malam ini terpilih menjadi pertunjukan musik terbaik tahun ini.",
        targetHanzi = "这场 音乐会 被 评 为 年度 最佳 演出 。",
        targetPinyin = "Zhèchǎng yīnyuèhuì bèi píng wéi niándù zuìjiā yǎnchū .",
        wordChips = listOf("这场:Zhèchǎng", "音乐会:yīnyuèhuì", "被:bèi", "评:píng", "为:wéi", "年度:niándù", "最佳:zuìjiā", "演出:yǎnchū", "。:."),
        correctAnswer = "这场,音乐会,被,评,为,年度,最佳,演出,。",
        audioToSpeak = "这场音乐会被评为年度最佳演出。"
    ),

    Exercise(
        id = "u91_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p1_m10_1", "台", "tái", "pentas / unit"),
            MatchPairItem("u91_s4_p1_m10_2", "为", "wéi", "bertindak sebagai"),
            MatchPairItem("u91_s4_p1_m10_3", "音效", "yīnxiào", "efek suara"),
            MatchPairItem("u91_s4_p1_m10_4", "最佳", "zuìjiā", "terbaik")
        )
    )
)

val bab91Stage4Part2Exercises = listOf(
    Exercise(
        id = "u91_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        targetTranslation = "bintang",
        correctAnswer = "bintang",
        audioToSpeak = "星星",
        pictureOptions = listOf(
            PictureOption("u91_s4_p2_opt1_1", "bintang", "", R.drawable.art_weather_sunny, true),
            PictureOption("u91_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u91_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u91_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u91_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit malam yang cerah, bintang-bintang berkelip dengan sangat terang.",
        targetHanzi = "晴朗 的 夜空 中 ， 满天 星星 闪闪 发光 。",
        targetPinyin = "Qínglǎng de yèkōng zhōng , mǎntiān xīngxing shǎnshǎn fāguāng .",
        wordChips = listOf("晴朗:Qínglǎng", "的:de", "夜空:yèkōng", "中:zhōng", "，:,", "满天:mǎntiān", "星星:xīngxing", "闪闪:shǎnshǎn", "发光:fāguāng", "。:."),
        correctAnswer = "晴朗,的,夜空,中,，,满天,星星,闪闪,发光,。",
        audioToSpeak = "晴朗的夜空中，满天星星闪闪发光。"
    ),

    Exercise(
        id = "u91_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p2_m3_1", "星星", "xīngxing", "bintang"),
            MatchPairItem("u91_s4_p2_m3_2", "演", "yǎn", "berakting / tampil"),
            MatchPairItem("u91_s4_p2_m3_3", "角色", "juésè", "peran tokoh"),
            MatchPairItem("u91_s4_p2_m3_4", "主演", "zhǔyǎn", "pemeran utama")
        )
    ),

    Exercise(
        id = "u91_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bintang",
        sentenceWithBlank = "星星 (________)",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        correctAnswer = "xingxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "星星"
    ),

    Exercise(
        id = "u91_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aktor veteran itu memerankan tokoh seorang guru yang sangat bijaksana.",
        targetHanzi = "那位 老 演员 在 电影 里 演 一 位 老师 。",
        targetPinyin = "Nàwèi lǎo yǎnyuán zài diànyǐng lǐ yǎn yí wèi lǎoshī .",
        wordChips = listOf("那位:Nàwèi", "老:lǎo", "演员:yǎnyuán", "在:zài", "电影:diànyǐng", "里:lǐ", "演:yǎn", "一:yí", "位:wèi", "老师:lǎoshī", "。:."),
        correctAnswer = "那位,老,演员,在,电影,里,演,一,位,老师,。",
        illustrationRes = 0,
        audioToSpeak = "那位老演员在电影里演一位老师。"
    ),

    Exercise(
        id = "u91_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 把 这个 历史 角色 演 得 非常 真实 感人 。",
        targetPinyin = "Tā bǎ zhège lìshǐ juésè yǎn de fēicháng zhēnshí gǎnrén .",
        targetTranslation = "Dia memerankan tokoh sejarah ini dengan sangat nyata dan menyentuh.",
        correctAnswer = "Tā bǎ zhège lìshǐ juésè yǎn de fēicháng zhēnshí gǎnrén .\n她 把 这个 历史 角色 演 得 非常 真实 感人 。",
        options = listOf(
            "Tā bǎ zhège lìshǐ juésè yǎn de fēicháng zhēnshí gǎnrén .\n她 把 这个 历史 角色 演 得 非常 真实 感人 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "她把这个历史角色演得非常真实感人。"
    ),

    Exercise(
        id = "u91_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演",
        targetPinyin = "yǎn",
        targetTranslation = "berakting / tampil",
        correctAnswer = "berakting / tampil",
        audioToSpeak = "演",
        pictureOptions = listOf(
            PictureOption("u91_s4_p2_opt7_1", "berakting / tampil", "", R.drawable.art_work_gentleman, true),
            PictureOption("u91_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u91_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u91_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u91_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berakting / tampil",
        sentenceWithBlank = "演 (________)",
        targetHanzi = "演",
        targetPinyin = "yǎn",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "演"
    ),

    Exercise(
        id = "u91_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu-lampu penonton di dalam gedung konser berkilauan seperti bintang di langit.",
        targetHanzi = "演唱会 现场 的 灯光 像 满天 星星 一样 美丽 。",
        targetPinyin = "Yǎnchànghuì xiànchǎng de dēngguāng xiàng mǎntiān xīngxing yíyàng měilì .",
        wordChips = listOf("演唱会:Yǎnchànghuì", "现场:xiànchǎng", "的:de", "灯光:dēngguāng", "像:xiàng", "满天:mǎntiān", "星星:xīngxing", "一样:yíyàng", "美丽:měilì", "。:."),
        correctAnswer = "演唱会,现场,的,灯光,像,满天,星星,一样,美丽,。",
        audioToSpeak = "演唱会现场的灯光像满天星星一样美丽。"
    ),

    Exercise(
        id = "u91_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p2_m10_1", "星星", "xīngxing", "bintang malam"),
            MatchPairItem("u91_s4_p2_m10_2", "演", "yǎn", "memerankan"),
            MatchPairItem("u91_s4_p2_m10_3", "夜空", "yèkōng", "langit malam"),
            MatchPairItem("u91_s4_p2_m10_4", "现场", "xiànchǎng", "lokasi acara")
        )
    )
)
