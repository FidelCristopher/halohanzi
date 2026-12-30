package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage3Part1Exercises = listOf(
    Exercise(
        id = "u89_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我忘带钥匙了！",
        targetPinyin = "Wǒ wàng dài yàoshi le!",
        targetTranslation = "Saya lupa membawa kunci!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "了！:le!", "钥匙:yàoshi", "带:dài", "忘:wàng"),
        correctAnswer = "我,忘,带,钥匙,了！",
        audioToSpeak = "我忘带钥匙了！"
    ),
    Exercise(
        id = "u89_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "盒子里是什么？",
        targetPinyin = "Hézi lǐ shì shénme?",
        targetTranslation = "Di dalam kotak ada apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "盒子:Hézi", "里:lǐ", "什么？:shénme?"),
        correctAnswer = "盒子,里,是,什么？",
        audioToSpeak = "盒子里是什么？"
    ),
    Exercise(
        id = "u89_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我忘带钥匙了！",
        targetPinyin = "Wǒ wàng dài yàoshi le!",
        targetTranslation = "Saya lupa membawa kunci!",
        sentenceWithBlank = "____ 忘 带 钥匙 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了！:le!", "钥匙:yàoshi", "带:dài"),
        correctAnswer = "我,了！",
        audioToSpeak = "我忘带钥匙了！"
    ),
    Exercise(
        id = "u89_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "盒子里是什么？",
        targetPinyin = "Hézi lǐ shì shénme?",
        targetTranslation = "Di dalam kotak ada apa?",
        sentenceWithBlank = "____ 里 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("盒子:Hézi", "什么？:shénme?", "是:shì", "里:lǐ"),
        correctAnswer = "盒子,什么？",
        audioToSpeak = "盒子里是什么？"
    ),
    Exercise(
        id = "u89_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒子",
        targetPinyin = "hézi",
        targetTranslation = "Kotak",
        correctAnswer = "Kotak",
        audioToSpeak = "盒子",
        pictureOptions = listOf(
            PictureOption("u89_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s3_p1_opt1_1", "Kotak", "", R.drawable.art_child_boy, true),
            PictureOption("u89_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u89_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u89_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        targetTranslation = "Tas / kantong",
        correctAnswer = "Tas / kantong",
        audioToSpeak = "袋子",
        pictureOptions = listOf(
            PictureOption("u89_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s3_p1_opt2_1", "Tas / kantong", "", R.drawable.art_child_boy, true),
            PictureOption("u89_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u89_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钥匙",
        targetPinyin = "yàoshi",
        targetTranslation = "Kunci",
        correctAnswer = "Kunci",
        audioToSpeak = "钥匙",
        pictureOptions = listOf(
            PictureOption("u89_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s3_p1_q3_pc1_opt1", "Kunci", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u89_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u89_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u89_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p1_m3_1", "盒子", "hézi", "Kotak"),
            MatchPairItem("u89_s3_p1_m3_2", "袋子", "dàizi", "Tas / kantong"),
            MatchPairItem("u89_s3_p1_m3_3", "钥匙", "yàoshi", "Kunci")
        )
    ),

    Exercise(
        id = "u89_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kotak",
        sentenceWithBlank = "盒子 (________)",
        targetHanzi = "盒子",
        targetPinyin = "hézi",
        correctAnswer = "hezi",
        keyboardKeys = listOf("h", "e", "z", "i", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "盒子"
    ),

    Exercise(
        id = "u89_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tas / kantong",
        sentenceWithBlank = "袋子 (________)",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        correctAnswer = "daizi",
        keyboardKeys = listOf("d", "a", "i", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "袋子"
    ),

    Exercise(
        id = "u89_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 忘 带 钥匙 了！",
        targetPinyin = "Wǒ wàng dài yàoshi le!",
        targetTranslation = "Saya lupa membawa kunci!",
        correctAnswer = "Saya lupa membawa kunci!",
        audioToSpeak = "我忘带钥匙了！",
        options = listOf(
            "Saya lupa membawa kunci!",
            "Setelah cuci muka lap kering dengan handuk.",
            "Di dalam kotak ada apa?",
            "Tolong beri saya sebuah kantong."
        )
    ),

    Exercise(
        id = "u89_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "盒子 里 是 什么？",
        targetPinyin = "Hézi lǐ shì shénme?",
        targetTranslation = "Di dalam kotak ada apa?",
        correctAnswer = "Di dalam kotak ada apa?",
        illustrationRes = 0,
        audioToSpeak = "盒子里是什么？",
        options = listOf(
            "Di dalam kotak ada apa?",
            "Kamarmu terlalu berantakan.",
            "Saya sedang mengemas koper.",
            "Tolong bantu saya menata buku-buku ini."
        )
    ),

    Exercise(
        id = "u89_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lupa membawa kunci!",
        targetHanzi = "我 忘 带 钥匙 了！",
        targetPinyin = "Wǒ wàng dài yàoshi le!",
        wordChips = listOf("我:Wǒ", "了！:le!", "钥匙:yàoshi", "带:dài", "忘:wàng"),
        correctAnswer = "我,忘,带,钥匙,了！",
        illustrationRes = 0,
        audioToSpeak = "我忘带钥匙了！"
    ),

    Exercise(
        id = "u89_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kotak ada apa?",
        targetHanzi = "盒子 里 是 什么？",
        targetPinyin = "Hézi lǐ shì shénme?",
        wordChips = listOf("是:shì", "盒子:Hézi", "里:lǐ", "什么？:shénme?"),
        correctAnswer = "盒子,里,是,什么？",
        audioToSpeak = "盒子里是什么？"
    )
)

val bab89Stage3Part2Exercises = listOf(
    Exercise(
        id = "u89_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        targetTranslation = "Tas / kantong",
        correctAnswer = "Tas / kantong",
        audioToSpeak = "袋子",
        pictureOptions = listOf(
            PictureOption("u89_s3_p2_opt1_1", "Tas / kantong", "", R.drawable.art_child_boy, true),
            PictureOption("u89_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u89_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u89_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u89_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钥匙",
        targetPinyin = "yàoshi",
        targetTranslation = "Kunci",
        correctAnswer = "Kunci",
        audioToSpeak = "钥匙",
        pictureOptions = listOf(
            PictureOption("u89_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u89_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s3_p2_opt2_1", "Kunci", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u89_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u89_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒子",
        targetPinyin = "hézi",
        targetTranslation = "Kotak",
        correctAnswer = "Kotak",
        audioToSpeak = "盒子",
        pictureOptions = listOf(
            PictureOption("u89_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u89_s3_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s3_p2_q3_pc1_opt3", "Kotak", "", R.drawable.art_child_boy, true),
            PictureOption("u89_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u89_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p2_m3_1", "盒子", "hézi", "Kotak"),
            MatchPairItem("u89_s3_p2_m3_2", "袋子", "dàizi", "Tas / kantong"),
            MatchPairItem("u89_s3_p2_m3_3", "钥匙", "yàoshi", "Kunci")
        )
    ),

    Exercise(
        id = "u89_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tas / kantong",
        sentenceWithBlank = "袋子 (________)",
        targetHanzi = "袋子",
        targetPinyin = "dàizi",
        correctAnswer = "daizi",
        keyboardKeys = listOf("d", "a", "i", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "袋子"
    ),

    Exercise(
        id = "u89_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kunci",
        sentenceWithBlank = "钥匙 (________)",
        targetHanzi = "钥匙",
        targetPinyin = "yàoshi",
        correctAnswer = "yaoshi",
        keyboardKeys = listOf("y", "a", "o", "s", "h", "i", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "钥匙"
    ),

    Exercise(
        id = "u89_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一 个 袋子。",
        targetPinyin = "Qǐng gěi wǒ yí ge dàizi.",
        targetTranslation = "Tolong beri saya sebuah kantong.",
        correctAnswer = "Tolong beri saya sebuah kantong.",
        audioToSpeak = "请给我一个袋子。",
        options = listOf(
            "Tolong beri saya sebuah kantong.",
            "Saya lupa membawa kunci!",
            "Di dalam kotak ada apa?",
            "Saya menaruh kunci di atas meja."
        )
    ),

    Exercise(
        id = "u89_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 钥匙 放 在 桌上。",
        targetPinyin = "Wǒ bǎ yàoshi fàng zài zhuōshàng.",
        targetTranslation = "Saya menaruh kunci di atas meja.",
        correctAnswer = "Saya menaruh kunci di atas meja.",
        illustrationRes = 0,
        audioToSpeak = "我把钥匙放在桌上。",
        options = listOf(
            "Saya menaruh kunci di atas meja.",
            "Saya sedang mengemas koper.",
            "Tolong bantu saya menata buku-buku ini.",
            "Setelah makan mari kita merapikan meja bersama."
        )
    ),

    Exercise(
        id = "u89_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beri saya sebuah kantong.",
        targetHanzi = "请 给 我 一 个 袋子。",
        targetPinyin = "Qǐng gěi wǒ yí ge dàizi.",
        wordChips = listOf("一:yí", "个:ge", "请:Qǐng", "我:wǒ", "给:gěi", "袋子。:dàizi."),
        correctAnswer = "请,给,我,一,个,袋子。",
        illustrationRes = 0,
        audioToSpeak = "请给我一个袋子。"
    ),

    Exercise(
        id = "u89_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menaruh kunci di atas meja.",
        targetHanzi = "我 把 钥匙 放 在 桌上。",
        targetPinyin = "Wǒ bǎ yàoshi fàng zài zhuōshàng.",
        wordChips = listOf("把:bǎ", "钥匙:yàoshi", "在:zài", "桌上。:zhuōshàng.", "放:fàng", "我:Wǒ"),
        correctAnswer = "我,把,钥匙,放,在,桌上。",
        audioToSpeak = "我把钥匙放在桌上。"
    )
)
