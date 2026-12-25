package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 115 (New HSK 5) — Stage 4: 兔子, 心态, 形象, 鸭子
val bab115Stage4Part1Exercises = listOf(
    Exercise(
        id = "u115_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兔子",
        targetPinyin = "tùzi",
        targetTranslation = "kelinci",
        correctAnswer = "kelinci",
        audioToSpeak = "兔子",
        pictureOptions = listOf(
            PictureOption("u115_s4_p1_q1_o_1", "kelinci", "", R.drawable.art_nature_bird, true),
            PictureOption("u115_s4_p1_q1_o_2", "meja belajar", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s4_p1_q1_o_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u115_s4_p1_q1_o_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u115_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心态",
        targetPinyin = "xīntài",
        targetTranslation = "pola pikir / sikap mental",
        correctAnswer = "pola pikir / sikap mental",
        audioToSpeak = "心态",
        pictureOptions = listOf(
            PictureOption("u115_s4_p1_q2_o_1", "pola pikir / sikap mental", "", R.drawable.art_med_healthy, true),
            PictureOption("u115_s4_p1_q2_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u115_s4_p1_q2_o_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u115_s4_p1_q2_o_4", "celana panjang", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u115_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s4_p1_q3_1", "兔子", "tùzi", "kelinci"),
            MatchPairItem("u115_s4_p1_q3_2", "心态", "xīntài", "pola pikir"),
            MatchPairItem("u115_s4_p1_q3_3", "乐观", "lèguān", "optimis"),
            MatchPairItem("u115_s4_p1_q3_4", "调整", "tiáozhěng", "menyesuaikan")
        )
    ),

    Exercise(
        id = "u115_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelinci",
        sentenceWithBlank = "兔子 (________)",
        targetHanzi = "兔子",
        targetPinyin = "tùzi",
        correctAnswer = "tuzi",
        keyboardKeys = listOf("t", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "兔子"
    ),

    Exercise(
        id = "u115_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pola pikir / sikap mental",
        sentenceWithBlank = "心态 (________)",
        targetHanzi = "心态",
        targetPinyin = "xīntài",
        correctAnswer = "xintai",
        keyboardKeys = listOf("x", "i", "n", "t", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "心态"
    ),

    Exercise(
        id = "u115_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 只 白色 的 小 兔子 正在 草地 上 吃 萝卜",
        targetPinyin = "Nà zhī báisè de xiǎo tùzi zhèngzài cǎodì shang chī luóbo",
        targetTranslation = "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.",
        options = listOf(
            "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.",
            "Burung kecil berwarna biru itu sedang hinggap di dahan pohon.",
            "Kucing kecil berwarna abu-abu itu sedang tidur di atas sofa.",
            "Ikan kecil berwarna emas itu sedang berenang di dalam kolam."
        ),
        correctAnswer = "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.",
        audioToSpeak = "那只白色的小兔子正在草地上吃萝卜。"
    ),

    Exercise(
        id = "u115_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 挑战 时 保持 乐观 心态 非常 重要",
        targetPinyin = "Miànduì tiǎozhàn shí bǎochí lèguān xīntài fēicháng zhòngyào",
        targetTranslation = "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.",
        options = listOf(
            "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.",
            "Saat bekerja lembur, menjaga pola tidur teratur sangat diperlukan.",
            "Saat belajar bahasa asing, menghafal kosakata setiap hari sangat efektif.",
            "Saat berwisata ke luar negeri, membawa dokumen lengkap sangat wajib."
        ),
        correctAnswer = "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.",
        audioToSpeak = "面对挑战时保持乐观心态非常重要。"
    ),

    Exercise(
        id = "u115_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无论 输赢 我们 都 要 调整 好 心态",
        targetPinyin = "Wúlùn shūyíng wǒmen dōu yào tiáozhěng hǎo xīntài",
        targetTranslation = "Menang atau kalah, kita semua harus menata sikap mental dengan baik.",
        sentenceWithBlank = "Menang atau kalah, kita semua harus menata ________ dengan baik.",
        options = listOf("sikap mental", "jadwal ujian", "biaya hotel", "rute jalan"),
        correctAnswer = "sikap mental",
        audioToSpeak = "无论输赢我们都要调整好心态。"
    ),

    Exercise(
        id = "u115_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelinci itu berlari sangat cepat menuju kebun sayur.",
        targetHanzi = "小 兔子 跑 得 非常 快",
        targetPinyin = "Xiǎo tùzi pǎo de fēicháng kuài",
        wordChips = listOf("小:Xiǎo", "兔子:tùzi", "跑:pǎo", "得:de", "非常:fēicháng", "快:kuài"),
        correctAnswer = "小,兔子,跑,得,非常,快",
        illustrationRes = 0,
        audioToSpeak = "小兔子跑得非常快。"
    ),

    Exercise(
        id = "u115_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola pikir yang tenang membantu kita mengambil keputusan bijak.",
        targetHanzi = "平和 的 心态 帮助 我们 做出 决定",
        targetPinyin = "Pínghé de xīntài bāngzhù wǒmen zuòchū juédìng",
        wordChips = listOf("平和:Pínghé", "的:de", "心态:xīntài", "帮助:bāngzhù", "我们:wǒmen", "做出:zuòchū", "决定:juédìng"),
        correctAnswer = "平和,的,心态,帮助,我们,做出,决定",
        audioToSpeak = "平和的心态帮助我们做出决定。"
    )
)

val bab115Stage4Part2Exercises = listOf(
    Exercise(
        id = "u115_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        targetTranslation = "citra / sosok",
        correctAnswer = "citra / sosok",
        audioToSpeak = "形象",
        pictureOptions = listOf(
            PictureOption("u115_s4_p2_q1_o_1", "citra / sosok", "", R.drawable.art_etq_bow, true),
            PictureOption("u115_s4_p2_q1_o_2", "piala juara", "", R.drawable.art_eval_trophy, false),
            PictureOption("u115_s4_p2_q1_o_3", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u115_s4_p2_q1_o_4", "hotel kota", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u115_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        targetTranslation = "bebek",
        correctAnswer = "bebek",
        audioToSpeak = "鸭子",
        pictureOptions = listOf(
            PictureOption("u115_s4_p2_q2_o_1", "bebek", "", R.drawable.art_weather_sunny, true),
            PictureOption("u115_s4_p2_q2_o_2", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u115_s4_p2_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u115_s4_p2_q2_o_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u115_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s4_p2_q3_1", "形象", "xíngxiàng", "citra / sosok"),
            MatchPairItem("u115_s4_p2_q3_2", "鸭子", "yāzi", "bebek"),
            MatchPairItem("u115_s4_p2_q3_3", "品牌", "pǐnpái", "merek"),
            MatchPairItem("u115_s4_p2_q3_4", "维护", "wéihù", "menjaga")
        )
    ),

    Exercise(
        id = "u115_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "citra / sosok",
        sentenceWithBlank = "形象 (________)",
        targetHanzi = "形象",
        targetPinyin = "xíngxiàng",
        correctAnswer = "xingxiang",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "形象"
    ),

    Exercise(
        id = "u115_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebek",
        sentenceWithBlank = "鸭子 (________)",
        targetHanzi = "鸭子",
        targetPinyin = "yāzi",
        correctAnswer = "yazi",
        keyboardKeys = listOf("y", "a", "z", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "鸭子"
    ),

    Exercise(
        id = "u115_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "良好 的 职业 形象 能 赢得 客户 的 信赖",
        targetPinyin = "Liánghǎo de zhíyè xíngxiàng néng yíngdé kèhù de xìnlài",
        targetTranslation = "Citra profesional yang baik dapat memenangkan kepercayaan klien.",
        options = listOf(
            "Citra profesional yang baik dapat memenangkan kepercayaan klien.",
            "Strategi pemasaran yang tepat dapat meningkatkan penjualan produk.",
            "Kualitas layanan yang cepat dapat mengurangi antrean panjang.",
            "Laporan keuangan yang rapi dapat memudahkan evaluasi tahunan."
        ),
        correctAnswer = "Citra profesional yang baik dapat memenangkan kepercayaan klien.",
        audioToSpeak = "良好的职业形象能赢得客户的信赖。"
    ),

    Exercise(
        id = "u115_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "几 只 鸭子 正在 清澈 的 湖面 上 自由 游泳",
        targetPinyin = "Jǐ zhī yāzi zhèngzài qīngchè de húmiàn shang zìyóu yóuyǒng",
        targetTranslation = "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.",
        options = listOf(
            "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.",
            "Beberapa perahu kayu sedang bersandar rapi di tepi sungai kecil.",
            "Beberapa anak kecil sedang menerbangkan layang-layang di taman.",
            "Beberapa wisatawan sedang memotret pemandangan matahari terbit."
        ),
        correctAnswer = "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.",
        audioToSpeak = "几只鸭子正在清澈的湖面上自由游泳。"
    ),

    Exercise(
        id = "u115_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每 家 企业 都 重视 维护 品牌 形象",
        targetPinyin = "Měi jiā qǐyè dōu zhòngshì wéihù pǐnpái xíngxiàng",
        targetTranslation = "Setiap perusahaan mengutamakan menjaga citra merek.",
        sentenceWithBlank = "Setiap perusahaan mengutamakan menjaga ________ merek.",
        options = listOf("citra", "tiket", "bambu", "kursi"),
        correctAnswer = "citra",
        audioToSpeak = "每家企业都重视维护品牌形象。"
    ),

    Exercise(
        id = "u115_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cara penjelasan guru itu sangat hidup dan mudah dibayangkan.",
        targetHanzi = "老师 的 比喻 非常 形象 生动",
        targetPinyin = "Lǎoshī de bǐyù fēicháng xíngxiàng shēngdòng",
        wordChips = listOf("老师:Lǎoshī", "的:de", "比喻:bǐyù", "非常:fēicháng", "形象:xíngxiàng", "生动:shēngdòng"),
        correctAnswer = "老师,的,比喻,非常,形象,生动",
        illustrationRes = 0,
        audioToSpeak = "老师的比喻非常形象生动。"
    ),

    Exercise(
        id = "u115_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekelompok bebek berjalan beriringan di tepi kolam.",
        targetHanzi = "一 群 鸭子 在 池塘 边 散步",
        targetPinyin = "Yì qún yāzi zài chítáng biān sànbù",
        wordChips = listOf("一:Yì", "群:qún", "鸭子:yāzi", "在:zài", "池塘:chítáng", "边:biān", "散步:sànbù"),
        correctAnswer = "一,群,鸭子,在,池塘,边,散步",
        audioToSpeak = "一群鸭子在池塘边散步。"
    )
)
