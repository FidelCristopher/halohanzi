package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 123 (New HSK 5) — Stage 3: 赏, 随, 玩具, 围绕
val bab123Stage3Part1Exercises = listOf(
    Exercise(
        id = "u123_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        targetTranslation = "menikmati keindahan",
        correctAnswer = "menikmati keindahan",
        audioToSpeak = "赏",
        pictureOptions = listOf(
            PictureOption("u123_s3_p1_q1_o_1", "menikmati keindahan", "", R.drawable.art_nature_flower, true),
            PictureOption("u123_s3_p1_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u123_s3_p1_q1_o_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u123_s3_p1_q1_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u123_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随",
        targetPinyin = "suí",
        targetTranslation = "mengikuti / seiring",
        correctAnswer = "mengikuti / seiring",
        audioToSpeak = "随",
        pictureOptions = listOf(
            PictureOption("u123_s3_p1_q2_o_1", "mengikuti / seiring", "", R.drawable.art_trans_go, true),
            PictureOption("u123_s3_p1_q2_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u123_s3_p1_q2_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u123_s3_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u123_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s3_p1_q3_1", "赏", "shǎng", "menikmati keindahan"),
            MatchPairItem("u123_s3_p1_q3_2", "随", "suí", "mengikuti / seiring"),
            MatchPairItem("u123_s3_p1_q3_3", "赏月", "shǎngyuè", "menikmati bulan"),
            MatchPairItem("u123_s3_p1_q3_4", "随身", "suíshēn", "dibawa serta")
        )
    ),

    Exercise(
        id = "u123_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikmati keindahan",
        sentenceWithBlank = "赏 (________)",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "赏"
    ),

    Exercise(
        id = "u123_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti / seiring",
        sentenceWithBlank = "随 (________)",
        targetHanzi = "随",
        targetPinyin = "suí",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "随"
    ),

    Exercise(
        id = "u123_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中秋 夜晚 家人 围坐 庭院 一起 吃 月饼 赏 明月",
        targetPinyin = "Zhōngqiū yèwǎn jiārén wéizuò tíngyuàn yìqǐ chī yuèbǐng shǎng míngyuè",
        targetTranslation = "Pada malam Festival Pertengahan Musim Gugur, keluarga duduk di halaman makan kue bulan sambil menikmati bulan purnama.",
        options = listOf(
            "Pada malam Festival Pertengahan Musim Gugur, keluarga duduk di halaman makan kue bulan sambil menikmati bulan purnama.",
            "Pada pagi hari pertama liburan, seluruh rombongan berkumpul di stasiun kereta cepat.",
            "Pada sore hari Minggu, para tetangga bersama-sama menanam pohon di sepanjang jalan.",
            "Pada akhir semester, para mahasiswa mempresentasikan hasil penelitian di aula utama."
        ),
        correctAnswer = "Pada malam Festival Pertengahan Musim Gugur, keluarga duduk di halaman makan kue bulan sambil menikmati bulan purnama.",
        audioToSpeak = "中秋夜晚家人围坐庭院一起吃月饼赏明月。"
    ),

    Exercise(
        id = "u123_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 随 我 往 这边 走 我 带 您 参观 展厅",
        targetPinyin = "Qǐng suí wǒ wǎng zhèbiān zǒu wǒ dài nín cānguān zhǎntīng",
        targetTranslation = "Silakan ikuti saya ke sebelah sini, saya antar Anda melihat ruang pameran.",
        options = listOf(
            "Silakan ikuti saya ke sebelah sini, saya antar Anda melihat ruang pameran.",
            "Silakan isi formulir pendaftaran di meja depan sebelum mengambil nomor antrean.",
            "Silakan cicipi secangkir teh melati hangat sambil menunggu rekan Anda tiba.",
            "Silakan periksa kembali jadwal keberangkatan pada layar informasi ruang tunggu."
        ),
        correctAnswer = "Silakan ikuti saya ke sebelah sini, saya antar Anda melihat ruang pameran.",
        audioToSpeak = "请随我往这边走我带您参观展厅。"
    ),

    Exercise(
        id = "u123_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 去 公园 赏 花 是 许多 家庭 的 传统 活动",
        targetPinyin = "Chūntiān qù gōngyuán shǎng huā shì xǔduō jiātíng de chuántǒng huódòng",
        targetTranslation = "Pergi ke taman menikmati bunga pada musim semi adalah kegiatan tradisi banyak keluarga.",
        sentenceWithBlank = "Pergi ke taman ________ bunga pada musim semi adalah kegiatan tradisi banyak keluarga.",
        options = listOf("menikmati", "menjemur", "mengelilingi", "menghitung"),
        correctAnswer = "menikmati",
        audioToSpeak = "春天去公园赏花是许多家庭的传统活动。"
    ),

    Exercise(
        id = "u123_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring perkembangan zaman, cara orang bersantai semakin beragam.",
        targetHanzi = "随 着 时代 变化 娱乐 更 丰富",
        targetPinyin = "Suí zhe shídài biànhuà yúlè gèng fēngfù",
        wordChips = listOf("随:Suí", "着:zhe", "时代:shídài", "变化:biànhuà", "娱乐:yúlè", "更:gèng", "丰富:fēngfù"),
        correctAnswer = "随,着,时代,变化,娱乐,更,丰富",
        illustrationRes = 0,
        audioToSpeak = "随着时代变化娱乐更丰富。"
    ),

    Exercise(
        id = "u123_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur sangat indah untuk menikmati daun merah di pegunungan.",
        targetHanzi = "秋天 去 山上 赏 红叶 很 美",
        targetPinyin = "Qiūtiān qù shānshang shǎng hóngyè hěn měi",
        wordChips = listOf("秋天:Qiūtiān", "去:qù", "山上:shānshang", "赏:shǎng", "红叶:hóngyè", "很:hěn", "美:měi"),
        correctAnswer = "秋天,去,山上,赏,红叶,很,美",
        audioToSpeak = "秋天去山上赏红叶很美。"
    )
)

val bab123Stage3Part2Exercises = listOf(
    Exercise(
        id = "u123_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩具",
        targetPinyin = "wánjù",
        targetTranslation = "mainan",
        correctAnswer = "mainan",
        audioToSpeak = "玩具",
        pictureOptions = listOf(
            PictureOption("u123_s3_p2_q1_o_1", "mainan", "", R.drawable.art_child_boy, true),
            PictureOption("u123_s3_p2_q1_o_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u123_s3_p2_q1_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u123_s3_p2_q1_o_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u123_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        targetTranslation = "mengelilingi / berfokus pada",
        correctAnswer = "mengelilingi / berfokus pada",
        audioToSpeak = "围绕",
        pictureOptions = listOf(
            PictureOption("u123_s3_p2_q2_o_1", "mengelilingi / berfokus pada", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u123_s3_p2_q2_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u123_s3_p2_q2_o_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u123_s3_p2_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u123_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s3_p2_q3_1", "玩具", "wánjù", "mainan"),
            MatchPairItem("u123_s3_p2_q3_2", "围绕", "wéirào", "mengelilingi / berfokus"),
            MatchPairItem("u123_s3_p2_q3_3", "积木", "jīmù", "balok susun"),
            MatchPairItem("u123_s3_p2_q3_4", "主题", "zhǔtí", "tema / topik")
        )
    ),

    Exercise(
        id = "u123_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mainan",
        sentenceWithBlank = "玩具 (________)",
        targetHanzi = "玩具",
        targetPinyin = "wánjù",
        correctAnswer = "wanju",
        keyboardKeys = listOf("w", "a", "n", "j", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "玩具"
    ),

    Exercise(
        id = "u123_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelilingi / berfokus pada",
        sentenceWithBlank = "围绕 (________)",
        targetHanzi = "围绕",
        targetPinyin = "wéirào",
        correctAnswer = "weirao",
        keyboardKeys = listOf("w", "e", "i", "r", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "围绕"
    ),

    Exercise(
        id = "u123_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "益智 拼图 玩具 既 有趣 又 能 锻炼 孩子 的 思维",
        targetPinyin = "Yìzhì pīntú wánjù jì yǒuqù yòu néng duànliàn háizi de sīwéi",
        targetTranslation = "Mainan puzzle edukatif menyenangkan sekaligus melatih daya pikir anak.",
        options = listOf(
            "Mainan puzzle edukatif menyenangkan sekaligus melatih daya pikir anak.",
            "Sepeda lipat ringan praktis sekaligus mudah disimpan di dalam apartemen.",
            "Kursi ergonomis modern nyaman sekaligus menjaga kesehatan tulang punggung.",
            "Kamera digital mungil jernih sekaligus mudah dibawa saat bepergian jauh."
        ),
        correctAnswer = "Mainan puzzle edukatif menyenangkan sekaligus melatih daya pikir anak.",
        audioToSpeak = "益智拼图玩具既有趣又能锻炼孩子的思维。"
    ),

    Exercise(
        id = "u123_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 读书会 围绕 现代 文学 主题 展开 讨论",
        targetPinyin = "Jīntiān de dúshūhuì wéirào xiàndài wénxué zhǔtí zhǎnkāi tǎolùn",
        targetTranslation = "Klub membaca hari ini berdiskusi dengan berfokus pada tema sastra modern.",
        options = listOf(
            "Klub membaca hari ini berdiskusi dengan berfokus pada tema sastra modern.",
            "Kelas memasak hari ini mempraktikkan resep kue tradisional dari tepung beras.",
            "Lomba lukis hari ini diikuti ratusan pelajar sekolah dasar dan menengah.",
            "Kunjungan museum hari ini dipandu langsung oleh sejarawan senior kota."
        ),
        correctAnswer = "Klub membaca hari ini berdiskusi dengan berfokus pada tema sastra modern.",
        audioToSpeak = "今天的读书会围绕现代文学主题展开讨论。"
    ),

    Exercise(
        id = "u123_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "玩完 以后 孩子 主动 把 玩具 放 回 收纳箱",
        targetPinyin = "Wánwán yǐhòu háizi zhǔdòng bǎ wánjù fàng huí shōunàxiāng",
        targetTranslation = "Setelah selesai bermain, anak berinisiatif menyimpan kembali mainan ke kotak penyimpanan.",
        sentenceWithBlank = "Setelah selesai bermain, anak berinisiatif menyimpan kembali ________ ke kotak penyimpanan.",
        options = listOf("mainan", "warga", "pakar", "langkah"),
        correctAnswer = "mainan",
        audioToSpeak = "玩完以后孩子主动把玩具放回收纳箱。"
    ),

    Exercise(
        id = "u123_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah kayu ini dikelilingi pepohonan hijau yang rindang dan sejuk.",
        targetHanzi = "小屋 周围 围绕 着 翠绿 树林",
        targetPinyin = "Xiǎowū zhōuwéi wéirào zhe cuìlǜ shùlín",
        wordChips = listOf("小屋:Xiǎowū", "周围:zhōuwéi", "围绕:wéirào", "着:zhe", "翠绿:cuìlǜ", "树林:shùlín"),
        correctAnswer = "小屋,周围,围绕,着,翠绿,树林",
        illustrationRes = 0,
        audioToSpeak = "小屋周围围绕着翠绿树林。"
    ),

    Exercise(
        id = "u123_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertemuan kali ini berfokus pada pembahasan rencana kegiatan rekreasi.",
        targetHanzi = "讨论 围绕 这个 主题 进行",
        targetPinyin = "Tǎolùn wéirào zhège zhǔtí jìnxíng",
        wordChips = listOf("讨论:Tǎolùn", "围绕:wéirào", "这个:zhège", "主题:zhǔtí", "进行:jìnxíng"),
        correctAnswer = "讨论,围绕,这个,主题,进行",
        audioToSpeak = "讨论围绕这个主题进行。"
    )
)
