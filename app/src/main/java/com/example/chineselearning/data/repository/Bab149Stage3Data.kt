package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage3Part1Exercises = listOf(
    Exercise(
        id = "u149_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你说得有道理。",
        targetPinyin = "Nǐ shuō de yǒu dàolǐ.",
        targetTranslation = "Ucapanmu masuk akal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("道理。:dàolǐ.", "得:de", "说:shuō", "你:Nǐ", "有:yǒu"),
        correctAnswer = "你,说,得,有,道理。",
        audioToSpeak = "你说得有道理。"
    ),
    Exercise(
        id = "u149_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个概念很简单。",
        targetPinyin = "Zhège gàiniàn hěn jiǎndān.",
        targetTranslation = "Konsep ini sangat sederhana.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("概念:gàiniàn", "简单。:jiǎndān.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,概念,很,简单。",
        audioToSpeak = "这个概念很简单。"
    ),
    Exercise(
        id = "u149_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你说得有道理。",
        targetPinyin = "Nǐ shuō de yǒu dàolǐ.",
        targetTranslation = "Ucapanmu masuk akal.",
        sentenceWithBlank = "____ 说 得 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "道理。:dàolǐ.", "得:de", "说:shuō"),
        correctAnswer = "你,道理。",
        audioToSpeak = "你说得有道理。"
    ),
    Exercise(
        id = "u149_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个概念很简单。",
        targetPinyin = "Zhège gàiniàn hěn jiǎndān.",
        targetTranslation = "Konsep ini sangat sederhana.",
        sentenceWithBlank = "____ 概念 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "简单。:jiǎndān.", "概念:gàiniàn", "很:hěn"),
        correctAnswer = "这个,简单。",
        audioToSpeak = "这个概念很简单。"
    ),
    Exercise(
        id = "u149_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概念",
        targetPinyin = "gàiniàn",
        targetTranslation = "Konsep / pengertian",
        correctAnswer = "Konsep / pengertian",
        audioToSpeak = "概念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u149_s3_p1_opt1_1", "Konsep / pengertian", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u149_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u149_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        targetTranslation = "Pandangan / gagasan",
        correctAnswer = "Pandangan / gagasan",
        audioToSpeak = "观念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s3_p1_opt2_1", "Pandangan / gagasan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u149_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u149_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u149_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道理",
        targetPinyin = "dàolǐ",
        targetTranslation = "Prinsip / akal sehat",
        correctAnswer = "Prinsip / akal sehat",
        audioToSpeak = "道理",
        pictureOptions = listOf(
            PictureOption("u149_s3_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u149_s3_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u149_s3_p1_q3_pc1_opt4", "Prinsip / akal sehat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u149_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s3_p1_m3_1", "概念", "gàiniàn", "Konsep / pengertian"),
            MatchPairItem("u149_s3_p1_m3_2", "观念", "guānniàn", "Pandangan / gagasan"),
            MatchPairItem("u149_s3_p1_m3_3", "道理", "dàolǐ", "Prinsip / akal sehat")
        )
    ),

    Exercise(
        id = "u149_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Konsep / pengertian",
        sentenceWithBlank = "概念 (________)",
        targetHanzi = "概念",
        targetPinyin = "gàiniàn",
        correctAnswer = "gainian",
        keyboardKeys = listOf("g", "a", "i", "n", "e", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "概念"
    ),

    Exercise(
        id = "u149_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pandangan / gagasan",
        sentenceWithBlank = "观念 (________)",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        correctAnswer = "guannian",
        keyboardKeys = listOf("g", "u", "a", "n", "i", "e", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "观念"
    ),

    Exercise(
        id = "u149_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 说 得 有 道理。",
        targetPinyin = "Nǐ shuō de yǒu dàolǐ.",
        targetTranslation = "Ucapanmu masuk akal.",
        correctAnswer = "Ucapanmu masuk akal.",
        audioToSpeak = "你说得有道理。",
        options = listOf(
            "Ucapanmu masuk akal.",
            "Setelah berdiskusi kami menarik kesimpulan.",
            "Konsep ini sangat sederhana.",
            "Pandangan konsumsi anak muda sudah berubah."
        )
    ),

    Exercise(
        id = "u149_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 概念 很 简单。",
        targetPinyin = "Zhège gàiniàn hěn jiǎndān.",
        targetTranslation = "Konsep ini sangat sederhana.",
        correctAnswer = "Konsep ini sangat sederhana.",
        illustrationRes = 0,
        audioToSpeak = "这个概念很简单。",
        options = listOf(
            "Konsep ini sangat sederhana.",
            "Tolong ringkas garis besar artikelnya.",
            "Efeknya sangat jelas.",
            "Sebelum beli makanan harus cek kandungannya."
        )
    ),

    Exercise(
        id = "u149_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ucapanmu masuk akal.",
        targetHanzi = "你 说 得 有 道理。",
        targetPinyin = "Nǐ shuō de yǒu dàolǐ.",
        wordChips = listOf("道理。:dàolǐ.", "得:de", "说:shuō", "你:Nǐ", "有:yǒu"),
        correctAnswer = "你,说,得,有,道理。",
        illustrationRes = 0,
        audioToSpeak = "你说得有道理。"
    ),

    Exercise(
        id = "u149_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konsep ini sangat sederhana.",
        targetHanzi = "这个 概念 很 简单。",
        targetPinyin = "Zhège gàiniàn hěn jiǎndān.",
        wordChips = listOf("概念:gàiniàn", "简单。:jiǎndān.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,概念,很,简单。",
        audioToSpeak = "这个概念很简单。"
    )
)

val bab149Stage3Part2Exercises = listOf(
    Exercise(
        id = "u149_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        targetTranslation = "Pandangan / gagasan",
        correctAnswer = "Pandangan / gagasan",
        audioToSpeak = "观念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u149_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s3_p2_opt1_1", "Pandangan / gagasan", "", R.drawable.art_cal_today, true),
            PictureOption("u149_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u149_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道理",
        targetPinyin = "dàolǐ",
        targetTranslation = "Prinsip / akal sehat",
        correctAnswer = "Prinsip / akal sehat",
        audioToSpeak = "道理",
        pictureOptions = listOf(
            PictureOption("u149_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u149_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s3_p2_opt2_1", "Prinsip / akal sehat", "", R.drawable.art_edu_study, true),
            PictureOption("u149_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u149_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概念",
        targetPinyin = "gàiniàn",
        targetTranslation = "Konsep / pengertian",
        correctAnswer = "Konsep / pengertian",
        audioToSpeak = "概念",
        pictureOptions = listOf(
            PictureOption("u149_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u149_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u149_s3_p2_q3_pc1_opt4", "Konsep / pengertian", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u149_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u149_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s3_p2_m3_1", "概念", "gàiniàn", "Konsep / pengertian"),
            MatchPairItem("u149_s3_p2_m3_2", "观念", "guānniàn", "Pandangan / gagasan"),
            MatchPairItem("u149_s3_p2_m3_3", "道理", "dàolǐ", "Prinsip / akal sehat")
        )
    ),

    Exercise(
        id = "u149_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pandangan / gagasan",
        sentenceWithBlank = "观念 (________)",
        targetHanzi = "观念",
        targetPinyin = "guānniàn",
        correctAnswer = "guannian",
        keyboardKeys = listOf("g", "u", "a", "n", "i", "e", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "观念"
    ),

    Exercise(
        id = "u149_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Prinsip / akal sehat",
        sentenceWithBlank = "道理 (________)",
        targetHanzi = "道理",
        targetPinyin = "dàolǐ",
        correctAnswer = "daoli",
        keyboardKeys = listOf("d", "a", "o", "l", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "道理"
    ),

    Exercise(
        id = "u149_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 的 消费 观念 变 了。",
        targetPinyin = "Niánqīngrén de xiāofèi guānniàn biàn le.",
        targetTranslation = "Pandangan konsumsi anak muda sudah berubah.",
        correctAnswer = "Pandangan konsumsi anak muda sudah berubah.",
        audioToSpeak = "年轻人的消费观念变了。",
        options = listOf(
            "Pandangan konsumsi anak muda sudah berubah.",
            "Ucapanmu masuk akal.",
            "Konsep ini sangat sederhana.",
            "Guru menjelaskan prinsip yang sangat penting."
        )
    ),

    Exercise(
        id = "u149_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 讲了 很 重要 的 道理。",
        targetPinyin = "Lǎoshī jiǎngle hěn zhòngyào de dàolǐ.",
        targetTranslation = "Guru menjelaskan prinsip yang sangat penting.",
        correctAnswer = "Guru menjelaskan prinsip yang sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "老师讲了很重要的道理。",
        options = listOf(
            "Guru menjelaskan prinsip yang sangat penting.",
            "Efeknya sangat jelas.",
            "Sebelum beli makanan harus cek kandungannya.",
            "Kemajuannya sangat mencolok."
        )
    ),

    Exercise(
        id = "u149_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pandangan konsumsi anak muda sudah berubah.",
        targetHanzi = "年轻人 的 消费 观念 变 了。",
        targetPinyin = "Niánqīngrén de xiāofèi guānniàn biàn le.",
        wordChips = listOf("年轻人:Niánqīngrén", "变:biàn", "的:de", "消费:xiāofèi", "了。:le.", "观念:guānniàn"),
        correctAnswer = "年轻人,的,消费,观念,变,了。",
        illustrationRes = 0,
        audioToSpeak = "年轻人的消费观念变了。"
    ),

    Exercise(
        id = "u149_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menjelaskan prinsip yang sangat penting.",
        targetHanzi = "老师 讲了 很 重要 的 道理。",
        targetPinyin = "Lǎoshī jiǎngle hěn zhòngyào de dàolǐ.",
        wordChips = listOf("老师:Lǎoshī", "讲了:jiǎngle", "的:de", "重要:zhòngyào", "道理。:dàolǐ.", "很:hěn"),
        correctAnswer = "老师,讲了,很,重要,的,道理。",
        audioToSpeak = "老师讲了很重要的道理。"
    )
)
