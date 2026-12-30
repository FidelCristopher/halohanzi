package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage2Part1Exercises = listOf(
    Exercise(
        id = "u171_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个屏幕很大。",
        targetPinyin = "Zhège píngmù hěn dà.",
        targetTranslation = "Layar ini sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大。:dà.", "这个:Zhège", "很:hěn", "屏幕:píngmù"),
        correctAnswer = "这个,屏幕,很,大。",
        audioToSpeak = "这个屏幕很大。"
    ),
    Exercise(
        id = "u171_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了新键盘。",
        targetPinyin = "Wǒ mǎi le xīnjiànpán.",
        targetTranslation = "Saya membeli keyboard baru.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "我:Wǒ", "买:mǎi", "新键盘。:xīnjiànpán."),
        correctAnswer = "我,买,了,新键盘。",
        audioToSpeak = "我买了新键盘。"
    ),
    Exercise(
        id = "u171_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个屏幕很大。",
        targetPinyin = "Zhège píngmù hěn dà.",
        targetTranslation = "Layar ini sangat besar.",
        sentenceWithBlank = "____ 屏幕 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "很:hěn", "屏幕:píngmù"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个屏幕很大。"
    ),
    Exercise(
        id = "u171_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了新键盘。",
        targetPinyin = "Wǒ mǎi le xīnjiànpán.",
        targetTranslation = "Saya membeli keyboard baru.",
        sentenceWithBlank = "____ 买 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "新键盘。:xīnjiànpán.", "了:le", "买:mǎi"),
        correctAnswer = "我,新键盘。",
        audioToSpeak = "我买了新键盘。"
    ),
    Exercise(
        id = "u171_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屏幕",
        targetPinyin = "píngmù",
        targetTranslation = "Layar",
        correctAnswer = "Layar",
        audioToSpeak = "屏幕",
        pictureOptions = listOf(
            PictureOption("u171_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u171_s2_p1_opt1_1", "Layar", "", R.drawable.art_digi_camera, true),
            PictureOption("u171_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u171_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        targetTranslation = "Papan ketik / keyboard",
        correctAnswer = "Papan ketik / keyboard",
        audioToSpeak = "键盘",
        pictureOptions = listOf(
            PictureOption("u171_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u171_s2_p1_opt2_1", "Papan ketik / keyboard", "", R.drawable.art_food_cup, true)
        )
    ),

    Exercise(
        id = "u171_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键",
        targetPinyin = "jiàn",
        targetTranslation = "Tombol",
        correctAnswer = "Tombol",
        audioToSpeak = "键",
        pictureOptions = listOf(
            PictureOption("u171_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u171_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s2_p1_q3_pc1_opt4", "Tombol", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u171_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s2_p1_m3_1", "屏幕", "píngmù", "Layar"),
            MatchPairItem("u171_s2_p1_m3_2", "键盘", "jiànpán", "Papan ketik / keyboard"),
            MatchPairItem("u171_s2_p1_m3_3", "键", "jiàn", "Tombol")
        )
    ),

    Exercise(
        id = "u171_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Layar",
        sentenceWithBlank = "屏幕 (________)",
        targetHanzi = "屏幕",
        targetPinyin = "píngmù",
        correctAnswer = "pingmu",
        keyboardKeys = listOf("p", "i", "n", "g", "m", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "屏幕"
    ),

    Exercise(
        id = "u171_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Papan ketik / keyboard",
        sentenceWithBlank = "键盘 (________)",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        correctAnswer = "jianpan",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "键盘"
    ),

    Exercise(
        id = "u171_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 屏幕 很 大。",
        targetPinyin = "Zhège píngmù hěn dà.",
        targetTranslation = "Layar ini sangat besar.",
        correctAnswer = "Layar ini sangat besar.",
        audioToSpeak = "这个屏幕很大。",
        options = listOf(
            "Layar ini sangat besar.",
            "Silakan tekan tombol ini di papan ketik.",
            "Jangan terus-terusan melihat layar ponsel.",
            "Jaringan internet di sini sangat cepat."
        )
    ),

    Exercise(
        id = "u171_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买 了 新键盘。",
        targetPinyin = "Wǒ mǎi le xīnjiànpán.",
        targetTranslation = "Saya membeli keyboard baru.",
        correctAnswer = "Saya membeli keyboard baru.",
        illustrationRes = 0,
        audioToSpeak = "我买了新键盘。",
        options = listOf(
            "Saya membeli keyboard baru.",
            "Saya sudah mengunduh musik.",
            "Data-data ini sangat penting bagi kita.",
            "Kamu bisa mengunduh berkas dari internet."
        )
    ),

    Exercise(
        id = "u171_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Layar ini sangat besar.",
        targetHanzi = "这个 屏幕 很 大。",
        targetPinyin = "Zhège píngmù hěn dà.",
        wordChips = listOf("大。:dà.", "这个:Zhège", "很:hěn", "屏幕:píngmù"),
        correctAnswer = "这个,屏幕,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这个屏幕很大。"
    ),

    Exercise(
        id = "u171_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli keyboard baru.",
        targetHanzi = "我 买 了 新键盘。",
        targetPinyin = "Wǒ mǎi le xīnjiànpán.",
        wordChips = listOf("了:le", "我:Wǒ", "买:mǎi", "新键盘。:xīnjiànpán."),
        correctAnswer = "我,买,了,新键盘。",
        audioToSpeak = "我买了新键盘。"
    )
)

val bab171Stage2Part2Exercises = listOf(
    Exercise(
        id = "u171_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        targetTranslation = "Papan ketik / keyboard",
        correctAnswer = "Papan ketik / keyboard",
        audioToSpeak = "键盘",
        pictureOptions = listOf(
            PictureOption("u171_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s2_p2_opt1_1", "Papan ketik / keyboard", "", R.drawable.art_food_cup, true)
        )
    ),

    Exercise(
        id = "u171_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键",
        targetPinyin = "jiàn",
        targetTranslation = "Tombol",
        correctAnswer = "Tombol",
        audioToSpeak = "键",
        pictureOptions = listOf(
            PictureOption("u171_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s2_p2_opt2_1", "Tombol", "", R.drawable.art_cal_today, true),
            PictureOption("u171_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u171_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u171_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屏幕",
        targetPinyin = "píngmù",
        targetTranslation = "Layar",
        correctAnswer = "Layar",
        audioToSpeak = "屏幕",
        pictureOptions = listOf(
            PictureOption("u171_s2_p2_q3_pc1_opt1", "Layar", "", R.drawable.art_digi_camera, true),
            PictureOption("u171_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u171_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s2_p2_m3_1", "屏幕", "píngmù", "Layar"),
            MatchPairItem("u171_s2_p2_m3_2", "键盘", "jiànpán", "Papan ketik / keyboard"),
            MatchPairItem("u171_s2_p2_m3_3", "键", "jiàn", "Tombol")
        )
    ),

    Exercise(
        id = "u171_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Papan ketik / keyboard",
        sentenceWithBlank = "键盘 (________)",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        correctAnswer = "jianpan",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "键盘"
    ),

    Exercise(
        id = "u171_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tombol",
        sentenceWithBlank = "键 (________)",
        targetHanzi = "键",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "键"
    ),

    Exercise(
        id = "u171_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按 键盘 上 这个 键。",
        targetPinyin = "Qǐng àn jiànpán shàng zhège jiàn.",
        targetTranslation = "Silakan tekan tombol ini di papan ketik.",
        correctAnswer = "Silakan tekan tombol ini di papan ketik.",
        audioToSpeak = "请按键盘上这个键。",
        options = listOf(
            "Silakan tekan tombol ini di papan ketik.",
            "Jangan terus-terusan melihat layar ponsel.",
            "Jaringan internet di sini sangat cepat.",
            "Saya sudah mengunduh musik."
        )
    ),

    Exercise(
        id = "u171_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 一直 看 手机 的 屏幕。",
        targetPinyin = "Búyào yìzhí kàn shǒujī de píngmù.",
        targetTranslation = "Jangan terus-terusan melihat layar ponsel.",
        correctAnswer = "Jangan terus-terusan melihat layar ponsel.",
        illustrationRes = 0,
        audioToSpeak = "不要一直看手机的屏幕。",
        options = listOf(
            "Jangan terus-terusan melihat layar ponsel.",
            "Data-data ini sangat penting bagi kita.",
            "Kamu bisa mengunduh berkas dari internet.",
            "Saya memakai ponsel pintar."
        )
    ),

    Exercise(
        id = "u171_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan tekan tombol ini di papan ketik.",
        targetHanzi = "请 按 键盘 上 这个 键。",
        targetPinyin = "Qǐng àn jiànpán shàng zhège jiàn.",
        wordChips = listOf("键。:jiàn.", "请:Qǐng", "键盘:jiànpán", "上:shàng", "这个:zhège", "按:àn"),
        correctAnswer = "请,按,键盘,上,这个,键。",
        illustrationRes = 0,
        audioToSpeak = "请按键盘上这个键。"
    ),

    Exercise(
        id = "u171_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terus-terusan melihat layar ponsel.",
        targetHanzi = "不要 一直 看 手机 的 屏幕。",
        targetPinyin = "Búyào yìzhí kàn shǒujī de píngmù.",
        wordChips = listOf("的:de", "手机:shǒujī", "不要:Búyào", "屏幕。:píngmù.", "一直:yìzhí", "看:kàn"),
        correctAnswer = "不要,一直,看,手机,的,屏幕。",
        audioToSpeak = "不要一直看手机的屏幕。"
    )
)
