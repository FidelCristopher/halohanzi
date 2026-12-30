package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage5Part1Exercises = listOf(
    Exercise(
        id = "u143_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校距这里很近。",
        targetPinyin = "Xuéxiào jù zhèlǐ hěn jìn.",
        targetTranslation = "Sekolah berjarak sangat dekat dari sini.",
        dialogueSpeakerText = "他坐长途汽车。",
        dialogueSpeakerPinyin = "Tā zuò chángtú qìchē.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:zhèlǐ", "学校:Xuéxiào", "很:hěn", "近。:jìn.", "距:jù"),
        correctAnswer = "学校,距,这里,很,近。",
        audioToSpeak = "学校距这里很近。"
    ),
    Exercise(
        id = "u143_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他坐长途汽车。",
        targetPinyin = "Tā zuò chángtú qìchē.",
        targetTranslation = "Dia naik bus jarak jauh.",
        dialogueSpeakerText = "学校距这里很近。",
        dialogueSpeakerPinyin = "Xuéxiào jù zhèlǐ hěn jìn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "汽车。:qìchē.", "坐:zuò", "长途:chángtú"),
        correctAnswer = "他,坐,长途,汽车。",
        audioToSpeak = "他坐长途汽车。"
    ),
    Exercise(
        id = "u143_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校距这里很近。",
        targetPinyin = "Xuéxiào jù zhèlǐ hěn jìn.",
        targetTranslation = "Sekolah berjarak sangat dekat dari sini.",
        sentenceWithBlank = "____ 距 这里 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "近。:jìn.", "这里:zhèlǐ", "很:hěn"),
        correctAnswer = "学校,近。",
        audioToSpeak = "学校距这里很近。"
    ),
    Exercise(
        id = "u143_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他坐长途汽车。",
        targetPinyin = "Tā zuò chángtú qìchē.",
        targetTranslation = "Dia naik bus jarak jauh.",
        sentenceWithBlank = "____ 坐 长途 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "汽车。:qìchē.", "坐:zuò", "长途:chángtú"),
        correctAnswer = "他,汽车。",
        audioToSpeak = "他坐长途汽车。"
    ),
    Exercise(
        id = "u143_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距",
        targetPinyin = "jù",
        targetTranslation = "berjarak dari",
        correctAnswer = "berjarak dari",
        audioToSpeak = "距",
        pictureOptions = listOf(
            PictureOption("u143_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s5_p1_opt1_1", "berjarak dari", "", R.drawable.art_fam_home, true),
            PictureOption("u143_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u143_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        targetTranslation = "kesenjangan, jarak",
        correctAnswer = "kesenjangan, jarak",
        audioToSpeak = "差距",
        pictureOptions = listOf(
            PictureOption("u143_s5_p1_opt2_1", "kesenjangan, jarak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u143_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u143_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u143_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长途",
        targetPinyin = "chángtú",
        targetTranslation = "jarak jauh",
        correctAnswer = "jarak jauh",
        audioToSpeak = "长途",
        pictureOptions = listOf(
            PictureOption("u143_s5_p1_q3_pc1_opt4", "jarak jauh", "", R.drawable.art_body_height, true),
            PictureOption("u143_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u143_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u143_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s5_p1_m3_1", "距", "jù", "berjarak dari"),
            MatchPairItem("u143_s5_p1_m3_2", "差距", "chājù", "kesenjangan, jarak"),
            MatchPairItem("u143_s5_p1_m3_3", "长途", "chángtú", "jarak jauh")
        )
    ),

    Exercise(
        id = "u143_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjarak dari",
        sentenceWithBlank = "距 (________)",
        targetHanzi = "距",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "距"
    ),

    Exercise(
        id = "u143_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesenjangan, jarak",
        sentenceWithBlank = "差距 (________)",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        correctAnswer = "chaju",
        keyboardKeys = listOf("c", "h", "a", "j", "u", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "差距"
    ),

    Exercise(
        id = "u143_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 距 这里 很 近。",
        targetPinyin = "Xuéxiào jù zhèlǐ hěn jìn.",
        targetTranslation = "Sekolah berjarak sangat dekat dari sini.",
        correctAnswer = "Sekolah berjarak sangat dekat dari sini.",
        audioToSpeak = "学校距这里很近。",
        options = listOf(
            "Sekolah berjarak sangat dekat dari sini.",
            "Kita membutuhkan lebih banyak ruang bebas.",
            "Kotak ini berbentuk persegi.",
            "Silakan berjalan menyusuri jalan ini."
        )
    ),

    Exercise(
        id = "u143_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 坐 长途 汽车。",
        targetPinyin = "Tā zuò chángtú qìchē.",
        targetTranslation = "Dia naik bus jarak jauh.",
        correctAnswer = "Dia naik bus jarak jauh.",
        illustrationRes = 0,
        audioToSpeak = "他坐长途汽车。",
        options = listOf(
            "Dia naik bus jarak jauh.",
            "Selisih nilai kedua orang itu tidak besar.",
            "Setelah perjalanan jarak jauh semua orang sangat lelah.",
            "Kisah ini sudah sangat kuno."
        )
    ),

    Exercise(
        id = "u143_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah berjarak sangat dekat dari sini.",
        targetHanzi = "学校 距 这里 很 近。",
        targetPinyin = "Xuéxiào jù zhèlǐ hěn jìn.",
        wordChips = listOf("这里:zhèlǐ", "学校:Xuéxiào", "很:hěn", "近。:jìn.", "距:jù"),
        correctAnswer = "学校,距,这里,很,近。",
        illustrationRes = 0,
        audioToSpeak = "学校距这里很近。"
    ),

    Exercise(
        id = "u143_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia naik bus jarak jauh.",
        targetHanzi = "他 坐 长途 汽车。",
        targetPinyin = "Tā zuò chángtú qìchē.",
        wordChips = listOf("他:Tā", "汽车。:qìchē.", "坐:zuò", "长途:chángtú"),
        correctAnswer = "他,坐,长途,汽车。",
        audioToSpeak = "他坐长途汽车。"
    )
)

val bab143Stage5Part2Exercises = listOf(
    Exercise(
        id = "u143_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        targetTranslation = "kesenjangan, jarak",
        correctAnswer = "kesenjangan, jarak",
        audioToSpeak = "差距",
        pictureOptions = listOf(
            PictureOption("u143_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u143_s5_p2_opt1_1", "kesenjangan, jarak", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u143_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长途",
        targetPinyin = "chángtú",
        targetTranslation = "jarak jauh",
        correctAnswer = "jarak jauh",
        audioToSpeak = "长途",
        pictureOptions = listOf(
            PictureOption("u143_s5_p2_opt2_1", "jarak jauh", "", R.drawable.art_body_height, true),
            PictureOption("u143_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u143_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u143_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距",
        targetPinyin = "jù",
        targetTranslation = "berjarak dari",
        correctAnswer = "berjarak dari",
        audioToSpeak = "距",
        pictureOptions = listOf(
            PictureOption("u143_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s5_p2_q3_pc1_opt1", "berjarak dari", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u143_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s5_p2_m3_1", "距", "jù", "berjarak dari"),
            MatchPairItem("u143_s5_p2_m3_2", "差距", "chājù", "kesenjangan, jarak"),
            MatchPairItem("u143_s5_p2_m3_3", "长途", "chángtú", "jarak jauh")
        )
    ),

    Exercise(
        id = "u143_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesenjangan, jarak",
        sentenceWithBlank = "差距 (________)",
        targetHanzi = "差距",
        targetPinyin = "chājù",
        correctAnswer = "chaju",
        keyboardKeys = listOf("c", "h", "a", "j", "u", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "差距"
    ),

    Exercise(
        id = "u143_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak jauh",
        sentenceWithBlank = "长途 (________)",
        targetHanzi = "长途",
        targetPinyin = "chángtú",
        correctAnswer = "changtu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "t", "u", "e", "i", "o", "s", "l"),
        audioToSpeak = "长途"
    ),

    Exercise(
        id = "u143_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两人 的 成绩 差距 不 大。",
        targetPinyin = "Liǎngrén de chéngjì chājù bù dà.",
        targetTranslation = "Selisih nilai kedua orang itu tidak besar.",
        correctAnswer = "Selisih nilai kedua orang itu tidak besar.",
        audioToSpeak = "两人的成绩差距不大。",
        options = listOf(
            "Selisih nilai kedua orang itu tidak besar.",
            "Kotak ini berbentuk persegi.",
            "Silakan berjalan menyusuri jalan ini.",
            "Lihat masalah dari sisi yang berbeda."
        )
    ),

    Exercise(
        id = "u143_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长途 旅行 后 大家 很 累。",
        targetPinyin = "Chángtú lǚxíng hòu dàjiā hěn lèi.",
        targetTranslation = "Setelah perjalanan jarak jauh semua orang sangat lelah.",
        correctAnswer = "Setelah perjalanan jarak jauh semua orang sangat lelah.",
        illustrationRes = 0,
        audioToSpeak = "长途旅行后大家很累。",
        options = listOf(
            "Setelah perjalanan jarak jauh semua orang sangat lelah.",
            "Selisih nilai kedua orang itu tidak besar.",
            "Kisah ini sudah sangat kuno.",
            "Kamar sudah bersih menyeluruh."
        )
    ),

    Exercise(
        id = "u143_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selisih nilai kedua orang itu tidak besar.",
        targetHanzi = "两人 的 成绩 差距 不 大。",
        targetPinyin = "Liǎngrén de chéngjì chājù bù dà.",
        wordChips = listOf("成绩:chéngjì", "差距:chājù", "大。:dà.", "不:bù", "两人:Liǎngrén", "的:de"),
        correctAnswer = "两人,的,成绩,差距,不,大。",
        illustrationRes = 0,
        audioToSpeak = "两人的成绩差距不大。"
    ),

    Exercise(
        id = "u143_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah perjalanan jarak jauh semua orang sangat lelah.",
        targetHanzi = "长途 旅行 后 大家 很 累。",
        targetPinyin = "Chángtú lǚxíng hòu dàjiā hěn lèi.",
        wordChips = listOf("累。:lèi.", "旅行:lǚxíng", "长途:Chángtú", "很:hěn", "后:hòu", "大家:dàjiā"),
        correctAnswer = "长途,旅行,后,大家,很,累。",
        audioToSpeak = "长途旅行后大家很累。"
    )
)
