package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage4Part1Exercises = listOf(
    Exercise(
        id = "u77_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里一切都好。",
        targetPinyin = "Zhèlǐ yíqiè dōu hǎo.",
        targetTranslation = "Di sini semuanya baik-baik saja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "都:dōu", "这里:Zhèlǐ", "一切:yíqiè"),
        correctAnswer = "这里,一切,都,好。",
        audioToSpeak = "这里一切都好。"
    ),
    Exercise(
        id = "u77_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个例子很清楚。",
        targetPinyin = "Zhège lìzi hěn qīngchu.",
        targetTranslation = "Contoh ini sangat jelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("例子:lìzi", "这个:Zhège", "清楚。:qīngchu.", "很:hěn"),
        correctAnswer = "这个,例子,很,清楚。",
        audioToSpeak = "这个例子很清楚。"
    ),
    Exercise(
        id = "u77_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里一切都好。",
        targetPinyin = "Zhèlǐ yíqiè dōu hǎo.",
        targetTranslation = "Di sini semuanya baik-baik saja.",
        sentenceWithBlank = "____ 一切 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "好。:hǎo.", "都:dōu", "一切:yíqiè"),
        correctAnswer = "这里,好。",
        audioToSpeak = "这里一切都好。"
    ),
    Exercise(
        id = "u77_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个例子很清楚。",
        targetPinyin = "Zhège lìzi hěn qīngchu.",
        targetTranslation = "Contoh ini sangat jelas.",
        sentenceWithBlank = "____ 例子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "清楚。:qīngchu.", "例子:lìzi", "很:hěn"),
        correctAnswer = "这个,清楚。",
        audioToSpeak = "这个例子很清楚。"
    ),
    Exercise(
        id = "u77_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例如",
        targetPinyin = "lìrú",
        targetTranslation = "Misalnya / contohnya",
        correctAnswer = "Misalnya / contohnya",
        audioToSpeak = "例如",
        pictureOptions = listOf(
            PictureOption("u77_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u77_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s4_p1_opt1_1", "Misalnya / contohnya", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u77_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u77_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        targetTranslation = "Contoh",
        correctAnswer = "Contoh",
        audioToSpeak = "例子",
        pictureOptions = listOf(
            PictureOption("u77_s4_p1_opt2_1", "Contoh", "", R.drawable.art_child_boy, true),
            PictureOption("u77_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u77_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u77_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一切",
        targetPinyin = "yíqiè",
        targetTranslation = "Semuanya / segala sesuatu",
        correctAnswer = "Semuanya / segala sesuatu",
        audioToSpeak = "一切",
        pictureOptions = listOf(
            PictureOption("u77_s4_p1_q3_pc1_opt2", "Semuanya / segala sesuatu", "", R.drawable.art_weather_snow, true),
            PictureOption("u77_s4_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u77_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p1_m3_1", "例如", "lìrú", "Misalnya / contohnya"),
            MatchPairItem("u77_s4_p1_m3_2", "例子", "lìzi", "Contoh"),
            MatchPairItem("u77_s4_p1_m3_3", "一切", "yíqiè", "Semuanya / segala sesuatu")
        )
    ),

    Exercise(
        id = "u77_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Misalnya / contohnya",
        sentenceWithBlank = "例如 (________)",
        targetHanzi = "例如",
        targetPinyin = "lìrú",
        correctAnswer = "liru",
        keyboardKeys = listOf("l", "i", "r", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "例如"
    ),

    Exercise(
        id = "u77_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Contoh",
        sentenceWithBlank = "例子 (________)",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        correctAnswer = "lizi",
        keyboardKeys = listOf("l", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "例子"
    ),

    Exercise(
        id = "u77_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 一切 都 好。",
        targetPinyin = "Zhèlǐ yíqiè dōu hǎo.",
        targetTranslation = "Di sini semuanya baik-baik saja.",
        correctAnswer = "Di sini semuanya baik-baik saja.",
        audioToSpeak = "这里一切都好。",
        options = listOf(
            "Di sini semuanya baik-baik saja.",
            "Gerakannya sangat cepat.",
            "Kita perlu membuat ulang rencana ini dari awal.",
            "Tolong jeda sebentar, saya mau istirahat."
        )
    ),

    Exercise(
        id = "u77_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 例子 很 清楚。",
        targetPinyin = "Zhège lìzi hěn qīngchu.",
        targetTranslation = "Contoh ini sangat jelas.",
        correctAnswer = "Contoh ini sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "这个例子很清楚。",
        options = listOf(
            "Contoh ini sangat jelas.",
            "Guru menceritakan sebuah contoh kepada kami.",
            "Adik perempuan sangat ceria.",
            "Guru sering menyemangati saya."
        )
    ),

    Exercise(
        id = "u77_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini semuanya baik-baik saja.",
        targetHanzi = "这里 一切 都 好。",
        targetPinyin = "Zhèlǐ yíqiè dōu hǎo.",
        wordChips = listOf("好。:hǎo.", "都:dōu", "这里:Zhèlǐ", "一切:yíqiè"),
        correctAnswer = "这里,一切,都,好。",
        illustrationRes = 0,
        audioToSpeak = "这里一切都好。"
    ),

    Exercise(
        id = "u77_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Contoh ini sangat jelas.",
        targetHanzi = "这个 例子 很 清楚。",
        targetPinyin = "Zhège lìzi hěn qīngchu.",
        wordChips = listOf("例子:lìzi", "这个:Zhège", "清楚。:qīngchu.", "很:hěn"),
        correctAnswer = "这个,例子,很,清楚。",
        audioToSpeak = "这个例子很清楚。"
    )
)

val bab77Stage4Part2Exercises = listOf(
    Exercise(
        id = "u77_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        targetTranslation = "Contoh",
        correctAnswer = "Contoh",
        audioToSpeak = "例子",
        pictureOptions = listOf(
            PictureOption("u77_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u77_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s4_p2_opt1_1", "Contoh", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u77_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一切",
        targetPinyin = "yíqiè",
        targetTranslation = "Semuanya / segala sesuatu",
        correctAnswer = "Semuanya / segala sesuatu",
        audioToSpeak = "一切",
        pictureOptions = listOf(
            PictureOption("u77_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s4_p2_opt2_1", "Semuanya / segala sesuatu", "", R.drawable.art_weather_snow, true),
            PictureOption("u77_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u77_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例如",
        targetPinyin = "lìrú",
        targetTranslation = "Misalnya / contohnya",
        correctAnswer = "Misalnya / contohnya",
        audioToSpeak = "例如",
        pictureOptions = listOf(
            PictureOption("u77_s4_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u77_s4_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s4_p2_q3_pc1_opt3", "Misalnya / contohnya", "", R.drawable.art_expr_hey_oh, true)
        )
    ),
    Exercise(
        id = "u77_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s4_p2_m3_1", "例如", "lìrú", "Misalnya / contohnya"),
            MatchPairItem("u77_s4_p2_m3_2", "例子", "lìzi", "Contoh"),
            MatchPairItem("u77_s4_p2_m3_3", "一切", "yíqiè", "Semuanya / segala sesuatu")
        )
    ),

    Exercise(
        id = "u77_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Contoh",
        sentenceWithBlank = "例子 (________)",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        correctAnswer = "lizi",
        keyboardKeys = listOf("l", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "例子"
    ),

    Exercise(
        id = "u77_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semuanya / segala sesuatu",
        sentenceWithBlank = "一切 (________)",
        targetHanzi = "一切",
        targetPinyin = "yíqiè",
        correctAnswer = "yiqie",
        keyboardKeys = listOf("y", "i", "q", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "一切"
    ),

    Exercise(
        id = "u77_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 水果， 例如 苹果。",
        targetPinyin = "Wǒ xǐhuan shuǐguǒ, lìrú píngguǒ.",
        targetTranslation = "Saya suka buah, misalnya apel.",
        correctAnswer = "Saya suka buah, misalnya apel.",
        audioToSpeak = "我喜欢水果，例如苹果。",
        options = listOf(
            "Saya suka buah, misalnya apel.",
            "Kita perlu membuat ulang rencana ini dari awal.",
            "Tolong jeda sebentar, saya mau istirahat.",
            "Di sini semuanya baik-baik saja."
        )
    ),

    Exercise(
        id = "u77_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 给 我们 讲了 一个 例子。",
        targetPinyin = "Lǎoshī gěi wǒmen jiǎngle yígè lìzi.",
        targetTranslation = "Guru menceritakan sebuah contoh kepada kami.",
        correctAnswer = "Guru menceritakan sebuah contoh kepada kami.",
        illustrationRes = 0,
        audioToSpeak = "老师给我们讲了一个例子。",
        options = listOf(
            "Guru menceritakan sebuah contoh kepada kami.",
            "Adik perempuan sangat ceria.",
            "Guru sering menyemangati saya.",
            "Saya sangat merindukan masa kecil saya."
        )
    ),

    Exercise(
        id = "u77_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka buah, misalnya apel.",
        targetHanzi = "我 喜欢 水果， 例如 苹果。",
        targetPinyin = "Wǒ xǐhuan shuǐguǒ, lìrú píngguǒ.",
        wordChips = listOf("我:Wǒ", "水果，:shuǐguǒ,", "例如:lìrú", "苹果。:píngguǒ.", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,水果，,例如,苹果。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢水果，例如苹果。"
    ),

    Exercise(
        id = "u77_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menceritakan sebuah contoh kepada kami.",
        targetHanzi = "老师 给 我们 讲了 一个 例子。",
        targetPinyin = "Lǎoshī gěi wǒmen jiǎngle yígè lìzi.",
        wordChips = listOf("老师:Lǎoshī", "一个:yígè", "我们:wǒmen", "例子。:lìzi.", "讲了:jiǎngle", "给:gěi"),
        correctAnswer = "老师,给,我们,讲了,一个,例子。",
        audioToSpeak = "老师给我们讲了一个例子。"
    )
)
