package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 142 (New HSK 5) — Stage 1: 保, 保存, 本质, 出自
val bab142Stage1Part1Exercises = listOf(
    Exercise(
        id = "u142_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保",
        targetPinyin = "bǎo",
        targetTranslation = "menjaga / mempertahankan",
        correctAnswer = "menjaga / mempertahankan",
        audioToSpeak = "保",
        pictureOptions = listOf(
            PictureOption("u142_s1_p1_q1_o_1", "menjaga / mempertahankan", "", R.drawable.art_med_healthy, true),
            PictureOption("u142_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u142_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u142_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        targetTranslation = "menyimpan / melestarikan",
        correctAnswer = "menyimpan / melestarikan",
        audioToSpeak = "保存",
        pictureOptions = listOf(
            PictureOption("u142_s1_p1_q2_o_1", "menyimpan / melestarikan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u142_s1_p1_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u142_s1_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s1_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u142_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s1_p1_q3_1", "保", "bǎo", "menjaga"),
            MatchPairItem("u142_s1_p1_q3_2", "保存", "bǎocún", "menyimpan / melestarikan"),
            MatchPairItem("u142_s1_p1_q3_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u142_s1_p1_q3_4", "完好", "wánhǎo", "utuh / baik")
        )
    ),

    Exercise(
        id = "u142_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / mempertahankan",
        sentenceWithBlank = "保 (________)",
        targetHanzi = "保",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "保"
    ),

    Exercise(
        id = "u142_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan / melestarikan",
        sentenceWithBlank = "保存 (________)",
        targetHanzi = "保存",
        targetPinyin = "bǎocún",
        correctAnswer = "baocun",
        keyboardKeys = listOf("b", "a", "o", "c", "u", "n", "e", "i", "d", "g", "h", "j"),
        audioToSpeak = "保存"
    ),

    Exercise(
        id = "u142_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 种 树 能 保 住 水土 防止 暴雨 冲走 肥沃 土壤",
        targetPinyin = "Duō zhòng shù néng bǎo zhù shuǐtǔ fángzhǐ bàoyǔ chōngzǒu féiwò tǔrǎng",
        targetTranslation = "Banyak menanam pohon dapat menjaga tanah dan air agar tidak terkikis hujan badai.",
        options = listOf(
            "Banyak menanam pohon dapat menjaga tanah dan air agar tidak terkikis hujan badai.",
            "Membaca buku sejarah dapat memperluas wawasan kita tentang peradaban kuno.",
            "Berolahraga di pagi hari dapat membuat tubuh terasa lebih segar dan bersemangat.",
            "Membawa botol minum sendiri dapat mengurangi sampah plastik sekali pakai."
        ),
        correctAnswer = "Banyak menanam pohon dapat menjaga tanah dan air agar tidak terkikis hujan badai.",
        audioToSpeak = "多种树能保住水土防止暴雨冲走肥沃土壤。"
    ),

    Exercise(
        id = "u142_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 原始 湿地 至今 依然 保存 着 最 自然 的 生态 面貌",
        targetPinyin = "Zhè piàn yuánshǐ shīdì zhìjīn yīrán bǎocún zhe zuì zìrán de shēngtài miànmào",
        targetTranslation = "Lahan basah alami ini hingga kini masih melestarikan kondisi ekologi yang paling alami.",
        options = listOf(
            "Lahan basah alami ini hingga kini masih melestarikan kondisi ekologi yang paling alami.",
            "Stasiun kereta cepat ini melayani ribuan penumpang tujuan luar kota setiap hari.",
            "Pasar bunga di pinggir jalan ini menjual aneka tanaman hias dengan harga terjangkau.",
            "Perpustakaan baru di lantai tiga ini dilengkapi ruang diskusi kelompok yang nyaman."
        ),
        correctAnswer = "Lahan basah alami ini hingga kini masih melestarikan kondisi ekologi yang paling alami.",
        audioToSpeak = "这片原始湿地至今依然保存着最自然的生态面貌。"
    ),

    Exercise(
        id = "u142_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "吃 不 完 的 饭菜 放 进 冰箱 密封 保存 千万 别 浪费",
        targetPinyin = "Chī bù wán de fàncài fàng jìn bīngxiāng mìfēng bǎocún qiānwàn bié làngfèi",
        targetTranslation = "Makanan yang tidak habis masukkan ke kulkas dan simpan rapat, jangan sampai terbuang.",
        sentenceWithBlank = "Makanan yang tidak habis masukkan ke kulkas dan ________ rapat, jangan sampai terbuang.",
        options = listOf("simpan", "kembali", "ragu", "tabrak"),
        correctAnswer = "simpan",
        audioToSpeak = "吃不完的饭菜放进冰箱密封保存千万别浪费。"
    ),

    Exercise(
        id = "u142_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto-foto lama keluarga kami masih tersimpan dengan sangat baik.",
        targetHanzi = "家里 的 老 照片 保存 得 很 完好",
        targetPinyin = "Jiālǐ de lǎo zhàopiàn bǎocún de hěn wánhǎo",
        wordChips = listOf("家里:Jiālǐ", "的:de", "老:lǎo", "照片:zhàopiàn", "保存:bǎocún", "得:de", "很:hěn", "完好:wánhǎo"),
        correctAnswer = "家里,的,老,照片,保存,得,很,完好",
        illustrationRes = 0,
        audioToSpeak = "家里的老照片保存得很完好。"
    ),

    Exercise(
        id = "u142_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga kualitas udara tetap bersih setiap hari.",
        targetHanzi = "大家 要 共同 保 卫 蓝天 白云",
        targetPinyin = "Dàjiā yào gòngtóng bǎo wèi lántiān báiyún",
        wordChips = listOf("大家:Dàjiā", "要:yào", "共同:gòngtóng", "保:bǎo", "卫:wèi", "蓝天:lántiān", "白云:báiyún"),
        correctAnswer = "大家,要,共同,保,卫,蓝天,白云",
        audioToSpeak = "大家要共同保卫蓝天白云。"
    )
)

val bab142Stage1Part2Exercises = listOf(
    Exercise(
        id = "u142_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本质",
        targetPinyin = "běnzhì",
        targetTranslation = "hakikat / esensi",
        correctAnswer = "hakikat / esensi",
        audioToSpeak = "本质",
        pictureOptions = listOf(
            PictureOption("u142_s1_p2_q1_o_1", "hakikat / esensi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u142_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s1_p2_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u142_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出自",
        targetPinyin = "chūzì",
        targetTranslation = "berasal dari / karya dari",
        correctAnswer = "berasal dari / karya dari",
        audioToSpeak = "出自",
        pictureOptions = listOf(
            PictureOption("u142_s1_p2_q2_o_1", "berasal dari / karya dari", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u142_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s1_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u142_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s1_p2_q3_1", "本质", "běnzhì", "hakikat / esensi"),
            MatchPairItem("u142_s1_p2_q3_2", "出自", "chūzì", "berasal dari"),
            MatchPairItem("u142_s1_p2_q3_3", "问题", "wèntí", "masalah"),
            MatchPairItem("u142_s1_p2_q3_4", "自然", "zìrán", "alam")
        )
    ),

    Exercise(
        id = "u142_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hakikat / esensi",
        sentenceWithBlank = "本质 (________)",
        targetHanzi = "本质",
        targetPinyin = "běnzhì",
        correctAnswer = "benzhi",
        keyboardKeys = listOf("b", "e", "n", "z", "h", "i", "a", "o", "u", "d", "g", "j"),
        audioToSpeak = "本质"
    ),

    Exercise(
        id = "u142_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari / karya dari",
        sentenceWithBlank = "出自 (________)",
        targetHanzi = "出自",
        targetPinyin = "chūzì",
        correctAnswer = "chuzi",
        keyboardKeys = listOf("c", "h", "u", "z", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出自"
    ),

    Exercise(
        id = "u142_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 生活 的 本质 是 珍惜 资源 与 大自然 和谐 相处",
        targetPinyin = "Lǜsè shēnghuó de běnzhì shì zhēnxī zīyuán yǔ dàzìrán héxié xiāngchǔ",
        targetTranslation = "Hakikat gaya hidup hijau adalah menghargai sumber daya dan hidup selaras dengan alam.",
        options = listOf(
            "Hakikat gaya hidup hijau adalah menghargai sumber daya dan hidup selaras dengan alam.",
            "Jadwal keberangkatan kereta cepat hari ini berjalan lancar tanpa penundaan berarti.",
            "Menu makan siang di kantin sekolah hari ini terdiri dari nasi hangat dan sup sayuran.",
            "Pemandangan matahari terbenam di pantai barat terlihat sangat indah dari dermaga."
        ),
        correctAnswer = "Hakikat gaya hidup hijau adalah menghargai sumber daya dan hidup selaras dengan alam.",
        audioToSpeak = "绿色生活的本质是珍惜资源与大自然和谐相处。"
    ),

    Exercise(
        id = "u142_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 幅 环保 主题 的 创意 海报 出自 一 位 高中生 之 手",
        targetPinyin = "Zhè fú huánbǎo zhǔtí de chuàngyì hǎibào chūzì yí wèi gāozhōngshēng zhī shǒu",
        targetTranslation = "Poster kreatif bertema lingkungan hidup ini merupakan karya seorang siswa SMA.",
        options = listOf(
            "Poster kreatif bertema lingkungan hidup ini merupakan karya seorang siswa SMA.",
            "Kafe kecil di sudut taman ini selalu menyajikan teh hangat dan roti panggang.",
            "Jalur sepeda baru di pinggir sungai ini ramai dipakai warga setiap akhir pekan.",
            "Buku panduan wisata ini memuat daftar lengkap tempat makan lokal yang terkenal."
        ),
        correctAnswer = "Poster kreatif bertema lingkungan hidup ini merupakan karya seorang siswa SMA.",
        audioToSpeak = "这幅环保主题的创意海报出自一位高中生之手。"
    ),

    Exercise(
        id = "u142_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看 问题 不能 只 看 表面 更 要 深入 了解 它 的 本质",
        targetPinyin = "Kàn wèntí bùnéng zhǐ kàn biǎomiàn gèng yào shēnrù liǎojiě tā de běnzhì",
        targetTranslation = "Melihat masalah tidak boleh hanya permukaannya saja, melainkan harus memahami hakikatnya.",
        sentenceWithBlank = "Melihat masalah tidak boleh hanya permukaannya saja, melainkan harus memahami ________.",
        options = listOf("hakikatnya", "fungsinya", "kebebasannya", "warnanya"),
        correctAnswer = "hakikatnya",
        audioToSpeak = "看问题不能只看表面更要深入了解它的本质。"
    ),

    Exercise(
        id = "u142_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalimat bijak yang terkenal ini berasal dari sebuah kitab kuno.",
        targetHanzi = "这 句 名言 出自 一 本 古书",
        targetPinyin = "Zhè jù míngyán chūzì yì běn gǔshū",
        wordChips = listOf("这:Zhè", "句:jù", "名言:míngyán", "出自:chūzì", "一:yì", "本:běn", "古书:gǔshū"),
        correctAnswer = "这,句,名言,出自,一,本,古书",
        illustrationRes = 0,
        audioToSpeak = "这句名言出自一本古书。"
    ),

    Exercise(
        id = "u142_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memahami hakikat masalah lingkungan dari akarnya.",
        targetHanzi = "要 透过 现象 看 清 问题 的 本质",
        targetPinyin = "Yào tòuguò xiànxiàng kàn qīng wèntí de běnzhì",
        wordChips = listOf("要:Yào", "透过:tòuguò", "现象:xiànxiàng", "看:kàn", "清:qīng", "问题:wèntí", "的:de", "本质:běnzhì"),
        correctAnswer = "要,透过,现象,看,清,问题,的,本质",
        audioToSpeak = "要透过现象看清问题的本质。"
    )
)
