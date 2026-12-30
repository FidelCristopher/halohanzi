package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage4Part1Exercises = listOf(
    Exercise(
        id = "u184_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的表演很完美。",
        targetPinyin = "Jīntiān de biǎoyǎn hěn wánměi.",
        targetTranslation = "Pertunjukan hari ini sangat sempurna.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "表演:biǎoyǎn", "很:hěn", "今天:Jīntiān", "完美。:wánměi."),
        correctAnswer = "今天,的,表演,很,完美。",
        audioToSpeak = "今天的表演很完美。"
    ),
    Exercise(
        id = "u184_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里环境很优美。",
        targetPinyin = "Zhè lǐ huánjìng hěn yōuměi.",
        targetTranslation = "Lingkungan di sini sangat indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "很:hěn", "这:Zhè", "优美。:yōuměi.", "环境:huánjìng"),
        correctAnswer = "这,里,环境,很,优美。",
        audioToSpeak = "这里环境很优美。"
    ),
    Exercise(
        id = "u184_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的表演很完美。",
        targetPinyin = "Jīntiān de biǎoyǎn hěn wánměi.",
        targetTranslation = "Pertunjukan hari ini sangat sempurna.",
        sentenceWithBlank = "____ 的 表演 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "完美。:wánměi.", "的:de", "表演:biǎoyǎn"),
        correctAnswer = "今天,完美。",
        audioToSpeak = "今天的表演很完美。"
    ),
    Exercise(
        id = "u184_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里环境很优美。",
        targetPinyin = "Zhè lǐ huánjìng hěn yōuměi.",
        targetTranslation = "Lingkungan di sini sangat indah.",
        sentenceWithBlank = "____ 里 环境 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "优美。:yōuměi.", "里:lǐ", "很:hěn"),
        correctAnswer = "这,优美。",
        audioToSpeak = "这里环境很优美。"
    ),
    Exercise(
        id = "u184_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完美",
        targetPinyin = "wánměi",
        targetTranslation = "sempurna",
        correctAnswer = "sempurna",
        audioToSpeak = "完美",
        pictureOptions = listOf(
            PictureOption("u184_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s4_p1_opt1_1", "sempurna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u184_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u184_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        targetTranslation = "indah, anggun",
        correctAnswer = "indah, anggun",
        audioToSpeak = "优美",
        pictureOptions = listOf(
            PictureOption("u184_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s4_p1_opt2_1", "indah, anggun", "", R.drawable.art_hobby_painting, true),
            PictureOption("u184_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高度",
        targetPinyin = "gāodù",
        targetTranslation = "ketinggian; sangat tinggi",
        correctAnswer = "ketinggian; sangat tinggi",
        audioToSpeak = "高度",
        pictureOptions = listOf(
            PictureOption("u184_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s4_p1_q3_pc1_opt1", "ketinggian; sangat tinggi", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u184_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s4_p1_m3_1", "完美", "wánměi", "sempurna"),
            MatchPairItem("u184_s4_p1_m3_2", "优美", "yōuměi", "indah, anggun"),
            MatchPairItem("u184_s4_p1_m3_3", "高度", "gāodù", "ketinggian; sangat tinggi")
        )
    ),

    Exercise(
        id = "u184_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sempurna",
        sentenceWithBlank = "完美 (________)",
        targetHanzi = "完美",
        targetPinyin = "wánměi",
        correctAnswer = "wanmei",
        keyboardKeys = listOf("w", "a", "n", "m", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "完美"
    ),

    Exercise(
        id = "u184_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah, anggun",
        sentenceWithBlank = "优美 (________)",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        correctAnswer = "youmei",
        keyboardKeys = listOf("y", "o", "u", "m", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "优美"
    ),

    Exercise(
        id = "u184_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 表演 很 完美。",
        targetPinyin = "Jīntiān de biǎoyǎn hěn wánměi.",
        targetTranslation = "Pertunjukan hari ini sangat sempurna.",
        correctAnswer = "Pertunjukan hari ini sangat sempurna.",
        audioToSpeak = "今天的表演很完美。",
        options = listOf(
            "Pertunjukan hari ini sangat sempurna.",
            "Manajer menyetujui rencana tersebut.",
            "Guru sudah menyetujui izin libur saya.",
            "Banyak orang menyukai foto ini."
        )
    ),

    Exercise(
        id = "u184_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 里 环境 很 优美。",
        targetPinyin = "Zhè lǐ huánjìng hěn yōuměi.",
        targetTranslation = "Lingkungan di sini sangat indah.",
        correctAnswer = "Lingkungan di sini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这里环境很优美。",
        options = listOf(
            "Lingkungan di sini sangat indah.",
            "Tarian yang ia bawakan sangat anggun.",
            "Ia kekurangan pengalaman kerja.",
            "Saya berutang sepuluh yuan padanya."
        )
    ),

    Exercise(
        id = "u184_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan hari ini sangat sempurna.",
        targetHanzi = "今天 的 表演 很 完美。",
        targetPinyin = "Jīntiān de biǎoyǎn hěn wánměi.",
        wordChips = listOf("的:de", "表演:biǎoyǎn", "很:hěn", "今天:Jīntiān", "完美。:wánměi."),
        correctAnswer = "今天,的,表演,很,完美。",
        illustrationRes = 0,
        audioToSpeak = "今天的表演很完美。"
    ),

    Exercise(
        id = "u184_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkungan di sini sangat indah.",
        targetHanzi = "这 里 环境 很 优美。",
        targetPinyin = "Zhè lǐ huánjìng hěn yōuměi.",
        wordChips = listOf("里:lǐ", "很:hěn", "这:Zhè", "优美。:yōuměi.", "环境:huánjìng"),
        correctAnswer = "这,里,环境,很,优美。",
        audioToSpeak = "这里环境很优美。"
    )
)

val bab184Stage4Part2Exercises = listOf(
    Exercise(
        id = "u184_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        targetTranslation = "indah, anggun",
        correctAnswer = "indah, anggun",
        audioToSpeak = "优美",
        pictureOptions = listOf(
            PictureOption("u184_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s4_p2_opt1_1", "indah, anggun", "", R.drawable.art_hobby_painting, true),
            PictureOption("u184_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高度",
        targetPinyin = "gāodù",
        targetTranslation = "ketinggian; sangat tinggi",
        correctAnswer = "ketinggian; sangat tinggi",
        audioToSpeak = "高度",
        pictureOptions = listOf(
            PictureOption("u184_s4_p2_opt2_1", "ketinggian; sangat tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u184_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u184_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完美",
        targetPinyin = "wánměi",
        targetTranslation = "sempurna",
        correctAnswer = "sempurna",
        audioToSpeak = "完美",
        pictureOptions = listOf(
            PictureOption("u184_s4_p2_q3_pc1_opt1", "sempurna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u184_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s4_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u184_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s4_p2_m3_1", "完美", "wánměi", "sempurna"),
            MatchPairItem("u184_s4_p2_m3_2", "优美", "yōuměi", "indah, anggun"),
            MatchPairItem("u184_s4_p2_m3_3", "高度", "gāodù", "ketinggian; sangat tinggi")
        )
    ),

    Exercise(
        id = "u184_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah, anggun",
        sentenceWithBlank = "优美 (________)",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        correctAnswer = "youmei",
        keyboardKeys = listOf("y", "o", "u", "m", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "优美"
    ),

    Exercise(
        id = "u184_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketinggian; sangat tinggi",
        sentenceWithBlank = "高度 (________)",
        targetHanzi = "高度",
        targetPinyin = "gāodù",
        correctAnswer = "gaodu",
        keyboardKeys = listOf("g", "a", "o", "d", "u", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "高度"
    ),

    Exercise(
        id = "u184_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 山 的 高度 是 一千米。",
        targetPinyin = "Zhèzuò shān de gāodù shì yìqiānmǐ.",
        targetTranslation = "Ketinggian gunung ini adalah seribu meter.",
        correctAnswer = "Ketinggian gunung ini adalah seribu meter.",
        audioToSpeak = "这座山的高度是一千米。",
        options = listOf(
            "Ketinggian gunung ini adalah seribu meter.",
            "Guru sudah menyetujui izin libur saya.",
            "Banyak orang menyukai foto ini.",
            "Pertunjukan hari ini sangat sempurna."
        )
    ),

    Exercise(
        id = "u184_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 跳 的 舞 非常 优美。",
        targetPinyin = "Tā tiào de wǔ fēicháng yōuměi.",
        targetTranslation = "Tarian yang ia bawakan sangat anggun.",
        correctAnswer = "Tarian yang ia bawakan sangat anggun.",
        illustrationRes = 0,
        audioToSpeak = "她跳的舞非常优美。",
        options = listOf(
            "Tarian yang ia bawakan sangat anggun.",
            "Ia kekurangan pengalaman kerja.",
            "Saya berutang sepuluh yuan padanya.",
            "Setiap orang memiliki kekurangannya sendiri."
        )
    ),

    Exercise(
        id = "u184_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketinggian gunung ini adalah seribu meter.",
        targetHanzi = "这座 山 的 高度 是 一千米。",
        targetPinyin = "Zhèzuò shān de gāodù shì yìqiānmǐ.",
        wordChips = listOf("山:shān", "是:shì", "这座:Zhèzuò", "一千米。:yìqiānmǐ.", "高度:gāodù", "的:de"),
        correctAnswer = "这座,山,的,高度,是,一千米。",
        illustrationRes = 0,
        audioToSpeak = "这座山的高度是一千米。"
    ),

    Exercise(
        id = "u184_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tarian yang ia bawakan sangat anggun.",
        targetHanzi = "她 跳 的 舞 非常 优美。",
        targetPinyin = "Tā tiào de wǔ fēicháng yōuměi.",
        wordChips = listOf("的:de", "她:Tā", "舞:wǔ", "跳:tiào", "优美。:yōuměi.", "非常:fēicháng"),
        correctAnswer = "她,跳,的,舞,非常,优美。",
        audioToSpeak = "她跳的舞非常优美。"
    )
)
