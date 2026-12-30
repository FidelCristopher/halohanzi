package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage1Part1Exercises = listOf(
    Exercise(
        id = "u175_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐在海外学习。",
        targetPinyin = "Jiějie zài hǎiwài xuéxí.",
        targetTranslation = "Kakak perempuan belajar di luar negeri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("海外:hǎiwài", "在:zài", "姐姐:Jiějie", "学习。:xuéxí."),
        correctAnswer = "姐姐,在,海外,学习。",
        audioToSpeak = "姐姐在海外学习。"
    ),
    Exercise(
        id = "u175_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张照片背景很美。",
        targetPinyin = "Zhèzhāng zhàopiàn bèijǐng hěnměi.",
        targetTranslation = "Latar belakang foto ini sangat indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("背景:bèijǐng", "很美。:hěnměi.", "照片:zhàopiàn", "这张:Zhèzhāng"),
        correctAnswer = "这张,照片,背景,很美。",
        audioToSpeak = "这张照片背景很美。"
    ),
    Exercise(
        id = "u175_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐在海外学习。",
        targetPinyin = "Jiějie zài hǎiwài xuéxí.",
        targetTranslation = "Kakak perempuan belajar di luar negeri.",
        sentenceWithBlank = "____ 在 海外 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "学习。:xuéxí.", "海外:hǎiwài", "在:zài"),
        correctAnswer = "姐姐,学习。",
        audioToSpeak = "姐姐在海外学习。"
    ),
    Exercise(
        id = "u175_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张照片背景很美。",
        targetPinyin = "Zhèzhāng zhàopiàn bèijǐng hěnměi.",
        targetTranslation = "Latar belakang foto ini sangat indah.",
        sentenceWithBlank = "____ 照片 背景 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这张:Zhèzhāng", "很美。:hěnměi.", "背景:bèijǐng", "照片:zhàopiàn"),
        correctAnswer = "这张,很美。",
        audioToSpeak = "这张照片背景很美。"
    ),
    Exercise(
        id = "u175_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海外",
        targetPinyin = "hǎiwài",
        targetTranslation = "Luar negeri",
        correctAnswer = "Luar negeri",
        audioToSpeak = "海外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s1_p1_opt1_1", "Luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u175_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        targetTranslation = "Tiongkok dan luar negeri",
        correctAnswer = "Tiongkok dan luar negeri",
        audioToSpeak = "中外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s1_p1_opt2_1", "Tiongkok dan luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u175_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背景",
        targetPinyin = "bèijǐng",
        targetTranslation = "Latar belakang",
        correctAnswer = "Latar belakang",
        audioToSpeak = "背景",
        pictureOptions = listOf(
            PictureOption("u175_s1_p1_q3_pc1_opt4", "Latar belakang", "", R.drawable.art_nature_flower, true),
            PictureOption("u175_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u175_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s1_p1_m3_1", "海外", "hǎiwài", "Luar negeri"),
            MatchPairItem("u175_s1_p1_m3_2", "中外", "zhōngwài", "Tiongkok dan luar negeri"),
            MatchPairItem("u175_s1_p1_m3_3", "背景", "bèijǐng", "Latar belakang")
        )
    ),

    Exercise(
        id = "u175_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luar negeri",
        sentenceWithBlank = "海外 (________)",
        targetHanzi = "海外",
        targetPinyin = "hǎiwài",
        correctAnswer = "haiwai",
        keyboardKeys = listOf("h", "a", "i", "w", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "海外"
    ),

    Exercise(
        id = "u175_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiongkok dan luar negeri",
        sentenceWithBlank = "中外 (________)",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        correctAnswer = "zhongwai",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "a", "i", "e", "u", "s", "t"),
        audioToSpeak = "中外"
    ),

    Exercise(
        id = "u175_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 在 海外 学习。",
        targetPinyin = "Jiějie zài hǎiwài xuéxí.",
        targetTranslation = "Kakak perempuan belajar di luar negeri.",
        correctAnswer = "Kakak perempuan belajar di luar negeri.",
        audioToSpeak = "姐姐在海外学习。",
        options = listOf(
            "Kakak perempuan belajar di luar negeri.",
            "Saya suka olahraga luar ruangan.",
            "Restoran ini sangat mewah.",
            "Kemarin kami berwisata ke Tembok Besar Beijing."
        )
    ),

    Exercise(
        id = "u175_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这张 照片 背景 很美。",
        targetPinyin = "Zhèzhāng zhàopiàn bèijǐng hěnměi.",
        targetTranslation = "Latar belakang foto ini sangat indah.",
        correctAnswer = "Latar belakang foto ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这张照片背景很美。",
        options = listOf(
            "Latar belakang foto ini sangat indah.",
            "Kemarin kami berwisata ke Tembok Besar Beijing.",
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Ini adalah kartu nama saya."
        )
    ),

    Exercise(
        id = "u175_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan belajar di luar negeri.",
        targetHanzi = "姐姐 在 海外 学习。",
        targetPinyin = "Jiějie zài hǎiwài xuéxí.",
        wordChips = listOf("海外:hǎiwài", "在:zài", "姐姐:Jiějie", "学习。:xuéxí."),
        correctAnswer = "姐姐,在,海外,学习。",
        illustrationRes = 0,
        audioToSpeak = "姐姐在海外学习。"
    ),

    Exercise(
        id = "u175_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Latar belakang foto ini sangat indah.",
        targetHanzi = "这张 照片 背景 很美。",
        targetPinyin = "Zhèzhāng zhàopiàn bèijǐng hěnměi.",
        wordChips = listOf("背景:bèijǐng", "很美。:hěnměi.", "照片:zhàopiàn", "这张:Zhèzhāng"),
        correctAnswer = "这张,照片,背景,很美。",
        audioToSpeak = "这张照片背景很美。"
    )
)

val bab175Stage1Part2Exercises = listOf(
    Exercise(
        id = "u175_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        targetTranslation = "Tiongkok dan luar negeri",
        correctAnswer = "Tiongkok dan luar negeri",
        audioToSpeak = "中外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s1_p2_opt1_1", "Tiongkok dan luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u175_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背景",
        targetPinyin = "bèijǐng",
        targetTranslation = "Latar belakang",
        correctAnswer = "Latar belakang",
        audioToSpeak = "背景",
        pictureOptions = listOf(
            PictureOption("u175_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s1_p2_opt2_1", "Latar belakang", "", R.drawable.art_nature_flower, true),
            PictureOption("u175_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u175_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海外",
        targetPinyin = "hǎiwài",
        targetTranslation = "Luar negeri",
        correctAnswer = "Luar negeri",
        audioToSpeak = "海外",
        pictureOptions = listOf(
            PictureOption("u175_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s1_p2_q3_pc1_opt4", "Luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u175_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s1_p2_m3_1", "海外", "hǎiwài", "Luar negeri"),
            MatchPairItem("u175_s1_p2_m3_2", "中外", "zhōngwài", "Tiongkok dan luar negeri"),
            MatchPairItem("u175_s1_p2_m3_3", "背景", "bèijǐng", "Latar belakang")
        )
    ),

    Exercise(
        id = "u175_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiongkok dan luar negeri",
        sentenceWithBlank = "中外 (________)",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        correctAnswer = "zhongwai",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "a", "i", "e", "u", "s", "t"),
        audioToSpeak = "中外"
    ),

    Exercise(
        id = "u175_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Latar belakang",
        sentenceWithBlank = "背景 (________)",
        targetHanzi = "背景",
        targetPinyin = "bèijǐng",
        correctAnswer = "beijing",
        keyboardKeys = listOf("b", "e", "i", "j", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "背景"
    ),

    Exercise(
        id = "u175_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 很多 中外 合作 项目。",
        targetPinyin = "Zhèlǐ yǒu hěnduō zhōngwài hézuò xiàngmù.",
        targetTranslation = "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri.",
        correctAnswer = "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri.",
        audioToSpeak = "这里有很多中外合作项目。",
        options = listOf(
            "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri.",
            "Restoran ini sangat mewah.",
            "Kemarin kami berwisata ke Tembok Besar Beijing.",
            "Akhir pekan semua orang suka bermain di luar ruangan."
        )
    ),

    Exercise(
        id = "u175_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 了解 这段 历史 背景。",
        targetPinyin = "Tā fēicháng liǎojiě zhèduàn lìshǐ bèijǐng.",
        targetTranslation = "Dia sangat memahami latar belakang sejarah ini.",
        correctAnswer = "Dia sangat memahami latar belakang sejarah ini.",
        illustrationRes = 0,
        audioToSpeak = "他非常了解这段历史背景。",
        options = listOf(
            "Dia sangat memahami latar belakang sejarah ini.",
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Ini adalah kartu nama saya.",
            "Kami saling bertukar hadiah."
        )
    ),

    Exercise(
        id = "u175_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri.",
        targetHanzi = "这里 有 很多 中外 合作 项目。",
        targetPinyin = "Zhèlǐ yǒu hěnduō zhōngwài hézuò xiàngmù.",
        wordChips = listOf("项目。:xiàngmù.", "有:yǒu", "很多:hěnduō", "合作:hézuò", "这里:Zhèlǐ", "中外:zhōngwài"),
        correctAnswer = "这里,有,很多,中外,合作,项目。",
        illustrationRes = 0,
        audioToSpeak = "这里有很多中外合作项目。"
    ),

    Exercise(
        id = "u175_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat memahami latar belakang sejarah ini.",
        targetHanzi = "他 非常 了解 这段 历史 背景。",
        targetPinyin = "Tā fēicháng liǎojiě zhèduàn lìshǐ bèijǐng.",
        wordChips = listOf("他:Tā", "非常:fēicháng", "历史:lìshǐ", "背景。:bèijǐng.", "这段:zhèduàn", "了解:liǎojiě"),
        correctAnswer = "他,非常,了解,这段,历史,背景。",
        audioToSpeak = "他非常了解这段历史背景。"
    )
)
