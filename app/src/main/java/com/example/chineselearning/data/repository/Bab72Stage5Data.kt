package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab72Stage5Part1Exercises = listOf(
    Exercise(
        id = "u72_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个故事很有趣。",
        targetPinyin = "Zhège gùshi hěn yǒuqù.",
        targetTranslation = "Cerita ini sangat menarik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "故事:gùshi", "有趣。:yǒuqù.", "很:hěn"),
        correctAnswer = "这个,故事,很,有趣。",
        audioToSpeak = "这个故事很有趣。"
    ),
    Exercise(
        id = "u72_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚很浪漫。",
        targetPinyin = "Jīnwǎn hěn làngmàn.",
        targetTranslation = "Malam ini sangat romantis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今晚:Jīnwǎn", "浪漫。:làngmàn.", "很:hěn"),
        correctAnswer = "今晚,很,浪漫。",
        audioToSpeak = "今晚很浪漫。"
    ),
    Exercise(
        id = "u72_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个故事很有趣。",
        targetPinyin = "Zhège gùshi hěn yǒuqù.",
        targetTranslation = "Cerita ini sangat menarik.",
        sentenceWithBlank = "____ 故事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "有趣。:yǒuqù.", "故事:gùshi", "很:hěn"),
        correctAnswer = "这个,有趣。",
        audioToSpeak = "这个故事很有趣。"
    ),
    Exercise(
        id = "u72_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚很浪漫。",
        targetPinyin = "Jīnwǎn hěn làngmàn.",
        targetTranslation = "Malam ini sangat romantis.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "浪漫。:làngmàn.", "很:hěn", "这个:Zhège"),
        correctAnswer = "今晚,浪漫。",
        audioToSpeak = "今晚很浪漫。"
    ),
    Exercise(
        id = "u72_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有趣",
        targetPinyin = "yǒuqù",
        targetTranslation = "Menarik / menyenangkan",
        correctAnswer = "Menarik / menyenangkan",
        audioToSpeak = "有趣",
        pictureOptions = listOf(
            PictureOption("u72_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u72_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u72_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s5_p1_opt1_1", "Menarik / menyenangkan", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u72_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        targetTranslation = "Memukau / cemerlang",
        correctAnswer = "Memukau / cemerlang",
        audioToSpeak = "精彩",
        pictureOptions = listOf(
            PictureOption("u72_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u72_s5_p1_opt2_1", "Memukau / cemerlang", "", R.drawable.art_hobby_painting, true),
            PictureOption("u72_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u72_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪漫",
        targetPinyin = "làngmàn",
        targetTranslation = "Romantis",
        correctAnswer = "Romantis",
        audioToSpeak = "浪漫",
        pictureOptions = listOf(
            PictureOption("u72_s5_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u72_s5_p1_q3_pc1_opt4", "Romantis", "", R.drawable.art_etq_gift, true),
            PictureOption("u72_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u72_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u72_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p1_m3_1", "有趣", "yǒuqù", "Menarik / menyenangkan"),
            MatchPairItem("u72_s5_p1_m3_2", "精彩", "jīngcǎi", "Memukau / cemerlang"),
            MatchPairItem("u72_s5_p1_m3_3", "浪漫", "làngmàn", "Romantis")
        )
    ),

    Exercise(
        id = "u72_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menarik / menyenangkan",
        sentenceWithBlank = "有趣 (________)",
        targetHanzi = "有趣",
        targetPinyin = "yǒuqù",
        correctAnswer = "youqu",
        keyboardKeys = listOf("y", "o", "u", "q", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "有趣"
    ),

    Exercise(
        id = "u72_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memukau / cemerlang",
        sentenceWithBlank = "精彩 (________)",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        correctAnswer = "jingcai",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "精彩"
    ),

    Exercise(
        id = "u72_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 故事 很 有趣。",
        targetPinyin = "Zhège gùshi hěn yǒuqù.",
        targetTranslation = "Cerita ini sangat menarik.",
        correctAnswer = "Cerita ini sangat menarik.",
        audioToSpeak = "这个故事很有趣。",
        options = listOf(
            "Cerita ini sangat menarik.",
            "Dia bekerja keras dan meraih kemajuan besar.",
            "Silakan masuk ke ruang rapat.",
            "Pertandingan sedang berlangsung."
        )
    ),

    Exercise(
        id = "u72_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今晚 很 浪漫。",
        targetPinyin = "Jīnwǎn hěn làngmàn.",
        targetTranslation = "Malam ini sangat romantis.",
        correctAnswer = "Malam ini sangat romantis.",
        illustrationRes = 0,
        audioToSpeak = "今晚很浪漫。",
        options = listOf(
            "Malam ini sangat romantis.",
            "Pertandingan sepak bola semalam sangat memukau.",
            "Dia adalah orang yang sangat menyenangkan.",
            "Setelah makan malam pergi jalan santai."
        )
    ),

    Exercise(
        id = "u72_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cerita ini sangat menarik.",
        targetHanzi = "这个 故事 很 有趣。",
        targetPinyin = "Zhège gùshi hěn yǒuqù.",
        wordChips = listOf("这个:Zhège", "故事:gùshi", "有趣。:yǒuqù.", "很:hěn"),
        correctAnswer = "这个,故事,很,有趣。",
        illustrationRes = 0,
        audioToSpeak = "这个故事很有趣。"
    ),

    Exercise(
        id = "u72_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini sangat romantis.",
        targetHanzi = "今晚 很 浪漫。",
        targetPinyin = "Jīnwǎn hěn làngmàn.",
        wordChips = listOf("今晚:Jīnwǎn", "浪漫。:làngmàn.", "很:hěn"),
        correctAnswer = "今晚,很,浪漫。",
        audioToSpeak = "今晚很浪漫。"
    )
)

val bab72Stage5Part2Exercises = listOf(
    Exercise(
        id = "u72_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        targetTranslation = "Memukau / cemerlang",
        correctAnswer = "Memukau / cemerlang",
        audioToSpeak = "精彩",
        pictureOptions = listOf(
            PictureOption("u72_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u72_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u72_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u72_s5_p2_opt1_1", "Memukau / cemerlang", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u72_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪漫",
        targetPinyin = "làngmàn",
        targetTranslation = "Romantis",
        correctAnswer = "Romantis",
        audioToSpeak = "浪漫",
        pictureOptions = listOf(
            PictureOption("u72_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u72_s5_p2_opt2_1", "Romantis", "", R.drawable.art_etq_gift, true),
            PictureOption("u72_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u72_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u72_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有趣",
        targetPinyin = "yǒuqù",
        targetTranslation = "Menarik / menyenangkan",
        correctAnswer = "Menarik / menyenangkan",
        audioToSpeak = "有趣",
        pictureOptions = listOf(
            PictureOption("u72_s5_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u72_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s5_p2_q3_pc1_opt2", "Menarik / menyenangkan", "", R.drawable.art_trans_go, true),
            PictureOption("u72_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u72_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s5_p2_m3_1", "有趣", "yǒuqù", "Menarik / menyenangkan"),
            MatchPairItem("u72_s5_p2_m3_2", "精彩", "jīngcǎi", "Memukau / cemerlang"),
            MatchPairItem("u72_s5_p2_m3_3", "浪漫", "làngmàn", "Romantis")
        )
    ),

    Exercise(
        id = "u72_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memukau / cemerlang",
        sentenceWithBlank = "精彩 (________)",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        correctAnswer = "jingcai",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "精彩"
    ),

    Exercise(
        id = "u72_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Romantis",
        sentenceWithBlank = "浪漫 (________)",
        targetHanzi = "浪漫",
        targetPinyin = "làngmàn",
        correctAnswer = "langman",
        keyboardKeys = listOf("l", "a", "n", "g", "m", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "浪漫"
    ),

    Exercise(
        id = "u72_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 的 足球 比赛 非常 精彩。",
        targetPinyin = "Zuówǎn de zúqiú bǐsài fēicháng jīngcǎi.",
        targetTranslation = "Pertandingan sepak bola semalam sangat memukau.",
        correctAnswer = "Pertandingan sepak bola semalam sangat memukau.",
        audioToSpeak = "昨晚的足球比赛非常精彩。",
        options = listOf(
            "Pertandingan sepak bola semalam sangat memukau.",
            "Silakan masuk ke ruang rapat.",
            "Pertandingan sedang berlangsung.",
            "Wisatawan dari berbagai tempat datang ke sini."
        )
    ),

    Exercise(
        id = "u72_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 一个 非常 有趣 的人。",
        targetPinyin = "Tā shì yīgè fēicháng yǒuqù derén.",
        targetTranslation = "Dia adalah orang yang sangat menyenangkan.",
        correctAnswer = "Dia adalah orang yang sangat menyenangkan.",
        illustrationRes = 0,
        audioToSpeak = "他是一个非常有趣的人。",
        options = listOf(
            "Dia adalah orang yang sangat menyenangkan.",
            "Pertandingan sepak bola semalam sangat memukau.",
            "Setelah makan malam pergi jalan santai.",
            "Transit di stasiun berikutnya."
        )
    ),

    Exercise(
        id = "u72_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan sepak bola semalam sangat memukau.",
        targetHanzi = "昨晚 的 足球 比赛 非常 精彩。",
        targetPinyin = "Zuówǎn de zúqiú bǐsài fēicháng jīngcǎi.",
        wordChips = listOf("比赛:bǐsài", "非常:fēicháng", "的:de", "足球:zúqiú", "精彩。:jīngcǎi.", "昨晚:Zuówǎn"),
        correctAnswer = "昨晚,的,足球,比赛,非常,精彩。",
        illustrationRes = 0,
        audioToSpeak = "昨晚的足球比赛非常精彩。"
    ),

    Exercise(
        id = "u72_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah orang yang sangat menyenangkan.",
        targetHanzi = "他 是 一个 非常 有趣 的人。",
        targetPinyin = "Tā shì yīgè fēicháng yǒuqù derén.",
        wordChips = listOf("有趣:yǒuqù", "的人。:derén.", "是:shì", "非常:fēicháng", "他:Tā", "一个:yīgè"),
        correctAnswer = "他,是,一个,非常,有趣,的人。",
        audioToSpeak = "他是一个非常有趣的人。"
    )
)
