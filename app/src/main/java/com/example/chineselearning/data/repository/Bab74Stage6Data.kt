package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab74Stage6Part1Exercises = listOf(
    Exercise(
        id = "u74_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的背包很重。",
        targetPinyin = "Wǒde bēibāo hěn zhòng.",
        targetTranslation = "Tas ransel saya sangat berat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我的:Wǒde", "重。:zhòng.", "很:hěn", "背包:bēibāo"),
        correctAnswer = "我的,背包,很,重。",
        audioToSpeak = "我的背包很重。"
    ),
    Exercise(
        id = "u74_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新年发红包。",
        targetPinyin = "Xīnnián fā hóngbāo.",
        targetTranslation = "Tahun baru bagi-bagi angpao.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("红包。:hóngbāo.", "发:fā", "新年:Xīnnián"),
        correctAnswer = "新年,发,红包。",
        audioToSpeak = "新年发红包。"
    ),
    Exercise(
        id = "u74_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的背包很重。",
        targetPinyin = "Wǒde bēibāo hěn zhòng.",
        targetTranslation = "Tas ransel saya sangat berat.",
        sentenceWithBlank = "____ 背包 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "重。:zhòng.", "很:hěn", "背包:bēibāo"),
        correctAnswer = "我的,重。",
        audioToSpeak = "我的背包很重。"
    ),
    Exercise(
        id = "u74_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新年发红包。",
        targetPinyin = "Xīnnián fā hóngbāo.",
        targetTranslation = "Tahun baru bagi-bagi angpao.",
        sentenceWithBlank = "____ 发 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新年:Xīnnián", "红包。:hóngbāo.", "发:fā", "我的:Wǒde"),
        correctAnswer = "新年,红包。",
        audioToSpeak = "新年发红包。"
    ),
    Exercise(
        id = "u74_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背包",
        targetPinyin = "bēibāo",
        targetTranslation = "Tas ransel",
        correctAnswer = "Tas ransel",
        audioToSpeak = "背包",
        pictureOptions = listOf(
            PictureOption("u74_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u74_s6_p1_opt1_1", "Tas ransel", "", R.drawable.art_cloth_bag, true),
            PictureOption("u74_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u74_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        targetTranslation = "Sepatu kulit",
        correctAnswer = "Sepatu kulit",
        audioToSpeak = "皮鞋",
        pictureOptions = listOf(
            PictureOption("u74_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u74_s6_p1_opt2_3", "sepatu", "", R.drawable.art_nature_flower, false),
            PictureOption("u74_s6_p1_opt2_1", "Sepatu kulit", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u74_s6_p1_opt2_4", "bunga", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u74_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红包",
        targetPinyin = "hóngbāo",
        targetTranslation = "Amplop merah / angpao",
        correctAnswer = "Amplop merah / angpao",
        audioToSpeak = "红包",
        pictureOptions = listOf(
            PictureOption("u74_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u74_s6_p1_q3_pc1_opt1", "Amplop merah / angpao", "", R.drawable.art_cloth_bag, true)
        )
    ),
    Exercise(
        id = "u74_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s6_p1_m3_1", "背包", "bēibāo", "Tas ransel"),
            MatchPairItem("u74_s6_p1_m3_2", "皮鞋", "píxié", "Sepatu kulit"),
            MatchPairItem("u74_s6_p1_m3_3", "红包", "hóngbāo", "Amplop merah / angpao")
        )
    ),

    Exercise(
        id = "u74_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tas ransel",
        sentenceWithBlank = "背包 (________)",
        targetHanzi = "背包",
        targetPinyin = "bēibāo",
        correctAnswer = "beibao",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "背包"
    ),

    Exercise(
        id = "u74_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sepatu kulit",
        sentenceWithBlank = "皮鞋 (________)",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        correctAnswer = "pixie",
        keyboardKeys = listOf("p", "i", "x", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "皮鞋"
    ),

    Exercise(
        id = "u74_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 背包 很 重。",
        targetPinyin = "Wǒde bēibāo hěn zhòng.",
        targetTranslation = "Tas ransel saya sangat berat.",
        correctAnswer = "Tas ransel saya sangat berat.",
        audioToSpeak = "我的背包很重。",
        options = listOf(
            "Tas ransel saya sangat berat.",
            "Ukur suhu tubuh dulu ya.",
            "Di supermarket ada bermacam-macam buah segar.",
            "Musim dingin sudah tiba, harus memakai baju tebal."
        )
    ),

    Exercise(
        id = "u74_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新年 发 红包。",
        targetPinyin = "Xīnnián fā hóngbāo.",
        targetTranslation = "Tahun baru bagi-bagi angpao.",
        correctAnswer = "Tahun baru bagi-bagi angpao.",
        illustrationRes = 0,
        audioToSpeak = "新年发红包。",
        options = listOf(
            "Tahun baru bagi-bagi angpao.",
            "Tas ransel saya sangat berat.",
            "Dia memakai sepasang sepatu kulit hitam.",
            "Saat Imlek nenek memberi saya angpao."
        )
    ),

    Exercise(
        id = "u74_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tas ransel saya sangat berat.",
        targetHanzi = "我的 背包 很 重。",
        targetPinyin = "Wǒde bēibāo hěn zhòng.",
        wordChips = listOf("我的:Wǒde", "重。:zhòng.", "很:hěn", "背包:bēibāo"),
        correctAnswer = "我的,背包,很,重。",
        illustrationRes = 0,
        audioToSpeak = "我的背包很重。"
    ),

    Exercise(
        id = "u74_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun baru bagi-bagi angpao.",
        targetHanzi = "新年 发 红包。",
        targetPinyin = "Xīnnián fā hóngbāo.",
        wordChips = listOf("红包。:hóngbāo.", "发:fā", "新年:Xīnnián"),
        correctAnswer = "新年,发,红包。",
        audioToSpeak = "新年发红包。"
    )
)

val bab74Stage6Part2Exercises = listOf(
    Exercise(
        id = "u74_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        targetTranslation = "Sepatu kulit",
        correctAnswer = "Sepatu kulit",
        audioToSpeak = "皮鞋",
        pictureOptions = listOf(
            PictureOption("u74_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s6_p2_opt1_1", "Sepatu kulit", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u74_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u74_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u74_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红包",
        targetPinyin = "hóngbāo",
        targetTranslation = "Amplop merah / angpao",
        correctAnswer = "Amplop merah / angpao",
        audioToSpeak = "红包",
        pictureOptions = listOf(
            PictureOption("u74_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u74_s6_p2_opt2_1", "Amplop merah / angpao", "", R.drawable.art_cloth_bag, true),
            PictureOption("u74_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u74_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背包",
        targetPinyin = "bēibāo",
        targetTranslation = "Tas ransel",
        correctAnswer = "Tas ransel",
        audioToSpeak = "背包",
        pictureOptions = listOf(
            PictureOption("u74_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u74_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u74_s6_p2_q3_pc1_opt1", "Tas ransel", "", R.drawable.art_cloth_bag, true)
        )
    ),
    Exercise(
        id = "u74_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s6_p2_m3_1", "背包", "bēibāo", "Tas ransel"),
            MatchPairItem("u74_s6_p2_m3_2", "皮鞋", "píxié", "Sepatu kulit"),
            MatchPairItem("u74_s6_p2_m3_3", "红包", "hóngbāo", "Amplop merah / angpao")
        )
    ),

    Exercise(
        id = "u74_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sepatu kulit",
        sentenceWithBlank = "皮鞋 (________)",
        targetHanzi = "皮鞋",
        targetPinyin = "píxié",
        correctAnswer = "pixie",
        keyboardKeys = listOf("p", "i", "x", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "皮鞋"
    ),

    Exercise(
        id = "u74_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amplop merah / angpao",
        sentenceWithBlank = "红包 (________)",
        targetHanzi = "红包",
        targetPinyin = "hóngbāo",
        correctAnswer = "hongbao",
        keyboardKeys = listOf("h", "o", "n", "g", "b", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "红包"
    ),

    Exercise(
        id = "u74_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 穿着 一双 黑色 皮鞋。",
        targetPinyin = "Tā chuānzhe yīshuāng hēisè píxié.",
        targetTranslation = "Dia memakai sepasang sepatu kulit hitam.",
        correctAnswer = "Dia memakai sepasang sepatu kulit hitam.",
        audioToSpeak = "他穿着一双黑色皮鞋。",
        options = listOf(
            "Dia memakai sepasang sepatu kulit hitam.",
            "Di supermarket ada bermacam-macam buah segar.",
            "Musim dingin sudah tiba, harus memakai baju tebal.",
            "Koper ini sangat ringan."
        )
    ),

    Exercise(
        id = "u74_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过年 时 奶奶 给 我 红包。",
        targetPinyin = "Guònián shí nǎinai gěi wǒ hóngbāo.",
        targetTranslation = "Saat Imlek nenek memberi saya angpao.",
        correctAnswer = "Saat Imlek nenek memberi saya angpao.",
        illustrationRes = 0,
        audioToSpeak = "过年时奶奶给我红包。",
        options = listOf(
            "Saat Imlek nenek memberi saya angpao.",
            "Tahun baru bagi-bagi angpao.",
            "Dia memakai sepasang sepatu kulit hitam.",
            "Mari kita diskusikan sebentar."
        )
    ),

    Exercise(
        id = "u74_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memakai sepasang sepatu kulit hitam.",
        targetHanzi = "他 穿着 一双 黑色 皮鞋。",
        targetPinyin = "Tā chuānzhe yīshuāng hēisè píxié.",
        wordChips = listOf("穿着:chuānzhe", "黑色:hēisè", "他:Tā", "皮鞋。:píxié.", "一双:yīshuāng"),
        correctAnswer = "他,穿着,一双,黑色,皮鞋。",
        illustrationRes = 0,
        audioToSpeak = "他穿着一双黑色皮鞋。"
    ),

    Exercise(
        id = "u74_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Imlek nenek memberi saya angpao.",
        targetHanzi = "过年 时 奶奶 给 我 红包。",
        targetPinyin = "Guònián shí nǎinai gěi wǒ hóngbāo.",
        wordChips = listOf("给:gěi", "时:shí", "奶奶:nǎinai", "红包。:hóngbāo.", "我:wǒ", "过年:Guònián"),
        correctAnswer = "过年,时,奶奶,给,我,红包。",
        audioToSpeak = "过年时奶奶给我红包。"
    )
)
