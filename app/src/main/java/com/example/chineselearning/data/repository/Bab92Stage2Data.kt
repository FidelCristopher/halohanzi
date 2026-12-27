package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage2Part1Exercises = listOf(
    Exercise(
        id = "u92_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小说",
        targetPinyin = "xiǎoshuō",
        targetTranslation = "Novel / fiksi",
        correctAnswer = "Novel / fiksi",
        audioToSpeak = "小说",
        pictureOptions = listOf(
            PictureOption("u92_s2_p1_opt1_1", "Novel / fiksi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u92_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u92_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u92_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        targetTranslation = "Pandangan / pendapat",
        correctAnswer = "Pandangan / pendapat",
        audioToSpeak = "看法",
        pictureOptions = listOf(
            PictureOption("u92_s2_p1_opt2_1", "Pandangan / pendapat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u92_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u92_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u92_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u92_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p1_m3_1", "小说", "xiǎoshuō", "Novel / fiksi"),
            MatchPairItem("u92_s2_p1_m3_2", "看法", "kànfǎ", "Pandangan / pendapat"),
            MatchPairItem("u92_s2_p1_m3_3", "自学", "zìxué", "Belajar otodidak")
        )
    ),

    Exercise(
        id = "u92_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Novel / fiksi",
        sentenceWithBlank = "小说 (________)",
        targetHanzi = "小说",
        targetPinyin = "xiǎoshuō",
        correctAnswer = "xiaoshuo",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "小说"
    ),

    Exercise(
        id = "u92_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pandangan / pendapat",
        sentenceWithBlank = "看法 (________)",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        correctAnswer = "kanfa",
        keyboardKeys = listOf("k", "a", "n", "f", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "看法"
    ),

    Exercise(
        id = "u92_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 看 小说。",
        targetPinyin = "Wǒ xǐhuan kàn xiǎoshuō.",
        targetTranslation = "Saya suka membaca novel.",
        correctAnswer = "Saya suka membaca novel.",
        audioToSpeak = "我喜欢看小说。",
        options = listOf(
            "Saya suka membaca novel.",
            "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
            "Apa pendapatmu tentang novel itu?",
            "Dia bisa bermain piano."
        )
    ),

    Exercise(
        id = "u92_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 有 什么 看法？",
        targetPinyin = "Nǐ yǒu shénme kànfǎ?",
        targetTranslation = "Apa pendapatmu?",
        correctAnswer = "Apa pendapatmu?",
        illustrationRes = 0,
        audioToSpeak = "你有什么看法？",
        options = listOf(
            "Apa pendapatmu?",
            "Kakak laki-laki menggandeng saya.",
            "Mari kita bersama-sama mengangkat meja ini.",
            "Tolong bantu saya menarik pintu hingga terbuka."
        )
    ),

    Exercise(
        id = "u92_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka membaca novel.",
        targetHanzi = "我 喜欢 看 小说。",
        targetPinyin = "Wǒ xǐhuan kàn xiǎoshuō.",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "看:kàn", "小说。:xiǎoshuō."),
        correctAnswer = "我,喜欢,看,小说。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢看小说。"
    ),

    Exercise(
        id = "u92_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa pendapatmu?",
        targetHanzi = "你 有 什么 看法？",
        targetPinyin = "Nǐ yǒu shénme kànfǎ?",
        wordChips = listOf("你:Nǐ", "有:yǒu", "什么:shénme", "看法？:kànfǎ?"),
        correctAnswer = "你,有,什么,看法？",
        audioToSpeak = "你有什么看法？"
    )
)

val bab92Stage2Part2Exercises = listOf(
    Exercise(
        id = "u92_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        targetTranslation = "Pandangan / pendapat",
        correctAnswer = "Pandangan / pendapat",
        audioToSpeak = "看法",
        pictureOptions = listOf(
            PictureOption("u92_s2_p2_opt1_1", "Pandangan / pendapat", "", R.drawable.art_etq_gift, true),
            PictureOption("u92_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u92_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u92_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u92_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自学",
        targetPinyin = "zìxué",
        targetTranslation = "Belajar otodidak",
        correctAnswer = "Belajar otodidak",
        audioToSpeak = "自学",
        pictureOptions = listOf(
            PictureOption("u92_s2_p2_opt2_1", "Belajar otodidak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u92_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u92_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u92_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s2_p2_m3_1", "小说", "xiǎoshuō", "Novel / fiksi"),
            MatchPairItem("u92_s2_p2_m3_2", "看法", "kànfǎ", "Pandangan / pendapat"),
            MatchPairItem("u92_s2_p2_m3_3", "自学", "zìxué", "Belajar otodidak")
        )
    ),

    Exercise(
        id = "u92_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pandangan / pendapat",
        sentenceWithBlank = "看法 (________)",
        targetHanzi = "看法",
        targetPinyin = "kànfǎ",
        correctAnswer = "kanfa",
        keyboardKeys = listOf("k", "a", "n", "f", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "看法"
    ),

    Exercise(
        id = "u92_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Belajar otodidak",
        sentenceWithBlank = "自学 (________)",
        targetHanzi = "自学",
        targetPinyin = "zìxué",
        correctAnswer = "zixue",
        keyboardKeys = listOf("z", "i", "x", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "自学"
    ),

    Exercise(
        id = "u92_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 在 家 自学 汉语。",
        targetPinyin = "Dìdi zài jiā zìxué Hànyǔ.",
        targetTranslation = "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
        correctAnswer = "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
        audioToSpeak = "弟弟在家自学汉语。",
        options = listOf(
            "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
            "Apa pendapatmu tentang novel itu?",
            "Dia bisa bermain piano.",
            "Kakak laki-laki menggandeng saya."
        )
    ),

    Exercise(
        id = "u92_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 对 小说 有 什么 看法？",
        targetPinyin = "Nǐ duì xiǎoshuō yǒu shénme kànfǎ?",
        targetTranslation = "Apa pendapatmu tentang novel itu?",
        correctAnswer = "Apa pendapatmu tentang novel itu?",
        illustrationRes = 0,
        audioToSpeak = "你对小说有什么看法？",
        options = listOf(
            "Apa pendapatmu tentang novel itu?",
            "Mari kita bersama-sama mengangkat meja ini.",
            "Tolong bantu saya menarik pintu hingga terbuka.",
            "Kakak laki-laki pergi bekerja paruh waktu di akhir pekan."
        )
    ),

    Exercise(
        id = "u92_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.",
        targetHanzi = "弟弟 在 家 自学 汉语。",
        targetPinyin = "Dìdi zài jiā zìxué Hànyǔ.",
        wordChips = listOf("弟弟:Dìdi", "在:zài", "家:jiā", "自学:zìxué", "汉语。:Hànyǔ."),
        correctAnswer = "弟弟,在,家,自学,汉语。",
        illustrationRes = 0,
        audioToSpeak = "弟弟在家自学汉语。"
    ),

    Exercise(
        id = "u92_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa pendapatmu tentang novel itu?",
        targetHanzi = "你 对 小说 有 什么 看法？",
        targetPinyin = "Nǐ duì xiǎoshuō yǒu shénme kànfǎ?",
        wordChips = listOf("你:Nǐ", "对:duì", "小说:xiǎoshuō", "有:yǒu", "什么:shénme", "看法？:kànfǎ?"),
        correctAnswer = "你,对,小说,有,什么,看法？",
        audioToSpeak = "你对小说有什么看法？"
    )
)
