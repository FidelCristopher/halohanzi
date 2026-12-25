package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 122 (New HSK 5) — Stage 4: 物品, 消费, 消费者, 用品
val bab122Stage4Part1Exercises = listOf(
    Exercise(
        id = "u122_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        targetTranslation = "barang / benda",
        correctAnswer = "barang / benda",
        audioToSpeak = "物品",
        pictureOptions = listOf(
            PictureOption("u122_s4_p1_q1_o_1", "barang / benda", "", R.drawable.art_cloth_bag, true),
            PictureOption("u122_s4_p1_q1_o_2", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u122_s4_p1_q1_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u122_s4_p1_q1_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u122_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费",
        targetPinyin = "xiāofèi",
        targetTranslation = "konsumsi / berbelanja",
        correctAnswer = "konsumsi / berbelanja",
        audioToSpeak = "消费",
        pictureOptions = listOf(
            PictureOption("u122_s4_p1_q2_o_1", "konsumsi / berbelanja", "", R.drawable.art_shop_mall, true),
            PictureOption("u122_s4_p1_q2_o_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u122_s4_p1_q2_o_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u122_s4_p1_q2_o_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u122_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s4_p1_q3_1", "物品", "wùpǐn", "barang / benda"),
            MatchPairItem("u122_s4_p1_q3_2", "消费", "xiāofèi", "konsumsi / belanja"),
            MatchPairItem("u122_s4_p1_q3_3", "贵重", "guìzhòng", "berharga / bernilai"),
            MatchPairItem("u122_s4_p1_q3_4", "理性", "lǐxìng", "rasional / bijak")
        )
    ),

    Exercise(
        id = "u122_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barang / benda",
        sentenceWithBlank = "物品 (________)",
        targetHanzi = "物品",
        targetPinyin = "wùpǐn",
        correctAnswer = "wupin",
        keyboardKeys = listOf("w", "u", "p", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "物品"
    ),

    Exercise(
        id = "u122_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsumsi / berbelanja",
        sentenceWithBlank = "消费 (________)",
        targetHanzi = "消费",
        targetPinyin = "xiāofèi",
        correctAnswer = "xiaofei",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "消费"
    ),

    Exercise(
        id = "u122_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外出 旅游 时 请 随身 保管 好 贵重 物品",
        targetPinyin = "Wàichū lǚyóu shí qǐng suíshēn bǎoguǎn hǎo guìzhòng wùpǐn",
        targetTranslation = "Saat bepergian wisata, harap simpan baik-baik barang berharga yang dibawa.",
        options = listOf(
            "Saat bepergian wisata, harap simpan baik-baik barang berharga yang dibawa.",
            "Saat berada di perpustakaan, harap kembalikan buku tepat pada tempatnya.",
            "Saat berkendara di malam hari, harap jaga jarak aman dengan kendaraan depan.",
            "Saat berbelanja di pasar, harap bawa kantong kain ramah lingkungan sendiri."
        ),
        correctAnswer = "Saat bepergian wisata, harap simpan baik-baik barang berharga yang dibawa.",
        audioToSpeak = "外出旅游时请随身保管好贵重物品。"
    ),

    Exercise(
        id = "u122_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 越来越 倡导 绿色 环保 的 理性 消费 观",
        targetPinyin = "Niánqīngrén yuèláiyuè chàngdǎo lǜsè huánbǎo de lǐxìng xiāofèi guān",
        targetTranslation = "Generasi muda semakin menggaungkan pola konsumsi rasional yang ramah lingkungan.",
        options = listOf(
            "Generasi muda semakin menggaungkan pola konsumsi rasional yang ramah lingkungan.",
            "Warga kota semakin gemar memanfaatkan jalur sepeda di pagi akhir pekan.",
            "Para pelajar semakin aktif mengikuti program pertukaran budaya internasional.",
            "Banyak keluarga semakin rutin menanam sayuran hidroponik di halaman rumah."
        ),
        correctAnswer = "Generasi muda semakin menggaungkan pola konsumsi rasional yang ramah lingkungan.",
        audioToSpeak = "年轻人越来越倡导绿色环保的理性消费观。"
    ),

    Exercise(
        id = "u122_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下车 前 请 仔细 检查 不要 遗落 随身 物品",
        targetPinyin = "Xiàchē qián qǐng zǐxì jiǎnchá búyào yíluò suíshēn wùpǐn",
        targetTranslation = "Sebelum turun dari kendaraan, harap periksa teliti agar tidak tertinggal barang bawaan.",
        sentenceWithBlank = "Sebelum turun dari kendaraan, harap periksa teliti agar tidak tertinggal ________ bawaan.",
        options = listOf("barang", "diskon", "provinsi", "ongkos"),
        correctAnswer = "barang",
        audioToSpeak = "下车前请仔细检查不要遗落随身物品。"
    ),

    Exercise(
        id = "u122_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu berbelanja secara bijak sesuai kebutuhan sehari-hari.",
        targetHanzi = "我们 应该 学会 理性 消费",
        targetPinyin = "Wǒmen yīnggāi xuéhuì lǐxìng xiāofèi",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "学会:xuéhuì", "理性:lǐxìng", "消费:xiāofèi"),
        correctAnswer = "我们,应该,学会,理性,消费",
        illustrationRes = 0,
        audioToSpeak = "我们应该学会理性消费。"
    ),

    Exercise(
        id = "u122_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua barang pribadi sudah tersusun rapi di dalam koper.",
        targetHanzi = "随身 物品 都 放 进 提包 了",
        targetPinyin = "Suíshēn wùpǐn dōu fàng jìn tíbāo le",
        wordChips = listOf("随身:Suíshēn", "物品:wùpǐn", "都:dōu", "放:fàng", "进:jìn", "提包:tíbāo", "了:le"),
        correctAnswer = "随身,物品,都,放,进,提包,了",
        audioToSpeak = "随身物品都放进提包了。"
    )
)

val bab122Stage4Part2Exercises = listOf(
    Exercise(
        id = "u122_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        targetTranslation = "konsumen",
        correctAnswer = "konsumen",
        audioToSpeak = "消费者",
        pictureOptions = listOf(
            PictureOption("u122_s4_p2_q1_o_1", "konsumen", "", R.drawable.art_person_single, true),
            PictureOption("u122_s4_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u122_s4_p2_q1_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u122_s4_p2_q1_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u122_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用品",
        targetPinyin = "yòngpǐn",
        targetTranslation = "perlengkapan / barang",
        correctAnswer = "perlengkapan / barang",
        audioToSpeak = "用品",
        pictureOptions = listOf(
            PictureOption("u122_s4_p2_q2_o_1", "perlengkapan / barang", "", R.drawable.art_clean_bath, true),
            PictureOption("u122_s4_p2_q2_o_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u122_s4_p2_q2_o_3", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u122_s4_p2_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u122_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s4_p2_q3_1", "消费者", "xiāofèizhě", "konsumen"),
            MatchPairItem("u122_s4_p2_q3_2", "用品", "yòngpǐn", "perlengkapan"),
            MatchPairItem("u122_s4_p2_q3_3", "权益", "quányì", "hak & kepentingan"),
            MatchPairItem("u122_s4_p2_q3_4", "办公", "bàngōng", "perkantoran")
        )
    ),

    Exercise(
        id = "u122_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsumen",
        sentenceWithBlank = "消费者 (________)",
        targetHanzi = "消费者",
        targetPinyin = "xiāofèizhě",
        correctAnswer = "xiaofeizhe",
        keyboardKeys = listOf("x", "i", "a", "o", "f", "e", "z", "h", "u", "b", "d", "g"),
        audioToSpeak = "消费者"
    ),

    Exercise(
        id = "u122_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perlengkapan / barang",
        sentenceWithBlank = "用品 (________)",
        targetHanzi = "用品",
        targetPinyin = "yòngpǐn",
        correctAnswer = "yongpin",
        keyboardKeys = listOf("y", "o", "n", "g", "p", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "用品"
    ),

    Exercise(
        id = "u122_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "品牌 只有 坚持 高品质 才能 赢得 消费者 的 长期 信赖",
        targetPinyin = "Pǐnpái zhǐyǒu jiānchí gāopǐnzhì cáinéng yíngdé xiāofèizhě de chángqī xìnlài",
        targetTranslation = "Merek hanya dapat meraih kepercayaan jangka panjang konsumen jika menjaga kualitas tinggi.",
        options = listOf(
            "Merek hanya dapat meraih kepercayaan jangka panjang konsumen jika menjaga kualitas tinggi.",
            "Pelajar hanya dapat menguasai intonasi Mandarin jika rajin berlatih mendengarkan.",
            "Atlet hanya dapat menjaga performa puncak jika disiplin tidur dan berlatih.",
            "Tim proyek hanya dapat selesai tepat waktu jika komunikasi antar anggota lancar."
        ),
        correctAnswer = "Merek hanya dapat meraih kepercayaan jangka panjang konsumen jika menjaga kualitas tinggi.",
        audioToSpeak = "品牌只有坚持高品质才能赢得消费者的长期信赖。"
    ),

    Exercise(
        id = "u122_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 行政部 每 月 会 统一 采购 办公 用品",
        targetPinyin = "Gōngsī xíngzhèngbù měi yuè huì tǒngyī cǎigòu bàngōng yòngpǐn",
        targetTranslation = "Bagian administrasi perusahaan setiap bulan membeli perlengkapan kantor secara serentak.",
        options = listOf(
            "Bagian administrasi perusahaan setiap bulan membeli perlengkapan kantor secara serentak.",
            "Panitia acara budaya setiap tahun mengundang seniman dari berbagai daerah.",
            "Pengelola taman kota setiap pekan memangkas tanaman hias di tepi jalan.",
            "Tim dapur restoran setiap pagi memeriksa kesegaran bahan masakan lokal."
        ),
        correctAnswer = "Bagian administrasi perusahaan setiap bulan membeli perlengkapan kantor secara serentak.",
        audioToSpeak = "公司行政部每月会统一采购办公用品。"
    ),

    Exercise(
        id = "u122_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "法律 明确 保护 每 位 消费者 的 合法 权益",
        targetPinyin = "Fǎlǜ míngquè bǎohù měi wèi xiāofèizhě de héfǎ quányì",
        targetTranslation = "Hukum secara tegas melindungi hak sah setiap konsumen.",
        sentenceWithBlank = "Hukum secara tegas melindungi hak sah setiap ________.",
        options = listOf("konsumen", "jam beker", "provinsi", "diskon"),
        correctAnswer = "konsumen",
        audioToSpeak = "法律明确保护每位消费者的合法权益。"
    ),

    Exercise(
        id = "u122_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko olahraga ini menyediakan berbagai perlengkapan kebugaran lengkap.",
        targetHanzi = "这里 出售 各类 体育 用品",
        targetPinyin = "Zhèlǐ chūshòu gèlèi tǐyù yòngpǐn",
        wordChips = listOf("这里:Zhèlǐ", "出售:chūshòu", "各类:gèlèi", "体育:tǐyù", "用品:yòngpǐn"),
        correctAnswer = "这里,出售,各类,体育,用品",
        illustrationRes = 0,
        audioToSpeak = "这里出售各类体育用品。"
    ),

    Exercise(
        id = "u122_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Produk ramah lingkungan ini sangat disukai para konsumen muda.",
        targetHanzi = "这款 产品 深受 消费者 欢迎",
        targetPinyin = "Zhèkuǎn chǎnpǐn shēnshòu xiāofèizhě huānyíng",
        wordChips = listOf("这款:Zhèkuǎn", "产品:chǎnpǐn", "深受:shēnshòu", "消费者:xiāofèizhě", "欢迎:huānyíng"),
        correctAnswer = "这款,产品,深受,消费者,欢迎",
        audioToSpeak = "这款产品深受消费者欢迎。"
    )
)
