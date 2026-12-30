package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage1Part1Exercises = listOf(
    Exercise(
        id = "u95_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要保护动物。",
        targetPinyin = "Wǒmen yào bǎohù dòngwù.",
        targetTranslation = "Kita harus melindungi hewan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "动物。:dòngwù.", "保护:bǎohù", "要:yào"),
        correctAnswer = "我们,要,保护,动物。",
        audioToSpeak = "我们要保护动物。"
    ),
    Exercise(
        id = "u95_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家要节约用水。",
        targetPinyin = "Dàjiā yào jiéyuē yòng shuǐ.",
        targetTranslation = "Semua orang harus menghemat penggunaan air.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "大家:Dàjiā", "节约:jiéyuē", "水。:shuǐ.", "用:yòng"),
        correctAnswer = "大家,要,节约,用,水。",
        audioToSpeak = "大家要节约用水。"
    ),
    Exercise(
        id = "u95_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要保护动物。",
        targetPinyin = "Wǒmen yào bǎohù dòngwù.",
        targetTranslation = "Kita harus melindungi hewan.",
        sentenceWithBlank = "____ 要 保护 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "动物。:dòngwù.", "保护:bǎohù", "要:yào"),
        correctAnswer = "我们,动物。",
        audioToSpeak = "我们要保护动物。"
    ),
    Exercise(
        id = "u95_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家要节约用水。",
        targetPinyin = "Dàjiā yào jiéyuē yòng shuǐ.",
        targetTranslation = "Semua orang harus menghemat penggunaan air.",
        sentenceWithBlank = "____ 要 节约 用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "水。:shuǐ.", "要:yào", "节约:jiéyuē"),
        correctAnswer = "大家,水。",
        audioToSpeak = "大家要节约用水。"
    ),
    Exercise(
        id = "u95_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保护",
        targetPinyin = "bǎohù",
        targetTranslation = "Melindungi",
        correctAnswer = "Melindungi",
        audioToSpeak = "保护",
        pictureOptions = listOf(
            PictureOption("u95_s1_p1_opt1_1", "Melindungi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u95_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u95_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        targetTranslation = "Ramah lingkungan",
        correctAnswer = "Ramah lingkungan",
        audioToSpeak = "环保",
        pictureOptions = listOf(
            PictureOption("u95_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u95_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s1_p1_opt2_1", "Ramah lingkungan", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u95_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节约",
        targetPinyin = "jiéyuē",
        targetTranslation = "Menghemat",
        correctAnswer = "Menghemat",
        audioToSpeak = "节约",
        pictureOptions = listOf(
            PictureOption("u95_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u95_s1_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u95_s1_p1_q3_pc1_opt4", "Menghemat", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u95_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p1_m3_1", "保护", "bǎohù", "Melindungi"),
            MatchPairItem("u95_s1_p1_m3_2", "环保", "huánbǎo", "Ramah lingkungan"),
            MatchPairItem("u95_s1_p1_m3_3", "节约", "jiéyuē", "Menghemat")
        )
    ),

    Exercise(
        id = "u95_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melindungi",
        sentenceWithBlank = "保护 (________)",
        targetHanzi = "保护",
        targetPinyin = "bǎohù",
        correctAnswer = "baohu",
        keyboardKeys = listOf("b", "a", "o", "h", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "保护"
    ),

    Exercise(
        id = "u95_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramah lingkungan",
        sentenceWithBlank = "环保 (________)",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        correctAnswer = "huanbao",
        keyboardKeys = listOf("h", "u", "a", "n", "b", "o", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "环保"
    ),

    Exercise(
        id = "u95_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 保护 动物。",
        targetPinyin = "Wǒmen yào bǎohù dòngwù.",
        targetTranslation = "Kita harus melindungi hewan.",
        correctAnswer = "Kita harus melindungi hewan.",
        audioToSpeak = "我们要保护动物。",
        options = listOf(
            "Kita harus melindungi hewan.",
            "Nenek suka menanam bunga.",
            "Di atas meja ada bunga segar.",
            "Di dalam taman ada banyak tumbuhan hijau."
        )
    ),

    Exercise(
        id = "u95_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 要 节约 用 水。",
        targetPinyin = "Dàjiā yào jiéyuē yòng shuǐ.",
        targetTranslation = "Semua orang harus menghemat penggunaan air.",
        correctAnswer = "Semua orang harus menghemat penggunaan air.",
        illustrationRes = 0,
        audioToSpeak = "大家要节约用水。",
        options = listOf(
            "Semua orang harus menghemat penggunaan air.",
            "Di dalam taman ada banyak tumbuhan hijau.",
            "Saya memberi ibu seikat bunga segar.",
            "Di musim gugur daun berubah menjadi kuning."
        )
    ),

    Exercise(
        id = "u95_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus melindungi hewan.",
        targetHanzi = "我们 要 保护 动物。",
        targetPinyin = "Wǒmen yào bǎohù dòngwù.",
        wordChips = listOf("我们:Wǒmen", "动物。:dòngwù.", "保护:bǎohù", "要:yào"),
        correctAnswer = "我们,要,保护,动物。",
        illustrationRes = 0,
        audioToSpeak = "我们要保护动物。"
    ),

    Exercise(
        id = "u95_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang harus menghemat penggunaan air.",
        targetHanzi = "大家 要 节约 用 水。",
        targetPinyin = "Dàjiā yào jiéyuē yòng shuǐ.",
        wordChips = listOf("要:yào", "大家:Dàjiā", "节约:jiéyuē", "水。:shuǐ.", "用:yòng"),
        correctAnswer = "大家,要,节约,用,水。",
        audioToSpeak = "大家要节约用水。"
    )
)

val bab95Stage1Part2Exercises = listOf(
    Exercise(
        id = "u95_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        targetTranslation = "Ramah lingkungan",
        correctAnswer = "Ramah lingkungan",
        audioToSpeak = "环保",
        pictureOptions = listOf(
            PictureOption("u95_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s1_p2_opt1_1", "Ramah lingkungan", "", R.drawable.art_eco_recycle, true),
            PictureOption("u95_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u95_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u95_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节约",
        targetPinyin = "jiéyuē",
        targetTranslation = "Menghemat",
        correctAnswer = "Menghemat",
        audioToSpeak = "节约",
        pictureOptions = listOf(
            PictureOption("u95_s1_p2_opt2_1", "Menghemat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u95_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u95_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u95_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保护",
        targetPinyin = "bǎohù",
        targetTranslation = "Melindungi",
        correctAnswer = "Melindungi",
        audioToSpeak = "保护",
        pictureOptions = listOf(
            PictureOption("u95_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u95_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s1_p2_q3_pc1_opt3", "Melindungi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u95_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u95_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s1_p2_m3_1", "保护", "bǎohù", "Melindungi"),
            MatchPairItem("u95_s1_p2_m3_2", "环保", "huánbǎo", "Ramah lingkungan"),
            MatchPairItem("u95_s1_p2_m3_3", "节约", "jiéyuē", "Menghemat")
        )
    ),

    Exercise(
        id = "u95_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramah lingkungan",
        sentenceWithBlank = "环保 (________)",
        targetHanzi = "环保",
        targetPinyin = "huánbǎo",
        correctAnswer = "huanbao",
        keyboardKeys = listOf("h", "u", "a", "n", "b", "o", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "环保"
    ),

    Exercise(
        id = "u95_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghemat",
        sentenceWithBlank = "节约 (________)",
        targetHanzi = "节约",
        targetPinyin = "jiéyuē",
        correctAnswer = "jieyue",
        keyboardKeys = listOf("j", "i", "e", "y", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "节约"
    ),

    Exercise(
        id = "u95_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "骑 自行车 出门 很 环保。",
        targetPinyin = "Qí zìxíngchē chūmén hěn huánbǎo.",
        targetTranslation = "Naik sepeda saat keluar sangat ramah lingkungan.",
        correctAnswer = "Naik sepeda saat keluar sangat ramah lingkungan.",
        audioToSpeak = "骑自行车出门很环保。",
        options = listOf(
            "Naik sepeda saat keluar sangat ramah lingkungan.",
            "Di atas meja ada bunga segar.",
            "Di dalam taman ada banyak tumbuhan hijau.",
            "Saya memberi ibu seikat bunga segar."
        )
    ),

    Exercise(
        id = "u95_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 人 都 应该 保护 环境。",
        targetPinyin = "Měige rén dōu yīnggāi bǎohù huánjìng.",
        targetTranslation = "Setiap orang seharusnya melindungi lingkungan.",
        correctAnswer = "Setiap orang seharusnya melindungi lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "每个人都应该保护环境。",
        options = listOf(
            "Setiap orang seharusnya melindungi lingkungan.",
            "Saya memberi ibu seikat bunga segar.",
            "Di musim gugur daun berubah menjadi kuning.",
            "Ayah membeli daun teh baru."
        )
    ),

    Exercise(
        id = "u95_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik sepeda saat keluar sangat ramah lingkungan.",
        targetHanzi = "骑 自行车 出门 很 环保。",
        targetPinyin = "Qí zìxíngchē chūmén hěn huánbǎo.",
        wordChips = listOf("出门:chūmén", "骑:Qí", "自行车:zìxíngchē", "很:hěn", "环保。:huánbǎo."),
        correctAnswer = "骑,自行车,出门,很,环保。",
        illustrationRes = 0,
        audioToSpeak = "骑自行车出门很环保。"
    ),

    Exercise(
        id = "u95_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang seharusnya melindungi lingkungan.",
        targetHanzi = "每个 人 都 应该 保护 环境。",
        targetPinyin = "Měige rén dōu yīnggāi bǎohù huánjìng.",
        wordChips = listOf("环境。:huánjìng.", "保护:bǎohù", "应该:yīnggāi", "都:dōu", "人:rén", "每个:Měige"),
        correctAnswer = "每个,人,都,应该,保护,环境。",
        audioToSpeak = "每个人都应该保护环境。"
    )
)
