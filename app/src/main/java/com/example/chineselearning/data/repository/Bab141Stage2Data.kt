package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage2Part1Exercises = listOf(
    Exercise(
        id = "u141_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请合理利用时间。",
        targetPinyin = "Qǐng hélǐ lìyòng shíjiān.",
        targetTranslation = "Gunakan waktu dengan bijak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("利用:lìyòng", "请:Qǐng", "时间。:shíjiān.", "合理:hélǐ"),
        correctAnswer = "请,合理,利用,时间。",
        audioToSpeak = "请合理利用时间。"
    ),
    Exercise(
        id = "u141_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨对出行不利。",
        targetPinyin = "Dàyǔ duì chūxíng búlì.",
        targetTranslation = "Hujan deras tidak menguntungkan untuk bepergian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("对:duì", "出行:chūxíng", "不利。:búlì.", "大雨:Dàyǔ"),
        correctAnswer = "大雨,对,出行,不利。",
        audioToSpeak = "大雨对出行不利。"
    ),
    Exercise(
        id = "u141_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请合理利用时间。",
        targetPinyin = "Qǐng hélǐ lìyòng shíjiān.",
        targetTranslation = "Gunakan waktu dengan bijak.",
        sentenceWithBlank = "____ 合理 利用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "利用:lìyòng", "合理:hélǐ"),
        correctAnswer = "请,时间。",
        audioToSpeak = "请合理利用时间。"
    ),
    Exercise(
        id = "u141_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨对出行不利。",
        targetPinyin = "Dàyǔ duì chūxíng búlì.",
        targetTranslation = "Hujan deras tidak menguntungkan untuk bepergian.",
        sentenceWithBlank = "____ 对 出行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "不利。:búlì.", "对:duì", "出行:chūxíng"),
        correctAnswer = "大雨,不利。",
        audioToSpeak = "大雨对出行不利。"
    ),
    Exercise(
        id = "u141_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利用",
        targetPinyin = "lìyòng",
        targetTranslation = "memanfaatkan, menggunakan",
        correctAnswer = "memanfaatkan, menggunakan",
        audioToSpeak = "利用",
        pictureOptions = listOf(
            PictureOption("u141_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u141_s2_p1_opt1_1", "memanfaatkan, menggunakan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u141_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        targetTranslation = "menerapkan, menggunakan",
        correctAnswer = "menerapkan, menggunakan",
        audioToSpeak = "运用",
        pictureOptions = listOf(
            PictureOption("u141_s2_p1_opt2_1", "menerapkan, menggunakan", "", R.drawable.art_rel_care, true),
            PictureOption("u141_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u141_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不利",
        targetPinyin = "búlì",
        targetTranslation = "tidak menguntungkan",
        correctAnswer = "tidak menguntungkan",
        audioToSpeak = "不利",
        pictureOptions = listOf(
            PictureOption("u141_s2_p1_q3_pc1_opt4", "tidak menguntungkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u141_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s2_p1_m3_1", "利用", "lìyòng", "memanfaatkan, menggunakan"),
            MatchPairItem("u141_s2_p1_m3_2", "运用", "yùnyòng", "menerapkan, menggunakan"),
            MatchPairItem("u141_s2_p1_m3_3", "不利", "búlì", "tidak menguntungkan")
        )
    ),

    Exercise(
        id = "u141_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan, menggunakan",
        sentenceWithBlank = "利用 (________)",
        targetHanzi = "利用",
        targetPinyin = "lìyòng",
        correctAnswer = "liyong",
        keyboardKeys = listOf("l", "i", "y", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "利用"
    ),

    Exercise(
        id = "u141_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan, menggunakan",
        sentenceWithBlank = "运用 (________)",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        correctAnswer = "yunyong",
        keyboardKeys = listOf("y", "u", "n", "o", "g", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "运用"
    ),

    Exercise(
        id = "u141_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 合理 利用 时间。",
        targetPinyin = "Qǐng hélǐ lìyòng shíjiān.",
        targetTranslation = "Gunakan waktu dengan bijak.",
        correctAnswer = "Gunakan waktu dengan bijak.",
        audioToSpeak = "请合理利用时间。",
        options = listOf(
            "Gunakan waktu dengan bijak.",
            "Dia pandai menerapkan ilmu baru.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Ponsel perlu diisi dayanya."
        )
    ),

    Exercise(
        id = "u141_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大雨 对 出行 不利。",
        targetPinyin = "Dàyǔ duì chūxíng búlì.",
        targetTranslation = "Hujan deras tidak menguntungkan untuk bepergian.",
        correctAnswer = "Hujan deras tidak menguntungkan untuk bepergian.",
        illustrationRes = 0,
        audioToSpeak = "大雨对出行不利。",
        options = listOf(
            "Hujan deras tidak menguntungkan untuk bepergian.",
            "Di dalam gerbong kereta sangat bersih.",
            "Ayah membeli sebuah sepeda listrik.",
            "Gerbong kereta penuh dengan penumpang."
        )
    ),

    Exercise(
        id = "u141_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gunakan waktu dengan bijak.",
        targetHanzi = "请 合理 利用 时间。",
        targetPinyin = "Qǐng hélǐ lìyòng shíjiān.",
        wordChips = listOf("利用:lìyòng", "请:Qǐng", "时间。:shíjiān.", "合理:hélǐ"),
        correctAnswer = "请,合理,利用,时间。",
        illustrationRes = 0,
        audioToSpeak = "请合理利用时间。"
    ),

    Exercise(
        id = "u141_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan deras tidak menguntungkan untuk bepergian.",
        targetHanzi = "大雨 对 出行 不利。",
        targetPinyin = "Dàyǔ duì chūxíng búlì.",
        wordChips = listOf("对:duì", "出行:chūxíng", "不利。:búlì.", "大雨:Dàyǔ"),
        correctAnswer = "大雨,对,出行,不利。",
        audioToSpeak = "大雨对出行不利。"
    )
)

val bab141Stage2Part2Exercises = listOf(
    Exercise(
        id = "u141_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        targetTranslation = "menerapkan, menggunakan",
        correctAnswer = "menerapkan, menggunakan",
        audioToSpeak = "运用",
        pictureOptions = listOf(
            PictureOption("u141_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u141_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s2_p2_opt1_1", "menerapkan, menggunakan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u141_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u141_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不利",
        targetPinyin = "búlì",
        targetTranslation = "tidak menguntungkan",
        correctAnswer = "tidak menguntungkan",
        audioToSpeak = "不利",
        pictureOptions = listOf(
            PictureOption("u141_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u141_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s2_p2_opt2_1", "tidak menguntungkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u141_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利用",
        targetPinyin = "lìyòng",
        targetTranslation = "memanfaatkan, menggunakan",
        correctAnswer = "memanfaatkan, menggunakan",
        audioToSpeak = "利用",
        pictureOptions = listOf(
            PictureOption("u141_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u141_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s2_p2_q3_pc1_opt4", "memanfaatkan, menggunakan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u141_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s2_p2_m3_1", "利用", "lìyòng", "memanfaatkan, menggunakan"),
            MatchPairItem("u141_s2_p2_m3_2", "运用", "yùnyòng", "menerapkan, menggunakan"),
            MatchPairItem("u141_s2_p2_m3_3", "不利", "búlì", "tidak menguntungkan")
        )
    ),

    Exercise(
        id = "u141_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan, menggunakan",
        sentenceWithBlank = "运用 (________)",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        correctAnswer = "yunyong",
        keyboardKeys = listOf("y", "u", "n", "o", "g", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "运用"
    ),

    Exercise(
        id = "u141_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak menguntungkan",
        sentenceWithBlank = "不利 (________)",
        targetHanzi = "不利",
        targetPinyin = "búlì",
        correctAnswer = "buli",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不利"
    ),

    Exercise(
        id = "u141_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 善于 运用 新 的 知识。",
        targetPinyin = "Tā shànyú yùnyòng xīn de zhīshi.",
        targetTranslation = "Dia pandai menerapkan ilmu baru.",
        correctAnswer = "Dia pandai menerapkan ilmu baru.",
        audioToSpeak = "她善于运用新的知识。",
        options = listOf(
            "Dia pandai menerapkan ilmu baru.",
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Ponsel perlu diisi dayanya.",
            "Di dalam gerbong kereta sangat bersih."
        )
    ),

    Exercise(
        id = "u141_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 好好 利用 每天 时间。",
        targetPinyin = "Wǒmen yào hǎohǎo lìyòng měitiān shíjiān.",
        targetTranslation = "Kita harus memanfaatkan waktu setiap hari dengan baik.",
        correctAnswer = "Kita harus memanfaatkan waktu setiap hari dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "我们要好好利用每天时间。",
        options = listOf(
            "Kita harus memanfaatkan waktu setiap hari dengan baik.",
            "Ayah membeli sebuah sepeda listrik.",
            "Gerbong kereta penuh dengan penumpang.",
            "Silakan minum segelas air matang."
        )
    ),

    Exercise(
        id = "u141_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia pandai menerapkan ilmu baru.",
        targetHanzi = "她 善于 运用 新 的 知识。",
        targetPinyin = "Tā shànyú yùnyòng xīn de zhīshi.",
        wordChips = listOf("的:de", "新:xīn", "知识。:zhīshi.", "她:Tā", "运用:yùnyòng", "善于:shànyú"),
        correctAnswer = "她,善于,运用,新,的,知识。",
        illustrationRes = 0,
        audioToSpeak = "她善于运用新的知识。"
    ),

    Exercise(
        id = "u141_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memanfaatkan waktu setiap hari dengan baik.",
        targetHanzi = "我们 要 好好 利用 每天 时间。",
        targetPinyin = "Wǒmen yào hǎohǎo lìyòng měitiān shíjiān.",
        wordChips = listOf("利用:lìyòng", "时间。:shíjiān.", "好好:hǎohǎo", "要:yào", "我们:Wǒmen", "每天:měitiān"),
        correctAnswer = "我们,要,好好,利用,每天,时间。",
        audioToSpeak = "我们要好好利用每天时间。"
    )
)
