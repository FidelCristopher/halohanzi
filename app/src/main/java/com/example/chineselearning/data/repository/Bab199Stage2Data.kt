package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage2Part1Exercises = listOf(
    Exercise(
        id = "u199_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个行业都有自己的规矩",
        targetPinyin = "Měi gè hángyè dōu yǒu zìjǐ de guīju",
        targetTranslation = "Setiap industri memiliki aturannya sendiri.",
        dialogueSpeakerText = "买药一定要去正规的药店",
        dialogueSpeakerPinyin = "Mǎi yào yídìng yào qù zhèngguī de yàodiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("行业:hángyè", "个:gè", "自己:zìjǐ", "有:yǒu", "都:dōu", "每:Měi", "规矩:guīju", "的:de"),
        correctAnswer = "每,个,行业,都,有,自己,的,规矩",
        audioToSpeak = "每个行业都有自己的规矩"
    ),
    Exercise(
        id = "u199_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买药一定要去正规的药店",
        targetPinyin = "Mǎi yào yídìng yào qù zhèngguī de yàodiàn",
        targetTranslation = "Membeli obat harus ke apotek yang resmi.",
        dialogueSpeakerText = "每个行业都有自己的规矩",
        dialogueSpeakerPinyin = "Měi gè hángyè dōu yǒu zìjǐ de guīju",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "的:de", "一定:yídìng", "药店:yàodiàn", "买:Mǎi", "正规:zhèngguī", "药:yào", "要:yào"),
        correctAnswer = "买,药,一定,要,去,正规,的,药店",
        audioToSpeak = "买药一定要去正规的药店"
    ),
    Exercise(
        id = "u199_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个行业都有自己的规矩",
        targetPinyin = "Měi gè hángyè dōu yǒu zìjǐ de guīju",
        targetTranslation = "Setiap industri memiliki aturannya sendiri.",
        sentenceWithBlank = "____ 个 行业 都 有 自己 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每:Měi", "规矩:guīju", "行业:hángyè", "个:gè"),
        correctAnswer = "每,规矩",
        audioToSpeak = "每个行业都有自己的规矩"
    ),
    Exercise(
        id = "u199_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买药一定要去正规的药店",
        targetPinyin = "Mǎi yào yídìng yào qù zhèngguī de yàodiàn",
        targetTranslation = "Membeli obat harus ke apotek yang resmi.",
        sentenceWithBlank = "____ 药 一定 要 去 正规 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "药店:yàodiàn", "去:qù", "的:de"),
        correctAnswer = "买,药店",
        audioToSpeak = "买药一定要去正规的药店"
    ),
    Exercise(
        id = "u199_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规矩",
        targetPinyin = "guīju",
        targetTranslation = "aturan / tata krama",
        correctAnswer = "aturan / tata krama",
        audioToSpeak = "规矩",
        pictureOptions = listOf(
            PictureOption("u199_s2_p1_opt1_1", "aturan / tata krama", "", R.drawable.art_work_clipboard, true),
            PictureOption("u199_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u199_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u199_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正规",
        targetPinyin = "zhèngguī",
        targetTranslation = "resmi / standar",
        correctAnswer = "resmi / standar",
        audioToSpeak = "正规",
        pictureOptions = listOf(
            PictureOption("u199_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u199_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u199_s2_p1_opt2_1", "resmi / standar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u199_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u199_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常规",
        targetPinyin = "chángguī",
        targetTranslation = "rutin / konvensional",
        correctAnswer = "rutin / konvensional",
        audioToSpeak = "常规",
        pictureOptions = listOf(
            PictureOption("u199_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u199_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s2_p1_q3_pc1_opt4", "rutin / konvensional", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u199_s2_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u199_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s2_p1_m3_1", "规矩", "guīju", "aturan / tata krama"),
            MatchPairItem("u199_s2_p1_m3_2", "正规", "zhèngguī", "resmi / standar"),
            MatchPairItem("u199_s2_p1_m3_3", "常规", "chángguī", "rutin / konvensional")
        )
    ),

    Exercise(
        id = "u199_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aturan / tata krama",
        sentenceWithBlank = "规矩 (________)",
        targetHanzi = "规矩",
        targetPinyin = "guīju",
        correctAnswer = "guiju",
        keyboardKeys = listOf("g", "u", "i", "j", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "规矩"
    ),

    Exercise(
        id = "u199_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi / standar",
        sentenceWithBlank = "正规 (________)",
        targetHanzi = "正规",
        targetPinyin = "zhèngguī",
        correctAnswer = "zhenggui",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "i", "a", "o", "s", "t", "l"),
        audioToSpeak = "正规"
    ),

    Exercise(
        id = "u199_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 个 行业 都 有 自己 的 规矩",
        targetPinyin = "Měi gè hángyè dōu yǒu zìjǐ de guīju",
        targetTranslation = "Setiap industri memiliki aturannya sendiri.",
        correctAnswer = "Setiap industri memiliki aturannya sendiri.",
        audioToSpeak = "每个行业都有自己的规矩",
        options = listOf(
            "Setiap industri memiliki aturannya sendiri.",
            "Ini hanyalah pemeriksaan kesehatan rutin.",
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Selama kuliah harus membuat perencanaan karier yang baik."
        )
    ),

    Exercise(
        id = "u199_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 药 一定 要 去 正规 的 药店",
        targetPinyin = "Mǎi yào yídìng yào qù zhèngguī de yàodiàn",
        targetTranslation = "Membeli obat harus ke apotek yang resmi.",
        correctAnswer = "Membeli obat harus ke apotek yang resmi.",
        illustrationRes = 0,
        audioToSpeak = "买药一定要去正规的药店",
        options = listOf(
            "Membeli obat harus ke apotek yang resmi.",
            "Kami membagi tugas menjadi tiga tahap.",
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan."
        )
    ),

    Exercise(
        id = "u199_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap industri memiliki aturannya sendiri.",
        targetHanzi = "每 个 行业 都 有 自己 的 规矩",
        targetPinyin = "Měi gè hángyè dōu yǒu zìjǐ de guīju",
        wordChips = listOf("行业:hángyè", "个:gè", "自己:zìjǐ", "有:yǒu", "都:dōu", "每:Měi", "规矩:guīju", "的:de"),
        correctAnswer = "每,个,行业,都,有,自己,的,规矩",
        illustrationRes = 0,
        audioToSpeak = "每个行业都有自己的规矩"
    ),

    Exercise(
        id = "u199_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membeli obat harus ke apotek yang resmi.",
        targetHanzi = "买 药 一定 要 去 正规 的 药店",
        targetPinyin = "Mǎi yào yídìng yào qù zhèngguī de yàodiàn",
        wordChips = listOf("去:qù", "的:de", "一定:yídìng", "药店:yàodiàn", "买:Mǎi", "正规:zhèngguī", "药:yào", "要:yào"),
        correctAnswer = "买,药,一定,要,去,正规,的,药店",
        audioToSpeak = "买药一定要去正规的药店"
    )
)

val bab199Stage2Part2Exercises = listOf(
    Exercise(
        id = "u199_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正规",
        targetPinyin = "zhèngguī",
        targetTranslation = "resmi / standar",
        correctAnswer = "resmi / standar",
        audioToSpeak = "正规",
        pictureOptions = listOf(
            PictureOption("u199_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s2_p2_opt1_1", "resmi / standar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u199_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u199_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常规",
        targetPinyin = "chángguī",
        targetTranslation = "rutin / konvensional",
        correctAnswer = "rutin / konvensional",
        audioToSpeak = "常规",
        pictureOptions = listOf(
            PictureOption("u199_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u199_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u199_s2_p2_opt2_1", "rutin / konvensional", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u199_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规矩",
        targetPinyin = "guīju",
        targetTranslation = "aturan / tata krama",
        correctAnswer = "aturan / tata krama",
        audioToSpeak = "规矩",
        pictureOptions = listOf(
            PictureOption("u199_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u199_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s2_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u199_s2_p2_q3_pc1_opt4", "aturan / tata krama", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u199_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s2_p2_m3_1", "规矩", "guīju", "aturan / tata krama"),
            MatchPairItem("u199_s2_p2_m3_2", "正规", "zhèngguī", "resmi / standar"),
            MatchPairItem("u199_s2_p2_m3_3", "常规", "chángguī", "rutin / konvensional")
        )
    ),

    Exercise(
        id = "u199_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi / standar",
        sentenceWithBlank = "正规 (________)",
        targetHanzi = "正规",
        targetPinyin = "zhèngguī",
        correctAnswer = "zhenggui",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "i", "a", "o", "s", "t", "l"),
        audioToSpeak = "正规"
    ),

    Exercise(
        id = "u199_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rutin / konvensional",
        sentenceWithBlank = "常规 (________)",
        targetHanzi = "常规",
        targetPinyin = "chángguī",
        correctAnswer = "changgui",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "u", "i", "e", "o", "s", "t", "l"),
        audioToSpeak = "常规"
    ),

    Exercise(
        id = "u199_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 只 是 一 次 常规 的 身体 检查",
        targetPinyin = "Zhè zhǐ shì yí cì chángguī de shēntǐ jiǎnchá",
        targetTranslation = "Ini hanyalah pemeriksaan kesehatan rutin.",
        correctAnswer = "Ini hanyalah pemeriksaan kesehatan rutin.",
        audioToSpeak = "这只是一次常规的身体检查",
        options = listOf(
            "Ini hanyalah pemeriksaan kesehatan rutin.",
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Selama kuliah harus membuat perencanaan karier yang baik.",
            "Kami membagi tugas menjadi tiga tahap."
        )
    ),

    Exercise(
        id = "u199_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 为人 诚实 做事 很 守 规矩",
        targetPinyin = "Tā wéirén chéngshí zuòshì hěn shǒu guīju",
        targetTranslation = "Dia jujur dan sangat menaati aturan dalam bekerja.",
        correctAnswer = "Dia jujur dan sangat menaati aturan dalam bekerja.",
        illustrationRes = 0,
        audioToSpeak = "他为人诚实做事很守规矩",
        options = listOf(
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
            "Kita harus menyikapi kegagalan secara rasional."
        )
    ),

    Exercise(
        id = "u199_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini hanyalah pemeriksaan kesehatan rutin.",
        targetHanzi = "这 只 是 一 次 常规 的 身体 检查",
        targetPinyin = "Zhè zhǐ shì yí cì chángguī de shēntǐ jiǎnchá",
        wordChips = listOf("检查:jiǎnchá", "这:Zhè", "身体:shēntǐ", "一:yí", "是:shì", "的:de", "常规:chángguī", "只:zhǐ", "次:cì"),
        correctAnswer = "这,只,是,一,次,常规,的,身体,检查",
        illustrationRes = 0,
        audioToSpeak = "这只是一次常规的身体检查"
    ),

    Exercise(
        id = "u199_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia jujur dan sangat menaati aturan dalam bekerja.",
        targetHanzi = "他 为人 诚实 做事 很 守 规矩",
        targetPinyin = "Tā wéirén chéngshí zuòshì hěn shǒu guīju",
        wordChips = listOf("规矩:guīju", "他:Tā", "守:shǒu", "做事:zuòshì", "为人:wéirén", "很:hěn", "诚实:chéngshí"),
        correctAnswer = "他,为人,诚实,做事,很,守,规矩",
        audioToSpeak = "他为人诚实做事很守规矩"
    )
)
