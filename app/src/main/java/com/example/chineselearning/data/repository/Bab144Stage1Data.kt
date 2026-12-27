package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 144 (New HSK 5) — Stage 1: 本地, 当地, 地面, 地区
val bab144Stage1Part1Exercises = listOf(
    Exercise(
        id = "u144_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本地",
        targetPinyin = "běndì",
        targetTranslation = "lokal / setempat",
        correctAnswer = "lokal / setempat",
        audioToSpeak = "本地",
        pictureOptions = listOf(
            PictureOption("u144_s1_p1_q1_o_1", "lokal / setempat", "", R.drawable.art_fam_home, true),
            PictureOption("u144_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u144_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u144_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        targetTranslation = "daerah setempat",
        correctAnswer = "daerah setempat",
        audioToSpeak = "当地",
        pictureOptions = listOf(
            PictureOption("u144_s1_p1_q2_o_1", "daerah setempat", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s1_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s1_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u144_s1_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u144_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s1_p1_q3_1", "本地", "běndì", "lokal / setempat"),
            MatchPairItem("u144_s1_p1_q3_2", "当地", "dāngdì", "daerah setempat"),
            MatchPairItem("u144_s1_p1_q3_3", "特产", "tèchǎn", "produk khas"),
            MatchPairItem("u144_s1_p1_q3_4", "居民", "jūmín", "penduduk")
        )
    ),

    Exercise(
        id = "u144_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokal / setempat",
        sentenceWithBlank = "本地 (________)",
        targetHanzi = "本地",
        targetPinyin = "běndì",
        correctAnswer = "bendi",
        keyboardKeys = listOf("b", "e", "n", "d", "i", "a", "o", "u", "g", "h", "j", "l"),
        audioToSpeak = "本地"
    ),

    Exercise(
        id = "u144_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah setempat",
        sentenceWithBlank = "当地 (________)",
        targetHanzi = "当地",
        targetPinyin = "dāngdì",
        correctAnswer = "dangdi",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "当地"
    ),

    Exercise(
        id = "u144_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农贸 市场 里 卖 的 都是 本地 农户 清晨 刚 摘 的 蔬菜",
        targetPinyin = "Nóngmào shìchǎng lǐ mài de dōushì běndì nónghù qīngchén gāng zhāi de shūcài",
        targetTranslation = "Yang dijual di pasar tradisional semuanya sayuran segar yang baru dipetik petani lokal pagi ini.",
        options = listOf(
            "Yang dijual di pasar tradisional semuanya sayuran segar yang baru dipetik petani lokal pagi ini.",
            "Yang dipamerkan di museum kota semuanya lukisan pemandangan karya pelukis terkenal.",
            "Yang disediakan di ruang tunggu stasiun semuanya kursi empuk dan air minum gratis.",
            "Yang dibahas dalam rapat pagi ini semuanya rencana kegiatan olahraga bulan depan."
        ),
        correctAnswer = "Yang dijual di pasar tradisional semuanya sayuran segar yang baru dipetik petani lokal pagi ini.",
        audioToSpeak = "农贸市场里卖的都是本地农户清晨刚摘的蔬菜。"
    ),

    Exercise(
        id = "u144_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 到 一 个 新 地方 旅游 我 都 喜欢 尝尝 当地 的 特色 小吃",
        targetPinyin = "Měi dào yí gè xīn dìfang lǚyóu wǒ dōu xǐhuan chángchang dāngdì de tèsè xiǎochī",
        targetTranslation = "Setiap kali berwisata ke tempat baru, saya selalu suka mencicipi jajanan khas daerah setempat.",
        options = listOf(
            "Setiap kali berwisata ke tempat baru, saya selalu suka mencicipi jajanan khas daerah setempat.",
            "Setiap kali pulang kerja sore hari, saya selalu menyempatkan jalan santai di taman.",
            "Setiap kali turun hujan deras, saya selalu membawa payung lipat di dalam tas.",
            "Setiap kali libur akhir pekan, saya selalu menelepon orang tua di kampung halaman."
        ),
        correctAnswer = "Setiap kali berwisata ke tempat baru, saya selalu suka mencicipi jajanan khas daerah setempat.",
        audioToSpeak = "每到一个新地方旅游我都喜欢尝尝当地的特色小吃。"
    ),

    Exercise(
        id = "u144_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 种 质地 细腻 的 陶土 是 当地 制作 瓷器 的 重要 原料",
        targetPinyin = "Zhè zhǒng zhìdì xìnì de táotǔ shì dāngdì zhìzuò cíqì de zhòngyào yuánliào",
        targetTranslation = "Tanah liat bertekstur halus ini adalah bahan baku penting pembuatan keramik di daerah setempat.",
        sentenceWithBlank = "Tanah liat bertekstur halus ini adalah bahan baku penting pembuatan keramik di ________.",
        options = listOf("daerah setempat", "bawah tanah", "balon", "platform"),
        correctAnswer = "daerah setempat",
        audioToSpeak = "这种质地细腻的陶土是当地制作瓷器的重要原料。"
    ),

    Exercise(
        id = "u144_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warga lokal sangat ramah dan selalu siap membantu wisatawan.",
        targetHanzi = "本地 居民 对 游客 非常 热情",
        targetPinyin = "Běndì jūmín duì yóukè fēicháng rèqíng",
        wordChips = listOf("本地:Běndì", "居民:jūmín", "对:duì", "游客:yóukè", "非常:fēicháng", "热情:rèqíng"),
        correctAnswer = "本地,居民,对,游客,非常,热情",
        illustrationRes = 0,
        audioToSpeak = "本地居民对游客非常热情。"
    ),

    Exercise(
        id = "u144_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami belajar membuat kerajinan kayu dari pengrajin setempat.",
        targetHanzi = "我们 向 当地 匠人 学习 木雕 手艺",
        targetPinyin = "Wǒmen xiàng dāngdì jiàngrén xuéxí mùdiāo shǒuyì",
        wordChips = listOf("我们:Wǒmen", "向:xiàng", "当地:dāngdì", "匠人:jiàngrén", "学习:xuéxí", "木雕:mùdiāo", "手艺:shǒuyì"),
        correctAnswer = "我们,向,当地,匠人,学习,木雕,手艺",
        audioToSpeak = "我们向当地匠人学习木雕手艺。"
    )
)

val bab144Stage1Part2Exercises = listOf(
    Exercise(
        id = "u144_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地面",
        targetPinyin = "dìmiàn",
        targetTranslation = "permukaan tanah / lantai",
        correctAnswer = "permukaan tanah / lantai",
        audioToSpeak = "地面",
        pictureOptions = listOf(
            PictureOption("u144_s1_p2_q1_o_1", "permukaan tanah / lantai", "", R.drawable.art_pos_down, true),
            PictureOption("u144_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s1_p2_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u144_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地区",
        targetPinyin = "dìqū",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地区",
        pictureOptions = listOf(
            PictureOption("u144_s1_p2_q2_o_1", "wilayah / kawasan", "", R.drawable.art_tour_travel, true),
            PictureOption("u144_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s1_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u144_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s1_p2_q3_1", "地面", "dìmiàn", "permukaan tanah"),
            MatchPairItem("u144_s1_p2_q3_2", "地区", "dìqū", "wilayah / kawasan"),
            MatchPairItem("u144_s1_p2_q3_3", "潮湿", "cháoshī", "lembap"),
            MatchPairItem("u144_s1_p2_q3_4", "干旱", "gānhàn", "kering / gersang")
        )
    ),

    Exercise(
        id = "u144_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan tanah / lantai",
        sentenceWithBlank = "地面 (________)",
        targetHanzi = "地面",
        targetPinyin = "dìmiàn",
        correctAnswer = "dimian",
        keyboardKeys = listOf("d", "i", "m", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "地面"
    ),

    Exercise(
        id = "u144_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wilayah / kawasan",
        sentenceWithBlank = "地区 (________)",
        targetHanzi = "地区",
        targetPinyin = "dìqū",
        correctAnswer = "diqu",
        keyboardKeys = listOf("d", "i", "q", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地区"
    ),

    Exercise(
        id = "u144_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 阳光 洒 在 干净 的 石板 地面 上 格外 温暖",
        targetPinyin = "Qīngchén de yángguāng sǎ zài gānjìng de shíbǎn dìmiàn shàng géwài wēnnuǎn",
        targetTranslation = "Sinar matahari pagi menyinari permukaan lantai batu yang bersih, terasa luar biasa hangat.",
        options = listOf(
            "Sinar matahari pagi menyinari permukaan lantai batu yang bersih, terasa luar biasa hangat.",
            "Lampu jalan di sepanjang jembatan menyala terang menerangi kendaraan di malam hari.",
            "Aroma kopi segar dari kedai di sudut jalan langsung tercium saat melintas pagi ini.",
            "Suara kicau burung di taman kota terdengar sangat merdu menemani olahraga pagi."
        ),
        correctAnswer = "Sinar matahari pagi menyinari permukaan lantai batu yang bersih, terasa luar biasa hangat.",
        audioToSpeak = "清晨的阳光洒在干净的石板地面上格外温暖。"
    ),

    Exercise(
        id = "u144_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 气候 地区 的 土壤 成分 和 植被 类型 各不相同",
        targetPinyin = "Bùtóng qìhòu dìqū de tǔrǎng chéngfèn hé zhíbèi lèixíng gèbùxiāngtóng",
        targetTranslation = "Komposisi tanah dan jenis vegetasi di berbagai wilayah iklim berbeda satu sama lain.",
        options = listOf(
            "Komposisi tanah dan jenis vegetasi di berbagai wilayah iklim berbeda satu sama lain.",
            "Menu sarapan pagi di restoran hotel ini berganti setiap hari agar tamu tidak bosan.",
            "Jadwal keberangkatan kereta cepat menuju selatan tersedia setiap setengah jam sekali.",
            "Koleksi buku sains populer di perpustakaan daerah ini sangat diminati para pelajar."
        ),
        correctAnswer = "Komposisi tanah dan jenis vegetasi di berbagai wilayah iklim berbeda satu sama lain.",
        audioToSpeak = "不同气候地区的土壤成分和植被类型各不相同。"
    ),

    Exercise(
        id = "u144_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 片 沿海 地区 夏季 湿润 多雨 冬季 温和 舒适",
        targetPinyin = "Zhè piàn yánhǎi dìqū xiàjì shīrùn duōyǔ dōngjì wēnhé shūshì",
        targetTranslation = "Wilayah pesisir ini lembap dan sering hujan di musim panas, serta sejuk nyaman di musim dingin.",
        sentenceWithBlank = "________ pesisir ini lembap dan sering hujan di musim panas, serta sejuk nyaman di musim dingin.",
        options = listOf("Wilayah", "Ketebalan", "Bentuk", "Berat"),
        correctAnswer = "Wilayah",
        audioToSpeak = "这片沿海地区夏季湿润多雨冬季温和舒适。"
    ),

    Exercise(
        id = "u144_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lantai batu di halaman masih sedikit basah setelah hujan semalam.",
        targetHanzi = "雨后 院子 的 地面 还有点 湿",
        targetPinyin = "Yǔhòu yuànzi de dìmiàn háiyǒudiǎn shī",
        wordChips = listOf("雨后:Yǔhòu", "院子:yuànzi", "的:de", "地面:dìmiàn", "还有点:háiyǒudiǎn", "湿:shī"),
        correctAnswer = "雨后,院子,的,地面,还有点,湿",
        illustrationRes = 0,
        audioToSpeak = "雨后院子的地面还有点湿。"
    ),

    Exercise(
        id = "u144_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wilayah pegunungan ini kaya akan sumber air mineral alami.",
        targetHanzi = "这个 山区 地区 矿泉水 资源 丰富",
        targetPinyin = "Zhège shānqū dìqū kuàngquánshuǐ zīyuán fēngfù",
        wordChips = listOf("这个:Zhège", "山区:shānqū", "地区:dìqū", "矿泉水:kuàngquánshuǐ", "资源:zīyuán", "丰富:fēngfù"),
        correctAnswer = "这个,山区,地区,矿泉水,资源,丰富",
        audioToSpeak = "这个山区地区矿泉水资源丰富。"
    )
)
