package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage3Part1Exercises = listOf(
    Exercise(
        id = "u187_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别强迫孩子学不喜欢的课",
        targetPinyin = "Bié qiǎngpò háizi xué bù xǐhuan de kè",
        targetTranslation = "Jangan paksa anak belajar pelajaran yang tidak disukai.",
        dialogueSpeakerText = "如果太累就别勉强自己",
        dialogueSpeakerPinyin = "Rúguǒ tài lèi jiù bié miǎnqiǎng zìjǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学:xué", "别:Bié", "的:de", "孩子:háizi", "强迫:qiǎngpò", "喜欢:xǐhuan", "课:kè", "不:bù"),
        correctAnswer = "别,强迫,孩子,学,不,喜欢,的,课",
        audioToSpeak = "别强迫孩子学不喜欢的课"
    ),
    Exercise(
        id = "u187_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如果太累就别勉强自己",
        targetPinyin = "Rúguǒ tài lèi jiù bié miǎnqiǎng zìjǐ",
        targetTranslation = "Kalau terlalu lelah jangan memaksakan diri.",
        dialogueSpeakerText = "别强迫孩子学不喜欢的课",
        dialogueSpeakerPinyin = "Bié qiǎngpò háizi xué bù xǐhuan de kè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("太:tài", "如果:Rúguǒ", "累:lèi", "自己:zìjǐ", "别:bié", "就:jiù", "勉强:miǎnqiǎng"),
        correctAnswer = "如果,太,累,就,别,勉强,自己",
        audioToSpeak = "如果太累就别勉强自己"
    ),
    Exercise(
        id = "u187_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别强迫孩子学不喜欢的课",
        targetPinyin = "Bié qiǎngpò háizi xué bù xǐhuan de kè",
        targetTranslation = "Jangan paksa anak belajar pelajaran yang tidak disukai.",
        sentenceWithBlank = "____ 强迫 孩子 学 不 喜欢 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "课:kè", "学:xué", "的:de"),
        correctAnswer = "别,课",
        audioToSpeak = "别强迫孩子学不喜欢的课"
    ),
    Exercise(
        id = "u187_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如果太累就别勉强自己",
        targetPinyin = "Rúguǒ tài lèi jiù bié miǎnqiǎng zìjǐ",
        targetTranslation = "Kalau terlalu lelah jangan memaksakan diri.",
        sentenceWithBlank = "____ 太 累 就 别 勉强 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如果:Rúguǒ", "自己:zìjǐ", "太:tài", "累:lèi"),
        correctAnswer = "如果,自己",
        audioToSpeak = "如果太累就别勉强自己"
    ),
    Exercise(
        id = "u187_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强迫",
        targetPinyin = "qiǎngpò",
        targetTranslation = "memaksa",
        correctAnswer = "memaksa",
        audioToSpeak = "强迫",
        pictureOptions = listOf(
            PictureOption("u187_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u187_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u187_s3_p1_opt1_1", "memaksa", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u187_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勉强",
        targetPinyin = "miǎnqiǎng",
        targetTranslation = "terpaksa / pas-pasan",
        correctAnswer = "terpaksa / pas-pasan",
        audioToSpeak = "勉强",
        pictureOptions = listOf(
            PictureOption("u187_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s3_p1_opt2_1", "terpaksa / pas-pasan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u187_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "委屈",
        targetPinyin = "wěiqu",
        targetTranslation = "merasa terzalimi",
        correctAnswer = "merasa terzalimi",
        audioToSpeak = "委屈",
        pictureOptions = listOf(
            PictureOption("u187_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s3_p1_q3_pc1_opt1", "merasa terzalimi", "", R.drawable.art_emotion_worry, true),
            PictureOption("u187_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u187_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s3_p1_m3_1", "强迫", "qiǎngpò", "memaksa"),
            MatchPairItem("u187_s3_p1_m3_2", "勉强", "miǎnqiǎng", "terpaksa / pas-pasan"),
            MatchPairItem("u187_s3_p1_m3_3", "委屈", "wěiqu", "merasa terzalimi")
        )
    ),

    Exercise(
        id = "u187_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memaksa",
        sentenceWithBlank = "强迫 (________)",
        targetHanzi = "强迫",
        targetPinyin = "qiǎngpò",
        correctAnswer = "qiangpo",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "p", "o", "e", "u", "h", "s", "t"),
        audioToSpeak = "强迫"
    ),

    Exercise(
        id = "u187_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa / pas-pasan",
        sentenceWithBlank = "勉强 (________)",
        targetHanzi = "勉强",
        targetPinyin = "miǎnqiǎng",
        correctAnswer = "mianqiang",
        keyboardKeys = listOf("m", "i", "a", "n", "q", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "勉强"
    ),

    Exercise(
        id = "u187_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 强迫 孩子 学 不 喜欢 的 课",
        targetPinyin = "Bié qiǎngpò háizi xué bù xǐhuan de kè",
        targetTranslation = "Jangan paksa anak belajar pelajaran yang tidak disukai.",
        correctAnswer = "Jangan paksa anak belajar pelajaran yang tidak disukai.",
        audioToSpeak = "别强迫孩子学不喜欢的课",
        options = listOf(
            "Jangan paksa anak belajar pelajaran yang tidak disukai.",
            "Daya hidup rumput kecil sangat gigih.",
            "Kalau terlalu lelah jangan memaksakan diri.",
            "Kalau merasa terzalimi kamu boleh cerita padaku."
        )
    ),

    Exercise(
        id = "u187_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 太 累 就 别 勉强 自己",
        targetPinyin = "Rúguǒ tài lèi jiù bié miǎnqiǎng zìjǐ",
        targetTranslation = "Kalau terlalu lelah jangan memaksakan diri.",
        correctAnswer = "Kalau terlalu lelah jangan memaksakan diri.",
        illustrationRes = 0,
        audioToSpeak = "如果太累就别勉强自己",
        options = listOf(
            "Kalau terlalu lelah jangan memaksakan diri.",
            "Tidak perlu terlalu memikirkan pandangan orang lain.",
            "Kesulitan tidak bisa menghambat kita maju.",
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api."
        )
    ),

    Exercise(
        id = "u187_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan paksa anak belajar pelajaran yang tidak disukai.",
        targetHanzi = "别 强迫 孩子 学 不 喜欢 的 课",
        targetPinyin = "Bié qiǎngpò háizi xué bù xǐhuan de kè",
        wordChips = listOf("学:xué", "别:Bié", "的:de", "孩子:háizi", "强迫:qiǎngpò", "喜欢:xǐhuan", "课:kè", "不:bù"),
        correctAnswer = "别,强迫,孩子,学,不,喜欢,的,课",
        illustrationRes = 0,
        audioToSpeak = "别强迫孩子学不喜欢的课"
    ),

    Exercise(
        id = "u187_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau terlalu lelah jangan memaksakan diri.",
        targetHanzi = "如果 太 累 就 别 勉强 自己",
        targetPinyin = "Rúguǒ tài lèi jiù bié miǎnqiǎng zìjǐ",
        wordChips = listOf("太:tài", "如果:Rúguǒ", "累:lèi", "自己:zìjǐ", "别:bié", "就:jiù", "勉强:miǎnqiǎng"),
        correctAnswer = "如果,太,累,就,别,勉强,自己",
        audioToSpeak = "如果太累就别勉强自己"
    )
)

val bab187Stage3Part2Exercises = listOf(
    Exercise(
        id = "u187_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勉强",
        targetPinyin = "miǎnqiǎng",
        targetTranslation = "terpaksa / pas-pasan",
        correctAnswer = "terpaksa / pas-pasan",
        audioToSpeak = "勉强",
        pictureOptions = listOf(
            PictureOption("u187_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u187_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u187_s3_p2_opt1_1", "terpaksa / pas-pasan", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u187_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "委屈",
        targetPinyin = "wěiqu",
        targetTranslation = "merasa terzalimi",
        correctAnswer = "merasa terzalimi",
        audioToSpeak = "委屈",
        pictureOptions = listOf(
            PictureOption("u187_s3_p2_opt2_1", "merasa terzalimi", "", R.drawable.art_emotion_worry, true),
            PictureOption("u187_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u187_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强迫",
        targetPinyin = "qiǎngpò",
        targetTranslation = "memaksa",
        correctAnswer = "memaksa",
        audioToSpeak = "强迫",
        pictureOptions = listOf(
            PictureOption("u187_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u187_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s3_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u187_s3_p2_q3_pc1_opt1", "memaksa", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u187_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s3_p2_m3_1", "强迫", "qiǎngpò", "memaksa"),
            MatchPairItem("u187_s3_p2_m3_2", "勉强", "miǎnqiǎng", "terpaksa / pas-pasan"),
            MatchPairItem("u187_s3_p2_m3_3", "委屈", "wěiqu", "merasa terzalimi")
        )
    ),

    Exercise(
        id = "u187_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa / pas-pasan",
        sentenceWithBlank = "勉强 (________)",
        targetHanzi = "勉强",
        targetPinyin = "miǎnqiǎng",
        correctAnswer = "mianqiang",
        keyboardKeys = listOf("m", "i", "a", "n", "q", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "勉强"
    ),

    Exercise(
        id = "u187_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa terzalimi",
        sentenceWithBlank = "委屈 (________)",
        targetHanzi = "委屈",
        targetPinyin = "wěiqu",
        correctAnswer = "weiqu",
        keyboardKeys = listOf("w", "e", "i", "q", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "委屈"
    ),

    Exercise(
        id = "u187_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "受 了 委屈 可以 跟 我 说说",
        targetPinyin = "Shòu le wěiqu kěyǐ gēn wǒ shuōshuo",
        targetTranslation = "Kalau merasa terzalimi kamu boleh cerita padaku.",
        correctAnswer = "Kalau merasa terzalimi kamu boleh cerita padaku.",
        audioToSpeak = "受了委屈可以跟我说说",
        options = listOf(
            "Kalau merasa terzalimi kamu boleh cerita padaku.",
            "Jangan paksa anak belajar pelajaran yang tidak disukai.",
            "Kalau terlalu lelah jangan memaksakan diri.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat."
        )
    ),

    Exercise(
        id = "u187_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 点 钱 勉强 够 买 机票",
        targetPinyin = "Zhè diǎn qián miǎnqiǎng gòu mǎi jīpiào",
        targetTranslation = "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
        correctAnswer = "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
        illustrationRes = 0,
        audioToSpeak = "这点钱勉强够买机票",
        options = listOf(
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
            "Kesulitan tidak bisa menghambat kita maju.",
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
            "Saya sama sekali tidak memedulikan hal-hal kecil ini."
        )
    ),

    Exercise(
        id = "u187_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau merasa terzalimi kamu boleh cerita padaku.",
        targetHanzi = "受 了 委屈 可以 跟 我 说说",
        targetPinyin = "Shòu le wěiqu kěyǐ gēn wǒ shuōshuo",
        wordChips = listOf("可以:kěyǐ", "委屈:wěiqu", "了:le", "说说:shuōshuo", "受:Shòu", "我:wǒ", "跟:gēn"),
        correctAnswer = "受,了,委屈,可以,跟,我,说说",
        illustrationRes = 0,
        audioToSpeak = "受了委屈可以跟我说说"
    ),

    Exercise(
        id = "u187_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
        targetHanzi = "这 点 钱 勉强 够 买 机票",
        targetPinyin = "Zhè diǎn qián miǎnqiǎng gòu mǎi jīpiào",
        wordChips = listOf("点:diǎn", "钱:qián", "这:Zhè", "够:gòu", "机票:jīpiào", "买:mǎi", "勉强:miǎnqiǎng"),
        correctAnswer = "这,点,钱,勉强,够,买,机票",
        audioToSpeak = "这点钱勉强够买机票"
    )
)
