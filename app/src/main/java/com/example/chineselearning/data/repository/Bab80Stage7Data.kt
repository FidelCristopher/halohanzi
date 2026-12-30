package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage7Part1Exercises = listOf(
    Exercise(
        id = "u80_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你周末愉快！",
        targetPinyin = "Zhù nǐ zhōumò yúkuài!",
        targetTranslation = "Semoga akhir pekanmu menyenangkan!",
        dialogueSpeakerText = "今天太热，我受不了了。",
        dialogueSpeakerPinyin = "Jīntiān tàirè, wǒ shòubuliǎo le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("愉快！:yúkuài!", "你:nǐ", "周末:zhōumò", "祝:Zhù"),
        correctAnswer = "祝,你,周末,愉快！",
        audioToSpeak = "祝你周末愉快！"
    ),
    Exercise(
        id = "u80_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天太热，我受不了了。",
        targetPinyin = "Jīntiān tàirè, wǒ shòubuliǎo le.",
        targetTranslation = "Hari ini terlalu panas, saya tidak tahan lagi.",
        dialogueSpeakerText = "祝你周末愉快！",
        dialogueSpeakerPinyin = "Zhù nǐ zhōumò yúkuài!",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "受不了:shòubuliǎo", "太热，:tàirè,", "今天:Jīntiān", "了。:le."),
        correctAnswer = "今天,太热，,我,受不了,了。",
        audioToSpeak = "今天太热，我受不了了。"
    ),
    Exercise(
        id = "u80_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你周末愉快！",
        targetPinyin = "Zhù nǐ zhōumò yúkuài!",
        targetTranslation = "Semoga akhir pekanmu menyenangkan!",
        sentenceWithBlank = "____ 你 周末 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "愉快！:yúkuài!", "你:nǐ", "周末:zhōumò"),
        correctAnswer = "祝,愉快！",
        audioToSpeak = "祝你周末愉快！"
    ),
    Exercise(
        id = "u80_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天太热，我受不了了。",
        targetPinyin = "Jīntiān tàirè, wǒ shòubuliǎo le.",
        targetTranslation = "Hari ini terlalu panas, saya tidak tahan lagi.",
        sentenceWithBlank = "____ 太热， 我 受不了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了。:le.", "我:wǒ", "受不了:shòubuliǎo"),
        correctAnswer = "今天,了。",
        audioToSpeak = "今天太热，我受不了了。"
    ),
    Exercise(
        id = "u80_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愉快",
        targetPinyin = "yúkuài",
        targetTranslation = "Gembira / menyenangkan",
        correctAnswer = "Gembira / menyenangkan",
        audioToSpeak = "愉快",
        pictureOptions = listOf(
            PictureOption("u80_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s7_p1_opt1_1", "Gembira / menyenangkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u80_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u80_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        targetTranslation = "Tak tahan",
        correctAnswer = "Tak tahan",
        audioToSpeak = "受不了",
        pictureOptions = listOf(
            PictureOption("u80_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s7_p1_opt2_1", "Tak tahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u80_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u80_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s7_p1_m3_1", "愉快", "yúkuài", "Gembira / menyenangkan"),
            MatchPairItem("u80_s7_p1_m3_2", "受不了", "shòubuliǎo", "Tak tahan")
        )
    ),

    Exercise(
        id = "u80_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gembira / menyenangkan",
        sentenceWithBlank = "愉快 (________)",
        targetHanzi = "愉快",
        targetPinyin = "yúkuài",
        correctAnswer = "yukuai",
        keyboardKeys = listOf("y", "u", "k", "a", "i", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "愉快"
    ),

    Exercise(
        id = "u80_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak tahan",
        sentenceWithBlank = "受不了 (________)",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        correctAnswer = "shoubuliao",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "l", "i", "a", "e", "n", "g", "t"),
        audioToSpeak = "受不了"
    ),

    Exercise(
        id = "u80_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 周末 愉快！",
        targetPinyin = "Zhù nǐ zhōumò yúkuài!",
        targetTranslation = "Semoga akhir pekanmu menyenangkan!",
        correctAnswer = "Semoga akhir pekanmu menyenangkan!",
        audioToSpeak = "祝你周末愉快！",
        options = listOf(
            "Semoga akhir pekanmu menyenangkan!",
            "Kita harus mengurangi polusi udara.",
            "Kucing ada di bawah meja.",
            "Antara teman harus saling membantu."
        )
    ),

    Exercise(
        id = "u80_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 太热， 我 受不了 了。",
        targetPinyin = "Jīntiān tàirè, wǒ shòubuliǎo le.",
        targetTranslation = "Hari ini terlalu panas, saya tidak tahan lagi.",
        correctAnswer = "Hari ini terlalu panas, saya tidak tahan lagi.",
        illustrationRes = 0,
        audioToSpeak = "今天太热，我受不了了。",
        options = listOf(
            "Hari ini terlalu panas, saya tidak tahan lagi.",
            "Dia mengumpulkan banyak pengalaman dalam bekerja.",
            "Semoga akhir pekanmu menyenangkan!",
            "Kami menghabiskan satu hari yang menyenangkan."
        )
    ),

    Exercise(
        id = "u80_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga akhir pekanmu menyenangkan!",
        targetHanzi = "祝 你 周末 愉快！",
        targetPinyin = "Zhù nǐ zhōumò yúkuài!",
        wordChips = listOf("愉快！:yúkuài!", "你:nǐ", "周末:zhōumò", "祝:Zhù"),
        correctAnswer = "祝,你,周末,愉快！",
        illustrationRes = 0,
        audioToSpeak = "祝你周末愉快！"
    ),

    Exercise(
        id = "u80_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini terlalu panas, saya tidak tahan lagi.",
        targetHanzi = "今天 太热， 我 受不了 了。",
        targetPinyin = "Jīntiān tàirè, wǒ shòubuliǎo le.",
        wordChips = listOf("我:wǒ", "受不了:shòubuliǎo", "太热，:tàirè,", "今天:Jīntiān", "了。:le."),
        correctAnswer = "今天,太热，,我,受不了,了。",
        audioToSpeak = "今天太热，我受不了了。"
    )
)

val bab80Stage7Part2Exercises = listOf(
    Exercise(
        id = "u80_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        targetTranslation = "Tak tahan",
        correctAnswer = "Tak tahan",
        audioToSpeak = "受不了",
        pictureOptions = listOf(
            PictureOption("u80_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s7_p2_opt1_1", "Tak tahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u80_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u80_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愉快",
        targetPinyin = "yúkuài",
        targetTranslation = "Gembira / menyenangkan",
        correctAnswer = "Gembira / menyenangkan",
        audioToSpeak = "愉快",
        pictureOptions = listOf(
            PictureOption("u80_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u80_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s7_p2_q2_pc1_opt2", "Gembira / menyenangkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u80_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u80_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s7_p2_m2_1", "愉快", "yúkuài", "Gembira / menyenangkan"),
            MatchPairItem("u80_s7_p2_m2_2", "受不了", "shòubuliǎo", "Tak tahan")
        )
    ),

    Exercise(
        id = "u80_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tak tahan",
        sentenceWithBlank = "受不了 (________)",
        targetHanzi = "受不了",
        targetPinyin = "shòubuliǎo",
        correctAnswer = "shoubuliao",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "l", "i", "a", "e", "n", "g", "t"),
        audioToSpeak = "受不了"
    ),

    Exercise(
        id = "u80_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 度过了 愉快 的 一天。",
        targetPinyin = "Wǒmen dùguòle yúkuài de yìtiān.",
        targetTranslation = "Kami menghabiskan satu hari yang menyenangkan.",
        correctAnswer = "Kami menghabiskan satu hari yang menyenangkan.",
        audioToSpeak = "我们度过了愉快的一天。",
        options = listOf(
            "Kami menghabiskan satu hari yang menyenangkan.",
            "Kucing ada di bawah meja.",
            "Antara teman harus saling membantu.",
            "Suhu tahun ini lebih tinggi daripada tahun lalu."
        )
    ),

    Exercise(
        id = "u80_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "外面 太吵了， 真 让 人 受不了。",
        targetPinyin = "Wàimiàn tàichǎole, zhēn ràng rén shòubuliǎo.",
        targetTranslation = "Di luar terlalu berisik, benar-benar membuat orang tidak tahan.",
        correctAnswer = "Di luar terlalu berisik, benar-benar membuat orang tidak tahan.",
        illustrationRes = 0,
        audioToSpeak = "外面太吵了，真让人受不了。",
        options = listOf(
            "Di luar terlalu berisik, benar-benar membuat orang tidak tahan.",
            "Semoga akhir pekanmu menyenangkan!",
            "Hari ini terlalu panas, saya tidak tahan lagi.",
            "Kami menghabiskan satu hari yang menyenangkan."
        )
    ),

    Exercise(
        id = "u80_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menghabiskan satu hari yang menyenangkan.",
        targetHanzi = "我们 度过了 愉快 的 一天。",
        targetPinyin = "Wǒmen dùguòle yúkuài de yìtiān.",
        wordChips = listOf("愉快:yúkuài", "的:de", "度过了:dùguòle", "一天。:yìtiān.", "我们:Wǒmen"),
        correctAnswer = "我们,度过了,愉快,的,一天。",
        illustrationRes = 0,
        audioToSpeak = "我们度过了愉快的一天。"
    ),

    Exercise(
        id = "u80_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar terlalu berisik, benar-benar membuat orang tidak tahan.",
        targetHanzi = "外面 太吵了， 真 让 人 受不了。",
        targetPinyin = "Wàimiàn tàichǎole, zhēn ràng rén shòubuliǎo.",
        wordChips = listOf("太吵了，:tàichǎole,", "真:zhēn", "受不了。:shòubuliǎo.", "让:ràng", "人:rén", "外面:Wàimiàn"),
        correctAnswer = "外面,太吵了，,真,让,人,受不了。",
        audioToSpeak = "外面太吵了，真让人受不了。"
    )
)
