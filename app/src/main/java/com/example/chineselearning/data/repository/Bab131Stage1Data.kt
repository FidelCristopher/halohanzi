package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 131 (New HSK 5) — Stage 1: 存放, 激烈, 紧, 紧急
val bab131Stage1Part1Exercises = listOf(
    Exercise(
        id = "u131_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存放",
        targetPinyin = "cúnfàng",
        targetTranslation = "menyimpan",
        correctAnswer = "menyimpan",
        audioToSpeak = "存放",
        pictureOptions = listOf(
            PictureOption("u131_s1_p1_q1_o_1", "menyimpan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u131_s1_p1_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s1_p1_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u131_s1_p1_q1_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u131_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激烈",
        targetPinyin = "jīliè",
        targetTranslation = "sengit / intens",
        correctAnswer = "sengit / intens",
        audioToSpeak = "激烈",
        pictureOptions = listOf(
            PictureOption("u131_s1_p1_q2_o_1", "sengit / intens", "", R.drawable.art_sport_soccer, true),
            PictureOption("u131_s1_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u131_s1_p1_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s1_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u131_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s1_p1_q3_1", "存放", "cúnfàng", "menyimpan"),
            MatchPairItem("u131_s1_p1_q3_2", "激烈", "jīliè", "sengit / intens"),
            MatchPairItem("u131_s1_p1_q3_3", "行李", "xíngli", "barang / koper"),
            MatchPairItem("u131_s1_p1_q3_4", "讨论", "tǎolùn", "diskusi")
        )
    ),

    Exercise(
        id = "u131_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan",
        sentenceWithBlank = "存放 (________)",
        targetHanzi = "存放",
        targetPinyin = "cúnfàng",
        correctAnswer = "cunfang",
        keyboardKeys = listOf("c", "u", "n", "f", "a", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "存放"
    ),

    Exercise(
        id = "u131_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sengit / intens",
        sentenceWithBlank = "激烈 (________)",
        targetHanzi = "激烈",
        targetPinyin = "jīliè",
        correctAnswer = "jilie",
        keyboardKeys = listOf("j", "i", "l", "e", "a", "o", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "激烈"
    ),

    Exercise(
        id = "u131_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 随身 背包 存放 在 图书馆 门口 的 储物柜 里",
        targetPinyin = "Qǐng bǎ suíshēn bēibāo cúnfàng zài túshūguǎn ménkǒu de chǔwùguì lǐ",
        targetTranslation = "Silakan simpan tas ransel bawaan di loker penyimpanan depan pintu perpustakaan.",
        options = listOf(
            "Silakan simpan tas ransel bawaan di loker penyimpanan depan pintu perpustakaan.",
            "Silakan isi formulir pendaftaran di meja depan sebelum memasuki aula seminar.",
            "Silakan duduk tenang di ruang tunggu sambil menunggu panggilan nomor antrean.",
            "Silakan periksa kembali jadwal kereta pada layar informasi di dekat peron."
        ),
        correctAnswer = "Silakan simpan tas ransel bawaan di loker penyimpanan depan pintu perpustakaan.",
        audioToSpeak = "请把随身背包存放在图书馆门口的储物柜里。"
    ),

    Exercise(
        id = "u131_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 两 个 小时 的 激烈 讨论 团队 终于 达成 一致",
        targetPinyin = "Jīngguò liǎng gè xiǎoshí de jīliè tǎolùn tuánduì zhōngyú dáchéng yízhì",
        targetTranslation = "Setelah dua jam diskusi yang intens, tim akhirnya mencapai kesepakatan bersama.",
        options = listOf(
            "Setelah dua jam diskusi yang intens, tim akhirnya mencapai kesepakatan bersama.",
            "Setelah setengah jam berjalan santai di taman, suasana hati terasa jauh lebih tenang.",
            "Setelah satu pekan berlatih vokal, penampilan paduan suara terdengar makin merdu.",
            "Setelah hujan sore berhenti, pelangi indah muncul di atas langit timur."
        ),
        correctAnswer = "Setelah dua jam diskusi yang intens, tim akhirnya mencapai kesepakatan bersama.",
        audioToSpeak = "经过两个小时的激烈讨论团队终于达成一致。"
    ),

    Exercise(
        id = "u131_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 场 决赛 竞争 十分 激烈 双方 比分 一直 紧咬",
        targetPinyin = "Zhè chǎng juésài jìngzhēng shífēn jīliè shuāngfāng bǐfēn yìzhí jǐnyǎo",
        targetTranslation = "Persaingan babak final ini sangat sengit, skor kedua tim terus berkejaran.",
        sentenceWithBlank = "Persaingan babak final ini sangat ________, skor kedua tim terus berkejaran.",
        options = listOf("sengit", "tenang", "nyaman", "terbuka"),
        correctAnswer = "sengit",
        audioToSpeak = "这场决赛竞争十分激烈双方比分一直紧咬。"
    ),

    Exercise(
        id = "u131_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto kenangan masa kecil tersimpan rapi di dalam kotak kayu ini.",
        targetHanzi = "珍贵 照片 存放 在 木盒 里",
        targetPinyin = "Zhēnguì zhàopiàn cúnfàng zài mùhé lǐ",
        wordChips = listOf("珍贵:Zhēnguì", "照片:zhàopiàn", "存放:cúnfàng", "在:zài", "木盒:mùhé", "里:lǐ"),
        correctAnswer = "珍贵,照片,存放,在,木盒,里",
        illustrationRes = 0,
        audioToSpeak = "珍贵照片存放在木盒里。"
    ),

    Exercise(
        id = "u131_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun persaingan pasar sangat ketat, kita tetap harus tenang dan fokus.",
        targetHanzi = "面对 激烈 竞争 要 保持 冷静",
        targetPinyin = "Miànduì jīliè jìngzhēng yào bǎochí lěngjìng",
        wordChips = listOf("面对:Miànduì", "激烈:jīliè", "竞争:jìngzhēng", "要:yào", "保持:bǎochí", "冷静:lěngjìng"),
        correctAnswer = "面对,激烈,竞争,要,保持,冷静",
        audioToSpeak = "面对激烈竞争要保持冷静。"
    )
)

val bab131Stage1Part2Exercises = listOf(
    Exercise(
        id = "u131_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧",
        targetPinyin = "jǐn",
        targetTranslation = "ketat / erat",
        correctAnswer = "ketat / erat",
        audioToSpeak = "紧",
        pictureOptions = listOf(
            PictureOption("u131_s1_p2_q1_o_1", "ketat / erat", "", R.drawable.art_time_clock, true),
            PictureOption("u131_s1_p2_q1_o_2", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u131_s1_p2_q1_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u131_s1_p2_q1_o_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u131_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        targetTranslation = "mendesak / darurat",
        correctAnswer = "mendesak / darurat",
        audioToSpeak = "紧急",
        pictureOptions = listOf(
            PictureOption("u131_s1_p2_q2_o_1", "mendesak / darurat", "", R.drawable.art_med_headache, true),
            PictureOption("u131_s1_p2_q2_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u131_s1_p2_q2_o_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u131_s1_p2_q2_o_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u131_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s1_p2_q3_1", "紧", "jǐn", "ketat / erat"),
            MatchPairItem("u131_s1_p2_q3_2", "紧急", "jǐnjí", "mendesak / darurat"),
            MatchPairItem("u131_s1_p2_q3_3", "时间紧", "shíjiānjǐn", "waktu sempit"),
            MatchPairItem("u131_s1_p2_q3_4", "出口", "chūkǒu", "pintu keluar")
        )
    ),

    Exercise(
        id = "u131_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketat / erat",
        sentenceWithBlank = "紧 (________)",
        targetHanzi = "紧",
        targetPinyin = "jǐn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "紧"
    ),

    Exercise(
        id = "u131_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / darurat",
        sentenceWithBlank = "紧急 (________)",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        correctAnswer = "jinji",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "紧急"
    ),

    Exercise(
        id = "u131_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 项目 进度 很 紧 大家 更 要 注意 劳逸 结合",
        targetPinyin = "Zuìjìn xiàngmù jìndù hěn jǐn dàjiā gèng yào zhùyì láoyì jiéhé",
        targetTranslation = "Belakangan jadwal proyek sangat ketat, semua makin perlu menjaga keseimbangan kerja dan istirahat.",
        options = listOf(
            "Belakangan jadwal proyek sangat ketat, semua makin perlu menjaga keseimbangan kerja dan istirahat.",
            "Belakangan cuaca sore sering cerah, warga makin ramai berjalan santai di tepi danau.",
            "Belakangan koleksi buku baru tiba, perpustakaan makin sering dikunjungi mahasiswa.",
            "Belakangan menu sarapan sehat populer, banyak orang mulai memasak sendiri di rumah."
        ),
        correctAnswer = "Belakangan jadwal proyek sangat ketat, semua makin perlu menjaga keseimbangan kerja dan istirahat.",
        audioToSpeak = "最近项目进度很紧大家更要注意劳逸结合。"
    ),

    Exercise(
        id = "u131_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 紧急 状况 时 保持 沉着 冷静 比 慌张 更 管用",
        targetPinyin = "Yùdào jǐnjí zhuàngkuàng shí bǎochí chénzhuó lěngjìng bǐ huāngzhāng gèng guǎnyòng",
        targetTranslation = "Saat menghadapi situasi darurat, tetap tenang jauh lebih berguna daripada panik.",
        options = listOf(
            "Saat menghadapi situasi darurat, tetap tenang jauh lebih berguna daripada panik.",
            "Saat menikmati liburan panjang, memesan penginapan lebih awal jauh lebih praktis.",
            "Saat mempelajari kosakata baru, membuat contoh kalimat sendiri jauh lebih mudah diingat.",
            "Saat mengikuti rapat kelompok, mencatat poin utama jauh lebih rapi dan jelas."
        ),
        correctAnswer = "Saat menghadapi situasi darurat, tetap tenang jauh lebih berguna daripada panik.",
        audioToSpeak = "遇到紧急状况时保持沉着冷静比慌张更管用。"
    ),

    Exercise(
        id = "u131_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 件 事 非常 紧急 请 您 优先 协助 处理 一下",
        targetPinyin = "Zhè jiàn shì fēicháng jǐnjí qǐng nín yōuxiān xiézhù chǔlǐ yíxià",
        targetTranslation = "Urusan ini sangat mendesak, mohon Anda bantu memprioritaskan penanganannya.",
        sentenceWithBlank = "Urusan ini sangat ________, mohon Anda bantu memprioritaskan penanganannya.",
        options = listOf("mendesak", "nyaman", "tenang", "terbuka"),
        correctAnswer = "mendesak",
        audioToSpeak = "这件事非常紧急请您优先协助处理一下。"
    ),

    Exercise(
        id = "u131_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berjalan di keramaian, pegang erat tangan anak agar tetap aman.",
        targetHanzi = "牵 紧 孩子 的 手 注意 安全",
        targetPinyin = "Qiān jǐn háizi de shǒu zhùyì ānquán",
        wordChips = listOf("牵:Qiān", "紧:jǐn", "孩子:háizi", "的:de", "手:shǒu", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "牵,紧,孩子,的,手,注意,安全",
        illustrationRes = 0,
        audioToSpeak = "牵紧孩子的手注意安全。"
    ),

    Exercise(
        id = "u131_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap perhatikan lokasi pintu keluar darurat saat memasuki gedung.",
        targetHanzi = "请 留意 紧急 出口 的 位置",
        targetPinyin = "Qǐng liúyì jǐnjí chūkǒu de wèizhi",
        wordChips = listOf("请:Qǐng", "留意:liúyì", "紧急:jǐnjí", "出口:chūkǒu", "的:de", "位置:wèizhi"),
        correctAnswer = "请,留意,紧急,出口,的,位置",
        audioToSpeak = "请留意紧急出口的位置。"
    )
)
