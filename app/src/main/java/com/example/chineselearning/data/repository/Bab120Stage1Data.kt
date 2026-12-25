package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 120 (New HSK 5) — Stage 1: 拨打, 打扮, 打包, 打断
val bab120Stage1Part1Exercises = listOf(
    Exercise(
        id = "u120_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拨打",
        targetPinyin = "bōdǎ",
        targetTranslation = "menelepon",
        correctAnswer = "menelepon",
        audioToSpeak = "拨打",
        pictureOptions = listOf(
            PictureOption("u120_s1_p1_q1_o_1", "menelepon", "", R.drawable.art_digi_internet, true),
            PictureOption("u120_s1_p1_q1_o_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u120_s1_p1_q1_o_3", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u120_s1_p1_q1_o_4", "membaca", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u120_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        targetTranslation = "berdandan / berhias",
        correctAnswer = "berdandan / berhias",
        audioToSpeak = "打扮",
        pictureOptions = listOf(
            PictureOption("u120_s1_p1_q2_o_1", "berdandan / berhias", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u120_s1_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s1_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u120_s1_p1_q2_o_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u120_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s1_p1_q3_1", "拨打", "bōdǎ", "menelepon"),
            MatchPairItem("u120_s1_p1_q3_2", "打扮", "dǎban", "berdandan"),
            MatchPairItem("u120_s1_p1_q3_3", "号码", "hàomǎ", "nomor"),
            MatchPairItem("u120_s1_p1_q3_4", "大方", "dàfang", "elegan / luwes")
        )
    ),

    Exercise(
        id = "u120_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menelepon",
        sentenceWithBlank = "拨打 (________)",
        targetHanzi = "拨打",
        targetPinyin = "bōdǎ",
        correctAnswer = "boda",
        keyboardKeys = listOf("b", "o", "d", "a", "e", "i", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "拨打"
    ),

    Exercise(
        id = "u120_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdandan / berhias",
        sentenceWithBlank = "打扮 (________)",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        correctAnswer = "daban",
        keyboardKeys = listOf("d", "a", "b", "n", "e", "i", "o", "u", "g", "h", "j", "l"),
        audioToSpeak = "打扮"
    ),

    Exercise(
        id = "u120_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 紧急 情况 时 请 立即 拨打 急救 电话",
        targetPinyin = "Yùdào jǐnjí qíngkuàng shí qǐng lìjí bōdǎ jíjiù diànhuà",
        targetTranslation = "Saat menghadapi situasi darurat, segera hubungi nomor telepon gawat darurat.",
        options = listOf(
            "Saat menghadapi situasi darurat, segera hubungi nomor telepon gawat darurat.",
            "Saat tiba di hotel, segera tunjukkan paspor di meja resepsionis.",
            "Saat hujan turun deras, segera berteduh di bawah halte bus.",
            "Saat rapat dimulai, segera ubah ponsel ke mode senyap."
        ),
        correctAnswer = "Saat menghadapi situasi darurat, segera hubungi nomor telepon gawat darurat.",
        audioToSpeak = "遇到紧急情况时请立即拨打急救电话。"
    ),

    Exercise(
        id = "u120_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 出席 晚宴 前 精心 打扮 了 一 番",
        targetPinyin = "Jiějie chūxí wǎnyàn qián jīngxīn dǎban le yì fān",
        targetTranslation = "Kakak perempuan berdandan dengan rapi dan teliti sebelum menghadiri jamuan malam.",
        options = listOf(
            "Kakak perempuan berdandan dengan rapi dan teliti sebelum menghadiri jamuan malam.",
            "Adik laki-laki menyiapkan sepatu lari sebelum mengikuti lomba maraton pagi.",
            "Ibu menata meja makan sebelum tamu keluarga tiba di rumah.",
            "Ayah memeriksa ban mobil sebelum berangkat menuju kota tetangga."
        ),
        correctAnswer = "Kakak perempuan berdandan dengan rapi dan teliti sebelum menghadiri jamuan malam.",
        audioToSpeak = "姐姐出席晚宴前精心打扮了一番。"
    ),

    Exercise(
        id = "u120_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 每天 上班 都 打扮 得 简洁 又 得体",
        targetPinyin = "Tā měitiān shàngbān dōu dǎban de jiǎnjié yòu détǐ",
        targetTranslation = "Setiap hari ke kantor ia berdandan secara sederhana namun pantas.",
        sentenceWithBlank = "Setiap hari ke kantor ia ________ secara sederhana namun pantas.",
        options = listOf("berdandan", "menelepon", "mengemas", "menyela"),
        correctAnswer = "berdandan",
        audioToSpeak = "她每天上班都打扮得简洁又得体。"
    ),

    Exercise(
        id = "u120_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ada pertanyaan, silakan hubungi nomor layanan pelanggan kami.",
        targetHanzi = "有 问题 请 拨打 客服 热线",
        targetPinyin = "Yǒu wèntí qǐng bōdǎ kèfú rèxiàn",
        wordChips = listOf("有:Yǒu", "问题:wèntí", "请:qǐng", "拨打:bōdǎ", "客服:kèfú", "热线:rèxiàn"),
        correctAnswer = "有,问题,请,拨打,客服,热线",
        illustrationRes = 0,
        audioToSpeak = "有问题请拨打客服热线。"
    ),

    Exercise(
        id = "u120_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini ia berdandan sangat rapi untuk acara kelulusan.",
        targetHanzi = "今天 她 打扮 得 非常 漂亮",
        targetPinyin = "Jīntiān tā dǎban de fēicháng piàoliang",
        wordChips = listOf("今天:Jīntiān", "她:tā", "打扮:dǎban", "得:de", "非常:fēicháng", "漂亮:piàoliang"),
        correctAnswer = "今天,她,打扮,得,非常,漂亮",
        audioToSpeak = "今天她打扮得非常漂亮。"
    )
)

val bab120Stage1Part2Exercises = listOf(
    Exercise(
        id = "u120_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        targetTranslation = "mengemas / bungkus",
        correctAnswer = "mengemas / bungkus",
        audioToSpeak = "打包",
        pictureOptions = listOf(
            PictureOption("u120_s1_p2_q1_o_1", "mengemas / bungkus", "", R.drawable.art_tour_travel, true),
            PictureOption("u120_s1_p2_q1_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u120_s1_p2_q1_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u120_s1_p2_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u120_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打断",
        targetPinyin = "dǎduàn",
        targetTranslation = "menyela",
        correctAnswer = "menyela",
        audioToSpeak = "打断",
        pictureOptions = listOf(
            PictureOption("u120_s1_p2_q2_o_1", "menyela", "", R.drawable.art_mod_wrong, true),
            PictureOption("u120_s1_p2_q2_o_2", "membungkuk", "", R.drawable.art_etq_bow, false),
            PictureOption("u120_s1_p2_q2_o_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u120_s1_p2_q2_o_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u120_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s1_p2_q3_1", "打包", "dǎbāo", "mengemas / bungkus"),
            MatchPairItem("u120_s1_p2_q3_2", "打断", "dǎduàn", "menyela"),
            MatchPairItem("u120_s1_p2_q3_3", "行李", "xíngli", "bagasi / koper"),
            MatchPairItem("u120_s1_p2_q3_4", "礼貌", "lǐmào", "sopan")
        )
    ),

    Exercise(
        id = "u120_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengemas / bungkus",
        sentenceWithBlank = "打包 (________)",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        correctAnswer = "dabao",
        keyboardKeys = listOf("d", "a", "b", "o", "e", "i", "u", "g", "h", "j", "l", "m"),
        audioToSpeak = "打包"
    ),

    Exercise(
        id = "u120_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyela",
        sentenceWithBlank = "打断 (________)",
        targetHanzi = "打断",
        targetPinyin = "dǎduàn",
        correctAnswer = "daduan",
        keyboardKeys = listOf("d", "a", "u", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "打断"
    ),

    Exercise(
        id = "u120_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭菜 没 吃完 请 服务员 帮忙 打包 带走 吧",
        targetPinyin = "Fàncài méi chīwán qǐng fúwùyuán bāngmáng dǎbāo dàizǒu ba",
        targetTranslation = "Makanan belum habis, mari minta pelayan membungkusnya untuk dibawa pulang.",
        options = listOf(
            "Makanan belum habis, mari minta pelayan membungkusnya untuk dibawa pulang.",
            "Minuman sudah dingin, mari minta pelayan menambahkan air panas lagi.",
            "Meja sudah penuh, mari kita tunggu sebentar di ruang tunggu depan.",
            "Menu sudah dipilih, mari kita segera memesan kepada pelayan restoran."
        ),
        correctAnswer = "Makanan belum habis, mari minta pelayan membungkusnya untuk dibawa pulang.",
        audioToSpeak = "饭菜没吃完请服务员帮忙打包带走吧。"
    ),

    Exercise(
        id = "u120_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别人 正在 发言 时 随便 打断 是 不 礼貌 的",
        targetPinyin = "Biérén zhèngzài fāyán shí suíbiàn dǎduàn shì bù lǐmào de",
        targetTranslation = "Menyela sembarangan saat orang lain sedang berbicara adalah sikap yang tidak sopan.",
        options = listOf(
            "Menyela sembarangan saat orang lain sedang berbicara adalah sikap yang tidak sopan.",
            "Datang terlambat ke rapat penting tanpa pemberitahuan adalah kebiasaan buruk.",
            "Berbicara terlalu keras di ruang perpustakaan mengganggu pengunjung lain.",
            "Membuang sampah sembarangan di taman kota merusak keindahan lingkungan."
        ),
        correctAnswer = "Menyela sembarangan saat orang lain sedang berbicara adalah sikap yang tidak sopan.",
        audioToSpeak = "别人正在发言时随便打断是不礼貌的。"
    ),

    Exercise(
        id = "u120_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 一早 出发 今晚 要 把 行李 打包 好",
        targetPinyin = "Míngtiān yìzǎo chūfā jīnwǎn yào bǎ xíngli dǎbāo hǎo",
        targetTranslation = "Besok pagi berangkat, malam ini harus mengemas koper dengan rapi.",
        sentenceWithBlank = "Besok pagi berangkat, malam ini harus ________ koper dengan rapi.",
        options = listOf("mengemas", "menyela", "menelepon", "mengguling"),
        correctAnswer = "mengemas",
        audioToSpeak = "明天一早出发今晚要把行李打包好。"
    ),

    Exercise(
        id = "u120_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf menyela pembicaraan Anda sebentar, ada panggilan penting.",
        targetHanzi = "抱歉 打断 您 一下 有 急事",
        targetPinyin = "Bàoqiàn dǎduàn nín yíxià yǒu jíshì",
        wordChips = listOf("抱歉:Bàoqiàn", "打断:dǎduàn", "您:nín", "一下:yíxià", "有:yǒu", "急事:jíshì"),
        correctAnswer = "抱歉,打断,您,一下,有,急事",
        illustrationRes = 0,
        audioToSpeak = "抱歉打断您一下有急事。"
    ),

    Exercise(
        id = "u120_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bungkus dua porsi pangsit hangat untuk dibawa pulang.",
        targetHanzi = "请 帮忙 打包 两 份 饺子",
        targetPinyin = "Qǐng bāngmáng dǎbāo liǎng fèn jiǎozi",
        wordChips = listOf("请:Qǐng", "帮忙:bāngmáng", "打包:dǎbāo", "两:liǎng", "份:fèn", "饺子:jiǎozi"),
        correctAnswer = "请,帮忙,打包,两,份,饺子",
        audioToSpeak = "请帮忙打包两份饺子。"
    )
)
