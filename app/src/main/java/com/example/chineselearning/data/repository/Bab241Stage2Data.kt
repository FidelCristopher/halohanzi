package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 2: Survei, Penilaian & Evaluasi
 * Kosakata: 考察 (kǎochá), 考核 (kǎohé), 评估 (pínggū)
 */

val bab241Stage2Part1Exercises = listOf(
    Exercise(
        id = "u241_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团队下周去外地考察新工厂",
        targetPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        targetTranslation = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        dialogueSpeakerText = "年底公司会对员工进行绩效考核",
        dialogueSpeakerPinyin = "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工厂:gōngchǎng", "团队:Tuánduì", "去:qù", "考察:kǎochá", "下周:xiàzhōu", "外地:wàidì", "新:xīn"),
        correctAnswer = "团队,下周,去,外地,考察,新,工厂",
        audioToSpeak = "团队下周去外地考察新工厂。"
    ),
    Exercise(
        id = "u241_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年底公司会对员工进行绩效考核",
        targetPinyin = "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé",
        targetTranslation = "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
        dialogueSpeakerText = "团队下周去外地考察新工厂",
        dialogueSpeakerPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "考核:kǎohé", "公司:gōngsī", "对:duì", "进行:jìnxíng", "年底:Niándǐ", "绩效:jìxiào", "员工:yuángōng"),
        correctAnswer = "年底,公司,会,对,员工,进行,绩效,考核",
        audioToSpeak = "年底公司会对员工进行绩效考核。"
    ),
    Exercise(
        id = "u241_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团队下周去外地考察新工厂",
        targetPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        targetTranslation = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        sentenceWithBlank = "____ 下周 去 外地 考察 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团队:Tuánduì", "工厂:gōngchǎng", "去:qù", "考察:kǎochá"),
        correctAnswer = "团队,工厂",
        audioToSpeak = "团队下周去外地考察新工厂。"
    ),
    Exercise(
        id = "u241_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年底公司会对员工进行绩效考核",
        targetPinyin = "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé",
        targetTranslation = "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
        sentenceWithBlank = "____ 公司 会 对 员工 进行 绩效 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年底:Niándǐ", "考核:kǎohé", "会:huì", "公司:gōngsī"),
        correctAnswer = "年底,考核",
        audioToSpeak = "年底公司会对员工进行绩效考核。"
    ),
    Exercise(
        id = "u241_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考察",
        targetPinyin = "kǎochá",
        targetTranslation = "meninjau / survei",
        correctAnswer = "meninjau / survei",
        audioToSpeak = "考察",
        pictureOptions = listOf(
            PictureOption("u241_s2_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u241_s2_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u241_s2_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u241_s2_p1_p1_1", "meninjau / survei", "", R.drawable.art_search_magnifier, true)
        )
    ),
    Exercise(
        id = "u241_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考核",
        targetPinyin = "kǎohé",
        targetTranslation = "penilaian kinerja",
        correctAnswer = "penilaian kinerja",
        audioToSpeak = "考核",
        pictureOptions = listOf(
            PictureOption("u241_s2_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u241_s2_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u241_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u241_s2_p1_p2_1", "penilaian kinerja", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u241_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s2_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u241_s2_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u241_s2_p1_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s2_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u241_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s2_p1_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u241_s2_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u241_s2_p1_q3_pc2_opt2", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s2_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u241_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s2_p1_q3_1", "考察", "kǎochá", "meninjau / survei"),
            MatchPairItem("u241_s2_p1_q3_2", "考核", "kǎohé", "penilaian kinerja"),
            MatchPairItem("u241_s2_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s2_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninjau / survei",
        sentenceWithBlank = "考察 (________)",
        targetHanzi = "考察",
        targetPinyin = "kǎochá",
        correctAnswer = "kaocha",
        keyboardKeys = listOf("k", "a", "o", "c", "h", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "考察"
    ),
    Exercise(
        id = "u241_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penilaian kinerja",
        sentenceWithBlank = "考核 (________)",
        targetHanzi = "考核",
        targetPinyin = "kǎohé",
        correctAnswer = "kaohe",
        keyboardKeys = listOf("k", "a", "o", "h", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "考核"
    ),
    Exercise(
        id = "u241_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 下周 去 外地 考察 新 工厂",
        targetPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        targetTranslation = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        options = listOf(
            "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        audioToSpeak = "团队下周去外地考察新工厂。"
    ),
    Exercise(
        id = "u241_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年底 公司 会 对 员工 进行 绩效 考核",
        targetPinyin = "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé",
        targetTranslation = "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
        options = listOf(
            "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
        audioToSpeak = "年底公司会对员工进行绩效考核。"
    ),
    Exercise(
        id = "u241_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "团队 下周 去 外地 考察 新 工厂",
        targetPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        targetTranslation = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        sentenceWithBlank = "Tim minggu depan pergi ke luar kota ________ pabrik baru.",
        options = listOf("meninjau", "berkoordinasi", "pembagian kerja", "pengawas"),
        correctAnswer = "meninjau",
        audioToSpeak = "团队下周去外地考察新工厂。"
    ),
    Exercise(
        id = "u241_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim minggu depan pergi ke luar kota meninjau pabrik baru.",
        targetHanzi = "团队 下周 去 外地 考察 新 工厂",
        targetPinyin = "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng",
        wordChips = listOf("工厂:gōngchǎng", "团队:Tuánduì", "去:qù", "考察:kǎochá", "下周:xiàzhōu", "外地:wàidì", "新:xīn"),
        correctAnswer = "团队,下周,去,外地,考察,新,工厂",
        illustrationRes = 0,
        audioToSpeak = "团队下周去外地考察新工厂。"
    ),
    Exercise(
        id = "u241_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir tahun perusahaan akan melakukan penilaian kinerja karyawan.",
        targetHanzi = "年底 公司 会 对 员工 进行 绩效 考核",
        targetPinyin = "Niándǐ gōngsī huì duì yuángōng jìnxíng jìxiào kǎohé",
        wordChips = listOf("会:huì", "考核:kǎohé", "公司:gōngsī", "对:duì", "进行:jìnxíng", "年底:Niándǐ", "绩效:jìxiào", "员工:yuángōng"),
        correctAnswer = "年底,公司,会,对,员工,进行,绩效,考核",
        audioToSpeak = "年底公司会对员工进行绩效考核。"
    )
)

val bab241Stage2Part2Exercises = listOf(
    Exercise(
        id = "u241_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考核",
        targetPinyin = "kǎohé",
        targetTranslation = "penilaian kinerja",
        correctAnswer = "penilaian kinerja",
        audioToSpeak = "考核",
        pictureOptions = listOf(
            PictureOption("u241_s2_p2_p1_1", "penilaian kinerja", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u241_s2_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u241_s2_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u241_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u241_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评估",
        targetPinyin = "pínggū",
        targetTranslation = "mengevaluasi",
        correctAnswer = "mengevaluasi",
        audioToSpeak = "评估",
        pictureOptions = listOf(
            PictureOption("u241_s2_p2_p2_1", "mengevaluasi", "", R.drawable.art_tour_travel, true),
            PictureOption("u241_s2_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u241_s2_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u241_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u241_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s2_p2_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s2_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u241_s2_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u241_s2_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u241_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s2_p2_q3_pc2_opt4", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s2_p2_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u241_s2_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u241_s2_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u241_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s2_p2_q3_1", "考核", "kǎohé", "penilaian kinerja"),
            MatchPairItem("u241_s2_p2_q3_2", "评估", "pínggū", "mengevaluasi"),
            MatchPairItem("u241_s2_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s2_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penilaian kinerja",
        sentenceWithBlank = "考核 (________)",
        targetHanzi = "考核",
        targetPinyin = "kǎohé",
        correctAnswer = "kaohe",
        keyboardKeys = listOf("k", "a", "o", "h", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "考核"
    ),
    Exercise(
        id = "u241_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengevaluasi",
        sentenceWithBlank = "评估 (________)",
        targetHanzi = "评估",
        targetPinyin = "pínggū",
        correctAnswer = "pinggu",
        keyboardKeys = listOf("p", "i", "n", "g", "u", "a", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "评估"
    ),
    Exercise(
        id = "u241_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 决定 前 要 充分 评估 潜在 风险",
        targetPinyin = "Zuò juédìng qián yào chōngfèn pínggū qiánzài fēngxiǎn",
        targetTranslation = "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh.",
        options = listOf(
            "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh.",
        audioToSpeak = "做决定前要充分评估潜在风险。"
    ),
    Exercise(
        id = "u241_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 实地 考察 了 几家 合作 餐厅",
        targetPinyin = "Wǒmen shídì kǎochá le jǐjiā hézuò cāntīng",
        targetTranslation = "Kami meninjau langsung beberapa restoran mitra.",
        options = listOf(
            "Kami meninjau langsung beberapa restoran mitra.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami meninjau langsung beberapa restoran mitra.",
        audioToSpeak = "我们实地考察了几家合作餐厅。"
    ),
    Exercise(
        id = "u241_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "做 决定 前 要 充分 评估 潜在 风险",
        targetPinyin = "Zuò juédìng qián yào chōngfèn pínggū qiánzài fēngxiǎn",
        targetTranslation = "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh.",
        sentenceWithBlank = "Arti dari 「考核」 adalah ________.",
        options = listOf("pengawas", "penilaian kinerja", "pembagian kerja", "berkoordinasi"),
        correctAnswer = "penilaian kinerja",
        audioToSpeak = "做决定前要充分评估潜在风险。"
    ),
    Exercise(
        id = "u241_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum mengambil keputusan, harus mengevaluasi risiko secara menyeluruh.",
        targetHanzi = "做 决定 前 要 充分 评估 潜在 风险",
        targetPinyin = "Zuò juédìng qián yào chōngfèn pínggū qiánzài fēngxiǎn",
        wordChips = listOf("前:qián", "潜在:qiánzài", "充分:chōngfèn", "要:yào", "评估:pínggū", "风险:fēngxiǎn", "决定:juédìng", "做:Zuò"),
        correctAnswer = "做,决定,前,要,充分,评估,潜在,风险",
        illustrationRes = 0,
        audioToSpeak = "做决定前要充分评估潜在风险。"
    ),
    Exercise(
        id = "u241_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami meninjau langsung beberapa restoran mitra.",
        targetHanzi = "我们 实地 考察 了 几家 合作 餐厅",
        targetPinyin = "Wǒmen shídì kǎochá le jǐjiā hézuò cāntīng",
        wordChips = listOf("餐厅:cāntīng", "实地:shídì", "了:le", "我们:Wǒmen", "几家:jǐjiā", "考察:kǎochá", "合作:hézuò"),
        correctAnswer = "我们,实地,考察,了,几家,合作,餐厅",
        audioToSpeak = "我们实地考察了几家合作餐厅。"
    )
)
