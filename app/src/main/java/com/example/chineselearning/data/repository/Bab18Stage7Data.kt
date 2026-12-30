package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 7: Mata & Tangan
 * Kosakata: 眼睛 (yǎnjing), 手 (shǒu)
 */

val bab18Stage7Part1Exercises = listOf(
    Exercise(
        id = "u18_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她眼睛又大又亮",
        targetPinyin = "Tā yǎnjing yòudà yòu liàng",
        targetTranslation = "Matanya besar dan berbinar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("又:yòu", "又大:yòudà", "她:Tā", "亮:liàng", "眼睛:yǎnjing"),
        correctAnswer = "她,眼睛,又大,又,亮",
        audioToSpeak = "她眼睛又大又亮。"
    ),
    Exercise(
        id = "u18_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "饭前记得先洗手",
        targetPinyin = "Fànqián jìde xiān xǐ shǒu",
        targetTranslation = "Sebelum makan ingat cuci tangan dulu.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("记得:jìde", "手:shǒu", "饭前:Fànqián", "先:xiān", "洗:xǐ"),
        correctAnswer = "饭前,记得,先,洗,手",
        audioToSpeak = "饭前记得先洗手。"
    ),
    Exercise(
        id = "u18_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她眼睛又大又亮",
        targetPinyin = "Tā yǎnjing yòudà yòu liàng",
        targetTranslation = "Matanya besar dan berbinar.",
        sentenceWithBlank = "____ 眼睛 又大 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "亮:liàng", "又:yòu", "又大:yòudà"),
        correctAnswer = "她,亮",
        audioToSpeak = "她眼睛又大又亮。"
    ),
    Exercise(
        id = "u18_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "饭前记得先洗手",
        targetPinyin = "Fànqián jìde xiān xǐ shǒu",
        targetTranslation = "Sebelum makan ingat cuci tangan dulu.",
        sentenceWithBlank = "____ 记得 先 洗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("饭前:Fànqián", "手:shǒu", "记得:jìde", "先:xiān"),
        correctAnswer = "饭前,手",
        audioToSpeak = "饭前记得先洗手。"
    ),
    Exercise(
        id = "u18_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼睛",
        targetPinyin = "yǎnjing",
        targetTranslation = "mata",
        correctAnswer = "mata",
        audioToSpeak = "眼睛",
        pictureOptions = listOf(
            PictureOption("u18_s7_p1_p1_1", "mata", "", R.drawable.art_two_friends, true),
            PictureOption("u18_s7_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s7_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u18_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手",
        targetPinyin = "shǒu",
        targetTranslation = "tangan",
        correctAnswer = "tangan",
        audioToSpeak = "手",
        pictureOptions = listOf(
            PictureOption("u18_s7_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s7_p1_p2_1", "tangan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u18_s7_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u18_s7_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u18_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s7_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u18_s7_p1_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s7_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s7_p1_q3_pc1_opt3", "warna", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s7_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u18_s7_p1_q3_pc2_opt3", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s7_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s7_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u18_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s7_p1_q3_1", "眼睛", "yǎnjing", "mata"),
            MatchPairItem("u18_s7_p1_q3_2", "手", "shǒu", "tangan"),
            MatchPairItem("u18_s7_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s7_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata",
        sentenceWithBlank = "眼睛 (________)",
        targetHanzi = "眼睛",
        targetPinyin = "yǎnjing",
        correctAnswer = "yanjing",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "眼睛"
    ),
    Exercise(
        id = "u18_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangan",
        sentenceWithBlank = "手 (________)",
        targetHanzi = "手",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "手"
    ),
    Exercise(
        id = "u18_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 眼睛 又大 又 亮",
        targetPinyin = "Tā yǎnjing yòudà yòu liàng",
        targetTranslation = "Matanya besar dan berbinar.",
        options = listOf(
            "Matanya besar dan berbinar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matanya besar dan berbinar.",
        audioToSpeak = "她眼睛又大又亮。"
    ),
    Exercise(
        id = "u18_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭前 记得 先 洗 手",
        targetPinyin = "Fànqián jìde xiān xǐ shǒu",
        targetTranslation = "Sebelum makan ingat cuci tangan dulu.",
        options = listOf(
            "Sebelum makan ingat cuci tangan dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum makan ingat cuci tangan dulu.",
        audioToSpeak = "饭前记得先洗手。"
    ),
    Exercise(
        id = "u18_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 眼睛 又大 又 亮",
        targetPinyin = "Tā yǎnjing yòudà yòu liàng",
        targetTranslation = "Matanya besar dan berbinar.",
        sentenceWithBlank = "________nya besar dan berbinar.",
        options = listOf("warna merah", "warna putih", "warna", "mata"),
        correctAnswer = "mata",
        audioToSpeak = "她眼睛又大又亮。"
    ),
    Exercise(
        id = "u18_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matanya besar dan berbinar.",
        targetHanzi = "她 眼睛 又大 又 亮",
        targetPinyin = "Tā yǎnjing yòudà yòu liàng",
        wordChips = listOf("又:yòu", "又大:yòudà", "她:Tā", "亮:liàng", "眼睛:yǎnjing"),
        correctAnswer = "她,眼睛,又大,又,亮",
        illustrationRes = 0,
        audioToSpeak = "她眼睛又大又亮。"
    ),
    Exercise(
        id = "u18_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum makan ingat cuci tangan dulu.",
        targetHanzi = "饭前 记得 先 洗 手",
        targetPinyin = "Fànqián jìde xiān xǐ shǒu",
        wordChips = listOf("记得:jìde", "手:shǒu", "饭前:Fànqián", "先:xiān", "洗:xǐ"),
        correctAnswer = "饭前,记得,先,洗,手",
        audioToSpeak = "饭前记得先洗手。"
    )
)

val bab18Stage7Part2Exercises = listOf(
    Exercise(
        id = "u18_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼睛",
        targetPinyin = "yǎnjing",
        targetTranslation = "mata",
        correctAnswer = "mata",
        audioToSpeak = "眼睛",
        pictureOptions = listOf(
            PictureOption("u18_s7_p2_p1_1", "mata", "", R.drawable.art_work_clipboard, true),
            PictureOption("u18_s7_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s7_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u18_s7_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u18_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手",
        targetPinyin = "shǒu",
        targetTranslation = "tangan",
        correctAnswer = "tangan",
        audioToSpeak = "手",
        pictureOptions = listOf(
            PictureOption("u18_s7_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u18_s7_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u18_s7_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u18_s7_p2_p2_1", "tangan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u18_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u18_s7_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u18_s7_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u18_s7_p2_q3_pc1_opt1", "warna", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s7_p2_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u18_s7_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u18_s7_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u18_s7_p2_q3_pc2_opt1", "warna merah", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u18_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s7_p2_q3_1", "眼睛", "yǎnjing", "mata"),
            MatchPairItem("u18_s7_p2_q3_2", "手", "shǒu", "tangan"),
            MatchPairItem("u18_s7_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s7_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata",
        sentenceWithBlank = "眼睛 (________)",
        targetHanzi = "眼睛",
        targetPinyin = "yǎnjing",
        correctAnswer = "yanjing",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "眼睛"
    ),
    Exercise(
        id = "u18_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangan",
        sentenceWithBlank = "手 (________)",
        targetHanzi = "手",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "手"
    ),
    Exercise(
        id = "u18_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看电脑 一 小时 要让 眼睛 休息",
        targetPinyin = "Kàndiànnǎo yì xiǎoshí yàoràng yǎnjing xiūxi",
        targetTranslation = "Setelah melihat komputer satu jam, istirahatkan mata.",
        options = listOf(
            "Setelah melihat komputer satu jam, istirahatkan mata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah melihat komputer satu jam, istirahatkan mata.",
        audioToSpeak = "看电脑一小时要让眼睛休息。"
    ),
    Exercise(
        id = "u18_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 外面 冷戴 手套 保护 手",
        targetPinyin = "Dōngtiān wàimiàn lěngdài shǒutào bǎohù shǒu",
        targetTranslation = "Musim dingin di luar dingin, pakai sarung tangan melindungi tangan.",
        options = listOf(
            "Musim dingin di luar dingin, pakai sarung tangan melindungi tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin di luar dingin, pakai sarung tangan melindungi tangan.",
        audioToSpeak = "冬天外面冷戴手套保护手。"
    ),
    Exercise(
        id = "u18_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看电脑 一 小时 要让 眼睛 休息",
        targetPinyin = "Kàndiànnǎo yì xiǎoshí yàoràng yǎnjing xiūxi",
        targetTranslation = "Setelah melihat komputer satu jam, istirahatkan mata.",
        sentenceWithBlank = "Setelah melihat komputer satu jam, istirahatkan ________.",
        options = listOf("mata", "warna putih", "warna", "warna merah"),
        correctAnswer = "mata",
        audioToSpeak = "看电脑一小时要让眼睛休息。"
    ),
    Exercise(
        id = "u18_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah melihat komputer satu jam, istirahatkan mata.",
        targetHanzi = "看电脑 一 小时 要让 眼睛 休息",
        targetPinyin = "Kàndiànnǎo yì xiǎoshí yàoràng yǎnjing xiūxi",
        wordChips = listOf("要让:yàoràng", "眼睛:yǎnjing", "看电脑:Kàndiànnǎo", "休息:xiūxi", "小时:xiǎoshí", "一:yì"),
        correctAnswer = "看电脑,一,小时,要让,眼睛,休息",
        illustrationRes = 0,
        audioToSpeak = "看电脑一小时要让眼睛休息。"
    ),
    Exercise(
        id = "u18_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin di luar dingin, pakai sarung tangan melindungi tangan.",
        targetHanzi = "冬天 外面 冷戴 手套 保护 手",
        targetPinyin = "Dōngtiān wàimiàn lěngdài shǒutào bǎohù shǒu",
        wordChips = listOf("手:shǒu", "冷戴:lěngdài", "外面:wàimiàn", "冬天:Dōngtiān", "手套:shǒutào", "保护:bǎohù"),
        correctAnswer = "冬天,外面,冷戴,手套,保护,手",
        audioToSpeak = "冬天外面冷戴手套保护手。"
    )
)
