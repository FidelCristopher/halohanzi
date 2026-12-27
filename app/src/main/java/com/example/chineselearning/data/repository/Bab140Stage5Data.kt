package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 140 (New HSK 5) — Stage 5: 依然, 站台, 挣, 自动
val bab140Stage5Part1Exercises = listOf(
    Exercise(
        id = "u140_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        targetTranslation = "tetap / masih tetap",
        correctAnswer = "tetap / masih tetap",
        audioToSpeak = "依然",
        pictureOptions = listOf(
            PictureOption("u140_s5_p1_q1_o_1", "tetap / masih tetap", "", R.drawable.art_weather_sunny, true),
            PictureOption("u140_s5_p1_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s5_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s5_p1_q1_o_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u140_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        targetTranslation = "peron stasiun",
        correctAnswer = "peron stasiun",
        audioToSpeak = "站台",
        pictureOptions = listOf(
            PictureOption("u140_s5_p1_q2_o_1", "peron stasiun", "", R.drawable.art_trans_train_station, true),
            PictureOption("u140_s5_p1_q2_o_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u140_s5_p1_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u140_s5_p1_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u140_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s5_p1_q3_1", "依然", "yīrán", "masih tetap"),
            MatchPairItem("u140_s5_p1_q3_2", "站台", "zhàntái", "peron stasiun"),
            MatchPairItem("u140_s5_p1_q3_3", "列车", "lièchē", "kereta api"),
            MatchPairItem("u140_s5_p1_q3_4", "坚守", "jiānshǒu", "bertahan / berjaga")
        )
    ),

    Exercise(
        id = "u140_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetap / masih tetap",
        sentenceWithBlank = "依然 (________)",
        targetHanzi = "依然",
        targetPinyin = "yīrán",
        correctAnswer = "yiran",
        keyboardKeys = listOf("y", "i", "r", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "依然"
    ),

    Exercise(
        id = "u140_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peron stasiun",
        sentenceWithBlank = "站台 (________)",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        correctAnswer = "zhantai",
        keyboardKeys = listOf("z", "h", "a", "n", "t", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "站台"
    ),

    Exercise(
        id = "u140_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 外面 刮风 下雨 抢修 工人 们 依然 坚守 在 一线",
        targetPinyin = "Suīrán wàimiàn guāfēng xiàyǔ qiǎngxiū gōngrén men yīrán jiānshǒu zài yíxiàn",
        targetTranslation = "Meskipun di luar berangin dan hujan, para pekerja perbaikan tetap berjaga di garis depan.",
        options = listOf(
            "Meskipun di luar berangin dan hujan, para pekerja perbaikan tetap berjaga di garis depan.",
            "Meskipun akhir pekan ini cukup sibuk, kami tetap menyempatkan makan malam bersama.",
            "Meskipun jaraknya tidak terlalu jauh, ia tetap memilih berangkat lebih awal ke stasiun.",
            "Meskipun buku ini cukup tebal, ceritanya sangat menarik sehingga cepat sekali tamat."
        ),
        correctAnswer = "Meskipun di luar berangin dan hujan, para pekerja perbaikan tetap berjaga di garis depan.",
        audioToSpeak = "虽然外面刮风下雨抢修工人们依然坚守在一线。"
    ),

    Exercise(
        id = "u140_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "受 暴雨 影响 列车 晚点 请 旅客 在 站台 安全线 内 候车",
        targetPinyin = "Shòu bàoyǔ yǐngxiǎng lièchē wǎndiǎn qǐng lǚkè zài zhàntái ānquánxiàn nèi hòuchē",
        targetTranslation = "Karena hujan badai kereta tertunda, harap penumpang menunggu di dalam garis aman peron.",
        options = listOf(
            "Karena hujan badai kereta tertunda, harap penumpang menunggu di dalam garis aman peron.",
            "Karena cuaca cerah hari ini, banyak keluarga piknik di padang rumput dekat danau.",
            "Karena stok buah sangat melimpah, harga mangga di pasar pagi jauh lebih murah.",
            "Karena ruang rapat sedang dipakai, diskusi proyek dipindahkan ke ruang kerja lantai tiga."
        ),
        correctAnswer = "Karena hujan badai kereta tertunda, harap penumpang menunggu di dalam garis aman peron.",
        audioToSpeak = "受暴雨影响列车晚点请旅客在站台安全线内候车。"
    ),

    Exercise(
        id = "u140_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 各位 乘客 拿 好 随身 行李 按 指示 标志 前往 三号 站台",
        targetPinyin = "Qǐng gèwèi chéngkè ná hǎo suíshēn xíngli àn zhǐshì biāozhì qiánwǎng sānhào zhàntái",
        targetTranslation = "Harap seluruh penumpang membawa barang bawaan dan ikuti petunjuk menuju peron nomor tiga.",
        sentenceWithBlank = "Harap seluruh penumpang membawa barang bawaan dan ikuti petunjuk menuju ________ nomor tiga.",
        options = listOf("peron", "garasi", "anak tangga", "gempa"),
        correctAnswer = "peron",
        audioToSpeak = "请各位乘客拿好随身行李按指示标志前往三号站台。"
    ),

    Exercise(
        id = "u140_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah badai berlalu, pohon tua itu masih tetap berdiri kokoh.",
        targetHanzi = "狂风 过后 那 棵 古树 依然 挺立",
        targetPinyin = "Kuángfēng guòhòu nà kē gǔshù yīrán tǐnglì",
        wordChips = listOf("狂风:Kuángfēng", "过后:guòhòu", "那:nà", "棵:kē", "古树:gǔshù", "依然:yīrán", "挺立:tǐnglì"),
        correctAnswer = "狂风,过后,那,棵,古树,依然,挺立",
        illustrationRes = 0,
        audioToSpeak = "狂风过后那棵古树依然挺立。"
    ),

    Exercise(
        id = "u140_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta perlahan memasuki peron stasiun dengan selamat.",
        targetHanzi = "列车 缓缓 驶入 了 一号 站台",
        targetPinyin = "Lièchē huǎnhuǎn shǐrù le yīhào zhàntái",
        wordChips = listOf("列车:Lièchē", "缓缓:huǎnhuǎn", "驶入:shǐrù", "了:le", "一号:yīhào", "站台:zhàntái"),
        correctAnswer = "列车,缓缓,驶入,了,一号,站台",
        audioToSpeak = "列车缓缓驶入了一号站台。"
    )
)

val bab140Stage5Part2Exercises = listOf(
    Exercise(
        id = "u140_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挣",
        targetPinyin = "zhèng",
        targetTranslation = "mencari nafkah / menghasilkan uang",
        correctAnswer = "mencari nafkah / menghasilkan uang",
        audioToSpeak = "挣",
        pictureOptions = listOf(
            PictureOption("u140_s5_p2_q1_o_1", "mencari nafkah / menghasilkan uang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u140_s5_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u140_s5_p2_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s5_p2_q1_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u140_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自动",
        targetPinyin = "zìdòng",
        targetTranslation = "otomatis",
        correctAnswer = "otomatis",
        audioToSpeak = "自动",
        pictureOptions = listOf(
            PictureOption("u140_s5_p2_q2_o_1", "otomatis", "", R.drawable.art_digi_internet, true),
            PictureOption("u140_s5_p2_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s5_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s5_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u140_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s5_p2_q3_1", "挣", "zhèng", "menghasilkan uang"),
            MatchPairItem("u140_s5_p2_q3_2", "自动", "zìdòng", "otomatis"),
            MatchPairItem("u140_s5_p2_q3_3", "报警", "bàojǐng", "alarm / melapor"),
            MatchPairItem("u140_s5_p2_q3_4", "勤劳", "qínláo", "rajin / tekun")
        )
    ),

    Exercise(
        id = "u140_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari nafkah / menghasilkan uang",
        sentenceWithBlank = "挣 (________)",
        targetHanzi = "挣",
        targetPinyin = "zhèng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "挣"
    ),

    Exercise(
        id = "u140_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otomatis",
        sentenceWithBlank = "自动 (________)",
        targetHanzi = "自动",
        targetPinyin = "zìdòng",
        correctAnswer = "zidong",
        keyboardKeys = listOf("z", "i", "d", "o", "n", "g", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "自动"
    ),

    Exercise(
        id = "u140_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 靠 勤劳 的 双手 辛苦 挣 钱 供 我们 安心 读书",
        targetPinyin = "Fùmǔ kào qínláo de shuāngshǒu xīnkǔ zhèng qián gōng wǒmen ānxīn dúshū",
        targetTranslation = "Orang tua bekerja keras mencari nafkah dengan tangan sendiri agar kami tenang bersekolah.",
        options = listOf(
            "Orang tua bekerja keras mencari nafkah dengan tangan sendiri agar kami tenang bersekolah.",
            "Relawan bekerja sama membersihkan taman kota agar warga nyaman berolahraga setiap pagi.",
            "Teknisi memeriksa jaringan listrik secara rutin agar pasokan daya tetap stabil sepanjang tahun.",
            "Pustakawan menata rak buku berdasarkan topik agar pengunjung mudah mencari bacaan."
        ),
        correctAnswer = "Orang tua bekerja keras mencari nafkah dengan tangan sendiri agar kami tenang bersekolah.",
        audioToSpeak = "父母靠勤劳的双手辛苦挣钱供我们安心读书。"
    ),

    Exercise(
        id = "u140_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 智能 消防 系统 一旦 发现 烟雾 就 会 自动 报警",
        targetPinyin = "Zhè tào zhìnéng xiāofáng xìtǒng yídàn fāxiàn yānwù jiù huì zìdòng bàojǐng",
        targetTranslation = "Sistem pemadam pintar ini begitu mendeteksi asap akan langsung membunyikan alarm secara otomatis.",
        options = listOf(
            "Sistem pemadam pintar ini begitu mendeteksi asap akan langsung membunyikan alarm secara otomatis.",
            "Kedai kopi di sudut jalan ini menyediakan kue hangat buatan sendiri setiap pagi hari.",
            "Jalur pejalan kaki di tepi sungai ini diterangi lampu taman yang sangat indah di malam hari.",
            "Buku panduan wisata ini dilengkapi peta lipat yang mudah dibawa ke mana saja."
        ),
        correctAnswer = "Sistem pemadam pintar ini begitu mendeteksi asap akan langsung membunyikan alarm secara otomatis.",
        audioToSpeak = "这套智能消防系统一旦发现烟雾就会自动报警。"
    ),

    Exercise(
        id = "u140_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天黑 以后 路边 的 太阳能 路灯 会 自动 亮 起来",
        targetPinyin = "Tiānhēi yǐhòu lùbiān de tàiyángnéng lùdēng huì zìdòng liàng qǐlái",
        targetTranslation = "Setelah hari gelap, lampu jalan tenaga surya di pinggir jalan akan menyala secara otomatis.",
        sentenceWithBlank = "Setelah hari gelap, lampu jalan tenaga surya di pinggir jalan akan menyala secara ________.",
        options = listOf("otomatis", "pesimis", "kebetulan", "licin"),
        correctAnswer = "otomatis",
        audioToSpeak = "天黑以后路边的太阳能路灯会自动亮起来。"
    ),

    Exercise(
        id = "u140_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia bekerja paruh waktu saat liburan untuk mencari uang saku sendiri.",
        targetHanzi = "他 假期 打工 自己 挣 零花钱",
        targetPinyin = "Tā jiàqī dǎgōng zìjǐ zhèng línghuāqián",
        wordChips = listOf("他:Tā", "假期:jiàqī", "打工:dǎgōng", "自己:zìjǐ", "挣:zhèng", "零花钱:línghuāqián"),
        correctAnswer = "他,假期,打工,自己,挣,零花钱",
        illustrationRes = 0,
        audioToSpeak = "他假期打工自己挣零花钱。"
    ),

    Exercise(
        id = "u140_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pintu kaca di lobi gedung ini dapat terbuka secara otomatis.",
        targetHanzi = "大楼 门口 的 玻璃门 会 自动 打开",
        targetPinyin = "Dàlóu ménkǒu de bōlimén huì zìdòng dǎkāi",
        wordChips = listOf("大楼:Dàlóu", "门口:ménkǒu", "的:de", "玻璃门:bōlimén", "会:huì", "自动:zìdòng", "打开:dǎkāi"),
        correctAnswer = "大楼,门口,的,玻璃门,会,自动,打开",
        audioToSpeak = "大楼门口的玻璃门会自动打开。"
    )
)
