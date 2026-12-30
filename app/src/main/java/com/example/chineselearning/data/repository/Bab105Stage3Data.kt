package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage3Part1Exercises = listOf(
    Exercise(
        id = "u105_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你不必这么客气。",
        targetPinyin = "Nǐ búbì zhème kèqi.",
        targetTranslation = "Kamu tidak perlu sesungkan ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("客气。:kèqi.", "这么:zhème", "你:Nǐ", "不必:búbì"),
        correctAnswer = "你,不必,这么,客气。",
        audioToSpeak = "你不必这么客气。"
    ),
    Exercise(
        id = "u105_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我不得不先走了。",
        targetPinyin = "Wǒ bùdébù xiān zǒu le.",
        targetTranslation = "Aku terpaksa harus pergi duluan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走:zǒu", "不得不:bùdébù", "先:xiān", "我:Wǒ", "了。:le."),
        correctAnswer = "我,不得不,先,走,了。",
        audioToSpeak = "我不得不先走了。"
    ),
    Exercise(
        id = "u105_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你不必这么客气。",
        targetPinyin = "Nǐ búbì zhème kèqi.",
        targetTranslation = "Kamu tidak perlu sesungkan ini.",
        sentenceWithBlank = "____ 不必 这么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "客气。:kèqi.", "这么:zhème", "不必:búbì"),
        correctAnswer = "你,客气。",
        audioToSpeak = "你不必这么客气。"
    ),
    Exercise(
        id = "u105_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我不得不先走了。",
        targetPinyin = "Wǒ bùdébù xiān zǒu le.",
        targetTranslation = "Aku terpaksa harus pergi duluan.",
        sentenceWithBlank = "____ 不得不 先 走 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "走:zǒu", "不得不:bùdébù"),
        correctAnswer = "我,了。",
        audioToSpeak = "我不得不先走了。"
    ),
    Exercise(
        id = "u105_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不必",
        targetPinyin = "búbì",
        targetTranslation = "Tidak perlu",
        correctAnswer = "Tidak perlu",
        audioToSpeak = "不必",
        pictureOptions = listOf(
            PictureOption("u105_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u105_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u105_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u105_s3_p1_opt1_1", "Tidak perlu", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u105_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        targetTranslation = "Terpaksa / mau tidak mau",
        correctAnswer = "Terpaksa / mau tidak mau",
        audioToSpeak = "不得不",
        pictureOptions = listOf(
            PictureOption("u105_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u105_s3_p1_opt2_1", "Terpaksa / mau tidak mau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u105_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u105_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u105_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "是否",
        targetPinyin = "shìfǒu",
        targetTranslation = "Apakah atau tidak",
        correctAnswer = "Apakah atau tidak",
        audioToSpeak = "是否",
        pictureOptions = listOf(
            PictureOption("u105_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s3_p1_q3_pc1_opt1", "Apakah atau tidak", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u105_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p1_m3_1", "不必", "búbì", "Tidak perlu"),
            MatchPairItem("u105_s3_p1_m3_2", "不得不", "bùdébù", "Terpaksa / mau tidak mau"),
            MatchPairItem("u105_s3_p1_m3_3", "是否", "shìfǒu", "Apakah atau tidak")
        )
    ),

    Exercise(
        id = "u105_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak perlu",
        sentenceWithBlank = "不必 (________)",
        targetHanzi = "不必",
        targetPinyin = "búbì",
        correctAnswer = "bubi",
        keyboardKeys = listOf("b", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "不必"
    ),

    Exercise(
        id = "u105_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terpaksa / mau tidak mau",
        sentenceWithBlank = "不得不 (________)",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        correctAnswer = "budebu",
        keyboardKeys = listOf("b", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不得不"
    ),

    Exercise(
        id = "u105_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 不必 这么 客气。",
        targetPinyin = "Nǐ búbì zhème kèqi.",
        targetTranslation = "Kamu tidak perlu sesungkan ini.",
        correctAnswer = "Kamu tidak perlu sesungkan ini.",
        audioToSpeak = "你不必这么客气。",
        options = listOf(
            "Kamu tidak perlu sesungkan ini.",
            "Buku-buku di atas meja semuanya milikku.",
            "Aku terpaksa harus pergi duluan.",
            "Aku tidak tahu apakah dia akan datang atau tidak."
        )
    ),

    Exercise(
        id = "u105_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 不得不 先 走 了。",
        targetPinyin = "Wǒ bùdébù xiān zǒu le.",
        targetTranslation = "Aku terpaksa harus pergi duluan.",
        correctAnswer = "Aku terpaksa harus pergi duluan.",
        illustrationRes = 0,
        audioToSpeak = "我不得不先走了。",
        options = listOf(
            "Aku terpaksa harus pergi duluan.",
            "Dia bahkan lupa makan.",
            "Hujan turun, oleh karena itu kami tidak pergi.",
            "Dia tidak hanya pintar, tetapi juga sangat giat."
        )
    ),

    Exercise(
        id = "u105_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tidak perlu sesungkan ini.",
        targetHanzi = "你 不必 这么 客气。",
        targetPinyin = "Nǐ búbì zhème kèqi.",
        wordChips = listOf("客气。:kèqi.", "这么:zhème", "你:Nǐ", "不必:búbì"),
        correctAnswer = "你,不必,这么,客气。",
        illustrationRes = 0,
        audioToSpeak = "你不必这么客气。"
    ),

    Exercise(
        id = "u105_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku terpaksa harus pergi duluan.",
        targetHanzi = "我 不得不 先 走 了。",
        targetPinyin = "Wǒ bùdébù xiān zǒu le.",
        wordChips = listOf("走:zǒu", "不得不:bùdébù", "先:xiān", "我:Wǒ", "了。:le."),
        correctAnswer = "我,不得不,先,走,了。",
        audioToSpeak = "我不得不先走了。"
    )
)

val bab105Stage3Part2Exercises = listOf(
    Exercise(
        id = "u105_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        targetTranslation = "Terpaksa / mau tidak mau",
        correctAnswer = "Terpaksa / mau tidak mau",
        audioToSpeak = "不得不",
        pictureOptions = listOf(
            PictureOption("u105_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u105_s3_p2_opt1_1", "Terpaksa / mau tidak mau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u105_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u105_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "是否",
        targetPinyin = "shìfǒu",
        targetTranslation = "Apakah atau tidak",
        correctAnswer = "Apakah atau tidak",
        audioToSpeak = "是否",
        pictureOptions = listOf(
            PictureOption("u105_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s3_p2_opt2_1", "Apakah atau tidak", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u105_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u105_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不必",
        targetPinyin = "búbì",
        targetTranslation = "Tidak perlu",
        correctAnswer = "Tidak perlu",
        audioToSpeak = "不必",
        pictureOptions = listOf(
            PictureOption("u105_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u105_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u105_s3_p2_q3_pc1_opt2", "Tidak perlu", "", R.drawable.art_edu_school, true),
            PictureOption("u105_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u105_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s3_p2_m3_1", "不必", "búbì", "Tidak perlu"),
            MatchPairItem("u105_s3_p2_m3_2", "不得不", "bùdébù", "Terpaksa / mau tidak mau"),
            MatchPairItem("u105_s3_p2_m3_3", "是否", "shìfǒu", "Apakah atau tidak")
        )
    ),

    Exercise(
        id = "u105_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terpaksa / mau tidak mau",
        sentenceWithBlank = "不得不 (________)",
        targetHanzi = "不得不",
        targetPinyin = "bùdébù",
        correctAnswer = "budebu",
        keyboardKeys = listOf("b", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不得不"
    ),

    Exercise(
        id = "u105_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Apakah atau tidak",
        sentenceWithBlank = "是否 (________)",
        targetHanzi = "是否",
        targetPinyin = "shìfǒu",
        correctAnswer = "shifou",
        keyboardKeys = listOf("s", "h", "i", "f", "o", "u", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "是否"
    ),

    Exercise(
        id = "u105_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 不知道 他 是否 会 来。",
        targetPinyin = "Wǒ bùzhīdào tā shìfǒu huì lái.",
        targetTranslation = "Aku tidak tahu apakah dia akan datang atau tidak.",
        correctAnswer = "Aku tidak tahu apakah dia akan datang atau tidak.",
        audioToSpeak = "我不知道他是否会来。",
        options = listOf(
            "Aku tidak tahu apakah dia akan datang atau tidak.",
            "Kamu tidak perlu sesungkan ini.",
            "Aku terpaksa harus pergi duluan.",
            "Sudah terlalu larut, kami terpaksa pulang."
        )
    ),

    Exercise(
        id = "u105_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "太晚了， 我们 不得不 回家 了。",
        targetPinyin = "Tàiwǎnle, wǒmen bùdébù huíjiā le.",
        targetTranslation = "Sudah terlalu larut, kami terpaksa pulang.",
        correctAnswer = "Sudah terlalu larut, kami terpaksa pulang.",
        illustrationRes = 0,
        audioToSpeak = "太晚了，我们不得不回家了。",
        options = listOf(
            "Sudah terlalu larut, kami terpaksa pulang.",
            "Hujan turun, oleh karena itu kami tidak pergi.",
            "Dia tidak hanya pintar, tetapi juga sangat giat.",
            "Dia berolahraga setiap hari, maka tubuhnya sangat sehat."
        )
    ),

    Exercise(
        id = "u105_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku tidak tahu apakah dia akan datang atau tidak.",
        targetHanzi = "我 不知道 他 是否 会 来。",
        targetPinyin = "Wǒ bùzhīdào tā shìfǒu huì lái.",
        wordChips = listOf("来。:lái.", "是否:shìfǒu", "他:tā", "不知道:bùzhīdào", "会:huì", "我:Wǒ"),
        correctAnswer = "我,不知道,他,是否,会,来。",
        illustrationRes = 0,
        audioToSpeak = "我不知道他是否会来。"
    ),

    Exercise(
        id = "u105_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sudah terlalu larut, kami terpaksa pulang.",
        targetHanzi = "太晚了， 我们 不得不 回家 了。",
        targetPinyin = "Tàiwǎnle, wǒmen bùdébù huíjiā le.",
        wordChips = listOf("太晚了，:Tàiwǎnle,", "了。:le.", "我们:wǒmen", "不得不:bùdébù", "回家:huíjiā"),
        correctAnswer = "太晚了，,我们,不得不,回家,了。",
        audioToSpeak = "太晚了，我们不得不回家了。"
    )
)
