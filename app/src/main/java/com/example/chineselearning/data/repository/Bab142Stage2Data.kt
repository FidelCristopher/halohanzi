package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 142 (New HSK 5) — Stage 2: 独特, 返回, 各自, 功能
val bab142Stage2Part1Exercises = listOf(
    Exercise(
        id = "u142_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独特",
        targetPinyin = "dútè",
        targetTranslation = "unik / khas",
        correctAnswer = "unik / khas",
        audioToSpeak = "独特",
        pictureOptions = listOf(
            PictureOption("u142_s2_p1_q1_o_1", "unik / khas", "", R.drawable.art_hobby_painting, true),
            PictureOption("u142_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s2_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u142_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "返回",
        targetPinyin = "fǎnhuí",
        targetTranslation = "kembali / pulang",
        correctAnswer = "kembali / pulang",
        audioToSpeak = "返回",
        pictureOptions = listOf(
            PictureOption("u142_s2_p1_q2_o_1", "kembali / pulang", "", R.drawable.art_trans_go, true),
            PictureOption("u142_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s2_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s2_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u142_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s2_p1_q3_1", "独特", "dútè", "unik / khas"),
            MatchPairItem("u142_s2_p1_q3_2", "返回", "fǎnhuí", "kembali"),
            MatchPairItem("u142_s2_p1_q3_3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u142_s2_p1_q3_4", "安全", "ānquán", "selamat")
        )
    ),

    Exercise(
        id = "u142_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unik / khas",
        sentenceWithBlank = "独特 (________)",
        targetHanzi = "独特",
        targetPinyin = "dútè",
        correctAnswer = "dute",
        keyboardKeys = listOf("d", "u", "t", "e", "a", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "独特"
    ),

    Exercise(
        id = "u142_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali / pulang",
        sentenceWithBlank = "返回 (________)",
        targetHanzi = "返回",
        targetPinyin = "fǎnhuí",
        correctAnswer = "fanhui",
        keyboardKeys = listOf("f", "a", "n", "h", "u", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "返回"
    ),

    Exercise(
        id = "u142_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 生态 小镇 拥有 独特 的 木质 建筑 风格 和 自然 风光",
        targetPinyin = "Zhè zuò shēngtài xiǎozhèn yōngyǒu dútè de mùzhì jiànzhù fēnggé hé zìrán fēngguāng",
        targetTranslation = "Kota kecil ekologi ini memiliki gaya arsitektur kayu yang unik dan pemandangan alam.",
        options = listOf(
            "Kota kecil ekologi ini memiliki gaya arsitektur kayu yang unik dan pemandangan alam.",
            "Restoran keluarga di pusat kota ini buka setiap hari mulai pukul sepuluh pagi.",
            "Kereta bawah tanah jalur baru ini memudahkan warga menuju bandara lebih cepat.",
            "Perpustakaan daerah ini mengadakan kelas membaca bersama untuk anak-anak setiap Sabtu."
        ),
        correctAnswer = "Kota kecil ekologi ini memiliki gaya arsitektur kayu yang unik dan pemandangan alam.",
        audioToSpeak = "这座生态小镇拥有独特的木质建筑风格和自然风光。"
    ),

    Exercise(
        id = "u142_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天快 黑 了 登山 队伍 决定 原路 返回 山脚 营地",
        targetPinyin = "Tiānkuài hēi le dēngshān duìwu juédìng yuánlù fǎnhuí shānjiǎo yíngdì",
        targetTranslation = "Hari hampir gelap, rombongan pendaki memutuskan kembali lewat jalur semula ke perkemahan kaki gunung.",
        options = listOf(
            "Hari hampir gelap, rombongan pendaki memutuskan kembali lewat jalur semula ke perkemahan kaki gunung.",
            "Pagi sangat cerah, para siswa berkumpul di lapangan sekolah untuk senam bersama.",
            "Hujan baru reda, petani segera memeriksa saluran irigasi di pinggir sawah.",
            "Makan siang selesai, seluruh peserta seminar kembali masuk ke ruang konferensi."
        ),
        correctAnswer = "Hari hampir gelap, rombongan pendaki memutuskan kembali lewat jalur semula ke perkemahan kaki gunung.",
        audioToSpeak = "天快黑了登山队伍决定原路返回山脚营地。"
    ),

    Exercise(
        id = "u142_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每 一 种 野生 植物 在 生态 链 中 都 有 其 独特 的 作用",
        targetPinyin = "Měi yì zhǒng yěshēng zhíwù zài shēngtài liàn zhōng dōu yǒu qí dútè de zuòyòng",
        targetTranslation = "Setiap jenis tumbuhan liar memiliki peran yang unik di dalam rantai ekologi.",
        sentenceWithBlank = "Setiap jenis tumbuhan liar memiliki peran yang ________ di dalam rantai ekologi.",
        options = listOf("unik", "ragu-ragu", "bebas", "hijau"),
        correctAnswer = "unik",
        audioToSpeak = "每一种野生植物在生态链中都有其独特的作用。"
    ),

    Exercise(
        id = "u142_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Burung-burung migran kembali ke utara setiap musim semi tiba.",
        targetHanzi = "春天 候鸟 会 准时 返回 北方",
        targetPinyin = "Chūntiān hòuniǎo huì zhǔnshí fǎnhuí běifāng",
        wordChips = listOf("春天:Chūntiān", "候鸟:hòuniǎo", "会:huì", "准时:zhǔnshí", "返回:fǎnhuí", "北方:běifāng"),
        correctAnswer = "春天,候鸟,会,准时,返回,北方",
        illustrationRes = 0,
        audioToSpeak = "春天候鸟会准时返回北方。"
    ),

    Exercise(
        id = "u142_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa ini memiliki kerajinan bambu yang sangat unik dan indah.",
        targetHanzi = "这个 村子 的 竹编 工艺 非常 独特",
        targetPinyin = "Zhège cūnzi de zhúbiān gōngyì fēicháng dútè",
        wordChips = listOf("这个:Zhège", "村子:cūnzi", "的:de", "竹编:zhúbiān", "工艺:gōngyì", "非常:fēicháng", "独特:dútè"),
        correctAnswer = "这个,村子,的,竹编,工艺,非常,独特",
        audioToSpeak = "这个村子的竹编工艺非常独特。"
    )
)

val bab142Stage2Part2Exercises = listOf(
    Exercise(
        id = "u142_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "各自",
        pictureOptions = listOf(
            PictureOption("u142_s2_p2_q1_o_1", "masing-masing", "", R.drawable.art_two_friends, true),
            PictureOption("u142_s2_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s2_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s2_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u142_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功能",
        targetPinyin = "gōngnéng",
        targetTranslation = "fungsi / fitur",
        correctAnswer = "fungsi / fitur",
        audioToSpeak = "功能",
        pictureOptions = listOf(
            PictureOption("u142_s2_p2_q2_o_1", "fungsi / fitur", "", R.drawable.art_digi_internet, true),
            PictureOption("u142_s2_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s2_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u142_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s2_p2_q3_1", "各自", "gèzì", "masing-masing"),
            MatchPairItem("u142_s2_p2_q3_2", "功能", "gōngnéng", "fungsi / fitur"),
            MatchPairItem("u142_s2_p2_q3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u142_s2_p2_q3_4", "分工", "fēngōng", "pembagian tugas")
        )
    ),

    Exercise(
        id = "u142_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing",
        sentenceWithBlank = "各自 (________)",
        targetHanzi = "各自",
        targetPinyin = "gèzì",
        correctAnswer = "gezi",
        keyboardKeys = listOf("g", "e", "z", "i", "a", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "各自"
    ),

    Exercise(
        id = "u142_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fungsi / fitur",
        sentenceWithBlank = "功能 (________)",
        targetHanzi = "功能",
        targetPinyin = "gōngnéng",
        correctAnswer = "gongneng",
        keyboardKeys = listOf("g", "o", "n", "e", "a", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "功能"
    ),

    Exercise(
        id = "u142_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 各自 带 上 环保 购物袋 去 菜市场 买菜 非常 方便",
        targetPinyin = "Dàjiā gèzì dài shàng huánbǎo gòuwùdài qù càishìchǎng mǎicài fēicháng fāngbiàn",
        targetTranslation = "Semua orang masing-masing membawa tas belanja ramah lingkungan ke pasar sayur, sangat praktis.",
        options = listOf(
            "Semua orang masing-masing membawa tas belanja ramah lingkungan ke pasar sayur, sangat praktis.",
            "Semua penumpang duduk dengan tenang menikmati pemandangan pegunungan dari jendela kereta.",
            "Semua siswa bertepuk tangan meriah menyambut penampilan paduan suara sekolah pagi ini.",
            "Semua warga berkumpul di balai desa untuk merayakan hasil panen yang melimpah."
        ),
        correctAnswer = "Semua orang masing-masing membawa tas belanja ramah lingkungan ke pasar sayur, sangat praktis.",
        audioToSpeak = "大家各自带上环保购物袋去菜市场买菜非常方便。"
    ),

    Exercise(
        id = "u142_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 环保 垃圾桶 具备 自动 分类 和 除味 两 项 实用 功能",
        targetPinyin = "Zhè kuǎn huánbǎo lājītǒng jùbèi zìdòng fēnlèi hé chúwèi liǎng xiàng shíyòng gōngnéng",
        targetTranslation = "Tempat sampah ramah lingkungan ini memiliki dua fungsi praktis: pemilahan otomatis dan penghilang bau.",
        options = listOf(
            "Tempat sampah ramah lingkungan ini memiliki dua fungsi praktis: pemilahan otomatis dan penghilang bau.",
            "Kamus saku bahasa Mandarin ini memiliki contoh kalimat sehari-hari yang mudah dipahami.",
            "Jaket olahraga ringan ini sangat nyaman dipakai saat berlari pagi di udara sejuk.",
            "Kedai kopi baru di dekat taman ini menyediakan area duduk luar ruangan yang asri."
        ),
        correctAnswer = "Tempat sampah ramah lingkungan ini memiliki dua fungsi praktis: pemilahan otomatis dan penghilang bau.",
        audioToSpeak = "这款环保垃圾桶具备自动分类和除味两项实用功能。"
    ),

    Exercise(
        id = "u142_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "湿地 具有 蓄水 防洪 和 净化 水质 的 重要 生态 功能",
        targetPinyin = "Shīdì jùyǒu xùshuǐ fánghóng hé jìnghuà shuǐzhì de zhòngyào shēngtài gōngnéng",
        targetTranslation = "Lahan basah memiliki fungsi ekologi penting untuk menampung air, mencegah banjir, dan menjernihkan air.",
        sentenceWithBlank = "Lahan basah memiliki ________ ekologi penting untuk menampung air, mencegah banjir, dan menjernihkan air.",
        options = listOf("fungsi", "sifat", "tahap", "kebebasan"),
        correctAnswer = "fungsi",
        audioToSpeak = "湿地具有蓄水防洪和净化水质的重要生态功能。"
    ),

    Exercise(
        id = "u142_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para relawan menyelesaikan tugas bersih-bersih masing-masing dengan rapi.",
        targetHanzi = "志愿者 们 各自 负责 一 片 区域",
        targetPinyin = "Zhìyuànzhě men gèzì fùzé yí piàn qūyù",
        wordChips = listOf("志愿者:Zhìyuànzhě", "们:men", "各自:gèzì", "负责:fùzé", "一:yí", "片:piàn", "区域:qūyù"),
        correctAnswer = "志愿者,们,各自,负责,一,片,区域",
        illustrationRes = 0,
        audioToSpeak = "志愿者们各自负责一片区域。"
    ),

    Exercise(
        id = "u142_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel pintar ini memiliki fitur penghemat baterai otomatis.",
        targetHanzi = "这 部 手机 有 自动 省电 功能",
        targetPinyin = "Zhè bù shǒujī yǒu zìdòng shěngdiàn gōngnéng",
        wordChips = listOf("这:Zhè", "部:bù", "手机:shǒujī", "有:yǒu", "自动:zìdòng", "省电:shěngdiàn", "功能:gōngnéng"),
        correctAnswer = "这,部,手机,有,自动,省电,功能",
        audioToSpeak = "这部手机有自动省电功能。"
    )
)
