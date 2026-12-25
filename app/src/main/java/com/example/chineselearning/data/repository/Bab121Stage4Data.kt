package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 121 (New HSK 5) — Stage 4: 人工, 人口, 人群, 守
val bab121Stage4Part1Exercises = listOf(
    Exercise(
        id = "u121_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        targetTranslation = "buatan / tenaga manusia",
        correctAnswer = "buatan / tenaga manusia",
        audioToSpeak = "人工",
        pictureOptions = listOf(
            PictureOption("u121_s4_p1_q1_o_1", "buatan / tenaga manusia", "", R.drawable.art_digi_internet, true),
            PictureOption("u121_s4_p1_q1_o_2", "bunga alam", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s4_p1_q1_o_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u121_s4_p1_q1_o_4", "matahari", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u121_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人口",
        targetPinyin = "rénkǒu",
        targetTranslation = "populasi / penduduk",
        correctAnswer = "populasi / penduduk",
        audioToSpeak = "人口",
        pictureOptions = listOf(
            PictureOption("u121_s4_p1_q2_o_1", "populasi / penduduk", "", R.drawable.art_fam_home, true),
            PictureOption("u121_s4_p1_q2_o_2", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u121_s4_p1_q2_o_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s4_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u121_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s4_p1_q3_1", "人工", "réngōng", "buatan / tenaga manusia"),
            MatchPairItem("u121_s4_p1_q3_2", "人口", "rénkǒu", "populasi / penduduk"),
            MatchPairItem("u121_s4_p1_q3_3", "智能", "zhìnéng", "kecerdasan"),
            MatchPairItem("u121_s4_p1_q3_4", "城市", "chéngshì", "kota")
        )
    ),

    Exercise(
        id = "u121_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buatan / tenaga manusia",
        sentenceWithBlank = "人工 (________)",
        targetHanzi = "人工",
        targetPinyin = "réngōng",
        correctAnswer = "rengong",
        keyboardKeys = listOf("r", "e", "n", "g", "o", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "人工"
    ),

    Exercise(
        id = "u121_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "populasi / penduduk",
        sentenceWithBlank = "人口 (________)",
        targetHanzi = "人口",
        targetPinyin = "rénkǒu",
        correctAnswer = "renkou",
        keyboardKeys = listOf("r", "e", "n", "k", "o", "u", "a", "i", "b", "d", "g", "h"),
        audioToSpeak = "人口"
    ),

    Exercise(
        id = "u121_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工 智能 技术 正在 深刻 改变 我们 的 日常 生活",
        targetPinyin = "Réngōng zhìnéng jìshù zhèngzài shēnkè gǎibiàn wǒmen de rìcháng shēnghuó",
        targetTranslation = "Teknologi kecerdasan buatan sedang mengubah kehidupan sehari-hari kita secara mendalam.",
        options = listOf(
            "Teknologi kecerdasan buatan sedang mengubah kehidupan sehari-hari kita secara mendalam.",
            "Jaringan kereta cepat sedang menghubungkan kota-kota pesisir dengan lebih singkat.",
            "Program penghijauan kota sedang menambah banyak taman rindang bagi warga.",
            "Gerakan hemat energi sedang mendorong penggunaan lampu ramah lingkungan."
        ),
        correctAnswer = "Teknologi kecerdasan buatan sedang mengubah kehidupan sehari-hari kita secara mendalam.",
        audioToSpeak = "人工智能技术正在深刻改变我们的日常生活。"
    ),

    Exercise(
        id = "u121_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 沿海 大 城市 的 常住 人口 超过 了 一千万",
        targetPinyin = "Zhè zuò yánhǎi dà chéngshì de chángzhù rénkǒu chāoguò le yìqiānwàn",
        targetTranslation = "Populasi penduduk tetap kota pesisir besar ini melebihi sepuluh juta jiwa.",
        options = listOf(
            "Populasi penduduk tetap kota pesisir besar ini melebihi sepuluh juta jiwa.",
            "Luas taman nasional di wilayah pegunungan ini mencapai ratusan hektare.",
            "Jumlah pengunjung pameran teknologi tahun ini meningkat dua kali lipat.",
            "Koleksi buku digital di perpustakaan baru ini mencapai jutaan judul."
        ),
        correctAnswer = "Populasi penduduk tetap kota pesisir besar ini melebihi sepuluh juta jiwa.",
        audioToSpeak = "这座沿海大城市的常住人口超过了一千万。"
    ),

    Exercise(
        id = "u121_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公园 中央 有 一 座 风景 优美 的 人工 湖",
        targetPinyin = "Gōngyuán zhōngyāng yǒu yí zuò fēngjǐng yōuměi de réngōng hú",
        targetTranslation = "Di tengah taman terdapat sebuah danau buatan dengan pemandangan indah.",
        sentenceWithBlank = "Di tengah taman terdapat sebuah danau ________ dengan pemandangan indah.",
        options = listOf("buatan", "mandiri", "pribadi", "tertentu"),
        correctAnswer = "buatan",
        audioToSpeak = "公园中央有一座风景优美的人工湖。"
    ),

    Exercise(
        id = "u121_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah penduduk desa kecil ini tidak banyak, suasananya sangat tenang.",
        targetHanzi = "这个 小镇 人口 不多 环境 安静",
        targetPinyin = "Zhège xiǎozhèn rénkǒu bùduō huánjìng ānjìng",
        wordChips = listOf("这个:Zhège", "小镇:xiǎozhèn", "人口:rénkǒu", "不多:bùduō", "环境:huánjìng", "安静:ānjìng"),
        correctAnswer = "这个,小镇,人口,不多,环境,安静",
        illustrationRes = 0,
        audioToSpeak = "这个小镇人口不多环境安静。"
    ),

    Exercise(
        id = "u121_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika mesin otomatis bermasalah, silakan hubungi layanan pelanggan manusia.",
        targetHanzi = "请 转接 人工 客服 咨询",
        targetPinyin = "Qǐng zhuǎnjiē réngōng kèfú zīxún",
        wordChips = listOf("请:Qǐng", "转接:zhuǎnjiē", "人工:réngōng", "客服:kèfú", "咨询:zīxún"),
        correctAnswer = "请,转接,人工,客服,咨询",
        audioToSpeak = "请转接人工客服咨询。"
    )
)

val bab121Stage4Part2Exercises = listOf(
    Exercise(
        id = "u121_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        targetTranslation = "kerumunan orang",
        correctAnswer = "kerumunan orang",
        audioToSpeak = "人群",
        pictureOptions = listOf(
            PictureOption("u121_s4_p2_q1_o_1", "kerumunan orang", "", R.drawable.art_two_friends, true),
            PictureOption("u121_s4_p2_q1_o_2", "satu orang", "", R.drawable.art_person_single, false),
            PictureOption("u121_s4_p2_q1_o_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u121_s4_p2_q1_o_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u121_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "守",
        targetPinyin = "shǒu",
        targetTranslation = "menjaga / mematuhi",
        correctAnswer = "menjaga / mematuhi",
        audioToSpeak = "守",
        pictureOptions = listOf(
            PictureOption("u121_s4_p2_q2_o_1", "menjaga / mematuhi", "", R.drawable.art_time_clock, true),
            PictureOption("u121_s4_p2_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u121_s4_p2_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u121_s4_p2_q2_o_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u121_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s4_p2_q3_1", "人群", "rénqún", "kerumunan orang"),
            MatchPairItem("u121_s4_p2_q3_2", "守", "shǒu", "menjaga / mematuhi"),
            MatchPairItem("u121_s4_p2_q3_3", "热闹", "rènao", "ramai"),
            MatchPairItem("u121_s4_p2_q3_4", "守时", "shǒushí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u121_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerumunan orang",
        sentenceWithBlank = "人群 (________)",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        correctAnswer = "renqun",
        keyboardKeys = listOf("r", "e", "n", "q", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "人群"
    ),

    Exercise(
        id = "u121_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / mematuhi",
        sentenceWithBlank = "守 (________)",
        targetHanzi = "守",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "守"
    ),

    Exercise(
        id = "u121_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节日 广场 上 挤满 了 欢庆 新年 的 热闹 人群",
        targetPinyin = "Jiérì guǎngchǎng shang jǐmǎn le huānqìng xīnnián de rènao rénqún",
        targetTranslation = "Alun-alun hari raya dipadati kerumunan orang yang merayakan tahun baru dengan meriah.",
        options = listOf(
            "Alun-alun hari raya dipadati kerumunan orang yang merayakan tahun baru dengan meriah.",
            "Ruang baca perpustakaan dipenuhi mahasiswa yang menyiapkan ujian akhir.",
            "Halaman sekolah dipenuhi siswa yang mengikuti upacara pagi hari Senin.",
            "Pasar pagi desa dipenuhi petani yang membawa hasil panen sayuran segar."
        ),
        correctAnswer = "Alun-alun hari raya dipadati kerumunan orang yang merayakan tahun baru dengan meriah.",
        audioToSpeak = "节日广场上挤满了欢庆新年的热闹人群。"
    ),

    Exercise(
        id = "u121_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做人 最 重要 的 品质 是 守 信用 和 守 时间",
        targetPinyin = "Zuòrén zuì zhòngyào de pǐnzhì shì shǒu xìnyòng hé shǒu shíjiān",
        targetTranslation = "Sifat terpenting dalam hidup adalah menjaga kepercayaan dan menepati waktu.",
        options = listOf(
            "Sifat terpenting dalam hidup adalah menjaga kepercayaan dan menepati waktu.",
            "Kebiasaan terpenting setiap pagi adalah minum air putih dan berolahraga.",
            "Langkah terpenting sebelum bepergian adalah memeriksa tiket dan cuaca.",
            "Cara terpenting menguasai bahasa adalah rajin mendengar dan berlatih bicara."
        ),
        correctAnswer = "Sifat terpenting dalam hidup adalah menjaga kepercayaan dan menepati waktu.",
        audioToSpeak = "做人最重要的品质是守信用和守时间。"
    ),

    Exercise(
        id = "u121_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 在 车站 熙熙攘攘 的 人群 中 一眼 认出 了 他",
        targetPinyin = "Wǒ zài chēzhàn xīxīrǎngrǎng de rénqún zhōng yìyǎn rènchū le tā",
        targetTranslation = "Saya langsung mengenalinya dalam sekejap di tengah kerumunan ramai stasiun.",
        sentenceWithBlank = "Saya langsung mengenalinya dalam sekejap di tengah ________ ramai stasiun.",
        options = listOf("kerumunan", "talenta", "tengah malam", "senja"),
        correctAnswer = "kerumunan",
        audioToSpeak = "我在车站熙熙攘攘的人群中一眼认出了他。"
    ),

    Exercise(
        id = "u121_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap warga negara wajib mematuhi peraturan lalu lintas di jalan.",
        targetHanzi = "大家 都 要 守 交通 规则",
        targetPinyin = "Dàjiā dōu yào shǒu jiāotōng guīzé",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "要:yào", "守:shǒu", "交通:jiāotōng", "规则:guīzé"),
        correctAnswer = "大家,都,要,守,交通,规则",
        illustrationRes = 0,
        audioToSpeak = "大家都要守交通规则。"
    ),

    Exercise(
        id = "u121_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerumunan penonton bertepuk tangan meriah menyambut penampil.",
        targetHanzi = "人群 中 响起 了 热烈 掌声",
        targetPinyin = "Rénqún zhōng xiǎngqǐ le rèliè zhǎngshēng",
        wordChips = listOf("人群:Rénqún", "中:zhōng", "响起:xiǎngqǐ", "了:le", "热烈:rèliè", "掌声:zhǎngshēng"),
        correctAnswer = "人群,中,响起,了,热烈,掌声",
        audioToSpeak = "人群中响起了热烈掌声。"
    )
)
