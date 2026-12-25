package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 123 (New HSK 5) — Stage 1: 沉默, 发挥, 含, 脚步
val bab123Stage1Part1Exercises = listOf(
    Exercise(
        id = "u123_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉默",
        targetPinyin = "chénmò",
        targetTranslation = "diam / hening",
        correctAnswer = "diam / hening",
        audioToSpeak = "沉默",
        pictureOptions = listOf(
            PictureOption("u123_s1_p1_q1_o_1", "diam / hening", "", R.drawable.art_person_single, true),
            PictureOption("u123_s1_p1_q1_o_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u123_s1_p1_q1_o_3", "dua teman", "", R.drawable.art_two_friends, false),
            PictureOption("u123_s1_p1_q1_o_4", "perayaan", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u123_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发挥",
        targetPinyin = "fāhuī",
        targetTranslation = "mengoptimalkan / menyalurkan",
        correctAnswer = "mengoptimalkan / menyalurkan",
        audioToSpeak = "发挥",
        pictureOptions = listOf(
            PictureOption("u123_s1_p1_q2_o_1", "mengoptimalkan / menyalurkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u123_s1_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u123_s1_p1_q2_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u123_s1_p1_q2_o_4", "kamar mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u123_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s1_p1_q3_1", "沉默", "chénmò", "diam / hening"),
            MatchPairItem("u123_s1_p1_q3_2", "发挥", "fāhuī", "mengoptimalkan"),
            MatchPairItem("u123_s1_p1_q3_3", "特长", "tècháng", "keunggulan / bakat"),
            MatchPairItem("u123_s1_p1_q3_4", "片刻", "piànkè", "sejenak")
        )
    ),

    Exercise(
        id = "u123_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diam / hening",
        sentenceWithBlank = "沉默 (________)",
        targetHanzi = "沉默",
        targetPinyin = "chénmò",
        correctAnswer = "chenmo",
        keyboardKeys = listOf("c", "h", "e", "n", "m", "o", "a", "i", "u", "b", "d", "g"),
        audioToSpeak = "沉默"
    ),

    Exercise(
        id = "u123_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoptimalkan / menyalurkan",
        sentenceWithBlank = "发挥 (________)",
        targetHanzi = "发挥",
        targetPinyin = "fāhuī",
        correctAnswer = "fahui",
        keyboardKeys = listOf("f", "a", "h", "u", "i", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "发挥"
    ),

    Exercise(
        id = "u123_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完 这 段 感人 的 演讲 全场 陷入 了 片刻 沉默",
        targetPinyin = "Tīngwán zhè duàn gǎnrén de yǎnjiǎng quánchǎng xiànrù le piànkè chénmò",
        targetTranslation = "Usai mendengar pidato menyentuh itu, seluruh hadirin terdiam hening sejenak.",
        options = listOf(
            "Usai mendengar pidato menyentuh itu, seluruh hadirin terdiam hening sejenak.",
            "Usai menyantap makan malam, seluruh keluarga menonton film bersama di ruang tamu.",
            "Usai menyelesaikan pertandingan, kedua tim saling berjabat tangan di lapangan.",
            "Usai hujan reda di sore hari, pelangi indah muncul di atas langit barat."
        ),
        correctAnswer = "Usai mendengar pidato menyentuh itu, seluruh hadirin terdiam hening sejenak.",
        audioToSpeak = "听完这段感人的演讲全场陷入了片刻沉默。"
    ),

    Exercise(
        id = "u123_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 音乐会 让 年轻 演奏者 充分 发挥 了 才华",
        targetPinyin = "Zhè cì yīnyuèhuì ràng niánqīng yǎnzòuzhě chōngfèn fāhuī le cáihuá",
        targetTranslation = "Konser musik kali ini membuat para musisi muda menyalurkan bakatnya secara maksimal.",
        options = listOf(
            "Konser musik kali ini membuat para musisi muda menyalurkan bakatnya secara maksimal.",
            "Pameran foto kali ini menampilkan ratusan karya fotografer dari seluruh dunia.",
            "Perjalanan kereta kali ini melintasi pemandangan pegunungan yang sangat hijau.",
            "Pelatihan kerja kali ini membantu karyawan baru mengenal sistem perusahaan."
        ),
        correctAnswer = "Konser musik kali ini membuat para musisi muda menyalurkan bakatnya secara maksimal.",
        audioToSpeak = "这次音乐会让年轻演奏者充分发挥了才华。"
    ),

    Exercise(
        id = "u123_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 团队 合作 中 每 个 人 都 应 发挥 自己 的 优势",
        targetPinyin = "Zài tuánduì hézuò zhōng měi gè rén dōu yīng fāhuī zìjǐ de yōushì",
        targetTranslation = "Dalam kerja sama tim, setiap orang hendaknya mengoptimalkan keunggulannya sendiri.",
        sentenceWithBlank = "Dalam kerja sama tim, setiap orang hendaknya ________ keunggulannya sendiri.",
        options = listOf("mengoptimalkan", "menjemur", "mengelilingi", "membungkus"),
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "在团队合作中每个人都应发挥自己的优势。"
    ),

    Exercise(
        id = "u123_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berpikir mendalam, ia sering memilih duduk dalam keheningan.",
        targetHanzi = "思考 问题 时 他 喜欢 保持 沉默",
        targetPinyin = "Sīkǎo wèntí shí tā xǐhuan bǎochí chénmò",
        wordChips = listOf("思考:Sīkǎo", "问题:wèntí", "时:shí", "他:tā", "喜欢:xǐhuan", "保持:bǎochí", "沉默:chénmò"),
        correctAnswer = "思考,问题,时,他,喜欢,保持,沉默",
        illustrationRes = 0,
        audioToSpeak = "思考问题时他喜欢保持沉默。"
    ),

    Exercise(
        id = "u123_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tampil maksimal dan meraih hasil terbaik dalam lomba hari ini.",
        targetHanzi = "她 今天 在 比赛 中 发挥 出色",
        targetPinyin = "Tā jīntiān zài bǐsài zhōng fāhuī chūsè",
        wordChips = listOf("她:Tā", "今天:jīntiān", "在:zài", "比赛:bǐsài", "中:zhōng", "发挥:fāhuī", "出色:chūsè"),
        correctAnswer = "她,今天,在,比赛,中,发挥,出色",
        audioToSpeak = "她今天在比赛中发挥出色。"
    )
)

val bab123Stage1Part2Exercises = listOf(
    Exercise(
        id = "u123_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含",
        targetPinyin = "hán",
        targetTranslation = "mengandung",
        correctAnswer = "mengandung",
        audioToSpeak = "含",
        pictureOptions = listOf(
            PictureOption("u123_s1_p2_q1_o_1", "mengandung", "", R.drawable.art_food_tea, true),
            PictureOption("u123_s1_p2_q1_o_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s1_p2_q1_o_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s1_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u123_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚步",
        targetPinyin = "jiǎobù",
        targetTranslation = "langkah kaki",
        correctAnswer = "langkah kaki",
        audioToSpeak = "脚步",
        pictureOptions = listOf(
            PictureOption("u123_s1_p2_q2_o_1", "langkah kaki", "", R.drawable.art_sport_running, true),
            PictureOption("u123_s1_p2_q2_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u123_s1_p2_q2_o_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u123_s1_p2_q2_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u123_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s1_p2_q3_1", "含", "hán", "mengandung"),
            MatchPairItem("u123_s1_p2_q3_2", "脚步", "jiǎobù", "langkah kaki"),
            MatchPairItem("u123_s1_p2_q3_3", "维生素", "wéishēngsù", "vitamin"),
            MatchPairItem("u123_s1_p2_q3_4", "轻快", "qīngkuài", "ringan & ceria")
        )
    ),

    Exercise(
        id = "u123_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandung",
        sentenceWithBlank = "含 (________)",
        targetHanzi = "含",
        targetPinyin = "hán",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "含"
    ),

    Exercise(
        id = "u123_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langkah kaki",
        sentenceWithBlank = "脚步 (________)",
        targetHanzi = "脚步",
        targetPinyin = "jiǎobù",
        correctAnswer = "jiaobu",
        keyboardKeys = listOf("j", "i", "a", "o", "b", "u", "e", "d", "g", "h", "l", "m"),
        audioToSpeak = "脚步"
    ),

    Exercise(
        id = "u123_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新鲜 柑橘 和 绿叶 蔬菜 中 含 丰富 的 维生素",
        targetPinyin = "Xīnxiān gānjú hé lǜyè shūcài zhōng hán fēngfù de wéishēngsù",
        targetTranslation = "Jeruk segar dan sayuran berdaun hijau mengandung vitamin yang melimpah.",
        options = listOf(
            "Jeruk segar dan sayuran berdaun hijau mengandung vitamin yang melimpah.",
            "Kamar hotel lantai atas memiliki jendela lebar menghadap laut biru.",
            "Buku panduan wisata ini memuat peta lengkap lokasi bersejarah kota.",
            "Ruang belajar rumah ini dilengkapi pencahayaan alami yang sangat baik."
        ),
        correctAnswer = "Jeruk segar dan sayuran berdaun hijau mengandung vitamin yang melimpah.",
        audioToSpeak = "新鲜柑橘和绿叶蔬菜中含丰富的维生素。"
    ),

    Exercise(
        id = "u123_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "放慢 忙碌 的 脚步 才能 细细 感受 生活 的 美好",
        targetPinyin = "Fàngmàn mánglù de jiǎobù cáinéng xìxì gǎnshòu shēnghuó de měihǎo",
        targetTranslation = "Memperlambat langkah kesibukan barulah membuat kita dapat menikmati indahnya hidup.",
        options = listOf(
            "Memperlambat langkah kesibukan barulah membuat kita dapat menikmati indahnya hidup.",
            "Mempercepat proses pendaftaran barulah membuat antrean pengunjung lebih tertib.",
            "Menyiapkan rencana sejak awal barulah membuat perjalanan liburan berjalan mulus.",
            "Membiasakan membaca setiap malam barulah membuat kosakata kita makin luas."
        ),
        correctAnswer = "Memperlambat langkah kesibukan barulah membuat kita dapat menikmati indahnya hidup.",
        audioToSpeak = "放慢忙碌的脚步才能细细感受生活的美好。"
    ),

    Exercise(
        id = "u123_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 的 脚步 悄悄 来临 枝头 冒出 了 新绿",
        targetPinyin = "Chūntiān de jiǎobù qiāoqiāo láilín zhītóu màochū le xīnlǜ",
        targetTranslation = "Langkah musim semi tiba diam-diam, pucuk dahan menumbuhkan daun hijau baru.",
        sentenceWithBlank = "________ musim semi tiba diam-diam, pucuk dahan menumbuhkan daun hijau baru.",
        options = listOf("Langkah", "Mainan", "Pakar", "Warga"),
        correctAnswer = "Langkah",
        audioToSpeak = "春天的脚步悄悄来临枝头冒出了新绿。"
    ),

    Exercise(
        id = "u123_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minuman teh herbal ini tidak mengandung gula tambahan sama sekali.",
        targetHanzi = "这款 花茶 不 含 任何 糖分",
        targetPinyin = "Zhèkuǎn huāchá bù hán rènhé tángfèn",
        wordChips = listOf("这款:Zhèkuǎn", "花茶:huāchá", "不:bù", "含:hán", "任何:rènhé", "糖分:tángfèn"),
        correctAnswer = "这款,花茶,不,含,任何,糖分",
        illustrationRes = 0,
        audioToSpeak = "这款花茶不含任何糖分。"
    ),

    Exercise(
        id = "u123_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia berjalan pulang dengan langkah kaki yang ringan dan gembira.",
        targetHanzi = "她 迈着 轻快 的 脚步 回家",
        targetPinyin = "Tā màizhe qīngkuài de jiǎobù huíjiā",
        wordChips = listOf("她:Tā", "迈着:màizhe", "轻快:qīngkuài", "的:de", "脚步:jiǎobù", "回家:huíjiā"),
        correctAnswer = "她,迈着,轻快,的,脚步,回家",
        audioToSpeak = "她迈着轻快的脚步回家。"
    )
)
