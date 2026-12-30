package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage2Part1Exercises = listOf(
    Exercise(
        id = "u184_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我同意你的观点。",
        targetPinyin = "Wǒ tóngyì nǐ de guāndiǎn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "同意:tóngyì", "观点。:guāndiǎn.", "我:Wǒ", "的:de"),
        correctAnswer = "我,同意,你,的,观点。",
        audioToSpeak = "我同意你的观点。"
    ),
    Exercise(
        id = "u184_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书很有价值。",
        targetPinyin = "Zhèběn shū hěn yǒu jiàzhí.",
        targetTranslation = "Buku ini sangat bernilai.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("价值。:jiàzhí.", "这本:Zhèběn", "很:hěn", "有:yǒu", "书:shū"),
        correctAnswer = "这本,书,很,有,价值。",
        audioToSpeak = "这本书很有价值。"
    ),
    Exercise(
        id = "u184_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我同意你的观点。",
        targetPinyin = "Wǒ tóngyì nǐ de guāndiǎn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        sentenceWithBlank = "____ 同意 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "观点。:guāndiǎn.", "你:nǐ", "同意:tóngyì"),
        correctAnswer = "我,观点。",
        audioToSpeak = "我同意你的观点。"
    ),
    Exercise(
        id = "u184_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书很有价值。",
        targetPinyin = "Zhèběn shū hěn yǒu jiàzhí.",
        targetTranslation = "Buku ini sangat bernilai.",
        sentenceWithBlank = "____ 书 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "价值。:jiàzhí.", "很:hěn", "有:yǒu"),
        correctAnswer = "这本,价值。",
        audioToSpeak = "这本书很有价值。"
    ),
    Exercise(
        id = "u184_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观点",
        targetPinyin = "guāndiǎn",
        targetTranslation = "sudut pandang, pendapat",
        correctAnswer = "sudut pandang, pendapat",
        audioToSpeak = "观点",
        pictureOptions = listOf(
            PictureOption("u184_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s2_p1_opt1_1", "sudut pandang, pendapat", "", R.drawable.art_time_clock, true),
            PictureOption("u184_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u184_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        targetTranslation = "sudut, sudut pandang",
        correctAnswer = "sudut, sudut pandang",
        audioToSpeak = "角度",
        pictureOptions = listOf(
            PictureOption("u184_s2_p1_opt2_1", "sudut, sudut pandang", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u184_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u184_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价值",
        targetPinyin = "jiàzhí",
        targetTranslation = "nilai, harga",
        correctAnswer = "nilai, harga",
        audioToSpeak = "价值",
        pictureOptions = listOf(
            PictureOption("u184_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u184_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s2_p1_q3_pc1_opt3", "nilai, harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u184_s2_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u184_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s2_p1_m3_1", "观点", "guāndiǎn", "sudut pandang, pendapat"),
            MatchPairItem("u184_s2_p1_m3_2", "角度", "jiǎodù", "sudut, sudut pandang"),
            MatchPairItem("u184_s2_p1_m3_3", "价值", "jiàzhí", "nilai, harga")
        )
    ),

    Exercise(
        id = "u184_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut pandang, pendapat",
        sentenceWithBlank = "观点 (________)",
        targetHanzi = "观点",
        targetPinyin = "guāndiǎn",
        correctAnswer = "guandian",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "观点"
    ),

    Exercise(
        id = "u184_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut, sudut pandang",
        sentenceWithBlank = "角度 (________)",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        correctAnswer = "jiaodu",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "角度"
    ),

    Exercise(
        id = "u184_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 同意 你 的 观点。",
        targetPinyin = "Wǒ tóngyì nǐ de guāndiǎn.",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        correctAnswer = "Saya setuju dengan pendapatmu.",
        audioToSpeak = "我同意你的观点。",
        options = listOf(
            "Saya setuju dengan pendapatmu.",
            "Kita ganti sudut pandang dalam melihat masalah.",
            "Sudut pandang ini sangat masuk akal.",
            "Saya memberi jempol untukmu."
        )
    ),

    Exercise(
        id = "u184_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 很 有 价值。",
        targetPinyin = "Zhèběn shū hěn yǒu jiàzhí.",
        targetTranslation = "Buku ini sangat bernilai.",
        correctAnswer = "Buku ini sangat bernilai.",
        illustrationRes = 0,
        audioToSpeak = "这本书很有价值。",
        options = listOf(
            "Buku ini sangat bernilai.",
            "Manajer menyetujui rencana tersebut.",
            "Guru sudah menyetujui izin libur saya.",
            "Banyak orang menyukai foto ini."
        )
    ),

    Exercise(
        id = "u184_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setuju dengan pendapatmu.",
        targetHanzi = "我 同意 你 的 观点。",
        targetPinyin = "Wǒ tóngyì nǐ de guāndiǎn.",
        wordChips = listOf("你:nǐ", "同意:tóngyì", "观点。:guāndiǎn.", "我:Wǒ", "的:de"),
        correctAnswer = "我,同意,你,的,观点。",
        illustrationRes = 0,
        audioToSpeak = "我同意你的观点。"
    ),

    Exercise(
        id = "u184_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini sangat bernilai.",
        targetHanzi = "这本 书 很 有 价值。",
        targetPinyin = "Zhèběn shū hěn yǒu jiàzhí.",
        wordChips = listOf("价值。:jiàzhí.", "这本:Zhèběn", "很:hěn", "有:yǒu", "书:shū"),
        correctAnswer = "这本,书,很,有,价值。",
        audioToSpeak = "这本书很有价值。"
    )
)

val bab184Stage2Part2Exercises = listOf(
    Exercise(
        id = "u184_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        targetTranslation = "sudut, sudut pandang",
        correctAnswer = "sudut, sudut pandang",
        audioToSpeak = "角度",
        pictureOptions = listOf(
            PictureOption("u184_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s2_p2_opt1_1", "sudut, sudut pandang", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u184_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价值",
        targetPinyin = "jiàzhí",
        targetTranslation = "nilai, harga",
        correctAnswer = "nilai, harga",
        audioToSpeak = "价值",
        pictureOptions = listOf(
            PictureOption("u184_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u184_s2_p2_opt2_1", "nilai, harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u184_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u184_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观点",
        targetPinyin = "guāndiǎn",
        targetTranslation = "sudut pandang, pendapat",
        correctAnswer = "sudut pandang, pendapat",
        audioToSpeak = "观点",
        pictureOptions = listOf(
            PictureOption("u184_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s2_p2_q3_pc1_opt2", "sudut pandang, pendapat", "", R.drawable.art_time_clock, true),
            PictureOption("u184_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u184_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s2_p2_m3_1", "观点", "guāndiǎn", "sudut pandang, pendapat"),
            MatchPairItem("u184_s2_p2_m3_2", "角度", "jiǎodù", "sudut, sudut pandang"),
            MatchPairItem("u184_s2_p2_m3_3", "价值", "jiàzhí", "nilai, harga")
        )
    ),

    Exercise(
        id = "u184_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudut, sudut pandang",
        sentenceWithBlank = "角度 (________)",
        targetHanzi = "角度",
        targetPinyin = "jiǎodù",
        correctAnswer = "jiaodu",
        keyboardKeys = listOf("j", "i", "a", "o", "d", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "角度"
    ),

    Exercise(
        id = "u184_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai, harga",
        sentenceWithBlank = "价值 (________)",
        targetHanzi = "价值",
        targetPinyin = "jiàzhí",
        correctAnswer = "jiazhi",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "价值"
    ),

    Exercise(
        id = "u184_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 换 个 角度 看 问题。",
        targetPinyin = "Wǒmen huàn gè jiǎodù kàn wèntí.",
        targetTranslation = "Kita ganti sudut pandang dalam melihat masalah.",
        correctAnswer = "Kita ganti sudut pandang dalam melihat masalah.",
        audioToSpeak = "我们换个角度看问题。",
        options = listOf(
            "Kita ganti sudut pandang dalam melihat masalah.",
            "Sudut pandang ini sangat masuk akal.",
            "Saya memberi jempol untukmu.",
            "Manajer menyetujui rencana tersebut."
        )
    ),

    Exercise(
        id = "u184_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 观点 非常 有 道理。",
        targetPinyin = "Zhè gè guāndiǎn fēicháng yǒu dàolǐ.",
        targetTranslation = "Sudut pandang ini sangat masuk akal.",
        correctAnswer = "Sudut pandang ini sangat masuk akal.",
        illustrationRes = 0,
        audioToSpeak = "这个观点非常有道理。",
        options = listOf(
            "Sudut pandang ini sangat masuk akal.",
            "Guru sudah menyetujui izin libur saya.",
            "Banyak orang menyukai foto ini.",
            "Pertunjukan hari ini sangat sempurna."
        )
    ),

    Exercise(
        id = "u184_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita ganti sudut pandang dalam melihat masalah.",
        targetHanzi = "我们 换 个 角度 看 问题。",
        targetPinyin = "Wǒmen huàn gè jiǎodù kàn wèntí.",
        wordChips = listOf("问题。:wèntí.", "换:huàn", "角度:jiǎodù", "我们:Wǒmen", "个:gè", "看:kàn"),
        correctAnswer = "我们,换,个,角度,看,问题。",
        illustrationRes = 0,
        audioToSpeak = "我们换个角度看问题。"
    ),

    Exercise(
        id = "u184_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sudut pandang ini sangat masuk akal.",
        targetHanzi = "这 个 观点 非常 有 道理。",
        targetPinyin = "Zhè gè guāndiǎn fēicháng yǒu dàolǐ.",
        wordChips = listOf("非常:fēicháng", "这:Zhè", "道理。:dàolǐ.", "个:gè", "有:yǒu", "观点:guāndiǎn"),
        correctAnswer = "这,个,观点,非常,有,道理。",
        audioToSpeak = "这个观点非常有道理。"
    )
)
