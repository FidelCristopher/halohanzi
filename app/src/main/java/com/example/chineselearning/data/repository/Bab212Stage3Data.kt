package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage3Part1Exercises = listOf(
    Exercise(
        id = "u212_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我从心底里感谢你一直以来的陪伴",
        targetPinyin = "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn",
        targetTranslation = "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
        dialogueSpeakerText = "在我心目中爸爸是最棒的榜样",
        dialogueSpeakerPinyin = "Zài wǒ xīnmù zhōng bàba shì zuì bàng de bǎngyàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("以来:yǐlái", "从:cóng", "你:nǐ", "陪伴:péibàn", "里:lǐ", "我:Wǒ", "感谢:gǎnxiè", "的:de", "一直:yìzhí", "心底:xīndǐ"),
        correctAnswer = "我,从,心底,里,感谢,你,一直,以来,的,陪伴",
        audioToSpeak = "我从心底里感谢你一直以来的陪伴"
    ),
    Exercise(
        id = "u212_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在我心目中爸爸是最棒的榜样",
        targetPinyin = "Zài wǒ xīnmù zhōng bàba shì zuì bàng de bǎngyàng",
        targetTranslation = "Di mata saya ayah adalah teladan terbaik.",
        dialogueSpeakerText = "我从心底里感谢你一直以来的陪伴",
        dialogueSpeakerPinyin = "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("最:zuì", "榜样:bǎngyàng", "棒:bàng", "的:de", "心目:xīnmù", "爸爸:bàba", "在:Zài", "我:wǒ", "是:shì", "中:zhōng"),
        correctAnswer = "在,我,心目,中,爸爸,是,最,棒,的,榜样",
        audioToSpeak = "在我心目中爸爸是最棒的榜样"
    ),
    Exercise(
        id = "u212_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我从心底里感谢你一直以来的陪伴",
        targetPinyin = "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn",
        targetTranslation = "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
        sentenceWithBlank = "____ 从 心底 里 感谢 你 一直 以来 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "陪伴:péibàn", "以来:yǐlái", "从:cóng"),
        correctAnswer = "我,陪伴",
        audioToSpeak = "我从心底里感谢你一直以来的陪伴"
    ),
    Exercise(
        id = "u212_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在我心目中爸爸是最棒的榜样",
        targetPinyin = "Zài wǒ xīnmù zhōng bàba shì zuì bàng de bǎngyàng",
        targetTranslation = "Di mata saya ayah adalah teladan terbaik.",
        sentenceWithBlank = "____ 我 心目 中 爸爸 是 最 棒 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "榜样:bǎngyàng", "最:zuì", "棒:bàng"),
        correctAnswer = "在,榜样",
        audioToSpeak = "在我心目中爸爸是最棒的榜样"
    ),
    Exercise(
        id = "u212_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心底",
        targetPinyin = "xīndǐ",
        targetTranslation = "lubuk hati",
        correctAnswer = "lubuk hati",
        audioToSpeak = "心底",
        pictureOptions = listOf(
            PictureOption("u212_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s3_p1_opt1_1", "lubuk hati", "", R.drawable.art_pos_in, true),
            PictureOption("u212_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u212_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u212_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心目",
        targetPinyin = "xīnmù",
        targetTranslation = "dalam pandangan / di hati",
        correctAnswer = "dalam pandangan / di hati",
        audioToSpeak = "心目",
        pictureOptions = listOf(
            PictureOption("u212_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u212_s3_p1_opt2_1", "dalam pandangan / di hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u212_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心愿",
        targetPinyin = "xīnyuàn",
        targetTranslation = "harapan / keinginan hati",
        correctAnswer = "harapan / keinginan hati",
        audioToSpeak = "心愿",
        pictureOptions = listOf(
            PictureOption("u212_s3_p1_q3_pc1_opt4", "harapan / keinginan hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u212_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u212_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s3_p1_m3_1", "心底", "xīndǐ", "lubuk hati"),
            MatchPairItem("u212_s3_p1_m3_2", "心目", "xīnmù", "dalam pandangan / di hati"),
            MatchPairItem("u212_s3_p1_m3_3", "心愿", "xīnyuàn", "harapan / keinginan hati")
        )
    ),

    Exercise(
        id = "u212_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lubuk hati",
        sentenceWithBlank = "心底 (________)",
        targetHanzi = "心底",
        targetPinyin = "xīndǐ",
        correctAnswer = "xindi",
        keyboardKeys = listOf("x", "i", "n", "d", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "心底"
    ),

    Exercise(
        id = "u212_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam pandangan / di hati",
        sentenceWithBlank = "心目 (________)",
        targetHanzi = "心目",
        targetPinyin = "xīnmù",
        correctAnswer = "xinmu",
        keyboardKeys = listOf("x", "i", "n", "m", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "心目"
    ),

    Exercise(
        id = "u212_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 从 心底 里 感谢 你 一直 以来 的 陪伴",
        targetPinyin = "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn",
        targetTranslation = "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
        correctAnswer = "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
        audioToSpeak = "我从心底里感谢你一直以来的陪伴",
        options = listOf(
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Di mata saya ayah adalah teladan terbaik.",
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata."
        )
    ),

    Exercise(
        id = "u212_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 我 心目 中 爸爸 是 最 棒 的 榜样",
        targetPinyin = "Zài wǒ xīnmù zhōng bàba shì zuì bàng de bǎngyàng",
        targetTranslation = "Di mata saya ayah adalah teladan terbaik.",
        correctAnswer = "Di mata saya ayah adalah teladan terbaik.",
        illustrationRes = 0,
        audioToSpeak = "在我心目中爸爸是最棒的榜样",
        options = listOf(
            "Di mata saya ayah adalah teladan terbaik.",
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit."
        )
    ),

    Exercise(
        id = "u212_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
        targetHanzi = "我 从 心底 里 感谢 你 一直 以来 的 陪伴",
        targetPinyin = "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn",
        wordChips = listOf("以来:yǐlái", "从:cóng", "你:nǐ", "陪伴:péibàn", "里:lǐ", "我:Wǒ", "感谢:gǎnxiè", "的:de", "一直:yìzhí", "心底:xīndǐ"),
        correctAnswer = "我,从,心底,里,感谢,你,一直,以来,的,陪伴",
        illustrationRes = 0,
        audioToSpeak = "我从心底里感谢你一直以来的陪伴"
    ),

    Exercise(
        id = "u212_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di mata saya ayah adalah teladan terbaik.",
        targetHanzi = "在 我 心目 中 爸爸 是 最 棒 的 榜样",
        targetPinyin = "Zài wǒ xīnmù zhōng bàba shì zuì bàng de bǎngyàng",
        wordChips = listOf("最:zuì", "榜样:bǎngyàng", "棒:bàng", "的:de", "心目:xīnmù", "爸爸:bàba", "在:Zài", "我:wǒ", "是:shì", "中:zhōng"),
        correctAnswer = "在,我,心目,中,爸爸,是,最,棒,的,榜样",
        audioToSpeak = "在我心目中爸爸是最棒的榜样"
    )
)

val bab212Stage3Part2Exercises = listOf(
    Exercise(
        id = "u212_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心目",
        targetPinyin = "xīnmù",
        targetTranslation = "dalam pandangan / di hati",
        correctAnswer = "dalam pandangan / di hati",
        audioToSpeak = "心目",
        pictureOptions = listOf(
            PictureOption("u212_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u212_s3_p2_opt1_1", "dalam pandangan / di hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u212_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u212_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心愿",
        targetPinyin = "xīnyuàn",
        targetTranslation = "harapan / keinginan hati",
        correctAnswer = "harapan / keinginan hati",
        audioToSpeak = "心愿",
        pictureOptions = listOf(
            PictureOption("u212_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u212_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s3_p2_opt2_1", "harapan / keinginan hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u212_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心底",
        targetPinyin = "xīndǐ",
        targetTranslation = "lubuk hati",
        correctAnswer = "lubuk hati",
        audioToSpeak = "心底",
        pictureOptions = listOf(
            PictureOption("u212_s3_p2_q3_pc1_opt2", "lubuk hati", "", R.drawable.art_pos_in, true),
            PictureOption("u212_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u212_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u212_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u212_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s3_p2_m3_1", "心底", "xīndǐ", "lubuk hati"),
            MatchPairItem("u212_s3_p2_m3_2", "心目", "xīnmù", "dalam pandangan / di hati"),
            MatchPairItem("u212_s3_p2_m3_3", "心愿", "xīnyuàn", "harapan / keinginan hati")
        )
    ),

    Exercise(
        id = "u212_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam pandangan / di hati",
        sentenceWithBlank = "心目 (________)",
        targetHanzi = "心目",
        targetPinyin = "xīnmù",
        correctAnswer = "xinmu",
        keyboardKeys = listOf("x", "i", "n", "m", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "心目"
    ),

    Exercise(
        id = "u212_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harapan / keinginan hati",
        sentenceWithBlank = "心愿 (________)",
        targetHanzi = "心愿",
        targetPinyin = "xīnyuàn",
        correctAnswer = "xinyuan",
        keyboardKeys = listOf("x", "i", "n", "y", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "心愿"
    ),

    Exercise(
        id = "u212_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 我 最大 的 心愿 是 带 父母 去 旅行",
        targetPinyin = "Jīnnián wǒ zuìdà de xīnyuàn shì dài fùmǔ qù lǚxíng",
        targetTranslation = "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
        correctAnswer = "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
        audioToSpeak = "今年我最大的心愿是带父母去旅行",
        options = listOf(
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
            "Di mata saya ayah adalah teladan terbaik.",
            "Semoga harapan ulang tahunmu segera terwujud."
        )
    ),

    Exercise(
        id = "u212_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "希望 你 生日 许下 的 心愿 早日 实现",
        targetPinyin = "Xīwàng nǐ shēngrì xǔxià de xīnyuàn zǎorì shíxiàn",
        targetTranslation = "Semoga harapan ulang tahunmu segera terwujud.",
        correctAnswer = "Semoga harapan ulang tahunmu segera terwujud.",
        illustrationRes = 0,
        audioToSpeak = "希望你生日许下的心愿早日实现",
        options = listOf(
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
            "Nasihat guru bermanfaat bagiku seumur hidup."
        )
    ),

    Exercise(
        id = "u212_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
        targetHanzi = "今年 我 最大 的 心愿 是 带 父母 去 旅行",
        targetPinyin = "Jīnnián wǒ zuìdà de xīnyuàn shì dài fùmǔ qù lǚxíng",
        wordChips = listOf("最大:zuìdà", "我:wǒ", "去:qù", "旅行:lǚxíng", "父母:fùmǔ", "的:de", "是:shì", "带:dài", "今年:Jīnnián", "心愿:xīnyuàn"),
        correctAnswer = "今年,我,最大,的,心愿,是,带,父母,去,旅行",
        illustrationRes = 0,
        audioToSpeak = "今年我最大的心愿是带父母去旅行"
    ),

    Exercise(
        id = "u212_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga harapan ulang tahunmu segera terwujud.",
        targetHanzi = "希望 你 生日 许下 的 心愿 早日 实现",
        targetPinyin = "Xīwàng nǐ shēngrì xǔxià de xīnyuàn zǎorì shíxiàn",
        wordChips = listOf("心愿:xīnyuàn", "希望:Xīwàng", "早日:zǎorì", "生日:shēngrì", "的:de", "许下:xǔxià", "你:nǐ", "实现:shíxiàn"),
        correctAnswer = "希望,你,生日,许下,的,心愿,早日,实现",
        audioToSpeak = "希望你生日许下的心愿早日实现"
    )
)
