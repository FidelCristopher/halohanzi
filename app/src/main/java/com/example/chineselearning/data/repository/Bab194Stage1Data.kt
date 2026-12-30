package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage1Part1Exercises = listOf(
    Exercise(
        id = "u194_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做生意最重要的就是讲诚信",
        targetPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn",
        targetTranslation = "Berbisnis yang paling penting adalah menjaga integritas.",
        dialogueSpeakerText = "她是一位非常值得信赖的伙伴",
        dialogueSpeakerPinyin = "Tā shì yí wèi fēicháng zhídé xìnlài de huǒbàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("做:Zuò", "讲:jiǎng", "诚信:chéngxìn", "就是:jiùshì", "重要:zhòngyào", "的:de", "最:zuì", "生意:shēngyi"),
        correctAnswer = "做,生意,最,重要,的,就是,讲,诚信",
        audioToSpeak = "做生意最重要的就是讲诚信"
    ),
    Exercise(
        id = "u194_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是一位非常值得信赖的伙伴",
        targetPinyin = "Tā shì yí wèi fēicháng zhídé xìnlài de huǒbàn",
        targetTranslation = "Dia adalah rekan yang sangat layak dipercaya.",
        dialogueSpeakerText = "做生意最重要的就是讲诚信",
        dialogueSpeakerPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "非常:fēicháng", "是:shì", "信赖:xìnlài", "位:wèi", "她:Tā", "一:yí", "值得:zhídé", "伙伴:huǒbàn"),
        correctAnswer = "她,是,一,位,非常,值得,信赖,的,伙伴",
        audioToSpeak = "她是一位非常值得信赖的伙伴"
    ),
    Exercise(
        id = "u194_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做生意最重要的就是讲诚信",
        targetPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn",
        targetTranslation = "Berbisnis yang paling penting adalah menjaga integritas.",
        sentenceWithBlank = "____ 生意 最 重要 的 就是 讲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做:Zuò", "诚信:chéngxìn", "讲:jiǎng", "就是:jiùshì"),
        correctAnswer = "做,诚信",
        audioToSpeak = "做生意最重要的就是讲诚信"
    ),
    Exercise(
        id = "u194_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是一位非常值得信赖的伙伴",
        targetPinyin = "Tā shì yí wèi fēicháng zhídé xìnlài de huǒbàn",
        targetTranslation = "Dia adalah rekan yang sangat layak dipercaya.",
        sentenceWithBlank = "____ 是 一 位 非常 值得 信赖 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "伙伴:huǒbàn", "的:de", "非常:fēicháng"),
        correctAnswer = "她,伙伴",
        audioToSpeak = "她是一位非常值得信赖的伙伴"
    ),
    Exercise(
        id = "u194_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诚信",
        targetPinyin = "chéngxìn",
        targetTranslation = "kejujuran / integritas",
        correctAnswer = "kejujuran / integritas",
        audioToSpeak = "诚信",
        pictureOptions = listOf(
            PictureOption("u194_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s1_p1_opt1_1", "kejujuran / integritas", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u194_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信赖",
        targetPinyin = "xìnlài",
        targetTranslation = "mempercayai penuh",
        correctAnswer = "mempercayai penuh",
        audioToSpeak = "信赖",
        pictureOptions = listOf(
            PictureOption("u194_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s1_p1_opt2_1", "mempercayai penuh", "", R.drawable.art_rel_care, true),
            PictureOption("u194_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u194_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依赖",
        targetPinyin = "yīlài",
        targetTranslation = "bergantung pada",
        correctAnswer = "bergantung pada",
        audioToSpeak = "依赖",
        pictureOptions = listOf(
            PictureOption("u194_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u194_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u194_s1_p1_q3_pc1_opt3", "bergantung pada", "", R.drawable.art_rel_couple, true),
            PictureOption("u194_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u194_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s1_p1_m3_1", "诚信", "chéngxìn", "kejujuran / integritas"),
            MatchPairItem("u194_s1_p1_m3_2", "信赖", "xìnlài", "mempercayai penuh"),
            MatchPairItem("u194_s1_p1_m3_3", "依赖", "yīlài", "bergantung pada")
        )
    ),

    Exercise(
        id = "u194_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kejujuran / integritas",
        sentenceWithBlank = "诚信 (________)",
        targetHanzi = "诚信",
        targetPinyin = "chéngxìn",
        correctAnswer = "chengxin",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "诚信"
    ),

    Exercise(
        id = "u194_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercayai penuh",
        sentenceWithBlank = "信赖 (________)",
        targetHanzi = "信赖",
        targetPinyin = "xìnlài",
        correctAnswer = "xinlai",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "信赖"
    ),

    Exercise(
        id = "u194_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 生意 最 重要 的 就是 讲 诚信",
        targetPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn",
        targetTranslation = "Berbisnis yang paling penting adalah menjaga integritas.",
        correctAnswer = "Berbisnis yang paling penting adalah menjaga integritas.",
        audioToSpeak = "做生意最重要的就是讲诚信",
        options = listOf(
            "Berbisnis yang paling penting adalah menjaga integritas.",
            "Saat mendaki gunung harus selalu menjaga rekan.",
            "Cerita film ini sangat dekat dengan kehidupan nyata.",
            "Ibu selalu mendukung saya diam-diam di belakang."
        )
    ),

    Exercise(
        id = "u194_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 一 位 非常 值得 信赖 的 伙伴",
        targetPinyin = "Tā shì yí wèi fēicháng zhídé xìnlài de huǒbàn",
        targetTranslation = "Dia adalah rekan yang sangat layak dipercaya.",
        correctAnswer = "Dia adalah rekan yang sangat layak dipercaya.",
        illustrationRes = 0,
        audioToSpeak = "她是一位非常值得信赖的伙伴",
        options = listOf(
            "Dia adalah rekan yang sangat layak dipercaya.",
            "Ibu selalu mendukung saya diam-diam di belakang.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Saya menitipkan kucing pada teman beberapa hari."
        )
    ),

    Exercise(
        id = "u194_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berbisnis yang paling penting adalah menjaga integritas.",
        targetHanzi = "做 生意 最 重要 的 就是 讲 诚信",
        targetPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn",
        wordChips = listOf("做:Zuò", "讲:jiǎng", "诚信:chéngxìn", "就是:jiùshì", "重要:zhòngyào", "的:de", "最:zuì", "生意:shēngyi"),
        correctAnswer = "做,生意,最,重要,的,就是,讲,诚信",
        illustrationRes = 0,
        audioToSpeak = "做生意最重要的就是讲诚信"
    ),

    Exercise(
        id = "u194_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah rekan yang sangat layak dipercaya.",
        targetHanzi = "她 是 一 位 非常 值得 信赖 的 伙伴",
        targetPinyin = "Tā shì yí wèi fēicháng zhídé xìnlài de huǒbàn",
        wordChips = listOf("的:de", "非常:fēicháng", "是:shì", "信赖:xìnlài", "位:wèi", "她:Tā", "一:yí", "值得:zhídé", "伙伴:huǒbàn"),
        correctAnswer = "她,是,一,位,非常,值得,信赖,的,伙伴",
        audioToSpeak = "她是一位非常值得信赖的伙伴"
    )
)

val bab194Stage1Part2Exercises = listOf(
    Exercise(
        id = "u194_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信赖",
        targetPinyin = "xìnlài",
        targetTranslation = "mempercayai penuh",
        correctAnswer = "mempercayai penuh",
        audioToSpeak = "信赖",
        pictureOptions = listOf(
            PictureOption("u194_s1_p2_opt1_1", "mempercayai penuh", "", R.drawable.art_rel_care, true),
            PictureOption("u194_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u194_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u194_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依赖",
        targetPinyin = "yīlài",
        targetTranslation = "bergantung pada",
        correctAnswer = "bergantung pada",
        audioToSpeak = "依赖",
        pictureOptions = listOf(
            PictureOption("u194_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u194_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u194_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u194_s1_p2_opt2_1", "bergantung pada", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u194_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诚信",
        targetPinyin = "chéngxìn",
        targetTranslation = "kejujuran / integritas",
        correctAnswer = "kejujuran / integritas",
        audioToSpeak = "诚信",
        pictureOptions = listOf(
            PictureOption("u194_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s1_p2_q3_pc1_opt1", "kejujuran / integritas", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u194_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s1_p2_m3_1", "诚信", "chéngxìn", "kejujuran / integritas"),
            MatchPairItem("u194_s1_p2_m3_2", "信赖", "xìnlài", "mempercayai penuh"),
            MatchPairItem("u194_s1_p2_m3_3", "依赖", "yīlài", "bergantung pada")
        )
    ),

    Exercise(
        id = "u194_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercayai penuh",
        sentenceWithBlank = "信赖 (________)",
        targetHanzi = "信赖",
        targetPinyin = "xìnlài",
        correctAnswer = "xinlai",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "信赖"
    ),

    Exercise(
        id = "u194_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergantung pada",
        sentenceWithBlank = "依赖 (________)",
        targetHanzi = "依赖",
        targetPinyin = "yīlài",
        correctAnswer = "yilai",
        keyboardKeys = listOf("y", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "依赖"
    ),

    Exercise(
        id = "u194_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 过度 依赖 手机 导航",
        targetPinyin = "Búyào guòdù yīlài shǒujī dǎoháng",
        targetTranslation = "Jangan terlalu bergantung pada navigasi ponsel.",
        correctAnswer = "Jangan terlalu bergantung pada navigasi ponsel.",
        audioToSpeak = "不要过度依赖手机导航",
        options = listOf(
            "Jangan terlalu bergantung pada navigasi ponsel.",
            "Cerita film ini sangat dekat dengan kehidupan nyata.",
            "Ibu selalu mendukung saya diam-diam di belakang.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda."
        )
    ),

    Exercise(
        id = "u194_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "赢得 客户 信赖 需要 长期 的 诚信",
        targetPinyin = "Yíngdé kèhù xìnlài xūyào chángqī de chéngxìn",
        targetTranslation = "Meraih kepercayaan klien butuh integritas jangka panjang.",
        correctAnswer = "Meraih kepercayaan klien butuh integritas jangka panjang.",
        illustrationRes = 0,
        audioToSpeak = "赢得客户信赖需要长期的诚信",
        options = listOf(
            "Meraih kepercayaan klien butuh integritas jangka panjang.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Saya menitipkan kucing pada teman beberapa hari.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya."
        )
    ),

    Exercise(
        id = "u194_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan terlalu bergantung pada navigasi ponsel.",
        targetHanzi = "不要 过度 依赖 手机 导航",
        targetPinyin = "Búyào guòdù yīlài shǒujī dǎoháng",
        wordChips = listOf("手机:shǒujī", "导航:dǎoháng", "不要:Búyào", "依赖:yīlài", "过度:guòdù"),
        correctAnswer = "不要,过度,依赖,手机,导航",
        illustrationRes = 0,
        audioToSpeak = "不要过度依赖手机导航"
    ),

    Exercise(
        id = "u194_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meraih kepercayaan klien butuh integritas jangka panjang.",
        targetHanzi = "赢得 客户 信赖 需要 长期 的 诚信",
        targetPinyin = "Yíngdé kèhù xìnlài xūyào chángqī de chéngxìn",
        wordChips = listOf("赢得:Yíngdé", "诚信:chéngxìn", "长期:chángqī", "的:de", "客户:kèhù", "信赖:xìnlài", "需要:xūyào"),
        correctAnswer = "赢得,客户,信赖,需要,长期,的,诚信",
        audioToSpeak = "赢得客户信赖需要长期的诚信"
    )
)
