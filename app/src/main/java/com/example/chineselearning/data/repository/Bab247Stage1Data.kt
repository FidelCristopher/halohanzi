package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 1: Kasus, Arsip & Pencarian Data
 * Kosakata: 案例 (ànlì), 档案 (dàng'àn), 查询 (cháxún)
 */

val bab247Stage1Part1Exercises = listOf(
    Exercise(
        id = "u247_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师在课上分析了一个经典案例",
        targetPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        targetTranslation = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        dialogueSpeakerText = "手机上随时可以查询快递物流信息",
        dialogueSpeakerPinyin = "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "一个:yígè", "老师:Lǎoshī", "经典:jīngdiǎn", "在:zài", "分析:fēnxī", "课上:kèshàng", "案例:ànlì"),
        correctAnswer = "老师,在,课上,分析,了,一个,经典,案例",
        audioToSpeak = "老师在课上分析了一个经典案例。"
    ),
    Exercise(
        id = "u247_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机上随时可以查询快递物流信息",
        targetPinyin = "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī",
        targetTranslation = "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
        dialogueSpeakerText = "老师在课上分析了一个经典案例",
        dialogueSpeakerPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "物流:wùliú", "信息:xìnxī", "查询:cháxún", "快递:kuàidì", "随时:suíshí", "上:shàng", "手机:Shǒujī"),
        correctAnswer = "手机,上,随时,可以,查询,快递,物流,信息",
        audioToSpeak = "手机上随时可以查询快递物流信息。"
    ),
    Exercise(
        id = "u247_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师在课上分析了一个经典案例",
        targetPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        targetTranslation = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        sentenceWithBlank = "____ 在 课上 分析 了 一个 经典 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "案例:ànlì", "了:le", "一个:yígè"),
        correctAnswer = "老师,案例",
        audioToSpeak = "老师在课上分析了一个经典案例。"
    ),
    Exercise(
        id = "u247_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机上随时可以查询快递物流信息",
        targetPinyin = "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī",
        targetTranslation = "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
        sentenceWithBlank = "____ 上 随时 可以 查询 快递 物流 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "信息:xìnxī", "可以:kěyǐ", "物流:wùliú"),
        correctAnswer = "手机,信息",
        audioToSpeak = "手机上随时可以查询快递物流信息。"
    ),
    Exercise(
        id = "u247_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s1_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u247_s1_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u247_s1_p1_p1_1", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s1_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u247_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s1_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u247_s1_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u247_s1_p1_p2_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u247_s1_p1_p2_1", "arsip / berkas", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u247_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查询",
        targetPinyin = "cháxún",
        targetTranslation = "mengecek / menelusuri",
        correctAnswer = "mengecek / menelusuri",
        audioToSpeak = "查询",
        pictureOptions = listOf(
            PictureOption("u247_s1_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u247_s1_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u247_s1_p1_q3_pc1_opt3", "mengecek / menelusuri", "", R.drawable.art_action_search, true),
            PictureOption("u247_s1_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u247_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公正",
        targetPinyin = "gōngzhèng",
        targetTranslation = "adil / objektif",
        correctAnswer = "adil / objektif",
        audioToSpeak = "公正",
        pictureOptions = listOf(
            PictureOption("u247_s1_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u247_s1_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u247_s1_p1_q3_pc2_opt3", "adil / objektif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u247_s1_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u247_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s1_p1_q3_1", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s1_p1_q3_2", "档案", "dàng'àn", "arsip / berkas"),
            MatchPairItem("u247_s1_p1_q3_3", "查询", "cháxún", "mengecek / menelusuri"),
            MatchPairItem("u247_s1_p1_q3_4", "公正", "gōngzhèng", "adil / objektif")
        )
    ),
    Exercise(
        id = "u247_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kasus / studi kasus",
        sentenceWithBlank = "案例 (________)",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        correctAnswer = "anli",
        keyboardKeys = listOf("a", "n", "l", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "案例"
    ),
    Exercise(
        id = "u247_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arsip / berkas",
        sentenceWithBlank = "档案 (________)",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        correctAnswer = "dangan",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "档案"
    ),
    Exercise(
        id = "u247_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 在 课上 分析 了 一个 经典 案例",
        targetPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        targetTranslation = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        options = listOf(
            "Guru menganalisis sebuah studi kasus klasik di kelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        audioToSpeak = "老师在课上分析了一个经典案例。"
    ),
    Exercise(
        id = "u247_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 上 随时 可以 查询 快递 物流 信息",
        targetPinyin = "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī",
        targetTranslation = "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
        options = listOf(
            "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
        audioToSpeak = "手机上随时可以查询快递物流信息。"
    ),
    Exercise(
        id = "u247_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师 在 课上 分析 了 一个 经典 案例",
        targetPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        targetTranslation = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        sentenceWithBlank = "Guru menganalisis sebuah studi ________ klasik di kelas.",
        options = listOf("arsip", "mengecek", "adil", "kasus"),
        correctAnswer = "kasus",
        audioToSpeak = "老师在课上分析了一个经典案例。"
    ),
    Exercise(
        id = "u247_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menganalisis sebuah studi kasus klasik di kelas.",
        targetHanzi = "老师 在 课上 分析 了 一个 经典 案例",
        targetPinyin = "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì",
        wordChips = listOf("了:le", "一个:yígè", "老师:Lǎoshī", "经典:jīngdiǎn", "在:zài", "分析:fēnxī", "课上:kèshàng", "案例:ànlì"),
        correctAnswer = "老师,在,课上,分析,了,一个,经典,案例",
        illustrationRes = 0,
        audioToSpeak = "老师在课上分析了一个经典案例。"
    ),
    Exercise(
        id = "u247_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di ponsel kita bisa mengecek info pengiriman paket kapan saja.",
        targetHanzi = "手机 上 随时 可以 查询 快递 物流 信息",
        targetPinyin = "Shǒujī shàng suíshí kěyǐ cháxún kuàidì wùliú xìnxī",
        wordChips = listOf("可以:kěyǐ", "物流:wùliú", "信息:xìnxī", "查询:cháxún", "快递:kuàidì", "随时:suíshí", "上:shàng", "手机:Shǒujī"),
        correctAnswer = "手机,上,随时,可以,查询,快递,物流,信息",
        audioToSpeak = "手机上随时可以查询快递物流信息。"
    )
)

val bab247Stage1Part2Exercises = listOf(
    Exercise(
        id = "u247_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s1_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u247_s1_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u247_s1_p2_p1_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u247_s1_p2_p1_1", "arsip / berkas", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u247_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查询",
        targetPinyin = "cháxún",
        targetTranslation = "mengecek / menelusuri",
        correctAnswer = "mengecek / menelusuri",
        audioToSpeak = "查询",
        pictureOptions = listOf(
            PictureOption("u247_s1_p2_p2_1", "mengecek / menelusuri", "", R.drawable.art_action_search, true),
            PictureOption("u247_s1_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u247_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u247_s1_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u247_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s1_p2_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s1_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u247_s1_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u247_s1_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u247_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公正",
        targetPinyin = "gōngzhèng",
        targetTranslation = "adil / objektif",
        correctAnswer = "adil / objektif",
        audioToSpeak = "公正",
        pictureOptions = listOf(
            PictureOption("u247_s1_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u247_s1_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u247_s1_p2_q3_pc2_opt4", "adil / objektif", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u247_s1_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u247_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s1_p2_q3_1", "档案", "dàng'àn", "arsip / berkas"),
            MatchPairItem("u247_s1_p2_q3_2", "查询", "cháxún", "mengecek / menelusuri"),
            MatchPairItem("u247_s1_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s1_p2_q3_4", "公正", "gōngzhèng", "adil / objektif")
        )
    ),
    Exercise(
        id = "u247_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arsip / berkas",
        sentenceWithBlank = "档案 (________)",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        correctAnswer = "dangan",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "档案"
    ),
    Exercise(
        id = "u247_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengecek / menelusuri",
        sentenceWithBlank = "查询 (________)",
        targetHanzi = "查询",
        targetPinyin = "cháxún",
        correctAnswer = "chaxun",
        keyboardKeys = listOf("c", "h", "a", "x", "u", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "查询"
    ),
    Exercise(
        id = "u247_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 把 员工 档案 整理 得 井井有条",
        targetPinyin = "Gōngsī bǎ yuángōng dàng'àn zhěnglǐ de jǐngjǐngyǒutiáo",
        targetTranslation = "Perusahaan menata arsip karyawan dengan sangat rapi.",
        options = listOf(
            "Perusahaan menata arsip karyawan dengan sangat rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan menata arsip karyawan dengan sangat rapi.",
        audioToSpeak = "公司把员工档案整理得井井有条。"
    ),
    Exercise(
        id = "u247_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 在 哪里 可以 查询 考试 成绩",
        targetPinyin = "Qǐngwèn zài nǎlǐ kěyǐ cháxún kǎoshì chéngjì",
        targetTranslation = "Permisi, di mana saya bisa mengecek nilai ujian?",
        options = listOf(
            "Permisi, di mana saya bisa mengecek nilai ujian?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, di mana saya bisa mengecek nilai ujian?",
        audioToSpeak = "请问在哪里可以查询考试成绩。"
    ),
    Exercise(
        id = "u247_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公司 把 员工 档案 整理 得 井井有条",
        targetPinyin = "Gōngsī bǎ yuángōng dàng'àn zhěnglǐ de jǐngjǐngyǒutiáo",
        targetTranslation = "Perusahaan menata arsip karyawan dengan sangat rapi.",
        sentenceWithBlank = "Perusahaan menata ________ karyawan dengan sangat rapi.",
        options = listOf("kasus", "adil", "mengecek", "arsip"),
        correctAnswer = "arsip",
        audioToSpeak = "公司把员工档案整理得井井有条。"
    ),
    Exercise(
        id = "u247_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan menata arsip karyawan dengan sangat rapi.",
        targetHanzi = "公司 把 员工 档案 整理 得 井井有条",
        targetPinyin = "Gōngsī bǎ yuángōng dàng'àn zhěnglǐ de jǐngjǐngyǒutiáo",
        wordChips = listOf("档案:dàng'àn", "整理:zhěnglǐ", "员工:yuángōng", "井井有条:jǐngjǐngyǒutiáo", "得:de", "把:bǎ", "公司:Gōngsī"),
        correctAnswer = "公司,把,员工,档案,整理,得,井井有条",
        illustrationRes = 0,
        audioToSpeak = "公司把员工档案整理得井井有条。"
    ),
    Exercise(
        id = "u247_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, di mana saya bisa mengecek nilai ujian?",
        targetHanzi = "请问 在 哪里 可以 查询 考试 成绩",
        targetPinyin = "Qǐngwèn zài nǎlǐ kěyǐ cháxún kǎoshì chéngjì",
        wordChips = listOf("考试:kǎoshì", "在:zài", "可以:kěyǐ", "请问:Qǐngwèn", "查询:cháxún", "哪里:nǎlǐ", "成绩:chéngjì"),
        correctAnswer = "请问,在,哪里,可以,查询,考试,成绩",
        audioToSpeak = "请问在哪里可以查询考试成绩。"
    )
)
