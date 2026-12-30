package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage3Part1Exercises = listOf(
    Exercise(
        id = "u181_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天或许会下雨。",
        targetPinyin = "Míngtiān huòxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("或许:huòxǔ", "会:huì", "明天:Míngtiān", "下雨。:xiàyǔ."),
        correctAnswer = "明天,或许,会,下雨。",
        audioToSpeak = "明天或许会下雨。"
    ),
    Exercise(
        id = "u181_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你有什么疑问？",
        targetPinyin = "Nǐ yǒu shénme yíwèn?",
        targetTranslation = "Kamu punya pertanyaan apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("疑问？:yíwèn?", "有:yǒu", "你:Nǐ", "什么:shénme"),
        correctAnswer = "你,有,什么,疑问？",
        audioToSpeak = "你有什么疑问？"
    ),
    Exercise(
        id = "u181_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天或许会下雨。",
        targetPinyin = "Míngtiān huòxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        sentenceWithBlank = "____ 或许 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "下雨。:xiàyǔ.", "或许:huòxǔ", "会:huì"),
        correctAnswer = "明天,下雨。",
        audioToSpeak = "明天或许会下雨。"
    ),
    Exercise(
        id = "u181_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你有什么疑问？",
        targetPinyin = "Nǐ yǒu shénme yíwèn?",
        targetTranslation = "Kamu punya pertanyaan apa?",
        sentenceWithBlank = "____ 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "疑问？:yíwèn?", "有:yǒu", "什么:shénme"),
        correctAnswer = "你,疑问？",
        audioToSpeak = "你有什么疑问？"
    ),
    Exercise(
        id = "u181_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或许",
        targetPinyin = "huòxǔ",
        targetTranslation = "mungkin, barangkali",
        correctAnswer = "mungkin, barangkali",
        audioToSpeak = "或许",
        pictureOptions = listOf(
            PictureOption("u181_s3_p1_opt1_1", "mungkin, barangkali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u181_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        targetTranslation = "mungkin saja, siapa tahu",
        correctAnswer = "mungkin saja, siapa tahu",
        audioToSpeak = "说不定",
        pictureOptions = listOf(
            PictureOption("u181_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s3_p1_opt2_1", "mungkin saja, siapa tahu", "", R.drawable.art_body_mouth, true),
            PictureOption("u181_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疑问",
        targetPinyin = "yíwèn",
        targetTranslation = "keraguan, pertanyaan",
        correctAnswer = "keraguan, pertanyaan",
        audioToSpeak = "疑问",
        pictureOptions = listOf(
            PictureOption("u181_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s3_p1_q3_pc1_opt1", "keraguan, pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u181_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u181_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s3_p1_m3_1", "或许", "huòxǔ", "mungkin, barangkali"),
            MatchPairItem("u181_s3_p1_m3_2", "说不定", "shuōbudìng", "mungkin saja, siapa tahu"),
            MatchPairItem("u181_s3_p1_m3_3", "疑问", "yíwèn", "keraguan, pertanyaan")
        )
    ),

    Exercise(
        id = "u181_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin, barangkali",
        sentenceWithBlank = "或许 (________)",
        targetHanzi = "或许",
        targetPinyin = "huòxǔ",
        correctAnswer = "huoxu",
        keyboardKeys = listOf("h", "u", "o", "x", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "或许"
    ),

    Exercise(
        id = "u181_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin saja, siapa tahu",
        sentenceWithBlank = "说不定 (________)",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        correctAnswer = "shuobuding",
        keyboardKeys = listOf("s", "h", "u", "o", "b", "d", "i", "n", "g", "a", "e", "t"),
        audioToSpeak = "说不定"
    ),

    Exercise(
        id = "u181_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 或许 会 下雨。",
        targetPinyin = "Míngtiān huòxǔ huì xiàyǔ.",
        targetTranslation = "Besok mungkin akan turun hujan.",
        correctAnswer = "Besok mungkin akan turun hujan.",
        audioToSpeak = "明天或许会下雨。",
        options = listOf(
            "Besok mungkin akan turun hujan.",
            "Masakan restoran ini memang enak.",
            "Kamu punya pertanyaan apa?",
            "Siapa tahu ia sudah pulang ke rumah."
        )
    ),

    Exercise(
        id = "u181_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 有 什么 疑问？",
        targetPinyin = "Nǐ yǒu shénme yíwèn?",
        targetTranslation = "Kamu punya pertanyaan apa?",
        correctAnswer = "Kamu punya pertanyaan apa?",
        illustrationRes = 0,
        audioToSpeak = "你有什么疑问？",
        options = listOf(
            "Kamu punya pertanyaan apa?",
            "Cuaca sangat sulit diprediksi.",
            "Kami diperkirakan tiba pukul lima.",
            "Dari sini terlihat jelas bahwa ia sangat giat."
        )
    ),

    Exercise(
        id = "u181_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok mungkin akan turun hujan.",
        targetHanzi = "明天 或许 会 下雨。",
        targetPinyin = "Míngtiān huòxǔ huì xiàyǔ.",
        wordChips = listOf("或许:huòxǔ", "会:huì", "明天:Míngtiān", "下雨。:xiàyǔ."),
        correctAnswer = "明天,或许,会,下雨。",
        illustrationRes = 0,
        audioToSpeak = "明天或许会下雨。"
    ),

    Exercise(
        id = "u181_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu punya pertanyaan apa?",
        targetHanzi = "你 有 什么 疑问？",
        targetPinyin = "Nǐ yǒu shénme yíwèn?",
        wordChips = listOf("疑问？:yíwèn?", "有:yǒu", "你:Nǐ", "什么:shénme"),
        correctAnswer = "你,有,什么,疑问？",
        audioToSpeak = "你有什么疑问？"
    )
)

val bab181Stage3Part2Exercises = listOf(
    Exercise(
        id = "u181_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        targetTranslation = "mungkin saja, siapa tahu",
        correctAnswer = "mungkin saja, siapa tahu",
        audioToSpeak = "说不定",
        pictureOptions = listOf(
            PictureOption("u181_s3_p2_opt1_1", "mungkin saja, siapa tahu", "", R.drawable.art_body_mouth, true),
            PictureOption("u181_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u181_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疑问",
        targetPinyin = "yíwèn",
        targetTranslation = "keraguan, pertanyaan",
        correctAnswer = "keraguan, pertanyaan",
        audioToSpeak = "疑问",
        pictureOptions = listOf(
            PictureOption("u181_s3_p2_opt2_1", "keraguan, pertanyaan", "", R.drawable.art_log_question, true),
            PictureOption("u181_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u181_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或许",
        targetPinyin = "huòxǔ",
        targetTranslation = "mungkin, barangkali",
        correctAnswer = "mungkin, barangkali",
        audioToSpeak = "或许",
        pictureOptions = listOf(
            PictureOption("u181_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s3_p2_q3_pc1_opt2", "mungkin, barangkali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u181_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u181_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s3_p2_m3_1", "或许", "huòxǔ", "mungkin, barangkali"),
            MatchPairItem("u181_s3_p2_m3_2", "说不定", "shuōbudìng", "mungkin saja, siapa tahu"),
            MatchPairItem("u181_s3_p2_m3_3", "疑问", "yíwèn", "keraguan, pertanyaan")
        )
    ),

    Exercise(
        id = "u181_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin saja, siapa tahu",
        sentenceWithBlank = "说不定 (________)",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        correctAnswer = "shuobuding",
        keyboardKeys = listOf("s", "h", "u", "o", "b", "d", "i", "n", "g", "a", "e", "t"),
        audioToSpeak = "说不定"
    ),

    Exercise(
        id = "u181_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keraguan, pertanyaan",
        sentenceWithBlank = "疑问 (________)",
        targetHanzi = "疑问",
        targetPinyin = "yíwèn",
        correctAnswer = "yiwen",
        keyboardKeys = listOf("y", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "疑问"
    ),

    Exercise(
        id = "u181_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说不定 已经 回 家 了。",
        targetPinyin = "Tā shuōbudìng yǐjīng huí jiā le.",
        targetTranslation = "Siapa tahu ia sudah pulang ke rumah.",
        correctAnswer = "Siapa tahu ia sudah pulang ke rumah.",
        audioToSpeak = "他说不定已经回家了。",
        options = listOf(
            "Siapa tahu ia sudah pulang ke rumah.",
            "Besok mungkin akan turun hujan.",
            "Kamu punya pertanyaan apa?",
            "Saya masih memiliki keraguan tentang hal ini."
        )
    ),

    Exercise(
        id = "u181_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 对 这 事 还有 疑问。",
        targetPinyin = "Wǒ duì zhè shì háiyǒu yíwèn.",
        targetTranslation = "Saya masih memiliki keraguan tentang hal ini.",
        correctAnswer = "Saya masih memiliki keraguan tentang hal ini.",
        illustrationRes = 0,
        audioToSpeak = "我对这事还有疑问。",
        options = listOf(
            "Saya masih memiliki keraguan tentang hal ini.",
            "Kami diperkirakan tiba pukul lima.",
            "Dari sini terlihat jelas bahwa ia sangat giat.",
            "Rapat ini diperkirakan berlangsung dua jam."
        )
    ),

    Exercise(
        id = "u181_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa tahu ia sudah pulang ke rumah.",
        targetHanzi = "他 说不定 已经 回 家 了。",
        targetPinyin = "Tā shuōbudìng yǐjīng huí jiā le.",
        wordChips = listOf("已经:yǐjīng", "回:huí", "他:Tā", "家:jiā", "了。:le.", "说不定:shuōbudìng"),
        correctAnswer = "他,说不定,已经,回,家,了。",
        illustrationRes = 0,
        audioToSpeak = "他说不定已经回家了。"
    ),

    Exercise(
        id = "u181_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya masih memiliki keraguan tentang hal ini.",
        targetHanzi = "我 对 这 事 还有 疑问。",
        targetPinyin = "Wǒ duì zhè shì háiyǒu yíwèn.",
        wordChips = listOf("疑问。:yíwèn.", "对:duì", "这:zhè", "我:Wǒ", "还有:háiyǒu", "事:shì"),
        correctAnswer = "我,对,这,事,还有,疑问。",
        audioToSpeak = "我对这事还有疑问。"
    )
)
