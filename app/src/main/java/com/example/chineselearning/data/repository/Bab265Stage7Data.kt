package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 7: Tulang Leher & Mabuk Kendaraan
 * Kosakata: 颈椎 (jǐngzhuī), 晕车 (yùnchē)
 */

val bab265Stage7Part1Exercises = listOf(
    Exercise(
        id = "u265_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长时间低头看手机很容易伤害颈椎",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        targetTranslation = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        dialogueSpeakerText = "坐长途大巴如果容易晕车可以坐前排",
        dialogueSpeakerPinyin = "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("颈椎:jǐngzhuī", "手机:shǒujī", "很:hěn", "看:kàn", "长时间:Chángshíjiān", "低头:dītóu", "伤害:shānghài", "容易:róngyì"),
        correctAnswer = "长时间,低头,看,手机,很,容易,伤害,颈椎",
        audioToSpeak = "长时间低头看手机很容易伤害颈椎。"
    ),
    Exercise(
        id = "u265_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐长途大巴如果容易晕车可以坐前排",
        targetPinyin = "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái",
        targetTranslation = "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
        dialogueSpeakerText = "长时间低头看手机很容易伤害颈椎",
        dialogueSpeakerPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐:zuò", "可以:kěyǐ", "前排:qiánpái", "坐长途:Zuòchángtú", "大巴:dàbā", "容易:róngyì", "如果:rúguǒ", "晕车:yùnchē"),
        correctAnswer = "坐长途,大巴,如果,容易,晕车,可以,坐,前排",
        audioToSpeak = "坐长途大巴如果容易晕车可以坐前排。"
    ),
    Exercise(
        id = "u265_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长时间低头看手机很容易伤害颈椎",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        targetTranslation = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        sentenceWithBlank = "____ 低头 看 手机 很 容易 伤害 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长时间:Chángshíjiān", "颈椎:jǐngzhuī", "手机:shǒujī", "很:hěn"),
        correctAnswer = "长时间,颈椎",
        audioToSpeak = "长时间低头看手机很容易伤害颈椎。"
    ),
    Exercise(
        id = "u265_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐长途大巴如果容易晕车可以坐前排",
        targetPinyin = "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái",
        targetTranslation = "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
        sentenceWithBlank = "____ 大巴 如果 容易 晕车 可以 坐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐长途:Zuòchángtú", "前排:qiánpái", "坐:zuò", "可以:kěyǐ"),
        correctAnswer = "坐长途,前排",
        audioToSpeak = "坐长途大巴如果容易晕车可以坐前排。"
    ),
    Exercise(
        id = "u265_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颈椎",
        targetPinyin = "jǐngzhuī",
        targetTranslation = "tulang leher (serviks)",
        correctAnswer = "tulang leher (serviks)",
        audioToSpeak = "颈椎",
        pictureOptions = listOf(
            PictureOption("u265_s7_p1_p1_1", "tulang leher (serviks)", "", R.drawable.art_tour_travel, true),
            PictureOption("u265_s7_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u265_s7_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u265_s7_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u265_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晕车",
        targetPinyin = "yùnchē",
        targetTranslation = "mabuk darat / kendaraan",
        correctAnswer = "mabuk darat / kendaraan",
        audioToSpeak = "晕车",
        pictureOptions = listOf(
            PictureOption("u265_s7_p1_p2_1", "mabuk darat / kendaraan", "", R.drawable.art_action_drink, true),
            PictureOption("u265_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u265_s7_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u265_s7_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u265_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s7_p1_q3_pc1_opt2", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s7_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u265_s7_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u265_s7_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u265_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s7_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u265_s7_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s7_p1_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s7_p1_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u265_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s7_p1_q3_1", "颈椎", "jǐngzhuī", "tulang leher (serviks)"),
            MatchPairItem("u265_s7_p1_q3_2", "晕车", "yùnchē", "mabuk darat / kendaraan"),
            MatchPairItem("u265_s7_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s7_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tulang leher (serviks)",
        sentenceWithBlank = "颈椎 (________)",
        targetHanzi = "颈椎",
        targetPinyin = "jǐngzhuī",
        correctAnswer = "jingzhui",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "颈椎"
    ),
    Exercise(
        id = "u265_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mabuk darat / kendaraan",
        sentenceWithBlank = "晕车 (________)",
        targetHanzi = "晕车",
        targetPinyin = "yùnchē",
        correctAnswer = "yunche",
        keyboardKeys = listOf("y", "u", "n", "c", "h", "e", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "晕车"
    ),
    Exercise(
        id = "u265_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长时间 低头 看 手机 很 容易 伤害 颈椎",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        targetTranslation = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        options = listOf(
            "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        audioToSpeak = "长时间低头看手机很容易伤害颈椎。"
    ),
    Exercise(
        id = "u265_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐长途 大巴 如果 容易 晕车 可以 坐 前排",
        targetPinyin = "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái",
        targetTranslation = "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
        options = listOf(
            "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
        audioToSpeak = "坐长途大巴如果容易晕车可以坐前排。"
    ),
    Exercise(
        id = "u265_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "长时间 低头 看 手机 很 容易 伤害 颈椎",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        targetTranslation = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        sentenceWithBlank = "Menunduk menatap ponsel terlalu lama mudah mencederai ________.",
        options = listOf("tulang leher (serviks)", "melestarikan & meneruskan", "mewarisi", "belajar dari pengalaman lain"),
        correctAnswer = "tulang leher (serviks)",
        audioToSpeak = "长时间低头看手机很容易伤害颈椎。"
    ),
    Exercise(
        id = "u265_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.",
        targetHanzi = "长时间 低头 看 手机 很 容易 伤害 颈椎",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī",
        wordChips = listOf("颈椎:jǐngzhuī", "手机:shǒujī", "很:hěn", "看:kàn", "长时间:Chángshíjiān", "低头:dītóu", "伤害:shānghài", "容易:róngyì"),
        correctAnswer = "长时间,低头,看,手机,很,容易,伤害,颈椎",
        illustrationRes = 0,
        audioToSpeak = "长时间低头看手机很容易伤害颈椎。"
    ),
    Exercise(
        id = "u265_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika mudah mabuk darat saat naik bus jarak jauh, duduklah di depan.",
        targetHanzi = "坐长途 大巴 如果 容易 晕车 可以 坐 前排",
        targetPinyin = "Zuòchángtú dàbā rúguǒ róngyì yùnchē kěyǐ zuò qiánpái",
        wordChips = listOf("坐:zuò", "可以:kěyǐ", "前排:qiánpái", "坐长途:Zuòchángtú", "大巴:dàbā", "容易:róngyì", "如果:rúguǒ", "晕车:yùnchē"),
        correctAnswer = "坐长途,大巴,如果,容易,晕车,可以,坐,前排",
        audioToSpeak = "坐长途大巴如果容易晕车可以坐前排。"
    )
)

val bab265Stage7Part2Exercises = listOf(
    Exercise(
        id = "u265_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颈椎",
        targetPinyin = "jǐngzhuī",
        targetTranslation = "tulang leher (serviks)",
        correctAnswer = "tulang leher (serviks)",
        audioToSpeak = "颈椎",
        pictureOptions = listOf(
            PictureOption("u265_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u265_s7_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u265_s7_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u265_s7_p2_p1_1", "tulang leher (serviks)", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u265_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晕车",
        targetPinyin = "yùnchē",
        targetTranslation = "mabuk darat / kendaraan",
        correctAnswer = "mabuk darat / kendaraan",
        audioToSpeak = "晕车",
        pictureOptions = listOf(
            PictureOption("u265_s7_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u265_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u265_s7_p2_p2_1", "mabuk darat / kendaraan", "", R.drawable.art_action_drink, true),
            PictureOption("u265_s7_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u265_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s7_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u265_s7_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s7_p2_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s7_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u265_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s7_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u265_s7_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u265_s7_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u265_s7_p2_q3_pc2_opt4", "mewarisi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u265_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s7_p2_q3_1", "颈椎", "jǐngzhuī", "tulang leher (serviks)"),
            MatchPairItem("u265_s7_p2_q3_2", "晕车", "yùnchē", "mabuk darat / kendaraan"),
            MatchPairItem("u265_s7_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s7_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tulang leher (serviks)",
        sentenceWithBlank = "颈椎 (________)",
        targetHanzi = "颈椎",
        targetPinyin = "jǐngzhuī",
        correctAnswer = "jingzhui",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "颈椎"
    ),
    Exercise(
        id = "u265_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mabuk darat / kendaraan",
        sentenceWithBlank = "晕车 (________)",
        targetHanzi = "晕车",
        targetPinyin = "yùnchē",
        correctAnswer = "yunche",
        keyboardKeys = listOf("y", "u", "n", "c", "h", "e", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "晕车"
    ),
    Exercise(
        id = "u265_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 一小时 记得 抬头 放松 一下 颈椎",
        targetPinyin = "Gōngzuò yìxiǎoshí jìde táitóu fàngsōng yíxià jǐngzhuī",
        targetTranslation = "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher.",
        options = listOf(
            "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher.",
        audioToSpeak = "工作一小时记得抬头放松一下颈椎。"
    ),
    Exercise(
        id = "u265_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 车上 看书 很容易 引起 头晕 和 晕车",
        targetPinyin = "Zài chēshàng kànshū hěnróngyì yǐnqǐ tóuyūn hé yùnchē",
        targetTranslation = "Membaca buku di dalam mobil sangat mudah memicu pusing dan mabuk darat.",
        options = listOf(
            "Membaca buku di dalam mobil sangat mudah memicu pusing dan mabuk darat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca buku di dalam mobil sangat mudah memicu pusing dan mabuk darat.",
        audioToSpeak = "在车上看书很容易引起头晕和晕车。"
    ),
    Exercise(
        id = "u265_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "工作 一小时 记得 抬头 放松 一下 颈椎",
        targetPinyin = "Gōngzuò yìxiǎoshí jìde táitóu fàngsōng yíxià jǐngzhuī",
        targetTranslation = "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher.",
        sentenceWithBlank = "Arti dari 「颈椎」 adalah ________.",
        options = listOf("tulang leher (serviks)", "melestarikan & meneruskan", "mewarisi", "belajar dari pengalaman lain"),
        correctAnswer = "tulang leher (serviks)",
        audioToSpeak = "工作一小时记得抬头放松一下颈椎。"
    ),
    Exercise(
        id = "u265_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah bekerja satu jam, ingat angkat kepala untuk merilekskan leher.",
        targetHanzi = "工作 一小时 记得 抬头 放松 一下 颈椎",
        targetPinyin = "Gōngzuò yìxiǎoshí jìde táitóu fàngsōng yíxià jǐngzhuī",
        wordChips = listOf("一小时:yìxiǎoshí", "抬头:táitóu", "放松:fàngsōng", "记得:jìde", "颈椎:jǐngzhuī", "工作:Gōngzuò", "一下:yíxià"),
        correctAnswer = "工作,一小时,记得,抬头,放松,一下,颈椎",
        illustrationRes = 0,
        audioToSpeak = "工作一小时记得抬头放松一下颈椎。"
    ),
    Exercise(
        id = "u265_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membaca buku di dalam mobil sangat mudah memicu pusing dan mabuk darat.",
        targetHanzi = "在 车上 看书 很容易 引起 头晕 和 晕车",
        targetPinyin = "Zài chēshàng kànshū hěnróngyì yǐnqǐ tóuyūn hé yùnchē",
        wordChips = listOf("很容易:hěnróngyì", "引起:yǐnqǐ", "和:hé", "车上:chēshàng", "头晕:tóuyūn", "看书:kànshū", "晕车:yùnchē", "在:Zài"),
        correctAnswer = "在,车上,看书,很容易,引起,头晕,和,晕车",
        audioToSpeak = "在车上看书很容易引起头晕和晕车。"
    )
)
