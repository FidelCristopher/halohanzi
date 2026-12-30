package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage6Part1Exercises = listOf(
    Exercise(
        id = "u172_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间缩短了很多。",
        targetPinyin = "Shíjiān suōduǎn le hěnduō.",
        targetTranslation = "Waktunya sudah dipersingkat banyak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多。:hěnduō.", "缩短:suōduǎn", "时间:Shíjiān", "了:le"),
        correctAnswer = "时间,缩短,了,很多。",
        audioToSpeak = "时间缩短了很多。"
    ),
    Exercise(
        id = "u172_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是新的模式。",
        targetPinyin = "Zhè shì xīnde móshì.",
        targetTranslation = "Ini adalah pola yang baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "模式。:móshì.", "新的:xīnde", "这:Zhè"),
        correctAnswer = "这,是,新的,模式。",
        audioToSpeak = "这是新的模式。"
    ),
    Exercise(
        id = "u172_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间缩短了很多。",
        targetPinyin = "Shíjiān suōduǎn le hěnduō.",
        targetTranslation = "Waktunya sudah dipersingkat banyak.",
        sentenceWithBlank = "____ 缩短 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "很多。:hěnduō.", "缩短:suōduǎn", "了:le"),
        correctAnswer = "时间,很多。",
        audioToSpeak = "时间缩短了很多。"
    ),
    Exercise(
        id = "u172_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是新的模式。",
        targetPinyin = "Zhè shì xīnde móshì.",
        targetTranslation = "Ini adalah pola yang baru.",
        sentenceWithBlank = "____ 是 新的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "模式。:móshì.", "是:shì", "新的:xīnde"),
        correctAnswer = "这,模式。",
        audioToSpeak = "这是新的模式。"
    ),
    Exercise(
        id = "u172_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联合",
        targetPinyin = "liánhé",
        targetTranslation = "Bersatu / gabungan",
        correctAnswer = "Bersatu / gabungan",
        audioToSpeak = "联合",
        pictureOptions = listOf(
            PictureOption("u172_s6_p1_opt1_1", "Bersatu / gabungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u172_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u172_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        targetTranslation = "Pola / mode",
        correctAnswer = "Pola / mode",
        audioToSpeak = "模式",
        pictureOptions = listOf(
            PictureOption("u172_s6_p1_opt2_1", "Pola / mode", "", R.drawable.art_rel_couple, true),
            PictureOption("u172_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u172_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u172_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩短",
        targetPinyin = "suōduǎn",
        targetTranslation = "Mempersingkat",
        correctAnswer = "Mempersingkat",
        audioToSpeak = "缩短",
        pictureOptions = listOf(
            PictureOption("u172_s6_p1_q3_pc1_opt2", "Mempersingkat", "", R.drawable.art_fam_home, true),
            PictureOption("u172_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s6_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u172_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s6_p1_m3_1", "联合", "liánhé", "Bersatu / gabungan"),
            MatchPairItem("u172_s6_p1_m3_2", "模式", "móshì", "Pola / mode"),
            MatchPairItem("u172_s6_p1_m3_3", "缩短", "suōduǎn", "Mempersingkat")
        )
    ),

    Exercise(
        id = "u172_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersatu / gabungan",
        sentenceWithBlank = "联合 (________)",
        targetHanzi = "联合",
        targetPinyin = "liánhé",
        correctAnswer = "lianhe",
        keyboardKeys = listOf("l", "i", "a", "n", "h", "e", "o", "u", "g", "s", "t", "m"),
        audioToSpeak = "联合"
    ),

    Exercise(
        id = "u172_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola / mode",
        sentenceWithBlank = "模式 (________)",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        correctAnswer = "moshi",
        keyboardKeys = listOf("m", "o", "s", "h", "i", "a", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "模式"
    ),

    Exercise(
        id = "u172_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 缩短 了 很多。",
        targetPinyin = "Shíjiān suōduǎn le hěnduō.",
        targetTranslation = "Waktunya sudah dipersingkat banyak.",
        correctAnswer = "Waktunya sudah dipersingkat banyak.",
        audioToSpeak = "时间缩短了很多。",
        options = listOf(
            "Waktunya sudah dipersingkat banyak.",
            "Semua orang memanggilnya guru.",
            "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
            "Pidatonya sederhana sekaligus jelas."
        )
    ),

    Exercise(
        id = "u172_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 新的 模式。",
        targetPinyin = "Zhè shì xīnde móshì.",
        targetTranslation = "Ini adalah pola yang baru.",
        correctAnswer = "Ini adalah pola yang baru.",
        illustrationRes = 0,
        audioToSpeak = "这是新的模式。",
        options = listOf(
            "Ini adalah pola yang baru.",
            "Waktunya sudah dipersingkat banyak.",
            "Dua perusahaan bergabung mengadakan acara.",
            "Kereta baru mempersingkat waktu di perjalanan."
        )
    ),

    Exercise(
        id = "u172_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktunya sudah dipersingkat banyak.",
        targetHanzi = "时间 缩短 了 很多。",
        targetPinyin = "Shíjiān suōduǎn le hěnduō.",
        wordChips = listOf("很多。:hěnduō.", "缩短:suōduǎn", "时间:Shíjiān", "了:le"),
        correctAnswer = "时间,缩短,了,很多。",
        illustrationRes = 0,
        audioToSpeak = "时间缩短了很多。"
    ),

    Exercise(
        id = "u172_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah pola yang baru.",
        targetHanzi = "这 是 新的 模式。",
        targetPinyin = "Zhè shì xīnde móshì.",
        wordChips = listOf("是:shì", "模式。:móshì.", "新的:xīnde", "这:Zhè"),
        correctAnswer = "这,是,新的,模式。",
        audioToSpeak = "这是新的模式。"
    )
)

val bab172Stage6Part2Exercises = listOf(
    Exercise(
        id = "u172_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        targetTranslation = "Pola / mode",
        correctAnswer = "Pola / mode",
        audioToSpeak = "模式",
        pictureOptions = listOf(
            PictureOption("u172_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s6_p2_opt1_1", "Pola / mode", "", R.drawable.art_med_healthy, true),
            PictureOption("u172_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u172_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩短",
        targetPinyin = "suōduǎn",
        targetTranslation = "Mempersingkat",
        correctAnswer = "Mempersingkat",
        audioToSpeak = "缩短",
        pictureOptions = listOf(
            PictureOption("u172_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s6_p2_opt2_1", "Mempersingkat", "", R.drawable.art_fam_home, true),
            PictureOption("u172_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u172_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联合",
        targetPinyin = "liánhé",
        targetTranslation = "Bersatu / gabungan",
        correctAnswer = "Bersatu / gabungan",
        audioToSpeak = "联合",
        pictureOptions = listOf(
            PictureOption("u172_s6_p2_q3_pc1_opt4", "Bersatu / gabungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u172_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u172_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u172_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s6_p2_m3_1", "联合", "liánhé", "Bersatu / gabungan"),
            MatchPairItem("u172_s6_p2_m3_2", "模式", "móshì", "Pola / mode"),
            MatchPairItem("u172_s6_p2_m3_3", "缩短", "suōduǎn", "Mempersingkat")
        )
    ),

    Exercise(
        id = "u172_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola / mode",
        sentenceWithBlank = "模式 (________)",
        targetHanzi = "模式",
        targetPinyin = "móshì",
        correctAnswer = "moshi",
        keyboardKeys = listOf("m", "o", "s", "h", "i", "a", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "模式"
    ),

    Exercise(
        id = "u172_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempersingkat",
        sentenceWithBlank = "缩短 (________)",
        targetHanzi = "缩短",
        targetPinyin = "suōduǎn",
        correctAnswer = "suoduan",
        keyboardKeys = listOf("s", "u", "o", "d", "a", "n", "e", "i", "g", "h", "t", "l"),
        audioToSpeak = "缩短"
    ),

    Exercise(
        id = "u172_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两家 公司 联合 办 了 活动。",
        targetPinyin = "Liǎngjiā gōngsī liánhé bàn le huódòng.",
        targetTranslation = "Dua perusahaan bergabung mengadakan acara.",
        correctAnswer = "Dua perusahaan bergabung mengadakan acara.",
        audioToSpeak = "两家公司联合办了活动。",
        options = listOf(
            "Dua perusahaan bergabung mengadakan acara.",
            "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
            "Pidatonya sederhana sekaligus jelas.",
            "Saya suka musik modern."
        )
    ),

    Exercise(
        id = "u172_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 火车 缩短 了 路上 的时间。",
        targetPinyin = "Xīn huǒchē suōduǎn le lùshang deshíjiān.",
        targetTranslation = "Kereta baru mempersingkat waktu di perjalanan.",
        correctAnswer = "Kereta baru mempersingkat waktu di perjalanan.",
        illustrationRes = 0,
        audioToSpeak = "新火车缩短了路上的时间。",
        options = listOf(
            "Kereta baru mempersingkat waktu di perjalanan.",
            "Ini adalah pola yang baru.",
            "Dua perusahaan bergabung mengadakan acara.",
            "Saya pergi ke rumah sakit untuk mendaftar."
        )
    ),

    Exercise(
        id = "u172_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua perusahaan bergabung mengadakan acara.",
        targetHanzi = "两家 公司 联合 办 了 活动。",
        targetPinyin = "Liǎngjiā gōngsī liánhé bàn le huódòng.",
        wordChips = listOf("公司:gōngsī", "两家:Liǎngjiā", "联合:liánhé", "办:bàn", "了:le", "活动。:huódòng."),
        correctAnswer = "两家,公司,联合,办,了,活动。",
        illustrationRes = 0,
        audioToSpeak = "两家公司联合办了活动。"
    ),

    Exercise(
        id = "u172_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta baru mempersingkat waktu di perjalanan.",
        targetHanzi = "新 火车 缩短 了 路上 的时间。",
        targetPinyin = "Xīn huǒchē suōduǎn le lùshang deshíjiān.",
        wordChips = listOf("火车:huǒchē", "的时间。:deshíjiān.", "新:Xīn", "路上:lùshang", "缩短:suōduǎn", "了:le"),
        correctAnswer = "新,火车,缩短,了,路上,的时间。",
        audioToSpeak = "新火车缩短了路上的时间。"
    )
)
