package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage1Part1Exercises = listOf(
    Exercise(
        id = "u215_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长途开车切忌疲劳驾驶一定要休息",
        targetPinyin = "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi",
        targetTranslation = "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
        dialogueSpeakerText = "如果身体感到任何不适请立刻告诉老师",
        dialogueSpeakerPinyin = "Rúguǒ shēntǐ gǎndào rènhé búshì qǐng lìkè gàosu lǎoshī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("驾驶:jiàshǐ", "开车:kāichē", "要:yào", "休息:xiūxi", "疲劳:píláo", "一定:yídìng", "长途:Chángtú", "切忌:qièjì"),
        correctAnswer = "长途,开车,切忌,疲劳,驾驶,一定,要,休息",
        audioToSpeak = "长途开车切忌疲劳驾驶一定要休息"
    ),
    Exercise(
        id = "u215_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如果身体感到任何不适请立刻告诉老师",
        targetPinyin = "Rúguǒ shēntǐ gǎndào rènhé búshì qǐng lìkè gàosu lǎoshī",
        targetTranslation = "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
        dialogueSpeakerText = "长途开车切忌疲劳驾驶一定要休息",
        dialogueSpeakerPinyin = "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:lǎoshī", "不适:búshì", "立刻:lìkè", "请:qǐng", "如果:Rúguǒ", "感到:gǎndào", "身体:shēntǐ", "告诉:gàosu", "任何:rènhé"),
        correctAnswer = "如果,身体,感到,任何,不适,请,立刻,告诉,老师",
        audioToSpeak = "如果身体感到任何不适请立刻告诉老师"
    ),
    Exercise(
        id = "u215_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长途开车切忌疲劳驾驶一定要休息",
        targetPinyin = "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi",
        targetTranslation = "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
        sentenceWithBlank = "____ 开车 切忌 疲劳 驾驶 一定 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长途:Chángtú", "休息:xiūxi", "驾驶:jiàshǐ", "开车:kāichē"),
        correctAnswer = "长途,休息",
        audioToSpeak = "长途开车切忌疲劳驾驶一定要休息"
    ),
    Exercise(
        id = "u215_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如果身体感到任何不适请立刻告诉老师",
        targetPinyin = "Rúguǒ shēntǐ gǎndào rènhé búshì qǐng lìkè gàosu lǎoshī",
        targetTranslation = "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
        sentenceWithBlank = "____ 身体 感到 任何 不适 请 立刻 告诉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如果:Rúguǒ", "老师:lǎoshī", "不适:búshì", "立刻:lìkè"),
        correctAnswer = "如果,老师",
        audioToSpeak = "如果身体感到任何不适请立刻告诉老师"
    ),
    Exercise(
        id = "u215_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疲劳",
        targetPinyin = "píláo",
        targetTranslation = "lelah / keletihan",
        correctAnswer = "lelah / keletihan",
        audioToSpeak = "疲劳",
        pictureOptions = listOf(
            PictureOption("u215_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s1_p1_opt1_1", "lelah / keletihan", "", R.drawable.art_med_headache, true),
            PictureOption("u215_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u215_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不适",
        targetPinyin = "búshì",
        targetTranslation = "tidak nyaman (badan)",
        correctAnswer = "tidak nyaman (badan)",
        audioToSpeak = "不适",
        pictureOptions = listOf(
            PictureOption("u215_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u215_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u215_s1_p1_opt2_1", "tidak nyaman (badan)", "", R.drawable.art_med_headache, true),
            PictureOption("u215_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u215_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忍受",
        targetPinyin = "rěnshòu",
        targetTranslation = "menahan / menanggung",
        correctAnswer = "menahan / menanggung",
        audioToSpeak = "忍受",
        pictureOptions = listOf(
            PictureOption("u215_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u215_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u215_s1_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u215_s1_p1_q3_pc1_opt1", "menahan / menanggung", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u215_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s1_p1_m3_1", "疲劳", "píláo", "lelah / keletihan"),
            MatchPairItem("u215_s1_p1_m3_2", "不适", "búshì", "tidak nyaman (badan)"),
            MatchPairItem("u215_s1_p1_m3_3", "忍受", "rěnshòu", "menahan / menanggung")
        )
    ),

    Exercise(
        id = "u215_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lelah / keletihan",
        sentenceWithBlank = "疲劳 (________)",
        targetHanzi = "疲劳",
        targetPinyin = "píláo",
        correctAnswer = "pilao",
        keyboardKeys = listOf("p", "i", "l", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "疲劳"
    ),

    Exercise(
        id = "u215_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak nyaman (badan)",
        sentenceWithBlank = "不适 (________)",
        targetHanzi = "不适",
        targetPinyin = "búshì",
        correctAnswer = "bushi",
        keyboardKeys = listOf("b", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "不适"
    ),

    Exercise(
        id = "u215_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长途 开车 切忌 疲劳 驾驶 一定 要 休息",
        targetPinyin = "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi",
        targetTranslation = "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
        correctAnswer = "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
        audioToSpeak = "长途开车切忌疲劳驾驶一定要休息",
        options = listOf(
            "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
            "Kakek nenek seumur hidup sangat rajin dan hemat.",
            "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
            "Kursi kayu solid ini buatannya sangat kokoh dan awet."
        )
    ),

    Exercise(
        id = "u215_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 身体 感到 任何 不适 请 立刻 告诉 老师",
        targetPinyin = "Rúguǒ shēntǐ gǎndào rènhé búshì qǐng lìkè gàosu lǎoshī",
        targetTranslation = "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
        correctAnswer = "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
        illustrationRes = 0,
        audioToSpeak = "如果身体感到任何不适请立刻告诉老师",
        options = listOf(
            "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
            "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni."
        )
    ),

    Exercise(
        id = "u215_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat.",
        targetHanzi = "长途 开车 切忌 疲劳 驾驶 一定 要 休息",
        targetPinyin = "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi",
        wordChips = listOf("驾驶:jiàshǐ", "开车:kāichē", "要:yào", "休息:xiūxi", "疲劳:píláo", "一定:yídìng", "长途:Chángtú", "切忌:qièjì"),
        correctAnswer = "长途,开车,切忌,疲劳,驾驶,一定,要,休息",
        illustrationRes = 0,
        audioToSpeak = "长途开车切忌疲劳驾驶一定要休息"
    ),

    Exercise(
        id = "u215_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika badan merasa tidak nyaman harap segera beri tahu guru.",
        targetHanzi = "如果 身体 感到 任何 不适 请 立刻 告诉 老师",
        targetPinyin = "Rúguǒ shēntǐ gǎndào rènhé búshì qǐng lìkè gàosu lǎoshī",
        wordChips = listOf("老师:lǎoshī", "不适:búshì", "立刻:lìkè", "请:qǐng", "如果:Rúguǒ", "感到:gǎndào", "身体:shēntǐ", "告诉:gàosu", "任何:rènhé"),
        correctAnswer = "如果,身体,感到,任何,不适,请,立刻,告诉,老师",
        audioToSpeak = "如果身体感到任何不适请立刻告诉老师"
    )
)

val bab215Stage1Part2Exercises = listOf(
    Exercise(
        id = "u215_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不适",
        targetPinyin = "búshì",
        targetTranslation = "tidak nyaman (badan)",
        correctAnswer = "tidak nyaman (badan)",
        audioToSpeak = "不适",
        pictureOptions = listOf(
            PictureOption("u215_s1_p2_opt1_1", "tidak nyaman (badan)", "", R.drawable.art_med_headache, true),
            PictureOption("u215_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u215_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忍受",
        targetPinyin = "rěnshòu",
        targetTranslation = "menahan / menanggung",
        correctAnswer = "menahan / menanggung",
        audioToSpeak = "忍受",
        pictureOptions = listOf(
            PictureOption("u215_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u215_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u215_s1_p2_opt2_1", "menahan / menanggung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u215_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u215_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疲劳",
        targetPinyin = "píláo",
        targetTranslation = "lelah / keletihan",
        correctAnswer = "lelah / keletihan",
        audioToSpeak = "疲劳",
        pictureOptions = listOf(
            PictureOption("u215_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s1_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s1_p2_q3_pc1_opt4", "lelah / keletihan", "", R.drawable.art_med_headache, true),
            PictureOption("u215_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u215_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s1_p2_m3_1", "疲劳", "píláo", "lelah / keletihan"),
            MatchPairItem("u215_s1_p2_m3_2", "不适", "búshì", "tidak nyaman (badan)"),
            MatchPairItem("u215_s1_p2_m3_3", "忍受", "rěnshòu", "menahan / menanggung")
        )
    ),

    Exercise(
        id = "u215_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak nyaman (badan)",
        sentenceWithBlank = "不适 (________)",
        targetHanzi = "不适",
        targetPinyin = "búshì",
        correctAnswer = "bushi",
        keyboardKeys = listOf("b", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "不适"
    ),

    Exercise(
        id = "u215_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan / menanggung",
        sentenceWithBlank = "忍受 (________)",
        targetHanzi = "忍受",
        targetPinyin = "rěnshòu",
        correctAnswer = "renshou",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "o", "u", "a", "i", "g", "t", "l"),
        audioToSpeak = "忍受"
    ),

    Exercise(
        id = "u215_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏夜 屋里 太 闷热 真是 让人 难以 忍受",
        targetPinyin = "Xiàyè wūlǐ tài mēnrè zhēnshì ràngrén nányǐ rěnshòu",
        targetTranslation = "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan.",
        correctAnswer = "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan.",
        audioToSpeak = "夏夜屋里太闷热真是让人难以忍受",
        options = listOf(
            "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan.",
            "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
            "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
            "Rutin berenang membuat tubuhnya semakin kuat."
        )
    ),

    Exercise(
        id = "u215_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做 眼保健操 可以 有效 缓解 视觉 疲劳",
        targetPinyin = "Zuò yǎnbǎojiàncāo kěyǐ yǒuxiào huǎnjiě shìjué píláo",
        targetTranslation = "Senam mata efektif meredakan kelelahan mata.",
        correctAnswer = "Senam mata efektif meredakan kelelahan mata.",
        illustrationRes = 0,
        audioToSpeak = "做眼保健操可以有效缓解视觉疲劳",
        options = listOf(
            "Senam mata efektif meredakan kelelahan mata.",
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai."
        )
    ),

    Exercise(
        id = "u215_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan.",
        targetHanzi = "夏夜 屋里 太 闷热 真是 让人 难以 忍受",
        targetPinyin = "Xiàyè wūlǐ tài mēnrè zhēnshì ràngrén nányǐ rěnshòu",
        wordChips = listOf("真是:zhēnshì", "难以:nányǐ", "闷热:mēnrè", "太:tài", "夏夜:Xiàyè", "让人:ràngrén", "忍受:rěnshòu", "屋里:wūlǐ"),
        correctAnswer = "夏夜,屋里,太,闷热,真是,让人,难以,忍受",
        illustrationRes = 0,
        audioToSpeak = "夏夜屋里太闷热真是让人难以忍受"
    ),

    Exercise(
        id = "u215_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senam mata efektif meredakan kelelahan mata.",
        targetHanzi = "做 眼保健操 可以 有效 缓解 视觉 疲劳",
        targetPinyin = "Zuò yǎnbǎojiàncāo kěyǐ yǒuxiào huǎnjiě shìjué píláo",
        wordChips = listOf("可以:kěyǐ", "缓解:huǎnjiě", "疲劳:píláo", "视觉:shìjué", "做:Zuò", "眼保健操:yǎnbǎojiàncāo", "有效:yǒuxiào"),
        correctAnswer = "做,眼保健操,可以,有效,缓解,视觉,疲劳",
        audioToSpeak = "做眼保健操可以有效缓解视觉疲劳"
    )
)
