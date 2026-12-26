package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 118 (New HSK 5) — Stage 4: 舍得, 身材, 蔬菜, 停留
val bab118Stage4Part1Exercises = listOf(
    Exercise(
        id = "u118_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        targetTranslation = "rela / tidak segan",
        correctAnswer = "rela / tidak segan",
        audioToSpeak = "舍得",
        pictureOptions = listOf(
            PictureOption("u118_s4_p1_q1_o_1", "rela / tidak segan", "", R.drawable.art_etq_gift, true),
            PictureOption("u118_s4_p1_q1_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u118_s4_p1_q1_o_3", "belanja di mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u118_s4_p1_q1_o_4", "hadiah piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u118_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身材",
        targetPinyin = "shēncái",
        targetTranslation = "postur tubuh",
        correctAnswer = "postur tubuh",
        audioToSpeak = "身材",
        pictureOptions = listOf(
            PictureOption("u118_s4_p1_q2_o_1", "postur tubuh", "", R.drawable.art_sport_fitness, true),
            PictureOption("u118_s4_p1_q2_o_2", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u118_s4_p1_q2_o_3", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u118_s4_p1_q2_o_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u118_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s4_p1_q3_1", "舍得", "shěde", "rela / tidak segan"),
            MatchPairItem("u118_s4_p1_q3_2", "身材", "shēncái", "postur tubuh"),
            MatchPairItem("u118_s4_p1_q3_3", "锻炼", "duànliàn", "berolahraga"),
            MatchPairItem("u118_s4_p1_q3_4", "健康", "jiànkāng", "sehat")
        )
    ),

    Exercise(
        id = "u118_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rela / tidak segan",
        sentenceWithBlank = "舍得 (________)",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        correctAnswer = "shede",
        keyboardKeys = listOf("s", "h", "e", "d", "a", "i", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "舍得"
    ),

    Exercise(
        id = "u118_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "postur tubuh",
        sentenceWithBlank = "身材 (________)",
        targetHanzi = "身材",
        targetPinyin = "shēncái",
        correctAnswer = "shencai",
        keyboardKeys = listOf("s", "h", "e", "n", "c", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "身材"
    ),

    Exercise(
        id = "u118_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 让 家人 吃 得 健康 她 总是 舍得 买 有机 食材",
        targetPinyin = "Wèile ràng jiārén chī de jiànkāng tā zǒngshì shěde mǎi yǒujī shícái",
        targetTranslation = "Agar keluarga makan sehat, ia selalu rela membeli bahan pangan organik.",
        options = listOf(
            "Agar keluarga makan sehat, ia selalu rela membeli bahan pangan organik.",
            "Agar rumah tampak asri, ia selalu rajin menyiram bunga di teras.",
            "Agar tidur lebih nyenyak, ia selalu minum segelas air hangat sebelum tidur.",
            "Agar tepat waktu, ia selalu berangkat menuju kantor setengah jam lebih awal."
        ),
        correctAnswer = "Agar keluarga makan sehat, ia selalu rela membeli bahan pangan organik.",
        audioToSpeak = "为了让家人吃得健康她总是舍得买有机食材。"
    ),

    Exercise(
        id = "u118_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 合理 饮食 与 规律 运动 让 她 保持 苗条 身材",
        targetPinyin = "Jiānchí hélǐ yǐnshí yǔ guīlǜ yùndòng ràng tā bǎochí miáotiao shēncái",
        targetTranslation = "Tekun menjaga pola makan seimbang dan olahraga teratur membuatnya menjaga postur tubuh bugar.",
        options = listOf(
            "Tekun menjaga pola makan seimbang dan olahraga teratur membuatnya menjaga postur tubuh bugar.",
            "Tekun berlatih menulis karakter setiap hari membuatnya lancar membaca koran.",
            "Tekun mencatat pengeluaran bulanan membuatnya mampu menabung lebih cepat.",
            "Tekun berdiskusi bersama rekan kerja membuatnya menyelesaikan proyek lebih awal."
        ),
        correctAnswer = "Tekun menjaga pola makan seimbang dan olahraga teratur membuatnya menjaga postur tubuh bugar.",
        audioToSpeak = "坚持合理饮食与规律运动让她保持苗条身材。"
    ),

    Exercise(
        id = "u118_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 对 朋友 非常 大方 总是 舍得 分享 美食",
        targetPinyin = "Tā duì péngyou fēicháng dàfang zǒngshì shěde fēnxiǎng měishí",
        targetTranslation = "Ia sangat murah hati kepada teman, selalu rela berbagi makanan lezat.",
        sentenceWithBlank = "Ia sangat murah hati kepada teman, selalu ________ berbagi makanan lezat.",
        options = listOf("rela", "lupa", "takut", "malas"),
        correctAnswer = "rela",
        audioToSpeak = "他对朋友非常大方总是舍得分享美食。"
    ),

    Exercise(
        id = "u118_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga lari pagi sangat membantu menjaga kebugaran dan postur tubuh.",
        targetHanzi = "坚持 锻炼 有助于 保持 身材",
        targetPinyin = "Jiānchí duànliàn yǒuzhùyú bǎochí shēncái",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "有助于:yǒuzhùyú", "保持:bǎochí", "身材:shēncái"),
        correctAnswer = "坚持,锻炼,有助于,保持,身材",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼有助于保持身材。"
    ),

    Exercise(
        id = "u118_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia rela meluangkan waktu untuk belajar memasak hidangan sehat.",
        targetHanzi = "她 舍得 花 时间 学 做菜",
        targetPinyin = "Tā shěde huā shíjiān xué zuòcài",
        wordChips = listOf("她:Tā", "舍得:shěde", "花:huā", "时间:shíjiān", "学:xué", "做菜:zuòcài"),
        correctAnswer = "她,舍得,花,时间,学,做菜",
        audioToSpeak = "她舍得花时间学做菜。"
    )
)

val bab118Stage4Part2Exercises = listOf(
    Exercise(
        id = "u118_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蔬菜",
        targetPinyin = "shūcài",
        targetTranslation = "sayuran",
        correctAnswer = "sayuran",
        audioToSpeak = "蔬菜",
        pictureOptions = listOf(
            PictureOption("u118_s4_p2_q1_o_1", "sayuran", "", R.drawable.art_med_healthy, true),
            PictureOption("u118_s4_p2_q1_o_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s4_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u118_s4_p2_q1_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u118_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        targetTranslation = "singgah / bertahan",
        correctAnswer = "singgah / bertahan",
        audioToSpeak = "停留",
        pictureOptions = listOf(
            PictureOption("u118_s4_p2_q2_o_1", "singgah / bertahan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u118_s4_p2_q2_o_2", "berangkat", "", R.drawable.art_trans_go, false),
            PictureOption("u118_s4_p2_q2_o_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u118_s4_p2_q2_o_4", "bermain bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u118_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s4_p2_q3_1", "蔬菜", "shūcài", "sayuran"),
            MatchPairItem("u118_s4_p2_q3_2", "停留", "tíngliú", "singgah / bertahan"),
            MatchPairItem("u118_s4_p2_q3_3", "清淡", "qīngdàn", "ringan / tidak berminyak"),
            MatchPairItem("u118_s4_p2_q3_4", "短暂", "duǎnzàn", "singkat")
        )
    ),

    Exercise(
        id = "u118_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sayuran",
        sentenceWithBlank = "蔬菜 (________)",
        targetHanzi = "蔬菜",
        targetPinyin = "shūcài",
        correctAnswer = "shucai",
        keyboardKeys = listOf("s", "h", "u", "c", "a", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "蔬菜"
    ),

    Exercise(
        id = "u118_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "singgah / bertahan",
        sentenceWithBlank = "停留 (________)",
        targetHanzi = "停留",
        targetPinyin = "tíngliú",
        correctAnswer = "tingliu",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "停留"
    ),

    Exercise(
        id = "u118_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农贸 市场 清晨 的 新鲜 蔬菜 品种 特别 齐全",
        targetPinyin = "Nóngmào shìchǎng qīngchén de xīnxiān shūcài pǐnzhǒng tèbié qíquán",
        targetTranslation = "Jenis sayuran segar di pasar pagi sangat lengkap sekali.",
        options = listOf(
            "Jenis sayuran segar di pasar pagi sangat lengkap sekali.",
            "Jenis buku cerita di toko buku baru sangat beragam sekali.",
            "Jenis pakaian musim dingin di pusat perbelanjaan sangat modis sekali.",
            "Jenis alat tulis di koperasi sekolah sangat terjangkau sekali."
        ),
        correctAnswer = "Jenis sayuran segar di pasar pagi sangat lengkap sekali.",
        audioToSpeak = "农贸市场清晨的新鲜蔬菜品种特别齐全。"
    ),

    Exercise(
        id = "u118_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 趟 列车 只 在 这 个 小站 停留 三 分钟",
        targetPinyin = "Zhè tàng lièchē zhǐ zài zhè gè xiǎozhàn tíngliú sān fēnzhōng",
        targetTranslation = "Kereta ini hanya berhenti singgah selama tiga menit di stasiun kecil ini.",
        options = listOf(
            "Kereta ini hanya berhenti singgah selama tiga menit di stasiun kecil ini.",
            "Pesawat ini akan mendarat tepat waktu di bandara internasional besok pagi.",
            "Bus wisata ini akan berangkat dari depan hotel pukul delapan pagi.",
            "Kapal feri ini akan berlayar menyeberangi selat selama satu jam."
        ),
        correctAnswer = "Kereta ini hanya berhenti singgah selama tiga menit di stasiun kecil ini.",
        audioToSpeak = "这趟列车只在这个小站停留三分钟。"
    ),

    Exercise(
        id = "u118_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 适量 摄入 绿色 蔬菜 对 身体 很 有益",
        targetPinyin = "Měitiān shìliàng shèrù lǜsè shūcài duì shēntǐ hěn yǒuyì",
        targetTranslation = "Mengonsumsi sayuran hijau secukupnya setiap hari sangat bermanfaat bagi tubuh.",
        sentenceWithBlank = "Mengonsumsi ________ hijau secukupnya setiap hari sangat bermanfaat bagi tubuh.",
        options = listOf("sayuran", "bensin", "koper", "bahan ajar"),
        correctAnswer = "sayuran",
        audioToSpeak = "每天适量摄入绿色蔬菜对身体很有益。"
    ),

    Exercise(
        id = "u118_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami singgah sebentar di kota ini untuk mencicipi kuliner lokal.",
        targetHanzi = "我们 在 这 座 城市 停留 两 天",
        targetPinyin = "Wǒmen zài zhè zuò chéngshì tíngliú liǎng tiān",
        wordChips = listOf("我们:Wǒmen", "在:zài", "这:zhè", "座:zuò", "城市:chéngshì", "停留:tíngliú", "两:liǎng", "天:tiān"),
        correctAnswer = "我们,在,这,座,城市,停留,两,天",
        illustrationRes = 0,
        audioToSpeak = "我们在这座城市停留两天。"
    ),

    Exercise(
        id = "u118_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu mencuci sayuran segar sebelum mulai memasak makan malam.",
        targetHanzi = "妈妈 正在 清洗 新鲜 蔬菜",
        targetPinyin = "Māma zhèngzài qīngxǐ xīnxiān shūcài",
        wordChips = listOf("妈妈:Māma", "正在:zhèngzài", "清洗:qīngxǐ", "新鲜:xīnxiān", "蔬菜:shūcài"),
        correctAnswer = "妈妈,正在,清洗,新鲜,蔬菜",
        audioToSpeak = "妈妈正在清洗新鲜蔬菜。"
    )
)
