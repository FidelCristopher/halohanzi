package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 4: Melompat, Mendaki & Meraih Skor
 * Kosakata: 跳 (tiào), 爬 (pá), 得分 (défēn)
 */

val bab46Stage4Part1Exercises = listOf(
    Exercise(
        id = "u46_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        targetTranslation = "melompat / menari",
        correctAnswer = "melompat / menari",
        audioToSpeak = "跳",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u46_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u46_s4_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u46_s4_p1_p1_1", "melompat / menari", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u46_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爬",
        targetPinyin = "pá",
        targetTranslation = "mendaki / memanjat",
        correctAnswer = "mendaki / memanjat",
        audioToSpeak = "爬",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u46_s4_p1_p2_1", "mendaki / memanjat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u46_s4_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u46_s4_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u46_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u46_s4_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s4_p1_q3_pc1_opt3", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s4_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u46_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s4_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u46_s4_p1_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s4_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u46_s4_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u46_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p1_q3_1", "跳", "tiào", "melompat / menari"),
            MatchPairItem("u46_s4_p1_q3_2", "爬", "pá", "mendaki / memanjat"),
            MatchPairItem("u46_s4_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s4_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melompat / menari",
        sentenceWithBlank = "跳 (________)",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "跳"
    ),
    Exercise(
        id = "u46_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaki / memanjat",
        sentenceWithBlank = "爬 (________)",
        targetHanzi = "爬",
        targetPinyin = "pá",
        correctAnswer = "pa",
        keyboardKeys = listOf("p", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "爬"
    ),
    Exercise(
        id = "u46_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 约好 去爬 山",
        targetPinyin = "Zhōumò wǒmen yuēhǎo qùpá shān",
        targetTranslation = "Akhir pekan kami janjian pergi mendaki gunung.",
        options = listOf(
            "Akhir pekan kami janjian pergi mendaki gunung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kami janjian pergi mendaki gunung.",
        audioToSpeak = "周末我们约好去爬山。"
    ),
    Exercise(
        id = "u46_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 投篮 精准 连续 得分",
        targetPinyin = "Tā tóulán jīngzhǔn liánxù défēn",
        targetTranslation = "Tembakan basketnya akurat dan berturut-turut mencetak poin.",
        options = listOf(
            "Tembakan basketnya akurat dan berturut-turut mencetak poin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tembakan basketnya akurat dan berturut-turut mencetak poin.",
        audioToSpeak = "他投篮精准连续得分。"
    ),
    Exercise(
        id = "u46_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我们 约好 去爬 山",
        targetPinyin = "Zhōumò wǒmen yuēhǎo qùpá shān",
        targetTranslation = "Akhir pekan kami janjian pergi mendaki gunung.",
        sentenceWithBlank = "Akhir pekan kami janjian pergi mendaki gunung. (arti 跳 = ________)",
        options = listOf("atlet", "pekan olahraga", "melompat", "pertandingan"),
        correctAnswer = "melompat",
        audioToSpeak = "周末我们约好去爬山。"
    ),
    Exercise(
        id = "u46_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami janjian pergi mendaki gunung.",
        targetHanzi = "周末 我们 约好 去爬 山",
        targetPinyin = "Zhōumò wǒmen yuēhǎo qùpá shān",
        wordChips = listOf("山:shān", "约好:yuēhǎo", "我们:wǒmen", "去爬:qùpá", "周末:Zhōumò"),
        correctAnswer = "周末,我们,约好,去爬,山",
        illustrationRes = 0,
        audioToSpeak = "周末我们约好去爬山。"
    ),
    Exercise(
        id = "u46_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tembakan basketnya akurat dan berturut-turut mencetak poin.",
        targetHanzi = "他 投篮 精准 连续 得分",
        targetPinyin = "Tā tóulán jīngzhǔn liánxù défēn",
        wordChips = listOf("投篮:tóulán", "精准:jīngzhǔn", "得分:défēn", "他:Tā", "连续:liánxù"),
        correctAnswer = "他,投篮,精准,连续,得分",
        audioToSpeak = "他投篮精准连续得分。"
    )
)

val bab46Stage4Part2Exercises = listOf(
    Exercise(
        id = "u46_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爬",
        targetPinyin = "pá",
        targetTranslation = "mendaki / memanjat",
        correctAnswer = "mendaki / memanjat",
        audioToSpeak = "爬",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u46_s4_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u46_s4_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u46_s4_p2_p1_1", "mendaki / memanjat", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u46_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        targetTranslation = "meraih skor / poin",
        correctAnswer = "meraih skor / poin",
        audioToSpeak = "得分",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u46_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u46_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u46_s4_p2_p2_1", "meraih skor / poin", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u46_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u46_s4_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s4_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s4_p2_q3_pc1_opt2", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u46_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s4_p2_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s4_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u46_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s4_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u46_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s4_p2_q3_1", "爬", "pá", "mendaki / memanjat"),
            MatchPairItem("u46_s4_p2_q3_2", "得分", "défēn", "meraih skor / poin"),
            MatchPairItem("u46_s4_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s4_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaki / memanjat",
        sentenceWithBlank = "爬 (________)",
        targetHanzi = "爬",
        targetPinyin = "pá",
        correctAnswer = "pa",
        keyboardKeys = listOf("p", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "爬"
    ),
    Exercise(
        id = "u46_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih skor / poin",
        sentenceWithBlank = "得分 (________)",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        correctAnswer = "defen",
        keyboardKeys = listOf("d", "e", "f", "n", "a", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "得分"
    ),
    Exercise(
        id = "u46_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天早上跳 十分钟 绳对提升 心肺功能 特别有 帮助",
        targetPinyin = "Měitiānzǎoshangtiào shífēnzhōng shéngduìtíshēng xīnfèigōngnéng tèbiéyǒu bāngzhù",
        targetTranslation = "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung.",
        options = listOf(
            "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung.",
        audioToSpeak = "每天早上跳十分钟绳对提升心肺功能特别有帮助。"
    ),
    Exercise(
        id = "u46_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最后十秒 我们队 默契配合 投进关键 一球成功 得分",
        targetPinyin = "Zuìhòushímiǎo wǒmenduì mòqìpèihé tóujìnguānjiàn yìqiúchénggōng défēn",
        targetTranslation = "Sepuluh detik terakhir tim kami bekerja sama kompak memasukkan bola penentu skor.",
        options = listOf(
            "Sepuluh detik terakhir tim kami bekerja sama kompak memasukkan bola penentu skor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepuluh detik terakhir tim kami bekerja sama kompak memasukkan bola penentu skor.",
        audioToSpeak = "最后十秒我们队默契配合投进关键一球成功得分。"
    ),
    Exercise(
        id = "u46_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天早上跳 十分钟 绳对提升 心肺功能 特别有 帮助",
        targetPinyin = "Měitiānzǎoshangtiào shífēnzhōng shéngduìtíshēng xīnfèigōngnéng tèbiéyǒu bāngzhù",
        targetTranslation = "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung.",
        sentenceWithBlank = "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung. (arti 爬 = ________)",
        options = listOf("mendaki", "pekan olahraga", "pertandingan", "atlet"),
        correctAnswer = "mendaki",
        audioToSpeak = "每天早上跳十分钟绳对提升心肺功能特别有帮助。"
    ),
    Exercise(
        id = "u46_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lompat tali sepuluh menit tiap pagi sangat membantu meningkatkan stamina jantung.",
        targetHanzi = "每天早上跳 十分钟 绳对提升 心肺功能 特别有 帮助",
        targetPinyin = "Měitiānzǎoshangtiào shífēnzhōng shéngduìtíshēng xīnfèigōngnéng tèbiéyǒu bāngzhù",
        wordChips = listOf("每天早上跳:Měitiānzǎoshangtiào", "十分钟:shífēnzhōng", "心肺功能:xīnfèigōngnéng", "绳对提升:shéngduìtíshēng", "特别有:tèbiéyǒu", "帮助:bāngzhù"),
        correctAnswer = "每天早上跳,十分钟,绳对提升,心肺功能,特别有,帮助",
        illustrationRes = 0,
        audioToSpeak = "每天早上跳十分钟绳对提升心肺功能特别有帮助。"
    ),
    Exercise(
        id = "u46_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepuluh detik terakhir tim kami bekerja sama kompak memasukkan bola penentu skor.",
        targetHanzi = "最后十秒 我们队 默契配合 投进关键 一球成功 得分",
        targetPinyin = "Zuìhòushímiǎo wǒmenduì mòqìpèihé tóujìnguānjiàn yìqiúchénggōng défēn",
        wordChips = listOf("我们队:wǒmenduì", "投进关键:tóujìnguānjiàn", "得分:défēn", "一球成功:yìqiúchénggōng", "默契配合:mòqìpèihé", "最后十秒:Zuìhòushímiǎo"),
        correctAnswer = "最后十秒,我们队,默契配合,投进关键,一球成功,得分",
        audioToSpeak = "最后十秒我们队默契配合投进关键一球成功得分。"
    )
)
