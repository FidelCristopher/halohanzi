package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 124 (New HSK 5) — Stage 4: 深刻, 省会, 时刻, 细节
val bab124Stage4Part1Exercises = listOf(
    Exercise(
        id = "u124_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深刻",
        targetPinyin = "shēnkè",
        targetTranslation = "mendalam",
        correctAnswer = "mendalam",
        audioToSpeak = "深刻",
        pictureOptions = listOf(
            PictureOption("u124_s4_p1_q1_o_1", "mendalam", "", R.drawable.art_edu_study, true),
            PictureOption("u124_s4_p1_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u124_s4_p1_q1_o_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u124_s4_p1_q1_o_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u124_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        targetTranslation = "ibu kota provinsi",
        correctAnswer = "ibu kota provinsi",
        audioToSpeak = "省会",
        pictureOptions = listOf(
            PictureOption("u124_s4_p1_q2_o_1", "ibu kota provinsi", "", R.drawable.art_trans_train_station, true),
            PictureOption("u124_s4_p1_q2_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u124_s4_p1_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u124_s4_p1_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u124_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s4_p1_q3_1", "深刻", "shēnkè", "mendalam"),
            MatchPairItem("u124_s4_p1_q3_2", "省会", "shěnghuì", "ibu kota provinsi"),
            MatchPairItem("u124_s4_p1_q3_3", "印象", "yìnxiàng", "kesan"),
            MatchPairItem("u124_s4_p1_q3_4", "枢纽", "shūniǔ", "pusat penghubung")
        )
    ),

    Exercise(
        id = "u124_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam",
        sentenceWithBlank = "深刻 (________)",
        targetHanzi = "深刻",
        targetPinyin = "shēnkè",
        correctAnswer = "shenke",
        keyboardKeys = listOf("s", "h", "e", "n", "k", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "深刻"
    ),

    Exercise(
        id = "u124_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu kota provinsi",
        sentenceWithBlank = "省会 (________)",
        targetHanzi = "省会",
        targetPinyin = "shěnghuì",
        correctAnswer = "shenghui",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "u", "i", "a", "o", "b", "d", "j"),
        audioToSpeak = "省会"
    ),

    Exercise(
        id = "u124_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 场 精彩 的 跨年 音乐会 给 我 留下 了 深刻 印象",
        targetPinyin = "Nà chǎng jīngcǎi de kuànián yīnyuèhuì gěi wǒ liúxià le shēnkè yìnxiàng",
        targetTranslation = "Konser malam tahun baru yang memukau itu meninggalkan kesan mendalam bagi saya.",
        options = listOf(
            "Konser malam tahun baru yang memukau itu meninggalkan kesan mendalam bagi saya.",
            "Pameran kerajinan kayu itu menarik banyak kolektor dari kota-kota tetangga.",
            "Pelatihan memasak itu mengajarkan lima resep hidangan sehat yang praktis.",
            "Perjalanan kereta cepat itu melintasi jembatan panjang di atas sungai besar."
        ),
        correctAnswer = "Konser malam tahun baru yang memukau itu meninggalkan kesan mendalam bagi saya.",
        audioToSpeak = "那场精彩的跨年音乐会给我留下了深刻印象。"
    ),

    Exercise(
        id = "u124_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "杭州 和 成都 都 是 风景 如画 的 著名 省会 城市",
        targetPinyin = "Hángzhōu hé Chéngdū dōu shì fēngjǐng rúhuà de zhùmíng shěnghuì chéngshì",
        targetTranslation = "Hangzhou dan Chengdu keduanya adalah ibu kota provinsi ternama berpanorama indah.",
        options = listOf(
            "Hangzhou dan Chengdu keduanya adalah ibu kota provinsi ternama berpanorama indah.",
            "Beras dan gandum keduanya adalah komoditas pangan pokok penting dunia.",
            "Berenang dan berlari keduanya adalah olahraga aerobik yang menyehatkan jantung.",
            "Tahu dan tempe keduanya adalah olahan kedelai yang kaya protein nabati."
        ),
        correctAnswer = "Hangzhou dan Chengdu keduanya adalah ibu kota provinsi ternama berpanorama indah.",
        audioToSpeak = "杭州和成都都是风景如画的著名省会城市。"
    ),

    Exercise(
        id = "u124_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这篇 散文 语言 朴实 却 蕴含 着 深刻 的 人生 道理",
        targetPinyin = "Zhèpiān sǎnwén yǔyán pǔshí què yùnhán zhe shēnkè de rénshēng dàolǐ",
        targetTranslation = "Esai ini bahasanya bersahaja namun mengandung makna hidup yang mendalam.",
        sentenceWithBlank = "Esai ini bahasanya bersahaja namun mengandung makna hidup yang ________.",
        options = listOf("mendalam", "dangkal", "miring", "cepat"),
        correctAnswer = "mendalam",
        audioToSpeak = "这篇散文语言朴实却蕴含着深刻的人生道理。"
    ),

    Exercise(
        id = "u124_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu kota provinsi ini memiliki jaringan transportasi yang sangat maju.",
        targetHanzi = "这座 省会 城市 交通 十分 发达",
        targetPinyin = "Zhèzuò shěnghuì chéngshì jiāotōng shífēn fādá",
        wordChips = listOf("这座:Zhèzuò", "省会:shěnghuì", "城市:chéngshì", "交通:jiāotōng", "十分:shífēn", "发达:fādá"),
        correctAnswer = "这座,省会,城市,交通,十分,发达",
        illustrationRes = 0,
        audioToSpeak = "这座省会城市交通十分发达。"
    ),

    Exercise(
        id = "u124_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman merayakan festival di desa itu memberi kesan mendalam.",
        targetHanzi = "这次 经历 让 我 印象 深刻",
        targetPinyin = "Zhècì jīnglì ràng wǒ yìnxiàng shēnkè",
        wordChips = listOf("这次:Zhècì", "经历:jīnglì", "让:ràng", "我:wǒ", "印象:yìnxiàng", "深刻:shēnkè"),
        correctAnswer = "这次,经历,让,我,印象,深刻",
        audioToSpeak = "这次经历让我印象深刻。"
    )
)

val bab124Stage4Part2Exercises = listOf(
    Exercise(
        id = "u124_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时刻",
        targetPinyin = "shíkè",
        targetTranslation = "momen / senantiasa",
        correctAnswer = "momen / senantiasa",
        audioToSpeak = "时刻",
        pictureOptions = listOf(
            PictureOption("u124_s4_p2_q1_o_1", "momen / senantiasa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u124_s4_p2_q1_o_2", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u124_s4_p2_q1_o_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s4_p2_q1_o_4", "baju", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u124_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细节",
        targetPinyin = "xìjié",
        targetTranslation = "detail",
        correctAnswer = "detail",
        audioToSpeak = "细节",
        pictureOptions = listOf(
            PictureOption("u124_s4_p2_q2_o_1", "detail", "", R.drawable.art_work_clipboard, true),
            PictureOption("u124_s4_p2_q2_o_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u124_s4_p2_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u124_s4_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u124_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s4_p2_q3_1", "时刻", "shíkè", "momen / senantiasa"),
            MatchPairItem("u124_s4_p2_q3_2", "细节", "xìjié", "detail"),
            MatchPairItem("u124_s4_p2_q3_3", "难忘", "nánwàng", "tak terlupakan"),
            MatchPairItem("u124_s4_p2_q3_4", "注重", "zhùzhòng", "mengutamakan")
        )
    ),

    Exercise(
        id = "u124_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "momen / senantiasa",
        sentenceWithBlank = "时刻 (________)",
        targetHanzi = "时刻",
        targetPinyin = "shíkè",
        correctAnswer = "shike",
        keyboardKeys = listOf("s", "h", "i", "k", "e", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "时刻"
    ),

    Exercise(
        id = "u124_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "detail",
        sentenceWithBlank = "细节 (________)",
        targetHanzi = "细节",
        targetPinyin = "xìjié",
        correctAnswer = "xijie",
        keyboardKeys = listOf("x", "i", "j", "e", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "细节"
    ),

    Exercise(
        id = "u124_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相机 记录 下 了 家人 欢聚 一堂 的 珍贵 时刻",
        targetPinyin = "Xiàngjī jìlù xià le jiārén huānjù yìtáng de zhēnguì shíkè",
        targetTranslation = "Kamera mengabadikan momen berharga saat seluruh keluarga berkumpul gembira.",
        options = listOf(
            "Kamera mengabadikan momen berharga saat seluruh keluarga berkumpul gembira.",
            "Komputer menyimpan seluruh dokumen presentasi yang akan digunakan besok.",
            "Kalender meja menandai jadwal liburan nasional sepanjang tahun ini.",
            "Layar besar menampilkan daftar pemenang lomba desain poster kampus."
        ),
        correctAnswer = "Kamera mengabadikan momen berharga saat seluruh keluarga berkumpul gembira.",
        audioToSpeak = "相机记录下了家人欢聚一堂的珍贵时刻。"
    ),

    Exercise(
        id = "u124_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "筹办 庆典 活动 时 每 一个 小 细节 都 不 能 忽视",
        targetPinyin = "Chóubàn qìngdiǎn huódòng shí měi yígè xiǎo xìjié dōu bù néng hūshì",
        targetTranslation = "Saat mempersiapkan acara perayaan, setiap detail kecil pun tidak boleh diabaikan.",
        options = listOf(
            "Saat mempersiapkan acara perayaan, setiap detail kecil pun tidak boleh diabaikan.",
            "Saat menyeduh teh hijau, suhu air sebaiknya dijaga agar rasanya tetap lembut.",
            "Saat berlari jarak jauh, irama napas sebaiknya diatur secara stabil sejak awal.",
            "Saat membaca buku tebal, membuat ringkasan tiap bab sangat membantu ingatan."
        ),
        correctAnswer = "Saat mempersiapkan acara perayaan, setiap detail kecil pun tidak boleh diabaikan.",
        audioToSpeak = "筹办庆典活动时每一个小细节都不能忽视。"
    ),

    Exercise(
        id = "u124_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "成功 往往 取决于 对 关键 细节 的 精准 把握",
        targetPinyin = "Chénggōng wǎngwǎng qǔjuéyú duì guānjiàn xìjié de jīngzhǔn bǎwò",
        targetTranslation = "Keberhasilan sering kali ditentukan oleh ketepatan mengelola detail penting.",
        sentenceWithBlank = "Keberhasilan sering kali ditentukan oleh ketepatan mengelola ________ penting.",
        options = listOf("detail", "ibu kota", "tahun baru", "isi ulang"),
        correctAnswer = "detail",
        audioToSpeak = "成功往往取决于对关键细节的精准把握。"
    ),

    Exercise(
        id = "u124_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada momen penting ini, mari kita angkat gelas bersama-sama.",
        targetHanzi = "在 这 难忘 时刻 大家 一起 庆祝",
        targetPinyin = "Zài zhè nánwàng shíkè dàjiā yìqǐ qìngzhù",
        wordChips = listOf("在:Zài", "这:zhè", "难忘:nánwàng", "时刻:shíkè", "大家:dàjiā", "一起:yìqǐ", "庆祝:qìngzhù"),
        correctAnswer = "在,这,难忘,时刻,大家,一起,庆祝",
        illustrationRes = 0,
        audioToSpeak = "在这难忘时刻大家一起庆祝。"
    ),

    Exercise(
        id = "u124_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desainer ini sangat memperhatikan setiap detail kecil dalam karyanya.",
        targetHanzi = "她 做事 非常 注重 每 个 细节",
        targetPinyin = "Tā zuòshì fēicháng zhùzhòng měi gè xìjié",
        wordChips = listOf("她:Tā", "做事:zuòshì", "非常:fēicháng", "注重:zhùzhòng", "每:měi", "个:gè", "细节:xìjié"),
        correctAnswer = "她,做事,非常,注重,每,个,细节",
        audioToSpeak = "她做事非常注重每个细节。"
    )
)
