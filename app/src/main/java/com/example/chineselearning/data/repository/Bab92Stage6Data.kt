package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage6Part1Exercises = listOf(
    Exercise(
        id = "u92_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我本来想去。",
        targetPinyin = "Wǒ běnlái xiǎng qù.",
        targetTranslation = "Saya semula ingin pergi.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去。:qù.", "我:Wǒ", "想:xiǎng", "本来:běnlái"),
        correctAnswer = "我,本来,想,去。",
        audioToSpeak = "我本来想去。"
    ),
    Exercise(
        id = "u92_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "原来是你呀！",
        targetPinyin = "Yuánlái shì nǐ ya!",
        targetTranslation = "Ternyata kamu toh!",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("呀！:ya!", "原来:Yuánlái", "你:nǐ", "是:shì"),
        correctAnswer = "原来,是,你,呀！",
        audioToSpeak = "原来是你呀！"
    ),
    Exercise(
        id = "u92_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我本来想去。",
        targetPinyin = "Wǒ běnlái xiǎng qù.",
        targetTranslation = "Saya semula ingin pergi.",
        sentenceWithBlank = "____ 本来 想 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "去。:qù.", "想:xiǎng", "本来:běnlái"),
        correctAnswer = "我,去。",
        audioToSpeak = "我本来想去。"
    ),
    Exercise(
        id = "u92_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "原来是你呀！",
        targetPinyin = "Yuánlái shì nǐ ya!",
        targetTranslation = "Ternyata kamu toh!",
        sentenceWithBlank = "____ 是 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("原来:Yuánlái", "呀！:ya!", "你:nǐ", "是:shì"),
        correctAnswer = "原来,呀！",
        audioToSpeak = "原来是你呀！"
    ),
    Exercise(
        id = "u92_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本来",
        targetPinyin = "běnlái",
        targetTranslation = "Semula / sebenarnya",
        correctAnswer = "Semula / sebenarnya",
        audioToSpeak = "本来",
        pictureOptions = listOf(
            PictureOption("u92_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u92_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s6_p1_opt1_1", "Semula / sebenarnya", "", R.drawable.art_pos_front, true),
            PictureOption("u92_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u92_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        targetTranslation = "Ternyata / semula",
        correctAnswer = "Ternyata / semula",
        audioToSpeak = "原来",
        pictureOptions = listOf(
            PictureOption("u92_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s6_p1_opt2_1", "Ternyata / semula", "", R.drawable.art_pos_front, true),
            PictureOption("u92_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u92_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u92_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s6_p1_m3_1", "本来", "běnlái", "Semula / sebenarnya"),
            MatchPairItem("u92_s6_p1_m3_2", "原来", "yuánlái", "Ternyata / semula")
        )
    ),

    Exercise(
        id = "u92_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semula / sebenarnya",
        sentenceWithBlank = "本来 (________)",
        targetHanzi = "本来",
        targetPinyin = "běnlái",
        correctAnswer = "benlai",
        keyboardKeys = listOf("b", "e", "n", "l", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "本来"
    ),

    Exercise(
        id = "u92_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ternyata / semula",
        sentenceWithBlank = "原来 (________)",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        correctAnswer = "yuanlai",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "原来"
    ),

    Exercise(
        id = "u92_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 本来 想 去。",
        targetPinyin = "Wǒ běnlái xiǎng qù.",
        targetTranslation = "Saya semula ingin pergi.",
        correctAnswer = "Saya semula ingin pergi.",
        audioToSpeak = "我本来想去。",
        options = listOf(
            "Saya semula ingin pergi.",
            "Ayah setiap hari bekerja sangat keras.",
            "Semua orang sedang bekerja dengan sungguh-sungguh.",
            "Kamu hari ini bekerja sungguh melelahkan!"
        )
    ),

    Exercise(
        id = "u92_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "原来 是 你 呀！",
        targetPinyin = "Yuánlái shì nǐ ya!",
        targetTranslation = "Ternyata kamu toh!",
        correctAnswer = "Ternyata kamu toh!",
        illustrationRes = 0,
        audioToSpeak = "原来是你呀！",
        options = listOf(
            "Ternyata kamu toh!",
            "Saya semula ingin pergi.",
            "Hari ini semula akan turun hujan.",
            "Ternyata toko ini sangat terkenal."
        )
    ),

    Exercise(
        id = "u92_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya semula ingin pergi.",
        targetHanzi = "我 本来 想 去。",
        targetPinyin = "Wǒ běnlái xiǎng qù.",
        wordChips = listOf("去。:qù.", "我:Wǒ", "想:xiǎng", "本来:běnlái"),
        correctAnswer = "我,本来,想,去。",
        illustrationRes = 0,
        audioToSpeak = "我本来想去。"
    ),

    Exercise(
        id = "u92_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ternyata kamu toh!",
        targetHanzi = "原来 是 你 呀！",
        targetPinyin = "Yuánlái shì nǐ ya!",
        wordChips = listOf("呀！:ya!", "原来:Yuánlái", "你:nǐ", "是:shì"),
        correctAnswer = "原来,是,你,呀！",
        audioToSpeak = "原来是你呀！"
    )
)

val bab92Stage6Part2Exercises = listOf(
    Exercise(
        id = "u92_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        targetTranslation = "Ternyata / semula",
        correctAnswer = "Ternyata / semula",
        audioToSpeak = "原来",
        pictureOptions = listOf(
            PictureOption("u92_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u92_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u92_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u92_s6_p2_opt1_1", "Ternyata / semula", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u92_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本来",
        targetPinyin = "běnlái",
        targetTranslation = "Semula / sebenarnya",
        correctAnswer = "Semula / sebenarnya",
        audioToSpeak = "本来",
        pictureOptions = listOf(
            PictureOption("u92_s6_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s6_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u92_s6_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u92_s6_p2_q2_pc1_opt3", "Semula / sebenarnya", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u92_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s6_p2_m2_1", "本来", "běnlái", "Semula / sebenarnya"),
            MatchPairItem("u92_s6_p2_m2_2", "原来", "yuánlái", "Ternyata / semula")
        )
    ),

    Exercise(
        id = "u92_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ternyata / semula",
        sentenceWithBlank = "原来 (________)",
        targetHanzi = "原来",
        targetPinyin = "yuánlái",
        correctAnswer = "yuanlai",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "原来"
    ),

    Exercise(
        id = "u92_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 本来 要 下 雨。",
        targetPinyin = "Jīntiān běnlái yào xià yǔ.",
        targetTranslation = "Hari ini semula akan turun hujan.",
        correctAnswer = "Hari ini semula akan turun hujan.",
        audioToSpeak = "今天本来要下雨。",
        options = listOf(
            "Hari ini semula akan turun hujan.",
            "Semua orang sedang bekerja dengan sungguh-sungguh.",
            "Kamu hari ini bekerja sungguh melelahkan!",
            "Kami memiliki tiga kelompok kecil."
        )
    ),

    Exercise(
        id = "u92_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "原来 这 家 店 很 有名。",
        targetPinyin = "Yuánlái zhè jiā diàn hěn yǒumíng.",
        targetTranslation = "Ternyata toko ini sangat terkenal.",
        correctAnswer = "Ternyata toko ini sangat terkenal.",
        illustrationRes = 0,
        audioToSpeak = "原来这家店很有名。",
        options = listOf(
            "Ternyata toko ini sangat terkenal.",
            "Ternyata kamu toh!",
            "Hari ini semula akan turun hujan.",
            "Semua orang sudah datang."
        )
    ),

    Exercise(
        id = "u92_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini semula akan turun hujan.",
        targetHanzi = "今天 本来 要 下 雨。",
        targetPinyin = "Jīntiān běnlái yào xià yǔ.",
        wordChips = listOf("下:xià", "今天:Jīntiān", "本来:běnlái", "要:yào", "雨。:yǔ."),
        correctAnswer = "今天,本来,要,下,雨。",
        illustrationRes = 0,
        audioToSpeak = "今天本来要下雨。"
    ),

    Exercise(
        id = "u92_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ternyata toko ini sangat terkenal.",
        targetHanzi = "原来 这 家 店 很 有名。",
        targetPinyin = "Yuánlái zhè jiā diàn hěn yǒumíng.",
        wordChips = listOf("这:zhè", "原来:Yuánlái", "有名。:yǒumíng.", "家:jiā", "很:hěn", "店:diàn"),
        correctAnswer = "原来,这,家,店,很,有名。",
        audioToSpeak = "原来这家店很有名。"
    )
)
