package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage4Part1Exercises = listOf(
    Exercise(
        id = "u74_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书很厚。",
        targetPinyin = "Zhèběn shū hěn hòu.",
        targetTranslation = "Buku ini sangat tebal.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("厚。:hòu.", "这本:Zhèběn", "书:shū", "很:hěn"),
        correctAnswer = "这本,书,很,厚。",
        audioToSpeak = "这本书很厚。"
    ),
    Exercise(
        id = "u74_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "先量一下体温。",
        targetPinyin = "Xiān liáng yīxià tǐwēn.",
        targetTranslation = "Ukur suhu tubuh dulu ya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("先:Xiān", "一下:yīxià", "量:liáng", "体温。:tǐwēn."),
        correctAnswer = "先,量,一下,体温。",
        audioToSpeak = "先量一下体温。"
    ),
    Exercise(
        id = "u74_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书很厚。",
        targetPinyin = "Zhèběn shū hěn hòu.",
        targetTranslation = "Buku ini sangat tebal.",
        sentenceWithBlank = "____ 书 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "厚。:hòu.", "书:shū", "很:hěn"),
        correctAnswer = "这本,厚。",
        audioToSpeak = "这本书很厚。"
    ),
    Exercise(
        id = "u74_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "先量一下体温。",
        targetPinyin = "Xiān liáng yīxià tǐwēn.",
        targetTranslation = "Ukur suhu tubuh dulu ya.",
        sentenceWithBlank = "____ 量 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("先:Xiān", "体温。:tǐwēn.", "一下:yīxià", "量:liáng"),
        correctAnswer = "先,体温。",
        audioToSpeak = "先量一下体温。"
    ),
    Exercise(
        id = "u74_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各种",
        targetPinyin = "gèzhǒng",
        targetTranslation = "Bermacam-macam",
        correctAnswer = "Bermacam-macam",
        audioToSpeak = "各种",
        pictureOptions = listOf(
            PictureOption("u74_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s4_p1_opt1_1", "Bermacam-macam", "", R.drawable.art_nature_flower, true),
            PictureOption("u74_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u74_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liáng",
        targetTranslation = "Mengukur",
        correctAnswer = "Mengukur",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u74_s4_p1_opt2_1", "Mengukur", "", R.drawable.art_body_height, true),
            PictureOption("u74_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u74_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u74_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u74_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚",
        targetPinyin = "hòu",
        targetTranslation = "Tebal",
        correctAnswer = "Tebal",
        audioToSpeak = "厚",
        pictureOptions = listOf(
            PictureOption("u74_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u74_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s4_p1_q3_pc1_opt2", "Tebal", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u74_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p1_m3_1", "各种", "gèzhǒng", "Bermacam-macam"),
            MatchPairItem("u74_s4_p1_m3_2", "量", "liáng", "Mengukur"),
            MatchPairItem("u74_s4_p1_m3_3", "厚", "hòu", "Tebal")
        )
    ),

    Exercise(
        id = "u74_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermacam-macam",
        sentenceWithBlank = "各种 (________)",
        targetHanzi = "各种",
        targetPinyin = "gèzhǒng",
        correctAnswer = "gezhong",
        keyboardKeys = listOf("g", "e", "z", "h", "o", "n", "a", "i", "u", "s", "t", "l"),
        audioToSpeak = "各种"
    ),

    Exercise(
        id = "u74_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengukur",
        sentenceWithBlank = "量 (________)",
        targetHanzi = "量",
        targetPinyin = "liáng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "量"
    ),

    Exercise(
        id = "u74_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 很 厚。",
        targetPinyin = "Zhèběn shū hěn hòu.",
        targetTranslation = "Buku ini sangat tebal.",
        correctAnswer = "Buku ini sangat tebal.",
        audioToSpeak = "这本书很厚。",
        options = listOf(
            "Buku ini sangat tebal.",
            "Bahannya sudah siap.",
            "Hal ini menimbulkan pengaruh yang sangat besar.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan."
        )
    ),

    Exercise(
        id = "u74_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "先 量 一下 体温。",
        targetPinyin = "Xiān liáng yīxià tǐwēn.",
        targetTranslation = "Ukur suhu tubuh dulu ya.",
        correctAnswer = "Ukur suhu tubuh dulu ya.",
        illustrationRes = 0,
        audioToSpeak = "先量一下体温。",
        options = listOf(
            "Ukur suhu tubuh dulu ya.",
            "Musim dingin sudah tiba, harus memakai baju tebal.",
            "Koper ini sangat ringan.",
            "Perut saya agak tidak nyaman."
        )
    ),

    Exercise(
        id = "u74_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini sangat tebal.",
        targetHanzi = "这本 书 很 厚。",
        targetPinyin = "Zhèběn shū hěn hòu.",
        wordChips = listOf("厚。:hòu.", "这本:Zhèběn", "书:shū", "很:hěn"),
        correctAnswer = "这本,书,很,厚。",
        illustrationRes = 0,
        audioToSpeak = "这本书很厚。"
    ),

    Exercise(
        id = "u74_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ukur suhu tubuh dulu ya.",
        targetHanzi = "先 量 一下 体温。",
        targetPinyin = "Xiān liáng yīxià tǐwēn.",
        wordChips = listOf("先:Xiān", "一下:yīxià", "量:liáng", "体温。:tǐwēn."),
        correctAnswer = "先,量,一下,体温。",
        audioToSpeak = "先量一下体温。"
    )
)

val bab74Stage4Part2Exercises = listOf(
    Exercise(
        id = "u74_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liáng",
        targetTranslation = "Mengukur",
        correctAnswer = "Mengukur",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u74_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s4_p2_opt1_1", "Mengukur", "", R.drawable.art_body_height, true),
            PictureOption("u74_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u74_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚",
        targetPinyin = "hòu",
        targetTranslation = "Tebal",
        correctAnswer = "Tebal",
        audioToSpeak = "厚",
        pictureOptions = listOf(
            PictureOption("u74_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u74_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u74_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s4_p2_opt2_1", "Tebal", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u74_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各种",
        targetPinyin = "gèzhǒng",
        targetTranslation = "Bermacam-macam",
        correctAnswer = "Bermacam-macam",
        audioToSpeak = "各种",
        pictureOptions = listOf(
            PictureOption("u74_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s4_p2_q3_pc1_opt2", "Bermacam-macam", "", R.drawable.art_nature_flower, true),
            PictureOption("u74_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u74_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s4_p2_m3_1", "各种", "gèzhǒng", "Bermacam-macam"),
            MatchPairItem("u74_s4_p2_m3_2", "量", "liáng", "Mengukur"),
            MatchPairItem("u74_s4_p2_m3_3", "厚", "hòu", "Tebal")
        )
    ),

    Exercise(
        id = "u74_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengukur",
        sentenceWithBlank = "量 (________)",
        targetHanzi = "量",
        targetPinyin = "liáng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "量"
    ),

    Exercise(
        id = "u74_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tebal",
        sentenceWithBlank = "厚 (________)",
        targetHanzi = "厚",
        targetPinyin = "hòu",
        correctAnswer = "hou",
        keyboardKeys = listOf("h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "厚"
    ),

    Exercise(
        id = "u74_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 里 有 各种 新鲜 水果。",
        targetPinyin = "Chāoshì lǐ yǒu gèzhǒng xīnxiān shuǐguǒ.",
        targetTranslation = "Di supermarket ada bermacam-macam buah segar.",
        correctAnswer = "Di supermarket ada bermacam-macam buah segar.",
        audioToSpeak = "超市里有各种新鲜水果。",
        options = listOf(
            "Di supermarket ada bermacam-macam buah segar.",
            "Hal ini menimbulkan pengaruh yang sangat besar.",
            "Meja ini dibuat menggunakan bahan ramah lingkungan.",
            "Buku ini sangat tebal."
        )
    ),

    Exercise(
        id = "u74_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冬天 冷了， 要 穿 厚 衣服。",
        targetPinyin = "Dōngtiān lěngle, yào chuān hòu yīfu.",
        targetTranslation = "Musim dingin sudah tiba, harus memakai baju tebal.",
        correctAnswer = "Musim dingin sudah tiba, harus memakai baju tebal.",
        illustrationRes = 0,
        audioToSpeak = "冬天冷了，要穿厚衣服。",
        options = listOf(
            "Musim dingin sudah tiba, harus memakai baju tebal.",
            "Koper ini sangat ringan.",
            "Perut saya agak tidak nyaman.",
            "Setelah selesai ujian saya merasa sangat lega."
        )
    ),

    Exercise(
        id = "u74_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di supermarket ada bermacam-macam buah segar.",
        targetHanzi = "超市 里 有 各种 新鲜 水果。",
        targetPinyin = "Chāoshì lǐ yǒu gèzhǒng xīnxiān shuǐguǒ.",
        wordChips = listOf("各种:gèzhǒng", "新鲜:xīnxiān", "有:yǒu", "超市:Chāoshì", "里:lǐ", "水果。:shuǐguǒ."),
        correctAnswer = "超市,里,有,各种,新鲜,水果。",
        illustrationRes = 0,
        audioToSpeak = "超市里有各种新鲜水果。"
    ),

    Exercise(
        id = "u74_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin sudah tiba, harus memakai baju tebal.",
        targetHanzi = "冬天 冷了， 要 穿 厚 衣服。",
        targetPinyin = "Dōngtiān lěngle, yào chuān hòu yīfu.",
        wordChips = listOf("冷了，:lěngle,", "要:yào", "穿:chuān", "冬天:Dōngtiān", "厚:hòu", "衣服。:yīfu."),
        correctAnswer = "冬天,冷了，,要,穿,厚,衣服。",
        audioToSpeak = "冬天冷了，要穿厚衣服。"
    )
)
