package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage4Part1Exercises = listOf(
    Exercise(
        id = "u115_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快阻止他！",
        targetPinyin = "Kuài zǔzhǐ tā!",
        targetTranslation = "Cepat hentikan dia!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("阻止:zǔzhǐ", "他！:tā!", "快:Kuài"),
        correctAnswer = "快,阻止,他！",
        audioToSpeak = "快阻止他！"
    ),
    Exercise(
        id = "u115_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "流血已经止住了。",
        targetPinyin = "Liúxuè yǐjīng zhǐzhù le.",
        targetTranslation = "Pendarahannya sudah berhenti.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("流血:Liúxuè", "止住:zhǐzhù", "已经:yǐjīng", "了。:le."),
        correctAnswer = "流血,已经,止住,了。",
        audioToSpeak = "流血已经止住了。"
    ),
    Exercise(
        id = "u115_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快阻止他！",
        targetPinyin = "Kuài zǔzhǐ tā!",
        targetTranslation = "Cepat hentikan dia!",
        sentenceWithBlank = "____ 阻止 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "他！:tā!", "阻止:zǔzhǐ", "流血:Liúxuè"),
        correctAnswer = "快,他！",
        audioToSpeak = "快阻止他！"
    ),
    Exercise(
        id = "u115_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "流血已经止住了。",
        targetPinyin = "Liúxuè yǐjīng zhǐzhù le.",
        targetTranslation = "Pendarahannya sudah berhenti.",
        sentenceWithBlank = "____ 已经 止住 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("流血:Liúxuè", "了。:le.", "止住:zhǐzhù", "已经:yǐjīng"),
        correctAnswer = "流血,了。",
        audioToSpeak = "流血已经止住了。"
    ),
    Exercise(
        id = "u115_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "止",
        targetPinyin = "zhǐ",
        targetTranslation = "Berhenti / batas",
        correctAnswer = "Berhenti / batas",
        audioToSpeak = "止",
        pictureOptions = listOf(
            PictureOption("u115_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u115_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s4_p1_opt1_1", "Berhenti / batas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u115_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u115_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        targetTranslation = "Mencegah / menghentikan",
        correctAnswer = "Mencegah / menghentikan",
        audioToSpeak = "阻止",
        pictureOptions = listOf(
            PictureOption("u115_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u115_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s4_p1_opt2_1", "Mencegah / menghentikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u115_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u115_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s4_p1_m3_1", "止", "zhǐ", "Berhenti / batas"),
            MatchPairItem("u115_s4_p1_m3_2", "阻止", "zǔzhǐ", "Mencegah / menghentikan")
        )
    ),

    Exercise(
        id = "u115_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berhenti / batas",
        sentenceWithBlank = "止 (________)",
        targetHanzi = "止",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "止"
    ),

    Exercise(
        id = "u115_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencegah / menghentikan",
        sentenceWithBlank = "阻止 (________)",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        correctAnswer = "zuzhi",
        keyboardKeys = listOf("z", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "阻止"
    ),

    Exercise(
        id = "u115_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 阻止 他！",
        targetPinyin = "Kuài zǔzhǐ tā!",
        targetTranslation = "Cepat hentikan dia!",
        correctAnswer = "Cepat hentikan dia!",
        audioToSpeak = "快阻止他！",
        options = listOf(
            "Cepat hentikan dia!",
            "Tolong ukur lebarnya sebentar.",
            "Lebar jalan ini cukup untuk dua mobil.",
            "Saat membeli celana harus melihat panjangnya."
        )
    ),

    Exercise(
        id = "u115_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "流血 已经 止住 了。",
        targetPinyin = "Liúxuè yǐjīng zhǐzhù le.",
        targetTranslation = "Pendarahannya sudah berhenti.",
        correctAnswer = "Pendarahannya sudah berhenti.",
        illustrationRes = 0,
        audioToSpeak = "流血已经止住了。",
        options = listOf(
            "Pendarahannya sudah berhenti.",
            "Setelah minum obat, rasa sakitnya pun berhenti.",
            "Harap serahkan tugas besok.",
            "Aku membelinya menggantikanmu."
        )
    ),

    Exercise(
        id = "u115_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat hentikan dia!",
        targetHanzi = "快 阻止 他！",
        targetPinyin = "Kuài zǔzhǐ tā!",
        wordChips = listOf("阻止:zǔzhǐ", "他！:tā!", "快:Kuài"),
        correctAnswer = "快,阻止,他！",
        illustrationRes = 0,
        audioToSpeak = "快阻止他！"
    ),

    Exercise(
        id = "u115_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pendarahannya sudah berhenti.",
        targetHanzi = "流血 已经 止住 了。",
        targetPinyin = "Liúxuè yǐjīng zhǐzhù le.",
        wordChips = listOf("流血:Liúxuè", "止住:zhǐzhù", "已经:yǐjīng", "了。:le."),
        correctAnswer = "流血,已经,止住,了。",
        audioToSpeak = "流血已经止住了。"
    )
)

val bab115Stage4Part2Exercises = listOf(
    Exercise(
        id = "u115_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        targetTranslation = "Mencegah / menghentikan",
        correctAnswer = "Mencegah / menghentikan",
        audioToSpeak = "阻止",
        pictureOptions = listOf(
            PictureOption("u115_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u115_s4_p2_opt1_1", "Mencegah / menghentikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u115_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u115_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "止",
        targetPinyin = "zhǐ",
        targetTranslation = "Berhenti / batas",
        correctAnswer = "Berhenti / batas",
        audioToSpeak = "止",
        pictureOptions = listOf(
            PictureOption("u115_s4_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u115_s4_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s4_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u115_s4_p2_q2_pc1_opt3", "Berhenti / batas", "", R.drawable.art_cloth_bag, true)
        )
    ),
    Exercise(
        id = "u115_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s4_p2_m2_1", "止", "zhǐ", "Berhenti / batas"),
            MatchPairItem("u115_s4_p2_m2_2", "阻止", "zǔzhǐ", "Mencegah / menghentikan")
        )
    ),

    Exercise(
        id = "u115_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencegah / menghentikan",
        sentenceWithBlank = "阻止 (________)",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        correctAnswer = "zuzhi",
        keyboardKeys = listOf("z", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "阻止"
    ),

    Exercise(
        id = "u115_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谁 都 不能 阻止 我 学习。",
        targetPinyin = "Shéi dōu bùnéng zǔzhǐ wǒ xuéxí.",
        targetTranslation = "Siapa pun tidak bisa menghalangiku belajar.",
        correctAnswer = "Siapa pun tidak bisa menghalangiku belajar.",
        audioToSpeak = "谁都不能阻止我学习。",
        options = listOf(
            "Siapa pun tidak bisa menghalangiku belajar.",
            "Lebar jalan ini cukup untuk dua mobil.",
            "Saat membeli celana harus melihat panjangnya.",
            "Cepat hentikan dia!"
        )
    ),

    Exercise(
        id = "u115_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃药 以后， 痛 就 止 了。",
        targetPinyin = "Chīyào yǐhòu, tòng jiù zhǐ le.",
        targetTranslation = "Setelah minum obat, rasa sakitnya pun berhenti.",
        correctAnswer = "Setelah minum obat, rasa sakitnya pun berhenti.",
        illustrationRes = 0,
        audioToSpeak = "吃药以后，痛就止了。",
        options = listOf(
            "Setelah minum obat, rasa sakitnya pun berhenti.",
            "Harap serahkan tugas besok.",
            "Aku membelinya menggantikanmu.",
            "Tolong sampaikan salamku kepada orang tua."
        )
    ),

    Exercise(
        id = "u115_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa pun tidak bisa menghalangiku belajar.",
        targetHanzi = "谁 都 不能 阻止 我 学习。",
        targetPinyin = "Shéi dōu bùnéng zǔzhǐ wǒ xuéxí.",
        wordChips = listOf("谁:Shéi", "阻止:zǔzhǐ", "都:dōu", "学习。:xuéxí.", "不能:bùnéng", "我:wǒ"),
        correctAnswer = "谁,都,不能,阻止,我,学习。",
        illustrationRes = 0,
        audioToSpeak = "谁都不能阻止我学习。"
    ),

    Exercise(
        id = "u115_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah minum obat, rasa sakitnya pun berhenti.",
        targetHanzi = "吃药 以后， 痛 就 止 了。",
        targetPinyin = "Chīyào yǐhòu, tòng jiù zhǐ le.",
        wordChips = listOf("了。:le.", "以后，:yǐhòu,", "痛:tòng", "就:jiù", "吃药:Chīyào", "止:zhǐ"),
        correctAnswer = "吃药,以后，,痛,就,止,了。",
        audioToSpeak = "吃药以后，痛就止了。"
    )
)
