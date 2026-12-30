package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage1Part1Exercises = listOf(
    Exercise(
        id = "u229_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这台新打印机可以直接联网无线打印",
        targetPinyin = "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn",
        targetTranslation = "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
        dialogueSpeakerText = "现在很多科技公司都支持远程办公",
        dialogueSpeakerPinyin = "Xiànzài hěnduō kējì gōngsī dōu zhīchí yuǎnchéng bàngōng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "直接:zhíjiē", "台:tái", "可以:kěyǐ", "打印:dǎyìn", "这:Zhè", "联网:liánwǎng", "无线:wúxiàn", "打印机:dǎyìnjī"),
        correctAnswer = "这,台,新,打印机,可以,直接,联网,无线,打印",
        audioToSpeak = "这台新打印机可以直接联网无线打印"
    ),
    Exercise(
        id = "u229_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在很多科技公司都支持远程办公",
        targetPinyin = "Xiànzài hěnduō kējì gōngsī dōu zhīchí yuǎnchéng bàngōng",
        targetTranslation = "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
        dialogueSpeakerText = "这台新打印机可以直接联网无线打印",
        dialogueSpeakerPinyin = "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "支持:zhīchí", "远程:yuǎnchéng", "现在:Xiànzài", "科技:kējì", "办公:bàngōng", "很多:hěnduō", "公司:gōngsī"),
        correctAnswer = "现在,很多,科技,公司,都,支持,远程,办公",
        audioToSpeak = "现在很多科技公司都支持远程办公"
    ),
    Exercise(
        id = "u229_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这台新打印机可以直接联网无线打印",
        targetPinyin = "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn",
        targetTranslation = "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
        sentenceWithBlank = "____ 台 新 打印机 可以 直接 联网 无线 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "打印:dǎyìn", "新:xīn", "直接:zhíjiē"),
        correctAnswer = "这,打印",
        audioToSpeak = "这台新打印机可以直接联网无线打印"
    ),
    Exercise(
        id = "u229_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在很多科技公司都支持远程办公",
        targetPinyin = "Xiànzài hěnduō kējì gōngsī dōu zhīchí yuǎnchéng bàngōng",
        targetTranslation = "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
        sentenceWithBlank = "____ 很多 科技 公司 都 支持 远程 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "办公:bàngōng", "都:dōu", "支持:zhīchí"),
        correctAnswer = "现在,办公",
        audioToSpeak = "现在很多科技公司都支持远程办公"
    ),
    Exercise(
        id = "u229_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联网",
        targetPinyin = "liánwǎng",
        targetTranslation = "terhubung internet / online",
        correctAnswer = "terhubung internet / online",
        audioToSpeak = "联网",
        pictureOptions = listOf(
            PictureOption("u229_s1_p1_opt1_1", "terhubung internet / online", "", R.drawable.art_digi_internet, true),
            PictureOption("u229_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u229_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远程",
        targetPinyin = "yuǎnchéng",
        targetTranslation = "jarak jauh (remote)",
        correctAnswer = "jarak jauh (remote)",
        audioToSpeak = "远程",
        pictureOptions = listOf(
            PictureOption("u229_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s1_p1_opt2_1", "jarak jauh (remote)", "", R.drawable.art_work_office, true),
            PictureOption("u229_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u229_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网",
        targetPinyin = "wǎng",
        targetTranslation = "jaring / jaringan internet",
        correctAnswer = "jaring / jaringan internet",
        audioToSpeak = "网",
        pictureOptions = listOf(
            PictureOption("u229_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u229_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u229_s1_p1_q3_pc1_opt3", "jaring / jaringan internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u229_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u229_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s1_p1_m3_1", "联网", "liánwǎng", "terhubung internet / online"),
            MatchPairItem("u229_s1_p1_m3_2", "远程", "yuǎnchéng", "jarak jauh (remote)"),
            MatchPairItem("u229_s1_p1_m3_3", "网", "wǎng", "jaring / jaringan internet")
        )
    ),

    Exercise(
        id = "u229_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terhubung internet / online",
        sentenceWithBlank = "联网 (________)",
        targetHanzi = "联网",
        targetPinyin = "liánwǎng",
        correctAnswer = "lianwang",
        keyboardKeys = listOf("l", "i", "a", "n", "w", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "联网"
    ),

    Exercise(
        id = "u229_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak jauh (remote)",
        sentenceWithBlank = "远程 (________)",
        targetHanzi = "远程",
        targetPinyin = "yuǎnchéng",
        correctAnswer = "yuancheng",
        keyboardKeys = listOf("y", "u", "a", "n", "c", "h", "e", "g", "i", "o", "s", "t"),
        audioToSpeak = "远程"
    ),

    Exercise(
        id = "u229_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 新 打印机 可以 直接 联网 无线 打印",
        targetPinyin = "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn",
        targetTranslation = "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
        correctAnswer = "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
        audioToSpeak = "这台新打印机可以直接联网无线打印",
        options = listOf(
            "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
            "Sebelum kirim email tolong edit dan cek teks sekali lagi.",
            "Dia sedang menulis program kecil yang praktis di komputer.",
            "Ibu pagi ini mengepang dua kepangan cantik untuk adik."
        )
    ),

    Exercise(
        id = "u229_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 很多 科技 公司 都 支持 远程 办公",
        targetPinyin = "Xiànzài hěnduō kējì gōngsī dōu zhīchí yuǎnchéng bàngōng",
        targetTranslation = "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
        correctAnswer = "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
        illustrationRes = 0,
        audioToSpeak = "现在很多科技公司都支持远程办公",
        options = listOf(
            "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
            "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Materi rapat sudah dilampirkan di dalam lampiran email."
        )
    ),

    Exercise(
        id = "u229_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Printer baru ini bisa langsung terhubung internet cetak nirkabel.",
        targetHanzi = "这 台 新 打印机 可以 直接 联网 无线 打印",
        targetPinyin = "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn",
        wordChips = listOf("新:xīn", "直接:zhíjiē", "台:tái", "可以:kěyǐ", "打印:dǎyìn", "这:Zhè", "联网:liánwǎng", "无线:wúxiàn", "打印机:dǎyìnjī"),
        correctAnswer = "这,台,新,打印机,可以,直接,联网,无线,打印",
        illustrationRes = 0,
        audioToSpeak = "这台新打印机可以直接联网无线打印"
    ),

    Exercise(
        id = "u229_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang banyak perusahaan teknologi mendukung kerja jarak jauh.",
        targetHanzi = "现在 很多 科技 公司 都 支持 远程 办公",
        targetPinyin = "Xiànzài hěnduō kējì gōngsī dōu zhīchí yuǎnchéng bàngōng",
        wordChips = listOf("都:dōu", "支持:zhīchí", "远程:yuǎnchéng", "现在:Xiànzài", "科技:kējì", "办公:bàngōng", "很多:hěnduō", "公司:gōngsī"),
        correctAnswer = "现在,很多,科技,公司,都,支持,远程,办公",
        audioToSpeak = "现在很多科技公司都支持远程办公"
    )
)

val bab229Stage1Part2Exercises = listOf(
    Exercise(
        id = "u229_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远程",
        targetPinyin = "yuǎnchéng",
        targetTranslation = "jarak jauh (remote)",
        correctAnswer = "jarak jauh (remote)",
        audioToSpeak = "远程",
        pictureOptions = listOf(
            PictureOption("u229_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s1_p2_opt1_1", "jarak jauh (remote)", "", R.drawable.art_work_office, true),
            PictureOption("u229_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u229_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网",
        targetPinyin = "wǎng",
        targetTranslation = "jaring / jaringan internet",
        correctAnswer = "jaring / jaringan internet",
        audioToSpeak = "网",
        pictureOptions = listOf(
            PictureOption("u229_s1_p2_opt2_1", "jaring / jaringan internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u229_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u229_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u229_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u229_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联网",
        targetPinyin = "liánwǎng",
        targetTranslation = "terhubung internet / online",
        correctAnswer = "terhubung internet / online",
        audioToSpeak = "联网",
        pictureOptions = listOf(
            PictureOption("u229_s1_p2_q3_pc1_opt3", "terhubung internet / online", "", R.drawable.art_digi_internet, true),
            PictureOption("u229_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u229_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s1_p2_m3_1", "联网", "liánwǎng", "terhubung internet / online"),
            MatchPairItem("u229_s1_p2_m3_2", "远程", "yuǎnchéng", "jarak jauh (remote)"),
            MatchPairItem("u229_s1_p2_m3_3", "网", "wǎng", "jaring / jaringan internet")
        )
    ),

    Exercise(
        id = "u229_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak jauh (remote)",
        sentenceWithBlank = "远程 (________)",
        targetHanzi = "远程",
        targetPinyin = "yuǎnchéng",
        correctAnswer = "yuancheng",
        keyboardKeys = listOf("y", "u", "a", "n", "c", "h", "e", "g", "i", "o", "s", "t"),
        audioToSpeak = "远程"
    ),

    Exercise(
        id = "u229_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jaring / jaringan internet",
        sentenceWithBlank = "网 (________)",
        targetHanzi = "网",
        targetPinyin = "wǎng",
        correctAnswer = "wang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "网"
    ),

    Exercise(
        id = "u229_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 的 无线 网 信号 很 稳 看 视频 不 卡",
        targetPinyin = "Jiālǐ de wúxiàn wǎng xìnhào hěn wěn kàn shìpín bù kǎ",
        targetTranslation = "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat.",
        correctAnswer = "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat.",
        audioToSpeak = "家里的无线网信号很稳看视频不卡",
        options = listOf(
            "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat.",
            "Dia sedang menulis program kecil yang praktis di komputer.",
            "Ibu pagi ini mengepang dua kepangan cantik untuk adik.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman."
        )
    ),

    Exercise(
        id = "u229_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 通过 远程 会诊 为 偏远 地区 病人 看病",
        targetPinyin = "Yīshēng tōngguò yuǎnchéng huìzhěn wèi piānyuǎn dìqū bìngrén kànbìng",
        targetTranslation = "Dokter memeriksa pasien daerah terpencil lewat konsultasi jarak jauh.",
        correctAnswer = "Dokter memeriksa pasien daerah terpencil lewat konsultasi jarak jauh.",
        illustrationRes = 0,
        audioToSpeak = "医生通过远程会诊为偏远地区病人看病",
        options = listOf(
            "Dokter memeriksa pasien daerah terpencil lewat konsultasi jarak jauh.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Materi rapat sudah dilampirkan di dalam lampiran email.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu."
        )
    ),

    Exercise(
        id = "u229_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat.",
        targetHanzi = "家里 的 无线 网 信号 很 稳 看 视频 不 卡",
        targetPinyin = "Jiālǐ de wúxiàn wǎng xìnhào hěn wěn kàn shìpín bù kǎ",
        wordChips = listOf("无线:wúxiàn", "很:hěn", "稳:wěn", "视频:shìpín", "网:wǎng", "信号:xìnhào", "卡:kǎ", "看:kàn", "的:de", "家里:Jiālǐ", "不:bù"),
        correctAnswer = "家里,的,无线,网,信号,很,稳,看,视频,不,卡",
        illustrationRes = 0,
        audioToSpeak = "家里的无线网信号很稳看视频不卡"
    ),

    Exercise(
        id = "u229_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa pasien daerah terpencil lewat konsultasi jarak jauh.",
        targetHanzi = "医生 通过 远程 会诊 为 偏远 地区 病人 看病",
        targetPinyin = "Yīshēng tōngguò yuǎnchéng huìzhěn wèi piānyuǎn dìqū bìngrén kànbìng",
        wordChips = listOf("会诊:huìzhěn", "为:wèi", "病人:bìngrén", "偏远:piānyuǎn", "地区:dìqū", "通过:tōngguò", "看病:kànbìng", "远程:yuǎnchéng", "医生:Yīshēng"),
        correctAnswer = "医生,通过,远程,会诊,为,偏远,地区,病人,看病",
        audioToSpeak = "医生通过远程会诊为偏远地区病人看病"
    )
)
