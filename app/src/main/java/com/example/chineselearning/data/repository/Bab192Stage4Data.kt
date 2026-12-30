package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage4Part1Exercises = listOf(
    Exercise(
        id = "u192_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种护肤品使用的是天然原料",
        targetPinyin = "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào",
        targetTranslation = "Produk perawatan kulit ini memakai bahan alami.",
        dialogueSpeakerText = "这场火灾是人为原因造成的",
        dialogueSpeakerPinyin = "Zhè chǎng huǒzāi shì rénwéi yuányīn zàochéng de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("原料:yuánliào", "护肤品:hùfūpǐn", "使用:shǐyòng", "的:de", "种:zhǒng", "这:Zhè", "是:shì", "天然:tiānrán"),
        correctAnswer = "这,种,护肤品,使用,的,是,天然,原料",
        audioToSpeak = "这种护肤品使用的是天然原料"
    ),
    Exercise(
        id = "u192_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这场火灾是人为原因造成的",
        targetPinyin = "Zhè chǎng huǒzāi shì rénwéi yuányīn zàochéng de",
        targetTranslation = "Kebakaran ini disebabkan oleh faktor manusia.",
        dialogueSpeakerText = "这种护肤品使用的是天然原料",
        dialogueSpeakerPinyin = "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "场:chǎng", "这:Zhè", "火灾:huǒzāi", "人为:rénwéi", "造成:zàochéng", "原因:yuányīn", "的:de"),
        correctAnswer = "这,场,火灾,是,人为,原因,造成,的",
        audioToSpeak = "这场火灾是人为原因造成的"
    ),
    Exercise(
        id = "u192_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种护肤品使用的是天然原料",
        targetPinyin = "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào",
        targetTranslation = "Produk perawatan kulit ini memakai bahan alami.",
        sentenceWithBlank = "____ 种 护肤品 使用 的 是 天然 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "原料:yuánliào", "护肤品:hùfūpǐn", "使用:shǐyòng"),
        correctAnswer = "这,原料",
        audioToSpeak = "这种护肤品使用的是天然原料"
    ),
    Exercise(
        id = "u192_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这场火灾是人为原因造成的",
        targetPinyin = "Zhè chǎng huǒzāi shì rénwéi yuányīn zàochéng de",
        targetTranslation = "Kebakaran ini disebabkan oleh faktor manusia.",
        sentenceWithBlank = "____ 场 火灾 是 人为 原因 造成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的:de", "是:shì", "场:chǎng"),
        correctAnswer = "这,的",
        audioToSpeak = "这场火灾是人为原因造成的"
    ),
    Exercise(
        id = "u192_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天然",
        targetPinyin = "tiānrán",
        targetTranslation = "alami / natural",
        correctAnswer = "alami / natural",
        audioToSpeak = "天然",
        pictureOptions = listOf(
            PictureOption("u192_s4_p1_opt1_1", "alami / natural", "", R.drawable.art_weather_sunny, true),
            PictureOption("u192_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u192_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u192_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人为",
        targetPinyin = "rénwéi",
        targetTranslation = "buatan manusia / disengaja",
        correctAnswer = "buatan manusia / disengaja",
        audioToSpeak = "人为",
        pictureOptions = listOf(
            PictureOption("u192_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u192_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u192_s4_p1_opt2_1", "buatan manusia / disengaja", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u192_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天下",
        targetPinyin = "tiānxià",
        targetTranslation = "seluruh dunia",
        correctAnswer = "seluruh dunia",
        audioToSpeak = "天下",
        pictureOptions = listOf(
            PictureOption("u192_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u192_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u192_s4_p1_q3_pc1_opt3", "seluruh dunia", "", R.drawable.art_weather_sunny, true)
        )
    ),
    Exercise(
        id = "u192_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s4_p1_m3_1", "天然", "tiānrán", "alami / natural"),
            MatchPairItem("u192_s4_p1_m3_2", "人为", "rénwéi", "buatan manusia / disengaja"),
            MatchPairItem("u192_s4_p1_m3_3", "天下", "tiānxià", "seluruh dunia")
        )
    ),

    Exercise(
        id = "u192_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alami / natural",
        sentenceWithBlank = "天然 (________)",
        targetHanzi = "天然",
        targetPinyin = "tiānrán",
        correctAnswer = "tianran",
        keyboardKeys = listOf("t", "i", "a", "n", "r", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "天然"
    ),

    Exercise(
        id = "u192_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buatan manusia / disengaja",
        sentenceWithBlank = "人为 (________)",
        targetHanzi = "人为",
        targetPinyin = "rénwéi",
        correctAnswer = "renwei",
        keyboardKeys = listOf("r", "e", "n", "w", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人为"
    ),

    Exercise(
        id = "u192_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 护肤品 使用 的 是 天然 原料",
        targetPinyin = "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào",
        targetTranslation = "Produk perawatan kulit ini memakai bahan alami.",
        correctAnswer = "Produk perawatan kulit ini memakai bahan alami.",
        audioToSpeak = "这种护肤品使用的是天然原料",
        options = listOf(
            "Produk perawatan kulit ini memakai bahan alami.",
            "Menguasai sebuah bahasa butuh usaha tekun.",
            "Petikan gitar seniman jalanan itu sangat merdu.",
            "Pasar wisata kota ini potensinya sangat besar."
        )
    ),

    Exercise(
        id = "u192_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 火灾 是 人为 原因 造成 的",
        targetPinyin = "Zhè chǎng huǒzāi shì rénwéi yuányīn zàochéng de",
        targetTranslation = "Kebakaran ini disebabkan oleh faktor manusia.",
        correctAnswer = "Kebakaran ini disebabkan oleh faktor manusia.",
        illustrationRes = 0,
        audioToSpeak = "这场火灾是人为原因造成的",
        options = listOf(
            "Kebakaran ini disebabkan oleh faktor manusia.",
            "Di sini ada sumber air panas alami berpemandangan indah.",
            "Kondisi iklim tahun ini relatif sejuk.",
            "Rencana ini menghadapi berbagai tantangan."
        )
    ),

    Exercise(
        id = "u192_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk perawatan kulit ini memakai bahan alami.",
        targetHanzi = "这 种 护肤品 使用 的 是 天然 原料",
        targetPinyin = "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào",
        wordChips = listOf("原料:yuánliào", "护肤品:hùfūpǐn", "使用:shǐyòng", "的:de", "种:zhǒng", "这:Zhè", "是:shì", "天然:tiānrán"),
        correctAnswer = "这,种,护肤品,使用,的,是,天然,原料",
        illustrationRes = 0,
        audioToSpeak = "这种护肤品使用的是天然原料"
    ),

    Exercise(
        id = "u192_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebakaran ini disebabkan oleh faktor manusia.",
        targetHanzi = "这 场 火灾 是 人为 原因 造成 的",
        targetPinyin = "Zhè chǎng huǒzāi shì rénwéi yuányīn zàochéng de",
        wordChips = listOf("是:shì", "场:chǎng", "这:Zhè", "火灾:huǒzāi", "人为:rénwéi", "造成:zàochéng", "原因:yuányīn", "的:de"),
        correctAnswer = "这,场,火灾,是,人为,原因,造成,的",
        audioToSpeak = "这场火灾是人为原因造成的"
    )
)

val bab192Stage4Part2Exercises = listOf(
    Exercise(
        id = "u192_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人为",
        targetPinyin = "rénwéi",
        targetTranslation = "buatan manusia / disengaja",
        correctAnswer = "buatan manusia / disengaja",
        audioToSpeak = "人为",
        pictureOptions = listOf(
            PictureOption("u192_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u192_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u192_s4_p2_opt1_1", "buatan manusia / disengaja", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u192_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u192_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天下",
        targetPinyin = "tiānxià",
        targetTranslation = "seluruh dunia",
        correctAnswer = "seluruh dunia",
        audioToSpeak = "天下",
        pictureOptions = listOf(
            PictureOption("u192_s4_p2_opt2_1", "seluruh dunia", "", R.drawable.art_weather_sunny, true),
            PictureOption("u192_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u192_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u192_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天然",
        targetPinyin = "tiānrán",
        targetTranslation = "alami / natural",
        correctAnswer = "alami / natural",
        audioToSpeak = "天然",
        pictureOptions = listOf(
            PictureOption("u192_s4_p2_q3_pc1_opt1", "alami / natural", "", R.drawable.art_weather_sunny, true),
            PictureOption("u192_s4_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s4_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u192_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s4_p2_m3_1", "天然", "tiānrán", "alami / natural"),
            MatchPairItem("u192_s4_p2_m3_2", "人为", "rénwéi", "buatan manusia / disengaja"),
            MatchPairItem("u192_s4_p2_m3_3", "天下", "tiānxià", "seluruh dunia")
        )
    ),

    Exercise(
        id = "u192_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buatan manusia / disengaja",
        sentenceWithBlank = "人为 (________)",
        targetHanzi = "人为",
        targetPinyin = "rénwéi",
        correctAnswer = "renwei",
        keyboardKeys = listOf("r", "e", "n", "w", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人为"
    ),

    Exercise(
        id = "u192_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruh dunia",
        sentenceWithBlank = "天下 (________)",
        targetHanzi = "天下",
        targetPinyin = "tiānxià",
        correctAnswer = "tianxia",
        keyboardKeys = listOf("t", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "天下"
    ),

    Exercise(
        id = "u192_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天下 没有 免费 的 午餐",
        targetPinyin = "Tiānxià méiyǒu miǎnfèi de wǔcān",
        targetTranslation = "Di dunia ini tidak ada makan siang gratis.",
        correctAnswer = "Di dunia ini tidak ada makan siang gratis.",
        audioToSpeak = "天下没有免费的午餐",
        options = listOf(
            "Di dunia ini tidak ada makan siang gratis.",
            "Petikan gitar seniman jalanan itu sangat merdu.",
            "Pasar wisata kota ini potensinya sangat besar.",
            "Produk perawatan kulit ini memakai bahan alami."
        )
    ),

    Exercise(
        id = "u192_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 一 处 风景 优美 的 天然 温泉",
        targetPinyin = "Zhèlǐ yǒu yí chù fēngjǐng yōuměi de tiānrán wēnquán",
        targetTranslation = "Di sini ada sumber air panas alami berpemandangan indah.",
        correctAnswer = "Di sini ada sumber air panas alami berpemandangan indah.",
        illustrationRes = 0,
        audioToSpeak = "这里有一处风景优美的天然温泉",
        options = listOf(
            "Di sini ada sumber air panas alami berpemandangan indah.",
            "Kondisi iklim tahun ini relatif sejuk.",
            "Rencana ini menghadapi berbagai tantangan.",
            "Mengapa kamu tiba-tiba mengubah keputusan?"
        )
    ),

    Exercise(
        id = "u192_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dunia ini tidak ada makan siang gratis.",
        targetHanzi = "天下 没有 免费 的 午餐",
        targetPinyin = "Tiānxià méiyǒu miǎnfèi de wǔcān",
        wordChips = listOf("的:de", "免费:miǎnfèi", "午餐:wǔcān", "没有:méiyǒu", "天下:Tiānxià"),
        correctAnswer = "天下,没有,免费,的,午餐",
        illustrationRes = 0,
        audioToSpeak = "天下没有免费的午餐"
    ),

    Exercise(
        id = "u192_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada sumber air panas alami berpemandangan indah.",
        targetHanzi = "这里 有 一 处 风景 优美 的 天然 温泉",
        targetPinyin = "Zhèlǐ yǒu yí chù fēngjǐng yōuměi de tiānrán wēnquán",
        wordChips = listOf("风景:fēngjǐng", "有:yǒu", "处:chù", "一:yí", "优美:yōuměi", "这里:Zhèlǐ", "天然:tiānrán", "的:de", "温泉:wēnquán"),
        correctAnswer = "这里,有,一,处,风景,优美,的,天然,温泉",
        audioToSpeak = "这里有一处风景优美的天然温泉"
    )
)
