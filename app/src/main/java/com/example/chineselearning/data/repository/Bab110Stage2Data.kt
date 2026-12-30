package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage2Part1Exercises = listOf(
    Exercise(
        id = "u110_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你陪伴我。",
        targetPinyin = "Xièxie nǐ péibàn wǒ.",
        targetTranslation = "Terima kasih sudah menemaniku.",
        dialogueSpeakerText = "不客气！",
        dialogueSpeakerPinyin = "Bú kèqì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("谢谢:Xièxie", "陪伴:péibàn", "你:nǐ", "我。:wǒ."),
        correctAnswer = "谢谢,你,陪伴,我。",
        audioToSpeak = "谢谢你陪伴我。"
    ),
    Exercise(
        id = "u110_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们关系很密切。",
        targetPinyin = "Tāmen guānxi hěn mìqiè.",
        targetTranslation = "Hubungan mereka sangat erat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("密切。:mìqiè.", "他们:Tāmen", "关系:guānxi", "很:hěn"),
        correctAnswer = "他们,关系,很,密切。",
        audioToSpeak = "他们关系很密切。"
    ),
    Exercise(
        id = "u110_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你陪伴我。",
        targetPinyin = "Xièxie nǐ péibàn wǒ.",
        targetTranslation = "Terima kasih sudah menemaniku.",
        sentenceWithBlank = "____ 你 陪伴 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "我。:wǒ.", "陪伴:péibàn", "你:nǐ"),
        correctAnswer = "谢谢,我。",
        audioToSpeak = "谢谢你陪伴我。"
    ),
    Exercise(
        id = "u110_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们关系很密切。",
        targetPinyin = "Tāmen guānxi hěn mìqiè.",
        targetTranslation = "Hubungan mereka sangat erat.",
        sentenceWithBlank = "____ 关系 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "密切。:mìqiè.", "关系:guānxi", "很:hěn"),
        correctAnswer = "他们,密切。",
        audioToSpeak = "他们关系很密切。"
    ),
    Exercise(
        id = "u110_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪伴",
        targetPinyin = "péibàn",
        targetTranslation = "Menemani",
        correctAnswer = "Menemani",
        audioToSpeak = "陪伴",
        pictureOptions = listOf(
            PictureOption("u110_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u110_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s2_p1_opt1_1", "Menemani", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u110_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        targetTranslation = "Erat / akrab",
        correctAnswer = "Erat / akrab",
        audioToSpeak = "密切",
        pictureOptions = listOf(
            PictureOption("u110_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s2_p1_opt2_1", "Erat / akrab", "", R.drawable.art_rel_couple, true),
            PictureOption("u110_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u110_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对象",
        targetPinyin = "duìxiàng",
        targetTranslation = "Pasangan / sasaran",
        correctAnswer = "Pasangan / sasaran",
        audioToSpeak = "对象",
        pictureOptions = listOf(
            PictureOption("u110_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s2_p1_q3_pc1_opt3", "Pasangan / sasaran", "", R.drawable.art_target_goal, true),
            PictureOption("u110_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u110_s2_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u110_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p1_m3_1", "陪伴", "péibàn", "Menemani"),
            MatchPairItem("u110_s2_p1_m3_2", "密切", "mìqiè", "Erat / akrab"),
            MatchPairItem("u110_s2_p1_m3_3", "对象", "duìxiàng", "Pasangan / sasaran")
        )
    ),

    Exercise(
        id = "u110_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menemani",
        sentenceWithBlank = "陪伴 (________)",
        targetHanzi = "陪伴",
        targetPinyin = "péibàn",
        correctAnswer = "peiban",
        keyboardKeys = listOf("p", "e", "i", "b", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "陪伴"
    ),

    Exercise(
        id = "u110_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Erat / akrab",
        sentenceWithBlank = "密切 (________)",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        correctAnswer = "miqie",
        keyboardKeys = listOf("m", "i", "q", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "密切"
    ),

    Exercise(
        id = "u110_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 陪伴 我。",
        targetPinyin = "Xièxie nǐ péibàn wǒ.",
        targetTranslation = "Terima kasih sudah menemaniku.",
        correctAnswer = "Terima kasih sudah menemaniku.",
        audioToSpeak = "谢谢你陪伴我。",
        options = listOf(
            "Terima kasih sudah menemaniku.",
            "Kakak baru-baru ini menemukan pasangan baru.",
            "Akhir pekan aku menemani orang tua di rumah.",
            "Kita mengandalkan usaha sendiri."
        )
    ),

    Exercise(
        id = "u110_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 关系 很 密切。",
        targetPinyin = "Tāmen guānxi hěn mìqiè.",
        targetTranslation = "Hubungan mereka sangat erat.",
        correctAnswer = "Hubungan mereka sangat erat.",
        illustrationRes = 0,
        audioToSpeak = "他们关系很密切。",
        options = listOf(
            "Hubungan mereka sangat erat.",
            "Aku memapah kakek berjalan.",
            "Rumahku dekat dengan sekolah, sangat praktis.",
            "Dia memapah nenek naik tangga pelan-pelan."
        )
    ),

    Exercise(
        id = "u110_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih sudah menemaniku.",
        targetHanzi = "谢谢 你 陪伴 我。",
        targetPinyin = "Xièxie nǐ péibàn wǒ.",
        wordChips = listOf("谢谢:Xièxie", "陪伴:péibàn", "你:nǐ", "我。:wǒ."),
        correctAnswer = "谢谢,你,陪伴,我。",
        illustrationRes = 0,
        audioToSpeak = "谢谢你陪伴我。"
    ),

    Exercise(
        id = "u110_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hubungan mereka sangat erat.",
        targetHanzi = "他们 关系 很 密切。",
        targetPinyin = "Tāmen guānxi hěn mìqiè.",
        wordChips = listOf("密切。:mìqiè.", "他们:Tāmen", "关系:guānxi", "很:hěn"),
        correctAnswer = "他们,关系,很,密切。",
        audioToSpeak = "他们关系很密切。"
    )
)

val bab110Stage2Part2Exercises = listOf(
    Exercise(
        id = "u110_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        targetTranslation = "Erat / akrab",
        correctAnswer = "Erat / akrab",
        audioToSpeak = "密切",
        pictureOptions = listOf(
            PictureOption("u110_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u110_s2_p2_opt1_1", "Erat / akrab", "", R.drawable.art_rel_couple, true),
            PictureOption("u110_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u110_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对象",
        targetPinyin = "duìxiàng",
        targetTranslation = "Pasangan / sasaran",
        correctAnswer = "Pasangan / sasaran",
        audioToSpeak = "对象",
        pictureOptions = listOf(
            PictureOption("u110_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u110_s2_p2_opt2_1", "Pasangan / sasaran", "", R.drawable.art_target_goal, true),
            PictureOption("u110_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u110_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪伴",
        targetPinyin = "péibàn",
        targetTranslation = "Menemani",
        correctAnswer = "Menemani",
        audioToSpeak = "陪伴",
        pictureOptions = listOf(
            PictureOption("u110_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s2_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u110_s2_p2_q3_pc1_opt3", "Menemani", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u110_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s2_p2_m3_1", "陪伴", "péibàn", "Menemani"),
            MatchPairItem("u110_s2_p2_m3_2", "密切", "mìqiè", "Erat / akrab"),
            MatchPairItem("u110_s2_p2_m3_3", "对象", "duìxiàng", "Pasangan / sasaran")
        )
    ),

    Exercise(
        id = "u110_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Erat / akrab",
        sentenceWithBlank = "密切 (________)",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        correctAnswer = "miqie",
        keyboardKeys = listOf("m", "i", "q", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "密切"
    ),

    Exercise(
        id = "u110_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasangan / sasaran",
        sentenceWithBlank = "对象 (________)",
        targetHanzi = "对象",
        targetPinyin = "duìxiàng",
        correctAnswer = "duixiang",
        keyboardKeys = listOf("d", "u", "i", "x", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "对象"
    ),

    Exercise(
        id = "u110_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 最近 找到 了 新 对象。",
        targetPinyin = "Gēge zuìjìn zhǎodào le xīn duìxiàng.",
        targetTranslation = "Kakak baru-baru ini menemukan pasangan baru.",
        correctAnswer = "Kakak baru-baru ini menemukan pasangan baru.",
        audioToSpeak = "哥哥最近找到了新对象。",
        options = listOf(
            "Kakak baru-baru ini menemukan pasangan baru.",
            "Akhir pekan aku menemani orang tua di rumah.",
            "Kita mengandalkan usaha sendiri.",
            "Aku memapah kakek berjalan."
        )
    ),

    Exercise(
        id = "u110_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 在 家 陪伴 父母。",
        targetPinyin = "Zhōumò wǒ zài jiā péibàn fùmǔ.",
        targetTranslation = "Akhir pekan aku menemani orang tua di rumah.",
        correctAnswer = "Akhir pekan aku menemani orang tua di rumah.",
        illustrationRes = 0,
        audioToSpeak = "周末我在家陪伴父母。",
        options = listOf(
            "Akhir pekan aku menemani orang tua di rumah.",
            "Rumahku dekat dengan sekolah, sangat praktis.",
            "Dia memapah nenek naik tangga pelan-pelan.",
            "Selamat datang semuanya untuk berkunjung."
        )
    ),

    Exercise(
        id = "u110_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak baru-baru ini menemukan pasangan baru.",
        targetHanzi = "哥哥 最近 找到 了 新 对象。",
        targetPinyin = "Gēge zuìjìn zhǎodào le xīn duìxiàng.",
        wordChips = listOf("了:le", "新:xīn", "找到:zhǎodào", "最近:zuìjìn", "哥哥:Gēge", "对象。:duìxiàng."),
        correctAnswer = "哥哥,最近,找到,了,新,对象。",
        illustrationRes = 0,
        audioToSpeak = "哥哥最近找到了新对象。"
    ),

    Exercise(
        id = "u110_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan aku menemani orang tua di rumah.",
        targetHanzi = "周末 我 在 家 陪伴 父母。",
        targetPinyin = "Zhōumò wǒ zài jiā péibàn fùmǔ.",
        wordChips = listOf("陪伴:péibàn", "周末:Zhōumò", "父母。:fùmǔ.", "我:wǒ", "家:jiā", "在:zài"),
        correctAnswer = "周末,我,在,家,陪伴,父母。",
        audioToSpeak = "周末我在家陪伴父母。"
    )
)
