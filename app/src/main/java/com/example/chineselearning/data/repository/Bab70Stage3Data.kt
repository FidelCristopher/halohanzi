package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage3Part1Exercises = listOf(
    Exercise(
        id = "u70_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是有名歌手。",
        targetPinyin = "Tā shì yǒumíng gēshǒu.",
        targetTranslation = "Dia adalah penyanyi terkenal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("歌手。:gēshǒu.", "有名:yǒumíng", "是:shì", "她:Tā"),
        correctAnswer = "她,是,有名,歌手。",
        audioToSpeak = "她是有名歌手。"
    ),
    Exercise(
        id = "u70_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "记者在采访他。",
        targetPinyin = "Jìzhě zài cǎifǎng tā.",
        targetTranslation = "Wartawan sedang mewawancarainya.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("记者:Jìzhě", "在:zài", "他。:tā.", "采访:cǎifǎng"),
        correctAnswer = "记者,在,采访,他。",
        audioToSpeak = "记者在采访他。"
    ),
    Exercise(
        id = "u70_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是有名歌手。",
        targetPinyin = "Tā shì yǒumíng gēshǒu.",
        targetTranslation = "Dia adalah penyanyi terkenal.",
        sentenceWithBlank = "____ 是 有名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "歌手。:gēshǒu.", "有名:yǒumíng", "是:shì"),
        correctAnswer = "她,歌手。",
        audioToSpeak = "她是有名歌手。"
    ),
    Exercise(
        id = "u70_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "记者在采访他。",
        targetPinyin = "Jìzhě zài cǎifǎng tā.",
        targetTranslation = "Wartawan sedang mewawancarainya.",
        sentenceWithBlank = "____ 在 采访 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("记者:Jìzhě", "他。:tā.", "在:zài", "采访:cǎifǎng"),
        correctAnswer = "记者,他。",
        audioToSpeak = "记者在采访他。"
    ),
    Exercise(
        id = "u70_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌手",
        targetPinyin = "gēshǒu",
        targetTranslation = "Penyanyi",
        correctAnswer = "Penyanyi",
        audioToSpeak = "歌手",
        pictureOptions = listOf(
            PictureOption("u70_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u70_s3_p1_opt1_1", "Penyanyi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u70_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u70_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        targetTranslation = "Aktor / pemeran",
        correctAnswer = "Aktor / pemeran",
        audioToSpeak = "演员",
        pictureOptions = listOf(
            PictureOption("u70_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u70_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s3_p1_opt2_1", "Aktor / pemeran", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u70_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记者",
        targetPinyin = "jìzhě",
        targetTranslation = "Wartawan / reporter",
        correctAnswer = "Wartawan / reporter",
        audioToSpeak = "记者",
        pictureOptions = listOf(
            PictureOption("u70_s3_p1_q3_pc1_opt2", "Wartawan / reporter", "", R.drawable.art_edu_notebook, true),
            PictureOption("u70_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u70_s3_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u70_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p1_m3_1", "歌手", "gēshǒu", "Penyanyi"),
            MatchPairItem("u70_s3_p1_m3_2", "演员", "yǎnyuán", "Aktor / pemeran"),
            MatchPairItem("u70_s3_p1_m3_3", "记者", "jìzhě", "Wartawan / reporter")
        )
    ),

    Exercise(
        id = "u70_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penyanyi",
        sentenceWithBlank = "歌手 (________)",
        targetHanzi = "歌手",
        targetPinyin = "gēshǒu",
        correctAnswer = "geshou",
        keyboardKeys = listOf("g", "e", "s", "h", "o", "u", "a", "i", "n", "t", "l", "m"),
        audioToSpeak = "歌手"
    ),

    Exercise(
        id = "u70_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aktor / pemeran",
        sentenceWithBlank = "演员 (________)",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        correctAnswer = "yanyuan",
        keyboardKeys = listOf("y", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "演员"
    ),

    Exercise(
        id = "u70_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 有名 歌手。",
        targetPinyin = "Tā shì yǒumíng gēshǒu.",
        targetTranslation = "Dia adalah penyanyi terkenal.",
        correctAnswer = "Dia adalah penyanyi terkenal.",
        audioToSpeak = "她是有名歌手。",
        options = listOf(
            "Dia adalah penyanyi terkenal.",
            "Pengacara itu telah membantu banyak orang.",
            "Wartawan sedang mewawancarainya.",
            "Akting aktor ini sangat memukau."
        )
    ),

    Exercise(
        id = "u70_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "记者 在 采访 他。",
        targetPinyin = "Jìzhě zài cǎifǎng tā.",
        targetTranslation = "Wartawan sedang mewawancarainya.",
        correctAnswer = "Wartawan sedang mewawancarainya.",
        illustrationRes = 0,
        audioToSpeak = "记者在采访他。",
        options = listOf(
            "Wartawan sedang mewawancarainya.",
            "Ayah saya seorang koki.",
            "Kita pergi makan ke kantin.",
            "Para pekerja pabrik bekerja sangat keras."
        )
    ),

    Exercise(
        id = "u70_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah penyanyi terkenal.",
        targetHanzi = "她 是 有名 歌手。",
        targetPinyin = "Tā shì yǒumíng gēshǒu.",
        wordChips = listOf("歌手。:gēshǒu.", "有名:yǒumíng", "是:shì", "她:Tā"),
        correctAnswer = "她,是,有名,歌手。",
        illustrationRes = 0,
        audioToSpeak = "她是有名歌手。"
    ),

    Exercise(
        id = "u70_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wartawan sedang mewawancarainya.",
        targetHanzi = "记者 在 采访 他。",
        targetPinyin = "Jìzhě zài cǎifǎng tā.",
        wordChips = listOf("记者:Jìzhě", "在:zài", "他。:tā.", "采访:cǎifǎng"),
        correctAnswer = "记者,在,采访,他。",
        audioToSpeak = "记者在采访他。"
    )
)

val bab70Stage3Part2Exercises = listOf(
    Exercise(
        id = "u70_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        targetTranslation = "Aktor / pemeran",
        correctAnswer = "Aktor / pemeran",
        audioToSpeak = "演员",
        pictureOptions = listOf(
            PictureOption("u70_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u70_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s3_p2_opt1_1", "Aktor / pemeran", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u70_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记者",
        targetPinyin = "jìzhě",
        targetTranslation = "Wartawan / reporter",
        correctAnswer = "Wartawan / reporter",
        audioToSpeak = "记者",
        pictureOptions = listOf(
            PictureOption("u70_s3_p2_opt2_1", "Wartawan / reporter", "", R.drawable.art_edu_notebook, true),
            PictureOption("u70_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u70_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌手",
        targetPinyin = "gēshǒu",
        targetTranslation = "Penyanyi",
        correctAnswer = "Penyanyi",
        audioToSpeak = "歌手",
        pictureOptions = listOf(
            PictureOption("u70_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u70_s3_p2_q3_pc1_opt1", "Penyanyi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u70_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u70_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p2_m3_1", "歌手", "gēshǒu", "Penyanyi"),
            MatchPairItem("u70_s3_p2_m3_2", "演员", "yǎnyuán", "Aktor / pemeran"),
            MatchPairItem("u70_s3_p2_m3_3", "记者", "jìzhě", "Wartawan / reporter")
        )
    ),

    Exercise(
        id = "u70_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aktor / pemeran",
        sentenceWithBlank = "演员 (________)",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        correctAnswer = "yanyuan",
        keyboardKeys = listOf("y", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "演员"
    ),

    Exercise(
        id = "u70_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wartawan / reporter",
        sentenceWithBlank = "记者 (________)",
        targetHanzi = "记者",
        targetPinyin = "jìzhě",
        correctAnswer = "jizhe",
        keyboardKeys = listOf("j", "i", "z", "h", "e", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "记者"
    ),

    Exercise(
        id = "u70_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 演员 的 表演 非常 精彩。",
        targetPinyin = "Zhèwèi yǎnyuán de biǎoyǎn fēicháng jīngcǎi.",
        targetTranslation = "Akting aktor ini sangat memukau.",
        correctAnswer = "Akting aktor ini sangat memukau.",
        audioToSpeak = "这位演员的表演非常精彩。",
        options = listOf(
            "Akting aktor ini sangat memukau.",
            "Dia adalah penyanyi terkenal.",
            "Wartawan sedang mewawancarainya.",
            "Banyak wartawan datang meliput acara ini."
        )
    ),

    Exercise(
        id = "u70_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 记者 来 报道 这场 活动。",
        targetPinyin = "Hěnduō jìzhě lái bàodào zhèchǎng huódòng.",
        targetTranslation = "Banyak wartawan datang meliput acara ini.",
        correctAnswer = "Banyak wartawan datang meliput acara ini.",
        illustrationRes = 0,
        audioToSpeak = "很多记者来报道这场活动。",
        options = listOf(
            "Banyak wartawan datang meliput acara ini.",
            "Kita pergi makan ke kantin.",
            "Para pekerja pabrik bekerja sangat keras.",
            "Makanan di kantin sekolah sangat enak."
        )
    ),

    Exercise(
        id = "u70_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akting aktor ini sangat memukau.",
        targetHanzi = "这位 演员 的 表演 非常 精彩。",
        targetPinyin = "Zhèwèi yǎnyuán de biǎoyǎn fēicháng jīngcǎi.",
        wordChips = listOf("的:de", "表演:biǎoyǎn", "这位:Zhèwèi", "精彩。:jīngcǎi.", "演员:yǎnyuán", "非常:fēicháng"),
        correctAnswer = "这位,演员,的,表演,非常,精彩。",
        illustrationRes = 0,
        audioToSpeak = "这位演员的表演非常精彩。"
    ),

    Exercise(
        id = "u70_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak wartawan datang meliput acara ini.",
        targetHanzi = "很多 记者 来 报道 这场 活动。",
        targetPinyin = "Hěnduō jìzhě lái bàodào zhèchǎng huódòng.",
        wordChips = listOf("报道:bàodào", "记者:jìzhě", "这场:zhèchǎng", "活动。:huódòng.", "很多:Hěnduō", "来:lái"),
        correctAnswer = "很多,记者,来,报道,这场,活动。",
        audioToSpeak = "很多记者来报道这场活动。"
    )
)
