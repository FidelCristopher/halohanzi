package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage4Part1Exercises = listOf(
    Exercise(
        id = "u172_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留言",
        targetPinyin = "liúyán",
        targetTranslation = "meninggalkan pesan",
        correctAnswer = "meninggalkan pesan",
        audioToSpeak = "留言",
        pictureOptions = listOf(
            PictureOption("u172_s4_p1_opt1_1", "meninggalkan pesan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u172_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u172_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u172_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        targetTranslation = "pola / mode",
        correctAnswer = "pola / mode",
        audioToSpeak = "模式",
        pictureOptions = listOf(
            PictureOption("u172_s4_p1_opt2_1", "pola / mode", "", R.drawable.art_edu_classroom, true),
            PictureOption("u172_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u172_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s4_p1_m3_1", "留言", "liúyán", "meninggalkan pesan"),
            MatchPairItem("u172_s4_p1_m3_2", "模式", "móshì", "pola / mode"),
            MatchPairItem("u172_s4_p1_m3_3", "双方", "shuāngfāng", "kedua belah pihak"),
            MatchPairItem("u172_s4_p1_m3_4", "缩短", "suōduǎn", "mempersingkat")
        )
    ),

    Exercise(
        id = "u172_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan pesan",
        sentenceWithBlank = "留言 (________)",
        targetHanzi = "留言",
        targetPinyin = "liúyán",
        correctAnswer = "liuyan",
        keyboardKeys = listOf("l", "i", "u", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "留言"
    ),

    Exercise(
        id = "u172_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pola / mode",
        sentenceWithBlank = "模式 (________)",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        correctAnswer = "moshi",
        keyboardKeys = listOf("m", "o", "s", "h", "i", "a", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "模式"
    ),

    Exercise(
        id = "u172_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 我 没 接 电话 ， 请 给 我 留言 。",
        targetPinyin = "Rúguǒ wǒ méi jiē diànhuà , qǐng gěi wǒ liúyán .",
        targetTranslation = "Kalau saya tidak mengangkat telepon, tolong tinggalkan pesan.",
        correctAnswer = "Kalau saya tidak mengangkat telepon, tolong tinggalkan pesan.",
        audioToSpeak = "如果我没接电话，请给我留言。",
        options = listOf(
            "Kalau saya tidak mengangkat telepon, tolong tinggalkan pesan.",
            "Pola kerja jarak jauh sekarang semakin populer.",
            "Kedua belah pihak sepakat menandatangani perjanjian kerja sama.",
            "Kereta cepat mempersingkat waktu perjalanan antarkota."
        )
    ),

    Exercise(
        id = "u172_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在线 教育 改变 了 传统 的 学习 模式 。",
        targetPinyin = "Zàixiàn jiàoyù gǎibiàn le chuántǒng de xuéxí móshì .",
        targetTranslation = "Pendidikan daring mengubah pola belajar tradisional.",
        correctAnswer = "Pendidikan daring mengubah pola belajar tradisional.",
        illustrationRes = 0,
        audioToSpeak = "在线教育改变了传统的学习模式。",
        options = listOf(
            "Pendidikan daring mengubah pola belajar tradisional.",
            "Banyak pembaca meninggalkan komentar di bawah artikel itu.",
            "Kedua belah pihak saling menghormati pendapat masing-masing.",
            "Prosedur baru ini mempersingkat waktu tunggu pelanggan."
        )
    ),

    Exercise(
        id = "u172_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih semuanya sudah meninggalkan komentar di bawah video saya.",
        targetHanzi = "谢谢 大家 在 我 的 视频 下面 留言 。",
        targetPinyin = "Xièxie dàjiā zài wǒ de shìpín xiàmiàn liúyán .",
        wordChips = listOf("谢谢:Xièxie", "大家:dàjiā", "在:zài", "我:wǒ", "的:de", "视频:shìpín", "下面:xiàmiàn", "留言:liúyán", "。:."),
        correctAnswer = "谢谢,大家,在,我,的,视频,下面,留言,。",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家在我的视频下面留言。"
    ),

    Exercise(
        id = "u172_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari saat melihat ponsel sebaiknya nyalakan mode pelindung mata.",
        targetHanzi = "晚上 看 手机 最好 开启 护眼 模式 。",
        targetPinyin = "Wǎnshang kàn shǒujī zuìhǎo kāiqǐ hùyǎn móshì .",
        wordChips = listOf("晚上:Wǎnshang", "看:kàn", "手机:shǒujī", "最好:zuìhǎo", "开启:kāiqǐ", "护眼:hùyǎn", "模式:móshì", "。:."),
        correctAnswer = "晚上,看,手机,最好,开启,护眼,模式,。",
        audioToSpeak = "晚上看手机最好开启护眼模式。"
    ),

    Exercise(
        id = "u172_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong ubah ponsel ke mode senyap.",
        targetHanzi = "请 把 手机 调 成 静音 模式 。",
        targetPinyin = "Qǐng bǎ shǒujī tiáo chéng jìngyīn móshì .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "手机:shǒujī", "调:tiáo", "成:chéng", "静音:jìngyīn", "模式:móshì", "。:."),
        correctAnswer = "请,把,手机,调,成,静音,模式,。",
        audioToSpeak = "请把手机调成静音模式。"
    )
)

val bab172Stage4Part2Exercises = listOf(
    Exercise(
        id = "u172_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双方",
        targetPinyin = "shuāngfāng",
        targetTranslation = "kedua belah pihak",
        correctAnswer = "kedua belah pihak",
        audioToSpeak = "双方",
        pictureOptions = listOf(
            PictureOption("u172_s4_p2_opt1_1", "kedua belah pihak", "", R.drawable.art_etq_bow, true),
            PictureOption("u172_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u172_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩短",
        targetPinyin = "suōduǎn",
        targetTranslation = "mempersingkat",
        correctAnswer = "mempersingkat",
        audioToSpeak = "缩短",
        pictureOptions = listOf(
            PictureOption("u172_s4_p2_opt2_1", "mempersingkat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u172_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s4_p2_m3_1", "留言", "liúyán", "meninggalkan pesan"),
            MatchPairItem("u172_s4_p2_m3_2", "模式", "móshì", "pola / mode"),
            MatchPairItem("u172_s4_p2_m3_3", "双方", "shuāngfāng", "kedua belah pihak"),
            MatchPairItem("u172_s4_p2_m3_4", "缩短", "suōduǎn", "mempersingkat")
        )
    ),

    Exercise(
        id = "u172_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedua belah pihak",
        sentenceWithBlank = "双方 (________)",
        targetHanzi = "双方",
        targetPinyin = "shuāngfāng",
        correctAnswer = "shuangfang",
        keyboardKeys = listOf("s", "h", "u", "a", "n", "g", "f", "e", "i", "o", "t", "l"),
        audioToSpeak = "双方"
    ),

    Exercise(
        id = "u172_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempersingkat",
        sentenceWithBlank = "缩短 (________)",
        targetHanzi = "缩短",
        targetPinyin = "suōduǎn",
        correctAnswer = "suoduan",
        keyboardKeys = listOf("s", "u", "o", "d", "a", "n", "e", "i", "g", "h", "t", "l"),
        audioToSpeak = "缩短"
    ),

    Exercise(
        id = "u172_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 友好 协商 ， 双方 终于 达成 了 协议 。",
        targetPinyin = "Jīngguò yǒuhǎo xiéshāng , shuāngfāng zhōngyú dáchéng le xiéyì .",
        targetTranslation = "Setelah perundingan yang bersahabat, kedua belah pihak akhirnya mencapai kesepakatan.",
        correctAnswer = "Setelah perundingan yang bersahabat, kedua belah pihak akhirnya mencapai kesepakatan.",
        audioToSpeak = "经过友好协商，双方终于达成了协议。",
        options = listOf(
            "Setelah perundingan yang bersahabat, kedua belah pihak akhirnya mencapai kesepakatan.",
            "Jembatan baru ini mempersingkat jarak tempuh setengah jam.",
            "Saya sudah meninggalkan pesan di kotak masuknya.",
            "Pola bisnis baru ini membawa banyak keuntungan."
        )
    ),

    Exercise(
        id = "u172_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 路线 开通 后 ， 通勤 时间 大大 缩短 了 。",
        targetPinyin = "Xīn lùxiàn kāitōng hòu , tōngqín shíjiān dàdà suōduǎn le .",
        targetTranslation = "Setelah rute baru dibuka, waktu perjalanan pulang-pergi kerja jauh lebih singkat.",
        correctAnswer = "Setelah rute baru dibuka, waktu perjalanan pulang-pergi kerja jauh lebih singkat.",
        illustrationRes = 0,
        audioToSpeak = "新路线开通后，通勤时间大大缩短了。",
        options = listOf(
            "Setelah rute baru dibuka, waktu perjalanan pulang-pergi kerja jauh lebih singkat.",
            "Kedua belah pihak merasa puas dengan hasil pertemuan ini.",
            "Jangan lupa tinggalkan pesan kalau ada pertanyaan.",
            "Ia sudah terbiasa dengan pola hidup sehat."
        )
    ),

    Exercise(
        id = "u172_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja sama membutuhkan usaha bersama kedua belah pihak agar berhasil.",
        targetHanzi = "合作 需要 双方 共同 努力 才 能 成功 。",
        targetPinyin = "Hézuò xūyào shuāngfāng gòngtóng nǔlì cái néng chénggōng .",
        wordChips = listOf("合作:Hézuò", "需要:xūyào", "双方:shuāngfāng", "共同:gòngtóng", "努力:nǔlì", "才:cái", "能:néng", "成功:chénggōng", "。:."),
        correctAnswer = "合作,需要,双方,共同,努力,才,能,成功,。",
        illustrationRes = 0,
        audioToSpeak = "合作需要双方共同努力才能成功。"
    ),

    Exercise(
        id = "u172_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Internet memperpendek jarak antarmanusia.",
        targetHanzi = "互联网 缩短 了 人 与 人 之间 的 距离 。",
        targetPinyin = "Hùliánwǎng suōduǎn le rén yǔ rén zhījiān de jùlí .",
        wordChips = listOf("互联网:Hùliánwǎng", "缩短:suōduǎn", "了:le", "人:rén", "与:yǔ", "人:rén", "之间:zhījiān", "的:de", "距离:jùlí", "。:."),
        correctAnswer = "互联网,缩短,了,人,与,人,之间,的,距离,。",
        audioToSpeak = "互联网缩短了人与人之间的距离。"
    ),

    Exercise(
        id = "u172_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mencari cara untuk mempersingkat waktu antre.",
        targetHanzi = "我们 想 办法 缩短 一下 排队 的 时间 。",
        targetPinyin = "Wǒmen xiǎng bànfǎ suōduǎn yíxià páiduì de shíjiān .",
        wordChips = listOf("我们:Wǒmen", "想:xiǎng", "办法:bànfǎ", "缩短:suōduǎn", "一下:yíxià", "排队:páiduì", "的:de", "时间:shíjiān", "。:."),
        correctAnswer = "我们,想,办法,缩短,一下,排队,的,时间,。",
        audioToSpeak = "我们想办法缩短一下排队的时间。"
    )
)
