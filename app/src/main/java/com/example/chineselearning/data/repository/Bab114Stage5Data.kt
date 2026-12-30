package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage5Part1Exercises = listOf(
    Exercise(
        id = "u114_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这话有依据吗？",
        targetPinyin = "Zhè huà yǒu yījù ma?",
        targetTranslation = "Apakah perkataan ini ada dasarnya?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("依据:yījù", "话:huà", "有:yǒu", "吗？:ma?", "这:Zhè"),
        correctAnswer = "这,话,有,依据,吗？",
        audioToSpeak = "这话有依据吗？"
    ),
    Exercise(
        id = "u114_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这两件事相关。",
        targetPinyin = "Zhè liǎng jiànshì xiāngguān.",
        targetTranslation = "Kedua hal ini saling berkaitan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "两:liǎng", "件事:jiànshì", "相关。:xiāngguān."),
        correctAnswer = "这,两,件事,相关。",
        audioToSpeak = "这两件事相关。"
    ),
    Exercise(
        id = "u114_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这话有依据吗？",
        targetPinyin = "Zhè huà yǒu yījù ma?",
        targetTranslation = "Apakah perkataan ini ada dasarnya?",
        sentenceWithBlank = "____ 话 有 依据 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "吗？:ma?", "依据:yījù", "话:huà"),
        correctAnswer = "这,吗？",
        audioToSpeak = "这话有依据吗？"
    ),
    Exercise(
        id = "u114_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这两件事相关。",
        targetPinyin = "Zhè liǎng jiànshì xiāngguān.",
        targetTranslation = "Kedua hal ini saling berkaitan.",
        sentenceWithBlank = "____ 两 件事 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "相关。:xiāngguān.", "两:liǎng", "件事:jiànshì"),
        correctAnswer = "这,相关。",
        audioToSpeak = "这两件事相关。"
    ),
    Exercise(
        id = "u114_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依据",
        targetPinyin = "yījù",
        targetTranslation = "Dasar / berdasarkan",
        correctAnswer = "Dasar / berdasarkan",
        audioToSpeak = "依据",
        pictureOptions = listOf(
            PictureOption("u114_s5_p1_opt1_1", "Dasar / berdasarkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u114_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u114_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        targetTranslation = "Berkaitan / relevan",
        correctAnswer = "Berkaitan / relevan",
        audioToSpeak = "相关",
        pictureOptions = listOf(
            PictureOption("u114_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s5_p1_opt2_1", "Berkaitan / relevan", "", R.drawable.art_digi_camera, true),
            PictureOption("u114_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u114_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u114_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p1_m3_1", "依据", "yījù", "Dasar / berdasarkan"),
            MatchPairItem("u114_s5_p1_m3_2", "相关", "xiāngguān", "Berkaitan / relevan")
        )
    ),

    Exercise(
        id = "u114_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / berdasarkan",
        sentenceWithBlank = "依据 (________)",
        targetHanzi = "依据",
        targetPinyin = "yījù",
        correctAnswer = "yiju",
        keyboardKeys = listOf("y", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "依据"
    ),

    Exercise(
        id = "u114_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkaitan / relevan",
        sentenceWithBlank = "相关 (________)",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        correctAnswer = "xiangguan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "u", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "相关"
    ),

    Exercise(
        id = "u114_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 话 有 依据 吗？",
        targetPinyin = "Zhè huà yǒu yījù ma?",
        targetTranslation = "Apakah perkataan ini ada dasarnya?",
        correctAnswer = "Apakah perkataan ini ada dasarnya?",
        audioToSpeak = "这话有依据吗？",
        options = listOf(
            "Apakah perkataan ini ada dasarnya?",
            "Kredibilitas toko ini selalu sangat baik.",
            "Silakan masuk dengan menunjukkan tiket.",
            "Kami saling bergantung satu sama lain."
        )
    ),

    Exercise(
        id = "u114_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 两 件事 相关。",
        targetPinyin = "Zhè liǎng jiànshì xiāngguān.",
        targetTranslation = "Kedua hal ini saling berkaitan.",
        correctAnswer = "Kedua hal ini saling berkaitan.",
        illustrationRes = 0,
        audioToSpeak = "这两件事相关。",
        options = listOf(
            "Kedua hal ini saling berkaitan.",
            "Tolong siapkan semua dokumen yang berkaitan.",
            "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
            "Guru memberiku penghargaan."
        )
    ),

    Exercise(
        id = "u114_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah perkataan ini ada dasarnya?",
        targetHanzi = "这 话 有 依据 吗？",
        targetPinyin = "Zhè huà yǒu yījù ma?",
        wordChips = listOf("依据:yījù", "话:huà", "有:yǒu", "吗？:ma?", "这:Zhè"),
        correctAnswer = "这,话,有,依据,吗？",
        illustrationRes = 0,
        audioToSpeak = "这话有依据吗？"
    ),

    Exercise(
        id = "u114_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua hal ini saling berkaitan.",
        targetHanzi = "这 两 件事 相关。",
        targetPinyin = "Zhè liǎng jiànshì xiāngguān.",
        wordChips = listOf("这:Zhè", "两:liǎng", "件事:jiànshì", "相关。:xiāngguān."),
        correctAnswer = "这,两,件事,相关。",
        audioToSpeak = "这两件事相关。"
    )
)

val bab114Stage5Part2Exercises = listOf(
    Exercise(
        id = "u114_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        targetTranslation = "Berkaitan / relevan",
        correctAnswer = "Berkaitan / relevan",
        audioToSpeak = "相关",
        pictureOptions = listOf(
            PictureOption("u114_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s5_p2_opt1_1", "Berkaitan / relevan", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u114_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依据",
        targetPinyin = "yījù",
        targetTranslation = "Dasar / berdasarkan",
        correctAnswer = "Dasar / berdasarkan",
        audioToSpeak = "依据",
        pictureOptions = listOf(
            PictureOption("u114_s5_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s5_p2_q2_pc1_opt1", "Dasar / berdasarkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u114_s5_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s5_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u114_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s5_p2_m2_1", "依据", "yījù", "Dasar / berdasarkan"),
            MatchPairItem("u114_s5_p2_m2_2", "相关", "xiāngguān", "Berkaitan / relevan")
        )
    ),

    Exercise(
        id = "u114_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkaitan / relevan",
        sentenceWithBlank = "相关 (________)",
        targetHanzi = "相关",
        targetPinyin = "xiāngguān",
        correctAnswer = "xiangguan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "u", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "相关"
    ),

    Exercise(
        id = "u114_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 准备好 所有 相关 的 材料。",
        targetPinyin = "Qǐng zhǔnbèihǎo suǒyǒu xiāngguān de cáiliào.",
        targetTranslation = "Tolong siapkan semua dokumen yang berkaitan.",
        correctAnswer = "Tolong siapkan semua dokumen yang berkaitan.",
        audioToSpeak = "请准备好所有相关的材料。",
        options = listOf(
            "Tolong siapkan semua dokumen yang berkaitan.",
            "Silakan masuk dengan menunjukkan tiket.",
            "Kami saling bergantung satu sama lain.",
            "Dia masuk universitas dengan mengandalkan kerja keras."
        )
    ),

    Exercise(
        id = "u114_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 依据 计划 一步步 来 做。",
        targetPinyin = "Wǒmen yījù jìhuà yībùbù lái zuò.",
        targetTranslation = "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
        correctAnswer = "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
        illustrationRes = 0,
        audioToSpeak = "我们依据计划一步步来做。",
        options = listOf(
            "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
            "Tolong siapkan semua dokumen yang berkaitan.",
            "Guru memberiku penghargaan.",
            "Dia sedang menabuh genderang."
        )
    ),

    Exercise(
        id = "u114_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong siapkan semua dokumen yang berkaitan.",
        targetHanzi = "请 准备好 所有 相关 的 材料。",
        targetPinyin = "Qǐng zhǔnbèihǎo suǒyǒu xiāngguān de cáiliào.",
        wordChips = listOf("相关:xiāngguān", "所有:suǒyǒu", "准备好:zhǔnbèihǎo", "请:Qǐng", "材料。:cáiliào.", "的:de"),
        correctAnswer = "请,准备好,所有,相关,的,材料。",
        illustrationRes = 0,
        audioToSpeak = "请准备好所有相关的材料。"
    ),

    Exercise(
        id = "u114_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami mengerjakannya selangkah demi selangkah berdasarkan rencana.",
        targetHanzi = "我们 依据 计划 一步步 来 做。",
        targetPinyin = "Wǒmen yījù jìhuà yībùbù lái zuò.",
        wordChips = listOf("一步步:yībùbù", "做。:zuò.", "依据:yījù", "来:lái", "计划:jìhuà", "我们:Wǒmen"),
        correctAnswer = "我们,依据,计划,一步步,来,做。",
        audioToSpeak = "我们依据计划一步步来做。"
    )
)
