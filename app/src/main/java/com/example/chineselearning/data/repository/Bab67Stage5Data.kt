package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage5Part1Exercises = listOf(
    Exercise(
        id = "u67_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我非常支持你。",
        targetPinyin = "Wǒ fēicháng zhīchí nǐ.",
        targetTranslation = "Saya sangat mendukungmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "非常:fēicháng", "支持:zhīchí"),
        correctAnswer = "我,非常,支持,你。",
        audioToSpeak = "我非常支持你。"
    ),
    Exercise(
        id = "u67_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们有共同目标。",
        targetPinyin = "Wǒmen yǒu gòngtóng mùbiāo.",
        targetTranslation = "Kami memiliki tujuan bersama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("共同:gòngtóng", "有:yǒu", "目标。:mùbiāo.", "我们:Wǒmen"),
        correctAnswer = "我们,有,共同,目标。",
        audioToSpeak = "我们有共同目标。"
    ),
    Exercise(
        id = "u67_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我非常支持你。",
        targetPinyin = "Wǒ fēicháng zhīchí nǐ.",
        targetTranslation = "Saya sangat mendukungmu.",
        sentenceWithBlank = "____ 非常 支持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "非常:fēicháng", "支持:zhīchí"),
        correctAnswer = "我,你。",
        audioToSpeak = "我非常支持你。"
    ),
    Exercise(
        id = "u67_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们有共同目标。",
        targetPinyin = "Wǒmen yǒu gòngtóng mùbiāo.",
        targetTranslation = "Kami memiliki tujuan bersama.",
        sentenceWithBlank = "____ 有 共同 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "目标。:mùbiāo.", "共同:gòngtóng", "有:yǒu"),
        correctAnswer = "我们,目标。",
        audioToSpeak = "我们有共同目标。"
    ),
    Exercise(
        id = "u67_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共同",
        targetPinyin = "gòngtóng",
        targetTranslation = "Bersama / umum",
        correctAnswer = "Bersama / umum",
        audioToSpeak = "共同",
        pictureOptions = listOf(
            PictureOption("u67_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u67_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s5_p1_opt1_1", "Bersama / umum", "", R.drawable.art_two_friends, true),
            PictureOption("u67_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u67_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        targetTranslation = "Memperkuat",
        correctAnswer = "Memperkuat",
        audioToSpeak = "加强",
        pictureOptions = listOf(
            PictureOption("u67_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u67_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u67_s5_p1_opt2_1", "Memperkuat", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u67_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支持",
        targetPinyin = "zhīchí",
        targetTranslation = "Mendukung",
        correctAnswer = "Mendukung",
        audioToSpeak = "支持",
        pictureOptions = listOf(
            PictureOption("u67_s5_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u67_s5_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s5_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u67_s5_p1_q3_pc1_opt1", "Mendukung", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u67_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p1_m3_1", "共同", "gòngtóng", "Bersama / umum"),
            MatchPairItem("u67_s5_p1_m3_2", "加强", "jiāqiáng", "Memperkuat"),
            MatchPairItem("u67_s5_p1_m3_3", "支持", "zhīchí", "Mendukung")
        )
    ),

    Exercise(
        id = "u67_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersama / umum",
        sentenceWithBlank = "共同 (________)",
        targetHanzi = "共同",
        targetPinyin = "gòngtóng",
        correctAnswer = "gongtong",
        keyboardKeys = listOf("g", "o", "n", "t", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "共同"
    ),

    Exercise(
        id = "u67_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperkuat",
        sentenceWithBlank = "加强 (________)",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        correctAnswer = "jiaqiang",
        keyboardKeys = listOf("j", "i", "a", "q", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "加强"
    ),

    Exercise(
        id = "u67_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 支持 你。",
        targetPinyin = "Wǒ fēicháng zhīchí nǐ.",
        targetTranslation = "Saya sangat mendukungmu.",
        correctAnswer = "Saya sangat mendukungmu.",
        audioToSpeak = "我非常支持你。",
        options = listOf(
            "Saya sangat mendukungmu.",
            "Printer kantor kehabisan kertas.",
            "Malam ini saya harus lembur.",
            "Besok menyerahkan laporan."
        )
    ),

    Exercise(
        id = "u67_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 有 共同 目标。",
        targetPinyin = "Wǒmen yǒu gòngtóng mùbiāo.",
        targetTranslation = "Kami memiliki tujuan bersama.",
        correctAnswer = "Kami memiliki tujuan bersama.",
        illustrationRes = 0,
        audioToSpeak = "我们有共同目标。",
        options = listOf(
            "Kami memiliki tujuan bersama.",
            "Kita perlu memperkuat kerja sama tim.",
            "Terima kasih atas dukungan kalian semua kepada saya.",
            "Tolong beritahu semua orang."
        )
    ),

    Exercise(
        id = "u67_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat mendukungmu.",
        targetHanzi = "我 非常 支持 你。",
        targetPinyin = "Wǒ fēicháng zhīchí nǐ.",
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "非常:fēicháng", "支持:zhīchí"),
        correctAnswer = "我,非常,支持,你。",
        illustrationRes = 0,
        audioToSpeak = "我非常支持你。"
    ),

    Exercise(
        id = "u67_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami memiliki tujuan bersama.",
        targetHanzi = "我们 有 共同 目标。",
        targetPinyin = "Wǒmen yǒu gòngtóng mùbiāo.",
        wordChips = listOf("共同:gòngtóng", "有:yǒu", "目标。:mùbiāo.", "我们:Wǒmen"),
        correctAnswer = "我们,有,共同,目标。",
        audioToSpeak = "我们有共同目标。"
    )
)

val bab67Stage5Part2Exercises = listOf(
    Exercise(
        id = "u67_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        targetTranslation = "Memperkuat",
        correctAnswer = "Memperkuat",
        audioToSpeak = "加强",
        pictureOptions = listOf(
            PictureOption("u67_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u67_s5_p2_opt1_1", "Memperkuat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u67_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u67_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u67_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支持",
        targetPinyin = "zhīchí",
        targetTranslation = "Mendukung",
        correctAnswer = "Mendukung",
        audioToSpeak = "支持",
        pictureOptions = listOf(
            PictureOption("u67_s5_p2_opt2_1", "Mendukung", "", R.drawable.art_tour_passport, true),
            PictureOption("u67_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u67_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u67_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共同",
        targetPinyin = "gòngtóng",
        targetTranslation = "Bersama / umum",
        correctAnswer = "Bersama / umum",
        audioToSpeak = "共同",
        pictureOptions = listOf(
            PictureOption("u67_s5_p2_q3_pc1_opt4", "Bersama / umum", "", R.drawable.art_two_friends, true),
            PictureOption("u67_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u67_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u67_s5_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u67_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s5_p2_m3_1", "共同", "gòngtóng", "Bersama / umum"),
            MatchPairItem("u67_s5_p2_m3_2", "加强", "jiāqiáng", "Memperkuat"),
            MatchPairItem("u67_s5_p2_m3_3", "支持", "zhīchí", "Mendukung")
        )
    ),

    Exercise(
        id = "u67_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperkuat",
        sentenceWithBlank = "加强 (________)",
        targetHanzi = "加强",
        targetPinyin = "jiāqiáng",
        correctAnswer = "jiaqiang",
        keyboardKeys = listOf("j", "i", "a", "q", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "加强"
    ),

    Exercise(
        id = "u67_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendukung",
        sentenceWithBlank = "支持 (________)",
        targetHanzi = "支持",
        targetPinyin = "zhīchí",
        correctAnswer = "zhichi",
        keyboardKeys = listOf("z", "h", "i", "c", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "支持"
    ),

    Exercise(
        id = "u67_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 需要 加强 团队 合作。",
        targetPinyin = "Wǒmen xūyào jiāqiáng tuánduì hézuò.",
        targetTranslation = "Kita perlu memperkuat kerja sama tim.",
        correctAnswer = "Kita perlu memperkuat kerja sama tim.",
        audioToSpeak = "我们需要加强团队合作。",
        options = listOf(
            "Kita perlu memperkuat kerja sama tim.",
            "Malam ini saya harus lembur.",
            "Besok menyerahkan laporan.",
            "Tugas ini sangat penting, tolong kerjakan serius."
        )
    ),

    Exercise(
        id = "u67_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 大家 对 我的 支持。",
        targetPinyin = "Xièxie dàjiā duì wǒde zhīchí.",
        targetTranslation = "Terima kasih atas dukungan kalian semua kepada saya.",
        correctAnswer = "Terima kasih atas dukungan kalian semua kepada saya.",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家对我的支持。",
        options = listOf(
            "Terima kasih atas dukungan kalian semua kepada saya.",
            "Kita perlu memperkuat kerja sama tim.",
            "Tolong beritahu semua orang.",
            "Manajer pergi keluar untuk rapat."
        )
    ),

    Exercise(
        id = "u67_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu memperkuat kerja sama tim.",
        targetHanzi = "我们 需要 加强 团队 合作。",
        targetPinyin = "Wǒmen xūyào jiāqiáng tuánduì hézuò.",
        wordChips = listOf("合作。:hézuò.", "我们:Wǒmen", "需要:xūyào", "加强:jiāqiáng", "团队:tuánduì"),
        correctAnswer = "我们,需要,加强,团队,合作。",
        illustrationRes = 0,
        audioToSpeak = "我们需要加强团队合作。"
    ),

    Exercise(
        id = "u67_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas dukungan kalian semua kepada saya.",
        targetHanzi = "谢谢 大家 对 我的 支持。",
        targetPinyin = "Xièxie dàjiā duì wǒde zhīchí.",
        wordChips = listOf("对:duì", "我的:wǒde", "支持。:zhīchí.", "谢谢:Xièxie", "大家:dàjiā"),
        correctAnswer = "谢谢,大家,对,我的,支持。",
        audioToSpeak = "谢谢大家对我的支持。"
    )
)
