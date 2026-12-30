package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage1Part1Exercises = listOf(
    Exercise(
        id = "u196_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "幸福的婚姻需要双方共同经营",
        targetPinyin = "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng",
        targetTranslation = "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
        dialogueSpeakerText = "哥哥和女朋友打算下个月订婚",
        dialogueSpeakerPinyin = "Gēge hé nǚpéngyou dǎsuàn xià ge yuè dìnghūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("经营:jīngyíng", "共同:gòngtóng", "双方:shuāngfāng", "婚姻:hūnyīn", "幸福:Xìngfú", "的:de", "需要:xūyào"),
        correctAnswer = "幸福,的,婚姻,需要,双方,共同,经营",
        audioToSpeak = "幸福的婚姻需要双方共同经营"
    ),
    Exercise(
        id = "u196_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥和女朋友打算下个月订婚",
        targetPinyin = "Gēge hé nǚpéngyou dǎsuàn xià ge yuè dìnghūn",
        targetTranslation = "Kakak dan pacarnya berencana bertunangan bulan depan.",
        dialogueSpeakerText = "幸福的婚姻需要双方共同经营",
        dialogueSpeakerPinyin = "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("个:ge", "女朋友:nǚpéngyou", "打算:dǎsuàn", "订婚:dìnghūn", "和:hé", "月:yuè", "下:xià", "哥哥:Gēge"),
        correctAnswer = "哥哥,和,女朋友,打算,下,个,月,订婚",
        audioToSpeak = "哥哥和女朋友打算下个月订婚"
    ),
    Exercise(
        id = "u196_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "幸福的婚姻需要双方共同经营",
        targetPinyin = "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng",
        targetTranslation = "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
        sentenceWithBlank = "____ 的 婚姻 需要 双方 共同 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("幸福:Xìngfú", "经营:jīngyíng", "共同:gòngtóng", "双方:shuāngfāng"),
        correctAnswer = "幸福,经营",
        audioToSpeak = "幸福的婚姻需要双方共同经营"
    ),
    Exercise(
        id = "u196_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥和女朋友打算下个月订婚",
        targetPinyin = "Gēge hé nǚpéngyou dǎsuàn xià ge yuè dìnghūn",
        targetTranslation = "Kakak dan pacarnya berencana bertunangan bulan depan.",
        sentenceWithBlank = "____ 和 女朋友 打算 下 个 月 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "订婚:dìnghūn", "个:ge", "女朋友:nǚpéngyou"),
        correctAnswer = "哥哥,订婚",
        audioToSpeak = "哥哥和女朋友打算下个月订婚"
    ),
    Exercise(
        id = "u196_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婚姻",
        targetPinyin = "hūnyīn",
        targetTranslation = "pernikahan",
        correctAnswer = "pernikahan",
        audioToSpeak = "婚姻",
        pictureOptions = listOf(
            PictureOption("u196_s1_p1_opt1_1", "pernikahan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u196_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u196_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订婚",
        targetPinyin = "dìnghūn",
        targetTranslation = "bertunangan",
        correctAnswer = "bertunangan",
        audioToSpeak = "订婚",
        pictureOptions = listOf(
            PictureOption("u196_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u196_s1_p1_opt2_1", "bertunangan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u196_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求婚",
        targetPinyin = "qiúhūn",
        targetTranslation = "melamar",
        correctAnswer = "melamar",
        audioToSpeak = "求婚",
        pictureOptions = listOf(
            PictureOption("u196_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s1_p1_q3_pc1_opt2", "melamar", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u196_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s1_p1_m3_1", "婚姻", "hūnyīn", "pernikahan"),
            MatchPairItem("u196_s1_p1_m3_2", "订婚", "dìnghūn", "bertunangan"),
            MatchPairItem("u196_s1_p1_m3_3", "求婚", "qiúhūn", "melamar")
        )
    ),

    Exercise(
        id = "u196_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernikahan",
        sentenceWithBlank = "婚姻 (________)",
        targetHanzi = "婚姻",
        targetPinyin = "hūnyīn",
        correctAnswer = "hunyin",
        keyboardKeys = listOf("h", "u", "n", "y", "i", "a", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "婚姻"
    ),

    Exercise(
        id = "u196_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertunangan",
        sentenceWithBlank = "订婚 (________)",
        targetHanzi = "订婚",
        targetPinyin = "dìnghūn",
        correctAnswer = "dinghun",
        keyboardKeys = listOf("d", "i", "n", "g", "h", "u", "a", "e", "o", "s", "t", "l"),
        audioToSpeak = "订婚"
    ),

    Exercise(
        id = "u196_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幸福 的 婚姻 需要 双方 共同 经营",
        targetPinyin = "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng",
        targetTranslation = "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
        correctAnswer = "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
        audioToSpeak = "幸福的婚姻需要双方共同经营",
        options = listOf(
            "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
            "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua.",
            "Kita harus mengenang kebijaksanaan leluhur.",
            "Melindungi lingkungan adalah demi kesejahteraan generasi penerus."
        )
    ),

    Exercise(
        id = "u196_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 和 女朋友 打算 下 个 月 订婚",
        targetPinyin = "Gēge hé nǚpéngyou dǎsuàn xià ge yuè dìnghūn",
        targetTranslation = "Kakak dan pacarnya berencana bertunangan bulan depan.",
        correctAnswer = "Kakak dan pacarnya berencana bertunangan bulan depan.",
        illustrationRes = 0,
        audioToSpeak = "哥哥和女朋友打算下个月订婚",
        options = listOf(
            "Kakak dan pacarnya berencana bertunangan bulan depan.",
            "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu."
        )
    ),

    Exercise(
        id = "u196_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak.",
        targetHanzi = "幸福 的 婚姻 需要 双方 共同 经营",
        targetPinyin = "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng",
        wordChips = listOf("经营:jīngyíng", "共同:gòngtóng", "双方:shuāngfāng", "婚姻:hūnyīn", "幸福:Xìngfú", "的:de", "需要:xūyào"),
        correctAnswer = "幸福,的,婚姻,需要,双方,共同,经营",
        illustrationRes = 0,
        audioToSpeak = "幸福的婚姻需要双方共同经营"
    ),

    Exercise(
        id = "u196_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak dan pacarnya berencana bertunangan bulan depan.",
        targetHanzi = "哥哥 和 女朋友 打算 下 个 月 订婚",
        targetPinyin = "Gēge hé nǚpéngyou dǎsuàn xià ge yuè dìnghūn",
        wordChips = listOf("个:ge", "女朋友:nǚpéngyou", "打算:dǎsuàn", "订婚:dìnghūn", "和:hé", "月:yuè", "下:xià", "哥哥:Gēge"),
        correctAnswer = "哥哥,和,女朋友,打算,下,个,月,订婚",
        audioToSpeak = "哥哥和女朋友打算下个月订婚"
    )
)

val bab196Stage1Part2Exercises = listOf(
    Exercise(
        id = "u196_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "订婚",
        targetPinyin = "dìnghūn",
        targetTranslation = "bertunangan",
        correctAnswer = "bertunangan",
        audioToSpeak = "订婚",
        pictureOptions = listOf(
            PictureOption("u196_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u196_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u196_s1_p2_opt1_1", "bertunangan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u196_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求婚",
        targetPinyin = "qiúhūn",
        targetTranslation = "melamar",
        correctAnswer = "melamar",
        audioToSpeak = "求婚",
        pictureOptions = listOf(
            PictureOption("u196_s1_p2_opt2_1", "melamar", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u196_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婚姻",
        targetPinyin = "hūnyīn",
        targetTranslation = "pernikahan",
        correctAnswer = "pernikahan",
        audioToSpeak = "婚姻",
        pictureOptions = listOf(
            PictureOption("u196_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s1_p2_q3_pc1_opt1", "pernikahan", "", R.drawable.art_rel_wedding, true),
            PictureOption("u196_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u196_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s1_p2_m3_1", "婚姻", "hūnyīn", "pernikahan"),
            MatchPairItem("u196_s1_p2_m3_2", "订婚", "dìnghūn", "bertunangan"),
            MatchPairItem("u196_s1_p2_m3_3", "求婚", "qiúhūn", "melamar")
        )
    ),

    Exercise(
        id = "u196_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertunangan",
        sentenceWithBlank = "订婚 (________)",
        targetHanzi = "订婚",
        targetPinyin = "dìnghūn",
        correctAnswer = "dinghun",
        keyboardKeys = listOf("d", "i", "n", "g", "h", "u", "a", "e", "o", "s", "t", "l"),
        audioToSpeak = "订婚"
    ),

    Exercise(
        id = "u196_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melamar",
        sentenceWithBlank = "求婚 (________)",
        targetHanzi = "求婚",
        targetPinyin = "qiúhūn",
        correctAnswer = "qiuhun",
        keyboardKeys = listOf("q", "i", "u", "h", "n", "a", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "求婚"
    ),

    Exercise(
        id = "u196_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 海边 浪漫 地 向 她 求婚 了",
        targetPinyin = "Tā zài hǎibiān làngmàn de xiàng tā qiúhūn le",
        targetTranslation = "Dia melamarnya secara romantis di tepi pantai.",
        correctAnswer = "Dia melamarnya secara romantis di tepi pantai.",
        audioToSpeak = "他在海边浪漫地向她求婚了",
        options = listOf(
            "Dia melamarnya secara romantis di tepi pantai.",
            "Kita harus mengenang kebijaksanaan leluhur.",
            "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.",
            "Menghormati tetua adalah tradisi keluarga kami."
        )
    ),

    Exercise(
        id = "u196_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "祝福 他们 的 婚姻 美满 幸福",
        targetPinyin = "Zhùfú tāmen de hūnyīn měimǎn xìngfú",
        targetTranslation = "Semoga pernikahan mereka harmonis dan bahagia.",
        correctAnswer = "Semoga pernikahan mereka harmonis dan bahagia.",
        illustrationRes = 0,
        audioToSpeak = "祝福他们的婚姻美满幸福",
        options = listOf(
            "Semoga pernikahan mereka harmonis dan bahagia.",
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
            "Bumi adalah rumah bersama umat manusia."
        )
    ),

    Exercise(
        id = "u196_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melamarnya secara romantis di tepi pantai.",
        targetHanzi = "他 在 海边 浪漫 地 向 她 求婚 了",
        targetPinyin = "Tā zài hǎibiān làngmàn de xiàng tā qiúhūn le",
        wordChips = listOf("他:Tā", "她:tā", "了:le", "在:zài", "向:xiàng", "地:de", "浪漫:làngmàn", "求婚:qiúhūn", "海边:hǎibiān"),
        correctAnswer = "他,在,海边,浪漫,地,向,她,求婚,了",
        illustrationRes = 0,
        audioToSpeak = "他在海边浪漫地向她求婚了"
    ),

    Exercise(
        id = "u196_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga pernikahan mereka harmonis dan bahagia.",
        targetHanzi = "祝福 他们 的 婚姻 美满 幸福",
        targetPinyin = "Zhùfú tāmen de hūnyīn měimǎn xìngfú",
        wordChips = listOf("他们:tāmen", "婚姻:hūnyīn", "幸福:xìngfú", "的:de", "美满:měimǎn", "祝福:Zhùfú"),
        correctAnswer = "祝福,他们,的,婚姻,美满,幸福",
        audioToSpeak = "祝福他们的婚姻美满幸福"
    )
)
