package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage2Part1Exercises = listOf(
    Exercise(
        id = "u80_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你一定可以，加油！",
        targetPinyin = "Nǐ yídìng kěyǐ, jiāyóu!",
        targetTranslation = "Kamu pasti bisa, semangat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("加油！:jiāyóu!", "可以，:kěyǐ,", "你:Nǐ", "一定:yídìng"),
        correctAnswer = "你,一定,可以，,加油！",
        audioToSpeak = "你一定可以，加油！"
    ),
    Exercise(
        id = "u80_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有一个加油站。",
        targetPinyin = "Qiánmiàn yǒu yígè jiāyóuzhàn.",
        targetTranslation = "Di depan ada sebuah pom bensin.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("加油站。:jiāyóuzhàn.", "前面:Qiánmiàn", "有:yǒu", "一个:yígè"),
        correctAnswer = "前面,有,一个,加油站。",
        audioToSpeak = "前面有一个加油站。"
    ),
    Exercise(
        id = "u80_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你一定可以，加油！",
        targetPinyin = "Nǐ yídìng kěyǐ, jiāyóu!",
        targetTranslation = "Kamu pasti bisa, semangat!",
        sentenceWithBlank = "____ 一定 可以， ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "加油！:jiāyóu!", "可以，:kěyǐ,", "一定:yídìng"),
        correctAnswer = "你,加油！",
        audioToSpeak = "你一定可以，加油！"
    ),
    Exercise(
        id = "u80_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有一个加油站。",
        targetPinyin = "Qiánmiàn yǒu yígè jiāyóuzhàn.",
        targetTranslation = "Di depan ada sebuah pom bensin.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "加油站。:jiāyóuzhàn.", "有:yǒu", "一个:yígè"),
        correctAnswer = "前面,加油站。",
        audioToSpeak = "前面有一个加油站。"
    ),
    Exercise(
        id = "u80_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油",
        targetPinyin = "jiāyóu",
        targetTranslation = "Isi BBM / semangat",
        correctAnswer = "Isi BBM / semangat",
        audioToSpeak = "加油",
        pictureOptions = listOf(
            PictureOption("u80_s2_p1_opt1_1", "Isi BBM / semangat", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u80_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u80_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        targetTranslation = "Pom bensin / SPBU",
        correctAnswer = "Pom bensin / SPBU",
        audioToSpeak = "加油站",
        pictureOptions = listOf(
            PictureOption("u80_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u80_s2_p1_opt2_1", "Pom bensin / SPBU", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u80_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u80_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u80_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力气",
        targetPinyin = "lìqi",
        targetTranslation = "Tenaga fisik",
        correctAnswer = "Tenaga fisik",
        audioToSpeak = "力气",
        pictureOptions = listOf(
            PictureOption("u80_s2_p1_q3_pc1_opt3", "Tenaga fisik", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u80_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u80_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u80_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p1_m3_1", "加油", "jiāyóu", "Isi BBM / semangat"),
            MatchPairItem("u80_s2_p1_m3_2", "加油站", "jiāyóuzhàn", "Pom bensin / SPBU"),
            MatchPairItem("u80_s2_p1_m3_3", "力气", "lìqi", "Tenaga fisik")
        )
    ),

    Exercise(
        id = "u80_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Isi BBM / semangat",
        sentenceWithBlank = "加油 (________)",
        targetHanzi = "加油",
        targetPinyin = "jiāyóu",
        correctAnswer = "jiayou",
        keyboardKeys = listOf("j", "i", "a", "y", "o", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "加油"
    ),

    Exercise(
        id = "u80_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pom bensin / SPBU",
        sentenceWithBlank = "加油站 (________)",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        correctAnswer = "jiayouzhan",
        keyboardKeys = listOf("j", "i", "a", "y", "o", "u", "z", "h", "n", "e", "g", "s"),
        audioToSpeak = "加油站"
    ),

    Exercise(
        id = "u80_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 一定 可以， 加油！",
        targetPinyin = "Nǐ yídìng kěyǐ, jiāyóu!",
        targetTranslation = "Kamu pasti bisa, semangat!",
        correctAnswer = "Kamu pasti bisa, semangat!",
        audioToSpeak = "你一定可以，加油！",
        options = listOf(
            "Kamu pasti bisa, semangat!",
            "Saya lelah sampai tidak punya tenaga untuk berjalan.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Ayah sedang memperbaiki sepeda."
        )
    ),

    Exercise(
        id = "u80_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 有 一个 加油站。",
        targetPinyin = "Qiánmiàn yǒu yígè jiāyóuzhàn.",
        targetTranslation = "Di depan ada sebuah pom bensin.",
        correctAnswer = "Di depan ada sebuah pom bensin.",
        illustrationRes = 0,
        audioToSpeak = "前面有一个加油站。",
        options = listOf(
            "Di depan ada sebuah pom bensin.",
            "Dia bisa memperbaiki komputer.",
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
            "Di depan sedang dibangun sebuah jalan baru."
        )
    ),

    Exercise(
        id = "u80_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu pasti bisa, semangat!",
        targetHanzi = "你 一定 可以， 加油！",
        targetPinyin = "Nǐ yídìng kěyǐ, jiāyóu!",
        wordChips = listOf("加油！:jiāyóu!", "可以，:kěyǐ,", "你:Nǐ", "一定:yídìng"),
        correctAnswer = "你,一定,可以，,加油！",
        illustrationRes = 0,
        audioToSpeak = "你一定可以，加油！"
    ),

    Exercise(
        id = "u80_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan ada sebuah pom bensin.",
        targetHanzi = "前面 有 一个 加油站。",
        targetPinyin = "Qiánmiàn yǒu yígè jiāyóuzhàn.",
        wordChips = listOf("加油站。:jiāyóuzhàn.", "前面:Qiánmiàn", "有:yǒu", "一个:yígè"),
        correctAnswer = "前面,有,一个,加油站。",
        audioToSpeak = "前面有一个加油站。"
    )
)

val bab80Stage2Part2Exercises = listOf(
    Exercise(
        id = "u80_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        targetTranslation = "Pom bensin / SPBU",
        correctAnswer = "Pom bensin / SPBU",
        audioToSpeak = "加油站",
        pictureOptions = listOf(
            PictureOption("u80_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u80_s2_p2_opt1_1", "Pom bensin / SPBU", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u80_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u80_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u80_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力气",
        targetPinyin = "lìqi",
        targetTranslation = "Tenaga fisik",
        correctAnswer = "Tenaga fisik",
        audioToSpeak = "力气",
        pictureOptions = listOf(
            PictureOption("u80_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u80_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u80_s2_p2_opt2_1", "Tenaga fisik", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u80_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加油",
        targetPinyin = "jiāyóu",
        targetTranslation = "Isi BBM / semangat",
        correctAnswer = "Isi BBM / semangat",
        audioToSpeak = "加油",
        pictureOptions = listOf(
            PictureOption("u80_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u80_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s2_p2_q3_pc1_opt1", "Isi BBM / semangat", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u80_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s2_p2_m3_1", "加油", "jiāyóu", "Isi BBM / semangat"),
            MatchPairItem("u80_s2_p2_m3_2", "加油站", "jiāyóuzhàn", "Pom bensin / SPBU"),
            MatchPairItem("u80_s2_p2_m3_3", "力气", "lìqi", "Tenaga fisik")
        )
    ),

    Exercise(
        id = "u80_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pom bensin / SPBU",
        sentenceWithBlank = "加油站 (________)",
        targetHanzi = "加油站",
        targetPinyin = "jiāyóuzhàn",
        correctAnswer = "jiayouzhan",
        keyboardKeys = listOf("j", "i", "a", "y", "o", "u", "z", "h", "n", "e", "g", "s"),
        audioToSpeak = "加油站"
    ),

    Exercise(
        id = "u80_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tenaga fisik",
        sentenceWithBlank = "力气 (________)",
        targetHanzi = "力气",
        targetPinyin = "lìqi",
        correctAnswer = "liqi",
        keyboardKeys = listOf("l", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "力气"
    ),

    Exercise(
        id = "u80_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 累得 没有 力气 走路 了。",
        targetPinyin = "Wǒ lèide méiyǒu lìqi zǒulù le.",
        targetTranslation = "Saya lelah sampai tidak punya tenaga untuk berjalan.",
        correctAnswer = "Saya lelah sampai tidak punya tenaga untuk berjalan.",
        audioToSpeak = "我累得没有力气走路了。",
        options = listOf(
            "Saya lelah sampai tidak punya tenaga untuk berjalan.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Ayah sedang memperbaiki sepeda.",
            "Dia bisa memperbaiki komputer."
        )
    ),

    Exercise(
        id = "u80_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "汽车 没油了， 去 加油站 加油。",
        targetPinyin = "Qìchē méiyóule, qù jiāyóuzhàn jiāyóu.",
        targetTranslation = "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
        correctAnswer = "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
        illustrationRes = 0,
        audioToSpeak = "汽车没油了，去加油站加油。",
        options = listOf(
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
            "Di depan sedang dibangun sebuah jalan baru.",
            "Udara di atas gunung sangat segar."
        )
    ),

    Exercise(
        id = "u80_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya lelah sampai tidak punya tenaga untuk berjalan.",
        targetHanzi = "我 累得 没有 力气 走路 了。",
        targetPinyin = "Wǒ lèide méiyǒu lìqi zǒulù le.",
        wordChips = listOf("了。:le.", "走路:zǒulù", "没有:méiyǒu", "累得:lèide", "我:Wǒ", "力气:lìqi"),
        correctAnswer = "我,累得,没有,力气,走路,了。",
        illustrationRes = 0,
        audioToSpeak = "我累得没有力气走路了。"
    ),

    Exercise(
        id = "u80_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
        targetHanzi = "汽车 没油了， 去 加油站 加油。",
        targetPinyin = "Qìchē méiyóule, qù jiāyóuzhàn jiāyóu.",
        wordChips = listOf("加油。:jiāyóu.", "加油站:jiāyóuzhàn", "去:qù", "没油了，:méiyóule,", "汽车:Qìchē"),
        correctAnswer = "汽车,没油了，,去,加油站,加油。",
        audioToSpeak = "汽车没油了，去加油站加油。"
    )
)
