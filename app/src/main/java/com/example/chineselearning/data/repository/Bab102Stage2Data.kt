package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage2Part1Exercises = listOf(
    Exercise(
        id = "u102_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影很好看。",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn.",
        targetTranslation = "Film ini sangat bagus ditonton.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电影:diànyǐng", "部:bù", "很:hěn", "好看。:hǎokàn.", "这:Zhè"),
        correctAnswer = "这,部,电影,很,好看。",
        audioToSpeak = "这部电影很好看。"
    ),
    Exercise(
        id = "u102_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌很好听。",
        targetPinyin = "Zhè shǒu gē hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好听。:hǎotīng.", "首:shǒu", "很:hěn", "这:Zhè", "歌:gē"),
        correctAnswer = "这,首,歌,很,好听。",
        audioToSpeak = "这首歌很好听。"
    ),
    Exercise(
        id = "u102_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影很好看。",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn.",
        targetTranslation = "Film ini sangat bagus ditonton.",
        sentenceWithBlank = "____ 部 电影 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好看。:hǎokàn.", "电影:diànyǐng", "部:bù"),
        correctAnswer = "这,好看。",
        audioToSpeak = "这部电影很好看。"
    ),
    Exercise(
        id = "u102_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌很好听。",
        targetPinyin = "Zhè shǒu gē hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        sentenceWithBlank = "____ 首 歌 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好听。:hǎotīng.", "首:shǒu", "很:hěn"),
        correctAnswer = "这,好听。",
        audioToSpeak = "这首歌很好听。"
    ),
    Exercise(
        id = "u102_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部",
        targetPinyin = "bù",
        targetTranslation = "Satuan film / karya",
        correctAnswer = "Satuan film / karya",
        audioToSpeak = "部",
        pictureOptions = listOf(
            PictureOption("u102_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s2_p1_opt1_1", "Satuan film / karya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u102_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u102_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "篇",
        targetPinyin = "piān",
        targetTranslation = "Satuan artikel / tulisan",
        correctAnswer = "Satuan artikel / tulisan",
        audioToSpeak = "篇",
        pictureOptions = listOf(
            PictureOption("u102_s2_p1_opt2_1", "Satuan artikel / tulisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u102_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u102_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首",
        targetPinyin = "shǒu",
        targetTranslation = "Satuan lagu / puisi",
        correctAnswer = "Satuan lagu / puisi",
        audioToSpeak = "首",
        pictureOptions = listOf(
            PictureOption("u102_s2_p1_q3_pc1_opt2", "Satuan lagu / puisi", "", R.drawable.art_pos_front, true),
            PictureOption("u102_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u102_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u102_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p1_m3_1", "部", "bù", "Satuan film / karya"),
            MatchPairItem("u102_s2_p1_m3_2", "篇", "piān", "Satuan artikel / tulisan"),
            MatchPairItem("u102_s2_p1_m3_3", "首", "shǒu", "Satuan lagu / puisi")
        )
    ),

    Exercise(
        id = "u102_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan film / karya",
        sentenceWithBlank = "部 (________)",
        targetHanzi = "部",
        targetPinyin = "bù",
        correctAnswer = "bu",
        keyboardKeys = listOf("b", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "部"
    ),

    Exercise(
        id = "u102_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan artikel / tulisan",
        sentenceWithBlank = "篇 (________)",
        targetHanzi = "篇",
        targetPinyin = "piān",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "篇"
    ),

    Exercise(
        id = "u102_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 电影 很 好看。",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn.",
        targetTranslation = "Film ini sangat bagus ditonton.",
        correctAnswer = "Film ini sangat bagus ditonton.",
        audioToSpeak = "这部电影很好看。",
        options = listOf(
            "Film ini sangat bagus ditonton.",
            "Aku menulis sebuah karangan pendek.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Besok ada satu pertandingan."
        )
    ),

    Exercise(
        id = "u102_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 歌 很 好听。",
        targetPinyin = "Zhè shǒu gē hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        correctAnswer = "Lagu ini sangat enak didengar.",
        illustrationRes = 0,
        audioToSpeak = "这首歌很好听。",
        options = listOf(
            "Lagu ini sangat enak didengar.",
            "Aku pergi ke bank sekali.",
            "Ayo kita makan malam bersama.",
            "Malam ini aku mampir ke supermarket sebentar."
        )
    ),

    Exercise(
        id = "u102_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini sangat bagus ditonton.",
        targetHanzi = "这 部 电影 很 好看。",
        targetPinyin = "Zhè bù diànyǐng hěn hǎokàn.",
        wordChips = listOf("电影:diànyǐng", "部:bù", "很:hěn", "好看。:hǎokàn.", "这:Zhè"),
        correctAnswer = "这,部,电影,很,好看。",
        illustrationRes = 0,
        audioToSpeak = "这部电影很好看。"
    ),

    Exercise(
        id = "u102_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu ini sangat enak didengar.",
        targetHanzi = "这 首 歌 很 好听。",
        targetPinyin = "Zhè shǒu gē hěn hǎotīng.",
        wordChips = listOf("好听。:hǎotīng.", "首:shǒu", "很:hěn", "这:Zhè", "歌:gē"),
        correctAnswer = "这,首,歌,很,好听。",
        audioToSpeak = "这首歌很好听。"
    )
)

val bab102Stage2Part2Exercises = listOf(
    Exercise(
        id = "u102_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "篇",
        targetPinyin = "piān",
        targetTranslation = "Satuan artikel / tulisan",
        correctAnswer = "Satuan artikel / tulisan",
        audioToSpeak = "篇",
        pictureOptions = listOf(
            PictureOption("u102_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u102_s2_p2_opt1_1", "Satuan artikel / tulisan", "", R.drawable.art_body_mouth, true),
            PictureOption("u102_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u102_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u102_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首",
        targetPinyin = "shǒu",
        targetTranslation = "Satuan lagu / puisi",
        correctAnswer = "Satuan lagu / puisi",
        audioToSpeak = "首",
        pictureOptions = listOf(
            PictureOption("u102_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s2_p2_opt2_1", "Satuan lagu / puisi", "", R.drawable.art_pos_front, true),
            PictureOption("u102_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u102_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部",
        targetPinyin = "bù",
        targetTranslation = "Satuan film / karya",
        correctAnswer = "Satuan film / karya",
        audioToSpeak = "部",
        pictureOptions = listOf(
            PictureOption("u102_s2_p2_q3_pc1_opt3", "Satuan film / karya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u102_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s2_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u102_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p2_m3_1", "部", "bù", "Satuan film / karya"),
            MatchPairItem("u102_s2_p2_m3_2", "篇", "piān", "Satuan artikel / tulisan"),
            MatchPairItem("u102_s2_p2_m3_3", "首", "shǒu", "Satuan lagu / puisi")
        )
    ),

    Exercise(
        id = "u102_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan artikel / tulisan",
        sentenceWithBlank = "篇 (________)",
        targetHanzi = "篇",
        targetPinyin = "piān",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "篇"
    ),

    Exercise(
        id = "u102_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan lagu / puisi",
        sentenceWithBlank = "首 (________)",
        targetHanzi = "首",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "首"
    ),

    Exercise(
        id = "u102_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 写 了 一 篇 短文。",
        targetPinyin = "Wǒ xiě le yì piān duǎnwén.",
        targetTranslation = "Aku menulis sebuah karangan pendek.",
        correctAnswer = "Aku menulis sebuah karangan pendek.",
        audioToSpeak = "我写了一篇短文。",
        options = listOf(
            "Aku menulis sebuah karangan pendek.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Besok ada satu pertandingan.",
            "Aku pergi ke bank sekali."
        )
    ),

    Exercise(
        id = "u102_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 会 唱 两 首 中文歌。",
        targetPinyin = "Jiějie huì chàng liǎng shǒu Zhōngwéngē.",
        targetTranslation = "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
        correctAnswer = "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
        illustrationRes = 0,
        audioToSpeak = "姐姐会唱两首中文歌。",
        options = listOf(
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Ayo kita makan malam bersama.",
            "Malam ini aku mampir ke supermarket sebentar.",
            "Tolong pesan dua porsi mi."
        )
    ),

    Exercise(
        id = "u102_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku menulis sebuah karangan pendek.",
        targetHanzi = "我 写 了 一 篇 短文。",
        targetPinyin = "Wǒ xiě le yì piān duǎnwén.",
        wordChips = listOf("篇:piān", "我:Wǒ", "短文。:duǎnwén.", "了:le", "一:yì", "写:xiě"),
        correctAnswer = "我,写,了,一,篇,短文。",
        illustrationRes = 0,
        audioToSpeak = "我写了一篇短文。"
    ),

    Exercise(
        id = "u102_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
        targetHanzi = "姐姐 会 唱 两 首 中文歌。",
        targetPinyin = "Jiějie huì chàng liǎng shǒu Zhōngwéngē.",
        wordChips = listOf("两:liǎng", "唱:chàng", "首:shǒu", "姐姐:Jiějie", "会:huì", "中文歌。:Zhōngwéngē."),
        correctAnswer = "姐姐,会,唱,两,首,中文歌。",
        audioToSpeak = "姐姐会唱两首中文歌。"
    )
)
