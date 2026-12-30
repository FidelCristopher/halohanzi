package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 7: Tidak Apa-apa
 * Kosakata: 没关系 (méi guānxi), 没事 (méishì)
 */

val bab12Stage7Part1Exercises = listOf(
    Exercise(
        id = "u12_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "没关系下次注意就好",
        targetPinyin = "Méiguānxi xiàcì zhùyì jiù hǎo",
        targetTranslation = "Tidak apa-apa, lain kali hati-hati saja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("没关系:Méiguānxi", "就:jiù", "注意:zhùyì", "好:hǎo", "下次:xiàcì"),
        correctAnswer = "没关系,下次,注意,就,好",
        audioToSpeak = "没关系下次注意就好。"
    ),
    Exercise(
        id = "u12_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "没事别客气呀",
        targetPinyin = "Méishì bié kèqi ya",
        targetTranslation = "Tidak masalah, jangan sungkan ya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("没事:Méishì", "客气:kèqi", "呀:ya", "别:bié"),
        correctAnswer = "没事,别,客气,呀",
        audioToSpeak = "没事别客气呀。"
    ),
    Exercise(
        id = "u12_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "没关系下次注意就好",
        targetPinyin = "Méiguānxi xiàcì zhùyì jiù hǎo",
        targetTranslation = "Tidak apa-apa, lain kali hati-hati saja.",
        sentenceWithBlank = "____ 下次 注意 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("没关系:Méiguānxi", "好:hǎo", "就:jiù", "注意:zhùyì"),
        correctAnswer = "没关系,好",
        audioToSpeak = "没关系下次注意就好。"
    ),
    Exercise(
        id = "u12_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "没事别客气呀",
        targetPinyin = "Méishì bié kèqi ya",
        targetTranslation = "Tidak masalah, jangan sungkan ya.",
        sentenceWithBlank = "____ 别 客气 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("没事:Méishì", "呀:ya", "客气:kèqi", "别:bié"),
        correctAnswer = "没事,呀",
        audioToSpeak = "没事别客气呀。"
    ),
    Exercise(
        id = "u12_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        targetTranslation = "tidak apa-apa",
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "没关系",
        pictureOptions = listOf(
            PictureOption("u12_s7_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u12_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u12_s7_p1_p1_1", "tidak apa-apa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u12_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u12_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没事",
        targetPinyin = "méishì",
        targetTranslation = "tidak masalah / santai saja",
        correctAnswer = "tidak masalah / santai saja",
        audioToSpeak = "没事",
        pictureOptions = listOf(
            PictureOption("u12_s7_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u12_s7_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u12_s7_p1_p2_1", "tidak masalah / santai saja", "", R.drawable.art_log_question, true),
            PictureOption("u12_s7_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u12_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s7_p1_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s7_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u12_s7_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u12_s7_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u12_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s7_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u12_s7_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u12_s7_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u12_s7_p1_q3_pc2_opt3", "perusahaan / kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s7_p1_q3_1", "没关系", "méi guānxi", "tidak apa-apa"),
            MatchPairItem("u12_s7_p1_q3_2", "没事", "méishì", "tidak masalah / santai saja"),
            MatchPairItem("u12_s7_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s7_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak apa-apa",
        sentenceWithBlank = "没关系 (________)",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "o", "b", "d", "h"),
        audioToSpeak = "没关系"
    ),
    Exercise(
        id = "u12_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak masalah / santai saja",
        sentenceWithBlank = "没事 (________)",
        targetHanzi = "没事",
        targetPinyin = "méishì",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "没事"
    ),
    Exercise(
        id = "u12_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没关系 下次 注意 就 好",
        targetPinyin = "Méiguānxi xiàcì zhùyì jiù hǎo",
        targetTranslation = "Tidak apa-apa, lain kali hati-hati saja.",
        options = listOf(
            "Tidak apa-apa, lain kali hati-hati saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak apa-apa, lain kali hati-hati saja.",
        audioToSpeak = "没关系下次注意就好。"
    ),
    Exercise(
        id = "u12_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没事 别 客气 呀",
        targetPinyin = "Méishì bié kèqi ya",
        targetTranslation = "Tidak masalah, jangan sungkan ya.",
        options = listOf(
            "Tidak masalah, jangan sungkan ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak masalah, jangan sungkan ya.",
        audioToSpeak = "没事别客气呀。"
    ),
    Exercise(
        id = "u12_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "没关系 下次 注意 就 好",
        targetPinyin = "Méiguānxi xiàcì zhùyì jiù hǎo",
        targetTranslation = "Tidak apa-apa, lain kali hati-hati saja.",
        sentenceWithBlank = "________, lain kali hati-hati saja.",
        options = listOf("berangkat kerja", "perusahaan", "bekerja", "tidak apa-apa"),
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "没关系下次注意就好。"
    ),
    Exercise(
        id = "u12_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak apa-apa, lain kali hati-hati saja.",
        targetHanzi = "没关系 下次 注意 就 好",
        targetPinyin = "Méiguānxi xiàcì zhùyì jiù hǎo",
        wordChips = listOf("没关系:Méiguānxi", "就:jiù", "注意:zhùyì", "好:hǎo", "下次:xiàcì"),
        correctAnswer = "没关系,下次,注意,就,好",
        illustrationRes = 0,
        audioToSpeak = "没关系下次注意就好。"
    ),
    Exercise(
        id = "u12_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak masalah, jangan sungkan ya.",
        targetHanzi = "没事 别 客气 呀",
        targetPinyin = "Méishì bié kèqi ya",
        wordChips = listOf("没事:Méishì", "客气:kèqi", "呀:ya", "别:bié"),
        correctAnswer = "没事,别,客气,呀",
        audioToSpeak = "没事别客气呀。"
    )
)

val bab12Stage7Part2Exercises = listOf(
    Exercise(
        id = "u12_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        targetTranslation = "tidak apa-apa",
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "没关系",
        pictureOptions = listOf(
            PictureOption("u12_s7_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u12_s7_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u12_s7_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u12_s7_p2_p1_1", "tidak apa-apa", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u12_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没事",
        targetPinyin = "méishì",
        targetTranslation = "tidak masalah / santai saja",
        correctAnswer = "tidak masalah / santai saja",
        audioToSpeak = "没事",
        pictureOptions = listOf(
            PictureOption("u12_s7_p2_p2_1", "tidak masalah / santai saja", "", R.drawable.art_log_question, true),
            PictureOption("u12_s7_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u12_s7_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u12_s7_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u12_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s7_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u12_s7_p2_q3_pc1_opt4", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s7_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u12_s7_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u12_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s7_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u12_s7_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u12_s7_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u12_s7_p2_q3_pc2_opt3", "perusahaan / kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s7_p2_q3_1", "没关系", "méi guānxi", "tidak apa-apa"),
            MatchPairItem("u12_s7_p2_q3_2", "没事", "méishì", "tidak masalah / santai saja"),
            MatchPairItem("u12_s7_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s7_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak apa-apa",
        sentenceWithBlank = "没关系 (________)",
        targetHanzi = "没关系",
        targetPinyin = "méi guānxi",
        correctAnswer = "meiguanxi",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "x", "o", "b", "d", "h"),
        audioToSpeak = "没关系"
    ),
    Exercise(
        id = "u12_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak masalah / santai saja",
        sentenceWithBlank = "没事 (________)",
        targetHanzi = "没事",
        targetPinyin = "méishì",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "没事"
    ),
    Exercise(
        id = "u12_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对不起 来晚 了 没关系 请坐 吧",
        targetPinyin = "Duìbuqǐ láiwǎn le méiguānxi qǐngzuò ba",
        targetTranslation = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
        options = listOf(
            "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
        audioToSpeak = "对不起来晚了没关系请坐吧。"
    ),
    Exercise(
        id = "u12_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 没事 可以 帮你 搬家",
        targetPinyin = "Zhōumò wǒ méishì kěyǐ bāngnǐ bānjiā",
        targetTranslation = "Akhir pekan saya senggang, bisa bantu kamu pindahan.",
        options = listOf(
            "Akhir pekan saya senggang, bisa bantu kamu pindahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya senggang, bisa bantu kamu pindahan.",
        audioToSpeak = "周末我没事可以帮你搬家。"
    ),
    Exercise(
        id = "u12_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "对不起 来晚 了 没关系 请坐 吧",
        targetPinyin = "Duìbuqǐ láiwǎn le méiguānxi qǐngzuò ba",
        targetTranslation = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
        sentenceWithBlank = "Maaf datang terlambat. ________, silakan duduk.",
        options = listOf("tidak apa-apa", "berangkat kerja", "bekerja", "perusahaan"),
        correctAnswer = "tidak apa-apa",
        audioToSpeak = "对不起来晚了没关系请坐吧。"
    ),
    Exercise(
        id = "u12_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf datang terlambat. Tidak apa-apa, silakan duduk.",
        targetHanzi = "对不起 来晚 了 没关系 请坐 吧",
        targetPinyin = "Duìbuqǐ láiwǎn le méiguānxi qǐngzuò ba",
        wordChips = listOf("没关系:méiguānxi", "对不起:Duìbuqǐ", "请坐:qǐngzuò", "了:le", "吧:ba", "来晚:láiwǎn"),
        correctAnswer = "对不起,来晚,了,没关系,请坐,吧",
        illustrationRes = 0,
        audioToSpeak = "对不起来晚了没关系请坐吧。"
    ),
    Exercise(
        id = "u12_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya senggang, bisa bantu kamu pindahan.",
        targetHanzi = "周末 我 没事 可以 帮你 搬家",
        targetPinyin = "Zhōumò wǒ méishì kěyǐ bāngnǐ bānjiā",
        wordChips = listOf("没事:méishì", "搬家:bānjiā", "可以:kěyǐ", "帮你:bāngnǐ", "周末:Zhōumò", "我:wǒ"),
        correctAnswer = "周末,我,没事,可以,帮你,搬家",
        audioToSpeak = "周末我没事可以帮你搬家。"
    )
)
