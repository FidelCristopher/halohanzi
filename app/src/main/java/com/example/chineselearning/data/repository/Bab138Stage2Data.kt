package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage2Part1Exercises = listOf(
    Exercise(
        id = "u138_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们种植树木。",
        targetPinyin = "Wǒmen zhòngzhí shùmù.",
        targetTranslation = "Kami menanam pepohonan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("种植:zhòngzhí", "我们:Wǒmen", "树木。:shùmù."),
        correctAnswer = "我们,种植,树木。",
        audioToSpeak = "我们种植树木。"
    ),
    Exercise(
        id = "u138_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是花种子。",
        targetPinyin = "Zhè shì huā zhǒngzi.",
        targetTranslation = "Ini adalah benih bunga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "种子。:zhǒngzi.", "花:huā", "是:shì"),
        correctAnswer = "这,是,花,种子。",
        audioToSpeak = "这是花种子。"
    ),
    Exercise(
        id = "u138_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们种植树木。",
        targetPinyin = "Wǒmen zhòngzhí shùmù.",
        targetTranslation = "Kami menanam pepohonan.",
        sentenceWithBlank = "____ 种植 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "树木。:shùmù.", "种植:zhòngzhí", "这:Zhè"),
        correctAnswer = "我们,树木。",
        audioToSpeak = "我们种植树木。"
    ),
    Exercise(
        id = "u138_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是花种子。",
        targetPinyin = "Zhè shì huā zhǒngzi.",
        targetTranslation = "Ini adalah benih bunga.",
        sentenceWithBlank = "____ 是 花 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "种子。:zhǒngzi.", "花:huā", "是:shì"),
        correctAnswer = "这,种子。",
        audioToSpeak = "这是花种子。"
    ),
    Exercise(
        id = "u138_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种子",
        targetPinyin = "zhǒngzi",
        targetTranslation = "benih, biji",
        correctAnswer = "benih, biji",
        audioToSpeak = "种子",
        pictureOptions = listOf(
            PictureOption("u138_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u138_s2_p1_opt1_1", "benih, biji", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u138_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        targetTranslation = "menanam",
        correctAnswer = "menanam",
        audioToSpeak = "种植",
        pictureOptions = listOf(
            PictureOption("u138_s2_p1_opt2_1", "menanam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s2_p1_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u138_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树木",
        targetPinyin = "shùmù",
        targetTranslation = "pepohonan",
        correctAnswer = "pepohonan",
        audioToSpeak = "树木",
        pictureOptions = listOf(
            PictureOption("u138_s2_p1_q3_pc1_opt4", "pepohonan", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u138_s2_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u138_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s2_p1_m3_1", "种子", "zhǒngzi", "benih, biji"),
            MatchPairItem("u138_s2_p1_m3_2", "种植", "zhòngzhí", "menanam"),
            MatchPairItem("u138_s2_p1_m3_3", "树木", "shùmù", "pepohonan")
        )
    ),

    Exercise(
        id = "u138_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benih, biji",
        sentenceWithBlank = "种子 (________)",
        targetHanzi = "种子",
        targetPinyin = "zhǒngzi",
        correctAnswer = "zhongzi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "种子"
    ),

    Exercise(
        id = "u138_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanam",
        sentenceWithBlank = "种植 (________)",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        correctAnswer = "zhongzhi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "种植"
    ),

    Exercise(
        id = "u138_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 种植 树木。",
        targetPinyin = "Wǒmen zhòngzhí shùmù.",
        targetTranslation = "Kami menanam pepohonan.",
        correctAnswer = "Kami menanam pepohonan.",
        audioToSpeak = "我们种植树木。",
        options = listOf(
            "Kami menanam pepohonan.",
            "Di musim semi semua orang menanam pohon baru bersama.",
            "Saya memasukkan benih ke dalam tanah.",
            "Meja ini terbuat dari kayu."
        )
    ),

    Exercise(
        id = "u138_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 花 种子。",
        targetPinyin = "Zhè shì huā zhǒngzi.",
        targetTranslation = "Ini adalah benih bunga.",
        correctAnswer = "Ini adalah benih bunga.",
        illustrationRes = 0,
        audioToSpeak = "这是花种子。",
        options = listOf(
            "Ini adalah benih bunga.",
            "Apa shio kamu?",
            "Kita harus melindungi semua makhluk hidup.",
            "Dia membuat sebuah kursi dari kayu."
        )
    ),

    Exercise(
        id = "u138_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menanam pepohonan.",
        targetHanzi = "我们 种植 树木。",
        targetPinyin = "Wǒmen zhòngzhí shùmù.",
        wordChips = listOf("种植:zhòngzhí", "我们:Wǒmen", "树木。:shùmù."),
        correctAnswer = "我们,种植,树木。",
        illustrationRes = 0,
        audioToSpeak = "我们种植树木。"
    ),

    Exercise(
        id = "u138_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah benih bunga.",
        targetHanzi = "这 是 花 种子。",
        targetPinyin = "Zhè shì huā zhǒngzi.",
        wordChips = listOf("这:Zhè", "种子。:zhǒngzi.", "花:huā", "是:shì"),
        correctAnswer = "这,是,花,种子。",
        audioToSpeak = "这是花种子。"
    )
)

val bab138Stage2Part2Exercises = listOf(
    Exercise(
        id = "u138_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        targetTranslation = "menanam",
        correctAnswer = "menanam",
        audioToSpeak = "种植",
        pictureOptions = listOf(
            PictureOption("u138_s2_p2_opt1_1", "menanam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u138_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树木",
        targetPinyin = "shùmù",
        targetTranslation = "pepohonan",
        correctAnswer = "pepohonan",
        audioToSpeak = "树木",
        pictureOptions = listOf(
            PictureOption("u138_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s2_p2_opt2_1", "pepohonan", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u138_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种子",
        targetPinyin = "zhǒngzi",
        targetTranslation = "benih, biji",
        correctAnswer = "benih, biji",
        audioToSpeak = "种子",
        pictureOptions = listOf(
            PictureOption("u138_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s2_p2_q3_pc1_opt2", "benih, biji", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u138_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s2_p2_m3_1", "种子", "zhǒngzi", "benih, biji"),
            MatchPairItem("u138_s2_p2_m3_2", "种植", "zhòngzhí", "menanam"),
            MatchPairItem("u138_s2_p2_m3_3", "树木", "shùmù", "pepohonan")
        )
    ),

    Exercise(
        id = "u138_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanam",
        sentenceWithBlank = "种植 (________)",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        correctAnswer = "zhongzhi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "种植"
    ),

    Exercise(
        id = "u138_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pepohonan",
        sentenceWithBlank = "树木 (________)",
        targetHanzi = "树木",
        targetPinyin = "shùmù",
        correctAnswer = "shumu",
        keyboardKeys = listOf("s", "h", "u", "m", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "树木"
    ),

    Exercise(
        id = "u138_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 大家 一起 种植 新 树木。",
        targetPinyin = "Chūntiān dàjiā yīqǐ zhòngzhí xīn shùmù.",
        targetTranslation = "Di musim semi semua orang menanam pohon baru bersama.",
        correctAnswer = "Di musim semi semua orang menanam pohon baru bersama.",
        audioToSpeak = "春天大家一起种植新树木。",
        options = listOf(
            "Di musim semi semua orang menanam pohon baru bersama.",
            "Saya memasukkan benih ke dalam tanah.",
            "Meja ini terbuat dari kayu.",
            "Apa shio kamu?"
        )
    ),

    Exercise(
        id = "u138_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 种子 放进 土 里。",
        targetPinyin = "Wǒ bǎ zhǒngzi fàngjìn tǔ lǐ.",
        targetTranslation = "Saya memasukkan benih ke dalam tanah.",
        correctAnswer = "Saya memasukkan benih ke dalam tanah.",
        illustrationRes = 0,
        audioToSpeak = "我把种子放进土里。",
        options = listOf(
            "Saya memasukkan benih ke dalam tanah.",
            "Kita harus melindungi semua makhluk hidup.",
            "Dia membuat sebuah kursi dari kayu.",
            "Jenis buah sangat banyak."
        )
    ),

    Exercise(
        id = "u138_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim semi semua orang menanam pohon baru bersama.",
        targetHanzi = "春天 大家 一起 种植 新 树木。",
        targetPinyin = "Chūntiān dàjiā yīqǐ zhòngzhí xīn shùmù.",
        wordChips = listOf("种植:zhòngzhí", "春天:Chūntiān", "新:xīn", "大家:dàjiā", "一起:yīqǐ", "树木。:shùmù."),
        correctAnswer = "春天,大家,一起,种植,新,树木。",
        illustrationRes = 0,
        audioToSpeak = "春天大家一起种植新树木。"
    ),

    Exercise(
        id = "u138_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memasukkan benih ke dalam tanah.",
        targetHanzi = "我 把 种子 放进 土 里。",
        targetPinyin = "Wǒ bǎ zhǒngzi fàngjìn tǔ lǐ.",
        wordChips = listOf("把:bǎ", "土:tǔ", "放进:fàngjìn", "我:Wǒ", "里。:lǐ.", "种子:zhǒngzi"),
        correctAnswer = "我,把,种子,放进,土,里。",
        audioToSpeak = "我把种子放进土里。"
    )
)
