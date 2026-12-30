package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage1Part1Exercises = listOf(
    Exercise(
        id = "u65_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很理解你。",
        targetPinyin = "Wǒ hěn lǐjiě nǐ.",
        targetTranslation = "Saya sangat memahamimu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("理解:lǐjiě", "你。:nǐ.", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,很,理解,你。",
        audioToSpeak = "我很理解你。"
    ),
    Exercise(
        id = "u65_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的经验很丰富。",
        targetPinyin = "Tā de jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "经验:jīngyàn", "的:de", "丰富。:fēngfù.", "他:Tā"),
        correctAnswer = "他,的,经验,很,丰富。",
        audioToSpeak = "他的经验很丰富。"
    ),
    Exercise(
        id = "u65_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很理解你。",
        targetPinyin = "Wǒ hěn lǐjiě nǐ.",
        targetTranslation = "Saya sangat memahamimu.",
        sentenceWithBlank = "____ 很 理解 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "理解:lǐjiě", "很:hěn"),
        correctAnswer = "我,你。",
        audioToSpeak = "我很理解你。"
    ),
    Exercise(
        id = "u65_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的经验很丰富。",
        targetPinyin = "Tā de jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        sentenceWithBlank = "____ 的 经验 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "丰富。:fēngfù.", "很:hěn", "经验:jīngyàn"),
        correctAnswer = "他,丰富。",
        audioToSpeak = "他的经验很丰富。"
    ),
    Exercise(
        id = "u65_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知识",
        targetPinyin = "zhīshi",
        targetTranslation = "Pengetahuan",
        correctAnswer = "Pengetahuan",
        audioToSpeak = "知识",
        pictureOptions = listOf(
            PictureOption("u65_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u65_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s1_p1_opt1_1", "Pengetahuan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u65_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        targetTranslation = "Pengalaman",
        correctAnswer = "Pengalaman",
        audioToSpeak = "经验",
        pictureOptions = listOf(
            PictureOption("u65_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u65_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s1_p1_opt2_1", "Pengalaman", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u65_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理解",
        targetPinyin = "lǐjiě",
        targetTranslation = "Memahami",
        correctAnswer = "Memahami",
        audioToSpeak = "理解",
        pictureOptions = listOf(
            PictureOption("u65_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u65_s1_p1_q3_pc1_opt2", "Memahami", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u65_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u65_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u65_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p1_m3_1", "知识", "zhīshi", "Pengetahuan"),
            MatchPairItem("u65_s1_p1_m3_2", "经验", "jīngyàn", "Pengalaman"),
            MatchPairItem("u65_s1_p1_m3_3", "理解", "lǐjiě", "Memahami")
        )
    ),

    Exercise(
        id = "u65_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengetahuan",
        sentenceWithBlank = "知识 (________)",
        targetHanzi = "知识",
        targetPinyin = "zhīshi",
        correctAnswer = "zhishi",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "知识"
    ),

    Exercise(
        id = "u65_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengalaman",
        sentenceWithBlank = "经验 (________)",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        correctAnswer = "jingyan",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经验"
    ),

    Exercise(
        id = "u65_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 理解 你。",
        targetPinyin = "Wǒ hěn lǐjiě nǐ.",
        targetTranslation = "Saya sangat memahamimu.",
        correctAnswer = "Saya sangat memahamimu.",
        audioToSpeak = "我很理解你。",
        options = listOf(
            "Saya sangat memahamimu.",
            "Ini ide yang bagus!",
            "Biar saya pertimbangkan sebentar.",
            "Gagasanmu ini sangat bagus."
        )
    ),

    Exercise(
        id = "u65_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 经验 很 丰富。",
        targetPinyin = "Tā de jīngyàn hěn fēngfù.",
        targetTranslation = "Pengalamannya sangat kaya.",
        correctAnswer = "Pengalamannya sangat kaya.",
        illustrationRes = 0,
        audioToSpeak = "他的经验很丰富。",
        options = listOf(
            "Pengalamannya sangat kaya.",
            "Gagasanmu ini sangat bagus.",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Coba tebak ini apa?"
        )
    ),

    Exercise(
        id = "u65_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat memahamimu.",
        targetHanzi = "我 很 理解 你。",
        targetPinyin = "Wǒ hěn lǐjiě nǐ.",
        wordChips = listOf("理解:lǐjiě", "你。:nǐ.", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,很,理解,你。",
        illustrationRes = 0,
        audioToSpeak = "我很理解你。"
    ),

    Exercise(
        id = "u65_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalamannya sangat kaya.",
        targetHanzi = "他 的 经验 很 丰富。",
        targetPinyin = "Tā de jīngyàn hěn fēngfù.",
        wordChips = listOf("很:hěn", "经验:jīngyàn", "的:de", "丰富。:fēngfù.", "他:Tā"),
        correctAnswer = "他,的,经验,很,丰富。",
        audioToSpeak = "他的经验很丰富。"
    )
)

val bab65Stage1Part2Exercises = listOf(
    Exercise(
        id = "u65_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        targetTranslation = "Pengalaman",
        correctAnswer = "Pengalaman",
        audioToSpeak = "经验",
        pictureOptions = listOf(
            PictureOption("u65_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s1_p2_opt1_1", "Pengalaman", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u65_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理解",
        targetPinyin = "lǐjiě",
        targetTranslation = "Memahami",
        correctAnswer = "Memahami",
        audioToSpeak = "理解",
        pictureOptions = listOf(
            PictureOption("u65_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u65_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u65_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u65_s1_p2_opt2_1", "Memahami", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u65_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知识",
        targetPinyin = "zhīshi",
        targetTranslation = "Pengetahuan",
        correctAnswer = "Pengetahuan",
        audioToSpeak = "知识",
        pictureOptions = listOf(
            PictureOption("u65_s1_p2_q3_pc1_opt2", "Pengetahuan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u65_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u65_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s1_p2_m3_1", "知识", "zhīshi", "Pengetahuan"),
            MatchPairItem("u65_s1_p2_m3_2", "经验", "jīngyàn", "Pengalaman"),
            MatchPairItem("u65_s1_p2_m3_3", "理解", "lǐjiě", "Memahami")
        )
    ),

    Exercise(
        id = "u65_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengalaman",
        sentenceWithBlank = "经验 (________)",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        correctAnswer = "jingyan",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经验"
    ),

    Exercise(
        id = "u65_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memahami",
        sentenceWithBlank = "理解 (________)",
        targetHanzi = "理解",
        targetPinyin = "lǐjiě",
        correctAnswer = "lijie",
        keyboardKeys = listOf("l", "i", "j", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "理解"
    ),

    Exercise(
        id = "u65_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 读书 可以 学 很多 知识。",
        targetPinyin = "Duō dúshū kěyǐ xué hěnduō zhīshi.",
        targetTranslation = "Banyak membaca buku bisa mempelajari banyak pengetahuan.",
        correctAnswer = "Banyak membaca buku bisa mempelajari banyak pengetahuan.",
        audioToSpeak = "多读书可以学很多知识。",
        options = listOf(
            "Banyak membaca buku bisa mempelajari banyak pengetahuan.",
            "Biar saya pertimbangkan sebentar.",
            "Gagasanmu ini sangat bagus.",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh."
        )
    ),

    Exercise(
        id = "u65_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 非常 理解 父母 的 辛苦。",
        targetPinyin = "Wǒ fēicháng lǐjiě fùmǔ de xīnkǔ.",
        targetTranslation = "Saya sangat memahami kerja keras orang tua.",
        correctAnswer = "Saya sangat memahami kerja keras orang tua.",
        illustrationRes = 0,
        audioToSpeak = "我非常理解父母的辛苦。",
        options = listOf(
            "Saya sangat memahami kerja keras orang tua.",
            "Tolong pertimbangkan saran saya dengan sungguh-sungguh.",
            "Coba tebak ini apa?",
            "Saya perkirakan besok hujan."
        )
    ),

    Exercise(
        id = "u65_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak membaca buku bisa mempelajari banyak pengetahuan.",
        targetHanzi = "多 读书 可以 学 很多 知识。",
        targetPinyin = "Duō dúshū kěyǐ xué hěnduō zhīshi.",
        wordChips = listOf("可以:kěyǐ", "读书:dúshū", "很多:hěnduō", "多:Duō", "知识。:zhīshi.", "学:xué"),
        correctAnswer = "多,读书,可以,学,很多,知识。",
        illustrationRes = 0,
        audioToSpeak = "多读书可以学很多知识。"
    ),

    Exercise(
        id = "u65_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat memahami kerja keras orang tua.",
        targetHanzi = "我 非常 理解 父母 的 辛苦。",
        targetPinyin = "Wǒ fēicháng lǐjiě fùmǔ de xīnkǔ.",
        wordChips = listOf("非常:fēicháng", "理解:lǐjiě", "我:Wǒ", "父母:fùmǔ", "辛苦。:xīnkǔ.", "的:de"),
        correctAnswer = "我,非常,理解,父母,的,辛苦。",
        audioToSpeak = "我非常理解父母的辛苦。"
    )
)
