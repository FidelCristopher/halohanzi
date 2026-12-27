package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 138 (New HSK 5) — Stage 3: 农业, 品种, 如此, 生物
val bab138Stage3Part1Exercises = listOf(
    Exercise(
        id = "u138_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        targetTranslation = "pertanian",
        correctAnswer = "pertanian",
        audioToSpeak = "农业",
        pictureOptions = listOf(
            PictureOption("u138_s3_p1_q1_o_1", "pertanian", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s3_p1_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u138_s3_p1_q1_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u138_s3_p1_q1_o_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u138_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        targetTranslation = "varietas / jenis unggulan",
        correctAnswer = "varietas / jenis unggulan",
        audioToSpeak = "品种",
        pictureOptions = listOf(
            PictureOption("u138_s3_p1_q2_o_1", "varietas / jenis unggulan", "", R.drawable.art_food_rice, true),
            PictureOption("u138_s3_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s3_p1_q2_o_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u138_s3_p1_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u138_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s3_p1_q3_1", "农业", "nóngyè", "pertanian"),
            MatchPairItem("u138_s3_p1_q3_2", "品种", "pǐnzhǒng", "varietas / jenis"),
            MatchPairItem("u138_s3_p1_q3_3", "科技", "kējì", "teknologi"),
            MatchPairItem("u138_s3_p1_q3_4", "水稻", "shuǐdào", "padi")
        )
    ),

    Exercise(
        id = "u138_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertanian",
        sentenceWithBlank = "农业 (________)",
        targetHanzi = "农业",
        targetPinyin = "nóngyè",
        correctAnswer = "nongye",
        keyboardKeys = listOf("n", "o", "g", "y", "e", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "农业"
    ),

    Exercise(
        id = "u138_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "varietas / jenis unggulan",
        sentenceWithBlank = "品种 (________)",
        targetHanzi = "品种",
        targetPinyin = "pǐnzhǒng",
        correctAnswer = "pinzhong",
        keyboardKeys = listOf("p", "i", "n", "z", "h", "o", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "品种"
    ),

    Exercise(
        id = "u138_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 农业 科技 大大 提高 了 粮食 的 产量 与 品质",
        targetPinyin = "Xiàndài nóngyè kējì dàdà tígāo le liángshi de chǎnliàng yǔ pǐnzhì",
        targetTranslation = "Teknologi pertanian modern sangat meningkatkan hasil panen dan kualitas pangan.",
        options = listOf(
            "Teknologi pertanian modern sangat meningkatkan hasil panen dan kualitas pangan.",
            "Layanan kereta cepat modern sangat mempersingkat waktu perjalanan antar provinsi.",
            "Desain arsitektur hijau sangat menghemat penggunaan listrik di gedung perkantoran.",
            "Metode belajar interaktif sangat membantu siswa mengingat kosakata baru lebih lama."
        ),
        correctAnswer = "Teknologi pertanian modern sangat meningkatkan hasil panen dan kualitas pangan.",
        audioToSpeak = "现代农业科技大大提高了粮食的产量与品质。"
    ),

    Exercise(
        id = "u138_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农业 专家 培育 出 一 种 既 耐旱 又 高产 的 水稻 新 品种",
        targetPinyin = "Nóngyè zhuānjiā péiyù chū yì zhǒng jì nàihàn yòu gāochǎn de shuǐdào xīn pǐnzhǒng",
        targetTranslation = "Para ahli pertanian mengembangkan varietas padi baru yang tahan kering sekaligus berproduksi tinggi.",
        options = listOf(
            "Para ahli pertanian mengembangkan varietas padi baru yang tahan kering sekaligus berproduksi tinggi.",
            "Para musisi lokal menggelar konser akustik terbuka di taman kota setiap malam Minggu.",
            "Para relawan lingkungan membersihkan sampah plastik di sepanjang pantai sejak pagi.",
            "Para pustakawan menata koleksi buku sejarah daerah di ruang baca lantai dua."
        ),
        correctAnswer = "Para ahli pertanian mengembangkan varietas padi baru yang tahan kering sekaligus berproduksi tinggi.",
        audioToSpeak = "农业专家培育出一种既耐旱又高产的水稻新品种。"
    ),

    Exercise(
        id = "u138_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 花卉 市场 里 玫瑰花 的 品种 非常 齐全",
        targetPinyin = "Zhè jiā huāhuì shìchǎng lǐ méiguīhuā de pǐnzhǒng fēicháng qíquán",
        targetTranslation = "Varietas bunga mawar di pasar bunga ini sangat lengkap.",
        sentenceWithBlank = "________ bunga mawar di pasar bunga ini sangat lengkap.",
        options = listOf("Varietas", "Pertanian", "Shio", "Kayu"),
        correctAnswer = "Varietas",
        audioToSpeak = "这家花卉市场里玫瑰花的品种非常齐全。"
    ),

    Exercise(
        id = "u138_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertanian ekologis hijau semakin populer di berbagai daerah.",
        targetHanzi = "绿色 生态 农业 越来越 受 欢迎",
        targetPinyin = "Lǜsè shēngtài nóngyè yuèláiyuè shòu huānyíng",
        wordChips = listOf("绿色:Lǜsè", "生态:shēngtài", "农业:nóngyè", "越来越:yuèláiyuè", "受:shòu", "欢迎:huānyíng"),
        correctAnswer = "绿色,生态,农业,越来越,受,欢迎",
        illustrationRes = 0,
        audioToSpeak = "绿色生态农业越来越受欢迎。"
    ),

    Exercise(
        id = "u138_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebun buah ini menanam banyak varietas apel manis unggulan.",
        targetHanzi = "这 个 果园 种 了 许多 苹果 品种",
        targetPinyin = "Zhè gè guǒyuán zhòng le xǔduō píngguǒ pǐnzhǒng",
        wordChips = listOf("这:Zhè", "个:gè", "果园:guǒyuán", "种:zhòng", "了:le", "许多:xǔduō", "苹果:píngguǒ", "品种:pǐnzhǒng"),
        correctAnswer = "这,个,果园,种,了,许多,苹果,品种",
        audioToSpeak = "这个果园种了许多苹果品种。"
    )
)

val bab138Stage3Part2Exercises = listOf(
    Exercise(
        id = "u138_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如此",
        targetPinyin = "rúcǐ",
        targetTranslation = "demikian / sebegitu",
        correctAnswer = "demikian / sebegitu",
        audioToSpeak = "如此",
        pictureOptions = listOf(
            PictureOption("u138_s3_p2_q1_o_1", "demikian / sebegitu", "", R.drawable.art_weather_sunny, true),
            PictureOption("u138_s3_p2_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s3_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u138_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        targetTranslation = "makhluk hidup / biologi",
        correctAnswer = "makhluk hidup / biologi",
        audioToSpeak = "生物",
        pictureOptions = listOf(
            PictureOption("u138_s3_p2_q2_o_1", "makhluk hidup / biologi", "", R.drawable.art_nature_bird, true),
            PictureOption("u138_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s3_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u138_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s3_p2_q3_1", "如此", "rúcǐ", "demikian / begitu"),
            MatchPairItem("u138_s3_p2_q3_2", "生物", "shēngwù", "makhluk hidup"),
            MatchPairItem("u138_s3_p2_q3_3", "美丽", "měilì", "indah"),
            MatchPairItem("u138_s3_p2_q3_4", "保护", "bǎohù", "melindungi")
        )
    ),

    Exercise(
        id = "u138_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demikian / sebegitu",
        sentenceWithBlank = "如此 (________)",
        targetHanzi = "如此",
        targetPinyin = "rúcǐ",
        correctAnswer = "ruci",
        keyboardKeys = listOf("r", "u", "c", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "如此"
    ),

    Exercise(
        id = "u138_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makhluk hidup / biologi",
        sentenceWithBlank = "生物 (________)",
        targetHanzi = "生物",
        targetPinyin = "shēngwù",
        correctAnswer = "shengwu",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "w", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "生物"
    ),

    Exercise(
        id = "u138_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从未 见过 如此 壮观 的 原始 森林 景色",
        targetPinyin = "Wǒ cóngwèi jiànguò rúcǐ zhuàngguān de yuánshǐ sēnlín jǐngsè",
        targetTranslation = "Saya belum pernah melihat pemandangan hutan purba yang sedemikian megah.",
        options = listOf(
            "Saya belum pernah melihat pemandangan hutan purba yang sedemikian megah.",
            "Saya selalu membawa botol air minum sendiri setiap kali pergi ke kantor.",
            "Saya berencana mengunjungi museum sejarah kota bersama teman akhir pekan ini.",
            "Saya suka mendengarkan musik klasik pelan saat membaca buku di ruang tamu."
        ),
        correctAnswer = "Saya belum pernah melihat pemandangan hutan purba yang sedemikian megah.",
        audioToSpeak = "我从未见过如此壮观的原始森林景色。"
    ),

    Exercise(
        id = "u138_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热带 雨林 为 无数 珍稀 生物 提供 了 温暖 的 家园",
        targetPinyin = "Rèdài yǔlín wèi wúshù zhēnxī shēngwù tígōng le wēnnuǎn de jiāyuán",
        targetTranslation = "Hutan hujan tropis menyediakan rumah yang hangat bagi tak terhitung makhluk hidup langka.",
        options = listOf(
            "Hutan hujan tropis menyediakan rumah yang hangat bagi tak terhitung makhluk hidup langka.",
            "Perpustakaan kota menyediakan ruang baca yang tenang bagi seluruh pelajar setiap hari.",
            "Pasar pagi menyediakan sayuran segar dan buah lokal dengan harga yang terjangkau.",
            "Stasiun kereta cepat menyediakan ruang tunggu yang luas dan nyaman bagi penumpang."
        ),
        correctAnswer = "Hutan hujan tropis menyediakan rumah yang hangat bagi tak terhitung makhluk hidup langka.",
        audioToSpeak = "热带雨林为无数珍稀生物提供了温暖的家园。"
    ),

    Exercise(
        id = "u138_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保护 生物 多样性 对 维持 地球 生态 平衡 至关重要",
        targetPinyin = "Bǎohù shēngwù duōyàngxìng duì wéichí dìqiú shēngtài pínghéng zhìguānzhòngyào",
        targetTranslation = "Melindungi keanekaragaman makhluk hidup sangat penting untuk menjaga keseimbangan ekosistem bumi.",
        sentenceWithBlank = "Melindungi keanekaragaman ________ sangat penting untuk menjaga keseimbangan ekosistem bumi.",
        options = listOf("makhluk hidup", "kayu", "shio", "kabupaten"),
        correctAnswer = "makhluk hidup",
        audioToSpeak = "保护生物多样性对维持地球生态平衡至关重要。"
    ),

    Exercise(
        id = "u138_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak disangka bunga di pegunungan ini bisa mekar sedemikian indah.",
        targetHanzi = "没想到 山上 的 花 开得 如此 灿烂",
        targetPinyin = "Méixiǎngdào shānshàng de huā kāide rúcǐ cànlàn",
        wordChips = listOf("没想到:Méixiǎngdào", "山上:shānshàng", "的:de", "花:huā", "开得:kāide", "如此:rúcǐ", "灿烂:cànlàn"),
        correctAnswer = "没想到,山上,的,花,开得,如此,灿烂",
        illustrationRes = 0,
        audioToSpeak = "没想到山上的花开得如此灿烂。"
    ),

    Exercise(
        id = "u138_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua makhluk hidup di bumi membutuhkan air dan sinar matahari.",
        targetHanzi = "地球 上 的 生物 都 需要 水 和 阳光",
        targetPinyin = "Dìqiú shàng de shēngwù dōu xūyào shuǐ hé yángguāng",
        wordChips = listOf("地球:Dìqiú", "上:shàng", "的:de", "生物:shēngwù", "都:dōu", "需要:xūyào", "水:shuǐ", "和:hé", "阳光:yángguāng"),
        correctAnswer = "地球,上,的,生物,都,需要,水,和,阳光",
        audioToSpeak = "地球上的生物都需要水和阳光。"
    )
)
