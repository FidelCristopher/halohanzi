package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage2Part1Exercises = listOf(
    Exercise(
        id = "u89_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "墙上有一面镜子。",
        targetPinyin = "Qiángshàng yǒu yí miàn jìngzi.",
        targetTranslation = "Di dinding ada sebuah cermin.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("墙上:Qiángshàng", "面:miàn", "镜子。:jìngzi.", "一:yí", "有:yǒu"),
        correctAnswer = "墙上,有,一,面,镜子。",
        audioToSpeak = "墙上有一面镜子。"
    ),
    Exercise(
        id = "u89_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条毛巾很干净。",
        targetPinyin = "Zhè tiáo máojīn hěn gānjìng.",
        targetTranslation = "Handuk ini sangat bersih.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("干净。:gānjìng.", "很:hěn", "条:tiáo", "这:Zhè", "毛巾:máojīn"),
        correctAnswer = "这,条,毛巾,很,干净。",
        audioToSpeak = "这条毛巾很干净。"
    ),
    Exercise(
        id = "u89_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "墙上有一面镜子。",
        targetPinyin = "Qiángshàng yǒu yí miàn jìngzi.",
        targetTranslation = "Di dinding ada sebuah cermin.",
        sentenceWithBlank = "____ 有 一 面 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("墙上:Qiángshàng", "镜子。:jìngzi.", "面:miàn", "一:yí"),
        correctAnswer = "墙上,镜子。",
        audioToSpeak = "墙上有一面镜子。"
    ),
    Exercise(
        id = "u89_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条毛巾很干净。",
        targetPinyin = "Zhè tiáo máojīn hěn gānjìng.",
        targetTranslation = "Handuk ini sangat bersih.",
        sentenceWithBlank = "____ 条 毛巾 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "干净。:gānjìng.", "很:hěn", "条:tiáo"),
        correctAnswer = "这,干净。",
        audioToSpeak = "这条毛巾很干净。"
    ),
    Exercise(
        id = "u89_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镜子",
        targetPinyin = "jìngzi",
        targetTranslation = "Cermin",
        correctAnswer = "Cermin",
        audioToSpeak = "镜子",
        pictureOptions = listOf(
            PictureOption("u89_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u89_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u89_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u89_s2_p1_opt1_1", "Cermin", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u89_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        targetTranslation = "Handuk",
        correctAnswer = "Handuk",
        audioToSpeak = "毛巾",
        pictureOptions = listOf(
            PictureOption("u89_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s2_p1_opt2_1", "Handuk", "", R.drawable.art_rel_care, true),
            PictureOption("u89_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u89_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u89_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙膏",
        targetPinyin = "yágāo",
        targetTranslation = "Pasta gigi",
        correctAnswer = "Pasta gigi",
        audioToSpeak = "牙膏",
        pictureOptions = listOf(
            PictureOption("u89_s2_p1_q3_pc1_opt3", "Pasta gigi", "", R.drawable.art_med_healthy, true),
            PictureOption("u89_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u89_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u89_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u89_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p1_m3_1", "镜子", "jìngzi", "Cermin"),
            MatchPairItem("u89_s2_p1_m3_2", "毛巾", "máojīn", "Handuk"),
            MatchPairItem("u89_s2_p1_m3_3", "牙膏", "yágāo", "Pasta gigi")
        )
    ),

    Exercise(
        id = "u89_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cermin",
        sentenceWithBlank = "镜子 (________)",
        targetHanzi = "镜子",
        targetPinyin = "jìngzi",
        correctAnswer = "jingzi",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "镜子"
    ),

    Exercise(
        id = "u89_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Handuk",
        sentenceWithBlank = "毛巾 (________)",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        correctAnswer = "maojin",
        keyboardKeys = listOf("m", "a", "o", "j", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "毛巾"
    ),

    Exercise(
        id = "u89_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "墙上 有 一 面 镜子。",
        targetPinyin = "Qiángshàng yǒu yí miàn jìngzi.",
        targetTranslation = "Di dinding ada sebuah cermin.",
        correctAnswer = "Di dinding ada sebuah cermin.",
        audioToSpeak = "墙上有一面镜子。",
        options = listOf(
            "Di dinding ada sebuah cermin.",
            "Pasta gigi di rumah hampir habis.",
            "Setelah cuci muka lap kering dengan handuk.",
            "Saya lupa membawa kunci!"
        )
    ),

    Exercise(
        id = "u89_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 毛巾 很 干净。",
        targetPinyin = "Zhè tiáo máojīn hěn gānjìng.",
        targetTranslation = "Handuk ini sangat bersih.",
        correctAnswer = "Handuk ini sangat bersih.",
        illustrationRes = 0,
        audioToSpeak = "这条毛巾很干净。",
        options = listOf(
            "Handuk ini sangat bersih.",
            "Di dalam kotak ada apa?",
            "Tolong beri saya sebuah kantong.",
            "Saya menaruh kunci di atas meja."
        )
    ),

    Exercise(
        id = "u89_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dinding ada sebuah cermin.",
        targetHanzi = "墙上 有 一 面 镜子。",
        targetPinyin = "Qiángshàng yǒu yí miàn jìngzi.",
        wordChips = listOf("墙上:Qiángshàng", "面:miàn", "镜子。:jìngzi.", "一:yí", "有:yǒu"),
        correctAnswer = "墙上,有,一,面,镜子。",
        illustrationRes = 0,
        audioToSpeak = "墙上有一面镜子。"
    ),

    Exercise(
        id = "u89_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Handuk ini sangat bersih.",
        targetHanzi = "这 条 毛巾 很 干净。",
        targetPinyin = "Zhè tiáo máojīn hěn gānjìng.",
        wordChips = listOf("干净。:gānjìng.", "很:hěn", "条:tiáo", "这:Zhè", "毛巾:máojīn"),
        correctAnswer = "这,条,毛巾,很,干净。",
        audioToSpeak = "这条毛巾很干净。"
    )
)

val bab89Stage2Part2Exercises = listOf(
    Exercise(
        id = "u89_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        targetTranslation = "Handuk",
        correctAnswer = "Handuk",
        audioToSpeak = "毛巾",
        pictureOptions = listOf(
            PictureOption("u89_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u89_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u89_s2_p2_opt1_1", "Handuk", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u89_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙膏",
        targetPinyin = "yágāo",
        targetTranslation = "Pasta gigi",
        correctAnswer = "Pasta gigi",
        audioToSpeak = "牙膏",
        pictureOptions = listOf(
            PictureOption("u89_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u89_s2_p2_opt2_1", "Pasta gigi", "", R.drawable.art_med_healthy, true),
            PictureOption("u89_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u89_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u89_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镜子",
        targetPinyin = "jìngzi",
        targetTranslation = "Cermin",
        correctAnswer = "Cermin",
        audioToSpeak = "镜子",
        pictureOptions = listOf(
            PictureOption("u89_s2_p2_q3_pc1_opt2", "Cermin", "", R.drawable.art_child_boy, true),
            PictureOption("u89_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u89_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u89_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u89_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p2_m3_1", "镜子", "jìngzi", "Cermin"),
            MatchPairItem("u89_s2_p2_m3_2", "毛巾", "máojīn", "Handuk"),
            MatchPairItem("u89_s2_p2_m3_3", "牙膏", "yágāo", "Pasta gigi")
        )
    ),

    Exercise(
        id = "u89_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Handuk",
        sentenceWithBlank = "毛巾 (________)",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        correctAnswer = "maojin",
        keyboardKeys = listOf("m", "a", "o", "j", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "毛巾"
    ),

    Exercise(
        id = "u89_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasta gigi",
        sentenceWithBlank = "牙膏 (________)",
        targetHanzi = "牙膏",
        targetPinyin = "yágāo",
        correctAnswer = "yagao",
        keyboardKeys = listOf("y", "a", "g", "o", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "牙膏"
    ),

    Exercise(
        id = "u89_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 牙膏 快 用 完 了。",
        targetPinyin = "Jiālǐ yágāo kuài yòng wán le.",
        targetTranslation = "Pasta gigi di rumah hampir habis.",
        correctAnswer = "Pasta gigi di rumah hampir habis.",
        audioToSpeak = "家里牙膏快用完了。",
        options = listOf(
            "Pasta gigi di rumah hampir habis.",
            "Setelah cuci muka lap kering dengan handuk.",
            "Saya lupa membawa kunci!",
            "Di dalam kotak ada apa?"
        )
    ),

    Exercise(
        id = "u89_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "洗 完 脸 用 毛巾 擦干。",
        targetPinyin = "Xǐ wán liǎn yòng máojīn cāgān.",
        targetTranslation = "Setelah cuci muka lap kering dengan handuk.",
        correctAnswer = "Setelah cuci muka lap kering dengan handuk.",
        illustrationRes = 0,
        audioToSpeak = "洗完脸用毛巾擦干。",
        options = listOf(
            "Setelah cuci muka lap kering dengan handuk.",
            "Tolong beri saya sebuah kantong.",
            "Saya menaruh kunci di atas meja.",
            "Kamarmu terlalu berantakan."
        )
    ),

    Exercise(
        id = "u89_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasta gigi di rumah hampir habis.",
        targetHanzi = "家里 牙膏 快 用 完 了。",
        targetPinyin = "Jiālǐ yágāo kuài yòng wán le.",
        wordChips = listOf("了。:le.", "家里:Jiālǐ", "牙膏:yágāo", "用:yòng", "完:wán", "快:kuài"),
        correctAnswer = "家里,牙膏,快,用,完,了。",
        illustrationRes = 0,
        audioToSpeak = "家里牙膏快用完了。"
    ),

    Exercise(
        id = "u89_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah cuci muka lap kering dengan handuk.",
        targetHanzi = "洗 完 脸 用 毛巾 擦干。",
        targetPinyin = "Xǐ wán liǎn yòng máojīn cāgān.",
        wordChips = listOf("擦干。:cāgān.", "完:wán", "毛巾:máojīn", "脸:liǎn", "用:yòng", "洗:Xǐ"),
        correctAnswer = "洗,完,脸,用,毛巾,擦干。",
        audioToSpeak = "洗完脸用毛巾擦干。"
    )
)
