package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage3Part1Exercises = listOf(
    Exercise(
        id = "u108_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的手机丢失了。",
        targetPinyin = "Wǒde shǒujī diūshī le.",
        targetTranslation = "Ponselku hilang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我的:Wǒde", "手机:shǒujī", "了。:le.", "丢失:diūshī"),
        correctAnswer = "我的,手机,丢失,了。",
        audioToSpeak = "我的手机丢失了。"
    ),
    Exercise(
        id = "u108_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "云慢慢消失了。",
        targetPinyin = "Yún mànmàn xiāoshī le.",
        targetTranslation = "Awan perlahan menghilang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("慢慢:mànmàn", "云:Yún", "消失:xiāoshī", "了。:le."),
        correctAnswer = "云,慢慢,消失,了。",
        audioToSpeak = "云慢慢消失了。"
    ),
    Exercise(
        id = "u108_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的手机丢失了。",
        targetPinyin = "Wǒde shǒujī diūshī le.",
        targetTranslation = "Ponselku hilang.",
        sentenceWithBlank = "____ 手机 丢失 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "了。:le.", "手机:shǒujī", "丢失:diūshī"),
        correctAnswer = "我的,了。",
        audioToSpeak = "我的手机丢失了。"
    ),
    Exercise(
        id = "u108_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "云慢慢消失了。",
        targetPinyin = "Yún mànmàn xiāoshī le.",
        targetTranslation = "Awan perlahan menghilang.",
        sentenceWithBlank = "____ 慢慢 消失 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("云:Yún", "了。:le.", "慢慢:mànmàn", "消失:xiāoshī"),
        correctAnswer = "云,了。",
        audioToSpeak = "云慢慢消失了。"
    ),
    Exercise(
        id = "u108_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢失",
        targetPinyin = "diūshī",
        targetTranslation = "Hilang / kehilangan",
        correctAnswer = "Hilang / kehilangan",
        audioToSpeak = "丢失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s3_p1_opt1_1", "Hilang / kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u108_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u108_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        targetTranslation = "Menghilang / lenyap",
        correctAnswer = "Menghilang / lenyap",
        audioToSpeak = "消失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s3_p1_opt2_1", "Menghilang / lenyap", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u108_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损失",
        targetPinyin = "sǔnshī",
        targetTranslation = "Kerugian / kehilangan",
        correctAnswer = "Kerugian / kehilangan",
        audioToSpeak = "损失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p1_q3_pc1_opt1", "Kerugian / kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s3_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u108_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p1_m3_1", "丢失", "diūshī", "Hilang / kehilangan"),
            MatchPairItem("u108_s3_p1_m3_2", "消失", "xiāoshī", "Menghilang / lenyap"),
            MatchPairItem("u108_s3_p1_m3_3", "损失", "sǔnshī", "Kerugian / kehilangan")
        )
    ),

    Exercise(
        id = "u108_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hilang / kehilangan",
        sentenceWithBlank = "丢失 (________)",
        targetHanzi = "丢失",
        targetPinyin = "diūshī",
        correctAnswer = "diushi",
        keyboardKeys = listOf("d", "i", "u", "s", "h", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "丢失"
    ),

    Exercise(
        id = "u108_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghilang / lenyap",
        sentenceWithBlank = "消失 (________)",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "消失"
    ),

    Exercise(
        id = "u108_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 手机 丢失 了。",
        targetPinyin = "Wǒde shǒujī diūshī le.",
        targetTranslation = "Ponselku hilang.",
        correctAnswer = "Ponselku hilang.",
        audioToSpeak = "我的手机丢失了。",
        options = listOf(
            "Ponselku hilang.",
            "Melewatkan kesempatan ini sungguh sangat disayangkan.",
            "Awan perlahan menghilang.",
            "Hujan deras kali ini menyebabkan banyak kerugian."
        )
    ),

    Exercise(
        id = "u108_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "云 慢慢 消失 了。",
        targetPinyin = "Yún mànmàn xiāoshī le.",
        targetTranslation = "Awan perlahan menghilang.",
        correctAnswer = "Awan perlahan menghilang.",
        illustrationRes = 0,
        audioToSpeak = "云慢慢消失了。",
        options = listOf(
            "Awan perlahan menghilang.",
            "Ini adalah kesalahanku.",
            "Meskipun hujan, aku tetap pergi.",
            "Dalam bekerja harus berusaha menghindari kesalahan."
        )
    ),

    Exercise(
        id = "u108_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponselku hilang.",
        targetHanzi = "我的 手机 丢失 了。",
        targetPinyin = "Wǒde shǒujī diūshī le.",
        wordChips = listOf("我的:Wǒde", "手机:shǒujī", "了。:le.", "丢失:diūshī"),
        correctAnswer = "我的,手机,丢失,了。",
        illustrationRes = 0,
        audioToSpeak = "我的手机丢失了。"
    ),

    Exercise(
        id = "u108_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan perlahan menghilang.",
        targetHanzi = "云 慢慢 消失 了。",
        targetPinyin = "Yún mànmàn xiāoshī le.",
        wordChips = listOf("慢慢:mànmàn", "云:Yún", "消失:xiāoshī", "了。:le."),
        correctAnswer = "云,慢慢,消失,了。",
        audioToSpeak = "云慢慢消失了。"
    )
)

val bab108Stage3Part2Exercises = listOf(
    Exercise(
        id = "u108_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        targetTranslation = "Menghilang / lenyap",
        correctAnswer = "Menghilang / lenyap",
        audioToSpeak = "消失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p2_opt1_1", "Menghilang / lenyap", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u108_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u108_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u108_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损失",
        targetPinyin = "sǔnshī",
        targetTranslation = "Kerugian / kehilangan",
        correctAnswer = "Kerugian / kehilangan",
        audioToSpeak = "损失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s3_p2_opt2_1", "Kerugian / kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u108_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢失",
        targetPinyin = "diūshī",
        targetTranslation = "Hilang / kehilangan",
        correctAnswer = "Hilang / kehilangan",
        audioToSpeak = "丢失",
        pictureOptions = listOf(
            PictureOption("u108_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u108_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s3_p2_q3_pc1_opt3", "Hilang / kehilangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u108_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p2_m3_1", "丢失", "diūshī", "Hilang / kehilangan"),
            MatchPairItem("u108_s3_p2_m3_2", "消失", "xiāoshī", "Menghilang / lenyap"),
            MatchPairItem("u108_s3_p2_m3_3", "损失", "sǔnshī", "Kerugian / kehilangan")
        )
    ),

    Exercise(
        id = "u108_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghilang / lenyap",
        sentenceWithBlank = "消失 (________)",
        targetHanzi = "消失",
        targetPinyin = "xiāoshī",
        correctAnswer = "xiaoshi",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "消失"
    ),

    Exercise(
        id = "u108_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerugian / kehilangan",
        sentenceWithBlank = "损失 (________)",
        targetHanzi = "损失",
        targetPinyin = "sǔnshī",
        correctAnswer = "sunshi",
        keyboardKeys = listOf("s", "u", "n", "h", "i", "a", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "损失"
    ),

    Exercise(
        id = "u108_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 大雨 造成 了 很多 损失。",
        targetPinyin = "Zhècì dàyǔ zàochéng le hěnduō sǔnshī.",
        targetTranslation = "Hujan deras kali ini menyebabkan banyak kerugian.",
        correctAnswer = "Hujan deras kali ini menyebabkan banyak kerugian.",
        audioToSpeak = "这次大雨造成了很多损失。",
        options = listOf(
            "Hujan deras kali ini menyebabkan banyak kerugian.",
            "Ponselku hilang.",
            "Awan perlahan menghilang.",
            "Jika kehilangan paspor, harus segera dicari."
        )
    ),

    Exercise(
        id = "u108_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 丢失 护照， 要 马上去 找。",
        targetPinyin = "Rúguǒ diūshī hùzhào, yào mǎshàngqù zhǎo.",
        targetTranslation = "Jika kehilangan paspor, harus segera dicari.",
        correctAnswer = "Jika kehilangan paspor, harus segera dicari.",
        illustrationRes = 0,
        audioToSpeak = "如果丢失护照，要马上去找。",
        options = listOf(
            "Jika kehilangan paspor, harus segera dicari.",
            "Meskipun hujan, aku tetap pergi.",
            "Dalam bekerja harus berusaha menghindari kesalahan.",
            "Sekalipun sangat sulit, kami tidak akan menyerah."
        )
    ),

    Exercise(
        id = "u108_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan deras kali ini menyebabkan banyak kerugian.",
        targetHanzi = "这次 大雨 造成 了 很多 损失。",
        targetPinyin = "Zhècì dàyǔ zàochéng le hěnduō sǔnshī.",
        wordChips = listOf("造成:zàochéng", "很多:hěnduō", "大雨:dàyǔ", "损失。:sǔnshī.", "这次:Zhècì", "了:le"),
        correctAnswer = "这次,大雨,造成,了,很多,损失。",
        illustrationRes = 0,
        audioToSpeak = "这次大雨造成了很多损失。"
    ),

    Exercise(
        id = "u108_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika kehilangan paspor, harus segera dicari.",
        targetHanzi = "如果 丢失 护照， 要 马上去 找。",
        targetPinyin = "Rúguǒ diūshī hùzhào, yào mǎshàngqù zhǎo.",
        wordChips = listOf("丢失:diūshī", "如果:Rúguǒ", "要:yào", "护照，:hùzhào,", "找。:zhǎo.", "马上去:mǎshàngqù"),
        correctAnswer = "如果,丢失,护照，,要,马上去,找。",
        audioToSpeak = "如果丢失护照，要马上去找。"
    )
)
