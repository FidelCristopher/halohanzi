package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage5Part1Exercises = listOf(
    Exercise(
        id = "u90_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种颜色很适合你。",
        targetPinyin = "Zhèzhǒng yánsè hěn shìhé nǐ.",
        targetTranslation = "Warna ini sangat cocok untukmu.",
        dialogueSpeakerText = "他已经适应新生活。",
        dialogueSpeakerPinyin = "Tā yǐjīng shìyìng xīn shēnghuó.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你。:nǐ.", "这种:Zhèzhǒng", "很:hěn", "颜色:yánsè", "适合:shìhé"),
        correctAnswer = "这种,颜色,很,适合,你。",
        audioToSpeak = "这种颜色很适合你。"
    ),
    Exercise(
        id = "u90_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他已经适应新生活。",
        targetPinyin = "Tā yǐjīng shìyìng xīn shēnghuó.",
        targetTranslation = "Dia sudah beradaptasi dengan kehidupan baru.",
        dialogueSpeakerText = "这种颜色很适合你。",
        dialogueSpeakerPinyin = "Zhèzhǒng yánsè hěn shìhé nǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("已经:yǐjīng", "生活。:shēnghuó.", "新:xīn", "适应:shìyìng", "他:Tā"),
        correctAnswer = "他,已经,适应,新,生活。",
        audioToSpeak = "他已经适应新生活。"
    ),
    Exercise(
        id = "u90_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种颜色很适合你。",
        targetPinyin = "Zhèzhǒng yánsè hěn shìhé nǐ.",
        targetTranslation = "Warna ini sangat cocok untukmu.",
        sentenceWithBlank = "____ 颜色 很 适合 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "你。:nǐ.", "很:hěn", "颜色:yánsè"),
        correctAnswer = "这种,你。",
        audioToSpeak = "这种颜色很适合你。"
    ),
    Exercise(
        id = "u90_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他已经适应新生活。",
        targetPinyin = "Tā yǐjīng shìyìng xīn shēnghuó.",
        targetTranslation = "Dia sudah beradaptasi dengan kehidupan baru.",
        sentenceWithBlank = "____ 已经 适应 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "生活。:shēnghuó.", "已经:yǐjīng", "新:xīn"),
        correctAnswer = "他,生活。",
        audioToSpeak = "他已经适应新生活。"
    ),
    Exercise(
        id = "u90_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适合",
        targetPinyin = "shìhé",
        targetTranslation = "Cocok / sesuai",
        correctAnswer = "Cocok / sesuai",
        audioToSpeak = "适合",
        pictureOptions = listOf(
            PictureOption("u90_s5_p1_opt1_1", "Cocok / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u90_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u90_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        targetTranslation = "Sesuai / cocok",
        correctAnswer = "Sesuai / cocok",
        audioToSpeak = "符合",
        pictureOptions = listOf(
            PictureOption("u90_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u90_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u90_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u90_s5_p1_opt2_1", "Sesuai / cocok", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u90_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适应",
        targetPinyin = "shìyìng",
        targetTranslation = "Beradaptasi",
        correctAnswer = "Beradaptasi",
        audioToSpeak = "适应",
        pictureOptions = listOf(
            PictureOption("u90_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u90_s5_p1_q3_pc1_opt3", "Beradaptasi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u90_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u90_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p1_m3_1", "适合", "shìhé", "Cocok / sesuai"),
            MatchPairItem("u90_s5_p1_m3_2", "符合", "fúhé", "Sesuai / cocok"),
            MatchPairItem("u90_s5_p1_m3_3", "适应", "shìyìng", "Beradaptasi")
        )
    ),

    Exercise(
        id = "u90_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cocok / sesuai",
        sentenceWithBlank = "适合 (________)",
        targetHanzi = "适合",
        targetPinyin = "shìhé",
        correctAnswer = "shihe",
        keyboardKeys = listOf("s", "h", "i", "e", "a", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "适合"
    ),

    Exercise(
        id = "u90_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sesuai / cocok",
        sentenceWithBlank = "符合 (________)",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        correctAnswer = "fuhe",
        keyboardKeys = listOf("f", "u", "h", "e", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "符合"
    ),

    Exercise(
        id = "u90_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 颜色 很 适合 你。",
        targetPinyin = "Zhèzhǒng yánsè hěn shìhé nǐ.",
        targetTranslation = "Warna ini sangat cocok untukmu.",
        correctAnswer = "Warna ini sangat cocok untukmu.",
        audioToSpeak = "这种颜色很适合你。",
        options = listOf(
            "Warna ini sangat cocok untukmu.",
            "Langit senja hari ini sangat cantik.",
            "Kamu hari ini sungguh tampan!",
            "Saya akhir pekan pergi potong rambut."
        )
    ),

    Exercise(
        id = "u90_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 已经 适应 新 生活。",
        targetPinyin = "Tā yǐjīng shìyìng xīn shēnghuó.",
        targetTranslation = "Dia sudah beradaptasi dengan kehidupan baru.",
        correctAnswer = "Dia sudah beradaptasi dengan kehidupan baru.",
        illustrationRes = 0,
        audioToSpeak = "他已经适应新生活。",
        options = listOf(
            "Dia sudah beradaptasi dengan kehidupan baru.",
            "Rencana ini sesuai dengan persyaratan kami.",
            "Sepasang sepatu ini sangat cocok untuk berlari.",
            "Restoran ini sangat terkenal."
        )
    ),

    Exercise(
        id = "u90_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warna ini sangat cocok untukmu.",
        targetHanzi = "这种 颜色 很 适合 你。",
        targetPinyin = "Zhèzhǒng yánsè hěn shìhé nǐ.",
        wordChips = listOf("你。:nǐ.", "这种:Zhèzhǒng", "很:hěn", "颜色:yánsè", "适合:shìhé"),
        correctAnswer = "这种,颜色,很,适合,你。",
        illustrationRes = 0,
        audioToSpeak = "这种颜色很适合你。"
    ),

    Exercise(
        id = "u90_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah beradaptasi dengan kehidupan baru.",
        targetHanzi = "他 已经 适应 新 生活。",
        targetPinyin = "Tā yǐjīng shìyìng xīn shēnghuó.",
        wordChips = listOf("已经:yǐjīng", "生活。:shēnghuó.", "新:xīn", "适应:shìyìng", "他:Tā"),
        correctAnswer = "他,已经,适应,新,生活。",
        audioToSpeak = "他已经适应新生活。"
    )
)

val bab90Stage5Part2Exercises = listOf(
    Exercise(
        id = "u90_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        targetTranslation = "Sesuai / cocok",
        correctAnswer = "Sesuai / cocok",
        audioToSpeak = "符合",
        pictureOptions = listOf(
            PictureOption("u90_s5_p2_opt1_1", "Sesuai / cocok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u90_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u90_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适应",
        targetPinyin = "shìyìng",
        targetTranslation = "Beradaptasi",
        correctAnswer = "Beradaptasi",
        audioToSpeak = "适应",
        pictureOptions = listOf(
            PictureOption("u90_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u90_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u90_s5_p2_opt2_1", "Beradaptasi", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u90_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适合",
        targetPinyin = "shìhé",
        targetTranslation = "Cocok / sesuai",
        correctAnswer = "Cocok / sesuai",
        audioToSpeak = "适合",
        pictureOptions = listOf(
            PictureOption("u90_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u90_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s5_p2_q3_pc1_opt4", "Cocok / sesuai", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u90_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s5_p2_m3_1", "适合", "shìhé", "Cocok / sesuai"),
            MatchPairItem("u90_s5_p2_m3_2", "符合", "fúhé", "Sesuai / cocok"),
            MatchPairItem("u90_s5_p2_m3_3", "适应", "shìyìng", "Beradaptasi")
        )
    ),

    Exercise(
        id = "u90_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sesuai / cocok",
        sentenceWithBlank = "符合 (________)",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        correctAnswer = "fuhe",
        keyboardKeys = listOf("f", "u", "h", "e", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "符合"
    ),

    Exercise(
        id = "u90_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beradaptasi",
        sentenceWithBlank = "适应 (________)",
        targetHanzi = "适应",
        targetPinyin = "shìyìng",
        correctAnswer = "shiying",
        keyboardKeys = listOf("s", "h", "i", "y", "n", "g", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "适应"
    ),

    Exercise(
        id = "u90_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 计划 符合 我们 的 要求。",
        targetPinyin = "Zhège jìhuà fúhé wǒmen de yāoqiú.",
        targetTranslation = "Rencana ini sesuai dengan persyaratan kami.",
        correctAnswer = "Rencana ini sesuai dengan persyaratan kami.",
        audioToSpeak = "这个计划符合我们的要求。",
        options = listOf(
            "Rencana ini sesuai dengan persyaratan kami.",
            "Kamu hari ini sungguh tampan!",
            "Saya akhir pekan pergi potong rambut.",
            "Saya suka model baju ini."
        )
    ),

    Exercise(
        id = "u90_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 双 鞋子 很 适合 跑步。",
        targetPinyin = "Zhè shuāng xiézi hěn shìhé pǎobù.",
        targetTranslation = "Sepasang sepatu ini sangat cocok untuk berlari.",
        correctAnswer = "Sepasang sepatu ini sangat cocok untuk berlari.",
        illustrationRes = 0,
        audioToSpeak = "这双鞋子很适合跑步。",
        options = listOf(
            "Sepasang sepatu ini sangat cocok untuk berlari.",
            "Rencana ini sesuai dengan persyaratan kami.",
            "Restoran ini sangat terkenal.",
            "Lampu di dalam kamar sangat terang."
        )
    ),

    Exercise(
        id = "u90_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana ini sesuai dengan persyaratan kami.",
        targetHanzi = "这个 计划 符合 我们 的 要求。",
        targetPinyin = "Zhège jìhuà fúhé wǒmen de yāoqiú.",
        wordChips = listOf("这个:Zhège", "的:de", "符合:fúhé", "我们:wǒmen", "要求。:yāoqiú.", "计划:jìhuà"),
        correctAnswer = "这个,计划,符合,我们,的,要求。",
        illustrationRes = 0,
        audioToSpeak = "这个计划符合我们的要求。"
    ),

    Exercise(
        id = "u90_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepasang sepatu ini sangat cocok untuk berlari.",
        targetHanzi = "这 双 鞋子 很 适合 跑步。",
        targetPinyin = "Zhè shuāng xiézi hěn shìhé pǎobù.",
        wordChips = listOf("很:hěn", "这:Zhè", "适合:shìhé", "鞋子:xiézi", "双:shuāng", "跑步。:pǎobù."),
        correctAnswer = "这,双,鞋子,很,适合,跑步。",
        audioToSpeak = "这双鞋子很适合跑步。"
    )
)
