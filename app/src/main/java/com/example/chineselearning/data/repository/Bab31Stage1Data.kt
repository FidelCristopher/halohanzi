package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 1: Pasangan & Pernikahan
 * Kosakata: 爱人 (àiren), 夫妻 (fūqī), 结婚 (jiéhūn)
 */

val bab31Stage1Part1Exercises = listOf(
    Exercise(
        id = "u31_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我爱人",
        targetPinyin = "Tā shì wǒ àiren",
        targetTranslation = "Dia adalah pasangan hidup saya.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "爱人:àiren", "是:shì", "他:Tā"),
        correctAnswer = "他,是,我,爱人",
        audioToSpeak = "他是我爱人。"
    ),
    Exercise(
        id = "u31_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们去年结婚了",
        targetPinyin = "Tāmen qùnián jiéhūn le",
        targetTranslation = "Mereka menikah tahun lalu.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去年:qùnián", "了:le", "他们:Tāmen", "结婚:jiéhūn"),
        correctAnswer = "他们,去年,结婚,了",
        audioToSpeak = "他们去年结婚了。"
    ),
    Exercise(
        id = "u31_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我爱人",
        targetPinyin = "Tā shì wǒ àiren",
        targetTranslation = "Dia adalah pasangan hidup saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "爱人:àiren", "我:wǒ", "是:shì"),
        correctAnswer = "他,爱人",
        audioToSpeak = "他是我爱人。"
    ),
    Exercise(
        id = "u31_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们去年结婚了",
        targetPinyin = "Tāmen qùnián jiéhūn le",
        targetTranslation = "Mereka menikah tahun lalu.",
        sentenceWithBlank = "____ 去年 结婚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "了:le", "去年:qùnián", "结婚:jiéhūn"),
        correctAnswer = "他们,了",
        audioToSpeak = "他们去年结婚了。"
    ),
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
            PictureOption("u31_s1_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u31_s1_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s1_p1_p1_1", "pasangan hidup", "", R.drawable.art_rel_couple, true),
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
            PictureOption("u31_s1_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s1_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u31_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        targetTranslation = "menikah",
        correctAnswer = "menikah",
        audioToSpeak = "结婚",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s1_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u31_s1_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u31_s1_p1_q3_pc1_opt2", "menikah", "", R.drawable.art_rel_wedding, true)
        )
    ),
    Exercise(
        id = "u31_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        targetTranslation = "saudara perempuan",
        correctAnswer = "saudara perempuan",
        audioToSpeak = "姐妹",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u31_s1_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s1_p1_q3_pc2_opt1", "saudara perempuan", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u31_s1_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false)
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
        sentenceWithBlank = "Dia adalah ________ saya.",
        options = listOf("menikah", "saudara perempuan", "pasangan hidup", "suami istri"),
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
        wordChips = listOf("我:wǒ", "爱人:àiren", "是:shì", "他:Tā"),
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
        wordChips = listOf("去年:qùnián", "了:le", "他们:Tāmen", "结婚:jiéhūn"),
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
            PictureOption("u31_s1_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s1_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s1_p2_p1_1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s1_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false)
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
            PictureOption("u31_s1_p2_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s1_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s1_p2_p2_1", "menikah", "", R.drawable.art_rel_wedding, true),
            PictureOption("u31_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u31_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u31_s1_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u31_s1_p2_q3_pc1_opt3", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s1_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u31_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        targetTranslation = "saudara perempuan",
        correctAnswer = "saudara perempuan",
        audioToSpeak = "姐妹",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u31_s1_p2_q3_pc2_opt3", "saudara perempuan", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u31_s1_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u31_s1_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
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
        sentenceWithBlank = "Pasangan ________ ini selalu saling menjaga dan sangat harmonis.",
        options = listOf("pasangan hidup", "menikah", "saudara perempuan", "suami istri"),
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
        wordChips = listOf("互相:hùxiāng", "照顾:zhàogù", "这对夫妻:Zhèduìfūqī", "非常:fēicháng", "平时总是:píngshízǒngshì", "恩爱:ēnài"),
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
        wordChips = listOf("听说哥哥:Tīngshuōgēge", "开心:kāixīn", "下个月:xiàgèyuè", "了大家:ledàjiā", "要结婚:yàojiéhūn", "都很:dōuhěn"),
        correctAnswer = "听说哥哥,下个月,要结婚,了大家,都很,开心",
        audioToSpeak = "听说哥哥下个月要结婚了大家都很开心。"
    )
)
