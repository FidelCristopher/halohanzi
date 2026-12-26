package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 128 (New HSK 5) — Stage 5: 舍不得, 适当, 疼痛, 违反
val bab128Stage5Part1Exercises = listOf(
    Exercise(
        id = "u128_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        targetTranslation = "tidak tega / berat hati",
        correctAnswer = "tidak tega / berat hati",
        audioToSpeak = "舍不得",
        pictureOptions = listOf(
            PictureOption("u128_s5_p1_q1_o_1", "tidak tega / berat hati", "", R.drawable.art_rel_care, true),
            PictureOption("u128_s5_p1_q1_o_2", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u128_s5_p1_q1_o_3", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u128_s5_p1_q1_o_4", "koper", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u128_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        targetTranslation = "secukupnya / tepat",
        correctAnswer = "secukupnya / tepat",
        audioToSpeak = "适当",
        pictureOptions = listOf(
            PictureOption("u128_s5_p1_q2_o_1", "secukupnya / tepat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s5_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u128_s5_p1_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u128_s5_p1_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u128_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s5_p1_q3_1", "舍不得", "shěbude", "tidak tega / berat hati"),
            MatchPairItem("u128_s5_p1_q3_2", "适当", "shìdàng", "secukupnya / tepat"),
            MatchPairItem("u128_s5_p1_q3_3", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u128_s5_p1_q3_4", "放松", "fàngsōng", "rileks / istirahat")
        )
    ),

    Exercise(
        id = "u128_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak tega / berat hati",
        sentenceWithBlank = "舍不得 (________)",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        correctAnswer = "shebude",
        keyboardKeys = listOf("s", "h", "e", "b", "u", "d", "a", "i", "o", "g", "j", "l"),
        audioToSpeak = "舍不得"
    ),

    Exercise(
        id = "u128_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secukupnya / tepat",
        sentenceWithBlank = "适当 (________)",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        correctAnswer = "shidang",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "n", "g", "e", "o", "u", "b", "j"),
        audioToSpeak = "适当"
    ),

    Exercise(
        id = "u128_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即将 离开 朝夕相处 的 老师 和 同学 我 真 舍不得",
        targetPinyin = "Jíjiāng líkāi zhāoxīxiāngchǔ de lǎoshī hé tóngxué wǒ zhēn shěbude",
        targetTranslation = "Sebentar lagi berpisah dengan guru dan teman sekelas yang selalu bersama, saya sungguh berat hati.",
        options = listOf(
            "Sebentar lagi berpisah dengan guru dan teman sekelas yang selalu bersama, saya sungguh berat hati.",
            "Sebentar lagi memulai pekerjaan baru di kota besar, saya merasa sangat antusias.",
            "Sebentar lagi memasuki musim semi yang hangat, bunga di taman mulai bermekaran.",
            "Sebentar lagi menyelesaikan proyek penelitian ini, seluruh tim merayakannya bersama."
        ),
        correctAnswer = "Sebentar lagi berpisah dengan guru dan teman sekelas yang selalu bersama, saya sungguh berat hati.",
        audioToSpeak = "即将离开朝夕相处的老师和同学我真舍不得。"
    ),

    Exercise(
        id = "u128_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 之余 适当 休息 与 放松 能 让 效率 更高",
        targetPinyin = "Xuéxí zhīyú shìdàng xiūxi yǔ fàngsōng néng ràng xiàolǜ gènggāo",
        targetTranslation = "Di sela belajar, istirahat dan rileks secukupnya membuat efisiensi semakin tinggi.",
        options = listOf(
            "Di sela belajar, istirahat dan rileks secukupnya membuat efisiensi semakin tinggi.",
            "Di awal pekan, menyusun daftar tugas harian membuat pekerjaan lebih terarah.",
            "Di musim hujan, membawa jaket tahan air membuat perjalanan jauh lebih nyaman.",
            "Di ruang kelas, mendengarkan dengan saksama membuat materi cepat dipahami."
        ),
        correctAnswer = "Di sela belajar, istirahat dan rileks secukupnya membuat efisiensi semakin tinggi.",
        audioToSpeak = "学习之余适当休息与放松能让效率更高。"
    ),

    Exercise(
        id = "u128_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "感冒 期间 应该 多 喝 温水 并 适当 减少 户外 活动",
        targetPinyin = "Gǎnmào qījiān yīnggāi duō hē wēnshuǐ bìng shìdàng jiǎnshǎo hùwài huódòng",
        targetTranslation = "Selama flu hendaknya banyak minum air hangat dan mengurangi aktivitas luar secukupnya.",
        sentenceWithBlank = "Selama flu hendaknya banyak minum air hangat dan mengurangi aktivitas luar ________.",
        options = listOf("secukupnya", "sebaliknya", "tidak pernah", "dengan lemah"),
        correctAnswer = "secukupnya",
        audioToSpeak = "感冒期间应该多喝温水并适当减少户外活动。"
    ),

    Exercise(
        id = "u128_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah tidak tega melihat saya bekerja lembur terlalu larut malam.",
        targetHanzi = "爸爸 舍不得 我 熬夜 太 辛苦",
        targetPinyin = "Bàba shěbude wǒ áoyè tài xīnkǔ",
        wordChips = listOf("爸爸:Bàba", "舍不得:shěbude", "我:wǒ", "熬夜:áoyè", "太:tài", "辛苦:xīnkǔ"),
        correctAnswer = "爸爸,舍不得,我,熬夜,太,辛苦",
        illustrationRes = 0,
        audioToSpeak = "爸爸舍不得我熬夜太辛苦。"
    ),

    Exercise(
        id = "u128_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berolahraga secukupnya setiap hari membuat tubuh tetap bugar.",
        targetHanzi = "每天 适当 锻炼 对 身体 很 好",
        targetPinyin = "Měitiān shìdàng duànliàn duì shēntǐ hěn hǎo",
        wordChips = listOf("每天:Měitiān", "适当:shìdàng", "锻炼:duànliàn", "对:duì", "身体:shēntǐ", "很:hěn", "好:hǎo"),
        correctAnswer = "每天,适当,锻炼,对,身体,很,好",
        audioToSpeak = "每天适当锻炼对身体很好。"
    )
)

val bab128Stage5Part2Exercises = listOf(
    Exercise(
        id = "u128_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼痛",
        targetPinyin = "téngtòng",
        targetTranslation = "rasa nyeri / sakit",
        correctAnswer = "rasa nyeri / sakit",
        audioToSpeak = "疼痛",
        pictureOptions = listOf(
            PictureOption("u128_s5_p2_q1_o_1", "rasa nyeri / sakit", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s5_p2_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u128_s5_p2_q1_o_3", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u128_s5_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u128_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违反",
        targetPinyin = "wéifǎn",
        targetTranslation = "melanggar",
        correctAnswer = "melanggar",
        audioToSpeak = "违反",
        pictureOptions = listOf(
            PictureOption("u128_s5_p2_q2_o_1", "melanggar", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s5_p2_q2_o_2", "membungkuk", "", R.drawable.art_etq_bow, false),
            PictureOption("u128_s5_p2_q2_o_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u128_s5_p2_q2_o_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u128_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s5_p2_q3_1", "疼痛", "téngtòng", "rasa nyeri / sakit"),
            MatchPairItem("u128_s5_p2_q3_2", "违反", "wéifǎn", "melanggar"),
            MatchPairItem("u128_s5_p2_q3_3", "缓解", "huǎnjiě", "meredakan"),
            MatchPairItem("u128_s5_p2_q3_4", "规定", "guīdìng", "peraturan")
        )
    ),

    Exercise(
        id = "u128_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasa nyeri / sakit",
        sentenceWithBlank = "疼痛 (________)",
        targetHanzi = "疼痛",
        targetPinyin = "téngtòng",
        correctAnswer = "tengtong",
        keyboardKeys = listOf("t", "e", "n", "g", "o", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "疼痛"
    ),

    Exercise(
        id = "u128_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanggar",
        sentenceWithBlank = "违反 (________)",
        targetHanzi = "违反",
        targetPinyin = "wéifǎn",
        correctAnswer = "weifan",
        keyboardKeys = listOf("w", "e", "i", "f", "a", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "违反"
    ),

    Exercise(
        id = "u128_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 关节 持续 疼痛 一定 要 及时 去 医院 检查",
        targetPinyin = "Rúguǒ guānjié chíxù téngtòng yídìng yào jíshí qù yīyuàn jiǎnchá",
        targetTranslation = "Jika sendi terasa nyeri terus-menerus, wajib segera pergi ke rumah sakit untuk diperiksa.",
        options = listOf(
            "Jika sendi terasa nyeri terus-menerus, wajib segera pergi ke rumah sakit untuk diperiksa.",
            "Jika cuaca sore cerah dan sejuk, mari kita berjalan santai di taman kota.",
            "Jika jadwal kereta berubah mendadak, petugas stasiun akan segera mengumumkannya.",
            "Jika bahan masakan kurang lengkap, kita bisa mampir ke pasar swalayan terdekat."
        ),
        correctAnswer = "Jika sendi terasa nyeri terus-menerus, wajib segera pergi ke rumah sakit untuk diperiksa.",
        audioToSpeak = "如果关节持续疼痛一定要及时去医院检查。"
    ),

    Exercise(
        id = "u128_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 医院 走廊 大声 喧哗 违反 了 公共 场所 规定",
        targetPinyin = "Zài yīyuàn zǒuláng dàshēng xuānhuá wéifǎn le gōnggòng chǎngsuǒ guīdìng",
        targetTranslation = "Berbicara keras di koridor rumah sakit melanggar peraturan tempat umum.",
        options = listOf(
            "Berbicara keras di koridor rumah sakit melanggar peraturan tempat umum.",
            "Mengantre dengan tertib di loket pendaftaran mencerminkan sikap sopan santun.",
            "Membuang sampah pada tempatnya menjaga kebersihan lingkungan sekitar kita.",
            "Mengenakan masker saat flu membantu melindungi orang lain dari penularan."
        ),
        correctAnswer = "Berbicara keras di koridor rumah sakit melanggar peraturan tempat umum.",
        audioToSpeak = "在医院走廊大声喧哗违反了公共场所规定。"
    ),

    Exercise(
        id = "u128_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "敷 上 热毛巾 以后 肩膀 的 疼痛 缓解 了 许多",
        targetPinyin = "Fū shang rèmáojīn yǐhòu jiānbǎng de téngtòng huǎnjiě le xǔduō",
        targetTranslation = "Setelah dikompres handuk hangat, rasa nyeri pada bahu berkurang banyak.",
        sentenceWithBlank = "Setelah dikompres handuk hangat, ________ pada bahu berkurang banyak.",
        options = listOf("rasa nyeri", "reaksi cepat", "kebiasaan", "peraturan"),
        correctAnswer = "rasa nyeri",
        audioToSpeak = "敷上热毛巾以后肩膀的疼痛缓解了许多。"
    ),

    Exercise(
        id = "u128_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pengendara wajib mematuhi dan tidak melanggar aturan lalu lintas.",
        targetHanzi = "开车 绝对 不 能 违反 交规",
        targetPinyin = "Kāichē juéduì bù néng wéifǎn jiāoguī",
        wordChips = listOf("开车:Kāichē", "绝对:juéduì", "不:bù", "能:néng", "违反:wéifǎn", "交规:jiāoguī"),
        correctAnswer = "开车,绝对,不,能,违反,交规",
        illustrationRes = 0,
        audioToSpeak = "开车绝对不能违反交规。"
    ),

    Exercise(
        id = "u128_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Obat kompres ini membantu meredakan rasa nyeri otot dengan cepat.",
        targetHanzi = "这 种 药膏 能 缓解 肌肉 疼痛",
        targetPinyin = "Zhè zhǒng yàogāo néng huǎnjiě jīròu téngtòng",
        wordChips = listOf("这:Zhè", "种:zhǒng", "药膏:yàogāo", "能:néng", "缓解:huǎnjiě", "肌肉:jīròu", "疼痛:téngtòng"),
        correctAnswer = "这,种,药膏,能,缓解,肌肉,疼痛",
        audioToSpeak = "这种药膏能缓解肌肉疼痛。"
    )
)
