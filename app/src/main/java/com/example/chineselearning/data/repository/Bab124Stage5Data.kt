package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage5Part1Exercises = listOf(
    Exercise(
        id = "u124_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有大型超市。",
        targetPinyin = "Zhèlǐ yǒu dàxíng chāoshì.",
        targetTranslation = "Di sini ada supermarket berskala besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "这里:Zhèlǐ", "大型:dàxíng", "超市。:chāoshì."),
        correctAnswer = "这里,有,大型,超市。",
        audioToSpeak = "这里有大型超市。"
    ),
    Exercise(
        id = "u124_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "五大于三。",
        targetPinyin = "Wǔ dàyú sān.",
        targetTranslation = "Lima lebih besar dari tiga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("五:Wǔ", "三。:sān.", "大于:dàyú"),
        correctAnswer = "五,大于,三。",
        audioToSpeak = "五大于三。"
    ),
    Exercise(
        id = "u124_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有大型超市。",
        targetPinyin = "Zhèlǐ yǒu dàxíng chāoshì.",
        targetTranslation = "Di sini ada supermarket berskala besar.",
        sentenceWithBlank = "____ 有 大型 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "超市。:chāoshì.", "有:yǒu", "大型:dàxíng"),
        correctAnswer = "这里,超市。",
        audioToSpeak = "这里有大型超市。"
    ),
    Exercise(
        id = "u124_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "五大于三。",
        targetPinyin = "Wǔ dàyú sān.",
        targetTranslation = "Lima lebih besar dari tiga.",
        sentenceWithBlank = "____ 大于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("五:Wǔ", "三。:sān.", "大于:dàyú", "有:yǒu"),
        correctAnswer = "五,三。",
        audioToSpeak = "五大于三。"
    ),
    Exercise(
        id = "u124_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大型",
        targetPinyin = "dàxíng",
        targetTranslation = "Skala besar",
        correctAnswer = "Skala besar",
        audioToSpeak = "大型",
        pictureOptions = listOf(
            PictureOption("u124_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u124_s5_p1_opt1_1", "Skala besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u124_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u124_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        targetTranslation = "Sangat besar",
        correctAnswer = "Sangat besar",
        audioToSpeak = "巨大",
        pictureOptions = listOf(
            PictureOption("u124_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u124_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u124_s5_p1_opt2_1", "Sangat besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u124_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u124_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大于",
        targetPinyin = "dàyú",
        targetTranslation = "Lebih besar dari",
        correctAnswer = "Lebih besar dari",
        audioToSpeak = "大于",
        pictureOptions = listOf(
            PictureOption("u124_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s5_p1_q3_pc1_opt3", "Lebih besar dari", "", R.drawable.art_work_gentleman, true),
            PictureOption("u124_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u124_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u124_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s5_p1_m3_1", "大型", "dàxíng", "Skala besar"),
            MatchPairItem("u124_s5_p1_m3_2", "巨大", "jùdà", "Sangat besar"),
            MatchPairItem("u124_s5_p1_m3_3", "大于", "dàyú", "Lebih besar dari")
        )
    ),

    Exercise(
        id = "u124_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Skala besar",
        sentenceWithBlank = "大型 (________)",
        targetHanzi = "大型",
        targetPinyin = "dàxíng",
        correctAnswer = "daxing",
        keyboardKeys = listOf("d", "a", "x", "i", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "大型"
    ),

    Exercise(
        id = "u124_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat besar",
        sentenceWithBlank = "巨大 (________)",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        correctAnswer = "juda",
        keyboardKeys = listOf("j", "u", "d", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "巨大"
    ),

    Exercise(
        id = "u124_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 大型 超市。",
        targetPinyin = "Zhèlǐ yǒu dàxíng chāoshì.",
        targetTranslation = "Di sini ada supermarket berskala besar.",
        correctAnswer = "Di sini ada supermarket berskala besar.",
        audioToSpeak = "这里有大型超市。",
        options = listOf(
            "Di sini ada supermarket berskala besar.",
            "Hari ini beli kopi gratis hadiah kue kecil.",
            "Saat ini kehidupan semakin baik.",
            "Saya selalu mengingat perkataanmu."
        )
    ),

    Exercise(
        id = "u124_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "五 大于 三。",
        targetPinyin = "Wǔ dàyú sān.",
        targetTranslation = "Lima lebih besar dari tiga.",
        correctAnswer = "Lima lebih besar dari tiga.",
        illustrationRes = 0,
        audioToSpeak = "五大于三。",
        options = listOf(
            "Lima lebih besar dari tiga.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar.",
            "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
            "Air sungai ini sangat dangkal."
        )
    ),

    Exercise(
        id = "u124_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada supermarket berskala besar.",
        targetHanzi = "这里 有 大型 超市。",
        targetPinyin = "Zhèlǐ yǒu dàxíng chāoshì.",
        wordChips = listOf("有:yǒu", "这里:Zhèlǐ", "大型:dàxíng", "超市。:chāoshì."),
        correctAnswer = "这里,有,大型,超市。",
        illustrationRes = 0,
        audioToSpeak = "这里有大型超市。"
    ),

    Exercise(
        id = "u124_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lima lebih besar dari tiga.",
        targetHanzi = "五 大于 三。",
        targetPinyin = "Wǔ dàyú sān.",
        wordChips = listOf("五:Wǔ", "三。:sān.", "大于:dàyú"),
        correctAnswer = "五,大于,三。",
        audioToSpeak = "五大于三。"
    )
)

val bab124Stage5Part2Exercises = listOf(
    Exercise(
        id = "u124_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        targetTranslation = "Sangat besar",
        correctAnswer = "Sangat besar",
        audioToSpeak = "巨大",
        pictureOptions = listOf(
            PictureOption("u124_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s5_p2_opt1_1", "Sangat besar", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u124_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大于",
        targetPinyin = "dàyú",
        targetTranslation = "Lebih besar dari",
        correctAnswer = "Lebih besar dari",
        audioToSpeak = "大于",
        pictureOptions = listOf(
            PictureOption("u124_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u124_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u124_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s5_p2_opt2_1", "Lebih besar dari", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u124_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大型",
        targetPinyin = "dàxíng",
        targetTranslation = "Skala besar",
        correctAnswer = "Skala besar",
        audioToSpeak = "大型",
        pictureOptions = listOf(
            PictureOption("u124_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u124_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u124_s5_p2_q3_pc1_opt3", "Skala besar", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u124_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s5_p2_m3_1", "大型", "dàxíng", "Skala besar"),
            MatchPairItem("u124_s5_p2_m3_2", "巨大", "jùdà", "Sangat besar"),
            MatchPairItem("u124_s5_p2_m3_3", "大于", "dàyú", "Lebih besar dari")
        )
    ),

    Exercise(
        id = "u124_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat besar",
        sentenceWithBlank = "巨大 (________)",
        targetHanzi = "巨大",
        targetPinyin = "jùdà",
        correctAnswer = "juda",
        keyboardKeys = listOf("j", "u", "d", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "巨大"
    ),

    Exercise(
        id = "u124_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lebih besar dari",
        sentenceWithBlank = "大于 (________)",
        targetHanzi = "大于",
        targetPinyin = "dàyú",
        correctAnswer = "dayu",
        keyboardKeys = listOf("d", "a", "y", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "大于"
    ),

    Exercise(
        id = "u124_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这几 年 家乡的 变化 非常 巨大。",
        targetPinyin = "Zhèjǐ nián jiāxiāngde biànhuà fēicháng jùdà.",
        targetTranslation = "Beberapa tahun ini perubahan kampung halaman sangat besar.",
        correctAnswer = "Beberapa tahun ini perubahan kampung halaman sangat besar.",
        audioToSpeak = "这几年家乡的变化非常巨大。",
        options = listOf(
            "Beberapa tahun ini perubahan kampung halaman sangat besar.",
            "Saat ini kehidupan semakin baik.",
            "Saya selalu mengingat perkataanmu.",
            "Kakek sering menceritakan kisah masa lalu kepada kami."
        )
    ),

    Exercise(
        id = "u124_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "广场 上 正在 举行 大型 演出。",
        targetPinyin = "Guǎngchǎng shàng zhèngzài jǔxíng dàxíng yǎnchū.",
        targetTranslation = "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
        correctAnswer = "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
        illustrationRes = 0,
        audioToSpeak = "广场上正在举行大型演出。",
        options = listOf(
            "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar.",
            "Air sungai ini sangat dangkal.",
            "Harap perhatikan setiap detail."
        )
    ),

    Exercise(
        id = "u124_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun ini perubahan kampung halaman sangat besar.",
        targetHanzi = "这几 年 家乡的 变化 非常 巨大。",
        targetPinyin = "Zhèjǐ nián jiāxiāngde biànhuà fēicháng jùdà.",
        wordChips = listOf("变化:biànhuà", "这几:Zhèjǐ", "巨大。:jùdà.", "非常:fēicháng", "家乡的:jiāxiāngde", "年:nián"),
        correctAnswer = "这几,年,家乡的,变化,非常,巨大。",
        illustrationRes = 0,
        audioToSpeak = "这几年家乡的变化非常巨大。"
    ),

    Exercise(
        id = "u124_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di alun-alun sedang berlangsung pertunjukan berskala besar.",
        targetHanzi = "广场 上 正在 举行 大型 演出。",
        targetPinyin = "Guǎngchǎng shàng zhèngzài jǔxíng dàxíng yǎnchū.",
        wordChips = listOf("正在:zhèngzài", "大型:dàxíng", "演出。:yǎnchū.", "上:shàng", "举行:jǔxíng", "广场:Guǎngchǎng"),
        correctAnswer = "广场,上,正在,举行,大型,演出。",
        audioToSpeak = "广场上正在举行大型演出。"
    )
)
