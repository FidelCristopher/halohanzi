package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage3Part1Exercises = listOf(
    Exercise(
        id = "u90_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的风景真美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("风景:fēngjǐng", "的:de", "美！:měi!", "这里:Zhèlǐ", "真:zhēn"),
        correctAnswer = "这里,的,风景,真,美！",
        audioToSpeak = "这里的风景真美！"
    ),
    Exercise(
        id = "u90_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是美丽的女孩。",
        targetPinyin = "Tā shì měilì de nǚhái.",
        targetTranslation = "Dia adalah gadis yang cantik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("她:Tā", "的:de", "是:shì", "美丽:měilì", "女孩。:nǚhái."),
        correctAnswer = "她,是,美丽,的,女孩。",
        audioToSpeak = "她是美丽的女孩。"
    ),
    Exercise(
        id = "u90_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的风景真美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        sentenceWithBlank = "____ 的 风景 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "美！:měi!", "风景:fēngjǐng", "的:de"),
        correctAnswer = "这里,美！",
        audioToSpeak = "这里的风景真美！"
    ),
    Exercise(
        id = "u90_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是美丽的女孩。",
        targetPinyin = "Tā shì měilì de nǚhái.",
        targetTranslation = "Dia adalah gadis yang cantik.",
        sentenceWithBlank = "____ 是 美丽 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "女孩。:nǚhái.", "的:de", "是:shì"),
        correctAnswer = "她,女孩。",
        audioToSpeak = "她是美丽的女孩。"
    ),
    Exercise(
        id = "u90_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美",
        targetPinyin = "měi",
        targetTranslation = "Cantik / indah",
        correctAnswer = "Cantik / indah",
        audioToSpeak = "美",
        pictureOptions = listOf(
            PictureOption("u90_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u90_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u90_s3_p1_opt1_1", "Cantik / indah", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u90_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        targetTranslation = "Cantik / jelita",
        correctAnswer = "Cantik / jelita",
        audioToSpeak = "美丽",
        pictureOptions = listOf(
            PictureOption("u90_s3_p1_opt2_1", "Cantik / jelita", "", R.drawable.art_hobby_painting, true),
            PictureOption("u90_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u90_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u90_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美好",
        targetPinyin = "měihǎo",
        targetTranslation = "Indah / luar biasa",
        correctAnswer = "Indah / luar biasa",
        audioToSpeak = "美好",
        pictureOptions = listOf(
            PictureOption("u90_s3_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s3_p1_q3_pc1_opt1", "Indah / luar biasa", "", R.drawable.art_hobby_painting, true),
            PictureOption("u90_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u90_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p1_m3_1", "美", "měi", "Cantik / indah"),
            MatchPairItem("u90_s3_p1_m3_2", "美丽", "měilì", "Cantik / jelita"),
            MatchPairItem("u90_s3_p1_m3_3", "美好", "měihǎo", "Indah / luar biasa")
        )
    ),

    Exercise(
        id = "u90_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cantik / indah",
        sentenceWithBlank = "美 (________)",
        targetHanzi = "美",
        targetPinyin = "měi",
        correctAnswer = "mei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "美"
    ),

    Exercise(
        id = "u90_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cantik / jelita",
        sentenceWithBlank = "美丽 (________)",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "美丽"
    ),

    Exercise(
        id = "u90_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 风景 真 美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        correctAnswer = "Pemandangan di sini sungguh indah!",
        audioToSpeak = "这里的风景真美！",
        options = listOf(
            "Pemandangan di sini sungguh indah!",
            "Saya lupa memakai kacamata saat keluar rumah.",
            "Dia adalah gadis yang cantik.",
            "Semoga harimu indah."
        )
    ),

    Exercise(
        id = "u90_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 美丽 的 女孩。",
        targetPinyin = "Tā shì měilì de nǚhái.",
        targetTranslation = "Dia adalah gadis yang cantik.",
        correctAnswer = "Dia adalah gadis yang cantik.",
        illustrationRes = 0,
        audioToSpeak = "她是美丽的女孩。",
        options = listOf(
            "Dia adalah gadis yang cantik.",
            "Kamu hari ini sungguh tampan!",
            "Saya akhir pekan pergi potong rambut.",
            "Saya suka model baju ini."
        )
    ),

    Exercise(
        id = "u90_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di sini sungguh indah!",
        targetHanzi = "这里 的 风景 真 美！",
        targetPinyin = "Zhèlǐ de fēngjǐng zhēn měi!",
        wordChips = listOf("风景:fēngjǐng", "的:de", "美！:měi!", "这里:Zhèlǐ", "真:zhēn"),
        correctAnswer = "这里,的,风景,真,美！",
        illustrationRes = 0,
        audioToSpeak = "这里的风景真美！"
    ),

    Exercise(
        id = "u90_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah gadis yang cantik.",
        targetHanzi = "她 是 美丽 的 女孩。",
        targetPinyin = "Tā shì měilì de nǚhái.",
        wordChips = listOf("她:Tā", "的:de", "是:shì", "美丽:měilì", "女孩。:nǚhái."),
        correctAnswer = "她,是,美丽,的,女孩。",
        audioToSpeak = "她是美丽的女孩。"
    )
)

val bab90Stage3Part2Exercises = listOf(
    Exercise(
        id = "u90_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        targetTranslation = "Cantik / jelita",
        correctAnswer = "Cantik / jelita",
        audioToSpeak = "美丽",
        pictureOptions = listOf(
            PictureOption("u90_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u90_s3_p2_opt1_1", "Cantik / jelita", "", R.drawable.art_hobby_painting, true),
            PictureOption("u90_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u90_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u90_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美好",
        targetPinyin = "měihǎo",
        targetTranslation = "Indah / luar biasa",
        correctAnswer = "Indah / luar biasa",
        audioToSpeak = "美好",
        pictureOptions = listOf(
            PictureOption("u90_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s3_p2_opt2_1", "Indah / luar biasa", "", R.drawable.art_hobby_painting, true),
            PictureOption("u90_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u90_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u90_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美",
        targetPinyin = "měi",
        targetTranslation = "Cantik / indah",
        correctAnswer = "Cantik / indah",
        audioToSpeak = "美",
        pictureOptions = listOf(
            PictureOption("u90_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u90_s3_p2_q3_pc1_opt1", "Cantik / indah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u90_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u90_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u90_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s3_p2_m3_1", "美", "měi", "Cantik / indah"),
            MatchPairItem("u90_s3_p2_m3_2", "美丽", "měilì", "Cantik / jelita"),
            MatchPairItem("u90_s3_p2_m3_3", "美好", "měihǎo", "Indah / luar biasa")
        )
    ),

    Exercise(
        id = "u90_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cantik / jelita",
        sentenceWithBlank = "美丽 (________)",
        targetHanzi = "美丽",
        targetPinyin = "měilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "美丽"
    ),

    Exercise(
        id = "u90_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Indah / luar biasa",
        sentenceWithBlank = "美好 (________)",
        targetHanzi = "美好",
        targetPinyin = "měihǎo",
        correctAnswer = "meihao",
        keyboardKeys = listOf("m", "e", "i", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "美好"
    ),

    Exercise(
        id = "u90_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 有 美好 的 一天。",
        targetPinyin = "Zhù nǐ yǒu měihǎo de yìtiān.",
        targetTranslation = "Semoga harimu indah.",
        correctAnswer = "Semoga harimu indah.",
        audioToSpeak = "祝你有美好的一天。",
        options = listOf(
            "Semoga harimu indah.",
            "Pemandangan di sini sungguh indah!",
            "Dia adalah gadis yang cantik.",
            "Langit senja hari ini sangat cantik."
        )
    ),

    Exercise(
        id = "u90_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 晚霞 非常 美丽。",
        targetPinyin = "Jīntiān de wǎnxiá fēicháng měilì.",
        targetTranslation = "Langit senja hari ini sangat cantik.",
        correctAnswer = "Langit senja hari ini sangat cantik.",
        illustrationRes = 0,
        audioToSpeak = "今天的晚霞非常美丽。",
        options = listOf(
            "Langit senja hari ini sangat cantik.",
            "Saya akhir pekan pergi potong rambut.",
            "Saya suka model baju ini.",
            "Adik setelah potong rambut terlihat sangat tampan."
        )
    ),

    Exercise(
        id = "u90_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga harimu indah.",
        targetHanzi = "祝 你 有 美好 的 一天。",
        targetPinyin = "Zhù nǐ yǒu měihǎo de yìtiān.",
        wordChips = listOf("的:de", "美好:měihǎo", "你:nǐ", "祝:Zhù", "有:yǒu", "一天。:yìtiān."),
        correctAnswer = "祝,你,有,美好,的,一天。",
        illustrationRes = 0,
        audioToSpeak = "祝你有美好的一天。"
    ),

    Exercise(
        id = "u90_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Langit senja hari ini sangat cantik.",
        targetHanzi = "今天 的 晚霞 非常 美丽。",
        targetPinyin = "Jīntiān de wǎnxiá fēicháng měilì.",
        wordChips = listOf("今天:Jīntiān", "非常:fēicháng", "晚霞:wǎnxiá", "美丽。:měilì.", "的:de"),
        correctAnswer = "今天,的,晚霞,非常,美丽。",
        audioToSpeak = "今天的晚霞非常美丽。"
    )
)
