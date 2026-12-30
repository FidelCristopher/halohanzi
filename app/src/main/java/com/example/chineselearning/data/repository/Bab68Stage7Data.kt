package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage7Part1Exercises = listOf(
    Exercise(
        id = "u68_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从此他很努力。",
        targetPinyin = "Cóngcǐ tā hěn nǔlì.",
        targetTranslation = "Sejak saat itu dia sangat giat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "努力。:nǔlì.", "从此:Cóngcǐ", "他:tā"),
        correctAnswer = "从此,他,很,努力。",
        audioToSpeak = "从此他很努力。"
    ),
    Exercise(
        id = "u68_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天收听广播。",
        targetPinyin = "Wǒ měitiān shōutīng guǎngbō.",
        targetTranslation = "Saya mendengarkan siaran radio setiap hari.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "收听:shōutīng", "广播。:guǎngbō.", "每天:měitiān"),
        correctAnswer = "我,每天,收听,广播。",
        audioToSpeak = "我每天收听广播。"
    ),
    Exercise(
        id = "u68_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从此他很努力。",
        targetPinyin = "Cóngcǐ tā hěn nǔlì.",
        targetTranslation = "Sejak saat itu dia sangat giat.",
        sentenceWithBlank = "____ 他 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从此:Cóngcǐ", "努力。:nǔlì.", "很:hěn", "他:tā"),
        correctAnswer = "从此,努力。",
        audioToSpeak = "从此他很努力。"
    ),
    Exercise(
        id = "u68_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天收听广播。",
        targetPinyin = "Wǒ měitiān shōutīng guǎngbō.",
        targetTranslation = "Saya mendengarkan siaran radio setiap hari.",
        sentenceWithBlank = "____ 每天 收听 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "广播。:guǎngbō.", "收听:shōutīng", "每天:měitiān"),
        correctAnswer = "我,广播。",
        audioToSpeak = "我每天收听广播。"
    ),
    Exercise(
        id = "u68_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从此",
        targetPinyin = "cóngcǐ",
        targetTranslation = "Sejak saat itu",
        correctAnswer = "Sejak saat itu",
        audioToSpeak = "从此",
        pictureOptions = listOf(
            PictureOption("u68_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s7_p1_opt1_1", "Sejak saat itu", "", R.drawable.art_edu_study, true),
            PictureOption("u68_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u68_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        targetTranslation = "Mendengarkan siaran",
        correctAnswer = "Mendengarkan siaran",
        audioToSpeak = "收听",
        pictureOptions = listOf(
            PictureOption("u68_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s7_p1_opt2_1", "Mendengarkan siaran", "", R.drawable.art_body_ear, true),
            PictureOption("u68_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u68_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s7_p1_m3_1", "从此", "cóngcǐ", "Sejak saat itu"),
            MatchPairItem("u68_s7_p1_m3_2", "收听", "shōutīng", "Mendengarkan siaran")
        )
    ),

    Exercise(
        id = "u68_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sejak saat itu",
        sentenceWithBlank = "从此 (________)",
        targetHanzi = "从此",
        targetPinyin = "cóngcǐ",
        correctAnswer = "congci",
        keyboardKeys = listOf("c", "o", "n", "g", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "从此"
    ),

    Exercise(
        id = "u68_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendengarkan siaran",
        sentenceWithBlank = "收听 (________)",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        correctAnswer = "shouting",
        keyboardKeys = listOf("s", "h", "o", "u", "t", "i", "n", "g", "a", "e", "l", "m"),
        audioToSpeak = "收听"
    ),

    Exercise(
        id = "u68_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从此 他 很 努力。",
        targetPinyin = "Cóngcǐ tā hěn nǔlì.",
        targetTranslation = "Sejak saat itu dia sangat giat.",
        correctAnswer = "Sejak saat itu dia sangat giat.",
        audioToSpeak = "从此他很努力。",
        options = listOf(
            "Sejak saat itu dia sangat giat.",
            "Tolong periksa isi kontrak dengan teliti.",
            "Buku ini dibagi menjadi tiga bagian.",
            "Waktunya sudah ditetapkan."
        )
    ),

    Exercise(
        id = "u68_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 每天 收听 广播。",
        targetPinyin = "Wǒ měitiān shōutīng guǎngbō.",
        targetTranslation = "Saya mendengarkan siaran radio setiap hari.",
        correctAnswer = "Saya mendengarkan siaran radio setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "我每天收听广播。",
        options = listOf(
            "Saya mendengarkan siaran radio setiap hari.",
            "Kamu bisa langsung ke kantor menemuinya.",
            "Sejak saat itu dia sangat giat.",
            "Selamat mendengarkan acara hari ini."
        )
    ),

    Exercise(
        id = "u68_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak saat itu dia sangat giat.",
        targetHanzi = "从此 他 很 努力。",
        targetPinyin = "Cóngcǐ tā hěn nǔlì.",
        wordChips = listOf("很:hěn", "努力。:nǔlì.", "从此:Cóngcǐ", "他:tā"),
        correctAnswer = "从此,他,很,努力。",
        illustrationRes = 0,
        audioToSpeak = "从此他很努力。"
    ),

    Exercise(
        id = "u68_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mendengarkan siaran radio setiap hari.",
        targetHanzi = "我 每天 收听 广播。",
        targetPinyin = "Wǒ měitiān shōutīng guǎngbō.",
        wordChips = listOf("我:Wǒ", "收听:shōutīng", "广播。:guǎngbō.", "每天:měitiān"),
        correctAnswer = "我,每天,收听,广播。",
        audioToSpeak = "我每天收听广播。"
    )
)

val bab68Stage7Part2Exercises = listOf(
    Exercise(
        id = "u68_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        targetTranslation = "Mendengarkan siaran",
        correctAnswer = "Mendengarkan siaran",
        audioToSpeak = "收听",
        pictureOptions = listOf(
            PictureOption("u68_s7_p2_opt1_1", "Mendengarkan siaran", "", R.drawable.art_body_ear, true),
            PictureOption("u68_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u68_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从此",
        targetPinyin = "cóngcǐ",
        targetTranslation = "Sejak saat itu",
        correctAnswer = "Sejak saat itu",
        audioToSpeak = "从此",
        pictureOptions = listOf(
            PictureOption("u68_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s7_p2_q2_pc1_opt1", "Sejak saat itu", "", R.drawable.art_edu_study, true),
            PictureOption("u68_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u68_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s7_p2_m2_1", "从此", "cóngcǐ", "Sejak saat itu"),
            MatchPairItem("u68_s7_p2_m2_2", "收听", "shōutīng", "Mendengarkan siaran")
        )
    ),

    Exercise(
        id = "u68_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendengarkan siaran",
        sentenceWithBlank = "收听 (________)",
        targetHanzi = "收听",
        targetPinyin = "shōutīng",
        correctAnswer = "shouting",
        keyboardKeys = listOf("s", "h", "o", "u", "t", "i", "n", "g", "a", "e", "l", "m"),
        audioToSpeak = "收听"
    ),

    Exercise(
        id = "u68_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 大家 收听 今天 的 节目。",
        targetPinyin = "Huānyíng dàjiā shōutīng jīntiān de jiémù.",
        targetTranslation = "Selamat mendengarkan acara hari ini.",
        correctAnswer = "Selamat mendengarkan acara hari ini.",
        audioToSpeak = "欢迎大家收听今天的节目。",
        options = listOf(
            "Selamat mendengarkan acara hari ini.",
            "Buku ini dibagi menjadi tiga bagian.",
            "Waktunya sudah ditetapkan.",
            "Kami sudah memesan tiket pesawat untuk besok."
        )
    ),

    Exercise(
        id = "u68_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从此 以后， 我们 成了 好 朋友。",
        targetPinyin = "Cóngcǐ yǐhòu, wǒmen chéngle hǎo péngyou.",
        targetTranslation = "Sejak saat itu, kami menjadi teman baik.",
        correctAnswer = "Sejak saat itu, kami menjadi teman baik.",
        illustrationRes = 0,
        audioToSpeak = "从此以后，我们成了好朋友。",
        options = listOf(
            "Sejak saat itu, kami menjadi teman baik.",
            "Sejak saat itu dia sangat giat.",
            "Saya mendengarkan siaran radio setiap hari.",
            "Selamat mendengarkan acara hari ini."
        )
    ),

    Exercise(
        id = "u68_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat mendengarkan acara hari ini.",
        targetHanzi = "欢迎 大家 收听 今天 的 节目。",
        targetPinyin = "Huānyíng dàjiā shōutīng jīntiān de jiémù.",
        wordChips = listOf("节目。:jiémù.", "今天:jīntiān", "欢迎:Huānyíng", "大家:dàjiā", "的:de", "收听:shōutīng"),
        correctAnswer = "欢迎,大家,收听,今天,的,节目。",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家收听今天的节目。"
    ),

    Exercise(
        id = "u68_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak saat itu, kami menjadi teman baik.",
        targetHanzi = "从此 以后， 我们 成了 好 朋友。",
        targetPinyin = "Cóngcǐ yǐhòu, wǒmen chéngle hǎo péngyou.",
        wordChips = listOf("成了:chéngle", "从此:Cóngcǐ", "我们:wǒmen", "以后，:yǐhòu,", "好:hǎo", "朋友。:péngyou."),
        correctAnswer = "从此,以后，,我们,成了,好,朋友。",
        audioToSpeak = "从此以后，我们成了好朋友。"
    )
)
