package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage2Part1Exercises = listOf(
    Exercise(
        id = "u98_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个问题很复杂。",
        targetPinyin = "Zhège wèntí hěn fùzá.",
        targetTranslation = "Masalah ini sangat rumit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "很:hěn", "复杂。:fùzá.", "问题:wèntí"),
        correctAnswer = "这个,问题,很,复杂。",
        audioToSpeak = "这个问题很复杂。"
    ),
    Exercise(
        id = "u98_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真麻烦你了。",
        targetPinyin = "Zhēn máfan nǐ le.",
        targetTranslation = "Sungguh merepotkanmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "麻烦:máfan", "了。:le.", "真:Zhēn"),
        correctAnswer = "真,麻烦,你,了。",
        audioToSpeak = "真麻烦你了。"
    ),
    Exercise(
        id = "u98_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个问题很复杂。",
        targetPinyin = "Zhège wèntí hěn fùzá.",
        targetTranslation = "Masalah ini sangat rumit.",
        sentenceWithBlank = "____ 问题 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "复杂。:fùzá.", "很:hěn", "问题:wèntí"),
        correctAnswer = "这个,复杂。",
        audioToSpeak = "这个问题很复杂。"
    ),
    Exercise(
        id = "u98_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真麻烦你了。",
        targetPinyin = "Zhēn máfan nǐ le.",
        targetTranslation = "Sungguh merepotkanmu.",
        sentenceWithBlank = "____ 麻烦 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真:Zhēn", "了。:le.", "你:nǐ", "麻烦:máfan"),
        correctAnswer = "真,了。",
        audioToSpeak = "真麻烦你了。"
    ),
    Exercise(
        id = "u98_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困难",
        targetPinyin = "kùnnan",
        targetTranslation = "Kesulitan / sulit",
        correctAnswer = "Kesulitan / sulit",
        audioToSpeak = "困难",
        pictureOptions = listOf(
            PictureOption("u98_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u98_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s2_p1_opt1_1", "Kesulitan / sulit", "", R.drawable.art_log_question, true),
            PictureOption("u98_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u98_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        targetTranslation = "Rumit / kompleks",
        correctAnswer = "Rumit / kompleks",
        audioToSpeak = "复杂",
        pictureOptions = listOf(
            PictureOption("u98_s2_p1_opt2_1", "Rumit / kompleks", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u98_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u98_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u98_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "麻烦",
        targetPinyin = "máfan",
        targetTranslation = "Merepotkan / masalah",
        correctAnswer = "Merepotkan / masalah",
        audioToSpeak = "麻烦",
        pictureOptions = listOf(
            PictureOption("u98_s2_p1_q3_pc1_opt3", "Merepotkan / masalah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u98_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u98_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u98_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u98_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p1_m3_1", "困难", "kùnnan", "Kesulitan / sulit"),
            MatchPairItem("u98_s2_p1_m3_2", "复杂", "fùzá", "Rumit / kompleks"),
            MatchPairItem("u98_s2_p1_m3_3", "麻烦", "máfan", "Merepotkan / masalah")
        )
    ),

    Exercise(
        id = "u98_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesulitan / sulit",
        sentenceWithBlank = "困难 (________)",
        targetHanzi = "困难",
        targetPinyin = "kùnnan",
        correctAnswer = "kunnan",
        keyboardKeys = listOf("k", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "困难"
    ),

    Exercise(
        id = "u98_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rumit / kompleks",
        sentenceWithBlank = "复杂 (________)",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        correctAnswer = "fuza",
        keyboardKeys = listOf("f", "u", "z", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "复杂"
    ),

    Exercise(
        id = "u98_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 问题 很 复杂。",
        targetPinyin = "Zhège wèntí hěn fùzá.",
        targetTranslation = "Masalah ini sangat rumit.",
        correctAnswer = "Masalah ini sangat rumit.",
        audioToSpeak = "这个问题很复杂。",
        options = listOf(
            "Masalah ini sangat rumit.",
            "Saat ada kesulitan, cari aku saja.",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Di sana terlalu berbahaya!"
        )
    ),

    Exercise(
        id = "u98_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真 麻烦 你 了。",
        targetPinyin = "Zhēn máfan nǐ le.",
        targetTranslation = "Sungguh merepotkanmu.",
        correctAnswer = "Sungguh merepotkanmu.",
        illustrationRes = 0,
        audioToSpeak = "真麻烦你了。",
        options = listOf(
            "Sungguh merepotkanmu.",
            "Sungguh disayangkan kamu tidak pergi.",
            "Sakitnya cukup parah, perlu istirahat.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan."
        )
    ),

    Exercise(
        id = "u98_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah ini sangat rumit.",
        targetHanzi = "这个 问题 很 复杂。",
        targetPinyin = "Zhège wèntí hěn fùzá.",
        wordChips = listOf("这个:Zhège", "很:hěn", "复杂。:fùzá.", "问题:wèntí"),
        correctAnswer = "这个,问题,很,复杂。",
        illustrationRes = 0,
        audioToSpeak = "这个问题很复杂。"
    ),

    Exercise(
        id = "u98_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sungguh merepotkanmu.",
        targetHanzi = "真 麻烦 你 了。",
        targetPinyin = "Zhēn máfan nǐ le.",
        wordChips = listOf("你:nǐ", "麻烦:máfan", "了。:le.", "真:Zhēn"),
        correctAnswer = "真,麻烦,你,了。",
        audioToSpeak = "真麻烦你了。"
    )
)

val bab98Stage2Part2Exercises = listOf(
    Exercise(
        id = "u98_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        targetTranslation = "Rumit / kompleks",
        correctAnswer = "Rumit / kompleks",
        audioToSpeak = "复杂",
        pictureOptions = listOf(
            PictureOption("u98_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s2_p2_opt1_1", "Rumit / kompleks", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u98_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u98_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "麻烦",
        targetPinyin = "máfan",
        targetTranslation = "Merepotkan / masalah",
        correctAnswer = "Merepotkan / masalah",
        audioToSpeak = "麻烦",
        pictureOptions = listOf(
            PictureOption("u98_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u98_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u98_s2_p2_opt2_1", "Merepotkan / masalah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u98_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u98_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困难",
        targetPinyin = "kùnnan",
        targetTranslation = "Kesulitan / sulit",
        correctAnswer = "Kesulitan / sulit",
        audioToSpeak = "困难",
        pictureOptions = listOf(
            PictureOption("u98_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u98_s2_p2_q3_pc1_opt4", "Kesulitan / sulit", "", R.drawable.art_log_question, true),
            PictureOption("u98_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u98_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s2_p2_m3_1", "困难", "kùnnan", "Kesulitan / sulit"),
            MatchPairItem("u98_s2_p2_m3_2", "复杂", "fùzá", "Rumit / kompleks"),
            MatchPairItem("u98_s2_p2_m3_3", "麻烦", "máfan", "Merepotkan / masalah")
        )
    ),

    Exercise(
        id = "u98_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rumit / kompleks",
        sentenceWithBlank = "复杂 (________)",
        targetHanzi = "复杂",
        targetPinyin = "fùzá",
        correctAnswer = "fuza",
        keyboardKeys = listOf("f", "u", "z", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "复杂"
    ),

    Exercise(
        id = "u98_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merepotkan / masalah",
        sentenceWithBlank = "麻烦 (________)",
        targetHanzi = "麻烦",
        targetPinyin = "máfan",
        correctAnswer = "mafan",
        keyboardKeys = listOf("m", "a", "f", "n", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "麻烦"
    ),

    Exercise(
        id = "u98_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 困难 的 时候 找 我。",
        targetPinyin = "Yǒu kùnnan de shíhou zhǎo wǒ.",
        targetTranslation = "Saat ada kesulitan, cari aku saja.",
        correctAnswer = "Saat ada kesulitan, cari aku saja.",
        audioToSpeak = "有困难的时候找我。",
        options = listOf(
            "Saat ada kesulitan, cari aku saja.",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Di sana terlalu berbahaya!",
            "Sungguh disayangkan kamu tidak pergi."
        )
    ),

    Exercise(
        id = "u98_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件事 太 麻烦， 我们 慢慢 做。",
        targetPinyin = "Zhèjiànshì tài máfan, wǒmen mànmàn zuò.",
        targetTranslation = "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
        correctAnswer = "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
        illustrationRes = 0,
        audioToSpeak = "这件事太麻烦，我们慢慢做。",
        options = listOf(
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Sakitnya cukup parah, perlu istirahat.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
            "Aku sudah membereskannya."
        )
    ),

    Exercise(
        id = "u98_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ada kesulitan, cari aku saja.",
        targetHanzi = "有 困难 的 时候 找 我。",
        targetPinyin = "Yǒu kùnnan de shíhou zhǎo wǒ.",
        wordChips = listOf("有:Yǒu", "的:de", "时候:shíhou", "我。:wǒ.", "困难:kùnnan", "找:zhǎo"),
        correctAnswer = "有,困难,的,时候,找,我。",
        illustrationRes = 0,
        audioToSpeak = "有困难的时候找我。"
    ),

    Exercise(
        id = "u98_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
        targetHanzi = "这件事 太 麻烦， 我们 慢慢 做。",
        targetPinyin = "Zhèjiànshì tài máfan, wǒmen mànmàn zuò.",
        wordChips = listOf("这件事:Zhèjiànshì", "太:tài", "我们:wǒmen", "慢慢:mànmàn", "做。:zuò.", "麻烦，:máfan,"),
        correctAnswer = "这件事,太,麻烦，,我们,慢慢,做。",
        audioToSpeak = "这件事太麻烦，我们慢慢做。"
    )
)
