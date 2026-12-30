package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage4Part1Exercises = listOf(
    Exercise(
        id = "u94_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天上有很多白云。",
        targetPinyin = "Tiānshang yǒu hěnduō bái yún.",
        targetTranslation = "Di langit ada banyak awan putih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多:hěnduō", "天上:Tiānshang", "云。:yún.", "白:bái", "有:yǒu"),
        correctAnswer = "天上,有,很多,白,云。",
        audioToSpeak = "天上有很多白云。"
    ),
    Exercise(
        id = "u94_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们爱大自然。",
        targetPinyin = "Wǒmen ài dàzìrán.",
        targetTranslation = "Kami mencintai alam semesta.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "爱:ài", "大自然。:dàzìrán."),
        correctAnswer = "我们,爱,大自然。",
        audioToSpeak = "我们爱大自然。"
    ),
    Exercise(
        id = "u94_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天上有很多白云。",
        targetPinyin = "Tiānshang yǒu hěnduō bái yún.",
        targetTranslation = "Di langit ada banyak awan putih.",
        sentenceWithBlank = "____ 有 很多 白 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天上:Tiānshang", "云。:yún.", "很多:hěnduō", "白:bái"),
        correctAnswer = "天上,云。",
        audioToSpeak = "天上有很多白云。"
    ),
    Exercise(
        id = "u94_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们爱大自然。",
        targetPinyin = "Wǒmen ài dàzìrán.",
        targetTranslation = "Kami mencintai alam semesta.",
        sentenceWithBlank = "____ 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "大自然。:dàzìrán.", "爱:ài", "很多:hěnduō"),
        correctAnswer = "我们,大自然。",
        audioToSpeak = "我们爱大自然。"
    ),
    Exercise(
        id = "u94_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大自然",
        targetPinyin = "dàzìrán",
        targetTranslation = "Alam semesta",
        correctAnswer = "Alam semesta",
        audioToSpeak = "大自然",
        pictureOptions = listOf(
            PictureOption("u94_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u94_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u94_s4_p1_opt1_1", "Alam semesta", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u94_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "云",
        targetPinyin = "yún",
        targetTranslation = "Awan",
        correctAnswer = "Awan",
        audioToSpeak = "云",
        pictureOptions = listOf(
            PictureOption("u94_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u94_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u94_s4_p1_opt2_1", "Awan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u94_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吹",
        targetPinyin = "chuī",
        targetTranslation = "Bertiup / meniup",
        correctAnswer = "Bertiup / meniup",
        audioToSpeak = "吹",
        pictureOptions = listOf(
            PictureOption("u94_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s4_p1_q3_pc1_opt3", "Bertiup / meniup", "", R.drawable.art_etq_bow, true),
            PictureOption("u94_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u94_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p1_m3_1", "大自然", "dàzìrán", "Alam semesta"),
            MatchPairItem("u94_s4_p1_m3_2", "云", "yún", "Awan"),
            MatchPairItem("u94_s4_p1_m3_3", "吹", "chuī", "Bertiup / meniup")
        )
    ),

    Exercise(
        id = "u94_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alam semesta",
        sentenceWithBlank = "大自然 (________)",
        targetHanzi = "大自然",
        targetPinyin = "dàzìrán",
        correctAnswer = "daziran",
        keyboardKeys = listOf("d", "a", "z", "i", "r", "n", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "大自然"
    ),

    Exercise(
        id = "u94_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Awan",
        sentenceWithBlank = "云 (________)",
        targetHanzi = "云",
        targetPinyin = "yún",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "云"
    ),

    Exercise(
        id = "u94_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天上 有 很多 白 云。",
        targetPinyin = "Tiānshang yǒu hěnduō bái yún.",
        targetTranslation = "Di langit ada banyak awan putih.",
        correctAnswer = "Di langit ada banyak awan putih.",
        audioToSpeak = "天上有很多白云。",
        options = listOf(
            "Di langit ada banyak awan putih.",
            "Tehnya sudah dingin.",
            "Musim dingin di wilayah utara sangat dingin.",
            "Angin malam hari agak sejuk."
        )
    ),

    Exercise(
        id = "u94_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 爱 大自然。",
        targetPinyin = "Wǒmen ài dàzìrán.",
        targetTranslation = "Kami mencintai alam semesta.",
        correctAnswer = "Kami mencintai alam semesta.",
        illustrationRes = 0,
        audioToSpeak = "我们爱大自然。",
        options = listOf(
            "Kami mencintai alam semesta.",
            "Pemandangan alam semesta sungguh indah!",
            "Pakaiannya sudah kering.",
            "Di dalam gelas itu kosong."
        )
    ),

    Exercise(
        id = "u94_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di langit ada banyak awan putih.",
        targetHanzi = "天上 有 很多 白 云。",
        targetPinyin = "Tiānshang yǒu hěnduō bái yún.",
        wordChips = listOf("很多:hěnduō", "天上:Tiānshang", "云。:yún.", "白:bái", "有:yǒu"),
        correctAnswer = "天上,有,很多,白,云。",
        illustrationRes = 0,
        audioToSpeak = "天上有很多白云。"
    ),

    Exercise(
        id = "u94_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mencintai alam semesta.",
        targetHanzi = "我们 爱 大自然。",
        targetPinyin = "Wǒmen ài dàzìrán.",
        wordChips = listOf("我们:Wǒmen", "爱:ài", "大自然。:dàzìrán."),
        correctAnswer = "我们,爱,大自然。",
        audioToSpeak = "我们爱大自然。"
    )
)

val bab94Stage4Part2Exercises = listOf(
    Exercise(
        id = "u94_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "云",
        targetPinyin = "yún",
        targetTranslation = "Awan",
        correctAnswer = "Awan",
        audioToSpeak = "云",
        pictureOptions = listOf(
            PictureOption("u94_s4_p2_opt1_1", "Awan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u94_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吹",
        targetPinyin = "chuī",
        targetTranslation = "Bertiup / meniup",
        correctAnswer = "Bertiup / meniup",
        audioToSpeak = "吹",
        pictureOptions = listOf(
            PictureOption("u94_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s4_p2_opt2_1", "Bertiup / meniup", "", R.drawable.art_etq_bow, true),
            PictureOption("u94_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u94_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大自然",
        targetPinyin = "dàzìrán",
        targetTranslation = "Alam semesta",
        correctAnswer = "Alam semesta",
        audioToSpeak = "大自然",
        pictureOptions = listOf(
            PictureOption("u94_s4_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u94_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s4_p2_q3_pc1_opt3", "Alam semesta", "", R.drawable.art_nature_flower, true),
            PictureOption("u94_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u94_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p2_m3_1", "大自然", "dàzìrán", "Alam semesta"),
            MatchPairItem("u94_s4_p2_m3_2", "云", "yún", "Awan"),
            MatchPairItem("u94_s4_p2_m3_3", "吹", "chuī", "Bertiup / meniup")
        )
    ),

    Exercise(
        id = "u94_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Awan",
        sentenceWithBlank = "云 (________)",
        targetHanzi = "云",
        targetPinyin = "yún",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "云"
    ),

    Exercise(
        id = "u94_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertiup / meniup",
        sentenceWithBlank = "吹 (________)",
        targetHanzi = "吹",
        targetPinyin = "chuī",
        correctAnswer = "chui",
        keyboardKeys = listOf("c", "h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "吹"
    ),

    Exercise(
        id = "u94_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "风 轻轻 地 吹 过 树叶。",
        targetPinyin = "Fēng qīngqīng de chuī guò shùyè.",
        targetTranslation = "Angin bertiup lembut melewati daun-daun.",
        correctAnswer = "Angin bertiup lembut melewati daun-daun.",
        audioToSpeak = "风轻轻地吹过树叶。",
        options = listOf(
            "Angin bertiup lembut melewati daun-daun.",
            "Musim dingin di wilayah utara sangat dingin.",
            "Angin malam hari agak sejuk.",
            "Di langit ada banyak awan putih."
        )
    ),

    Exercise(
        id = "u94_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大自然 的 风景 真 美丽！",
        targetPinyin = "Dàzìrán de fēngjǐng zhēn měilì!",
        targetTranslation = "Pemandangan alam semesta sungguh indah!",
        correctAnswer = "Pemandangan alam semesta sungguh indah!",
        illustrationRes = 0,
        audioToSpeak = "大自然的风景真美丽！",
        options = listOf(
            "Pemandangan alam semesta sungguh indah!",
            "Pakaiannya sudah kering.",
            "Di dalam gelas itu kosong.",
            "Tanah di sini terlalu kering."
        )
    ),

    Exercise(
        id = "u94_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Angin bertiup lembut melewati daun-daun.",
        targetHanzi = "风 轻轻 地 吹 过 树叶。",
        targetPinyin = "Fēng qīngqīng de chuī guò shùyè.",
        wordChips = listOf("轻轻:qīngqīng", "地:de", "树叶。:shùyè.", "过:guò", "吹:chuī", "风:Fēng"),
        correctAnswer = "风,轻轻,地,吹,过,树叶。",
        illustrationRes = 0,
        audioToSpeak = "风轻轻地吹过树叶。"
    ),

    Exercise(
        id = "u94_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan alam semesta sungguh indah!",
        targetHanzi = "大自然 的 风景 真 美丽！",
        targetPinyin = "Dàzìrán de fēngjǐng zhēn měilì!",
        wordChips = listOf("真:zhēn", "风景:fēngjǐng", "美丽！:měilì!", "大自然:Dàzìrán", "的:de"),
        correctAnswer = "大自然,的,风景,真,美丽！",
        audioToSpeak = "大自然的风景真美丽！"
    )
)
