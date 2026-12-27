package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 135 (New HSK 5) — Stage 3: 全力, 人力, 神话, 神秘
val bab135Stage3Part1Exercises = listOf(
    Exercise(
        id = "u135_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全力",
        targetPinyin = "quánlì",
        targetTranslation = "sepenuh tenaga",
        correctAnswer = "sepenuh tenaga",
        audioToSpeak = "全力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p1_q1_o_1", "sepenuh tenaga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u135_s3_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s3_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s3_p1_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u135_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        targetTranslation = "tenaga kerja / sumber daya manusia",
        correctAnswer = "tenaga kerja / sumber daya manusia",
        audioToSpeak = "人力",
        pictureOptions = listOf(
            PictureOption("u135_s3_p1_q2_o_1", "tenaga kerja / sumber daya manusia", "", R.drawable.art_work_office, true),
            PictureOption("u135_s3_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s3_p1_q2_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s3_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u135_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s3_p1_q3_1", "全力", "quánlì", "sepenuh tenaga"),
            MatchPairItem("u135_s3_p1_q3_2", "人力", "rénlì", "tenaga manusia"),
            MatchPairItem("u135_s3_p1_q3_3", "支持", "zhīchí", "mendukung"),
            MatchPairItem("u135_s3_p1_q3_4", "节省", "jiéshěng", "menghemat")
        )
    ),

    Exercise(
        id = "u135_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepenuh tenaga",
        sentenceWithBlank = "全力 (________)",
        targetHanzi = "全力",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "全力"
    ),

    Exercise(
        id = "u135_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga kerja / sumber daya manusia",
        sentenceWithBlank = "人力 (________)",
        targetHanzi = "人力",
        targetPinyin = "rénlì",
        correctAnswer = "renli",
        keyboardKeys = listOf("r", "e", "n", "l", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "人力"
    ),

    Exercise(
        id = "u135_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 这 次 重要 比赛 全队 上下 都 会 全力 以赴",
        targetPinyin = "Miànduì zhè cì zhòngyào bǐsài quánduì shàngxià dōu huì quánlì yǐfù",
        targetTranslation = "Menghadapi pertandingan penting kali ini, seluruh tim akan mengerahkan sepenuh tenaga.",
        options = listOf(
            "Menghadapi pertandingan penting kali ini, seluruh tim akan mengerahkan sepenuh tenaga.",
            "Menghadapi musim hujan bulan depan, warga membersihkan saluran air di depan rumah.",
            "Menghadapi liburan akhir tahun, banyak hotel menawarkan potongan harga khusus.",
            "Menghadapi cuaca dingin pagi ini, anak-anak memakai jaket tebal ke sekolah."
        ),
        correctAnswer = "Menghadapi pertandingan penting kali ini, seluruh tim akan mengerahkan sepenuh tenaga.",
        audioToSpeak = "面对这次重要比赛全队上下都会全力以赴。"
    ),

    Exercise(
        id = "u135_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "引入 自动化 设备 后 工厂 大大 节省 了 人力 和 时间 成本",
        targetPinyin = "Yǐnrù zìdònghuà shèbèi hòu gōngchǎng dàdà jiéshěng le rénlì hé shíjiān chéngběn",
        targetTranslation = "Setelah menerapkan peralatan otomatis, pabrik sangat menghemat biaya tenaga kerja dan waktu.",
        options = listOf(
            "Setelah menerapkan peralatan otomatis, pabrik sangat menghemat biaya tenaga kerja dan waktu.",
            "Setelah membuka cabang baru di pusat kota, toko roti itu makin dikenal pelanggan.",
            "Setelah merapikan rak buku ruang tamu, suasana rumah terlihat jauh lebih luas.",
            "Setelah menanam pohon rindang di halaman, udara siang hari terasa lebih sejuk."
        ),
        correctAnswer = "Setelah menerapkan peralatan otomatis, pabrik sangat menghemat biaya tenaga kerja dan waktu.",
        audioToSpeak = "引入自动化设备后工厂大大节省了人力和时间成本。"
    ),

    Exercise(
        id = "u135_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要 你 决定 创业 家人 一定 会 全力 支持 你 的 梦想",
        targetPinyin = "Zhǐyào nǐ juédìng chuàngyè jiārén yídìng huì quánlì zhīchí nǐ de mèngxiǎng",
        targetTranslation = "Selama kamu memutuskan berwirausaha, keluarga pasti akan mendukung impianmu sepenuh tenaga.",
        sentenceWithBlank = "Selama kamu memutuskan berwirausaha, keluarga pasti akan mendukung impianmu ________.",
        options = listOf("sepenuh tenaga", "misterius", "spesifik", "insomnia"),
        correctAnswer = "sepenuh tenaga",
        audioToSpeak = "只要你决定创业家人一定会全力支持你的梦想。"
    ),

    Exercise(
        id = "u135_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek besar ini membutuhkan banyak tenaga kerja dan sumber daya.",
        targetHanzi = "这 项 工程 需要 投入 大量 人力",
        targetPinyin = "Zhè xiàng gōngchéng xūyào tóurù dàliàng rénlì",
        wordChips = listOf("这:Zhè", "项:xiàng", "工程:gōngchéng", "需要:xūyào", "投入:tóurù", "大量:dàliàng", "人力:rénlì"),
        correctAnswer = "这,项,工程,需要,投入,大量,人力",
        illustrationRes = 0,
        audioToSpeak = "这项工程需要投入大量人力。"
    ),

    Exercise(
        id = "u135_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami akan berusaha sepenuh tenaga menyelesaikan tugas ini tepat waktu.",
        targetHanzi = "我们 会 全力 按时 完成 这 项 任务",
        targetPinyin = "Wǒmen huì quánlì ànshí wánchéng zhè xiàng rènwu",
        wordChips = listOf("我们:Wǒmen", "会:huì", "全力:quánlì", "按时:ànshí", "完成:wánchéng", "这:zhè", "项:xiàng", "任务:rènwu"),
        correctAnswer = "我们,会,全力,按时,完成,这,项,任务",
        audioToSpeak = "我们会全力按时完成这项任务。"
    )
)

val bab135Stage3Part2Exercises = listOf(
    Exercise(
        id = "u135_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神话",
        targetPinyin = "shénhuà",
        targetTranslation = "mitologi / kisah dongeng",
        correctAnswer = "mitologi / kisah dongeng",
        audioToSpeak = "神话",
        pictureOptions = listOf(
            PictureOption("u135_s3_p2_q1_o_1", "mitologi / kisah dongeng", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u135_s3_p2_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s3_p2_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u135_s3_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u135_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        targetTranslation = "misterius / penuh rahasia",
        correctAnswer = "misterius / penuh rahasia",
        audioToSpeak = "神秘",
        pictureOptions = listOf(
            PictureOption("u135_s3_p2_q2_o_1", "misterius / penuh rahasia", "", R.drawable.art_log_question, true),
            PictureOption("u135_s3_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s3_p2_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s3_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u135_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s3_p2_q3_1", "神话", "shénhuà", "mitologi / legenda"),
            MatchPairItem("u135_s3_p2_q3_2", "神秘", "shénmì", "misterius"),
            MatchPairItem("u135_s3_p2_q3_3", "故事", "gùshi", "cerita"),
            MatchPairItem("u135_s3_p2_q3_4", "古老", "gǔlǎo", "kuno")
        )
    ),

    Exercise(
        id = "u135_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mitologi / kisah dongeng",
        sentenceWithBlank = "神话 (________)",
        targetHanzi = "神话",
        targetPinyin = "shénhuà",
        correctAnswer = "shenhua",
        keyboardKeys = listOf("s", "h", "e", "n", "u", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "神话"
    ),

    Exercise(
        id = "u135_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misterius / penuh rahasia",
        sentenceWithBlank = "神秘 (________)",
        targetHanzi = "神秘",
        targetPinyin = "shénmì",
        correctAnswer = "shenmi",
        keyboardKeys = listOf("s", "h", "e", "n", "m", "i", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "神秘"
    ),

    Exercise(
        id = "u135_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡前 听 妈妈 讲 古代 神话 故事 是 我 童年 最 甜 的 回忆",
        targetPinyin = "Shuìqián tīng māma jiǎng gǔdài shénhuà gùshi shì wǒ tóngnián zuì tián de huíyì",
        targetTranslation = "Mendengar ibu bercerita kisah mitologi kuno sebelum tidur adalah kenangan masa kecil termanisku.",
        options = listOf(
            "Mendengar ibu bercerita kisah mitologi kuno sebelum tidur adalah kenangan masa kecil termanisku.",
            "Menikmati secangkir teh hangat di beranda sore hari sangat membantu meredakan penat.",
            "Berjalan kaki menyusuri tepi danau di pagi hari membuat pikiran terasa segar.",
            "Memasak sup sayuran bersama keluarga di akhir pekan selalu membawa suasana hangat."
        ),
        correctAnswer = "Mendengar ibu bercerita kisah mitologi kuno sebelum tidur adalah kenangan masa kecil termanisku.",
        audioToSpeak = "睡前听妈妈讲古代神话故事是我童年最甜的回忆。"
    ),

    Exercise(
        id = "u135_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 深山 里 的 古老 洞穴 充满 了 神秘 色彩",
        targetPinyin = "Zhè zuò shēnshān lǐ de gǔlǎo dòngxué chōngmǎn le shénmì sècǎi",
        targetTranslation = "Gua kuno di tengah pegunungan dalam ini dipenuhi nuansa misterius.",
        options = listOf(
            "Gua kuno di tengah pegunungan dalam ini dipenuhi nuansa misterius.",
            "Pasar pagi di pusat kota ini dipenuhi penjual buah segar dan bunga.",
            "Ruang kelas di lantai dua ini dilengkapi papan tulis digital yang modern.",
            "Taman bermain di dekat stasiun ini selalu ramai dikunjungi anak-anak sore hari."
        ),
        correctAnswer = "Gua kuno di tengah pegunungan dalam ini dipenuhi nuansa misterius.",
        audioToSpeak = "这座深山里的古老洞穴充满了神秘色彩。"
    ),

    Exercise(
        id = "u135_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 微笑 着 递 过来 一 个 包装 精致 的 神秘 礼物盒",
        targetPinyin = "Tā wēixiào zhe dì guòlái yí gè bāozhuāng jīngzhì de shénmì lǐwùhé",
        targetTranslation = "Ia tersenyum sambil menyerahkan sebuah kotak hadiah misterius yang dibungkus rapi.",
        sentenceWithBlank = "Ia tersenyum sambil menyerahkan sebuah kotak hadiah ________ yang dibungkus rapi.",
        options = listOf("misterius", "spesifik", "kuat", "kuno"),
        correctAnswer = "misterius",
        audioToSpeak = "他微笑着递过来一个包装精致的神秘礼物盒。"
    ),

    Exercise(
        id = "u135_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah mitologi tradisional mengandung banyak kearifan dan imajinasi.",
        targetHanzi = "传统 神话 故事 充满 丰富 想象力",
        targetPinyin = "Chuántǒng shénhuà gùshi chōngmǎn fēngfù xiǎngxiànglì",
        wordChips = listOf("传统:Chuántǒng", "神话:shénhuà", "故事:gùshi", "充满:chōngmǎn", "丰富:fēngfù", "想象力:xiǎngxiànglì"),
        correctAnswer = "传统,神话,故事,充满,丰富,想象力",
        illustrationRes = 0,
        audioToSpeak = "传统神话故事充满丰富想象力。"
    ),

    Exercise(
        id = "u135_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pulau kecil yang tenang ini tampak begitu indah dan misterius.",
        targetHanzi = "这 座 小岛 显得 既 美丽 又 神秘",
        targetPinyin = "Zhè zuò xiǎodǎo xiǎnde jì měilì yòu shénmì",
        wordChips = listOf("这:Zhè", "座:zuò", "小岛:xiǎodǎo", "显得:xiǎnde", "既:jì", "美丽:měilì", "又:yòu", "神秘:shénmì"),
        correctAnswer = "这,座,小岛,显得,既,美丽,又,神秘",
        audioToSpeak = "这座小岛显得既美丽又神秘。"
    )
)
