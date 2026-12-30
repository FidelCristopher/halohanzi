package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage4Part1Exercises = listOf(
    Exercise(
        id = "u124_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如今生活越来越好。",
        targetPinyin = "Rújīn shēnghuó yuèláiyuè hǎo.",
        targetTranslation = "Saat ini kehidupan semakin baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("越来越:yuèláiyuè", "如今:Rújīn", "生活:shēnghuó", "好。:hǎo."),
        correctAnswer = "如今,生活,越来越,好。",
        audioToSpeak = "如今生活越来越好。"
    ),
    Exercise(
        id = "u124_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我时刻记得你的话。",
        targetPinyin = "Wǒ shíkè jìde nǐde huà.",
        targetTranslation = "Saya selalu mengingat perkataanmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("记得:jìde", "时刻:shíkè", "你的:nǐde", "话。:huà.", "我:Wǒ"),
        correctAnswer = "我,时刻,记得,你的,话。",
        audioToSpeak = "我时刻记得你的话。"
    ),
    Exercise(
        id = "u124_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如今生活越来越好。",
        targetPinyin = "Rújīn shēnghuó yuèláiyuè hǎo.",
        targetTranslation = "Saat ini kehidupan semakin baik.",
        sentenceWithBlank = "____ 生活 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如今:Rújīn", "好。:hǎo.", "越来越:yuèláiyuè", "生活:shēnghuó"),
        correctAnswer = "如今,好。",
        audioToSpeak = "如今生活越来越好。"
    ),
    Exercise(
        id = "u124_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我时刻记得你的话。",
        targetPinyin = "Wǒ shíkè jìde nǐde huà.",
        targetTranslation = "Saya selalu mengingat perkataanmu.",
        sentenceWithBlank = "____ 时刻 记得 你的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "话。:huà.", "记得:jìde", "时刻:shíkè"),
        correctAnswer = "我,话。",
        audioToSpeak = "我时刻记得你的话。"
    ),
    Exercise(
        id = "u124_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当年",
        targetPinyin = "dāngnián",
        targetTranslation = "Tahun itu / masa lalu",
        correctAnswer = "Tahun itu / masa lalu",
        audioToSpeak = "当年",
        pictureOptions = listOf(
            PictureOption("u124_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u124_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u124_s4_p1_opt1_1", "Tahun itu / masa lalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u124_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        targetTranslation = "Saat ini / sekarang",
        correctAnswer = "Saat ini / sekarang",
        audioToSpeak = "如今",
        pictureOptions = listOf(
            PictureOption("u124_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u124_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u124_s4_p1_opt2_1", "Saat ini / sekarang", "", R.drawable.art_edu_study, true),
            PictureOption("u124_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u124_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时刻",
        targetPinyin = "shíkè",
        targetTranslation = "Momen / selalu",
        correctAnswer = "Momen / selalu",
        audioToSpeak = "时刻",
        pictureOptions = listOf(
            PictureOption("u124_s4_p1_q3_pc1_opt3", "Momen / selalu", "", R.drawable.art_time_clock, true),
            PictureOption("u124_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u124_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s4_p1_m3_1", "当年", "dāngnián", "Tahun itu / masa lalu"),
            MatchPairItem("u124_s4_p1_m3_2", "如今", "rújīn", "Saat ini / sekarang"),
            MatchPairItem("u124_s4_p1_m3_3", "时刻", "shíkè", "Momen / selalu")
        )
    ),

    Exercise(
        id = "u124_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahun itu / masa lalu",
        sentenceWithBlank = "当年 (________)",
        targetHanzi = "当年",
        targetPinyin = "dāngnián",
        correctAnswer = "dangnian",
        keyboardKeys = listOf("d", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当年"
    ),

    Exercise(
        id = "u124_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saat ini / sekarang",
        sentenceWithBlank = "如今 (________)",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        correctAnswer = "rujin",
        keyboardKeys = listOf("r", "u", "j", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "如今"
    ),

    Exercise(
        id = "u124_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如今 生活 越来越 好。",
        targetPinyin = "Rújīn shēnghuó yuèláiyuè hǎo.",
        targetTranslation = "Saat ini kehidupan semakin baik.",
        correctAnswer = "Saat ini kehidupan semakin baik.",
        audioToSpeak = "如今生活越来越好。",
        options = listOf(
            "Saat ini kehidupan semakin baik.",
            "Toko memberikan hadiah yang cantik.",
            "Teman menghadiahkan sebuah lukisan kepada saya.",
            "Hari ini beli kopi gratis hadiah kue kecil."
        )
    ),

    Exercise(
        id = "u124_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 时刻 记得 你的 话。",
        targetPinyin = "Wǒ shíkè jìde nǐde huà.",
        targetTranslation = "Saya selalu mengingat perkataanmu.",
        correctAnswer = "Saya selalu mengingat perkataanmu.",
        illustrationRes = 0,
        audioToSpeak = "我时刻记得你的话。",
        options = listOf(
            "Saya selalu mengingat perkataanmu.",
            "Ini adalah momen paling bahagia dalam hidup saya.",
            "Di sini ada supermarket berskala besar.",
            "Lima lebih besar dari tiga."
        )
    ),

    Exercise(
        id = "u124_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ini kehidupan semakin baik.",
        targetHanzi = "如今 生活 越来越 好。",
        targetPinyin = "Rújīn shēnghuó yuèláiyuè hǎo.",
        wordChips = listOf("越来越:yuèláiyuè", "如今:Rújīn", "生活:shēnghuó", "好。:hǎo."),
        correctAnswer = "如今,生活,越来越,好。",
        illustrationRes = 0,
        audioToSpeak = "如今生活越来越好。"
    ),

    Exercise(
        id = "u124_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya selalu mengingat perkataanmu.",
        targetHanzi = "我 时刻 记得 你的 话。",
        targetPinyin = "Wǒ shíkè jìde nǐde huà.",
        wordChips = listOf("记得:jìde", "时刻:shíkè", "你的:nǐde", "话。:huà.", "我:Wǒ"),
        correctAnswer = "我,时刻,记得,你的,话。",
        audioToSpeak = "我时刻记得你的话。"
    )
)

val bab124Stage4Part2Exercises = listOf(
    Exercise(
        id = "u124_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        targetTranslation = "Saat ini / sekarang",
        correctAnswer = "Saat ini / sekarang",
        audioToSpeak = "如今",
        pictureOptions = listOf(
            PictureOption("u124_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u124_s4_p2_opt1_1", "Saat ini / sekarang", "", R.drawable.art_edu_classroom, true),
            PictureOption("u124_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u124_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u124_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时刻",
        targetPinyin = "shíkè",
        targetTranslation = "Momen / selalu",
        correctAnswer = "Momen / selalu",
        audioToSpeak = "时刻",
        pictureOptions = listOf(
            PictureOption("u124_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s4_p2_opt2_1", "Momen / selalu", "", R.drawable.art_time_clock, true),
            PictureOption("u124_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u124_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当年",
        targetPinyin = "dāngnián",
        targetTranslation = "Tahun itu / masa lalu",
        correctAnswer = "Tahun itu / masa lalu",
        audioToSpeak = "当年",
        pictureOptions = listOf(
            PictureOption("u124_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u124_s4_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u124_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s4_p2_q3_pc1_opt2", "Tahun itu / masa lalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u124_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s4_p2_m3_1", "当年", "dāngnián", "Tahun itu / masa lalu"),
            MatchPairItem("u124_s4_p2_m3_2", "如今", "rújīn", "Saat ini / sekarang"),
            MatchPairItem("u124_s4_p2_m3_3", "时刻", "shíkè", "Momen / selalu")
        )
    ),

    Exercise(
        id = "u124_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saat ini / sekarang",
        sentenceWithBlank = "如今 (________)",
        targetHanzi = "如今",
        targetPinyin = "rújīn",
        correctAnswer = "rujin",
        keyboardKeys = listOf("r", "u", "j", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "如今"
    ),

    Exercise(
        id = "u124_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Momen / selalu",
        sentenceWithBlank = "时刻 (________)",
        targetHanzi = "时刻",
        targetPinyin = "shíkè",
        correctAnswer = "shike",
        keyboardKeys = listOf("s", "h", "i", "k", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时刻"
    ),

    Exercise(
        id = "u124_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 常给 我们 讲 当年的 故事。",
        targetPinyin = "Yéye chánggěi wǒmen jiǎng dāngniánde gùshi.",
        targetTranslation = "Kakek sering menceritakan kisah masa lalu kepada kami.",
        correctAnswer = "Kakek sering menceritakan kisah masa lalu kepada kami.",
        audioToSpeak = "爷爷常给我们讲当年的故事。",
        options = listOf(
            "Kakek sering menceritakan kisah masa lalu kepada kami.",
            "Teman menghadiahkan sebuah lukisan kepada saya.",
            "Hari ini beli kopi gratis hadiah kue kecil.",
            "Saat ini kehidupan semakin baik."
        )
    ),

    Exercise(
        id = "u124_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 我 人生中 最 幸福的 时刻。",
        targetPinyin = "Zhèshì wǒ rénshēngzhōng zuì xìngfúde shíkè.",
        targetTranslation = "Ini adalah momen paling bahagia dalam hidup saya.",
        correctAnswer = "Ini adalah momen paling bahagia dalam hidup saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我人生中最幸福的时刻。",
        options = listOf(
            "Ini adalah momen paling bahagia dalam hidup saya.",
            "Di sini ada supermarket berskala besar.",
            "Lima lebih besar dari tiga.",
            "Beberapa tahun ini perubahan kampung halaman sangat besar."
        )
    ),

    Exercise(
        id = "u124_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek sering menceritakan kisah masa lalu kepada kami.",
        targetHanzi = "爷爷 常给 我们 讲 当年的 故事。",
        targetPinyin = "Yéye chánggěi wǒmen jiǎng dāngniánde gùshi.",
        wordChips = listOf("我们:wǒmen", "爷爷:Yéye", "讲:jiǎng", "常给:chánggěi", "当年的:dāngniánde", "故事。:gùshi."),
        correctAnswer = "爷爷,常给,我们,讲,当年的,故事。",
        illustrationRes = 0,
        audioToSpeak = "爷爷常给我们讲当年的故事。"
    ),

    Exercise(
        id = "u124_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah momen paling bahagia dalam hidup saya.",
        targetHanzi = "这是 我 人生中 最 幸福的 时刻。",
        targetPinyin = "Zhèshì wǒ rénshēngzhōng zuì xìngfúde shíkè.",
        wordChips = listOf("时刻。:shíkè.", "最:zuì", "我:wǒ", "幸福的:xìngfúde", "人生中:rénshēngzhōng", "这是:Zhèshì"),
        correctAnswer = "这是,我,人生中,最,幸福的,时刻。",
        audioToSpeak = "这是我人生中最幸福的时刻。"
    )
)
