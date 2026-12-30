package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage2Part1Exercises = listOf(
    Exercise(
        id = "u74_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是什么牌子？",
        targetPinyin = "Zhèshì shénme páizi?",
        targetTranslation = "Ini merek apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("牌子？:páizi?", "什么:shénme", "这是:Zhèshì"),
        correctAnswer = "这是,什么,牌子？",
        audioToSpeak = "这是什么牌子？"
    ),
    Exercise(
        id = "u74_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个消息是假的。",
        targetPinyin = "Zhège xiāoxi shì jiǎde.",
        targetTranslation = "Berita ini palsu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("假的。:jiǎde.", "是:shì", "这个:Zhège", "消息:xiāoxi"),
        correctAnswer = "这个,消息,是,假的。",
        audioToSpeak = "这个消息是假的。"
    ),
    Exercise(
        id = "u74_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是什么牌子？",
        targetPinyin = "Zhèshì shénme páizi?",
        targetTranslation = "Ini merek apa?",
        sentenceWithBlank = "____ 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "牌子？:páizi?", "什么:shénme", "假的。:jiǎde."),
        correctAnswer = "这是,牌子？",
        audioToSpeak = "这是什么牌子？"
    ),
    Exercise(
        id = "u74_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个消息是假的。",
        targetPinyin = "Zhège xiāoxi shì jiǎde.",
        targetTranslation = "Berita ini palsu.",
        sentenceWithBlank = "____ 消息 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "假的。:jiǎde.", "是:shì", "消息:xiāoxi"),
        correctAnswer = "这个,假的。",
        audioToSpeak = "这个消息是假的。"
    ),
    Exercise(
        id = "u74_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌",
        targetPinyin = "pái",
        targetTranslation = "Papan tanda / medali",
        correctAnswer = "Papan tanda / medali",
        audioToSpeak = "牌",
        pictureOptions = listOf(
            PictureOption("u74_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u74_s2_p1_opt1_1", "Papan tanda / medali", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u74_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        targetTranslation = "Merek / label",
        correctAnswer = "Merek / label",
        audioToSpeak = "牌子",
        pictureOptions = listOf(
            PictureOption("u74_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s2_p1_opt2_1", "Merek / label", "", R.drawable.art_child_boy, true),
            PictureOption("u74_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u74_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u74_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假",
        targetPinyin = "jiǎ",
        targetTranslation = "Palsu / tiruan",
        correctAnswer = "Palsu / tiruan",
        audioToSpeak = "假",
        pictureOptions = listOf(
            PictureOption("u74_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s2_p1_q3_pc1_opt1", "Palsu / tiruan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u74_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u74_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p1_m3_1", "牌", "pái", "Papan tanda / medali"),
            MatchPairItem("u74_s2_p1_m3_2", "牌子", "páizi", "Merek / label"),
            MatchPairItem("u74_s2_p1_m3_3", "假", "jiǎ", "Palsu / tiruan")
        )
    ),

    Exercise(
        id = "u74_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Papan tanda / medali",
        sentenceWithBlank = "牌 (________)",
        targetHanzi = "牌",
        targetPinyin = "pái",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "牌"
    ),

    Exercise(
        id = "u74_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merek / label",
        sentenceWithBlank = "牌子 (________)",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        correctAnswer = "paizi",
        keyboardKeys = listOf("p", "a", "i", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "牌子"
    ),

    Exercise(
        id = "u74_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 什么 牌子？",
        targetPinyin = "Zhèshì shénme páizi?",
        targetTranslation = "Ini merek apa?",
        correctAnswer = "Ini merek apa?",
        audioToSpeak = "这是什么牌子？",
        options = listOf(
            "Ini merek apa?",
            "Dia meraih sebuah medali emas dalam pertandingan.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Kurangi penggunaan kantong plastik."
        )
    ),

    Exercise(
        id = "u74_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 消息 是 假的。",
        targetPinyin = "Zhège xiāoxi shì jiǎde.",
        targetTranslation = "Berita ini palsu.",
        correctAnswer = "Berita ini palsu.",
        illustrationRes = 0,
        audioToSpeak = "这个消息是假的。",
        options = listOf(
            "Berita ini palsu.",
            "Bahannya sudah siap.",
            "Hal ini menimbulkan pengaruh yang sangat besar.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan."
        )
    ),

    Exercise(
        id = "u74_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini merek apa?",
        targetHanzi = "这是 什么 牌子？",
        targetPinyin = "Zhèshì shénme páizi?",
        wordChips = listOf("牌子？:páizi?", "什么:shénme", "这是:Zhèshì"),
        correctAnswer = "这是,什么,牌子？",
        illustrationRes = 0,
        audioToSpeak = "这是什么牌子？"
    ),

    Exercise(
        id = "u74_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita ini palsu.",
        targetHanzi = "这个 消息 是 假的。",
        targetPinyin = "Zhège xiāoxi shì jiǎde.",
        wordChips = listOf("假的。:jiǎde.", "是:shì", "这个:Zhège", "消息:xiāoxi"),
        correctAnswer = "这个,消息,是,假的。",
        audioToSpeak = "这个消息是假的。"
    )
)

val bab74Stage2Part2Exercises = listOf(
    Exercise(
        id = "u74_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        targetTranslation = "Merek / label",
        correctAnswer = "Merek / label",
        audioToSpeak = "牌子",
        pictureOptions = listOf(
            PictureOption("u74_s2_p2_opt1_1", "Merek / label", "", R.drawable.art_child_boy, true),
            PictureOption("u74_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u74_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u74_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u74_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假",
        targetPinyin = "jiǎ",
        targetTranslation = "Palsu / tiruan",
        correctAnswer = "Palsu / tiruan",
        audioToSpeak = "假",
        pictureOptions = listOf(
            PictureOption("u74_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u74_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s2_p2_opt2_1", "Palsu / tiruan", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u74_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌",
        targetPinyin = "pái",
        targetTranslation = "Papan tanda / medali",
        correctAnswer = "Papan tanda / medali",
        audioToSpeak = "牌",
        pictureOptions = listOf(
            PictureOption("u74_s2_p2_q3_pc1_opt4", "Papan tanda / medali", "", R.drawable.art_eval_trophy, true),
            PictureOption("u74_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u74_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s2_p2_m3_1", "牌", "pái", "Papan tanda / medali"),
            MatchPairItem("u74_s2_p2_m3_2", "牌子", "páizi", "Merek / label"),
            MatchPairItem("u74_s2_p2_m3_3", "假", "jiǎ", "Palsu / tiruan")
        )
    ),

    Exercise(
        id = "u74_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merek / label",
        sentenceWithBlank = "牌子 (________)",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        correctAnswer = "paizi",
        keyboardKeys = listOf("p", "a", "i", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "牌子"
    ),

    Exercise(
        id = "u74_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Palsu / tiruan",
        sentenceWithBlank = "假 (________)",
        targetHanzi = "假",
        targetPinyin = "jiǎ",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "假"
    ),

    Exercise(
        id = "u74_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 比赛中 得了 一块 金牌。",
        targetPinyin = "Tā zài bǐsàizhōng déle yīkuài jīnpái.",
        targetTranslation = "Dia meraih sebuah medali emas dalam pertandingan.",
        correctAnswer = "Dia meraih sebuah medali emas dalam pertandingan.",
        audioToSpeak = "他在比赛中得了一块金牌。",
        options = listOf(
            "Dia meraih sebuah medali emas dalam pertandingan.",
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Kurangi penggunaan kantong plastik.",
            "Bahannya sudah siap."
        )
    ),

    Exercise(
        id = "u74_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买东西 要 小心， 别 买到 假货。",
        targetPinyin = "Mǎidōngxi yào xiǎoxīn, bié mǎidào jiǎhuò.",
        targetTranslation = "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
        correctAnswer = "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
        illustrationRes = 0,
        audioToSpeak = "买东西要小心，别买到假货。",
        options = listOf(
            "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
            "Hal ini menimbulkan pengaruh yang sangat besar.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan.",
            "Buku ini sangat tebal."
        )
    ),

    Exercise(
        id = "u74_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meraih sebuah medali emas dalam pertandingan.",
        targetHanzi = "他 在 比赛中 得了 一块 金牌。",
        targetPinyin = "Tā zài bǐsàizhōng déle yīkuài jīnpái.",
        wordChips = listOf("金牌。:jīnpái.", "在:zài", "比赛中:bǐsàizhōng", "他:Tā", "一块:yīkuài", "得了:déle"),
        correctAnswer = "他,在,比赛中,得了,一块,金牌。",
        illustrationRes = 0,
        audioToSpeak = "他在比赛中得了一块金牌。"
    ),

    Exercise(
        id = "u74_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli barang harus hati-hati, jangan terbeli barang palsu.",
        targetHanzi = "买东西 要 小心， 别 买到 假货。",
        targetPinyin = "Mǎidōngxi yào xiǎoxīn, bié mǎidào jiǎhuò.",
        wordChips = listOf("小心，:xiǎoxīn,", "别:bié", "买东西:Mǎidōngxi", "要:yào", "假货。:jiǎhuò.", "买到:mǎidào"),
        correctAnswer = "买东西,要,小心，,别,买到,假货。",
        audioToSpeak = "买东西要小心，别买到假货。"
    )
)
