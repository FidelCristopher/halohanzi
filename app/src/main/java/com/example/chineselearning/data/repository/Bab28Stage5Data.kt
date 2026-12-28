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
            PictureOption("u28_s5_p1_p1_1", "sering", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s5_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u28_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u28_s5_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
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
        options = listOf("sering", "dibandingkan dengan", "paling", "partikel derajat"),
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
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "经常:jīngcháng", "去:qù", "爬山:páshān"),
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
        wordChips = listOf("有时:Yǒushí", "我:wǒ", "在:zài", "家:jiā", "做饭:zuòfàn"),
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
            PictureOption("u28_s5_p2_p1_1", "sering", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s5_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u28_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u28_s5_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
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
            PictureOption("u28_s5_p2_p2_1", "kadang-kadang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u28_s5_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u28_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u28_s5_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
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
        options = listOf("sering", "dibandingkan dengan", "paling", "partikel derajat"),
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
        wordChips = listOf("我们:Wǒmen", "经常在:jīngchángzài", "咖啡馆:kāfēiguǎn", "一起讨论:yìqǐtǎolùn", "学习:xuéxí", "问题:wèntí"),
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
        wordChips = listOf("有时工作:Yǒushígōngzuò", "很忙但:hěnmángdàn", "周末:zhōumò", "一定会:yídìnghuì", "放松:fàngsōng", "一下:yíxià"),
        correctAnswer = "有时工作,很忙但,周末,一定会,放松,一下",
        audioToSpeak = "有时工作很忙但周末一定会放松一下。"
    )
)
