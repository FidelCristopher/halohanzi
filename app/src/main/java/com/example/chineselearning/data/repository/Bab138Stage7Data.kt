package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab138Stage7Part1Exercises = listOf(
    Exercise(
        id = "u138_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别经常熬夜。",
        targetPinyin = "Bié jīngcháng áoyè.",
        targetTranslation = "Jangan sering begadang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("熬夜。:áoyè.", "经常:jīngcháng", "别:Bié"),
        correctAnswer = "别,经常,熬夜。",
        audioToSpeak = "别经常熬夜。"
    ),
    Exercise(
        id = "u138_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个游戏很刺激。",
        targetPinyin = "Zhège yóuxì hěn cìjī.",
        targetTranslation = "Permainan ini sangat seru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "很:hěn", "游戏:yóuxì", "刺激。:cìjī."),
        correctAnswer = "这个,游戏,很,刺激。",
        audioToSpeak = "这个游戏很刺激。"
    ),
    Exercise(
        id = "u138_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别经常熬夜。",
        targetPinyin = "Bié jīngcháng áoyè.",
        targetTranslation = "Jangan sering begadang.",
        sentenceWithBlank = "____ 经常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "熬夜。:áoyè.", "经常:jīngcháng", "这个:Zhège"),
        correctAnswer = "别,熬夜。",
        audioToSpeak = "别经常熬夜。"
    ),
    Exercise(
        id = "u138_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个游戏很刺激。",
        targetPinyin = "Zhège yóuxì hěn cìjī.",
        targetTranslation = "Permainan ini sangat seru.",
        sentenceWithBlank = "____ 游戏 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "刺激。:cìjī.", "很:hěn", "游戏:yóuxì"),
        correctAnswer = "这个,刺激。",
        audioToSpeak = "这个游戏很刺激。"
    ),
    Exercise(
        id = "u138_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熬夜",
        targetPinyin = "áoyè",
        targetTranslation = "begadang",
        correctAnswer = "begadang",
        audioToSpeak = "熬夜",
        pictureOptions = listOf(
            PictureOption("u138_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s7_p1_opt1_1", "begadang", "", R.drawable.art_time_clock, true),
            PictureOption("u138_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u138_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        targetTranslation = "merangsang; menegangkan",
        correctAnswer = "merangsang; menegangkan",
        audioToSpeak = "刺激",
        pictureOptions = listOf(
            PictureOption("u138_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u138_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s7_p1_opt2_1", "merangsang; menegangkan", "", R.drawable.art_gram_future, true),
            PictureOption("u138_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u138_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s7_p1_m3_1", "熬夜", "áoyè", "begadang"),
            MatchPairItem("u138_s7_p1_m3_2", "刺激", "cìjī", "merangsang; menegangkan")
        )
    ),

    Exercise(
        id = "u138_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begadang",
        sentenceWithBlank = "熬夜 (________)",
        targetHanzi = "熬夜",
        targetPinyin = "áoyè",
        correctAnswer = "aoye",
        keyboardKeys = listOf("a", "o", "y", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "熬夜"
    ),

    Exercise(
        id = "u138_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merangsang; menegangkan",
        sentenceWithBlank = "刺激 (________)",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        correctAnswer = "ciji",
        keyboardKeys = listOf("c", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "刺激"
    ),

    Exercise(
        id = "u138_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 经常 熬夜。",
        targetPinyin = "Bié jīngcháng áoyè.",
        targetTranslation = "Jangan sering begadang.",
        correctAnswer = "Jangan sering begadang.",
        audioToSpeak = "别经常熬夜。",
        options = listOf(
            "Jangan sering begadang.",
            "Jenis bunga di toko sangat beragam.",
            "Di sini begitu indah.",
            "Saya segera datang setelah ini."
        )
    ),

    Exercise(
        id = "u138_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 游戏 很 刺激。",
        targetPinyin = "Zhège yóuxì hěn cìjī.",
        targetTranslation = "Permainan ini sangat seru.",
        correctAnswer = "Permainan ini sangat seru.",
        illustrationRes = 0,
        audioToSpeak = "这个游戏很刺激。",
        options = listOf(
            "Permainan ini sangat seru.",
            "Dia menyumbangkan pakaian ke sekolah.",
            "Jangan sering begadang.",
            "Begadang sangat tidak baik untuk kesehatan."
        )
    ),

    Exercise(
        id = "u138_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sering begadang.",
        targetHanzi = "别 经常 熬夜。",
        targetPinyin = "Bié jīngcháng áoyè.",
        wordChips = listOf("熬夜。:áoyè.", "经常:jīngcháng", "别:Bié"),
        correctAnswer = "别,经常,熬夜。",
        illustrationRes = 0,
        audioToSpeak = "别经常熬夜。"
    ),

    Exercise(
        id = "u138_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permainan ini sangat seru.",
        targetHanzi = "这个 游戏 很 刺激。",
        targetPinyin = "Zhège yóuxì hěn cìjī.",
        wordChips = listOf("这个:Zhège", "很:hěn", "游戏:yóuxì", "刺激。:cìjī."),
        correctAnswer = "这个,游戏,很,刺激。",
        audioToSpeak = "这个游戏很刺激。"
    )
)

val bab138Stage7Part2Exercises = listOf(
    Exercise(
        id = "u138_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        targetTranslation = "merangsang; menegangkan",
        correctAnswer = "merangsang; menegangkan",
        audioToSpeak = "刺激",
        pictureOptions = listOf(
            PictureOption("u138_s7_p2_opt1_1", "merangsang; menegangkan", "", R.drawable.art_gram_future, true),
            PictureOption("u138_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u138_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u138_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熬夜",
        targetPinyin = "áoyè",
        targetTranslation = "begadang",
        correctAnswer = "begadang",
        audioToSpeak = "熬夜",
        pictureOptions = listOf(
            PictureOption("u138_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u138_s7_p2_q2_pc1_opt3", "begadang", "", R.drawable.art_time_clock, true),
            PictureOption("u138_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u138_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u138_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s7_p2_m2_1", "熬夜", "áoyè", "begadang"),
            MatchPairItem("u138_s7_p2_m2_2", "刺激", "cìjī", "merangsang; menegangkan")
        )
    ),

    Exercise(
        id = "u138_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merangsang; menegangkan",
        sentenceWithBlank = "刺激 (________)",
        targetHanzi = "刺激",
        targetPinyin = "cìjī",
        correctAnswer = "ciji",
        keyboardKeys = listOf("c", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "刺激"
    ),

    Exercise(
        id = "u138_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜 对 身体 很 不 好。",
        targetPinyin = "Áoyè duì shēntǐ hěn bù hǎo.",
        targetTranslation = "Begadang sangat tidak baik untuk kesehatan.",
        correctAnswer = "Begadang sangat tidak baik untuk kesehatan.",
        audioToSpeak = "熬夜对身体很不好。",
        options = listOf(
            "Begadang sangat tidak baik untuk kesehatan.",
            "Di sini begitu indah.",
            "Saya segera datang setelah ini.",
            "Kota ini sangat asing bagi saya."
        )
    ),

    Exercise(
        id = "u138_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "昨天 看 的 电影 非常 刺激。",
        targetPinyin = "Zuótiān kàn de diànyǐng fēicháng cìjī.",
        targetTranslation = "Film yang ditonton kemarin sangat menegangkan.",
        correctAnswer = "Film yang ditonton kemarin sangat menegangkan.",
        illustrationRes = 0,
        audioToSpeak = "昨天看的电影非常刺激。",
        options = listOf(
            "Film yang ditonton kemarin sangat menegangkan.",
            "Jangan sering begadang.",
            "Permainan ini sangat seru.",
            "Begadang sangat tidak baik untuk kesehatan."
        )
    ),

    Exercise(
        id = "u138_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Begadang sangat tidak baik untuk kesehatan.",
        targetHanzi = "熬夜 对 身体 很 不 好。",
        targetPinyin = "Áoyè duì shēntǐ hěn bù hǎo.",
        wordChips = listOf("好。:hǎo.", "不:bù", "身体:shēntǐ", "熬夜:Áoyè", "对:duì", "很:hěn"),
        correctAnswer = "熬夜,对,身体,很,不,好。",
        illustrationRes = 0,
        audioToSpeak = "熬夜对身体很不好。"
    ),

    Exercise(
        id = "u138_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film yang ditonton kemarin sangat menegangkan.",
        targetHanzi = "昨天 看 的 电影 非常 刺激。",
        targetPinyin = "Zuótiān kàn de diànyǐng fēicháng cìjī.",
        wordChips = listOf("看:kàn", "非常:fēicháng", "电影:diànyǐng", "刺激。:cìjī.", "昨天:Zuótiān", "的:de"),
        correctAnswer = "昨天,看,的,电影,非常,刺激。",
        audioToSpeak = "昨天看的电影非常刺激。"
    )
)
