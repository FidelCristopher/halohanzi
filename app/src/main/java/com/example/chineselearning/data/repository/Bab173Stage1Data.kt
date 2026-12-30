package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage1Part1Exercises = listOf(
    Exercise(
        id = "u173_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹喜欢美术课。",
        targetPinyin = "Mèimei xǐhuan měishù kè.",
        targetTranslation = "Adik perempuan suka pelajaran seni rupa.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妹妹:Mèimei", "课。:kè.", "美术:měishù", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,喜欢,美术,课。",
        audioToSpeak = "妹妹喜欢美术课。"
    ),
    Exercise(
        id = "u173_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷会画国画。",
        targetPinyin = "Yéye huì huà guóhuà.",
        targetTranslation = "Kakek bisa melukis lukisan tradisional Tiongkok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爷爷:Yéye", "画:huà", "国画。:guóhuà.", "会:huì"),
        correctAnswer = "爷爷,会,画,国画。",
        audioToSpeak = "爷爷会画国画。"
    ),
    Exercise(
        id = "u173_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹喜欢美术课。",
        targetPinyin = "Mèimei xǐhuan měishù kè.",
        targetTranslation = "Adik perempuan suka pelajaran seni rupa.",
        sentenceWithBlank = "____ 喜欢 美术 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "课。:kè.", "美术:měishù", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,课。",
        audioToSpeak = "妹妹喜欢美术课。"
    ),
    Exercise(
        id = "u173_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷会画国画。",
        targetPinyin = "Yéye huì huà guóhuà.",
        targetTranslation = "Kakek bisa melukis lukisan tradisional Tiongkok.",
        sentenceWithBlank = "____ 会 画 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "国画。:guóhuà.", "画:huà", "会:huì"),
        correctAnswer = "爷爷,国画。",
        audioToSpeak = "爷爷会画国画。"
    ),
    Exercise(
        id = "u173_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美术",
        targetPinyin = "měishù",
        targetTranslation = "Seni rupa",
        correctAnswer = "Seni rupa",
        audioToSpeak = "美术",
        pictureOptions = listOf(
            PictureOption("u173_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s1_p1_opt1_1", "Seni rupa", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u173_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        targetTranslation = "Lukisan tradisional Tiongkok",
        correctAnswer = "Lukisan tradisional Tiongkok",
        audioToSpeak = "国画",
        pictureOptions = listOf(
            PictureOption("u173_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s1_p1_opt2_1", "Lukisan tradisional Tiongkok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u173_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图画",
        targetPinyin = "túhuà",
        targetTranslation = "Gambar / lukisan",
        correctAnswer = "Gambar / lukisan",
        audioToSpeak = "图画",
        pictureOptions = listOf(
            PictureOption("u173_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s1_p1_q3_pc1_opt2", "Gambar / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u173_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s1_p1_m3_1", "美术", "měishù", "Seni rupa"),
            MatchPairItem("u173_s1_p1_m3_2", "国画", "guóhuà", "Lukisan tradisional Tiongkok"),
            MatchPairItem("u173_s1_p1_m3_3", "图画", "túhuà", "Gambar / lukisan")
        )
    ),

    Exercise(
        id = "u173_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seni rupa",
        sentenceWithBlank = "美术 (________)",
        targetHanzi = "美术",
        targetPinyin = "měishù",
        correctAnswer = "meishu",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "u", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "美术"
    ),

    Exercise(
        id = "u173_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lukisan tradisional Tiongkok",
        sentenceWithBlank = "国画 (________)",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        correctAnswer = "guohua",
        keyboardKeys = listOf("g", "u", "o", "h", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "国画"
    ),

    Exercise(
        id = "u173_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 喜欢 美术 课。",
        targetPinyin = "Mèimei xǐhuan měishù kè.",
        targetTranslation = "Adik perempuan suka pelajaran seni rupa.",
        correctAnswer = "Adik perempuan suka pelajaran seni rupa.",
        audioToSpeak = "妹妹喜欢美术课。",
        options = listOf(
            "Adik perempuan suka pelajaran seni rupa.",
            "Saya suka membaca puisi.",
            "Dia sedang belajar sastra.",
            "Saya sudah hafal puisi kuno ini."
        )
    ),

    Exercise(
        id = "u173_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 会 画 国画。",
        targetPinyin = "Yéye huì huà guóhuà.",
        targetTranslation = "Kakek bisa melukis lukisan tradisional Tiongkok.",
        correctAnswer = "Kakek bisa melukis lukisan tradisional Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "爷爷会画国画。",
        options = listOf(
            "Kakek bisa melukis lukisan tradisional Tiongkok.",
            "Saya sudah hafal puisi kuno ini.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Kita pergi ke teater menonton drama."
        )
    ),

    Exercise(
        id = "u173_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan suka pelajaran seni rupa.",
        targetHanzi = "妹妹 喜欢 美术 课。",
        targetPinyin = "Mèimei xǐhuan měishù kè.",
        wordChips = listOf("妹妹:Mèimei", "课。:kè.", "美术:měishù", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,喜欢,美术,课。",
        illustrationRes = 0,
        audioToSpeak = "妹妹喜欢美术课。"
    ),

    Exercise(
        id = "u173_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek bisa melukis lukisan tradisional Tiongkok.",
        targetHanzi = "爷爷 会 画 国画。",
        targetPinyin = "Yéye huì huà guóhuà.",
        wordChips = listOf("爷爷:Yéye", "画:huà", "国画。:guóhuà.", "会:huì"),
        correctAnswer = "爷爷,会,画,国画。",
        audioToSpeak = "爷爷会画国画。"
    )
)

val bab173Stage1Part2Exercises = listOf(
    Exercise(
        id = "u173_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        targetTranslation = "Lukisan tradisional Tiongkok",
        correctAnswer = "Lukisan tradisional Tiongkok",
        audioToSpeak = "国画",
        pictureOptions = listOf(
            PictureOption("u173_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s1_p2_opt1_1", "Lukisan tradisional Tiongkok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u173_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u173_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图画",
        targetPinyin = "túhuà",
        targetTranslation = "Gambar / lukisan",
        correctAnswer = "Gambar / lukisan",
        audioToSpeak = "图画",
        pictureOptions = listOf(
            PictureOption("u173_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u173_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s1_p2_opt2_1", "Gambar / lukisan", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u173_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美术",
        targetPinyin = "měishù",
        targetTranslation = "Seni rupa",
        correctAnswer = "Seni rupa",
        audioToSpeak = "美术",
        pictureOptions = listOf(
            PictureOption("u173_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s1_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s1_p2_q3_pc1_opt1", "Seni rupa", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u173_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s1_p2_m3_1", "美术", "měishù", "Seni rupa"),
            MatchPairItem("u173_s1_p2_m3_2", "国画", "guóhuà", "Lukisan tradisional Tiongkok"),
            MatchPairItem("u173_s1_p2_m3_3", "图画", "túhuà", "Gambar / lukisan")
        )
    ),

    Exercise(
        id = "u173_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lukisan tradisional Tiongkok",
        sentenceWithBlank = "国画 (________)",
        targetHanzi = "国画",
        targetPinyin = "guóhuà",
        correctAnswer = "guohua",
        keyboardKeys = listOf("g", "u", "o", "h", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "国画"
    ),

    Exercise(
        id = "u173_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gambar / lukisan",
        sentenceWithBlank = "图画 (________)",
        targetHanzi = "图画",
        targetPinyin = "túhuà",
        correctAnswer = "tuhua",
        keyboardKeys = listOf("t", "u", "h", "a", "e", "i", "o", "n", "g", "s", "l", "m"),
        audioToSpeak = "图画"
    ),

    Exercise(
        id = "u173_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 里 有 很多 图画。",
        targetPinyin = "Zhèběn shū lǐ yǒu hěnduō túhuà.",
        targetTranslation = "Di dalam buku ini ada banyak gambar.",
        correctAnswer = "Di dalam buku ini ada banyak gambar.",
        audioToSpeak = "这本书里有很多图画。",
        options = listOf(
            "Di dalam buku ini ada banyak gambar.",
            "Dia sedang belajar sastra.",
            "Saya sudah hafal puisi kuno ini.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok."
        )
    ),

    Exercise(
        id = "u173_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "墙上 挂 着 一幅 中国 国画。",
        targetPinyin = "Qiángshàng guà zhe yìfú Zhōngguó guóhuà.",
        targetTranslation = "Di dinding tergantung sebuah lukisan tradisional Tiongkok.",
        correctAnswer = "Di dinding tergantung sebuah lukisan tradisional Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "墙上挂着一幅中国国画。",
        options = listOf(
            "Di dinding tergantung sebuah lukisan tradisional Tiongkok.",
            "Kakak perempuan sangat tertarik pada sastra Tiongkok.",
            "Kita pergi ke teater menonton drama.",
            "Pertunjukan drama ini sangat bagus."
        )
    ),

    Exercise(
        id = "u173_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam buku ini ada banyak gambar.",
        targetHanzi = "这本 书 里 有 很多 图画。",
        targetPinyin = "Zhèběn shū lǐ yǒu hěnduō túhuà.",
        wordChips = listOf("书:shū", "图画。:túhuà.", "有:yǒu", "很多:hěnduō", "里:lǐ", "这本:Zhèběn"),
        correctAnswer = "这本,书,里,有,很多,图画。",
        illustrationRes = 0,
        audioToSpeak = "这本书里有很多图画。"
    ),

    Exercise(
        id = "u173_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding tergantung sebuah lukisan tradisional Tiongkok.",
        targetHanzi = "墙上 挂 着 一幅 中国 国画。",
        targetPinyin = "Qiángshàng guà zhe yìfú Zhōngguó guóhuà.",
        wordChips = listOf("墙上:Qiángshàng", "中国:Zhōngguó", "着:zhe", "国画。:guóhuà.", "挂:guà", "一幅:yìfú"),
        correctAnswer = "墙上,挂,着,一幅,中国,国画。",
        audioToSpeak = "墙上挂着一幅中国国画。"
    )
)
