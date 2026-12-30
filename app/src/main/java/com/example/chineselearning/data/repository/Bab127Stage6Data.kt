package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage6Part1Exercises = listOf(
    Exercise(
        id = "u127_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很主动帮忙。",
        targetPinyin = "Tā hěn zhǔdòng bāngmáng.",
        targetTranslation = "Dia sangat proaktif membantu.",
        dialogueSpeakerText = "学校提倡绿色出行。",
        dialogueSpeakerPinyin = "Xuéxiào tíchàng lǜsè chūxíng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "帮忙。:bāngmáng.", "主动:zhǔdòng", "她:Tā"),
        correctAnswer = "她,很,主动,帮忙。",
        audioToSpeak = "她很主动帮忙。"
    ),
    Exercise(
        id = "u127_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校提倡绿色出行。",
        targetPinyin = "Xuéxiào tíchàng lǜsè chūxíng.",
        targetTranslation = "Sekolah menganjurkan perjalanan ramah lingkungan.",
        dialogueSpeakerText = "她很主动帮忙。",
        dialogueSpeakerPinyin = "Tā hěn zhǔdòng bāngmáng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提倡:tíchàng", "出行。:chūxíng.", "学校:Xuéxiào", "绿色:lǜsè"),
        correctAnswer = "学校,提倡,绿色,出行。",
        audioToSpeak = "学校提倡绿色出行。"
    ),
    Exercise(
        id = "u127_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很主动帮忙。",
        targetPinyin = "Tā hěn zhǔdòng bāngmáng.",
        targetTranslation = "Dia sangat proaktif membantu.",
        sentenceWithBlank = "____ 很 主动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "帮忙。:bāngmáng.", "很:hěn", "主动:zhǔdòng"),
        correctAnswer = "她,帮忙。",
        audioToSpeak = "她很主动帮忙。"
    ),
    Exercise(
        id = "u127_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校提倡绿色出行。",
        targetPinyin = "Xuéxiào tíchàng lǜsè chūxíng.",
        targetTranslation = "Sekolah menganjurkan perjalanan ramah lingkungan.",
        sentenceWithBlank = "____ 提倡 绿色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "出行。:chūxíng.", "提倡:tíchàng", "绿色:lǜsè"),
        correctAnswer = "学校,出行。",
        audioToSpeak = "学校提倡绿色出行。"
    ),
    Exercise(
        id = "u127_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主动",
        targetPinyin = "zhǔdòng",
        targetTranslation = "proaktif, berinisiatif",
        correctAnswer = "proaktif, berinisiatif",
        audioToSpeak = "主动",
        pictureOptions = listOf(
            PictureOption("u127_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u127_s6_p1_opt1_1", "proaktif, berinisiatif", "", R.drawable.art_nature_bird, true),
            PictureOption("u127_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u127_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        targetTranslation = "mendorong, memicu",
        correctAnswer = "mendorong, memicu",
        audioToSpeak = "促使",
        pictureOptions = listOf(
            PictureOption("u127_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u127_s6_p1_opt2_1", "mendorong, memicu", "", R.drawable.art_trans_go, true),
            PictureOption("u127_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u127_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提倡",
        targetPinyin = "tíchàng",
        targetTranslation = "menganjurkan",
        correctAnswer = "menganjurkan",
        audioToSpeak = "提倡",
        pictureOptions = listOf(
            PictureOption("u127_s6_p1_q3_pc1_opt3", "menganjurkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u127_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u127_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u127_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s6_p1_m3_1", "主动", "zhǔdòng", "proaktif, berinisiatif"),
            MatchPairItem("u127_s6_p1_m3_2", "促使", "cùshǐ", "mendorong, memicu"),
            MatchPairItem("u127_s6_p1_m3_3", "提倡", "tíchàng", "menganjurkan")
        )
    ),

    Exercise(
        id = "u127_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proaktif, berinisiatif",
        sentenceWithBlank = "主动 (________)",
        targetHanzi = "主动",
        targetPinyin = "zhǔdòng",
        correctAnswer = "zhudong",
        keyboardKeys = listOf("z", "h", "u", "d", "o", "n", "g", "a", "e", "i", "s", "t"),
        audioToSpeak = "主动"
    ),

    Exercise(
        id = "u127_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong, memicu",
        sentenceWithBlank = "促使 (________)",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        correctAnswer = "cushi",
        keyboardKeys = listOf("c", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "促使"
    ),

    Exercise(
        id = "u127_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 主动 帮忙。",
        targetPinyin = "Tā hěn zhǔdòng bāngmáng.",
        targetTranslation = "Dia sangat proaktif membantu.",
        correctAnswer = "Dia sangat proaktif membantu.",
        audioToSpeak = "她很主动帮忙。",
        options = listOf(
            "Dia sangat proaktif membantu.",
            "Dia mahir dalam lomba lompat tinggi.",
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
            "Adik laki-laki meraih juara pertama di lomba lompat jauh."
        )
    ),

    Exercise(
        id = "u127_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 提倡 绿色 出行。",
        targetPinyin = "Xuéxiào tíchàng lǜsè chūxíng.",
        targetTranslation = "Sekolah menganjurkan perjalanan ramah lingkungan.",
        correctAnswer = "Sekolah menganjurkan perjalanan ramah lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "学校提倡绿色出行。",
        options = listOf(
            "Sekolah menganjurkan perjalanan ramah lingkungan.",
            "Dia sangat proaktif membantu.",
            "Hal ini mendorong dia untuk membuat perubahan.",
            "Kita harus berinisiatif menyapa tetangga."
        )
    ),

    Exercise(
        id = "u127_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat proaktif membantu.",
        targetHanzi = "她 很 主动 帮忙。",
        targetPinyin = "Tā hěn zhǔdòng bāngmáng.",
        wordChips = listOf("很:hěn", "帮忙。:bāngmáng.", "主动:zhǔdòng", "她:Tā"),
        correctAnswer = "她,很,主动,帮忙。",
        illustrationRes = 0,
        audioToSpeak = "她很主动帮忙。"
    ),

    Exercise(
        id = "u127_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah menganjurkan perjalanan ramah lingkungan.",
        targetHanzi = "学校 提倡 绿色 出行。",
        targetPinyin = "Xuéxiào tíchàng lǜsè chūxíng.",
        wordChips = listOf("提倡:tíchàng", "出行。:chūxíng.", "学校:Xuéxiào", "绿色:lǜsè"),
        correctAnswer = "学校,提倡,绿色,出行。",
        audioToSpeak = "学校提倡绿色出行。"
    )
)

val bab127Stage6Part2Exercises = listOf(
    Exercise(
        id = "u127_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        targetTranslation = "mendorong, memicu",
        correctAnswer = "mendorong, memicu",
        audioToSpeak = "促使",
        pictureOptions = listOf(
            PictureOption("u127_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u127_s6_p2_opt1_1", "mendorong, memicu", "", R.drawable.art_trans_go, true),
            PictureOption("u127_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u127_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u127_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提倡",
        targetPinyin = "tíchàng",
        targetTranslation = "menganjurkan",
        correctAnswer = "menganjurkan",
        audioToSpeak = "提倡",
        pictureOptions = listOf(
            PictureOption("u127_s6_p2_opt2_1", "menganjurkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u127_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u127_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u127_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u127_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主动",
        targetPinyin = "zhǔdòng",
        targetTranslation = "proaktif, berinisiatif",
        correctAnswer = "proaktif, berinisiatif",
        audioToSpeak = "主动",
        pictureOptions = listOf(
            PictureOption("u127_s6_p2_q3_pc1_opt2", "proaktif, berinisiatif", "", R.drawable.art_nature_bird, true),
            PictureOption("u127_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u127_s6_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u127_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s6_p2_m3_1", "主动", "zhǔdòng", "proaktif, berinisiatif"),
            MatchPairItem("u127_s6_p2_m3_2", "促使", "cùshǐ", "mendorong, memicu"),
            MatchPairItem("u127_s6_p2_m3_3", "提倡", "tíchàng", "menganjurkan")
        )
    ),

    Exercise(
        id = "u127_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong, memicu",
        sentenceWithBlank = "促使 (________)",
        targetHanzi = "促使",
        targetPinyin = "cùshǐ",
        correctAnswer = "cushi",
        keyboardKeys = listOf("c", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "促使"
    ),

    Exercise(
        id = "u127_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganjurkan",
        sentenceWithBlank = "提倡 (________)",
        targetHanzi = "提倡",
        targetPinyin = "tíchàng",
        correctAnswer = "tichang",
        keyboardKeys = listOf("t", "i", "c", "h", "a", "n", "g", "e", "o", "u", "s", "l"),
        audioToSpeak = "提倡"
    ),

    Exercise(
        id = "u127_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事 促使 他 做出 了 改变。",
        targetPinyin = "Zhèjiànshì cùshǐ tā zuòchū le gǎibiàn.",
        targetTranslation = "Hal ini mendorong dia untuk membuat perubahan.",
        correctAnswer = "Hal ini mendorong dia untuk membuat perubahan.",
        audioToSpeak = "这件事促使他做出了改变。",
        options = listOf(
            "Hal ini mendorong dia untuk membuat perubahan.",
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
            "Adik laki-laki meraih juara pertama di lomba lompat jauh.",
            "Tolong geser kursinya sebentar."
        )
    ),

    Exercise(
        id = "u127_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 应该 主动 和 邻居 打招呼。",
        targetPinyin = "Wǒmen yīnggāi zhǔdòng hé línjū dǎzhāohu.",
        targetTranslation = "Kita harus berinisiatif menyapa tetangga.",
        correctAnswer = "Kita harus berinisiatif menyapa tetangga.",
        illustrationRes = 0,
        audioToSpeak = "我们应该主动和邻居打招呼。",
        options = listOf(
            "Kita harus berinisiatif menyapa tetangga.",
            "Sekolah menganjurkan perjalanan ramah lingkungan.",
            "Hal ini mendorong dia untuk membuat perubahan.",
            "Cerita ini sangat menyentuh hati."
        )
    ),

    Exercise(
        id = "u127_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal ini mendorong dia untuk membuat perubahan.",
        targetHanzi = "这件事 促使 他 做出 了 改变。",
        targetPinyin = "Zhèjiànshì cùshǐ tā zuòchū le gǎibiàn.",
        wordChips = listOf("这件事:Zhèjiànshì", "促使:cùshǐ", "了:le", "他:tā", "改变。:gǎibiàn.", "做出:zuòchū"),
        correctAnswer = "这件事,促使,他,做出,了,改变。",
        illustrationRes = 0,
        audioToSpeak = "这件事促使他做出了改变。"
    ),

    Exercise(
        id = "u127_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berinisiatif menyapa tetangga.",
        targetHanzi = "我们 应该 主动 和 邻居 打招呼。",
        targetPinyin = "Wǒmen yīnggāi zhǔdòng hé línjū dǎzhāohu.",
        wordChips = listOf("主动:zhǔdòng", "我们:Wǒmen", "应该:yīnggāi", "打招呼。:dǎzhāohu.", "和:hé", "邻居:línjū"),
        correctAnswer = "我们,应该,主动,和,邻居,打招呼。",
        audioToSpeak = "我们应该主动和邻居打招呼。"
    )
)
