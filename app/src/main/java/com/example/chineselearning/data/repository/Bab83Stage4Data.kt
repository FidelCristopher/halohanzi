package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage4Part1Exercises = listOf(
    Exercise(
        id = "u83_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的风景真美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("美！:měi!", "真:zhēn", "风景:fēngjǐng", "这里:Zhèlǐ", "的:de"),
        correctAnswer = "这里,的,风景,真,美！",
        audioToSpeak = "这里的风景真美！"
    ),
    Exercise(
        id = "u83_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天的景色很漂亮。",
        targetPinyin = "Qiūtiān de jǐngsè hěn piàoliang.",
        targetTranslation = "Panorama musim gugur sangat cantik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "的:de", "景色:jǐngsè", "秋天:Qiūtiān", "漂亮。:piàoliang."),
        correctAnswer = "秋天,的,景色,很,漂亮。",
        audioToSpeak = "秋天的景色很漂亮。"
    ),
    Exercise(
        id = "u83_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的风景真美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        sentenceWithBlank = "____ 的 风景 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "美！:měi!", "真:zhēn", "风景:fēngjǐng"),
        correctAnswer = "这里,美！",
        audioToSpeak = "这里的风景真美！"
    ),
    Exercise(
        id = "u83_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天的景色很漂亮。",
        targetPinyin = "Qiūtiān de jǐngsè hěn piàoliang.",
        targetTranslation = "Panorama musim gugur sangat cantik.",
        sentenceWithBlank = "____ 的 景色 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "漂亮。:piàoliang.", "很:hěn", "的:de"),
        correctAnswer = "秋天,漂亮。",
        audioToSpeak = "秋天的景色很漂亮。"
    ),
    Exercise(
        id = "u83_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风景",
        targetPinyin = "fēngjǐng",
        targetTranslation = "Pemandangan",
        correctAnswer = "Pemandangan",
        audioToSpeak = "风景",
        pictureOptions = listOf(
            PictureOption("u83_s4_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s4_p1_opt1_1", "Pemandangan", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u83_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        targetTranslation = "Panorama / pemandangan",
        correctAnswer = "Panorama / pemandangan",
        audioToSpeak = "景色",
        pictureOptions = listOf(
            PictureOption("u83_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u83_s4_p1_opt2_1", "Panorama / pemandangan", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u83_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u83_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美景",
        targetPinyin = "měijǐng",
        targetTranslation = "Pemandangan indah",
        correctAnswer = "Pemandangan indah",
        audioToSpeak = "美景",
        pictureOptions = listOf(
            PictureOption("u83_s4_p1_q3_pc1_opt1", "Pemandangan indah", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u83_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p1_m3_1", "风景", "fēngjǐng", "Pemandangan"),
            MatchPairItem("u83_s4_p1_m3_2", "景色", "jǐngsè", "Panorama / pemandangan"),
            MatchPairItem("u83_s4_p1_m3_3", "美景", "měijǐng", "Pemandangan indah")
        )
    ),

    Exercise(
        id = "u83_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemandangan",
        sentenceWithBlank = "风景 (________)",
        targetHanzi = "风景",
        targetPinyin = "fēngjǐng",
        correctAnswer = "fengjing",
        keyboardKeys = listOf("f", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "风景"
    ),

    Exercise(
        id = "u83_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panorama / pemandangan",
        sentenceWithBlank = "景色 (________)",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        correctAnswer = "jingse",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "e", "a", "o", "u", "h", "t", "l"),
        audioToSpeak = "景色"
    ),

    Exercise(
        id = "u83_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 风景 真 美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        correctAnswer = "Pemandangan di sini sungguh indah!",
        audioToSpeak = "这里的风景真美！",
        options = listOf(
            "Pemandangan di sini sungguh indah!",
            "Di sini ada banyak objek wisata.",
            "Di kawasan wisata saat hari libur orangnya sangat ramai.",
            "Beijing memiliki banyak objek wisata yang terkenal."
        )
    ),

    Exercise(
        id = "u83_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "秋天 的 景色 很 漂亮。",
        targetPinyin = "Qiūtiān de jǐngsè hěn piàoliang.",
        targetTranslation = "Panorama musim gugur sangat cantik.",
        correctAnswer = "Panorama musim gugur sangat cantik.",
        illustrationRes = 0,
        audioToSpeak = "秋天的景色很漂亮。",
        options = listOf(
            "Panorama musim gugur sangat cantik.",
            "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
            "Kami pergi mengunjungi museum.",
            "Tolong bantu saya memotret."
        )
    ),

    Exercise(
        id = "u83_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        targetHanzi = "这里 的 风景 真 美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        wordChips = listOf("美！:měi!", "真:zhēn", "风景:fēngjǐng", "这里:Zhèlǐ", "的:de"),
        correctAnswer = "这里,的,风景,真,美！",
        illustrationRes = 0,
        audioToSpeak = "这里的风景真美！"
    ),

    Exercise(
        id = "u83_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panorama musim gugur sangat cantik.",
        targetHanzi = "秋天 的 景色 很 漂亮。",
        targetPinyin = "Qiūtiān de jǐngsè hěn piàoliang.",
        wordChips = listOf("很:hěn", "的:de", "景色:jǐngsè", "秋天:Qiūtiān", "漂亮。:piàoliang."),
        correctAnswer = "秋天,的,景色,很,漂亮。",
        audioToSpeak = "秋天的景色很漂亮。"
    )
)

val bab83Stage4Part2Exercises = listOf(
    Exercise(
        id = "u83_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        targetTranslation = "Panorama / pemandangan",
        correctAnswer = "Panorama / pemandangan",
        audioToSpeak = "景色",
        pictureOptions = listOf(
            PictureOption("u83_s4_p2_opt1_1", "Panorama / pemandangan", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u83_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美景",
        targetPinyin = "měijǐng",
        targetTranslation = "Pemandangan indah",
        correctAnswer = "Pemandangan indah",
        audioToSpeak = "美景",
        pictureOptions = listOf(
            PictureOption("u83_s4_p2_opt2_1", "Pemandangan indah", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u83_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u83_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u83_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风景",
        targetPinyin = "fēngjǐng",
        targetTranslation = "Pemandangan",
        correctAnswer = "Pemandangan",
        audioToSpeak = "风景",
        pictureOptions = listOf(
            PictureOption("u83_s4_p2_q3_pc1_opt1", "Pemandangan", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u83_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s4_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u83_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p2_m3_1", "风景", "fēngjǐng", "Pemandangan"),
            MatchPairItem("u83_s4_p2_m3_2", "景色", "jǐngsè", "Panorama / pemandangan"),
            MatchPairItem("u83_s4_p2_m3_3", "美景", "měijǐng", "Pemandangan indah")
        )
    ),

    Exercise(
        id = "u83_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panorama / pemandangan",
        sentenceWithBlank = "景色 (________)",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        correctAnswer = "jingse",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "e", "a", "o", "u", "h", "t", "l"),
        audioToSpeak = "景色"
    ),

    Exercise(
        id = "u83_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemandangan indah",
        sentenceWithBlank = "美景 (________)",
        targetHanzi = "美景",
        targetPinyin = "měijǐng",
        correctAnswer = "meijing",
        keyboardKeys = listOf("m", "e", "i", "j", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "美景"
    ),

    Exercise(
        id = "u83_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山顶 上 可以 看到 很多 美景。",
        targetPinyin = "Shāndǐng shàng kěyǐ kàndào hěnduō měijǐng.",
        targetTranslation = "Di puncak gunung bisa melihat banyak pemandangan indah.",
        correctAnswer = "Di puncak gunung bisa melihat banyak pemandangan indah.",
        audioToSpeak = "山顶上可以看到很多美景。",
        options = listOf(
            "Di puncak gunung bisa melihat banyak pemandangan indah.",
            "Di kawasan wisata saat hari libur orangnya sangat ramai.",
            "Beijing memiliki banyak objek wisata yang terkenal.",
            "Pemandangan di sini sungguh indah!"
        )
    ),

    Exercise(
        id = "u83_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 坐火车 看 窗外 风景。",
        targetPinyin = "Wǒ xǐhuan zuòhuǒchē kàn chuāngwài fēngjǐng.",
        targetTranslation = "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
        correctAnswer = "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢坐火车看窗外风景。",
        options = listOf(
            "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
            "Kami pergi mengunjungi museum.",
            "Tolong bantu saya memotret.",
            "Semua orang bersama-sama menyaksikan pertandingan ini."
        )
    ),

    Exercise(
        id = "u83_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di puncak gunung bisa melihat banyak pemandangan indah.",
        targetHanzi = "山顶 上 可以 看到 很多 美景。",
        targetPinyin = "Shāndǐng shàng kěyǐ kàndào hěnduō měijǐng.",
        wordChips = listOf("很多:hěnduō", "山顶:Shāndǐng", "看到:kàndào", "可以:kěyǐ", "美景。:měijǐng.", "上:shàng"),
        correctAnswer = "山顶,上,可以,看到,很多,美景。",
        illustrationRes = 0,
        audioToSpeak = "山顶上可以看到很多美景。"
    ),

    Exercise(
        id = "u83_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
        targetHanzi = "我 喜欢 坐火车 看 窗外 风景。",
        targetPinyin = "Wǒ xǐhuan zuòhuǒchē kàn chuāngwài fēngjǐng.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "看:kàn", "风景。:fēngjǐng.", "窗外:chuāngwài", "坐火车:zuòhuǒchē"),
        correctAnswer = "我,喜欢,坐火车,看,窗外,风景。",
        audioToSpeak = "我喜欢坐火车看窗外风景。"
    )
)
