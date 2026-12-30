package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage4Part1Exercises = listOf(
    Exercise(
        id = "u141_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请喝一杯开水。",
        targetPinyin = "Qǐng hē yībēi kāishuǐ.",
        targetTranslation = "Silakan minum segelas air matang.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喝:hē", "请:Qǐng", "开水。:kāishuǐ.", "一杯:yībēi"),
        correctAnswer = "请,喝,一杯,开水。",
        audioToSpeak = "请喝一杯开水。"
    ),
    Exercise(
        id = "u141_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "租房需要交押金。",
        targetPinyin = "Zūfáng xūyào jiāo yājīn.",
        targetTranslation = "Menyewa rumah perlu membayar uang jaminan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("押金。:yājīn.", "租房:Zūfáng", "交:jiāo", "需要:xūyào"),
        correctAnswer = "租房,需要,交,押金。",
        audioToSpeak = "租房需要交押金。"
    ),
    Exercise(
        id = "u141_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请喝一杯开水。",
        targetPinyin = "Qǐng hē yībēi kāishuǐ.",
        targetTranslation = "Silakan minum segelas air matang.",
        sentenceWithBlank = "____ 喝 一杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "开水。:kāishuǐ.", "喝:hē", "一杯:yībēi"),
        correctAnswer = "请,开水。",
        audioToSpeak = "请喝一杯开水。"
    ),
    Exercise(
        id = "u141_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "租房需要交押金。",
        targetPinyin = "Zūfáng xūyào jiāo yājīn.",
        targetTranslation = "Menyewa rumah perlu membayar uang jaminan.",
        sentenceWithBlank = "____ 需要 交 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("租房:Zūfáng", "押金。:yājīn.", "交:jiāo", "需要:xūyào"),
        correctAnswer = "租房,押金。",
        audioToSpeak = "租房需要交押金。"
    ),
    Exercise(
        id = "u141_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄金",
        targetPinyin = "huángjīn",
        targetTranslation = "emas",
        correctAnswer = "emas",
        audioToSpeak = "黄金",
        pictureOptions = listOf(
            PictureOption("u141_s4_p1_opt1_1", "emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u141_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u141_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u141_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        targetTranslation = "uang jaminan, deposit",
        correctAnswer = "uang jaminan, deposit",
        audioToSpeak = "押金",
        pictureOptions = listOf(
            PictureOption("u141_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u141_s4_p1_opt2_1", "uang jaminan, deposit", "", R.drawable.art_eval_trophy, true),
            PictureOption("u141_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u141_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开水",
        targetPinyin = "kāishuǐ",
        targetTranslation = "air mendidih, air matang",
        correctAnswer = "air mendidih, air matang",
        audioToSpeak = "开水",
        pictureOptions = listOf(
            PictureOption("u141_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s4_p1_q3_pc1_opt1", "air mendidih, air matang", "", R.drawable.art_food_water, true),
            PictureOption("u141_s4_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u141_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s4_p1_m3_1", "黄金", "huángjīn", "emas"),
            MatchPairItem("u141_s4_p1_m3_2", "押金", "yājīn", "uang jaminan, deposit"),
            MatchPairItem("u141_s4_p1_m3_3", "开水", "kāishuǐ", "air mendidih, air matang")
        )
    ),

    Exercise(
        id = "u141_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "emas",
        sentenceWithBlank = "黄金 (________)",
        targetHanzi = "黄金",
        targetPinyin = "huángjīn",
        correctAnswer = "huangjin",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "j", "i", "e", "o", "s", "t", "l"),
        audioToSpeak = "黄金"
    ),

    Exercise(
        id = "u141_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang jaminan, deposit",
        sentenceWithBlank = "押金 (________)",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        correctAnswer = "yajin",
        keyboardKeys = listOf("y", "a", "j", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "押金"
    ),

    Exercise(
        id = "u141_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 喝 一杯 开水。",
        targetPinyin = "Qǐng hē yībēi kāishuǐ.",
        targetTranslation = "Silakan minum segelas air matang.",
        correctAnswer = "Silakan minum segelas air matang.",
        audioToSpeak = "请喝一杯开水。",
        options = listOf(
            "Silakan minum segelas air matang.",
            "Di dalam gerbong kereta sangat bersih.",
            "Ayah membeli sebuah sepeda listrik.",
            "Gerbong kereta penuh dengan penumpang."
        )
    ),

    Exercise(
        id = "u141_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "租房 需要 交 押金。",
        targetPinyin = "Zūfáng xūyào jiāo yājīn.",
        targetTranslation = "Menyewa rumah perlu membayar uang jaminan.",
        correctAnswer = "Menyewa rumah perlu membayar uang jaminan.",
        illustrationRes = 0,
        audioToSpeak = "租房需要交押金。",
        options = listOf(
            "Menyewa rumah perlu membayar uang jaminan.",
            "Air matang di dalam gelas masih sangat panas.",
            "Pertandingan dibuka besok.",
            "Upacara pembukaannya sangat meriah."
        )
    ),

    Exercise(
        id = "u141_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan minum segelas air matang.",
        targetHanzi = "请 喝 一杯 开水。",
        targetPinyin = "Qǐng hē yībēi kāishuǐ.",
        wordChips = listOf("喝:hē", "请:Qǐng", "开水。:kāishuǐ.", "一杯:yībēi"),
        correctAnswer = "请,喝,一杯,开水。",
        illustrationRes = 0,
        audioToSpeak = "请喝一杯开水。"
    ),

    Exercise(
        id = "u141_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyewa rumah perlu membayar uang jaminan.",
        targetHanzi = "租房 需要 交 押金。",
        targetPinyin = "Zūfáng xūyào jiāo yājīn.",
        wordChips = listOf("押金。:yājīn.", "租房:Zūfáng", "交:jiāo", "需要:xūyào"),
        correctAnswer = "租房,需要,交,押金。",
        audioToSpeak = "租房需要交押金。"
    )
)

val bab141Stage4Part2Exercises = listOf(
    Exercise(
        id = "u141_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        targetTranslation = "uang jaminan, deposit",
        correctAnswer = "uang jaminan, deposit",
        audioToSpeak = "押金",
        pictureOptions = listOf(
            PictureOption("u141_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s4_p2_opt1_1", "uang jaminan, deposit", "", R.drawable.art_eval_trophy, true),
            PictureOption("u141_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u141_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开水",
        targetPinyin = "kāishuǐ",
        targetTranslation = "air mendidih, air matang",
        correctAnswer = "air mendidih, air matang",
        audioToSpeak = "开水",
        pictureOptions = listOf(
            PictureOption("u141_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u141_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s4_p2_opt2_1", "air mendidih, air matang", "", R.drawable.art_food_water, true),
            PictureOption("u141_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u141_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄金",
        targetPinyin = "huángjīn",
        targetTranslation = "emas",
        correctAnswer = "emas",
        audioToSpeak = "黄金",
        pictureOptions = listOf(
            PictureOption("u141_s4_p2_q3_pc1_opt1", "emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u141_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s4_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u141_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u141_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s4_p2_m3_1", "黄金", "huángjīn", "emas"),
            MatchPairItem("u141_s4_p2_m3_2", "押金", "yājīn", "uang jaminan, deposit"),
            MatchPairItem("u141_s4_p2_m3_3", "开水", "kāishuǐ", "air mendidih, air matang")
        )
    ),

    Exercise(
        id = "u141_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang jaminan, deposit",
        sentenceWithBlank = "押金 (________)",
        targetHanzi = "押金",
        targetPinyin = "yājīn",
        correctAnswer = "yajin",
        keyboardKeys = listOf("y", "a", "j", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "押金"
    ),

    Exercise(
        id = "u141_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mendidih, air matang",
        sentenceWithBlank = "开水 (________)",
        targetHanzi = "开水",
        targetPinyin = "kāishuǐ",
        correctAnswer = "kaishui",
        keyboardKeys = listOf("k", "a", "i", "s", "h", "u", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "开水"
    ),

    Exercise(
        id = "u141_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 黄金 戒指 非常 贵重。",
        targetPinyin = "Zhège huángjīn jièzhi fēicháng guìzhòng.",
        targetTranslation = "Cincin emas ini sangat berharga.",
        correctAnswer = "Cincin emas ini sangat berharga.",
        audioToSpeak = "这个黄金戒指非常贵重。",
        options = listOf(
            "Cincin emas ini sangat berharga.",
            "Ayah membeli sebuah sepeda listrik.",
            "Gerbong kereta penuh dengan penumpang.",
            "Silakan minum segelas air matang."
        )
    ),

    Exercise(
        id = "u141_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "杯子 里 开水 还 很 烫。",
        targetPinyin = "Bēizi lǐ kāishuǐ hái hěn tàng.",
        targetTranslation = "Air matang di dalam gelas masih sangat panas.",
        correctAnswer = "Air matang di dalam gelas masih sangat panas.",
        illustrationRes = 0,
        audioToSpeak = "杯子里开水还很烫。",
        options = listOf(
            "Air matang di dalam gelas masih sangat panas.",
            "Pertandingan dibuka besok.",
            "Upacara pembukaannya sangat meriah.",
            "Sekolah mengadakan rapat penting besok."
        )
    ),

    Exercise(
        id = "u141_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cincin emas ini sangat berharga.",
        targetHanzi = "这个 黄金 戒指 非常 贵重。",
        targetPinyin = "Zhège huángjīn jièzhi fēicháng guìzhòng.",
        wordChips = listOf("非常:fēicháng", "贵重。:guìzhòng.", "这个:Zhège", "黄金:huángjīn", "戒指:jièzhi"),
        correctAnswer = "这个,黄金,戒指,非常,贵重。",
        illustrationRes = 0,
        audioToSpeak = "这个黄金戒指非常贵重。"
    ),

    Exercise(
        id = "u141_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air matang di dalam gelas masih sangat panas.",
        targetHanzi = "杯子 里 开水 还 很 烫。",
        targetPinyin = "Bēizi lǐ kāishuǐ hái hěn tàng.",
        wordChips = listOf("还:hái", "烫。:tàng.", "很:hěn", "开水:kāishuǐ", "里:lǐ", "杯子:Bēizi"),
        correctAnswer = "杯子,里,开水,还,很,烫。",
        audioToSpeak = "杯子里开水还很烫。"
    )
)
