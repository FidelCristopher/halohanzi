package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 120 (New HSK 5) — Stage 5: 拖鞋, 显示, 橡皮, 形容
val bab120Stage5Part1Exercises = listOf(
    Exercise(
        id = "u120_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖鞋",
        targetPinyin = "tuōxié",
        targetTranslation = "sandal rumah",
        correctAnswer = "sandal rumah",
        audioToSpeak = "拖鞋",
        pictureOptions = listOf(
            PictureOption("u120_s5_p1_q1_o_1", "sandal rumah", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u120_s5_p1_q1_o_2", "baju kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s5_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s5_p1_q1_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u120_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        targetTranslation = "menampilkan / menunjukkan",
        correctAnswer = "menampilkan / menunjukkan",
        audioToSpeak = "显示",
        pictureOptions = listOf(
            PictureOption("u120_s5_p1_q2_o_1", "menampilkan / menunjukkan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u120_s5_p1_q2_o_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u120_s5_p1_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s5_p1_q2_o_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u120_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s5_p1_q3_1", "拖鞋", "tuōxié", "sandal rumah"),
            MatchPairItem("u120_s5_p1_q3_2", "显示", "xiǎnshì", "menampilkan"),
            MatchPairItem("u120_s5_p1_q3_3", "进门", "jìnmén", "masuk pintu"),
            MatchPairItem("u120_s5_p1_q3_4", "屏幕", "píngmù", "layar")
        )
    ),

    Exercise(
        id = "u120_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sandal rumah",
        sentenceWithBlank = "拖鞋 (________)",
        targetHanzi = "拖鞋",
        targetPinyin = "tuōxié",
        correctAnswer = "tuoxie",
        keyboardKeys = listOf("t", "u", "o", "x", "i", "e", "a", "b", "d", "g", "h", "j"),
        audioToSpeak = "拖鞋"
    ),

    Exercise(
        id = "u120_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / menunjukkan",
        sentenceWithBlank = "显示 (________)",
        targetHanzi = "显示",
        targetPinyin = "xiǎnshì",
        correctAnswer = "xianshi",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "显示"
    ),

    Exercise(
        id = "u120_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进门 后 请 先 换 上 门口 准备 好 的 拖鞋",
        targetPinyin = "Jìnmén hòu qǐng xiān huàn shang ménkǒu zhǔnbèi hǎo de tuōxié",
        targetTranslation = "Setelah masuk pintu, silakan ganti dulu dengan sandal rumah yang sudah disiapkan.",
        options = listOf(
            "Setelah masuk pintu, silakan ganti dulu dengan sandal rumah yang sudah disiapkan.",
            "Setelah selesai makan, silakan letakkan piring kotor di samping wastafel.",
            "Setelah bangun pagi, silakan buka jendela kamar agar udara segar masuk.",
            "Setelah pulang sekolah, silakan cuci tangan dengan sabun sebelum makan."
        ),
        correctAnswer = "Setelah masuk pintu, silakan ganti dulu dengan sandal rumah yang sudah disiapkan.",
        audioToSpeak = "进门后请先换上门口准备好的拖鞋。"
    ),

    Exercise(
        id = "u120_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最新 调查 数据 显示 大家 更 注重 服装 舒适度",
        targetPinyin = "Zuìxīn diàochá shùjù xiǎnshì dàjiā gèng zhùzhòng fúzhuāng shūshìdù",
        targetTranslation = "Data survei terbaru menunjukkan semua orang makin mengutamakan kenyamanan busana.",
        options = listOf(
            "Data survei terbaru menunjukkan semua orang makin mengutamakan kenyamanan busana.",
            "Laporan cuaca pagi ini memperkirakan hujan ringan akan turun sore nanti.",
            "Jadwal kereta hari ini mencantumkan tambahan rute menuju kota wisata.",
            "Pengumuman kampus hari ini mengabarkan pembukaan pendaftaran beasiswa baru."
        ),
        correctAnswer = "Data survei terbaru menunjukkan semua orang makin mengutamakan kenyamanan busana.",
        audioToSpeak = "最新调查数据显示大家更注重服装舒适度。"
    ),

    Exercise(
        id = "u120_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大屏幕 上 清晰 显示 着 下 一 趟 列车 的 时间",
        targetPinyin = "Dàpíngmù shang qīngxī xiǎnshì zhe xià yí tàng lièchē de shíjiān",
        targetTranslation = "Di layar besar ditampilkan dengan jelas jadwal kereta berikutnya.",
        sentenceWithBlank = "Di layar besar ________ dengan jelas jadwal kereta berikutnya.",
        options = listOf("ditampilkan", "dikemas", "ditelepon", "disela"),
        correctAnswer = "ditampilkan",
        audioToSpeak = "大屏幕上清晰显示着下一趟列车的时间。"
    ),

    Exercise(
        id = "u120_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepasang sandal rumah katun ini terasa sangat lembut dan ringan.",
        targetHanzi = "这 双 棉 拖鞋 穿 起来 很 舒服",
        targetPinyin = "Zhè shuāng mián tuōxié chuān qǐlái hěn shūfu",
        wordChips = listOf("这:Zhè", "双:shuāng", "棉:mián", "拖鞋:tuōxié", "穿:chuān", "起来:qǐlái", "很:hěn", "舒服:shūfu"),
        correctAnswer = "这,双,棉,拖鞋,穿,起来,很,舒服",
        illustrationRes = 0,
        audioToSpeak = "这双棉拖鞋穿起来很舒服。"
    ),

    Exercise(
        id = "u120_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layar ponsel menampilkan pesan baru dari teman sekelas.",
        targetHanzi = "手机 屏幕 显示 着 新 消息",
        targetPinyin = "Shǒujī píngmù xiǎnshì zhe xīn xiāoxi",
        wordChips = listOf("手机:Shǒujī", "屏幕:píngmù", "显示:xiǎnshì", "着:zhe", "新:xīn", "消息:xiāoxi"),
        correctAnswer = "手机,屏幕,显示,着,新,消息",
        audioToSpeak = "手机屏幕显示着新消息。"
    )
)

val bab120Stage5Part2Exercises = listOf(
    Exercise(
        id = "u120_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        targetTranslation = "penghapus",
        correctAnswer = "penghapus",
        audioToSpeak = "橡皮",
        pictureOptions = listOf(
            PictureOption("u120_s5_p2_q1_o_1", "penghapus", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u120_s5_p2_q1_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u120_s5_p2_q1_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u120_s5_p2_q1_o_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u120_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形容",
        targetPinyin = "xíngróng",
        targetTranslation = "menggambarkan",
        correctAnswer = "menggambarkan",
        audioToSpeak = "形容",
        pictureOptions = listOf(
            PictureOption("u120_s5_p2_q2_o_1", "menggambarkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u120_s5_p2_q2_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u120_s5_p2_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u120_s5_p2_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u120_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s5_p2_q3_1", "橡皮", "xiàngpí", "penghapus"),
            MatchPairItem("u120_s5_p2_q3_2", "形容", "xíngróng", "menggambarkan"),
            MatchPairItem("u120_s5_p2_q3_3", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u120_s5_p2_q3_4", "语言", "yǔyán", "bahasa")
        )
    ),

    Exercise(
        id = "u120_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penghapus",
        sentenceWithBlank = "橡皮 (________)",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        correctAnswer = "xiangpi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "p", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "橡皮"
    ),

    Exercise(
        id = "u120_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggambarkan",
        sentenceWithBlank = "形容 (________)",
        targetHanzi = "形容",
        targetPinyin = "xíngróng",
        correctAnswer = "xingrong",
        keyboardKeys = listOf("x", "i", "n", "g", "r", "o", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "形容"
    ),

    Exercise(
        id = "u120_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写错 了 没关系 用 橡皮 轻轻 擦掉 就 好",
        targetPinyin = "Xiěcuò le méiguānxi yòng xiàngpí qīngqīng cādiào jiù hǎo",
        targetTranslation = "Salah tulis tidak apa-apa, cukup hapus perlahan dengan penghapus.",
        options = listOf(
            "Salah tulis tidak apa-apa, cukup hapus perlahan dengan penghapus.",
            "Terlambat sedikit tidak apa-apa, kita masih punya waktu sebelum rapat.",
            "Lupa membawa buku tidak apa-apa, kita bisa membaca bersama satu buku.",
            "Cuaca sedikit mendung tidak apa-apa, kita tetap bisa berjalan santai."
        ),
        correctAnswer = "Salah tulis tidak apa-apa, cukup hapus perlahan dengan penghapus.",
        audioToSpeak = "写错了没关系用橡皮轻轻擦掉就好。"
    ),

    Exercise(
        id = "u120_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "日出 时 的 壮丽 景色 简直 难以 用 语言 形容",
        targetPinyin = "Rìchū shí de zhuànglì jǐngsè jiǎnzhí nányǐ yòng yǔyán xíngróng",
        targetTranslation = "Pemandangan megah saat matahari terbit sungguh sulit digambarkan dengan kata-kata.",
        options = listOf(
            "Pemandangan megah saat matahari terbit sungguh sulit digambarkan dengan kata-kata.",
            "Suasana pasar pagi di desa kecil terasa sangat ramah dan bersahaja.",
            "Aroma kopi hangat di kedai tua tercium hingga ke tepi jalan.",
            "Lantunan musik tradisional di panggung terbuka memikat perhatian pengunjung."
        ),
        correctAnswer = "Pemandangan megah saat matahari terbit sungguh sulit digambarkan dengan kata-kata.",
        audioToSpeak = "日出时的壮丽景色简直难以用语言形容。"
    ),

    Exercise(
        id = "u120_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "文具盒 里 装着 铅笔 尺子 和 一 块 白 橡皮",
        targetPinyin = "Wénjùhé lǐ zhuāngzhe qiānbǐ chǐzi hé yí kuài bái xiàngpí",
        targetTranslation = "Di dalam kotak alat tulis berisi pensil, penggaris, dan sebuah penghapus putih.",
        sentenceWithBlank = "Di dalam kotak alat tulis berisi pensil, penggaris, dan sebuah ________ putih.",
        options = listOf("penghapus", "sandal", "sekretaris", "busana"),
        correctAnswer = "penghapus",
        audioToSpeak = "文具盒里装着铅笔尺子和一块白橡皮。"
    ),

    Exercise(
        id = "u120_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bisakah kamu menggambarkan bagaimana suasana kota kelahiranmu?",
        targetHanzi = "你 能 形容 一下 家乡 的 风景 吗",
        targetPinyin = "Nǐ néng xíngróng yíxià jiāxiāng de fēngjǐng ma",
        wordChips = listOf("你:Nǐ", "能:néng", "形容:xíngróng", "一下:yíxià", "家乡:jiāxiāng", "的:de", "风景:fēngjǐng", "吗:ma"),
        correctAnswer = "你,能,形容,一下,家乡,的,风景,吗",
        illustrationRes = 0,
        audioToSpeak = "你能形容一下家乡的风景吗？"
    ),

    Exercise(
        id = "u120_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pinjamkan saya penghapusmu sebentar untuk memperbaiki gambar ini.",
        targetHanzi = "借 我 用 一下 你 的 橡皮",
        targetPinyin = "Jiè wǒ yòng yíxià nǐ de xiàngpí",
        wordChips = listOf("借:Jiè", "我:wǒ", "用:yòng", "一下:yíxià", "你:nǐ", "的:de", "橡皮:xiàngpí"),
        correctAnswer = "借,我,用,一下,你,的,橡皮",
        audioToSpeak = "借我用一下你的橡皮。"
    )
)
