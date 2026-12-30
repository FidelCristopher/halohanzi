package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage1Part1Exercises = listOf(
    Exercise(
        id = "u72_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个价钱很便宜。",
        targetPinyin = "Zhège jiàqián hěn piányi.",
        targetTranslation = "Harga ini sangat murah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("价钱:jiàqián", "便宜。:piányi.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,价钱,很,便宜。",
        audioToSpeak = "这个价钱很便宜。"
    ),
    Exercise(
        id = "u72_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈给我零花钱。",
        targetPinyin = "Māma gěi wǒ línghuāqián.",
        targetTranslation = "Ibu memberi saya uang saku.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妈妈:Māma", "零花钱。:línghuāqián.", "我:wǒ", "给:gěi"),
        correctAnswer = "妈妈,给,我,零花钱。",
        audioToSpeak = "妈妈给我零花钱。"
    ),
    Exercise(
        id = "u72_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个价钱很便宜。",
        targetPinyin = "Zhège jiàqián hěn piányi.",
        targetTranslation = "Harga ini sangat murah.",
        sentenceWithBlank = "____ 价钱 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "便宜。:piányi.", "价钱:jiàqián", "很:hěn"),
        correctAnswer = "这个,便宜。",
        audioToSpeak = "这个价钱很便宜。"
    ),
    Exercise(
        id = "u72_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈给我零花钱。",
        targetPinyin = "Māma gěi wǒ línghuāqián.",
        targetTranslation = "Ibu memberi saya uang saku.",
        sentenceWithBlank = "____ 给 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "零花钱。:línghuāqián.", "我:wǒ", "给:gěi"),
        correctAnswer = "妈妈,零花钱。",
        audioToSpeak = "妈妈给我零花钱。"
    ),
    Exercise(
        id = "u72_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价钱",
        targetPinyin = "jiàqián",
        targetTranslation = "Harga",
        correctAnswer = "Harga",
        audioToSpeak = "价钱",
        pictureOptions = listOf(
            PictureOption("u72_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u72_s1_p1_opt1_1", "Harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u72_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u72_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        targetTranslation = "Uang saku",
        correctAnswer = "Uang saku",
        audioToSpeak = "零花钱",
        pictureOptions = listOf(
            PictureOption("u72_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u72_s1_p1_opt2_1", "Uang saku", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u72_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学费",
        targetPinyin = "xuéfèi",
        targetTranslation = "Biaya pendidikan / SPP",
        correctAnswer = "Biaya pendidikan / SPP",
        audioToSpeak = "学费",
        pictureOptions = listOf(
            PictureOption("u72_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u72_s1_p1_q3_pc1_opt3", "Biaya pendidikan / SPP", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u72_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p1_m3_1", "价钱", "jiàqián", "Harga"),
            MatchPairItem("u72_s1_p1_m3_2", "零花钱", "línghuāqián", "Uang saku"),
            MatchPairItem("u72_s1_p1_m3_3", "学费", "xuéfèi", "Biaya pendidikan / SPP")
        )
    ),

    Exercise(
        id = "u72_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga",
        sentenceWithBlank = "价钱 (________)",
        targetHanzi = "价钱",
        targetPinyin = "jiàqián",
        correctAnswer = "jiaqian",
        keyboardKeys = listOf("j", "i", "a", "q", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "价钱"
    ),

    Exercise(
        id = "u72_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang saku",
        sentenceWithBlank = "零花钱 (________)",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        correctAnswer = "linghuaqian",
        keyboardKeys = listOf("l", "i", "n", "g", "h", "u", "a", "q", "e", "o", "s", "t"),
        audioToSpeak = "零花钱"
    ),

    Exercise(
        id = "u72_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 价钱 很 便宜。",
        targetPinyin = "Zhège jiàqián hěn piányi.",
        targetTranslation = "Harga ini sangat murah.",
        correctAnswer = "Harga ini sangat murah.",
        audioToSpeak = "这个价钱很便宜。",
        options = listOf(
            "Harga ini sangat murah.",
            "Silakan pindai kode QR untuk membayar.",
            "Jangan memboroskan makanan.",
            "Jawabanmu sangat akurat."
        )
    ),

    Exercise(
        id = "u72_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 给 我 零花钱。",
        targetPinyin = "Māma gěi wǒ línghuāqián.",
        targetTranslation = "Ibu memberi saya uang saku.",
        correctAnswer = "Ibu memberi saya uang saku.",
        illustrationRes = 0,
        audioToSpeak = "妈妈给我零花钱。",
        options = listOf(
            "Ibu memberi saya uang saku.",
            "Jawabanmu sangat akurat.",
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Dia meraih nilai yang bagus."
        )
    ),

    Exercise(
        id = "u72_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga ini sangat murah.",
        targetHanzi = "这个 价钱 很 便宜。",
        targetPinyin = "Zhège jiàqián hěn piányi.",
        wordChips = listOf("价钱:jiàqián", "便宜。:piányi.", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,价钱,很,便宜。",
        illustrationRes = 0,
        audioToSpeak = "这个价钱很便宜。"
    ),

    Exercise(
        id = "u72_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu memberi saya uang saku.",
        targetHanzi = "妈妈 给 我 零花钱。",
        targetPinyin = "Māma gěi wǒ línghuāqián.",
        wordChips = listOf("妈妈:Māma", "零花钱。:línghuāqián.", "我:wǒ", "给:gěi"),
        correctAnswer = "妈妈,给,我,零花钱。",
        audioToSpeak = "妈妈给我零花钱。"
    )
)

val bab72Stage1Part2Exercises = listOf(
    Exercise(
        id = "u72_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        targetTranslation = "Uang saku",
        correctAnswer = "Uang saku",
        audioToSpeak = "零花钱",
        pictureOptions = listOf(
            PictureOption("u72_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u72_s1_p2_opt1_1", "Uang saku", "", R.drawable.art_yuan_currency, true),
            PictureOption("u72_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u72_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学费",
        targetPinyin = "xuéfèi",
        targetTranslation = "Biaya pendidikan / SPP",
        correctAnswer = "Biaya pendidikan / SPP",
        audioToSpeak = "学费",
        pictureOptions = listOf(
            PictureOption("u72_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s1_p2_opt2_1", "Biaya pendidikan / SPP", "", R.drawable.art_edu_study, true),
            PictureOption("u72_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u72_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价钱",
        targetPinyin = "jiàqián",
        targetTranslation = "Harga",
        correctAnswer = "Harga",
        audioToSpeak = "价钱",
        pictureOptions = listOf(
            PictureOption("u72_s1_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u72_s1_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u72_s1_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u72_s1_p2_q3_pc1_opt1", "Harga", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u72_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s1_p2_m3_1", "价钱", "jiàqián", "Harga"),
            MatchPairItem("u72_s1_p2_m3_2", "零花钱", "línghuāqián", "Uang saku"),
            MatchPairItem("u72_s1_p2_m3_3", "学费", "xuéfèi", "Biaya pendidikan / SPP")
        )
    ),

    Exercise(
        id = "u72_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uang saku",
        sentenceWithBlank = "零花钱 (________)",
        targetHanzi = "零花钱",
        targetPinyin = "línghuāqián",
        correctAnswer = "linghuaqian",
        keyboardKeys = listOf("l", "i", "n", "g", "h", "u", "a", "q", "e", "o", "s", "t"),
        audioToSpeak = "零花钱"
    ),

    Exercise(
        id = "u72_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biaya pendidikan / SPP",
        sentenceWithBlank = "学费 (________)",
        targetHanzi = "学费",
        targetPinyin = "xuéfèi",
        correctAnswer = "xuefei",
        keyboardKeys = listOf("x", "u", "e", "f", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "学费"
    ),

    Exercise(
        id = "u72_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 大学 的 学费 涨 了。",
        targetPinyin = "Jīnnián dàxué de xuéfèi zhǎng le.",
        targetTranslation = "Biaya kuliah tahun ini naik.",
        correctAnswer = "Biaya kuliah tahun ini naik.",
        audioToSpeak = "今年大学的学费涨了。",
        options = listOf(
            "Biaya kuliah tahun ini naik.",
            "Jangan memboroskan makanan.",
            "Jawabanmu sangat akurat.",
            "Kita seharusnya tidak memboroskan waktu dan uang."
        )
    ),

    Exercise(
        id = "u72_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 零花钱 存 在 银行。",
        targetPinyin = "Wǒ bǎ línghuāqián cún zài yínháng.",
        targetTranslation = "Saya menabung uang saku di bank.",
        correctAnswer = "Saya menabung uang saku di bank.",
        illustrationRes = 0,
        audioToSpeak = "我把零花钱存在银行。",
        options = listOf(
            "Saya menabung uang saku di bank.",
            "Kita seharusnya tidak memboroskan waktu dan uang.",
            "Dia meraih nilai yang bagus.",
            "Tolong percepat kecepatannya."
        )
    ),

    Exercise(
        id = "u72_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biaya kuliah tahun ini naik.",
        targetHanzi = "今年 大学 的 学费 涨 了。",
        targetPinyin = "Jīnnián dàxué de xuéfèi zhǎng le.",
        wordChips = listOf("今年:Jīnnián", "学费:xuéfèi", "涨:zhǎng", "大学:dàxué", "了。:le.", "的:de"),
        correctAnswer = "今年,大学,的,学费,涨,了。",
        illustrationRes = 0,
        audioToSpeak = "今年大学的学费涨了。"
    ),

    Exercise(
        id = "u72_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menabung uang saku di bank.",
        targetHanzi = "我 把 零花钱 存 在 银行。",
        targetPinyin = "Wǒ bǎ línghuāqián cún zài yínháng.",
        wordChips = listOf("存:cún", "银行。:yínháng.", "在:zài", "把:bǎ", "我:Wǒ", "零花钱:línghuāqián"),
        correctAnswer = "我,把,零花钱,存,在,银行。",
        audioToSpeak = "我把零花钱存在银行。"
    )
)
