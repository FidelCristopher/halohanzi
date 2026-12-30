package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage1Part1Exercises = listOf(
    Exercise(
        id = "u98_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的错误。",
        targetPinyin = "Zhè shì wǒde cuòwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我的:wǒde", "错误。:cuòwù.", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,我的,错误。",
        audioToSpeak = "这是我的错误。"
    ),
    Exercise(
        id = "u98_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你误会我了。",
        targetPinyin = "Nǐ wùhuì wǒ le.",
        targetTranslation = "Kamu salah paham padaku.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("误会:wùhuì", "我:wǒ", "你:Nǐ", "了。:le."),
        correctAnswer = "你,误会,我,了。",
        audioToSpeak = "你误会我了。"
    ),
    Exercise(
        id = "u98_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的错误。",
        targetPinyin = "Zhè shì wǒde cuòwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        sentenceWithBlank = "____ 是 我的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "错误。:cuòwù.", "我的:wǒde", "是:shì"),
        correctAnswer = "这,错误。",
        audioToSpeak = "这是我的错误。"
    ),
    Exercise(
        id = "u98_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你误会我了。",
        targetPinyin = "Nǐ wùhuì wǒ le.",
        targetTranslation = "Kamu salah paham padaku.",
        sentenceWithBlank = "____ 误会 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了。:le.", "误会:wùhuì", "我:wǒ"),
        correctAnswer = "你,了。",
        audioToSpeak = "你误会我了。"
    ),
    Exercise(
        id = "u98_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错误",
        targetPinyin = "cuòwù",
        targetTranslation = "Kesalahan / salah",
        correctAnswer = "Kesalahan / salah",
        audioToSpeak = "错误",
        pictureOptions = listOf(
            PictureOption("u98_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s1_p1_opt1_1", "Kesalahan / salah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u98_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u98_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        targetTranslation = "Salah paham",
        correctAnswer = "Salah paham",
        audioToSpeak = "误会",
        pictureOptions = listOf(
            PictureOption("u98_s1_p1_opt2_1", "Salah paham", "", R.drawable.art_mod_wrong, true),
            PictureOption("u98_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u98_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u98_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坏处",
        targetPinyin = "huàichù",
        targetTranslation = "Kerugian / dampak buruk",
        correctAnswer = "Kerugian / dampak buruk",
        audioToSpeak = "坏处",
        pictureOptions = listOf(
            PictureOption("u98_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s1_p1_q3_pc1_opt3", "Kerugian / dampak buruk", "", R.drawable.art_eval_trophy, true),
            PictureOption("u98_s1_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u98_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p1_m3_1", "错误", "cuòwù", "Kesalahan / salah"),
            MatchPairItem("u98_s1_p1_m3_2", "误会", "wùhuì", "Salah paham"),
            MatchPairItem("u98_s1_p1_m3_3", "坏处", "huàichù", "Kerugian / dampak buruk")
        )
    ),

    Exercise(
        id = "u98_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesalahan / salah",
        sentenceWithBlank = "错误 (________)",
        targetHanzi = "错误",
        targetPinyin = "cuòwù",
        correctAnswer = "cuowu",
        keyboardKeys = listOf("c", "u", "o", "w", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "错误"
    ),

    Exercise(
        id = "u98_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Salah paham",
        sentenceWithBlank = "误会 (________)",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        correctAnswer = "wuhui",
        keyboardKeys = listOf("w", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "误会"
    ),

    Exercise(
        id = "u98_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我的 错误。",
        targetPinyin = "Zhè shì wǒde cuòwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        correctAnswer = "Ini adalah kesalahanku.",
        audioToSpeak = "这是我的错误。",
        options = listOf(
            "Ini adalah kesalahanku.",
            "Masalah ini sangat rumit.",
            "Sungguh merepotkanmu.",
            "Saat ada kesulitan, cari aku saja."
        )
    ),

    Exercise(
        id = "u98_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 误会 我 了。",
        targetPinyin = "Nǐ wùhuì wǒ le.",
        targetTranslation = "Kamu salah paham padaku.",
        correctAnswer = "Kamu salah paham padaku.",
        illustrationRes = 0,
        audioToSpeak = "你误会我了。",
        options = listOf(
            "Kamu salah paham padaku.",
            "Saat ada kesulitan, cari aku saja.",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Di sana terlalu berbahaya!"
        )
    ),

    Exercise(
        id = "u98_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah kesalahanku.",
        targetHanzi = "这 是 我的 错误。",
        targetPinyin = "Zhè shì wǒde cuòwù.",
        wordChips = listOf("我的:wǒde", "错误。:cuòwù.", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,我的,错误。",
        illustrationRes = 0,
        audioToSpeak = "这是我的错误。"
    ),

    Exercise(
        id = "u98_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu salah paham padaku.",
        targetHanzi = "你 误会 我 了。",
        targetPinyin = "Nǐ wùhuì wǒ le.",
        wordChips = listOf("误会:wùhuì", "我:wǒ", "你:Nǐ", "了。:le."),
        correctAnswer = "你,误会,我,了。",
        audioToSpeak = "你误会我了。"
    )
)

val bab98Stage1Part2Exercises = listOf(
    Exercise(
        id = "u98_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        targetTranslation = "Salah paham",
        correctAnswer = "Salah paham",
        audioToSpeak = "误会",
        pictureOptions = listOf(
            PictureOption("u98_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u98_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s1_p2_opt1_1", "Salah paham", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u98_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坏处",
        targetPinyin = "huàichù",
        targetTranslation = "Kerugian / dampak buruk",
        correctAnswer = "Kerugian / dampak buruk",
        audioToSpeak = "坏处",
        pictureOptions = listOf(
            PictureOption("u98_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s1_p2_opt2_1", "Kerugian / dampak buruk", "", R.drawable.art_eval_trophy, true),
            PictureOption("u98_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u98_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错误",
        targetPinyin = "cuòwù",
        targetTranslation = "Kesalahan / salah",
        correctAnswer = "Kesalahan / salah",
        audioToSpeak = "错误",
        pictureOptions = listOf(
            PictureOption("u98_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s1_p2_q3_pc1_opt2", "Kesalahan / salah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u98_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u98_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s1_p2_m3_1", "错误", "cuòwù", "Kesalahan / salah"),
            MatchPairItem("u98_s1_p2_m3_2", "误会", "wùhuì", "Salah paham"),
            MatchPairItem("u98_s1_p2_m3_3", "坏处", "huàichù", "Kerugian / dampak buruk")
        )
    ),

    Exercise(
        id = "u98_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Salah paham",
        sentenceWithBlank = "误会 (________)",
        targetHanzi = "误会",
        targetPinyin = "wùhuì",
        correctAnswer = "wuhui",
        keyboardKeys = listOf("w", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "误会"
    ),

    Exercise(
        id = "u98_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerugian / dampak buruk",
        sentenceWithBlank = "坏处 (________)",
        targetHanzi = "坏处",
        targetPinyin = "huàichù",
        correctAnswer = "huaichu",
        keyboardKeys = listOf("h", "u", "a", "i", "c", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "坏处"
    ),

    Exercise(
        id = "u98_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚睡 对 身体 有 很多 坏处。",
        targetPinyin = "Wǎnshuì duì shēntǐ yǒu hěnduō huàichù.",
        targetTranslation = "Tidur larut punya banyak dampak buruk bagi tubuh.",
        correctAnswer = "Tidur larut punya banyak dampak buruk bagi tubuh.",
        audioToSpeak = "晚睡对身体有很多坏处。",
        options = listOf(
            "Tidur larut punya banyak dampak buruk bagi tubuh.",
            "Sungguh merepotkanmu.",
            "Saat ada kesulitan, cari aku saja.",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan."
        )
    ),

    Exercise(
        id = "u98_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "说 清楚 就 不会 有 误会。",
        targetPinyin = "Shuō qīngchu jiù búhuì yǒu wùhuì.",
        targetTranslation = "Kalau dijelaskan dengan jelas tidak akan ada salah paham.",
        correctAnswer = "Kalau dijelaskan dengan jelas tidak akan ada salah paham.",
        illustrationRes = 0,
        audioToSpeak = "说清楚就不会有误会。",
        options = listOf(
            "Kalau dijelaskan dengan jelas tidak akan ada salah paham.",
            "Urusan ini terlalu merepotkan, kita kerjakan pelan-pelan.",
            "Di sana terlalu berbahaya!",
            "Sungguh disayangkan kamu tidak pergi."
        )
    ),

    Exercise(
        id = "u98_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidur larut punya banyak dampak buruk bagi tubuh.",
        targetHanzi = "晚睡 对 身体 有 很多 坏处。",
        targetPinyin = "Wǎnshuì duì shēntǐ yǒu hěnduō huàichù.",
        wordChips = listOf("坏处。:huàichù.", "有:yǒu", "对:duì", "晚睡:Wǎnshuì", "很多:hěnduō", "身体:shēntǐ"),
        correctAnswer = "晚睡,对,身体,有,很多,坏处。",
        illustrationRes = 0,
        audioToSpeak = "晚睡对身体有很多坏处。"
    ),

    Exercise(
        id = "u98_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau dijelaskan dengan jelas tidak akan ada salah paham.",
        targetHanzi = "说 清楚 就 不会 有 误会。",
        targetPinyin = "Shuō qīngchu jiù búhuì yǒu wùhuì.",
        wordChips = listOf("误会。:wùhuì.", "不会:búhuì", "就:jiù", "说:Shuō", "有:yǒu", "清楚:qīngchu"),
        correctAnswer = "说,清楚,就,不会,有,误会。",
        audioToSpeak = "说清楚就不会有误会。"
    )
)
