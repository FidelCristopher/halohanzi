package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab136Stage7Part1Exercises = listOf(
    Exercise(
        id = "u136_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想剪头发。",
        targetPinyin = "Wǒ xiǎng jiǎn tóufa.",
        targetTranslation = "Saya ingin memotong rambut.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("剪:jiǎn", "想:xiǎng", "头发。:tóufa.", "我:Wǒ"),
        correctAnswer = "我,想,剪,头发。",
        audioToSpeak = "我想剪头发。"
    ),
    Exercise(
        id = "u136_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗咬苹果。",
        targetPinyin = "Xiǎogǒu yǎo píngguǒ.",
        targetTranslation = "Anjing kecil menggigit apel.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("苹果。:píngguǒ.", "小狗:Xiǎogǒu", "咬:yǎo"),
        correctAnswer = "小狗,咬,苹果。",
        audioToSpeak = "小狗咬苹果。"
    ),
    Exercise(
        id = "u136_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想剪头发。",
        targetPinyin = "Wǒ xiǎng jiǎn tóufa.",
        targetTranslation = "Saya ingin memotong rambut.",
        sentenceWithBlank = "____ 想 剪 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "头发。:tóufa.", "剪:jiǎn", "想:xiǎng"),
        correctAnswer = "我,头发。",
        audioToSpeak = "我想剪头发。"
    ),
    Exercise(
        id = "u136_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗咬苹果。",
        targetPinyin = "Xiǎogǒu yǎo píngguǒ.",
        targetTranslation = "Anjing kecil menggigit apel.",
        sentenceWithBlank = "____ 咬 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "苹果。:píngguǒ.", "咬:yǎo", "剪:jiǎn"),
        correctAnswer = "小狗,苹果。",
        audioToSpeak = "小狗咬苹果。"
    ),
    Exercise(
        id = "u136_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪",
        targetPinyin = "jiǎn",
        targetTranslation = "menggunting, memotong",
        correctAnswer = "menggunting, memotong",
        audioToSpeak = "剪",
        pictureOptions = listOf(
            PictureOption("u136_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s7_p1_opt1_1", "menggunting, memotong", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u136_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        targetTranslation = "menggigit",
        correctAnswer = "menggigit",
        audioToSpeak = "咬",
        pictureOptions = listOf(
            PictureOption("u136_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s7_p1_opt2_1", "menggigit", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u136_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u136_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s7_p1_m3_1", "剪", "jiǎn", "menggunting, memotong"),
            MatchPairItem("u136_s7_p1_m3_2", "咬", "yǎo", "menggigit")
        )
    ),

    Exercise(
        id = "u136_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunting, memotong",
        sentenceWithBlank = "剪 (________)",
        targetHanzi = "剪",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "剪"
    ),

    Exercise(
        id = "u136_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggigit",
        sentenceWithBlank = "咬 (________)",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "咬"
    ),

    Exercise(
        id = "u136_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 剪 头发。",
        targetPinyin = "Wǒ xiǎng jiǎn tóufa.",
        targetTranslation = "Saya ingin memotong rambut.",
        correctAnswer = "Saya ingin memotong rambut.",
        audioToSpeak = "我想剪头发。",
        options = listOf(
            "Saya ingin memotong rambut.",
            "Semua orang menyukai keajaiban yang agung.",
            "Saya suka makan hidangan laut.",
            "Silakan pergi bertanya sebentar."
        )
    ),

    Exercise(
        id = "u136_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 咬 苹果。",
        targetPinyin = "Xiǎogǒu yǎo píngguǒ.",
        targetTranslation = "Anjing kecil menggigit apel.",
        correctAnswer = "Anjing kecil menggigit apel.",
        illustrationRes = 0,
        audioToSpeak = "小狗咬苹果。",
        options = listOf(
            "Anjing kecil menggigit apel.",
            "Para tamu datang satu per satu ke sini.",
            "Saya ingin memotong rambut.",
            "Ibu membantu adik laki-laki memotong rambut."
        )
    ),

    Exercise(
        id = "u136_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin memotong rambut.",
        targetHanzi = "我 想 剪 头发。",
        targetPinyin = "Wǒ xiǎng jiǎn tóufa.",
        wordChips = listOf("剪:jiǎn", "想:xiǎng", "头发。:tóufa.", "我:Wǒ"),
        correctAnswer = "我,想,剪,头发。",
        illustrationRes = 0,
        audioToSpeak = "我想剪头发。"
    ),

    Exercise(
        id = "u136_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anjing kecil menggigit apel.",
        targetHanzi = "小狗 咬 苹果。",
        targetPinyin = "Xiǎogǒu yǎo píngguǒ.",
        wordChips = listOf("苹果。:píngguǒ.", "小狗:Xiǎogǒu", "咬:yǎo"),
        correctAnswer = "小狗,咬,苹果。",
        audioToSpeak = "小狗咬苹果。"
    )
)

val bab136Stage7Part2Exercises = listOf(
    Exercise(
        id = "u136_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        targetTranslation = "menggigit",
        correctAnswer = "menggigit",
        audioToSpeak = "咬",
        pictureOptions = listOf(
            PictureOption("u136_s7_p2_opt1_1", "menggigit", "", R.drawable.art_digi_internet, true),
            PictureOption("u136_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u136_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u136_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪",
        targetPinyin = "jiǎn",
        targetTranslation = "menggunting, memotong",
        correctAnswer = "menggunting, memotong",
        audioToSpeak = "剪",
        pictureOptions = listOf(
            PictureOption("u136_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s7_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u136_s7_p2_q2_pc1_opt4", "menggunting, memotong", "", R.drawable.art_edu_classroom, true),
            PictureOption("u136_s7_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u136_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s7_p2_m2_1", "剪", "jiǎn", "menggunting, memotong"),
            MatchPairItem("u136_s7_p2_m2_2", "咬", "yǎo", "menggigit")
        )
    ),

    Exercise(
        id = "u136_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggigit",
        sentenceWithBlank = "咬 (________)",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "咬"
    ),

    Exercise(
        id = "u136_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 帮 弟弟 剪 了 头发。",
        targetPinyin = "Māma bāng dìdi jiǎn le tóufa.",
        targetTranslation = "Ibu membantu adik laki-laki memotong rambut.",
        correctAnswer = "Ibu membantu adik laki-laki memotong rambut.",
        audioToSpeak = "妈妈帮弟弟剪了头发。",
        options = listOf(
            "Ibu membantu adik laki-laki memotong rambut.",
            "Saya suka makan hidangan laut.",
            "Silakan pergi bertanya sebentar.",
            "Kami sedang melewati bea cukai di bandara."
        )
    ),

    Exercise(
        id = "u136_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 咬 了 一口 大 西瓜。",
        targetPinyin = "Tā yǎo le yīkǒu dà xīguā.",
        targetTranslation = "Dia menggigit sepotong semangka besar.",
        correctAnswer = "Dia menggigit sepotong semangka besar.",
        illustrationRes = 0,
        audioToSpeak = "他咬了一口大西瓜。",
        options = listOf(
            "Dia menggigit sepotong semangka besar.",
            "Saya ingin memotong rambut.",
            "Anjing kecil menggigit apel.",
            "Ibu membantu adik laki-laki memotong rambut."
        )
    ),

    Exercise(
        id = "u136_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membantu adik laki-laki memotong rambut.",
        targetHanzi = "妈妈 帮 弟弟 剪 了 头发。",
        targetPinyin = "Māma bāng dìdi jiǎn le tóufa.",
        wordChips = listOf("妈妈:Māma", "头发。:tóufa.", "帮:bāng", "剪:jiǎn", "弟弟:dìdi", "了:le"),
        correctAnswer = "妈妈,帮,弟弟,剪,了,头发。",
        illustrationRes = 0,
        audioToSpeak = "妈妈帮弟弟剪了头发。"
    ),

    Exercise(
        id = "u136_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menggigit sepotong semangka besar.",
        targetHanzi = "他 咬 了 一口 大 西瓜。",
        targetPinyin = "Tā yǎo le yīkǒu dà xīguā.",
        wordChips = listOf("一口:yīkǒu", "他:Tā", "西瓜。:xīguā.", "大:dà", "了:le", "咬:yǎo"),
        correctAnswer = "他,咬,了,一口,大,西瓜。",
        audioToSpeak = "他咬了一口大西瓜。"
    )
)
