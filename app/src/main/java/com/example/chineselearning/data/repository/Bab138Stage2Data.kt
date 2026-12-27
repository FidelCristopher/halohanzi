package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 138 (New HSK 5) — Stage 2: 满足, 陌生, 木头, 农民
val bab138Stage2Part1Exercises = listOf(
    Exercise(
        id = "u138_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满足",
        targetPinyin = "mǎnzú",
        targetTranslation = "puas / memenuhi",
        correctAnswer = "puas / memenuhi",
        audioToSpeak = "满足",
        pictureOptions = listOf(
            PictureOption("u138_s2_p1_q1_o_1", "puas / memenuhi", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u138_s2_p1_q1_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u138_s2_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u138_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陌生",
        targetPinyin = "mòshēng",
        targetTranslation = "asing / tidak dikenal",
        correctAnswer = "asing / tidak dikenal",
        audioToSpeak = "陌生",
        pictureOptions = listOf(
            PictureOption("u138_s2_p1_q2_o_1", "asing / tidak dikenal", "", R.drawable.art_log_question, true),
            PictureOption("u138_s2_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s2_p1_q2_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s2_p1_q2_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u138_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s2_p1_q3_1", "满足", "mǎnzú", "puas / memenuhi"),
            MatchPairItem("u138_s2_p1_q3_2", "陌生", "mòshēng", "asing / belum kenal"),
            MatchPairItem("u138_s2_p1_q3_3", "需求", "xūqiú", "kebutuhan"),
            MatchPairItem("u138_s2_p1_q3_4", "环境", "huánjìng", "lingkungan")
        )
    ),

    Exercise(
        id = "u138_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas / memenuhi",
        sentenceWithBlank = "满足 (________)",
        targetHanzi = "满足",
        targetPinyin = "mǎnzú",
        correctAnswer = "manzu",
        keyboardKeys = listOf("m", "a", "n", "z", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "满足"
    ),

    Exercise(
        id = "u138_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asing / tidak dikenal",
        sentenceWithBlank = "陌生 (________)",
        targetHanzi = "陌生",
        targetPinyin = "mòshēng",
        correctAnswer = "mosheng",
        keyboardKeys = listOf("m", "o", "s", "h", "e", "n", "g", "a", "i", "u", "b", "d"),
        audioToSpeak = "陌生"
    ),

    Exercise(
        id = "u138_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 农场 生产 的 有机 蔬菜 能 满足 全 县 的 需求",
        targetPinyin = "Zhè piàn nóngchǎng shēngchǎn de yǒujī shūcài néng mǎnzú quán xiàn de xūqiú",
        targetTranslation = "Sayuran organik yang dihasilkan kebun ini mampu memenuhi kebutuhan seluruh kabupaten.",
        options = listOf(
            "Sayuran organik yang dihasilkan kebun ini mampu memenuhi kebutuhan seluruh kabupaten.",
            "Kereta cepat yang beroperasi hari ini menghubungkan dua pelabuhan besar di selatan.",
            "Buku panduan yang baru terbit ini memuat peta lengkap seluruh jalur pendakian.",
            "Lampu taman yang baru dipasang ini menyala otomatis saat hari mulai gelap."
        ),
        correctAnswer = "Sayuran organik yang dihasilkan kebun ini mampu memenuhi kebutuhan seluruh kabupaten.",
        audioToSpeak = "这片农场生产的有机蔬菜能满足全县的需求。"
    ),

    Exercise(
        id = "u138_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 来到 一 座 陌生 的 城市 时 难免 会 感到 有些 孤单",
        targetPinyin = "Gāng láidào yí zuò mòshēng de chéngshì shí nánmiǎn huì gǎndào yǒuxiē gūdān",
        targetTranslation = "Saat baru tiba di kota yang asing, wajar jika terkadang merasa sedikit kesepian.",
        options = listOf(
            "Saat baru tiba di kota yang asing, wajar jika terkadang merasa sedikit kesepian.",
            "Saat berjalan di kebun bunga mawar, aroma harumnya langsung tercium dari jauh.",
            "Saat musim panen padi tiba, seluruh warga desa bekerja sama dengan penuh semangat.",
            "Saat hujan sore berhenti, pelangi indah muncul melengkung di langit sebelah timur."
        ),
        correctAnswer = "Saat baru tiba di kota yang asing, wajar jika terkadang merasa sedikit kesepian.",
        audioToSpeak = "刚来到一座陌生的城市时难免会感到有些孤单。"
    ),

    Exercise(
        id = "u138_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看着 院子 里 亲手 种 的 花 开 了 奶奶 感到 非常 满足",
        targetPinyin = "Kànzhe yuànzi lǐ qīnshǒu zhòng de huā kāi le nǎinai gǎndào fēicháng mǎnzú",
        targetTranslation = "Melihat bunga yang ditanam sendiri di halaman bermekaran, nenek merasa sangat puas.",
        sentenceWithBlank = "Melihat bunga yang ditanam sendiri di halaman bermekaran, nenek merasa sangat ________.",
        options = listOf("puas", "asing", "mendebarkan", "mendasar"),
        correctAnswer = "puas",
        audioToSpeak = "看着院子里亲手种的花开了奶奶感到非常满足。"
    ),

    Exercise(
        id = "u138_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sama sekali tidak asing dengan nama tanaman obat ini.",
        targetHanzi = "我 对 这 种 植物 并 不 陌生",
        targetPinyin = "Wǒ duì zhè zhǒng zhíwù bìng bù mòshēng",
        wordChips = listOf("我:Wǒ", "对:duì", "这:zhè", "种:zhǒng", "植物:zhíwù", "并:bìng", "不:bù", "陌生:mòshēng"),
        correctAnswer = "我,对,这,种,植物,并,不,陌生",
        illustrationRes = 0,
        audioToSpeak = "我对这种植物并不陌生。"
    ),

    Exercise(
        id = "u138_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini menyediakan beragam produk untuk memenuhi kebutuhan pelanggan.",
        targetHanzi = "这 家 店 能 满足 顾客 的 需求",
        targetPinyin = "Zhè jiā diàn néng mǎnzú gùkè de xūqiú",
        wordChips = listOf("这:Zhè", "家:jiā", "店:diàn", "能:néng", "满足:mǎnzú", "顾客:gùkè", "的:de", "需求:xūqiú"),
        correctAnswer = "这,家,店,能,满足,顾客,的,需求",
        audioToSpeak = "这家店能满足顾客的需求。"
    )
)

val bab138Stage2Part2Exercises = listOf(
    Exercise(
        id = "u138_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "木头",
        targetPinyin = "mùtou",
        targetTranslation = "kayu",
        correctAnswer = "kayu",
        audioToSpeak = "木头",
        pictureOptions = listOf(
            PictureOption("u138_s2_p2_q1_o_1", "kayu", "", R.drawable.art_fam_chair, true),
            PictureOption("u138_s2_p2_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s2_p2_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s2_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u138_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农民",
        targetPinyin = "nóngmín",
        targetTranslation = "petani",
        correctAnswer = "petani",
        audioToSpeak = "农民",
        pictureOptions = listOf(
            PictureOption("u138_s2_p2_q2_o_1", "petani", "", R.drawable.art_person_single, true),
            PictureOption("u138_s2_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u138_s2_p2_q2_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u138_s2_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u138_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s2_p2_q3_1", "木头", "mùtou", "kayu"),
            MatchPairItem("u138_s2_p2_q3_2", "农民", "nóngmín", "petani"),
            MatchPairItem("u138_s2_p2_q3_3", "家具", "jiājù", "perabotan"),
            MatchPairItem("u138_s2_p2_q3_4", "丰收", "fēngshōu", "panen raya")
        )
    ),

    Exercise(
        id = "u138_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kayu",
        sentenceWithBlank = "木头 (________)",
        targetHanzi = "木头",
        targetPinyin = "mùtou",
        correctAnswer = "mutou",
        keyboardKeys = listOf("m", "u", "t", "o", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "木头"
    ),

    Exercise(
        id = "u138_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petani",
        sentenceWithBlank = "农民 (________)",
        targetHanzi = "农民",
        targetPinyin = "nóngmín",
        correctAnswer = "nongmin",
        keyboardKeys = listOf("n", "o", "g", "m", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "农民"
    ),

    Exercise(
        id = "u138_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 结实 的 餐桌 是 爷爷 用 天然 木头 亲手 做 的",
        targetPinyin = "Zhè zhāng jiēshi de cānzhuō shì yéye yòng tiānrán mùtou qīnshǒu zuò de",
        targetTranslation = "Meja makan yang kokoh ini dibuat sendiri oleh kakek dari kayu alami.",
        options = listOf(
            "Meja makan yang kokoh ini dibuat sendiri oleh kakek dari kayu alami.",
            "Syal hangat berwarna biru ini dirajut sendiri oleh ibu menjelang musim dingin.",
            "Roti gandum yang harum ini dipanggang sendiri oleh kakak untuk sarapan pagi.",
            "Lukisan pemandangan danau ini digambar sendiri oleh adik saat liburan sekolah."
        ),
        correctAnswer = "Meja makan yang kokoh ini dibuat sendiri oleh kakek dari kayu alami.",
        audioToSpeak = "这张结实的餐桌是爷爷用天然木头亲手做的。"
    ),

    Exercise(
        id = "u138_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 稻谷 金黄 农民 们 脸 上 洋溢 着 丰收 的 喜悦",
        targetPinyin = "Qiūtiān dàogǔ jīnhuáng nóngmín men liǎn shàng yángyì zhe fēngshōu de xǐyuè",
        targetTranslation = "Di musim gugur padi menguning keemasan, wajah para petani memancarkan sukacita panen raya.",
        options = listOf(
            "Di musim gugur padi menguning keemasan, wajah para petani memancarkan sukacita panen raya.",
            "Di musim semi taman kota penuh warna, banyak warga berfoto di bawah pohon bunga.",
            "Di musim panas pantai sangat ramai, anak-anak bermain pasir sambil tertawa riang.",
            "Di musim dingin pegunungan bersalju putih, suasana desa terlihat sangat tenang dan damai."
        ),
        correctAnswer = "Di musim gugur padi menguning keemasan, wajah para petani memancarkan sukacita panen raya.",
        audioToSpeak = "秋天稻谷金黄农民们脸上洋溢着丰收的喜悦。"
    ),

    Exercise(
        id = "u138_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每一 粒 粮食 都 凝聚 着 农民 辛勤 耕作 的 汗水",
        targetPinyin = "Měiyī lì liángshi dōu níngjù zhe nóngmín xīnqín gēngzuò de hànshuǐ",
        targetTranslation = "Setiap butir beras mengandung keringat kerja keras para petani.",
        sentenceWithBlank = "Setiap butir beras mengandung keringat kerja keras para ________.",
        options = listOf("petani", "kayu", "benih", "kabupaten"),
        correctAnswer = "petani",
        audioToSpeak = "每一粒粮食都凝聚着农民辛勤耕作的汗水。"
    ),

    Exercise(
        id = "u138_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pondok kecil di tengah hutan ini seluruhnya dibangun dari kayu.",
        targetHanzi = "森林 里 的 小屋 全 是 木头 建 的",
        targetPinyin = "Sēnlín lǐ de xiǎowū quán shì mùtou jiàn de",
        wordChips = listOf("森林:Sēnlín", "里:lǐ", "的:de", "小屋:xiǎowū", "全:quán", "是:shì", "木头:mùtou", "建:jiàn", "的:de"),
        correctAnswer = "森林,里,的,小屋,全,是,木头,建,的",
        illustrationRes = 0,
        audioToSpeak = "森林里的小屋全是木头建的。"
    ),

    Exercise(
        id = "u138_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para petani bekerja keras di ladang sejak pagi hari.",
        targetHanzi = "农民 们 一 大早 就 在 田里 干活",
        targetPinyin = "Nóngmín men yí dàzǎo jiù zài tiánlǐ gànhuó",
        wordChips = listOf("农民:Nóngmín", "们:men", "一:yí", "大早:dàzǎo", "就:jiù", "在:zài", "田里:tiánlǐ", "干活:gànhuó"),
        correctAnswer = "农民,们,一,大早,就,在,田里,干活",
        audioToSpeak = "农民们一大早就在田里干活。"
    )
)
