package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage1Part1Exercises = listOf(
    Exercise(
        id = "u92_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐很喜欢艺术。",
        targetPinyin = "Jiějie hěn xǐhuan yìshù.",
        targetTranslation = "Kakak perempuan sangat menyukai seni.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("艺术。:yìshù.", "喜欢:xǐhuan", "很:hěn", "姐姐:Jiějie"),
        correctAnswer = "姐姐,很,喜欢,艺术。",
        audioToSpeak = "姐姐很喜欢艺术。"
    ),
    Exercise(
        id = "u92_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这幅画很美。",
        targetPinyin = "Zhè fú huà hěn měi.",
        targetTranslation = "Lukisan ini sangat indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "很:hěn", "美。:měi.", "幅:fú", "画:huà"),
        correctAnswer = "这,幅,画,很,美。",
        audioToSpeak = "这幅画很美。"
    ),
    Exercise(
        id = "u92_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐很喜欢艺术。",
        targetPinyin = "Jiějie hěn xǐhuan yìshù.",
        targetTranslation = "Kakak perempuan sangat menyukai seni.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "艺术。:yìshù.", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "姐姐,艺术。",
        audioToSpeak = "姐姐很喜欢艺术。"
    ),
    Exercise(
        id = "u92_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这幅画很美。",
        targetPinyin = "Zhè fú huà hěn měi.",
        targetTranslation = "Lukisan ini sangat indah.",
        sentenceWithBlank = "____ 幅 画 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "美。:měi.", "很:hěn", "幅:fú"),
        correctAnswer = "这,美。",
        audioToSpeak = "这幅画很美。"
    ),
    Exercise(
        id = "u92_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艺术",
        targetPinyin = "yìshù",
        targetTranslation = "Seni",
        correctAnswer = "Seni",
        audioToSpeak = "艺术",
        pictureOptions = listOf(
            PictureOption("u92_s1_p1_opt1_1", "Seni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u92_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u92_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u92_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        targetTranslation = "Karya seni / sastra",
        correctAnswer = "Karya seni / sastra",
        audioToSpeak = "作品",
        pictureOptions = listOf(
            PictureOption("u92_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u92_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u92_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s1_p1_opt2_1", "Karya seni / sastra", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u92_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幅",
        targetPinyin = "fú",
        targetTranslation = "Satuan lukisan / foto",
        correctAnswer = "Satuan lukisan / foto",
        audioToSpeak = "幅",
        pictureOptions = listOf(
            PictureOption("u92_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u92_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u92_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u92_s1_p1_q3_pc1_opt1", "Satuan lukisan / foto", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u92_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p1_m3_1", "艺术", "yìshù", "Seni"),
            MatchPairItem("u92_s1_p1_m3_2", "作品", "zuòpǐn", "Karya seni / sastra"),
            MatchPairItem("u92_s1_p1_m3_3", "幅", "fú", "Satuan lukisan / foto")
        )
    ),

    Exercise(
        id = "u92_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seni",
        sentenceWithBlank = "艺术 (________)",
        targetHanzi = "艺术",
        targetPinyin = "yìshù",
        correctAnswer = "yishu",
        keyboardKeys = listOf("y", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "艺术"
    ),

    Exercise(
        id = "u92_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karya seni / sastra",
        sentenceWithBlank = "作品 (________)",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        correctAnswer = "zuopin",
        keyboardKeys = listOf("z", "u", "o", "p", "i", "n", "a", "e", "g", "h", "s", "t"),
        audioToSpeak = "作品"
    ),

    Exercise(
        id = "u92_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 很 喜欢 艺术。",
        targetPinyin = "Jiějie hěn xǐhuan yìshù.",
        targetTranslation = "Kakak perempuan sangat menyukai seni.",
        correctAnswer = "Kakak perempuan sangat menyukai seni.",
        audioToSpeak = "姐姐很喜欢艺术。",
        options = listOf(
            "Kakak perempuan sangat menyukai seni.",
            "Saya suka membaca novel.",
            "Apa pendapatmu?",
            "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah."
        )
    ),

    Exercise(
        id = "u92_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 幅 画 很 美。",
        targetPinyin = "Zhè fú huà hěn měi.",
        targetTranslation = "Lukisan ini sangat indah.",
        correctAnswer = "Lukisan ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这幅画很美。",
        options = listOf(
            "Lukisan ini sangat indah.",
            "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
            "Apa pendapatmu tentang novel itu?",
            "Dia bisa bermain piano."
        )
    ),

    Exercise(
        id = "u92_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan sangat menyukai seni.",
        targetHanzi = "姐姐 很 喜欢 艺术。",
        targetPinyin = "Jiějie hěn xǐhuan yìshù.",
        wordChips = listOf("艺术。:yìshù.", "喜欢:xǐhuan", "很:hěn", "姐姐:Jiějie"),
        correctAnswer = "姐姐,很,喜欢,艺术。",
        illustrationRes = 0,
        audioToSpeak = "姐姐很喜欢艺术。"
    ),

    Exercise(
        id = "u92_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lukisan ini sangat indah.",
        targetHanzi = "这 幅 画 很 美。",
        targetPinyin = "Zhè fú huà hěn měi.",
        wordChips = listOf("这:Zhè", "很:hěn", "美。:měi.", "幅:fú", "画:huà"),
        correctAnswer = "这,幅,画,很,美。",
        audioToSpeak = "这幅画很美。"
    )
)

val bab92Stage1Part2Exercises = listOf(
    Exercise(
        id = "u92_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        targetTranslation = "Karya seni / sastra",
        correctAnswer = "Karya seni / sastra",
        audioToSpeak = "作品",
        pictureOptions = listOf(
            PictureOption("u92_s1_p2_opt1_1", "Karya seni / sastra", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u92_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u92_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u92_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u92_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幅",
        targetPinyin = "fú",
        targetTranslation = "Satuan lukisan / foto",
        correctAnswer = "Satuan lukisan / foto",
        audioToSpeak = "幅",
        pictureOptions = listOf(
            PictureOption("u92_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u92_s1_p2_opt2_1", "Satuan lukisan / foto", "", R.drawable.art_hobby_painting, true),
            PictureOption("u92_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u92_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u92_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艺术",
        targetPinyin = "yìshù",
        targetTranslation = "Seni",
        correctAnswer = "Seni",
        audioToSpeak = "艺术",
        pictureOptions = listOf(
            PictureOption("u92_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s1_p2_q3_pc1_opt4", "Seni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u92_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u92_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s1_p2_m3_1", "艺术", "yìshù", "Seni"),
            MatchPairItem("u92_s1_p2_m3_2", "作品", "zuòpǐn", "Karya seni / sastra"),
            MatchPairItem("u92_s1_p2_m3_3", "幅", "fú", "Satuan lukisan / foto")
        )
    ),

    Exercise(
        id = "u92_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karya seni / sastra",
        sentenceWithBlank = "作品 (________)",
        targetHanzi = "作品",
        targetPinyin = "zuòpǐn",
        correctAnswer = "zuopin",
        keyboardKeys = listOf("z", "u", "o", "p", "i", "n", "a", "e", "g", "h", "s", "t"),
        audioToSpeak = "作品"
    ),

    Exercise(
        id = "u92_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan lukisan / foto",
        sentenceWithBlank = "幅 (________)",
        targetHanzi = "幅",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "幅"
    ),

    Exercise(
        id = "u92_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 他 的 新 作品。",
        targetPinyin = "Zhè shì tā de xīn zuòpǐn.",
        targetTranslation = "Ini adalah karya barunya.",
        correctAnswer = "Ini adalah karya barunya.",
        audioToSpeak = "这是他的新作品。",
        options = listOf(
            "Ini adalah karya barunya.",
            "Apa pendapatmu?",
            "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
            "Apa pendapatmu tentang novel itu?"
        )
    ),

    Exercise(
        id = "u92_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "墙上 有 一 幅 艺术 作品。",
        targetPinyin = "Qiángshang yǒu yì fú yìshù zuòpǐn.",
        targetTranslation = "Di dinding ada sebuah karya seni.",
        correctAnswer = "Di dinding ada sebuah karya seni.",
        illustrationRes = 0,
        audioToSpeak = "墙上有一幅艺术作品。",
        options = listOf(
            "Di dinding ada sebuah karya seni.",
            "Apa pendapatmu tentang novel itu?",
            "Dia bisa bermain piano.",
            "Kakak laki-laki menggandeng saya."
        )
    ),

    Exercise(
        id = "u92_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah karya barunya.",
        targetHanzi = "这 是 他 的 新 作品。",
        targetPinyin = "Zhè shì tā de xīn zuòpǐn.",
        wordChips = listOf("新:xīn", "他:tā", "的:de", "这:Zhè", "作品。:zuòpǐn.", "是:shì"),
        correctAnswer = "这,是,他,的,新,作品。",
        illustrationRes = 0,
        audioToSpeak = "这是他的新作品。"
    ),

    Exercise(
        id = "u92_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding ada sebuah karya seni.",
        targetHanzi = "墙上 有 一 幅 艺术 作品。",
        targetPinyin = "Qiángshang yǒu yì fú yìshù zuòpǐn.",
        wordChips = listOf("一:yì", "墙上:Qiángshang", "作品。:zuòpǐn.", "有:yǒu", "艺术:yìshù", "幅:fú"),
        correctAnswer = "墙上,有,一,幅,艺术,作品。",
        audioToSpeak = "墙上有一幅艺术作品。"
    )
)
