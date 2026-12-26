package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 126 (New HSK 5) — Stage 3: 里头, 前往, 人类, 人体
val bab126Stage3Part1Exercises = listOf(
    Exercise(
        id = "u126_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        targetTranslation = "di dalam",
        correctAnswer = "di dalam",
        audioToSpeak = "里头",
        pictureOptions = listOf(
            PictureOption("u126_s3_p1_q1_o_1", "di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u126_s3_p1_q1_o_2", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u126_s3_p1_q1_o_3", "ke kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u126_s3_p1_q1_o_4", "ke kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u126_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前往",
        targetPinyin = "qiánwǎng",
        targetTranslation = "menuju ke",
        correctAnswer = "menuju ke",
        audioToSpeak = "前往",
        pictureOptions = listOf(
            PictureOption("u126_s3_p1_q2_o_1", "menuju ke", "", R.drawable.art_trans_go, true),
            PictureOption("u126_s3_p1_q2_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u126_s3_p1_q2_o_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u126_s3_p1_q2_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u126_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s3_p1_q3_1", "里头", "lǐtou", "di dalam"),
            MatchPairItem("u126_s3_p1_q3_2", "前往", "qiánwǎng", "menuju ke"),
            MatchPairItem("u126_s3_p1_q3_3", "抽屉", "chōuti", "laci"),
            MatchPairItem("u126_s3_p1_q3_4", "目的地", "mùdìdì", "tujuan")
        )
    ),

    Exercise(
        id = "u126_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam",
        sentenceWithBlank = "里头 (________)",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        correctAnswer = "litou",
        keyboardKeys = listOf("l", "i", "t", "o", "u", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "里头"
    ),

    Exercise(
        id = "u126_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuju ke",
        sentenceWithBlank = "前往 (________)",
        targetHanzi = "前往",
        targetPinyin = "qiánwǎng",
        correctAnswer = "qianwang",
        keyboardKeys = listOf("q", "i", "a", "n", "w", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "前往"
    ),

    Exercise(
        id = "u126_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书桌 抽屉 里头 整齐 放着 我 的 体检 报告",
        targetPinyin = "Shūzhuō chōuti lǐtou zhěngqí fàngzhe wǒ de tǐjiǎn bàogào",
        targetTranslation = "Di dalam laci meja belajar tersimpan rapi laporan pemeriksaan kesehatan saya.",
        options = listOf(
            "Di dalam laci meja belajar tersimpan rapi laporan pemeriksaan kesehatan saya.",
            "Di atas rak buku ruang tamu tersusun rapi koleksi majalah arsitektur.",
            "Di depan gerbang utama rumah sakit tersedia halte bus antar kota.",
            "Di samping jendela kamar tidur terdapat pot tanaman hias hijau."
        ),
        correctAnswer = "Di dalam laci meja belajar tersimpan rapi laporan pemeriksaan kesehatan saya.",
        audioToSpeak = "书桌抽屉里头整齐放着我的体检报告。"
    ),

    Exercise(
        id = "u126_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专家 团队 明早 将 乘 高铁 前往 上海 参加 峰会",
        targetPinyin = "Zhuānjiā tuánduì míngzǎo jiāng chéng gāotiě qiánwǎng Shànghǎi cānjiā fēnghuì",
        targetTranslation = "Tim pakar besok pagi akan naik kereta cepat menuju Shanghai menghadiri konferensi puncak.",
        options = listOf(
            "Tim pakar besok pagi akan naik kereta cepat menuju Shanghai menghadiri konferensi puncak.",
            "Kelompok relawan sore ini akan membagikan buku bacaan di perpustakaan desa.",
            "Rombongan pelajar pekan depan akan mengunjungi museum sejarah alam nasional.",
            "Tim dokter hari ini akan mengadakan penyuluhan gizi di balai warga."
        ),
        correctAnswer = "Tim pakar besok pagi akan naik kereta cepat menuju Shanghai menghadiri konferensi puncak.",
        audioToSpeak = "专家团队明早将乘高铁前往上海参加峰会。"
    ),

    Exercise(
        id = "u126_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "箱子 里头 装着 这次 义诊 需要 的 全部 器材",
        targetPinyin = "Xiāngzi lǐtou zhuāngzhe zhècì yìzhěn xūyào de quánbù qìcái",
        targetTranslation = "Di dalam kotak berisi seluruh perlengkapan yang dibutuhkan untuk bakti medis ini.",
        sentenceWithBlank = "________ kotak berisi seluruh perlengkapan yang dibutuhkan untuk bakti medis ini.",
        options = listOf("Di dalam", "Di belakang", "Menuju", "Bolak-balik"),
        correctAnswer = "Di dalam",
        audioToSpeak = "箱子里头装着这次义诊需要的全部器材。"
    ),

    Exercise(
        id = "u126_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para peserta diarahkan menuju ruang seminar di lantai tiga.",
        targetHanzi = "请 各位 嘉宾 前往 三楼 会场",
        targetPinyin = "Qǐng gèwèi jiābīn qiánwǎng sānlóu huìchǎng",
        wordChips = listOf("请:Qǐng", "各位:gèwèi", "嘉宾:jiābīn", "前往:qiánwǎng", "三楼:sānlóu", "会场:huìchǎng"),
        correctAnswer = "请,各位,嘉宾,前往,三楼,会场",
        illustrationRes = 0,
        audioToSpeak = "请各位嘉宾前往三楼会场。"
    ),

    Exercise(
        id = "u126_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa yang ada di dalam kotak hadiah kecil berwarna hijau itu?",
        targetHanzi = "绿色 盒子 里头 装 了 什么",
        targetPinyin = "Lǜsè hézi lǐtou zhuāng le shénme",
        wordChips = listOf("绿色:Lǜsè", "盒子:hézi", "里头:lǐtou", "装:zhuāng", "了:le", "什么:shénme"),
        correctAnswer = "绿色,盒子,里头,装,了,什么",
        audioToSpeak = "绿色盒子里头装了什么？"
    )
)

val bab126Stage3Part2Exercises = listOf(
    Exercise(
        id = "u126_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人类",
        targetPinyin = "rénlèi",
        targetTranslation = "umat manusia",
        correctAnswer = "umat manusia",
        audioToSpeak = "人类",
        pictureOptions = listOf(
            PictureOption("u126_s3_p2_q1_o_1", "umat manusia", "", R.drawable.art_two_friends, true),
            PictureOption("u126_s3_p2_q1_o_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u126_s3_p2_q1_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u126_s3_p2_q1_o_4", "matahari", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u126_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人体",
        targetPinyin = "réntǐ",
        targetTranslation = "tubuh manusia",
        correctAnswer = "tubuh manusia",
        audioToSpeak = "人体",
        pictureOptions = listOf(
            PictureOption("u126_s3_p2_q2_o_1", "tubuh manusia", "", R.drawable.art_med_healthy, true),
            PictureOption("u126_s3_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u126_s3_p2_q2_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u126_s3_p2_q2_o_4", "sakit kepala", "", R.drawable.art_med_headache, false)
        )
    ),

    Exercise(
        id = "u126_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s3_p2_q3_1", "人类", "rénlèi", "umat manusia"),
            MatchPairItem("u126_s3_p2_q3_2", "人体", "réntǐ", "tubuh manusia"),
            MatchPairItem("u126_s3_p2_q3_3", "地球", "dìqiú", "bumi"),
            MatchPairItem("u126_s3_p2_q3_4", "健康", "jiànkāng", "kesehatan")
        )
    ),

    Exercise(
        id = "u126_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umat manusia",
        sentenceWithBlank = "人类 (________)",
        targetHanzi = "人类",
        targetPinyin = "rénlèi",
        correctAnswer = "renlei",
        keyboardKeys = listOf("r", "e", "n", "l", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "人类"
    ),

    Exercise(
        id = "u126_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tubuh manusia",
        sentenceWithBlank = "人体 (________)",
        targetHanzi = "人体",
        targetPinyin = "réntǐ",
        correctAnswer = "renti",
        keyboardKeys = listOf("r", "e", "n", "t", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "人体"
    ),

    Exercise(
        id = "u126_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 地球 生态 环境 是 全 人类 共同 的 责任",
        targetPinyin = "Bǎohù dìqiú shēngtài huánjìng shì quán rénlèi gòngtóng de zérèn",
        targetTranslation = "Melindungi lingkungan ekologis bumi adalah tanggung jawab bersama seluruh umat manusia.",
        options = listOf(
            "Melindungi lingkungan ekologis bumi adalah tanggung jawab bersama seluruh umat manusia.",
            "Menjaga ketertiban lalu lintas di jalan raya adalah kewajiban semua pengendara.",
            "Merawat kebersihan fasilitas umum adalah kebiasaan baik warga kota modern.",
            "Mempelajari sejarah dan budaya bangsa adalah bekal penting generasi muda."
        ),
        correctAnswer = "Melindungi lingkungan ekologis bumi adalah tanggung jawab bersama seluruh umat manusia.",
        audioToSpeak = "保护地球生态环境是全人类共同的责任。"
    ),

    Exercise(
        id = "u126_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水分 约 占 成年 人体 体重 的 百分之六十 以上",
        targetPinyin = "Shuǐfèn yuē zhàn chéngnián réntǐ tǐzhòng de bǎifēnzhīliùshí yǐshàng",
        targetTranslation = "Air mencakup lebih dari enam puluh persen berat tubuh manusia dewasa.",
        options = listOf(
            "Air mencakup lebih dari enam puluh persen berat tubuh manusia dewasa.",
            "Hutan hujan tropis menyimpan beragam spesies tumbuhan obat yang langka.",
            "Sinar matahari pagi membantu pembentukan vitamin alami bagi kekuatan tulang.",
            "Olahraga aerobik rutin melancarkan peredaran darah ke seluruh organ tubuh."
        ),
        correctAnswer = "Air mencakup lebih dari enam puluh persen berat tubuh manusia dewasa.",
        audioToSpeak = "水分约占成年人体体重的百分之六十以上。"
    ),

    Exercise(
        id = "u126_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "科学 饮食 能 为 人体 提供 每日 必需 的 营养",
        targetPinyin = "Kēxué yǐnshí néng wèi réntǐ tígōng měirì bìxū de yíngyǎng",
        targetTranslation = "Pola makan ilmiah dapat menyediakan gizi harian yang dibutuhkan tubuh manusia.",
        sentenceWithBlank = "Pola makan ilmiah dapat menyediakan gizi harian yang dibutuhkan ________.",
        options = listOf("tubuh manusia", "robot pintar", "batu besar", "laci meja"),
        correctAnswer = "tubuh manusia",
        audioToSpeak = "科学饮食能为人体提供每日必需的营养。"
    ),

    Exercise(
        id = "u126_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemajuan ilmu pengetahuan membawa banyak manfaat bagi umat manusia.",
        targetHanzi = "科技 进步 造福 全 人类 社会",
        targetPinyin = "Kējì jìnbù zàofú quán rénlèi shèhuì",
        wordChips = listOf("科技:Kējì", "进步:jìnbù", "造福:zàofú", "全:quán", "人类:rénlèi", "社会:shèhuì"),
        correctAnswer = "科技,进步,造福,全,人类,社会",
        illustrationRes = 0,
        audioToSpeak = "科技进步造福全人类社会。"
    ),

    Exercise(
        id = "u126_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memahami struktur tubuh manusia membantu kita menjaga kesehatan lebih baik.",
        targetHanzi = "了解 人体 结构 有助于 保持 健康",
        targetPinyin = "Liǎojiě réntǐ jiégòu yǒuzhùyú bǎochí jiànkāng",
        wordChips = listOf("了解:Liǎojiě", "人体:réntǐ", "结构:jiégòu", "有助于:yǒuzhùyú", "保持:bǎochí", "健康:jiànkāng"),
        correctAnswer = "了解,人体,结构,有助于,保持,健康",
        audioToSpeak = "了解人体结构有助于保持健康。"
    )
)
