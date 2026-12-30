package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage6Part1Exercises = listOf(
    Exercise(
        id = "u175_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面似乎下雨了。",
        targetPinyin = "Wàimiàn sìhū xiàyǔ le.",
        targetTranslation = "Di luar sepertinya sudah hujan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下雨:xiàyǔ", "了。:le.", "外面:Wàimiàn", "似乎:sìhū"),
        correctAnswer = "外面,似乎,下雨,了。",
        audioToSpeak = "外面似乎下雨了。"
    ),
    Exercise(
        id = "u175_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要忽视健康问题。",
        targetPinyin = "Búyào hūshì jiànkāng wèntí.",
        targetTranslation = "Jangan mengabaikan masalah kesehatan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("问题。:wèntí.", "忽视:hūshì", "不要:Búyào", "健康:jiànkāng"),
        correctAnswer = "不要,忽视,健康,问题。",
        audioToSpeak = "不要忽视健康问题。"
    ),
    Exercise(
        id = "u175_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面似乎下雨了。",
        targetPinyin = "Wàimiàn sìhū xiàyǔ le.",
        targetTranslation = "Di luar sepertinya sudah hujan.",
        sentenceWithBlank = "____ 似乎 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了。:le.", "下雨:xiàyǔ", "似乎:sìhū"),
        correctAnswer = "外面,了。",
        audioToSpeak = "外面似乎下雨了。"
    ),
    Exercise(
        id = "u175_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要忽视健康问题。",
        targetPinyin = "Búyào hūshì jiànkāng wèntí.",
        targetTranslation = "Jangan mengabaikan masalah kesehatan.",
        sentenceWithBlank = "____ 忽视 健康 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "问题。:wèntí.", "忽视:hūshì", "健康:jiànkāng"),
        correctAnswer = "不要,问题。",
        audioToSpeak = "不要忽视健康问题。"
    ),
    Exercise(
        id = "u175_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视为",
        targetPinyin = "shìwéi",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "视为",
        pictureOptions = listOf(
            PictureOption("u175_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s6_p1_opt1_1", "Menganggap sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u175_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u175_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        targetTranslation = "Mengabaikan",
        correctAnswer = "Mengabaikan",
        audioToSpeak = "忽视",
        pictureOptions = listOf(
            PictureOption("u175_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s6_p1_opt2_1", "Mengabaikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u175_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u175_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似乎",
        targetPinyin = "sìhū",
        targetTranslation = "Sepertinya / seolah-olah",
        correctAnswer = "Sepertinya / seolah-olah",
        audioToSpeak = "似乎",
        pictureOptions = listOf(
            PictureOption("u175_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s6_p1_q3_pc1_opt1", "Sepertinya / seolah-olah", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u175_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s6_p1_m3_1", "视为", "shìwéi", "Menganggap sebagai"),
            MatchPairItem("u175_s6_p1_m3_2", "忽视", "hūshì", "Mengabaikan"),
            MatchPairItem("u175_s6_p1_m3_3", "似乎", "sìhū", "Sepertinya / seolah-olah")
        )
    ),

    Exercise(
        id = "u175_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menganggap sebagai",
        sentenceWithBlank = "视为 (________)",
        targetHanzi = "视为",
        targetPinyin = "shìwéi",
        correctAnswer = "shiwei",
        keyboardKeys = listOf("s", "h", "i", "w", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "视为"
    ),

    Exercise(
        id = "u175_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengabaikan",
        sentenceWithBlank = "忽视 (________)",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        correctAnswer = "hushi",
        keyboardKeys = listOf("h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "忽视"
    ),

    Exercise(
        id = "u175_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 似乎 下雨 了。",
        targetPinyin = "Wàimiàn sìhū xiàyǔ le.",
        targetTranslation = "Di luar sepertinya sudah hujan.",
        correctAnswer = "Di luar sepertinya sudah hujan.",
        audioToSpeak = "外面似乎下雨了。",
        options = listOf(
            "Di luar sepertinya sudah hujan.",
            "Nama perusahaannya sangat enak didengar.",
            "Bagian luar rumah baru saja dicat baru.",
            "Silakan tuliskan nama hotel ini."
        )
    ),

    Exercise(
        id = "u175_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 忽视 健康 问题。",
        targetPinyin = "Búyào hūshì jiànkāng wèntí.",
        targetTranslation = "Jangan mengabaikan masalah kesehatan.",
        correctAnswer = "Jangan mengabaikan masalah kesehatan.",
        illustrationRes = 0,
        audioToSpeak = "不要忽视健康问题。",
        options = listOf(
            "Jangan mengabaikan masalah kesehatan.",
            "Di luar sepertinya sudah hujan.",
            "Saya menganggap dia sebagai teman terbaik.",
            "Masalah kecil ini tidak boleh kita abaikan."
        )
    ),

    Exercise(
        id = "u175_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar sepertinya sudah hujan.",
        targetHanzi = "外面 似乎 下雨 了。",
        targetPinyin = "Wàimiàn sìhū xiàyǔ le.",
        wordChips = listOf("下雨:xiàyǔ", "了。:le.", "外面:Wàimiàn", "似乎:sìhū"),
        correctAnswer = "外面,似乎,下雨,了。",
        illustrationRes = 0,
        audioToSpeak = "外面似乎下雨了。"
    ),

    Exercise(
        id = "u175_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan mengabaikan masalah kesehatan.",
        targetHanzi = "不要 忽视 健康 问题。",
        targetPinyin = "Búyào hūshì jiànkāng wèntí.",
        wordChips = listOf("问题。:wèntí.", "忽视:hūshì", "不要:Búyào", "健康:jiànkāng"),
        correctAnswer = "不要,忽视,健康,问题。",
        audioToSpeak = "不要忽视健康问题。"
    )
)

val bab175Stage6Part2Exercises = listOf(
    Exercise(
        id = "u175_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        targetTranslation = "Mengabaikan",
        correctAnswer = "Mengabaikan",
        audioToSpeak = "忽视",
        pictureOptions = listOf(
            PictureOption("u175_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u175_s6_p2_opt1_1", "Mengabaikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u175_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u175_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似乎",
        targetPinyin = "sìhū",
        targetTranslation = "Sepertinya / seolah-olah",
        correctAnswer = "Sepertinya / seolah-olah",
        audioToSpeak = "似乎",
        pictureOptions = listOf(
            PictureOption("u175_s6_p2_opt2_1", "Sepertinya / seolah-olah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u175_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u175_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视为",
        targetPinyin = "shìwéi",
        targetTranslation = "Menganggap sebagai",
        correctAnswer = "Menganggap sebagai",
        audioToSpeak = "视为",
        pictureOptions = listOf(
            PictureOption("u175_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s6_p2_q3_pc1_opt1", "Menganggap sebagai", "", R.drawable.art_digi_internet, true),
            PictureOption("u175_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u175_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s6_p2_m3_1", "视为", "shìwéi", "Menganggap sebagai"),
            MatchPairItem("u175_s6_p2_m3_2", "忽视", "hūshì", "Mengabaikan"),
            MatchPairItem("u175_s6_p2_m3_3", "似乎", "sìhū", "Sepertinya / seolah-olah")
        )
    ),

    Exercise(
        id = "u175_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengabaikan",
        sentenceWithBlank = "忽视 (________)",
        targetHanzi = "忽视",
        targetPinyin = "hūshì",
        correctAnswer = "hushi",
        keyboardKeys = listOf("h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "忽视"
    ),

    Exercise(
        id = "u175_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sepertinya / seolah-olah",
        sentenceWithBlank = "似乎 (________)",
        targetHanzi = "似乎",
        targetPinyin = "sìhū",
        correctAnswer = "sihu",
        keyboardKeys = listOf("s", "i", "h", "u", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "似乎"
    ),

    Exercise(
        id = "u175_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 他 视为 最好的 朋友。",
        targetPinyin = "Wǒ bǎ tā shìwéi zuìhǎode péngyou.",
        targetTranslation = "Saya menganggap dia sebagai teman terbaik.",
        correctAnswer = "Saya menganggap dia sebagai teman terbaik.",
        audioToSpeak = "我把他视为最好的朋友。",
        options = listOf(
            "Saya menganggap dia sebagai teman terbaik.",
            "Bagian luar rumah baru saja dicat baru.",
            "Silakan tuliskan nama hotel ini.",
            "Berapa kurs mata uang hari ini?"
        )
    ),

    Exercise(
        id = "u175_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 小 问题 我们 不能 忽视。",
        targetPinyin = "Zhège xiǎo wèntí wǒmen bùnéng hūshì.",
        targetTranslation = "Masalah kecil ini tidak boleh kita abaikan.",
        correctAnswer = "Masalah kecil ini tidak boleh kita abaikan.",
        illustrationRes = 0,
        audioToSpeak = "这个小问题我们不能忽视。",
        options = listOf(
            "Masalah kecil ini tidak boleh kita abaikan.",
            "Jangan mengabaikan masalah kesehatan.",
            "Saya menganggap dia sebagai teman terbaik.",
            "Cuaca hari ini luar biasa bagus."
        )
    ),

    Exercise(
        id = "u175_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menganggap dia sebagai teman terbaik.",
        targetHanzi = "我 把 他 视为 最好的 朋友。",
        targetPinyin = "Wǒ bǎ tā shìwéi zuìhǎode péngyou.",
        wordChips = listOf("最好的:zuìhǎode", "他:tā", "我:Wǒ", "朋友。:péngyou.", "视为:shìwéi", "把:bǎ"),
        correctAnswer = "我,把,他,视为,最好的,朋友。",
        illustrationRes = 0,
        audioToSpeak = "我把他视为最好的朋友。"
    ),

    Exercise(
        id = "u175_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah kecil ini tidak boleh kita abaikan.",
        targetHanzi = "这个 小 问题 我们 不能 忽视。",
        targetPinyin = "Zhège xiǎo wèntí wǒmen bùnéng hūshì.",
        wordChips = listOf("问题:wèntí", "我们:wǒmen", "不能:bùnéng", "忽视。:hūshì.", "这个:Zhège", "小:xiǎo"),
        correctAnswer = "这个,小,问题,我们,不能,忽视。",
        audioToSpeak = "这个小问题我们不能忽视。"
    )
)
