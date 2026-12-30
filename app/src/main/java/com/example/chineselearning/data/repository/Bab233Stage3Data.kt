package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 3: Ujian, Jujur & Tenang Mantap
 * Kosakata: 考验 (kǎoyàn), 老实 (lǎoshi), 踏实 (tāshi)
 */

val bab233Stage3Part1Exercises = listOf(
    Exercise(
        id = "u233_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次任务是对团队的重大考验",
        targetPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        targetTranslation = "Tugas kali ini adalah ujian besar bagi tim.",
        dialogueSpeakerText = "他为人非常老实大家都信任他",
        dialogueSpeakerPinyin = "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("任务:rènwu", "的:de", "考验:kǎoyàn", "对:duì", "这次:Zhècì", "是:shì", "团队:tuánduì", "重大:zhòngdà"),
        correctAnswer = "这次,任务,是,对,团队,的,重大,考验",
        audioToSpeak = "这次任务是对团队的重大考验。"
    ),
    Exercise(
        id = "u233_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他为人非常老实大家都信任他",
        targetPinyin = "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā",
        targetTranslation = "Dia orangnya sangat jujur, semua orang memercayainya.",
        dialogueSpeakerText = "这次任务是对团队的重大考验",
        dialogueSpeakerPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "非常:fēicháng", "为人:wéirén", "大家:dàjiā", "老实:lǎoshi", "他:Tā", "他:tā", "信任:xìnrèn"),
        correctAnswer = "他,为人,非常,老实,大家,都,信任,他",
        audioToSpeak = "他为人非常老实大家都信任他。"
    ),
    Exercise(
        id = "u233_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次任务是对团队的重大考验",
        targetPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        targetTranslation = "Tugas kali ini adalah ujian besar bagi tim.",
        sentenceWithBlank = "____ 任务 是 对 团队 的 重大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "考验:kǎoyàn", "任务:rènwu", "的:de"),
        correctAnswer = "这次,考验",
        audioToSpeak = "这次任务是对团队的重大考验。"
    ),
    Exercise(
        id = "u233_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他为人非常老实大家都信任他",
        targetPinyin = "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā",
        targetTranslation = "Dia orangnya sangat jujur, semua orang memercayainya.",
        sentenceWithBlank = "____ 为人 非常 老实 大家 都 信任 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "他:Tā", "都:dōu", "非常:fēicháng"),
        correctAnswer = "他,他",
        audioToSpeak = "他为人非常老实大家都信任他。"
    ),
    Exercise(
        id = "u233_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考验",
        targetPinyin = "kǎoyàn",
        targetTranslation = "menguji / ujian",
        correctAnswer = "menguji / ujian",
        audioToSpeak = "考验",
        pictureOptions = listOf(
            PictureOption("u233_s3_p1_p1_1", "menguji / ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u233_s3_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u233_s3_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u233_s3_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u233_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老实",
        targetPinyin = "lǎoshi",
        targetTranslation = "jujur / lugu",
        correctAnswer = "jujur / lugu",
        audioToSpeak = "老实",
        pictureOptions = listOf(
            PictureOption("u233_s3_p1_p2_1", "jujur / lugu", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s3_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u233_s3_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u233_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u233_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s3_p1_q3_pc1_opt3", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u233_s3_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u233_s3_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u233_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s3_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u233_s3_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s3_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s3_p1_q3_pc2_opt2", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u233_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s3_p1_q3_1", "考验", "kǎoyàn", "menguji / ujian"),
            MatchPairItem("u233_s3_p1_q3_2", "老实", "lǎoshi", "jujur / lugu"),
            MatchPairItem("u233_s3_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s3_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguji / ujian",
        sentenceWithBlank = "考验 (________)",
        targetHanzi = "考验",
        targetPinyin = "kǎoyàn",
        correctAnswer = "kaoyan",
        keyboardKeys = listOf("k", "a", "o", "y", "n", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "考验"
    ),
    Exercise(
        id = "u233_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jujur / lugu",
        sentenceWithBlank = "老实 (________)",
        targetHanzi = "老实",
        targetPinyin = "lǎoshi",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "老实"
    ),
    Exercise(
        id = "u233_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 任务 是 对 团队 的 重大 考验",
        targetPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        targetTranslation = "Tugas kali ini adalah ujian besar bagi tim.",
        options = listOf(
            "Tugas kali ini adalah ujian besar bagi tim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tugas kali ini adalah ujian besar bagi tim.",
        audioToSpeak = "这次任务是对团队的重大考验。"
    ),
    Exercise(
        id = "u233_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 为人 非常 老实 大家 都 信任 他",
        targetPinyin = "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā",
        targetTranslation = "Dia orangnya sangat jujur, semua orang memercayainya.",
        options = listOf(
            "Dia orangnya sangat jujur, semua orang memercayainya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia orangnya sangat jujur, semua orang memercayainya.",
        audioToSpeak = "他为人非常老实大家都信任他。"
    ),
    Exercise(
        id = "u233_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 任务 是 对 团队 的 重大 考验",
        targetPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        targetTranslation = "Tugas kali ini adalah ujian besar bagi tim.",
        sentenceWithBlank = "Arti dari 「考验」 adalah ________.",
        options = listOf("memeriksa", "akurat dan tepat", "mengukur", "menguji"),
        correctAnswer = "menguji",
        audioToSpeak = "这次任务是对团队的重大考验。"
    ),
    Exercise(
        id = "u233_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tugas kali ini adalah ujian besar bagi tim.",
        targetHanzi = "这次 任务 是 对 团队 的 重大 考验",
        targetPinyin = "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn",
        wordChips = listOf("任务:rènwu", "的:de", "考验:kǎoyàn", "对:duì", "这次:Zhècì", "是:shì", "团队:tuánduì", "重大:zhòngdà"),
        correctAnswer = "这次,任务,是,对,团队,的,重大,考验",
        illustrationRes = 0,
        audioToSpeak = "这次任务是对团队的重大考验。"
    ),
    Exercise(
        id = "u233_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia orangnya sangat jujur, semua orang memercayainya.",
        targetHanzi = "他 为人 非常 老实 大家 都 信任 他",
        targetPinyin = "Tā wéirén fēicháng lǎoshi dàjiā dōu xìnrèn tā",
        wordChips = listOf("都:dōu", "非常:fēicháng", "为人:wéirén", "大家:dàjiā", "老实:lǎoshi", "他:Tā", "他:tā", "信任:xìnrèn"),
        correctAnswer = "他,为人,非常,老实,大家,都,信任,他",
        audioToSpeak = "他为人非常老实大家都信任他。"
    )
)

val bab233Stage3Part2Exercises = listOf(
    Exercise(
        id = "u233_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老实",
        targetPinyin = "lǎoshi",
        targetTranslation = "jujur / lugu",
        correctAnswer = "jujur / lugu",
        audioToSpeak = "老实",
        pictureOptions = listOf(
            PictureOption("u233_s3_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u233_s3_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u233_s3_p2_p1_1", "jujur / lugu", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s3_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u233_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踏实",
        targetPinyin = "tāshi",
        targetTranslation = "mantap / tenang",
        correctAnswer = "mantap / tenang",
        audioToSpeak = "踏实",
        pictureOptions = listOf(
            PictureOption("u233_s3_p2_p2_1", "mantap / tenang", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u233_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s3_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u233_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s3_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u233_s3_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s3_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s3_p2_q3_pc1_opt1", "mengukur", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s3_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s3_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u233_s3_p2_q3_pc2_opt2", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s3_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u233_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s3_p2_q3_1", "老实", "lǎoshi", "jujur / lugu"),
            MatchPairItem("u233_s3_p2_q3_2", "踏实", "tāshi", "mantap / tenang"),
            MatchPairItem("u233_s3_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s3_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jujur / lugu",
        sentenceWithBlank = "老实 (________)",
        targetHanzi = "老实",
        targetPinyin = "lǎoshi",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "老实"
    ),
    Exercise(
        id = "u233_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mantap / tenang",
        sentenceWithBlank = "踏实 (________)",
        targetHanzi = "踏实",
        targetPinyin = "tāshi",
        correctAnswer = "tashi",
        keyboardKeys = listOf("t", "a", "s", "h", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "踏实"
    ),
    Exercise(
        id = "u233_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 工作 做 完 心里 才 觉得 踏实",
        targetPinyin = "Bǎ gōngzuò zuò wán xīnlǐ cái juéde tāshi",
        targetTranslation = "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap.",
        options = listOf(
            "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap.",
        audioToSpeak = "把工作做完心里才觉得踏实。"
    ),
    Exercise(
        id = "u233_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 会 考验 我们 之间 的 友谊",
        targetPinyin = "Shíjiān huì kǎoyàn wǒmen zhījiān de yǒuyì",
        targetTranslation = "Waktu akan menguji persahabatan di antara kita.",
        options = listOf(
            "Waktu akan menguji persahabatan di antara kita.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu akan menguji persahabatan di antara kita.",
        audioToSpeak = "时间会考验我们之间的友谊。"
    ),
    Exercise(
        id = "u233_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "把 工作 做 完 心里 才 觉得 踏实",
        targetPinyin = "Bǎ gōngzuò zuò wán xīnlǐ cái juéde tāshi",
        targetTranslation = "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap.",
        sentenceWithBlank = "Arti dari 「老实」 adalah ________.",
        options = listOf("menguji", "jujur", "mengukur", "akurat dan tepat"),
        correctAnswer = "jujur",
        audioToSpeak = "把工作做完心里才觉得踏实。"
    ),
    Exercise(
        id = "u233_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pekerjaan selesai, hati baru terasa tenang dan mantap.",
        targetHanzi = "把 工作 做 完 心里 才 觉得 踏实",
        targetPinyin = "Bǎ gōngzuò zuò wán xīnlǐ cái juéde tāshi",
        wordChips = listOf("觉得:juéde", "踏实:tāshi", "把:Bǎ", "心里:xīnlǐ", "完:wán", "做:zuò", "才:cái", "工作:gōngzuò"),
        correctAnswer = "把,工作,做,完,心里,才,觉得,踏实",
        illustrationRes = 0,
        audioToSpeak = "把工作做完心里才觉得踏实。"
    ),
    Exercise(
        id = "u233_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waktu akan menguji persahabatan di antara kita.",
        targetHanzi = "时间 会 考验 我们 之间 的 友谊",
        targetPinyin = "Shíjiān huì kǎoyàn wǒmen zhījiān de yǒuyì",
        wordChips = listOf("时间:Shíjiān", "会:huì", "之间:zhījiān", "的:de", "我们:wǒmen", "考验:kǎoyàn", "友谊:yǒuyì"),
        correctAnswer = "时间,会,考验,我们,之间,的,友谊",
        audioToSpeak = "时间会考验我们之间的友谊。"
    )
)
