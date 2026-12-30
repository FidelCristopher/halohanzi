package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage3Part1Exercises = listOf(
    Exercise(
        id = "u62_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我通过考试了！",
        targetPinyin = "Wǒ tōngguò kǎoshì le!",
        targetTranslation = "Saya lulus ujian!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "通过:tōngguò", "了！:le!", "考试:kǎoshì"),
        correctAnswer = "我,通过,考试,了！",
        audioToSpeak = "我通过考试了！"
    ),
    Exercise(
        id = "u62_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的分数很高。",
        targetPinyin = "Tā de fēnshù hěn gāo.",
        targetTranslation = "Nilainya sangat tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("高。:gāo.", "很:hěn", "的:de", "他:Tā", "分数:fēnshù"),
        correctAnswer = "他,的,分数,很,高。",
        audioToSpeak = "他的分数很高。"
    ),
    Exercise(
        id = "u62_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我通过考试了！",
        targetPinyin = "Wǒ tōngguò kǎoshì le!",
        targetTranslation = "Saya lulus ujian!",
        sentenceWithBlank = "____ 通过 考试 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了！:le!", "通过:tōngguò", "考试:kǎoshì"),
        correctAnswer = "我,了！",
        audioToSpeak = "我通过考试了！"
    ),
    Exercise(
        id = "u62_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的分数很高。",
        targetPinyin = "Tā de fēnshù hěn gāo.",
        targetTranslation = "Nilainya sangat tinggi.",
        sentenceWithBlank = "____ 的 分数 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "高。:gāo.", "很:hěn", "的:de"),
        correctAnswer = "他,高。",
        audioToSpeak = "他的分数很高。"
    ),
    Exercise(
        id = "u62_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试题",
        targetPinyin = "shìtí",
        targetTranslation = "Soal ujian",
        correctAnswer = "Soal ujian",
        audioToSpeak = "试题",
        pictureOptions = listOf(
            PictureOption("u62_s3_p1_opt1_1", "Soal ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u62_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u62_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        targetTranslation = "Nilai / skor",
        correctAnswer = "Nilai / skor",
        audioToSpeak = "分数",
        pictureOptions = listOf(
            PictureOption("u62_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u62_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u62_s3_p1_opt2_1", "Nilai / skor", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u62_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通过",
        targetPinyin = "tōngguò",
        targetTranslation = "Lulus / melalui",
        correctAnswer = "Lulus / melalui",
        audioToSpeak = "通过",
        pictureOptions = listOf(
            PictureOption("u62_s3_p1_q3_pc1_opt4", "Lulus / melalui", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u62_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u62_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u62_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p1_m3_1", "试题", "shìtí", "Soal ujian"),
            MatchPairItem("u62_s3_p1_m3_2", "分数", "fēnshù", "Nilai / skor"),
            MatchPairItem("u62_s3_p1_m3_3", "通过", "tōngguò", "Lulus / melalui")
        )
    ),

    Exercise(
        id = "u62_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Soal ujian",
        sentenceWithBlank = "试题 (________)",
        targetHanzi = "试题",
        targetPinyin = "shìtí",
        correctAnswer = "shiti",
        keyboardKeys = listOf("s", "h", "i", "t", "a", "e", "o", "u", "n", "g", "l", "m"),
        audioToSpeak = "试题"
    ),

    Exercise(
        id = "u62_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nilai / skor",
        sentenceWithBlank = "分数 (________)",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        correctAnswer = "fenshu",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "分数"
    ),

    Exercise(
        id = "u62_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 通过 考试 了！",
        targetPinyin = "Wǒ tōngguò kǎoshì le!",
        targetTranslation = "Saya lulus ujian!",
        correctAnswer = "Saya lulus ujian!",
        audioToSpeak = "我通过考试了！",
        options = listOf(
            "Saya lulus ujian!",
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Nilainya sangat tinggi.",
            "Soal ujian kali ini tidak terlalu sulit."
        )
    ),

    Exercise(
        id = "u62_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 分数 很 高。",
        targetPinyin = "Tā de fēnshù hěn gāo.",
        targetTranslation = "Nilainya sangat tinggi.",
        correctAnswer = "Nilainya sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "他的分数很高。",
        options = listOf(
            "Nilainya sangat tinggi.",
            "Tolong tunjukkan kartu pelajar.",
            "Fakta membuktikan dia benar.",
            "Dia akhirnya mencapai targetnya sendiri."
        )
    ),

    Exercise(
        id = "u62_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lulus ujian!",
        targetHanzi = "我 通过 考试 了！",
        targetPinyin = "Wǒ tōngguò kǎoshì le!",
        wordChips = listOf("我:Wǒ", "通过:tōngguò", "了！:le!", "考试:kǎoshì"),
        correctAnswer = "我,通过,考试,了！",
        illustrationRes = 0,
        audioToSpeak = "我通过考试了！"
    ),

    Exercise(
        id = "u62_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilainya sangat tinggi.",
        targetHanzi = "他 的 分数 很 高。",
        targetPinyin = "Tā de fēnshù hěn gāo.",
        wordChips = listOf("高。:gāo.", "很:hěn", "的:de", "他:Tā", "分数:fēnshù"),
        correctAnswer = "他,的,分数,很,高。",
        audioToSpeak = "他的分数很高。"
    )
)

val bab62Stage3Part2Exercises = listOf(
    Exercise(
        id = "u62_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        targetTranslation = "Nilai / skor",
        correctAnswer = "Nilai / skor",
        audioToSpeak = "分数",
        pictureOptions = listOf(
            PictureOption("u62_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s3_p2_opt1_1", "Nilai / skor", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u62_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通过",
        targetPinyin = "tōngguò",
        targetTranslation = "Lulus / melalui",
        correctAnswer = "Lulus / melalui",
        audioToSpeak = "通过",
        pictureOptions = listOf(
            PictureOption("u62_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s3_p2_opt2_1", "Lulus / melalui", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u62_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u62_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试题",
        targetPinyin = "shìtí",
        targetTranslation = "Soal ujian",
        correctAnswer = "Soal ujian",
        audioToSpeak = "试题",
        pictureOptions = listOf(
            PictureOption("u62_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u62_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s3_p2_q3_pc1_opt1", "Soal ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u62_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s3_p2_m3_1", "试题", "shìtí", "Soal ujian"),
            MatchPairItem("u62_s3_p2_m3_2", "分数", "fēnshù", "Nilai / skor"),
            MatchPairItem("u62_s3_p2_m3_3", "通过", "tōngguò", "Lulus / melalui")
        )
    ),

    Exercise(
        id = "u62_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nilai / skor",
        sentenceWithBlank = "分数 (________)",
        targetHanzi = "分数",
        targetPinyin = "fēnshù",
        correctAnswer = "fenshu",
        keyboardKeys = listOf("f", "e", "n", "s", "h", "u", "a", "i", "o", "g", "t", "l"),
        audioToSpeak = "分数"
    ),

    Exercise(
        id = "u62_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lulus / melalui",
        sentenceWithBlank = "通过 (________)",
        targetHanzi = "通过",
        targetPinyin = "tōngguò",
        correctAnswer = "tongguo",
        keyboardKeys = listOf("t", "o", "n", "g", "u", "a", "e", "i", "h", "s", "l", "m"),
        audioToSpeak = "通过"
    ),

    Exercise(
        id = "u62_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 考试 试题 不 太 难。",
        targetPinyin = "Zhècì kǎoshì shìtí bú tài nán.",
        targetTranslation = "Soal ujian kali ini tidak terlalu sulit.",
        correctAnswer = "Soal ujian kali ini tidak terlalu sulit.",
        audioToSpeak = "这次考试试题不太难。",
        options = listOf(
            "Soal ujian kali ini tidak terlalu sulit.",
            "Saya lulus ujian!",
            "Nilainya sangat tinggi.",
            "Melalui kerja keras, dia mendapat nilai tinggi."
        )
    ),

    Exercise(
        id = "u62_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 努力， 他 考 了 高分。",
        targetPinyin = "Tōngguò nǔlì, tā kǎo le gāofēn.",
        targetTranslation = "Melalui kerja keras, dia mendapat nilai tinggi.",
        correctAnswer = "Melalui kerja keras, dia mendapat nilai tinggi.",
        illustrationRes = 0,
        audioToSpeak = "通过努力，他考了高分。",
        options = listOf(
            "Melalui kerja keras, dia mendapat nilai tinggi.",
            "Fakta membuktikan dia benar.",
            "Dia akhirnya mencapai targetnya sendiri.",
            "Saya perlu membuat surat keterangan belajar."
        )
    ),

    Exercise(
        id = "u62_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal ujian kali ini tidak terlalu sulit.",
        targetHanzi = "这次 考试 试题 不 太 难。",
        targetPinyin = "Zhècì kǎoshì shìtí bú tài nán.",
        wordChips = listOf("太:tài", "这次:Zhècì", "不:bú", "考试:kǎoshì", "难。:nán.", "试题:shìtí"),
        correctAnswer = "这次,考试,试题,不,太,难。",
        illustrationRes = 0,
        audioToSpeak = "这次考试试题不太难。"
    ),

    Exercise(
        id = "u62_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui kerja keras, dia mendapat nilai tinggi.",
        targetHanzi = "通过 努力， 他 考 了 高分。",
        targetPinyin = "Tōngguò nǔlì, tā kǎo le gāofēn.",
        wordChips = listOf("通过:Tōngguò", "努力，:nǔlì,", "考:kǎo", "了:le", "高分。:gāofēn.", "他:tā"),
        correctAnswer = "通过,努力，,他,考,了,高分。",
        audioToSpeak = "通过努力，他考了高分。"
    )
)
