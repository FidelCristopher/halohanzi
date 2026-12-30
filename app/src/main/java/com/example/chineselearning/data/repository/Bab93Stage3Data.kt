package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage3Part1Exercises = listOf(
    Exercise(
        id = "u93_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们经常一起交流。",
        targetPinyin = "Wǒmen jīngcháng yìqǐ jiāoliú.",
        targetTranslation = "Kami sering berkomunikasi bersama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "交流。:jiāoliú.", "一起:yìqǐ", "经常:jīngcháng"),
        correctAnswer = "我们,经常,一起,交流。",
        audioToSpeak = "我们经常一起交流。"
    ),
    Exercise(
        id = "u93_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国有很多民族。",
        targetPinyin = "Zhōngguó yǒu hěnduō mínzú.",
        targetTranslation = "Tiongkok memiliki banyak suku bangsa.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("中国:Zhōngguó", "很多:hěnduō", "有:yǒu", "民族。:mínzú."),
        correctAnswer = "中国,有,很多,民族。",
        audioToSpeak = "中国有很多民族。"
    ),
    Exercise(
        id = "u93_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们经常一起交流。",
        targetPinyin = "Wǒmen jīngcháng yìqǐ jiāoliú.",
        targetTranslation = "Kami sering berkomunikasi bersama.",
        sentenceWithBlank = "____ 经常 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "交流。:jiāoliú.", "一起:yìqǐ", "经常:jīngcháng"),
        correctAnswer = "我们,交流。",
        audioToSpeak = "我们经常一起交流。"
    ),
    Exercise(
        id = "u93_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国有很多民族。",
        targetPinyin = "Zhōngguó yǒu hěnduō mínzú.",
        targetTranslation = "Tiongkok memiliki banyak suku bangsa.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "民族。:mínzú.", "很多:hěnduō", "有:yǒu"),
        correctAnswer = "中国,民族。",
        audioToSpeak = "中国有很多民族。"
    ),
    Exercise(
        id = "u93_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民族",
        targetPinyin = "mínzú",
        targetTranslation = "Suku bangsa / etnis",
        correctAnswer = "Suku bangsa / etnis",
        audioToSpeak = "民族",
        pictureOptions = listOf(
            PictureOption("u93_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u93_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s3_p1_opt1_1", "Suku bangsa / etnis", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u93_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        targetTranslation = "Minoritas / sebagian kecil",
        correctAnswer = "Minoritas / sebagian kecil",
        audioToSpeak = "少数",
        pictureOptions = listOf(
            PictureOption("u93_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u93_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s3_p1_opt2_1", "Minoritas / sebagian kecil", "", R.drawable.art_person_murid, true),
            PictureOption("u93_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u93_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交流",
        targetPinyin = "jiāoliú",
        targetTranslation = "Berkomunikasi / pertukaran",
        correctAnswer = "Berkomunikasi / pertukaran",
        audioToSpeak = "交流",
        pictureOptions = listOf(
            PictureOption("u93_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s3_p1_q3_pc1_opt2", "Berkomunikasi / pertukaran", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u93_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p1_m3_1", "民族", "mínzú", "Suku bangsa / etnis"),
            MatchPairItem("u93_s3_p1_m3_2", "少数", "shǎoshù", "Minoritas / sebagian kecil"),
            MatchPairItem("u93_s3_p1_m3_3", "交流", "jiāoliú", "Berkomunikasi / pertukaran")
        )
    ),

    Exercise(
        id = "u93_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suku bangsa / etnis",
        sentenceWithBlank = "民族 (________)",
        targetHanzi = "民族",
        targetPinyin = "mínzú",
        correctAnswer = "minzu",
        keyboardKeys = listOf("m", "i", "n", "z", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "民族"
    ),

    Exercise(
        id = "u93_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minoritas / sebagian kecil",
        sentenceWithBlank = "少数 (________)",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        correctAnswer = "shaoshu",
        keyboardKeys = listOf("s", "h", "a", "o", "u", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "少数"
    ),

    Exercise(
        id = "u93_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 经常 一起 交流。",
        targetPinyin = "Wǒmen jīngcháng yìqǐ jiāoliú.",
        targetTranslation = "Kami sering berkomunikasi bersama.",
        correctAnswer = "Kami sering berkomunikasi bersama.",
        audioToSpeak = "我们经常一起交流。",
        options = listOf(
            "Kami sering berkomunikasi bersama.",
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Tiongkok memiliki banyak suku bangsa.",
            "Hanya sebagian kecil orang yang tahu hal ini."
        )
    ),

    Exercise(
        id = "u93_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 有 很多 民族。",
        targetPinyin = "Zhōngguó yǒu hěnduō mínzú.",
        targetTranslation = "Tiongkok memiliki banyak suku bangsa.",
        correctAnswer = "Tiongkok memiliki banyak suku bangsa.",
        illustrationRes = 0,
        audioToSpeak = "中国有很多民族。",
        options = listOf(
            "Tiongkok memiliki banyak suku bangsa.",
            "Air sungai terus mengalir ke depan.",
            "Silakan tinggalkan nomor teleponmu.",
            "Tolong sisakan secangkir teh untuk saya."
        )
    ),

    Exercise(
        id = "u93_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sering berkomunikasi bersama.",
        targetHanzi = "我们 经常 一起 交流。",
        targetPinyin = "Wǒmen jīngcháng yìqǐ jiāoliú.",
        wordChips = listOf("我们:Wǒmen", "交流。:jiāoliú.", "一起:yìqǐ", "经常:jīngcháng"),
        correctAnswer = "我们,经常,一起,交流。",
        illustrationRes = 0,
        audioToSpeak = "我们经常一起交流。"
    ),

    Exercise(
        id = "u93_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiongkok memiliki banyak suku bangsa.",
        targetHanzi = "中国 有 很多 民族。",
        targetPinyin = "Zhōngguó yǒu hěnduō mínzú.",
        wordChips = listOf("中国:Zhōngguó", "很多:hěnduō", "有:yǒu", "民族。:mínzú."),
        correctAnswer = "中国,有,很多,民族。",
        audioToSpeak = "中国有很多民族。"
    )
)

val bab93Stage3Part2Exercises = listOf(
    Exercise(
        id = "u93_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        targetTranslation = "Minoritas / sebagian kecil",
        correctAnswer = "Minoritas / sebagian kecil",
        audioToSpeak = "少数",
        pictureOptions = listOf(
            PictureOption("u93_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s3_p2_opt1_1", "Minoritas / sebagian kecil", "", R.drawable.art_person_murid, true),
            PictureOption("u93_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u93_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交流",
        targetPinyin = "jiāoliú",
        targetTranslation = "Berkomunikasi / pertukaran",
        correctAnswer = "Berkomunikasi / pertukaran",
        audioToSpeak = "交流",
        pictureOptions = listOf(
            PictureOption("u93_s3_p2_opt2_1", "Berkomunikasi / pertukaran", "", R.drawable.art_social_discussion, true),
            PictureOption("u93_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u93_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民族",
        targetPinyin = "mínzú",
        targetTranslation = "Suku bangsa / etnis",
        correctAnswer = "Suku bangsa / etnis",
        audioToSpeak = "民族",
        pictureOptions = listOf(
            PictureOption("u93_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u93_s3_p2_q3_pc1_opt2", "Suku bangsa / etnis", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u93_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s3_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u93_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s3_p2_m3_1", "民族", "mínzú", "Suku bangsa / etnis"),
            MatchPairItem("u93_s3_p2_m3_2", "少数", "shǎoshù", "Minoritas / sebagian kecil"),
            MatchPairItem("u93_s3_p2_m3_3", "交流", "jiāoliú", "Berkomunikasi / pertukaran")
        )
    ),

    Exercise(
        id = "u93_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minoritas / sebagian kecil",
        sentenceWithBlank = "少数 (________)",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        correctAnswer = "shaoshu",
        keyboardKeys = listOf("s", "h", "a", "o", "u", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "少数"
    ),

    Exercise(
        id = "u93_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkomunikasi / pertukaran",
        sentenceWithBlank = "交流 (________)",
        targetHanzi = "交流",
        targetPinyin = "jiāoliú",
        correctAnswer = "jiaoliu",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "交流"
    ),

    Exercise(
        id = "u93_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 少数 人 知道 这 件事。",
        targetPinyin = "Zhǐyǒu shǎoshù rén zhīdào zhè jiànshì.",
        targetTranslation = "Hanya sebagian kecil orang yang tahu hal ini.",
        correctAnswer = "Hanya sebagian kecil orang yang tahu hal ini.",
        audioToSpeak = "只有少数人知道这件事。",
        options = listOf(
            "Hanya sebagian kecil orang yang tahu hal ini.",
            "Kami sering berkomunikasi bersama.",
            "Tiongkok memiliki banyak suku bangsa.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi."
        )
    ),

    Exercise(
        id = "u93_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不同 民族 之间 可以 多 交流。",
        targetPinyin = "Bùtóng mínzú zhījiān kěyǐ duō jiāoliú.",
        targetTranslation = "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
        correctAnswer = "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
        illustrationRes = 0,
        audioToSpeak = "不同民族之间可以多交流。",
        options = listOf(
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
            "Silakan tinggalkan nomor teleponmu.",
            "Tolong sisakan secangkir teh untuk saya.",
            "Perjalanan kali ini meninggalkan kesan baik."
        )
    ),

    Exercise(
        id = "u93_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya sebagian kecil orang yang tahu hal ini.",
        targetHanzi = "只有 少数 人 知道 这 件事。",
        targetPinyin = "Zhǐyǒu shǎoshù rén zhīdào zhè jiànshì.",
        wordChips = listOf("件事。:jiànshì.", "这:zhè", "知道:zhīdào", "少数:shǎoshù", "只有:Zhǐyǒu", "人:rén"),
        correctAnswer = "只有,少数,人,知道,这,件事。",
        illustrationRes = 0,
        audioToSpeak = "只有少数人知道这件事。"
    ),

    Exercise(
        id = "u93_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
        targetHanzi = "不同 民族 之间 可以 多 交流。",
        targetPinyin = "Bùtóng mínzú zhījiān kěyǐ duō jiāoliú.",
        wordChips = listOf("多:duō", "民族:mínzú", "交流。:jiāoliú.", "不同:Bùtóng", "之间:zhījiān", "可以:kěyǐ"),
        correctAnswer = "不同,民族,之间,可以,多,交流。",
        audioToSpeak = "不同民族之间可以多交流。"
    )
)
