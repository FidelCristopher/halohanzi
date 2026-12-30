package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage7Part1Exercises = listOf(
    Exercise(
        id = "u95_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们大约八点见。",
        targetPinyin = "Wǒmen dàyuē bā diǎn jiàn.",
        targetTranslation = "Kita bertemu kira-kira pukul delapan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("点:diǎn", "我们:Wǒmen", "大约:dàyuē", "见。:jiàn.", "八:bā"),
        correctAnswer = "我们,大约,八,点,见。",
        audioToSpeak = "我们大约八点见。"
    ),
    Exercise(
        id = "u95_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我听了很感动。",
        targetPinyin = "Wǒ tīng le hěn gǎndòng.",
        targetTranslation = "Saya sangat terharu mendengarnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("听:tīng", "我:Wǒ", "很:hěn", "感动。:gǎndòng.", "了:le"),
        correctAnswer = "我,听,了,很,感动。",
        audioToSpeak = "我听了很感动。"
    ),
    Exercise(
        id = "u95_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们大约八点见。",
        targetPinyin = "Wǒmen dàyuē bā diǎn jiàn.",
        targetTranslation = "Kita bertemu kira-kira pukul delapan.",
        sentenceWithBlank = "____ 大约 八 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "见。:jiàn.", "点:diǎn", "大约:dàyuē"),
        correctAnswer = "我们,见。",
        audioToSpeak = "我们大约八点见。"
    ),
    Exercise(
        id = "u95_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我听了很感动。",
        targetPinyin = "Wǒ tīng le hěn gǎndòng.",
        targetTranslation = "Saya sangat terharu mendengarnya.",
        sentenceWithBlank = "____ 听 了 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "感动。:gǎndòng.", "听:tīng", "很:hěn"),
        correctAnswer = "我,感动。",
        audioToSpeak = "我听了很感动。"
    ),
    Exercise(
        id = "u95_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大约",
        targetPinyin = "dàyuē",
        targetTranslation = "Kira-kira / sekitar",
        correctAnswer = "Kira-kira / sekitar",
        audioToSpeak = "大约",
        pictureOptions = listOf(
            PictureOption("u95_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u95_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s7_p1_opt1_1", "Kira-kira / sekitar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u95_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u95_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        targetTranslation = "Terharu / menyentuh",
        correctAnswer = "Terharu / menyentuh",
        audioToSpeak = "感动",
        pictureOptions = listOf(
            PictureOption("u95_s7_p1_opt2_1", "Terharu / menyentuh", "", R.drawable.art_rel_care, true),
            PictureOption("u95_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u95_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u95_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s7_p1_m3_1", "大约", "dàyuē", "Kira-kira / sekitar"),
            MatchPairItem("u95_s7_p1_m3_2", "感动", "gǎndòng", "Terharu / menyentuh")
        )
    ),

    Exercise(
        id = "u95_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kira-kira / sekitar",
        sentenceWithBlank = "大约 (________)",
        targetHanzi = "大约",
        targetPinyin = "dàyuē",
        correctAnswer = "dayue",
        keyboardKeys = listOf("d", "a", "y", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "大约"
    ),

    Exercise(
        id = "u95_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terharu / menyentuh",
        sentenceWithBlank = "感动 (________)",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        correctAnswer = "gandong",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "感动"
    ),

    Exercise(
        id = "u95_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 大约 八 点 见。",
        targetPinyin = "Wǒmen dàyuē bā diǎn jiàn.",
        targetTranslation = "Kita bertemu kira-kira pukul delapan.",
        correctAnswer = "Kita bertemu kira-kira pukul delapan.",
        audioToSpeak = "我们大约八点见。",
        options = listOf(
            "Kita bertemu kira-kira pukul delapan.",
            "Harimau mencari makanan di dalam hutan.",
            "Kita harus memperhatikan kebersihan.",
            "Adik laki-laki berbaring di atas tempat tidur."
        )
    ),

    Exercise(
        id = "u95_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 听 了 很 感动。",
        targetPinyin = "Wǒ tīng le hěn gǎndòng.",
        targetTranslation = "Saya sangat terharu mendengarnya.",
        correctAnswer = "Saya sangat terharu mendengarnya.",
        illustrationRes = 0,
        audioToSpeak = "我听了很感动。",
        options = listOf(
            "Saya sangat terharu mendengarnya.",
            "Meskipun usianya sudah tua, tubuhnya tetap sehat.",
            "Kita bertemu kira-kira pukul delapan.",
            "Jalan kaki kira-kira membutuhkan sepuluh menit."
        )
    ),

    Exercise(
        id = "u95_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bertemu kira-kira pukul delapan.",
        targetHanzi = "我们 大约 八 点 见。",
        targetPinyin = "Wǒmen dàyuē bā diǎn jiàn.",
        wordChips = listOf("点:diǎn", "我们:Wǒmen", "大约:dàyuē", "见。:jiàn.", "八:bā"),
        correctAnswer = "我们,大约,八,点,见。",
        illustrationRes = 0,
        audioToSpeak = "我们大约八点见。"
    ),

    Exercise(
        id = "u95_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat terharu mendengarnya.",
        targetHanzi = "我 听 了 很 感动。",
        targetPinyin = "Wǒ tīng le hěn gǎndòng.",
        wordChips = listOf("听:tīng", "我:Wǒ", "很:hěn", "感动。:gǎndòng.", "了:le"),
        correctAnswer = "我,听,了,很,感动。",
        audioToSpeak = "我听了很感动。"
    )
)

val bab95Stage7Part2Exercises = listOf(
    Exercise(
        id = "u95_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        targetTranslation = "Terharu / menyentuh",
        correctAnswer = "Terharu / menyentuh",
        audioToSpeak = "感动",
        pictureOptions = listOf(
            PictureOption("u95_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s7_p2_opt1_1", "Terharu / menyentuh", "", R.drawable.art_rel_care, true),
            PictureOption("u95_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u95_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u95_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大约",
        targetPinyin = "dàyuē",
        targetTranslation = "Kira-kira / sekitar",
        correctAnswer = "Kira-kira / sekitar",
        audioToSpeak = "大约",
        pictureOptions = listOf(
            PictureOption("u95_s7_p2_q2_pc1_opt2", "Kira-kira / sekitar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u95_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u95_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s7_p2_m2_1", "大约", "dàyuē", "Kira-kira / sekitar"),
            MatchPairItem("u95_s7_p2_m2_2", "感动", "gǎndòng", "Terharu / menyentuh")
        )
    ),

    Exercise(
        id = "u95_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terharu / menyentuh",
        sentenceWithBlank = "感动 (________)",
        targetHanzi = "感动",
        targetPinyin = "gǎndòng",
        correctAnswer = "gandong",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "感动"
    ),

    Exercise(
        id = "u95_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走路 大约 需要 十 分钟。",
        targetPinyin = "Zǒulù dàyuē xūyào shí fēnzhōng.",
        targetTranslation = "Jalan kaki kira-kira membutuhkan sepuluh menit.",
        correctAnswer = "Jalan kaki kira-kira membutuhkan sepuluh menit.",
        audioToSpeak = "走路大约需要十分钟。",
        options = listOf(
            "Jalan kaki kira-kira membutuhkan sepuluh menit.",
            "Kita harus memperhatikan kebersihan.",
            "Adik laki-laki berbaring di atas tempat tidur.",
            "Jangan sekali-kali lupa membawa ponsel!"
        )
    ),

    Exercise(
        id = "u95_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 故事 让 我 感动。",
        targetPinyin = "Zhè ge gùshi ràng wǒ gǎndòng.",
        targetTranslation = "Cerita ini membuat saya terharu.",
        correctAnswer = "Cerita ini membuat saya terharu.",
        illustrationRes = 0,
        audioToSpeak = "这个故事让我感动。",
        options = listOf(
            "Cerita ini membuat saya terharu.",
            "Kita bertemu kira-kira pukul delapan.",
            "Saya sangat terharu mendengarnya.",
            "Jalan kaki kira-kira membutuhkan sepuluh menit."
        )
    ),

    Exercise(
        id = "u95_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan kaki kira-kira membutuhkan sepuluh menit.",
        targetHanzi = "走路 大约 需要 十 分钟。",
        targetPinyin = "Zǒulù dàyuē xūyào shí fēnzhōng.",
        wordChips = listOf("十:shí", "分钟。:fēnzhōng.", "走路:Zǒulù", "大约:dàyuē", "需要:xūyào"),
        correctAnswer = "走路,大约,需要,十,分钟。",
        illustrationRes = 0,
        audioToSpeak = "走路大约需要十分钟。"
    ),

    Exercise(
        id = "u95_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cerita ini membuat saya terharu.",
        targetHanzi = "这 个 故事 让 我 感动。",
        targetPinyin = "Zhè ge gùshi ràng wǒ gǎndòng.",
        wordChips = listOf("让:ràng", "我:wǒ", "个:ge", "感动。:gǎndòng.", "这:Zhè", "故事:gùshi"),
        correctAnswer = "这,个,故事,让,我,感动。",
        audioToSpeak = "这个故事让我感动。"
    )
)
