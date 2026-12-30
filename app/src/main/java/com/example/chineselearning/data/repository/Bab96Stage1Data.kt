package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage1Part1Exercises = listOf(
    Exercise(
        id = "u96_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他学法律。",
        targetPinyin = "Tā xué fǎlǜ.",
        targetTranslation = "Dia belajar ilmu hukum.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学:xué", "他:Tā", "法律。:fǎlǜ."),
        correctAnswer = "他,学,法律。",
        audioToSpeak = "他学法律。"
    ),
    Exercise(
        id = "u96_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个很正式。",
        targetPinyin = "Zhège hěn zhèngshì.",
        targetTranslation = "Ini sangat resmi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "正式。:zhèngshì.", "这个:Zhège"),
        correctAnswer = "这个,很,正式。",
        audioToSpeak = "这个很正式。"
    ),
    Exercise(
        id = "u96_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他学法律。",
        targetPinyin = "Tā xué fǎlǜ.",
        targetTranslation = "Dia belajar ilmu hukum.",
        sentenceWithBlank = "____ 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "法律。:fǎlǜ.", "学:xué", "很:hěn"),
        correctAnswer = "他,法律。",
        audioToSpeak = "他学法律。"
    ),
    Exercise(
        id = "u96_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个很正式。",
        targetPinyin = "Zhège hěn zhèngshì.",
        targetTranslation = "Ini sangat resmi.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "正式。:zhèngshì.", "很:hěn", "学:xué"),
        correctAnswer = "这个,正式。",
        audioToSpeak = "这个很正式。"
    ),
    Exercise(
        id = "u96_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法",
        targetPinyin = "fǎ",
        targetTranslation = "Hukum / undang-undang",
        correctAnswer = "Hukum / undang-undang",
        audioToSpeak = "法",
        pictureOptions = listOf(
            PictureOption("u96_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s1_p1_opt1_1", "Hukum / undang-undang", "", R.drawable.art_rel_couple, true),
            PictureOption("u96_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u96_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        targetTranslation = "Hukum / peraturan",
        correctAnswer = "Hukum / peraturan",
        audioToSpeak = "法律",
        pictureOptions = listOf(
            PictureOption("u96_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s1_p1_opt2_1", "Hukum / peraturan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u96_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正式",
        targetPinyin = "zhèngshì",
        targetTranslation = "Resmi / formal",
        correctAnswer = "Resmi / formal",
        audioToSpeak = "正式",
        pictureOptions = listOf(
            PictureOption("u96_s1_p1_q3_pc1_opt2", "Resmi / formal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u96_s1_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u96_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p1_m3_1", "法", "fǎ", "Hukum / undang-undang"),
            MatchPairItem("u96_s1_p1_m3_2", "法律", "fǎlǜ", "Hukum / peraturan"),
            MatchPairItem("u96_s1_p1_m3_3", "正式", "zhèngshì", "Resmi / formal")
        )
    ),

    Exercise(
        id = "u96_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hukum / undang-undang",
        sentenceWithBlank = "法 (________)",
        targetHanzi = "法",
        targetPinyin = "fǎ",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "法"
    ),

    Exercise(
        id = "u96_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hukum / peraturan",
        sentenceWithBlank = "法律 (________)",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        correctAnswer = "falu",
        keyboardKeys = listOf("f", "a", "l", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "法律"
    ),

    Exercise(
        id = "u96_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 学 法律。",
        targetPinyin = "Tā xué fǎlǜ.",
        targetTranslation = "Dia belajar ilmu hukum.",
        correctAnswer = "Dia belajar ilmu hukum.",
        audioToSpeak = "他学法律。",
        options = listOf(
            "Dia belajar ilmu hukum.",
            "Di sini dilarang parkir.",
            "Polisi lalu lintas ada di pinggir jalan.",
            "Ibu tidak mengizinkanku pulang larut."
        )
    ),

    Exercise(
        id = "u96_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 很 正式。",
        targetPinyin = "Zhège hěn zhèngshì.",
        targetTranslation = "Ini sangat resmi.",
        correctAnswer = "Ini sangat resmi.",
        illustrationRes = 0,
        audioToSpeak = "这个很正式。",
        options = listOf(
            "Ini sangat resmi.",
            "Ibu tidak mengizinkanku pulang larut.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Yang kamu katakan benar."
        )
    ),

    Exercise(
        id = "u96_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belajar ilmu hukum.",
        targetHanzi = "他 学 法律。",
        targetPinyin = "Tā xué fǎlǜ.",
        wordChips = listOf("学:xué", "他:Tā", "法律。:fǎlǜ."),
        correctAnswer = "他,学,法律。",
        illustrationRes = 0,
        audioToSpeak = "他学法律。"
    ),

    Exercise(
        id = "u96_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini sangat resmi.",
        targetHanzi = "这个 很 正式。",
        targetPinyin = "Zhège hěn zhèngshì.",
        wordChips = listOf("很:hěn", "正式。:zhèngshì.", "这个:Zhège"),
        correctAnswer = "这个,很,正式。",
        audioToSpeak = "这个很正式。"
    )
)

val bab96Stage1Part2Exercises = listOf(
    Exercise(
        id = "u96_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        targetTranslation = "Hukum / peraturan",
        correctAnswer = "Hukum / peraturan",
        audioToSpeak = "法律",
        pictureOptions = listOf(
            PictureOption("u96_s1_p2_opt1_1", "Hukum / peraturan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u96_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正式",
        targetPinyin = "zhèngshì",
        targetTranslation = "Resmi / formal",
        correctAnswer = "Resmi / formal",
        audioToSpeak = "正式",
        pictureOptions = listOf(
            PictureOption("u96_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u96_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u96_s1_p2_opt2_1", "Resmi / formal", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u96_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法",
        targetPinyin = "fǎ",
        targetTranslation = "Hukum / undang-undang",
        correctAnswer = "Hukum / undang-undang",
        audioToSpeak = "法",
        pictureOptions = listOf(
            PictureOption("u96_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s1_p2_q3_pc1_opt3", "Hukum / undang-undang", "", R.drawable.art_rel_couple, true),
            PictureOption("u96_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u96_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s1_p2_m3_1", "法", "fǎ", "Hukum / undang-undang"),
            MatchPairItem("u96_s1_p2_m3_2", "法律", "fǎlǜ", "Hukum / peraturan"),
            MatchPairItem("u96_s1_p2_m3_3", "正式", "zhèngshì", "Resmi / formal")
        )
    ),

    Exercise(
        id = "u96_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hukum / peraturan",
        sentenceWithBlank = "法律 (________)",
        targetHanzi = "法律",
        targetPinyin = "fǎlǜ",
        correctAnswer = "falu",
        keyboardKeys = listOf("f", "a", "l", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "法律"
    ),

    Exercise(
        id = "u96_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Resmi / formal",
        sentenceWithBlank = "正式 (________)",
        targetHanzi = "正式",
        targetPinyin = "zhèngshì",
        correctAnswer = "zhengshi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "s", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "正式"
    ),

    Exercise(
        id = "u96_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 都 要 懂 法。",
        targetPinyin = "Wǒmen dōu yào dǒng fǎ.",
        targetTranslation = "Kita semua harus memahami hukum.",
        correctAnswer = "Kita semua harus memahami hukum.",
        audioToSpeak = "我们都要懂法。",
        options = listOf(
            "Kita semua harus memahami hukum.",
            "Polisi lalu lintas ada di pinggir jalan.",
            "Ibu tidak mengizinkanku pulang larut.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan."
        )
    ),

    Exercise(
        id = "u96_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 他 穿 很 正式。",
        targetPinyin = "Jīntiān tā chuān hěn zhèngshì.",
        targetTranslation = "Hari ini dia berpakaian sangat formal.",
        correctAnswer = "Hari ini dia berpakaian sangat formal.",
        illustrationRes = 0,
        audioToSpeak = "今天他穿很正式。",
        options = listOf(
            "Hari ini dia berpakaian sangat formal.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Yang kamu katakan benar.",
            "Semuanya sangat normal."
        )
    ),

    Exercise(
        id = "u96_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita semua harus memahami hukum.",
        targetHanzi = "我们 都 要 懂 法。",
        targetPinyin = "Wǒmen dōu yào dǒng fǎ.",
        wordChips = listOf("我们:Wǒmen", "懂:dǒng", "要:yào", "法。:fǎ.", "都:dōu"),
        correctAnswer = "我们,都,要,懂,法。",
        illustrationRes = 0,
        audioToSpeak = "我们都要懂法。"
    ),

    Exercise(
        id = "u96_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini dia berpakaian sangat formal.",
        targetHanzi = "今天 他 穿 很 正式。",
        targetPinyin = "Jīntiān tā chuān hěn zhèngshì.",
        wordChips = listOf("正式。:zhèngshì.", "他:tā", "今天:Jīntiān", "很:hěn", "穿:chuān"),
        correctAnswer = "今天,他,穿,很,正式。",
        audioToSpeak = "今天他穿很正式。"
    )
)
