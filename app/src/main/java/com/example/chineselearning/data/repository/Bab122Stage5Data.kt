package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 122 (New HSK 5) — Stage 5: 运费, 涨价, 折扣, 珍贵
val bab122Stage5Part1Exercises = listOf(
    Exercise(
        id = "u122_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运费",
        targetPinyin = "yùnfèi",
        targetTranslation = "ongkos kirim",
        correctAnswer = "ongkos kirim",
        audioToSpeak = "运费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p1_q1_o_1", "ongkos kirim", "", R.drawable.art_trans_car, true),
            PictureOption("u122_s5_p1_q1_o_2", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u122_s5_p1_q1_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u122_s5_p1_q1_o_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),

    Exercise(
        id = "u122_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨价",
        targetPinyin = "zhǎngjià",
        targetTranslation = "naik harga",
        correctAnswer = "naik harga",
        audioToSpeak = "涨价",
        pictureOptions = listOf(
            PictureOption("u122_s5_p1_q2_o_1", "naik harga", "", R.drawable.art_pos_up, true),
            PictureOption("u122_s5_p1_q2_o_2", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u122_s5_p1_q2_o_3", "ke kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u122_s5_p1_q2_o_4", "ke kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u122_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s5_p1_q3_1", "运费", "yùnfèi", "ongkos kirim"),
            MatchPairItem("u122_s5_p1_q3_2", "涨价", "zhǎngjià", "naik harga"),
            MatchPairItem("u122_s5_p1_q3_3", "包邮", "bāoyóu", "gratis ongkir"),
            MatchPairItem("u122_s5_p1_q3_4", "成本", "chéngběn", "biaya produksi")
        )
    ),

    Exercise(
        id = "u122_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ongkos kirim",
        sentenceWithBlank = "运费 (________)",
        targetHanzi = "运费",
        targetPinyin = "yùnfèi",
        correctAnswer = "yunfei",
        keyboardKeys = listOf("y", "u", "n", "f", "e", "i", "a", "o", "b", "d", "g", "h"),
        audioToSpeak = "运费"
    ),

    Exercise(
        id = "u122_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik harga",
        sentenceWithBlank = "涨价 (________)",
        targetHanzi = "涨价",
        targetPinyin = "zhǎngjià",
        correctAnswer = "zhangjia",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "涨价"
    ),

    Exercise(
        id = "u122_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 这 家 网店 购物 满 九十九 元 就 可以 免 运费",
        targetPinyin = "Zài zhè jiā wǎngdiàn gòuwù mǎn jiǔshíjiǔ yuán jiù kěyǐ miǎn yùnfèi",
        targetTranslation = "Berbelanja di toko daring ini minimal sembilan puluh sembilan yuan bebas ongkos kirim.",
        options = listOf(
            "Berbelanja di toko daring ini minimal sembilan puluh sembilan yuan bebas ongkos kirim.",
            "Mendaftar menjadi anggota perpustakaan ini gratis untuk seluruh warga kota.",
            "Menginap dua malam di hotel pantai ini sudah termasuk sarapan pagi gratis.",
            "Membeli dua tiket konser sekaligus mendapatkan potongan harga khusus pelajar."
        ),
        correctAnswer = "Berbelanja di toko daring ini minimal sembilan puluh sembilan yuan bebas ongkos kirim.",
        audioToSpeak = "在这家网店购物满九十九元就可以免运费。"
    ),

    Exercise(
        id = "u122_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 原材料 成本 上升 部分 商品 今年 略微 涨价 了",
        targetPinyin = "Yóuyú yuáncáiliào chéngběn shàngshēng bùfen shāngpǐn jīnnián lüèwēi zhǎngjià le",
        targetTranslation = "Karena biaya bahan baku meningkat, sebagian barang tahun ini sedikit naik harga.",
        options = listOf(
            "Karena biaya bahan baku meningkat, sebagian barang tahun ini sedikit naik harga.",
            "Karena curah hujan tinggi, jadwal pertandingan luar ruang diundur besok.",
            "Karena jumlah penumpang bertambah, perusahaan menambah gerbong kereta baru.",
            "Karena musim panen tiba, harga buah segar di pasar menjadi jauh lebih murah."
        ),
        correctAnswer = "Karena biaya bahan baku meningkat, sebagian barang tahun ini sedikit naik harga.",
        audioToSpeak = "由于原材料成本上升部分商品今年略微涨价了。"
    ),

    Exercise(
        id = "u122_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "跨省 寄送 大件 家具 的 运费 相对 比较 高",
        targetPinyin = "Kuàshěng jìsòng dàjiàn jiājù de yùnfèi xiāngduì bǐjiào gāo",
        targetTranslation = "Ongkos kirim pengiriman perabotan besar antarprovinsi relatif cukup tinggi.",
        sentenceWithBlank = "________ pengiriman perabotan besar antarprovinsi relatif cukup tinggi.",
        options = listOf("Ongkos kirim", "Tagihan telepon", "Jam beker", "Minimarket"),
        correctAnswer = "Ongkos kirim",
        audioToSpeak = "跨省寄送大件家具的运费相对比较高。"
    ),

    Exercise(
        id = "u122_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Restoran langganan ini sudah lima tahun tidak pernah naik harga.",
        targetHanzi = "这家 老店 五 年 都 没 涨价",
        targetPinyin = "Zhèjiā lǎodiàn wǔ nián dōu méi zhǎngjià",
        wordChips = listOf("这家:Zhèjiā", "老店:lǎodiàn", "五:wǔ", "年:nián", "都:dōu", "没:méi", "涨价:zhǎngjià"),
        correctAnswer = "这家,老店,五,年,都,没,涨价",
        illustrationRes = 0,
        audioToSpeak = "这家老店五年都没涨价。"
    ),

    Exercise(
        id = "u122_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesanan ini sudah termasuk ongkos kirim sampai ke alamat rumah.",
        targetHanzi = "这个 价格 已经 包含 运费 了",
        targetPinyin = "Zhège jiàgé yǐjīng bāohán yùnfèi le",
        wordChips = listOf("这个:Zhège", "价格:jiàgé", "已经:yǐjīng", "包含:bāohán", "运费:yùnfèi", "了:le"),
        correctAnswer = "这个,价格,已经,包含,运费,了",
        audioToSpeak = "这个价格已经包含运费了。"
    )
)

val bab122Stage5Part2Exercises = listOf(
    Exercise(
        id = "u122_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "折扣",
        targetPinyin = "zhékòu",
        targetTranslation = "diskon / potongan harga",
        correctAnswer = "diskon / potongan harga",
        audioToSpeak = "折扣",
        pictureOptions = listOf(
            PictureOption("u122_s5_p2_q1_o_1", "diskon / potongan harga", "", R.drawable.art_etq_gift, true),
            PictureOption("u122_s5_p2_q1_o_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u122_s5_p2_q1_o_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u122_s5_p2_q1_o_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),

    Exercise(
        id = "u122_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        targetTranslation = "bernilai tinggi / langka",
        correctAnswer = "bernilai tinggi / langka",
        audioToSpeak = "珍贵",
        pictureOptions = listOf(
            PictureOption("u122_s5_p2_q2_o_1", "bernilai tinggi / langka", "", R.drawable.art_rel_care, true),
            PictureOption("u122_s5_p2_q2_o_2", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u122_s5_p2_q2_o_3", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u122_s5_p2_q2_o_4", "sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u122_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s5_p2_q3_1", "折扣", "zhékòu", "diskon"),
            MatchPairItem("u122_s5_p2_q3_2", "珍贵", "zhēnguì", "bernilai tinggi / langka"),
            MatchPairItem("u122_s5_p2_q3_3", "优惠", "yōuhuì", "promo / potongan"),
            MatchPairItem("u122_s5_p2_q3_4", "回忆", "huíyì", "kenangan")
        )
    ),

    Exercise(
        id = "u122_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diskon / potongan harga",
        sentenceWithBlank = "折扣 (________)",
        targetHanzi = "折扣",
        targetPinyin = "zhékòu",
        correctAnswer = "zhekou",
        keyboardKeys = listOf("z", "h", "e", "k", "o", "u", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "折扣"
    ),

    Exercise(
        id = "u122_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernilai tinggi / langka",
        sentenceWithBlank = "珍贵 (________)",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        correctAnswer = "zhengui",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "i", "a", "o", "b", "d", "j"),
        audioToSpeak = "珍贵"
    ),

    Exercise(
        id = "u122_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "换季 促销 期间 这 家 商场 的 服装 折扣 力度 很 大",
        targetPinyin = "Huànjì cùxiāo qījiān zhè jiā shāngchǎng de fúzhuāng zhékòu lìdù hěn dà",
        targetTranslation = "Selama promo pergantian musim, besaran diskon pakaian di mal ini sangat besar.",
        options = listOf(
            "Selama promo pergantian musim, besaran diskon pakaian di mal ini sangat besar.",
            "Selama liburan musim panas, jumlah pengunjung pantai selatan sangat padat.",
            "Selama pekan pameran buku, para penulis mengadakan sesi diskusi setiap sore.",
            "Selama musim panen raya, petani bekerja dari pagi hingga menjelang senja."
        ),
        correctAnswer = "Selama promo pergantian musim, besaran diskon pakaian di mal ini sangat besar.",
        audioToSpeak = "换季促销期间这家商场的服装折扣力度很大。"
    ),

    Exercise(
        id = "u122_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相册 里 保存 着 我们 全家 最 珍贵 的 幸福 回忆",
        targetPinyin = "Xiàngcè lǐ bǎocún zhe wǒmen quánjiā zuì zhēnguì de xìngfú huíyì",
        targetTranslation = "Di dalam album foto tersimpan kenangan bahagia paling berharga keluarga kami.",
        options = listOf(
            "Di dalam album foto tersimpan kenangan bahagia paling berharga keluarga kami.",
            "Di dalam lemari dapur tersusun rapi aneka bumbu masakan tradisional.",
            "Di dalam tas kerja tersimpan berkas kontrak yang akan ditandatangani besok.",
            "Di dalam kotak kayu tersimpan koleksi perangko kuno milik kakek."
        ),
        correctAnswer = "Di dalam album foto tersimpan kenangan bahagia paling berharga keluarga kami.",
        audioToSpeak = "相册里保存着我们全家最珍贵的幸福回忆。"
    ),

    Exercise(
        id = "u122_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "博物馆 里 展出 了 数百 件 珍贵 的 古代 陶瓷",
        targetPinyin = "Bówùguǎn lǐ zhǎnchū le shùbǎi jiàn zhēnguì de gǔdài táocí",
        targetTranslation = "Di dalam museum dipamerkan ratusan keramik kuno yang bernilai tinggi.",
        sentenceWithBlank = "Di dalam museum dipamerkan ratusan keramik kuno yang ________.",
        options = listOf("bernilai tinggi", "murah meriah", "sibuk sekali", "cepat rusak"),
        correctAnswer = "bernilai tinggi",
        audioToSpeak = "博物馆里展出了数百件珍贵的古代陶瓷。"
    ),

    Exercise(
        id = "u122_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggota kartu pelanggan bisa menikmati diskon khusus akhir pekan.",
        targetHanzi = "会员 结账 可以 享受 特别 折扣",
        targetPinyin = "Huìyuán jiézhàng kěyǐ xiǎngshòu tèbié zhékòu",
        wordChips = listOf("会员:Huìyuán", "结账:jiézhàng", "可以:kěyǐ", "享受:xiǎngshòu", "特别:tèbié", "折扣:zhékòu"),
        correctAnswer = "会员,结账,可以,享受,特别,折扣",
        illustrationRes = 0,
        audioToSpeak = "会员结账可以享受特别折扣。"
    ),

    Exercise(
        id = "u122_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persahabatan tulus yang terjalin sejak sekolah sungguh sangat bernilai.",
        targetHanzi = "这份 真诚 的 友谊 非常 珍贵",
        targetPinyin = "Zhèfèn zhēnchéng de yǒuyì fēicháng zhēnguì",
        wordChips = listOf("这份:Zhèfèn", "真诚:zhēnchéng", "的:de", "友谊:yǒuyì", "非常:fēicháng", "珍贵:zhēnguì"),
        correctAnswer = "这份,真诚,的,友谊,非常,珍贵",
        audioToSpeak = "这份真诚的友谊非常珍贵。"
    )
)
