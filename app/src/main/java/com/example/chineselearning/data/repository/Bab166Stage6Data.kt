package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage6Part1Exercises = listOf(
    Exercise(
        id = "u166_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个范围很大。",
        targetPinyin = "Zhège fànwéi hěn dà.",
        targetTranslation = "Cakupan ini sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("范围:fànwéi", "这个:Zhège", "大。:dà.", "很:hěn"),
        correctAnswer = "这个,范围,很,大。",
        audioToSpeak = "这个范围很大。"
    ),
    Exercise(
        id = "u166_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的兴趣很广泛。",
        targetPinyin = "Tā de xìngqù hěnguǎngfàn.",
        targetTranslation = "Minatnya sangat luas.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很广泛。:hěnguǎngfàn.", "兴趣:xìngqù", "的:de", "他:Tā"),
        correctAnswer = "他,的,兴趣,很广泛。",
        audioToSpeak = "他的兴趣很广泛。"
    ),
    Exercise(
        id = "u166_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个范围很大。",
        targetPinyin = "Zhège fànwéi hěn dà.",
        targetTranslation = "Cakupan ini sangat besar.",
        sentenceWithBlank = "____ 范围 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "范围:fànwéi", "很:hěn"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个范围很大。"
    ),
    Exercise(
        id = "u166_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的兴趣很广泛。",
        targetPinyin = "Tā de xìngqù hěnguǎngfàn.",
        targetTranslation = "Minatnya sangat luas.",
        sentenceWithBlank = "____ 的 兴趣 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "很广泛。:hěnguǎngfàn.", "兴趣:xìngqù", "的:de"),
        correctAnswer = "他,很广泛。",
        audioToSpeak = "他的兴趣很广泛。"
    ),
    Exercise(
        id = "u166_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "范围",
        targetPinyin = "fànwéi",
        targetTranslation = "Cakupan / jangkauan",
        correctAnswer = "Cakupan / jangkauan",
        audioToSpeak = "范围",
        pictureOptions = listOf(
            PictureOption("u166_s6_p1_opt1_1", "Cakupan / jangkauan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u166_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u166_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u166_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        targetTranslation = "Luas / meluas",
        correctAnswer = "Luas / meluas",
        audioToSpeak = "广泛",
        pictureOptions = listOf(
            PictureOption("u166_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s6_p1_opt2_1", "Luas / meluas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u166_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u166_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s6_p1_m3_1", "范围", "fànwéi", "Cakupan / jangkauan"),
            MatchPairItem("u166_s6_p1_m3_2", "广泛", "guǎngfàn", "Luas / meluas")
        )
    ),

    Exercise(
        id = "u166_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cakupan / jangkauan",
        sentenceWithBlank = "范围 (________)",
        targetHanzi = "范围",
        targetPinyin = "fànwéi",
        correctAnswer = "fanwei",
        keyboardKeys = listOf("f", "a", "n", "w", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "范围"
    ),

    Exercise(
        id = "u166_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas / meluas",
        sentenceWithBlank = "广泛 (________)",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        correctAnswer = "guangfan",
        keyboardKeys = listOf("g", "u", "a", "n", "f", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "广泛"
    ),

    Exercise(
        id = "u166_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 范围 很 大。",
        targetPinyin = "Zhège fànwéi hěn dà.",
        targetTranslation = "Cakupan ini sangat besar.",
        correctAnswer = "Cakupan ini sangat besar.",
        audioToSpeak = "这个范围很大。",
        options = listOf(
            "Cakupan ini sangat besar.",
            "Kita pergi jalan-jalan ke alun-alun.",
            "Saya sangat menyukai bangunan di sini.",
            "Malam hari ada banyak orang di alun-alun."
        )
    ),

    Exercise(
        id = "u166_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 兴趣 很广泛。",
        targetPinyin = "Tā de xìngqù hěnguǎngfàn.",
        targetTranslation = "Minatnya sangat luas.",
        correctAnswer = "Minatnya sangat luas.",
        illustrationRes = 0,
        audioToSpeak = "他的兴趣很广泛。",
        options = listOf(
            "Minatnya sangat luas.",
            "Cakupan ini sangat besar.",
            "Ini tidak berada dalam cakupan saya.",
            "Ponsel sekarang digunakan secara sangat luas."
        )
    ),

    Exercise(
        id = "u166_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cakupan ini sangat besar.",
        targetHanzi = "这个 范围 很 大。",
        targetPinyin = "Zhège fànwéi hěn dà.",
        wordChips = listOf("范围:fànwéi", "这个:Zhège", "大。:dà.", "很:hěn"),
        correctAnswer = "这个,范围,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这个范围很大。"
    ),

    Exercise(
        id = "u166_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minatnya sangat luas.",
        targetHanzi = "他 的 兴趣 很广泛。",
        targetPinyin = "Tā de xìngqù hěnguǎngfàn.",
        wordChips = listOf("很广泛。:hěnguǎngfàn.", "兴趣:xìngqù", "的:de", "他:Tā"),
        correctAnswer = "他,的,兴趣,很广泛。",
        audioToSpeak = "他的兴趣很广泛。"
    )
)

val bab166Stage6Part2Exercises = listOf(
    Exercise(
        id = "u166_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        targetTranslation = "Luas / meluas",
        correctAnswer = "Luas / meluas",
        audioToSpeak = "广泛",
        pictureOptions = listOf(
            PictureOption("u166_s6_p2_opt1_1", "Luas / meluas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u166_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u166_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u166_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "范围",
        targetPinyin = "fànwéi",
        targetTranslation = "Cakupan / jangkauan",
        correctAnswer = "Cakupan / jangkauan",
        audioToSpeak = "范围",
        pictureOptions = listOf(
            PictureOption("u166_s6_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s6_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u166_s6_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u166_s6_p2_q2_pc1_opt2", "Cakupan / jangkauan", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u166_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s6_p2_m2_1", "范围", "fànwéi", "Cakupan / jangkauan"),
            MatchPairItem("u166_s6_p2_m2_2", "广泛", "guǎngfàn", "Luas / meluas")
        )
    ),

    Exercise(
        id = "u166_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luas / meluas",
        sentenceWithBlank = "广泛 (________)",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        correctAnswer = "guangfan",
        keyboardKeys = listOf("g", "u", "a", "n", "f", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "广泛"
    ),

    Exercise(
        id = "u166_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 不在 我 的 范围 里。",
        targetPinyin = "Zhè búzài wǒ de fànwéi lǐ.",
        targetTranslation = "Ini tidak berada dalam cakupan saya.",
        correctAnswer = "Ini tidak berada dalam cakupan saya.",
        audioToSpeak = "这不在我的范围里。",
        options = listOf(
            "Ini tidak berada dalam cakupan saya.",
            "Saya sangat menyukai bangunan di sini.",
            "Malam hari ada banyak orang di alun-alun.",
            "Fasilitas di sini sangat bagus."
        )
    ),

    Exercise(
        id = "u166_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 现在 用 得 很 广泛。",
        targetPinyin = "Shǒujī xiànzài yòng de hěn guǎngfàn.",
        targetTranslation = "Ponsel sekarang digunakan secara sangat luas.",
        correctAnswer = "Ponsel sekarang digunakan secara sangat luas.",
        illustrationRes = 0,
        audioToSpeak = "手机现在用得很广泛。",
        options = listOf(
            "Ponsel sekarang digunakan secara sangat luas.",
            "Minatnya sangat luas.",
            "Ini tidak berada dalam cakupan saya.",
            "Saya tersesat di sini."
        )
    ),

    Exercise(
        id = "u166_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini tidak berada dalam cakupan saya.",
        targetHanzi = "这 不在 我 的 范围 里。",
        targetPinyin = "Zhè búzài wǒ de fànwéi lǐ.",
        wordChips = listOf("范围:fànwéi", "这:Zhè", "的:de", "不在:búzài", "我:wǒ", "里。:lǐ."),
        correctAnswer = "这,不在,我,的,范围,里。",
        illustrationRes = 0,
        audioToSpeak = "这不在我的范围里。"
    ),

    Exercise(
        id = "u166_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel sekarang digunakan secara sangat luas.",
        targetHanzi = "手机 现在 用 得 很 广泛。",
        targetPinyin = "Shǒujī xiànzài yòng de hěn guǎngfàn.",
        wordChips = listOf("广泛。:guǎngfàn.", "很:hěn", "手机:Shǒujī", "现在:xiànzài", "用:yòng", "得:de"),
        correctAnswer = "手机,现在,用,得,很,广泛。",
        audioToSpeak = "手机现在用得很广泛。"
    )
)
