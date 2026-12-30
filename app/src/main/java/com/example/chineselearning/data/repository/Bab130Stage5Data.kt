package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage5Part1Exercises = listOf(
    Exercise(
        id = "u130_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他经营一家餐厅。",
        targetPinyin = "Tā jīngyíng yìjiā cāntīng.",
        targetTranslation = "Dia mengelola sebuah restoran.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "经营:jīngyíng", "一家:yìjiā", "餐厅。:cāntīng."),
        correctAnswer = "他,经营,一家,餐厅。",
        audioToSpeak = "他经营一家餐厅。"
    ),
    Exercise(
        id = "u130_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次旅行收获很多。",
        targetPinyin = "Zhècì lǚxíng shōuhuò hěnduō.",
        targetTranslation = "Perjalanan ini memberi banyak pengalaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很多。:hěnduō.", "这次:Zhècì", "旅行:lǚxíng", "收获:shōuhuò"),
        correctAnswer = "这次,旅行,收获,很多。",
        audioToSpeak = "这次旅行收获很多。"
    ),
    Exercise(
        id = "u130_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他经营一家餐厅。",
        targetPinyin = "Tā jīngyíng yìjiā cāntīng.",
        targetTranslation = "Dia mengelola sebuah restoran.",
        sentenceWithBlank = "____ 经营 一家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "餐厅。:cāntīng.", "经营:jīngyíng", "一家:yìjiā"),
        correctAnswer = "他,餐厅。",
        audioToSpeak = "他经营一家餐厅。"
    ),
    Exercise(
        id = "u130_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次旅行收获很多。",
        targetPinyin = "Zhècì lǚxíng shōuhuò hěnduō.",
        targetTranslation = "Perjalanan ini memberi banyak pengalaman.",
        sentenceWithBlank = "____ 旅行 收获 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "很多。:hěnduō.", "旅行:lǚxíng", "收获:shōuhuò"),
        correctAnswer = "这次,很多。",
        audioToSpeak = "这次旅行收获很多。"
    ),
    Exercise(
        id = "u130_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培养",
        targetPinyin = "péiyǎng",
        targetTranslation = "membina, menumbuhkan",
        correctAnswer = "membina, menumbuhkan",
        audioToSpeak = "培养",
        pictureOptions = listOf(
            PictureOption("u130_s5_p1_opt1_1", "membina, menumbuhkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u130_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u130_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u130_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u130_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        targetTranslation = "mengelola, menjalankan",
        correctAnswer = "mengelola, menjalankan",
        audioToSpeak = "经营",
        pictureOptions = listOf(
            PictureOption("u130_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u130_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s5_p1_opt2_1", "mengelola, menjalankan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u130_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收获",
        targetPinyin = "shōuhuò",
        targetTranslation = "menuai, hasil",
        correctAnswer = "menuai, hasil",
        audioToSpeak = "收获",
        pictureOptions = listOf(
            PictureOption("u130_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u130_s5_p1_q3_pc1_opt4", "menuai, hasil", "", R.drawable.art_target_goal, true),
            PictureOption("u130_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u130_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u130_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s5_p1_m3_1", "培养", "péiyǎng", "membina, menumbuhkan"),
            MatchPairItem("u130_s5_p1_m3_2", "经营", "jīngyíng", "mengelola, menjalankan"),
            MatchPairItem("u130_s5_p1_m3_3", "收获", "shōuhuò", "menuai, hasil")
        )
    ),

    Exercise(
        id = "u130_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membina, menumbuhkan",
        sentenceWithBlank = "培养 (________)",
        targetHanzi = "培养",
        targetPinyin = "péiyǎng",
        correctAnswer = "peiyang",
        keyboardKeys = listOf("p", "e", "i", "y", "a", "n", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "培养"
    ),

    Exercise(
        id = "u130_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola, menjalankan",
        sentenceWithBlank = "经营 (________)",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        correctAnswer = "jingying",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经营"
    ),

    Exercise(
        id = "u130_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 经营 一家 餐厅。",
        targetPinyin = "Tā jīngyíng yìjiā cāntīng.",
        targetTranslation = "Dia mengelola sebuah restoran.",
        correctAnswer = "Dia mengelola sebuah restoran.",
        audioToSpeak = "他经营一家餐厅。",
        options = listOf(
            "Dia mengelola sebuah restoran.",
            "Akhir pekan minum teh di rumah sungguh nikmat.",
            "Dia gadis yang tegar.",
            "Air adalah kebutuhan pokok bertahan hidup."
        )
    ),

    Exercise(
        id = "u130_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 旅行 收获 很多。",
        targetPinyin = "Zhècì lǚxíng shōuhuò hěnduō.",
        targetTranslation = "Perjalanan ini memberi banyak pengalaman.",
        correctAnswer = "Perjalanan ini memberi banyak pengalaman.",
        illustrationRes = 0,
        audioToSpeak = "这次旅行收获很多。",
        options = listOf(
            "Perjalanan ini memberi banyak pengalaman.",
            "Kita sejak kecil harus membina kebiasaan baik.",
            "Musim gugur adalah musim petani memanen hasil.",
            "Hari ini kereta bawah tanah sesak sekali."
        )
    ),

    Exercise(
        id = "u130_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengelola sebuah restoran.",
        targetHanzi = "他 经营 一家 餐厅。",
        targetPinyin = "Tā jīngyíng yìjiā cāntīng.",
        wordChips = listOf("他:Tā", "经营:jīngyíng", "一家:yìjiā", "餐厅。:cāntīng."),
        correctAnswer = "他,经营,一家,餐厅。",
        illustrationRes = 0,
        audioToSpeak = "他经营一家餐厅。"
    ),

    Exercise(
        id = "u130_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perjalanan ini memberi banyak pengalaman.",
        targetHanzi = "这次 旅行 收获 很多。",
        targetPinyin = "Zhècì lǚxíng shōuhuò hěnduō.",
        wordChips = listOf("很多。:hěnduō.", "这次:Zhècì", "旅行:lǚxíng", "收获:shōuhuò"),
        correctAnswer = "这次,旅行,收获,很多。",
        audioToSpeak = "这次旅行收获很多。"
    )
)

val bab130Stage5Part2Exercises = listOf(
    Exercise(
        id = "u130_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        targetTranslation = "mengelola, menjalankan",
        correctAnswer = "mengelola, menjalankan",
        audioToSpeak = "经营",
        pictureOptions = listOf(
            PictureOption("u130_s5_p2_opt1_1", "mengelola, menjalankan", "", R.drawable.art_work_office, true),
            PictureOption("u130_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u130_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u130_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u130_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收获",
        targetPinyin = "shōuhuò",
        targetTranslation = "menuai, hasil",
        correctAnswer = "menuai, hasil",
        audioToSpeak = "收获",
        pictureOptions = listOf(
            PictureOption("u130_s5_p2_opt2_1", "menuai, hasil", "", R.drawable.art_target_goal, true),
            PictureOption("u130_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u130_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u130_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u130_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培养",
        targetPinyin = "péiyǎng",
        targetTranslation = "membina, menumbuhkan",
        correctAnswer = "membina, menumbuhkan",
        audioToSpeak = "培养",
        pictureOptions = listOf(
            PictureOption("u130_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u130_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u130_s5_p2_q3_pc1_opt3", "membina, menumbuhkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u130_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u130_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s5_p2_m3_1", "培养", "péiyǎng", "membina, menumbuhkan"),
            MatchPairItem("u130_s5_p2_m3_2", "经营", "jīngyíng", "mengelola, menjalankan"),
            MatchPairItem("u130_s5_p2_m3_3", "收获", "shōuhuò", "menuai, hasil")
        )
    ),

    Exercise(
        id = "u130_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola, menjalankan",
        sentenceWithBlank = "经营 (________)",
        targetHanzi = "经营",
        targetPinyin = "jīngyíng",
        correctAnswer = "jingying",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经营"
    ),

    Exercise(
        id = "u130_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuai, hasil",
        sentenceWithBlank = "收获 (________)",
        targetHanzi = "收获",
        targetPinyin = "shōuhuò",
        correctAnswer = "shouhuo",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "收获"
    ),

    Exercise(
        id = "u130_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 从小 就要 培养 好 习惯。",
        targetPinyin = "Wǒmen cóngxiǎo jiùyào péiyǎng hǎo xíguàn.",
        targetTranslation = "Kita sejak kecil harus membina kebiasaan baik.",
        correctAnswer = "Kita sejak kecil harus membina kebiasaan baik.",
        audioToSpeak = "我们从小就要培养好习惯。",
        options = listOf(
            "Kita sejak kecil harus membina kebiasaan baik.",
            "Dia gadis yang tegar.",
            "Air adalah kebutuhan pokok bertahan hidup.",
            "Saat menghadapi kesulitan kita harus tetap tegar."
        )
    ),

    Exercise(
        id = "u130_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "秋天是 农民 收获 粮食 的 季节。",
        targetPinyin = "Qiūtiānshì nóngmín shōuhuò liángshi de jìjié.",
        targetTranslation = "Musim gugur adalah musim petani memanen hasil.",
        correctAnswer = "Musim gugur adalah musim petani memanen hasil.",
        illustrationRes = 0,
        audioToSpeak = "秋天是农民收获粮食的季节。",
        options = listOf(
            "Musim gugur adalah musim petani memanen hasil.",
            "Kita sejak kecil harus membina kebiasaan baik.",
            "Hari ini kereta bawah tanah sesak sekali.",
            "Saya tinggal di asrama sekolah."
        )
    ),

    Exercise(
        id = "u130_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita sejak kecil harus membina kebiasaan baik.",
        targetHanzi = "我们 从小 就要 培养 好 习惯。",
        targetPinyin = "Wǒmen cóngxiǎo jiùyào péiyǎng hǎo xíguàn.",
        wordChips = listOf("好:hǎo", "我们:Wǒmen", "就要:jiùyào", "习惯。:xíguàn.", "从小:cóngxiǎo", "培养:péiyǎng"),
        correctAnswer = "我们,从小,就要,培养,好,习惯。",
        illustrationRes = 0,
        audioToSpeak = "我们从小就要培养好习惯。"
    ),

    Exercise(
        id = "u130_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur adalah musim petani memanen hasil.",
        targetHanzi = "秋天是 农民 收获 粮食 的 季节。",
        targetPinyin = "Qiūtiānshì nóngmín shōuhuò liángshi de jìjié.",
        wordChips = listOf("农民:nóngmín", "收获:shōuhuò", "秋天是:Qiūtiānshì", "粮食:liángshi", "的:de", "季节。:jìjié."),
        correctAnswer = "秋天是,农民,收获,粮食,的,季节。",
        audioToSpeak = "秋天是农民收获粮食的季节。"
    )
)
