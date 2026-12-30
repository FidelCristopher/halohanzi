package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage1Part1Exercises = listOf(
    Exercise(
        id = "u104_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天他肯定会来。",
        targetPinyin = "Míngtiān tā kěndìng huì lái.",
        targetTranslation = "Besok dia pasti akan datang.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("肯定:kěndìng", "他:tā", "会:huì", "明天:Míngtiān", "来。:lái."),
        correctAnswer = "明天,他,肯定,会,来。",
        audioToSpeak = "明天他肯定会来。"
    ),
    Exercise(
        id = "u104_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店确实很好吃。",
        targetPinyin = "Zhèjiā diàn quèshí hěnhǎochī.",
        targetTranslation = "Restoran ini memang sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这家:Zhèjiā", "很好吃。:hěnhǎochī.", "确实:quèshí", "店:diàn"),
        correctAnswer = "这家,店,确实,很好吃。",
        audioToSpeak = "这家店确实很好吃。"
    ),
    Exercise(
        id = "u104_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天他肯定会来。",
        targetPinyin = "Míngtiān tā kěndìng huì lái.",
        targetTranslation = "Besok dia pasti akan datang.",
        sentenceWithBlank = "____ 他 肯定 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "来。:lái.", "肯定:kěndìng", "他:tā"),
        correctAnswer = "明天,来。",
        audioToSpeak = "明天他肯定会来。"
    ),
    Exercise(
        id = "u104_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店确实很好吃。",
        targetPinyin = "Zhèjiā diàn quèshí hěnhǎochī.",
        targetTranslation = "Restoran ini memang sangat enak.",
        sentenceWithBlank = "____ 店 确实 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "很好吃。:hěnhǎochī.", "确实:quèshí", "店:diàn"),
        correctAnswer = "这家,很好吃。",
        audioToSpeak = "这家店确实很好吃。"
    ),
    Exercise(
        id = "u104_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肯定",
        targetPinyin = "kěndìng",
        targetTranslation = "Pasti / menegaskan",
        correctAnswer = "Pasti / menegaskan",
        audioToSpeak = "肯定",
        pictureOptions = listOf(
            PictureOption("u104_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u104_s1_p1_opt1_1", "Pasti / menegaskan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u104_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        targetTranslation = "Memang / sungguh",
        correctAnswer = "Memang / sungguh",
        audioToSpeak = "确实",
        pictureOptions = listOf(
            PictureOption("u104_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u104_s1_p1_opt2_1", "Memang / sungguh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u104_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u104_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u104_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真正",
        targetPinyin = "zhēnzhèng",
        targetTranslation = "Sejati / sungguh-sungguh",
        correctAnswer = "Sejati / sungguh-sungguh",
        audioToSpeak = "真正",
        pictureOptions = listOf(
            PictureOption("u104_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u104_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u104_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s1_p1_q3_pc1_opt4", "Sejati / sungguh-sungguh", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u104_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p1_m3_1", "肯定", "kěndìng", "Pasti / menegaskan"),
            MatchPairItem("u104_s1_p1_m3_2", "确实", "quèshí", "Memang / sungguh"),
            MatchPairItem("u104_s1_p1_m3_3", "真正", "zhēnzhèng", "Sejati / sungguh-sungguh")
        )
    ),

    Exercise(
        id = "u104_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pasti / menegaskan",
        sentenceWithBlank = "肯定 (________)",
        targetHanzi = "肯定",
        targetPinyin = "kěndìng",
        correctAnswer = "kending",
        keyboardKeys = listOf("k", "e", "n", "d", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "肯定"
    ),

    Exercise(
        id = "u104_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memang / sungguh",
        sentenceWithBlank = "确实 (________)",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        correctAnswer = "queshi",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "i", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "确实"
    ),

    Exercise(
        id = "u104_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 他 肯定 会 来。",
        targetPinyin = "Míngtiān tā kěndìng huì lái.",
        targetTranslation = "Besok dia pasti akan datang.",
        correctAnswer = "Besok dia pasti akan datang.",
        audioToSpeak = "明天他肯定会来。",
        options = listOf(
            "Besok dia pasti akan datang.",
            "Besok mungkin akan turun hujan.",
            "Aku hampir saja terlambat!",
            "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi."
        )
    ),

    Exercise(
        id = "u104_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 确实 很好吃。",
        targetPinyin = "Zhèjiā diàn quèshí hěnhǎochī.",
        targetTranslation = "Restoran ini memang sangat enak.",
        correctAnswer = "Restoran ini memang sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "这家店确实很好吃。",
        options = listOf(
            "Restoran ini memang sangat enak.",
            "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Hanya tersisa lima menit lagi."
        )
    ),

    Exercise(
        id = "u104_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok dia pasti akan datang.",
        targetHanzi = "明天 他 肯定 会 来。",
        targetPinyin = "Míngtiān tā kěndìng huì lái.",
        wordChips = listOf("肯定:kěndìng", "他:tā", "会:huì", "明天:Míngtiān", "来。:lái."),
        correctAnswer = "明天,他,肯定,会,来。",
        illustrationRes = 0,
        audioToSpeak = "明天他肯定会来。"
    ),

    Exercise(
        id = "u104_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran ini memang sangat enak.",
        targetHanzi = "这家 店 确实 很好吃。",
        targetPinyin = "Zhèjiā diàn quèshí hěnhǎochī.",
        wordChips = listOf("这家:Zhèjiā", "很好吃。:hěnhǎochī.", "确实:quèshí", "店:diàn"),
        correctAnswer = "这家,店,确实,很好吃。",
        audioToSpeak = "这家店确实很好吃。"
    )
)

val bab104Stage1Part2Exercises = listOf(
    Exercise(
        id = "u104_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        targetTranslation = "Memang / sungguh",
        correctAnswer = "Memang / sungguh",
        audioToSpeak = "确实",
        pictureOptions = listOf(
            PictureOption("u104_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u104_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u104_s1_p2_opt1_1", "Memang / sungguh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u104_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u104_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真正",
        targetPinyin = "zhēnzhèng",
        targetTranslation = "Sejati / sungguh-sungguh",
        correctAnswer = "Sejati / sungguh-sungguh",
        audioToSpeak = "真正",
        pictureOptions = listOf(
            PictureOption("u104_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u104_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u104_s1_p2_opt2_1", "Sejati / sungguh-sungguh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u104_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u104_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肯定",
        targetPinyin = "kěndìng",
        targetTranslation = "Pasti / menegaskan",
        correctAnswer = "Pasti / menegaskan",
        audioToSpeak = "肯定",
        pictureOptions = listOf(
            PictureOption("u104_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u104_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u104_s1_p2_q3_pc1_opt1", "Pasti / menegaskan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u104_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s1_p2_m3_1", "肯定", "kěndìng", "Pasti / menegaskan"),
            MatchPairItem("u104_s1_p2_m3_2", "确实", "quèshí", "Memang / sungguh"),
            MatchPairItem("u104_s1_p2_m3_3", "真正", "zhēnzhèng", "Sejati / sungguh-sungguh")
        )
    ),

    Exercise(
        id = "u104_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memang / sungguh",
        sentenceWithBlank = "确实 (________)",
        targetHanzi = "确实",
        targetPinyin = "quèshí",
        correctAnswer = "queshi",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "i", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "确实"
    ),

    Exercise(
        id = "u104_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sejati / sungguh-sungguh",
        sentenceWithBlank = "真正 (________)",
        targetHanzi = "真正",
        targetPinyin = "zhēnzhèng",
        correctAnswer = "zhenzheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "真正"
    ),

    Exercise(
        id = "u104_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 我 真正 的 朋友。",
        targetPinyin = "Tā shì wǒ zhēnzhèng de péngyou.",
        targetTranslation = "Dia adalah teman sejatiku.",
        correctAnswer = "Dia adalah teman sejatiku.",
        audioToSpeak = "他是我真正的朋友。",
        options = listOf(
            "Dia adalah teman sejatiku.",
            "Aku hampir saja terlambat!",
            "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.",
            "Jalan sangat licin, aku hampir saja terjatuh."
        )
    ),

    Exercise(
        id = "u104_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 确实 比 昨天 冷 多了。",
        targetPinyin = "Jīntiān quèshí bǐ zuótiān lěng duōle.",
        targetTranslation = "Hari ini memang jauh lebih dingin dari kemarin.",
        correctAnswer = "Hari ini memang jauh lebih dingin dari kemarin.",
        illustrationRes = 0,
        audioToSpeak = "今天确实比昨天冷多了。",
        options = listOf(
            "Hari ini memang jauh lebih dingin dari kemarin.",
            "Jalan sangat licin, aku hampir saja terjatuh.",
            "Hanya tersisa lima menit lagi.",
            "Jangan hanya bicara, harus dikerjakan."
        )
    ),

    Exercise(
        id = "u104_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah teman sejatiku.",
        targetHanzi = "他 是 我 真正 的 朋友。",
        targetPinyin = "Tā shì wǒ zhēnzhèng de péngyou.",
        wordChips = listOf("的:de", "他:Tā", "朋友。:péngyou.", "我:wǒ", "是:shì", "真正:zhēnzhèng"),
        correctAnswer = "他,是,我,真正,的,朋友。",
        illustrationRes = 0,
        audioToSpeak = "他是我真正的朋友。"
    ),

    Exercise(
        id = "u104_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini memang jauh lebih dingin dari kemarin.",
        targetHanzi = "今天 确实 比 昨天 冷 多了。",
        targetPinyin = "Jīntiān quèshí bǐ zuótiān lěng duōle.",
        wordChips = listOf("多了。:duōle.", "确实:quèshí", "冷:lěng", "今天:Jīntiān", "比:bǐ", "昨天:zuótiān"),
        correctAnswer = "今天,确实,比,昨天,冷,多了。",
        audioToSpeak = "今天确实比昨天冷多了。"
    )
)
