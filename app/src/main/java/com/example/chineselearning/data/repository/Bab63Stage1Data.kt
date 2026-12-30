package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage1Part1Exercises = listOf(
    Exercise(
        id = "u63_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汉语语法不太难。",
        targetPinyin = "Hànyǔ yǔfǎ bú tài nán.",
        targetTranslation = "Tata bahasa Mandarin tidak terlalu sulit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("难。:nán.", "太:tài", "不:bú", "汉语:Hànyǔ", "语法:yǔfǎ"),
        correctAnswer = "汉语,语法,不,太,难。",
        audioToSpeak = "汉语语法不太难。"
    ),
    Exercise(
        id = "u63_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我认识这些词语。",
        targetPinyin = "Wǒ rènshi zhèxiē cíyǔ.",
        targetTranslation = "Saya mengenal kata-kata ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这些:zhèxiē", "词语。:cíyǔ.", "我:Wǒ", "认识:rènshi"),
        correctAnswer = "我,认识,这些,词语。",
        audioToSpeak = "我认识这些词语。"
    ),
    Exercise(
        id = "u63_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汉语语法不太难。",
        targetPinyin = "Hànyǔ yǔfǎ bú tài nán.",
        targetTranslation = "Tata bahasa Mandarin tidak terlalu sulit.",
        sentenceWithBlank = "____ 语法 不 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汉语:Hànyǔ", "难。:nán.", "太:tài", "不:bú"),
        correctAnswer = "汉语,难。",
        audioToSpeak = "汉语语法不太难。"
    ),
    Exercise(
        id = "u63_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我认识这些词语。",
        targetPinyin = "Wǒ rènshi zhèxiē cíyǔ.",
        targetTranslation = "Saya mengenal kata-kata ini.",
        sentenceWithBlank = "____ 认识 这些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "词语。:cíyǔ.", "这些:zhèxiē", "认识:rènshi"),
        correctAnswer = "我,词语。",
        audioToSpeak = "我认识这些词语。"
    ),
    Exercise(
        id = "u63_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文字",
        targetPinyin = "wénzì",
        targetTranslation = "Aksara / tulisan",
        correctAnswer = "Aksara / tulisan",
        audioToSpeak = "文字",
        pictureOptions = listOf(
            PictureOption("u63_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s1_p1_opt1_1", "Aksara / tulisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u63_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        targetTranslation = "Kata / frasa",
        correctAnswer = "Kata / frasa",
        audioToSpeak = "词语",
        pictureOptions = listOf(
            PictureOption("u63_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u63_s1_p1_opt2_1", "Kata / frasa", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u63_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语法",
        targetPinyin = "yǔfǎ",
        targetTranslation = "Tata bahasa",
        correctAnswer = "Tata bahasa",
        audioToSpeak = "语法",
        pictureOptions = listOf(
            PictureOption("u63_s1_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s1_p1_q3_pc1_opt4", "Tata bahasa", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u63_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p1_m3_1", "文字", "wénzì", "Aksara / tulisan"),
            MatchPairItem("u63_s1_p1_m3_2", "词语", "cíyǔ", "Kata / frasa"),
            MatchPairItem("u63_s1_p1_m3_3", "语法", "yǔfǎ", "Tata bahasa")
        )
    ),

    Exercise(
        id = "u63_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aksara / tulisan",
        sentenceWithBlank = "文字 (________)",
        targetHanzi = "文字",
        targetPinyin = "wénzì",
        correctAnswer = "wenzi",
        keyboardKeys = listOf("w", "e", "n", "z", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "文字"
    ),

    Exercise(
        id = "u63_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kata / frasa",
        sentenceWithBlank = "词语 (________)",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        correctAnswer = "ciyu",
        keyboardKeys = listOf("c", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "词语"
    ),

    Exercise(
        id = "u63_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 语法 不 太 难。",
        targetPinyin = "Hànyǔ yǔfǎ bú tài nán.",
        targetTranslation = "Tata bahasa Mandarin tidak terlalu sulit.",
        correctAnswer = "Tata bahasa Mandarin tidak terlalu sulit.",
        audioToSpeak = "汉语语法不太难。",
        options = listOf(
            "Tata bahasa Mandarin tidak terlalu sulit.",
            "Bahasa lisannya sangat bagus.",
            "Saya suka membaca koran.",
            "Tolong terjemahkan kalimat ini ke bahasa Mandarin."
        )
    ),

    Exercise(
        id = "u63_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 认识 这些 词语。",
        targetPinyin = "Wǒ rènshi zhèxiē cíyǔ.",
        targetTranslation = "Saya mengenal kata-kata ini.",
        correctAnswer = "Saya mengenal kata-kata ini.",
        illustrationRes = 0,
        audioToSpeak = "我认识这些词语。",
        options = listOf(
            "Saya mengenal kata-kata ini.",
            "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Artikel ini sangat pendek."
        )
    ),

    Exercise(
        id = "u63_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tata bahasa Mandarin tidak terlalu sulit.",
        targetHanzi = "汉语 语法 不 太 难。",
        targetPinyin = "Hànyǔ yǔfǎ bú tài nán.",
        wordChips = listOf("难。:nán.", "太:tài", "不:bú", "汉语:Hànyǔ", "语法:yǔfǎ"),
        correctAnswer = "汉语,语法,不,太,难。",
        illustrationRes = 0,
        audioToSpeak = "汉语语法不太难。"
    ),

    Exercise(
        id = "u63_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mengenal kata-kata ini.",
        targetHanzi = "我 认识 这些 词语。",
        targetPinyin = "Wǒ rènshi zhèxiē cíyǔ.",
        wordChips = listOf("这些:zhèxiē", "词语。:cíyǔ.", "我:Wǒ", "认识:rènshi"),
        correctAnswer = "我,认识,这些,词语。",
        audioToSpeak = "我认识这些词语。"
    )
)

val bab63Stage1Part2Exercises = listOf(
    Exercise(
        id = "u63_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        targetTranslation = "Kata / frasa",
        correctAnswer = "Kata / frasa",
        audioToSpeak = "词语",
        pictureOptions = listOf(
            PictureOption("u63_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u63_s1_p2_opt1_1", "Kata / frasa", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u63_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u63_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语法",
        targetPinyin = "yǔfǎ",
        targetTranslation = "Tata bahasa",
        correctAnswer = "Tata bahasa",
        audioToSpeak = "语法",
        pictureOptions = listOf(
            PictureOption("u63_s1_p2_opt2_1", "Tata bahasa", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u63_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文字",
        targetPinyin = "wénzì",
        targetTranslation = "Aksara / tulisan",
        correctAnswer = "Aksara / tulisan",
        audioToSpeak = "文字",
        pictureOptions = listOf(
            PictureOption("u63_s1_p2_q3_pc1_opt1", "Aksara / tulisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u63_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u63_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p2_m3_1", "文字", "wénzì", "Aksara / tulisan"),
            MatchPairItem("u63_s1_p2_m3_2", "词语", "cíyǔ", "Kata / frasa"),
            MatchPairItem("u63_s1_p2_m3_3", "语法", "yǔfǎ", "Tata bahasa")
        )
    ),

    Exercise(
        id = "u63_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kata / frasa",
        sentenceWithBlank = "词语 (________)",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        correctAnswer = "ciyu",
        keyboardKeys = listOf("c", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "词语"
    ),

    Exercise(
        id = "u63_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tata bahasa",
        sentenceWithBlank = "语法 (________)",
        targetHanzi = "语法",
        targetPinyin = "yǔfǎ",
        correctAnswer = "yufa",
        keyboardKeys = listOf("y", "u", "f", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "语法"
    ),

    Exercise(
        id = "u63_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉字 是 非常 有意思 的 文字。",
        targetPinyin = "Hànzì shì fēicháng yǒuyìsi de wénzì.",
        targetTranslation = "Hanzi adalah aksara yang sangat menarik.",
        correctAnswer = "Hanzi adalah aksara yang sangat menarik.",
        audioToSpeak = "汉字是非常有意思的文字。",
        options = listOf(
            "Hanzi adalah aksara yang sangat menarik.",
            "Saya suka membaca koran.",
            "Tolong terjemahkan kalimat ini ke bahasa Mandarin.",
            "Berlatih bahasa lisan setiap hari maju pesat."
        )
    ),

    Exercise(
        id = "u63_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 这个 词语 写 句子。",
        targetPinyin = "Qǐng yòng zhège cíyǔ xiě jùzi.",
        targetTranslation = "Tolong buat kalimat memakai kata ini.",
        correctAnswer = "Tolong buat kalimat memakai kata ini.",
        illustrationRes = 0,
        audioToSpeak = "请用这个词语写句子。",
        options = listOf(
            "Tolong buat kalimat memakai kata ini.",
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Artikel ini sangat pendek.",
            "Saya sedang menulis karangan."
        )
    ),

    Exercise(
        id = "u63_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanzi adalah aksara yang sangat menarik.",
        targetHanzi = "汉字 是 非常 有意思 的 文字。",
        targetPinyin = "Hànzì shì fēicháng yǒuyìsi de wénzì.",
        wordChips = listOf("汉字:Hànzì", "是:shì", "文字。:wénzì.", "有意思:yǒuyìsi", "非常:fēicháng", "的:de"),
        correctAnswer = "汉字,是,非常,有意思,的,文字。",
        illustrationRes = 0,
        audioToSpeak = "汉字是非常有意思的文字。"
    ),

    Exercise(
        id = "u63_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buat kalimat memakai kata ini.",
        targetHanzi = "请 用 这个 词语 写 句子。",
        targetPinyin = "Qǐng yòng zhège cíyǔ xiě jùzi.",
        wordChips = listOf("写:xiě", "词语:cíyǔ", "请:Qǐng", "这个:zhège", "句子。:jùzi.", "用:yòng"),
        correctAnswer = "请,用,这个,词语,写,句子。",
        audioToSpeak = "请用这个词语写句子。"
    )
)
