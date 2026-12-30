package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage7Part1Exercises = listOf(
    Exercise(
        id = "u117_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个方法很适用。",
        targetPinyin = "Zhège fāngfǎ hěn shìyòng.",
        targetTranslation = "Cara ini sangat cocok.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "方法:fāngfǎ", "很:hěn", "适用。:shìyòng."),
        correctAnswer = "这个,方法,很,适用。",
        audioToSpeak = "这个方法很适用。"
    ),
    Exercise(
        id = "u117_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国文化里有龙。",
        targetPinyin = "Zhōngguó wénhuà lǐ yǒu lóng.",
        targetTranslation = "Dalam budaya Tiongkok ada naga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "中国:Zhōngguó", "有:yǒu", "文化:wénhuà", "龙。:lóng."),
        correctAnswer = "中国,文化,里,有,龙。",
        audioToSpeak = "中国文化里有龙。"
    ),
    Exercise(
        id = "u117_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个方法很适用。",
        targetPinyin = "Zhège fāngfǎ hěn shìyòng.",
        targetTranslation = "Cara ini sangat cocok.",
        sentenceWithBlank = "____ 方法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "适用。:shìyòng.", "方法:fāngfǎ", "很:hěn"),
        correctAnswer = "这个,适用。",
        audioToSpeak = "这个方法很适用。"
    ),
    Exercise(
        id = "u117_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国文化里有龙。",
        targetPinyin = "Zhōngguó wénhuà lǐ yǒu lóng.",
        targetTranslation = "Dalam budaya Tiongkok ada naga.",
        sentenceWithBlank = "____ 文化 里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "龙。:lóng.", "里:lǐ", "有:yǒu"),
        correctAnswer = "中国,龙。",
        audioToSpeak = "中国文化里有龙。"
    ),
    Exercise(
        id = "u117_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适用",
        targetPinyin = "shìyòng",
        targetTranslation = "Cocok / berlaku",
        correctAnswer = "Cocok / berlaku",
        audioToSpeak = "适用",
        pictureOptions = listOf(
            PictureOption("u117_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s7_p1_opt1_1", "Cocok / berlaku", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u117_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u117_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        targetTranslation = "Naga",
        correctAnswer = "Naga",
        audioToSpeak = "龙",
        pictureOptions = listOf(
            PictureOption("u117_s7_p1_opt2_1", "Naga", "", R.drawable.art_gram_future, true),
            PictureOption("u117_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u117_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s7_p1_m3_1", "适用", "shìyòng", "Cocok / berlaku"),
            MatchPairItem("u117_s7_p1_m3_2", "龙", "lóng", "Naga")
        )
    ),

    Exercise(
        id = "u117_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cocok / berlaku",
        sentenceWithBlank = "适用 (________)",
        targetHanzi = "适用",
        targetPinyin = "shìyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "适用"
    ),

    Exercise(
        id = "u117_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naga",
        sentenceWithBlank = "龙 (________)",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        correctAnswer = "long",
        keyboardKeys = listOf("l", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "m"),
        audioToSpeak = "龙"
    ),

    Exercise(
        id = "u117_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 方法 很 适用。",
        targetPinyin = "Zhège fāngfǎ hěn shìyòng.",
        targetTranslation = "Cara ini sangat cocok.",
        correctAnswer = "Cara ini sangat cocok.",
        audioToSpeak = "这个方法很适用。",
        options = listOf(
            "Cara ini sangat cocok.",
            "Tolong masukkan buku-buku ini ke dalam lemari.",
            "Kamarnya sangat rapi.",
            "Semuanya sudah datang lengkap."
        )
    ),

    Exercise(
        id = "u117_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 文化 里 有 龙。",
        targetPinyin = "Zhōngguó wénhuà lǐ yǒu lóng.",
        targetTranslation = "Dalam budaya Tiongkok ada naga.",
        correctAnswer = "Dalam budaya Tiongkok ada naga.",
        illustrationRes = 0,
        audioToSpeak = "中国文化里有龙。",
        options = listOf(
            "Dalam budaya Tiongkok ada naga.",
            "Sekolah ini menggunakan metode baru.",
            "Cara ini sangat cocok.",
            "Buku ini sangat cocok untuk dibaca anak-anak."
        )
    ),

    Exercise(
        id = "u117_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cara ini sangat cocok.",
        targetHanzi = "这个 方法 很 适用。",
        targetPinyin = "Zhège fāngfǎ hěn shìyòng.",
        wordChips = listOf("这个:Zhège", "方法:fāngfǎ", "很:hěn", "适用。:shìyòng."),
        correctAnswer = "这个,方法,很,适用。",
        illustrationRes = 0,
        audioToSpeak = "这个方法很适用。"
    ),

    Exercise(
        id = "u117_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam budaya Tiongkok ada naga.",
        targetHanzi = "中国 文化 里 有 龙。",
        targetPinyin = "Zhōngguó wénhuà lǐ yǒu lóng.",
        wordChips = listOf("里:lǐ", "中国:Zhōngguó", "有:yǒu", "文化:wénhuà", "龙。:lóng."),
        correctAnswer = "中国,文化,里,有,龙。",
        audioToSpeak = "中国文化里有龙。"
    )
)

val bab117Stage7Part2Exercises = listOf(
    Exercise(
        id = "u117_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        targetTranslation = "Naga",
        correctAnswer = "Naga",
        audioToSpeak = "龙",
        pictureOptions = listOf(
            PictureOption("u117_s7_p2_opt1_1", "Naga", "", R.drawable.art_hobby_painting, true),
            PictureOption("u117_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u117_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u117_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适用",
        targetPinyin = "shìyòng",
        targetTranslation = "Cocok / berlaku",
        correctAnswer = "Cocok / berlaku",
        audioToSpeak = "适用",
        pictureOptions = listOf(
            PictureOption("u117_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s7_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s7_p2_q2_pc1_opt4", "Cocok / berlaku", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u117_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s7_p2_m2_1", "适用", "shìyòng", "Cocok / berlaku"),
            MatchPairItem("u117_s7_p2_m2_2", "龙", "lóng", "Naga")
        )
    ),

    Exercise(
        id = "u117_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naga",
        sentenceWithBlank = "龙 (________)",
        targetHanzi = "龙",
        targetPinyin = "lóng",
        correctAnswer = "long",
        keyboardKeys = listOf("l", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "m"),
        audioToSpeak = "龙"
    ),

    Exercise(
        id = "u117_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 很 适用 孩子 阅读。",
        targetPinyin = "Zhèběn shū hěn shìyòng háizi yuèdú.",
        targetTranslation = "Buku ini sangat cocok untuk dibaca anak-anak.",
        correctAnswer = "Buku ini sangat cocok untuk dibaca anak-anak.",
        audioToSpeak = "这本书很适用孩子阅读。",
        options = listOf(
            "Buku ini sangat cocok untuk dibaca anak-anak.",
            "Kamarnya sangat rapi.",
            "Semuanya sudah datang lengkap.",
            "Saya menunggunya satu jam penuh."
        )
    ),

    Exercise(
        id = "u117_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 画 了 一条 漂亮的 龙。",
        targetPinyin = "Dìdi huà le yìtiáo piàoliangde lóng.",
        targetTranslation = "Adik laki-laki menggambar seekor naga yang indah.",
        correctAnswer = "Adik laki-laki menggambar seekor naga yang indah.",
        illustrationRes = 0,
        audioToSpeak = "弟弟画了一条漂亮的龙。",
        options = listOf(
            "Adik laki-laki menggambar seekor naga yang indah.",
            "Cara ini sangat cocok.",
            "Dalam budaya Tiongkok ada naga.",
            "Buku ini sangat cocok untuk dibaca anak-anak."
        )
    ),

    Exercise(
        id = "u117_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini sangat cocok untuk dibaca anak-anak.",
        targetHanzi = "这本 书 很 适用 孩子 阅读。",
        targetPinyin = "Zhèběn shū hěn shìyòng háizi yuèdú.",
        wordChips = listOf("阅读。:yuèdú.", "孩子:háizi", "适用:shìyòng", "这本:Zhèběn", "很:hěn", "书:shū"),
        correctAnswer = "这本,书,很,适用,孩子,阅读。",
        illustrationRes = 0,
        audioToSpeak = "这本书很适用孩子阅读。"
    ),

    Exercise(
        id = "u117_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki menggambar seekor naga yang indah.",
        targetHanzi = "弟弟 画 了 一条 漂亮的 龙。",
        targetPinyin = "Dìdi huà le yìtiáo piàoliangde lóng.",
        wordChips = listOf("漂亮的:piàoliangde", "画:huà", "了:le", "一条:yìtiáo", "龙。:lóng.", "弟弟:Dìdi"),
        correctAnswer = "弟弟,画,了,一条,漂亮的,龙。",
        audioToSpeak = "弟弟画了一条漂亮的龙。"
    )
)
