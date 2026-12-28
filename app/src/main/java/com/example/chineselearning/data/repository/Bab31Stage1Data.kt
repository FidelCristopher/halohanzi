package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 1: Pasangan & Pernikahan
 * Kosakata: 爱人 (àiren), 夫妻 (fūqī), 结婚 (jiéhūn)
 */

val bab31Stage1Part1Exercises = listOf(
    Exercise(
        id = "u31_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_p1_1", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s1_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u31_s1_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s1_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u31_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_p2_1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s1_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s1_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s1_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u31_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p1_q3_1", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s1_p1_q3_2", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p1_q3_3", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p1_q3_4", "姐妹", "jiěmèi", "saudara perempuan")
        )
    ),
    Exercise(
        id = "u31_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasangan hidup",
        sentenceWithBlank = "爱人 (________)",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        correctAnswer = "airen",
        keyboardKeys = listOf("a", "i", "r", "e", "n", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "爱人"
    ),
    Exercise(
        id = "u31_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami istri",
        sentenceWithBlank = "夫妻 (________)",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        correctAnswer = "fuqi",
        keyboardKeys = listOf("f", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "夫妻"
    ),
    Exercise(
        id = "u31_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我 爱人",
        targetPinyin = "Tā shì wǒ àiren",
        targetTranslation = "Dia adalah pasangan hidup saya.",
        options = listOf(
            "Dia adalah pasangan hidup saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah pasangan hidup saya.",
        audioToSpeak = "他是我爱人。"
    ),
    Exercise(
        id = "u31_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 去年 结婚 了",
        targetPinyin = "Tāmen qùnián jiéhūn le",
        targetTranslation = "Mereka menikah tahun lalu.",
        options = listOf(
            "Mereka menikah tahun lalu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mereka menikah tahun lalu.",
        audioToSpeak = "他们去年结婚了。"
    ),
    Exercise(
        id = "u31_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 是 我 爱人",
        targetPinyin = "Tā shì wǒ àiren",
        targetTranslation = "Dia adalah pasangan hidup saya.",
        sentenceWithBlank = "Dia adalah pasangan hidup saya. (arti 爱人 = ________)",
        options = listOf("pasangan hidup", "suami istri", "menikah", "saudara perempuan"),
        correctAnswer = "pasangan hidup",
        audioToSpeak = "他是我爱人。"
    ),
    Exercise(
        id = "u31_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah pasangan hidup saya.",
        targetHanzi = "他 是 我 爱人",
        targetPinyin = "Tā shì wǒ àiren",
        wordChips = listOf("他:Tā", "是:shì", "我:wǒ", "爱人:àiren"),
        correctAnswer = "他,是,我,爱人",
        illustrationRes = 0,
        audioToSpeak = "他是我爱人。"
    ),
    Exercise(
        id = "u31_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mereka menikah tahun lalu.",
        targetHanzi = "他们 去年 结婚 了",
        targetPinyin = "Tāmen qùnián jiéhūn le",
        wordChips = listOf("他们:Tāmen", "去年:qùnián", "结婚:jiéhūn", "了:le"),
        correctAnswer = "他们,去年,结婚,了",
        audioToSpeak = "他们去年结婚了。"
    )
)

val bab31Stage1Part2Exercises = listOf(
    Exercise(
        id = "u31_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_p1_1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s1_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s1_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s1_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u31_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        targetTranslation = "menikah",
        correctAnswer = "menikah",
        audioToSpeak = "结婚",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_p2_1", "menikah", "", R.drawable.art_rel_wedding, true),
            PictureOption("u31_s1_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s1_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s1_p2_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u31_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p2_q3_1", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p2_q3_2", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s1_p2_q3_4", "姐妹", "jiěmèi", "saudara perempuan")
        )
    ),
    Exercise(
        id = "u31_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami istri",
        sentenceWithBlank = "夫妻 (________)",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        correctAnswer = "fuqi",
        keyboardKeys = listOf("f", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "夫妻"
    ),
    Exercise(
        id = "u31_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikah",
        sentenceWithBlank = "结婚 (________)",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        correctAnswer = "jiehun",
        keyboardKeys = listOf("j", "i", "e", "h", "u", "n", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "结婚"
    ),
    Exercise(
        id = "u31_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这对夫妻 平时总是 互相 照顾 非常 恩爱",
        targetPinyin = "Zhèduìfūqī píngshízǒngshì hùxiāng zhàogù fēicháng ēnài",
        targetTranslation = "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis.",
        options = listOf(
            "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis.",
        audioToSpeak = "这对夫妻平时总是互相照顾非常恩爱。"
    ),
    Exercise(
        id = "u31_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说哥哥 下个月 要结婚 了大家 都很 开心",
        targetPinyin = "Tīngshuōgēge xiàgèyuè yàojiéhūn ledàjiā dōuhěn kāixīn",
        targetTranslation = "Kabarnya kakak akan menikah bulan depan, semua sangat gembira.",
        options = listOf(
            "Kabarnya kakak akan menikah bulan depan, semua sangat gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kabarnya kakak akan menikah bulan depan, semua sangat gembira.",
        audioToSpeak = "听说哥哥下个月要结婚了大家都很开心。"
    ),
    Exercise(
        id = "u31_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这对夫妻 平时总是 互相 照顾 非常 恩爱",
        targetPinyin = "Zhèduìfūqī píngshízǒngshì hùxiāng zhàogù fēicháng ēnài",
        targetTranslation = "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis.",
        sentenceWithBlank = "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis. (arti 夫妻 = ________)",
        options = listOf("suami istri", "pasangan hidup", "menikah", "saudara perempuan"),
        correctAnswer = "suami istri",
        audioToSpeak = "这对夫妻平时总是互相照顾非常恩爱。"
    ),
    Exercise(
        id = "u31_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasangan suami istri ini selalu saling menjaga dan sangat harmonis.",
        targetHanzi = "这对夫妻 平时总是 互相 照顾 非常 恩爱",
        targetPinyin = "Zhèduìfūqī píngshízǒngshì hùxiāng zhàogù fēicháng ēnài",
        wordChips = listOf("这对夫妻:Zhèduìfūqī", "平时总是:píngshízǒngshì", "互相:hùxiāng", "照顾:zhàogù", "非常:fēicháng", "恩爱:ēnài"),
        correctAnswer = "这对夫妻,平时总是,互相,照顾,非常,恩爱",
        illustrationRes = 0,
        audioToSpeak = "这对夫妻平时总是互相照顾非常恩爱。"
    ),
    Exercise(
        id = "u31_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kabarnya kakak akan menikah bulan depan, semua sangat gembira.",
        targetHanzi = "听说哥哥 下个月 要结婚 了大家 都很 开心",
        targetPinyin = "Tīngshuōgēge xiàgèyuè yàojiéhūn ledàjiā dōuhěn kāixīn",
        wordChips = listOf("听说哥哥:Tīngshuōgēge", "下个月:xiàgèyuè", "要结婚:yàojiéhūn", "了大家:ledàjiā", "都很:dōuhěn", "开心:kāixīn"),
        correctAnswer = "听说哥哥,下个月,要结婚,了大家,都很,开心",
        audioToSpeak = "听说哥哥下个月要结婚了大家都很开心。"
    )
)
