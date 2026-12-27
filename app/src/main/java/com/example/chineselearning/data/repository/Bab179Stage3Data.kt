package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage3Part1Exercises = listOf(
    Exercise(
        id = "u179_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        targetTranslation = "SIM (surat izin mengemudi)",
        correctAnswer = "SIM (surat izin mengemudi)",
        audioToSpeak = "驾照",
        pictureOptions = listOf(
            PictureOption("u179_s3_p1_opt1_1", "SIM (surat izin mengemudi)", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u179_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u179_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "较",
        targetPinyin = "jiào",
        targetTranslation = "agak / relatif",
        correctAnswer = "agak / relatif",
        audioToSpeak = "较",
        pictureOptions = listOf(
            PictureOption("u179_s3_p1_opt2_1", "agak / relatif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u179_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s3_p1_m3_1", "驾照", "jiàzhào", "SIM (surat izin mengemudi)"),
            MatchPairItem("u179_s3_p1_m3_2", "较", "jiào", "agak / relatif"),
            MatchPairItem("u179_s3_p1_m3_3", "类似", "lèisì", "serupa / mirip"),
            MatchPairItem("u179_s3_p1_m3_4", "难度", "nándù", "tingkat kesulitan")
        )
    ),

    Exercise(
        id = "u179_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SIM (surat izin mengemudi)",
        sentenceWithBlank = "驾照 (________)",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        correctAnswer = "jiazhao",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "驾照"
    ),

    Exercise(
        id = "u179_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agak / relatif",
        sentenceWithBlank = "较 (________)",
        targetHanzi = "较",
        targetPinyin = "jiào",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "较"
    ),

    Exercise(
        id = "u179_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 暑假 我 打算 报 驾校 考 驾照 。",
        targetPinyin = "Jīnnián shǔjià wǒ dǎsuàn bào jiàxiào kǎo jiàzhào .",
        targetTranslation = "Liburan musim panas tahun ini saya berencana daftar sekolah mengemudi untuk ujian SIM.",
        correctAnswer = "Liburan musim panas tahun ini saya berencana daftar sekolah mengemudi untuk ujian SIM.",
        audioToSpeak = "今年暑假我打算报驾校考驾照。",
        options = listOf(
            "Liburan musim panas tahun ini saya berencana daftar sekolah mengemudi untuk ujian SIM.",
            "Cuaca hari ini relatif sejuk dibandingkan kemarin.",
            "Saya pernah mengalami situasi yang serupa tahun lalu.",
            "Tingkat kesulitan ujian kali ini sedikit lebih tinggi."
        )
    ),

    Exercise(
        id = "u179_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 气温 较 昨天 下降 了 三 度 。",
        targetPinyin = "Jīntiān de qìwēn jiào zuótiān xiàjiàng le sān dù .",
        targetTranslation = "Suhu udara hari ini turun tiga derajat dibanding kemarin.",
        correctAnswer = "Suhu udara hari ini turun tiga derajat dibanding kemarin.",
        illustrationRes = 0,
        audioToSpeak = "今天的气温较昨天下降了三度。",
        options = listOf(
            "Suhu udara hari ini turun tiga derajat dibanding kemarin.",
            "Ia baru saja lulus ujian SIM minggu lalu.",
            "Kedua aplikasi ini memiliki fitur yang serupa.",
            "Soal bagian terakhir tingkat kesulitannya paling tinggi."
        )
    ),

    Exercise(
        id = "u179_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyetir keluar rumah pasti harus ingat membawa SIM.",
        targetHanzi = "开车 出门 一定 要 记得 带 驾照 。",
        targetPinyin = "Kāichē chūmén yídìng yào jìde dài jiàzhào .",
        wordChips = listOf("开车:Kāichē", "出门:chūmén", "一定:yídìng", "要:yào", "记得:jìde", "带:dài", "驾照:jiàzhào", "。:."),
        correctAnswer = "开车,出门,一定,要,记得,带,驾照,。",
        illustrationRes = 0,
        audioToSpeak = "开车出门一定要记得带驾照。"
    ),

    Exercise(
        id = "u179_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana restoran ini relatif tenang, cocok untuk mengobrol.",
        targetHanzi = "这家 餐厅 的 环境 较 安静 ， 适合 聊天 。",
        targetPinyin = "Zhèjiā cāntīng de huánjìng jiào ānjìng , shìhé liáotiān .",
        wordChips = listOf("这家:Zhèjiā", "餐厅:cāntīng", "的:de", "环境:huánjìng", "较:jiào", "安静:ānjìng", "，:,", "适合:shìhé", "聊天:liáotiān", "。:."),
        correctAnswer = "这家,餐厅,的,环境,较,安静,，,适合,聊天,。",
        audioToSpeak = "这家餐厅的环境较安静，适合聊天。"
    ),

    Exercise(
        id = "u179_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia butuh dua bulan untuk mendapatkan SIM dengan lancar.",
        targetHanzi = "他 花 了 两 个 月 顺利 拿到 了 驾照 。",
        targetPinyin = "Tā huā le liǎng ge yuè shùnlì nádào le jiàzhào .",
        wordChips = listOf("他:Tā", "花:huā", "了:le", "两:liǎng", "个:ge", "月:yuè", "顺利:shùnlì", "拿到:nádào", "了:le", "驾照:jiàzhào", "。:."),
        correctAnswer = "他,花,了,两,个,月,顺利,拿到,了,驾照,。",
        audioToSpeak = "他花了两个月顺利拿到了驾照。"
    )
)

val bab179Stage3Part2Exercises = listOf(
    Exercise(
        id = "u179_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        targetTranslation = "serupa / mirip",
        correctAnswer = "serupa / mirip",
        audioToSpeak = "类似",
        pictureOptions = listOf(
            PictureOption("u179_s3_p2_opt1_1", "serupa / mirip", "", R.drawable.art_rel_couple, true),
            PictureOption("u179_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u179_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难度",
        targetPinyin = "nándù",
        targetTranslation = "tingkat kesulitan",
        correctAnswer = "tingkat kesulitan",
        audioToSpeak = "难度",
        pictureOptions = listOf(
            PictureOption("u179_s3_p2_opt2_1", "tingkat kesulitan", "", R.drawable.art_log_question, true),
            PictureOption("u179_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s3_p2_m3_1", "驾照", "jiàzhào", "SIM (surat izin mengemudi)"),
            MatchPairItem("u179_s3_p2_m3_2", "较", "jiào", "agak / relatif"),
            MatchPairItem("u179_s3_p2_m3_3", "类似", "lèisì", "serupa / mirip"),
            MatchPairItem("u179_s3_p2_m3_4", "难度", "nándù", "tingkat kesulitan")
        )
    ),

    Exercise(
        id = "u179_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serupa / mirip",
        sentenceWithBlank = "类似 (________)",
        targetHanzi = "类似",
        targetPinyin = "lèisì",
        correctAnswer = "leisi",
        keyboardKeys = listOf("l", "e", "i", "s", "a", "o", "u", "n", "g", "h", "t", "m"),
        audioToSpeak = "类似"
    ),

    Exercise(
        id = "u179_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kesulitan",
        sentenceWithBlank = "难度 (________)",
        targetHanzi = "难度",
        targetPinyin = "nándù",
        correctAnswer = "nandu",
        keyboardKeys = listOf("n", "a", "d", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "难度"
    ),

    Exercise(
        id = "u179_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 以前 也 遇到 过 类似 的 问题 。",
        targetPinyin = "Wǒ yǐqián yě yùdào guo lèisì de wèntí .",
        targetTranslation = "Saya sebelumnya juga pernah menghadapi masalah serupa.",
        correctAnswer = "Saya sebelumnya juga pernah menghadapi masalah serupa.",
        audioToSpeak = "我以前也遇到过类似的问题。",
        options = listOf(
            "Saya sebelumnya juga pernah menghadapi masalah serupa.",
            "Tingkat kesulitan pendakian gunung ini cocok untuk pemula.",
            "Jangan lupa perpanjang SIM sebelum masa berlakunya habis.",
            "Harga barang di toko ini relatif terjangkau."
        )
    ),

    Exercise(
        id = "u179_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "随着 级别 提高 ， 听力 题 的 难度 也 增加 了 。",
        targetPinyin = "Suízhe jíbié tígāo , tīnglì tí de nándù yě zēngjiā le .",
        targetTranslation = "Seiring naiknya level, tingkat kesulitan soal mendengar juga bertambah.",
        correctAnswer = "Seiring naiknya level, tingkat kesulitan soal mendengar juga bertambah.",
        illustrationRes = 0,
        audioToSpeak = "随着级别提高，听力题的难度也增加了。",
        options = listOf(
            "Seiring naiknya level, tingkat kesulitan soal mendengar juga bertambah.",
            "Banyak kota besar menghadapi kemacetan yang serupa.",
            "Ia sudah memiliki SIM selama lima tahun.",
            "Kualitas produk ini relatif stabil dari waktu ke waktu."
        )
    ),

    Exercise(
        id = "u179_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tema kedua film ini sangat serupa.",
        targetHanzi = "这 两 部 电影 的 题材 非常 类似 。",
        targetPinyin = "Zhè liǎng bù diànyǐng de tícái fēicháng lèisì .",
        wordChips = listOf("这:Zhè", "两:liǎng", "部:bù", "电影:diànyǐng", "的:de", "题材:tícái", "非常:fēicháng", "类似:lèisì", "。:."),
        correctAnswer = "这,两,部,电影,的,题材,非常,类似,。",
        illustrationRes = 0,
        audioToSpeak = "这两部电影的题材非常类似。"
    ),

    Exercise(
        id = "u179_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tugas ini memang ada tingkat kesulitannya, tetapi kami yakin bisa menyelesaikannya.",
        targetHanzi = "这 项 任务 虽然 有 难度 ， 但 我们 有 信心 完成 。",
        targetPinyin = "Zhè xiàng rènwu suīrán yǒu nándù , dàn wǒmen yǒu xìnxīn wánchéng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "任务:rènwu", "虽然:suīrán", "有:yǒu", "难度:nándù", "，:,", "但:dàn", "我们:wǒmen", "有:yǒu", "信心:xìnxīn", "完成:wánchéng", "。:."),
        correctAnswer = "这,项,任务,虽然,有,难度,，,但,我们,有,信心,完成,。",
        audioToSpeak = "这项任务虽然有难度，但我们有信心完成。"
    ),

    Exercise(
        id = "u179_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Disarankan semuanya mulai dulu dari latihan dengan tingkat kesulitan lebih rendah.",
        targetHanzi = "建议 大家 先 从 难度 较低 的 练习 开始 。",
        targetPinyin = "Jiànyì dàjiā xiān cóng nándù jiàodī de liànxí kāishǐ .",
        wordChips = listOf("建议:Jiànyì", "大家:dàjiā", "先:xiān", "从:cóng", "难度:nándù", "较低:jiàodī", "的:de", "练习:liànxí", "开始:kāishǐ", "。:."),
        correctAnswer = "建议,大家,先,从,难度,较低,的,练习,开始,。",
        audioToSpeak = "建议大家先从难度较低的练习开始。"
    )
)
