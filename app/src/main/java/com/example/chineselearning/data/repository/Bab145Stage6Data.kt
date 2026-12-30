package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage6Part1Exercises = listOf(
    Exercise(
        id = "u145_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面有响声。",
        targetPinyin = "Wàimiàn yǒu xiǎngshēng.",
        targetTranslation = "Di luar ada suara bunyi.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("响声。:xiǎngshēng.", "外面:Wàimiàn", "有:yǒu"),
        correctAnswer = "外面,有,响声。",
        audioToSpeak = "外面有响声。"
    ),
    Exercise(
        id = "u145_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里太闹了。",
        targetPinyin = "Zhèlǐ tài nào le.",
        targetTranslation = "Di sini terlalu berisik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "闹:nào", "这里:Zhèlǐ", "太:tài"),
        correctAnswer = "这里,太,闹,了。",
        audioToSpeak = "这里太闹了。"
    ),
    Exercise(
        id = "u145_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面有响声。",
        targetPinyin = "Wàimiàn yǒu xiǎngshēng.",
        targetTranslation = "Di luar ada suara bunyi.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "响声。:xiǎngshēng.", "有:yǒu", "了。:le."),
        correctAnswer = "外面,响声。",
        audioToSpeak = "外面有响声。"
    ),
    Exercise(
        id = "u145_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里太闹了。",
        targetPinyin = "Zhèlǐ tài nào le.",
        targetTranslation = "Di sini terlalu berisik.",
        sentenceWithBlank = "____ 太 闹 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "了。:le.", "闹:nào", "太:tài"),
        correctAnswer = "这里,了。",
        audioToSpeak = "这里太闹了。"
    ),
    Exercise(
        id = "u145_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响声",
        targetPinyin = "xiǎngshēng",
        targetTranslation = "bunyi, suara",
        correctAnswer = "bunyi, suara",
        audioToSpeak = "响声",
        pictureOptions = listOf(
            PictureOption("u145_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u145_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u145_s6_p1_opt1_1", "bunyi, suara", "", R.drawable.art_body_ear, true),
            PictureOption("u145_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u145_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        targetTranslation = "volume suara",
        correctAnswer = "volume suara",
        audioToSpeak = "音量",
        pictureOptions = listOf(
            PictureOption("u145_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s6_p1_opt2_1", "volume suara", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u145_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹",
        targetPinyin = "nào",
        targetTranslation = "berisik, ramai",
        correctAnswer = "berisik, ramai",
        audioToSpeak = "闹",
        pictureOptions = listOf(
            PictureOption("u145_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s6_p1_q3_pc1_opt2", "berisik, ramai", "", R.drawable.art_social_party, true),
            PictureOption("u145_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u145_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u145_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s6_p1_m3_1", "响声", "xiǎngshēng", "bunyi, suara"),
            MatchPairItem("u145_s6_p1_m3_2", "音量", "yīnliàng", "volume suara"),
            MatchPairItem("u145_s6_p1_m3_3", "闹", "nào", "berisik, ramai")
        )
    ),

    Exercise(
        id = "u145_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunyi, suara",
        sentenceWithBlank = "响声 (________)",
        targetHanzi = "响声",
        targetPinyin = "xiǎngshēng",
        correctAnswer = "xiangsheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "e", "o", "u", "t", "l"),
        audioToSpeak = "响声"
    ),

    Exercise(
        id = "u145_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume suara",
        sentenceWithBlank = "音量 (________)",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        correctAnswer = "yinliang",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "音量"
    ),

    Exercise(
        id = "u145_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 有 响声。",
        targetPinyin = "Wàimiàn yǒu xiǎngshēng.",
        targetTranslation = "Di luar ada suara bunyi.",
        correctAnswer = "Di luar ada suara bunyi.",
        audioToSpeak = "外面有响声。",
        options = listOf(
            "Di luar ada suara bunyi.",
            "Rona wajahmu hari ini kurang baik.",
            "Dia suka memakai jaket berwarna abu-abu.",
            "Setelah beristirahat rona wajahnya membaik."
        )
    ),

    Exercise(
        id = "u145_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 太 闹 了。",
        targetPinyin = "Zhèlǐ tài nào le.",
        targetTranslation = "Di sini terlalu berisik.",
        correctAnswer = "Di sini terlalu berisik.",
        illustrationRes = 0,
        audioToSpeak = "这里太闹了。",
        options = listOf(
            "Di sini terlalu berisik.",
            "Di luar ada suara bunyi.",
            "Tolong kecilkan volume suara televisi.",
            "Dari luar kamar tiba-tiba terdengar suara bunyi."
        )
    ),

    Exercise(
        id = "u145_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar ada suara bunyi.",
        targetHanzi = "外面 有 响声。",
        targetPinyin = "Wàimiàn yǒu xiǎngshēng.",
        wordChips = listOf("响声。:xiǎngshēng.", "外面:Wàimiàn", "有:yǒu"),
        correctAnswer = "外面,有,响声。",
        illustrationRes = 0,
        audioToSpeak = "外面有响声。"
    ),

    Exercise(
        id = "u145_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini terlalu berisik.",
        targetHanzi = "这里 太 闹 了。",
        targetPinyin = "Zhèlǐ tài nào le.",
        wordChips = listOf("了。:le.", "闹:nào", "这里:Zhèlǐ", "太:tài"),
        correctAnswer = "这里,太,闹,了。",
        audioToSpeak = "这里太闹了。"
    )
)

val bab145Stage6Part2Exercises = listOf(
    Exercise(
        id = "u145_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        targetTranslation = "volume suara",
        correctAnswer = "volume suara",
        audioToSpeak = "音量",
        pictureOptions = listOf(
            PictureOption("u145_s6_p2_opt1_1", "volume suara", "", R.drawable.art_body_ear, true),
            PictureOption("u145_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u145_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹",
        targetPinyin = "nào",
        targetTranslation = "berisik, ramai",
        correctAnswer = "berisik, ramai",
        audioToSpeak = "闹",
        pictureOptions = listOf(
            PictureOption("u145_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u145_s6_p2_opt2_1", "berisik, ramai", "", R.drawable.art_social_party, true),
            PictureOption("u145_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u145_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响声",
        targetPinyin = "xiǎngshēng",
        targetTranslation = "bunyi, suara",
        correctAnswer = "bunyi, suara",
        audioToSpeak = "响声",
        pictureOptions = listOf(
            PictureOption("u145_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u145_s6_p2_q3_pc1_opt3", "bunyi, suara", "", R.drawable.art_body_ear, true),
            PictureOption("u145_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u145_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s6_p2_m3_1", "响声", "xiǎngshēng", "bunyi, suara"),
            MatchPairItem("u145_s6_p2_m3_2", "音量", "yīnliàng", "volume suara"),
            MatchPairItem("u145_s6_p2_m3_3", "闹", "nào", "berisik, ramai")
        )
    ),

    Exercise(
        id = "u145_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume suara",
        sentenceWithBlank = "音量 (________)",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        correctAnswer = "yinliang",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "音量"
    ),

    Exercise(
        id = "u145_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berisik, ramai",
        sentenceWithBlank = "闹 (________)",
        targetHanzi = "闹",
        targetPinyin = "nào",
        correctAnswer = "nao",
        keyboardKeys = listOf("n", "a", "o", "e", "i", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "闹"
    ),

    Exercise(
        id = "u145_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 电视 音量 调 小。",
        targetPinyin = "Qǐng bǎ diànshì yīnliàng tiáo xiǎo.",
        targetTranslation = "Tolong kecilkan volume suara televisi.",
        correctAnswer = "Tolong kecilkan volume suara televisi.",
        audioToSpeak = "请把电视音量调小。",
        options = listOf(
            "Tolong kecilkan volume suara televisi.",
            "Dia suka memakai jaket berwarna abu-abu.",
            "Setelah beristirahat rona wajahnya membaik.",
            "Ini adalah foto berwarna."
        )
    ),

    Exercise(
        id = "u145_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 外 突然 传来 一阵 响声。",
        targetPinyin = "Fángjiān wài tūrán chuánlái yīzhèn xiǎngshēng.",
        targetTranslation = "Dari luar kamar tiba-tiba terdengar suara bunyi.",
        correctAnswer = "Dari luar kamar tiba-tiba terdengar suara bunyi.",
        illustrationRes = 0,
        audioToSpeak = "房间外突然传来一阵响声。",
        options = listOf(
            "Dari luar kamar tiba-tiba terdengar suara bunyi.",
            "Di sini terlalu berisik.",
            "Tolong kecilkan volume suara televisi.",
            "Kucing kecil bersembunyi di belakang pintu."
        )
    ),

    Exercise(
        id = "u145_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kecilkan volume suara televisi.",
        targetHanzi = "请 把 电视 音量 调 小。",
        targetPinyin = "Qǐng bǎ diànshì yīnliàng tiáo xiǎo.",
        wordChips = listOf("电视:diànshì", "小。:xiǎo.", "音量:yīnliàng", "调:tiáo", "请:Qǐng", "把:bǎ"),
        correctAnswer = "请,把,电视,音量,调,小。",
        illustrationRes = 0,
        audioToSpeak = "请把电视音量调小。"
    ),

    Exercise(
        id = "u145_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari luar kamar tiba-tiba terdengar suara bunyi.",
        targetHanzi = "房间 外 突然 传来 一阵 响声。",
        targetPinyin = "Fángjiān wài tūrán chuánlái yīzhèn xiǎngshēng.",
        wordChips = listOf("响声。:xiǎngshēng.", "外:wài", "传来:chuánlái", "一阵:yīzhèn", "突然:tūrán", "房间:Fángjiān"),
        correctAnswer = "房间,外,突然,传来,一阵,响声。",
        audioToSpeak = "房间外突然传来一阵响声。"
    )
)
