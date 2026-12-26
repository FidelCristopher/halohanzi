package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage5Part1Exercises = listOf(
    Exercise(
        id = "u168_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权",
        targetPinyin = "quán",
        targetTranslation = "wewenang / kekuasaan",
        correctAnswer = "wewenang / kekuasaan",
        audioToSpeak = "权",
        pictureOptions = listOf(
            PictureOption("u168_s5_p1_opt1_1", "wewenang / kekuasaan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u168_s5_p1_opt1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u168_s5_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u168_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u168_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权利",
        targetPinyin = "quánlì",
        targetTranslation = "hak",
        correctAnswer = "hak",
        audioToSpeak = "权利",
        pictureOptions = listOf(
            PictureOption("u168_s5_p1_opt2_1", "hak", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s5_p1_opt2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u168_s5_p1_opt2_3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u168_s5_p1_opt2_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u168_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s5_p1_m3_1", "权", "quán", "wewenang / kekuasaan"),
            MatchPairItem("u168_s5_p1_m3_2", "权利", "quánlì", "hak"),
            MatchPairItem("u168_s5_p1_m3_3", "违法", "wéifǎ", "melanggar hukum"),
            MatchPairItem("u168_s5_p1_m3_4", "正如", "zhèngrú", "sebagaimana / persis")
        )
    ),

    Exercise(
        id = "u168_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wewenang / kekuasaan",
        sentenceWithBlank = "权 (________)",
        targetHanzi = "权",
        targetPinyin = "quán",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "w", "e", "f", "z", "h", "r"),
        audioToSpeak = "权"
    ),

    Exercise(
        id = "u168_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hak",
        sentenceWithBlank = "权利 (________)",
        targetHanzi = "权利",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "w", "e", "f", "z", "h", "r"),
        audioToSpeak = "权利"
    ),

    Exercise(
        id = "u168_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 人 都 无 权 随意 侵犯 他人 的 隐私 。",
        targetPinyin = "Rènhé rén dōu wú quán suíyì qīnfàn tārén de yǐnsī .",
        targetTranslation = "Tidak seorang pun berwenang melanggar privasi orang lain sembarangan.",
        correctAnswer = "Tidak seorang pun berwenang melanggar privasi orang lain sembarangan.",
        audioToSpeak = "任何人都无权随意侵犯他人的隐私。",
        options = listOf(
            "Tidak seorang pun berwenang melanggar privasi orang lain sembarangan.",
            "Hak dan kewajiban warga negara diatur secara jelas dalam undang-undang.",
            "Tindakan memalsukan dokumen resmi adalah perbuatan melanggar hukum.",
            "Sebagaimana yang ia katakan, kerja keras membuahkan hasil."
        )
    ),

    Exercise(
        id = "u168_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 在 享受 权利 的 同时 ， 也 要 履行 义务 。",
        targetPinyin = "Wǒmen zài xiǎngshòu quánlì de tóngshí , yě yào lǚxíng yìwù .",
        targetTranslation = "Di saat menikmati hak, kita juga harus menjalankan kewajiban.",
        correctAnswer = "Di saat menikmati hak, kita juga harus menjalankan kewajiban.",
        illustrationRes = 0,
        audioToSpeak = "我们在享受权利的同时，也要履行义务。",
        options = listOf(
            "Di saat menikmati hak, kita juga harus menjalankan kewajiban.",
            "Wewenang untuk mengambil keputusan itu berada di tangan dewan.",
            "Semua tindakan melanggar hukum akan diproses secara tegas.",
            "Sebagaimana dijelaskan sebelumnya, rapat dimulai pukul sepuluh."
        )
    ),

    Exercise(
        id = "u168_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konsumen berhak mengetahui informasi komposisi produk secara jujur.",
        targetHanzi = "消费者 有 权 了解 商品 的 真实 成分 信息 。",
        targetPinyin = "Xiāofèizhě yǒu quán liǎojiě shāngpǐn de zhēnshí chéngfèn xìnxī .",
        wordChips = listOf("消费者:Xiāofèizhě", "有:yǒu", "权:quán", "了解:liǎojiě", "商品:shāngpǐn", "的:de", "真实:zhēnshí", "成分:chéngfèn", "信息:xìnxī", "。:."),
        correctAnswer = "消费者,有,权,了解,商品,的,真实,成分,信息,。",
        illustrationRes = 0,
        audioToSpeak = "消费者有权了解商品的真实成分信息。"
    ),

    Exercise(
        id = "u168_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konstitusi menjamin hak dasar setiap warga negara secara setara.",
        targetHanzi = "宪法 平等 地 保障 每 位 公民 的 基本 权利 。",
        targetPinyin = "Xiànfǎ píngděng de bǎozhàng měi wèi gōngmín de jīběn quánlì .",
        wordChips = listOf("宪法:Xiànfǎ", "平等:píngděng", "地:de", "保障:bǎozhàng", "每:měi", "位:wèi", "公民:gōngmín", "的:de", "基本:jīběn", "权利:quánlì", "。:."),
        correctAnswer = "宪法,平等,地,保障,每,位,公民,的,基本,权利,。",
        audioToSpeak = "宪法平等地保障每位公民的基本权利。"
    ),

    Exercise(
        id = "u168_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pekerja memiliki hak untuk beristirahat dan menerima upah yang layak.",
        targetHanzi = "劳动者 拥有 休息 和 获得 合理 报酬 的 权利 。",
        targetPinyin = "Láodòngzhě yōngyǒu xiūxi hé huòdé hélǐ bàochou de quánlì .",
        wordChips = listOf("劳动者:Láodòngzhě", "拥有:yōngyǒu", "休息:xiūxi", "和:hé", "获得:huòdé", "合理:hélǐ", "报酬:bàochou", "的:de", "权利:quánlì", "。:."),
        correctAnswer = "劳动者,拥有,休息,和,获得,合理,报酬,的,权利,。",
        audioToSpeak = "劳动者拥有休息和获得合理报酬的权利。"
    )
)

val bab168Stage5Part2Exercises = listOf(
    Exercise(
        id = "u168_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        targetTranslation = "melanggar hukum",
        correctAnswer = "melanggar hukum",
        audioToSpeak = "违法",
        pictureOptions = listOf(
            PictureOption("u168_s5_p2_opt1_1", "melanggar hukum", "", R.drawable.art_mod_wrong, true),
            PictureOption("u168_s5_p2_opt1_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u168_s5_p2_opt1_3", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u168_s5_p2_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u168_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正如",
        targetPinyin = "zhèngrú",
        targetTranslation = "sebagaimana / persis",
        correctAnswer = "sebagaimana / persis",
        audioToSpeak = "正如",
        pictureOptions = listOf(
            PictureOption("u168_s5_p2_opt2_1", "sebagaimana / persis", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u168_s5_p2_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u168_s5_p2_opt2_3", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u168_s5_p2_opt2_4", "cuaca dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u168_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s5_p2_m3_1", "违法", "wéifǎ", "melanggar hukum"),
            MatchPairItem("u168_s5_p2_m3_2", "正如", "zhèngrú", "sebagaimana / persis"),
            MatchPairItem("u168_s5_p2_m3_3", "权", "quán", "wewenang / kekuasaan"),
            MatchPairItem("u168_s5_p2_m3_4", "权利", "quánlì", "hak")
        )
    ),

    Exercise(
        id = "u168_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanggar hukum",
        sentenceWithBlank = "违法 (________)",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        correctAnswer = "weifa",
        keyboardKeys = listOf("w", "e", "i", "f", "a", "z", "h", "n", "g", "r", "u", "q"),
        audioToSpeak = "违法"
    ),

    Exercise(
        id = "u168_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagaimana / persis",
        sentenceWithBlank = "正如 (________)",
        targetHanzi = "正如",
        targetPinyin = "zhèngrú",
        correctAnswer = "zhengru",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "r", "u", "w", "i", "f", "a", "q"),
        audioToSpeak = "正如"
    ),

    Exercise(
        id = "u168_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 违法 行为 都 必将 受到 法律 的 严惩 。",
        targetPinyin = "Rènhé wéifǎ xíngwéi dōu bìjiāng shòudào fǎlǜ de yánchéng .",
        targetTranslation = "Setiap tindakan melanggar hukum pasti akan menerima hukuman tegas dari undang-undang.",
        correctAnswer = "Setiap tindakan melanggar hukum pasti akan menerima hukuman tegas dari undang-undang.",
        audioToSpeak = "任何违法行为都必将受到法律的严惩。",
        options = listOf(
            "Setiap tindakan melanggar hukum pasti akan menerima hukuman tegas dari undang-undang.",
            "Sebagaimana prediksi para ahli, kualitas udara membaik tahun ini.",
            "Setiap siswa berhak menggunakan fasilitas perpustakaan kampus.",
            "Hakim memiliki wewenang memimpin jalannya persidangan."
        )
    ),

    Exercise(
        id = "u168_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "正如 大家 所 料 ， 这 项 新 政策 很快 见效 了 。",
        targetPinyin = "Zhèngrú dàjiā suǒ liào , zhè xiàng xīn zhèngcè hěnkuài jiànxiào le .",
        targetTranslation = "Sebagaimana diperkirakan semua orang, kebijakan baru ini segera membuahkan hasil.",
        correctAnswer = "Sebagaimana diperkirakan semua orang, kebijakan baru ini segera membuahkan hasil.",
        illustrationRes = 0,
        audioToSpeak = "正如大家所料，这项新政策很快见效了。",
        options = listOf(
            "Sebagaimana diperkirakan semua orang, kebijakan baru ini segera membuahkan hasil.",
            "Membuang limbah industri ke sungai adalah perbuatan melanggar hukum.",
            "Kita harus menghormati hak setiap individu di masyarakat.",
            "Pengadilan membatalkan keputusan yang melampaui wewenang."
        )
    ),

    Exercise(
        id = "u168_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyebarkan informasi palsu di internet juga merupakan tindakan melanggar hukum.",
        targetHanzi = "在 网络 上 散布 谣言 同样 属于 违法 行为 。",
        targetPinyin = "Zài wǎngluò shàng sànbù yáoyán tóngyàng shǔyú wéifǎ xíngwéi .",
        wordChips = listOf("在:Zài", "网络:wǎngluò", "上:shàng", "散布:sànbù", "谣言:yáoyán", "同样:tóngyàng", "属于:shǔyú", "违法:wéifǎ", "行为:xíngwéi", "。:."),
        correctAnswer = "在,网络,上,散布,谣言,同样,属于,违法,行为,。",
        illustrationRes = 0,
        audioToSpeak = "在网络上散布谣言同样属于违法行为。"
    ),

    Exercise(
        id = "u168_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagaimana pepatah mengatakan, ketulusan adalah jembatan terbaik menuju kepercayaan.",
        targetHanzi = "正如 古话 所 说 ， 诚信 是 信任 的 桥梁 。",
        targetPinyin = "Zhèngrú gǔhuà suǒ shuō , chéngxìn shì xìnrèn de qiáoliáng .",
        wordChips = listOf("正如:Zhèngrú", "古话:gǔhuà", "所:suǒ", "说:shuō", "，:,", "诚信:chéngxìn", "是:shì", "信任:xìnrèn", "的:de", "桥梁:qiáoliáng", "。:."),
        correctAnswer = "正如,古话,所,说,，,诚信,是,信任,的,桥梁,。",
        audioToSpeak = "正如古话所说，诚信是信任的桥梁。"
    ),

    Exercise(
        id = "u168_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjauhi perbuatan melanggar hukum dan melindungi hak bersama adalah tanggung jawab kita.",
        targetHanzi = "远离 违法 行为 、 维护 共同 权利 是 我们 的 责任 。",
        targetPinyin = "Yuǎnlí wéifǎ xíngwéi 、 wéihù gòngtóng quánlì shì wǒmen de zérèn .",
        wordChips = listOf("远离:Yuǎnlí", "违法:wéifǎ", "行为:xíngwéi", "、:、", "维护:wéihù", "共同:gòngtóng", "权利:quánlì", "是:shì", "我们:wǒmen", "的:de", "责任:zérèn", "。:."),
        correctAnswer = "远离,违法,行为,、,维护,共同,权利,是,我们,的,责任,。",
        audioToSpeak = "远离违法行为、维护共同权利是我们的责任。"
    )
)
