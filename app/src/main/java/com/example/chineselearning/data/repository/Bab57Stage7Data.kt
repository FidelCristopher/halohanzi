package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage7Part1Exercises = listOf(
    Exercise(
        id = "u57_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谁在敲门？",
        targetPinyin = "Shéi zài qiāo mén?",
        targetTranslation = "Siapa yang sedang mengetuk pintu?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("敲:qiāo", "在:zài", "谁:Shéi", "门？:mén?"),
        correctAnswer = "谁,在,敲,门？",
        audioToSpeak = "谁在敲门？"
    ),
    Exercise(
        id = "u57_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要乱扔东西。",
        targetPinyin = "Búyào luàn rēng dōngxi.",
        targetTranslation = "Jangan membuang barang sembarangan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("扔:rēng", "不要:Búyào", "东西。:dōngxi.", "乱:luàn"),
        correctAnswer = "不要,乱,扔,东西。",
        audioToSpeak = "不要乱扔东西。"
    ),
    Exercise(
        id = "u57_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谁在敲门？",
        targetPinyin = "Shéi zài qiāo mén?",
        targetTranslation = "Siapa yang sedang mengetuk pintu?",
        sentenceWithBlank = "____ 在 敲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谁:Shéi", "门？:mén?", "敲:qiāo", "在:zài"),
        correctAnswer = "谁,门？",
        audioToSpeak = "谁在敲门？"
    ),
    Exercise(
        id = "u57_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要乱扔东西。",
        targetPinyin = "Búyào luàn rēng dōngxi.",
        targetTranslation = "Jangan membuang barang sembarangan.",
        sentenceWithBlank = "____ 乱 扔 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "东西。:dōngxi.", "扔:rēng", "乱:luàn"),
        correctAnswer = "不要,东西。",
        audioToSpeak = "不要乱扔东西。"
    ),
    Exercise(
        id = "u57_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敲",
        targetPinyin = "qiāo",
        targetTranslation = "Mengetuk",
        correctAnswer = "Mengetuk",
        audioToSpeak = "敲",
        pictureOptions = listOf(
            PictureOption("u57_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u57_s7_p1_opt1_1", "Mengetuk", "", R.drawable.art_fam_home, true),
            PictureOption("u57_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u57_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        targetTranslation = "Melempar / membuang",
        correctAnswer = "Melempar / membuang",
        audioToSpeak = "扔",
        pictureOptions = listOf(
            PictureOption("u57_s7_p1_opt2_1", "Melempar / membuang", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u57_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u57_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u57_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u57_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s7_p1_m3_1", "敲", "qiāo", "Mengetuk"),
            MatchPairItem("u57_s7_p1_m3_2", "扔", "rēng", "Melempar / membuang")
        )
    ),

    Exercise(
        id = "u57_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengetuk",
        sentenceWithBlank = "敲 (________)",
        targetHanzi = "敲",
        targetPinyin = "qiāo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "敲"
    ),

    Exercise(
        id = "u57_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melempar / membuang",
        sentenceWithBlank = "扔 (________)",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        correctAnswer = "reng",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "扔"
    ),

    Exercise(
        id = "u57_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谁 在 敲 门？",
        targetPinyin = "Shéi zài qiāo mén?",
        targetTranslation = "Siapa yang sedang mengetuk pintu?",
        correctAnswer = "Siapa yang sedang mengetuk pintu?",
        audioToSpeak = "谁在敲门？",
        options = listOf(
            "Siapa yang sedang mengetuk pintu?",
            "Saya sering menggunakan ponsel untuk menghubungi teman.",
            "Saya sangat mengenal tempat ini.",
            "Kesannya sangat baik."
        )
    ),

    Exercise(
        id = "u57_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 乱 扔 东西。",
        targetPinyin = "Búyào luàn rēng dōngxi.",
        targetTranslation = "Jangan membuang barang sembarangan.",
        correctAnswer = "Jangan membuang barang sembarangan.",
        illustrationRes = 0,
        audioToSpeak = "不要乱扔东西。",
        options = listOf(
            "Jangan membuang barang sembarangan.",
            "Dia agak pemalu saat berbicara.",
            "Siapa yang sedang mengetuk pintu?",
            "Masuk kamar tolong ketuk pintu dulu."
        )
    ),

    Exercise(
        id = "u57_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa yang sedang mengetuk pintu?",
        targetHanzi = "谁 在 敲 门？",
        targetPinyin = "Shéi zài qiāo mén?",
        wordChips = listOf("敲:qiāo", "在:zài", "谁:Shéi", "门？:mén?"),
        correctAnswer = "谁,在,敲,门？",
        illustrationRes = 0,
        audioToSpeak = "谁在敲门？"
    ),

    Exercise(
        id = "u57_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan membuang barang sembarangan.",
        targetHanzi = "不要 乱 扔 东西。",
        targetPinyin = "Búyào luàn rēng dōngxi.",
        wordChips = listOf("扔:rēng", "不要:Búyào", "东西。:dōngxi.", "乱:luàn"),
        correctAnswer = "不要,乱,扔,东西。",
        audioToSpeak = "不要乱扔东西。"
    )
)

val bab57Stage7Part2Exercises = listOf(
    Exercise(
        id = "u57_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        targetTranslation = "Melempar / membuang",
        correctAnswer = "Melempar / membuang",
        audioToSpeak = "扔",
        pictureOptions = listOf(
            PictureOption("u57_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u57_s7_p2_opt1_1", "Melempar / membuang", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u57_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u57_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敲",
        targetPinyin = "qiāo",
        targetTranslation = "Mengetuk",
        correctAnswer = "Mengetuk",
        audioToSpeak = "敲",
        pictureOptions = listOf(
            PictureOption("u57_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u57_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s7_p2_q2_pc1_opt1", "Mengetuk", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u57_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s7_p2_m2_1", "敲", "qiāo", "Mengetuk"),
            MatchPairItem("u57_s7_p2_m2_2", "扔", "rēng", "Melempar / membuang")
        )
    ),

    Exercise(
        id = "u57_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melempar / membuang",
        sentenceWithBlank = "扔 (________)",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        correctAnswer = "reng",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "扔"
    ),

    Exercise(
        id = "u57_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进 房间 请 先 敲 门。",
        targetPinyin = "Jìn fángjiān qǐng xiān qiāo mén.",
        targetTranslation = "Masuk kamar tolong ketuk pintu dulu.",
        correctAnswer = "Masuk kamar tolong ketuk pintu dulu.",
        audioToSpeak = "进房间请先敲门。",
        options = listOf(
            "Masuk kamar tolong ketuk pintu dulu.",
            "Saya sangat mengenal tempat ini.",
            "Kesannya sangat baik.",
            "Kita harus mendengarkan perkataan pihak lain."
        )
    ),

    Exercise(
        id = "u57_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "旧 纸 可以 扔 了。",
        targetPinyin = "Jiù zhǐ kěyǐ rēng le.",
        targetTranslation = "Kertas lama boleh dibuang saja.",
        correctAnswer = "Kertas lama boleh dibuang saja.",
        illustrationRes = 0,
        audioToSpeak = "旧纸可以扔了。",
        options = listOf(
            "Kertas lama boleh dibuang saja.",
            "Siapa yang sedang mengetuk pintu?",
            "Jangan membuang barang sembarangan.",
            "Masuk kamar tolong ketuk pintu dulu."
        )
    ),

    Exercise(
        id = "u57_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masuk kamar tolong ketuk pintu dulu.",
        targetHanzi = "进 房间 请 先 敲 门。",
        targetPinyin = "Jìn fángjiān qǐng xiān qiāo mén.",
        wordChips = listOf("房间:fángjiān", "请:qǐng", "敲:qiāo", "进:Jìn", "门。:mén.", "先:xiān"),
        correctAnswer = "进,房间,请,先,敲,门。",
        illustrationRes = 0,
        audioToSpeak = "进房间请先敲门。"
    ),

    Exercise(
        id = "u57_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas lama boleh dibuang saja.",
        targetHanzi = "旧 纸 可以 扔 了。",
        targetPinyin = "Jiù zhǐ kěyǐ rēng le.",
        wordChips = listOf("纸:zhǐ", "了。:le.", "可以:kěyǐ", "扔:rēng", "旧:Jiù"),
        correctAnswer = "旧,纸,可以,扔,了。",
        audioToSpeak = "旧纸可以扔了。"
    )
)
