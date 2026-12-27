package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 141 (New HSK 5) — Stage 4: 试用, 押金, 以来, 用户
val bab141Stage4Part1Exercises = listOf(
    Exercise(
        id = "u141_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        targetTranslation = "mencoba pakai / uji coba",
        correctAnswer = "mencoba pakai / uji coba",
        audioToSpeak = "试用",
        pictureOptions = listOf(
            PictureOption("u141_s4_p1_q1_o_1", "mencoba pakai / uji coba", "", R.drawable.art_shop_mall, true),
            PictureOption("u141_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s4_p1_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s4_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u141_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        targetTranslation = "uang jaminan / deposit",
        correctAnswer = "uang jaminan / deposit",
        audioToSpeak = "押金",
        pictureOptions = listOf(
            PictureOption("u141_s4_p1_q2_o_1", "uang jaminan / deposit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s4_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s4_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s4_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u141_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s4_p1_q3_1", "试用", "shìyòng", "uji coba"),
            MatchPairItem("u141_s4_p1_q3_2", "押金", "yājīn", "uang jaminan / deposit"),
            MatchPairItem("u141_s4_p1_q3_3", "退还", "tuìhuán", "mengembalikan"),
            MatchPairItem("u141_s4_p1_q3_4", "产品", "chǎnpǐn", "produk")
        )
    ),

    Exercise(
        id = "u141_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba pakai / uji coba",
        sentenceWithBlank = "试用 (________)",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "试用"
    ),

    Exercise(
        id = "u141_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang jaminan / deposit",
        sentenceWithBlank = "押金 (________)",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        correctAnswer = "yajin",
        keyboardKeys = listOf("y", "a", "j", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "押金"
    ),

    Exercise(
        id = "u141_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 节能 智能 电表 可以 免费 试用 一 个 月 再 决定",
        targetPinyin = "Zhè kuǎn jiénéng zhìnéng diànbiǎo kěyǐ miǎnfèi shìyòng yí gè yuè zài juédìng",
        targetTranslation = "Meteran listrik pintar hemat energi ini bisa dicoba gratis selama satu bulan sebelum memutuskan.",
        options = listOf(
            "Meteran listrik pintar hemat energi ini bisa dicoba gratis selama satu bulan sebelum memutuskan.",
            "Sepeda lipat warna biru ini sangat ringan sehingga mudah dibawa masuk ke dalam kereta.",
            "Kafe kecil di dekat taman ini menyajikan kopi hangat dan roti panggang setiap pagi.",
            "Jalur pendakian bukit ini sangat landai sehingga cocok bagi pemula dan keluarga."
        ),
        correctAnswer = "Meteran listrik pintar hemat energi ini bisa dicoba gratis selama satu bulan sebelum memutuskan.",
        audioToSpeak = "这款节能智能电表可以免费试用一个月再决定。"
    ),

    Exercise(
        id = "u141_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 景区 租 电动 观光车 需要 交 两百 元 押金 还车 时 退还",
        targetPinyin = "Zài jǐngqū zū diàndòng guānguāngchē xūyào jiāo liǎngbǎi yuán yājīn huánchē shí tuìhuán",
        targetTranslation = "Menyewa mobil wisata listrik di objek wisata perlu menyerahkan deposit dua ratus yuan, dikembalikan saat pengembalian.",
        options = listOf(
            "Menyewa mobil wisata listrik di objek wisata perlu menyerahkan deposit dua ratus yuan, dikembalikan saat pengembalian.",
            "Membeli buah segar langsung dari kebun petani terasa jauh lebih manis dan hemat.",
            "Mengunjungi museum sains bersama anak-anak sangat menyenangkan untuk mengisi akhir pekan.",
            "Mengikuti pelatihan pertolongan pertama sangat bermanfaat untuk keselamatan sehari-hari."
        ),
        correctAnswer = "Menyewa mobil wisata listrik di objek wisata perlu menyerahkan deposit dua ratus yuan, dikembalikan saat pengembalian.",
        audioToSpeak = "在景区租电动观光车需要交两百元押金还车时退还。"
    ),

    Exercise(
        id = "u141_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "退房 检查 没 问题 后 前台 立刻 退还 了 我 的 押金",
        targetPinyin = "Tuìfáng jiǎnchá méi wèntí hòu qiántái lìkè tuìhuán le wǒ de yājīn",
        targetTranslation = "Setelah pemeriksaan kamar tidak ada masalah, resepsionis langsung mengembalikan deposit saya.",
        sentenceWithBlank = "Setelah pemeriksaan kamar tidak ada masalah, resepsionis langsung mengembalikan ________ saya.",
        options = listOf("deposit", "emas", "sumber", "gerbong"),
        correctAnswer = "deposit",
        audioToSpeak = "退房检查没问题后前台立刻退还了我的押金。"
    ),

    Exercise(
        id = "u141_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelanggan boleh mencoba dulu perangkat hemat listrik ini di toko.",
        targetHanzi = "顾客 可以 在 店里 免费 试用 新 产品",
        targetPinyin = "Gùkè kěyǐ zài diànlǐ miǎnfèi shìyòng xīn chǎnpǐn",
        wordChips = listOf("顾客:Gùkè", "可以:kěyǐ", "在:zài", "店里:diànlǐ", "免费:miǎnfèi", "试用:shìyòng", "新:xīn", "产品:chǎnpǐn"),
        correctAnswer = "顾客,可以,在,店里,免费,试用,新,产品",
        illustrationRes = 0,
        audioToSpeak = "顾客可以在店里免费试用新产品。"
    ),

    Exercise(
        id = "u141_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyewa sepeda bersama sekarang tidak perlu membayar deposit lagi.",
        targetHanzi = "现在 骑 共享 单车 已经 不用 交 押金 了",
        targetPinyin = "Xiànzài qí gòngxiǎng dānchē yǐjīng búyòng jiāo yājīn le",
        wordChips = listOf("现在:Xiànzài", "骑:qí", "共享:gòngxiǎng", "单车:dānchē", "已经:yǐjīng", "不用:búyòng", "交:jiāo", "押金:yājīn", "了:le"),
        correctAnswer = "现在,骑,共享,单车,已经,不用,交,押金,了",
        audioToSpeak = "现在骑共享单车已经不用交押金了。"
    )
)

val bab141Stage4Part2Exercises = listOf(
    Exercise(
        id = "u141_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以来",
        targetPinyin = "yǐlái",
        targetTranslation = "sejak / semenjak",
        correctAnswer = "sejak / semenjak",
        audioToSpeak = "以来",
        pictureOptions = listOf(
            PictureOption("u141_s4_p2_q1_o_1", "sejak / semenjak", "", R.drawable.art_calendar_clock, true),
            PictureOption("u141_s4_p2_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s4_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s4_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u141_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用户",
        targetPinyin = "yònghù",
        targetTranslation = "pengguna / pelanggan",
        correctAnswer = "pengguna / pelanggan",
        audioToSpeak = "用户",
        pictureOptions = listOf(
            PictureOption("u141_s4_p2_q2_o_1", "pengguna / pelanggan", "", R.drawable.art_person_single, true),
            PictureOption("u141_s4_p2_q2_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s4_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s4_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u141_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s4_p2_q3_1", "以来", "yǐlái", "sejak / semenjak"),
            MatchPairItem("u141_s4_p2_q3_2", "用户", "yònghù", "pengguna"),
            MatchPairItem("u141_s4_p2_q3_3", "今年", "jīnnián", "tahun ini"),
            MatchPairItem("u141_s4_p2_q3_4", "服务", "fúwù", "layanan")
        )
    ),

    Exercise(
        id = "u141_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak / semenjak",
        sentenceWithBlank = "以来 (________)",
        targetHanzi = "以来",
        targetPinyin = "yǐlái",
        correctAnswer = "yilai",
        keyboardKeys = listOf("y", "i", "l", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以来"
    ),

    Exercise(
        id = "u141_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengguna / pelanggan",
        sentenceWithBlank = "用户 (________)",
        targetHanzi = "用户",
        targetPinyin = "yònghù",
        correctAnswer = "yonghu",
        keyboardKeys = listOf("y", "o", "n", "g", "h", "u", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "用户"
    ),

    Exercise(
        id = "u141_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 以来 我们 城市 的 空气 质量 有 了 非常 明显 的 改善",
        targetPinyin = "Jīnnián yǐlái wǒmen chéngshì de kōngqì zhìliàng yǒu le fēicháng míngxiǎn de gǎishàn",
        targetTranslation = "Sejak awal tahun ini, kualitas udara kota kami mengalami perbaikan yang sangat nyata.",
        options = listOf(
            "Sejak awal tahun ini, kualitas udara kota kami mengalami perbaikan yang sangat nyata.",
            "Pada setiap sore hari, taman bermain di sebelah sekolah selalu ramai anak-anak.",
            "Di sudut jalan utama, terdapat kedai teh tradisional yang sudah buka puluhan tahun.",
            "Menjelang libur panjang, banyak warga mulai merencanakan perjalanan wisata bersama keluarga."
        ),
        correctAnswer = "Sejak awal tahun ini, kualitas udara kota kami mengalami perbaikan yang sangat nyata.",
        audioToSpeak = "今年以来我们城市的空气质量有了非常明显的改善。"
    ),

    Exercise(
        id = "u141_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电力 公司 推出 新 应用 方便 用户 在 手机 上 查询 用电量",
        targetPinyin = "Diànlì gōngsī tuīchū xīn yìngyòng fāngbiàn yònghù zài shǒujī shàng cháxún yòngdiànliàng",
        targetTranslation = "Perusahaan listrik meluncurkan aplikasi baru agar pengguna mudah mengecek pemakaian listrik di ponsel.",
        options = listOf(
            "Perusahaan listrik meluncurkan aplikasi baru agar pengguna mudah mengecek pemakaian listrik di ponsel.",
            "Perpustakaan kota mengadakan pameran buku anak agar siswa makin gemar membaca di rumah.",
            "Toko roti dekat stasiun memanggang roti gandum hangat setiap pukul tujuh pagi.",
            "Komunitas pecinta alam menanam ratusan pohon pinus di lereng bukit akhir pekan lalu."
        ),
        correctAnswer = "Perusahaan listrik meluncurkan aplikasi baru agar pengguna mudah mengecek pemakaian listrik di ponsel.",
        audioToSpeak = "电力公司推出新应用方便用户在手机上查询用电量。"
    ),

    Exercise(
        id = "u141_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 非常 重视 每 一 位 用户 的 宝贵 建议 与 反馈",
        targetPinyin = "Wǒmen fēicháng zhòngshì měi yí wèi yònghù de bǎoguì jiànyì yǔ fǎnkuì",
        targetTranslation = "Kami sangat menghargai saran dan masukan berharga dari setiap pengguna.",
        sentenceWithBlank = "Kami sangat menghargai saran dan masukan berharga dari setiap ________.",
        options = listOf("pengguna", "gerbong", "deposit", "sumber"),
        correctAnswer = "pengguna",
        audioToSpeak = "我们非常重视每一位用户的宝贵建议与反馈。"
    ),

    Exercise(
        id = "u141_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak musim semi, hujan turun cukup merata di wilayah ini.",
        targetHanzi = "入春 以来 这片 地区 雨水 很 充足",
        targetPinyin = "Rùchūn yǐlái zhèpiàn dìqū yǔshuǐ hěn chōngzú",
        wordChips = listOf("入春:Rùchūn", "以来:yǐlái", "这片:zhèpiàn", "地区:dìqū", "雨水:yǔshuǐ", "很:hěn", "充足:chōngzú"),
        correctAnswer = "入春,以来,这片,地区,雨水,很,充足",
        illustrationRes = 0,
        audioToSpeak = "入春以来这片地区雨水很充足。"
    ),

    Exercise(
        id = "u141_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah pengguna mobil listrik meningkat pesat dalam dua tahun ini.",
        targetHanzi = "电动 汽车 用户 数量 增长 得 很 快",
        targetPinyin = "Diàndòng qìchē yònghù shùliàng zēngzhǎng de hěn kuài",
        wordChips = listOf("电动:Diàndòng", "汽车:qìchē", "用户:yònghù", "数量:shùliàng", "增长:zēngzhǎng", "得:de", "很:hěn", "快:kuài"),
        correctAnswer = "电动,汽车,用户,数量,增长,得,很,快",
        audioToSpeak = "电动汽车用户数量增长得很快。"
    )
)
