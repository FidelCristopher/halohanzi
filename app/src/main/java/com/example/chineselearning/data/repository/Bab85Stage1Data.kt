package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage1Part1Exercises = listOf(
    Exercise(
        id = "u85_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我住在东部。",
        targetPinyin = "Wǒ zhù zài dōngbù.",
        targetTranslation = "Saya tinggal di bagian timur.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("东部。:dōngbù.", "我:Wǒ", "在:zài", "住:zhù"),
        correctAnswer = "我,住,在,东部。",
        audioToSpeak = "我住在东部。"
    ),
    Exercise(
        id = "u85_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "西部有很多高山。",
        targetPinyin = "Xībù yǒu hěnduō gāoshān.",
        targetTranslation = "Di bagian barat ada banyak gunung tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "很多:hěnduō", "西部:Xībù", "高山。:gāoshān."),
        correctAnswer = "西部,有,很多,高山。",
        audioToSpeak = "西部有很多高山。"
    ),
    Exercise(
        id = "u85_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我住在东部。",
        targetPinyin = "Wǒ zhù zài dōngbù.",
        targetTranslation = "Saya tinggal di bagian timur.",
        sentenceWithBlank = "____ 住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "东部。:dōngbù.", "在:zài", "住:zhù"),
        correctAnswer = "我,东部。",
        audioToSpeak = "我住在东部。"
    ),
    Exercise(
        id = "u85_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "西部有很多高山。",
        targetPinyin = "Xībù yǒu hěnduō gāoshān.",
        targetTranslation = "Di bagian barat ada banyak gunung tinggi.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("西部:Xībù", "高山。:gāoshān.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "西部,高山。",
        audioToSpeak = "西部有很多高山。"
    ),
    Exercise(
        id = "u85_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东部",
        targetPinyin = "dōngbù",
        targetTranslation = "Bagian timur",
        correctAnswer = "Bagian timur",
        audioToSpeak = "东部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s1_p1_opt1_1", "Bagian timur", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u85_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        targetTranslation = "Bagian barat",
        correctAnswer = "Bagian barat",
        audioToSpeak = "西部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s1_p1_opt2_1", "Bagian barat", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u85_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p1_m3_1", "东部", "dōngbù", "Bagian timur"),
            MatchPairItem("u85_s1_p1_m3_2", "西部", "xībù", "Bagian barat")
        )
    ),

    Exercise(
        id = "u85_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian timur",
        sentenceWithBlank = "东部 (________)",
        targetHanzi = "东部",
        targetPinyin = "dōngbù",
        correctAnswer = "dongbu",
        keyboardKeys = listOf("d", "o", "n", "g", "b", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "东部"
    ),

    Exercise(
        id = "u85_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian barat",
        sentenceWithBlank = "西部 (________)",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        correctAnswer = "xibu",
        keyboardKeys = listOf("x", "i", "b", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "西部"
    ),

    Exercise(
        id = "u85_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 住 在 东部。",
        targetPinyin = "Wǒ zhù zài dōngbù.",
        targetTranslation = "Saya tinggal di bagian timur.",
        correctAnswer = "Saya tinggal di bagian timur.",
        audioToSpeak = "我住在东部。",
        options = listOf(
            "Saya tinggal di bagian timur.",
            "Musim dingin di bagian utara sangat dingin.",
            "Di bagian selatan sering turun hujan.",
            "Rumah teman saya ada di bagian utara kota."
        )
    ),

    Exercise(
        id = "u85_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "西部 有 很多 高山。",
        targetPinyin = "Xībù yǒu hěnduō gāoshān.",
        targetTranslation = "Di bagian barat ada banyak gunung tinggi.",
        correctAnswer = "Di bagian barat ada banyak gunung tinggi.",
        illustrationRes = 0,
        audioToSpeak = "西部有很多高山。",
        options = listOf(
            "Di bagian barat ada banyak gunung tinggi.",
            "Rumah teman saya ada di bagian utara kota.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Beijing adalah ibu kota Tiongkok."
        )
    ),

    Exercise(
        id = "u85_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tinggal di bagian timur.",
        targetHanzi = "我 住 在 东部。",
        targetPinyin = "Wǒ zhù zài dōngbù.",
        wordChips = listOf("东部。:dōngbù.", "我:Wǒ", "在:zài", "住:zhù"),
        correctAnswer = "我,住,在,东部。",
        illustrationRes = 0,
        audioToSpeak = "我住在东部。"
    ),

    Exercise(
        id = "u85_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bagian barat ada banyak gunung tinggi.",
        targetHanzi = "西部 有 很多 高山。",
        targetPinyin = "Xībù yǒu hěnduō gāoshān.",
        wordChips = listOf("有:yǒu", "很多:hěnduō", "西部:Xībù", "高山。:gāoshān."),
        correctAnswer = "西部,有,很多,高山。",
        audioToSpeak = "西部有很多高山。"
    )
)

val bab85Stage1Part2Exercises = listOf(
    Exercise(
        id = "u85_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        targetTranslation = "Bagian barat",
        correctAnswer = "Bagian barat",
        audioToSpeak = "西部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p2_opt1_1", "Bagian barat", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u85_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u85_s1_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东部",
        targetPinyin = "dōngbù",
        targetTranslation = "Bagian timur",
        correctAnswer = "Bagian timur",
        audioToSpeak = "东部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s1_p2_q2_pc1_opt4", "Bagian timur", "", R.drawable.art_tour_travel, true),
            PictureOption("u85_s1_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s1_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u85_s1_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p2_m2_1", "东部", "dōngbù", "Bagian timur"),
            MatchPairItem("u85_s1_p2_m2_2", "西部", "xībù", "Bagian barat")
        )
    ),

    Exercise(
        id = "u85_s1_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian barat",
        sentenceWithBlank = "西部 (________)",
        targetHanzi = "西部",
        targetPinyin = "xībù",
        correctAnswer = "xibu",
        keyboardKeys = listOf("x", "i", "b", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "西部"
    ),

    Exercise(
        id = "u85_s1_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 东部 的 城市 非常 热闹。",
        targetPinyin = "Zhōngguó dōngbù de chéngshì fēicháng rènao.",
        targetTranslation = "Kota-kota di bagian timur Tiongkok sangat ramai.",
        correctAnswer = "Kota-kota di bagian timur Tiongkok sangat ramai.",
        audioToSpeak = "中国东部的城市非常热闹。",
        options = listOf(
            "Kota-kota di bagian timur Tiongkok sangat ramai.",
            "Di bagian selatan sering turun hujan.",
            "Rumah teman saya ada di bagian utara kota.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara."
        )
    ),

    Exercise(
        id = "u85_s1_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 明年 想 去 西部 旅行。",
        targetPinyin = "Wǒ míngnián xiǎng qù xībù lǚxíng.",
        targetTranslation = "Tahun depan saya ingin pergi berwisata ke bagian barat.",
        correctAnswer = "Tahun depan saya ingin pergi berwisata ke bagian barat.",
        illustrationRes = 0,
        audioToSpeak = "我明年想去西部旅行。",
        options = listOf(
            "Tahun depan saya ingin pergi berwisata ke bagian barat.",
            "Cuaca di bagian selatan lebih hangat daripada bagian utara.",
            "Beijing adalah ibu kota Tiongkok.",
            "Kamu berasal dari provinsi mana?"
        )
    ),

    Exercise(
        id = "u85_s1_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota-kota di bagian timur Tiongkok sangat ramai.",
        targetHanzi = "中国 东部 的 城市 非常 热闹。",
        targetPinyin = "Zhōngguó dōngbù de chéngshì fēicháng rènao.",
        wordChips = listOf("的:de", "城市:chéngshì", "热闹。:rènao.", "中国:Zhōngguó", "东部:dōngbù", "非常:fēicháng"),
        correctAnswer = "中国,东部,的,城市,非常,热闹。",
        illustrationRes = 0,
        audioToSpeak = "中国东部的城市非常热闹。"
    ),

    Exercise(
        id = "u85_s1_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun depan saya ingin pergi berwisata ke bagian barat.",
        targetHanzi = "我 明年 想 去 西部 旅行。",
        targetPinyin = "Wǒ míngnián xiǎng qù xībù lǚxíng.",
        wordChips = listOf("旅行。:lǚxíng.", "想:xiǎng", "明年:míngnián", "西部:xībù", "我:Wǒ", "去:qù"),
        correctAnswer = "我,明年,想,去,西部,旅行。",
        audioToSpeak = "我明年想去西部旅行。"
    )
)
