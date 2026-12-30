package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage6Part1Exercises = listOf(
    Exercise(
        id = "u80_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天都复习功课。",
        targetPinyin = "Wǒ měitiān dōu fùxí gōngkè.",
        targetTranslation = "Saya mengulang pelajaran setiap hari.",
        dialogueSpeakerText = "学习需要慢慢积累。",
        dialogueSpeakerPinyin = "Xuéxí xūyào mànmàn jīlěi.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("功课。:gōngkè.", "我:Wǒ", "每天:měitiān", "复习:fùxí", "都:dōu"),
        correctAnswer = "我,每天,都,复习,功课。",
        audioToSpeak = "我每天都复习功课。"
    ),
    Exercise(
        id = "u80_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学习需要慢慢积累。",
        targetPinyin = "Xuéxí xūyào mànmàn jīlěi.",
        targetTranslation = "Belajar membutuhkan akumulasi secara perlahan.",
        dialogueSpeakerText = "我每天都复习功课。",
        dialogueSpeakerPinyin = "Wǒ měitiān dōu fùxí gōngkè.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("慢慢:mànmàn", "积累。:jīlěi.", "需要:xūyào", "学习:Xuéxí"),
        correctAnswer = "学习,需要,慢慢,积累。",
        audioToSpeak = "学习需要慢慢积累。"
    ),
    Exercise(
        id = "u80_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天都复习功课。",
        targetPinyin = "Wǒ měitiān dōu fùxí gōngkè.",
        targetTranslation = "Saya mengulang pelajaran setiap hari.",
        sentenceWithBlank = "____ 每天 都 复习 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "功课。:gōngkè.", "每天:měitiān", "复习:fùxí"),
        correctAnswer = "我,功课。",
        audioToSpeak = "我每天都复习功课。"
    ),
    Exercise(
        id = "u80_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学习需要慢慢积累。",
        targetPinyin = "Xuéxí xūyào mànmàn jīlěi.",
        targetTranslation = "Belajar membutuhkan akumulasi secara perlahan.",
        sentenceWithBlank = "____ 需要 慢慢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学习:Xuéxí", "积累。:jīlěi.", "慢慢:mànmàn", "需要:xūyào"),
        correctAnswer = "学习,积累。",
        audioToSpeak = "学习需要慢慢积累。"
    ),
    Exercise(
        id = "u80_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功课",
        targetPinyin = "gōngkè",
        targetTranslation = "Tugas pelajaran",
        correctAnswer = "Tugas pelajaran",
        audioToSpeak = "功课",
        pictureOptions = listOf(
            PictureOption("u80_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u80_s6_p1_opt1_1", "Tugas pelajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u80_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u80_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u80_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        targetTranslation = "Mengumpulkan / mengakumulasi",
        correctAnswer = "Mengumpulkan / mengakumulasi",
        audioToSpeak = "积累",
        pictureOptions = listOf(
            PictureOption("u80_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u80_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s6_p1_opt2_1", "Mengumpulkan / mengakumulasi", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u80_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叫作",
        targetPinyin = "jiàozuò",
        targetTranslation = "Disebut / dinamakan",
        correctAnswer = "Disebut / dinamakan",
        audioToSpeak = "叫作",
        pictureOptions = listOf(
            PictureOption("u80_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u80_s6_p1_q3_pc1_opt1", "Disebut / dinamakan", "", R.drawable.art_action_eat, true),
            PictureOption("u80_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u80_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s6_p1_m3_1", "功课", "gōngkè", "Tugas pelajaran"),
            MatchPairItem("u80_s6_p1_m3_2", "积累", "jīlěi", "Mengumpulkan / mengakumulasi"),
            MatchPairItem("u80_s6_p1_m3_3", "叫作", "jiàozuò", "Disebut / dinamakan")
        )
    ),

    Exercise(
        id = "u80_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tugas pelajaran",
        sentenceWithBlank = "功课 (________)",
        targetHanzi = "功课",
        targetPinyin = "gōngkè",
        correctAnswer = "gongke",
        keyboardKeys = listOf("g", "o", "n", "k", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "功课"
    ),

    Exercise(
        id = "u80_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengumpulkan / mengakumulasi",
        sentenceWithBlank = "积累 (________)",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        correctAnswer = "jilei",
        keyboardKeys = listOf("j", "i", "l", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "积累"
    ),

    Exercise(
        id = "u80_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 都 复习 功课。",
        targetPinyin = "Wǒ měitiān dōu fùxí gōngkè.",
        targetTranslation = "Saya mengulang pelajaran setiap hari.",
        correctAnswer = "Saya mengulang pelajaran setiap hari.",
        audioToSpeak = "我每天都复习功课。",
        options = listOf(
            "Saya mengulang pelajaran setiap hari.",
            "Polusi di sini sangat parah.",
            "Tolong jangan marah padanya.",
            "Kita harus mengurangi polusi udara."
        )
    ),

    Exercise(
        id = "u80_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 需要 慢慢 积累。",
        targetPinyin = "Xuéxí xūyào mànmàn jīlěi.",
        targetTranslation = "Belajar membutuhkan akumulasi secara perlahan.",
        correctAnswer = "Belajar membutuhkan akumulasi secara perlahan.",
        illustrationRes = 0,
        audioToSpeak = "学习需要慢慢积累。",
        options = listOf(
            "Belajar membutuhkan akumulasi secara perlahan.",
            "Saya mengulang pelajaran setiap hari.",
            "Tempat ini dinamakan Danau Barat.",
            "Dia mengumpulkan banyak pengalaman dalam bekerja."
        )
    ),

    Exercise(
        id = "u80_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mengulang pelajaran setiap hari.",
        targetHanzi = "我 每天 都 复习 功课。",
        targetPinyin = "Wǒ měitiān dōu fùxí gōngkè.",
        wordChips = listOf("功课。:gōngkè.", "我:Wǒ", "每天:měitiān", "复习:fùxí", "都:dōu"),
        correctAnswer = "我,每天,都,复习,功课。",
        illustrationRes = 0,
        audioToSpeak = "我每天都复习功课。"
    ),

    Exercise(
        id = "u80_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar membutuhkan akumulasi secara perlahan.",
        targetHanzi = "学习 需要 慢慢 积累。",
        targetPinyin = "Xuéxí xūyào mànmàn jīlěi.",
        wordChips = listOf("慢慢:mànmàn", "积累。:jīlěi.", "需要:xūyào", "学习:Xuéxí"),
        correctAnswer = "学习,需要,慢慢,积累。",
        audioToSpeak = "学习需要慢慢积累。"
    )
)

val bab80Stage6Part2Exercises = listOf(
    Exercise(
        id = "u80_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        targetTranslation = "Mengumpulkan / mengakumulasi",
        correctAnswer = "Mengumpulkan / mengakumulasi",
        audioToSpeak = "积累",
        pictureOptions = listOf(
            PictureOption("u80_s6_p2_opt1_1", "Mengumpulkan / mengakumulasi", "", R.drawable.art_med_headache, true),
            PictureOption("u80_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u80_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u80_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u80_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叫作",
        targetPinyin = "jiàozuò",
        targetTranslation = "Disebut / dinamakan",
        correctAnswer = "Disebut / dinamakan",
        audioToSpeak = "叫作",
        pictureOptions = listOf(
            PictureOption("u80_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u80_s6_p2_opt2_1", "Disebut / dinamakan", "", R.drawable.art_action_eat, true),
            PictureOption("u80_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u80_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功课",
        targetPinyin = "gōngkè",
        targetTranslation = "Tugas pelajaran",
        correctAnswer = "Tugas pelajaran",
        audioToSpeak = "功课",
        pictureOptions = listOf(
            PictureOption("u80_s6_p2_q3_pc1_opt2", "Tugas pelajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u80_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u80_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u80_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u80_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s6_p2_m3_1", "功课", "gōngkè", "Tugas pelajaran"),
            MatchPairItem("u80_s6_p2_m3_2", "积累", "jīlěi", "Mengumpulkan / mengakumulasi"),
            MatchPairItem("u80_s6_p2_m3_3", "叫作", "jiàozuò", "Disebut / dinamakan")
        )
    ),

    Exercise(
        id = "u80_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengumpulkan / mengakumulasi",
        sentenceWithBlank = "积累 (________)",
        targetHanzi = "积累",
        targetPinyin = "jīlěi",
        correctAnswer = "jilei",
        keyboardKeys = listOf("j", "i", "l", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "积累"
    ),

    Exercise(
        id = "u80_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disebut / dinamakan",
        sentenceWithBlank = "叫作 (________)",
        targetHanzi = "叫作",
        targetPinyin = "jiàozuò",
        correctAnswer = "jiaozuo",
        keyboardKeys = listOf("j", "i", "a", "o", "z", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "叫作"
    ),

    Exercise(
        id = "u80_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 地方 叫作 西湖。",
        targetPinyin = "Zhège dìfang jiàozuò Xīhú.",
        targetTranslation = "Tempat ini dinamakan Danau Barat.",
        correctAnswer = "Tempat ini dinamakan Danau Barat.",
        audioToSpeak = "这个地方叫作西湖。",
        options = listOf(
            "Tempat ini dinamakan Danau Barat.",
            "Tolong jangan marah padanya.",
            "Kita harus mengurangi polusi udara.",
            "Kucing ada di bawah meja."
        )
    ),

    Exercise(
        id = "u80_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他在 工作 中 积累了 很多 经验。",
        targetPinyin = "Tāzài gōngzuò zhōng jīlěile hěnduō jīngyàn.",
        targetTranslation = "Dia mengumpulkan banyak pengalaman dalam bekerja.",
        correctAnswer = "Dia mengumpulkan banyak pengalaman dalam bekerja.",
        illustrationRes = 0,
        audioToSpeak = "他在工作中积累了很多经验。",
        options = listOf(
            "Dia mengumpulkan banyak pengalaman dalam bekerja.",
            "Belajar membutuhkan akumulasi secara perlahan.",
            "Tempat ini dinamakan Danau Barat.",
            "Semoga akhir pekanmu menyenangkan!"
        )
    ),

    Exercise(
        id = "u80_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tempat ini dinamakan Danau Barat.",
        targetHanzi = "这个 地方 叫作 西湖。",
        targetPinyin = "Zhège dìfang jiàozuò Xīhú.",
        wordChips = listOf("西湖。:Xīhú.", "叫作:jiàozuò", "地方:dìfang", "这个:Zhège"),
        correctAnswer = "这个,地方,叫作,西湖。",
        illustrationRes = 0,
        audioToSpeak = "这个地方叫作西湖。"
    ),

    Exercise(
        id = "u80_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengumpulkan banyak pengalaman dalam bekerja.",
        targetHanzi = "他在 工作 中 积累了 很多 经验。",
        targetPinyin = "Tāzài gōngzuò zhōng jīlěile hěnduō jīngyàn.",
        wordChips = listOf("很多:hěnduō", "经验。:jīngyàn.", "工作:gōngzuò", "积累了:jīlěile", "中:zhōng", "他在:Tāzài"),
        correctAnswer = "他在,工作,中,积累了,很多,经验。",
        audioToSpeak = "他在工作中积累了很多经验。"
    )
)
