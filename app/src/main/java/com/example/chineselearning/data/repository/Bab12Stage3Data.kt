package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 3: Sibuk & Urusan
 * Kosakata: 忙 (máng), 事 (shì)
 */

val bab12Stage3Part1Exercises = listOf(
    Exercise(
        id = "u12_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最近工作很忙",
        targetPinyin = "Zuìjìn gōngzuò hěn máng",
        targetTranslation = "Belakangan ini pekerjaan sangat sibuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "很:hěn", "忙:máng", "最近:Zuìjìn"),
        correctAnswer = "最近,工作,很,忙",
        audioToSpeak = "最近工作很忙。"
    ),
    Exercise(
        id = "u12_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问你有什么事",
        targetPinyin = "Qǐngwèn nǐ yǒu shénme shì",
        targetTranslation = "Permisi, ada urusan apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "请问:Qǐngwèn", "你:nǐ", "什么:shénme", "事:shì"),
        correctAnswer = "请问,你,有,什么,事",
        audioToSpeak = "请问你有什么事。"
    ),
    Exercise(
        id = "u12_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最近工作很忙",
        targetPinyin = "Zuìjìn gōngzuò hěn máng",
        targetTranslation = "Belakangan ini pekerjaan sangat sibuk.",
        sentenceWithBlank = "____ 工作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最近:Zuìjìn", "忙:máng", "工作:gōngzuò", "很:hěn"),
        correctAnswer = "最近,忙",
        audioToSpeak = "最近工作很忙。"
    ),
    Exercise(
        id = "u12_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问你有什么事",
        targetPinyin = "Qǐngwèn nǐ yǒu shénme shì",
        targetTranslation = "Permisi, ada urusan apa?",
        sentenceWithBlank = "____ 你 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "事:shì", "有:yǒu", "你:nǐ"),
        correctAnswer = "请问,事",
        audioToSpeak = "请问你有什么事。"
    ),
    Exercise(
        id = "u12_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忙",
        targetPinyin = "máng",
        targetTranslation = "sibuk",
        correctAnswer = "sibuk",
        audioToSpeak = "忙",
        pictureOptions = listOf(
            PictureOption("u12_s3_p1_p1_1", "sibuk", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u12_s3_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u12_s3_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u12_s3_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u12_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事",
        targetPinyin = "shì",
        targetTranslation = "urusan / hal",
        correctAnswer = "urusan / hal",
        audioToSpeak = "事",
        pictureOptions = listOf(
            PictureOption("u12_s3_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u12_s3_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u12_s3_p1_p2_1", "urusan / hal", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u12_s3_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u12_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u12_s3_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u12_s3_p1_q3_pc1_opt4", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s3_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u12_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s3_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u12_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s3_p1_q3_pc2_opt4", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s3_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u12_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s3_p1_q3_1", "忙", "máng", "sibuk"),
            MatchPairItem("u12_s3_p1_q3_2", "事", "shì", "urusan / hal"),
            MatchPairItem("u12_s3_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s3_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sibuk",
        sentenceWithBlank = "忙 (________)",
        targetHanzi = "忙",
        targetPinyin = "máng",
        correctAnswer = "mang",
        keyboardKeys = listOf("m", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "忙"
    ),
    Exercise(
        id = "u12_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan / hal",
        sentenceWithBlank = "事 (________)",
        targetHanzi = "事",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "事"
    ),
    Exercise(
        id = "u12_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 工作 很 忙",
        targetPinyin = "Zuìjìn gōngzuò hěn máng",
        targetTranslation = "Belakangan ini pekerjaan sangat sibuk.",
        options = listOf(
            "Belakangan ini pekerjaan sangat sibuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belakangan ini pekerjaan sangat sibuk.",
        audioToSpeak = "最近工作很忙。"
    ),
    Exercise(
        id = "u12_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 你 有 什么 事",
        targetPinyin = "Qǐngwèn nǐ yǒu shénme shì",
        targetTranslation = "Permisi, ada urusan apa?",
        options = listOf(
            "Permisi, ada urusan apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, ada urusan apa?",
        audioToSpeak = "请问你有什么事。"
    ),
    Exercise(
        id = "u12_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最近 工作 很 忙",
        targetPinyin = "Zuìjìn gōngzuò hěn máng",
        targetTranslation = "Belakangan ini pekerjaan sangat sibuk.",
        sentenceWithBlank = "Belakangan ini pekerjaan sangat ________.",
        options = listOf("sibuk", "perusahaan", "bekerja", "berangkat kerja"),
        correctAnswer = "sibuk",
        audioToSpeak = "最近工作很忙。"
    ),
    Exercise(
        id = "u12_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belakangan ini pekerjaan sangat sibuk.",
        targetHanzi = "最近 工作 很 忙",
        targetPinyin = "Zuìjìn gōngzuò hěn máng",
        wordChips = listOf("工作:gōngzuò", "很:hěn", "忙:máng", "最近:Zuìjìn"),
        correctAnswer = "最近,工作,很,忙",
        illustrationRes = 0,
        audioToSpeak = "最近工作很忙。"
    ),
    Exercise(
        id = "u12_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, ada urusan apa?",
        targetHanzi = "请问 你 有 什么 事",
        targetPinyin = "Qǐngwèn nǐ yǒu shénme shì",
        wordChips = listOf("有:yǒu", "请问:Qǐngwèn", "你:nǐ", "什么:shénme", "事:shì"),
        correctAnswer = "请问,你,有,什么,事",
        audioToSpeak = "请问你有什么事。"
    )
)

val bab12Stage3Part2Exercises = listOf(
    Exercise(
        id = "u12_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忙",
        targetPinyin = "máng",
        targetTranslation = "sibuk",
        correctAnswer = "sibuk",
        audioToSpeak = "忙",
        pictureOptions = listOf(
            PictureOption("u12_s3_p2_p1_1", "sibuk", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u12_s3_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u12_s3_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u12_s3_p2_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u12_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事",
        targetPinyin = "shì",
        targetTranslation = "urusan / hal",
        correctAnswer = "urusan / hal",
        audioToSpeak = "事",
        pictureOptions = listOf(
            PictureOption("u12_s3_p2_p2_1", "urusan / hal", "", R.drawable.art_edu_study, true),
            PictureOption("u12_s3_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u12_s3_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u12_s3_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u12_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u12_s3_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s3_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u12_s3_p2_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s3_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u12_s3_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u12_s3_p2_q3_pc2_opt1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s3_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u12_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s3_p2_q3_1", "忙", "máng", "sibuk"),
            MatchPairItem("u12_s3_p2_q3_2", "事", "shì", "urusan / hal"),
            MatchPairItem("u12_s3_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s3_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sibuk",
        sentenceWithBlank = "忙 (________)",
        targetHanzi = "忙",
        targetPinyin = "máng",
        correctAnswer = "mang",
        keyboardKeys = listOf("m", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "忙"
    ),
    Exercise(
        id = "u12_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan / hal",
        sentenceWithBlank = "事 (________)",
        targetHanzi = "事",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "事"
    ),
    Exercise(
        id = "u12_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 再忙 也要 记得 按时 吃饭",
        targetPinyin = "Gōngzuò zàimáng yěyào jìde ànshí chīfàn",
        targetTranslation = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
        options = listOf(
            "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
        audioToSpeak = "工作再忙也要记得按时吃饭。"
    ),
    Exercise(
        id = "u12_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 明天 下午 有点 事要 办",
        targetPinyin = "Wǒ míngtiān xiàwǔ yǒudiǎn shìyào bàn",
        targetTranslation = "Besok sore saya ada sedikit urusan yang harus diselesaikan.",
        options = listOf(
            "Besok sore saya ada sedikit urusan yang harus diselesaikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok sore saya ada sedikit urusan yang harus diselesaikan.",
        audioToSpeak = "我明天下午有点事要办。"
    ),
    Exercise(
        id = "u12_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "工作 再忙 也要 记得 按时 吃饭",
        targetPinyin = "Gōngzuò zàimáng yěyào jìde ànshí chīfàn",
        targetTranslation = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
        sentenceWithBlank = "Se________ apa pun bekerja, tetap ingat makan tepat waktu.",
        options = listOf("berangkat kerja", "sibuk", "perusahaan", "bekerja"),
        correctAnswer = "sibuk",
        audioToSpeak = "工作再忙也要记得按时吃饭。"
    ),
    Exercise(
        id = "u12_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sesibuk apa pun bekerja, tetap ingat makan tepat waktu.",
        targetHanzi = "工作 再忙 也要 记得 按时 吃饭",
        targetPinyin = "Gōngzuò zàimáng yěyào jìde ànshí chīfàn",
        wordChips = listOf("记得:jìde", "按时:ànshí", "也要:yěyào", "吃饭:chīfàn", "再忙:zàimáng", "工作:Gōngzuò"),
        correctAnswer = "工作,再忙,也要,记得,按时,吃饭",
        illustrationRes = 0,
        audioToSpeak = "工作再忙也要记得按时吃饭。"
    ),
    Exercise(
        id = "u12_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok sore saya ada sedikit urusan yang harus diselesaikan.",
        targetHanzi = "我 明天 下午 有点 事要 办",
        targetPinyin = "Wǒ míngtiān xiàwǔ yǒudiǎn shìyào bàn",
        wordChips = listOf("下午:xiàwǔ", "有点:yǒudiǎn", "我:Wǒ", "事要:shìyào", "明天:míngtiān", "办:bàn"),
        correctAnswer = "我,明天,下午,有点,事要,办",
        audioToSpeak = "我明天下午有点事要办。"
    )
)
