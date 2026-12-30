package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 4: Komputer & Tuan
 * Kosakata: 电脑 (diànnǎo), 先生 (xiānsheng)
 */

val bab12Stage4Part1Exercises = listOf(
    Exercise(
        id = "u12_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我用电脑办公",
        targetPinyin = "Wǒ yòng diànnǎo bàngōng",
        targetTranslation = "Saya bekerja menggunakan komputer.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "电脑:diànnǎo", "办公:bàngōng", "用:yòng"),
        correctAnswer = "我,用,电脑,办公",
        audioToSpeak = "我用电脑办公。"
    ),
    Exercise(
        id = "u12_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王先生您好",
        targetPinyin = "Wáng xiānsheng nín hǎo",
        targetTranslation = "Halo, Bapak Wang.",
        dialogueSpeakerText = "你好！很高兴见到你！",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ!",
        dialogueBlankIsFirst = false,
        wordChips = listOf("王:Wáng", "您:nín", "先生:xiānsheng", "好:hǎo"),
        correctAnswer = "王,先生,您,好",
        audioToSpeak = "王先生您好。"
    ),
    Exercise(
        id = "u12_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我用电脑办公",
        targetPinyin = "Wǒ yòng diànnǎo bàngōng",
        targetTranslation = "Saya bekerja menggunakan komputer.",
        sentenceWithBlank = "____ 用 电脑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "办公:bàngōng", "电脑:diànnǎo", "用:yòng"),
        correctAnswer = "我,办公",
        audioToSpeak = "我用电脑办公。"
    ),
    Exercise(
        id = "u12_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王先生您好",
        targetPinyin = "Wáng xiānsheng nín hǎo",
        targetTranslation = "Halo, Bapak Wang.",
        sentenceWithBlank = "____ 先生 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "好:hǎo", "您:nín", "先生:xiānsheng"),
        correctAnswer = "王,好",
        audioToSpeak = "王先生您好。"
    ),
    Exercise(
        id = "u12_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电脑",
        targetPinyin = "diànnǎo",
        targetTranslation = "komputer / laptop",
        correctAnswer = "komputer / laptop",
        audioToSpeak = "电脑",
        pictureOptions = listOf(
            PictureOption("u12_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u12_s4_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u12_s4_p1_p1_1", "komputer / laptop", "", R.drawable.art_work_computer, true)
        )
    ),
    Exercise(
        id = "u12_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先生",
        targetPinyin = "xiānsheng",
        targetTranslation = "Tuan / Bapak",
        correctAnswer = "Tuan / Bapak",
        audioToSpeak = "先生",
        pictureOptions = listOf(
            PictureOption("u12_s4_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u12_s4_p1_p2_1", "Tuan / Bapak", "", R.drawable.art_fam_father, true),
            PictureOption("u12_s4_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u12_s4_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u12_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s4_p1_q3_pc1_opt3", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u12_s4_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s4_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u12_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s4_p1_q3_pc2_opt1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s4_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u12_s4_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u12_s4_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u12_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s4_p1_q3_1", "电脑", "diànnǎo", "komputer / laptop"),
            MatchPairItem("u12_s4_p1_q3_2", "先生", "xiānsheng", "Tuan / Bapak"),
            MatchPairItem("u12_s4_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s4_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komputer / laptop",
        sentenceWithBlank = "电脑 (________)",
        targetHanzi = "电脑",
        targetPinyin = "diànnǎo",
        correctAnswer = "diannao",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "电脑"
    ),
    Exercise(
        id = "u12_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tuan / Bapak",
        sentenceWithBlank = "先生 (________)",
        targetHanzi = "先生",
        targetPinyin = "xiānsheng",
        correctAnswer = "xiansheng",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "g", "o", "u", "b", "d"),
        audioToSpeak = "先生"
    ),
    Exercise(
        id = "u12_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 用 电脑 办公",
        targetPinyin = "Wǒ yòng diànnǎo bàngōng",
        targetTranslation = "Saya bekerja menggunakan komputer.",
        options = listOf(
            "Saya bekerja menggunakan komputer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bekerja menggunakan komputer.",
        audioToSpeak = "我用电脑办公。"
    ),
    Exercise(
        id = "u12_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 先生 您 好",
        targetPinyin = "Wáng xiānsheng nín hǎo",
        targetTranslation = "Halo, Bapak Wang.",
        options = listOf(
            "Halo, Bapak Wang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo, Bapak Wang.",
        audioToSpeak = "王先生您好。"
    ),
    Exercise(
        id = "u12_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 用 电脑 办公",
        targetPinyin = "Wǒ yòng diànnǎo bàngōng",
        targetTranslation = "Saya bekerja menggunakan komputer.",
        sentenceWithBlank = "Saya bekerja menggunakan ________.",
        options = listOf("berangkat kerja", "komputer", "bekerja", "perusahaan"),
        correctAnswer = "komputer",
        audioToSpeak = "我用电脑办公。"
    ),
    Exercise(
        id = "u12_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bekerja menggunakan komputer.",
        targetHanzi = "我 用 电脑 办公",
        targetPinyin = "Wǒ yòng diànnǎo bàngōng",
        wordChips = listOf("我:Wǒ", "电脑:diànnǎo", "办公:bàngōng", "用:yòng"),
        correctAnswer = "我,用,电脑,办公",
        illustrationRes = 0,
        audioToSpeak = "我用电脑办公。"
    ),
    Exercise(
        id = "u12_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Halo, Bapak Wang.",
        targetHanzi = "王 先生 您 好",
        targetPinyin = "Wáng xiānsheng nín hǎo",
        wordChips = listOf("王:Wáng", "您:nín", "先生:xiānsheng", "好:hǎo"),
        correctAnswer = "王,先生,您,好",
        audioToSpeak = "王先生您好。"
    )
)

val bab12Stage4Part2Exercises = listOf(
    Exercise(
        id = "u12_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电脑",
        targetPinyin = "diànnǎo",
        targetTranslation = "komputer / laptop",
        correctAnswer = "komputer / laptop",
        audioToSpeak = "电脑",
        pictureOptions = listOf(
            PictureOption("u12_s4_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u12_s4_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u12_s4_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u12_s4_p2_p1_1", "komputer / laptop", "", R.drawable.art_work_computer, true)
        )
    ),
    Exercise(
        id = "u12_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先生",
        targetPinyin = "xiānsheng",
        targetTranslation = "Tuan / Bapak",
        correctAnswer = "Tuan / Bapak",
        audioToSpeak = "先生",
        pictureOptions = listOf(
            PictureOption("u12_s4_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u12_s4_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u12_s4_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s4_p2_p2_1", "Tuan / Bapak", "", R.drawable.art_fam_father, true)
        )
    ),
    Exercise(
        id = "u12_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s4_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u12_s4_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u12_s4_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u12_s4_p2_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s4_p2_q3_pc2_opt2", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s4_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s4_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u12_s4_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u12_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s4_p2_q3_1", "电脑", "diànnǎo", "komputer / laptop"),
            MatchPairItem("u12_s4_p2_q3_2", "先生", "xiānsheng", "Tuan / Bapak"),
            MatchPairItem("u12_s4_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s4_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komputer / laptop",
        sentenceWithBlank = "电脑 (________)",
        targetHanzi = "电脑",
        targetPinyin = "diànnǎo",
        correctAnswer = "diannao",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "电脑"
    ),
    Exercise(
        id = "u12_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tuan / Bapak",
        sentenceWithBlank = "先生 (________)",
        targetHanzi = "先生",
        targetPinyin = "xiānsheng",
        correctAnswer = "xiansheng",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "e", "g", "o", "u", "b", "d"),
        audioToSpeak = "先生"
    ),
    Exercise(
        id = "u12_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这台新 电脑 运行 得 非常 快",
        targetPinyin = "Zhètáixīn diànnǎo yùnxíng de fēicháng kuài",
        targetTranslation = "Komputer baru ini berjalan sangat cepat.",
        options = listOf(
            "Komputer baru ini berjalan sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komputer baru ini berjalan sangat cepat.",
        audioToSpeak = "这台新电脑运行得非常快。"
    ),
    Exercise(
        id = "u12_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问李 先生 现在 在 办公室 吗",
        targetPinyin = "QǐngwènLǐ xiānsheng xiànzài zài bàngōngshì ma",
        targetTranslation = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?",
        options = listOf(
            "Permisi, apakah Bapak Li sekarang ada di ruang kantor?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?",
        audioToSpeak = "请问李先生现在在办公室吗。"
    ),
    Exercise(
        id = "u12_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这台新 电脑 运行 得 非常 快",
        targetPinyin = "Zhètáixīn diànnǎo yùnxíng de fēicháng kuài",
        targetTranslation = "Komputer baru ini berjalan sangat cepat.",
        sentenceWithBlank = "________ baru ini berjalan sangat cepat.",
        options = listOf("perusahaan", "bekerja", "berangkat kerja", "komputer"),
        correctAnswer = "komputer",
        audioToSpeak = "这台新电脑运行得非常快。"
    ),
    Exercise(
        id = "u12_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer baru ini berjalan sangat cepat.",
        targetHanzi = "这台新 电脑 运行 得 非常 快",
        targetPinyin = "Zhètáixīn diànnǎo yùnxíng de fēicháng kuài",
        wordChips = listOf("得:de", "这台新:Zhètáixīn", "运行:yùnxíng", "快:kuài", "非常:fēicháng", "电脑:diànnǎo"),
        correctAnswer = "这台新,电脑,运行,得,非常,快",
        illustrationRes = 0,
        audioToSpeak = "这台新电脑运行得非常快。"
    ),
    Exercise(
        id = "u12_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, apakah Bapak Li sekarang ada di ruang kantor?",
        targetHanzi = "请问李 先生 现在 在 办公室 吗",
        targetPinyin = "QǐngwènLǐ xiānsheng xiànzài zài bàngōngshì ma",
        wordChips = listOf("办公室:bàngōngshì", "现在:xiànzài", "在:zài", "请问李:QǐngwènLǐ", "先生:xiānsheng", "吗:ma"),
        correctAnswer = "请问李,先生,现在,在,办公室,吗",
        audioToSpeak = "请问李先生现在在办公室吗。"
    )
)
