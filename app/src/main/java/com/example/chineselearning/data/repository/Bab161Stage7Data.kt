package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage7Part1Exercises = listOf(
    Exercise(
        id = "u161_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小鸟有两只翅膀。",
        targetPinyin = "Xiǎoniǎo yǒu liǎng zhī chìbǎng.",
        targetTranslation = "Burung kecil punya dua sayap.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("翅膀。:chìbǎng.", "两:liǎng", "只:zhī", "小鸟:Xiǎoniǎo", "有:yǒu"),
        correctAnswer = "小鸟,有,两,只,翅膀。",
        audioToSpeak = "小鸟有两只翅膀。"
    ),
    Exercise(
        id = "u161_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他毕竟还是孩子。",
        targetPinyin = "Tā bìjìng hái shì háizi.",
        targetTranslation = "Bagaimanapun juga dia masih anak-anak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "是:shì", "还:hái", "毕竟:bìjìng", "孩子。:háizi."),
        correctAnswer = "他,毕竟,还,是,孩子。",
        audioToSpeak = "他毕竟还是孩子。"
    ),
    Exercise(
        id = "u161_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小鸟有两只翅膀。",
        targetPinyin = "Xiǎoniǎo yǒu liǎng zhī chìbǎng.",
        targetTranslation = "Burung kecil punya dua sayap.",
        sentenceWithBlank = "____ 有 两 只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小鸟:Xiǎoniǎo", "翅膀。:chìbǎng.", "两:liǎng", "只:zhī"),
        correctAnswer = "小鸟,翅膀。",
        audioToSpeak = "小鸟有两只翅膀。"
    ),
    Exercise(
        id = "u161_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他毕竟还是孩子。",
        targetPinyin = "Tā bìjìng hái shì háizi.",
        targetTranslation = "Bagaimanapun juga dia masih anak-anak.",
        sentenceWithBlank = "____ 毕竟 还 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "孩子。:háizi.", "是:shì", "还:hái"),
        correctAnswer = "他,孩子。",
        audioToSpeak = "他毕竟还是孩子。"
    ),
    Exercise(
        id = "u161_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕竟",
        targetPinyin = "bìjìng",
        targetTranslation = "Bagaimanapun juga",
        correctAnswer = "Bagaimanapun juga",
        audioToSpeak = "毕竟",
        pictureOptions = listOf(
            PictureOption("u161_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s7_p1_opt1_1", "Bagaimanapun juga", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u161_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        targetTranslation = "Sayap",
        correctAnswer = "Sayap",
        audioToSpeak = "翅膀",
        pictureOptions = listOf(
            PictureOption("u161_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u161_s7_p1_opt2_1", "Sayap", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u161_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s7_p1_m3_1", "毕竟", "bìjìng", "Bagaimanapun juga"),
            MatchPairItem("u161_s7_p1_m3_2", "翅膀", "chìbǎng", "Sayap")
        )
    ),

    Exercise(
        id = "u161_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagaimanapun juga",
        sentenceWithBlank = "毕竟 (________)",
        targetHanzi = "毕竟",
        targetPinyin = "bìjìng",
        correctAnswer = "bijing",
        keyboardKeys = listOf("b", "i", "j", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "毕竟"
    ),

    Exercise(
        id = "u161_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sayap",
        sentenceWithBlank = "翅膀 (________)",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        correctAnswer = "chibang",
        keyboardKeys = listOf("c", "h", "i", "b", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "翅膀"
    ),

    Exercise(
        id = "u161_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小鸟 有 两 只 翅膀。",
        targetPinyin = "Xiǎoniǎo yǒu liǎng zhī chìbǎng.",
        targetTranslation = "Burung kecil punya dua sayap.",
        correctAnswer = "Burung kecil punya dua sayap.",
        audioToSpeak = "小鸟有两只翅膀。",
        options = listOf(
            "Burung kecil punya dua sayap.",
            "Tidur cepat dan bangun pagi baik untuk tubuh.",
            "Transportasi di sini sangat praktis.",
            "Saya sudah memesan kamar."
        )
    ),

    Exercise(
        id = "u161_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 毕竟 还 是 孩子。",
        targetPinyin = "Tā bìjìng hái shì háizi.",
        targetTranslation = "Bagaimanapun juga dia masih anak-anak.",
        correctAnswer = "Bagaimanapun juga dia masih anak-anak.",
        illustrationRes = 0,
        audioToSpeak = "他毕竟还是孩子。",
        options = listOf(
            "Bagaimanapun juga dia masih anak-anak.",
            "Tolong jangan memakai tas untuk menandai kursi.",
            "Burung kecil punya dua sayap.",
            "Jangan marah, bagaimanapun juga dia masih kecil."
        )
    ),

    Exercise(
        id = "u161_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Burung kecil punya dua sayap.",
        targetHanzi = "小鸟 有 两 只 翅膀。",
        targetPinyin = "Xiǎoniǎo yǒu liǎng zhī chìbǎng.",
        wordChips = listOf("翅膀。:chìbǎng.", "两:liǎng", "只:zhī", "小鸟:Xiǎoniǎo", "有:yǒu"),
        correctAnswer = "小鸟,有,两,只,翅膀。",
        illustrationRes = 0,
        audioToSpeak = "小鸟有两只翅膀。"
    ),

    Exercise(
        id = "u161_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimanapun juga dia masih anak-anak.",
        targetHanzi = "他 毕竟 还 是 孩子。",
        targetPinyin = "Tā bìjìng hái shì háizi.",
        wordChips = listOf("他:Tā", "是:shì", "还:hái", "毕竟:bìjìng", "孩子。:háizi."),
        correctAnswer = "他,毕竟,还,是,孩子。",
        audioToSpeak = "他毕竟还是孩子。"
    )
)

val bab161Stage7Part2Exercises = listOf(
    Exercise(
        id = "u161_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        targetTranslation = "Sayap",
        correctAnswer = "Sayap",
        audioToSpeak = "翅膀",
        pictureOptions = listOf(
            PictureOption("u161_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u161_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s7_p2_opt1_1", "Sayap", "", R.drawable.art_edu_study, true),
            PictureOption("u161_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u161_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毕竟",
        targetPinyin = "bìjìng",
        targetTranslation = "Bagaimanapun juga",
        correctAnswer = "Bagaimanapun juga",
        audioToSpeak = "毕竟",
        pictureOptions = listOf(
            PictureOption("u161_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s7_p2_q2_pc1_opt3", "Bagaimanapun juga", "", R.drawable.art_digi_internet, true),
            PictureOption("u161_s7_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u161_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s7_p2_m2_1", "毕竟", "bìjìng", "Bagaimanapun juga"),
            MatchPairItem("u161_s7_p2_m2_2", "翅膀", "chìbǎng", "Sayap")
        )
    ),

    Exercise(
        id = "u161_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sayap",
        sentenceWithBlank = "翅膀 (________)",
        targetHanzi = "翅膀",
        targetPinyin = "chìbǎng",
        correctAnswer = "chibang",
        keyboardKeys = listOf("c", "h", "i", "b", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "翅膀"
    ),

    Exercise(
        id = "u161_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 生气了 他 毕竟 还 小。",
        targetPinyin = "Bié shēngqìle tā bìjìng hái xiǎo.",
        targetTranslation = "Jangan marah, bagaimanapun juga dia masih kecil.",
        correctAnswer = "Jangan marah, bagaimanapun juga dia masih kecil.",
        audioToSpeak = "别生气了他毕竟还小。",
        options = listOf(
            "Jangan marah, bagaimanapun juga dia masih kecil.",
            "Transportasi di sini sangat praktis.",
            "Saya sudah memesan kamar.",
            "Ponsel bisa menerima pesan dengan sangat cepat."
        )
    ),

    Exercise(
        id = "u161_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这只 白色 小鸟的 翅膀 很 美。",
        targetPinyin = "Zhèzhī báisè xiǎoniǎode chìbǎng hěn měi.",
        targetTranslation = "Sayap burung putih kecil ini sangat indah.",
        correctAnswer = "Sayap burung putih kecil ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这只白色小鸟的翅膀很美。",
        options = listOf(
            "Sayap burung putih kecil ini sangat indah.",
            "Burung kecil punya dua sayap.",
            "Bagaimanapun juga dia masih anak-anak.",
            "Jangan marah, bagaimanapun juga dia masih kecil."
        )
    ),

    Exercise(
        id = "u161_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan marah, bagaimanapun juga dia masih kecil.",
        targetHanzi = "别 生气了 他 毕竟 还 小。",
        targetPinyin = "Bié shēngqìle tā bìjìng hái xiǎo.",
        wordChips = listOf("还:hái", "别:Bié", "小。:xiǎo.", "毕竟:bìjìng", "他:tā", "生气了:shēngqìle"),
        correctAnswer = "别,生气了,他,毕竟,还,小。",
        illustrationRes = 0,
        audioToSpeak = "别生气了他毕竟还小。"
    ),

    Exercise(
        id = "u161_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayap burung putih kecil ini sangat indah.",
        targetHanzi = "这只 白色 小鸟的 翅膀 很 美。",
        targetPinyin = "Zhèzhī báisè xiǎoniǎode chìbǎng hěn měi.",
        wordChips = listOf("美。:měi.", "很:hěn", "翅膀:chìbǎng", "小鸟的:xiǎoniǎode", "白色:báisè", "这只:Zhèzhī"),
        correctAnswer = "这只,白色,小鸟的,翅膀,很,美。",
        audioToSpeak = "这只白色小鸟的翅膀很美。"
    )
)
