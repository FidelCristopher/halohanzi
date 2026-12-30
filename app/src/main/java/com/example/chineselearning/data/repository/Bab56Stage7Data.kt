package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage7Part1Exercises = listOf(
    Exercise(
        id = "u56_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "非常感谢你！",
        targetPinyin = "Fēicháng gǎnxiè nǐ!",
        targetTranslation = "Terima kasih banyak kepadamu!",
        dialogueSpeakerText = "不客气！",
        dialogueSpeakerPinyin = "Bú kèqì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:Fēicháng", "你！:nǐ!", "感谢:gǎnxiè"),
        correctAnswer = "非常,感谢,你！",
        audioToSpeak = "非常感谢你！"
    ),
    Exercise(
        id = "u56_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你原谅我。",
        targetPinyin = "Qǐng nǐ yuánliàng wǒ.",
        targetTranslation = "Tolong maafkan saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我。:wǒ.", "请:Qǐng", "你:nǐ", "原谅:yuánliàng"),
        correctAnswer = "请,你,原谅,我。",
        audioToSpeak = "请你原谅我。"
    ),
    Exercise(
        id = "u56_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "非常感谢你！",
        targetPinyin = "Fēicháng gǎnxiè nǐ!",
        targetTranslation = "Terima kasih banyak kepadamu!",
        sentenceWithBlank = "____ 感谢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("非常:Fēicháng", "你！:nǐ!", "感谢:gǎnxiè", "我。:wǒ."),
        correctAnswer = "非常,你！",
        audioToSpeak = "非常感谢你！"
    ),
    Exercise(
        id = "u56_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你原谅我。",
        targetPinyin = "Qǐng nǐ yuánliàng wǒ.",
        targetTranslation = "Tolong maafkan saya.",
        sentenceWithBlank = "____ 你 原谅 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "我。:wǒ.", "你:nǐ", "原谅:yuánliàng"),
        correctAnswer = "请,我。",
        audioToSpeak = "请你原谅我。"
    ),
    Exercise(
        id = "u56_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱",
        targetPinyin = "bào",
        targetTranslation = "Memeluk",
        correctAnswer = "Memeluk",
        audioToSpeak = "抱",
        pictureOptions = listOf(
            PictureOption("u56_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u56_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u56_s7_p1_opt1_1", "Memeluk", "", R.drawable.art_calendar_clock, true),
            PictureOption("u56_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u56_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        targetTranslation = "Berterima kasih",
        correctAnswer = "Berterima kasih",
        audioToSpeak = "感谢",
        pictureOptions = listOf(
            PictureOption("u56_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u56_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u56_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u56_s7_p1_opt2_1", "Berterima kasih", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u56_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原谅",
        targetPinyin = "yuánliàng",
        targetTranslation = "Memaafkan",
        correctAnswer = "Memaafkan",
        audioToSpeak = "原谅",
        pictureOptions = listOf(
            PictureOption("u56_s7_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s7_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u56_s7_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s7_p1_q3_pc1_opt4", "Memaafkan", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u56_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s7_p1_m3_1", "抱", "bào", "Memeluk"),
            MatchPairItem("u56_s7_p1_m3_2", "感谢", "gǎnxiè", "Berterima kasih"),
            MatchPairItem("u56_s7_p1_m3_3", "原谅", "yuánliàng", "Memaafkan")
        )
    ),

    Exercise(
        id = "u56_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memeluk",
        sentenceWithBlank = "抱 (________)",
        targetHanzi = "抱",
        targetPinyin = "bào",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "抱"
    ),

    Exercise(
        id = "u56_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berterima kasih",
        sentenceWithBlank = "感谢 (________)",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        correctAnswer = "ganxie",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感谢"
    ),

    Exercise(
        id = "u56_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非常 感谢 你！",
        targetPinyin = "Fēicháng gǎnxiè nǐ!",
        targetTranslation = "Terima kasih banyak kepadamu!",
        correctAnswer = "Terima kasih banyak kepadamu!",
        audioToSpeak = "非常感谢你！",
        options = listOf(
            "Terima kasih banyak kepadamu!",
            "Hari ini banyak kerabat datang ke rumah kami.",
            "Dia adalah cucu laki-laki saya.",
            "Cucu perempuan sangat suka membaca buku."
        )
    ),

    Exercise(
        id = "u56_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 你 原谅 我。",
        targetPinyin = "Qǐng nǐ yuánliàng wǒ.",
        targetTranslation = "Tolong maafkan saya.",
        correctAnswer = "Tolong maafkan saya.",
        illustrationRes = 0,
        audioToSpeak = "请你原谅我。",
        options = listOf(
            "Tolong maafkan saya.",
            "Akhir pekan saya menemani teman makan bersama.",
            "Terima kasih banyak kepadamu!",
            "Ibu memeluk anaknya dengan lembut."
        )
    ),

    Exercise(
        id = "u56_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih banyak kepadamu!",
        targetHanzi = "非常 感谢 你！",
        targetPinyin = "Fēicháng gǎnxiè nǐ!",
        wordChips = listOf("非常:Fēicháng", "你！:nǐ!", "感谢:gǎnxiè"),
        correctAnswer = "非常,感谢,你！",
        illustrationRes = 0,
        audioToSpeak = "非常感谢你！"
    ),

    Exercise(
        id = "u56_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong maafkan saya.",
        targetHanzi = "请 你 原谅 我。",
        targetPinyin = "Qǐng nǐ yuánliàng wǒ.",
        wordChips = listOf("我。:wǒ.", "请:Qǐng", "你:nǐ", "原谅:yuánliàng"),
        correctAnswer = "请,你,原谅,我。",
        audioToSpeak = "请你原谅我。"
    )
)

val bab56Stage7Part2Exercises = listOf(
    Exercise(
        id = "u56_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        targetTranslation = "Berterima kasih",
        correctAnswer = "Berterima kasih",
        audioToSpeak = "感谢",
        pictureOptions = listOf(
            PictureOption("u56_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u56_s7_p2_opt1_1", "Berterima kasih", "", R.drawable.art_etq_bow, true),
            PictureOption("u56_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u56_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原谅",
        targetPinyin = "yuánliàng",
        targetTranslation = "Memaafkan",
        correctAnswer = "Memaafkan",
        audioToSpeak = "原谅",
        pictureOptions = listOf(
            PictureOption("u56_s7_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u56_s7_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u56_s7_p2_opt2_1", "Memaafkan", "", R.drawable.art_pos_front, true),
            PictureOption("u56_s7_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u56_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱",
        targetPinyin = "bào",
        targetTranslation = "Memeluk",
        correctAnswer = "Memeluk",
        audioToSpeak = "抱",
        pictureOptions = listOf(
            PictureOption("u56_s7_p2_q3_pc1_opt1", "Memeluk", "", R.drawable.art_calendar_clock, true),
            PictureOption("u56_s7_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u56_s7_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s7_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u56_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s7_p2_m3_1", "抱", "bào", "Memeluk"),
            MatchPairItem("u56_s7_p2_m3_2", "感谢", "gǎnxiè", "Berterima kasih"),
            MatchPairItem("u56_s7_p2_m3_3", "原谅", "yuánliàng", "Memaafkan")
        )
    ),

    Exercise(
        id = "u56_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berterima kasih",
        sentenceWithBlank = "感谢 (________)",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        correctAnswer = "ganxie",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感谢"
    ),

    Exercise(
        id = "u56_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memaafkan",
        sentenceWithBlank = "原谅 (________)",
        targetHanzi = "原谅",
        targetPinyin = "yuánliàng",
        correctAnswer = "yuanliang",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "原谅"
    ),

    Exercise(
        id = "u56_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 轻轻 抱 了 一下 孩子。",
        targetPinyin = "Māma qīngqīng bào le yíxià háizi.",
        targetTranslation = "Ibu memeluk anaknya dengan lembut.",
        correctAnswer = "Ibu memeluk anaknya dengan lembut.",
        audioToSpeak = "妈妈轻轻抱了一下孩子。",
        options = listOf(
            "Ibu memeluk anaknya dengan lembut.",
            "Dia adalah cucu laki-laki saya.",
            "Cucu perempuan sangat suka membaca buku.",
            "Nenek sangat menyayangi cucu laki-lakinya."
        )
    ),

    Exercise(
        id = "u56_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 感谢 大家 帮助 我。",
        targetPinyin = "Wǒ gǎnxiè dàjiā bāngzhù wǒ.",
        targetTranslation = "Saya berterima kasih atas bantuan semua orang.",
        correctAnswer = "Saya berterima kasih atas bantuan semua orang.",
        illustrationRes = 0,
        audioToSpeak = "我感谢大家帮助我。",
        options = listOf(
            "Saya berterima kasih atas bantuan semua orang.",
            "Terima kasih banyak kepadamu!",
            "Tolong maafkan saya.",
            "Ibu memeluk anaknya dengan lembut."
        )
    ),

    Exercise(
        id = "u56_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu memeluk anaknya dengan lembut.",
        targetHanzi = "妈妈 轻轻 抱 了 一下 孩子。",
        targetPinyin = "Māma qīngqīng bào le yíxià háizi.",
        wordChips = listOf("妈妈:Māma", "了:le", "孩子。:háizi.", "抱:bào", "轻轻:qīngqīng", "一下:yíxià"),
        correctAnswer = "妈妈,轻轻,抱,了,一下,孩子。",
        illustrationRes = 0,
        audioToSpeak = "妈妈轻轻抱了一下孩子。"
    ),

    Exercise(
        id = "u56_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berterima kasih atas bantuan semua orang.",
        targetHanzi = "我 感谢 大家 帮助 我。",
        targetPinyin = "Wǒ gǎnxiè dàjiā bāngzhù wǒ.",
        wordChips = listOf("大家:dàjiā", "感谢:gǎnxiè", "我:Wǒ", "帮助:bāngzhù", "我。:wǒ."),
        correctAnswer = "我,感谢,大家,帮助,我。",
        audioToSpeak = "我感谢大家帮助我。"
    )
)
