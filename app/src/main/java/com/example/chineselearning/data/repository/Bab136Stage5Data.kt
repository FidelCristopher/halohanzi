package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage5Part1Exercises = listOf(
    Exercise(
        id = "u136_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢吃海鲜。",
        targetPinyin = "Wǒ xǐhuan chī hǎixiān.",
        targetTranslation = "Saya suka makan hidangan laut.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "吃:chī", "海鲜。:hǎixiān."),
        correctAnswer = "我,喜欢,吃,海鲜。",
        audioToSpeak = "我喜欢吃海鲜。"
    ),
    Exercise(
        id = "u136_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请去咨询一下。",
        targetPinyin = "Qǐng qù zīxún yīxià.",
        targetTranslation = "Silakan pergi bertanya sebentar.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("咨询:zīxún", "一下。:yīxià.", "请:Qǐng", "去:qù"),
        correctAnswer = "请,去,咨询,一下。",
        audioToSpeak = "请去咨询一下。"
    ),
    Exercise(
        id = "u136_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢吃海鲜。",
        targetPinyin = "Wǒ xǐhuan chī hǎixiān.",
        targetTranslation = "Saya suka makan hidangan laut.",
        sentenceWithBlank = "____ 喜欢 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "海鲜。:hǎixiān.", "喜欢:xǐhuan", "吃:chī"),
        correctAnswer = "我,海鲜。",
        audioToSpeak = "我喜欢吃海鲜。"
    ),
    Exercise(
        id = "u136_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请去咨询一下。",
        targetPinyin = "Qǐng qù zīxún yīxià.",
        targetTranslation = "Silakan pergi bertanya sebentar.",
        sentenceWithBlank = "____ 去 咨询 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yīxià.", "咨询:zīxún", "去:qù"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请去咨询一下。"
    ),
    Exercise(
        id = "u136_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海鲜",
        targetPinyin = "hǎixiān",
        targetTranslation = "hidangan laut",
        correctAnswer = "hidangan laut",
        audioToSpeak = "海鲜",
        pictureOptions = listOf(
            PictureOption("u136_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s5_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s5_p1_opt1_1", "hidangan laut", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u136_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        targetTranslation = "bea cukai",
        correctAnswer = "bea cukai",
        audioToSpeak = "海关",
        pictureOptions = listOf(
            PictureOption("u136_s5_p1_opt2_1", "bea cukai", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咨询",
        targetPinyin = "zīxún",
        targetTranslation = "berkonsultasi, bertanya",
        correctAnswer = "berkonsultasi, bertanya",
        audioToSpeak = "咨询",
        pictureOptions = listOf(
            PictureOption("u136_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s5_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u136_s5_p1_q3_pc1_opt3", "berkonsultasi, bertanya", "", R.drawable.art_log_question, true),
            PictureOption("u136_s5_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u136_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s5_p1_m3_1", "海鲜", "hǎixiān", "hidangan laut"),
            MatchPairItem("u136_s5_p1_m3_2", "海关", "hǎiguān", "bea cukai"),
            MatchPairItem("u136_s5_p1_m3_3", "咨询", "zīxún", "berkonsultasi, bertanya")
        )
    ),

    Exercise(
        id = "u136_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hidangan laut",
        sentenceWithBlank = "海鲜 (________)",
        targetHanzi = "海鲜",
        targetPinyin = "hǎixiān",
        correctAnswer = "haixian",
        keyboardKeys = listOf("h", "a", "i", "x", "n", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "海鲜"
    ),

    Exercise(
        id = "u136_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bea cukai",
        sentenceWithBlank = "海关 (________)",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        correctAnswer = "haiguan",
        keyboardKeys = listOf("h", "a", "i", "g", "u", "n", "e", "o", "s", "t", "l", "m"),
        audioToSpeak = "海关"
    ),

    Exercise(
        id = "u136_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 吃 海鲜。",
        targetPinyin = "Wǒ xǐhuan chī hǎixiān.",
        targetTranslation = "Saya suka makan hidangan laut.",
        correctAnswer = "Saya suka makan hidangan laut.",
        audioToSpeak = "我喜欢吃海鲜。",
        options = listOf(
            "Saya suka makan hidangan laut.",
            "Tanah ini dipenuhi warna hijau.",
            "Ini adalah sebuah keajaiban.",
            "Dia sangat hebat."
        )
    ),

    Exercise(
        id = "u136_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 去 咨询 一下。",
        targetPinyin = "Qǐng qù zīxún yīxià.",
        targetTranslation = "Silakan pergi bertanya sebentar.",
        correctAnswer = "Silakan pergi bertanya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请去咨询一下。",
        options = listOf(
            "Silakan pergi bertanya sebentar.",
            "Kami sedang melewati bea cukai di bandara.",
            "Kamu bisa berkonsultasi tentang masalah kepada guru.",
            "Anak-anak sangat penasaran."
        )
    ),

    Exercise(
        id = "u136_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka makan hidangan laut.",
        targetHanzi = "我 喜欢 吃 海鲜。",
        targetPinyin = "Wǒ xǐhuan chī hǎixiān.",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "吃:chī", "海鲜。:hǎixiān."),
        correctAnswer = "我,喜欢,吃,海鲜。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢吃海鲜。"
    ),

    Exercise(
        id = "u136_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan pergi bertanya sebentar.",
        targetHanzi = "请 去 咨询 一下。",
        targetPinyin = "Qǐng qù zīxún yīxià.",
        wordChips = listOf("咨询:zīxún", "一下。:yīxià.", "请:Qǐng", "去:qù"),
        correctAnswer = "请,去,咨询,一下。",
        audioToSpeak = "请去咨询一下。"
    )
)

val bab136Stage5Part2Exercises = listOf(
    Exercise(
        id = "u136_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        targetTranslation = "bea cukai",
        correctAnswer = "bea cukai",
        audioToSpeak = "海关",
        pictureOptions = listOf(
            PictureOption("u136_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u136_s5_p2_opt1_1", "bea cukai", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u136_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咨询",
        targetPinyin = "zīxún",
        targetTranslation = "berkonsultasi, bertanya",
        correctAnswer = "berkonsultasi, bertanya",
        audioToSpeak = "咨询",
        pictureOptions = listOf(
            PictureOption("u136_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u136_s5_p2_opt2_1", "berkonsultasi, bertanya", "", R.drawable.art_log_question, true),
            PictureOption("u136_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u136_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海鲜",
        targetPinyin = "hǎixiān",
        targetTranslation = "hidangan laut",
        correctAnswer = "hidangan laut",
        audioToSpeak = "海鲜",
        pictureOptions = listOf(
            PictureOption("u136_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s5_p2_q3_pc1_opt4", "hidangan laut", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u136_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s5_p2_m3_1", "海鲜", "hǎixiān", "hidangan laut"),
            MatchPairItem("u136_s5_p2_m3_2", "海关", "hǎiguān", "bea cukai"),
            MatchPairItem("u136_s5_p2_m3_3", "咨询", "zīxún", "berkonsultasi, bertanya")
        )
    ),

    Exercise(
        id = "u136_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bea cukai",
        sentenceWithBlank = "海关 (________)",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        correctAnswer = "haiguan",
        keyboardKeys = listOf("h", "a", "i", "g", "u", "n", "e", "o", "s", "t", "l", "m"),
        audioToSpeak = "海关"
    ),

    Exercise(
        id = "u136_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkonsultasi, bertanya",
        sentenceWithBlank = "咨询 (________)",
        targetHanzi = "咨询",
        targetPinyin = "zīxún",
        correctAnswer = "zixun",
        keyboardKeys = listOf("z", "i", "x", "u", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "咨询"
    ),

    Exercise(
        id = "u136_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 机场 过 海关。",
        targetPinyin = "Wǒmen zhèngzài jīchǎng guò hǎiguān.",
        targetTranslation = "Kami sedang melewati bea cukai di bandara.",
        correctAnswer = "Kami sedang melewati bea cukai di bandara.",
        audioToSpeak = "我们正在机场过海关。",
        options = listOf(
            "Kami sedang melewati bea cukai di bandara.",
            "Ini adalah sebuah keajaiban.",
            "Dia sangat hebat.",
            "Kisah ini telah tersebar sangat lama."
        )
    ),

    Exercise(
        id = "u136_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 向 老师 咨询 问题。",
        targetPinyin = "Nǐ kěyǐ xiàng lǎoshī zīxún wèntí.",
        targetTranslation = "Kamu bisa berkonsultasi tentang masalah kepada guru.",
        correctAnswer = "Kamu bisa berkonsultasi tentang masalah kepada guru.",
        illustrationRes = 0,
        audioToSpeak = "你可以向老师咨询问题。",
        options = listOf(
            "Kamu bisa berkonsultasi tentang masalah kepada guru.",
            "Kami sedang melewati bea cukai di bandara.",
            "Anak-anak sangat penasaran.",
            "Semua orang datang satu per satu."
        )
    ),

    Exercise(
        id = "u136_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang melewati bea cukai di bandara.",
        targetHanzi = "我们 正在 机场 过 海关。",
        targetPinyin = "Wǒmen zhèngzài jīchǎng guò hǎiguān.",
        wordChips = listOf("正在:zhèngzài", "我们:Wǒmen", "过:guò", "海关。:hǎiguān.", "机场:jīchǎng"),
        correctAnswer = "我们,正在,机场,过,海关。",
        illustrationRes = 0,
        audioToSpeak = "我们正在机场过海关。"
    ),

    Exercise(
        id = "u136_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa berkonsultasi tentang masalah kepada guru.",
        targetHanzi = "你 可以 向 老师 咨询 问题。",
        targetPinyin = "Nǐ kěyǐ xiàng lǎoshī zīxún wèntí.",
        wordChips = listOf("老师:lǎoshī", "咨询:zīxún", "问题。:wèntí.", "你:Nǐ", "向:xiàng", "可以:kěyǐ"),
        correctAnswer = "你,可以,向,老师,咨询,问题。",
        audioToSpeak = "你可以向老师咨询问题。"
    )
)
