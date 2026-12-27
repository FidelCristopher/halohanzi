package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 141 (New HSK 5) — Stage 1: 不利, 车厢, 充电, 电动
val bab141Stage1Part1Exercises = listOf(
    Exercise(
        id = "u141_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不利",
        targetPinyin = "búlì",
        targetTranslation = "merugikan / tidak menguntungkan",
        correctAnswer = "merugikan / tidak menguntungkan",
        audioToSpeak = "不利",
        pictureOptions = listOf(
            PictureOption("u141_s1_p1_q1_o_1", "merugikan / tidak menguntungkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u141_s1_p1_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u141_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u141_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车厢",
        targetPinyin = "chēxiāng",
        targetTranslation = "gerbong kereta",
        correctAnswer = "gerbong kereta",
        audioToSpeak = "车厢",
        pictureOptions = listOf(
            PictureOption("u141_s1_p1_q2_o_1", "gerbong kereta", "", R.drawable.art_trans_train, true),
            PictureOption("u141_s1_p1_q2_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u141_s1_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u141_s1_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u141_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s1_p1_q3_1", "不利", "búlì", "merugikan"),
            MatchPairItem("u141_s1_p1_q3_2", "车厢", "chēxiāng", "gerbong kereta"),
            MatchPairItem("u141_s1_p1_q3_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u141_s1_p1_q3_4", "静音", "jìngyīn", "senyap / tenang")
        )
    ),

    Exercise(
        id = "u141_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merugikan / tidak menguntungkan",
        sentenceWithBlank = "不利 (________)",
        targetHanzi = "不利",
        targetPinyin = "búlì",
        correctAnswer = "buli",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "e", "o", "d", "g", "h", "j", "m"),
        audioToSpeak = "不利"
    ),

    Exercise(
        id = "u141_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gerbong kereta",
        sentenceWithBlank = "车厢 (________)",
        targetHanzi = "车厢",
        targetPinyin = "chēxiāng",
        correctAnswer = "chexiang",
        keyboardKeys = listOf("c", "h", "e", "x", "i", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "车厢"
    ),

    Exercise(
        id = "u141_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过度 开采 矿产 资源 对 长期 生态 保护 十分 不利",
        targetPinyin = "Guòdù kāicǎi kuàngchǎn zīyuán duì chángqī shēngtài bǎohù shífēn búlì",
        targetTranslation = "Penambangan sumber daya mineral berlebihan sangat merugikan pelestarian ekologi jangka panjang.",
        options = listOf(
            "Penambangan sumber daya mineral berlebihan sangat merugikan pelestarian ekologi jangka panjang.",
            "Penanaman pohon buah di halaman rumah sangat menyenangkan saat musim panen tiba.",
            "Penggunaan kereta cepat antarkota sangat menghemat waktu perjalanan bisnis.",
            "Pembacaan buku cerita sebelum tidur sangat membantu anak-anak tidur lebih pulas."
        ),
        correctAnswer = "Penambangan sumber daya mineral berlebihan sangat merugikan pelestarian ekologi jangka panjang.",
        audioToSpeak = "过度开采矿产资源对长期生态保护十分不利。"
    ),

    Exercise(
        id = "u141_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 趟 高铁 的 车厢 宽敞 明亮 每个 座位 下 都 有 充电口",
        targetPinyin = "Zhè tàng gāotiě de chēxiāng kuānchǎng míngliàng měigè zuòwèi xià dōu yǒu chōngdiànkǒu",
        targetTranslation = "Gerbong kereta cepat ini luas dan terang, di bawah setiap kursi tersedia colokan pengisi daya.",
        options = listOf(
            "Gerbong kereta cepat ini luas dan terang, di bawah setiap kursi tersedia colokan pengisi daya.",
            "Ruang baca perpustakaan ini tenang dan rapi, banyak mahasiswa datang sejak pagi hari.",
            "Pasar bunga di pinggir sungai ini harum dan ramai, menjual berbagai tanaman hias segar.",
            "Kedai bakmi di dekat sekolah ini bersih dan terjangkau, selalu ramai saat jam makan siang."
        ),
        correctAnswer = "Gerbong kereta cepat ini luas dan terang, di bawah setiap kursi tersedia colokan pengisi daya.",
        audioToSpeak = "这趟高铁的车厢宽敞明亮每个座位下都有充电口。"
    ),

    Exercise(
        id = "u141_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 各位 乘客 在 静音 车厢 内 将 手机 调至 静音 模式",
        targetPinyin = "Qǐng gèwèi chéngkè zài jìngyīn chēxiāng nèi jiāng shǒujī tiáozhì jìngyīn móshì",
        targetTranslation = "Harap seluruh penumpang di dalam gerbong senyap mengatur ponsel ke mode hening.",
        sentenceWithBlank = "Harap seluruh penumpang di dalam ________ senyap mengatur ponsel ke mode hening.",
        options = listOf("gerbong", "emas", "deposit", "air mendidih"),
        correctAnswer = "gerbong",
        audioToSpeak = "请各位乘客在静音车厢内将手机调至静音模式。"
    ),

    Exercise(
        id = "u141_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca berkabut tebal ini sangat tidak menguntungkan bagi penerbangan.",
        targetHanzi = "大雾 天气 对 航班 起降 十分 不利",
        targetPinyin = "Dàwù tiānqì duì hángbān qǐjiàng shífēn búlì",
        wordChips = listOf("大雾:Dàwù", "天气:tiānqì", "对:duì", "航班:hángbān", "起降:qǐjiàng", "十分:shífēn", "不利:búlì"),
        correctAnswer = "大雾,天气,对,航班,起降,十分,不利",
        illustrationRes = 0,
        audioToSpeak = "大雾天气对航班起降十分不利。"
    ),

    Exercise(
        id = "u141_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu pendingin di dalam gerbong kereta ini sangat nyaman.",
        targetHanzi = "这 节 车厢 里 的 空调 温度 很 舒适",
        targetPinyin = "Zhè jié chēxiāng lǐ de kōngtiáo wēndù hěn shūshì",
        wordChips = listOf("这:Zhè", "节:jié", "车厢:chēxiāng", "里:lǐ", "的:de", "空调:kōngtiáo", "温度:wēndù", "很:hěn", "舒适:shūshì"),
        correctAnswer = "这,节,车厢,里,的,空调,温度,很,舒适",
        audioToSpeak = "这节车厢里的空调温度很舒适。"
    )
)

val bab141Stage1Part2Exercises = listOf(
    Exercise(
        id = "u141_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        targetTranslation = "mengisi daya listrik",
        correctAnswer = "mengisi daya listrik",
        audioToSpeak = "充电",
        pictureOptions = listOf(
            PictureOption("u141_s1_p2_q1_o_1", "mengisi daya listrik", "", R.drawable.art_digi_camera, true),
            PictureOption("u141_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s1_p2_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u141_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动",
        targetPinyin = "diàndòng",
        targetTranslation = "bertenaga listrik / elektrik",
        correctAnswer = "bertenaga listrik / elektrik",
        audioToSpeak = "电动",
        pictureOptions = listOf(
            PictureOption("u141_s1_p2_q2_o_1", "bertenaga listrik / elektrik", "", R.drawable.art_trans_car, true),
            PictureOption("u141_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s1_p2_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s1_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u141_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s1_p2_q3_1", "充电", "chōngdiàn", "mengisi daya"),
            MatchPairItem("u141_s1_p2_q3_2", "电动", "diàndòng", "bertenaga listrik"),
            MatchPairItem("u141_s1_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u141_s1_p2_q3_4", "环保", "huánbǎo", "ramah lingkungan")
        )
    ),

    Exercise(
        id = "u141_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi daya listrik",
        sentenceWithBlank = "充电 (________)",
        targetHanzi = "充电",
        targetPinyin = "chōngdiàn",
        correctAnswer = "chongdian",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "d", "i", "a", "e", "u", "b", "j"),
        audioToSpeak = "充电"
    ),

    Exercise(
        id = "u141_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertenaga listrik / elektrik",
        sentenceWithBlank = "电动 (________)",
        targetHanzi = "电动",
        targetPinyin = "diàndòng",
        correctAnswer = "diandong",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "g", "e", "u", "b", "h", "j", "l"),
        audioToSpeak = "电动"
    ),

    Exercise(
        id = "u141_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 停车场 新增 了 十 个 充电 桩 车主 们 方便 多 了",
        targetPinyin = "Xiǎoqū tíngchēchǎng xīnzēng le shí gè chōngdiàn zhuāng chēzhǔ men fāngbiàn duō le",
        targetTranslation = "Area parkir kompleks menambah sepuluh tiang pengisian daya, pemilik mobil jauh lebih mudah.",
        options = listOf(
            "Area parkir kompleks menambah sepuluh tiang pengisian daya, pemilik mobil jauh lebih mudah.",
            "Perpustakaan kota menambah dua ruang baca baru, pelajar bisa belajar lebih nyaman.",
            "Taman bermain anak menambah beberapa ayunan baru, anak-anak bermain sangat gembira.",
            "Restoran keluarga menambah menu sup sayuran segar, pelanggan semakin senang berkunjung."
        ),
        correctAnswer = "Area parkir kompleks menambah sepuluh tiang pengisian daya, pemilik mobil jauh lebih mudah.",
        audioToSpeak = "小区停车场新增了十个充电桩车主们方便多了。"
    ),

    Exercise(
        id = "u141_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 越 来 越多 市民 选择 购买 静音 又 环保 的 电动 汽车",
        targetPinyin = "Xiànzài yuè lái yuèduō shìmín xuǎnzé gòumǎi jìngyīn yòu huánbǎo de diàndòng qìchē",
        targetTranslation = "Sekarang makin banyak warga memilih membeli mobil listrik yang senyap dan ramah lingkungan.",
        options = listOf(
            "Sekarang makin banyak warga memilih membeli mobil listrik yang senyap dan ramah lingkungan.",
            "Sekarang makin banyak pelajar suka membaca buku sejarah dan biografi di akhir pekan.",
            "Sekarang makin banyak keluarga menanam sayuran segar sendiri di pot balkon rumah.",
            "Sekarang makin banyak wisatawan datang menikmati pemandangan matahari terbit di pantai."
        ),
        correctAnswer = "Sekarang makin banyak warga memilih membeli mobil listrik yang senyap dan ramah lingkungan.",
        audioToSpeak = "现在越来越多市民选择购买静音又环保的电动汽车。"
    ),

    Exercise(
        id = "u141_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 辆 电动 自行车 充满 一 次 电 可以 骑 五十 公里",
        targetPinyin = "Zhè liàng diàndòng zìxíngchē chōngmǎn yí cì diàn kěyǐ qí wǔshí gōnglǐ",
        targetTranslation = "Sepeda listrik ini sekali isi penuh daya bisa dikendarai sejauh lima puluh kilometer.",
        sentenceWithBlank = "Sepeda ________ ini sekali isi penuh daya bisa dikendarai sejauh lima puluh kilometer.",
        options = listOf("listrik", "merugikan", "emas", "pengguna"),
        correctAnswer = "listrik",
        audioToSpeak = "这辆电动自行车充满一次电可以骑五十公里。"
    ),

    Exercise(
        id = "u141_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baterai ponselku tinggal sedikit, aku harus segera mengisi daya.",
        targetHanzi = "手机 快 没电 了 我 得 赶紧 充电",
        targetPinyin = "Shǒujī kuài méidiàn le wǒ děi gǎnjǐn chōngdiàn",
        wordChips = listOf("手机:Shǒujī", "快:kuài", "没电:méidiàn", "了:le", "我:wǒ", "得:děi", "赶紧:gǎnjǐn", "充电:chōngdiàn"),
        correctAnswer = "手机,快,没电,了,我,得,赶紧,充电",
        illustrationRes = 0,
        audioToSpeak = "手机快没电了我得赶紧充电。"
    ),

    Exercise(
        id = "u141_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bus listrik di kota ini sangat nyaman dan bebas asap.",
        targetHanzi = "城市 里 的 电动 公交车 既 安静 又 环保",
        targetPinyin = "Chéngshì lǐ de diàndòng gōngjiāochē jì ānjìng yòu huánbǎo",
        wordChips = listOf("城市:Chéngshì", "里:lǐ", "的:de", "电动:diàndòng", "公交车:gōngjiāochē", "既:jì", "安静:ānjìng", "又:yòu", "环保:huánbǎo"),
        correctAnswer = "城市,里,的,电动,公交车,既,安静,又,环保",
        audioToSpeak = "城市里的电动公交车既安静又环保。"
    )
)
