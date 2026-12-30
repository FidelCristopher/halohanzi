package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage2Part1Exercises = listOf(
    Exercise(
        id = "u104_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天也许会下雨。",
        targetPinyin = "Míngtiān yěxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("也许:yěxǔ", "明天:Míngtiān", "会:huì", "下雨。:xiàyǔ."),
        correctAnswer = "明天,也许,会,下雨。",
        audioToSpeak = "明天也许会下雨。"
    ),
    Exercise(
        id = "u104_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我差点儿迟到了！",
        targetPinyin = "Wǒ chàdiǎnr chídào le!",
        targetTranslation = "Aku hampir saja terlambat!",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("迟到:chídào", "我:Wǒ", "差点儿:chàdiǎnr", "了！:le!"),
        correctAnswer = "我,差点儿,迟到,了！",
        audioToSpeak = "我差点儿迟到了！"
    ),
    Exercise(
        id = "u104_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天也许会下雨。",
        targetPinyin = "Míngtiān yěxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        sentenceWithBlank = "____ 也许 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "下雨。:xiàyǔ.", "也许:yěxǔ", "会:huì"),
        correctAnswer = "明天,下雨。",
        audioToSpeak = "明天也许会下雨。"
    ),
    Exercise(
        id = "u104_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我差点儿迟到了！",
        targetPinyin = "Wǒ chàdiǎnr chídào le!",
        targetTranslation = "Aku hampir saja terlambat!",
        sentenceWithBlank = "____ 差点儿 迟到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了！:le!", "迟到:chídào", "差点儿:chàdiǎnr"),
        correctAnswer = "我,了！",
        audioToSpeak = "我差点儿迟到了！"
    ),
    Exercise(
        id = "u104_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "也许",
        targetPinyin = "yěxǔ",
        targetTranslation = "Mungkin / barangkali",
        correctAnswer = "Mungkin / barangkali",
        audioToSpeak = "也许",
        pictureOptions = listOf(
            PictureOption("u104_s2_p1_opt1_1", "Mungkin / barangkali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u104_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u104_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u104_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        targetTranslation = "Khawatirnya / barangkali",
        correctAnswer = "Khawatirnya / barangkali",
        audioToSpeak = "恐怕",
        pictureOptions = listOf(
            PictureOption("u104_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u104_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u104_s2_p1_opt2_1", "Khawatirnya / barangkali", "", R.drawable.art_emotion_worry, true),
            PictureOption("u104_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u104_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差点儿",
        targetPinyin = "chàdiǎnr",
        targetTranslation = "Hampir saja",
        correctAnswer = "Hampir saja",
        audioToSpeak = "差点儿",
        pictureOptions = listOf(
            PictureOption("u104_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u104_s2_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u104_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s2_p1_q3_pc1_opt2", "Hampir saja", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u104_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p1_m3_1", "也许", "yěxǔ", "Mungkin / barangkali"),
            MatchPairItem("u104_s2_p1_m3_2", "恐怕", "kǒngpà", "Khawatirnya / barangkali"),
            MatchPairItem("u104_s2_p1_m3_3", "差点儿", "chàdiǎnr", "Hampir saja")
        )
    ),

    Exercise(
        id = "u104_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mungkin / barangkali",
        sentenceWithBlank = "也许 (________)",
        targetHanzi = "也许",
        targetPinyin = "yěxǔ",
        correctAnswer = "yexu",
        keyboardKeys = listOf("y", "e", "x", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "也许"
    ),

    Exercise(
        id = "u104_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Khawatirnya / barangkali",
        sentenceWithBlank = "恐怕 (________)",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        correctAnswer = "kongpa",
        keyboardKeys = listOf("k", "o", "n", "g", "p", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "恐怕"
    ),

    Exercise(
        id = "u104_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 也许 会 下雨。",
        targetPinyin = "Míngtiān yěxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        correctAnswer = "Besok mungkin akan turun hujan.",
        audioToSpeak = "明天也许会下雨。",
        options = listOf(
            "Besok mungkin akan turun hujan.",
            "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Hanya tersisa lima menit lagi."
        )
    ),

    Exercise(
        id = "u104_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 差点儿 迟到 了！",
        targetPinyin = "Wǒ chàdiǎnr chídào le!",
        targetTranslation = "Aku hampir saja terlambat!",
        correctAnswer = "Aku hampir saja terlambat!",
        illustrationRes = 0,
        audioToSpeak = "我差点儿迟到了！",
        options = listOf(
            "Aku hampir saja terlambat!",
            "Jangan hanya bicara, harus dikerjakan.",
            "Aku baru belajar selama dua bulan saja.",
            "Jangan hanya bermain, harus belajar juga."
        )
    ),

    Exercise(
        id = "u104_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok mungkin akan turun hujan.",
        targetHanzi = "明天 也许 会 下雨。",
        targetPinyin = "Míngtiān yěxǔ huì xiàyǔ.",
        wordChips = listOf("也许:yěxǔ", "明天:Míngtiān", "会:huì", "下雨。:xiàyǔ."),
        correctAnswer = "明天,也许,会,下雨。",
        illustrationRes = 0,
        audioToSpeak = "明天也许会下雨。"
    ),

    Exercise(
        id = "u104_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku hampir saja terlambat!",
        targetHanzi = "我 差点儿 迟到 了！",
        targetPinyin = "Wǒ chàdiǎnr chídào le!",
        wordChips = listOf("迟到:chídào", "我:Wǒ", "差点儿:chàdiǎnr", "了！:le!"),
        correctAnswer = "我,差点儿,迟到,了！",
        audioToSpeak = "我差点儿迟到了！"
    )
)

val bab104Stage2Part2Exercises = listOf(
    Exercise(
        id = "u104_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        targetTranslation = "Khawatirnya / barangkali",
        correctAnswer = "Khawatirnya / barangkali",
        audioToSpeak = "恐怕",
        pictureOptions = listOf(
            PictureOption("u104_s2_p2_opt1_1", "Khawatirnya / barangkali", "", R.drawable.art_emotion_worry, true),
            PictureOption("u104_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u104_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u104_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差点儿",
        targetPinyin = "chàdiǎnr",
        targetTranslation = "Hampir saja",
        correctAnswer = "Hampir saja",
        audioToSpeak = "差点儿",
        pictureOptions = listOf(
            PictureOption("u104_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u104_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s2_p2_opt2_1", "Hampir saja", "", R.drawable.art_time_clock, true),
            PictureOption("u104_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u104_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "也许",
        targetPinyin = "yěxǔ",
        targetTranslation = "Mungkin / barangkali",
        correctAnswer = "Mungkin / barangkali",
        audioToSpeak = "也许",
        pictureOptions = listOf(
            PictureOption("u104_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s2_p2_q3_pc1_opt2", "Mungkin / barangkali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u104_s2_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u104_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p2_m3_1", "也许", "yěxǔ", "Mungkin / barangkali"),
            MatchPairItem("u104_s2_p2_m3_2", "恐怕", "kǒngpà", "Khawatirnya / barangkali"),
            MatchPairItem("u104_s2_p2_m3_3", "差点儿", "chàdiǎnr", "Hampir saja")
        )
    ),

    Exercise(
        id = "u104_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Khawatirnya / barangkali",
        sentenceWithBlank = "恐怕 (________)",
        targetHanzi = "恐怕",
        targetPinyin = "kǒngpà",
        correctAnswer = "kongpa",
        keyboardKeys = listOf("k", "o", "n", "g", "p", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "恐怕"
    ),

    Exercise(
        id = "u104_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hampir saja",
        sentenceWithBlank = "差点儿 (________)",
        targetHanzi = "差点儿",
        targetPinyin = "chàdiǎnr",
        correctAnswer = "chadianr",
        keyboardKeys = listOf("c", "h", "a", "d", "i", "n", "r", "e", "o", "u", "g", "s"),
        audioToSpeak = "差点儿"
    ),

    Exercise(
        id = "u104_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太晚了， 恐怕 买不到 票 了。",
        targetPinyin = "Tàiwǎnle, kǒngpà mǎibúdào piào le.",
        targetTranslation = "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
        correctAnswer = "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
        audioToSpeak = "太晚了，恐怕买不到票了。",
        options = listOf(
            "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Hanya tersisa lima menit lagi.",
            "Jangan hanya bicara, harus dikerjakan."
        )
    ),

    Exercise(
        id = "u104_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "路 很 滑， 我 差点儿 摔倒。",
        targetPinyin = "Lù hěn huá, wǒ chàdiǎnr shuāidǎo.",
        targetTranslation = "Jalan sangat licin, aku hampir saja terjatuh.",
        correctAnswer = "Jalan sangat licin, aku hampir saja terjatuh.",
        illustrationRes = 0,
        audioToSpeak = "路很滑，我差点儿摔倒。",
        options = listOf(
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Aku baru belajar selama dua bulan saja.",
            "Jangan hanya bermain, harus belajar juga.",
            "Aku sangat berterima kasih padamu."
        )
    ),

    Exercise(
        id = "u104_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
        targetHanzi = "太晚了， 恐怕 买不到 票 了。",
        targetPinyin = "Tàiwǎnle, kǒngpà mǎibúdào piào le.",
        wordChips = listOf("太晚了，:Tàiwǎnle,", "恐怕:kǒngpà", "买不到:mǎibúdào", "票:piào", "了。:le."),
        correctAnswer = "太晚了，,恐怕,买不到,票,了。",
        illustrationRes = 0,
        audioToSpeak = "太晚了，恐怕买不到票了。"
    ),

    Exercise(
        id = "u104_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan sangat licin, aku hampir saja terjatuh.",
        targetHanzi = "路 很 滑， 我 差点儿 摔倒。",
        targetPinyin = "Lù hěn huá, wǒ chàdiǎnr shuāidǎo.",
        wordChips = listOf("差点儿:chàdiǎnr", "滑，:huá,", "很:hěn", "摔倒。:shuāidǎo.", "我:wǒ", "路:Lù"),
        correctAnswer = "路,很,滑，,我,差点儿,摔倒。",
        audioToSpeak = "路很滑，我差点儿摔倒。"
    )
)
