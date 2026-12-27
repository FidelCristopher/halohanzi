package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 135 (New HSK 5) — Stage 5: 寻找, 有力, 在于, 至
val bab135Stage5Part1Exercises = listOf(
    Exercise(
        id = "u135_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寻找",
        targetPinyin = "xúnzhǎo",
        targetTranslation = "mencari",
        correctAnswer = "mencari",
        audioToSpeak = "寻找",
        pictureOptions = listOf(
            PictureOption("u135_s5_p1_q1_o_1", "mencari", "", R.drawable.art_log_question, true),
            PictureOption("u135_s5_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u135_s5_p1_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u135_s5_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u135_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有力",
        targetPinyin = "yǒulì",
        targetTranslation = "kuat / bertenaga",
        correctAnswer = "kuat / bertenaga",
        audioToSpeak = "有力",
        pictureOptions = listOf(
            PictureOption("u135_s5_p1_q2_o_1", "kuat / bertenaga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u135_s5_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s5_p1_q2_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u135_s5_p1_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u135_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s5_p1_q3_1", "寻找", "xúnzhǎo", "mencari"),
            MatchPairItem("u135_s5_p1_q3_2", "有力", "yǒulì", "kuat / bertenaga"),
            MatchPairItem("u135_s5_p1_q3_3", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u135_s5_p1_q3_4", "支持", "zhīchí", "dukungan")
        )
    ),

    Exercise(
        id = "u135_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari",
        sentenceWithBlank = "寻找 (________)",
        targetHanzi = "寻找",
        targetPinyin = "xúnzhǎo",
        correctAnswer = "xunzhao",
        keyboardKeys = listOf("x", "u", "n", "z", "h", "a", "o", "e", "i", "b", "d", "g"),
        audioToSpeak = "寻找"
    ),

    Exercise(
        id = "u135_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / bertenaga",
        sentenceWithBlank = "有力 (________)",
        targetHanzi = "有力",
        targetPinyin = "yǒulì",
        correctAnswer = "youli",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "有力"
    ),

    Exercise(
        id = "u135_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 失眠 问题 时 要 耐心 寻找 适合 自己 的 放松 方法",
        targetPinyin = "Yùdào shīmián wèntí shí yào nàixīn xúnzhǎo shìhé zìjǐ de fàngsōng fāngfǎ",
        targetTranslation = "Saat mengalami masalah insomnia, carilah dengan sabar cara relaksasi yang cocok untuk diri sendiri.",
        options = listOf(
            "Saat mengalami masalah insomnia, carilah dengan sabar cara relaksasi yang cocok untuk diri sendiri.",
            "Saat berkunjung ke kota baru, cobalah mencicipi kuliner khas lokal di pasar malam.",
            "Saat cuaca panas terik, kenakan pakaian berbahan katun yang ringan dan menyerap keringat.",
            "Saat naik kendaraan umum, dahulukan penumpang lanjut usia dan ibu hamil untuk duduk."
        ),
        correctAnswer = "Saat mengalami masalah insomnia, carilah dengan sabar cara relaksasi yang cocok untuk diri sendiri.",
        audioToSpeak = "遇到失眠问题时要耐心寻找适合自己的放松方法。"
    ),

    Exercise(
        id = "u135_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 详实 的 实验 数据 为 我们 的 结论 提供 了 有力 支撑",
        targetPinyin = "Zhèxiē xiángshí de shíyàn shùjù wèi wǒmen de jiélùn tígōng le yǒulì zhīchēng",
        targetTranslation = "Data eksperimen yang rinci ini memberikan dukungan kuat bagi kesimpulan kami.",
        options = listOf(
            "Data eksperimen yang rinci ini memberikan dukungan kuat bagi kesimpulan kami.",
            "Koleksi buku cerita anak ini ditata rapi di sudut baca dekat jendela besar.",
            "Tanaman hias di teras rumah ini tumbuh subur karena mendapat sinar matahari pagi.",
            "Jadwal bus antarkota ini diperbarui setiap bulan demi kenyamanan penumpang."
        ),
        correctAnswer = "Data eksperimen yang rinci ini memberikan dukungan kuat bagi kesimpulan kami.",
        audioToSpeak = "这些详实的实验数据为我们的结论提供了有力支撑。"
    ),

    Exercise(
        id = "u135_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 迈着 稳健 有力 的 步伐 充满 自信 地 走上 演讲台",
        targetPinyin = "Tā màizhe wěnjiàn yǒulì de bùfá chōngmǎn zìxìn de zǒushàng yǎnjiǎngtái",
        targetTranslation = "Ia melangkah mantap dan bertenaga menuju podium dengan penuh percaya diri.",
        sentenceWithBlank = "Ia melangkah mantap dan ________ menuju podium dengan penuh percaya diri.",
        options = listOf("bertenaga", "misterius", "insomnia", "spesifik"),
        correctAnswer = "bertenaga",
        audioToSpeak = "他迈着稳健有力的步伐充满自信地走上演讲台。"
    ),

    Exercise(
        id = "u135_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka sedang mencari solusi terbaik untuk menyelesaikan masalah itu.",
        targetHanzi = "他们 正在 寻找 解决 问题 的 办法",
        targetPinyin = "Tāmen zhèngzài xúnzhǎo jiějué wèntí de bànfǎ",
        wordChips = listOf("他们:Tāmen", "正在:zhèngzài", "寻找:xúnzhǎo", "解决:jiějué", "问题:wèntí", "的:de", "办法:bànfǎ"),
        correctAnswer = "他们,正在,寻找,解决,问题,的,办法",
        illustrationRes = 0,
        audioToSpeak = "他们正在寻找解决问题的办法。"
    ),

    Exercise(
        id = "u135_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Detak jantungnya terasa sangat kuat dan teratur setelah rutin berolahraga.",
        targetHanzi = "坚持 锻炼 后 他 的 心跳 稳健 有力",
        targetPinyin = "Jiānchí duànliàn hòu tā de xīntiào wěnjiàn yǒulì",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "后:hòu", "他:tā", "的:de", "心跳:xīntiào", "稳健:wěnjiàn", "有力:yǒulì"),
        correctAnswer = "坚持,锻炼,后,他,的,心跳,稳健,有力",
        audioToSpeak = "坚持锻炼后他的心跳稳健有力。"
    )
)

val bab135Stage5Part2Exercises = listOf(
    Exercise(
        id = "u135_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        targetTranslation = "terletak pada",
        correctAnswer = "terletak pada",
        audioToSpeak = "在于",
        pictureOptions = listOf(
            PictureOption("u135_s5_p2_q1_o_1", "terletak pada", "", R.drawable.art_pos_in, true),
            PictureOption("u135_s5_p2_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s5_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u135_s5_p2_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u135_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至",
        targetPinyin = "zhì",
        targetTranslation = "hingga / sampai",
        correctAnswer = "hingga / sampai",
        audioToSpeak = "至",
        pictureOptions = listOf(
            PictureOption("u135_s5_p2_q2_o_1", "hingga / sampai", "", R.drawable.art_time_clock, true),
            PictureOption("u135_s5_p2_q2_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s5_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s5_p2_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u135_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s5_p2_q3_1", "在于", "zàiyú", "terletak pada"),
            MatchPairItem("u135_s5_p2_q3_2", "至", "zhì", "hingga / sampai"),
            MatchPairItem("u135_s5_p2_q3_3", "关键", "guānjiàn", "kunci"),
            MatchPairItem("u135_s5_p2_q3_4", "运动", "yùndòng", "olahraga")
        )
    ),

    Exercise(
        id = "u135_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terletak pada",
        sentenceWithBlank = "在于 (________)",
        targetHanzi = "在于",
        targetPinyin = "zàiyú",
        correctAnswer = "zaiyu",
        keyboardKeys = listOf("z", "a", "i", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "在于"
    ),

    Exercise(
        id = "u135_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga / sampai",
        sentenceWithBlank = "至 (________)",
        targetHanzi = "至",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "至"
    ),

    Exercise(
        id = "u135_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生命 在于 运动 保持 规律 锻炼 才 能 拥有 好 身体",
        targetPinyin = "Shēngmìng zàiyú yùndòng bǎochí guīlǜ duànliàn cái néng yōngyǒu hǎo shēntǐ",
        targetTranslation = "Kehidupan terletak pada gerak; menjaga olahraga teratur barulah bisa memiliki tubuh yang sehat.",
        options = listOf(
            "Kehidupan terletak pada gerak; menjaga olahraga teratur barulah bisa memiliki tubuh yang sehat.",
            "Perpustakaan buka sejak pagi; pengunjung bisa meminjam hingga lima buku sekaligus.",
            "Hujan turun sejak sore; jalanan di sekitar stasiun menjadi sedikit macet.",
            "Kedai kopi itu sangat nyaman; banyak mahasiswa datang mengerjakan tugas di sana."
        ),
        correctAnswer = "Kehidupan terletak pada gerak; menjaga olahraga teratur barulah bisa memiliki tubuh yang sehat.",
        audioToSpeak = "生命在于运动保持规律锻炼才能拥有好身体。"
    ),

    Exercise(
        id = "u135_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "本 健身房 周一 至 周日 早 六 点 到 晚 十 点 正常 营业",
        targetPinyin = "Běn jiànshēnfáng zhōuyī zhì zhōurì zǎo liù diǎn dào wǎn shí diǎn zhèngcháng yíngyè",
        targetTranslation = "Pusat kebugaran ini buka normal hari Senin hingga Minggu pukul enam pagi sampai sepuluh malam.",
        options = listOf(
            "Pusat kebugaran ini buka normal hari Senin hingga Minggu pukul enam pagi sampai sepuluh malam.",
            "Pasar bunga ini menjual aneka tanaman hias segar dengan harga yang sangat ramah.",
            "Pameran lukisan ini menampilkan karya seniman muda dari berbagai kota besar.",
            "Kereta cepat ini berhenti di tiga stasiun utama sebelum tiba di tujuan akhir."
        ),
        correctAnswer = "Pusat kebugaran ini buka normal hari Senin hingga Minggu pukul enam pagi sampai sepuluh malam.",
        audioToSpeak = "本健身房周一至周日早六点到晚十点正常营业。"
    ),

    Exercise(
        id = "u135_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "成功 的 关键 不 在于 起点 多 高 而 在于 持之以恒",
        targetPinyin = "Chénggōng de guānjiàn bú zàiyú qǐdiǎn duō gāo ér zàiyú chízhīyǐhéng",
        targetTranslation = "Kunci keberhasilan bukan terletak pada seberapa tinggi titik awal, melainkan pada ketekunan.",
        sentenceWithBlank = "Kunci keberhasilan bukan ________ seberapa tinggi titik awal, melainkan pada ketekunan.",
        options = listOf("terletak pada", "mencari", "memungut", "menyebut"),
        correctAnswer = "terletak pada",
        audioToSpeak = "成功的关键不在于起点多高而在于持之以恒。"
    ),

    Exercise(
        id = "u135_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu hari ini berkisar antara dua puluh hingga dua puluh delapan derajat.",
        targetHanzi = "今天 气温 二十 至 二十八 度",
        targetPinyin = "Jīntiān qìwēn èrshí zhì èrshíbā dù",
        wordChips = listOf("今天:Jīntiān", "气温:qìwēn", "二十:èrshí", "至:zhì", "二十八:èrshíbā", "度:dù"),
        correctAnswer = "今天,气温,二十,至,二十八,度",
        illustrationRes = 0,
        audioToSpeak = "今天气温二十至二十八度。"
    ),

    Exercise(
        id = "u135_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makna beristirahat terletak pada pemulihan tenaga dan kejernihan pikiran.",
        targetHanzi = "休息 的 意义 在于 恢复 精力",
        targetPinyin = "Xiūxi de yìyì zàiyú huīfù jīnglì",
        wordChips = listOf("休息:Xiūxi", "的:de", "意义:yìyì", "在于:zàiyú", "恢复:huīfù", "精力:jīnglì"),
        correctAnswer = "休息,的,意义,在于,恢复,精力",
        audioToSpeak = "休息的意义在于恢复精力。"
    )
)
