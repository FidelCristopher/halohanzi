package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage2Part1Exercises = listOf(
    Exercise(
        id = "u108_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那个梦很可怕。",
        targetPinyin = "Nà ge mèng hěn kěpà.",
        targetTranslation = "Mimpi itu sangat menakutkan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "梦:mèng", "那:Nà", "个:ge", "可怕。:kěpà."),
        correctAnswer = "那,个,梦,很,可怕。",
        audioToSpeak = "那个梦很可怕。"
    ),
    Exercise(
        id = "u108_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真遗憾，我没去。",
        targetPinyin = "Zhēn yíhàn, wǒ méi qù.",
        targetTranslation = "Sungguh disayangkan, aku tidak pergi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("没:méi", "真:Zhēn", "我:wǒ", "去。:qù.", "遗憾，:yíhàn,"),
        correctAnswer = "真,遗憾，,我,没,去。",
        audioToSpeak = "真遗憾，我没去。"
    ),
    Exercise(
        id = "u108_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那个梦很可怕。",
        targetPinyin = "Nà ge mèng hěn kěpà.",
        targetTranslation = "Mimpi itu sangat menakutkan.",
        sentenceWithBlank = "____ 个 梦 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "可怕。:kěpà.", "很:hěn", "梦:mèng"),
        correctAnswer = "那,可怕。",
        audioToSpeak = "那个梦很可怕。"
    ),
    Exercise(
        id = "u108_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真遗憾，我没去。",
        targetPinyin = "Zhēn yíhàn, wǒ méi qù.",
        targetTranslation = "Sungguh disayangkan, aku tidak pergi.",
        sentenceWithBlank = "____ 遗憾， 我 没 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真:Zhēn", "去。:qù.", "没:méi", "我:wǒ"),
        correctAnswer = "真,去。",
        audioToSpeak = "真遗憾，我没去。"
    ),
    Exercise(
        id = "u108_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛苦",
        targetPinyin = "tòngkǔ",
        targetTranslation = "Menderita / menyakitkan",
        correctAnswer = "Menderita / menyakitkan",
        audioToSpeak = "痛苦",
        pictureOptions = listOf(
            PictureOption("u108_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u108_s2_p1_opt1_1", "Menderita / menyakitkan", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u108_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        targetTranslation = "Mengerikan / menakutkan",
        correctAnswer = "Mengerikan / menakutkan",
        audioToSpeak = "可怕",
        pictureOptions = listOf(
            PictureOption("u108_s2_p1_opt2_1", "Mengerikan / menakutkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u108_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u108_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u108_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗憾",
        targetPinyin = "yíhàn",
        targetTranslation = "Penyesalan / disayangkan",
        correctAnswer = "Penyesalan / disayangkan",
        audioToSpeak = "遗憾",
        pictureOptions = listOf(
            PictureOption("u108_s2_p1_q3_pc1_opt3", "Penyesalan / disayangkan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u108_s2_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u108_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u108_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u108_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p1_m3_1", "痛苦", "tòngkǔ", "Menderita / menyakitkan"),
            MatchPairItem("u108_s2_p1_m3_2", "可怕", "kěpà", "Mengerikan / menakutkan"),
            MatchPairItem("u108_s2_p1_m3_3", "遗憾", "yíhàn", "Penyesalan / disayangkan")
        )
    ),

    Exercise(
        id = "u108_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menderita / menyakitkan",
        sentenceWithBlank = "痛苦 (________)",
        targetHanzi = "痛苦",
        targetPinyin = "tòngkǔ",
        correctAnswer = "tongku",
        keyboardKeys = listOf("t", "o", "n", "g", "k", "u", "a", "e", "i", "h", "s", "l"),
        audioToSpeak = "痛苦"
    ),

    Exercise(
        id = "u108_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengerikan / menakutkan",
        sentenceWithBlank = "可怕 (________)",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        correctAnswer = "kepa",
        keyboardKeys = listOf("k", "e", "p", "a", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "可怕"
    ),

    Exercise(
        id = "u108_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 个 梦 很 可怕。",
        targetPinyin = "Nà ge mèng hěn kěpà.",
        targetTranslation = "Mimpi itu sangat menakutkan.",
        correctAnswer = "Mimpi itu sangat menakutkan.",
        audioToSpeak = "那个梦很可怕。",
        options = listOf(
            "Mimpi itu sangat menakutkan.",
            "Saat sakit, tubuh terasa sangat menderita.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Ponselku hilang."
        )
    ),

    Exercise(
        id = "u108_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真 遗憾， 我 没 去。",
        targetPinyin = "Zhēn yíhàn, wǒ méi qù.",
        targetTranslation = "Sungguh disayangkan, aku tidak pergi.",
        correctAnswer = "Sungguh disayangkan, aku tidak pergi.",
        illustrationRes = 0,
        audioToSpeak = "真遗憾，我没去。",
        options = listOf(
            "Sungguh disayangkan, aku tidak pergi.",
            "Awan perlahan menghilang.",
            "Hujan deras kali ini menyebabkan banyak kerugian.",
            "Jika kehilangan paspor, harus segera dicari."
        )
    ),

    Exercise(
        id = "u108_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mimpi itu sangat menakutkan.",
        targetHanzi = "那 个 梦 很 可怕。",
        targetPinyin = "Nà ge mèng hěn kěpà.",
        wordChips = listOf("很:hěn", "梦:mèng", "那:Nà", "个:ge", "可怕。:kěpà."),
        correctAnswer = "那,个,梦,很,可怕。",
        illustrationRes = 0,
        audioToSpeak = "那个梦很可怕。"
    ),

    Exercise(
        id = "u108_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sungguh disayangkan, aku tidak pergi.",
        targetHanzi = "真 遗憾， 我 没 去。",
        targetPinyin = "Zhēn yíhàn, wǒ méi qù.",
        wordChips = listOf("没:méi", "真:Zhēn", "我:wǒ", "去。:qù.", "遗憾，:yíhàn,"),
        correctAnswer = "真,遗憾，,我,没,去。",
        audioToSpeak = "真遗憾，我没去。"
    )
)

val bab108Stage2Part2Exercises = listOf(
    Exercise(
        id = "u108_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        targetTranslation = "Mengerikan / menakutkan",
        correctAnswer = "Mengerikan / menakutkan",
        audioToSpeak = "可怕",
        pictureOptions = listOf(
            PictureOption("u108_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s2_p2_opt1_1", "Mengerikan / menakutkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u108_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u108_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗憾",
        targetPinyin = "yíhàn",
        targetTranslation = "Penyesalan / disayangkan",
        correctAnswer = "Penyesalan / disayangkan",
        audioToSpeak = "遗憾",
        pictureOptions = listOf(
            PictureOption("u108_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u108_s2_p2_opt2_1", "Penyesalan / disayangkan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u108_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u108_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u108_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痛苦",
        targetPinyin = "tòngkǔ",
        targetTranslation = "Menderita / menyakitkan",
        correctAnswer = "Menderita / menyakitkan",
        audioToSpeak = "痛苦",
        pictureOptions = listOf(
            PictureOption("u108_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s2_p2_q3_pc1_opt4", "Menderita / menyakitkan", "", R.drawable.art_med_headache, true),
            PictureOption("u108_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u108_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p2_m3_1", "痛苦", "tòngkǔ", "Menderita / menyakitkan"),
            MatchPairItem("u108_s2_p2_m3_2", "可怕", "kěpà", "Mengerikan / menakutkan"),
            MatchPairItem("u108_s2_p2_m3_3", "遗憾", "yíhàn", "Penyesalan / disayangkan")
        )
    ),

    Exercise(
        id = "u108_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengerikan / menakutkan",
        sentenceWithBlank = "可怕 (________)",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        correctAnswer = "kepa",
        keyboardKeys = listOf("k", "e", "p", "a", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "可怕"
    ),

    Exercise(
        id = "u108_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penyesalan / disayangkan",
        sentenceWithBlank = "遗憾 (________)",
        targetHanzi = "遗憾",
        targetPinyin = "yíhàn",
        correctAnswer = "yihan",
        keyboardKeys = listOf("y", "i", "h", "a", "n", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "遗憾"
    ),

    Exercise(
        id = "u108_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病 的 时候 身体 很 痛苦。",
        targetPinyin = "Shēngbìng de shíhou shēntǐ hěn tòngkǔ.",
        targetTranslation = "Saat sakit, tubuh terasa sangat menderita.",
        correctAnswer = "Saat sakit, tubuh terasa sangat menderita.",
        audioToSpeak = "生病的时候身体很痛苦。",
        options = listOf(
            "Saat sakit, tubuh terasa sangat menderita.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Ponselku hilang.",
            "Awan perlahan menghilang."
        )
    ),

    Exercise(
        id = "u108_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "错过 这次 机会 太 遗憾 了。",
        targetPinyin = "Cuòguò zhècì jīhuì tài yíhàn le.",
        targetTranslation = "Melewatkan kesempatan ini sungguh sangat disayangkan.",
        correctAnswer = "Melewatkan kesempatan ini sungguh sangat disayangkan.",
        illustrationRes = 0,
        audioToSpeak = "错过这次机会太遗憾了。",
        options = listOf(
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Hujan deras kali ini menyebabkan banyak kerugian.",
            "Jika kehilangan paspor, harus segera dicari.",
            "Ini adalah kesalahanku."
        )
    ),

    Exercise(
        id = "u108_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit, tubuh terasa sangat menderita.",
        targetHanzi = "生病 的 时候 身体 很 痛苦。",
        targetPinyin = "Shēngbìng de shíhou shēntǐ hěn tòngkǔ.",
        wordChips = listOf("痛苦。:tòngkǔ.", "很:hěn", "身体:shēntǐ", "生病:Shēngbìng", "的:de", "时候:shíhou"),
        correctAnswer = "生病,的,时候,身体,很,痛苦。",
        illustrationRes = 0,
        audioToSpeak = "生病的时候身体很痛苦。"
    ),

    Exercise(
        id = "u108_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melewatkan kesempatan ini sungguh sangat disayangkan.",
        targetHanzi = "错过 这次 机会 太 遗憾 了。",
        targetPinyin = "Cuòguò zhècì jīhuì tài yíhàn le.",
        wordChips = listOf("错过:Cuòguò", "机会:jīhuì", "这次:zhècì", "了。:le.", "太:tài", "遗憾:yíhàn"),
        correctAnswer = "错过,这次,机会,太,遗憾,了。",
        audioToSpeak = "错过这次机会太遗憾了。"
    )
)
