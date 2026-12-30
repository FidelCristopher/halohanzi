package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage7Part1Exercises = listOf(
    Exercise(
        id = "u157_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他作出了决定。",
        targetPinyin = "Tā zuòchū le juédìng.",
        targetTranslation = "Dia sudah membuat keputusan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "了:le", "作出:zuòchū", "决定。:juédìng."),
        correctAnswer = "他,作出,了,决定。",
        audioToSpeak = "他作出了决定。"
    ),
    Exercise(
        id = "u157_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有一所学校。",
        targetPinyin = "Zhèlǐ yǒu yì suǒ xuéxiào.",
        targetTranslation = "Di sini ada sebuah sekolah.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "学校。:xuéxiào.", "有:yǒu", "一:yì", "所:suǒ"),
        correctAnswer = "这里,有,一,所,学校。",
        audioToSpeak = "这里有一所学校。"
    ),
    Exercise(
        id = "u157_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他作出了决定。",
        targetPinyin = "Tā zuòchū le juédìng.",
        targetTranslation = "Dia sudah membuat keputusan.",
        sentenceWithBlank = "____ 作出 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "决定。:juédìng.", "了:le", "作出:zuòchū"),
        correctAnswer = "他,决定。",
        audioToSpeak = "他作出了决定。"
    ),
    Exercise(
        id = "u157_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有一所学校。",
        targetPinyin = "Zhèlǐ yǒu yì suǒ xuéxiào.",
        targetTranslation = "Di sini ada sebuah sekolah.",
        sentenceWithBlank = "____ 有 一 所 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "学校。:xuéxiào.", "有:yǒu", "一:yì"),
        correctAnswer = "这里,学校。",
        audioToSpeak = "这里有一所学校。"
    ),
    Exercise(
        id = "u157_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作出",
        targetPinyin = "zuòchū",
        targetTranslation = "Membuat keputusan",
        correctAnswer = "Membuat keputusan",
        audioToSpeak = "作出",
        pictureOptions = listOf(
            PictureOption("u157_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u157_s7_p1_opt1_1", "Membuat keputusan", "", R.drawable.art_pos_out, true),
            PictureOption("u157_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u157_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        targetTranslation = "Satuan lembaga / kantor",
        correctAnswer = "Satuan lembaga / kantor",
        audioToSpeak = "所",
        pictureOptions = listOf(
            PictureOption("u157_s7_p1_opt2_1", "Satuan lembaga / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u157_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u157_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u157_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u157_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s7_p1_m3_1", "作出", "zuòchū", "Membuat keputusan"),
            MatchPairItem("u157_s7_p1_m3_2", "所", "suǒ", "Satuan lembaga / kantor")
        )
    ),

    Exercise(
        id = "u157_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat keputusan",
        sentenceWithBlank = "作出 (________)",
        targetHanzi = "作出",
        targetPinyin = "zuòchū",
        correctAnswer = "zuochu",
        keyboardKeys = listOf("z", "u", "o", "c", "h", "a", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "作出"
    ),

    Exercise(
        id = "u157_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan lembaga / kantor",
        sentenceWithBlank = "所 (________)",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "所"
    ),

    Exercise(
        id = "u157_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 作出 了 决定。",
        targetPinyin = "Tā zuòchū le juédìng.",
        targetTranslation = "Dia sudah membuat keputusan.",
        correctAnswer = "Dia sudah membuat keputusan.",
        audioToSpeak = "他作出了决定。",
        options = listOf(
            "Dia sudah membuat keputusan.",
            "Kombinasi dua warna ini sangat indah.",
            "Saya magang di rumah sakit.",
            "Ponsel ini sangat mudah dioperasikan."
        )
    ),

    Exercise(
        id = "u157_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 一 所 学校。",
        targetPinyin = "Zhèlǐ yǒu yì suǒ xuéxiào.",
        targetTranslation = "Di sini ada sebuah sekolah.",
        correctAnswer = "Di sini ada sebuah sekolah.",
        illustrationRes = 0,
        audioToSpeak = "这里有一所学校。",
        options = listOf(
            "Di sini ada sebuah sekolah.",
            "Kita harus menyintesis pendapat semua orang.",
            "Dia sudah membuat keputusan.",
            "Kita harus segera membuat keputusan."
        )
    ),

    Exercise(
        id = "u157_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah membuat keputusan.",
        targetHanzi = "他 作出 了 决定。",
        targetPinyin = "Tā zuòchū le juédìng.",
        wordChips = listOf("他:Tā", "了:le", "作出:zuòchū", "决定。:juédìng."),
        correctAnswer = "他,作出,了,决定。",
        illustrationRes = 0,
        audioToSpeak = "他作出了决定。"
    ),

    Exercise(
        id = "u157_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada sebuah sekolah.",
        targetHanzi = "这里 有 一 所 学校。",
        targetPinyin = "Zhèlǐ yǒu yì suǒ xuéxiào.",
        wordChips = listOf("这里:Zhèlǐ", "学校。:xuéxiào.", "有:yǒu", "一:yì", "所:suǒ"),
        correctAnswer = "这里,有,一,所,学校。",
        audioToSpeak = "这里有一所学校。"
    )
)

val bab157Stage7Part2Exercises = listOf(
    Exercise(
        id = "u157_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        targetTranslation = "Satuan lembaga / kantor",
        correctAnswer = "Satuan lembaga / kantor",
        audioToSpeak = "所",
        pictureOptions = listOf(
            PictureOption("u157_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u157_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s7_p2_opt1_1", "Satuan lembaga / kantor", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u157_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作出",
        targetPinyin = "zuòchū",
        targetTranslation = "Membuat keputusan",
        correctAnswer = "Membuat keputusan",
        audioToSpeak = "作出",
        pictureOptions = listOf(
            PictureOption("u157_s7_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s7_p2_q2_pc1_opt3", "Membuat keputusan", "", R.drawable.art_pos_out, true),
            PictureOption("u157_s7_p2_q2_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u157_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s7_p2_m2_1", "作出", "zuòchū", "Membuat keputusan"),
            MatchPairItem("u157_s7_p2_m2_2", "所", "suǒ", "Satuan lembaga / kantor")
        )
    ),

    Exercise(
        id = "u157_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan lembaga / kantor",
        sentenceWithBlank = "所 (________)",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "所"
    ),

    Exercise(
        id = "u157_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 必须 很 快 作出 决定。",
        targetPinyin = "Wǒmen bìxū hěn kuài zuòchū juédìng.",
        targetTranslation = "Kita harus segera membuat keputusan.",
        correctAnswer = "Kita harus segera membuat keputusan.",
        audioToSpeak = "我们必须很快作出决定。",
        options = listOf(
            "Kita harus segera membuat keputusan.",
            "Saya magang di rumah sakit.",
            "Ponsel ini sangat mudah dioperasikan.",
            "Belajar perlu banyak mengikuti praktik sosial."
        )
    ),

    Exercise(
        id = "u157_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 妹妹 在 那所 大学 学习。",
        targetPinyin = "Wǒ mèimei zài nàsuǒ dàxué xuéxí.",
        targetTranslation = "Adik perempuan saya belajar di universitas itu.",
        correctAnswer = "Adik perempuan saya belajar di universitas itu.",
        illustrationRes = 0,
        audioToSpeak = "我妹妹在那所大学学习。",
        options = listOf(
            "Adik perempuan saya belajar di universitas itu.",
            "Dia sudah membuat keputusan.",
            "Di sini ada sebuah sekolah.",
            "Kita harus segera membuat keputusan."
        )
    ),

    Exercise(
        id = "u157_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus segera membuat keputusan.",
        targetHanzi = "我们 必须 很 快 作出 决定。",
        targetPinyin = "Wǒmen bìxū hěn kuài zuòchū juédìng.",
        wordChips = listOf("作出:zuòchū", "我们:Wǒmen", "很:hěn", "决定。:juédìng.", "快:kuài", "必须:bìxū"),
        correctAnswer = "我们,必须,很,快,作出,决定。",
        illustrationRes = 0,
        audioToSpeak = "我们必须很快作出决定。"
    ),

    Exercise(
        id = "u157_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan saya belajar di universitas itu.",
        targetHanzi = "我 妹妹 在 那所 大学 学习。",
        targetPinyin = "Wǒ mèimei zài nàsuǒ dàxué xuéxí.",
        wordChips = listOf("我:Wǒ", "大学:dàxué", "学习。:xuéxí.", "在:zài", "那所:nàsuǒ", "妹妹:mèimei"),
        correctAnswer = "我,妹妹,在,那所,大学,学习。",
        audioToSpeak = "我妹妹在那所大学学习。"
    )
)
