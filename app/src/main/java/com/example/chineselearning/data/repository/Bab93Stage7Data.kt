package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage7Part1Exercises = listOf(
    Exercise(
        id = "u93_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我跑得不如他。",
        targetPinyin = "Wǒ pǎo de bùrú tā.",
        targetTranslation = "Lari saya tidak secepat dia.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他。:tā.", "不如:bùrú", "跑:pǎo", "得:de", "我:Wǒ"),
        correctAnswer = "我,跑,得,不如,他。",
        audioToSpeak = "我跑得不如他。"
    ),
    Exercise(
        id = "u93_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事引起大家注意。",
        targetPinyin = "Zhè jiànshì yǐnqǐ dàjiā zhùyì.",
        targetTranslation = "Hal ini menarik perhatian semua orang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("注意。:zhùyì.", "这:Zhè", "件事:jiànshì", "引起:yǐnqǐ", "大家:dàjiā"),
        correctAnswer = "这,件事,引起,大家,注意。",
        audioToSpeak = "这件事引起大家注意。"
    ),
    Exercise(
        id = "u93_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我跑得不如他。",
        targetPinyin = "Wǒ pǎo de bùrú tā.",
        targetTranslation = "Lari saya tidak secepat dia.",
        sentenceWithBlank = "____ 跑 得 不如 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "他。:tā.", "不如:bùrú", "跑:pǎo"),
        correctAnswer = "我,他。",
        audioToSpeak = "我跑得不如他。"
    ),
    Exercise(
        id = "u93_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事引起大家注意。",
        targetPinyin = "Zhè jiànshì yǐnqǐ dàjiā zhùyì.",
        targetTranslation = "Hal ini menarik perhatian semua orang.",
        sentenceWithBlank = "____ 件事 引起 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "注意。:zhùyì.", "件事:jiànshì", "引起:yǐnqǐ"),
        correctAnswer = "这,注意。",
        audioToSpeak = "这件事引起大家注意。"
    ),
    Exercise(
        id = "u93_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不如",
        targetPinyin = "bùrú",
        targetTranslation = "Tidak sebaik / lebih baik",
        correctAnswer = "Tidak sebaik / lebih baik",
        audioToSpeak = "不如",
        pictureOptions = listOf(
            PictureOption("u93_s7_p1_opt1_1", "Tidak sebaik / lebih baik", "", R.drawable.art_digi_internet, true),
            PictureOption("u93_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u93_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        targetTranslation = "Menimbulkan / menarik",
        correctAnswer = "Menimbulkan / menarik",
        audioToSpeak = "引起",
        pictureOptions = listOf(
            PictureOption("u93_s7_p1_opt2_1", "Menimbulkan / menarik", "", R.drawable.art_trans_go, true),
            PictureOption("u93_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u93_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u93_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s7_p1_m3_1", "不如", "bùrú", "Tidak sebaik / lebih baik"),
            MatchPairItem("u93_s7_p1_m3_2", "引起", "yǐnqǐ", "Menimbulkan / menarik")
        )
    ),

    Exercise(
        id = "u93_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak sebaik / lebih baik",
        sentenceWithBlank = "不如 (________)",
        targetHanzi = "不如",
        targetPinyin = "bùrú",
        correctAnswer = "buru",
        keyboardKeys = listOf("b", "u", "r", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不如"
    ),

    Exercise(
        id = "u93_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menimbulkan / menarik",
        sentenceWithBlank = "引起 (________)",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        correctAnswer = "yinqi",
        keyboardKeys = listOf("y", "i", "n", "q", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引起"
    ),

    Exercise(
        id = "u93_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 跑 得 不如 他。",
        targetPinyin = "Wǒ pǎo de bùrú tā.",
        targetTranslation = "Lari saya tidak secepat dia.",
        correctAnswer = "Lari saya tidak secepat dia.",
        audioToSpeak = "我跑得不如他。",
        options = listOf(
            "Lari saya tidak secepat dia.",
            "Perjalanan kali ini meninggalkan kesan baik.",
            "Saya percaya diri pada diri sendiri.",
            "Pertama-tama kita harus bersiap dengan baik."
        )
    ),

    Exercise(
        id = "u93_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件事 引起 大家 注意。",
        targetPinyin = "Zhè jiànshì yǐnqǐ dàjiā zhùyì.",
        targetTranslation = "Hal ini menarik perhatian semua orang.",
        correctAnswer = "Hal ini menarik perhatian semua orang.",
        illustrationRes = 0,
        audioToSpeak = "这件事引起大家注意。",
        options = listOf(
            "Hal ini menarik perhatian semua orang.",
            "Kalau sakit harus cepat periksa ke dokter.",
            "Lari saya tidak secepat dia.",
            "Naik mobil tidak secepat jalan kaki."
        )
    ),

    Exercise(
        id = "u93_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lari saya tidak secepat dia.",
        targetHanzi = "我 跑 得 不如 他。",
        targetPinyin = "Wǒ pǎo de bùrú tā.",
        wordChips = listOf("他。:tā.", "不如:bùrú", "跑:pǎo", "得:de", "我:Wǒ"),
        correctAnswer = "我,跑,得,不如,他。",
        illustrationRes = 0,
        audioToSpeak = "我跑得不如他。"
    ),

    Exercise(
        id = "u93_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal ini menarik perhatian semua orang.",
        targetHanzi = "这 件事 引起 大家 注意。",
        targetPinyin = "Zhè jiànshì yǐnqǐ dàjiā zhùyì.",
        wordChips = listOf("注意。:zhùyì.", "这:Zhè", "件事:jiànshì", "引起:yǐnqǐ", "大家:dàjiā"),
        correctAnswer = "这,件事,引起,大家,注意。",
        audioToSpeak = "这件事引起大家注意。"
    )
)

val bab93Stage7Part2Exercises = listOf(
    Exercise(
        id = "u93_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        targetTranslation = "Menimbulkan / menarik",
        correctAnswer = "Menimbulkan / menarik",
        audioToSpeak = "引起",
        pictureOptions = listOf(
            PictureOption("u93_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u93_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s7_p2_opt1_1", "Menimbulkan / menarik", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u93_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不如",
        targetPinyin = "bùrú",
        targetTranslation = "Tidak sebaik / lebih baik",
        correctAnswer = "Tidak sebaik / lebih baik",
        audioToSpeak = "不如",
        pictureOptions = listOf(
            PictureOption("u93_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s7_p2_q2_pc1_opt1", "Tidak sebaik / lebih baik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u93_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s7_p2_m2_1", "不如", "bùrú", "Tidak sebaik / lebih baik"),
            MatchPairItem("u93_s7_p2_m2_2", "引起", "yǐnqǐ", "Menimbulkan / menarik")
        )
    ),

    Exercise(
        id = "u93_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menimbulkan / menarik",
        sentenceWithBlank = "引起 (________)",
        targetHanzi = "引起",
        targetPinyin = "yǐnqǐ",
        correctAnswer = "yinqi",
        keyboardKeys = listOf("y", "i", "n", "q", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引起"
    ),

    Exercise(
        id = "u93_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 车 不如 走路 快。",
        targetPinyin = "Zuò chē bùrú zǒulù kuài.",
        targetTranslation = "Naik mobil tidak secepat jalan kaki.",
        correctAnswer = "Naik mobil tidak secepat jalan kaki.",
        audioToSpeak = "坐车不如走路快。",
        options = listOf(
            "Naik mobil tidak secepat jalan kaki.",
            "Saya percaya diri pada diri sendiri.",
            "Pertama-tama kita harus bersiap dengan baik.",
            "Ini adalah pengalaman yang tak terlupakan."
        )
    ),

    Exercise(
        id = "u93_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大 风 引起 了 很多 问题。",
        targetPinyin = "Dà fēng yǐnqǐ le hěnduō wèntí.",
        targetTranslation = "Angin kencang menimbulkan banyak masalah.",
        correctAnswer = "Angin kencang menimbulkan banyak masalah.",
        illustrationRes = 0,
        audioToSpeak = "大风引起了很多问题。",
        options = listOf(
            "Angin kencang menimbulkan banyak masalah.",
            "Lari saya tidak secepat dia.",
            "Hal ini menarik perhatian semua orang.",
            "Naik mobil tidak secepat jalan kaki."
        )
    ),

    Exercise(
        id = "u93_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik mobil tidak secepat jalan kaki.",
        targetHanzi = "坐 车 不如 走路 快。",
        targetPinyin = "Zuò chē bùrú zǒulù kuài.",
        wordChips = listOf("走路:zǒulù", "坐:Zuò", "车:chē", "快。:kuài.", "不如:bùrú"),
        correctAnswer = "坐,车,不如,走路,快。",
        illustrationRes = 0,
        audioToSpeak = "坐车不如走路快。"
    ),

    Exercise(
        id = "u93_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin kencang menimbulkan banyak masalah.",
        targetHanzi = "大 风 引起 了 很多 问题。",
        targetPinyin = "Dà fēng yǐnqǐ le hěnduō wèntí.",
        wordChips = listOf("问题。:wèntí.", "了:le", "风:fēng", "大:Dà", "很多:hěnduō", "引起:yǐnqǐ"),
        correctAnswer = "大,风,引起,了,很多,问题。",
        audioToSpeak = "大风引起了很多问题。"
    )
)
