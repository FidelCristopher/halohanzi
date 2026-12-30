package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage7Part1Exercises = listOf(
    Exercise(
        id = "u156_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起划船。",
        targetPinyin = "Wǒmen yìqǐ huá chuán.",
        targetTranslation = "Kami mendayung perahu bersama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "船。:chuán.", "划:huá", "一起:yìqǐ"),
        correctAnswer = "我们,一起,划,船。",
        audioToSpeak = "我们一起划船。"
    ),
    Exercise(
        id = "u156_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他跑得如风。",
        targetPinyin = "Tā pǎo de rú fēng.",
        targetTranslation = "Dia berlari seperti angin.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("如:rú", "得:de", "风。:fēng.", "他:Tā", "跑:pǎo"),
        correctAnswer = "他,跑,得,如,风。",
        audioToSpeak = "他跑得如风。"
    ),
    Exercise(
        id = "u156_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起划船。",
        targetPinyin = "Wǒmen yìqǐ huá chuán.",
        targetTranslation = "Kami mendayung perahu bersama.",
        sentenceWithBlank = "____ 一起 划 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "船。:chuán.", "划:huá", "一起:yìqǐ"),
        correctAnswer = "我们,船。",
        audioToSpeak = "我们一起划船。"
    ),
    Exercise(
        id = "u156_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他跑得如风。",
        targetPinyin = "Tā pǎo de rú fēng.",
        targetTranslation = "Dia berlari seperti angin.",
        sentenceWithBlank = "____ 跑 得 如 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "风。:fēng.", "如:rú", "得:de"),
        correctAnswer = "他,风。",
        audioToSpeak = "他跑得如风。"
    ),
    Exercise(
        id = "u156_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如",
        targetPinyin = "rú",
        targetTranslation = "Seperti / jika",
        correctAnswer = "Seperti / jika",
        audioToSpeak = "如",
        pictureOptions = listOf(
            PictureOption("u156_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u156_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s7_p1_opt1_1", "Seperti / jika", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u156_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u156_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划",
        targetPinyin = "huá",
        targetTranslation = "Mendayung",
        correctAnswer = "Mendayung",
        audioToSpeak = "划",
        pictureOptions = listOf(
            PictureOption("u156_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u156_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s7_p1_opt2_1", "Mendayung", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u156_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s7_p1_m3_1", "如", "rú", "Seperti / jika"),
            MatchPairItem("u156_s7_p1_m3_2", "划", "huá", "Mendayung")
        )
    ),

    Exercise(
        id = "u156_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seperti / jika",
        sentenceWithBlank = "如 (________)",
        targetHanzi = "如",
        targetPinyin = "rú",
        correctAnswer = "ru",
        keyboardKeys = listOf("r", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "如"
    ),

    Exercise(
        id = "u156_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendayung",
        sentenceWithBlank = "划 (________)",
        targetHanzi = "划",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "划"
    ),

    Exercise(
        id = "u156_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 划 船。",
        targetPinyin = "Wǒmen yìqǐ huá chuán.",
        targetTranslation = "Kami mendayung perahu bersama.",
        correctAnswer = "Kami mendayung perahu bersama.",
        audioToSpeak = "我们一起划船。",
        options = listOf(
            "Kami mendayung perahu bersama.",
            "Gaji di industri ini sedang meningkat.",
            "Wartawan mewawancarainya.",
            "Saya memohon bantuanmu."
        )
    ),

    Exercise(
        id = "u156_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 跑 得 如 风。",
        targetPinyin = "Tā pǎo de rú fēng.",
        targetTranslation = "Dia berlari seperti angin.",
        correctAnswer = "Dia berlari seperti angin.",
        illustrationRes = 0,
        audioToSpeak = "他跑得如风。",
        options = listOf(
            "Dia berlari seperti angin.",
            "Kita bisa mencoba metode yang baru.",
            "Kami mendayung perahu bersama.",
            "Jika ada pertanyaan silakan tanya saya."
        )
    ),

    Exercise(
        id = "u156_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mendayung perahu bersama.",
        targetHanzi = "我们 一起 划 船。",
        targetPinyin = "Wǒmen yìqǐ huá chuán.",
        wordChips = listOf("我们:Wǒmen", "船。:chuán.", "划:huá", "一起:yìqǐ"),
        correctAnswer = "我们,一起,划,船。",
        illustrationRes = 0,
        audioToSpeak = "我们一起划船。"
    ),

    Exercise(
        id = "u156_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia berlari seperti angin.",
        targetHanzi = "他 跑 得 如 风。",
        targetPinyin = "Tā pǎo de rú fēng.",
        wordChips = listOf("如:rú", "得:de", "风。:fēng.", "他:Tā", "跑:pǎo"),
        correctAnswer = "他,跑,得,如,风。",
        audioToSpeak = "他跑得如风。"
    )
)

val bab156Stage7Part2Exercises = listOf(
    Exercise(
        id = "u156_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划",
        targetPinyin = "huá",
        targetTranslation = "Mendayung",
        correctAnswer = "Mendayung",
        audioToSpeak = "划",
        pictureOptions = listOf(
            PictureOption("u156_s7_p2_opt1_1", "Mendayung", "", R.drawable.art_edu_school, true),
            PictureOption("u156_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u156_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u156_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如",
        targetPinyin = "rú",
        targetTranslation = "Seperti / jika",
        correctAnswer = "Seperti / jika",
        audioToSpeak = "如",
        pictureOptions = listOf(
            PictureOption("u156_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s7_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s7_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u156_s7_p2_q2_pc1_opt3", "Seperti / jika", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u156_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s7_p2_m2_1", "如", "rú", "Seperti / jika"),
            MatchPairItem("u156_s7_p2_m2_2", "划", "huá", "Mendayung")
        )
    ),

    Exercise(
        id = "u156_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendayung",
        sentenceWithBlank = "划 (________)",
        targetHanzi = "划",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "划"
    ),

    Exercise(
        id = "u156_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如 有 问题 请 问 我。",
        targetPinyin = "Rú yǒu wèntí qǐng wèn wǒ.",
        targetTranslation = "Jika ada pertanyaan silakan tanya saya.",
        correctAnswer = "Jika ada pertanyaan silakan tanya saya.",
        audioToSpeak = "如有问题请问我。",
        options = listOf(
            "Jika ada pertanyaan silakan tanya saya.",
            "Wartawan mewawancarainya.",
            "Saya memohon bantuanmu.",
            "Perusahaan sedang mempromosikan acara baru."
        )
    ),

    Exercise(
        id = "u156_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 去 公园 划 船。",
        targetPinyin = "Zhōumò wǒmen qù gōngyuán huá chuán.",
        targetTranslation = "Akhir pekan kami pergi ke taman mendayung perahu.",
        correctAnswer = "Akhir pekan kami pergi ke taman mendayung perahu.",
        illustrationRes = 0,
        audioToSpeak = "周末我们去公园划船。",
        options = listOf(
            "Akhir pekan kami pergi ke taman mendayung perahu.",
            "Kami mendayung perahu bersama.",
            "Dia berlari seperti angin.",
            "Jika ada pertanyaan silakan tanya saya."
        )
    ),

    Exercise(
        id = "u156_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ada pertanyaan silakan tanya saya.",
        targetHanzi = "如 有 问题 请 问 我。",
        targetPinyin = "Rú yǒu wèntí qǐng wèn wǒ.",
        wordChips = listOf("问:wèn", "我。:wǒ.", "问题:wèntí", "如:Rú", "有:yǒu", "请:qǐng"),
        correctAnswer = "如,有,问题,请,问,我。",
        illustrationRes = 0,
        audioToSpeak = "如有问题请问我。"
    ),

    Exercise(
        id = "u156_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami pergi ke taman mendayung perahu.",
        targetHanzi = "周末 我们 去 公园 划 船。",
        targetPinyin = "Zhōumò wǒmen qù gōngyuán huá chuán.",
        wordChips = listOf("周末:Zhōumò", "公园:gōngyuán", "船。:chuán.", "去:qù", "划:huá", "我们:wǒmen"),
        correctAnswer = "周末,我们,去,公园,划,船。",
        audioToSpeak = "周末我们去公园划船。"
    )
)
