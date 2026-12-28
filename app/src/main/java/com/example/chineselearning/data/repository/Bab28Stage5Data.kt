package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 5: Sering & Kadang-kadang
 * Kosakata: 经常 (jīngcháng), 有时 (yǒushí)
 */

val bab28Stage5Part1Exercises = listOf(
    Exercise(
        id = "u28_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经常",
        targetPinyin = "jīngcháng",
        targetTranslation = "sering",
        correctAnswer = "sering",
        audioToSpeak = "经常",
        pictureOptions = listOf(
            PictureOption("u28_s5_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u28_s5_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u28_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u28_s5_p1_p1_1", "sering", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u28_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有时",
        targetPinyin = "yǒushí",
        targetTranslation = "kadang-kadang",
        correctAnswer = "kadang-kadang",
        audioToSpeak = "有时",
        pictureOptions = listOf(
            PictureOption("u28_s5_p1_p2_1", "kadang-kadang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u28_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u28_s5_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u28_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s5_p1_q3_pc1_opt3", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s5_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u28_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s5_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u28_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s5_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s5_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s5_p1_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s5_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u28_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s5_p1_q3_1", "经常", "jīngcháng", "sering"),
            MatchPairItem("u28_s5_p1_q3_2", "有时", "yǒushí", "kadang-kadang"),
            MatchPairItem("u28_s5_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s5_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering",
        sentenceWithBlank = "经常 (________)",
        targetHanzi = "经常",
        targetPinyin = "jīngcháng",
        correctAnswer = "jingchang",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "经常"
    ),
    Exercise(
        id = "u28_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kadang-kadang",
        sentenceWithBlank = "有时 (________)",
        targetHanzi = "有时",
        targetPinyin = "yǒushí",
        correctAnswer = "youshi",
        keyboardKeys = listOf("y", "o", "u", "s", "h", "i", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "有时"
    ),
    Exercise(
        id = "u28_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 经常 去 爬山",
        targetPinyin = "Zhōumò wǒ jīngcháng qù páshān",
        targetTranslation = "Akhir pekan saya sering pergi mendaki.",
        options = listOf(
            "Akhir pekan saya sering pergi mendaki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya sering pergi mendaki.",
        audioToSpeak = "周末我经常去爬山。"
    ),
    Exercise(
        id = "u28_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有时 我 在 家 做饭",
        targetPinyin = "Yǒushí wǒ zài jiā zuòfàn",
        targetTranslation = "Kadang-kadang saya memasak di rumah.",
        options = listOf(
            "Kadang-kadang saya memasak di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kadang-kadang saya memasak di rumah.",
        audioToSpeak = "有时我在家做饭。"
    ),
    Exercise(
        id = "u28_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 经常 去 爬山",
        targetPinyin = "Zhōumò wǒ jīngcháng qù páshān",
        targetTranslation = "Akhir pekan saya sering pergi mendaki.",
        sentenceWithBlank = "Akhir pekan saya sering pergi mendaki. (arti 经常 = ________)",
        options = listOf("partikel derajat", "paling", "sering", "dibandingkan dengan"),
        correctAnswer = "sering",
        audioToSpeak = "周末我经常去爬山。"
    ),
    Exercise(
        id = "u28_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya sering pergi mendaki.",
        targetHanzi = "周末 我 经常 去 爬山",
        targetPinyin = "Zhōumò wǒ jīngcháng qù páshān",
        wordChips = listOf("去:qù", "经常:jīngcháng", "我:wǒ", "爬山:páshān", "周末:Zhōumò"),
        correctAnswer = "周末,我,经常,去,爬山",
        illustrationRes = 0,
        audioToSpeak = "周末我经常去爬山。"
    ),
    Exercise(
        id = "u28_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kadang-kadang saya memasak di rumah.",
        targetHanzi = "有时 我 在 家 做饭",
        targetPinyin = "Yǒushí wǒ zài jiā zuòfàn",
        wordChips = listOf("在:zài", "家:jiā", "我:wǒ", "有时:Yǒushí", "做饭:zuòfàn"),
        correctAnswer = "有时,我,在,家,做饭",
        audioToSpeak = "有时我在家做饭。"
    )
)

val bab28Stage5Part2Exercises = listOf(
    Exercise(
        id = "u28_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经常",
        targetPinyin = "jīngcháng",
        targetTranslation = "sering",
        correctAnswer = "sering",
        audioToSpeak = "经常",
        pictureOptions = listOf(
            PictureOption("u28_s5_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u28_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u28_s5_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u28_s5_p2_p1_1", "sering", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u28_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有时",
        targetPinyin = "yǒushí",
        targetTranslation = "kadang-kadang",
        correctAnswer = "kadang-kadang",
        audioToSpeak = "有时",
        pictureOptions = listOf(
            PictureOption("u28_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u28_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u28_s5_p2_p2_1", "kadang-kadang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u28_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s5_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u28_s5_p2_q3_pc1_opt2", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s5_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u28_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s5_p2_q3_pc2_opt1", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s5_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s5_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s5_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u28_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s5_p2_q3_1", "经常", "jīngcháng", "sering"),
            MatchPairItem("u28_s5_p2_q3_2", "有时", "yǒushí", "kadang-kadang"),
            MatchPairItem("u28_s5_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s5_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering",
        sentenceWithBlank = "经常 (________)",
        targetHanzi = "经常",
        targetPinyin = "jīngcháng",
        correctAnswer = "jingchang",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "经常"
    ),
    Exercise(
        id = "u28_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kadang-kadang",
        sentenceWithBlank = "有时 (________)",
        targetHanzi = "有时",
        targetPinyin = "yǒushí",
        correctAnswer = "youshi",
        keyboardKeys = listOf("y", "o", "u", "s", "h", "i", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "有时"
    ),
    Exercise(
        id = "u28_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 经常在 咖啡馆 一起讨论 学习 问题",
        targetPinyin = "Wǒmen jīngchángzài kāfēiguǎn yìqǐtǎolùn xuéxí wèntí",
        targetTranslation = "Kami sering berdiskusi pelajaran bersama di kafe.",
        options = listOf(
            "Kami sering berdiskusi pelajaran bersama di kafe.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami sering berdiskusi pelajaran bersama di kafe.",
        audioToSpeak = "我们经常在咖啡馆一起讨论学习问题。"
    ),
    Exercise(
        id = "u28_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有时工作 很忙但 周末 一定会 放松 一下",
        targetPinyin = "Yǒushígōngzuò hěnmángdàn zhōumò yídìnghuì fàngsōng yíxià",
        targetTranslation = "Kadang kerja sangat sibuk, tapi akhir pekan pasti bersantai sebentar.",
        options = listOf(
            "Kadang kerja sangat sibuk, tapi akhir pekan pasti bersantai sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kadang kerja sangat sibuk, tapi akhir pekan pasti bersantai sebentar.",
        audioToSpeak = "有时工作很忙但周末一定会放松一下。"
    ),
    Exercise(
        id = "u28_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 经常在 咖啡馆 一起讨论 学习 问题",
        targetPinyin = "Wǒmen jīngchángzài kāfēiguǎn yìqǐtǎolùn xuéxí wèntí",
        targetTranslation = "Kami sering berdiskusi pelajaran bersama di kafe.",
        sentenceWithBlank = "Kami sering berdiskusi pelajaran bersama di kafe. (arti 经常 = ________)",
        options = listOf("sering", "paling", "dibandingkan dengan", "partikel derajat"),
        correctAnswer = "sering",
        audioToSpeak = "我们经常在咖啡馆一起讨论学习问题。"
    ),
    Exercise(
        id = "u28_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sering berdiskusi pelajaran bersama di kafe.",
        targetHanzi = "我们 经常在 咖啡馆 一起讨论 学习 问题",
        targetPinyin = "Wǒmen jīngchángzài kāfēiguǎn yìqǐtǎolùn xuéxí wèntí",
        wordChips = listOf("咖啡馆:kāfēiguǎn", "经常在:jīngchángzài", "学习:xuéxí", "我们:Wǒmen", "一起讨论:yìqǐtǎolùn", "问题:wèntí"),
        correctAnswer = "我们,经常在,咖啡馆,一起讨论,学习,问题",
        illustrationRes = 0,
        audioToSpeak = "我们经常在咖啡馆一起讨论学习问题。"
    ),
    Exercise(
        id = "u28_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kadang kerja sangat sibuk, tapi akhir pekan pasti bersantai sebentar.",
        targetHanzi = "有时工作 很忙但 周末 一定会 放松 一下",
        targetPinyin = "Yǒushígōngzuò hěnmángdàn zhōumò yídìnghuì fàngsōng yíxià",
        wordChips = listOf("放松:fàngsōng", "很忙但:hěnmángdàn", "一定会:yídìnghuì", "一下:yíxià", "周末:zhōumò", "有时工作:Yǒushígōngzuò"),
        correctAnswer = "有时工作,很忙但,周末,一定会,放松,一下",
        audioToSpeak = "有时工作很忙但周末一定会放松一下。"
    )
)
