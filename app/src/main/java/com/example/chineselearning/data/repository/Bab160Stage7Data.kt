package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage7Part1Exercises = listOf(
    Exercise(
        id = "u160_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动促进身体健康。",
        targetPinyin = "Yùndòng cùjìn shēntǐ jiànkāng.",
        targetTranslation = "Olahraga mendorong kesehatan tubuh.",
        dialogueSpeakerText = "旅游增进我们友谊。",
        dialogueSpeakerPinyin = "Lǚyóu zēngjìn wǒmen yǒuyì.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("促进:cùjìn", "身体:shēntǐ", "运动:Yùndòng", "健康。:jiànkāng."),
        correctAnswer = "运动,促进,身体,健康。",
        audioToSpeak = "运动促进身体健康。"
    ),
    Exercise(
        id = "u160_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "旅游增进我们友谊。",
        targetPinyin = "Lǚyóu zēngjìn wǒmen yǒuyì.",
        targetTranslation = "Berwisata mempererat persahabatan kita.",
        dialogueSpeakerText = "运动促进身体健康。",
        dialogueSpeakerPinyin = "Yùndòng cùjìn shēntǐ jiànkāng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("增进:zēngjìn", "我们:wǒmen", "旅游:Lǚyóu", "友谊。:yǒuyì."),
        correctAnswer = "旅游,增进,我们,友谊。",
        audioToSpeak = "旅游增进我们友谊。"
    ),
    Exercise(
        id = "u160_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动促进身体健康。",
        targetPinyin = "Yùndòng cùjìn shēntǐ jiànkāng.",
        targetTranslation = "Olahraga mendorong kesehatan tubuh.",
        sentenceWithBlank = "____ 促进 身体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动:Yùndòng", "健康。:jiànkāng.", "促进:cùjìn", "身体:shēntǐ"),
        correctAnswer = "运动,健康。",
        audioToSpeak = "运动促进身体健康。"
    ),
    Exercise(
        id = "u160_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "旅游增进我们友谊。",
        targetPinyin = "Lǚyóu zēngjìn wǒmen yǒuyì.",
        targetTranslation = "Berwisata mempererat persahabatan kita.",
        sentenceWithBlank = "____ 增进 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("旅游:Lǚyóu", "友谊。:yǒuyì.", "增进:zēngjìn", "我们:wǒmen"),
        correctAnswer = "旅游,友谊。",
        audioToSpeak = "旅游增进我们友谊。"
    ),
    Exercise(
        id = "u160_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促进",
        targetPinyin = "cùjìn",
        targetTranslation = "Mendorong / memajukan",
        correctAnswer = "Mendorong / memajukan",
        audioToSpeak = "促进",
        pictureOptions = listOf(
            PictureOption("u160_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u160_s7_p1_opt1_1", "Mendorong / memajukan", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u160_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        targetTranslation = "Meningkatkan / mempererat",
        correctAnswer = "Meningkatkan / mempererat",
        audioToSpeak = "增进",
        pictureOptions = listOf(
            PictureOption("u160_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u160_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u160_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u160_s7_p1_opt2_1", "Meningkatkan / mempererat", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u160_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s7_p1_m3_1", "促进", "cùjìn", "Mendorong / memajukan"),
            MatchPairItem("u160_s7_p1_m3_2", "增进", "zēngjìn", "Meningkatkan / mempererat")
        )
    ),

    Exercise(
        id = "u160_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendorong / memajukan",
        sentenceWithBlank = "促进 (________)",
        targetHanzi = "促进",
        targetPinyin = "cùjìn",
        correctAnswer = "cujin",
        keyboardKeys = listOf("c", "u", "j", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "促进"
    ),

    Exercise(
        id = "u160_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meningkatkan / mempererat",
        sentenceWithBlank = "增进 (________)",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        correctAnswer = "zengjin",
        keyboardKeys = listOf("z", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "增进"
    ),

    Exercise(
        id = "u160_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 促进 身体 健康。",
        targetPinyin = "Yùndòng cùjìn shēntǐ jiànkāng.",
        targetTranslation = "Olahraga mendorong kesehatan tubuh.",
        correctAnswer = "Olahraga mendorong kesehatan tubuh.",
        audioToSpeak = "运动促进身体健康。",
        options = listOf(
            "Olahraga mendorong kesehatan tubuh.",
            "Sekarang banyak orang belanja di e-dagang.",
            "Dia adalah klien penting.",
            "Malam hari pergi jalan-jalan ke pasar malam."
        )
    ),

    Exercise(
        id = "u160_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "旅游 增进 我们 友谊。",
        targetPinyin = "Lǚyóu zēngjìn wǒmen yǒuyì.",
        targetTranslation = "Berwisata mempererat persahabatan kita.",
        correctAnswer = "Berwisata mempererat persahabatan kita.",
        illustrationRes = 0,
        audioToSpeak = "旅游增进我们友谊。",
        options = listOf(
            "Berwisata mempererat persahabatan kita.",
            "Semua orang sedang berusaha maju ke depan.",
            "Olahraga mendorong kesehatan tubuh.",
            "Banyak mengobrol bisa meningkatkan saling pengertian semua orang."
        )
    ),

    Exercise(
        id = "u160_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Olahraga mendorong kesehatan tubuh.",
        targetHanzi = "运动 促进 身体 健康。",
        targetPinyin = "Yùndòng cùjìn shēntǐ jiànkāng.",
        wordChips = listOf("促进:cùjìn", "身体:shēntǐ", "运动:Yùndòng", "健康。:jiànkāng."),
        correctAnswer = "运动,促进,身体,健康。",
        illustrationRes = 0,
        audioToSpeak = "运动促进身体健康。"
    ),

    Exercise(
        id = "u160_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berwisata mempererat persahabatan kita.",
        targetHanzi = "旅游 增进 我们 友谊。",
        targetPinyin = "Lǚyóu zēngjìn wǒmen yǒuyì.",
        wordChips = listOf("增进:zēngjìn", "我们:wǒmen", "旅游:Lǚyóu", "友谊。:yǒuyì."),
        correctAnswer = "旅游,增进,我们,友谊。",
        audioToSpeak = "旅游增进我们友谊。"
    )
)

val bab160Stage7Part2Exercises = listOf(
    Exercise(
        id = "u160_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        targetTranslation = "Meningkatkan / mempererat",
        correctAnswer = "Meningkatkan / mempererat",
        audioToSpeak = "增进",
        pictureOptions = listOf(
            PictureOption("u160_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u160_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u160_s7_p2_opt1_1", "Meningkatkan / mempererat", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u160_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促进",
        targetPinyin = "cùjìn",
        targetTranslation = "Mendorong / memajukan",
        correctAnswer = "Mendorong / memajukan",
        audioToSpeak = "促进",
        pictureOptions = listOf(
            PictureOption("u160_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s7_p2_q2_pc1_opt2", "Mendorong / memajukan", "", R.drawable.art_trans_go, true),
            PictureOption("u160_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u160_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u160_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s7_p2_m2_1", "促进", "cùjìn", "Mendorong / memajukan"),
            MatchPairItem("u160_s7_p2_m2_2", "增进", "zēngjìn", "Meningkatkan / mempererat")
        )
    ),

    Exercise(
        id = "u160_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meningkatkan / mempererat",
        sentenceWithBlank = "增进 (________)",
        targetHanzi = "增进",
        targetPinyin = "zēngjìn",
        correctAnswer = "zengjin",
        keyboardKeys = listOf("z", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "增进"
    ),

    Exercise(
        id = "u160_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 聊天 可以 增进 大家的 了解。",
        targetPinyin = "Duō liáotiān kěyǐ zēngjìn dàjiāde liǎojiě.",
        targetTranslation = "Banyak mengobrol bisa meningkatkan saling pengertian semua orang.",
        correctAnswer = "Banyak mengobrol bisa meningkatkan saling pengertian semua orang.",
        audioToSpeak = "多聊天可以增进大家的了解。",
        options = listOf(
            "Banyak mengobrol bisa meningkatkan saling pengertian semua orang.",
            "Dia adalah klien penting.",
            "Malam hari pergi jalan-jalan ke pasar malam.",
            "Jika ada masalah bisa menghubungi layanan pelanggan daring."
        )
    ),

    Exercise(
        id = "u160_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "合作 可以 促进 两 国的 发展。",
        targetPinyin = "Hézuò kěyǐ cùjìn liǎng guóde fāzhǎn.",
        targetTranslation = "Kerja sama dapat mendorong perkembangan kedua negara.",
        correctAnswer = "Kerja sama dapat mendorong perkembangan kedua negara.",
        illustrationRes = 0,
        audioToSpeak = "合作可以促进两国的发展。",
        options = listOf(
            "Kerja sama dapat mendorong perkembangan kedua negara.",
            "Olahraga mendorong kesehatan tubuh.",
            "Berwisata mempererat persahabatan kita.",
            "Banyak mengobrol bisa meningkatkan saling pengertian semua orang."
        )
    ),

    Exercise(
        id = "u160_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak mengobrol bisa meningkatkan saling pengertian semua orang.",
        targetHanzi = "多 聊天 可以 增进 大家的 了解。",
        targetPinyin = "Duō liáotiān kěyǐ zēngjìn dàjiāde liǎojiě.",
        wordChips = listOf("可以:kěyǐ", "大家的:dàjiāde", "增进:zēngjìn", "聊天:liáotiān", "了解。:liǎojiě.", "多:Duō"),
        correctAnswer = "多,聊天,可以,增进,大家的,了解。",
        illustrationRes = 0,
        audioToSpeak = "多聊天可以增进大家的了解。"
    ),

    Exercise(
        id = "u160_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja sama dapat mendorong perkembangan kedua negara.",
        targetHanzi = "合作 可以 促进 两 国的 发展。",
        targetPinyin = "Hézuò kěyǐ cùjìn liǎng guóde fāzhǎn.",
        wordChips = listOf("合作:Hézuò", "国的:guóde", "可以:kěyǐ", "发展。:fāzhǎn.", "两:liǎng", "促进:cùjìn"),
        correctAnswer = "合作,可以,促进,两,国的,发展。",
        audioToSpeak = "合作可以促进两国的发展。"
    )
)
