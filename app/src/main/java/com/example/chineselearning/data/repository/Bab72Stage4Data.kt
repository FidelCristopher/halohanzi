package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage4Part1Exercises = listOf(
    Exercise(
        id = "u72_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请进入会议室。",
        targetPinyin = "Qǐng jìnrù huìyìshì.",
        targetTranslation = "Silakan masuk ke ruang rapat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "会议室。:huìyìshì.", "进入:jìnrù"),
        correctAnswer = "请,进入,会议室。",
        audioToSpeak = "请进入会议室。"
    ),
    Exercise(
        id = "u72_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛正在进行。",
        targetPinyin = "Bǐsài zhèngzài jìnxíng.",
        targetTranslation = "Pertandingan sedang berlangsung.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "进行。:jìnxíng.", "比赛:Bǐsài"),
        correctAnswer = "比赛,正在,进行。",
        audioToSpeak = "比赛正在进行。"
    ),
    Exercise(
        id = "u72_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请进入会议室。",
        targetPinyin = "Qǐng jìnrù huìyìshì.",
        targetTranslation = "Silakan masuk ke ruang rapat.",
        sentenceWithBlank = "____ 进入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "会议室。:huìyìshì.", "进入:jìnrù", "正在:zhèngzài"),
        correctAnswer = "请,会议室。",
        audioToSpeak = "请进入会议室。"
    ),
    Exercise(
        id = "u72_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛正在进行。",
        targetPinyin = "Bǐsài zhèngzài jìnxíng.",
        targetTranslation = "Pertandingan sedang berlangsung.",
        sentenceWithBlank = "____ 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "进行。:jìnxíng.", "正在:zhèngzài", "请:Qǐng"),
        correctAnswer = "比赛,进行。",
        audioToSpeak = "比赛正在进行。"
    ),
    Exercise(
        id = "u72_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进入",
        targetPinyin = "jìnrù",
        targetTranslation = "Memasuki / masuk",
        correctAnswer = "Memasuki / masuk",
        audioToSpeak = "进入",
        pictureOptions = listOf(
            PictureOption("u72_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u72_s4_p1_opt1_1", "Memasuki / masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u72_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u72_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        targetTranslation = "Melaksanakan / berlangsung",
        correctAnswer = "Melaksanakan / berlangsung",
        audioToSpeak = "进行",
        pictureOptions = listOf(
            PictureOption("u72_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s4_p1_opt2_1", "Melaksanakan / berlangsung", "", R.drawable.art_trans_go, true),
            PictureOption("u72_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u72_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各地",
        targetPinyin = "gèdì",
        targetTranslation = "Berbagai tempat",
        correctAnswer = "Berbagai tempat",
        audioToSpeak = "各地",
        pictureOptions = listOf(
            PictureOption("u72_s4_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u72_s4_p1_q3_pc1_opt3", "Berbagai tempat", "", R.drawable.art_tour_travel, true),
            PictureOption("u72_s4_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u72_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p1_m3_1", "进入", "jìnrù", "Memasuki / masuk"),
            MatchPairItem("u72_s4_p1_m3_2", "进行", "jìnxíng", "Melaksanakan / berlangsung"),
            MatchPairItem("u72_s4_p1_m3_3", "各地", "gèdì", "Berbagai tempat")
        )
    ),

    Exercise(
        id = "u72_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memasuki / masuk",
        sentenceWithBlank = "进入 (________)",
        targetHanzi = "进入",
        targetPinyin = "jìnrù",
        correctAnswer = "jinru",
        keyboardKeys = listOf("j", "i", "n", "r", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "进入"
    ),

    Exercise(
        id = "u72_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaksanakan / berlangsung",
        sentenceWithBlank = "进行 (________)",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        correctAnswer = "jinxing",
        keyboardKeys = listOf("j", "i", "n", "x", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "进行"
    ),

    Exercise(
        id = "u72_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 进入 会议室。",
        targetPinyin = "Qǐng jìnrù huìyìshì.",
        targetTranslation = "Silakan masuk ke ruang rapat.",
        correctAnswer = "Silakan masuk ke ruang rapat.",
        audioToSpeak = "请进入会议室。",
        options = listOf(
            "Silakan masuk ke ruang rapat.",
            "Tolong percepat kecepatannya.",
            "Kita memperoleh banyak informasi di internet.",
            "Dia bekerja keras dan meraih kemajuan besar."
        )
    ),

    Exercise(
        id = "u72_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "比赛 正在 进行。",
        targetPinyin = "Bǐsài zhèngzài jìnxíng.",
        targetTranslation = "Pertandingan sedang berlangsung.",
        correctAnswer = "Pertandingan sedang berlangsung.",
        illustrationRes = 0,
        audioToSpeak = "比赛正在进行。",
        options = listOf(
            "Pertandingan sedang berlangsung.",
            "Kita sudah memasuki tahap yang baru.",
            "Cerita ini sangat menarik.",
            "Malam ini sangat romantis."
        )
    ),

    Exercise(
        id = "u72_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan masuk ke ruang rapat.",
        targetHanzi = "请 进入 会议室。",
        targetPinyin = "Qǐng jìnrù huìyìshì.",
        wordChips = listOf("请:Qǐng", "会议室。:huìyìshì.", "进入:jìnrù"),
        correctAnswer = "请,进入,会议室。",
        illustrationRes = 0,
        audioToSpeak = "请进入会议室。"
    ),

    Exercise(
        id = "u72_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertandingan sedang berlangsung.",
        targetHanzi = "比赛 正在 进行。",
        targetPinyin = "Bǐsài zhèngzài jìnxíng.",
        wordChips = listOf("正在:zhèngzài", "进行。:jìnxíng.", "比赛:Bǐsài"),
        correctAnswer = "比赛,正在,进行。",
        audioToSpeak = "比赛正在进行。"
    )
)

val bab72Stage4Part2Exercises = listOf(
    Exercise(
        id = "u72_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        targetTranslation = "Melaksanakan / berlangsung",
        correctAnswer = "Melaksanakan / berlangsung",
        audioToSpeak = "进行",
        pictureOptions = listOf(
            PictureOption("u72_s4_p2_opt1_1", "Melaksanakan / berlangsung", "", R.drawable.art_trans_go, true),
            PictureOption("u72_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u72_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u72_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u72_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各地",
        targetPinyin = "gèdì",
        targetTranslation = "Berbagai tempat",
        correctAnswer = "Berbagai tempat",
        audioToSpeak = "各地",
        pictureOptions = listOf(
            PictureOption("u72_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u72_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u72_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s4_p2_opt2_1", "Berbagai tempat", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u72_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进入",
        targetPinyin = "jìnrù",
        targetTranslation = "Memasuki / masuk",
        correctAnswer = "Memasuki / masuk",
        audioToSpeak = "进入",
        pictureOptions = listOf(
            PictureOption("u72_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u72_s4_p2_q3_pc1_opt2", "Memasuki / masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u72_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u72_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u72_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s4_p2_m3_1", "进入", "jìnrù", "Memasuki / masuk"),
            MatchPairItem("u72_s4_p2_m3_2", "进行", "jìnxíng", "Melaksanakan / berlangsung"),
            MatchPairItem("u72_s4_p2_m3_3", "各地", "gèdì", "Berbagai tempat")
        )
    ),

    Exercise(
        id = "u72_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaksanakan / berlangsung",
        sentenceWithBlank = "进行 (________)",
        targetHanzi = "进行",
        targetPinyin = "jìnxíng",
        correctAnswer = "jinxing",
        keyboardKeys = listOf("j", "i", "n", "x", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "进行"
    ),

    Exercise(
        id = "u72_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbagai tempat",
        sentenceWithBlank = "各地 (________)",
        targetHanzi = "各地",
        targetPinyin = "gèdì",
        correctAnswer = "gedi",
        keyboardKeys = listOf("g", "e", "d", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "各地"
    ),

    Exercise(
        id = "u72_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全国 各地 游客 都 来 这里。",
        targetPinyin = "Quánguó gèdì yóukè dōu lái zhèlǐ.",
        targetTranslation = "Wisatawan dari berbagai tempat datang ke sini.",
        correctAnswer = "Wisatawan dari berbagai tempat datang ke sini.",
        audioToSpeak = "全国各地游客都来这里。",
        options = listOf(
            "Wisatawan dari berbagai tempat datang ke sini.",
            "Kita memperoleh banyak informasi di internet.",
            "Dia bekerja keras dan meraih kemajuan besar.",
            "Silakan masuk ke ruang rapat."
        )
    ),

    Exercise(
        id = "u72_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 已经 进入 了 新 阶段。",
        targetPinyin = "Wǒmen yǐjīng jìnrù le xīn jiēduàn.",
        targetTranslation = "Kita sudah memasuki tahap yang baru.",
        correctAnswer = "Kita sudah memasuki tahap yang baru.",
        illustrationRes = 0,
        audioToSpeak = "我们已经进入了新阶段。",
        options = listOf(
            "Kita sudah memasuki tahap yang baru.",
            "Cerita ini sangat menarik.",
            "Malam ini sangat romantis.",
            "Pertandingan sepak bola semalam sangat memukau."
        )
    ),

    Exercise(
        id = "u72_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wisatawan dari berbagai tempat datang ke sini.",
        targetHanzi = "全国 各地 游客 都 来 这里。",
        targetPinyin = "Quánguó gèdì yóukè dōu lái zhèlǐ.",
        wordChips = listOf("来:lái", "这里。:zhèlǐ.", "都:dōu", "游客:yóukè", "各地:gèdì", "全国:Quánguó"),
        correctAnswer = "全国,各地,游客,都,来,这里。",
        illustrationRes = 0,
        audioToSpeak = "全国各地游客都来这里。"
    ),

    Exercise(
        id = "u72_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita sudah memasuki tahap yang baru.",
        targetHanzi = "我们 已经 进入 了 新 阶段。",
        targetPinyin = "Wǒmen yǐjīng jìnrù le xīn jiēduàn.",
        wordChips = listOf("已经:yǐjīng", "阶段。:jiēduàn.", "新:xīn", "我们:Wǒmen", "进入:jìnrù", "了:le"),
        correctAnswer = "我们,已经,进入,了,新,阶段。",
        audioToSpeak = "我们已经进入了新阶段。"
    )
)
