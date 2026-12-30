package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage7Part1Exercises = listOf(
    Exercise(
        id = "u225_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天农民伯伯忙着在稻田里插秧",
        targetPinyin = "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng",
        targetTranslation = "Musim semi pak tani sibuk menanam bibit padi di sawah.",
        dialogueSpeakerText = "哥哥大学时是校田径队的短跑冠军",
        dialogueSpeakerPinyin = "Gēge dàxué shí shì xiào tiánjìng duì de duǎnpǎo guànjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("忙着:mángzhe", "田:tián", "伯伯:bóbo", "春天:Chūntiān", "农民:nóngmín", "插秧:chāyāng", "在:zài", "里:lǐ", "稻:dào"),
        correctAnswer = "春天,农民,伯伯,忙着,在,稻,田,里,插秧",
        audioToSpeak = "春天农民伯伯忙着在稻田里插秧"
    ),
    Exercise(
        id = "u225_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥大学时是校田径队的短跑冠军",
        targetPinyin = "Gēge dàxué shí shì xiào tiánjìng duì de duǎnpǎo guànjūn",
        targetTranslation = "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
        dialogueSpeakerText = "春天农民伯伯忙着在稻田里插秧",
        dialogueSpeakerPinyin = "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "是:shì", "校:xiào", "冠军:guànjūn", "田径:tiánjìng", "时:shí", "队:duì", "哥哥:Gēge", "短跑:duǎnpǎo", "大学:dàxué"),
        correctAnswer = "哥哥,大学,时,是,校,田径,队,的,短跑,冠军",
        audioToSpeak = "哥哥大学时是校田径队的短跑冠军"
    ),
    Exercise(
        id = "u225_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天农民伯伯忙着在稻田里插秧",
        targetPinyin = "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng",
        targetTranslation = "Musim semi pak tani sibuk menanam bibit padi di sawah.",
        sentenceWithBlank = "____ 农民 伯伯 忙着 在 稻 田 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "插秧:chāyāng", "忙着:mángzhe", "田:tián"),
        correctAnswer = "春天,插秧",
        audioToSpeak = "春天农民伯伯忙着在稻田里插秧"
    ),
    Exercise(
        id = "u225_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥大学时是校田径队的短跑冠军",
        targetPinyin = "Gēge dàxué shí shì xiào tiánjìng duì de duǎnpǎo guànjūn",
        targetTranslation = "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
        sentenceWithBlank = "____ 大学 时 是 校 田径 队 的 短跑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "冠军:guànjūn", "的:de", "是:shì"),
        correctAnswer = "哥哥,冠军",
        audioToSpeak = "哥哥大学时是校田径队的短跑冠军"
    ),
    Exercise(
        id = "u225_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "田",
        targetPinyin = "tián",
        targetTranslation = "sawah / ladang",
        correctAnswer = "sawah / ladang",
        audioToSpeak = "田",
        pictureOptions = listOf(
            PictureOption("u225_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s7_p1_opt1_1", "sawah / ladang", "", R.drawable.art_nature_flower, true),
            PictureOption("u225_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u225_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "田径",
        targetPinyin = "tiánjìng",
        targetTranslation = "atletik (lari/lompat/lempar)",
        correctAnswer = "atletik (lari/lompat/lempar)",
        audioToSpeak = "田径",
        pictureOptions = listOf(
            PictureOption("u225_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u225_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s7_p1_opt2_1", "atletik (lari/lompat/lempar)", "", R.drawable.art_sport_running, true),
            PictureOption("u225_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u225_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s7_p1_m3_1", "田", "tián", "sawah / ladang"),
            MatchPairItem("u225_s7_p1_m3_2", "田径", "tiánjìng", "atletik (lari/lompat/lempar)")
        )
    ),

    Exercise(
        id = "u225_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sawah / ladang",
        sentenceWithBlank = "田 (________)",
        targetHanzi = "田",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "g", "h", "s", "l", "m"),
        audioToSpeak = "田"
    ),

    Exercise(
        id = "u225_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atletik (lari/lompat/lempar)",
        sentenceWithBlank = "田径 (________)",
        targetHanzi = "田径",
        targetPinyin = "tiánjìng",
        correctAnswer = "tianjing",
        keyboardKeys = listOf("t", "i", "a", "n", "j", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "田径"
    ),

    Exercise(
        id = "u225_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 农民 伯伯 忙着 在 稻 田 里 插秧",
        targetPinyin = "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng",
        targetTranslation = "Musim semi pak tani sibuk menanam bibit padi di sawah.",
        correctAnswer = "Musim semi pak tani sibuk menanam bibit padi di sawah.",
        audioToSpeak = "春天农民伯伯忙着在稻田里插秧",
        options = listOf(
            "Musim semi pak tani sibuk menanam bibit padi di sawah.",
            "Hargailah setiap masa indah berkumpul bersama keluarga.",
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
            "Adegan visual film animasi ini dibuat sangat indah."
        )
    ),

    Exercise(
        id = "u225_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 大学 时 是 校 田径 队 的 短跑 冠军",
        targetPinyin = "Gēge dàxué shí shì xiào tiánjìng duì de duǎnpǎo guànjūn",
        targetTranslation = "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
        correctAnswer = "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
        illustrationRes = 0,
        audioToSpeak = "哥哥大学时是校田径队的短跑冠军",
        options = listOf(
            "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
            "Dia fokus membaca sama sekali tidak terganggu suara sekitar.",
            "Musim semi pak tani sibuk menanam bibit padi di sawah.",
            "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat."
        )
    ),

    Exercise(
        id = "u225_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi pak tani sibuk menanam bibit padi di sawah.",
        targetHanzi = "春天 农民 伯伯 忙着 在 稻 田 里 插秧",
        targetPinyin = "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng",
        wordChips = listOf("忙着:mángzhe", "田:tián", "伯伯:bóbo", "春天:Chūntiān", "农民:nóngmín", "插秧:chāyāng", "在:zài", "里:lǐ", "稻:dào"),
        correctAnswer = "春天,农民,伯伯,忙着,在,稻,田,里,插秧",
        illustrationRes = 0,
        audioToSpeak = "春天农民伯伯忙着在稻田里插秧"
    ),

    Exercise(
        id = "u225_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
        targetHanzi = "哥哥 大学 时 是 校 田径 队 的 短跑 冠军",
        targetPinyin = "Gēge dàxué shí shì xiào tiánjìng duì de duǎnpǎo guànjūn",
        wordChips = listOf("的:de", "是:shì", "校:xiào", "冠军:guànjūn", "田径:tiánjìng", "时:shí", "队:duì", "哥哥:Gēge", "短跑:duǎnpǎo", "大学:dàxué"),
        correctAnswer = "哥哥,大学,时,是,校,田径,队,的,短跑,冠军",
        audioToSpeak = "哥哥大学时是校田径队的短跑冠军"
    )
)

val bab225Stage7Part2Exercises = listOf(
    Exercise(
        id = "u225_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "田径",
        targetPinyin = "tiánjìng",
        targetTranslation = "atletik (lari/lompat/lempar)",
        correctAnswer = "atletik (lari/lompat/lempar)",
        audioToSpeak = "田径",
        pictureOptions = listOf(
            PictureOption("u225_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u225_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s7_p2_opt1_1", "atletik (lari/lompat/lempar)", "", R.drawable.art_sport_running, true)
        )
    ),

    Exercise(
        id = "u225_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "田",
        targetPinyin = "tián",
        targetTranslation = "sawah / ladang",
        correctAnswer = "sawah / ladang",
        audioToSpeak = "田",
        pictureOptions = listOf(
            PictureOption("u225_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u225_s7_p2_q2_pc1_opt4", "sawah / ladang", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u225_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s7_p2_m2_1", "田", "tián", "sawah / ladang"),
            MatchPairItem("u225_s7_p2_m2_2", "田径", "tiánjìng", "atletik (lari/lompat/lempar)")
        )
    ),

    Exercise(
        id = "u225_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atletik (lari/lompat/lempar)",
        sentenceWithBlank = "田径 (________)",
        targetHanzi = "田径",
        targetPinyin = "tiánjìng",
        correctAnswer = "tianjing",
        keyboardKeys = listOf("t", "i", "a", "n", "j", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "田径"
    ),

    Exercise(
        id = "u225_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 运动会 的 田径 项目 竞争 非常 激烈",
        targetPinyin = "Zhè cì yùndònghuì de tiánjìng xiàngmù jìngzhēng fēicháng jīliè",
        targetTranslation = "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat.",
        correctAnswer = "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat.",
        audioToSpeak = "这次运动会的田径项目竞争非常激烈",
        options = listOf(
            "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat.",
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
            "Adegan visual film animasi ini dibuat sangat indah.",
            "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan."
        )
    ),

    Exercise(
        id = "u225_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夕阳 下 金色 的 麦 田 随风 起伏 美极了",
        targetPinyin = "Xīyáng xià jīnsè de mài tián suífēng qǐfú měijíle",
        targetTranslation = "Di bawah senja ladang gandum keemasan bergelombang ditiup angin, indah sekali.",
        correctAnswer = "Di bawah senja ladang gandum keemasan bergelombang ditiup angin, indah sekali.",
        illustrationRes = 0,
        audioToSpeak = "夕阳下金色的麦田随风起伏美极了",
        options = listOf(
            "Di bawah senja ladang gandum keemasan bergelombang ditiup angin, indah sekali.",
            "Musim semi pak tani sibuk menanam bibit padi di sawah.",
            "Kakak saat kuliah adalah juara lari cepat tim atletik kampus.",
            "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat."
        )
    ),

    Exercise(
        id = "u225_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat.",
        targetHanzi = "这 次 运动会 的 田径 项目 竞争 非常 激烈",
        targetPinyin = "Zhè cì yùndònghuì de tiánjìng xiàngmù jìngzhēng fēicháng jīliè",
        wordChips = listOf("次:cì", "的:de", "运动会:yùndònghuì", "非常:fēicháng", "激烈:jīliè", "项目:xiàngmù", "竞争:jìngzhēng", "田径:tiánjìng", "这:Zhè"),
        correctAnswer = "这,次,运动会,的,田径,项目,竞争,非常,激烈",
        illustrationRes = 0,
        audioToSpeak = "这次运动会的田径项目竞争非常激烈"
    ),

    Exercise(
        id = "u225_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bawah senja ladang gandum keemasan bergelombang ditiup angin, indah sekali.",
        targetHanzi = "夕阳 下 金色 的 麦 田 随风 起伏 美极了",
        targetPinyin = "Xīyáng xià jīnsè de mài tián suífēng qǐfú měijíle",
        wordChips = listOf("美极了:měijíle", "夕阳:Xīyáng", "下:xià", "田:tián", "麦:mài", "起伏:qǐfú", "的:de", "随风:suífēng", "金色:jīnsè"),
        correctAnswer = "夕阳,下,金色,的,麦,田,随风,起伏,美极了",
        audioToSpeak = "夕阳下金色的麦田随风起伏美极了"
    )
)
