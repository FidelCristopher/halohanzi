package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 3: Sintesis, Produksi & Menambahkan
 * Kosakata: 合成 (héchéng), 生成 (shēngchéng), 添加 (tiānjiā)
 */

val bab232Stage3Part1Exercises = listOf(
    Exercise(
        id = "u232_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种新材料是人工合成的",
        targetPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        targetTranslation = "Bahan baru ini dibuat secara sintesis buatan.",
        dialogueSpeakerText = "软件可以自动生成详细的报告",
        dialogueSpeakerPinyin = "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("种:zhǒng", "这:Zhè", "是:shì", "材料:cáiliào", "人工:réngōng", "新:xīn", "合成:héchéng", "的:de"),
        correctAnswer = "这,种,新,材料,是,人工,合成,的",
        audioToSpeak = "这种新材料是人工合成的。"
    ),
    Exercise(
        id = "u232_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "软件可以自动生成详细的报告",
        targetPinyin = "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào",
        targetTranslation = "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
        dialogueSpeakerText = "这种新材料是人工合成的",
        dialogueSpeakerPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "详细:xiángxì", "软件:Ruǎnjiàn", "生成:shēngchéng", "自动:zìdòng", "的:de", "报告:bàogào"),
        correctAnswer = "软件,可以,自动,生成,详细,的,报告",
        audioToSpeak = "软件可以自动生成详细的报告。"
    ),
    Exercise(
        id = "u232_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种新材料是人工合成的",
        targetPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        targetTranslation = "Bahan baru ini dibuat secara sintesis buatan.",
        sentenceWithBlank = "____ 种 新 材料 是 人工 合成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的:de", "种:zhǒng", "是:shì"),
        correctAnswer = "这,的",
        audioToSpeak = "这种新材料是人工合成的。"
    ),
    Exercise(
        id = "u232_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "软件可以自动生成详细的报告",
        targetPinyin = "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào",
        targetTranslation = "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
        sentenceWithBlank = "____ 可以 自动 生成 详细 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("软件:Ruǎnjiàn", "报告:bàogào", "可以:kěyǐ", "详细:xiángxì"),
        correctAnswer = "软件,报告",
        audioToSpeak = "软件可以自动生成详细的报告。"
    ),
    Exercise(
        id = "u232_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合成",
        targetPinyin = "héchéng",
        targetTranslation = "menyusun / sintesis",
        correctAnswer = "menyusun / sintesis",
        audioToSpeak = "合成",
        pictureOptions = listOf(
            PictureOption("u232_s3_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u232_s3_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u232_s3_p1_p1_1", "menyusun / sintesis", "", R.drawable.art_two_friends, true),
            PictureOption("u232_s3_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u232_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生成",
        targetPinyin = "shēngchéng",
        targetTranslation = "menghasilkan",
        correctAnswer = "menghasilkan",
        audioToSpeak = "生成",
        pictureOptions = listOf(
            PictureOption("u232_s3_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u232_s3_p1_p2_1", "menghasilkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u232_s3_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u232_s3_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u232_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s3_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u232_s3_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u232_s3_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u232_s3_p1_q3_pc1_opt3", "bahan dan tekstur", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s3_p1_q3_pc2_opt2", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u232_s3_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u232_s3_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u232_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s3_p1_q3_1", "合成", "héchéng", "menyusun / sintesis"),
            MatchPairItem("u232_s3_p1_q3_2", "生成", "shēngchéng", "menghasilkan"),
            MatchPairItem("u232_s3_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s3_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun / sintesis",
        sentenceWithBlank = "合成 (________)",
        targetHanzi = "合成",
        targetPinyin = "héchéng",
        correctAnswer = "hecheng",
        keyboardKeys = listOf("h", "e", "c", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "合成"
    ),
    Exercise(
        id = "u232_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghasilkan",
        sentenceWithBlank = "生成 (________)",
        targetHanzi = "生成",
        targetPinyin = "shēngchéng",
        correctAnswer = "shengcheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "生成"
    ),
    Exercise(
        id = "u232_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 新 材料 是 人工 合成 的",
        targetPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        targetTranslation = "Bahan baru ini dibuat secara sintesis buatan.",
        options = listOf(
            "Bahan baru ini dibuat secara sintesis buatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahan baru ini dibuat secara sintesis buatan.",
        audioToSpeak = "这种新材料是人工合成的。"
    ),
    Exercise(
        id = "u232_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "软件 可以 自动 生成 详细 的 报告",
        targetPinyin = "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào",
        targetTranslation = "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
        options = listOf(
            "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
        audioToSpeak = "软件可以自动生成详细的报告。"
    ),
    Exercise(
        id = "u232_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 种 新 材料 是 人工 合成 的",
        targetPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        targetTranslation = "Bahan baru ini dibuat secara sintesis buatan.",
        sentenceWithBlank = "Arti dari 「合成」 adalah ________.",
        options = listOf("bahan dan tekstur", "bahan mentah", "bahan baku", "menyusun"),
        correctAnswer = "menyusun",
        audioToSpeak = "这种新材料是人工合成的。"
    ),
    Exercise(
        id = "u232_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan baru ini dibuat secara sintesis buatan.",
        targetHanzi = "这 种 新 材料 是 人工 合成 的",
        targetPinyin = "Zhè zhǒng xīn cáiliào shì réngōng héchéng de",
        wordChips = listOf("种:zhǒng", "这:Zhè", "是:shì", "材料:cáiliào", "人工:réngōng", "新:xīn", "合成:héchéng", "的:de"),
        correctAnswer = "这,种,新,材料,是,人工,合成,的",
        illustrationRes = 0,
        audioToSpeak = "这种新材料是人工合成的。"
    ),
    Exercise(
        id = "u232_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perangkat lunak dapat menghasilkan laporan rinci secara otomatis.",
        targetHanzi = "软件 可以 自动 生成 详细 的 报告",
        targetPinyin = "Ruǎnjiàn kěyǐ zìdòng shēngchéng xiángxì de bàogào",
        wordChips = listOf("可以:kěyǐ", "详细:xiángxì", "软件:Ruǎnjiàn", "生成:shēngchéng", "自动:zìdòng", "的:de", "报告:bàogào"),
        correctAnswer = "软件,可以,自动,生成,详细,的,报告",
        audioToSpeak = "软件可以自动生成详细的报告。"
    )
)

val bab232Stage3Part2Exercises = listOf(
    Exercise(
        id = "u232_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生成",
        targetPinyin = "shēngchéng",
        targetTranslation = "menghasilkan",
        correctAnswer = "menghasilkan",
        audioToSpeak = "生成",
        pictureOptions = listOf(
            PictureOption("u232_s3_p2_p1_1", "menghasilkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u232_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u232_s3_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u232_s3_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u232_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "添加",
        targetPinyin = "tiānjiā",
        targetTranslation = "menambahkan",
        correctAnswer = "menambahkan",
        audioToSpeak = "添加",
        pictureOptions = listOf(
            PictureOption("u232_s3_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u232_s3_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u232_s3_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s3_p2_p2_1", "menambahkan", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u232_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s3_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u232_s3_p2_q3_pc1_opt3", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s3_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u232_s3_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u232_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s3_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u232_s3_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u232_s3_p2_q3_pc2_opt2", "bahan mentah", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s3_p2_q3_1", "生成", "shēngchéng", "menghasilkan"),
            MatchPairItem("u232_s3_p2_q3_2", "添加", "tiānjiā", "menambahkan"),
            MatchPairItem("u232_s3_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s3_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghasilkan",
        sentenceWithBlank = "生成 (________)",
        targetHanzi = "生成",
        targetPinyin = "shēngchéng",
        correctAnswer = "shengcheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "生成"
    ),
    Exercise(
        id = "u232_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambahkan",
        sentenceWithBlank = "添加 (________)",
        targetHanzi = "添加",
        targetPinyin = "tiānjiā",
        correctAnswer = "tianjia",
        keyboardKeys = listOf("t", "i", "a", "n", "j", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "添加"
    ),
    Exercise(
        id = "u232_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 不要 在 饮料 里 添加 太多 糖",
        targetPinyin = "Qǐng búyào zài yǐnliào lǐ tiānjiā tàiduō táng",
        targetTranslation = "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman.",
        options = listOf(
            "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman.",
        audioToSpeak = "请不要在饮料里添加太多糖。"
    ),
    Exercise(
        id = "u232_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "系统 几 秒钟 就 生成 了 订单",
        targetPinyin = "Xìtǒng jǐ miǎozhōng jiù shēngchéng le dìngdān",
        targetTranslation = "Sistem menghasilkan pesanan hanya dalam beberapa detik.",
        options = listOf(
            "Sistem menghasilkan pesanan hanya dalam beberapa detik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sistem menghasilkan pesanan hanya dalam beberapa detik.",
        audioToSpeak = "系统几秒钟就生成了订单。"
    ),
    Exercise(
        id = "u232_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 不要 在 饮料 里 添加 太多 糖",
        targetPinyin = "Qǐng búyào zài yǐnliào lǐ tiānjiā tàiduō táng",
        targetTranslation = "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman.",
        sentenceWithBlank = "Arti dari 「生成」 adalah ________.",
        options = listOf("menghasilkan", "bahan dan tekstur", "bahan baku", "bahan mentah"),
        correctAnswer = "menghasilkan",
        audioToSpeak = "请不要在饮料里添加太多糖。"
    ),
    Exercise(
        id = "u232_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jangan menambahkan terlalu banyak gula ke dalam minuman.",
        targetHanzi = "请 不要 在 饮料 里 添加 太多 糖",
        targetPinyin = "Qǐng búyào zài yǐnliào lǐ tiānjiā tàiduō táng",
        wordChips = listOf("糖:táng", "在:zài", "不要:búyào", "里:lǐ", "请:Qǐng", "添加:tiānjiā", "饮料:yǐnliào", "太多:tàiduō"),
        correctAnswer = "请,不要,在,饮料,里,添加,太多,糖",
        illustrationRes = 0,
        audioToSpeak = "请不要在饮料里添加太多糖。"
    ),
    Exercise(
        id = "u232_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sistem menghasilkan pesanan hanya dalam beberapa detik.",
        targetHanzi = "系统 几 秒钟 就 生成 了 订单",
        targetPinyin = "Xìtǒng jǐ miǎozhōng jiù shēngchéng le dìngdān",
        wordChips = listOf("订单:dìngdān", "生成:shēngchéng", "就:jiù", "几:jǐ", "秒钟:miǎozhōng", "了:le", "系统:Xìtǒng"),
        correctAnswer = "系统,几,秒钟,就,生成,了,订单",
        audioToSpeak = "系统几秒钟就生成了订单。"
    )
)
