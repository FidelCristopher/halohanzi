package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab65Stage6Part1Exercises = listOf(
    Exercise(
        id = "u65_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我早上六点醒了。",
        targetPinyin = "Wǒ zǎoshang liùdiǎn xǐng le.",
        targetTranslation = "Saya bangun jam enam pagi.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("六点:liùdiǎn", "早上:zǎoshang", "我:Wǒ", "了。:le.", "醒:xǐng"),
        correctAnswer = "我,早上,六点,醒,了。",
        audioToSpeak = "我早上六点醒了。"
    ),
    Exercise(
        id = "u65_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你提醒我。",
        targetPinyin = "Xièxie nǐ tíxǐng wǒ.",
        targetTranslation = "Terima kasih sudah mengingatkan saya.",
        dialogueSpeakerText = "这是给你的，请收下。",
        dialogueSpeakerPinyin = "Zhè shì gěi nǐ de, qǐng shōuxià.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "提醒:tíxǐng", "我。:wǒ."),
        correctAnswer = "谢谢,你,提醒,我。",
        audioToSpeak = "谢谢你提醒我。"
    ),
    Exercise(
        id = "u65_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我早上六点醒了。",
        targetPinyin = "Wǒ zǎoshang liùdiǎn xǐng le.",
        targetTranslation = "Saya bangun jam enam pagi.",
        sentenceWithBlank = "____ 早上 六点 醒 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "六点:liùdiǎn", "早上:zǎoshang"),
        correctAnswer = "我,了。",
        audioToSpeak = "我早上六点醒了。"
    ),
    Exercise(
        id = "u65_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你提醒我。",
        targetPinyin = "Xièxie nǐ tíxǐng wǒ.",
        targetTranslation = "Terima kasih sudah mengingatkan saya.",
        sentenceWithBlank = "____ 你 提醒 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "我。:wǒ.", "你:nǐ", "提醒:tíxǐng"),
        correctAnswer = "谢谢,我。",
        audioToSpeak = "谢谢你提醒我。"
    ),
    Exercise(
        id = "u65_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醒",
        targetPinyin = "xǐng",
        targetTranslation = "Bangun / sadar",
        correctAnswer = "Bangun / sadar",
        audioToSpeak = "醒",
        pictureOptions = listOf(
            PictureOption("u65_s6_p1_opt1_1", "Bangun / sadar", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u65_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u65_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        targetTranslation = "Mengingatkan",
        correctAnswer = "Mengingatkan",
        audioToSpeak = "提醒",
        pictureOptions = listOf(
            PictureOption("u65_s6_p1_opt2_1", "Mengingatkan", "", R.drawable.art_social_discussion, true),
            PictureOption("u65_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u65_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u65_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只好",
        targetPinyin = "zhǐhǎo",
        targetTranslation = "Terpaksa",
        correctAnswer = "Terpaksa",
        audioToSpeak = "只好",
        pictureOptions = listOf(
            PictureOption("u65_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s6_p1_q3_pc1_opt1", "Terpaksa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u65_s6_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u65_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s6_p1_m3_1", "醒", "xǐng", "Bangun / sadar"),
            MatchPairItem("u65_s6_p1_m3_2", "提醒", "tíxǐng", "Mengingatkan"),
            MatchPairItem("u65_s6_p1_m3_3", "只好", "zhǐhǎo", "Terpaksa")
        )
    ),

    Exercise(
        id = "u65_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bangun / sadar",
        sentenceWithBlank = "醒 (________)",
        targetHanzi = "醒",
        targetPinyin = "xǐng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "醒"
    ),

    Exercise(
        id = "u65_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengingatkan",
        sentenceWithBlank = "提醒 (________)",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        correctAnswer = "tixing",
        keyboardKeys = listOf("t", "i", "x", "n", "g", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "提醒"
    ),

    Exercise(
        id = "u65_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 早上 六点 醒 了。",
        targetPinyin = "Wǒ zǎoshang liùdiǎn xǐng le.",
        targetTranslation = "Saya bangun jam enam pagi.",
        correctAnswer = "Saya bangun jam enam pagi.",
        audioToSpeak = "我早上六点醒了。",
        options = listOf(
            "Saya bangun jam enam pagi.",
            "Saya tidak meragukanmu.",
            "Kamu tahu alasan dia terlambat?",
            "Kejadian ini memberi kesan mendalam bagi saya."
        )
    ),

    Exercise(
        id = "u65_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 你 提醒 我。",
        targetPinyin = "Xièxie nǐ tíxǐng wǒ.",
        targetTranslation = "Terima kasih sudah mengingatkan saya.",
        correctAnswer = "Terima kasih sudah mengingatkan saya.",
        illustrationRes = 0,
        audioToSpeak = "谢谢你提醒我。",
        options = listOf(
            "Terima kasih sudah mengingatkan saya.",
            "Saya bangun jam enam pagi.",
            "Di luar hujan, saya terpaksa di rumah.",
            "Tolong ingatkan saya membawa laptop besok."
        )
    ),

    Exercise(
        id = "u65_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bangun jam enam pagi.",
        targetHanzi = "我 早上 六点 醒 了。",
        targetPinyin = "Wǒ zǎoshang liùdiǎn xǐng le.",
        wordChips = listOf("六点:liùdiǎn", "早上:zǎoshang", "我:Wǒ", "了。:le.", "醒:xǐng"),
        correctAnswer = "我,早上,六点,醒,了。",
        illustrationRes = 0,
        audioToSpeak = "我早上六点醒了。"
    ),

    Exercise(
        id = "u65_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih sudah mengingatkan saya.",
        targetHanzi = "谢谢 你 提醒 我。",
        targetPinyin = "Xièxie nǐ tíxǐng wǒ.",
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "提醒:tíxǐng", "我。:wǒ."),
        correctAnswer = "谢谢,你,提醒,我。",
        audioToSpeak = "谢谢你提醒我。"
    )
)

val bab65Stage6Part2Exercises = listOf(
    Exercise(
        id = "u65_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        targetTranslation = "Mengingatkan",
        correctAnswer = "Mengingatkan",
        audioToSpeak = "提醒",
        pictureOptions = listOf(
            PictureOption("u65_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u65_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u65_s6_p2_opt1_1", "Mengingatkan", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u65_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只好",
        targetPinyin = "zhǐhǎo",
        targetTranslation = "Terpaksa",
        correctAnswer = "Terpaksa",
        audioToSpeak = "只好",
        pictureOptions = listOf(
            PictureOption("u65_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u65_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u65_s6_p2_opt2_1", "Terpaksa", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u65_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醒",
        targetPinyin = "xǐng",
        targetTranslation = "Bangun / sadar",
        correctAnswer = "Bangun / sadar",
        audioToSpeak = "醒",
        pictureOptions = listOf(
            PictureOption("u65_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s6_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u65_s6_p2_q3_pc1_opt2", "Bangun / sadar", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u65_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u65_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s6_p2_m3_1", "醒", "xǐng", "Bangun / sadar"),
            MatchPairItem("u65_s6_p2_m3_2", "提醒", "tíxǐng", "Mengingatkan"),
            MatchPairItem("u65_s6_p2_m3_3", "只好", "zhǐhǎo", "Terpaksa")
        )
    ),

    Exercise(
        id = "u65_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengingatkan",
        sentenceWithBlank = "提醒 (________)",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        correctAnswer = "tixing",
        keyboardKeys = listOf("t", "i", "x", "n", "g", "a", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "提醒"
    ),

    Exercise(
        id = "u65_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terpaksa",
        sentenceWithBlank = "只好 (________)",
        targetHanzi = "只好",
        targetPinyin = "zhǐhǎo",
        correctAnswer = "zhihao",
        keyboardKeys = listOf("z", "h", "i", "a", "o", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "只好"
    ),

    Exercise(
        id = "u65_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下雨， 我 只好 在 家。",
        targetPinyin = "Wàimiàn xiàyǔ, wǒ zhǐhǎo zài jiā.",
        targetTranslation = "Di luar hujan, saya terpaksa di rumah.",
        correctAnswer = "Di luar hujan, saya terpaksa di rumah.",
        audioToSpeak = "外面下雨，我只好在家。",
        options = listOf(
            "Di luar hujan, saya terpaksa di rumah.",
            "Kamu tahu alasan dia terlambat?",
            "Kejadian ini memberi kesan mendalam bagi saya.",
            "Hari ini sungguh tak terlupakan!"
        )
    ),

    Exercise(
        id = "u65_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 提醒 我 明天 带 电脑。",
        targetPinyin = "Qǐng tíxǐng wǒ míngtiān dài diànnǎo.",
        targetTranslation = "Tolong ingatkan saya membawa laptop besok.",
        correctAnswer = "Tolong ingatkan saya membawa laptop besok.",
        illustrationRes = 0,
        audioToSpeak = "请提醒我明天带电脑。",
        options = listOf(
            "Tolong ingatkan saya membawa laptop besok.",
            "Terima kasih sudah mengingatkan saya.",
            "Di luar hujan, saya terpaksa di rumah.",
            "Orang-orang di sini sangat ramah."
        )
    ),

    Exercise(
        id = "u65_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar hujan, saya terpaksa di rumah.",
        targetHanzi = "外面 下雨， 我 只好 在 家。",
        targetPinyin = "Wàimiàn xiàyǔ, wǒ zhǐhǎo zài jiā.",
        wordChips = listOf("只好:zhǐhǎo", "家。:jiā.", "在:zài", "下雨，:xiàyǔ,", "外面:Wàimiàn", "我:wǒ"),
        correctAnswer = "外面,下雨，,我,只好,在,家。",
        illustrationRes = 0,
        audioToSpeak = "外面下雨，我只好在家。"
    ),

    Exercise(
        id = "u65_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong ingatkan saya membawa laptop besok.",
        targetHanzi = "请 提醒 我 明天 带 电脑。",
        targetPinyin = "Qǐng tíxǐng wǒ míngtiān dài diànnǎo.",
        wordChips = listOf("带:dài", "我:wǒ", "提醒:tíxǐng", "请:Qǐng", "明天:míngtiān", "电脑。:diànnǎo."),
        correctAnswer = "请,提醒,我,明天,带,电脑。",
        audioToSpeak = "请提醒我明天带电脑。"
    )
)
