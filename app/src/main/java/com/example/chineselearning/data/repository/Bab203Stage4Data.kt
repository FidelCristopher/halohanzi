package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage4Part1Exercises = listOf(
    Exercise(
        id = "u203_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "示范",
        targetPinyin = "shìfàn",
        targetTranslation = "mencontohkan / demonstrasi",
        correctAnswer = "mencontohkan / demonstrasi",
        audioToSpeak = "示范",
        pictureOptions = listOf(
            PictureOption("u203_s4_p1_opt1_1", "mencontohkan / demonstrasi", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u203_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u203_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u203_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公认",
        targetPinyin = "gōngrèn",
        targetTranslation = "diakui secara umum",
        correctAnswer = "diakui secara umum",
        audioToSpeak = "公认",
        pictureOptions = listOf(
            PictureOption("u203_s4_p1_opt2_1", "diakui secara umum", "", R.drawable.art_digi_internet, true),
            PictureOption("u203_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u203_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u203_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u203_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s4_p1_m3_1", "示范", "shìfàn", "mencontohkan / demonstrasi"),
            MatchPairItem("u203_s4_p1_m3_2", "公认", "gōngrèn", "diakui secara umum"),
            MatchPairItem("u203_s4_p1_m3_3", "陪同", "péitóng", "mendampingi / menemani")
        )
    ),

    Exercise(
        id = "u203_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencontohkan / demonstrasi",
        sentenceWithBlank = "示范 (________)",
        targetHanzi = "示范",
        targetPinyin = "shìfàn",
        correctAnswer = "shifan",
        keyboardKeys = listOf("s", "h", "i", "f", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "示范"
    ),

    Exercise(
        id = "u203_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diakui secara umum",
        sentenceWithBlank = "公认 (________)",
        targetHanzi = "公认",
        targetPinyin = "gōngrèn",
        correctAnswer = "gongren",
        keyboardKeys = listOf("g", "o", "n", "r", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "公认"
    ),

    Exercise(
        id = "u203_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教练 先 为 大家 示范 了 标准 动作",
        targetPinyin = "Jiàoliàn xiān wèi dàjiā shìfàn le biāozhǔn dòngzuò",
        targetTranslation = "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
        correctAnswer = "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
        audioToSpeak = "教练先为大家示范了标准动作",
        options = listOf(
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan."
        )
    ),

    Exercise(
        id = "u203_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 大家 公认 的 优秀 班长",
        targetPinyin = "Tā shì dàjiā gōngrèn de yōuxiù bānzhǎng",
        targetTranslation = "Dia adalah ketua kelas unggul yang diakui semua orang.",
        correctAnswer = "Dia adalah ketua kelas unggul yang diakui semua orang.",
        illustrationRes = 0,
        audioToSpeak = "她是大家公认的优秀班长",
        options = listOf(
            "Dia adalah ketua kelas unggul yang diakui semua orang.",
            "Mohon guru mencontohkan sekali lagi pelafalan ini.",
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
            "Silakan tiba lebih awal agar bisa bersiap dengan baik."
        )
    ),

    Exercise(
        id = "u203_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
        targetHanzi = "教练 先 为 大家 示范 了 标准 动作",
        targetPinyin = "Jiàoliàn xiān wèi dàjiā shìfàn le biāozhǔn dòngzuò",
        wordChips = listOf("教练:Jiàoliàn", "先:xiān", "为:wèi", "大家:dàjiā", "示范:shìfàn", "了:le", "标准:biāozhǔn", "动作:dòngzuò"),
        correctAnswer = "教练,先,为,大家,示范,了,标准,动作",
        illustrationRes = 0,
        audioToSpeak = "教练先为大家示范了标准动作"
    ),

    Exercise(
        id = "u203_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah ketua kelas unggul yang diakui semua orang.",
        targetHanzi = "她 是 大家 公认 的 优秀 班长",
        targetPinyin = "Tā shì dàjiā gōngrèn de yōuxiù bānzhǎng",
        wordChips = listOf("她:Tā", "是:shì", "大家:dàjiā", "公认:gōngrèn", "的:de", "优秀:yōuxiù", "班长:bānzhǎng"),
        correctAnswer = "她,是,大家,公认,的,优秀,班长",
        audioToSpeak = "她是大家公认的优秀班长"
    )
)

val bab203Stage4Part2Exercises = listOf(
    Exercise(
        id = "u203_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公认",
        targetPinyin = "gōngrèn",
        targetTranslation = "diakui secara umum",
        correctAnswer = "diakui secara umum",
        audioToSpeak = "公认",
        pictureOptions = listOf(
            PictureOption("u203_s4_p2_opt1_1", "diakui secara umum", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u203_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u203_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪同",
        targetPinyin = "péitóng",
        targetTranslation = "mendampingi / menemani",
        correctAnswer = "mendampingi / menemani",
        audioToSpeak = "陪同",
        pictureOptions = listOf(
            PictureOption("u203_s4_p2_opt2_1", "mendampingi / menemani", "", R.drawable.art_eval_trophy, true),
            PictureOption("u203_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u203_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u203_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s4_p2_m3_1", "示范", "shìfàn", "mencontohkan / demonstrasi"),
            MatchPairItem("u203_s4_p2_m3_2", "公认", "gōngrèn", "diakui secara umum"),
            MatchPairItem("u203_s4_p2_m3_3", "陪同", "péitóng", "mendampingi / menemani")
        )
    ),

    Exercise(
        id = "u203_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diakui secara umum",
        sentenceWithBlank = "公认 (________)",
        targetHanzi = "公认",
        targetPinyin = "gōngrèn",
        correctAnswer = "gongren",
        keyboardKeys = listOf("g", "o", "n", "r", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "公认"
    ),

    Exercise(
        id = "u203_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendampingi / menemani",
        sentenceWithBlank = "陪同 (________)",
        targetHanzi = "陪同",
        targetPinyin = "péitóng",
        correctAnswer = "peitong",
        keyboardKeys = listOf("p", "e", "i", "t", "o", "n", "g", "a", "u", "h", "s", "l"),
        audioToSpeak = "陪同"
    ),

    Exercise(
        id = "u203_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 我 陪同 奶奶 去 医院 复查",
        targetPinyin = "Jīntiān wǒ péitóng nǎinai qù yīyuàn fùchá",
        targetTranslation = "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
        correctAnswer = "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
        audioToSpeak = "今天我陪同奶奶去医院复查",
        options = listOf(
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua."
        )
    ),

    Exercise(
        id = "u203_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 老师 再 示范 一 遍 这个 发音",
        targetPinyin = "Qǐng lǎoshī zài shìfàn yí biàn zhège fāyīn",
        targetTranslation = "Mohon guru mencontohkan sekali lagi pelafalan ini.",
        correctAnswer = "Mohon guru mencontohkan sekali lagi pelafalan ini.",
        illustrationRes = 0,
        audioToSpeak = "请老师再示范一遍这个发音",
        options = listOf(
            "Mohon guru mencontohkan sekali lagi pelafalan ini.",
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
            "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
            "Dokter dengan sabar menanyakan gejala pasien."
        )
    ),

    Exercise(
        id = "u203_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
        targetHanzi = "今天 我 陪同 奶奶 去 医院 复查",
        targetPinyin = "Jīntiān wǒ péitóng nǎinai qù yīyuàn fùchá",
        wordChips = listOf("今天:Jīntiān", "我:wǒ", "陪同:péitóng", "奶奶:nǎinai", "去:qù", "医院:yīyuàn", "复查:fùchá"),
        correctAnswer = "今天,我,陪同,奶奶,去,医院,复查",
        illustrationRes = 0,
        audioToSpeak = "今天我陪同奶奶去医院复查"
    ),

    Exercise(
        id = "u203_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon guru mencontohkan sekali lagi pelafalan ini.",
        targetHanzi = "请 老师 再 示范 一 遍 这个 发音",
        targetPinyin = "Qǐng lǎoshī zài shìfàn yí biàn zhège fāyīn",
        wordChips = listOf("请:Qǐng", "老师:lǎoshī", "再:zài", "示范:shìfàn", "一:yí", "遍:biàn", "这个:zhège", "发音:fāyīn"),
        correctAnswer = "请,老师,再,示范,一,遍,这个,发音",
        audioToSpeak = "请老师再示范一遍这个发音"
    )
)
