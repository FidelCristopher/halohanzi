package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage6Part1Exercises = listOf(
    Exercise(
        id = "u149_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保持原有的风格。",
        targetPinyin = "Bǎochí yuányǒu de fēnggé.",
        targetTranslation = "Pertahankan gaya yang sudah ada semula.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("原有:yuányǒu", "风格。:fēnggé.", "保持:Bǎochí", "的:de"),
        correctAnswer = "保持,原有,的,风格。",
        audioToSpeak = "保持原有的风格。"
    ),
    Exercise(
        id = "u149_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是重要的纪念。",
        targetPinyin = "Zhè shì zhòngyào de jìniàn.",
        targetTranslation = "Ini adalah kenangan yang penting.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "纪念。:jìniàn.", "重要:zhòngyào", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,重要,的,纪念。",
        audioToSpeak = "这是重要的纪念。"
    ),
    Exercise(
        id = "u149_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保持原有的风格。",
        targetPinyin = "Bǎochí yuányǒu de fēnggé.",
        targetTranslation = "Pertahankan gaya yang sudah ada semula.",
        sentenceWithBlank = "____ 原有 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保持:Bǎochí", "风格。:fēnggé.", "原有:yuányǒu", "的:de"),
        correctAnswer = "保持,风格。",
        audioToSpeak = "保持原有的风格。"
    ),
    Exercise(
        id = "u149_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是重要的纪念。",
        targetPinyin = "Zhè shì zhòngyào de jìniàn.",
        targetTranslation = "Ini adalah kenangan yang penting.",
        sentenceWithBlank = "____ 是 重要 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "纪念。:jìniàn.", "的:de", "重要:zhòngyào"),
        correctAnswer = "这,纪念。",
        audioToSpeak = "这是重要的纪念。"
    ),
    Exercise(
        id = "u149_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原有",
        targetPinyin = "yuán yǒu",
        targetTranslation = "Sudah ada semula",
        correctAnswer = "Sudah ada semula",
        audioToSpeak = "原有",
        pictureOptions = listOf(
            PictureOption("u149_s6_p1_opt1_1", "Sudah ada semula", "", R.drawable.art_pos_front, true),
            PictureOption("u149_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u149_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u149_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        targetTranslation = "Tahan lama / langgeng",
        correctAnswer = "Tahan lama / langgeng",
        audioToSpeak = "长久",
        pictureOptions = listOf(
            PictureOption("u149_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u149_s6_p1_opt2_1", "Tahan lama / langgeng", "", R.drawable.art_body_height, true),
            PictureOption("u149_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u149_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念",
        targetPinyin = "jìniàn",
        targetTranslation = "Memperingati / kenangan",
        correctAnswer = "Memperingati / kenangan",
        audioToSpeak = "纪念",
        pictureOptions = listOf(
            PictureOption("u149_s6_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s6_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u149_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s6_p1_q3_pc1_opt4", "Memperingati / kenangan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u149_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s6_p1_m3_1", "原有", "yuán yǒu", "Sudah ada semula"),
            MatchPairItem("u149_s6_p1_m3_2", "长久", "chángjiǔ", "Tahan lama / langgeng"),
            MatchPairItem("u149_s6_p1_m3_3", "纪念", "jìniàn", "Memperingati / kenangan")
        )
    ),

    Exercise(
        id = "u149_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sudah ada semula",
        sentenceWithBlank = "原有 (________)",
        targetHanzi = "原有",
        targetPinyin = "yuán yǒu",
        correctAnswer = "yuanyou",
        keyboardKeys = listOf("y", "u", "a", "n", "o", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "原有"
    ),

    Exercise(
        id = "u149_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahan lama / langgeng",
        sentenceWithBlank = "长久 (________)",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        correctAnswer = "changjiu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "u", "e", "o", "s", "t"),
        audioToSpeak = "长久"
    ),

    Exercise(
        id = "u149_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 原有 的 风格。",
        targetPinyin = "Bǎochí yuányǒu de fēnggé.",
        targetTranslation = "Pertahankan gaya yang sudah ada semula.",
        correctAnswer = "Pertahankan gaya yang sudah ada semula.",
        audioToSpeak = "保持原有的风格。",
        options = listOf(
            "Pertahankan gaya yang sudah ada semula.",
            "Efeknya sangat jelas.",
            "Sebelum beli makanan harus cek kandungannya.",
            "Kemajuannya sangat mencolok."
        )
    ),

    Exercise(
        id = "u149_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 重要 的 纪念。",
        targetPinyin = "Zhè shì zhòngyào de jìniàn.",
        targetTranslation = "Ini adalah kenangan yang penting.",
        correctAnswer = "Ini adalah kenangan yang penting.",
        illustrationRes = 0,
        audioToSpeak = "这是重要的纪念。",
        options = listOf(
            "Ini adalah kenangan yang penting.",
            "Pertahankan gaya yang sudah ada semula.",
            "Semoga persahabatan kalian tahan lama.",
            "Kami berfoto untuk dijadikan kenangan."
        )
    ),

    Exercise(
        id = "u149_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertahankan gaya yang sudah ada semula.",
        targetHanzi = "保持 原有 的 风格。",
        targetPinyin = "Bǎochí yuányǒu de fēnggé.",
        wordChips = listOf("原有:yuányǒu", "风格。:fēnggé.", "保持:Bǎochí", "的:de"),
        correctAnswer = "保持,原有,的,风格。",
        illustrationRes = 0,
        audioToSpeak = "保持原有的风格。"
    ),

    Exercise(
        id = "u149_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah kenangan yang penting.",
        targetHanzi = "这 是 重要 的 纪念。",
        targetPinyin = "Zhè shì zhòngyào de jìniàn.",
        wordChips = listOf("的:de", "纪念。:jìniàn.", "重要:zhòngyào", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,重要,的,纪念。",
        audioToSpeak = "这是重要的纪念。"
    )
)

val bab149Stage6Part2Exercises = listOf(
    Exercise(
        id = "u149_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        targetTranslation = "Tahan lama / langgeng",
        correctAnswer = "Tahan lama / langgeng",
        audioToSpeak = "长久",
        pictureOptions = listOf(
            PictureOption("u149_s6_p2_opt1_1", "Tahan lama / langgeng", "", R.drawable.art_body_height, true),
            PictureOption("u149_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u149_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u149_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪念",
        targetPinyin = "jìniàn",
        targetTranslation = "Memperingati / kenangan",
        correctAnswer = "Memperingati / kenangan",
        audioToSpeak = "纪念",
        pictureOptions = listOf(
            PictureOption("u149_s6_p2_opt2_1", "Memperingati / kenangan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u149_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u149_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u149_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原有",
        targetPinyin = "yuán yǒu",
        targetTranslation = "Sudah ada semula",
        correctAnswer = "Sudah ada semula",
        audioToSpeak = "原有",
        pictureOptions = listOf(
            PictureOption("u149_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s6_p2_q3_pc1_opt2", "Sudah ada semula", "", R.drawable.art_pos_front, true),
            PictureOption("u149_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u149_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s6_p2_m3_1", "原有", "yuán yǒu", "Sudah ada semula"),
            MatchPairItem("u149_s6_p2_m3_2", "长久", "chángjiǔ", "Tahan lama / langgeng"),
            MatchPairItem("u149_s6_p2_m3_3", "纪念", "jìniàn", "Memperingati / kenangan")
        )
    ),

    Exercise(
        id = "u149_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahan lama / langgeng",
        sentenceWithBlank = "长久 (________)",
        targetHanzi = "长久",
        targetPinyin = "chángjiǔ",
        correctAnswer = "changjiu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "u", "e", "o", "s", "t"),
        audioToSpeak = "长久"
    ),

    Exercise(
        id = "u149_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperingati / kenangan",
        sentenceWithBlank = "纪念 (________)",
        targetHanzi = "纪念",
        targetPinyin = "jìniàn",
        correctAnswer = "jinian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "纪念"
    ),

    Exercise(
        id = "u149_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你们 的 友谊 长久。",
        targetPinyin = "Zhù nǐmen de yǒuyì chángjiǔ.",
        targetTranslation = "Semoga persahabatan kalian tahan lama.",
        correctAnswer = "Semoga persahabatan kalian tahan lama.",
        audioToSpeak = "祝你们的友谊长久。",
        options = listOf(
            "Semoga persahabatan kalian tahan lama.",
            "Sebelum beli makanan harus cek kandungannya.",
            "Kemajuannya sangat mencolok.",
            "Distribusi penduduk tidak merata."
        )
    ),

    Exercise(
        id = "u149_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 拍照 留 作 纪念。",
        targetPinyin = "Wǒmen pāizhào liú zuò jìniàn.",
        targetTranslation = "Kami berfoto untuk dijadikan kenangan.",
        correctAnswer = "Kami berfoto untuk dijadikan kenangan.",
        illustrationRes = 0,
        audioToSpeak = "我们拍照留作纪念。",
        options = listOf(
            "Kami berfoto untuk dijadikan kenangan.",
            "Ini adalah kenangan yang penting.",
            "Semoga persahabatan kalian tahan lama.",
            "Kamu bicara begitu terlalu berlebihan."
        )
    ),

    Exercise(
        id = "u149_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga persahabatan kalian tahan lama.",
        targetHanzi = "祝 你们 的 友谊 长久。",
        targetPinyin = "Zhù nǐmen de yǒuyì chángjiǔ.",
        wordChips = listOf("你们:nǐmen", "的:de", "祝:Zhù", "长久。:chángjiǔ.", "友谊:yǒuyì"),
        correctAnswer = "祝,你们,的,友谊,长久。",
        illustrationRes = 0,
        audioToSpeak = "祝你们的友谊长久。"
    ),

    Exercise(
        id = "u149_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berfoto untuk dijadikan kenangan.",
        targetHanzi = "我们 拍照 留 作 纪念。",
        targetPinyin = "Wǒmen pāizhào liú zuò jìniàn.",
        wordChips = listOf("我们:Wǒmen", "纪念。:jìniàn.", "留:liú", "作:zuò", "拍照:pāizhào"),
        correctAnswer = "我们,拍照,留,作,纪念。",
        audioToSpeak = "我们拍照留作纪念。"
    )
)
