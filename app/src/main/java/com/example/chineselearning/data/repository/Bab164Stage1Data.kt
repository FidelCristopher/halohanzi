package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage1Part1Exercises = listOf(
    Exercise(
        id = "u164_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个项目很重要。",
        targetPinyin = "Zhège xiàngmù hěn zhòngyào.",
        targetTranslation = "Proyek ini sangat penting.",
        dialogueSpeakerText = "公司去年成立了。",
        dialogueSpeakerPinyin = "Gōngsī qùnián chénglì le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("项目:xiàngmù", "重要。:zhòngyào.", "这个:Zhège", "很:hěn"),
        correctAnswer = "这个,项目,很,重要。",
        audioToSpeak = "这个项目很重要。"
    ),
    Exercise(
        id = "u164_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司去年成立了。",
        targetPinyin = "Gōngsī qùnián chénglì le.",
        targetTranslation = "Perusahaan didirikan tahun lalu.",
        dialogueSpeakerText = "这个项目很重要。",
        dialogueSpeakerPinyin = "Zhège xiàngmù hěn zhòngyào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "成立:chénglì", "去年:qùnián", "公司:Gōngsī"),
        correctAnswer = "公司,去年,成立,了。",
        audioToSpeak = "公司去年成立了。"
    ),
    Exercise(
        id = "u164_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个项目很重要。",
        targetPinyin = "Zhège xiàngmù hěn zhòngyào.",
        targetTranslation = "Proyek ini sangat penting.",
        sentenceWithBlank = "____ 项目 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "重要。:zhòngyào.", "项目:xiàngmù", "很:hěn"),
        correctAnswer = "这个,重要。",
        audioToSpeak = "这个项目很重要。"
    ),
    Exercise(
        id = "u164_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司去年成立了。",
        targetPinyin = "Gōngsī qùnián chénglì le.",
        targetTranslation = "Perusahaan didirikan tahun lalu.",
        sentenceWithBlank = "____ 去年 成立 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "了。:le.", "成立:chénglì", "去年:qùnián"),
        correctAnswer = "公司,了。",
        audioToSpeak = "公司去年成立了。"
    ),
    Exercise(
        id = "u164_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项目",
        targetPinyin = "xiàngmù",
        targetTranslation = "Proyek / program",
        correctAnswer = "Proyek / program",
        audioToSpeak = "项目",
        pictureOptions = listOf(
            PictureOption("u164_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u164_s1_p1_opt1_1", "Proyek / program", "", R.drawable.art_fam_home, true),
            PictureOption("u164_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u164_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        targetTranslation = "Proyek / teknik",
        correctAnswer = "Proyek / teknik",
        audioToSpeak = "工程",
        pictureOptions = listOf(
            PictureOption("u164_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s1_p1_opt2_1", "Proyek / teknik", "", R.drawable.art_calendar_clock, true),
            PictureOption("u164_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u164_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成立",
        targetPinyin = "chénglì",
        targetTranslation = "Mendirikan",
        correctAnswer = "Mendirikan",
        audioToSpeak = "成立",
        pictureOptions = listOf(
            PictureOption("u164_s1_p1_q3_pc1_opt2", "Mendirikan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u164_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u164_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s1_p1_m3_1", "项目", "xiàngmù", "Proyek / program"),
            MatchPairItem("u164_s1_p1_m3_2", "工程", "gōngchéng", "Proyek / teknik"),
            MatchPairItem("u164_s1_p1_m3_3", "成立", "chénglì", "Mendirikan")
        )
    ),

    Exercise(
        id = "u164_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Proyek / program",
        sentenceWithBlank = "项目 (________)",
        targetHanzi = "项目",
        targetPinyin = "xiàngmù",
        correctAnswer = "xiangmu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "m", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "项目"
    ),

    Exercise(
        id = "u164_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Proyek / teknik",
        sentenceWithBlank = "工程 (________)",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        correctAnswer = "gongcheng",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "e", "a", "i", "u", "s", "t", "l"),
        audioToSpeak = "工程"
    ),

    Exercise(
        id = "u164_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 项目 很 重要。",
        targetPinyin = "Zhège xiàngmù hěn zhòngyào.",
        targetTranslation = "Proyek ini sangat penting.",
        correctAnswer = "Proyek ini sangat penting.",
        audioToSpeak = "这个项目很重要。",
        options = listOf(
            "Proyek ini sangat penting.",
            "Rencana baru mulai dilaksanakan.",
            "Kami menjalankan tugas dengan sungguh-sungguh.",
            "Sekolah mulai memberlakukan aturan baru bulan depan."
        )
    ),

    Exercise(
        id = "u164_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 去年 成立 了。",
        targetPinyin = "Gōngsī qùnián chénglì le.",
        targetTranslation = "Perusahaan didirikan tahun lalu.",
        correctAnswer = "Perusahaan didirikan tahun lalu.",
        illustrationRes = 0,
        audioToSpeak = "公司去年成立了。",
        options = listOf(
            "Perusahaan didirikan tahun lalu.",
            "Sekolah mulai memberlakukan aturan baru bulan depan.",
            "Semua orang harus melaksanakan sesuai rencana.",
            "Saya sudah mewujudkan impian."
        )
    ),

    Exercise(
        id = "u164_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek ini sangat penting.",
        targetHanzi = "这个 项目 很 重要。",
        targetPinyin = "Zhège xiàngmù hěn zhòngyào.",
        wordChips = listOf("项目:xiàngmù", "重要。:zhòngyào.", "这个:Zhège", "很:hěn"),
        correctAnswer = "这个,项目,很,重要。",
        illustrationRes = 0,
        audioToSpeak = "这个项目很重要。"
    ),

    Exercise(
        id = "u164_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan didirikan tahun lalu.",
        targetHanzi = "公司 去年 成立 了。",
        targetPinyin = "Gōngsī qùnián chénglì le.",
        wordChips = listOf("了。:le.", "成立:chénglì", "去年:qùnián", "公司:Gōngsī"),
        correctAnswer = "公司,去年,成立,了。",
        audioToSpeak = "公司去年成立了。"
    )
)

val bab164Stage1Part2Exercises = listOf(
    Exercise(
        id = "u164_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        targetTranslation = "Proyek / teknik",
        correctAnswer = "Proyek / teknik",
        audioToSpeak = "工程",
        pictureOptions = listOf(
            PictureOption("u164_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u164_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u164_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u164_s1_p2_opt1_1", "Proyek / teknik", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u164_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成立",
        targetPinyin = "chénglì",
        targetTranslation = "Mendirikan",
        correctAnswer = "Mendirikan",
        audioToSpeak = "成立",
        pictureOptions = listOf(
            PictureOption("u164_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u164_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u164_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s1_p2_opt2_1", "Mendirikan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u164_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项目",
        targetPinyin = "xiàngmù",
        targetTranslation = "Proyek / program",
        correctAnswer = "Proyek / program",
        audioToSpeak = "项目",
        pictureOptions = listOf(
            PictureOption("u164_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s1_p2_q3_pc1_opt3", "Proyek / program", "", R.drawable.art_fam_home, true),
            PictureOption("u164_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u164_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u164_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s1_p2_m3_1", "项目", "xiàngmù", "Proyek / program"),
            MatchPairItem("u164_s1_p2_m3_2", "工程", "gōngchéng", "Proyek / teknik"),
            MatchPairItem("u164_s1_p2_m3_3", "成立", "chénglì", "Mendirikan")
        )
    ),

    Exercise(
        id = "u164_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Proyek / teknik",
        sentenceWithBlank = "工程 (________)",
        targetHanzi = "工程",
        targetPinyin = "gōngchéng",
        correctAnswer = "gongcheng",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "e", "a", "i", "u", "s", "t", "l"),
        audioToSpeak = "工程"
    ),

    Exercise(
        id = "u164_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendirikan",
        sentenceWithBlank = "成立 (________)",
        targetHanzi = "成立",
        targetPinyin = "chénglì",
        correctAnswer = "chengli",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "l", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "成立"
    ),

    Exercise(
        id = "u164_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 工程 明年 就 能 完成。",
        targetPinyin = "Zhèxiàng gōngchéng míngtiān jiù néng wánchéng.",
        targetTranslation = "Proyek ini bisa selesai tahun depan.",
        correctAnswer = "Proyek ini bisa selesai tahun depan.",
        audioToSpeak = "这项工程明年就能完成。",
        options = listOf(
            "Proyek ini bisa selesai tahun depan.",
            "Kami menjalankan tugas dengan sungguh-sungguh.",
            "Sekolah mulai memberlakukan aturan baru bulan depan.",
            "Semua orang harus melaksanakan sesuai rencana."
        )
    ),

    Exercise(
        id = "u164_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 成立 了 一个 新 团队。",
        targetPinyin = "Wǒmen chénglì le yígè xīn tuánduì.",
        targetTranslation = "Kami mendirikan sebuah tim baru.",
        correctAnswer = "Kami mendirikan sebuah tim baru.",
        illustrationRes = 0,
        audioToSpeak = "我们成立了一个新团队。",
        options = listOf(
            "Kami mendirikan sebuah tim baru.",
            "Semua orang harus melaksanakan sesuai rencana.",
            "Saya sudah mewujudkan impian.",
            "Kami telah mencapai kesepakatan."
        )
    ),

    Exercise(
        id = "u164_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek ini bisa selesai tahun depan.",
        targetHanzi = "这项 工程 明年 就 能 完成。",
        targetPinyin = "Zhèxiàng gōngchéng míngtiān jiù néng wánchéng.",
        wordChips = listOf("明年:míngtiān", "就:jiù", "这项:Zhèxiàng", "能:néng", "完成。:wánchéng.", "工程:gōngchéng"),
        correctAnswer = "这项,工程,明年,就,能,完成。",
        illustrationRes = 0,
        audioToSpeak = "这项工程明年就能完成。"
    ),

    Exercise(
        id = "u164_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mendirikan sebuah tim baru.",
        targetHanzi = "我们 成立 了 一个 新 团队。",
        targetPinyin = "Wǒmen chénglì le yígè xīn tuánduì.",
        wordChips = listOf("团队。:tuánduì.", "新:xīn", "成立:chénglì", "了:le", "我们:Wǒmen", "一个:yígè"),
        correctAnswer = "我们,成立,了,一个,新,团队。",
        audioToSpeak = "我们成立了一个新团队。"
    )
)
