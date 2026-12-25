package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 123 (New HSK 5) — Stage 4: 闲, 向上, 欣赏, 休闲
val bab123Stage4Part1Exercises = listOf(
    Exercise(
        id = "u123_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闲",
        targetPinyin = "xián",
        targetTranslation = "senggang / luang",
        correctAnswer = "senggang / luang",
        audioToSpeak = "闲",
        pictureOptions = listOf(
            PictureOption("u123_s4_p1_q1_o_1", "senggang / luang", "", R.drawable.art_fam_chair, true),
            PictureOption("u123_s4_p1_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u123_s4_p1_q1_o_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u123_s4_p1_q1_o_4", "belanja", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u123_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向上",
        targetPinyin = "xiàngshàng",
        targetTranslation = "ke atas / maju terus",
        correctAnswer = "ke atas / maju terus",
        audioToSpeak = "向上",
        pictureOptions = listOf(
            PictureOption("u123_s4_p1_q2_o_1", "ke atas / maju terus", "", R.drawable.art_pos_up, true),
            PictureOption("u123_s4_p1_q2_o_2", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u123_s4_p1_q2_o_3", "di dalam", "", R.drawable.art_pos_in, false),
            PictureOption("u123_s4_p1_q2_o_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u123_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s4_p1_q3_1", "闲", "xián", "senggang / luang"),
            MatchPairItem("u123_s4_p1_q3_2", "向上", "xiàngshàng", "ke atas / maju"),
            MatchPairItem("u123_s4_p1_q3_3", "闲聊", "xiánliáo", "mengobrol santai"),
            MatchPairItem("u123_s4_p1_q3_4", "积极", "jījí", "positif / aktif")
        )
    ),

    Exercise(
        id = "u123_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senggang / luang",
        sentenceWithBlank = "闲 (________)",
        targetHanzi = "闲",
        targetPinyin = "xián",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "闲"
    ),

    Exercise(
        id = "u123_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke atas / maju terus",
        sentenceWithBlank = "向上 (________)",
        targetHanzi = "向上",
        targetPinyin = "xiàngshàng",
        correctAnswer = "xiangshang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "向上"
    ),

    Exercise(
        id = "u123_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 闲 下来 的 时候 我 喜欢 泡 壶 茶 听 音乐",
        targetPinyin = "Zhōumò xián xiàlái de shíhou wǒ xǐhuan pào hú chá tīng yīnyuè",
        targetTranslation = "Saat waktu senggang di akhir pekan, saya suka menyeduh sepoci teh dan mendengar musik.",
        options = listOf(
            "Saat waktu senggang di akhir pekan, saya suka menyeduh sepoci teh dan mendengar musik.",
            "Saat jadwal kerja sangat padat, saya menyusun daftar prioritas tugas harian.",
            "Saat perjalanan dinas ke luar kota, saya selalu membawa laptop dan pengisi daya.",
            "Saat musim hujan tiba, saya memastikan saluran air di halaman tetap bersih."
        ),
        correctAnswer = "Saat waktu senggang di akhir pekan, saya suka menyeduh sepoci teh dan mendengar musik.",
        audioToSpeak = "周末闲下来的时候我喜欢泡壶茶听音乐。"
    ),

    Exercise(
        id = "u123_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 励志 电影 传递 了 积极 向上 的 生活 态度",
        targetPinyin = "Zhè bù lìzhì diànyǐng chuándì le jījí xiàngshàng de shēnghuó tàidù",
        targetTranslation = "Film inspiratif ini menyampaikan sikap hidup yang positif dan terus maju ke atas.",
        options = listOf(
            "Film inspiratif ini menyampaikan sikap hidup yang positif dan terus maju ke atas.",
            "Buku panduan dapur ini menjelaskan teknik memasak sehat dengan minyak sedikit.",
            "Aplikasi peta digital ini menampilkan informasi kepadatan lalu lintas terkini.",
            "Katalog pameran ini memuat biografi singkat seluruh seniman yang berpartisipasi."
        ),
        correctAnswer = "Film inspiratif ini menyampaikan sikap hidup yang positif dan terus maju ke atas.",
        audioToSpeak = "这部励志电影传递了积极向上的生活态度。"
    ),

    Exercise(
        id = "u123_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老 邻居 们 常 坐 在 树荫 下 喝茶 闲 聊",
        targetPinyin = "Lǎo línjū men cháng zuò zài shùyīn xià hēchá xián liáo",
        targetTranslation = "Para tetangga lama sering duduk di bawah teduh pohon minum teh dan mengobrol santai.",
        sentenceWithBlank = "Para tetangga lama sering duduk di bawah teduh pohon minum teh dan mengobrol ________.",
        options = listOf("santai", "sulit", "keras", "berat"),
        correctAnswer = "santai",
        audioToSpeak = "老邻居们常坐在树荫下喝茶闲聊。"
    ),

    Exercise(
        id = "u123_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak muda itu penuh semangat positif dan selalu ingin maju.",
        targetHanzi = "年轻 人 充满 积极 向上 的 活力",
        targetPinyin = "Niánqīng rén chōngmǎn jījí xiàngshàng de huólì",
        wordChips = listOf("年轻:Niánqīng", "人:rén", "充满:chōngmǎn", "积极:jījí", "向上:xiàngshàng", "的:de", "活力:huólì"),
        correctAnswer = "年轻,人,充满,积极,向上,的,活力",
        illustrationRes = 0,
        audioToSpeak = "年轻人充满积极向上的活力。"
    ),

    Exercise(
        id = "u123_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau akhir pekan sedang senggang, ayo main ke rumahku.",
        targetHanzi = "周末 要是 闲 着 就 来 我家 玩",
        targetPinyin = "Zhōumò yàoshi xián zhe jiù lái wǒjiā wán",
        wordChips = listOf("周末:Zhōumò", "要是:yàoshi", "闲:xián", "着:zhe", "就:jiù", "来:lái", "我家:wǒjiā", "玩:wán"),
        correctAnswer = "周末,要是,闲,着,就,来,我家,玩",
        audioToSpeak = "周末要是闲着就来我家玩。"
    )
)

val bab123Stage4Part2Exercises = listOf(
    Exercise(
        id = "u123_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欣赏",
        targetPinyin = "xīnshǎng",
        targetTranslation = "mengapresiasi / menikmati",
        correctAnswer = "mengapresiasi / menikmati",
        audioToSpeak = "欣赏",
        pictureOptions = listOf(
            PictureOption("u123_s4_p2_q1_o_1", "mengapresiasi / menikmati", "", R.drawable.art_hobby_painting, true),
            PictureOption("u123_s4_p2_q1_o_2", "papan tugas", "", R.drawable.art_work_clipboard, false),
            PictureOption("u123_s4_p2_q1_o_3", "kamar rawat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u123_s4_p2_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u123_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休闲",
        targetPinyin = "xiūxián",
        targetTranslation = "santai / rekreasi",
        correctAnswer = "santai / rekreasi",
        audioToSpeak = "休闲",
        pictureOptions = listOf(
            PictureOption("u123_s4_p2_q2_o_1", "santai / rekreasi", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u123_s4_p2_q2_o_2", "jas formal", "", R.drawable.art_work_gentleman, false),
            PictureOption("u123_s4_p2_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u123_s4_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u123_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s4_p2_q3_1", "欣赏", "xīnshǎng", "mengapresiasi / menikmati"),
            MatchPairItem("u123_s4_p2_q3_2", "休闲", "xiūxián", "santai / rekreasi"),
            MatchPairItem("u123_s4_p2_q3_3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u123_s4_p2_q3_4", "放松", "fàngsōng", "rileks / bersantai")
        )
    ),

    Exercise(
        id = "u123_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapresiasi / menikmati",
        sentenceWithBlank = "欣赏 (________)",
        targetHanzi = "欣赏",
        targetPinyin = "xīnshǎng",
        correctAnswer = "xinshang",
        keyboardKeys = listOf("x", "i", "n", "s", "h", "a", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "欣赏"
    ),

    Exercise(
        id = "u123_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "santai / rekreasi",
        sentenceWithBlank = "休闲 (________)",
        targetHanzi = "休闲",
        targetPinyin = "xiūxián",
        correctAnswer = "xiuxian",
        keyboardKeys = listOf("x", "i", "u", "a", "n", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "休闲"
    ),

    Exercise(
        id = "u123_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站 在 山顶 可以 欣赏 到 整 座 城市 的 迷人 夜景",
        targetPinyin = "Zhàn zài shāndǐng kěyǐ xīnshǎng dào zhěng zuò chéngshì de mírén yèjǐng",
        targetTranslation = "Berdiri di puncak bukit kita dapat menikmati pemandangan malam kota yang memikat.",
        options = listOf(
            "Berdiri di puncak bukit kita dapat menikmati pemandangan malam kota yang memikat.",
            "Duduk di ruang kelas kita dapat mendengarkan penjelasan guru dengan sangat jelas.",
            "Berjalan di pasar tradisional kita dapat menemukan aneka rempah lokal segar.",
            "Bekerja di ruang baca tenang kita dapat menyelesaikan laporan lebih cepat."
        ),
        correctAnswer = "Berdiri di puncak bukit kita dapat menikmati pemandangan malam kota yang memikat.",
        audioToSpeak = "站在山顶可以欣赏到整座城市的迷人夜景。"
    ),

    Exercise(
        id = "u123_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 滨海 小镇 是 人们 周末 度假 休闲 的 好 去处",
        targetPinyin = "Zhè zuò bīnhǎi xiǎozhèn shì rénmen zhōumò dùjià xiūxián de hǎo qùchù",
        targetTranslation = "Kota kecil tepi pantai ini adalah tempat ideal bagi orang-orang untuk bersantai di akhir pekan.",
        options = listOf(
            "Kota kecil tepi pantai ini adalah tempat ideal bagi orang-orang untuk bersantai di akhir pekan.",
            "Gedung olahraga pusat ini adalah lokasi resmi penyelenggaraan kejuaraan nasional.",
            "Kawasan industri modern ini adalah pusat produksi perangkat elektronik ramah lingkungan.",
            "Perpustakaan digital ini adalah sumber referensi utama bagi peneliti universitas."
        ),
        correctAnswer = "Kota kecil tepi pantai ini adalah tempat ideal bagi orang-orang untuk bersantai di akhir pekan.",
        audioToSpeak = "这座滨海小镇是人们周末度假休闲的好去处。"
    ),

    Exercise(
        id = "u123_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 非常 欣赏 她 面对 困难 时 冷静 从容 的 态度",
        targetPinyin = "Wǒ fēicháng xīnshǎng tā miànduì kùnnan shí lěngjìng cóngróng de tàidù",
        targetTranslation = "Saya sangat mengapresiasi sikapnya yang tenang dan mantap saat menghadapi kesulitan.",
        sentenceWithBlank = "Saya sangat ________ sikapnya yang tenang dan mantap saat menghadapi kesulitan.",
        options = listOf("mengapresiasi", "menjemur", "mengelilingi", "membeli"),
        correctAnswer = "mengapresiasi",
        audioToSpeak = "我非常欣赏她面对困难时冷静从容的态度。"
    ),

    Exercise(
        id = "u123_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada hari libur saya lebih suka mengenakan pakaian santai yang nyaman.",
        targetHanzi = "放假 时 我 爱 穿 舒适 休闲装",
        targetPinyin = "Fàngjià shí wǒ ài chuān shūshì xiūxiánzhuāng",
        wordChips = listOf("放假:Fàngjià", "时:shí", "我:wǒ", "爱:ài", "穿:chuān", "舒适:shūshì", "休闲装:xiūxiánzhuāng"),
        correctAnswer = "放假,时,我,爱,穿,舒适,休闲装",
        illustrationRes = 0,
        audioToSpeak = "放假时我爱穿舒适休闲装。"
    ),

    Exercise(
        id = "u123_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami duduk di bangku taman menikmati indahnya matahari terbenam.",
        targetHanzi = "我们 坐 在 公园 欣赏 日落",
        targetPinyin = "Wǒmen zuò zài gōngyuán xīnshǎng rìluò",
        wordChips = listOf("我们:Wǒmen", "坐:zuò", "在:zài", "公园:gōngyuán", "欣赏:xīnshǎng", "日落:rìluò"),
        correctAnswer = "我们,坐,在,公园,欣赏,日落",
        audioToSpeak = "我们坐在公园欣赏日落。"
    )
)
