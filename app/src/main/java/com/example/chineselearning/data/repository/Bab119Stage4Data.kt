package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 119 (New HSK 5) — Stage 4: 甜品, 西餐, 显得, 饮食
val bab119Stage4Part1Exercises = listOf(
    Exercise(
        id = "u119_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        targetTranslation = "hidangan penutup manis",
        correctAnswer = "hidangan penutup manis",
        audioToSpeak = "甜品",
        pictureOptions = listOf(
            PictureOption("u119_s4_p1_q1_o_1", "hidangan penutup manis", "", R.drawable.art_food_cake, true),
            PictureOption("u119_s4_p1_q1_o_2", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s4_p1_q1_o_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s4_p1_q1_o_4", "air putih", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u119_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西餐",
        targetPinyin = "xīcān",
        targetTranslation = "masakan Barat",
        correctAnswer = "masakan Barat",
        audioToSpeak = "西餐",
        pictureOptions = listOf(
            PictureOption("u119_s4_p1_q2_o_1", "masakan Barat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s4_p1_q2_o_2", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u119_s4_p1_q2_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u119_s4_p1_q2_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u119_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s4_p1_q3_1", "甜品", "tiánpǐn", "hidangan penutup manis"),
            MatchPairItem("u119_s4_p1_q3_2", "西餐", "xīcān", "masakan Barat"),
            MatchPairItem("u119_s4_p1_q3_3", "甜而不腻", "tián'érbúnì", "manis tidak enek"),
            MatchPairItem("u119_s4_p1_q3_4", "礼仪", "lǐyí", "tata krama")
        )
    ),

    Exercise(
        id = "u119_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidangan penutup manis",
        sentenceWithBlank = "甜品 (________)",
        targetHanzi = "甜品",
        targetPinyin = "tiánpǐn",
        correctAnswer = "tianpin",
        keyboardKeys = listOf("t", "i", "a", "n", "p", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "甜品"
    ),

    Exercise(
        id = "u119_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masakan Barat",
        sentenceWithBlank = "西餐 (________)",
        targetHanzi = "西餐",
        targetPinyin = "xīcān",
        correctAnswer = "xican",
        keyboardKeys = listOf("x", "i", "c", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "西餐"
    ),

    Exercise(
        id = "u119_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 甜品 店 的 芒果 布丁 甜而不腻",
        targetPinyin = "Zhè jiā tiánpǐn diàn de mángguǒ bùdīng tián'érbúnì",
        targetTranslation = "Puding mangga di toko hidangan penutup ini manis tanpa membuat enek.",
        options = listOf(
            "Puding mangga di toko hidangan penutup ini manis tanpa membuat enek.",
            "Sup tomat di restoran cepat saji ini hangat dan sangat menyegarkan.",
            "Kopi susu di kafe sudut jalan ini harum dan bertekstur lembut.",
            "Roti keju di toko roti stasiun ini gurih dan baru keluar dari oven."
        ),
        correctAnswer = "Puding mangga di toko hidangan penutup ini manis tanpa membuat enek.",
        audioToSpeak = "这家甜品店的芒果布丁甜而不腻。"
    ),

    Exercise(
        id = "u119_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 我们 决定 去 尝试 一 家 新开 的 意式 西餐",
        targetPinyin = "Jīnwǎn wǒmen juédìng qù chángshì yì jiā xīnkāi de Yìshì xīcān",
        targetTranslation = "Malam ini kami memutuskan mencoba sebuah restoran masakan Barat gaya Italia yang baru buka.",
        options = listOf(
            "Malam ini kami memutuskan mencoba sebuah restoran masakan Barat gaya Italia yang baru buka.",
            "Besok pagi kami berencana mengunjungi kebun raya di pinggiran kota.",
            "Siang ini kami berkumpul di kantin kampus untuk membahas acara lomba.",
            "Sore ini kami mampir ke toko buku untuk mencari kamus bahasa Mandarin."
        ),
        correctAnswer = "Malam ini kami memutuskan mencoba sebuah restoran masakan Barat gaya Italia yang baru buka.",
        audioToSpeak = "今晚我们决定去尝试一家新开的意式西餐。"
    ),

    Exercise(
        id = "u119_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "饭后 来 一 份 水果 甜品 让 心情 格外 愉快",
        targetPinyin = "Fànhòu lái yí fèn shuǐguǒ tiánpǐn ràng xīnqíng géwài yúkuài",
        targetTranslation = "Setelah makan, seporsi hidangan penutup buah membuat suasana hati sangat senang.",
        sentenceWithBlank = "Setelah makan, seporsi ________ buah membuat suasana hati sangat senang.",
        options = listOf("hidangan penutup", "nasi kotak", "bahan pangan", "ketua"),
        correctAnswer = "hidangan penutup",
        audioToSpeak = "饭后来一份水果甜品让心情格外愉快。"
    ),

    Exercise(
        id = "u119_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyantap masakan Barat biasanya digunakan pisau dan garpu.",
        targetHanzi = "吃 西餐 时 通常 用 刀叉",
        targetPinyin = "Chī xīcān shí tōngcháng yòng dāochā",
        wordChips = listOf("吃:Chī", "西餐:xīcān", "时:shí", "通常:tōngcháng", "用:yòng", "刀叉:dāochā"),
        correctAnswer = "吃,西餐,时,通常,用,刀叉",
        illustrationRes = 0,
        audioToSpeak = "吃西餐时通常用刀叉。"
    ),

    Exercise(
        id = "u119_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik paling suka mencicipi aneka hidangan penutup manis.",
        targetHanzi = "妹妹 最 喜欢 吃 水果 甜品",
        targetPinyin = "Mèimei zuì xǐhuan chī shuǐguǒ tiánpǐn",
        wordChips = listOf("妹妹:Mèimei", "最:zuì", "喜欢:xǐhuan", "吃:chī", "水果:shuǐguǒ", "甜品:tiánpǐn"),
        correctAnswer = "妹妹,最,喜欢,吃,水果,甜品",
        audioToSpeak = "妹妹最喜欢吃水果甜品。"
    )
)

val bab119Stage4Part2Exercises = listOf(
    Exercise(
        id = "u119_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显得",
        targetPinyin = "xiǎnde",
        targetTranslation = "tampak / terlihat",
        correctAnswer = "tampak / terlihat",
        audioToSpeak = "显得",
        pictureOptions = listOf(
            PictureOption("u119_s4_p2_q1_o_1", "tampak / terlihat", "", R.drawable.art_etq_bow, true),
            PictureOption("u119_s4_p2_q1_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u119_s4_p2_q1_o_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u119_s4_p2_q1_o_4", "jam dinding", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u119_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮食",
        targetPinyin = "yǐnshí",
        targetTranslation = "pola makan / kuliner",
        correctAnswer = "pola makan / kuliner",
        audioToSpeak = "饮食",
        pictureOptions = listOf(
            PictureOption("u119_s4_p2_q2_o_1", "pola makan / kuliner", "", R.drawable.art_food_bread, true),
            PictureOption("u119_s4_p2_q2_o_2", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u119_s4_p2_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u119_s4_p2_q2_o_4", "pakaian jas", "", R.drawable.art_work_gentleman, false)
        )
    ),

    Exercise(
        id = "u119_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s4_p2_q3_1", "显得", "xiǎnde", "tampak / terlihat"),
            MatchPairItem("u119_s4_p2_q3_2", "饮食", "yǐnshí", "pola makan"),
            MatchPairItem("u119_s4_p2_q3_3", "规律", "guīlǜ", "teratur"),
            MatchPairItem("u119_s4_p2_q3_4", "精神", "jīngshen", "bersemangat")
        )
    ),

    Exercise(
        id = "u119_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampak / terlihat",
        sentenceWithBlank = "显得 (________)",
        targetHanzi = "显得",
        targetPinyin = "xiǎnde",
        correctAnswer = "xiande",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "显得"
    ),

    Exercise(
        id = "u119_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pola makan / kuliner",
        sentenceWithBlank = "饮食 (________)",
        targetHanzi = "饮食",
        targetPinyin = "yǐnshí",
        correctAnswer = "yinshi",
        keyboardKeys = listOf("y", "i", "n", "s", "h", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "饮食"
    ),

    Exercise(
        id = "u119_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "穿 上 这 件 浅色 外套 后 她 显得 格外 有 精神",
        targetPinyin = "Chuān shang zhè jiàn qiǎnsè wàitào hòu tā xiǎnde géwài yǒu jīngshen",
        targetTranslation = "Setelah mengenakan jaket warna cerah ini, ia tampak luar biasa bersemangat.",
        options = listOf(
            "Setelah mengenakan jaket warna cerah ini, ia tampak luar biasa bersemangat.",
            "Setelah menata ulang meja kerja ini, ruang baca terasa jauh lebih luas.",
            "Setelah beristirahat cukup di akhir pekan, tubuh terasa kembali bugar.",
            "Setelah berlatih pengucapan setiap pagi, tutur katanya terdengar makin jelas."
        ),
        correctAnswer = "Setelah mengenakan jaket warna cerah ini, ia tampak luar biasa bersemangat.",
        audioToSpeak = "穿上这件浅色外套后她显得格外有精神。"
    ),

    Exercise(
        id = "u119_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 均衡 饮食 是 预防 疾病 维护 健康 的 基础",
        targetPinyin = "Bǎochí jūnhéng yǐnshí shì yùfáng jíbìng wéihù jiànkāng de jīchǔ",
        targetTranslation = "Menjaga pola makan seimbang adalah dasar mencegah penyakit dan memelihara kesehatan.",
        options = listOf(
            "Menjaga pola makan seimbang adalah dasar mencegah penyakit dan memelihara kesehatan.",
            "Menyusun rencana keuangan bulanan adalah langkah awal menuju kemandirian.",
            "Menghormati pendapat rekan kerja adalah kunci membangun tim yang solid.",
            "Membaca literatur berkualitas adalah cara efektif memperkaya kosakata."
        ),
        correctAnswer = "Menjaga pola makan seimbang adalah dasar mencegah penyakit dan memelihara kesehatan.",
        audioToSpeak = "保持均衡饮食是预防疾病维护健康的基础。"
    ),

    Exercise(
        id = "u119_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "灯光 照耀 下 整 桌 佳肴 显得 更加 诱人",
        targetPinyin = "Dēngguāng zhàoyào xià zhěng zhuō jiāyáo xiǎnde gèngjiā yòurén",
        targetTranslation = "Di bawah sorotan lampu, seluruh meja hidangan tampak semakin menggugah selera.",
        sentenceWithBlank = "Di bawah sorotan lampu, seluruh meja hidangan ________ semakin menggugah selera.",
        options = listOf("tampak", "merebus", "menumis", "menggoreng"),
        correctAnswer = "tampak",
        audioToSpeak = "灯光照耀下整桌佳肴显得更加诱人。"
    ),

    Exercise(
        id = "u119_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Budaya kuliner Tiongkok memiliki sejarah panjang dan beragam.",
        targetHanzi = "中国 的 饮食 文化 非常 丰富",
        targetPinyin = "Zhōngguó de yǐnshí wénhuà fēicháng fēngfù",
        wordChips = listOf("中国:Zhōngguó", "的:de", "饮食:yǐnshí", "文化:wénhuà", "非常:fēicháng", "丰富:fēngfù"),
        correctAnswer = "中国,的,饮食,文化,非常,丰富",
        illustrationRes = 0,
        audioToSpeak = "中国的饮食文化非常丰富。"
    ),

    Exercise(
        id = "u119_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola makan yang teratur membuat tubuh tetap sehat dan bugar.",
        targetHanzi = "规律 的 饮食 让 身体 健康",
        targetPinyin = "Guīlǜ de yǐnshí ràng shēntǐ jiànkāng",
        wordChips = listOf("规律:Guīlǜ", "的:de", "饮食:yǐnshí", "让:ràng", "身体:shēntǐ", "健康:jiànkāng"),
        correctAnswer = "规律,的,饮食,让,身体,健康",
        audioToSpeak = "规律的饮食让身体健康。"
    )
)
