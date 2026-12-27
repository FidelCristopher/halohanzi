package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 132 (New HSK 5) — Stage 1: 比分, 裁判, 场所, 动画
val bab132Stage1Part1Exercises = listOf(
    Exercise(
        id = "u132_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比分",
        targetPinyin = "bǐfēn",
        targetTranslation = "skor pertandingan",
        correctAnswer = "skor pertandingan",
        audioToSpeak = "比分",
        pictureOptions = listOf(
            PictureOption("u132_s1_p1_q1_o_1", "skor pertandingan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u132_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u132_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u132_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裁判",
        targetPinyin = "cáipàn",
        targetTranslation = "wasit",
        correctAnswer = "wasit",
        audioToSpeak = "裁判",
        pictureOptions = listOf(
            PictureOption("u132_s1_p1_q2_o_1", "wasit", "", R.drawable.art_work_clipboard, true),
            PictureOption("u132_s1_p1_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u132_s1_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u132_s1_p1_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u132_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s1_p1_q3_1", "比分", "bǐfēn", "skor pertandingan"),
            MatchPairItem("u132_s1_p1_q3_2", "裁判", "cáipàn", "wasit"),
            MatchPairItem("u132_s1_p1_q3_3", "比赛", "bǐsài", "pertandingan"),
            MatchPairItem("u132_s1_p1_q3_4", "规则", "guīzé", "aturan")
        )
    ),

    Exercise(
        id = "u132_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "skor pertandingan",
        sentenceWithBlank = "比分 (________)",
        targetHanzi = "比分",
        targetPinyin = "bǐfēn",
        correctAnswer = "bifen",
        keyboardKeys = listOf("b", "i", "f", "e", "n", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "比分"
    ),

    Exercise(
        id = "u132_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wasit",
        sentenceWithBlank = "裁判 (________)",
        targetHanzi = "裁判",
        targetPinyin = "cáipàn",
        correctAnswer = "caipan",
        keyboardKeys = listOf("c", "a", "i", "p", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "裁判"
    ),

    Exercise(
        id = "u132_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下半场 刚 开始 双方 的 比分 还是 二 比 二",
        targetPinyin = "Xiàbànchǎng gāng kāishǐ shuāngfāng de bǐfēn háishì èr bǐ èr",
        targetTranslation = "Babak kedua baru saja dimulai, skor kedua tim masih dua sama.",
        options = listOf(
            "Babak kedua baru saja dimulai, skor kedua tim masih dua sama.",
            "Rapat pagi baru saja selesai, semua peserta langsung makan siang bersama.",
            "Hujan deras baru saja reda, jalanan di depan stasiun masih agak basah.",
            "Film dokumenter itu baru saja tayang, kursi di bioskop hampir penuh."
        ),
        correctAnswer = "Babak kedua baru saja dimulai, skor kedua tim masih dua sama.",
        audioToSpeak = "下半场刚开始双方的比分还是二比二。"
    ),

    Exercise(
        id = "u132_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "裁判 吹响 哨声 宣布 这 场 足球赛 正式 结束",
        targetPinyin = "Cáipàn chuīxiǎng shàoshēng xuānbù zhè chǎng zúqiúsài zhèngshì jiéshù",
        targetTranslation = "Wasit meniup peluit dan mengumumkan pertandingan sepak bola ini resmi berakhir.",
        options = listOf(
            "Wasit meniup peluit dan mengumumkan pertandingan sepak bola ini resmi berakhir.",
            "Pelatih menutup buku catatan dan meminta pemain segera beristirahat di hotel.",
            "Dokter memeriksa hasil tes darah dan menjelaskan jadwal minum obat di rumah.",
            "Pemandu wisata mengangkat bendera kecil dan mengajak rombongan naik ke bus."
        ),
        correctAnswer = "Wasit meniup peluit dan mengumumkan pertandingan sepak bola ini resmi berakhir.",
        audioToSpeak = "裁判吹响哨声宣布这场足球赛正式结束。"
    ),

    Exercise(
        id = "u132_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 都 认为 刚才 裁判 的 判罚 非常 公正",
        targetPinyin = "Dàjiā dōu rènwéi gāngcái cáipàn de pànfá fēicháng gōngzhèng",
        targetTranslation = "Semua orang berpendapat keputusan wasit barusan sangat adil.",
        sentenceWithBlank = "Semua orang berpendapat keputusan ________ barusan sangat adil.",
        options = listOf("wasit", "skor", "tempat", "animasi"),
        correctAnswer = "wasit",
        audioToSpeak = "大家都认为刚才裁判的判罚非常公正。"
    ),

    Exercise(
        id = "u132_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Skor di papan elektronik terus berubah dengan cepat.",
        targetHanzi = "大屏幕 上 的 比分 变化 很 快",
        targetPinyin = "Dàpíngmù shàng de bǐfēn biànhuà hěn kuài",
        wordChips = listOf("大屏幕:Dàpíngmù", "上:shàng", "的:de", "比分:bǐfēn", "变化:biànhuà", "很:hěn", "快:kuài"),
        correctAnswer = "大屏幕,上,的,比分,变化,很,快",
        illustrationRes = 0,
        audioToSpeak = "大屏幕上的比分变化很快。"
    ),

    Exercise(
        id = "u132_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pemain harus menghormati setiap keputusan wasit di lapangan.",
        targetHanzi = "队员 们 必须 尊重 裁判 的 判罚",
        targetPinyin = "Duìyuán men bìxū zūnzhòng cáipàn de pànfá",
        wordChips = listOf("队员:Duìyuán", "们:men", "必须:bìxū", "尊重:zūnzhòng", "裁判:cáipàn", "的:de", "判罚:pànfá"),
        correctAnswer = "队员,们,必须,尊重,裁判,的,判罚",
        audioToSpeak = "队员们必须尊重裁判的判罚。"
    )
)

val bab132Stage1Part2Exercises = listOf(
    Exercise(
        id = "u132_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场所",
        targetPinyin = "chǎngsuǒ",
        targetTranslation = "tempat / fasilitas umum",
        correctAnswer = "tempat / fasilitas umum",
        audioToSpeak = "场所",
        pictureOptions = listOf(
            PictureOption("u132_s1_p2_q1_o_1", "tempat / fasilitas umum", "", R.drawable.art_edu_school, true),
            PictureOption("u132_s1_p2_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s1_p2_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u132_s1_p2_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u132_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动画",
        targetPinyin = "dònghuà",
        targetTranslation = "animasi / kartun",
        correctAnswer = "animasi / kartun",
        audioToSpeak = "动画",
        pictureOptions = listOf(
            PictureOption("u132_s1_p2_q2_o_1", "animasi / kartun", "", R.drawable.art_hobby_painting, true),
            PictureOption("u132_s1_p2_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u132_s1_p2_q2_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u132_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u132_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s1_p2_q3_1", "场所", "chǎngsuǒ", "tempat / fasilitas"),
            MatchPairItem("u132_s1_p2_q3_2", "动画", "dònghuà", "animasi / kartun"),
            MatchPairItem("u132_s1_p2_q3_3", "公共", "gōnggòng", "umum / publik"),
            MatchPairItem("u132_s1_p2_q3_4", "电影", "diànyǐng", "film")
        )
    ),

    Exercise(
        id = "u132_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat / fasilitas umum",
        sentenceWithBlank = "场所 (________)",
        targetHanzi = "场所",
        targetPinyin = "chǎngsuǒ",
        correctAnswer = "changsuo",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "u", "o", "e", "i", "b", "d"),
        audioToSpeak = "场所"
    ),

    Exercise(
        id = "u132_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "animasi / kartun",
        sentenceWithBlank = "动画 (________)",
        targetHanzi = "动画",
        targetPinyin = "dònghuà",
        correctAnswer = "donghua",
        keyboardKeys = listOf("d", "o", "n", "g", "h", "u", "a", "e", "i", "b", "j", "l"),
        audioToSpeak = "动画"
    ),

    Exercise(
        id = "u132_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公共 场所 请 保持 安静 不要 大声 喧哗",
        targetPinyin = "Zài gōnggòng chǎngsuǒ qǐng bǎochí ānjìng búyào dàshēng xuānhuá",
        targetTranslation = "Di tempat umum, harap jaga ketenangan dan jangan berbicara terlalu keras.",
        options = listOf(
            "Di tempat umum, harap jaga ketenangan dan jangan berbicara terlalu keras.",
            "Di taman kota, banyak warga yang berolahraga pagi sambil menikmati udara segar.",
            "Di pasar tradisional, sayuran segar dan buah lokal dijual dengan harga terjangkau.",
            "Di ruang kelas, para siswa sedang berdiskusi kelompok menyiapkan presentasi besok."
        ),
        correctAnswer = "Di tempat umum, harap jaga ketenangan dan jangan berbicara terlalu keras.",
        audioToSpeak = "在公共场所请保持安静不要大声喧哗。"
    ),

    Exercise(
        id = "u132_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 国产 动画 画面 精美 深受 孩子 们 喜爱",
        targetPinyin = "Zhè bù guóchǎn dònghuà huàmiàn jīngměi shēnshòu háizi men xǐài",
        targetTranslation = "Film animasi lokal ini visualnya sangat indah dan sangat digemari anak-anak.",
        options = listOf(
            "Film animasi lokal ini visualnya sangat indah dan sangat digemari anak-anak.",
            "Buku sejarah ini bahasanya ringan sehingga mudah dipahami oleh pembaca muda.",
            "Lagu daerah ini nadanya ceria dan sering dinyanyikan saat perayaan panen.",
            "Restoran keluarga ini menunya beragam dan selalu ramai dikunjungi akhir pekan."
        ),
        correctAnswer = "Film animasi lokal ini visualnya sangat indah dan sangat digemari anak-anak.",
        audioToSpeak = "这部国产动画画面精美深受孩子们喜爱。"
    ),

    Exercise(
        id = "u132_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 体育馆 是 附近 居民 锻炼 的 理想 场所",
        targetPinyin = "Zhè jiā tǐyùguǎn shì fùjìn jūmín duànliàn de lǐxiǎng chǎngsuǒ",
        targetTranslation = "Gedung olahraga ini adalah tempat ideal bagi warga sekitar untuk berolahraga.",
        sentenceWithBlank = "Gedung olahraga ini adalah ________ ideal bagi warga sekitar untuk berolahraga.",
        options = listOf("tempat", "animasi", "wasit", "skor"),
        correctAnswer = "tempat",
        audioToSpeak = "这家体育馆是附近居民锻炼的理想场所。"
    ),

    Exercise(
        id = "u132_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik sangat suka menonton film animasi setiap akhir pekan.",
        targetHanzi = "弟弟 周末 最 喜欢 看 动画片",
        targetPinyin = "Dìdi zhōumò zuì xǐhuan kàn dònghuàpiàn",
        wordChips = listOf("弟弟:Dìdi", "周末:zhōumò", "最:zuì", "喜欢:xǐhuan", "看:kàn", "动画片:dònghuàpiàn"),
        correctAnswer = "弟弟,周末,最,喜欢,看,动画片",
        illustrationRes = 0,
        audioToSpeak = "弟弟周末最喜欢看动画片。"
    ),

    Exercise(
        id = "u132_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merokok dilarang keras di semua tempat umum tertutup.",
        targetHanzi = "室内 公共 场所 一律 禁止 吸烟",
        targetPinyin = "Shìnèi gōnggòng chǎngsuǒ yílǜ jìnzhǐ xīyān",
        wordChips = listOf("室内:Shìnèi", "公共:gōnggòng", "场所:chǎngsuǒ", "一律:yílǜ", "禁止:jìnzhǐ", "吸烟:xīyān"),
        correctAnswer = "室内,公共,场所,一律,禁止,吸烟",
        audioToSpeak = "室内公共场所一律禁止吸烟。"
    )
)
