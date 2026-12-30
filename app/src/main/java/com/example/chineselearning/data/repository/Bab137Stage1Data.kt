package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage1Part1Exercises = listOf(
    Exercise(
        id = "u137_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天空很蓝。",
        targetPinyin = "Tiānkōng hěn lán.",
        targetTranslation = "Langit sangat biru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "蓝。:lán.", "天空:Tiānkōng"),
        correctAnswer = "天空,很,蓝。",
        audioToSpeak = "天空很蓝。"
    ),
    Exercise(
        id = "u137_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天上有星星。",
        targetPinyin = "Tiānshàng yǒu xīngxing.",
        targetTranslation = "Di langit ada bintang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "天上:Tiānshàng", "星星。:xīngxing."),
        correctAnswer = "天上,有,星星。",
        audioToSpeak = "天上有星星。"
    ),
    Exercise(
        id = "u137_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天空很蓝。",
        targetPinyin = "Tiānkōng hěn lán.",
        targetTranslation = "Langit sangat biru.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天空:Tiānkōng", "蓝。:lán.", "很:hěn", "有:yǒu"),
        correctAnswer = "天空,蓝。",
        audioToSpeak = "天空很蓝。"
    ),
    Exercise(
        id = "u137_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天上有星星。",
        targetPinyin = "Tiānshàng yǒu xīngxing.",
        targetTranslation = "Di langit ada bintang.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天上:Tiānshàng", "星星。:xīngxing.", "有:yǒu", "很:hěn"),
        correctAnswer = "天上,星星。",
        audioToSpeak = "天上有星星。"
    ),
    Exercise(
        id = "u137_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天空",
        targetPinyin = "tiānkōng",
        targetTranslation = "langit",
        correctAnswer = "langit",
        audioToSpeak = "天空",
        pictureOptions = listOf(
            PictureOption("u137_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s1_p1_opt1_1", "langit", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u137_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        targetTranslation = "di langit",
        correctAnswer = "di langit",
        audioToSpeak = "天上",
        pictureOptions = listOf(
            PictureOption("u137_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u137_s1_p1_opt2_1", "di langit", "", R.drawable.art_weather_sunny, true),
            PictureOption("u137_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u137_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明星",
        targetPinyin = "míngxīng",
        targetTranslation = "bintang, selebritas",
        correctAnswer = "bintang, selebritas",
        audioToSpeak = "明星",
        pictureOptions = listOf(
            PictureOption("u137_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s1_p1_q3_pc1_opt1", "bintang, selebritas", "", R.drawable.art_sun_morning, true),
            PictureOption("u137_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s1_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u137_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s1_p1_m3_1", "天空", "tiānkōng", "langit"),
            MatchPairItem("u137_s1_p1_m3_2", "天上", "tiānshàng", "di langit"),
            MatchPairItem("u137_s1_p1_m3_3", "明星", "míngxīng", "bintang, selebritas")
        )
    ),

    Exercise(
        id = "u137_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langit",
        sentenceWithBlank = "天空 (________)",
        targetHanzi = "天空",
        targetPinyin = "tiānkōng",
        correctAnswer = "tiankong",
        keyboardKeys = listOf("t", "i", "a", "n", "k", "o", "g", "e", "u", "h", "s", "l"),
        audioToSpeak = "天空"
    ),

    Exercise(
        id = "u137_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di langit",
        sentenceWithBlank = "天上 (________)",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        correctAnswer = "tianshang",
        keyboardKeys = listOf("t", "i", "a", "n", "s", "h", "g", "e", "o", "u", "l", "m"),
        audioToSpeak = "天上"
    ),

    Exercise(
        id = "u137_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天空 很 蓝。",
        targetPinyin = "Tiānkōng hěn lán.",
        targetTranslation = "Langit sangat biru.",
        correctAnswer = "Langit sangat biru.",
        audioToSpeak = "天空很蓝。",
        options = listOf(
            "Langit sangat biru.",
            "Di luar turun hujan badai.",
            "Hari ini ada kabut tebal.",
            "Air hujan jatuh di atas pohon hijau."
        )
    ),

    Exercise(
        id = "u137_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天上 有 星星。",
        targetPinyin = "Tiānshàng yǒu xīngxing.",
        targetTranslation = "Di langit ada bintang.",
        correctAnswer = "Di langit ada bintang.",
        illustrationRes = 0,
        audioToSpeak = "天上有星星。",
        options = listOf(
            "Di langit ada bintang.",
            "Air hujan jatuh di atas pohon hijau.",
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Cuaca hari ini menghangat."
        )
    ),

    Exercise(
        id = "u137_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit sangat biru.",
        targetHanzi = "天空 很 蓝。",
        targetPinyin = "Tiānkōng hěn lán.",
        wordChips = listOf("很:hěn", "蓝。:lán.", "天空:Tiānkōng"),
        correctAnswer = "天空,很,蓝。",
        illustrationRes = 0,
        audioToSpeak = "天空很蓝。"
    ),

    Exercise(
        id = "u137_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit ada bintang.",
        targetHanzi = "天上 有 星星。",
        targetPinyin = "Tiānshàng yǒu xīngxing.",
        wordChips = listOf("有:yǒu", "天上:Tiānshàng", "星星。:xīngxing."),
        correctAnswer = "天上,有,星星。",
        audioToSpeak = "天上有星星。"
    )
)

val bab137Stage1Part2Exercises = listOf(
    Exercise(
        id = "u137_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        targetTranslation = "di langit",
        correctAnswer = "di langit",
        audioToSpeak = "天上",
        pictureOptions = listOf(
            PictureOption("u137_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u137_s1_p2_opt1_1", "di langit", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u137_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明星",
        targetPinyin = "míngxīng",
        targetTranslation = "bintang, selebritas",
        correctAnswer = "bintang, selebritas",
        audioToSpeak = "明星",
        pictureOptions = listOf(
            PictureOption("u137_s1_p2_opt2_1", "bintang, selebritas", "", R.drawable.art_sun_morning, true),
            PictureOption("u137_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u137_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u137_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u137_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天空",
        targetPinyin = "tiānkōng",
        targetTranslation = "langit",
        correctAnswer = "langit",
        audioToSpeak = "天空",
        pictureOptions = listOf(
            PictureOption("u137_s1_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s1_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s1_p2_q3_pc1_opt2", "langit", "", R.drawable.art_weather_sunny, true)
        )
    ),
    Exercise(
        id = "u137_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s1_p2_m3_1", "天空", "tiānkōng", "langit"),
            MatchPairItem("u137_s1_p2_m3_2", "天上", "tiānshàng", "di langit"),
            MatchPairItem("u137_s1_p2_m3_3", "明星", "míngxīng", "bintang, selebritas")
        )
    ),

    Exercise(
        id = "u137_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di langit",
        sentenceWithBlank = "天上 (________)",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        correctAnswer = "tianshang",
        keyboardKeys = listOf("t", "i", "a", "n", "s", "h", "g", "e", "o", "u", "l", "m"),
        audioToSpeak = "天上"
    ),

    Exercise(
        id = "u137_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bintang, selebritas",
        sentenceWithBlank = "明星 (________)",
        targetHanzi = "明星",
        targetPinyin = "míngxīng",
        correctAnswer = "mingxing",
        keyboardKeys = listOf("m", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "明星"
    ),

    Exercise(
        id = "u137_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 一位 有名 的 明星。",
        targetPinyin = "Tā shì yīwèi yǒumíng de míngxīng.",
        targetTranslation = "Dia adalah seorang selebritas terkenal.",
        correctAnswer = "Dia adalah seorang selebritas terkenal.",
        audioToSpeak = "她是一位有名的明星。",
        options = listOf(
            "Dia adalah seorang selebritas terkenal.",
            "Hari ini ada kabut tebal.",
            "Air hujan jatuh di atas pohon hijau.",
            "Berkendara saat berkabut tebal harus hati-hati."
        )
    ),

    Exercise(
        id = "u137_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 天空 中 云 很 美。",
        targetPinyin = "Jīntiān tiānkōng zhōng yún hěn měi.",
        targetTranslation = "Awan di langit hari ini sangat indah.",
        correctAnswer = "Awan di langit hari ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "今天天空中云很美。",
        options = listOf(
            "Awan di langit hari ini sangat indah.",
            "Berkendara saat berkabut tebal harus hati-hati.",
            "Cuaca hari ini menghangat.",
            "Saya suka makan es krim."
        )
    ),

    Exercise(
        id = "u137_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah seorang selebritas terkenal.",
        targetHanzi = "她 是 一位 有名 的 明星。",
        targetPinyin = "Tā shì yīwèi yǒumíng de míngxīng.",
        wordChips = listOf("是:shì", "的:de", "一位:yīwèi", "她:Tā", "有名:yǒumíng", "明星。:míngxīng."),
        correctAnswer = "她,是,一位,有名,的,明星。",
        illustrationRes = 0,
        audioToSpeak = "她是一位有名的明星。"
    ),

    Exercise(
        id = "u137_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan di langit hari ini sangat indah.",
        targetHanzi = "今天 天空 中 云 很 美。",
        targetPinyin = "Jīntiān tiānkōng zhōng yún hěn měi.",
        wordChips = listOf("很:hěn", "今天:Jīntiān", "中:zhōng", "美。:měi.", "云:yún", "天空:tiānkōng"),
        correctAnswer = "今天,天空,中,云,很,美。",
        audioToSpeak = "今天天空中云很美。"
    )
)
