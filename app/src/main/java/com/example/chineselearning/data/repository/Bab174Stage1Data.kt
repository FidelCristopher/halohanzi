package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage1Part1Exercises = listOf(
    Exercise(
        id = "u174_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一座古城。",
        targetPinyin = "Zhèshì yízuò gǔchéng.",
        targetTranslation = "Ini adalah sebuah kota kuno.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一座:yízuò", "这是:Zhèshì", "古城。:gǔchéng."),
        correctAnswer = "这是,一座,古城。",
        audioToSpeak = "这是一座古城。"
    ),
    Exercise(
        id = "u174_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很古老。",
        targetPinyin = "Zhège gùshi hěn gǔlǎo.",
        targetTranslation = "Cerita ini sangat kuno.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "很:hěn", "故事:gùshi", "古老。:gǔlǎo."),
        correctAnswer = "这个,故事,很,古老。",
        audioToSpeak = "这个故事很古老。"
    ),
    Exercise(
        id = "u174_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一座古城。",
        targetPinyin = "Zhèshì yízuò gǔchéng.",
        targetTranslation = "Ini adalah sebuah kota kuno.",
        sentenceWithBlank = "____ 一座 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "古城。:gǔchéng.", "一座:yízuò", "这个:Zhège"),
        correctAnswer = "这是,古城。",
        audioToSpeak = "这是一座古城。"
    ),
    Exercise(
        id = "u174_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很古老。",
        targetPinyin = "Zhège gùshi hěn gǔlǎo.",
        targetTranslation = "Cerita ini sangat kuno.",
        sentenceWithBlank = "____ 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "古老。:gǔlǎo.", "很:hěn", "故事:gùshi"),
        correctAnswer = "这个,古老。",
        audioToSpeak = "这个故事很古老。"
    ),
    Exercise(
        id = "u174_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古",
        targetPinyin = "gǔ",
        targetTranslation = "Kuno",
        correctAnswer = "Kuno",
        audioToSpeak = "古",
        pictureOptions = listOf(
            PictureOption("u174_s1_p1_opt1_1", "Kuno", "", R.drawable.art_rel_couple, true),
            PictureOption("u174_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u174_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u174_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        targetTranslation = "Zaman kuno",
        correctAnswer = "Zaman kuno",
        audioToSpeak = "古代",
        pictureOptions = listOf(
            PictureOption("u174_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s1_p1_opt2_1", "Zaman kuno", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u174_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古老",
        targetPinyin = "gǔlǎo",
        targetTranslation = "Kuno / tua",
        correctAnswer = "Kuno / tua",
        audioToSpeak = "古老",
        pictureOptions = listOf(
            PictureOption("u174_s1_p1_q3_pc1_opt4", "Kuno / tua", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u174_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u174_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u174_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s1_p1_m3_1", "古", "gǔ", "Kuno"),
            MatchPairItem("u174_s1_p1_m3_2", "古代", "gǔdài", "Zaman kuno"),
            MatchPairItem("u174_s1_p1_m3_3", "古老", "gǔlǎo", "Kuno / tua")
        )
    ),

    Exercise(
        id = "u174_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuno",
        sentenceWithBlank = "古 (________)",
        targetHanzi = "古",
        targetPinyin = "gǔ",
        correctAnswer = "gu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "古"
    ),

    Exercise(
        id = "u174_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Zaman kuno",
        sentenceWithBlank = "古代 (________)",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        correctAnswer = "gudai",
        keyboardKeys = listOf("g", "u", "d", "a", "i", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "古代"
    ),

    Exercise(
        id = "u174_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 一座 古城。",
        targetPinyin = "Zhèshì yízuò gǔchéng.",
        targetTranslation = "Ini adalah sebuah kota kuno.",
        correctAnswer = "Ini adalah sebuah kota kuno.",
        audioToSpeak = "这是一座古城。",
        options = listOf(
            "Ini adalah sebuah kota kuno.",
            "Imlek adalah hari raya tradisional.",
            "Ini adalah sebuah legenda yang indah.",
            "Setiap daerah memiliki adat istiadatnya sendiri."
        )
    ),

    Exercise(
        id = "u174_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 故事 很 古老。",
        targetPinyin = "Zhège gùshi hěn gǔlǎo.",
        targetTranslation = "Cerita ini sangat kuno.",
        correctAnswer = "Cerita ini sangat kuno.",
        illustrationRes = 0,
        audioToSpeak = "这个故事很古老。",
        options = listOf(
            "Cerita ini sangat kuno.",
            "Setiap daerah memiliki adat istiadatnya sendiri.",
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Budaya Tionghoa sangat kaya."
        )
    ),

    Exercise(
        id = "u174_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah sebuah kota kuno.",
        targetHanzi = "这是 一座 古城。",
        targetPinyin = "Zhèshì yízuò gǔchéng.",
        wordChips = listOf("一座:yízuò", "这是:Zhèshì", "古城。:gǔchéng."),
        correctAnswer = "这是,一座,古城。",
        illustrationRes = 0,
        audioToSpeak = "这是一座古城。"
    ),

    Exercise(
        id = "u174_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cerita ini sangat kuno.",
        targetHanzi = "这个 故事 很 古老。",
        targetPinyin = "Zhège gùshi hěn gǔlǎo.",
        wordChips = listOf("这个:Zhège", "很:hěn", "故事:gùshi", "古老。:gǔlǎo."),
        correctAnswer = "这个,故事,很,古老。",
        audioToSpeak = "这个故事很古老。"
    )
)

val bab174Stage1Part2Exercises = listOf(
    Exercise(
        id = "u174_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        targetTranslation = "Zaman kuno",
        correctAnswer = "Zaman kuno",
        audioToSpeak = "古代",
        pictureOptions = listOf(
            PictureOption("u174_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u174_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s1_p2_opt1_1", "Zaman kuno", "", R.drawable.art_fam_home, true),
            PictureOption("u174_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u174_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古老",
        targetPinyin = "gǔlǎo",
        targetTranslation = "Kuno / tua",
        correctAnswer = "Kuno / tua",
        audioToSpeak = "古老",
        pictureOptions = listOf(
            PictureOption("u174_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s1_p2_opt2_1", "Kuno / tua", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u174_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古",
        targetPinyin = "gǔ",
        targetTranslation = "Kuno",
        correctAnswer = "Kuno",
        audioToSpeak = "古",
        pictureOptions = listOf(
            PictureOption("u174_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s1_p2_q3_pc1_opt3", "Kuno", "", R.drawable.art_rel_couple, true),
            PictureOption("u174_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u174_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s1_p2_m3_1", "古", "gǔ", "Kuno"),
            MatchPairItem("u174_s1_p2_m3_2", "古代", "gǔdài", "Zaman kuno"),
            MatchPairItem("u174_s1_p2_m3_3", "古老", "gǔlǎo", "Kuno / tua")
        )
    ),

    Exercise(
        id = "u174_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Zaman kuno",
        sentenceWithBlank = "古代 (________)",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        correctAnswer = "gudai",
        keyboardKeys = listOf("g", "u", "d", "a", "i", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "古代"
    ),

    Exercise(
        id = "u174_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuno / tua",
        sentenceWithBlank = "古老 (________)",
        targetHanzi = "古老",
        targetPinyin = "gǔlǎo",
        correctAnswer = "gulao",
        keyboardKeys = listOf("g", "u", "l", "a", "o", "e", "i", "n", "h", "s", "t", "m"),
        audioToSpeak = "古老"
    ),

    Exercise(
        id = "u174_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 中国 古代 历史。",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó gǔdài lìshǐ.",
        targetTranslation = "Saya sangat menyukai sejarah zaman kuno Tiongkok.",
        correctAnswer = "Saya sangat menyukai sejarah zaman kuno Tiongkok.",
        audioToSpeak = "我很喜欢中国古代历史。",
        options = listOf(
            "Saya sangat menyukai sejarah zaman kuno Tiongkok.",
            "Ini adalah sebuah legenda yang indah.",
            "Setiap daerah memiliki adat istiadatnya sendiri.",
            "Kita harus mempelajari budaya tradisional yang unggul."
        )
    ),

    Exercise(
        id = "u174_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "村子 里 有 一棵 古老 的树。",
        targetPinyin = "Cūnzi lǐ yǒu yìkē gǔlǎo deshù.",
        targetTranslation = "Di desa ada sebatang pohon yang sangat tua.",
        correctAnswer = "Di desa ada sebatang pohon yang sangat tua.",
        illustrationRes = 0,
        audioToSpeak = "村子里有一棵古老的树。",
        options = listOf(
            "Di desa ada sebatang pohon yang sangat tua.",
            "Kita harus mempelajari budaya tradisional yang unggul.",
            "Budaya Tionghoa sangat kaya.",
            "Saya suka pakaian suku Han."
        )
    ),

    Exercise(
        id = "u174_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat menyukai sejarah zaman kuno Tiongkok.",
        targetHanzi = "我 很 喜欢 中国 古代 历史。",
        targetPinyin = "Wǒ hěn xǐhuan Zhōngguó gǔdài lìshǐ.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "历史。:lìshǐ.", "古代:gǔdài", "中国:Zhōngguó", "很:hěn"),
        correctAnswer = "我,很,喜欢,中国,古代,历史。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢中国古代历史。"
    ),

    Exercise(
        id = "u174_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di desa ada sebatang pohon yang sangat tua.",
        targetHanzi = "村子 里 有 一棵 古老 的树。",
        targetPinyin = "Cūnzi lǐ yǒu yìkē gǔlǎo deshù.",
        wordChips = listOf("有:yǒu", "古老:gǔlǎo", "的树。:deshù.", "村子:Cūnzi", "里:lǐ", "一棵:yìkē"),
        correctAnswer = "村子,里,有,一棵,古老,的树。",
        audioToSpeak = "村子里有一棵古老的树。"
    )
)
