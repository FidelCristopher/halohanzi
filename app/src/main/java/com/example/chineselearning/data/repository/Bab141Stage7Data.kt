package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage7Part1Exercises = listOf(
    Exercise(
        id = "u141_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有很多用户。",
        targetPinyin = "Zhèlǐ yǒu hěnduō yònghù.",
        targetTranslation = "Di sini ada banyak pengguna.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("用户。:yònghù.", "这里:Zhèlǐ", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "这里,有,很多,用户。",
        audioToSpeak = "这里有很多用户。"
    ),
    Exercise(
        id = "u141_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你可以免费试用。",
        targetPinyin = "Nǐ kěyǐ miǎnfèi shìyòng.",
        targetTranslation = "Kamu bisa mencobanya secara gratis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("免费:miǎnfèi", "可以:kěyǐ", "你:Nǐ", "试用。:shìyòng."),
        correctAnswer = "你,可以,免费,试用。",
        audioToSpeak = "你可以免费试用。"
    ),
    Exercise(
        id = "u141_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有很多用户。",
        targetPinyin = "Zhèlǐ yǒu hěnduō yònghù.",
        targetTranslation = "Di sini ada banyak pengguna.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "用户。:yònghù.", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "这里,用户。",
        audioToSpeak = "这里有很多用户。"
    ),
    Exercise(
        id = "u141_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你可以免费试用。",
        targetPinyin = "Nǐ kěyǐ miǎnfèi shìyòng.",
        targetTranslation = "Kamu bisa mencobanya secara gratis.",
        sentenceWithBlank = "____ 可以 免费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "试用。:shìyòng.", "免费:miǎnfèi", "可以:kěyǐ"),
        correctAnswer = "你,试用。",
        audioToSpeak = "你可以免费试用。"
    ),
    Exercise(
        id = "u141_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用户",
        targetPinyin = "yònghù",
        targetTranslation = "pengguna",
        correctAnswer = "pengguna",
        audioToSpeak = "用户",
        pictureOptions = listOf(
            PictureOption("u141_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s7_p1_opt1_1", "pengguna", "", R.drawable.art_fam_home, true),
            PictureOption("u141_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u141_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        targetTranslation = "mencoba, uji coba",
        correctAnswer = "mencoba, uji coba",
        audioToSpeak = "试用",
        pictureOptions = listOf(
            PictureOption("u141_s7_p1_opt2_1", "mencoba, uji coba", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u141_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u141_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s7_p1_m3_1", "用户", "yònghù", "pengguna"),
            MatchPairItem("u141_s7_p1_m3_2", "试用", "shìyòng", "mencoba, uji coba")
        )
    ),

    Exercise(
        id = "u141_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengguna",
        sentenceWithBlank = "用户 (________)",
        targetHanzi = "用户",
        targetPinyin = "yònghù",
        correctAnswer = "yonghu",
        keyboardKeys = listOf("y", "o", "n", "g", "h", "u", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "用户"
    ),

    Exercise(
        id = "u141_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba, uji coba",
        sentenceWithBlank = "试用 (________)",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "试用"
    ),

    Exercise(
        id = "u141_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 很多 用户。",
        targetPinyin = "Zhèlǐ yǒu hěnduō yònghù.",
        targetTranslation = "Di sini ada banyak pengguna.",
        correctAnswer = "Di sini ada banyak pengguna.",
        audioToSpeak = "这里有很多用户。",
        options = listOf(
            "Di sini ada banyak pengguna.",
            "Air matang di dalam gelas masih sangat panas.",
            "Pertandingan dibuka besok.",
            "Upacara pembukaannya sangat meriah."
        )
    ),

    Exercise(
        id = "u141_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 免费 试用。",
        targetPinyin = "Nǐ kěyǐ miǎnfèi shìyòng.",
        targetTranslation = "Kamu bisa mencobanya secara gratis.",
        correctAnswer = "Kamu bisa mencobanya secara gratis.",
        illustrationRes = 0,
        audioToSpeak = "你可以免费试用。",
        options = listOf(
            "Kamu bisa mencobanya secara gratis.",
            "Guru menyampaikan pidato di dalam rapat.",
            "Di sini ada banyak pengguna.",
            "Pengguna baru bisa uji coba selama tujuh hari."
        )
    ),

    Exercise(
        id = "u141_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada banyak pengguna.",
        targetHanzi = "这里 有 很多 用户。",
        targetPinyin = "Zhèlǐ yǒu hěnduō yònghù.",
        wordChips = listOf("用户。:yònghù.", "这里:Zhèlǐ", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "这里,有,很多,用户。",
        illustrationRes = 0,
        audioToSpeak = "这里有很多用户。"
    ),

    Exercise(
        id = "u141_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa mencobanya secara gratis.",
        targetHanzi = "你 可以 免费 试用。",
        targetPinyin = "Nǐ kěyǐ miǎnfèi shìyòng.",
        wordChips = listOf("免费:miǎnfèi", "可以:kěyǐ", "你:Nǐ", "试用。:shìyòng."),
        correctAnswer = "你,可以,免费,试用。",
        audioToSpeak = "你可以免费试用。"
    )
)

val bab141Stage7Part2Exercises = listOf(
    Exercise(
        id = "u141_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        targetTranslation = "mencoba, uji coba",
        correctAnswer = "mencoba, uji coba",
        audioToSpeak = "试用",
        pictureOptions = listOf(
            PictureOption("u141_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u141_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s7_p2_opt1_1", "mencoba, uji coba", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u141_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用户",
        targetPinyin = "yònghù",
        targetTranslation = "pengguna",
        correctAnswer = "pengguna",
        audioToSpeak = "用户",
        pictureOptions = listOf(
            PictureOption("u141_s7_p2_q2_pc1_opt1", "pengguna", "", R.drawable.art_fam_home, true),
            PictureOption("u141_s7_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u141_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s7_p2_m2_1", "用户", "yònghù", "pengguna"),
            MatchPairItem("u141_s7_p2_m2_2", "试用", "shìyòng", "mencoba, uji coba")
        )
    ),

    Exercise(
        id = "u141_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba, uji coba",
        sentenceWithBlank = "试用 (________)",
        targetHanzi = "试用",
        targetPinyin = "shìyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "t", "l"),
        audioToSpeak = "试用"
    ),

    Exercise(
        id = "u141_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 用户 可以 试用 七 天。",
        targetPinyin = "Xīn yònghù kěyǐ shìyòng qī tiān.",
        targetTranslation = "Pengguna baru bisa uji coba selama tujuh hari.",
        correctAnswer = "Pengguna baru bisa uji coba selama tujuh hari.",
        audioToSpeak = "新用户可以试用七天。",
        options = listOf(
            "Pengguna baru bisa uji coba selama tujuh hari.",
            "Pertandingan dibuka besok.",
            "Upacara pembukaannya sangat meriah.",
            "Sekolah mengadakan rapat penting besok."
        )
    ),

    Exercise(
        id = "u141_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 软件 的 用户 越来越 多。",
        targetPinyin = "Zhège ruǎnjiàn de yònghù yuèláiyuè duō.",
        targetTranslation = "Pengguna perangkat lunak ini semakin banyak.",
        correctAnswer = "Pengguna perangkat lunak ini semakin banyak.",
        illustrationRes = 0,
        audioToSpeak = "这个软件的用户越来越多。",
        options = listOf(
            "Pengguna perangkat lunak ini semakin banyak.",
            "Di sini ada banyak pengguna.",
            "Kamu bisa mencobanya secara gratis.",
            "Pengguna baru bisa uji coba selama tujuh hari."
        )
    ),

    Exercise(
        id = "u141_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengguna baru bisa uji coba selama tujuh hari.",
        targetHanzi = "新 用户 可以 试用 七 天。",
        targetPinyin = "Xīn yònghù kěyǐ shìyòng qī tiān.",
        wordChips = listOf("可以:kěyǐ", "天。:tiān.", "七:qī", "用户:yònghù", "新:Xīn", "试用:shìyòng"),
        correctAnswer = "新,用户,可以,试用,七,天。",
        illustrationRes = 0,
        audioToSpeak = "新用户可以试用七天。"
    ),

    Exercise(
        id = "u141_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengguna perangkat lunak ini semakin banyak.",
        targetHanzi = "这个 软件 的 用户 越来越 多。",
        targetPinyin = "Zhège ruǎnjiàn de yònghù yuèláiyuè duō.",
        wordChips = listOf("软件:ruǎnjiàn", "多。:duō.", "的:de", "用户:yònghù", "这个:Zhège", "越来越:yuèláiyuè"),
        correctAnswer = "这个,软件,的,用户,越来越,多。",
        audioToSpeak = "这个软件的用户越来越多。"
    )
)
