package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 1: Angka 1 & 2
 * Kosakata: 一 (yī), 二 (èr)
 */

val bab3Stage1Part1Exercises = listOf(
    Exercise(
        id = "u3_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有一本书",
        targetPinyin = "Wǒ yǒu yì běnshū",
        targetTranslation = "Saya punya satu buku.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "一:yì", "本书:běnshū", "有:yǒu"),
        correctAnswer = "我,有,一,本书",
        audioToSpeak = "我有一本书。"
    ),
    Exercise(
        id = "u3_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在是二月",
        targetPinyin = "Xiànzài shì èr yuè",
        targetTranslation = "Sekarang adalah bulan Februari.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "二:èr", "现在:Xiànzài", "月:yuè"),
        correctAnswer = "现在,是,二,月",
        audioToSpeak = "现在是二月。"
    ),
    Exercise(
        id = "u3_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有一本书",
        targetPinyin = "Wǒ yǒu yì běnshū",
        targetTranslation = "Saya punya satu buku.",
        sentenceWithBlank = "____ 有 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "本书:běnshū", "一:yì", "有:yǒu"),
        correctAnswer = "我,本书",
        audioToSpeak = "我有一本书。"
    ),
    Exercise(
        id = "u3_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在是二月",
        targetPinyin = "Xiànzài shì èr yuè",
        targetTranslation = "Sekarang adalah bulan Februari.",
        sentenceWithBlank = "____ 是 二 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "月:yuè", "是:shì", "二:èr"),
        correctAnswer = "现在,月",
        audioToSpeak = "现在是二月。"
    ),
    Exercise(
        id = "u3_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s1_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u3_s1_p1_p1_1", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u3_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u3_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s1_p1_p2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u3_s1_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u3_s1_p1_p2_1", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u3_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "三",
        targetPinyin = "sān",
        targetTranslation = "tiga",
        correctAnswer = "tiga",
        audioToSpeak = "三",
        pictureOptions = listOf(
            PictureOption("u3_s1_p1_q3_pc1_opt4", "tiga", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u3_s1_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u3_s1_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u3_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四",
        targetPinyin = "sì",
        targetTranslation = "empat",
        correctAnswer = "empat",
        audioToSpeak = "四",
        pictureOptions = listOf(
            PictureOption("u3_s1_p1_q3_pc2_opt3", "empat", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s1_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s1_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u3_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s1_p1_q3_1", "一", "yī", "satu"),
            MatchPairItem("u3_s1_p1_q3_2", "二", "èr", "dua"),
            MatchPairItem("u3_s1_p1_q3_3", "三", "sān", "tiga"),
            MatchPairItem("u3_s1_p1_q3_4", "四", "sì", "empat")
        )
    ),
    Exercise(
        id = "u3_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu",
        sentenceWithBlank = "一 (________)",
        targetHanzi = "一",
        targetPinyin = "yī",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "一"
    ),
    Exercise(
        id = "u3_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua",
        sentenceWithBlank = "二 (________)",
        targetHanzi = "二",
        targetPinyin = "èr",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "二"
    ),
    Exercise(
        id = "u3_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 一 本书",
        targetPinyin = "Wǒ yǒu yì běnshū",
        targetTranslation = "Saya punya satu buku.",
        options = listOf(
            "Saya punya satu buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya punya satu buku.",
        audioToSpeak = "我有一本书。"
    ),
    Exercise(
        id = "u3_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 是 二 月",
        targetPinyin = "Xiànzài shì èr yuè",
        targetTranslation = "Sekarang adalah bulan Februari.",
        options = listOf(
            "Sekarang adalah bulan Februari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang adalah bulan Februari.",
        audioToSpeak = "现在是二月。"
    ),
    Exercise(
        id = "u3_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 有 一 本书",
        targetPinyin = "Wǒ yǒu yì běnshū",
        targetTranslation = "Saya punya satu buku.",
        sentenceWithBlank = "Saya punya ________ buku.",
        options = listOf("dua", "satu", "empat", "tiga"),
        correctAnswer = "satu",
        audioToSpeak = "我有一本书。"
    ),
    Exercise(
        id = "u3_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya satu buku.",
        targetHanzi = "我 有 一 本书",
        targetPinyin = "Wǒ yǒu yì běnshū",
        wordChips = listOf("我:Wǒ", "一:yì", "本书:běnshū", "有:yǒu"),
        correctAnswer = "我,有,一,本书",
        illustrationRes = 0,
        audioToSpeak = "我有一本书。"
    ),
    Exercise(
        id = "u3_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekarang adalah bulan Februari.",
        targetHanzi = "现在 是 二 月",
        targetPinyin = "Xiànzài shì èr yuè",
        wordChips = listOf("是:shì", "二:èr", "现在:Xiànzài", "月:yuè"),
        correctAnswer = "现在,是,二,月",
        audioToSpeak = "现在是二月。"
    )
)

val bab3Stage1Part2Exercises = listOf(
    Exercise(
        id = "u3_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s1_p2_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u3_s1_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u3_s1_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s1_p2_p1_1", "satu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s1_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u3_s1_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u3_s1_p2_p2_1", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p2_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u3_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "三",
        targetPinyin = "sān",
        targetTranslation = "tiga",
        correctAnswer = "tiga",
        audioToSpeak = "三",
        pictureOptions = listOf(
            PictureOption("u3_s1_p2_q3_pc1_opt3", "tiga", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s1_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s1_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u3_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四",
        targetPinyin = "sì",
        targetTranslation = "empat",
        correctAnswer = "empat",
        audioToSpeak = "四",
        pictureOptions = listOf(
            PictureOption("u3_s1_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u3_s1_p2_q3_pc2_opt3", "empat", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s1_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s1_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u3_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s1_p2_q3_1", "一", "yī", "satu"),
            MatchPairItem("u3_s1_p2_q3_2", "二", "èr", "dua"),
            MatchPairItem("u3_s1_p2_q3_3", "三", "sān", "tiga"),
            MatchPairItem("u3_s1_p2_q3_4", "四", "sì", "empat")
        )
    ),
    Exercise(
        id = "u3_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu",
        sentenceWithBlank = "一 (________)",
        targetHanzi = "一",
        targetPinyin = "yī",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "一"
    ),
    Exercise(
        id = "u3_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua",
        sentenceWithBlank = "二 (________)",
        targetHanzi = "二",
        targetPinyin = "èr",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "二"
    ),
    Exercise(
        id = "u3_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请给 我 来 一 杯 热茶",
        targetPinyin = "Qǐnggěi wǒ lái yì bēi rèchá",
        targetTranslation = "Tolong beri saya secangkir teh hangat.",
        options = listOf(
            "Tolong beri saya secangkir teh hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong beri saya secangkir teh hangat.",
        audioToSpeak = "请给我来一杯热茶。"
    ),
    Exercise(
        id = "u3_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 教室 在 二 楼 左边",
        targetPinyin = "Wǒmen jiàoshì zài èr lóu zuǒbiān",
        targetTranslation = "Ruang kelas kami ada di lantai dua sebelah kiri.",
        options = listOf(
            "Ruang kelas kami ada di lantai dua sebelah kiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ruang kelas kami ada di lantai dua sebelah kiri.",
        audioToSpeak = "我们教室在二楼左边。"
    ),
    Exercise(
        id = "u3_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请给 我 来 一 杯 热茶",
        targetPinyin = "Qǐnggěi wǒ lái yì bēi rèchá",
        targetTranslation = "Tolong beri saya secangkir teh hangat.",
        sentenceWithBlank = "Arti dari 「一」 adalah ________.",
        options = listOf("empat", "dua", "tiga", "satu"),
        correctAnswer = "satu",
        audioToSpeak = "请给我来一杯热茶。"
    ),
    Exercise(
        id = "u3_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beri saya secangkir teh hangat.",
        targetHanzi = "请给 我 来 一 杯 热茶",
        targetPinyin = "Qǐnggěi wǒ lái yì bēi rèchá",
        wordChips = listOf("来:lái", "杯:bēi", "请给:Qǐnggěi", "一:yì", "我:wǒ", "热茶:rèchá"),
        correctAnswer = "请给,我,来,一,杯,热茶",
        illustrationRes = 0,
        audioToSpeak = "请给我来一杯热茶。"
    ),
    Exercise(
        id = "u3_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ruang kelas kami ada di lantai dua sebelah kiri.",
        targetHanzi = "我们 教室 在 二 楼 左边",
        targetPinyin = "Wǒmen jiàoshì zài èr lóu zuǒbiān",
        wordChips = listOf("在:zài", "二:èr", "左边:zuǒbiān", "楼:lóu", "我们:Wǒmen", "教室:jiàoshì"),
        correctAnswer = "我们,教室,在,二,楼,左边",
        audioToSpeak = "我们教室在二楼左边。"
    )
)
