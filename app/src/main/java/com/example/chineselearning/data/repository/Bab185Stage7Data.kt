package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage7Part1Exercises = listOf(
    Exercise(
        id = "u185_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很想姥姥。",
        targetPinyin = "Wǒ hěn xiǎng lǎolao.",
        targetTranslation = "Saya sangat rindu nenek.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "想:xiǎng", "姥姥。:lǎolao.", "很:hěn"),
        correctAnswer = "我,很,想,姥姥。",
        audioToSpeak = "我很想姥姥。"
    ),
    Exercise(
        id = "u185_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我去看姥姥。",
        targetPinyin = "Zhōumò wǒ qù kàn lǎolao.",
        targetTranslation = "Akhir pekan saya pergi mengunjungi nenek.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "周末:Zhōumò", "看:kàn", "姥姥。:lǎolao.", "我:wǒ"),
        correctAnswer = "周末,我,去,看,姥姥。",
        audioToSpeak = "周末我去看姥姥。"
    ),
    Exercise(
        id = "u185_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很想姥姥。",
        targetPinyin = "Wǒ hěn xiǎng lǎolao.",
        targetTranslation = "Saya sangat rindu nenek.",
        sentenceWithBlank = "____ 很 想 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "姥姥。:lǎolao.", "想:xiǎng", "很:hěn"),
        correctAnswer = "我,姥姥。",
        audioToSpeak = "我很想姥姥。"
    ),
    Exercise(
        id = "u185_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我去看姥姥。",
        targetPinyin = "Zhōumò wǒ qù kàn lǎolao.",
        targetTranslation = "Akhir pekan saya pergi mengunjungi nenek.",
        sentenceWithBlank = "____ 我 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "姥姥。:lǎolao.", "去:qù", "看:kàn"),
        correctAnswer = "周末,姥姥。",
        audioToSpeak = "周末我去看姥姥。"
    ),
    Exercise(
        id = "u185_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥姥",
        targetPinyin = "lǎolao",
        targetTranslation = "nenek (dari pihak ibu)",
        correctAnswer = "nenek (dari pihak ibu)",
        audioToSpeak = "姥姥",
        pictureOptions = listOf(
            PictureOption("u185_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s7_p1_opt1_1", "nenek (dari pihak ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u185_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        targetTranslation = "begitu, sekali (terjadi)",
        correctAnswer = "begitu, sekali (terjadi)",
        audioToSpeak = "一旦",
        pictureOptions = listOf(
            PictureOption("u185_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s7_p1_opt2_1", "begitu, sekali (terjadi)", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u185_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s7_p1_m3_1", "姥姥", "lǎolao", "nenek (dari pihak ibu)"),
            MatchPairItem("u185_s7_p1_m3_2", "一旦", "yídàn", "begitu, sekali (terjadi)")
        )
    ),

    Exercise(
        id = "u185_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek (dari pihak ibu)",
        sentenceWithBlank = "姥姥 (________)",
        targetHanzi = "姥姥",
        targetPinyin = "lǎolao",
        correctAnswer = "laolao",
        keyboardKeys = listOf("l", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "姥姥"
    ),

    Exercise(
        id = "u185_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begitu, sekali (terjadi)",
        sentenceWithBlank = "一旦 (________)",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        correctAnswer = "yidan",
        keyboardKeys = listOf("y", "i", "d", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "一旦"
    ),

    Exercise(
        id = "u185_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 想 姥姥。",
        targetPinyin = "Wǒ hěn xiǎng lǎolao.",
        targetTranslation = "Saya sangat rindu nenek.",
        correctAnswer = "Saya sangat rindu nenek.",
        audioToSpeak = "我很想姥姥。",
        options = listOf(
            "Saya sangat rindu nenek.",
            "Setiap kota memiliki ciri khasnya sendiri.",
            "Saya suka tokoh ini.",
            "Semua orang bersama-sama ikut bekerja bakti."
        )
    ),

    Exercise(
        id = "u185_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 去 看 姥姥。",
        targetPinyin = "Zhōumò wǒ qù kàn lǎolao.",
        targetTranslation = "Akhir pekan saya pergi mengunjungi nenek.",
        correctAnswer = "Akhir pekan saya pergi mengunjungi nenek.",
        illustrationRes = 0,
        audioToSpeak = "周末我去看姥姥。",
        options = listOf(
            "Akhir pekan saya pergi mengunjungi nenek.",
            "Ia adalah satu-satunya kakak perempuan saya.",
            "Saya sangat rindu nenek.",
            "Begitu hujan turun, jalan akan menjadi sangat licin."
        )
    ),

    Exercise(
        id = "u185_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat rindu nenek.",
        targetHanzi = "我 很 想 姥姥。",
        targetPinyin = "Wǒ hěn xiǎng lǎolao.",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "姥姥。:lǎolao.", "很:hěn"),
        correctAnswer = "我,很,想,姥姥。",
        illustrationRes = 0,
        audioToSpeak = "我很想姥姥。"
    ),

    Exercise(
        id = "u185_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya pergi mengunjungi nenek.",
        targetHanzi = "周末 我 去 看 姥姥。",
        targetPinyin = "Zhōumò wǒ qù kàn lǎolao.",
        wordChips = listOf("去:qù", "周末:Zhōumò", "看:kàn", "姥姥。:lǎolao.", "我:wǒ"),
        correctAnswer = "周末,我,去,看,姥姥。",
        audioToSpeak = "周末我去看姥姥。"
    )
)

val bab185Stage7Part2Exercises = listOf(
    Exercise(
        id = "u185_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        targetTranslation = "begitu, sekali (terjadi)",
        correctAnswer = "begitu, sekali (terjadi)",
        audioToSpeak = "一旦",
        pictureOptions = listOf(
            PictureOption("u185_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u185_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s7_p2_opt1_1", "begitu, sekali (terjadi)", "", R.drawable.art_cal_today, true),
            PictureOption("u185_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥姥",
        targetPinyin = "lǎolao",
        targetTranslation = "nenek (dari pihak ibu)",
        correctAnswer = "nenek (dari pihak ibu)",
        audioToSpeak = "姥姥",
        pictureOptions = listOf(
            PictureOption("u185_s7_p2_q2_pc1_opt3", "nenek (dari pihak ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u185_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u185_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u185_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s7_p2_m2_1", "姥姥", "lǎolao", "nenek (dari pihak ibu)"),
            MatchPairItem("u185_s7_p2_m2_2", "一旦", "yídàn", "begitu, sekali (terjadi)")
        )
    ),

    Exercise(
        id = "u185_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begitu, sekali (terjadi)",
        sentenceWithBlank = "一旦 (________)",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        correctAnswer = "yidan",
        keyboardKeys = listOf("y", "i", "d", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "一旦"
    ),

    Exercise(
        id = "u185_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一旦 下雨 路 就 会 很滑。",
        targetPinyin = "Yídàn xiàyǔ lù jiù huì hěnhuá.",
        targetTranslation = "Begitu hujan turun, jalan akan menjadi sangat licin.",
        correctAnswer = "Begitu hujan turun, jalan akan menjadi sangat licin.",
        audioToSpeak = "一旦下雨路就会很滑。",
        options = listOf(
            "Begitu hujan turun, jalan akan menjadi sangat licin.",
            "Saya suka tokoh ini.",
            "Semua orang bersama-sama ikut bekerja bakti.",
            "Berbagai bidang profesi membutuhkan orang yang giat."
        )
    ),

    Exercise(
        id = "u185_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姥姥 做 的 饭 非常 好吃。",
        targetPinyin = "Lǎolao zuò de fàn fēicháng hǎochī.",
        targetTranslation = "Masakan yang dibuat nenek sangat lezat.",
        correctAnswer = "Masakan yang dibuat nenek sangat lezat.",
        illustrationRes = 0,
        audioToSpeak = "姥姥做的饭非常好吃。",
        options = listOf(
            "Masakan yang dibuat nenek sangat lezat.",
            "Saya sangat rindu nenek.",
            "Akhir pekan saya pergi mengunjungi nenek.",
            "Begitu hujan turun, jalan akan menjadi sangat licin."
        )
    ),

    Exercise(
        id = "u185_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Begitu hujan turun, jalan akan menjadi sangat licin.",
        targetHanzi = "一旦 下雨 路 就 会 很滑。",
        targetPinyin = "Yídàn xiàyǔ lù jiù huì hěnhuá.",
        wordChips = listOf("一旦:Yídàn", "会:huì", "下雨:xiàyǔ", "就:jiù", "很滑。:hěnhuá.", "路:lù"),
        correctAnswer = "一旦,下雨,路,就,会,很滑。",
        illustrationRes = 0,
        audioToSpeak = "一旦下雨路就会很滑。"
    ),

    Exercise(
        id = "u185_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan yang dibuat nenek sangat lezat.",
        targetHanzi = "姥姥 做 的 饭 非常 好吃。",
        targetPinyin = "Lǎolao zuò de fàn fēicháng hǎochī.",
        wordChips = listOf("的:de", "饭:fàn", "姥姥:Lǎolao", "非常:fēicháng", "做:zuò", "好吃。:hǎochī."),
        correctAnswer = "姥姥,做,的,饭,非常,好吃。",
        audioToSpeak = "姥姥做的饭非常好吃。"
    )
)
