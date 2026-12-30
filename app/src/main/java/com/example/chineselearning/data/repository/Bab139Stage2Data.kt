package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage2Part1Exercises = listOf(
    Exercise(
        id = "u139_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "蝴蝶真漂亮。",
        targetPinyin = "Húdié zhēn piàoliang.",
        targetTranslation = "Kupu-kupu sungguh cantik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("漂亮。:piàoliang.", "蝴蝶:Húdié", "真:zhēn"),
        correctAnswer = "蝴蝶,真,漂亮。",
        audioToSpeak = "蝴蝶真漂亮。"
    ),
    Exercise(
        id = "u139_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树叶上有虫子。",
        targetPinyin = "Shùyè shàng yǒu chóngzi.",
        targetTranslation = "Di atas daun ada ulat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "上:shàng", "树叶:Shùyè", "虫子。:chóngzi."),
        correctAnswer = "树叶,上,有,虫子。",
        audioToSpeak = "树叶上有虫子。"
    ),
    Exercise(
        id = "u139_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "蝴蝶真漂亮。",
        targetPinyin = "Húdié zhēn piàoliang.",
        targetTranslation = "Kupu-kupu sungguh cantik.",
        sentenceWithBlank = "____ 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("蝴蝶:Húdié", "漂亮。:piàoliang.", "真:zhēn", "有:yǒu"),
        correctAnswer = "蝴蝶,漂亮。",
        audioToSpeak = "蝴蝶真漂亮。"
    ),
    Exercise(
        id = "u139_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树叶上有虫子。",
        targetPinyin = "Shùyè shàng yǒu chóngzi.",
        targetTranslation = "Di atas daun ada ulat.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树叶:Shùyè", "虫子。:chóngzi.", "有:yǒu", "上:shàng"),
        correctAnswer = "树叶,虫子。",
        audioToSpeak = "树叶上有虫子。"
    ),
    Exercise(
        id = "u139_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蝴蝶",
        targetPinyin = "húdié",
        targetTranslation = "kupu-kupu",
        correctAnswer = "kupu-kupu",
        audioToSpeak = "蝴蝶",
        pictureOptions = listOf(
            PictureOption("u139_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s2_p1_opt1_1", "kupu-kupu", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u139_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        targetTranslation = "serangga",
        correctAnswer = "serangga",
        audioToSpeak = "昆虫",
        pictureOptions = listOf(
            PictureOption("u139_s2_p1_opt2_1", "serangga", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u139_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u139_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虫子",
        targetPinyin = "chóngzi",
        targetTranslation = "serangga kecil, ulat",
        correctAnswer = "serangga kecil, ulat",
        audioToSpeak = "虫子",
        pictureOptions = listOf(
            PictureOption("u139_s2_p1_q3_pc1_opt1", "serangga kecil, ulat", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u139_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u139_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u139_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s2_p1_m3_1", "蝴蝶", "húdié", "kupu-kupu"),
            MatchPairItem("u139_s2_p1_m3_2", "昆虫", "kūnchóng", "serangga"),
            MatchPairItem("u139_s2_p1_m3_3", "虫子", "chóngzi", "serangga kecil, ulat")
        )
    ),

    Exercise(
        id = "u139_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kupu-kupu",
        sentenceWithBlank = "蝴蝶 (________)",
        targetHanzi = "蝴蝶",
        targetPinyin = "húdié",
        correctAnswer = "hudie",
        keyboardKeys = listOf("h", "u", "d", "i", "e", "a", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "蝴蝶"
    ),

    Exercise(
        id = "u139_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangga",
        sentenceWithBlank = "昆虫 (________)",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        correctAnswer = "kunchong",
        keyboardKeys = listOf("k", "u", "n", "c", "h", "o", "g", "a", "e", "i", "s", "t"),
        audioToSpeak = "昆虫"
    ),

    Exercise(
        id = "u139_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蝴蝶 真 漂亮。",
        targetPinyin = "Húdié zhēn piàoliang.",
        targetTranslation = "Kupu-kupu sungguh cantik.",
        correctAnswer = "Kupu-kupu sungguh cantik.",
        audioToSpeak = "蝴蝶真漂亮。",
        options = listOf(
            "Kupu-kupu sungguh cantik.",
            "Kupu-kupu adalah jenis serangga yang indah.",
            "Burung kecil suka makan serangga di pohon.",
            "Saya punya seekor hewan peliharaan."
        )
    ),

    Exercise(
        id = "u139_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "树叶 上 有 虫子。",
        targetPinyin = "Shùyè shàng yǒu chóngzi.",
        targetTranslation = "Di atas daun ada ulat.",
        correctAnswer = "Di atas daun ada ulat.",
        illustrationRes = 0,
        audioToSpeak = "树叶上有虫子。",
        options = listOf(
            "Di atas daun ada ulat.",
            "Di dalam rumput ada ular.",
            "Gerakan kucing kecil ini sangat lincah.",
            "Banyak anak muda suka memelihara hewan peliharaan."
        )
    ),

    Exercise(
        id = "u139_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kupu-kupu sungguh cantik.",
        targetHanzi = "蝴蝶 真 漂亮。",
        targetPinyin = "Húdié zhēn piàoliang.",
        wordChips = listOf("漂亮。:piàoliang.", "蝴蝶:Húdié", "真:zhēn"),
        correctAnswer = "蝴蝶,真,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "蝴蝶真漂亮。"
    ),

    Exercise(
        id = "u139_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas daun ada ulat.",
        targetHanzi = "树叶 上 有 虫子。",
        targetPinyin = "Shùyè shàng yǒu chóngzi.",
        wordChips = listOf("有:yǒu", "上:shàng", "树叶:Shùyè", "虫子。:chóngzi."),
        correctAnswer = "树叶,上,有,虫子。",
        audioToSpeak = "树叶上有虫子。"
    )
)

val bab139Stage2Part2Exercises = listOf(
    Exercise(
        id = "u139_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        targetTranslation = "serangga",
        correctAnswer = "serangga",
        audioToSpeak = "昆虫",
        pictureOptions = listOf(
            PictureOption("u139_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u139_s2_p2_opt1_1", "serangga", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u139_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虫子",
        targetPinyin = "chóngzi",
        targetTranslation = "serangga kecil, ulat",
        correctAnswer = "serangga kecil, ulat",
        audioToSpeak = "虫子",
        pictureOptions = listOf(
            PictureOption("u139_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u139_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u139_s2_p2_opt2_1", "serangga kecil, ulat", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u139_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蝴蝶",
        targetPinyin = "húdié",
        targetTranslation = "kupu-kupu",
        correctAnswer = "kupu-kupu",
        audioToSpeak = "蝴蝶",
        pictureOptions = listOf(
            PictureOption("u139_s2_p2_q3_pc1_opt3", "kupu-kupu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u139_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u139_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s2_p2_m3_1", "蝴蝶", "húdié", "kupu-kupu"),
            MatchPairItem("u139_s2_p2_m3_2", "昆虫", "kūnchóng", "serangga"),
            MatchPairItem("u139_s2_p2_m3_3", "虫子", "chóngzi", "serangga kecil, ulat")
        )
    ),

    Exercise(
        id = "u139_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangga",
        sentenceWithBlank = "昆虫 (________)",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        correctAnswer = "kunchong",
        keyboardKeys = listOf("k", "u", "n", "c", "h", "o", "g", "a", "e", "i", "s", "t"),
        audioToSpeak = "昆虫"
    ),

    Exercise(
        id = "u139_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangga kecil, ulat",
        sentenceWithBlank = "虫子 (________)",
        targetHanzi = "虫子",
        targetPinyin = "chóngzi",
        correctAnswer = "chongzi",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "虫子"
    ),

    Exercise(
        id = "u139_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蝴蝶 是 一类 美丽 的 昆虫。",
        targetPinyin = "Húdié shì yīlèi měilì de kūnchóng.",
        targetTranslation = "Kupu-kupu adalah jenis serangga yang indah.",
        correctAnswer = "Kupu-kupu adalah jenis serangga yang indah.",
        audioToSpeak = "蝴蝶是一类美丽的昆虫。",
        options = listOf(
            "Kupu-kupu adalah jenis serangga yang indah.",
            "Burung kecil suka makan serangga di pohon.",
            "Saya punya seekor hewan peliharaan.",
            "Di dalam rumput ada ular."
        )
    ),

    Exercise(
        id = "u139_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小鸟 喜欢 吃 树上 的 虫子。",
        targetPinyin = "Xiǎoniǎo xǐhuan chī shùshàng de chóngzi.",
        targetTranslation = "Burung kecil suka makan serangga di pohon.",
        correctAnswer = "Burung kecil suka makan serangga di pohon.",
        illustrationRes = 0,
        audioToSpeak = "小鸟喜欢吃树上的虫子。",
        options = listOf(
            "Burung kecil suka makan serangga di pohon.",
            "Gerakan kucing kecil ini sangat lincah.",
            "Banyak anak muda suka memelihara hewan peliharaan.",
            "Masalah ini selalu ada."
        )
    ),

    Exercise(
        id = "u139_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kupu-kupu adalah jenis serangga yang indah.",
        targetHanzi = "蝴蝶 是 一类 美丽 的 昆虫。",
        targetPinyin = "Húdié shì yīlèi měilì de kūnchóng.",
        wordChips = listOf("蝴蝶:Húdié", "是:shì", "一类:yīlèi", "昆虫。:kūnchóng.", "的:de", "美丽:měilì"),
        correctAnswer = "蝴蝶,是,一类,美丽,的,昆虫。",
        illustrationRes = 0,
        audioToSpeak = "蝴蝶是一类美丽的昆虫。"
    ),

    Exercise(
        id = "u139_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Burung kecil suka makan serangga di pohon.",
        targetHanzi = "小鸟 喜欢 吃 树上 的 虫子。",
        targetPinyin = "Xiǎoniǎo xǐhuan chī shùshàng de chóngzi.",
        wordChips = listOf("吃:chī", "的:de", "喜欢:xǐhuan", "小鸟:Xiǎoniǎo", "虫子。:chóngzi.", "树上:shùshàng"),
        correctAnswer = "小鸟,喜欢,吃,树上,的,虫子。",
        audioToSpeak = "小鸟喜欢吃树上的虫子。"
    )
)
