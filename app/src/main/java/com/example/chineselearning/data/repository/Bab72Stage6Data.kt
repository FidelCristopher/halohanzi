package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage6Part1Exercises = listOf(
    Exercise(
        id = "u72_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚饭后去散步。",
        targetPinyin = "Wǎnfàn hòu qù sànbù.",
        targetTranslation = "Setelah makan malam pergi jalan santai.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("散步。:sànbù.", "晚饭:Wǎnfàn", "去:qù", "后:hòu"),
        correctAnswer = "晚饭,后,去,散步。",
        audioToSpeak = "晚饭后去散步。"
    ),
    Exercise(
        id = "u72_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在下一站换乘。",
        targetPinyin = "Zài xiàyīzhàn huànchéng.",
        targetTranslation = "Transit di stasiun berikutnya.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:Zài", "换乘。:huànchéng.", "下一站:xiàyīzhàn"),
        correctAnswer = "在,下一站,换乘。",
        audioToSpeak = "在下一站换乘。"
    ),
    Exercise(
        id = "u72_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚饭后去散步。",
        targetPinyin = "Wǎnfàn hòu qù sànbù.",
        targetTranslation = "Setelah makan malam pergi jalan santai.",
        sentenceWithBlank = "____ 后 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚饭:Wǎnfàn", "散步。:sànbù.", "去:qù", "后:hòu"),
        correctAnswer = "晚饭,散步。",
        audioToSpeak = "晚饭后去散步。"
    ),
    Exercise(
        id = "u72_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在下一站换乘。",
        targetPinyin = "Zài xiàyīzhàn huànchéng.",
        targetTranslation = "Transit di stasiun berikutnya.",
        sentenceWithBlank = "____ 下一站 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "换乘。:huànchéng.", "下一站:xiàyīzhàn", "散步。:sànbù."),
        correctAnswer = "在,换乘。",
        audioToSpeak = "在下一站换乘。"
    ),
    Exercise(
        id = "u72_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散步",
        targetPinyin = "sànbù",
        targetTranslation = "Berjalan-jalan santai",
        correctAnswer = "Berjalan-jalan santai",
        audioToSpeak = "散步",
        pictureOptions = listOf(
            PictureOption("u72_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s6_p1_opt1_1", "Berjalan-jalan santai", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u72_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u72_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        targetTranslation = "Transit / pindah kendaraan",
        correctAnswer = "Transit / pindah kendaraan",
        audioToSpeak = "换乘",
        pictureOptions = listOf(
            PictureOption("u72_s6_p1_opt2_1", "Transit / pindah kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u72_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u72_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u72_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u72_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生命",
        targetPinyin = "shēngmìng",
        targetTranslation = "Kehidupan / nyawa",
        correctAnswer = "Kehidupan / nyawa",
        audioToSpeak = "生命",
        pictureOptions = listOf(
            PictureOption("u72_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u72_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u72_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s6_p1_q3_pc1_opt2", "Kehidupan / nyawa", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u72_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s6_p1_m3_1", "散步", "sànbù", "Berjalan-jalan santai"),
            MatchPairItem("u72_s6_p1_m3_2", "换乘", "huànchéng", "Transit / pindah kendaraan"),
            MatchPairItem("u72_s6_p1_m3_3", "生命", "shēngmìng", "Kehidupan / nyawa")
        )
    ),

    Exercise(
        id = "u72_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan-jalan santai",
        sentenceWithBlank = "散步 (________)",
        targetHanzi = "散步",
        targetPinyin = "sànbù",
        correctAnswer = "sanbu",
        keyboardKeys = listOf("s", "a", "n", "b", "u", "e", "i", "o", "g", "h", "t", "l"),
        audioToSpeak = "散步"
    ),

    Exercise(
        id = "u72_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transit / pindah kendaraan",
        sentenceWithBlank = "换乘 (________)",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        correctAnswer = "huancheng",
        keyboardKeys = listOf("h", "u", "a", "n", "c", "e", "g", "i", "o", "s", "t", "l"),
        audioToSpeak = "换乘"
    ),

    Exercise(
        id = "u72_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后 去 散步。",
        targetPinyin = "Wǎnfàn hòu qù sànbù.",
        targetTranslation = "Setelah makan malam pergi jalan santai.",
        correctAnswer = "Setelah makan malam pergi jalan santai.",
        audioToSpeak = "晚饭后去散步。",
        options = listOf(
            "Setelah makan malam pergi jalan santai.",
            "Pertandingan sedang berlangsung.",
            "Wisatawan dari berbagai tempat datang ke sini.",
            "Kita sudah memasuki tahap yang baru."
        )
    ),

    Exercise(
        id = "u72_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 下一站 换乘。",
        targetPinyin = "Zài xiàyīzhàn huànchéng.",
        targetTranslation = "Transit di stasiun berikutnya.",
        correctAnswer = "Transit di stasiun berikutnya.",
        illustrationRes = 0,
        audioToSpeak = "在下一站换乘。",
        options = listOf(
            "Transit di stasiun berikutnya.",
            "Setelah makan malam pergi jalan santai.",
            "Kita harus menghargai kehidupan kita sendiri.",
            "Kakek setiap pagi berjalan santai di taman."
        )
    ),

    Exercise(
        id = "u72_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam pergi jalan santai.",
        targetHanzi = "晚饭 后 去 散步。",
        targetPinyin = "Wǎnfàn hòu qù sànbù.",
        wordChips = listOf("散步。:sànbù.", "晚饭:Wǎnfàn", "去:qù", "后:hòu"),
        correctAnswer = "晚饭,后,去,散步。",
        illustrationRes = 0,
        audioToSpeak = "晚饭后去散步。"
    ),

    Exercise(
        id = "u72_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Transit di stasiun berikutnya.",
        targetHanzi = "在 下一站 换乘。",
        targetPinyin = "Zài xiàyīzhàn huànchéng.",
        wordChips = listOf("在:Zài", "换乘。:huànchéng.", "下一站:xiàyīzhàn"),
        correctAnswer = "在,下一站,换乘。",
        audioToSpeak = "在下一站换乘。"
    )
)

val bab72Stage6Part2Exercises = listOf(
    Exercise(
        id = "u72_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        targetTranslation = "Transit / pindah kendaraan",
        correctAnswer = "Transit / pindah kendaraan",
        audioToSpeak = "换乘",
        pictureOptions = listOf(
            PictureOption("u72_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u72_s6_p2_opt1_1", "Transit / pindah kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u72_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u72_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生命",
        targetPinyin = "shēngmìng",
        targetTranslation = "Kehidupan / nyawa",
        correctAnswer = "Kehidupan / nyawa",
        audioToSpeak = "生命",
        pictureOptions = listOf(
            PictureOption("u72_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s6_p2_opt2_1", "Kehidupan / nyawa", "", R.drawable.art_person_murid, true),
            PictureOption("u72_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u72_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u72_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散步",
        targetPinyin = "sànbù",
        targetTranslation = "Berjalan-jalan santai",
        correctAnswer = "Berjalan-jalan santai",
        audioToSpeak = "散步",
        pictureOptions = listOf(
            PictureOption("u72_s6_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u72_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s6_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s6_p2_q3_pc1_opt3", "Berjalan-jalan santai", "", R.drawable.art_cloth_shoes, true)
        )
    ),
    Exercise(
        id = "u72_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s6_p2_m3_1", "散步", "sànbù", "Berjalan-jalan santai"),
            MatchPairItem("u72_s6_p2_m3_2", "换乘", "huànchéng", "Transit / pindah kendaraan"),
            MatchPairItem("u72_s6_p2_m3_3", "生命", "shēngmìng", "Kehidupan / nyawa")
        )
    ),

    Exercise(
        id = "u72_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Transit / pindah kendaraan",
        sentenceWithBlank = "换乘 (________)",
        targetHanzi = "换乘",
        targetPinyin = "huànchéng",
        correctAnswer = "huancheng",
        keyboardKeys = listOf("h", "u", "a", "n", "c", "e", "g", "i", "o", "s", "t", "l"),
        audioToSpeak = "换乘"
    ),

    Exercise(
        id = "u72_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kehidupan / nyawa",
        sentenceWithBlank = "生命 (________)",
        targetHanzi = "生命",
        targetPinyin = "shēngmìng",
        correctAnswer = "shengming",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "m", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "生命"
    ),

    Exercise(
        id = "u72_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 珍惜 自己的 生命。",
        targetPinyin = "Wǒmen yào zhēnxī zìjǐde shēngmìng.",
        targetTranslation = "Kita harus menghargai kehidupan kita sendiri.",
        correctAnswer = "Kita harus menghargai kehidupan kita sendiri.",
        audioToSpeak = "我们要珍惜自己的生命。",
        options = listOf(
            "Kita harus menghargai kehidupan kita sendiri.",
            "Wisatawan dari berbagai tempat datang ke sini.",
            "Kita sudah memasuki tahap yang baru.",
            "Cerita ini sangat menarik."
        )
    ),

    Exercise(
        id = "u72_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 每天 早上 在 公园 散步。",
        targetPinyin = "Yéye měitiān zǎoshang zài gōngyuán sànbù.",
        targetTranslation = "Kakek setiap pagi berjalan santai di taman.",
        correctAnswer = "Kakek setiap pagi berjalan santai di taman.",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早上在公园散步。",
        options = listOf(
            "Kakek setiap pagi berjalan santai di taman.",
            "Transit di stasiun berikutnya.",
            "Kita harus menghargai kehidupan kita sendiri.",
            "Tolong jelaskan dengan memberi contoh."
        )
    ),

    Exercise(
        id = "u72_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghargai kehidupan kita sendiri.",
        targetHanzi = "我们 要 珍惜 自己的 生命。",
        targetPinyin = "Wǒmen yào zhēnxī zìjǐde shēngmìng.",
        wordChips = listOf("我们:Wǒmen", "生命。:shēngmìng.", "珍惜:zhēnxī", "要:yào", "自己的:zìjǐde"),
        correctAnswer = "我们,要,珍惜,自己的,生命。",
        illustrationRes = 0,
        audioToSpeak = "我们要珍惜自己的生命。"
    ),

    Exercise(
        id = "u72_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek setiap pagi berjalan santai di taman.",
        targetHanzi = "爷爷 每天 早上 在 公园 散步。",
        targetPinyin = "Yéye měitiān zǎoshang zài gōngyuán sànbù.",
        wordChips = listOf("散步。:sànbù.", "爷爷:Yéye", "每天:měitiān", "早上:zǎoshang", "公园:gōngyuán", "在:zài"),
        correctAnswer = "爷爷,每天,早上,在,公园,散步。",
        audioToSpeak = "爷爷每天早上在公园散步。"
    )
)
