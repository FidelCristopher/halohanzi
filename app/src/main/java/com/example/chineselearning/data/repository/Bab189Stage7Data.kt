package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage7Part1Exercises = listOf(
    Exercise(
        id = "u189_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道菜放了太多辣椒",
        targetPinyin = "Zhè dào cài fàng le tài duō làjiāo",
        targetTranslation = "Masakan ini diberi terlalu banyak cabai.",
        dialogueSpeakerText = "自来水必须烧开才能喝",
        dialogueSpeakerPinyin = "Zìláishuǐ bìxū shāokāi cái néng hē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("辣椒:làjiāo", "菜:cài", "这:Zhè", "多:duō", "太:tài", "放:fàng", "道:dào", "了:le"),
        correctAnswer = "这,道,菜,放,了,太,多,辣椒",
        audioToSpeak = "这道菜放了太多辣椒"
    ),
    Exercise(
        id = "u189_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "自来水必须烧开才能喝",
        targetPinyin = "Zìláishuǐ bìxū shāokāi cái néng hē",
        targetTranslation = "Air keran harus dimasak mendidih baru boleh diminum.",
        dialogueSpeakerText = "这道菜放了太多辣椒",
        dialogueSpeakerPinyin = "Zhè dào cài fàng le tài duō làjiāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("必须:bìxū", "喝:hē", "才:cái", "自来水:Zìláishuǐ", "烧开:shāokāi", "能:néng"),
        correctAnswer = "自来水,必须,烧开,才,能,喝",
        audioToSpeak = "自来水必须烧开才能喝"
    ),
    Exercise(
        id = "u189_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道菜放了太多辣椒",
        targetPinyin = "Zhè dào cài fàng le tài duō làjiāo",
        targetTranslation = "Masakan ini diberi terlalu banyak cabai.",
        sentenceWithBlank = "____ 道 菜 放 了 太 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "辣椒:làjiāo", "菜:cài", "多:duō"),
        correctAnswer = "这,辣椒",
        audioToSpeak = "这道菜放了太多辣椒"
    ),
    Exercise(
        id = "u189_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "自来水必须烧开才能喝",
        targetPinyin = "Zìláishuǐ bìxū shāokāi cái néng hē",
        targetTranslation = "Air keran harus dimasak mendidih baru boleh diminum.",
        sentenceWithBlank = "____ 必须 烧开 才 能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("自来水:Zìláishuǐ", "喝:hē", "必须:bìxū", "才:cái"),
        correctAnswer = "自来水,喝",
        audioToSpeak = "自来水必须烧开才能喝"
    ),
    Exercise(
        id = "u189_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辣椒",
        targetPinyin = "làjiāo",
        targetTranslation = "cabai",
        correctAnswer = "cabai",
        audioToSpeak = "辣椒",
        pictureOptions = listOf(
            PictureOption("u189_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u189_s7_p1_opt1_1", "cabai", "", R.drawable.art_food_restaurant, true),
            PictureOption("u189_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u189_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自来水",
        targetPinyin = "zìláishuǐ",
        targetTranslation = "air keran / air ledeng",
        correctAnswer = "air keran / air ledeng",
        audioToSpeak = "自来水",
        pictureOptions = listOf(
            PictureOption("u189_s7_p1_opt2_1", "air keran / air ledeng", "", R.drawable.art_food_water, true),
            PictureOption("u189_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u189_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u189_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s7_p1_m3_1", "辣椒", "làjiāo", "cabai"),
            MatchPairItem("u189_s7_p1_m3_2", "自来水", "zìláishuǐ", "air keran / air ledeng")
        )
    ),

    Exercise(
        id = "u189_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cabai",
        sentenceWithBlank = "辣椒 (________)",
        targetHanzi = "辣椒",
        targetPinyin = "làjiāo",
        correctAnswer = "lajiao",
        keyboardKeys = listOf("l", "a", "j", "i", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "辣椒"
    ),

    Exercise(
        id = "u189_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air keran / air ledeng",
        sentenceWithBlank = "自来水 (________)",
        targetHanzi = "自来水",
        targetPinyin = "zìláishuǐ",
        correctAnswer = "zilaishui",
        keyboardKeys = listOf("z", "i", "l", "a", "s", "h", "u", "e", "o", "n", "g", "t"),
        audioToSpeak = "自来水"
    ),

    Exercise(
        id = "u189_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 菜 放 了 太 多 辣椒",
        targetPinyin = "Zhè dào cài fàng le tài duō làjiāo",
        targetTranslation = "Masakan ini diberi terlalu banyak cabai.",
        correctAnswer = "Masakan ini diberi terlalu banyak cabai.",
        audioToSpeak = "这道菜放了太多辣椒",
        options = listOf(
            "Masakan ini diberi terlalu banyak cabai.",
            "Tumbuhan ini sangat langka di alam liar.",
            "Jangan menekan dirimu sendiri terlalu keras.",
            "Tugas hari ini jangan sampai ditunda ke besok."
        )
    ),

    Exercise(
        id = "u189_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "自来水 必须 烧开 才 能 喝",
        targetPinyin = "Zìláishuǐ bìxū shāokāi cái néng hē",
        targetTranslation = "Air keran harus dimasak mendidih baru boleh diminum.",
        correctAnswer = "Air keran harus dimasak mendidih baru boleh diminum.",
        illustrationRes = 0,
        audioToSpeak = "自来水必须烧开才能喝",
        options = listOf(
            "Air keran harus dimasak mendidih baru boleh diminum.",
            "Memeriksa daya penglihatan secara rutin sangat penting.",
            "Masakan ini diberi terlalu banyak cabai.",
            "Saya tidak tahan makan cabai yang terlalu pedas."
        )
    ),

    Exercise(
        id = "u189_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan ini diberi terlalu banyak cabai.",
        targetHanzi = "这 道 菜 放 了 太 多 辣椒",
        targetPinyin = "Zhè dào cài fàng le tài duō làjiāo",
        wordChips = listOf("辣椒:làjiāo", "菜:cài", "这:Zhè", "多:duō", "太:tài", "放:fàng", "道:dào", "了:le"),
        correctAnswer = "这,道,菜,放,了,太,多,辣椒",
        illustrationRes = 0,
        audioToSpeak = "这道菜放了太多辣椒"
    ),

    Exercise(
        id = "u189_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air keran harus dimasak mendidih baru boleh diminum.",
        targetHanzi = "自来水 必须 烧开 才 能 喝",
        targetPinyin = "Zìláishuǐ bìxū shāokāi cái néng hē",
        wordChips = listOf("必须:bìxū", "喝:hē", "才:cái", "自来水:Zìláishuǐ", "烧开:shāokāi", "能:néng"),
        correctAnswer = "自来水,必须,烧开,才,能,喝",
        audioToSpeak = "自来水必须烧开才能喝"
    )
)

val bab189Stage7Part2Exercises = listOf(
    Exercise(
        id = "u189_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自来水",
        targetPinyin = "zìláishuǐ",
        targetTranslation = "air keran / air ledeng",
        correctAnswer = "air keran / air ledeng",
        audioToSpeak = "自来水",
        pictureOptions = listOf(
            PictureOption("u189_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s7_p2_opt1_1", "air keran / air ledeng", "", R.drawable.art_food_water, true),
            PictureOption("u189_s7_p2_opt1_3", "air", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u189_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辣椒",
        targetPinyin = "làjiāo",
        targetTranslation = "cabai",
        correctAnswer = "cabai",
        audioToSpeak = "辣椒",
        pictureOptions = listOf(
            PictureOption("u189_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s7_p2_q2_pc1_opt2", "cabai", "", R.drawable.art_food_restaurant, true),
            PictureOption("u189_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u189_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s7_p2_m2_1", "辣椒", "làjiāo", "cabai"),
            MatchPairItem("u189_s7_p2_m2_2", "自来水", "zìláishuǐ", "air keran / air ledeng")
        )
    ),

    Exercise(
        id = "u189_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air keran / air ledeng",
        sentenceWithBlank = "自来水 (________)",
        targetHanzi = "自来水",
        targetPinyin = "zìláishuǐ",
        correctAnswer = "zilaishui",
        keyboardKeys = listOf("z", "i", "l", "a", "s", "h", "u", "e", "o", "n", "g", "t"),
        audioToSpeak = "自来水"
    ),

    Exercise(
        id = "u189_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 吃 不 了 太 辣 的 辣椒",
        targetPinyin = "Wǒ chī bù liǎo tài là de làjiāo",
        targetTranslation = "Saya tidak tahan makan cabai yang terlalu pedas.",
        correctAnswer = "Saya tidak tahan makan cabai yang terlalu pedas.",
        audioToSpeak = "我吃不了太辣的辣椒",
        options = listOf(
            "Saya tidak tahan makan cabai yang terlalu pedas.",
            "Jangan menekan dirimu sendiri terlalu keras.",
            "Tugas hari ini jangan sampai ditunda ke besok.",
            "Tali sepatu longgar, cepat ikat dengan baik."
        )
    ),

    Exercise(
        id = "u189_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 记得 关 好 自来水 龙头",
        targetPinyin = "Qǐng jìde guān hǎo zìláishuǐ lóngtóu",
        targetTranslation = "Tolong ingat tutup keran air dengan rapat.",
        correctAnswer = "Tolong ingat tutup keran air dengan rapat.",
        illustrationRes = 0,
        audioToSpeak = "请记得关好自来水龙头",
        options = listOf(
            "Tolong ingat tutup keran air dengan rapat.",
            "Masakan ini diberi terlalu banyak cabai.",
            "Air keran harus dimasak mendidih baru boleh diminum.",
            "Saya tidak tahan makan cabai yang terlalu pedas."
        )
    ),

    Exercise(
        id = "u189_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak tahan makan cabai yang terlalu pedas.",
        targetHanzi = "我 吃 不 了 太 辣 的 辣椒",
        targetPinyin = "Wǒ chī bù liǎo tài là de làjiāo",
        wordChips = listOf("我:Wǒ", "的:de", "吃:chī", "太:tài", "不:bù", "了:liǎo", "辣:là", "辣椒:làjiāo"),
        correctAnswer = "我,吃,不,了,太,辣,的,辣椒",
        illustrationRes = 0,
        audioToSpeak = "我吃不了太辣的辣椒"
    ),

    Exercise(
        id = "u189_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong ingat tutup keran air dengan rapat.",
        targetHanzi = "请 记得 关 好 自来水 龙头",
        targetPinyin = "Qǐng jìde guān hǎo zìláishuǐ lóngtóu",
        wordChips = listOf("龙头:lóngtóu", "自来水:zìláishuǐ", "关:guān", "请:Qǐng", "好:hǎo", "记得:jìde"),
        correctAnswer = "请,记得,关,好,自来水,龙头",
        audioToSpeak = "请记得关好自来水龙头"
    )
)
