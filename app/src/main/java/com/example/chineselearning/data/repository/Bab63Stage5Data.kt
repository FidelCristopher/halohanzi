package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage5Part1Exercises = listOf(
    Exercise(
        id = "u63_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天写日记。",
        targetPinyin = "Wǒ měitiān xiě rìjì.",
        targetTranslation = "Saya menulis buku harian setiap hari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("日记。:rìjì.", "写:xiě", "每天:měitiān", "我:Wǒ"),
        correctAnswer = "我,每天,写,日记。",
        audioToSpeak = "我每天写日记。"
    ),
    Exercise(
        id = "u63_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是什么日期？",
        targetPinyin = "Jīntiān shì shénme rìqī?",
        targetTranslation = "Tanggal berapa hari ini?",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "日期？:rìqī?", "是:shì", "什么:shénme"),
        correctAnswer = "今天,是,什么,日期？",
        audioToSpeak = "今天是什么日期？"
    ),
    Exercise(
        id = "u63_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天写日记。",
        targetPinyin = "Wǒ měitiān xiě rìjì.",
        targetTranslation = "Saya menulis buku harian setiap hari.",
        sentenceWithBlank = "____ 每天 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "日记。:rìjì.", "写:xiě", "每天:měitiān"),
        correctAnswer = "我,日记。",
        audioToSpeak = "我每天写日记。"
    ),
    Exercise(
        id = "u63_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是什么日期？",
        targetPinyin = "Jīntiān shì shénme rìqī?",
        targetTranslation = "Tanggal berapa hari ini?",
        sentenceWithBlank = "____ 是 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "日期？:rìqī?", "是:shì", "什么:shénme"),
        correctAnswer = "今天,日期？",
        audioToSpeak = "今天是什么日期？"
    ),
    Exercise(
        id = "u63_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日记",
        targetPinyin = "rìjì",
        targetTranslation = "Buku harian",
        correctAnswer = "Buku harian",
        audioToSpeak = "日记",
        pictureOptions = listOf(
            PictureOption("u63_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s5_p1_opt1_1", "Buku harian", "", R.drawable.art_cal_today, true),
            PictureOption("u63_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u63_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        targetTranslation = "Tanggal",
        correctAnswer = "Tanggal",
        audioToSpeak = "日期",
        pictureOptions = listOf(
            PictureOption("u63_s5_p1_opt2_1", "Tanggal", "", R.drawable.art_cal_today, true),
            PictureOption("u63_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u63_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u63_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u63_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日子",
        targetPinyin = "rìzi",
        targetTranslation = "Hari / kehidupan",
        correctAnswer = "Hari / kehidupan",
        audioToSpeak = "日子",
        pictureOptions = listOf(
            PictureOption("u63_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s5_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u63_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u63_s5_p1_q3_pc1_opt4", "Hari / kehidupan", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u63_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p1_m3_1", "日记", "rìjì", "Buku harian"),
            MatchPairItem("u63_s5_p1_m3_2", "日期", "rìqī", "Tanggal"),
            MatchPairItem("u63_s5_p1_m3_3", "日子", "rìzi", "Hari / kehidupan")
        )
    ),

    Exercise(
        id = "u63_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buku harian",
        sentenceWithBlank = "日记 (________)",
        targetHanzi = "日记",
        targetPinyin = "rìjì",
        correctAnswer = "riji",
        keyboardKeys = listOf("r", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日记"
    ),

    Exercise(
        id = "u63_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanggal",
        sentenceWithBlank = "日期 (________)",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        correctAnswer = "riqi",
        keyboardKeys = listOf("r", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日期"
    ),

    Exercise(
        id = "u63_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 写 日记。",
        targetPinyin = "Wǒ měitiān xiě rìjì.",
        targetTranslation = "Saya menulis buku harian setiap hari.",
        correctAnswer = "Saya menulis buku harian setiap hari.",
        audioToSpeak = "我每天写日记。",
        options = listOf(
            "Saya menulis buku harian setiap hari.",
            "Guru berkata karangan saya ditulis dengan baik.",
            "Dia adalah penulis terkenal.",
            "Saya adalah pembaca."
        )
    ),

    Exercise(
        id = "u63_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 是 什么 日期？",
        targetPinyin = "Jīntiān shì shénme rìqī?",
        targetTranslation = "Tanggal berapa hari ini?",
        correctAnswer = "Tanggal berapa hari ini?",
        illustrationRes = 0,
        audioToSpeak = "今天是什么日期？",
        options = listOf(
            "Tanggal berapa hari ini?",
            "Kehidupan kita semakin baik.",
            "Tolong tuliskan tanggal hari ini.",
            "Tolong buka halaman web ini."
        )
    ),

    Exercise(
        id = "u63_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menulis buku harian setiap hari.",
        targetHanzi = "我 每天 写 日记。",
        targetPinyin = "Wǒ měitiān xiě rìjì.",
        wordChips = listOf("日记。:rìjì.", "写:xiě", "每天:měitiān", "我:Wǒ"),
        correctAnswer = "我,每天,写,日记。",
        illustrationRes = 0,
        audioToSpeak = "我每天写日记。"
    ),

    Exercise(
        id = "u63_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanggal berapa hari ini?",
        targetHanzi = "今天 是 什么 日期？",
        targetPinyin = "Jīntiān shì shénme rìqī?",
        wordChips = listOf("今天:Jīntiān", "日期？:rìqī?", "是:shì", "什么:shénme"),
        correctAnswer = "今天,是,什么,日期？",
        audioToSpeak = "今天是什么日期？"
    )
)

val bab63Stage5Part2Exercises = listOf(
    Exercise(
        id = "u63_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        targetTranslation = "Tanggal",
        correctAnswer = "Tanggal",
        audioToSpeak = "日期",
        pictureOptions = listOf(
            PictureOption("u63_s5_p2_opt1_1", "Tanggal", "", R.drawable.art_cal_today, true),
            PictureOption("u63_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u63_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u63_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日子",
        targetPinyin = "rìzi",
        targetTranslation = "Hari / kehidupan",
        correctAnswer = "Hari / kehidupan",
        audioToSpeak = "日子",
        pictureOptions = listOf(
            PictureOption("u63_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u63_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u63_s5_p2_opt2_1", "Hari / kehidupan", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u63_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日记",
        targetPinyin = "rìjì",
        targetTranslation = "Buku harian",
        correctAnswer = "Buku harian",
        audioToSpeak = "日记",
        pictureOptions = listOf(
            PictureOption("u63_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s5_p2_q3_pc1_opt1", "Buku harian", "", R.drawable.art_cal_today, true),
            PictureOption("u63_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u63_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u63_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p2_m3_1", "日记", "rìjì", "Buku harian"),
            MatchPairItem("u63_s5_p2_m3_2", "日期", "rìqī", "Tanggal"),
            MatchPairItem("u63_s5_p2_m3_3", "日子", "rìzi", "Hari / kehidupan")
        )
    ),

    Exercise(
        id = "u63_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanggal",
        sentenceWithBlank = "日期 (________)",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        correctAnswer = "riqi",
        keyboardKeys = listOf("r", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日期"
    ),

    Exercise(
        id = "u63_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari / kehidupan",
        sentenceWithBlank = "日子 (________)",
        targetHanzi = "日子",
        targetPinyin = "rìzi",
        correctAnswer = "rizi",
        keyboardKeys = listOf("r", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日子"
    ),

    Exercise(
        id = "u63_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 日子 越来越 好。",
        targetPinyin = "Wǒmen de rìzi yuèláiyuè hǎo.",
        targetTranslation = "Kehidupan kita semakin baik.",
        correctAnswer = "Kehidupan kita semakin baik.",
        audioToSpeak = "我们的日子越来越好。",
        options = listOf(
            "Kehidupan kita semakin baik.",
            "Dia adalah penulis terkenal.",
            "Saya adalah pembaca.",
            "Siapa pengarang artikel ini?"
        )
    ),

    Exercise(
        id = "u63_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写 下 今天 的 日期。",
        targetPinyin = "Qǐng xiě xià jīntiān de rìqī.",
        targetTranslation = "Tolong tuliskan tanggal hari ini.",
        correctAnswer = "Tolong tuliskan tanggal hari ini.",
        illustrationRes = 0,
        audioToSpeak = "请写下今天的日期。",
        options = listOf(
            "Tolong tuliskan tanggal hari ini.",
            "Kehidupan kita semakin baik.",
            "Tolong buka halaman web ini.",
            "Saya menerima surat balasannya."
        )
    ),

    Exercise(
        id = "u63_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehidupan kita semakin baik.",
        targetHanzi = "我们 的 日子 越来越 好。",
        targetPinyin = "Wǒmen de rìzi yuèláiyuè hǎo.",
        wordChips = listOf("我们:Wǒmen", "的:de", "好。:hǎo.", "越来越:yuèláiyuè", "日子:rìzi"),
        correctAnswer = "我们,的,日子,越来越,好。",
        illustrationRes = 0,
        audioToSpeak = "我们的日子越来越好。"
    ),

    Exercise(
        id = "u63_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuliskan tanggal hari ini.",
        targetHanzi = "请 写 下 今天 的 日期。",
        targetPinyin = "Qǐng xiě xià jīntiān de rìqī.",
        wordChips = listOf("请:Qǐng", "的:de", "今天:jīntiān", "日期。:rìqī.", "写:xiě", "下:xià"),
        correctAnswer = "请,写,下,今天,的,日期。",
        audioToSpeak = "请写下今天的日期。"
    )
)
