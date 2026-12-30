package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 1: Krisis, Salah Paham & Sukses Sempurna
 * Kosakata: 危机 (wēijī), 误解 (wùjiě), 圆满 (yuánmǎn)
 */

val bab254Stage1Part1Exercises = listOf(
    Exercise(
        id = "u254_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "团队冷静应对顺利化解了这次危机",
        targetPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        targetTranslation = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        dialogueSpeakerText = "有什么想法直接说出来免得产生误解",
        dialogueSpeakerPinyin = "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě",
        dialogueBlankIsFirst = true,
        wordChips = listOf("团队:Tuánduì", "危机:wēijī", "化解:huàjiě", "顺利:shùnlì", "这次:zhècì", "了:le", "冷静:lěngjìng", "应对:yìngduì"),
        correctAnswer = "团队,冷静,应对,顺利,化解,了,这次,危机",
        audioToSpeak = "团队冷静应对顺利化解了这次危机。"
    ),
    Exercise(
        id = "u254_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有什么想法直接说出来免得产生误解",
        targetPinyin = "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě",
        targetTranslation = "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
        dialogueSpeakerText = "团队冷静应对顺利化解了这次危机",
        dialogueSpeakerPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("说出来:shuōchūlái", "想法:xiǎngfǎ", "误解:wùjiě", "什么:shénme", "有:Yǒu", "产生:chǎnshēng", "直接:zhíjiē", "免得:miǎnde"),
        correctAnswer = "有,什么,想法,直接,说出来,免得,产生,误解",
        audioToSpeak = "有什么想法直接说出来免得产生误解。"
    ),
    Exercise(
        id = "u254_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "团队冷静应对顺利化解了这次危机",
        targetPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        targetTranslation = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        sentenceWithBlank = "____ 冷静 应对 顺利 化解 了 这次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("团队:Tuánduì", "危机:wēijī", "化解:huàjiě", "顺利:shùnlì"),
        correctAnswer = "团队,危机",
        audioToSpeak = "团队冷静应对顺利化解了这次危机。"
    ),
    Exercise(
        id = "u254_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有什么想法直接说出来免得产生误解",
        targetPinyin = "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě",
        targetTranslation = "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
        sentenceWithBlank = "____ 什么 想法 直接 说出来 免得 产生 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "误解:wùjiě", "说出来:shuōchūlái", "想法:xiǎngfǎ"),
        correctAnswer = "有,误解",
        audioToSpeak = "有什么想法直接说出来免得产生误解。"
    ),
    Exercise(
        id = "u254_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s1_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u254_s1_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u254_s1_p1_p1_1", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s1_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u254_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u254_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u254_s1_p1_p2_1", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s1_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u254_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圆满",
        targetPinyin = "yuánmǎn",
        targetTranslation = "sukses sempurna",
        correctAnswer = "sukses sempurna",
        audioToSpeak = "圆满",
        pictureOptions = listOf(
            PictureOption("u254_s1_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s1_p1_q3_pc1_opt3", "sukses sempurna", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u254_s1_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u254_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定价",
        targetPinyin = "dìngjià",
        targetTranslation = "penetapan harga",
        correctAnswer = "penetapan harga",
        audioToSpeak = "定价",
        pictureOptions = listOf(
            PictureOption("u254_s1_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u254_s1_p1_q3_pc2_opt2", "penetapan harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u254_s1_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u254_s1_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u254_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s1_p1_q3_1", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s1_p1_q3_2", "误解", "wùjiě", "salah paham"),
            MatchPairItem("u254_s1_p1_q3_3", "圆满", "yuánmǎn", "sukses sempurna"),
            MatchPairItem("u254_s1_p1_q3_4", "定价", "dìngjià", "penetapan harga")
        )
    ),
    Exercise(
        id = "u254_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "krisis",
        sentenceWithBlank = "危机 (________)",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        correctAnswer = "weiji",
        keyboardKeys = listOf("w", "e", "i", "j", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "危机"
    ),
    Exercise(
        id = "u254_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salah paham",
        sentenceWithBlank = "误解 (________)",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        correctAnswer = "wujie",
        keyboardKeys = listOf("w", "u", "j", "i", "e", "a", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "误解"
    ),
    Exercise(
        id = "u254_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "团队 冷静 应对 顺利 化解 了 这次 危机",
        targetPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        targetTranslation = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        options = listOf(
            "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        audioToSpeak = "团队冷静应对顺利化解了这次危机。"
    ),
    Exercise(
        id = "u254_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 什么 想法 直接 说出来 免得 产生 误解",
        targetPinyin = "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě",
        targetTranslation = "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
        options = listOf(
            "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
        audioToSpeak = "有什么想法直接说出来免得产生误解。"
    ),
    Exercise(
        id = "u254_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "团队 冷静 应对 顺利 化解 了 这次 危机",
        targetPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        targetTranslation = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        sentenceWithBlank = "Tim merespons dengan tenang dan berhasil mengatasi ________ ini.",
        options = listOf("penetapan harga", "krisis", "salah paham", "sukses sempurna"),
        correctAnswer = "krisis",
        audioToSpeak = "团队冷静应对顺利化解了这次危机。"
    ),
    Exercise(
        id = "u254_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.",
        targetHanzi = "团队 冷静 应对 顺利 化解 了 这次 危机",
        targetPinyin = "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī",
        wordChips = listOf("团队:Tuánduì", "危机:wēijī", "化解:huàjiě", "顺利:shùnlì", "这次:zhècì", "了:le", "冷静:lěngjìng", "应对:yìngduì"),
        correctAnswer = "团队,冷静,应对,顺利,化解,了,这次,危机",
        illustrationRes = 0,
        audioToSpeak = "团队冷静应对顺利化解了这次危机。"
    ),
    Exercise(
        id = "u254_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau ada pikiran langsung sampaikan agar tidak timbul salah paham.",
        targetHanzi = "有 什么 想法 直接 说出来 免得 产生 误解",
        targetPinyin = "Yǒu shénme xiǎngfǎ zhíjiē shuōchūlái miǎnde chǎnshēng wùjiě",
        wordChips = listOf("说出来:shuōchūlái", "想法:xiǎngfǎ", "误解:wùjiě", "什么:shénme", "有:Yǒu", "产生:chǎnshēng", "直接:zhíjiē", "免得:miǎnde"),
        correctAnswer = "有,什么,想法,直接,说出来,免得,产生,误解",
        audioToSpeak = "有什么想法直接说出来免得产生误解。"
    )
)

val bab254Stage1Part2Exercises = listOf(
    Exercise(
        id = "u254_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s1_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u254_s1_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u254_s1_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s1_p2_p1_1", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圆满",
        targetPinyin = "yuánmǎn",
        targetTranslation = "sukses sempurna",
        correctAnswer = "sukses sempurna",
        audioToSpeak = "圆满",
        pictureOptions = listOf(
            PictureOption("u254_s1_p2_p2_1", "sukses sempurna", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u254_s1_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u254_s1_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u254_s1_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u254_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s1_p2_q3_pc1_opt1", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s1_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s1_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u254_s1_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u254_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定价",
        targetPinyin = "dìngjià",
        targetTranslation = "penetapan harga",
        correctAnswer = "penetapan harga",
        audioToSpeak = "定价",
        pictureOptions = listOf(
            PictureOption("u254_s1_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u254_s1_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u254_s1_p2_q3_pc2_opt1", "penetapan harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u254_s1_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u254_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s1_p2_q3_1", "误解", "wùjiě", "salah paham"),
            MatchPairItem("u254_s1_p2_q3_2", "圆满", "yuánmǎn", "sukses sempurna"),
            MatchPairItem("u254_s1_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s1_p2_q3_4", "定价", "dìngjià", "penetapan harga")
        )
    ),
    Exercise(
        id = "u254_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "salah paham",
        sentenceWithBlank = "误解 (________)",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        correctAnswer = "wujie",
        keyboardKeys = listOf("w", "u", "j", "i", "e", "a", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "误解"
    ),
    Exercise(
        id = "u254_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sukses sempurna",
        sentenceWithBlank = "圆满 (________)",
        targetHanzi = "圆满",
        targetPinyin = "yuánmǎn",
        correctAnswer = "yuanman",
        keyboardKeys = listOf("y", "u", "a", "n", "m", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "圆满"
    ),
    Exercise(
        id = "u254_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 充分 准备 这次 活动 取得 圆满 成功",
        targetPinyin = "Jīngguò chōngfèn zhǔnbèi zhècì huódòng qǔdé yuánmǎn chénggōng",
        targetTranslation = "Berkat persiapan matang, acara kali ini meraih sukses sempurna.",
        options = listOf(
            "Berkat persiapan matang, acara kali ini meraih sukses sempurna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berkat persiapan matang, acara kali ini meraih sukses sempurna.",
        audioToSpeak = "经过充分准备这次活动取得圆满成功。"
    ),
    Exercise(
        id = "u254_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 聊开 以后 之前的 误解 全部 消除了",
        targetPinyin = "Wǒmen liáokāi yǐhòu zhīqiánde wùjiě quánbù xiāochúle",
        targetTranslation = "Setelah kami berbicara terbuka, semua salah paham sebelumnya hilang.",
        options = listOf(
            "Setelah kami berbicara terbuka, semua salah paham sebelumnya hilang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kami berbicara terbuka, semua salah paham sebelumnya hilang.",
        audioToSpeak = "我们聊开以后之前的误解全部消除了。"
    ),
    Exercise(
        id = "u254_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 充分 准备 这次 活动 取得 圆满 成功",
        targetPinyin = "Jīngguò chōngfèn zhǔnbèi zhècì huódòng qǔdé yuánmǎn chénggōng",
        targetTranslation = "Berkat persiapan matang, acara kali ini meraih sukses sempurna.",
        sentenceWithBlank = "Arti dari 「误解」 adalah ________.",
        options = listOf("krisis", "salah paham", "sukses sempurna", "penetapan harga"),
        correctAnswer = "salah paham",
        audioToSpeak = "经过充分准备这次活动取得圆满成功。"
    ),
    Exercise(
        id = "u254_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat persiapan matang, acara kali ini meraih sukses sempurna.",
        targetHanzi = "经过 充分 准备 这次 活动 取得 圆满 成功",
        targetPinyin = "Jīngguò chōngfèn zhǔnbèi zhècì huódòng qǔdé yuánmǎn chénggōng",
        wordChips = listOf("经过:Jīngguò", "取得:qǔdé", "准备:zhǔnbèi", "这次:zhècì", "圆满:yuánmǎn", "活动:huódòng", "充分:chōngfèn", "成功:chénggōng"),
        correctAnswer = "经过,充分,准备,这次,活动,取得,圆满,成功",
        illustrationRes = 0,
        audioToSpeak = "经过充分准备这次活动取得圆满成功。"
    ),
    Exercise(
        id = "u254_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kami berbicara terbuka, semua salah paham sebelumnya hilang.",
        targetHanzi = "我们 聊开 以后 之前的 误解 全部 消除了",
        targetPinyin = "Wǒmen liáokāi yǐhòu zhīqiánde wùjiě quánbù xiāochúle",
        wordChips = listOf("消除了:xiāochúle", "误解:wùjiě", "聊开:liáokāi", "之前的:zhīqiánde", "我们:Wǒmen", "全部:quánbù", "以后:yǐhòu"),
        correctAnswer = "我们,聊开,以后,之前的,误解,全部,消除了",
        audioToSpeak = "我们聊开以后之前的误解全部消除了。"
    )
)
