package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 2: Sehat, Demam & Flu
 * Kosakata: 健康 (jiànkāng), 发烧 (fāshāo), 感冒 (gǎnmào)
 */

val bab45Stage2Part1Exercises = listOf(
    Exercise(
        id = "u45_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多喝温水预防感冒",
        targetPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        targetTranslation = "Banyak minum air hangat untuk mencegah flu.",
        dialogueSpeakerText = "身体健康比什么都重要",
        dialogueSpeakerPinyin = "Shēntǐ jiànkāngbǐ shénme dōu zhòngyào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喝:hē", "预防:yùfáng", "多:Duō", "感冒:gǎnmào", "温水:wēnshuǐ"),
        correctAnswer = "多,喝,温水,预防,感冒",
        audioToSpeak = "多喝温水预防感冒。"
    ),
    Exercise(
        id = "u45_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "身体健康比什么都重要",
        targetPinyin = "Shēntǐ jiànkāngbǐ shénme dōu zhòngyào",
        targetTranslation = "Kesehatan tubuh lebih penting daripada apa pun.",
        dialogueSpeakerText = "多喝温水预防感冒",
        dialogueSpeakerPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么:shénme", "都:dōu", "重要:zhòngyào", "健康比:jiànkāngbǐ", "身体:Shēntǐ"),
        correctAnswer = "身体,健康比,什么,都,重要",
        audioToSpeak = "身体健康比什么都重要。"
    ),
    Exercise(
        id = "u45_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多喝温水预防感冒",
        targetPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        targetTranslation = "Banyak minum air hangat untuk mencegah flu.",
        sentenceWithBlank = "____ 喝 温水 预防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "感冒:gǎnmào", "喝:hē", "预防:yùfáng"),
        correctAnswer = "多,感冒",
        audioToSpeak = "多喝温水预防感冒。"
    ),
    Exercise(
        id = "u45_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "身体健康比什么都重要",
        targetPinyin = "Shēntǐ jiànkāngbǐ shénme dōu zhòngyào",
        targetTranslation = "Kesehatan tubuh lebih penting daripada apa pun.",
        sentenceWithBlank = "____ 健康比 什么 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("身体:Shēntǐ", "重要:zhòngyào", "什么:shénme", "都:dōu"),
        correctAnswer = "身体,重要",
        audioToSpeak = "身体健康比什么都重要。"
    ),
    Exercise(
        id = "u45_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        targetTranslation = "sehat / kesehatan",
        correctAnswer = "sehat / kesehatan",
        audioToSpeak = "健康",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u45_s2_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u45_s2_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u45_s2_p1_p1_1", "sehat / kesehatan", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u45_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        targetTranslation = "demam tinggi",
        correctAnswer = "demam tinggi",
        audioToSpeak = "发烧",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u45_s2_p1_p2_1", "demam tinggi", "", R.drawable.art_med_diagnosis, true),
            PictureOption("u45_s2_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u45_s2_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u45_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u45_s2_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s2_p1_q3_pc1_opt4", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s2_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u45_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u45_s2_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u45_s2_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u45_s2_p1_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u45_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p1_q3_1", "健康", "jiànkāng", "sehat / kesehatan"),
            MatchPairItem("u45_s2_p1_q3_2", "发烧", "fāshāo", "demam tinggi"),
            MatchPairItem("u45_s2_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s2_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehat / kesehatan",
        sentenceWithBlank = "健康 (________)",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        correctAnswer = "jiankang",
        keyboardKeys = listOf("j", "i", "a", "n", "k", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "健康"
    ),
    Exercise(
        id = "u45_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demam tinggi",
        sentenceWithBlank = "发烧 (________)",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        correctAnswer = "fashao",
        keyboardKeys = listOf("f", "a", "s", "h", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "发烧"
    ),
    Exercise(
        id = "u45_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 喝 温水 预防 感冒",
        targetPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        targetTranslation = "Banyak minum air hangat untuk mencegah flu.",
        options = listOf(
            "Banyak minum air hangat untuk mencegah flu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak minum air hangat untuk mencegah flu.",
        audioToSpeak = "多喝温水预防感冒。"
    ),
    Exercise(
        id = "u45_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 健康比 什么 都 重要",
        targetPinyin = "Shēntǐ jiànkāngbǐ shénme dōu zhòngyào",
        targetTranslation = "Kesehatan tubuh lebih penting daripada apa pun.",
        options = listOf(
            "Kesehatan tubuh lebih penting daripada apa pun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesehatan tubuh lebih penting daripada apa pun.",
        audioToSpeak = "身体健康比什么都重要。"
    ),
    Exercise(
        id = "u45_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多 喝 温水 预防 感冒",
        targetPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        targetTranslation = "Banyak minum air hangat untuk mencegah flu.",
        sentenceWithBlank = "Arti dari 「健康」 adalah ________.",
        options = listOf("sehat", "keluar RS (sembuh)", "pasien", "rawat inap"),
        correctAnswer = "sehat",
        audioToSpeak = "多喝温水预防感冒。"
    ),
    Exercise(
        id = "u45_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak minum air hangat untuk mencegah flu.",
        targetHanzi = "多 喝 温水 预防 感冒",
        targetPinyin = "Duō hē wēnshuǐ yùfáng gǎnmào",
        wordChips = listOf("喝:hē", "预防:yùfáng", "多:Duō", "感冒:gǎnmào", "温水:wēnshuǐ"),
        correctAnswer = "多,喝,温水,预防,感冒",
        illustrationRes = 0,
        audioToSpeak = "多喝温水预防感冒。"
    ),
    Exercise(
        id = "u45_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kesehatan tubuh lebih penting daripada apa pun.",
        targetHanzi = "身体 健康比 什么 都 重要",
        targetPinyin = "Shēntǐ jiànkāngbǐ shénme dōu zhòngyào",
        wordChips = listOf("什么:shénme", "都:dōu", "重要:zhòngyào", "健康比:jiànkāngbǐ", "身体:Shēntǐ"),
        correctAnswer = "身体,健康比,什么,都,重要",
        audioToSpeak = "身体健康比什么都重要。"
    )
)

val bab45Stage2Part2Exercises = listOf(
    Exercise(
        id = "u45_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        targetTranslation = "demam tinggi",
        correctAnswer = "demam tinggi",
        audioToSpeak = "发烧",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_p1_1", "demam tinggi", "", R.drawable.art_med_diagnosis, true),
            PictureOption("u45_s2_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u45_s2_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u45_s2_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u45_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        targetTranslation = "flu / masuk angin",
        correctAnswer = "flu / masuk angin",
        audioToSpeak = "感冒",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u45_s2_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u45_s2_p2_p2_1", "flu / masuk angin", "", R.drawable.art_med_diagnosis, true),
            PictureOption("u45_s2_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u45_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u45_s2_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u45_s2_p2_q3_pc1_opt4", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s2_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u45_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u45_s2_p2_q3_pc2_opt4", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s2_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u45_s2_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u45_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p2_q3_1", "发烧", "fāshāo", "demam tinggi"),
            MatchPairItem("u45_s2_p2_q3_2", "感冒", "gǎnmào", "flu / masuk angin"),
            MatchPairItem("u45_s2_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s2_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demam tinggi",
        sentenceWithBlank = "发烧 (________)",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        correctAnswer = "fashao",
        keyboardKeys = listOf("f", "a", "s", "h", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "发烧"
    ),
    Exercise(
        id = "u45_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "flu / masuk angin",
        sentenceWithBlank = "感冒 (________)",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        correctAnswer = "ganmao",
        keyboardKeys = listOf("g", "a", "n", "m", "o", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "感冒"
    ),
    Exercise(
        id = "u45_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果感冒 伴随持续 发烧 一定要 及时去 医院就诊",
        targetPinyin = "Rúguǒgǎnmào bànsuíchíxù fāshāo yídìngyào jíshíqù yīyuànjiùzhěn",
        targetTranslation = "Jika flu disertai demam berkepanjangan wajib segera periksa ke rumah sakit.",
        options = listOf(
            "Jika flu disertai demam berkepanjangan wajib segera periksa ke rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika flu disertai demam berkepanjangan wajib segera periksa ke rumah sakit.",
        audioToSpeak = "如果感冒伴随持续发烧一定要及时去医院就诊。"
    ),
    Exercise(
        id = "u45_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "规律作息和 适量 运动是 保持身体 健康的 最好方式",
        targetPinyin = "Guīlǜzuòxīhé shìliàng yùndòngshì bǎochíshēntǐ jiànkāngde zuìhǎofāngshì",
        targetTranslation = "Jadwal tidur teratur dan olahraga secukupnya adalah cara terbaik menjaga kesehatan.",
        options = listOf(
            "Jadwal tidur teratur dan olahraga secukupnya adalah cara terbaik menjaga kesehatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jadwal tidur teratur dan olahraga secukupnya adalah cara terbaik menjaga kesehatan.",
        audioToSpeak = "规律作息和适量运动是保持身体健康的最好方式。"
    ),
    Exercise(
        id = "u45_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "如果感冒 伴随持续 发烧 一定要 及时去 医院就诊",
        targetPinyin = "Rúguǒgǎnmào bànsuíchíxù fāshāo yídìngyào jíshíqù yīyuànjiùzhěn",
        targetTranslation = "Jika flu disertai demam berkepanjangan wajib segera periksa ke rumah sakit.",
        sentenceWithBlank = "Arti dari 「发烧」 adalah ________.",
        options = listOf("rawat inap", "demam tinggi", "pasien", "keluar RS (sembuh)"),
        correctAnswer = "demam tinggi",
        audioToSpeak = "如果感冒伴随持续发烧一定要及时去医院就诊。"
    ),
    Exercise(
        id = "u45_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika flu disertai demam berkepanjangan wajib segera periksa ke rumah sakit.",
        targetHanzi = "如果感冒 伴随持续 发烧 一定要 及时去 医院就诊",
        targetPinyin = "Rúguǒgǎnmào bànsuíchíxù fāshāo yídìngyào jíshíqù yīyuànjiùzhěn",
        wordChips = listOf("如果感冒:Rúguǒgǎnmào", "伴随持续:bànsuíchíxù", "发烧:fāshāo", "一定要:yídìngyào", "医院就诊:yīyuànjiùzhěn", "及时去:jíshíqù"),
        correctAnswer = "如果感冒,伴随持续,发烧,一定要,及时去,医院就诊",
        illustrationRes = 0,
        audioToSpeak = "如果感冒伴随持续发烧一定要及时去医院就诊。"
    ),
    Exercise(
        id = "u45_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jadwal tidur teratur dan olahraga secukupnya adalah cara terbaik menjaga kesehatan.",
        targetHanzi = "规律作息和 适量 运动是 保持身体 健康的 最好方式",
        targetPinyin = "Guīlǜzuòxīhé shìliàng yùndòngshì bǎochíshēntǐ jiànkāngde zuìhǎofāngshì",
        wordChips = listOf("运动是:yùndòngshì", "适量:shìliàng", "保持身体:bǎochíshēntǐ", "规律作息和:Guīlǜzuòxīhé", "健康的:jiànkāngde", "最好方式:zuìhǎofāngshì"),
        correctAnswer = "规律作息和,适量,运动是,保持身体,健康的,最好方式",
        audioToSpeak = "规律作息和适量运动是保持身体健康的最好方式。"
    )
)
