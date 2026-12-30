package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage2Part1Exercises = listOf(
    Exercise(
        id = "u85_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北部冬天很冷。",
        targetPinyin = "Běibù dōngtiān hěn lěng.",
        targetTranslation = "Musim dingin di bagian utara sangat dingin.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "冷。:lěng.", "北部:Běibù", "冬天:dōngtiān"),
        correctAnswer = "北部,冬天,很,冷。",
        audioToSpeak = "北部冬天很冷。"
    ),
    Exercise(
        id = "u85_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "南部经常下雨。",
        targetPinyin = "Nánbù jīngcháng xiàyǔ.",
        targetTranslation = "Di bagian selatan sering turun hujan.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("经常:jīngcháng", "下雨。:xiàyǔ.", "南部:Nánbù"),
        correctAnswer = "南部,经常,下雨。",
        audioToSpeak = "南部经常下雨。"
    ),
    Exercise(
        id = "u85_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北部冬天很冷。",
        targetPinyin = "Běibù dōngtiān hěn lěng.",
        targetTranslation = "Musim dingin di bagian utara sangat dingin.",
        sentenceWithBlank = "____ 冬天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北部:Běibù", "冷。:lěng.", "很:hěn", "冬天:dōngtiān"),
        correctAnswer = "北部,冷。",
        audioToSpeak = "北部冬天很冷。"
    ),
    Exercise(
        id = "u85_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "南部经常下雨。",
        targetPinyin = "Nánbù jīngcháng xiàyǔ.",
        targetTranslation = "Di bagian selatan sering turun hujan.",
        sentenceWithBlank = "____ 经常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("南部:Nánbù", "下雨。:xiàyǔ.", "经常:jīngcháng", "很:hěn"),
        correctAnswer = "南部,下雨。",
        audioToSpeak = "南部经常下雨。"
    ),
    Exercise(
        id = "u85_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北部",
        targetPinyin = "běibù",
        targetTranslation = "Bagian utara",
        correctAnswer = "Bagian utara",
        audioToSpeak = "北部",
        pictureOptions = listOf(
            PictureOption("u85_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s2_p1_opt1_1", "Bagian utara", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u85_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        targetTranslation = "Bagian selatan",
        correctAnswer = "Bagian selatan",
        audioToSpeak = "南部",
        pictureOptions = listOf(
            PictureOption("u85_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u85_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s2_p1_opt2_1", "Bagian selatan", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u85_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p1_m3_1", "北部", "běibù", "Bagian utara"),
            MatchPairItem("u85_s2_p1_m3_2", "南部", "nánbù", "Bagian selatan")
        )
    ),

    Exercise(
        id = "u85_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian utara",
        sentenceWithBlank = "北部 (________)",
        targetHanzi = "北部",
        targetPinyin = "běibù",
        correctAnswer = "beibu",
        keyboardKeys = listOf("b", "e", "i", "u", "a", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "北部"
    ),

    Exercise(
        id = "u85_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian selatan",
        sentenceWithBlank = "南部 (________)",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        correctAnswer = "nanbu",
        keyboardKeys = listOf("n", "a", "b", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "南部"
    ),

    Exercise(
        id = "u85_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北部 冬天 很 冷。",
        targetPinyin = "Běibù dōngtiān hěn lěng.",
        targetTranslation = "Musim dingin di bagian utara sangat dingin.",
        correctAnswer = "Musim dingin di bagian utara sangat dingin.",
        audioToSpeak = "北部冬天很冷。",
        options = listOf(
            "Musim dingin di bagian utara sangat dingin.",
            "Rumah teman saya ada di bagian utara kota.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Beijing adalah ibu kota Tiongkok."
        )
    ),

    Exercise(
        id = "u85_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "南部 经常 下雨。",
        targetPinyin = "Nánbù jīngcháng xiàyǔ.",
        targetTranslation = "Di bagian selatan sering turun hujan.",
        correctAnswer = "Di bagian selatan sering turun hujan.",
        illustrationRes = 0,
        audioToSpeak = "南部经常下雨。",
        options = listOf(
            "Di bagian selatan sering turun hujan.",
            "Kamu berasal dari provinsi mana?",
            "Saya tinggal di distrik timur kota ini.",
            "Pemandangan provinsi ini sangat mempesona."
        )
    ),

    Exercise(
        id = "u85_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin di bagian utara sangat dingin.",
        targetHanzi = "北部 冬天 很 冷。",
        targetPinyin = "Běibù dōngtiān hěn lěng.",
        wordChips = listOf("很:hěn", "冷。:lěng.", "北部:Běibù", "冬天:dōngtiān"),
        correctAnswer = "北部,冬天,很,冷。",
        illustrationRes = 0,
        audioToSpeak = "北部冬天很冷。"
    ),

    Exercise(
        id = "u85_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bagian selatan sering turun hujan.",
        targetHanzi = "南部 经常 下雨。",
        targetPinyin = "Nánbù jīngcháng xiàyǔ.",
        wordChips = listOf("经常:jīngcháng", "下雨。:xiàyǔ.", "南部:Nánbù"),
        correctAnswer = "南部,经常,下雨。",
        audioToSpeak = "南部经常下雨。"
    )
)

val bab85Stage2Part2Exercises = listOf(
    Exercise(
        id = "u85_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        targetTranslation = "Bagian selatan",
        correctAnswer = "Bagian selatan",
        audioToSpeak = "南部",
        pictureOptions = listOf(
            PictureOption("u85_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u85_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s2_p2_opt1_1", "Bagian selatan", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u85_s2_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北部",
        targetPinyin = "běibù",
        targetTranslation = "Bagian utara",
        correctAnswer = "Bagian utara",
        audioToSpeak = "北部",
        pictureOptions = listOf(
            PictureOption("u85_s2_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s2_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s2_p2_q2_pc1_opt2", "Bagian utara", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s2_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u85_s2_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p2_m2_1", "北部", "běibù", "Bagian utara"),
            MatchPairItem("u85_s2_p2_m2_2", "南部", "nánbù", "Bagian selatan")
        )
    ),

    Exercise(
        id = "u85_s2_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian selatan",
        sentenceWithBlank = "南部 (________)",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        correctAnswer = "nanbu",
        keyboardKeys = listOf("n", "a", "b", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "南部"
    ),

    Exercise(
        id = "u85_s2_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 朋友家 在 城市 的 北部。",
        targetPinyin = "Wǒ péngyoujiā zài chéngshì de běibù.",
        targetTranslation = "Rumah teman saya ada di bagian utara kota.",
        correctAnswer = "Rumah teman saya ada di bagian utara kota.",
        audioToSpeak = "我朋友家在城市的北部。",
        options = listOf(
            "Rumah teman saya ada di bagian utara kota.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Beijing adalah ibu kota Tiongkok.",
            "Kamu berasal dari provinsi mana?"
        )
    ),

    Exercise(
        id = "u85_s2_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "南部 的 天气 比 北部 暖和。",
        targetPinyin = "Nánbù de tiānqì bǐ běibù nuǎnhuo.",
        targetTranslation = "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
        correctAnswer = "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
        illustrationRes = 0,
        audioToSpeak = "南部的天气比北部暖和。",
        options = listOf(
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Saya tinggal di distrik timur kota ini.",
            "Pemandangan provinsi ini sangat mempesona.",
            "Samudra sangat luas."
        )
    ),

    Exercise(
        id = "u85_s2_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah teman saya ada di bagian utara kota.",
        targetHanzi = "我 朋友家 在 城市 的 北部。",
        targetPinyin = "Wǒ péngyoujiā zài chéngshì de běibù.",
        wordChips = listOf("在:zài", "我:Wǒ", "朋友家:péngyoujiā", "的:de", "北部。:běibù.", "城市:chéngshì"),
        correctAnswer = "我,朋友家,在,城市,的,北部。",
        illustrationRes = 0,
        audioToSpeak = "我朋友家在城市的北部。"
    ),

    Exercise(
        id = "u85_s2_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
        targetHanzi = "南部 的 天气 比 北部 暖和。",
        targetPinyin = "Nánbù de tiānqì bǐ běibù nuǎnhuo.",
        wordChips = listOf("天气:tiānqì", "的:de", "北部:běibù", "暖和。:nuǎnhuo.", "比:bǐ", "南部:Nánbù"),
        correctAnswer = "南部,的,天气,比,北部,暖和。",
        audioToSpeak = "南部的天气比北部暖和。"
    )
)
