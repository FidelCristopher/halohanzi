package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage1Part1Exercises = listOf(
    Exercise(
        id = "u130_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早餐要有营养。",
        targetPinyin = "Zǎocān yào yǒu yíngyǎng.",
        targetTranslation = "Sarapan harus bergizi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "早餐:Zǎocān", "要:yào", "营养。:yíngyǎng."),
        correctAnswer = "早餐,要,有,营养。",
        audioToSpeak = "早餐要有营养。"
    ),
    Exercise(
        id = "u130_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "散步有助于消化。",
        targetPinyin = "Sànbù yǒuzhùyú xiāohuà.",
        targetTranslation = "Jalan santai membantu pencernaan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("散步:Sànbù", "消化。:xiāohuà.", "有助于:yǒuzhùyú"),
        correctAnswer = "散步,有助于,消化。",
        audioToSpeak = "散步有助于消化。"
    ),
    Exercise(
        id = "u130_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早餐要有营养。",
        targetPinyin = "Zǎocān yào yǒu yíngyǎng.",
        targetTranslation = "Sarapan harus bergizi.",
        sentenceWithBlank = "____ 要 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早餐:Zǎocān", "营养。:yíngyǎng.", "有:yǒu", "要:yào"),
        correctAnswer = "早餐,营养。",
        audioToSpeak = "早餐要有营养。"
    ),
    Exercise(
        id = "u130_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "散步有助于消化。",
        targetPinyin = "Sànbù yǒuzhùyú xiāohuà.",
        targetTranslation = "Jalan santai membantu pencernaan.",
        sentenceWithBlank = "____ 有助于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("散步:Sànbù", "消化。:xiāohuà.", "有助于:yǒuzhùyú", "有:yǒu"),
        correctAnswer = "散步,消化。",
        audioToSpeak = "散步有助于消化。"
    ),
    Exercise(
        id = "u130_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营养",
        targetPinyin = "yíngyǎng",
        targetTranslation = "nutrisi, gizi",
        correctAnswer = "nutrisi, gizi",
        audioToSpeak = "营养",
        pictureOptions = listOf(
            PictureOption("u130_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s1_p1_opt1_1", "nutrisi, gizi", "", R.drawable.art_work_office, true),
            PictureOption("u130_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u130_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        targetTranslation = "mencerna",
        correctAnswer = "mencerna",
        audioToSpeak = "消化",
        pictureOptions = listOf(
            PictureOption("u130_s1_p1_opt2_1", "mencerna", "", R.drawable.art_etq_bow, true),
            PictureOption("u130_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u130_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u130_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸收",
        targetPinyin = "xīshōu",
        targetTranslation = "menyerap",
        correctAnswer = "menyerap",
        audioToSpeak = "吸收",
        pictureOptions = listOf(
            PictureOption("u130_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u130_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u130_s1_p1_q3_pc1_opt2", "menyerap", "", R.drawable.art_yuan_currency, true),
            PictureOption("u130_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u130_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s1_p1_m3_1", "营养", "yíngyǎng", "nutrisi, gizi"),
            MatchPairItem("u130_s1_p1_m3_2", "消化", "xiāohuà", "mencerna"),
            MatchPairItem("u130_s1_p1_m3_3", "吸收", "xīshōu", "menyerap")
        )
    ),

    Exercise(
        id = "u130_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nutrisi, gizi",
        sentenceWithBlank = "营养 (________)",
        targetHanzi = "营养",
        targetPinyin = "yíngyǎng",
        correctAnswer = "yingyang",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "营养"
    ),

    Exercise(
        id = "u130_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerna",
        sentenceWithBlank = "消化 (________)",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "消化"
    ),

    Exercise(
        id = "u130_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早餐 要 有 营养。",
        targetPinyin = "Zǎocān yào yǒu yíngyǎng.",
        targetTranslation = "Sarapan harus bergizi.",
        correctAnswer = "Sarapan harus bergizi.",
        audioToSpeak = "早餐要有营养。",
        options = listOf(
            "Sarapan harus bergizi.",
            "Bangun pagi menghirup udara segar.",
            "Tolong beri saya satu sedotan.",
            "Banyak orang berlari di lintasan pada pagi hari."
        )
    ),

    Exercise(
        id = "u130_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "散步 有助于 消化。",
        targetPinyin = "Sànbù yǒuzhùyú xiāohuà.",
        targetTranslation = "Jalan santai membantu pencernaan.",
        correctAnswer = "Jalan santai membantu pencernaan.",
        illustrationRes = 0,
        audioToSpeak = "散步有助于消化。",
        options = listOf(
            "Jalan santai membantu pencernaan.",
            "Banyak orang berlari di lintasan pada pagi hari.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Teh segelas ini terlalu pekat."
        )
    ),

    Exercise(
        id = "u130_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sarapan harus bergizi.",
        targetHanzi = "早餐 要 有 营养。",
        targetPinyin = "Zǎocān yào yǒu yíngyǎng.",
        wordChips = listOf("有:yǒu", "早餐:Zǎocān", "要:yào", "营养。:yíngyǎng."),
        correctAnswer = "早餐,要,有,营养。",
        illustrationRes = 0,
        audioToSpeak = "早餐要有营养。"
    ),

    Exercise(
        id = "u130_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan santai membantu pencernaan.",
        targetHanzi = "散步 有助于 消化。",
        targetPinyin = "Sànbù yǒuzhùyú xiāohuà.",
        wordChips = listOf("散步:Sànbù", "消化。:xiāohuà.", "有助于:yǒuzhùyú"),
        correctAnswer = "散步,有助于,消化。",
        audioToSpeak = "散步有助于消化。"
    )
)

val bab130Stage1Part2Exercises = listOf(
    Exercise(
        id = "u130_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        targetTranslation = "mencerna",
        correctAnswer = "mencerna",
        audioToSpeak = "消化",
        pictureOptions = listOf(
            PictureOption("u130_s1_p2_opt1_1", "mencerna", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u130_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u130_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u130_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸收",
        targetPinyin = "xīshōu",
        targetTranslation = "menyerap",
        correctAnswer = "menyerap",
        audioToSpeak = "吸收",
        pictureOptions = listOf(
            PictureOption("u130_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u130_s1_p2_opt2_1", "menyerap", "", R.drawable.art_yuan_currency, true),
            PictureOption("u130_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u130_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u130_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "营养",
        targetPinyin = "yíngyǎng",
        targetTranslation = "nutrisi, gizi",
        correctAnswer = "nutrisi, gizi",
        audioToSpeak = "营养",
        pictureOptions = listOf(
            PictureOption("u130_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s1_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s1_p2_q3_pc1_opt4", "nutrisi, gizi", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u130_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s1_p2_m3_1", "营养", "yíngyǎng", "nutrisi, gizi"),
            MatchPairItem("u130_s1_p2_m3_2", "消化", "xiāohuà", "mencerna"),
            MatchPairItem("u130_s1_p2_m3_3", "吸收", "xīshōu", "menyerap")
        )
    ),

    Exercise(
        id = "u130_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerna",
        sentenceWithBlank = "消化 (________)",
        targetHanzi = "消化",
        targetPinyin = "xiāohuà",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "消化"
    ),

    Exercise(
        id = "u130_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerap",
        sentenceWithBlank = "吸收 (________)",
        targetHanzi = "吸收",
        targetPinyin = "xīshōu",
        correctAnswer = "xishou",
        keyboardKeys = listOf("x", "i", "s", "h", "o", "u", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "吸收"
    ),

    Exercise(
        id = "u130_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "植物 通过 叶子 吸收 阳光。",
        targetPinyin = "Zhíwù tōngguò yèzi xīshōu yángguāng.",
        targetTranslation = "Tumbuhan menyerap sinar matahari melalui daun.",
        correctAnswer = "Tumbuhan menyerap sinar matahari melalui daun.",
        audioToSpeak = "植物通过叶子吸收阳光。",
        options = listOf(
            "Tumbuhan menyerap sinar matahari melalui daun.",
            "Tolong beri saya satu sedotan.",
            "Banyak orang berlari di lintasan pada pagi hari.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks."
        )
    ),

    Exercise(
        id = "u130_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "细嚼慢咽 能让 身体 更好 吸收 营养。",
        targetPinyin = "Xìjiáomànyàn néngràng shēntǐ gènghǎo xīshōu yíngyǎng.",
        targetTranslation = "Mengunyah pelan membuat tubuh lebih baik menyerap nutrisi.",
        correctAnswer = "Mengunyah pelan membuat tubuh lebih baik menyerap nutrisi.",
        illustrationRes = 0,
        audioToSpeak = "细嚼慢咽能让身体更好吸收营养。",
        options = listOf(
            "Mengunyah pelan membuat tubuh lebih baik menyerap nutrisi.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Teh segelas ini terlalu pekat.",
            "Kami menikmati waktu akhir pekan."
        )
    ),

    Exercise(
        id = "u130_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tumbuhan menyerap sinar matahari melalui daun.",
        targetHanzi = "植物 通过 叶子 吸收 阳光。",
        targetPinyin = "Zhíwù tōngguò yèzi xīshōu yángguāng.",
        wordChips = listOf("植物:Zhíwù", "阳光。:yángguāng.", "通过:tōngguò", "叶子:yèzi", "吸收:xīshōu"),
        correctAnswer = "植物,通过,叶子,吸收,阳光。",
        illustrationRes = 0,
        audioToSpeak = "植物通过叶子吸收阳光。"
    ),

    Exercise(
        id = "u130_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengunyah pelan membuat tubuh lebih baik menyerap nutrisi.",
        targetHanzi = "细嚼慢咽 能让 身体 更好 吸收 营养。",
        targetPinyin = "Xìjiáomànyàn néngràng shēntǐ gènghǎo xīshōu yíngyǎng.",
        wordChips = listOf("更好:gènghǎo", "身体:shēntǐ", "细嚼慢咽:Xìjiáomànyàn", "吸收:xīshōu", "营养。:yíngyǎng.", "能让:néngràng"),
        correctAnswer = "细嚼慢咽,能让,身体,更好,吸收,营养。",
        audioToSpeak = "细嚼慢咽能让身体更好吸收营养。"
    )
)
