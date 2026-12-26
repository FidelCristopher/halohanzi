package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 125 (New HSK 5) — Stage 2: 包装, 保安, 补充, 二维码
val bab125Stage2Part1Exercises = listOf(
    Exercise(
        id = "u125_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        targetTranslation = "kemasan / mengemas",
        correctAnswer = "kemasan / mengemas",
        audioToSpeak = "包装",
        pictureOptions = listOf(
            PictureOption("u125_s2_p1_q1_o_1", "kemasan / mengemas", "", R.drawable.art_shop_mall, true),
            PictureOption("u125_s2_p1_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u125_s2_p1_q1_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u125_s2_p1_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u125_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保安",
        targetPinyin = "bǎo'ān",
        targetTranslation = "petugas keamanan",
        correctAnswer = "petugas keamanan",
        audioToSpeak = "保安",
        pictureOptions = listOf(
            PictureOption("u125_s2_p1_q2_o_1", "petugas keamanan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u125_s2_p1_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u125_s2_p1_q2_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u125_s2_p1_q2_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u125_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s2_p1_q3_1", "包装", "bāozhuāng", "kemasan / mengemas"),
            MatchPairItem("u125_s2_p1_q3_2", "保安", "bǎo'ān", "petugas keamanan"),
            MatchPairItem("u125_s2_p1_q3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u125_s2_p1_q3_4", "巡逻", "xúnluó", "berpatroli")
        )
    ),

    Exercise(
        id = "u125_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemasan / mengemas",
        sentenceWithBlank = "包装 (________)",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        correctAnswer = "baozhuang",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "u", "n", "g", "e", "i", "d", "j"),
        audioToSpeak = "包装"
    ),

    Exercise(
        id = "u125_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petugas keamanan",
        sentenceWithBlank = "保安 (________)",
        targetHanzi = "保安",
        targetPinyin = "bǎo'ān",
        correctAnswer = "baoan",
        keyboardKeys = listOf("b", "a", "o", "n", "e", "i", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "保安"
    ),

    Exercise(
        id = "u125_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 店铺 采用 可 降解 纸箱 进行 环保 包装",
        targetPinyin = "Zhè jiā diànpù cǎiyòng kě jiàngjiě zhǐxiāng jìnxíng huánbǎo bāozhuāng",
        targetTranslation = "Toko ini menggunakan kardus ramah lingkungan yang mudah terurai untuk kemasan.",
        options = listOf(
            "Toko ini menggunakan kardus ramah lingkungan yang mudah terurai untuk kemasan.",
            "Restoran ini menggunakan sayuran organik dari kebun lokal untuk menu hariannya.",
            "Sekolah ini menggunakan papan tulis digital interaktif di setiap ruang kelas.",
            "Hotel ini menggunakan kunci kartu elektronik untuk menjaga keamanan tamu."
        ),
        correctAnswer = "Toko ini menggunakan kardus ramah lingkungan yang mudah terurai untuk kemasan.",
        audioToSpeak = "这家店铺采用可降解纸箱进行环保包装。"
    ),

    Exercise(
        id = "u125_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 的 保安 叔叔 每天 尽职 巡逻 守护 大家 安全",
        targetPinyin = "Xiǎoqū de bǎo'ān shūshu měitiān jìnzhí xúnluó shǒuhù dàjiā ānquán",
        targetTranslation = "Petugas keamanan kompleks setiap hari berpatroli penuh tanggung jawab menjaga keselamatan warga.",
        options = listOf(
            "Petugas keamanan kompleks setiap hari berpatroli penuh tanggung jawab menjaga keselamatan warga.",
            "Petugas kebersihan taman setiap pagi menyapu daun gugur di sepanjang jalan setapak.",
            "Petugas perpustakaan setiap sore merapikan kembali buku yang selesai dibaca pengunjung.",
            "Petugas stasiun setiap jam memeriksa kesiapan gerbong sebelum keberangkatan kereta."
        ),
        correctAnswer = "Petugas keamanan kompleks setiap hari berpatroli penuh tanggung jawab menjaga keselamatan warga.",
        audioToSpeak = "小区的保安叔叔每天尽职巡逻守护大家安全。"
    ),

    Exercise(
        id = "u125_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "寄送 易碎 陶瓷 时 一定 要 做好 防震 包装",
        targetPinyin = "Jìsòng yìsuì táocí shí yídìng yào zuòhǎo fángzhèn bāozhuāng",
        targetTranslation = "Saat mengirim keramik mudah pecah, wajib menyiapkan kemasan pelindung benturan dengan baik.",
        sentenceWithBlank = "Saat mengirim keramik mudah pecah, wajib menyiapkan ________ pelindung benturan dengan baik.",
        options = listOf("kemasan", "pekerjaan rumah", "sabuk pengaman", "gembok"),
        correctAnswer = "kemasan",
        audioToSpeak = "寄送易碎陶瓷时一定要做好防震包装。"
    ),

    Exercise(
        id = "u125_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petugas keamanan di pintu gerbang selalu menyapa warga dengan ramah.",
        targetHanzi = "门口 的 保安 非常 热情 负责",
        targetPinyin = "Ménkǒu de bǎo'ān fēicháng rèqíng fùzé",
        wordChips = listOf("门口:Ménkǒu", "的:de", "保安:bǎo'ān", "非常:fēicháng", "热情:rèqíng", "负责:fùzé"),
        correctAnswer = "门口,的,保安,非常,热情,负责",
        illustrationRes = 0,
        audioToSpeak = "门口的保安非常热情负责。"
    ),

    Exercise(
        id = "u125_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemasan kotak hadiah ini sederhana namun tampak sangat elegan.",
        targetHanzi = "这个 礼盒 的 包装 很 精致",
        targetPinyin = "Zhège lǐhé de bāozhuāng hěn jīngzhì",
        wordChips = listOf("这个:Zhège", "礼盒:lǐhé", "的:de", "包装:bāozhuāng", "很:hěn", "精致:jīngzhì"),
        correctAnswer = "这个,礼盒,的,包装,很,精致",
        audioToSpeak = "这个礼盒的包装很精致。"
    )
)

val bab125Stage2Part2Exercises = listOf(
    Exercise(
        id = "u125_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补充",
        targetPinyin = "bǔchōng",
        targetTranslation = "melengkapi / menambah",
        correctAnswer = "melengkapi / menambah",
        audioToSpeak = "补充",
        pictureOptions = listOf(
            PictureOption("u125_s2_p2_q1_o_1", "melengkapi / menambah", "", R.drawable.art_action_drink, true),
            PictureOption("u125_s2_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u125_s2_p2_q1_o_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u125_s2_p2_q1_o_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u125_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        targetTranslation = "kode QR",
        correctAnswer = "kode QR",
        audioToSpeak = "二维码",
        pictureOptions = listOf(
            PictureOption("u125_s2_p2_q2_o_1", "kode QR", "", R.drawable.art_digi_internet, true),
            PictureOption("u125_s2_p2_q2_o_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u125_s2_p2_q2_o_3", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u125_s2_p2_q2_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u125_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s2_p2_q3_1", "补充", "bǔchōng", "melengkapi / menambah"),
            MatchPairItem("u125_s2_p2_q3_2", "二维码", "èrwéimǎ", "kode QR"),
            MatchPairItem("u125_s2_p2_q3_3", "水分", "shuǐfèn", "cairan / air"),
            MatchPairItem("u125_s2_p2_q3_4", "扫描", "sǎomiáo", "memindai")
        )
    ),

    Exercise(
        id = "u125_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melengkapi / menambah",
        sentenceWithBlank = "补充 (________)",
        targetHanzi = "补充",
        targetPinyin = "bǔchōng",
        correctAnswer = "buchong",
        keyboardKeys = listOf("b", "u", "c", "h", "o", "n", "g", "a", "e", "i", "d", "j"),
        audioToSpeak = "补充"
    ),

    Exercise(
        id = "u125_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kode QR",
        sentenceWithBlank = "二维码 (________)",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        correctAnswer = "erweima",
        keyboardKeys = listOf("e", "r", "w", "i", "m", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "二维码"
    ),

    Exercise(
        id = "u125_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 运动 出汗 多 要 及时 喝水 补充 水分",
        targetPinyin = "Xiàtiān yùndòng chūhàn duō yào jíshí hēshuǐ bǔchōng shuǐfèn",
        targetTranslation = "Saat musim panas banyak berkeringat ketika berolahraga, harus segera minum untuk menambah cairan tubuh.",
        options = listOf(
            "Saat musim panas banyak berkeringat ketika berolahraga, harus segera minum untuk menambah cairan tubuh.",
            "Saat musim dingin udara sangat kering, sebaiknya gunakan pelembap di ruang kamar.",
            "Saat hujan turun di sore hari, sebaiknya kurangi kecepatan saat berkendara di jalan.",
            "Saat belajar menjelang ujian, sebaiknya istirahat sepuluh menit setiap satu jam."
        ),
        correctAnswer = "Saat musim panas banyak berkeringat ketika berolahraga, harus segera minum untuk menambah cairan tubuh.",
        audioToSpeak = "夏天运动出汗多要及时喝水补充水分。"
    ),

    Exercise(
        id = "u125_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 手机 扫描 桌上 的 二维码 就 可以 直接 点餐 结账",
        targetPinyin = "Yòng shǒujī sǎomiáo zhuōshang de èrwéimǎ jiù kěyǐ zhíjiē diǎncān jiézhàng",
        targetTranslation = "Memindai kode QR di atas meja dengan ponsel bisa langsung memesan dan membayar.",
        options = listOf(
            "Memindai kode QR di atas meja dengan ponsel bisa langsung memesan dan membayar.",
            "Menekan tombol hijau di samping pintu bisa langsung memanggil petugas layanan.",
            "Menuliskan nomor pesanan pada formulir bisa mempercepat pengambilan barang.",
            "Menunjukkan kartu anggota di kasir bisa mendapatkan potongan harga khusus."
        ),
        correctAnswer = "Memindai kode QR di atas meja dengan ponsel bisa langsung memesan dan membayar.",
        audioToSpeak = "用手机扫描桌上的二维码就可以直接点餐结账。"
    ),

    Exercise(
        id = "u125_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "关于 这 份 方案 我 还 想 补充 两 点 意见",
        targetPinyin = "Guānyú zhè fèn fāng'àn wǒ hái xiǎng bǔchōng liǎng diǎn yìjiàn",
        targetTranslation = "Mengenai rencana ini saya masih ingin menambahkan dua poin pendapat.",
        sentenceWithBlank = "Mengenai rencana ini saya masih ingin ________ dua poin pendapat.",
        options = listOf("menambahkan", "mengunci", "mengirim", "membocor"),
        correctAnswer = "menambahkan",
        audioToSpeak = "关于这份方案我还想补充两点意见。"
    ),

    Exercise(
        id = "u125_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan pindai kode QR ini untuk mengunduh panduan layanan rumah.",
        targetHanzi = "请 扫描 这个 二维码 查看 详情",
        targetPinyin = "Qǐng sǎomiáo zhège èrwéimǎ chákàn xiángqíng",
        wordChips = listOf("请:Qǐng", "扫描:sǎomiáo", "这个:zhège", "二维码:èrwéimǎ", "查看:chákàn", "详情:xiángqíng"),
        correctAnswer = "请,扫描,这个,二维码,查看,详情",
        illustrationRes = 0,
        audioToSpeak = "请扫描这个二维码查看详情。"
    ),

    Exercise(
        id = "u125_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berolahraga kita perlu melengkapi energi dengan makanan bergizi.",
        targetHanzi = "运动 后 要 及时 补充 营养",
        targetPinyin = "Yùndòng hòu yào jíshí bǔchōng yíngyǎng",
        wordChips = listOf("运动:Yùndòng", "后:hòu", "要:yào", "及时:jíshí", "补充:bǔchōng", "营养:yíngyǎng"),
        correctAnswer = "运动,后,要,及时,补充,营养",
        audioToSpeak = "运动后要及时补充营养。"
    )
)
