package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage4Part1Exercises = listOf(
    Exercise(
        id = "u147_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "文章结构很清楚。",
        targetPinyin = "Wénzhāng jiégòu hěn qīngchu.",
        targetTranslation = "Struktur artikelnya sangat jelas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "结构:jiégòu", "文章:Wénzhāng", "清楚。:qīngchu."),
        correctAnswer = "文章,结构,很,清楚。",
        audioToSpeak = "文章结构很清楚。"
    ),
    Exercise(
        id = "u147_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请做好记录。",
        targetPinyin = "Qǐng zuòhǎo jìlù.",
        targetTranslation = "Tolong buat catatan dengan baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("做好:zuòhǎo", "请:Qǐng", "记录。:jìlù."),
        correctAnswer = "请,做好,记录。",
        audioToSpeak = "请做好记录。"
    ),
    Exercise(
        id = "u147_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "文章结构很清楚。",
        targetPinyin = "Wénzhāng jiégòu hěn qīngchu.",
        targetTranslation = "Struktur artikelnya sangat jelas.",
        sentenceWithBlank = "____ 结构 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("文章:Wénzhāng", "清楚。:qīngchu.", "很:hěn", "结构:jiégòu"),
        correctAnswer = "文章,清楚。",
        audioToSpeak = "文章结构很清楚。"
    ),
    Exercise(
        id = "u147_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请做好记录。",
        targetPinyin = "Qǐng zuòhǎo jìlù.",
        targetTranslation = "Tolong buat catatan dengan baik.",
        sentenceWithBlank = "____ 做好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "记录。:jìlù.", "做好:zuòhǎo", "很:hěn"),
        correctAnswer = "请,记录。",
        audioToSpeak = "请做好记录。"
    ),
    Exercise(
        id = "u147_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结构",
        targetPinyin = "jiégòu",
        targetTranslation = "Struktur",
        correctAnswer = "Struktur",
        audioToSpeak = "结构",
        pictureOptions = listOf(
            PictureOption("u147_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u147_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s4_p1_opt1_1", "Struktur", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u147_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        targetTranslation = "Membentuk / komposisi",
        correctAnswer = "Membentuk / komposisi",
        audioToSpeak = "构成",
        pictureOptions = listOf(
            PictureOption("u147_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u147_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u147_s4_p1_opt2_1", "Membentuk / komposisi", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u147_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记录",
        targetPinyin = "jìlù",
        targetTranslation = "Mencatat / catatan",
        correctAnswer = "Mencatat / catatan",
        audioToSpeak = "记录",
        pictureOptions = listOf(
            PictureOption("u147_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s4_p1_q3_pc1_opt1", "Mencatat / catatan", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u147_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s4_p1_m3_1", "结构", "jiégòu", "Struktur"),
            MatchPairItem("u147_s4_p1_m3_2", "构成", "gòuchéng", "Membentuk / komposisi"),
            MatchPairItem("u147_s4_p1_m3_3", "记录", "jìlù", "Mencatat / catatan")
        )
    ),

    Exercise(
        id = "u147_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Struktur",
        sentenceWithBlank = "结构 (________)",
        targetHanzi = "结构",
        targetPinyin = "jiégòu",
        correctAnswer = "jiegou",
        keyboardKeys = listOf("j", "i", "e", "g", "o", "u", "a", "n", "h", "s", "t", "l"),
        audioToSpeak = "结构"
    ),

    Exercise(
        id = "u147_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membentuk / komposisi",
        sentenceWithBlank = "构成 (________)",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        correctAnswer = "goucheng",
        keyboardKeys = listOf("g", "o", "u", "c", "h", "e", "n", "a", "i", "s", "t", "l"),
        audioToSpeak = "构成"
    ),

    Exercise(
        id = "u147_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文章 结构 很 清楚。",
        targetPinyin = "Wénzhāng jiégòu hěn qīngchu.",
        targetTranslation = "Struktur artikelnya sangat jelas.",
        correctAnswer = "Struktur artikelnya sangat jelas.",
        audioToSpeak = "文章结构很清楚。",
        options = listOf(
            "Struktur artikelnya sangat jelas.",
            "Saya berbicara mewakili semua orang.",
            "Data menunjukkan situasinya sedang membaik.",
            "Buket bunga ini mewakili ketulusan saya."
        )
    ),

    Exercise(
        id = "u147_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 做好 记录。",
        targetPinyin = "Qǐng zuòhǎo jìlù.",
        targetTranslation = "Tolong buat catatan dengan baik.",
        correctAnswer = "Tolong buat catatan dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "请做好记录。",
        options = listOf(
            "Tolong buat catatan dengan baik.",
            "Saya memakai buku catatan untuk mencatat inspirasi.",
            "Ini sangat diperlukan.",
            "Hari ini adalah hari istimewa."
        )
    ),

    Exercise(
        id = "u147_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Struktur artikelnya sangat jelas.",
        targetHanzi = "文章 结构 很 清楚。",
        targetPinyin = "Wénzhāng jiégòu hěn qīngchu.",
        wordChips = listOf("很:hěn", "结构:jiégòu", "文章:Wénzhāng", "清楚。:qīngchu."),
        correctAnswer = "文章,结构,很,清楚。",
        illustrationRes = 0,
        audioToSpeak = "文章结构很清楚。"
    ),

    Exercise(
        id = "u147_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buat catatan dengan baik.",
        targetHanzi = "请 做好 记录。",
        targetPinyin = "Qǐng zuòhǎo jìlù.",
        wordChips = listOf("做好:zuòhǎo", "请:Qǐng", "记录。:jìlù."),
        correctAnswer = "请,做好,记录。",
        audioToSpeak = "请做好记录。"
    )
)

val bab147Stage4Part2Exercises = listOf(
    Exercise(
        id = "u147_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        targetTranslation = "Membentuk / komposisi",
        correctAnswer = "Membentuk / komposisi",
        audioToSpeak = "构成",
        pictureOptions = listOf(
            PictureOption("u147_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s4_p2_opt1_1", "Membentuk / komposisi", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u147_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记录",
        targetPinyin = "jìlù",
        targetTranslation = "Mencatat / catatan",
        correctAnswer = "Mencatat / catatan",
        audioToSpeak = "记录",
        pictureOptions = listOf(
            PictureOption("u147_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s4_p2_opt2_1", "Mencatat / catatan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u147_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u147_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结构",
        targetPinyin = "jiégòu",
        targetTranslation = "Struktur",
        correctAnswer = "Struktur",
        audioToSpeak = "结构",
        pictureOptions = listOf(
            PictureOption("u147_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u147_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s4_p2_q3_pc1_opt4", "Struktur", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u147_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s4_p2_m3_1", "结构", "jiégòu", "Struktur"),
            MatchPairItem("u147_s4_p2_m3_2", "构成", "gòuchéng", "Membentuk / komposisi"),
            MatchPairItem("u147_s4_p2_m3_3", "记录", "jìlù", "Mencatat / catatan")
        )
    ),

    Exercise(
        id = "u147_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membentuk / komposisi",
        sentenceWithBlank = "构成 (________)",
        targetHanzi = "构成",
        targetPinyin = "gòuchéng",
        correctAnswer = "goucheng",
        keyboardKeys = listOf("g", "o", "u", "c", "h", "e", "n", "a", "i", "s", "t", "l"),
        audioToSpeak = "构成"
    ),

    Exercise(
        id = "u147_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencatat / catatan",
        sentenceWithBlank = "记录 (________)",
        targetHanzi = "记录",
        targetPinyin = "jìlù",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "记录"
    ),

    Exercise(
        id = "u147_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 几 部分 构成 了 整体。",
        targetPinyin = "Zhè jǐ bùfen gòuchéng le zhěngtǐ.",
        targetTranslation = "Beberapa bagian ini membentuk kesatuan.",
        correctAnswer = "Beberapa bagian ini membentuk kesatuan.",
        audioToSpeak = "这几部分构成了整体。",
        options = listOf(
            "Beberapa bagian ini membentuk kesatuan.",
            "Data menunjukkan situasinya sedang membaik.",
            "Buket bunga ini mewakili ketulusan saya.",
            "Struktur artikelnya sangat jelas."
        )
    ),

    Exercise(
        id = "u147_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 用 笔记本 记录 灵感。",
        targetPinyin = "Wǒ yòng bǐjìběn jìlù línggǎn.",
        targetTranslation = "Saya memakai buku catatan untuk mencatat inspirasi.",
        correctAnswer = "Saya memakai buku catatan untuk mencatat inspirasi.",
        illustrationRes = 0,
        audioToSpeak = "我用笔记本记录灵感。",
        options = listOf(
            "Saya memakai buku catatan untuk mencatat inspirasi.",
            "Ini sangat diperlukan.",
            "Hari ini adalah hari istimewa.",
            "Banyak membaca sangat bermanfaat bagi kita."
        )
    ),

    Exercise(
        id = "u147_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa bagian ini membentuk kesatuan.",
        targetHanzi = "这 几 部分 构成 了 整体。",
        targetPinyin = "Zhè jǐ bùfen gòuchéng le zhěngtǐ.",
        wordChips = listOf("整体。:zhěngtǐ.", "这:Zhè", "构成:gòuchéng", "了:le", "部分:bùfen", "几:jǐ"),
        correctAnswer = "这,几,部分,构成,了,整体。",
        illustrationRes = 0,
        audioToSpeak = "这几部分构成了整体。"
    ),

    Exercise(
        id = "u147_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memakai buku catatan untuk mencatat inspirasi.",
        targetHanzi = "我 用 笔记本 记录 灵感。",
        targetPinyin = "Wǒ yòng bǐjìběn jìlù línggǎn.",
        wordChips = listOf("我:Wǒ", "记录:jìlù", "笔记本:bǐjìběn", "用:yòng", "灵感。:línggǎn."),
        correctAnswer = "我,用,笔记本,记录,灵感。",
        audioToSpeak = "我用笔记本记录灵感。"
    )
)
