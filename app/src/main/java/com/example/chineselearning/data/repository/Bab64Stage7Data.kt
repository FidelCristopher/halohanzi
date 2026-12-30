package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage7Part1Exercises = listOf(
    Exercise(
        id = "u64_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很想念家乡。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiāxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        dialogueSpeakerText = "妹妹很喜欢巧克力。",
        dialogueSpeakerPinyin = "Mèimei hěn xǐhuan qiǎokèlì.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "我:Wǒ", "想念:xiǎngniàn", "家乡。:jiāxiāng."),
        correctAnswer = "我,很,想念,家乡。",
        audioToSpeak = "我很想念家乡。"
    ),
    Exercise(
        id = "u64_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹很喜欢巧克力。",
        targetPinyin = "Mèimei hěn xǐhuan qiǎokèlì.",
        targetTranslation = "Adik perempuan sangat suka cokelat.",
        dialogueSpeakerText = "我很想念家乡。",
        dialogueSpeakerPinyin = "Wǒ hěn xiǎngniàn jiāxiāng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妹妹:Mèimei", "很:hěn", "喜欢:xǐhuan", "巧克力。:qiǎokèlì."),
        correctAnswer = "妹妹,很,喜欢,巧克力。",
        audioToSpeak = "妹妹很喜欢巧克力。"
    ),
    Exercise(
        id = "u64_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很想念家乡。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiāxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        sentenceWithBlank = "____ 很 想念 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "家乡。:jiāxiāng.", "很:hěn", "想念:xiǎngniàn"),
        correctAnswer = "我,家乡。",
        audioToSpeak = "我很想念家乡。"
    ),
    Exercise(
        id = "u64_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹很喜欢巧克力。",
        targetPinyin = "Mèimei hěn xǐhuan qiǎokèlì.",
        targetTranslation = "Adik perempuan sangat suka cokelat.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "巧克力。:qiǎokèlì.", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,巧克力。",
        audioToSpeak = "妹妹很喜欢巧克力。"
    ),
    Exercise(
        id = "u64_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家乡",
        targetPinyin = "jiāxiāng",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "家乡",
        pictureOptions = listOf(
            PictureOption("u64_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u64_s7_p1_opt1_1", "Kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u64_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u64_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        targetTranslation = "Cokelat",
        correctAnswer = "Cokelat",
        audioToSpeak = "巧克力",
        pictureOptions = listOf(
            PictureOption("u64_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s7_p1_opt2_1", "Cokelat", "", R.drawable.art_sport_running, true),
            PictureOption("u64_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u64_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s7_p1_m3_1", "家乡", "jiāxiāng", "Kampung halaman"),
            MatchPairItem("u64_s7_p1_m3_2", "巧克力", "qiǎokèlì", "Cokelat")
        )
    ),

    Exercise(
        id = "u64_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kampung halaman",
        sentenceWithBlank = "家乡 (________)",
        targetHanzi = "家乡",
        targetPinyin = "jiāxiāng",
        correctAnswer = "jiaxiang",
        keyboardKeys = listOf("j", "i", "a", "x", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "家乡"
    ),

    Exercise(
        id = "u64_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cokelat",
        sentenceWithBlank = "巧克力 (________)",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        correctAnswer = "qiaokeli",
        keyboardKeys = listOf("q", "i", "a", "o", "k", "e", "l", "u", "n", "g", "h", "s"),
        audioToSpeak = "巧克力"
    ),

    Exercise(
        id = "u64_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 想念 家乡。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiāxiāng.",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        correctAnswer = "Saya sangat merindukan kampung halaman.",
        audioToSpeak = "我很想念家乡。",
        options = listOf(
            "Saya sangat merindukan kampung halaman.",
            "Setelah gagal jangan menyerah, teruslah berusaha.",
            "Dia bisa kungfu Tiongkok.",
            "Kebetulan sekali, bertemu kamu lagi!"
        )
    ),

    Exercise(
        id = "u64_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妹妹 很 喜欢 巧克力。",
        targetPinyin = "Mèimei hěn xǐhuan qiǎokèlì.",
        targetTranslation = "Adik perempuan sangat suka cokelat.",
        correctAnswer = "Adik perempuan sangat suka cokelat.",
        illustrationRes = 0,
        audioToSpeak = "妹妹很喜欢巧克力。",
        options = listOf(
            "Adik perempuan sangat suka cokelat.",
            "Banyak mendengar rekaman dapat meningkatkan kemampuan menyimak.",
            "Saya sangat merindukan kampung halaman.",
            "Pemandangan kampung halaman saya sangat indah."
        )
    ),

    Exercise(
        id = "u64_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat merindukan kampung halaman.",
        targetHanzi = "我 很 想念 家乡。",
        targetPinyin = "Wǒ hěn xiǎngniàn jiāxiāng.",
        wordChips = listOf("很:hěn", "我:Wǒ", "想念:xiǎngniàn", "家乡。:jiāxiāng."),
        correctAnswer = "我,很,想念,家乡。",
        illustrationRes = 0,
        audioToSpeak = "我很想念家乡。"
    ),

    Exercise(
        id = "u64_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan sangat suka cokelat.",
        targetHanzi = "妹妹 很 喜欢 巧克力。",
        targetPinyin = "Mèimei hěn xǐhuan qiǎokèlì.",
        wordChips = listOf("妹妹:Mèimei", "很:hěn", "喜欢:xǐhuan", "巧克力。:qiǎokèlì."),
        correctAnswer = "妹妹,很,喜欢,巧克力。",
        audioToSpeak = "妹妹很喜欢巧克力。"
    )
)

val bab64Stage7Part2Exercises = listOf(
    Exercise(
        id = "u64_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        targetTranslation = "Cokelat",
        correctAnswer = "Cokelat",
        audioToSpeak = "巧克力",
        pictureOptions = listOf(
            PictureOption("u64_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s7_p2_opt1_1", "Cokelat", "", R.drawable.art_sport_running, true),
            PictureOption("u64_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u64_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家乡",
        targetPinyin = "jiāxiāng",
        targetTranslation = "Kampung halaman",
        correctAnswer = "Kampung halaman",
        audioToSpeak = "家乡",
        pictureOptions = listOf(
            PictureOption("u64_s7_p2_q2_pc1_opt1", "Kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u64_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u64_s7_p2_q2_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u64_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s7_p2_m2_1", "家乡", "jiāxiāng", "Kampung halaman"),
            MatchPairItem("u64_s7_p2_m2_2", "巧克力", "qiǎokèlì", "Cokelat")
        )
    ),

    Exercise(
        id = "u64_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cokelat",
        sentenceWithBlank = "巧克力 (________)",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        correctAnswer = "qiaokeli",
        keyboardKeys = listOf("q", "i", "a", "o", "k", "e", "l", "u", "n", "g", "h", "s"),
        audioToSpeak = "巧克力"
    ),

    Exercise(
        id = "u64_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 家乡 风景 非常 漂亮。",
        targetPinyin = "Wǒ de jiāxiāng fēngjǐng fēicháng piàoliang.",
        targetTranslation = "Pemandangan kampung halaman saya sangat indah.",
        correctAnswer = "Pemandangan kampung halaman saya sangat indah.",
        audioToSpeak = "我的家乡风景非常漂亮。",
        options = listOf(
            "Pemandangan kampung halaman saya sangat indah.",
            "Dia bisa kungfu Tiongkok.",
            "Kebetulan sekali, bertemu kamu lagi!",
            "Pak, permisi bagaimana jalan ke bandara?"
        )
    ),

    Exercise(
        id = "u64_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 送 我 一盒 巧克力。",
        targetPinyin = "Péngyou sòng wǒ yìhé qiǎokèlì.",
        targetTranslation = "Teman menghadiahkan saya sekotak cokelat.",
        correctAnswer = "Teman menghadiahkan saya sekotak cokelat.",
        illustrationRes = 0,
        audioToSpeak = "朋友送我一盒巧克力。",
        options = listOf(
            "Teman menghadiahkan saya sekotak cokelat.",
            "Saya sangat merindukan kampung halaman.",
            "Adik perempuan sangat suka cokelat.",
            "Pemandangan kampung halaman saya sangat indah."
        )
    ),

    Exercise(
        id = "u64_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan kampung halaman saya sangat indah.",
        targetHanzi = "我 的 家乡 风景 非常 漂亮。",
        targetPinyin = "Wǒ de jiāxiāng fēngjǐng fēicháng piàoliang.",
        wordChips = listOf("漂亮。:piàoliang.", "的:de", "非常:fēicháng", "我:Wǒ", "风景:fēngjǐng", "家乡:jiāxiāng"),
        correctAnswer = "我,的,家乡,风景,非常,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "我的家乡风景非常漂亮。"
    ),

    Exercise(
        id = "u64_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman menghadiahkan saya sekotak cokelat.",
        targetHanzi = "朋友 送 我 一盒 巧克力。",
        targetPinyin = "Péngyou sòng wǒ yìhé qiǎokèlì.",
        wordChips = listOf("巧克力。:qiǎokèlì.", "我:wǒ", "送:sòng", "朋友:Péngyou", "一盒:yìhé"),
        correctAnswer = "朋友,送,我,一盒,巧克力。",
        audioToSpeak = "朋友送我一盒巧克力。"
    )
)
