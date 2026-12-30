package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage7Part1Exercises = listOf(
    Exercise(
        id = "u154_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "市场需求很大。",
        targetPinyin = "Shìchǎng xūqiú hěn dà.",
        targetTranslation = "Permintaan pasar sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("需求:xūqiú", "很:hěn", "市场:Shìchǎng", "大。:dà."),
        correctAnswer = "市场,需求,很,大。",
        audioToSpeak = "市场需求很大。"
    ),
    Exercise(
        id = "u154_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的鼠标坏了。",
        targetPinyin = "Wǒ de shǔbiāo huài le.",
        targetTranslation = "Tetikus saya rusak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "的:de", "坏:huài", "鼠标:shǔbiāo", "了。:le."),
        correctAnswer = "我,的,鼠标,坏,了。",
        audioToSpeak = "我的鼠标坏了。"
    ),
    Exercise(
        id = "u154_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "市场需求很大。",
        targetPinyin = "Shìchǎng xūqiú hěn dà.",
        targetTranslation = "Permintaan pasar sangat besar.",
        sentenceWithBlank = "____ 需求 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("市场:Shìchǎng", "大。:dà.", "需求:xūqiú", "很:hěn"),
        correctAnswer = "市场,大。",
        audioToSpeak = "市场需求很大。"
    ),
    Exercise(
        id = "u154_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的鼠标坏了。",
        targetPinyin = "Wǒ de shǔbiāo huài le.",
        targetTranslation = "Tetikus saya rusak.",
        sentenceWithBlank = "____ 的 鼠标 坏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "的:de", "坏:huài"),
        correctAnswer = "我,了。",
        audioToSpeak = "我的鼠标坏了。"
    ),
    Exercise(
        id = "u154_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需求",
        targetPinyin = "xūqiú",
        targetTranslation = "Kebutuhan / permintaan",
        correctAnswer = "Kebutuhan / permintaan",
        audioToSpeak = "需求",
        pictureOptions = listOf(
            PictureOption("u154_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s7_p1_opt1_1", "Kebutuhan / permintaan", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u154_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        targetTranslation = "Tetikus / mouse",
        correctAnswer = "Tetikus / mouse",
        audioToSpeak = "鼠标",
        pictureOptions = listOf(
            PictureOption("u154_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s7_p1_opt2_1", "Tetikus / mouse", "", R.drawable.art_nature_bird, true),
            PictureOption("u154_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u154_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s7_p1_m3_1", "需求", "xūqiú", "Kebutuhan / permintaan"),
            MatchPairItem("u154_s7_p1_m3_2", "鼠标", "shǔbiāo", "Tetikus / mouse")
        )
    ),

    Exercise(
        id = "u154_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebutuhan / permintaan",
        sentenceWithBlank = "需求 (________)",
        targetHanzi = "需求",
        targetPinyin = "xūqiú",
        correctAnswer = "xuqiu",
        keyboardKeys = listOf("x", "u", "q", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "需求"
    ),

    Exercise(
        id = "u154_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tetikus / mouse",
        sentenceWithBlank = "鼠标 (________)",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        correctAnswer = "shubiao",
        keyboardKeys = listOf("s", "h", "u", "b", "i", "a", "o", "e", "n", "g", "t", "l"),
        audioToSpeak = "鼠标"
    ),

    Exercise(
        id = "u154_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市场 需求 很 大。",
        targetPinyin = "Shìchǎng xūqiú hěn dà.",
        targetTranslation = "Permintaan pasar sangat besar.",
        correctAnswer = "Permintaan pasar sangat besar.",
        audioToSpeak = "市场需求很大。",
        options = listOf(
            "Permintaan pasar sangat besar.",
            "Dia adalah seorang atlet yang unggul.",
            "Saya sudah mendapat sertifikat kelulusan.",
            "Tiga tambah dua sama dengan lima."
        )
    ),

    Exercise(
        id = "u154_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 的 鼠标 坏 了。",
        targetPinyin = "Wǒ de shǔbiāo huài le.",
        targetTranslation = "Tetikus saya rusak.",
        correctAnswer = "Tetikus saya rusak.",
        illustrationRes = 0,
        audioToSpeak = "我的鼠标坏了。",
        options = listOf(
            "Tetikus saya rusak.",
            "Barisan antreannya sudah sangat panjang.",
            "Permintaan pasar sangat besar.",
            "Kita harus memahami kebutuhan nyata pelanggan."
        )
    ),

    Exercise(
        id = "u154_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permintaan pasar sangat besar.",
        targetHanzi = "市场 需求 很 大。",
        targetPinyin = "Shìchǎng xūqiú hěn dà.",
        wordChips = listOf("需求:xūqiú", "很:hěn", "市场:Shìchǎng", "大。:dà."),
        correctAnswer = "市场,需求,很,大。",
        illustrationRes = 0,
        audioToSpeak = "市场需求很大。"
    ),

    Exercise(
        id = "u154_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetikus saya rusak.",
        targetHanzi = "我 的 鼠标 坏 了。",
        targetPinyin = "Wǒ de shǔbiāo huài le.",
        wordChips = listOf("我:Wǒ", "的:de", "坏:huài", "鼠标:shǔbiāo", "了。:le."),
        correctAnswer = "我,的,鼠标,坏,了。",
        audioToSpeak = "我的鼠标坏了。"
    )
)

val bab154Stage7Part2Exercises = listOf(
    Exercise(
        id = "u154_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        targetTranslation = "Tetikus / mouse",
        correctAnswer = "Tetikus / mouse",
        audioToSpeak = "鼠标",
        pictureOptions = listOf(
            PictureOption("u154_s7_p2_opt1_1", "Tetikus / mouse", "", R.drawable.art_nature_bird, true),
            PictureOption("u154_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u154_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u154_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需求",
        targetPinyin = "xūqiú",
        targetTranslation = "Kebutuhan / permintaan",
        correctAnswer = "Kebutuhan / permintaan",
        audioToSpeak = "需求",
        pictureOptions = listOf(
            PictureOption("u154_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s7_p2_q2_pc1_opt3", "Kebutuhan / permintaan", "", R.drawable.art_food_noodles, true),
            PictureOption("u154_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u154_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s7_p2_m2_1", "需求", "xūqiú", "Kebutuhan / permintaan"),
            MatchPairItem("u154_s7_p2_m2_2", "鼠标", "shǔbiāo", "Tetikus / mouse")
        )
    ),

    Exercise(
        id = "u154_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tetikus / mouse",
        sentenceWithBlank = "鼠标 (________)",
        targetHanzi = "鼠标",
        targetPinyin = "shǔbiāo",
        correctAnswer = "shubiao",
        keyboardKeys = listOf("s", "h", "u", "b", "i", "a", "o", "e", "n", "g", "t", "l"),
        audioToSpeak = "鼠标"
    ),

    Exercise(
        id = "u154_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 了解 客户 真实 需求。",
        targetPinyin = "Wǒmen yào liǎojiě kèhù zhēnshí xūqiú.",
        targetTranslation = "Kita harus memahami kebutuhan nyata pelanggan.",
        correctAnswer = "Kita harus memahami kebutuhan nyata pelanggan.",
        audioToSpeak = "我们要了解客户真实需求。",
        options = listOf(
            "Kita harus memahami kebutuhan nyata pelanggan.",
            "Saya sudah mendapat sertifikat kelulusan.",
            "Tiga tambah dua sama dengan lima.",
            "Saranmu sangat bernilai untuk dijadikan rujukan."
        )
    ),

    Exercise(
        id = "u154_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 刚 买了 一个 无线 鼠标。",
        targetPinyin = "Wǒ gāng mǎile yígè wúxiàn shǔbiāo.",
        targetTranslation = "Saya baru saja membeli sebuah tetikus nirkabel.",
        correctAnswer = "Saya baru saja membeli sebuah tetikus nirkabel.",
        illustrationRes = 0,
        audioToSpeak = "我刚买了一个无线鼠标。",
        options = listOf(
            "Saya baru saja membeli sebuah tetikus nirkabel.",
            "Permintaan pasar sangat besar.",
            "Tetikus saya rusak.",
            "Kita harus memahami kebutuhan nyata pelanggan."
        )
    ),

    Exercise(
        id = "u154_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memahami kebutuhan nyata pelanggan.",
        targetHanzi = "我们 要 了解 客户 真实 需求。",
        targetPinyin = "Wǒmen yào liǎojiě kèhù zhēnshí xūqiú.",
        wordChips = listOf("要:yào", "需求。:xūqiú.", "客户:kèhù", "真实:zhēnshí", "了解:liǎojiě", "我们:Wǒmen"),
        correctAnswer = "我们,要,了解,客户,真实,需求。",
        illustrationRes = 0,
        audioToSpeak = "我们要了解客户真实需求。"
    ),

    Exercise(
        id = "u154_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru saja membeli sebuah tetikus nirkabel.",
        targetHanzi = "我 刚 买了 一个 无线 鼠标。",
        targetPinyin = "Wǒ gāng mǎile yígè wúxiàn shǔbiāo.",
        wordChips = listOf("鼠标。:shǔbiāo.", "一个:yígè", "我:Wǒ", "买了:mǎile", "刚:gāng", "无线:wúxiàn"),
        correctAnswer = "我,刚,买了,一个,无线,鼠标。",
        audioToSpeak = "我刚买了一个无线鼠标。"
    )
)
