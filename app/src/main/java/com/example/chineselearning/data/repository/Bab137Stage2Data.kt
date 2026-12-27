package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 137 (New HSK 5) — Stage 2: 季度, 讲述, 明星, 如何
val bab137Stage2Part1Exercises = listOf(
    Exercise(
        id = "u137_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季度",
        targetPinyin = "jìdù",
        targetTranslation = "kuartal / triwulan",
        correctAnswer = "kuartal / triwulan",
        audioToSpeak = "季度",
        pictureOptions = listOf(
            PictureOption("u137_s2_p1_q1_o_1", "kuartal / triwulan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u137_s2_p1_q1_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s2_p1_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u137_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u137_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲述",
        targetPinyin = "jiǎngshù",
        targetTranslation = "menceritakan / menuturkan",
        correctAnswer = "menceritakan / menuturkan",
        audioToSpeak = "讲述",
        pictureOptions = listOf(
            PictureOption("u137_s2_p1_q2_o_1", "menceritakan / menuturkan", "", R.drawable.art_person_guru, true),
            PictureOption("u137_s2_p1_q2_o_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s2_p1_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s2_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u137_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s2_p1_q3_1", "季度", "jìdù", "kuartal / triwulan"),
            MatchPairItem("u137_s2_p1_q3_2", "讲述", "jiǎngshù", "menceritakan"),
            MatchPairItem("u137_s2_p1_q3_3", "报告", "bàogào", "laporan"),
            MatchPairItem("u137_s2_p1_q3_4", "经历", "jīnglì", "pengalaman")
        )
    ),

    Exercise(
        id = "u137_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuartal / triwulan",
        sentenceWithBlank = "季度 (________)",
        targetHanzi = "季度",
        targetPinyin = "jìdù",
        correctAnswer = "jidu",
        keyboardKeys = listOf("j", "i", "d", "u", "a", "e", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "季度"
    ),

    Exercise(
        id = "u137_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menceritakan / menuturkan",
        sentenceWithBlank = "讲述 (________)",
        targetHanzi = "讲述",
        targetPinyin = "jiǎngshù",
        correctAnswer = "jiangshu",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "s", "h", "u", "e", "o", "b", "d"),
        audioToSpeak = "讲述"
    ),

    Exercise(
        id = "u137_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 季度 的 销售 业绩 比 去年 同期 增长 了 不少",
        targetPinyin = "Zhè gè jìdù de xiāoshòu yèjì bǐ qùnián tóngqī zēngzhǎng le bùshǎo",
        targetTranslation = "Kinerja penjualan kuartal ini meningkat cukup banyak dibanding periode sama tahun lalu.",
        options = listOf(
            "Kinerja penjualan kuartal ini meningkat cukup banyak dibanding periode sama tahun lalu.",
            "Curah hujan di wilayah selatan bulan ini lebih rendah dibanding tahun kemarin.",
            "Jumlah peserta kursus memasak akhir pekan ini lebih ramai dari perkiraan panitia.",
            "Kualitas tidur saya minggu ini jauh lebih nyenyak setelah rutin berolahraga sore."
        ),
        correctAnswer = "Kinerja penjualan kuartal ini meningkat cukup banyak dibanding periode sama tahun lalu.",
        audioToSpeak = "这个季度的销售业绩比去年同期增长了不少。"
    ),

    Exercise(
        id = "u137_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 生动 讲述 了 一 位 气象 学者 的 科研 故事",
        targetPinyin = "Zhè běn shū shēngdòng jiǎngshù le yí wèi qìxiàng xuézhě de kēyán gùshi",
        targetTranslation = "Buku ini menuturkan dengan hidup kisah penelitian seorang ilmuwan meteorologi.",
        options = listOf(
            "Buku ini menuturkan dengan hidup kisah penelitian seorang ilmuwan meteorologi.",
            "Taman ini menyediakan jalur sepeda yang aman di sepanjang tepi danau.",
            "Restoran ini menyajikan hidangan khas daerah dengan resep turun-temurun.",
            "Gedung ini dilengkapi panel surya di atap untuk menghemat listrik harian."
        ),
        correctAnswer = "Buku ini menuturkan dengan hidup kisah penelitian seorang ilmuwan meteorologi.",
        audioToSpeak = "这本书生动讲述了一位气象学者的科研故事。"
    ),

    Exercise(
        id = "u137_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老 船长 给 我们 讲述 了 他 多年 在 海上 航行 的 经历",
        targetPinyin = "Lǎo chuánzhǎng gěi wǒmen jiǎngshù le tā duōnián zài hǎishàng hángxíng de jīnglì",
        targetTranslation = "Kapten tua itu menceritakan pengalamannya berlayar di laut selama bertahun-tahun.",
        sentenceWithBlank = "Kapten tua itu ________ pengalamannya berlayar di laut selama bertahun-tahun.",
        options = listOf("menceritakan", "menunggu", "melambangkan", "menghangat"),
        correctAnswer = "menceritakan",
        audioToSpeak = "老船长给我们讲述了他多年在海上航行的经历。"
    ),

    Exercise(
        id = "u137_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan mengadakan rapat evaluasi setiap akhir kuartal.",
        targetHanzi = "公司 每 个 季度 都 会 开 总结会",
        targetPinyin = "Gōngsī měi gè jìdù dōu huì kāi zǒngjiéhuì",
        wordChips = listOf("公司:Gōngsī", "每:měi", "个:gè", "季度:jìdù", "都:dōu", "会:huì", "开:kāi", "总结会:zǒngjiéhuì"),
        correctAnswer = "公司,每,个,季度,都,会,开,总结会",
        illustrationRes = 0,
        audioToSpeak = "公司每个季度都会开总结会。"
    ),

    Exercise(
        id = "u137_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film dokumenter ini menceritakan perubahan iklim di kutub utara.",
        targetHanzi = "这 部 纪录片 讲述 了 北极 气候 变化",
        targetPinyin = "Zhè bù jìlùpiàn jiǎngshù le běijí qìhòu biànhuà",
        wordChips = listOf("这:Zhè", "部:bù", "纪录片:jìlùpiàn", "讲述:jiǎngshù", "了:le", "北极:běijí", "气候:qìhòu", "变化:biànhuà"),
        correctAnswer = "这,部,纪录片,讲述,了,北极,气候,变化",
        audioToSpeak = "这部纪录片讲述了北极气候变化。"
    )
)

val bab137Stage2Part2Exercises = listOf(
    Exercise(
        id = "u137_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明星",
        targetPinyin = "míngxīng",
        targetTranslation = "bintang / selebritas",
        correctAnswer = "bintang / selebritas",
        audioToSpeak = "明星",
        pictureOptions = listOf(
            PictureOption("u137_s2_p2_q1_o_1", "bintang / selebritas", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u137_s2_p2_q1_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u137_s2_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s2_p2_q1_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u137_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如何",
        targetPinyin = "rúhé",
        targetTranslation = "bagaimana",
        correctAnswer = "bagaimana",
        audioToSpeak = "如何",
        pictureOptions = listOf(
            PictureOption("u137_s2_p2_q2_o_1", "bagaimana", "", R.drawable.art_log_question, true),
            PictureOption("u137_s2_p2_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u137_s2_p2_q2_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s2_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u137_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s2_p2_q3_1", "明星", "míngxīng", "selebritas / bintang"),
            MatchPairItem("u137_s2_p2_q3_2", "如何", "rúhé", "bagaimana"),
            MatchPairItem("u137_s2_p2_q3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u137_s2_p2_q3_4", "解决", "jiějué", "menyelesaikan")
        )
    ),

    Exercise(
        id = "u137_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bintang / selebritas",
        sentenceWithBlank = "明星 (________)",
        targetHanzi = "明星",
        targetPinyin = "míngxīng",
        correctAnswer = "mingxing",
        keyboardKeys = listOf("m", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "明星"
    ),

    Exercise(
        id = "u137_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana",
        sentenceWithBlank = "如何 (________)",
        targetHanzi = "如何",
        targetPinyin = "rúhé",
        correctAnswer = "ruhe",
        keyboardKeys = listOf("r", "u", "h", "e", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "如何"
    ),

    Exercise(
        id = "u137_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 公益 明星 经常 号召 粉丝 一起 参与 植树 活动",
        targetPinyin = "Nà wèi gōngyì míngxīng jīngcháng hàozhào fěnsī yìqǐ cānyù zhíshù huódòng",
        targetTranslation = "Selebritas peduli sosial itu sering mengajak penggemarnya ikut kegiatan menanam pohon.",
        options = listOf(
            "Selebritas peduli sosial itu sering mengajak penggemarnya ikut kegiatan menanam pohon.",
            "Pelatih renang itu selalu mengingatkan muridnya untuk melakukan pemanasan sebelum masuk kolam.",
            "Pemilik kedai kopi itu rutin mengganti biji kopi pilihan setiap awal bulan.",
            "Petugas taman itu setiap pagi menyapu daun kering di sepanjang jalan setapak."
        ),
        correctAnswer = "Selebritas peduli sosial itu sering mengajak penggemarnya ikut kegiatan menanam pohon.",
        audioToSpeak = "那位公益明星经常号召粉丝一起参与植树活动。"
    ),

    Exercise(
        id = "u137_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 明天 天气 如何 我们 都 按 原定 计划 出发",
        targetPinyin = "Wúlùn míngtiān tiānqì rúhé wǒmen dōu àn yuándìng jìhuà chūfā",
        targetTranslation = "Bagaimanapun cuaca besok, kita tetap berangkat sesuai rencana semula.",
        options = listOf(
            "Bagaimanapun cuaca besok, kita tetap berangkat sesuai rencana semula.",
            "Ketika musim gugur tiba, daun maple di bukit itu berubah merah cerah.",
            "Setelah rapat selesai, tim desain langsung memperbaiki tata letak poster.",
            "Sebelum tidur malam, ibu selalu memeriksa apakah pintu depan sudah terkunci."
        ),
        correctAnswer = "Bagaimanapun cuaca besok, kita tetap berangkat sesuai rencana semula.",
        audioToSpeak = "无论明天天气如何我们都按原定计划出发。"
    ),

    Exercise(
        id = "u137_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 教教 我 在 户外 露营 时 如何 判断 天气 变化",
        targetPinyin = "Qǐng jiāojiao wǒ zài hùwài lùyíng shí rúhé pànduàn tiānqì biànhuà",
        targetTranslation = "Tolong ajari saya bagaimana cara membaca perubahan cuaca saat berkemah di alam terbuka.",
        sentenceWithBlank = "Tolong ajari saya ________ cara membaca perubahan cuaca saat berkemah di alam terbuka.",
        options = listOf("bagaimana", "sekeliling", "di langit", "tanpa batas"),
        correctAnswer = "bagaimana",
        audioToSpeak = "请教教我在户外露营时如何判断天气变化。"
    ),

    Exercise(
        id = "u137_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu tahu bagaimana cara merawat tanaman hias ini?",
        targetHanzi = "你 知道 如何 照顾 这 盆 植物 吗",
        targetPinyin = "Nǐ zhīdào rúhé zhàogù zhè pén zhíwù ma",
        wordChips = listOf("你:Nǐ", "知道:zhīdào", "如何:rúhé", "照顾:zhàogù", "这:zhè", "盆:pén", "植物:zhíwù", "吗:ma"),
        correctAnswer = "你,知道,如何,照顾,这,盆,植物,吗",
        illustrationRes = 0,
        audioToSpeak = "你知道如何照顾这盆植物吗。"
    ),

    Exercise(
        id = "u137_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemain basket bintang itu sangat ramah kepada semua penggemar.",
        targetHanzi = "那 位 篮球 明星 对 球迷 很 友善",
        targetPinyin = "Nà wèi lánqiú míngxīng duì qiúmí hěn yǒushàn",
        wordChips = listOf("那:Nà", "位:wèi", "篮球:lánqiú", "明星:míngxīng", "对:duì", "球迷:qiúmí", "很:hěn", "友善:yǒushàn"),
        correctAnswer = "那,位,篮球,明星,对,球迷,很,友善",
        audioToSpeak = "那位篮球明星对球迷很友善。"
    )
)
