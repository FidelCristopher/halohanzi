package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 143 (New HSK 5) — Stage 3: 地位, 方, 久远, 距
val bab143Stage3Part1Exercises = listOf(
    Exercise(
        id = "u143_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地位",
        targetPinyin = "dìwèi",
        targetTranslation = "kedudukan / status",
        correctAnswer = "kedudukan / status",
        audioToSpeak = "地位",
        pictureOptions = listOf(
            PictureOption("u143_s3_p1_q1_o_1", "kedudukan / status", "", R.drawable.art_eval_trophy, true),
            PictureOption("u143_s3_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s3_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u143_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方",
        targetPinyin = "fāng",
        targetTranslation = "persegi / arah / pihak",
        correctAnswer = "persegi / arah / pihak",
        audioToSpeak = "方",
        pictureOptions = listOf(
            PictureOption("u143_s3_p1_q2_o_1", "persegi / arah / pihak", "", R.drawable.art_pos_right, true),
            PictureOption("u143_s3_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s3_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u143_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s3_p1_q3_1", "地位", "dìwèi", "kedudukan / peran"),
            MatchPairItem("u143_s3_p1_q3_2", "方", "fāng", "persegi / arah"),
            MatchPairItem("u143_s3_p1_q3_3", "重要", "zhòngyào", "penting"),
            MatchPairItem("u143_s3_p1_q3_4", "北方", "běifāng", "utara")
        )
    ),

    Exercise(
        id = "u143_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedudukan / status",
        sentenceWithBlank = "地位 (________)",
        targetHanzi = "地位",
        targetPinyin = "dìwèi",
        correctAnswer = "diwei",
        keyboardKeys = listOf("d", "i", "w", "e", "a", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地位"
    ),

    Exercise(
        id = "u143_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persegi / arah / pihak",
        sentenceWithBlank = "方 (________)",
        targetHanzi = "方",
        targetPinyin = "fāng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "方"
    ),

    Exercise(
        id = "u143_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 历史 名城 在 东西方 文化 交流 中 占 有 重要 地位",
        targetPinyin = "Zhè zuò lìshǐ míngchéng zài dōngxīfāng wénhuà jiāoliú zhōng zhàn yǒu zhòngyào dìwèi",
        targetTranslation = "Kota bersejarah ini menempati kedudukan penting dalam pertukaran budaya timur dan barat.",
        options = listOf(
            "Kota bersejarah ini menempati kedudukan penting dalam pertukaran budaya timur dan barat.",
            "Pasar pagi di dekat sungai ini menjual aneka sayuran segar dan ikan hasil tangkapan.",
            "Taman bermain anak di kompleks ini baru saja dicat ulang agar tampak lebih cerah.",
            "Kedai kopi di lantai dasar ini menyediakan ruang kerja yang tenang bagi pengunjung."
        ),
        correctAnswer = "Kota bersejarah ini menempati kedudukan penting dalam pertukaran budaya timur dan barat.",
        audioToSpeak = "这座历史名城在东西方文化交流中占有重要地位。"
    ),

    Exercise(
        id = "u143_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 正 中间 摆 着 一 张 宽敞 的 方 桌 方便 全家 聚餐",
        targetPinyin = "Kètīng zhèng zhōngjiān bǎi zhe yì zhāng kuānchǎng de fāng zhuō fāngbiàn quánjiā jùcān",
        targetTranslation = "Di tengah ruang tamu diletakkan sebuah meja persegi yang luas agar keluarga nyaman makan bersama.",
        options = listOf(
            "Di tengah ruang tamu diletakkan sebuah meja persegi yang luas agar keluarga nyaman makan bersama.",
            "Di depan gerbang sekolah berdiri sebuah halte bus yang teduh bagi para pelajar.",
            "Di samping jendela kamar diletakkan dua pot bunga melati yang harum sekali.",
            "Di ujung lorong kantor tersedia dispenser air hangat untuk seluruh karyawan."
        ),
        correctAnswer = "Di tengah ruang tamu diletakkan sebuah meja persegi yang luas agar keluarga nyaman makan bersama.",
        audioToSpeak = "客厅正中间摆着一张宽敞的方桌方便全家聚餐。"
    ),

    Exercise(
        id = "u143_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "生态 保护 在 城市 规划 中 的 地位 越来越 重要",
        targetPinyin = "Shēngtài bǎohù zài chéngshì guīhuà zhōng de dìwèi yuèláiyuè zhòngyào",
        targetTranslation = "Kedudukan pelestarian ekologi dalam tata kota semakin lama semakin penting.",
        sentenceWithBlank = "________ pelestarian ekologi dalam tata kota semakin lama semakin penting.",
        options = listOf("Kedudukan", "Permukaan", "Selisih", "Udara"),
        correctAnswer = "Kedudukan",
        audioToSpeak = "生态保护在城市规划中的地位越来越重要。"
    ),

    Exercise(
        id = "u143_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kotak hadiah berbentuk persegi ini dibungkus dengan kertas hijau.",
        targetHanzi = "这 个 方 盒子 用 绿纸 包 得 很 漂亮",
        targetPinyin = "Zhè gè fāng hézi yòng lǜzhǐ bāo de hěn piàoliang",
        wordChips = listOf("这:Zhè", "个:gè", "方:fāng", "盒子:hézi", "用:yòng", "绿纸:lǜzhǐ", "包:bāo", "得:de", "很:hěn", "漂亮:piàoliang"),
        correctAnswer = "这,个,方,盒子,用,绿纸,包,得,很,漂亮",
        illustrationRes = 0,
        audioToSpeak = "这个方盒子用绿纸包得很漂亮。"
    ),

    Exercise(
        id = "u143_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelabuhan ini memiliki kedudukan yang sangat strategis di kawasan selatan.",
        targetHanzi = "这 座 港口 在 南方 地位 非常 重要",
        targetPinyin = "Zhè zuò gǎngkǒu zài nánfāng dìwèi fēicháng zhòngyào",
        wordChips = listOf("这:Zhè", "座:zuò", "港口:gǎngkǒu", "在:zài", "南方:nánfāng", "地位:dìwèi", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "这,座,港口,在,南方,地位,非常,重要",
        audioToSpeak = "这座港口在南方地位非常重要。"
    )
)

val bab143Stage3Part2Exercises = listOf(
    Exercise(
        id = "u143_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久远",
        targetPinyin = "jiǔyuǎn",
        targetTranslation = "sangat lama / kuno / lampau",
        correctAnswer = "sangat lama / kuno / lampau",
        audioToSpeak = "久远",
        pictureOptions = listOf(
            PictureOption("u143_s3_p2_q1_o_1", "sangat lama / kuno / lampau", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u143_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s3_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u143_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距",
        targetPinyin = "jù",
        targetTranslation = "berjarak (dari)",
        correctAnswer = "berjarak (dari)",
        audioToSpeak = "距",
        pictureOptions = listOf(
            PictureOption("u143_s3_p2_q2_o_1", "berjarak (dari)", "", R.drawable.art_trans_go, true),
            PictureOption("u143_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s3_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u143_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s3_p2_q3_1", "久远", "jiǔyuǎn", "sangat lampau / kuno"),
            MatchPairItem("u143_s3_p2_q3_2", "距", "jù", "berjarak dari"),
            MatchPairItem("u143_s3_p2_q3_3", "年代", "niándài", "zaman / era"),
            MatchPairItem("u143_s3_p2_q3_4", "公里", "gōnglǐ", "kilometer")
        )
    ),

    Exercise(
        id = "u143_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat lama / kuno / lampau",
        sentenceWithBlank = "久远 (________)",
        targetHanzi = "久远",
        targetPinyin = "jiǔyuǎn",
        correctAnswer = "jiuyuan",
        keyboardKeys = listOf("j", "i", "u", "y", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "久远"
    ),

    Exercise(
        id = "u143_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjarak (dari)",
        sentenceWithBlank = "距 (________)",
        targetHanzi = "距",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "距"
    ),

    Exercise(
        id = "u143_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古桥 建 于 久远 的 年代 至今 依然 结实 耐用",
        targetPinyin = "Zhè zuò gǔqiáo jiàn yú jiǔyuǎn de niándài zhìjīn yīrán jiēshi nàiyòng",
        targetTranslation = "Jembatan tua ini dibangun pada zaman yang sangat lampau, hingga kini masih kokoh dipakai.",
        options = listOf(
            "Jembatan tua ini dibangun pada zaman yang sangat lampau, hingga kini masih kokoh dipakai.",
            "Gedung baru ini dilengkapi panel surya di atap untuk memasok listrik ruang rapat.",
            "Taman kota ini mengadakan pertunjukan musik akustik gratis setiap malam Minggu.",
            "Toko roti ini menggunakan tepung gandum pilihan untuk membuat roti sarapan pagi."
        ),
        correctAnswer = "Jembatan tua ini dibangun pada zaman yang sangat lampau, hingga kini masih kokoh dipakai.",
        audioToSpeak = "这座古桥建于久远的年代至今依然结实耐用。"
    ),

    Exercise(
        id = "u143_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 住 的 酒店 距 火车站 仅 步行 十 分钟 非常 便利",
        targetPinyin = "Wǒmen zhù de jiǔdiàn jù huǒchēzhàn jǐn bùxíng shí fēnzhōng fēicháng biànlì",
        targetTranslation = "Hotel tempat kami menginap berjarak hanya sepuluh menit jalan kaki dari stasiun kereta, sangat praktis.",
        options = listOf(
            "Hotel tempat kami menginap berjarak hanya sepuluh menit jalan kaki dari stasiun kereta, sangat praktis.",
            "Restoran tempat kami makan malam menyajikan sup hangat dan ikan bakar yang lezat.",
            "Perpustakaan tempat kami belajar menyediakan ruang diskusi tenang di lantai dua.",
            "Taman tempat kami berlari pagi memiliki pepohonan rindang di sepanjang lintasan."
        ),
        correctAnswer = "Hotel tempat kami menginap berjarak hanya sepuluh menit jalan kaki dari stasiun kereta, sangat praktis.",
        audioToSpeak = "我们住的酒店距火车站仅步行十分钟非常便利。"
    ),

    Exercise(
        id = "u143_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 片 自然 保护区 距 市 中心 大约 有 八十 公里",
        targetPinyin = "Zhè piàn zìrán bǎohùqū jù shì zhōngxīn dàyuē yǒu bāshí gōnglǐ",
        targetTranslation = "Kawasan cagar alam ini berjarak sekitar delapan puluh kilometer dari pusat kota.",
        sentenceWithBlank = "Kawasan cagar alam ini ________ sekitar delapan puluh kilometer dari pusat kota.",
        options = listOf("berjarak", "terletak", "menelusuri", "melampaui"),
        correctAnswer = "berjarak",
        audioToSpeak = "这片自然保护区距市中心大约有八十公里。"
    ),

    Exercise(
        id = "u143_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kisah tradisi ini berasal dari masa yang sangat lampau.",
        targetHanzi = "这 个 习俗 的 历史 十分 久远",
        targetPinyin = "Zhè gè xísú de lìshǐ shífēn jiǔyuǎn",
        wordChips = listOf("这:Zhè", "个:gè", "习俗:xísú", "的:de", "历史:lìshǐ", "十分:shífēn", "久远:jiǔyuǎn"),
        correctAnswer = "这,个,习俗,的,历史,十分,久远",
        illustrationRes = 0,
        audioToSpeak = "这个习俗的历史十分久远。"
    ),

    Exercise(
        id = "u143_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bandara baru berjarak sekitar tiga puluh kilometer dari sini.",
        targetHanzi = "新 机场 距 这里 大约 三十 公里",
        targetPinyin = "Xīn jīchǎng jù zhèlǐ dàyuē sānshí gōnglǐ",
        wordChips = listOf("新:Xīn", "机场:jīchǎng", "距:jù", "这里:zhèlǐ", "大约:dàyuē", "三十:sānshí", "公里:gōnglǐ"),
        correctAnswer = "新,机场,距,这里,大约,三十,公里",
        audioToSpeak = "新机场距这里大约三十公里。"
    )
)
