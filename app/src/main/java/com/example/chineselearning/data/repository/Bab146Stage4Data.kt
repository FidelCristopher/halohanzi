package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage4Part1Exercises = listOf(
    Exercise(
        id = "u146_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是著名学者。",
        targetPinyin = "Tā shì zhùmíng xuézhě.",
        targetTranslation = "Dia adalah cendekiawan terkenal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学者。:xuézhě.", "著名:zhùmíng", "他:Tā", "是:shì"),
        correctAnswer = "他,是,著名,学者。",
        audioToSpeak = "他是著名学者。"
    ),
    Exercise(
        id = "u146_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢学哲学。",
        targetPinyin = "Wǒ xǐhuan xué zhéxué.",
        targetTranslation = "Saya suka belajar filsafat.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("哲学。:zhéxué.", "喜欢:xǐhuan", "我:Wǒ", "学:xué"),
        correctAnswer = "我,喜欢,学,哲学。",
        audioToSpeak = "我喜欢学哲学。"
    ),
    Exercise(
        id = "u146_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是著名学者。",
        targetPinyin = "Tā shì zhùmíng xuézhě.",
        targetTranslation = "Dia adalah cendekiawan terkenal.",
        sentenceWithBlank = "____ 是 著名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "学者。:xuézhě.", "著名:zhùmíng", "是:shì"),
        correctAnswer = "他,学者。",
        audioToSpeak = "他是著名学者。"
    ),
    Exercise(
        id = "u146_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢学哲学。",
        targetPinyin = "Wǒ xǐhuan xué zhéxué.",
        targetTranslation = "Saya suka belajar filsafat.",
        sentenceWithBlank = "____ 喜欢 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "哲学。:zhéxué.", "喜欢:xǐhuan", "学:xué"),
        correctAnswer = "我,哲学。",
        audioToSpeak = "我喜欢学哲学。"
    ),
    Exercise(
        id = "u146_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学术",
        targetPinyin = "xuéshù",
        targetTranslation = "Akademik / keilmuan",
        correctAnswer = "Akademik / keilmuan",
        audioToSpeak = "学术",
        pictureOptions = listOf(
            PictureOption("u146_s4_p1_opt1_1", "Akademik / keilmuan", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u146_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u146_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u146_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        targetTranslation = "Cendekiawan / sarjana",
        correctAnswer = "Cendekiawan / sarjana",
        audioToSpeak = "学者",
        pictureOptions = listOf(
            PictureOption("u146_s4_p1_opt2_1", "Cendekiawan / sarjana", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u146_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哲学",
        targetPinyin = "zhéxué",
        targetTranslation = "Filsafat",
        correctAnswer = "Filsafat",
        audioToSpeak = "哲学",
        pictureOptions = listOf(
            PictureOption("u146_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s4_p1_q3_pc1_opt3", "Filsafat", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u146_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s4_p1_m3_1", "学术", "xuéshù", "Akademik / keilmuan"),
            MatchPairItem("u146_s4_p1_m3_2", "学者", "xuézhě", "Cendekiawan / sarjana"),
            MatchPairItem("u146_s4_p1_m3_3", "哲学", "zhéxué", "Filsafat")
        )
    ),

    Exercise(
        id = "u146_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akademik / keilmuan",
        sentenceWithBlank = "学术 (________)",
        targetHanzi = "学术",
        targetPinyin = "xuéshù",
        correctAnswer = "xueshu",
        keyboardKeys = listOf("x", "u", "e", "s", "h", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "学术"
    ),

    Exercise(
        id = "u146_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cendekiawan / sarjana",
        sentenceWithBlank = "学者 (________)",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        correctAnswer = "xuezhe",
        keyboardKeys = listOf("x", "u", "e", "z", "h", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "学者"
    ),

    Exercise(
        id = "u146_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 著名 学者。",
        targetPinyin = "Tā shì zhùmíng xuézhě.",
        targetTranslation = "Dia adalah cendekiawan terkenal.",
        correctAnswer = "Dia adalah cendekiawan terkenal.",
        audioToSpeak = "他是著名学者。",
        options = listOf(
            "Dia adalah cendekiawan terkenal.",
            "Tim sedang melakukan riset lapangan.",
            "Perusahaan berhasil mengembangkan produk baru.",
            "Kami pergi ke desa untuk riset lapangan."
        )
    ),

    Exercise(
        id = "u146_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 学 哲学。",
        targetPinyin = "Wǒ xǐhuan xué zhéxué.",
        targetTranslation = "Saya suka belajar filsafat.",
        correctAnswer = "Saya suka belajar filsafat.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢学哲学。",
        options = listOf(
            "Saya suka belajar filsafat.",
            "Banyak sarjana ikut dalam diskusi.",
            "Kakak laki-laki seorang insinyur.",
            "Waktunya sangat terbatas."
        )
    ),

    Exercise(
        id = "u146_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah cendekiawan terkenal.",
        targetHanzi = "他 是 著名 学者。",
        targetPinyin = "Tā shì zhùmíng xuézhě.",
        wordChips = listOf("学者。:xuézhě.", "著名:zhùmíng", "他:Tā", "是:shì"),
        correctAnswer = "他,是,著名,学者。",
        illustrationRes = 0,
        audioToSpeak = "他是著名学者。"
    ),

    Exercise(
        id = "u146_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka belajar filsafat.",
        targetHanzi = "我 喜欢 学 哲学。",
        targetPinyin = "Wǒ xǐhuan xué zhéxué.",
        wordChips = listOf("哲学。:zhéxué.", "喜欢:xǐhuan", "我:Wǒ", "学:xué"),
        correctAnswer = "我,喜欢,学,哲学。",
        audioToSpeak = "我喜欢学哲学。"
    )
)

val bab146Stage4Part2Exercises = listOf(
    Exercise(
        id = "u146_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        targetTranslation = "Cendekiawan / sarjana",
        correctAnswer = "Cendekiawan / sarjana",
        audioToSpeak = "学者",
        pictureOptions = listOf(
            PictureOption("u146_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s4_p2_opt1_1", "Cendekiawan / sarjana", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u146_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u146_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哲学",
        targetPinyin = "zhéxué",
        targetTranslation = "Filsafat",
        correctAnswer = "Filsafat",
        audioToSpeak = "哲学",
        pictureOptions = listOf(
            PictureOption("u146_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s4_p2_opt2_1", "Filsafat", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u146_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学术",
        targetPinyin = "xuéshù",
        targetTranslation = "Akademik / keilmuan",
        correctAnswer = "Akademik / keilmuan",
        audioToSpeak = "学术",
        pictureOptions = listOf(
            PictureOption("u146_s4_p2_q3_pc1_opt2", "Akademik / keilmuan", "", R.drawable.art_edu_study, true),
            PictureOption("u146_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u146_s4_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u146_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u146_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s4_p2_m3_1", "学术", "xuéshù", "Akademik / keilmuan"),
            MatchPairItem("u146_s4_p2_m3_2", "学者", "xuézhě", "Cendekiawan / sarjana"),
            MatchPairItem("u146_s4_p2_m3_3", "哲学", "zhéxué", "Filsafat")
        )
    ),

    Exercise(
        id = "u146_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cendekiawan / sarjana",
        sentenceWithBlank = "学者 (________)",
        targetHanzi = "学者",
        targetPinyin = "xuézhě",
        correctAnswer = "xuezhe",
        keyboardKeys = listOf("x", "u", "e", "z", "h", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "学者"
    ),

    Exercise(
        id = "u146_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Filsafat",
        sentenceWithBlank = "哲学 (________)",
        targetHanzi = "哲学",
        targetPinyin = "zhéxué",
        correctAnswer = "zhexue",
        keyboardKeys = listOf("z", "h", "e", "x", "u", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "哲学"
    ),

    Exercise(
        id = "u146_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 学术 会议 很 成功。",
        targetPinyin = "Zhècì xuéshù huìyì hěn chénggōng.",
        targetTranslation = "Konferensi akademik kali ini sangat sukses.",
        correctAnswer = "Konferensi akademik kali ini sangat sukses.",
        audioToSpeak = "这次学术会议很成功。",
        options = listOf(
            "Konferensi akademik kali ini sangat sukses.",
            "Perusahaan berhasil mengembangkan produk baru.",
            "Kami pergi ke desa untuk riset lapangan.",
            "Dia adalah cendekiawan terkenal."
        )
    ),

    Exercise(
        id = "u146_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 学者 参加 了 讨论。",
        targetPinyin = "Hěnduō xuézhě cānjiā le tǎolùn.",
        targetTranslation = "Banyak sarjana ikut dalam diskusi.",
        correctAnswer = "Banyak sarjana ikut dalam diskusi.",
        illustrationRes = 0,
        audioToSpeak = "很多学者参加了讨论。",
        options = listOf(
            "Banyak sarjana ikut dalam diskusi.",
            "Kakak laki-laki seorang insinyur.",
            "Waktunya sangat terbatas.",
            "Industri ini punya prospek yang cerah."
        )
    ),

    Exercise(
        id = "u146_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konferensi akademik kali ini sangat sukses.",
        targetHanzi = "这次 学术 会议 很 成功。",
        targetPinyin = "Zhècì xuéshù huìyì hěn chénggōng.",
        wordChips = listOf("成功。:chénggōng.", "这次:Zhècì", "会议:huìyì", "很:hěn", "学术:xuéshù"),
        correctAnswer = "这次,学术,会议,很,成功。",
        illustrationRes = 0,
        audioToSpeak = "这次学术会议很成功。"
    ),

    Exercise(
        id = "u146_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak sarjana ikut dalam diskusi.",
        targetHanzi = "很多 学者 参加 了 讨论。",
        targetPinyin = "Hěnduō xuézhě cānjiā le tǎolùn.",
        wordChips = listOf("很多:Hěnduō", "了:le", "参加:cānjiā", "学者:xuézhě", "讨论。:tǎolùn."),
        correctAnswer = "很多,学者,参加,了,讨论。",
        audioToSpeak = "很多学者参加了讨论。"
    )
)
