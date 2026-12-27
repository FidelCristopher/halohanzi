package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 135 (New HSK 5) — Stage 2: 精力, 具体, 力, 连忙
val bab135Stage2Part1Exercises = listOf(
    Exercise(
        id = "u135_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精力",
        targetPinyin = "jīnglì",
        targetTranslation = "energi / semangat kerja",
        correctAnswer = "energi / semangat kerja",
        audioToSpeak = "精力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p1_q1_o_1", "energi / semangat kerja", "", R.drawable.art_sport_fitness, true),
            PictureOption("u135_s2_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u135_s2_p1_q1_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s2_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u135_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "具体",
        targetPinyin = "jùtǐ",
        targetTranslation = "spesifik / konkret",
        correctAnswer = "spesifik / konkret",
        audioToSpeak = "具体",
        pictureOptions = listOf(
            PictureOption("u135_s2_p1_q2_o_1", "spesifik / konkret", "", R.drawable.art_work_clipboard, true),
            PictureOption("u135_s2_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s2_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u135_s2_p1_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u135_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s2_p1_q3_1", "精力", "jīnglì", "energi / stamina"),
            MatchPairItem("u135_s2_p1_q3_2", "具体", "jùtǐ", "spesifik / rinci"),
            MatchPairItem("u135_s2_p1_q3_3", "充沛", "chōngpèi", "berlimpah"),
            MatchPairItem("u135_s2_p1_q3_4", "安排", "ānpái", "rencana / jadwal")
        )
    ),

    Exercise(
        id = "u135_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi / semangat kerja",
        sentenceWithBlank = "精力 (________)",
        targetHanzi = "精力",
        targetPinyin = "jīnglì",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "精力"
    ),

    Exercise(
        id = "u135_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "spesifik / konkret",
        sentenceWithBlank = "具体 (________)",
        targetHanzi = "具体",
        targetPinyin = "jùtǐ",
        correctAnswer = "juti",
        keyboardKeys = listOf("j", "u", "t", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "具体"
    ),

    Exercise(
        id = "u135_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保证 充足 睡眠 才能 让 我们 白天 保持 充沛 的 精力",
        targetPinyin = "Bǎozhèng chōngzú shuìmián cáinéng ràng wǒmen báitiān bǎochí chōngpèi de jīnglì",
        targetTranslation = "Menjamin tidur yang cukup barulah membuat kita tetap berenergi penuh di siang hari.",
        options = listOf(
            "Menjamin tidur yang cukup barulah membuat kita tetap berenergi penuh di siang hari.",
            "Menyiapkan bahan makanan sejak malam membuat sarapan pagi lebih cepat tersaji.",
            "Menyiram tanaman di sore hari membuat bunga di halaman tetap segar setiap hari.",
            "Membawa peta wisata di saku memudahkan kita menemukan lokasi museum kota."
        ),
        correctAnswer = "Menjamin tidur yang cukup barulah membuat kita tetap berenergi penuh di siang hari.",
        audioToSpeak = "保证充足睡眠才能让我们白天保持充沛的精力。"
    ),

    Exercise(
        id = "u135_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于 周末 郊游 的 具体 时间 和 集合 地点 请 看 群 通知",
        targetPinyin = "Guānyú zhōumò jiāoyóu de jùtǐ shíjiān hé jíhé dìdiǎn qǐng kàn qún tōngzhī",
        targetTranslation = "Mengenai waktu spesifik dan titik kumpul piknik akhir pekan, silakan lihat pengumuman grup.",
        options = listOf(
            "Mengenai waktu spesifik dan titik kumpul piknik akhir pekan, silakan lihat pengumuman grup.",
            "Mengenai resep kue cokelat buatan ibu, semua bahan utamanya mudah ditemukan di toko.",
            "Mengenai pemandangan musim gugur di taman kota, daun-daun mulai berubah kuning keemasan.",
            "Mengenai layanan bus malam bandara, penumpang bisa membeli tiket langsung di loket."
        ),
        correctAnswer = "Mengenai waktu spesifik dan titik kumpul piknik akhir pekan, silakan lihat pengumuman grup.",
        audioToSpeak = "关于周末郊游的具体时间和集合地点请看群通知。"
    ),

    Exercise(
        id = "u135_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 把 你 遇到 的 具体 问题 写 清楚 方便 我们 解决",
        targetPinyin = "Qǐng bǎ nǐ yùdào de jùtǐ wèntí xiě qīngchu fāngbiàn wǒmen jiějué",
        targetTranslation = "Tolong tuliskan dengan jelas masalah spesifik yang kamu hadapi agar mudah kami selesaikan.",
        sentenceWithBlank = "Tolong tuliskan dengan jelas masalah ________ yang kamu hadapi agar mudah kami selesaikan.",
        options = listOf("spesifik", "misterius", "kuat", "kuno"),
        correctAnswer = "spesifik",
        audioToSpeak = "请把你遇到的具体问题写清楚方便我们解决。"
    ),

    Exercise(
        id = "u135_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun sibuk, ia selalu tampak penuh energi setiap hari.",
        targetHanzi = "他 每天 都 显得 精力 特别 充沛",
        targetPinyin = "Tā měitiān dōu xiǎnde jīnglì tèbié chōngpèi",
        wordChips = listOf("他:Tā", "每天:měitiān", "都:dōu", "显得:xiǎnde", "精力:jīnglì", "特别:tèbié", "充沛:chōngpèi"),
        correctAnswer = "他,每天,都,显得,精力,特别,充沛",
        illustrationRes = 0,
        audioToSpeak = "他每天都显得精力特别充沛。"
    ),

    Exercise(
        id = "u135_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami belum menentukan jadwal spesifik untuk rapat besok.",
        targetHanzi = "明天 开会 的 具体 时间 还 没 定",
        targetPinyin = "Míngtiān kāihuì de jùtǐ shíjiān hái méi dìng",
        wordChips = listOf("明天:Míngtiān", "开会:kāihuì", "的:de", "具体:jùtǐ", "时间:shíjiān", "还:hái", "没:méi", "定:dìng"),
        correctAnswer = "明天,开会,的,具体,时间,还,没,定",
        audioToSpeak = "明天开会的具体时间还没定。"
    )
)

val bab135Stage2Part2Exercises = listOf(
    Exercise(
        id = "u135_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力",
        targetPinyin = "lì",
        targetTranslation = "tenaga / daya / gaya",
        correctAnswer = "tenaga / daya / gaya",
        audioToSpeak = "力",
        pictureOptions = listOf(
            PictureOption("u135_s2_p2_q1_o_1", "tenaga / daya / gaya", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s2_p2_q1_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u135_s2_p2_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s2_p2_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u135_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连忙",
        targetPinyin = "liánmáng",
        targetTranslation = "segera / cepat-cepat",
        correctAnswer = "segera / cepat-cepat",
        audioToSpeak = "连忙",
        pictureOptions = listOf(
            PictureOption("u135_s2_p2_q2_o_1", "segera / cepat-cepat", "", R.drawable.art_trans_go, true),
            PictureOption("u135_s2_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u135_s2_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s2_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u135_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s2_p2_q3_1", "力", "lì", "tenaga / daya"),
            MatchPairItem("u135_s2_p2_q3_2", "连忙", "liánmáng", "segera / cepat-cepat"),
            MatchPairItem("u135_s2_p2_q3_3", "道歉", "dàoqiàn", "minta maaf"),
            MatchPairItem("u135_s2_p2_q3_4", "帮忙", "bāngmáng", "membantu")
        )
    ),

    Exercise(
        id = "u135_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga / daya / gaya",
        sentenceWithBlank = "力 (________)",
        targetHanzi = "力",
        targetPinyin = "lì",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "力"
    ),

    Exercise(
        id = "u135_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / cepat-cepat",
        sentenceWithBlank = "连忙 (________)",
        targetHanzi = "连忙",
        targetPinyin = "liánmáng",
        correctAnswer = "lianmang",
        keyboardKeys = listOf("l", "i", "a", "n", "m", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "连忙"
    ),

    Exercise(
        id = "u135_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 用 尽 全身 力 气 终于 把 那 个 重 箱子 搬 上 了 楼",
        targetPinyin = "Tā yòng jìn quánshēn lì qì zhōngyú bǎ nà gè zhòng xiāngzi bān shàng le lóu",
        targetTranslation = "Ia mengerahkan seluruh tenaganya dan akhirnya berhasil mengangkat koper berat itu ke lantai atas.",
        options = listOf(
            "Ia mengerahkan seluruh tenaganya dan akhirnya berhasil mengangkat koper berat itu ke lantai atas.",
            "Ia menyeduh secangkir teh melati hangat sambil mendengarkan hujan di luar jendela.",
            "Ia mencatat semua kosakata baru dengan rapi di buku catatan sakunya setiap malam.",
            "Ia mengajak anjing peliharaannya berjalan santai mengelilingi taman kompleks sore ini."
        ),
        correctAnswer = "Ia mengerahkan seluruh tenaganya dan akhirnya berhasil mengangkat koper berat itu ke lantai atas.",
        audioToSpeak = "他用尽全身力气终于把那个重箱子搬上了楼。"
    ),

    Exercise(
        id = "u135_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发现 自己 拿 错 了 雨伞 她 连忙 向 同事 道歉 并 归还",
        targetPinyin = "Fāxiàn zìjǐ ná cuò le yǔsǎn tā liánmáng xiàng tóngshì dàoqiàn bìng guīhuán",
        targetTranslation = "Menyadari salah mengambil payung, ia cepat-cepat meminta maaf kepada rekan kerja dan mengembalikannya.",
        options = listOf(
            "Menyadari salah mengambil payung, ia cepat-cepat meminta maaf kepada rekan kerja dan mengembalikannya.",
            "Menyadari cuaca semakin cerah, kami memutuskan makan siang di teras luar restoran.",
            "Menyadari jadwal kereta masih lama, ia duduk membaca majalah di ruang tunggu.",
            "Menyadari stok buah di kulkas habis, ayah mampir ke pasar swalayan sepulang kerja."
        ),
        correctAnswer = "Menyadari salah mengambil payung, ia cepat-cepat meminta maaf kepada rekan kerja dan mengembalikannya.",
        audioToSpeak = "发现自己拿错了雨伞她连忙向同事道歉并归还。"
    ),

    Exercise(
        id = "u135_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看到 客人 进门 主人 连忙 微笑 着 倒 上 热茶 招待",
        targetPinyin = "Kàndào kèrén jìnmén zhǔrén liánmáng wēixiào zhe dào shàng rèchá zhāodài",
        targetTranslation = "Melihat tamu masuk pintu, tuan rumah cepat-cepat tersenyum dan menuangkan teh hangat.",
        sentenceWithBlank = "Melihat tamu masuk pintu, tuan rumah ________ tersenyum dan menuangkan teh hangat.",
        options = listOf("cepat-cepat", "misterius", "spesifik", "insomnia"),
        correctAnswer = "cepat-cepat",
        audioToSpeak = "看到客人进门主人连忙微笑着倒上热茶招待。"
    ),

    Exercise(
        id = "u135_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja sama semua orang menghasilkan tenaga yang luar biasa besar.",
        targetHanzi = "大家 齐心 协力 力量 就 会 很 大",
        targetPinyin = "Dàjiā qíxīn xiélì lìliàng jiù huì hěn dà",
        wordChips = listOf("大家:Dàjiā", "齐心:qíxīn", "协力:xiélì", "力量:lìliàng", "就:jiù", "会:huì", "很:hěn", "大:dà"),
        correctAnswer = "大家,齐心,协力,力量,就,会,很,大",
        illustrationRes = 0,
        audioToSpeak = "大家齐心协力力量就会很大。"
    ),

    Exercise(
        id = "u135_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar bel pintu berbunyi, ibu cepat-cepat pergi membuka pintu.",
        targetHanzi = "听到 门铃 响 妈妈 连忙 去 开门",
        targetPinyin = "Tīngdào ménlíng xiǎng māma liánmáng qù kāimén",
        wordChips = listOf("听到:Tīngdào", "门铃:ménlíng", "响:xiǎng", "妈妈:māma", "连忙:liánmáng", "去:qù", "开门:kāimén"),
        correctAnswer = "听到,门铃,响,妈妈,连忙,去,开门",
        audioToSpeak = "听到门铃响妈妈连忙去开门。"
    )
)
