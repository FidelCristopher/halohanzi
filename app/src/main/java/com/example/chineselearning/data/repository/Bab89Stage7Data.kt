package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage7Part1Exercises = listOf(
    Exercise(
        id = "u89_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍微等一会儿。",
        targetPinyin = "Qǐng shāowēi děng yí huìr.",
        targetTranslation = "Tolong tunggu sebentar saja.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("等:děng", "稍微:shāowēi", "请:Qǐng", "一:yí", "会儿。:huìr."),
        correctAnswer = "请,稍微,等,一,会儿。",
        audioToSpeak = "请稍微等一会儿。"
    ),
    Exercise(
        id = "u89_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是最关键的。",
        targetPinyin = "Zhè shì zuì guānjiàn de.",
        targetTranslation = "Ini yang paling krusial.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "是:shì", "最:zuì", "的。:de.", "关键:guānjiàn"),
        correctAnswer = "这,是,最,关键,的。",
        audioToSpeak = "这是最关键的。"
    ),
    Exercise(
        id = "u89_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍微等一会儿。",
        targetPinyin = "Qǐng shāowēi děng yí huìr.",
        targetTranslation = "Tolong tunggu sebentar saja.",
        sentenceWithBlank = "____ 稍微 等 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "会儿。:huìr.", "等:děng", "稍微:shāowēi"),
        correctAnswer = "请,会儿。",
        audioToSpeak = "请稍微等一会儿。"
    ),
    Exercise(
        id = "u89_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是最关键的。",
        targetPinyin = "Zhè shì zuì guānjiàn de.",
        targetTranslation = "Ini yang paling krusial.",
        sentenceWithBlank = "____ 是 最 关键 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的。:de.", "是:shì", "最:zuì"),
        correctAnswer = "这,的。",
        audioToSpeak = "这是最关键的。"
    ),
    Exercise(
        id = "u89_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍微",
        targetPinyin = "shāowēi",
        targetTranslation = "Sedikit / agak",
        correctAnswer = "Sedikit / agak",
        audioToSpeak = "稍微",
        pictureOptions = listOf(
            PictureOption("u89_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s7_p1_opt1_1", "Sedikit / agak", "", R.drawable.art_edu_school, true),
            PictureOption("u89_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u89_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        targetTranslation = "Kunci / krusial",
        correctAnswer = "Kunci / krusial",
        audioToSpeak = "关键",
        pictureOptions = listOf(
            PictureOption("u89_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u89_s7_p1_opt2_1", "Kunci / krusial", "", R.drawable.art_edu_classroom, true),
            PictureOption("u89_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u89_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u89_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s7_p1_m3_1", "稍微", "shāowēi", "Sedikit / agak"),
            MatchPairItem("u89_s7_p1_m3_2", "关键", "guānjiàn", "Kunci / krusial")
        )
    ),

    Exercise(
        id = "u89_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sedikit / agak",
        sentenceWithBlank = "稍微 (________)",
        targetHanzi = "稍微",
        targetPinyin = "shāowēi",
        correctAnswer = "shaowei",
        keyboardKeys = listOf("s", "h", "a", "o", "w", "e", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "稍微"
    ),

    Exercise(
        id = "u89_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kunci / krusial",
        sentenceWithBlank = "关键 (________)",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        correctAnswer = "guanjian",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "关键"
    ),

    Exercise(
        id = "u89_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍微 等 一 会儿。",
        targetPinyin = "Qǐng shāowēi děng yí huìr.",
        targetTranslation = "Tolong tunggu sebentar saja.",
        correctAnswer = "Tolong tunggu sebentar saja.",
        audioToSpeak = "请稍微等一会儿。",
        options = listOf(
            "Tolong tunggu sebentar saja.",
            "Setelah makan mari kita merapikan meja bersama.",
            "Tolong lap mejanya sampai bersih.",
            "Jangan buang sampah sembarangan."
        )
    ),

    Exercise(
        id = "u89_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 最 关键 的。",
        targetPinyin = "Zhè shì zuì guānjiàn de.",
        targetTranslation = "Ini yang paling krusial.",
        correctAnswer = "Ini yang paling krusial.",
        illustrationRes = 0,
        audioToSpeak = "这是最关键的。",
        options = listOf(
            "Ini yang paling krusial.",
            "Saya meneruskan pengumuman kepada semua orang.",
            "Tolong tunggu sebentar saja.",
            "Hari ini sedikit lebih sejuk daripada kemarin."
        )
    ),

    Exercise(
        id = "u89_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tunggu sebentar saja.",
        targetHanzi = "请 稍微 等 一 会儿。",
        targetPinyin = "Qǐng shāowēi děng yí huìr.",
        wordChips = listOf("等:děng", "稍微:shāowēi", "请:Qǐng", "一:yí", "会儿。:huìr."),
        correctAnswer = "请,稍微,等,一,会儿。",
        illustrationRes = 0,
        audioToSpeak = "请稍微等一会儿。"
    ),

    Exercise(
        id = "u89_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini yang paling krusial.",
        targetHanzi = "这 是 最 关键 的。",
        targetPinyin = "Zhè shì zuì guānjiàn de.",
        wordChips = listOf("这:Zhè", "是:shì", "最:zuì", "的。:de.", "关键:guānjiàn"),
        correctAnswer = "这,是,最,关键,的。",
        audioToSpeak = "这是最关键的。"
    )
)

val bab89Stage7Part2Exercises = listOf(
    Exercise(
        id = "u89_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        targetTranslation = "Kunci / krusial",
        correctAnswer = "Kunci / krusial",
        audioToSpeak = "关键",
        pictureOptions = listOf(
            PictureOption("u89_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u89_s7_p2_opt1_1", "Kunci / krusial", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u89_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍微",
        targetPinyin = "shāowēi",
        targetTranslation = "Sedikit / agak",
        correctAnswer = "Sedikit / agak",
        audioToSpeak = "稍微",
        pictureOptions = listOf(
            PictureOption("u89_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u89_s7_p2_q2_pc1_opt2", "Sedikit / agak", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u89_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s7_p2_m2_1", "稍微", "shāowēi", "Sedikit / agak"),
            MatchPairItem("u89_s7_p2_m2_2", "关键", "guānjiàn", "Kunci / krusial")
        )
    ),

    Exercise(
        id = "u89_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kunci / krusial",
        sentenceWithBlank = "关键 (________)",
        targetHanzi = "关键",
        targetPinyin = "guānjiàn",
        correctAnswer = "guanjian",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "关键"
    ),

    Exercise(
        id = "u89_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 比 昨天 稍微 凉快 一点。",
        targetPinyin = "Jīntiān bǐ zuótiān shāowēi liángkuai yìdiǎn.",
        targetTranslation = "Hari ini sedikit lebih sejuk daripada kemarin.",
        correctAnswer = "Hari ini sedikit lebih sejuk daripada kemarin.",
        audioToSpeak = "今天比昨天稍微凉快一点。",
        options = listOf(
            "Hari ini sedikit lebih sejuk daripada kemarin.",
            "Tolong lap mejanya sampai bersih.",
            "Jangan buang sampah sembarangan.",
            "Tolong masukkan sampah ke dalam tong."
        )
    ),

    Exercise(
        id = "u89_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保持 干净 是 家里 的 关键。",
        targetPinyin = "Bǎochí gānjìng shì jiālǐ de guānjiàn.",
        targetTranslation = "Menjaga kebersihan adalah kunci di rumah.",
        correctAnswer = "Menjaga kebersihan adalah kunci di rumah.",
        illustrationRes = 0,
        audioToSpeak = "保持干净是家里的关键。",
        options = listOf(
            "Menjaga kebersihan adalah kunci di rumah.",
            "Tolong tunggu sebentar saja.",
            "Ini yang paling krusial.",
            "Hari ini sedikit lebih sejuk daripada kemarin."
        )
    ),

    Exercise(
        id = "u89_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini sedikit lebih sejuk daripada kemarin.",
        targetHanzi = "今天 比 昨天 稍微 凉快 一点。",
        targetPinyin = "Jīntiān bǐ zuótiān shāowēi liángkuai yìdiǎn.",
        wordChips = listOf("一点。:yìdiǎn.", "比:bǐ", "凉快:liángkuai", "今天:Jīntiān", "稍微:shāowēi", "昨天:zuótiān"),
        correctAnswer = "今天,比,昨天,稍微,凉快,一点。",
        illustrationRes = 0,
        audioToSpeak = "今天比昨天稍微凉快一点。"
    ),

    Exercise(
        id = "u89_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kebersihan adalah kunci di rumah.",
        targetHanzi = "保持 干净 是 家里 的 关键。",
        targetPinyin = "Bǎochí gānjìng shì jiālǐ de guānjiàn.",
        wordChips = listOf("的:de", "保持:Bǎochí", "是:shì", "干净:gānjìng", "关键。:guānjiàn.", "家里:jiālǐ"),
        correctAnswer = "保持,干净,是,家里,的,关键。",
        audioToSpeak = "保持干净是家里的关键。"
    )
)
