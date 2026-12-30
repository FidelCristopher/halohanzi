package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage4Part1Exercises = listOf(
    Exercise(
        id = "u85_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "海洋非常大。",
        targetPinyin = "Hǎiyáng fēicháng dà.",
        targetTranslation = "Samudra sangat luas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("海洋:Hǎiyáng", "非常:fēicháng", "大。:dà."),
        correctAnswer = "海洋,非常,大。",
        audioToSpeak = "海洋非常大。"
    ),
    Exercise(
        id = "u85_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "森林里有很多树。",
        targetPinyin = "Sēnlín lǐ yǒu hěnduō shù.",
        targetTranslation = "Di dalam hutan ada banyak pohon.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "森林:Sēnlín", "树。:shù.", "里:lǐ", "很多:hěnduō"),
        correctAnswer = "森林,里,有,很多,树。",
        audioToSpeak = "森林里有很多树。"
    ),
    Exercise(
        id = "u85_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "海洋非常大。",
        targetPinyin = "Hǎiyáng fēicháng dà.",
        targetTranslation = "Samudra sangat luas.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("海洋:Hǎiyáng", "大。:dà.", "非常:fēicháng", "有:yǒu"),
        correctAnswer = "海洋,大。",
        audioToSpeak = "海洋非常大。"
    ),
    Exercise(
        id = "u85_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "森林里有很多树。",
        targetPinyin = "Sēnlín lǐ yǒu hěnduō shù.",
        targetTranslation = "Di dalam hutan ada banyak pohon.",
        sentenceWithBlank = "____ 里 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("森林:Sēnlín", "树。:shù.", "有:yǒu", "里:lǐ"),
        correctAnswer = "森林,树。",
        audioToSpeak = "森林里有很多树。"
    ),
    Exercise(
        id = "u85_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海洋",
        targetPinyin = "hǎiyáng",
        targetTranslation = "Samudra / lautan",
        correctAnswer = "Samudra / lautan",
        audioToSpeak = "海洋",
        pictureOptions = listOf(
            PictureOption("u85_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s4_p1_opt1_1", "Samudra / lautan", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u85_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u85_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        targetTranslation = "Sungai besar",
        correctAnswer = "Sungai besar",
        audioToSpeak = "江",
        pictureOptions = listOf(
            PictureOption("u85_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u85_s4_p1_opt2_1", "Sungai besar", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u85_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "森林",
        targetPinyin = "sēnlín",
        targetTranslation = "Hutan",
        correctAnswer = "Hutan",
        audioToSpeak = "森林",
        pictureOptions = listOf(
            PictureOption("u85_s4_p1_q3_pc1_opt2", "Hutan", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u85_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p1_m3_1", "海洋", "hǎiyáng", "Samudra / lautan"),
            MatchPairItem("u85_s4_p1_m3_2", "江", "jiāng", "Sungai besar"),
            MatchPairItem("u85_s4_p1_m3_3", "森林", "sēnlín", "Hutan")
        )
    ),

    Exercise(
        id = "u85_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Samudra / lautan",
        sentenceWithBlank = "海洋 (________)",
        targetHanzi = "海洋",
        targetPinyin = "hǎiyáng",
        correctAnswer = "haiyang",
        keyboardKeys = listOf("h", "a", "i", "y", "n", "g", "e", "o", "u", "s", "t", "l"),
        audioToSpeak = "海洋"
    ),

    Exercise(
        id = "u85_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungai besar",
        sentenceWithBlank = "江 (________)",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "江"
    ),

    Exercise(
        id = "u85_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "海洋 非常 大。",
        targetPinyin = "Hǎiyáng fēicháng dà.",
        targetTranslation = "Samudra sangat luas.",
        correctAnswer = "Samudra sangat luas.",
        audioToSpeak = "海洋非常大。",
        options = listOf(
            "Samudra sangat luas.",
            "Kamu berasal dari provinsi mana?",
            "Saya tinggal di distrik timur kota ini.",
            "Pemandangan provinsi ini sangat mempesona."
        )
    ),

    Exercise(
        id = "u85_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "森林 里 有 很多 树。",
        targetPinyin = "Sēnlín lǐ yǒu hěnduō shù.",
        targetTranslation = "Di dalam hutan ada banyak pohon.",
        correctAnswer = "Di dalam hutan ada banyak pohon.",
        illustrationRes = 0,
        audioToSpeak = "森林里有很多树。",
        options = listOf(
            "Di dalam hutan ada banyak pohon.",
            "Kita harus melindungi lautan dan hutan.",
            "Pedesaan sangat tenang.",
            "Silakan lihat gambar ini."
        )
    ),

    Exercise(
        id = "u85_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Samudra sangat luas.",
        targetHanzi = "海洋 非常 大。",
        targetPinyin = "Hǎiyáng fēicháng dà.",
        wordChips = listOf("海洋:Hǎiyáng", "非常:fēicháng", "大。:dà."),
        correctAnswer = "海洋,非常,大。",
        illustrationRes = 0,
        audioToSpeak = "海洋非常大。"
    ),

    Exercise(
        id = "u85_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hutan ada banyak pohon.",
        targetHanzi = "森林 里 有 很多 树。",
        targetPinyin = "Sēnlín lǐ yǒu hěnduō shù.",
        wordChips = listOf("有:yǒu", "森林:Sēnlín", "树。:shù.", "里:lǐ", "很多:hěnduō"),
        correctAnswer = "森林,里,有,很多,树。",
        audioToSpeak = "森林里有很多树。"
    )
)

val bab85Stage4Part2Exercises = listOf(
    Exercise(
        id = "u85_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        targetTranslation = "Sungai besar",
        correctAnswer = "Sungai besar",
        audioToSpeak = "江",
        pictureOptions = listOf(
            PictureOption("u85_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s4_p2_opt1_1", "Sungai besar", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u85_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "森林",
        targetPinyin = "sēnlín",
        targetTranslation = "Hutan",
        correctAnswer = "Hutan",
        audioToSpeak = "森林",
        pictureOptions = listOf(
            PictureOption("u85_s4_p2_opt2_1", "Hutan", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s4_p2_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u85_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海洋",
        targetPinyin = "hǎiyáng",
        targetTranslation = "Samudra / lautan",
        correctAnswer = "Samudra / lautan",
        audioToSpeak = "海洋",
        pictureOptions = listOf(
            PictureOption("u85_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u85_s4_p2_q3_pc1_opt4", "Samudra / lautan", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u85_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s4_p2_m3_1", "海洋", "hǎiyáng", "Samudra / lautan"),
            MatchPairItem("u85_s4_p2_m3_2", "江", "jiāng", "Sungai besar"),
            MatchPairItem("u85_s4_p2_m3_3", "森林", "sēnlín", "Hutan")
        )
    ),

    Exercise(
        id = "u85_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sungai besar",
        sentenceWithBlank = "江 (________)",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "江"
    ),

    Exercise(
        id = "u85_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hutan",
        sentenceWithBlank = "森林 (________)",
        targetHanzi = "森林",
        targetPinyin = "sēnlín",
        correctAnswer = "senlin",
        keyboardKeys = listOf("s", "e", "n", "l", "i", "a", "o", "u", "g", "h", "t", "m"),
        audioToSpeak = "森林"
    ),

    Exercise(
        id = "u85_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 江 的 水 非常 清澈。",
        targetPinyin = "Zhètiáo jiāng de shuǐ fēicháng qīngchè.",
        targetTranslation = "Air sungai besar ini sangat jernih.",
        correctAnswer = "Air sungai besar ini sangat jernih.",
        audioToSpeak = "这条江的水非常清澈。",
        options = listOf(
            "Air sungai besar ini sangat jernih.",
            "Saya tinggal di distrik timur kota ini.",
            "Pemandangan provinsi ini sangat mempesona.",
            "Samudra sangat luas."
        )
    ),

    Exercise(
        id = "u85_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 保护 海洋 和 森林。",
        targetPinyin = "Wǒmen yào bǎohù hǎiyáng hé sēnlín.",
        targetTranslation = "Kita harus melindungi lautan dan hutan.",
        correctAnswer = "Kita harus melindungi lautan dan hutan.",
        illustrationRes = 0,
        audioToSpeak = "我们要保护海洋和森林。",
        options = listOf(
            "Kita harus melindungi lautan dan hutan.",
            "Pedesaan sangat tenang.",
            "Silakan lihat gambar ini.",
            "Kakek dan nenek selalu tinggal di pedesaan."
        )
    ),

    Exercise(
        id = "u85_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sungai besar ini sangat jernih.",
        targetHanzi = "这条 江 的 水 非常 清澈。",
        targetPinyin = "Zhètiáo jiāng de shuǐ fēicháng qīngchè.",
        wordChips = listOf("这条:Zhètiáo", "江:jiāng", "水:shuǐ", "的:de", "非常:fēicháng", "清澈。:qīngchè."),
        correctAnswer = "这条,江,的,水,非常,清澈。",
        illustrationRes = 0,
        audioToSpeak = "这条江的水非常清澈。"
    ),

    Exercise(
        id = "u85_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus melindungi lautan dan hutan.",
        targetHanzi = "我们 要 保护 海洋 和 森林。",
        targetPinyin = "Wǒmen yào bǎohù hǎiyáng hé sēnlín.",
        wordChips = listOf("要:yào", "海洋:hǎiyáng", "我们:Wǒmen", "保护:bǎohù", "和:hé", "森林。:sēnlín."),
        correctAnswer = "我们,要,保护,海洋,和,森林。",
        audioToSpeak = "我们要保护海洋和森林。"
    )
)
