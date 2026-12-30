package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage7Part1Exercises = listOf(
    Exercise(
        id = "u82_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚安，明天见！",
        targetPinyin = "Wǎn’ān, míngtiān jiàn!",
        targetTranslation = "Selamat malam, sampai jumpa besok!",
        dialogueSpeakerText = "再见！一路顺风。",
        dialogueSpeakerPinyin = "Zàijiàn! Yílù shùnfēng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("见！:jiàn!", "晚安，:Wǎn’ān,", "明天:míngtiān"),
        correctAnswer = "晚安，,明天,见！",
        audioToSpeak = "晚安，明天见！"
    ),
    Exercise(
        id = "u82_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我中午吃了快餐。",
        targetPinyin = "Wǒ zhōngwǔ chīle kuàicān.",
        targetTranslation = "Siang ini saya makan makanan cepat saji.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中午:zhōngwǔ", "吃了:chīle", "快餐。:kuàicān.", "我:Wǒ"),
        correctAnswer = "我,中午,吃了,快餐。",
        audioToSpeak = "我中午吃了快餐。"
    ),
    Exercise(
        id = "u82_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚安，明天见！",
        targetPinyin = "Wǎn’ān, míngtiān jiàn!",
        targetTranslation = "Selamat malam, sampai jumpa besok!",
        sentenceWithBlank = "____ 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚安，:Wǎn’ān,", "见！:jiàn!", "明天:míngtiān", "中午:zhōngwǔ"),
        correctAnswer = "晚安，,见！",
        audioToSpeak = "晚安，明天见！"
    ),
    Exercise(
        id = "u82_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我中午吃了快餐。",
        targetPinyin = "Wǒ zhōngwǔ chīle kuàicān.",
        targetTranslation = "Siang ini saya makan makanan cepat saji.",
        sentenceWithBlank = "____ 中午 吃了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "快餐。:kuàicān.", "中午:zhōngwǔ", "吃了:chīle"),
        correctAnswer = "我,快餐。",
        audioToSpeak = "我中午吃了快餐。"
    ),
    Exercise(
        id = "u82_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快餐",
        targetPinyin = "kuàicān",
        targetTranslation = "Makanan cepat saji",
        correctAnswer = "Makanan cepat saji",
        audioToSpeak = "快餐",
        pictureOptions = listOf(
            PictureOption("u82_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s7_p1_opt1_1", "Makanan cepat saji", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u82_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        targetTranslation = "Selamat malam",
        correctAnswer = "Selamat malam",
        audioToSpeak = "晚安",
        pictureOptions = listOf(
            PictureOption("u82_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u82_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u82_s7_p1_opt2_1", "Selamat malam", "", R.drawable.art_time_clock, true),
            PictureOption("u82_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u82_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s7_p1_m3_1", "快餐", "kuàicān", "Makanan cepat saji"),
            MatchPairItem("u82_s7_p1_m3_2", "晚安", "wǎn’ān", "Selamat malam")
        )
    ),

    Exercise(
        id = "u82_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan cepat saji",
        sentenceWithBlank = "快餐 (________)",
        targetHanzi = "快餐",
        targetPinyin = "kuàicān",
        correctAnswer = "kuaican",
        keyboardKeys = listOf("k", "u", "a", "i", "c", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "快餐"
    ),

    Exercise(
        id = "u82_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selamat malam",
        sentenceWithBlank = "晚安 (________)",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        correctAnswer = "wanan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "晚安"
    ),

    Exercise(
        id = "u82_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚安， 明天 见！",
        targetPinyin = "Wǎn’ān, míngtiān jiàn!",
        targetTranslation = "Selamat malam, sampai jumpa besok!",
        correctAnswer = "Selamat malam, sampai jumpa besok!",
        audioToSpeak = "晚安，明天见！",
        options = listOf(
            "Selamat malam, sampai jumpa besok!",
            "Kecepatan larinya lebih cepat daripada saya.",
            "Apakah di sini boleh parkir?",
            "Di depan ada sebuah area parkir."
        )
    ),

    Exercise(
        id = "u82_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 中午 吃了 快餐。",
        targetPinyin = "Wǒ zhōngwǔ chīle kuàicān.",
        targetTranslation = "Siang ini saya makan makanan cepat saji.",
        correctAnswer = "Siang ini saya makan makanan cepat saji.",
        illustrationRes = 0,
        audioToSpeak = "我中午吃了快餐。",
        options = listOf(
            "Siang ini saya makan makanan cepat saji.",
            "Di depan lampu merah, cepat berhenti.",
            "Selamat malam, sampai jumpa besok!",
            "Mengurangi makan cepat saji lebih baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u82_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat malam, sampai jumpa besok!",
        targetHanzi = "晚安， 明天 见！",
        targetPinyin = "Wǎn’ān, míngtiān jiàn!",
        wordChips = listOf("见！:jiàn!", "晚安，:Wǎn’ān,", "明天:míngtiān"),
        correctAnswer = "晚安，,明天,见！",
        illustrationRes = 0,
        audioToSpeak = "晚安，明天见！"
    ),

    Exercise(
        id = "u82_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siang ini saya makan makanan cepat saji.",
        targetHanzi = "我 中午 吃了 快餐。",
        targetPinyin = "Wǒ zhōngwǔ chīle kuàicān.",
        wordChips = listOf("中午:zhōngwǔ", "吃了:chīle", "快餐。:kuàicān.", "我:Wǒ"),
        correctAnswer = "我,中午,吃了,快餐。",
        audioToSpeak = "我中午吃了快餐。"
    )
)

val bab82Stage7Part2Exercises = listOf(
    Exercise(
        id = "u82_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        targetTranslation = "Selamat malam",
        correctAnswer = "Selamat malam",
        audioToSpeak = "晚安",
        pictureOptions = listOf(
            PictureOption("u82_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u82_s7_p2_opt1_1", "Selamat malam", "", R.drawable.art_time_clock, true),
            PictureOption("u82_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u82_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u82_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快餐",
        targetPinyin = "kuàicān",
        targetTranslation = "Makanan cepat saji",
        correctAnswer = "Makanan cepat saji",
        audioToSpeak = "快餐",
        pictureOptions = listOf(
            PictureOption("u82_s7_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u82_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u82_s7_p2_q2_pc1_opt3", "Makanan cepat saji", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u82_s7_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u82_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s7_p2_m2_1", "快餐", "kuàicān", "Makanan cepat saji"),
            MatchPairItem("u82_s7_p2_m2_2", "晚安", "wǎn’ān", "Selamat malam")
        )
    ),

    Exercise(
        id = "u82_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selamat malam",
        sentenceWithBlank = "晚安 (________)",
        targetHanzi = "晚安",
        targetPinyin = "wǎn’ān",
        correctAnswer = "wanan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "晚安"
    ),

    Exercise(
        id = "u82_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "少吃 快餐 对 身体 更 好。",
        targetPinyin = "Shǎochī kuàicān duì shēntǐ gèng hǎo.",
        targetTranslation = "Mengurangi makan cepat saji lebih baik untuk tubuh.",
        correctAnswer = "Mengurangi makan cepat saji lebih baik untuk tubuh.",
        audioToSpeak = "少吃快餐对身体更好。",
        options = listOf(
            "Mengurangi makan cepat saji lebih baik untuk tubuh.",
            "Apakah di sini boleh parkir?",
            "Di depan ada sebuah area parkir.",
            "Saat akhir pekan, tempat parkir di mal sangat sulit dicari."
        )
    ),

    Exercise(
        id = "u82_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 不早了， 祝 你 晚安。",
        targetPinyin = "Shíjiān bùzǎole, zhù nǐ wǎn’ān.",
        targetTranslation = "Hari sudah larut, selamat malam.",
        correctAnswer = "Hari sudah larut, selamat malam.",
        illustrationRes = 0,
        audioToSpeak = "时间不早了，祝你晚安。",
        options = listOf(
            "Hari sudah larut, selamat malam.",
            "Selamat malam, sampai jumpa besok!",
            "Siang ini saya makan makanan cepat saji.",
            "Mengurangi makan cepat saji lebih baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u82_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengurangi makan cepat saji lebih baik untuk tubuh.",
        targetHanzi = "少吃 快餐 对 身体 更 好。",
        targetPinyin = "Shǎochī kuàicān duì shēntǐ gèng hǎo.",
        wordChips = listOf("快餐:kuàicān", "更:gèng", "身体:shēntǐ", "少吃:Shǎochī", "对:duì", "好。:hǎo."),
        correctAnswer = "少吃,快餐,对,身体,更,好。",
        illustrationRes = 0,
        audioToSpeak = "少吃快餐对身体更好。"
    ),

    Exercise(
        id = "u82_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari sudah larut, selamat malam.",
        targetHanzi = "时间 不早了， 祝 你 晚安。",
        targetPinyin = "Shíjiān bùzǎole, zhù nǐ wǎn’ān.",
        wordChips = listOf("晚安。:wǎn’ān.", "你:nǐ", "时间:Shíjiān", "祝:zhù", "不早了，:bùzǎole,"),
        correctAnswer = "时间,不早了，,祝,你,晚安。",
        audioToSpeak = "时间不早了，祝你晚安。"
    )
)
