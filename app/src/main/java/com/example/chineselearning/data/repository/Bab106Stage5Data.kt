package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage5Part1Exercises = listOf(
    Exercise(
        id = "u106_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是纪念日。",
        targetPinyin = "Jīntiān shì jìniànrì.",
        targetTranslation = "Hari ini adalah hari peringatan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "纪念日。:jìniànrì.", "今天:Jīntiān"),
        correctAnswer = "今天,是,纪念日。",
        audioToSpeak = "今天是纪念日。"
    ),
    Exercise(
        id = "u106_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那家酒吧很大。",
        targetPinyin = "Nà jiā jiǔbā hěn dà.",
        targetTranslation = "Bar itu sangat besar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("那:Nà", "酒吧:jiǔbā", "很:hěn", "家:jiā", "大。:dà."),
        correctAnswer = "那,家,酒吧,很,大。",
        audioToSpeak = "那家酒吧很大。"
    ),
    Exercise(
        id = "u106_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是纪念日。",
        targetPinyin = "Jīntiān shì jìniànrì.",
        targetTranslation = "Hari ini adalah hari peringatan.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "纪念日。:jìniànrì.", "是:shì", "那:Nà"),
        correctAnswer = "今天,纪念日。",
        audioToSpeak = "今天是纪念日。"
    ),
    Exercise(
        id = "u106_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那家酒吧很大。",
        targetPinyin = "Nà jiā jiǔbā hěn dà.",
        targetTranslation = "Bar itu sangat besar.",
        sentenceWithBlank = "____ 家 酒吧 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "大。:dà.", "酒吧:jiǔbā", "很:hěn"),
        correctAnswer = "那,大。",
        audioToSpeak = "那家酒吧很大。"
    ),
    Exercise(
        id = "u106_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念日",
        targetPinyin = "jìniànrì",
        targetTranslation = "Hari peringatan",
        correctAnswer = "Hari peringatan",
        audioToSpeak = "纪念日",
        pictureOptions = listOf(
            PictureOption("u106_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s5_p1_opt1_1", "Hari peringatan", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u106_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        targetTranslation = "Bar / kedai minuman",
        correctAnswer = "Bar / kedai minuman",
        audioToSpeak = "酒吧",
        pictureOptions = listOf(
            PictureOption("u106_s5_p1_opt2_1", "Bar / kedai minuman", "", R.drawable.art_food_tea, true),
            PictureOption("u106_s5_p1_opt2_2", "teh", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u106_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p1_m3_1", "纪念日", "jìniànrì", "Hari peringatan"),
            MatchPairItem("u106_s5_p1_m3_2", "酒吧", "jiǔbā", "Bar / kedai minuman")
        )
    ),

    Exercise(
        id = "u106_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari peringatan",
        sentenceWithBlank = "纪念日 (________)",
        targetHanzi = "纪念日",
        targetPinyin = "jìniànrì",
        correctAnswer = "jinianri",
        keyboardKeys = listOf("j", "i", "n", "a", "r", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "纪念日"
    ),

    Exercise(
        id = "u106_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bar / kedai minuman",
        sentenceWithBlank = "酒吧 (________)",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        correctAnswer = "jiuba",
        keyboardKeys = listOf("j", "i", "u", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "酒吧"
    ),

    Exercise(
        id = "u106_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 是 纪念日。",
        targetPinyin = "Jīntiān shì jìniànrì.",
        targetTranslation = "Hari ini adalah hari peringatan.",
        correctAnswer = "Hari ini adalah hari peringatan.",
        audioToSpeak = "今天是纪念日。",
        options = listOf(
            "Hari ini adalah hari peringatan.",
            "Tolong bicaralah dengan nada yang ramah.",
            "Cuaca hari ini sangat bagus.",
            "Di atas meja ada kalender."
        )
    ),

    Exercise(
        id = "u106_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那 家 酒吧 很 大。",
        targetPinyin = "Nà jiā jiǔbā hěn dà.",
        targetTranslation = "Bar itu sangat besar.",
        correctAnswer = "Bar itu sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "那家酒吧很大。",
        options = listOf(
            "Bar itu sangat besar.",
            "Besok adalah hari peringatan ayah dan ibu.",
            "Malam hari kami pergi ke bar mendengarkan musik.",
            "Aku sering kali pergi ke taman."
        )
    ),

    Exercise(
        id = "u106_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini adalah hari peringatan.",
        targetHanzi = "今天 是 纪念日。",
        targetPinyin = "Jīntiān shì jìniànrì.",
        wordChips = listOf("是:shì", "纪念日。:jìniànrì.", "今天:Jīntiān"),
        correctAnswer = "今天,是,纪念日。",
        illustrationRes = 0,
        audioToSpeak = "今天是纪念日。"
    ),

    Exercise(
        id = "u106_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bar itu sangat besar.",
        targetHanzi = "那 家 酒吧 很 大。",
        targetPinyin = "Nà jiā jiǔbā hěn dà.",
        wordChips = listOf("那:Nà", "酒吧:jiǔbā", "很:hěn", "家:jiā", "大。:dà."),
        correctAnswer = "那,家,酒吧,很,大。",
        audioToSpeak = "那家酒吧很大。"
    )
)

val bab106Stage5Part2Exercises = listOf(
    Exercise(
        id = "u106_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        targetTranslation = "Bar / kedai minuman",
        correctAnswer = "Bar / kedai minuman",
        audioToSpeak = "酒吧",
        pictureOptions = listOf(
            PictureOption("u106_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s5_p2_opt1_1", "Bar / kedai minuman", "", R.drawable.art_food_tea, true),
            PictureOption("u106_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u106_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念日",
        targetPinyin = "jìniànrì",
        targetTranslation = "Hari peringatan",
        correctAnswer = "Hari peringatan",
        audioToSpeak = "纪念日",
        pictureOptions = listOf(
            PictureOption("u106_s5_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s5_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s5_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s5_p2_q2_pc1_opt1", "Hari peringatan", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u106_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s5_p2_m2_1", "纪念日", "jìniànrì", "Hari peringatan"),
            MatchPairItem("u106_s5_p2_m2_2", "酒吧", "jiǔbā", "Bar / kedai minuman")
        )
    ),

    Exercise(
        id = "u106_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bar / kedai minuman",
        sentenceWithBlank = "酒吧 (________)",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        correctAnswer = "jiuba",
        keyboardKeys = listOf("j", "i", "u", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "酒吧"
    ),

    Exercise(
        id = "u106_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 是 爸爸 妈妈 的 纪念日。",
        targetPinyin = "Míngtiān shì bàba māma de jìniànrì.",
        targetTranslation = "Besok adalah hari peringatan ayah dan ibu.",
        correctAnswer = "Besok adalah hari peringatan ayah dan ibu.",
        audioToSpeak = "明天是爸爸妈妈的纪念日。",
        options = listOf(
            "Besok adalah hari peringatan ayah dan ibu.",
            "Cuaca hari ini sangat bagus.",
            "Di atas meja ada kalender.",
            "Baru-baru ini aku sangat sibuk, tidak ada waktu."
        )
    ),

    Exercise(
        id = "u106_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 我们 去 酒吧 听 音乐。",
        targetPinyin = "Wǎnshang wǒmen qù jiǔbā tīng yīnyuè.",
        targetTranslation = "Malam hari kami pergi ke bar mendengarkan musik.",
        correctAnswer = "Malam hari kami pergi ke bar mendengarkan musik.",
        illustrationRes = 0,
        audioToSpeak = "晚上我们去酒吧听音乐。",
        options = listOf(
            "Malam hari kami pergi ke bar mendengarkan musik.",
            "Besok adalah hari peringatan ayah dan ibu.",
            "Aku sering kali pergi ke taman.",
            "Hal ini sulit dilupakan."
        )
    ),

    Exercise(
        id = "u106_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok adalah hari peringatan ayah dan ibu.",
        targetHanzi = "明天 是 爸爸 妈妈 的 纪念日。",
        targetPinyin = "Míngtiān shì bàba māma de jìniànrì.",
        wordChips = listOf("纪念日。:jìniànrì.", "明天:Míngtiān", "的:de", "妈妈:māma", "是:shì", "爸爸:bàba"),
        correctAnswer = "明天,是,爸爸,妈妈,的,纪念日。",
        illustrationRes = 0,
        audioToSpeak = "明天是爸爸妈妈的纪念日。"
    ),

    Exercise(
        id = "u106_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari kami pergi ke bar mendengarkan musik.",
        targetHanzi = "晚上 我们 去 酒吧 听 音乐。",
        targetPinyin = "Wǎnshang wǒmen qù jiǔbā tīng yīnyuè.",
        wordChips = listOf("我们:wǒmen", "酒吧:jiǔbā", "听:tīng", "晚上:Wǎnshang", "音乐。:yīnyuè.", "去:qù"),
        correctAnswer = "晚上,我们,去,酒吧,听,音乐。",
        audioToSpeak = "晚上我们去酒吧听音乐。"
    )
)
