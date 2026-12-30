package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage2Part1Exercises = listOf(
    Exercise(
        id = "u106_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哦，我明白了。",
        targetPinyin = "Ò, wǒ míngbai le.",
        targetTranslation = "Oh, aku mengerti.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明白:míngbai", "了。:le.", "我:wǒ", "哦，:Ò,"),
        correctAnswer = "哦，,我,明白,了。",
        audioToSpeak = "哦，我明白了。"
    ),
    Exercise(
        id = "u106_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "呀，这猫真可爱！",
        targetPinyin = "Yā, zhè māo zhēn kě'ài!",
        targetTranslation = "Wah, kucing ini lucu sekali!",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "呀，:Yā,", "猫:māo", "可爱！:kě'ài!", "这:zhè"),
        correctAnswer = "呀，,这,猫,真,可爱！",
        audioToSpeak = "呀，这猫真可爱！"
    ),
    Exercise(
        id = "u106_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哦，我明白了。",
        targetPinyin = "Ò, wǒ míngbai le.",
        targetTranslation = "Oh, aku mengerti.",
        sentenceWithBlank = "____ 我 明白 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哦，:Ò,", "了。:le.", "明白:míngbai", "我:wǒ"),
        correctAnswer = "哦，,了。",
        audioToSpeak = "哦，我明白了。"
    ),
    Exercise(
        id = "u106_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "呀，这猫真可爱！",
        targetPinyin = "Yā, zhè māo zhēn kě'ài!",
        targetTranslation = "Wah, kucing ini lucu sekali!",
        sentenceWithBlank = "____ 这 猫 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("呀，:Yā,", "可爱！:kě'ài!", "真:zhēn", "猫:māo"),
        correctAnswer = "呀，,可爱！",
        audioToSpeak = "呀，这猫真可爱！"
    ),
    Exercise(
        id = "u106_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哦",
        targetPinyin = "ò",
        targetTranslation = "Oh (paham)",
        correctAnswer = "Oh (paham)",
        audioToSpeak = "哦",
        pictureOptions = listOf(
            PictureOption("u106_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s2_p1_opt1_1", "Oh (paham)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u106_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呀",
        targetPinyin = "yā",
        targetTranslation = "Wah / ah",
        correctAnswer = "Wah / ah",
        audioToSpeak = "呀",
        pictureOptions = listOf(
            PictureOption("u106_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u106_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u106_s2_p1_opt2_1", "Wah / ah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u106_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哈",
        targetPinyin = "hā",
        targetTranslation = "Ha (suara tawa)",
        correctAnswer = "Ha (suara tawa)",
        audioToSpeak = "哈",
        pictureOptions = listOf(
            PictureOption("u106_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u106_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s2_p1_q3_pc1_opt2", "Ha (suara tawa)", "", R.drawable.art_body_ear, true),
            PictureOption("u106_s2_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u106_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p1_m3_1", "哦", "ò", "Oh (paham)"),
            MatchPairItem("u106_s2_p1_m3_2", "呀", "yā", "Wah / ah"),
            MatchPairItem("u106_s2_p1_m3_3", "哈", "hā", "Ha (suara tawa)")
        )
    ),

    Exercise(
        id = "u106_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Oh (paham)",
        sentenceWithBlank = "哦 (________)",
        targetHanzi = "哦",
        targetPinyin = "ò",
        correctAnswer = "o",
        keyboardKeys = listOf("o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "哦"
    ),

    Exercise(
        id = "u106_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wah / ah",
        sentenceWithBlank = "呀 (________)",
        targetHanzi = "呀",
        targetPinyin = "yā",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "呀"
    ),

    Exercise(
        id = "u106_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哦， 我 明白 了。",
        targetPinyin = "Ò, wǒ míngbai le.",
        targetTranslation = "Oh, aku mengerti.",
        correctAnswer = "Oh, aku mengerti.",
        audioToSpeak = "哦，我明白了。",
        options = listOf(
            "Oh, aku mengerti.",
            "Ha, yang kamu katakan sungguh lucu!",
            "Oh, ternyata dia kakak laki-lakimu.",
            "Kami sedang berbincang."
        )
    ),

    Exercise(
        id = "u106_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "呀， 这 猫 真 可爱！",
        targetPinyin = "Yā, zhè māo zhēn kě'ài!",
        targetTranslation = "Wah, kucing ini lucu sekali!",
        correctAnswer = "Wah, kucing ini lucu sekali!",
        illustrationRes = 0,
        audioToSpeak = "呀，这猫真可爱！",
        options = listOf(
            "Wah, kucing ini lucu sekali!",
            "Nada bicaranya sangat baik.",
            "Guru dan murid sedang berbincang.",
            "Tolong bicaralah dengan nada yang ramah."
        )
    ),

    Exercise(
        id = "u106_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Oh, aku mengerti.",
        targetHanzi = "哦， 我 明白 了。",
        targetPinyin = "Ò, wǒ míngbai le.",
        wordChips = listOf("明白:míngbai", "了。:le.", "我:wǒ", "哦，:Ò,"),
        correctAnswer = "哦，,我,明白,了。",
        illustrationRes = 0,
        audioToSpeak = "哦，我明白了。"
    ),

    Exercise(
        id = "u106_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wah, kucing ini lucu sekali!",
        targetHanzi = "呀， 这 猫 真 可爱！",
        targetPinyin = "Yā, zhè māo zhēn kě'ài!",
        wordChips = listOf("真:zhēn", "呀，:Yā,", "猫:māo", "可爱！:kě'ài!", "这:zhè"),
        correctAnswer = "呀，,这,猫,真,可爱！",
        audioToSpeak = "呀，这猫真可爱！"
    )
)

val bab106Stage2Part2Exercises = listOf(
    Exercise(
        id = "u106_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呀",
        targetPinyin = "yā",
        targetTranslation = "Wah / ah",
        correctAnswer = "Wah / ah",
        audioToSpeak = "呀",
        pictureOptions = listOf(
            PictureOption("u106_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s2_p2_opt1_1", "Wah / ah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u106_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u106_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哈",
        targetPinyin = "hā",
        targetTranslation = "Ha (suara tawa)",
        correctAnswer = "Ha (suara tawa)",
        audioToSpeak = "哈",
        pictureOptions = listOf(
            PictureOption("u106_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u106_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u106_s2_p2_opt2_1", "Ha (suara tawa)", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u106_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哦",
        targetPinyin = "ò",
        targetTranslation = "Oh (paham)",
        correctAnswer = "Oh (paham)",
        audioToSpeak = "哦",
        pictureOptions = listOf(
            PictureOption("u106_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s2_p2_q3_pc1_opt3", "Oh (paham)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u106_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s2_p2_m3_1", "哦", "ò", "Oh (paham)"),
            MatchPairItem("u106_s2_p2_m3_2", "呀", "yā", "Wah / ah"),
            MatchPairItem("u106_s2_p2_m3_3", "哈", "hā", "Ha (suara tawa)")
        )
    ),

    Exercise(
        id = "u106_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wah / ah",
        sentenceWithBlank = "呀 (________)",
        targetHanzi = "呀",
        targetPinyin = "yā",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "呀"
    ),

    Exercise(
        id = "u106_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ha (suara tawa)",
        sentenceWithBlank = "哈 (________)",
        targetHanzi = "哈",
        targetPinyin = "hā",
        correctAnswer = "ha",
        keyboardKeys = listOf("h", "a", "e", "i", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "哈"
    ),

    Exercise(
        id = "u106_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哈， 你 说 得 真 好笑！",
        targetPinyin = "Hā, nǐ shuō de zhēn hǎoxiào!",
        targetTranslation = "Ha, yang kamu katakan sungguh lucu!",
        correctAnswer = "Ha, yang kamu katakan sungguh lucu!",
        audioToSpeak = "哈，你说得真好笑！",
        options = listOf(
            "Ha, yang kamu katakan sungguh lucu!",
            "Oh, ternyata dia kakak laki-lakimu.",
            "Kami sedang berbincang.",
            "Nada bicaranya sangat baik."
        )
    ),

    Exercise(
        id = "u106_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哦， 原来 他 是 你的 哥哥。",
        targetPinyin = "Ò, yuánlái tā shì nǐde gēge.",
        targetTranslation = "Oh, ternyata dia kakak laki-lakimu.",
        correctAnswer = "Oh, ternyata dia kakak laki-lakimu.",
        illustrationRes = 0,
        audioToSpeak = "哦，原来他是你的哥哥。",
        options = listOf(
            "Oh, ternyata dia kakak laki-lakimu.",
            "Guru dan murid sedang berbincang.",
            "Tolong bicaralah dengan nada yang ramah.",
            "Cuaca hari ini sangat bagus."
        )
    ),

    Exercise(
        id = "u106_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ha, yang kamu katakan sungguh lucu!",
        targetHanzi = "哈， 你 说 得 真 好笑！",
        targetPinyin = "Hā, nǐ shuō de zhēn hǎoxiào!",
        wordChips = listOf("你:nǐ", "好笑！:hǎoxiào!", "真:zhēn", "哈，:Hā,", "得:de", "说:shuō"),
        correctAnswer = "哈，,你,说,得,真,好笑！",
        illustrationRes = 0,
        audioToSpeak = "哈，你说得真好笑！"
    ),

    Exercise(
        id = "u106_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Oh, ternyata dia kakak laki-lakimu.",
        targetHanzi = "哦， 原来 他 是 你的 哥哥。",
        targetPinyin = "Ò, yuánlái tā shì nǐde gēge.",
        wordChips = listOf("他:tā", "你的:nǐde", "原来:yuánlái", "哥哥。:gēge.", "哦，:Ò,", "是:shì"),
        correctAnswer = "哦，,原来,他,是,你的,哥哥。",
        audioToSpeak = "哦，原来他是你的哥哥。"
    )
)
