package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage6Part1Exercises = listOf(
    Exercise(
        id = "u69_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "赶紧出发吧！",
        targetPinyin = "Gǎnjǐn chūfā ba!",
        targetTranslation = "Ayo segera berangkat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("赶紧:Gǎnjǐn", "出发:chūfā", "吧！:ba!"),
        correctAnswer = "赶紧,出发,吧！",
        audioToSpeak = "赶紧出发吧！"
    ),
    Exercise(
        id = "u69_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别错过好机会。",
        targetPinyin = "Bié cuòguò hǎo jīhuì.",
        targetTranslation = "Jangan lewatkan kesempatan baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("机会。:jīhuì.", "错过:cuòguò", "好:hǎo", "别:Bié"),
        correctAnswer = "别,错过,好,机会。",
        audioToSpeak = "别错过好机会。"
    ),
    Exercise(
        id = "u69_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "赶紧出发吧！",
        targetPinyin = "Gǎnjǐn chūfā ba!",
        targetTranslation = "Ayo segera berangkat!",
        sentenceWithBlank = "____ 出发 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("赶紧:Gǎnjǐn", "吧！:ba!", "出发:chūfā", "机会。:jīhuì."),
        correctAnswer = "赶紧,吧！",
        audioToSpeak = "赶紧出发吧！"
    ),
    Exercise(
        id = "u69_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别错过好机会。",
        targetPinyin = "Bié cuòguò hǎo jīhuì.",
        targetTranslation = "Jangan lewatkan kesempatan baik.",
        sentenceWithBlank = "____ 错过 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "机会。:jīhuì.", "错过:cuòguò", "好:hǎo"),
        correctAnswer = "别,机会。",
        audioToSpeak = "别错过好机会。"
    ),
    Exercise(
        id = "u69_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶紧",
        targetPinyin = "gǎnjǐn",
        targetTranslation = "Segera / cepat-cepat",
        correctAnswer = "Segera / cepat-cepat",
        audioToSpeak = "赶紧",
        pictureOptions = listOf(
            PictureOption("u69_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u69_s6_p1_opt1_1", "Segera / cepat-cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u69_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        targetTranslation = "Melewatkan / ketinggalan",
        correctAnswer = "Melewatkan / ketinggalan",
        audioToSpeak = "错过",
        pictureOptions = listOf(
            PictureOption("u69_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s6_p1_opt2_1", "Melewatkan / ketinggalan", "", R.drawable.art_tour_hotel, true),
            PictureOption("u69_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u69_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果汁",
        targetPinyin = "guǒzhī",
        targetTranslation = "Jus buah",
        correctAnswer = "Jus buah",
        audioToSpeak = "果汁",
        pictureOptions = listOf(
            PictureOption("u69_s6_p1_q3_pc1_opt1", "Jus buah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s6_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u69_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s6_p1_m3_1", "赶紧", "gǎnjǐn", "Segera / cepat-cepat"),
            MatchPairItem("u69_s6_p1_m3_2", "错过", "cuòguò", "Melewatkan / ketinggalan"),
            MatchPairItem("u69_s6_p1_m3_3", "果汁", "guǒzhī", "Jus buah")
        )
    ),

    Exercise(
        id = "u69_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Segera / cepat-cepat",
        sentenceWithBlank = "赶紧 (________)",
        targetHanzi = "赶紧",
        targetPinyin = "gǎnjǐn",
        correctAnswer = "ganjin",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "赶紧"
    ),

    Exercise(
        id = "u69_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melewatkan / ketinggalan",
        sentenceWithBlank = "错过 (________)",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        correctAnswer = "cuoguo",
        keyboardKeys = listOf("c", "u", "o", "g", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "错过"
    ),

    Exercise(
        id = "u69_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "赶紧 出发 吧！",
        targetPinyin = "Gǎnjǐn chūfā ba!",
        targetTranslation = "Ayo segera berangkat!",
        correctAnswer = "Ayo segera berangkat!",
        audioToSpeak = "赶紧出发吧！",
        options = listOf(
            "Ayo segera berangkat!",
            "Semoga pekerjaanmu lancar!",
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
            "Rapat hari ini berjalan dengan sangat lancar."
        )
    ),

    Exercise(
        id = "u69_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 错过 好 机会。",
        targetPinyin = "Bié cuòguò hǎo jīhuì.",
        targetTranslation = "Jangan lewatkan kesempatan baik.",
        correctAnswer = "Jangan lewatkan kesempatan baik.",
        illustrationRes = 0,
        audioToSpeak = "别错过好机会。",
        options = listOf(
            "Jangan lewatkan kesempatan baik.",
            "Ayo segera berangkat!",
            "Saya suka minum jus buah segar.",
            "Sudah hujan, ayo kita cepat-cepat pulang."
        )
    ),

    Exercise(
        id = "u69_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayo segera berangkat!",
        targetHanzi = "赶紧 出发 吧！",
        targetPinyin = "Gǎnjǐn chūfā ba!",
        wordChips = listOf("赶紧:Gǎnjǐn", "出发:chūfā", "吧！:ba!"),
        correctAnswer = "赶紧,出发,吧！",
        illustrationRes = 0,
        audioToSpeak = "赶紧出发吧！"
    ),

    Exercise(
        id = "u69_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan lewatkan kesempatan baik.",
        targetHanzi = "别 错过 好 机会。",
        targetPinyin = "Bié cuòguò hǎo jīhuì.",
        wordChips = listOf("机会。:jīhuì.", "错过:cuòguò", "好:hǎo", "别:Bié"),
        correctAnswer = "别,错过,好,机会。",
        audioToSpeak = "别错过好机会。"
    )
)

val bab69Stage6Part2Exercises = listOf(
    Exercise(
        id = "u69_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        targetTranslation = "Melewatkan / ketinggalan",
        correctAnswer = "Melewatkan / ketinggalan",
        audioToSpeak = "错过",
        pictureOptions = listOf(
            PictureOption("u69_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u69_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u69_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u69_s6_p2_opt1_1", "Melewatkan / ketinggalan", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u69_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果汁",
        targetPinyin = "guǒzhī",
        targetTranslation = "Jus buah",
        correctAnswer = "Jus buah",
        audioToSpeak = "果汁",
        pictureOptions = listOf(
            PictureOption("u69_s6_p2_opt2_1", "Jus buah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u69_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u69_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶紧",
        targetPinyin = "gǎnjǐn",
        targetTranslation = "Segera / cepat-cepat",
        correctAnswer = "Segera / cepat-cepat",
        audioToSpeak = "赶紧",
        pictureOptions = listOf(
            PictureOption("u69_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u69_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s6_p2_q3_pc1_opt4", "Segera / cepat-cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u69_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s6_p2_m3_1", "赶紧", "gǎnjǐn", "Segera / cepat-cepat"),
            MatchPairItem("u69_s6_p2_m3_2", "错过", "cuòguò", "Melewatkan / ketinggalan"),
            MatchPairItem("u69_s6_p2_m3_3", "果汁", "guǒzhī", "Jus buah")
        )
    ),

    Exercise(
        id = "u69_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melewatkan / ketinggalan",
        sentenceWithBlank = "错过 (________)",
        targetHanzi = "错过",
        targetPinyin = "cuòguò",
        correctAnswer = "cuoguo",
        keyboardKeys = listOf("c", "u", "o", "g", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "错过"
    ),

    Exercise(
        id = "u69_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jus buah",
        sentenceWithBlank = "果汁 (________)",
        targetHanzi = "果汁",
        targetPinyin = "guǒzhī",
        correctAnswer = "guozhi",
        keyboardKeys = listOf("g", "u", "o", "z", "h", "i", "a", "e", "n", "s", "t", "l"),
        audioToSpeak = "果汁"
    ),

    Exercise(
        id = "u69_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 喝 新鲜 的 果汁。",
        targetPinyin = "Wǒ xǐhuan hē xīnxiān de guǒzhī.",
        targetTranslation = "Saya suka minum jus buah segar.",
        correctAnswer = "Saya suka minum jus buah segar.",
        audioToSpeak = "我喜欢喝新鲜的果汁。",
        options = listOf(
            "Saya suka minum jus buah segar.",
            "Bahasa Mandarin-nya diucapkan dengan sangat fasih.",
            "Rapat hari ini berjalan dengan sangat lancar.",
            "Ini adalah langkah pertama."
        )
    ),

    Exercise(
        id = "u69_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下雨 了， 我们 赶紧 回家 吧。",
        targetPinyin = "Xiàyǔ le, wǒmen gǎnjǐn huíjiā ba.",
        targetTranslation = "Sudah hujan, ayo kita cepat-cepat pulang.",
        correctAnswer = "Sudah hujan, ayo kita cepat-cepat pulang.",
        illustrationRes = 0,
        audioToSpeak = "下雨了，我们赶紧回家吧。",
        options = listOf(
            "Sudah hujan, ayo kita cepat-cepat pulang.",
            "Jangan lewatkan kesempatan baik.",
            "Saya suka minum jus buah segar.",
            "Jika ada pertanyaan silakan angkat tangan."
        )
    ),

    Exercise(
        id = "u69_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka minum jus buah segar.",
        targetHanzi = "我 喜欢 喝 新鲜 的 果汁。",
        targetPinyin = "Wǒ xǐhuan hē xīnxiān de guǒzhī.",
        wordChips = listOf("喜欢:xǐhuan", "的:de", "喝:hē", "果汁。:guǒzhī.", "我:Wǒ", "新鲜:xīnxiān"),
        correctAnswer = "我,喜欢,喝,新鲜,的,果汁。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢喝新鲜的果汁。"
    ),

    Exercise(
        id = "u69_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sudah hujan, ayo kita cepat-cepat pulang.",
        targetHanzi = "下雨 了， 我们 赶紧 回家 吧。",
        targetPinyin = "Xiàyǔ le, wǒmen gǎnjǐn huíjiā ba.",
        wordChips = listOf("了，:le,", "我们:wǒmen", "赶紧:gǎnjǐn", "吧。:ba.", "回家:huíjiā", "下雨:Xiàyǔ"),
        correctAnswer = "下雨,了，,我们,赶紧,回家,吧。",
        audioToSpeak = "下雨了，我们赶紧回家吧。"
    )
)
