package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage2Part1Exercises = listOf(
    Exercise(
        id = "u200_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当代年轻人更注重生活品质",
        targetPinyin = "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì",
        targetTranslation = "Anak muda masa kini lebih memperhatikan kualitas hidup.",
        dialogueSpeakerText = "经典的音乐永远不会过时",
        dialogueSpeakerPinyin = "Jīngdiǎn de yīnyuè yǒngyuǎn búhuì guòshí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("更:gèng", "品质:pǐnzhì", "生活:shēnghuó", "当代:Dāngdài", "注重:zhùzhòng", "年轻人:niánqīngrén"),
        correctAnswer = "当代,年轻人,更,注重,生活,品质",
        audioToSpeak = "当代年轻人更注重生活品质"
    ),
    Exercise(
        id = "u200_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经典的音乐永远不会过时",
        targetPinyin = "Jīngdiǎn de yīnyuè yǒngyuǎn búhuì guòshí",
        targetTranslation = "Musik klasik tidak akan pernah ketinggalan zaman.",
        dialogueSpeakerText = "当代年轻人更注重生活品质",
        dialogueSpeakerPinyin = "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("永远:yǒngyuǎn", "过时:guòshí", "的:de", "经典:Jīngdiǎn", "不会:búhuì", "音乐:yīnyuè"),
        correctAnswer = "经典,的,音乐,永远,不会,过时",
        audioToSpeak = "经典的音乐永远不会过时"
    ),
    Exercise(
        id = "u200_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当代年轻人更注重生活品质",
        targetPinyin = "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì",
        targetTranslation = "Anak muda masa kini lebih memperhatikan kualitas hidup.",
        sentenceWithBlank = "____ 年轻人 更 注重 生活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当代:Dāngdài", "品质:pǐnzhì", "更:gèng", "生活:shēnghuó"),
        correctAnswer = "当代,品质",
        audioToSpeak = "当代年轻人更注重生活品质"
    ),
    Exercise(
        id = "u200_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经典的音乐永远不会过时",
        targetPinyin = "Jīngdiǎn de yīnyuè yǒngyuǎn búhuì guòshí",
        targetTranslation = "Musik klasik tidak akan pernah ketinggalan zaman.",
        sentenceWithBlank = "____ 的 音乐 永远 不会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经典:Jīngdiǎn", "过时:guòshí", "永远:yǒngyuǎn", "的:de"),
        correctAnswer = "经典,过时",
        audioToSpeak = "经典的音乐永远不会过时"
    ),
    Exercise(
        id = "u200_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当代",
        targetPinyin = "dāngdài",
        targetTranslation = "masa kini / kontemporer",
        correctAnswer = "masa kini / kontemporer",
        audioToSpeak = "当代",
        pictureOptions = listOf(
            PictureOption("u200_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u200_s2_p1_opt1_1", "masa kini / kontemporer", "", R.drawable.art_edu_school, true),
            PictureOption("u200_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u200_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过时",
        targetPinyin = "guòshí",
        targetTranslation = "ketinggalan zaman / usang",
        correctAnswer = "ketinggalan zaman / usang",
        audioToSpeak = "过时",
        pictureOptions = listOf(
            PictureOption("u200_s2_p1_opt2_1", "ketinggalan zaman / usang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u200_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u200_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u200_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现存",
        targetPinyin = "xiàncún",
        targetTranslation = "yang masih ada saat ini",
        correctAnswer = "yang masih ada saat ini",
        audioToSpeak = "现存",
        pictureOptions = listOf(
            PictureOption("u200_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u200_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s2_p1_q3_pc1_opt4", "yang masih ada saat ini", "", R.drawable.art_digi_internet, true),
            PictureOption("u200_s2_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u200_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s2_p1_m3_1", "当代", "dāngdài", "masa kini / kontemporer"),
            MatchPairItem("u200_s2_p1_m3_2", "过时", "guòshí", "ketinggalan zaman / usang"),
            MatchPairItem("u200_s2_p1_m3_3", "现存", "xiàncún", "yang masih ada saat ini")
        )
    ),

    Exercise(
        id = "u200_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa kini / kontemporer",
        sentenceWithBlank = "当代 (________)",
        targetHanzi = "当代",
        targetPinyin = "dāngdài",
        correctAnswer = "dangdai",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当代"
    ),

    Exercise(
        id = "u200_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketinggalan zaman / usang",
        sentenceWithBlank = "过时 (________)",
        targetHanzi = "过时",
        targetPinyin = "guòshí",
        correctAnswer = "guoshi",
        keyboardKeys = listOf("g", "u", "o", "s", "h", "i", "a", "e", "n", "t", "l", "m"),
        audioToSpeak = "过时"
    ),

    Exercise(
        id = "u200_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当代 年轻人 更 注重 生活 品质",
        targetPinyin = "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì",
        targetTranslation = "Anak muda masa kini lebih memperhatikan kualitas hidup.",
        correctAnswer = "Anak muda masa kini lebih memperhatikan kualitas hidup.",
        audioToSpeak = "当代年轻人更注重生活品质",
        options = listOf(
            "Anak muda masa kini lebih memperhatikan kualitas hidup.",
            "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar."
        )
    ),

    Exercise(
        id = "u200_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经典 的 音乐 永远 不会 过时",
        targetPinyin = "Jīngdiǎn de yīnyuè yǒngyuǎn búhuì guòshí",
        targetTranslation = "Musik klasik tidak akan pernah ketinggalan zaman.",
        correctAnswer = "Musik klasik tidak akan pernah ketinggalan zaman.",
        illustrationRes = 0,
        audioToSpeak = "经典的音乐永远不会过时",
        options = listOf(
            "Musik klasik tidak akan pernah ketinggalan zaman.",
            "Taman di musim semi menampilkan suasana penuh kehidupan.",
            "Konsep filsafat ini terdengar cukup abstrak.",
            "Kita harus menghormati perbedaan antarbudaya."
        )
    ),

    Exercise(
        id = "u200_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak muda masa kini lebih memperhatikan kualitas hidup.",
        targetHanzi = "当代 年轻人 更 注重 生活 品质",
        targetPinyin = "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì",
        wordChips = listOf("更:gèng", "品质:pǐnzhì", "生活:shēnghuó", "当代:Dāngdài", "注重:zhùzhòng", "年轻人:niánqīngrén"),
        correctAnswer = "当代,年轻人,更,注重,生活,品质",
        illustrationRes = 0,
        audioToSpeak = "当代年轻人更注重生活品质"
    ),

    Exercise(
        id = "u200_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musik klasik tidak akan pernah ketinggalan zaman.",
        targetHanzi = "经典 的 音乐 永远 不会 过时",
        targetPinyin = "Jīngdiǎn de yīnyuè yǒngyuǎn búhuì guòshí",
        wordChips = listOf("永远:yǒngyuǎn", "过时:guòshí", "的:de", "经典:Jīngdiǎn", "不会:búhuì", "音乐:yīnyuè"),
        correctAnswer = "经典,的,音乐,永远,不会,过时",
        audioToSpeak = "经典的音乐永远不会过时"
    )
)

val bab200Stage2Part2Exercises = listOf(
    Exercise(
        id = "u200_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过时",
        targetPinyin = "guòshí",
        targetTranslation = "ketinggalan zaman / usang",
        correctAnswer = "ketinggalan zaman / usang",
        audioToSpeak = "过时",
        pictureOptions = listOf(
            PictureOption("u200_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u200_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u200_s2_p2_opt1_1", "ketinggalan zaman / usang", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u200_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现存",
        targetPinyin = "xiàncún",
        targetTranslation = "yang masih ada saat ini",
        correctAnswer = "yang masih ada saat ini",
        audioToSpeak = "现存",
        pictureOptions = listOf(
            PictureOption("u200_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u200_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u200_s2_p2_opt2_1", "yang masih ada saat ini", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u200_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当代",
        targetPinyin = "dāngdài",
        targetTranslation = "masa kini / kontemporer",
        correctAnswer = "masa kini / kontemporer",
        audioToSpeak = "当代",
        pictureOptions = listOf(
            PictureOption("u200_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u200_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u200_s2_p2_q3_pc1_opt4", "masa kini / kontemporer", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u200_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s2_p2_m3_1", "当代", "dāngdài", "masa kini / kontemporer"),
            MatchPairItem("u200_s2_p2_m3_2", "过时", "guòshí", "ketinggalan zaman / usang"),
            MatchPairItem("u200_s2_p2_m3_3", "现存", "xiàncún", "yang masih ada saat ini")
        )
    ),

    Exercise(
        id = "u200_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketinggalan zaman / usang",
        sentenceWithBlank = "过时 (________)",
        targetHanzi = "过时",
        targetPinyin = "guòshí",
        correctAnswer = "guoshi",
        keyboardKeys = listOf("g", "u", "o", "s", "h", "i", "a", "e", "n", "t", "l", "m"),
        audioToSpeak = "过时"
    ),

    Exercise(
        id = "u200_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang masih ada saat ini",
        sentenceWithBlank = "现存 (________)",
        targetHanzi = "现存",
        targetPinyin = "xiàncún",
        correctAnswer = "xiancun",
        keyboardKeys = listOf("x", "i", "a", "n", "c", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "现存"
    ),

    Exercise(
        id = "u200_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 寺庙 是 当地 现存 最 古老 的 建筑",
        targetPinyin = "Zhè zuò sìmiào shì dāngdì xiàncún zuì gǔlǎo de jiànzhù",
        targetTranslation = "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
        correctAnswer = "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
        audioToSpeak = "这座寺庙是当地现存最古老的建筑",
        options = listOf(
            "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
            "Taman di musim semi menampilkan suasana penuh kehidupan."
        )
    ),

    Exercise(
        id = "u200_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不断 学习 才 不会 被 时代 过时 淘汰",
        targetPinyin = "Búduàn xuéxí cái búhuì bèi shídài guòshí táotài",
        targetTranslation = "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
        correctAnswer = "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
        illustrationRes = 0,
        audioToSpeak = "不断学习才不会被时代过时淘汰",
        options = listOf(
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Konsep filsafat ini terdengar cukup abstrak.",
            "Kita harus menghormati perbedaan antarbudaya.",
            "Sifatnya ceria dan selalu pandai menghidupkan suasana."
        )
    ),

    Exercise(
        id = "u200_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
        targetHanzi = "这 座 寺庙 是 当地 现存 最 古老 的 建筑",
        targetPinyin = "Zhè zuò sìmiào shì dāngdì xiàncún zuì gǔlǎo de jiànzhù",
        wordChips = listOf("的:de", "古老:gǔlǎo", "最:zuì", "现存:xiàncún", "寺庙:sìmiào", "是:shì", "座:zuò", "建筑:jiànzhù", "当地:dāngdì", "这:Zhè"),
        correctAnswer = "这,座,寺庙,是,当地,现存,最,古老,的,建筑",
        illustrationRes = 0,
        audioToSpeak = "这座寺庙是当地现存最古老的建筑"
    ),

    Exercise(
        id = "u200_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
        targetHanzi = "不断 学习 才 不会 被 时代 过时 淘汰",
        targetPinyin = "Búduàn xuéxí cái búhuì bèi shídài guòshí táotài",
        wordChips = listOf("被:bèi", "时代:shídài", "过时:guòshí", "才:cái", "不会:búhuì", "不断:Búduàn", "淘汰:táotài", "学习:xuéxí"),
        correctAnswer = "不断,学习,才,不会,被,时代,过时,淘汰",
        audioToSpeak = "不断学习才不会被时代过时淘汰"
    )
)
