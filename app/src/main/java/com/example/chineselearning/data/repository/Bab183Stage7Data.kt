package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage7Part1Exercises = listOf(
    Exercise(
        id = "u183_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很完整。",
        targetPinyin = "Zhè gè gùshi hěn wánzhěng.",
        targetTranslation = "Cerita ini sangat lengkap.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("故事:gùshi", "完整。:wánzhěng.", "很:hěn", "这:Zhè", "个:gè"),
        correctAnswer = "这,个,故事,很,完整。",
        audioToSpeak = "这个故事很完整。"
    ),
    Exercise(
        id = "u183_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个价格很合理。",
        targetPinyin = "Zhè gè jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "个:gè", "合理。:hélǐ.", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这,个,价格,很,合理。",
        audioToSpeak = "这个价格很合理。"
    ),
    Exercise(
        id = "u183_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很完整。",
        targetPinyin = "Zhè gè gùshi hěn wánzhěng.",
        targetTranslation = "Cerita ini sangat lengkap.",
        sentenceWithBlank = "____ 个 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "完整。:wánzhěng.", "故事:gùshi", "很:hěn"),
        correctAnswer = "这,完整。",
        audioToSpeak = "这个故事很完整。"
    ),
    Exercise(
        id = "u183_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个价格很合理。",
        targetPinyin = "Zhè gè jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        sentenceWithBlank = "____ 个 价格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "合理。:hélǐ.", "个:gè", "价格:jiàgé"),
        correctAnswer = "这,合理。",
        audioToSpeak = "这个价格很合理。"
    ),
    Exercise(
        id = "u183_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完整",
        targetPinyin = "wánzhěng",
        targetTranslation = "lengkap, utuh",
        correctAnswer = "lengkap, utuh",
        audioToSpeak = "完整",
        pictureOptions = listOf(
            PictureOption("u183_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u183_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s7_p1_opt1_1", "lengkap, utuh", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u183_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u183_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        targetTranslation = "masuk akal, wajar",
        correctAnswer = "masuk akal, wajar",
        audioToSpeak = "合理",
        pictureOptions = listOf(
            PictureOption("u183_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s7_p1_opt2_1", "masuk akal, wajar", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u183_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s7_p1_m3_1", "完整", "wánzhěng", "lengkap, utuh"),
            MatchPairItem("u183_s7_p1_m3_2", "合理", "hélǐ", "masuk akal, wajar")
        )
    ),

    Exercise(
        id = "u183_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lengkap, utuh",
        sentenceWithBlank = "完整 (________)",
        targetHanzi = "完整",
        targetPinyin = "wánzhěng",
        correctAnswer = "wanzheng",
        keyboardKeys = listOf("w", "a", "n", "z", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "完整"
    ),

    Exercise(
        id = "u183_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk akal, wajar",
        sentenceWithBlank = "合理 (________)",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        correctAnswer = "heli",
        keyboardKeys = listOf("h", "e", "l", "i", "a", "o", "u", "n", "g", "s", "t", "m"),
        audioToSpeak = "合理"
    ),

    Exercise(
        id = "u183_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 故事 很 完整。",
        targetPinyin = "Zhè gè gùshi hěn wánzhěng.",
        targetTranslation = "Cerita ini sangat lengkap.",
        correctAnswer = "Cerita ini sangat lengkap.",
        audioToSpeak = "这个故事很完整。",
        options = listOf(
            "Cerita ini sangat lengkap.",
            "Kita harus membagi waktu belajar secara wajar.",
            "Silakan pasang sabuk pengaman dengan baik.",
            "Waktunya perlu disesuaikan sebentar."
        )
    ),

    Exercise(
        id = "u183_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 价格 很 合理。",
        targetPinyin = "Zhè gè jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        correctAnswer = "Harga ini sangat masuk akal.",
        illustrationRes = 0,
        audioToSpeak = "这个价格很合理。",
        options = listOf(
            "Harga ini sangat masuk akal.",
            "Guru suka banyak berinteraksi dengan siswa.",
            "Cerita ini sangat lengkap.",
            "Silakan menjawab dengan kalimat yang lengkap."
        )
    ),

    Exercise(
        id = "u183_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cerita ini sangat lengkap.",
        targetHanzi = "这 个 故事 很 完整。",
        targetPinyin = "Zhè gè gùshi hěn wánzhěng.",
        wordChips = listOf("故事:gùshi", "完整。:wánzhěng.", "很:hěn", "这:Zhè", "个:gè"),
        correctAnswer = "这,个,故事,很,完整。",
        illustrationRes = 0,
        audioToSpeak = "这个故事很完整。"
    ),

    Exercise(
        id = "u183_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga ini sangat masuk akal.",
        targetHanzi = "这 个 价格 很 合理。",
        targetPinyin = "Zhè gè jiàgé hěn hélǐ.",
        wordChips = listOf("这:Zhè", "个:gè", "合理。:hélǐ.", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这,个,价格,很,合理。",
        audioToSpeak = "这个价格很合理。"
    )
)

val bab183Stage7Part2Exercises = listOf(
    Exercise(
        id = "u183_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        targetTranslation = "masuk akal, wajar",
        correctAnswer = "masuk akal, wajar",
        audioToSpeak = "合理",
        pictureOptions = listOf(
            PictureOption("u183_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u183_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s7_p2_opt1_1", "masuk akal, wajar", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u183_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完整",
        targetPinyin = "wánzhěng",
        targetTranslation = "lengkap, utuh",
        correctAnswer = "lengkap, utuh",
        audioToSpeak = "完整",
        pictureOptions = listOf(
            PictureOption("u183_s7_p2_q2_pc1_opt2", "lengkap, utuh", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u183_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s7_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u183_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s7_p2_m2_1", "完整", "wánzhěng", "lengkap, utuh"),
            MatchPairItem("u183_s7_p2_m2_2", "合理", "hélǐ", "masuk akal, wajar")
        )
    ),

    Exercise(
        id = "u183_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk akal, wajar",
        sentenceWithBlank = "合理 (________)",
        targetHanzi = "合理",
        targetPinyin = "hélǐ",
        correctAnswer = "heli",
        keyboardKeys = listOf("h", "e", "l", "i", "a", "o", "u", "n", "g", "s", "t", "m"),
        audioToSpeak = "合理"
    ),

    Exercise(
        id = "u183_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 用 完整 的 句子 回答。",
        targetPinyin = "Qǐng yòng wánzhěng de jùzi huídá.",
        targetTranslation = "Silakan menjawab dengan kalimat yang lengkap.",
        correctAnswer = "Silakan menjawab dengan kalimat yang lengkap.",
        audioToSpeak = "请用完整的句子回答。",
        options = listOf(
            "Silakan menjawab dengan kalimat yang lengkap.",
            "Silakan pasang sabuk pengaman dengan baik.",
            "Waktunya perlu disesuaikan sebentar.",
            "Tolong kecilkan suaranya sedikit."
        )
    ),

    Exercise(
        id = "u183_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 建议 非常 合理。",
        targetPinyin = "Nǐ de jiànyì fēicháng hélǐ.",
        targetTranslation = "Saranmu sangat masuk akal.",
        correctAnswer = "Saranmu sangat masuk akal.",
        illustrationRes = 0,
        audioToSpeak = "你的建议非常合理。",
        options = listOf(
            "Saranmu sangat masuk akal.",
            "Cerita ini sangat lengkap.",
            "Harga ini sangat masuk akal.",
            "Silakan menjawab dengan kalimat yang lengkap."
        )
    ),

    Exercise(
        id = "u183_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan menjawab dengan kalimat yang lengkap.",
        targetHanzi = "请 用 完整 的 句子 回答。",
        targetPinyin = "Qǐng yòng wánzhěng de jùzi huídá.",
        wordChips = listOf("请:Qǐng", "用:yòng", "完整:wánzhěng", "回答。:huídá.", "句子:jùzi", "的:de"),
        correctAnswer = "请,用,完整,的,句子,回答。",
        illustrationRes = 0,
        audioToSpeak = "请用完整的句子回答。"
    ),

    Exercise(
        id = "u183_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saranmu sangat masuk akal.",
        targetHanzi = "你 的 建议 非常 合理。",
        targetPinyin = "Nǐ de jiànyì fēicháng hélǐ.",
        wordChips = listOf("的:de", "建议:jiànyì", "你:Nǐ", "合理。:hélǐ.", "非常:fēicháng"),
        correctAnswer = "你,的,建议,非常,合理。",
        audioToSpeak = "你的建议非常合理。"
    )
)
