package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage3Part1Exercises = listOf(
    Exercise(
        id = "u145_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "红苹果很甜。",
        targetPinyin = "Hóng píngguǒ hěn tián.",
        targetTranslation = "Apel merah sangat manis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("甜。:tián.", "很:hěn", "红:Hóng", "苹果:píngguǒ"),
        correctAnswer = "红,苹果,很,甜。",
        audioToSpeak = "红苹果很甜。"
    ),
    Exercise(
        id = "u145_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈买了黄瓜。",
        targetPinyin = "Māma mǎi le huángguā.",
        targetTranslation = "Ibu membeli timun.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("买:mǎi", "妈妈:Māma", "了:le", "黄瓜。:huángguā."),
        correctAnswer = "妈妈,买,了,黄瓜。",
        audioToSpeak = "妈妈买了黄瓜。"
    ),
    Exercise(
        id = "u145_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "红苹果很甜。",
        targetPinyin = "Hóng píngguǒ hěn tián.",
        targetTranslation = "Apel merah sangat manis.",
        sentenceWithBlank = "____ 苹果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("红:Hóng", "甜。:tián.", "很:hěn", "苹果:píngguǒ"),
        correctAnswer = "红,甜。",
        audioToSpeak = "红苹果很甜。"
    ),
    Exercise(
        id = "u145_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈买了黄瓜。",
        targetPinyin = "Māma mǎi le huángguā.",
        targetTranslation = "Ibu membeli timun.",
        sentenceWithBlank = "____ 买 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "黄瓜。:huángguā.", "买:mǎi", "了:le"),
        correctAnswer = "妈妈,黄瓜。",
        audioToSpeak = "妈妈买了黄瓜。"
    ),
    Exercise(
        id = "u145_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红",
        targetPinyin = "hóng",
        targetTranslation = "merah",
        correctAnswer = "merah",
        audioToSpeak = "红",
        pictureOptions = listOf(
            PictureOption("u145_s3_p1_opt1_1", "merah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u145_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u145_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        targetTranslation = "ungu",
        correctAnswer = "ungu",
        audioToSpeak = "紫",
        pictureOptions = listOf(
            PictureOption("u145_s3_p1_opt2_1", "ungu", "", R.drawable.art_rel_couple, true),
            PictureOption("u145_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u145_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄瓜",
        targetPinyin = "huángguā",
        targetTranslation = "timun",
        correctAnswer = "timun",
        audioToSpeak = "黄瓜",
        pictureOptions = listOf(
            PictureOption("u145_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s3_p1_q3_pc1_opt4", "timun", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u145_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s3_p1_m3_1", "红", "hóng", "merah"),
            MatchPairItem("u145_s3_p1_m3_2", "紫", "zǐ", "ungu"),
            MatchPairItem("u145_s3_p1_m3_3", "黄瓜", "huángguā", "timun")
        )
    ),

    Exercise(
        id = "u145_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merah",
        sentenceWithBlank = "红 (________)",
        targetHanzi = "红",
        targetPinyin = "hóng",
        correctAnswer = "hong",
        keyboardKeys = listOf("h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l", "m"),
        audioToSpeak = "红"
    ),

    Exercise(
        id = "u145_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ungu",
        sentenceWithBlank = "紫 (________)",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "紫"
    ),

    Exercise(
        id = "u145_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "红 苹果 很 甜。",
        targetPinyin = "Hóng píngguǒ hěn tián.",
        targetTranslation = "Apel merah sangat manis.",
        correctAnswer = "Apel merah sangat manis.",
        audioToSpeak = "红苹果很甜。",
        options = listOf(
            "Apel merah sangat manis.",
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Ibu membeli timun.",
            "Di kebun mekar banyak bunga ungu."
        )
    ),

    Exercise(
        id = "u145_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 买 了 黄瓜。",
        targetPinyin = "Māma mǎi le huángguā.",
        targetTranslation = "Ibu membeli timun.",
        correctAnswer = "Ibu membeli timun.",
        illustrationRes = 0,
        audioToSpeak = "妈妈买了黄瓜。",
        options = listOf(
            "Ibu membeli timun.",
            "Di atas meja ada debu.",
            "Rona wajahmu hari ini kurang baik.",
            "Dia suka memakai jaket berwarna abu-abu."
        )
    ),

    Exercise(
        id = "u145_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apel merah sangat manis.",
        targetHanzi = "红 苹果 很 甜。",
        targetPinyin = "Hóng píngguǒ hěn tián.",
        wordChips = listOf("甜。:tián.", "很:hěn", "红:Hóng", "苹果:píngguǒ"),
        correctAnswer = "红,苹果,很,甜。",
        illustrationRes = 0,
        audioToSpeak = "红苹果很甜。"
    ),

    Exercise(
        id = "u145_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membeli timun.",
        targetHanzi = "妈妈 买 了 黄瓜。",
        targetPinyin = "Māma mǎi le huángguā.",
        wordChips = listOf("买:mǎi", "妈妈:Māma", "了:le", "黄瓜。:huángguā."),
        correctAnswer = "妈妈,买,了,黄瓜。",
        audioToSpeak = "妈妈买了黄瓜。"
    )
)

val bab145Stage3Part2Exercises = listOf(
    Exercise(
        id = "u145_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        targetTranslation = "ungu",
        correctAnswer = "ungu",
        audioToSpeak = "紫",
        pictureOptions = listOf(
            PictureOption("u145_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u145_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u145_s3_p2_opt1_1", "ungu", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u145_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄瓜",
        targetPinyin = "huángguā",
        targetTranslation = "timun",
        correctAnswer = "timun",
        audioToSpeak = "黄瓜",
        pictureOptions = listOf(
            PictureOption("u145_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s3_p2_opt2_1", "timun", "", R.drawable.art_med_healthy, true),
            PictureOption("u145_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u145_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红",
        targetPinyin = "hóng",
        targetTranslation = "merah",
        correctAnswer = "merah",
        audioToSpeak = "红",
        pictureOptions = listOf(
            PictureOption("u145_s3_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s3_p2_q3_pc1_opt2", "merah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u145_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u145_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s3_p2_m3_1", "红", "hóng", "merah"),
            MatchPairItem("u145_s3_p2_m3_2", "紫", "zǐ", "ungu"),
            MatchPairItem("u145_s3_p2_m3_3", "黄瓜", "huángguā", "timun")
        )
    ),

    Exercise(
        id = "u145_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ungu",
        sentenceWithBlank = "紫 (________)",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "紫"
    ),

    Exercise(
        id = "u145_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timun",
        sentenceWithBlank = "黄瓜 (________)",
        targetHanzi = "黄瓜",
        targetPinyin = "huángguā",
        correctAnswer = "huanggua",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l", "m"),
        audioToSpeak = "黄瓜"
    ),

    Exercise(
        id = "u145_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "花园 里 开 很多 紫 花。",
        targetPinyin = "Huāyuán lǐ kāi hěnduō zǐ huā.",
        targetTranslation = "Di kebun mekar banyak bunga ungu.",
        correctAnswer = "Di kebun mekar banyak bunga ungu.",
        audioToSpeak = "花园里开很多紫花。",
        options = listOf(
            "Di kebun mekar banyak bunga ungu.",
            "Apel merah sangat manis.",
            "Ibu membeli timun.",
            "Makan timun dingin di musim panas sangat segar."
        )
    ),

    Exercise(
        id = "u145_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 吃 凉 黄瓜 很 舒服。",
        targetPinyin = "Xiàtiān chī liáng huángguā hěn shūfu.",
        targetTranslation = "Makan timun dingin di musim panas sangat segar.",
        correctAnswer = "Makan timun dingin di musim panas sangat segar.",
        illustrationRes = 0,
        audioToSpeak = "夏天吃凉黄瓜很舒服。",
        options = listOf(
            "Makan timun dingin di musim panas sangat segar.",
            "Rona wajahmu hari ini kurang baik.",
            "Dia suka memakai jaket berwarna abu-abu.",
            "Setelah beristirahat rona wajahnya membaik."
        )
    ),

    Exercise(
        id = "u145_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kebun mekar banyak bunga ungu.",
        targetHanzi = "花园 里 开 很多 紫 花。",
        targetPinyin = "Huāyuán lǐ kāi hěnduō zǐ huā.",
        wordChips = listOf("很多:hěnduō", "花园:Huāyuán", "开:kāi", "里:lǐ", "花。:huā.", "紫:zǐ"),
        correctAnswer = "花园,里,开,很多,紫,花。",
        illustrationRes = 0,
        audioToSpeak = "花园里开很多紫花。"
    ),

    Exercise(
        id = "u145_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makan timun dingin di musim panas sangat segar.",
        targetHanzi = "夏天 吃 凉 黄瓜 很 舒服。",
        targetPinyin = "Xiàtiān chī liáng huángguā hěn shūfu.",
        wordChips = listOf("很:hěn", "黄瓜:huángguā", "夏天:Xiàtiān", "凉:liáng", "吃:chī", "舒服。:shūfu."),
        correctAnswer = "夏天,吃,凉,黄瓜,很,舒服。",
        audioToSpeak = "夏天吃凉黄瓜很舒服。"
    )
)
