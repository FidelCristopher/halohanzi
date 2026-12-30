package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage7Part1Exercises = listOf(
    Exercise(
        id = "u193_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "纪录片里介绍了草原上的狼",
        targetPinyin = "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng",
        targetTranslation = "Dokumenter itu memperkenalkan serigala di padang rumput.",
        dialogueSpeakerText = "心理热线帮助预防自杀悲剧",
        dialogueSpeakerPinyin = "Xīnlǐ rèxiàn bāngzhù yùfáng zìshā bēijù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("狼:láng", "了:le", "纪录片:Jìlùpiàn", "介绍:jièshào", "的:de", "上:shàng", "草原:cǎoyuán", "里:lǐ"),
        correctAnswer = "纪录片,里,介绍,了,草原,上,的,狼",
        audioToSpeak = "纪录片里介绍了草原上的狼"
    ),
    Exercise(
        id = "u193_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "心理热线帮助预防自杀悲剧",
        targetPinyin = "Xīnlǐ rèxiàn bāngzhù yùfáng zìshā bēijù",
        targetTranslation = "Hotline psikologi membantu mencegah tragedi bunuh diri.",
        dialogueSpeakerText = "纪录片里介绍了草原上的狼",
        dialogueSpeakerPinyin = "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("预防:yùfáng", "自杀:zìshā", "悲剧:bēijù", "热线:rèxiàn", "帮助:bāngzhù", "心理:Xīnlǐ"),
        correctAnswer = "心理,热线,帮助,预防,自杀,悲剧",
        audioToSpeak = "心理热线帮助预防自杀悲剧"
    ),
    Exercise(
        id = "u193_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "纪录片里介绍了草原上的狼",
        targetPinyin = "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng",
        targetTranslation = "Dokumenter itu memperkenalkan serigala di padang rumput.",
        sentenceWithBlank = "____ 里 介绍 了 草原 上 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("纪录片:Jìlùpiàn", "狼:láng", "了:le", "介绍:jièshào"),
        correctAnswer = "纪录片,狼",
        audioToSpeak = "纪录片里介绍了草原上的狼"
    ),
    Exercise(
        id = "u193_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "心理热线帮助预防自杀悲剧",
        targetPinyin = "Xīnlǐ rèxiàn bāngzhù yùfáng zìshā bēijù",
        targetTranslation = "Hotline psikologi membantu mencegah tragedi bunuh diri.",
        sentenceWithBlank = "____ 热线 帮助 预防 自杀 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("心理:Xīnlǐ", "悲剧:bēijù", "预防:yùfáng", "自杀:zìshā"),
        correctAnswer = "心理,悲剧",
        audioToSpeak = "心理热线帮助预防自杀悲剧"
    ),
    Exercise(
        id = "u193_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狼",
        targetPinyin = "láng",
        targetTranslation = "serigala",
        correctAnswer = "serigala",
        audioToSpeak = "狼",
        pictureOptions = listOf(
            PictureOption("u193_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s7_p1_opt1_1", "serigala", "", R.drawable.art_nature_bird, true),
            PictureOption("u193_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u193_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自杀",
        targetPinyin = "zìshā",
        targetTranslation = "bunuh diri",
        correctAnswer = "bunuh diri",
        audioToSpeak = "自杀",
        pictureOptions = listOf(
            PictureOption("u193_s7_p1_opt2_1", "bunuh diri", "", R.drawable.art_person_single, true),
            PictureOption("u193_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u193_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u193_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s7_p1_m3_1", "狼", "láng", "serigala"),
            MatchPairItem("u193_s7_p1_m3_2", "自杀", "zìshā", "bunuh diri")
        )
    ),

    Exercise(
        id = "u193_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serigala",
        sentenceWithBlank = "狼 (________)",
        targetHanzi = "狼",
        targetPinyin = "láng",
        correctAnswer = "lang",
        keyboardKeys = listOf("l", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "狼"
    ),

    Exercise(
        id = "u193_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunuh diri",
        sentenceWithBlank = "自杀 (________)",
        targetHanzi = "自杀",
        targetPinyin = "zìshā",
        correctAnswer = "zisha",
        keyboardKeys = listOf("z", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "自杀"
    ),

    Exercise(
        id = "u193_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "纪录片 里 介绍 了 草原 上 的 狼",
        targetPinyin = "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng",
        targetTranslation = "Dokumenter itu memperkenalkan serigala di padang rumput.",
        correctAnswer = "Dokumenter itu memperkenalkan serigala di padang rumput.",
        audioToSpeak = "纪录片里介绍了草原上的狼",
        options = listOf(
            "Dokumenter itu memperkenalkan serigala di padang rumput.",
            "Saat bermain ski harus jaga pusat keseimbangan tubuh.",
            "Porsi belanja daring dalam konsumsi semakin besar.",
            "Adat merayakan Imlek di berbagai daerah berbeda-beda."
        )
    ),

    Exercise(
        id = "u193_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "心理 热线 帮助 预防 自杀 悲剧",
        targetPinyin = "Xīnlǐ rèxiàn bāngzhù yùfáng zìshā bēijù",
        targetTranslation = "Hotline psikologi membantu mencegah tragedi bunuh diri.",
        correctAnswer = "Hotline psikologi membantu mencegah tragedi bunuh diri.",
        illustrationRes = 0,
        audioToSpeak = "心理热线帮助预防自杀悲剧",
        options = listOf(
            "Hotline psikologi membantu mencegah tragedi bunuh diri.",
            "Dia sangat ramah selalu mau membantu orang lain.",
            "Dokumenter itu memperkenalkan serigala di padang rumput.",
            "Serigala biasanya bekerja sama berkelompok saat berburu."
        )
    ),

    Exercise(
        id = "u193_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokumenter itu memperkenalkan serigala di padang rumput.",
        targetHanzi = "纪录片 里 介绍 了 草原 上 的 狼",
        targetPinyin = "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng",
        wordChips = listOf("狼:láng", "了:le", "纪录片:Jìlùpiàn", "介绍:jièshào", "的:de", "上:shàng", "草原:cǎoyuán", "里:lǐ"),
        correctAnswer = "纪录片,里,介绍,了,草原,上,的,狼",
        illustrationRes = 0,
        audioToSpeak = "纪录片里介绍了草原上的狼"
    ),

    Exercise(
        id = "u193_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hotline psikologi membantu mencegah tragedi bunuh diri.",
        targetHanzi = "心理 热线 帮助 预防 自杀 悲剧",
        targetPinyin = "Xīnlǐ rèxiàn bāngzhù yùfáng zìshā bēijù",
        wordChips = listOf("预防:yùfáng", "自杀:zìshā", "悲剧:bēijù", "热线:rèxiàn", "帮助:bāngzhù", "心理:Xīnlǐ"),
        correctAnswer = "心理,热线,帮助,预防,自杀,悲剧",
        audioToSpeak = "心理热线帮助预防自杀悲剧"
    )
)

val bab193Stage7Part2Exercises = listOf(
    Exercise(
        id = "u193_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自杀",
        targetPinyin = "zìshā",
        targetTranslation = "bunuh diri",
        correctAnswer = "bunuh diri",
        audioToSpeak = "自杀",
        pictureOptions = listOf(
            PictureOption("u193_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s7_p2_opt1_1", "bunuh diri", "", R.drawable.art_person_single, true),
            PictureOption("u193_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u193_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u193_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狼",
        targetPinyin = "láng",
        targetTranslation = "serigala",
        correctAnswer = "serigala",
        audioToSpeak = "狼",
        pictureOptions = listOf(
            PictureOption("u193_s7_p2_q2_pc1_opt2", "serigala", "", R.drawable.art_nature_bird, true),
            PictureOption("u193_s7_p2_q2_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s7_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s7_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u193_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s7_p2_m2_1", "狼", "láng", "serigala"),
            MatchPairItem("u193_s7_p2_m2_2", "自杀", "zìshā", "bunuh diri")
        )
    ),

    Exercise(
        id = "u193_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunuh diri",
        sentenceWithBlank = "自杀 (________)",
        targetHanzi = "自杀",
        targetPinyin = "zìshā",
        correctAnswer = "zisha",
        keyboardKeys = listOf("z", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "自杀"
    ),

    Exercise(
        id = "u193_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "狼 通常 是 集体 合作 捕猎 的",
        targetPinyin = "Láng tōngcháng shì jítǐ hézuò bǔliè de",
        targetTranslation = "Serigala biasanya bekerja sama berkelompok saat berburu.",
        correctAnswer = "Serigala biasanya bekerja sama berkelompok saat berburu.",
        audioToSpeak = "狼通常是集体合作捕猎的",
        options = listOf(
            "Serigala biasanya bekerja sama berkelompok saat berburu.",
            "Porsi belanja daring dalam konsumsi semakin besar.",
            "Adat merayakan Imlek di berbagai daerah berbeda-beda.",
            "Sebelum ada bukti jangan sembarangan menduga."
        )
    ),

    Exercise(
        id = "u193_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "关注 心理 健康 能 有效 降低 自杀 风险",
        targetPinyin = "Guānzhù xīnlǐ jiànkāng néng yǒuxiào jiàngdī zìshā fēngxiǎn",
        targetTranslation = "Peduli kesehatan mental efektif menurunkan risiko bunuh diri.",
        correctAnswer = "Peduli kesehatan mental efektif menurunkan risiko bunuh diri.",
        illustrationRes = 0,
        audioToSpeak = "关注心理健康能有效降低自杀风险",
        options = listOf(
            "Peduli kesehatan mental efektif menurunkan risiko bunuh diri.",
            "Dokumenter itu memperkenalkan serigala di padang rumput.",
            "Hotline psikologi membantu mencegah tragedi bunuh diri.",
            "Serigala biasanya bekerja sama berkelompok saat berburu."
        )
    ),

    Exercise(
        id = "u193_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Serigala biasanya bekerja sama berkelompok saat berburu.",
        targetHanzi = "狼 通常 是 集体 合作 捕猎 的",
        targetPinyin = "Láng tōngcháng shì jítǐ hézuò bǔliè de",
        wordChips = listOf("合作:hézuò", "通常:tōngcháng", "集体:jítǐ", "是:shì", "捕猎:bǔliè", "狼:Láng", "的:de"),
        correctAnswer = "狼,通常,是,集体,合作,捕猎,的",
        illustrationRes = 0,
        audioToSpeak = "狼通常是集体合作捕猎的"
    ),

    Exercise(
        id = "u193_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Peduli kesehatan mental efektif menurunkan risiko bunuh diri.",
        targetHanzi = "关注 心理 健康 能 有效 降低 自杀 风险",
        targetPinyin = "Guānzhù xīnlǐ jiànkāng néng yǒuxiào jiàngdī zìshā fēngxiǎn",
        wordChips = listOf("健康:jiànkāng", "能:néng", "降低:jiàngdī", "心理:xīnlǐ", "有效:yǒuxiào", "风险:fēngxiǎn", "关注:Guānzhù", "自杀:zìshā"),
        correctAnswer = "关注,心理,健康,能,有效,降低,自杀,风险",
        audioToSpeak = "关注心理健康能有效降低自杀风险"
    )
)
