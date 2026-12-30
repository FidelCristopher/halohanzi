package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 2: Kakak Laki-laki & Perempuan
 * Kosakata: 哥哥 (gēge), 姐姐 (jiějie)
 */

val bab6Stage2Part1Exercises = listOf(
    Exercise(
        id = "u6_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥在北京工作",
        targetPinyin = "Gēge zài Běijīng gōngzuò",
        targetTranslation = "Kakak laki-laki bekerja di Beijing.",
        dialogueSpeakerText = "姐姐很喜欢唱歌",
        dialogueSpeakerPinyin = "Jiějie hěn xǐhuan chànggē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("哥哥:Gēge", "在:zài", "工作:gōngzuò", "北京:Běijīng"),
        correctAnswer = "哥哥,在,北京,工作",
        audioToSpeak = "哥哥在北京工作。"
    ),
    Exercise(
        id = "u6_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐很喜欢唱歌",
        targetPinyin = "Jiějie hěn xǐhuan chànggē",
        targetTranslation = "Kakak perempuan sangat suka menyanyi.",
        dialogueSpeakerText = "哥哥在北京工作",
        dialogueSpeakerPinyin = "Gēge zài Běijīng gōngzuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("姐姐:Jiějie", "很:hěn", "唱歌:chànggē", "喜欢:xǐhuan"),
        correctAnswer = "姐姐,很,喜欢,唱歌",
        audioToSpeak = "姐姐很喜欢唱歌。"
    ),
    Exercise(
        id = "u6_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥在北京工作",
        targetPinyin = "Gēge zài Běijīng gōngzuò",
        targetTranslation = "Kakak laki-laki bekerja di Beijing.",
        sentenceWithBlank = "____ 在 北京 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "工作:gōngzuò", "在:zài", "北京:Běijīng"),
        correctAnswer = "哥哥,工作",
        audioToSpeak = "哥哥在北京工作。"
    ),
    Exercise(
        id = "u6_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐很喜欢唱歌",
        targetPinyin = "Jiějie hěn xǐhuan chànggē",
        targetTranslation = "Kakak perempuan sangat suka menyanyi.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "唱歌:chànggē", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "姐姐,唱歌",
        audioToSpeak = "姐姐很喜欢唱歌。"
    ),
    Exercise(
        id = "u6_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        targetTranslation = "kakak laki-laki",
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "哥哥",
        pictureOptions = listOf(
            PictureOption("u6_s2_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u6_s2_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u6_s2_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s2_p1_p1_1", "kakak laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u6_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        targetTranslation = "kakak perempuan",
        correctAnswer = "kakak perempuan",
        audioToSpeak = "姐姐",
        pictureOptions = listOf(
            PictureOption("u6_s2_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u6_s2_p1_p2_1", "kakak perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s2_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u6_s2_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u6_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s2_p1_q3_pc1_opt4", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s2_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s2_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s2_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u6_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s2_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s2_p1_q3_pc2_opt3", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s2_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u6_s2_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u6_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s2_p1_q3_1", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u6_s2_p1_q3_2", "姐姐", "jiějie", "kakak perempuan"),
            MatchPairItem("u6_s2_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s2_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakak laki-laki",
        sentenceWithBlank = "哥哥 (________)",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "哥哥"
    ),
    Exercise(
        id = "u6_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakak perempuan",
        sentenceWithBlank = "姐姐 (________)",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        correctAnswer = "jiejie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "姐姐"
    ),
    Exercise(
        id = "u6_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 在 北京 工作",
        targetPinyin = "Gēge zài Běijīng gōngzuò",
        targetTranslation = "Kakak laki-laki bekerja di Beijing.",
        options = listOf(
            "Kakak laki-laki bekerja di Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak laki-laki bekerja di Beijing.",
        audioToSpeak = "哥哥在北京工作。"
    ),
    Exercise(
        id = "u6_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 很 喜欢 唱歌",
        targetPinyin = "Jiějie hěn xǐhuan chànggē",
        targetTranslation = "Kakak perempuan sangat suka menyanyi.",
        options = listOf(
            "Kakak perempuan sangat suka menyanyi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak perempuan sangat suka menyanyi.",
        audioToSpeak = "姐姐很喜欢唱歌。"
    ),
    Exercise(
        id = "u6_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "哥哥 在 北京 工作",
        targetPinyin = "Gēge zài Běijīng gōngzuò",
        targetTranslation = "Kakak laki-laki bekerja di Beijing.",
        sentenceWithBlank = "________ bekerja di Beijing.",
        options = listOf("kakak perempuan", "ibu", "ayah", "kakak laki-laki"),
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "哥哥在北京工作。"
    ),
    Exercise(
        id = "u6_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki bekerja di Beijing.",
        targetHanzi = "哥哥 在 北京 工作",
        targetPinyin = "Gēge zài Běijīng gōngzuò",
        wordChips = listOf("哥哥:Gēge", "在:zài", "工作:gōngzuò", "北京:Běijīng"),
        correctAnswer = "哥哥,在,北京,工作",
        illustrationRes = 0,
        audioToSpeak = "哥哥在北京工作。"
    ),
    Exercise(
        id = "u6_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakak perempuan sangat suka menyanyi.",
        targetHanzi = "姐姐 很 喜欢 唱歌",
        targetPinyin = "Jiějie hěn xǐhuan chànggē",
        wordChips = listOf("姐姐:Jiějie", "很:hěn", "唱歌:chànggē", "喜欢:xǐhuan"),
        correctAnswer = "姐姐,很,喜欢,唱歌",
        audioToSpeak = "姐姐很喜欢唱歌。"
    )
)

val bab6Stage2Part2Exercises = listOf(
    Exercise(
        id = "u6_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        targetTranslation = "kakak laki-laki",
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "哥哥",
        pictureOptions = listOf(
            PictureOption("u6_s2_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u6_s2_p2_p1_1", "kakak laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s2_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u6_s2_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u6_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        targetTranslation = "kakak perempuan",
        correctAnswer = "kakak perempuan",
        audioToSpeak = "姐姐",
        pictureOptions = listOf(
            PictureOption("u6_s2_p2_p2_1", "kakak perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s2_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u6_s2_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u6_s2_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u6_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s2_p2_q3_pc1_opt2", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s2_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s2_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u6_s2_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u6_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s2_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u6_s2_p2_q3_pc2_opt3", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s2_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u6_s2_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u6_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s2_p2_q3_1", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u6_s2_p2_q3_2", "姐姐", "jiějie", "kakak perempuan"),
            MatchPairItem("u6_s2_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s2_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakak laki-laki",
        sentenceWithBlank = "哥哥 (________)",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "哥哥"
    ),
    Exercise(
        id = "u6_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakak perempuan",
        sentenceWithBlank = "姐姐 (________)",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        correctAnswer = "jiejie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "姐姐"
    ),
    Exercise(
        id = "u6_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 哥哥 比我 大 三 岁",
        targetPinyin = "Wǒ gēge bǐwǒ dà sān suì",
        targetTranslation = "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
        options = listOf(
            "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
        audioToSpeak = "我哥哥比我大三岁。"
    ),
    Exercise(
        id = "u6_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 周末 经常给 我们 做 蛋糕",
        targetPinyin = "Jiějie zhōumò jīngchánggěi wǒmen zuò dàngāo",
        targetTranslation = "Kakak perempuan akhir pekan sering membuatkan kami kue.",
        options = listOf(
            "Kakak perempuan akhir pekan sering membuatkan kami kue.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak perempuan akhir pekan sering membuatkan kami kue.",
        audioToSpeak = "姐姐周末经常给我们做蛋糕。"
    ),
    Exercise(
        id = "u6_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 哥哥 比我 大 三 岁",
        targetPinyin = "Wǒ gēge bǐwǒ dà sān suì",
        targetTranslation = "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
        sentenceWithBlank = "________ saya lebih tua tiga tahun dari saya.",
        options = listOf("kakak laki-laki", "ibu", "ayah", "kakak perempuan"),
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "我哥哥比我大三岁。"
    ),
    Exercise(
        id = "u6_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki saya lebih tua tiga tahun dari saya.",
        targetHanzi = "我 哥哥 比我 大 三 岁",
        targetPinyin = "Wǒ gēge bǐwǒ dà sān suì",
        wordChips = listOf("大:dà", "岁:suì", "哥哥:gēge", "我:Wǒ", "比我:bǐwǒ", "三:sān"),
        correctAnswer = "我,哥哥,比我,大,三,岁",
        illustrationRes = 0,
        audioToSpeak = "我哥哥比我大三岁。"
    ),
    Exercise(
        id = "u6_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakak perempuan akhir pekan sering membuatkan kami kue.",
        targetHanzi = "姐姐 周末 经常给 我们 做 蛋糕",
        targetPinyin = "Jiějie zhōumò jīngchánggěi wǒmen zuò dàngāo",
        wordChips = listOf("蛋糕:dàngāo", "姐姐:Jiějie", "经常给:jīngchánggěi", "我们:wǒmen", "周末:zhōumò", "做:zuò"),
        correctAnswer = "姐姐,周末,经常给,我们,做,蛋糕",
        audioToSpeak = "姐姐周末经常给我们做蛋糕。"
    )
)
