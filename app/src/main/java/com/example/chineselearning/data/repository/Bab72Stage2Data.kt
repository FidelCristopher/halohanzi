package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage2Part1Exercises = listOf(
    Exercise(
        id = "u72_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请扫码付款。",
        targetPinyin = "Qǐng sǎomǎ fùkuǎn.",
        targetTranslation = "Silakan pindai kode QR untuk membayar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("扫码:sǎomǎ", "请:Qǐng", "付款。:fùkuǎn."),
        correctAnswer = "请,扫码,付款。",
        audioToSpeak = "请扫码付款。"
    ),
    Exercise(
        id = "u72_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要浪费粮食。",
        targetPinyin = "Bùyào làngfèi liángshi.",
        targetTranslation = "Jangan memboroskan makanan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:Bùyào", "浪费:làngfèi", "粮食。:liángshi."),
        correctAnswer = "不要,浪费,粮食。",
        audioToSpeak = "不要浪费粮食。"
    ),
    Exercise(
        id = "u72_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请扫码付款。",
        targetPinyin = "Qǐng sǎomǎ fùkuǎn.",
        targetTranslation = "Silakan pindai kode QR untuk membayar.",
        sentenceWithBlank = "____ 扫码 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "付款。:fùkuǎn.", "扫码:sǎomǎ", "不要:Bùyào"),
        correctAnswer = "请,付款。",
        audioToSpeak = "请扫码付款。"
    ),
    Exercise(
        id = "u72_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要浪费粮食。",
        targetPinyin = "Bùyào làngfèi liángshi.",
        targetTranslation = "Jangan memboroskan makanan.",
        sentenceWithBlank = "____ 浪费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Bùyào", "粮食。:liángshi.", "浪费:làngfèi", "扫码:sǎomǎ"),
        correctAnswer = "不要,粮食。",
        audioToSpeak = "不要浪费粮食。"
    ),
    Exercise(
        id = "u72_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫码",
        targetPinyin = "sǎomǎ",
        targetTranslation = "Memindai kode QR",
        correctAnswer = "Memindai kode QR",
        audioToSpeak = "扫码",
        pictureOptions = listOf(
            PictureOption("u72_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u72_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u72_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s2_p1_opt1_1", "Memindai kode QR", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u72_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        targetTranslation = "Memboroskan",
        correctAnswer = "Memboroskan",
        audioToSpeak = "浪费",
        pictureOptions = listOf(
            PictureOption("u72_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u72_s2_p1_opt2_1", "Memboroskan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u72_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准确",
        targetPinyin = "zhǔnquè",
        targetTranslation = "Akurat / tepat",
        correctAnswer = "Akurat / tepat",
        audioToSpeak = "准确",
        pictureOptions = listOf(
            PictureOption("u72_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u72_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s2_p1_q3_pc1_opt2", "Akurat / tepat", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u72_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p1_m3_1", "扫码", "sǎomǎ", "Memindai kode QR"),
            MatchPairItem("u72_s2_p1_m3_2", "浪费", "làngfèi", "Memboroskan"),
            MatchPairItem("u72_s2_p1_m3_3", "准确", "zhǔnquè", "Akurat / tepat")
        )
    ),

    Exercise(
        id = "u72_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memindai kode QR",
        sentenceWithBlank = "扫码 (________)",
        targetHanzi = "扫码",
        targetPinyin = "sǎomǎ",
        correctAnswer = "saoma",
        keyboardKeys = listOf("s", "a", "o", "m", "e", "i", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "扫码"
    ),

    Exercise(
        id = "u72_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memboroskan",
        sentenceWithBlank = "浪费 (________)",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        correctAnswer = "langfei",
        keyboardKeys = listOf("l", "a", "n", "g", "f", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "浪费"
    ),

    Exercise(
        id = "u72_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 扫码 付款。",
        targetPinyin = "Qǐng sǎomǎ fùkuǎn.",
        targetTranslation = "Silakan pindai kode QR untuk membayar.",
        correctAnswer = "Silakan pindai kode QR untuk membayar.",
        audioToSpeak = "请扫码付款。",
        options = listOf(
            "Silakan pindai kode QR untuk membayar.",
            "Jawabanmu sangat akurat.",
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Dia meraih nilai yang bagus."
        )
    ),

    Exercise(
        id = "u72_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 浪费 粮食。",
        targetPinyin = "Bùyào làngfèi liángshi.",
        targetTranslation = "Jangan memboroskan makanan.",
        correctAnswer = "Jangan memboroskan makanan.",
        illustrationRes = 0,
        audioToSpeak = "不要浪费粮食。",
        options = listOf(
            "Jangan memboroskan makanan.",
            "Tolong percepat kecepatannya.",
            "Kita memperoleh banyak informasi di internet.",
            "Dia bekerja keras dan meraih kemajuan besar."
        )
    ),

    Exercise(
        id = "u72_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan pindai kode QR untuk membayar.",
        targetHanzi = "请 扫码 付款。",
        targetPinyin = "Qǐng sǎomǎ fùkuǎn.",
        wordChips = listOf("扫码:sǎomǎ", "请:Qǐng", "付款。:fùkuǎn."),
        correctAnswer = "请,扫码,付款。",
        illustrationRes = 0,
        audioToSpeak = "请扫码付款。"
    ),

    Exercise(
        id = "u72_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan memboroskan makanan.",
        targetHanzi = "不要 浪费 粮食。",
        targetPinyin = "Bùyào làngfèi liángshi.",
        wordChips = listOf("不要:Bùyào", "浪费:làngfèi", "粮食。:liángshi."),
        correctAnswer = "不要,浪费,粮食。",
        audioToSpeak = "不要浪费粮食。"
    )
)

val bab72Stage2Part2Exercises = listOf(
    Exercise(
        id = "u72_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        targetTranslation = "Memboroskan",
        correctAnswer = "Memboroskan",
        audioToSpeak = "浪费",
        pictureOptions = listOf(
            PictureOption("u72_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s2_p2_opt1_1", "Memboroskan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u72_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准确",
        targetPinyin = "zhǔnquè",
        targetTranslation = "Akurat / tepat",
        correctAnswer = "Akurat / tepat",
        audioToSpeak = "准确",
        pictureOptions = listOf(
            PictureOption("u72_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s2_p2_opt2_1", "Akurat / tepat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u72_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u72_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫码",
        targetPinyin = "sǎomǎ",
        targetTranslation = "Memindai kode QR",
        correctAnswer = "Memindai kode QR",
        audioToSpeak = "扫码",
        pictureOptions = listOf(
            PictureOption("u72_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u72_s2_p2_q3_pc1_opt2", "Memindai kode QR", "", R.drawable.art_digi_internet, true),
            PictureOption("u72_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u72_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s2_p2_m3_1", "扫码", "sǎomǎ", "Memindai kode QR"),
            MatchPairItem("u72_s2_p2_m3_2", "浪费", "làngfèi", "Memboroskan"),
            MatchPairItem("u72_s2_p2_m3_3", "准确", "zhǔnquè", "Akurat / tepat")
        )
    ),

    Exercise(
        id = "u72_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memboroskan",
        sentenceWithBlank = "浪费 (________)",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        correctAnswer = "langfei",
        keyboardKeys = listOf("l", "a", "n", "g", "f", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "浪费"
    ),

    Exercise(
        id = "u72_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akurat / tepat",
        sentenceWithBlank = "准确 (________)",
        targetHanzi = "准确",
        targetPinyin = "zhǔnquè",
        correctAnswer = "zhunque",
        keyboardKeys = listOf("z", "h", "u", "n", "q", "e", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "准确"
    ),

    Exercise(
        id = "u72_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 回答 非常 准确。",
        targetPinyin = "Nǐde huídá fēicháng zhǔnquè.",
        targetTranslation = "Jawabanmu sangat akurat.",
        correctAnswer = "Jawabanmu sangat akurat.",
        audioToSpeak = "你的回答非常准确。",
        options = listOf(
            "Jawabanmu sangat akurat.",
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Dia meraih nilai yang bagus.",
            "Tolong percepat kecepatannya."
        )
    ),

    Exercise(
        id = "u72_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 不应该 浪费 时间 和 金钱。",
        targetPinyin = "Wǒmen bùyīnggāi làngfèi shíjiān hé jīnqián.",
        targetTranslation = "Kita seharusnya tidak memboroskan waktu dan uang.",
        correctAnswer = "Kita seharusnya tidak memboroskan waktu dan uang.",
        illustrationRes = 0,
        audioToSpeak = "我们不应该浪费时间和金钱。",
        options = listOf(
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Kita memperoleh banyak informasi di internet.",
            "Dia bekerja keras dan meraih kemajuan besar.",
            "Silakan masuk ke ruang rapat."
        )
    ),

    Exercise(
        id = "u72_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jawabanmu sangat akurat.",
        targetHanzi = "你的 回答 非常 准确。",
        targetPinyin = "Nǐde huídá fēicháng zhǔnquè.",
        wordChips = listOf("准确。:zhǔnquè.", "非常:fēicháng", "你的:Nǐde", "回答:huídá"),
        correctAnswer = "你的,回答,非常,准确。",
        illustrationRes = 0,
        audioToSpeak = "你的回答非常准确。"
    ),

    Exercise(
        id = "u72_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita seharusnya tidak memboroskan waktu dan uang.",
        targetHanzi = "我们 不应该 浪费 时间 和 金钱。",
        targetPinyin = "Wǒmen bùyīnggāi làngfèi shíjiān hé jīnqián.",
        wordChips = listOf("和:hé", "我们:Wǒmen", "时间:shíjiān", "金钱。:jīnqián.", "浪费:làngfèi", "不应该:bùyīnggāi"),
        correctAnswer = "我们,不应该,浪费,时间,和,金钱。",
        audioToSpeak = "我们不应该浪费时间和金钱。"
    )
)
