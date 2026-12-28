package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 29 - Stage 4: Membuat / Membiarkan & Mungkin
 * Kosakata: 让 (ràng), 可能 (kěnéng)
 */

val bab29Stage4Part1Exercises = listOf(
    Exercise(
        id = "u29_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "让",
        targetPinyin = "ràng",
        targetTranslation = "membuat / mempersilakan",
        correctAnswer = "membuat / mempersilakan",
        audioToSpeak = "让",
        pictureOptions = listOf(
            PictureOption("u29_s4_p1_p1_1", "membuat / mempersilakan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u29_s4_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u29_s4_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u29_s4_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u29_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可能",
        targetPinyin = "kěnéng",
        targetTranslation = "mungkin",
        correctAnswer = "mungkin",
        audioToSpeak = "可能",
        pictureOptions = listOf(
            PictureOption("u29_s4_p1_p2_1", "mungkin", "", R.drawable.art_work_clipboard, true),
            PictureOption("u29_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u29_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u29_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u29_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s4_p1_q3_1", "让", "ràng", "membuat / mempersilakan"),
            MatchPairItem("u29_s4_p1_q3_2", "可能", "kěnéng", "mungkin"),
            MatchPairItem("u29_s4_p1_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s4_p1_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / mempersilakan",
        sentenceWithBlank = "让 (________)",
        targetHanzi = "让",
        targetPinyin = "ràng",
        correctAnswer = "rang",
        keyboardKeys = listOf("r", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "让"
    ),
    Exercise(
        id = "u29_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin",
        sentenceWithBlank = "可能 (________)",
        targetHanzi = "可能",
        targetPinyin = "kěnéng",
        correctAnswer = "keneng",
        keyboardKeys = listOf("k", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "可能"
    ),
    Exercise(
        id = "u29_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首歌 让 人 放松",
        targetPinyin = "Zhè shǒugē ràng rén fàngsōng",
        targetTranslation = "Lagu ini membuat orang rileks.",
        options = listOf(
            "Lagu ini membuat orang rileks.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu ini membuat orang rileks.",
        audioToSpeak = "这首歌让人放松。"
    ),
    Exercise(
        id = "u29_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 可能 会 下雨",
        targetPinyin = "Xiàwǔ kěnéng huì xiàyǔ",
        targetTranslation = "Sore nanti mungkin turun hujan.",
        options = listOf(
            "Sore nanti mungkin turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore nanti mungkin turun hujan.",
        audioToSpeak = "下午可能会下雨。"
    ),
    Exercise(
        id = "u29_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 首歌 让 人 放松",
        targetPinyin = "Zhè shǒugē ràng rén fàngsōng",
        targetTranslation = "Lagu ini membuat orang rileks.",
        sentenceWithBlank = "Lagu ini membuat orang rileks. (arti 让 = ________)",
        options = listOf("membuat", "karena", "maka", "mengapa"),
        correctAnswer = "membuat",
        audioToSpeak = "这首歌让人放松。"
    ),
    Exercise(
        id = "u29_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lagu ini membuat orang rileks.",
        targetHanzi = "这 首歌 让 人 放松",
        targetPinyin = "Zhè shǒugē ràng rén fàngsōng",
        wordChips = listOf("这:Zhè", "首歌:shǒugē", "让:ràng", "人:rén", "放松:fàngsōng"),
        correctAnswer = "这,首歌,让,人,放松",
        illustrationRes = 0,
        audioToSpeak = "这首歌让人放松。"
    ),
    Exercise(
        id = "u29_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sore nanti mungkin turun hujan.",
        targetHanzi = "下午 可能 会 下雨",
        targetPinyin = "Xiàwǔ kěnéng huì xiàyǔ",
        wordChips = listOf("下午:Xiàwǔ", "可能:kěnéng", "会:huì", "下雨:xiàyǔ"),
        correctAnswer = "下午,可能,会,下雨",
        audioToSpeak = "下午可能会下雨。"
    )
)

val bab29Stage4Part2Exercises = listOf(
    Exercise(
        id = "u29_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "让",
        targetPinyin = "ràng",
        targetTranslation = "membuat / mempersilakan",
        correctAnswer = "membuat / mempersilakan",
        audioToSpeak = "让",
        pictureOptions = listOf(
            PictureOption("u29_s4_p2_p1_1", "membuat / mempersilakan", "", R.drawable.art_edu_study, true),
            PictureOption("u29_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u29_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u29_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u29_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可能",
        targetPinyin = "kěnéng",
        targetTranslation = "mungkin",
        correctAnswer = "mungkin",
        audioToSpeak = "可能",
        pictureOptions = listOf(
            PictureOption("u29_s4_p2_p2_1", "mungkin", "", R.drawable.art_tour_travel, true),
            PictureOption("u29_s4_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u29_s4_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u29_s4_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u29_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u29_s4_p2_q3_1", "让", "ràng", "membuat / mempersilakan"),
            MatchPairItem("u29_s4_p2_q3_2", "可能", "kěnéng", "mungkin"),
            MatchPairItem("u29_s4_p2_q3_3", "因为", "yīnwèi", "karena"),
            MatchPairItem("u29_s4_p2_q3_4", "所以", "suǒyǐ", "maka / jadi")
        )
    ),
    Exercise(
        id = "u29_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / mempersilakan",
        sentenceWithBlank = "让 (________)",
        targetHanzi = "让",
        targetPinyin = "ràng",
        correctAnswer = "rang",
        keyboardKeys = listOf("r", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "让"
    ),
    Exercise(
        id = "u29_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin",
        sentenceWithBlank = "可能 (________)",
        targetHanzi = "可能",
        targetPinyin = "kěnéng",
        correctAnswer = "keneng",
        keyboardKeys = listOf("k", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "可能"
    ),
    Exercise(
        id = "u29_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 让我 放学后 顺路 买点 水果",
        targetPinyin = "Māma ràngwǒ fàngxuéhòu shùnlù mǎidiǎn shuǐguǒ",
        targetTranslation = "Ibu meminta saya sekalian beli buah sepulang sekolah.",
        options = listOf(
            "Ibu meminta saya sekalian beli buah sepulang sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu meminta saya sekalian beli buah sepulang sekolah.",
        audioToSpeak = "妈妈让我放学后顺路买点水果。"
    ),
    Exercise(
        id = "u29_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他可能 在开会 咱们 过 一会儿 再打",
        targetPinyin = "Tākěnéng zàikāihuì zánmen guò yíhuìr zàidǎ",
        targetTranslation = "Dia mungkin sedang rapat, kita telepon sebentar lagi saja.",
        options = listOf(
            "Dia mungkin sedang rapat, kita telepon sebentar lagi saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia mungkin sedang rapat, kita telepon sebentar lagi saja.",
        audioToSpeak = "他可能在开会咱们过一会儿再打。"
    ),
    Exercise(
        id = "u29_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 让我 放学后 顺路 买点 水果",
        targetPinyin = "Māma ràngwǒ fàngxuéhòu shùnlù mǎidiǎn shuǐguǒ",
        targetTranslation = "Ibu meminta saya sekalian beli buah sepulang sekolah.",
        sentenceWithBlank = "Ibu meminta saya sekalian beli buah sepulang sekolah. (arti 让 = ________)",
        options = listOf("membuat", "karena", "maka", "mengapa"),
        correctAnswer = "membuat",
        audioToSpeak = "妈妈让我放学后顺路买点水果。"
    ),
    Exercise(
        id = "u29_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu meminta saya sekalian beli buah sepulang sekolah.",
        targetHanzi = "妈妈 让我 放学后 顺路 买点 水果",
        targetPinyin = "Māma ràngwǒ fàngxuéhòu shùnlù mǎidiǎn shuǐguǒ",
        wordChips = listOf("妈妈:Māma", "让我:ràngwǒ", "放学后:fàngxuéhòu", "顺路:shùnlù", "买点:mǎidiǎn", "水果:shuǐguǒ"),
        correctAnswer = "妈妈,让我,放学后,顺路,买点,水果",
        illustrationRes = 0,
        audioToSpeak = "妈妈让我放学后顺路买点水果。"
    ),
    Exercise(
        id = "u29_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia mungkin sedang rapat, kita telepon sebentar lagi saja.",
        targetHanzi = "他可能 在开会 咱们 过 一会儿 再打",
        targetPinyin = "Tākěnéng zàikāihuì zánmen guò yíhuìr zàidǎ",
        wordChips = listOf("他可能:Tākěnéng", "在开会:zàikāihuì", "咱们:zánmen", "过:guò", "一会儿:yíhuìr", "再打:zàidǎ"),
        correctAnswer = "他可能,在开会,咱们,过,一会儿,再打",
        audioToSpeak = "他可能在开会咱们过一会儿再打。"
    )
)
