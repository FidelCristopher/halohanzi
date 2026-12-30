package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage5Part1Exercises = listOf(
    Exercise(
        id = "u120_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷会用毛笔写字。",
        targetPinyin = "Yéye huì yòng máobǐ xiězì.",
        targetTranslation = "Kakek bisa menulis menggunakan kuas kaligrafi.",
        dialogueSpeakerText = "请借我一块橡皮。",
        dialogueSpeakerPinyin = "Qǐng jiè wǒ yíkuài xiàngpí.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爷爷:Yéye", "毛笔:máobǐ", "会:huì", "写字。:xiězì.", "用:yòng"),
        correctAnswer = "爷爷,会,用,毛笔,写字。",
        audioToSpeak = "爷爷会用毛笔写字。"
    ),
    Exercise(
        id = "u120_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请借我一块橡皮。",
        targetPinyin = "Qǐng jiè wǒ yíkuài xiàngpí.",
        targetTranslation = "Tolong pinjami saya sebuah penghapus.",
        dialogueSpeakerText = "爷爷会用毛笔写字。",
        dialogueSpeakerPinyin = "Yéye huì yòng máobǐ xiězì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "借:jiè", "一块:yíkuài", "橡皮。:xiàngpí.", "请:Qǐng"),
        correctAnswer = "请,借,我,一块,橡皮。",
        audioToSpeak = "请借我一块橡皮。"
    ),
    Exercise(
        id = "u120_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷会用毛笔写字。",
        targetPinyin = "Yéye huì yòng máobǐ xiězì.",
        targetTranslation = "Kakek bisa menulis menggunakan kuas kaligrafi.",
        sentenceWithBlank = "____ 会 用 毛笔 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "写字。:xiězì.", "毛笔:máobǐ", "会:huì"),
        correctAnswer = "爷爷,写字。",
        audioToSpeak = "爷爷会用毛笔写字。"
    ),
    Exercise(
        id = "u120_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请借我一块橡皮。",
        targetPinyin = "Qǐng jiè wǒ yíkuài xiàngpí.",
        targetTranslation = "Tolong pinjami saya sebuah penghapus.",
        sentenceWithBlank = "____ 借 我 一块 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "橡皮。:xiàngpí.", "我:wǒ", "借:jiè"),
        correctAnswer = "请,橡皮。",
        audioToSpeak = "请借我一块橡皮。"
    ),
    Exercise(
        id = "u120_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛笔",
        targetPinyin = "máobǐ",
        targetTranslation = "Kuas kaligrafi",
        correctAnswer = "Kuas kaligrafi",
        audioToSpeak = "毛笔",
        pictureOptions = listOf(
            PictureOption("u120_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s5_p1_opt1_1", "Kuas kaligrafi", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u120_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        targetTranslation = "Penghapus",
        correctAnswer = "Penghapus",
        audioToSpeak = "橡皮",
        pictureOptions = listOf(
            PictureOption("u120_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u120_s5_p1_opt2_1", "Penghapus", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u120_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u120_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u120_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘书",
        targetPinyin = "mìshū",
        targetTranslation = "Sekretaris",
        correctAnswer = "Sekretaris",
        audioToSpeak = "秘书",
        pictureOptions = listOf(
            PictureOption("u120_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s5_p1_q3_pc1_opt3", "Sekretaris", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u120_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u120_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u120_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s5_p1_m3_1", "毛笔", "máobǐ", "Kuas kaligrafi"),
            MatchPairItem("u120_s5_p1_m3_2", "橡皮", "xiàngpí", "Penghapus"),
            MatchPairItem("u120_s5_p1_m3_3", "秘书", "mìshū", "Sekretaris")
        )
    ),

    Exercise(
        id = "u120_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuas kaligrafi",
        sentenceWithBlank = "毛笔 (________)",
        targetHanzi = "毛笔",
        targetPinyin = "máobǐ",
        correctAnswer = "maobi",
        keyboardKeys = listOf("m", "a", "o", "b", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "毛笔"
    ),

    Exercise(
        id = "u120_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penghapus",
        sentenceWithBlank = "橡皮 (________)",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        correctAnswer = "xiangpi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "p", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "橡皮"
    ),

    Exercise(
        id = "u120_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 会 用 毛笔 写字。",
        targetPinyin = "Yéye huì yòng máobǐ xiězì.",
        targetTranslation = "Kakek bisa menulis menggunakan kuas kaligrafi.",
        correctAnswer = "Kakek bisa menulis menggunakan kuas kaligrafi.",
        audioToSpeak = "爷爷会用毛笔写字。",
        options = listOf(
            "Kakek bisa menulis menggunakan kuas kaligrafi.",
            "Suara dering telepon tiba-tiba menyela obrolan kami.",
            "Gambar filmnya sangat indah.",
            "Luas kamar ini sangat besar."
        )
    ),

    Exercise(
        id = "u120_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 借 我 一块 橡皮。",
        targetPinyin = "Qǐng jiè wǒ yíkuài xiàngpí.",
        targetTranslation = "Tolong pinjami saya sebuah penghapus.",
        correctAnswer = "Tolong pinjami saya sebuah penghapus.",
        illustrationRes = 0,
        audioToSpeak = "请借我一块橡皮。",
        options = listOf(
            "Tolong pinjami saya sebuah penghapus.",
            "Dia adalah sekretaris baru manajer kami.",
            "Saya menghapus huruf yang salah tulis dengan penghapus.",
            "Kita harus mengatasi kesulitan."
        )
    ),

    Exercise(
        id = "u120_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek bisa menulis menggunakan kuas kaligrafi.",
        targetHanzi = "爷爷 会 用 毛笔 写字。",
        targetPinyin = "Yéye huì yòng máobǐ xiězì.",
        wordChips = listOf("爷爷:Yéye", "毛笔:máobǐ", "会:huì", "写字。:xiězì.", "用:yòng"),
        correctAnswer = "爷爷,会,用,毛笔,写字。",
        illustrationRes = 0,
        audioToSpeak = "爷爷会用毛笔写字。"
    ),

    Exercise(
        id = "u120_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pinjami saya sebuah penghapus.",
        targetHanzi = "请 借 我 一块 橡皮。",
        targetPinyin = "Qǐng jiè wǒ yíkuài xiàngpí.",
        wordChips = listOf("我:wǒ", "借:jiè", "一块:yíkuài", "橡皮。:xiàngpí.", "请:Qǐng"),
        correctAnswer = "请,借,我,一块,橡皮。",
        audioToSpeak = "请借我一块橡皮。"
    )
)

val bab120Stage5Part2Exercises = listOf(
    Exercise(
        id = "u120_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        targetTranslation = "Penghapus",
        correctAnswer = "Penghapus",
        audioToSpeak = "橡皮",
        pictureOptions = listOf(
            PictureOption("u120_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u120_s5_p2_opt1_1", "Penghapus", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u120_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘书",
        targetPinyin = "mìshū",
        targetTranslation = "Sekretaris",
        correctAnswer = "Sekretaris",
        audioToSpeak = "秘书",
        pictureOptions = listOf(
            PictureOption("u120_s5_p2_opt2_1", "Sekretaris", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u120_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u120_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u120_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛笔",
        targetPinyin = "máobǐ",
        targetTranslation = "Kuas kaligrafi",
        correctAnswer = "Kuas kaligrafi",
        audioToSpeak = "毛笔",
        pictureOptions = listOf(
            PictureOption("u120_s5_p2_q3_pc1_opt3", "Kuas kaligrafi", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u120_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u120_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s5_p2_m3_1", "毛笔", "máobǐ", "Kuas kaligrafi"),
            MatchPairItem("u120_s5_p2_m3_2", "橡皮", "xiàngpí", "Penghapus"),
            MatchPairItem("u120_s5_p2_m3_3", "秘书", "mìshū", "Sekretaris")
        )
    ),

    Exercise(
        id = "u120_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penghapus",
        sentenceWithBlank = "橡皮 (________)",
        targetHanzi = "橡皮",
        targetPinyin = "xiàngpí",
        correctAnswer = "xiangpi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "p", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "橡皮"
    ),

    Exercise(
        id = "u120_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekretaris",
        sentenceWithBlank = "秘书 (________)",
        targetHanzi = "秘书",
        targetPinyin = "mìshū",
        correctAnswer = "mishu",
        keyboardKeys = listOf("m", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "秘书"
    ),

    Exercise(
        id = "u120_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 我们 经理的 新 秘书。",
        targetPinyin = "Tā shì wǒmen jīnglǐde xīn mìshū.",
        targetTranslation = "Dia adalah sekretaris baru manajer kami.",
        correctAnswer = "Dia adalah sekretaris baru manajer kami.",
        audioToSpeak = "她是我们经理的新秘书。",
        options = listOf(
            "Dia adalah sekretaris baru manajer kami.",
            "Gambar filmnya sangat indah.",
            "Luas kamar ini sangat besar.",
            "Layar ponsel menampilkan bahwa hari ini akan hujan."
        )
    ),

    Exercise(
        id = "u120_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 用 橡皮 擦掉了 写错的 字。",
        targetPinyin = "Wǒ yòng xiàngpí cādiàole xiěcuòde zì.",
        targetTranslation = "Saya menghapus huruf yang salah tulis dengan penghapus.",
        correctAnswer = "Saya menghapus huruf yang salah tulis dengan penghapus.",
        illustrationRes = 0,
        audioToSpeak = "我用橡皮擦掉了写错的字。",
        options = listOf(
            "Saya menghapus huruf yang salah tulis dengan penghapus.",
            "Dia adalah sekretaris baru manajer kami.",
            "Kita harus mengatasi kesulitan.",
            "Saya sudah berhasil meyakinkannya."
        )
    ),

    Exercise(
        id = "u120_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah sekretaris baru manajer kami.",
        targetHanzi = "她 是 我们 经理的 新 秘书。",
        targetPinyin = "Tā shì wǒmen jīnglǐde xīn mìshū.",
        wordChips = listOf("经理的:jīnglǐde", "我们:wǒmen", "秘书。:mìshū.", "是:shì", "她:Tā", "新:xīn"),
        correctAnswer = "她,是,我们,经理的,新,秘书。",
        illustrationRes = 0,
        audioToSpeak = "她是我们经理的新秘书。"
    ),

    Exercise(
        id = "u120_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menghapus huruf yang salah tulis dengan penghapus.",
        targetHanzi = "我 用 橡皮 擦掉了 写错的 字。",
        targetPinyin = "Wǒ yòng xiàngpí cādiàole xiěcuòde zì.",
        wordChips = listOf("橡皮:xiàngpí", "写错的:xiěcuòde", "字。:zì.", "我:Wǒ", "用:yòng", "擦掉了:cādiàole"),
        correctAnswer = "我,用,橡皮,擦掉了,写错的,字。",
        audioToSpeak = "我用橡皮擦掉了写错的字。"
    )
)
